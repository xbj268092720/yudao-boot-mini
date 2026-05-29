package io.rong.imlib.navigation;

import android.content.Context;
import android.os.SystemClock;
import android.text.TextUtils;
import com.alipay.blueshield.ITrustedSignatureModule;
import com.alipay.sdk.app.AlipayApi;
import com.google.common.net.HttpHeaders;
import io.rong.common.LibStorageUtils;
import io.rong.common.SystemUtils;
import io.rong.common.fwlog.FwLog;
import io.rong.common.rlog.RLog;
import io.rong.common.utils.SSLUtils;
import io.rong.imlib.CMPStrategy;
import io.rong.imlib.ConnectionService;
import io.rong.imlib.HttpDnsManager;
import io.rong.imlib.HttpDnsOption;
import io.rong.imlib.IRongCoreEnum;
import io.rong.imlib.RongCoreClient;
import io.rong.imlib.RongCoreClientImpl;
import io.rong.imlib.common.ExecutorFactory;
import io.rong.imlib.common.NetUtils;
import io.rong.imlib.filetransfer.download.BaseRequest;
import io.rong.imlib.filetransfer.sse.SSEManager;
import io.rong.imlib.filetransfer.upload.FilePlatformInfo;
import io.rong.imlib.navigation.NetDetection;
import io.rong.imlib.stats.QAStatisticsHelper;
import io.rong.imlib.url.StaticConfigManager;
import java.io.BufferedInputStream;
import java.io.BufferedWriter;
import java.io.ByteArrayInputStream;
import java.io.ByteArrayOutputStream;
import java.io.IOException;
import java.io.InputStream;
import java.io.OutputStream;
import java.io.OutputStreamWriter;
import java.net.HttpURLConnection;
import java.net.MalformedURLException;
import java.net.SocketTimeoutException;
import java.net.URL;
import java.net.URLEncoder;
import java.nio.charset.StandardCharsets;
import java.util.HashMap;
import java.util.List;
import java.util.Map;
import java.util.UUID;
import java.util.concurrent.ExecutorService;
import java.util.concurrent.LinkedBlockingQueue;
import java.util.concurrent.ThreadPoolExecutor;
import java.util.concurrent.TimeUnit;
import java.util.concurrent.atomic.AtomicBoolean;
import java.util.concurrent.atomic.AtomicInteger;
import java.util.zip.GZIPInputStream;
import javax.net.ssl.HostnameVerifier;
import javax.net.ssl.HttpsURLConnection;
import javax.net.ssl.SSLSession;

/* loaded from: classes3.dex */
public class NavigationClient extends BaseNavigationClient {
    private static final String TAG = "NavigationClient";
    private final int REQUEST_ID_MAX_LENGTH;
    private String cachedDdResolveIp;
    private Context context;
    boolean enableHttpDns;
    private boolean enableHttpDnsRequest;
    private String env;
    private final ExecutorService executor;
    private final AtomicBoolean fetching;
    private AtomicInteger requestCount;
    private Map requestHeaders;
    private final TokenParser tokenParser;

    public interface NaviUpdateListener {
        void onNaviUpdate();
    }

    private NavigationClient() {
        this.fetching = new AtomicBoolean(false);
        this.tokenParser = new TokenParser();
        this.REQUEST_ID_MAX_LENGTH = 36;
        this.enableHttpDns = false;
        this.enableHttpDnsRequest = false;
        this.requestHeaders = new HashMap();
        this.requestCount = new AtomicInteger(0);
        this.cachedDdResolveIp = "";
        this.executor = new ThreadPoolExecutor(1, 1, 60L, TimeUnit.SECONDS, new LinkedBlockingQueue(), ExecutorFactory.threadFactory(TAG));
    }

    public static NavigationClient getInstance() {
        return SingletonHolder.sIns;
    }

    public void init(Context context) {
        this.context = context.getApplicationContext();
    }

    public boolean isFetching() {
        return this.fetching.get();
    }

    public List<String> getNaviUrlList() {
        return ConnectionService.getInstance().getUrlCenter().getNaviUrlList();
    }

    public void getCMPServerString(Context context, final String appKey, final String token, final int timeLimit) {
        RLog.d(TAG, "[connect] getCMPServerString.");
        this.context = context.getApplicationContext();
        if (oldNaviExist()) {
            NavigationCacheHelper.copyNavi(token, context);
        }
        if (isNaviCacheValid(context, appKey, token)) {
            RLog.d(TAG, "[connect] cache is valid.");
            String userId = NavigationCacheHelper.getUserId(context);
            notifyNaviCacheEvent(token);
            onNaviSuccess(userId, "");
            return;
        }
        if (NavigationCacheHelper.isCacheTimeout(context)) {
            QAStatisticsHelper.INSTANCE.notifyConnectStart(IRongCoreEnum.ConnectReason.NAVI_TIMEOUT_CONNECT.value, timeLimit);
        }
        String userId2 = NavigationCacheHelper.getUserId(context);
        if (token == null || !token.equals(NavigationCacheHelper.getToken(context))) {
            NavigationCacheHelper.clearUserId(context);
            NavigationCacheHelper.clearToken(context);
            RLog.d(TAG, "[connect] clear userId.");
            userId2 = "";
        }
        if (!CMPStrategy.getInstance().getCmpList().isEmpty()) {
            RLog.d(TAG, "[connect] cache cmp length > 0.");
            notifyNaviCacheEvent(token);
            onNaviSuccess(userId2, "");
            return;
        }
        requestNavi(appKey, token, true);
    }

    public void requestNavi(final String appKey, final String token, final boolean shouldNotifyObserver) {
        requestNavi(appKey, token, shouldNotifyObserver, "");
    }

    public void requestNavi(final String appKey, final String token, final boolean shouldNotifyObserver, final String reason) {
        try {
            List<String> listFetchAllNaviURLs = fetchAllNaviURLs(token);
            this.enableHttpDnsRequest = this.enableHttpDns && this.enableHttpDnsRequest;
            if (listFetchAllNaviURLs.isEmpty()) {
                return;
            }
            this.fetching.set(true);
            this.requestCount.incrementAndGet();
            boolean z = false;
            for (String str : listFetchAllNaviURLs) {
                boolean z2 = listFetchAllNaviURLs.indexOf(str) == listFetchAllNaviURLs.size() - 1;
                if (request(str, appKey, token, shouldNotifyObserver, z2, this.enableHttpDnsRequest, this.requestCount.get(), reason)) {
                    this.fetching.set(false);
                    this.requestCount.set(0);
                    return;
                }
                z = z2;
            }
            enableDnsRequest(listFetchAllNaviURLs, z);
            this.fetching.set(false);
            StaticConfigManager.getInstance().notifyUpdateConfig();
        } catch (Exception e) {
            if (!TextUtils.isEmpty(FwLog.stackToString(e))) {
                FwLog.write(4, 0, FwLog.LogTag.L_CRASH_IPC_EPT_F.getTag(), "stacks", FwLog.stackToString(e));
            }
            if (shouldNotifyObserver) {
                onNaviError(NavigationCacheHelper.getUserId(this.context), IRongCoreEnum.CoreErrorCode.RC_HTTP_SEND_FAIL.code);
            }
        }
    }

    private void enableDnsRequest(List<String> combineNaviList, boolean isLastNavi) {
        if (isLastNavi) {
            String strQueryRequestIP = NavigationCacheHelper.queryRequestIP(combineNaviList.get(0));
            if (!TextUtils.isEmpty(this.cachedDdResolveIp) || strQueryRequestIP == null || TextUtils.isEmpty(strQueryRequestIP) || "0.0.0.0".equals(strQueryRequestIP) || "127.0.0.1".equals(strQueryRequestIP)) {
                this.enableHttpDnsRequest = true;
                FwLog.write(2, 0, FwLog.LogTag.L_GET_ALL_NAVI_S.getTag(), "hosts", SystemUtils.listToString(combineNaviList));
            }
        }
    }

    private long getDelta(String urlStr, int responseCode, long start_time, String requestIp, String requestId) {
        long jElapsedRealtime = SystemClock.elapsedRealtime() - start_time;
        FwLog.write(responseCode == 200 ? 4 : 2, 0, FwLog.LogTag.L_GET_NAVI_R.getTag(), "requestId|code|url|duration|ip|vpn", requestId, Integer.valueOf(responseCode), urlStr, Long.valueOf(jElapsedRealtime), requestIp, Integer.valueOf(NetUtils.checkVPN(this.context)));
        return jElapsedRealtime;
    }

    private InputStream getInputStream(HttpURLConnection connection, int responseCode) throws IOException {
        if (responseCode != 200) {
            InputStream errorStream = connection.getErrorStream();
            return errorStream == null ? new ByteArrayInputStream("".getBytes(StandardCharsets.UTF_8)) : errorStream;
        }
        return connection.getInputStream();
    }

    private void decode2FileError(boolean shouldNotifyObserver, boolean isLastNavi, URL url, HttpDnsOption opt, long delta, String data, int result, String userId, int requestCount, int httpCode, String host, String reason, String location) {
        detectNaviIfNeed(this.context);
        FwLog.write(2, 0, FwLog.LogTag.L_DECODE_NAVI_S.getTag(), "code|host|httpCode|data|location", Integer.valueOf(result), host, Integer.valueOf(httpCode), data.replace("\\n", ""), location);
        QAStatisticsHelper.INSTANCE.notifyNaviFailFromHttp(url, opt, result, delta, requestCount, reason, location);
        if (isLastNavi && shouldNotifyObserver) {
            onNaviError(userId, result);
        }
        RLog.e(TAG, "request failure : " + result + ", data = " + data + ", location = " + location);
    }

    private void writeRequestExceptionLog(String urlStr, int responseCode, URL url, HttpDnsOption opt, long delta, int requestCount, Exception e, String requestId, String reason) {
        RLog.e(TAG, "request exception.");
        if (!TextUtils.isEmpty(FwLog.stackToString(e))) {
            FwLog.write(4, 0, FwLog.LogTag.L_CRASH_IPC_EPT_F.getTag(), "stacks", FwLog.stackToString(e));
        }
        String tag = FwLog.LogTag.L_GET_NAVI_R.getTag();
        Object[] objArr = new Object[5];
        objArr[0] = requestId;
        objArr[1] = Integer.valueOf(responseCode);
        objArr[2] = urlStr;
        objArr[3] = Integer.valueOf(NetUtils.checkVPN(this.context));
        objArr[4] = e != null ? e.getMessage() : "";
        FwLog.write(2, 0, tag, "requestId|code|url|vpn|error", objArr);
        QAStatisticsHelper.INSTANCE.notifyNaviCompleteFromHttp(url, opt, responseCode, delta, requestCount, reason);
    }

    /* JADX WARN: Removed duplicated region for block: B:197:0x014f A[EXC_TOP_SPLITTER, SYNTHETIC] */
    /* JADX WARN: Removed duplicated region for block: B:55:0x0173  */
    /* JADX WARN: Removed duplicated region for block: B:66:0x0192 A[Catch: all -> 0x02a5, Exception -> 0x02a8, TRY_ENTER, TRY_LEAVE, TryCatch #39 {Exception -> 0x02a8, all -> 0x02a5, blocks: (B:56:0x0174, B:66:0x0192), top: B:199:0x0174 }] */
    /*
        Code decompiled incorrectly, please refer to instructions dump.
    */
    private boolean request(final String urlStr, final String appKey, final String token, boolean shouldNotifyObserver, boolean isLastNavi, boolean isDnsRequest, int requestCount, final String reason) throws Throwable {
        boolean z;
        int i;
        HttpURLConnection httpURLConnection;
        NavigationClient navigationClient;
        InputStream inputStream;
        Exception exc;
        HttpURLConnection httpURLConnection2;
        HttpURLConnection httpURLConnection3;
        HttpDnsOption httpDnsOption;
        int i2;
        InputStream inputStream2;
        String tokenExceptNavi;
        String str;
        InputStream inputStream3;
        HttpURLConnection httpURLConnectionCreateConnection;
        HttpDnsOption httpDnsOption2;
        HttpURLConnection httpURLConnection4;
        HttpURLConnection httpURLConnection5;
        HttpDnsOption httpDnsOption3;
        int responseCode;
        int i3;
        int i4;
        HttpURLConnection httpURLConnection6;
        HttpURLConnection httpURLConnection7;
        HttpURLConnection httpURLConnection8;
        InputStream inputStream4;
        HttpDnsOption httpDnsOption4;
        HttpURLConnection httpURLConnection9;
        HttpURLConnection httpURLConnection10;
        int i5;
        NavigationClient navigationClient2;
        boolean z2;
        HttpURLConnection httpURLConnection11;
        InputStream inputStream5;
        boolean z3 = shouldNotifyObserver;
        writeRequestLog(urlStr, appKey, token, shouldNotifyObserver);
        long jElapsedRealtime = SystemClock.elapsedRealtime();
        URL urlStr2 = getUrlStr(urlStr);
        String host = urlStr2 != null ? urlStr2.getHost() : "";
        HttpDnsOption httpDnsOption5 = new HttpDnsOption();
        String strGenerateRequestId = generateRequestId();
        HttpURLConnection httpURLConnection12 = null;
        int value = -1;
        try {
            tokenExceptNavi = getTokenExceptNavi(token);
        } catch (Exception e) {
            e = e;
            z = false;
            i = -1;
            httpURLConnection = null;
            navigationClient = this;
        } catch (Throwable th) {
            th = th;
        }
        if (isDnsRequest) {
            try {
                httpDnsOption5 = HttpDnsManager.getInstance().getHttpDnsIpsOption(this.context, host);
                if (TextUtils.isEmpty(httpDnsOption5.resolveIp)) {
                    try {
                        RLog.i(TAG, "bd dns resolve fail");
                        observerError(z3, isLastNavi);
                        freeObject(z3, null, null, -1);
                        return false;
                    } catch (Exception e2) {
                        exc = e2;
                        z = false;
                        i2 = -1;
                        httpURLConnection2 = null;
                        httpDnsOption = httpDnsOption5;
                        navigationClient = this;
                    } catch (Throwable th2) {
                        th = th2;
                        inputStream = null;
                        navigationClient = this;
                        navigationClient.freeObject(z3, httpURLConnection12, inputStream, value);
                        throw th;
                    }
                } else {
                    RLog.i(TAG, "bd dns connection ip = " + httpDnsOption5.resolveIp);
                    i = -1;
                    str = "";
                    inputStream3 = null;
                    try {
                        httpURLConnectionCreateConnection = createConnection(host, new URL(urlStr.replaceFirst(host, httpDnsOption5.resolveIp)).toString(), appKey, tokenExceptNavi, httpDnsOption5.clientIp, strGenerateRequestId, true);
                        httpDnsOption2 = httpDnsOption5;
                        httpURLConnection4 = httpURLConnectionCreateConnection;
                        try {
                            try {
                                String tag = FwLog.LogTag.L_GET_NAVI_T.getTag();
                                Object[] objArr = new Object[5];
                                try {
                                    objArr[0] = strGenerateRequestId;
                                    objArr[1] = urlStr;
                                    objArr[2] = httpDnsOption2.resolveIp;
                                    objArr[3] = this.requestHeaders.toString();
                                    objArr[4] = Integer.valueOf(NetUtils.checkVPN(this.context));
                                    FwLog.write(4, 0, tag, "requestId|url|ip|headers|vpn", objArr);
                                    try {
                                        httpURLConnection4.connect();
                                        responseCode = httpURLConnection4.getResponseCode();
                                        try {
                                            z = false;
                                            try {
                                                long delta = getDelta(urlStr, responseCode, jElapsedRealtime, httpDnsOption2.resolveIp, strGenerateRequestId);
                                                InputStream inputStream6 = getInputStream(httpURLConnection4, responseCode);
                                                if (responseCode != 416) {
                                                    try {
                                                        onNaviError(NavigationCacheHelper.getUserId(this.context), IRongCoreEnum.CoreErrorCode.RC_CONN_APP_LICENSE_EXPIRED.getValue());
                                                        freeObject(z3, httpURLConnection4, null, responseCode);
                                                        return false;
                                                    } catch (Exception e3) {
                                                        e = e3;
                                                        inputStream = null;
                                                        httpURLConnection2 = inputStream;
                                                        httpDnsOption = httpDnsOption2;
                                                        i2 = responseCode;
                                                        navigationClient = this;
                                                        exc = e;
                                                        httpURLConnection3 = httpURLConnection4;
                                                        long jElapsedRealtime2 = SystemClock.elapsedRealtime() - jElapsedRealtime;
                                                        navigationClient.detectNaviIfNeed(navigationClient.context);
                                                        inputStream2 = httpURLConnection2;
                                                        try {
                                                            writeRequestExceptionLog(urlStr, i2, urlStr2, httpDnsOption, jElapsedRealtime2, requestCount, exc, strGenerateRequestId, reason);
                                                            navigationClient.observerError(z3, isLastNavi);
                                                            navigationClient.freeObject(z3, httpURLConnection3, inputStream2, i2);
                                                            return z;
                                                        } catch (Throwable th3) {
                                                            th = th3;
                                                            inputStream = inputStream2;
                                                            value = i2;
                                                            httpURLConnection12 = httpURLConnection3;
                                                            navigationClient.freeObject(z3, httpURLConnection12, inputStream, value);
                                                            throw th;
                                                        }
                                                    } catch (Throwable th4) {
                                                        th = th4;
                                                        inputStream = null;
                                                        value = responseCode;
                                                        httpURLConnection12 = httpURLConnection4;
                                                        navigationClient = this;
                                                        navigationClient.freeObject(z3, httpURLConnection12, inputStream, value);
                                                        throw th;
                                                    }
                                                }
                                                inputStream = null;
                                                try {
                                                    String headerField = httpURLConnection4.getHeaderField("Content-Encoding");
                                                    if (!TextUtils.isEmpty(headerField)) {
                                                        try {
                                                            InputStream gZIPInputStream = headerField.equals(BaseRequest.CONTENT_ENCODING_GZIP) ? new GZIPInputStream(inputStream6) : new BufferedInputStream(inputStream6);
                                                            InputStream inputStream7 = gZIPInputStream;
                                                            try {
                                                                String strTrim = new String(getByteArrayOutputStream(inputStream7).toByteArray(), StandardCharsets.UTF_8).trim();
                                                                int iDecode2File = NavigationCacheHelper.decode2File(this.context, strTrim, responseCode);
                                                                if (!NavigationCacheHelper.canRequestNavi(iDecode2File)) {
                                                                    try {
                                                                        onNaviError(NavigationCacheHelper.getUserId(this.context), iDecode2File);
                                                                        freeObject(z3, httpURLConnection4, inputStream7, responseCode);
                                                                        return false;
                                                                    } catch (Exception e4) {
                                                                        e = e4;
                                                                        httpURLConnection2 = inputStream7;
                                                                        httpDnsOption = httpDnsOption2;
                                                                        i2 = responseCode;
                                                                        navigationClient = this;
                                                                        exc = e;
                                                                        httpURLConnection3 = httpURLConnection4;
                                                                        long jElapsedRealtime22 = SystemClock.elapsedRealtime() - jElapsedRealtime;
                                                                        navigationClient.detectNaviIfNeed(navigationClient.context);
                                                                        inputStream2 = httpURLConnection2;
                                                                        writeRequestExceptionLog(urlStr, i2, urlStr2, httpDnsOption, jElapsedRealtime22, requestCount, exc, strGenerateRequestId, reason);
                                                                        navigationClient.observerError(z3, isLastNavi);
                                                                        navigationClient.freeObject(z3, httpURLConnection3, inputStream2, i2);
                                                                        return z;
                                                                    } catch (Throwable th5) {
                                                                        th = th5;
                                                                        inputStream = inputStream7;
                                                                        value = responseCode;
                                                                        httpURLConnection12 = httpURLConnection4;
                                                                        navigationClient = this;
                                                                        navigationClient.freeObject(z3, httpURLConnection12, inputStream, value);
                                                                        throw th;
                                                                    }
                                                                }
                                                                if (iDecode2File == 0) {
                                                                    try {
                                                                        httpDnsOption4 = httpDnsOption2;
                                                                        i2 = responseCode;
                                                                    } catch (Exception e5) {
                                                                        e = e5;
                                                                        httpDnsOption4 = httpDnsOption2;
                                                                        i2 = responseCode;
                                                                        httpURLConnection9 = httpURLConnection4;
                                                                        httpURLConnection10 = inputStream7;
                                                                    } catch (Throwable th6) {
                                                                        th = th6;
                                                                        i2 = responseCode;
                                                                        httpURLConnection8 = httpURLConnection4;
                                                                        inputStream4 = inputStream7;
                                                                    }
                                                                    try {
                                                                        if (decode2FileSuccess(appKey, token, shouldNotifyObserver, urlStr2, httpDnsOption2, delta, iDecode2File, NavigationCacheHelper.getUserId(this.context), requestCount, reason)) {
                                                                            freeObject(z3, httpURLConnection4, inputStream7, i2);
                                                                            return false;
                                                                        }
                                                                        i5 = i2;
                                                                        navigationClient2 = this;
                                                                        z2 = true;
                                                                        httpURLConnection11 = httpURLConnection4;
                                                                        inputStream5 = inputStream7;
                                                                    } catch (Exception e6) {
                                                                        e = e6;
                                                                        httpURLConnection9 = httpURLConnection4;
                                                                        httpURLConnection10 = inputStream7;
                                                                        exc = e;
                                                                        httpURLConnection2 = httpURLConnection10;
                                                                        httpDnsOption = httpDnsOption4;
                                                                        httpURLConnection3 = httpURLConnection9;
                                                                        navigationClient = this;
                                                                        long jElapsedRealtime222 = SystemClock.elapsedRealtime() - jElapsedRealtime;
                                                                        navigationClient.detectNaviIfNeed(navigationClient.context);
                                                                        inputStream2 = httpURLConnection2;
                                                                        writeRequestExceptionLog(urlStr, i2, urlStr2, httpDnsOption, jElapsedRealtime222, requestCount, exc, strGenerateRequestId, reason);
                                                                        navigationClient.observerError(z3, isLastNavi);
                                                                        navigationClient.freeObject(z3, httpURLConnection3, inputStream2, i2);
                                                                        return z;
                                                                    } catch (Throwable th7) {
                                                                        th = th7;
                                                                        httpURLConnection8 = httpURLConnection4;
                                                                        inputStream4 = inputStream7;
                                                                        inputStream = inputStream4;
                                                                        httpURLConnection12 = httpURLConnection8;
                                                                        value = i2;
                                                                        navigationClient = this;
                                                                        navigationClient.freeObject(z3, httpURLConnection12, inputStream, value);
                                                                        throw th;
                                                                    }
                                                                } else {
                                                                    httpDnsOption3 = httpDnsOption2;
                                                                    i2 = responseCode;
                                                                    try {
                                                                        String headerField2 = httpURLConnection4.getHeaderField("Location");
                                                                        if (headerField2 != null) {
                                                                            str = headerField2;
                                                                        }
                                                                        try {
                                                                            decode2FileError(shouldNotifyObserver, isLastNavi, urlStr2, httpDnsOption3, delta, strTrim, iDecode2File, "", requestCount, i2, host, reason, str);
                                                                            navigationClient2 = this;
                                                                            z3 = shouldNotifyObserver;
                                                                            z2 = false;
                                                                            inputStream5 = inputStream7;
                                                                            httpURLConnection11 = httpURLConnection4;
                                                                            i5 = i2;
                                                                        } catch (Exception e7) {
                                                                            e = e7;
                                                                            navigationClient = this;
                                                                            z3 = shouldNotifyObserver;
                                                                            inputStream = inputStream7;
                                                                            httpURLConnection7 = httpURLConnection4;
                                                                            i4 = i2;
                                                                            exc = e;
                                                                            httpURLConnection3 = httpURLConnection7;
                                                                            httpURLConnection2 = inputStream;
                                                                            i2 = i4;
                                                                            httpDnsOption = httpDnsOption3;
                                                                            long jElapsedRealtime2222 = SystemClock.elapsedRealtime() - jElapsedRealtime;
                                                                            navigationClient.detectNaviIfNeed(navigationClient.context);
                                                                            inputStream2 = httpURLConnection2;
                                                                            writeRequestExceptionLog(urlStr, i2, urlStr2, httpDnsOption, jElapsedRealtime2222, requestCount, exc, strGenerateRequestId, reason);
                                                                            navigationClient.observerError(z3, isLastNavi);
                                                                            navigationClient.freeObject(z3, httpURLConnection3, inputStream2, i2);
                                                                            return z;
                                                                        } catch (Throwable th8) {
                                                                            th = th8;
                                                                            navigationClient = this;
                                                                            z3 = shouldNotifyObserver;
                                                                            inputStream = inputStream7;
                                                                            httpURLConnection6 = httpURLConnection4;
                                                                            i3 = i2;
                                                                            httpURLConnection12 = httpURLConnection6;
                                                                            value = i3;
                                                                            navigationClient.freeObject(z3, httpURLConnection12, inputStream, value);
                                                                            throw th;
                                                                        }
                                                                    } catch (Exception e8) {
                                                                        navigationClient = this;
                                                                        exc = e8;
                                                                        httpURLConnection3 = httpURLConnection4;
                                                                        httpURLConnection2 = inputStream7;
                                                                        httpDnsOption = httpDnsOption3;
                                                                        long jElapsedRealtime22222 = SystemClock.elapsedRealtime() - jElapsedRealtime;
                                                                        navigationClient.detectNaviIfNeed(navigationClient.context);
                                                                        inputStream2 = httpURLConnection2;
                                                                        writeRequestExceptionLog(urlStr, i2, urlStr2, httpDnsOption, jElapsedRealtime22222, requestCount, exc, strGenerateRequestId, reason);
                                                                        navigationClient.observerError(z3, isLastNavi);
                                                                        navigationClient.freeObject(z3, httpURLConnection3, inputStream2, i2);
                                                                        return z;
                                                                    } catch (Throwable th9) {
                                                                        th = th9;
                                                                        inputStream = inputStream7;
                                                                        httpURLConnection6 = httpURLConnection4;
                                                                        i3 = i2;
                                                                        navigationClient = this;
                                                                        httpURLConnection12 = httpURLConnection6;
                                                                        value = i3;
                                                                        navigationClient.freeObject(z3, httpURLConnection12, inputStream, value);
                                                                        throw th;
                                                                    }
                                                                }
                                                                navigationClient2.freeObject(z3, httpURLConnection11, inputStream5, i5);
                                                                return z2;
                                                            } catch (Exception e9) {
                                                                e = e9;
                                                                inputStream = inputStream7;
                                                                httpDnsOption3 = httpDnsOption2;
                                                                i4 = responseCode;
                                                                httpURLConnection7 = httpURLConnection4;
                                                                navigationClient = this;
                                                                exc = e;
                                                                httpURLConnection3 = httpURLConnection7;
                                                                httpURLConnection2 = inputStream;
                                                                i2 = i4;
                                                                httpDnsOption = httpDnsOption3;
                                                                long jElapsedRealtime222222 = SystemClock.elapsedRealtime() - jElapsedRealtime;
                                                                navigationClient.detectNaviIfNeed(navigationClient.context);
                                                                inputStream2 = httpURLConnection2;
                                                                writeRequestExceptionLog(urlStr, i2, urlStr2, httpDnsOption, jElapsedRealtime222222, requestCount, exc, strGenerateRequestId, reason);
                                                                navigationClient.observerError(z3, isLastNavi);
                                                                navigationClient.freeObject(z3, httpURLConnection3, inputStream2, i2);
                                                                return z;
                                                            } catch (Throwable th10) {
                                                                th = th10;
                                                                inputStream = inputStream7;
                                                                i3 = responseCode;
                                                                httpURLConnection6 = httpURLConnection4;
                                                                navigationClient = this;
                                                                httpURLConnection12 = httpURLConnection6;
                                                                value = i3;
                                                                navigationClient.freeObject(z3, httpURLConnection12, inputStream, value);
                                                                throw th;
                                                            }
                                                        } catch (Exception e10) {
                                                            e = e10;
                                                            httpURLConnection2 = inputStream;
                                                            httpDnsOption = httpDnsOption2;
                                                            i2 = responseCode;
                                                            navigationClient = this;
                                                            exc = e;
                                                            httpURLConnection3 = httpURLConnection4;
                                                            long jElapsedRealtime2222222 = SystemClock.elapsedRealtime() - jElapsedRealtime;
                                                            navigationClient.detectNaviIfNeed(navigationClient.context);
                                                            inputStream2 = httpURLConnection2;
                                                            writeRequestExceptionLog(urlStr, i2, urlStr2, httpDnsOption, jElapsedRealtime2222222, requestCount, exc, strGenerateRequestId, reason);
                                                            navigationClient.observerError(z3, isLastNavi);
                                                            navigationClient.freeObject(z3, httpURLConnection3, inputStream2, i2);
                                                            return z;
                                                        } catch (Throwable th11) {
                                                            th = th11;
                                                            value = responseCode;
                                                            httpURLConnection12 = httpURLConnection4;
                                                            navigationClient = this;
                                                            navigationClient.freeObject(z3, httpURLConnection12, inputStream, value);
                                                            throw th;
                                                        }
                                                    }
                                                } catch (Exception e11) {
                                                    e = e11;
                                                } catch (Throwable th12) {
                                                    th = th12;
                                                }
                                            } catch (Exception e12) {
                                                e = e12;
                                                httpDnsOption3 = httpDnsOption2;
                                                i4 = responseCode;
                                                httpURLConnection7 = httpURLConnection4;
                                                navigationClient = this;
                                                inputStream = null;
                                            } catch (Throwable th13) {
                                                th = th13;
                                                i3 = responseCode;
                                                httpURLConnection6 = httpURLConnection4;
                                                navigationClient = this;
                                                inputStream = null;
                                            }
                                        } catch (Exception e13) {
                                            e = e13;
                                            i4 = responseCode;
                                            z = false;
                                            httpDnsOption3 = httpDnsOption2;
                                            inputStream = inputStream3;
                                        } catch (Throwable th14) {
                                            th = th14;
                                            i3 = responseCode;
                                            inputStream = inputStream3;
                                        }
                                    } catch (IOException e14) {
                                        z = false;
                                        httpDnsOption3 = httpDnsOption2;
                                        inputStream = inputStream3;
                                        httpURLConnection5 = httpURLConnection4;
                                        navigationClient = this;
                                        try {
                                            value = e14 instanceof SocketTimeoutException ? IRongCoreEnum.CoreErrorCode.RC_NETWORK_THROWS_SOCKET_TIMEOUT_EXCEPTION.getValue() : IRongCoreEnum.CoreErrorCode.RC_NETWORK_THROWS_IOEXCEPTION.getValue();
                                            try {
                                                throw e14;
                                            } catch (Exception e15) {
                                                exc = e15;
                                                httpURLConnection3 = httpURLConnection5;
                                                httpURLConnection2 = inputStream;
                                                i2 = value;
                                                httpDnsOption = httpDnsOption3;
                                                long jElapsedRealtime22222222 = SystemClock.elapsedRealtime() - jElapsedRealtime;
                                                navigationClient.detectNaviIfNeed(navigationClient.context);
                                                inputStream2 = httpURLConnection2;
                                                writeRequestExceptionLog(urlStr, i2, urlStr2, httpDnsOption, jElapsedRealtime22222222, requestCount, exc, strGenerateRequestId, reason);
                                                navigationClient.observerError(z3, isLastNavi);
                                                navigationClient.freeObject(z3, httpURLConnection3, inputStream2, i2);
                                                return z;
                                            } catch (Throwable th15) {
                                                th = th15;
                                                httpURLConnection12 = httpURLConnection5;
                                            }
                                        } catch (Exception e16) {
                                            e = e16;
                                            exc = e;
                                            httpURLConnection3 = httpURLConnection5;
                                            httpURLConnection2 = inputStream;
                                            i2 = i;
                                            httpDnsOption = httpDnsOption3;
                                            long jElapsedRealtime222222222 = SystemClock.elapsedRealtime() - jElapsedRealtime;
                                            navigationClient.detectNaviIfNeed(navigationClient.context);
                                            inputStream2 = httpURLConnection2;
                                            writeRequestExceptionLog(urlStr, i2, urlStr2, httpDnsOption, jElapsedRealtime222222222, requestCount, exc, strGenerateRequestId, reason);
                                            navigationClient.observerError(z3, isLastNavi);
                                            navigationClient.freeObject(z3, httpURLConnection3, inputStream2, i2);
                                            return z;
                                        } catch (Throwable th16) {
                                            th = th16;
                                            httpURLConnection12 = httpURLConnection5;
                                            value = i;
                                            navigationClient.freeObject(z3, httpURLConnection12, inputStream, value);
                                            throw th;
                                        }
                                    }
                                } catch (Exception e17) {
                                    e = e17;
                                    z = false;
                                    httpDnsOption3 = httpDnsOption2;
                                    inputStream = inputStream3;
                                    httpURLConnection5 = httpURLConnection4;
                                    navigationClient = this;
                                }
                            } catch (Exception e18) {
                                e = e18;
                                httpDnsOption3 = httpDnsOption2;
                                inputStream = inputStream3;
                                httpURLConnection5 = httpURLConnection4;
                                navigationClient = this;
                                z = false;
                            }
                        } catch (Throwable th17) {
                            th = th17;
                            inputStream = inputStream3;
                            httpURLConnection5 = httpURLConnection4;
                            navigationClient = this;
                        }
                    } catch (Exception e19) {
                        httpURLConnection2 = null;
                        httpDnsOption = httpDnsOption5;
                        navigationClient = this;
                        i2 = -1;
                        z = false;
                        exc = e19;
                    } catch (Throwable th18) {
                        th = th18;
                        inputStream = null;
                        httpURLConnection12 = null;
                        navigationClient = this;
                        value = i;
                        navigationClient.freeObject(z3, httpURLConnection12, inputStream, value);
                        throw th;
                    }
                }
                httpURLConnection3 = httpURLConnection2;
            } catch (Exception e20) {
                z = false;
                httpURLConnection2 = null;
                httpDnsOption = httpDnsOption5;
                navigationClient = this;
                i2 = -1;
                httpURLConnection3 = null;
                exc = e20;
            } catch (Throwable th19) {
                th = th19;
                inputStream = null;
                httpURLConnection12 = null;
                navigationClient = this;
                navigationClient.freeObject(z3, httpURLConnection12, inputStream, value);
                throw th;
            }
            try {
                long jElapsedRealtime2222222222 = SystemClock.elapsedRealtime() - jElapsedRealtime;
                navigationClient.detectNaviIfNeed(navigationClient.context);
                inputStream2 = httpURLConnection2;
                writeRequestExceptionLog(urlStr, i2, urlStr2, httpDnsOption, jElapsedRealtime2222222222, requestCount, exc, strGenerateRequestId, reason);
                navigationClient.observerError(z3, isLastNavi);
                navigationClient.freeObject(z3, httpURLConnection3, inputStream2, i2);
                return z;
            } catch (Throwable th20) {
                th = th20;
                inputStream = httpURLConnection2;
            }
        } else {
            i = -1;
            str = "";
            inputStream3 = null;
            try {
                httpDnsOption5.resolveIp = NavigationCacheHelper.queryRequestIP(urlStr);
                RLog.i(TAG, "system connection ip = " + httpDnsOption5.resolveIp);
                httpURLConnectionCreateConnection = createConnection(NetUtils.getHost(urlStr), urlStr, appKey, tokenExceptNavi, httpDnsOption5.clientIp, strGenerateRequestId, false);
                httpDnsOption2 = httpDnsOption5;
                httpURLConnection4 = httpURLConnectionCreateConnection;
                String tag2 = FwLog.LogTag.L_GET_NAVI_T.getTag();
                Object[] objArr2 = new Object[5];
                objArr2[0] = strGenerateRequestId;
                objArr2[1] = urlStr;
                objArr2[2] = httpDnsOption2.resolveIp;
                objArr2[3] = this.requestHeaders.toString();
                objArr2[4] = Integer.valueOf(NetUtils.checkVPN(this.context));
                FwLog.write(4, 0, tag2, "requestId|url|ip|headers|vpn", objArr2);
                httpURLConnection4.connect();
                responseCode = httpURLConnection4.getResponseCode();
                z = false;
                long delta2 = getDelta(urlStr, responseCode, jElapsedRealtime, httpDnsOption2.resolveIp, strGenerateRequestId);
                InputStream inputStream62 = getInputStream(httpURLConnection4, responseCode);
                if (responseCode != 416) {
                }
            } catch (Exception e21) {
                e = e21;
                httpURLConnection = null;
                navigationClient = this;
                z = false;
                exc = e;
                httpURLConnection2 = httpURLConnection;
                httpURLConnection3 = httpURLConnection2;
                httpDnsOption = httpDnsOption5;
                i2 = i;
                long jElapsedRealtime22222222222 = SystemClock.elapsedRealtime() - jElapsedRealtime;
                navigationClient.detectNaviIfNeed(navigationClient.context);
                inputStream2 = httpURLConnection2;
                writeRequestExceptionLog(urlStr, i2, urlStr2, httpDnsOption, jElapsedRealtime22222222222, requestCount, exc, strGenerateRequestId, reason);
                navigationClient.observerError(z3, isLastNavi);
                navigationClient.freeObject(z3, httpURLConnection3, inputStream2, i2);
                return z;
            } catch (Throwable th21) {
                th = th21;
                inputStream = null;
                navigationClient = this;
                httpURLConnection12 = null;
                value = i;
                navigationClient.freeObject(z3, httpURLConnection12, inputStream, value);
                throw th;
            }
        }
        navigationClient.freeObject(z3, httpURLConnection12, inputStream, value);
        throw th;
    }

    private void writeRequestLog(String urlStr, String appKey, String token, boolean shouldNotifyObserver) {
        RLog.d(TAG, "[connect] request " + urlStr + ", appKey:" + appKey + ", token: " + token + ", forceUpdate:" + shouldNotifyObserver);
    }

    private void writeServerAddressLog(String urlStr, String appKey, String token) {
        if (NavigationConstant.userNaviV2() && NavigationCacheHelper.getServerAddress(this.context).isEmpty()) {
            FwLog.write(2, 0, FwLog.LogTag.L_CHECK_NAV_E.getTag(), "nav|appkey|token|time|platform|json", urlStr, appKey, token, Long.valueOf(System.currentTimeMillis()), SSEManager.PLATFORM_VALUE, NavigationCacheHelper.getRcNaviWholeJson(this.context));
        }
    }

    private ByteArrayOutputStream getByteArrayOutputStream(InputStream responseStream) throws IOException {
        ByteArrayOutputStream byteArrayOutputStream = new ByteArrayOutputStream(512);
        while (true) {
            int i = responseStream.read();
            if (i == -1) {
                return byteArrayOutputStream;
            }
            byteArrayOutputStream.write(i);
        }
    }

    private boolean decode2FileSuccess(String appKey, String token, boolean shouldNotifyObserver, URL url, HttpDnsOption opt, long delta, int result, String userId, int requestCount, String reason) {
        FwLog.write(4, 0, FwLog.LogTag.L_DECODE_NAVI_S.getTag(), "code|reason", Integer.valueOf(result), reason);
        String host = url == null ? "" : url.getHost();
        if (url != null) {
            url.getPort();
        }
        if (!RongCoreClientImpl.isPrivateSDK() && NavigationCacheHelper.getPrivateCloudConfig(this.context)) {
            QAStatisticsHelper.INSTANCE.notifyNaviCompleteFromHttp(url, opt, IRongCoreEnum.CoreErrorCode.RC_ENVIRONMENT_ERROR.getValue(), delta, requestCount, reason);
            if (shouldNotifyObserver) {
                NavigationCacheHelper.clearCache(this.context);
                onNaviError(userId, IRongCoreEnum.CoreErrorCode.RC_ENVIRONMENT_ERROR.getValue());
            }
            return true;
        }
        writeServerAddressLog(host, appKey, token);
        NavigationCacheHelper.clearComplexConnectionEntries(this.context);
        CMPStrategy.getInstance().onGetCmpEntriesFromNavi();
        QAStatisticsHelper.INSTANCE.notifyNaviCompleteFromHttp(url, opt, 200, delta, requestCount, reason);
        if (shouldNotifyObserver) {
            onNaviSuccess(userId, reason);
        }
        NavigationCacheHelper.cacheRequest(this.context, appKey, token, ConnectionService.getInstance().getUrlCenter().getNaviUrlListString());
        notifyNaviUpdate();
        return false;
    }

    private void freeObject(boolean shouldNotifyObserver, HttpURLConnection connection, InputStream responseStream, int responseCode) throws IOException {
        RLog.i(TAG, "request end: " + responseCode + ", force = " + shouldNotifyObserver);
        if (responseStream != null) {
            try {
                responseStream.close();
            } catch (IOException e) {
                RLog.e(TAG, "IOException ", e);
            }
        }
        if (connection != null) {
            connection.disconnect();
        }
    }

    private void observerError(boolean shouldNotifyObserver, boolean isLastNavi) {
        if (isLastNavi && shouldNotifyObserver) {
            onNaviError(NavigationCacheHelper.getUserId(this.context), IRongCoreEnum.CoreErrorCode.RC_HTTP_SEND_FAIL.code);
        }
    }

    private URL getUrlStr(String urlStr) {
        try {
            return new URL(urlStr);
        } catch (MalformedURLException e) {
            RLog.e(TAG, "getUrlStr ", e);
            return null;
        }
    }

    private HttpURLConnection createConnection(String originalHost, final String urlStr, String appKey, String token, String clientIp, String requestId, boolean replaceUrl) throws IOException {
        HttpURLConnection httpURLConnectionCreateURLConnection = NetUtils.createURLConnection(urlStr);
        httpURLConnectionCreateURLConnection.setConnectTimeout(5000);
        httpURLConnectionCreateURLConnection.setReadTimeout(10000);
        httpURLConnectionCreateURLConnection.setUseCaches(false);
        httpURLConnectionCreateURLConnection.setRequestMethod(BaseRequest.METHOD_POST);
        httpURLConnectionCreateURLConnection.setRequestProperty("Connection", "Close");
        httpURLConnectionCreateURLConnection.setRequestProperty("User-Agent", LibStorageUtils.DIR);
        if (!TextUtils.isEmpty(clientIp)) {
            httpURLConnectionCreateURLConnection.setRequestProperty(HttpDnsManager.KEY_CLIENT_IP, clientIp);
            NavigationCacheHelper.updateClientIp(this.context, clientIp);
        }
        if (!TextUtils.isEmpty(originalHost)) {
            httpURLConnectionCreateURLConnection.setRequestProperty("Host", originalHost);
            if ((httpURLConnectionCreateURLConnection instanceof HttpsURLConnection) && replaceUrl) {
                if (SSLUtils.getSSLContext() == null && SSLUtils.getSslSocketFactory() == null) {
                    HttpsURLConnection httpsURLConnection = (HttpsURLConnection) httpURLConnectionCreateURLConnection;
                    httpsURLConnection.setSSLSocketFactory(new TlsSniSocketFactory(httpsURLConnection));
                }
                if (SSLUtils.getHostVerifier() == null) {
                    ((HttpsURLConnection) httpURLConnectionCreateURLConnection).setHostnameVerifier(new HostnameVerifier() { // from class: io.rong.imlib.navigation.NavigationClient$$ExternalSyntheticLambda1
                        @Override // javax.net.ssl.HostnameVerifier
                        public final boolean verify(String str, SSLSession sSLSession) {
                            return NavigationClient.lambda$createConnection$0(urlStr, str, sSLSession);
                        }
                    });
                }
            }
        }
        String str = (("token=" + URLEncoder.encode(token, "UTF-8")) + "&v=" + RongCoreClient.getVersion()) + "&p=Android";
        httpURLConnectionCreateURLConnection.setRequestProperty("Content-Length", String.valueOf(str.length()));
        httpURLConnectionCreateURLConnection.setRequestProperty("Content-type", "application/x-www-form-urlencoded");
        httpURLConnectionCreateURLConnection.setRequestProperty(AlipayApi.c, appKey);
        httpURLConnectionCreateURLConnection.setRequestProperty(HttpHeaders.X_REQUEST_ID, QAStatisticsHelper.INSTANCE.getCurrentCid());
        httpURLConnectionCreateURLConnection.setRequestProperty("Accept-Encoding", BaseRequest.CONTENT_ENCODING_GZIP);
        if (!TextUtils.isEmpty(this.env)) {
            httpURLConnectionCreateURLConnection.setRequestProperty(ITrustedSignatureModule.SIGN_PARAM_KEY_SIGN_ENV, this.env);
        }
        NavigationConstant.adapterV2Connection(httpURLConnectionCreateURLConnection, appKey);
        httpURLConnectionCreateURLConnection.setDoOutput(true);
        httpURLConnectionCreateURLConnection.setDoInput(true);
        this.requestHeaders = httpURLConnectionCreateURLConnection.getRequestProperties();
        OutputStream outputStream = httpURLConnectionCreateURLConnection.getOutputStream();
        BufferedWriter bufferedWriter = new BufferedWriter(new OutputStreamWriter(outputStream, StandardCharsets.UTF_8));
        bufferedWriter.write(str);
        bufferedWriter.flush();
        bufferedWriter.close();
        outputStream.close();
        return httpURLConnectionCreateURLConnection;
    }

    static /* synthetic */ boolean lambda$createConnection$0(String str, String str2, SSLSession sSLSession) {
        return !TextUtils.isEmpty(str) && str.contains(str2);
    }

    public String getTokenExceptNavi(String token) {
        return this.tokenParser.getTokenExceptNavi(token);
    }

    public List<String> fetchAllNaviURLs(String token) {
        List<String> naviUrlList = ConnectionService.getInstance().getUrlCenter().getNaviUrlList();
        this.enableHttpDns = HttpDnsManager.getInstance().shouldEnableHttpDns(naviUrlList);
        FwLog.write(4, 0, FwLog.LogTag.L_NAVI_INFO_S.getTag(), "token|navis", token, SystemUtils.listToString(naviUrlList));
        return naviUrlList;
    }

    private void detectNaviIfNeed(Context context) {
        NetDetection.detectNavi(context, false, new NetDetection.DetectionCallback() { // from class: io.rong.imlib.navigation.NavigationClient.1
            @Override // io.rong.imlib.navigation.NetDetection.DetectionCallback
            public void onSuccess(String navi, String ip, String net2) {
                NavigationClient.this.cachedDdResolveIp = ip;
                FwLog.write(2, 0, FwLog.LogTag.L_DETECT_NAVI_S.getTag(), "navi|ip|net", navi, ip, net2);
            }

            @Override // io.rong.imlib.navigation.NetDetection.DetectionCallback
            public void onError() {
                RLog.e(NavigationClient.TAG, "detectNaviIfNeed onError");
            }
        });
    }

    public boolean isNaviCacheValid(Context context, String appKey, final String token) {
        return NavigationCacheHelper.isCacheValid(context, appKey, token, ConnectionService.getInstance().getUrlCenter().getNaviUrlListString());
    }

    public boolean isMPOpened(Context context) {
        return NavigationCacheHelper.isMPOpened(context);
    }

    public boolean isGROpened(Context context) {
        return NavigationCacheHelper.isGetRemoteEnabled(context);
    }

    public int getGroupMessageLimit(Context context) {
        return NavigationCacheHelper.getGroupMessageLimit(context);
    }

    public boolean isUSOpened(Context context) {
        return NavigationCacheHelper.isUSOpened(context);
    }

    public String getUserId(Context context) {
        return NavigationCacheHelper.getUserId(context);
    }

    public boolean isRepairMsgEnabled(Context context) {
        return NavigationCacheHelper.isRepairMsgEnabled(context);
    }

    public boolean isUltraGroupEnabled(Context context) {
        return NavigationCacheHelper.isUltraGroupEnabled(context);
    }

    public boolean isUserProfileEnabled(Context context) {
        return NavigationCacheHelper.isUserProfileEnabled(context);
    }

    public int getEnableChatroomZipConfig(Context context) {
        return NavigationCacheHelper.getEnableChatroomZipConfig(context);
    }

    public int getSubscribeDriven(Context context) {
        return NavigationCacheHelper.getSubscribeDriven(context);
    }

    public int getEventDriven(Context context) {
        return NavigationCacheHelper.getEventDriven(context);
    }

    public boolean isEntrustGroupNotify(Context context) {
        return NavigationCacheHelper.isEntrustGroupNotify(context);
    }

    public void requestCmpIfNeed(Context context, final String appKey, final String token) {
        if (NavigationCacheHelper.isCacheTimeout(context)) {
            this.executor.execute(new Runnable() { // from class: io.rong.imlib.navigation.NavigationClient$$ExternalSyntheticLambda0
                @Override // java.lang.Runnable
                public final void run() {
                    this.f$0.m425x9f399bcc(appKey, token);
                }
            });
        }
    }

    /* renamed from: lambda$requestCmpIfNeed$1$io-rong-imlib-navigation-NavigationClient, reason: not valid java name */
    /* synthetic */ void m425x9f399bcc(String str, String str2) {
        requestNavi(str, str2, true);
    }

    public void clearCacheTime(Context context) {
        NavigationCacheHelper.updateTime(context, 0L);
    }

    public String getVoIPCallInfo(Context context) {
        return NavigationCacheHelper.getVoIPCallInfo(context);
    }

    public int getIPType(Context context) {
        return NavigationCacheHelper.getIPType(context);
    }

    public boolean getAIBusinessTypeSub(Context context) {
        return (NavigationCacheHelper.getAIBusinessTypeSub(context) & 1) == 1;
    }

    public int getMessageModifiableMinutes(Context context) {
        return NavigationCacheHelper.getMessageModifiableMinutes(context);
    }

    public String getNavPreferenceValue(Context context, String key) {
        return NavigationCacheHelper.getNavigationPreferenceValue(context, key);
    }

    public List<FilePlatformInfo> getMediaServerConfigs(Context context) {
        return NavigationCacheHelper.getMediaServerCache(context);
    }

    public boolean isGetRemoteHistoryEnabled(Context context) {
        return NavigationCacheHelper.isGetRemoteEnabled(context);
    }

    public boolean isChatroomHistoryEnabled(Context context) {
        return NavigationCacheHelper.isChatroomHistoryEnabled(context);
    }

    public boolean isGzipEnabled(Context context) {
        return NavigationCacheHelper.isGzipEnabled(context);
    }

    public boolean isUserSettingsEnabled(Context context) {
        return NavigationCacheHelper.isUSOpened(context);
    }

    public int getUGDriven(Context context) {
        return NavigationCacheHelper.getUGDriven(context);
    }

    public boolean isOpenDefaultChannel(Context context) {
        int value = UGDrivenOption.DefaultChannel.getValue();
        return (getUGDriven(context) & value) == value;
    }

    public String getUploadLogConfigInfo(Context context) {
        return NavigationCacheHelper.getRealTimeLogConfig(context);
    }

    public List<ServerAddressData> getUploadLogConfigAddressDataList(Context context) {
        return NavigationCacheHelper.getRealTimeLogAddressDataList(context);
    }

    public List<ServerAddressData> getStatsAddressDataList(Context context) {
        return NavigationCacheHelper.getStatsAddressDataList(context);
    }

    public SlowTaskConfig getSlowTaskConfig(Context context) {
        return NavigationCacheHelper.getSlowTaskConfig(context);
    }

    public boolean getUnreadCountDroveByServer(Context context) {
        return NavigationCacheHelper.unreadCountDroveByServer(context);
    }

    public String getStatusServer() {
        return NavigationCacheHelper.getStatisticsServer(this.context);
    }

    private static class SingletonHolder {
        private static final NavigationClient sIns = new NavigationClient();

        private SingletonHolder() {
        }
    }

    private void notifyNaviCacheEvent(final String token) {
        List<String> listFetchAllNaviURLs = fetchAllNaviURLs(token);
        if (listFetchAllNaviURLs == null || listFetchAllNaviURLs.size() <= 0) {
            return;
        }
        QAStatisticsHelper.INSTANCE.notifyNaviCompleteFromCache(getUrlStr(listFetchAllNaviURLs.get(0)), new HttpDnsOption());
    }

    boolean oldNaviExist() {
        return NavigationCacheHelper.oldNaviExist(this.context);
    }

    public String getRcNaviWholeJson() {
        return NavigationCacheHelper.getRcNaviWholeJson(this.context);
    }

    private String generateRequestId() {
        String strReplace = UUID.randomUUID().toString().replace("-", "");
        return strReplace.length() > 36 ? strReplace.substring(0, 36) : strReplace;
    }

    public void setEnv(String env) {
        this.env = env;
    }

    public String getEnv() {
        return this.env;
    }
}
