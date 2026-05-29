package io.rong.imlib.thread;

import java.util.concurrent.ThreadPoolExecutor;

/* loaded from: classes3.dex */
public class GetNetworkInfoThreadPool extends BaseThreadPool {
    private static final boolean ALLOW_CORE_THREAD_TIMEOUT = true;
    private static final int KEEP_ALIVE_TIME = 30;
    private static final int POOL_SIZE = 4;
    private static final String THREAD_NAME = "RC_NETWORK_INFO_THREAD";

    @Override // io.rong.imlib.thread.BaseThreadPool
    public /* bridge */ /* synthetic */ void execute(IAction act) {
        super.execute(act);
    }

    @Override // io.rong.imlib.thread.BaseThreadPool
    public /* bridge */ /* synthetic */ ThreadPoolExecutor getExecutor() {
        return super.getExecutor();
    }

    private GetNetworkInfoThreadPool() {
        super(THREAD_NAME, 4, 4, 30L, true);
    }

    private static class SingletonHolder {
        static GetNetworkInfoThreadPool sInstance = new GetNetworkInfoThreadPool();

        private SingletonHolder() {
        }
    }

    public static GetNetworkInfoThreadPool getInstance() {
        return SingletonHolder.sInstance;
    }
}
