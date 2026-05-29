package io.rong.imlib.filetransfer.download;

import android.content.Context;
import io.rong.imlib.NativeClient;
import java.util.List;

/* loaded from: classes2.dex */
public abstract class BaseMediaEngine {
    protected Context mContext = NativeClient.getApplicationContext();
    protected TaskDispatcher taskDispatcher = new TaskDispatcher();

    public boolean cancel(int id) {
        return cancel(String.valueOf(id));
    }

    public boolean cancel(String tag) {
        return this.taskDispatcher.cancel(tag);
    }

    public boolean pause(int id) {
        return pause(String.valueOf(id));
    }

    public boolean pause(String tag) {
        return this.taskDispatcher.pause(tag);
    }

    public void cancelAll() {
        this.taskDispatcher.cancelAll();
    }

    public boolean existsTask(String tag) {
        return this.taskDispatcher.existsTask(tag);
    }

    public List<Task> getTask(String tag) {
        return this.taskDispatcher.getTask(tag);
    }

    public void execute(Runnable r) {
        this.taskDispatcher.execute(r);
    }

    public void addTag(String tag) {
        this.taskDispatcher.addTag(tag);
    }
}
