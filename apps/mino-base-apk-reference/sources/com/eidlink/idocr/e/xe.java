package com.eidlink.idocr.e;

import java.math.BigInteger;

/* compiled from: SecT283Field.java */
/* loaded from: classes.dex */
public class xe {
    public static final long[] a = {878416384462358536L, 3513665537849438403L, -9076969306111048948L, 585610922974906400L, 34087042};

    public static void a(long[] jArr, long[] jArr2, long[] jArr3) {
        jArr3[0] = jArr[0] ^ jArr2[0];
        jArr3[1] = jArr[1] ^ jArr2[1];
        jArr3[2] = jArr[2] ^ jArr2[2];
        jArr3[3] = jArr[3] ^ jArr2[3];
        jArr3[4] = jArr2[4] ^ jArr[4];
    }

    public static void b(long[] jArr, long[] jArr2, long[] jArr3) {
        jArr3[0] = jArr[0] ^ jArr2[0];
        jArr3[1] = jArr[1] ^ jArr2[1];
        jArr3[2] = jArr[2] ^ jArr2[2];
        jArr3[3] = jArr[3] ^ jArr2[3];
        jArr3[4] = jArr[4] ^ jArr2[4];
        jArr3[5] = jArr[5] ^ jArr2[5];
        jArr3[6] = jArr[6] ^ jArr2[6];
        jArr3[7] = jArr[7] ^ jArr2[7];
        jArr3[8] = jArr2[8] ^ jArr[8];
    }

    public static void d(long[] jArr, long[] jArr2) {
        if (ig.b(jArr)) {
            throw new IllegalStateException();
        }
        long[] jArrA = ig.a();
        long[] jArrA2 = ig.a();
        g(jArr, jArrA);
        d(jArrA, jArr, jArrA);
        a(jArrA, 2, jArrA2);
        d(jArrA2, jArrA, jArrA2);
        a(jArrA2, 4, jArrA);
        d(jArrA, jArrA2, jArrA);
        a(jArrA, 8, jArrA2);
        d(jArrA2, jArrA, jArrA2);
        g(jArrA2, jArrA2);
        d(jArrA2, jArr, jArrA2);
        a(jArrA2, 17, jArrA);
        d(jArrA, jArrA2, jArrA);
        g(jArrA, jArrA);
        d(jArrA, jArr, jArrA);
        a(jArrA, 35, jArrA2);
        d(jArrA2, jArrA, jArrA2);
        a(jArrA2, 70, jArrA);
        d(jArrA, jArrA2, jArrA);
        g(jArrA, jArrA);
        d(jArrA, jArr, jArrA);
        a(jArrA, 141, jArrA2);
        d(jArrA2, jArrA, jArrA2);
        g(jArrA2, jArr2);
    }

    public static void e(long[] jArr, long[] jArr2, long[] jArr3) {
        long[] jArrB = ig.b();
        c(jArr, jArr2, jArrB);
        b(jArr3, jArrB, jArr3);
    }

    public static void f(long[] jArr, long[] jArr2) {
        long[] jArrA = ig.a();
        long jA = bg.a(jArr[0]);
        long jA2 = bg.a(jArr[1]);
        long j = (jA & 4294967295L) | (jA2 << 32);
        jArrA[0] = (jA >>> 32) | (jA2 & (-4294967296L));
        long jA3 = bg.a(jArr[2]);
        long jA4 = bg.a(jArr[3]);
        long j2 = (jA3 & 4294967295L) | (jA4 << 32);
        jArrA[1] = (jA3 >>> 32) | ((-4294967296L) & jA4);
        long jA5 = bg.a(jArr[4]);
        jArrA[2] = jA5 >>> 32;
        d(jArrA, a, jArr2);
        jArr2[0] = jArr2[0] ^ j;
        jArr2[1] = jArr2[1] ^ j2;
        jArr2[2] = jArr2[2] ^ (4294967295L & jA5);
    }

    public static void g(long[] jArr, long[] jArr2) {
        long[] jArrB = ng.b(9);
        c(jArr, jArrB);
        e(jArrB, jArr2);
    }

    public static void h(long[] jArr, long[] jArr2) {
        long[] jArrB = ng.b(9);
        c(jArr, jArrB);
        b(jArr2, jArrB, jArr2);
    }

    public static void c(long[] jArr, long[] jArr2, long[] jArr3) {
        long[] jArr4 = new long[5];
        long[] jArr5 = new long[5];
        b(jArr, jArr4);
        b(jArr2, jArr5);
        long[] jArr6 = new long[26];
        a(jArr4[0], jArr5[0], jArr6, 0);
        a(jArr4[1], jArr5[1], jArr6, 2);
        a(jArr4[2], jArr5[2], jArr6, 4);
        a(jArr4[3], jArr5[3], jArr6, 6);
        a(jArr4[4], jArr5[4], jArr6, 8);
        long j = jArr4[0];
        long j2 = j ^ jArr4[1];
        long j3 = jArr5[0];
        long j4 = j3 ^ jArr5[1];
        long j5 = jArr4[2];
        long j6 = j ^ j5;
        long j7 = jArr5[2];
        long j8 = j3 ^ j7;
        long j9 = jArr4[4];
        long j10 = j5 ^ j9;
        long j11 = jArr5[4];
        long j12 = j7 ^ j11;
        long j13 = jArr4[3];
        long j14 = j13 ^ j9;
        long j15 = jArr5[3];
        long j16 = j15 ^ j11;
        a(j6 ^ j13, j8 ^ j15, jArr6, 18);
        a(j10 ^ jArr4[1], j12 ^ jArr5[1], jArr6, 20);
        long j17 = j2 ^ j14;
        long j18 = j4 ^ j16;
        long j19 = j17 ^ jArr4[2];
        long j20 = jArr5[2] ^ j18;
        a(j17, j18, jArr6, 22);
        a(j19, j20, jArr6, 24);
        a(j2, j4, jArr6, 10);
        a(j6, j8, jArr6, 12);
        a(j10, j12, jArr6, 14);
        a(j14, j16, jArr6, 16);
        jArr3[0] = jArr6[0];
        jArr3[9] = jArr6[9];
        long j21 = jArr6[0];
        long j22 = jArr6[1] ^ j21;
        long j23 = jArr6[2] ^ j22;
        long j24 = jArr6[10] ^ j23;
        jArr3[1] = j24;
        long j25 = jArr6[3] ^ jArr6[4];
        long j26 = j23 ^ (j25 ^ (jArr6[11] ^ jArr6[12]));
        jArr3[2] = j26;
        long j27 = j22 ^ j25;
        long j28 = jArr6[5] ^ jArr6[6];
        long j29 = jArr6[8];
        long j30 = (j27 ^ j28) ^ j29;
        long j31 = jArr6[13] ^ jArr6[14];
        long j32 = jArr6[18];
        long j33 = jArr6[22];
        long j34 = jArr6[24];
        jArr3[3] = (j30 ^ j31) ^ ((j32 ^ j33) ^ j34);
        long j35 = jArr6[7] ^ j29;
        long j36 = jArr6[9];
        long j37 = j35 ^ j36;
        long j38 = j37 ^ jArr6[17];
        jArr3[8] = j38;
        long j39 = (j37 ^ j28) ^ (jArr6[15] ^ jArr6[16]);
        jArr3[7] = j39;
        long j40 = j39 ^ j24;
        long j41 = jArr6[19] ^ jArr6[20];
        long j42 = jArr6[25];
        long j43 = j42 ^ j34;
        long j44 = jArr6[23];
        long j45 = j41 ^ j43;
        jArr3[4] = (j45 ^ (j32 ^ j44)) ^ j40;
        long j46 = jArr6[21];
        jArr3[5] = ((j26 ^ j38) ^ j45) ^ (j46 ^ j33);
        jArr3[6] = (((((j30 ^ j21) ^ j36) ^ j31) ^ j46) ^ j44) ^ j42;
        a(jArr3);
    }

    public static void e(long[] jArr, long[] jArr2) {
        long j = jArr[0];
        long j2 = jArr[1];
        long j3 = jArr[2];
        long j4 = jArr[3];
        long j5 = jArr[4];
        long j6 = jArr[5];
        long j7 = jArr[6];
        long j8 = jArr[7];
        long j9 = jArr[8];
        long j10 = j5 ^ ((((j9 >>> 27) ^ (j9 >>> 22)) ^ (j9 >>> 20)) ^ (j9 >>> 15));
        long j11 = j ^ ((((j6 << 37) ^ (j6 << 42)) ^ (j6 << 44)) ^ (j6 << 49));
        long j12 = (j2 ^ ((((j7 << 37) ^ (j7 << 42)) ^ (j7 << 44)) ^ (j7 << 49))) ^ ((((j6 >>> 27) ^ (j6 >>> 22)) ^ (j6 >>> 20)) ^ (j6 >>> 15));
        long j13 = j10 >>> 27;
        jArr2[0] = (((j11 ^ j13) ^ (j13 << 5)) ^ (j13 << 7)) ^ (j13 << 12);
        jArr2[1] = j12;
        jArr2[2] = (j3 ^ ((((j8 << 37) ^ (j8 << 42)) ^ (j8 << 44)) ^ (j8 << 49))) ^ ((((j7 >>> 27) ^ (j7 >>> 22)) ^ (j7 >>> 20)) ^ (j7 >>> 15));
        jArr2[3] = (j4 ^ ((((j9 << 37) ^ (j9 << 42)) ^ (j9 << 44)) ^ (j9 << 49))) ^ ((((j8 >>> 27) ^ (j8 >>> 22)) ^ (j8 >>> 20)) ^ (j8 >>> 15));
        jArr2[4] = 134217727 & j10;
    }

    public static void a(long[] jArr, long[] jArr2) {
        jArr2[0] = jArr[0] ^ 1;
        jArr2[1] = jArr[1];
        jArr2[2] = jArr[2];
        jArr2[3] = jArr[3];
        jArr2[4] = jArr[4];
    }

    public static void b(long[] jArr, long[] jArr2) {
        long j = jArr[0];
        long j2 = jArr[1];
        long j3 = jArr[2];
        long j4 = jArr[3];
        long j5 = jArr[4];
        jArr2[0] = j & 144115188075855871L;
        jArr2[1] = ((j >>> 57) ^ (j2 << 7)) & 144115188075855871L;
        jArr2[2] = ((j2 >>> 50) ^ (j3 << 14)) & 144115188075855871L;
        jArr2[3] = ((j3 >>> 43) ^ (j4 << 21)) & 144115188075855871L;
        jArr2[4] = (j4 >>> 36) ^ (j5 << 28);
    }

    public static long[] a(BigInteger bigInteger) {
        long[] jArrA = ig.a(bigInteger);
        a(jArrA, 0);
        return jArrA;
    }

    public static void a(long[] jArr, int i) {
        int i2 = i + 4;
        long j = jArr[i2];
        long j2 = j >>> 27;
        jArr[i] = ((j2 << 12) ^ (((j2 << 5) ^ j2) ^ (j2 << 7))) ^ jArr[i];
        jArr[i2] = j & 134217727;
    }

    public static void a(long[] jArr, int i, long[] jArr2) {
        long[] jArrB = ng.b(9);
        c(jArr, jArrB);
        e(jArrB, jArr2);
        while (true) {
            i--;
            if (i <= 0) {
                return;
            }
            c(jArr2, jArrB);
            e(jArrB, jArr2);
        }
    }

    public static void a(long[] jArr) {
        long j = jArr[0];
        long j2 = jArr[1];
        long j3 = jArr[2];
        long j4 = jArr[3];
        long j5 = jArr[4];
        long j6 = jArr[5];
        long j7 = jArr[6];
        long j8 = jArr[7];
        long j9 = jArr[8];
        long j10 = jArr[9];
        jArr[0] = j ^ (j2 << 57);
        jArr[1] = (j2 >>> 7) ^ (j3 << 50);
        jArr[2] = (j3 >>> 14) ^ (j4 << 43);
        jArr[3] = (j4 >>> 21) ^ (j5 << 36);
        jArr[4] = (j5 >>> 28) ^ (j6 << 29);
        jArr[5] = (j6 >>> 35) ^ (j7 << 22);
        jArr[6] = (j7 >>> 42) ^ (j8 << 15);
        jArr[7] = (j8 >>> 49) ^ (j9 << 8);
        jArr[8] = (j9 >>> 56) ^ (j10 << 1);
        jArr[9] = j10 >>> 63;
    }

    public static void d(long[] jArr, long[] jArr2, long[] jArr3) {
        long[] jArrB = ig.b();
        c(jArr, jArr2, jArrB);
        e(jArrB, jArr3);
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

    public static void c(long[] jArr, long[] jArr2) {
        for (int i = 0; i < 4; i++) {
            bg.a(jArr[i], jArr2, i << 1);
        }
        jArr2[8] = bg.b((int) jArr[4]);
    }
}
