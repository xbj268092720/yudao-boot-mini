package com.tencent.mm.opensdk.diffdev.a;

import com.dtf.voice.constant.SDKConstants;
import com.tencent.mm.opensdk.utils.Log;
import io.rong.imlib.filetransfer.download.BaseRequest;
import java.io.ByteArrayOutputStream;
import java.io.IOException;
import java.io.InputStream;
import java.net.HttpURLConnection;
import java.net.MalformedURLException;
import java.net.URL;

/* loaded from: classes2.dex */
public final class e {
    /* JADX WARN: Multi-variable type inference failed */
    /* JADX WARN: Removed duplicated region for block: B:154:0x0220 A[EXC_TOP_SPLITTER, SYNTHETIC] */
    /* JADX WARN: Removed duplicated region for block: B:158:0x0167 A[EXC_TOP_SPLITTER, SYNTHETIC] */
    /* JADX WARN: Removed duplicated region for block: B:160:0x02aa A[EXC_TOP_SPLITTER, SYNTHETIC] */
    /* JADX WARN: Removed duplicated region for block: B:162:0x01ec A[EXC_TOP_SPLITTER, SYNTHETIC] */
    /* JADX WARN: Removed duplicated region for block: B:167:0x0274 A[EXC_TOP_SPLITTER, SYNTHETIC] */
    /* JADX WARN: Removed duplicated region for block: B:169:0x01b6 A[EXC_TOP_SPLITTER, SYNTHETIC] */
    /* JADX WARN: Removed duplicated region for block: B:171:0x023b A[EXC_TOP_SPLITTER, SYNTHETIC] */
    /* JADX WARN: Removed duplicated region for block: B:173:0x0182 A[EXC_TOP_SPLITTER, SYNTHETIC] */
    /* JADX WARN: Removed duplicated region for block: B:175:0x014c A[EXC_TOP_SPLITTER, SYNTHETIC] */
    /* JADX WARN: Removed duplicated region for block: B:179:0x028f A[EXC_TOP_SPLITTER, SYNTHETIC] */
    /* JADX WARN: Removed duplicated region for block: B:181:0x01d1 A[EXC_TOP_SPLITTER, SYNTHETIC] */
    /* JADX WARN: Removed duplicated region for block: B:183:0x0256 A[EXC_TOP_SPLITTER, SYNTHETIC] */
    /* JADX WARN: Removed duplicated region for block: B:197:? A[SYNTHETIC] */
    /* JADX WARN: Type inference failed for: r4v10, types: [java.io.InputStream] */
    /* JADX WARN: Type inference failed for: r4v11, types: [java.io.InputStream] */
    /* JADX WARN: Type inference failed for: r4v20 */
    /* JADX WARN: Type inference failed for: r4v22 */
    /* JADX WARN: Type inference failed for: r4v24 */
    /* JADX WARN: Type inference failed for: r4v27 */
    /* JADX WARN: Type inference failed for: r4v28 */
    /* JADX WARN: Type inference failed for: r4v29 */
    /* JADX WARN: Type inference failed for: r4v30 */
    /* JADX WARN: Type inference failed for: r4v31 */
    /* JADX WARN: Type inference failed for: r4v32 */
    /* JADX WARN: Type inference failed for: r4v9, types: [java.io.InputStream] */
    /* JADX WARN: Type inference failed for: r9v0, types: [java.lang.String] */
    /* JADX WARN: Type inference failed for: r9v14 */
    /* JADX WARN: Type inference failed for: r9v61, types: [java.net.HttpURLConnection] */
    /*
        Code decompiled incorrectly, please refer to instructions dump.
    */
    public static byte[] a(String str) throws Throwable {
        ByteArrayOutputStream byteArrayOutputStream;
        InputStream inputStream;
        HttpURLConnection httpURLConnection;
        ByteArrayOutputStream byteArrayOutputStream2;
        HttpURLConnection httpURLConnection2;
        ByteArrayOutputStream byteArrayOutputStream3;
        HttpURLConnection httpURLConnection3;
        ByteArrayOutputStream byteArrayOutputStream4;
        ByteArrayOutputStream byteArrayOutputStream5;
        ByteArrayOutputStream byteArrayOutputStream6;
        ByteArrayOutputStream byteArrayOutputStream7;
        HttpURLConnection httpURLConnection4;
        ?? r4;
        HttpURLConnection httpURLConnection5;
        ?? r42;
        HttpURLConnection httpURLConnection6;
        ?? r43;
        HttpURLConnection httpURLConnection7 = null;
        if (str != 0) {
            try {
                if (str.length() != 0) {
                    try {
                        str = (HttpURLConnection) new URL(str).openConnection();
                    } catch (MalformedURLException e) {
                        e = e;
                        httpURLConnection3 = null;
                        byteArrayOutputStream4 = null;
                    } catch (IOException e2) {
                        e = e2;
                        httpURLConnection2 = null;
                        byteArrayOutputStream3 = null;
                    } catch (Exception e3) {
                        e = e3;
                        httpURLConnection = null;
                        byteArrayOutputStream2 = null;
                    } catch (Throwable th) {
                        th = th;
                        inputStream = null;
                        byteArrayOutputStream = null;
                    }
                    try {
                        if (str == 0) {
                            Log.e("MicroMsg.SDK.NetUtil", "open connection failed.");
                            if (str != 0) {
                                try {
                                    str.disconnect();
                                } catch (Throwable th2) {
                                    Log.e("MicroMsg.SDK.NetUtil", "httpGet ex:" + th2.getMessage());
                                }
                            }
                            return null;
                        }
                        str.setRequestMethod(BaseRequest.METHOD_GET);
                        str.setConnectTimeout(SDKConstants.RECORD_MAX_DURATION);
                        str.setReadTimeout(SDKConstants.RECORD_MAX_DURATION);
                        if (str.getResponseCode() >= 300) {
                            Log.e("MicroMsg.SDK.NetUtil", "httpURLConnectionGet 300");
                            if (str != 0) {
                                try {
                                    str.disconnect();
                                } catch (Throwable th3) {
                                    Log.e("MicroMsg.SDK.NetUtil", "httpGet ex:" + th3.getMessage());
                                }
                            }
                            return null;
                        }
                        InputStream inputStream2 = str.getInputStream();
                        try {
                            ByteArrayOutputStream byteArrayOutputStream8 = new ByteArrayOutputStream();
                            try {
                                byte[] bArr = new byte[1024];
                                while (true) {
                                    int i = inputStream2.read(bArr);
                                    if (i == -1) {
                                        break;
                                    }
                                    byteArrayOutputStream8.write(bArr, 0, i);
                                }
                                byte[] byteArray = byteArrayOutputStream8.toByteArray();
                                Log.d("MicroMsg.SDK.NetUtil", "httpGet end");
                                if (str != 0) {
                                    try {
                                        str.disconnect();
                                    } catch (Throwable th4) {
                                        Log.e("MicroMsg.SDK.NetUtil", "httpGet ex:" + th4.getMessage());
                                    }
                                }
                                if (inputStream2 != null) {
                                    try {
                                        inputStream2.close();
                                    } catch (Throwable th5) {
                                        Log.e("MicroMsg.SDK.NetUtil", "httpGet ex:" + th5.getMessage());
                                    }
                                }
                                try {
                                    byteArrayOutputStream8.close();
                                } catch (Throwable th6) {
                                    Log.e("MicroMsg.SDK.NetUtil", "httpGet ex:" + th6.getMessage());
                                }
                                return byteArray;
                            } catch (MalformedURLException e4) {
                                r43 = inputStream2;
                                e = e4;
                                byteArrayOutputStream7 = byteArrayOutputStream8;
                                httpURLConnection6 = str;
                                Log.e("MicroMsg.SDK.NetUtil", "httpGet ex:" + e.getMessage());
                                if (httpURLConnection6 != null) {
                                    try {
                                        httpURLConnection6.disconnect();
                                    } catch (Throwable th7) {
                                        Log.e("MicroMsg.SDK.NetUtil", "httpGet ex:" + th7.getMessage());
                                    }
                                }
                                if (r43 != 0) {
                                    try {
                                        r43.close();
                                    } catch (Throwable th8) {
                                        Log.e("MicroMsg.SDK.NetUtil", "httpGet ex:" + th8.getMessage());
                                    }
                                }
                                if (byteArrayOutputStream7 != null) {
                                    try {
                                        byteArrayOutputStream7.close();
                                    } catch (Throwable th9) {
                                        Log.e("MicroMsg.SDK.NetUtil", "httpGet ex:" + th9.getMessage());
                                    }
                                }
                                return null;
                            } catch (IOException e5) {
                                r42 = inputStream2;
                                e = e5;
                                byteArrayOutputStream6 = byteArrayOutputStream8;
                                httpURLConnection5 = str;
                                Log.e("MicroMsg.SDK.NetUtil", "httpGet ex:" + e.getMessage());
                                if (httpURLConnection5 != null) {
                                    try {
                                        httpURLConnection5.disconnect();
                                    } catch (Throwable th10) {
                                        Log.e("MicroMsg.SDK.NetUtil", "httpGet ex:" + th10.getMessage());
                                    }
                                }
                                if (r42 != 0) {
                                    try {
                                        r42.close();
                                    } catch (Throwable th11) {
                                        Log.e("MicroMsg.SDK.NetUtil", "httpGet ex:" + th11.getMessage());
                                    }
                                }
                                if (byteArrayOutputStream6 != null) {
                                    try {
                                        byteArrayOutputStream6.close();
                                    } catch (Throwable th12) {
                                        Log.e("MicroMsg.SDK.NetUtil", "httpGet ex:" + th12.getMessage());
                                    }
                                }
                                return null;
                            } catch (Exception e6) {
                                r4 = inputStream2;
                                e = e6;
                                byteArrayOutputStream5 = byteArrayOutputStream8;
                                httpURLConnection4 = str;
                                Log.e("MicroMsg.SDK.NetUtil", "httpGet ex:" + e.getMessage());
                                if (httpURLConnection4 != null) {
                                    try {
                                        httpURLConnection4.disconnect();
                                    } catch (Throwable th13) {
                                        Log.e("MicroMsg.SDK.NetUtil", "httpGet ex:" + th13.getMessage());
                                    }
                                }
                                if (r4 != 0) {
                                    try {
                                        r4.close();
                                    } catch (Throwable th14) {
                                        Log.e("MicroMsg.SDK.NetUtil", "httpGet ex:" + th14.getMessage());
                                    }
                                }
                                if (byteArrayOutputStream5 != null) {
                                    try {
                                        byteArrayOutputStream5.close();
                                    } catch (Throwable th15) {
                                        Log.e("MicroMsg.SDK.NetUtil", "httpGet ex:" + th15.getMessage());
                                    }
                                }
                                return null;
                            } catch (Throwable th16) {
                                byteArrayOutputStream = byteArrayOutputStream8;
                                inputStream = inputStream2;
                                th = th16;
                                httpURLConnection7 = str;
                                if (httpURLConnection7 != null) {
                                    try {
                                        httpURLConnection7.disconnect();
                                    } catch (Throwable th17) {
                                        Log.e("MicroMsg.SDK.NetUtil", "httpGet ex:" + th17.getMessage());
                                    }
                                }
                                if (inputStream != null) {
                                    try {
                                        inputStream.close();
                                    } catch (Throwable th18) {
                                        Log.e("MicroMsg.SDK.NetUtil", "httpGet ex:" + th18.getMessage());
                                    }
                                }
                                if (byteArrayOutputStream != null) {
                                    throw th;
                                }
                                try {
                                    byteArrayOutputStream.close();
                                    throw th;
                                } catch (Throwable th19) {
                                    Log.e("MicroMsg.SDK.NetUtil", "httpGet ex:" + th19.getMessage());
                                    throw th;
                                }
                            }
                        } catch (MalformedURLException e7) {
                            byteArrayOutputStream7 = null;
                            r43 = inputStream2;
                            e = e7;
                            httpURLConnection6 = str;
                        } catch (IOException e8) {
                            byteArrayOutputStream6 = null;
                            r42 = inputStream2;
                            e = e8;
                            httpURLConnection5 = str;
                        } catch (Exception e9) {
                            byteArrayOutputStream5 = null;
                            r4 = inputStream2;
                            e = e9;
                            httpURLConnection4 = str;
                        } catch (Throwable th20) {
                            byteArrayOutputStream = null;
                            httpURLConnection7 = str;
                            inputStream = inputStream2;
                            th = th20;
                            if (httpURLConnection7 != null) {
                            }
                            if (inputStream != null) {
                            }
                            if (byteArrayOutputStream != null) {
                            }
                        }
                    } catch (MalformedURLException e10) {
                        e = e10;
                        byteArrayOutputStream4 = null;
                        httpURLConnection3 = str;
                        byteArrayOutputStream7 = byteArrayOutputStream4;
                        r43 = byteArrayOutputStream4;
                        httpURLConnection6 = httpURLConnection3;
                        Log.e("MicroMsg.SDK.NetUtil", "httpGet ex:" + e.getMessage());
                        if (httpURLConnection6 != null) {
                        }
                        if (r43 != 0) {
                        }
                        if (byteArrayOutputStream7 != null) {
                        }
                        return null;
                    } catch (IOException e11) {
                        e = e11;
                        byteArrayOutputStream3 = null;
                        httpURLConnection2 = str;
                        byteArrayOutputStream6 = byteArrayOutputStream3;
                        r42 = byteArrayOutputStream3;
                        httpURLConnection5 = httpURLConnection2;
                        Log.e("MicroMsg.SDK.NetUtil", "httpGet ex:" + e.getMessage());
                        if (httpURLConnection5 != null) {
                        }
                        if (r42 != 0) {
                        }
                        if (byteArrayOutputStream6 != null) {
                        }
                        return null;
                    } catch (Exception e12) {
                        e = e12;
                        byteArrayOutputStream2 = null;
                        httpURLConnection = str;
                        byteArrayOutputStream5 = byteArrayOutputStream2;
                        r4 = byteArrayOutputStream2;
                        httpURLConnection4 = httpURLConnection;
                        Log.e("MicroMsg.SDK.NetUtil", "httpGet ex:" + e.getMessage());
                        if (httpURLConnection4 != null) {
                        }
                        if (r4 != 0) {
                        }
                        if (byteArrayOutputStream5 != null) {
                        }
                        return null;
                    } catch (Throwable th21) {
                        th = th21;
                        inputStream = null;
                        byteArrayOutputStream = null;
                    }
                }
            } catch (Throwable th22) {
                th = th22;
            }
        }
        Log.e("MicroMsg.SDK.NetUtil", "httpGet, url is null");
        return null;
    }
}
