package io.rong.imlib.thread;

import java.util.concurrent.ThreadPoolExecutor;

/* loaded from: classes3.dex */
public class SingleThreadPool extends BaseThreadPool {
    private static final int CORE_POOL_SIZE = 1;
    private static final long KEEP_ALIVE_TIME = 60;
    private static final int MAXIMUM_POOL_SIZE = 1;
    public static final String THREAD_NAME = "RC_SINGLE_THREAD";

    @Override // io.rong.imlib.thread.BaseThreadPool
    public /* bridge */ /* synthetic */ void execute(IAction act) {
        super.execute(act);
    }

    @Override // io.rong.imlib.thread.BaseThreadPool
    public /* bridge */ /* synthetic */ ThreadPoolExecutor getExecutor() {
        return super.getExecutor();
    }

    private SingleThreadPool() {
        super(THREAD_NAME, 1, 1, KEEP_ALIVE_TIME, false);
    }

    private static class SingletonHolder {
        static SingleThreadPool INSTANCE = new SingleThreadPool();

        private SingletonHolder() {
        }
    }

    public static SingleThreadPool getInstance() {
        return SingletonHolder.INSTANCE;
    }
}
