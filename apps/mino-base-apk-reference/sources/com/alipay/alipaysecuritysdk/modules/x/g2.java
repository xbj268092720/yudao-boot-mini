package com.alipay.alipaysecuritysdk.modules.x;

import android.content.Context;
import android.util.Log;
import android.webkit.CookieManager;
import android.webkit.CookieSyncManager;
import java.util.concurrent.ArrayBlockingQueue;
import java.util.concurrent.Future;
import java.util.concurrent.ThreadFactory;
import java.util.concurrent.ThreadPoolExecutor;
import java.util.concurrent.TimeUnit;
import java.util.concurrent.atomic.AtomicInteger;

/* compiled from: HttpManager.java */
/* loaded from: classes.dex */
public class g2 {
    public static g2 a;
    public static final ThreadFactory b = new a();
    public Context c;
    public ThreadPoolExecutor d;
    public long e;
    public long f;
    public long g;
    public int h;

    /* compiled from: HttpManager.java */
    public static class a implements ThreadFactory {
        public final AtomicInteger a = new AtomicInteger(1);

        @Override // java.util.concurrent.ThreadFactory
        public Thread newThread(Runnable runnable) {
            Thread thread = new Thread(runnable, "com.alipay.mobile.common.transport.http.HttpManager.HttpWorker #" + this.a.getAndIncrement());
            thread.setPriority(4);
            return thread;
        }
    }

    public g2(Context context) {
        this.c = context;
        a();
    }

    public final void a() {
        ThreadPoolExecutor threadPoolExecutor = new ThreadPoolExecutor(10, 11, 3L, TimeUnit.SECONDS, new ArrayBlockingQueue(20), b, new ThreadPoolExecutor.CallerRunsPolicy());
        this.d = threadPoolExecutor;
        try {
            threadPoolExecutor.allowCoreThreadTimeOut(true);
        } catch (Exception unused) {
        }
        CookieSyncManager.createInstance(this.c);
        CookieManager.getInstance().setAcceptCookie(true);
    }

    public Future<l2> a(i2 i2Var) {
        boolean zBooleanValue;
        Context context = this.c;
        Boolean bool = k2.a;
        if (bool != null) {
            zBooleanValue = bool.booleanValue();
        } else {
            try {
                Boolean boolValueOf = Boolean.valueOf((context.getPackageManager().getApplicationInfo(context.getPackageName(), 0).flags & 2) != 0);
                k2.a = boolValueOf;
                zBooleanValue = boolValueOf.booleanValue();
            } catch (Exception e) {
                Log.e("MiscUtils", "", e);
                zBooleanValue = false;
            }
        }
        if (zBooleanValue) {
            String str = "HttpManager" + hashCode() + ": Active Task = %d, Completed Task = %d, All Task = %d,Avarage Speed = %d KB/S, Connetct Time = %d ms, All data size = %d bytes, All enqueueConnect time = %d ms, All socket time = %d ms, All request times = %d times";
            Object[] objArr = new Object[9];
            objArr[0] = Integer.valueOf(this.d.getActiveCount());
            objArr[1] = Long.valueOf(this.d.getCompletedTaskCount());
            objArr[2] = Long.valueOf(this.d.getTaskCount());
            long j = this.g;
            objArr[3] = Long.valueOf(j == 0 ? 0L : ((this.e * 1000) / j) >> 10);
            int i = this.h;
            objArr[4] = Long.valueOf(i != 0 ? this.f / i : 0L);
            objArr[5] = Long.valueOf(this.e);
            objArr[6] = Long.valueOf(this.f);
            objArr[7] = Long.valueOf(this.g);
            objArr[8] = Integer.valueOf(this.h);
            Log.i("HttpManager", String.format(str, objArr));
        }
        t2 t2Var = new t2(this, i2Var);
        f2 f2Var = new f2(this, t2Var, t2Var);
        this.d.execute(f2Var);
        return f2Var;
    }

    public void a(long j) {
        this.f += j;
        this.h++;
    }
}
