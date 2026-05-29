package com.eidlink.idocr.e;

import android.os.Handler;
import android.os.Message;
import io.rong.imlib.filetransfer.download.BaseRequest;
import java.io.ByteArrayOutputStream;
import java.io.IOException;
import java.io.InputStream;
import java.io.OutputStream;
import java.net.HttpURLConnection;
import java.net.URL;
import javax.net.ssl.HttpsURLConnection;

/* compiled from: MyHttpConnection.java */
/* loaded from: classes.dex */
public class o0 extends Thread {
    public Handler a;
    public String b;
    public String c;

    public o0(String str, String str2, Handler handler) {
        this.b = str;
        this.a = handler;
        this.c = str2;
    }

    public void a() throws IOException {
        try {
            URL url = new URL(this.b);
            if (this.b.startsWith("https://")) {
                HttpsURLConnection httpsURLConnection = (HttpsURLConnection) url.openConnection();
                httpsURLConnection.setDoOutput(true);
                httpsURLConnection.setRequestMethod(BaseRequest.METHOD_POST);
                httpsURLConnection.setConnectTimeout(20000);
                httpsURLConnection.setReadTimeout(20000);
                OutputStream outputStream = httpsURLConnection.getOutputStream();
                outputStream.write(this.c.getBytes("UTF-8"));
                outputStream.flush();
                outputStream.close();
                httpsURLConnection.connect();
                InputStream inputStream = httpsURLConnection.getInputStream();
                ByteArrayOutputStream byteArrayOutputStream = new ByteArrayOutputStream();
                byte[] bArr = new byte[4096];
                while (true) {
                    int i = inputStream.read(bArr);
                    if (i == -1) {
                        break;
                    } else {
                        byteArrayOutputStream.write(bArr, 0, i);
                    }
                }
                String str = new String(byteArrayOutputStream.toByteArray());
                inputStream.close();
                byteArrayOutputStream.close();
                if (this.a != null) {
                    Message messageObtain = Message.obtain();
                    messageObtain.obj = str;
                    this.a.sendMessage(messageObtain);
                    return;
                }
                return;
            }
            HttpURLConnection httpURLConnection = (HttpURLConnection) url.openConnection();
            httpURLConnection.setDoOutput(true);
            httpURLConnection.setRequestMethod(BaseRequest.METHOD_POST);
            httpURLConnection.setConnectTimeout(20000);
            httpURLConnection.setReadTimeout(20000);
            OutputStream outputStream2 = httpURLConnection.getOutputStream();
            outputStream2.write(this.c.getBytes("UTF-8"));
            outputStream2.flush();
            outputStream2.close();
            httpURLConnection.connect();
            InputStream inputStream2 = httpURLConnection.getInputStream();
            ByteArrayOutputStream byteArrayOutputStream2 = new ByteArrayOutputStream();
            byte[] bArr2 = new byte[4096];
            while (true) {
                int i2 = inputStream2.read(bArr2);
                if (i2 == -1) {
                    break;
                } else {
                    byteArrayOutputStream2.write(bArr2, 0, i2);
                }
            }
            String str2 = new String(byteArrayOutputStream2.toByteArray());
            inputStream2.close();
            byteArrayOutputStream2.close();
            if (this.a != null) {
                Message messageObtain2 = Message.obtain();
                messageObtain2.obj = str2;
                this.a.sendMessage(messageObtain2);
            }
        } catch (Exception unused) {
            Handler handler = this.a;
            if (handler != null) {
                handler.sendEmptyMessage(-1);
            }
        }
    }

    @Override // java.lang.Thread, java.lang.Runnable
    public void run() throws IOException {
        a();
    }
}
