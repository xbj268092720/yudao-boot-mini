package com.eidlink.idocr.e;

/* compiled from: SPHINCS256KeyParams.java */
/* loaded from: classes.dex */
public class vg extends g1 {
    public final e1 V;
    public final l5 W;

    public vg(l5 l5Var) {
        this.V = new e1(0L);
        this.W = l5Var;
    }

    public static final vg a(Object obj) {
        if (obj instanceof vg) {
            return (vg) obj;
        }
        if (obj != null) {
            return new vg(n1.a(obj));
        }
        return null;
    }

    @Override // com.eidlink.idocr.e.g1, com.eidlink.idocr.e.y0
    public m1 b() {
        z0 z0Var = new z0();
        z0Var.a(this.V);
        z0Var.a(this.W);
        return new z2(z0Var);
    }

    public l5 f() {
        return this.W;
    }

    public vg(n1 n1Var) {
        this.V = e1.a(n1Var.a(0));
        this.W = l5.a(n1Var.a(1));
    }
}
