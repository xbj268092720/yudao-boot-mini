package io.rong.rtlog.upload;

import android.text.TextUtils;
import io.rong.common.rlog.RLog;
import io.rong.imlib.NativeObject;
import java.util.LinkedList;
import java.util.List;

/* loaded from: classes3.dex */
class FullUploadTaskScheduleCenter {
    public static final String TAG = "FullUploadTaskScheduleCenter";
    private String appKey;
    private String deviceId;
    private RtLogCache logCache;
    private String logCacheDir;
    private final String sessionId;
    private String version;
    private LinkedList<PassiveUploadLogTask> taskQueue = new LinkedList<>();
    private int retryTaskTimes = 0;
    private LimitAliveSingleTaskExecutor executor = new LimitAliveSingleTaskExecutor();

    FullUploadTaskScheduleCenter(String version, String deviceId, String appKey, RtLogCache logCache, String logCacheDir, String sessionId) {
        this.version = version;
        this.deviceId = deviceId;
        this.appKey = appKey;
        this.logCache = logCache;
        this.logCacheDir = logCacheDir;
        this.sessionId = sessionId;
    }

    synchronized void loadCacheTaskAndStart() {
        PassiveUploadLogTask msgUidUploadLogTask;
        this.taskQueue.clear();
        for (UploadLogCache uploadLogCache : this.logCache.loadFullUploadLogCacheList()) {
            if (uploadLogCache instanceof FullUploadLogCache) {
                msgUidUploadLogTask = new FullUploadLogTask(uploadLogCache.getVersion(), this.deviceId, this.appKey, uploadLogCache.getUri(), uploadLogCache.getUserId(), uploadLogCache.getLogId(), ((FullUploadLogCache) uploadLogCache).getStartTime(), ((FullUploadLogCache) uploadLogCache).getEndTime(), this.logCacheDir, uploadLogCache.getCloudControl());
            } else {
                msgUidUploadLogTask = uploadLogCache instanceof MsgUidUploadLogCache ? new MsgUidUploadLogTask(uploadLogCache.getVersion(), this.deviceId, this.appKey, uploadLogCache.getUri(), uploadLogCache.getUserId(), uploadLogCache.getLogId(), ((MsgUidUploadLogCache) uploadLogCache).getLogFile(), uploadLogCache.getCloudControl()) : null;
            }
            if (msgUidUploadLogTask != null) {
                this.taskQueue.add(msgUidUploadLogTask);
            }
        }
        if (!this.executor.isExecutingTask()) {
            nextTask();
        }
    }

    synchronized void addTask(String uri, String userId, String logId, long startTime, long endTime, boolean isCloudControl) {
        this.logCache.addFullUploadTaskCache(this.version, this.deviceId, this.appKey, uri, userId, logId, startTime, endTime, isCloudControl);
        loadCacheTaskAndStart();
    }

    protected void addUploadMsgUidTask(String uri, String userId, String logId, List<NativeObject.MsgUidInfo> infoList, long lastedMessageTimestamp) {
        addUploadMsgUidTask(uri, userId, logId, infoList, lastedMessageTimestamp, false);
    }

    protected synchronized void addUploadMsgUidTask(String uri, String userId, String logId, List<NativeObject.MsgUidInfo> infoList, long lastedMessageTimestamp, boolean isCloudControl) {
        String strWriteCSVFile = MsgUidUploadLogTask.writeCSVFile(infoList, lastedMessageTimestamp, this.sessionId, this.logCacheDir);
        if (TextUtils.isEmpty(strWriteCSVFile)) {
            RLog.e(TAG, "addUploadMsgContentTask Error: writeCSVFile failed");
            strWriteCSVFile = MsgUidUploadLogTask.createNoDataFile(this.logCacheDir, -33, lastedMessageTimestamp);
            if (TextUtils.isEmpty(strWriteCSVFile)) {
                RLog.e(TAG, "addUploadMsgContentTask Error: create no data file failed");
                return;
            }
        }
        this.logCache.addMsgUidUploadTaskCache(this.version, this.deviceId, this.appKey, uri, userId, logId, strWriteCSVFile, isCloudControl);
        loadCacheTaskAndStart();
    }

    synchronized void endSchedule() {
        this.taskQueue.clear();
    }

    private synchronized void nextTask() {
        if (!this.taskQueue.isEmpty()) {
            executeTask(this.taskQueue.getLast(), 0L);
        }
    }

    private synchronized void executeTask(final PassiveUploadLogTask task, long delayTime) {
        this.executor.execute(new Runnable() { // from class: io.rong.rtlog.upload.FullUploadTaskScheduleCenter.1
            @Override // java.lang.Runnable
            public void run() {
                FullUploadTaskScheduleCenter.this.onTaskEnd(task, task.execute());
            }
        }, delayTime * 1000);
    }

    private synchronized long getRetryDelayTime() {
        return ((long) Math.pow(2.0d, this.retryTaskTimes - 1.0d)) * 5;
    }

    /* JADX INFO: Access modifiers changed from: private */
    public synchronized void onTaskEnd(PassiveUploadLogTask task, boolean result) {
        if (result) {
            if (task instanceof FullUploadLogTask) {
                this.logCache.removeFullUploadTaskCache(task.getLogId());
            } else if (task instanceof MsgUidUploadLogTask) {
                this.logCache.removeMsgUidUploadTaskCache(task.getLogId());
            }
            this.taskQueue.remove(task);
            this.retryTaskTimes = 0;
            nextTask();
        } else {
            int i = this.retryTaskTimes;
            if (i < 2) {
                this.retryTaskTimes = i + 1;
                executeTask(task, getRetryDelayTime());
            } else {
                if (task instanceof FullUploadLogTask) {
                    this.logCache.removeFullUploadTaskCache(task.getLogId());
                } else if (task instanceof MsgUidUploadLogTask) {
                    this.logCache.removeMsgUidUploadTaskCache(task.getLogId());
                }
                this.taskQueue.remove(task);
                this.retryTaskTimes = 0;
                nextTask();
            }
        }
    }

    public void addUploadMsgContentTask(String uploadUrl, String userId, String logId, String[] msgUids, NativeObject.Message[] msgArr, long lastedMessageTimestamp) {
        addUploadMsgContentTask(uploadUrl, userId, logId, msgUids, msgArr, lastedMessageTimestamp, false);
    }

    protected void addUploadMsgContentTask(String uploadUrl, String userId, String logId, String[] msgUids, NativeObject.Message[] msgArr, long lastedMessageTimestamp, boolean isCloudControl) {
        String strWriteCSVFile = MsgUidUploadLogTask.writeCSVFile(msgUids, msgArr, this.sessionId, this.logCacheDir, lastedMessageTimestamp);
        if (TextUtils.isEmpty(strWriteCSVFile)) {
            RLog.e(TAG, "addUploadMsgContentTask Error: writeCSVFile failed");
            strWriteCSVFile = MsgUidUploadLogTask.createNoDataFile(this.logCacheDir, -33, lastedMessageTimestamp);
            if (TextUtils.isEmpty(strWriteCSVFile)) {
                RLog.e(TAG, "addUploadMsgContentTask Error: create no data file failed");
                return;
            }
        }
        this.logCache.addMsgUidUploadTaskCache(this.version, this.deviceId, this.appKey, uploadUrl, userId, logId, strWriteCSVFile, isCloudControl);
        loadCacheTaskAndStart();
    }
}
