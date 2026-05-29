package com.eidlink.idocr.e;

import java.math.BigInteger;

/* compiled from: SecT113FieldElement.java */
/* loaded from: classes.dex */
public class od extends va {
    public long[] f;

    public od(BigInteger bigInteger) {
        if (bigInteger == null || bigInteger.signum() < 0 || bigInteger.bitLength() > 113) {
            throw new IllegalArgumentException("x value invalid for SecT113FieldElement");
        }
        this.f = nd.a(bigInteger);
    }

    @Override // com.eidlink.idocr.e.va
    public va a(va vaVar) {
        long[] jArrB = dg.b();
        nd.a(this.f, ((od) vaVar).f, jArrB);
        return new od(jArrB);
    }

    @Override // com.eidlink.idocr.e.va
    public va b(va vaVar, va vaVar2, va vaVar3) {
        long[] jArr = this.f;
        long[] jArr2 = ((od) vaVar).f;
        long[] jArr3 = ((od) vaVar2).f;
        long[] jArr4 = ((od) vaVar3).f;
        long[] jArrD = dg.d();
        nd.e(jArr, jArr2, jArrD);
        nd.e(jArr3, jArr4, jArrD);
        long[] jArrB = dg.b();
        nd.d(jArrD, jArrB);
        return new od(jArrB);
    }

    @Override // com.eidlink.idocr.e.va
    public va c(va vaVar) {
        long[] jArrB = dg.b();
        nd.d(this.f, ((od) vaVar).f, jArrB);
        return new od(jArrB);
    }

    @Override // com.eidlink.idocr.e.va
    public int d() {
        return 113;
    }

    @Override // com.eidlink.idocr.e.va
    public va d(va vaVar) {
        return a(vaVar);
    }

    @Override // com.eidlink.idocr.e.va
    public va e() {
        long[] jArrB = dg.b();
        nd.c(this.f, jArrB);
        return new od(jArrB);
    }

    public boolean equals(Object obj) {
        if (obj == this) {
            return true;
        }
        if (obj instanceof od) {
            return dg.a(this.f, ((od) obj).f);
        }
        return false;
    }

    @Override // com.eidlink.idocr.e.va
    public boolean f() {
        return dg.a(this.f);
    }

    @Override // com.eidlink.idocr.e.va
    public boolean g() {
        return dg.b(this.f);
    }

    @Override // com.eidlink.idocr.e.va
    public va h() {
        return this;
    }

    public int hashCode() {
        return fk.a(this.f, 0, 2) ^ 113009;
    }

    @Override // com.eidlink.idocr.e.va
    public va i() {
        long[] jArrB = dg.b();
        nd.e(this.f, jArrB);
        return new od(jArrB);
    }

    @Override // com.eidlink.idocr.e.va
    public va j() {
        long[] jArrB = dg.b();
        nd.f(this.f, jArrB);
        return new od(jArrB);
    }

    @Override // com.eidlink.idocr.e.va
    public boolean k() {
        return (this.f[0] & 1) != 0;
    }

    @Override // com.eidlink.idocr.e.va
    public BigInteger l() {
        return dg.c(this.f);
    }

    @Override // com.eidlink.idocr.e.va
    public va a() {
        long[] jArrB = dg.b();
        nd.a(this.f, jArrB);
        return new od(jArrB);
    }

    @Override // com.eidlink.idocr.e.va
    public va a(va vaVar, va vaVar2, va vaVar3) {
        return b(vaVar, vaVar2, vaVar3);
    }

    @Override // com.eidlink.idocr.e.va
    public va a(va vaVar, va vaVar2) {
        long[] jArr = this.f;
        long[] jArr2 = ((od) vaVar).f;
        long[] jArr3 = ((od) vaVar2).f;
        long[] jArrD = dg.d();
        nd.g(jArr, jArrD);
        nd.e(jArr2, jArr3, jArrD);
        long[] jArrB = dg.b();
        nd.d(jArrD, jArrB);
        return new od(jArrB);
    }

    public od() {
        this.f = dg.b();
    }

    public od(long[] jArr) {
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
        long[] jArrB = dg.b();
        nd.a(this.f, i, jArrB);
        return new od(jArrB);
    }
}
