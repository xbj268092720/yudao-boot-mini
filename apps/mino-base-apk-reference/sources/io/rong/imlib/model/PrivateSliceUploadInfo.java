package io.rong.imlib.model;

import androidx.media3.datasource.cache.CacheDataSink;

/* loaded from: classes3.dex */
public class PrivateSliceUploadInfo {
    public static final int FILE_LIMIT = 5242880;
    public static final String FILE_PREFIX = "private_upload_";
    public static final String FILE_SUFFIX = ".json";
    private String localPath;
    private String messageId;
    private long slice;
    private long time;
    private long totalLength;
    private String uploadId;
    private String uploadUrl;

    public String getMessageId() {
        return this.messageId;
    }

    public void setMessageId(String messageId) {
        this.messageId = messageId;
    }

    public String getLocalPath() {
        return this.localPath;
    }

    public void setLocalPath(String localPath) {
        this.localPath = localPath;
    }

    public long getSlice() {
        return this.slice;
    }

    public void setSlice(long slice) {
        this.slice = slice;
    }

    public long getTime() {
        return this.time;
    }

    public void setTime(long time) {
        this.time = time;
    }

    public long getTotalLength() {
        return this.totalLength;
    }

    public void setTotalLength(long totalLength) {
        this.totalLength = totalLength;
    }

    public String getUploadUrl() {
        return this.uploadUrl;
    }

    public void setUploadUrl(String uploadUrl) {
        this.uploadUrl = uploadUrl;
    }

    public int getCurrentSlice() {
        long j = this.totalLength;
        long j2 = this.slice;
        if (j - j2 >= CacheDataSink.DEFAULT_FRAGMENT_SIZE) {
            return 5242880;
        }
        return (int) (j - j2);
    }

    public boolean isUploadFinish() {
        return this.slice >= this.totalLength;
    }

    public int currentProgress(int upload) {
        return (int) (((this.slice + upload) * 99) / this.totalLength);
    }

    public String getRange() {
        return "bytes=" + this.slice + "-" + (this.slice + getCurrentSlice());
    }

    public String getUploadId() {
        return this.uploadId;
    }

    public void setUploadId(String uploadId) {
        this.uploadId = uploadId;
    }
}
