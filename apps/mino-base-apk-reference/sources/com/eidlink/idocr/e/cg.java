package com.eidlink.idocr.e;

import java.util.Random;

/* compiled from: Mod.java */
/* loaded from: classes.dex */
public abstract class cg {
    public static int a(int i) {
        int i2 = 0;
        while ((i & 1) == 0) {
            i >>>= 1;
            i2++;
        }
        return i2;
    }

    public static void a(int[] iArr, int[] iArr2, int[] iArr3) {
        int length = iArr.length;
        if (ng.e(length, iArr2)) {
            throw new IllegalArgumentException("'x' cannot be 0");
        }
        int iA = 0;
        if (ng.d(length, iArr2)) {
            System.arraycopy(iArr2, 0, iArr3, 0, length);
            return;
        }
        int[] iArrA = ng.a(length, iArr2);
        int[] iArrA2 = ng.a(length);
        iArrA2[0] = 1;
        int iA2 = (1 & iArrA[0]) == 0 ? a(iArr, iArrA, length, iArrA2, 0) : 0;
        if (ng.d(length, iArrA)) {
            a(iArr, iA2, iArrA2, iArr3);
            return;
        }
        int[] iArrA3 = ng.a(length, iArr);
        int[] iArrA4 = ng.a(length);
        int i = length;
        while (true) {
            int i2 = i - 1;
            if (iArrA[i2] == 0 && iArrA3[i2] == 0) {
                i--;
            } else if (ng.c(i, iArrA, iArrA3)) {
                ng.e(i, iArrA3, iArrA);
                iA2 = a(iArr, iArrA, i, iArrA2, iA2 + (ng.e(length, iArrA4, iArrA2) - iA));
                if (ng.d(i, iArrA)) {
                    a(iArr, iA2, iArrA2, iArr3);
                    return;
                }
            } else {
                ng.e(i, iArrA, iArrA3);
                iA = a(iArr, iArrA3, i, iArrA4, iA + (ng.e(length, iArrA2, iArrA4) - iA2));
                if (ng.d(i, iArrA3)) {
                    a(iArr, iA, iArrA4, iArr3);
                    return;
                }
            }
        }
    }

    public static int[] a(int[] iArr) {
        int length = iArr.length;
        Random random = new Random();
        int[] iArrA = ng.a(length);
        int i = length - 1;
        int i2 = iArr[i];
        int i3 = i2 | (i2 >>> 1);
        int i4 = i3 | (i3 >>> 2);
        int i5 = i4 | (i4 >>> 4);
        int i6 = i5 | (i5 >>> 8);
        int i7 = i6 | (i6 >>> 16);
        do {
            for (int i8 = 0; i8 != length; i8++) {
                iArrA[i8] = random.nextInt();
            }
            iArrA[i] = iArrA[i] & i7;
        } while (ng.c(length, iArrA, iArr));
        return iArrA;
    }

    public static void a(int[] iArr, int i, int[] iArr2, int[] iArr3) {
        if (i < 0) {
            ng.a(iArr.length, iArr2, iArr, iArr3);
        } else {
            System.arraycopy(iArr2, 0, iArr3, 0, iArr.length);
        }
    }

    public static int a(int[] iArr, int[] iArr2, int i, int[] iArr3, int i2) {
        int i3;
        int iE;
        int length = iArr.length;
        int i4 = 0;
        while (true) {
            i3 = iArr2[0];
            if (i3 != 0) {
                break;
            }
            ng.d(i, iArr2, 0);
            i4 += 32;
        }
        int iA = a(i3);
        if (iA > 0) {
            ng.b(i, iArr2, iA, 0);
            i4 += iA;
        }
        for (int i5 = 0; i5 < i4; i5++) {
            if ((iArr3[0] & 1) != 0) {
                if (i2 < 0) {
                    iE = ng.a(length, iArr, iArr3);
                } else {
                    iE = ng.e(length, iArr, iArr3);
                }
                i2 += iE;
            }
            ng.c(length, iArr3, i2);
        }
        return i2;
    }
}
