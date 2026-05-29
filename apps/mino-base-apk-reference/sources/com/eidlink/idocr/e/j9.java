package com.eidlink.idocr.e;

/* compiled from: ECPublicKeyParameters.java */
/* loaded from: classes.dex */
public class j9 extends h9 {
    public final xa V;

    public j9(xa xaVar, g9 g9Var) {
        super(false, g9Var);
        this.V = a(xaVar);
    }

    public final xa a(xa xaVar) {
        if (xaVar == null) {
            throw new IllegalArgumentException("point has null value");
        }
        if (xaVar.l()) {
            throw new IllegalArgumentException("point at infinity");
        }
        xa xaVarP = xaVar.p();
        if (xaVarP.n()) {
            return xaVarP;
        }
        throw new IllegalArgumentException("point not on curve");
    }

    public xa a() {
        return this.V;
    }
}
