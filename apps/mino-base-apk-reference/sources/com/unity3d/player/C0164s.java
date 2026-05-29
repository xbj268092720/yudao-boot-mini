package com.unity3d.player;

import android.hardware.camera2.CameraAccessException;
import android.hardware.camera2.CameraCaptureSession;
import android.hardware.camera2.CaptureRequest;

/* renamed from: com.unity3d.player.s, reason: case insensitive filesystem */
/* loaded from: classes2.dex */
final class C0164s extends CameraCaptureSession.StateCallback {
    final /* synthetic */ C0172w a;

    C0164s(C0172w c0172w) {
        this.a = c0172w;
    }

    @Override // android.hardware.camera2.CameraCaptureSession.StateCallback
    public final void onConfigureFailed(CameraCaptureSession cameraCaptureSession) {
        AbstractC0178z.Log(6, "Camera2: CaptureSession configuration failed.");
    }

    @Override // android.hardware.camera2.CameraCaptureSession.StateCallback
    public void onConfigured(CameraCaptureSession cameraCaptureSession) {
        StringBuilder sbAppend;
        C0172w c0172w = this.a;
        if (c0172w.b == null) {
            return;
        }
        synchronized (c0172w.s) {
            C0172w c0172w2 = this.a;
            c0172w2.r = cameraCaptureSession;
            try {
                try {
                    c0172w2.q = c0172w2.b.createCaptureRequest(1);
                    C0172w c0172w3 = this.a;
                    c0172w3.q.addTarget(c0172w3.v);
                    C0172w c0172w4 = this.a;
                    c0172w4.q.set(CaptureRequest.CONTROL_AE_TARGET_FPS_RANGE, c0172w4.n);
                    this.a.g();
                } catch (IllegalStateException e) {
                    sbAppend = new StringBuilder("Camera2: IllegalStateException ").append(e);
                    AbstractC0178z.Log(6, sbAppend.toString());
                }
            } catch (CameraAccessException e2) {
                sbAppend = new StringBuilder("Camera2: CameraAccessException ").append(e2);
                AbstractC0178z.Log(6, sbAppend.toString());
            }
        }
    }
}
