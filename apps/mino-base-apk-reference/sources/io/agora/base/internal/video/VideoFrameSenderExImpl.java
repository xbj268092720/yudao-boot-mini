package io.agora.base.internal.video;

import android.os.Handler;
import io.agora.base.TextureBuffer;
import io.agora.base.VideoFrame;
import io.agora.base.internal.Logging;
import io.agora.base.internal.ThreadUtils;
import io.agora.base.internal.video.EglBase;
import io.agora.base.internal.video.EglBase10;
import io.agora.base.internal.video.EglBase14;
import java.util.concurrent.Callable;
import javax.microedition.khronos.egl.EGLContext;

/* loaded from: classes2.dex */
public class VideoFrameSenderExImpl {
    private static final String TAG = "VideoFrameSenderEx";
    private EglBase.Context eglContext = null;
    private SurfaceTextureHelper surfaceTextureHelper = null;
    private Handler toI420Handler = null;
    private YuvConverter yuvConverter = null;
    private boolean enableTextureCopy = false;
    private int textureBufferCount = 4;
    private final Object surfaceTextureHelperLock = new Object();
    private long prevFenceObject = 0;

    @interface VIDEO_PIXEL_FORMAT {
        public static final int VIDEO_TEXTURE_2D = 10;
        public static final int VIDEO_TEXTURE_OES = 11;
    }

    static EglBase.Context createEglBaseContext(Object obj) {
        EglBase.Context context;
        if (obj instanceof EglBase.Context) {
            return (EglBase.Context) obj;
        }
        if (obj instanceof EGLContext) {
            context = new EglBase10.Context((EGLContext) obj);
        } else if (obj instanceof android.opengl.EGLContext) {
            context = new EglBase14.Context((android.opengl.EGLContext) obj);
        } else {
            throw new IllegalArgumentException("illegal egl context");
        }
        return context;
    }

    VideoFrameSenderExImpl() {
        Logging.i(TAG, "constructor() enableTextureCopy:" + this.enableTextureCopy);
    }

    VideoFrame.Buffer reconstructTextureBuffer(VideoFrame.Buffer buffer) {
        YuvConverter yuvConverter;
        if (!(buffer instanceof IHandlerReplaceable) && !(buffer instanceof VideoFrame.TextureBuffer)) {
            return buffer;
        }
        if (this.surfaceTextureHelper != null) {
            VideoFrame.TextureBuffer textureBuffer = (VideoFrame.TextureBuffer) buffer;
            if (textureBuffer.getFenceObject() != 0) {
                this.surfaceTextureHelper.invoke(new Callable<Void>() { // from class: io.agora.base.internal.video.VideoFrameSenderExImpl.1
                    @Override // java.util.concurrent.Callable
                    public Void call() {
                        TextureBufferPool.deleteFenceObject(VideoFrameSenderExImpl.this.prevFenceObject, "VideoFrameSenderExImpl");
                        return null;
                    }
                });
                this.prevFenceObject = textureBuffer.getFenceObject();
            }
        }
        if (this.enableTextureCopy) {
            if (reInitSurfaceTextureHelperIfNeed(((VideoFrame.TextureBuffer) buffer).getEglBaseContext())) {
                return copyToNewTextureBuffer(buffer);
            }
            return null;
        }
        IHandlerReplaceable iHandlerReplaceable = (IHandlerReplaceable) buffer;
        if (iHandlerReplaceable.getToI420Handler() != null && iHandlerReplaceable.getYuvConverter() != null) {
            return buffer;
        }
        if (!reInitSurfaceTextureHelperIfNeed(((VideoFrame.TextureBuffer) buffer).getEglBaseContext())) {
            return null;
        }
        Handler handler = this.toI420Handler;
        if (handler != null && (yuvConverter = this.yuvConverter) != null) {
            return iHandlerReplaceable.applyNewI420Handler(handler, yuvConverter);
        }
        Logging.e(TAG, "converter null");
        return null;
    }

    VideoFrame.Buffer newTextureBuffer(Object obj, int i, int i2, int i3, int i4, long j, float[] fArr) {
        VideoFrame.TextureBuffer.Type type;
        EglBase.Context contextCreateEglBaseContext = createEglBaseContext(obj);
        if (i3 == 10) {
            type = VideoFrame.TextureBuffer.Type.RGB;
        } else if (i3 == 11) {
            type = VideoFrame.TextureBuffer.Type.OES;
        } else {
            throw new IllegalArgumentException("illegal pixel format");
        }
        VideoFrame.TextureBuffer.Type type2 = type;
        if (fArr.length != 16) {
            throw new IllegalArgumentException("unsupported matrix");
        }
        TextureBuffer textureBuffer = new TextureBuffer(contextCreateEglBaseContext, i, i2, type2, i4, j, RendererCommon.convertMatrixToAndroidGraphicsMatrix(fArr), (Handler) null, (YuvConverter) null, (Runnable) null);
        VideoFrame.Buffer bufferReconstructTextureBuffer = reconstructTextureBuffer(textureBuffer);
        textureBuffer.release();
        return bufferReconstructTextureBuffer;
    }

    private VideoFrame.Buffer copyToNewTextureBuffer(VideoFrame.Buffer buffer) {
        if (!(buffer instanceof IHandlerReplaceable) && !(buffer instanceof VideoFrame.TextureBuffer)) {
            return buffer;
        }
        VideoFrame.TextureBuffer textureBuffer = (VideoFrame.TextureBuffer) buffer;
        IHandlerReplaceable iHandlerReplaceable = (IHandlerReplaceable) buffer;
        if (!getSurfaceTextureHelper(textureBuffer.getEglBaseContext())) {
            Logging.e(TAG, "Failed to create surfaceTextureHelper in copyToNewTextureBuffer");
            return null;
        }
        VideoFrame.Buffer bufferApplyNewI420Handler = iHandlerReplaceable.applyNewI420Handler(this.toI420Handler, this.yuvConverter);
        return this.enableTextureCopy ? this.surfaceTextureHelper.textureCopy((VideoFrame.TextureBuffer) bufferApplyNewI420Handler) : bufferApplyNewI420Handler;
    }

    private boolean getSurfaceTextureHelper(EglBase.Context context) {
        synchronized (this.surfaceTextureHelperLock) {
            if (this.surfaceTextureHelper != null) {
                return true;
            }
            SurfaceTextureHelper surfaceTextureHelperCreate = SurfaceTextureHelper.create("VideoFrameSender", context, this.textureBufferCount, 1);
            this.surfaceTextureHelper = surfaceTextureHelperCreate;
            if (surfaceTextureHelperCreate == null) {
                Logging.e(TAG, "Failed to create surfaceTextureHelper");
                return false;
            }
            this.toI420Handler = surfaceTextureHelperCreate.getHandler();
            this.yuvConverter = new YuvConverter();
            return true;
        }
    }

    private boolean reInitSurfaceTextureHelperIfNeed(EglBase.Context context) {
        EglBase.Context context2 = this.eglContext;
        return !(context2 == null || !context2.equals(context)) || reInitSurfaceTextureHelper(context);
    }

    private boolean reInitSurfaceTextureHelper(EglBase.Context context) {
        Logging.i(TAG, "reInitI420Converter()");
        if (this.surfaceTextureHelper != null) {
            dispose();
        }
        if (!getSurfaceTextureHelper(context)) {
            Logging.e(TAG, "Failed to create surfaceTextureHelper in reInitI420Converter");
            return false;
        }
        this.eglContext = context;
        return true;
    }

    private void enableTextureCopy(boolean z) {
        Logging.i(TAG, "enableTextureCopy new:" + z + ", old:" + this.enableTextureCopy);
        this.enableTextureCopy = z;
    }

    private void setTextureBufferCount(int i) {
        Logging.i(TAG, "setTextureBufferCount bufferCount:" + i);
        this.textureBufferCount = i;
    }

    /* JADX WARN: Removed duplicated region for block: B:12:0x0034 A[Catch: all -> 0x003c, TryCatch #1 {, blocks: (B:4:0x000c, B:6:0x0010, B:10:0x0030, B:12:0x0034, B:13:0x003a, B:9:0x001a), top: B:20:0x000c, inners: #0 }] */
    /*
        Code decompiled incorrectly, please refer to instructions dump.
    */
    void dispose() {
        SurfaceTextureHelper surfaceTextureHelper;
        Logging.i(TAG, "dispose()");
        synchronized (this.surfaceTextureHelperLock) {
            Handler handler = this.toI420Handler;
            if (handler != null) {
                try {
                    ThreadUtils.invokeAtFrontUninterruptibly(handler, new Runnable() { // from class: io.agora.base.internal.video.VideoFrameSenderExImpl.2
                        @Override // java.lang.Runnable
                        public void run() {
                            VideoFrameSenderExImpl.this.yuvConverter.release();
                        }
                    });
                } catch (Exception e) {
                    Logging.e(TAG, "yuvConverter release failed:" + e.toString());
                }
                surfaceTextureHelper = this.surfaceTextureHelper;
                if (surfaceTextureHelper != null) {
                    surfaceTextureHelper.dispose();
                    this.surfaceTextureHelper = null;
                }
            } else {
                surfaceTextureHelper = this.surfaceTextureHelper;
                if (surfaceTextureHelper != null) {
                }
            }
        }
    }
}
