package com.alipay.face.network;

import android.text.TextUtils;
import androidx.media3.exoplayer.rtsp.RtspHeaders;
import com.alibaba.fastjson.JSONObject;
import com.alibaba.sdk.android.oss.common.RequestParameters;
import com.alipay.alipaysecuritysdk.common.model.DynamicModel;
import com.alipay.sdk.m.t.e;
import com.dtf.face.ToygerConfig;
import com.dtf.face.api.IDTResponseCode;
import com.dtf.face.log.RecordService;
import com.dtf.face.network.model.NetworkEnv;
import com.dtf.face.network.model.ZimResBase;
import com.dtf.face.thread.DTFVerifyRunnable;
import com.dtf.face.thread.ThreadControl;
import com.dtf.face.utils.ClientConfigUtil;
import com.dtf.face.utils.MiscUtil;
import java.io.IOException;
import java.net.SocketTimeoutException;
import java.net.URLEncoder;
import java.text.SimpleDateFormat;
import java.util.Arrays;
import java.util.Date;
import java.util.HashMap;
import java.util.Map;
import java.util.SimpleTimeZone;
import java.util.UUID;
import java.util.concurrent.TimeUnit;
import okhttp3.Call;
import okhttp3.ConnectionPool;
import okhttp3.Dispatcher;
import okhttp3.FormBody;
import okhttp3.OkHttpClient;
import okhttp3.Request;
import okhttp3.Response;
import okhttp3.ResponseBody;

/* loaded from: classes.dex */
public class PopNetHelper {
    public static String HOST = null;
    private static final int MAX_TIME_OUT_CONNECT = 20;
    private static final int MAX_TIME_OUT_READ = 20;
    private static final int MAX_TIME_OUT_WRITE = 20;
    public static final int NET_DOMAIN_EXCEPTION_CODE = -4;
    public static final int NET_EXCEPTION_CODE = -1;
    public static String appKey;
    public static String appSecret;

    public static class a extends DTFVerifyRunnable {
        public final /* synthetic */ NetworkEnv a;
        public final /* synthetic */ String b;
        public final /* synthetic */ String c;
        public final /* synthetic */ Map d;
        public final /* synthetic */ Object e;
        public final /* synthetic */ facadeverify.a f;

        /* renamed from: com.alipay.face.network.PopNetHelper$a$a, reason: collision with other inner class name */
        public class C0007a implements facadeverify.a {
            public C0007a() {
            }

            @Override // facadeverify.a
            public void onError(int i, String str, Object obj, String str2) {
                facadeverify.a aVar = a.this.f;
                if (aVar != null) {
                    aVar.onError(i, str, obj, str2);
                }
            }

            @Override // facadeverify.a
            public void onSuccess(int i, String str, Object obj, String str2) {
                facadeverify.a aVar = a.this.f;
                if (aVar != null) {
                    aVar.onSuccess(i, str, obj, str2);
                }
            }
        }

        /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
        public a(String str, NetworkEnv networkEnv, String str2, String str3, Map map, Object obj, facadeverify.a aVar) {
            super(str);
            this.a = networkEnv;
            this.b = str2;
            this.c = str3;
            this.d = map;
            this.e = obj;
            this.f = aVar;
        }

        @Override // com.dtf.face.thread.DTFVerifyRunnable, java.lang.Runnable
        public void run() {
            NetworkEnv networkEnv = this.a;
            PopNetHelper.sendAsynRequestInteli(networkEnv.getValidUrl(networkEnv.safUrl, ClientConfigUtil.getNeedBackupUrl(), false), this.a, this.b, this.c, this.d, this.e, new C0007a());
        }
    }

    public static class b implements facadeverify.a {
        public final /* synthetic */ facadeverify.a a;
        public final /* synthetic */ NetworkEnv b;
        public final /* synthetic */ String c;
        public final /* synthetic */ String d;
        public final /* synthetic */ Map e;

        public b(facadeverify.a aVar, NetworkEnv networkEnv, String str, String str2, Map map) {
            this.a = aVar;
            this.b = networkEnv;
            this.c = str;
            this.d = str2;
            this.e = map;
        }

        @Override // facadeverify.a
        public void onError(int i, String str, Object obj, String str2) {
            PopNetHelper.sendAsynRequestInteli(this.b.getValidUrl(str2, (i == -3 && ClientConfigUtil.getNeedBackupUrlWhenTimeout()) || (i != -3 && ClientConfigUtil.getNeedBackupUrl()), true), this.b, this.c, this.d, this.e, obj, this.a);
        }

        @Override // facadeverify.a
        public void onSuccess(int i, String str, Object obj, String str2) {
            if (PopNetHelper.isHttpServiceAvalible(i, str)) {
                this.a.onSuccess(i, str, obj, str2);
            } else {
                RecordService.getInstance().recordEvent(3, "domainException", "resContent", str, "url", str2);
                PopNetHelper.sendAsynRequestInteli(this.b.getValidUrl(str2, false, true), this.b, this.c, this.d, this.e, obj, this.a);
            }
        }
    }

    public static class c extends InnerNetCallback {
        public final /* synthetic */ facadeverify.a a;
        public final /* synthetic */ Object b;
        public final /* synthetic */ String c;
        public final /* synthetic */ String d;
        public final /* synthetic */ String e;

        public c(facadeverify.a aVar, Object obj, String str, String str2, String str3) {
            this.a = aVar;
            this.b = obj;
            this.c = str;
            this.d = str2;
            this.e = str3;
        }

        @Override // com.alipay.face.network.InnerNetCallback, okhttp3.Callback
        public void onFailure(Call call, IOException iOException) {
            facadeverify.a aVar = this.a;
            if (aVar != null) {
                aVar.onError(iOException instanceof SocketTimeoutException ? -3 : -1, iOException.getMessage(), this.b, this.c);
            }
        }

        @Override // com.alipay.face.network.InnerNetCallback, okhttp3.Callback
        public void onResponse(Call call, Response response) {
            JSONObject object;
            if (this.a != null) {
                ResponseBody responseBodyBody = response.body();
                String strString = responseBodyBody != null ? responseBodyBody.string() : "";
                if (strString.contains("InvalidTimeStamp.Expired")) {
                    strString = strString.replace("InvalidTimeStamp.Expired", IDTResponseCode.ZIM_RESPONSE_CLIENT_TIME_INVALID);
                }
                try {
                    if (!PopNetHelper.isNormalCertifyId(this.d) && !PopNetHelper.isNormalAction(this.e) && (object = JSONObject.parseObject(strString)) != null) {
                        String str = (String) object.get("ResultObject");
                        if (!TextUtils.isEmpty(str)) {
                            String strSd9 = PopNetHelper.sd9(str.getBytes(), this.d);
                            PopNetHelper.checkErrMsg(strSd9);
                            if (!TextUtils.isEmpty(strSd9)) {
                                object.put("ResultObject", (Object) JSONObject.parseObject(strSd9));
                                strString = object.toJSONString();
                            }
                        }
                    }
                } catch (Exception unused) {
                }
                this.a.onSuccess(response.code(), strString, this.b, this.c);
            }
        }
    }

    static {
        try {
            System.loadLibrary("aliyunaf");
        } catch (Throwable th) {
            RecordService.getInstance().recordException(th);
        }
        init();
    }

    /* JADX INFO: Access modifiers changed from: private */
    public static void checkErrMsg(String str) {
        if (str == null || !str.contains("D-T-F")) {
            return;
        }
        ToygerConfig.getInstance().addCodeMessage("NET_RESPONSE_INVALID", str.replaceAll("D-T-F", ""));
    }

    public static String computeSignature(Map<String, String> map, String str) {
        String[] strArr = (String[]) map.keySet().toArray(new String[0]);
        Arrays.sort(strArr);
        StringBuilder sb = new StringBuilder();
        boolean z = true;
        for (String str2 : strArr) {
            if (z) {
                z = false;
            } else {
                sb.append(com.alipay.sdk.m.w.a.p);
            }
            sb.append(encode(str2, str)).append("=").append(encode(map.get(str2), str));
        }
        StringBuilder sb2 = new StringBuilder("POST&");
        sb2.append(encode("/", str)).append(com.alipay.sdk.m.w.a.p);
        sb2.append(encode(sb.toString(), str));
        return getSignature(appKey, appSecret, com.alipay.sdk.m.w.a.p, sb2.toString().getBytes(str));
    }

    private static String encode(String str, String str2) {
        if (str == null) {
            return null;
        }
        return URLEncoder.encode(str, str2).replace("+", "%20").replace("*", "%2A").replace("%7E", "~");
    }

    private static String formatIso8601Date(Date date) {
        SimpleDateFormat simpleDateFormat = new SimpleDateFormat("yyyy-MM-dd'T'HH:mm:ss'Z'");
        simpleDateFormat.setTimeZone(new SimpleTimeZone(0, "GMT"));
        return simpleDateFormat.format(date);
    }

    public static native String getSignature(String str, String str2, String str3, byte[] bArr);

    private static void httpPost(String str, Map<String, String> map, Object obj, facadeverify.a aVar) {
        String str2 = map.get("Action");
        int timeoutFoInit = ("InitDevice".equals(str2) || "InitDeviceSecurity".equals(str2)) ? ToygerConfig.getInstance().getTimeoutFoInit() : ("VerifyDevice".equals(str2) || "VerifyDeviceSecurity".equals(str2)) ? ToygerConfig.getInstance().getTimeoutForVerify() : 20;
        int i = timeoutFoInit;
        OkHttpClient.Builder builder = new OkHttpClient.Builder();
        long j = timeoutFoInit;
        TimeUnit timeUnit = TimeUnit.SECONDS;
        OkHttpClient.Builder builderWriteTimeout = builder.connectTimeout(j, timeUnit).readTimeout(i, timeUnit).writeTimeout(i, timeUnit);
        if (ToygerConfig.getInstance().isOkHttpOpt()) {
            builderWriteTimeout.connectionPool(new ConnectionPool(3, 60L, TimeUnit.MICROSECONDS));
        } else {
            builderWriteTimeout.connectionPool(new ConnectionPool());
        }
        if (ClientConfigUtil.okhttpUseThreadPool()) {
            builderWriteTimeout.dispatcher(new Dispatcher(ThreadControl.getOKHttpExecutor()));
        } else {
            builderWriteTimeout.dispatcher(new Dispatcher());
        }
        OkHttpClient okHttpClientBuild = builderWriteTimeout.build();
        if (map.containsKey(RequestParameters.SIGNATURE)) {
            checkErrMsg(map.get(RequestParameters.SIGNATURE));
        }
        FormBody.Builder builder2 = new FormBody.Builder();
        for (Map.Entry<String, String> entry : map.entrySet()) {
            builder2.add(entry.getKey(), entry.getValue());
        }
        Request.Builder builder3 = new Request.Builder();
        if (!TextUtils.isEmpty(HOST)) {
            builder3 = builder3.addHeader(com.alipay.sdk.m.n.c.f, HOST);
        }
        okHttpClientBuild.newCall(builder3.url(str).post(builder2.build()).build()).enqueue(new c(aVar, obj, str, map.get("CertifyId"), map.get("Action")));
    }

    private static void init() {
        appKey = "ACSTQDkNtSMrZtwL";
        appSecret = "zXJ7QF79Oz";
        HOST = "";
    }

    /* JADX INFO: Access modifiers changed from: private */
    public static boolean isHttpServiceAvalible(int i, String str) {
        try {
            if (TextUtils.isEmpty(str) || str.contains("\"Code\":\"ServiceUnavailable\"")) {
                return false;
            }
            ZimResBase zimResBase = (ZimResBase) MiscUtil.json2Object(str, ZimResBase.class);
            if (zimResBase == null) {
                return true;
            }
            int i2 = Integer.parseInt(zimResBase.Code);
            return i2 < 500 || 2003 == i2;
        } catch (Throwable unused) {
            return true;
        }
    }

    /* JADX INFO: Access modifiers changed from: private */
    public static boolean isNormalAction(String str) {
        if (TextUtils.isEmpty(str)) {
            return true;
        }
        return !str.endsWith("Security");
    }

    public static boolean isNormalCertifyId(String str) {
        if (TextUtils.isEmpty(str)) {
            return true;
        }
        return DynamicModel.KEY_ABBR_DYNAMIC_NUM.equalsIgnoreCase(str.substring(str.length() - 1));
    }

    public static native String sd9(byte[] bArr, String str);

    public static native String se9(byte[] bArr, String str);

    public static void sendAsynRequest(NetworkEnv networkEnv, String str, String str2, Map<String, String> map, Object obj, facadeverify.a aVar) {
        ThreadControl.runOnMultiThread(new a("UploadDeviceInfos".equals(str) ? DTFVerifyRunnable.TYPE_LOG : DTFVerifyRunnable.TYPE_BIZ, networkEnv, str, str2, map, obj, aVar));
    }

    /* JADX INFO: Access modifiers changed from: private */
    public static void sendAsynRequestInteli(String str, NetworkEnv networkEnv, String str2, String str3, Map<String, String> map, Object obj, facadeverify.a aVar) {
        if (TextUtils.isEmpty(str)) {
            if (aVar != null) {
                aVar.onError(-4, "no available domain", obj, str);
                return;
            }
            return;
        }
        HashMap map2 = new HashMap();
        HashMap map3 = new HashMap();
        map3.putAll(map);
        if ("InitDevice".equals(str2) || "InitDeviceSecurity".equals(str2)) {
            try {
                if (!networkEnv.safUrl.equals(str)) {
                    map3.put("SuccessDegradeEndpoint", str);
                    RecordService recordService = RecordService.getInstance();
                    String[] strArr = new String[2];
                    strArr[0] = "currentDnsDomain";
                    strArr[1] = TextUtils.isEmpty(str) ? "NULL" : str;
                    recordService.recordEvent(4, "SuccessDegradeEndpoint", strArr);
                }
            } catch (Throwable th) {
                RecordService.getInstance().recordEvent(4, "domainException", "msg", RecordService.getStackTraceString(th));
            }
        }
        map2.put("AccessKeyId", appKey);
        map2.put("Format", "JSON");
        map2.put("SignatureMethod", "HMAC-SHA1");
        map2.put(RtspHeaders.TIMESTAMP, formatIso8601Date(new Date()));
        map2.put("SignatureVersion", "1.0");
        map2.put("SignatureNonce", UUID.randomUUID().toString());
        map2.put(e.g, str3);
        map2.put("Action", str2);
        map3.remove(RequestParameters.SIGNATURE);
        try {
            String str4 = (String) map3.get("CertifyId");
            if (isNormalCertifyId(str4) || isNormalAction(str2)) {
                for (Map.Entry entry : map3.entrySet()) {
                    String str5 = (String) entry.getKey();
                    String str6 = (String) entry.getValue();
                    if (!TextUtils.isEmpty(str5) && !TextUtils.isEmpty(str6)) {
                        map2.put(str5, str6);
                    }
                }
            } else {
                map2.put("SecurityType", DynamicModel.KEY_ABBR_ADYNAMIC_SWI);
                if (str4 != null && !TextUtils.isEmpty(str4)) {
                    map2.put("CertifyId", str4);
                    map3.remove("CertifyId");
                }
                String str7 = (String) map3.get("AppVersion");
                if (str7 != null && !TextUtils.isEmpty(str7)) {
                    map2.put("AppVersion", str7);
                    map3.remove("AppVersion");
                }
                String strSe9 = se9(MiscUtil.object2Json(map3).getBytes(), str4);
                if (strSe9 != null && !TextUtils.isEmpty(strSe9)) {
                    map2.put("RequestData", strSe9);
                }
            }
        } catch (Throwable unused) {
        }
        try {
            map2.put(RequestParameters.SIGNATURE, computeSignature(map2, "UTF-8"));
        } catch (Throwable unused2) {
            map2.put(RequestParameters.SIGNATURE, "null");
        }
        httpPost(str, map2, obj, new b(aVar, networkEnv, str2, str3, map));
    }
}
