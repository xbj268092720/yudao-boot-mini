package com.dtf.face.utils;

import com.alibaba.sdk.android.oss.common.RequestParameters;
import com.alipay.sdk.m.n.a;
import com.dtf.face.ToygerConfig;
import com.dtf.face.log.RecordService;
import io.rong.imlib.filetransfer.download.BaseRequest;
import io.rong.imlib.navigation.NavigationConstant;
import io.rong.push.common.PushConst;
import java.io.BufferedReader;
import java.io.InputStream;
import java.io.InputStreamReader;
import java.io.OutputStream;
import java.net.HttpURLConnection;
import java.net.URI;
import java.net.URL;
import java.net.URLEncoder;
import java.security.InvalidKeyException;
import java.security.NoSuchAlgorithmException;
import java.util.Calendar;
import java.util.Date;
import java.util.LinkedHashMap;
import java.util.List;
import java.util.Map;
import javax.crypto.Mac;
import javax.crypto.spec.SecretKeySpec;

/* loaded from: classes.dex */
public class OSSUploadUtils {

    public static class OssInteralCB {
        public String presignedUrl;
        public boolean success = false;
        public String errMsg = "";
    }

    public static String buildCanonicalHost(URI uri, String str) {
        String host = uri.getHost();
        StringBuffer stringBuffer = new StringBuffer();
        stringBuffer.append(str).append(".").append(host);
        return stringBuffer.toString();
    }

    public static String canonicalString(String str, String str2, String str3, String str4) {
        return "PUT\n\n\n" + str3 + "\n/" + str + "/" + str2 + "?security-token=" + str4;
    }

    public static String computeSignature(String str, String str2) throws NoSuchAlgorithmException, InvalidKeyException {
        SecretKeySpec secretKeySpec = new SecretKeySpec(str.getBytes("UTF-8"), "HmacSHA1");
        Mac mac = Mac.getInstance("HmacSHA1");
        mac.init(secretKeySpec);
        return MiscUtil.base64Encode(mac.doFinal(str2.getBytes("UTF-8")));
    }

    public static URI determineFinalEndpoint(URI uri, String str) {
        StringBuilder sb = new StringBuilder();
        sb.append(String.format("%s://", uri.getScheme()));
        sb.append(buildCanonicalHost(uri, str));
        sb.append(uri.getPort() != -1 ? String.format(":%s", Integer.valueOf(uri.getPort())) : "");
        sb.append(uri.getPath());
        return new URI(sb.toString());
    }

    public static String generatePresignedUrl(String str, String str2, String str3, String str4, String str5, String str6, Date date) throws NoSuchAlgorithmException, InvalidKeyException {
        long ossExpires = ToygerConfig.getInstance().getOssExpires();
        String strValueOf = ossExpires > 0 ? String.valueOf(ossExpires) : String.valueOf(date.getTime() / 1000);
        String strComputeSignature = computeSignature(str2, canonicalString(str5, str6, strValueOf, str3));
        LinkedHashMap linkedHashMap = new LinkedHashMap();
        linkedHashMap.put("Expires", strValueOf);
        linkedHashMap.put(RequestParameters.OSS_ACCESS_KEY_ID, str);
        linkedHashMap.put(RequestParameters.SIGNATURE, strComputeSignature);
        linkedHashMap.put(RequestParameters.SECURITY_TOKEN, str3);
        String strParamToQueryString = paramToQueryString(linkedHashMap, "utf-8");
        String string = determineFinalEndpoint(new URI(str4), str5).toString();
        if (!string.endsWith("/")) {
            string = string + "/";
        }
        return string + str6 + NavigationConstant.NAVI_QUERY_SYMBOL + strParamToQueryString;
    }

    /* JADX WARN: Removed duplicated region for block: B:33:0x00e7  */
    /* JADX WARN: Removed duplicated region for block: B:34:0x00e9  */
    /* JADX WARN: Removed duplicated region for block: B:37:0x00f9  */
    /* JADX WARN: Removed duplicated region for block: B:38:0x00fc  */
    /*
        Code decompiled incorrectly, please refer to instructions dump.
    */
    public static OssInteralCB ossUploadFile(String str, String str2, String str3, String str4, String str5, String str6, byte[] bArr) {
        String string;
        Exception exc;
        String str7;
        String strGeneratePresignedUrl;
        int responseCode;
        HttpURLConnection httpURLConnection;
        string = "";
        String strTrim = str.trim();
        if (!strTrim.toLowerCase().startsWith(a.s)) {
            strTrim = "https://" + strTrim;
        }
        long jCurrentTimeMillis = System.currentTimeMillis();
        OssInteralCB ossInteralCB = new OssInteralCB();
        if (bArr == null) {
            ossInteralCB.success = false;
            ossInteralCB.errMsg = "OSSFile Empty";
            return ossInteralCB;
        }
        Calendar calendar = Calendar.getInstance();
        calendar.add(12, 15);
        Date time = calendar.getTime();
        StringBuilder sb = new StringBuilder();
        int i = -1;
        try {
            strGeneratePresignedUrl = generatePresignedUrl(str2, str3, str4, strTrim, str5, str6, time);
            try {
                ossInteralCB.presignedUrl = strGeneratePresignedUrl;
                httpURLConnection = (HttpURLConnection) new URL(strGeneratePresignedUrl).openConnection();
                httpURLConnection.setReadTimeout(15000);
                httpURLConnection.setConnectTimeout(15000);
                httpURLConnection.setRequestMethod(BaseRequest.METHOD_PUT);
                httpURLConnection.setDoOutput(true);
                httpURLConnection.setRequestProperty("Content-Type", "");
                OutputStream outputStream = httpURLConnection.getOutputStream();
                outputStream.write(bArr);
                outputStream.flush();
                outputStream.close();
                responseCode = httpURLConnection.getResponseCode();
            } catch (Exception e) {
                e = e;
            }
            try {
                InputStream inputStream = responseCode == 200 ? httpURLConnection.getInputStream() : httpURLConnection.getErrorStream();
                BufferedReader bufferedReader = new BufferedReader(new InputStreamReader(inputStream));
                while (true) {
                    String line = bufferedReader.readLine();
                    if (line == null) {
                        break;
                    }
                    sb.append(line);
                }
                Map<String, List<String>> headerFields = httpURLConnection.getHeaderFields();
                string = headerFields != null ? headerFields.toString() : "";
                bufferedReader.close();
                inputStream.close();
                httpURLConnection.disconnect();
            } catch (Exception e2) {
                e = e2;
                i = responseCode;
                exc = e;
                str7 = string;
                string = strGeneratePresignedUrl;
                sb.append(RecordService.getStackTraceString(exc));
                strGeneratePresignedUrl = string;
                responseCode = i;
                string = str7;
                String string2 = sb.toString();
                ossInteralCB.success = responseCode != 200;
                ossInteralCB.errMsg = string2;
                RecordService.getInstance().recordEvent(2, responseCode != 200 ? "ossHttpUploadSuccess" : "ossHttpUploadFileError", "presignedUrl", strGeneratePresignedUrl, "endPoint", strTrim, "bucketName", str5, "fileName", str6, "code", String.valueOf(responseCode), PushConst.MESSAGE, string2, "headerFields", string, "uploadCost", String.valueOf(System.currentTimeMillis() - jCurrentTimeMillis));
                return ossInteralCB;
            }
        } catch (Exception e3) {
            exc = e3;
            str7 = "";
        }
        String string22 = sb.toString();
        ossInteralCB.success = responseCode != 200;
        ossInteralCB.errMsg = string22;
        RecordService.getInstance().recordEvent(2, responseCode != 200 ? "ossHttpUploadSuccess" : "ossHttpUploadFileError", "presignedUrl", strGeneratePresignedUrl, "endPoint", strTrim, "bucketName", str5, "fileName", str6, "code", String.valueOf(responseCode), PushConst.MESSAGE, string22, "headerFields", string, "uploadCost", String.valueOf(System.currentTimeMillis() - jCurrentTimeMillis));
        return ossInteralCB;
    }

    public static String paramToQueryString(Map<String, String> map, String str) {
        if (map == null || map.isEmpty()) {
            return null;
        }
        StringBuilder sb = new StringBuilder();
        boolean z = true;
        for (Map.Entry<String, String> entry : map.entrySet()) {
            String key = entry.getKey();
            String value = entry.getValue();
            if (!z) {
                sb.append(com.alipay.sdk.m.w.a.p);
            }
            sb.append(urlEncode(key, str));
            if (value != null) {
                sb.append("=").append(urlEncode(value, str));
            }
            z = false;
        }
        return sb.toString();
    }

    public static String urlEncode(String str, String str2) {
        return str == null ? "" : URLEncoder.encode(str, str2).replace("+", "%20").replace("*", "%2A").replace("~", "%7E").replace("/", "%2F");
    }
}
