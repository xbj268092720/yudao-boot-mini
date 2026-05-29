package face.security.device.api;

import android.text.TextUtils;
import android.util.Base64;
import androidx.media3.exoplayer.rtsp.RtspHeaders;
import com.alibaba.sdk.android.oss.common.RequestParameters;
import com.alipay.sdk.m.t.e;
import com.alipay.sdk.m.w.a;
import io.rong.imlib.filetransfer.download.BaseRequest;
import java.io.BufferedReader;
import java.io.DataOutputStream;
import java.io.IOException;
import java.io.InputStream;
import java.io.InputStreamReader;
import java.io.UnsupportedEncodingException;
import java.lang.reflect.Field;
import java.lang.reflect.Member;
import java.lang.reflect.Method;
import java.net.HttpURLConnection;
import java.net.URL;
import java.net.URLEncoder;
import java.text.SimpleDateFormat;
import java.util.Arrays;
import java.util.Date;
import java.util.HashMap;
import java.util.Map;
import java.util.SimpleTimeZone;
import java.util.UUID;

/* loaded from: classes2.dex */
public class SecurityUtil {
    private static final int MAX_TIME_OUT = 20;
    public static final int NET_EXCEPTION_CODE = -1;
    public static Field artMethodField;

    private static int dw(String str, String str2) {
        return -1;
    }

    public static String spr(String str, Map<String, String> map, Map<String, String> map2) {
        HashMap map3 = new HashMap();
        map3.put("TimestampKeep", fd(new Date()));
        map3.put("SignatureNonce", UUID.randomUUID().toString());
        if (map2 != null) {
            map2.remove(RequestParameters.SIGNATURE);
            for (Map.Entry<String, String> entry : map2.entrySet()) {
                String key = entry.getKey();
                String value = entry.getValue();
                if (!TextUtils.isEmpty(key) && !TextUtils.isEmpty(value)) {
                    map3.put(key, value);
                }
            }
            String str2 = map2.get(e.g);
            if (str2 != null && !str2.isEmpty() && str2.equals("2020-04-25")) {
                map3.put(RtspHeaders.TIMESTAMP, fd(new Date()));
            }
        }
        try {
            map3.put(RequestParameters.SIGNATURE, cs(map3, "UTF-8"));
        } catch (Throwable unused) {
            map3.put(RequestParameters.SIGNATURE, "null");
        }
        return httpPost(str, map, map3);
    }

    private static String fd(Date date) {
        SimpleDateFormat simpleDateFormat = new SimpleDateFormat("yyyy-MM-dd'T'HH:mm:ss'Z'");
        simpleDateFormat.setTimeZone(new SimpleTimeZone(0, "GMT"));
        return simpleDateFormat.format(date);
    }

    public static String cs(Map<String, String> map, String str) throws Exception {
        String[] strArr = (String[]) map.keySet().toArray(new String[0]);
        Arrays.sort(strArr);
        StringBuilder sb = new StringBuilder();
        boolean z = true;
        for (String str2 : strArr) {
            if (z) {
                z = false;
            } else {
                sb.append(a.p);
            }
            sb.append(encode(str2, str)).append("=").append(encode(map.get(str2), str));
        }
        StringBuilder sb2 = new StringBuilder("POST&");
        sb2.append(encode("/", str)).append(a.p);
        sb2.append(encode(sb.toString(), str));
        return FaceSecDevice.gsRaw(sb2.toString());
    }

    private static String encode(String str, String str2) throws UnsupportedEncodingException {
        if (str == null) {
            return null;
        }
        return URLEncoder.encode(str, str2).replace("+", "%20").replace("*", "%2A").replace("%7E", "~");
    }

    /* JADX WARN: Multi-variable type inference failed */
    /* JADX WARN: Removed duplicated region for block: B:34:0x011c A[PHI: r7 r8
  0x011c: PHI (r7v5 ??) = (r7v4 ??), (r7v7 ??) binds: [B:51:0x0159, B:33:0x011a] A[DONT_GENERATE, DONT_INLINE]
  0x011c: PHI (r8v12 java.lang.String) = (r8v10 java.lang.String), (r8v24 java.lang.String) binds: [B:51:0x0159, B:33:0x011a] A[DONT_GENERATE, DONT_INLINE]] */
    /* JADX WARN: Type inference failed for: r7v0, types: [java.lang.String] */
    /* JADX WARN: Type inference failed for: r7v1 */
    /* JADX WARN: Type inference failed for: r7v2 */
    /* JADX WARN: Type inference failed for: r7v3, types: [java.net.HttpURLConnection] */
    /* JADX WARN: Type inference failed for: r7v4 */
    /* JADX WARN: Type inference failed for: r7v5, types: [java.net.HttpURLConnection] */
    /* JADX WARN: Type inference failed for: r7v7, types: [java.net.HttpURLConnection] */
    /*
        Code decompiled incorrectly, please refer to instructions dump.
    */
    protected static String httpPost(String str, Map<String, String> map, Map<String, String> map2) throws Throwable {
        String str2;
        int responseCode;
        BufferedReader bufferedReader = null;
        try {
            try {
                str = (HttpURLConnection) new URL(str).openConnection();
                try {
                    str.setRequestMethod(BaseRequest.METHOD_POST);
                    boolean z = true;
                    str.setDoOutput(true);
                    str.setConnectTimeout(20000);
                    str.setReadTimeout(20000);
                    for (Map.Entry<String, String> entry : map.entrySet()) {
                        str.setRequestProperty(entry.getKey(), entry.getValue());
                    }
                    StringBuilder sb = new StringBuilder();
                    for (Map.Entry<String, String> entry2 : map2.entrySet()) {
                        if (z) {
                            z = false;
                        } else {
                            sb.append(a.p);
                        }
                        sb.append(encode(entry2.getKey(), "UTF-8")).append("=").append(encode(entry2.getValue(), "UTF-8"));
                    }
                    DataOutputStream dataOutputStream = new DataOutputStream(str.getOutputStream());
                    dataOutputStream.write(sb.toString().getBytes());
                    dataOutputStream.flush();
                    dataOutputStream.close();
                    responseCode = str.getResponseCode();
                } catch (Exception e) {
                    e = e;
                }
            } catch (Throwable th) {
                th = th;
            }
        } catch (Exception e2) {
            e = e2;
            str = 0;
        } catch (Throwable th2) {
            th = th2;
            str = 0;
        }
        if (responseCode != 200) {
            String str3 = responseCode + "#" + Base64.encodeToString("net error".getBytes(), 2);
            if (str != 0) {
                str.disconnect();
            }
            return str3;
        }
        InputStream inputStream = str.getInputStream();
        BufferedReader bufferedReader2 = new BufferedReader(new InputStreamReader(inputStream));
        try {
            StringBuilder sb2 = new StringBuilder();
            while (true) {
                String line = bufferedReader2.readLine();
                if (line == null) {
                    break;
                }
                sb2.append(line);
            }
            str2 = responseCode + "#" + Base64.encodeToString(sb2.toString().getBytes(), 2);
            inputStream.close();
            try {
                bufferedReader2.close();
            } catch (IOException e3) {
                e3.printStackTrace();
            }
        } catch (Exception e4) {
            e = e4;
            bufferedReader = bufferedReader2;
            e.printStackTrace();
            str2 = "-1#" + Base64.encodeToString(e.getMessage().getBytes(), 2);
            if (bufferedReader != null) {
                try {
                    bufferedReader.close();
                } catch (IOException e5) {
                    e5.printStackTrace();
                }
            }
            if (str != 0) {
            }
            return str2;
        } catch (Throwable th3) {
            th = th3;
            bufferedReader = bufferedReader2;
            if (bufferedReader != null) {
                try {
                    bufferedReader.close();
                } catch (IOException e6) {
                    e6.printStackTrace();
                }
            }
            if (str != 0) {
                str.disconnect();
                throw th;
            }
            throw th;
        }
        if (str != 0) {
            str.disconnect();
        }
        return str2;
    }

    public static String gsi(String str) {
        if (str == null || str.isEmpty()) {
            return "";
        }
        String string = UUID.randomUUID().toString();
        if (string.isEmpty()) {
            return "";
        }
        String str2 = String.format("%s-%s-%d-%s", str, "h", Long.valueOf(System.currentTimeMillis()), string.replace("-", ""));
        String strSubstring = str2.substring(0, str2.length() - 4);
        StringBuilder sb = new StringBuilder();
        sb.append(strSubstring).append("7849478494");
        int iAbs = Math.abs(sb.toString().hashCode());
        String strValueOf = String.valueOf(iAbs);
        if (strValueOf.length() > 4) {
            strValueOf = strValueOf.substring(strValueOf.length() - 4);
        } else if (strValueOf.length() < 4) {
            strValueOf = String.format("%4d", Integer.valueOf(iAbs));
        }
        return strSubstring + strValueOf;
    }

    public static void utilInit() {
        try {
            artMethodField = getField(Method.class, "artMethod");
        } catch (Exception unused) {
        }
    }

    public static Field getField(Class cls, String str) throws NoSuchFieldException {
        while (cls != null && cls != Object.class) {
            try {
                Field declaredField = cls.getDeclaredField(str);
                declaredField.setAccessible(true);
                return declaredField;
            } catch (Exception unused) {
                cls = cls.getSuperclass();
            }
        }
        return null;
    }

    public static long getArtMethod(Member member) {
        Field field = artMethodField;
        if (field == null) {
            return 0L;
        }
        try {
            return ((Long) field.get(member)).longValue();
        } catch (IllegalAccessException unused) {
            return 0L;
        }
    }
}
