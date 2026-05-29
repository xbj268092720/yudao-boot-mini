package com.eidlink.idocr.e;

import android.content.Context;
import android.content.SharedPreferences;
import android.text.TextUtils;

/* compiled from: EidSpUtils.java */
/* loaded from: classes.dex */
public class e0 {
    public static String a = "eid_19234_device_81354_date";
    public static String b = null;
    public static String c = "tag_travel_token";

    public static String a() {
        if (!TextUtils.isEmpty(b)) {
            b0.a("getDeviceId:" + b, b0.c);
            return b;
        }
        try {
            if (s.k != null) {
                SharedPreferences sharedPreferences = s.k.getSharedPreferences("eid_26948_device_13467_date", 0);
                b0.a("getDeviceId:" + sharedPreferences.getString(a, ""), b0.c);
                return sharedPreferences.getString(a, "");
            }
        } catch (Exception e) {
            b0.a(e);
        }
        b0.a("getDeviceId:空", b0.c);
        return "";
    }

    public static void b(String str) {
        try {
            b = str;
            if (s.k != null) {
                SharedPreferences.Editor editorEdit = s.k.getSharedPreferences("eid_26948_device_13467_date", 0).edit();
                editorEdit.putString(a, str);
                editorEdit.commit();
            }
            b0.a("setDeviceId:" + str, b0.c);
        } catch (Exception e) {
            b0.a(e);
        }
    }

    public static void a(String str) {
        b(str);
    }

    public static void a(Context context, String str, Object obj) {
        String simpleName = obj.getClass().getSimpleName();
        SharedPreferences.Editor editorEdit = context.getSharedPreferences("eidlink_token_date", 0).edit();
        if ("String".equals(simpleName)) {
            editorEdit.putString(str, (String) obj);
        } else if ("Integer".equals(simpleName)) {
            editorEdit.putInt(str, ((Integer) obj).intValue());
        } else if ("Boolean".equals(simpleName)) {
            editorEdit.putBoolean(str, ((Boolean) obj).booleanValue());
        } else if ("Float".equals(simpleName)) {
            editorEdit.putFloat(str, ((Float) obj).floatValue());
        } else if ("Long".equals(simpleName)) {
            editorEdit.putLong(str, ((Long) obj).longValue());
        }
        editorEdit.commit();
    }

    public static String a(Context context, String str) {
        return context.getSharedPreferences("eidlink_token_date", 0).getString(str, "");
    }
}
