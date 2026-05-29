package com.dtf.toyger.base;

import android.util.Log;
import com.dtf.face.log.RecordService;

/* loaded from: classes.dex */
public class ToygerLog {
    public static final String DIAGNOSE = "diagnose";
    private static boolean ENABLE = true;
    private static final String TAG = "Toyger";
    private static final String TAG_PREFIX = "Toyger_";
    private static ToygerLogger sTargetLogger = new a();

    public static final class a extends ToygerLogger {
        @Override // com.dtf.toyger.base.ToygerLogger
        public int debug(String str, String str2) {
            return Log.d(str, str2);
        }

        @Override // com.dtf.toyger.base.ToygerLogger
        public int error(String str, String str2) {
            return Log.e(str, str2);
        }

        @Override // com.dtf.toyger.base.ToygerLogger
        public String getStackTraceString(Throwable th) {
            return RecordService.getStackTraceString(th);
        }

        @Override // com.dtf.toyger.base.ToygerLogger
        public int info(String str, String str2) {
            return Log.i(str, str2);
        }

        @Override // com.dtf.toyger.base.ToygerLogger
        public int verbose(String str, String str2) {
            return Log.v(str, str2);
        }

        @Override // com.dtf.toyger.base.ToygerLogger
        public int warn(String str, String str2) {
            return Log.w(str, str2);
        }
    }

    private ToygerLog() {
    }

    public static void d(String str) {
        if (ENABLE) {
            sTargetLogger.d(TAG, str);
        }
    }

    public static void e(String str) {
        if (ENABLE) {
            sTargetLogger.e(TAG, str);
        }
    }

    public static void i(String str) {
        if (ENABLE) {
            sTargetLogger.i(TAG, str);
        }
    }

    public static void setEnable(boolean z) {
        ENABLE = z;
    }

    public static void setLogger(ToygerLogger toygerLogger) {
        sTargetLogger = toygerLogger;
    }

    public static void v(String str) {
        if (ENABLE) {
            sTargetLogger.v(TAG, str);
        }
    }

    public static void w(String str) {
        if (ENABLE) {
            sTargetLogger.w(TAG, str);
        }
    }

    public static void d(String str, String str2) {
        if (ENABLE) {
            sTargetLogger.d(TAG_PREFIX + str, str2);
        }
    }

    public static void e(String str, String str2) {
        if (ENABLE) {
            sTargetLogger.e(TAG_PREFIX + str, str2);
        }
    }

    public static void i(String str, String str2) {
        if (ENABLE) {
            sTargetLogger.i(TAG_PREFIX + str, str2);
        }
    }

    public static void v(String str, String str2) {
        if (ENABLE) {
            sTargetLogger.v(TAG_PREFIX + str, str2);
        }
    }

    public static void w(String str, String str2) {
        if (ENABLE) {
            sTargetLogger.w(TAG_PREFIX + str, str2);
        }
    }

    public static void e(Throwable th) {
        if (ENABLE) {
            sTargetLogger.e(TAG, th);
        }
    }

    public static void w(Throwable th) {
        if (ENABLE) {
            sTargetLogger.w(TAG, th);
        }
    }

    public static void e(String str, Throwable th) {
        if (ENABLE) {
            sTargetLogger.e(TAG_PREFIX + str, th);
        }
    }

    public static void w(String str, Throwable th) {
        if (ENABLE) {
            sTargetLogger.w(TAG_PREFIX + str, th);
        }
    }

    public static void e(String str, String str2, Throwable th) {
        if (ENABLE) {
            sTargetLogger.e(TAG_PREFIX + str, str2, th);
        }
    }

    public static void w(String str, String str2, Throwable th) {
        if (ENABLE) {
            sTargetLogger.w(TAG_PREFIX + str, str2, th);
        }
    }
}
