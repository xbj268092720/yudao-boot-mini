package com.eidlink.idocr.e;

import java.math.BigInteger;

/* compiled from: GLVTypeBEndomorphism.java */
/* loaded from: classes.dex */
public class rf implements qf {
    public final sf a;
    public final ya b;

    public rf(ua uaVar, sf sfVar) {
        this.a = sfVar;
        this.b = new cb(uaVar.a(sfVar.a()));
    }

    @Override // com.eidlink.idocr.e.pf
    public boolean a() {
        return true;
    }

    @Override // com.eidlink.idocr.e.qf
    public BigInteger[] a(BigInteger bigInteger) {
        int iB = this.a.b();
        BigInteger bigIntegerA = a(bigInteger, this.a.c(), iB);
        BigInteger bigIntegerA2 = a(bigInteger, this.a.d(), iB);
        sf sfVar = this.a;
        return new BigInteger[]{bigInteger.subtract(bigIntegerA.multiply(sfVar.e()).add(bigIntegerA2.multiply(sfVar.g()))), bigIntegerA.multiply(sfVar.f()).add(bigIntegerA2.multiply(sfVar.h())).negate()};
    }

    @Override // com.eidlink.idocr.e.pf
    public ya b() {
        return this.b;
    }

    public BigInteger a(BigInteger bigInteger, BigInteger bigInteger2, int i) {
        boolean z = bigInteger2.signum() < 0;
        BigInteger bigIntegerMultiply = bigInteger.multiply(bigInteger2.abs());
        boolean zTestBit = bigIntegerMultiply.testBit(i - 1);
        BigInteger bigIntegerShiftRight = bigIntegerMultiply.shiftRight(i);
        if (zTestBit) {
            bigIntegerShiftRight = bigIntegerShiftRight.add(ta.b);
        }
        return z ? bigIntegerShiftRight.negate() : bigIntegerShiftRight;
    }
}
