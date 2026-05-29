package io.rong.imlib.thread;

import java.util.Objects;
import java.util.concurrent.LinkedBlockingQueue;
import java.util.concurrent.ThreadFactory;
import java.util.concurrent.ThreadPoolExecutor;
import java.util.concurrent.TimeUnit;

/* loaded from: classes3.dex */
abstract class BaseThreadPool {
    private ThreadPoolExecutor threadPoolExecutor;

    BaseThreadPool(String threadName, int corePoolSize, int maximumPoolSize, long keepAliveTime, boolean allowCoreThreadTimeOut) {
        ThreadPoolExecutor threadPoolExecutor = new ThreadPoolExecutor(corePoolSize, maximumPoolSize, keepAliveTime, TimeUnit.SECONDS, new LinkedBlockingQueue(), threadFactory(threadName));
        this.threadPoolExecutor = threadPoolExecutor;
        threadPoolExecutor.allowCoreThreadTimeOut(allowCoreThreadTimeOut);
    }

    static /* synthetic */ Thread lambda$threadFactory$0(String str, Runnable runnable) {
        return new Thread(runnable, str);
    }

    private static ThreadFactory threadFactory(final String name) {
        return new ThreadFactory() { // from class: io.rong.imlib.thread.BaseThreadPool$$ExternalSyntheticLambda0
            @Override // java.util.concurrent.ThreadFactory
            public final Thread newThread(Runnable runnable) {
                return BaseThreadPool.lambda$threadFactory$0(name, runnable);
            }
        };
    }

    public void execute(final IAction act) {
        ThreadPoolExecutor threadPoolExecutor = this.threadPoolExecutor;
        Objects.requireNonNull(act);
        threadPoolExecutor.execute(new Runnable() { // from class: io.rong.imlib.thread.BaseThreadPool$$ExternalSyntheticLambda1
            @Override // java.lang.Runnable
            public final void run() {
                act.action();
            }
        });
    }

    public ThreadPoolExecutor getExecutor() {
        return this.threadPoolExecutor;
    }
}
