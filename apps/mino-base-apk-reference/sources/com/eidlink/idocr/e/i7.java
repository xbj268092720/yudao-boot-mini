package com.eidlink.idocr.e;

import com.google.common.base.Ascii;
import com.google.common.primitives.UnsignedBytes;

/* compiled from: SHA256Digest.java */
/* loaded from: classes.dex */
public class i7 extends a7 implements y6 {
    public static final int[] n = {1116352408, 1899447441, -1245643825, -373957723, 961987163, 1508970993, -1841331548, -1424204075, -670586216, 310598401, 607225278, 1426881987, 1925078388, -2132889090, -1680079193, -1046744716, -459576895, -272742522, 264347078, 604807628, 770255983, 1249150122, 1555081692, 1996064986, -1740746414, -1473132947, -1341970488, -1084653625, -958395405, -710438585, 113926993, 338241895, 666307205, 773529912, 1294757372, 1396182291, 1695183700, 1986661051, -2117940946, -1838011259, -1564481375, -1474664885, -1035236496, -949202525, -778901479, -694614492, -200395387, 275423344, 430227734, 506948616, 659060556, 883997877, 958139571, 1322822218, 1537002063, 1747873779, 1955562222, 2024104815, -2067236844, -1933114872, -1866530822, -1538233109, -1090935817, -965641998};
    public int d;
    public int e;
    public int f;
    public int g;
    public int h;
    public int i;
    public int j;
    public int k;
    public int[] l;
    public int m;

    public i7() {
        this.l = new int[64];
        a();
    }

    public final int a(int i) {
        return ((i << 10) | (i >>> 22)) ^ (((i >>> 2) | (i << 30)) ^ ((i >>> 13) | (i << 19)));
    }

    public final int a(int i, int i2, int i3) {
        return ((~i) & i3) ^ (i2 & i);
    }

    public final void a(i7 i7Var) {
        super.a((a7) i7Var);
        this.d = i7Var.d;
        this.e = i7Var.e;
        this.f = i7Var.f;
        this.g = i7Var.g;
        this.h = i7Var.h;
        this.i = i7Var.i;
        this.j = i7Var.j;
        this.k = i7Var.k;
        int[] iArr = i7Var.l;
        System.arraycopy(iArr, 0, this.l, 0, iArr.length);
        this.m = i7Var.m;
    }

    @Override // com.eidlink.idocr.e.k6
    public int b() {
        return 32;
    }

    public final int b(int i) {
        return ((i << 7) | (i >>> 25)) ^ (((i >>> 6) | (i << 26)) ^ ((i >>> 11) | (i << 21)));
    }

    public final int b(int i, int i2, int i3) {
        return ((i & i3) ^ (i & i2)) ^ (i2 & i3);
    }

    public final int c(int i) {
        return (i >>> 3) ^ (((i >>> 7) | (i << 25)) ^ ((i >>> 18) | (i << 14)));
    }

    public final int d(int i) {
        return (i >>> 10) ^ (((i >>> 17) | (i << 15)) ^ ((i >>> 19) | (i << 13)));
    }

    @Override // com.eidlink.idocr.e.kk
    public kk d() {
        return new i7(this);
    }

    @Override // com.eidlink.idocr.e.k6
    public int doFinal(byte[] bArr, int i) {
        e();
        lk.a(this.d, bArr, i);
        lk.a(this.e, bArr, i + 4);
        lk.a(this.f, bArr, i + 8);
        lk.a(this.g, bArr, i + 12);
        lk.a(this.h, bArr, i + 16);
        lk.a(this.i, bArr, i + 20);
        lk.a(this.j, bArr, i + 24);
        lk.a(this.k, bArr, i + 28);
        a();
        return 32;
    }

    @Override // com.eidlink.idocr.e.a7
    public void f() {
        for (int i = 16; i <= 63; i++) {
            int[] iArr = this.l;
            int iD = d(iArr[i - 2]);
            int[] iArr2 = this.l;
            iArr[i] = iD + iArr2[i - 7] + c(iArr2[i - 15]) + this.l[i - 16];
        }
        int iA = this.d;
        int iA2 = this.e;
        int iA3 = this.f;
        int iA4 = this.g;
        int i2 = this.h;
        int i3 = this.i;
        int i4 = this.j;
        int i5 = this.k;
        int i6 = 0;
        for (int i7 = 0; i7 < 8; i7++) {
            int iB = b(i2) + a(i2, i3, i4);
            int[] iArr3 = n;
            int i8 = i5 + iB + iArr3[i6] + this.l[i6];
            int i9 = iA4 + i8;
            int iA5 = i8 + a(iA) + b(iA, iA2, iA3);
            int i10 = i6 + 1;
            int iB2 = i4 + b(i9) + a(i9, i2, i3) + iArr3[i10] + this.l[i10];
            int i11 = iA3 + iB2;
            int iA6 = iB2 + a(iA5) + b(iA5, iA, iA2);
            int i12 = i10 + 1;
            int iB3 = i3 + b(i11) + a(i11, i9, i2) + iArr3[i12] + this.l[i12];
            int i13 = iA2 + iB3;
            int iA7 = iB3 + a(iA6) + b(iA6, iA5, iA);
            int i14 = i12 + 1;
            int iB4 = i2 + b(i13) + a(i13, i11, i9) + iArr3[i14] + this.l[i14];
            int i15 = iA + iB4;
            int iA8 = iB4 + a(iA7) + b(iA7, iA6, iA5);
            int i16 = i14 + 1;
            int iB5 = i9 + b(i15) + a(i15, i13, i11) + iArr3[i16] + this.l[i16];
            i5 = iA5 + iB5;
            iA4 = iB5 + a(iA8) + b(iA8, iA7, iA6);
            int i17 = i16 + 1;
            int iB6 = i11 + b(i5) + a(i5, i15, i13) + iArr3[i17] + this.l[i17];
            i4 = iA6 + iB6;
            iA3 = iB6 + a(iA4) + b(iA4, iA8, iA7);
            int i18 = i17 + 1;
            int iB7 = i13 + b(i4) + a(i4, i5, i15) + iArr3[i18] + this.l[i18];
            i3 = iA7 + iB7;
            iA2 = iB7 + a(iA3) + b(iA3, iA4, iA8);
            int i19 = i18 + 1;
            int iB8 = i15 + b(i3) + a(i3, i4, i5) + iArr3[i19] + this.l[i19];
            i2 = iA8 + iB8;
            iA = iB8 + a(iA2) + b(iA2, iA3, iA4);
            i6 = i19 + 1;
        }
        this.d += iA;
        this.e += iA2;
        this.f += iA3;
        this.g += iA4;
        this.h += i2;
        this.i += i3;
        this.j += i4;
        this.k += i5;
        this.m = 0;
        for (int i20 = 0; i20 < 16; i20++) {
            this.l[i20] = 0;
        }
    }

    @Override // com.eidlink.idocr.e.k6
    public String getAlgorithmName() {
        return "SHA-256";
    }

    public i7(i7 i7Var) {
        super(i7Var);
        this.l = new int[64];
        a(i7Var);
    }

    @Override // com.eidlink.idocr.e.a7
    public void a(byte[] bArr, int i) {
        int i2 = bArr[i] << Ascii.CAN;
        int i3 = i + 1;
        int i4 = i2 | ((bArr[i3] & UnsignedBytes.MAX_VALUE) << 16);
        int i5 = i3 + 1;
        int i6 = (bArr[i5 + 1] & UnsignedBytes.MAX_VALUE) | i4 | ((bArr[i5] & UnsignedBytes.MAX_VALUE) << 8);
        int[] iArr = this.l;
        int i7 = this.m;
        iArr[i7] = i6;
        int i8 = i7 + 1;
        this.m = i8;
        if (i8 == 16) {
            f();
        }
    }

    @Override // com.eidlink.idocr.e.a7
    public void a(long j) {
        if (this.m > 14) {
            f();
        }
        int[] iArr = this.l;
        iArr[14] = (int) (j >>> 32);
        iArr[15] = (int) (j & (-1));
    }

    @Override // com.eidlink.idocr.e.a7, com.eidlink.idocr.e.k6
    public void a() {
        super.a();
        this.d = 1779033703;
        this.e = -1150833019;
        this.f = 1013904242;
        this.g = -1521486534;
        this.h = 1359893119;
        this.i = -1694144372;
        this.j = 528734635;
        this.k = 1541459225;
        this.m = 0;
        int i = 0;
        while (true) {
            int[] iArr = this.l;
            if (i == iArr.length) {
                return;
            }
            iArr[i] = 0;
            i++;
        }
    }

    @Override // com.eidlink.idocr.e.kk
    public void a(kk kkVar) {
        a((i7) kkVar);
    }
}
