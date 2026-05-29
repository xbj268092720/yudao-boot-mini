package com.eidlink.idocr.e;

import java.math.BigInteger;

/* compiled from: SecP192K1FieldElement.java */
/* loaded from: classes.dex */
public class jc extends va {
    public static final BigInteger g = hc.j;
    public int[] f;

    public jc(BigInteger bigInteger) {
        if (bigInteger == null || bigInteger.signum() < 0 || bigInteger.compareTo(g) >= 0) {
            throw new IllegalArgumentException("x value invalid for SecP192K1FieldElement");
        }
        this.f = ic.a(bigInteger);
    }

    @Override // com.eidlink.idocr.e.va
    public va a(va vaVar) {
        int[] iArrA = fg.a();
        ic.a(this.f, ((jc) vaVar).f, iArrA);
        return new jc(iArrA);
    }

    @Override // com.eidlink.idocr.e.va
    public va b(va vaVar) {
        int[] iArrA = fg.a();
        cg.a(ic.a, ((jc) vaVar).f, iArrA);
        ic.b(iArrA, this.f, iArrA);
        return new jc(iArrA);
    }

    @Override // com.eidlink.idocr.e.va
    public va c(va vaVar) {
        int[] iArrA = fg.a();
        ic.b(this.f, ((jc) vaVar).f, iArrA);
        return new jc(iArrA);
    }

    @Override // com.eidlink.idocr.e.va
    public int d() {
        return g.bitLength();
    }

    @Override // com.eidlink.idocr.e.va
    public va e() {
        int[] iArrA = fg.a();
        cg.a(ic.a, this.f, iArrA);
        return new jc(iArrA);
    }

    public boolean equals(Object obj) {
        if (obj == this) {
            return true;
        }
        if (obj instanceof jc) {
            return fg.a(this.f, ((jc) obj).f);
        }
        return false;
    }

    @Override // com.eidlink.idocr.e.va
    public boolean f() {
        return fg.a(this.f);
    }

    @Override // com.eidlink.idocr.e.va
    public boolean g() {
        return fg.b(this.f);
    }

    @Override // com.eidlink.idocr.e.va
    public va h() {
        int[] iArrA = fg.a();
        ic.b(this.f, iArrA);
        return new jc(iArrA);
    }

    public int hashCode() {
        return g.hashCode() ^ fk.b(this.f, 0, 6);
    }

    @Override // com.eidlink.idocr.e.va
    public va i() {
        int[] iArr = this.f;
        if (fg.b(iArr) || fg.a(iArr)) {
            return this;
        }
        int[] iArrA = fg.a();
        ic.d(iArr, iArrA);
        ic.b(iArrA, iArr, iArrA);
        int[] iArrA2 = fg.a();
        ic.d(iArrA, iArrA2);
        ic.b(iArrA2, iArr, iArrA2);
        int[] iArrA3 = fg.a();
        ic.a(iArrA2, 3, iArrA3);
        ic.b(iArrA3, iArrA2, iArrA3);
        ic.a(iArrA3, 2, iArrA3);
        ic.b(iArrA3, iArrA, iArrA3);
        ic.a(iArrA3, 8, iArrA);
        ic.b(iArrA, iArrA3, iArrA);
        ic.a(iArrA, 3, iArrA3);
        ic.b(iArrA3, iArrA2, iArrA3);
        int[] iArrA4 = fg.a();
        ic.a(iArrA3, 16, iArrA4);
        ic.b(iArrA4, iArrA, iArrA4);
        ic.a(iArrA4, 35, iArrA);
        ic.b(iArrA, iArrA4, iArrA);
        ic.a(iArrA, 70, iArrA4);
        ic.b(iArrA4, iArrA, iArrA4);
        ic.a(iArrA4, 19, iArrA);
        ic.b(iArrA, iArrA3, iArrA);
        ic.a(iArrA, 20, iArrA);
        ic.b(iArrA, iArrA3, iArrA);
        ic.a(iArrA, 4, iArrA);
        ic.b(iArrA, iArrA2, iArrA);
        ic.a(iArrA, 6, iArrA);
        ic.b(iArrA, iArrA2, iArrA);
        ic.d(iArrA, iArrA);
        ic.d(iArrA, iArrA2);
        if (fg.a(iArr, iArrA2)) {
            return new jc(iArrA);
        }
        return null;
    }

    @Override // com.eidlink.idocr.e.va
    public va j() {
        int[] iArrA = fg.a();
        ic.d(this.f, iArrA);
        return new jc(iArrA);
    }

    @Override // com.eidlink.idocr.e.va
    public boolean k() {
        return fg.a(this.f, 0) == 1;
    }

    @Override // com.eidlink.idocr.e.va
    public BigInteger l() {
        return fg.c(this.f);
    }

    @Override // com.eidlink.idocr.e.va
    public va d(va vaVar) {
        int[] iArrA = fg.a();
        ic.d(this.f, ((jc) vaVar).f, iArrA);
        return new jc(iArrA);
    }

    @Override // com.eidlink.idocr.e.va
    public va a() {
        int[] iArrA = fg.a();
        ic.a(this.f, iArrA);
        return new jc(iArrA);
    }

    public jc() {
        this.f = fg.a();
    }

    public jc(int[] iArr) {
        this.f = iArr;
    }
}
