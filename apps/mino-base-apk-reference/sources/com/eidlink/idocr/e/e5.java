package com.eidlink.idocr.e;

import java.util.Enumeration;

/* compiled from: X500Name.java */
/* loaded from: classes.dex */
public class e5 extends g1 implements x0 {
    public static g5 Z = i5.M;
    public boolean V;
    public int W;
    public g5 X;
    public d5[] Y;

    public e5(n1 n1Var) {
        this(Z, n1Var);
    }

    public static e5 a(Object obj) {
        if (obj instanceof e5) {
            return (e5) obj;
        }
        if (obj != null) {
            return new e5(n1.a(obj));
        }
        return null;
    }

    @Override // com.eidlink.idocr.e.g1, com.eidlink.idocr.e.y0
    public m1 b() {
        return new z2(this.Y);
    }

    @Override // com.eidlink.idocr.e.g1
    public boolean equals(Object obj) {
        if (obj == this) {
            return true;
        }
        if (!(obj instanceof e5) && !(obj instanceof n1)) {
            return false;
        }
        if (b().equals(((y0) obj).b())) {
            return true;
        }
        try {
            return this.X.a(this, new e5(n1.a((Object) ((y0) obj).b())));
        } catch (Exception unused) {
            return false;
        }
    }

    public d5[] f() {
        d5[] d5VarArr = this.Y;
        int length = d5VarArr.length;
        d5[] d5VarArr2 = new d5[length];
        System.arraycopy(d5VarArr, 0, d5VarArr2, 0, length);
        return d5VarArr2;
    }

    @Override // com.eidlink.idocr.e.g1
    public int hashCode() {
        if (this.V) {
            return this.W;
        }
        this.V = true;
        int iB = this.X.b(this);
        this.W = iB;
        return iB;
    }

    public String toString() {
        return this.X.a(this);
    }

    public e5(g5 g5Var, n1 n1Var) {
        this.X = g5Var;
        this.Y = new d5[n1Var.k()];
        Enumeration enumerationJ = n1Var.j();
        int i = 0;
        while (enumerationJ.hasMoreElements()) {
            this.Y[i] = d5.a(enumerationJ.nextElement());
            i++;
        }
    }

    public e5(d5[] d5VarArr) {
        this(Z, d5VarArr);
    }

    public e5(g5 g5Var, d5[] d5VarArr) {
        this.Y = d5VarArr;
        this.X = g5Var;
    }

    public e5(String str) {
        this(Z, str);
    }

    public e5(g5 g5Var, String str) {
        this(g5Var.a(str));
        this.X = g5Var;
    }
}
