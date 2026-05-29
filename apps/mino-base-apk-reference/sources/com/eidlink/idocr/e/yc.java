package com.eidlink.idocr.e;

import java.math.BigInteger;

/* compiled from: SecP256K1Field.java */
/* loaded from: classes.dex */
public class yc {
    public static final int[] a = {-977, -2, -1, -1, -1, -1, -1, -1};
    public static final int[] b = {954529, 1954, 1, 0, 0, 0, 0, 0, -1954, -3, -1, -1, -1, -1, -1, -1};
    public static final int[] c = {-954529, -1955, -2, -1, -1, -1, -1, -1, 1953, 2};

    public static void a(int[] iArr, int[] iArr2, int[] iArr3) {
        if (hg.a(iArr, iArr2, iArr3) != 0 || (iArr3[7] == -1 && hg.c(iArr3, a))) {
            ng.a(8, 977, iArr3);
        }
    }

    public static void b(int[] iArr, int[] iArr2, int[] iArr3) {
        int[] iArrC = hg.c();
        hg.c(iArr, iArr2, iArrC);
        c(iArrC, iArr3);
    }

    public static void c(int[] iArr, int[] iArr2, int[] iArr3) {
        if (hg.d(iArr, iArr2, iArr3) != 0 || (iArr3[15] == -1 && ng.c(16, iArr3, b))) {
            int[] iArr4 = c;
            if (ng.a(iArr4.length, iArr4, iArr3) != 0) {
                ng.b(16, iArr3, iArr4.length);
            }
        }
    }

    public static void d(int[] iArr, int[] iArr2) {
        int[] iArrC = hg.c();
        hg.d(iArr, iArrC);
        c(iArrC, iArr2);
    }

    public static void e(int[] iArr, int[] iArr2) {
        if (ng.a(8, iArr, 0, iArr2) != 0 || (iArr2[7] == -1 && hg.c(iArr2, a))) {
            ng.a(8, 977, iArr2);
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
            ng.c(8, 977, iArr3);
        }
    }

    public static void a(int[] iArr, int[] iArr2) {
        if (ng.d(8, iArr, iArr2) != 0 || (iArr2[7] == -1 && hg.c(iArr2, a))) {
            ng.a(8, 977, iArr2);
        }
    }

    public static void c(int[] iArr, int[] iArr2) {
        if (hg.a(977, hg.a(977, iArr, 8, iArr, 0, iArr2, 0), iArr2, 0) != 0 || (iArr2[7] == -1 && hg.c(iArr2, a))) {
            ng.a(8, 977, iArr2);
        }
    }

    public static int[] a(BigInteger bigInteger) {
        int[] iArrA = hg.a(bigInteger);
        if (iArrA[7] == -1) {
            int[] iArr = a;
            if (hg.c(iArrA, iArr)) {
                hg.e(iArr, iArrA);
            }
        }
        return iArrA;
    }

    public static void a(int i, int[] iArr) {
        if ((i == 0 || hg.a(977, i, iArr, 0) == 0) && !(iArr[7] == -1 && hg.c(iArr, a))) {
            return;
        }
        ng.a(8, 977, iArr);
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
}
