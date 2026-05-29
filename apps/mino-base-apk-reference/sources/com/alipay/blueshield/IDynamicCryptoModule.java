package com.alipay.blueshield;

/* loaded from: classes.dex */
public interface IDynamicCryptoModule extends ITrustedModule {
    byte[] decrypt(byte[] bArr);

    byte[] encrypt(byte[] bArr);
}
