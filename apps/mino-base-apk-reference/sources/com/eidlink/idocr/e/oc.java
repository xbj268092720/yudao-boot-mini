package com.eidlink.idocr.e;

import com.eidlink.idocr.e.xa;

/* compiled from: SecP192R1Point.java */
/* loaded from: classes.dex */
public class oc extends xa.b {
    public oc(ua uaVar, va vaVar, va vaVar2) {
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
        nc ncVar = (nc) this.b;
        nc ncVar2 = (nc) this.c;
        nc ncVar3 = (nc) xaVar.j();
        nc ncVar4 = (nc) xaVar.k();
        nc ncVar5 = (nc) this.d[0];
        nc ncVar6 = (nc) xaVar.a(0);
        int[] iArrC = fg.c();
        int[] iArrA = fg.a();
        int[] iArrA2 = fg.a();
        int[] iArrA3 = fg.a();
        boolean zF = ncVar5.f();
        if (zF) {
            iArr = ncVar3.f;
            iArr2 = ncVar4.f;
        } else {
            mc.d(ncVar5.f, iArrA2);
            mc.b(iArrA2, ncVar3.f, iArrA);
            mc.b(iArrA2, ncVar5.f, iArrA2);
            mc.b(iArrA2, ncVar4.f, iArrA2);
            iArr = iArrA;
            iArr2 = iArrA2;
        }
        boolean zF2 = ncVar6.f();
        if (zF2) {
            iArr3 = ncVar.f;
            iArr4 = ncVar2.f;
        } else {
            mc.d(ncVar6.f, iArrA3);
            mc.b(iArrA3, ncVar.f, iArrC);
            mc.b(iArrA3, ncVar6.f, iArrA3);
            mc.b(iArrA3, ncVar2.f, iArrA3);
            iArr3 = iArrC;
            iArr4 = iArrA3;
        }
        int[] iArrA4 = fg.a();
        mc.d(iArr3, iArr, iArrA4);
        mc.d(iArr4, iArr2, iArrA);
        if (fg.b(iArrA4)) {
            return fg.b(iArrA) ? t() : uaVarE.j();
        }
        mc.d(iArrA4, iArrA2);
        int[] iArrA5 = fg.a();
        mc.b(iArrA2, iArrA4, iArrA5);
        mc.b(iArrA2, iArr3, iArrA2);
        mc.b(iArrA5, iArrA5);
        fg.c(iArr4, iArrA5, iArrC);
        mc.a(fg.b(iArrA2, iArrA2, iArrA5), iArrA5);
        nc ncVar7 = new nc(iArrA3);
        mc.d(iArrA, ncVar7.f);
        int[] iArr5 = ncVar7.f;
        mc.d(iArr5, iArrA5, iArr5);
        nc ncVar8 = new nc(iArrA5);
        mc.d(iArrA2, ncVar7.f, ncVar8.f);
        mc.c(ncVar8.f, iArrA, iArrC);
        mc.c(iArrC, ncVar8.f);
        nc ncVar9 = new nc(iArrA4);
        if (!zF) {
            int[] iArr6 = ncVar9.f;
            mc.b(iArr6, ncVar5.f, iArr6);
        }
        if (!zF2) {
            int[] iArr7 = ncVar9.f;
            mc.b(iArr7, ncVar6.f, iArr7);
        }
        return new oc(uaVarE, ncVar7, ncVar8, new va[]{ncVar9}, this.e);
    }

    @Override // com.eidlink.idocr.e.xa
    public xa c(xa xaVar) {
        return this == xaVar ? s() : l() ? xaVar : xaVar.l() ? t() : this.c.g() ? xaVar : t().a(xaVar);
    }

    @Override // com.eidlink.idocr.e.xa
    public xa o() {
        return l() ? this : new oc(this.a, this.b, this.c.h(), this.d, this.e);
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
        nc ncVar = (nc) this.c;
        if (ncVar.g()) {
            return uaVarE.j();
        }
        nc ncVar2 = (nc) this.b;
        nc ncVar3 = (nc) this.d[0];
        int[] iArrA = fg.a();
        int[] iArrA2 = fg.a();
        int[] iArrA3 = fg.a();
        mc.d(ncVar.f, iArrA3);
        int[] iArrA4 = fg.a();
        mc.d(iArrA3, iArrA4);
        boolean zF = ncVar3.f();
        int[] iArr = ncVar3.f;
        if (!zF) {
            mc.d(iArr, iArrA2);
            iArr = iArrA2;
        }
        mc.d(ncVar2.f, iArr, iArrA);
        mc.a(ncVar2.f, iArr, iArrA2);
        mc.b(iArrA2, iArrA, iArrA2);
        mc.a(fg.b(iArrA2, iArrA2, iArrA2), iArrA2);
        mc.b(iArrA3, ncVar2.f, iArrA3);
        mc.a(ng.c(6, iArrA3, 2, 0), iArrA3);
        mc.a(ng.a(6, iArrA4, 3, 0, iArrA), iArrA);
        nc ncVar4 = new nc(iArrA4);
        mc.d(iArrA2, ncVar4.f);
        int[] iArr2 = ncVar4.f;
        mc.d(iArr2, iArrA3, iArr2);
        int[] iArr3 = ncVar4.f;
        mc.d(iArr3, iArrA3, iArr3);
        nc ncVar5 = new nc(iArrA3);
        mc.d(iArrA3, ncVar4.f, ncVar5.f);
        int[] iArr4 = ncVar5.f;
        mc.b(iArr4, iArrA2, iArr4);
        int[] iArr5 = ncVar5.f;
        mc.d(iArr5, iArrA, iArr5);
        nc ncVar6 = new nc(iArrA2);
        mc.e(ncVar.f, ncVar6.f);
        if (!zF) {
            int[] iArr6 = ncVar6.f;
            mc.b(iArr6, ncVar3.f, iArr6);
        }
        return new oc(uaVarE, ncVar4, ncVar5, new va[]{ncVar6}, this.e);
    }

    public oc(ua uaVar, va vaVar, va vaVar2, boolean z) {
        super(uaVar, vaVar, vaVar2);
        if ((vaVar == null) != (vaVar2 == null)) {
            throw new IllegalArgumentException("Exactly one of the field elements is null");
        }
        this.e = z;
    }

    public oc(ua uaVar, va vaVar, va vaVar2, va[] vaVarArr, boolean z) {
        super(uaVar, vaVar, vaVar2, vaVarArr);
        this.e = z;
    }
}
