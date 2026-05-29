package com.eidlink.idocr.e;

import com.google.common.primitives.UnsignedBytes;

/* compiled from: MD5Digest.java */
/* loaded from: classes.dex */
public class e7 extends a7 implements y6 {
    public int d;
    public int e;
    public int f;
    public int g;
    public int[] h;
    public int i;

    public e7() {
        this.h = new int[16];
        a();
    }

    public final int a(int i, int i2) {
        return (i >>> (32 - i2)) | (i << i2);
    }

    public final int a(int i, int i2, int i3) {
        return ((~i) & i3) | (i2 & i);
    }

    public final void a(e7 e7Var) {
        super.a((a7) e7Var);
        this.d = e7Var.d;
        this.e = e7Var.e;
        this.f = e7Var.f;
        this.g = e7Var.g;
        int[] iArr = e7Var.h;
        System.arraycopy(iArr, 0, this.h, 0, iArr.length);
        this.i = e7Var.i;
    }

    @Override // com.eidlink.idocr.e.k6
    public int b() {
        return 16;
    }

    public final int b(int i, int i2, int i3) {
        return (i & i3) | (i2 & (~i3));
    }

    public final int c(int i, int i2, int i3) {
        return (i ^ i2) ^ i3;
    }

    public final int d(int i, int i2, int i3) {
        return (i | (~i3)) ^ i2;
    }

    @Override // com.eidlink.idocr.e.kk
    public kk d() {
        return new e7(this);
    }

    @Override // com.eidlink.idocr.e.k6
    public int doFinal(byte[] bArr, int i) {
        e();
        a(this.d, bArr, i);
        a(this.e, bArr, i + 4);
        a(this.f, bArr, i + 8);
        a(this.g, bArr, i + 12);
        a();
        return 16;
    }

    @Override // com.eidlink.idocr.e.a7
    public void f() {
        int i = this.d;
        int i2 = this.e;
        int i3 = this.f;
        int i4 = this.g;
        int iA = a(((i + a(i2, i3, i4)) + this.h[0]) - 680876936, 7) + i2;
        int iA2 = a(((i4 + a(iA, i2, i3)) + this.h[1]) - 389564586, 12) + iA;
        int iA3 = a(i3 + a(iA2, iA, i2) + this.h[2] + 606105819, 17) + iA2;
        int iA4 = a(((i2 + a(iA3, iA2, iA)) + this.h[3]) - 1044525330, 22) + iA3;
        int iA5 = a(((iA + a(iA4, iA3, iA2)) + this.h[4]) - 176418897, 7) + iA4;
        int iA6 = a(iA2 + a(iA5, iA4, iA3) + this.h[5] + 1200080426, 12) + iA5;
        int iA7 = a(((iA3 + a(iA6, iA5, iA4)) + this.h[6]) - 1473231341, 17) + iA6;
        int iA8 = a(((iA4 + a(iA7, iA6, iA5)) + this.h[7]) - 45705983, 22) + iA7;
        int iA9 = a(iA5 + a(iA8, iA7, iA6) + this.h[8] + 1770035416, 7) + iA8;
        int iA10 = a(((iA6 + a(iA9, iA8, iA7)) + this.h[9]) - 1958414417, 12) + iA9;
        int iA11 = a(((iA7 + a(iA10, iA9, iA8)) + this.h[10]) - 42063, 17) + iA10;
        int iA12 = a(((iA8 + a(iA11, iA10, iA9)) + this.h[11]) - 1990404162, 22) + iA11;
        int iA13 = a(iA9 + a(iA12, iA11, iA10) + this.h[12] + 1804603682, 7) + iA12;
        int iA14 = a(((iA10 + a(iA13, iA12, iA11)) + this.h[13]) - 40341101, 12) + iA13;
        int iA15 = a(((iA11 + a(iA14, iA13, iA12)) + this.h[14]) - 1502002290, 17) + iA14;
        int iA16 = a(iA12 + a(iA15, iA14, iA13) + this.h[15] + 1236535329, 22) + iA15;
        int iA17 = a(((iA13 + b(iA16, iA15, iA14)) + this.h[1]) - 165796510, 5) + iA16;
        int iA18 = a(((iA14 + b(iA17, iA16, iA15)) + this.h[6]) - 1069501632, 9) + iA17;
        int iA19 = a(iA15 + b(iA18, iA17, iA16) + this.h[11] + 643717713, 14) + iA18;
        int iA20 = a(((iA16 + b(iA19, iA18, iA17)) + this.h[0]) - 373897302, 20) + iA19;
        int iA21 = a(((iA17 + b(iA20, iA19, iA18)) + this.h[5]) - 701558691, 5) + iA20;
        int iA22 = a(iA18 + b(iA21, iA20, iA19) + this.h[10] + 38016083, 9) + iA21;
        int iA23 = a(((iA19 + b(iA22, iA21, iA20)) + this.h[15]) - 660478335, 14) + iA22;
        int iA24 = a(((iA20 + b(iA23, iA22, iA21)) + this.h[4]) - 405537848, 20) + iA23;
        int iA25 = a(iA21 + b(iA24, iA23, iA22) + this.h[9] + 568446438, 5) + iA24;
        int iA26 = a(((iA22 + b(iA25, iA24, iA23)) + this.h[14]) - 1019803690, 9) + iA25;
        int iA27 = a(((iA23 + b(iA26, iA25, iA24)) + this.h[3]) - 187363961, 14) + iA26;
        int iA28 = a(iA24 + b(iA27, iA26, iA25) + this.h[8] + 1163531501, 20) + iA27;
        int iA29 = a(((iA25 + b(iA28, iA27, iA26)) + this.h[13]) - 1444681467, 5) + iA28;
        int iA30 = a(((iA26 + b(iA29, iA28, iA27)) + this.h[2]) - 51403784, 9) + iA29;
        int iA31 = a(iA27 + b(iA30, iA29, iA28) + this.h[7] + 1735328473, 14) + iA30;
        int iA32 = a(((iA28 + b(iA31, iA30, iA29)) + this.h[12]) - 1926607734, 20) + iA31;
        int iA33 = a(((iA29 + c(iA32, iA31, iA30)) + this.h[5]) - 378558, 4) + iA32;
        int iA34 = a(((iA30 + c(iA33, iA32, iA31)) + this.h[8]) - 2022574463, 11) + iA33;
        int iA35 = a(iA31 + c(iA34, iA33, iA32) + this.h[11] + 1839030562, 16) + iA34;
        int iA36 = a(((iA32 + c(iA35, iA34, iA33)) + this.h[14]) - 35309556, 23) + iA35;
        int iA37 = a(((iA33 + c(iA36, iA35, iA34)) + this.h[1]) - 1530992060, 4) + iA36;
        int iA38 = a(iA34 + c(iA37, iA36, iA35) + this.h[4] + 1272893353, 11) + iA37;
        int iA39 = a(((iA35 + c(iA38, iA37, iA36)) + this.h[7]) - 155497632, 16) + iA38;
        int iA40 = a(((iA36 + c(iA39, iA38, iA37)) + this.h[10]) - 1094730640, 23) + iA39;
        int iA41 = a(iA37 + c(iA40, iA39, iA38) + this.h[13] + 681279174, 4) + iA40;
        int iA42 = a(((iA38 + c(iA41, iA40, iA39)) + this.h[0]) - 358537222, 11) + iA41;
        int iA43 = a(((iA39 + c(iA42, iA41, iA40)) + this.h[3]) - 722521979, 16) + iA42;
        int iA44 = a(iA40 + c(iA43, iA42, iA41) + this.h[6] + 76029189, 23) + iA43;
        int iA45 = a(((iA41 + c(iA44, iA43, iA42)) + this.h[9]) - 640364487, 4) + iA44;
        int iA46 = a(((iA42 + c(iA45, iA44, iA43)) + this.h[12]) - 421815835, 11) + iA45;
        int iA47 = a(iA43 + c(iA46, iA45, iA44) + this.h[15] + 530742520, 16) + iA46;
        int iA48 = a(((iA44 + c(iA47, iA46, iA45)) + this.h[2]) - 995338651, 23) + iA47;
        int iA49 = a(((iA45 + d(iA48, iA47, iA46)) + this.h[0]) - 198630844, 6) + iA48;
        int iA50 = a(iA46 + d(iA49, iA48, iA47) + this.h[7] + 1126891415, 10) + iA49;
        int iA51 = a(((iA47 + d(iA50, iA49, iA48)) + this.h[14]) - 1416354905, 15) + iA50;
        int iA52 = a(((iA48 + d(iA51, iA50, iA49)) + this.h[5]) - 57434055, 21) + iA51;
        int iA53 = a(iA49 + d(iA52, iA51, iA50) + this.h[12] + 1700485571, 6) + iA52;
        int iA54 = a(((iA50 + d(iA53, iA52, iA51)) + this.h[3]) - 1894986606, 10) + iA53;
        int iA55 = a(((iA51 + d(iA54, iA53, iA52)) + this.h[10]) - 1051523, 15) + iA54;
        int iA56 = a(((iA52 + d(iA55, iA54, iA53)) + this.h[1]) - 2054922799, 21) + iA55;
        int iA57 = a(iA53 + d(iA56, iA55, iA54) + this.h[8] + 1873313359, 6) + iA56;
        int iA58 = a(((iA54 + d(iA57, iA56, iA55)) + this.h[15]) - 30611744, 10) + iA57;
        int iA59 = a(((iA55 + d(iA58, iA57, iA56)) + this.h[6]) - 1560198380, 15) + iA58;
        int iA60 = a(iA56 + d(iA59, iA58, iA57) + this.h[13] + 1309151649, 21) + iA59;
        int iA61 = a(((iA57 + d(iA60, iA59, iA58)) + this.h[4]) - 145523070, 6) + iA60;
        int iA62 = a(((iA58 + d(iA61, iA60, iA59)) + this.h[11]) - 1120210379, 10) + iA61;
        int iA63 = a(iA59 + d(iA62, iA61, iA60) + this.h[2] + 718787259, 15) + iA62;
        int iA64 = a(((iA60 + d(iA63, iA62, iA61)) + this.h[9]) - 343485551, 21) + iA63;
        this.d += iA61;
        this.e += iA64;
        this.f += iA63;
        this.g += iA62;
        this.i = 0;
        int i5 = 0;
        while (true) {
            int[] iArr = this.h;
            if (i5 == iArr.length) {
                return;
            }
            iArr[i5] = 0;
            i5++;
        }
    }

    @Override // com.eidlink.idocr.e.k6
    public String getAlgorithmName() {
        return "MD5";
    }

    @Override // com.eidlink.idocr.e.a7
    public void a(byte[] bArr, int i) {
        int[] iArr = this.h;
        int i2 = this.i;
        int i3 = i2 + 1;
        this.i = i3;
        iArr[i2] = ((bArr[i + 3] & UnsignedBytes.MAX_VALUE) << 24) | (bArr[i] & UnsignedBytes.MAX_VALUE) | ((bArr[i + 1] & UnsignedBytes.MAX_VALUE) << 8) | ((bArr[i + 2] & UnsignedBytes.MAX_VALUE) << 16);
        if (i3 == 16) {
            f();
        }
    }

    public e7(e7 e7Var) {
        super(e7Var);
        this.h = new int[16];
        a(e7Var);
    }

    @Override // com.eidlink.idocr.e.a7
    public void a(long j) {
        if (this.i > 14) {
            f();
        }
        int[] iArr = this.h;
        iArr[14] = (int) ((-1) & j);
        iArr[15] = (int) (j >>> 32);
    }

    public final void a(int i, byte[] bArr, int i2) {
        bArr[i2] = (byte) i;
        bArr[i2 + 1] = (byte) (i >>> 8);
        bArr[i2 + 2] = (byte) (i >>> 16);
        bArr[i2 + 3] = (byte) (i >>> 24);
    }

    @Override // com.eidlink.idocr.e.a7, com.eidlink.idocr.e.k6
    public void a() {
        super.a();
        this.d = 1732584193;
        this.e = -271733879;
        this.f = -1732584194;
        this.g = 271733878;
        this.i = 0;
        int i = 0;
        while (true) {
            int[] iArr = this.h;
            if (i == iArr.length) {
                return;
            }
            iArr[i] = 0;
            i++;
        }
    }

    @Override // com.eidlink.idocr.e.kk
    public void a(kk kkVar) {
        a((e7) kkVar);
    }
}
