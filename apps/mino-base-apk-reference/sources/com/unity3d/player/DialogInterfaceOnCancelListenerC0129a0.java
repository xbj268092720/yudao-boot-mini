package com.unity3d.player;

import android.content.DialogInterface;

/* renamed from: com.unity3d.player.a0, reason: case insensitive filesystem */
/* loaded from: classes2.dex */
final class DialogInterfaceOnCancelListenerC0129a0 implements DialogInterface.OnCancelListener {
    final /* synthetic */ C0133c0 a;

    DialogInterfaceOnCancelListenerC0129a0(C0133c0 c0133c0) {
        this.a = c0133c0;
    }

    @Override // android.content.DialogInterface.OnCancelListener
    public final void onCancel(DialogInterface dialogInterface) {
        F f = this.a.f;
        if (f != null) {
            ((C0151l0) f).a();
        }
    }
}
