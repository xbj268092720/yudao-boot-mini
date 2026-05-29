package com.eidlink.idocr.e;

import java.math.BigInteger;

/* compiled from: FiniteFields.java */
/* loaded from: classes.dex */
public abstract class vf {
    public static final uf a = new ag(BigInteger.valueOf(2));
    public static final uf b = new ag(BigInteger.valueOf(3));

    public static zf a(int[] iArr) {
        if (iArr[0] != 0) {
            throw new IllegalArgumentException("Irreducible polynomials in GF(2) must have constant term");
        }
        for (int i = 1; i < iArr.length; i++) {
            if (iArr[i] <= iArr[i - 1]) {
                throw new IllegalArgumentException("Polynomial exponents must be montonically increasing");
            }
        }
        return new xf(a, new wf(iArr));
    }

    public static uf a(BigInteger bigInteger) {
        int iBitLength = bigInteger.bitLength();
        if (bigInteger.signum() > 0 && iBitLength >= 2) {
            if (iBitLength < 3) {
                int iIntValue = bigInteger.intValue();
                if (iIntValue == 2) {
                    return a;
                }
                if (iIntValue == 3) {
                    return b;
                }
            }
            return new ag(bigInteger);
        }
        throw new IllegalArgumentException("'characteristic' must be >= 2");
    }
}
