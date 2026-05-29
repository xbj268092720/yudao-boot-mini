package com.eidlink.idocr.e;

import java.math.BigInteger;

/* compiled from: SecT233FieldElement.java */
/* loaded from: classes.dex */
public class oe extends va {
    public long[] f;

    public oe(BigInteger bigInteger) {
        if (bigInteger == null || bigInteger.signum() < 0 || bigInteger.bitLength() > 233) {
            throw new IllegalArgumentException("x value invalid for SecT233FieldElement");
        }
        this.f = ne.a(bigInteger);
    }

    @Override // com.eidlink.idocr.e.va
    public va a(va vaVar) {
        long[] jArrB = hg.b();
        ne.a(this.f, ((oe) vaVar).f, jArrB);
        return new oe(jArrB);
    }

    @Override // com.eidlink.idocr.e.va
    public va b(va vaVar, va vaVar2, va vaVar3) {
        long[] jArr = this.f;
        long[] jArr2 = ((oe) vaVar).f;
        long[] jArr3 = ((oe) vaVar2).f;
        long[] jArr4 = ((oe) vaVar3).f;
        long[] jArrD = hg.d();
        ne.e(jArr, jArr2, jArrD);
        ne.e(jArr3, jArr4, jArrD);
        long[] jArrB = hg.b();
        ne.e(jArrD, jArrB);
        return new oe(jArrB);
    }

    @Override // com.eidlink.idocr.e.va
    public va c(va vaVar) {
        long[] jArrB = hg.b();
        ne.d(this.f, ((oe) vaVar).f, jArrB);
        return new oe(jArrB);
    }

    @Override // com.eidlink.idocr.e.va
    public int d() {
        return 233;
    }

    @Override // com.eidlink.idocr.e.va
    public va d(va vaVar) {
        return a(vaVar);
    }

    @Override // com.eidlink.idocr.e.va
    public va e() {
        long[] jArrB = hg.b();
        ne.d(this.f, jArrB);
        return new oe(jArrB);
    }

    public boolean equals(Object obj) {
        if (obj == this) {
            return true;
        }
        if (obj instanceof oe) {
            return hg.a(this.f, ((oe) obj).f);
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
        return this;
    }

    public int hashCode() {
        return fk.a(this.f, 0, 4) ^ 2330074;
    }

    @Override // com.eidlink.idocr.e.va
    public va i() {
        long[] jArrB = hg.b();
        ne.f(this.f, jArrB);
        return new oe(jArrB);
    }

    @Override // com.eidlink.idocr.e.va
    public va j() {
        long[] jArrB = hg.b();
        ne.g(this.f, jArrB);
        return new oe(jArrB);
    }

    @Override // com.eidlink.idocr.e.va
    public boolean k() {
        return (this.f[0] & 1) != 0;
    }

    @Override // com.eidlink.idocr.e.va
    public BigInteger l() {
        return hg.c(this.f);
    }

    @Override // com.eidlink.idocr.e.va
    public va a() {
        long[] jArrB = hg.b();
        ne.a(this.f, jArrB);
        return new oe(jArrB);
    }

    @Override // com.eidlink.idocr.e.va
    public va a(va vaVar, va vaVar2, va vaVar3) {
        return b(vaVar, vaVar2, vaVar3);
    }

    @Override // com.eidlink.idocr.e.va
    public va a(va vaVar, va vaVar2) {
        long[] jArr = this.f;
        long[] jArr2 = ((oe) vaVar).f;
        long[] jArr3 = ((oe) vaVar2).f;
        long[] jArrD = hg.d();
        ne.h(jArr, jArrD);
        ne.e(jArr2, jArr3, jArrD);
        long[] jArrB = hg.b();
        ne.e(jArrD, jArrB);
        return new oe(jArrB);
    }

    public oe() {
        this.f = hg.b();
    }

    public oe(long[] jArr) {
        this.f = jArr;
    }

    @Override // com.eidlink.idocr.e.va
    public va b(va vaVar) {
        return c(vaVar.e());
    }

    @Override // com.eidlink.idocr.e.va
    public va a(int i) {
        if (i < 1) {
            return this;
        }
        long[] jArrB = hg.b();
        ne.a(this.f, i, jArrB);
        return new oe(jArrB);
    }
}
