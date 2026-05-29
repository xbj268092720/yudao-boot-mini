package com.eidlink.idocr.e;

import java.math.BigInteger;

/* compiled from: SecP192R1FieldElement.java */
/* loaded from: classes.dex */
public class nc extends va {
    public static final BigInteger g = lc.j;
    public int[] f;

    public nc(BigInteger bigInteger) {
        if (bigInteger == null || bigInteger.signum() < 0 || bigInteger.compareTo(g) >= 0) {
            throw new IllegalArgumentException("x value invalid for SecP192R1FieldElement");
        }
        this.f = mc.a(bigInteger);
    }

    @Override // com.eidlink.idocr.e.va
    public va a(va vaVar) {
        int[] iArrA = fg.a();
        mc.a(this.f, ((nc) vaVar).f, iArrA);
        return new nc(iArrA);
    }

    @Override // com.eidlink.idocr.e.va
    public va b(va vaVar) {
        int[] iArrA = fg.a();
        cg.a(mc.a, ((nc) vaVar).f, iArrA);
        mc.b(iArrA, this.f, iArrA);
        return new nc(iArrA);
    }

    @Override // com.eidlink.idocr.e.va
    public va c(va vaVar) {
        int[] iArrA = fg.a();
        mc.b(this.f, ((nc) vaVar).f, iArrA);
        return new nc(iArrA);
    }

    @Override // com.eidlink.idocr.e.va
    public int d() {
        return g.bitLength();
    }

    @Override // com.eidlink.idocr.e.va
    public va e() {
        int[] iArrA = fg.a();
        cg.a(mc.a, this.f, iArrA);
        return new nc(iArrA);
    }

    public boolean equals(Object obj) {
        if (obj == this) {
            return true;
        }
        if (obj instanceof nc) {
            return fg.a(this.f, ((nc) obj).f);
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
        int[] iArrA = fg.a();
        mc.b(this.f, iArrA);
        return new nc(iArrA);
    }

    public int hashCode() {
        return g.hashCode() ^ fk.b(this.f, 0, 6);
    }

    @Override // com.eidlink.idocr.e.va
    public va i() {
        int[] iArr = this.f;
        if (fg.b(iArr) || fg.a(iArr)) {
            return this;
        }
        int[] iArrA = fg.a();
        int[] iArrA2 = fg.a();
        mc.d(iArr, iArrA);
        mc.b(iArrA, iArr, iArrA);
        mc.a(iArrA, 2, iArrA2);
        mc.b(iArrA2, iArrA, iArrA2);
        mc.a(iArrA2, 4, iArrA);
        mc.b(iArrA, iArrA2, iArrA);
        mc.a(iArrA, 8, iArrA2);
        mc.b(iArrA2, iArrA, iArrA2);
        mc.a(iArrA2, 16, iArrA);
        mc.b(iArrA, iArrA2, iArrA);
        mc.a(iArrA, 32, iArrA2);
        mc.b(iArrA2, iArrA, iArrA2);
        mc.a(iArrA2, 64, iArrA);
        mc.b(iArrA, iArrA2, iArrA);
        mc.a(iArrA, 62, iArrA);
        mc.d(iArrA, iArrA2);
        if (fg.a(iArr, iArrA2)) {
            return new nc(iArrA);
        }
        return null;
    }

    @Override // com.eidlink.idocr.e.va
    public va j() {
        int[] iArrA = fg.a();
        mc.d(this.f, iArrA);
        return new nc(iArrA);
    }

    @Override // com.eidlink.idocr.e.va
    public boolean k() {
        return fg.a(this.f, 0) == 1;
    }

    @Override // com.eidlink.idocr.e.va
    public BigInteger l() {
        return fg.c(this.f);
    }

    @Override // com.eidlink.idocr.e.va
    public va d(va vaVar) {
        int[] iArrA = fg.a();
        mc.d(this.f, ((nc) vaVar).f, iArrA);
        return new nc(iArrA);
    }

    @Override // com.eidlink.idocr.e.va
    public va a() {
        int[] iArrA = fg.a();
        mc.a(this.f, iArrA);
        return new nc(iArrA);
    }

    public nc() {
        this.f = fg.a();
    }

    public nc(int[] iArr) {
        this.f = iArr;
    }
}
