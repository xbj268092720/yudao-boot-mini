package io.rong.imlib.thread;

import java.util.concurrent.ThreadPoolExecutor;

/* loaded from: classes3.dex */
public class DownloadThreadPool extends BaseThreadPool {
    private static final String NAME = "RC_DOWNLOAD_THREAD";
    private static final int POOL_SIZE = 4;
    private static final int TIME_OUT = 60;

    @Override // io.rong.imlib.thread.BaseThreadPool
    public /* bridge */ /* synthetic */ void execute(IAction act) {
        super.execute(act);
    }

    @Override // io.rong.imlib.thread.BaseThreadPool
    public /* bridge */ /* synthetic */ ThreadPoolExecutor getExecutor() {
        return super.getExecutor();
    }

    private DownloadThreadPool() {
        super(NAME, 4, 4, 60L, true);
    }

    public static DownloadThreadPool getInstance() {
        return SingletonHolder.sInstance;
    }

    private static class SingletonHolder {
        static DownloadThreadPool sInstance = new DownloadThreadPool();

        private SingletonHolder() {
        }
    }
}
