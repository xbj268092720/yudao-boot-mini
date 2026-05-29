package io.rong.imlib.filetransfer;

import java.util.concurrent.Future;

/* loaded from: classes2.dex */
public class Call {
    private final CallDispatcher dispatcher;
    private final Request request;

    private Call(CallDispatcher dispatcher, Request request) {
        this.request = request;
        this.dispatcher = dispatcher;
    }

    public static Call create(CallDispatcher dispatcher, Request request) {
        return new Call(dispatcher, request);
    }

    public void enqueue() {
        this.dispatcher.enqueue(new AsyncCall());
    }

    class AsyncCall implements Runnable {
        protected Future future;

        AsyncCall() {
        }

        public Request getRequest() {
            return Call.this.request;
        }

        public String tag() {
            return Call.this.request.tag;
        }

        public void cancel() {
            Call.this.request.isCancel = true;
            this.future.cancel(false);
            Call.this.request.getRequestCallBack().onCanceled(Call.this.request.tag);
        }

        public void pause() {
            Call.this.request.isCancel = true;
            this.future.cancel(false);
        }

        @Override // java.lang.Runnable
        public void run() {
            Call.this.request.sendRequest();
            Call.this.dispatcher.finish(this);
        }
    }
}
