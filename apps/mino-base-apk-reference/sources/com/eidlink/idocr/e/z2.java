package com.eidlink.idocr.e;

import java.util.Enumeration;

/* compiled from: DERSequence.java */
/* loaded from: classes.dex */
public class z2 extends n1 {
    public int W;

    public z2() {
        this.W = -1;
    }

    @Override // com.eidlink.idocr.e.m1
    public void a(k1 k1Var) {
        k1 k1VarA = k1Var.a();
        int iM = m();
        k1Var.a(48);
        k1Var.b(iM);
        Enumeration enumerationJ = j();
        while (enumerationJ.hasMoreElements()) {
            k1VarA.a((y0) enumerationJ.nextElement());
        }
    }

    @Override // com.eidlink.idocr.e.m1
    public int f() {
        int iM = m();
        return v3.a(iM) + 1 + iM;
    }

    public final int m() {
        if (this.W < 0) {
            Enumeration enumerationJ = j();
            int iF = 0;
            while (enumerationJ.hasMoreElements()) {
                iF += ((y0) enumerationJ.nextElement()).b().h().f();
            }
            this.W = iF;
        }
        return this.W;
    }

    public z2(z0 z0Var) {
        super(z0Var);
        this.W = -1;
    }

    public z2(y0[] y0VarArr) {
        super(y0VarArr);
        this.W = -1;
    }
}
