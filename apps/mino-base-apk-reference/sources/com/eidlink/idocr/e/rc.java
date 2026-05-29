package com.eidlink.idocr.e;

import java.math.BigInteger;

/* compiled from: SecP224K1FieldElement.java */
/* loaded from: classes.dex */
public class rc extends va {
    public static final BigInteger g = pc.j;
    public static final int[] h = {868209154, -587542221, 579297866, -1014948952, -1470801668, 514782679, -1897982644};
    public int[] f;

    public rc(BigInteger bigInteger) {
        if (bigInteger == null || bigInteger.signum() < 0 || bigInteger.compareTo(g) >= 0) {
            throw new IllegalArgumentException("x value invalid for SecP224K1FieldElement");
        }
        this.f = qc.a(bigInteger);
    }

    @Override // com.eidlink.idocr.e.va
    public va a(va vaVar) {
        int[] iArrA = gg.a();
        qc.a(this.f, ((rc) vaVar).f, iArrA);
        return new rc(iArrA);
    }

    @Override // com.eidlink.idocr.e.va
    public va b(va vaVar) {
        int[] iArrA = gg.a();
        cg.a(qc.a, ((rc) vaVar).f, iArrA);
        qc.b(iArrA, this.f, iArrA);
        return new rc(iArrA);
    }

    @Override // com.eidlink.idocr.e.va
    public va c(va vaVar) {
        int[] iArrA = gg.a();
        qc.b(this.f, ((rc) vaVar).f, iArrA);
        return new rc(iArrA);
    }

    @Override // com.eidlink.idocr.e.va
    public int d() {
        return g.bitLength();
    }

    @Override // com.eidlink.idocr.e.va
    public va e() {
        int[] iArrA = gg.a();
        cg.a(qc.a, this.f, iArrA);
        return new rc(iArrA);
    }

    public boolean equals(Object obj) {
        if (obj == this) {
            return true;
        }
        if (obj instanceof rc) {
            return gg.b(this.f, ((rc) obj).f);
        }
        return false;
    }

    @Override // com.eidlink.idocr.e.va
    public boolean f() {
        return gg.a(this.f);
    }

    @Override // com.eidlink.idocr.e.va
    public boolean g() {
        return gg.b(this.f);
    }

    @Override // com.eidlink.idocr.e.va
    public va h() {
        int[] iArrA = gg.a();
        qc.b(this.f, iArrA);
        return new rc(iArrA);
    }

    public int hashCode() {
        return g.hashCode() ^ fk.b(this.f, 0, 7);
    }

    @Override // com.eidlink.idocr.e.va
    public va i() {
        int[] iArr = this.f;
        if (gg.b(iArr) || gg.a(iArr)) {
            return this;
        }
        int[] iArrA = gg.a();
        qc.d(iArr, iArrA);
        qc.b(iArrA, iArr, iArrA);
        qc.d(iArrA, iArrA);
        qc.b(iArrA, iArr, iArrA);
        int[] iArrA2 = gg.a();
        qc.d(iArrA, iArrA2);
        qc.b(iArrA2, iArr, iArrA2);
        int[] iArrA3 = gg.a();
        qc.a(iArrA2, 4, iArrA3);
        qc.b(iArrA3, iArrA2, iArrA3);
        int[] iArrA4 = gg.a();
        qc.a(iArrA3, 3, iArrA4);
        qc.b(iArrA4, iArrA, iArrA4);
        qc.a(iArrA4, 8, iArrA4);
        qc.b(iArrA4, iArrA3, iArrA4);
        qc.a(iArrA4, 4, iArrA3);
        qc.b(iArrA3, iArrA2, iArrA3);
        qc.a(iArrA3, 19, iArrA2);
        qc.b(iArrA2, iArrA4, iArrA2);
        int[] iArrA5 = gg.a();
        qc.a(iArrA2, 42, iArrA5);
        qc.b(iArrA5, iArrA2, iArrA5);
        qc.a(iArrA5, 23, iArrA2);
        qc.b(iArrA2, iArrA3, iArrA2);
        qc.a(iArrA2, 84, iArrA3);
        qc.b(iArrA3, iArrA5, iArrA3);
        qc.a(iArrA3, 20, iArrA3);
        qc.b(iArrA3, iArrA4, iArrA3);
        qc.a(iArrA3, 3, iArrA3);
        qc.b(iArrA3, iArr, iArrA3);
        qc.a(iArrA3, 2, iArrA3);
        qc.b(iArrA3, iArr, iArrA3);
        qc.a(iArrA3, 4, iArrA3);
        qc.b(iArrA3, iArrA, iArrA3);
        qc.d(iArrA3, iArrA3);
        qc.d(iArrA3, iArrA5);
        if (gg.b(iArr, iArrA5)) {
            return new rc(iArrA3);
        }
        qc.b(iArrA3, h, iArrA3);
        qc.d(iArrA3, iArrA5);
        if (gg.b(iArr, iArrA5)) {
            return new rc(iArrA3);
        }
        return null;
    }

    @Override // com.eidlink.idocr.e.va
    public va j() {
        int[] iArrA = gg.a();
        qc.d(this.f, iArrA);
        return new rc(iArrA);
    }

    @Override // com.eidlink.idocr.e.va
    public boolean k() {
        return gg.a(this.f, 0) == 1;
    }

    @Override // com.eidlink.idocr.e.va
    public BigInteger l() {
        return gg.c(this.f);
    }

    @Override // com.eidlink.idocr.e.va
    public va d(va vaVar) {
        int[] iArrA = gg.a();
        qc.d(this.f, ((rc) vaVar).f, iArrA);
        return new rc(iArrA);
    }

    @Override // com.eidlink.idocr.e.va
    public va a() {
        int[] iArrA = gg.a();
        qc.a(this.f, iArrA);
        return new rc(iArrA);
    }

    public rc() {
        this.f = gg.a();
    }

    public rc(int[] iArr) {
        this.f = iArr;
    }
}
