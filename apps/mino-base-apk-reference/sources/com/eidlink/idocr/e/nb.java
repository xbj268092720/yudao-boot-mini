package com.eidlink.idocr.e;

import java.math.BigInteger;

/* compiled from: Curve25519FieldElement.java */
/* loaded from: classes.dex */
public class nb extends va {
    public static final BigInteger g = lb.j;
    public static final int[] h = {1242472624, -991028441, -1389370248, 792926214, 1039914919, 726466713, 1338105611, 730014848};
    public int[] f;

    public nb(BigInteger bigInteger) {
        if (bigInteger == null || bigInteger.signum() < 0 || bigInteger.compareTo(g) >= 0) {
            throw new IllegalArgumentException("x value invalid for Curve25519FieldElement");
        }
        this.f = mb.a(bigInteger);
    }

    @Override // com.eidlink.idocr.e.va
    public va a(va vaVar) {
        int[] iArrA = hg.a();
        mb.a(this.f, ((nb) vaVar).f, iArrA);
        return new nb(iArrA);
    }

    @Override // com.eidlink.idocr.e.va
    public va b(va vaVar) {
        int[] iArrA = hg.a();
        cg.a(mb.a, ((nb) vaVar).f, iArrA);
        mb.b(iArrA, this.f, iArrA);
        return new nb(iArrA);
    }

    @Override // com.eidlink.idocr.e.va
    public va c(va vaVar) {
        int[] iArrA = hg.a();
        mb.b(this.f, ((nb) vaVar).f, iArrA);
        return new nb(iArrA);
    }

    @Override // com.eidlink.idocr.e.va
    public int d() {
        return g.bitLength();
    }

    @Override // com.eidlink.idocr.e.va
    public va e() {
        int[] iArrA = hg.a();
        cg.a(mb.a, this.f, iArrA);
        return new nb(iArrA);
    }

    public boolean equals(Object obj) {
        if (obj == this) {
            return true;
        }
        if (obj instanceof nb) {
            return hg.b(this.f, ((nb) obj).f);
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
        int[] iArrA = hg.a();
        mb.b(this.f, iArrA);
        return new nb(iArrA);
    }

    public int hashCode() {
        return g.hashCode() ^ fk.b(this.f, 0, 8);
    }

    @Override // com.eidlink.idocr.e.va
    public va i() {
        int[] iArr = this.f;
        if (hg.b(iArr) || hg.a(iArr)) {
            return this;
        }
        int[] iArrA = hg.a();
        mb.d(iArr, iArrA);
        mb.b(iArrA, iArr, iArrA);
        mb.d(iArrA, iArrA);
        mb.b(iArrA, iArr, iArrA);
        int[] iArrA2 = hg.a();
        mb.d(iArrA, iArrA2);
        mb.b(iArrA2, iArr, iArrA2);
        int[] iArrA3 = hg.a();
        mb.a(iArrA2, 3, iArrA3);
        mb.b(iArrA3, iArrA, iArrA3);
        mb.a(iArrA3, 4, iArrA);
        mb.b(iArrA, iArrA2, iArrA);
        mb.a(iArrA, 4, iArrA3);
        mb.b(iArrA3, iArrA2, iArrA3);
        mb.a(iArrA3, 15, iArrA2);
        mb.b(iArrA2, iArrA3, iArrA2);
        mb.a(iArrA2, 30, iArrA3);
        mb.b(iArrA3, iArrA2, iArrA3);
        mb.a(iArrA3, 60, iArrA2);
        mb.b(iArrA2, iArrA3, iArrA2);
        mb.a(iArrA2, 11, iArrA3);
        mb.b(iArrA3, iArrA, iArrA3);
        mb.a(iArrA3, 120, iArrA);
        mb.b(iArrA, iArrA2, iArrA);
        mb.d(iArrA, iArrA);
        mb.d(iArrA, iArrA2);
        if (hg.b(iArr, iArrA2)) {
            return new nb(iArrA);
        }
        mb.b(iArrA, h, iArrA);
        mb.d(iArrA, iArrA2);
        if (hg.b(iArr, iArrA2)) {
            return new nb(iArrA);
        }
        return null;
    }

    @Override // com.eidlink.idocr.e.va
    public va j() {
        int[] iArrA = hg.a();
        mb.d(this.f, iArrA);
        return new nb(iArrA);
    }

    @Override // com.eidlink.idocr.e.va
    public boolean k() {
        return hg.a(this.f, 0) == 1;
    }

    @Override // com.eidlink.idocr.e.va
    public BigInteger l() {
        return hg.c(this.f);
    }

    @Override // com.eidlink.idocr.e.va
    public va d(va vaVar) {
        int[] iArrA = hg.a();
        mb.d(this.f, ((nb) vaVar).f, iArrA);
        return new nb(iArrA);
    }

    @Override // com.eidlink.idocr.e.va
    public va a() {
        int[] iArrA = hg.a();
        mb.a(this.f, iArrA);
        return new nb(iArrA);
    }

    public nb() {
        this.f = hg.a();
    }

    public nb(int[] iArr) {
        this.f = iArr;
    }
}
