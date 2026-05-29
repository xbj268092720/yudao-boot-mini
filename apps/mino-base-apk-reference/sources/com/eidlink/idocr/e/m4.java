package com.eidlink.idocr.e;

import java.util.Enumeration;

/* compiled from: DataGroupHash.java */
/* loaded from: classes.dex */
public class m4 extends g1 {
    public e1 V;
    public i1 W;

    public m4(n1 n1Var) {
        Enumeration enumerationJ = n1Var.j();
        this.V = e1.a(enumerationJ.nextElement());
        this.W = i1.a(enumerationJ.nextElement());
    }

    public static m4 a(Object obj) {
        if (obj instanceof m4) {
            return (m4) obj;
        }
        if (obj != null) {
            return new m4(n1.a(obj));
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

    public i1 f() {
        return this.W;
    }

    public int g() {
        return this.V.k().intValue();
    }

    public m4(int i, i1 i1Var) {
        this.V = new e1(i);
        this.W = i1Var;
    }
}
