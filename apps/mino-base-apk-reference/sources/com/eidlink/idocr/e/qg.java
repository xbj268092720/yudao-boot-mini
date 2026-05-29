package com.eidlink.idocr.e;

/* compiled from: McEliecePrivateKey.java */
/* loaded from: classes.dex */
public class qg extends g1 {
    public int V;
    public int W;
    public byte[] X;
    public byte[] Y;
    public byte[] Z;
    public byte[] a0;
    public byte[] b0;

    public qg(int i, int i2, vj vjVar, ck ckVar, bk bkVar, bk bkVar2, uj ujVar) {
        this.V = i;
        this.W = i2;
        this.X = vjVar.b();
        this.Y = ckVar.c();
        this.Z = ujVar.c();
        this.a0 = bkVar.a();
        this.b0 = bkVar2.a();
    }

    public static qg a(Object obj) {
        if (obj instanceof qg) {
            return (qg) obj;
        }
        if (obj != null) {
            return new qg(n1.a(obj));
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
        z0Var.a(new v2(this.a0));
        z0Var.a(new v2(this.b0));
        z0Var.a(new v2(this.Z));
        return new z2(z0Var);
    }

    public vj f() {
        return new vj(this.X);
    }

    public ck g() {
        return new ck(f(), this.Y);
    }

    public int h() {
        return this.W;
    }

    public int i() {
        return this.V;
    }

    public bk j() {
        return new bk(this.a0);
    }

    public bk k() {
        return new bk(this.b0);
    }

    public uj l() {
        return new uj(this.Z);
    }

    public qg(n1 n1Var) {
        this.V = ((e1) n1Var.a(0)).k().intValue();
        this.W = ((e1) n1Var.a(1)).k().intValue();
        this.X = ((i1) n1Var.a(2)).j();
        this.Y = ((i1) n1Var.a(3)).j();
        this.a0 = ((i1) n1Var.a(4)).j();
        this.b0 = ((i1) n1Var.a(5)).j();
        this.Z = ((i1) n1Var.a(6)).j();
    }
}
