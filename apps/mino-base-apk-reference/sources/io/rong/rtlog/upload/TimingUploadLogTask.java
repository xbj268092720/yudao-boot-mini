package io.rong.rtlog.upload;

import android.content.Context;
import android.text.TextUtils;
import io.rong.common.rlog.RLog;
import io.rong.imlib.common.DeviceUtils;
import io.rong.imlib.navigation.NavigationCacheHelper;
import io.rong.rtlog.RtCronListener;
import java.io.File;
import java.io.FileOutputStream;
import java.io.IOException;
import java.util.concurrent.CountDownLatch;
import java.util.concurrent.atomic.AtomicBoolean;

/* loaded from: classes3.dex */
public class TimingUploadLogTask extends UploadLogTask {
    private static final String TAG = "TimingUploadLogTask";
    private static final String TIMING_UPLOAD_URL_FORMAT = "%s?version=%s&appkey=%s&userId=%s&deviceId=%s&deviceInfo=%s&platform=Android";
    private final String appKey;
    private final Context context;
    private final String deviceId;
    private final String logCacheDir;
    private int queryEndRecordId;
    private String queryFromTable;
    private String queryToTable;
    private final int uploadLevel;
    private String uploadResponse;
    private final String uploadUrl;
    private final String version;

    public TimingUploadLogTask(Context context, String version, String deviceId, String appKey, int logLevel, String uploadUrl, String logCacheDir) {
        this.context = context;
        this.version = version;
        this.deviceId = deviceId;
        this.appKey = appKey;
        this.uploadLevel = logLevel;
        this.uploadUrl = uploadUrl;
        this.logCacheDir = logCacheDir;
    }

    @Override // io.rong.rtlog.upload.UploadLogTask
    public boolean execute() throws Throwable {
        String logFile = getLogFile();
        if (logFile == null) {
            return false;
        }
        File file = new File(logFile);
        if (file.exists() && file.length() == 0) {
            if (!file.delete()) {
                return true;
            }
            RLog.d(TAG, "upload file is empty,so do not upload and delete it.");
            return true;
        }
        boolean zUpload = upload(logFile);
        if (zUpload) {
            RtLogNativeProxy.reportTimingUploadFinished(this.queryFromTable, this.queryToTable, this.queryEndRecordId, System.currentTimeMillis());
        }
        return zUpload;
    }

    @Override // io.rong.rtlog.upload.UploadLogTask
    protected String getUploadUrl() {
        return String.format(TIMING_UPLOAD_URL_FORMAT, this.uploadUrl, encodeParams(this.version), encodeParams(this.appKey), encodeParams(getLocalUserId()), encodeParams(this.deviceId), encodeParams(DeviceUtils.getDeviceBandModelVersion()));
    }

    private String getLocalUserId() {
        return NavigationCacheHelper.getUserId(this.context);
    }

    @Override // io.rong.rtlog.upload.UploadLogTask
    protected void onUploadResponse(String response) {
        this.uploadResponse = response;
    }

    public String getUploadResponse() {
        return this.uploadResponse;
    }

    /* JADX WARN: Removed duplicated region for block: B:85:0x0154 A[EXC_TOP_SPLITTER, SYNTHETIC] */
    /*
        Code decompiled incorrectly, please refer to instructions dump.
    */
    private String getLogFile() throws Throwable {
        final FileOutputStream fileOutputStream;
        boolean zDelete;
        String str;
        StringBuilder sb;
        String initLogFileName = InitLogManager.getInstance().getInitLogFileName();
        if (!initLogFileName.isEmpty()) {
            return initLogFileName;
        }
        final CountDownLatch countDownLatch = new CountDownLatch(1);
        FileOutputStream fileOutputStream2 = null;
        if (this.logCacheDir == null) {
            return null;
        }
        File file = new File(this.logCacheDir, "t_" + System.currentTimeMillis() + "_log_cache");
        if (file.getParentFile() != null && !file.getParentFile().exists() && !file.getParentFile().mkdirs()) {
            RLog.d(TAG, "getLogFile mkdirs return false");
        }
        final AtomicBoolean atomicBoolean = new AtomicBoolean(false);
        try {
            try {
                fileOutputStream = new FileOutputStream(file);
                try {
                    RtLogNativeProxy.setQueryTimingLogListener(new RtCronListener() { // from class: io.rong.rtlog.upload.TimingUploadLogTask.1
                        @Override // io.rong.rtlog.RtCronListener
                        public void notifyCron(String recordItem) throws IOException {
                            if (TextUtils.isEmpty(recordItem)) {
                                return;
                            }
                            try {
                                fileOutputStream.write((recordItem.trim() + "\r\n").getBytes());
                            } catch (IOException e) {
                                RLog.e(TimingUploadLogTask.TAG, "getLogFile write log error", e);
                            }
                        }

                        @Override // io.rong.rtlog.RtCronListener
                        public void notifyCronEnd(int result, String firstTableName, String lastTableName, int lastRecordId) {
                            if (result != 0) {
                                RLog.e(TimingUploadLogTask.TAG, "getLogFile NotifyFullEnd result:" + result);
                            } else {
                                atomicBoolean.set(true);
                                TimingUploadLogTask.this.queryFromTable = firstTableName;
                                TimingUploadLogTask.this.queryToTable = lastTableName;
                                TimingUploadLogTask.this.queryEndRecordId = lastRecordId;
                            }
                            countDownLatch.countDown();
                        }
                    });
                    RtLogNativeProxy.queryTimingLog(this.uploadLevel);
                    countDownLatch.await();
                    fileOutputStream.flush();
                    if (!atomicBoolean.get()) {
                        try {
                            fileOutputStream.close();
                        } catch (IOException unused) {
                            RLog.i(TAG, "getLogFile ignored ");
                        }
                        if (!atomicBoolean.get() && file.exists()) {
                            RLog.i(TAG, "delete result is " + file.delete());
                        }
                        return null;
                    }
                    String absolutePath = file.getAbsolutePath();
                    try {
                        fileOutputStream.close();
                    } catch (IOException unused2) {
                        RLog.i(TAG, "getLogFile ignored ");
                    }
                    if (!atomicBoolean.get() && file.exists()) {
                        RLog.i(TAG, "delete result is " + file.delete());
                    }
                    return absolutePath;
                } catch (IOException e) {
                    e = e;
                    RLog.e(TAG, "getLogFile", e);
                    if (fileOutputStream != null) {
                        try {
                            fileOutputStream.close();
                        } catch (IOException unused3) {
                            RLog.i(TAG, "getLogFile ignored ");
                        }
                    }
                    if (!atomicBoolean.get() && file.exists()) {
                        zDelete = file.delete();
                        str = TAG;
                        sb = new StringBuilder("delete result is ");
                        RLog.i(str, sb.append(zDelete).toString());
                    }
                    return null;
                } catch (InterruptedException e2) {
                    e = e2;
                    RLog.e(TAG, "getLogFile", e);
                    Thread.currentThread().interrupt();
                    if (fileOutputStream != null) {
                        try {
                            fileOutputStream.close();
                        } catch (IOException unused4) {
                            RLog.i(TAG, "getLogFile ignored ");
                        }
                    }
                    if (!atomicBoolean.get() && file.exists()) {
                        zDelete = file.delete();
                        str = TAG;
                        sb = new StringBuilder("delete result is ");
                        RLog.i(str, sb.append(zDelete).toString());
                    }
                    return null;
                }
            } catch (Throwable th) {
                th = th;
                fileOutputStream2 = null;
                if (fileOutputStream2 != null) {
                    try {
                        fileOutputStream2.close();
                    } catch (IOException unused5) {
                        RLog.i(TAG, "getLogFile ignored ");
                    }
                }
                if (!atomicBoolean.get() || !file.exists()) {
                    throw th;
                }
                RLog.i(TAG, "delete result is " + file.delete());
                throw th;
            }
        } catch (IOException e3) {
            e = e3;
            fileOutputStream = null;
        } catch (InterruptedException e4) {
            e = e4;
            fileOutputStream = null;
        } catch (Throwable th2) {
            th = th2;
            if (fileOutputStream2 != null) {
            }
            if (!atomicBoolean.get()) {
                throw th;
            }
            throw th;
        }
    }
}
