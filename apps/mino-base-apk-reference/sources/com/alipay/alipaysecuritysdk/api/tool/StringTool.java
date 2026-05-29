package com.alipay.alipaysecuritysdk.api.tool;

import androidx.media3.exoplayer.rtsp.SessionDescription;
import com.alibaba.sdk.android.oss.signer.SignParameters;
import com.alipay.alipaysecuritysdk.api.service.LogService;
import com.alipay.alipaysecuritysdk.api.service.ServiceManager;
import com.google.common.primitives.UnsignedBytes;

/* loaded from: classes.dex */
public class StringTool {
    private static final LogService LOGGER = (LogService) ServiceManager.getService(ServiceManager.DEFAULT_APP_NAME, ServiceManager.TYPE_SERVICE_LOG);

    public static String byteToMac(byte[] bArr) {
        if (bArr == null) {
            return "";
        }
        StringBuilder sb = new StringBuilder();
        for (byte b : bArr) {
            sb.append(String.format("%02X:", Integer.valueOf(b & UnsignedBytes.MAX_VALUE)));
        }
        if (sb.length() > 0) {
            sb.deleteCharAt(sb.length() - 1);
        }
        return sb.toString();
    }

    public static byte[] data2byte(String str) {
        if (str == null) {
            return null;
        }
        String[] strArrSplit = str.split(":");
        if (strArrSplit.length != 2) {
            return null;
        }
        String item = getItem(strArrSplit, 0);
        String item2 = getItem(strArrSplit, 1);
        int length = item2.length();
        int i = length % 8;
        int i2 = (length / 8) + 1 + (i == 0 ? 0 : 1);
        byte[] bArr = new byte[i2];
        for (int i3 = 0; i3 < i2; i3++) {
            bArr[i3] = 0;
        }
        if (parseInt(item, -1) == -1) {
            return null;
        }
        bArr[0] = (byte) (i | 0);
        for (int i4 = 0; i4 < length; i4++) {
            int i5 = (i4 / 8) + 1;
            int i6 = bArr[i5];
            if ('1' == item2.charAt(i4)) {
                i6 |= 1 << (7 - (i4 % 8));
            }
            bArr[i5] = (byte) i6;
        }
        return bArr;
    }

    public static boolean equals(String str, String str2) {
        return str == null ? str2 == null : str.equals(str2);
    }

    public static boolean equalsIgnoreCase(String str, String str2) {
        return str == null ? str2 == null : str.equalsIgnoreCase(str2);
    }

    public static String getItem(String[] strArr, int i) {
        return (strArr == null || strArr.length <= i) ? "" : strArr[i];
    }

    public static String getNonNullString(String str) {
        return str == null ? "" : str;
    }

    public static String getStackString(Throwable th) {
        if (th == null) {
            return "";
        }
        StringBuffer stringBuffer = new StringBuffer();
        for (StackTraceElement stackTraceElement : th.getStackTrace()) {
            stringBuffer.append(stackTraceElement.toString() + SignParameters.NEW_LINE);
        }
        return stringBuffer.toString();
    }

    public static boolean isBlank(String str) {
        if (str != null) {
            try {
                int length = str.length();
                if (length != 0) {
                    for (int i = 0; i < length; i++) {
                        if (!Character.isWhitespace(str.charAt(i))) {
                            return false;
                        }
                    }
                }
            } catch (Throwable th) {
                LOGGER.e(SessionDescription.ATTR_TOOL, th);
            }
        }
        return true;
    }

    public static boolean isNotBlank(String str) {
        return !isBlank(str);
    }

    public static boolean isPrint(String str) {
        if (str != null) {
            byte[] bytes = str.getBytes();
            int length = bytes.length;
            for (int i = 0; i < length; i++) {
                byte b = bytes[i];
                if ((b >= 0 && b <= 31) || b >= Byte.MAX_VALUE) {
                    return false;
                }
            }
        }
        return true;
    }

    public static boolean isZero(String str) {
        int length;
        if (str != null && (length = str.length()) != 0) {
            for (int i = 0; i < length; i++) {
                if (!Character.isWhitespace(str.charAt(i)) && str.charAt(i) != '0') {
                    return false;
                }
            }
        }
        return true;
    }

    public static byte[] mac2byte(String str) {
        int i;
        if (str == null) {
            return null;
        }
        String upperCase = str.toUpperCase();
        byte[] bArr = new byte[6];
        int i2 = 0;
        for (int i3 = 0; i3 < upperCase.length(); i3++) {
            char cCharAt = upperCase.charAt(i3);
            if (cCharAt != ':' && cCharAt != '-') {
                int iIndexOf = "0123456789ABCDEF".indexOf(cCharAt);
                if (iIndexOf < 0 || (i = i2 / 2) >= 6) {
                    return null;
                }
                bArr[i] = (byte) (((byte) (iIndexOf & 255)) | (bArr[i] << 4));
                i2++;
            }
        }
        return bArr;
    }

    public static int parseInt(String str, int i) {
        if (str == null) {
            return i;
        }
        try {
            return Integer.parseInt(str);
        } catch (NumberFormatException unused) {
            return i;
        }
    }

    public static long parseLong(String str, long j) {
        if (str == null) {
            return j;
        }
        try {
            return Long.parseLong(str);
        } catch (NumberFormatException unused) {
            return j;
        }
    }
}
