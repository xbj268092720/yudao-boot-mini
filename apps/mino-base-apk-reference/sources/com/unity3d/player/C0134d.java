package com.unity3d.player;

import android.window.OnBackInvokedCallback;

/* renamed from: com.unity3d.player.d, reason: case insensitive filesystem */
/* loaded from: classes2.dex */
final class C0134d implements OnBackInvokedCallback {
    final /* synthetic */ com.unity3d.player.a.c a;

    C0134d(com.unity3d.player.a.c cVar) {
        this.a = cVar;
    }

    @Override // android.window.OnBackInvokedCallback
    public final void onBackInvoked() {
        Runnable runnable = ((B) this.a).a;
        if (runnable != null) {
            runnable.run();
        }
    }
}
