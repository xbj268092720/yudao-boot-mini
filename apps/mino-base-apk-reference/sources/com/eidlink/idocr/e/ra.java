package com.eidlink.idocr.e;

import java.math.BigInteger;

/* compiled from: AbstractECMultiplier.java */
/* loaded from: classes.dex */
public abstract class ra implements wa {
    @Override // com.eidlink.idocr.e.wa
    public xa a(xa xaVar, BigInteger bigInteger) {
        int iSignum = bigInteger.signum();
        if (iSignum == 0 || xaVar.l()) {
            return xaVar.e().j();
        }
        xa xaVarB = b(xaVar, bigInteger.abs());
        if (iSignum <= 0) {
            xaVarB = xaVarB.o();
        }
        return sa.a(xaVarB);
    }

    public abstract xa b(xa xaVar, BigInteger bigInteger);
}
