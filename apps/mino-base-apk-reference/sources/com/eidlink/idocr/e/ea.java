package com.eidlink.idocr.e;

import java.security.spec.AlgorithmParameterSpec;
import java.util.HashMap;
import java.util.Map;

/* compiled from: GOST28147WrapParameterSpec.java */
/* loaded from: classes.dex */
public class ea implements AlgorithmParameterSpec {
    public static Map c;
    public byte[] a;
    public byte[] b;

    static {
        HashMap map = new HashMap();
        c = map;
        map.put(h4.b, "E-A");
        c.put(h4.c, "E-B");
        c.put(h4.d, "E-C");
        c.put(h4.e, "E-D");
    }

    public byte[] a() {
        return fk.a(this.b);
    }

    public byte[] b() {
        return fk.a(this.a);
    }
}
