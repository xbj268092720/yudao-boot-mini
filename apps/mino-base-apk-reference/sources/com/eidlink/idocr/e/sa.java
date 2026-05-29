package com.eidlink.idocr.e;

import java.math.BigInteger;

/* compiled from: ECAlgorithms.java */
/* loaded from: classes.dex */
public class sa {
    public static boolean a(ua uaVar) {
        return a(uaVar.h());
    }

    public static boolean b(ua uaVar) {
        return b(uaVar.h());
    }

    public static boolean a(uf ufVar) {
        return ufVar.a() > 1 && ufVar.b().equals(ta.c) && (ufVar instanceof zf);
    }

    public static boolean b(uf ufVar) {
        return ufVar.a() == 1;
    }

    public static void a(va[] vaVarArr, int i, int i2, va vaVar) {
        va[] vaVarArr2 = new va[i2];
        int i3 = 0;
        vaVarArr2[0] = vaVarArr[i];
        while (true) {
            i3++;
            if (i3 >= i2) {
                break;
            } else {
                vaVarArr2[i3] = vaVarArr2[i3 - 1].c(vaVarArr[i + i3]);
            }
        }
        int i4 = i3 - 1;
        if (vaVar != null) {
            vaVarArr2[i4] = vaVarArr2[i4].c(vaVar);
        }
        va vaVarE = vaVarArr2[i4].e();
        while (i4 > 0) {
            int i5 = i4 - 1;
            int i6 = i4 + i;
            va vaVar2 = vaVarArr[i6];
            vaVarArr[i6] = vaVarArr2[i5].c(vaVarE);
            vaVarE = vaVarE.c(vaVar2);
            i4 = i5;
        }
        vaVarArr[i] = vaVarE;
    }

    public static xa a(xa xaVar, BigInteger bigInteger) {
        BigInteger bigIntegerAbs = bigInteger.abs();
        xa xaVarJ = xaVar.e().j();
        int iBitLength = bigIntegerAbs.bitLength();
        if (iBitLength > 0) {
            if (bigIntegerAbs.testBit(0)) {
                xaVarJ = xaVar;
            }
            for (int i = 1; i < iBitLength; i++) {
                xaVar = xaVar.t();
                if (bigIntegerAbs.testBit(i)) {
                    xaVarJ = xaVarJ.a(xaVar);
                }
            }
        }
        return bigInteger.signum() < 0 ? xaVarJ.o() : xaVarJ;
    }

    public static xa a(xa xaVar) {
        if (xaVar.n()) {
            return xaVar;
        }
        throw new IllegalArgumentException("Invalid point");
    }

    public static xa a(xa xaVar, BigInteger bigInteger, xa xaVar2, BigInteger bigInteger2) {
        boolean z = bigInteger.signum() < 0;
        boolean z2 = bigInteger2.signum() < 0;
        BigInteger bigIntegerAbs = bigInteger.abs();
        BigInteger bigIntegerAbs2 = bigInteger2.abs();
        int iMax = Math.max(2, Math.min(16, hb.a(bigIntegerAbs.bitLength())));
        int iMax2 = Math.max(2, Math.min(16, hb.a(bigIntegerAbs2.bitLength())));
        gb gbVarA = hb.a(xaVar, iMax, true);
        gb gbVarA2 = hb.a(xaVar2, iMax2, true);
        return a(z ? gbVarA.b() : gbVarA.a(), z ? gbVarA.a() : gbVarA.b(), hb.b(iMax, bigIntegerAbs), z2 ? gbVarA2.b() : gbVarA2.a(), z2 ? gbVarA2.a() : gbVarA2.b(), hb.b(iMax2, bigIntegerAbs2));
    }

    public static xa a(xa xaVar, BigInteger bigInteger, ya yaVar, BigInteger bigInteger2) {
        boolean z = bigInteger.signum() < 0;
        boolean z2 = bigInteger2.signum() < 0;
        BigInteger bigIntegerAbs = bigInteger.abs();
        BigInteger bigIntegerAbs2 = bigInteger2.abs();
        int iMax = Math.max(2, Math.min(16, hb.a(Math.max(bigIntegerAbs.bitLength(), bigIntegerAbs2.bitLength()))));
        xa xaVarA = hb.a(xaVar, iMax, true, yaVar);
        gb gbVarA = hb.a(xaVar);
        gb gbVarA2 = hb.a(xaVarA);
        return a(z ? gbVarA.b() : gbVarA.a(), z ? gbVarA.a() : gbVarA.b(), hb.b(iMax, bigIntegerAbs), z2 ? gbVarA2.b() : gbVarA2.a(), z2 ? gbVarA2.a() : gbVarA2.b(), hb.b(iMax, bigIntegerAbs2));
    }

    public static xa a(xa[] xaVarArr, xa[] xaVarArr2, byte[] bArr, xa[] xaVarArr3, xa[] xaVarArr4, byte[] bArr2) {
        xa xaVarA;
        int iMax = Math.max(bArr.length, bArr2.length);
        xa xaVarJ = xaVarArr[0].e().j();
        int i = iMax - 1;
        int i2 = 0;
        xa xaVarC = xaVarJ;
        while (i >= 0) {
            byte b = i < bArr.length ? bArr[i] : (byte) 0;
            byte b2 = i < bArr2.length ? bArr2[i] : (byte) 0;
            if ((b | b2) == 0) {
                i2++;
            } else {
                if (b != 0) {
                    xaVarA = xaVarJ.a((b < 0 ? xaVarArr2 : xaVarArr)[Math.abs((int) b) >>> 1]);
                } else {
                    xaVarA = xaVarJ;
                }
                if (b2 != 0) {
                    xaVarA = xaVarA.a((b2 < 0 ? xaVarArr4 : xaVarArr3)[Math.abs((int) b2) >>> 1]);
                }
                if (i2 > 0) {
                    xaVarC = xaVarC.b(i2);
                    i2 = 0;
                }
                xaVarC = xaVarC.c(xaVarA);
            }
            i--;
        }
        return i2 > 0 ? xaVarC.b(i2) : xaVarC;
    }
}
