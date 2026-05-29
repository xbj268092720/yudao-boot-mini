package com.eidlink.idocr.e;

import java.math.BigInteger;

/* compiled from: SecP160R1FieldElement.java */
/* loaded from: classes.dex */
public class bc extends va {
    public static final BigInteger g = zb.j;
    public int[] f;

    public bc(BigInteger bigInteger) {
        if (bigInteger == null || bigInteger.signum() < 0 || bigInteger.compareTo(g) >= 0) {
            throw new IllegalArgumentException("x value invalid for SecP160R1FieldElement");
        }
        this.f = ac.a(bigInteger);
    }

    @Override // com.eidlink.idocr.e.va
    public va a(va vaVar) {
        int[] iArrA = eg.a();
        ac.a(this.f, ((bc) vaVar).f, iArrA);
        return new bc(iArrA);
    }

    @Override // com.eidlink.idocr.e.va
    public va b(va vaVar) {
        int[] iArrA = eg.a();
        cg.a(ac.a, ((bc) vaVar).f, iArrA);
        ac.b(iArrA, this.f, iArrA);
        return new bc(iArrA);
    }

    @Override // com.eidlink.idocr.e.va
    public va c(va vaVar) {
        int[] iArrA = eg.a();
        ac.b(this.f, ((bc) vaVar).f, iArrA);
        return new bc(iArrA);
    }

    @Override // com.eidlink.idocr.e.va
    public int d() {
        return g.bitLength();
    }

    @Override // com.eidlink.idocr.e.va
    public va e() {
        int[] iArrA = eg.a();
        cg.a(ac.a, this.f, iArrA);
        return new bc(iArrA);
    }

    public boolean equals(Object obj) {
        if (obj == this) {
            return true;
        }
        if (obj instanceof bc) {
            return eg.a(this.f, ((bc) obj).f);
        }
        return false;
    }

    @Override // com.eidlink.idocr.e.va
    public boolean f() {
        return eg.a(this.f);
    }

    @Override // com.eidlink.idocr.e.va
    public boolean g() {
        return eg.b(this.f);
    }

    @Override // com.eidlink.idocr.e.va
    public va h() {
        int[] iArrA = eg.a();
        ac.b(this.f, iArrA);
        return new bc(iArrA);
    }

    public int hashCode() {
        return g.hashCode() ^ fk.b(this.f, 0, 5);
    }

    @Override // com.eidlink.idocr.e.va
    public va i() {
        int[] iArr = this.f;
        if (eg.b(iArr) || eg.a(iArr)) {
            return this;
        }
        int[] iArrA = eg.a();
        ac.d(iArr, iArrA);
        ac.b(iArrA, iArr, iArrA);
        int[] iArrA2 = eg.a();
        ac.a(iArrA, 2, iArrA2);
        ac.b(iArrA2, iArrA, iArrA2);
        ac.a(iArrA2, 4, iArrA);
        ac.b(iArrA, iArrA2, iArrA);
        ac.a(iArrA, 8, iArrA2);
        ac.b(iArrA2, iArrA, iArrA2);
        ac.a(iArrA2, 16, iArrA);
        ac.b(iArrA, iArrA2, iArrA);
        ac.a(iArrA, 32, iArrA2);
        ac.b(iArrA2, iArrA, iArrA2);
        ac.a(iArrA2, 64, iArrA);
        ac.b(iArrA, iArrA2, iArrA);
        ac.d(iArrA, iArrA2);
        ac.b(iArrA2, iArr, iArrA2);
        ac.a(iArrA2, 29, iArrA2);
        ac.d(iArrA2, iArrA);
        if (eg.a(iArr, iArrA)) {
            return new bc(iArrA2);
        }
        return null;
    }

    @Override // com.eidlink.idocr.e.va
    public va j() {
        int[] iArrA = eg.a();
        ac.d(this.f, iArrA);
        return new bc(iArrA);
    }

    @Override // com.eidlink.idocr.e.va
    public boolean k() {
        return eg.a(this.f, 0) == 1;
    }

    @Override // com.eidlink.idocr.e.va
    public BigInteger l() {
        return eg.c(this.f);
    }

    @Override // com.eidlink.idocr.e.va
    public va d(va vaVar) {
        int[] iArrA = eg.a();
        ac.d(this.f, ((bc) vaVar).f, iArrA);
        return new bc(iArrA);
    }

    @Override // com.eidlink.idocr.e.va
    public va a() {
        int[] iArrA = eg.a();
        ac.a(this.f, iArrA);
        return new bc(iArrA);
    }

    public bc() {
        this.f = eg.a();
    }

    public bc(int[] iArr) {
        this.f = iArr;
    }
}
