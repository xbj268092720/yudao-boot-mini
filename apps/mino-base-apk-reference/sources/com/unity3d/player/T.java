package com.unity3d.player;

/* loaded from: classes2.dex */
final class T implements Runnable {
    final /* synthetic */ U a;

    T(U u) {
        this.a = u;
    }

    @Override // java.lang.Runnable
    public final void run() {
        S s = this.a.d;
        s.a(s.b(), true);
    }
}
