package com.eidlink.idocr.e;

import java.math.BigInteger;

/* compiled from: XMSSPublicKey.java */
/* loaded from: classes.dex */
public class ah extends g1 {
    public final byte[] V;
    public final byte[] W;

    public ah(byte[] bArr, byte[] bArr2) {
        this.V = fk.a(bArr);
        this.W = fk.a(bArr2);
    }

    public static ah a(Object obj) {
        if (obj instanceof ah) {
            return (ah) obj;
        }
        if (obj != null) {
            return new ah(n1.a(obj));
        }
        return null;
    }

    @Override // com.eidlink.idocr.e.g1, com.eidlink.idocr.e.y0
    public m1 b() {
        z0 z0Var = new z0();
        z0Var.a(new e1(0L));
        z0Var.a(new v2(this.V));
        z0Var.a(new v2(this.W));
        return new z2(z0Var);
    }

    public byte[] f() {
        return fk.a(this.V);
    }

    public byte[] g() {
        return fk.a(this.W);
    }

    public ah(n1 n1Var) {
        if (e1.a(n1Var.a(0)).k().equals(BigInteger.valueOf(0L))) {
            this.V = fk.a(i1.a(n1Var.a(1)).j());
            this.W = fk.a(i1.a(n1Var.a(2)).j());
            return;
        }
        throw new IllegalArgumentException("unknown version of sequence");
    }
}
