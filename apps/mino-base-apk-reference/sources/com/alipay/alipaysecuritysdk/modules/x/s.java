package com.alipay.alipaysecuritysdk.modules.x;

import java.util.HashMap;
import java.util.Map;

/* compiled from: TokenStorageCache.java */
/* loaded from: classes.dex */
public class s {
    public static final Map<String, t> a = new HashMap();

    public static synchronized String a(String str) {
        Map<String, t> map = a;
        if (map.containsKey(str)) {
            String str2 = map.get(str).f;
            if (h.e(str2)) {
                return str2;
            }
        }
        return "";
    }

    public static synchronized String b(String str) {
        Map<String, t> map = a;
        if (map.containsKey(str)) {
            String str2 = map.get(str).d;
            if (h.e(str2)) {
                return str2;
            }
        }
        return "";
    }

    public static synchronized String c(String str) {
        Map<String, t> map = a;
        if (map.containsKey(str)) {
            String str2 = map.get(str).e;
            if (h.e(str2)) {
                return str2;
            }
        }
        return "";
    }

    public static synchronized void d(String str) {
        t tVar = a.get(str);
        if (tVar == null) {
            return;
        }
        String str2 = "apdid     = " + tVar.a;
        String str3 = "hash      = " + tVar.b;
        String str4 = "timestamp = " + tVar.c;
        String str5 = "tid       = " + tVar.d;
        String str6 = "utdid     = " + tVar.e;
        String str7 = "apdidToken     = " + tVar.f;
    }

    public static synchronized void a(String str, String str2) {
        t tVar;
        Map<String, t> map = a;
        if (map.containsKey(str)) {
            tVar = map.get(str);
        } else {
            tVar = new t();
        }
        tVar.f = str2;
        map.put(str, tVar);
    }

    public static void b(String str, String str2) {
        t tVar;
        Map<String, t> map = a;
        if (map.containsKey(str)) {
            tVar = map.get(str);
        } else {
            tVar = new t();
        }
        tVar.d = str2;
        map.put(str, tVar);
    }

    public static void c(String str, String str2) {
        t tVar;
        Map<String, t> map = a;
        if (map.containsKey(str)) {
            tVar = map.get(str);
        } else {
            tVar = new t();
        }
        tVar.e = str2;
        map.put(str, tVar);
    }
}
