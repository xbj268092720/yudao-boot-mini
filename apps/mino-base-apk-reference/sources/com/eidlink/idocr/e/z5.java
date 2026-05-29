package com.eidlink.idocr.e;

/* compiled from: X9ECPoint.java */
/* loaded from: classes.dex */
public class z5 extends g1 {
    public final i1 V;
    public ua W;
    public xa X;

    public z5(xa xaVar) {
        this(xaVar, false);
    }

    @Override // com.eidlink.idocr.e.g1, com.eidlink.idocr.e.y0
    public m1 b() {
        return this.V;
    }

    public synchronized xa f() {
        if (this.X == null) {
            this.X = this.W.a(this.V.j()).p();
        }
        return this.X;
    }

    public z5(xa xaVar, boolean z) {
        this.X = xaVar.p();
        this.V = new v2(xaVar.a(z));
    }

    public z5(ua uaVar, byte[] bArr) {
        this.W = uaVar;
        this.V = new v2(fk.a(bArr));
    }
}
