package com.eidlink.idocr.e;

import java.math.BigInteger;

/* compiled from: DHParameter.java */
/* loaded from: classes.dex */
public class t4 extends g1 {
    public e1 V;
    public e1 W;
    public e1 X;

    public t4(BigInteger bigInteger, BigInteger bigInteger2, int i) {
        this.V = new e1(bigInteger);
        this.W = new e1(bigInteger2);
        if (i != 0) {
            this.X = new e1(i);
        } else {
            this.X = null;
        }
    }

    @Override // com.eidlink.idocr.e.g1, com.eidlink.idocr.e.y0
    public m1 b() {
        z0 z0Var = new z0();
        z0Var.a(this.V);
        z0Var.a(this.W);
        if (f() != null) {
            z0Var.a(this.X);
        }
        return new z2(z0Var);
    }

    public BigInteger f() {
        e1 e1Var = this.X;
        if (e1Var == null) {
            return null;
        }
        return e1Var.j();
    }
}
