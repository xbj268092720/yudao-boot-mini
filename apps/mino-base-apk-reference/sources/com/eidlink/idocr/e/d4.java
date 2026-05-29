package com.eidlink.idocr.e;

import java.math.BigInteger;

/* compiled from: IssuerAndSerialNumber.java */
/* loaded from: classes.dex */
public class d4 extends g1 {
    public e5 V;
    public e1 W;

    public d4(n1 n1Var) {
        this.V = e5.a(n1Var.a(0));
        this.W = (e1) n1Var.a(1);
    }

    public static d4 a(Object obj) {
        if (obj instanceof d4) {
            return (d4) obj;
        }
        if (obj != null) {
            return new d4(n1.a(obj));
        }
        return null;
    }

    @Override // com.eidlink.idocr.e.g1, com.eidlink.idocr.e.y0
    public m1 b() {
        z0 z0Var = new z0();
        z0Var.a(this.V);
        z0Var.a(this.W);
        return new z2(z0Var);
    }

    public e5 f() {
        return this.V;
    }

    public e1 g() {
        return this.W;
    }

    public d4(e5 e5Var, BigInteger bigInteger) {
        this.V = e5Var;
        this.W = new e1(bigInteger);
    }
}
