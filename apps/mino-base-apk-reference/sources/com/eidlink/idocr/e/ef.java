package com.eidlink.idocr.e;

import java.math.BigInteger;

/* compiled from: SecT409FieldElement.java */
/* loaded from: classes.dex */
public class ef extends va {
    public long[] f;

    public ef(BigInteger bigInteger) {
        if (bigInteger == null || bigInteger.signum() < 0 || bigInteger.bitLength() > 409) {
            throw new IllegalArgumentException("x value invalid for SecT409FieldElement");
        }
        this.f = df.a(bigInteger);
    }

    @Override // com.eidlink.idocr.e.va
    public va a(va vaVar) {
        long[] jArrA = kg.a();
        df.a(this.f, ((ef) vaVar).f, jArrA);
        return new ef(jArrA);
    }

    @Override // com.eidlink.idocr.e.va
    public va b(va vaVar, va vaVar2, va vaVar3) {
        long[] jArr = this.f;
        long[] jArr2 = ((ef) vaVar).f;
        long[] jArr3 = ((ef) vaVar2).f;
        long[] jArr4 = ((ef) vaVar3).f;
        long[] jArrB = ng.b(13);
        df.e(jArr, jArr2, jArrB);
        df.e(jArr3, jArr4, jArrB);
        long[] jArrA = kg.a();
        df.e(jArrB, jArrA);
        return new ef(jArrA);
    }

    @Override // com.eidlink.idocr.e.va
    public va c(va vaVar) {
        long[] jArrA = kg.a();
        df.d(this.f, ((ef) vaVar).f, jArrA);
        return new ef(jArrA);
    }

    @Override // com.eidlink.idocr.e.va
    public int d() {
        return 409;
    }

    @Override // com.eidlink.idocr.e.va
    public va d(va vaVar) {
        return a(vaVar);
    }

    @Override // com.eidlink.idocr.e.va
    public va e() {
        long[] jArrA = kg.a();
        df.d(this.f, jArrA);
        return new ef(jArrA);
    }

    public boolean equals(Object obj) {
        if (obj == this) {
            return true;
        }
        if (obj instanceof ef) {
            return kg.a(this.f, ((ef) obj).f);
        }
        return false;
    }

    @Override // com.eidlink.idocr.e.va
    public boolean f() {
        return kg.a(this.f);
    }

    @Override // com.eidlink.idocr.e.va
    public boolean g() {
        return kg.b(this.f);
    }

    @Override // com.eidlink.idocr.e.va
    public va h() {
        return this;
    }

    public int hashCode() {
        return fk.a(this.f, 0, 7) ^ 4090087;
    }

    @Override // com.eidlink.idocr.e.va
    public va i() {
        long[] jArrA = kg.a();
        df.f(this.f, jArrA);
        return new ef(jArrA);
    }

    @Override // com.eidlink.idocr.e.va
    public va j() {
        long[] jArrA = kg.a();
        df.g(this.f, jArrA);
        return new ef(jArrA);
    }

    @Override // com.eidlink.idocr.e.va
    public boolean k() {
        return (this.f[0] & 1) != 0;
    }

    @Override // com.eidlink.idocr.e.va
    public BigInteger l() {
        return kg.c(this.f);
    }

    @Override // com.eidlink.idocr.e.va
    public va a() {
        long[] jArrA = kg.a();
        df.a(this.f, jArrA);
        return new ef(jArrA);
    }

    @Override // com.eidlink.idocr.e.va
    public va a(va vaVar, va vaVar2, va vaVar3) {
        return b(vaVar, vaVar2, vaVar3);
    }

    @Override // com.eidlink.idocr.e.va
    public va a(va vaVar, va vaVar2) {
        long[] jArr = this.f;
        long[] jArr2 = ((ef) vaVar).f;
        long[] jArr3 = ((ef) vaVar2).f;
        long[] jArrB = ng.b(13);
        df.h(jArr, jArrB);
        df.e(jArr2, jArr3, jArrB);
        long[] jArrA = kg.a();
        df.e(jArrB, jArrA);
        return new ef(jArrA);
    }

    public ef() {
        this.f = kg.a();
    }

    public ef(long[] jArr) {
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
        long[] jArrA = kg.a();
        df.a(this.f, i, jArrA);
        return new ef(jArrA);
    }
}
