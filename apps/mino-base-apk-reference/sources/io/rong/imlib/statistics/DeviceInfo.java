package io.rong.imlib.statistics;

import android.content.Context;
import android.content.pm.PackageManager;
import android.net.NetworkInfo;
import android.os.Build;
import android.util.DisplayMetrics;
import android.view.Display;
import android.view.WindowManager;
import com.alipay.sdk.m.t.e;
import com.dtf.face.utils.MobileUtil;
import io.rong.common.rlog.RLog;
import io.rong.imlib.RongCoreClient;
import io.rong.imlib.common.NetUtils;
import io.rong.imlib.filetransfer.sse.SSEManager;
import java.io.UnsupportedEncodingException;
import java.net.URLEncoder;
import java.util.Locale;
import java.util.TimeZone;
import org.json.JSONException;
import org.json.JSONObject;

/* loaded from: classes3.dex */
class DeviceInfo {
    static String appVersion;

    static String getCarrier(final Context context) {
        return "";
    }

    static String getOS() {
        return SSEManager.PLATFORM_VALUE;
    }

    DeviceInfo() {
    }

    static String getOSVersion() {
        return Build.VERSION.RELEASE;
    }

    static String getDevice() {
        return Build.MODEL;
    }

    static String getResolution(final Context context) {
        try {
            Display defaultDisplay = ((WindowManager) context.getSystemService("window")).getDefaultDisplay();
            DisplayMetrics displayMetrics = new DisplayMetrics();
            defaultDisplay.getMetrics(displayMetrics);
            return displayMetrics.widthPixels + "x" + displayMetrics.heightPixels;
        } catch (Throwable unused) {
            if (Statistics.sharedInstance().isLoggingEnabled()) {
                RLog.i(Statistics.TAG, "Device resolution cannot be determined");
            }
            return "";
        }
    }

    static String getDensity(final Context context) {
        int i = context.getResources().getDisplayMetrics().densityDpi;
        return i != 120 ? i != 160 ? i != 213 ? i != 240 ? i != 320 ? i != 400 ? i != 480 ? i != 640 ? "MDPI" : "XXXHDPI" : "XXHDPI" : "XMHDPI" : "XHDPI" : "HDPI" : "TVDPI" : "MDPI" : "LDPI";
    }

    static String getNetworkType(final Context context) throws InterruptedException {
        NetworkInfo activeNetworkInfo = NetUtils.getActiveNetworkInfo(context);
        if (activeNetworkInfo != null) {
            if (activeNetworkInfo.getType() == 1) {
                return MobileUtil.NETWORK_WIFI;
            }
            if (activeNetworkInfo.getType() == 0) {
                return "MOBILE";
            }
        }
        return "UNKNOWN";
    }

    static String getLocale() {
        Locale locale = Locale.getDefault();
        return locale.getLanguage() + "_" + locale.getCountry();
    }

    static String getAppVersion(final Context context) {
        try {
            return context.getPackageManager().getPackageInfo(context.getPackageName(), 0).versionName;
        } catch (PackageManager.NameNotFoundException unused) {
            if (Statistics.sharedInstance().isLoggingEnabled()) {
                RLog.i(Statistics.TAG, "No app version found");
            }
            return "1.0";
        }
    }

    static String getMetrics(final Context context) throws JSONException {
        String displayName;
        JSONObject jSONObject = new JSONObject();
        try {
            displayName = TimeZone.getDefault().getDisplayName(false, 0);
        } catch (AssertionError unused) {
            displayName = "";
        }
        String[] strArr = new String[24];
        strArr[0] = e.p;
        strArr[1] = getDevice();
        strArr[2] = "osName";
        strArr[3] = getOS();
        strArr[4] = "osVersion";
        strArr[5] = getOSVersion();
        strArr[6] = "carrier";
        strArr[7] = getCarrier(context);
        strArr[8] = "resolution";
        strArr[9] = getResolution(context);
        strArr[10] = "density";
        strArr[11] = getDensity(context);
        strArr[12] = "locale";
        strArr[13] = getLocale();
        strArr[14] = "appVersion";
        String appVersion2 = appVersion;
        if (appVersion2 == null) {
            appVersion2 = getAppVersion(context);
        }
        strArr[15] = appVersion2;
        strArr[16] = "bundleId";
        strArr[17] = context.getPackageName();
        strArr[18] = SSEManager.SDK_VERSION;
        strArr[19] = RongCoreClient.getVersion();
        strArr[20] = "network";
        strArr[21] = getNetworkType(context);
        strArr[22] = "timeZone";
        strArr[23] = displayName;
        fillJSONIfValuesNotEmpty(jSONObject, strArr);
        String string = jSONObject.toString();
        try {
            return URLEncoder.encode(string, "UTF-8");
        } catch (UnsupportedEncodingException unused2) {
            return string;
        }
    }

    static void fillJSONIfValuesNotEmpty(final JSONObject json, final String... objects) throws JSONException {
        try {
            if (objects.length <= 0 || objects.length % 2 != 0) {
                return;
            }
            for (int i = 0; i < objects.length; i += 2) {
                String str = objects[i];
                String str2 = objects[i + 1];
                if (str2 != null && str2.length() > 0) {
                    json.put(str, str2);
                }
            }
        } catch (JSONException unused) {
        }
    }
}
