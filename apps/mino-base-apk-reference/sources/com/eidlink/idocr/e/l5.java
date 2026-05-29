package com.eidlink.idocr.e;

/* compiled from: AlgorithmIdentifier.java */
/* loaded from: classes.dex */
public class l5 extends g1 {
    public h1 V;
    public y0 W;

    public l5(h1 h1Var) {
        this.V = h1Var;
    }

    public static l5 a(t1 t1Var, boolean z) {
        return a(n1.a(t1Var, z));
    }

    @Override // com.eidlink.idocr.e.g1, com.eidlink.idocr.e.y0
    public m1 b() {
        z0 z0Var = new z0();
        z0Var.a(this.V);
        y0 y0Var = this.W;
        if (y0Var != null) {
            z0Var.a(y0Var);
        }
        return new z2(z0Var);
    }

    public h1 f() {
        return this.V;
    }

    public y0 g() {
        return this.W;
    }

    public static l5 a(Object obj) {
        if (obj instanceof l5) {
            return (l5) obj;
        }
        if (obj != null) {
            return new l5(n1.a(obj));
        }
        return null;
    }

    public l5(h1 h1Var, y0 y0Var) {
        this.V = h1Var;
        this.W = y0Var;
    }

    public l5(n1 n1Var) {
        if (n1Var.k() >= 1 && n1Var.k() <= 2) {
            this.V = h1.a(n1Var.a(0));
            if (n1Var.k() == 2) {
                this.W = n1Var.a(1);
                return;
            } else {
                this.W = null;
                return;
            }
        }
        throw new IllegalArgumentException("Bad sequence size: " + n1Var.k());
    }
}
