package io.agora.base.internal.video;

import android.opengl.GLES20;
import android.opengl.GLES30;

/* loaded from: classes2.dex */
public class GlTextureFrameBuffer {
    private int frameBufferId;
    private int height;
    private final int pixelFormat;
    private int textureId;
    private int width;

    public GlTextureFrameBuffer(int i) {
        if (i != 34842) {
            switch (i) {
                case 6407:
                case 6408:
                case 6409:
                    break;
                default:
                    throw new IllegalArgumentException("Invalid pixel format: " + i);
            }
        }
        this.pixelFormat = i;
        this.width = 0;
        this.height = 0;
    }

    public void setSize(int i, int i2) {
        if (i <= 0 || i2 <= 0) {
            throw new IllegalArgumentException("Invalid size: " + i + "x" + i2);
        }
        if (i == this.width && i2 == this.height) {
            return;
        }
        int iGenerateTexture = this.textureId;
        if (iGenerateTexture == 0) {
            iGenerateTexture = GlUtil.generateTexture(3553);
        }
        int i3 = iGenerateTexture;
        if (this.frameBufferId == 0) {
            int[] iArr = new int[1];
            GLES20.glGenFramebuffers(1, iArr, 0);
            this.frameBufferId = iArr[0];
        }
        GLES20.glActiveTexture(33984);
        GLES20.glBindTexture(3553, i3);
        int i4 = this.pixelFormat;
        if (i4 == 34842) {
            if (!HdrUtil.isSupportedEGL3()) {
                throw new IllegalArgumentException("not support hdr");
            }
            GLES30.glTexImage2D(3553, 0, 34842, i, i2, 0, 6408, 5126, null);
            GlUtil.checkNoGLES2Error("GlTextureFrameBuffer glTexImage2D GL_RGBA16F");
        } else {
            GLES20.glTexImage2D(3553, 0, i4, i, i2, 0, i4, 5121, null);
        }
        GLES20.glBindTexture(3553, 0);
        GlUtil.checkNoGLES2Error("GlTextureFrameBuffer setSize");
        bindTexture(i3, 3553, i, i2, false);
    }

    public void bindTexture(int i, int i2, int i3, int i4, boolean z) {
        if (!z && i3 == this.width && i4 == this.height && this.textureId == i) {
            return;
        }
        this.textureId = i;
        this.width = i3;
        this.height = i4;
        if (this.frameBufferId == 0) {
            int[] iArr = new int[1];
            GLES20.glGenFramebuffers(1, iArr, 0);
            this.frameBufferId = iArr[0];
        }
        GLES20.glBindFramebuffer(36160, this.frameBufferId);
        GLES20.glFramebufferTexture2D(36160, 36064, i2, i, 0);
        int iGlCheckFramebufferStatus = GLES20.glCheckFramebufferStatus(36160);
        if (iGlCheckFramebufferStatus != 36053) {
            throw new IllegalStateException("Framebuffer not complete, status: " + iGlCheckFramebufferStatus);
        }
        GLES20.glBindFramebuffer(36160, 0);
    }

    public int getWidth() {
        return this.width;
    }

    public int getHeight() {
        return this.height;
    }

    public int getFrameBufferId() {
        return this.frameBufferId;
    }

    public int getTextureId() {
        return this.textureId;
    }

    public void release() {
        GLES20.glDeleteTextures(1, new int[]{this.textureId}, 0);
        this.textureId = 0;
        GLES20.glDeleteFramebuffers(1, new int[]{this.frameBufferId}, 0);
        this.frameBufferId = 0;
        this.width = 0;
        this.height = 0;
    }
}
