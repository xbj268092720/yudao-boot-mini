package com.unity3d.player;

/* renamed from: com.unity3d.player.k0, reason: case insensitive filesystem */
/* loaded from: classes2.dex */
final class RunnableC0149k0 implements Runnable {
    final /* synthetic */ UnityPlayer a;

    RunnableC0149k0(UnityPlayer unityPlayer) {
        this.a = unityPlayer;
    }

    @Override // java.lang.Runnable
    public final void run() {
        this.a.nativeResume();
    }
}
