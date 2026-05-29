package com.eidlink.idocr.e;

import java.util.Enumeration;
import java.util.Hashtable;

/* compiled from: NISTNamedCurves.java */
/* loaded from: classes.dex */
public class q4 {
    public static final Hashtable a = new Hashtable();
    public static final Hashtable b = new Hashtable();

    static {
        a("B-571", z4.F);
        a("B-409", z4.D);
        a("B-283", z4.n);
        a("B-233", z4.t);
        a("B-163", z4.l);
        a("K-571", z4.E);
        a("K-409", z4.C);
        a("K-283", z4.m);
        a("K-233", z4.s);
        a("K-163", z4.b);
        a("P-521", z4.B);
        a("P-384", z4.A);
        a("P-256", z4.H);
        a("P-224", z4.z);
        a("P-192", z4.G);
    }

    public static void a(String str, h1 h1Var) {
        a.put(str, h1Var);
        b.put(h1Var, str);
    }

    public static x5 a(String str) {
        h1 h1Var = (h1) a.get(nk.d(str));
        if (h1Var != null) {
            return a(h1Var);
        }
        return null;
    }

    public static x5 a(h1 h1Var) {
        return y4.a(h1Var);
    }

    public static Enumeration a() {
        return a.keys();
    }
}
