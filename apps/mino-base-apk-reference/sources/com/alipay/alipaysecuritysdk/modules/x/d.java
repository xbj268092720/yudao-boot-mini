package com.alipay.alipaysecuritysdk.modules.x;

import android.content.Context;
import android.net.ConnectivityManager;
import android.net.NetworkInfo;
import android.os.Build;
import com.dtf.face.utils.MobileUtil;
import java.io.File;

/* compiled from: EnvironmentCollector.java */
/* loaded from: classes.dex */
public class d {
    public static d a = new d();

    public static String a() {
        return Build.DISPLAY;
    }

    public static String b() {
        return Build.TAGS;
    }

    public static String c() {
        return Build.VERSION.INCREMENTAL;
    }

    public static String d() {
        return Build.VERSION.RELEASE;
    }

    public static String e() {
        return Build.VERSION.SDK;
    }

    public static String f() {
        return a("gsm.sim.state", "");
    }

    public static String g() {
        return a("gsm.sim.state.2", "");
    }

    public static String h() {
        return a("ro.kernel.qemu", "0");
    }

    public static String i() {
        return Build.BOARD;
    }

    public static String j() {
        return Build.BRAND;
    }

    public static String k() {
        return Build.DEVICE;
    }

    public static String l() {
        return Build.MANUFACTURER;
    }

    public static String m() {
        return Build.MODEL;
    }

    public static String n() {
        return Build.PRODUCT;
    }

    public static String o() {
        return a("sys.usb.state", "");
    }

    public static String p() {
        return a("wifi.interface", "");
    }

    public static boolean q() {
        try {
            if (Build.HARDWARE.contains("goldfish") || Build.PRODUCT.contains("sdk")) {
                return true;
            }
            return Build.FINGERPRINT.contains("generic");
        } catch (Exception e) {
            z.a.e("SEC_SDK-tool", e);
            return false;
        }
    }

    public static boolean r() {
        String[] strArr = {"/system/bin/su", "/system/xbin/su", "/system/sbin/su", "/su/bin/su", "/su/xbin/su", "/sbin/su", "/usr/bin/su", "/vendor/bin/su", "/sbin/su", "/data/local/xbin/su", "/data/local/bin/su", "/system/sd/xbin/su", "/system/bin/failsafe/su", "/data/local/su"};
        for (int i = 0; i < 14; i++) {
            try {
            } catch (Exception e) {
                z.a.e("SEC_SDK-tool", e);
            }
            if (new File(strArr[i]).exists()) {
                return true;
            }
        }
        return false;
    }

    public static String a(Context context) {
        try {
            ConnectivityManager connectivityManager = (ConnectivityManager) context.getSystemService("connectivity");
            NetworkInfo activeNetworkInfo = connectivityManager.getActiveNetworkInfo();
            if (activeNetworkInfo == null || !activeNetworkInfo.isConnected()) {
                return "";
            }
            String typeName = connectivityManager.getActiveNetworkInfo().getTypeName();
            return typeName == null ? false : typeName.equalsIgnoreCase(MobileUtil.NETWORK_WIFI) ? MobileUtil.NETWORK_WIFI : connectivityManager.getActiveNetworkInfo().getExtraInfo();
        } catch (Exception e) {
            z.a.e("SEC_SDK-tool", e);
            return "";
        }
    }

    public static String a(String str, String str2) {
        try {
            return (String) Class.forName("android.os.SystemProperties").getMethod("get", String.class, String.class).invoke(null, str, str2);
        } catch (Exception e) {
            z.a.e("SEC_SDK-tool", e);
            return str2;
        }
    }
}
