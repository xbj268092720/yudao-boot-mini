package com.eidlink.idocr.e;

/* compiled from: DigestUtil.java */
/* loaded from: classes.dex */
public class oj {
    public static k6 a(h1 h1Var) {
        if (h1Var.equals(r4.c)) {
            return new i7();
        }
        if (h1Var.equals(r4.e)) {
            return new l7();
        }
        if (h1Var.equals(r4.g)) {
            return new m7(128);
        }
        if (h1Var.equals(r4.h)) {
            return new m7(256);
        }
        throw new IllegalArgumentException("unrecognized digest OID: " + h1Var);
    }
}
