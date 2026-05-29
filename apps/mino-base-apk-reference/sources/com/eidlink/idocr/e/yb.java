package com.eidlink.idocr.e;

import com.eidlink.idocr.e.xa;

/* compiled from: SecP160K1Point.java */
/* loaded from: classes.dex */
public class yb extends xa.b {
    public yb(ua uaVar, va vaVar, va vaVar2) {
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
        fc fcVar = (fc) this.b;
        fc fcVar2 = (fc) this.c;
        fc fcVar3 = (fc) xaVar.j();
        fc fcVar4 = (fc) xaVar.k();
        fc fcVar5 = (fc) this.d[0];
        fc fcVar6 = (fc) xaVar.a(0);
        int[] iArrB = eg.b();
        int[] iArrA = eg.a();
        int[] iArrA2 = eg.a();
        int[] iArrA3 = eg.a();
        boolean zF = fcVar5.f();
        if (zF) {
            iArr = fcVar3.f;
            iArr2 = fcVar4.f;
        } else {
            ec.d(fcVar5.f, iArrA2);
            ec.b(iArrA2, fcVar3.f, iArrA);
            ec.b(iArrA2, fcVar5.f, iArrA2);
            ec.b(iArrA2, fcVar4.f, iArrA2);
            iArr = iArrA;
            iArr2 = iArrA2;
        }
        boolean zF2 = fcVar6.f();
        if (zF2) {
            iArr3 = fcVar.f;
            iArr4 = fcVar2.f;
        } else {
            ec.d(fcVar6.f, iArrA3);
            ec.b(iArrA3, fcVar.f, iArrB);
            ec.b(iArrA3, fcVar6.f, iArrA3);
            ec.b(iArrA3, fcVar2.f, iArrA3);
            iArr3 = iArrB;
            iArr4 = iArrA3;
        }
        int[] iArrA4 = eg.a();
        ec.d(iArr3, iArr, iArrA4);
        ec.d(iArr4, iArr2, iArrA);
        if (eg.b(iArrA4)) {
            return eg.b(iArrA) ? t() : uaVarE.j();
        }
        ec.d(iArrA4, iArrA2);
        int[] iArrA5 = eg.a();
        ec.b(iArrA2, iArrA4, iArrA5);
        ec.b(iArrA2, iArr3, iArrA2);
        ec.b(iArrA5, iArrA5);
        eg.c(iArr4, iArrA5, iArrB);
        ec.a(eg.b(iArrA2, iArrA2, iArrA5), iArrA5);
        fc fcVar7 = new fc(iArrA3);
        ec.d(iArrA, fcVar7.f);
        int[] iArr5 = fcVar7.f;
        ec.d(iArr5, iArrA5, iArr5);
        fc fcVar8 = new fc(iArrA5);
        ec.d(iArrA2, fcVar7.f, fcVar8.f);
        ec.c(fcVar8.f, iArrA, iArrB);
        ec.c(iArrB, fcVar8.f);
        fc fcVar9 = new fc(iArrA4);
        if (!zF) {
            int[] iArr6 = fcVar9.f;
            ec.b(iArr6, fcVar5.f, iArr6);
        }
        if (!zF2) {
            int[] iArr7 = fcVar9.f;
            ec.b(iArr7, fcVar6.f, iArr7);
        }
        return new yb(uaVarE, fcVar7, fcVar8, new va[]{fcVar9}, this.e);
    }

    @Override // com.eidlink.idocr.e.xa
    public xa c(xa xaVar) {
        return this == xaVar ? s() : l() ? xaVar : xaVar.l() ? t() : this.c.g() ? xaVar : t().a(xaVar);
    }

    @Override // com.eidlink.idocr.e.xa
    public xa o() {
        return l() ? this : new yb(this.a, this.b, this.c.h(), this.d, this.e);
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
        fc fcVar = (fc) this.c;
        if (fcVar.g()) {
            return uaVarE.j();
        }
        fc fcVar2 = (fc) this.b;
        fc fcVar3 = (fc) this.d[0];
        int[] iArrA = eg.a();
        ec.d(fcVar.f, iArrA);
        int[] iArrA2 = eg.a();
        ec.d(iArrA, iArrA2);
        int[] iArrA3 = eg.a();
        ec.d(fcVar2.f, iArrA3);
        ec.a(eg.b(iArrA3, iArrA3, iArrA3), iArrA3);
        ec.b(iArrA, fcVar2.f, iArrA);
        ec.a(ng.c(5, iArrA, 2, 0), iArrA);
        int[] iArrA4 = eg.a();
        ec.a(ng.a(5, iArrA2, 3, 0, iArrA4), iArrA4);
        fc fcVar4 = new fc(iArrA2);
        ec.d(iArrA3, fcVar4.f);
        int[] iArr = fcVar4.f;
        ec.d(iArr, iArrA, iArr);
        int[] iArr2 = fcVar4.f;
        ec.d(iArr2, iArrA, iArr2);
        fc fcVar5 = new fc(iArrA);
        ec.d(iArrA, fcVar4.f, fcVar5.f);
        int[] iArr3 = fcVar5.f;
        ec.b(iArr3, iArrA3, iArr3);
        int[] iArr4 = fcVar5.f;
        ec.d(iArr4, iArrA4, iArr4);
        fc fcVar6 = new fc(iArrA3);
        ec.e(fcVar.f, fcVar6.f);
        if (!fcVar3.f()) {
            int[] iArr5 = fcVar6.f;
            ec.b(iArr5, fcVar3.f, iArr5);
        }
        return new yb(uaVarE, fcVar4, fcVar5, new va[]{fcVar6}, this.e);
    }

    public yb(ua uaVar, va vaVar, va vaVar2, boolean z) {
        super(uaVar, vaVar, vaVar2);
        if ((vaVar == null) != (vaVar2 == null)) {
            throw new IllegalArgumentException("Exactly one of the field elements is null");
        }
        this.e = z;
    }

    public yb(ua uaVar, va vaVar, va vaVar2, va[] vaVarArr, boolean z) {
        super(uaVar, vaVar, vaVar2, vaVarArr);
        this.e = z;
    }
}
