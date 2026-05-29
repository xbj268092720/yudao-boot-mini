package io.rong.imlib.filetransfer.download;

import android.text.TextUtils;
import io.rong.common.fwlog.FwLog;
import io.rong.common.rlog.RLog;
import io.rong.imlib.IRongCoreEnum;
import io.rong.imlib.common.NetUtils;
import io.rong.imlib.filetransfer.download.IDownloadInfo;
import io.rong.imlib.filetransfer.download.MediaDownloadEngine;
import io.rong.imlib.filetransfer.exception.RCHttpException;
import io.rong.imlib.filetransfer.exception.RongException;
import java.io.BufferedInputStream;
import java.io.BufferedOutputStream;
import java.io.FileOutputStream;
import java.io.IOException;
import java.io.InputStream;
import java.io.OutputStream;
import java.net.HttpURLConnection;
import java.net.URL;
import java.util.Map;

/* loaded from: classes2.dex */
public abstract class BaseDownloadRequest<V extends IDownloadInfo> extends BaseRequest<DownloadCallback> {
    private static final String TAG = "BaseDownloadRequest";
    protected static final int TIMEOUT = 60000;
    protected DownloadCallback callback;
    protected V downloadInfo;

    private boolean isRedirect(int responseCode) {
        return responseCode == 301 || responseCode == 302 || responseCode == 303;
    }

    protected abstract boolean appendOutputStream();

    protected abstract void onWriteFile(long total, long current, int length);

    protected abstract void setRequestProperty(HttpURLConnection conn);

    protected BaseDownloadRequest(V downloadInfo, DownloadCallback callback) {
        super(downloadInfo.getTag(), callback);
        this.downloadInfo = downloadInfo;
        this.callback = callback;
    }

    @Override // io.rong.imlib.filetransfer.download.BaseRequest
    public void run() throws Throwable {
        download();
    }

    protected void download() throws Throwable {
        try {
            HttpURLConnection httpURLConnectionCreateURLConnection = NetUtils.createURLConnection(this.downloadInfo.getDownloadUrl());
            httpURLConnectionCreateURLConnection.setConnectTimeout(60000);
            httpURLConnectionCreateURLConnection.setReadTimeout(60000);
            httpURLConnectionCreateURLConnection.setUseCaches(false);
            httpURLConnectionCreateURLConnection.setRequestMethod(BaseRequest.METHOD_GET);
            httpURLConnectionCreateURLConnection.setDoInput(true);
            httpURLConnectionCreateURLConnection.setRequestProperty("Connection", BaseRequest.CONNECTION_CLOSE);
            httpURLConnectionCreateURLConnection.setRequestProperty("Accept-Encoding", BaseRequest.ACCEPT_ENCODING_IDENTITY);
            for (Map.Entry<String, String> entry : this.downloadInfo.getHeader().entrySet()) {
                httpURLConnectionCreateURLConnection.setRequestProperty(entry.getKey(), entry.getValue());
            }
            setRequestProperty(httpURLConnectionCreateURLConnection);
            HttpURLConnection httpURLConnectionOnConnect = this.callback.onConnect(httpURLConnectionCreateURLConnection);
            MediaDownloadEngine.HttpDownloadInterceptor interceptor = MediaDownloadEngine.getInstance().getInterceptor();
            if (interceptor != null) {
                final Thread threadCurrentThread = Thread.currentThread();
                interceptor.onDownloadConnect(httpURLConnectionOnConnect, this.downloadInfo, new MediaDownloadEngine.HttpDownloadInterceptor.Callback() { // from class: io.rong.imlib.filetransfer.download.BaseDownloadRequest.1
                    @Override // io.rong.imlib.filetransfer.download.MediaDownloadEngine.HttpDownloadInterceptor.Callback
                    public void onComplete(final HttpURLConnection t) throws Throwable {
                        if (t == null) {
                            BaseDownloadRequest.this.callback.onError(BaseDownloadRequest.this, new RongException(IRongCoreEnum.CoreErrorCode.RC_REQUEST_INTERCEPTOR_NULL_EXCEPTION));
                        } else if (Thread.currentThread().equals(threadCurrentThread)) {
                            BaseDownloadRequest.this.download(t);
                        } else {
                            MediaDownloadEngine.getInstance().execute(new Runnable() { // from class: io.rong.imlib.filetransfer.download.BaseDownloadRequest.1.1
                                @Override // java.lang.Runnable
                                public void run() throws Throwable {
                                    BaseDownloadRequest.this.download(t);
                                }
                            });
                        }
                    }
                });
            } else {
                download(httpURLConnectionOnConnect);
            }
        } catch (Exception e) {
            this.callback.onError(this, e);
            FwLog.info(FwLog.LogTag.L_MEDIA_S, FwLog.param("stacks", e.getMessage()));
            disconnect(null);
        }
    }

    /* JADX INFO: Access modifiers changed from: private */
    /* JADX WARN: Multi-variable type inference failed */
    /* JADX WARN: Type inference failed for: r0v0, types: [io.rong.imlib.filetransfer.download.MediaDownloadEngine] */
    /* JADX WARN: Type inference failed for: r1v0, types: [java.lang.String] */
    /* JADX WARN: Type inference failed for: r1v1 */
    /* JADX WARN: Type inference failed for: r1v3, types: [java.net.HttpURLConnection] */
    public void download(HttpURLConnection conn) throws Throwable {
        Throwable th;
        HttpURLConnection httpURLConnection;
        Exception e;
        String headerField;
        ?? mediaDownloadEngine = MediaDownloadEngine.getInstance();
        ?? r1 = this.tag;
        if (!mediaDownloadEngine.existsTask(r1)) {
            return;
        }
        try {
            try {
                conn.setInstanceFollowRedirects(false);
                conn.connect();
                int responseCode = conn.getResponseCode();
                int i = 0;
                while (isRedirect(responseCode) && i < 5 && (headerField = conn.getHeaderField("Location")) != null) {
                    disconnect(conn);
                    httpURLConnection = (HttpURLConnection) new URL(headerField).openConnection();
                    try {
                        httpURLConnection.setInstanceFollowRedirects(false);
                        httpURLConnection.connect();
                        i++;
                        responseCode = httpURLConnection.getResponseCode();
                        conn = httpURLConnection;
                    } catch (Exception e2) {
                        e = e2;
                        this.callback.onError(this, e);
                        FwLog.info(FwLog.LogTag.L_MEDIA_S, FwLog.param("stacks", e.getMessage()));
                        disconnect(httpURLConnection);
                        return;
                    }
                }
                if (responseCode < 200 || responseCode >= 300) {
                    this.callback.onError(this, new RCHttpException(responseCode));
                    disconnect(conn);
                    return;
                }
                BufferedOutputStream bufferedOutputStream = new BufferedOutputStream(new FileOutputStream(this.downloadInfo.getSavePath(), appendOutputStream()));
                try {
                    BufferedInputStream bufferedInputStream = new BufferedInputStream(conn.getInputStream());
                    try {
                        if (!writeInputStream(bufferedInputStream, bufferedOutputStream, this.downloadInfo.getCurrentLength(), getContentLength(conn))) {
                            bufferedInputStream.close();
                            bufferedOutputStream.close();
                            disconnect(conn);
                        } else {
                            bufferedInputStream.close();
                            bufferedOutputStream.close();
                            this.callback.onSuccess(this.downloadInfo.getSavePath());
                            disconnect(conn);
                        }
                    } finally {
                    }
                } catch (Throwable th2) {
                    try {
                        bufferedOutputStream.close();
                    } catch (Throwable th3) {
                        th2.addSuppressed(th3);
                    }
                    throw th2;
                }
            } catch (Throwable th4) {
                th = th4;
                disconnect(r1);
                throw th;
            }
        } catch (Exception e3) {
            httpURLConnection = conn;
            e = e3;
        } catch (Throwable th5) {
            r1 = conn;
            th = th5;
            disconnect(r1);
            throw th;
        }
    }

    private boolean writeInputStream(InputStream inputStream, final OutputStream raf, long current, long total) throws IOException {
        long j = total <= 0 ? 1L : total;
        byte[] bArr = new byte[524288];
        int i = (int) ((current * 100) / j);
        long j2 = current;
        while (true) {
            int i2 = inputStream.read(bArr);
            if (i2 == -1) {
                return true;
            }
            if (this.isCancel.get()) {
                return false;
            }
            raf.write(bArr, 0, i2);
            long j3 = j2 + i2;
            onWriteFile(j, j3, i2);
            int i3 = (int) ((j3 * 100) / j);
            if (i < i3) {
                this.callback.onProgress(i3);
                i = i3;
            }
            j2 = j3;
        }
    }

    private long getContentLength(HttpURLConnection conn) {
        String headerField = conn.getHeaderField("Content-Length");
        if (TextUtils.isEmpty(headerField)) {
            return this.downloadInfo.getFileLength();
        }
        try {
            return Long.parseLong(headerField);
        } catch (NumberFormatException unused) {
            RLog.e(TAG, "string can not cast to long,string is" + headerField);
            return this.downloadInfo.getFileLength();
        }
    }
}
