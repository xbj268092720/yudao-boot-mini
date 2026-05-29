package com.eidlink.idocr.e;

import java.io.IOException;

/* compiled from: ASN1ApplicationSpecific.java */
/* loaded from: classes.dex */
public abstract class t0 extends m1 {
    public final boolean V;
    public final int W;
    public final byte[] X;

    public t0(boolean z, int i, byte[] bArr) {
        this.V = z;
        this.W = i;
        this.X = fk.a(bArr);
    }

    @Override // com.eidlink.idocr.e.m1
    public void a(k1 k1Var) throws IOException {
        k1Var.a(this.V ? 96 : 64, this.W, this.X);
    }

    @Override // com.eidlink.idocr.e.m1
    public int f() {
        return v3.b(this.W) + v3.a(this.X.length) + this.X.length;
    }

    @Override // com.eidlink.idocr.e.m1
    public boolean g() {
        return this.V;
    }

    @Override // com.eidlink.idocr.e.g1
    public int hashCode() {
        boolean z = this.V;
        return ((z ? 1 : 0) ^ this.W) ^ fk.b(this.X);
    }

    public int j() {
        return this.W;
    }

    @Override // com.eidlink.idocr.e.m1
    public boolean a(m1 m1Var) {
        if (!(m1Var instanceof t0)) {
            return false;
        }
        t0 t0Var = (t0) m1Var;
        return this.V == t0Var.V && this.W == t0Var.W && fk.a(this.X, t0Var.X);
    }
}
