package com.eidlink.idocr.e;

/* compiled from: KeyParameter.java */
/* loaded from: classes.dex */
public class k9 implements h6 {
    public byte[] V;

    public k9(byte[] bArr) {
        this(bArr, 0, bArr.length);
    }

    public byte[] a() {
        return this.V;
    }

    public k9(byte[] bArr, int i, int i2) {
        byte[] bArr2 = new byte[i2];
        this.V = bArr2;
        System.arraycopy(bArr, i, bArr2, 0, i2);
    }
}
