package com.eidlink.idocr.e;

/* compiled from: ParametersWithUKM.java */
/* loaded from: classes.dex */
public class o9 implements h6 {
    public byte[] V;

    public o9(h6 h6Var, byte[] bArr) {
        this(h6Var, bArr, 0, bArr.length);
    }

    public o9(h6 h6Var, byte[] bArr, int i, int i2) {
        byte[] bArr2 = new byte[i2];
        this.V = bArr2;
        System.arraycopy(bArr, i, bArr2, 0, i2);
    }
}
