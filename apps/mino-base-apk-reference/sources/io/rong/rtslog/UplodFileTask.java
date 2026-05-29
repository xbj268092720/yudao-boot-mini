package io.rong.rtslog;

import android.text.TextUtils;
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
import java.util.zip.GZIPOutputStream;

/* loaded from: classes3.dex */
public class UplodFileTask {
    private static final String BOUNDARY = "03297e90-eed0-4cec-b18b-92d2574b9331";
    private static final String TAG = "UplodFileTask";
    private static final int TRACE_UPLOAD_EXCEPTION = -1;
    protected static final String URL_ENCODE_CHARSET = "utf-8";

    public interface UploadFileResponse {
        void onUploadResponse(String response);
    }

    /* JADX WARN: Multi-variable type inference failed */
    /* JADX WARN: Removed duplicated region for block: B:68:0x010d  */
    /* JADX WARN: Removed duplicated region for block: B:73:0x0127  */
    /* JADX WARN: Type inference failed for: r3v0 */
    /* JADX WARN: Type inference failed for: r3v1 */
    /* JADX WARN: Type inference failed for: r3v2, types: [java.io.Closeable] */
    /* JADX WARN: Type inference failed for: r3v25 */
    /* JADX WARN: Type inference failed for: r3v26 */
    /* JADX WARN: Type inference failed for: r3v27 */
    /* JADX WARN: Type inference failed for: r3v28 */
    /* JADX WARN: Type inference failed for: r3v29, types: [java.io.Closeable, java.io.InputStreamReader, java.io.Reader] */
    /* JADX WARN: Type inference failed for: r3v3, types: [java.io.Closeable] */
    /* JADX WARN: Type inference failed for: r3v30 */
    /* JADX WARN: Type inference failed for: r3v31 */
    /* JADX WARN: Type inference failed for: r3v34 */
    /* JADX WARN: Type inference failed for: r3v35 */
    /* JADX WARN: Type inference failed for: r3v8 */
    /* JADX WARN: Type inference failed for: r5v0 */
    /* JADX WARN: Type inference failed for: r5v1 */
    /* JADX WARN: Type inference failed for: r5v11 */
    /* JADX WARN: Type inference failed for: r5v12 */
    /* JADX WARN: Type inference failed for: r5v13 */
    /* JADX WARN: Type inference failed for: r5v14 */
    /* JADX WARN: Type inference failed for: r5v15 */
    /* JADX WARN: Type inference failed for: r5v16 */
    /* JADX WARN: Type inference failed for: r5v17, types: [java.io.BufferedReader, java.io.Closeable] */
    /* JADX WARN: Type inference failed for: r5v18 */
    /* JADX WARN: Type inference failed for: r5v19 */
    /* JADX WARN: Type inference failed for: r5v2, types: [java.io.Closeable] */
    /* JADX WARN: Type inference failed for: r5v3, types: [java.io.Closeable] */
    /* JADX WARN: Type inference failed for: r5v4 */
    /* JADX WARN: Type inference failed for: r5v6 */
    /* JADX WARN: Type inference failed for: r5v8 */
    /* JADX WARN: Type inference failed for: r8v0, types: [io.rong.rtslog.UplodFileTask] */
    /*
        Code decompiled incorrectly, please refer to instructions dump.
    */
    protected int upload(String str, String str2, UploadFileResponse uploadFileResponse) throws Throwable {
        InputStream inputStream;
        GZIPOutputStream gZIPOutputStream;
        DataOutputStream dataOutputStream;
        ?? inputStreamReader;
        FileInputStream fileInputStream;
        ?? bufferedReader;
        FileInputStream fileInputStream2;
        FileInputStream fileInputStream3;
        FileInputStream fileInputStream4;
        FileInputStream fileInputStream5;
        Object obj;
        FileInputStream fileInputStream6;
        HttpURLConnection httpURLConnection = null;
        try {
            File file = new File(str);
            HttpURLConnection httpURLConnectionCreateURLConnection = NetUtils.createURLConnection(str2);
            try {
                httpURLConnectionCreateURLConnection.setConnectTimeout(15000);
                httpURLConnectionCreateURLConnection.setReadTimeout(5000);
                httpURLConnectionCreateURLConnection.setDoInput(true);
                httpURLConnectionCreateURLConnection.setDoOutput(true);
                httpURLConnectionCreateURLConnection.setUseCaches(false);
                httpURLConnectionCreateURLConnection.setRequestMethod(BaseRequest.METHOD_POST);
                httpURLConnectionCreateURLConnection.setRequestProperty("Content-Type", "multipart/form-data; boundary=03297e90-eed0-4cec-b18b-92d2574b9331");
                dataOutputStream = new DataOutputStream(httpURLConnectionCreateURLConnection.getOutputStream());
            } catch (Exception e) {
                e = e;
                gZIPOutputStream = null;
                dataOutputStream = null;
                fileInputStream3 = null;
            } catch (Throwable th) {
                th = th;
                gZIPOutputStream = null;
                dataOutputStream = null;
                fileInputStream2 = null;
            }
            try {
                dataOutputStream.writeBytes("--03297e90-eed0-4cec-b18b-92d2574b9331\r\n");
                dataOutputStream.writeBytes("Content-Disposition: form-data; name=\"fileLog\"; filename=\"fileLog.gz\"\r\n");
                dataOutputStream.writeBytes("Content-Type: application/octet-stream\r\n\r\n");
                byte[] bArr = new byte[1024];
                fileInputStream = new FileInputStream(file);
                try {
                    gZIPOutputStream = new GZIPOutputStream(dataOutputStream);
                    while (true) {
                        try {
                            int i = fileInputStream.read(bArr);
                            if (i <= 0) {
                                break;
                            }
                            gZIPOutputStream.write(bArr, 0, i);
                        } catch (Exception e2) {
                            e = e2;
                            fileInputStream6 = null;
                            fileInputStream4 = fileInputStream6;
                            fileInputStream5 = fileInputStream6;
                            httpURLConnection = httpURLConnectionCreateURLConnection;
                            inputStream = fileInputStream4;
                            inputStreamReader = fileInputStream5;
                            bufferedReader = fileInputStream4;
                            try {
                                RLog.e(TAG, a0.KEY_UPLOAD_CONFIG, e);
                                if (httpURLConnection != null) {
                                    httpURLConnection.disconnect();
                                }
                                closeStream(dataOutputStream);
                                closeStream(inputStream);
                                closeStream(fileInputStream);
                                closeStream(gZIPOutputStream);
                                closeStream(inputStreamReader);
                                closeStream(bufferedReader);
                                return -1;
                            } catch (Throwable th2) {
                                th = th2;
                                if (httpURLConnection != null) {
                                    httpURLConnection.disconnect();
                                }
                                closeStream(dataOutputStream);
                                closeStream(inputStream);
                                closeStream(fileInputStream);
                                closeStream(gZIPOutputStream);
                                closeStream(inputStreamReader);
                                closeStream(bufferedReader);
                                throw th;
                            }
                        } catch (Throwable th3) {
                            th = th3;
                            obj = null;
                            bufferedReader = obj;
                            inputStreamReader = obj;
                            httpURLConnection = httpURLConnectionCreateURLConnection;
                            inputStream = bufferedReader;
                            if (httpURLConnection != null) {
                            }
                            closeStream(dataOutputStream);
                            closeStream(inputStream);
                            closeStream(fileInputStream);
                            closeStream(gZIPOutputStream);
                            closeStream(inputStreamReader);
                            closeStream(bufferedReader);
                            throw th;
                        }
                    }
                    gZIPOutputStream.finish();
                    dataOutputStream.writeBytes("\r\n--03297e90-eed0-4cec-b18b-92d2574b9331--\r\n");
                    dataOutputStream.flush();
                    InputStream inputStream2 = httpURLConnectionCreateURLConnection.getInputStream();
                    try {
                        inputStreamReader = new InputStreamReader(inputStream2);
                        try {
                            bufferedReader = new BufferedReader(inputStreamReader);
                        } catch (Exception e3) {
                            e = e3;
                            bufferedReader = 0;
                        } catch (Throwable th4) {
                            th = th4;
                            bufferedReader = 0;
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
                            int responseCode = httpURLConnectionCreateURLConnection.getResponseCode();
                            if (responseCode == 200 && !TextUtils.isEmpty(string)) {
                                uploadFileResponse.onUploadResponse(string);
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
                            return responseCode;
                        } catch (Exception e4) {
                            e = e4;
                            httpURLConnection = httpURLConnectionCreateURLConnection;
                            inputStream = inputStream2;
                            e = e;
                            inputStreamReader = inputStreamReader;
                            bufferedReader = bufferedReader;
                            RLog.e(TAG, a0.KEY_UPLOAD_CONFIG, e);
                            if (httpURLConnection != null) {
                            }
                            closeStream(dataOutputStream);
                            closeStream(inputStream);
                            closeStream(fileInputStream);
                            closeStream(gZIPOutputStream);
                            closeStream(inputStreamReader);
                            closeStream(bufferedReader);
                            return -1;
                        } catch (Throwable th5) {
                            th = th5;
                            httpURLConnection = httpURLConnectionCreateURLConnection;
                            inputStream = inputStream2;
                            th = th;
                            if (httpURLConnection != null) {
                            }
                            closeStream(dataOutputStream);
                            closeStream(inputStream);
                            closeStream(fileInputStream);
                            closeStream(gZIPOutputStream);
                            closeStream(inputStreamReader);
                            closeStream(bufferedReader);
                            throw th;
                        }
                    } catch (Exception e5) {
                        e = e5;
                        inputStreamReader = 0;
                        bufferedReader = 0;
                    } catch (Throwable th6) {
                        th = th6;
                        inputStreamReader = 0;
                        bufferedReader = 0;
                    }
                } catch (Exception e6) {
                    e = e6;
                    gZIPOutputStream = null;
                    fileInputStream6 = null;
                } catch (Throwable th7) {
                    th = th7;
                    gZIPOutputStream = null;
                    obj = null;
                }
            } catch (Exception e7) {
                e = e7;
                gZIPOutputStream = null;
                fileInputStream3 = null;
                fileInputStream = fileInputStream3;
                fileInputStream4 = fileInputStream;
                fileInputStream5 = fileInputStream3;
                httpURLConnection = httpURLConnectionCreateURLConnection;
                inputStream = fileInputStream4;
                inputStreamReader = fileInputStream5;
                bufferedReader = fileInputStream4;
                RLog.e(TAG, a0.KEY_UPLOAD_CONFIG, e);
                if (httpURLConnection != null) {
                }
                closeStream(dataOutputStream);
                closeStream(inputStream);
                closeStream(fileInputStream);
                closeStream(gZIPOutputStream);
                closeStream(inputStreamReader);
                closeStream(bufferedReader);
                return -1;
            } catch (Throwable th8) {
                th = th8;
                gZIPOutputStream = null;
                fileInputStream2 = null;
                fileInputStream = fileInputStream2;
                bufferedReader = fileInputStream;
                inputStreamReader = fileInputStream2;
                httpURLConnection = httpURLConnectionCreateURLConnection;
                inputStream = bufferedReader;
                if (httpURLConnection != null) {
                }
                closeStream(dataOutputStream);
                closeStream(inputStream);
                closeStream(fileInputStream);
                closeStream(gZIPOutputStream);
                closeStream(inputStreamReader);
                closeStream(bufferedReader);
                throw th;
            }
        } catch (Exception e8) {
            e = e8;
            inputStream = null;
            gZIPOutputStream = null;
            dataOutputStream = null;
            inputStreamReader = 0;
            fileInputStream = null;
            bufferedReader = 0;
        } catch (Throwable th9) {
            th = th9;
            inputStream = null;
            gZIPOutputStream = null;
            dataOutputStream = null;
            inputStreamReader = 0;
            fileInputStream = null;
            bufferedReader = 0;
        }
    }

    public static String encodeParams(String params) {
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
