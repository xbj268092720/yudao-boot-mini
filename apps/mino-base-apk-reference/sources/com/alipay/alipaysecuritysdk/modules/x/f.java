package com.alipay.alipaysecuritysdk.modules.x;

import android.content.Context;
import com.alipay.alipaysecuritysdk.common.encode.Base64Encode;
import java.nio.ByteBuffer;
import java.security.InvalidAlgorithmParameterException;
import java.security.InvalidKeyException;
import java.security.NoSuchAlgorithmException;
import java.util.UUID;
import javax.crypto.Cipher;
import javax.crypto.NoSuchPaddingException;
import javax.crypto.SecretKeyFactory;
import javax.crypto.spec.IvParameterSpec;
import javax.crypto.spec.SecretKeySpec;

/* compiled from: LoginKeyGenStub.java */
/* loaded from: classes.dex */
public class f {
    public static String a(Context context) {
        String strA = n0.a(context, "alipay_login_clientkey_random", "login_clientkey_random");
        if (h.d(strA)) {
            strA = "";
        }
        if (h.d(strA)) {
            ByteBuffer byteBufferAllocate = ByteBuffer.allocate(48);
            byteBufferAllocate.putShort((short) 3);
            byteBufferAllocate.put(UUID.randomUUID().toString().getBytes());
            byteBufferAllocate.putLong(System.currentTimeMillis());
            byteBufferAllocate.flip();
            try {
                strA = a("EQopzyui)H)ipQW9", byteBufferAllocate.array());
            } catch (Exception e) {
                z.a.e("SEC_SDK-apdid", e);
                strA = "";
            }
            if (h.d(strA)) {
                return "";
            }
            n0.a(context, "alipay_login_clientkey_random", "login_clientkey_random", strA);
        }
        return strA;
    }

    public static String a(String str, byte[] bArr) throws NoSuchPaddingException, NoSuchAlgorithmException, InvalidKeyException, InvalidAlgorithmParameterException {
        if (!h.d(str) && bArr != null) {
            try {
                SecretKeySpec secretKeySpec = new SecretKeySpec(SecretKeyFactory.getInstance("PBKDF2WithHmacSHA1").generateSecret(h.a(str)).getEncoded(), "AES");
                Cipher cipher = Cipher.getInstance("AES/CBC/NoPadding");
                cipher.init(1, secretKeySpec, new IvParameterSpec(h.a()));
                int blockSize = cipher.getBlockSize();
                int length = bArr.length;
                if (length % blockSize != 0) {
                    length += blockSize - (length % blockSize);
                }
                System.arraycopy(bArr, 0, new byte[length], 0, bArr.length);
                return Base64Encode.encode(cipher.doFinal(bArr));
            } catch (Exception e) {
                z.a.e("SEC_SDK-tool", "Encrypt by new method ", e);
            }
        }
        return null;
    }
}
