package com.unity3d.player;

/* renamed from: com.unity3d.player.p0, reason: case insensitive filesystem */
/* loaded from: classes2.dex */
final class C0159p0 implements G {
    final /* synthetic */ RunnableC0161q0 a;

    C0159p0(RunnableC0161q0 runnableC0161q0) {
        this.a = runnableC0161q0;
    }

    public final void a() {
        RunnableC0161q0 runnableC0161q0 = this.a;
        runnableC0161q0.a = true;
        if (runnableC0161q0.b) {
            runnableC0161q0.c.release();
        }
    }
}
