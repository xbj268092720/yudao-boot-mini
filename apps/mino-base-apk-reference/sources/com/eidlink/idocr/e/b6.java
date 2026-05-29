package com.eidlink.idocr.e;

import java.math.BigInteger;

/* compiled from: X9FieldID.java */
/* loaded from: classes.dex */
public class b6 extends g1 implements d6 {
    public h1 V;
    public m1 W;

    public b6(BigInteger bigInteger) {
        this.V = d6.i;
        this.W = new e1(bigInteger);
    }

    @Override // com.eidlink.idocr.e.g1, com.eidlink.idocr.e.y0
    public m1 b() {
        z0 z0Var = new z0();
        z0Var.a(this.V);
        z0Var.a(this.W);
        return new z2(z0Var);
    }

    public b6(int i, int i2) {
        this(i, i2, 0, 0);
    }

    public b6(int i, int i2, int i3, int i4) {
        this.V = d6.j;
        z0 z0Var = new z0();
        z0Var.a(new e1(i));
        if (i3 == 0) {
            if (i4 == 0) {
                z0Var.a(d6.k);
                z0Var.a(new e1(i2));
            } else {
                throw new IllegalArgumentException("inconsistent k values");
            }
        } else if (i3 > i2 && i4 > i3) {
            z0Var.a(d6.l);
            z0 z0Var2 = new z0();
            z0Var2.a(new e1(i2));
            z0Var2.a(new e1(i3));
            z0Var2.a(new e1(i4));
            z0Var.a(new z2(z0Var2));
        } else {
            throw new IllegalArgumentException("inconsistent k values");
        }
        this.W = new z2(z0Var);
    }
}
