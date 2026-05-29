package com.eidlink.idocr.e;

import java.math.BigInteger;

/* compiled from: ECPrivateKeyParameters.java */
/* loaded from: classes.dex */
public class i9 extends h9 {
    public BigInteger V;

    public i9(BigInteger bigInteger, g9 g9Var) {
        super(true, g9Var);
        this.V = bigInteger;
    }

    public BigInteger a() {
        return this.V;
    }
}
