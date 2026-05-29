package io.rong.imlib.filetransfer.download;

import java.net.HttpURLConnection;

/* loaded from: classes2.dex */
public class TotalDownloadRequest extends BaseDownloadRequest<IDownloadInfo> {
    @Override // io.rong.imlib.filetransfer.download.BaseDownloadRequest
    protected boolean appendOutputStream() {
        return false;
    }

    @Override // io.rong.imlib.filetransfer.download.BaseDownloadRequest
    protected void onWriteFile(long total, long current, int length) {
    }

    @Override // io.rong.imlib.filetransfer.download.BaseDownloadRequest
    protected void setRequestProperty(HttpURLConnection conn) {
    }

    protected TotalDownloadRequest(IDownloadInfo downloadInfo, DownloadCallback callback) {
        super(downloadInfo, callback);
    }
}
