package com.eidlink.idocr.e;

import androidx.core.app.FrameMetricsAggregator;
import java.math.BigInteger;

/* compiled from: SecP521R1Field.java */
/* loaded from: classes.dex */
public class kd {
    public static final int[] a = {-1, -1, -1, -1, -1, -1, -1, -1, -1, -1, -1, -1, -1, -1, -1, -1, FrameMetricsAggregator.EVERY_DURATION};

    public static void a(int[] iArr, int[] iArr2, int[] iArr3) {
        int iA = ng.a(16, iArr, iArr2, iArr3) + iArr[16] + iArr2[16];
        if (iA > 511 || (iA == 511 && ng.b(16, iArr3, a))) {
            iA = (iA + ng.c(16, iArr3)) & FrameMetricsAggregator.EVERY_DURATION;
        }
        iArr3[16] = iA;
    }

    public static void b(int[] iArr, int[] iArr2, int[] iArr3) {
        lg.a(iArr, iArr2, iArr3);
        int i = iArr[16];
        int i2 = iArr2[16];
        iArr3[32] = ng.a(16, i, iArr2, i2, iArr, iArr3, 16) + (i * i2);
    }

    public static void c(int[] iArr, int[] iArr2, int[] iArr3) {
        int[] iArrA = ng.a(33);
        b(iArr, iArr2, iArrA);
        d(iArrA, iArr3);
    }

    public static void d(int[] iArr, int[] iArr2) {
        int i = iArr[32];
        int iA = (ng.a(16, iArr, 16, 9, i, iArr2, 0) >>> 23) + (i >>> 9) + ng.a(16, iArr, iArr2);
        if (iA > 511 || (iA == 511 && ng.b(16, iArr2, a))) {
            iA = (iA + ng.c(16, iArr2)) & FrameMetricsAggregator.EVERY_DURATION;
        }
        iArr2[16] = iA;
    }

    public static void e(int[] iArr, int[] iArr2) {
        int[] iArrA = ng.a(33);
        b(iArr, iArrA);
        d(iArrA, iArr2);
    }

    public static void f(int[] iArr, int[] iArr2) {
        int i = iArr[16];
        iArr2[16] = (ng.a(16, iArr, i << 23, iArr2) | (i << 1)) & FrameMetricsAggregator.EVERY_DURATION;
    }

    public static void c(int[] iArr, int[] iArr2) {
        if (ng.e(17, iArr)) {
            ng.g(17, iArr2);
        } else {
            ng.c(17, a, iArr, iArr2);
        }
    }

    public static void b(int[] iArr, int[] iArr2) {
        lg.a(iArr, iArr2);
        int i = iArr[16];
        iArr2[32] = ng.a(16, i << 1, iArr, 0, iArr2, 16) + (i * i);
    }

    public static void a(int[] iArr, int[] iArr2) {
        int iD = ng.d(16, iArr, iArr2) + iArr[16];
        if (iD > 511 || (iD == 511 && ng.b(16, iArr2, a))) {
            iD = (iD + ng.c(16, iArr2)) & FrameMetricsAggregator.EVERY_DURATION;
        }
        iArr2[16] = iD;
    }

    public static void d(int[] iArr, int[] iArr2, int[] iArr3) {
        int iC = (ng.c(16, iArr, iArr2, iArr3) + iArr[16]) - iArr2[16];
        if (iC < 0) {
            iC = (iC + ng.b(16, iArr3)) & FrameMetricsAggregator.EVERY_DURATION;
        }
        iArr3[16] = iC;
    }

    public static int[] a(BigInteger bigInteger) {
        int[] iArrA = ng.a(521, bigInteger);
        if (ng.b(17, iArrA, a)) {
            ng.g(17, iArrA);
        }
        return iArrA;
    }

    public static void a(int[] iArr) {
        int i = iArr[16];
        int iB = ng.b(16, i >>> 9, iArr) + (i & FrameMetricsAggregator.EVERY_DURATION);
        if (iB > 511 || (iB == 511 && ng.b(16, iArr, a))) {
            iB = (iB + ng.c(16, iArr)) & FrameMetricsAggregator.EVERY_DURATION;
        }
        iArr[16] = iB;
    }

    public static void a(int[] iArr, int i, int[] iArr2) {
        int[] iArrA = ng.a(33);
        b(iArr, iArrA);
        d(iArrA, iArr2);
        while (true) {
            i--;
            if (i <= 0) {
                return;
            }
            b(iArr2, iArrA);
            d(iArrA, iArr2);
        }
    }
}
