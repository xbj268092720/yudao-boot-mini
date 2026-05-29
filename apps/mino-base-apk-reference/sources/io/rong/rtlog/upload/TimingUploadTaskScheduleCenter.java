package io.rong.rtlog.upload;

import android.content.Context;
import android.text.TextUtils;
import com.nirvana.tools.logger.cache.db.DBHelpTool;
import io.rong.common.rlog.RLog;
import io.rong.imlib.common.NetUtils;
import org.json.JSONException;
import org.json.JSONObject;

/* loaded from: classes3.dex */
public class TimingUploadTaskScheduleCenter {
    private static final String TAG = "TimingUploadTaskScheduleCenter";
    private String appKey;
    private RtLogCache cache;
    private RtLogTimingUploadConfig config;
    private Context context;
    private String deviceId;
    private String logCacheDir;
    private String version;
    private LimitAliveSingleTaskExecutor executor = new LimitAliveSingleTaskExecutor();
    private boolean isStartSchedule = false;
    private long inBackgroundTime = -1;
    private boolean isStopInBackground = false;
    private boolean isInit = false;

    public static TimingUploadTaskScheduleCenter getInstance() {
        return SingletonHolder.instance;
    }

    private static class SingletonHolder {
        private static final TimingUploadTaskScheduleCenter instance = new TimingUploadTaskScheduleCenter();

        private SingletonHolder() {
        }
    }

    TimingUploadTaskScheduleCenter() {
    }

    public synchronized void init(Context context, String version, String deviceId, String appKey, RtLogCache logCache, String logCacheDir) {
        this.context = context;
        this.version = version;
        this.deviceId = deviceId;
        this.appKey = appKey;
        this.cache = logCache;
        this.logCacheDir = logCacheDir;
        RtLogTimingUploadConfig rtLogTimingUploadConfig = new RtLogTimingUploadConfig();
        this.config = rtLogTimingUploadConfig;
        rtLogTimingUploadConfig.loadLogConfig(this.cache.loadTimingUploadConfigCache());
        endSchedule();
        this.isInit = true;
    }

    private synchronized TimingUploadLogTask obtainTask() {
        return new TimingUploadLogTask(this.context, this.version, this.deviceId, this.appKey, this.config.getLogLevel(), this.config.getUploadUrl(), this.logCacheDir);
    }

    synchronized void startTask() {
        if (this.isStartSchedule) {
            return;
        }
        this.isStartSchedule = true;
        nextTask(30L, false);
    }

    public RtLogTimingUploadConfig getLogUploadConfig() {
        return this.config;
    }

    private void endSchedule() {
        this.isStartSchedule = false;
    }

    synchronized void updateTimingUploadConfig(String configJson) {
        this.config.loadLogConfig(configJson);
        this.cache.saveTimingUploadConfig(configJson);
    }

    private synchronized void nextTask(long delayTime, boolean isCountDelayTimes) {
        if (shouldStopInBackground()) {
            this.isStopInBackground = true;
            return;
        }
        if (this.isStartSchedule && this.config.isUploadEnabled()) {
            executeTask(obtainTask(), delayTime, isCountDelayTimes);
        }
    }

    private synchronized void executeTask(final TimingUploadLogTask task, long delayTime, final boolean isCountDelayTimes) {
        this.executor.execute(new Runnable() { // from class: io.rong.rtlog.upload.TimingUploadTaskScheduleCenter.1
            @Override // java.lang.Runnable
            public void run() throws Throwable {
                if (TimingUploadTaskScheduleCenter.this.config.isUploadEnabled()) {
                    TimingUploadTaskScheduleCenter.this.onTaskEnd(task, task.execute(), isCountDelayTimes);
                }
            }
        }, delayTime * 1000);
    }

    private synchronized long getDelayTime() {
        return this.config.getIntervalUploadTime() * ((long) Math.pow(2.0d, this.config.getCurrentDelayTimes() - 1));
    }

    /* JADX INFO: Access modifiers changed from: private */
    public synchronized void onTaskEnd(TimingUploadLogTask task, boolean result, boolean isCountDelayTimes) {
        if (result) {
            try {
                if (!TextUtils.isEmpty(task.getUploadResponse())) {
                    try {
                        JSONObject jSONObject = new JSONObject(task.getUploadResponse());
                        int iOptInt = jSONObject.optInt("nextTime");
                        int iOptInt2 = jSONObject.optInt(DBHelpTool.RecordEntry.COLUMN_NAME_LEVEL);
                        if (jSONObject.optInt("logSwitch") == 1) {
                            this.config.setUploadEnabled(true);
                            this.config.setIntervalUploadTime(iOptInt);
                            this.config.resetCurrentDelayTimes();
                            this.config.setLogLevel(iOptInt2);
                        } else {
                            this.config.setUploadEnabled(false);
                        }
                        this.config.setEnableHttps(NetUtils.isHttpsEnable());
                    } catch (JSONException e) {
                        RLog.e(TAG, "onTaskEnd", e);
                    }
                }
            } catch (Throwable th) {
                throw th;
            }
        }
        if (isCountDelayTimes) {
            this.config.increaseDelayTimes();
        }
        nextTask(getDelayTime(), true);
    }

    /* JADX WARN: Removed duplicated region for block: B:9:0x0019  */
    /*
        Code decompiled incorrectly, please refer to instructions dump.
    */
    private synchronized boolean shouldStopInBackground() {
        boolean z;
        if (this.inBackgroundTime != -1) {
            z = System.currentTimeMillis() - this.inBackgroundTime > 300000;
        }
        return z;
    }

    synchronized void setToBackgroundTime(long lastInBackgroundTimeMillis) {
        if (lastInBackgroundTimeMillis > 0) {
            this.inBackgroundTime = lastInBackgroundTimeMillis;
        } else {
            this.inBackgroundTime = -1L;
            if (this.isStopInBackground) {
                this.isStopInBackground = false;
                nextTask(getDelayTime(), true);
            }
        }
    }

    public boolean isInit() {
        return this.isInit;
    }
}
