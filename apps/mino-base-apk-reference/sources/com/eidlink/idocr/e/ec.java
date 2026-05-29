package com.eidlink.idocr.e;

import java.math.BigInteger;

/* compiled from: SecP160R2Field.java */
/* loaded from: classes.dex */
public class ec {
    public static final int[] a = {-21389, -2, -1, -1, -1};
    public static final int[] b = {457489321, 42778, 1, 0, 0, -42778, -3, -1, -1, -1};
    public static final int[] c = {-457489321, -42779, -2, -1, -1, 42777, 2};

    public static void a(int[] iArr, int[] iArr2, int[] iArr3) {
        if (eg.a(iArr, iArr2, iArr3) != 0 || (iArr3[4] == -1 && eg.b(iArr3, a))) {
            ng.a(5, 21389, iArr3);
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
            ng.a(5, 21389, iArr2);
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
            ng.c(5, 21389, iArr3);
        }
    }

    public static void a(int[] iArr, int[] iArr2) {
        if (ng.d(5, iArr, iArr2) != 0 || (iArr2[4] == -1 && eg.b(iArr2, a))) {
            ng.a(5, 21389, iArr2);
        }
    }

    public static void c(int[] iArr, int[] iArr2) {
        if (eg.a(21389, eg.a(21389, iArr, 5, iArr, 0, iArr2, 0), iArr2, 0) != 0 || (iArr2[4] == -1 && eg.b(iArr2, a))) {
            ng.a(5, 21389, iArr2);
        }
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
        if ((i == 0 || eg.a(21389, i, iArr, 0) == 0) && !(iArr[4] == -1 && eg.b(iArr, a))) {
            return;
        }
        ng.a(5, 21389, iArr);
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
