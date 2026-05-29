package com.eidlink.idocr.e;

import com.eidlink.idocr.e.va;
import java.math.BigInteger;
import java.util.Hashtable;

/* compiled from: ECPoint.java */
/* loaded from: classes.dex */
public abstract class xa {
    public static va[] g = new va[0];
    public ua a;
    public va b;
    public va c;
    public va[] d;
    public boolean e;
    public Hashtable f;

    /* compiled from: ECPoint.java */
    public static abstract class a extends xa {
        public a(ua uaVar, va vaVar, va vaVar2) {
            super(uaVar, vaVar, vaVar2);
        }

        @Override // com.eidlink.idocr.e.xa
        public xa b(va vaVar) {
            if (l()) {
                return this;
            }
            int iF = f();
            if (iF == 5) {
                va vaVarG = g();
                return e().a(vaVarG, h().a(vaVarG).b(vaVar).a(vaVarG.c(vaVar)), i(), this.e);
            }
            if (iF != 6) {
                return super.b(vaVar);
            }
            va vaVarG2 = g();
            va vaVarH = h();
            va vaVar2 = i()[0];
            va vaVarC = vaVarG2.c(vaVar.j());
            return e().a(vaVarC, vaVarH.a(vaVarG2).a(vaVarC), new va[]{vaVar2.c(vaVar)}, this.e);
        }

        @Override // com.eidlink.idocr.e.xa
        public xa c(va vaVar) {
            if (l()) {
                return this;
            }
            int iF = f();
            if (iF != 5 && iF != 6) {
                return super.c(vaVar);
            }
            va vaVarG = g();
            return e().a(vaVarG, h().a(vaVarG).c(vaVar).a(vaVarG), i(), this.e);
        }

        @Override // com.eidlink.idocr.e.xa
        public boolean r() {
            va vaVarB;
            va vaVarA;
            ua uaVarE = e();
            va vaVar = this.b;
            va vaVarD = uaVarE.d();
            va vaVarE = uaVarE.e();
            int iG = uaVarE.g();
            if (iG != 6) {
                va vaVar2 = this.c;
                va vaVarC = vaVar2.a(vaVar).c(vaVar2);
                if (iG != 0) {
                    if (iG != 1) {
                        throw new IllegalStateException("unsupported coordinate system");
                    }
                    va vaVar3 = this.d[0];
                    if (!vaVar3.f()) {
                        va vaVarC2 = vaVar3.c(vaVar3.j());
                        vaVarC = vaVarC.c(vaVar3);
                        vaVarD = vaVarD.c(vaVar3);
                        vaVarE = vaVarE.c(vaVarC2);
                    }
                }
                return vaVarC.equals(vaVar.a(vaVarD).c(vaVar.j()).a(vaVarE));
            }
            va vaVar4 = this.d[0];
            boolean zF = vaVar4.f();
            if (vaVar.g()) {
                va vaVarJ = this.c.j();
                if (!zF) {
                    vaVarE = vaVarE.c(vaVar4.j());
                }
                return vaVarJ.equals(vaVarE);
            }
            va vaVar5 = this.c;
            va vaVarJ2 = vaVar.j();
            if (zF) {
                vaVarB = vaVar5.j().a(vaVar5).a(vaVarD);
                vaVarA = vaVarJ2.j().a(vaVarE);
            } else {
                va vaVarJ3 = vaVar4.j();
                va vaVarJ4 = vaVarJ3.j();
                vaVarB = vaVar5.a(vaVar4).b(vaVar5, vaVarD, vaVarJ3);
                vaVarA = vaVarJ2.a(vaVarE, vaVarJ4);
            }
            return vaVarB.c(vaVarJ2).equals(vaVarA);
        }

        public a(ua uaVar, va vaVar, va vaVar2, va[] vaVarArr) {
            super(uaVar, vaVar, vaVar2, vaVarArr);
        }

        public a c(int i) {
            if (l()) {
                return this;
            }
            ua uaVarE = e();
            int iG = uaVarE.g();
            va vaVar = this.b;
            if (iG != 0) {
                if (iG != 1) {
                    if (iG != 5) {
                        if (iG != 6) {
                            throw new IllegalStateException("unsupported coordinate system");
                        }
                    }
                }
                return (a) uaVarE.a(vaVar.a(i), this.c.a(i), new va[]{this.d[0].a(i)}, this.e);
            }
            return (a) uaVarE.a(vaVar.a(i), this.c.a(i), this.e);
        }
    }

    /* compiled from: ECPoint.java */
    public static abstract class b extends xa {
        public b(ua uaVar, va vaVar, va vaVar2) {
            super(uaVar, vaVar, vaVar2);
        }

        @Override // com.eidlink.idocr.e.xa
        public boolean d() {
            return c().k();
        }

        @Override // com.eidlink.idocr.e.xa
        public boolean r() {
            va vaVar = this.b;
            va vaVar2 = this.c;
            va vaVarD = this.a.d();
            va vaVarE = this.a.e();
            va vaVarJ = vaVar2.j();
            int iF = f();
            if (iF != 0) {
                if (iF == 1) {
                    va vaVar3 = this.d[0];
                    if (!vaVar3.f()) {
                        va vaVarJ2 = vaVar3.j();
                        va vaVarC = vaVar3.c(vaVarJ2);
                        vaVarJ = vaVarJ.c(vaVar3);
                        vaVarD = vaVarD.c(vaVarJ2);
                        vaVarE = vaVarE.c(vaVarC);
                    }
                } else {
                    if (iF != 2 && iF != 3 && iF != 4) {
                        throw new IllegalStateException("unsupported coordinate system");
                    }
                    va vaVar4 = this.d[0];
                    if (!vaVar4.f()) {
                        va vaVarJ3 = vaVar4.j();
                        va vaVarJ4 = vaVarJ3.j();
                        va vaVarC2 = vaVarJ3.c(vaVarJ4);
                        vaVarD = vaVarD.c(vaVarJ4);
                        vaVarE = vaVarE.c(vaVarC2);
                    }
                }
            }
            return vaVarJ.equals(vaVar.j().a(vaVarD).c(vaVar).a(vaVarE));
        }

        public b(ua uaVar, va vaVar, va vaVar2, va[] vaVarArr) {
            super(uaVar, vaVar, vaVar2, vaVarArr);
        }
    }

    /* compiled from: ECPoint.java */
    public static class c extends a {
        public c(ua uaVar, va vaVar, va vaVar2) {
            this(uaVar, vaVar, vaVar2, false);
        }

        @Override // com.eidlink.idocr.e.xa
        public xa a(xa xaVar) {
            va vaVarC;
            va vaVarC2;
            va vaVarC3;
            va vaVarA;
            va vaVarA2;
            va vaVarA3;
            if (l()) {
                return xaVar;
            }
            if (xaVar.l()) {
                return this;
            }
            ua uaVarE = e();
            int iG = uaVarE.g();
            va vaVarC4 = this.b;
            va vaVar = xaVar.b;
            if (iG == 0) {
                va vaVar2 = this.c;
                va vaVar3 = xaVar.c;
                va vaVarA4 = vaVarC4.a(vaVar);
                va vaVarA5 = vaVar2.a(vaVar3);
                if (vaVarA4.g()) {
                    return vaVarA5.g() ? t() : uaVarE.j();
                }
                va vaVarB = vaVarA5.b(vaVarA4);
                va vaVarA6 = vaVarB.j().a(vaVarB).a(vaVarA4).a(uaVarE.d());
                return new c(uaVarE, vaVarA6, vaVarB.c(vaVarC4.a(vaVarA6)).a(vaVarA6).a(vaVar2), this.e);
            }
            if (iG == 1) {
                va vaVar4 = this.c;
                va vaVarC5 = this.d[0];
                va vaVar5 = xaVar.c;
                va vaVar6 = xaVar.d[0];
                boolean zF = vaVar6.f();
                va vaVarA7 = vaVarC5.c(vaVar5).a(zF ? vaVar4 : vaVar4.c(vaVar6));
                va vaVarA8 = vaVarC5.c(vaVar).a(zF ? vaVarC4 : vaVarC4.c(vaVar6));
                if (vaVarA8.g()) {
                    return vaVarA7.g() ? t() : uaVarE.j();
                }
                va vaVarJ = vaVarA8.j();
                va vaVarC6 = vaVarJ.c(vaVarA8);
                if (!zF) {
                    vaVarC5 = vaVarC5.c(vaVar6);
                }
                va vaVarA9 = vaVarA7.a(vaVarA8);
                va vaVarA10 = vaVarA9.b(vaVarA7, vaVarJ, uaVarE.d()).c(vaVarC5).a(vaVarC6);
                va vaVarC7 = vaVarA8.c(vaVarA10);
                if (!zF) {
                    vaVarJ = vaVarJ.c(vaVar6);
                }
                return new c(uaVarE, vaVarC7, vaVarA7.b(vaVarC4, vaVarA8, vaVar4).b(vaVarJ, vaVarA9, vaVarA10), new va[]{vaVarC6.c(vaVarC5)}, this.e);
            }
            if (iG != 6) {
                throw new IllegalStateException("unsupported coordinate system");
            }
            if (vaVarC4.g()) {
                return vaVar.g() ? uaVarE.j() : xaVar.a(this);
            }
            va vaVar7 = this.c;
            va vaVar8 = this.d[0];
            va vaVar9 = xaVar.c;
            va vaVar10 = xaVar.d[0];
            boolean zF2 = vaVar8.f();
            if (zF2) {
                vaVarC = vaVar;
                vaVarC2 = vaVar9;
            } else {
                vaVarC = vaVar.c(vaVar8);
                vaVarC2 = vaVar9.c(vaVar8);
            }
            boolean zF3 = vaVar10.f();
            if (zF3) {
                vaVarC3 = vaVar7;
            } else {
                vaVarC4 = vaVarC4.c(vaVar10);
                vaVarC3 = vaVar7.c(vaVar10);
            }
            va vaVarA11 = vaVarC3.a(vaVarC2);
            va vaVarA12 = vaVarC4.a(vaVarC);
            if (vaVarA12.g()) {
                return vaVarA11.g() ? t() : uaVarE.j();
            }
            if (vaVar.g()) {
                xa xaVarP = p();
                va vaVarJ2 = xaVarP.j();
                va vaVarK = xaVarP.k();
                va vaVarB2 = vaVarK.a(vaVar9).b(vaVarJ2);
                vaVarA = vaVarB2.j().a(vaVarB2).a(vaVarJ2).a(uaVarE.d());
                if (vaVarA.g()) {
                    return new c(uaVarE, vaVarA, uaVarE.e().i(), this.e);
                }
                vaVarA3 = vaVarB2.c(vaVarJ2.a(vaVarA)).a(vaVarA).a(vaVarK).b(vaVarA).a(vaVarA);
                vaVarA2 = uaVarE.a(ta.b);
            } else {
                va vaVarJ3 = vaVarA12.j();
                va vaVarC8 = vaVarA11.c(vaVarC4);
                va vaVarC9 = vaVarA11.c(vaVarC);
                va vaVarC10 = vaVarC8.c(vaVarC9);
                if (vaVarC10.g()) {
                    return new c(uaVarE, vaVarC10, uaVarE.e().i(), this.e);
                }
                va vaVarC11 = vaVarA11.c(vaVarJ3);
                va vaVarC12 = !zF3 ? vaVarC11.c(vaVar10) : vaVarC11;
                va vaVarA13 = vaVarC9.a(vaVarJ3).a(vaVarC12, vaVar7.a(vaVar8));
                if (!zF2) {
                    vaVarC12 = vaVarC12.c(vaVar8);
                }
                vaVarA = vaVarC10;
                vaVarA2 = vaVarC12;
                vaVarA3 = vaVarA13;
            }
            return new c(uaVarE, vaVarA, vaVarA3, new va[]{vaVarA2}, this.e);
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
            if (uaVarE.g() != 6) {
                return t().a(xaVar);
            }
            va vaVar2 = xaVar.b;
            va vaVar3 = xaVar.d[0];
            if (vaVar2.g() || !vaVar3.f()) {
                return t().a(xaVar);
            }
            va vaVar4 = this.c;
            va vaVar5 = this.d[0];
            va vaVar6 = xaVar.c;
            va vaVarJ = vaVar.j();
            va vaVarJ2 = vaVar4.j();
            va vaVarJ3 = vaVar5.j();
            va vaVarA = uaVarE.d().c(vaVarJ3).a(vaVarJ2).a(vaVar4.c(vaVar5));
            va vaVarA2 = vaVar6.a();
            va vaVarB = uaVarE.d().a(vaVarA2).c(vaVarJ3).a(vaVarJ2).b(vaVarA, vaVarJ, vaVarJ3);
            va vaVarC = vaVar2.c(vaVarJ3);
            va vaVarJ4 = vaVarC.a(vaVarA).j();
            if (vaVarJ4.g()) {
                return vaVarB.g() ? xaVar.t() : uaVarE.j();
            }
            if (vaVarB.g()) {
                return new c(uaVarE, vaVarB, uaVarE.e().i(), this.e);
            }
            va vaVarC2 = vaVarB.j().c(vaVarC);
            va vaVarC3 = vaVarB.c(vaVarJ4).c(vaVarJ3);
            return new c(uaVarE, vaVarC2, vaVarB.a(vaVarJ4).j().b(vaVarA, vaVarA2, vaVarC3), new va[]{vaVarC3}, this.e);
        }

        @Override // com.eidlink.idocr.e.xa
        public boolean d() {
            va vaVarG = g();
            if (vaVarG.g()) {
                return false;
            }
            va vaVarH = h();
            int iF = f();
            return (iF == 5 || iF == 6) ? vaVarH.k() != vaVarG.k() : vaVarH.b(vaVarG).k();
        }

        @Override // com.eidlink.idocr.e.xa
        public va k() {
            int iF = f();
            if (iF != 5 && iF != 6) {
                return this.c;
            }
            va vaVar = this.b;
            va vaVar2 = this.c;
            if (l() || vaVar.g()) {
                return vaVar2;
            }
            va vaVarC = vaVar2.a(vaVar).c(vaVar);
            if (6 != iF) {
                return vaVarC;
            }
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
            int iF = f();
            if (iF == 0) {
                return new c(this.a, vaVar, this.c.a(vaVar), this.e);
            }
            if (iF == 1) {
                return new c(this.a, vaVar, this.c.a(vaVar), new va[]{this.d[0]}, this.e);
            }
            if (iF == 5) {
                return new c(this.a, vaVar, this.c.a(), this.e);
            }
            if (iF != 6) {
                throw new IllegalStateException("unsupported coordinate system");
            }
            va vaVar2 = this.c;
            va vaVar3 = this.d[0];
            return new c(this.a, vaVar, vaVar2.a(vaVar3), new va[]{vaVar3}, this.e);
        }

        @Override // com.eidlink.idocr.e.xa
        public xa t() {
            va vaVarA;
            if (l()) {
                return this;
            }
            ua uaVarE = e();
            va vaVarC = this.b;
            if (vaVarC.g()) {
                return uaVarE.j();
            }
            int iG = uaVarE.g();
            if (iG == 0) {
                va vaVarA2 = this.c.b(vaVarC).a(vaVarC);
                va vaVarA3 = vaVarA2.j().a(vaVarA2).a(uaVarE.d());
                return new c(uaVarE, vaVarA3, vaVarC.a(vaVarA3, vaVarA2.a()), this.e);
            }
            if (iG == 1) {
                va vaVarC2 = this.c;
                va vaVar = this.d[0];
                boolean zF = vaVar.f();
                va vaVarC3 = zF ? vaVarC : vaVarC.c(vaVar);
                if (!zF) {
                    vaVarC2 = vaVarC2.c(vaVar);
                }
                va vaVarJ = vaVarC.j();
                va vaVarA4 = vaVarJ.a(vaVarC2);
                va vaVarJ2 = vaVarC3.j();
                va vaVarA5 = vaVarA4.a(vaVarC3);
                va vaVarB = vaVarA5.b(vaVarA4, vaVarJ2, uaVarE.d());
                return new c(uaVarE, vaVarC3.c(vaVarB), vaVarJ.j().b(vaVarC3, vaVarB, vaVarA5), new va[]{vaVarC3.c(vaVarJ2)}, this.e);
            }
            if (iG != 6) {
                throw new IllegalStateException("unsupported coordinate system");
            }
            va vaVar2 = this.c;
            va vaVar3 = this.d[0];
            boolean zF2 = vaVar3.f();
            va vaVarC4 = zF2 ? vaVar2 : vaVar2.c(vaVar3);
            va vaVarJ3 = zF2 ? vaVar3 : vaVar3.j();
            va vaVarD = uaVarE.d();
            va vaVarC5 = zF2 ? vaVarD : vaVarD.c(vaVarJ3);
            va vaVarA6 = vaVar2.j().a(vaVarC4).a(vaVarC5);
            if (vaVarA6.g()) {
                return new c(uaVarE, vaVarA6, uaVarE.e().i(), this.e);
            }
            va vaVarJ4 = vaVarA6.j();
            va vaVarC6 = zF2 ? vaVarA6 : vaVarA6.c(vaVarJ3);
            va vaVarE = uaVarE.e();
            if (vaVarE.b() < (uaVarE.i() >> 1)) {
                va vaVarJ5 = vaVar2.a(vaVarC).j();
                vaVarA = vaVarJ5.a(vaVarA6).a(vaVarJ3).c(vaVarJ5).a(vaVarE.f() ? vaVarC5.a(vaVarJ3).j() : vaVarC5.a(vaVarE, vaVarJ3.j())).a(vaVarJ4);
                if (vaVarD.g()) {
                    vaVarA = vaVarA.a(vaVarC6);
                } else if (!vaVarD.f()) {
                    vaVarA = vaVarA.a(vaVarD.a().c(vaVarC6));
                }
            } else {
                if (!zF2) {
                    vaVarC = vaVarC.c(vaVar3);
                }
                vaVarA = vaVarC.a(vaVarA6, vaVarC4).a(vaVarJ4).a(vaVarC6);
            }
            return new c(uaVarE, vaVarJ4, vaVarA, new va[]{vaVarC6}, this.e);
        }

        public c(ua uaVar, va vaVar, va vaVar2, boolean z) {
            super(uaVar, vaVar, vaVar2);
            if ((vaVar == null) != (vaVar2 == null)) {
                throw new IllegalArgumentException("Exactly one of the field elements is null");
            }
            if (vaVar != null) {
                va.a.b(this.b, this.c);
                if (uaVar != null) {
                    va.a.b(this.b, this.a.d());
                }
            }
            this.e = z;
        }

        public c(ua uaVar, va vaVar, va vaVar2, va[] vaVarArr, boolean z) {
            super(uaVar, vaVar, vaVar2, vaVarArr);
            this.e = z;
        }
    }

    /* compiled from: ECPoint.java */
    public static class d extends b {
        public d(ua uaVar, va vaVar, va vaVar2) {
            this(uaVar, vaVar, vaVar2, false);
        }

        @Override // com.eidlink.idocr.e.xa
        public va a(int i) {
            return (i == 1 && 4 == f()) ? u() : super.a(i);
        }

        @Override // com.eidlink.idocr.e.xa
        public xa b(int i) {
            if (i < 0) {
                throw new IllegalArgumentException("'e' cannot be negative");
            }
            if (i == 0 || l()) {
                return this;
            }
            if (i == 1) {
                return t();
            }
            ua uaVarE = e();
            va vaVarC = this.c;
            if (vaVarC.g()) {
                return uaVarE.j();
            }
            int iG = uaVarE.g();
            va vaVarD = uaVarE.d();
            va vaVarC2 = this.b;
            va[] vaVarArr = this.d;
            va vaVarA = vaVarArr.length < 1 ? uaVarE.a(ta.b) : vaVarArr[0];
            if (!vaVarA.f() && iG != 0) {
                if (iG == 1) {
                    va vaVarJ = vaVarA.j();
                    vaVarC2 = vaVarC2.c(vaVarA);
                    vaVarC = vaVarC.c(vaVarJ);
                    vaVarD = b(vaVarA, vaVarJ);
                } else if (iG == 2) {
                    vaVarD = b(vaVarA, null);
                } else {
                    if (iG != 4) {
                        throw new IllegalStateException("unsupported coordinate system");
                    }
                    vaVarD = u();
                }
            }
            int i2 = 0;
            va vaVar = vaVarD;
            va vaVarD2 = vaVarC;
            va vaVar2 = vaVarC2;
            va vaVarG = vaVar;
            while (i2 < i) {
                if (vaVarD2.g()) {
                    return uaVarE.j();
                }
                va vaVarF = f(vaVar2.j());
                va vaVarG2 = g(vaVarD2);
                va vaVarC3 = vaVarG2.c(vaVarD2);
                va vaVarG3 = g(vaVar2.c(vaVarC3));
                va vaVarG4 = g(vaVarC3.j());
                if (!vaVarG.g()) {
                    vaVarF = vaVarF.a(vaVarG);
                    vaVarG = g(vaVarG4.c(vaVarG));
                }
                va vaVarD3 = vaVarF.j().d(g(vaVarG3));
                vaVarD2 = vaVarF.c(vaVarG3.d(vaVarD3)).d(vaVarG4);
                vaVarA = vaVarA.f() ? vaVarG2 : vaVarG2.c(vaVarA);
                i2++;
                vaVar2 = vaVarD3;
            }
            if (iG == 0) {
                va vaVarE = vaVarA.e();
                va vaVarJ2 = vaVarE.j();
                return new d(uaVarE, vaVar2.c(vaVarJ2), vaVarD2.c(vaVarJ2.c(vaVarE)), this.e);
            }
            if (iG == 1) {
                return new d(uaVarE, vaVar2.c(vaVarA), vaVarD2, new va[]{vaVarA.c(vaVarA.j())}, this.e);
            }
            if (iG == 2) {
                return new d(uaVarE, vaVar2, vaVarD2, new va[]{vaVarA}, this.e);
            }
            if (iG == 4) {
                return new d(uaVarE, vaVar2, vaVarD2, new va[]{vaVarA, vaVarG}, this.e);
            }
            throw new IllegalStateException("unsupported coordinate system");
        }

        @Override // com.eidlink.idocr.e.xa
        public xa c(xa xaVar) {
            if (this == xaVar) {
                return s();
            }
            if (l()) {
                return xaVar;
            }
            if (xaVar.l()) {
                return t();
            }
            va vaVar = this.c;
            if (vaVar.g()) {
                return xaVar;
            }
            ua uaVarE = e();
            int iG = uaVarE.g();
            if (iG != 0) {
                return iG != 4 ? t().a(xaVar) : b(false).a(xaVar);
            }
            va vaVar2 = this.b;
            va vaVar3 = xaVar.b;
            va vaVar4 = xaVar.c;
            va vaVarD = vaVar3.d(vaVar2);
            va vaVarD2 = vaVar4.d(vaVar);
            if (vaVarD.g()) {
                return vaVarD2.g() ? s() : this;
            }
            va vaVarJ = vaVarD.j();
            va vaVarD3 = vaVarJ.c(g(vaVar2).a(vaVar3)).d(vaVarD2.j());
            if (vaVarD3.g()) {
                return uaVarE.j();
            }
            va vaVarE = vaVarD3.c(vaVarD).e();
            va vaVarC = vaVarD3.c(vaVarE).c(vaVarD2);
            va vaVarD4 = g(vaVar).c(vaVarJ).c(vaVarD).c(vaVarE).d(vaVarC);
            va vaVarA = vaVarD4.d(vaVarC).c(vaVarC.a(vaVarD4)).a(vaVar3);
            return new d(uaVarE, vaVarA, vaVar2.d(vaVarA).c(vaVarD4).d(vaVar), this.e);
        }

        public va d(va vaVar) {
            return e(g(vaVar));
        }

        public va e(va vaVar) {
            return g(g(vaVar));
        }

        public va f(va vaVar) {
            return g(vaVar).a(vaVar);
        }

        public va g(va vaVar) {
            return vaVar.a(vaVar);
        }

        @Override // com.eidlink.idocr.e.xa
        public xa o() {
            if (l()) {
                return this;
            }
            ua uaVarE = e();
            return uaVarE.g() != 0 ? new d(uaVarE, this.b, this.c.h(), this.d, this.e) : new d(uaVarE, this.b, this.c.h(), this.e);
        }

        @Override // com.eidlink.idocr.e.xa
        public xa s() {
            if (l()) {
                return this;
            }
            va vaVar = this.c;
            if (vaVar.g()) {
                return this;
            }
            ua uaVarE = e();
            int iG = uaVarE.g();
            if (iG != 0) {
                return iG != 4 ? t().a(this) : b(false).a(this);
            }
            va vaVar2 = this.b;
            va vaVarG = g(vaVar);
            va vaVarJ = vaVarG.j();
            va vaVarA = f(vaVar2.j()).a(e().d());
            va vaVarD = f(vaVar2).c(vaVarJ).d(vaVarA.j());
            if (vaVarD.g()) {
                return e().j();
            }
            va vaVarE = vaVarD.c(vaVarG).e();
            va vaVarC = vaVarD.c(vaVarE).c(vaVarA);
            va vaVarD2 = vaVarJ.j().c(vaVarE).d(vaVarC);
            va vaVarA2 = vaVarD2.d(vaVarC).c(vaVarC.a(vaVarD2)).a(vaVar2);
            return new d(uaVarE, vaVarA2, vaVar2.d(vaVarA2).c(vaVarD2).d(vaVar), this.e);
        }

        @Override // com.eidlink.idocr.e.xa
        public xa t() {
            va vaVarD;
            va vaVarE;
            if (l()) {
                return this;
            }
            ua uaVarE = e();
            va vaVar = this.c;
            if (vaVar.g()) {
                return uaVarE.j();
            }
            int iG = uaVarE.g();
            va vaVar2 = this.b;
            if (iG == 0) {
                va vaVarB = f(vaVar2.j()).a(e().d()).b(g(vaVar));
                va vaVarD2 = vaVarB.j().d(g(vaVar2));
                return new d(uaVarE, vaVarD2, vaVarB.c(vaVar2.d(vaVarD2)).d(vaVar), this.e);
            }
            if (iG == 1) {
                va vaVar3 = this.d[0];
                boolean zF = vaVar3.f();
                va vaVarD3 = uaVarE.d();
                if (!vaVarD3.g() && !zF) {
                    vaVarD3 = vaVarD3.c(vaVar3.j());
                }
                va vaVarA = vaVarD3.a(f(vaVar2.j()));
                va vaVarC = zF ? vaVar : vaVar.c(vaVar3);
                va vaVarJ = zF ? vaVar.j() : vaVarC.c(vaVar);
                va vaVarE2 = e(vaVar2.c(vaVarJ));
                va vaVarD4 = vaVarA.j().d(g(vaVarE2));
                va vaVarG = g(vaVarC);
                va vaVarC2 = vaVarD4.c(vaVarG);
                va vaVarG2 = g(vaVarJ);
                return new d(uaVarE, vaVarC2, vaVarE2.d(vaVarD4).c(vaVarA).d(g(vaVarG2.j())), new va[]{g(zF ? g(vaVarG2) : vaVarG.j()).c(vaVarC)}, this.e);
            }
            if (iG != 2) {
                if (iG == 4) {
                    return b(true);
                }
                throw new IllegalStateException("unsupported coordinate system");
            }
            va vaVar4 = this.d[0];
            boolean zF2 = vaVar4.f();
            va vaVarJ2 = vaVar.j();
            va vaVarJ3 = vaVarJ2.j();
            va vaVarD5 = uaVarE.d();
            va vaVarH = vaVarD5.h();
            if (vaVarH.l().equals(BigInteger.valueOf(3L))) {
                va vaVarJ4 = zF2 ? vaVar4 : vaVar4.j();
                vaVarD = f(vaVar2.a(vaVarJ4).c(vaVar2.d(vaVarJ4)));
                vaVarE = e(vaVarJ2.c(vaVar2));
            } else {
                va vaVarF = f(vaVar2.j());
                if (zF2) {
                    vaVarD = vaVarF.a(vaVarD5);
                } else if (vaVarD5.g()) {
                    vaVarD = vaVarF;
                } else {
                    va vaVarJ5 = vaVar4.j().j();
                    vaVarD = vaVarH.b() < vaVarD5.b() ? vaVarF.d(vaVarJ5.c(vaVarH)) : vaVarF.a(vaVarJ5.c(vaVarD5));
                }
                vaVarE = e(vaVar2.c(vaVarJ2));
            }
            va vaVarD6 = vaVarD.j().d(g(vaVarE));
            va vaVarD7 = vaVarE.d(vaVarD6).c(vaVarD).d(d(vaVarJ3));
            va vaVarG3 = g(vaVar);
            if (!zF2) {
                vaVarG3 = vaVarG3.c(vaVar4);
            }
            return new d(uaVarE, vaVarD6, vaVarD7, new va[]{vaVarG3}, this.e);
        }

        public va u() {
            va[] vaVarArr = this.d;
            va vaVar = vaVarArr[1];
            if (vaVar != null) {
                return vaVar;
            }
            va vaVarB = b(vaVarArr[0], null);
            vaVarArr[1] = vaVarB;
            return vaVarB;
        }

        public d(ua uaVar, va vaVar, va vaVar2, boolean z) {
            super(uaVar, vaVar, vaVar2);
            if ((vaVar == null) != (vaVar2 == null)) {
                throw new IllegalArgumentException("Exactly one of the field elements is null");
            }
            this.e = z;
        }

        /* JADX WARN: Removed duplicated region for block: B:60:0x0128  */
        /* JADX WARN: Removed duplicated region for block: B:61:0x0136  */
        @Override // com.eidlink.idocr.e.xa
        /*
            Code decompiled incorrectly, please refer to instructions dump.
        */
        public xa a(xa xaVar) {
            va vaVarJ;
            va vaVarC;
            va vaVar;
            va vaVar2;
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
            int iG = uaVarE.g();
            va vaVarC2 = this.b;
            va vaVarC3 = this.c;
            va vaVarC4 = xaVar.b;
            va vaVarC5 = xaVar.c;
            if (iG == 0) {
                va vaVarD = vaVarC4.d(vaVarC2);
                va vaVarD2 = vaVarC5.d(vaVarC3);
                if (vaVarD.g()) {
                    if (vaVarD2.g()) {
                        return t();
                    }
                    return uaVarE.j();
                }
                va vaVarB = vaVarD2.b(vaVarD);
                va vaVarD3 = vaVarB.j().d(vaVarC2).d(vaVarC4);
                return new d(uaVarE, vaVarD3, vaVarB.c(vaVarC2.d(vaVarD3)).d(vaVarC3), this.e);
            }
            if (iG == 1) {
                va vaVarC6 = this.d[0];
                va vaVar3 = xaVar.d[0];
                boolean zF = vaVarC6.f();
                boolean zF2 = vaVar3.f();
                if (!zF) {
                    vaVarC5 = vaVarC5.c(vaVarC6);
                }
                if (!zF2) {
                    vaVarC3 = vaVarC3.c(vaVar3);
                }
                va vaVarD4 = vaVarC5.d(vaVarC3);
                if (!zF) {
                    vaVarC4 = vaVarC4.c(vaVarC6);
                }
                if (!zF2) {
                    vaVarC2 = vaVarC2.c(vaVar3);
                }
                va vaVarD5 = vaVarC4.d(vaVarC2);
                if (vaVarD5.g()) {
                    if (vaVarD4.g()) {
                        return t();
                    }
                    return uaVarE.j();
                }
                if (zF) {
                    vaVarC6 = vaVar3;
                } else if (!zF2) {
                    vaVarC6 = vaVarC6.c(vaVar3);
                }
                va vaVarJ2 = vaVarD5.j();
                va vaVarC7 = vaVarJ2.c(vaVarD5);
                va vaVarC8 = vaVarJ2.c(vaVarC2);
                va vaVarD6 = vaVarD4.j().c(vaVarC6).d(vaVarC7).d(g(vaVarC8));
                return new d(uaVarE, vaVarD5.c(vaVarD6), vaVarC8.d(vaVarD6).a(vaVarD4, vaVarC3, vaVarC7), new va[]{vaVarC7.c(vaVarC6)}, this.e);
            }
            if (iG != 2 && iG != 4) {
                throw new IllegalStateException("unsupported coordinate system");
            }
            va vaVar4 = this.d[0];
            va vaVar5 = xaVar.d[0];
            boolean zF3 = vaVar4.f();
            if (!zF3 && vaVar4.equals(vaVar5)) {
                va vaVarD7 = vaVarC2.d(vaVarC4);
                va vaVarD8 = vaVarC3.d(vaVarC5);
                if (vaVarD7.g()) {
                    if (vaVarD8.g()) {
                        return t();
                    }
                    return uaVarE.j();
                }
                va vaVarJ3 = vaVarD7.j();
                va vaVarC9 = vaVarC2.c(vaVarJ3);
                va vaVarC10 = vaVarC4.c(vaVarJ3);
                va vaVarC11 = vaVarC9.d(vaVarC10).c(vaVarC3);
                va vaVarD9 = vaVarD8.j().d(vaVarC9).d(vaVarC10);
                va vaVarD10 = vaVarC9.d(vaVarD9).c(vaVarD8).d(vaVarC11);
                vaVarC = vaVarD7.c(vaVar4);
                vaVar = vaVarD10;
                vaVar2 = vaVarD9;
            } else {
                if (!zF3) {
                    va vaVarJ4 = vaVar4.j();
                    vaVarC4 = vaVarJ4.c(vaVarC4);
                    vaVarC5 = vaVarJ4.c(vaVar4).c(vaVarC5);
                }
                boolean zF4 = vaVar5.f();
                if (!zF4) {
                    va vaVarJ5 = vaVar5.j();
                    vaVarC2 = vaVarJ5.c(vaVarC2);
                    vaVarC3 = vaVarJ5.c(vaVar5).c(vaVarC3);
                }
                va vaVarD11 = vaVarC2.d(vaVarC4);
                va vaVarD12 = vaVarC3.d(vaVarC5);
                if (vaVarD11.g()) {
                    if (vaVarD12.g()) {
                        return t();
                    }
                    return uaVarE.j();
                }
                vaVarJ = vaVarD11.j();
                va vaVarC12 = vaVarJ.c(vaVarD11);
                va vaVarC13 = vaVarJ.c(vaVarC2);
                va vaVarD13 = vaVarD12.j().a(vaVarC12).d(g(vaVarC13));
                va vaVarA = vaVarC13.d(vaVarD13).a(vaVarD12, vaVarC12, vaVarC3);
                va vaVarC14 = !zF3 ? vaVarD11.c(vaVar4) : vaVarD11;
                vaVarC = !zF4 ? vaVarC14.c(vaVar5) : vaVarC14;
                vaVar = vaVarA;
                vaVar2 = vaVarD13;
                if (vaVarC != vaVarD11) {
                }
                return new d(uaVarE, vaVar2, vaVar, iG != 4 ? new va[]{vaVarC, b(vaVarC, vaVarJ)} : new va[]{vaVarC}, this.e);
            }
            vaVarJ = null;
            return new d(uaVarE, vaVar2, vaVar, iG != 4 ? new va[]{vaVarC, b(vaVarC, vaVarJ)} : new va[]{vaVarC}, this.e);
        }

        public d(ua uaVar, va vaVar, va vaVar2, va[] vaVarArr, boolean z) {
            super(uaVar, vaVar, vaVar2, vaVarArr);
            this.e = z;
        }

        public va b(va vaVar, va vaVar2) {
            va vaVarD = e().d();
            if (vaVarD.g() || vaVar.f()) {
                return vaVarD;
            }
            if (vaVar2 == null) {
                vaVar2 = vaVar.j();
            }
            va vaVarJ = vaVar2.j();
            va vaVarH = vaVarD.h();
            if (vaVarH.b() < vaVarD.b()) {
                return vaVarJ.c(vaVarH).h();
            }
            return vaVarJ.c(vaVarD);
        }

        public d b(boolean z) {
            va vaVar = this.b;
            va vaVar2 = this.c;
            va vaVar3 = this.d[0];
            va vaVarU = u();
            va vaVarA = f(vaVar.j()).a(vaVarU);
            va vaVarG = g(vaVar2);
            va vaVarC = vaVarG.c(vaVar2);
            va vaVarG2 = g(vaVar.c(vaVarC));
            va vaVarD = vaVarA.j().d(g(vaVarG2));
            va vaVarG3 = g(vaVarC.j());
            va vaVarD2 = vaVarA.c(vaVarG2.d(vaVarD)).d(vaVarG3);
            va vaVarG4 = z ? g(vaVarG3.c(vaVarU)) : null;
            if (!vaVar3.f()) {
                vaVarG = vaVarG.c(vaVar3);
            }
            return new d(e(), vaVarD, vaVarD2, new va[]{vaVarG, vaVarG4}, this.e);
        }
    }

    public xa(ua uaVar, va vaVar, va vaVar2) {
        this(uaVar, vaVar, vaVar2, a(uaVar));
    }

    public static va[] a(ua uaVar) {
        int iG = uaVar == null ? 0 : uaVar.g();
        if (iG == 0 || iG == 5) {
            return g;
        }
        va vaVarA = uaVar.a(ta.b);
        if (iG != 1 && iG != 2) {
            if (iG == 3) {
                return new va[]{vaVarA, vaVarA, vaVarA};
            }
            if (iG == 4) {
                return new va[]{vaVarA, uaVar.d()};
            }
            if (iG != 6) {
                throw new IllegalArgumentException("unknown coordinate system");
            }
        }
        return new va[]{vaVarA};
    }

    public abstract xa a(xa xaVar);

    public va b() {
        a();
        return j();
    }

    public va c() {
        a();
        return k();
    }

    public abstract boolean d();

    public ua e() {
        return this.a;
    }

    public boolean equals(Object obj) {
        if (obj == this) {
            return true;
        }
        if (obj instanceof xa) {
            return b((xa) obj);
        }
        return false;
    }

    public int f() {
        ua uaVar = this.a;
        if (uaVar == null) {
            return 0;
        }
        return uaVar.g();
    }

    public final va g() {
        return this.b;
    }

    public final va h() {
        return this.c;
    }

    public int hashCode() {
        ua uaVarE = e();
        int i = uaVarE == null ? 0 : ~uaVarE.hashCode();
        if (l()) {
            return i;
        }
        xa xaVarP = p();
        return (i ^ (xaVarP.j().hashCode() * 17)) ^ (xaVarP.k().hashCode() * 257);
    }

    public final va[] i() {
        return this.d;
    }

    public va j() {
        return this.b;
    }

    public va k() {
        return this.c;
    }

    public boolean l() {
        if (this.b != null && this.c != null) {
            va[] vaVarArr = this.d;
            if (vaVarArr.length <= 0 || !vaVarArr[0].g()) {
                return false;
            }
        }
        return true;
    }

    public boolean m() {
        int iF = f();
        return iF == 0 || iF == 5 || l() || this.d[0].f();
    }

    public boolean n() {
        return l() || e() == null || (r() && q());
    }

    public abstract xa o();

    public xa p() {
        int iF;
        if (l() || (iF = f()) == 0 || iF == 5) {
            return this;
        }
        va vaVarA = a(0);
        return vaVarA.f() ? this : a(vaVarA.e());
    }

    public boolean q() {
        BigInteger bigIntegerF = this.a.f();
        return bigIntegerF == null || bigIntegerF.equals(ta.b) || !sa.a(this, bigIntegerF).l();
    }

    public abstract boolean r();

    public xa s() {
        return c(this);
    }

    public abstract xa t();

    public String toString() {
        if (l()) {
            return "INF";
        }
        StringBuffer stringBuffer = new StringBuffer("(");
        stringBuffer.append(g());
        stringBuffer.append(',');
        stringBuffer.append(h());
        for (int i = 0; i < this.d.length; i++) {
            stringBuffer.append(',');
            stringBuffer.append(this.d[i]);
        }
        stringBuffer.append(')');
        return stringBuffer.toString();
    }

    public xa(ua uaVar, va vaVar, va vaVar2, va[] vaVarArr) {
        this.f = null;
        this.a = uaVar;
        this.b = vaVar;
        this.c = vaVar2;
        this.d = vaVarArr;
    }

    public xa b(va vaVar) {
        return l() ? this : e().a(g().c(vaVar), h(), i(), this.e);
    }

    public xa c(va vaVar) {
        return l() ? this : e().a(g(), h().c(vaVar), i(), this.e);
    }

    public boolean b(xa xaVar) {
        xa xaVarP;
        if (xaVar == null) {
            return false;
        }
        ua uaVarE = e();
        ua uaVarE2 = xaVar.e();
        boolean z = uaVarE == null;
        boolean z2 = uaVarE2 == null;
        boolean zL = l();
        boolean zL2 = xaVar.l();
        if (zL || zL2) {
            if (zL && zL2) {
                return z || z2 || uaVarE.a(uaVarE2);
            }
            return false;
        }
        if (z && z2) {
            xaVarP = this;
        } else if (z) {
            xaVar = xaVar.p();
            xaVarP = this;
        } else if (z2) {
            xaVarP = p();
        } else {
            if (!uaVarE.a(uaVarE2)) {
                return false;
            }
            xa[] xaVarArr = {this, uaVarE.b(xaVar)};
            uaVarE.a(xaVarArr);
            xaVarP = xaVarArr[0];
            xaVar = xaVarArr[1];
        }
        return xaVarP.j().equals(xaVar.j()) && xaVarP.k().equals(xaVar.k());
    }

    public xa c(xa xaVar) {
        return t().a(xaVar);
    }

    public va a(int i) {
        if (i >= 0) {
            va[] vaVarArr = this.d;
            if (i < vaVarArr.length) {
                return vaVarArr[i];
            }
        }
        return null;
    }

    public void a() {
        if (!m()) {
            throw new IllegalStateException("point not in normal form");
        }
    }

    public xa a(va vaVar) {
        int iF = f();
        if (iF != 1) {
            if (iF == 2 || iF == 3 || iF == 4) {
                va vaVarJ = vaVar.j();
                return a(vaVarJ, vaVarJ.c(vaVar));
            }
            if (iF != 6) {
                throw new IllegalStateException("not a projective coordinate system");
            }
        }
        return a(vaVar, vaVar);
    }

    public xa b(int i) {
        if (i < 0) {
            throw new IllegalArgumentException("'e' cannot be negative");
        }
        xa xaVarT = this;
        while (true) {
            i--;
            if (i < 0) {
                return xaVarT;
            }
            xaVarT = xaVarT.t();
        }
    }

    public xa a(va vaVar, va vaVar2) {
        return e().a(g().c(vaVar), h().c(vaVar2), this.e);
    }

    public byte[] a(boolean z) {
        if (l()) {
            return new byte[1];
        }
        xa xaVarP = p();
        byte[] bArrC = xaVarP.j().c();
        if (z) {
            byte[] bArr = new byte[bArrC.length + 1];
            bArr[0] = (byte) (xaVarP.d() ? 3 : 2);
            System.arraycopy(bArrC, 0, bArr, 1, bArrC.length);
            return bArr;
        }
        byte[] bArrC2 = xaVarP.k().c();
        byte[] bArr2 = new byte[bArrC.length + bArrC2.length + 1];
        bArr2[0] = 4;
        System.arraycopy(bArrC, 0, bArr2, 1, bArrC.length);
        System.arraycopy(bArrC2, 0, bArr2, bArrC.length + 1, bArrC2.length);
        return bArr2;
    }

    public xa a(BigInteger bigInteger) {
        return e().k().a(this, bigInteger);
    }
}
