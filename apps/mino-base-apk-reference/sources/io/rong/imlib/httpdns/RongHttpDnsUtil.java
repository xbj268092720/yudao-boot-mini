package io.rong.imlib.httpdns;

import android.content.SharedPreferences;
import android.security.keystore.KeyGenParameterSpec;
import android.text.TextUtils;
import android.util.Base64;
import com.google.common.primitives.UnsignedBytes;
import io.rong.common.rlog.RLog;
import io.rong.imlib.RongRuntimeException;
import io.rong.imlib.common.SharedPreferencesUtils;
import java.io.IOException;
import java.nio.charset.StandardCharsets;
import java.security.InvalidAlgorithmParameterException;
import java.security.InvalidKeyException;
import java.security.Key;
import java.security.KeyStore;
import java.security.KeyStoreException;
import java.security.MessageDigest;
import java.security.NoSuchAlgorithmException;
import java.security.NoSuchProviderException;
import java.security.SecureRandom;
import java.security.cert.CertificateException;
import java.security.spec.InvalidKeySpecException;
import java.util.regex.Pattern;
import javax.crypto.BadPaddingException;
import javax.crypto.Cipher;
import javax.crypto.IllegalBlockSizeException;
import javax.crypto.KeyGenerator;
import javax.crypto.NoSuchPaddingException;
import javax.crypto.SecretKey;
import javax.crypto.SecretKeyFactory;
import javax.crypto.spec.DESKeySpec;
import javax.crypto.spec.GCMParameterSpec;
import javax.crypto.spec.IvParameterSpec;
import javax.crypto.spec.SecretKeySpec;

/* loaded from: classes.dex */
final class RongHttpDnsUtil {
    private static final String AES_ALGORITHM = "AES";
    private static final int AES_GCM_IV_LENGTH = 12;
    private static final String AES_GCM_TRANSFORMATION = "AES/GCM/NoPadding";
    private static final String AES_IV_CACHED_KEY = "aes_iv_parameter_spec";
    private static final int AES_IV_LENGTH = 16;
    private static final String AES_IV_ORIGINAL_VALUE = "0102030405060708ऊ0b0c0d0e0f10";
    private static final String AES_KEYSTORE_ALIAS = "RongHttpDnsAESKey";
    private static final int AES_KEY_LENGTH = 256;
    private static final String AES_SECRET_KEY_CACHED_KEY = "aes_secret_key";
    private static final String AES_TRANSFORMATION = "AES/CBC/PKCS5Padding";
    private static final String ANDROID_KEYSTORE = "AndroidKeyStore";
    private static final String DES_ALGORITHM = "DES";
    private static final String DES_IV_ORIGINAL_VALUE = "01020304";
    private static final String DES_TRANSFORMATION = "DES/CBC/PKCS5Padding";
    private static final String ENCRYPTION_SP_NAME = "rc_encryption_info";
    private static final String HEX = "0123456789ABCDEF";
    private static final String IV_CACHED_KEY = "iv_parameter_spec";
    private static final String SECRET_KEY_CACHED_KEY = "secret_key";
    private static final String SHA1PRNG = "SHA1PRNG";
    private static final String TAG = "RongHttpDnsUtil";
    private static final String IPV4_PATTERN = "^((0|1\\d?\\d?|2[0-4]?\\d?|25[0-5]?|[3-9]\\d?)\\.){3}(0|1\\d?\\d?|2[0-4]?\\d?|25[0-5]?|[3-9]\\d?)$";
    private static final Pattern ipv4Pattern = Pattern.compile(IPV4_PATTERN);

    private RongHttpDnsUtil() {
    }

    private static SharedPreferences getSharedPreferences() {
        return SharedPreferencesHolder.INSTANCE;
    }

    static boolean validateIpv4(final String ip) {
        if (ip == null || ip.isEmpty()) {
            return false;
        }
        return ipv4Pattern.matcher(ip).matches();
    }

    static boolean validateIpv6(String ip) {
        if (ip == null || ip.isEmpty()) {
            return false;
        }
        String strReplaceAll = ip.replaceAll("[\\[\\]]", "");
        return isIPv6Std(strReplaceAll) || isIPV6Compress(strReplaceAll);
    }

    private static boolean isIPv6Std(String ip) {
        return Pattern.matches("^(?:[0-9a-fA-F]{1,4}:){7}[0-9a-fA-F]{1,4}$", ip);
    }

    private static boolean isIPV6Compress(String ip) {
        return Pattern.matches("^((?:[0-9A-Fa-f]{1,4}(?::[0-9A-Fa-f]{1,4})*)?)::((?:[0-9A-Fa-f]{1,4}(?::[0-9A-Fa-f]{1,4})*)?)$", ip);
    }

    static String md5(String content) {
        try {
            byte[] bArrDigest = MessageDigest.getInstance("MD5").digest(content.getBytes(StandardCharsets.UTF_8));
            StringBuilder sb = new StringBuilder(bArrDigest.length * 2);
            for (byte b : bArrDigest) {
                int i = b & UnsignedBytes.MAX_VALUE;
                if (i < 16) {
                    sb.append("0");
                }
                sb.append(Integer.toHexString(i));
            }
            return sb.toString();
        } catch (NoSuchAlgorithmException e) {
            RLog.e(TAG, "md5 NoSuchAlgorithmException", e);
            return null;
        }
    }

    private static String toHex(byte[] buf) {
        if (buf == null) {
            return "";
        }
        StringBuilder sb = new StringBuilder(buf.length * 2);
        for (byte b : buf) {
            appendHex(sb, b);
        }
        return sb.toString();
    }

    private static void appendHex(StringBuilder sb, byte b) {
        sb.append(HEX.charAt((b >> 4) & 15)).append(HEX.charAt(b & 15));
    }

    private static byte[] hexToBytes(String hex) {
        int length = hex.length();
        byte[] bArr = new byte[length / 2];
        for (int i = 0; i < length; i += 2) {
            bArr[i / 2] = (byte) ((Character.digit(hex.charAt(i), 16) << 4) + Character.digit(hex.charAt(i + 1), 16));
        }
        return bArr;
    }

    private static SecretKey getOrCreateKeystoreAESKey() throws NoSuchAlgorithmException, IOException, KeyStoreException, CertificateException, NoSuchProviderException, InvalidAlgorithmParameterException {
        try {
            KeyStore keyStore = KeyStore.getInstance(ANDROID_KEYSTORE);
            keyStore.load(null);
            if (keyStore.containsAlias(AES_KEYSTORE_ALIAS)) {
                SecretKey secretKey = (SecretKey) keyStore.getKey(AES_KEYSTORE_ALIAS, null);
                RLog.i(TAG, "Keystore AES key loaded.");
                return secretKey;
            }
            KeyGenerator keyGenerator = KeyGenerator.getInstance(AES_ALGORITHM, ANDROID_KEYSTORE);
            keyGenerator.init(new KeyGenParameterSpec.Builder(AES_KEYSTORE_ALIAS, 3).setBlockModes("GCM").setEncryptionPaddings("NoPadding").setKeySize(256).build());
            SecretKey secretKeyGenerateKey = keyGenerator.generateKey();
            RLog.d(TAG, "Keystore AES key generated.");
            return secretKeyGenerateKey;
        } catch (Exception e) {
            RLog.e(TAG, "getOrCreateKeystoreAESKey error: " + e.getMessage(), e);
            return null;
        }
    }

    private static byte[] generateRandomIV() {
        try {
            try {
                byte[] bArr = new byte[16];
                SecureRandom.getInstance(SHA1PRNG).nextBytes(bArr);
                return bArr;
            } catch (Exception unused) {
                byte[] bArr2 = new byte[16];
                for (int i = 0; i < 16; i++) {
                    bArr2[i] = (byte) HEX.charAt(i % 16);
                }
                return bArr2;
            }
        } catch (NoSuchAlgorithmException unused2) {
            byte[] bArr3 = new byte[16];
            new SecureRandom().nextBytes(bArr3);
            return bArr3;
        }
    }

    /* JADX INFO: Access modifiers changed from: private */
    public static String generateAESKey() throws NoSuchAlgorithmException {
        try {
            KeyGenerator keyGenerator = KeyGenerator.getInstance(AES_ALGORITHM);
            keyGenerator.init(256);
            return toHex(((SecretKeySpec) keyGenerator.generateKey()).getEncoded());
        } catch (Exception e) {
            RLog.e(TAG, "generateAESKey Exception", e);
            return null;
        }
    }

    private static String encodeSecureAES(byte[] data) {
        try {
            SecretKey orCreateKeystoreAESKey = getOrCreateKeystoreAESKey();
            if (orCreateKeystoreAESKey == null) {
                return null;
            }
            return tryEncryptWithGCM(orCreateKeystoreAESKey, data);
        } catch (Exception e) {
            RLog.e(TAG, "encodeSecureAES error: " + e.getMessage(), e);
            return null;
        }
    }

    private static String tryEncryptWithGCM(SecretKey secretKey, byte[] data) throws BadPaddingException, NoSuchPaddingException, IllegalBlockSizeException, NoSuchAlgorithmException, InvalidKeyException {
        try {
            Cipher cipher = Cipher.getInstance("AES/GCM/NoPadding");
            cipher.init(1, secretKey);
            byte[] bArrDoFinal = cipher.doFinal(data);
            byte[] iv = cipher.getIV();
            if (iv == null) {
                return null;
            }
            byte[] bArr = new byte[iv.length + bArrDoFinal.length];
            System.arraycopy(iv, 0, bArr, 0, iv.length);
            System.arraycopy(bArrDoFinal, 0, bArr, iv.length, bArrDoFinal.length);
            return Base64.encodeToString(bArr, 0);
        } catch (Exception e) {
            RLog.e(TAG, "tryEncryptWithMode error: " + e.getMessage(), e);
            return null;
        }
    }

    private static String decodeSecureAES(byte[] encryptedDataWithIV) {
        SecretKey orCreateKeystoreAESKey;
        if (encryptedDataWithIV != null) {
            try {
                if (encryptedDataWithIV.length > 12 && (orCreateKeystoreAESKey = getOrCreateKeystoreAESKey()) != null) {
                    return tryDecryptWithGCM(orCreateKeystoreAESKey, encryptedDataWithIV);
                }
                return null;
            } catch (Exception e) {
                RLog.e(TAG, "decodeSecureAES error: " + e.getMessage(), e);
            }
        }
        return null;
    }

    private static String tryDecryptWithGCM(SecretKey secretKey, byte[] encryptedDataWithIV) throws NoSuchPaddingException, NoSuchAlgorithmException, InvalidKeyException, InvalidAlgorithmParameterException {
        try {
            if (encryptedDataWithIV.length <= 12) {
                return null;
            }
            byte[] bArr = new byte[12];
            int length = encryptedDataWithIV.length - 12;
            byte[] bArr2 = new byte[length];
            System.arraycopy(encryptedDataWithIV, 0, bArr, 0, 12);
            System.arraycopy(encryptedDataWithIV, 12, bArr2, 0, length);
            Cipher cipher = Cipher.getInstance("AES/GCM/NoPadding");
            cipher.init(2, secretKey, new GCMParameterSpec(128, bArr));
            return new String(cipher.doFinal(bArr2), StandardCharsets.UTF_8);
        } catch (Exception unused) {
            return null;
        }
    }

    private static Key getAESRawKey(String key) {
        try {
            return new SecretKeySpec(hexToBytes(key), AES_ALGORITHM);
        } catch (Exception e) {
            throw new RongRuntimeException(e.getMessage());
        }
    }

    private static String encodeAES(String key, String ivValue, byte[] data) throws NoSuchPaddingException, NoSuchAlgorithmException, InvalidKeyException, InvalidAlgorithmParameterException {
        try {
            Cipher cipher = Cipher.getInstance(AES_TRANSFORMATION);
            byte[] bArr = new byte[16];
            System.arraycopy(ivValue.getBytes(StandardCharsets.UTF_8), 0, bArr, 0, Math.min(ivValue.length(), 16));
            cipher.init(1, getAESRawKey(key), new IvParameterSpec(bArr));
            return Base64.encodeToString(cipher.doFinal(data), 0);
        } catch (Exception e) {
            RLog.e(TAG, "encodeAES error:" + e.getMessage());
            return null;
        }
    }

    private static String decodeAES(String key, String ivValue, byte[] data) throws NoSuchPaddingException, NoSuchAlgorithmException, InvalidKeyException, InvalidAlgorithmParameterException {
        try {
            Cipher cipher = Cipher.getInstance(AES_TRANSFORMATION);
            byte[] bArr = new byte[16];
            System.arraycopy(ivValue.getBytes(StandardCharsets.UTF_8), 0, bArr, 0, Math.min(ivValue.length(), 16));
            cipher.init(2, getAESRawKey(key), new IvParameterSpec(bArr));
            return new String(cipher.doFinal(data), StandardCharsets.UTF_8);
        } catch (Exception e) {
            RLog.e(TAG, "decodeAES error:" + e.getMessage());
            return null;
        }
    }

    /* JADX INFO: Access modifiers changed from: private */
    public static String generateDESKey() {
        try {
            byte[] bArr = new byte[20];
            SecureRandom.getInstance(SHA1PRNG).nextBytes(bArr);
            return toHex(bArr);
        } catch (Exception e) {
            RLog.e(TAG, "generateDESKey Exception", e);
            return null;
        }
    }

    private static Key getDESRawKey(String key) {
        try {
            return SecretKeyFactory.getInstance(DES_ALGORITHM).generateSecret(new DESKeySpec(key.getBytes()));
        } catch (InvalidKeyException | NoSuchAlgorithmException | InvalidKeySpecException e) {
            throw new RongRuntimeException(e.getMessage());
        }
    }

    private static String encodeDES(String key, String ivValue, byte[] data) throws NoSuchPaddingException, NoSuchAlgorithmException, InvalidKeyException, InvalidAlgorithmParameterException {
        try {
            Cipher cipher = Cipher.getInstance(DES_TRANSFORMATION);
            cipher.init(1, getDESRawKey(key), new IvParameterSpec(ivValue.getBytes()));
            return Base64.encodeToString(cipher.doFinal(data), 0);
        } catch (Exception e) {
            RLog.e(TAG, "encodeDES error:" + e.getMessage());
            return null;
        }
    }

    private static String decodeDES(String key, String ivValue, byte[] data) throws NoSuchPaddingException, NoSuchAlgorithmException, InvalidKeyException, InvalidAlgorithmParameterException {
        try {
            Cipher cipher = Cipher.getInstance(DES_TRANSFORMATION);
            cipher.init(2, getDESRawKey(key), new IvParameterSpec(ivValue.getBytes()));
            return new String(cipher.doFinal(data), StandardCharsets.UTF_8);
        } catch (Exception e) {
            RLog.e(TAG, "decodeDES error:" + e.getMessage());
            return null;
        }
    }

    static String encode(String data) {
        if (TextUtils.isEmpty(data)) {
            RLog.i(TAG, "encode return: encode data is empty!");
            return null;
        }
        try {
            byte[] bytes = data.getBytes(StandardCharsets.UTF_8);
            String strTryEncodeAES = tryEncodeAES(bytes);
            if (!TextUtils.isEmpty(strTryEncodeAES)) {
                return strTryEncodeAES;
            }
            String strTryEncodeDES = tryEncodeDES(bytes);
            if (!TextUtils.isEmpty(strTryEncodeDES)) {
                return strTryEncodeDES;
            }
            RLog.i(TAG, "encode return: all encryption methods have failed!");
            return null;
        } catch (Exception e) {
            RLog.e(TAG, "encode error:" + e.getMessage());
            return null;
        }
    }

    private static String tryEncodeAES(byte[] dataBytes) throws NoSuchAlgorithmException {
        try {
            String strEncodeSecureAES = encodeSecureAES(dataBytes);
            if (!TextUtils.isEmpty(strEncodeSecureAES)) {
                RLog.d(TAG, "tryEncodeAES: Keystore AES-GCM encryption successful.");
                return strEncodeSecureAES;
            }
        } catch (Exception e) {
            RLog.e(TAG, "tryEncodeAES: Keystore AES256 encryption failed: " + e.getMessage());
        }
        SharedPreferences sharedPreferences = getSharedPreferences();
        String string = sharedPreferences.getString(AES_SECRET_KEY_CACHED_KEY, "");
        String string2 = sharedPreferences.getString(AES_IV_CACHED_KEY, "");
        if (TextUtils.isEmpty(string) || TextUtils.isEmpty(string2)) {
            SharedPreferences.Editor editorEdit = sharedPreferences.edit();
            if (TextUtils.isEmpty(string)) {
                string = generateAESKey();
                editorEdit.putString(AES_SECRET_KEY_CACHED_KEY, string);
            }
            if (TextUtils.isEmpty(string2)) {
                editorEdit.putString(AES_IV_CACHED_KEY, AES_IV_ORIGINAL_VALUE);
                string2 = AES_IV_ORIGINAL_VALUE;
            }
            editorEdit.apply();
        }
        try {
            String strEncodeAES = encodeAES(string, string2, dataBytes);
            if (TextUtils.isEmpty(strEncodeAES)) {
                return null;
            }
            return strEncodeAES;
        } catch (Exception e2) {
            RLog.e(TAG, "encodeAES: AES encryption failed: " + e2.getMessage());
            return null;
        }
    }

    private static String tryEncodeDES(byte[] dataBytes) {
        SharedPreferences sharedPreferences = getSharedPreferences();
        String string = sharedPreferences.getString(SECRET_KEY_CACHED_KEY, "");
        String string2 = sharedPreferences.getString(IV_CACHED_KEY, "");
        if (TextUtils.isEmpty(string) || TextUtils.isEmpty(string2)) {
            RLog.d(TAG, "tryEncodeDES: the DES key or IV is empty. Skip DES encryption!");
            return null;
        }
        try {
            String strEncodeDES = encodeDES(string, string2, dataBytes);
            if (!TextUtils.isEmpty(strEncodeDES)) {
                RLog.d(TAG, "tryEncodeDES: DES encryption successful (fallback).");
                return strEncodeDES;
            }
        } catch (Exception e) {
            RLog.e(TAG, "tryEncodeDES: DES encryption failed: " + e.getMessage());
        }
        return null;
    }

    static String decode(String data) {
        if (data != null && !data.isEmpty()) {
            try {
                byte[] bArrDecode = Base64.decode(data, 0);
                String strTryDecodeAES = tryDecodeAES(bArrDecode);
                if (!TextUtils.isEmpty(strTryDecodeAES)) {
                    return strTryDecodeAES;
                }
                String strTryDecodeDES = tryDecodeDES(bArrDecode);
                if (!TextUtils.isEmpty(strTryDecodeDES)) {
                    RLog.d(TAG, "decode: found legacy DES encrypted data, performing automatic migration to AES.");
                    return strTryDecodeDES;
                }
                RLog.d(TAG, "decode return: all decryption methods have failed!");
                return null;
            } catch (Exception e) {
                RLog.e(TAG, "decode error:" + e.getMessage());
            }
        }
        return null;
    }

    private static String tryDecodeAES(byte[] encryptedData) {
        try {
            String strDecodeSecureAES = decodeSecureAES(encryptedData);
            if (!TextUtils.isEmpty(strDecodeSecureAES)) {
                RLog.d(TAG, "tryDecodeAES: Keystore AES-GCM decryption successful");
                return strDecodeSecureAES;
            }
        } catch (Exception e) {
            RLog.e(TAG, "tryDecodeAES: Keystore AES-GCM decryption failed: " + e.getMessage());
        }
        SharedPreferences sharedPreferences = getSharedPreferences();
        String string = sharedPreferences.getString(AES_SECRET_KEY_CACHED_KEY, "");
        String string2 = sharedPreferences.getString(AES_IV_CACHED_KEY, "");
        if (!TextUtils.isEmpty(string) && !TextUtils.isEmpty(string2)) {
            try {
                String strDecodeAES = decodeAES(string, string2, encryptedData);
                if (!TextUtils.isEmpty(strDecodeAES)) {
                    return strDecodeAES;
                }
            } catch (Exception e2) {
                RLog.d(TAG, "tryDecodeAES: legacy AES256 decryption failed: " + e2.getMessage());
            }
        }
        return null;
    }

    private static String tryDecodeDES(byte[] encryptedData) {
        SharedPreferences sharedPreferences = getSharedPreferences();
        String string = sharedPreferences.getString(SECRET_KEY_CACHED_KEY, "");
        String string2 = sharedPreferences.getString(IV_CACHED_KEY, "");
        if (string.isEmpty() || string2.isEmpty()) {
            RLog.d(TAG, "tryDecodeDES: the DES key or IV is empty. Skip DES decryption!");
            return null;
        }
        try {
            String strDecodeDES = decodeDES(string, string2, encryptedData);
            if (strDecodeDES != null) {
                RLog.d(TAG, "tryDecodeDES: DES decryption successful.");
                return strDecodeDES;
            }
        } catch (Exception e) {
            RLog.e(TAG, "tryDecodeDES: DES decryption failed: " + e.getMessage());
        }
        return null;
    }

    private static class SharedPreferencesHolder {
        private static final SharedPreferences INSTANCE = initializeSharedPreferences();

        private SharedPreferencesHolder() {
        }

        private static SharedPreferences initializeSharedPreferences() {
            SharedPreferences sharedPreferences = SharedPreferencesUtils.getSharedPreferences(RongHttpDnsUtil.ENCRYPTION_SP_NAME, 0, SharedPreferencesUtils.EncryptionType.ENCRYPTION);
            initializeDESParameters(sharedPreferences);
            initializeAESParameters(sharedPreferences);
            return sharedPreferences;
        }

        private static void initializeDESParameters(SharedPreferences sp) {
            SharedPreferences.Editor editorEdit;
            if (sp.getString(RongHttpDnsUtil.IV_CACHED_KEY, "").isEmpty()) {
                editorEdit = sp.edit();
                editorEdit.putString(RongHttpDnsUtil.IV_CACHED_KEY, RongHttpDnsUtil.DES_IV_ORIGINAL_VALUE);
            } else {
                editorEdit = null;
            }
            if (sp.getString(RongHttpDnsUtil.SECRET_KEY_CACHED_KEY, "").isEmpty()) {
                if (editorEdit == null) {
                    editorEdit = sp.edit();
                }
                editorEdit.putString(RongHttpDnsUtil.SECRET_KEY_CACHED_KEY, RongHttpDnsUtil.generateDESKey());
            }
            if (editorEdit != null) {
                editorEdit.apply();
            }
        }

        private static void initializeAESParameters(SharedPreferences sp) {
            SharedPreferences.Editor editorEdit;
            if (sp.getString(RongHttpDnsUtil.AES_IV_CACHED_KEY, "").isEmpty()) {
                editorEdit = sp.edit();
                editorEdit.putString(RongHttpDnsUtil.AES_IV_CACHED_KEY, RongHttpDnsUtil.AES_IV_ORIGINAL_VALUE);
            } else {
                editorEdit = null;
            }
            if (sp.getString(RongHttpDnsUtil.AES_SECRET_KEY_CACHED_KEY, "").isEmpty()) {
                if (editorEdit == null) {
                    editorEdit = sp.edit();
                }
                editorEdit.putString(RongHttpDnsUtil.AES_SECRET_KEY_CACHED_KEY, RongHttpDnsUtil.generateAESKey());
            }
            if (editorEdit != null) {
                editorEdit.apply();
            }
        }
    }
}
