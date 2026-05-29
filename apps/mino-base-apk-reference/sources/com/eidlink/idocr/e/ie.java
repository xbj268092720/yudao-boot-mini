package com.eidlink.idocr.e;

import com.alibaba.fastjson.asm.Opcodes;
import java.math.BigInteger;

/* compiled from: SecT193FieldElement.java */
/* loaded from: classes.dex */
public class ie extends va {
    public long[] f;

    public ie(BigInteger bigInteger) {
        if (bigInteger == null || bigInteger.signum() < 0 || bigInteger.bitLength() > 193) {
            throw new IllegalArgumentException("x value invalid for SecT193FieldElement");
        }
        this.f = he.a(bigInteger);
    }

    @Override // com.eidlink.idocr.e.va
    public va a(va vaVar) {
        long[] jArrB = hg.b();
        he.a(this.f, ((ie) vaVar).f, jArrB);
        return new ie(jArrB);
    }

    @Override // com.eidlink.idocr.e.va
    public va b(va vaVar, va vaVar2, va vaVar3) {
        long[] jArr = this.f;
        long[] jArr2 = ((ie) vaVar).f;
        long[] jArr3 = ((ie) vaVar2).f;
        long[] jArr4 = ((ie) vaVar3).f;
        long[] jArrD = hg.d();
        he.e(jArr, jArr2, jArrD);
        he.e(jArr3, jArr4, jArrD);
        long[] jArrB = hg.b();
        he.e(jArrD, jArrB);
        return new ie(jArrB);
    }

    @Override // com.eidlink.idocr.e.va
    public va c(va vaVar) {
        long[] jArrB = hg.b();
        he.d(this.f, ((ie) vaVar).f, jArrB);
        return new ie(jArrB);
    }

    @Override // com.eidlink.idocr.e.va
    public int d() {
        return Opcodes.INSTANCEOF;
    }

    @Override // com.eidlink.idocr.e.va
    public va d(va vaVar) {
        return a(vaVar);
    }

    @Override // com.eidlink.idocr.e.va
    public va e() {
        long[] jArrB = hg.b();
        he.d(this.f, jArrB);
        return new ie(jArrB);
    }

    public boolean equals(Object obj) {
        if (obj == this) {
            return true;
        }
        if (obj instanceof ie) {
            return hg.a(this.f, ((ie) obj).f);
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
        return fk.a(this.f, 0, 4) ^ 1930015;
    }

    @Override // com.eidlink.idocr.e.va
    public va i() {
        long[] jArrB = hg.b();
        he.f(this.f, jArrB);
        return new ie(jArrB);
    }

    @Override // com.eidlink.idocr.e.va
    public va j() {
        long[] jArrB = hg.b();
        he.g(this.f, jArrB);
        return new ie(jArrB);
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
        he.a(this.f, jArrB);
        return new ie(jArrB);
    }

    @Override // com.eidlink.idocr.e.va
    public va a(va vaVar, va vaVar2, va vaVar3) {
        return b(vaVar, vaVar2, vaVar3);
    }

    @Override // com.eidlink.idocr.e.va
    public va a(va vaVar, va vaVar2) {
        long[] jArr = this.f;
        long[] jArr2 = ((ie) vaVar).f;
        long[] jArr3 = ((ie) vaVar2).f;
        long[] jArrD = hg.d();
        he.h(jArr, jArrD);
        he.e(jArr2, jArr3, jArrD);
        long[] jArrB = hg.b();
        he.e(jArrD, jArrB);
        return new ie(jArrB);
    }

    public ie() {
        this.f = hg.b();
    }

    public ie(long[] jArr) {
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
        he.a(this.f, i, jArrB);
        return new ie(jArrB);
    }
}
