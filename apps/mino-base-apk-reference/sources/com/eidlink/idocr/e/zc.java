package com.eidlink.idocr.e;

import java.math.BigInteger;

/* compiled from: SecP256K1FieldElement.java */
/* loaded from: classes.dex */
public class zc extends va {
    public static final BigInteger g = xc.j;
    public int[] f;

    public zc(BigInteger bigInteger) {
        if (bigInteger == null || bigInteger.signum() < 0 || bigInteger.compareTo(g) >= 0) {
            throw new IllegalArgumentException("x value invalid for SecP256K1FieldElement");
        }
        this.f = yc.a(bigInteger);
    }

    @Override // com.eidlink.idocr.e.va
    public va a(va vaVar) {
        int[] iArrA = hg.a();
        yc.a(this.f, ((zc) vaVar).f, iArrA);
        return new zc(iArrA);
    }

    @Override // com.eidlink.idocr.e.va
    public va b(va vaVar) {
        int[] iArrA = hg.a();
        cg.a(yc.a, ((zc) vaVar).f, iArrA);
        yc.b(iArrA, this.f, iArrA);
        return new zc(iArrA);
    }

    @Override // com.eidlink.idocr.e.va
    public va c(va vaVar) {
        int[] iArrA = hg.a();
        yc.b(this.f, ((zc) vaVar).f, iArrA);
        return new zc(iArrA);
    }

    @Override // com.eidlink.idocr.e.va
    public int d() {
        return g.bitLength();
    }

    @Override // com.eidlink.idocr.e.va
    public va e() {
        int[] iArrA = hg.a();
        cg.a(yc.a, this.f, iArrA);
        return new zc(iArrA);
    }

    public boolean equals(Object obj) {
        if (obj == this) {
            return true;
        }
        if (obj instanceof zc) {
            return hg.b(this.f, ((zc) obj).f);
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
        yc.b(this.f, iArrA);
        return new zc(iArrA);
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
        yc.d(iArr, iArrA);
        yc.b(iArrA, iArr, iArrA);
        int[] iArrA2 = hg.a();
        yc.d(iArrA, iArrA2);
        yc.b(iArrA2, iArr, iArrA2);
        int[] iArrA3 = hg.a();
        yc.a(iArrA2, 3, iArrA3);
        yc.b(iArrA3, iArrA2, iArrA3);
        yc.a(iArrA3, 3, iArrA3);
        yc.b(iArrA3, iArrA2, iArrA3);
        yc.a(iArrA3, 2, iArrA3);
        yc.b(iArrA3, iArrA, iArrA3);
        int[] iArrA4 = hg.a();
        yc.a(iArrA3, 11, iArrA4);
        yc.b(iArrA4, iArrA3, iArrA4);
        yc.a(iArrA4, 22, iArrA3);
        yc.b(iArrA3, iArrA4, iArrA3);
        int[] iArrA5 = hg.a();
        yc.a(iArrA3, 44, iArrA5);
        yc.b(iArrA5, iArrA3, iArrA5);
        int[] iArrA6 = hg.a();
        yc.a(iArrA5, 88, iArrA6);
        yc.b(iArrA6, iArrA5, iArrA6);
        yc.a(iArrA6, 44, iArrA5);
        yc.b(iArrA5, iArrA3, iArrA5);
        yc.a(iArrA5, 3, iArrA3);
        yc.b(iArrA3, iArrA2, iArrA3);
        yc.a(iArrA3, 23, iArrA3);
        yc.b(iArrA3, iArrA4, iArrA3);
        yc.a(iArrA3, 6, iArrA3);
        yc.b(iArrA3, iArrA, iArrA3);
        yc.a(iArrA3, 2, iArrA3);
        yc.d(iArrA3, iArrA);
        if (hg.b(iArr, iArrA)) {
            return new zc(iArrA3);
        }
        return null;
    }

    @Override // com.eidlink.idocr.e.va
    public va j() {
        int[] iArrA = hg.a();
        yc.d(this.f, iArrA);
        return new zc(iArrA);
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
        yc.d(this.f, ((zc) vaVar).f, iArrA);
        return new zc(iArrA);
    }

    @Override // com.eidlink.idocr.e.va
    public va a() {
        int[] iArrA = hg.a();
        yc.a(this.f, iArrA);
        return new zc(iArrA);
    }

    public zc() {
        this.f = hg.a();
    }

    public zc(int[] iArr) {
        this.f = iArr;
    }
}
