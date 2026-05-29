package io.rong.imlib.filetransfer;

import android.text.TextUtils;
import io.rong.common.rlog.RLog;
import io.rong.imlib.filetransfer.FtConst;
import java.io.UnsupportedEncodingException;
import java.net.HttpURLConnection;
import java.net.URLEncoder;
import org.json.JSONException;
import org.json.JSONObject;

/* loaded from: classes2.dex */
public class PrivateUploadRequest extends Request {
    private static final String Boundary = "--526f6e67436c6f7564";
    private static final String PATH = "path";
    private static final String TAG = "rc_url";
    private static final String TYPE = "type";

    @Override // io.rong.imlib.filetransfer.Request
    protected boolean enableEndBoundary() {
        return true;
    }

    @Override // io.rong.imlib.filetransfer.Request
    public String getBoundary() {
        return Boundary;
    }

    @Override // io.rong.imlib.filetransfer.Request
    public String getContentType() {
        return "multipart/form-data; boundary=--526f6e67436c6f7564";
    }

    @Override // io.rong.imlib.filetransfer.Request
    public String getUploadPlatformTag() {
        return "P";
    }

    @Override // io.rong.imlib.filetransfer.Request
    protected void headers(HttpURLConnection conn) {
    }

    public PrivateUploadRequest(Configuration config, RequestCallBack requestCallBack) {
        super(config, requestCallBack);
    }

    @Override // io.rong.imlib.filetransfer.Request
    public FtConst.MimeType getMimeType() {
        return this.mimeType;
    }

    @Override // io.rong.imlib.filetransfer.Request
    public String getFormData() {
        return ((((((((((("----526f6e67436c6f7564\r\nContent-Disposition: form-data; name=\"token\"\r\n\r\n" + this.token) + "\r\n--") + Boundary) + "\r\nContent-Disposition: form-data; name=\"key\"\r\n\r\n") + this.fileName) + "\r\n--") + Boundary) + "\r\nContent-Disposition: form-data; name=\"file\"; filename=\"") + fileNameEncoding(this.filePath.substring(this.filePath.lastIndexOf("/") + 1))) + "\"\r\nContent-Type: ") + this.mimeType.getName()) + "\r\n\r\n";
    }

    @Override // io.rong.imlib.filetransfer.Request
    public String getUploadedUrl(String data) throws JSONException {
        if (!TextUtils.isEmpty(data)) {
            try {
                JSONObject jSONObject = new JSONObject(data).getJSONObject(TAG);
                int i = jSONObject.getInt("type");
                String string = jSONObject.getString(PATH);
                return i == 1 ? string : this.serverIp + string;
            } catch (Exception e) {
                RLog.e(TAG, "getUploadedUrl error:" + data);
                RLog.e(TAG, "getUploadedUrl ", e);
            }
        }
        return null;
    }

    private String fileNameEncoding(String fileName) {
        try {
            return URLEncoder.encode(fileName, "UTF-8");
        } catch (UnsupportedEncodingException e) {
            RLog.e(TAG, "fileNameEncoding ", e);
            return fileName;
        }
    }
}
