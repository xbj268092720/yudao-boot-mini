package com.alipay.alipaysecuritysdk.devicecolor.bridge;

import com.alipay.alipaysecuritysdk.common.exception.APSecException;
import java.util.concurrent.atomic.AtomicBoolean;

/* loaded from: classes.dex */
public class DeviceColorNativeBridge {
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

    public static native String getColorLabel(int i, String str, String str2) throws APSecException;
}
