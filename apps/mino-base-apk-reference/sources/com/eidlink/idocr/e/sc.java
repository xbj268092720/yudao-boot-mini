package com.eidlink.idocr.e;

import com.eidlink.idocr.e.xa;

/* compiled from: SecP224K1Point.java */
/* loaded from: classes.dex */
public class sc extends xa.b {
    public sc(ua uaVar, va vaVar, va vaVar2) {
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
        rc rcVar = (rc) this.b;
        rc rcVar2 = (rc) this.c;
        rc rcVar3 = (rc) xaVar.j();
        rc rcVar4 = (rc) xaVar.k();
        rc rcVar5 = (rc) this.d[0];
        rc rcVar6 = (rc) xaVar.a(0);
        int[] iArrB = gg.b();
        int[] iArrA = gg.a();
        int[] iArrA2 = gg.a();
        int[] iArrA3 = gg.a();
        boolean zF = rcVar5.f();
        if (zF) {
            iArr = rcVar3.f;
            iArr2 = rcVar4.f;
        } else {
            qc.d(rcVar5.f, iArrA2);
            qc.b(iArrA2, rcVar3.f, iArrA);
            qc.b(iArrA2, rcVar5.f, iArrA2);
            qc.b(iArrA2, rcVar4.f, iArrA2);
            iArr = iArrA;
            iArr2 = iArrA2;
        }
        boolean zF2 = rcVar6.f();
        if (zF2) {
            iArr3 = rcVar.f;
            iArr4 = rcVar2.f;
        } else {
            qc.d(rcVar6.f, iArrA3);
            qc.b(iArrA3, rcVar.f, iArrB);
            qc.b(iArrA3, rcVar6.f, iArrA3);
            qc.b(iArrA3, rcVar2.f, iArrA3);
            iArr3 = iArrB;
            iArr4 = iArrA3;
        }
        int[] iArrA4 = gg.a();
        qc.d(iArr3, iArr, iArrA4);
        qc.d(iArr4, iArr2, iArrA);
        if (gg.b(iArrA4)) {
            return gg.b(iArrA) ? t() : uaVarE.j();
        }
        qc.d(iArrA4, iArrA2);
        int[] iArrA5 = gg.a();
        qc.b(iArrA2, iArrA4, iArrA5);
        qc.b(iArrA2, iArr3, iArrA2);
        qc.b(iArrA5, iArrA5);
        gg.c(iArr4, iArrA5, iArrB);
        qc.a(gg.b(iArrA2, iArrA2, iArrA5), iArrA5);
        rc rcVar7 = new rc(iArrA3);
        qc.d(iArrA, rcVar7.f);
        int[] iArr5 = rcVar7.f;
        qc.d(iArr5, iArrA5, iArr5);
        rc rcVar8 = new rc(iArrA5);
        qc.d(iArrA2, rcVar7.f, rcVar8.f);
        qc.c(rcVar8.f, iArrA, iArrB);
        qc.c(iArrB, rcVar8.f);
        rc rcVar9 = new rc(iArrA4);
        if (!zF) {
            int[] iArr6 = rcVar9.f;
            qc.b(iArr6, rcVar5.f, iArr6);
        }
        if (!zF2) {
            int[] iArr7 = rcVar9.f;
            qc.b(iArr7, rcVar6.f, iArr7);
        }
        return new sc(uaVarE, rcVar7, rcVar8, new va[]{rcVar9}, this.e);
    }

    @Override // com.eidlink.idocr.e.xa
    public xa c(xa xaVar) {
        return this == xaVar ? s() : l() ? xaVar : xaVar.l() ? t() : this.c.g() ? xaVar : t().a(xaVar);
    }

    @Override // com.eidlink.idocr.e.xa
    public xa o() {
        return l() ? this : new sc(this.a, this.b, this.c.h(), this.d, this.e);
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
        rc rcVar = (rc) this.c;
        if (rcVar.g()) {
            return uaVarE.j();
        }
        rc rcVar2 = (rc) this.b;
        rc rcVar3 = (rc) this.d[0];
        int[] iArrA = gg.a();
        qc.d(rcVar.f, iArrA);
        int[] iArrA2 = gg.a();
        qc.d(iArrA, iArrA2);
        int[] iArrA3 = gg.a();
        qc.d(rcVar2.f, iArrA3);
        qc.a(gg.b(iArrA3, iArrA3, iArrA3), iArrA3);
        qc.b(iArrA, rcVar2.f, iArrA);
        qc.a(ng.c(7, iArrA, 2, 0), iArrA);
        int[] iArrA4 = gg.a();
        qc.a(ng.a(7, iArrA2, 3, 0, iArrA4), iArrA4);
        rc rcVar4 = new rc(iArrA2);
        qc.d(iArrA3, rcVar4.f);
        int[] iArr = rcVar4.f;
        qc.d(iArr, iArrA, iArr);
        int[] iArr2 = rcVar4.f;
        qc.d(iArr2, iArrA, iArr2);
        rc rcVar5 = new rc(iArrA);
        qc.d(iArrA, rcVar4.f, rcVar5.f);
        int[] iArr3 = rcVar5.f;
        qc.b(iArr3, iArrA3, iArr3);
        int[] iArr4 = rcVar5.f;
        qc.d(iArr4, iArrA4, iArr4);
        rc rcVar6 = new rc(iArrA3);
        qc.e(rcVar.f, rcVar6.f);
        if (!rcVar3.f()) {
            int[] iArr5 = rcVar6.f;
            qc.b(iArr5, rcVar3.f, iArr5);
        }
        return new sc(uaVarE, rcVar4, rcVar5, new va[]{rcVar6}, this.e);
    }

    public sc(ua uaVar, va vaVar, va vaVar2, boolean z) {
        super(uaVar, vaVar, vaVar2);
        if ((vaVar == null) != (vaVar2 == null)) {
            throw new IllegalArgumentException("Exactly one of the field elements is null");
        }
        this.e = z;
    }

    public sc(ua uaVar, va vaVar, va vaVar2, va[] vaVarArr, boolean z) {
        super(uaVar, vaVar, vaVar2, vaVarArr);
        this.e = z;
    }
}
