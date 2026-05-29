package com.alipay.alipaysecuritysdk.modules.x;

import android.content.Context;
import java.util.UUID;

/* compiled from: SettingsStorage.java */
/* loaded from: classes.dex */
public class r {
    public static String a = "";

    public static String a(Context context, String str, String str2) {
        return n0.a(context, "vkeyid_settings", str + str2);
    }

    public static void a(Context context, String str, String str2, String str3) {
        n0.a(context, "vkeyid_settings", str + str2, str3);
    }

    public static String a(Context context) {
        String str;
        synchronized (r.class) {
            if (h.d(a)) {
                String strA = h.a(context, "alipay_vkey_random", "random", "");
                a = strA;
                if (h.d(strA)) {
                    String strG = h.g(UUID.randomUUID().toString());
                    a = strG;
                    h.b(context, "alipay_vkey_random", "random", strG);
                }
            }
            str = a;
        }
        return str;
    }
}
