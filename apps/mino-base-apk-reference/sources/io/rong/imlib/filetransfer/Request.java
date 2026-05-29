package io.rong.imlib.filetransfer;

import android.content.Context;
import android.net.Uri;
import android.os.SystemClock;
import android.text.TextUtils;
import com.alibaba.sdk.android.oss.common.OSSHeaders;
import io.rong.common.FileUtils;
import io.rong.common.fwlog.FwLog;
import io.rong.common.rlog.RLog;
import io.rong.imlib.IRongCoreEnum;
import io.rong.imlib.common.NetUtils;
import io.rong.imlib.filetransfer.FtConst;
import io.rong.imlib.filetransfer.download.BaseRequest;
import io.rong.imlib.filetransfer.download.MediaDownloadEngine;
import io.rong.imlib.filetransfer.upload.MediaUploadEngine;
import io.rong.imlib.model.DownloadInfo;
import io.rong.imlib.stats.StatsDataManager;
import java.io.BufferedInputStream;
import java.io.ByteArrayOutputStream;
import java.io.DataOutputStream;
import java.io.File;
import java.io.FileInputStream;
import java.io.IOException;
import java.io.InputStream;
import java.io.OutputStream;
import java.net.HttpURLConnection;
import java.nio.channels.FileChannel;
import java.util.List;
import java.util.Map;

/* loaded from: classes2.dex */
public abstract class Request extends AbstractRequest {
    public static final int HTTP_CODE_MEDIA_FILE_FORMAT_NOT_SUPPORT = 415;
    private static final String TAG = "Request";
    protected static final int TIMEOUT = 60000;
    protected HttpURLConnection conn;
    public int connTimeout;
    public String date;
    public long fileLength;
    public String fileName;
    public String filePath;
    public DownloadInfo info;
    public boolean isCancel;
    public boolean isMessage;
    public OnProgressListener listener;
    public Context mContext;
    public int messageId;
    public String method;
    public FtConst.MimeType mimeType;
    public String minioAuthorization;
    public String minioBucketName;
    public String minioContentSha256;
    public String minioDate;
    public String ossAccessKeyId;
    public String policy;
    public int readTimeout;
    protected RequestCallBack requestCallBack;
    public int retry;
    public String s3Algorithm;
    public String s3Credential;
    public String s3Date;
    public String s3Policy;
    public String s3Signature;
    public String serverIp;
    public String signature;
    public String stcAuthorization;
    public String stcBucketName;
    public String stcContentSha256;
    public String stcDate;
    public String tag;
    public String token;
    public long uploadId;

    protected abstract boolean enableEndBoundary();

    public abstract String getBoundary();

    public abstract String getContentType();

    public abstract String getFormData();

    public abstract FtConst.MimeType getMimeType();

    public abstract String getUploadPlatformTag();

    public abstract String getUploadedUrl(String data);

    protected abstract void headers(HttpURLConnection conn);

    public Request(Configuration config, RequestCallBack requestCallBack) {
        this.connTimeout = config.getConnectTimeout();
        this.readTimeout = config.getReadTimeout();
        this.requestCallBack = requestCallBack;
    }

    public static void closeFileChannel(FileChannel channel) {
        if (channel != null) {
            try {
                channel.close();
            } catch (IOException e) {
                RLog.e(TAG, "closeFileChannel", e);
            }
        }
    }

    public void setContext(Context pContext) {
        this.mContext = pContext;
    }

    public void sendRequest() {
        int iDoAuth = this.requestCallBack.doAuth(this);
        if (iDoAuth != 0) {
            this.requestCallBack.onError(this, iDoAuth);
            return;
        }
        try {
            if (this.method.equals(BaseRequest.METHOD_POST) || this.method.equals(BaseRequest.METHOD_PUT)) {
                FwLog.write(4, 0, FwLog.LogTag.L_MEDIA_UPLOAD_T.getTag(), "id|type", Long.valueOf(this.uploadId), getUploadPlatformTag());
                final long jElapsedRealtime = SystemClock.elapsedRealtime();
                this.conn = NetUtils.createURLConnection(this.serverIp);
                if (MediaUploadEngine.getInstance().getInterceptor() != null) {
                    final Thread threadCurrentThread = Thread.currentThread();
                    MediaUploadEngine.getInstance().getInterceptor().onUploadConnect(this.conn, this, new MediaDownloadEngine.HttpDownloadInterceptor.Callback() { // from class: io.rong.imlib.filetransfer.Request.1
                        @Override // io.rong.imlib.filetransfer.download.MediaDownloadEngine.HttpDownloadInterceptor.Callback
                        public void onComplete(HttpURLConnection t) throws Throwable {
                            if (t == null) {
                                Request.this.requestCallBack.onError(Request.this, IRongCoreEnum.CoreErrorCode.RC_REQUEST_INTERCEPTOR_NULL_EXCEPTION.getValue());
                                return;
                            }
                            Request.this.conn = t;
                            if (Thread.currentThread().equals(threadCurrentThread)) {
                                Request.this.upload(jElapsedRealtime);
                            } else {
                                MediaUploadEngine.getInstance().execute(new Runnable() { // from class: io.rong.imlib.filetransfer.Request.1.1
                                    @Override // java.lang.Runnable
                                    public void run() throws Throwable {
                                        Request.this.upload(jElapsedRealtime);
                                    }
                                });
                            }
                        }
                    });
                } else {
                    upload(jElapsedRealtime);
                }
            }
        } catch (Exception e) {
            this.requestCallBack.onError(this, IRongCoreEnum.CoreErrorCode.RC_NET_UNAVAILABLE.getValue());
            FwLog.write(3, 0, FwLog.LogTag.L_MEDIA_S.getTag(), "stacks", FwLog.stackToString(e));
            StatsDataManager.getInstance().recordMediaUpload(false, getUploadPlatformTag(), Uri.parse(this.serverIp).getHost(), -1, -1);
            disconnect(this.conn);
        }
    }

    /* JADX INFO: Access modifiers changed from: private */
    /* JADX WARN: Code restructure failed: missing block: B:47:0x0178, code lost:
    
        r11.writeBytes(r0);
        r24.requestCallBack.onProgress(r24, 100);
        r11.flush();
        r0 = r24.conn.getResponseCode();
        r8 = android.net.Uri.parse(r24.serverIp).getHost();
     */
    /* JADX WARN: Code restructure failed: missing block: B:48:0x0199, code lost:
    
        if (isSuccessful(r0, r8) != false) goto L51;
     */
    /* JADX WARN: Code restructure failed: missing block: B:49:0x019b, code lost:
    
        printUploadResultLog(r24.conn.getHeaderFields(), r0);
     */
    /* JADX WARN: Code restructure failed: missing block: B:51:0x01a5, code lost:
    
        r9 = new java.io.BufferedInputStream(r24.conn.getInputStream());
     */
    /* JADX WARN: Code restructure failed: missing block: B:52:0x01b0, code lost:
    
        r12 = new java.io.ByteArrayOutputStream(1024);
     */
    /* JADX WARN: Code restructure failed: missing block: B:53:0x01b7, code lost:
    
        r1 = r9.read();
     */
    /* JADX WARN: Code restructure failed: missing block: B:54:0x01bb, code lost:
    
        if (r1 == (-1)) goto L119;
     */
    /* JADX WARN: Code restructure failed: missing block: B:55:0x01bd, code lost:
    
        r12.write(r1);
     */
    /* JADX WARN: Code restructure failed: missing block: B:56:0x01c1, code lost:
    
        printUploadResultLog(r24.conn.getHeaderFields(), r0);
        r13 = android.os.SystemClock.elapsedRealtime() - r25;
        r24.fileLength = r4;
     */
    /* JADX WARN: Code restructure failed: missing block: B:57:0x01dd, code lost:
    
        r23 = r10;
     */
    /* JADX WARN: Code restructure failed: missing block: B:58:0x01e7, code lost:
    
        io.rong.imlib.common.ExecutorFactory.getInstance().PriorityExecutor().execute(new io.rong.imlib.filetransfer.Request.AnonymousClass2(r24));
        r24.requestCallBack.onComplete(getUploadedUrl(r12.toString()));
        r17 = io.rong.imlib.stats.StatsDataManager.getInstance();
     */
    /* JADX WARN: Code restructure failed: missing block: B:59:0x0200, code lost:
    
        if (r0 < 200) goto L63;
     */
    /* JADX WARN: Code restructure failed: missing block: B:61:0x0204, code lost:
    
        if (r0 >= 300) goto L63;
     */
    /* JADX WARN: Code restructure failed: missing block: B:62:0x0206, code lost:
    
        r18 = true;
     */
    /* JADX WARN: Code restructure failed: missing block: B:63:0x0209, code lost:
    
        r18 = false;
     */
    /* JADX WARN: Code restructure failed: missing block: B:64:0x020b, code lost:
    
        r17.recordMediaUpload(r18, getUploadPlatformTag(), r8, (int) r24.fileLength, (int) r13);
     */
    /* JADX WARN: Code restructure failed: missing block: B:65:0x021c, code lost:
    
        closeOutputStream(r12);
     */
    /* JADX WARN: Code restructure failed: missing block: B:66:0x0221, code lost:
    
        r0 = th;
     */
    /* JADX WARN: Code restructure failed: missing block: B:68:0x0223, code lost:
    
        r0 = e;
     */
    /* JADX WARN: Code restructure failed: missing block: B:70:0x0225, code lost:
    
        r0 = th;
     */
    /* JADX WARN: Code restructure failed: missing block: B:71:0x0226, code lost:
    
        r23 = r10;
     */
    /* JADX WARN: Code restructure failed: missing block: B:72:0x0228, code lost:
    
        r1 = r12;
     */
    /* JADX WARN: Code restructure failed: missing block: B:73:0x022b, code lost:
    
        r0 = e;
     */
    /* JADX WARN: Code restructure failed: missing block: B:74:0x022c, code lost:
    
        r23 = r10;
     */
    /* JADX WARN: Code restructure failed: missing block: B:75:0x022e, code lost:
    
        r1 = r12;
     */
    /* JADX WARN: Code restructure failed: missing block: B:76:0x0230, code lost:
    
        r0 = th;
     */
    /* JADX WARN: Code restructure failed: missing block: B:78:0x0233, code lost:
    
        r0 = e;
     */
    /*
        Code decompiled incorrectly, please refer to instructions dump.
    */
    public void upload(long startTime) throws Throwable {
        BufferedInputStream bufferedInputStream;
        DataOutputStream dataOutputStream;
        FileInputStream fileInputStream;
        if (!MediaUploadEngine.getInstance().existsTask(this.tag)) {
            return;
        }
        ByteArrayOutputStream byteArrayOutputStream = null;
        int i = 0;
        try {
            FileInputStream fileInputStream2 = FileUtils.uriStartWithFile(Uri.parse(this.filePath)) ? new FileInputStream(new File(this.filePath.substring(7))) : (FileInputStream) this.mContext.getContentResolver().openInputStream(Uri.parse(this.filePath));
            try {
                this.conn.setUseCaches(false);
                this.conn.setDoOutput(true);
                this.conn.setDoInput(true);
                this.conn.setRequestMethod(this.method);
                this.conn.setConnectTimeout(60000);
                this.conn.setReadTimeout(60000);
                this.conn.setRequestProperty("Connection", BaseRequest.CONNECTION_CLOSE);
                String str = "\r\n--" + getBoundary() + "--";
                if (!enableEndBoundary()) {
                    str = "";
                }
                headers(this.conn);
                this.conn.setRequestProperty("Charset", "UTF-8");
                this.conn.setRequestProperty("Content-Type", getContentType());
                String formData = getFormData();
                int iAvailable = fileInputStream2.available();
                if (iAvailable < 0) {
                    try {
                        this.requestCallBack.onError(this, IRongCoreEnum.CoreErrorCode.RC_MEDIA_EXCEPTION.getValue());
                    } catch (Exception e) {
                        e = e;
                        bufferedInputStream = null;
                        dataOutputStream = null;
                        fileInputStream = fileInputStream2;
                        try {
                            this.requestCallBack.onError(this, IRongCoreEnum.CoreErrorCode.RC_NET_UNAVAILABLE.getValue());
                            FwLog.write(3, 0, FwLog.LogTag.L_MEDIA_S.getTag(), "stacks", FwLog.stackToString(e));
                            StatsDataManager.getInstance().recordMediaUpload(false, getUploadPlatformTag(), Uri.parse(this.serverIp).getHost(), -1, -1);
                            closeOutputStream(byteArrayOutputStream);
                            closeInputStream(bufferedInputStream);
                            closeOutputStream(dataOutputStream);
                            closeInputStream(fileInputStream);
                            disconnect(this.conn);
                            return;
                        } catch (Throwable th) {
                            th = th;
                            closeOutputStream(byteArrayOutputStream);
                            closeInputStream(bufferedInputStream);
                            closeOutputStream(dataOutputStream);
                            closeInputStream(fileInputStream);
                            disconnect(this.conn);
                            throw th;
                        }
                    } catch (Throwable th2) {
                        th = th2;
                        bufferedInputStream = null;
                        dataOutputStream = null;
                        fileInputStream = fileInputStream2;
                        closeOutputStream(byteArrayOutputStream);
                        closeInputStream(bufferedInputStream);
                        closeOutputStream(dataOutputStream);
                        closeInputStream(fileInputStream);
                        disconnect(this.conn);
                        throw th;
                    }
                }
                int length = formData.length() + iAvailable + str.length();
                this.conn.setRequestProperty("Content-Length", length + "");
                this.conn.setFixedLengthStreamingMode(length);
                this.conn.connect();
                dataOutputStream = new DataOutputStream(this.conn.getOutputStream());
                try {
                    dataOutputStream.writeBytes(formData);
                    int length2 = formData.length();
                    int length3 = formData.length();
                    this.requestCallBack.onProgress(this, 1);
                    byte[] bArr = new byte[65536];
                    int i2 = 1;
                    while (true) {
                        int i3 = fileInputStream2.read(bArr);
                        if (i3 == -1) {
                            break;
                        }
                        try {
                            if (this.isCancel) {
                                RLog.d(TAG, "upload cancel,tag is:" + this.tag);
                                break;
                            }
                            dataOutputStream.write(bArr, i, i3);
                            length2 += i3;
                            length3 += i3;
                            int i4 = (int) ((length2 * 100) / length);
                            if (i4 > i2) {
                                this.requestCallBack.onProgress(this, i4);
                                i2 = i4;
                            }
                            if (length3 > 2097152) {
                                dataOutputStream.flush();
                                length3 = 0;
                            }
                            i = 0;
                        } catch (Exception e2) {
                            e = e2;
                            bufferedInputStream = null;
                            fileInputStream = fileInputStream2;
                            this.requestCallBack.onError(this, IRongCoreEnum.CoreErrorCode.RC_NET_UNAVAILABLE.getValue());
                            FwLog.write(3, 0, FwLog.LogTag.L_MEDIA_S.getTag(), "stacks", FwLog.stackToString(e));
                            StatsDataManager.getInstance().recordMediaUpload(false, getUploadPlatformTag(), Uri.parse(this.serverIp).getHost(), -1, -1);
                            closeOutputStream(byteArrayOutputStream);
                            closeInputStream(bufferedInputStream);
                            closeOutputStream(dataOutputStream);
                            closeInputStream(fileInputStream);
                            disconnect(this.conn);
                            return;
                        } catch (Throwable th3) {
                            th = th3;
                            bufferedInputStream = null;
                            fileInputStream = fileInputStream2;
                            closeOutputStream(byteArrayOutputStream);
                            closeInputStream(bufferedInputStream);
                            closeOutputStream(dataOutputStream);
                            closeInputStream(fileInputStream);
                            disconnect(this.conn);
                            throw th;
                        }
                    }
                    closeOutputStream(null);
                    closeInputStream(null);
                    closeOutputStream(dataOutputStream);
                    closeInputStream(fileInputStream2);
                    disconnect(this.conn);
                } catch (Exception e3) {
                    e = e3;
                    fileInputStream = fileInputStream2;
                    bufferedInputStream = null;
                } catch (Throwable th4) {
                    th = th4;
                    fileInputStream = fileInputStream2;
                    bufferedInputStream = null;
                }
            } catch (Exception e4) {
                e = e4;
                fileInputStream = fileInputStream2;
                bufferedInputStream = null;
                dataOutputStream = null;
            } catch (Throwable th5) {
                th = th5;
                fileInputStream = fileInputStream2;
                bufferedInputStream = null;
                dataOutputStream = null;
            }
        } catch (Exception e5) {
            e = e5;
            bufferedInputStream = null;
            dataOutputStream = null;
            fileInputStream = null;
        } catch (Throwable th6) {
            th = th6;
            bufferedInputStream = null;
            dataOutputStream = null;
            fileInputStream = null;
        }
    }

    protected boolean isSuccessful(int responseCode, String host) {
        if (responseCode >= 200 && responseCode < 300) {
            return true;
        }
        FwLog.write(-1, 0, FwLog.LogTag.L_MEDIA_STATISTICS_S.getTag(), "id|code|type|host", Long.valueOf(this.uploadId), Integer.valueOf(responseCode), getUploadPlatformTag(), host);
        RequestCallBack requestCallBack = this.requestCallBack;
        if (responseCode >= 400 && responseCode < 500) {
            responseCode = IRongCoreEnum.CoreErrorCode.RC_MEDIA_FILE_FORMAT_NOT_SUPPORTED.code;
        }
        requestCallBack.onError(this, responseCode);
        return false;
    }

    public static void closeOutputStream(OutputStream outputStream) throws IOException {
        if (outputStream != null) {
            try {
                outputStream.close();
            } catch (IOException e) {
                RLog.e(TAG, "closeOutputStream", e);
            }
        }
    }

    public static void closeInputStream(InputStream inputStream) {
        if (inputStream != null) {
            try {
                inputStream.close();
            } catch (IOException e) {
                RLog.e(TAG, "closeInputStream", e);
            }
        }
    }

    protected void disconnect(HttpURLConnection conn) {
        if (conn != null) {
            conn.disconnect();
        }
    }

    public RequestCallBack getRequestCallBack() {
        return this.requestCallBack;
    }

    private void printUploadResultLog(Map<String, List<String>> map, int responseCode) {
        FwLog.write(4, 0, FwLog.LogTag.L_MEDIA_UPLOAD_R.getTag(), "id|type|requestId|code", Long.valueOf(this.uploadId), getUploadPlatformTag(), getRequestId(map), Integer.valueOf(responseCode));
    }

    private String getRequestId(Map<String, List<String>> map) {
        if (map == null) {
            return "";
        }
        String requestIdByKey = getRequestIdByKey(map, OSSHeaders.OSS_HEADER_REQUEST_ID);
        if (!TextUtils.isEmpty(requestIdByKey)) {
            return requestIdByKey;
        }
        String requestIdByKey2 = getRequestIdByKey(map, "X-Reqid");
        if (!TextUtils.isEmpty(requestIdByKey2)) {
            return requestIdByKey2;
        }
        String requestIdByKey3 = getRequestIdByKey(map, "x-bce-request-id");
        if (!TextUtils.isEmpty(requestIdByKey3)) {
            return requestIdByKey3;
        }
        String requestIdByKey4 = getRequestIdByKey(map, "x-amz-request-id");
        if (!TextUtils.isEmpty(requestIdByKey4)) {
            return requestIdByKey4;
        }
        String requestIdByKey5 = getRequestIdByKey(map, "x-amz-id-2");
        TextUtils.isEmpty(requestIdByKey5);
        return requestIdByKey5;
    }

    private String getRequestIdByKey(Map<String, List<String>> map, String key) {
        List<String> list;
        return (map == null || TextUtils.isEmpty(key) || (list = map.get(key)) == null || list.size() <= 0) ? "" : list.get(0);
    }
}
