package com.eidlink.idocr.e;

import java.util.Collections;
import java.util.HashMap;
import java.util.Map;

/* compiled from: WOTSPlusOid.java */
/* loaded from: classes.dex */
public final class yh implements hi {
    public static final Map<String, yh> b;
    public final String a;

    static {
        HashMap map = new HashMap();
        map.put(a("SHA-256", 32, 16, 67), new yh(16777217, "WOTSP_SHA2-256_W16"));
        map.put(a("SHA-512", 64, 16, 131), new yh(33554434, "WOTSP_SHA2-512_W16"));
        map.put(a("SHAKE128", 32, 16, 67), new yh(50331651, "WOTSP_SHAKE128_W16"));
        map.put(a("SHAKE256", 64, 16, 131), new yh(67108868, "WOTSP_SHAKE256_W16"));
        b = Collections.unmodifiableMap(map);
    }

    public yh(int i, String str) {
        this.a = str;
    }

    public static String a(String str, int i, int i2, int i3) {
        if (str != null) {
            return str + "-" + i + "-" + i2 + "-" + i3;
        }
        throw new NullPointerException("algorithmName == null");
    }

    public static yh b(String str, int i, int i2, int i3) {
        if (str != null) {
            return b.get(a(str, i, i2, i3));
        }
        throw new NullPointerException("algorithmName == null");
    }

    public String toString() {
        return this.a;
    }
}
