package io.agora.base;

import android.graphics.Matrix;
import android.opengl.GLES20;
import android.os.Handler;
import android.os.HandlerThread;
import io.agora.base.VideoFrame;
import io.agora.base.internal.JniCommon;
import io.agora.base.internal.ThreadUtils;
import io.agora.base.internal.video.EglBase;
import io.agora.base.internal.video.EglBase10;
import io.agora.base.internal.video.EglBase14;
import io.agora.base.internal.video.GlRectDrawer;
import io.agora.base.internal.video.GlTextureFrameBuffer;
import io.agora.base.internal.video.RendererCommon;
import io.agora.base.internal.video.YuvConverter;
import io.agora.utils2.internal.Logging;
import java.nio.ByteBuffer;
import java.util.concurrent.Callable;

/* loaded from: classes2.dex */
public class TextureBufferHelper {
    private static final String TAG = "TextureBufferHelper";
    private ByteBuffer alphaBuffer;
    private final EglBase eglBase;
    private final Handler handler;
    private boolean isQuitting;
    private int numOfTextureInUse;
    private GlRectDrawer textureDrawer;
    private GlTextureFrameBuffer textureFrameBuffer;
    private final YuvConverter yuvConverter;

    private TextureBufferHelper(EglBase.Context sharedContext, Handler handler) {
        this.yuvConverter = new YuvConverter();
        this.numOfTextureInUse = 0;
        this.isQuitting = false;
        if (handler.getLooper().getThread() != Thread.currentThread()) {
            throw new IllegalStateException("TextureBufferHelper must be created on the handler thread");
        }
        this.handler = handler;
        EglBase eglBase14 = (EglBase14.isEGL14Supported() && (sharedContext == null || (sharedContext instanceof EglBase14.Context))) ? new EglBase14((EglBase14.Context) sharedContext, EglBase.CONFIG_PIXEL_BUFFER) : new EglBase10((EglBase10.Context) sharedContext, EglBase.CONFIG_PIXEL_BUFFER);
        this.eglBase = eglBase14;
        try {
            eglBase14.createDummyPbufferSurface();
            eglBase14.makeCurrent();
        } catch (RuntimeException e) {
            this.eglBase.release();
            handler.getLooper().quit();
            throw e;
        }
    }

    static /* synthetic */ int access$210(TextureBufferHelper textureBufferHelper) {
        int i = textureBufferHelper.numOfTextureInUse;
        textureBufferHelper.numOfTextureInUse = i - 1;
        return i;
    }

    public static TextureBufferHelper create(final String threadName, final EglBase.Context sharedContext) {
        HandlerThread handlerThread = new HandlerThread(threadName);
        handlerThread.start();
        final Handler handler = new Handler(handlerThread.getLooper());
        try {
            return (TextureBufferHelper) ThreadUtils.invokeAtFrontUninterruptibly(handler, new Callable<TextureBufferHelper>() { // from class: io.agora.base.TextureBufferHelper.1
                /* JADX WARN: Can't rename method to resolve collision */
                @Override // java.util.concurrent.Callable
                public TextureBufferHelper call() {
                    try {
                        return new TextureBufferHelper(sharedContext, handler);
                    } catch (RuntimeException e) {
                        Logging.e(TextureBufferHelper.TAG, threadName + " create failure", e);
                        return null;
                    }
                }
            });
        } catch (Exception e) {
            Logging.e(TAG, threadName + " create failure", e);
            return null;
        }
    }

    /* JADX INFO: Access modifiers changed from: private */
    public void release() {
        if (this.handler.getLooper().getThread() != Thread.currentThread()) {
            throw new IllegalStateException("Wrong thread.");
        }
        if (isTextureInUse() || !this.isQuitting) {
            throw new IllegalStateException("Unexpected release.");
        }
        Logging.d(TAG, "release()");
        GlRectDrawer glRectDrawer = this.textureDrawer;
        if (glRectDrawer != null) {
            glRectDrawer.release();
            this.textureDrawer = null;
        }
        GlTextureFrameBuffer glTextureFrameBuffer = this.textureFrameBuffer;
        if (glTextureFrameBuffer != null) {
            glTextureFrameBuffer.release();
            this.textureFrameBuffer = null;
        }
        ByteBuffer byteBuffer = this.alphaBuffer;
        if (byteBuffer != null) {
            JniCommon.nativeFreeByteBuffer(byteBuffer);
            this.alphaBuffer = null;
        }
        this.yuvConverter.release();
        this.eglBase.release();
        this.handler.getLooper().quit();
    }

    /* JADX INFO: Access modifiers changed from: private */
    public void returnTextureFrame() {
        this.handler.post(new Runnable() { // from class: io.agora.base.TextureBufferHelper.4
            @Override // java.lang.Runnable
            public void run() {
                TextureBufferHelper.access$210(TextureBufferHelper.this);
                if (!TextureBufferHelper.this.isQuitting || TextureBufferHelper.this.isTextureInUse()) {
                    return;
                }
                TextureBufferHelper.this.release();
            }
        });
    }

    public int convertToRGBA(TextureBuffer buffer, int rotation) {
        if (buffer == null) {
            return 0;
        }
        if (this.textureDrawer == null) {
            this.textureDrawer = new GlRectDrawer();
        }
        if (this.textureFrameBuffer == null) {
            this.textureFrameBuffer = new GlTextureFrameBuffer(6408);
        }
        int i = rotation % 180;
        int width = i == 0 ? buffer.getWidth() : buffer.getHeight();
        int height = i == 0 ? buffer.getHeight() : buffer.getWidth();
        this.textureFrameBuffer.setSize(width, height);
        GLES20.glBindFramebuffer(36160, this.textureFrameBuffer.getFrameBufferId());
        GLES20.glClear(16384);
        Matrix matrix = new Matrix();
        matrix.preTranslate(0.5f, 0.5f);
        matrix.preRotate(rotation);
        matrix.preTranslate(-0.5f, -0.5f);
        matrix.postConcat(buffer.getTransformMatrix());
        float[] fArrConvertMatrixFromAndroidGraphicsMatrix = RendererCommon.convertMatrixFromAndroidGraphicsMatrix(matrix);
        VideoFrame.TextureBuffer.Type type = buffer.getType();
        VideoFrame.TextureBuffer.Type type2 = VideoFrame.TextureBuffer.Type.RGB;
        GlRectDrawer glRectDrawer = this.textureDrawer;
        int textureId = buffer.getTextureId();
        if (type == type2) {
            glRectDrawer.drawRgb(textureId, 0, fArrConvertMatrixFromAndroidGraphicsMatrix, width, height, 0, 0, width, height, 0, VideoFrame.AlphaStitchMode.ALPHA_NO_STITCH.value());
        } else {
            glRectDrawer.drawOes(textureId, 0, fArrConvertMatrixFromAndroidGraphicsMatrix, width, height, 0, 0, width, height, 0, VideoFrame.AlphaStitchMode.ALPHA_NO_STITCH.value());
        }
        GLES20.glBindFramebuffer(36160, 0);
        return this.textureFrameBuffer.getTextureId();
    }

    public void dispose() {
        Logging.d(TAG, "dispose()");
        try {
            ThreadUtils.invokeAtFrontUninterruptibly(this.handler, new Runnable() { // from class: io.agora.base.TextureBufferHelper.5
                @Override // java.lang.Runnable
                public void run() {
                    TextureBufferHelper.this.isQuitting = true;
                    if (TextureBufferHelper.this.isTextureInUse()) {
                        return;
                    }
                    TextureBufferHelper.this.release();
                }
            });
        } catch (Exception e) {
            Logging.d(TAG, "dispose fail: " + e.getMessage());
        }
    }

    public EglBase getEglBase() {
        return this.eglBase;
    }

    public Handler getHandler() {
        return this.handler;
    }

    public <V> V invoke(Callable<V> callable) {
        return (V) ThreadUtils.invokeAtFrontUninterruptibly(this.handler, callable);
    }

    public boolean isTextureInUse() {
        return this.numOfTextureInUse > 0;
    }

    public ByteBuffer parseAlphaData(TextureBuffer buffer, int rotation, boolean mirror) {
        int i;
        int i2;
        int i3;
        ByteBuffer byteBufferNativeAllocateByteBuffer;
        if (buffer.getType() != VideoFrame.TextureBuffer.Type.RGB) {
            return null;
        }
        int i4 = rotation % 180;
        int width = i4 == 0 ? buffer.getWidth() : buffer.getHeight();
        int height = i4 == 0 ? buffer.getHeight() : buffer.getWidth();
        int i5 = width % 4;
        if (i5 == 0) {
            i2 = 6408;
            i = width / 4;
        } else {
            i = width;
            i2 = 6406;
        }
        if (this.textureDrawer == null) {
            this.textureDrawer = new GlRectDrawer();
        }
        if (this.textureFrameBuffer == null) {
            this.textureFrameBuffer = new GlTextureFrameBuffer(6408);
        }
        this.textureFrameBuffer.setSize(i, height);
        GLES20.glBindFramebuffer(36160, this.textureFrameBuffer.getFrameBufferId());
        GLES20.glClearColor(0.0f, 0.0f, 0.0f, 0.0f);
        GLES20.glClear(16384);
        Matrix matrix = new Matrix();
        matrix.preTranslate(0.5f, 0.5f);
        matrix.preRotate(rotation);
        if (mirror) {
            matrix.preScale(-1.0f, 1.0f);
        }
        matrix.preTranslate(-0.5f, -0.5f);
        matrix.postConcat(buffer.getTransformMatrix());
        float[] fArrConvertMatrixFromAndroidGraphicsMatrix = RendererCommon.convertMatrixFromAndroidGraphicsMatrix(matrix);
        if (i5 == 0) {
            this.textureDrawer.drawAlpha(buffer.getTextureId(), fArrConvertMatrixFromAndroidGraphicsMatrix, width, height, 0, 0, i, height);
            i3 = i;
        } else {
            i3 = i;
            this.textureDrawer.drawRgb(buffer.getTextureId(), 0, fArrConvertMatrixFromAndroidGraphicsMatrix, width, height, 0, 0, width, height, 0, VideoFrame.AlphaStitchMode.ALPHA_NO_STITCH.value());
        }
        ByteBuffer byteBuffer = this.alphaBuffer;
        if (byteBuffer == null) {
            byteBufferNativeAllocateByteBuffer = JniCommon.nativeAllocateByteBuffer(width * height);
        } else {
            int i6 = width * height;
            if (byteBuffer.capacity() == i6) {
                this.alphaBuffer.clear();
                GLES20.glReadPixels(0, 0, i3, height, i2, 5121, this.alphaBuffer);
                GLES20.glBindFramebuffer(36160, 0);
                return this.alphaBuffer;
            }
            Logging.w(TAG, "fillAlphaData size is changed, alphaBuffer.capacity: " + this.alphaBuffer.capacity() + "  buffer.width: " + width + "  buffer.height: " + height);
            JniCommon.nativeFreeByteBuffer(this.alphaBuffer);
            byteBufferNativeAllocateByteBuffer = JniCommon.nativeAllocateByteBuffer(i6);
        }
        this.alphaBuffer = byteBufferNativeAllocateByteBuffer;
        GLES20.glReadPixels(0, 0, i3, height, i2, 5121, this.alphaBuffer);
        GLES20.glBindFramebuffer(36160, 0);
        return this.alphaBuffer;
    }

    public VideoFrame.TextureBuffer wrapTextureBuffer(int width, int height, VideoFrame.TextureBuffer.Type type, int id, long fenceObject, Matrix transformMatrix) {
        this.numOfTextureInUse++;
        return new TextureBuffer(this.eglBase.getEglBaseContext(), width, height, type, id, fenceObject, transformMatrix, this.handler, this.yuvConverter, new Runnable() { // from class: io.agora.base.TextureBufferHelper.3
            @Override // java.lang.Runnable
            public void run() {
                TextureBufferHelper.this.returnTextureFrame();
            }
        });
    }

    public VideoFrame.TextureBuffer wrapTextureBuffer(int width, int height, VideoFrame.TextureBuffer.Type type, int id, Matrix transformMatrix) {
        this.numOfTextureInUse++;
        return new TextureBuffer(this.eglBase.getEglBaseContext(), width, height, type, id, transformMatrix, this.handler, this.yuvConverter, new Runnable() { // from class: io.agora.base.TextureBufferHelper.2
            @Override // java.lang.Runnable
            public void run() {
                TextureBufferHelper.this.returnTextureFrame();
            }
        });
    }
}
