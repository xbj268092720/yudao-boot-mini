package io.rong.imlib.filetransfer.download;

import io.rong.common.rlog.RLog;
import io.rong.imlib.common.ExecutorFactory;
import java.util.ArrayList;
import java.util.HashMap;
import java.util.Iterator;
import java.util.List;
import java.util.Map;
import java.util.concurrent.LinkedBlockingQueue;
import java.util.concurrent.ThreadPoolExecutor;
import java.util.concurrent.TimeUnit;

/* loaded from: classes2.dex */
public class TaskDispatcher {
    private static final String DOWNLOAD = "download";
    private static final int MAX_RUNNING_TASK = 4;
    private static final String TAG = "TaskDispatcher";
    private final ThreadPoolExecutor executorService;
    private final Map<String, List<Task>> taskMap = new HashMap(10);

    public TaskDispatcher() {
        ThreadPoolExecutor threadPoolExecutor = new ThreadPoolExecutor(4, 4, 60L, TimeUnit.SECONDS, new LinkedBlockingQueue(), ExecutorFactory.threadFactory(DOWNLOAD));
        this.executorService = threadPoolExecutor;
        threadPoolExecutor.allowCoreThreadTimeOut(true);
    }

    public synchronized void enqueue(BaseRequest request) {
        String tag = request.getTag();
        Task task = new Task(this, request);
        if (this.taskMap.containsKey(tag)) {
            RLog.w(TAG, "add request,tag" + request.tag);
            this.taskMap.get(tag).add(task);
        } else {
            ArrayList arrayList = new ArrayList(4);
            RLog.w(TAG, "add request,tag" + request.tag);
            arrayList.add(task);
            this.taskMap.put(tag, arrayList);
        }
        task.setFuture(this.executorService.submit(task));
    }

    public synchronized boolean cancel(String tag) {
        if (!this.taskMap.containsKey(tag)) {
            RLog.w(TAG, "cancel error, not found tag" + tag);
            return false;
        }
        List<Task> list = this.taskMap.get(tag);
        Iterator<Task> it = list.iterator();
        while (it.hasNext()) {
            it.next().cancel();
        }
        list.clear();
        this.taskMap.remove(tag);
        return true;
    }

    public synchronized void addTag(String tag) {
        if (!this.taskMap.containsKey(tag)) {
            this.taskMap.put(tag, new ArrayList(4));
        }
    }

    public synchronized boolean pause(String tag) {
        if (!this.taskMap.containsKey(tag)) {
            RLog.w(TAG, "cancel error, not found tag" + tag);
            return false;
        }
        List<Task> list = this.taskMap.get(tag);
        Iterator<Task> it = list.iterator();
        while (it.hasNext()) {
            it.next().pause();
        }
        list.clear();
        this.taskMap.remove(tag);
        return true;
    }

    public synchronized void cancelAll() {
        Iterator<Map.Entry<String, List<Task>>> it = this.taskMap.entrySet().iterator();
        while (it.hasNext()) {
            List<Task> value = it.next().getValue();
            Iterator<Task> it2 = value.iterator();
            while (it2.hasNext()) {
                it2.next().cancel();
            }
            value.clear();
        }
        this.taskMap.clear();
    }

    public synchronized void pauseAll() {
        Iterator<Map.Entry<String, List<Task>>> it = this.taskMap.entrySet().iterator();
        while (it.hasNext()) {
            List<Task> value = it.next().getValue();
            Iterator<Task> it2 = value.iterator();
            while (it2.hasNext()) {
                it2.next().pause();
            }
            value.clear();
        }
        this.taskMap.clear();
    }

    public synchronized void finish(Task task) {
        String tag = task.getTag();
        if (this.taskMap.containsKey(tag)) {
            List<Task> list = this.taskMap.get(tag);
            RLog.w(TAG, "remove request,tag" + tag);
            list.remove(task);
            if (list.isEmpty()) {
                this.taskMap.remove(tag);
            }
        }
    }

    public boolean existsTask(String tag) {
        return this.taskMap.containsKey(tag);
    }

    public List<Task> getTask(String tag) {
        return this.taskMap.get(tag);
    }

    public void execute(Runnable r) {
        this.executorService.execute(r);
    }
}
