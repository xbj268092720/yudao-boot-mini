package io.rong.common.dlog;

import io.rong.common.dlog.DLog;
import java.util.Vector;
import java.util.concurrent.ScheduledExecutorService;
import java.util.concurrent.ScheduledFuture;
import java.util.concurrent.TimeUnit;

@Deprecated
/* loaded from: classes2.dex */
public class RealTimeLogWriter implements LogWriter {
    private static final int Interval = 5;
    private static final int MAX_SIZE = 100;
    private ScheduledExecutorService executorService;
    private ScheduledFuture future;
    private Vector<String> lruLog = new Vector<>();
    private long startTime;
    private LogThresholdCallback thresholdCallback;

    @Override // io.rong.common.dlog.LogWriter
    public void close() {
    }

    @Override // io.rong.common.dlog.LogWriter
    public void flush() {
    }

    @Override // io.rong.common.dlog.LogWriter
    public void flushAndReport(boolean isNeedFlush, LogReporter logReporter, final DLog.ILogUploadCallback callback) {
    }

    @Override // io.rong.common.dlog.LogWriter
    public void open() {
    }

    public RealTimeLogWriter(ScheduledExecutorService executorService, LogThresholdCallback callback) {
        this.executorService = executorService;
        this.thresholdCallback = callback;
    }

    @Override // io.rong.common.dlog.LogWriter
    public void write(String log) {
        if (this.startTime == 0) {
            this.startTime = System.currentTimeMillis();
        }
        this.lruLog.add(log);
        if (this.lruLog.size() > 100) {
            this.lruLog.remove(0);
        }
        ScheduledFuture scheduledFuture = this.future;
        if (scheduledFuture == null || scheduledFuture.isDone()) {
            this.future = this.executorService.schedule(new Runnable() { // from class: io.rong.common.dlog.RealTimeLogWriter.1
                @Override // java.lang.Runnable
                public void run() {
                    RealTimeLogWriter.this.thresholdCallback.onTimeout(RealTimeLogWriter.this.lruLog, RealTimeLogWriter.this.startTime + "", System.currentTimeMillis() + "");
                    RealTimeLogWriter.this.lruLog.clear();
                    RealTimeLogWriter.this.startTime = 0L;
                }
            }, 5L, TimeUnit.SECONDS);
        }
    }
}
