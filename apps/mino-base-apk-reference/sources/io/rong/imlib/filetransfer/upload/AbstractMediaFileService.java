package io.rong.imlib.filetransfer.upload;

import io.rong.imlib.filetransfer.CallDispatcher;
import io.rong.imlib.filetransfer.CancelCallback;
import io.rong.imlib.filetransfer.Configuration;

/* loaded from: classes2.dex */
public abstract class AbstractMediaFileService {
    private final CallDispatcher defaultDispatcher = new CallDispatcher();
    private final Configuration defaultConfiguration = new Configuration.Builder().connectTimeout(30).readTimeout(60).build();

    protected CallDispatcher dispatcher() {
        return this.defaultDispatcher;
    }

    protected Configuration getConfiguration() {
        return this.defaultConfiguration;
    }

    public void cancel(int id, CancelCallback callback) {
        cancel(String.valueOf(id), callback);
    }

    public void cancel(String id, CancelCallback callback) {
        dispatcher().cancel(id, callback);
    }

    public boolean existsTask(String tag) {
        return dispatcher().existsTask(tag);
    }

    public void execute(Runnable r) {
        dispatcher().execute(r);
    }
}
