package com.eidlink.idocr.e;

import com.eidlink.idocr.e.xa;

/* compiled from: SecP256K1Point.java */
/* loaded from: classes.dex */
public class ad extends xa.b {
    public ad(ua uaVar, va vaVar, va vaVar2) {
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
        zc zcVar = (zc) this.b;
        zc zcVar2 = (zc) this.c;
        zc zcVar3 = (zc) xaVar.j();
        zc zcVar4 = (zc) xaVar.k();
        zc zcVar5 = (zc) this.d[0];
        zc zcVar6 = (zc) xaVar.a(0);
        int[] iArrC = hg.c();
        int[] iArrA = hg.a();
        int[] iArrA2 = hg.a();
        int[] iArrA3 = hg.a();
        boolean zF = zcVar5.f();
        if (zF) {
            iArr = zcVar3.f;
            iArr2 = zcVar4.f;
        } else {
            yc.d(zcVar5.f, iArrA2);
            yc.b(iArrA2, zcVar3.f, iArrA);
            yc.b(iArrA2, zcVar5.f, iArrA2);
            yc.b(iArrA2, zcVar4.f, iArrA2);
            iArr = iArrA;
            iArr2 = iArrA2;
        }
        boolean zF2 = zcVar6.f();
        if (zF2) {
            iArr3 = zcVar.f;
            iArr4 = zcVar2.f;
        } else {
            yc.d(zcVar6.f, iArrA3);
            yc.b(iArrA3, zcVar.f, iArrC);
            yc.b(iArrA3, zcVar6.f, iArrA3);
            yc.b(iArrA3, zcVar2.f, iArrA3);
            iArr3 = iArrC;
            iArr4 = iArrA3;
        }
        int[] iArrA4 = hg.a();
        yc.d(iArr3, iArr, iArrA4);
        yc.d(iArr4, iArr2, iArrA);
        if (hg.b(iArrA4)) {
            return hg.b(iArrA) ? t() : uaVarE.j();
        }
        yc.d(iArrA4, iArrA2);
        int[] iArrA5 = hg.a();
        yc.b(iArrA2, iArrA4, iArrA5);
        yc.b(iArrA2, iArr3, iArrA2);
        yc.b(iArrA5, iArrA5);
        hg.c(iArr4, iArrA5, iArrC);
        yc.a(hg.b(iArrA2, iArrA2, iArrA5), iArrA5);
        zc zcVar7 = new zc(iArrA3);
        yc.d(iArrA, zcVar7.f);
        int[] iArr5 = zcVar7.f;
        yc.d(iArr5, iArrA5, iArr5);
        zc zcVar8 = new zc(iArrA5);
        yc.d(iArrA2, zcVar7.f, zcVar8.f);
        yc.c(zcVar8.f, iArrA, iArrC);
        yc.c(iArrC, zcVar8.f);
        zc zcVar9 = new zc(iArrA4);
        if (!zF) {
            int[] iArr6 = zcVar9.f;
            yc.b(iArr6, zcVar5.f, iArr6);
        }
        if (!zF2) {
            int[] iArr7 = zcVar9.f;
            yc.b(iArr7, zcVar6.f, iArr7);
        }
        return new ad(uaVarE, zcVar7, zcVar8, new va[]{zcVar9}, this.e);
    }

    @Override // com.eidlink.idocr.e.xa
    public xa c(xa xaVar) {
        return this == xaVar ? s() : l() ? xaVar : xaVar.l() ? t() : this.c.g() ? xaVar : t().a(xaVar);
    }

    @Override // com.eidlink.idocr.e.xa
    public xa o() {
        return l() ? this : new ad(this.a, this.b, this.c.h(), this.d, this.e);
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
        zc zcVar = (zc) this.c;
        if (zcVar.g()) {
            return uaVarE.j();
        }
        zc zcVar2 = (zc) this.b;
        zc zcVar3 = (zc) this.d[0];
        int[] iArrA = hg.a();
        yc.d(zcVar.f, iArrA);
        int[] iArrA2 = hg.a();
        yc.d(iArrA, iArrA2);
        int[] iArrA3 = hg.a();
        yc.d(zcVar2.f, iArrA3);
        yc.a(hg.b(iArrA3, iArrA3, iArrA3), iArrA3);
        yc.b(iArrA, zcVar2.f, iArrA);
        yc.a(ng.c(8, iArrA, 2, 0), iArrA);
        int[] iArrA4 = hg.a();
        yc.a(ng.a(8, iArrA2, 3, 0, iArrA4), iArrA4);
        zc zcVar4 = new zc(iArrA2);
        yc.d(iArrA3, zcVar4.f);
        int[] iArr = zcVar4.f;
        yc.d(iArr, iArrA, iArr);
        int[] iArr2 = zcVar4.f;
        yc.d(iArr2, iArrA, iArr2);
        zc zcVar5 = new zc(iArrA);
        yc.d(iArrA, zcVar4.f, zcVar5.f);
        int[] iArr3 = zcVar5.f;
        yc.b(iArr3, iArrA3, iArr3);
        int[] iArr4 = zcVar5.f;
        yc.d(iArr4, iArrA4, iArr4);
        zc zcVar6 = new zc(iArrA3);
        yc.e(zcVar.f, zcVar6.f);
        if (!zcVar3.f()) {
            int[] iArr5 = zcVar6.f;
            yc.b(iArr5, zcVar3.f, iArr5);
        }
        return new ad(uaVarE, zcVar4, zcVar5, new va[]{zcVar6}, this.e);
    }

    public ad(ua uaVar, va vaVar, va vaVar2, boolean z) {
        super(uaVar, vaVar, vaVar2);
        if ((vaVar == null) != (vaVar2 == null)) {
            throw new IllegalArgumentException("Exactly one of the field elements is null");
        }
        this.e = z;
    }

    public ad(ua uaVar, va vaVar, va vaVar2, va[] vaVarArr, boolean z) {
        super(uaVar, vaVar, vaVar2, vaVarArr);
        this.e = z;
    }
}
