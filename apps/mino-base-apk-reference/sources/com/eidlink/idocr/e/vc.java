package com.eidlink.idocr.e;

import java.math.BigInteger;

/* compiled from: SecP224R1FieldElement.java */
/* loaded from: classes.dex */
public class vc extends va {
    public static final BigInteger g = tc.j;
    public int[] f;

    public vc(BigInteger bigInteger) {
        if (bigInteger == null || bigInteger.signum() < 0 || bigInteger.compareTo(g) >= 0) {
            throw new IllegalArgumentException("x value invalid for SecP224R1FieldElement");
        }
        this.f = uc.a(bigInteger);
    }

    @Override // com.eidlink.idocr.e.va
    public va a(va vaVar) {
        int[] iArrA = gg.a();
        uc.a(this.f, ((vc) vaVar).f, iArrA);
        return new vc(iArrA);
    }

    @Override // com.eidlink.idocr.e.va
    public va b(va vaVar) {
        int[] iArrA = gg.a();
        cg.a(uc.a, ((vc) vaVar).f, iArrA);
        uc.b(iArrA, this.f, iArrA);
        return new vc(iArrA);
    }

    @Override // com.eidlink.idocr.e.va
    public va c(va vaVar) {
        int[] iArrA = gg.a();
        uc.b(this.f, ((vc) vaVar).f, iArrA);
        return new vc(iArrA);
    }

    @Override // com.eidlink.idocr.e.va
    public int d() {
        return g.bitLength();
    }

    @Override // com.eidlink.idocr.e.va
    public va e() {
        int[] iArrA = gg.a();
        cg.a(uc.a, this.f, iArrA);
        return new vc(iArrA);
    }

    public boolean equals(Object obj) {
        if (obj == this) {
            return true;
        }
        if (obj instanceof vc) {
            return gg.b(this.f, ((vc) obj).f);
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
        uc.b(this.f, iArrA);
        return new vc(iArrA);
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
        uc.b(iArr, iArrA);
        int[] iArrA2 = cg.a(uc.a);
        int[] iArrA3 = gg.a();
        if (!a(iArr)) {
            return null;
        }
        while (!a(iArrA, iArrA2, iArrA3)) {
            uc.a(iArrA2, iArrA2);
        }
        uc.d(iArrA3, iArrA2);
        if (gg.b(iArr, iArrA2)) {
            return new vc(iArrA3);
        }
        return null;
    }

    @Override // com.eidlink.idocr.e.va
    public va j() {
        int[] iArrA = gg.a();
        uc.d(this.f, iArrA);
        return new vc(iArrA);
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
        uc.d(this.f, ((vc) vaVar).f, iArrA);
        return new vc(iArrA);
    }

    @Override // com.eidlink.idocr.e.va
    public va a() {
        int[] iArrA = gg.a();
        uc.a(this.f, iArrA);
        return new vc(iArrA);
    }

    public static boolean a(int[] iArr) {
        int[] iArrA = gg.a();
        int[] iArrA2 = gg.a();
        gg.a(iArr, iArrA);
        for (int i = 0; i < 7; i++) {
            gg.a(iArrA, iArrA2);
            uc.a(iArrA, 1 << i, iArrA);
            uc.b(iArrA, iArrA2, iArrA);
        }
        uc.a(iArrA, 95, iArrA);
        return gg.a(iArrA);
    }

    public vc() {
        this.f = gg.a();
    }

    public vc(int[] iArr) {
        this.f = iArr;
    }

    public static void a(int[] iArr, int[] iArr2, int[] iArr3, int[] iArr4, int[] iArr5, int[] iArr6, int[] iArr7) {
        uc.b(iArr5, iArr3, iArr7);
        uc.b(iArr7, iArr, iArr7);
        uc.b(iArr4, iArr2, iArr6);
        uc.a(iArr6, iArr7, iArr6);
        uc.b(iArr4, iArr3, iArr7);
        gg.a(iArr6, iArr4);
        uc.b(iArr5, iArr2, iArr5);
        uc.a(iArr5, iArr7, iArr5);
        uc.d(iArr5, iArr6);
        uc.b(iArr6, iArr, iArr6);
    }

    public static void a(int[] iArr, int[] iArr2, int[] iArr3, int[] iArr4, int[] iArr5) {
        gg.a(iArr, iArr4);
        int[] iArrA = gg.a();
        int[] iArrA2 = gg.a();
        for (int i = 0; i < 7; i++) {
            gg.a(iArr2, iArrA);
            gg.a(iArr3, iArrA2);
            int i2 = 1 << i;
            while (true) {
                i2--;
                if (i2 >= 0) {
                    a(iArr2, iArr3, iArr4, iArr5);
                }
            }
            a(iArr, iArrA, iArrA2, iArr2, iArr3, iArr4, iArr5);
        }
    }

    public static void a(int[] iArr, int[] iArr2, int[] iArr3, int[] iArr4) {
        uc.b(iArr2, iArr, iArr2);
        uc.e(iArr2, iArr2);
        uc.d(iArr, iArr4);
        uc.a(iArr3, iArr4, iArr);
        uc.b(iArr3, iArr4, iArr3);
        uc.a(ng.c(7, iArr3, 2, 0), iArr3);
    }

    public static boolean a(int[] iArr, int[] iArr2, int[] iArr3) {
        int[] iArrA = gg.a();
        gg.a(iArr2, iArrA);
        int[] iArrA2 = gg.a();
        iArrA2[0] = 1;
        int[] iArrA3 = gg.a();
        a(iArr, iArrA, iArrA2, iArrA3, iArr3);
        int[] iArrA4 = gg.a();
        int[] iArrA5 = gg.a();
        for (int i = 1; i < 96; i++) {
            gg.a(iArrA, iArrA4);
            gg.a(iArrA2, iArrA5);
            a(iArrA, iArrA2, iArrA3, iArr3);
            if (gg.b(iArrA)) {
                cg.a(uc.a, iArrA5, iArr3);
                uc.b(iArr3, iArrA4, iArr3);
                return true;
            }
        }
        return false;
    }
}
