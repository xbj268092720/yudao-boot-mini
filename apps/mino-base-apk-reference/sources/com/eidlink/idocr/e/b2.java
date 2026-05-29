package com.eidlink.idocr.e;

import java.util.Enumeration;

/* compiled from: BERSequence.java */
/* loaded from: classes.dex */
public class b2 extends n1 {
    public b2() {
    }

    @Override // com.eidlink.idocr.e.m1
    public void a(k1 k1Var) {
        k1Var.a(48);
        k1Var.a(128);
        Enumeration enumerationJ = j();
        while (enumerationJ.hasMoreElements()) {
            k1Var.a((y0) enumerationJ.nextElement());
        }
        k1Var.a(0);
        k1Var.a(0);
    }

    @Override // com.eidlink.idocr.e.m1
    public int f() {
        Enumeration enumerationJ = j();
        int iF = 0;
        while (enumerationJ.hasMoreElements()) {
            iF += ((y0) enumerationJ.nextElement()).b().f();
        }
        return iF + 2 + 2;
    }

    public b2(y0 y0Var) {
        super(y0Var);
    }

    public b2(z0 z0Var) {
        super(z0Var);
    }
}
