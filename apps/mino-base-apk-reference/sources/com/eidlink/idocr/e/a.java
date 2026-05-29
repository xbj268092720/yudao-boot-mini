package com.eidlink.idocr.e;

import io.rong.imlib.filetransfer.download.BaseRequest;
import java.io.ByteArrayOutputStream;
import java.io.IOException;
import java.io.InputStream;
import java.io.OutputStream;
import java.net.ConnectException;
import java.net.HttpURLConnection;
import java.net.URL;
import java.net.UnknownHostException;

/* compiled from: MyHttpConnection.java */
/* loaded from: classes.dex */
public class a implements Runnable {
    public String a;
    public String b;
    public String c;
    public b d;

    public a(String str, String str2, String str3, b bVar) {
        this.a = str;
        this.b = str3;
        this.c = str2;
        this.d = bVar;
    }

    /* JADX WARN: Removed duplicated region for block: B:18:0x007b  */
    /* JADX WARN: Removed duplicated region for block: B:21:0x0083  */
    /*
        Code decompiled incorrectly, please refer to instructions dump.
    */
    public void a() throws IOException {
        String str;
        String str2;
        InputStream inputStream;
        ByteArrayOutputStream byteArrayOutputStream;
        try {
            HttpURLConnection httpURLConnection = (HttpURLConnection) new URL(this.a).openConnection();
            httpURLConnection.setDoOutput(true);
            httpURLConnection.setRequestMethod(BaseRequest.METHOD_POST);
            httpURLConnection.setConnectTimeout(20000);
            httpURLConnection.setReadTimeout(20000);
            OutputStream outputStream = httpURLConnection.getOutputStream();
            outputStream.write(this.b.getBytes("UTF-8"));
            outputStream.flush();
            outputStream.close();
            httpURLConnection.connect();
            inputStream = httpURLConnection.getInputStream();
            byteArrayOutputStream = new ByteArrayOutputStream();
            byte[] bArr = new byte[4096];
            while (true) {
                int i = inputStream.read(bArr);
                if (i == -1) {
                    break;
                } else {
                    byteArrayOutputStream.write(bArr, 0, i);
                }
            }
            str = new String(byteArrayOutputStream.toByteArray());
        } catch (ConnectException unused) {
            str = "";
        } catch (UnknownHostException unused2) {
            str = "";
        } catch (Exception unused3) {
            str = "";
        }
        try {
            inputStream.close();
            byteArrayOutputStream.close();
        } catch (ConnectException unused4) {
            this.d.a("-20001");
            str2 = this.c;
            if (str2 != null) {
            }
        } catch (UnknownHostException unused5) {
            this.d.a("-20001");
            str2 = this.c;
            if (str2 != null) {
            }
        } catch (Exception unused6) {
            this.d.a("-20001");
            str2 = this.c;
            if (str2 != null) {
            }
        }
        str2 = this.c;
        if (str2 != null) {
            this.d.a("", str);
            return;
        }
        b bVar = this.d;
        if (bVar != null) {
            bVar.a(str2, str);
        }
    }

    @Override // java.lang.Runnable
    public void run() throws IOException {
        b0.a("mythrea:" + Thread.currentThread().getName(), b0.c);
        a();
    }
}
