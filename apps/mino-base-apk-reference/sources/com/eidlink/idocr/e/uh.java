package com.eidlink.idocr.e;

/* compiled from: KeyedHashFunctions.java */
/* loaded from: classes.dex */
public final class uh {
    public final k6 a;
    public final int b;

    public uh(k6 k6Var, int i) {
        if (k6Var == null) {
            throw new NullPointerException("digest == null");
        }
        this.a = k6Var;
        this.b = i;
    }

    public final byte[] a(int i, byte[] bArr, byte[] bArr2) {
        byte[] bArrC = mi.c(i, this.b);
        this.a.a(bArrC, 0, bArrC.length);
        this.a.a(bArr, 0, bArr.length);
        this.a.a(bArr2, 0, bArr2.length);
        int i2 = this.b;
        byte[] bArr3 = new byte[i2];
        k6 k6Var = this.a;
        if (k6Var instanceof x6) {
            ((x6) k6Var).b(bArr3, 0, i2);
        } else {
            k6Var.doFinal(bArr3, 0);
        }
        return bArr3;
    }

    public byte[] b(byte[] bArr, byte[] bArr2) {
        int length = bArr.length;
        int i = this.b;
        if (length != i) {
            throw new IllegalArgumentException("wrong key length");
        }
        if (bArr2.length == i * 2) {
            return a(1, bArr, bArr2);
        }
        throw new IllegalArgumentException("wrong in length");
    }

    public byte[] c(byte[] bArr, byte[] bArr2) {
        if (bArr.length != this.b) {
            throw new IllegalArgumentException("wrong key length");
        }
        if (bArr2.length == 32) {
            return a(3, bArr, bArr2);
        }
        throw new IllegalArgumentException("wrong address length");
    }

    public byte[] a(byte[] bArr, byte[] bArr2) {
        int length = bArr.length;
        int i = this.b;
        if (length == i) {
            if (bArr2.length == i) {
                return a(0, bArr, bArr2);
            }
            throw new IllegalArgumentException("wrong in length");
        }
        throw new IllegalArgumentException("wrong key length");
    }
}
