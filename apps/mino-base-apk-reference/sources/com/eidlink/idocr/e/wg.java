package com.eidlink.idocr.e;

/* compiled from: XMSSKeyParams.java */
/* loaded from: classes.dex */
public class wg extends g1 {
    public final e1 V;
    public final int W;
    public final l5 X;

    public wg(int i, l5 l5Var) {
        this.V = new e1(0L);
        this.W = i;
        this.X = l5Var;
    }

    public static wg a(Object obj) {
        if (obj instanceof wg) {
            return (wg) obj;
        }
        if (obj != null) {
            return new wg(n1.a(obj));
        }
        return null;
    }

    @Override // com.eidlink.idocr.e.g1, com.eidlink.idocr.e.y0
    public m1 b() {
        z0 z0Var = new z0();
        z0Var.a(this.V);
        z0Var.a(new e1(this.W));
        z0Var.a(this.X);
        return new z2(z0Var);
    }

    public int f() {
        return this.W;
    }

    public l5 g() {
        return this.X;
    }

    public wg(n1 n1Var) {
        this.V = e1.a(n1Var.a(0));
        this.W = e1.a(n1Var.a(1)).k().intValue();
        this.X = l5.a(n1Var.a(2));
    }
}
