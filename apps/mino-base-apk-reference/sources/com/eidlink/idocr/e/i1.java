package com.eidlink.idocr.e;

import java.io.ByteArrayInputStream;
import java.io.IOException;
import java.io.InputStream;

/* compiled from: ASN1OctetString.java */
/* loaded from: classes.dex */
public abstract class i1 extends m1 implements j1 {
    public byte[] V;

    public i1(byte[] bArr) {
        if (bArr == null) {
            throw new NullPointerException("string cannot be null");
        }
        this.V = bArr;
    }

    public static i1 a(t1 t1Var, boolean z) {
        m1 m1VarJ = t1Var.j();
        return (z || (m1VarJ instanceof i1)) ? a((Object) m1VarJ) : z1.a(n1.a((Object) m1VarJ));
    }

    @Override // com.eidlink.idocr.e.j1
    public InputStream c() {
        return new ByteArrayInputStream(this.V);
    }

    @Override // com.eidlink.idocr.e.m1
    public m1 h() {
        return new v2(this.V);
    }

    @Override // com.eidlink.idocr.e.g1
    public int hashCode() {
        return fk.b(j());
    }

    @Override // com.eidlink.idocr.e.m1
    public m1 i() {
        return new v2(this.V);
    }

    public byte[] j() {
        return this.V;
    }

    public String toString() {
        return "#" + nk.b(rk.a(this.V));
    }

    public static i1 a(Object obj) {
        if (obj != null && !(obj instanceof i1)) {
            if (obj instanceof byte[]) {
                try {
                    return a((Object) m1.a((byte[]) obj));
                } catch (IOException e) {
                    throw new IllegalArgumentException("failed to construct OCTET STRING from byte[]: " + e.getMessage());
                }
            }
            if (obj instanceof y0) {
                m1 m1VarB = ((y0) obj).b();
                if (m1VarB instanceof i1) {
                    return (i1) m1VarB;
                }
            }
            throw new IllegalArgumentException("illegal object in getInstance: " + obj.getClass().getName());
        }
        return (i1) obj;
    }

    @Override // com.eidlink.idocr.e.m1
    public boolean a(m1 m1Var) {
        if (m1Var instanceof i1) {
            return fk.a(this.V, ((i1) m1Var).V);
        }
        return false;
    }

    @Override // com.eidlink.idocr.e.p3
    public m1 a() {
        return b();
    }
}
