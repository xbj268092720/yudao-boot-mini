package com.eidlink.idocr.e;

/* compiled from: SignerIdentifier.java */
/* loaded from: classes.dex */
public class f4 extends g1 implements x0 {
    public y0 V;

    public f4(d4 d4Var) {
        this.V = d4Var;
    }

    public static f4 a(Object obj) {
        if (obj == null || (obj instanceof f4)) {
            return (f4) obj;
        }
        if (obj instanceof d4) {
            return new f4((d4) obj);
        }
        if (obj instanceof i1) {
            return new f4((i1) obj);
        }
        if (obj instanceof m1) {
            return new f4((m1) obj);
        }
        throw new IllegalArgumentException("Illegal object in SignerIdentifier: " + obj.getClass().getName());
    }

    @Override // com.eidlink.idocr.e.g1, com.eidlink.idocr.e.y0
    public m1 b() {
        return this.V.b();
    }

    public y0 f() {
        y0 y0Var = this.V;
        return y0Var instanceof t1 ? i1.a((t1) y0Var, false) : y0Var;
    }

    public boolean g() {
        return this.V instanceof t1;
    }

    public f4(i1 i1Var) {
        this.V = new e3(false, 0, i1Var);
    }

    public f4(m1 m1Var) {
        this.V = m1Var;
    }
}
