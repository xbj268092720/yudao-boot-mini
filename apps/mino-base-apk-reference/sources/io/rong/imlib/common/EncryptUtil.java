package io.rong.imlib.common;

import android.content.Context;
import android.content.pm.PackageManager;
import android.provider.Settings;
import android.text.TextUtils;
import android.util.Base64;
import com.google.common.primitives.UnsignedBytes;
import io.rong.common.rlog.RLog;
import java.security.MessageDigest;
import java.security.NoSuchAlgorithmException;
import javax.crypto.Cipher;
import javax.crypto.spec.IvParameterSpec;
import javax.crypto.spec.SecretKeySpec;

/* loaded from: classes2.dex */
public class EncryptUtil {
    private static final String ENCRYPT_MODE_CBC = "AES/CBC/PKCS5Padding";
    private static final String TAG = "EncryptUtil";
    private static EncryptUtil instance;
    private String key;

    private EncryptUtil(Context context) throws PackageManager.NameNotFoundException, NoSuchAlgorithmException {
        String appSignatureSHA1NoSign = SignatureUtils.getAppSignatureSHA1NoSign(context);
        String strSha = sha((TextUtils.isEmpty(appSignatureSHA1NoSign) || appSignatureSHA1NoSign.length() < 16) ? getAndroidId(context) + "Q1A2Z3W4S5X6E7D8" : appSignatureSHA1NoSign);
        if (strSha != null) {
            this.key = strSha.substring(0, 16);
        } else {
            RLog.e(TAG, "sha is null");
        }
    }

    public static synchronized EncryptUtil getInstance(Context context) {
        if (instance == null) {
            instance = new EncryptUtil(context);
        }
        return instance;
    }

    private String getAndroidId(Context context) {
        return Settings.Secure.getString(context.getContentResolver(), "android_id");
    }

    private String sha(String strText) throws NoSuchAlgorithmException {
        if (strText != null && strText.length() > 0) {
            try {
                MessageDigest messageDigest = MessageDigest.getInstance("SHA-256");
                messageDigest.update(strText.getBytes());
                byte[] bArrDigest = messageDigest.digest();
                StringBuilder sb = new StringBuilder();
                for (byte b : bArrDigest) {
                    String hexString = Integer.toHexString(b & UnsignedBytes.MAX_VALUE);
                    if (hexString.length() == 1) {
                        sb.append('0');
                    }
                    sb.append(hexString);
                }
                return sb.toString();
            } catch (NoSuchAlgorithmException e) {
                RLog.e(TAG, "SHA", e);
            }
        }
        return null;
    }

    public String encrypt(String plainText) {
        if (plainText == null) {
            return null;
        }
        String str = this.key;
        if (str == null) {
            RLog.e(TAG, "encrypt key is null");
            return null;
        }
        try {
            return Base64.encodeToString(initCipher(str, 1).doFinal(plainText.getBytes()), 2);
        } catch (Exception e) {
            RLog.e(TAG, "encrypt warning:" + e.getMessage());
            return null;
        }
    }

    public String decrypt(String cipherText) {
        if (cipherText == null) {
            return null;
        }
        if (this.key == null) {
            RLog.e(TAG, "decrypt key is null");
            return null;
        }
        try {
            return new String(initCipher(this.key, 2).doFinal(Base64.decode(cipherText, 2)));
        } catch (Exception e) {
            RLog.i(TAG, "decrypt warning:" + e.getMessage());
            return null;
        }
    }

    public String encrypt(String key, String content) {
        if (content == null) {
            return null;
        }
        if (key == null) {
            RLog.e(TAG, "key is null");
            return null;
        }
        try {
            return Base64.encodeToString(initCipher(key, 1).doFinal(content.getBytes()), 2);
        } catch (Exception e) {
            RLog.e(TAG, "encrypt", e);
            return null;
        }
    }

    private Cipher initCipher(String key, int mode) throws Exception {
        Cipher cipher = Cipher.getInstance(ENCRYPT_MODE_CBC);
        cipher.init(mode, new SecretKeySpec(key.getBytes(), "AES"), new IvParameterSpec(key.getBytes()));
        return cipher;
    }
}
