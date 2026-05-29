package com.eidlink.idocr.e;

/* compiled from: McElieceCCA2PublicKey.java */
/* loaded from: classes.dex */
public class pg extends g1 {
    public final int V;
    public final int W;
    public final uj X;
    public final l5 Y;

    public pg(int i, int i2, uj ujVar, l5 l5Var) {
        this.V = i;
        this.W = i2;
        this.X = new uj(ujVar.c());
        this.Y = l5Var;
    }

    public static pg a(Object obj) {
        if (obj instanceof pg) {
            return (pg) obj;
        }
        if (obj != null) {
            return new pg(n1.a(obj));
        }
        return null;
    }

    @Override // com.eidlink.idocr.e.g1, com.eidlink.idocr.e.y0
    public m1 b() {
        z0 z0Var = new z0();
        z0Var.a(new e1(this.V));
        z0Var.a(new e1(this.W));
        z0Var.a(new v2(this.X.c()));
        z0Var.a(this.Y);
        return new z2(z0Var);
    }

    public l5 f() {
        return this.Y;
    }

    public uj g() {
        return this.X;
    }

    public int h() {
        return this.V;
    }

    public int i() {
        return this.W;
    }

    public pg(n1 n1Var) {
        this.V = ((e1) n1Var.a(0)).k().intValue();
        this.W = ((e1) n1Var.a(1)).k().intValue();
        this.X = new uj(((i1) n1Var.a(2)).j());
        this.Y = l5.a(n1Var.a(3));
    }
}
