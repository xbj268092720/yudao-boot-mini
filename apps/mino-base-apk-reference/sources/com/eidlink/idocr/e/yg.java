package com.eidlink.idocr.e;

/* compiled from: XMSSMTPrivateKey.java */
/* loaded from: classes.dex */
public class yg extends g1 {
    public final int V;
    public final byte[] W;
    public final byte[] X;
    public final byte[] Y;
    public final byte[] Z;
    public final byte[] a0;

    public yg(int i, byte[] bArr, byte[] bArr2, byte[] bArr3, byte[] bArr4, byte[] bArr5) {
        this.V = i;
        this.W = fk.a(bArr);
        this.X = fk.a(bArr2);
        this.Y = fk.a(bArr3);
        this.Z = fk.a(bArr4);
        this.a0 = fk.a(bArr5);
    }

    @Override // com.eidlink.idocr.e.g1, com.eidlink.idocr.e.y0
    public m1 b() {
        z0 z0Var = new z0();
        z0Var.a(new e1(0L));
        z0 z0Var2 = new z0();
        z0Var2.a(new e1(this.V));
        z0Var2.a(new v2(this.W));
        z0Var2.a(new v2(this.X));
        z0Var2.a(new v2(this.Y));
        z0Var2.a(new v2(this.Z));
        z0Var.a(new z2(z0Var2));
        z0Var.a(new e3(true, 0, new v2(this.a0)));
        return new z2(z0Var);
    }
}
