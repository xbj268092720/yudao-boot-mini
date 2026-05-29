package com.eidlink.idocr.e;

import java.math.BigInteger;

/* compiled from: SecP256R1FieldElement.java */
/* loaded from: classes.dex */
public class dd extends va {
    public static final BigInteger g = bd.j;
    public int[] f;

    public dd(BigInteger bigInteger) {
        if (bigInteger == null || bigInteger.signum() < 0 || bigInteger.compareTo(g) >= 0) {
            throw new IllegalArgumentException("x value invalid for SecP256R1FieldElement");
        }
        this.f = cd.a(bigInteger);
    }

    @Override // com.eidlink.idocr.e.va
    public va a(va vaVar) {
        int[] iArrA = hg.a();
        cd.a(this.f, ((dd) vaVar).f, iArrA);
        return new dd(iArrA);
    }

    @Override // com.eidlink.idocr.e.va
    public va b(va vaVar) {
        int[] iArrA = hg.a();
        cg.a(cd.a, ((dd) vaVar).f, iArrA);
        cd.b(iArrA, this.f, iArrA);
        return new dd(iArrA);
    }

    @Override // com.eidlink.idocr.e.va
    public va c(va vaVar) {
        int[] iArrA = hg.a();
        cd.b(this.f, ((dd) vaVar).f, iArrA);
        return new dd(iArrA);
    }

    @Override // com.eidlink.idocr.e.va
    public int d() {
        return g.bitLength();
    }

    @Override // com.eidlink.idocr.e.va
    public va e() {
        int[] iArrA = hg.a();
        cg.a(cd.a, this.f, iArrA);
        return new dd(iArrA);
    }

    public boolean equals(Object obj) {
        if (obj == this) {
            return true;
        }
        if (obj instanceof dd) {
            return hg.b(this.f, ((dd) obj).f);
        }
        return false;
    }

    @Override // com.eidlink.idocr.e.va
    public boolean f() {
        return hg.a(this.f);
    }

    @Override // com.eidlink.idocr.e.va
    public boolean g() {
        return hg.b(this.f);
    }

    @Override // com.eidlink.idocr.e.va
    public va h() {
        int[] iArrA = hg.a();
        cd.b(this.f, iArrA);
        return new dd(iArrA);
    }

    public int hashCode() {
        return g.hashCode() ^ fk.b(this.f, 0, 8);
    }

    @Override // com.eidlink.idocr.e.va
    public va i() {
        int[] iArr = this.f;
        if (hg.b(iArr) || hg.a(iArr)) {
            return this;
        }
        int[] iArrA = hg.a();
        int[] iArrA2 = hg.a();
        cd.d(iArr, iArrA);
        cd.b(iArrA, iArr, iArrA);
        cd.a(iArrA, 2, iArrA2);
        cd.b(iArrA2, iArrA, iArrA2);
        cd.a(iArrA2, 4, iArrA);
        cd.b(iArrA, iArrA2, iArrA);
        cd.a(iArrA, 8, iArrA2);
        cd.b(iArrA2, iArrA, iArrA2);
        cd.a(iArrA2, 16, iArrA);
        cd.b(iArrA, iArrA2, iArrA);
        cd.a(iArrA, 32, iArrA);
        cd.b(iArrA, iArr, iArrA);
        cd.a(iArrA, 96, iArrA);
        cd.b(iArrA, iArr, iArrA);
        cd.a(iArrA, 94, iArrA);
        cd.d(iArrA, iArrA2);
        if (hg.b(iArr, iArrA2)) {
            return new dd(iArrA);
        }
        return null;
    }

    @Override // com.eidlink.idocr.e.va
    public va j() {
        int[] iArrA = hg.a();
        cd.d(this.f, iArrA);
        return new dd(iArrA);
    }

    @Override // com.eidlink.idocr.e.va
    public boolean k() {
        return hg.a(this.f, 0) == 1;
    }

    @Override // com.eidlink.idocr.e.va
    public BigInteger l() {
        return hg.c(this.f);
    }

    @Override // com.eidlink.idocr.e.va
    public va d(va vaVar) {
        int[] iArrA = hg.a();
        cd.d(this.f, ((dd) vaVar).f, iArrA);
        return new dd(iArrA);
    }

    @Override // com.eidlink.idocr.e.va
    public va a() {
        int[] iArrA = hg.a();
        cd.a(this.f, iArrA);
        return new dd(iArrA);
    }

    public dd() {
        this.f = hg.a();
    }

    public dd(int[] iArr) {
        this.f = iArr;
    }
}
