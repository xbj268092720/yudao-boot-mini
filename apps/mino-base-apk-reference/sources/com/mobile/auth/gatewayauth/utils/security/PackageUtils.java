package com.mobile.auth.gatewayauth.utils.security;

import android.content.Context;
import com.ali.security.MinosSecurityLoad_714568ed00e79c533b6152d1225bd353;

/* loaded from: classes2.dex */
public class PackageUtils {
    private static String a;
    private static String b;
    private static String c;
    private static String d;
    private static final char[] e;

    static {
        MinosSecurityLoad_714568ed00e79c533b6152d1225bd353.SLoad("pns-2.14.14-LogOnlineStandardCuumRelease_alijtca_plus");
        a = null;
        b = null;
        c = null;
        d = null;
        e = new char[]{'0', '1', '2', '3', '4', '5', '6', '7', '8', '9', 'a', 'b', 'c', 'd', 'e', 'f'};
    }

    public static native synchronized String getPackageName(Context context);

    public static native synchronized String getSign(Context context);

    public static native synchronized String getVersionName(Context context);

    public static native String hexdigest(byte[] bArr);

    private static native void setupAppInfo(Context context);
}
