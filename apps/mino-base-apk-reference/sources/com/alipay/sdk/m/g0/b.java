package com.alipay.sdk.m.g0;

import java.io.File;

/* loaded from: classes.dex */
public class b {
    public static String a(String str) {
        String strA;
        try {
            strA = f.a(str);
        } catch (Throwable unused) {
            strA = "";
        }
        return com.alipay.sdk.m.d0.a.a(strA) ? c.a(".SystemConfig" + File.separator + str) : strA;
    }

    public static void a(String str, String str2) {
        try {
            f.a(str, str2);
        } catch (Throwable unused) {
        }
        if (c.a()) {
            c.a(".SystemConfig" + File.separator + str, str2);
        }
    }
}
