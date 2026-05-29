package io.rong.imlib.common;

import android.content.Context;
import android.content.pm.PackageInfo;
import android.content.pm.PackageManager;
import android.content.pm.Signature;
import java.nio.charset.StandardCharsets;
import java.security.MessageDigest;
import java.security.NoSuchAlgorithmException;

/* loaded from: classes2.dex */
public class SignatureUtils {
    private static final char[] HEX_DIGITS = {'0', '1', '2', '3', '4', '5', '6', '7', '8', '9', 'A', 'B', 'C', 'D', 'E', 'F'};
    private static String appSignatureSHA1;

    public static String getAppSignatureSHA1(Context context, String packageName) throws PackageManager.NameNotFoundException {
        Signature[] appSignature = getAppSignature(context, packageName);
        if (appSignature == null || appSignature.length <= 0) {
            return null;
        }
        return encryptSHA1ToString(appSignature[0].toByteArray()).replaceAll("(?<=[0-9A-F]{2})[0-9A-F]{2}", ":$0");
    }

    public static String getAppSignatureSHA1(Context context) {
        if (appSignatureSHA1 == null) {
            appSignatureSHA1 = getAppSignatureSHA1(context, context.getPackageName());
        }
        return appSignatureSHA1;
    }

    public static String getAppSignatureSHA1NoSign(Context context) throws PackageManager.NameNotFoundException {
        Signature[] appSignature = getAppSignature(context, context.getPackageName());
        if (appSignature == null || appSignature.length <= 0) {
            return null;
        }
        return encryptSHA1ToString(appSignature[0].toByteArray());
    }

    public static Signature[] getAppSignature(Context context, String packageName) throws PackageManager.NameNotFoundException {
        if (isNullString(packageName)) {
            return new Signature[0];
        }
        try {
            PackageInfo packageInfo = context.getPackageManager().getPackageInfo(packageName, 64);
            if (packageInfo == null) {
                return null;
            }
            return packageInfo.signatures;
        } catch (PackageManager.NameNotFoundException e) {
            e.printStackTrace();
            return new Signature[0];
        }
    }

    public static boolean isNullString(String str) {
        return str == null || str.length() == 0 || "null".equals(str);
    }

    public static String encryptSHA1ToString(byte[] data) {
        return bytes2HexString(encryptSHA1(data));
    }

    public static String bytes2HexString(byte[] bytes) {
        char[] cArr = new char[bytes.length << 1];
        int i = 0;
        for (byte b : bytes) {
            int i2 = i + 1;
            char[] cArr2 = HEX_DIGITS;
            cArr[i] = cArr2[(b >>> 4) & 15];
            i = i2 + 1;
            cArr[i2] = cArr2[b & 15];
        }
        return new String(cArr);
    }

    public static byte[] encryptSHA1(byte[] data) {
        return encryptAlgorithm(data, "SHA-1");
    }

    private static byte[] encryptAlgorithm(byte[] data, String algorithm) throws NoSuchAlgorithmException {
        try {
            MessageDigest messageDigest = MessageDigest.getInstance(algorithm);
            messageDigest.update(data);
            return messageDigest.digest();
        } catch (NoSuchAlgorithmException e) {
            e.printStackTrace();
            return new byte[0];
        }
    }

    public static char[] encodeHex(byte[] data) {
        char[] cArr = new char[data.length << 1];
        int i = 0;
        for (byte b : data) {
            int i2 = i + 1;
            char[] cArr2 = HEX_DIGITS;
            cArr[i] = cArr2[(b & 240) >>> 4];
            i = i2 + 1;
            cArr[i2] = cArr2[b & 15];
        }
        return cArr;
    }

    public static String hexSHA1(String value) throws NoSuchAlgorithmException {
        try {
            MessageDigest messageDigest = MessageDigest.getInstance("SHA-1");
            messageDigest.update(value.getBytes(StandardCharsets.UTF_8));
            return bytes2HexString(messageDigest.digest());
        } catch (Exception e) {
            throw new RuntimeException(e);
        }
    }
}
