package com.eidlink.idocr.e;

import java.math.BigInteger;

/* compiled from: SecP192R1Field.java */
/* loaded from: classes.dex */
public class mc {
    public static final int[] a = {-1, -1, -2, -1, -1, -1};
    public static final int[] b = {1, 0, 2, 0, 1, 0, -2, -1, -3, -1, -1, -1};
    public static final int[] c = {-1, -1, -3, -1, -2, -1, 1, 0, 2};

    public static void a(int[] iArr, int[] iArr2, int[] iArr3) {
        if (fg.a(iArr, iArr2, iArr3) != 0 || (iArr3[5] == -1 && fg.b(iArr3, a))) {
            a(iArr3);
        }
    }

    public static void b(int[] iArr, int[] iArr2, int[] iArr3) {
        int[] iArrC = fg.c();
        fg.c(iArr, iArr2, iArrC);
        c(iArrC, iArr3);
    }

    public static void c(int[] iArr, int[] iArr2, int[] iArr3) {
        if (fg.d(iArr, iArr2, iArr3) != 0 || (iArr3[11] == -1 && ng.c(12, iArr3, b))) {
            int[] iArr4 = c;
            if (ng.a(iArr4.length, iArr4, iArr3) != 0) {
                ng.b(12, iArr3, iArr4.length);
            }
        }
    }

    public static void d(int[] iArr, int[] iArr2) {
        int[] iArrC = fg.c();
        fg.c(iArr, iArrC);
        c(iArrC, iArr2);
    }

    public static void e(int[] iArr, int[] iArr2) {
        if (ng.a(6, iArr, 0, iArr2) != 0 || (iArr2[5] == -1 && fg.b(iArr2, a))) {
            a(iArr2);
        }
    }

    public static void b(int[] iArr, int[] iArr2) {
        if (fg.b(iArr)) {
            fg.d(iArr2);
        } else {
            fg.e(a, iArr, iArr2);
        }
    }

    public static void d(int[] iArr, int[] iArr2, int[] iArr3) {
        if (fg.e(iArr, iArr2, iArr3) != 0) {
            b(iArr3);
        }
    }

    public static void a(int[] iArr, int[] iArr2) {
        if (ng.d(6, iArr, iArr2) != 0 || (iArr2[5] == -1 && fg.b(iArr2, a))) {
            a(iArr2);
        }
    }

    public static void c(int[] iArr, int[] iArr2) {
        long j = iArr[6] & 4294967295L;
        long j2 = iArr[7] & 4294967295L;
        long j3 = (iArr[10] & 4294967295L) + j;
        long j4 = (iArr[11] & 4294967295L) + j2;
        long j5 = (iArr[0] & 4294967295L) + j3 + 0;
        int i = (int) j5;
        long j6 = (j5 >> 32) + (iArr[1] & 4294967295L) + j4;
        int i2 = (int) j6;
        iArr2[1] = i2;
        long j7 = j3 + (iArr[8] & 4294967295L);
        long j8 = j4 + (iArr[9] & 4294967295L);
        long j9 = (j6 >> 32) + (iArr[2] & 4294967295L) + j7;
        long j10 = j9 & 4294967295L;
        long j11 = (j9 >> 32) + (iArr[3] & 4294967295L) + j8;
        iArr2[3] = (int) j11;
        long j12 = (j11 >> 32) + (iArr[4] & 4294967295L) + (j7 - j);
        iArr2[4] = (int) j12;
        long j13 = (j12 >> 32) + (iArr[5] & 4294967295L) + (j8 - j2);
        iArr2[5] = (int) j13;
        long j14 = j13 >> 32;
        long j15 = j10 + j14;
        long j16 = j14 + (i & 4294967295L);
        iArr2[0] = (int) j16;
        long j17 = j16 >> 32;
        if (j17 != 0) {
            long j18 = j17 + (4294967295L & i2);
            iArr2[1] = (int) j18;
            j15 += j18 >> 32;
        }
        iArr2[2] = (int) j15;
        if (((j15 >> 32) == 0 || ng.b(6, iArr2, 3) == 0) && !(iArr2[5] == -1 && fg.b(iArr2, a))) {
            return;
        }
        a(iArr2);
    }

    public static int[] a(BigInteger bigInteger) {
        int[] iArrA = fg.a(bigInteger);
        if (iArrA[5] == -1) {
            int[] iArr = a;
            if (fg.b(iArrA, iArr)) {
                fg.d(iArr, iArrA);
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
            j2 = j3 >> 32;
        }
        long j4 = j2 + ((4294967295L & iArr[2]) - 1);
        iArr[2] = (int) j4;
        if ((j4 >> 32) != 0) {
            ng.a(6, iArr, 3);
        }
    }

    public static void a(int i, int[] iArr) {
        long j;
        if (i != 0) {
            long j2 = i & 4294967295L;
            long j3 = (iArr[0] & 4294967295L) + j2 + 0;
            iArr[0] = (int) j3;
            long j4 = j3 >> 32;
            if (j4 != 0) {
                long j5 = j4 + (iArr[1] & 4294967295L);
                iArr[1] = (int) j5;
                j4 = j5 >> 32;
            }
            long j6 = j4 + (4294967295L & iArr[2]) + j2;
            iArr[2] = (int) j6;
            j = j6 >> 32;
        } else {
            j = 0;
        }
        if ((j == 0 || ng.b(6, iArr, 3) == 0) && !(iArr[5] == -1 && fg.b(iArr, a))) {
            return;
        }
        a(iArr);
    }

    public static void a(int[] iArr, int i, int[] iArr2) {
        int[] iArrC = fg.c();
        fg.c(iArr, iArrC);
        c(iArrC, iArr2);
        while (true) {
            i--;
            if (i <= 0) {
                return;
            }
            fg.c(iArr2, iArrC);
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
            j2 = j3 >> 32;
        }
        long j4 = j2 + (4294967295L & iArr[2]) + 1;
        iArr[2] = (int) j4;
        if ((j4 >> 32) != 0) {
            ng.b(6, iArr, 3);
        }
    }
}
