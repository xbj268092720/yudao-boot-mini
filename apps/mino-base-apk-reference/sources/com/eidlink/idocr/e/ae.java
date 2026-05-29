package com.eidlink.idocr.e;

import com.alibaba.fastjson.asm.Opcodes;
import java.math.BigInteger;

/* compiled from: SecT163FieldElement.java */
/* loaded from: classes.dex */
public class ae extends va {
    public long[] f;

    public ae(BigInteger bigInteger) {
        if (bigInteger == null || bigInteger.signum() < 0 || bigInteger.bitLength() > 163) {
            throw new IllegalArgumentException("x value invalid for SecT163FieldElement");
        }
        this.f = zd.a(bigInteger);
    }

    @Override // com.eidlink.idocr.e.va
    public va a(va vaVar) {
        long[] jArrB = fg.b();
        zd.a(this.f, ((ae) vaVar).f, jArrB);
        return new ae(jArrB);
    }

    @Override // com.eidlink.idocr.e.va
    public va b(va vaVar, va vaVar2, va vaVar3) {
        long[] jArr = this.f;
        long[] jArr2 = ((ae) vaVar).f;
        long[] jArr3 = ((ae) vaVar2).f;
        long[] jArr4 = ((ae) vaVar3).f;
        long[] jArrD = fg.d();
        zd.e(jArr, jArr2, jArrD);
        zd.e(jArr3, jArr4, jArrD);
        long[] jArrB = fg.b();
        zd.d(jArrD, jArrB);
        return new ae(jArrB);
    }

    @Override // com.eidlink.idocr.e.va
    public va c(va vaVar) {
        long[] jArrB = fg.b();
        zd.d(this.f, ((ae) vaVar).f, jArrB);
        return new ae(jArrB);
    }

    @Override // com.eidlink.idocr.e.va
    public int d() {
        return Opcodes.IF_ICMPGT;
    }

    @Override // com.eidlink.idocr.e.va
    public va d(va vaVar) {
        return a(vaVar);
    }

    @Override // com.eidlink.idocr.e.va
    public va e() {
        long[] jArrB = fg.b();
        zd.c(this.f, jArrB);
        return new ae(jArrB);
    }

    public boolean equals(Object obj) {
        if (obj == this) {
            return true;
        }
        if (obj instanceof ae) {
            return fg.a(this.f, ((ae) obj).f);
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
        return fk.a(this.f, 0, 3) ^ 163763;
    }

    @Override // com.eidlink.idocr.e.va
    public va i() {
        long[] jArrB = fg.b();
        zd.e(this.f, jArrB);
        return new ae(jArrB);
    }

    @Override // com.eidlink.idocr.e.va
    public va j() {
        long[] jArrB = fg.b();
        zd.f(this.f, jArrB);
        return new ae(jArrB);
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
        zd.a(this.f, jArrB);
        return new ae(jArrB);
    }

    @Override // com.eidlink.idocr.e.va
    public va a(va vaVar, va vaVar2, va vaVar3) {
        return b(vaVar, vaVar2, vaVar3);
    }

    @Override // com.eidlink.idocr.e.va
    public va a(va vaVar, va vaVar2) {
        long[] jArr = this.f;
        long[] jArr2 = ((ae) vaVar).f;
        long[] jArr3 = ((ae) vaVar2).f;
        long[] jArrD = fg.d();
        zd.g(jArr, jArrD);
        zd.e(jArr2, jArr3, jArrD);
        long[] jArrB = fg.b();
        zd.d(jArrD, jArrB);
        return new ae(jArrB);
    }

    public ae() {
        this.f = fg.b();
    }

    public ae(long[] jArr) {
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
        zd.a(this.f, i, jArrB);
        return new ae(jArrB);
    }
}
