package com.dtf.face.camera;

/* loaded from: classes.dex */
public interface ICameraCallback {
    void onError(int i, Throwable th);

    void onPreviewFrame(CameraData cameraData);

    void onSurfaceChanged(double d, double d2);

    void onSurfaceCreated();

    void onSurfaceDestroyed();
}
