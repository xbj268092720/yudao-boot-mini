package com.eidlink.idocr.e;

import com.eidlink.idocr.e.xa;

/* compiled from: SecP128R1Point.java */
/* loaded from: classes.dex */
public class wb extends xa.b {
    public wb(ua uaVar, va vaVar, va vaVar2) {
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
        vb vbVar = (vb) this.b;
        vb vbVar2 = (vb) this.c;
        vb vbVar3 = (vb) xaVar.j();
        vb vbVar4 = (vb) xaVar.k();
        vb vbVar5 = (vb) this.d[0];
        vb vbVar6 = (vb) xaVar.a(0);
        int[] iArrC = dg.c();
        int[] iArrA = dg.a();
        int[] iArrA2 = dg.a();
        int[] iArrA3 = dg.a();
        boolean zF = vbVar5.f();
        if (zF) {
            iArr = vbVar3.f;
            iArr2 = vbVar4.f;
        } else {
            ub.d(vbVar5.f, iArrA2);
            ub.b(iArrA2, vbVar3.f, iArrA);
            ub.b(iArrA2, vbVar5.f, iArrA2);
            ub.b(iArrA2, vbVar4.f, iArrA2);
            iArr = iArrA;
            iArr2 = iArrA2;
        }
        boolean zF2 = vbVar6.f();
        if (zF2) {
            iArr3 = vbVar.f;
            iArr4 = vbVar2.f;
        } else {
            ub.d(vbVar6.f, iArrA3);
            ub.b(iArrA3, vbVar.f, iArrC);
            ub.b(iArrA3, vbVar6.f, iArrA3);
            ub.b(iArrA3, vbVar2.f, iArrA3);
            iArr3 = iArrC;
            iArr4 = iArrA3;
        }
        int[] iArrA4 = dg.a();
        ub.d(iArr3, iArr, iArrA4);
        ub.d(iArr4, iArr2, iArrA);
        if (dg.b(iArrA4)) {
            return dg.b(iArrA) ? t() : uaVarE.j();
        }
        ub.d(iArrA4, iArrA2);
        int[] iArrA5 = dg.a();
        ub.b(iArrA2, iArrA4, iArrA5);
        ub.b(iArrA2, iArr3, iArrA2);
        ub.b(iArrA5, iArrA5);
        dg.c(iArr4, iArrA5, iArrC);
        ub.a(dg.b(iArrA2, iArrA2, iArrA5), iArrA5);
        vb vbVar7 = new vb(iArrA3);
        ub.d(iArrA, vbVar7.f);
        int[] iArr5 = vbVar7.f;
        ub.d(iArr5, iArrA5, iArr5);
        vb vbVar8 = new vb(iArrA5);
        ub.d(iArrA2, vbVar7.f, vbVar8.f);
        ub.c(vbVar8.f, iArrA, iArrC);
        ub.c(iArrC, vbVar8.f);
        vb vbVar9 = new vb(iArrA4);
        if (!zF) {
            int[] iArr6 = vbVar9.f;
            ub.b(iArr6, vbVar5.f, iArr6);
        }
        if (!zF2) {
            int[] iArr7 = vbVar9.f;
            ub.b(iArr7, vbVar6.f, iArr7);
        }
        return new wb(uaVarE, vbVar7, vbVar8, new va[]{vbVar9}, this.e);
    }

    @Override // com.eidlink.idocr.e.xa
    public xa c(xa xaVar) {
        return this == xaVar ? s() : l() ? xaVar : xaVar.l() ? t() : this.c.g() ? xaVar : t().a(xaVar);
    }

    @Override // com.eidlink.idocr.e.xa
    public xa o() {
        return l() ? this : new wb(this.a, this.b, this.c.h(), this.d, this.e);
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
        vb vbVar = (vb) this.c;
        if (vbVar.g()) {
            return uaVarE.j();
        }
        vb vbVar2 = (vb) this.b;
        vb vbVar3 = (vb) this.d[0];
        int[] iArrA = dg.a();
        int[] iArrA2 = dg.a();
        int[] iArrA3 = dg.a();
        ub.d(vbVar.f, iArrA3);
        int[] iArrA4 = dg.a();
        ub.d(iArrA3, iArrA4);
        boolean zF = vbVar3.f();
        int[] iArr = vbVar3.f;
        if (!zF) {
            ub.d(iArr, iArrA2);
            iArr = iArrA2;
        }
        ub.d(vbVar2.f, iArr, iArrA);
        ub.a(vbVar2.f, iArr, iArrA2);
        ub.b(iArrA2, iArrA, iArrA2);
        ub.a(dg.b(iArrA2, iArrA2, iArrA2), iArrA2);
        ub.b(iArrA3, vbVar2.f, iArrA3);
        ub.a(ng.c(4, iArrA3, 2, 0), iArrA3);
        ub.a(ng.a(4, iArrA4, 3, 0, iArrA), iArrA);
        vb vbVar4 = new vb(iArrA4);
        ub.d(iArrA2, vbVar4.f);
        int[] iArr2 = vbVar4.f;
        ub.d(iArr2, iArrA3, iArr2);
        int[] iArr3 = vbVar4.f;
        ub.d(iArr3, iArrA3, iArr3);
        vb vbVar5 = new vb(iArrA3);
        ub.d(iArrA3, vbVar4.f, vbVar5.f);
        int[] iArr4 = vbVar5.f;
        ub.b(iArr4, iArrA2, iArr4);
        int[] iArr5 = vbVar5.f;
        ub.d(iArr5, iArrA, iArr5);
        vb vbVar6 = new vb(iArrA2);
        ub.e(vbVar.f, vbVar6.f);
        if (!zF) {
            int[] iArr6 = vbVar6.f;
            ub.b(iArr6, vbVar3.f, iArr6);
        }
        return new wb(uaVarE, vbVar4, vbVar5, new va[]{vbVar6}, this.e);
    }

    public wb(ua uaVar, va vaVar, va vaVar2, boolean z) {
        super(uaVar, vaVar, vaVar2);
        if ((vaVar == null) != (vaVar2 == null)) {
            throw new IllegalArgumentException("Exactly one of the field elements is null");
        }
        this.e = z;
    }

    public wb(ua uaVar, va vaVar, va vaVar2, va[] vaVarArr, boolean z) {
        super(uaVar, vaVar, vaVar2, vaVarArr);
        this.e = z;
    }
}
