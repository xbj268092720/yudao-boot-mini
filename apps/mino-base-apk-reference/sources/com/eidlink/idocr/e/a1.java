package com.eidlink.idocr.e;

import com.google.common.primitives.UnsignedBytes;

/* compiled from: ASN1Enumerated.java */
/* loaded from: classes.dex */
public class a1 extends m1 {
    public static a1[] W = new a1[12];
    public final byte[] V;

    public a1(byte[] bArr) {
        if (!mk.b("org.eid_bc.bouncycastle.asn1.allow_unsafe_integer") && e1.b(bArr)) {
            throw new IllegalArgumentException("malformed enumerated");
        }
        this.V = fk.a(bArr);
    }

    public static a1 b(byte[] bArr) {
        if (bArr.length > 1) {
            return new a1(bArr);
        }
        if (bArr.length == 0) {
            throw new IllegalArgumentException("ENUMERATED has zero length");
        }
        int i = bArr[0] & UnsignedBytes.MAX_VALUE;
        a1[] a1VarArr = W;
        if (i >= a1VarArr.length) {
            return new a1(fk.a(bArr));
        }
        a1 a1Var = a1VarArr[i];
        if (a1Var != null) {
            return a1Var;
        }
        a1 a1Var2 = new a1(fk.a(bArr));
        a1VarArr[i] = a1Var2;
        return a1Var2;
    }

    @Override // com.eidlink.idocr.e.m1
    public void a(k1 k1Var) {
        k1Var.a(10, this.V);
    }

    @Override // com.eidlink.idocr.e.m1
    public int f() {
        return v3.a(this.V.length) + 1 + this.V.length;
    }

    @Override // com.eidlink.idocr.e.m1
    public boolean g() {
        return false;
    }

    @Override // com.eidlink.idocr.e.g1
    public int hashCode() {
        return fk.b(this.V);
    }

    @Override // com.eidlink.idocr.e.m1
    public boolean a(m1 m1Var) {
        if (m1Var instanceof a1) {
            return fk.a(this.V, ((a1) m1Var).V);
        }
        return false;
    }
}
