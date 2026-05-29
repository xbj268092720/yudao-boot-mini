package com.eidlink.idocr.e;

/* compiled from: DEROctetString.java */
/* loaded from: classes.dex */
public class v2 extends i1 {
    public v2(byte[] bArr) {
        super(bArr);
    }

    @Override // com.eidlink.idocr.e.m1
    public void a(k1 k1Var) {
        k1Var.a(4, this.V);
    }

    @Override // com.eidlink.idocr.e.m1
    public int f() {
        return v3.a(this.V.length) + 1 + this.V.length;
    }

    @Override // com.eidlink.idocr.e.m1
    public boolean g() {
        return false;
    }

    public v2(y0 y0Var) {
        super(y0Var.b().a("DER"));
    }
}
