package com.eidlink.idocr.e;

import java.math.BigInteger;

/* compiled from: SecT131FieldElement.java */
/* loaded from: classes.dex */
public class ud extends va {
    public long[] f;

    public ud(BigInteger bigInteger) {
        if (bigInteger == null || bigInteger.signum() < 0 || bigInteger.bitLength() > 131) {
            throw new IllegalArgumentException("x value invalid for SecT131FieldElement");
        }
        this.f = td.a(bigInteger);
    }

    @Override // com.eidlink.idocr.e.va
    public va a(va vaVar) {
        long[] jArrB = fg.b();
        td.a(this.f, ((ud) vaVar).f, jArrB);
        return new ud(jArrB);
    }

    @Override // com.eidlink.idocr.e.va
    public va b(va vaVar, va vaVar2, va vaVar3) {
        long[] jArr = this.f;
        long[] jArr2 = ((ud) vaVar).f;
        long[] jArr3 = ((ud) vaVar2).f;
        long[] jArr4 = ((ud) vaVar3).f;
        long[] jArrB = ng.b(5);
        td.e(jArr, jArr2, jArrB);
        td.e(jArr3, jArr4, jArrB);
        long[] jArrB2 = fg.b();
        td.d(jArrB, jArrB2);
        return new ud(jArrB2);
    }

    @Override // com.eidlink.idocr.e.va
    public va c(va vaVar) {
        long[] jArrB = fg.b();
        td.d(this.f, ((ud) vaVar).f, jArrB);
        return new ud(jArrB);
    }

    @Override // com.eidlink.idocr.e.va
    public int d() {
        return 131;
    }

    @Override // com.eidlink.idocr.e.va
    public va d(va vaVar) {
        return a(vaVar);
    }

    @Override // com.eidlink.idocr.e.va
    public va e() {
        long[] jArrB = fg.b();
        td.c(this.f, jArrB);
        return new ud(jArrB);
    }

    public boolean equals(Object obj) {
        if (obj == this) {
            return true;
        }
        if (obj instanceof ud) {
            return fg.a(this.f, ((ud) obj).f);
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
        return this;
    }

    public int hashCode() {
        return fk.a(this.f, 0, 3) ^ 131832;
    }

    @Override // com.eidlink.idocr.e.va
    public va i() {
        long[] jArrB = fg.b();
        td.e(this.f, jArrB);
        return new ud(jArrB);
    }

    @Override // com.eidlink.idocr.e.va
    public va j() {
        long[] jArrB = fg.b();
        td.f(this.f, jArrB);
        return new ud(jArrB);
    }

    @Override // com.eidlink.idocr.e.va
    public boolean k() {
        return (this.f[0] & 1) != 0;
    }

    @Override // com.eidlink.idocr.e.va
    public BigInteger l() {
        return fg.c(this.f);
    }

    @Override // com.eidlink.idocr.e.va
    public va a() {
        long[] jArrB = fg.b();
        td.a(this.f, jArrB);
        return new ud(jArrB);
    }

    @Override // com.eidlink.idocr.e.va
    public va a(va vaVar, va vaVar2, va vaVar3) {
        return b(vaVar, vaVar2, vaVar3);
    }

    @Override // com.eidlink.idocr.e.va
    public va a(va vaVar, va vaVar2) {
        long[] jArr = this.f;
        long[] jArr2 = ((ud) vaVar).f;
        long[] jArr3 = ((ud) vaVar2).f;
        long[] jArrB = ng.b(5);
        td.g(jArr, jArrB);
        td.e(jArr2, jArr3, jArrB);
        long[] jArrB2 = fg.b();
        td.d(jArrB, jArrB2);
        return new ud(jArrB2);
    }

    public ud() {
        this.f = fg.b();
    }

    public ud(long[] jArr) {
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
        long[] jArrB = fg.b();
        td.a(this.f, i, jArrB);
        return new ud(jArrB);
    }
}
