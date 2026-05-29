package com.eidlink.idocr.e;

/* compiled from: X962Parameters.java */
/* loaded from: classes.dex */
public class v5 extends g1 implements x0 {
    public m1 V;

    public v5(m1 m1Var) {
        this.V = m1Var;
    }

    public static v5 a(Object obj) {
        if (obj == null || (obj instanceof v5)) {
            return (v5) obj;
        }
        if (obj instanceof m1) {
            return new v5((m1) obj);
        }
        if (!(obj instanceof byte[])) {
            throw new IllegalArgumentException("unknown object in getInstance()");
        }
        try {
            return new v5(m1.a((byte[]) obj));
        } catch (Exception e) {
            throw new IllegalArgumentException("unable to parse encoded data: " + e.getMessage());
        }
    }

    @Override // com.eidlink.idocr.e.g1, com.eidlink.idocr.e.y0
    public m1 b() {
        return this.V;
    }

    public m1 f() {
        return this.V;
    }

    public boolean g() {
        return this.V instanceof h1;
    }
}
