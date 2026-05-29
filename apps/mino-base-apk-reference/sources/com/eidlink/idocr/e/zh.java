package com.eidlink.idocr.e;

/* compiled from: WOTSPlusParameters.java */
/* loaded from: classes.dex */
public final class zh {
    public final hi a;
    public final k6 b;
    public final int c;
    public final int d;
    public final int e;
    public final int f;
    public final int g;

    public zh(k6 k6Var) {
        if (k6Var == null) {
            throw new NullPointerException("digest == null");
        }
        this.b = k6Var;
        int iA = mi.a(k6Var);
        this.c = iA;
        this.d = 16;
        int iCeil = (int) Math.ceil((iA * 8) / mi.a(16));
        this.f = iCeil;
        int iFloor = ((int) Math.floor(mi.a((16 - 1) * iCeil) / mi.a(16))) + 1;
        this.g = iFloor;
        int i = iCeil + iFloor;
        this.e = i;
        yh yhVarB = yh.b(k6Var.getAlgorithmName(), iA, 16, i);
        this.a = yhVarB;
        if (yhVarB == null) {
            throw new IllegalArgumentException("cannot find OID for digest algorithm: " + k6Var.getAlgorithmName());
        }
    }

    public k6 a() {
        return this.b;
    }

    public int b() {
        return this.c;
    }

    public int c() {
        return this.e;
    }

    public int d() {
        return this.d;
    }
}
