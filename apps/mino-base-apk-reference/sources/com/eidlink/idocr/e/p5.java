package com.eidlink.idocr.e;

import java.util.Enumeration;

/* compiled from: SubjectPublicKeyInfo.java */
/* loaded from: classes.dex */
public class p5 extends g1 {
    public l5 V;
    public l2 W;

    public p5(l5 l5Var, y0 y0Var) {
        this.W = new l2(y0Var);
        this.V = l5Var;
    }

    public static p5 a(Object obj) {
        if (obj instanceof p5) {
            return (p5) obj;
        }
        if (obj != null) {
            return new p5(n1.a(obj));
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

    public l5 f() {
        return this.V;
    }

    public l2 g() {
        return this.W;
    }

    public m1 h() {
        return m1.a(this.W.k());
    }

    public p5(l5 l5Var, byte[] bArr) {
        this.W = new l2(bArr);
        this.V = l5Var;
    }

    public p5(n1 n1Var) {
        if (n1Var.k() == 2) {
            Enumeration enumerationJ = n1Var.j();
            this.V = l5.a(enumerationJ.nextElement());
            this.W = l2.a(enumerationJ.nextElement());
            return;
        }
        throw new IllegalArgumentException("Bad sequence size: " + n1Var.k());
    }
}
