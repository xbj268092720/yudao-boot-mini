package com.eidlink.idocr.e;

import java.math.BigInteger;

/* compiled from: Curve25519Field.java */
/* loaded from: classes.dex */
public class mb {
    public static final int[] a = {-19, -1, -1, -1, -1, -1, -1, Integer.MAX_VALUE};
    public static final int[] b = {361, 0, 0, 0, 0, 0, 0, 0, -19, -1, -1, -1, -1, -1, -1, 1073741823};

    public static void a(int[] iArr, int[] iArr2, int[] iArr3) {
        hg.a(iArr, iArr2, iArr3);
        if (hg.c(iArr3, a)) {
            c(iArr3);
        }
    }

    public static void b(int[] iArr, int[] iArr2, int[] iArr3) {
        int[] iArrC = hg.c();
        hg.c(iArr, iArr2, iArrC);
        c(iArrC, iArr3);
    }

    public static void c(int[] iArr, int[] iArr2, int[] iArr3) {
        hg.d(iArr, iArr2, iArr3);
        if (ng.c(16, iArr3, b)) {
            b(iArr3);
        }
    }

    public static void d(int[] iArr, int[] iArr2) {
        int[] iArrC = hg.c();
        hg.d(iArr, iArrC);
        c(iArrC, iArr2);
    }

    public static void e(int[] iArr, int[] iArr2) {
        ng.a(8, iArr, 0, iArr2);
        if (hg.c(iArr2, a)) {
            c(iArr2);
        }
    }

    public static void b(int[] iArr, int[] iArr2) {
        if (hg.b(iArr)) {
            hg.d(iArr2);
        } else {
            hg.e(a, iArr, iArr2);
        }
    }

    public static void d(int[] iArr, int[] iArr2, int[] iArr3) {
        if (hg.e(iArr, iArr2, iArr3) != 0) {
            a(iArr3);
        }
    }

    public static void a(int[] iArr, int[] iArr2) {
        ng.d(8, iArr, iArr2);
        if (hg.c(iArr2, a)) {
            c(iArr2);
        }
    }

    public static void c(int[] iArr, int[] iArr2) {
        int i = iArr[7];
        ng.a(8, iArr, 8, i, iArr2, 0);
        int iA = hg.a(19, iArr, iArr2) << 1;
        int i2 = iArr2[7];
        iArr2[7] = (i2 & Integer.MAX_VALUE) + ng.b(7, (iA + ((i2 >>> 31) - (i >>> 31))) * 19, iArr2);
        if (hg.c(iArr2, a)) {
            c(iArr2);
        }
    }

    public static int[] a(BigInteger bigInteger) {
        int[] iArrA = hg.a(bigInteger);
        while (true) {
            int[] iArr = a;
            if (!hg.c(iArrA, iArr)) {
                return iArrA;
            }
            hg.e(iArr, iArrA);
        }
    }

    public static int b(int[] iArr) {
        int[] iArr2 = b;
        long j = (iArr[0] & 4294967295L) - (iArr2[0] & 4294967295L);
        iArr[0] = (int) j;
        long jA = j >> 32;
        if (jA != 0) {
            jA = ng.a(8, iArr, 1);
        }
        long j2 = jA + (iArr[8] & 4294967295L) + 19;
        iArr[8] = (int) j2;
        long jB = j2 >> 32;
        if (jB != 0) {
            jB = ng.b(15, iArr, 9);
        }
        long j3 = jB + ((iArr[15] & 4294967295L) - (4294967295L & (iArr2[15] + 1)));
        iArr[15] = (int) j3;
        return (int) (j3 >> 32);
    }

    public static void a(int i, int[] iArr) {
        int i2 = iArr[7];
        iArr[7] = (i2 & Integer.MAX_VALUE) + ng.b(7, ((i << 1) | (i2 >>> 31)) * 19, iArr);
        if (hg.c(iArr, a)) {
            c(iArr);
        }
    }

    public static int c(int[] iArr) {
        long j = (iArr[0] & 4294967295L) + 19;
        iArr[0] = (int) j;
        long jB = j >> 32;
        if (jB != 0) {
            jB = ng.b(7, iArr, 1);
        }
        long j2 = jB + ((4294967295L & iArr[7]) - 2147483648L);
        iArr[7] = (int) j2;
        return (int) (j2 >> 32);
    }

    public static void a(int[] iArr, int i, int[] iArr2) {
        int[] iArrC = hg.c();
        hg.d(iArr, iArrC);
        c(iArrC, iArr2);
        while (true) {
            i--;
            if (i <= 0) {
                return;
            }
            hg.d(iArr2, iArrC);
            c(iArrC, iArr2);
        }
    }

    public static int a(int[] iArr) {
        long j = (iArr[0] & 4294967295L) - 19;
        iArr[0] = (int) j;
        long jA = j >> 32;
        if (jA != 0) {
            jA = ng.a(7, iArr, 1);
        }
        long j2 = jA + (4294967295L & iArr[7]) + 2147483648L;
        iArr[7] = (int) j2;
        return (int) (j2 >> 32);
    }
}
