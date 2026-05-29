package com.eidlink.idocr.e;

import com.eidlink.idocr.e.xa;

/* compiled from: SecP224R1Point.java */
/* loaded from: classes.dex */
public class wc extends xa.b {
    public wc(ua uaVar, va vaVar, va vaVar2) {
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
        vc vcVar = (vc) this.b;
        vc vcVar2 = (vc) this.c;
        vc vcVar3 = (vc) xaVar.j();
        vc vcVar4 = (vc) xaVar.k();
        vc vcVar5 = (vc) this.d[0];
        vc vcVar6 = (vc) xaVar.a(0);
        int[] iArrB = gg.b();
        int[] iArrA = gg.a();
        int[] iArrA2 = gg.a();
        int[] iArrA3 = gg.a();
        boolean zF = vcVar5.f();
        if (zF) {
            iArr = vcVar3.f;
            iArr2 = vcVar4.f;
        } else {
            uc.d(vcVar5.f, iArrA2);
            uc.b(iArrA2, vcVar3.f, iArrA);
            uc.b(iArrA2, vcVar5.f, iArrA2);
            uc.b(iArrA2, vcVar4.f, iArrA2);
            iArr = iArrA;
            iArr2 = iArrA2;
        }
        boolean zF2 = vcVar6.f();
        if (zF2) {
            iArr3 = vcVar.f;
            iArr4 = vcVar2.f;
        } else {
            uc.d(vcVar6.f, iArrA3);
            uc.b(iArrA3, vcVar.f, iArrB);
            uc.b(iArrA3, vcVar6.f, iArrA3);
            uc.b(iArrA3, vcVar2.f, iArrA3);
            iArr3 = iArrB;
            iArr4 = iArrA3;
        }
        int[] iArrA4 = gg.a();
        uc.d(iArr3, iArr, iArrA4);
        uc.d(iArr4, iArr2, iArrA);
        if (gg.b(iArrA4)) {
            return gg.b(iArrA) ? t() : uaVarE.j();
        }
        uc.d(iArrA4, iArrA2);
        int[] iArrA5 = gg.a();
        uc.b(iArrA2, iArrA4, iArrA5);
        uc.b(iArrA2, iArr3, iArrA2);
        uc.b(iArrA5, iArrA5);
        gg.c(iArr4, iArrA5, iArrB);
        uc.a(gg.b(iArrA2, iArrA2, iArrA5), iArrA5);
        vc vcVar7 = new vc(iArrA3);
        uc.d(iArrA, vcVar7.f);
        int[] iArr5 = vcVar7.f;
        uc.d(iArr5, iArrA5, iArr5);
        vc vcVar8 = new vc(iArrA5);
        uc.d(iArrA2, vcVar7.f, vcVar8.f);
        uc.c(vcVar8.f, iArrA, iArrB);
        uc.c(iArrB, vcVar8.f);
        vc vcVar9 = new vc(iArrA4);
        if (!zF) {
            int[] iArr6 = vcVar9.f;
            uc.b(iArr6, vcVar5.f, iArr6);
        }
        if (!zF2) {
            int[] iArr7 = vcVar9.f;
            uc.b(iArr7, vcVar6.f, iArr7);
        }
        return new wc(uaVarE, vcVar7, vcVar8, new va[]{vcVar9}, this.e);
    }

    @Override // com.eidlink.idocr.e.xa
    public xa c(xa xaVar) {
        return this == xaVar ? s() : l() ? xaVar : xaVar.l() ? t() : this.c.g() ? xaVar : t().a(xaVar);
    }

    @Override // com.eidlink.idocr.e.xa
    public xa o() {
        return l() ? this : new wc(this.a, this.b, this.c.h(), this.d, this.e);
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
        vc vcVar = (vc) this.c;
        if (vcVar.g()) {
            return uaVarE.j();
        }
        vc vcVar2 = (vc) this.b;
        vc vcVar3 = (vc) this.d[0];
        int[] iArrA = gg.a();
        int[] iArrA2 = gg.a();
        int[] iArrA3 = gg.a();
        uc.d(vcVar.f, iArrA3);
        int[] iArrA4 = gg.a();
        uc.d(iArrA3, iArrA4);
        boolean zF = vcVar3.f();
        int[] iArr = vcVar3.f;
        if (!zF) {
            uc.d(iArr, iArrA2);
            iArr = iArrA2;
        }
        uc.d(vcVar2.f, iArr, iArrA);
        uc.a(vcVar2.f, iArr, iArrA2);
        uc.b(iArrA2, iArrA, iArrA2);
        uc.a(gg.b(iArrA2, iArrA2, iArrA2), iArrA2);
        uc.b(iArrA3, vcVar2.f, iArrA3);
        uc.a(ng.c(7, iArrA3, 2, 0), iArrA3);
        uc.a(ng.a(7, iArrA4, 3, 0, iArrA), iArrA);
        vc vcVar4 = new vc(iArrA4);
        uc.d(iArrA2, vcVar4.f);
        int[] iArr2 = vcVar4.f;
        uc.d(iArr2, iArrA3, iArr2);
        int[] iArr3 = vcVar4.f;
        uc.d(iArr3, iArrA3, iArr3);
        vc vcVar5 = new vc(iArrA3);
        uc.d(iArrA3, vcVar4.f, vcVar5.f);
        int[] iArr4 = vcVar5.f;
        uc.b(iArr4, iArrA2, iArr4);
        int[] iArr5 = vcVar5.f;
        uc.d(iArr5, iArrA, iArr5);
        vc vcVar6 = new vc(iArrA2);
        uc.e(vcVar.f, vcVar6.f);
        if (!zF) {
            int[] iArr6 = vcVar6.f;
            uc.b(iArr6, vcVar3.f, iArr6);
        }
        return new wc(uaVarE, vcVar4, vcVar5, new va[]{vcVar6}, this.e);
    }

    public wc(ua uaVar, va vaVar, va vaVar2, boolean z) {
        super(uaVar, vaVar, vaVar2);
        if ((vaVar == null) != (vaVar2 == null)) {
            throw new IllegalArgumentException("Exactly one of the field elements is null");
        }
        this.e = z;
    }

    public wc(ua uaVar, va vaVar, va vaVar2, va[] vaVarArr, boolean z) {
        super(uaVar, vaVar, vaVar2, vaVarArr);
        this.e = z;
    }
}
