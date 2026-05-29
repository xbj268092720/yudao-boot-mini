package io.rong.imlib.statistics;

import android.app.ActivityManager;
import android.content.Context;
import android.content.Intent;
import android.content.IntentFilter;
import android.content.pm.FeatureInfo;
import android.media.AudioManager;
import android.os.Build;
import android.os.Environment;
import android.os.StatFs;
import androidx.core.internal.view.SupportMenu;
import com.alibaba.sdk.android.oss.signer.SignParameters;
import com.nirvana.tools.logger.cache.db.DBHelpTool;
import com.tencent.mm.opensdk.constants.ConstantsAPI;
import io.rong.common.SystemUtils;
import io.rong.common.rlog.RLog;
import io.rong.common.rlog.RLogConfig;
import io.rong.imlib.common.NetUtils;
import io.rong.imlib.statistics.Statistics;
import java.io.IOException;
import java.io.RandomAccessFile;
import java.util.ArrayList;
import java.util.HashMap;
import java.util.Iterator;
import java.util.Map;
import java.util.regex.Matcher;
import java.util.regex.Pattern;
import org.json.JSONException;
import org.json.JSONObject;

/* loaded from: classes3.dex */
public class CrashDetails {
    private static final String TAG = "CrashDetails";
    private static ArrayList<String> logs = new ArrayList<>();
    private static int startTime = Statistics.RCStatisticsHelper.currentTimestamp();
    private static Map<String, String> customSegments = null;
    private static boolean inBackground = true;
    private static long totalMemory = 0;

    /* JADX WARN: Removed duplicated region for block: B:37:0x005e A[EXC_TOP_SPLITTER, SYNTHETIC] */
    /*
        Code decompiled incorrectly, please refer to instructions dump.
    */
    private static long getTotalRAM() throws Throwable {
        RandomAccessFile randomAccessFile;
        Throwable th;
        IOException e;
        if (totalMemory == 0) {
            try {
                try {
                    randomAccessFile = new RandomAccessFile("/proc/meminfo", "r");
                    try {
                        try {
                            Matcher matcher = Pattern.compile("(\\d+)").matcher(randomAccessFile.readLine());
                            String strGroup = "";
                            while (matcher.find()) {
                                strGroup = matcher.group(1);
                            }
                            randomAccessFile.close();
                            totalMemory = Long.parseLong(strGroup) / ConstantsAPI.AppSupportContentFlag.MMAPP_SUPPORT_XLS;
                            randomAccessFile.close();
                        } catch (IOException e2) {
                            e = e2;
                            RLog.e(TAG, "getTotalRAM", e);
                            if (randomAccessFile != null) {
                                randomAccessFile.close();
                            }
                            return totalMemory;
                        }
                    } catch (Throwable th2) {
                        th = th2;
                        if (randomAccessFile != null) {
                            try {
                                randomAccessFile.close();
                            } catch (IOException e3) {
                                RLog.e(TAG, "getTotalRAM", e3);
                            }
                        }
                        throw th;
                    }
                } catch (IOException e4) {
                    RLog.e(TAG, "getTotalRAM", e4);
                }
            } catch (IOException e5) {
                randomAccessFile = null;
                e = e5;
            } catch (Throwable th3) {
                randomAccessFile = null;
                th = th3;
                if (randomAccessFile != null) {
                }
                throw th;
            }
        }
        return totalMemory;
    }

    static void inForeground() {
        inBackground = false;
    }

    static void inBackground() {
        inBackground = true;
    }

    static String isInBackground() {
        return Boolean.toString(inBackground);
    }

    static void addLog(String record) {
        logs.add(record);
    }

    static String getLogs() {
        StringBuilder sb = new StringBuilder();
        Iterator<String> it = logs.iterator();
        while (it.hasNext()) {
            sb.append(it.next()).append(SignParameters.NEW_LINE);
        }
        logs.clear();
        return sb.toString();
    }

    static void setCustomSegments(Map<String, String> segments) {
        HashMap map = new HashMap();
        customSegments = map;
        map.putAll(segments);
    }

    static JSONObject getCustomSegments() {
        Map<String, String> map = customSegments;
        if (map == null || map.isEmpty()) {
            return null;
        }
        return new JSONObject(customSegments);
    }

    static String getManufacturer() {
        return Build.MANUFACTURER;
    }

    static String getCpu() {
        return Build.SUPPORTED_ABIS[0];
    }

    static String getOpenGL(Context context) {
        FeatureInfo[] systemAvailableFeatures = context.getPackageManager().getSystemAvailableFeatures();
        if (systemAvailableFeatures != null && systemAvailableFeatures.length > 0) {
            for (FeatureInfo featureInfo : systemAvailableFeatures) {
                if (featureInfo.name == null) {
                    return featureInfo.reqGlEsVersion != 0 ? Integer.toString((featureInfo.reqGlEsVersion & SupportMenu.CATEGORY_MASK) >> 16) : "1";
                }
            }
        }
        return "1";
    }

    static String getRamCurrent(Context context) {
        ActivityManager.MemoryInfo memoryInfo = new ActivityManager.MemoryInfo();
        ((ActivityManager) context.getSystemService("activity")).getMemoryInfo(memoryInfo);
        return Long.toString(getTotalRAM() - (memoryInfo.availMem / RLogConfig.DEFAULT_MAX_SIZE));
    }

    static String getRamTotal(Context context) {
        return Long.toString(getTotalRAM());
    }

    static String getDiskCurrent() {
        StatFs statFs = new StatFs(Environment.getRootDirectory().getAbsolutePath());
        return Long.toString(((statFs.getBlockCountLong() * statFs.getBlockSizeLong()) - (statFs.getAvailableBlocksLong() * statFs.getBlockSizeLong())) / RLogConfig.DEFAULT_MAX_SIZE);
    }

    static String getDiskTotal() {
        StatFs statFs = new StatFs(Environment.getRootDirectory().getAbsolutePath());
        return Long.toString((statFs.getBlockCountLong() * statFs.getBlockSizeLong()) / RLogConfig.DEFAULT_MAX_SIZE);
    }

    static String getBatteryLevel(Context context) {
        Intent intentRegisterReceiverCompat;
        try {
            intentRegisterReceiverCompat = SystemUtils.registerReceiverCompat(context, null, new IntentFilter("android.intent.action.BATTERY_CHANGED"));
        } catch (Exception unused) {
            if (Statistics.sharedInstance().isLoggingEnabled()) {
                RLog.i(Statistics.TAG, "Can't get batter level");
            }
        }
        if (intentRegisterReceiverCompat == null) {
            return null;
        }
        int intExtra = intentRegisterReceiverCompat.getIntExtra(DBHelpTool.RecordEntry.COLUMN_NAME_LEVEL, -1);
        int intExtra2 = intentRegisterReceiverCompat.getIntExtra("scale", -1);
        if (intExtra > -1 && intExtra2 > 0) {
            return Float.toString((intExtra / intExtra2) * 100.0f);
        }
        return null;
    }

    static String getRunningTime() {
        return Integer.toString(Statistics.RCStatisticsHelper.currentTimestamp() - startTime);
    }

    static String getOrientation(Context context) {
        int i = context.getResources().getConfiguration().orientation;
        if (i == 0) {
            return "Unknown";
        }
        if (i == 1) {
            return "Portrait";
        }
        if (i == 2) {
            return "Landscape";
        }
        if (i != 3) {
            return null;
        }
        return "Square";
    }

    static String isOnline(Context context) {
        return NetUtils.isNetWorkAvailable(context) ? "true" : "false";
    }

    static String isMuted(Context context) {
        int ringerMode = ((AudioManager) context.getSystemService("audio")).getRingerMode();
        return (ringerMode == 0 || ringerMode == 1) ? "true" : "false";
    }

    static String getCrashData(final Context context, String error, Boolean nonfatal) throws JSONException {
        JSONObject jSONObject = new JSONObject();
        fillJSONIfValuesNotEmpty(jSONObject, "_error", error, "_nonfatal", Boolean.toString(nonfatal.booleanValue()), "_logs", getLogs(), "_device", DeviceInfo.getDevice(), "_os", DeviceInfo.getOS(), "_os_version", DeviceInfo.getOSVersion(), "_resolution", DeviceInfo.getResolution(context), "_app_version", DeviceInfo.getAppVersion(context), "_manufacture", getManufacturer(), "_cpu", getCpu(), "_opengl", getOpenGL(context), "_ram_current", getRamCurrent(context), "_ram_total", getRamTotal(context), "_disk_current", getDiskCurrent(), "_disk_total", getDiskTotal(), "_bat", getBatteryLevel(context), "_run", getRunningTime(), "_orientation", getOrientation(context), "_online", isOnline(context), "_muted", isMuted(context), "_background", isInBackground());
        try {
            jSONObject.put("_custom", getCustomSegments());
        } catch (JSONException unused) {
        }
        return jSONObject.toString();
    }

    public static String getIMCrashData(final Context context, String error) {
        return getCrashData(context, "", true);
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
