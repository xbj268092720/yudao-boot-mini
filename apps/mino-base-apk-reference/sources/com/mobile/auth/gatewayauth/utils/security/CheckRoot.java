package com.mobile.auth.gatewayauth.utils.security;

import com.ali.security.MinosSecurityLoad_714568ed00e79c533b6152d1225bd353;

/* loaded from: classes2.dex */
public class CheckRoot {
    private static String LOG_TAG;

    static {
        MinosSecurityLoad_714568ed00e79c533b6152d1225bd353.SLoad("pns-2.14.14-LogOnlineStandardCuumRelease_alijtca_plus");
        LOG_TAG = "CheckRoot";
    }

    private static native boolean checkDeviceDebuggable();

    private static native boolean checkRootPathSU();

    private static native boolean checkSuperuserApk();

    public static native String isDeviceRooted();
}
