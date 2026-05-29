package com.eidlink.idocr.e;

import java.math.BigInteger;

/* compiled from: SecP224K1Field.java */
/* loaded from: classes.dex */
public class qc {
    public static final int[] a = {-6803, -2, -1, -1, -1, -1, -1};
    public static final int[] b = {46280809, 13606, 1, 0, 0, 0, 0, -13606, -3, -1, -1, -1, -1, -1};
    public static final int[] c = {-46280809, -13607, -2, -1, -1, -1, -1, 13605, 2};

    public static void a(int[] iArr, int[] iArr2, int[] iArr3) {
        if (gg.a(iArr, iArr2, iArr3) != 0 || (iArr3[6] == -1 && gg.c(iArr3, a))) {
            ng.a(7, 6803, iArr3);
        }
    }

    public static void b(int[] iArr, int[] iArr2, int[] iArr3) {
        int[] iArrB = gg.b();
        gg.c(iArr, iArr2, iArrB);
        c(iArrB, iArr3);
    }

    public static void c(int[] iArr, int[] iArr2, int[] iArr3) {
        if (gg.d(iArr, iArr2, iArr3) != 0 || (iArr3[13] == -1 && ng.c(14, iArr3, b))) {
            int[] iArr4 = c;
            if (ng.a(iArr4.length, iArr4, iArr3) != 0) {
                ng.b(14, iArr3, iArr4.length);
            }
        }
    }

    public static void d(int[] iArr, int[] iArr2) {
        int[] iArrB = gg.b();
        gg.d(iArr, iArrB);
        c(iArrB, iArr2);
    }

    public static void e(int[] iArr, int[] iArr2) {
        if (ng.a(7, iArr, 0, iArr2) != 0 || (iArr2[6] == -1 && gg.c(iArr2, a))) {
            ng.a(7, 6803, iArr2);
        }
    }

    public static void b(int[] iArr, int[] iArr2) {
        if (gg.b(iArr)) {
            gg.d(iArr2);
        } else {
            gg.e(a, iArr, iArr2);
        }
    }

    public static void d(int[] iArr, int[] iArr2, int[] iArr3) {
        if (gg.e(iArr, iArr2, iArr3) != 0) {
            ng.c(7, 6803, iArr3);
        }
    }

    public static void a(int[] iArr, int[] iArr2) {
        if (ng.d(7, iArr, iArr2) != 0 || (iArr2[6] == -1 && gg.c(iArr2, a))) {
            ng.a(7, 6803, iArr2);
        }
    }

    public static void c(int[] iArr, int[] iArr2) {
        if (gg.a(6803, gg.a(6803, iArr, 7, iArr, 0, iArr2, 0), iArr2, 0) != 0 || (iArr2[6] == -1 && gg.c(iArr2, a))) {
            ng.a(7, 6803, iArr2);
        }
    }

    public static int[] a(BigInteger bigInteger) {
        int[] iArrA = gg.a(bigInteger);
        if (iArrA[6] == -1 && gg.c(iArrA, a)) {
            ng.a(7, 6803, iArrA);
        }
        return iArrA;
    }

    public static void a(int i, int[] iArr) {
        if ((i == 0 || gg.a(6803, i, iArr, 0) == 0) && !(iArr[6] == -1 && gg.c(iArr, a))) {
            return;
        }
        ng.a(7, 6803, iArr);
    }

    public static void a(int[] iArr, int i, int[] iArr2) {
        int[] iArrB = gg.b();
        gg.d(iArr, iArrB);
        c(iArrB, iArr2);
        while (true) {
            i--;
            if (i <= 0) {
                return;
            }
            gg.d(iArr2, iArrB);
            c(iArrB, iArr2);
        }
    }
}
