package com.mobile.auth.c;

import android.content.Context;
import android.net.Network;
import android.text.TextUtils;
import androidx.vectordrawable.graphics.drawable.PathInterpolatorCompat;
import com.alibaba.sdk.android.oss.signer.SignParameters;
import com.google.common.net.HttpHeaders;
import com.mobile.auth.gatewayauth.ExceptionProcessor;
import io.rong.imlib.filetransfer.download.BaseRequest;
import java.io.BufferedOutputStream;
import java.io.BufferedReader;
import java.io.DataOutputStream;
import java.io.IOException;
import java.io.InputStream;
import java.io.InputStreamReader;
import java.net.HttpURLConnection;
import java.net.SocketTimeoutException;
import java.net.URL;
import java.net.UnknownHostException;
import java.util.List;
import java.util.Map;
import javax.net.ssl.HostnameVerifier;
import javax.net.ssl.HttpsURLConnection;
import javax.net.ssl.SSLSession;

/* loaded from: classes2.dex */
public class i {
    private static final String a = "i";

    public static h a(Context context, HttpURLConnection httpURLConnection) {
        String str;
        try {
            h hVar = new h();
            try {
                Map<String, List<String>> headerFields = httpURLConnection.getHeaderFields();
                List<String> list = headerFields.get("Log-Level");
                if (list != null && !list.isEmpty()) {
                    for (int i = 0; i < list.size(); i++) {
                        String str2 = list.get(0);
                        if (!TextUtils.isEmpty(str2)) {
                            com.mobile.auth.b.e.b(context, str2);
                        }
                    }
                }
                List<String> list2 = headerFields.get("dm");
                if (list2 != null && !list2.isEmpty() && (str = list2.get(0)) != null && (str.equals("1") || str.equals("2"))) {
                    String strH = k.h(context);
                    if (!TextUtils.isEmpty(strH) && !strH.equals(str)) {
                        hVar.b = true;
                    }
                }
                List<String> list3 = headerFields.get("p-ikgx");
                if (list3 != null && !list3.isEmpty()) {
                    String str3 = list3.get(0);
                    if (!TextUtils.isEmpty(str3)) {
                        hVar.a = str3;
                    }
                }
            } catch (Throwable th) {
                th.printStackTrace();
            }
            return hVar;
        } catch (Throwable th2) {
            try {
                ExceptionProcessor.processException(th2);
                return null;
            } catch (Throwable th3) {
                ExceptionProcessor.processException(th3);
                return null;
            }
        }
    }

    /* JADX WARN: Multi-variable type inference failed */
    /* JADX WARN: Not initialized variable reg: 18, insn: 0x019e: MOVE (r7 I:??[OBJECT, ARRAY]) = (r18 I:??[OBJECT, ARRAY]), block:B:98:0x019e */
    /* JADX WARN: Removed duplicated region for block: B:106:0x01ea A[Catch: all -> 0x02ef, TRY_ENTER, TryCatch #10 {all -> 0x02ef, blocks: (B:91:0x0190, B:93:0x0195, B:136:0x029e, B:108:0x01ef, B:106:0x01ea, B:115:0x0237, B:145:0x02e7, B:147:0x02ec), top: B:173:0x002c }] */
    /* JADX WARN: Removed duplicated region for block: B:108:0x01ef A[Catch: all -> 0x02ef, PHI: r2
  0x01ef: PHI (r2v18 java.io.InputStream) = (r2v11 java.io.InputStream), (r2v12 java.io.InputStream), (r2v19 java.io.InputStream) binds: [B:107:0x01ed, B:116:0x023a, B:137:0x02a1] A[DONT_GENERATE, DONT_INLINE], TRY_LEAVE, TryCatch #10 {all -> 0x02ef, blocks: (B:91:0x0190, B:93:0x0195, B:136:0x029e, B:108:0x01ef, B:106:0x01ea, B:115:0x0237, B:145:0x02e7, B:147:0x02ec), top: B:173:0x002c }] */
    /* JADX WARN: Removed duplicated region for block: B:115:0x0237 A[Catch: all -> 0x02ef, TRY_ENTER, TRY_LEAVE, TryCatch #10 {all -> 0x02ef, blocks: (B:91:0x0190, B:93:0x0195, B:136:0x029e, B:108:0x01ef, B:106:0x01ea, B:115:0x0237, B:145:0x02e7, B:147:0x02ec), top: B:173:0x002c }] */
    /* JADX WARN: Removed duplicated region for block: B:125:0x0246 A[Catch: all -> 0x023d, TRY_ENTER, TryCatch #21 {all -> 0x023d, blocks: (B:125:0x0246, B:126:0x0284, B:128:0x028a, B:130:0x028f, B:129:0x028d, B:104:0x01aa, B:113:0x01f7), top: B:173:0x002c }] */
    /* JADX WARN: Removed duplicated region for block: B:128:0x028a A[Catch: all -> 0x023d, TryCatch #21 {all -> 0x023d, blocks: (B:125:0x0246, B:126:0x0284, B:128:0x028a, B:130:0x028f, B:129:0x028d, B:104:0x01aa, B:113:0x01f7), top: B:173:0x002c }] */
    /* JADX WARN: Removed duplicated region for block: B:129:0x028d A[Catch: all -> 0x023d, TryCatch #21 {all -> 0x023d, blocks: (B:125:0x0246, B:126:0x0284, B:128:0x028a, B:130:0x028f, B:129:0x028d, B:104:0x01aa, B:113:0x01f7), top: B:173:0x002c }] */
    /* JADX WARN: Removed duplicated region for block: B:134:0x0299 A[Catch: all -> 0x029c, TRY_LEAVE, TryCatch #19 {all -> 0x029c, blocks: (B:132:0x0294, B:134:0x0299), top: B:182:0x0294 }] */
    /* JADX WARN: Removed duplicated region for block: B:136:0x029e A[Catch: all -> 0x02ef, TRY_ENTER, TRY_LEAVE, TryCatch #10 {all -> 0x02ef, blocks: (B:91:0x0190, B:93:0x0195, B:136:0x029e, B:108:0x01ef, B:106:0x01ea, B:115:0x0237, B:145:0x02e7, B:147:0x02ec), top: B:173:0x002c }] */
    /* JADX WARN: Removed duplicated region for block: B:145:0x02e7 A[Catch: all -> 0x02ef, TRY_ENTER, TryCatch #10 {all -> 0x02ef, blocks: (B:91:0x0190, B:93:0x0195, B:136:0x029e, B:108:0x01ef, B:106:0x01ea, B:115:0x0237, B:145:0x02e7, B:147:0x02ec), top: B:173:0x002c }] */
    /* JADX WARN: Removed duplicated region for block: B:147:0x02ec A[Catch: all -> 0x02ef, TRY_LEAVE, TryCatch #10 {all -> 0x02ef, blocks: (B:91:0x0190, B:93:0x0195, B:136:0x029e, B:108:0x01ef, B:106:0x01ea, B:115:0x0237, B:145:0x02e7, B:147:0x02ec), top: B:173:0x002c }] */
    /* JADX WARN: Removed duplicated region for block: B:154:0x02f9 A[Catch: all -> 0x02fc, TRY_LEAVE, TryCatch #18 {all -> 0x02fc, blocks: (B:152:0x02f4, B:154:0x02f9), top: B:180:0x02f4 }] */
    /* JADX WARN: Removed duplicated region for block: B:180:0x02f4 A[EXC_TOP_SPLITTER, SYNTHETIC] */
    /* JADX WARN: Removed duplicated region for block: B:182:0x0294 A[EXC_TOP_SPLITTER, SYNTHETIC] */
    /* JADX WARN: Removed duplicated region for block: B:91:0x0190 A[Catch: all -> 0x02ef, TRY_ENTER, TryCatch #10 {all -> 0x02ef, blocks: (B:91:0x0190, B:93:0x0195, B:136:0x029e, B:108:0x01ef, B:106:0x01ea, B:115:0x0237, B:145:0x02e7, B:147:0x02ec), top: B:173:0x002c }] */
    /* JADX WARN: Removed duplicated region for block: B:93:0x0195 A[Catch: all -> 0x02ef, TRY_LEAVE, TryCatch #10 {all -> 0x02ef, blocks: (B:91:0x0190, B:93:0x0195, B:136:0x029e, B:108:0x01ef, B:106:0x01ea, B:115:0x0237, B:145:0x02e7, B:147:0x02ec), top: B:173:0x002c }] */
    /* JADX WARN: Type inference failed for: r2v0, types: [android.net.Network] */
    /* JADX WARN: Type inference failed for: r2v13, types: [java.io.InputStream] */
    /* JADX WARN: Type inference failed for: r2v15 */
    /* JADX WARN: Type inference failed for: r2v20 */
    /* JADX WARN: Type inference failed for: r2v21 */
    /* JADX WARN: Type inference failed for: r2v4 */
    /* JADX WARN: Type inference failed for: r2v5 */
    /* JADX WARN: Type inference failed for: r6v0, types: [java.lang.String] */
    /* JADX WARN: Type inference failed for: r6v17 */
    /* JADX WARN: Type inference failed for: r6v4 */
    /* JADX WARN: Type inference failed for: r6v7, types: [java.io.BufferedReader] */
    /* JADX WARN: Type inference failed for: r6v8, types: [java.io.BufferedReader] */
    /*
        Code decompiled incorrectly, please refer to instructions dump.
    */
    public static n a(Context context, String str, String str2, Network network, String str3, String str4, boolean z) {
        InputStream inputStream;
        String str5;
        ?? r2;
        InputStream inputStream2;
        BufferedReader bufferedReader;
        String str6;
        String str7;
        HttpsURLConnection httpsURLConnection;
        String str8;
        String str9;
        int responseCode;
        InputStream inputStream3;
        BufferedReader bufferedReader2;
        ?? r22 = network;
        ?? r6 = "{\"result\":80005,\"msg\":\"Socket超时异常\"}";
        try {
            n nVar = new n();
            int i = com.mobile.auth.a.a.c;
            int i2 = PathInterpolatorCompat.MAX_NUM_POINTS;
            int i3 = i <= 0 ? 3000 : com.mobile.auth.a.a.c;
            if (com.mobile.auth.a.a.d > 0) {
                i2 = com.mobile.auth.a.a.d;
            }
            try {
                try {
                    try {
                        try {
                            try {
                                URL url = new URL(str);
                                httpsURLConnection = (HttpsURLConnection) (r22 != 0 ? r22.openConnection(url) : url.openConnection());
                                httpsURLConnection.setRequestProperty("accept", "*/*");
                                httpsURLConnection.setRequestMethod(BaseRequest.METHOD_POST);
                                httpsURLConnection.setDoOutput(true);
                                httpsURLConnection.setDoInput(true);
                                httpsURLConnection.setConnectTimeout(i3);
                                httpsURLConnection.setReadTimeout(i2);
                                httpsURLConnection.setUseCaches(false);
                                httpsURLConnection.setHostnameVerifier(a());
                                httpsURLConnection.addRequestProperty(HttpHeaders.ACCEPT_CHARSET, "UTF-8");
                                try {
                                    httpsURLConnection.addRequestProperty("deviceId", str3);
                                    httpsURLConnection.addRequestProperty("reqId", str4);
                                    try {
                                        if (TextUtils.isEmpty(str2)) {
                                            str9 = "2";
                                            httpsURLConnection.connect();
                                        } else {
                                            str9 = "2";
                                            DataOutputStream dataOutputStream = new DataOutputStream(new BufferedOutputStream(httpsURLConnection.getOutputStream()));
                                            dataOutputStream.write(str2.getBytes("UTF-8"));
                                            dataOutputStream.flush();
                                            dataOutputStream.close();
                                        }
                                        responseCode = httpsURLConnection.getResponseCode();
                                    } catch (UnknownHostException e) {
                                        e = e;
                                        str5 = str8;
                                    }
                                } catch (SocketTimeoutException e2) {
                                    e = e2;
                                    r2 = "{\"result\":80005,\"msg\":\"Socket超时异常\"}";
                                }
                            } catch (SocketTimeoutException e3) {
                                e = e3;
                                r2 = "{\"result\":80005,\"msg\":\"Socket超时异常\"}";
                            }
                        } catch (Throwable unused) {
                        }
                    } catch (UnknownHostException e4) {
                        e = e4;
                        str5 = "2";
                    }
                } catch (Throwable th) {
                    th = th;
                    if (r6 != 0) {
                    }
                    if (r22 != 0) {
                    }
                    throw th;
                }
            } catch (IOException e5) {
                e = e5;
                inputStream = null;
            } catch (Throwable th2) {
                th = th2;
                inputStream = null;
            }
            if (responseCode == 302) {
                URL url2 = new URL(httpsURLConnection.getHeaderField("Location"));
                HttpsURLConnection httpsURLConnection2 = (HttpsURLConnection) (r22 != 0 ? r22.openConnection(url2) : url2.openConnection());
                httpsURLConnection2.setRequestProperty("accept", "*/*");
                httpsURLConnection2.setRequestMethod(BaseRequest.METHOD_GET);
                httpsURLConnection2.setConnectTimeout(i3);
                httpsURLConnection2.setReadTimeout(i2);
                httpsURLConnection2.setUseCaches(false);
                httpsURLConnection2.addRequestProperty(HttpHeaders.ACCEPT_CHARSET, "UTF-8");
                httpsURLConnection2.connect();
            } else {
                r2 = 200;
                long jCurrentTimeMillis = 0;
                if (responseCode == 200) {
                    inputStream = httpsURLConnection.getInputStream();
                    try {
                        StringBuilder sb = new StringBuilder();
                        bufferedReader = new BufferedReader(new InputStreamReader(inputStream));
                        while (true) {
                            try {
                                try {
                                    String line = bufferedReader.readLine();
                                    if (line == null) {
                                        break;
                                    }
                                    sb.append(line).append(SignParameters.NEW_LINE);
                                } catch (UnknownHostException e6) {
                                    e = e6;
                                    str5 = str9;
                                }
                            } catch (SocketTimeoutException e7) {
                                e = e7;
                                inputStream2 = inputStream;
                                str7 = "{\"result\":80005,\"msg\":\"Socket超时异常\"}";
                                r6 = bufferedReader;
                                try {
                                    nVar.b = str7;
                                    com.mobile.auth.a.a.a(a, "sendRequest SocketTimeoutException-preauth-" + e.getMessage(), e);
                                    com.mobile.auth.b.e.a(str4).h("doPost SocketTimeoutException -- " + e.getMessage());
                                    if (r6 != 0) {
                                    }
                                    if (inputStream2 != null) {
                                    }
                                    return nVar;
                                } catch (Throwable th3) {
                                    th = th3;
                                    r22 = inputStream2;
                                    if (r6 != 0) {
                                        try {
                                            r6.close();
                                        } catch (Throwable unused2) {
                                            throw th;
                                        }
                                    }
                                    if (r22 != 0) {
                                        r22.close();
                                    }
                                    throw th;
                                }
                            } catch (IOException e8) {
                                e = e8;
                                nVar.b = "{\"result\":80007,\"msg\":\"IO异常\"}";
                                com.mobile.auth.a.a.a(a, "sendRequest IOException-preauth-" + e.getMessage(), e);
                                com.mobile.auth.b.e.a(str4).h("doPost IOException -- " + e.getMessage());
                                if (bufferedReader != null) {
                                    bufferedReader.close();
                                }
                                if (inputStream != null) {
                                }
                                return nVar;
                            } catch (Throwable th4) {
                                th = th4;
                                nVar.b = "{\"result\":80001,\"msg\":\"请求异常\"}";
                                com.mobile.auth.a.a.a(a, "sendRequest Throwable-preauth-" + th.getMessage(), th);
                                com.mobile.auth.b.e.a(str4).h("doPost Throwable -- " + th.getMessage());
                                if (bufferedReader != null) {
                                    bufferedReader.close();
                                }
                                if (inputStream != null) {
                                }
                                return nVar;
                            }
                        }
                        nVar.b = sb.toString();
                        h hVarA = a(context, httpsURLConnection);
                        if (hVarA.b && z) {
                            if (str.contains("card.e.189.cn")) {
                                nVar.e = "1";
                                str5 = str9;
                            } else {
                                str5 = str9;
                                try {
                                    nVar.e = str5;
                                } catch (UnknownHostException e9) {
                                    e = e9;
                                    if (!z) {
                                        nVar.b = "{\"result\":80006,\"msg\":\"域名解析异常\"}";
                                        com.mobile.auth.a.a.a(a, "sendRequest UnknownHostException-preauth-" + e.getMessage(), e);
                                        com.mobile.auth.b.e.a(str4).h("doPost UnknownHostException -- " + e.getMessage());
                                    }
                                    if (str.contains("card.e.189.cn")) {
                                        nVar.e = "1";
                                    } else {
                                        nVar.e = str5;
                                    }
                                    nVar.d = true;
                                    if (bufferedReader != null) {
                                        try {
                                            bufferedReader.close();
                                        } catch (Throwable unused3) {
                                            if (bufferedReader != null) {
                                            }
                                            if (inputStream != null) {
                                            }
                                            return nVar;
                                        }
                                    }
                                    if (inputStream != null) {
                                        inputStream.close();
                                    }
                                    if (bufferedReader != null) {
                                        bufferedReader.close();
                                    }
                                    if (inputStream != null) {
                                        inputStream.close();
                                    }
                                    return nVar;
                                }
                            }
                            nVar.d = true;
                        } else {
                            str5 = str9;
                        }
                        com.mobile.auth.b.e.a(str4).g(hVarA.a);
                        if (!z) {
                            if (!str.contains("id6.me")) {
                                k.a(context, str5);
                                jCurrentTimeMillis = System.currentTimeMillis();
                            }
                            k.a(context, jCurrentTimeMillis);
                        }
                        inputStream3 = inputStream;
                        bufferedReader2 = bufferedReader;
                        if (bufferedReader2 != null) {
                            bufferedReader2.close();
                        }
                        if (inputStream3 != null) {
                            inputStream3.close();
                        }
                    } catch (SocketTimeoutException e10) {
                        e = e10;
                        inputStream2 = inputStream;
                        str6 = "{\"result\":80005,\"msg\":\"Socket超时异常\"}";
                        r6 = 0;
                        str7 = str6;
                        nVar.b = str7;
                        com.mobile.auth.a.a.a(a, "sendRequest SocketTimeoutException-preauth-" + e.getMessage(), e);
                        com.mobile.auth.b.e.a(str4).h("doPost SocketTimeoutException -- " + e.getMessage());
                        if (r6 != 0) {
                        }
                        if (inputStream2 != null) {
                        }
                        return nVar;
                    } catch (UnknownHostException e11) {
                        e = e11;
                        str5 = str9;
                        bufferedReader = null;
                        if (!z) {
                        }
                        if (str.contains("card.e.189.cn")) {
                        }
                        nVar.d = true;
                        if (bufferedReader != null) {
                        }
                        if (inputStream != null) {
                        }
                        if (bufferedReader != null) {
                        }
                        if (inputStream != null) {
                        }
                        return nVar;
                    } catch (IOException e12) {
                        e = e12;
                        bufferedReader = null;
                        nVar.b = "{\"result\":80007,\"msg\":\"IO异常\"}";
                        com.mobile.auth.a.a.a(a, "sendRequest IOException-preauth-" + e.getMessage(), e);
                        com.mobile.auth.b.e.a(str4).h("doPost IOException -- " + e.getMessage());
                        if (bufferedReader != null) {
                        }
                        if (inputStream != null) {
                        }
                        return nVar;
                    } catch (Throwable th5) {
                        th = th5;
                        bufferedReader = null;
                        nVar.b = "{\"result\":80001,\"msg\":\"请求异常\"}";
                        com.mobile.auth.a.a.a(a, "sendRequest Throwable-preauth-" + th.getMessage(), th);
                        com.mobile.auth.b.e.a(str4).h("doPost Throwable -- " + th.getMessage());
                        if (bufferedReader != null) {
                        }
                        if (inputStream != null) {
                        }
                        return nVar;
                    }
                    return nVar;
                }
                str5 = str9;
                try {
                    try {
                        if (!z) {
                            k.a(context, 0L);
                            nVar.b = "{\"result\":80005,\"msg\":\"Socket超时异常\"}";
                            return nVar;
                        }
                        if (str.contains("card.e.189.cn")) {
                            nVar.e = "1";
                        } else {
                            nVar.e = str5;
                        }
                        nVar.d = true;
                    } catch (UnknownHostException e13) {
                        e = e13;
                        inputStream = null;
                        bufferedReader = null;
                        if (!z) {
                        }
                        if (str.contains("card.e.189.cn")) {
                        }
                        nVar.d = true;
                        if (bufferedReader != null) {
                        }
                        if (inputStream != null) {
                        }
                        if (bufferedReader != null) {
                        }
                        if (inputStream != null) {
                        }
                        return nVar;
                    }
                } catch (SocketTimeoutException e14) {
                    e = e14;
                    inputStream2 = null;
                    str6 = r2;
                    r6 = 0;
                    str7 = str6;
                    nVar.b = str7;
                    com.mobile.auth.a.a.a(a, "sendRequest SocketTimeoutException-preauth-" + e.getMessage(), e);
                    com.mobile.auth.b.e.a(str4).h("doPost SocketTimeoutException -- " + e.getMessage());
                    if (r6 != 0) {
                        r6.close();
                    }
                    if (inputStream2 != null) {
                        inputStream2.close();
                    }
                    return nVar;
                }
            }
            bufferedReader2 = null;
            inputStream3 = null;
            if (bufferedReader2 != null) {
            }
            if (inputStream3 != null) {
            }
            return nVar;
        } catch (Throwable th6) {
            try {
                ExceptionProcessor.processException(th6);
                return null;
            } catch (Throwable th7) {
                ExceptionProcessor.processException(th7);
                return null;
            }
        }
    }

    /* JADX WARN: Removed duplicated region for block: B:60:0x00fa A[Catch: Exception -> 0x00f6, all -> 0x011c, TryCatch #7 {Exception -> 0x00f6, blocks: (B:56:0x00f2, B:60:0x00fa, B:62:0x00ff), top: B:98:0x00f2 }] */
    /* JADX WARN: Removed duplicated region for block: B:62:0x00ff A[Catch: Exception -> 0x00f6, all -> 0x011c, TRY_LEAVE, TryCatch #7 {Exception -> 0x00f6, blocks: (B:56:0x00f2, B:60:0x00fa, B:62:0x00ff), top: B:98:0x00f2 }] */
    /* JADX WARN: Removed duplicated region for block: B:98:0x00f2 A[EXC_TOP_SPLITTER, SYNTHETIC] */
    /*
        Code decompiled incorrectly, please refer to instructions dump.
    */
    public static String a(Context context, String str, Network network) {
        InputStream inputStream;
        InputStreamReader inputStreamReader;
        BufferedReader bufferedReader;
        try {
            String str2 = "";
            int i = com.mobile.auth.a.a.c;
            int i2 = PathInterpolatorCompat.MAX_NUM_POINTS;
            int i3 = i <= 0 ? 3000 : com.mobile.auth.a.a.c;
            if (com.mobile.auth.a.a.d > 0) {
                i2 = com.mobile.auth.a.a.d;
            }
            try {
                URL url = new URL(str);
                HttpsURLConnection httpsURLConnection = (HttpsURLConnection) (network != null ? network.openConnection(url) : url.openConnection());
                httpsURLConnection.setRequestProperty("accept", "*/*");
                httpsURLConnection.setRequestProperty("connection", HttpHeaders.KEEP_ALIVE);
                httpsURLConnection.setRequestMethod(BaseRequest.METHOD_GET);
                httpsURLConnection.setDoOutput(false);
                httpsURLConnection.setDoInput(true);
                httpsURLConnection.setConnectTimeout(i3);
                httpsURLConnection.setReadTimeout(i2);
                httpsURLConnection.setUseCaches(false);
                httpsURLConnection.addRequestProperty(HttpHeaders.ACCEPT_CHARSET, "UTF-8");
                httpsURLConnection.connect();
                if (httpsURLConnection.getResponseCode() == 302) {
                    URL url2 = new URL(httpsURLConnection.getHeaderField("Location"));
                    httpsURLConnection = (HttpsURLConnection) (network != null ? network.openConnection(url2) : url2.openConnection());
                    httpsURLConnection.setRequestProperty("accept", "*/*");
                    httpsURLConnection.setRequestProperty("connection", HttpHeaders.KEEP_ALIVE);
                    httpsURLConnection.setRequestMethod(BaseRequest.METHOD_GET);
                    httpsURLConnection.setDoOutput(false);
                    httpsURLConnection.setDoInput(true);
                    httpsURLConnection.setConnectTimeout(i3);
                    httpsURLConnection.setReadTimeout(i2);
                    httpsURLConnection.setUseCaches(false);
                    httpsURLConnection.addRequestProperty(HttpHeaders.ACCEPT_CHARSET, "UTF-8");
                    httpsURLConnection.connect();
                }
                if (httpsURLConnection.getResponseCode() == 200) {
                    inputStream = httpsURLConnection.getInputStream();
                    try {
                        inputStreamReader = new InputStreamReader(inputStream);
                        try {
                            bufferedReader = new BufferedReader(inputStreamReader);
                            while (true) {
                                try {
                                    String line = bufferedReader.readLine();
                                    if (line == null) {
                                        break;
                                    }
                                    str2 = str2 + line;
                                } catch (Throwable th) {
                                    th = th;
                                    try {
                                        com.mobile.auth.a.a.a(a, "doGet error", th);
                                        if (bufferedReader != null) {
                                            try {
                                                bufferedReader.close();
                                            } catch (Exception e) {
                                                e = e;
                                                e.printStackTrace();
                                                return str2;
                                            }
                                        }
                                        if (inputStreamReader != null) {
                                            inputStreamReader.close();
                                        }
                                        if (inputStream != null) {
                                            inputStream.close();
                                        }
                                        return str2;
                                    } finally {
                                    }
                                }
                            }
                        } catch (Throwable th2) {
                            th = th2;
                            bufferedReader = null;
                            com.mobile.auth.a.a.a(a, "doGet error", th);
                            if (bufferedReader != null) {
                            }
                            if (inputStreamReader != null) {
                            }
                            if (inputStream != null) {
                            }
                            return str2;
                        }
                    } catch (Throwable th3) {
                        th = th3;
                        inputStreamReader = null;
                        bufferedReader = null;
                        com.mobile.auth.a.a.a(a, "doGet error", th);
                        if (bufferedReader != null) {
                        }
                        if (inputStreamReader != null) {
                        }
                        if (inputStream != null) {
                        }
                        return str2;
                    }
                } else {
                    inputStream = null;
                    inputStreamReader = null;
                    bufferedReader = null;
                }
                if (bufferedReader != null) {
                    try {
                        bufferedReader.close();
                    } catch (Exception e2) {
                        e = e2;
                        e.printStackTrace();
                        return str2;
                    }
                }
                if (inputStreamReader != null) {
                    inputStreamReader.close();
                }
                if (inputStream != null) {
                    inputStream.close();
                }
            } catch (Throwable th4) {
                th = th4;
                inputStream = null;
            }
            return str2;
        } catch (Throwable th5) {
            try {
                ExceptionProcessor.processException(th5);
                return null;
            } catch (Throwable th6) {
                ExceptionProcessor.processException(th6);
                return null;
            }
        }
    }

    public static final HostnameVerifier a() {
        try {
            return new HostnameVerifier() { // from class: com.mobile.auth.c.i.1
                @Override // javax.net.ssl.HostnameVerifier
                public boolean verify(String str, SSLSession sSLSession) {
                    try {
                        HostnameVerifier defaultHostnameVerifier = HttpsURLConnection.getDefaultHostnameVerifier();
                        if (!defaultHostnameVerifier.verify("id6.me", sSLSession)) {
                            if (!defaultHostnameVerifier.verify("card.e.189.cn", sSLSession)) {
                                return false;
                            }
                        }
                        return true;
                    } catch (Throwable th) {
                        try {
                            ExceptionProcessor.processException(th);
                            return false;
                        } catch (Throwable th2) {
                            ExceptionProcessor.processException(th2);
                            return false;
                        }
                    }
                }
            };
        } catch (Throwable th) {
            try {
                ExceptionProcessor.processException(th);
                return null;
            } catch (Throwable th2) {
                ExceptionProcessor.processException(th2);
                return null;
            }
        }
    }
}
