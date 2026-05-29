package com.eidlink.idocr.e;

import java.util.Enumeration;

/* compiled from: SignedData.java */
/* loaded from: classes.dex */
public class e4 extends g1 {
    public static final e1 d0 = new e1(1);
    public static final e1 e0 = new e1(3);
    public static final e1 f0 = new e1(4);
    public static final e1 g0 = new e1(5);
    public e1 V;
    public p1 W;
    public b4 X;
    public p1 Y;
    public p1 Z;
    public p1 a0;
    public boolean b0;
    public boolean c0;

    public e4(p1 p1Var, b4 b4Var, p1 p1Var2, p1 p1Var3, p1 p1Var4) {
        this.V = a(b4Var.g(), p1Var2, p1Var3, p1Var4);
        this.W = p1Var;
        this.X = b4Var;
        this.Y = p1Var2;
        this.Z = p1Var3;
        this.a0 = p1Var4;
        this.c0 = p1Var3 instanceof d2;
        this.b0 = p1Var2 instanceof d2;
    }

    public static e4 a(Object obj) {
        if (obj instanceof e4) {
            return (e4) obj;
        }
        if (obj != null) {
            return new e4(n1.a(obj));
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
            if (this.b0) {
                z0Var.a(new f2(false, 0, p1Var));
            } else {
                z0Var.a(new e3(false, 0, p1Var));
            }
        }
        p1 p1Var2 = this.Z;
        if (p1Var2 != null) {
            if (this.c0) {
                z0Var.a(new f2(false, 1, p1Var2));
            } else {
                z0Var.a(new e3(false, 1, p1Var2));
            }
        }
        z0Var.a(this.a0);
        return new b2(z0Var);
    }

    public p1 f() {
        return this.Y;
    }

    public b4 g() {
        return this.X;
    }

    public p1 h() {
        return this.a0;
    }

    public final e1 a(h1 h1Var, p1 p1Var, p1 p1Var2, p1 p1Var3) {
        boolean z;
        boolean z2;
        boolean z3;
        boolean z4 = false;
        if (p1Var != null) {
            Enumeration enumerationJ = p1Var.j();
            z = false;
            z2 = false;
            z3 = false;
            while (enumerationJ.hasMoreElements()) {
                Object objNextElement = enumerationJ.nextElement();
                if (objNextElement instanceof t1) {
                    t1 t1VarA = t1.a(objNextElement);
                    if (t1VarA.k() == 1) {
                        z2 = true;
                    } else if (t1VarA.k() == 2) {
                        z3 = true;
                    } else if (t1VarA.k() == 3) {
                        z = true;
                    }
                }
            }
        } else {
            z = false;
            z2 = false;
            z3 = false;
        }
        if (z) {
            return new e1(5L);
        }
        if (p1Var2 != null) {
            Enumeration enumerationJ2 = p1Var2.j();
            while (enumerationJ2.hasMoreElements()) {
                if (enumerationJ2.nextElement() instanceof t1) {
                    z4 = true;
                }
            }
        }
        if (z4) {
            return g0;
        }
        if (z3) {
            return f0;
        }
        if (z2) {
            return e0;
        }
        if (a(p1Var3)) {
            return e0;
        }
        if (!a4.a.equals(h1Var)) {
            return e0;
        }
        return d0;
    }

    public e4(n1 n1Var) {
        Enumeration enumerationJ = n1Var.j();
        this.V = e1.a(enumerationJ.nextElement());
        this.W = (p1) enumerationJ.nextElement();
        this.X = b4.a(enumerationJ.nextElement());
        while (enumerationJ.hasMoreElements()) {
            m1 m1Var = (m1) enumerationJ.nextElement();
            if (m1Var instanceof t1) {
                t1 t1Var = (t1) m1Var;
                int iK = t1Var.k();
                if (iK == 0) {
                    this.b0 = t1Var instanceof f2;
                    this.Y = p1.a(t1Var, false);
                } else if (iK == 1) {
                    this.c0 = t1Var instanceof f2;
                    this.Z = p1.a(t1Var, false);
                } else {
                    throw new IllegalArgumentException("unknown tag value " + t1Var.k());
                }
            } else {
                this.a0 = (p1) m1Var;
            }
        }
    }

    public final boolean a(p1 p1Var) {
        Enumeration enumerationJ = p1Var.j();
        while (enumerationJ.hasMoreElements()) {
            if (g4.a(enumerationJ.nextElement()).k().k().intValue() == 3) {
                return true;
            }
        }
        return false;
    }
}
