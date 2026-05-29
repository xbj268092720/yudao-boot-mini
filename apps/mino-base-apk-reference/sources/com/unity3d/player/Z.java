package com.unity3d.player;

import android.view.ViewTreeObserver;

/* loaded from: classes2.dex */
final class Z implements ViewTreeObserver.OnGlobalLayoutListener {
    final /* synthetic */ C0133c0 a;

    Z(C0133c0 c0133c0) {
        this.a = c0133c0;
    }

    @Override // android.view.ViewTreeObserver.OnGlobalLayoutListener
    public final void onGlobalLayout() {
        this.a.reportSoftInputArea();
        this.a.h.b();
    }
}
