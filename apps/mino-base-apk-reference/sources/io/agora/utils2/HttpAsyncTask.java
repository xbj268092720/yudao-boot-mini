package io.agora.utils2;

import android.os.AsyncTask;
import android.util.Base64;
import android.util.Log;
import io.rong.imlib.filetransfer.download.BaseRequest;
import java.io.ByteArrayOutputStream;
import java.io.DataInputStream;
import java.io.DataOutputStream;
import java.net.HttpURLConnection;
import java.net.SocketTimeoutException;
import java.net.URL;
import java.net.UnknownHostException;
import java.util.HashMap;
import java.util.List;
import java.util.Map;

/* loaded from: classes2.dex */
class HttpAsyncTask extends AsyncTask<HttpAsyncTaskParam, Void, Void> {
    private static final int RESPONSE_COMPLETED = 1;
    private static final int RESPONSE_COMPLETED_REASON_NONE = 0;
    private static final int RESPONSE_COMPLETED_REASON_OTHER_ERROR = 4;
    private static final int RESPONSE_COMPLETED_REASON_SOCKET_TIMEOUT = 3;
    private static final int RESPONSE_COMPLETED_REASON_SUCCESS = 1;
    private static final int RESPONSE_COMPLETED_REASON_UNKNOWN_HOST = 2;
    private static final int RESPONSE_ON_GOING = 0;
    private static final int SIZE_FOR_CALLBACK = 16384;
    private static final String TAG = "HttpAsyncTask";
    private long nativeHandle;

    public HttpAsyncTask(long nativeHandle) {
        this.nativeHandle = nativeHandle;
    }

    private static native int nativeNotifyResponse(long handle, int status, int isCompleted, int completedReason, byte[] body, int size, Map<String, String> headers);

    private int notifyNativeResponse(int status, int isCompleted, int completedReason, byte[] body, Map<String, String> headers) {
        return nativeNotifyResponse(this.nativeHandle, status, isCompleted, completedReason, body, body != null ? body.length : 0, headers);
    }

    /* JADX INFO: Access modifiers changed from: protected */
    /* JADX WARN: Removed duplicated region for block: B:107:0x0234 A[Catch: Exception -> 0x024f, SocketTimeoutException -> 0x0266, UnknownHostException -> 0x026d, TRY_ENTER, TryCatch #8 {SocketTimeoutException -> 0x0266, UnknownHostException -> 0x026d, Exception -> 0x024f, blocks: (B:7:0x0020, B:9:0x002b, B:10:0x0031, B:12:0x0039, B:14:0x003d, B:15:0x0047, B:17:0x004d, B:18:0x0063, B:20:0x0067, B:22:0x006f, B:24:0x0073, B:26:0x007b, B:27:0x00b6, B:29:0x00ba, B:31:0x00c2, B:32:0x00c9, B:34:0x00db, B:35:0x00e5, B:37:0x00ef, B:38:0x00f2, B:40:0x00f6, B:41:0x0107, B:43:0x0116, B:44:0x011e, B:46:0x0124, B:54:0x0146, B:55:0x014a, B:57:0x0164, B:59:0x0168, B:62:0x016d, B:64:0x0173, B:110:0x0240, B:67:0x018b, B:91:0x01fb, B:107:0x0234, B:114:0x024b, B:115:0x024e, B:11:0x0034), top: B:131:0x0020 }] */
    /* JADX WARN: Removed duplicated region for block: B:114:0x024b A[Catch: Exception -> 0x024f, SocketTimeoutException -> 0x0266, UnknownHostException -> 0x026d, TryCatch #8 {SocketTimeoutException -> 0x0266, UnknownHostException -> 0x026d, Exception -> 0x024f, blocks: (B:7:0x0020, B:9:0x002b, B:10:0x0031, B:12:0x0039, B:14:0x003d, B:15:0x0047, B:17:0x004d, B:18:0x0063, B:20:0x0067, B:22:0x006f, B:24:0x0073, B:26:0x007b, B:27:0x00b6, B:29:0x00ba, B:31:0x00c2, B:32:0x00c9, B:34:0x00db, B:35:0x00e5, B:37:0x00ef, B:38:0x00f2, B:40:0x00f6, B:41:0x0107, B:43:0x0116, B:44:0x011e, B:46:0x0124, B:54:0x0146, B:55:0x014a, B:57:0x0164, B:59:0x0168, B:62:0x016d, B:64:0x0173, B:110:0x0240, B:67:0x018b, B:91:0x01fb, B:107:0x0234, B:114:0x024b, B:115:0x024e, B:11:0x0034), top: B:131:0x0020 }] */
    @Override // android.os.AsyncTask
    /*
        Code decompiled incorrectly, please refer to instructions dump.
    */
    public Void doInBackground(HttpAsyncTaskParam... params) throws Throwable {
        int i;
        DataInputStream dataInputStream;
        HashMap map;
        byte[] byteArray;
        int i2;
        byte[] bytes;
        DataInputStream dataInputStream2;
        ByteArrayOutputStream byteArrayOutputStream;
        int i3;
        int i4 = 0;
        if (params.length < 1) {
            notifyNativeResponse(404, 1, 4, null, null);
            return null;
        }
        HttpAsyncTaskParam httpAsyncTaskParam = params[0];
        try {
            URL url = new URL(httpAsyncTaskParam.fullUrl);
            HttpURLConnection httpURLConnection = (HttpURLConnection) (httpAsyncTaskParam.httpProxy != null ? url.openConnection(httpAsyncTaskParam.httpProxy) : url.openConnection());
            if (httpAsyncTaskParam.headers != null) {
                for (Map.Entry<String, String> entry : httpAsyncTaskParam.headers.entrySet()) {
                    httpURLConnection.setRequestProperty(entry.getKey(), entry.getValue());
                }
            }
            if (httpAsyncTaskParam.user != null && !httpAsyncTaskParam.user.isEmpty() && httpAsyncTaskParam.pass != null && !httpAsyncTaskParam.pass.isEmpty()) {
                httpURLConnection.setRequestProperty("Authorization", "Basic " + Base64.encodeToString((httpAsyncTaskParam.user + ":" + httpAsyncTaskParam.pass).getBytes(), 0));
            }
            if (httpAsyncTaskParam.agent != null && !httpAsyncTaskParam.agent.isEmpty()) {
                httpURLConnection.setRequestProperty("User-Agent", httpAsyncTaskParam.agent);
            }
            httpURLConnection.setRequestMethod(httpAsyncTaskParam.method);
            httpURLConnection.setDoInput(true);
            httpURLConnection.setUseCaches(false);
            httpURLConnection.setInstanceFollowRedirects(false);
            if (httpAsyncTaskParam.timeout_millsec > 0) {
                httpURLConnection.setConnectTimeout(httpAsyncTaskParam.timeout_millsec);
                httpURLConnection.setReadTimeout(httpAsyncTaskParam.timeout_millsec);
            }
            if (BaseRequest.METHOD_POST.equals(httpAsyncTaskParam.method)) {
                httpURLConnection.setDoOutput(true);
            }
            if (httpAsyncTaskParam.body != null) {
                DataOutputStream dataOutputStream = new DataOutputStream(httpURLConnection.getOutputStream());
                dataOutputStream.write(httpAsyncTaskParam.body);
                dataOutputStream.flush();
            }
            int responseCode = httpURLConnection.getResponseCode();
            Map<String, List<String>> headerFields = httpURLConnection.getHeaderFields();
            HashMap map2 = new HashMap();
            if (headerFields != null) {
                for (Map.Entry<String, List<String>> entry2 : headerFields.entrySet()) {
                    String key = entry2.getKey();
                    String str = entry2.getValue().get(0);
                    if (key == null) {
                        key = "";
                    }
                    if (str == null) {
                        str = "";
                    }
                    map2.put(key, str);
                }
            }
            Log.i(TAG, "resp code: " + responseCode);
            if (responseCode / 100 == 2 || responseCode / 100 == 3 || responseCode / 100 == 4) {
                ByteArrayOutputStream byteArrayOutputStream2 = new ByteArrayOutputStream();
                byte[] bArr = new byte[4096];
                try {
                    dataInputStream = responseCode / 100 == 4 ? new DataInputStream(httpURLConnection.getErrorStream()) : new DataInputStream(httpURLConnection.getInputStream());
                    byteArray = null;
                    while (true) {
                        try {
                            int i5 = dataInputStream.read(bArr);
                            if (i5 <= 0) {
                                dataInputStream2 = dataInputStream;
                                byteArrayOutputStream = byteArrayOutputStream2;
                                map = map2;
                                break;
                            }
                            byteArrayOutputStream2.write(bArr, 0, i5);
                            if (byteArrayOutputStream2.size() >= 16384) {
                                byte[] byteArray2 = byteArrayOutputStream2.toByteArray();
                                dataInputStream2 = dataInputStream;
                                byte[] bArr2 = bArr;
                                byteArrayOutputStream = byteArrayOutputStream2;
                                map = map2;
                                try {
                                    try {
                                        if (notifyNativeResponse(responseCode, 0, 0, byteArray2, map2) != 0) {
                                            byteArray = byteArray2;
                                            break;
                                        }
                                        byteArrayOutputStream.reset();
                                        byteArray = byteArray2;
                                        bArr = bArr2;
                                        dataInputStream = dataInputStream2;
                                        byteArrayOutputStream2 = byteArrayOutputStream;
                                        map2 = map;
                                    } catch (Throwable th) {
                                        th = th;
                                        dataInputStream = dataInputStream2;
                                        if (dataInputStream != null) {
                                            dataInputStream.close();
                                        }
                                        throw th;
                                    }
                                } catch (Exception e) {
                                    e = e;
                                    byteArray = byteArray2;
                                    dataInputStream = dataInputStream2;
                                    try {
                                        Log.e(TAG, "got exception " + e.toString());
                                        if (dataInputStream != null) {
                                            dataInputStream.close();
                                        }
                                        responseCode = 404;
                                        i4 = 4;
                                        i2 = responseCode;
                                        bytes = byteArray;
                                        i3 = i4;
                                        notifyNativeResponse(i2, 1, i3, bytes, map);
                                        return null;
                                    } catch (Throwable th2) {
                                        th = th2;
                                        if (dataInputStream != null) {
                                        }
                                        throw th;
                                    }
                                }
                            }
                        } catch (Exception e2) {
                            e = e2;
                            map = map2;
                        } catch (Throwable th3) {
                            th = th3;
                        }
                    }
                    try {
                        byteArray = byteArrayOutputStream.toByteArray();
                        if (dataInputStream2 != null) {
                            dataInputStream2.close();
                        }
                        i4 = 1;
                    } catch (Exception e3) {
                        e = e3;
                        dataInputStream = dataInputStream2;
                        Log.e(TAG, "got exception " + e.toString());
                        if (dataInputStream != null) {
                        }
                        responseCode = 404;
                        i4 = 4;
                        i2 = responseCode;
                        bytes = byteArray;
                        i3 = i4;
                        notifyNativeResponse(i2, 1, i3, bytes, map);
                        return null;
                    }
                } catch (Exception e4) {
                    e = e4;
                    map = map2;
                    byteArray = null;
                    dataInputStream = null;
                } catch (Throwable th4) {
                    th = th4;
                    dataInputStream = null;
                }
                i2 = responseCode;
                bytes = byteArray;
            } else {
                String responseMessage = httpURLConnection.getResponseMessage();
                if (responseMessage == null) {
                    i2 = responseCode;
                    map = map2;
                    i3 = 0;
                    bytes = null;
                    notifyNativeResponse(i2, 1, i3, bytes, map);
                    return null;
                }
                i2 = responseCode;
                bytes = responseMessage.getBytes();
                map = map2;
            }
            i3 = i4;
            notifyNativeResponse(i2, 1, i3, bytes, map);
            return null;
        } catch (SocketTimeoutException unused) {
            Log.e(TAG, "got time out exception");
            i = 3;
            notifyNativeResponse(404, 1, i, null, null);
            return null;
        } catch (UnknownHostException unused2) {
            Log.e(TAG, "got unknown host exception");
            i = 2;
            notifyNativeResponse(404, 1, i, null, null);
            return null;
        } catch (Exception e5) {
            Log.e(TAG, "got exception " + e5.toString());
            i = 4;
            notifyNativeResponse(404, 1, i, null, null);
            return null;
        }
    }
}
