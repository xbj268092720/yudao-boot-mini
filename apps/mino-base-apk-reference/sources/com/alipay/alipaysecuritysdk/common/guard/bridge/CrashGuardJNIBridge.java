package com.alipay.alipaysecuritysdk.common.guard.bridge;

import android.content.Context;
import java.util.concurrent.atomic.AtomicBoolean;

/* loaded from: classes.dex */
public class CrashGuardJNIBridge {
    public static AtomicBoolean a;

    static {
        AtomicBoolean atomicBoolean = new AtomicBoolean(false);
        a = atomicBoolean;
        if (atomicBoolean.get()) {
            return;
        }
        try {
            a.set(true);
        } catch (Throwable unused) {
        }
    }

    public static native int clearCrashInfo();

    public static native String getCrashInfo();

    public static native int initCrashGuard(Context context, String str);

    public static native boolean isCrashedBefore();

    public static native int releaseCrashGuard(String str);

    public static native int startCrashGuard(String str);
}
