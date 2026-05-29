package com.alipay.alipaysecuritysdk.modules.x;

import android.content.Context;
import android.content.SharedPreferences;
import java.util.HashMap;

/* compiled from: SecurityStorage.java */
/* loaded from: classes.dex */
public class n0 {
    public static synchronized String a(Context context, String str, String str2) {
        if (context != null) {
            if (!h.d(str) && !h.d(str2)) {
                try {
                    String strA = h.a(context, str, str2, "");
                    if (h.d(strA)) {
                        return null;
                    }
                    return h.a(h.c(), strA);
                } catch (Throwable th) {
                    z.a.e("SEC_SDK-tool", th);
                    return null;
                }
            }
        }
        return null;
    }

    public static synchronized void a(Context context, String str, String str2, String str3) {
        if (h.d(str) || h.d(str2) || context == null) {
            return;
        }
        try {
            String strB = h.b(h.c(), str3);
            HashMap map = new HashMap(1);
            map.put(str2, strB);
            SharedPreferences.Editor editorEdit = context.getSharedPreferences(h.c(str), 0).edit();
            if (editorEdit != null) {
                for (String str4 : map.keySet()) {
                    editorEdit.putString(str4, (String) map.get(str4));
                }
                try {
                    editorEdit.apply();
                } catch (Throwable th) {
                    z.a.e("SEC_SDK-apdid", th);
                }
            }
        } catch (Throwable th2) {
            z.a.e("SEC_SDK-tool", th2);
        }
    }
}
