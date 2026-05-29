package com.eidlink.idocr.e;

import androidx.media3.common.C;
import java.math.BigInteger;

/* compiled from: SecP160R1Field.java */
/* loaded from: classes.dex */
public class ac {
    public static final int[] a = {Integer.MAX_VALUE, -1, -1, -1, -1};
    public static final int[] b = {1, 1073741825, 0, 0, 0, -2, -2, -1, -1, -1};
    public static final int[] c = {-1, -1073741826, -1, -1, -1, 1, 1};

    public static void a(int[] iArr, int[] iArr2, int[] iArr3) {
        if (eg.a(iArr, iArr2, iArr3) != 0 || (iArr3[4] == -1 && eg.b(iArr3, a))) {
            ng.b(5, C.RATE_UNSET_INT, iArr3);
        }
    }

    public static void b(int[] iArr, int[] iArr2, int[] iArr3) {
        int[] iArrB = eg.b();
        eg.c(iArr, iArr2, iArrB);
        c(iArrB, iArr3);
    }

    public static void c(int[] iArr, int[] iArr2, int[] iArr3) {
        if (eg.d(iArr, iArr2, iArr3) != 0 || (iArr3[9] == -1 && ng.c(10, iArr3, b))) {
            int[] iArr4 = c;
            if (ng.a(iArr4.length, iArr4, iArr3) != 0) {
                ng.b(10, iArr3, iArr4.length);
            }
        }
    }

    public static void d(int[] iArr, int[] iArr2) {
        int[] iArrB = eg.b();
        eg.c(iArr, iArrB);
        c(iArrB, iArr2);
    }

    public static void e(int[] iArr, int[] iArr2) {
        if (ng.a(5, iArr, 0, iArr2) != 0 || (iArr2[4] == -1 && eg.b(iArr2, a))) {
            ng.b(5, C.RATE_UNSET_INT, iArr2);
        }
    }

    public static void b(int[] iArr, int[] iArr2) {
        if (eg.b(iArr)) {
            eg.d(iArr2);
        } else {
            eg.e(a, iArr, iArr2);
        }
    }

    public static void d(int[] iArr, int[] iArr2, int[] iArr3) {
        if (eg.e(iArr, iArr2, iArr3) != 0) {
            ng.d(5, C.RATE_UNSET_INT, iArr3);
        }
    }

    public static void a(int[] iArr, int[] iArr2) {
        if (ng.d(5, iArr, iArr2) != 0 || (iArr2[4] == -1 && eg.b(iArr2, a))) {
            ng.b(5, C.RATE_UNSET_INT, iArr2);
        }
    }

    public static void c(int[] iArr, int[] iArr2) {
        long j = iArr[5] & 4294967295L;
        long j2 = iArr[6] & 4294967295L;
        long j3 = iArr[7] & 4294967295L;
        long j4 = iArr[8] & 4294967295L;
        long j5 = iArr[9] & 4294967295L;
        long j6 = (iArr[0] & 4294967295L) + j + (j << 31) + 0;
        iArr2[0] = (int) j6;
        long j7 = (j6 >>> 32) + (iArr[1] & 4294967295L) + j2 + (j2 << 31);
        iArr2[1] = (int) j7;
        long j8 = (j7 >>> 32) + (iArr[2] & 4294967295L) + j3 + (j3 << 31);
        iArr2[2] = (int) j8;
        long j9 = (j8 >>> 32) + (iArr[3] & 4294967295L) + j4 + (j4 << 31);
        iArr2[3] = (int) j9;
        long j10 = (j9 >>> 32) + (4294967295L & iArr[4]) + j5 + (j5 << 31);
        iArr2[4] = (int) j10;
        a((int) (j10 >>> 32), iArr2);
    }

    public static int[] a(BigInteger bigInteger) {
        int[] iArrA = eg.a(bigInteger);
        if (iArrA[4] == -1) {
            int[] iArr = a;
            if (eg.b(iArrA, iArr)) {
                eg.d(iArr, iArrA);
            }
        }
        return iArrA;
    }

    public static void a(int i, int[] iArr) {
        if ((i == 0 || eg.b(C.RATE_UNSET_INT, i, iArr, 0) == 0) && !(iArr[4] == -1 && eg.b(iArr, a))) {
            return;
        }
        ng.b(5, C.RATE_UNSET_INT, iArr);
    }

    public static void a(int[] iArr, int i, int[] iArr2) {
        int[] iArrB = eg.b();
        eg.c(iArr, iArrB);
        c(iArrB, iArr2);
        while (true) {
            i--;
            if (i <= 0) {
                return;
            }
            eg.c(iArr2, iArrB);
            c(iArrB, iArr2);
        }
    }
}
