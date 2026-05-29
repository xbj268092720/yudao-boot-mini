package io.rong.common.rlog;

import io.rong.common.dlog.LogThreadPool;
import io.rong.imlib.common.NetUtils;
import io.rong.imlib.filetransfer.download.BaseRequest;
import io.rong.imlib.filetransfer.sse.SSEManager;
import java.io.BufferedReader;
import java.io.DataOutputStream;
import java.io.File;
import java.io.FileInputStream;
import java.io.IOException;
import java.io.InputStream;
import java.io.InputStreamReader;
import java.net.HttpURLConnection;

/* loaded from: classes2.dex */
public class RLogReporter {
    private static final String BOUNDARY = "03297e90-eed0-4cec-b18b-92d2574b9331";
    LogThreadPool mLogThreadPool = new LogThreadPool(1);
    private UploadCallback mUploadCallback;

    public interface IUploadListener {
        void onUploadFinish(boolean result, String filePath);
    }

    public interface UploadCallback {
        public static final int FILE_EMPTY = -3;
        public static final int FILE_NOT_FOUND = -4;
        public static final int HTTP_ERROR = -5;
        public static final int PARAMS_ERROR = -1;
        public static final int SERVER_ERROR = -2;

        void fail(int errorCode, String msg, Throwable e);

        void success();
    }

    public void report(final UploadConfig pConfig, final IUploadListener pListener) {
        this.mLogThreadPool.getExecutorService().submit(new Runnable() { // from class: io.rong.common.rlog.RLogReporter.1
            @Override // java.lang.Runnable
            public void run() throws Throwable {
                boolean zUploadFile = RLogReporter.this.uploadFile(pConfig);
                IUploadListener iUploadListener = pListener;
                if (iUploadListener != null) {
                    iUploadListener.onUploadFinish(zUploadFile, pConfig.getFilePath());
                }
            }
        });
    }

    public void report(final UploadConfig pConfig) {
        report(pConfig, null);
    }

    /* JADX INFO: Access modifiers changed from: private */
    /* JADX WARN: Removed duplicated region for block: B:102:0x01e7  */
    /* JADX WARN: Removed duplicated region for block: B:123:0x01f6 A[EXC_TOP_SPLITTER, SYNTHETIC] */
    /* JADX WARN: Removed duplicated region for block: B:131:0x01ec A[EXC_TOP_SPLITTER, SYNTHETIC] */
    /* JADX WARN: Removed duplicated region for block: B:138:0x0200 A[EXC_TOP_SPLITTER, SYNTHETIC] */
    /* JADX WARN: Removed duplicated region for block: B:153:? A[SYNTHETIC] */
    /* JADX WARN: Unsupported multi-entry loop pattern (BACK_EDGE: B:58:0x0189 -> B:135:0x01de). Please report as a decompilation issue!!! */
    /*
        Code decompiled incorrectly, please refer to instructions dump.
    */
    public boolean uploadFile(UploadConfig pConfig) throws Throwable {
        InputStream inputStream;
        DataOutputStream dataOutputStream;
        FileInputStream fileInputStream;
        RLog.i("RongLog", "uploadFile begin.");
        File file = new File(pConfig.getFilePath());
        boolean z = false;
        HttpURLConnection httpURLConnection = null;
        if (!file.exists()) {
            RLog.e("RongLog", "file not found " + pConfig.getFilePath());
            UploadCallback uploadCallback = this.mUploadCallback;
            if (uploadCallback != null) {
                uploadCallback.fail(-4, "file not found", null);
            }
            return false;
        }
        if (file.length() <= 0) {
            UploadCallback uploadCallback2 = this.mUploadCallback;
            if (uploadCallback2 != null) {
                uploadCallback2.fail(-3, "file length is 0", null);
            }
            return true;
        }
        if (pConfig.getUserId() != null && pConfig.getSdkVer() != null) {
            try {
            } catch (IOException e) {
                RLog.e("RongLog", "uploadFile", e);
            }
            if (pConfig.getAppKey() != null) {
                try {
                    HttpURLConnection httpURLConnectionCreateURLConnection = NetUtils.createURLConnection(pConfig.getUploadUrl());
                    try {
                        httpURLConnectionCreateURLConnection.setConnectTimeout(15000);
                        httpURLConnectionCreateURLConnection.setReadTimeout(5000);
                        httpURLConnectionCreateURLConnection.setDoInput(true);
                        httpURLConnectionCreateURLConnection.setDoOutput(true);
                        httpURLConnectionCreateURLConnection.setUseCaches(false);
                        httpURLConnectionCreateURLConnection.setRequestMethod(BaseRequest.METHOD_POST);
                        httpURLConnectionCreateURLConnection.setRequestProperty("RC-Type", "console");
                        httpURLConnectionCreateURLConnection.setRequestProperty("RC-App-Key", pConfig.getAppKey());
                        httpURLConnectionCreateURLConnection.setRequestProperty("RC-User-ID", pConfig.getUserId());
                        httpURLConnectionCreateURLConnection.setRequestProperty("RC-SDK-Version", pConfig.getSdkVer());
                        httpURLConnectionCreateURLConnection.setRequestProperty("RC-Platform", SSEManager.PLATFORM_VALUE);
                        httpURLConnectionCreateURLConnection.setRequestProperty("RC-Start-Time", pConfig.getStartTime());
                        httpURLConnectionCreateURLConnection.setRequestProperty("RC-End-Time", pConfig.getEndTime());
                        httpURLConnectionCreateURLConnection.setRequestProperty("Content-Type", "multipart/form-data; boundary=03297e90-eed0-4cec-b18b-92d2574b9331");
                        dataOutputStream = new DataOutputStream(httpURLConnectionCreateURLConnection.getOutputStream());
                        try {
                            dataOutputStream.writeBytes("--03297e90-eed0-4cec-b18b-92d2574b9331\r\n");
                            dataOutputStream.writeBytes("Content-Disposition: form-data; name=\"fileLog\"; filename=\"fileLog.gz\"\r\n");
                            dataOutputStream.writeBytes("Content-Type: application/octet-stream\r\n\r\n");
                            fileInputStream = new FileInputStream(file);
                            try {
                                byte[] bArr = new byte[1024];
                                while (true) {
                                    int i = fileInputStream.read(bArr);
                                    if (i == -1) {
                                        break;
                                    }
                                    dataOutputStream.write(bArr, 0, i);
                                }
                                dataOutputStream.writeBytes("\r\n--03297e90-eed0-4cec-b18b-92d2574b9331--\r\n");
                                dataOutputStream.flush();
                                inputStream = httpURLConnectionCreateURLConnection.getInputStream();
                                try {
                                    BufferedReader bufferedReader = new BufferedReader(new InputStreamReader(inputStream));
                                    StringBuilder sb = new StringBuilder();
                                    while (true) {
                                        String line = bufferedReader.readLine();
                                        if (line == null) {
                                            break;
                                        }
                                        sb.append(line);
                                    }
                                    String string = sb.toString();
                                    if (string.contains("\"code\":0")) {
                                        RLog.d("RongLog", "response = " + string);
                                        RLog.i("RongLog", "upload success path is" + pConfig.getFilePath());
                                        UploadCallback uploadCallback3 = this.mUploadCallback;
                                        if (uploadCallback3 != null) {
                                            uploadCallback3.success();
                                        }
                                        z = true;
                                    } else {
                                        RLog.e("RongLog", "upload error server invalidate");
                                        UploadCallback uploadCallback4 = this.mUploadCallback;
                                        if (uploadCallback4 != null) {
                                            uploadCallback4.fail(-2, string, null);
                                        }
                                    }
                                    if (httpURLConnectionCreateURLConnection != null) {
                                        httpURLConnectionCreateURLConnection.disconnect();
                                    }
                                    try {
                                        fileInputStream.close();
                                    } catch (IOException e2) {
                                        RLog.e("RongLog", "uploadFile", e2);
                                    }
                                    if (inputStream != null) {
                                        try {
                                            inputStream.close();
                                        } catch (IOException e3) {
                                            RLog.e("RongLog", "uploadFile", e3);
                                        }
                                    }
                                    dataOutputStream.close();
                                } catch (Exception e4) {
                                    e = e4;
                                    httpURLConnection = httpURLConnectionCreateURLConnection;
                                    try {
                                        RLog.e("RongLog", "http error", e);
                                        UploadCallback uploadCallback5 = this.mUploadCallback;
                                        if (uploadCallback5 != null) {
                                            uploadCallback5.fail(-5, "http error", e);
                                        }
                                        if (httpURLConnection != null) {
                                            httpURLConnection.disconnect();
                                        }
                                        if (fileInputStream != null) {
                                            try {
                                                fileInputStream.close();
                                            } catch (IOException e5) {
                                                RLog.e("RongLog", "uploadFile", e5);
                                            }
                                        }
                                        if (inputStream != null) {
                                            try {
                                                inputStream.close();
                                            } catch (IOException e6) {
                                                RLog.e("RongLog", "uploadFile", e6);
                                            }
                                        }
                                        if (dataOutputStream != null) {
                                            dataOutputStream.close();
                                        }
                                        RLog.i("RongLog", "uploadFile end.");
                                        return z;
                                    } catch (Throwable th) {
                                        th = th;
                                        if (httpURLConnection != null) {
                                            httpURLConnection.disconnect();
                                        }
                                        if (fileInputStream != null) {
                                            try {
                                                fileInputStream.close();
                                            } catch (IOException e7) {
                                                RLog.e("RongLog", "uploadFile", e7);
                                            }
                                        }
                                        if (inputStream != null) {
                                            try {
                                                inputStream.close();
                                            } catch (IOException e8) {
                                                RLog.e("RongLog", "uploadFile", e8);
                                            }
                                        }
                                        if (dataOutputStream == null) {
                                            try {
                                                dataOutputStream.close();
                                                throw th;
                                            } catch (IOException e9) {
                                                RLog.e("RongLog", "uploadFile", e9);
                                                throw th;
                                            }
                                        }
                                        throw th;
                                    }
                                } catch (Throwable th2) {
                                    th = th2;
                                    httpURLConnection = httpURLConnectionCreateURLConnection;
                                    if (httpURLConnection != null) {
                                    }
                                    if (fileInputStream != null) {
                                    }
                                    if (inputStream != null) {
                                    }
                                    if (dataOutputStream == null) {
                                    }
                                }
                            } catch (Exception e10) {
                                e = e10;
                                inputStream = null;
                            } catch (Throwable th3) {
                                th = th3;
                                inputStream = null;
                            }
                        } catch (Exception e11) {
                            e = e11;
                            inputStream = null;
                            fileInputStream = null;
                        } catch (Throwable th4) {
                            th = th4;
                            inputStream = null;
                            fileInputStream = null;
                        }
                    } catch (Exception e12) {
                        e = e12;
                        inputStream = null;
                        dataOutputStream = null;
                        fileInputStream = null;
                    } catch (Throwable th5) {
                        th = th5;
                        inputStream = null;
                        dataOutputStream = null;
                        fileInputStream = null;
                    }
                } catch (Exception e13) {
                    e = e13;
                    inputStream = null;
                    dataOutputStream = null;
                    fileInputStream = null;
                } catch (Throwable th6) {
                    th = th6;
                    inputStream = null;
                    dataOutputStream = null;
                    fileInputStream = null;
                }
                RLog.i("RongLog", "uploadFile end.");
                return z;
            }
        }
        RLog.e("RongLog", "params is empty ");
        UploadCallback uploadCallback6 = this.mUploadCallback;
        if (uploadCallback6 != null) {
            uploadCallback6.fail(-1, "params error", null);
        }
        return false;
    }

    public void setUploadCallback(UploadCallback pUploadCallback) {
        this.mUploadCallback = pUploadCallback;
    }

    public static class UploadConfig {
        private String appKey;
        private String endTime;
        private String filePath;
        private String sdkVer;
        private String startTime;
        private String uploadUrl;
        private String userId;

        public UploadConfig(String pUploadUrl, String pFilePath, String pStartTime, String pEndTime, String pSdkVer, String pAppKey, String pUserId) {
            this.uploadUrl = pUploadUrl;
            this.filePath = pFilePath;
            this.startTime = pStartTime;
            this.endTime = pEndTime;
            this.sdkVer = pSdkVer;
            this.appKey = pAppKey;
            this.userId = pUserId;
        }

        public String getUploadUrl() {
            return this.uploadUrl;
        }

        public String getFilePath() {
            return this.filePath;
        }

        public String getStartTime() {
            return this.startTime;
        }

        public String getEndTime() {
            return this.endTime;
        }

        public String getSdkVer() {
            return this.sdkVer;
        }

        public String getAppKey() {
            return this.appKey;
        }

        public String getUserId() {
            return this.userId;
        }
    }
}
