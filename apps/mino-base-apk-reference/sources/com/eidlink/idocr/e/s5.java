package com.eidlink.idocr.e;

import org.jmrtd.lds.SignedDataUtil;

/* compiled from: X509ObjectIdentifiers.java */
/* loaded from: classes.dex */
public interface s5 {
    public static final h1 a = new h1("2.5.4.3").l();
    public static final h1 b = new h1("2.5.4.6").l();
    public static final h1 c = new h1("2.5.4.7").l();
    public static final h1 d = new h1("2.5.4.8").l();
    public static final h1 e = new h1("2.5.4.10").l();
    public static final h1 f = new h1("2.5.4.11").l();
    public static final h1 g = new h1("2.5.4.20").l();
    public static final h1 h = new h1("2.5.4.41").l();
    public static final h1 i = new h1("2.5.4.97").l();
    public static final h1 j = new h1(SignedDataUtil.IEEE_P1363_SHA1_OID).l();
    public static final h1 k;
    public static final h1 l;
    public static final h1 m;
    public static final h1 n;

    static {
        new h1("1.3.36.3.2.1").l();
        new h1("1.3.36.3.3.1.2").l();
        new h1("2.5.8.1.1").l();
        h1 h1Var = new h1("1.3.6.1.5.5.7");
        k = h1Var;
        h1Var.b("1");
        new h1("2.5.29");
        h1 h1VarB = h1Var.b("48");
        l = h1VarB;
        m = h1VarB.b("2").l();
        n = h1VarB.b("1").l();
    }
}
