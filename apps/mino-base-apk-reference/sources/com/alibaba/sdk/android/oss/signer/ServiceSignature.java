package com.alibaba.sdk.android.oss.signer;

import java.security.InvalidKeyException;
import java.security.NoSuchAlgorithmException;
import javax.crypto.Mac;
import javax.crypto.spec.SecretKeySpec;

/* loaded from: classes.dex */
public abstract class ServiceSignature {
    public abstract byte[] computeHash(byte[] bArr, byte[] bArr2);

    public abstract String computeSignature(String str, String str2);

    public abstract String getAlgorithm();

    public abstract String getVersion();

    public static ServiceSignature create() {
        return new HmacSHA1Signature();
    }

    public static ServiceSignature create(String str) {
        if ("HmacSHA256".equals(str)) {
            return new HmacSHA256Signature();
        }
        if ("HmacSHA1".equals(str)) {
            return new HmacSHA1Signature();
        }
        throw new RuntimeException("Unsupported algorithm: " + str);
    }

    protected byte[] sign(byte[] bArr, byte[] bArr2, Mac mac, Object obj, String str) throws NoSuchAlgorithmException, InvalidKeyException {
        Mac mac2;
        if (mac == null) {
            try {
                synchronized (obj) {
                    if (mac == null) {
                        mac = Mac.getInstance(str);
                    }
                }
            } catch (InvalidKeyException e) {
                throw new RuntimeException("Invalid key: " + bArr, e);
            } catch (NoSuchAlgorithmException e2) {
                throw new RuntimeException("Unsupported algorithm: " + str, e2);
            }
        }
        try {
            mac2 = (Mac) mac.clone();
        } catch (CloneNotSupportedException unused) {
            mac2 = Mac.getInstance(str);
        }
        mac2.init(new SecretKeySpec(bArr, str));
        return mac2.doFinal(bArr2);
    }
}
