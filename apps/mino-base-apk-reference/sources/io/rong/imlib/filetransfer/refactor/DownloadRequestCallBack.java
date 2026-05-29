package io.rong.imlib.filetransfer.refactor;

import java.net.HttpURLConnection;

/* loaded from: classes2.dex */
public interface DownloadRequestCallBack extends RequestCallBack {
    HttpURLConnection beforeConnect(HttpURLConnection conn);

    void onCancel(String tag);

    void onPause(String tag);

    void onProgress(String tag, int progress);
}
