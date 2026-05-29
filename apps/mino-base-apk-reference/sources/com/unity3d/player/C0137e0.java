package com.unity3d.player;

import android.database.ContentObserver;
import android.os.Handler;

/* renamed from: com.unity3d.player.e0, reason: case insensitive filesystem */
/* loaded from: classes2.dex */
final class C0137e0 extends ContentObserver {
    private InterfaceC0135d0 a;

    public C0137e0(Handler handler, InterfaceC0135d0 interfaceC0135d0) {
        super(handler);
        this.a = interfaceC0135d0;
    }

    @Override // android.database.ContentObserver
    public final boolean deliverSelfNotifications() {
        return super.deliverSelfNotifications();
    }

    @Override // android.database.ContentObserver
    public final void onChange(boolean z) {
        InterfaceC0135d0 interfaceC0135d0 = this.a;
        if (interfaceC0135d0 != null) {
            ((OrientationLockListener) interfaceC0135d0).b();
        }
    }
}
