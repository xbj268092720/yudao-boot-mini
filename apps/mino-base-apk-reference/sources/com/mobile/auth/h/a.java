package com.mobile.auth.h;

import android.text.TextUtils;
import io.rong.imlib.filetransfer.download.BaseRequest;
import java.io.Closeable;
import java.io.EOFException;
import java.io.IOException;
import java.io.InputStream;
import java.io.OutputStream;
import java.net.HttpURLConnection;
import java.net.URL;
import java.net.URLConnection;
import java.util.Map;
import javax.net.ssl.HttpsURLConnection;

/* loaded from: classes2.dex */
public class a implements b {
    private void a(Closeable closeable) throws IOException {
        if (closeable != null) {
            try {
                closeable.close();
            } catch (IOException e) {
                e.printStackTrace();
            }
        }
    }

    /* JADX WARN: Removed duplicated region for block: B:102:0x0211  */
    /* JADX WARN: Removed duplicated region for block: B:113:0x022f  */
    /* JADX WARN: Removed duplicated region for block: B:116:0x024d  */
    /* JADX WARN: Removed duplicated region for block: B:117:0x0250  */
    /* JADX WARN: Removed duplicated region for block: B:120:0x0263  */
    /* JADX WARN: Removed duplicated region for block: B:125:0x0273  */
    /* JADX WARN: Removed duplicated region for block: B:91:0x01ce  */
    /* JADX WARN: Removed duplicated region for block: B:92:0x01d2  */
    /* JADX WARN: Removed duplicated region for block: B:95:0x01dd  */
    /* JADX WARN: Removed duplicated region for block: B:98:0x01fb  */
    /* JADX WARN: Removed duplicated region for block: B:99:0x01fe  */
    @Override // com.mobile.auth.h.b
    /*
        Code decompiled incorrectly, please refer to instructions dump.
    */
    public void a(com.mobile.auth.j.c cVar, com.mobile.auth.k.c cVar2, com.cmic.sso.sdk.a aVar) throws Throwable {
        String str;
        InputStream inputStream;
        StringBuilder sb;
        OutputStream outputStream;
        int i;
        HttpURLConnection httpURLConnection;
        com.mobile.auth.k.a aVarA;
        int i2;
        URLConnection uRLConnectionOpenConnection;
        int responseCode;
        com.mobile.auth.k.b bVar;
        String str2 = "";
        com.mobile.auth.l.c.b("ConnectionInterceptor", "请求地址: " + cVar.a());
        try {
            URL url = new URL(cVar.a());
            if (cVar.h() != null) {
                com.mobile.auth.l.c.b("ConnectionInterceptor", "开始wifi下取号");
                uRLConnectionOpenConnection = cVar.h().openConnection(url);
            } else {
                com.mobile.auth.l.c.b("ConnectionInterceptor", "使用当前网络环境发送请求");
                uRLConnectionOpenConnection = url.openConnection();
            }
            httpURLConnection = (HttpURLConnection) uRLConnectionOpenConnection;
            try {
                try {
                    Map<String, String> mapC = cVar.c();
                    if (mapC != null) {
                        for (String str3 : mapC.keySet()) {
                            httpURLConnection.addRequestProperty(str3, mapC.get(str3));
                        }
                    }
                    boolean z = httpURLConnection instanceof HttpsURLConnection;
                    httpURLConnection.setDoInput(true);
                    httpURLConnection.setInstanceFollowRedirects(false);
                    httpURLConnection.setConnectTimeout(5000);
                    httpURLConnection.setReadTimeout(5000);
                    httpURLConnection.setDefaultUseCaches(false);
                    String strE = cVar.e();
                    httpURLConnection.setRequestMethod(strE);
                    httpURLConnection.setDoOutput(true);
                    if (cVar instanceof com.mobile.auth.j.b) {
                        httpURLConnection.connect();
                        try {
                            ((com.mobile.auth.j.b) cVar).a(aVar);
                        } catch (Exception e) {
                            e = e;
                            str = "";
                            inputStream = null;
                            sb = null;
                            outputStream = null;
                            i = -1;
                            try {
                                e.printStackTrace();
                                com.mobile.auth.l.c.a("ConnectionInterceptor", "请求失败: " + cVar.a());
                                aVar.a().a.add(e);
                                i2 = !(e instanceof EOFException) ? 200050 : 102102;
                                a(outputStream);
                                a(inputStream);
                                if (httpURLConnection != null) {
                                    httpURLConnection.disconnect();
                                }
                                com.mobile.auth.l.c.b("ConnectionInterceptor", "responseCode: " + i2);
                                com.mobile.auth.l.c.b("ConnectionInterceptor", "responseResult: " + (!TextUtils.isEmpty(sb) ? str : sb.toString()));
                                if (i2 != 200 || i2 == 301 || i2 == 302) {
                                    cVar2.a((com.mobile.auth.k.b) null);
                                    return;
                                } else {
                                    aVarA = com.mobile.auth.k.a.a(i2);
                                    cVar2.a(aVarA);
                                }
                            } catch (Throwable th) {
                                th = th;
                                a(outputStream);
                                a(inputStream);
                                if (httpURLConnection != null) {
                                    httpURLConnection.disconnect();
                                }
                                com.mobile.auth.l.c.b("ConnectionInterceptor", "responseCode: " + i);
                                com.mobile.auth.l.c.b("ConnectionInterceptor", "responseResult: " + (!TextUtils.isEmpty(sb) ? str : sb.toString()));
                                if (i != 200 || i == 301 || i == 302) {
                                    cVar2.a((com.mobile.auth.k.b) null);
                                } else {
                                    cVar2.a(com.mobile.auth.k.a.a(i));
                                }
                                throw th;
                            }
                        }
                    }
                    if (strE.endsWith(BaseRequest.METHOD_POST)) {
                        outputStream = httpURLConnection.getOutputStream();
                        try {
                            outputStream.write(cVar.d().getBytes("utf-8"));
                            outputStream.flush();
                        } catch (Exception e2) {
                            e = e2;
                            str = "";
                            inputStream = null;
                            sb = null;
                            i = -1;
                            e.printStackTrace();
                            com.mobile.auth.l.c.a("ConnectionInterceptor", "请求失败: " + cVar.a());
                            aVar.a().a.add(e);
                            if (!(e instanceof EOFException)) {
                            }
                            a(outputStream);
                            a(inputStream);
                            if (httpURLConnection != null) {
                            }
                            com.mobile.auth.l.c.b("ConnectionInterceptor", "responseCode: " + i2);
                            com.mobile.auth.l.c.b("ConnectionInterceptor", "responseResult: " + (!TextUtils.isEmpty(sb) ? str : sb.toString()));
                            if (i2 != 200) {
                            }
                            cVar2.a((com.mobile.auth.k.b) null);
                            return;
                        } catch (Throwable th2) {
                            th = th2;
                            str = "";
                            inputStream = null;
                            sb = null;
                            i = -1;
                            a(outputStream);
                            a(inputStream);
                            if (httpURLConnection != null) {
                            }
                            com.mobile.auth.l.c.b("ConnectionInterceptor", "responseCode: " + i);
                            com.mobile.auth.l.c.b("ConnectionInterceptor", "responseResult: " + (!TextUtils.isEmpty(sb) ? str : sb.toString()));
                            if (i != 200) {
                            }
                            throw th;
                        }
                    } else {
                        outputStream = null;
                    }
                    responseCode = httpURLConnection.getResponseCode();
                    try {
                        inputStream = httpURLConnection.getInputStream();
                    } catch (Exception e3) {
                        e = e3;
                        str = "";
                        i = responseCode;
                        inputStream = null;
                    } catch (Throwable th3) {
                        th = th3;
                        str = "";
                        i = responseCode;
                        inputStream = null;
                    }
                } catch (Exception e4) {
                    e = e4;
                }
            } catch (Throwable th4) {
                th = th4;
                str = "";
                inputStream = null;
                sb = null;
                outputStream = null;
            }
        } catch (Exception e5) {
            e = e5;
            str = "";
            inputStream = null;
            sb = null;
            outputStream = null;
            i = -1;
            httpURLConnection = null;
        } catch (Throwable th5) {
            th = th5;
            str = "";
            inputStream = null;
            sb = null;
            outputStream = null;
            i = -1;
            httpURLConnection = null;
        }
        try {
            byte[] bArr = new byte[2048];
            sb = new StringBuilder();
            while (true) {
                try {
                    int i3 = inputStream.read(bArr);
                    if (i3 <= 0) {
                        break;
                    }
                    str = str2;
                    try {
                        sb.append(new String(bArr, 0, i3, "utf-8"));
                        str2 = str;
                    } catch (Exception e6) {
                        e = e6;
                        i = responseCode;
                        e.printStackTrace();
                        com.mobile.auth.l.c.a("ConnectionInterceptor", "请求失败: " + cVar.a());
                        aVar.a().a.add(e);
                        if (!(e instanceof EOFException)) {
                        }
                        a(outputStream);
                        a(inputStream);
                        if (httpURLConnection != null) {
                        }
                        com.mobile.auth.l.c.b("ConnectionInterceptor", "responseCode: " + i2);
                        com.mobile.auth.l.c.b("ConnectionInterceptor", "responseResult: " + (!TextUtils.isEmpty(sb) ? str : sb.toString()));
                        if (i2 != 200) {
                        }
                        cVar2.a((com.mobile.auth.k.b) null);
                        return;
                    } catch (Throwable th6) {
                        th = th6;
                        i = responseCode;
                        a(outputStream);
                        a(inputStream);
                        if (httpURLConnection != null) {
                        }
                        com.mobile.auth.l.c.b("ConnectionInterceptor", "responseCode: " + i);
                        com.mobile.auth.l.c.b("ConnectionInterceptor", "responseResult: " + (!TextUtils.isEmpty(sb) ? str : sb.toString()));
                        if (i != 200) {
                            cVar2.a((com.mobile.auth.k.b) null);
                        }
                        throw th;
                    }
                } catch (Exception e7) {
                    e = e7;
                    str = str2;
                } catch (Throwable th7) {
                    th = th7;
                    str = str2;
                }
            }
            str = str2;
            bVar = new com.mobile.auth.k.b(responseCode, httpURLConnection.getHeaderFields(), sb.toString());
            a(outputStream);
            a(inputStream);
            if (httpURLConnection != null) {
                httpURLConnection.disconnect();
            }
            com.mobile.auth.l.c.b("ConnectionInterceptor", "responseCode: " + responseCode);
            com.mobile.auth.l.c.b("ConnectionInterceptor", "responseResult: " + (TextUtils.isEmpty(sb) ? str : sb.toString()));
        } catch (Exception e8) {
            e = e8;
            str = "";
            i = responseCode;
            sb = null;
            e.printStackTrace();
            com.mobile.auth.l.c.a("ConnectionInterceptor", "请求失败: " + cVar.a());
            aVar.a().a.add(e);
            if (!(e instanceof EOFException)) {
            }
            a(outputStream);
            a(inputStream);
            if (httpURLConnection != null) {
            }
            com.mobile.auth.l.c.b("ConnectionInterceptor", "responseCode: " + i2);
            com.mobile.auth.l.c.b("ConnectionInterceptor", "responseResult: " + (!TextUtils.isEmpty(sb) ? str : sb.toString()));
            if (i2 != 200) {
            }
            cVar2.a((com.mobile.auth.k.b) null);
            return;
        } catch (Throwable th8) {
            th = th8;
            str = "";
            i = responseCode;
            sb = null;
            a(outputStream);
            a(inputStream);
            if (httpURLConnection != null) {
            }
            com.mobile.auth.l.c.b("ConnectionInterceptor", "responseCode: " + i);
            com.mobile.auth.l.c.b("ConnectionInterceptor", "responseResult: " + (!TextUtils.isEmpty(sb) ? str : sb.toString()));
            if (i != 200) {
            }
            throw th;
        }
        if (responseCode == 200 || responseCode == 301 || responseCode == 302) {
            cVar2.a(bVar);
        } else {
            aVarA = com.mobile.auth.k.a.a(responseCode);
            cVar2.a(aVarA);
        }
    }
}
