package io.rong.imlib.filetransfer;

import io.rong.imlib.common.ExecutorFactory;
import io.rong.imlib.filetransfer.Call;
import java.util.ArrayDeque;
import java.util.Deque;
import java.util.HashMap;
import java.util.Iterator;
import java.util.Map;
import java.util.concurrent.ExecutorService;
import java.util.concurrent.LinkedBlockingQueue;
import java.util.concurrent.ThreadPoolExecutor;
import java.util.concurrent.TimeUnit;

/* loaded from: classes2.dex */
public class CallDispatcher {
    private static final int MAX_RUNNING_TASK = 4;
    private static final String UPLOAD = "upload";
    private final Map<String, Deque<Call.AsyncCall>> callMap = new HashMap(10);
    private final ThreadPoolExecutor executorService;

    public CallDispatcher() {
        ThreadPoolExecutor threadPoolExecutor = new ThreadPoolExecutor(4, 4, 60L, TimeUnit.SECONDS, new LinkedBlockingQueue(), ExecutorFactory.threadFactory("upload"));
        this.executorService = threadPoolExecutor;
        threadPoolExecutor.allowCoreThreadTimeOut(true);
    }

    public ExecutorService getExecutorService() {
        return this.executorService;
    }

    public synchronized void enqueue(Call.AsyncCall asyncCall) {
        String strTag = asyncCall.tag();
        if (this.callMap.containsKey(strTag)) {
            this.callMap.get(strTag).add(asyncCall);
        } else {
            ArrayDeque arrayDeque = new ArrayDeque();
            arrayDeque.add(asyncCall);
            this.callMap.put(strTag.toString(), arrayDeque);
        }
        asyncCall.future = getExecutorService().submit(asyncCall);
    }

    public synchronized void cancel(String tag, CancelCallback callback) {
        if (!this.callMap.containsKey(tag)) {
            if (callback != null) {
                callback.onError(-3);
            }
            return;
        }
        Deque<Call.AsyncCall> deque = this.callMap.get(tag);
        Iterator<Call.AsyncCall> it = deque.iterator();
        while (it.hasNext()) {
            it.next().cancel();
        }
        deque.clear();
        this.callMap.remove(tag);
        if (callback != null) {
            callback.onCanceled(tag);
        }
    }

    public synchronized void cancelAll() {
        Iterator<Map.Entry<String, Deque<Call.AsyncCall>>> it = this.callMap.entrySet().iterator();
        while (it.hasNext()) {
            Deque<Call.AsyncCall> value = it.next().getValue();
            Iterator<Call.AsyncCall> it2 = value.iterator();
            while (it2.hasNext()) {
                it2.next().cancel();
            }
            value.clear();
        }
        this.callMap.clear();
    }

    public synchronized void pause(String tag, PauseCallback callback) {
        if (!this.callMap.containsKey(tag)) {
            if (callback != null) {
                callback.onError(-3);
            }
            return;
        }
        Deque<Call.AsyncCall> deque = this.callMap.get(tag);
        Iterator<Call.AsyncCall> it = deque.iterator();
        while (it.hasNext()) {
            it.next().pause();
        }
        deque.clear();
        this.callMap.remove(tag);
        if (callback != null) {
            callback.onPaused(tag);
        }
    }

    public synchronized void finish(Call.AsyncCall runnable) {
        String strTag = runnable.tag();
        if (this.callMap.containsKey(strTag)) {
            Deque<Call.AsyncCall> deque = this.callMap.get(strTag);
            deque.remove(runnable);
            if (deque.isEmpty()) {
                this.callMap.remove(strTag);
            }
        }
    }

    public boolean existsTask(String tag) {
        return this.callMap.containsKey(tag);
    }

    public Deque<Call.AsyncCall> getTask(String tag) {
        return this.callMap.get(tag);
    }

    public void execute(Runnable r) {
        getExecutorService().execute(r);
    }
}
