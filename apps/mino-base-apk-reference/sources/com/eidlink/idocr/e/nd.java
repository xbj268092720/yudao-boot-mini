package com.eidlink.idocr.e;

import java.math.BigInteger;

/* compiled from: SecT113Field.java */
/* loaded from: classes.dex */
public class nd {
    public static void a(long[] jArr, long[] jArr2, long[] jArr3) {
        jArr3[0] = jArr[0] ^ jArr2[0];
        jArr3[1] = jArr2[1] ^ jArr[1];
    }

    public static void b(long[] jArr, long[] jArr2, long[] jArr3) {
        jArr3[0] = jArr[0] ^ jArr2[0];
        jArr3[1] = jArr[1] ^ jArr2[1];
        jArr3[2] = jArr[2] ^ jArr2[2];
        jArr3[3] = jArr2[3] ^ jArr[3];
    }

    public static void c(long[] jArr, long[] jArr2) {
        if (dg.b(jArr)) {
            throw new IllegalStateException();
        }
        long[] jArrB = dg.b();
        long[] jArrB2 = dg.b();
        f(jArr, jArrB);
        d(jArrB, jArr, jArrB);
        f(jArrB, jArrB);
        d(jArrB, jArr, jArrB);
        a(jArrB, 3, jArrB2);
        d(jArrB2, jArrB, jArrB2);
        f(jArrB2, jArrB2);
        d(jArrB2, jArr, jArrB2);
        a(jArrB2, 7, jArrB);
        d(jArrB, jArrB2, jArrB);
        a(jArrB, 14, jArrB2);
        d(jArrB2, jArrB, jArrB2);
        a(jArrB2, 28, jArrB);
        d(jArrB, jArrB2, jArrB);
        a(jArrB, 56, jArrB2);
        d(jArrB2, jArrB, jArrB2);
        f(jArrB2, jArr2);
    }

    public static void d(long[] jArr, long[] jArr2, long[] jArr3) {
        long[] jArrD = dg.d();
        c(jArr, jArr2, jArrD);
        d(jArrD, jArr3);
    }

    public static void e(long[] jArr, long[] jArr2, long[] jArr3) {
        long[] jArrD = dg.d();
        c(jArr, jArr2, jArrD);
        b(jArr3, jArrD, jArr3);
    }

    public static void f(long[] jArr, long[] jArr2) {
        long[] jArrD = dg.d();
        b(jArr, jArrD);
        d(jArrD, jArr2);
    }

    public static void g(long[] jArr, long[] jArr2) {
        long[] jArrD = dg.d();
        b(jArr, jArrD);
        b(jArr2, jArrD, jArr2);
    }

    public static void a(long[] jArr, long[] jArr2) {
        jArr2[0] = jArr[0] ^ 1;
        jArr2[1] = jArr[1];
    }

    public static void d(long[] jArr, long[] jArr2) {
        long j = jArr[0];
        long j2 = jArr[1];
        long j3 = jArr[2];
        long j4 = jArr[3];
        long j5 = j3 ^ ((j4 >>> 40) ^ (j4 >>> 49));
        long j6 = j ^ ((j5 << 15) ^ (j5 << 24));
        long j7 = (j2 ^ ((j4 << 15) ^ (j4 << 24))) ^ ((j5 >>> 40) ^ (j5 >>> 49));
        long j8 = j7 >>> 49;
        jArr2[0] = (j6 ^ j8) ^ (j8 << 9);
        jArr2[1] = 562949953421311L & j7;
    }

    public static void e(long[] jArr, long[] jArr2) {
        long jA = bg.a(jArr[0]);
        long jA2 = bg.a(jArr[1]);
        long j = (4294967295L & jA) | (jA2 << 32);
        long j2 = (jA >>> 32) | (jA2 & (-4294967296L));
        jArr2[0] = ((j2 << 57) ^ j) ^ (j2 << 5);
        jArr2[1] = (j2 >>> 59) ^ (j2 >>> 7);
    }

    public static long[] a(BigInteger bigInteger) {
        long[] jArrB = dg.b(bigInteger);
        a(jArrB, 0);
        return jArrB;
    }

    public static void b(long[] jArr, long[] jArr2) {
        bg.a(jArr[0], jArr2, 0);
        bg.a(jArr[1], jArr2, 2);
    }

    public static void a(long[] jArr, int i) {
        int i2 = i + 1;
        long j = jArr[i2];
        long j2 = j >>> 49;
        jArr[i] = (j2 ^ (j2 << 9)) ^ jArr[i];
        jArr[i2] = j & 562949953421311L;
    }

    public static void a(long[] jArr, int i, long[] jArr2) {
        long[] jArrD = dg.d();
        b(jArr, jArrD);
        d(jArrD, jArr2);
        while (true) {
            i--;
            if (i <= 0) {
                return;
            }
            b(jArr2, jArrD);
            d(jArrD, jArr2);
        }
    }

    public static void a(long j, long j2, long[] jArr, int i) {
        long j3 = j2 << 1;
        long j4 = j3 ^ j2;
        long j5 = j3 << 1;
        long j6 = j4 << 1;
        long[] jArr2 = {0, j2, j3, j4, j5, j5 ^ j2, j6, j6 ^ j2};
        long j7 = jArr2[((int) j) & 7];
        long j8 = 0;
        int i2 = 48;
        do {
            int i3 = (int) (j >>> i2);
            long j9 = (jArr2[i3 & 7] ^ (jArr2[(i3 >>> 3) & 7] << 3)) ^ (jArr2[(i3 >>> 6) & 7] << 6);
            j7 ^= j9 << i2;
            j8 ^= j9 >>> (-i2);
            i2 -= 9;
        } while (i2 > 0);
        jArr[i] = 144115188075855871L & j7;
        jArr[i + 1] = (((((j & 72198606942111744L) & ((j2 << 7) >> 63)) >>> 8) ^ j8) << 7) ^ (j7 >>> 57);
    }

    public static void c(long[] jArr, long[] jArr2, long[] jArr3) {
        long j = jArr[0];
        long j2 = ((jArr[1] << 7) ^ (j >>> 57)) & 144115188075855871L;
        long j3 = j & 144115188075855871L;
        long j4 = jArr2[0];
        long j5 = ((jArr2[1] << 7) ^ (j4 >>> 57)) & 144115188075855871L;
        long j6 = 144115188075855871L & j4;
        long[] jArr4 = new long[6];
        a(j3, j6, jArr4, 0);
        a(j2, j5, jArr4, 2);
        a(j3 ^ j2, j6 ^ j5, jArr4, 4);
        long j7 = jArr4[1] ^ jArr4[2];
        long j8 = jArr4[0];
        long j9 = jArr4[3];
        long j10 = (jArr4[4] ^ j8) ^ j7;
        long j11 = j7 ^ (jArr4[5] ^ j9);
        jArr3[0] = j8 ^ (j10 << 57);
        jArr3[1] = (j10 >>> 7) ^ (j11 << 50);
        jArr3[2] = (j11 >>> 14) ^ (j9 << 43);
        jArr3[3] = j9 >>> 21;
    }
}
