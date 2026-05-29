package com.eidlink.idocr.e;

/* compiled from: McElieceCCA2PrivateKey.java */
/* loaded from: classes.dex */
public class og extends g1 {
    public int V;
    public int W;
    public byte[] X;
    public byte[] Y;
    public byte[] Z;
    public l5 a0;

    public og(int i, int i2, vj vjVar, ck ckVar, bk bkVar, l5 l5Var) {
        this.V = i;
        this.W = i2;
        this.X = vjVar.b();
        this.Y = ckVar.c();
        this.Z = bkVar.a();
        this.a0 = l5Var;
    }

    public static og a(Object obj) {
        if (obj instanceof og) {
            return (og) obj;
        }
        if (obj != null) {
            return new og(n1.a(obj));
        }
        return null;
    }

    @Override // com.eidlink.idocr.e.g1, com.eidlink.idocr.e.y0
    public m1 b() {
        z0 z0Var = new z0();
        z0Var.a(new e1(this.V));
        z0Var.a(new e1(this.W));
        z0Var.a(new v2(this.X));
        z0Var.a(new v2(this.Y));
        z0Var.a(new v2(this.Z));
        z0Var.a(this.a0);
        return new z2(z0Var);
    }

    public l5 f() {
        return this.a0;
    }

    public vj g() {
        return new vj(this.X);
    }

    public ck h() {
        return new ck(g(), this.Y);
    }

    public int i() {
        return this.W;
    }

    public int j() {
        return this.V;
    }

    public bk k() {
        return new bk(this.Z);
    }

    public og(n1 n1Var) {
        this.V = ((e1) n1Var.a(0)).k().intValue();
        this.W = ((e1) n1Var.a(1)).k().intValue();
        this.X = ((i1) n1Var.a(2)).j();
        this.Y = ((i1) n1Var.a(3)).j();
        this.Z = ((i1) n1Var.a(4)).j();
        this.a0 = l5.a(n1Var.a(5));
    }
}
