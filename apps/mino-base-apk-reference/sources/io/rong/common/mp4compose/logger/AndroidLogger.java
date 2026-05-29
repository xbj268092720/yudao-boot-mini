package io.rong.common.mp4compose.logger;

import io.rong.common.rlog.RLog;

/* loaded from: classes2.dex */
public class AndroidLogger implements Logger {
    @Override // io.rong.common.mp4compose.logger.Logger
    public void debug(String tag, String message) {
        RLog.d(tag, message);
    }

    @Override // io.rong.common.mp4compose.logger.Logger
    public void error(String tag, String message, Throwable error) {
        RLog.e(tag, message, error);
    }

    @Override // io.rong.common.mp4compose.logger.Logger
    public void warning(String tag, String message) {
        RLog.w(tag, message);
    }
}
