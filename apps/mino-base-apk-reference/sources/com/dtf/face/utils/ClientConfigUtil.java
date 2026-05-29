package com.dtf.face.utils;

import android.os.Build;
import android.text.TextUtils;
import android.util.Log;
import android.util.Pair;
import com.alibaba.fastjson.JSONObject;
import com.dtf.face.ToygerConfig;
import com.dtf.face.config.AndroidClientConfig;
import com.dtf.face.config.Coll;
import com.dtf.face.log.RecordConst;
import com.dtf.face.log.RecordService;
import java.util.ArrayList;
import java.util.List;

/* loaded from: classes.dex */
public class ClientConfigUtil {
    private static int closeHuaWeiIFixPlan = 0;
    private static int closeUIUnified = -1;
    private static int deviceRotationFixEnable = -1;
    private static int isVideoExDevice = 0;
    private static int maskArgb4 = -1;
    private static int needMemoryLog = 0;
    private static int ocrSourceAlbumEnable = -1;
    private static int okhttpUseSDKThreadPool = -1;
    public static int sAttrCollectSize = -1;
    private static int sLogUploadLevel = -1;
    private static int uploadPreviewTrace;
    private static int videoExDegrade;

    public static boolean chameleonParamsSetPartiallyEnable() {
        return isSwitchOn("CHAMELEON_PARTIALLY_ENABLE");
    }

    public static boolean closeHuaWeiUIFix() {
        int i = closeHuaWeiIFixPlan;
        if (i != 0) {
            return i == 1;
        }
        boolean zIsSwitchOn = isSwitchOn("CLOSE_HUAWEI_UI_FIX_PLAN");
        if (zIsSwitchOn) {
            closeHuaWeiIFixPlan = 1;
        } else {
            closeHuaWeiIFixPlan = -1;
        }
        return zIsSwitchOn;
    }

    public static boolean directlyUseFrameData() {
        return !"0".equals(getClientConfigValue("VIDEO_USE_FRAME_DATA"));
    }

    public static boolean enableEnvPriority(AndroidClientConfig androidClientConfig) {
        JSONObject jSONObject;
        if (androidClientConfig == null || (jSONObject = androidClientConfig.clientExtParams) == null) {
            return true;
        }
        if (TextUtils.isEmpty(jSONObject.getString("ENABLE_ENV_PRIORITY"))) {
            return true;
        }
        return !"0".equals(r2);
    }

    public static boolean enableFileLog(AndroidClientConfig androidClientConfig) {
        JSONObject jSONObject;
        if (androidClientConfig != null && (jSONObject = androidClientConfig.clientExtParams) != null) {
            Integer integer = jSONObject.getInteger("LOG_UPLOAD");
            Coll coll = androidClientConfig.getColl();
            if (integer == null && coll != null) {
                integer = coll.logUpload;
            }
            if (integer != null && integer.intValue() == 1) {
                return true;
            }
        }
        return false;
    }

    public static boolean enablePictureCapture() {
        JSONObject jSONObject;
        AndroidClientConfig androidClientConfig = ToygerConfig.getInstance().getAndroidClientConfig();
        if (androidClientConfig == null || (jSONObject = androidClientConfig.clientExtParams) == null || !jSONObject.containsKey("MULTI_PICTURE_COLLECT")) {
            return true;
        }
        return "true".equals(jSONObject.getString("MULTI_PICTURE_COLLECT"));
    }

    public static boolean forceModelDownload(AndroidClientConfig androidClientConfig) {
        JSONObject jSONObject;
        String string;
        if (androidClientConfig == null || (jSONObject = androidClientConfig.clientExtParams) == null || (string = jSONObject.getString("FORCE_MODEL_DOWNLOAD")) == null || string.equals(LocalPreferencesUtil.getString("FORCE_MODEL_DOWNLOAD", null))) {
            return false;
        }
        LocalPreferencesUtil.putString("FORCE_MODEL_DOWNLOAD", string);
        return true;
    }

    public static int getAttrCollectSize() {
        JSONObject jSONObject;
        int i = sAttrCollectSize;
        if (i > -1) {
            return i;
        }
        sAttrCollectSize = 15;
        AndroidClientConfig androidClientConfig = ToygerConfig.getInstance().getAndroidClientConfig();
        if (androidClientConfig == null || (jSONObject = androidClientConfig.clientExtParams) == null) {
            return sAttrCollectSize;
        }
        String string = jSONObject.getString("ATTR_COLLECT_SIZE");
        if (!TextUtils.isEmpty(string)) {
            try {
                sAttrCollectSize = Integer.parseInt(string);
            } catch (Throwable unused) {
            }
        }
        return sAttrCollectSize;
    }

    public static String getClientConfigValue(String str) {
        JSONObject jSONObject;
        AndroidClientConfig androidClientConfig = ToygerConfig.getInstance().getAndroidClientConfig();
        return (androidClientConfig == null || (jSONObject = androidClientConfig.clientExtParams) == null || !jSONObject.containsKey(str)) ? "" : jSONObject.getString(str);
    }

    public static JSONObject getEquipmentLivenessConfig() {
        JSONObject jSONObject;
        AndroidClientConfig androidClientConfig = ToygerConfig.getInstance().getAndroidClientConfig();
        if (androidClientConfig != null && (jSONObject = androidClientConfig.clientExtParams) != null) {
            String string = jSONObject.getString("EQUIPMENT_LIVENESS_THRESHOLD");
            if (TextUtils.isEmpty(string)) {
                return null;
            }
            try {
                return JSONObject.parseObject(string);
            } catch (Throwable unused) {
            }
        }
        return null;
    }

    public static int getLogUploadLevel() {
        JSONObject jSONObject;
        int i = sLogUploadLevel;
        if (i != -1) {
            return i;
        }
        AndroidClientConfig androidClientConfig = ToygerConfig.getInstance().getAndroidClientConfig();
        if (androidClientConfig == null || (jSONObject = androidClientConfig.clientExtParams) == null) {
            return 2;
        }
        sLogUploadLevel = 2;
        if (jSONObject.containsKey("LOG_UPLOAD_LEVEL")) {
            try {
                sLogUploadLevel = Integer.parseInt(jSONObject.getString("LOG_UPLOAD_LEVEL"));
            } catch (Throwable unused) {
            }
        }
        return sLogUploadLevel;
    }

    public static Pair<Integer, Long> getLogUploadTimerConfig() {
        JSONObject jSONObject;
        Pair<Integer, Long> pair = new Pair<>(0, 0L);
        AndroidClientConfig androidClientConfig = ToygerConfig.getInstance().getAndroidClientConfig();
        if (androidClientConfig == null || (jSONObject = androidClientConfig.clientExtParams) == null || !jSONObject.containsKey("LOG_UPLOAD_TIMER")) {
            return pair;
        }
        String string = jSONObject.getString("LOG_UPLOAD_TIMER");
        if (TextUtils.isEmpty(string)) {
            return pair;
        }
        try {
            JSONObject object = JSONObject.parseObject(string);
            if (object == null) {
                return pair;
            }
            int iIntValue = object.getInteger("repeats").intValue();
            long jIntValue = object.getInteger("interval").intValue();
            return (iIntValue <= 0 || jIntValue <= 0) ? pair : new Pair<>(Integer.valueOf(iIntValue), Long.valueOf(jIntValue));
        } catch (Throwable th) {
            RecordService.getInstance().recordEvent(4, RecordConst.LOG_ERR_MSG, Log.getStackTraceString(th));
            return pair;
        }
    }

    public static List<String> getModelFiles(AndroidClientConfig androidClientConfig) {
        JSONObject jSONObject;
        if (androidClientConfig != null && (jSONObject = androidClientConfig.clientExtParams) != null) {
            String string = jSONObject.getString("MODEL_FILES");
            if (!TextUtils.isEmpty(string)) {
                try {
                    return (List) JSONObject.parseObject(string, ArrayList.class);
                } catch (Throwable unused) {
                }
            }
        }
        return null;
    }

    public static boolean getNeedBackupUrl() {
        return !"0".equals(LocalPreferencesUtil.getString("NEED_BACKUP_URL", "1"));
    }

    public static boolean getNeedBackupUrlWhenTimeout() {
        return "1".equals(LocalPreferencesUtil.getString("USE_BACKUP_DOMAIN_WHEN_TIMEOUT", "0"));
    }

    public static List<String> getQualityModelFiles(AndroidClientConfig androidClientConfig) {
        JSONObject jSONObject;
        if (androidClientConfig != null && (jSONObject = androidClientConfig.clientExtParams) != null) {
            String string = jSONObject.getString("QUALITY_MODEL_FILES");
            if (!TextUtils.isEmpty(string)) {
                try {
                    return (List) JSONObject.parseObject(string, ArrayList.class);
                } catch (Throwable unused) {
                }
            }
        }
        return null;
    }

    public static JSONObject getSpecialPreview() {
        try {
            String clientConfigValue = getClientConfigValue("NEED_SPECIAL_PREVIEW");
            if (TextUtils.isEmpty(clientConfigValue)) {
                return null;
            }
            JSONObject object = JSONObject.parseObject(clientConfigValue);
            return object.containsKey("ALL") ? object.getJSONObject("ALL") : object.getJSONObject(Build.MODEL);
        } catch (Throwable th) {
            RecordService.getInstance().recordException(th);
            return null;
        }
    }

    public static boolean isCfgVideoExDevice() {
        int i = isVideoExDevice;
        if (i != 0) {
            return i == 1;
        }
        boolean zIsVideoExDevice = isVideoExDevice();
        if (zIsVideoExDevice) {
            RecordService.getInstance().recordEvent(2, "isVideoExDevice", new String[0]);
            isVideoExDevice = 1;
        } else {
            isVideoExDevice = -1;
        }
        return zIsVideoExDevice;
    }

    public static boolean isNativePhotinusExDevice() {
        return isSwitchOff("CLIENT_NATIVE_PHOTINUS");
    }

    public static boolean isOCRSourceAlbumEnable() {
        if (ocrSourceAlbumEnable == -1) {
            if (isSwitchOn("OCR_SOURCE_ALBUM")) {
                ocrSourceAlbumEnable = 1;
            } else {
                ocrSourceAlbumEnable = 0;
            }
        }
        return 1 == ocrSourceAlbumEnable;
    }

    public static boolean isRotationFixEnable() {
        if (deviceRotationFixEnable == -1) {
            if (isSwitchOff("DEVICE_ROTATION_FIX")) {
                deviceRotationFixEnable = 0;
            } else {
                deviceRotationFixEnable = 1;
            }
        }
        return 1 == deviceRotationFixEnable;
    }

    public static boolean isSwitchOff(String str) {
        return "0".equals(getClientConfigValue(str));
    }

    public static boolean isSwitchOn(String str) {
        return "1".equals(getClientConfigValue(str));
    }

    public static boolean isVideoExDevice() {
        String clientConfigValue = getClientConfigValue("VIDEO_EX_DEVICES");
        return !TextUtils.isEmpty(clientConfigValue) && clientConfigValue.contains(new StringBuilder("$").append(Build.MODEL).append("$").toString());
    }

    public static boolean needCloseUIUnited() {
        boolean z;
        synchronized (ClientConfigUtil.class) {
            if (closeUIUnified == -1) {
                boolean zIsSwitchOn = isSwitchOn("CLOSE_UI_UNITED");
                RecordService.getInstance().recordEvent(2, "ClientConfig", "closeUiUnited", String.valueOf(zIsSwitchOn));
                closeUIUnified = zIsSwitchOn ? 1 : 0;
            }
            z = 1 == closeUIUnified;
        }
        return z;
    }

    public static boolean needMaskARGB4() {
        if (maskArgb4 == -1) {
            boolean zIsSwitchOn = isSwitchOn("MASK_ARGB_FOUR");
            if (zIsSwitchOn) {
                RecordService.getInstance().recordEvent(2, "maskConfig", "Bitmap.Config", "ARGB_4444");
            }
            maskArgb4 = zIsSwitchOn ? 1 : 0;
        }
        return 1 == maskArgb4;
    }

    public static boolean needMemoryLog() {
        int i = needMemoryLog;
        if (i != 0) {
            return i == 1;
        }
        boolean z = ToygerConfig.getInstance().isNFCMode() ? false : !isSwitchOff("NEED_MEMORY_LOG");
        if (z) {
            needMemoryLog = 1;
            return z;
        }
        needMemoryLog = -1;
        return z;
    }

    public static boolean needUploadInvalidModel() {
        JSONObject jSONObject;
        AndroidClientConfig androidClientConfig = ToygerConfig.getInstance().getAndroidClientConfig();
        if (androidClientConfig == null || (jSONObject = androidClientConfig.clientExtParams) == null) {
            return false;
        }
        String string = jSONObject.getString("UPLOAD_INVALID_MODEL");
        if (TextUtils.isEmpty(string)) {
            return false;
        }
        return "1".equals(string);
    }

    public static boolean needVideoExDegrade() {
        int i = videoExDegrade;
        if (i != 0) {
            return i == 1;
        }
        boolean zIsSwitchOn = isSwitchOn("VIDEO_EX_DEGRADE");
        if (zIsSwitchOn) {
            videoExDegrade = 1;
        } else {
            videoExDegrade = -1;
        }
        return zIsSwitchOn;
    }

    public static boolean okhttpUseThreadPool() {
        if (okhttpUseSDKThreadPool == -1) {
            okhttpUseSDKThreadPool = LocalPreferencesUtil.getBoolean("OKHTTP_USE_THREAD_POOL", false) ? 1 : 0;
        }
        return okhttpUseSDKThreadPool == 1;
    }

    public static void reset() {
        sAttrCollectSize = -1;
        isVideoExDevice = 0;
        videoExDegrade = 0;
        uploadPreviewTrace = 0;
        sLogUploadLevel = -1;
        needMemoryLog = 0;
        ocrSourceAlbumEnable = -1;
        maskArgb4 = -1;
        closeUIUnified = -1;
    }

    public static void setNeedBackupDomainWhenTimeout(AndroidClientConfig androidClientConfig) {
        JSONObject jSONObject;
        if (androidClientConfig == null || (jSONObject = androidClientConfig.clientExtParams) == null) {
            return;
        }
        if (jSONObject.containsKey("USE_BACKUP_DOMAIN_WHEN_TIMEOUT")) {
            LocalPreferencesUtil.putString("USE_BACKUP_DOMAIN_WHEN_TIMEOUT", jSONObject.getString("USE_BACKUP_DOMAIN_WHEN_TIMEOUT"));
        } else {
            LocalPreferencesUtil.putString("USE_BACKUP_DOMAIN_WHEN_TIMEOUT", null);
        }
    }

    public static void setNeedBackupUrl(AndroidClientConfig androidClientConfig) {
        JSONObject jSONObject;
        if (androidClientConfig == null || (jSONObject = androidClientConfig.clientExtParams) == null) {
            return;
        }
        if (jSONObject.containsKey("NEED_BACKUP_URL")) {
            LocalPreferencesUtil.putString("NEED_BACKUP_URL", jSONObject.getString("NEED_BACKUP_URL"));
        } else {
            LocalPreferencesUtil.putString("NEED_BACKUP_URL", null);
        }
    }

    public static void setOkhttpUseThreadPool() {
        if (isSwitchOn("OKHTTP_USE_THREAD_POOL")) {
            okhttpUseSDKThreadPool = 1;
        } else {
            okhttpUseSDKThreadPool = 0;
        }
        LocalPreferencesUtil.putBoolean("OKHTTP_USE_THREAD_POOL", okhttpUseSDKThreadPool == 1);
    }

    public static boolean showInterruptDialog() {
        return !isSwitchOn("HIDE_INTERRUPT_DIALOG");
    }
}
