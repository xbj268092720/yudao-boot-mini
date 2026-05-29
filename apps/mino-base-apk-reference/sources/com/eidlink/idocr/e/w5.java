package com.eidlink.idocr.e;

/* compiled from: X9Curve.java */
/* loaded from: classes.dex */
public class w5 extends g1 implements d6 {
    public ua V;
    public byte[] W;
    public h1 X = null;

    public w5(ua uaVar, byte[] bArr) {
        this.V = uaVar;
        this.W = bArr;
        f();
    }

    @Override // com.eidlink.idocr.e.g1, com.eidlink.idocr.e.y0
    public m1 b() {
        z0 z0Var = new z0();
        if (this.X.equals(d6.i) || this.X.equals(d6.j)) {
            z0Var.a(new a6(this.V.d()).b());
            z0Var.a(new a6(this.V.e()).b());
        }
        byte[] bArr = this.W;
        if (bArr != null) {
            z0Var.a(new l2(bArr));
        }
        return new z2(z0Var);
    }

    public final void f() {
        if (sa.b(this.V)) {
            this.X = d6.i;
        } else {
            if (!sa.a(this.V)) {
                throw new IllegalArgumentException("This type of ECCurve is not implemented");
            }
            this.X = d6.j;
        }
    }
}
