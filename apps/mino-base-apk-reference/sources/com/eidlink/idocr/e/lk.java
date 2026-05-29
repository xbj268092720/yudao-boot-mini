package com.eidlink.idocr.e;

import com.google.common.base.Ascii;
import com.google.common.primitives.UnsignedBytes;

/* compiled from: Pack.java */
/* loaded from: classes.dex */
public abstract class lk {
    public static int a(byte[] bArr, int i) {
        int i2 = bArr[i] << Ascii.CAN;
        int i3 = i + 1;
        int i4 = i2 | ((bArr[i3] & UnsignedBytes.MAX_VALUE) << 16);
        int i5 = i3 + 1;
        return (bArr[i5 + 1] & UnsignedBytes.MAX_VALUE) | i4 | ((bArr[i5] & UnsignedBytes.MAX_VALUE) << 8);
    }

    public static long b(byte[] bArr, int i) {
        return (a(bArr, i + 4) & 4294967295L) | ((a(bArr, i) & 4294967295L) << 32);
    }

    public static int c(byte[] bArr, int i) {
        int i2 = bArr[i] & UnsignedBytes.MAX_VALUE;
        int i3 = i + 1;
        int i4 = i2 | ((bArr[i3] & UnsignedBytes.MAX_VALUE) << 8);
        int i5 = i3 + 1;
        return (bArr[i5 + 1] << Ascii.CAN) | i4 | ((bArr[i5] & UnsignedBytes.MAX_VALUE) << 16);
    }

    public static long d(byte[] bArr, int i) {
        return ((c(bArr, i + 4) & 4294967295L) << 32) | (c(bArr, i) & 4294967295L);
    }

    public static short e(byte[] bArr, int i) {
        return (short) (((bArr[i + 1] & UnsignedBytes.MAX_VALUE) << 8) | (bArr[i] & UnsignedBytes.MAX_VALUE));
    }

    public static void b(int i, byte[] bArr, int i2) {
        bArr[i2] = (byte) i;
        int i3 = i2 + 1;
        bArr[i3] = (byte) (i >>> 8);
        int i4 = i3 + 1;
        bArr[i4] = (byte) (i >>> 16);
        bArr[i4 + 1] = (byte) (i >>> 24);
    }

    public static byte[] a(int i) {
        byte[] bArr = new byte[4];
        a(i, bArr, 0);
        return bArr;
    }

    public static void a(int i, byte[] bArr, int i2) {
        bArr[i2] = (byte) (i >>> 24);
        int i3 = i2 + 1;
        bArr[i3] = (byte) (i >>> 16);
        int i4 = i3 + 1;
        bArr[i4] = (byte) (i >>> 8);
        bArr[i4 + 1] = (byte) i;
    }

    public static void b(long j, byte[] bArr, int i) {
        b((int) (4294967295L & j), bArr, i);
        b((int) (j >>> 32), bArr, i + 4);
    }

    public static void a(byte[] bArr, int i, long[] jArr) {
        for (int i2 = 0; i2 < jArr.length; i2++) {
            jArr[i2] = b(bArr, i);
            i += 8;
        }
    }

    public static void a(long j, byte[] bArr, int i) {
        a((int) (j >>> 32), bArr, i);
        a((int) (j & 4294967295L), bArr, i + 4);
    }

    public static void a(long[] jArr, byte[] bArr, int i) {
        for (long j : jArr) {
            a(j, bArr, i);
            i += 8;
        }
    }

    public static void a(short s, byte[] bArr, int i) {
        bArr[i] = (byte) s;
        bArr[i + 1] = (byte) (s >>> 8);
    }

    public static void a(long[] jArr, int i, int i2, byte[] bArr, int i3) {
        for (int i4 = 0; i4 < i2; i4++) {
            b(jArr[i + i4], bArr, i3);
            i3 += 8;
        }
    }
}
