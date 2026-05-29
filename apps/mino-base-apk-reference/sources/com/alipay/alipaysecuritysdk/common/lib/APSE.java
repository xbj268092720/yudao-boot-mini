package com.alipay.alipaysecuritysdk.common.lib;

import com.alipay.alipaysecuritysdk.modules.x.z;
import java.util.concurrent.atomic.AtomicBoolean;

/* loaded from: classes.dex */
public class APSE {
    public static AtomicBoolean a = new AtomicBoolean(false);
    public static APSE b = null;

    static {
        try {
            System.loadLibrary("APSE_8.0.0");
        } catch (Throwable th) {
            z.a.e("SEC_SDK-apdid", "load libAPSE_8.0.0.so failed", th);
        }
    }
}
