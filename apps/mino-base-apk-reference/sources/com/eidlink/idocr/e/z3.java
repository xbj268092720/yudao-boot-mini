package com.eidlink.idocr.e;

/* compiled from: Attribute.java */
/* loaded from: classes.dex */
public class z3 extends g1 {
    public h1 V;
    public p1 W;

    public z3(n1 n1Var) {
        this.V = (h1) n1Var.a(0);
        this.W = (p1) n1Var.a(1);
    }

    public static z3 a(Object obj) {
        if (obj instanceof z3) {
            return (z3) obj;
        }
        if (obj != null) {
            return new z3(n1.a(obj));
        }
        return null;
    }

    @Override // com.eidlink.idocr.e.g1, com.eidlink.idocr.e.y0
    public m1 b() {
        z0 z0Var = new z0();
        z0Var.a(this.V);
        z0Var.a(this.W);
        return new z2(z0Var);
    }

    public h1 f() {
        return this.V;
    }

    public p1 g() {
        return this.W;
    }

    public z3(h1 h1Var, p1 p1Var) {
        this.V = h1Var;
        this.W = p1Var;
    }
}
