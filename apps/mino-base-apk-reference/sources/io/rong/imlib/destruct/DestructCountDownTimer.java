package io.rong.imlib.destruct;

import io.rong.common.CountDownTimer;
import io.rong.imlib.IRongCoreListener;

/* loaded from: classes2.dex */
public class DestructCountDownTimer {
    private static final int COUNTDOWN_INTERVAL = 1000;
    private CountDownTimer mCountDownTimer;
    private IRongCoreListener.DestructCountDownTimerListener mListener;
    private String mMessageId;

    DestructCountDownTimer(String pMessageId, IRongCoreListener.DestructCountDownTimerListener pListener, long millisInFuture) {
        this.mMessageId = pMessageId;
        this.mListener = pListener;
        this.mCountDownTimer = new CountDownTimer(millisInFuture + (millisInFuture / 100), 1000L) { // from class: io.rong.imlib.destruct.DestructCountDownTimer.1
            @Override // io.rong.common.CountDownTimer
            public void onTick(long millisUntilFinished) {
                if (DestructCountDownTimer.this.mListener != null) {
                    DestructCountDownTimer.this.mListener.onTick(Math.round(millisUntilFinished / 1000.0f), DestructCountDownTimer.this.mMessageId);
                }
            }

            @Override // io.rong.common.CountDownTimer
            public void onFinish() {
                if (DestructCountDownTimer.this.mListener != null) {
                    DestructCountDownTimer.this.mListener.onTick(0L, DestructCountDownTimer.this.mMessageId);
                }
            }
        };
    }

    public void start() {
        CountDownTimer countDownTimer = this.mCountDownTimer;
        if (countDownTimer == null || countDownTimer.isStart()) {
            return;
        }
        this.mCountDownTimer.start();
    }

    public void cancel() {
        if (this.mCountDownTimer != null) {
            IRongCoreListener.DestructCountDownTimerListener destructCountDownTimerListener = this.mListener;
            if (destructCountDownTimerListener != null) {
                destructCountDownTimerListener.onStop(this.mMessageId);
            }
            this.mCountDownTimer.cancel();
        }
    }
}
