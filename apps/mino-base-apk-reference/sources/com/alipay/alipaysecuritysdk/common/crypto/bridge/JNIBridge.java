package com.alipay.alipaysecuritysdk.common.crypto.bridge;

/* loaded from: classes.dex */
public class JNIBridge {
    public static native String aesEncrypt(String str);

    public static native byte[] aesEncryptByte(byte[] bArr);

    public static native byte[] zipAndEncryptData(Object obj, String str);
}
