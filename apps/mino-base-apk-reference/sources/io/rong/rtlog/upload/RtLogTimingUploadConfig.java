package io.rong.rtlog.upload;

import android.text.TextUtils;
import com.alipay.sdk.m.n.a;
import com.nirvana.tools.logger.cache.db.DBHelpTool;
import io.rong.common.rlog.RLog;
import io.rong.imlib.ConnectionService;
import io.rong.rtslog.RtsLogConst;
import java.util.List;
import org.json.JSONException;
import org.json.JSONObject;

/* loaded from: classes3.dex */
public class RtLogTimingUploadConfig {
    private static final String TAG = "RtLogTimingUploadConfig";
    private boolean isUploadEnabled;
    private int logLevel = 1;
    private int intervalUploadTime = 6;
    private int maxDelayTimes = 5;
    private int currentDelayTimes = 1;
    private volatile boolean enableHttps = true;

    void loadLogConfig(String configJson) {
        resetCurrentDelayTimes();
        if (RtsLogConst.CONFIG_DEFAULT_TIMING_UPLOAD_CONFIG.equals(configJson)) {
            this.isUploadEnabled = true;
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

    public void setLogLevel(int logLevel) {
        this.logLevel = logLevel;
    }

    public void setIntervalUploadTime(int intervalUploadTime) {
        this.intervalUploadTime = intervalUploadTime;
    }

    void setMaxDelayTimes(int maxDelayTimes) {
        this.maxDelayTimes = maxDelayTimes;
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

    private String checkUploadHttpProtocol(String oriUrl) {
        if (TextUtils.isEmpty(oriUrl) || oriUrl.toLowerCase().startsWith(a.s)) {
            return oriUrl;
        }
        return String.format(this.enableHttps ? "https://%s/" : "http://%s/", oriUrl);
    }
}
