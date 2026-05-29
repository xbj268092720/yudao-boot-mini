package com.unity3d.player;

/* loaded from: classes2.dex */
final class I0 implements Runnable {
    I0() {
    }

    @Override // java.lang.Runnable
    public final void run() {
        try {
            AbstractC0132c.a();
        } catch (Exception e) {
            AbstractC0178z.Log(6, "Exception when hiding Activity Indicator " + e);
        }
    }
}
