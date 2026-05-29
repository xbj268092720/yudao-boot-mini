package com.alipay.sdk.m.g0;

import android.content.Context;
import java.util.HashMap;

/* loaded from: classes.dex */
public class a {
    public static String a(Context context, String str, String str2) {
        String strB;
        synchronized (a.class) {
            String strB2 = null;
            if (context != null) {
                try {
                    if (!com.alipay.sdk.m.d0.a.a(str) && !com.alipay.sdk.m.d0.a.a(str2)) {
                        try {
                            strB = e.b(context, str, str2, "");
                        } catch (Throwable unused) {
                        }
                        if (com.alipay.sdk.m.d0.a.a(strB)) {
                            return null;
                        }
                        strB2 = com.alipay.sdk.m.e0.c.b(com.alipay.sdk.m.e0.c.a(), strB);
                        return strB2;
                    }
                } catch (Throwable th) {
                    throw th;
                }
            }
            return null;
        }
    }

    public static void a(Context context, String str, String str2, String str3) {
        synchronized (a.class) {
            if (com.alipay.sdk.m.d0.a.a(str) || com.alipay.sdk.m.d0.a.a(str2) || context == null) {
                return;
            }
            try {
                String strA = com.alipay.sdk.m.e0.c.a(com.alipay.sdk.m.e0.c.a(), str3);
                HashMap map = new HashMap();
                map.put(str2, strA);
                e.a(context, str, map);
            } catch (Throwable unused) {
            }
        }
    }
}
