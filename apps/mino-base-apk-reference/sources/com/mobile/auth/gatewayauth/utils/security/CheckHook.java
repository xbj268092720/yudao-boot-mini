package com.mobile.auth.gatewayauth.utils.security;

import com.ali.security.MinosSecurityLoad_714568ed00e79c533b6152d1225bd353;

/* loaded from: classes2.dex */
public class CheckHook {
    private static int a;
    private static int b;

    static {
        MinosSecurityLoad_714568ed00e79c533b6152d1225bd353.SLoad("pns-2.14.14-LogOnlineStandardCuumRelease_alijtca_plus");
        a = -1;
        b = -1;
    }

    public static native synchronized boolean isHookByJar();

    public static native synchronized boolean isHookByStack();
}
