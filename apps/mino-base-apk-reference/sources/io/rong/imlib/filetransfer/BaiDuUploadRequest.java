package io.rong.imlib.filetransfer;

import io.rong.imlib.filetransfer.FtConst;
import java.net.HttpURLConnection;

/* loaded from: classes2.dex */
public class BaiDuUploadRequest extends Request {
    private static final String BOUNDARY = "--526f6e67436c6f7564";

    @Override // io.rong.imlib.filetransfer.Request
    protected boolean enableEndBoundary() {
        return false;
    }

    @Override // io.rong.imlib.filetransfer.Request
    public String getBoundary() {
        return BOUNDARY;
    }

    @Override // io.rong.imlib.filetransfer.Request
    public String getFormData() {
        return "";
    }

    @Override // io.rong.imlib.filetransfer.Request
    public String getUploadPlatformTag() {
        return "B";
    }

    public BaiDuUploadRequest(Configuration config, RequestCallBack requestCallBack) {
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
        conn.setRequestProperty("Authorization", this.token);
        conn.setRequestProperty("x-bce-date", this.date);
        if (FtConst.MimeType.FILE_HTML.getName().equals(getContentType())) {
            return;
        }
        conn.setRequestProperty("Content-Disposition", "attachment;filename=" + this.fileName);
    }

    @Override // io.rong.imlib.filetransfer.Request
    public String getUploadedUrl(String data) {
        return this.serverIp;
    }
}
