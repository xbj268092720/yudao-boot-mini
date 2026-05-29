package io.rong.imlib.filetransfer.upload.uploader;

import android.net.Uri;

/* loaded from: classes2.dex */
public class UploadFileInfo {
    private Uri filePath;
    private int partNumber;
    private int proportion;
    private long seekTo;
    private String uploadId;
    private long uploadLength;

    public UploadFileInfo(Uri filePath, String uploadId, int partNumber, long seekTo, long uploadLength, int proportion) {
        this.filePath = filePath;
        this.partNumber = partNumber;
        this.uploadId = uploadId;
        this.seekTo = seekTo;
        this.uploadLength = uploadLength;
        this.proportion = proportion;
    }

    public long getSeekTo() {
        return this.seekTo;
    }

    public long getUploadLength() {
        return this.uploadLength;
    }

    public Uri getFilePath() {
        return this.filePath;
    }

    public int getPartNumber() {
        return this.partNumber;
    }

    public int getProportion() {
        return this.proportion;
    }

    public String getUploadId() {
        return this.uploadId;
    }
}
