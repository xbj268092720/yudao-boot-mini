package com.eidlink.idocr.e;

/* compiled from: PBEParametersGenerator.java */
/* loaded from: classes.dex */
public abstract class p6 {
    public byte[] a;
    public byte[] b;
    public int c;

    public static byte[] b(char[] cArr) {
        if (cArr == null) {
            return new byte[0];
        }
        int length = cArr.length;
        byte[] bArr = new byte[length];
        for (int i = 0; i != length; i++) {
            bArr[i] = (byte) cArr[i];
        }
        return bArr;
    }

    public static byte[] c(char[] cArr) {
        return cArr != null ? nk.a(cArr) : new byte[0];
    }

    public abstract h6 a(int i);

    public abstract h6 a(int i, int i2);

    public void a(byte[] bArr, byte[] bArr2, int i) {
        this.a = bArr;
        this.b = bArr2;
        this.c = i;
    }

    public abstract h6 b(int i);

    public static byte[] a(char[] cArr) {
        if (cArr == null || cArr.length <= 0) {
            return new byte[0];
        }
        byte[] bArr = new byte[(cArr.length + 1) * 2];
        for (int i = 0; i != cArr.length; i++) {
            int i2 = i * 2;
            char c = cArr[i];
            bArr[i2] = (byte) (c >>> '\b');
            bArr[i2 + 1] = (byte) c;
        }
        return bArr;
    }
}
