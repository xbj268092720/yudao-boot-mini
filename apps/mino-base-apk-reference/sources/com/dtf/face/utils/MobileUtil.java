package com.dtf.face.utils;

import android.app.ActivityManager;
import android.content.Context;
import android.content.pm.PackageManager;
import android.content.res.Configuration;
import android.content.res.Resources;
import android.net.ConnectivityManager;
import android.net.NetworkInfo;
import android.provider.Settings;
import android.telephony.TelephonyManager;
import android.text.TextUtils;
import android.util.DisplayMetrics;
import androidx.media3.extractor.text.ttml.TtmlNode;
import com.dtf.face.ToygerConfig;
import com.dtf.face.api.IDTFacade;
import com.dtf.face.config.IConstValues;
import com.dtf.face.log.MemoryService;
import com.dtf.face.log.RecordService;
import java.util.Locale;

/* loaded from: classes.dex */
public class MobileUtil {
    public static final String NETWORK_2G = "2G";
    public static final String NETWORK_3G = "3G";
    public static final String NETWORK_4G = "4G";
    public static final String NETWORK_MOBILE = "Mobile";
    public static final String NETWORK_NONE = "None";
    public static final String NETWORK_WIFI = "WIFI";

    public static Resources createLocalizedResource(Context context, String str) {
        String str2;
        if (context == null) {
            return null;
        }
        try {
            if (str.contains("-")) {
                String[] strArrSplit = str.split("-");
                String str3 = strArrSplit[0];
                str2 = strArrSplit[1];
                str = str3;
            } else {
                str2 = "";
            }
            RecordService.getInstance().recordEvent(4, "zimLan", "status", "create", IConstValues.LANGUAGE, str, TtmlNode.TAG_REGION, str2);
            Configuration configuration = new Configuration(context.getResources().getConfiguration());
            configuration.setLocale(new Locale(str, str2));
            return context.createConfigurationContext(configuration).getResources();
        } catch (Throwable unused) {
            return null;
        }
    }

    public static int dp2px(Context context, float f) {
        if (context != null) {
            try {
                return Math.round((context.getResources().getDisplayMetrics().densityDpi / 160.0f) * f);
            } catch (Throwable unused) {
            }
        }
        return (int) f;
    }

    public static String getAppName(Context context) {
        try {
            PackageManager packageManager = context.getPackageManager();
            if (packageManager != null) {
                return packageManager.getApplicationLabel(packageManager.getApplicationInfo(context.getPackageName(), 0)).toString();
            }
        } catch (Throwable th) {
            RecordService.getInstance().recordException(th);
        }
        return "";
    }

    public static String getDisplayMetrix(Context context) {
        if (context == null) {
            return "";
        }
        DisplayMetrics displayMetrics = context.getResources().getDisplayMetrics();
        return displayMetrics.widthPixels + "*" + displayMetrics.heightPixels;
    }

    public static String getLanguage(Context context) {
        if (context == null) {
            return IDTFacade.ZIM_EXT_PARAMS_LAN_VAL_EN;
        }
        Locale locale = context.getResources().getConfiguration().locale;
        return (locale.toLanguageTag().toUpperCase().contains("TW") || locale.getDisplayCountry().equalsIgnoreCase("中國")) ? "TW" : locale.getLanguage();
    }

    public static MemoryService.MemoryInfo getMemoryInfo(String str) {
        ActivityManager activityManager = (ActivityManager) ToygerConfig.getInstance().getContext().getSystemService("activity");
        MemoryService.MemoryInfo memoryInfo = new MemoryService.MemoryInfo(str);
        activityManager.getMemoryInfo(memoryInfo);
        memoryInfo.setThreadCount(Thread.getAllStackTraces().size());
        return memoryInfo;
    }

    public static String getMobileLan() {
        Locale locale = Locale.getDefault();
        return locale != null ? locale.getDisplayLanguage() : "";
    }

    public static String getNetworkType(Context context) {
        ConnectivityManager connectivityManager;
        NetworkInfo activeNetworkInfo;
        int networkType;
        NetworkInfo.State state;
        if (context == null || (connectivityManager = (ConnectivityManager) context.getSystemService("connectivity")) == null || (activeNetworkInfo = connectivityManager.getActiveNetworkInfo()) == null || !activeNetworkInfo.isAvailable()) {
            return NETWORK_NONE;
        }
        NetworkInfo networkInfo = connectivityManager.getNetworkInfo(1);
        if (networkInfo != null && (state = networkInfo.getState()) != null && (state == NetworkInfo.State.CONNECTED || state == NetworkInfo.State.CONNECTING)) {
            return NETWORK_WIFI;
        }
        TelephonyManager telephonyManager = (TelephonyManager) context.getSystemService("phone");
        if (telephonyManager != null) {
            try {
                networkType = telephonyManager.getNetworkType();
            } catch (Throwable unused) {
            }
        } else {
            networkType = 0;
        }
        switch (networkType) {
        }
        return NETWORK_NONE;
    }

    public static String getOperatorName(Context context) {
        TelephonyManager telephonyManager;
        if (context != null && (telephonyManager = (TelephonyManager) context.getSystemService("phone")) != null) {
            try {
                return telephonyManager.getSimOperatorName();
            } catch (Exception unused) {
            }
        }
        return "";
    }

    public static boolean isTalkBackOn(Context context) {
        if (context == null) {
            return false;
        }
        TextUtils.SimpleStringSplitter simpleStringSplitter = new TextUtils.SimpleStringSplitter(':');
        String string = Settings.Secure.getString(context.getApplicationContext().getContentResolver(), "enabled_accessibility_services");
        if (string != null) {
            simpleStringSplitter.setString(string);
            while (simpleStringSplitter.hasNext()) {
                String next = simpleStringSplitter.next();
                if (next.contains("TalkBackService") || next.contains("ScreenReaderService")) {
                    return true;
                }
            }
        }
        return false;
    }

    public static String getSystemLanguage() {
        try {
            return Locale.getDefault().toLanguageTag();
        } catch (Throwable unused) {
            return "";
        }
    }

    public static String getSystemLanguageWithoutRegion() {
        String languageTag;
        try {
            languageTag = Locale.getDefault().toLanguageTag();
        } catch (Throwable unused) {
            languageTag = "";
        }
        return (StringUtil.isNullorEmpty(languageTag) || languageTag.split("-").length <= 2) ? languageTag : languageTag.substring(0, languageTag.lastIndexOf("-"));
    }
}
