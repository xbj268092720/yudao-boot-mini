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
public class MinioSliceUploadRequest extends Request {
    private static final String Boundary = "526f6e67436c6f756498";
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

    public MinioSliceUploadRequest(Configuration config, SliceRequestCallBack requestCallBack, UploadFileInfo uploadFileInfo) {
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
        RLog.d(a0.KEY_UPLOAD_CONFIG, "uploadPart auth start");
        int iDoAuth = this.mSliceRequestCallBack.doAuth(this);
        if (iDoAuth != 0) {
            this.mSliceRequestCallBack.onError(this, iDoAuth);
            return;
        }
        RLog.d(a0.KEY_UPLOAD_CONFIG, "uploadPart start,file:" + this.uploadFileInfo.getFilePath() + ",part:" + this.uploadFileInfo.getPartNumber() + ",seek:" + this.uploadFileInfo.getSeekTo() + "length:" + this.uploadFileInfo.getUploadLength());
        try {
            if (this.method.equals(BaseRequest.METHOD_PUT)) {
                FwLog.write(4, 0, FwLog.LogTag.L_MEDIA_UPLOAD_T.getTag(), "id|type", Long.valueOf(this.uploadId), getUploadPlatformTag());
                this.conn = NetUtils.createURLConnection(this.serverIp);
                if (MediaUploadEngine.getInstance().getInterceptor() != null) {
                    final Thread threadCurrentThread = Thread.currentThread();
                    MediaUploadEngine.getInstance().getInterceptor().onUploadConnect(this.conn, this, new MediaDownloadEngine.HttpDownloadInterceptor.Callback() { // from class: io.rong.imlib.filetransfer.MinioSliceUploadRequest.1
                        @Override // io.rong.imlib.filetransfer.download.MediaDownloadEngine.HttpDownloadInterceptor.Callback
                        public void onComplete(HttpURLConnection t) throws Throwable {
                            if (t == null) {
                                MinioSliceUploadRequest.this.mSliceRequestCallBack.onError(MinioSliceUploadRequest.this, IRongCoreEnum.CoreErrorCode.RC_REQUEST_INTERCEPTOR_NULL_EXCEPTION.getValue());
                                return;
                            }
                            MinioSliceUploadRequest.this.conn = t;
                            if (Thread.currentThread().equals(threadCurrentThread)) {
                                MinioSliceUploadRequest.this.send();
                            } else {
                                MediaUploadEngine.getInstance().execute(new Runnable() { // from class: io.rong.imlib.filetransfer.MinioSliceUploadRequest.1.1
                                    @Override // java.lang.Runnable
                                    public void run() throws Throwable {
                                        MinioSliceUploadRequest.this.send();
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
            RLog.e(a0.KEY_UPLOAD_CONFIG, "uploadPart,part:" + this.uploadFileInfo.getPartNumber() + ",error:" + e);
            StatsDataManager.getInstance().recordMediaUpload(false, getUploadPlatformTag(), Uri.parse(this.serverIp).getHost(), -1, -1);
            disconnect(this.conn);
        }
    }

    /* JADX INFO: Access modifiers changed from: private */
    public void send() throws Throwable {
        DataOutputStream dataOutputStream;
        FileInputStream fileInputStream;
        int i;
        long j;
        if (MediaUploadEngine.getInstance().existsTask(this.tag)) {
            long jElapsedRealtime = SystemClock.elapsedRealtime();
            FileInputStream fileInputStream2 = null;
            try {
                Uri filePath = this.uploadFileInfo.getFilePath();
                FileInputStream fileInputStream3 = FileUtils.uriStartWithContent(filePath) ? (FileInputStream) NativeClient.getApplicationContext().getContentResolver().openInputStream(filePath) : FileUtils.uriStartWithFile(filePath) ? new FileInputStream(filePath.toString().substring(7)) : new FileInputStream(filePath.toString());
                try {
                    if (this.uploadFileInfo.getSeekTo() != 0) {
                        try {
                            RLog.d(a0.KEY_UPLOAD_CONFIG, "skip:" + fileInputStream3.skip(this.uploadFileInfo.getSeekTo()));
                        } catch (Exception e) {
                            e = e;
                            dataOutputStream = null;
                            fileInputStream2 = fileInputStream3;
                            try {
                                this.mSliceRequestCallBack.onError(this, IRongCoreEnum.CoreErrorCode.RC_NET_UNAVAILABLE.getValue());
                                FwLog.write(3, 0, FwLog.LogTag.L_MEDIA_S.getTag(), "stacks", FwLog.stackToString(e));
                                RLog.e(a0.KEY_UPLOAD_CONFIG, "uploadPart,part:" + this.uploadFileInfo.getPartNumber() + ",error:" + e);
                                StatsDataManager.getInstance().recordMediaUpload(false, getUploadPlatformTag(), Uri.parse(this.serverIp).getHost(), -1, -1);
                                closeInputStream(fileInputStream2);
                                closeOutputStream(dataOutputStream);
                                disconnect(this.conn);
                            } catch (Throwable th) {
                                th = th;
                                closeInputStream(fileInputStream2);
                                closeOutputStream(dataOutputStream);
                                disconnect(this.conn);
                                throw th;
                            }
                        } catch (Throwable th2) {
                            th = th2;
                            dataOutputStream = null;
                            fileInputStream2 = fileInputStream3;
                            closeInputStream(fileInputStream2);
                            closeOutputStream(dataOutputStream);
                            disconnect(this.conn);
                            throw th;
                        }
                    }
                    this.conn.setUseCaches(false);
                    this.conn.setDoOutput(true);
                    this.conn.setDoInput(true);
                    this.conn.setRequestMethod(this.method);
                    this.conn.setConnectTimeout(SDKConstants.RECORD_MAX_DURATION);
                    this.conn.setReadTimeout(SDKConstants.RECORD_MAX_DURATION);
                    headers(this.conn);
                    long uploadLength = this.uploadFileInfo.getUploadLength() - this.uploadFileInfo.getSeekTo();
                    this.conn.setFixedLengthStreamingMode(uploadLength);
                    this.conn.setRequestProperty("Content-Length", String.valueOf(uploadLength));
                    this.conn.connect();
                    dataOutputStream = new DataOutputStream(this.conn.getOutputStream());
                    int i2 = 65536;
                    try {
                        byte[] bArr = new byte[65536];
                        int proportion = this.uploadFileInfo.getProportion();
                        long j2 = uploadLength;
                        long j3 = 0;
                        for (long j4 = 0; j2 > j4; j4 = 0) {
                            if (this.isCancel) {
                                closeInputStream(fileInputStream3);
                                closeOutputStream(dataOutputStream);
                                disconnect(this.conn);
                                return;
                            }
                            FileInputStream fileInputStream4 = fileInputStream3;
                            long j5 = i2;
                            if (j2 > j5) {
                                fileInputStream = fileInputStream4;
                                try {
                                    j = jElapsedRealtime;
                                    dataOutputStream.write(bArr, 0, fileInputStream.read(bArr));
                                    j3 += j5;
                                    j2 -= j5;
                                } catch (Exception e2) {
                                    e = e2;
                                    fileInputStream2 = fileInputStream;
                                    this.mSliceRequestCallBack.onError(this, IRongCoreEnum.CoreErrorCode.RC_NET_UNAVAILABLE.getValue());
                                    FwLog.write(3, 0, FwLog.LogTag.L_MEDIA_S.getTag(), "stacks", FwLog.stackToString(e));
                                    RLog.e(a0.KEY_UPLOAD_CONFIG, "uploadPart,part:" + this.uploadFileInfo.getPartNumber() + ",error:" + e);
                                    StatsDataManager.getInstance().recordMediaUpload(false, getUploadPlatformTag(), Uri.parse(this.serverIp).getHost(), -1, -1);
                                    closeInputStream(fileInputStream2);
                                    closeOutputStream(dataOutputStream);
                                    disconnect(this.conn);
                                } catch (Throwable th3) {
                                    th = th3;
                                    fileInputStream2 = fileInputStream;
                                    closeInputStream(fileInputStream2);
                                    closeOutputStream(dataOutputStream);
                                    disconnect(this.conn);
                                    throw th;
                                }
                            } else {
                                j = jElapsedRealtime;
                                fileInputStream = fileInputStream4;
                                byte[] bArr2 = new byte[(int) j2];
                                dataOutputStream.write(bArr2, 0, fileInputStream.read(bArr2));
                                j3 += j2;
                                j2 = 0;
                            }
                            int i3 = (int) ((proportion * j3) / uploadLength);
                            int i4 = this.curProportion;
                            if (i4 < i3) {
                                this.mSliceRequestCallBack.onSliceProgress(this, i3 - i4);
                                this.curProportion = i3;
                                RLog.d(a0.KEY_UPLOAD_CONFIG, "uploadPart progress:" + this.curProportion + ",part:" + this.uploadFileInfo.getPartNumber());
                            }
                            fileInputStream3 = fileInputStream;
                            jElapsedRealtime = j;
                            i2 = 65536;
                        }
                        fileInputStream = fileInputStream3;
                        dataOutputStream.flush();
                        final int responseCode = this.conn.getResponseCode();
                        FwLog.write(4, 0, FwLog.LogTag.L_MEDIA_UPLOAD_R.getTag(), "id|type|code", Long.valueOf(this.uploadId), getUploadPlatformTag(), Integer.valueOf(responseCode));
                        final long jElapsedRealtime2 = SystemClock.elapsedRealtime() - jElapsedRealtime;
                        final String host = Uri.parse(this.serverIp).getHost();
                        if (responseCode < 200 || responseCode >= 300) {
                            i = 200;
                            RLog.e(a0.KEY_UPLOAD_CONFIG, "uploadPart  responseCode error:" + responseCode + ",part:" + this.uploadFileInfo.getPartNumber());
                            FwLog.write(-1, 0, FwLog.LogTag.L_MEDIA_STATISTICS_S.getTag(), "id|code|type|host", Long.valueOf(this.uploadId), Integer.valueOf(responseCode), getUploadPlatformTag(), host);
                            this.mSliceRequestCallBack.onError(this, responseCode);
                        } else {
                            i = 200;
                            ExecutorFactory.getInstance().PriorityExecutor().execute(new Runnable() { // from class: io.rong.imlib.filetransfer.MinioSliceUploadRequest.2
                                @Override // java.lang.Runnable
                                public void run() {
                                    FwLog.write(-1, 0, FwLog.LogTag.L_MEDIA_STATISTICS_S.getTag(), "id|code|type|size|duration|host|ip", Long.valueOf(MinioSliceUploadRequest.this.uploadId), Integer.valueOf(responseCode), MinioSliceUploadRequest.this.getUploadPlatformTag(), Long.valueOf(MinioSliceUploadRequest.this.fileLength), Long.valueOf(jElapsedRealtime2), host, NavigationCacheHelper.queryRequestIP(host));
                                }
                            });
                            StcSliceUploadResult stcSliceUploadResult = new StcSliceUploadResult();
                            String headerField = this.conn.getHeaderField("ETag");
                            stcSliceUploadResult.setETag(headerField.substring(1, headerField.length() - 1));
                            stcSliceUploadResult.setPartNumber(this.uploadFileInfo.getPartNumber());
                            stcSliceUploadResult.setUploadId(this.uploadFileInfo.getUploadId());
                            RLog.d(a0.KEY_UPLOAD_CONFIG, "uploadPart  finish,part:" + this.uploadFileInfo.getPartNumber());
                            this.mSliceRequestCallBack.onSliceUploadComplete(stcSliceUploadResult);
                        }
                        StatsDataManager.getInstance().recordMediaUpload(responseCode >= i && responseCode < 300, getUploadPlatformTag(), host, (int) this.fileLength, (int) jElapsedRealtime2);
                        closeInputStream(fileInputStream);
                    } catch (Exception e3) {
                        e = e3;
                        fileInputStream = fileInputStream3;
                    } catch (Throwable th4) {
                        th = th4;
                        fileInputStream = fileInputStream3;
                    }
                } catch (Exception e4) {
                    e = e4;
                    fileInputStream = fileInputStream3;
                    dataOutputStream = null;
                } catch (Throwable th5) {
                    th = th5;
                    fileInputStream = fileInputStream3;
                    dataOutputStream = null;
                }
            } catch (Exception e5) {
                e = e5;
                dataOutputStream = null;
            } catch (Throwable th6) {
                th = th6;
                dataOutputStream = null;
            }
            closeOutputStream(dataOutputStream);
            disconnect(this.conn);
        }
    }

    @Override // io.rong.imlib.filetransfer.Request
    protected void headers(HttpURLConnection conn) {
        conn.setRequestProperty("Authorization", this.minioAuthorization);
        conn.setRequestProperty("x-amz-content-sha256", this.minioContentSha256);
        conn.setRequestProperty("x-amz-date", this.minioDate);
    }

    public UploadFileInfo getUploadFileInfo() {
        return this.uploadFileInfo;
    }

    public int getCurProportion() {
        return this.curProportion;
    }
}
