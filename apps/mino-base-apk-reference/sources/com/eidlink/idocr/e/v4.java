package com.eidlink.idocr.e;

import java.util.Enumeration;

/* compiled from: PrivateKeyInfo.java */
/* loaded from: classes.dex */
public class v4 extends g1 {
    public i1 V;
    public l5 W;
    public p1 X;

    public v4(l5 l5Var, y0 y0Var) {
        this(l5Var, y0Var, null);
    }

    public static v4 a(Object obj) {
        if (obj instanceof v4) {
            return (v4) obj;
        }
        if (obj != null) {
            return new v4(n1.a(obj));
        }
        return null;
    }

    @Override // com.eidlink.idocr.e.g1, com.eidlink.idocr.e.y0
    public m1 b() {
        z0 z0Var = new z0();
        z0Var.a(new e1(0L));
        z0Var.a(this.W);
        z0Var.a(this.V);
        p1 p1Var = this.X;
        if (p1Var != null) {
            z0Var.a(new e3(false, 0, p1Var));
        }
        return new z2(z0Var);
    }

    public l5 f() {
        return this.W;
    }

    public y0 g() {
        return m1.a(this.V.j());
    }

    public v4(l5 l5Var, y0 y0Var, p1 p1Var) {
        this.V = new v2(y0Var.b().a("DER"));
        this.W = l5Var;
        this.X = p1Var;
    }

    public v4(n1 n1Var) {
        Enumeration enumerationJ = n1Var.j();
        if (((e1) enumerationJ.nextElement()).k().intValue() == 0) {
            this.W = l5.a(enumerationJ.nextElement());
            this.V = i1.a(enumerationJ.nextElement());
            if (enumerationJ.hasMoreElements()) {
                this.X = p1.a((t1) enumerationJ.nextElement(), false);
                return;
            }
            return;
        }
        throw new IllegalArgumentException("wrong version for private key info");
    }
}
