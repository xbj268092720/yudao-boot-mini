package io.rong.imlib.filetransfer.download;

import java.util.HashMap;
import java.util.Map;

/* loaded from: classes2.dex */
public class TotalDownloadInfo implements IDownloadInfo {
    private String downloadUrl;
    private long fileLength;
    private Map<String, String> header;
    private String savePath;
    private String tag;

    @Override // io.rong.imlib.filetransfer.download.IDownloadInfo
    public long getCurrentLength() {
        return 0L;
    }

    public TotalDownloadInfo(String tag, String savePath, String downloadUrl, long fileLength, Map<String, String> header) {
        HashMap map = new HashMap();
        this.header = map;
        this.tag = tag;
        this.savePath = savePath;
        this.downloadUrl = downloadUrl;
        this.fileLength = fileLength;
        if (header != null) {
            map.putAll(header);
        }
    }

    @Override // io.rong.imlib.filetransfer.download.IDownloadInfo
    public String getSavePath() {
        return this.savePath;
    }

    @Override // io.rong.imlib.filetransfer.download.IDownloadInfo
    public String getDownloadUrl() {
        return this.downloadUrl;
    }

    @Override // io.rong.imlib.filetransfer.download.IDownloadInfo
    public long getFileLength() {
        return this.fileLength;
    }

    @Override // io.rong.imlib.filetransfer.download.IDownloadInfo
    public String getTag() {
        return this.tag;
    }

    @Override // io.rong.imlib.filetransfer.download.IDownloadInfo
    public Map<String, String> getHeader() {
        return this.header;
    }
}
