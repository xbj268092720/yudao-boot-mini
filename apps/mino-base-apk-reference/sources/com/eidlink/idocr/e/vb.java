package com.eidlink.idocr.e;

import java.math.BigInteger;

/* compiled from: SecP128R1FieldElement.java */
/* loaded from: classes.dex */
public class vb extends va {
    public static final BigInteger g = tb.j;
    public int[] f;

    public vb(BigInteger bigInteger) {
        if (bigInteger == null || bigInteger.signum() < 0 || bigInteger.compareTo(g) >= 0) {
            throw new IllegalArgumentException("x value invalid for SecP128R1FieldElement");
        }
        this.f = ub.a(bigInteger);
    }

    @Override // com.eidlink.idocr.e.va
    public va a(va vaVar) {
        int[] iArrA = dg.a();
        ub.a(this.f, ((vb) vaVar).f, iArrA);
        return new vb(iArrA);
    }

    @Override // com.eidlink.idocr.e.va
    public va b(va vaVar) {
        int[] iArrA = dg.a();
        cg.a(ub.a, ((vb) vaVar).f, iArrA);
        ub.b(iArrA, this.f, iArrA);
        return new vb(iArrA);
    }

    @Override // com.eidlink.idocr.e.va
    public va c(va vaVar) {
        int[] iArrA = dg.a();
        ub.b(this.f, ((vb) vaVar).f, iArrA);
        return new vb(iArrA);
    }

    @Override // com.eidlink.idocr.e.va
    public int d() {
        return g.bitLength();
    }

    @Override // com.eidlink.idocr.e.va
    public va e() {
        int[] iArrA = dg.a();
        cg.a(ub.a, this.f, iArrA);
        return new vb(iArrA);
    }

    public boolean equals(Object obj) {
        if (obj == this) {
            return true;
        }
        if (obj instanceof vb) {
            return dg.a(this.f, ((vb) obj).f);
        }
        return false;
    }

    @Override // com.eidlink.idocr.e.va
    public boolean f() {
        return dg.a(this.f);
    }

    @Override // com.eidlink.idocr.e.va
    public boolean g() {
        return dg.b(this.f);
    }

    @Override // com.eidlink.idocr.e.va
    public va h() {
        int[] iArrA = dg.a();
        ub.b(this.f, iArrA);
        return new vb(iArrA);
    }

    public int hashCode() {
        return g.hashCode() ^ fk.b(this.f, 0, 4);
    }

    @Override // com.eidlink.idocr.e.va
    public va i() {
        int[] iArr = this.f;
        if (dg.b(iArr) || dg.a(iArr)) {
            return this;
        }
        int[] iArrA = dg.a();
        ub.d(iArr, iArrA);
        ub.b(iArrA, iArr, iArrA);
        int[] iArrA2 = dg.a();
        ub.a(iArrA, 2, iArrA2);
        ub.b(iArrA2, iArrA, iArrA2);
        int[] iArrA3 = dg.a();
        ub.a(iArrA2, 4, iArrA3);
        ub.b(iArrA3, iArrA2, iArrA3);
        ub.a(iArrA3, 2, iArrA2);
        ub.b(iArrA2, iArrA, iArrA2);
        ub.a(iArrA2, 10, iArrA);
        ub.b(iArrA, iArrA2, iArrA);
        ub.a(iArrA, 10, iArrA3);
        ub.b(iArrA3, iArrA2, iArrA3);
        ub.d(iArrA3, iArrA2);
        ub.b(iArrA2, iArr, iArrA2);
        ub.a(iArrA2, 95, iArrA2);
        ub.d(iArrA2, iArrA3);
        if (dg.a(iArr, iArrA3)) {
            return new vb(iArrA2);
        }
        return null;
    }

    @Override // com.eidlink.idocr.e.va
    public va j() {
        int[] iArrA = dg.a();
        ub.d(this.f, iArrA);
        return new vb(iArrA);
    }

    @Override // com.eidlink.idocr.e.va
    public boolean k() {
        return dg.a(this.f, 0) == 1;
    }

    @Override // com.eidlink.idocr.e.va
    public BigInteger l() {
        return dg.c(this.f);
    }

    @Override // com.eidlink.idocr.e.va
    public va d(va vaVar) {
        int[] iArrA = dg.a();
        ub.d(this.f, ((vb) vaVar).f, iArrA);
        return new vb(iArrA);
    }

    @Override // com.eidlink.idocr.e.va
    public va a() {
        int[] iArrA = dg.a();
        ub.a(this.f, iArrA);
        return new vb(iArrA);
    }

    public vb() {
        this.f = dg.a();
    }

    public vb(int[] iArr) {
        this.f = iArr;
    }
}
