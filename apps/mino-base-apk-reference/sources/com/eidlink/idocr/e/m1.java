package com.eidlink.idocr.e;

import java.io.IOException;

/* compiled from: ASN1Primitive.java */
/* loaded from: classes.dex */
public abstract class m1 extends g1 {
    public static m1 a(byte[] bArr) throws IOException {
        d1 d1Var = new d1(bArr);
        try {
            m1 m1VarD = d1Var.d();
            if (d1Var.available() == 0) {
                return m1VarD;
            }
            throw new IOException("Extra data detected in stream");
        } catch (ClassCastException unused) {
            throw new IOException("cannot recognise object in stream");
        }
    }

    public abstract void a(k1 k1Var);

    public abstract boolean a(m1 m1Var);

    @Override // com.eidlink.idocr.e.g1, com.eidlink.idocr.e.y0
    public m1 b() {
        return this;
    }

    @Override // com.eidlink.idocr.e.g1
    public final boolean equals(Object obj) {
        if (this == obj) {
            return true;
        }
        return (obj instanceof y0) && a(((y0) obj).b());
    }

    public abstract int f();

    public abstract boolean g();

    public m1 h() {
        return this;
    }

    public m1 i() {
        return this;
    }
}
