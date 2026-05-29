package com.eidlink.idocr.e;

/* compiled from: XMSSMTKeyParams.java */
/* loaded from: classes.dex */
public class xg extends g1 {
    public final e1 V;
    public final int W;
    public final int X;
    public final l5 Y;

    public xg(int i, int i2, l5 l5Var) {
        this.V = new e1(0L);
        this.W = i;
        this.X = i2;
        this.Y = l5Var;
    }

    public static xg a(Object obj) {
        if (obj instanceof xg) {
            return (xg) obj;
        }
        if (obj != null) {
            return new xg(n1.a(obj));
        }
        return null;
    }

    @Override // com.eidlink.idocr.e.g1, com.eidlink.idocr.e.y0
    public m1 b() {
        z0 z0Var = new z0();
        z0Var.a(this.V);
        z0Var.a(new e1(this.W));
        z0Var.a(new e1(this.X));
        z0Var.a(this.Y);
        return new z2(z0Var);
    }

    public int f() {
        return this.W;
    }

    public int g() {
        return this.X;
    }

    public l5 h() {
        return this.Y;
    }

    public xg(n1 n1Var) {
        this.V = e1.a(n1Var.a(0));
        this.W = e1.a(n1Var.a(1)).k().intValue();
        this.X = e1.a(n1Var.a(2)).k().intValue();
        this.Y = l5.a(n1Var.a(3));
    }
}
