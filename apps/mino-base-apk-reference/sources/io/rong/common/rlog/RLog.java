package io.rong.common.rlog;

import io.rong.common.fwlog.FwLog;

/* loaded from: classes2.dex */
public class RLog {
    public static final int D = 5;
    public static final int E = 2;
    public static final int F = 1;
    public static final int I = 4;
    public static final int NONE = 0;
    static final String TAG = "RongLog";
    public static final int V = 6;
    public static final int W = 3;

    public static void setFileMaxSize(long pMaxSize) {
    }

    public static void setLogLevel(int pLevel) {
        setLogLevel(pLevel, true);
    }

    public static void setLogLevel(int pLevel, boolean isInitProgress) {
        FwLog.setConsoleLogLevel(pLevel);
    }

    public static int v(String tag, String msg) {
        return write(6, TAG, "[ " + tag + " ] " + msg);
    }

    public static int d(String tag, String msg) {
        return write(5, TAG, "[ " + tag + " ] " + msg);
    }

    public static int i(String tag, String msg) {
        return write(4, TAG, "[ " + tag + " ] " + msg);
    }

    public static int w(String tag, String msg) {
        return write(3, TAG, "[ " + tag + " ] " + msg);
    }

    public static int e(String tag, String msg) {
        return write(2, TAG, "[ " + tag + " ] " + msg);
    }

    public static int e(String tag, String msg, Throwable tr) {
        return write(2, TAG, "[ " + tag + " ] " + msg, tr);
    }

    public static int f(String tag, String msg) {
        return write(1, TAG, "[ " + tag + " ] " + msg);
    }

    private static int write(int level, String tag, String msg) {
        return write(level, tag, msg, null);
    }

    private static int write(int level, String tag, String msg, Throwable tr) {
        FwLog.write(level, 0, tag, msg, System.currentTimeMillis(), false);
        return 0;
    }
}
