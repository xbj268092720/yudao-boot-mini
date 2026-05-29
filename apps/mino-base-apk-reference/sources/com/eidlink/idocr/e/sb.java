package com.eidlink.idocr.e;

import com.eidlink.idocr.e.xa;

/* compiled from: SM2P256V1Point.java */
/* loaded from: classes.dex */
public class sb extends xa.b {
    public sb(ua uaVar, va vaVar, va vaVar2) {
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
        rb rbVar = (rb) this.b;
        rb rbVar2 = (rb) this.c;
        rb rbVar3 = (rb) xaVar.j();
        rb rbVar4 = (rb) xaVar.k();
        rb rbVar5 = (rb) this.d[0];
        rb rbVar6 = (rb) xaVar.a(0);
        int[] iArrC = hg.c();
        int[] iArrA = hg.a();
        int[] iArrA2 = hg.a();
        int[] iArrA3 = hg.a();
        boolean zF = rbVar5.f();
        if (zF) {
            iArr = rbVar3.f;
            iArr2 = rbVar4.f;
        } else {
            qb.d(rbVar5.f, iArrA2);
            qb.b(iArrA2, rbVar3.f, iArrA);
            qb.b(iArrA2, rbVar5.f, iArrA2);
            qb.b(iArrA2, rbVar4.f, iArrA2);
            iArr = iArrA;
            iArr2 = iArrA2;
        }
        boolean zF2 = rbVar6.f();
        if (zF2) {
            iArr3 = rbVar.f;
            iArr4 = rbVar2.f;
        } else {
            qb.d(rbVar6.f, iArrA3);
            qb.b(iArrA3, rbVar.f, iArrC);
            qb.b(iArrA3, rbVar6.f, iArrA3);
            qb.b(iArrA3, rbVar2.f, iArrA3);
            iArr3 = iArrC;
            iArr4 = iArrA3;
        }
        int[] iArrA4 = hg.a();
        qb.d(iArr3, iArr, iArrA4);
        qb.d(iArr4, iArr2, iArrA);
        if (hg.b(iArrA4)) {
            return hg.b(iArrA) ? t() : uaVarE.j();
        }
        qb.d(iArrA4, iArrA2);
        int[] iArrA5 = hg.a();
        qb.b(iArrA2, iArrA4, iArrA5);
        qb.b(iArrA2, iArr3, iArrA2);
        qb.b(iArrA5, iArrA5);
        hg.c(iArr4, iArrA5, iArrC);
        qb.a(hg.b(iArrA2, iArrA2, iArrA5), iArrA5);
        rb rbVar7 = new rb(iArrA3);
        qb.d(iArrA, rbVar7.f);
        int[] iArr5 = rbVar7.f;
        qb.d(iArr5, iArrA5, iArr5);
        rb rbVar8 = new rb(iArrA5);
        qb.d(iArrA2, rbVar7.f, rbVar8.f);
        qb.c(rbVar8.f, iArrA, iArrC);
        qb.c(iArrC, rbVar8.f);
        rb rbVar9 = new rb(iArrA4);
        if (!zF) {
            int[] iArr6 = rbVar9.f;
            qb.b(iArr6, rbVar5.f, iArr6);
        }
        if (!zF2) {
            int[] iArr7 = rbVar9.f;
            qb.b(iArr7, rbVar6.f, iArr7);
        }
        return new sb(uaVarE, rbVar7, rbVar8, new va[]{rbVar9}, this.e);
    }

    @Override // com.eidlink.idocr.e.xa
    public xa c(xa xaVar) {
        return this == xaVar ? s() : l() ? xaVar : xaVar.l() ? t() : this.c.g() ? xaVar : t().a(xaVar);
    }

    @Override // com.eidlink.idocr.e.xa
    public xa o() {
        return l() ? this : new sb(this.a, this.b, this.c.h(), this.d, this.e);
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
        rb rbVar = (rb) this.c;
        if (rbVar.g()) {
            return uaVarE.j();
        }
        rb rbVar2 = (rb) this.b;
        rb rbVar3 = (rb) this.d[0];
        int[] iArrA = hg.a();
        int[] iArrA2 = hg.a();
        int[] iArrA3 = hg.a();
        qb.d(rbVar.f, iArrA3);
        int[] iArrA4 = hg.a();
        qb.d(iArrA3, iArrA4);
        boolean zF = rbVar3.f();
        int[] iArr = rbVar3.f;
        if (!zF) {
            qb.d(iArr, iArrA2);
            iArr = iArrA2;
        }
        qb.d(rbVar2.f, iArr, iArrA);
        qb.a(rbVar2.f, iArr, iArrA2);
        qb.b(iArrA2, iArrA, iArrA2);
        qb.a(hg.b(iArrA2, iArrA2, iArrA2), iArrA2);
        qb.b(iArrA3, rbVar2.f, iArrA3);
        qb.a(ng.c(8, iArrA3, 2, 0), iArrA3);
        qb.a(ng.a(8, iArrA4, 3, 0, iArrA), iArrA);
        rb rbVar4 = new rb(iArrA4);
        qb.d(iArrA2, rbVar4.f);
        int[] iArr2 = rbVar4.f;
        qb.d(iArr2, iArrA3, iArr2);
        int[] iArr3 = rbVar4.f;
        qb.d(iArr3, iArrA3, iArr3);
        rb rbVar5 = new rb(iArrA3);
        qb.d(iArrA3, rbVar4.f, rbVar5.f);
        int[] iArr4 = rbVar5.f;
        qb.b(iArr4, iArrA2, iArr4);
        int[] iArr5 = rbVar5.f;
        qb.d(iArr5, iArrA, iArr5);
        rb rbVar6 = new rb(iArrA2);
        qb.e(rbVar.f, rbVar6.f);
        if (!zF) {
            int[] iArr6 = rbVar6.f;
            qb.b(iArr6, rbVar3.f, iArr6);
        }
        return new sb(uaVarE, rbVar4, rbVar5, new va[]{rbVar6}, this.e);
    }

    public sb(ua uaVar, va vaVar, va vaVar2, boolean z) {
        super(uaVar, vaVar, vaVar2);
        if ((vaVar == null) != (vaVar2 == null)) {
            throw new IllegalArgumentException("Exactly one of the field elements is null");
        }
        this.e = z;
    }

    public sb(ua uaVar, va vaVar, va vaVar2, va[] vaVarArr, boolean z) {
        super(uaVar, vaVar, vaVar2, vaVarArr);
        this.e = z;
    }
}
