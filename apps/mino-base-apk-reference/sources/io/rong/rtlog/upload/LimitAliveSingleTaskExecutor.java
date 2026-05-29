package io.rong.rtlog.upload;

import java.util.concurrent.LinkedBlockingQueue;
import java.util.concurrent.ThreadPoolExecutor;
import java.util.concurrent.TimeUnit;

/* loaded from: classes3.dex */
public class LimitAliveSingleTaskExecutor {
    private static final long DEFAULT_THREAD_KEEP_ALIVE_TIME_MILLIS = 60000;
    private ThreadPoolExecutor executor;

    public LimitAliveSingleTaskExecutor() {
        ThreadPoolExecutor threadPoolExecutor = new ThreadPoolExecutor(1, 1, 60000L, TimeUnit.MILLISECONDS, new LinkedBlockingQueue());
        this.executor = threadPoolExecutor;
        threadPoolExecutor.allowCoreThreadTimeOut(true);
    }

    void execute(final Runnable runnable, final long delay) {
        this.executor.execute(new Runnable() { // from class: io.rong.rtlog.upload.LimitAliveSingleTaskExecutor.1
            @Override // java.lang.Runnable
            public void run() throws InterruptedException {
                try {
                    Thread.sleep(delay);
                } catch (InterruptedException unused) {
                    Thread.currentThread().interrupt();
                }
                runnable.run();
            }
        });
    }

    void execute(final Runnable runnable) {
        this.executor.execute(runnable);
    }

    boolean isExecutingTask() {
        return this.executor.getActiveCount() > 0;
    }
}
