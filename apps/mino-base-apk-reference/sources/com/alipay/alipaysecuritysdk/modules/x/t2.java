package com.alipay.alipaysecuritysdk.modules.x;

import android.content.Context;
import android.text.TextUtils;
import android.text.format.Time;
import android.util.Log;
import com.alipay.alipaysecuritysdk.modules.x.d2;
import com.google.common.net.HttpHeaders;
import io.rong.imlib.filetransfer.download.BaseRequest;
import java.io.ByteArrayOutputStream;
import java.io.EOFException;
import java.io.IOException;
import java.io.InputStream;
import java.io.OutputStream;
import java.net.ConnectException;
import java.net.SocketTimeoutException;
import java.net.URISyntaxException;
import java.net.URL;
import java.net.UnknownHostException;
import java.util.ArrayList;
import java.util.Iterator;
import java.util.List;
import java.util.Map;
import java.util.concurrent.Callable;
import java.util.regex.Matcher;
import java.util.zip.GZIPInputStream;
import javax.net.ssl.HttpsURLConnection;
import javax.net.ssl.SSLException;
import javax.net.ssl.SSLHandshakeException;
import javax.net.ssl.SSLPeerUnverifiedException;

/* compiled from: UrlConnectWorker.java */
/* loaded from: classes.dex */
public class t2 implements Callable<l2> {
    public int a = 0;
    public HttpsURLConnection b = null;
    public String c;
    public g2 d;
    public Context e;
    public i2 f;

    public t2(g2 g2Var, i2 i2Var) {
        this.d = g2Var;
        this.e = g2Var.c;
        this.f = i2Var;
    }

    public final void a() throws Exception {
        HttpsURLConnection httpsURLConnectionD = d();
        ArrayList<c2> arrayList = this.f.d;
        if (arrayList != null && !arrayList.isEmpty()) {
            Iterator<c2> it = arrayList.iterator();
            while (it.hasNext()) {
                c2 next = it.next();
                httpsURLConnectionD.setRequestProperty(next.a, next.b);
            }
        }
        httpsURLConnectionD.setRequestProperty("Accept-Encoding", BaseRequest.CONTENT_ENCODING_GZIP);
        httpsURLConnectionD.setRequestProperty("Connection", HttpHeaders.KEEP_ALIVE);
    }

    public l2 b(HttpsURLConnection httpsURLConnection) throws Throwable {
        int responseCode = httpsURLConnection.getResponseCode();
        String responseMessage = httpsURLConnection.getResponseMessage();
        if (responseCode != 200) {
            if (!(responseCode == 304)) {
                throw new e2(Integer.valueOf(responseCode), responseMessage);
            }
        }
        Log.d("HttpWorker", "开始handle，handleResponse-1," + Thread.currentThread().getId());
        j2 j2Var = null;
        ByteArrayOutputStream byteArrayOutputStream = null;
        if (httpsURLConnection.getResponseCode() == 200) {
            Log.d("HttpWorker", "200，开始处理，handleResponse-2,threadid = " + Thread.currentThread().getId());
            try {
                ByteArrayOutputStream byteArrayOutputStream2 = new ByteArrayOutputStream();
                try {
                    long jCurrentTimeMillis = System.currentTimeMillis();
                    a(httpsURLConnection, 0L, byteArrayOutputStream2);
                    byte[] byteArray = byteArrayOutputStream2.toByteArray();
                    this.d.g += System.currentTimeMillis() - jCurrentTimeMillis;
                    this.d.e += byteArray.length;
                    Log.i("HttpWorker", "res:" + byteArray.length);
                    j2Var = new j2(a(httpsURLConnection), responseCode, responseMessage, byteArray);
                    a(j2Var, httpsURLConnection);
                    try {
                        byteArrayOutputStream2.close();
                        Log.d("HttpWorker", "finally,handleResponse");
                    } catch (IOException e) {
                        throw new RuntimeException("ArrayOutputStream close error!", e.getCause());
                    }
                } catch (Throwable th) {
                    th = th;
                    byteArrayOutputStream = byteArrayOutputStream2;
                    if (byteArrayOutputStream != null) {
                        try {
                            byteArrayOutputStream.close();
                        } catch (IOException e2) {
                            throw new RuntimeException("ArrayOutputStream close error!", e2.getCause());
                        }
                    }
                    Log.d("HttpWorker", "finally,handleResponse");
                    throw th;
                }
            } catch (Throwable th2) {
                th = th2;
            }
        }
        return j2Var;
    }

    public final boolean c() throws Exception {
        d().getOutputStream().write(this.f.c);
        return true;
    }

    public final HttpsURLConnection d() throws Exception {
        HttpsURLConnection httpsURLConnection = this.b;
        if (httpsURLConnection != null) {
            return httpsURLConnection;
        }
        String str = this.f.b;
        if (TextUtils.isEmpty(str)) {
            throw new RuntimeException("url should not be null");
        }
        HttpsURLConnection httpsURLConnection2 = (HttpsURLConnection) new URL(str).openConnection();
        this.b = httpsURLConnection2;
        if (this.f.c != null) {
            httpsURLConnection2.setRequestMethod(BaseRequest.METHOD_POST);
        } else {
            httpsURLConnection2.setRequestMethod(BaseRequest.METHOD_GET);
        }
        this.b.setDoOutput(true);
        this.b.setDoInput(true);
        this.b.setConnectTimeout(30000);
        this.b.setReadTimeout(30000);
        return this.b;
    }

    public final String e() {
        if (!TextUtils.isEmpty(this.c)) {
            return this.c;
        }
        Map<String, String> map = this.f.e;
        String str = map == null ? null : map.get("operationType");
        this.c = str;
        return str;
    }

    public final s2 f() {
        this.f.getClass();
        return null;
    }

    /* JADX WARN: Removed duplicated region for block: B:18:0x003b  */
    /*
        Code decompiled incorrectly, please refer to instructions dump.
    */
    public void a(j2 j2Var, HttpsURLConnection httpsURLConnection) throws NumberFormatException {
        int iD;
        int iA;
        int iB;
        d2.a aVarC;
        int i;
        int i2;
        int i3;
        String str;
        String headerField = httpsURLConnection.getHeaderField("Cache-Control");
        if (!TextUtils.isEmpty(headerField)) {
            String[] strArrSplit = headerField.split("=");
            if (strArrSplit.length >= 2) {
                for (int i4 = 0; i4 < strArrSplit.length; i4++) {
                    try {
                        if ("max-age".equalsIgnoreCase(strArrSplit[i4]) && (str = strArrSplit[i4 + 1]) != null) {
                            try {
                                Long.parseLong(str);
                                break;
                            } catch (Exception unused) {
                                continue;
                            }
                        }
                    } catch (NumberFormatException e) {
                        Log.w("HttpWorker", e);
                    }
                }
            } else {
                String headerField2 = httpsURLConnection.getHeaderField("Expires");
                if (!TextUtils.isEmpty(headerField2)) {
                    Matcher matcher = d2.a.matcher(headerField2);
                    if (matcher.find()) {
                        iA = d2.a(matcher.group(1));
                        iB = d2.b(matcher.group(2));
                        iD = d2.d(matcher.group(3));
                        aVarC = d2.c(matcher.group(4));
                    } else {
                        Matcher matcher2 = d2.b.matcher(headerField2);
                        if (matcher2.find()) {
                            int iB2 = d2.b(matcher2.group(1));
                            int iA2 = d2.a(matcher2.group(2));
                            d2.a aVarC2 = d2.c(matcher2.group(3));
                            iD = d2.d(matcher2.group(4));
                            iA = iA2;
                            iB = iB2;
                            aVarC = aVarC2;
                        } else {
                            throw new IllegalArgumentException();
                        }
                    }
                    if (iD >= 2038) {
                        i2 = 0;
                        i3 = 2038;
                        i = 1;
                    } else {
                        i = iA;
                        i2 = iB;
                        i3 = iD;
                    }
                    Time time = new Time("UTC");
                    time.set(aVarC.c, aVarC.b, aVarC.a, i, i2, i3);
                    time.toMillis(false);
                    System.currentTimeMillis();
                }
            }
        }
        httpsURLConnection.getHeaderField("charset");
        httpsURLConnection.getHeaderField("Content-Type");
        System.currentTimeMillis();
    }

    @Override // java.util.concurrent.Callable
    /* renamed from: b, reason: merged with bridge method [inline-methods] */
    public l2 call() throws Throwable {
        byte[] bArr;
        try {
            if (h.c(this.e)) {
                f();
                a();
                long jCurrentTimeMillis = System.currentTimeMillis();
                c();
                this.d.a(System.currentTimeMillis() - jCurrentTimeMillis);
                l2 l2VarB = b(d());
                if (((l2VarB == null || (bArr = l2VarB.a) == null) ? -1L : bArr.length) == -1 && (l2VarB instanceof j2)) {
                    try {
                        Long.parseLong(((j2) l2VarB).b.a("Content-Length"));
                    } catch (Exception unused) {
                        Log.e("HttpWorker", "parse Content-Length error");
                    }
                }
                String str = this.f.b;
                if (str == null || TextUtils.isEmpty(e())) {
                    return l2VarB;
                }
                String str2 = str + "#" + e();
                return l2VarB;
            }
            throw new e2(1, "The network is not available");
        } catch (e2 e) {
            f();
            Log.e("HttpManager", e + "");
            throw e;
        } catch (EOFException e2) {
            f();
            Log.e("HttpManager", e2 + "");
            throw new e2(5, e2 + "");
        } catch (NullPointerException e3) {
            int i = this.a;
            if (i < 1) {
                this.a = i + 1;
                return call();
            }
            Log.e("HttpManager", e3 + "");
            throw new e2(0, e3 + "");
        } catch (ConnectException e4) {
            f();
            Log.e("HttpManager", "", e4);
            throw new e2(8, e4 + "");
        } catch (SocketTimeoutException e5) {
            f();
            Log.e("HttpManager", e5 + "");
            throw new e2(4, e5 + "");
        } catch (URISyntaxException e6) {
            throw new RuntimeException("Url parser error!", e6.getCause());
        } catch (UnknownHostException e7) {
            f();
            Log.e("HttpManager", e7 + "");
            throw new e2(9, e7 + "");
        } catch (SSLHandshakeException e8) {
            f();
            Log.e("HttpManager", e8 + "");
            throw new e2(2, e8 + "");
        } catch (SSLPeerUnverifiedException e9) {
            f();
            Log.e("HttpManager", e9 + "");
            throw new e2(2, e9 + "");
        } catch (SSLException e10) {
            f();
            Log.e("HttpManager", e10 + "");
            throw new e2(6, e10 + "");
        } catch (IOException e11) {
            f();
            Log.e("HttpManager", e11 + "");
            throw new e2(6, e11 + "");
        } catch (Exception e12) {
            Log.e("HttpManager", "", e12);
            f();
            throw new e2(0, e12 + "");
        }
    }

    public h2 a(HttpsURLConnection httpsURLConnection) {
        h2 h2Var = new h2();
        for (Map.Entry entry : httpsURLConnection.getHeaderFields().entrySet()) {
            String str = (String) entry.getKey();
            List list = (List) entry.getValue();
            if (str == null) {
                Log.d("HttpWorker", "Status Line: " + String.join(", ", list));
            } else {
                Log.d("HttpWorker", str + ": " + String.join(", ", list));
            }
            h2Var.a.put(str, list != null ? (String) list.get(0) : "");
        }
        return h2Var;
    }

    public void a(HttpsURLConnection httpsURLConnection, long j, OutputStream outputStream) throws IOException {
        String headerField;
        InputStream inputStream = httpsURLConnection.getInputStream();
        if (inputStream != null && (headerField = httpsURLConnection.getHeaderField("Content-Encoding")) != null && headerField.contains(BaseRequest.CONTENT_ENCODING_GZIP)) {
            inputStream = new GZIPInputStream(inputStream);
        }
        httpsURLConnection.getContentLength();
        try {
            try {
                byte[] bArr = new byte[2048];
                while (true) {
                    int i = inputStream.read(bArr);
                    if (i == -1 || this.f.a) {
                        break;
                    }
                    outputStream.write(bArr, 0, i);
                    f();
                }
                outputStream.flush();
                try {
                    inputStream.close();
                } catch (IOException e) {
                    Log.e("IOUtil", "", e);
                }
            } catch (Exception e2) {
                Log.w("HttpWorker", e2.getCause());
                throw new IOException("HttpWorker Request Error!" + e2.getLocalizedMessage());
            }
        } catch (Throwable th) {
            if (inputStream != null) {
                try {
                    inputStream.close();
                } catch (IOException e3) {
                    Log.e("IOUtil", "", e3);
                }
            }
            throw th;
        }
    }
}
