package com.eidlink.idocr.e;

import java.math.BigInteger;

/* compiled from: SecT239FieldElement.java */
/* loaded from: classes.dex */
public class ue extends va {
    public long[] f;

    public ue(BigInteger bigInteger) {
        if (bigInteger == null || bigInteger.signum() < 0 || bigInteger.bitLength() > 239) {
            throw new IllegalArgumentException("x value invalid for SecT239FieldElement");
        }
        this.f = te.a(bigInteger);
    }

    @Override // com.eidlink.idocr.e.va
    public va a(va vaVar) {
        long[] jArrB = hg.b();
        te.a(this.f, ((ue) vaVar).f, jArrB);
        return new ue(jArrB);
    }

    @Override // com.eidlink.idocr.e.va
    public va b(va vaVar, va vaVar2, va vaVar3) {
        long[] jArr = this.f;
        long[] jArr2 = ((ue) vaVar).f;
        long[] jArr3 = ((ue) vaVar2).f;
        long[] jArr4 = ((ue) vaVar3).f;
        long[] jArrD = hg.d();
        te.e(jArr, jArr2, jArrD);
        te.e(jArr3, jArr4, jArrD);
        long[] jArrB = hg.b();
        te.e(jArrD, jArrB);
        return new ue(jArrB);
    }

    @Override // com.eidlink.idocr.e.va
    public va c(va vaVar) {
        long[] jArrB = hg.b();
        te.d(this.f, ((ue) vaVar).f, jArrB);
        return new ue(jArrB);
    }

    @Override // com.eidlink.idocr.e.va
    public int d() {
        return 239;
    }

    @Override // com.eidlink.idocr.e.va
    public va d(va vaVar) {
        return a(vaVar);
    }

    @Override // com.eidlink.idocr.e.va
    public va e() {
        long[] jArrB = hg.b();
        te.d(this.f, jArrB);
        return new ue(jArrB);
    }

    public boolean equals(Object obj) {
        if (obj == this) {
            return true;
        }
        if (obj instanceof ue) {
            return hg.a(this.f, ((ue) obj).f);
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
        return fk.a(this.f, 0, 4) ^ 23900158;
    }

    @Override // com.eidlink.idocr.e.va
    public va i() {
        long[] jArrB = hg.b();
        te.f(this.f, jArrB);
        return new ue(jArrB);
    }

    @Override // com.eidlink.idocr.e.va
    public va j() {
        long[] jArrB = hg.b();
        te.g(this.f, jArrB);
        return new ue(jArrB);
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
        te.a(this.f, jArrB);
        return new ue(jArrB);
    }

    @Override // com.eidlink.idocr.e.va
    public va a(va vaVar, va vaVar2, va vaVar3) {
        return b(vaVar, vaVar2, vaVar3);
    }

    @Override // com.eidlink.idocr.e.va
    public va a(va vaVar, va vaVar2) {
        long[] jArr = this.f;
        long[] jArr2 = ((ue) vaVar).f;
        long[] jArr3 = ((ue) vaVar2).f;
        long[] jArrD = hg.d();
        te.h(jArr, jArrD);
        te.e(jArr2, jArr3, jArrD);
        long[] jArrB = hg.b();
        te.e(jArrD, jArrB);
        return new ue(jArrB);
    }

    public ue() {
        this.f = hg.b();
    }

    public ue(long[] jArr) {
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
        te.a(this.f, i, jArrB);
        return new ue(jArrB);
    }
}
