package com.eidlink.idocr.e;

import java.util.Collections;
import java.util.HashMap;
import java.util.Map;

/* compiled from: DefaultXMSSMTOid.java */
/* loaded from: classes.dex */
public final class rh implements hi {
    public static final Map<String, rh> b;
    public final String a;

    static {
        HashMap map = new HashMap();
        map.put(a("SHA-256", 32, 16, 67, 20, 2), new rh(16777217, "XMSSMT_SHA2-256_W16_H20_D2"));
        map.put(a("SHA-256", 32, 16, 67, 20, 4), new rh(16777217, "XMSSMT_SHA2-256_W16_H20_D4"));
        map.put(a("SHA-256", 32, 16, 67, 40, 2), new rh(16777217, "XMSSMT_SHA2-256_W16_H40_D2"));
        map.put(a("SHA-256", 32, 16, 67, 40, 2), new rh(16777217, "XMSSMT_SHA2-256_W16_H40_D4"));
        map.put(a("SHA-256", 32, 16, 67, 40, 4), new rh(16777217, "XMSSMT_SHA2-256_W16_H40_D8"));
        map.put(a("SHA-256", 32, 16, 67, 60, 8), new rh(16777217, "XMSSMT_SHA2-256_W16_H60_D3"));
        map.put(a("SHA-256", 32, 16, 67, 60, 6), new rh(16777217, "XMSSMT_SHA2-256_W16_H60_D6"));
        map.put(a("SHA-256", 32, 16, 67, 60, 12), new rh(16777217, "XMSSMT_SHA2-256_W16_H60_D12"));
        map.put(a("SHA2-512", 64, 16, 131, 20, 2), new rh(16777217, "XMSSMT_SHA2-512_W16_H20_D2"));
        map.put(a("SHA2-512", 64, 16, 131, 20, 4), new rh(16777217, "XMSSMT_SHA2-512_W16_H20_D4"));
        map.put(a("SHA2-512", 64, 16, 131, 40, 2), new rh(16777217, "XMSSMT_SHA2-512_W16_H40_D2"));
        map.put(a("SHA2-512", 64, 16, 131, 40, 4), new rh(16777217, "XMSSMT_SHA2-512_W16_H40_D4"));
        map.put(a("SHA2-512", 64, 16, 131, 40, 8), new rh(16777217, "XMSSMT_SHA2-512_W16_H40_D8"));
        map.put(a("SHA2-512", 64, 16, 131, 60, 3), new rh(16777217, "XMSSMT_SHA2-512_W16_H60_D3"));
        map.put(a("SHA2-512", 64, 16, 131, 60, 6), new rh(16777217, "XMSSMT_SHA2-512_W16_H60_D6"));
        map.put(a("SHA2-512", 64, 16, 131, 60, 12), new rh(16777217, "XMSSMT_SHA2-512_W16_H60_D12"));
        map.put(a("SHAKE128", 32, 16, 67, 20, 2), new rh(16777217, "XMSSMT_SHAKE128_W16_H20_D2"));
        map.put(a("SHAKE128", 32, 16, 67, 20, 4), new rh(16777217, "XMSSMT_SHAKE128_W16_H20_D4"));
        map.put(a("SHAKE128", 32, 16, 67, 40, 2), new rh(16777217, "XMSSMT_SHAKE128_W16_H40_D2"));
        map.put(a("SHAKE128", 32, 16, 67, 40, 4), new rh(16777217, "XMSSMT_SHAKE128_W16_H40_D4"));
        map.put(a("SHAKE128", 32, 16, 67, 40, 8), new rh(16777217, "XMSSMT_SHAKE128_W16_H40_D8"));
        map.put(a("SHAKE128", 32, 16, 67, 60, 3), new rh(16777217, "XMSSMT_SHAKE128_W16_H60_D3"));
        map.put(a("SHAKE128", 32, 16, 67, 60, 6), new rh(16777217, "XMSSMT_SHAKE128_W16_H60_D6"));
        map.put(a("SHAKE128", 32, 16, 67, 60, 12), new rh(16777217, "XMSSMT_SHAKE128_W16_H60_D12"));
        map.put(a("SHAKE256", 64, 16, 131, 20, 2), new rh(16777217, "XMSSMT_SHAKE256_W16_H20_D2"));
        map.put(a("SHAKE256", 64, 16, 131, 20, 4), new rh(16777217, "XMSSMT_SHAKE256_W16_H20_D4"));
        map.put(a("SHAKE256", 64, 16, 131, 40, 2), new rh(16777217, "XMSSMT_SHAKE256_W16_H40_D2"));
        map.put(a("SHAKE256", 64, 16, 131, 40, 4), new rh(16777217, "XMSSMT_SHAKE256_W16_H40_D4"));
        map.put(a("SHAKE256", 64, 16, 131, 40, 8), new rh(16777217, "XMSSMT_SHAKE256_W16_H40_D8"));
        map.put(a("SHAKE256", 64, 16, 131, 60, 3), new rh(16777217, "XMSSMT_SHAKE256_W16_H60_D3"));
        map.put(a("SHAKE256", 64, 16, 131, 60, 6), new rh(16777217, "XMSSMT_SHAKE256_W16_H60_D6"));
        map.put(a("SHAKE256", 64, 16, 131, 60, 12), new rh(16777217, "XMSSMT_SHAKE256_W16_H60_D12"));
        b = Collections.unmodifiableMap(map);
    }

    public rh(int i, String str) {
        this.a = str;
    }

    public static String a(String str, int i, int i2, int i3, int i4, int i5) {
        if (str != null) {
            return str + "-" + i + "-" + i2 + "-" + i3 + "-" + i4 + "-" + i5;
        }
        throw new NullPointerException("algorithmName == null");
    }

    public static rh b(String str, int i, int i2, int i3, int i4, int i5) {
        if (str != null) {
            return b.get(a(str, i, i2, i3, i4, i5));
        }
        throw new NullPointerException("algorithmName == null");
    }

    public String toString() {
        return this.a;
    }
}
