package com.eidlink.idocr.e;

import java.util.Collections;
import java.util.HashMap;
import java.util.Map;

/* compiled from: DefaultXMSSOid.java */
/* loaded from: classes.dex */
public final class sh implements hi {
    public static final Map<String, sh> b;
    public final String a;

    static {
        HashMap map = new HashMap();
        map.put(a("SHA-256", 32, 16, 67, 10), new sh(16777217, "XMSS_SHA2-256_W16_H10"));
        map.put(a("SHA-256", 32, 16, 67, 16), new sh(33554434, "XMSS_SHA2-256_W16_H16"));
        map.put(a("SHA-256", 32, 16, 67, 20), new sh(50331651, "XMSS_SHA2-256_W16_H20"));
        map.put(a("SHA-512", 64, 16, 131, 10), new sh(67108868, "XMSS_SHA2-512_W16_H10"));
        map.put(a("SHA-512", 64, 16, 131, 16), new sh(83886085, "XMSS_SHA2-512_W16_H16"));
        map.put(a("SHA-512", 64, 16, 131, 20), new sh(100663302, "XMSS_SHA2-512_W16_H20"));
        map.put(a("SHAKE128", 32, 16, 67, 10), new sh(117440519, "XMSS_SHAKE128_W16_H10"));
        map.put(a("SHAKE128", 32, 16, 67, 16), new sh(134217736, "XMSS_SHAKE128_W16_H16"));
        map.put(a("SHAKE128", 32, 16, 67, 20), new sh(150994953, "XMSS_SHAKE128_W16_H20"));
        map.put(a("SHAKE256", 64, 16, 131, 10), new sh(167772170, "XMSS_SHAKE256_W16_H10"));
        map.put(a("SHAKE256", 64, 16, 131, 16), new sh(184549387, "XMSS_SHAKE256_W16_H16"));
        map.put(a("SHAKE256", 64, 16, 131, 20), new sh(201326604, "XMSS_SHAKE256_W16_H20"));
        b = Collections.unmodifiableMap(map);
    }

    public sh(int i, String str) {
        this.a = str;
    }

    public static String a(String str, int i, int i2, int i3, int i4) {
        if (str != null) {
            return str + "-" + i + "-" + i2 + "-" + i3 + "-" + i4;
        }
        throw new NullPointerException("algorithmName == null");
    }

    public static sh b(String str, int i, int i2, int i3, int i4) {
        if (str != null) {
            return b.get(a(str, i, i2, i3, i4));
        }
        throw new NullPointerException("algorithmName == null");
    }

    public String toString() {
        return this.a;
    }
}
