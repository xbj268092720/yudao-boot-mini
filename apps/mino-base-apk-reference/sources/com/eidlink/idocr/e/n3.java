package com.eidlink.idocr.e;

import java.io.IOException;

/* compiled from: DLTaggedObject.java */
/* loaded from: classes.dex */
public class n3 extends t1 {
    public static final byte[] Z = new byte[0];

    public n3(boolean z, int i, y0 y0Var) {
        super(z, i, y0Var);
    }

    @Override // com.eidlink.idocr.e.m1
    public void a(k1 k1Var) throws IOException {
        if (this.W) {
            k1Var.a(160, this.V, Z);
            return;
        }
        m1 m1VarI = this.Y.b().i();
        if (!this.X) {
            k1Var.a(m1VarI.g() ? 160 : 128, this.V);
            k1Var.a(m1VarI);
        } else {
            k1Var.a(160, this.V);
            k1Var.b(m1VarI.f());
            k1Var.a((y0) m1VarI);
        }
    }

    @Override // com.eidlink.idocr.e.m1
    public int f() {
        int iB;
        if (this.W) {
            return v3.b(this.V) + 1;
        }
        int iF = this.Y.b().i().f();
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
        return this.Y.b().i().g();
    }
}
