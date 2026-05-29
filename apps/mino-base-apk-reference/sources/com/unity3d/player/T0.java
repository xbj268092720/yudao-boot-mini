package com.unity3d.player;

import android.os.Handler;
import android.os.Looper;
import android.os.Message;

/* loaded from: classes2.dex */
final class T0 implements Handler.Callback {
    final /* synthetic */ U0 a;

    T0(U0 u0) {
        this.a = u0;
    }

    /* JADX WARN: Removed duplicated region for block: B:59:0x00e1 A[PHI: r7
  0x00e1: PHI (r7v11 com.unity3d.player.U0) = (r7v7 com.unity3d.player.U0), (r7v14 com.unity3d.player.U0) binds: [B:58:0x00df, B:47:0x00bd] A[DONT_GENERATE, DONT_INLINE]] */
    @Override // android.os.Handler.Callback
    /*
        Code decompiled incorrectly, please refer to instructions dump.
    */
    public final boolean handleMessage(Message message) {
        U0 u0;
        if (message.what != 2269) {
            return false;
        }
        S0 s0 = (S0) message.obj;
        S0 s02 = S0.h;
        if (s0 == s02) {
            U0 u02 = this.a;
            u02.e--;
            u02.i.executeGLThreadJobs();
            U0 u03 = this.a;
            if (!u03.b) {
                return true;
            }
            if (u03.i.getHaveAndroidWindowSupport() && !this.a.c) {
                return true;
            }
            U0 u04 = this.a;
            int i = u04.h;
            if (i >= 0) {
                if (i == 0) {
                    if (u04.i.getSplashEnabled()) {
                        this.a.i.DisableStaticSplashScreen();
                    }
                    UnityPlayer unityPlayer = this.a.i;
                    if (unityPlayer.mActivity != null && unityPlayer.getAutoReportFullyDrawnEnabled()) {
                        this.a.i.mActivity.reportFullyDrawn();
                    }
                }
                this.a.h--;
            }
            if (!this.a.i.isFinishing() && !this.a.i.nativeRender()) {
                this.a.i.finish();
            }
        } else if (s0 == S0.c) {
            Looper.myLooper().quit();
        } else if (s0 == S0.b) {
            this.a.b = true;
        } else if (s0 == S0.a) {
            this.a.b = false;
        } else if (s0 == S0.d) {
            this.a.c = false;
        } else if (s0 == S0.e) {
            u0 = this.a;
            u0.c = true;
            if (u0.d == 3) {
                u0.i.nativeFocusChanged(true);
                this.a.d = 1;
            }
        } else if (s0 == S0.f) {
            U0 u05 = this.a;
            if (u05.d == 1) {
                u05.i.nativeFocusChanged(false);
            }
            this.a.d = 2;
        } else if (s0 == S0.g) {
            u0 = this.a;
            u0.d = 3;
            if (u0.c) {
            }
        } else if (s0 == S0.i) {
            UnityPlayer unityPlayer2 = this.a.i;
            unityPlayer2.nativeSetLaunchURL(unityPlayer2.getLaunchURL());
        } else if (s0 == S0.j) {
            U0 u06 = this.a;
            u06.i.nativeOrientationChanged(u06.f, u06.g);
        }
        U0 u07 = this.a;
        if (u07.b && u07.e <= 0) {
            Message.obtain(u07.a, 2269, s02).sendToTarget();
            this.a.e++;
        }
        return true;
    }
}
