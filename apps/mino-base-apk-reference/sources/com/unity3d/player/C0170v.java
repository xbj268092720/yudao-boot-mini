package com.unity3d.player;

import android.graphics.SurfaceTexture;

/* renamed from: com.unity3d.player.v, reason: case insensitive filesystem */
/* loaded from: classes2.dex */
final class C0170v implements SurfaceTexture.OnFrameAvailableListener {
    final /* synthetic */ C0172w a;

    C0170v(C0172w c0172w) {
        this.a = c0172w;
    }

    @Override // android.graphics.SurfaceTexture.OnFrameAvailableListener
    public final void onFrameAvailable(SurfaceTexture surfaceTexture) {
        ((Camera2Wrapper) this.a.a).a(surfaceTexture);
    }
}
