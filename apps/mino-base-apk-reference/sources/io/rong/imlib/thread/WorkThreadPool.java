package io.rong.imlib.thread;

import java.util.concurrent.ThreadPoolExecutor;

/* loaded from: classes3.dex */
public class WorkThreadPool extends BaseThreadPool {
    private static final boolean ALLOW_CORE_THREAD_TIMEOUT = true;
    private static final int KEEP_ALIVE_TIME = 60;
    private static final int POOL_SIZE = 2;
    private static final String THREAD_NAME = "RC_WORKER_THREAD";

    @Override // io.rong.imlib.thread.BaseThreadPool
    public /* bridge */ /* synthetic */ void execute(IAction act) {
        super.execute(act);
    }

    @Override // io.rong.imlib.thread.BaseThreadPool
    public /* bridge */ /* synthetic */ ThreadPoolExecutor getExecutor() {
        return super.getExecutor();
    }

    private WorkThreadPool() {
        super(THREAD_NAME, 2, 2, 60L, true);
    }

    private static class SingletonHolder {
        static WorkThreadPool sInstance = new WorkThreadPool();

        private SingletonHolder() {
        }
    }

    public static WorkThreadPool getInstance() {
        return SingletonHolder.sInstance;
    }

    public static void executeTask(IAction action) {
        getInstance().execute(action);
    }
}
