package com.eidlink.idocr.e;

/* compiled from: Certificate.java */
/* loaded from: classes.dex */
public class m5 extends g1 {
    public n1 V;

    public m5(n1 n1Var) {
        this.V = n1Var;
        if (n1Var.k() != 3) {
            throw new IllegalArgumentException("sequence wrong size for a certificate");
        }
        q5.a(n1Var.a(0));
        l5.a(n1Var.a(1));
        l2.a(n1Var.a(2));
    }

    public static m5 a(Object obj) {
        if (obj instanceof m5) {
            return (m5) obj;
        }
        if (obj != null) {
            return new m5(n1.a(obj));
        }
        return null;
    }

    @Override // com.eidlink.idocr.e.g1, com.eidlink.idocr.e.y0
    public m1 b() {
        return this.V;
    }
}
