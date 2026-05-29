package io.rong.imlib.filetransfer;

import android.net.Uri;
import android.os.SystemClock;
import com.dtf.voice.constant.SDKConstants;
import faceverify.a0;
import io.rong.common.fwlog.FwLog;
import io.rong.common.rlog.RLog;
import io.rong.imlib.IRongCoreEnum;
import io.rong.imlib.common.ExecutorFactory;
import io.rong.imlib.common.NetUtils;
import io.rong.imlib.common.ParserFactory;
import io.rong.imlib.filetransfer.FtConst;
import io.rong.imlib.filetransfer.download.BaseRequest;
import io.rong.imlib.filetransfer.download.MediaDownloadEngine;
import io.rong.imlib.filetransfer.upload.MediaUploadEngine;
import io.rong.imlib.navigation.NavigationCacheHelper;
import io.rong.message.ContactNotificationMessage;
import java.io.BufferedInputStream;
import java.io.InputStream;
import java.net.HttpURLConnection;
import javax.xml.parsers.SAXParser;

/* loaded from: classes2.dex */
public class MinioSliceInitRequest extends Request {
    private static final String Boundary = "526f6e67436c6f756498";
    private static final String TAG = ContactNotificationMessage.CONTACT_OPERATION_REQUEST;
    private SliceRequestCallBack mSliceRequestCallBack;

    @Override // io.rong.imlib.filetransfer.Request
    protected boolean enableEndBoundary() {
        return false;
    }

    @Override // io.rong.imlib.filetransfer.Request
    public String getBoundary() {
        return Boundary;
    }

    @Override // io.rong.imlib.filetransfer.Request
    public String getContentType() {
        return null;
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

    public MinioSliceInitRequest(Configuration config, SliceRequestCallBack requestCallBack) {
        super(config, requestCallBack);
        this.mSliceRequestCallBack = requestCallBack;
    }

    @Override // io.rong.imlib.filetransfer.Request
    public FtConst.MimeType getMimeType() {
        return this.mimeType;
    }

    @Override // io.rong.imlib.filetransfer.Request
    public void sendRequest() throws Throwable {
        RLog.d(a0.KEY_UPLOAD_CONFIG, "initRequest auth start");
        int iDoAuth = this.mSliceRequestCallBack.doAuth(this);
        if (iDoAuth != 0) {
            this.mSliceRequestCallBack.onError(this, iDoAuth);
            return;
        }
        RLog.d(a0.KEY_UPLOAD_CONFIG, "initRequest auth finish");
        try {
            if (this.method.equals(BaseRequest.METHOD_POST)) {
                FwLog.write(4, 0, FwLog.LogTag.L_MEDIA_UPLOAD_T.getTag(), "id|type", Long.valueOf(this.uploadId), getUploadPlatformTag());
                this.conn = NetUtils.createURLConnection(this.serverIp);
                this.conn.setUseCaches(false);
                this.conn.setDoOutput(true);
                this.conn.setDoInput(true);
                this.conn.setRequestMethod(this.method);
                this.conn.setConnectTimeout(SDKConstants.RECORD_MAX_DURATION);
                this.conn.setReadTimeout(SDKConstants.RECORD_MAX_DURATION);
                headers(this.conn);
                if (MediaUploadEngine.getInstance().getInterceptor() != null) {
                    final Thread threadCurrentThread = Thread.currentThread();
                    MediaUploadEngine.getInstance().getInterceptor().onUploadConnect(this.conn, this, new MediaDownloadEngine.HttpDownloadInterceptor.Callback() { // from class: io.rong.imlib.filetransfer.MinioSliceInitRequest.1
                        @Override // io.rong.imlib.filetransfer.download.MediaDownloadEngine.HttpDownloadInterceptor.Callback
                        public void onComplete(HttpURLConnection t) throws Throwable {
                            if (t == null) {
                                MinioSliceInitRequest.this.mSliceRequestCallBack.onError(MinioSliceInitRequest.this, IRongCoreEnum.CoreErrorCode.RC_REQUEST_INTERCEPTOR_NULL_EXCEPTION.getValue());
                                return;
                            }
                            MinioSliceInitRequest.this.conn = t;
                            if (Thread.currentThread().equals(threadCurrentThread)) {
                                MinioSliceInitRequest.this.send();
                            } else {
                                MediaUploadEngine.getInstance().execute(new Runnable() { // from class: io.rong.imlib.filetransfer.MinioSliceInitRequest.1.1
                                    @Override // java.lang.Runnable
                                    public void run() throws Throwable {
                                        MinioSliceInitRequest.this.send();
                                    }
                                });
                            }
                        }
                    });
                } else {
                    send();
                }
            }
        } catch (Exception e) {
            this.mSliceRequestCallBack.onError(this, IRongCoreEnum.CoreErrorCode.RC_NET_UNAVAILABLE.getValue());
            FwLog.write(3, 0, FwLog.LogTag.L_MEDIA_S.getTag(), "stacks", FwLog.stackToString(e));
            RLog.e(a0.KEY_UPLOAD_CONFIG, "initRequest error", e);
            disconnect(this.conn);
        }
    }

    @Override // io.rong.imlib.filetransfer.Request
    protected void headers(HttpURLConnection conn) {
        conn.setRequestProperty("Authorization", this.minioAuthorization);
        conn.setRequestProperty("x-amz-content-sha256", this.minioContentSha256);
        conn.setRequestProperty("x-amz-date", this.minioDate);
    }

    /* JADX INFO: Access modifiers changed from: private */
    /* JADX WARN: Multi-variable type inference failed */
    /* JADX WARN: Type inference failed for: r4v12 */
    /* JADX WARN: Type inference failed for: r4v8 */
    /* JADX WARN: Type inference failed for: r4v9 */
    public void send() throws Throwable {
        int responseCode;
        BufferedInputStream bufferedInputStream;
        ?? r4;
        if (MediaUploadEngine.getInstance().existsTask(this.tag)) {
            long jElapsedRealtime = SystemClock.elapsedRealtime();
            BufferedInputStream bufferedInputStream2 = null;
            BufferedInputStream bufferedInputStream3 = null;
            try {
                try {
                    this.conn.connect();
                    responseCode = this.conn.getResponseCode();
                    RLog.d(a0.KEY_UPLOAD_CONFIG, "upload init finish,responseCode:" + responseCode);
                    bufferedInputStream = new BufferedInputStream(this.conn.getInputStream());
                } catch (Throwable th) {
                    th = th;
                }
            } catch (Exception e) {
                e = e;
            }
            try {
                FwLog.write(4, 0, FwLog.LogTag.L_MEDIA_UPLOAD_R.getTag(), "id|type|code", Long.valueOf(this.uploadId), getUploadPlatformTag(), Integer.valueOf(responseCode));
                final long jElapsedRealtime2 = SystemClock.elapsedRealtime() - jElapsedRealtime;
                final String host = Uri.parse(this.serverIp).getHost();
                if (responseCode < 200 || responseCode >= 300) {
                    RLog.e(a0.KEY_UPLOAD_CONFIG, "initRequest responseCode error:" + responseCode);
                    r4 = 2;
                    FwLog.write(-1, 0, FwLog.LogTag.L_MEDIA_STATISTICS_S.getTag(), "id|code|type|host", Long.valueOf(this.uploadId), Integer.valueOf(responseCode), getUploadPlatformTag(), host);
                    this.mSliceRequestCallBack.onError(this, responseCode);
                } else {
                    final int i = responseCode;
                    ExecutorFactory.getInstance().PriorityExecutor().execute(new Runnable() { // from class: io.rong.imlib.filetransfer.MinioSliceInitRequest.2
                        @Override // java.lang.Runnable
                        public void run() {
                            FwLog.write(-1, 0, FwLog.LogTag.L_MEDIA_STATISTICS_S.getTag(), "id|code|type|size|duration|host|ip", Long.valueOf(MinioSliceInitRequest.this.uploadId), Integer.valueOf(i), MinioSliceInitRequest.this.getUploadPlatformTag(), Long.valueOf(MinioSliceInitRequest.this.fileLength), Long.valueOf(jElapsedRealtime2), host, NavigationCacheHelper.queryRequestIP(host));
                        }
                    });
                    RLog.d(a0.KEY_UPLOAD_CONFIG, "initRequest request finish");
                    this.mSliceRequestCallBack.onSliceInitComplete(getUploadId(bufferedInputStream));
                    r4 = i;
                }
                closeInputStream(bufferedInputStream);
                bufferedInputStream2 = r4;
            } catch (Exception e2) {
                e = e2;
                bufferedInputStream3 = bufferedInputStream;
                this.mSliceRequestCallBack.onError(this, IRongCoreEnum.CoreErrorCode.RC_NET_UNAVAILABLE.getValue());
                FwLog.write(3, 0, FwLog.LogTag.L_MEDIA_S.getTag(), "stacks", FwLog.stackToString(e));
                RLog.e(a0.KEY_UPLOAD_CONFIG, "initRequest error", e);
                closeInputStream(bufferedInputStream3);
                bufferedInputStream2 = bufferedInputStream3;
                disconnect(this.conn);
            } catch (Throwable th2) {
                th = th2;
                bufferedInputStream2 = bufferedInputStream;
                closeInputStream(bufferedInputStream2);
                disconnect(this.conn);
                throw th;
            }
            disconnect(this.conn);
        }
    }

    private String getUploadId(InputStream data) throws Exception {
        SAXParser sAXParserNewSAXParser = ParserFactory.newSAXParser();
        SliceInitUploadResultParser sliceInitUploadResultParser = new SliceInitUploadResultParser();
        sAXParserNewSAXParser.parse(data, sliceInitUploadResultParser);
        return sliceInitUploadResultParser.getUploadId();
    }
}
