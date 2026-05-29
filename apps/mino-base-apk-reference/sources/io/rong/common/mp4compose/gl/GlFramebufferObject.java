package io.rong.common.mp4compose.gl;

import android.opengl.GLES20;
import io.rong.common.mp4compose.utils.EglUtil;

/* loaded from: classes2.dex */
public class GlFramebufferObject {
    private int framebufferName;
    private int height;
    private int renderBufferName;
    private int texName;
    private int width;

    public int getWidth() {
        return this.width;
    }

    public int getHeight() {
        return this.height;
    }

    public int getTexName() {
        return this.texName;
    }

    public void setup(final int width, final int height) {
        int[] iArr = new int[1];
        GLES20.glGetIntegerv(3379, iArr, 0);
        int i = iArr[0];
        if (width > i || height > i) {
            throw new IllegalArgumentException("GL_MAX_TEXTURE_SIZE " + iArr[0]);
        }
        GLES20.glGetIntegerv(34024, iArr, 0);
        int i2 = iArr[0];
        if (width > i2 || height > i2) {
            throw new IllegalArgumentException("GL_MAX_RENDERBUFFER_SIZE " + iArr[0]);
        }
        GLES20.glGetIntegerv(36006, iArr, 0);
        int i3 = iArr[0];
        GLES20.glGetIntegerv(36007, iArr, 0);
        int i4 = iArr[0];
        GLES20.glGetIntegerv(32873, iArr, 0);
        int i5 = iArr[0];
        release();
        try {
            this.width = width;
            this.height = height;
            GLES20.glGenFramebuffers(1, iArr, 0);
            int i6 = iArr[0];
            this.framebufferName = i6;
            GLES20.glBindFramebuffer(36160, i6);
            GLES20.glGenRenderbuffers(1, iArr, 0);
            int i7 = iArr[0];
            this.renderBufferName = i7;
            GLES20.glBindRenderbuffer(36161, i7);
            GLES20.glRenderbufferStorage(36161, 33189, width, height);
            GLES20.glFramebufferRenderbuffer(36160, 36096, 36161, this.renderBufferName);
            GLES20.glGenTextures(1, iArr, 0);
            int i8 = iArr[0];
            this.texName = i8;
            GLES20.glBindTexture(3553, i8);
            EglUtil.setupSampler(3553, 9729, 9728);
            GLES20.glTexImage2D(3553, 0, 6408, width, height, 0, 6408, 5121, null);
            GLES20.glFramebufferTexture2D(36160, 36064, 3553, this.texName, 0);
            int iGlCheckFramebufferStatus = GLES20.glCheckFramebufferStatus(36160);
            if (iGlCheckFramebufferStatus != 36053) {
                throw new RuntimeException("Failed to initialize framebuffer object " + iGlCheckFramebufferStatus);
            }
            GLES20.glBindFramebuffer(36160, i3);
            GLES20.glBindRenderbuffer(36161, i4);
            GLES20.glBindTexture(3553, i5);
        } catch (RuntimeException e) {
            release();
            throw e;
        }
    }

    public void release() {
        int[] iArr = {this.texName};
        GLES20.glDeleteTextures(1, iArr, 0);
        this.texName = 0;
        iArr[0] = this.renderBufferName;
        GLES20.glDeleteRenderbuffers(1, iArr, 0);
        this.renderBufferName = 0;
        iArr[0] = this.framebufferName;
        GLES20.glDeleteFramebuffers(1, iArr, 0);
        this.framebufferName = 0;
    }

    public void enable() {
        GLES20.glBindFramebuffer(36160, this.framebufferName);
    }
}
