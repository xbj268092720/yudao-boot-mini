package io.rong.imlib;

import androidx.exifinterface.media.ExifInterface;
import io.rong.common.rlog.RLog;
import java.security.MessageDigest;
import java.security.NoSuchAlgorithmException;

/* loaded from: classes2.dex */
public class MD5 {
    private static final String TAG = "MD5";
    private static final String[] strDigits = {"0", "1", "2", ExifInterface.GPS_MEASUREMENT_3D, "4", "5", "6", "7", "8", "9", ExifInterface.GPS_MEASUREMENT_IN_PROGRESS, "B", "C", "D", ExifInterface.LONGITUDE_EAST, "F"};

    private static String byteToArrayString(byte b) {
        int i = b;
        if (b < 0) {
            i = b + 256;
        }
        int i2 = i / 16;
        StringBuilder sb = new StringBuilder();
        String[] strArr = strDigits;
        return sb.append(strArr[i2]).append(strArr[i % 16]).toString();
    }

    private static String byteToString(byte[] bByte) {
        StringBuffer stringBuffer = new StringBuffer();
        for (byte b : bByte) {
            stringBuffer.append(byteToArrayString(b));
        }
        return stringBuffer.toString();
    }

    public static String encrypt(String str) {
        try {
            return byteToString(MessageDigest.getInstance(TAG).digest(str.getBytes()));
        } catch (NoSuchAlgorithmException e) {
            RLog.e(TAG, "encrypt", e);
            return str;
        }
    }

    public static String encrypt(String str, boolean lowerCase) {
        try {
            String strByteToString = byteToString(MessageDigest.getInstance(TAG).digest(str.getBytes()));
            return lowerCase ? strByteToString.toLowerCase() : strByteToString;
        } catch (NoSuchAlgorithmException e) {
            RLog.e(TAG, "encrypt", e);
            return str;
        }
    }
}
