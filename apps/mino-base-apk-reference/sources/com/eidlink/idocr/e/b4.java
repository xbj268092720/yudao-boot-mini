package com.eidlink.idocr.e;

/* compiled from: ContentInfo.java */
/* loaded from: classes.dex */
public class b4 extends g1 implements a4 {
    public h1 V;
    public y0 W;

    public b4(n1 n1Var) {
        if (n1Var.k() < 1 || n1Var.k() > 2) {
            throw new IllegalArgumentException("Bad sequence size: " + n1Var.k());
        }
        this.V = (h1) n1Var.a(0);
        if (n1Var.k() > 1) {
            t1 t1Var = (t1) n1Var.a(1);
            if (!t1Var.l() || t1Var.k() != 0) {
                throw new IllegalArgumentException("Bad tag for 'content'");
            }
            this.W = t1Var.j();
        }
    }

    public static b4 a(Object obj) {
        if (obj instanceof b4) {
            return (b4) obj;
        }
        if (obj != null) {
            return new b4(n1.a(obj));
        }
        return null;
    }

    @Override // com.eidlink.idocr.e.g1, com.eidlink.idocr.e.y0
    public m1 b() {
        z0 z0Var = new z0();
        z0Var.a(this.V);
        y0 y0Var = this.W;
        if (y0Var != null) {
            z0Var.a(new f2(0, y0Var));
        }
        return new b2(z0Var);
    }

    public y0 f() {
        return this.W;
    }

    public h1 g() {
        return this.V;
    }

    public b4(h1 h1Var, y0 y0Var) {
        this.V = h1Var;
        this.W = y0Var;
    }
}
