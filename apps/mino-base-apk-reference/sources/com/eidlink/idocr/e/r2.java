package com.eidlink.idocr.e;

/* compiled from: DERGraphicString.java */
/* loaded from: classes.dex */
public class r2 extends m1 implements s1 {
    public final byte[] V;

    public r2(byte[] bArr) {
        this.V = fk.a(bArr);
    }

    @Override // com.eidlink.idocr.e.m1
    public void a(k1 k1Var) {
        k1Var.a(25, this.V);
    }

    @Override // com.eidlink.idocr.e.s1
    public String d() {
        return nk.b(this.V);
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
        if (m1Var instanceof r2) {
            return fk.a(this.V, ((r2) m1Var).V);
        }
        return false;
    }
}
