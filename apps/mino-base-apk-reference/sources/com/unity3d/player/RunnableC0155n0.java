package com.unity3d.player;

/* renamed from: com.unity3d.player.n0, reason: case insensitive filesystem */
/* loaded from: classes2.dex */
final class RunnableC0155n0 implements Runnable {
    final /* synthetic */ UnityPlayer a;

    RunnableC0155n0(UnityPlayer unityPlayer) {
        this.a = unityPlayer;
    }

    @Override // java.lang.Runnable
    public final void run() {
        C0145i0 c0145i0 = this.a.mGlView;
        if (c0145i0 != null) {
            c0145i0.b();
        }
    }
}
