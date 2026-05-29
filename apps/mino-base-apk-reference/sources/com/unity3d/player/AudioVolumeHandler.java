package com.unity3d.player;

import android.content.Context;

/* loaded from: classes2.dex */
public class AudioVolumeHandler implements InterfaceC0158p {
    private C0160q a;

    AudioVolumeHandler(Context context) {
        C0160q c0160q = new C0160q(context);
        this.a = c0160q;
        c0160q.a(this);
    }

    public final void a() {
        this.a.a();
        this.a = null;
    }

    @Override // com.unity3d.player.InterfaceC0158p
    public final native void onAudioVolumeChanged(int i);
}
