package com.eidlink.idocr.e;

/* compiled from: McElieceCCA2PublicKeyParameters.java */
/* loaded from: classes.dex */
public class dh extends bh {
    public int W;
    public int X;
    public uj Y;

    public dh(int i, int i2, uj ujVar, String str) {
        super(false, str);
        this.W = i;
        this.X = i2;
        this.Y = new uj(ujVar);
    }

    public uj b() {
        return this.Y;
    }

    public int c() {
        return this.W;
    }

    public int d() {
        return this.X;
    }
}
