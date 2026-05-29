package com.eidlink.idocr.e;

/* compiled from: SM3Digest.java */
/* loaded from: classes.dex */
public class r0 {
    public int b;
    public byte[] a = new byte[64];
    public byte[] c = (byte[]) q0.a.clone();
    public int d = 0;

    public int a(byte[] bArr, int i) {
        byte[] bArrA = a();
        System.arraycopy(bArrA, 0, bArr, 0, bArrA.length);
        return 32;
    }

    public void a(byte[] bArr, int i, int i2) {
        int i3 = this.b;
        int i4 = 64 - i3;
        if (i4 < i2) {
            System.arraycopy(bArr, i, this.a, i3, i4);
            i2 -= i4;
            i += i4;
            b();
            while (i2 > 64) {
                System.arraycopy(bArr, i, this.a, 0, 64);
                i2 -= 64;
                i += 64;
                b();
            }
        }
        System.arraycopy(bArr, i, this.a, this.b, i2);
        this.b += i2;
    }

    public final void b() {
        byte[] bArr = new byte[64];
        System.arraycopy(this.a, 0, bArr, 0, 64);
        a(bArr);
        this.b = 0;
    }

    public static String b(byte[] bArr) {
        byte[] bArr2 = new byte[32];
        r0 r0Var = new r0();
        r0Var.a(bArr, 0, bArr.length);
        r0Var.a(bArr2, 0);
        return v.a(bArr2);
    }

    public final void a(byte[] bArr) {
        byte[] bArrA = q0.a(this.c, bArr);
        byte[] bArr2 = this.c;
        System.arraycopy(bArrA, 0, bArr2, 0, bArr2.length);
        this.d++;
    }

    public final byte[] a() {
        byte[] bArr = new byte[64];
        int i = this.b;
        byte[] bArr2 = new byte[i];
        System.arraycopy(this.a, 0, bArr2, 0, i);
        byte[] bArrC = q0.c(bArr2, this.d);
        for (int i2 = 0; i2 < bArrC.length; i2 += 64) {
            System.arraycopy(bArrC, i2, bArr, 0, 64);
            a(bArr);
        }
        return this.c;
    }
}
