package io.rong.rtlog.upload;

import android.text.TextUtils;
import android.util.Log;
import faceverify.a0;
import io.rong.common.rlog.RLog;
import io.rong.imlib.common.NetUtils;
import io.rong.imlib.filetransfer.download.BaseRequest;
import java.io.BufferedReader;
import java.io.Closeable;
import java.io.DataOutputStream;
import java.io.File;
import java.io.FileInputStream;
import java.io.IOException;
import java.io.InputStream;
import java.io.InputStreamReader;
import java.io.UnsupportedEncodingException;
import java.net.HttpURLConnection;
import java.net.URLEncoder;
import java.util.ArrayList;
import java.util.zip.GZIPOutputStream;

/* loaded from: classes3.dex */
public abstract class UploadLogTask {
    private static final String BOUNDARY = "03297e90-eed0-4cec-b18b-92d2574b9331";
    private static final String TAG = "UploadLogTask";
    protected static final String URL_ENCODE_CHARSET = "utf-8";
    protected boolean isCloudControl;

    public abstract boolean execute();

    protected abstract String getUploadUrl();

    protected abstract void onUploadResponse(String response);

    protected boolean upload(ArrayList<String> uploadFilePaths) {
        boolean z;
        if (uploadFilePaths == null || uploadFilePaths.isEmpty()) {
            return false;
        }
        int i = 0;
        while (true) {
            if (i >= uploadFilePaths.size()) {
                z = true;
                break;
            }
            if (!upload(uploadFilePaths.get(i))) {
                z = false;
                break;
            }
            i++;
        }
        for (int i2 = 0; i2 < uploadFilePaths.size(); i2++) {
            File file = new File(uploadFilePaths.get(i2));
            if (file.exists() && !file.delete()) {
                RLog.d(TAG, "upload cache file delete return false.file name:" + file.getName());
            }
        }
        return z;
    }

    /* JADX WARN: Multi-variable type inference failed */
    /* JADX WARN: Removed duplicated region for block: B:104:0x01ea  */
    /* JADX WARN: Removed duplicated region for block: B:107:0x0201  */
    /* JADX WARN: Removed duplicated region for block: B:111:0x0211  */
    /* JADX WARN: Removed duplicated region for block: B:112:0x021c  */
    /* JADX WARN: Removed duplicated region for block: B:117:0x023c  */
    /* JADX WARN: Removed duplicated region for block: B:121:0x0254  */
    /* JADX WARN: Removed duplicated region for block: B:124:0x026b  */
    /* JADX WARN: Removed duplicated region for block: B:128:0x027b  */
    /* JADX WARN: Removed duplicated region for block: B:129:0x0288  */
    /* JADX WARN: Removed duplicated region for block: B:134:0x02aa  */
    /* JADX WARN: Type inference failed for: r11v0 */
    /* JADX WARN: Type inference failed for: r11v10 */
    /* JADX WARN: Type inference failed for: r11v11 */
    /* JADX WARN: Type inference failed for: r11v12, types: [java.io.Closeable, java.io.FileInputStream] */
    /* JADX WARN: Type inference failed for: r11v13 */
    /* JADX WARN: Type inference failed for: r11v14 */
    /* JADX WARN: Type inference failed for: r11v15 */
    /* JADX WARN: Type inference failed for: r11v16 */
    /* JADX WARN: Type inference failed for: r11v17 */
    /* JADX WARN: Type inference failed for: r11v18 */
    /* JADX WARN: Type inference failed for: r11v19 */
    /* JADX WARN: Type inference failed for: r11v2, types: [java.io.Closeable] */
    /* JADX WARN: Type inference failed for: r11v20 */
    /* JADX WARN: Type inference failed for: r11v3, types: [java.io.Closeable] */
    /* JADX WARN: Type inference failed for: r11v8 */
    /* JADX WARN: Type inference failed for: r11v9 */
    /* JADX WARN: Type inference failed for: r12v0 */
    /* JADX WARN: Type inference failed for: r12v1 */
    /* JADX WARN: Type inference failed for: r12v10 */
    /* JADX WARN: Type inference failed for: r12v11 */
    /* JADX WARN: Type inference failed for: r12v12 */
    /* JADX WARN: Type inference failed for: r12v13 */
    /* JADX WARN: Type inference failed for: r12v14, types: [java.io.Closeable, java.util.zip.GZIPOutputStream] */
    /* JADX WARN: Type inference failed for: r12v2, types: [java.io.Closeable] */
    /* JADX WARN: Type inference failed for: r12v3, types: [java.io.Closeable] */
    /* JADX WARN: Type inference failed for: r12v4 */
    /* JADX WARN: Type inference failed for: r12v5 */
    /* JADX WARN: Type inference failed for: r12v6 */
    /* JADX WARN: Type inference failed for: r12v7 */
    /* JADX WARN: Type inference failed for: r12v8 */
    /* JADX WARN: Type inference failed for: r12v9 */
    /* JADX WARN: Type inference failed for: r14v0 */
    /* JADX WARN: Type inference failed for: r14v1 */
    /* JADX WARN: Type inference failed for: r14v10, types: [java.io.BufferedReader, java.io.Closeable] */
    /* JADX WARN: Type inference failed for: r14v2, types: [java.io.Closeable] */
    /* JADX WARN: Type inference failed for: r14v3, types: [java.io.Closeable] */
    /* JADX WARN: Type inference failed for: r14v4 */
    /* JADX WARN: Type inference failed for: r14v5 */
    /* JADX WARN: Type inference failed for: r14v6 */
    /* JADX WARN: Type inference failed for: r14v7 */
    /* JADX WARN: Type inference failed for: r14v8 */
    /* JADX WARN: Type inference failed for: r14v9 */
    /* JADX WARN: Type inference failed for: r16v0, types: [io.rong.rtlog.upload.UploadLogTask] */
    /* JADX WARN: Type inference failed for: r9v0 */
    /* JADX WARN: Type inference failed for: r9v14 */
    /* JADX WARN: Type inference failed for: r9v15 */
    /* JADX WARN: Type inference failed for: r9v16 */
    /* JADX WARN: Type inference failed for: r9v17 */
    /* JADX WARN: Type inference failed for: r9v2 */
    /* JADX WARN: Type inference failed for: r9v20, types: [java.io.Closeable, java.io.DataOutputStream, java.io.OutputStream] */
    /* JADX WARN: Type inference failed for: r9v21 */
    /* JADX WARN: Type inference failed for: r9v22 */
    /* JADX WARN: Type inference failed for: r9v23 */
    /* JADX WARN: Type inference failed for: r9v24 */
    /* JADX WARN: Type inference failed for: r9v25 */
    /* JADX WARN: Type inference failed for: r9v26 */
    /* JADX WARN: Type inference failed for: r9v27 */
    /* JADX WARN: Type inference failed for: r9v28 */
    /* JADX WARN: Type inference failed for: r9v4, types: [java.io.Closeable] */
    /* JADX WARN: Type inference failed for: r9v5, types: [java.io.Closeable] */
    /* JADX WARN: Type inference failed for: r9v6 */
    /*
        Code decompiled incorrectly, please refer to instructions dump.
    */
    protected boolean upload(String str) throws Throwable {
        File file;
        ?? dataOutputStream;
        InputStream inputStream;
        InputStream inputStream2;
        ?? fileInputStream;
        ?? gZIPOutputStream;
        InputStreamReader inputStreamReader;
        ?? bufferedReader;
        Object obj;
        Object obj2;
        InputStream inputStream3;
        Object obj3;
        InputStream inputStream4;
        Object obj4;
        byte[] bArr;
        HttpURLConnection httpURLConnection = null;
        boolean z = false;
        try {
            file = new File(str);
            try {
            } catch (Exception e) {
                e = e;
                inputStream = null;
                inputStream2 = inputStream;
                InputStream inputStream5 = inputStream2;
                gZIPOutputStream = inputStream5;
                InputStreamReader inputStreamReader2 = gZIPOutputStream;
                bufferedReader = inputStreamReader2;
                dataOutputStream = inputStream;
                fileInputStream = inputStream5;
                inputStreamReader = inputStreamReader2;
                try {
                    String str2 = TAG;
                    RLog.e(str2, a0.KEY_UPLOAD_CONFIG, e);
                    if (httpURLConnection != null) {
                        httpURLConnection.disconnect();
                    }
                    closeStream(dataOutputStream);
                    closeStream(inputStream2);
                    closeStream(fileInputStream);
                    closeStream(gZIPOutputStream);
                    closeStream(inputStreamReader);
                    closeStream(bufferedReader);
                    if (file != null && file.exists()) {
                        if (!InitLogManager.getInstance().isInitLogFile(str)) {
                            Log.d(str2, "delete init crash log");
                            InitLogManager.getInstance().deleteInitLog();
                        } else if (!file.delete()) {
                            RLog.d(str2, "upload cache file delete return false.file name:" + file.getName());
                        }
                        if (!file.delete()) {
                            RLog.d(str2, "upload cache file delete return false.file name:" + file.getName());
                        }
                    }
                    return z;
                } catch (Throwable th) {
                    th = th;
                    if (httpURLConnection != null) {
                        httpURLConnection.disconnect();
                    }
                    closeStream(dataOutputStream);
                    closeStream(inputStream2);
                    closeStream(fileInputStream);
                    closeStream(gZIPOutputStream);
                    closeStream(inputStreamReader);
                    closeStream(bufferedReader);
                    if (file != null && file.exists()) {
                        if (!InitLogManager.getInstance().isInitLogFile(str)) {
                            Log.d(TAG, "delete init crash log");
                            InitLogManager.getInstance().deleteInitLog();
                        } else if (!file.delete()) {
                            RLog.d(TAG, "upload cache file delete return false.file name:" + file.getName());
                        }
                        if (!file.delete()) {
                            RLog.d(TAG, "upload cache file delete return false.file name:" + file.getName());
                        }
                    }
                    throw th;
                }
            } catch (Throwable th2) {
                th = th2;
                dataOutputStream = 0;
                inputStream2 = dataOutputStream;
                fileInputStream = inputStream2;
                gZIPOutputStream = fileInputStream;
                inputStreamReader = gZIPOutputStream;
                bufferedReader = inputStreamReader;
                if (httpURLConnection != null) {
                }
                closeStream(dataOutputStream);
                closeStream(inputStream2);
                closeStream(fileInputStream);
                closeStream(gZIPOutputStream);
                closeStream(inputStreamReader);
                closeStream(bufferedReader);
                if (file != null) {
                    if (!InitLogManager.getInstance().isInitLogFile(str)) {
                    }
                    if (!file.delete()) {
                    }
                }
                throw th;
            }
        } catch (Exception e2) {
            e = e2;
            file = null;
            inputStream = null;
        } catch (Throwable th3) {
            th = th3;
            file = null;
            dataOutputStream = 0;
        }
        if (file.exists() && file.length() != 0) {
            HttpURLConnection httpURLConnectionCreateURLConnection = NetUtils.createURLConnection(getUploadUrl());
            try {
                httpURLConnectionCreateURLConnection.setConnectTimeout(15000);
                httpURLConnectionCreateURLConnection.setReadTimeout(5000);
                httpURLConnectionCreateURLConnection.setDoInput(true);
                httpURLConnectionCreateURLConnection.setDoOutput(true);
                httpURLConnectionCreateURLConnection.setUseCaches(false);
                httpURLConnectionCreateURLConnection.setRequestMethod(BaseRequest.METHOD_POST);
                httpURLConnectionCreateURLConnection.setRequestProperty("Content-Type", "multipart/form-data; boundary=03297e90-eed0-4cec-b18b-92d2574b9331");
                dataOutputStream = new DataOutputStream(httpURLConnectionCreateURLConnection.getOutputStream());
                try {
                    dataOutputStream.writeBytes("--03297e90-eed0-4cec-b18b-92d2574b9331\r\n");
                    dataOutputStream.writeBytes("Content-Disposition: form-data; name=\"fileLog\"; filename=\"fileLog.gz\"\r\n");
                    dataOutputStream.writeBytes("Content-Type: application/octet-stream\r\n\r\n");
                    bArr = new byte[1024];
                    fileInputStream = new FileInputStream(file);
                } catch (Exception e3) {
                    e = e3;
                    inputStream2 = null;
                    obj2 = dataOutputStream;
                    InputStream inputStream6 = inputStream2;
                    gZIPOutputStream = inputStream6;
                    obj4 = obj2;
                    inputStream4 = inputStream6;
                    inputStreamReader = gZIPOutputStream;
                    dataOutputStream = obj4;
                    fileInputStream = inputStream4;
                    bufferedReader = inputStreamReader;
                    httpURLConnection = httpURLConnectionCreateURLConnection;
                    dataOutputStream = dataOutputStream;
                    fileInputStream = fileInputStream;
                    inputStreamReader = inputStreamReader;
                    String str22 = TAG;
                    RLog.e(str22, a0.KEY_UPLOAD_CONFIG, e);
                    if (httpURLConnection != null) {
                    }
                    closeStream(dataOutputStream);
                    closeStream(inputStream2);
                    closeStream(fileInputStream);
                    closeStream(gZIPOutputStream);
                    closeStream(inputStreamReader);
                    closeStream(bufferedReader);
                    if (file != null) {
                    }
                    return z;
                } catch (Throwable th4) {
                    th = th4;
                    inputStream2 = null;
                    obj = dataOutputStream;
                    InputStream inputStream7 = inputStream2;
                    gZIPOutputStream = inputStream7;
                    obj3 = obj;
                    inputStream3 = inputStream7;
                    inputStreamReader = gZIPOutputStream;
                    dataOutputStream = obj3;
                    fileInputStream = inputStream3;
                    bufferedReader = inputStreamReader;
                    httpURLConnection = httpURLConnectionCreateURLConnection;
                    if (httpURLConnection != null) {
                    }
                    closeStream(dataOutputStream);
                    closeStream(inputStream2);
                    closeStream(fileInputStream);
                    closeStream(gZIPOutputStream);
                    closeStream(inputStreamReader);
                    closeStream(bufferedReader);
                    if (file != null) {
                    }
                    throw th;
                }
            } catch (Exception e4) {
                e = e4;
                obj2 = null;
                inputStream2 = null;
            } catch (Throwable th5) {
                th = th5;
                obj = null;
                inputStream2 = null;
            }
            try {
                gZIPOutputStream = new GZIPOutputStream(dataOutputStream);
                while (true) {
                    try {
                        int i = fileInputStream.read(bArr);
                        if (i <= 0) {
                            break;
                        }
                        gZIPOutputStream.write(bArr, 0, i);
                    } catch (Exception e5) {
                        e = e5;
                        inputStream2 = null;
                        inputStreamReader = null;
                        dataOutputStream = dataOutputStream;
                        fileInputStream = fileInputStream;
                    } catch (Throwable th6) {
                        th = th6;
                        inputStream2 = null;
                        inputStreamReader = null;
                        dataOutputStream = dataOutputStream;
                        fileInputStream = fileInputStream;
                    }
                }
                gZIPOutputStream.finish();
                dataOutputStream.writeBytes("\r\n--03297e90-eed0-4cec-b18b-92d2574b9331--\r\n");
                dataOutputStream.flush();
                inputStream2 = httpURLConnectionCreateURLConnection.getInputStream();
                try {
                    inputStreamReader = new InputStreamReader(inputStream2);
                    try {
                        bufferedReader = new BufferedReader(inputStreamReader);
                    } catch (Exception e6) {
                        e = e6;
                        bufferedReader = null;
                    } catch (Throwable th7) {
                        th = th7;
                        bufferedReader = null;
                    }
                    try {
                        StringBuilder sb = new StringBuilder();
                        while (true) {
                            String line = bufferedReader.readLine();
                            if (line == null) {
                                break;
                            }
                            sb.append(line);
                        }
                        String string = sb.toString();
                        if (httpURLConnectionCreateURLConnection.getResponseCode() == 200) {
                            if (!TextUtils.isEmpty(string)) {
                                onUploadResponse(string);
                            }
                            z = true;
                        }
                        if (httpURLConnectionCreateURLConnection != null) {
                            httpURLConnectionCreateURLConnection.disconnect();
                        }
                        closeStream(dataOutputStream);
                        closeStream(inputStream2);
                        closeStream(fileInputStream);
                        closeStream(gZIPOutputStream);
                        closeStream(inputStreamReader);
                        closeStream(bufferedReader);
                        if (file.exists()) {
                            if (InitLogManager.getInstance().isInitLogFile(str)) {
                                Log.d(TAG, "delete init crash log");
                                InitLogManager.getInstance().deleteInitLog();
                            } else if (!file.delete()) {
                                RLog.d(TAG, "upload cache file delete return false.file name:" + file.getName());
                            }
                            if (!file.delete()) {
                                RLog.d(TAG, "upload cache file delete return false.file name:" + file.getName());
                            }
                        }
                    } catch (Exception e7) {
                        e = e7;
                        httpURLConnection = httpURLConnectionCreateURLConnection;
                        dataOutputStream = dataOutputStream;
                        fileInputStream = fileInputStream;
                        inputStreamReader = inputStreamReader;
                        String str222 = TAG;
                        RLog.e(str222, a0.KEY_UPLOAD_CONFIG, e);
                        if (httpURLConnection != null) {
                        }
                        closeStream(dataOutputStream);
                        closeStream(inputStream2);
                        closeStream(fileInputStream);
                        closeStream(gZIPOutputStream);
                        closeStream(inputStreamReader);
                        closeStream(bufferedReader);
                        if (file != null) {
                            if (!InitLogManager.getInstance().isInitLogFile(str)) {
                            }
                            if (!file.delete()) {
                            }
                        }
                        return z;
                    } catch (Throwable th8) {
                        th = th8;
                        httpURLConnection = httpURLConnectionCreateURLConnection;
                        if (httpURLConnection != null) {
                        }
                        closeStream(dataOutputStream);
                        closeStream(inputStream2);
                        closeStream(fileInputStream);
                        closeStream(gZIPOutputStream);
                        closeStream(inputStreamReader);
                        closeStream(bufferedReader);
                        if (file != null) {
                        }
                        throw th;
                    }
                } catch (Exception e8) {
                    e = e8;
                    inputStreamReader = null;
                    dataOutputStream = dataOutputStream;
                    fileInputStream = fileInputStream;
                    bufferedReader = inputStreamReader;
                    httpURLConnection = httpURLConnectionCreateURLConnection;
                    dataOutputStream = dataOutputStream;
                    fileInputStream = fileInputStream;
                    inputStreamReader = inputStreamReader;
                    String str2222 = TAG;
                    RLog.e(str2222, a0.KEY_UPLOAD_CONFIG, e);
                    if (httpURLConnection != null) {
                    }
                    closeStream(dataOutputStream);
                    closeStream(inputStream2);
                    closeStream(fileInputStream);
                    closeStream(gZIPOutputStream);
                    closeStream(inputStreamReader);
                    closeStream(bufferedReader);
                    if (file != null) {
                    }
                    return z;
                } catch (Throwable th9) {
                    th = th9;
                    inputStreamReader = null;
                    dataOutputStream = dataOutputStream;
                    fileInputStream = fileInputStream;
                    bufferedReader = inputStreamReader;
                    httpURLConnection = httpURLConnectionCreateURLConnection;
                    if (httpURLConnection != null) {
                    }
                    closeStream(dataOutputStream);
                    closeStream(inputStream2);
                    closeStream(fileInputStream);
                    closeStream(gZIPOutputStream);
                    closeStream(inputStreamReader);
                    closeStream(bufferedReader);
                    if (file != null) {
                    }
                    throw th;
                }
            } catch (Exception e9) {
                e = e9;
                inputStream2 = null;
                gZIPOutputStream = null;
                obj4 = dataOutputStream;
                inputStream4 = fileInputStream;
                inputStreamReader = gZIPOutputStream;
                dataOutputStream = obj4;
                fileInputStream = inputStream4;
                bufferedReader = inputStreamReader;
                httpURLConnection = httpURLConnectionCreateURLConnection;
                dataOutputStream = dataOutputStream;
                fileInputStream = fileInputStream;
                inputStreamReader = inputStreamReader;
                String str22222 = TAG;
                RLog.e(str22222, a0.KEY_UPLOAD_CONFIG, e);
                if (httpURLConnection != null) {
                }
                closeStream(dataOutputStream);
                closeStream(inputStream2);
                closeStream(fileInputStream);
                closeStream(gZIPOutputStream);
                closeStream(inputStreamReader);
                closeStream(bufferedReader);
                if (file != null) {
                }
                return z;
            } catch (Throwable th10) {
                th = th10;
                inputStream2 = null;
                gZIPOutputStream = null;
                obj3 = dataOutputStream;
                inputStream3 = fileInputStream;
                inputStreamReader = gZIPOutputStream;
                dataOutputStream = obj3;
                fileInputStream = inputStream3;
                bufferedReader = inputStreamReader;
                httpURLConnection = httpURLConnectionCreateURLConnection;
                if (httpURLConnection != null) {
                }
                closeStream(dataOutputStream);
                closeStream(inputStream2);
                closeStream(fileInputStream);
                closeStream(gZIPOutputStream);
                closeStream(inputStreamReader);
                closeStream(bufferedReader);
                if (file != null) {
                }
                throw th;
            }
            return z;
        }
        String str3 = TAG;
        Log.d(str3, "upload uploadFile is empty");
        closeStream(null);
        closeStream(null);
        closeStream(null);
        closeStream(null);
        closeStream(null);
        closeStream(null);
        if (file.exists()) {
            if (InitLogManager.getInstance().isInitLogFile(str)) {
                Log.d(str3, "delete init crash log");
                InitLogManager.getInstance().deleteInitLog();
            } else if (!file.delete()) {
                RLog.d(str3, "upload cache file delete return false.file name:" + file.getName());
            }
            if (!file.delete()) {
                RLog.d(str3, "upload cache file delete return false.file name:" + file.getName());
            }
        }
        return false;
    }

    protected String encodeParams(String params) {
        if (TextUtils.isEmpty(params)) {
            return params;
        }
        try {
            return URLEncoder.encode(params, "utf-8");
        } catch (UnsupportedEncodingException unused) {
            return params;
        }
    }

    private void closeStream(Closeable stream) throws IOException {
        if (stream != null) {
            try {
                stream.close();
            } catch (IOException e) {
                RLog.e(TAG, "closeStream exception ", e);
            }
        }
    }
}
