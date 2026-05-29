package com.eidlink.idocr.e;

import com.eidlink.idocr.e.xa;

/* compiled from: SecP192K1Point.java */
/* loaded from: classes.dex */
public class kc extends xa.b {
    public kc(ua uaVar, va vaVar, va vaVar2) {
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
        jc jcVar = (jc) this.b;
        jc jcVar2 = (jc) this.c;
        jc jcVar3 = (jc) xaVar.j();
        jc jcVar4 = (jc) xaVar.k();
        jc jcVar5 = (jc) this.d[0];
        jc jcVar6 = (jc) xaVar.a(0);
        int[] iArrC = fg.c();
        int[] iArrA = fg.a();
        int[] iArrA2 = fg.a();
        int[] iArrA3 = fg.a();
        boolean zF = jcVar5.f();
        if (zF) {
            iArr = jcVar3.f;
            iArr2 = jcVar4.f;
        } else {
            ic.d(jcVar5.f, iArrA2);
            ic.b(iArrA2, jcVar3.f, iArrA);
            ic.b(iArrA2, jcVar5.f, iArrA2);
            ic.b(iArrA2, jcVar4.f, iArrA2);
            iArr = iArrA;
            iArr2 = iArrA2;
        }
        boolean zF2 = jcVar6.f();
        if (zF2) {
            iArr3 = jcVar.f;
            iArr4 = jcVar2.f;
        } else {
            ic.d(jcVar6.f, iArrA3);
            ic.b(iArrA3, jcVar.f, iArrC);
            ic.b(iArrA3, jcVar6.f, iArrA3);
            ic.b(iArrA3, jcVar2.f, iArrA3);
            iArr3 = iArrC;
            iArr4 = iArrA3;
        }
        int[] iArrA4 = fg.a();
        ic.d(iArr3, iArr, iArrA4);
        ic.d(iArr4, iArr2, iArrA);
        if (fg.b(iArrA4)) {
            return fg.b(iArrA) ? t() : uaVarE.j();
        }
        ic.d(iArrA4, iArrA2);
        int[] iArrA5 = fg.a();
        ic.b(iArrA2, iArrA4, iArrA5);
        ic.b(iArrA2, iArr3, iArrA2);
        ic.b(iArrA5, iArrA5);
        fg.c(iArr4, iArrA5, iArrC);
        ic.a(fg.b(iArrA2, iArrA2, iArrA5), iArrA5);
        jc jcVar7 = new jc(iArrA3);
        ic.d(iArrA, jcVar7.f);
        int[] iArr5 = jcVar7.f;
        ic.d(iArr5, iArrA5, iArr5);
        jc jcVar8 = new jc(iArrA5);
        ic.d(iArrA2, jcVar7.f, jcVar8.f);
        ic.c(jcVar8.f, iArrA, iArrC);
        ic.c(iArrC, jcVar8.f);
        jc jcVar9 = new jc(iArrA4);
        if (!zF) {
            int[] iArr6 = jcVar9.f;
            ic.b(iArr6, jcVar5.f, iArr6);
        }
        if (!zF2) {
            int[] iArr7 = jcVar9.f;
            ic.b(iArr7, jcVar6.f, iArr7);
        }
        return new kc(uaVarE, jcVar7, jcVar8, new va[]{jcVar9}, this.e);
    }

    @Override // com.eidlink.idocr.e.xa
    public xa c(xa xaVar) {
        return this == xaVar ? s() : l() ? xaVar : xaVar.l() ? t() : this.c.g() ? xaVar : t().a(xaVar);
    }

    @Override // com.eidlink.idocr.e.xa
    public xa o() {
        return l() ? this : new kc(this.a, this.b, this.c.h(), this.d, this.e);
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
        jc jcVar = (jc) this.c;
        if (jcVar.g()) {
            return uaVarE.j();
        }
        jc jcVar2 = (jc) this.b;
        jc jcVar3 = (jc) this.d[0];
        int[] iArrA = fg.a();
        ic.d(jcVar.f, iArrA);
        int[] iArrA2 = fg.a();
        ic.d(iArrA, iArrA2);
        int[] iArrA3 = fg.a();
        ic.d(jcVar2.f, iArrA3);
        ic.a(fg.b(iArrA3, iArrA3, iArrA3), iArrA3);
        ic.b(iArrA, jcVar2.f, iArrA);
        ic.a(ng.c(6, iArrA, 2, 0), iArrA);
        int[] iArrA4 = fg.a();
        ic.a(ng.a(6, iArrA2, 3, 0, iArrA4), iArrA4);
        jc jcVar4 = new jc(iArrA2);
        ic.d(iArrA3, jcVar4.f);
        int[] iArr = jcVar4.f;
        ic.d(iArr, iArrA, iArr);
        int[] iArr2 = jcVar4.f;
        ic.d(iArr2, iArrA, iArr2);
        jc jcVar5 = new jc(iArrA);
        ic.d(iArrA, jcVar4.f, jcVar5.f);
        int[] iArr3 = jcVar5.f;
        ic.b(iArr3, iArrA3, iArr3);
        int[] iArr4 = jcVar5.f;
        ic.d(iArr4, iArrA4, iArr4);
        jc jcVar6 = new jc(iArrA3);
        ic.e(jcVar.f, jcVar6.f);
        if (!jcVar3.f()) {
            int[] iArr5 = jcVar6.f;
            ic.b(iArr5, jcVar3.f, iArr5);
        }
        return new kc(uaVarE, jcVar4, jcVar5, new va[]{jcVar6}, this.e);
    }

    public kc(ua uaVar, va vaVar, va vaVar2, boolean z) {
        super(uaVar, vaVar, vaVar2);
        if ((vaVar == null) != (vaVar2 == null)) {
            throw new IllegalArgumentException("Exactly one of the field elements is null");
        }
        this.e = z;
    }

    public kc(ua uaVar, va vaVar, va vaVar2, va[] vaVarArr, boolean z) {
        super(uaVar, vaVar, vaVar2, vaVarArr);
        this.e = z;
    }
}
