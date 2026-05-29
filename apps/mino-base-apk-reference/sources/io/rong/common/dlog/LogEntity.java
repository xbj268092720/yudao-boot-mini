package io.rong.common.dlog;

import android.content.Context;
import android.content.SharedPreferences;
import android.content.pm.ApplicationInfo;
import io.rong.common.LibStorageUtils;
import io.rong.common.dlog.DLog;
import io.rong.common.rlog.RLogConfig;
import io.rong.imlib.RongRuntimeException;
import org.json.JSONArray;
import org.json.JSONException;
import org.json.JSONObject;

@Deprecated
/* loaded from: classes2.dex */
public class LogEntity {
    public static final String CrashLogFileName = "rong_sdk_crash.log";
    private static final String LOG_DIR = "rong_log";
    public static final String LogFileName = "rong_sdk.log";
    private static final String Log_Default_Url = "https://feedback.rong-edge.com";
    public static final int MODE_DEBUG = 1;
    public static final int MODE_RELEASE = 0;
    public static final int MODE_TEST = 2;
    private static final String SP_APP_KEY = "APP_KEY";
    private static final String SP_MONITOR_LEVEL = "MONITOR_LEVEL";
    private static final String SP_MONITOR_TYPE = "MONITOR_TYPE";
    private static final String SP_NAME = "FwLog";
    private static final String SP_SDK_VER = "SDK_VER";
    private static final String SP_START_LOG_TIME = "START_LOG_TIME";
    private static final String SP_TOKEN = "TOKEN";
    private static final String SP_UPLOAD_CACHE_LIST = "UPLOAD_CACHE_LIST";
    private static final String SP_USER_ID = "USER_ID";
    public static final String TAG = "LogEntity";
    private static LogEntity instance;
    private String appKey;
    private int consoleLogLevel;
    private boolean isDebugMode;
    private String logDir;
    private DLog.ILogListener logListener;
    private int monitorLevel;
    private int monitorType;
    private String sdkVer;
    private SharedPreferences sharedPreferences;
    private long startLogTime;
    private String token;
    private String userId;

    public String getUploadUrl() {
        return Log_Default_Url;
    }

    static void init(Context context) {
        if (instance == null) {
            instance = new LogEntity(context);
        }
    }

    private LogEntity(Context context) {
        ApplicationInfo applicationInfo = context.getApplicationInfo();
        this.isDebugMode = (applicationInfo == null || (applicationInfo.flags & 2) == 0) ? false : true;
        this.sharedPreferences = context.getSharedPreferences(SP_NAME, 0);
        this.logDir = LibStorageUtils.getFilesDir(context, LOG_DIR);
    }

    public static LogEntity getInstance() {
        LogEntity logEntity = instance;
        if (logEntity != null) {
            return logEntity;
        }
        throw new RongRuntimeException("LogEntity.init() has not been called.");
    }

    String getLogDir() {
        return this.logDir;
    }

    String getSdkVer() {
        if (this.sdkVer == null) {
            this.sdkVer = this.sharedPreferences.getString(SP_SDK_VER, null);
        }
        return this.sdkVer;
    }

    void setSdkVer(String sdkVer) {
        this.sharedPreferences.edit().putString(SP_SDK_VER, sdkVer).apply();
        this.sdkVer = sdkVer;
    }

    String getAppKey() {
        if (this.appKey == null) {
            this.appKey = this.sharedPreferences.getString(SP_APP_KEY, null);
        }
        return this.appKey;
    }

    void setAppKey(String appKey) {
        this.sharedPreferences.edit().putString(SP_APP_KEY, appKey).apply();
        this.appKey = appKey;
    }

    public String getUserId() {
        if (this.userId == null) {
            this.userId = this.sharedPreferences.getString("USER_ID", null);
        }
        return this.userId;
    }

    void setUserId(String userId) {
        this.sharedPreferences.edit().putString("USER_ID", userId).apply();
        this.userId = userId;
    }

    String getToken() {
        if (this.token == null) {
            this.token = this.sharedPreferences.getString("TOKEN", null);
        }
        return this.token;
    }

    void setToken(String token) {
        this.sharedPreferences.edit().putString("TOKEN", token).apply();
        this.token = token;
    }

    long getStartLogTime() {
        if (this.startLogTime == 0) {
            this.startLogTime = this.sharedPreferences.getLong(SP_START_LOG_TIME, 0L);
        }
        return this.startLogTime;
    }

    void setStartLogTime(long startLogTime) {
        this.sharedPreferences.edit().putLong(SP_START_LOG_TIME, startLogTime).apply();
        this.startLogTime = startLogTime;
    }

    int getMonitorLevel() {
        if (this.monitorLevel == 0) {
            this.monitorLevel = this.sharedPreferences.getInt(SP_MONITOR_LEVEL, 0);
        }
        return this.monitorLevel;
    }

    void setMonitorLevel(int monitorLevel) {
        if (getLogMode() == 2) {
            monitorLevel = 6;
        }
        this.sharedPreferences.edit().putInt(SP_MONITOR_LEVEL, monitorLevel).apply();
        this.monitorLevel = monitorLevel;
    }

    int getMonitorType() {
        if (this.monitorType == 0) {
            this.monitorType = this.sharedPreferences.getInt(SP_MONITOR_TYPE, 0);
        }
        return this.monitorType;
    }

    void setMonitorType(int monitorType) {
        if (getLogMode() == 2) {
            monitorType = 268435455;
        }
        this.sharedPreferences.edit().putInt(SP_MONITOR_TYPE, monitorType).apply();
        this.monitorType = monitorType;
    }

    public JSONArray getUploadCacheList() throws JSONException {
        JSONArray jSONArray;
        String string = this.sharedPreferences.getString(SP_UPLOAD_CACHE_LIST, null);
        try {
            if (string == null) {
                jSONArray = new JSONArray();
            } else {
                jSONArray = new JSONArray(string);
            }
            return jSONArray;
        } catch (JSONException e) {
            DLog.write(1, 512, DLog.LogTag.G_GET_UPLOAD_CACHE_E.getTag(), "cache", string);
            e.printStackTrace();
            return new JSONArray();
        }
    }

    void setUploadCacheList(JSONArray jsonArray) {
        synchronized (this.sharedPreferences) {
            if (jsonArray != null) {
                this.sharedPreferences.edit().putString(SP_UPLOAD_CACHE_LIST, jsonArray.toString()).apply();
            }
        }
    }

    public void deleteUploadCacheList(int item) {
        synchronized (this.sharedPreferences) {
            JSONArray uploadCacheList = getUploadCacheList();
            if (uploadCacheList != null) {
                uploadCacheList.remove(item);
                this.sharedPreferences.edit().putString(SP_UPLOAD_CACHE_LIST, uploadCacheList.toString()).apply();
            }
        }
    }

    void addLogStamp(String newLogFile) throws JSONException {
        JSONArray uploadCacheList = getUploadCacheList();
        JSONObject jSONObject = new JSONObject();
        try {
            jSONObject.put("filename", newLogFile);
            jSONObject.put("sdkVer", getInstance().getSdkVer());
            jSONObject.put("appKey", getInstance().getAppKey());
            jSONObject.put("userId", getInstance().getUserId());
            jSONObject.put("token", getInstance().getToken());
            uploadCacheList.put(jSONObject);
        } catch (JSONException e) {
            e.printStackTrace();
        }
        setUploadCacheList(uploadCacheList);
    }

    int getLogMode() {
        return this.isDebugMode ? 1 : 0;
    }

    void setConsoleLogLevel(int level) {
        this.consoleLogLevel = level;
    }

    int getConsoleLogLevel() {
        return this.consoleLogLevel;
    }

    void setLogListener(DLog.ILogListener listener) {
        this.logListener = listener;
    }

    DLog.ILogListener getLogListener() {
        return this.logListener;
    }

    long getUploadTimeInterval() {
        return getLogMode() == 2 ? 120000L : 1200000L;
    }

    long getOutDateTime() {
        return getLogMode() == 2 ? 300000L : 259200000L;
    }

    long getFileMaxSize() {
        if (getLogMode() == 2) {
            return 51200L;
        }
        return RLogConfig.DEFAULT_MAX_SIZE;
    }
}
