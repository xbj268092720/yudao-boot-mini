package com.eidlink.idocr.e;

import java.math.BigInteger;

/* compiled from: RSASSAPSSparams.java */
/* loaded from: classes.dex */
public class w4 extends g1 {
    public static final l5 Z;
    public static final l5 a0;
    public static final e1 b0;
    public static final e1 c0;
    public l5 V;
    public l5 W;
    public e1 X;
    public e1 Y;

    static {
        l5 l5Var = new l5(s4.b, t2.V);
        Z = l5Var;
        a0 = new l5(u4.b, l5Var);
        b0 = new e1(20L);
        c0 = new e1(1L);
    }

    public w4() {
        this.V = Z;
        this.W = a0;
        this.X = b0;
        this.Y = c0;
    }

    public static w4 a(Object obj) {
        if (obj instanceof w4) {
            return (w4) obj;
        }
        if (obj != null) {
            return new w4(n1.a(obj));
        }
        return null;
    }

    @Override // com.eidlink.idocr.e.g1, com.eidlink.idocr.e.y0
    public m1 b() {
        z0 z0Var = new z0();
        if (!this.V.equals(Z)) {
            z0Var.a(new e3(true, 0, this.V));
        }
        if (!this.W.equals(a0)) {
            z0Var.a(new e3(true, 1, this.W));
        }
        if (!this.X.equals(b0)) {
            z0Var.a(new e3(true, 2, this.X));
        }
        if (!this.Y.equals(c0)) {
            z0Var.a(new e3(true, 3, this.Y));
        }
        return new z2(z0Var);
    }

    public l5 f() {
        return this.V;
    }

    public l5 g() {
        return this.W;
    }

    public BigInteger h() {
        return this.X.k();
    }

    public BigInteger i() {
        return this.Y.k();
    }

    public w4(n1 n1Var) {
        this.V = Z;
        this.W = a0;
        this.X = b0;
        this.Y = c0;
        for (int i = 0; i != n1Var.k(); i++) {
            t1 t1Var = (t1) n1Var.a(i);
            int iK = t1Var.k();
            if (iK == 0) {
                this.V = l5.a(t1Var, true);
            } else if (iK == 1) {
                this.W = l5.a(t1Var, true);
            } else if (iK != 2) {
                if (iK != 3) {
                    throw new IllegalArgumentException("unknown tag");
                }
                this.Y = e1.a(t1Var, true);
            } else {
                this.X = e1.a(t1Var, true);
            }
        }
    }
}
