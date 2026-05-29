package com.unity3d.player;

import android.content.DialogInterface;

/* loaded from: classes2.dex */
final class Y implements DialogInterface.OnDismissListener {
    final /* synthetic */ C0133c0 a;

    Y(C0133c0 c0133c0) {
        this.a = c0133c0;
    }

    @Override // android.content.DialogInterface.OnDismissListener
    public final void onDismiss(DialogInterface dialogInterface) {
        this.a.invokeOnClose();
    }
}
