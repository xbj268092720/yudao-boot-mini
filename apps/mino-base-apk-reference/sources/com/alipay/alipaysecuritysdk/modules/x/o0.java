package com.alipay.alipaysecuritysdk.modules.x;

import java.util.concurrent.ConcurrentHashMap;

/* compiled from: GlobalCache.java */
/* loaded from: classes.dex */
public class o0 {
    public static ConcurrentHashMap<String, String> a = new ConcurrentHashMap<>();

    public static String a(String str, String str2) {
        if (h.d(str2)) {
            return "";
        }
        try {
            String str3 = a.get(b(str, str2));
            return str3 == null ? "" : str3;
        } catch (Throwable unused) {
            return "";
        }
    }

    public static String b(String str, String str2) {
        if (str == null || "".equals(str)) {
            str = "alipayMaster";
        }
        return str + "_" + str2;
    }

    public static boolean a(String str, String str2, String str3) {
        if (!h.d(str2) && !h.d(str3)) {
            try {
                a.put(b(str, str2), str3);
                return true;
            } catch (Throwable unused) {
            }
        }
        return false;
    }
}
