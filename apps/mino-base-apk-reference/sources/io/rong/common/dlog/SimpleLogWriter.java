package io.rong.common.dlog;

import android.os.Handler;
import android.os.HandlerThread;
import com.alibaba.sdk.android.oss.signer.SignParameters;
import io.rong.common.dlog.DLog;
import io.rong.common.rlog.RLog;
import io.rong.common.rlog.RLogConfig;
import java.io.File;
import java.io.FileWriter;
import java.io.IOException;
import org.json.JSONException;

@Deprecated
/* loaded from: classes2.dex */
public class SimpleLogWriter implements LogWriter {
    private static final String TAG = "SimpleLogWriter";
    private FileWriter fileWriter;
    private File logFile;
    protected String logPath;
    private LogThresholdCallback sizeCallback;
    private Handler writeHandler;

    protected String getZipFileSuffix() {
        return RLogConfig.ZIP_SUFFIX;
    }

    public SimpleLogWriter(String logPath) {
        this.logPath = logPath;
        open();
    }

    protected SimpleLogWriter(String logPath, LogThresholdCallback callback) {
        HandlerThread handlerThread = new HandlerThread("cn.rongcloud.fwLogWriter");
        handlerThread.start();
        this.writeHandler = new Handler(handlerThread.getLooper());
        this.sizeCallback = callback;
        this.logPath = logPath;
        open();
    }

    @Override // io.rong.common.dlog.LogWriter
    public void write(final String log) {
        if (Thread.currentThread().getName().equals("cn.rongcloud.fwLogWriter")) {
            internalWrite(log);
        } else {
            this.writeHandler.post(new Runnable() { // from class: io.rong.common.dlog.SimpleLogWriter.1
                @Override // java.lang.Runnable
                public void run() {
                    SimpleLogWriter.this.internalWrite(log);
                }
            });
        }
    }

    protected final void internalWrite(String log) {
        try {
            FileWriter fileWriter = this.fileWriter;
            if (fileWriter != null) {
                fileWriter.write(log + SignParameters.NEW_LINE);
                this.fileWriter.flush();
            }
        } catch (IOException e) {
            RLog.e("FwLog", "write file error " + this.logPath);
            e.printStackTrace();
        }
        LogThresholdCallback logThresholdCallback = this.sizeCallback;
        if (logThresholdCallback != null) {
            logThresholdCallback.onSize(this.logFile.length());
        }
    }

    /* JADX INFO: Access modifiers changed from: private */
    public void flushAndStamp() throws JSONException {
        File file = new File(this.logPath);
        this.logFile = file;
        if (!file.exists() || this.logFile.length() == 0) {
            RLog.e("FwLog", "file not exist " + this.logPath);
            return;
        }
        close();
        long startLogTime = LogEntity.getInstance().getStartLogTime();
        long jLastModified = this.logFile.lastModified();
        if (jLastModified == 0) {
            jLastModified = System.currentTimeMillis();
        }
        String str = startLogTime + "_" + jLastModified + getZipFileSuffix();
        if (LogZipper.gzipFile(this.logFile.getAbsolutePath(), LogEntity.getInstance().getLogDir() + File.separator + str)) {
            if (!this.logFile.delete()) {
                RLog.e(TAG, "delete failed!!!");
            }
            open();
            LogEntity.getInstance().addLogStamp(str);
        }
        LogEntity.getInstance().setStartLogTime(System.currentTimeMillis());
        RLog.e("FwLog", "zip file logPath = " + this.logPath);
    }

    @Override // io.rong.common.dlog.LogWriter
    public void flush() {
        this.writeHandler.post(new Runnable() { // from class: io.rong.common.dlog.SimpleLogWriter.2
            @Override // java.lang.Runnable
            public void run() throws JSONException {
                SimpleLogWriter.this.flushAndStamp();
            }
        });
    }

    @Override // io.rong.common.dlog.LogWriter
    public void flushAndReport(final boolean isNeedFlush, final LogReporter logReporter, final DLog.ILogUploadCallback callback) {
        if (LogEntity.getInstance().getUserId() != null) {
            this.writeHandler.post(new Runnable() { // from class: io.rong.common.dlog.SimpleLogWriter.3
                @Override // java.lang.Runnable
                public void run() throws JSONException {
                    if (isNeedFlush) {
                        SimpleLogWriter.this.flushAndStamp();
                    }
                    logReporter.reportFileLog(callback);
                }
            });
        } else if (callback != null) {
            callback.onLogUploaded(-1);
        }
    }

    @Override // io.rong.common.dlog.LogWriter
    public void open() {
        this.logFile = new File(this.logPath);
        try {
            this.fileWriter = new FileWriter(this.logFile, true);
        } catch (IOException e) {
            RLog.e("FwLog", "open file error " + this.logPath);
            e.printStackTrace();
        }
    }

    @Override // io.rong.common.dlog.LogWriter
    public void close() {
        try {
            FileWriter fileWriter = this.fileWriter;
            if (fileWriter != null) {
                fileWriter.close();
            }
        } catch (IOException e) {
            RLog.e("FwLog", "close file error " + this.logPath);
            e.printStackTrace();
        }
    }
}
