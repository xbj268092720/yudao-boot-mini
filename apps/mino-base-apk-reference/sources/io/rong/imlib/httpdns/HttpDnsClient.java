package io.rong.imlib.httpdns;

import com.google.common.net.HttpHeaders;
import io.rong.common.fwlog.FwLog;
import io.rong.common.rlog.RLog;
import io.rong.imlib.filetransfer.download.BaseRequest;
import io.rong.rtslog.RtsLogConst;
import java.io.BufferedReader;
import java.io.ByteArrayInputStream;
import java.io.ByteArrayOutputStream;
import java.io.IOException;
import java.io.InputStream;
import java.io.InputStreamReader;
import java.io.UnsupportedEncodingException;
import java.net.HttpURLConnection;
import java.net.URL;
import java.nio.charset.StandardCharsets;
import java.util.ArrayList;
import java.util.Arrays;
import java.util.Collections;
import java.util.HashMap;
import java.util.HashSet;
import java.util.Iterator;
import java.util.Map;
import java.util.concurrent.RejectedExecutionException;
import java.util.zip.GZIPInputStream;
import javax.net.ssl.HostnameVerifier;
import javax.net.ssl.HttpsURLConnection;
import javax.net.ssl.SSLSession;
import org.json.JSONArray;
import org.json.JSONException;
import org.json.JSONObject;

/* loaded from: classes.dex */
final class HttpDnsClient {
    static final int HTTPDNS_RESOLVE_ERR = -1;
    static final int HTTPDNS_RESOLVE_OK = 0;
    private static final int RESOLVE_DNS_ERR = 103;
    private static final int RSP_DATA_NULL = 101;
    private static final int SIGN_EXPIRED = 102;
    private static final String TAG = "HttpDnsClient";
    private static HttpDnsHostnameVerifier httpDnsHostnameVerifier = null;
    private static boolean isSecretEncrypted = true;
    private static final int kDftSignatureTime = 300;
    private static final String osType = "android";
    private static final String sdkVersion = "1.3";
    private static final String serverDomain = "httpdns.baidubce.com";
    private static final int timeOut = 3000;
    private String accountID;
    private String defaultServerIp;
    private final Object hostToResolveLock;
    private ArrayList<String> hostsExpired;
    private final Object hostsExpiredLock;
    private final HashSet<String> hostsToResolve;
    private boolean isHttps;
    private int maxHostNum;
    private boolean preResolveFinish;
    private long repairLocalClock;
    private String secret;

    interface AsyncHttpDnsCompletion {
        void callback(int ret, RequestParamType requestParamType, Map<String, Result> resultsMap, String hostsOrTag);
    }

    public enum RequestParamType {
        DNLIST_HOSTS,
        TAG_OF_HOSTS
    }

    private HttpDnsClient() {
        this.defaultServerIp = "180.76.76.200";
        this.isHttps = true;
        this.repairLocalClock = 0L;
        this.hostsExpiredLock = new Object();
        this.hostsExpired = new ArrayList<>();
        this.accountID = "";
        this.secret = "";
        this.preResolveFinish = false;
        this.maxHostNum = 10;
        this.hostToResolveLock = new Object();
        this.hostsToResolve = new HashSet<>();
        httpDnsHostnameVerifier = new HttpDnsHostnameVerifier();
    }

    private static class SingletonHolder {
        static HttpDnsClient sInstance = new HttpDnsClient();

        private SingletonHolder() {
        }
    }

    static HttpDnsClient getInstance() {
        return SingletonHolder.sInstance;
    }

    private static class HttpDnsHostnameVerifier implements HostnameVerifier {
        private HttpDnsHostnameVerifier() {
        }

        @Override // javax.net.ssl.HostnameVerifier
        public boolean verify(String s, SSLSession sslSession) {
            return HttpsURLConnection.getDefaultHostnameVerifier().verify(HttpDnsClient.serverDomain, sslSession);
        }
    }

    public static class Result {
        private final String clientIp;
        private final ArrayList<String> ipv4List;
        private final long ttl;

        Result(ArrayList<String> ipv4List, long ttl, String clientIp) {
            this.ipv4List = ipv4List;
            this.ttl = ttl;
            this.clientIp = clientIp;
        }

        ArrayList<String> getIpv4List() {
            return this.ipv4List;
        }

        long getTtl() {
            return this.ttl;
        }

        String getClientIp() {
            return this.clientIp;
        }
    }

    /* JADX INFO: Access modifiers changed from: private */
    public String calcSign(String host, long t) {
        return RongHttpDnsUtil.md5(String.format("%s-%s-%d", host, getSecret(), Long.valueOf(t)));
    }

    private class AsyncHttpTask implements Runnable {
        private String hostsOrTag;
        private AsyncHttpDnsCompletion httpDnsCompletion;
        private boolean needRetryBySignExpired = false;
        private RequestParamType requestParamType;

        AsyncHttpTask(String hostsOrTag, RequestParamType requestParamType, AsyncHttpDnsCompletion httpDnsCompletion) {
            this.hostsOrTag = hostsOrTag;
            this.requestParamType = requestParamType;
            this.httpDnsCompletion = httpDnsCompletion;
        }

        @Override // java.lang.Runnable
        public void run() throws Throwable {
            startResolveRequest();
            if (this.needRetryBySignExpired) {
                Logger.printLog("Retry for %s(%s).", this.requestParamType.toString(), this.hostsOrTag);
                startResolveRequest();
            }
            synchronized (HttpDnsClient.this.hostToResolveLock) {
                if (!this.requestParamType.equals(RequestParamType.TAG_OF_HOSTS)) {
                    for (String str : this.hostsOrTag.split(RtsLogConst.COMMA)) {
                        HttpDnsClient.this.hostsToResolve.remove(str);
                    }
                }
            }
            synchronized (HttpDnsClient.this.hostsExpiredLock) {
                if (this.requestParamType.equals(RequestParamType.DNLIST_HOSTS)) {
                    for (String str2 : this.hostsOrTag.split(RtsLogConst.COMMA)) {
                        HttpDnsClient.this.hostsExpired.remove(str2);
                    }
                }
            }
        }

        private void startResolveRequest() throws Throwable {
            String httpDnsUrl = getHttpDnsUrl(this.hostsOrTag, this.requestParamType);
            if (httpDnsUrl == null) {
                this.httpDnsCompletion.callback(-1, this.requestParamType, null, this.hostsOrTag);
                Logger.printLog("Httpdns request failed for  %s(%s), get url error", this.requestParamType.toString(), this.hostsOrTag);
            } else {
                httpGet(httpDnsUrl);
            }
        }

        private String getHttpDnsUrl(String host, RequestParamType requestParamType) {
            String str;
            long jCurrentTimeMillis = (System.currentTimeMillis() / 1000) + 300 + HttpDnsClient.this.repairLocalClock;
            String strCalcSign = HttpDnsClient.this.calcSign(host, jCurrentTimeMillis);
            if (strCalcSign == null) {
                return null;
            }
            String str2 = HttpDnsClient.this.defaultServerIp;
            Logger.printLog("Using BGPServerIp(%s)", HttpDnsClient.this.defaultServerIp);
            if (requestParamType.equals(RequestParamType.TAG_OF_HOSTS)) {
                str = String.format("%s/v4/resolve?account_id=%s&tag=%s&sign=%s&t=%d&sdk_ver=%s&os_type=%s&alt_server_ip=true", str2, HttpDnsClient.this.accountID, host, strCalcSign, Long.valueOf(jCurrentTimeMillis), HttpDnsClient.sdkVersion, "android");
            } else {
                str = String.format("%s/v4/resolve?account_id=%s&dn=%s&sign=%s&t=%d&sdk_ver=%s&os_type=%s&alt_server_ip=true", str2, HttpDnsClient.this.accountID, host, strCalcSign, Long.valueOf(jCurrentTimeMillis), HttpDnsClient.sdkVersion, "android");
            }
            if (HttpDnsClient.this.isHttps) {
                return String.format("https://%s", str);
            }
            return String.format("http://%s", str);
        }

        /* JADX WARN: Multi-variable type inference failed */
        /* JADX WARN: Removed duplicated region for block: B:31:0x014c A[PHI: r3 r11 r13
  0x014c: PHI (r3v5 java.util.HashMap) = (r3v0 java.util.HashMap), (r3v6 java.util.HashMap) binds: [B:42:0x016c, B:30:0x014a] A[DONT_GENERATE, DONT_INLINE]
  0x014c: PHI (r11v3 long) = (r11v1 long), (r11v5 long) binds: [B:42:0x016c, B:30:0x014a] A[DONT_GENERATE, DONT_INLINE]
  0x014c: PHI (r13v5 java.net.HttpURLConnection) = (r13v2 java.net.HttpURLConnection), (r13v9 java.net.HttpURLConnection) binds: [B:42:0x016c, B:30:0x014a] A[DONT_GENERATE, DONT_INLINE]] */
        /* JADX WARN: Removed duplicated region for block: B:46:0x0178  */
        /* JADX WARN: Type inference failed for: r0v34, types: [java.util.Map] */
        /*
            Code decompiled incorrectly, please refer to instructions dump.
        */
        private void httpGet(String str) throws Throwable {
            HttpURLConnection httpURLConnection;
            long jCurrentTimeMillis;
            long jCurrentTimeMillis2;
            HttpURLConnection httpURLConnection2;
            InputStream inputStream;
            HashMap map = new HashMap();
            HttpURLConnection httpURLConnection3 = null;
            try {
                URL url = new URL(str);
                if (HttpDnsClient.this.isHttps) {
                    HttpsURLConnection httpsURLConnection = (HttpsURLConnection) url.openConnection();
                    httpsURLConnection.setRequestProperty("Host", HttpDnsClient.serverDomain);
                    httpsURLConnection.setHostnameVerifier(HttpDnsClient.httpDnsHostnameVerifier);
                    httpURLConnection2 = httpsURLConnection;
                } else {
                    httpURLConnection2 = (HttpURLConnection) url.openConnection();
                }
                httpURLConnection = httpURLConnection2;
                try {
                    try {
                        httpURLConnection.setRequestMethod(BaseRequest.METHOD_GET);
                        httpURLConnection.setReadTimeout(3000);
                        httpURLConnection.setConnectTimeout(3000);
                        httpURLConnection.setRequestProperty("connection", HttpHeaders.KEEP_ALIVE);
                        httpURLConnection.setRequestProperty("Accept-Encoding", "gzip, deflate");
                        FwLog.write(4, 0, FwLog.LogTag.L_DOH_T.getTag(), "nav", this.hostsOrTag);
                        jCurrentTimeMillis = System.currentTimeMillis();
                        try {
                            httpURLConnection.connect();
                            int responseCode = httpURLConnection.getResponseCode();
                            if (responseCode >= 400) {
                                inputStream = httpURLConnection.getErrorStream();
                            } else {
                                inputStream = httpURLConnection.getInputStream();
                            }
                            if (inputStream != null) {
                                String stringFromInputStream = HttpDnsClient.this.getStringFromInputStream(inputStream, httpURLConnection);
                                if (stringFromInputStream != null) {
                                    Map mapCheckRspMsg = HttpDnsClient.this.checkRspMsg(stringFromInputStream, this.hostsOrTag, this.requestParamType);
                                    if (mapCheckRspMsg.get("isSignExpired").equals(true)) {
                                        FwLog.write(3, 0, FwLog.LogTag.L_DOH_R.getTag(), "error|duration", 102, Long.valueOf(System.currentTimeMillis() - jCurrentTimeMillis));
                                        this.needRetryBySignExpired = true;
                                    } else if (mapCheckRspMsg.get("isMsgOK").equals(true) && responseCode == 200) {
                                        map = HttpDnsClient.this.parseRspData(stringFromInputStream, this.hostsOrTag);
                                    } else {
                                        this.httpDnsCompletion.callback(-1, this.requestParamType, null, this.hostsOrTag);
                                    }
                                } else {
                                    Logger.printLog("HttpDns request failed for %s(%s), get empty response data", this.requestParamType.toString(), this.hostsOrTag);
                                    FwLog.write(3, 0, FwLog.LogTag.L_DOH_R.getTag(), "error|duration", 101, Long.valueOf(System.currentTimeMillis() - jCurrentTimeMillis));
                                    this.httpDnsCompletion.callback(-1, this.requestParamType, null, this.hostsOrTag);
                                    if (httpURLConnection != null) {
                                        httpURLConnection.disconnect();
                                        return;
                                    }
                                    return;
                                }
                            } else {
                                Logger.printLog("HttpDns request failed for %s(%s), get null response stream", this.requestParamType.toString(), this.hostsOrTag);
                                this.httpDnsCompletion.callback(-1, this.requestParamType, null, this.hostsOrTag);
                            }
                        } catch (Exception e) {
                            e = e;
                            RLog.e(HttpDnsClient.TAG, "httpGet Exception", e);
                            this.httpDnsCompletion.callback(-1, this.requestParamType, null, this.hostsOrTag);
                            if (httpURLConnection != null) {
                            }
                            jCurrentTimeMillis2 = System.currentTimeMillis() - jCurrentTimeMillis;
                            if (map != null) {
                            }
                            FwLog.write(3, 0, FwLog.LogTag.L_DOH_R.getTag(), "error|duration", 103, Long.valueOf(jCurrentTimeMillis2));
                            this.httpDnsCompletion.callback(-1, this.requestParamType, null, this.hostsOrTag);
                            return;
                        }
                    } catch (Throwable th) {
                        th = th;
                        httpURLConnection3 = httpURLConnection;
                        if (httpURLConnection3 != null) {
                            httpURLConnection3.disconnect();
                        }
                        throw th;
                    }
                } catch (Exception e2) {
                    e = e2;
                    jCurrentTimeMillis = 0;
                    RLog.e(HttpDnsClient.TAG, "httpGet Exception", e);
                    this.httpDnsCompletion.callback(-1, this.requestParamType, null, this.hostsOrTag);
                    if (httpURLConnection != null) {
                    }
                    jCurrentTimeMillis2 = System.currentTimeMillis() - jCurrentTimeMillis;
                    if (map != null) {
                    }
                    FwLog.write(3, 0, FwLog.LogTag.L_DOH_R.getTag(), "error|duration", 103, Long.valueOf(jCurrentTimeMillis2));
                    this.httpDnsCompletion.callback(-1, this.requestParamType, null, this.hostsOrTag);
                    return;
                }
            } catch (Exception e3) {
                e = e3;
                httpURLConnection = null;
            } catch (Throwable th2) {
                th = th2;
            }
            if (httpURLConnection != null) {
                httpURLConnection.disconnect();
            }
            jCurrentTimeMillis2 = System.currentTimeMillis() - jCurrentTimeMillis;
            if (map != null || map.isEmpty() || map.get(this.hostsOrTag) == null) {
                FwLog.write(3, 0, FwLog.LogTag.L_DOH_R.getTag(), "error|duration", 103, Long.valueOf(jCurrentTimeMillis2));
                this.httpDnsCompletion.callback(-1, this.requestParamType, null, this.hostsOrTag);
                return;
            }
            ArrayList<String> ipv4List = ((Result) map.get(this.hostsOrTag)).getIpv4List();
            if (ipv4List == null || ipv4List.isEmpty()) {
                FwLog.write(3, 0, FwLog.LogTag.L_DOH_R.getTag(), "error|duration", 103, Long.valueOf(jCurrentTimeMillis2));
                this.httpDnsCompletion.callback(-1, this.requestParamType, map, this.hostsOrTag);
            } else {
                FwLog.write(4, 0, FwLog.LogTag.L_DOH_R.getTag(), "nav|ip|duration", this.hostsOrTag, ipv4List.get(0), Long.valueOf(jCurrentTimeMillis2));
                this.httpDnsCompletion.callback(0, this.requestParamType, map, this.hostsOrTag);
            }
        }
    }

    /* JADX INFO: Access modifiers changed from: private */
    public String getStringFromInputStream(InputStream in, HttpURLConnection conn) throws IOException {
        String contentEncoding = conn.getContentEncoding();
        if (contentEncoding != null) {
            try {
                if (contentEncoding.contains(BaseRequest.CONTENT_ENCODING_GZIP)) {
                    ByteArrayOutputStream byteArrayOutputStream = new ByteArrayOutputStream();
                    int contentLength = conn.getContentLength();
                    if (contentLength <= 0) {
                        contentLength = 1024;
                        byte[] bArr = new byte[1024];
                        while (true) {
                            int i = in.read(bArr);
                            if (-1 == i) {
                                break;
                            }
                            byteArrayOutputStream.write(bArr, 0, i);
                        }
                    } else {
                        byte[] bArr2 = new byte[contentLength];
                        int i2 = in.read(bArr2);
                        if (i2 != -1) {
                            byteArrayOutputStream.write(bArr2, 0, i2);
                        }
                    }
                    byteArrayOutputStream.flush();
                    byteArrayOutputStream.close();
                    return getStringFromGzip(byteArrayOutputStream.toByteArray(), contentLength);
                }
            } catch (UnsupportedEncodingException e) {
                RLog.e(TAG, "getStringFromInputStream UnsupportedEncodingException", e);
                return null;
            } catch (IOException e2) {
                RLog.e(TAG, "getStringFromInputStream IOException", e2);
                return null;
            }
        }
        BufferedReader bufferedReader = new BufferedReader(new InputStreamReader(in, StandardCharsets.UTF_8));
        StringBuilder sb = new StringBuilder();
        while (true) {
            String line = bufferedReader.readLine();
            if (line != null) {
                sb.append(line);
            } else {
                bufferedReader.close();
                return sb.toString();
            }
        }
    }

    private String getStringFromGzip(byte[] gzipBuffer, int size) throws IOException {
        byte[] bArr = new byte[size];
        ByteArrayOutputStream byteArrayOutputStream = new ByteArrayOutputStream();
        try {
            GZIPInputStream gZIPInputStream = new GZIPInputStream(new ByteArrayInputStream(gzipBuffer), size);
            do {
                int i = gZIPInputStream.read(bArr, 0, size);
                byteArrayOutputStream.write(bArr, 0, i);
                if (i == -1) {
                    break;
                }
            } while (!isJson(byteArrayOutputStream.toString()));
            gZIPInputStream.close();
            return byteArrayOutputStream.toString();
        } catch (IOException e) {
            RLog.e(TAG, "getStringFromGzip IOException", e);
            return null;
        }
    }

    private static boolean isJson(String value) {
        try {
            new JSONObject(value);
            return true;
        } catch (JSONException unused) {
            return false;
        }
    }

    int getMaxHostNum() {
        return this.maxHostNum;
    }

    /* JADX INFO: Access modifiers changed from: private */
    public Map checkRspMsg(String rspData, String hostNameOrTag, RequestParamType requestParamType) {
        HashMap map = new HashMap();
        map.put("isMsgOK", false);
        map.put("isSignExpired", false);
        try {
            JSONObject jSONObject = new JSONObject(rspData);
            String strOptString = jSONObject.optString("msg");
            if (strOptString == null || strOptString.isEmpty()) {
                Logger.printLog("Httpdns request failed for %s(%s), response lack of msg", requestParamType.toString(), hostNameOrTag);
                return map;
            }
            if ("SignatureExpired".equals(strOptString)) {
                int iOptInt = jSONObject.optInt("timestamp");
                if (iOptInt == 0) {
                    Logger.printLog("Httpdns request failed for %s(%s), response get invalid timestamp", requestParamType.toString(), hostNameOrTag);
                } else {
                    this.repairLocalClock = iOptInt - (System.currentTimeMillis() / 1000);
                    map.put("isSignExpired", true);
                }
                return map;
            }
            if (!"ok".equals(strOptString)) {
                Logger.printLog("Httpdns request failed for %s(%s), response msg(%s) is not ok", requestParamType.toString(), hostNameOrTag, strOptString);
                return map;
            }
            map.put("isMsgOK", true);
            return map;
        } catch (JSONException e) {
            e.printStackTrace();
            Logger.printLog("Httpdns request failed for %s(%s), response parse json error", requestParamType.toString(), hostNameOrTag);
            return map;
        }
    }

    /* JADX INFO: Access modifiers changed from: private */
    public Map parseRspData(String rspData, String hostsOrTag) throws JSONException {
        String string;
        HashMap map = new HashMap();
        try {
            JSONObject jSONObject = new JSONObject(rspData);
            if (jSONObject.has("clientip")) {
                try {
                    string = jSONObject.getString("clientip");
                } catch (JSONException e) {
                    e.printStackTrace();
                }
            } else {
                string = null;
            }
            JSONObject jSONObjectOptJSONObject = jSONObject.optJSONObject("data");
            if (jSONObjectOptJSONObject == null) {
                Logger.printLog("Httpdns request failed, hostsOrTag(%s), response has empty data", hostsOrTag);
                return null;
            }
            Iterator<String> itKeys = jSONObjectOptJSONObject.keys();
            int i = 0;
            while (itKeys.hasNext()) {
                String next = itKeys.next();
                JSONObject jSONObjectOptJSONObject2 = jSONObjectOptJSONObject.optJSONObject(next).optJSONObject("ipv4");
                JSONArray jSONArrayOptJSONArray = jSONObjectOptJSONObject2.optJSONArray("ip");
                if (jSONArrayOptJSONArray == null || jSONArrayOptJSONArray.length() == 0) {
                    Logger.printLog("Httpdns request failed, host(%s), response has no ip field", next);
                    map.put(next, null);
                } else {
                    ArrayList arrayList = new ArrayList();
                    for (int i2 = 0; i2 < jSONArrayOptJSONArray.length(); i2++) {
                        String strOptString = jSONArrayOptJSONArray.optString(i2);
                        if (strOptString == null || strOptString.isEmpty()) {
                            Logger.printLog("Httpdns request warning, host(%s), response get ip error", next);
                        } else if (!RongHttpDnsUtil.validateIpv4(strOptString)) {
                            Logger.printLog("Httpdns request warning, host(%s), response get invalid ip(%s)", next, strOptString);
                        } else {
                            arrayList.add(strOptString);
                        }
                    }
                    if (arrayList.isEmpty()) {
                        Logger.printLog("Httpdns request failed, host(%s), response has no valid ip", next);
                        map.put(next, null);
                    } else {
                        try {
                            long j = jSONObjectOptJSONObject2.getLong("ttl");
                            if (j < 0) {
                                Logger.printLog("Httpdns request failed, host(%s), response has invalid ttl(%s)", next, Long.valueOf(j));
                                map.put(next, null);
                            } else {
                                map.put(next, new Result(arrayList, j, string));
                                i++;
                            }
                        } catch (JSONException e2) {
                            e2.printStackTrace();
                            Logger.printLog("Httpdns request failed, host(%s), response has no ttl", next);
                            return Collections.emptyMap();
                        }
                    }
                }
            }
            return i == 0 ? Collections.emptyMap() : map;
        } catch (JSONException e3) {
            e3.printStackTrace();
            Logger.printLog("Httpdns request failed, hostsOrTag(%s), response parse data json error", hostsOrTag);
            return Collections.emptyMap();
        }
    }

    void asyncSendRequest(String hostsOrTag, RequestParamType requestParamType, AsyncHttpDnsCompletion httpDnsCompletion) {
        if (hostsOrTag == null || hostsOrTag.isEmpty()) {
            return;
        }
        synchronized (this.hostToResolveLock) {
            if (requestParamType.equals(RequestParamType.DNLIST_HOSTS)) {
                ArrayList arrayList = new ArrayList(Arrays.asList(hostsOrTag.split(RtsLogConst.COMMA)));
                Iterator it = arrayList.iterator();
                while (it.hasNext()) {
                    String str = (String) it.next();
                    if (!this.hostsToResolve.contains(str)) {
                        this.hostsToResolve.add(str);
                    } else {
                        Logger.printLog("Httpdns request request for host(%s) is in processing，will exclude it.", str);
                        it.remove();
                    }
                }
                StringBuilder sb = new StringBuilder();
                for (int i = 0; i < arrayList.size(); i++) {
                    sb.append((String) arrayList.get(i)).append(RtsLogConst.COMMA);
                }
                hostsOrTag = sb.toString().replaceAll("^(,*)|(,*)$", "");
            }
            if (!hostsOrTag.isEmpty()) {
                try {
                    ThreadPool.getInstance().getExecutor().execute(new AsyncHttpTask(hostsOrTag, requestParamType, httpDnsCompletion));
                } catch (RejectedExecutionException e) {
                    RLog.e(TAG, "asyncSendRequest RejectedExecutionException", e);
                    Logger.printLog("Httpdns request failed, host(%s), async tasks has exceed the maximum thread limit.", hostsOrTag);
                }
            }
        }
    }

    void splitHostsAndSendRequest(ArrayList<String> hosts, AsyncHttpDnsCompletion httpDnsCompletion) {
        ArrayList arrayList = new ArrayList(new HashSet(hosts));
        int i = 0;
        int i2 = 0;
        while (i < arrayList.size()) {
            StringBuilder sb = new StringBuilder();
            int i3 = 0;
            while (true) {
                int i4 = this.maxHostNum;
                if (i3 >= i4 || (i = i3 + (i4 * i2)) >= arrayList.size()) {
                    break;
                }
                sb.append((String) arrayList.get(i)).append(RtsLogConst.COMMA);
                i3++;
            }
            String string = sb.toString();
            i2++;
            if (string.length() > 0) {
                String strSubstring = string.substring(0, string.length() - 1);
                Logger.printLog("Hosts for httpdns request is (%s) ", strSubstring);
                asyncSendRequest(strSubstring, RequestParamType.DNLIST_HOSTS, httpDnsCompletion);
            }
        }
    }

    void setHttps(boolean isHttps) {
        this.isHttps = isHttps;
    }

    boolean isHttps() {
        return this.isHttps;
    }

    void setAccountID(String accountID) {
        this.accountID = accountID;
    }

    String getAccountID() {
        return this.accountID;
    }

    void setSecret(String secret) {
        String strEncode = RongHttpDnsUtil.encode(secret);
        this.secret = strEncode;
        if (strEncode == null) {
            this.secret = secret;
            isSecretEncrypted = false;
        }
    }

    void setDefaultServerIp(String defaultServerIp) {
        this.defaultServerIp = defaultServerIp;
    }

    public String getDefaultServerIp() {
        return this.defaultServerIp;
    }

    private String getSecret() {
        if (!isSecretEncrypted) {
            return this.secret;
        }
        return RongHttpDnsUtil.decode(this.secret);
    }

    long getRepairLocalClock() {
        return this.repairLocalClock;
    }

    boolean getPreResolveFinish() {
        return this.preResolveFinish;
    }

    void setPreResolveFinish(boolean isFinish) {
        this.preResolveFinish = isFinish;
    }
}
