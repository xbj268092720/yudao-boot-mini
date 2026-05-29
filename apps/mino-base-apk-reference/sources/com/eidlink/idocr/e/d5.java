package com.eidlink.idocr.e;

/* compiled from: RDN.java */
/* loaded from: classes.dex */
public class d5 extends g1 {
    public p1 V;

    public d5(p1 p1Var) {
        this.V = p1Var;
    }

    public static d5 a(Object obj) {
        if (obj instanceof d5) {
            return (d5) obj;
        }
        if (obj != null) {
            return new d5(p1.a(obj));
        }
        return null;
    }

    @Override // com.eidlink.idocr.e.g1, com.eidlink.idocr.e.y0
    public m1 b() {
        return this.V;
    }

    public c5 f() {
        if (this.V.k() == 0) {
            return null;
        }
        return c5.a(this.V.a(0));
    }

    public c5[] g() {
        int iK = this.V.k();
        c5[] c5VarArr = new c5[iK];
        for (int i = 0; i != iK; i++) {
            c5VarArr[i] = c5.a(this.V.a(i));
        }
        return c5VarArr;
    }

    public boolean h() {
        return this.V.k() > 1;
    }

    public d5(h1 h1Var, y0 y0Var) {
        z0 z0Var = new z0();
        z0Var.a(h1Var);
        z0Var.a(y0Var);
        this.V = new b3(new z2(z0Var));
    }

    public d5(c5[] c5VarArr) {
        this.V = new b3(c5VarArr);
    }
}
