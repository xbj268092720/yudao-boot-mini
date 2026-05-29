package com.eidlink.idocr.e;

import java.math.BigInteger;
import java.security.spec.ECField;
import java.security.spec.ECFieldF2m;
import java.security.spec.ECFieldFp;
import java.security.spec.ECParameterSpec;
import java.security.spec.EllipticCurve;

/* compiled from: ECNamedCurveSpec.java */
/* loaded from: classes.dex */
public class pa extends ECParameterSpec {
    public String a;

    public pa(String str, ua uaVar, xa xaVar, BigInteger bigInteger, BigInteger bigInteger2, byte[] bArr) {
        super(a(uaVar, bArr), w9.a(xaVar), bigInteger, bigInteger2.intValue());
        this.a = str;
    }

    public static EllipticCurve a(ua uaVar, byte[] bArr) {
        return new EllipticCurve(a(uaVar.h()), uaVar.d().l(), uaVar.e().l(), bArr);
    }

    public static ECField a(uf ufVar) {
        if (sa.b(ufVar)) {
            return new ECFieldFp(ufVar.b());
        }
        yf yfVarC = ((zf) ufVar).c();
        int[] iArrA = yfVarC.a();
        return new ECFieldF2m(yfVarC.b(), fk.c(fk.a(iArrA, 1, iArrA.length - 1)));
    }

    public String a() {
        return this.a;
    }
}
