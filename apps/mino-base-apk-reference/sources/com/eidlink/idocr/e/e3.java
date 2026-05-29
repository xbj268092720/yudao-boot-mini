package com.eidlink.idocr.e;

import java.io.IOException;

/* compiled from: DERTaggedObject.java */
/* loaded from: classes.dex */
public class e3 extends t1 {
    public static final byte[] Z = new byte[0];

    public e3(boolean z, int i, y0 y0Var) {
        super(z, i, y0Var);
    }

    @Override // com.eidlink.idocr.e.m1
    public void a(k1 k1Var) throws IOException {
        if (this.W) {
            k1Var.a(160, this.V, Z);
            return;
        }
        m1 m1VarH = this.Y.b().h();
        if (!this.X) {
            k1Var.a(m1VarH.g() ? 160 : 128, this.V);
            k1Var.a(m1VarH);
        } else {
            k1Var.a(160, this.V);
            k1Var.b(m1VarH.f());
            k1Var.a((y0) m1VarH);
        }
    }

    @Override // com.eidlink.idocr.e.m1
    public int f() {
        int iB;
        if (this.W) {
            return v3.b(this.V) + 1;
        }
        int iF = this.Y.b().h().f();
        if (this.X) {
            iB = v3.b(this.V) + v3.a(iF);
        } else {
            iF--;
            iB = v3.b(this.V);
        }
        return iB + iF;
    }

    @Override // com.eidlink.idocr.e.m1
    public boolean g() {
        if (this.W || this.X) {
            return true;
        }
        return this.Y.b().h().g();
    }

    public e3(int i, y0 y0Var) {
        super(true, i, y0Var);
    }
}
