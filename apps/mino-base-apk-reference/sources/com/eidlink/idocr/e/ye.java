package com.eidlink.idocr.e;

import java.math.BigInteger;

/* compiled from: SecT283FieldElement.java */
/* loaded from: classes.dex */
public class ye extends va {
    public long[] f;

    public ye(BigInteger bigInteger) {
        if (bigInteger == null || bigInteger.signum() < 0 || bigInteger.bitLength() > 283) {
            throw new IllegalArgumentException("x value invalid for SecT283FieldElement");
        }
        this.f = xe.a(bigInteger);
    }

    @Override // com.eidlink.idocr.e.va
    public va a(va vaVar) {
        long[] jArrA = ig.a();
        xe.a(this.f, ((ye) vaVar).f, jArrA);
        return new ye(jArrA);
    }

    @Override // com.eidlink.idocr.e.va
    public va b(va vaVar, va vaVar2, va vaVar3) {
        long[] jArr = this.f;
        long[] jArr2 = ((ye) vaVar).f;
        long[] jArr3 = ((ye) vaVar2).f;
        long[] jArr4 = ((ye) vaVar3).f;
        long[] jArrB = ng.b(9);
        xe.e(jArr, jArr2, jArrB);
        xe.e(jArr3, jArr4, jArrB);
        long[] jArrA = ig.a();
        xe.e(jArrB, jArrA);
        return new ye(jArrA);
    }

    @Override // com.eidlink.idocr.e.va
    public va c(va vaVar) {
        long[] jArrA = ig.a();
        xe.d(this.f, ((ye) vaVar).f, jArrA);
        return new ye(jArrA);
    }

    @Override // com.eidlink.idocr.e.va
    public int d() {
        return 283;
    }

    @Override // com.eidlink.idocr.e.va
    public va d(va vaVar) {
        return a(vaVar);
    }

    @Override // com.eidlink.idocr.e.va
    public va e() {
        long[] jArrA = ig.a();
        xe.d(this.f, jArrA);
        return new ye(jArrA);
    }

    public boolean equals(Object obj) {
        if (obj == this) {
            return true;
        }
        if (obj instanceof ye) {
            return ig.a(this.f, ((ye) obj).f);
        }
        return false;
    }

    @Override // com.eidlink.idocr.e.va
    public boolean f() {
        return ig.a(this.f);
    }

    @Override // com.eidlink.idocr.e.va
    public boolean g() {
        return ig.b(this.f);
    }

    @Override // com.eidlink.idocr.e.va
    public va h() {
        return this;
    }

    public int hashCode() {
        return fk.a(this.f, 0, 5) ^ 2831275;
    }

    @Override // com.eidlink.idocr.e.va
    public va i() {
        long[] jArrA = ig.a();
        xe.f(this.f, jArrA);
        return new ye(jArrA);
    }

    @Override // com.eidlink.idocr.e.va
    public va j() {
        long[] jArrA = ig.a();
        xe.g(this.f, jArrA);
        return new ye(jArrA);
    }

    @Override // com.eidlink.idocr.e.va
    public boolean k() {
        return (this.f[0] & 1) != 0;
    }

    @Override // com.eidlink.idocr.e.va
    public BigInteger l() {
        return ig.c(this.f);
    }

    @Override // com.eidlink.idocr.e.va
    public va a() {
        long[] jArrA = ig.a();
        xe.a(this.f, jArrA);
        return new ye(jArrA);
    }

    @Override // com.eidlink.idocr.e.va
    public va a(va vaVar, va vaVar2, va vaVar3) {
        return b(vaVar, vaVar2, vaVar3);
    }

    @Override // com.eidlink.idocr.e.va
    public va a(va vaVar, va vaVar2) {
        long[] jArr = this.f;
        long[] jArr2 = ((ye) vaVar).f;
        long[] jArr3 = ((ye) vaVar2).f;
        long[] jArrB = ng.b(9);
        xe.h(jArr, jArrB);
        xe.e(jArr2, jArr3, jArrB);
        long[] jArrA = ig.a();
        xe.e(jArrB, jArrA);
        return new ye(jArrA);
    }

    public ye() {
        this.f = ig.a();
    }

    public ye(long[] jArr) {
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
        long[] jArrA = ig.a();
        xe.a(this.f, i, jArrA);
        return new ye(jArrA);
    }
}
