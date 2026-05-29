package com.ypx.imagepicker.utils;

import android.app.Activity;
import android.content.Context;
import android.graphics.Color;
import android.os.Build;
import com.alipay.alipaysecuritysdk.common.config.Constant;
import io.agora.base.internal.voiceengine.earmonitor.HardwareEarMonitorUtils;
import io.agora.rtc2.internal.AudioRoutingController;

/* loaded from: classes2.dex */
public class PStatusBarUtil {
    private static int statusBarHeight;

    public static boolean hasNotchInScreen(Activity activity) {
        if (Build.VERSION.SDK_INT >= 28) {
            return activity.getWindow().getDecorView().getRootWindowInsets().getDisplayCutout() != null;
        }
        String str = Build.MANUFACTURER;
        if (str != null && str.length() != 0) {
            if (str.equalsIgnoreCase("HUAWEI")) {
                return hasNotchHw(activity);
            }
            if (str.equalsIgnoreCase(HardwareEarMonitorUtils.MANUFACTURER_XIAOMI)) {
                return hasNotchXiaoMi(activity);
            }
            if (str.equalsIgnoreCase(HardwareEarMonitorUtils.MANUFACTURER_OPPO)) {
                return hasNotchOPPO(activity);
            }
            if (str.equalsIgnoreCase(HardwareEarMonitorUtils.MANUFACTURER_VIVO)) {
                return hasNotchVIVO(activity);
            }
        }
        return false;
    }

    public static boolean hasNotchVIVO(Activity activity) throws ClassNotFoundException {
        try {
            Class<?> cls = Class.forName("android.util.FtFeature");
            return ((Boolean) cls.getMethod("isFeatureSupport", Integer.TYPE).invoke(cls, 32)).booleanValue();
        } catch (Exception e) {
            e.printStackTrace();
            return false;
        }
    }

    public static boolean hasNotchOPPO(Activity activity) {
        try {
            return activity.getPackageManager().hasSystemFeature("com.oppo.feature.screen.heteromorphism");
        } catch (Exception e) {
            e.printStackTrace();
            return false;
        }
    }

    public static boolean hasNotchXiaoMi(Activity activity) throws ClassNotFoundException {
        try {
            Class<?> cls = Class.forName("android.os.SystemProperties");
            return ((Integer) cls.getMethod("getInt", String.class, Integer.TYPE).invoke(cls, "ro.miui.notch", 1)).intValue() == 1;
        } catch (Exception e) {
            e.printStackTrace();
            return false;
        }
    }

    public static boolean hasNotchHw(Activity activity) throws ClassNotFoundException {
        try {
            Class<?> clsLoadClass = activity.getClassLoader().loadClass("com.huawei.android.util.HwNotchSizeUtil");
            return ((Boolean) clsLoadClass.getMethod("hasNotchInScreen", new Class[0]).invoke(clsLoadClass, new Object[0])).booleanValue();
        } catch (Exception unused) {
            return false;
        }
    }

    public static void setStatusBar(Activity activity, int i, boolean z, boolean z2) {
        activity.getWindow().addFlags(Integer.MIN_VALUE);
        activity.getWindow().clearFlags(AudioRoutingController.DEVICE_OUT_USB_HEADSET);
        activity.getWindow().setStatusBarColor(i);
        activity.getWindow().getDecorView().setSystemUiVisibility(z2 ? z ? 9472 : 8448 : z ? 1280 : 256);
    }

    public static boolean isDarkColor(int i) {
        return ((int) (((((double) Color.red(i)) * 0.299d) + (((double) Color.green(i)) * 0.587d)) + (((double) Color.blue(i)) * 0.114d))) >= 192;
    }

    public static int getStatusBarHeight(Context context) {
        int i = statusBarHeight;
        if (i != 0) {
            return i;
        }
        try {
            int identifier = context.getResources().getIdentifier("status_bar_height", "dimen", Constant.SDK_OS);
            int dimensionPixelSize = identifier > 0 ? context.getResources().getDimensionPixelSize(identifier) : 0;
            statusBarHeight = dimensionPixelSize;
            return dimensionPixelSize;
        } catch (Exception unused) {
            return PViewSizeUtils.dp(context, 20.0f);
        }
    }

    public static void fullScreenWithCheckNotch(Activity activity, int i) {
        if (hasNotchInScreen(activity)) {
            setStatusBar(activity, i, false, true);
        } else {
            activity.getWindow().setFlags(1024, 1024);
        }
    }

    public static void fullScreen(Activity activity) {
        activity.getWindow().setFlags(1024, 1024);
    }
}
