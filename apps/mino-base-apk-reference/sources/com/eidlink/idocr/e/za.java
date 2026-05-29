package com.eidlink.idocr.e;

import java.math.BigInteger;

/* compiled from: GLVMultiplier.java */
/* loaded from: classes.dex */
public class za extends ra {
    public final ua a;
    public final qf b;

    public za(ua uaVar, qf qfVar) {
        if (uaVar == null || uaVar.l() == null) {
            throw new IllegalArgumentException("Need curve with known group order");
        }
        this.a = uaVar;
        this.b = qfVar;
    }

    @Override // com.eidlink.idocr.e.ra
    public xa b(xa xaVar, BigInteger bigInteger) {
        if (!this.a.a(xaVar.e())) {
            throw new IllegalStateException();
        }
        BigInteger[] bigIntegerArrA = this.b.a(bigInteger.mod(xaVar.e().l()));
        BigInteger bigInteger2 = bigIntegerArrA[0];
        BigInteger bigInteger3 = bigIntegerArrA[1];
        ya yaVarB = this.b.b();
        return this.b.a() ? sa.a(xaVar, bigInteger2, yaVarB, bigInteger3) : sa.a(xaVar, bigInteger2, yaVarB.a(xaVar), bigInteger3);
    }
}
