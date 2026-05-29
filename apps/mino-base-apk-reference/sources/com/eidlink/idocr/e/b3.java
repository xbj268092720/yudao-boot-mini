package com.eidlink.idocr.e;

import java.util.Enumeration;

/* compiled from: DERSet.java */
/* loaded from: classes.dex */
public class b3 extends p1 {
    public int X;

    public b3() {
        this.X = -1;
    }

    @Override // com.eidlink.idocr.e.m1
    public void a(k1 k1Var) {
        k1 k1VarA = k1Var.a();
        int iN = n();
        k1Var.a(49);
        k1Var.b(iN);
        Enumeration enumerationJ = j();
        while (enumerationJ.hasMoreElements()) {
            k1VarA.a((y0) enumerationJ.nextElement());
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
                iF += ((y0) enumerationJ.nextElement()).b().h().f();
            }
            this.X = iF;
        }
        return this.X;
    }

    public b3(y0 y0Var) {
        super(y0Var);
        this.X = -1;
    }

    public b3(y0[] y0VarArr) {
        super(y0VarArr, true);
        this.X = -1;
    }

    public b3(z0 z0Var, boolean z) {
        super(z0Var, z);
        this.X = -1;
    }
}
