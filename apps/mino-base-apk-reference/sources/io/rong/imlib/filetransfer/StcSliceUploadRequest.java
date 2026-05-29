package io.rong.imlib.filetransfer;

import android.net.Uri;
import android.os.SystemClock;
import com.dtf.voice.constant.SDKConstants;
import faceverify.a0;
import io.rong.common.FileUtils;
import io.rong.common.fwlog.FwLog;
import io.rong.common.rlog.RLog;
import io.rong.imlib.IRongCoreEnum;
import io.rong.imlib.NativeClient;
import io.rong.imlib.common.ExecutorFactory;
import io.rong.imlib.common.NetUtils;
import io.rong.imlib.filetransfer.FtConst;
import io.rong.imlib.filetransfer.download.BaseRequest;
import io.rong.imlib.filetransfer.download.MediaDownloadEngine;
import io.rong.imlib.filetransfer.upload.MediaUploadEngine;
import io.rong.imlib.filetransfer.upload.StcSliceUploadResult;
import io.rong.imlib.filetransfer.upload.uploader.UploadFileInfo;
import io.rong.imlib.navigation.NavigationCacheHelper;
import io.rong.imlib.stats.StatsDataManager;
import io.rong.message.ContactNotificationMessage;
import java.io.DataOutputStream;
import java.io.FileInputStream;
import java.net.HttpURLConnection;

/* loaded from: classes2.dex */
public class StcSliceUploadRequest extends Request {
    private static final String BOUNDARY = "526f6e67436c6f756498";
    private static final String PART = ",part:";
    private static final String TAG = ContactNotificationMessage.CONTACT_OPERATION_REQUEST;
    public int curProportion;
    private SliceRequestCallBack mSliceRequestCallBack;
    private UploadFileInfo uploadFileInfo;

    @Override // io.rong.imlib.filetransfer.Request
    protected boolean enableEndBoundary() {
        return false;
    }

    @Override // io.rong.imlib.filetransfer.Request
    public String getBoundary() {
        return BOUNDARY;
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
        return "SS3";
    }

    @Override // io.rong.imlib.filetransfer.Request
    public String getUploadedUrl(String data) {
        return null;
    }

    public StcSliceUploadRequest(Configuration config, SliceRequestCallBack requestCallBack, UploadFileInfo uploadFileInfo) {
        super(config, requestCallBack);
        this.curProportion = 0;
        this.mSliceRequestCallBack = requestCallBack;
        this.uploadFileInfo = uploadFileInfo;
    }

    @Override // io.rong.imlib.filetransfer.Request
    public FtConst.MimeType getMimeType() {
        return this.mimeType;
    }

    @Override // io.rong.imlib.filetransfer.Request
    public void sendRequest() throws Throwable {
        String str = TAG;
        RLog.d(str, "uploadPart auth start");
        if (doAuthInvalid()) {
            return;
        }
        RLog.d(str, "uploadPart start,file:" + this.uploadFileInfo.getFilePath() + PART + this.uploadFileInfo.getPartNumber() + ",seek:" + this.uploadFileInfo.getSeekTo() + "length:" + this.uploadFileInfo.getUploadLength());
        try {
            if (BaseRequest.METHOD_PUT.equals(this.method)) {
                FwLog.write(4, 0, FwLog.LogTag.L_MEDIA_UPLOAD_T.getTag(), "id|type", Long.valueOf(this.uploadId), getUploadPlatformTag());
                this.conn = NetUtils.createURLConnection(this.serverIp);
                if (MediaUploadEngine.getInstance().getInterceptor() != null) {
                    final Thread threadCurrentThread = Thread.currentThread();
                    MediaUploadEngine.getInstance().getInterceptor().onUploadConnect(this.conn, this, new MediaDownloadEngine.HttpDownloadInterceptor.Callback() { // from class: io.rong.imlib.filetransfer.StcSliceUploadRequest.1
                        @Override // io.rong.imlib.filetransfer.download.MediaDownloadEngine.HttpDownloadInterceptor.Callback
                        public void onComplete(HttpURLConnection t) throws Throwable {
                            if (t == null) {
                                StcSliceUploadRequest.this.mSliceRequestCallBack.onError(StcSliceUploadRequest.this, IRongCoreEnum.CoreErrorCode.RC_REQUEST_INTERCEPTOR_NULL_EXCEPTION.getValue());
                                return;
                            }
                            StcSliceUploadRequest.this.conn = t;
                            if (Thread.currentThread().equals(threadCurrentThread)) {
                                StcSliceUploadRequest.this.send();
                            } else {
                                MediaUploadEngine.getInstance().execute(new Runnable() { // from class: io.rong.imlib.filetransfer.StcSliceUploadRequest.1.1
                                    @Override // java.lang.Runnable
                                    public void run() throws Throwable {
                                        StcSliceUploadRequest.this.send();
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
            sentRequestException(e);
            disconnect(this.conn);
        }
    }

    /* JADX INFO: Access modifiers changed from: private */
    public void send() throws Throwable {
        DataOutputStream dataOutputStream;
        if (MediaUploadEngine.getInstance().existsTask(this.tag)) {
            long jElapsedRealtime = SystemClock.elapsedRealtime();
            FileInputStream fileInputStream = null;
            try {
                Uri filePath = this.uploadFileInfo.getFilePath();
                FileInputStream fileInputStream2 = FileUtils.uriStartWithContent(filePath) ? (FileInputStream) NativeClient.getApplicationContext().getContentResolver().openInputStream(filePath) : FileUtils.uriStartWithFile(filePath) ? new FileInputStream(filePath.toString().substring(7)) : new FileInputStream(filePath.toString());
                try {
                    if (this.uploadFileInfo.getSeekTo() != 0) {
                        RLog.d(a0.KEY_UPLOAD_CONFIG, "skip:" + fileInputStream2.skip(this.uploadFileInfo.getSeekTo()));
                    }
                    this.conn.setUseCaches(false);
                    this.conn.setDoOutput(true);
                    this.conn.setDoInput(true);
                    this.conn.setRequestMethod(this.method);
                    this.conn.setConnectTimeout(SDKConstants.RECORD_MAX_DURATION);
                    headers(this.conn);
                    long uploadLength = this.uploadFileInfo.getUploadLength() - this.uploadFileInfo.getSeekTo();
                    this.conn.setFixedLengthStreamingMode(uploadLength);
                    this.conn.setRequestProperty("Content-Length", String.valueOf(uploadLength));
                    this.conn.connect();
                    dataOutputStream = new DataOutputStream(this.conn.getOutputStream());
                    int i = 65536;
                    try {
                        byte[] bArr = new byte[65536];
                        int proportion = this.uploadFileInfo.getProportion();
                        long j = 0;
                        long j2 = uploadLength;
                        for (long j3 = 0; j2 > j3; j3 = 0) {
                            if (this.isCancel) {
                                closeInputStream(fileInputStream2);
                                closeOutputStream(dataOutputStream);
                                disconnect(this.conn);
                                return;
                            }
                            long j4 = i;
                            if (j2 > j4) {
                                dataOutputStream.write(bArr, 0, fileInputStream2.read(bArr));
                                j += j4;
                                j2 -= j4;
                            } else {
                                byte[] bArr2 = new byte[(int) j2];
                                dataOutputStream.write(bArr2, 0, fileInputStream2.read(bArr2));
                                j += j2;
                                j2 = 0;
                            }
                            int i2 = (int) ((proportion * j) / uploadLength);
                            int i3 = this.curProportion;
                            if (i3 < i2) {
                                this.mSliceRequestCallBack.onSliceProgress(this, i2 - i3);
                                this.curProportion = i2;
                                RLog.d(TAG, "uploadPart progress:" + this.curProportion + PART + this.uploadFileInfo.getPartNumber());
                            }
                            i = 65536;
                        }
                        dataOutputStream.flush();
                        int responseCode = this.conn.getResponseCode();
                        FwLog.write(4, 0, FwLog.LogTag.L_MEDIA_UPLOAD_R.getTag(), "id|type|code", Long.valueOf(this.uploadId), getUploadPlatformTag(), Integer.valueOf(responseCode));
                        long jElapsedRealtime2 = SystemClock.elapsedRealtime() - jElapsedRealtime;
                        String host = Uri.parse(this.serverIp).getHost();
                        response(responseCode, jElapsedRealtime2, host);
                        recordMediaUpload(responseCode, (int) jElapsedRealtime2, host);
                        closeInputStream(fileInputStream2);
                    } catch (Exception e) {
                        e = e;
                        fileInputStream = fileInputStream2;
                        try {
                            sentRequestException(e);
                            closeInputStream(fileInputStream);
                            closeOutputStream(dataOutputStream);
                            disconnect(this.conn);
                        } catch (Throwable th) {
                            th = th;
                            closeInputStream(fileInputStream);
                            closeOutputStream(dataOutputStream);
                            disconnect(this.conn);
                            throw th;
                        }
                    } catch (Throwable th2) {
                        th = th2;
                        fileInputStream = fileInputStream2;
                        closeInputStream(fileInputStream);
                        closeOutputStream(dataOutputStream);
                        disconnect(this.conn);
                        throw th;
                    }
                } catch (Exception e2) {
                    e = e2;
                    dataOutputStream = null;
                } catch (Throwable th3) {
                    th = th3;
                    dataOutputStream = null;
                }
            } catch (Exception e3) {
                e = e3;
                dataOutputStream = null;
            } catch (Throwable th4) {
                th = th4;
                dataOutputStream = null;
            }
            closeOutputStream(dataOutputStream);
            disconnect(this.conn);
        }
    }

    private void recordMediaUpload(int responseCode, int diff, String host) {
        StatsDataManager.getInstance().recordMediaUpload(responseCode >= 200 && responseCode < 300, getUploadPlatformTag(), host, (int) this.fileLength, diff);
    }

    private void response(int responseCode, long diff, String host) {
        if (responseCode < 200 || responseCode >= 300) {
            responseError(responseCode, host);
        } else {
            responseSuccess(responseCode, diff, host);
        }
    }

    private void responseSuccess(final int responseCode, final long diff, final String host) {
        ExecutorFactory.getInstance().PriorityExecutor().execute(new Runnable() { // from class: io.rong.imlib.filetransfer.StcSliceUploadRequest.2
            @Override // java.lang.Runnable
            public void run() {
                FwLog.write(-1, 0, FwLog.LogTag.L_MEDIA_STATISTICS_S.getTag(), "id|code|type|size|duration|host|ip", Long.valueOf(StcSliceUploadRequest.this.uploadId), Integer.valueOf(responseCode), StcSliceUploadRequest.this.getUploadPlatformTag(), Long.valueOf(StcSliceUploadRequest.this.fileLength), Long.valueOf(diff), host, NavigationCacheHelper.queryRequestIP(host));
            }
        });
        StcSliceUploadResult stcSliceUploadResult = new StcSliceUploadResult();
        String headerField = this.conn.getHeaderField("ETag");
        stcSliceUploadResult.setETag(headerField.substring(1, headerField.length() - 1));
        stcSliceUploadResult.setPartNumber(this.uploadFileInfo.getPartNumber());
        stcSliceUploadResult.setUploadId(this.uploadFileInfo.getUploadId());
        RLog.d(TAG, "uploadPart  finish,part:" + this.uploadFileInfo.getPartNumber());
        this.mSliceRequestCallBack.onSliceUploadComplete(stcSliceUploadResult);
    }

    private void responseError(int responseCode, String host) {
        RLog.e(TAG, "uploadPart  responseCode error:" + responseCode + PART + this.uploadFileInfo.getPartNumber());
        FwLog.write(-1, 0, FwLog.LogTag.L_MEDIA_STATISTICS_S.getTag(), "id|code|type|host", Long.valueOf(this.uploadId), Integer.valueOf(responseCode), getUploadPlatformTag(), host);
        this.requestCallBack.onError(this, responseCode);
    }

    private void sentRequestException(Exception e) {
        this.mSliceRequestCallBack.onError(this, IRongCoreEnum.CoreErrorCode.RC_NET_UNAVAILABLE.getValue());
        FwLog.write(3, 0, FwLog.LogTag.L_MEDIA_S.getTag(), "stacks", FwLog.stackToString(e));
        RLog.e(TAG, "uploadPart,part:" + this.uploadFileInfo.getPartNumber() + ",error:" + e);
        StatsDataManager.getInstance().recordMediaUpload(false, getUploadPlatformTag(), Uri.parse(this.serverIp).getHost(), -1, -1);
    }

    private boolean doAuthInvalid() {
        int iDoAuth = this.requestCallBack.doAuth(this);
        if (iDoAuth == 0) {
            return false;
        }
        this.requestCallBack.onError(this, iDoAuth);
        return true;
    }

    @Override // io.rong.imlib.filetransfer.Request
    protected void headers(HttpURLConnection conn) {
        conn.setRequestProperty("Authorization", this.stcAuthorization);
        conn.setRequestProperty("x-amz-content-sha256", this.stcContentSha256);
        conn.setRequestProperty("x-amz-date", this.stcDate);
    }

    public UploadFileInfo getUploadFileInfo() {
        return this.uploadFileInfo;
    }

    public int getCurProportion() {
        return this.curProportion;
    }
}
