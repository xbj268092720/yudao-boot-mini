package io.rong.common.dlog;

import io.rong.common.dlog.DLog;

@Deprecated
/* loaded from: classes2.dex */
public interface LogWriter {
    void close();

    void flush();

    void flushAndReport(boolean isNeedFlush, LogReporter logReporter, DLog.ILogUploadCallback callback);

    void open();

    void write(String log);
}
