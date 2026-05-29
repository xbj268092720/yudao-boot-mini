package com.eidlink.idocr.e;

import com.eidlink.idocr.e.xa;

/* compiled from: SecP521R1Point.java */
/* loaded from: classes.dex */
public class md extends xa.b {
    public md(ua uaVar, va vaVar, va vaVar2) {
        this(uaVar, vaVar, vaVar2, false);
    }

    @Override // com.eidlink.idocr.e.xa
    public xa a(xa xaVar) {
        int[] iArr;
        int[] iArr2;
        int[] iArr3;
        int[] iArr4;
        if (l()) {
            return xaVar;
        }
        if (xaVar.l()) {
            return this;
        }
        if (this == xaVar) {
            return t();
        }
        ua uaVarE = e();
        ld ldVar = (ld) this.b;
        ld ldVar2 = (ld) this.c;
        ld ldVar3 = (ld) xaVar.j();
        ld ldVar4 = (ld) xaVar.k();
        ld ldVar5 = (ld) this.d[0];
        ld ldVar6 = (ld) xaVar.a(0);
        int[] iArrA = ng.a(17);
        int[] iArrA2 = ng.a(17);
        int[] iArrA3 = ng.a(17);
        int[] iArrA4 = ng.a(17);
        boolean zF = ldVar5.f();
        if (zF) {
            iArr = ldVar3.f;
            iArr2 = ldVar4.f;
        } else {
            kd.e(ldVar5.f, iArrA3);
            kd.c(iArrA3, ldVar3.f, iArrA2);
            kd.c(iArrA3, ldVar5.f, iArrA3);
            kd.c(iArrA3, ldVar4.f, iArrA3);
            iArr = iArrA2;
            iArr2 = iArrA3;
        }
        boolean zF2 = ldVar6.f();
        if (zF2) {
            iArr3 = ldVar.f;
            iArr4 = ldVar2.f;
        } else {
            kd.e(ldVar6.f, iArrA4);
            kd.c(iArrA4, ldVar.f, iArrA);
            kd.c(iArrA4, ldVar6.f, iArrA4);
            kd.c(iArrA4, ldVar2.f, iArrA4);
            iArr3 = iArrA;
            iArr4 = iArrA4;
        }
        int[] iArrA5 = ng.a(17);
        kd.d(iArr3, iArr, iArrA5);
        kd.d(iArr4, iArr2, iArrA2);
        if (ng.e(17, iArrA5)) {
            return ng.e(17, iArrA2) ? t() : uaVarE.j();
        }
        kd.e(iArrA5, iArrA3);
        int[] iArrA6 = ng.a(17);
        kd.c(iArrA3, iArrA5, iArrA6);
        kd.c(iArrA3, iArr3, iArrA3);
        kd.c(iArr4, iArrA6, iArrA);
        ld ldVar7 = new ld(iArrA4);
        kd.e(iArrA2, ldVar7.f);
        int[] iArr5 = ldVar7.f;
        kd.a(iArr5, iArrA6, iArr5);
        int[] iArr6 = ldVar7.f;
        kd.d(iArr6, iArrA3, iArr6);
        int[] iArr7 = ldVar7.f;
        kd.d(iArr7, iArrA3, iArr7);
        ld ldVar8 = new ld(iArrA6);
        kd.d(iArrA3, ldVar7.f, ldVar8.f);
        kd.c(ldVar8.f, iArrA2, iArrA2);
        kd.d(iArrA2, iArrA, ldVar8.f);
        ld ldVar9 = new ld(iArrA5);
        if (!zF) {
            int[] iArr8 = ldVar9.f;
            kd.c(iArr8, ldVar5.f, iArr8);
        }
        if (!zF2) {
            int[] iArr9 = ldVar9.f;
            kd.c(iArr9, ldVar6.f, iArr9);
        }
        return new md(uaVarE, ldVar7, ldVar8, new va[]{ldVar9}, this.e);
    }

    @Override // com.eidlink.idocr.e.xa
    public xa c(xa xaVar) {
        return this == xaVar ? s() : l() ? xaVar : xaVar.l() ? t() : this.c.g() ? xaVar : t().a(xaVar);
    }

    @Override // com.eidlink.idocr.e.xa
    public xa o() {
        return l() ? this : new md(this.a, this.b, this.c.h(), this.d, this.e);
    }

    @Override // com.eidlink.idocr.e.xa
    public xa s() {
        return (l() || this.c.g()) ? this : t().a(this);
    }

    @Override // com.eidlink.idocr.e.xa
    public xa t() {
        if (l()) {
            return this;
        }
        ua uaVarE = e();
        ld ldVar = (ld) this.c;
        if (ldVar.g()) {
            return uaVarE.j();
        }
        ld ldVar2 = (ld) this.b;
        ld ldVar3 = (ld) this.d[0];
        int[] iArrA = ng.a(17);
        int[] iArrA2 = ng.a(17);
        int[] iArrA3 = ng.a(17);
        kd.e(ldVar.f, iArrA3);
        int[] iArrA4 = ng.a(17);
        kd.e(iArrA3, iArrA4);
        boolean zF = ldVar3.f();
        int[] iArr = ldVar3.f;
        if (!zF) {
            kd.e(iArr, iArrA2);
            iArr = iArrA2;
        }
        kd.d(ldVar2.f, iArr, iArrA);
        kd.a(ldVar2.f, iArr, iArrA2);
        kd.c(iArrA2, iArrA, iArrA2);
        ng.b(17, iArrA2, iArrA2, iArrA2);
        kd.a(iArrA2);
        kd.c(iArrA3, ldVar2.f, iArrA3);
        ng.c(17, iArrA3, 2, 0);
        kd.a(iArrA3);
        ng.a(17, iArrA4, 3, 0, iArrA);
        kd.a(iArrA);
        ld ldVar4 = new ld(iArrA4);
        kd.e(iArrA2, ldVar4.f);
        int[] iArr2 = ldVar4.f;
        kd.d(iArr2, iArrA3, iArr2);
        int[] iArr3 = ldVar4.f;
        kd.d(iArr3, iArrA3, iArr3);
        ld ldVar5 = new ld(iArrA3);
        kd.d(iArrA3, ldVar4.f, ldVar5.f);
        int[] iArr4 = ldVar5.f;
        kd.c(iArr4, iArrA2, iArr4);
        int[] iArr5 = ldVar5.f;
        kd.d(iArr5, iArrA, iArr5);
        ld ldVar6 = new ld(iArrA2);
        kd.f(ldVar.f, ldVar6.f);
        if (!zF) {
            int[] iArr6 = ldVar6.f;
            kd.c(iArr6, ldVar3.f, iArr6);
        }
        return new md(uaVarE, ldVar4, ldVar5, new va[]{ldVar6}, this.e);
    }

    public md(ua uaVar, va vaVar, va vaVar2, boolean z) {
        super(uaVar, vaVar, vaVar2);
        if ((vaVar == null) != (vaVar2 == null)) {
            throw new IllegalArgumentException("Exactly one of the field elements is null");
        }
        this.e = z;
    }

    public md(ua uaVar, va vaVar, va vaVar2, va[] vaVarArr, boolean z) {
        super(uaVar, vaVar, vaVar2, vaVarArr);
        this.e = z;
    }
}
