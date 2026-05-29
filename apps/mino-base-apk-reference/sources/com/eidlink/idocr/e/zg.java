package com.eidlink.idocr.e;

import java.math.BigInteger;

/* compiled from: XMSSPrivateKey.java */
/* loaded from: classes.dex */
public class zg extends g1 {
    public final int V;
    public final byte[] W;
    public final byte[] X;
    public final byte[] Y;
    public final byte[] Z;
    public final byte[] a0;

    public zg(int i, byte[] bArr, byte[] bArr2, byte[] bArr3, byte[] bArr4, byte[] bArr5) {
        this.V = i;
        this.W = fk.a(bArr);
        this.X = fk.a(bArr2);
        this.Y = fk.a(bArr3);
        this.Z = fk.a(bArr4);
        this.a0 = fk.a(bArr5);
    }

    public static zg a(Object obj) {
        if (obj instanceof zg) {
            return (zg) obj;
        }
        if (obj != null) {
            return new zg(n1.a(obj));
        }
        return null;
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

    public byte[] f() {
        return fk.a(this.a0);
    }

    public int g() {
        return this.V;
    }

    public byte[] h() {
        return fk.a(this.Y);
    }

    public byte[] i() {
        return fk.a(this.Z);
    }

    public byte[] j() {
        return fk.a(this.X);
    }

    public byte[] k() {
        return fk.a(this.W);
    }

    public zg(n1 n1Var) {
        if (e1.a(n1Var.a(0)).k().equals(BigInteger.valueOf(0L))) {
            if (n1Var.k() != 2 && n1Var.k() != 3) {
                throw new IllegalArgumentException("key sequence wrong size");
            }
            n1 n1VarA = n1.a(n1Var.a(1));
            this.V = e1.a(n1VarA.a(0)).k().intValue();
            this.W = fk.a(i1.a(n1VarA.a(1)).j());
            this.X = fk.a(i1.a(n1VarA.a(2)).j());
            this.Y = fk.a(i1.a(n1VarA.a(3)).j());
            this.Z = fk.a(i1.a(n1VarA.a(4)).j());
            if (n1Var.k() == 3) {
                this.a0 = fk.a(i1.a(t1.a(n1Var.a(2)), true).j());
                return;
            } else {
                this.a0 = null;
                return;
            }
        }
        throw new IllegalArgumentException("unknown version of sequence");
    }
}
