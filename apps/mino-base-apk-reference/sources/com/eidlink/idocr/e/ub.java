package com.eidlink.idocr.e;

import java.math.BigInteger;

/* compiled from: SecP128R1Field.java */
/* loaded from: classes.dex */
public class ub {
    public static final int[] a = {-1, -1, -1, -3};
    public static final int[] b = {1, 0, 0, 4, -2, -1, 3, -4};
    public static final int[] c = {-1, -1, -1, -5, 1, 0, -4, 3};

    public static void a(int[] iArr, int[] iArr2, int[] iArr3) {
        if (dg.a(iArr, iArr2, iArr3) != 0 || ((iArr3[3] >>> 1) >= 2147483646 && dg.b(iArr3, a))) {
            a(iArr3);
        }
    }

    public static void b(int[] iArr, int[] iArr2, int[] iArr3) {
        int[] iArrC = dg.c();
        dg.c(iArr, iArr2, iArrC);
        c(iArrC, iArr3);
    }

    public static void c(int[] iArr, int[] iArr2, int[] iArr3) {
        if (dg.d(iArr, iArr2, iArr3) != 0 || ((iArr3[7] >>> 1) >= 2147483646 && hg.c(iArr3, b))) {
            int[] iArr4 = c;
            ng.a(iArr4.length, iArr4, iArr3);
        }
    }

    public static void d(int[] iArr, int[] iArr2) {
        int[] iArrC = dg.c();
        dg.c(iArr, iArrC);
        c(iArrC, iArr2);
    }

    public static void e(int[] iArr, int[] iArr2) {
        if (ng.a(4, iArr, 0, iArr2) != 0 || ((iArr2[3] >>> 1) >= 2147483646 && dg.b(iArr2, a))) {
            a(iArr2);
        }
    }

    public static void b(int[] iArr, int[] iArr2) {
        if (dg.b(iArr)) {
            dg.d(iArr2);
        } else {
            dg.e(a, iArr, iArr2);
        }
    }

    public static void d(int[] iArr, int[] iArr2, int[] iArr3) {
        if (dg.e(iArr, iArr2, iArr3) != 0) {
            b(iArr3);
        }
    }

    public static void a(int[] iArr, int[] iArr2) {
        if (ng.d(4, iArr, iArr2) != 0 || ((iArr2[3] >>> 1) >= 2147483646 && dg.b(iArr2, a))) {
            a(iArr2);
        }
    }

    public static void c(int[] iArr, int[] iArr2) {
        long j = iArr[7] & 4294967295L;
        long j2 = (iArr[3] & 4294967295L) + j;
        long j3 = (iArr[6] & 4294967295L) + (j << 1);
        long j4 = (iArr[2] & 4294967295L) + j3;
        long j5 = (iArr[5] & 4294967295L) + (j3 << 1);
        long j6 = (iArr[1] & 4294967295L) + j5;
        long j7 = (iArr[4] & 4294967295L) + (j5 << 1);
        long j8 = (iArr[0] & 4294967295L) + j7;
        iArr2[0] = (int) j8;
        long j9 = j6 + (j8 >>> 32);
        iArr2[1] = (int) j9;
        long j10 = j4 + (j9 >>> 32);
        iArr2[2] = (int) j10;
        long j11 = j2 + (j7 << 1) + (j10 >>> 32);
        iArr2[3] = (int) j11;
        a((int) (j11 >>> 32), iArr2);
    }

    public static int[] a(BigInteger bigInteger) {
        int[] iArrA = dg.a(bigInteger);
        if ((iArrA[3] >>> 1) >= 2147483646) {
            int[] iArr = a;
            if (dg.b(iArrA, iArr)) {
                dg.d(iArr, iArrA);
            }
        }
        return iArrA;
    }

    public static void b(int[] iArr) {
        long j = (iArr[0] & 4294967295L) - 1;
        iArr[0] = (int) j;
        long j2 = j >> 32;
        if (j2 != 0) {
            long j3 = j2 + (iArr[1] & 4294967295L);
            iArr[1] = (int) j3;
            long j4 = (j3 >> 32) + (iArr[2] & 4294967295L);
            iArr[2] = (int) j4;
            j2 = j4 >> 32;
        }
        iArr[3] = (int) (j2 + ((4294967295L & iArr[3]) - 2));
    }

    public static void a(int i, int[] iArr) {
        while (i != 0) {
            long j = i & 4294967295L;
            long j2 = (iArr[0] & 4294967295L) + j;
            iArr[0] = (int) j2;
            long j3 = j2 >> 32;
            if (j3 != 0) {
                long j4 = j3 + (iArr[1] & 4294967295L);
                iArr[1] = (int) j4;
                long j5 = (j4 >> 32) + (iArr[2] & 4294967295L);
                iArr[2] = (int) j5;
                j3 = j5 >> 32;
            }
            long j6 = j3 + (4294967295L & iArr[3]) + (j << 1);
            iArr[3] = (int) j6;
            i = (int) (j6 >> 32);
        }
    }

    public static void a(int[] iArr, int i, int[] iArr2) {
        int[] iArrC = dg.c();
        dg.c(iArr, iArrC);
        c(iArrC, iArr2);
        while (true) {
            i--;
            if (i <= 0) {
                return;
            }
            dg.c(iArr2, iArrC);
            c(iArrC, iArr2);
        }
    }

    public static void a(int[] iArr) {
        long j = (iArr[0] & 4294967295L) + 1;
        iArr[0] = (int) j;
        long j2 = j >> 32;
        if (j2 != 0) {
            long j3 = j2 + (iArr[1] & 4294967295L);
            iArr[1] = (int) j3;
            long j4 = (j3 >> 32) + (iArr[2] & 4294967295L);
            iArr[2] = (int) j4;
            j2 = j4 >> 32;
        }
        iArr[3] = (int) (j2 + (4294967295L & iArr[3]) + 2);
    }
}
