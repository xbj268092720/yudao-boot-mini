package com.eidlink.idocr.e;

import java.math.BigInteger;

/* compiled from: SecT571Field.java */
/* loaded from: classes.dex */
public class jf {
    public static final long[] a = {3161836309350906777L, -7642453882179322845L, -3821226941089661423L, 7312758566309945096L, -556661012383879292L, 8945041530681231562L, -4750851271514160027L, 6847946401097695794L, 541669439031730457L};

    public static void a(long[] jArr, long[] jArr2, long[] jArr3) {
        for (int i = 0; i < 9; i++) {
            jArr3[i] = jArr[i] ^ jArr2[i];
        }
    }

    public static void b(long[] jArr, long[] jArr2, long[] jArr3) {
        for (int i = 0; i < 9; i++) {
            jArr3[i] = jArr3[i] ^ (jArr[i] ^ jArr2[i]);
        }
    }

    public static void c(long[] jArr, long[] jArr2, long[] jArr3) {
        for (int i = 0; i < 18; i++) {
            jArr3[i] = jArr[i] ^ jArr2[i];
        }
    }

    public static void d(long[] jArr, long[] jArr2) {
        long j = jArr[9];
        long j2 = jArr[17];
        long j3 = (((j ^ (j2 >>> 59)) ^ (j2 >>> 57)) ^ (j2 >>> 54)) ^ (j2 >>> 49);
        long j4 = (j2 << 15) ^ (((jArr[8] ^ (j2 << 5)) ^ (j2 << 7)) ^ (j2 << 10));
        for (int i = 16; i >= 10; i--) {
            long j5 = jArr[i];
            jArr2[i - 8] = (((j4 ^ (j5 >>> 59)) ^ (j5 >>> 57)) ^ (j5 >>> 54)) ^ (j5 >>> 49);
            j4 = (((jArr[i - 9] ^ (j5 << 5)) ^ (j5 << 7)) ^ (j5 << 10)) ^ (j5 << 15);
        }
        jArr2[1] = (((j4 ^ (j3 >>> 59)) ^ (j3 >>> 57)) ^ (j3 >>> 54)) ^ (j3 >>> 49);
        long j6 = (j3 << 15) ^ (((jArr[0] ^ (j3 << 5)) ^ (j3 << 7)) ^ (j3 << 10));
        long j7 = jArr2[8];
        long j8 = j7 >>> 59;
        jArr2[0] = (((j6 ^ j8) ^ (j8 << 2)) ^ (j8 << 5)) ^ (j8 << 10);
        jArr2[8] = 576460752303423487L & j7;
    }

    public static void e(long[] jArr, long[] jArr2) {
        long[] jArrA = mg.a();
        long[] jArrA2 = mg.a();
        int i = 0;
        for (int i2 = 0; i2 < 4; i2++) {
            int i3 = i + 1;
            long jA = bg.a(jArr[i]);
            i = i3 + 1;
            long jA2 = bg.a(jArr[i3]);
            jArrA[i2] = (4294967295L & jA) | (jA2 << 32);
            jArrA2[i2] = (jA >>> 32) | ((-4294967296L) & jA2);
        }
        long jA3 = bg.a(jArr[i]);
        jArrA[4] = 4294967295L & jA3;
        jArrA2[4] = jA3 >>> 32;
        f(jArrA2, a, jArr2);
        a(jArr2, jArrA, jArr2);
    }

    public static void f(long[] jArr, long[] jArr2, long[] jArr3) {
        long[] jArrB = mg.b();
        d(jArr, jArr2, jArrB);
        d(jArrB, jArr3);
    }

    public static void g(long[] jArr, long[] jArr2, long[] jArr3) {
        long[] jArrB = mg.b();
        d(jArr, jArr2, jArrB);
        c(jArr3, jArrB, jArr3);
    }

    public static void h(long[] jArr, long[] jArr2, long[] jArr3) {
        long[] jArrB = mg.b();
        e(jArr, jArr2, jArrB);
        d(jArrB, jArr3);
    }

    public static void i(long[] jArr, long[] jArr2, long[] jArr3) {
        long[] jArrB = mg.b();
        e(jArr, jArr2, jArrB);
        c(jArr3, jArrB, jArr3);
    }

    public static void a(long[] jArr, int i, long[] jArr2, int i2, long[] jArr3, int i3) {
        for (int i4 = 0; i4 < 9; i4++) {
            jArr3[i3 + i4] = jArr[i + i4] ^ jArr2[i2 + i4];
        }
    }

    public static void b(long[] jArr, int i, long[] jArr2, int i2, long[] jArr3, int i3) {
        for (int i4 = 0; i4 < 9; i4++) {
            int i5 = i3 + i4;
            jArr3[i5] = jArr3[i5] ^ (jArr[i + i4] ^ jArr2[i2 + i4]);
        }
    }

    public static void c(long[] jArr, long[] jArr2) {
        if (mg.b(jArr)) {
            throw new IllegalStateException();
        }
        long[] jArrA = mg.a();
        long[] jArrA2 = mg.a();
        long[] jArrA3 = mg.a();
        f(jArr, jArrA3);
        f(jArrA3, jArrA);
        f(jArrA, jArrA2);
        f(jArrA, jArrA2, jArrA);
        a(jArrA, 2, jArrA2);
        f(jArrA, jArrA2, jArrA);
        f(jArrA, jArrA3, jArrA);
        a(jArrA, 5, jArrA2);
        f(jArrA, jArrA2, jArrA);
        a(jArrA2, 5, jArrA2);
        f(jArrA, jArrA2, jArrA);
        a(jArrA, 15, jArrA2);
        f(jArrA, jArrA2, jArrA3);
        a(jArrA3, 30, jArrA);
        a(jArrA, 30, jArrA2);
        f(jArrA, jArrA2, jArrA);
        a(jArrA, 60, jArrA2);
        f(jArrA, jArrA2, jArrA);
        a(jArrA2, 60, jArrA2);
        f(jArrA, jArrA2, jArrA);
        a(jArrA, 180, jArrA2);
        f(jArrA, jArrA2, jArrA);
        a(jArrA2, 180, jArrA2);
        f(jArrA, jArrA2, jArrA);
        f(jArrA, jArrA3, jArr2);
    }

    public static void a(long[] jArr, long[] jArr2) {
        jArr2[0] = jArr[0] ^ 1;
        for (int i = 1; i < 9; i++) {
            jArr2[i] = jArr[i];
        }
    }

    public static void b(long[] jArr, long[] jArr2) {
        for (int i = 0; i < 9; i++) {
            bg.a(jArr[i], jArr2, i << 1);
        }
    }

    public static void f(long[] jArr, long[] jArr2) {
        long[] jArrB = mg.b();
        b(jArr, jArrB);
        d(jArrB, jArr2);
    }

    public static void g(long[] jArr, long[] jArr2) {
        long[] jArrB = mg.b();
        b(jArr, jArrB);
        c(jArr2, jArrB, jArr2);
    }

    public static long[] a(BigInteger bigInteger) {
        long[] jArrA = mg.a(bigInteger);
        a(jArrA, 0);
        return jArrA;
    }

    public static long[] a(long[] jArr) {
        long[] jArr2 = new long[288];
        int i = 0;
        System.arraycopy(jArr, 0, jArr2, 9, 9);
        int i2 = 7;
        while (i2 > 0) {
            int i3 = i + 18;
            ng.a(9, jArr2, i3 >>> 1, 0L, jArr2, i3);
            a(jArr2, i3);
            a(jArr2, 9, jArr2, i3, jArr2, i3 + 9);
            i2--;
            i = i3;
        }
        ng.a(144, jArr2, 0, 4, 0L, jArr2, 144);
        return jArr2;
    }

    public static void e(long[] jArr, long[] jArr2, long[] jArr3) {
        for (int i = 56; i >= 0; i -= 8) {
            for (int i2 = 1; i2 < 9; i2 += 2) {
                int i3 = (int) (jArr[i2] >>> i);
                b(jArr2, (i3 & 15) * 9, jArr2, (((i3 >>> 4) & 15) + 16) * 9, jArr3, i2 - 1);
            }
            ng.a(16, jArr3, 0, 8, 0L);
        }
        for (int i4 = 56; i4 >= 0; i4 -= 8) {
            for (int i5 = 0; i5 < 9; i5 += 2) {
                int i6 = (int) (jArr[i5] >>> i4);
                b(jArr2, (i6 & 15) * 9, jArr2, (((i6 >>> 4) & 15) + 16) * 9, jArr3, i5);
            }
            if (i4 > 0) {
                ng.a(18, jArr3, 0, 8, 0L);
            }
        }
    }

    public static void d(long[] jArr, long[] jArr2, long[] jArr3) {
        e(jArr, a(jArr2), jArr3);
    }

    public static void a(long[] jArr, int i) {
        int i2 = i + 8;
        long j = jArr[i2];
        long j2 = j >>> 59;
        jArr[i] = ((j2 << 10) ^ (((j2 << 2) ^ j2) ^ (j2 << 5))) ^ jArr[i];
        jArr[i2] = j & 576460752303423487L;
    }

    public static void a(long[] jArr, int i, long[] jArr2) {
        long[] jArrB = mg.b();
        b(jArr, jArrB);
        d(jArrB, jArr2);
        while (true) {
            i--;
            if (i <= 0) {
                return;
            }
            b(jArr2, jArrB);
            d(jArrB, jArr2);
        }
    }
}
