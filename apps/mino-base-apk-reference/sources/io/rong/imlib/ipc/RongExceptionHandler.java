package io.rong.imlib.ipc;

import android.content.Context;
import io.rong.common.FileUtils;
import io.rong.common.rlog.RLog;
import io.rong.common.rlog.RLogConfig;
import java.io.File;
import java.io.FileOutputStream;
import java.io.IOException;
import java.io.PrintStream;
import java.lang.Thread;
import java.text.SimpleDateFormat;
import java.util.Date;
import java.util.Locale;

/* loaded from: classes.dex */
public class RongExceptionHandler implements Thread.UncaughtExceptionHandler {
    private static final String TAG = "RongExceptionHandler";
    private Context mContext;

    public RongExceptionHandler(Context context) {
        this.mContext = context;
    }

    @Override // java.lang.Thread.UncaughtExceptionHandler
    public void uncaughtException(Thread thread, Throwable ex) throws Throwable {
        FileOutputStream fileOutputStream;
        File file = new File(FileUtils.getCachePath(this.mContext, "crashlog") + "/crash_" + new SimpleDateFormat("yyyyMMdd_HHmmss", Locale.getDefault()).format(new Date(System.currentTimeMillis())) + RLogConfig.LOG_SUFFIX);
        FileOutputStream fileOutputStream2 = null;
        try {
            try {
                try {
                    if (!file.createNewFile()) {
                        RLog.e(TAG, "crashFile.createNewFile() failed");
                    }
                    fileOutputStream = new FileOutputStream(file);
                } catch (Exception e) {
                    e = e;
                }
            } catch (Throwable th) {
                th = th;
            }
        } catch (IOException e2) {
            RLog.e(TAG, "uncaughtException", e2);
        }
        try {
            PrintStream printStream = new PrintStream(fileOutputStream);
            ex.printStackTrace(printStream);
            printStream.close();
            fileOutputStream.close();
        } catch (Exception e3) {
            e = e3;
            fileOutputStream2 = fileOutputStream;
            RLog.e(TAG, "Exception", e);
            if (fileOutputStream2 != null) {
                fileOutputStream2.close();
            }
            RLog.e(TAG, "uncaughtException", ex);
            Runtime.getRuntime().exit(2);
        } catch (Throwable th2) {
            th = th2;
            fileOutputStream2 = fileOutputStream;
            if (fileOutputStream2 != null) {
                try {
                    fileOutputStream2.close();
                } catch (IOException e4) {
                    RLog.e(TAG, "uncaughtException", e4);
                }
            }
            throw th;
        }
        RLog.e(TAG, "uncaughtException", ex);
        Runtime.getRuntime().exit(2);
    }
}
