package io.rong.imlib.filetransfer;

import android.net.Uri;
import android.os.SystemClock;
import android.text.TextUtils;
import com.dtf.voice.constant.SDKConstants;
import com.google.gson.Gson;
import faceverify.a0;
import io.rong.common.FileUtils;
import io.rong.common.fwlog.FwLog;
import io.rong.common.rlog.RLog;
import io.rong.imlib.IRongCoreEnum;
import io.rong.imlib.NativeClient;
import io.rong.imlib.common.NetUtils;
import io.rong.imlib.filetransfer.FtConst;
import io.rong.imlib.filetransfer.download.BaseRequest;
import io.rong.imlib.filetransfer.download.MediaDownloadEngine;
import io.rong.imlib.filetransfer.upload.MediaUploadEngine;
import io.rong.imlib.model.PrivateSliceUploadInfo;
import io.rong.imlib.stats.StatsDataManager;
import java.io.BufferedInputStream;
import java.io.ByteArrayOutputStream;
import java.io.DataOutputStream;
import java.io.File;
import java.io.FileInputStream;
import java.io.OutputStream;
import java.io.UnsupportedEncodingException;
import java.net.HttpURLConnection;
import java.net.URLEncoder;
import java.util.UUID;
import org.json.JSONException;
import org.json.JSONObject;

/* loaded from: classes2.dex */
public class PrivateSliceUploadRequest extends Request {
    private static final String Boundary = "--526f6e67436c6f7564";
    private static final String PATH = "path";
    private static final String TAG = "rc_url";
    private static final String TYPE = "type";
    PrivateSliceUploadInfo privateSliceUploadInfo;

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

    public PrivateSliceUploadRequest(Configuration config, RequestCallBack requestCallBack) {
        super(config, requestCallBack);
    }

    @Override // io.rong.imlib.filetransfer.Request
    public void sendRequest() throws Throwable {
        int iDoAuth = this.requestCallBack.doAuth(this);
        if (iDoAuth != 0) {
            this.requestCallBack.onError(this, iDoAuth);
            return;
        }
        try {
            this.conn = NetUtils.createURLConnection(this.serverIp);
            if (MediaUploadEngine.getInstance().getInterceptor() != null) {
                final Thread threadCurrentThread = Thread.currentThread();
                MediaUploadEngine.getInstance().getInterceptor().onUploadConnect(this.conn, this, new MediaDownloadEngine.HttpDownloadInterceptor.Callback() { // from class: io.rong.imlib.filetransfer.PrivateSliceUploadRequest.1
                    @Override // io.rong.imlib.filetransfer.download.MediaDownloadEngine.HttpDownloadInterceptor.Callback
                    public void onComplete(HttpURLConnection t) throws Throwable {
                        if (t == null) {
                            PrivateSliceUploadRequest.this.requestCallBack.onError(PrivateSliceUploadRequest.this, IRongCoreEnum.CoreErrorCode.RC_REQUEST_INTERCEPTOR_NULL_EXCEPTION.getValue());
                            return;
                        }
                        PrivateSliceUploadRequest.this.conn = t;
                        if (Thread.currentThread().equals(threadCurrentThread)) {
                            PrivateSliceUploadRequest.this.send();
                        } else {
                            MediaUploadEngine.getInstance().execute(new Runnable() { // from class: io.rong.imlib.filetransfer.PrivateSliceUploadRequest.1.1
                                @Override // java.lang.Runnable
                                public void run() throws Throwable {
                                    PrivateSliceUploadRequest.this.send();
                                }
                            });
                        }
                    }
                });
            } else {
                send();
            }
        } catch (Exception e) {
            this.requestCallBack.onError(this, IRongCoreEnum.CoreErrorCode.RC_NET_UNAVAILABLE.getValue());
            FwLog.write(3, 0, FwLog.LogTag.L_MEDIA_S.getTag(), "stacks", FwLog.stackToString(e));
            StatsDataManager.getInstance().recordMediaUpload(false, getUploadPlatformTag(), Uri.parse(this.serverIp).getHost(), -1, -1);
            disconnect(this.conn);
        }
    }

    /* JADX INFO: Access modifiers changed from: private */
    /* JADX WARN: Code restructure failed: missing block: B:43:0x01be, code lost:
    
        r19 = r12;
     */
    /* JADX WARN: Code restructure failed: missing block: B:44:0x01c0, code lost:
    
        r10.writeBytes(r13);
        r10.flush();
        r0 = r27.conn.getResponseCode();
        r12 = android.net.Uri.parse(r27.serverIp).getHost();
     */
    /* JADX WARN: Code restructure failed: missing block: B:45:0x01da, code lost:
    
        if (isSuccessful(r0, r12) != false) goto L47;
     */
    /* JADX WARN: Code restructure failed: missing block: B:47:0x01dd, code lost:
    
        r13 = new java.io.BufferedInputStream(r27.conn.getInputStream());
     */
    /* JADX WARN: Code restructure failed: missing block: B:48:0x01e8, code lost:
    
        r14 = new java.io.ByteArrayOutputStream(1024);
     */
    /* JADX WARN: Code restructure failed: missing block: B:49:0x01ef, code lost:
    
        r1 = r13.read();
     */
    /* JADX WARN: Code restructure failed: missing block: B:51:0x01f4, code lost:
    
        if (r1 == (-1)) goto L145;
     */
    /* JADX WARN: Code restructure failed: missing block: B:52:0x01f6, code lost:
    
        r14.write(r1);
     */
    /* JADX WARN: Code restructure failed: missing block: B:54:0x01fa, code lost:
    
        r0 = th;
     */
    /* JADX WARN: Code restructure failed: missing block: B:55:0x01fb, code lost:
    
        r4 = r8;
        r3 = r10;
        r2 = r13;
        r1 = r14;
     */
    /* JADX WARN: Code restructure failed: missing block: B:56:0x0201, code lost:
    
        r0 = e;
     */
    /* JADX WARN: Code restructure failed: missing block: B:57:0x0202, code lost:
    
        r4 = r8;
        r3 = r10;
        r2 = r13;
        r1 = r14;
     */
    /* JADX WARN: Code restructure failed: missing block: B:58:0x0208, code lost:
    
        r1 = io.rong.common.fwlog.FwLog.LogTag.L_MEDIA_UPLOAD_R.getTag();
        r4 = new java.lang.Object[3];
     */
    /* JADX WARN: Code restructure failed: missing block: B:59:0x0213, code lost:
    
        r15 = r8;
        r26 = r9;
     */
    /* JADX WARN: Code restructure failed: missing block: B:60:0x0216, code lost:
    
        r4[0] = java.lang.Long.valueOf(r27.uploadId);
        r4[1] = getUploadPlatformTag();
        r4[2] = java.lang.Integer.valueOf(r0);
        io.rong.common.fwlog.FwLog.write(4, 0, r1, "id|type|code", r4);
        r8 = android.os.SystemClock.elapsedRealtime() - r5;
     */
    /* JADX WARN: Code restructure failed: missing block: B:61:0x0241, code lost:
    
        r16 = r10;
        r17 = r13;
     */
    /* JADX WARN: Code restructure failed: missing block: B:62:0x024d, code lost:
    
        io.rong.imlib.common.ExecutorFactory.getInstance().PriorityExecutor().execute(new io.rong.imlib.filetransfer.PrivateSliceUploadRequest.AnonymousClass2(r27));
        r20 = io.rong.imlib.stats.StatsDataManager.getInstance();
     */
    /* JADX WARN: Code restructure failed: missing block: B:63:0x0259, code lost:
    
        if (r0 < 200) goto L67;
     */
    /* JADX WARN: Code restructure failed: missing block: B:65:0x025d, code lost:
    
        if (r0 >= 300) goto L67;
     */
    /* JADX WARN: Code restructure failed: missing block: B:66:0x025f, code lost:
    
        r21 = true;
     */
    /* JADX WARN: Code restructure failed: missing block: B:67:0x0262, code lost:
    
        r21 = false;
     */
    /* JADX WARN: Code restructure failed: missing block: B:68:0x0264, code lost:
    
        r20.recordMediaUpload(r21, getUploadPlatformTag(), r12, (int) r27.fileLength, (int) r8);
        r0 = r27.privateSliceUploadInfo;
        r0.setSlice(r0.getSlice() + r19);
        r27.privateSliceUploadInfo.setTime(java.lang.System.currentTimeMillis());
        savePrivateSliceUploadInfo(r27.privateSliceUploadInfo);
     */
    /* JADX WARN: Code restructure failed: missing block: B:69:0x0290, code lost:
    
        r1 = r14;
        r4 = r15;
        r3 = r16;
        r2 = r17;
        r0 = r26;
        r9 = 1;
        r10 = 0;
     */
    /* JADX WARN: Code restructure failed: missing block: B:70:0x029c, code lost:
    
        r0 = th;
     */
    /* JADX WARN: Code restructure failed: missing block: B:72:0x029e, code lost:
    
        r0 = e;
     */
    /* JADX WARN: Code restructure failed: missing block: B:74:0x02a0, code lost:
    
        r0 = th;
     */
    /* JADX WARN: Code restructure failed: missing block: B:76:0x02a2, code lost:
    
        r0 = e;
     */
    /* JADX WARN: Code restructure failed: missing block: B:78:0x02a4, code lost:
    
        r0 = th;
     */
    /* JADX WARN: Code restructure failed: missing block: B:79:0x02a5, code lost:
    
        r15 = r8;
     */
    /* JADX WARN: Code restructure failed: missing block: B:80:0x02a6, code lost:
    
        r16 = r10;
        r17 = r13;
     */
    /* JADX WARN: Code restructure failed: missing block: B:81:0x02aa, code lost:
    
        r1 = r14;
     */
    /* JADX WARN: Code restructure failed: missing block: B:82:0x02ac, code lost:
    
        r0 = e;
     */
    /* JADX WARN: Code restructure failed: missing block: B:83:0x02ad, code lost:
    
        r15 = r8;
     */
    /* JADX WARN: Code restructure failed: missing block: B:84:0x02ae, code lost:
    
        r16 = r10;
        r17 = r13;
     */
    /* JADX WARN: Code restructure failed: missing block: B:85:0x02b2, code lost:
    
        r1 = r14;
     */
    /* JADX WARN: Code restructure failed: missing block: B:86:0x02b4, code lost:
    
        r0 = th;
     */
    /* JADX WARN: Code restructure failed: missing block: B:87:0x02b5, code lost:
    
        r15 = r8;
        r16 = r10;
        r17 = r13;
     */
    /* JADX WARN: Code restructure failed: missing block: B:88:0x02ba, code lost:
    
        r4 = r15;
        r3 = r16;
        r2 = r17;
     */
    /* JADX WARN: Code restructure failed: missing block: B:89:0x02c1, code lost:
    
        r0 = e;
     */
    /* JADX WARN: Code restructure failed: missing block: B:90:0x02c2, code lost:
    
        r15 = r8;
        r16 = r10;
        r17 = r13;
     */
    /* JADX WARN: Code restructure failed: missing block: B:91:0x02c7, code lost:
    
        r4 = r15;
        r3 = r16;
        r2 = r17;
     */
    /* JADX WARN: Multi-variable type inference failed */
    /* JADX WARN: Type inference failed for: r10v0 */
    /* JADX WARN: Type inference failed for: r10v2, types: [boolean, int] */
    /* JADX WARN: Type inference failed for: r10v6 */
    /* JADX WARN: Type inference failed for: r9v0 */
    /* JADX WARN: Type inference failed for: r9v10 */
    /* JADX WARN: Type inference failed for: r9v2, types: [boolean] */
    /*
        Code decompiled incorrectly, please refer to instructions dump.
    */
    public void send() throws Throwable {
        BufferedInputStream bufferedInputStream;
        DataOutputStream dataOutputStream;
        OutputStream outputStream;
        FileInputStream fileInputStream;
        OutputStream outputStream2;
        FileInputStream fileInputStream2;
        int iCurrentProgress;
        int currentSlice;
        OutputStream outputStream3;
        DataOutputStream dataOutputStream2;
        byte[] bArr;
        int i;
        int i2;
        int i3;
        int i4;
        byte[] bArr2;
        ?? r9 = 1;
        ?? r10 = 0;
        ByteArrayOutputStream byteArrayOutputStream = null;
        try {
            try {
                if (FileUtils.uriStartWithFile(Uri.parse(this.filePath))) {
                    fileInputStream2 = new FileInputStream(new File(this.filePath.substring(7)));
                } else {
                    fileInputStream2 = (FileInputStream) this.mContext.getContentResolver().openInputStream(Uri.parse(this.filePath));
                }
                fileInputStream = fileInputStream2;
                try {
                    this.fileLength = fileInputStream.available();
                    if (this.fileLength < 0) {
                        this.requestCallBack.onError(this, IRongCoreEnum.CoreErrorCode.RC_MEDIA_EXCEPTION.getValue());
                    }
                    PrivateSliceUploadInfo privateSliceUploadInfo = getPrivateSliceUploadInfo();
                    this.privateSliceUploadInfo = privateSliceUploadInfo;
                    if (privateSliceUploadInfo.getSlice() > 0) {
                        RLog.d(a0.KEY_UPLOAD_CONFIG, "skip:" + fileInputStream.skip(this.privateSliceUploadInfo.getSlice()));
                    }
                    iCurrentProgress = this.privateSliceUploadInfo.currentProgress(0);
                    bufferedInputStream = null;
                    dataOutputStream = null;
                    outputStream2 = null;
                } catch (Exception e) {
                    e = e;
                    bufferedInputStream = null;
                    dataOutputStream = null;
                    outputStream2 = null;
                } catch (Throwable th) {
                    th = th;
                    bufferedInputStream = null;
                    dataOutputStream = null;
                    outputStream = null;
                }
            } catch (Throwable th2) {
                th = th2;
            }
        } catch (Exception e2) {
            e = e2;
            bufferedInputStream = null;
            dataOutputStream = null;
            outputStream2 = null;
            fileInputStream = null;
        } catch (Throwable th3) {
            th = th3;
            bufferedInputStream = null;
            dataOutputStream = null;
            outputStream = null;
            fileInputStream = null;
        }
        loop0: while (!this.privateSliceUploadInfo.isUploadFinish()) {
            try {
                String tag = FwLog.LogTag.L_MEDIA_UPLOAD_T.getTag();
                Object[] objArr = new Object[2];
                objArr[r10] = Long.valueOf(this.uploadId);
                objArr[r9] = getUploadPlatformTag();
                FwLog.write(4, r10, tag, "id|type", objArr);
                long jElapsedRealtime = SystemClock.elapsedRealtime();
                this.conn.setUseCaches(r10);
                this.conn.setDoOutput(r9);
                this.conn.setDoInput(r9);
                this.conn.setRequestMethod(this.method);
                this.conn.setConnectTimeout(SDKConstants.RECORD_MAX_DURATION);
                this.conn.setRequestProperty("Connection", BaseRequest.CONNECTION_CLOSE);
                String str = "\r\n--" + getBoundary() + "--";
                if (!enableEndBoundary()) {
                    str = "";
                }
                headers(this.conn);
                this.conn.setRequestProperty("Charset", "UTF-8");
                this.conn.setRequestProperty("Content-Type", getContentType());
                String formData = getFormData();
                currentSlice = this.privateSliceUploadInfo.getCurrentSlice();
                int length = formData.length() + currentSlice + str.length();
                int i5 = iCurrentProgress;
                this.conn.setRequestProperty("Content-Length", length + "");
                this.conn.setFixedLengthStreamingMode(length);
                this.conn.connect();
                outputStream3 = this.conn.getOutputStream();
                try {
                    dataOutputStream2 = new DataOutputStream(outputStream3);
                    try {
                        dataOutputStream2.writeBytes(formData);
                        bArr = new byte[65536];
                        i = currentSlice;
                        i2 = i5;
                        i3 = 0;
                    } catch (Exception e3) {
                        e = e3;
                        outputStream2 = outputStream3;
                        dataOutputStream = dataOutputStream2;
                    } catch (Throwable th4) {
                        th = th4;
                        outputStream = outputStream3;
                        dataOutputStream = dataOutputStream2;
                    }
                } catch (Exception e4) {
                    e = e4;
                    outputStream2 = outputStream3;
                } catch (Throwable th5) {
                    th = th5;
                    outputStream = outputStream3;
                }
            } catch (Exception e5) {
                e = e5;
            }
            while (true) {
                if (i <= 0) {
                    break;
                }
                try {
                    if (this.isCancel) {
                        break loop0;
                    }
                    if (i > 65536) {
                        i4 = currentSlice;
                        dataOutputStream2.write(bArr, 0, fileInputStream.read(bArr));
                        i3 += 65536;
                        bArr2 = bArr;
                        i -= 65536;
                    } else {
                        i4 = currentSlice;
                        byte[] bArr3 = new byte[i];
                        bArr2 = bArr;
                        dataOutputStream2.write(bArr3, 0, fileInputStream.read(bArr3));
                        i3 += i;
                        i = 0;
                    }
                    int iCurrentProgress2 = this.privateSliceUploadInfo.currentProgress(i3);
                    if (i2 < iCurrentProgress2) {
                        this.requestCallBack.onProgress(this, iCurrentProgress2);
                        i2 = iCurrentProgress2;
                    }
                    currentSlice = i4;
                    bArr = bArr2;
                } catch (Exception e6) {
                    e = e6;
                    outputStream2 = outputStream3;
                    dataOutputStream = dataOutputStream2;
                    this.requestCallBack.onError(this, IRongCoreEnum.CoreErrorCode.RC_NET_UNAVAILABLE.getValue());
                    FwLog.write(3, 0, FwLog.LogTag.L_MEDIA_S.getTag(), "stacks", FwLog.stackToString(e));
                    StatsDataManager.getInstance().recordMediaUpload(false, getUploadPlatformTag(), Uri.parse(this.serverIp).getHost(), -1, -1);
                    closeOutputStream(byteArrayOutputStream);
                    closeInputStream(bufferedInputStream);
                    closeOutputStream(dataOutputStream);
                    closeOutputStream(outputStream2);
                    closeInputStream(fileInputStream);
                    disconnect(this.conn);
                } catch (Throwable th6) {
                    th = th6;
                    outputStream = outputStream3;
                    dataOutputStream = dataOutputStream2;
                    closeOutputStream(byteArrayOutputStream);
                    closeInputStream(bufferedInputStream);
                    closeOutputStream(dataOutputStream);
                    closeOutputStream(outputStream);
                    closeInputStream(fileInputStream);
                    disconnect(this.conn);
                    throw th;
                }
                closeOutputStream(byteArrayOutputStream);
                closeInputStream(bufferedInputStream);
                closeOutputStream(dataOutputStream);
                closeOutputStream(outputStream2);
                closeInputStream(fileInputStream);
                disconnect(this.conn);
            }
            closeOutputStream(byteArrayOutputStream);
            closeInputStream(bufferedInputStream);
            closeOutputStream(dataOutputStream2);
            closeOutputStream(outputStream3);
            closeInputStream(fileInputStream);
            disconnect(this.conn);
            return;
        }
        String uploadedUrl = getUploadedUrl(byteArrayOutputStream.toString());
        this.requestCallBack.onProgress(this, 100);
        this.requestCallBack.onComplete(uploadedUrl);
        deletePrivateSliceUploadInfo();
        closeOutputStream(byteArrayOutputStream);
        closeInputStream(bufferedInputStream);
        closeOutputStream(dataOutputStream);
        closeOutputStream(outputStream2);
        closeInputStream(fileInputStream);
        disconnect(this.conn);
    }

    @Override // io.rong.imlib.filetransfer.Request
    public FtConst.MimeType getMimeType() {
        return this.mimeType;
    }

    @Override // io.rong.imlib.filetransfer.Request
    protected void headers(HttpURLConnection conn) {
        conn.setRequestProperty("Range", this.privateSliceUploadInfo.getRange());
        conn.setRequestProperty("X-File-Total-Size", String.valueOf(this.privateSliceUploadInfo.getTotalLength()));
        conn.setRequestProperty("X-File-TransactionId", this.privateSliceUploadInfo.getUploadId());
    }

    @Override // io.rong.imlib.filetransfer.Request
    public String getFormData() {
        return (((((((((("----526f6e67436c6f7564\r\nContent-Disposition: form-data; name=\"token\"\r\n\r\n" + this.token) + "\r\n--") + Boundary) + "\r\nContent-Disposition: form-data; name=\"key\"\r\n\r\n") + this.fileName) + "\r\n--") + Boundary) + "\r\nContent-Disposition: form-data; name=\"file\"; filename=\"") + fileNameEncoding(this.filePath.substring(this.filePath.lastIndexOf("/") + 1))) + "\"\r\nContent-Type: application/octet-stream") + "\r\n\r\n";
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

    private PrivateSliceUploadInfo getPrivateSliceUploadInfo() throws Throwable {
        String stringFromFile = FileUtils.getStringFromFile(NativeClient.getInstance().getSaveCacheDir() + File.separator + PrivateSliceUploadInfo.FILE_PREFIX + this.tag + PrivateSliceUploadInfo.FILE_SUFFIX);
        if (TextUtils.isEmpty(stringFromFile)) {
            PrivateSliceUploadInfo privateSliceUploadInfo = new PrivateSliceUploadInfo();
            privateSliceUploadInfo.setMessageId(this.tag);
            privateSliceUploadInfo.setUploadUrl(this.serverIp);
            privateSliceUploadInfo.setUploadId(UUID.randomUUID().toString());
            privateSliceUploadInfo.setTotalLength(this.fileLength);
            return privateSliceUploadInfo;
        }
        return (PrivateSliceUploadInfo) new Gson().fromJson(stringFromFile, PrivateSliceUploadInfo.class);
    }

    private void savePrivateSliceUploadInfo(PrivateSliceUploadInfo privateSliceUploadInfo) throws Throwable {
        FileUtils.saveFile(new Gson().toJson(privateSliceUploadInfo), NativeClient.getInstance().getSaveCacheDir() + File.separator + PrivateSliceUploadInfo.FILE_PREFIX + this.tag + PrivateSliceUploadInfo.FILE_SUFFIX);
    }

    private void deletePrivateSliceUploadInfo() {
        File file = new File(NativeClient.getInstance().getSaveCacheDir() + File.separator + PrivateSliceUploadInfo.FILE_PREFIX + this.tag + PrivateSliceUploadInfo.FILE_SUFFIX);
        if (!file.exists() || file.delete()) {
            return;
        }
        RLog.e(TAG, "delete failed!");
    }
}
