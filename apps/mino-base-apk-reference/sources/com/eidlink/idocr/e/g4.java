package com.eidlink.idocr.e;

import java.util.Enumeration;

/* compiled from: SignerInfo.java */
/* loaded from: classes.dex */
public class g4 extends g1 {
    public e1 V;
    public f4 W;
    public l5 X;
    public p1 Y;
    public l5 Z;
    public i1 a0;
    public p1 b0;

    public g4(f4 f4Var, l5 l5Var, p1 p1Var, l5 l5Var2, i1 i1Var, p1 p1Var2) {
        if (f4Var.g()) {
            this.V = new e1(3L);
        } else {
            this.V = new e1(1L);
        }
        this.W = f4Var;
        this.X = l5Var;
        this.Y = p1Var;
        this.Z = l5Var2;
        this.a0 = i1Var;
        this.b0 = p1Var2;
    }

    public static g4 a(Object obj) {
        if (obj instanceof g4) {
            return (g4) obj;
        }
        if (obj != null) {
            return new g4(n1.a(obj));
        }
        return null;
    }

    @Override // com.eidlink.idocr.e.g1, com.eidlink.idocr.e.y0
    public m1 b() {
        z0 z0Var = new z0();
        z0Var.a(this.V);
        z0Var.a(this.W);
        z0Var.a(this.X);
        p1 p1Var = this.Y;
        if (p1Var != null) {
            z0Var.a(new e3(false, 0, p1Var));
        }
        z0Var.a(this.Z);
        z0Var.a(this.a0);
        p1 p1Var2 = this.b0;
        if (p1Var2 != null) {
            z0Var.a(new e3(false, 1, p1Var2));
        }
        return new z2(z0Var);
    }

    public p1 f() {
        return this.Y;
    }

    public l5 g() {
        return this.X;
    }

    public l5 h() {
        return this.Z;
    }

    public i1 i() {
        return this.a0;
    }

    public f4 j() {
        return this.W;
    }

    public e1 k() {
        return this.V;
    }

    public g4(n1 n1Var) {
        Enumeration enumerationJ = n1Var.j();
        this.V = (e1) enumerationJ.nextElement();
        this.W = f4.a(enumerationJ.nextElement());
        this.X = l5.a(enumerationJ.nextElement());
        Object objNextElement = enumerationJ.nextElement();
        if (objNextElement instanceof t1) {
            this.Y = p1.a((t1) objNextElement, false);
            this.Z = l5.a(enumerationJ.nextElement());
        } else {
            this.Y = null;
            this.Z = l5.a(objNextElement);
        }
        this.a0 = i1.a(enumerationJ.nextElement());
        if (enumerationJ.hasMoreElements()) {
            this.b0 = p1.a((t1) enumerationJ.nextElement(), false);
        } else {
            this.b0 = null;
        }
    }
}
