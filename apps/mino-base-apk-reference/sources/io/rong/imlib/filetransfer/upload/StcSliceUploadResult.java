package io.rong.imlib.filetransfer.upload;

/* loaded from: classes2.dex */
public class StcSliceUploadResult {
    private String eTag;
    private int partNumber;
    private String uploadId;

    public String getETag() {
        return this.eTag;
    }

    public void setETag(String eTag) {
        this.eTag = eTag;
    }

    public int getPartNumber() {
        return this.partNumber;
    }

    public void setPartNumber(int partNumber) {
        this.partNumber = partNumber;
    }

    public String getUploadId() {
        return this.uploadId;
    }

    public void setUploadId(String uploadId) {
        this.uploadId = uploadId;
    }
}
