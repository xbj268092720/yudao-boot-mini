package io.rong.rtslog;

import android.content.Context;
import android.text.TextUtils;
import com.nirvana.tools.logger.cache.db.DBHelpTool;
import io.rong.common.rlog.RLog;
import io.rong.common.tools.DelayPostWorkUtil;
import io.rong.common.tools.ThreadExecutorManager;
import io.rong.common.utils.FileUtils;
import io.rong.imlib.common.NetUtils;
import io.rong.imlib.stats.QAStatisticsHelper;
import java.io.File;
import java.io.IOException;
import java.util.concurrent.CountDownLatch;
import java.util.concurrent.ExecutorService;
import java.util.concurrent.Executors;
import java.util.concurrent.TimeUnit;
import java.util.concurrent.atomic.AtomicBoolean;
import java.util.concurrent.atomic.AtomicInteger;
import java.util.concurrent.atomic.AtomicLong;
import org.json.JSONException;
import org.json.JSONObject;

/* loaded from: classes3.dex */
public class RtsLogUploadManager {
    private static final long ERROR_REPORT_INTERVAL = 1800000;
    private static final String TAG = "RtsLogUploadManager";
    private RtsConfigEnv configEnv;
    private final AtomicInteger errorCount;
    private boolean isInit;
    private final AtomicBoolean isLoading;
    private final AtomicLong lastErrorReportTime;
    private ExecutorService uploadExecutor;
    private final Runnable uploadRunnable;

    private RtsLogUploadManager() {
        this.isInit = false;
        this.isLoading = new AtomicBoolean(false);
        this.errorCount = new AtomicInteger(0);
        this.lastErrorReportTime = new AtomicLong(0L);
        this.uploadRunnable = new Runnable() { // from class: io.rong.rtslog.RtsLogUploadManager.1
            @Override // java.lang.Runnable
            public void run() throws IOException {
                if (RtsLogUploadManager.this.configEnv.isUploadEnabled()) {
                    if (!NetUtils.isNetWorkAvailable(RtsLogUploadManager.this.configEnv.getContext())) {
                        RLog.d(RtsLogUploadManager.TAG, "Network not available, skip upload");
                        RtsLogUploadManager.this.errorCount.set(0);
                        DelayPostWorkUtil.executeDelayed(ThreadExecutorManager.obtain(ThreadExecutorManager.ThreadType.RTS_LOG_UPLOAD), RtsLogUploadManager.this.uploadRunnable, RtsLogUploadManager.this.configEnv.getLoopInterval());
                        return;
                    }
                    if (RtsLogUploadManager.this.isLoading.compareAndSet(false, true)) {
                        RtsLogUploadManager.this.cleanupExpiredErrorStats();
                        FileUtils.checkFileDir(RtsConfigEnv.getLogFileDirPath(RtsLogUploadManager.this.configEnv.getContext()));
                        FileUtils.checkFileDir(RtsConfigEnv.getLogTmpFilePath(RtsLogUploadManager.this.configEnv.getContext()));
                        RtsLogUploadManager.this.moveFileToOther();
                        RtsLogUploadManager rtsLogUploadManager = RtsLogUploadManager.this;
                        rtsLogUploadManager.cleanInvalidFile(FileUtils.getDirFiles(RtsConfigEnv.getLogTmpFilePath(rtsLogUploadManager.configEnv.getContext())));
                        RtsLogUploadManager rtsLogUploadManager2 = RtsLogUploadManager.this;
                        rtsLogUploadManager2.uploadAllFile(FileUtils.getDirFiles(RtsConfigEnv.getLogTmpFilePath(rtsLogUploadManager2.configEnv.getContext())));
                    }
                    DelayPostWorkUtil.executeDelayed(ThreadExecutorManager.obtain(ThreadExecutorManager.ThreadType.RTS_LOG_UPLOAD), RtsLogUploadManager.this.uploadRunnable, RtsLogUploadManager.this.configEnv.getLoopInterval());
                }
            }
        };
        this.uploadExecutor = Executors.newFixedThreadPool(10);
    }

    private static class SingletonHolder {
        private static final RtsLogUploadManager instance = new RtsLogUploadManager();

        private SingletonHolder() {
        }
    }

    public static RtsLogUploadManager getInstance() {
        return SingletonHolder.instance;
    }

    public void init(Context context, String version, String deviceId, String appKey) {
        if (this.isInit) {
            RLog.d(TAG, "RtsLogUploadManager init please do not re-initialize");
        }
        if (context == null) {
            RLog.d(TAG, "context is null");
            return;
        }
        this.isInit = true;
        RtsConfigEnv rtsConfigEnv = new RtsConfigEnv(context.getApplicationContext(), version, deviceId, appKey);
        this.configEnv = rtsConfigEnv;
        rtsConfigEnv.loadLogConfig();
        ThreadExecutorManager.execute(ThreadExecutorManager.ThreadType.RTS_LOG_UPLOAD, new Runnable() { // from class: io.rong.rtslog.RtsLogUploadManager$$ExternalSyntheticLambda0
            @Override // java.lang.Runnable
            public final void run() {
                this.f$0.startUploadLoopTask();
            }
        });
    }

    public void updateRtsConfig(final String configJson) {
        if (this.isInit) {
            ThreadExecutorManager.execute(ThreadExecutorManager.ThreadType.RTS_LOG_UPLOAD, new Runnable() { // from class: io.rong.rtslog.RtsLogUploadManager.2
                @Override // java.lang.Runnable
                public void run() {
                    RtsLogUploadManager.this.configEnv.updateCacheConfig(configJson);
                    RtsLogUploadManager.this.configEnv.loadLogConfig(configJson);
                }
            });
        } else {
            RLog.d(TAG, "updateConfig - RtsLogUploadManager is null, may not init.");
        }
    }

    public void startUploadLoopTask() {
        ThreadExecutorManager.execute(ThreadExecutorManager.ThreadType.RTS_LOG_UPLOAD, this.uploadRunnable);
    }

    /* JADX INFO: Access modifiers changed from: private */
    public void moveFileToOther() throws IOException {
        RtsConfigEnv rtsConfigEnv = this.configEnv;
        if (rtsConfigEnv == null) {
            return;
        }
        String logFilePath = rtsConfigEnv.getLogFilePath();
        if (TextUtils.isEmpty(logFilePath)) {
            return;
        }
        File file = new File(logFilePath);
        if (file.exists()) {
            FileUtils.moveFileCompat(file, new File(RtsConfigEnv.getLogTmpFilePath(this.configEnv.getContext()) + File.separator + System.currentTimeMillis() + RtsLogConst.RTS_LOG_FILE_NAME));
        }
    }

    /* JADX INFO: Access modifiers changed from: private */
    public void uploadAllFile(File[] files) {
        if (files == null || files.length == 0) {
            return;
        }
        String str = TAG;
        RLog.d(str, "Start concurrent upload for " + files.length + " files");
        if (!isThreadPoolAvailable()) {
            RLog.e(str, "Thread pool not available, fallback to sequential upload");
            for (File file : files) {
                uploadFile(file);
            }
            return;
        }
        final CountDownLatch countDownLatch = new CountDownLatch(files.length);
        for (final File file2 : files) {
            try {
                this.uploadExecutor.execute(new Runnable() { // from class: io.rong.rtslog.RtsLogUploadManager$$ExternalSyntheticLambda1
                    @Override // java.lang.Runnable
                    public final void run() {
                        this.f$0.m432lambda$uploadAllFile$0$iorongrtslogRtsLogUploadManager(file2, countDownLatch);
                    }
                });
            } finally {
                this.isLoading.set(false);
            }
        }
        try {
            countDownLatch.await();
            RLog.d(TAG, "All upload tasks completed");
        } catch (InterruptedException e) {
            RLog.e(TAG, "Upload interrupted", e);
            Thread.currentThread().interrupt();
        }
    }

    /* renamed from: lambda$uploadAllFile$0$io-rong-rtslog-RtsLogUploadManager, reason: not valid java name */
    /* synthetic */ void m432lambda$uploadAllFile$0$iorongrtslogRtsLogUploadManager(File file, CountDownLatch countDownLatch) {
        try {
            try {
                uploadFile(file);
            } catch (Exception e) {
                RLog.e(TAG, "Upload file failed: " + file.getAbsolutePath(), e);
            }
        } finally {
            countDownLatch.countDown();
        }
    }

    private void uploadFile(File file) {
        String str = TAG;
        RLog.d(str, "Start uploading file: " + file.getAbsolutePath());
        RtsLogUploadTask rtsLogUploadTask = new RtsLogUploadTask(this.configEnv.getContext(), this.configEnv.getVersion(), this.configEnv.getDeviceId(), this.configEnv.getAppKey(), getInstance().getRtsConfig().getUploadUrl(), file.getAbsolutePath());
        int iExecute = rtsLogUploadTask.execute();
        if (iExecute == 200) {
            QAStatisticsHelper.INSTANCE.reportUploadResult(iExecute);
            RLog.d(str, "Upload success: " + file.getAbsolutePath());
            this.configEnv.increaseDelayTimes();
            taskResponse(rtsLogUploadTask);
            if (file.exists()) {
                RLog.d(str, "uploadFile: delete = " + file.delete());
                return;
            }
            return;
        }
        RLog.d(str, "RtsLogUploadManager is upload fail path = " + file.getAbsolutePath() + ", result: " + iExecute);
        handleUploadError();
    }

    private void handleUploadError() {
        int iIncrementAndGet = this.errorCount.incrementAndGet();
        long jCurrentTimeMillis = System.currentTimeMillis();
        long j = this.lastErrorReportTime.get();
        if (jCurrentTimeMillis - j >= ERROR_REPORT_INTERVAL) {
            if (this.lastErrorReportTime.compareAndSet(j, jCurrentTimeMillis)) {
                QAStatisticsHelper.INSTANCE.reportUploadResult(-1);
                RLog.d(TAG, "Report upload error count: " + iIncrementAndGet);
                this.errorCount.set(0);
                return;
            }
            return;
        }
        RLog.d(TAG, "Upload error occurred, current error count: " + iIncrementAndGet);
    }

    public RtsConfigEnv getRtsConfig() {
        return this.configEnv;
    }

    private void taskResponse(RtsLogUploadTask task) {
        if (TextUtils.isEmpty(task.getUploadResponse())) {
            return;
        }
        try {
            JSONObject jSONObject = new JSONObject(task.getUploadResponse());
            int iOptInt = jSONObject.optInt("nextTime");
            int iOptInt2 = jSONObject.optInt(DBHelpTool.RecordEntry.COLUMN_NAME_LEVEL);
            if (jSONObject.optInt("logSwitch") == 1) {
                this.configEnv.setUploadEnabled(true);
                this.configEnv.setIntervalUploadTime(iOptInt);
                this.configEnv.resetCurrentDelayTimes();
                this.configEnv.setLogLevel(iOptInt2);
            } else {
                this.configEnv.setUploadEnabled(false);
            }
            this.configEnv.setEnableHttps(NetUtils.isHttpsEnable());
        } catch (JSONException e) {
            RLog.e(TAG, "onTaskEnd", e);
        }
    }

    /* JADX INFO: Access modifiers changed from: private */
    public void cleanInvalidFile(File[] files) {
        if (files == null || files.length <= 0) {
            return;
        }
        for (File file : files) {
            long jCurrentTimeMillis = System.currentTimeMillis();
            try {
                jCurrentTimeMillis = file.lastModified();
            } catch (Exception unused) {
            }
            if (System.currentTimeMillis() - jCurrentTimeMillis > 10080000) {
                try {
                    RLog.d(TAG, "cleanInvalidFile: delete = " + file.delete());
                } catch (Exception unused2) {
                }
            }
        }
    }

    public boolean isInit() {
        return this.isInit;
    }

    public boolean isThreadPoolAvailable() {
        ExecutorService executorService = this.uploadExecutor;
        return (executorService == null || executorService.isShutdown() || this.uploadExecutor.isTerminated()) ? false : true;
    }

    public void cleanupExpiredErrorStats() {
        if (System.currentTimeMillis() - this.lastErrorReportTime.get() > 3600000) {
            this.errorCount.set(0);
            RLog.d(TAG, "Cleanup expired error stats");
        }
    }

    public void reset() {
        this.isInit = false;
        ExecutorService executorService = this.uploadExecutor;
        if (executorService != null && !executorService.isShutdown()) {
            this.uploadExecutor.shutdown();
            try {
                if (!this.uploadExecutor.awaitTermination(5L, TimeUnit.SECONDS)) {
                    this.uploadExecutor.shutdownNow();
                }
            } catch (InterruptedException unused) {
                this.uploadExecutor.shutdownNow();
                Thread.currentThread().interrupt();
            }
            this.uploadExecutor = Executors.newFixedThreadPool(10);
        }
        this.errorCount.set(0);
        this.lastErrorReportTime.set(0L);
    }
}
