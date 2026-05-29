package com.eidlink.idocr.e;

/* compiled from: McElieceCCA2PrivateKeyParameters.java */
/* loaded from: classes.dex */
public class ch extends bh {
    public int W;
    public int X;
    public vj Y;
    public ck Z;
    public bk a0;
    public uj b0;

    public ch(int i, int i2, vj vjVar, ck ckVar, bk bkVar, String str) {
        this(i, i2, vjVar, ckVar, wj.a(vjVar, ckVar), bkVar, str);
    }

    public vj b() {
        return this.Y;
    }

    public ck c() {
        return this.Z;
    }

    public uj d() {
        return this.b0;
    }

    public int e() {
        return this.X;
    }

    public int f() {
        return this.W;
    }

    public bk g() {
        return this.a0;
    }

    public ch(int i, int i2, vj vjVar, ck ckVar, uj ujVar, bk bkVar, String str) {
        super(true, str);
        this.W = i;
        this.X = i2;
        this.Y = vjVar;
        this.Z = ckVar;
        this.b0 = ujVar;
        this.a0 = bkVar;
        new ek(vjVar, ckVar).c();
    }
}
