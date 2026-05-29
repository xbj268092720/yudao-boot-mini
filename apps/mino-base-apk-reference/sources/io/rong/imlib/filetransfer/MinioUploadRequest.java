package io.rong.imlib.filetransfer;

import io.rong.imlib.filetransfer.FtConst;
import java.net.HttpURLConnection;

/* loaded from: classes2.dex */
public class MinioUploadRequest extends Request {
    private static final String Boundary = "526f6e67436c6f756498";

    @Override // io.rong.imlib.filetransfer.Request
    protected boolean enableEndBoundary() {
        return false;
    }

    @Override // io.rong.imlib.filetransfer.Request
    public String getBoundary() {
        return Boundary;
    }

    @Override // io.rong.imlib.filetransfer.Request
    public String getFormData() {
        return "";
    }

    @Override // io.rong.imlib.filetransfer.Request
    public String getUploadPlatformTag() {
        return "minio";
    }

    @Override // io.rong.imlib.filetransfer.Request
    public String getUploadedUrl(String data) {
        return null;
    }

    public MinioUploadRequest(Configuration config, RequestCallBack requestCallBack) {
        super(config, requestCallBack);
    }

    @Override // io.rong.imlib.filetransfer.Request
    public String getContentType() {
        return this.mimeType.getName();
    }

    @Override // io.rong.imlib.filetransfer.Request
    public FtConst.MimeType getMimeType() {
        return this.mimeType;
    }

    @Override // io.rong.imlib.filetransfer.Request
    protected void headers(HttpURLConnection conn) {
        conn.setRequestProperty("Authorization", this.minioAuthorization);
        conn.setRequestProperty("x-amz-content-sha256", this.minioContentSha256);
        conn.setRequestProperty("x-amz-date", this.minioDate);
        if (!FtConst.MimeType.FILE_HTML.getName().equals(getContentType())) {
            conn.setRequestProperty("Content-Disposition", "attachment;filename=" + this.fileName);
        } else {
            conn.setRequestProperty("Content-Disposition", "inline");
        }
    }
}
