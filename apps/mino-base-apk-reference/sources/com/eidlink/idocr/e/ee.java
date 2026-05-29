package com.eidlink.idocr.e;

import com.eidlink.idocr.e.xa;

/* compiled from: SecT163R1Point.java */
/* loaded from: classes.dex */
public class ee extends xa.a {
    public ee(ua uaVar, va vaVar, va vaVar2) {
        this(uaVar, vaVar, vaVar2, false);
    }

    @Override // com.eidlink.idocr.e.xa
    public xa a(xa xaVar) {
        va vaVarC;
        va vaVarC2;
        va vaVarC3;
        va vaVarA;
        va vaVar;
        va vaVarA2;
        if (l()) {
            return xaVar;
        }
        if (xaVar.l()) {
            return this;
        }
        ua uaVarE = e();
        va vaVarC4 = this.b;
        va vaVarG = xaVar.g();
        if (vaVarC4.g()) {
            return vaVarG.g() ? uaVarE.j() : xaVar.a(this);
        }
        va vaVar2 = this.c;
        va vaVar3 = this.d[0];
        va vaVarH = xaVar.h();
        va vaVarA3 = xaVar.a(0);
        boolean zF = vaVar3.f();
        if (zF) {
            vaVarC = vaVarG;
            vaVarC2 = vaVarH;
        } else {
            vaVarC = vaVarG.c(vaVar3);
            vaVarC2 = vaVarH.c(vaVar3);
        }
        boolean zF2 = vaVarA3.f();
        if (zF2) {
            vaVarC3 = vaVar2;
        } else {
            vaVarC4 = vaVarC4.c(vaVarA3);
            vaVarC3 = vaVar2.c(vaVarA3);
        }
        va vaVarA4 = vaVarC3.a(vaVarC2);
        va vaVarA5 = vaVarC4.a(vaVarC);
        if (vaVarA5.g()) {
            return vaVarA4.g() ? t() : uaVarE.j();
        }
        if (vaVarG.g()) {
            xa xaVarP = p();
            va vaVarJ = xaVarP.j();
            va vaVarK = xaVarP.k();
            va vaVarB = vaVarK.a(vaVarH).b(vaVarJ);
            vaVarA = vaVarB.j().a(vaVarB).a(vaVarJ).a(uaVarE.d());
            if (vaVarA.g()) {
                return new ee(uaVarE, vaVarA, uaVarE.e().i(), this.e);
            }
            va vaVarA6 = vaVarB.c(vaVarJ.a(vaVarA)).a(vaVarA).a(vaVarK).b(vaVarA).a(vaVarA);
            vaVarA2 = uaVarE.a(ta.b);
            vaVar = vaVarA6;
        } else {
            va vaVarJ2 = vaVarA5.j();
            va vaVarC5 = vaVarA4.c(vaVarC4);
            va vaVarC6 = vaVarA4.c(vaVarC);
            va vaVarC7 = vaVarC5.c(vaVarC6);
            if (vaVarC7.g()) {
                return new ee(uaVarE, vaVarC7, uaVarE.e().i(), this.e);
            }
            va vaVarC8 = vaVarA4.c(vaVarJ2);
            va vaVarC9 = !zF2 ? vaVarC8.c(vaVarA3) : vaVarC8;
            va vaVarA7 = vaVarC6.a(vaVarJ2).a(vaVarC9, vaVar2.a(vaVar3));
            if (!zF) {
                vaVarC9 = vaVarC9.c(vaVar3);
            }
            vaVarA = vaVarC7;
            vaVar = vaVarA7;
            vaVarA2 = vaVarC9;
        }
        return new ee(uaVarE, vaVarA, vaVar, new va[]{vaVarA2}, this.e);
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
        va vaVarA2 = uaVarE.d().c(vaVarJ3).a(vaVarJ2).a(vaVar2.c(vaVar3));
        va vaVarA3 = vaVarH.a();
        va vaVarB = uaVarE.d().a(vaVarA3).c(vaVarJ3).a(vaVarJ2).b(vaVarA2, vaVarJ, vaVarJ3);
        va vaVarC = vaVarG.c(vaVarJ3);
        va vaVarJ4 = vaVarC.a(vaVarA2).j();
        if (vaVarJ4.g()) {
            return vaVarB.g() ? xaVar.t() : uaVarE.j();
        }
        if (vaVarB.g()) {
            return new ee(uaVarE, vaVarB, uaVarE.e().i(), this.e);
        }
        va vaVarC2 = vaVarB.j().c(vaVarC);
        va vaVarC3 = vaVarB.c(vaVarJ4).c(vaVarJ3);
        return new ee(uaVarE, vaVarC2, vaVarB.a(vaVarJ4).j().b(vaVarA2, vaVarA3, vaVarC3), new va[]{vaVarC3}, this.e);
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
        return new ee(this.a, vaVar, vaVar2.a(vaVar3), new va[]{vaVar3}, this.e);
    }

    @Override // com.eidlink.idocr.e.xa
    public xa t() {
        if (l()) {
            return this;
        }
        ua uaVarE = e();
        va vaVarC = this.b;
        if (vaVarC.g()) {
            return uaVarE.j();
        }
        va vaVar = this.c;
        va vaVar2 = this.d[0];
        boolean zF = vaVar2.f();
        va vaVarC2 = zF ? vaVar : vaVar.c(vaVar2);
        va vaVarJ = zF ? vaVar2 : vaVar2.j();
        va vaVarD = uaVarE.d();
        if (!zF) {
            vaVarD = vaVarD.c(vaVarJ);
        }
        va vaVarA = vaVar.j().a(vaVarC2).a(vaVarD);
        if (vaVarA.g()) {
            return new ee(uaVarE, vaVarA, uaVarE.e().i(), this.e);
        }
        va vaVarJ2 = vaVarA.j();
        va vaVarC3 = zF ? vaVarA : vaVarA.c(vaVarJ);
        if (!zF) {
            vaVarC = vaVarC.c(vaVar2);
        }
        return new ee(uaVarE, vaVarJ2, vaVarC.a(vaVarA, vaVarC2).a(vaVarJ2).a(vaVarC3), new va[]{vaVarC3}, this.e);
    }

    public ee(ua uaVar, va vaVar, va vaVar2, boolean z) {
        super(uaVar, vaVar, vaVar2);
        if ((vaVar == null) != (vaVar2 == null)) {
            throw new IllegalArgumentException("Exactly one of the field elements is null");
        }
        this.e = z;
    }

    public ee(ua uaVar, va vaVar, va vaVar2, va[] vaVarArr, boolean z) {
        super(uaVar, vaVar, vaVar2, vaVarArr);
        this.e = z;
    }
}
