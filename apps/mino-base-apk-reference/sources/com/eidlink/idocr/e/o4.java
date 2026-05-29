package com.eidlink.idocr.e;

import java.util.Enumeration;

/* compiled from: LDSSecurityObject.java */
/* loaded from: classes.dex */
public class o4 extends g1 implements n4 {
    public e1 V;
    public l5 W;
    public m4[] X;
    public p4 Y;

    public o4(n1 n1Var) {
        this.V = new e1(0L);
        if (n1Var == null || n1Var.k() == 0) {
            throw new IllegalArgumentException("null or empty sequence passed.");
        }
        Enumeration enumerationJ = n1Var.j();
        this.V = e1.a(enumerationJ.nextElement());
        this.W = l5.a(enumerationJ.nextElement());
        n1 n1VarA = n1.a(enumerationJ.nextElement());
        if (this.V.k().intValue() == 1) {
            this.Y = p4.a(enumerationJ.nextElement());
        }
        a(n1VarA.k());
        this.X = new m4[n1VarA.k()];
        for (int i = 0; i < n1VarA.k(); i++) {
            this.X[i] = m4.a(n1VarA.a(i));
        }
    }

    public static o4 a(Object obj) {
        if (obj instanceof o4) {
            return (o4) obj;
        }
        if (obj != null) {
            return new o4(n1.a(obj));
        }
        return null;
    }

    @Override // com.eidlink.idocr.e.g1, com.eidlink.idocr.e.y0
    public m1 b() {
        z0 z0Var = new z0();
        z0Var.a(this.V);
        z0Var.a(this.W);
        z0 z0Var2 = new z0();
        int i = 0;
        while (true) {
            m4[] m4VarArr = this.X;
            if (i >= m4VarArr.length) {
                break;
            }
            z0Var2.a(m4VarArr[i]);
            i++;
        }
        z0Var.a(new z2(z0Var2));
        p4 p4Var = this.Y;
        if (p4Var != null) {
            z0Var.a(p4Var);
        }
        return new z2(z0Var);
    }

    public m4[] f() {
        return this.X;
    }

    public l5 g() {
        return this.W;
    }

    public p4 h() {
        return this.Y;
    }

    public final void a(int i) {
        if (i < 2 || i > 16) {
            throw new IllegalArgumentException("wrong size in DataGroupHashValues : not in (2..16)");
        }
    }

    public o4(l5 l5Var, m4[] m4VarArr) {
        this.V = new e1(0L);
        this.V = new e1(0L);
        this.W = l5Var;
        this.X = m4VarArr;
        a(m4VarArr.length);
    }

    public o4(l5 l5Var, m4[] m4VarArr, p4 p4Var) {
        this.V = new e1(0L);
        this.V = new e1(1L);
        this.W = l5Var;
        this.X = m4VarArr;
        this.Y = p4Var;
        a(m4VarArr.length);
    }
}
