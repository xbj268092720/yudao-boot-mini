package com.eidlink.idocr.e;

/* compiled from: RainbowPublicKey.java */
/* loaded from: classes.dex */
public class ug extends g1 {
    public e1 V;
    public h1 W;
    public e1 X;
    public byte[][] Y;
    public byte[][] Z;
    public byte[] a0;

    public ug(n1 n1Var) {
        if (n1Var.a(0) instanceof e1) {
            this.V = e1.a(n1Var.a(0));
        } else {
            this.W = h1.a(n1Var.a(0));
        }
        this.X = e1.a(n1Var.a(1));
        n1 n1VarA = n1.a(n1Var.a(2));
        this.Y = new byte[n1VarA.k()][];
        for (int i = 0; i < n1VarA.k(); i++) {
            this.Y[i] = i1.a(n1VarA.a(i)).j();
        }
        n1 n1Var2 = (n1) n1Var.a(3);
        this.Z = new byte[n1Var2.k()][];
        for (int i2 = 0; i2 < n1Var2.k(); i2++) {
            this.Z[i2] = i1.a(n1Var2.a(i2)).j();
        }
        this.a0 = i1.a(((n1) n1Var.a(4)).a(0)).j();
    }

    public static ug a(Object obj) {
        if (obj instanceof ug) {
            return (ug) obj;
        }
        if (obj != null) {
            return new ug(n1.a(obj));
        }
        return null;
    }

    @Override // com.eidlink.idocr.e.g1, com.eidlink.idocr.e.y0
    public m1 b() {
        z0 z0Var = new z0();
        e1 e1Var = this.V;
        if (e1Var != null) {
            z0Var.a(e1Var);
        } else {
            z0Var.a(this.W);
        }
        z0Var.a(this.X);
        z0 z0Var2 = new z0();
        int i = 0;
        int i2 = 0;
        while (true) {
            byte[][] bArr = this.Y;
            if (i2 >= bArr.length) {
                break;
            }
            z0Var2.a(new v2(bArr[i2]));
            i2++;
        }
        z0Var.a(new z2(z0Var2));
        z0 z0Var3 = new z0();
        while (true) {
            byte[][] bArr2 = this.Z;
            if (i >= bArr2.length) {
                z0Var.a(new z2(z0Var3));
                z0 z0Var4 = new z0();
                z0Var4.a(new v2(this.a0));
                z0Var.a(new z2(z0Var4));
                return new z2(z0Var);
            }
            z0Var3.a(new v2(bArr2[i]));
            i++;
        }
    }

    public short[][] f() {
        return lh.a(this.Y);
    }

    public short[] g() {
        return lh.a(this.a0);
    }

    public short[][] h() {
        return lh.a(this.Z);
    }

    public int i() {
        return this.X.k().intValue();
    }

    public ug(int i, short[][] sArr, short[][] sArr2, short[] sArr3) {
        this.V = new e1(0L);
        this.X = new e1(i);
        this.Y = lh.a(sArr);
        this.Z = lh.a(sArr2);
        this.a0 = lh.a(sArr3);
    }
}
