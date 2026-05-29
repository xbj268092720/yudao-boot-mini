package com.eidlink.idocr.e;

import com.eidlink.idocr.e.xa;

/* compiled from: Curve25519Point.java */
/* loaded from: classes.dex */
public class ob extends xa.b {
    public ob(ua uaVar, va vaVar, va vaVar2) {
        this(uaVar, vaVar, vaVar2, false);
    }

    @Override // com.eidlink.idocr.e.xa
    public va a(int i) {
        return i == 1 ? u() : super.a(i);
    }

    public ob b(boolean z) {
        nb nbVar;
        nb nbVar2 = (nb) this.b;
        nb nbVar3 = (nb) this.c;
        nb nbVar4 = (nb) this.d[0];
        nb nbVarU = u();
        int[] iArrA = hg.a();
        mb.d(nbVar2.f, iArrA);
        mb.a(hg.b(iArrA, iArrA, iArrA) + hg.a(nbVarU.f, iArrA), iArrA);
        int[] iArrA2 = hg.a();
        mb.e(nbVar3.f, iArrA2);
        int[] iArrA3 = hg.a();
        mb.b(iArrA2, nbVar3.f, iArrA3);
        int[] iArrA4 = hg.a();
        mb.b(iArrA3, nbVar2.f, iArrA4);
        mb.e(iArrA4, iArrA4);
        int[] iArrA5 = hg.a();
        mb.d(iArrA3, iArrA5);
        mb.e(iArrA5, iArrA5);
        nb nbVar5 = new nb(iArrA3);
        mb.d(iArrA, nbVar5.f);
        int[] iArr = nbVar5.f;
        mb.d(iArr, iArrA4, iArr);
        int[] iArr2 = nbVar5.f;
        mb.d(iArr2, iArrA4, iArr2);
        nb nbVar6 = new nb(iArrA4);
        mb.d(iArrA4, nbVar5.f, nbVar6.f);
        int[] iArr3 = nbVar6.f;
        mb.b(iArr3, iArrA, iArr3);
        int[] iArr4 = nbVar6.f;
        mb.d(iArr4, iArrA5, iArr4);
        nb nbVar7 = new nb(iArrA2);
        if (!hg.a(nbVar4.f)) {
            int[] iArr5 = nbVar7.f;
            mb.b(iArr5, nbVar4.f, iArr5);
        }
        if (z) {
            nbVar = new nb(iArrA5);
            int[] iArr6 = nbVar.f;
            mb.b(iArr6, nbVarU.f, iArr6);
            int[] iArr7 = nbVar.f;
            mb.e(iArr7, iArr7);
        } else {
            nbVar = null;
        }
        return new ob(e(), nbVar5, nbVar6, new va[]{nbVar7, nbVar}, this.e);
    }

    @Override // com.eidlink.idocr.e.xa
    public xa c(xa xaVar) {
        return this == xaVar ? s() : l() ? xaVar : xaVar.l() ? t() : this.c.g() ? xaVar : b(false).a(xaVar);
    }

    @Override // com.eidlink.idocr.e.xa
    public xa o() {
        return l() ? this : new ob(e(), this.b, this.c.h(), this.d, this.e);
    }

    @Override // com.eidlink.idocr.e.xa
    public xa s() {
        return (l() || this.c.g()) ? this : b(false).a(this);
    }

    @Override // com.eidlink.idocr.e.xa
    public xa t() {
        if (l()) {
            return this;
        }
        return this.c.g() ? e().j() : b(true);
    }

    public nb u() {
        va[] vaVarArr = this.d;
        nb nbVar = (nb) vaVarArr[1];
        if (nbVar != null) {
            return nbVar;
        }
        nb nbVarA = a((nb) vaVarArr[0], (int[]) null);
        vaVarArr[1] = nbVarA;
        return nbVarA;
    }

    public ob(ua uaVar, va vaVar, va vaVar2, boolean z) {
        super(uaVar, vaVar, vaVar2);
        if ((vaVar == null) != (vaVar2 == null)) {
            throw new IllegalArgumentException("Exactly one of the field elements is null");
        }
        this.e = z;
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
        nb nbVar = (nb) this.b;
        nb nbVar2 = (nb) this.c;
        nb nbVar3 = (nb) this.d[0];
        nb nbVar4 = (nb) xaVar.j();
        nb nbVar5 = (nb) xaVar.k();
        nb nbVar6 = (nb) xaVar.a(0);
        int[] iArrC = hg.c();
        int[] iArrA = hg.a();
        int[] iArrA2 = hg.a();
        int[] iArrA3 = hg.a();
        boolean zF = nbVar3.f();
        if (zF) {
            iArr = nbVar4.f;
            iArr2 = nbVar5.f;
        } else {
            mb.d(nbVar3.f, iArrA2);
            mb.b(iArrA2, nbVar4.f, iArrA);
            mb.b(iArrA2, nbVar3.f, iArrA2);
            mb.b(iArrA2, nbVar5.f, iArrA2);
            iArr = iArrA;
            iArr2 = iArrA2;
        }
        boolean zF2 = nbVar6.f();
        if (zF2) {
            iArr3 = nbVar.f;
            iArr4 = nbVar2.f;
        } else {
            mb.d(nbVar6.f, iArrA3);
            mb.b(iArrA3, nbVar.f, iArrC);
            mb.b(iArrA3, nbVar6.f, iArrA3);
            mb.b(iArrA3, nbVar2.f, iArrA3);
            iArr3 = iArrC;
            iArr4 = iArrA3;
        }
        int[] iArrA4 = hg.a();
        mb.d(iArr3, iArr, iArrA4);
        mb.d(iArr4, iArr2, iArrA);
        if (hg.b(iArrA4)) {
            if (hg.b(iArrA)) {
                return t();
            }
            return uaVarE.j();
        }
        int[] iArrA5 = hg.a();
        mb.d(iArrA4, iArrA5);
        int[] iArrA6 = hg.a();
        mb.b(iArrA5, iArrA4, iArrA6);
        mb.b(iArrA5, iArr3, iArrA2);
        mb.b(iArrA6, iArrA6);
        hg.c(iArr4, iArrA6, iArrC);
        mb.a(hg.b(iArrA2, iArrA2, iArrA6), iArrA6);
        nb nbVar7 = new nb(iArrA3);
        mb.d(iArrA, nbVar7.f);
        int[] iArr5 = nbVar7.f;
        mb.d(iArr5, iArrA6, iArr5);
        nb nbVar8 = new nb(iArrA6);
        mb.d(iArrA2, nbVar7.f, nbVar8.f);
        mb.c(nbVar8.f, iArrA, iArrC);
        mb.c(iArrC, nbVar8.f);
        nb nbVar9 = new nb(iArrA4);
        if (!zF) {
            int[] iArr6 = nbVar9.f;
            mb.b(iArr6, nbVar3.f, iArr6);
        }
        if (!zF2) {
            int[] iArr7 = nbVar9.f;
            mb.b(iArr7, nbVar6.f, iArr7);
        }
        if (!zF || !zF2) {
            iArrA5 = null;
        }
        return new ob(uaVarE, nbVar7, nbVar8, new va[]{nbVar9, a(nbVar9, iArrA5)}, this.e);
    }

    public ob(ua uaVar, va vaVar, va vaVar2, va[] vaVarArr, boolean z) {
        super(uaVar, vaVar, vaVar2, vaVarArr);
        this.e = z;
    }

    public nb a(nb nbVar, int[] iArr) {
        nb nbVar2 = (nb) e().d();
        if (nbVar.f()) {
            return nbVar2;
        }
        nb nbVar3 = new nb();
        if (iArr == null) {
            iArr = nbVar3.f;
            mb.d(nbVar.f, iArr);
        }
        mb.d(iArr, nbVar3.f);
        int[] iArr2 = nbVar3.f;
        mb.b(iArr2, nbVar2.f, iArr2);
        return nbVar3;
    }
}
