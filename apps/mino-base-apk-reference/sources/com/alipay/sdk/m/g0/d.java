package com.alipay.sdk.m.g0;

import android.content.Context;
import java.util.HashMap;

/* loaded from: classes.dex */
public class d {
    public static synchronized void a(Context context, String str, String str2, String str3) {
        if (!com.alipay.sdk.m.d0.a.a(str)) {
            if (!com.alipay.sdk.m.d0.a.a(str2) && context != null) {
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
}
