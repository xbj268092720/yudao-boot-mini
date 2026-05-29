package com.eidlink.idocr.e;

import com.eidlink.idocr.e.xa;

/* compiled from: SecP256R1Point.java */
/* loaded from: classes.dex */
public class ed extends xa.b {
    public ed(ua uaVar, va vaVar, va vaVar2) {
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
        dd ddVar = (dd) this.b;
        dd ddVar2 = (dd) this.c;
        dd ddVar3 = (dd) xaVar.j();
        dd ddVar4 = (dd) xaVar.k();
        dd ddVar5 = (dd) this.d[0];
        dd ddVar6 = (dd) xaVar.a(0);
        int[] iArrC = hg.c();
        int[] iArrA = hg.a();
        int[] iArrA2 = hg.a();
        int[] iArrA3 = hg.a();
        boolean zF = ddVar5.f();
        if (zF) {
            iArr = ddVar3.f;
            iArr2 = ddVar4.f;
        } else {
            cd.d(ddVar5.f, iArrA2);
            cd.b(iArrA2, ddVar3.f, iArrA);
            cd.b(iArrA2, ddVar5.f, iArrA2);
            cd.b(iArrA2, ddVar4.f, iArrA2);
            iArr = iArrA;
            iArr2 = iArrA2;
        }
        boolean zF2 = ddVar6.f();
        if (zF2) {
            iArr3 = ddVar.f;
            iArr4 = ddVar2.f;
        } else {
            cd.d(ddVar6.f, iArrA3);
            cd.b(iArrA3, ddVar.f, iArrC);
            cd.b(iArrA3, ddVar6.f, iArrA3);
            cd.b(iArrA3, ddVar2.f, iArrA3);
            iArr3 = iArrC;
            iArr4 = iArrA3;
        }
        int[] iArrA4 = hg.a();
        cd.d(iArr3, iArr, iArrA4);
        cd.d(iArr4, iArr2, iArrA);
        if (hg.b(iArrA4)) {
            return hg.b(iArrA) ? t() : uaVarE.j();
        }
        cd.d(iArrA4, iArrA2);
        int[] iArrA5 = hg.a();
        cd.b(iArrA2, iArrA4, iArrA5);
        cd.b(iArrA2, iArr3, iArrA2);
        cd.b(iArrA5, iArrA5);
        hg.c(iArr4, iArrA5, iArrC);
        cd.a(hg.b(iArrA2, iArrA2, iArrA5), iArrA5);
        dd ddVar7 = new dd(iArrA3);
        cd.d(iArrA, ddVar7.f);
        int[] iArr5 = ddVar7.f;
        cd.d(iArr5, iArrA5, iArr5);
        dd ddVar8 = new dd(iArrA5);
        cd.d(iArrA2, ddVar7.f, ddVar8.f);
        cd.c(ddVar8.f, iArrA, iArrC);
        cd.c(iArrC, ddVar8.f);
        dd ddVar9 = new dd(iArrA4);
        if (!zF) {
            int[] iArr6 = ddVar9.f;
            cd.b(iArr6, ddVar5.f, iArr6);
        }
        if (!zF2) {
            int[] iArr7 = ddVar9.f;
            cd.b(iArr7, ddVar6.f, iArr7);
        }
        return new ed(uaVarE, ddVar7, ddVar8, new va[]{ddVar9}, this.e);
    }

    @Override // com.eidlink.idocr.e.xa
    public xa c(xa xaVar) {
        return this == xaVar ? s() : l() ? xaVar : xaVar.l() ? t() : this.c.g() ? xaVar : t().a(xaVar);
    }

    @Override // com.eidlink.idocr.e.xa
    public xa o() {
        return l() ? this : new ed(this.a, this.b, this.c.h(), this.d, this.e);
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
        dd ddVar = (dd) this.c;
        if (ddVar.g()) {
            return uaVarE.j();
        }
        dd ddVar2 = (dd) this.b;
        dd ddVar3 = (dd) this.d[0];
        int[] iArrA = hg.a();
        int[] iArrA2 = hg.a();
        int[] iArrA3 = hg.a();
        cd.d(ddVar.f, iArrA3);
        int[] iArrA4 = hg.a();
        cd.d(iArrA3, iArrA4);
        boolean zF = ddVar3.f();
        int[] iArr = ddVar3.f;
        if (!zF) {
            cd.d(iArr, iArrA2);
            iArr = iArrA2;
        }
        cd.d(ddVar2.f, iArr, iArrA);
        cd.a(ddVar2.f, iArr, iArrA2);
        cd.b(iArrA2, iArrA, iArrA2);
        cd.a(hg.b(iArrA2, iArrA2, iArrA2), iArrA2);
        cd.b(iArrA3, ddVar2.f, iArrA3);
        cd.a(ng.c(8, iArrA3, 2, 0), iArrA3);
        cd.a(ng.a(8, iArrA4, 3, 0, iArrA), iArrA);
        dd ddVar4 = new dd(iArrA4);
        cd.d(iArrA2, ddVar4.f);
        int[] iArr2 = ddVar4.f;
        cd.d(iArr2, iArrA3, iArr2);
        int[] iArr3 = ddVar4.f;
        cd.d(iArr3, iArrA3, iArr3);
        dd ddVar5 = new dd(iArrA3);
        cd.d(iArrA3, ddVar4.f, ddVar5.f);
        int[] iArr4 = ddVar5.f;
        cd.b(iArr4, iArrA2, iArr4);
        int[] iArr5 = ddVar5.f;
        cd.d(iArr5, iArrA, iArr5);
        dd ddVar6 = new dd(iArrA2);
        cd.e(ddVar.f, ddVar6.f);
        if (!zF) {
            int[] iArr6 = ddVar6.f;
            cd.b(iArr6, ddVar3.f, iArr6);
        }
        return new ed(uaVarE, ddVar4, ddVar5, new va[]{ddVar6}, this.e);
    }

    public ed(ua uaVar, va vaVar, va vaVar2, boolean z) {
        super(uaVar, vaVar, vaVar2);
        if ((vaVar == null) != (vaVar2 == null)) {
            throw new IllegalArgumentException("Exactly one of the field elements is null");
        }
        this.e = z;
    }

    public ed(ua uaVar, va vaVar, va vaVar2, va[] vaVarArr, boolean z) {
        super(uaVar, vaVar, vaVar2, vaVarArr);
        this.e = z;
    }
}
