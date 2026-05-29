package com.eidlink.idocr.e;

/* compiled from: Extension.java */
/* loaded from: classes.dex */
public class n5 extends g1 {
    public h1 V;
    public boolean W;
    public i1 X;

    static {
        new h1("2.5.29.9").l();
        new h1("2.5.29.14").l();
        new h1("2.5.29.15").l();
        new h1("2.5.29.16").l();
        new h1("2.5.29.17").l();
        new h1("2.5.29.18").l();
        new h1("2.5.29.19").l();
        new h1("2.5.29.20").l();
        new h1("2.5.29.21").l();
        new h1("2.5.29.23").l();
        new h1("2.5.29.24").l();
        new h1("2.5.29.27").l();
        new h1("2.5.29.28").l();
        new h1("2.5.29.29").l();
        new h1("2.5.29.30").l();
        new h1("2.5.29.31").l();
        new h1("2.5.29.32").l();
        new h1("2.5.29.33").l();
        new h1("2.5.29.35").l();
        new h1("2.5.29.36").l();
        new h1("2.5.29.37").l();
        new h1("2.5.29.46").l();
        new h1("2.5.29.54").l();
        new h1("1.3.6.1.5.5.7.1.1").l();
        new h1("1.3.6.1.5.5.7.1.11").l();
        new h1("1.3.6.1.5.5.7.1.12").l();
        new h1("1.3.6.1.5.5.7.1.2").l();
        new h1("1.3.6.1.5.5.7.1.3").l();
        new h1("1.3.6.1.5.5.7.1.4").l();
        new h1("2.5.29.56").l();
        new h1("2.5.29.55").l();
        new h1("2.5.29.60").l();
    }

    public n5(n1 n1Var) {
        if (n1Var.k() == 2) {
            this.V = h1.a(n1Var.a(0));
            this.W = false;
            this.X = i1.a(n1Var.a(1));
        } else {
            if (n1Var.k() != 3) {
                throw new IllegalArgumentException("Bad sequence size: " + n1Var.k());
            }
            this.V = h1.a(n1Var.a(0));
            this.W = w0.a(n1Var.a(1)).j();
            this.X = i1.a(n1Var.a(2));
        }
    }

    public static n5 a(Object obj) {
        if (obj instanceof n5) {
            return (n5) obj;
        }
        if (obj != null) {
            return new n5(n1.a(obj));
        }
        return null;
    }

    @Override // com.eidlink.idocr.e.g1, com.eidlink.idocr.e.y0
    public m1 b() {
        z0 z0Var = new z0();
        z0Var.a(this.V);
        if (this.W) {
            z0Var.a(w0.a(true));
        }
        z0Var.a(this.X);
        return new z2(z0Var);
    }

    @Override // com.eidlink.idocr.e.g1
    public boolean equals(Object obj) {
        if (!(obj instanceof n5)) {
            return false;
        }
        n5 n5Var = (n5) obj;
        return n5Var.f().equals(f()) && n5Var.g().equals(g()) && n5Var.h() == h();
    }

    public h1 f() {
        return this.V;
    }

    public i1 g() {
        return this.X;
    }

    public boolean h() {
        return this.W;
    }

    @Override // com.eidlink.idocr.e.g1
    public int hashCode() {
        return h() ? g().hashCode() ^ f().hashCode() : ~(g().hashCode() ^ f().hashCode());
    }
}
