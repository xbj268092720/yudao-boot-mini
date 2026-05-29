package com.eidlink.idocr.e;

import java.util.Enumeration;

/* compiled from: LazyEncodedSequence.java */
/* loaded from: classes.dex */
public class s3 extends n1 {
    public byte[] W;

    public s3(byte[] bArr) {
        this.W = bArr;
    }

    @Override // com.eidlink.idocr.e.n1
    public synchronized y0 a(int i) {
        if (this.W != null) {
            m();
        }
        return super.a(i);
    }

    @Override // com.eidlink.idocr.e.m1
    public int f() {
        byte[] bArr = this.W;
        return bArr != null ? v3.a(bArr.length) + 1 + this.W.length : super.i().f();
    }

    @Override // com.eidlink.idocr.e.n1, com.eidlink.idocr.e.m1
    public m1 h() {
        if (this.W != null) {
            m();
        }
        return super.h();
    }

    @Override // com.eidlink.idocr.e.n1, com.eidlink.idocr.e.m1
    public m1 i() {
        if (this.W != null) {
            m();
        }
        return super.i();
    }

    @Override // com.eidlink.idocr.e.n1
    public synchronized Enumeration j() {
        byte[] bArr = this.W;
        if (bArr == null) {
            return super.j();
        }
        return new r3(bArr);
    }

    @Override // com.eidlink.idocr.e.n1
    public synchronized int k() {
        if (this.W != null) {
            m();
        }
        return super.k();
    }

    public final void m() {
        r3 r3Var = new r3(this.W);
        while (r3Var.hasMoreElements()) {
            this.V.addElement(r3Var.nextElement());
        }
        this.W = null;
    }

    @Override // com.eidlink.idocr.e.m1
    public void a(k1 k1Var) {
        byte[] bArr = this.W;
        if (bArr != null) {
            k1Var.a(48, bArr);
        } else {
            super.i().a(k1Var);
        }
    }
}
