package com.alipay.softtee;

import android.content.Context;

/* loaded from: classes.dex */
public class NativeHelper {
    private static final Object LOCK = new Object();
    private static boolean isInited = false;

    public static int init(Context context) {
        int iInitEnv;
        if (isInited) {
            return 0;
        }
        synchronized (LOCK) {
            if (context == null) {
                return 6;
            }
            try {
                iInitEnv = initEnv(context);
            } catch (Throwable unused) {
            }
            if (iInitEnv != 0) {
                return iInitEnv;
            }
            initDir(context.getCacheDir().getAbsolutePath());
            isInited = true;
            return 0;
        }
    }

    private static native void initDir(String str);

    private static native int initEnv(Context context);

    public static native int update(String str);
}
