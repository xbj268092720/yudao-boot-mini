package com.eidlink.idocr.e;

import java.util.Vector;

/* compiled from: X500NameBuilder.java */
/* loaded from: classes.dex */
public class f5 {
    public g5 a;
    public Vector b = new Vector();

    public f5(g5 g5Var) {
        this.a = g5Var;
    }

    public f5 a(h1 h1Var, String str) {
        a(h1Var, this.a.a(h1Var, str));
        return this;
    }

    public f5 a(h1 h1Var, y0 y0Var) {
        this.b.addElement(new d5(h1Var, y0Var));
        return this;
    }

    public f5 a(h1[] h1VarArr, String[] strArr) {
        int length = strArr.length;
        y0[] y0VarArr = new y0[length];
        for (int i = 0; i != length; i++) {
            y0VarArr[i] = this.a.a(h1VarArr[i], strArr[i]);
        }
        return a(h1VarArr, y0VarArr);
    }

    public f5 a(h1[] h1VarArr, y0[] y0VarArr) {
        c5[] c5VarArr = new c5[h1VarArr.length];
        for (int i = 0; i != h1VarArr.length; i++) {
            c5VarArr[i] = new c5(h1VarArr[i], y0VarArr[i]);
        }
        return a(c5VarArr);
    }

    public f5 a(c5[] c5VarArr) {
        this.b.addElement(new d5(c5VarArr));
        return this;
    }

    public e5 a() {
        int size = this.b.size();
        d5[] d5VarArr = new d5[size];
        for (int i = 0; i != size; i++) {
            d5VarArr[i] = (d5) this.b.elementAt(i);
        }
        return new e5(this.a, d5VarArr);
    }
}
