package com.eidlink.idocr.e;

/* compiled from: GCMParameters.java */
/* loaded from: classes.dex */
public class c4 extends g1 {
    public byte[] V;
    public int W;

    public c4(byte[] bArr, int i) {
        this.V = fk.a(bArr);
        this.W = i;
    }

    @Override // com.eidlink.idocr.e.g1, com.eidlink.idocr.e.y0
    public m1 b() {
        z0 z0Var = new z0();
        z0Var.a(new v2(this.V));
        int i = this.W;
        if (i != 12) {
            z0Var.a(new e1(i));
        }
        return new z2(z0Var);
    }
}
