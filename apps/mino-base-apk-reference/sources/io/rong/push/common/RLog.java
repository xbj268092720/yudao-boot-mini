package io.rong.push.common;

/* loaded from: classes3.dex */
public class RLog {
    private static final boolean DEBUG = true;

    public static void i(String tag, String msg) {
        log(tag, msg, 'i');
    }

    public static void v(String tag, String msg) {
        log(tag, msg, 'v');
    }

    public static void d(String tag, String msg) {
        log(tag, msg, 'd');
    }

    public static void e(String tag, String msg) {
        log(tag, msg, 'e');
    }

    private static void log(String tag, String msg, char level) {
        String str = "RongLog-Push[" + tag + "]";
        if ('e' == level) {
            io.rong.common.rlog.RLog.e(str, msg);
            return;
        }
        if ('w' == level) {
            io.rong.common.rlog.RLog.w(str, msg);
            return;
        }
        if ('d' == level) {
            io.rong.common.rlog.RLog.d(str, msg);
        } else if ('i' == level) {
            io.rong.common.rlog.RLog.i(str, msg);
        } else {
            io.rong.common.rlog.RLog.v(str, msg);
        }
    }
}
