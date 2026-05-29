package com.eidlink.idocr.e;

import java.security.SecureRandom;

/* compiled from: ParametersWithRandom.java */
/* loaded from: classes.dex */
public class m9 implements h6 {
    public SecureRandom V;
    public h6 W;

    public m9(h6 h6Var, SecureRandom secureRandom) {
        this.V = secureRandom;
        this.W = h6Var;
    }

    public h6 a() {
        return this.W;
    }

    public SecureRandom b() {
        return this.V;
    }
}
