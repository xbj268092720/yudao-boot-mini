package com.unity3d.player;

/* loaded from: classes2.dex */
final class N0 implements Runnable {
    final /* synthetic */ UnityPlayer a;

    N0(UnityPlayer unityPlayer) {
        this.a = unityPlayer;
    }

    @Override // java.lang.Runnable
    public final void run() throws InterruptedException {
        this.a.destroy();
    }
}
