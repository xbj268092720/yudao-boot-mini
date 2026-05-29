package com.eidlink.idocr.e;

import java.io.IOException;
import java.util.Enumeration;

/* compiled from: BERTaggedObject.java */
/* loaded from: classes.dex */
public class f2 extends t1 {
    public f2(int i, y0 y0Var) {
        super(true, i, y0Var);
    }

    @Override // com.eidlink.idocr.e.m1
    public void a(k1 k1Var) throws IOException {
        Enumeration enumerationJ;
        k1Var.a(160, this.V);
        k1Var.a(128);
        if (!this.W) {
            if (this.X) {
                k1Var.a(this.Y);
            } else {
                y0 y0Var = this.Y;
                if (y0Var instanceof i1) {
                    enumerationJ = y0Var instanceof z1 ? ((z1) y0Var).l() : new z1(((i1) y0Var).j()).l();
                } else if (y0Var instanceof n1) {
                    enumerationJ = ((n1) y0Var).j();
                } else {
                    if (!(y0Var instanceof p1)) {
                        throw new b1("not implemented: " + this.Y.getClass().getName());
                    }
                    enumerationJ = ((p1) y0Var).j();
                }
                while (enumerationJ.hasMoreElements()) {
                    k1Var.a((y0) enumerationJ.nextElement());
                }
            }
        }
        k1Var.a(0);
        k1Var.a(0);
    }

    @Override // com.eidlink.idocr.e.m1
    public int f() {
        int iB;
        if (this.W) {
            return v3.b(this.V) + 1;
        }
        int iF = this.Y.b().f();
        if (this.X) {
            iB = v3.b(this.V) + v3.a(iF);
        } else {
            iF--;
            iB = v3.b(this.V);
        }
        return iB + iF;
    }

    @Override // com.eidlink.idocr.e.m1
    public boolean g() {
        if (this.W || this.X) {
            return true;
        }
        return this.Y.b().h().g();
    }

    public f2(boolean z, int i, y0 y0Var) {
        super(z, i, y0Var);
    }
}
