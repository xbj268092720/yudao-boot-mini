package com.eidlink.idocr.e;

/* compiled from: AttributeTypeAndValue.java */
/* loaded from: classes.dex */
public class c5 extends g1 {
    public h1 V;
    public y0 W;

    public c5(n1 n1Var) {
        this.V = (h1) n1Var.a(0);
        this.W = n1Var.a(1);
    }

    public static c5 a(Object obj) {
        if (obj instanceof c5) {
            return (c5) obj;
        }
        if (obj != null) {
            return new c5(n1.a(obj));
        }
        throw new IllegalArgumentException("null value in getInstance()");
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

    public y0 g() {
        return this.W;
    }

    public c5(h1 h1Var, y0 y0Var) {
        this.V = h1Var;
        this.W = y0Var;
    }
}
