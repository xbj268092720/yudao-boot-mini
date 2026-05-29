package com.nirvana.tools.requestqueue;

import com.nirvana.tools.core.ExecutorManager;
import com.nirvana.tools.requestqueue.Response;
import com.nirvana.tools.requestqueue.strategy.CallbackStrategy;
import com.nirvana.tools.requestqueue.strategy.ThreadStrategy;
import java.util.ArrayList;
import java.util.Iterator;
import java.util.List;
import java.util.concurrent.RunnableScheduledFuture;

/* loaded from: classes2.dex */
final class RequestHandler<T extends Response> {
    List<Callback<T>> a = new ArrayList();
    RequestHandler<T>.a b;
    Request<T> c;
    private DoneAction d;

    /* renamed from: com.nirvana.tools.requestqueue.RequestHandler$4, reason: invalid class name */
    static /* synthetic */ class AnonymousClass4 {
        static final /* synthetic */ int[] a;
        static final /* synthetic */ int[] b;

        static {
            int[] iArr = new int[CallbackStrategy.values().length];
            b = iArr;
            try {
                iArr[CallbackStrategy.LIST.ordinal()] = 1;
            } catch (NoSuchFieldError unused) {
            }
            try {
                b[CallbackStrategy.COVER.ordinal()] = 2;
            } catch (NoSuchFieldError unused2) {
            }
            int[] iArr2 = new int[ThreadStrategy.values().length];
            a = iArr2;
            try {
                iArr2[ThreadStrategy.THREAD.ordinal()] = 1;
            } catch (NoSuchFieldError unused3) {
            }
            try {
                a[ThreadStrategy.THREAD_MAIN.ordinal()] = 2;
            } catch (NoSuchFieldError unused4) {
            }
            try {
                a[ThreadStrategy.SAME_WITH_CALLABLE.ordinal()] = 3;
            } catch (NoSuchFieldError unused5) {
            }
        }
    }

    public interface DoneAction {
        void run(RequestHandler requestHandler);
    }

    class a implements Runnable {
        private Runnable d;
        private volatile boolean c = false;
        RunnableScheduledFuture<?> a = null;

        public a(Runnable runnable) {
            this.d = runnable;
        }

        public final synchronized void a() {
            if (this.d != null) {
                ExecutorManager.getInstance().removeFromMain(this.d);
            }
            if (this.a != null) {
                ExecutorManager.getInstance().removeFromThread(this.a);
            }
            this.c = true;
        }

        @Override // java.lang.Runnable
        public final void run() {
            if (this.c) {
                return;
            }
            try {
                T tCall = RequestHandler.this.c.getAction().call();
                if (this.c) {
                    return;
                }
                RequestHandler.this.a((RequestHandler) tCall);
            } catch (Exception e) {
                e.printStackTrace();
            }
        }
    }

    public RequestHandler(Request<T> request, DoneAction doneAction) {
        this.c = request;
        this.d = doneAction;
    }

    final void a() {
        if (this.b == null) {
            Runnable runnable = new Runnable() { // from class: com.nirvana.tools.requestqueue.RequestHandler.3
                @Override // java.lang.Runnable
                public final void run() {
                    RequestHandler.this.a((RequestHandler) RequestHandler.this.c.getAction().onTimeout());
                }
            };
            this.b = new a(runnable);
            int i = AnonymousClass4.a[this.c.getThreadStrategy().ordinal()];
            if (i == 1) {
                ExecutorManager.getInstance().scheduleFuture(this.b);
                this.b.a = ExecutorManager.getInstance().scheduleFutureDelay(runnable, this.c.getTimeout());
            } else {
                if (i != 2) {
                    throw new IllegalArgumentException("Request Callable ThreadStrategy Illegal");
                }
                ExecutorManager.getInstance().postMain(this.b);
                ExecutorManager.getInstance().postMain(runnable, this.c.getTimeout());
            }
        }
    }

    /* JADX WARN: Removed duplicated region for block: B:13:0x0042 A[Catch: all -> 0x004d, TRY_LEAVE, TryCatch #0 {, blocks: (B:3:0x0001, B:11:0x003a, B:13:0x0042, B:8:0x0024, B:9:0x002f, B:10:0x0033), top: B:19:0x0001 }] */
    /*
        Code decompiled incorrectly, please refer to instructions dump.
    */
    final synchronized void a(Request<T> request) {
        List<Callback<T>> list;
        Callback<T> callback;
        request.getCallback().setExpiredTime(request.getTimeout() + System.currentTimeMillis());
        int i = AnonymousClass4.b[request.getCallbackStrategy().ordinal()];
        if (i == 1) {
            list = this.a;
            callback = request.getCallback();
        } else if (i == 2) {
            this.a.clear();
            list = this.a;
            callback = request.getCallback();
        } else if (this.a.isEmpty()) {
            this.a.add(request.getCallback());
        }
        list.add(callback);
        if (this.a.isEmpty()) {
        }
    }

    final synchronized void a(final T t) {
        if (this.a.size() > 0) {
            ArrayList arrayList = new ArrayList(this.a.size());
            Iterator<Callback<T>> it = this.a.iterator();
            long j = 0;
            while (it.hasNext()) {
                final Callback<T> next = it.next();
                if (t.isTimeout()) {
                    long jCurrentTimeMillis = System.currentTimeMillis() - next.getExpiredTime();
                    if (jCurrentTimeMillis > next.getThreshold()) {
                        if (j > jCurrentTimeMillis) {
                            j = jCurrentTimeMillis;
                        }
                    }
                }
                int i = AnonymousClass4.a[next.getThreadStrategy().ordinal()];
                if (i == 1) {
                    ExecutorManager.getInstance().scheduleFuture(new Runnable() { // from class: com.nirvana.tools.requestqueue.RequestHandler.1
                        /* JADX WARN: Multi-variable type inference failed */
                        @Override // java.lang.Runnable
                        public final void run() {
                            next.onResult(t);
                        }
                    });
                } else if (i == 2) {
                    ExecutorManager.getInstance().postMain(new Runnable() { // from class: com.nirvana.tools.requestqueue.RequestHandler.2
                        /* JADX WARN: Multi-variable type inference failed */
                        @Override // java.lang.Runnable
                        public final void run() {
                            next.onResult(t);
                        }
                    });
                } else if (i == 3) {
                    arrayList.add(next);
                }
                it.remove();
            }
            Iterator it2 = arrayList.iterator();
            while (it2.hasNext()) {
                ((Callback) it2.next()).onResult(t);
            }
            arrayList.clear();
            if (this.a.isEmpty()) {
                DoneAction doneAction = this.d;
                if (doneAction != null) {
                    doneAction.run(this);
                }
            } else {
                Request<T> request = this.c;
                if (request != null) {
                    request.setTimeout(j);
                }
                a();
            }
        }
    }
}
