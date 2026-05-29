package com.eidlink.idocr.e;

/* compiled from: StreamBlockCipher.java */
/* loaded from: classes.dex */
public abstract class u6 implements e6, v6 {
    public final e6 a;

    public u6(e6 e6Var) {
        this.a = e6Var;
    }

    public abstract byte a(byte b);

    public int a(byte[] bArr, int i, int i2, byte[] bArr2, int i3) {
        int i4 = i + i2;
        if (i4 > bArr.length) {
            throw new j6("input buffer too small");
        }
        if (i3 + i2 > bArr2.length) {
            throw new o6("output buffer too short");
        }
        while (i < i4) {
            bArr2[i3] = a(bArr[i]);
            i3++;
            i++;
        }
        return i2;
    }

    public e6 c() {
        return this.a;
    }
}
