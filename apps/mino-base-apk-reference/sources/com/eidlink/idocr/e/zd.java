package com.eidlink.idocr.e;

import java.math.BigInteger;

/* compiled from: SecT163Field.java */
/* loaded from: classes.dex */
public class zd {
    public static final long[] a = {-5270498306774157648L, 5270498306774195053L, 19634136210L};

    public static void a(long[] jArr, long[] jArr2, long[] jArr3) {
        jArr3[0] = jArr[0] ^ jArr2[0];
        jArr3[1] = jArr[1] ^ jArr2[1];
        jArr3[2] = jArr2[2] ^ jArr[2];
    }

    public static void b(long[] jArr, long[] jArr2, long[] jArr3) {
        jArr3[0] = jArr[0] ^ jArr2[0];
        jArr3[1] = jArr[1] ^ jArr2[1];
        jArr3[2] = jArr[2] ^ jArr2[2];
        jArr3[3] = jArr[3] ^ jArr2[3];
        jArr3[4] = jArr[4] ^ jArr2[4];
        jArr3[5] = jArr2[5] ^ jArr[5];
    }

    public static void c(long[] jArr, long[] jArr2) {
        if (fg.b(jArr)) {
            throw new IllegalStateException();
        }
        long[] jArrB = fg.b();
        long[] jArrB2 = fg.b();
        f(jArr, jArrB);
        a(jArrB, 1, jArrB2);
        d(jArrB, jArrB2, jArrB);
        a(jArrB2, 1, jArrB2);
        d(jArrB, jArrB2, jArrB);
        a(jArrB, 3, jArrB2);
        d(jArrB, jArrB2, jArrB);
        a(jArrB2, 3, jArrB2);
        d(jArrB, jArrB2, jArrB);
        a(jArrB, 9, jArrB2);
        d(jArrB, jArrB2, jArrB);
        a(jArrB2, 9, jArrB2);
        d(jArrB, jArrB2, jArrB);
        a(jArrB, 27, jArrB2);
        d(jArrB, jArrB2, jArrB);
        a(jArrB2, 27, jArrB2);
        d(jArrB, jArrB2, jArrB);
        a(jArrB, 81, jArrB2);
        d(jArrB, jArrB2, jArr2);
    }

    public static void d(long[] jArr, long[] jArr2, long[] jArr3) {
        long[] jArrD = fg.d();
        c(jArr, jArr2, jArrD);
        d(jArrD, jArr3);
    }

    public static void e(long[] jArr, long[] jArr2, long[] jArr3) {
        long[] jArrD = fg.d();
        c(jArr, jArr2, jArrD);
        b(jArr3, jArrD, jArr3);
    }

    public static void f(long[] jArr, long[] jArr2) {
        long[] jArrD = fg.d();
        b(jArr, jArrD);
        d(jArrD, jArr2);
    }

    public static void g(long[] jArr, long[] jArr2) {
        long[] jArrD = fg.d();
        b(jArr, jArrD);
        b(jArr2, jArrD, jArr2);
    }

    public static void a(long[] jArr, long[] jArr2) {
        jArr2[0] = jArr[0] ^ 1;
        jArr2[1] = jArr[1];
        jArr2[2] = jArr[2];
    }

    public static void d(long[] jArr, long[] jArr2) {
        long j = jArr[0];
        long j2 = jArr[1];
        long j3 = jArr[2];
        long j4 = jArr[3];
        long j5 = jArr[4];
        long j6 = jArr[5];
        long j7 = j4 ^ ((((j6 >>> 35) ^ (j6 >>> 32)) ^ (j6 >>> 29)) ^ (j6 >>> 28));
        long j8 = (j3 ^ ((((j6 << 29) ^ (j6 << 32)) ^ (j6 << 35)) ^ (j6 << 36))) ^ ((j5 >>> 28) ^ (((j5 >>> 35) ^ (j5 >>> 32)) ^ (j5 >>> 29)));
        long j9 = j ^ ((((j7 << 29) ^ (j7 << 32)) ^ (j7 << 35)) ^ (j7 << 36));
        long j10 = (j2 ^ ((((j5 << 29) ^ (j5 << 32)) ^ (j5 << 35)) ^ (j5 << 36))) ^ ((j7 >>> 28) ^ (((j7 >>> 35) ^ (j7 >>> 32)) ^ (j7 >>> 29)));
        long j11 = j8 >>> 35;
        jArr2[0] = (((j9 ^ j11) ^ (j11 << 3)) ^ (j11 << 6)) ^ (j11 << 7);
        jArr2[1] = j10;
        jArr2[2] = 34359738367L & j8;
    }

    public static void e(long[] jArr, long[] jArr2) {
        long[] jArrB = fg.b();
        long jA = bg.a(jArr[0]);
        long jA2 = bg.a(jArr[1]);
        long j = (jA & 4294967295L) | (jA2 << 32);
        jArrB[0] = (jA >>> 32) | (jA2 & (-4294967296L));
        long jA3 = bg.a(jArr[2]);
        jArrB[1] = jA3 >>> 32;
        d(jArrB, a, jArr2);
        jArr2[0] = jArr2[0] ^ j;
        jArr2[1] = jArr2[1] ^ (jA3 & 4294967295L);
    }

    public static long[] a(BigInteger bigInteger) {
        long[] jArrB = fg.b(bigInteger);
        a(jArrB, 0);
        return jArrB;
    }

    public static void b(long[] jArr, long[] jArr2) {
        bg.a(jArr[0], jArr2, 0);
        bg.a(jArr[1], jArr2, 2);
        jArr2[4] = bg.b((int) jArr[2]);
        jArr2[5] = bg.c((int) (r0 >>> 32)) & 4294967295L;
    }

    public static void a(long[] jArr, int i) {
        int i2 = i + 2;
        long j = jArr[i2];
        long j2 = j >>> 35;
        jArr[i] = ((j2 << 7) ^ (((j2 << 3) ^ j2) ^ (j2 << 6))) ^ jArr[i];
        jArr[i2] = j & 34359738367L;
    }

    public static void a(long[] jArr, int i, long[] jArr2) {
        long[] jArrD = fg.d();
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

    public static void a(long[] jArr) {
        long j = jArr[0];
        long j2 = jArr[1];
        long j3 = jArr[2];
        long j4 = jArr[3];
        long j5 = jArr[4];
        long j6 = jArr[5];
        jArr[0] = j ^ (j2 << 55);
        jArr[1] = (j2 >>> 9) ^ (j3 << 46);
        jArr[2] = (j3 >>> 18) ^ (j4 << 37);
        jArr[3] = (j4 >>> 27) ^ (j5 << 28);
        jArr[4] = (j5 >>> 36) ^ (j6 << 19);
        jArr[5] = j6 >>> 45;
    }

    public static void a(long j, long j2, long[] jArr, int i) {
        long j3 = j2 << 1;
        long j4 = j3 ^ j2;
        long j5 = j3 << 1;
        long j6 = j4 << 1;
        long[] jArr2 = {0, j2, j3, j4, j5, j5 ^ j2, j6, j6 ^ j2};
        long j7 = jArr2[((int) j) & 3];
        long j8 = 0;
        int i2 = 47;
        do {
            int i3 = (int) (j >>> i2);
            long j9 = (jArr2[i3 & 7] ^ (jArr2[(i3 >>> 3) & 7] << 3)) ^ (jArr2[(i3 >>> 6) & 7] << 6);
            j7 ^= j9 << i2;
            j8 ^= j9 >>> (-i2);
            i2 -= 9;
        } while (i2 > 0);
        jArr[i] = 36028797018963967L & j7;
        jArr[i + 1] = (j7 >>> 55) ^ (j8 << 9);
    }

    public static void c(long[] jArr, long[] jArr2, long[] jArr3) {
        long j = jArr[0];
        long j2 = jArr[1];
        long j3 = (jArr[2] << 18) ^ (j2 >>> 46);
        long j4 = ((j2 << 9) ^ (j >>> 55)) & 36028797018963967L;
        long j5 = j & 36028797018963967L;
        long j6 = jArr2[0];
        long j7 = jArr2[1];
        long j8 = (j7 >>> 46) ^ (jArr2[2] << 18);
        long j9 = ((j6 >>> 55) ^ (j7 << 9)) & 36028797018963967L;
        long j10 = j6 & 36028797018963967L;
        long[] jArr4 = new long[10];
        a(j5, j10, jArr4, 0);
        a(j3, j8, jArr4, 2);
        long j11 = (j5 ^ j4) ^ j3;
        long j12 = (j10 ^ j9) ^ j8;
        a(j11, j12, jArr4, 4);
        long j13 = (j4 << 1) ^ (j3 << 2);
        long j14 = (j9 << 1) ^ (j8 << 2);
        a(j5 ^ j13, j10 ^ j14, jArr4, 6);
        a(j11 ^ j13, j12 ^ j14, jArr4, 8);
        long j15 = jArr4[6];
        long j16 = jArr4[8] ^ j15;
        long j17 = jArr4[7];
        long j18 = jArr4[9] ^ j17;
        long j19 = (j16 << 1) ^ j15;
        long j20 = jArr4[0];
        long j21 = jArr4[1];
        long j22 = (j21 ^ j20) ^ jArr4[4];
        long j23 = j21 ^ jArr4[5];
        long j24 = jArr4[2];
        long j25 = ((j19 ^ j20) ^ (j24 << 4)) ^ (j24 << 1);
        long j26 = jArr4[3];
        long j27 = (((j22 ^ ((j16 ^ (j18 << 1)) ^ j17)) ^ (j26 << 4)) ^ (j26 << 1)) ^ (j25 >>> 55);
        long j28 = (j23 ^ j18) ^ (j27 >>> 55);
        long j29 = j27 & 36028797018963967L;
        long j30 = ((j25 & 36028797018963967L) >>> 1) ^ ((j29 & 1) << 54);
        long j31 = j30 ^ (j30 << 1);
        long j32 = j31 ^ (j31 << 2);
        long j33 = j32 ^ (j32 << 4);
        long j34 = j33 ^ (j33 << 8);
        long j35 = j34 ^ (j34 << 16);
        long j36 = (j35 ^ (j35 << 32)) & 36028797018963967L;
        long j37 = ((j29 >>> 1) ^ ((j28 & 1) << 54)) ^ (j36 >>> 54);
        long j38 = j37 ^ (j37 << 1);
        long j39 = j38 ^ (j38 << 2);
        long j40 = j39 ^ (j39 << 4);
        long j41 = j40 ^ (j40 << 8);
        long j42 = j41 ^ (j41 << 16);
        long j43 = (j42 ^ (j42 << 32)) & 36028797018963967L;
        long j44 = (j28 >>> 1) ^ (j43 >>> 54);
        long j45 = j44 ^ (j44 << 1);
        long j46 = j45 ^ (j45 << 2);
        long j47 = j46 ^ (j46 << 4);
        long j48 = j47 ^ (j47 << 8);
        long j49 = j48 ^ (j48 << 16);
        long j50 = j49 ^ (j49 << 32);
        jArr3[0] = j20;
        jArr3[1] = (j22 ^ j36) ^ j24;
        jArr3[2] = ((j23 ^ j43) ^ j36) ^ j26;
        jArr3[3] = j50 ^ j43;
        jArr3[4] = jArr4[2] ^ j50;
        jArr3[5] = jArr4[3];
        a(jArr3);
    }
}
