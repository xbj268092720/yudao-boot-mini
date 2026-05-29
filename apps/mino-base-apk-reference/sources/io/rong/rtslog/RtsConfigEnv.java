package io.rong.rtslog;

import android.content.Context;
import android.text.TextUtils;
import com.alipay.sdk.m.n.a;
import com.nirvana.tools.logger.cache.db.DBHelpTool;
import io.rong.common.rlog.RLog;
import io.rong.imlib.ConnectionService;
import java.io.File;
import java.util.List;
import org.json.JSONException;
import org.json.JSONObject;

/* loaded from: classes3.dex */
public class RtsConfigEnv {
    private static final String TAG = "RtsConfigEnv";
    private String appKey;
    private Context context;
    private String deviceId;
    private String version;
    private int loopInterval = 30000;
    private int maxCount = 100;
    private int validDays = -569803776;
    private int logLevel = 1;
    private int intervalUploadTime = 6;
    private int maxDelayTimes = 5;
    private boolean isUploadEnabled = true;
    private int currentDelayTimes = 1;
    private volatile boolean enableHttps = true;
    private RtsLocalConfigCache cache = new RtsLocalConfigCache();

    public RtsConfigEnv(Context context, String version, String deviceId, String appKey) {
        this.context = context;
        this.version = version;
        this.deviceId = deviceId;
        this.appKey = appKey;
    }

    public static String getLogFileDirPath(Context context) {
        return context.getFilesDir().getAbsolutePath() + RtsLogConst.RTS_LOG_FILE_DIR;
    }

    public String getLogFilePath() {
        if (this.context == null) {
            RLog.e(TAG, "getLogFilePath context is null");
            return null;
        }
        if (TextUtils.isEmpty(getAppKey())) {
            RLog.e(TAG, "getLogFilePath appKey is null");
            return null;
        }
        return this.context.getFilesDir().getPath() + File.separator + getAppKey() + RtsLogConst.RTS_LOG_FILE_DIR + File.separator + RtsLogConst.RTS_LOG_FILE_NAME;
    }

    public static String getLogTmpFilePath(Context context) {
        return context.getFilesDir().getPath() + RtsLogConst.RTS_LOG_TMP_DIR;
    }

    public int getLoopInterval() {
        int delayTime = ((int) getDelayTime()) * 1000;
        this.loopInterval = delayTime;
        return delayTime;
    }

    private long getDelayTime() {
        return (long) (getIntervalUploadTime() * Math.pow(2.0d, getCurrentDelayTimes() - 1.0d));
    }

    public int getMaxCount() {
        return this.maxCount;
    }

    public int getValidDays() {
        return this.validDays;
    }

    public void loadLogConfig() {
        loadLogConfig(null);
    }

    public void loadLogConfig(String configJson) {
        if (configJson == null) {
            configJson = this.cache.readConfigCache(this.context, this.appKey);
        }
        resetCurrentDelayTimes();
        if (RtsLogConst.CONFIG_DEFAULT_TIMING_UPLOAD_CONFIG.equals(configJson)) {
            this.isUploadEnabled = false;
            return;
        }
        if (TextUtils.isEmpty(configJson)) {
            this.isUploadEnabled = false;
            return;
        }
        try {
            JSONObject jSONObjectAdpaterJsonObject = adpaterJsonObject(new JSONObject(configJson));
            this.logLevel = jSONObjectAdpaterJsonObject.optInt(DBHelpTool.RecordEntry.COLUMN_NAME_LEVEL);
            this.intervalUploadTime = jSONObjectAdpaterJsonObject.optInt("itv");
            int iOptInt = jSONObjectAdpaterJsonObject.optInt("times");
            this.maxDelayTimes = iOptInt;
            if (iOptInt < 1) {
                this.maxDelayTimes = 1;
            }
            this.isUploadEnabled = true;
        } catch (JSONException e) {
            RLog.e(TAG, "parseLogConfig error", e);
        }
    }

    private JSONObject adpaterJsonObject(JSONObject jsonObject) {
        if (!jsonObject.has("policy")) {
            return jsonObject;
        }
        try {
            return jsonObject.getJSONObject("policy");
        } catch (JSONException unused) {
            return jsonObject;
        }
    }

    public void updateCacheConfig(String configJson) {
        this.cache.pushSharedPreferences(this.context, this.appKey, configJson);
    }

    public void setLogLevel(int logLevel) {
        this.logLevel = logLevel;
    }

    public void setIntervalUploadTime(int intervalUploadTime) {
        this.intervalUploadTime = intervalUploadTime;
    }

    public void setUploadEnabled(boolean uploadEnabled) {
        this.isUploadEnabled = uploadEnabled;
    }

    public void setEnableHttps(boolean enableHttps) {
        this.enableHttps = enableHttps;
    }

    public String getUploadUrl() {
        List<String> logUrlList = ConnectionService.getInstance().getUrlCenter().getLogUrlList();
        return (logUrlList == null || logUrlList.size() <= 0) ? "invalidLogUploadUrl" : logUrlList.get(0);
    }

    public int getLogLevel() {
        return this.logLevel;
    }

    int getIntervalUploadTime() {
        return this.intervalUploadTime;
    }

    boolean isUploadEnabled() {
        return this.isUploadEnabled;
    }

    int getCurrentDelayTimes() {
        return this.currentDelayTimes;
    }

    void increaseDelayTimes() {
        int i = this.currentDelayTimes;
        if (i < this.maxDelayTimes) {
            this.currentDelayTimes = i + 1;
        }
    }

    public void resetCurrentDelayTimes() {
        this.currentDelayTimes = 1;
    }

    public Context getContext() {
        return this.context;
    }

    public String getVersion() {
        return this.version;
    }

    public String getDeviceId() {
        return this.deviceId;
    }

    public String getAppKey() {
        return this.appKey;
    }

    private String checkUploadHttpProtocol(String oriUrl) {
        if (TextUtils.isEmpty(oriUrl) || oriUrl.toLowerCase().startsWith(a.s)) {
            return oriUrl;
        }
        return String.format(this.enableHttps ? "https://%s/" : "http://%s/", oriUrl);
    }
}
