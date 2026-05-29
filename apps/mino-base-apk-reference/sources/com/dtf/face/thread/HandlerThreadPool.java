package com.dtf.face.thread;

import android.os.Handler;
import android.os.HandlerThread;
import android.os.Message;
import java.util.HashMap;

/* loaded from: classes.dex */
public class HandlerThreadPool {
    private static long sKeepAliveTime;
    private static Object sLock = new Object();
    private static HashMap<String, a> sThreads = new HashMap<>();

    public static class a extends Handler {
        public String a;
        public int b;
        public b c;

        public a(String str, b bVar) {
            super(bVar.getLooper());
            this.a = str;
            this.c = bVar;
        }

        @Override // android.os.Handler
        public void handleMessage(Message message) {
            boolean z;
            if (message.what == 0) {
                synchronized (HandlerThreadPool.sLock) {
                    if (this.b == 0) {
                        HandlerThreadPool.sThreads.remove(this.a);
                        z = true;
                    } else {
                        z = false;
                    }
                }
                if (z) {
                    b bVar = this.c;
                    bVar.a = true;
                    bVar.quitSafely();
                    bVar.a = false;
                    this.c = null;
                }
            }
        }
    }

    public static class b extends HandlerThread {
        public boolean a;

        public b(String str) {
            super(str);
            this.a = false;
        }

        @Override // android.os.HandlerThread
        public boolean quit() {
            if (this.a) {
                return super.quit();
            }
            throw new IllegalStateException("HandlerThread borrowed from HandlerThreadPool cannot call quit directory, use HandlerThreadPool.returnThread() instead");
        }

        @Override // android.os.HandlerThread
        public boolean quitSafely() {
            if (this.a) {
                return super.quitSafely();
            }
            throw new IllegalStateException("HandlerThread borrowed from HandlerThreadPool cannot call quitSafely directly, use HandlerThreadPool.returnThread() instead");
        }
    }

    public static HandlerThread borrowHandlerThread(String str) {
        a aVar;
        synchronized (sLock) {
            aVar = sThreads.get(str);
            if (aVar == null || aVar.c == null) {
                b bVar = new b(str);
                bVar.start();
                a aVar2 = new a(str, bVar);
                sThreads.put(str, aVar2);
                aVar = aVar2;
            }
            aVar.removeMessages(0);
            aVar.b++;
        }
        return aVar.c;
    }

    public static void returnHandlerThread(HandlerThread handlerThread) {
        if (handlerThread == null) {
            return;
        }
        String name = handlerThread.getName();
        synchronized (sLock) {
            a aVar = sThreads.get(name);
            if (aVar == null) {
                return;
            }
            int i = aVar.b - 1;
            aVar.b = i;
            if (i < 0) {
                throw new IllegalStateException("defRef called on dead thread");
            }
            if (i == 0) {
                aVar.sendEmptyMessageDelayed(0, sKeepAliveTime);
            }
        }
    }

    public static void setKeepAliveTime(long j) {
        sKeepAliveTime = j;
    }
}
