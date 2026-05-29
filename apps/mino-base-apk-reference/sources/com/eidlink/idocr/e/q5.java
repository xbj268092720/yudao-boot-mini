package com.eidlink.idocr.e;

import java.math.BigInteger;

/* compiled from: TBSCertificate.java */
/* loaded from: classes.dex */
public class q5 extends g1 {
    public n1 V;
    public e1 W;

    public q5(n1 n1Var) {
        int i;
        boolean z;
        boolean z2;
        this.V = n1Var;
        if (n1Var.a(0) instanceof t1) {
            this.W = e1.a((t1) n1Var.a(0), true);
            i = 0;
        } else {
            this.W = new e1(0L);
            i = -1;
        }
        if (this.W.k().equals(BigInteger.valueOf(0L))) {
            z2 = false;
            z = true;
        } else if (this.W.k().equals(BigInteger.valueOf(1L))) {
            z = false;
            z2 = true;
        } else {
            if (!this.W.k().equals(BigInteger.valueOf(2L))) {
                throw new IllegalArgumentException("version number not recognised");
            }
            z = false;
            z2 = false;
        }
        e1.a(n1Var.a(i + 1));
        l5.a(n1Var.a(i + 2));
        e5.a(n1Var.a(i + 3));
        n1 n1Var2 = (n1) n1Var.a(i + 4);
        r5.a(n1Var2.a(0));
        r5.a(n1Var2.a(1));
        e5.a(n1Var.a(i + 5));
        int i2 = i + 6;
        p5.a(n1Var.a(i2));
        int iK = (n1Var.k() - i2) - 1;
        if (iK != 0 && z) {
            throw new IllegalArgumentException("version 1 certificate contains extra data");
        }
        while (iK > 0) {
            t1 t1Var = (t1) n1Var.a(i2 + iK);
            int iK2 = t1Var.k();
            if (iK2 == 1) {
                l2.a(t1Var, false);
            } else if (iK2 == 2) {
                l2.a(t1Var, false);
            } else if (iK2 != 3) {
                continue;
            } else {
                if (z2) {
                    throw new IllegalArgumentException("version 2 certificate cannot contain extensions");
                }
                o5.a(n1.a(t1Var, true));
            }
            iK--;
        }
    }

    public static q5 a(Object obj) {
        if (obj instanceof q5) {
            return (q5) obj;
        }
        if (obj != null) {
            return new q5(n1.a(obj));
        }
        return null;
    }

    @Override // com.eidlink.idocr.e.g1, com.eidlink.idocr.e.y0
    public m1 b() {
        return this.V;
    }
}
