package io.rong.common.dlog;

import io.rong.common.dlog.DLog;
import io.rong.common.rlog.RLog;
import io.rong.common.rlog.RLogConfig;
import io.rong.imlib.common.NetUtils;
import io.rong.imlib.filetransfer.download.BaseRequest;
import io.rong.imlib.filetransfer.sse.SSEManager;
import java.io.BufferedReader;
import java.io.DataOutputStream;
import java.io.File;
import java.io.FileInputStream;
import java.io.FileWriter;
import java.io.FilenameFilter;
import java.io.IOException;
import java.io.InputStream;
import java.io.InputStreamReader;
import java.net.HttpURLConnection;
import org.json.JSONArray;
import org.json.JSONException;
import org.json.JSONObject;

@Deprecated
/* loaded from: classes2.dex */
public class LogReporter {
    private static final String BOUNDARY = "03297e90-eed0-4cec-b18b-92d2574b9331";
    private static final String TAG = "LogReporter";
    LogThreadPool logThreadPool;

    public LogReporter(LogThreadPool threadPool) {
        this.logThreadPool = threadPool;
        checkAndReportCrashLog();
        clearExpiredLogFile();
    }

    public void reportFileLog(final DLog.ILogUploadCallback callback) throws JSONException {
        int i;
        int i2 = 0;
        final boolean[] zArr = {false};
        try {
            JSONArray uploadCacheList = LogEntity.getInstance().getUploadCacheList();
            int i3 = 0;
            while (i3 < uploadCacheList.length()) {
                JSONObject jSONObject = uploadCacheList.getJSONObject(i3);
                final String string = jSONObject.getString("filename");
                final String string2 = jSONObject.getString("sdkVer");
                final String string3 = jSONObject.getString("appKey");
                final String string4 = jSONObject.getString("userId");
                final String string5 = jSONObject.getString("token");
                final int i4 = i3;
                int i5 = i3;
                this.logThreadPool.getExecutorService().submit(new Runnable() { // from class: io.rong.common.dlog.LogReporter.1
                    @Override // java.lang.Runnable
                    public void run() throws JSONException {
                        File file = new File(LogEntity.getInstance().getLogDir(), string);
                        if (file.exists() && file.length() != 0) {
                            String str = string;
                            String strSubstring = str.substring(0, str.indexOf("_"));
                            String str2 = string;
                            String strSubstring2 = str2.substring(str2.indexOf("_") + 1, string.indexOf("."));
                            if (System.currentTimeMillis() - Long.parseLong(strSubstring2) <= LogEntity.getInstance().getOutDateTime()) {
                                if (LogReporter.this.uploadFile(file.getAbsolutePath(), strSubstring, strSubstring2, string2, string3, string4, string5, false)) {
                                    LogEntity.getInstance().deleteUploadCacheList(i4);
                                    return;
                                }
                                DLog.ILogUploadCallback iLogUploadCallback = callback;
                                if (iLogUploadCallback == null || zArr[0]) {
                                    return;
                                }
                                iLogUploadCallback.onLogUploaded(-1);
                                zArr[0] = true;
                                RLog.i("FwLog", "log upload failed.");
                                return;
                            }
                            DLog.write(2, 512, DLog.LogTag.G_DROP_LOG_E.getTag(), "start|end|size", strSubstring, strSubstring2, Long.valueOf(file.length()));
                            if (file.delete()) {
                                return;
                            }
                            RLog.e(LogReporter.TAG, "file delete failed");
                            return;
                        }
                        if (!file.exists() || file.delete()) {
                            return;
                        }
                        RLog.e(LogReporter.TAG, "delete failed!!!");
                    }
                });
                i3 = i5 + 1;
                i2 = 0;
            }
            i = i2;
        } catch (JSONException e) {
            RLog.e("FwLog", "ignored = " + e);
            i = 0;
            if (callback != null && !zArr[0]) {
                callback.onLogUploaded(-1);
                zArr[0] = true;
                RLog.i("FwLog", "log upload exception.");
            }
        }
        if (callback == null || zArr[i]) {
            return;
        }
        callback.onLogUploaded(i);
        RLog.i("FwLog", "log upload success.");
    }

    private void checkAndReportCrashLog() {
        if (LogEntity.getInstance().getLogMode() == 1) {
            return;
        }
        this.logThreadPool.getExecutorService().submit(new Runnable() { // from class: io.rong.common.dlog.LogReporter.2
            @Override // java.lang.Runnable
            public void run() throws Throwable {
                File[] fileArrListFiles = new File(LogEntity.getInstance().getLogDir()).listFiles(new FilenameFilter() { // from class: io.rong.common.dlog.LogReporter.2.1
                    @Override // java.io.FilenameFilter
                    public boolean accept(File file, String name) {
                        return name.endsWith(LogEntity.CrashLogFileName);
                    }
                });
                if (fileArrListFiles != null) {
                    for (File file : fileArrListFiles) {
                        if (file.length() != 0) {
                            long jLastModified = file.lastModified();
                            long jCurrentTimeMillis = System.currentTimeMillis();
                            String str = jLastModified + "_" + jCurrentTimeMillis + RLogConfig.ZIP_SUFFIX;
                            String str2 = LogEntity.getInstance().getLogDir() + File.separator + str;
                            if (LogZipper.gzipFile(file.getAbsolutePath(), str2)) {
                                if (LogReporter.this.uploadFile(str2, jLastModified + "", jCurrentTimeMillis + "", LogEntity.getInstance().getSdkVer(), LogEntity.getInstance().getAppKey(), LogEntity.getInstance().getUserId(), LogEntity.getInstance().getToken(), true)) {
                                    LogReporter.this.clearInfoForFile(LogEntity.getInstance().getLogDir() + File.separator + LogEntity.CrashLogFileName);
                                } else {
                                    LogReporter.this.deleteCrashZipFile(str);
                                }
                            } else {
                                LogReporter.this.deleteCrashZipFile(str);
                            }
                        }
                    }
                }
            }
        });
    }

    /* JADX INFO: Access modifiers changed from: private */
    public void deleteCrashZipFile(String zipFilename) {
        File file = new File(LogEntity.getInstance().getLogDir(), zipFilename);
        if (!file.exists() || file.delete()) {
            return;
        }
        RLog.e(TAG, "delete failed");
    }

    /* JADX INFO: Access modifiers changed from: private */
    public void clearInfoForFile(String fileName) throws Throwable {
        FileWriter fileWriter;
        File file = new File(fileName);
        FileWriter fileWriter2 = null;
        try {
            try {
                try {
                    if (!file.exists() && !file.createNewFile()) {
                        RLog.e(TAG, "createNewFile failed");
                    }
                    fileWriter = new FileWriter(file);
                } catch (Throwable th) {
                    th = th;
                }
            } catch (IOException e) {
                e = e;
            }
            try {
                fileWriter.write("");
                fileWriter.flush();
                fileWriter.close();
            } catch (IOException e2) {
                e = e2;
                fileWriter2 = fileWriter;
                e.printStackTrace();
                if (fileWriter2 != null) {
                    fileWriter2.close();
                }
            } catch (Throwable th2) {
                th = th2;
                fileWriter2 = fileWriter;
                if (fileWriter2 != null) {
                    try {
                        fileWriter2.close();
                    } catch (IOException unused) {
                        RLog.e("LogZipper", "clearInfoForFile fileWriter close error");
                    }
                }
                throw th;
            }
        } catch (IOException unused2) {
            RLog.e("LogZipper", "clearInfoForFile fileWriter close error");
        }
    }

    /* JADX INFO: Access modifiers changed from: private */
    /* JADX WARN: Removed duplicated region for block: B:102:0x0206  */
    /* JADX WARN: Removed duplicated region for block: B:115:0x01f7 A[EXC_TOP_SPLITTER, SYNTHETIC] */
    /* JADX WARN: Removed duplicated region for block: B:133:0x01e2 A[EXC_TOP_SPLITTER, SYNTHETIC] */
    /* JADX WARN: Removed duplicated region for block: B:135:0x0201 A[EXC_TOP_SPLITTER, SYNTHETIC] */
    /* JADX WARN: Removed duplicated region for block: B:141:0x01fc A[EXC_TOP_SPLITTER, SYNTHETIC] */
    /* JADX WARN: Removed duplicated region for block: B:143:0x01dd A[EXC_TOP_SPLITTER, SYNTHETIC] */
    /* JADX WARN: Removed duplicated region for block: B:147:0x01d8 A[EXC_TOP_SPLITTER, SYNTHETIC] */
    /* JADX WARN: Removed duplicated region for block: B:158:? A[ADDED_TO_REGION, REMOVE, SYNTHETIC] */
    /* JADX WARN: Removed duplicated region for block: B:79:0x01d3  */
    /* JADX WARN: Removed duplicated region for block: B:94:0x01f2  */
    /*
        Code decompiled incorrectly, please refer to instructions dump.
    */
    public boolean uploadFile(final String filePath, String startTime, String endTime, String sdkVer, String appKey, String userId, String token, boolean crashLog) throws Throwable {
        FileInputStream fileInputStream;
        InputStream inputStream;
        boolean z;
        HttpURLConnection httpURLConnection;
        DataOutputStream dataOutputStream;
        boolean z2;
        HttpURLConnection httpURLConnectionCreateURLConnection;
        FileInputStream fileInputStream2;
        byte[] bArr;
        BufferedReader bufferedReader;
        StringBuilder sb;
        boolean z3;
        RLog.i("FwLog", "uploadFile begin.");
        File file = new File(filePath);
        try {
            httpURLConnectionCreateURLConnection = NetUtils.createURLConnection(LogEntity.getInstance().getUploadUrl());
            try {
                try {
                    httpURLConnectionCreateURLConnection.setConnectTimeout(15000);
                    httpURLConnectionCreateURLConnection.setReadTimeout(5000);
                    httpURLConnectionCreateURLConnection.setDoInput(true);
                    httpURLConnectionCreateURLConnection.setDoOutput(true);
                    httpURLConnectionCreateURLConnection.setUseCaches(false);
                    httpURLConnectionCreateURLConnection.setRequestMethod(BaseRequest.METHOD_POST);
                    if (crashLog) {
                        try {
                            httpURLConnectionCreateURLConnection.setRequestProperty("RC-Type", "crash");
                        } catch (Throwable th) {
                            th = th;
                            z = false;
                            httpURLConnection = httpURLConnectionCreateURLConnection;
                            fileInputStream = null;
                            inputStream = null;
                            dataOutputStream = null;
                            if (httpURLConnection != null) {
                            }
                            if (dataOutputStream != null) {
                            }
                            if (inputStream != null) {
                            }
                            if (fileInputStream != null) {
                            }
                            if (!z) {
                            }
                        }
                    }
                    httpURLConnectionCreateURLConnection.setRequestProperty("RC-App-Key", appKey);
                    httpURLConnectionCreateURLConnection.setRequestProperty("RC-User-ID", userId);
                    httpURLConnectionCreateURLConnection.setRequestProperty("RC-SDK-Version", sdkVer);
                    httpURLConnectionCreateURLConnection.setRequestProperty("RC-Platform", SSEManager.PLATFORM_VALUE);
                    httpURLConnectionCreateURLConnection.setRequestProperty("RC-Start-Time", startTime);
                    httpURLConnectionCreateURLConnection.setRequestProperty("RC-End-Time", endTime);
                    httpURLConnectionCreateURLConnection.setRequestProperty("Content-Type", "multipart/form-data; boundary=03297e90-eed0-4cec-b18b-92d2574b9331");
                    dataOutputStream = new DataOutputStream(httpURLConnectionCreateURLConnection.getOutputStream());
                    try {
                        dataOutputStream.writeBytes("--03297e90-eed0-4cec-b18b-92d2574b9331\r\n");
                        dataOutputStream.writeBytes("Content-Disposition: form-data; name=\"fileLog\"; filename=\"fileLog.gz\"\r\n");
                        dataOutputStream.writeBytes("Content-Type: application/octet-stream\r\n\r\n");
                        fileInputStream2 = new FileInputStream(file);
                        try {
                            try {
                                bArr = new byte[1024];
                            } catch (Exception e) {
                                e = e;
                                fileInputStream = fileInputStream2;
                                httpURLConnection = httpURLConnectionCreateURLConnection;
                                inputStream = null;
                                try {
                                    String tag = DLog.LogTag.G_UPLOAD_LOG_F.getTag();
                                    Object[] objArr = new Object[4];
                                    z2 = false;
                                    try {
                                        objArr[0] = startTime;
                                        objArr[1] = endTime;
                                        objArr[2] = Long.valueOf(file.length());
                                        objArr[3] = DLog.stackToString(e);
                                        DLog.write(1, 512, tag, "start|end|size|stacks", objArr);
                                        e.printStackTrace();
                                        if (httpURLConnection != null) {
                                        }
                                        if (dataOutputStream != null) {
                                        }
                                        if (inputStream != null) {
                                        }
                                        if (fileInputStream != null) {
                                        }
                                        RLog.i("FwLog", "uploadFile end.");
                                        return z2;
                                    } catch (Throwable th2) {
                                        th = th2;
                                        z = z2;
                                        if (httpURLConnection != null) {
                                        }
                                        if (dataOutputStream != null) {
                                        }
                                        if (inputStream != null) {
                                        }
                                        if (fileInputStream != null) {
                                        }
                                        if (!z) {
                                        }
                                    }
                                } catch (Throwable th3) {
                                    th = th3;
                                    z2 = false;
                                }
                            }
                        } catch (Throwable th4) {
                            th = th4;
                            fileInputStream = fileInputStream2;
                            httpURLConnection = httpURLConnectionCreateURLConnection;
                            inputStream = null;
                            z = false;
                            if (httpURLConnection != null) {
                            }
                            if (dataOutputStream != null) {
                            }
                            if (inputStream != null) {
                            }
                            if (fileInputStream != null) {
                            }
                            if (!z) {
                            }
                        }
                    } catch (Exception e2) {
                        e = e2;
                        httpURLConnection = httpURLConnectionCreateURLConnection;
                        fileInputStream = null;
                    } catch (Throwable th5) {
                        th = th5;
                        httpURLConnection = httpURLConnectionCreateURLConnection;
                        fileInputStream = null;
                    }
                } catch (Exception e3) {
                    e = e3;
                    httpURLConnection = httpURLConnectionCreateURLConnection;
                    fileInputStream = null;
                    inputStream = null;
                    dataOutputStream = null;
                    String tag2 = DLog.LogTag.G_UPLOAD_LOG_F.getTag();
                    Object[] objArr2 = new Object[4];
                    z2 = false;
                    objArr2[0] = startTime;
                    objArr2[1] = endTime;
                    objArr2[2] = Long.valueOf(file.length());
                    objArr2[3] = DLog.stackToString(e);
                    DLog.write(1, 512, tag2, "start|end|size|stacks", objArr2);
                    e.printStackTrace();
                    if (httpURLConnection != null) {
                    }
                    if (dataOutputStream != null) {
                    }
                    if (inputStream != null) {
                    }
                    if (fileInputStream != null) {
                    }
                    RLog.i("FwLog", "uploadFile end.");
                    return z2;
                }
            } catch (Throwable th6) {
                th = th6;
                httpURLConnection = httpURLConnectionCreateURLConnection;
                fileInputStream = null;
                inputStream = null;
                z = false;
            }
        } catch (Exception e4) {
            e = e4;
            fileInputStream = null;
            inputStream = null;
            httpURLConnection = null;
        } catch (Throwable th7) {
            th = th7;
            fileInputStream = null;
            inputStream = null;
            z = false;
            httpURLConnection = null;
        }
        while (true) {
            int i = fileInputStream2.read(bArr);
            if (i == -1) {
                break;
            }
            try {
                dataOutputStream.write(bArr, 0, i);
            } catch (Throwable th8) {
                th = th8;
                fileInputStream = fileInputStream2;
                z = false;
                httpURLConnection = httpURLConnectionCreateURLConnection;
                inputStream = null;
            }
            if (httpURLConnection != null) {
                httpURLConnection.disconnect();
            }
            if (dataOutputStream != null) {
                try {
                    dataOutputStream.close();
                } catch (IOException unused) {
                }
            }
            if (inputStream != null) {
                try {
                    inputStream.close();
                } catch (IOException unused2) {
                }
            }
            if (fileInputStream != null) {
                try {
                    fileInputStream.close();
                } catch (IOException unused3) {
                }
            }
            if (!z && !file.delete()) {
                RLog.e(TAG, "delete failed");
                throw th;
            }
            throw th;
        }
        dataOutputStream.writeBytes("\r\n--03297e90-eed0-4cec-b18b-92d2574b9331--\r\n");
        dataOutputStream.flush();
        inputStream = httpURLConnectionCreateURLConnection.getInputStream();
        try {
            try {
                bufferedReader = new BufferedReader(new InputStreamReader(inputStream));
                sb = new StringBuilder();
            } catch (Exception e5) {
                e = e5;
                fileInputStream = fileInputStream2;
                httpURLConnection = httpURLConnectionCreateURLConnection;
                String tag22 = DLog.LogTag.G_UPLOAD_LOG_F.getTag();
                Object[] objArr22 = new Object[4];
                z2 = false;
                objArr22[0] = startTime;
                objArr22[1] = endTime;
                objArr22[2] = Long.valueOf(file.length());
                objArr22[3] = DLog.stackToString(e);
                DLog.write(1, 512, tag22, "start|end|size|stacks", objArr22);
                e.printStackTrace();
                if (httpURLConnection != null) {
                    httpURLConnection.disconnect();
                }
                if (dataOutputStream != null) {
                    try {
                        dataOutputStream.close();
                    } catch (IOException unused4) {
                    }
                }
                if (inputStream != null) {
                    try {
                        inputStream.close();
                    } catch (IOException unused5) {
                    }
                }
                if (fileInputStream != null) {
                    try {
                        fileInputStream.close();
                    } catch (IOException unused6) {
                    }
                }
                RLog.i("FwLog", "uploadFile end.");
                return z2;
            }
        } catch (Throwable th9) {
            th = th9;
            fileInputStream = fileInputStream2;
            httpURLConnection = httpURLConnectionCreateURLConnection;
            z = false;
            if (httpURLConnection != null) {
            }
            if (dataOutputStream != null) {
            }
            if (inputStream != null) {
            }
            if (fileInputStream != null) {
            }
            if (!z) {
            }
        }
        while (true) {
            String line = bufferedReader.readLine();
            if (line == null) {
                break;
            }
            try {
                sb.append(line);
            } catch (Throwable th10) {
                th = th10;
                fileInputStream = fileInputStream2;
                z = false;
                httpURLConnection = httpURLConnectionCreateURLConnection;
            }
            th = th10;
            fileInputStream = fileInputStream2;
            z = false;
            httpURLConnection = httpURLConnectionCreateURLConnection;
            if (httpURLConnection != null) {
            }
            if (dataOutputStream != null) {
            }
            if (inputStream != null) {
            }
            if (fileInputStream != null) {
            }
            if (!z) {
                throw th;
            }
            throw th;
        }
        String string = sb.toString();
        if (string.contains("\"code\":0")) {
            RLog.d("FwLog", "response = " + string);
            try {
                DLog.write(4, 512, DLog.LogTag.G_UPLOAD_LOG_S.getTag(), "start|end|size", startTime, endTime, Long.valueOf(file.length()));
                z3 = true;
            } catch (Throwable th11) {
                th = th11;
                fileInputStream = fileInputStream2;
                httpURLConnection = httpURLConnectionCreateURLConnection;
                z = true;
            }
        } else {
            DLog.write(2, 512, DLog.LogTag.G_UPLOAD_LOG_E.getTag(), "code|body|start|end|size", Integer.valueOf(httpURLConnectionCreateURLConnection.getResponseCode()), string, startTime, endTime, Long.valueOf(file.length()));
            z3 = false;
        }
        if (httpURLConnectionCreateURLConnection != null) {
            httpURLConnectionCreateURLConnection.disconnect();
        }
        try {
            dataOutputStream.close();
        } catch (IOException unused7) {
        }
        if (inputStream != null) {
            try {
                inputStream.close();
            } catch (IOException unused8) {
            }
        }
        try {
            fileInputStream2.close();
        } catch (IOException unused9) {
        }
        if (z3 && !file.delete()) {
            RLog.e(TAG, "delete failed");
        }
        z2 = z3;
        RLog.i("FwLog", "uploadFile end.");
        return z2;
    }

    private void clearExpiredLogFile() {
        try {
            File[] fileArrListFiles = new File(LogEntity.getInstance().getLogDir()).listFiles(new FilenameFilter() { // from class: io.rong.common.dlog.LogReporter.3
                @Override // java.io.FilenameFilter
                public boolean accept(File file, String name) {
                    return name.endsWith(RLogConfig.ZIP_SUFFIX);
                }
            });
            if (fileArrListFiles != null) {
                for (File file : fileArrListFiles) {
                    String name = file.getName();
                    if (!name.contains("_")) {
                        if (!file.delete()) {
                            RLog.e(TAG, "delete failed");
                        }
                    } else {
                        String strSubstring = name.substring(0, name.indexOf("_"));
                        String strSubstring2 = name.substring(name.indexOf("_") + 1, name.indexOf("."));
                        if (System.currentTimeMillis() - Long.parseLong(strSubstring2) > LogEntity.getInstance().getOutDateTime()) {
                            if (!file.delete()) {
                                RLog.e(TAG, "delete failed!!");
                            }
                            DLog.write(2, 512, DLog.LogTag.G_DROP_LOG_E.getTag(), "start|end|size", strSubstring, strSubstring2, Long.valueOf(file.length()));
                        }
                    }
                }
            }
        } catch (Exception e) {
            e.printStackTrace();
        }
    }
}
