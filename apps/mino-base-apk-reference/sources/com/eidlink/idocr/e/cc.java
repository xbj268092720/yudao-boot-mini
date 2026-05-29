package com.eidlink.idocr.e;

import com.eidlink.idocr.e.xa;

/* compiled from: SecP160R1Point.java */
/* loaded from: classes.dex */
public class cc extends xa.b {
    public cc(ua uaVar, va vaVar, va vaVar2) {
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
        bc bcVar = (bc) this.b;
        bc bcVar2 = (bc) this.c;
        bc bcVar3 = (bc) xaVar.j();
        bc bcVar4 = (bc) xaVar.k();
        bc bcVar5 = (bc) this.d[0];
        bc bcVar6 = (bc) xaVar.a(0);
        int[] iArrB = eg.b();
        int[] iArrA = eg.a();
        int[] iArrA2 = eg.a();
        int[] iArrA3 = eg.a();
        boolean zF = bcVar5.f();
        if (zF) {
            iArr = bcVar3.f;
            iArr2 = bcVar4.f;
        } else {
            ac.d(bcVar5.f, iArrA2);
            ac.b(iArrA2, bcVar3.f, iArrA);
            ac.b(iArrA2, bcVar5.f, iArrA2);
            ac.b(iArrA2, bcVar4.f, iArrA2);
            iArr = iArrA;
            iArr2 = iArrA2;
        }
        boolean zF2 = bcVar6.f();
        if (zF2) {
            iArr3 = bcVar.f;
            iArr4 = bcVar2.f;
        } else {
            ac.d(bcVar6.f, iArrA3);
            ac.b(iArrA3, bcVar.f, iArrB);
            ac.b(iArrA3, bcVar6.f, iArrA3);
            ac.b(iArrA3, bcVar2.f, iArrA3);
            iArr3 = iArrB;
            iArr4 = iArrA3;
        }
        int[] iArrA4 = eg.a();
        ac.d(iArr3, iArr, iArrA4);
        ac.d(iArr4, iArr2, iArrA);
        if (eg.b(iArrA4)) {
            return eg.b(iArrA) ? t() : uaVarE.j();
        }
        ac.d(iArrA4, iArrA2);
        int[] iArrA5 = eg.a();
        ac.b(iArrA2, iArrA4, iArrA5);
        ac.b(iArrA2, iArr3, iArrA2);
        ac.b(iArrA5, iArrA5);
        eg.c(iArr4, iArrA5, iArrB);
        ac.a(eg.b(iArrA2, iArrA2, iArrA5), iArrA5);
        bc bcVar7 = new bc(iArrA3);
        ac.d(iArrA, bcVar7.f);
        int[] iArr5 = bcVar7.f;
        ac.d(iArr5, iArrA5, iArr5);
        bc bcVar8 = new bc(iArrA5);
        ac.d(iArrA2, bcVar7.f, bcVar8.f);
        ac.c(bcVar8.f, iArrA, iArrB);
        ac.c(iArrB, bcVar8.f);
        bc bcVar9 = new bc(iArrA4);
        if (!zF) {
            int[] iArr6 = bcVar9.f;
            ac.b(iArr6, bcVar5.f, iArr6);
        }
        if (!zF2) {
            int[] iArr7 = bcVar9.f;
            ac.b(iArr7, bcVar6.f, iArr7);
        }
        return new cc(uaVarE, bcVar7, bcVar8, new va[]{bcVar9}, this.e);
    }

    @Override // com.eidlink.idocr.e.xa
    public xa c(xa xaVar) {
        return this == xaVar ? s() : l() ? xaVar : xaVar.l() ? t() : this.c.g() ? xaVar : t().a(xaVar);
    }

    @Override // com.eidlink.idocr.e.xa
    public xa o() {
        return l() ? this : new cc(this.a, this.b, this.c.h(), this.d, this.e);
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
        bc bcVar = (bc) this.c;
        if (bcVar.g()) {
            return uaVarE.j();
        }
        bc bcVar2 = (bc) this.b;
        bc bcVar3 = (bc) this.d[0];
        int[] iArrA = eg.a();
        int[] iArrA2 = eg.a();
        int[] iArrA3 = eg.a();
        ac.d(bcVar.f, iArrA3);
        int[] iArrA4 = eg.a();
        ac.d(iArrA3, iArrA4);
        boolean zF = bcVar3.f();
        int[] iArr = bcVar3.f;
        if (!zF) {
            ac.d(iArr, iArrA2);
            iArr = iArrA2;
        }
        ac.d(bcVar2.f, iArr, iArrA);
        ac.a(bcVar2.f, iArr, iArrA2);
        ac.b(iArrA2, iArrA, iArrA2);
        ac.a(eg.b(iArrA2, iArrA2, iArrA2), iArrA2);
        ac.b(iArrA3, bcVar2.f, iArrA3);
        ac.a(ng.c(5, iArrA3, 2, 0), iArrA3);
        ac.a(ng.a(5, iArrA4, 3, 0, iArrA), iArrA);
        bc bcVar4 = new bc(iArrA4);
        ac.d(iArrA2, bcVar4.f);
        int[] iArr2 = bcVar4.f;
        ac.d(iArr2, iArrA3, iArr2);
        int[] iArr3 = bcVar4.f;
        ac.d(iArr3, iArrA3, iArr3);
        bc bcVar5 = new bc(iArrA3);
        ac.d(iArrA3, bcVar4.f, bcVar5.f);
        int[] iArr4 = bcVar5.f;
        ac.b(iArr4, iArrA2, iArr4);
        int[] iArr5 = bcVar5.f;
        ac.d(iArr5, iArrA, iArr5);
        bc bcVar6 = new bc(iArrA2);
        ac.e(bcVar.f, bcVar6.f);
        if (!zF) {
            int[] iArr6 = bcVar6.f;
            ac.b(iArr6, bcVar3.f, iArr6);
        }
        return new cc(uaVarE, bcVar4, bcVar5, new va[]{bcVar6}, this.e);
    }

    public cc(ua uaVar, va vaVar, va vaVar2, boolean z) {
        super(uaVar, vaVar, vaVar2);
        if ((vaVar == null) != (vaVar2 == null)) {
            throw new IllegalArgumentException("Exactly one of the field elements is null");
        }
        this.e = z;
    }

    public cc(ua uaVar, va vaVar, va vaVar2, va[] vaVarArr, boolean z) {
        super(uaVar, vaVar, vaVar2, vaVarArr);
        this.e = z;
    }
}
