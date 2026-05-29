package com.eidlink.idocr.e;

import java.math.BigInteger;

/* compiled from: SecT571FieldElement.java */
/* loaded from: classes.dex */
public class kf extends va {
    public long[] f;

    public kf(BigInteger bigInteger) {
        if (bigInteger == null || bigInteger.signum() < 0 || bigInteger.bitLength() > 571) {
            throw new IllegalArgumentException("x value invalid for SecT571FieldElement");
        }
        this.f = jf.a(bigInteger);
    }

    @Override // com.eidlink.idocr.e.va
    public va a(va vaVar) {
        long[] jArrA = mg.a();
        jf.a(this.f, ((kf) vaVar).f, jArrA);
        return new kf(jArrA);
    }

    @Override // com.eidlink.idocr.e.va
    public va b(va vaVar, va vaVar2, va vaVar3) {
        long[] jArr = this.f;
        long[] jArr2 = ((kf) vaVar).f;
        long[] jArr3 = ((kf) vaVar2).f;
        long[] jArr4 = ((kf) vaVar3).f;
        long[] jArrB = mg.b();
        jf.g(jArr, jArr2, jArrB);
        jf.g(jArr3, jArr4, jArrB);
        long[] jArrA = mg.a();
        jf.d(jArrB, jArrA);
        return new kf(jArrA);
    }

    @Override // com.eidlink.idocr.e.va
    public va c(va vaVar) {
        long[] jArrA = mg.a();
        jf.f(this.f, ((kf) vaVar).f, jArrA);
        return new kf(jArrA);
    }

    @Override // com.eidlink.idocr.e.va
    public int d() {
        return 571;
    }

    @Override // com.eidlink.idocr.e.va
    public va d(va vaVar) {
        return a(vaVar);
    }

    @Override // com.eidlink.idocr.e.va
    public va e() {
        long[] jArrA = mg.a();
        jf.c(this.f, jArrA);
        return new kf(jArrA);
    }

    public boolean equals(Object obj) {
        if (obj == this) {
            return true;
        }
        if (obj instanceof kf) {
            return mg.a(this.f, ((kf) obj).f);
        }
        return false;
    }

    @Override // com.eidlink.idocr.e.va
    public boolean f() {
        return mg.a(this.f);
    }

    @Override // com.eidlink.idocr.e.va
    public boolean g() {
        return mg.b(this.f);
    }

    @Override // com.eidlink.idocr.e.va
    public va h() {
        return this;
    }

    public int hashCode() {
        return fk.a(this.f, 0, 9) ^ 5711052;
    }

    @Override // com.eidlink.idocr.e.va
    public va i() {
        long[] jArrA = mg.a();
        jf.e(this.f, jArrA);
        return new kf(jArrA);
    }

    @Override // com.eidlink.idocr.e.va
    public va j() {
        long[] jArrA = mg.a();
        jf.f(this.f, jArrA);
        return new kf(jArrA);
    }

    @Override // com.eidlink.idocr.e.va
    public boolean k() {
        return (this.f[0] & 1) != 0;
    }

    @Override // com.eidlink.idocr.e.va
    public BigInteger l() {
        return mg.c(this.f);
    }

    @Override // com.eidlink.idocr.e.va
    public va a() {
        long[] jArrA = mg.a();
        jf.a(this.f, jArrA);
        return new kf(jArrA);
    }

    @Override // com.eidlink.idocr.e.va
    public va a(va vaVar, va vaVar2, va vaVar3) {
        return b(vaVar, vaVar2, vaVar3);
    }

    @Override // com.eidlink.idocr.e.va
    public va a(va vaVar, va vaVar2) {
        long[] jArr = this.f;
        long[] jArr2 = ((kf) vaVar).f;
        long[] jArr3 = ((kf) vaVar2).f;
        long[] jArrB = mg.b();
        jf.g(jArr, jArrB);
        jf.g(jArr2, jArr3, jArrB);
        long[] jArrA = mg.a();
        jf.d(jArrB, jArrA);
        return new kf(jArrA);
    }

    public kf() {
        this.f = mg.a();
    }

    public kf(long[] jArr) {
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
        long[] jArrA = mg.a();
        jf.a(this.f, i, jArrA);
        return new kf(jArrA);
    }
}
