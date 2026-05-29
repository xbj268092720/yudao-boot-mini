package com.eidlink.idocr.e;

/* compiled from: ParametersWithIV.java */
/* loaded from: classes.dex */
public class l9 implements h6 {
    public byte[] V;
    public h6 W;

    public l9(h6 h6Var, byte[] bArr) {
        this(h6Var, bArr, 0, bArr.length);
    }

    public byte[] a() {
        return this.V;
    }

    public h6 b() {
        return this.W;
    }

    public l9(h6 h6Var, byte[] bArr, int i, int i2) {
        byte[] bArr2 = new byte[i2];
        this.V = bArr2;
        this.W = h6Var;
        System.arraycopy(bArr, i, bArr2, 0, i2);
    }
}
