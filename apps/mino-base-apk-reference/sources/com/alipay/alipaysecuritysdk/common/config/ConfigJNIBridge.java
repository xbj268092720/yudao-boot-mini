package com.alipay.alipaysecuritysdk.common.config;

import java.util.concurrent.atomic.AtomicBoolean;

/* loaded from: classes.dex */
public class ConfigJNIBridge {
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

    public static native int initConfigData(String str);

    public static native int refreshConfigData(String str);
}
