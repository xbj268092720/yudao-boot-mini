package com.mobile.auth.z;

import android.content.Context;
import android.net.Network;
import android.net.Uri;
import android.text.TextUtils;
import android.util.Base64;
import com.mobile.auth.gatewayauth.ExceptionProcessor;
import io.rong.imlib.filetransfer.download.BaseRequest;
import java.io.ByteArrayOutputStream;
import java.io.InputStream;
import java.net.HttpURLConnection;
import java.net.MalformedURLException;
import java.net.URL;
import java.security.cert.X509Certificate;
import java.util.HashMap;
import java.util.Iterator;
import javax.net.ssl.HostnameVerifier;
import javax.net.ssl.HttpsURLConnection;
import javax.net.ssl.SSLPeerUnverifiedException;
import javax.net.ssl.SSLSession;
import org.json.JSONObject;

/* loaded from: classes2.dex */
public final class n {
    public static boolean a = false;
    public static boolean b = false;

    class a implements HostnameVerifier {
        a() {
        }

        @Override // javax.net.ssl.HostnameVerifier
        public final boolean verify(String str, SSLSession sSLSession) {
            try {
                if (!TextUtils.isEmpty(str) && sSLSession != null) {
                    try {
                        return u.a(str, ((X509Certificate) sSLSession.getPeerCertificates()[0]).getSubjectDN().getName());
                    } catch (SSLPeerUnverifiedException unused) {
                        t.b();
                    }
                }
                return false;
            } catch (Throwable th) {
                ExceptionProcessor.processException(th);
                return false;
            }
        }
    }

    /* JADX WARN: Removed duplicated region for block: B:31:0x004b A[Catch: Exception -> 0x004e, TRY_LEAVE, TryCatch #0 {Exception -> 0x004e, blocks: (B:29:0x0046, B:31:0x004b), top: B:37:0x0046 }] */
    /* JADX WARN: Removed duplicated region for block: B:37:0x0046 A[EXC_TOP_SPLITTER, SYNTHETIC] */
    /*
        Code decompiled incorrectly, please refer to instructions dump.
    */
    private static String a(InputStream inputStream) throws Throwable {
        ByteArrayOutputStream byteArrayOutputStream;
        Throwable th;
        try {
            try {
                byteArrayOutputStream = new ByteArrayOutputStream();
                try {
                    try {
                        byte[] bArr = new byte[1024];
                        while (true) {
                            int i = inputStream.read(bArr);
                            if (i == -1) {
                                break;
                            }
                            byteArrayOutputStream.write(bArr, 0, i);
                        }
                        String str = new String(byteArrayOutputStream.toByteArray());
                        try {
                            byteArrayOutputStream.close();
                            if (inputStream != null) {
                                inputStream.close();
                            }
                        } catch (Exception unused) {
                        }
                        return str;
                    } catch (Exception unused2) {
                        t.b();
                        if (byteArrayOutputStream != null) {
                            try {
                                byteArrayOutputStream.close();
                            } catch (Exception unused3) {
                                return null;
                            }
                        }
                        if (inputStream != null) {
                            inputStream.close();
                        }
                        return null;
                    }
                } catch (Throwable th2) {
                    th = th2;
                    if (byteArrayOutputStream != null) {
                        try {
                            byteArrayOutputStream.close();
                        } catch (Exception unused4) {
                            throw th;
                        }
                    }
                    if (inputStream != null) {
                        inputStream.close();
                    }
                    throw th;
                }
            } catch (Throwable th3) {
                ExceptionProcessor.processException(th3);
                return null;
            }
        } catch (Exception unused5) {
            byteArrayOutputStream = null;
        } catch (Throwable th4) {
            byteArrayOutputStream = null;
            th = th4;
            if (byteArrayOutputStream != null) {
            }
            if (inputStream != null) {
            }
            throw th;
        }
    }

    private static String a(String str) {
        try {
            return str.contains(":") ? "[" + str + "]" : str;
        } catch (Throwable th) {
            ExceptionProcessor.processException(th);
            return null;
        }
    }

    public final String a(Context context, String str, HashMap<String, String> map, Object obj) {
        HttpsURLConnection httpsURLConnection;
        String queryParameter;
        String strReplaceFirst = str;
        try {
            long jCurrentTimeMillis = System.currentTimeMillis();
            String host = "";
            try {
                host = new URL(strReplaceFirst).getHost();
            } catch (MalformedURLException unused) {
                t.b();
            }
            if (host.contains(e.d()) && b && a) {
                if (!TextUtils.isEmpty(u.a)) {
                    strReplaceFirst = strReplaceFirst.replaceFirst(e.d(), a(u.a));
                }
                b = false;
            }
            String strReplaceFirst2 = strReplaceFirst;
            try {
                URL url = new URL(strReplaceFirst2);
                httpsURLConnection = (HttpsURLConnection) (obj != null ? ((Network) obj).openConnection(url) : url.openConnection());
            } catch (Exception e) {
                e = e;
                httpsURLConnection = null;
            }
            try {
                httpsURLConnection.setDoInput(true);
                httpsURLConnection.setDoOutput(false);
                httpsURLConnection.setUseCaches(false);
                httpsURLConnection.setInstanceFollowRedirects(false);
                httpsURLConnection.setReadTimeout(10000);
                httpsURLConnection.setConnectTimeout(10000);
                httpsURLConnection.setRequestMethod(BaseRequest.METHOD_GET);
                httpsURLConnection.setHostnameVerifier(new a());
                p.a();
                httpsURLConnection.setInstanceFollowRedirects(true);
                HttpURLConnection.setFollowRedirects(true);
                if (map != null) {
                    for (Iterator<String> it = map.keySet().iterator(); it.hasNext(); it = it) {
                        String next = it.next();
                        httpsURLConnection.setRequestProperty(next, map.get(next));
                    }
                }
                httpsURLConnection.addRequestProperty("Connection", BaseRequest.CONNECTION_CLOSE);
                t.c("TAG\thttpsURLConnection.connect();\n");
                httpsURLConnection.connect();
                t.c("connect cost:" + (System.currentTimeMillis() - jCurrentTimeMillis));
                long jCurrentTimeMillis2 = System.currentTimeMillis();
                int responseCode = httpsURLConnection.getResponseCode();
                t.c("response cost:" + (System.currentTimeMillis() - jCurrentTimeMillis2));
                String string = httpsURLConnection.getURL().toString();
                if (string.contains("ret_url")) {
                    queryParameter = Uri.parse(new String(Base64.decode(Uri.parse(string).getQueryParameter("ret_url"), 0))).getQueryParameter("seq");
                    t.c("seq = " + queryParameter + "\nstatusCode = " + responseCode);
                } else {
                    queryParameter = "seqAndroidEmpty";
                }
                if (responseCode == 200) {
                    InputStream inputStream = httpsURLConnection.getInputStream();
                    String str2 = new String(a(inputStream));
                    httpsURLConnection.disconnect();
                    inputStream.close();
                    if (!TextUtils.isEmpty(str2)) {
                        JSONObject jSONObject = new JSONObject(str2);
                        if (TextUtils.isEmpty(jSONObject.optString("seq"))) {
                            jSONObject.put("seq", queryParameter);
                        }
                        return jSONObject.toString();
                    }
                    JSONObject jSONObject2 = new JSONObject();
                    jSONObject2.put("code", 410012);
                    jSONObject2.put("msg", "outputStr isEmpty");
                    jSONObject2.put("seq", queryParameter);
                    jSONObject2.put("data", "requestUrl:".concat(String.valueOf(strReplaceFirst2)));
                    return jSONObject2.toString();
                }
                if (responseCode != 302) {
                    JSONObject jSONObject3 = new JSONObject();
                    jSONObject3.put("code", 410010);
                    jSONObject3.put("msg", "https statusCode NOK ".concat(String.valueOf(responseCode)));
                    jSONObject3.put("data", "requestUrl:".concat(String.valueOf(strReplaceFirst2)));
                    return jSONObject3.toString();
                }
                String str3 = new String(httpsURLConnection.getHeaderField("Location"));
                t.c("statusCode == 302, redirectUrl is \n".concat(str3));
                t.c("System.currentTimeMillis() is  \n" + System.currentTimeMillis());
                httpsURLConnection.getInputStream().close();
                httpsURLConnection.disconnect();
                if (TextUtils.isEmpty(str3)) {
                    JSONObject jSONObject4 = new JSONObject();
                    jSONObject4.put("code", 410013);
                    jSONObject4.put("msg", "无跳转地址");
                    jSONObject4.put("data", host);
                    return jSONObject4.toString();
                }
                if (str3.startsWith(com.alipay.sdk.m.n.b.a)) {
                    return a(context, str3, map, obj);
                }
                JSONObject jSONObject5 = new JSONObject();
                jSONObject5.put("code", 410013);
                jSONObject5.put("msg", "无法跳转HTTP地址");
                jSONObject5.put("data", host);
                return jSONObject5.toString();
            } catch (Exception e2) {
                e = e2;
                try {
                    httpsURLConnection.getInputStream().close();
                    httpsURLConnection.disconnect();
                } catch (Exception unused2) {
                }
                int iE = v.e();
                t.c("\n■★■★■★■★■★■★■★■★■★■\n iRetry = >" + iE + " \n   e-->" + e + "\n ■★■★■★■★■★■★■★■★■★■\n");
                t.b();
                String message = e.getMessage();
                if (message == null || iE >= v.d()) {
                    try {
                        t.c("catch (Exception e) is  ".concat(String.valueOf(e)));
                        JSONObject jSONObject6 = new JSONObject();
                        jSONObject6.put("code", 410011);
                        jSONObject6.put("msg", "https异常 : ".concat(String.valueOf(message)));
                        jSONObject6.put("data", "requestUrl->".concat(String.valueOf(strReplaceFirst2)));
                        return jSONObject6.toString();
                    } catch (Exception unused3) {
                        return null;
                    }
                }
                int iF = v.f();
                if (message.contains("resolve host")) {
                    if (host.contains(e.d()) || host.contains(e.e())) {
                        t.c("resolve host error: retry->" + iF + " times \ne_getMessage=" + message);
                        if (b && a && !TextUtils.isEmpty(u.a)) {
                            strReplaceFirst2 = strReplaceFirst2.replaceFirst(e.d(), a(u.a));
                        }
                        return a(context, strReplaceFirst2, map, obj);
                    }
                }
                if (message.contains("Failed to connect")) {
                    t.c("Failed to connect error: retry->" + iF + " times \ne_getMessage=" + message);
                    return a(context, strReplaceFirst2, map, obj);
                }
                t.c("other  error: retry->" + iF + " times \ne_getMessage=" + message);
                return a(context, strReplaceFirst2, map, obj);
            }
        } catch (Throwable th) {
            ExceptionProcessor.processException(th);
            return null;
        }
    }
}
