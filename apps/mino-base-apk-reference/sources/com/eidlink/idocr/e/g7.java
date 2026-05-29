package com.eidlink.idocr.e;

import com.google.common.base.Ascii;
import com.google.common.primitives.UnsignedBytes;

/* compiled from: SHA1Digest.java */
/* loaded from: classes.dex */
public class g7 extends a7 implements y6 {
    public int d;
    public int e;
    public int f;
    public int g;
    public int h;
    public int[] i;
    public int j;

    public g7() {
        this.i = new int[80];
        a();
    }

    public final int a(int i, int i2, int i3) {
        return ((~i) & i3) | (i2 & i);
    }

    public final void a(g7 g7Var) {
        this.d = g7Var.d;
        this.e = g7Var.e;
        this.f = g7Var.f;
        this.g = g7Var.g;
        this.h = g7Var.h;
        int[] iArr = g7Var.i;
        System.arraycopy(iArr, 0, this.i, 0, iArr.length);
        this.j = g7Var.j;
    }

    @Override // com.eidlink.idocr.e.k6
    public int b() {
        return 20;
    }

    public final int b(int i, int i2, int i3) {
        return (i & i3) | (i & i2) | (i2 & i3);
    }

    public final int c(int i, int i2, int i3) {
        return (i ^ i2) ^ i3;
    }

    @Override // com.eidlink.idocr.e.kk
    public kk d() {
        return new g7(this);
    }

    @Override // com.eidlink.idocr.e.k6
    public int doFinal(byte[] bArr, int i) {
        e();
        lk.a(this.d, bArr, i);
        lk.a(this.e, bArr, i + 4);
        lk.a(this.f, bArr, i + 8);
        lk.a(this.g, bArr, i + 12);
        lk.a(this.h, bArr, i + 16);
        a();
        return 20;
    }

    @Override // com.eidlink.idocr.e.a7
    public void f() {
        for (int i = 16; i < 80; i++) {
            int[] iArr = this.i;
            int i2 = ((iArr[i - 3] ^ iArr[i - 8]) ^ iArr[i - 14]) ^ iArr[i - 16];
            iArr[i] = (i2 >>> 31) | (i2 << 1);
        }
        int iC = this.d;
        int iC2 = this.e;
        int i3 = this.f;
        int i4 = this.g;
        int i5 = this.h;
        int i6 = 0;
        int i7 = 0;
        while (i6 < 4) {
            int i8 = i7 + 1;
            int iA = i5 + ((iC << 5) | (iC >>> 27)) + a(iC2, i3, i4) + this.i[i7] + 1518500249;
            int i9 = (iC2 >>> 2) | (iC2 << 30);
            int i10 = i8 + 1;
            int iA2 = i4 + ((iA << 5) | (iA >>> 27)) + a(iC, i9, i3) + this.i[i8] + 1518500249;
            int i11 = (iC >>> 2) | (iC << 30);
            int i12 = i10 + 1;
            int iA3 = i3 + ((iA2 << 5) | (iA2 >>> 27)) + a(iA, i11, i9) + this.i[i10] + 1518500249;
            i5 = (iA >>> 2) | (iA << 30);
            int i13 = i12 + 1;
            iC2 = i9 + ((iA3 << 5) | (iA3 >>> 27)) + a(iA2, i5, i11) + this.i[i12] + 1518500249;
            i4 = (iA2 >>> 2) | (iA2 << 30);
            iC = i11 + ((iC2 << 5) | (iC2 >>> 27)) + a(iA3, i4, i5) + this.i[i13] + 1518500249;
            i3 = (iA3 >>> 2) | (iA3 << 30);
            i6++;
            i7 = i13 + 1;
        }
        int i14 = 0;
        while (i14 < 4) {
            int i15 = i7 + 1;
            int iC3 = i5 + ((iC << 5) | (iC >>> 27)) + c(iC2, i3, i4) + this.i[i7] + 1859775393;
            int i16 = (iC2 >>> 2) | (iC2 << 30);
            int i17 = i15 + 1;
            int iC4 = i4 + ((iC3 << 5) | (iC3 >>> 27)) + c(iC, i16, i3) + this.i[i15] + 1859775393;
            int i18 = (iC >>> 2) | (iC << 30);
            int i19 = i17 + 1;
            int iC5 = i3 + ((iC4 << 5) | (iC4 >>> 27)) + c(iC3, i18, i16) + this.i[i17] + 1859775393;
            i5 = (iC3 >>> 2) | (iC3 << 30);
            int i20 = i19 + 1;
            iC2 = i16 + ((iC5 << 5) | (iC5 >>> 27)) + c(iC4, i5, i18) + this.i[i19] + 1859775393;
            i4 = (iC4 >>> 2) | (iC4 << 30);
            iC = i18 + ((iC2 << 5) | (iC2 >>> 27)) + c(iC5, i4, i5) + this.i[i20] + 1859775393;
            i3 = (iC5 >>> 2) | (iC5 << 30);
            i14++;
            i7 = i20 + 1;
        }
        int i21 = 0;
        while (i21 < 4) {
            int iB = i5 + (((((iC << 5) | (iC >>> 27)) + b(iC2, i3, i4)) + this.i[i7]) - 1894007588);
            int iB2 = i4 + (((((iB << 5) | (iB >>> 27)) + b(iC, r2, i3)) + this.i[r12]) - 1894007588);
            int iB3 = i3 + (((((iB2 << 5) | (iB2 >>> 27)) + b(iB, r1, r2)) + this.i[r13]) - 1894007588);
            i5 = (iB >>> 2) | (iB << 30);
            iC2 = ((iC2 >>> 2) | (iC2 << 30)) + (((((iB3 << 5) | (iB3 >>> 27)) + b(iB2, i5, r1)) + this.i[r12]) - 1894007588);
            i4 = (iB2 >>> 2) | (iB2 << 30);
            iC = ((iC >>> 2) | (iC << 30)) + (((((iC2 << 5) | (iC2 >>> 27)) + b(iB3, i4, i5)) + this.i[r13]) - 1894007588);
            i3 = (iB3 >>> 2) | (iB3 << 30);
            i21++;
            i7 = i7 + 1 + 1 + 1 + 1 + 1;
        }
        int i22 = 0;
        while (i22 <= 3) {
            int iC6 = i5 + (((((iC << 5) | (iC >>> 27)) + c(iC2, i3, i4)) + this.i[i7]) - 899497514);
            int iC7 = i4 + (((((iC6 << 5) | (iC6 >>> 27)) + c(iC, r2, i3)) + this.i[r11]) - 899497514);
            int iC8 = i3 + (((((iC7 << 5) | (iC7 >>> 27)) + c(iC6, r1, r2)) + this.i[r12]) - 899497514);
            i5 = (iC6 >>> 2) | (iC6 << 30);
            iC2 = ((iC2 >>> 2) | (iC2 << 30)) + (((((iC8 << 5) | (iC8 >>> 27)) + c(iC7, i5, r1)) + this.i[r11]) - 899497514);
            i4 = (iC7 >>> 2) | (iC7 << 30);
            iC = ((iC >>> 2) | (iC << 30)) + (((((iC2 << 5) | (iC2 >>> 27)) + c(iC8, i4, i5)) + this.i[r12]) - 899497514);
            i3 = (iC8 >>> 2) | (iC8 << 30);
            i22++;
            i7 = i7 + 1 + 1 + 1 + 1 + 1;
        }
        this.d += iC;
        this.e += iC2;
        this.f += i3;
        this.g += i4;
        this.h += i5;
        this.j = 0;
        for (int i23 = 0; i23 < 16; i23++) {
            this.i[i23] = 0;
        }
    }

    @Override // com.eidlink.idocr.e.k6
    public String getAlgorithmName() {
        return "SHA-1";
    }

    @Override // com.eidlink.idocr.e.a7
    public void a(byte[] bArr, int i) {
        int i2 = bArr[i] << Ascii.CAN;
        int i3 = i + 1;
        int i4 = i2 | ((bArr[i3] & UnsignedBytes.MAX_VALUE) << 16);
        int i5 = i3 + 1;
        int i6 = (bArr[i5 + 1] & UnsignedBytes.MAX_VALUE) | i4 | ((bArr[i5] & UnsignedBytes.MAX_VALUE) << 8);
        int[] iArr = this.i;
        int i7 = this.j;
        iArr[i7] = i6;
        int i8 = i7 + 1;
        this.j = i8;
        if (i8 == 16) {
            f();
        }
    }

    public g7(g7 g7Var) {
        super(g7Var);
        this.i = new int[80];
        a(g7Var);
    }

    @Override // com.eidlink.idocr.e.a7
    public void a(long j) {
        if (this.j > 14) {
            f();
        }
        int[] iArr = this.i;
        iArr[14] = (int) (j >>> 32);
        iArr[15] = (int) j;
    }

    @Override // com.eidlink.idocr.e.a7, com.eidlink.idocr.e.k6
    public void a() {
        super.a();
        this.d = 1732584193;
        this.e = -271733879;
        this.f = -1732584194;
        this.g = 271733878;
        this.h = -1009589776;
        this.j = 0;
        int i = 0;
        while (true) {
            int[] iArr = this.i;
            if (i == iArr.length) {
                return;
            }
            iArr[i] = 0;
            i++;
        }
    }

    @Override // com.eidlink.idocr.e.kk
    public void a(kk kkVar) {
        g7 g7Var = (g7) kkVar;
        super.a((a7) g7Var);
        a(g7Var);
    }
}
