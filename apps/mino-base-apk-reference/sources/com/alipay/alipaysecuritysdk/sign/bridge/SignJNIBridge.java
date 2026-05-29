package com.alipay.alipaysecuritysdk.sign.bridge;

import com.alipay.alipaysecuritysdk.common.exception.APSecException;
import java.util.concurrent.atomic.AtomicBoolean;

/* loaded from: classes.dex */
public class SignJNIBridge {
    private static AtomicBoolean isLoad;

    static {
        AtomicBoolean atomicBoolean = new AtomicBoolean(false);
        isLoad = atomicBoolean;
        if (atomicBoolean.get()) {
            return;
        }
        try {
            isLoad.set(true);
        } catch (Throwable unused) {
        }
    }

    public static native String getColorInfo(int i, String str, String str2, int i2) throws APSecException;

    public static native String initColorInfo(int i, String str) throws APSecException;

    public static native String preColorInfo(int i, String str) throws APSecException;
}
