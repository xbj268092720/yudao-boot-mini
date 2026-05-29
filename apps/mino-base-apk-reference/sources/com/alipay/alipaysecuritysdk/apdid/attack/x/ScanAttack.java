package com.alipay.alipaysecuritysdk.apdid.attack.x;

import android.content.Context;
import java2jni_do_not_delete_this.java2jni_do_not_delete_this_library_APSE_1J;
import org.json.JSONArray;

/* loaded from: classes.dex */
public class ScanAttack {
    public static int CHECK_ALL = -1;
    public static int CHECK_DEBUG = 2;
    public static int CHECK_HOOK = 1;
    public static int CHECK_PROXY = 8;
    public static int CHECK_ROM = 16;
    public static int CHECK_VIRTUAL = 4;
    public static int MODE_DETAIL = 1;
    public static int MODE_SIMPLE;
    private static volatile ScanAttack mInstance;

    static {
        java2jni_do_not_delete_this_library_APSE_1J.loadLibrary();
    }

    private ScanAttack() {
    }

    public static native boolean cy1(Context context);

    public static native boolean cy2(Context context);

    public static native boolean cy3(Context context);

    public static native ScanAttack getInstance();

    public static native JSONArray methodToNative();

    public static native boolean scanPackage(Context context, String str);

    public static native String vir1(Context context);

    public static native boolean xp1(Context context);

    public static native boolean xp2(Context context);

    public static native String xp3(Context context);

    public static native String xp4(Context context);

    public static native boolean xp5(Context context);

    public static native boolean xp6(Context context);
}
