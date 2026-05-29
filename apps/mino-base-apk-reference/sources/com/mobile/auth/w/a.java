package com.mobile.auth.w;

import android.content.Context;
import android.net.Network;
import android.text.TextUtils;
import android.util.Log;
import com.alibaba.fastjson.support.spring.FastJsonJsonView;
import com.mobile.auth.gatewayauth.ExceptionProcessor;
import com.mobile.auth.gatewayauth.utils.i;
import io.rong.imlib.filetransfer.download.BaseRequest;
import io.rong.imlib.navigation.NavigationConstant;
import java.io.BufferedInputStream;
import java.io.BufferedReader;
import java.io.BufferedWriter;
import java.io.IOException;
import java.io.InputStream;
import java.io.InputStreamReader;
import java.io.OutputStream;
import java.io.OutputStreamWriter;
import java.net.HttpURLConnection;
import java.net.InetSocketAddress;
import java.net.MalformedURLException;
import java.net.Socket;
import java.net.SocketTimeoutException;
import java.net.URL;
import java.net.URLDecoder;
import java.net.URLEncoder;
import java.util.HashMap;
import java.util.UUID;
import java.util.concurrent.ConcurrentHashMap;
import javax.net.ssl.HostnameVerifier;
import javax.net.ssl.HttpsURLConnection;
import javax.net.ssl.SSLSession;

/* loaded from: classes2.dex */
public class a {
    private static ConcurrentHashMap<String, HostnameVerifier> a = new ConcurrentHashMap<>();

    public static String a(Context context, String str, String str2, int i, int i2, Network network) throws IOException {
        try {
            URL url = new URL(str);
            i.a("callApiByOpeator:" + str2);
            Socket socket = new Socket();
            network.bindSocket(socket);
            socket.connect(new InetSocketAddress(url.getHost(), url.getPort()), i);
            String path = url.getPath();
            if (path == null || path.isEmpty()) {
                path = "/";
            }
            if (url.getQuery() != null) {
                path = path + NavigationConstant.NAVI_QUERY_SYMBOL + url.getQuery();
            }
            byte[] bytes = str2.getBytes("UTF-8");
            StringBuilder sb = new StringBuilder("POST ");
            sb.append(path).append(" HTTP/1.1\r\nHost: ");
            OutputStreamWriter outputStreamWriter = new OutputStreamWriter(socket.getOutputStream(), "utf-8");
            BufferedWriter bufferedWriter = new BufferedWriter(outputStreamWriter);
            String host = url.getHost();
            if (url.getPort() != 80 && url.getPort() != 443) {
                host = host + ":" + url.getPort();
            }
            sb.append(host).append("\r\naccept: */*\r\nAccept-Charse: UTF-8\r\nContent-Type: application/json;charset=UTF-8\r\nContent-Length: ");
            sb.append(bytes.length).append("\r\nConnection: close\r\nUser-Agent: Android-App\r\n\r\n");
            sb.append(str2);
            bufferedWriter.write(sb.toString());
            bufferedWriter.flush();
            BufferedReader bufferedReader = new BufferedReader(new InputStreamReader(new BufferedInputStream(socket.getInputStream()), "utf-8"));
            i.a("Status Line: " + bufferedReader.readLine());
            HashMap map = new HashMap();
            while (true) {
                String line = bufferedReader.readLine();
                if (line == null || line.isEmpty()) {
                    break;
                }
                int iIndexOf = line.indexOf(":");
                if (iIndexOf > 0) {
                    map.put(line.substring(0, iIndexOf).trim(), line.substring(iIndexOf + 1).trim());
                }
            }
            String string = "";
            while (true) {
                String line2 = bufferedReader.readLine();
                if (line2 == null) {
                    bufferedReader.close();
                    outputStreamWriter.close();
                    socket.close();
                    return string;
                }
                if (line2.contains("{")) {
                    string = line2.toString();
                }
            }
        } catch (Throwable th) {
            try {
                ExceptionProcessor.processException(th);
                return null;
            } catch (Throwable th2) {
                ExceptionProcessor.processException(th2);
                return null;
            }
        }
    }

    /* JADX WARN: Multi-variable type inference failed */
    /* JADX WARN: Removed duplicated region for block: B:101:0x01a6 A[Catch: all -> 0x0198, TryCatch #16 {all -> 0x0198, blocks: (B:93:0x0194, B:97:0x019c, B:99:0x01a1, B:101:0x01a6, B:103:0x01ab), top: B:135:0x0194, outer: #14 }] */
    /* JADX WARN: Removed duplicated region for block: B:103:0x01ab A[Catch: all -> 0x0198, TRY_LEAVE, TryCatch #16 {all -> 0x0198, blocks: (B:93:0x0194, B:97:0x019c, B:99:0x01a1, B:101:0x01a6, B:103:0x01ab), top: B:135:0x0194, outer: #14 }] */
    /* JADX WARN: Removed duplicated region for block: B:113:0x01be A[Catch: all -> 0x01ba, TryCatch #21 {all -> 0x01ba, blocks: (B:109:0x01b6, B:113:0x01be, B:115:0x01c3, B:117:0x01c8, B:119:0x01cd), top: B:139:0x01b6, outer: #14 }] */
    /* JADX WARN: Removed duplicated region for block: B:115:0x01c3 A[Catch: all -> 0x01ba, TryCatch #21 {all -> 0x01ba, blocks: (B:109:0x01b6, B:113:0x01be, B:115:0x01c3, B:117:0x01c8, B:119:0x01cd), top: B:139:0x01b6, outer: #14 }] */
    /* JADX WARN: Removed duplicated region for block: B:117:0x01c8 A[Catch: all -> 0x01ba, TryCatch #21 {all -> 0x01ba, blocks: (B:109:0x01b6, B:113:0x01be, B:115:0x01c3, B:117:0x01c8, B:119:0x01cd), top: B:139:0x01b6, outer: #14 }] */
    /* JADX WARN: Removed duplicated region for block: B:119:0x01cd A[Catch: all -> 0x01ba, TRY_LEAVE, TryCatch #21 {all -> 0x01ba, blocks: (B:109:0x01b6, B:113:0x01be, B:115:0x01c3, B:117:0x01c8, B:119:0x01cd), top: B:139:0x01b6, outer: #14 }] */
    /* JADX WARN: Removed duplicated region for block: B:129:0x0166 A[EXC_TOP_SPLITTER, SYNTHETIC] */
    /* JADX WARN: Removed duplicated region for block: B:135:0x0194 A[EXC_TOP_SPLITTER, SYNTHETIC] */
    /* JADX WARN: Removed duplicated region for block: B:139:0x01b6 A[EXC_TOP_SPLITTER, SYNTHETIC] */
    /* JADX WARN: Removed duplicated region for block: B:79:0x016e A[Catch: all -> 0x016a, TryCatch #4 {all -> 0x016a, blocks: (B:75:0x0166, B:79:0x016e, B:81:0x0173, B:83:0x0178, B:85:0x017d), top: B:129:0x0166, outer: #14 }] */
    /* JADX WARN: Removed duplicated region for block: B:81:0x0173 A[Catch: all -> 0x016a, TryCatch #4 {all -> 0x016a, blocks: (B:75:0x0166, B:79:0x016e, B:81:0x0173, B:83:0x0178, B:85:0x017d), top: B:129:0x0166, outer: #14 }] */
    /* JADX WARN: Removed duplicated region for block: B:83:0x0178 A[Catch: all -> 0x016a, TryCatch #4 {all -> 0x016a, blocks: (B:75:0x0166, B:79:0x016e, B:81:0x0173, B:83:0x0178, B:85:0x017d), top: B:129:0x0166, outer: #14 }] */
    /* JADX WARN: Removed duplicated region for block: B:85:0x017d A[Catch: all -> 0x016a, TRY_LEAVE, TryCatch #4 {all -> 0x016a, blocks: (B:75:0x0166, B:79:0x016e, B:81:0x0173, B:83:0x0178, B:85:0x017d), top: B:129:0x0166, outer: #14 }] */
    /* JADX WARN: Removed duplicated region for block: B:97:0x019c A[Catch: all -> 0x0198, TryCatch #16 {all -> 0x0198, blocks: (B:93:0x0194, B:97:0x019c, B:99:0x01a1, B:101:0x01a6, B:103:0x01ab), top: B:135:0x0194, outer: #14 }] */
    /* JADX WARN: Removed duplicated region for block: B:99:0x01a1 A[Catch: all -> 0x0198, TryCatch #16 {all -> 0x0198, blocks: (B:93:0x0194, B:97:0x019c, B:99:0x01a1, B:101:0x01a6, B:103:0x01ab), top: B:135:0x0194, outer: #14 }] */
    /* JADX WARN: Type inference failed for: r10v0, types: [int] */
    /* JADX WARN: Type inference failed for: r10v1 */
    /* JADX WARN: Type inference failed for: r10v10 */
    /* JADX WARN: Type inference failed for: r10v15 */
    /* JADX WARN: Type inference failed for: r10v20 */
    /* JADX WARN: Type inference failed for: r10v26 */
    /* JADX WARN: Type inference failed for: r10v29 */
    /* JADX WARN: Type inference failed for: r10v32 */
    /* JADX WARN: Type inference failed for: r10v4, types: [java.io.InputStream] */
    /* JADX WARN: Type inference failed for: r10v7 */
    /* JADX WARN: Type inference failed for: r1v0, types: [java.lang.String] */
    /* JADX WARN: Type inference failed for: r1v1 */
    /* JADX WARN: Type inference failed for: r1v12 */
    /* JADX WARN: Type inference failed for: r1v13 */
    /* JADX WARN: Type inference failed for: r1v14 */
    /* JADX WARN: Type inference failed for: r1v15 */
    /* JADX WARN: Type inference failed for: r1v16 */
    /* JADX WARN: Type inference failed for: r1v17 */
    /* JADX WARN: Type inference failed for: r1v18 */
    /* JADX WARN: Type inference failed for: r1v19 */
    /* JADX WARN: Type inference failed for: r1v2 */
    /* JADX WARN: Type inference failed for: r1v20 */
    /* JADX WARN: Type inference failed for: r1v3 */
    /* JADX WARN: Type inference failed for: r1v4, types: [java.io.InputStreamReader] */
    /* JADX WARN: Type inference failed for: r1v5, types: [java.io.InputStreamReader] */
    /* JADX WARN: Type inference failed for: r1v6, types: [java.io.InputStreamReader] */
    /* JADX WARN: Type inference failed for: r3v1, types: [byte[]] */
    /* JADX WARN: Type inference failed for: r3v11 */
    /* JADX WARN: Type inference failed for: r3v12 */
    /* JADX WARN: Type inference failed for: r3v13 */
    /* JADX WARN: Type inference failed for: r3v14 */
    /* JADX WARN: Type inference failed for: r3v17 */
    /* JADX WARN: Type inference failed for: r3v2 */
    /* JADX WARN: Type inference failed for: r3v21 */
    /* JADX WARN: Type inference failed for: r3v28 */
    /* JADX WARN: Type inference failed for: r3v29 */
    /* JADX WARN: Type inference failed for: r3v3 */
    /* JADX WARN: Type inference failed for: r3v30 */
    /* JADX WARN: Type inference failed for: r3v31 */
    /* JADX WARN: Type inference failed for: r3v32 */
    /* JADX WARN: Type inference failed for: r3v33 */
    /* JADX WARN: Type inference failed for: r3v4 */
    /* JADX WARN: Type inference failed for: r3v5, types: [java.io.BufferedReader] */
    /* JADX WARN: Type inference failed for: r3v6, types: [java.io.BufferedReader] */
    /* JADX WARN: Type inference failed for: r3v7, types: [java.io.BufferedReader] */
    /* JADX WARN: Type inference failed for: r3v8 */
    /* JADX WARN: Type inference failed for: r8v0, types: [com.mobile.auth.w.c] */
    /* JADX WARN: Type inference failed for: r8v12 */
    /* JADX WARN: Type inference failed for: r8v15 */
    /* JADX WARN: Type inference failed for: r8v25, types: [java.io.OutputStream] */
    /* JADX WARN: Type inference failed for: r8v3 */
    /* JADX WARN: Type inference failed for: r8v35 */
    /* JADX WARN: Type inference failed for: r8v6, types: [java.io.OutputStream] */
    /*
        Code decompiled incorrectly, please refer to instructions dump.
    */
    public static String a(c cVar, int i, int i2) throws IOException {
        OutputStream outputStream;
        InputStream inputStream;
        ?? r1;
        HttpsURLConnection httpsURLConnection;
        ?? r3;
        OutputStream outputStream2;
        InputStream inputStream2;
        ?? r12;
        HttpsURLConnection httpsURLConnection2;
        ?? r32;
        OutputStream outputStream3;
        OutputStream outputStream4;
        InputStreamReader inputStreamReader;
        BufferedReader bufferedReader;
        InputStreamReader inputStreamReader2;
        BufferedReader bufferedReader2;
        InputStreamReader inputStreamReader3;
        try {
            ?? BuildPopRequestParamas = cVar.buildPopRequestParamas();
            HttpsURLConnection httpsURLConnection3 = null;
            ?? bytes = new byte[0];
            if (BuildPopRequestParamas != 0) {
                bytes = BuildPopRequestParamas.getBytes("utf-8");
            }
            try {
                try {
                    URL url = new URL(URLDecoder.decode(URLEncoder.encode(cVar.getBaseUrl(), "utf-8"), "utf-8"));
                    HttpsURLConnection httpsURLConnection4 = (HttpsURLConnection) url.openConnection();
                    try {
                        httpsURLConnection4.setDoOutput(true);
                        httpsURLConnection4.setDoInput(true);
                        httpsURLConnection4.setUseCaches(false);
                        httpsURLConnection4.setHostnameVerifier(b(cVar.getBaseUrl()));
                        httpsURLConnection4.setRequestMethod(cVar.getRequestMethod());
                        httpsURLConnection4.setConnectTimeout(i);
                        httpsURLConnection4.setReadTimeout(i2);
                        httpsURLConnection4.setRequestProperty(com.alipay.sdk.m.n.c.f, url.getHost());
                        httpsURLConnection4.setRequestProperty("Accept", "application/json");
                        httpsURLConnection4.setRequestProperty("x-acs-action", cVar.getAction());
                        httpsURLConnection4.setRequestProperty("x-sdk-invoke-type", "common");
                        httpsURLConnection4.setRequestProperty("x-sdk-client", "Java/2.0.0");
                        httpsURLConnection4.setRequestProperty("traceparent", UUID.randomUUID().toString());
                        httpsURLConnection4.setRequestProperty("Content-Type", "application/x-www-form-urlencoded");
                        httpsURLConnection4.setRequestProperty("User-Agent", "AlibabaCloud (Linux; amd64) Java/1.8.0_152-b187 Core/4.5.26 HTTPClient/ApacheHttpClient");
                        httpsURLConnection4.setRequestProperty("x-acs-version", "2017-05-25");
                        httpsURLConnection4.connect();
                        cVar = httpsURLConnection4.getOutputStream();
                        try {
                            cVar.write(bytes);
                            InputStream inputStream3 = httpsURLConnection4.getResponseCode() == 200 ? httpsURLConnection4.getInputStream() : httpsURLConnection4.getErrorStream();
                            try {
                                InputStreamReader inputStreamReader4 = new InputStreamReader(inputStream3, "utf-8");
                                try {
                                    BufferedReader bufferedReader3 = new BufferedReader(inputStreamReader4);
                                    try {
                                        StringBuffer stringBuffer = new StringBuffer();
                                        while (true) {
                                            String line = bufferedReader3.readLine();
                                            if (line == null) {
                                                break;
                                            }
                                            stringBuffer.append(line);
                                        }
                                        String str = new String(stringBuffer);
                                        if (inputStream3 != null) {
                                            try {
                                                inputStream3.close();
                                            } catch (Throwable th) {
                                                th.printStackTrace();
                                            }
                                        }
                                        inputStreamReader4.close();
                                        bufferedReader3.close();
                                        if (cVar != 0) {
                                            cVar.close();
                                        }
                                        if (httpsURLConnection4 != null) {
                                            httpsURLConnection4.disconnect();
                                        }
                                        return str;
                                    } catch (SocketTimeoutException e) {
                                        inputStreamReader3 = inputStreamReader4;
                                        inputStream2 = inputStream3;
                                        e = e;
                                        bufferedReader2 = bufferedReader3;
                                        httpsURLConnection2 = httpsURLConnection4;
                                        r12 = inputStreamReader3;
                                        r32 = bufferedReader2;
                                        outputStream2 = cVar;
                                        e.printStackTrace();
                                        String stackTraceString = Log.getStackTraceString(e);
                                        if (inputStream2 != null) {
                                        }
                                        if (r12 != null) {
                                        }
                                        if (r32 != 0) {
                                        }
                                        if (outputStream2 != null) {
                                        }
                                        if (httpsURLConnection2 != null) {
                                        }
                                        return stackTraceString;
                                    } catch (IOException e2) {
                                        inputStreamReader2 = inputStreamReader4;
                                        inputStream = inputStream3;
                                        e = e2;
                                        bufferedReader = bufferedReader3;
                                        httpsURLConnection = httpsURLConnection4;
                                        r1 = inputStreamReader2;
                                        r3 = bufferedReader;
                                        outputStream = cVar;
                                        e.printStackTrace();
                                        String stackTraceString2 = Log.getStackTraceString(e);
                                        if (inputStream != null) {
                                        }
                                        if (r1 != null) {
                                        }
                                        if (r3 != 0) {
                                        }
                                        if (outputStream != null) {
                                        }
                                        if (httpsURLConnection != null) {
                                        }
                                        return stackTraceString2;
                                    } catch (Throwable th2) {
                                        inputStreamReader = inputStreamReader4;
                                        i2 = inputStream3;
                                        th = th2;
                                        bytes = bufferedReader3;
                                        httpsURLConnection3 = httpsURLConnection4;
                                        BuildPopRequestParamas = inputStreamReader;
                                        if (i2 != 0) {
                                        }
                                        if (BuildPopRequestParamas != 0) {
                                        }
                                        if (bytes != 0) {
                                        }
                                        if (cVar != 0) {
                                        }
                                        if (httpsURLConnection3 != null) {
                                        }
                                        throw th;
                                    }
                                } catch (SocketTimeoutException e3) {
                                    bufferedReader2 = null;
                                    inputStreamReader3 = inputStreamReader4;
                                    inputStream2 = inputStream3;
                                    e = e3;
                                } catch (IOException e4) {
                                    bufferedReader = null;
                                    inputStreamReader2 = inputStreamReader4;
                                    inputStream = inputStream3;
                                    e = e4;
                                } catch (Throwable th3) {
                                    bytes = 0;
                                    inputStreamReader = inputStreamReader4;
                                    i2 = inputStream3;
                                    th = th3;
                                }
                            } catch (SocketTimeoutException e5) {
                                r32 = 0;
                                httpsURLConnection2 = httpsURLConnection4;
                                r12 = null;
                                inputStream2 = inputStream3;
                                e = e5;
                                outputStream2 = cVar;
                            } catch (IOException e6) {
                                r3 = 0;
                                httpsURLConnection = httpsURLConnection4;
                                r1 = null;
                                inputStream = inputStream3;
                                e = e6;
                                outputStream = cVar;
                            } catch (Throwable th4) {
                                bytes = 0;
                                httpsURLConnection3 = httpsURLConnection4;
                                BuildPopRequestParamas = 0;
                                i2 = inputStream3;
                                th = th4;
                            }
                        } catch (SocketTimeoutException e7) {
                            e = e7;
                            inputStream2 = null;
                            outputStream4 = cVar;
                            InputStream inputStream4 = inputStream2;
                            httpsURLConnection2 = httpsURLConnection4;
                            r12 = inputStream4;
                            r32 = inputStream4;
                            outputStream2 = outputStream4;
                            e.printStackTrace();
                            String stackTraceString3 = Log.getStackTraceString(e);
                            if (inputStream2 != null) {
                                try {
                                    inputStream2.close();
                                } catch (Throwable th5) {
                                    th5.printStackTrace();
                                    return stackTraceString3;
                                }
                            }
                            if (r12 != null) {
                                r12.close();
                            }
                            if (r32 != 0) {
                                r32.close();
                            }
                            if (outputStream2 != null) {
                                outputStream2.close();
                            }
                            if (httpsURLConnection2 != null) {
                                httpsURLConnection2.disconnect();
                            }
                            return stackTraceString3;
                        } catch (IOException e8) {
                            e = e8;
                            inputStream = null;
                            outputStream3 = cVar;
                            InputStream inputStream5 = inputStream;
                            httpsURLConnection = httpsURLConnection4;
                            r1 = inputStream5;
                            r3 = inputStream5;
                            outputStream = outputStream3;
                            e.printStackTrace();
                            String stackTraceString22 = Log.getStackTraceString(e);
                            if (inputStream != null) {
                                try {
                                    inputStream.close();
                                } catch (Throwable th6) {
                                    th6.printStackTrace();
                                    return stackTraceString22;
                                }
                            }
                            if (r1 != null) {
                                r1.close();
                            }
                            if (r3 != 0) {
                                r3.close();
                            }
                            if (outputStream != null) {
                                outputStream.close();
                            }
                            if (httpsURLConnection != null) {
                                httpsURLConnection.disconnect();
                            }
                            return stackTraceString22;
                        } catch (Throwable th7) {
                            th = th7;
                            i2 = 0;
                            cVar = cVar;
                            bytes = i2;
                            httpsURLConnection3 = httpsURLConnection4;
                            BuildPopRequestParamas = bytes;
                            if (i2 != 0) {
                                try {
                                    i2.close();
                                } catch (Throwable th8) {
                                    th8.printStackTrace();
                                    throw th;
                                }
                            }
                            if (BuildPopRequestParamas != 0) {
                                BuildPopRequestParamas.close();
                            }
                            if (bytes != 0) {
                                bytes.close();
                            }
                            if (cVar != 0) {
                                cVar.close();
                            }
                            if (httpsURLConnection3 != null) {
                                httpsURLConnection3.disconnect();
                            }
                            throw th;
                        }
                    } catch (SocketTimeoutException e9) {
                        e = e9;
                        outputStream4 = null;
                        inputStream2 = null;
                    } catch (IOException e10) {
                        e = e10;
                        outputStream3 = null;
                        inputStream = null;
                    } catch (Throwable th9) {
                        th = th9;
                        cVar = 0;
                        i2 = 0;
                    }
                } catch (Throwable th10) {
                    th = th10;
                }
            } catch (SocketTimeoutException e11) {
                e = e11;
                outputStream2 = null;
                inputStream2 = null;
                r12 = null;
                httpsURLConnection2 = null;
                r32 = 0;
            } catch (IOException e12) {
                e = e12;
                outputStream = null;
                inputStream = null;
                r1 = null;
                httpsURLConnection = null;
                r3 = 0;
            } catch (Throwable th11) {
                th = th11;
                cVar = 0;
                i2 = 0;
                BuildPopRequestParamas = 0;
                httpsURLConnection3 = null;
                bytes = 0;
            }
        } catch (Throwable th12) {
            try {
                ExceptionProcessor.processException(th12);
                return null;
            } catch (Throwable th13) {
                ExceptionProcessor.processException(th13);
                return null;
            }
        }
    }

    /* JADX WARN: Multi-variable type inference failed */
    /* JADX WARN: Removed duplicated region for block: B:108:0x013d A[Catch: all -> 0x0139, TryCatch #19 {all -> 0x0139, blocks: (B:104:0x0135, B:108:0x013d, B:110:0x0142, B:112:0x0147, B:114:0x014c), top: B:134:0x0135, outer: #15 }] */
    /* JADX WARN: Removed duplicated region for block: B:110:0x0142 A[Catch: all -> 0x0139, TryCatch #19 {all -> 0x0139, blocks: (B:104:0x0135, B:108:0x013d, B:110:0x0142, B:112:0x0147, B:114:0x014c), top: B:134:0x0135, outer: #15 }] */
    /* JADX WARN: Removed duplicated region for block: B:112:0x0147 A[Catch: all -> 0x0139, TryCatch #19 {all -> 0x0139, blocks: (B:104:0x0135, B:108:0x013d, B:110:0x0142, B:112:0x0147, B:114:0x014c), top: B:134:0x0135, outer: #15 }] */
    /* JADX WARN: Removed duplicated region for block: B:114:0x014c A[Catch: all -> 0x0139, TRY_LEAVE, TryCatch #19 {all -> 0x0139, blocks: (B:104:0x0135, B:108:0x013d, B:110:0x0142, B:112:0x0147, B:114:0x014c), top: B:134:0x0135, outer: #15 }] */
    /* JADX WARN: Removed duplicated region for block: B:126:0x00e8 A[EXC_TOP_SPLITTER, SYNTHETIC] */
    /* JADX WARN: Removed duplicated region for block: B:130:0x0113 A[EXC_TOP_SPLITTER, SYNTHETIC] */
    /* JADX WARN: Removed duplicated region for block: B:134:0x0135 A[EXC_TOP_SPLITTER, SYNTHETIC] */
    /* JADX WARN: Removed duplicated region for block: B:74:0x00f0 A[Catch: all -> 0x00ec, TryCatch #7 {all -> 0x00ec, blocks: (B:70:0x00e8, B:74:0x00f0, B:76:0x00f5, B:78:0x00fa, B:80:0x00ff), top: B:126:0x00e8, outer: #15 }] */
    /* JADX WARN: Removed duplicated region for block: B:76:0x00f5 A[Catch: all -> 0x00ec, TryCatch #7 {all -> 0x00ec, blocks: (B:70:0x00e8, B:74:0x00f0, B:76:0x00f5, B:78:0x00fa, B:80:0x00ff), top: B:126:0x00e8, outer: #15 }] */
    /* JADX WARN: Removed duplicated region for block: B:78:0x00fa A[Catch: all -> 0x00ec, TryCatch #7 {all -> 0x00ec, blocks: (B:70:0x00e8, B:74:0x00f0, B:76:0x00f5, B:78:0x00fa, B:80:0x00ff), top: B:126:0x00e8, outer: #15 }] */
    /* JADX WARN: Removed duplicated region for block: B:80:0x00ff A[Catch: all -> 0x00ec, TRY_LEAVE, TryCatch #7 {all -> 0x00ec, blocks: (B:70:0x00e8, B:74:0x00f0, B:76:0x00f5, B:78:0x00fa, B:80:0x00ff), top: B:126:0x00e8, outer: #15 }] */
    /* JADX WARN: Removed duplicated region for block: B:92:0x011b A[Catch: all -> 0x0117, TryCatch #16 {all -> 0x0117, blocks: (B:88:0x0113, B:92:0x011b, B:94:0x0120, B:96:0x0125, B:98:0x012a), top: B:130:0x0113, outer: #15 }] */
    /* JADX WARN: Removed duplicated region for block: B:94:0x0120 A[Catch: all -> 0x0117, TryCatch #16 {all -> 0x0117, blocks: (B:88:0x0113, B:92:0x011b, B:94:0x0120, B:96:0x0125, B:98:0x012a), top: B:130:0x0113, outer: #15 }] */
    /* JADX WARN: Removed duplicated region for block: B:96:0x0125 A[Catch: all -> 0x0117, TryCatch #16 {all -> 0x0117, blocks: (B:88:0x0113, B:92:0x011b, B:94:0x0120, B:96:0x0125, B:98:0x012a), top: B:130:0x0113, outer: #15 }] */
    /* JADX WARN: Removed duplicated region for block: B:98:0x012a A[Catch: all -> 0x0117, TRY_LEAVE, TryCatch #16 {all -> 0x0117, blocks: (B:88:0x0113, B:92:0x011b, B:94:0x0120, B:96:0x0125, B:98:0x012a), top: B:130:0x0113, outer: #15 }] */
    /* JADX WARN: Type inference failed for: r0v0, types: [java.net.URL] */
    /* JADX WARN: Type inference failed for: r0v1 */
    /* JADX WARN: Type inference failed for: r0v10 */
    /* JADX WARN: Type inference failed for: r0v4, types: [java.io.BufferedReader] */
    /* JADX WARN: Type inference failed for: r0v7 */
    /* JADX WARN: Type inference failed for: r1v1, types: [java.lang.String] */
    /* JADX WARN: Type inference failed for: r1v2 */
    /* JADX WARN: Type inference failed for: r1v3 */
    /* JADX WARN: Type inference failed for: r1v4 */
    /* JADX WARN: Type inference failed for: r1v5, types: [java.net.HttpURLConnection] */
    /* JADX WARN: Type inference failed for: r1v6, types: [java.net.HttpURLConnection] */
    /* JADX WARN: Type inference failed for: r1v7, types: [java.net.HttpURLConnection] */
    /* JADX WARN: Type inference failed for: r1v9, types: [java.net.HttpURLConnection] */
    /* JADX WARN: Type inference failed for: r6v0, types: [com.mobile.auth.w.c] */
    /* JADX WARN: Type inference failed for: r6v10, types: [java.io.OutputStream] */
    /* JADX WARN: Type inference failed for: r6v18 */
    /* JADX WARN: Type inference failed for: r6v19 */
    /* JADX WARN: Type inference failed for: r6v20 */
    /* JADX WARN: Type inference failed for: r6v26, types: [java.io.OutputStream] */
    /* JADX WARN: Type inference failed for: r6v28 */
    /* JADX WARN: Type inference failed for: r6v29 */
    /* JADX WARN: Type inference failed for: r6v3 */
    /* JADX WARN: Type inference failed for: r6v30 */
    /* JADX WARN: Type inference failed for: r6v31 */
    /* JADX WARN: Type inference failed for: r6v32 */
    /* JADX WARN: Type inference failed for: r6v33 */
    /* JADX WARN: Type inference failed for: r6v4 */
    /* JADX WARN: Type inference failed for: r6v5 */
    /* JADX WARN: Type inference failed for: r6v6, types: [java.io.OutputStream] */
    /* JADX WARN: Type inference failed for: r6v8, types: [java.io.OutputStream] */
    /* JADX WARN: Type inference failed for: r7v0, types: [int] */
    /* JADX WARN: Type inference failed for: r7v1 */
    /* JADX WARN: Type inference failed for: r7v13 */
    /* JADX WARN: Type inference failed for: r7v14 */
    /* JADX WARN: Type inference failed for: r7v15 */
    /* JADX WARN: Type inference failed for: r7v2 */
    /* JADX WARN: Type inference failed for: r7v23, types: [java.io.InputStream] */
    /* JADX WARN: Type inference failed for: r7v24 */
    /* JADX WARN: Type inference failed for: r7v25 */
    /* JADX WARN: Type inference failed for: r7v26 */
    /* JADX WARN: Type inference failed for: r7v27 */
    /* JADX WARN: Type inference failed for: r7v28 */
    /* JADX WARN: Type inference failed for: r7v29 */
    /* JADX WARN: Type inference failed for: r7v3 */
    /* JADX WARN: Type inference failed for: r7v4, types: [java.io.InputStream] */
    /* JADX WARN: Type inference failed for: r7v5, types: [java.io.InputStream] */
    /* JADX WARN: Type inference failed for: r7v6, types: [java.io.InputStream] */
    /* JADX WARN: Type inference failed for: r8v0, types: [int] */
    /* JADX WARN: Type inference failed for: r8v1 */
    /* JADX WARN: Type inference failed for: r8v10 */
    /* JADX WARN: Type inference failed for: r8v11 */
    /* JADX WARN: Type inference failed for: r8v12 */
    /* JADX WARN: Type inference failed for: r8v13 */
    /* JADX WARN: Type inference failed for: r8v14 */
    /* JADX WARN: Type inference failed for: r8v15 */
    /* JADX WARN: Type inference failed for: r8v16, types: [java.io.InputStreamReader, java.io.Reader] */
    /* JADX WARN: Type inference failed for: r8v2 */
    /* JADX WARN: Type inference failed for: r8v3 */
    /* JADX WARN: Type inference failed for: r8v4, types: [java.io.InputStreamReader] */
    /* JADX WARN: Type inference failed for: r8v5, types: [java.io.InputStreamReader] */
    /* JADX WARN: Type inference failed for: r8v6, types: [java.io.InputStreamReader] */
    /* JADX WARN: Type inference failed for: r8v7 */
    /* JADX WARN: Type inference failed for: r8v8 */
    /* JADX WARN: Type inference failed for: r8v9 */
    /*
        Code decompiled incorrectly, please refer to instructions dump.
    */
    public static String a(c cVar, int i, int i2, int i3) throws IOException {
        BufferedReader bufferedReader;
        Object obj;
        Object obj2;
        Object obj3;
        Object obj4;
        Object obj5;
        Object obj6;
        try {
            ?? url = new URL(cVar.getBaseUrl());
            ?? BuildPopRequestParamas = cVar.buildPopRequestParamas();
            byte[] bytes = new byte[0];
            if (BuildPopRequestParamas != 0) {
                bytes = BuildPopRequestParamas.getBytes("utf-8");
            }
            try {
                try {
                    BuildPopRequestParamas = (HttpURLConnection) url.openConnection();
                    try {
                        BuildPopRequestParamas.setDoOutput(true);
                        BuildPopRequestParamas.setDoInput(true);
                        BuildPopRequestParamas.setUseCaches(false);
                        BuildPopRequestParamas.setRequestMethod(cVar.getRequestMethod());
                        BuildPopRequestParamas.setConnectTimeout(i);
                        BuildPopRequestParamas.setReadTimeout(i2);
                        BuildPopRequestParamas.setRequestProperty("Host", url.getHost());
                        BuildPopRequestParamas.setRequestProperty("Accept", "text/xml,text/javascript");
                        BuildPopRequestParamas.setRequestProperty("User-Agent", "top-sdk-java");
                        BuildPopRequestParamas.setRequestProperty("Content-Type", "application/x-www-form-urlencoded;charset=utf-8");
                        BuildPopRequestParamas.connect();
                        cVar = BuildPopRequestParamas.getOutputStream();
                    } catch (SocketTimeoutException e) {
                        e = e;
                        obj5 = null;
                        obj6 = null;
                    } catch (IOException e2) {
                        e = e2;
                        obj3 = null;
                        obj4 = null;
                    } catch (Throwable th) {
                        th = th;
                        obj = null;
                        obj2 = null;
                    }
                } catch (Throwable th2) {
                    th = th2;
                }
                try {
                    cVar.write(bytes);
                    i = BuildPopRequestParamas.getInputStream();
                    try {
                        i2 = new InputStreamReader((InputStream) i, "utf-8");
                        try {
                            bufferedReader = new BufferedReader(i2);
                            try {
                                StringBuffer stringBuffer = new StringBuffer();
                                while (true) {
                                    String line = bufferedReader.readLine();
                                    if (line == null) {
                                        break;
                                    }
                                    stringBuffer.append(line);
                                }
                                String str = new String(stringBuffer);
                                if (i != 0) {
                                    try {
                                        i.close();
                                    } catch (Throwable th3) {
                                        th3.printStackTrace();
                                    }
                                }
                                i2.close();
                                bufferedReader.close();
                                if (cVar != 0) {
                                    cVar.close();
                                }
                                if (BuildPopRequestParamas != 0) {
                                    BuildPopRequestParamas.disconnect();
                                }
                                return str;
                            } catch (SocketTimeoutException e3) {
                                e = e3;
                                String stackTraceString = Log.getStackTraceString(e);
                                if (i != 0) {
                                    try {
                                        i.close();
                                    } catch (Throwable th4) {
                                        th4.printStackTrace();
                                        return stackTraceString;
                                    }
                                }
                                if (i2 != 0) {
                                    i2.close();
                                }
                                if (bufferedReader != null) {
                                    bufferedReader.close();
                                }
                                if (cVar != 0) {
                                    cVar.close();
                                }
                                if (BuildPopRequestParamas != 0) {
                                    BuildPopRequestParamas.disconnect();
                                }
                                return stackTraceString;
                            } catch (IOException e4) {
                                e = e4;
                                String stackTraceString2 = Log.getStackTraceString(e);
                                if (i != 0) {
                                    try {
                                        i.close();
                                    } catch (Throwable th5) {
                                        th5.printStackTrace();
                                        return stackTraceString2;
                                    }
                                }
                                if (i2 != 0) {
                                    i2.close();
                                }
                                if (bufferedReader != null) {
                                    bufferedReader.close();
                                }
                                if (cVar != 0) {
                                    cVar.close();
                                }
                                if (BuildPopRequestParamas != 0) {
                                    BuildPopRequestParamas.disconnect();
                                }
                                return stackTraceString2;
                            }
                        } catch (SocketTimeoutException e5) {
                            e = e5;
                            bufferedReader = null;
                        } catch (IOException e6) {
                            e = e6;
                            bufferedReader = null;
                        } catch (Throwable th6) {
                            th = th6;
                            url = 0;
                            if (i != 0) {
                                try {
                                    i.close();
                                } catch (Throwable th7) {
                                    th7.printStackTrace();
                                    throw th;
                                }
                            }
                            if (i2 != 0) {
                                i2.close();
                            }
                            if (url != 0) {
                                url.close();
                            }
                            if (cVar != 0) {
                                cVar.close();
                            }
                            if (BuildPopRequestParamas != 0) {
                                BuildPopRequestParamas.disconnect();
                            }
                            throw th;
                        }
                    } catch (SocketTimeoutException e7) {
                        e = e7;
                        i2 = 0;
                        cVar = cVar;
                        i = i;
                        bufferedReader = i2;
                        String stackTraceString3 = Log.getStackTraceString(e);
                        if (i != 0) {
                        }
                        if (i2 != 0) {
                        }
                        if (bufferedReader != null) {
                        }
                        if (cVar != 0) {
                        }
                        if (BuildPopRequestParamas != 0) {
                        }
                        return stackTraceString3;
                    } catch (IOException e8) {
                        e = e8;
                        i2 = 0;
                        cVar = cVar;
                        i = i;
                        bufferedReader = i2;
                        String stackTraceString22 = Log.getStackTraceString(e);
                        if (i != 0) {
                        }
                        if (i2 != 0) {
                        }
                        if (bufferedReader != null) {
                        }
                        if (cVar != 0) {
                        }
                        if (BuildPopRequestParamas != 0) {
                        }
                        return stackTraceString22;
                    } catch (Throwable th8) {
                        th = th8;
                        i2 = 0;
                        cVar = cVar;
                        i = i;
                        url = i2;
                        if (i != 0) {
                        }
                        if (i2 != 0) {
                        }
                        if (url != 0) {
                        }
                        if (cVar != 0) {
                        }
                        if (BuildPopRequestParamas != 0) {
                        }
                        throw th;
                    }
                } catch (SocketTimeoutException e9) {
                    e = e9;
                    obj6 = null;
                    obj5 = cVar;
                    i2 = obj6;
                    cVar = obj5;
                    i = obj6;
                    bufferedReader = i2;
                    String stackTraceString32 = Log.getStackTraceString(e);
                    if (i != 0) {
                    }
                    if (i2 != 0) {
                    }
                    if (bufferedReader != null) {
                    }
                    if (cVar != 0) {
                    }
                    if (BuildPopRequestParamas != 0) {
                    }
                    return stackTraceString32;
                } catch (IOException e10) {
                    e = e10;
                    obj4 = null;
                    obj3 = cVar;
                    i2 = obj4;
                    cVar = obj3;
                    i = obj4;
                    bufferedReader = i2;
                    String stackTraceString222 = Log.getStackTraceString(e);
                    if (i != 0) {
                    }
                    if (i2 != 0) {
                    }
                    if (bufferedReader != null) {
                    }
                    if (cVar != 0) {
                    }
                    if (BuildPopRequestParamas != 0) {
                    }
                    return stackTraceString222;
                } catch (Throwable th9) {
                    th = th9;
                    obj2 = null;
                    obj = cVar;
                    i2 = obj2;
                    cVar = obj;
                    i = obj2;
                    url = i2;
                    if (i != 0) {
                    }
                    if (i2 != 0) {
                    }
                    if (url != 0) {
                    }
                    if (cVar != 0) {
                    }
                    if (BuildPopRequestParamas != 0) {
                    }
                    throw th;
                }
            } catch (SocketTimeoutException e11) {
                e = e11;
                cVar = 0;
                i = 0;
                i2 = 0;
                bufferedReader = null;
                BuildPopRequestParamas = 0;
            } catch (IOException e12) {
                e = e12;
                cVar = 0;
                i = 0;
                i2 = 0;
                bufferedReader = null;
                BuildPopRequestParamas = 0;
            } catch (Throwable th10) {
                th = th10;
                cVar = 0;
                i = 0;
                i2 = 0;
                url = 0;
                BuildPopRequestParamas = 0;
            }
        } catch (Throwable th11) {
            try {
                ExceptionProcessor.processException(th11);
                return null;
            } catch (Throwable th12) {
                ExceptionProcessor.processException(th12);
                return null;
            }
        }
    }

    public static String a(String str) {
        try {
            try {
                return new URL(str).getHost();
            } catch (MalformedURLException e) {
                e.printStackTrace();
                return null;
            }
        } catch (Throwable th) {
            try {
                ExceptionProcessor.processException(th);
                return null;
            } catch (Throwable th2) {
                ExceptionProcessor.processException(th2);
                return null;
            }
        }
    }

    /* JADX WARN: Multi-variable type inference failed */
    /* JADX WARN: Removed duplicated region for block: B:101:0x015c A[Catch: all -> 0x014e, TryCatch #15 {all -> 0x014e, blocks: (B:93:0x014a, B:97:0x0152, B:99:0x0157, B:101:0x015c, B:103:0x0161), top: B:134:0x014a, outer: #13 }] */
    /* JADX WARN: Removed duplicated region for block: B:103:0x0161 A[Catch: all -> 0x014e, TRY_LEAVE, TryCatch #15 {all -> 0x014e, blocks: (B:93:0x014a, B:97:0x0152, B:99:0x0157, B:101:0x015c, B:103:0x0161), top: B:134:0x014a, outer: #13 }] */
    /* JADX WARN: Removed duplicated region for block: B:113:0x0174 A[Catch: all -> 0x0170, TryCatch #17 {all -> 0x0170, blocks: (B:109:0x016c, B:113:0x0174, B:115:0x0179, B:117:0x017e, B:119:0x0183), top: B:138:0x016c, outer: #13 }] */
    /* JADX WARN: Removed duplicated region for block: B:115:0x0179 A[Catch: all -> 0x0170, TryCatch #17 {all -> 0x0170, blocks: (B:109:0x016c, B:113:0x0174, B:115:0x0179, B:117:0x017e, B:119:0x0183), top: B:138:0x016c, outer: #13 }] */
    /* JADX WARN: Removed duplicated region for block: B:117:0x017e A[Catch: all -> 0x0170, TryCatch #17 {all -> 0x0170, blocks: (B:109:0x016c, B:113:0x0174, B:115:0x0179, B:117:0x017e, B:119:0x0183), top: B:138:0x016c, outer: #13 }] */
    /* JADX WARN: Removed duplicated region for block: B:119:0x0183 A[Catch: all -> 0x0170, TRY_LEAVE, TryCatch #17 {all -> 0x0170, blocks: (B:109:0x016c, B:113:0x0174, B:115:0x0179, B:117:0x017e, B:119:0x0183), top: B:138:0x016c, outer: #13 }] */
    /* JADX WARN: Removed duplicated region for block: B:129:0x011f A[EXC_TOP_SPLITTER, SYNTHETIC] */
    /* JADX WARN: Removed duplicated region for block: B:134:0x014a A[EXC_TOP_SPLITTER, SYNTHETIC] */
    /* JADX WARN: Removed duplicated region for block: B:138:0x016c A[EXC_TOP_SPLITTER, SYNTHETIC] */
    /* JADX WARN: Removed duplicated region for block: B:78:0x0127 A[Catch: all -> 0x0123, TryCatch #3 {all -> 0x0123, blocks: (B:74:0x011f, B:78:0x0127, B:80:0x012c, B:82:0x0131, B:84:0x0136), top: B:129:0x011f, outer: #13 }] */
    /* JADX WARN: Removed duplicated region for block: B:80:0x012c A[Catch: all -> 0x0123, TryCatch #3 {all -> 0x0123, blocks: (B:74:0x011f, B:78:0x0127, B:80:0x012c, B:82:0x0131, B:84:0x0136), top: B:129:0x011f, outer: #13 }] */
    /* JADX WARN: Removed duplicated region for block: B:82:0x0131 A[Catch: all -> 0x0123, TryCatch #3 {all -> 0x0123, blocks: (B:74:0x011f, B:78:0x0127, B:80:0x012c, B:82:0x0131, B:84:0x0136), top: B:129:0x011f, outer: #13 }] */
    /* JADX WARN: Removed duplicated region for block: B:84:0x0136 A[Catch: all -> 0x0123, TRY_LEAVE, TryCatch #3 {all -> 0x0123, blocks: (B:74:0x011f, B:78:0x0127, B:80:0x012c, B:82:0x0131, B:84:0x0136), top: B:129:0x011f, outer: #13 }] */
    /* JADX WARN: Removed duplicated region for block: B:97:0x0152 A[Catch: all -> 0x014e, TryCatch #15 {all -> 0x014e, blocks: (B:93:0x014a, B:97:0x0152, B:99:0x0157, B:101:0x015c, B:103:0x0161), top: B:134:0x014a, outer: #13 }] */
    /* JADX WARN: Removed duplicated region for block: B:99:0x0157 A[Catch: all -> 0x014e, TryCatch #15 {all -> 0x014e, blocks: (B:93:0x014a, B:97:0x0152, B:99:0x0157, B:101:0x015c, B:103:0x0161), top: B:134:0x014a, outer: #13 }] */
    /* JADX WARN: Type inference failed for: r0v0, types: [java.lang.String] */
    /* JADX WARN: Type inference failed for: r0v1, types: [java.io.InputStreamReader] */
    /* JADX WARN: Type inference failed for: r0v10 */
    /* JADX WARN: Type inference failed for: r0v13 */
    /* JADX WARN: Type inference failed for: r0v19 */
    /* JADX WARN: Type inference failed for: r0v2 */
    /* JADX WARN: Type inference failed for: r0v23 */
    /* JADX WARN: Type inference failed for: r0v24 */
    /* JADX WARN: Type inference failed for: r0v25 */
    /* JADX WARN: Type inference failed for: r0v26 */
    /* JADX WARN: Type inference failed for: r0v5, types: [java.io.InputStreamReader] */
    /* JADX WARN: Type inference failed for: r0v6, types: [java.io.InputStreamReader] */
    /* JADX WARN: Type inference failed for: r0v7 */
    /* JADX WARN: Type inference failed for: r0v8 */
    /* JADX WARN: Type inference failed for: r0v9 */
    /* JADX WARN: Type inference failed for: r1v0, types: [java.lang.String] */
    /* JADX WARN: Type inference failed for: r1v1, types: [java.io.BufferedReader] */
    /* JADX WARN: Type inference failed for: r1v10 */
    /* JADX WARN: Type inference failed for: r1v11 */
    /* JADX WARN: Type inference failed for: r1v12 */
    /* JADX WARN: Type inference failed for: r1v13 */
    /* JADX WARN: Type inference failed for: r1v14 */
    /* JADX WARN: Type inference failed for: r1v15 */
    /* JADX WARN: Type inference failed for: r1v16 */
    /* JADX WARN: Type inference failed for: r1v17 */
    /* JADX WARN: Type inference failed for: r1v18 */
    /* JADX WARN: Type inference failed for: r1v2 */
    /* JADX WARN: Type inference failed for: r1v20 */
    /* JADX WARN: Type inference failed for: r1v21 */
    /* JADX WARN: Type inference failed for: r1v23 */
    /* JADX WARN: Type inference failed for: r1v24 */
    /* JADX WARN: Type inference failed for: r1v28 */
    /* JADX WARN: Type inference failed for: r1v3 */
    /* JADX WARN: Type inference failed for: r1v30 */
    /* JADX WARN: Type inference failed for: r1v32 */
    /* JADX WARN: Type inference failed for: r1v4 */
    /* JADX WARN: Type inference failed for: r1v5, types: [java.io.BufferedReader] */
    /* JADX WARN: Type inference failed for: r1v6, types: [java.io.BufferedReader] */
    /* JADX WARN: Type inference failed for: r6v0, types: [java.lang.String] */
    /* JADX WARN: Type inference failed for: r6v1, types: [java.io.InputStream] */
    /* JADX WARN: Type inference failed for: r6v15 */
    /* JADX WARN: Type inference failed for: r6v18 */
    /* JADX WARN: Type inference failed for: r6v21 */
    /* JADX WARN: Type inference failed for: r6v24 */
    /* JADX WARN: Type inference failed for: r6v3 */
    /* JADX WARN: Type inference failed for: r6v36 */
    /* JADX WARN: Type inference failed for: r6v6 */
    /* JADX WARN: Type inference failed for: r7v0, types: [int] */
    /* JADX WARN: Type inference failed for: r7v1, types: [javax.net.ssl.HttpsURLConnection] */
    /* JADX WARN: Type inference failed for: r7v10 */
    /* JADX WARN: Type inference failed for: r7v16 */
    /* JADX WARN: Type inference failed for: r7v19 */
    /* JADX WARN: Type inference failed for: r7v2 */
    /* JADX WARN: Type inference failed for: r7v5 */
    /* JADX WARN: Type inference failed for: r8v0, types: [int] */
    /* JADX WARN: Type inference failed for: r8v1, types: [java.io.OutputStream] */
    /* JADX WARN: Type inference failed for: r8v10 */
    /* JADX WARN: Type inference failed for: r8v15 */
    /* JADX WARN: Type inference failed for: r8v2 */
    /* JADX WARN: Type inference failed for: r8v22 */
    /* JADX WARN: Type inference failed for: r8v5 */
    /*
        Code decompiled incorrectly, please refer to instructions dump.
    */
    public static String a(String str, String str2, int i, int i2) throws IOException {
        URL url;
        byte[] bytes;
        InputStream inputStream;
        HttpsURLConnection httpsURLConnection;
        OutputStream outputStream;
        InputStream inputStream2;
        HttpsURLConnection httpsURLConnection2;
        OutputStream outputStream2;
        ?? r1;
        ?? r12;
        ?? r0;
        ?? r02;
        HttpsURLConnection httpsURLConnection3;
        HttpsURLConnection httpsURLConnection4;
        InputStreamReader inputStreamReader;
        HttpsURLConnection httpsURLConnection5;
        InputStreamReader inputStreamReader2;
        HttpsURLConnection httpsURLConnection6;
        BufferedReader bufferedReader;
        InputStream inputStream3;
        BufferedReader bufferedReader2;
        ?? r03 = "utf-8";
        ?? r13 = "callApiByInternet:";
        try {
            try {
                url = new URL(str);
                i.a("callApiByInternet:" + ((String) str2));
                bytes = str2.getBytes("utf-8");
                try {
                    httpsURLConnection3 = (HttpsURLConnection) url.openConnection();
                } catch (SocketTimeoutException e) {
                    e = e;
                    inputStream2 = null;
                    httpsURLConnection2 = null;
                    outputStream2 = null;
                } catch (IOException e2) {
                    e = e2;
                    inputStream = null;
                    httpsURLConnection = null;
                    outputStream = null;
                } catch (Throwable th) {
                    th = th;
                    str2 = 0;
                    i = 0;
                    i2 = 0;
                }
            } catch (Throwable th2) {
                th = th2;
            }
            try {
                httpsURLConnection3.setDoOutput(true);
                httpsURLConnection3.setDoInput(true);
                httpsURLConnection3.setUseCaches(false);
                httpsURLConnection3.setRequestMethod(BaseRequest.METHOD_POST);
                httpsURLConnection3.setConnectTimeout(i);
                httpsURLConnection3.setReadTimeout(i2);
                httpsURLConnection3.setRequestProperty("Host", url.getHost());
                httpsURLConnection3.setRequestProperty("Content-Type", FastJsonJsonView.DEFAULT_CONTENT_TYPE);
                httpsURLConnection3.connect();
                OutputStream outputStream3 = httpsURLConnection3.getOutputStream();
                try {
                    outputStream3.write(bytes);
                    InputStream inputStream4 = httpsURLConnection3.getResponseCode() == 200 ? httpsURLConnection3.getInputStream() : httpsURLConnection3.getErrorStream();
                    try {
                        InputStreamReader inputStreamReader3 = new InputStreamReader(inputStream4, "utf-8");
                        try {
                            bufferedReader2 = new BufferedReader(inputStreamReader3);
                        } catch (SocketTimeoutException e3) {
                            r12 = null;
                            httpsURLConnection6 = httpsURLConnection3;
                            inputStream2 = inputStream4;
                            e = e3;
                        } catch (IOException e4) {
                            r1 = null;
                            httpsURLConnection5 = httpsURLConnection3;
                            inputStream = inputStream4;
                            e = e4;
                        } catch (Throwable th3) {
                            bufferedReader = null;
                            httpsURLConnection4 = httpsURLConnection3;
                            inputStream3 = inputStream4;
                            th = th3;
                        }
                        try {
                            StringBuffer stringBuffer = new StringBuffer();
                            while (true) {
                                String line = bufferedReader2.readLine();
                                if (line == null) {
                                    break;
                                }
                                stringBuffer.append(line);
                            }
                            String str3 = new String(stringBuffer);
                            if (inputStream4 != null) {
                                try {
                                    inputStream4.close();
                                } catch (Throwable th4) {
                                    th4.printStackTrace();
                                }
                            }
                            inputStreamReader3.close();
                            bufferedReader2.close();
                            if (outputStream3 != null) {
                                outputStream3.close();
                            }
                            if (httpsURLConnection3 != null) {
                                httpsURLConnection3.disconnect();
                            }
                            return str3;
                        } catch (SocketTimeoutException e5) {
                            httpsURLConnection6 = httpsURLConnection3;
                            inputStream2 = inputStream4;
                            e = e5;
                            r12 = bufferedReader2;
                            inputStreamReader2 = inputStreamReader3;
                            outputStream2 = outputStream3;
                            httpsURLConnection2 = httpsURLConnection6;
                            r02 = inputStreamReader2;
                            String stackTraceString = Log.getStackTraceString(e);
                            if (inputStream2 != null) {
                                try {
                                    inputStream2.close();
                                } catch (Throwable th5) {
                                    th5.printStackTrace();
                                    return stackTraceString;
                                }
                            }
                            if (r02 != 0) {
                                r02.close();
                            }
                            if (r12 != null) {
                                r12.close();
                            }
                            if (outputStream2 != null) {
                                outputStream2.close();
                            }
                            if (httpsURLConnection2 != null) {
                                httpsURLConnection2.disconnect();
                            }
                            return stackTraceString;
                        } catch (IOException e6) {
                            httpsURLConnection5 = httpsURLConnection3;
                            inputStream = inputStream4;
                            e = e6;
                            r1 = bufferedReader2;
                            inputStreamReader = inputStreamReader3;
                            outputStream = outputStream3;
                            httpsURLConnection = httpsURLConnection5;
                            r0 = inputStreamReader;
                            String stackTraceString2 = Log.getStackTraceString(e);
                            if (inputStream != null) {
                                try {
                                    inputStream.close();
                                } catch (Throwable th6) {
                                    th6.printStackTrace();
                                    return stackTraceString2;
                                }
                            }
                            if (r0 != 0) {
                                r0.close();
                            }
                            if (r1 != null) {
                                r1.close();
                            }
                            if (outputStream != null) {
                                outputStream.close();
                            }
                            if (httpsURLConnection != null) {
                                httpsURLConnection.disconnect();
                            }
                            return stackTraceString2;
                        } catch (Throwable th7) {
                            httpsURLConnection4 = httpsURLConnection3;
                            inputStream3 = inputStream4;
                            th = th7;
                            bufferedReader = bufferedReader2;
                            r03 = inputStreamReader3;
                            r13 = bufferedReader;
                            str2 = inputStream3;
                            i2 = outputStream3;
                            i = httpsURLConnection4;
                            if (str2 != 0) {
                                try {
                                    str2.close();
                                } catch (Throwable th8) {
                                    th8.printStackTrace();
                                    throw th;
                                }
                            }
                            if (r03 != 0) {
                                r03.close();
                            }
                            if (r13 != 0) {
                                r13.close();
                            }
                            if (i2 != 0) {
                                i2.close();
                            }
                            if (i != 0) {
                                i.disconnect();
                            }
                            throw th;
                        }
                    } catch (SocketTimeoutException e7) {
                        inputStreamReader2 = null;
                        r12 = null;
                        httpsURLConnection6 = httpsURLConnection3;
                        inputStream2 = inputStream4;
                        e = e7;
                    } catch (IOException e8) {
                        inputStreamReader = null;
                        r1 = null;
                        httpsURLConnection5 = httpsURLConnection3;
                        inputStream = inputStream4;
                        e = e8;
                    } catch (Throwable th9) {
                        r03 = 0;
                        r13 = 0;
                        httpsURLConnection4 = httpsURLConnection3;
                        str2 = inputStream4;
                        th = th9;
                    }
                } catch (SocketTimeoutException e9) {
                    e = e9;
                    outputStream2 = outputStream3;
                    r02 = 0;
                    r12 = null;
                    httpsURLConnection2 = httpsURLConnection3;
                    inputStream2 = null;
                } catch (IOException e10) {
                    e = e10;
                    outputStream = outputStream3;
                    r0 = 0;
                    r1 = null;
                    httpsURLConnection = httpsURLConnection3;
                    inputStream = null;
                } catch (Throwable th10) {
                    th = th10;
                    i2 = outputStream3;
                    r03 = 0;
                    r13 = 0;
                    i = httpsURLConnection3;
                    str2 = 0;
                }
            } catch (SocketTimeoutException e11) {
                e = e11;
                httpsURLConnection2 = httpsURLConnection3;
                inputStream2 = null;
                outputStream2 = null;
                OutputStream outputStream4 = outputStream2;
                r12 = outputStream4;
                r02 = outputStream4;
                String stackTraceString3 = Log.getStackTraceString(e);
                if (inputStream2 != null) {
                }
                if (r02 != 0) {
                }
                if (r12 != null) {
                }
                if (outputStream2 != null) {
                }
                if (httpsURLConnection2 != null) {
                }
                return stackTraceString3;
            } catch (IOException e12) {
                e = e12;
                httpsURLConnection = httpsURLConnection3;
                inputStream = null;
                outputStream = null;
                OutputStream outputStream5 = outputStream;
                r1 = outputStream5;
                r0 = outputStream5;
                String stackTraceString22 = Log.getStackTraceString(e);
                if (inputStream != null) {
                }
                if (r0 != 0) {
                }
                if (r1 != null) {
                }
                if (outputStream != null) {
                }
                if (httpsURLConnection != null) {
                }
                return stackTraceString22;
            } catch (Throwable th11) {
                th = th11;
                i = httpsURLConnection3;
                str2 = 0;
                i2 = 0;
                r03 = i2;
                r13 = r03;
                if (str2 != 0) {
                }
                if (r03 != 0) {
                }
                if (r13 != 0) {
                }
                if (i2 != 0) {
                }
                if (i != 0) {
                }
                throw th;
            }
        } catch (Throwable th12) {
            try {
                ExceptionProcessor.processException(th12);
                return null;
            } catch (Throwable th13) {
                ExceptionProcessor.processException(th13);
                return null;
            }
        }
    }

    private static HostnameVerifier b(String str) {
        try {
            String strA = a(str);
            if (a != null && !TextUtils.isEmpty(strA) && a.containsKey(strA)) {
                return a.get(strA);
            }
            HostnameVerifier hostnameVerifier = new HostnameVerifier() { // from class: com.mobile.auth.w.a.1
                @Override // javax.net.ssl.HostnameVerifier
                public boolean verify(String str2, SSLSession sSLSession) {
                    try {
                        return HttpsURLConnection.getDefaultHostnameVerifier().verify(str2, sSLSession);
                    } catch (Throwable th) {
                        try {
                            ExceptionProcessor.processException(th);
                            return false;
                        } catch (Throwable th2) {
                            ExceptionProcessor.processException(th2);
                            return false;
                        }
                    }
                }
            };
            if (a == null) {
                a = new ConcurrentHashMap<>();
            }
            a.put(strA, hostnameVerifier);
            return hostnameVerifier;
        } catch (Throwable th) {
            try {
                ExceptionProcessor.processException(th);
                return null;
            } catch (Throwable th2) {
                ExceptionProcessor.processException(th2);
                return null;
            }
        }
    }
}
