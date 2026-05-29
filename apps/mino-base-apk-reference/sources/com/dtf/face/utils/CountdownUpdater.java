package com.dtf.face.utils;

import android.os.Handler;
import android.os.HandlerThread;
import android.os.Message;

/* loaded from: classes.dex */
public class CountdownUpdater implements Handler.Callback {
    private Callback callback;
    private Handler countDownHandler;
    private int countdown;
    private HandlerThread handlerThread;
    private volatile boolean isStop = false;

    public interface Callback {
        void onCountDownUpdate(int i);

        void onCountdownCompleted();
    }

    private CountdownUpdater(int i, Callback callback) {
        this.countdown = i;
        this.callback = callback;
        HandlerThread handlerThread = new HandlerThread("CountdownUpdater");
        this.handlerThread = handlerThread;
        handlerThread.start();
        Handler handler = new Handler(this.handlerThread.getLooper(), this);
        this.countDownHandler = handler;
        handleMessage(handler.obtainMessage());
    }

    private void quit() {
        HandlerThread handlerThread = this.handlerThread;
        if (handlerThread != null) {
            handlerThread.quit();
        }
        synchronized (this) {
            this.callback = null;
        }
    }

    public static CountdownUpdater startCountDown(int i, Callback callback) {
        return new CountdownUpdater(i, callback);
    }

    public void cleanup() {
        this.isStop = true;
        this.countDownHandler.removeMessages(0);
        this.countDownHandler.removeCallbacks(null);
        quit();
    }

    @Override // android.os.Handler.Callback
    public boolean handleMessage(Message message) {
        if (this.isStop) {
            return false;
        }
        Callback callback = this.callback;
        if (callback != null) {
            callback.onCountDownUpdate(this.countdown);
        }
        int i = this.countdown - 1;
        this.countdown = i;
        if (i >= 0) {
            this.countDownHandler.sendEmptyMessageDelayed(0, 1000L);
        } else {
            this.isStop = true;
            synchronized (this) {
                Callback callback2 = this.callback;
                if (callback2 != null) {
                    callback2.onCountdownCompleted();
                }
            }
            quit();
        }
        return false;
    }

    public void pause() {
        this.countDownHandler.removeMessages(0);
        this.countDownHandler.removeCallbacks(null);
    }

    public void resume() {
        handleMessage(this.countDownHandler.obtainMessage());
    }

    public static CountdownUpdater startCountDown(Callback callback) {
        return startCountDown(60, callback);
    }
}
