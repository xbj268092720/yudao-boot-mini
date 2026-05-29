package com.eidlink.idocr.e;

import java.math.BigInteger;

/* compiled from: SecP192K1Field.java */
/* loaded from: classes.dex */
public class ic {
    public static final int[] a = {-4553, -2, -1, -1, -1, -1};
    public static final int[] b = {20729809, 9106, 1, 0, 0, 0, -9106, -3, -1, -1, -1, -1};
    public static final int[] c = {-20729809, -9107, -2, -1, -1, -1, 9105, 2};

    public static void a(int[] iArr, int[] iArr2, int[] iArr3) {
        if (fg.a(iArr, iArr2, iArr3) != 0 || (iArr3[5] == -1 && fg.b(iArr3, a))) {
            ng.a(6, 4553, iArr3);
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
            ng.a(6, 4553, iArr2);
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
            ng.c(6, 4553, iArr3);
        }
    }

    public static void a(int[] iArr, int[] iArr2) {
        if (ng.d(6, iArr, iArr2) != 0 || (iArr2[5] == -1 && fg.b(iArr2, a))) {
            ng.a(6, 4553, iArr2);
        }
    }

    public static void c(int[] iArr, int[] iArr2) {
        if (fg.a(4553, fg.a(4553, iArr, 6, iArr, 0, iArr2, 0), iArr2, 0) != 0 || (iArr2[5] == -1 && fg.b(iArr2, a))) {
            ng.a(6, 4553, iArr2);
        }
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

    public static void a(int i, int[] iArr) {
        if ((i == 0 || fg.a(4553, i, iArr, 0) == 0) && !(iArr[5] == -1 && fg.b(iArr, a))) {
            return;
        }
        ng.a(6, 4553, iArr);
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
}
