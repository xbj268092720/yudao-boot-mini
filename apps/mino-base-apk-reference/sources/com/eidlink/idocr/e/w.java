package com.eidlink.idocr.e;

import android.text.TextUtils;
import java.util.UUID;

/* compiled from: EidDeviceUtil.java */
/* loaded from: classes.dex */
public class w {
    public static String a() {
        return null;
    }

    public static String b() {
        StringBuilder sb = new StringBuilder();
        sb.append(System.currentTimeMillis() + "");
        sb.append(UUID.randomUUID().toString().replace("-", ""));
        return r0.b(sb.toString().trim().getBytes()).substring(8, 25).toLowerCase();
    }

    public static String c() {
        StringBuilder sb = new StringBuilder();
        String strB = b();
        if (TextUtils.isEmpty(strB)) {
            strB = UUID.randomUUID().toString().replace("-", "");
        }
        return sb.append(strB).append(v.a(17 - strB.length())).toString();
    }

    public static String d() {
        return null;
    }
}
