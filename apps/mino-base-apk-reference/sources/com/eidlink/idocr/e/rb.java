package com.eidlink.idocr.e;

import java.math.BigInteger;

/* compiled from: SM2P256V1FieldElement.java */
/* loaded from: classes.dex */
public class rb extends va {
    public static final BigInteger g = pb.j;
    public int[] f;

    public rb(BigInteger bigInteger) {
        if (bigInteger == null || bigInteger.signum() < 0 || bigInteger.compareTo(g) >= 0) {
            throw new IllegalArgumentException("x value invalid for SM2P256V1FieldElement");
        }
        this.f = qb.a(bigInteger);
    }

    @Override // com.eidlink.idocr.e.va
    public va a(va vaVar) {
        int[] iArrA = hg.a();
        qb.a(this.f, ((rb) vaVar).f, iArrA);
        return new rb(iArrA);
    }

    @Override // com.eidlink.idocr.e.va
    public va b(va vaVar) {
        int[] iArrA = hg.a();
        cg.a(qb.a, ((rb) vaVar).f, iArrA);
        qb.b(iArrA, this.f, iArrA);
        return new rb(iArrA);
    }

    @Override // com.eidlink.idocr.e.va
    public va c(va vaVar) {
        int[] iArrA = hg.a();
        qb.b(this.f, ((rb) vaVar).f, iArrA);
        return new rb(iArrA);
    }

    @Override // com.eidlink.idocr.e.va
    public int d() {
        return g.bitLength();
    }

    @Override // com.eidlink.idocr.e.va
    public va e() {
        int[] iArrA = hg.a();
        cg.a(qb.a, this.f, iArrA);
        return new rb(iArrA);
    }

    public boolean equals(Object obj) {
        if (obj == this) {
            return true;
        }
        if (obj instanceof rb) {
            return hg.b(this.f, ((rb) obj).f);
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
        qb.b(this.f, iArrA);
        return new rb(iArrA);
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
        qb.d(iArr, iArrA);
        qb.b(iArrA, iArr, iArrA);
        int[] iArrA2 = hg.a();
        qb.a(iArrA, 2, iArrA2);
        qb.b(iArrA2, iArrA, iArrA2);
        int[] iArrA3 = hg.a();
        qb.a(iArrA2, 2, iArrA3);
        qb.b(iArrA3, iArrA, iArrA3);
        qb.a(iArrA3, 6, iArrA);
        qb.b(iArrA, iArrA3, iArrA);
        int[] iArrA4 = hg.a();
        qb.a(iArrA, 12, iArrA4);
        qb.b(iArrA4, iArrA, iArrA4);
        qb.a(iArrA4, 6, iArrA);
        qb.b(iArrA, iArrA3, iArrA);
        qb.d(iArrA, iArrA3);
        qb.b(iArrA3, iArr, iArrA3);
        qb.a(iArrA3, 31, iArrA4);
        qb.b(iArrA4, iArrA3, iArrA);
        qb.a(iArrA4, 32, iArrA4);
        qb.b(iArrA4, iArrA, iArrA4);
        qb.a(iArrA4, 62, iArrA4);
        qb.b(iArrA4, iArrA, iArrA4);
        qb.a(iArrA4, 4, iArrA4);
        qb.b(iArrA4, iArrA2, iArrA4);
        qb.a(iArrA4, 32, iArrA4);
        qb.b(iArrA4, iArr, iArrA4);
        qb.a(iArrA4, 62, iArrA4);
        qb.d(iArrA4, iArrA2);
        if (hg.b(iArr, iArrA2)) {
            return new rb(iArrA4);
        }
        return null;
    }

    @Override // com.eidlink.idocr.e.va
    public va j() {
        int[] iArrA = hg.a();
        qb.d(this.f, iArrA);
        return new rb(iArrA);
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
        qb.d(this.f, ((rb) vaVar).f, iArrA);
        return new rb(iArrA);
    }

    @Override // com.eidlink.idocr.e.va
    public va a() {
        int[] iArrA = hg.a();
        qb.a(this.f, iArrA);
        return new rb(iArrA);
    }

    public rb() {
        this.f = hg.a();
    }

    public rb(int[] iArr) {
        this.f = iArr;
    }
}
