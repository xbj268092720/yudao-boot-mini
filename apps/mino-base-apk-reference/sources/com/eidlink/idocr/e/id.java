package com.eidlink.idocr.e;

import com.eidlink.idocr.e.xa;

/* compiled from: SecP384R1Point.java */
/* loaded from: classes.dex */
public class id extends xa.b {
    public id(ua uaVar, va vaVar, va vaVar2) {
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
        hd hdVar = (hd) this.b;
        hd hdVar2 = (hd) this.c;
        hd hdVar3 = (hd) xaVar.j();
        hd hdVar4 = (hd) xaVar.k();
        hd hdVar5 = (hd) this.d[0];
        hd hdVar6 = (hd) xaVar.a(0);
        int[] iArrA = ng.a(24);
        int[] iArrA2 = ng.a(24);
        int[] iArrA3 = ng.a(12);
        int[] iArrA4 = ng.a(12);
        boolean zF = hdVar5.f();
        if (zF) {
            iArr = hdVar3.f;
            iArr2 = hdVar4.f;
        } else {
            gd.d(hdVar5.f, iArrA3);
            gd.c(iArrA3, hdVar3.f, iArrA2);
            gd.c(iArrA3, hdVar5.f, iArrA3);
            gd.c(iArrA3, hdVar4.f, iArrA3);
            iArr = iArrA2;
            iArr2 = iArrA3;
        }
        boolean zF2 = hdVar6.f();
        if (zF2) {
            iArr3 = hdVar.f;
            iArr4 = hdVar2.f;
        } else {
            gd.d(hdVar6.f, iArrA4);
            gd.c(iArrA4, hdVar.f, iArrA);
            gd.c(iArrA4, hdVar6.f, iArrA4);
            gd.c(iArrA4, hdVar2.f, iArrA4);
            iArr3 = iArrA;
            iArr4 = iArrA4;
        }
        int[] iArrA5 = ng.a(12);
        gd.d(iArr3, iArr, iArrA5);
        int[] iArrA6 = ng.a(12);
        gd.d(iArr4, iArr2, iArrA6);
        if (ng.e(12, iArrA5)) {
            return ng.e(12, iArrA6) ? t() : uaVarE.j();
        }
        gd.d(iArrA5, iArrA3);
        int[] iArrA7 = ng.a(12);
        gd.c(iArrA3, iArrA5, iArrA7);
        gd.c(iArrA3, iArr3, iArrA3);
        gd.b(iArrA7, iArrA7);
        jg.a(iArr4, iArrA7, iArrA);
        gd.a(ng.b(12, iArrA3, iArrA3, iArrA7), iArrA7);
        hd hdVar7 = new hd(iArrA4);
        gd.d(iArrA6, hdVar7.f);
        int[] iArr5 = hdVar7.f;
        gd.d(iArr5, iArrA7, iArr5);
        hd hdVar8 = new hd(iArrA7);
        gd.d(iArrA3, hdVar7.f, hdVar8.f);
        jg.a(hdVar8.f, iArrA6, iArrA2);
        gd.b(iArrA, iArrA2, iArrA);
        gd.c(iArrA, hdVar8.f);
        hd hdVar9 = new hd(iArrA5);
        if (!zF) {
            int[] iArr6 = hdVar9.f;
            gd.c(iArr6, hdVar5.f, iArr6);
        }
        if (!zF2) {
            int[] iArr7 = hdVar9.f;
            gd.c(iArr7, hdVar6.f, iArr7);
        }
        return new id(uaVarE, hdVar7, hdVar8, new va[]{hdVar9}, this.e);
    }

    @Override // com.eidlink.idocr.e.xa
    public xa c(xa xaVar) {
        return this == xaVar ? s() : l() ? xaVar : xaVar.l() ? t() : this.c.g() ? xaVar : t().a(xaVar);
    }

    @Override // com.eidlink.idocr.e.xa
    public xa o() {
        return l() ? this : new id(this.a, this.b, this.c.h(), this.d, this.e);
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
        hd hdVar = (hd) this.c;
        if (hdVar.g()) {
            return uaVarE.j();
        }
        hd hdVar2 = (hd) this.b;
        hd hdVar3 = (hd) this.d[0];
        int[] iArrA = ng.a(12);
        int[] iArrA2 = ng.a(12);
        int[] iArrA3 = ng.a(12);
        gd.d(hdVar.f, iArrA3);
        int[] iArrA4 = ng.a(12);
        gd.d(iArrA3, iArrA4);
        boolean zF = hdVar3.f();
        int[] iArr = hdVar3.f;
        if (!zF) {
            gd.d(iArr, iArrA2);
            iArr = iArrA2;
        }
        gd.d(hdVar2.f, iArr, iArrA);
        gd.a(hdVar2.f, iArr, iArrA2);
        gd.c(iArrA2, iArrA, iArrA2);
        gd.a(ng.b(12, iArrA2, iArrA2, iArrA2), iArrA2);
        gd.c(iArrA3, hdVar2.f, iArrA3);
        gd.a(ng.c(12, iArrA3, 2, 0), iArrA3);
        gd.a(ng.a(12, iArrA4, 3, 0, iArrA), iArrA);
        hd hdVar4 = new hd(iArrA4);
        gd.d(iArrA2, hdVar4.f);
        int[] iArr2 = hdVar4.f;
        gd.d(iArr2, iArrA3, iArr2);
        int[] iArr3 = hdVar4.f;
        gd.d(iArr3, iArrA3, iArr3);
        hd hdVar5 = new hd(iArrA3);
        gd.d(iArrA3, hdVar4.f, hdVar5.f);
        int[] iArr4 = hdVar5.f;
        gd.c(iArr4, iArrA2, iArr4);
        int[] iArr5 = hdVar5.f;
        gd.d(iArr5, iArrA, iArr5);
        hd hdVar6 = new hd(iArrA2);
        gd.e(hdVar.f, hdVar6.f);
        if (!zF) {
            int[] iArr6 = hdVar6.f;
            gd.c(iArr6, hdVar3.f, iArr6);
        }
        return new id(uaVarE, hdVar4, hdVar5, new va[]{hdVar6}, this.e);
    }

    public id(ua uaVar, va vaVar, va vaVar2, boolean z) {
        super(uaVar, vaVar, vaVar2);
        if ((vaVar == null) != (vaVar2 == null)) {
            throw new IllegalArgumentException("Exactly one of the field elements is null");
        }
        this.e = z;
    }

    public id(ua uaVar, va vaVar, va vaVar2, va[] vaVarArr, boolean z) {
        super(uaVar, vaVar, vaVar2, vaVarArr);
        this.e = z;
    }
}
