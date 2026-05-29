package com.eidlink.idocr.e;

import com.eidlink.idocr.e.ua;
import com.eidlink.idocr.e.xa;
import java.math.BigInteger;

/* compiled from: Tnaf.java */
/* loaded from: classes.dex */
public class eb {
    public static final BigInteger a;
    public static final BigInteger b;
    public static final BigInteger c;
    public static final kb[] d;
    public static final byte[][] e;
    public static final kb[] f;
    public static final byte[][] g;

    static {
        BigInteger bigIntegerNegate = ta.b.negate();
        a = bigIntegerNegate;
        b = ta.c.negate();
        BigInteger bigIntegerNegate2 = ta.d.negate();
        c = bigIntegerNegate2;
        d = new kb[]{null, new kb(ta.b, ta.a), null, new kb(bigIntegerNegate2, bigIntegerNegate), null, new kb(bigIntegerNegate, bigIntegerNegate), null, new kb(ta.b, bigIntegerNegate), null};
        e = new byte[][]{null, new byte[]{1}, null, new byte[]{-1, 0, 1}, null, new byte[]{1, 0, 1}, null, new byte[]{-1, 0, 0, 1}};
        BigInteger bigInteger = ta.b;
        f = new kb[]{null, new kb(ta.b, ta.a), null, new kb(bigIntegerNegate2, ta.b), null, new kb(bigIntegerNegate, ta.b), null, new kb(bigInteger, bigInteger), null};
        g = new byte[][]{null, new byte[]{1}, null, new byte[]{-1, 0, 1}, null, new byte[]{1, 0, 1}, null, new byte[]{-1, 0, 0, -1}};
    }

    public static byte a(int i) {
        return (byte) (i == 0 ? -1 : 1);
    }

    public static BigInteger a(byte b2, kb kbVar) {
        BigInteger bigInteger = kbVar.a;
        BigInteger bigIntegerMultiply = bigInteger.multiply(bigInteger);
        BigInteger bigIntegerMultiply2 = kbVar.a.multiply(kbVar.b);
        BigInteger bigInteger2 = kbVar.b;
        BigInteger bigIntegerShiftLeft = bigInteger2.multiply(bigInteger2).shiftLeft(1);
        if (b2 == 1) {
            return bigIntegerMultiply.add(bigIntegerMultiply2).add(bigIntegerShiftLeft);
        }
        if (b2 == -1) {
            return bigIntegerMultiply.subtract(bigIntegerMultiply2).add(bigIntegerShiftLeft);
        }
        throw new IllegalArgumentException("mu must be 1 or -1");
    }

    /* JADX WARN: Code restructure failed: missing block: B:30:0x0083, code lost:
    
        if (r5.a(com.eidlink.idocr.e.ta.b) >= 0) goto L34;
     */
    /* JADX WARN: Removed duplicated region for block: B:25:0x0071  */
    /*
        Code decompiled incorrectly, please refer to instructions dump.
    */
    public static kb a(db dbVar, db dbVar2, byte b2) {
        db dbVarC;
        db dbVarA;
        db dbVarC2;
        if (dbVar2.b() != dbVar.b()) {
            throw new IllegalArgumentException("lambda0 and lambda1 do not have same scale");
        }
        int i = -1;
        int i2 = 1;
        if (b2 != 1 && b2 != -1) {
            throw new IllegalArgumentException("mu must be 1 or -1");
        }
        BigInteger bigIntegerD = dbVar.d();
        BigInteger bigIntegerD2 = dbVar2.d();
        db dbVarB = dbVar.b(bigIntegerD);
        db dbVarB2 = dbVar2.b(bigIntegerD2);
        db dbVarA2 = dbVarB.a(dbVarB);
        if (b2 == 1) {
            dbVarC = dbVarA2.a(dbVarB2);
        } else {
            dbVarC = dbVarA2.c(dbVarB2);
        }
        db dbVarA3 = dbVarB2.a(dbVarB2).a(dbVarB2);
        db dbVarA4 = dbVarA3.a(dbVarB2);
        if (b2 == 1) {
            dbVarA = dbVarB.c(dbVarA3);
            dbVarC2 = dbVarB.a(dbVarA4);
        } else {
            dbVarA = dbVarB.a(dbVarA3);
            dbVarC2 = dbVarB.c(dbVarA4);
        }
        byte b3 = 0;
        if (dbVarC.a(ta.b) >= 0) {
            if (dbVarA.a(a) < 0) {
                i2 = 0;
                b3 = b2;
            }
        } else if (dbVarC2.a(ta.c) < 0) {
            i2 = 0;
        }
        if (dbVarC.a(a) >= 0) {
            if (dbVarC2.a(b) < 0) {
            }
            i = i2;
            return new kb(bigIntegerD.add(BigInteger.valueOf(i)), bigIntegerD2.add(BigInteger.valueOf(b3)));
        }
        b3 = (byte) (-b2);
        i = i2;
        return new kb(bigIntegerD.add(BigInteger.valueOf(i)), bigIntegerD2.add(BigInteger.valueOf(b3)));
    }

    public static db a(BigInteger bigInteger, BigInteger bigInteger2, BigInteger bigInteger3, byte b2, int i, int i2) {
        BigInteger bigIntegerMultiply = bigInteger2.multiply(bigInteger.shiftRight(((i - r0) - 2) + b2));
        BigInteger bigIntegerAdd = bigIntegerMultiply.add(bigInteger3.multiply(bigIntegerMultiply.shiftRight(i)));
        int i3 = (((i + 5) / 2) + i2) - i2;
        BigInteger bigIntegerShiftRight = bigIntegerAdd.shiftRight(i3);
        if (bigIntegerAdd.testBit(i3 - 1)) {
            bigIntegerShiftRight = bigIntegerShiftRight.add(ta.b);
        }
        return new db(bigIntegerShiftRight, i2);
    }

    public static BigInteger[] a(byte b2, int i, boolean z) {
        BigInteger bigInteger;
        BigInteger bigIntegerSubtract;
        if (b2 != 1 && b2 != -1) {
            throw new IllegalArgumentException("mu must be 1 or -1");
        }
        if (z) {
            bigInteger = ta.c;
            bigIntegerSubtract = BigInteger.valueOf(b2);
        } else {
            bigInteger = ta.a;
            bigIntegerSubtract = ta.b;
        }
        int i2 = 1;
        while (i2 < i) {
            i2++;
            BigInteger bigInteger2 = bigIntegerSubtract;
            bigIntegerSubtract = (b2 == 1 ? bigIntegerSubtract : bigIntegerSubtract.negate()).subtract(bigInteger.shiftLeft(1));
            bigInteger = bigInteger2;
        }
        return new BigInteger[]{bigInteger, bigIntegerSubtract};
    }

    public static BigInteger a(byte b2, int i) {
        if (i == 4) {
            if (b2 == 1) {
                return BigInteger.valueOf(6L);
            }
            return BigInteger.valueOf(10L);
        }
        BigInteger[] bigIntegerArrA = a(b2, i, false);
        BigInteger bit = ta.a.setBit(i);
        return ta.c.multiply(bigIntegerArrA[0]).multiply(bigIntegerArrA[1].modInverse(bit)).mod(bit);
    }

    public static BigInteger[] a(ua.a aVar) {
        if (aVar.n()) {
            int i = aVar.i();
            int iIntValue = aVar.d().l().intValue();
            byte bA = a(iIntValue);
            int iA = a(aVar.f());
            BigInteger[] bigIntegerArrA = a(bA, (i + 3) - iIntValue, false);
            if (bA == 1) {
                bigIntegerArrA[0] = bigIntegerArrA[0].negate();
                bigIntegerArrA[1] = bigIntegerArrA[1].negate();
            }
            return new BigInteger[]{ta.b.add(bigIntegerArrA[1]).shiftRight(iA), ta.b.add(bigIntegerArrA[0]).shiftRight(iA).negate()};
        }
        throw new IllegalArgumentException("si is defined for Koblitz curves only");
    }

    public static int a(BigInteger bigInteger) {
        if (bigInteger != null) {
            if (bigInteger.equals(ta.c)) {
                return 1;
            }
            if (bigInteger.equals(ta.e)) {
                return 2;
            }
        }
        throw new IllegalArgumentException("h (Cofactor) must be 2 or 4");
    }

    public static kb a(BigInteger bigInteger, int i, byte b2, BigInteger[] bigIntegerArr, byte b3, byte b4) {
        BigInteger bigIntegerSubtract;
        if (b3 == 1) {
            bigIntegerSubtract = bigIntegerArr[0].add(bigIntegerArr[1]);
        } else {
            bigIntegerSubtract = bigIntegerArr[0].subtract(bigIntegerArr[1]);
        }
        BigInteger bigInteger2 = a(b3, i, true)[1];
        kb kbVarA = a(a(bigInteger, bigIntegerArr[0], bigInteger2, b2, i, b4), a(bigInteger, bigIntegerArr[1], bigInteger2, b2, i, b4), b3);
        return new kb(bigInteger.subtract(bigIntegerSubtract.multiply(kbVarA.a)).subtract(BigInteger.valueOf(2L).multiply(bigIntegerArr[1]).multiply(kbVarA.b)), bigIntegerArr[1].multiply(kbVarA.a).subtract(bigIntegerArr[0].multiply(kbVarA.b)));
    }

    public static xa.a a(xa.a aVar, byte[] bArr) {
        xa.a aVar2 = (xa.a) aVar.e().j();
        xa.a aVar3 = (xa.a) aVar.o();
        int i = 0;
        for (int length = bArr.length - 1; length >= 0; length--) {
            i++;
            byte b2 = bArr[length];
            if (b2 != 0) {
                aVar2 = (xa.a) aVar2.c(i).a(b2 > 0 ? aVar : aVar3);
                i = 0;
            }
        }
        return i > 0 ? aVar2.c(i) : aVar2;
    }

    public static byte[] a(byte b2, kb kbVar, byte b3, BigInteger bigInteger, BigInteger bigInteger2, kb[] kbVarArr) {
        BigInteger bigIntegerSubtract;
        int iIntValue;
        boolean z;
        if (b2 != 1 && b2 != -1) {
            throw new IllegalArgumentException("mu must be 1 or -1");
        }
        int iBitLength = a(b2, kbVar).bitLength();
        byte[] bArr = new byte[iBitLength > 30 ? iBitLength + 4 + b3 : b3 + 34];
        BigInteger bigIntegerShiftRight = bigInteger.shiftRight(1);
        BigInteger bigIntegerAdd = kbVar.a;
        BigInteger bigIntegerAdd2 = kbVar.b;
        int i = 0;
        while (true) {
            if (bigIntegerAdd.equals(ta.a) && bigIntegerAdd2.equals(ta.a)) {
                return bArr;
            }
            if (bigIntegerAdd.testBit(0)) {
                BigInteger bigIntegerMod = bigIntegerAdd.add(bigIntegerAdd2.multiply(bigInteger2)).mod(bigInteger);
                if (bigIntegerMod.compareTo(bigIntegerShiftRight) >= 0) {
                    iIntValue = bigIntegerMod.subtract(bigInteger).intValue();
                } else {
                    iIntValue = bigIntegerMod.intValue();
                }
                byte b4 = (byte) iIntValue;
                bArr[i] = b4;
                if (b4 < 0) {
                    b4 = (byte) (-b4);
                    z = false;
                } else {
                    z = true;
                }
                if (z) {
                    bigIntegerAdd = bigIntegerAdd.subtract(kbVarArr[b4].a);
                    bigIntegerAdd2 = bigIntegerAdd2.subtract(kbVarArr[b4].b);
                } else {
                    bigIntegerAdd = bigIntegerAdd.add(kbVarArr[b4].a);
                    bigIntegerAdd2 = bigIntegerAdd2.add(kbVarArr[b4].b);
                }
            } else {
                bArr[i] = 0;
            }
            if (b2 == 1) {
                bigIntegerSubtract = bigIntegerAdd2.add(bigIntegerAdd.shiftRight(1));
            } else {
                bigIntegerSubtract = bigIntegerAdd2.subtract(bigIntegerAdd.shiftRight(1));
            }
            BigInteger bigIntegerNegate = bigIntegerAdd.shiftRight(1).negate();
            i++;
            bigIntegerAdd = bigIntegerSubtract;
            bigIntegerAdd2 = bigIntegerNegate;
        }
    }

    public static xa.a[] a(xa.a aVar, byte b2) {
        byte[][] bArr = b2 == 0 ? e : g;
        xa.a[] aVarArr = new xa.a[(bArr.length + 1) >>> 1];
        aVarArr[0] = aVar;
        int length = bArr.length;
        for (int i = 3; i < length; i += 2) {
            aVarArr[i >>> 1] = a(aVar, bArr[i]);
        }
        aVar.e().a(aVarArr);
        return aVarArr;
    }
}
