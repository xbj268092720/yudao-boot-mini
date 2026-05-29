package com.eidlink.idocr.e;

import java.math.BigInteger;

/* compiled from: Nat448.java */
/* loaded from: classes.dex */
public abstract class kg {
    public static long[] a() {
        return new long[7];
    }

    public static long[] b() {
        return new long[14];
    }

    public static boolean a(long[] jArr, long[] jArr2) {
        for (int i = 6; i >= 0; i--) {
            if (jArr[i] != jArr2[i]) {
                return false;
            }
        }
        return true;
    }

    public static boolean b(long[] jArr) {
        for (int i = 0; i < 7; i++) {
            if (jArr[i] != 0) {
                return false;
            }
        }
        return true;
    }

    public static long[] a(BigInteger bigInteger) {
        if (bigInteger.signum() >= 0 && bigInteger.bitLength() <= 448) {
            long[] jArrA = a();
            int i = 0;
            while (bigInteger.signum() != 0) {
                jArrA[i] = bigInteger.longValue();
                bigInteger = bigInteger.shiftRight(64);
                i++;
            }
            return jArrA;
        }
        throw new IllegalArgumentException();
    }

    public static BigInteger c(long[] jArr) {
        byte[] bArr = new byte[56];
        for (int i = 0; i < 7; i++) {
            long j = jArr[i];
            if (j != 0) {
                lk.a(j, bArr, (6 - i) << 3);
            }
        }
        return new BigInteger(1, bArr);
    }

    public static boolean a(long[] jArr) {
        if (jArr[0] != 1) {
            return false;
        }
        for (int i = 1; i < 7; i++) {
            if (jArr[i] != 0) {
                return false;
            }
        }
        return true;
    }
}
