package io.rong.common.dlog;

import java.io.File;

@Deprecated
/* loaded from: classes2.dex */
public class CrashLogWriter extends SimpleLogWriter {
    public CrashLogWriter(String logDir) {
        super(logDir + File.separator + LogEntity.CrashLogFileName);
    }

    @Override // io.rong.common.dlog.SimpleLogWriter, io.rong.common.dlog.LogWriter
    public void write(final String log) {
        internalWrite(log);
    }
}
