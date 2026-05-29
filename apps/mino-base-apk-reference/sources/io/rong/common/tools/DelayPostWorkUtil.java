package io.rong.common.tools;

import android.os.Handler;
import android.os.Looper;
import android.os.Message;
import java.util.concurrent.ThreadPoolExecutor;

/* loaded from: classes2.dex */
public class DelayPostWorkUtil {
    private static InternalHandler mHandler;

    private static Handler getHandler() {
        InternalHandler internalHandler;
        synchronized (DelayPostWorkUtil.class) {
            if (mHandler == null) {
                mHandler = new InternalHandler();
            }
            internalHandler = mHandler;
        }
        return internalHandler;
    }

    private static class InternalHandler extends Handler {
        @Override // android.os.Handler
        public void handleMessage(Message msg) {
        }

        public InternalHandler() {
            super(Looper.getMainLooper());
        }
    }

    public static void executeDelayed(final ThreadPoolExecutor threadPoolExecutor, final Runnable runnable, long delayedTime) {
        getHandler().postDelayed(new Runnable() { // from class: io.rong.common.tools.DelayPostWorkUtil.1
            @Override // java.lang.Runnable
            public void run() {
                threadPoolExecutor.execute(runnable);
            }
        }, delayedTime);
    }

    public static void executeDelayedToUI(Runnable runnable, long delayedTime) {
        getHandler().postDelayed(runnable, delayedTime);
    }
}
