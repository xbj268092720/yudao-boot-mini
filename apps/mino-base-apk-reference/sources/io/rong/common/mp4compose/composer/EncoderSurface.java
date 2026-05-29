package io.rong.common.mp4compose.composer;

import android.opengl.EGL14;
import android.opengl.EGLConfig;
import android.opengl.EGLContext;
import android.opengl.EGLDisplay;
import android.opengl.EGLExt;
import android.opengl.EGLSurface;
import android.view.Surface;
import io.rong.imlib.RongRuntimeException;

/* loaded from: classes2.dex */
class EncoderSurface {
    private static final int EGL_RECORDABLE_ANDROID = 12610;
    private Surface surface;
    private EGLDisplay eglDisplay = EGL14.EGL_NO_DISPLAY;
    private EGLContext eglContext = EGL14.EGL_NO_CONTEXT;
    private EGLSurface eglSurface = EGL14.EGL_NO_SURFACE;

    EncoderSurface(Surface surface, EGLContext shareContext) {
        surface.getClass();
        this.surface = surface;
        eglSetup(shareContext);
    }

    private void eglSetup(EGLContext shareContext) {
        EGLDisplay eGLDisplayEglGetDisplay = EGL14.eglGetDisplay(0);
        this.eglDisplay = eGLDisplayEglGetDisplay;
        if (eGLDisplayEglGetDisplay == EGL14.EGL_NO_DISPLAY) {
            throw new RongRuntimeException("unable to get EGL14 display");
        }
        int[] iArr = new int[2];
        if (!EGL14.eglInitialize(this.eglDisplay, iArr, 0, iArr, 1)) {
            this.eglDisplay = null;
            throw new RongRuntimeException("unable to initialize EGL14");
        }
        EGLConfig[] eGLConfigArr = new EGLConfig[1];
        if (!EGL14.eglChooseConfig(this.eglDisplay, new int[]{12324, 8, 12323, 8, 12322, 8, 12352, 4, 12610, 1, 12344}, 0, eGLConfigArr, 0, 1, new int[1], 0)) {
            throw new RongRuntimeException("unable to find RGB888+recordable ES2 EGL config");
        }
        int[] iArr2 = {12440, 2, 12344};
        EGLDisplay eGLDisplay = this.eglDisplay;
        EGLConfig eGLConfig = eGLConfigArr[0];
        if (shareContext == null) {
            shareContext = EGL14.EGL_NO_CONTEXT;
        }
        this.eglContext = EGL14.eglCreateContext(eGLDisplay, eGLConfig, shareContext, iArr2, 0);
        checkEglError("eglCreateContext");
        if (this.eglContext == null) {
            throw new RongRuntimeException("null context");
        }
        this.eglSurface = EGL14.eglCreateWindowSurface(this.eglDisplay, eGLConfigArr[0], this.surface, new int[]{12344}, 0);
        checkEglError("eglCreateWindowSurface");
        if (this.eglSurface == null) {
            throw new RongRuntimeException("surface was null");
        }
    }

    public void release() {
        if (this.eglDisplay != EGL14.EGL_NO_DISPLAY) {
            EGL14.eglDestroySurface(this.eglDisplay, this.eglSurface);
            EGL14.eglDestroyContext(this.eglDisplay, this.eglContext);
            EGL14.eglReleaseThread();
            EGL14.eglTerminate(this.eglDisplay);
        }
        this.surface.release();
        this.eglDisplay = EGL14.EGL_NO_DISPLAY;
        this.eglContext = EGL14.EGL_NO_CONTEXT;
        this.eglSurface = EGL14.EGL_NO_SURFACE;
        this.surface = null;
    }

    void makeCurrent() {
        EGLDisplay eGLDisplay = this.eglDisplay;
        EGLSurface eGLSurface = this.eglSurface;
        if (!EGL14.eglMakeCurrent(eGLDisplay, eGLSurface, eGLSurface, this.eglContext)) {
            throw new RongRuntimeException("eglMakeCurrent failed");
        }
    }

    void swapBuffers() {
        EGL14.eglSwapBuffers(this.eglDisplay, this.eglSurface);
    }

    void setPresentationTime(long nsecs) {
        EGLExt.eglPresentationTimeANDROID(this.eglDisplay, this.eglSurface, nsecs);
    }

    private static void checkEglError(String msg) {
        int iEglGetError = EGL14.eglGetError();
        if (iEglGetError != 12288) {
            throw new RongRuntimeException(msg + ": EGL error: 0x" + Integer.toHexString(iEglGetError));
        }
    }
}
