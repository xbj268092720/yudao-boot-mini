package io.rong.imlib.filetransfer.download;

import java.util.concurrent.Future;

/* loaded from: classes2.dex */
public class Task implements Runnable {
    private TaskDispatcher dispatcher;
    private Future<?> future;
    private BaseRequest request;

    public Task(TaskDispatcher dispatcher, BaseRequest request) {
        this.dispatcher = dispatcher;
        this.request = request;
    }

    @Override // java.lang.Runnable
    public void run() {
        this.request.run();
        this.dispatcher.finish(this);
    }

    public String getTag() {
        return this.request.getTag();
    }

    public void cancel() {
        this.request.cancel();
        this.future.cancel(false);
        this.request.requestCallback.onCancel(this.request.getTag());
    }

    public void pause() {
        this.request.cancel();
        this.future.cancel(false);
    }

    public void setFuture(Future<?> future) {
        this.future = future;
    }

    public BaseRequest getRequest() {
        return this.request;
    }
}
