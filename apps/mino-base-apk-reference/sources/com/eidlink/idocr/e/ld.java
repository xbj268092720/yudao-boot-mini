package com.eidlink.idocr.e;

import java.math.BigInteger;

/* compiled from: SecP521R1FieldElement.java */
/* loaded from: classes.dex */
public class ld extends va {
    public static final BigInteger g = jd.j;
    public int[] f;

    public ld(BigInteger bigInteger) {
        if (bigInteger == null || bigInteger.signum() < 0 || bigInteger.compareTo(g) >= 0) {
            throw new IllegalArgumentException("x value invalid for SecP521R1FieldElement");
        }
        this.f = kd.a(bigInteger);
    }

    @Override // com.eidlink.idocr.e.va
    public va a(va vaVar) {
        int[] iArrA = ng.a(17);
        kd.a(this.f, ((ld) vaVar).f, iArrA);
        return new ld(iArrA);
    }

    @Override // com.eidlink.idocr.e.va
    public va b(va vaVar) {
        int[] iArrA = ng.a(17);
        cg.a(kd.a, ((ld) vaVar).f, iArrA);
        kd.c(iArrA, this.f, iArrA);
        return new ld(iArrA);
    }

    @Override // com.eidlink.idocr.e.va
    public va c(va vaVar) {
        int[] iArrA = ng.a(17);
        kd.c(this.f, ((ld) vaVar).f, iArrA);
        return new ld(iArrA);
    }

    @Override // com.eidlink.idocr.e.va
    public int d() {
        return g.bitLength();
    }

    @Override // com.eidlink.idocr.e.va
    public va e() {
        int[] iArrA = ng.a(17);
        cg.a(kd.a, this.f, iArrA);
        return new ld(iArrA);
    }

    public boolean equals(Object obj) {
        if (obj == this) {
            return true;
        }
        if (obj instanceof ld) {
            return ng.b(17, this.f, ((ld) obj).f);
        }
        return false;
    }

    @Override // com.eidlink.idocr.e.va
    public boolean f() {
        return ng.d(17, this.f);
    }

    @Override // com.eidlink.idocr.e.va
    public boolean g() {
        return ng.e(17, this.f);
    }

    @Override // com.eidlink.idocr.e.va
    public va h() {
        int[] iArrA = ng.a(17);
        kd.c(this.f, iArrA);
        return new ld(iArrA);
    }

    public int hashCode() {
        return g.hashCode() ^ fk.b(this.f, 0, 17);
    }

    @Override // com.eidlink.idocr.e.va
    public va i() {
        int[] iArr = this.f;
        if (ng.e(17, iArr) || ng.d(17, iArr)) {
            return this;
        }
        int[] iArrA = ng.a(17);
        int[] iArrA2 = ng.a(17);
        kd.a(iArr, 519, iArrA);
        kd.e(iArrA, iArrA2);
        if (ng.b(17, iArr, iArrA2)) {
            return new ld(iArrA);
        }
        return null;
    }

    @Override // com.eidlink.idocr.e.va
    public va j() {
        int[] iArrA = ng.a(17);
        kd.e(this.f, iArrA);
        return new ld(iArrA);
    }

    @Override // com.eidlink.idocr.e.va
    public boolean k() {
        return ng.a(this.f, 0) == 1;
    }

    @Override // com.eidlink.idocr.e.va
    public BigInteger l() {
        return ng.f(17, this.f);
    }

    @Override // com.eidlink.idocr.e.va
    public va d(va vaVar) {
        int[] iArrA = ng.a(17);
        kd.d(this.f, ((ld) vaVar).f, iArrA);
        return new ld(iArrA);
    }

    @Override // com.eidlink.idocr.e.va
    public va a() {
        int[] iArrA = ng.a(17);
        kd.a(this.f, iArrA);
        return new ld(iArrA);
    }

    public ld() {
        this.f = ng.a(17);
    }

    public ld(int[] iArr) {
        this.f = iArr;
    }
}
