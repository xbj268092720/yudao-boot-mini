package io.rong.imlib.filetransfer;

import android.net.Uri;
import androidx.exifinterface.media.ExifInterface;
import io.rong.common.FileUtils;
import io.rong.imlib.NativeClient;
import io.rong.imlib.filetransfer.FtConst;
import java.net.HttpURLConnection;

/* loaded from: classes2.dex */
public class AliUploadRequest extends Request {
    private static final String BOUNDARY = "526f6e67436c6f7564";
    private static final String LINE = "\r\n--";

    @Override // io.rong.imlib.filetransfer.Request
    protected boolean enableEndBoundary() {
        return true;
    }

    @Override // io.rong.imlib.filetransfer.Request
    public String getBoundary() {
        return BOUNDARY;
    }

    @Override // io.rong.imlib.filetransfer.Request
    public String getContentType() {
        return "multipart/form-data; boundary=526f6e67436c6f7564";
    }

    @Override // io.rong.imlib.filetransfer.Request
    public String getUploadPlatformTag() {
        return ExifInterface.GPS_MEASUREMENT_IN_PROGRESS;
    }

    @Override // io.rong.imlib.filetransfer.Request
    public String getUploadedUrl(String data) {
        return null;
    }

    @Override // io.rong.imlib.filetransfer.Request
    protected void headers(HttpURLConnection conn) {
    }

    public AliUploadRequest(Configuration config, RequestCallBack requestCallBack) {
        super(config, requestCallBack);
    }

    @Override // io.rong.imlib.filetransfer.Request
    public FtConst.MimeType getMimeType() {
        return this.mimeType;
    }

    @Override // io.rong.imlib.filetransfer.Request
    public String getFormData() {
        String str = ((((((("--526f6e67436c6f7564\r\nContent-Disposition: form-data; name=\"OSSAccessKeyId\"\r\n\r\n" + this.ossAccessKeyId) + LINE) + BOUNDARY) + "\r\nContent-Disposition: form-data; name=\"key\"\r\n\r\n") + this.fileName) + LINE) + BOUNDARY) + "\r\nContent-Disposition: form-data; name=\"Content-Disposition\"\r\n\r\n";
        if (FileUtils.getFileInfoByUri(NativeClient.getApplicationContext(), Uri.parse(this.filePath)) != null) {
            if (this.mimeType != null && !FtConst.MimeType.FILE_HTML.getName().equals(this.mimeType.getName())) {
                str = str + "attachment;filename=" + this.fileName;
            } else {
                str = str + "inline;";
            }
        }
        return ((((((((((((((str + LINE) + BOUNDARY) + "\r\nContent-Disposition: form-data; name=\"policy\"\r\n\r\n") + this.policy) + LINE) + BOUNDARY) + "\r\nContent-Disposition: form-data; name=\"Signature\"\r\n\r\n") + this.signature) + LINE) + BOUNDARY) + "\r\nContent-Disposition: form-data; name=\"file\"; filename=\"") + this.fileName) + "\"\r\nContent-Type: ") + (this.mimeType == null ? "none" : this.mimeType.getName())) + "\r\n\r\n";
    }
}
