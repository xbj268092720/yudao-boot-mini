package com.eidlink.idocr.e;

/* compiled from: LDSVersionInfo.java */
/* loaded from: classes.dex */
public class p4 extends g1 {
    public y2 V;
    public y2 W;

    public p4(String str, String str2) {
        this.V = new y2(str);
        this.W = new y2(str2);
    }

    public static p4 a(Object obj) {
        if (obj instanceof p4) {
            return (p4) obj;
        }
        if (obj != null) {
            return new p4(n1.a(obj));
        }
        return null;
    }

    @Override // com.eidlink.idocr.e.g1, com.eidlink.idocr.e.y0
    public m1 b() {
        z0 z0Var = new z0();
        z0Var.a(this.V);
        z0Var.a(this.W);
        return new z2(z0Var);
    }

    public String f() {
        return this.V.d();
    }

    public String g() {
        return this.W.d();
    }

    public p4(n1 n1Var) {
        if (n1Var.k() == 2) {
            this.V = y2.a(n1Var.a(0));
            this.W = y2.a(n1Var.a(1));
            return;
        }
        throw new IllegalArgumentException("sequence wrong size for LDSVersionInfo");
    }
}
