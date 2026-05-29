package io.rong.imlib.filetransfer.refactor;

import io.rong.common.rlog.RLog;
import io.rong.imlib.filetransfer.refactor.RequestCallBack;
import java.io.IOException;
import java.io.InputStream;
import java.io.OutputStream;
import java.net.HttpURLConnection;
import java.nio.channels.FileChannel;

/* loaded from: classes2.dex */
public abstract class Request<T extends RequestCallBack> {
    protected static final String METHOD_GET = "GET";
    private static final String TAG = "Request";
    protected static final int TIMEOUT_30 = 30;
    protected T callback;
    protected HttpURLConnection conn;
    protected String tag;
    protected String url;

    public abstract void send();

    protected Request(String tag, T callback, String url) {
        this.tag = tag;
        this.callback = callback;
        this.url = url;
    }

    public static void closeOutputStream(OutputStream outputStream) throws IOException {
        if (outputStream != null) {
            try {
                outputStream.close();
            } catch (IOException e) {
                RLog.e(TAG, "closeOutputStream", e);
            }
        }
    }

    public static void closeInputStream(InputStream inputStream) throws IOException {
        if (inputStream != null) {
            try {
                inputStream.close();
            } catch (IOException e) {
                RLog.e(TAG, "closeInputStream", e);
            }
        }
    }

    public static void closeFileChannel(FileChannel channel) {
        if (channel != null) {
            try {
                channel.close();
            } catch (IOException e) {
                RLog.e(TAG, "closeFileChannel", e);
            }
        }
    }

    protected void disconnect(HttpURLConnection conn) {
        if (conn != null) {
            conn.disconnect();
        }
    }
}
