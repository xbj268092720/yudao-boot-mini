package com.eidlink.idocr.e;

import java.util.Enumeration;

/* compiled from: DLSet.java */
/* loaded from: classes.dex */
public class m3 extends p1 {
    public int X;

    public m3() {
        this.X = -1;
    }

    @Override // com.eidlink.idocr.e.m1
    public void a(k1 k1Var) {
        k1 k1VarB = k1Var.b();
        int iN = n();
        k1Var.a(49);
        k1Var.b(iN);
        Enumeration enumerationJ = j();
        while (enumerationJ.hasMoreElements()) {
            k1VarB.a((y0) enumerationJ.nextElement());
        }
    }

    @Override // com.eidlink.idocr.e.m1
    public int f() {
        int iN = n();
        return v3.a(iN) + 1 + iN;
    }

    public final int n() {
        if (this.X < 0) {
            Enumeration enumerationJ = j();
            int iF = 0;
            while (enumerationJ.hasMoreElements()) {
                iF += ((y0) enumerationJ.nextElement()).b().i().f();
            }
            this.X = iF;
        }
        return this.X;
    }

    public m3(y0 y0Var) {
        super(y0Var);
        this.X = -1;
    }

    public m3(z0 z0Var) {
        super(z0Var, false);
        this.X = -1;
    }

    public m3(y0[] y0VarArr) {
        super(y0VarArr, false);
        this.X = -1;
    }
}
