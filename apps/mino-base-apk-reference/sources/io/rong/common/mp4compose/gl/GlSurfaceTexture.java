package io.rong.common.mp4compose.gl;

import android.graphics.SurfaceTexture;

/* loaded from: classes2.dex */
public class GlSurfaceTexture implements SurfaceTexture.OnFrameAvailableListener {
    private SurfaceTexture.OnFrameAvailableListener onFrameAvailableListener;
    private SurfaceTexture surfaceTexture;

    public int getTextureTarget() {
        return 36197;
    }

    public GlSurfaceTexture(final int texName) {
        SurfaceTexture surfaceTexture = new SurfaceTexture(texName);
        this.surfaceTexture = surfaceTexture;
        surfaceTexture.setOnFrameAvailableListener(this);
    }

    public void setOnFrameAvailableListener(final SurfaceTexture.OnFrameAvailableListener l) {
        this.onFrameAvailableListener = l;
    }

    public void updateTexImage() {
        this.surfaceTexture.updateTexImage();
    }

    public void getTransformMatrix(final float[] mtx) {
        this.surfaceTexture.getTransformMatrix(mtx);
    }

    public SurfaceTexture getSurfaceTexture() {
        return this.surfaceTexture;
    }

    @Override // android.graphics.SurfaceTexture.OnFrameAvailableListener
    public void onFrameAvailable(final SurfaceTexture surfaceTexture) {
        SurfaceTexture.OnFrameAvailableListener onFrameAvailableListener = this.onFrameAvailableListener;
        if (onFrameAvailableListener != null) {
            onFrameAvailableListener.onFrameAvailable(this.surfaceTexture);
        }
    }

    public void release() {
        this.surfaceTexture.release();
    }
}
