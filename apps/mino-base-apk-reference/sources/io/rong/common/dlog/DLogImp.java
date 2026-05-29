package io.rong.common.dlog;

import android.content.Context;
import android.net.ConnectivityManager;
import android.net.NetworkInfo;
import android.os.Looper;
import android.os.Process;
import android.text.TextUtils;
import android.util.Log;
import android.util.SparseArray;
import androidx.exifinterface.media.ExifInterface;
import androidx.media3.exoplayer.ExoPlayer;
import com.alipay.sdk.m.y.l;
import io.rong.common.dlog.DLog;
import io.rong.common.rlog.RLog;
import io.rong.imlib.statistics.CrashDetails;
import java.io.File;
import java.lang.Thread;
import java.text.SimpleDateFormat;
import java.util.ArrayList;
import java.util.Date;
import java.util.Locale;
import java.util.TimeZone;
import java.util.Timer;
import java.util.TimerTask;
import java.util.Vector;
import org.json.JSONException;

@Deprecated
/* loaded from: classes2.dex */
class DLogImp extends DLog {
    private static ArrayList<String> levelArray = new ArrayList<>();
    private static SparseArray<String> typeArray = new SparseArray<>();
    private Context context;
    private LogWriter crashLogWriter;
    private LogWriter fileLogWriter;
    private LogReporter logReporter;
    private LogWriter realTimeLogWriter;
    private LogThreadPool threadPool = new LogThreadPool(3);

    static {
        levelArray.add("N");
        levelArray.add("F");
        levelArray.add(ExifInterface.LONGITUDE_EAST);
        levelArray.add(ExifInterface.LONGITUDE_WEST);
        levelArray.add("I");
        levelArray.add("D");
        levelArray.add(ExifInterface.GPS_MEASUREMENT_INTERRUPTED);
        typeArray.put(1, "APP");
        typeArray.put(2, "PTC");
        typeArray.put(4, "ENV");
        typeArray.put(8, "DET");
        typeArray.put(16, "CON");
        typeArray.put(32, "RCO");
        typeArray.put(64, "CRM");
        typeArray.put(128, "MSG");
        typeArray.put(256, "MED");
        typeArray.put(512, "LOG");
        typeArray.put(1024, "DEB");
        typeArray.put(2048, "CRS");
        typeArray.put(4096, "RTC");
        typeArray.put(8192, "EPT");
    }

    public DLogImp(final Context context, String appKey, final String sdkVer) throws JSONException {
        this.context = context;
        LogEntity.init(context);
        this.fileLogWriter = new SimpleLogWriter(LogEntity.getInstance().getLogDir() + File.separator + LogEntity.LogFileName, new LogThresholdCallback() { // from class: io.rong.common.dlog.DLogImp.1
            @Override // io.rong.common.dlog.LogThresholdCallback
            public void onSize(long size) {
                if (size > LogEntity.getInstance().getFileMaxSize()) {
                    DLogImp.this.fileLogWriter.flush();
                }
            }
        });
        this.crashLogWriter = new CrashLogWriter(LogEntity.getInstance().getLogDir());
        this.realTimeLogWriter = new RealTimeLogWriter(this.threadPool.getExecutorService(), new LogThresholdCallback() { // from class: io.rong.common.dlog.DLogImp.2
            @Override // io.rong.common.dlog.LogThresholdCallback
            void onTimeout(Vector<String> lruLog, String startTime, String endTime) {
            }
        });
        this.logReporter = new LogReporter(this.threadPool);
        Timer timer = new Timer();
        if (LogEntity.getInstance().getLogMode() != 1 && LogEntity.getInstance().getMonitorLevel() > 0 && LogEntity.getInstance().getMonitorType() > 0) {
            timer.schedule(new TimerTask() { // from class: io.rong.common.dlog.DLogImp.3
                @Override // java.util.TimerTask, java.lang.Runnable
                public void run() {
                    DLogImp.this.fileLogWriter.flushAndReport(true, DLogImp.this.logReporter, null);
                }
            }, LogEntity.getInstance().getUploadTimeInterval(), LogEntity.getInstance().getUploadTimeInterval());
        }
        RLog.i("FwLog", "init FwLog: LogMode = " + LogEntity.getInstance().getLogMode() + ", monitorLevel = " + LogEntity.getInstance().getMonitorLevel() + ", monitorType = " + LogEntity.getInstance().getMonitorType());
        if (LogEntity.getInstance().getLogMode() != 1 && LogEntity.getInstance().getMonitorLevel() > 0 && LogEntity.getInstance().getMonitorType() > 0) {
            RLog.d("FwLog", "upload the last log");
            this.fileLogWriter.flushAndReport(true, this.logReporter, null);
        }
        writeLogHeader();
        LogEntity.getInstance().setAppKey(appKey);
        LogEntity.getInstance().setSdkVer(sdkVer);
        timer.schedule(new TimerTask() { // from class: io.rong.common.dlog.DLogImp.4
            @Override // java.util.TimerTask, java.lang.Runnable
            public void run() {
                final Thread.UncaughtExceptionHandler defaultUncaughtExceptionHandler = Thread.getDefaultUncaughtExceptionHandler();
                Thread.setDefaultUncaughtExceptionHandler(new Thread.UncaughtExceptionHandler() { // from class: io.rong.common.dlog.DLogImp.4.1
                    @Override // java.lang.Thread.UncaughtExceptionHandler
                    public void uncaughtException(Thread t, Throwable e) throws JSONException {
                        String string = e.toString();
                        if (!TextUtils.isEmpty(string) && string.contains(":")) {
                            string = string.substring(0, string.indexOf(":"));
                        }
                        DLog.write(1, 2048, DLog.LogTag.L_CRASH_MAIN_TRB_F.getTag(), "stack|reason|env", DLog.stackToString(e), string, CrashDetails.getIMCrashData(context, e.toString()));
                        Thread.UncaughtExceptionHandler uncaughtExceptionHandler = defaultUncaughtExceptionHandler;
                        if (uncaughtExceptionHandler != null) {
                            uncaughtExceptionHandler.uncaughtException(t, e);
                        }
                    }
                });
            }
        }, ExoPlayer.DEFAULT_DETACH_SURFACE_TIMEOUT_MS);
    }

    private void writeLogHeader() throws JSONException {
        writeLog(System.currentTimeMillis(), 4, 512, "Log-Opened", DLog.formatMetaJson(false, Process.myPid(), Thread.currentThread().getId(), Looper.getMainLooper().getThread().getId(), null, new Object[0]));
    }

    public String formatLog(final long timestamp, final int level, final int type, String tag, final String metaJson) {
        if (LogEntity.getInstance().getLogMode() != 0 || level <= LogEntity.getInstance().getConsoleLogLevel()) {
            showConsoleLog(level, tag, metaJson);
            if (LogEntity.getInstance().getLogListener() != null) {
                LogEntity.getInstance().getLogListener().onLogEvent("[RC:" + tag + "]" + metaJson);
            }
        }
        if (LogEntity.getInstance().getLogMode() == 0 && (level > LogEntity.getInstance().getMonitorLevel() || (LogEntity.getInstance().getMonitorType() & type) == 0)) {
            return null;
        }
        if (LogEntity.getInstance().getLogMode() == 1) {
            SimpleDateFormat simpleDateFormat = new SimpleDateFormat("yy-MM-dd HH:mm:ss.SSS", Locale.US);
            simpleDateFormat.setTimeZone(TimeZone.getTimeZone("gmt"));
            return "{\"time\":\"" + simpleDateFormat.format(new Date(timestamp)) + "\",\"level\":\"" + levelArray.get(level) + "\",\"type\":\"" + typeArray.get(type) + "\",\"tag\":\"" + tag + "\",\"meta\":" + metaJson + l.d;
        }
        return "{\"time\":" + timestamp + ",\"level\":\"" + levelArray.get(level) + "\",\"type\":\"" + typeArray.get(type) + "\",\"tag\":\"" + tag + "\",\"meta\":" + metaJson + l.d;
    }

    public void uploadLog(DLog.ILogUploadCallback callback) {
        this.fileLogWriter.flushAndReport(true, this.logReporter, callback);
    }

    public void writeLog(final long timestamp, final int level, final int type, String tag, final String metaJson) {
        String log = formatLog(timestamp, level, type, tag, metaJson);
        if (log != null) {
            if (type == 2048) {
                this.crashLogWriter.write(log);
            } else {
                this.fileLogWriter.write(log);
            }
        }
    }

    private static void showConsoleLog(int level, String tag, String log) {
        String str = "[RC:" + tag + "]";
        switch (level) {
            case 1:
                Log.wtf(str, log);
                break;
            case 2:
                Log.e(str, log);
                break;
            case 3:
                Log.w(str, log);
                break;
            case 4:
                Log.i(str, log);
                break;
            case 5:
                Log.d(str, log);
                break;
            case 6:
                Log.v(str, log);
                break;
        }
    }

    public void writeRtLog(final long timestamp, int level, int type, String tag, String metaJson) {
        String rtLog;
        if (LogEntity.getInstance().getLogMode() == 0 && isNetworkOnline() && (rtLog = formatRtLog(timestamp, level, type, tag, metaJson)) != null) {
            this.realTimeLogWriter.write(rtLog);
        }
    }

    private boolean isNetworkOnline() {
        Context context = this.context;
        if (context == null) {
            return false;
        }
        ConnectivityManager connectivityManager = (ConnectivityManager) context.getSystemService("connectivity");
        NetworkInfo activeNetworkInfo = connectivityManager != null ? connectivityManager.getActiveNetworkInfo() : null;
        return activeNetworkInfo != null && activeNetworkInfo.isConnected();
    }

    public String formatRtLog(final long timestamp, final int level, final int type, String tag, final String metaJson) {
        return "{\"time\":" + timestamp + ",\"level\":\"" + levelArray.get(level) + "\",\"type\":\"" + typeArray.get(type) + "\",\"tag\":\"" + tag + "\",\"meta\":" + metaJson + l.d;
    }
}
