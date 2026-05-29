package com.eidlink.idocr.e;

import java.math.BigInteger;

/* compiled from: SecP160R2FieldElement.java */
/* loaded from: classes.dex */
public class fc extends va {
    public static final BigInteger g = dc.j;
    public int[] f;

    public fc(BigInteger bigInteger) {
        if (bigInteger == null || bigInteger.signum() < 0 || bigInteger.compareTo(g) >= 0) {
            throw new IllegalArgumentException("x value invalid for SecP160R2FieldElement");
        }
        this.f = ec.a(bigInteger);
    }

    @Override // com.eidlink.idocr.e.va
    public va a(va vaVar) {
        int[] iArrA = eg.a();
        ec.a(this.f, ((fc) vaVar).f, iArrA);
        return new fc(iArrA);
    }

    @Override // com.eidlink.idocr.e.va
    public va b(va vaVar) {
        int[] iArrA = eg.a();
        cg.a(ec.a, ((fc) vaVar).f, iArrA);
        ec.b(iArrA, this.f, iArrA);
        return new fc(iArrA);
    }

    @Override // com.eidlink.idocr.e.va
    public va c(va vaVar) {
        int[] iArrA = eg.a();
        ec.b(this.f, ((fc) vaVar).f, iArrA);
        return new fc(iArrA);
    }

    @Override // com.eidlink.idocr.e.va
    public int d() {
        return g.bitLength();
    }

    @Override // com.eidlink.idocr.e.va
    public va e() {
        int[] iArrA = eg.a();
        cg.a(ec.a, this.f, iArrA);
        return new fc(iArrA);
    }

    public boolean equals(Object obj) {
        if (obj == this) {
            return true;
        }
        if (obj instanceof fc) {
            return eg.a(this.f, ((fc) obj).f);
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
        ec.b(this.f, iArrA);
        return new fc(iArrA);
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
        ec.d(iArr, iArrA);
        ec.b(iArrA, iArr, iArrA);
        int[] iArrA2 = eg.a();
        ec.d(iArrA, iArrA2);
        ec.b(iArrA2, iArr, iArrA2);
        int[] iArrA3 = eg.a();
        ec.d(iArrA2, iArrA3);
        ec.b(iArrA3, iArr, iArrA3);
        int[] iArrA4 = eg.a();
        ec.a(iArrA3, 3, iArrA4);
        ec.b(iArrA4, iArrA2, iArrA4);
        ec.a(iArrA4, 7, iArrA3);
        ec.b(iArrA3, iArrA4, iArrA3);
        ec.a(iArrA3, 3, iArrA4);
        ec.b(iArrA4, iArrA2, iArrA4);
        int[] iArrA5 = eg.a();
        ec.a(iArrA4, 14, iArrA5);
        ec.b(iArrA5, iArrA3, iArrA5);
        ec.a(iArrA5, 31, iArrA3);
        ec.b(iArrA3, iArrA5, iArrA3);
        ec.a(iArrA3, 62, iArrA5);
        ec.b(iArrA5, iArrA3, iArrA5);
        ec.a(iArrA5, 3, iArrA3);
        ec.b(iArrA3, iArrA2, iArrA3);
        ec.a(iArrA3, 18, iArrA3);
        ec.b(iArrA3, iArrA4, iArrA3);
        ec.a(iArrA3, 2, iArrA3);
        ec.b(iArrA3, iArr, iArrA3);
        ec.a(iArrA3, 3, iArrA3);
        ec.b(iArrA3, iArrA, iArrA3);
        ec.a(iArrA3, 6, iArrA3);
        ec.b(iArrA3, iArrA2, iArrA3);
        ec.a(iArrA3, 2, iArrA3);
        ec.b(iArrA3, iArr, iArrA3);
        ec.d(iArrA3, iArrA);
        if (eg.a(iArr, iArrA)) {
            return new fc(iArrA3);
        }
        return null;
    }

    @Override // com.eidlink.idocr.e.va
    public va j() {
        int[] iArrA = eg.a();
        ec.d(this.f, iArrA);
        return new fc(iArrA);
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
        ec.d(this.f, ((fc) vaVar).f, iArrA);
        return new fc(iArrA);
    }

    @Override // com.eidlink.idocr.e.va
    public va a() {
        int[] iArrA = eg.a();
        ec.a(this.f, iArrA);
        return new fc(iArrA);
    }

    public fc() {
        this.f = eg.a();
    }

    public fc(int[] iArr) {
        this.f = iArr;
    }
}
