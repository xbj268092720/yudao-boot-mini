package io.rong.imlib.filetransfer.download;

import io.rong.imlib.model.DownloadInfo;
import java.net.HttpURLConnection;

/* loaded from: classes2.dex */
public class SliceDownloadRequest extends BaseDownloadRequest<DownloadInfo.SliceInfo> {
    private DownloadInfo info;

    @Override // io.rong.imlib.filetransfer.download.BaseDownloadRequest
    protected boolean appendOutputStream() {
        return true;
    }

    protected SliceDownloadRequest(DownloadInfo info, DownloadInfo.SliceInfo sliceInfo, DownloadCallback callback) {
        super(sliceInfo, callback);
        this.info = info;
    }

    @Override // io.rong.imlib.filetransfer.download.BaseDownloadRequest
    protected void setRequestProperty(HttpURLConnection conn) {
        conn.setRequestProperty("Range", "bytes=" + ((DownloadInfo.SliceInfo) this.downloadInfo).getCurrentRange() + "-" + ((DownloadInfo.SliceInfo) this.downloadInfo).getEndRange());
    }

    @Override // io.rong.imlib.filetransfer.download.BaseDownloadRequest
    protected void onWriteFile(long total, long current, int length) {
        ((DownloadInfo.SliceInfo) this.downloadInfo).setCurrentLength(current);
    }

    public DownloadInfo getInfo() {
        return this.info;
    }
}
