package com.eidlink.idocr.e;

import com.ypx.imagepicker.bean.ImageSet;
import io.rong.imlib.filetransfer.download.BaseRequest;
import java.io.ByteArrayOutputStream;
import java.io.IOException;
import java.io.InputStream;
import java.io.OutputStream;
import java.net.HttpURLConnection;
import java.net.SocketTimeoutException;
import java.net.URL;

/* compiled from: TestHttpConnection.java */
/* loaded from: classes.dex */
public class d extends Thread {
    public String a;
    public String b;
    public b c;

    public d(String str, String str2, b bVar) {
        this.a = str;
        this.b = str2;
        this.c = bVar;
        b0.a("-----旅行证件首条TestHttpConnection------", b0.c);
    }

    public void a() throws IOException {
        try {
            HttpURLConnection httpURLConnection = (HttpURLConnection) new URL(this.a).openConnection();
            httpURLConnection.setDoOutput(true);
            httpURLConnection.setRequestMethod(BaseRequest.METHOD_POST);
            httpURLConnection.setConnectTimeout(2000);
            httpURLConnection.setReadTimeout(15000);
            httpURLConnection.setRequestProperty("Content-Type", "application/json");
            OutputStream outputStream = httpURLConnection.getOutputStream();
            outputStream.write(this.b.getBytes("utf-8"));
            outputStream.flush();
            outputStream.close();
            httpURLConnection.connect();
            InputStream inputStream = httpURLConnection.getInputStream();
            ByteArrayOutputStream byteArrayOutputStream = new ByteArrayOutputStream();
            byte[] bArr = new byte[4096];
            while (true) {
                int i = inputStream.read(bArr);
                if (i == -1) {
                    String str = new String(byteArrayOutputStream.toByteArray());
                    inputStream.close();
                    byteArrayOutputStream.close();
                    this.c.a("", str);
                    return;
                }
                byteArrayOutputStream.write(bArr, 0, i);
            }
        } catch (SocketTimeoutException unused) {
            this.c.a("-22003");
        } catch (IOException unused2) {
            this.c.a("-20001");
        } catch (Exception unused3) {
            this.c.a(ImageSet.ID_ALL_MEDIA);
        }
    }

    @Override // java.lang.Thread, java.lang.Runnable
    public void run() throws IOException {
        a();
    }
}
