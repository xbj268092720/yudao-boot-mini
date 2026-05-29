package com.unity3d.player;

import android.content.Context;
import android.media.AudioManager;
import android.os.Handler;
import android.os.Looper;
import android.provider.Settings;

/* renamed from: com.unity3d.player.q, reason: case insensitive filesystem */
/* loaded from: classes2.dex */
final class C0160q {
    private final Context a;
    private final AudioManager b;
    private C0156o c;

    public C0160q(Context context) {
        this.a = context;
        this.b = (AudioManager) context.getSystemService("audio");
    }

    public final void a() {
        if (this.c != null) {
            this.a.getContentResolver().unregisterContentObserver(this.c);
            this.c = null;
        }
    }

    public final void a(InterfaceC0158p interfaceC0158p) {
        this.c = new C0156o(new Handler(Looper.getMainLooper()), this.b, interfaceC0158p);
        this.a.getContentResolver().registerContentObserver(Settings.System.CONTENT_URI, true, this.c);
    }
}
