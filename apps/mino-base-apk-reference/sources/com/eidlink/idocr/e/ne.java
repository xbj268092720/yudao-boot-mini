package com.eidlink.idocr.e;

import java.math.BigInteger;

/* compiled from: SecT233Field.java */
/* loaded from: classes.dex */
public class ne {
    public static void a(long[] jArr, long[] jArr2, long[] jArr3) {
        jArr3[0] = jArr[0] ^ jArr2[0];
        jArr3[1] = jArr[1] ^ jArr2[1];
        jArr3[2] = jArr[2] ^ jArr2[2];
        jArr3[3] = jArr2[3] ^ jArr[3];
    }

    public static void b(long[] jArr, long[] jArr2, long[] jArr3) {
        jArr3[0] = jArr[0] ^ jArr2[0];
        jArr3[1] = jArr[1] ^ jArr2[1];
        jArr3[2] = jArr[2] ^ jArr2[2];
        jArr3[3] = jArr[3] ^ jArr2[3];
        jArr3[4] = jArr[4] ^ jArr2[4];
        jArr3[5] = jArr[5] ^ jArr2[5];
        jArr3[6] = jArr[6] ^ jArr2[6];
        jArr3[7] = jArr2[7] ^ jArr[7];
    }

    public static void d(long[] jArr, long[] jArr2) {
        if (hg.b(jArr)) {
            throw new IllegalStateException();
        }
        long[] jArrB = hg.b();
        long[] jArrB2 = hg.b();
        g(jArr, jArrB);
        d(jArrB, jArr, jArrB);
        g(jArrB, jArrB);
        d(jArrB, jArr, jArrB);
        a(jArrB, 3, jArrB2);
        d(jArrB2, jArrB, jArrB2);
        g(jArrB2, jArrB2);
        d(jArrB2, jArr, jArrB2);
        a(jArrB2, 7, jArrB);
        d(jArrB, jArrB2, jArrB);
        a(jArrB, 14, jArrB2);
        d(jArrB2, jArrB, jArrB2);
        g(jArrB2, jArrB2);
        d(jArrB2, jArr, jArrB2);
        a(jArrB2, 29, jArrB);
        d(jArrB, jArrB2, jArrB);
        a(jArrB, 58, jArrB2);
        d(jArrB2, jArrB, jArrB2);
        a(jArrB2, 116, jArrB);
        d(jArrB, jArrB2, jArrB);
        g(jArrB, jArr2);
    }

    public static void e(long[] jArr, long[] jArr2, long[] jArr3) {
        long[] jArrD = hg.d();
        c(jArr, jArr2, jArrD);
        b(jArr3, jArrD, jArr3);
    }

    public static void f(long[] jArr, long[] jArr2) {
        long jA = bg.a(jArr[0]);
        long jA2 = bg.a(jArr[1]);
        long j = (jA & 4294967295L) | (jA2 << 32);
        long j2 = (jA >>> 32) | (jA2 & (-4294967296L));
        long jA3 = bg.a(jArr[2]);
        long jA4 = bg.a(jArr[3]);
        long j3 = (4294967295L & jA3) | (jA4 << 32);
        long j4 = (jA3 >>> 32) | (jA4 & (-4294967296L));
        long j5 = j4 >>> 27;
        long j6 = j4 ^ ((j2 >>> 27) | (j4 << 37));
        long j7 = j2 ^ (j2 << 37);
        long[] jArrD = hg.d();
        int[] iArr = {32, 117, 191};
        int i = 0;
        for (int i2 = 3; i < i2; i2 = 3) {
            int i3 = iArr[i];
            int i4 = i3 >>> 6;
            int i5 = i3 & 63;
            jArrD[i4] = jArrD[i4] ^ (j7 << i5);
            int i6 = i4 + 1;
            int i7 = -i5;
            jArrD[i6] = jArrD[i6] ^ ((j6 << i5) | (j7 >>> i7));
            int i8 = i4 + 2;
            jArrD[i8] = jArrD[i8] ^ ((j5 << i5) | (j6 >>> i7));
            int i9 = i4 + 3;
            jArrD[i9] = jArrD[i9] ^ (j5 >>> i7);
            i++;
        }
        e(jArrD, jArr2);
        jArr2[0] = jArr2[0] ^ j;
        jArr2[1] = jArr2[1] ^ j3;
    }

    public static void g(long[] jArr, long[] jArr2) {
        long[] jArrD = hg.d();
        c(jArr, jArrD);
        e(jArrD, jArr2);
    }

    public static void h(long[] jArr, long[] jArr2) {
        long[] jArrD = hg.d();
        c(jArr, jArrD);
        b(jArr2, jArrD, jArr2);
    }

    public static void c(long[] jArr, long[] jArr2, long[] jArr3) {
        long[] jArr4 = new long[4];
        long[] jArr5 = new long[4];
        b(jArr, jArr4);
        b(jArr2, jArr5);
        a(jArr4[0], jArr5[0], jArr3, 0);
        a(jArr4[1], jArr5[1], jArr3, 1);
        a(jArr4[2], jArr5[2], jArr3, 2);
        a(jArr4[3], jArr5[3], jArr3, 3);
        for (int i = 5; i > 0; i--) {
            jArr3[i] = jArr3[i] ^ jArr3[i - 1];
        }
        a(jArr4[0] ^ jArr4[1], jArr5[0] ^ jArr5[1], jArr3, 1);
        a(jArr4[2] ^ jArr4[3], jArr5[2] ^ jArr5[3], jArr3, 3);
        for (int i2 = 7; i2 > 1; i2--) {
            jArr3[i2] = jArr3[i2] ^ jArr3[i2 - 2];
        }
        long j = jArr4[0] ^ jArr4[2];
        long j2 = jArr4[1] ^ jArr4[3];
        long j3 = jArr5[0] ^ jArr5[2];
        long j4 = jArr5[1] ^ jArr5[3];
        a(j ^ j2, j3 ^ j4, jArr3, 3);
        long[] jArr6 = new long[3];
        a(j, j3, jArr6, 0);
        a(j2, j4, jArr6, 1);
        long j5 = jArr6[0];
        long j6 = jArr6[1];
        long j7 = jArr6[2];
        jArr3[2] = jArr3[2] ^ j5;
        jArr3[3] = (j5 ^ j6) ^ jArr3[3];
        jArr3[4] = jArr3[4] ^ (j7 ^ j6);
        jArr3[5] = jArr3[5] ^ j7;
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
        long j9 = j6 ^ (j8 >>> 31);
        long j10 = (j5 ^ ((j8 >>> 41) ^ (j8 << 33))) ^ (j7 >>> 31);
        long j11 = ((j4 ^ (j8 << 23)) ^ ((j7 >>> 41) ^ (j7 << 33))) ^ (j9 >>> 31);
        long j12 = j ^ (j10 << 23);
        long j13 = (j2 ^ (j9 << 23)) ^ ((j10 >>> 41) ^ (j10 << 33));
        long j14 = ((j3 ^ (j7 << 23)) ^ ((j9 >>> 41) ^ (j9 << 33))) ^ (j10 >>> 31);
        long j15 = j11 >>> 41;
        jArr2[0] = j12 ^ j15;
        jArr2[1] = (j15 << 10) ^ j13;
        jArr2[2] = j14;
        jArr2[3] = 2199023255551L & j11;
    }

    public static void a(long[] jArr, long[] jArr2) {
        jArr2[0] = jArr[0] ^ 1;
        jArr2[1] = jArr[1];
        jArr2[2] = jArr[2];
        jArr2[3] = jArr[3];
    }

    public static long[] a(BigInteger bigInteger) {
        long[] jArrB = hg.b(bigInteger);
        a(jArrB, 0);
        return jArrB;
    }

    public static void b(long[] jArr, long[] jArr2) {
        long j = jArr[0];
        long j2 = jArr[1];
        long j3 = jArr[2];
        long j4 = jArr[3];
        jArr2[0] = j & 576460752303423487L;
        jArr2[1] = ((j >>> 59) ^ (j2 << 5)) & 576460752303423487L;
        jArr2[2] = ((j2 >>> 54) ^ (j3 << 10)) & 576460752303423487L;
        jArr2[3] = (j3 >>> 49) ^ (j4 << 15);
    }

    public static void a(long[] jArr, int i) {
        int i2 = i + 3;
        long j = jArr[i2];
        long j2 = j >>> 41;
        jArr[i] = jArr[i] ^ j2;
        int i3 = i + 1;
        jArr[i3] = (j2 << 10) ^ jArr[i3];
        jArr[i2] = j & 2199023255551L;
    }

    public static void a(long[] jArr, int i, long[] jArr2) {
        long[] jArrD = hg.d();
        c(jArr, jArrD);
        e(jArrD, jArr2);
        while (true) {
            i--;
            if (i <= 0) {
                return;
            }
            c(jArr2, jArrD);
            e(jArrD, jArr2);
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
        jArr[0] = j ^ (j2 << 59);
        jArr[1] = (j2 >>> 5) ^ (j3 << 54);
        jArr[2] = (j3 >>> 10) ^ (j4 << 49);
        jArr[3] = (j4 >>> 15) ^ (j5 << 44);
        jArr[4] = (j5 >>> 20) ^ (j6 << 39);
        jArr[5] = (j6 >>> 25) ^ (j7 << 34);
        jArr[6] = (j7 >>> 30) ^ (j8 << 29);
        jArr[7] = j8 >>> 35;
    }

    public static void d(long[] jArr, long[] jArr2, long[] jArr3) {
        long[] jArrD = hg.d();
        c(jArr, jArr2, jArrD);
        e(jArrD, jArr3);
    }

    public static void c(long[] jArr, long[] jArr2) {
        bg.a(jArr[0], jArr2, 0);
        bg.a(jArr[1], jArr2, 2);
        bg.a(jArr[2], jArr2, 4);
        jArr2[6] = bg.b((int) jArr[3]);
        jArr2[7] = bg.a((int) (r0 >>> 32)) & 4294967295L;
    }

    public static void a(long j, long j2, long[] jArr, int i) {
        long j3 = j2 << 1;
        long j4 = j3 ^ j2;
        long j5 = j3 << 1;
        long j6 = j4 << 1;
        long[] jArr2 = {0, j2, j3, j4, j5, j5 ^ j2, j6, j6 ^ j2};
        int i2 = (int) j;
        long j7 = (jArr2[(i2 >>> 3) & 7] << 3) ^ jArr2[i2 & 7];
        long j8 = 0;
        int i3 = 54;
        do {
            int i4 = (int) (j >>> i3);
            long j9 = jArr2[i4 & 7] ^ (jArr2[(i4 >>> 3) & 7] << 3);
            j7 ^= j9 << i3;
            j8 ^= j9 >>> (-i3);
            i3 -= 6;
        } while (i3 > 0);
        jArr[i] = jArr[i] ^ (576460752303423487L & j7);
        int i5 = i + 1;
        jArr[i5] = jArr[i5] ^ ((j7 >>> 59) ^ (j8 << 5));
    }
}
