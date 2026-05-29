package com.eidlink.idocr.e;

import java.math.BigInteger;

/* compiled from: WNafL2RMultiplier.java */
/* loaded from: classes.dex */
public class fb extends ra {
    public int a(int i) {
        return hb.a(i);
    }

    @Override // com.eidlink.idocr.e.ra
    public xa b(xa xaVar, BigInteger bigInteger) {
        xa xaVarA;
        int iMax = Math.max(2, Math.min(16, a(bigInteger.bitLength())));
        gb gbVarA = hb.a(xaVar, iMax, true);
        xa[] xaVarArrA = gbVarA.a();
        xa[] xaVarArrB = gbVarA.b();
        int[] iArrA = hb.a(iMax, bigInteger);
        xa xaVarJ = xaVar.e().j();
        int length = iArrA.length;
        if (length > 1) {
            length--;
            int i = iArrA[length];
            int i2 = i >> 16;
            int i3 = i & 65535;
            int iAbs = Math.abs(i2);
            xa[] xaVarArr = i2 < 0 ? xaVarArrB : xaVarArrA;
            if ((iAbs << 2) < (1 << iMax)) {
                byte b = ab.X[iAbs];
                int i4 = iMax - b;
                xaVarA = xaVarArr[((1 << (iMax - 1)) - 1) >>> 1].a(xaVarArr[(((iAbs ^ (1 << (b - 1))) << i4) + 1) >>> 1]);
                i3 -= i4;
            } else {
                xaVarA = xaVarArr[iAbs >>> 1];
            }
            xaVarJ = xaVarA.b(i3);
        }
        while (length > 0) {
            length--;
            int i5 = iArrA[length];
            int i6 = i5 >> 16;
            xaVarJ = xaVarJ.c((i6 < 0 ? xaVarArrB : xaVarArrA)[Math.abs(i6) >>> 1]).b(i5 & 65535);
        }
        return xaVarJ;
    }
}
