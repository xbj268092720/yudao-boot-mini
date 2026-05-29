package com.eidlink.idocr.e;

/* compiled from: PolynomialRingGF2.java */
/* loaded from: classes.dex */
public final class dk {
    public static int a(int i) {
        int i2 = -1;
        while (i != 0) {
            i2++;
            i >>>= 1;
        }
        return i2;
    }

    public static int a(int i, int i2, int i3) {
        int iB = b(i, i3);
        int iB2 = b(i2, i3);
        int i4 = 0;
        if (iB2 != 0) {
            int iA = 1 << a(i3);
            while (iB != 0) {
                if (((byte) (iB & 1)) == 1) {
                    i4 ^= iB2;
                }
                iB >>>= 1;
                iB2 <<= 1;
                if (iB2 >= iA) {
                    iB2 ^= i3;
                }
            }
        }
        return i4;
    }

    public static int b(int i, int i2) {
        if (i2 == 0) {
            System.err.println("Error: to be divided by 0");
            return 0;
        }
        while (a(i) >= a(i2)) {
            i ^= i2 << (a(i) - a(i2));
        }
        return i;
    }

    public static int a(int i, int i2) {
        while (true) {
            int i3 = i2;
            int i4 = i;
            i = i3;
            if (i == 0) {
                return i4;
            }
            i2 = b(i4, i);
        }
    }

    public static boolean b(int i) {
        if (i == 0) {
            return false;
        }
        int iA = a(i) >>> 1;
        int iA2 = 2;
        for (int i2 = 0; i2 < iA; i2++) {
            iA2 = a(iA2, iA2, i);
            if (a(iA2 ^ 2, i) != 1) {
                return false;
            }
        }
        return true;
    }
}
