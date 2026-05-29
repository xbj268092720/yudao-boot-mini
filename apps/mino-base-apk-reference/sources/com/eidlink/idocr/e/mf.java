package com.eidlink.idocr.e;

import com.eidlink.idocr.e.xa;

/* compiled from: SecT571K1Point.java */
/* loaded from: classes.dex */
public class mf extends xa.a {
    public mf(ua uaVar, va vaVar, va vaVar2) {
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
            kfVar = (kf) vaVarB.j().a(vaVarB).a(kfVar10);
            if (kfVar.g()) {
                return new mf(uaVarE, kfVar, uaVarE.e(), this.e);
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
                return new mf(uaVarE, kfVar12, uaVarE.e(), this.e);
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
        return new mf(uaVarE, kfVar, kfVar2, new va[]{kfVar3}, this.e);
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
        va vaVar = this.b;
        if (vaVar.g()) {
            return xaVar;
        }
        va vaVarG = xaVar.g();
        va vaVarA = xaVar.a(0);
        if (vaVarG.g() || !vaVarA.f()) {
            return t().a(xaVar);
        }
        va vaVar2 = this.c;
        va vaVar3 = this.d[0];
        va vaVarH = xaVar.h();
        va vaVarJ = vaVar.j();
        va vaVarJ2 = vaVar2.j();
        va vaVarJ3 = vaVar3.j();
        va vaVarA2 = vaVarJ2.a(vaVar2.c(vaVar3));
        va vaVarA3 = vaVarH.a();
        va vaVarB = vaVarA3.c(vaVarJ3).a(vaVarJ2).b(vaVarA2, vaVarJ, vaVarJ3);
        va vaVarC = vaVarG.c(vaVarJ3);
        va vaVarJ4 = vaVarC.a(vaVarA2).j();
        if (vaVarJ4.g()) {
            return vaVarB.g() ? xaVar.t() : uaVarE.j();
        }
        if (vaVarB.g()) {
            return new mf(uaVarE, vaVarB, uaVarE.e(), this.e);
        }
        va vaVarC2 = vaVarB.j().c(vaVarC);
        va vaVarC3 = vaVarB.c(vaVarJ4).c(vaVarJ3);
        return new mf(uaVarE, vaVarC2, vaVarB.a(vaVarJ4).j().b(vaVarA2, vaVarA3, vaVarC3), new va[]{vaVarC3}, this.e);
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
        return new mf(this.a, vaVar, vaVar2.a(vaVar3), new va[]{vaVar3}, this.e);
    }

    @Override // com.eidlink.idocr.e.xa
    public xa t() {
        if (l()) {
            return this;
        }
        ua uaVarE = e();
        va vaVar = this.b;
        if (vaVar.g()) {
            return uaVarE.j();
        }
        va vaVar2 = this.c;
        va vaVarJ = this.d[0];
        boolean zF = vaVarJ.f();
        va vaVarJ2 = zF ? vaVarJ : vaVarJ.j();
        va vaVarA = zF ? vaVar2.j().a(vaVar2) : vaVar2.a(vaVarJ).c(vaVar2);
        if (vaVarA.g()) {
            return new mf(uaVarE, vaVarA, uaVarE.e(), this.e);
        }
        va vaVarJ3 = vaVarA.j();
        va vaVarC = zF ? vaVarA : vaVarA.c(vaVarJ2);
        va vaVarJ4 = vaVar2.a(vaVar).j();
        if (!zF) {
            vaVarJ = vaVarJ2.j();
        }
        return new mf(uaVarE, vaVarJ3, vaVarJ4.a(vaVarA).a(vaVarJ2).c(vaVarJ4).a(vaVarJ).a(vaVarJ3).a(vaVarC), new va[]{vaVarC}, this.e);
    }

    public mf(ua uaVar, va vaVar, va vaVar2, boolean z) {
        super(uaVar, vaVar, vaVar2);
        if ((vaVar == null) != (vaVar2 == null)) {
            throw new IllegalArgumentException("Exactly one of the field elements is null");
        }
        this.e = z;
    }

    public mf(ua uaVar, va vaVar, va vaVar2, va[] vaVarArr, boolean z) {
        super(uaVar, vaVar, vaVar2, vaVarArr);
        this.e = z;
    }
}
