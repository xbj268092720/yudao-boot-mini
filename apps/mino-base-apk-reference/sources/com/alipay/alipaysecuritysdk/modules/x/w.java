package com.alipay.alipaysecuritysdk.modules.x;

import com.alipay.alipaysecuritysdk.common.guard.bridge.CrashGuardJNIBridge;

/* compiled from: CrashGuard.java */
/* loaded from: classes.dex */
public class w {
    public static w a;

    public static w b() {
        if (a == null) {
            synchronized (w.class) {
                if (a == null) {
                    a = new w();
                }
            }
        }
        return a;
    }

    public String a() {
        String crashInfo = CrashGuardJNIBridge.getCrashInfo();
        String str = "CrashGuard getCrashInfo : " + crashInfo;
        return crashInfo;
    }
}
