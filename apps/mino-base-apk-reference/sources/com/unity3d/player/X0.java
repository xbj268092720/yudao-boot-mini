package com.unity3d.player;

/* loaded from: classes2.dex */
final class X0 implements Runnable {
    final /* synthetic */ a1 a;

    X0(a1 a1Var) {
        this.a = a1Var;
    }

    @Override // java.lang.Runnable
    public final void run() throws IllegalStateException {
        this.a.destroyPlayer();
        this.a.a(3);
    }
}
