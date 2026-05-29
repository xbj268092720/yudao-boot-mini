package io.rong.common.tools;

import java.util.concurrent.LinkedBlockingQueue;
import java.util.concurrent.ThreadFactory;
import java.util.concurrent.ThreadPoolExecutor;
import java.util.concurrent.TimeUnit;

/* loaded from: classes2.dex */
public class ThreadExecutorManager {
    private static final int DEAFULT_KEEP_ALIVE = 60;
    private static final int ONE_THREAD_COUNT = 1;
    private static ThreadPoolExecutor rtsLogUploadExecutor;
    private static ThreadPoolExecutor rtsLogWriteExecutor;

    public class ThreadType {
        public static final String RTS_LOG_UPLOAD = "RTS_LOG_UPLOAD";
        public static final String RTS_LOG_WRITE = "RTS_LOG_WRITE";

        public ThreadType() {
        }
    }

    public static ThreadPoolExecutor obtain(String threadType) {
        if (ThreadType.RTS_LOG_UPLOAD.equals(threadType)) {
            if (rtsLogUploadExecutor == null) {
                rtsLogUploadExecutor = new ThreadPoolExecutor(1, 1, 60L, TimeUnit.SECONDS, new LinkedBlockingQueue(), getThreadFactory(threadType), new ThreadPoolExecutor.DiscardOldestPolicy());
            }
            return rtsLogUploadExecutor;
        }
        if (!ThreadType.RTS_LOG_WRITE.equals(threadType)) {
            return null;
        }
        if (rtsLogWriteExecutor == null) {
            rtsLogWriteExecutor = new ThreadPoolExecutor(1, 1, 60L, TimeUnit.SECONDS, new LinkedBlockingQueue(), getThreadFactory(threadType), new ThreadPoolExecutor.DiscardOldestPolicy());
        }
        return rtsLogWriteExecutor;
    }

    public static void execute(String threadType, Runnable runnable) {
        ThreadPoolExecutor threadPoolExecutorObtain = obtain(threadType);
        if (threadPoolExecutorObtain != null) {
            threadPoolExecutorObtain.execute(runnable);
        }
    }

    private static ThreadFactory getThreadFactory(final String name) {
        return new ThreadFactory() { // from class: io.rong.common.tools.ThreadExecutorManager$$ExternalSyntheticLambda0
            @Override // java.util.concurrent.ThreadFactory
            public final Thread newThread(Runnable runnable) {
                return ThreadExecutorManager.lambda$getThreadFactory$0(name, runnable);
            }
        };
    }

    static /* synthetic */ Thread lambda$getThreadFactory$0(String str, Runnable runnable) {
        return new Thread(runnable, str);
    }
}
