package com.eidlink.idocr.e;

import com.eidlink.idocr.e.xa;

/* compiled from: SecT571R1Point.java */
/* loaded from: classes.dex */
public class of extends xa.a {
    public of(ua uaVar, va vaVar, va vaVar2) {
        this(uaVar, vaVar, vaVar2, false);
    }

    @Override // com.eidlink.idocr.e.xa
    public xa a(xa xaVar) {
        long[] jArr;
        long[] jArr2;
        long[] jArr3;
        long[] jArr4;
        kf kfVar;
        kf kfVar2;
        kf kfVar3;
        if (l()) {
            return xaVar;
        }
        if (xaVar.l()) {
            return this;
        }
        ua uaVarE = e();
        kf kfVar4 = (kf) this.b;
        kf kfVar5 = (kf) xaVar.g();
        if (kfVar4.g()) {
            return kfVar5.g() ? uaVarE.j() : xaVar.a(this);
        }
        kf kfVar6 = (kf) this.c;
        kf kfVar7 = (kf) this.d[0];
        kf kfVar8 = (kf) xaVar.h();
        kf kfVar9 = (kf) xaVar.a(0);
        long[] jArrA = mg.a();
        long[] jArrA2 = mg.a();
        long[] jArrA3 = mg.a();
        long[] jArrA4 = mg.a();
        long[] jArrA5 = kfVar7.f() ? null : jf.a(kfVar7.f);
        if (jArrA5 == null) {
            jArr = kfVar5.f;
            jArr2 = kfVar8.f;
        } else {
            jf.h(kfVar5.f, jArrA5, jArrA2);
            jf.h(kfVar8.f, jArrA5, jArrA4);
            jArr = jArrA2;
            jArr2 = jArrA4;
        }
        long[] jArrA6 = kfVar9.f() ? null : jf.a(kfVar9.f);
        if (jArrA6 == null) {
            jArr3 = kfVar4.f;
            jArr4 = kfVar6.f;
        } else {
            jf.h(kfVar4.f, jArrA6, jArrA);
            jf.h(kfVar6.f, jArrA6, jArrA3);
            jArr3 = jArrA;
            jArr4 = jArrA3;
        }
        jf.a(jArr4, jArr2, jArrA3);
        jf.a(jArr3, jArr, jArrA4);
        if (mg.b(jArrA4)) {
            return mg.b(jArrA3) ? t() : uaVarE.j();
        }
        if (kfVar5.g()) {
            xa xaVarP = p();
            kf kfVar10 = (kf) xaVarP.j();
            va vaVarK = xaVarP.k();
            va vaVarB = vaVarK.a(kfVar8).b(kfVar10);
            kfVar = (kf) vaVarB.j().a(vaVarB).a(kfVar10).a();
            if (kfVar.g()) {
                return new of(uaVarE, kfVar, nf.l, this.e);
            }
            kf kfVar11 = (kf) vaVarB.c(kfVar10.a(kfVar)).a(kfVar).a(vaVarK).b(kfVar).a(kfVar);
            kfVar3 = (kf) uaVarE.a(ta.b);
            kfVar2 = kfVar11;
        } else {
            jf.f(jArrA4, jArrA4);
            long[] jArrA7 = jf.a(jArrA3);
            jf.h(jArr3, jArrA7, jArrA);
            jf.h(jArr, jArrA7, jArrA2);
            kf kfVar12 = new kf(jArrA);
            jf.f(jArrA, jArrA2, kfVar12.f);
            if (kfVar12.g()) {
                return new of(uaVarE, kfVar12, nf.l, this.e);
            }
            kf kfVar13 = new kf(jArrA3);
            jf.h(jArrA4, jArrA7, kfVar13.f);
            if (jArrA6 != null) {
                long[] jArr5 = kfVar13.f;
                jf.h(jArr5, jArrA6, jArr5);
            }
            long[] jArrB = mg.b();
            jf.a(jArrA2, jArrA4, jArrA4);
            jf.g(jArrA4, jArrB);
            jf.a(kfVar6.f, kfVar7.f, jArrA4);
            jf.g(jArrA4, kfVar13.f, jArrB);
            kf kfVar14 = new kf(jArrA4);
            jf.d(jArrB, kfVar14.f);
            if (jArrA5 != null) {
                long[] jArr6 = kfVar13.f;
                jf.h(jArr6, jArrA5, jArr6);
            }
            kfVar = kfVar12;
            kfVar2 = kfVar14;
            kfVar3 = kfVar13;
        }
        return new of(uaVarE, kfVar, kfVar2, new va[]{kfVar3}, this.e);
    }

    @Override // com.eidlink.idocr.e.xa
    public xa c(xa xaVar) {
        if (l()) {
            return xaVar;
        }
        if (xaVar.l()) {
            return t();
        }
        ua uaVarE = e();
        kf kfVar = (kf) this.b;
        if (kfVar.g()) {
            return xaVar;
        }
        kf kfVar2 = (kf) xaVar.g();
        kf kfVar3 = (kf) xaVar.a(0);
        if (kfVar2.g() || !kfVar3.f()) {
            return t().a(xaVar);
        }
        kf kfVar4 = (kf) this.c;
        kf kfVar5 = (kf) this.d[0];
        kf kfVar6 = (kf) xaVar.h();
        long[] jArrA = mg.a();
        long[] jArrA2 = mg.a();
        long[] jArrA3 = mg.a();
        long[] jArrA4 = mg.a();
        jf.f(kfVar.f, jArrA);
        jf.f(kfVar4.f, jArrA2);
        jf.f(kfVar5.f, jArrA3);
        jf.f(kfVar4.f, kfVar5.f, jArrA4);
        jf.b(jArrA3, jArrA2, jArrA4);
        long[] jArrA5 = jf.a(jArrA3);
        jf.h(kfVar6.f, jArrA5, jArrA3);
        jf.a(jArrA3, jArrA2, jArrA3);
        long[] jArrB = mg.b();
        jf.g(jArrA3, jArrA4, jArrB);
        jf.i(jArrA, jArrA5, jArrB);
        jf.d(jArrB, jArrA3);
        jf.h(kfVar2.f, jArrA5, jArrA);
        jf.a(jArrA, jArrA4, jArrA2);
        jf.f(jArrA2, jArrA2);
        if (mg.b(jArrA2)) {
            return mg.b(jArrA3) ? xaVar.t() : uaVarE.j();
        }
        if (mg.b(jArrA3)) {
            return new of(uaVarE, new kf(jArrA3), nf.l, this.e);
        }
        kf kfVar7 = new kf();
        jf.f(jArrA3, kfVar7.f);
        long[] jArr = kfVar7.f;
        jf.f(jArr, jArrA, jArr);
        kf kfVar8 = new kf(jArrA);
        jf.f(jArrA3, jArrA2, kfVar8.f);
        long[] jArr2 = kfVar8.f;
        jf.h(jArr2, jArrA5, jArr2);
        kf kfVar9 = new kf(jArrA2);
        jf.a(jArrA3, jArrA2, kfVar9.f);
        long[] jArr3 = kfVar9.f;
        jf.f(jArr3, jArr3);
        ng.a(18, jArrB);
        jf.g(kfVar9.f, jArrA4, jArrB);
        jf.a(kfVar6.f, jArrA4);
        jf.g(jArrA4, kfVar8.f, jArrB);
        jf.d(jArrB, kfVar9.f);
        return new of(uaVarE, kfVar7, kfVar9, new va[]{kfVar8}, this.e);
    }

    @Override // com.eidlink.idocr.e.xa
    public boolean d() {
        va vaVarG = g();
        return (vaVarG.g() || h().k() == vaVarG.k()) ? false : true;
    }

    @Override // com.eidlink.idocr.e.xa
    public va k() {
        va vaVar = this.b;
        va vaVar2 = this.c;
        if (l() || vaVar.g()) {
            return vaVar2;
        }
        va vaVarC = vaVar2.a(vaVar).c(vaVar);
        va vaVar3 = this.d[0];
        return !vaVar3.f() ? vaVarC.b(vaVar3) : vaVarC;
    }

    @Override // com.eidlink.idocr.e.xa
    public xa o() {
        if (l()) {
            return this;
        }
        va vaVar = this.b;
        if (vaVar.g()) {
            return this;
        }
        va vaVar2 = this.c;
        va vaVar3 = this.d[0];
        return new of(this.a, vaVar, vaVar2.a(vaVar3), new va[]{vaVar3}, this.e);
    }

    @Override // com.eidlink.idocr.e.xa
    public xa t() {
        long[] jArr;
        long[] jArr2;
        long[] jArr3;
        if (l()) {
            return this;
        }
        ua uaVarE = e();
        kf kfVar = (kf) this.b;
        if (kfVar.g()) {
            return uaVarE.j();
        }
        kf kfVar2 = (kf) this.c;
        kf kfVar3 = (kf) this.d[0];
        long[] jArrA = mg.a();
        long[] jArrA2 = mg.a();
        long[] jArrA3 = kfVar3.f() ? null : jf.a(kfVar3.f);
        if (jArrA3 == null) {
            jArr = kfVar2.f;
            jArr2 = kfVar3.f;
        } else {
            jf.h(kfVar2.f, jArrA3, jArrA);
            jf.f(kfVar3.f, jArrA2);
            jArr = jArrA;
            jArr2 = jArrA2;
        }
        long[] jArrA4 = mg.a();
        jf.f(kfVar2.f, jArrA4);
        jf.b(jArr, jArr2, jArrA4);
        if (mg.b(jArrA4)) {
            return new of(uaVarE, new kf(jArrA4), nf.l, this.e);
        }
        long[] jArrB = mg.b();
        jf.g(jArrA4, jArr, jArrB);
        kf kfVar4 = new kf(jArrA);
        jf.f(jArrA4, kfVar4.f);
        kf kfVar5 = new kf(jArrA4);
        if (jArrA3 != null) {
            long[] jArr4 = kfVar5.f;
            jf.f(jArr4, jArr2, jArr4);
        }
        if (jArrA3 == null) {
            jArr3 = kfVar.f;
        } else {
            jf.h(kfVar.f, jArrA3, jArrA2);
            jArr3 = jArrA2;
        }
        jf.g(jArr3, jArrB);
        jf.d(jArrB, jArrA2);
        jf.b(kfVar4.f, kfVar5.f, jArrA2);
        return new of(uaVarE, kfVar4, new kf(jArrA2), new va[]{kfVar5}, this.e);
    }

    public of(ua uaVar, va vaVar, va vaVar2, boolean z) {
        super(uaVar, vaVar, vaVar2);
        if ((vaVar == null) != (vaVar2 == null)) {
            throw new IllegalArgumentException("Exactly one of the field elements is null");
        }
        this.e = z;
    }

    public of(ua uaVar, va vaVar, va vaVar2, va[] vaVarArr, boolean z) {
        super(uaVar, vaVar, vaVar2, vaVarArr);
        this.e = z;
    }
}
