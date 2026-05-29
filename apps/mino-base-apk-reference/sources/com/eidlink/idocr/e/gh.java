package com.eidlink.idocr.e;

/* compiled from: McEliecePrivateKeyParameters.java */
/* loaded from: classes.dex */
public class gh extends eh {
    public int V;
    public int W;
    public vj X;
    public ck Y;
    public uj Z;
    public bk a0;
    public bk b0;

    public gh(int i, int i2, vj vjVar, ck ckVar, bk bkVar, bk bkVar2, uj ujVar) {
        super(true, null);
        this.W = i2;
        this.V = i;
        this.X = vjVar;
        this.Y = ckVar;
        this.Z = ujVar;
        this.a0 = bkVar;
        this.b0 = bkVar2;
        wj.a(vjVar, ckVar);
        new ek(vjVar, ckVar).c();
    }

    public vj a() {
        return this.X;
    }

    public ck b() {
        return this.Y;
    }

    public int c() {
        return this.W;
    }

    public int d() {
        return this.V;
    }

    public bk e() {
        return this.a0;
    }

    public bk f() {
        return this.b0;
    }

    public uj g() {
        return this.Z;
    }
}
