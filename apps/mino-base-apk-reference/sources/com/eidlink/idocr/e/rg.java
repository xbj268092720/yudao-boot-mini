package com.eidlink.idocr.e;

/* compiled from: McEliecePublicKey.java */
/* loaded from: classes.dex */
public class rg extends g1 {
    public final int V;
    public final int W;
    public final uj X;

    public rg(int i, int i2, uj ujVar) {
        this.V = i;
        this.W = i2;
        this.X = new uj(ujVar);
    }

    public static rg a(Object obj) {
        if (obj instanceof rg) {
            return (rg) obj;
        }
        if (obj != null) {
            return new rg(n1.a(obj));
        }
        return null;
    }

    @Override // com.eidlink.idocr.e.g1, com.eidlink.idocr.e.y0
    public m1 b() {
        z0 z0Var = new z0();
        z0Var.a(new e1(this.V));
        z0Var.a(new e1(this.W));
        z0Var.a(new v2(this.X.c()));
        return new z2(z0Var);
    }

    public uj f() {
        return new uj(this.X);
    }

    public int g() {
        return this.V;
    }

    public int h() {
        return this.W;
    }

    public rg(n1 n1Var) {
        this.V = ((e1) n1Var.a(0)).k().intValue();
        this.W = ((e1) n1Var.a(1)).k().intValue();
        this.X = new uj(((i1) n1Var.a(2)).j());
    }
}
