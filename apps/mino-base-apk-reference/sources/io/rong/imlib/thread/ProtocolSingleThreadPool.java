package io.rong.imlib.thread;

import java.util.concurrent.ThreadPoolExecutor;

/* loaded from: classes3.dex */
public class ProtocolSingleThreadPool extends BaseThreadPool {
    private static final boolean ALLOW_CORE_THREAD_TIMEOUT = false;
    private static final int CORE_POOL_SIZE = 1;
    private static final long KEEP_ALIVE_TIME = 60;
    private static final int MAXI_MUM_POOL_SIZE = 1;
    private static final String THREAD_NAME = "RC_PROTOCOL_SINGLE";

    @Override // io.rong.imlib.thread.BaseThreadPool
    public /* bridge */ /* synthetic */ void execute(IAction act) {
        super.execute(act);
    }

    @Override // io.rong.imlib.thread.BaseThreadPool
    public /* bridge */ /* synthetic */ ThreadPoolExecutor getExecutor() {
        return super.getExecutor();
    }

    private ProtocolSingleThreadPool() {
        super(THREAD_NAME, 1, 1, KEEP_ALIVE_TIME, false);
    }

    private static class SingletonHolder {
        private static final ProtocolSingleThreadPool mInstance = new ProtocolSingleThreadPool();

        private SingletonHolder() {
        }
    }

    public static ProtocolSingleThreadPool getInstance() {
        return SingletonHolder.mInstance;
    }
}
