package com.eidlink.idocr.e;

/* compiled from: AEADBlockCipher.java */
/* loaded from: classes.dex */
public interface c8 {
    void a(byte[] bArr, int i, int i2);

    byte[] a();

    int doFinal(byte[] bArr, int i);

    int getOutputSize(int i);

    e6 getUnderlyingCipher();

    int getUpdateOutputSize(int i);

    void init(boolean z, h6 h6Var);

    int processByte(byte b, byte[] bArr, int i);

    int processBytes(byte[] bArr, int i, int i2, byte[] bArr2, int i3);
}
