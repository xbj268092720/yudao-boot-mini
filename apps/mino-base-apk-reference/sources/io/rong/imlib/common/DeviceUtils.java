package io.rong.imlib.common;

import android.content.Context;
import android.content.SharedPreferences;
import android.net.NetworkInfo;
import android.os.Build;
import android.telephony.TelephonyManager;
import android.text.TextUtils;
import android.util.Base64;
import com.alibaba.sdk.android.oss.signer.SignParameters;
import com.dtf.face.utils.MobileUtil;
import io.agora.base.internal.voiceengine.earmonitor.HardwareEarMonitorUtils;
import io.rong.common.fwlog.FwLog;
import io.rong.common.rlog.RLog;
import java.security.MessageDigest;
import java.security.NoSuchAlgorithmException;
import java.util.Objects;
import java.util.UUID;

/* loaded from: classes2.dex */
public class DeviceUtils {
    private static volatile boolean ALLOW_GET_MCC_MNC = false;
    private static final String DEVICE_UNIQUE_ID = "DEVICE_UNIQUE_ID";
    private static final String DEVICE_UUID = "DEVICE_UUID";
    private static String MCC_MNC = "";
    private static final String TAG = "DeviceUtils";

    public static boolean isBuildVersionBelowAndroidH() {
        return false;
    }

    public static boolean isBuildVersionFromAndroidL() {
        return true;
    }

    public static boolean isBuildVersionFromAndroidM() {
        return true;
    }

    public static boolean isBuildVersionFromAndroidO() {
        return true;
    }

    private DeviceUtils() {
    }

    public static void setAllowGetMccMnc(boolean allowGetMccMnc) {
        ALLOW_GET_MCC_MNC = allowGetMccMnc;
    }

    public static synchronized String getDeviceId(Context context) {
        return getAppDeviceId(context);
    }

    private static String getAppDeviceId(Context context) {
        SharedPreferences sharedPreferences = SharedPreferencesUtils.get(context, RongLibConst.SP_STATISTICS, 0);
        if (sharedPreferences == null) {
            FwLog.info(FwLog.LogTag.L_DEVICE_ID_S, FwLog.param("info", "sp is null"));
            return generateDeviceId();
        }
        String string = sharedPreferences.getString(DEVICE_UUID, "");
        String string2 = sharedPreferences.getString(DEVICE_UNIQUE_ID, "");
        FwLog.info(FwLog.LogTag.L_DEVICE_ID_S, FwLog.param("deviceId", string).add("uniqueId", string2));
        if (TextUtils.isEmpty(string) && TextUtils.isEmpty(string2)) {
            String strGenerateDeviceId = generateDeviceId();
            saveDeviceIdToCache(sharedPreferences, strGenerateDeviceId, UniqueIdUtils.getUniqueId());
            return strGenerateDeviceId;
        }
        if (!TextUtils.isEmpty(string) && TextUtils.isEmpty(string2)) {
            saveDeviceIdToCache(sharedPreferences, "", UniqueIdUtils.getUniqueId());
            return string;
        }
        String uniqueId = UniqueIdUtils.getUniqueId();
        if (TextUtils.isEmpty(uniqueId) || Objects.equals(string2, uniqueId)) {
            return string;
        }
        String strGenerateDeviceId2 = generateDeviceId();
        FwLog.info(FwLog.LogTag.L_DEVICE_ID_S, FwLog.param("deviceId", strGenerateDeviceId2).add("uniqueId", string2).add("newUniqueId", uniqueId).add("info", "uniqueId changed"));
        saveDeviceIdToCache(sharedPreferences, strGenerateDeviceId2, uniqueId);
        return strGenerateDeviceId2;
    }

    private static String generateDeviceId() {
        return UUID.randomUUID().toString().replace("-", "");
    }

    private static void saveDeviceIdToCache(SharedPreferences sp, String deviceId, String uniqueId) {
        SharedPreferences.Editor editorEdit = sp.edit();
        if (!TextUtils.isEmpty(deviceId)) {
            editorEdit.putString(DEVICE_UUID, deviceId);
        }
        if (!TextUtils.isEmpty(uniqueId)) {
            editorEdit.putString(DEVICE_UNIQUE_ID, uniqueId);
        }
        editorEdit.apply();
    }

    public static String ShortMD5(int flags, String... args) throws NoSuchAlgorithmException {
        try {
            StringBuilder sb = new StringBuilder();
            for (String str : args) {
                sb.append(str);
            }
            MessageDigest messageDigest = MessageDigest.getInstance("MD5");
            messageDigest.update(sb.toString().getBytes());
            return new String(Base64.encode(messageDigest.digest(), flags)).replace("=", "").replace("+", "-").replace("/", "_").replace(SignParameters.NEW_LINE, "");
        } catch (Exception unused) {
            return "";
        }
    }

    @Deprecated
    public static String ShortMD5(String... args) {
        return ShortMD5(0, args);
    }

    public static String getPhoneInformation(Context context) {
        String activeNetworkInfoTypeName = NetUtils.getActiveNetworkInfoTypeName(context);
        String str = Build.MANUFACTURER;
        String str2 = Build.MODEL;
        if (str == null) {
            str = "";
        }
        if (str2 == null) {
            str2 = "";
        }
        String strReplace = ((((((((((str + "|") + str2) + "|") + String.valueOf(Build.VERSION.SDK_INT)) + "|") + activeNetworkInfoTypeName) + "|") + "") + "|") + context.getPackageName()).replace("-", "_");
        RLog.i(TAG, "getPhoneInformation.the phone information is: " + strReplace);
        return strReplace;
    }

    public static String getTelephonyNetworkOperator(Context context) {
        if (!ALLOW_GET_MCC_MNC) {
            return "";
        }
        if (!TextUtils.isEmpty(MCC_MNC)) {
            return MCC_MNC;
        }
        if (context == null) {
            return "";
        }
        try {
            TelephonyManager telephonyManager = (TelephonyManager) context.getSystemService("phone");
            if (telephonyManager != null) {
                MCC_MNC = telephonyManager.getNetworkOperator();
            }
        } catch (Exception unused) {
            RLog.e(TAG, "Exception!!!");
        }
        return MCC_MNC;
    }

    public static String getDeviceManufacturer() {
        String strReplace = Build.MANUFACTURER.replace("-", "_");
        return !TextUtils.isEmpty(strReplace) ? HardwareEarMonitorUtils.MANUFACTURER_VIVO.equals(strReplace) ? strReplace.toUpperCase() : strReplace : !TextUtils.isEmpty(getProp("ro.miui.ui.version.name")) ? "Xiaomi" : "";
    }

    public static String getDeviceBandModelVersion() {
        return Build.BRAND + "|" + Build.MODEL + "|" + Build.VERSION.RELEASE;
    }

    public static boolean isEMUI() {
        return Build.MANUFACTURER.equalsIgnoreCase("HUAWEI");
    }

    public static String getNetworkType(Context context) {
        return getNetworkType(NetUtils.getActiveNetworkInfo(context));
    }

    /* JADX WARN: Can't fix incorrect switch cases order, some code will duplicate */
    /* JADX WARN: Removed duplicated region for block: B:21:0x0041  */
    /*
        Code decompiled incorrectly, please refer to instructions dump.
    */
    public static String getNetworkType(NetworkInfo networkInfo) {
        String subtypeName = "none";
        if (networkInfo == null) {
            return "none";
        }
        if (networkInfo.getType() == 1) {
            subtypeName = MobileUtil.NETWORK_WIFI;
        } else if (networkInfo.getType() == 0) {
            subtypeName = networkInfo.getSubtypeName();
            int subtype = networkInfo.getSubtype();
            if (subtype != 20) {
                switch (subtype) {
                    case 1:
                    case 2:
                    case 4:
                    case 7:
                    case 11:
                        subtypeName = MobileUtil.NETWORK_2G;
                        break;
                    case 3:
                    case 5:
                    case 6:
                    case 8:
                    case 9:
                    case 10:
                    case 12:
                    case 14:
                    case 15:
                        subtypeName = MobileUtil.NETWORK_3G;
                        break;
                    case 13:
                        subtypeName = MobileUtil.NETWORK_4G;
                        break;
                    default:
                        if (subtypeName.equalsIgnoreCase("TD-SCDMA") || subtypeName.equalsIgnoreCase("WCDMA") || subtypeName.equalsIgnoreCase("CDMA2000")) {
                        }
                        break;
                }
            } else {
                subtypeName = "5G";
            }
        }
        return subtypeName + NetUtils.getNetWorkInfoString(networkInfo);
    }

    private static String getProp(String propName) throws ClassNotFoundException {
        try {
            Class<?> cls = Class.forName("android.os.SystemProperties");
            return (String) cls.getDeclaredMethod("get", String.class).invoke(cls, propName);
        } catch (Exception e) {
            e.printStackTrace();
            return null;
        }
    }
}
