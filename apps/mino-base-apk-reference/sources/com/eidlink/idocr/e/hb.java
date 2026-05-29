package com.eidlink.idocr.e;

import java.math.BigInteger;

/* compiled from: WNafUtil.java */
/* loaded from: classes.dex */
public abstract class hb {
    public static final int[] a = {13, 41, 121, 337, 897, 2305};
    public static final byte[] b = new byte[0];
    public static final int[] c = new int[0];
    public static final xa[] d = new xa[0];

    public static int[] a(BigInteger bigInteger) {
        if ((bigInteger.bitLength() >>> 16) != 0) {
            throw new IllegalArgumentException("'k' must have bitlength < 2^16");
        }
        if (bigInteger.signum() == 0) {
            return c;
        }
        BigInteger bigIntegerAdd = bigInteger.shiftLeft(1).add(bigInteger);
        int iBitLength = bigIntegerAdd.bitLength();
        int i = iBitLength >> 1;
        int[] iArr = new int[i];
        BigInteger bigIntegerXor = bigIntegerAdd.xor(bigInteger);
        int i2 = iBitLength - 1;
        int i3 = 0;
        int i4 = 1;
        int i5 = 0;
        while (i4 < i2) {
            if (bigIntegerXor.testBit(i4)) {
                iArr[i3] = i5 | ((bigInteger.testBit(i4) ? -1 : 1) << 16);
                i4++;
                i5 = 1;
                i3++;
            } else {
                i5++;
            }
            i4++;
        }
        int i6 = i3 + 1;
        iArr[i3] = 65536 | i5;
        return i > i6 ? a(iArr, i6) : iArr;
    }

    public static byte[] b(BigInteger bigInteger) {
        if (bigInteger.signum() == 0) {
            return b;
        }
        BigInteger bigIntegerAdd = bigInteger.shiftLeft(1).add(bigInteger);
        int iBitLength = bigIntegerAdd.bitLength() - 1;
        byte[] bArr = new byte[iBitLength];
        BigInteger bigIntegerXor = bigIntegerAdd.xor(bigInteger);
        int i = 1;
        while (i < iBitLength) {
            if (bigIntegerXor.testBit(i)) {
                bArr[i - 1] = (byte) (bigInteger.testBit(i) ? -1 : 1);
                i++;
            }
            i++;
        }
        bArr[iBitLength - 1] = 1;
        return bArr;
    }

    public static byte[] b(int i, BigInteger bigInteger) {
        if (i == 2) {
            return b(bigInteger);
        }
        if (i >= 2 && i <= 8) {
            if (bigInteger.signum() == 0) {
                return b;
            }
            int iBitLength = bigInteger.bitLength() + 1;
            byte[] bArr = new byte[iBitLength];
            int i2 = 1 << i;
            int i3 = i2 - 1;
            int i4 = i2 >>> 1;
            int i5 = 0;
            int i6 = 0;
            boolean z = false;
            while (i5 <= bigInteger.bitLength()) {
                if (bigInteger.testBit(i5) == z) {
                    i5++;
                } else {
                    bigInteger = bigInteger.shiftRight(i5);
                    int iIntValue = bigInteger.intValue() & i3;
                    if (z) {
                        iIntValue++;
                    }
                    z = (iIntValue & i4) != 0;
                    if (z) {
                        iIntValue -= i2;
                    }
                    if (i6 > 0) {
                        i5--;
                    }
                    int i7 = i6 + i5;
                    bArr[i7] = (byte) iIntValue;
                    i6 = i7 + 1;
                    i5 = i;
                }
            }
            return iBitLength > i6 ? a(bArr, i6) : bArr;
        }
        throw new IllegalArgumentException("'width' must be in the range [2, 8]");
    }

    public static int[] a(int i, BigInteger bigInteger) {
        if (i == 2) {
            return a(bigInteger);
        }
        if (i >= 2 && i <= 16) {
            if ((bigInteger.bitLength() >>> 16) == 0) {
                if (bigInteger.signum() == 0) {
                    return c;
                }
                int iBitLength = (bigInteger.bitLength() / i) + 1;
                int[] iArr = new int[iBitLength];
                int i2 = 1 << i;
                int i3 = i2 - 1;
                int i4 = i2 >>> 1;
                int i5 = 0;
                int i6 = 0;
                boolean z = false;
                while (i5 <= bigInteger.bitLength()) {
                    if (bigInteger.testBit(i5) == z) {
                        i5++;
                    } else {
                        bigInteger = bigInteger.shiftRight(i5);
                        int iIntValue = bigInteger.intValue() & i3;
                        if (z) {
                            iIntValue++;
                        }
                        z = (iIntValue & i4) != 0;
                        if (z) {
                            iIntValue -= i2;
                        }
                        if (i6 > 0) {
                            i5--;
                        }
                        iArr[i6] = i5 | (iIntValue << 16);
                        i5 = i;
                        i6++;
                    }
                }
                return iBitLength > i6 ? a(iArr, i6) : iArr;
            }
            throw new IllegalArgumentException("'k' must have bitlength < 2^16");
        }
        throw new IllegalArgumentException("'width' must be in the range [2, 16]");
    }

    public static gb a(xa xaVar) {
        return a(xaVar.e().a(xaVar, "bc_wnaf"));
    }

    public static gb a(bb bbVar) {
        if (bbVar != null && (bbVar instanceof gb)) {
            return (gb) bbVar;
        }
        return new gb();
    }

    public static int a(int i) {
        return a(i, a);
    }

    public static int a(int i, int[] iArr) {
        int i2 = 0;
        while (i2 < iArr.length && i >= iArr[i2]) {
            i2++;
        }
        return i2 + 2;
    }

    public static xa a(xa xaVar, int i, boolean z, ya yaVar) {
        ua uaVarE = xaVar.e();
        gb gbVarA = a(xaVar, i, z);
        xa xaVarA = yaVar.a(xaVar);
        gb gbVarA2 = a(uaVarE.a(xaVarA, "bc_wnaf"));
        xa xaVarC = gbVarA.c();
        if (xaVarC != null) {
            gbVarA2.a(yaVar.a(xaVarC));
        }
        xa[] xaVarArrA = gbVarA.a();
        int length = xaVarArrA.length;
        xa[] xaVarArr = new xa[length];
        for (int i2 = 0; i2 < xaVarArrA.length; i2++) {
            xaVarArr[i2] = yaVar.a(xaVarArrA[i2]);
        }
        gbVarA2.a(xaVarArr);
        if (z) {
            xa[] xaVarArr2 = new xa[length];
            for (int i3 = 0; i3 < length; i3++) {
                xaVarArr2[i3] = xaVarArr[i3].o();
            }
            gbVarA2.b(xaVarArr2);
        }
        uaVarE.a(xaVarA, "bc_wnaf", gbVarA2);
        return xaVarA;
    }

    public static gb a(xa xaVar, int i, boolean z) {
        int length;
        int i2;
        int iG;
        ua uaVarE = xaVar.e();
        gb gbVarA = a(uaVarE.a(xaVar, "bc_wnaf"));
        int length2 = 0;
        int iMax = 1 << Math.max(0, i - 2);
        xa[] xaVarArrA = gbVarA.a();
        if (xaVarArrA == null) {
            xaVarArrA = d;
            length = 0;
        } else {
            length = xaVarArrA.length;
        }
        if (length < iMax) {
            xaVarArrA = a(xaVarArrA, iMax);
            if (iMax == 1) {
                xaVarArrA[0] = xaVar.p();
            } else {
                if (length == 0) {
                    xaVarArrA[0] = xaVar;
                    i2 = 1;
                } else {
                    i2 = length;
                }
                va vaVar = null;
                if (iMax == 2) {
                    xaVarArrA[1] = xaVar.s();
                } else {
                    xa xaVarC = gbVarA.c();
                    xa xaVarA = xaVarArrA[i2 - 1];
                    if (xaVarC == null) {
                        xaVarC = xaVarArrA[0].t();
                        gbVarA.a(xaVarC);
                        if (!xaVarC.l() && sa.b(uaVarE) && uaVarE.i() >= 64 && ((iG = uaVarE.g()) == 2 || iG == 3 || iG == 4)) {
                            va vaVarA = xaVarC.a(0);
                            xaVarC = uaVarE.a(xaVarC.j().l(), xaVarC.k().l());
                            va vaVarJ = vaVarA.j();
                            xaVarA = xaVarA.b(vaVarJ).c(vaVarJ.c(vaVarA));
                            if (length == 0) {
                                xaVarArrA[0] = xaVarA;
                            }
                            vaVar = vaVarA;
                        }
                    }
                    while (i2 < iMax) {
                        xaVarA = xaVarA.a(xaVarC);
                        xaVarArrA[i2] = xaVarA;
                        i2++;
                    }
                }
                uaVarE.a(xaVarArrA, length, iMax - length, vaVar);
            }
        }
        gbVarA.a(xaVarArrA);
        if (z) {
            xa[] xaVarArrB = gbVarA.b();
            if (xaVarArrB == null) {
                xaVarArrB = new xa[iMax];
            } else {
                length2 = xaVarArrB.length;
                if (length2 < iMax) {
                    xaVarArrB = a(xaVarArrB, iMax);
                }
            }
            while (length2 < iMax) {
                xaVarArrB[length2] = xaVarArrA[length2].o();
                length2++;
            }
            gbVarA.b(xaVarArrB);
        }
        uaVarE.a(xaVar, "bc_wnaf", gbVarA);
        return gbVarA;
    }

    public static byte[] a(byte[] bArr, int i) {
        byte[] bArr2 = new byte[i];
        System.arraycopy(bArr, 0, bArr2, 0, i);
        return bArr2;
    }

    public static int[] a(int[] iArr, int i) {
        int[] iArr2 = new int[i];
        System.arraycopy(iArr, 0, iArr2, 0, i);
        return iArr2;
    }

    public static xa[] a(xa[] xaVarArr, int i) {
        xa[] xaVarArr2 = new xa[i];
        System.arraycopy(xaVarArr, 0, xaVarArr2, 0, xaVarArr.length);
        return xaVarArr2;
    }
}
