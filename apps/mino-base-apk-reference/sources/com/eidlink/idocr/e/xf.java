package com.eidlink.idocr.e;

import java.math.BigInteger;

/* compiled from: GenericPolynomialExtensionField.java */
/* loaded from: classes.dex */
public class xf implements zf {
    public final uf a;
    public final yf b;

    public xf(uf ufVar, yf yfVar) {
        this.a = ufVar;
        this.b = yfVar;
    }

    @Override // com.eidlink.idocr.e.uf
    public int a() {
        return this.a.a() * this.b.b();
    }

    @Override // com.eidlink.idocr.e.uf
    public BigInteger b() {
        return this.a.b();
    }

    @Override // com.eidlink.idocr.e.zf
    public yf c() {
        return this.b;
    }

    public boolean equals(Object obj) {
        if (this == obj) {
            return true;
        }
        if (!(obj instanceof xf)) {
            return false;
        }
        xf xfVar = (xf) obj;
        return this.a.equals(xfVar.a) && this.b.equals(xfVar.b);
    }

    public int hashCode() {
        return this.a.hashCode() ^ ik.a(this.b.hashCode(), 16);
    }
}
