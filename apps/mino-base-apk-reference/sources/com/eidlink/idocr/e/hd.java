package com.eidlink.idocr.e;

import java.math.BigInteger;

/* compiled from: SecP384R1FieldElement.java */
/* loaded from: classes.dex */
public class hd extends va {
    public static final BigInteger g = fd.j;
    public int[] f;

    public hd(BigInteger bigInteger) {
        if (bigInteger == null || bigInteger.signum() < 0 || bigInteger.compareTo(g) >= 0) {
            throw new IllegalArgumentException("x value invalid for SecP384R1FieldElement");
        }
        this.f = gd.a(bigInteger);
    }

    @Override // com.eidlink.idocr.e.va
    public va a(va vaVar) {
        int[] iArrA = ng.a(12);
        gd.a(this.f, ((hd) vaVar).f, iArrA);
        return new hd(iArrA);
    }

    @Override // com.eidlink.idocr.e.va
    public va b(va vaVar) {
        int[] iArrA = ng.a(12);
        cg.a(gd.a, ((hd) vaVar).f, iArrA);
        gd.c(iArrA, this.f, iArrA);
        return new hd(iArrA);
    }

    @Override // com.eidlink.idocr.e.va
    public va c(va vaVar) {
        int[] iArrA = ng.a(12);
        gd.c(this.f, ((hd) vaVar).f, iArrA);
        return new hd(iArrA);
    }

    @Override // com.eidlink.idocr.e.va
    public int d() {
        return g.bitLength();
    }

    @Override // com.eidlink.idocr.e.va
    public va e() {
        int[] iArrA = ng.a(12);
        cg.a(gd.a, this.f, iArrA);
        return new hd(iArrA);
    }

    public boolean equals(Object obj) {
        if (obj == this) {
            return true;
        }
        if (obj instanceof hd) {
            return ng.b(12, this.f, ((hd) obj).f);
        }
        return false;
    }

    @Override // com.eidlink.idocr.e.va
    public boolean f() {
        return ng.d(12, this.f);
    }

    @Override // com.eidlink.idocr.e.va
    public boolean g() {
        return ng.e(12, this.f);
    }

    @Override // com.eidlink.idocr.e.va
    public va h() {
        int[] iArrA = ng.a(12);
        gd.b(this.f, iArrA);
        return new hd(iArrA);
    }

    public int hashCode() {
        return g.hashCode() ^ fk.b(this.f, 0, 12);
    }

    @Override // com.eidlink.idocr.e.va
    public va i() {
        int[] iArr = this.f;
        if (ng.e(12, iArr) || ng.d(12, iArr)) {
            return this;
        }
        int[] iArrA = ng.a(12);
        int[] iArrA2 = ng.a(12);
        int[] iArrA3 = ng.a(12);
        int[] iArrA4 = ng.a(12);
        gd.d(iArr, iArrA);
        gd.c(iArrA, iArr, iArrA);
        gd.a(iArrA, 2, iArrA2);
        gd.c(iArrA2, iArrA, iArrA2);
        gd.d(iArrA2, iArrA2);
        gd.c(iArrA2, iArr, iArrA2);
        gd.a(iArrA2, 5, iArrA3);
        gd.c(iArrA3, iArrA2, iArrA3);
        gd.a(iArrA3, 5, iArrA4);
        gd.c(iArrA4, iArrA2, iArrA4);
        gd.a(iArrA4, 15, iArrA2);
        gd.c(iArrA2, iArrA4, iArrA2);
        gd.a(iArrA2, 2, iArrA3);
        gd.c(iArrA, iArrA3, iArrA);
        gd.a(iArrA3, 28, iArrA3);
        gd.c(iArrA2, iArrA3, iArrA2);
        gd.a(iArrA2, 60, iArrA3);
        gd.c(iArrA3, iArrA2, iArrA3);
        gd.a(iArrA3, 120, iArrA2);
        gd.c(iArrA2, iArrA3, iArrA2);
        gd.a(iArrA2, 15, iArrA2);
        gd.c(iArrA2, iArrA4, iArrA2);
        gd.a(iArrA2, 33, iArrA2);
        gd.c(iArrA2, iArrA, iArrA2);
        gd.a(iArrA2, 64, iArrA2);
        gd.c(iArrA2, iArr, iArrA2);
        gd.a(iArrA2, 30, iArrA);
        gd.d(iArrA, iArrA2);
        if (ng.b(12, iArr, iArrA2)) {
            return new hd(iArrA);
        }
        return null;
    }

    @Override // com.eidlink.idocr.e.va
    public va j() {
        int[] iArrA = ng.a(12);
        gd.d(this.f, iArrA);
        return new hd(iArrA);
    }

    @Override // com.eidlink.idocr.e.va
    public boolean k() {
        return ng.a(this.f, 0) == 1;
    }

    @Override // com.eidlink.idocr.e.va
    public BigInteger l() {
        return ng.f(12, this.f);
    }

    @Override // com.eidlink.idocr.e.va
    public va d(va vaVar) {
        int[] iArrA = ng.a(12);
        gd.d(this.f, ((hd) vaVar).f, iArrA);
        return new hd(iArrA);
    }

    @Override // com.eidlink.idocr.e.va
    public va a() {
        int[] iArrA = ng.a(12);
        gd.a(this.f, iArrA);
        return new hd(iArrA);
    }

    public hd() {
        this.f = ng.a(12);
    }

    public hd(int[] iArr) {
        this.f = iArr;
    }
}
