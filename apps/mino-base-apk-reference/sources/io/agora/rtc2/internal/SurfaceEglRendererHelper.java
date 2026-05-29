package io.agora.rtc2.internal;

import android.content.Context;
import android.graphics.Rect;
import android.graphics.SurfaceTexture;
import android.hardware.display.DisplayManager;
import android.os.Handler;
import android.os.Looper;
import android.view.Display;
import android.view.Surface;
import android.view.SurfaceHolder;
import android.view.SurfaceView;
import android.view.TextureView;
import android.view.View;
import android.view.WindowManager;
import io.agora.base.VideoFrame;
import io.agora.base.internal.ContextUtils;
import io.agora.base.internal.Logging;
import io.agora.base.internal.SurfaceEglRenderer;
import io.agora.base.internal.ThreadUtils;
import io.agora.base.internal.video.EglBase;
import io.agora.base.internal.video.GlRectDrawer;
import io.agora.base.internal.video.HdrUtil;
import io.agora.base.internal.video.RendererCommon;
import io.agora.base.internal.video.VideoSink;
import java.util.Random;

/* loaded from: classes2.dex */
public abstract class SurfaceEglRendererHelper implements VideoSink, RendererCommon.RendererEvents, View.OnLayoutChangeListener {
    private static final int DEFAULT_DISPLAY_REFRESH_RATE = 60;
    private static final long NANOS_PER_SECOND = 1000000000;
    private static final String TAG = "SurfaceEglRendererHelper";
    protected static final int TRANSFER_INVAILD = -1;
    protected volatile boolean disposed;
    protected SurfaceEglRenderer eglRenderer;
    private final Handler handler;
    protected long nativeVideoRendererAndroid;
    protected final String resourceName;
    private EglBase.Context sharedContext;
    protected final View view;
    private int viewHeight;
    private int viewWidth;
    protected final Object nativeLock = new Object();
    protected final Object eglRenderLock = new Object();
    protected RenderConfig renderConfig = new RenderConfig();
    protected volatile boolean isInitialized = false;
    private int transfer = -1;
    private boolean mIs10bitLumaBitDepth = false;
    private long vsyncDurationNs = 0;
    private DefaultDisplayListener displayListener = null;

    @interface RenderModeType {
        public static final int RENDER_MODE_ADAPTIVE = 3;
        public static final int RENDER_MODE_FIT = 2;
        public static final int RENDER_MODE_HIDDEN = 1;
    }

    protected abstract void checkAndSetExistSurface();

    protected native void nativeNofityFrameDrawn(long j, long j2, long j3);

    protected native void nativeNofityFrameDropped(long j);

    protected native void nativeNotifyFirstVideoFrame(long j, int i, int i2, int i3);

    protected native void nativeNotifyRequestLastFrame(long j);

    protected native void nativeNotifySurfaceSizeChanged(long j, int i, int i2);

    @Override // io.agora.base.internal.video.RendererCommon.RendererEvents
    public void onFrameResolutionChanged(int i, int i2, int i3) {
    }

    protected abstract void reInit(EglBase.Context context);

    public static SurfaceEglRendererHelper newInstance(long j, Object obj) {
        if (obj instanceof SurfaceView) {
            return new SurfaceViewEglRenderHelper(j, (SurfaceView) obj);
        }
        if (obj instanceof TextureView) {
            return new TextureViewEglRenderHelper(j, (TextureView) obj);
        }
        if (obj instanceof SurfaceTexture) {
            return new SurfaceTextureEglRenderHelper(j, (SurfaceTexture) obj);
        }
        return null;
    }

    private static class SurfaceViewEglRenderHelper extends SurfaceEglRendererHelper implements SurfaceHolder.Callback {
        private final SurfaceHolder holder;
        private final SurfaceView renderView;

        SurfaceViewEglRenderHelper(long j, SurfaceView surfaceView) {
            super(j, surfaceView);
            this.renderView = surfaceView;
            this.holder = surfaceView.getHolder();
        }

        @Override // io.agora.rtc2.internal.SurfaceEglRendererHelper
        public boolean initImpl(EglBase.Context context, RenderConfig renderConfig) {
            if (this.holder == null) {
                Logging.e(SurfaceEglRendererHelper.TAG, "error! holder is null");
                return false;
            }
            if (!super.initImpl(context, renderConfig)) {
                return false;
            }
            this.holder.addCallback(this);
            this.holder.addCallback(this.eglRenderer);
            return true;
        }

        @Override // io.agora.rtc2.internal.SurfaceEglRendererHelper
        protected void checkAndSetExistSurface() {
            logI("checkAndSetExistSurface()");
            ThreadUtils.checkIsOnMainThread();
            synchronized (this.eglRenderLock) {
                if (this.disposed) {
                    return;
                }
                Surface surface = this.holder.getSurface();
                if (surface != null && surface.isValid()) {
                    surfaceCreated(this.holder);
                    surfaceChanged(this.holder, 0, this.renderView.getWidth(), this.renderView.getHeight());
                    this.eglRenderer.surfaceCreated(this.holder);
                    return;
                }
                if (surface == null) {
                    logE("checkAndSetExistSurface failure, surface empty!");
                } else {
                    logE("checkAndSetExistSurface failure, surface isValid!");
                }
            }
        }

        @Override // io.agora.rtc2.internal.SurfaceEglRendererHelper
        protected void reInit(EglBase.Context context) {
            logI("reInit()");
            synchronized (this.eglRenderLock) {
                if (this.disposed) {
                    return;
                }
                this.holder.removeCallback(this.eglRenderer);
                this.eglRenderer.release();
                this.eglRenderer = new SurfaceEglRenderer(this.resourceName);
                this.eglRenderer.isRenderOnSurfaceView(true);
                initImpl(context, this.renderConfig);
            }
        }

        @Override // io.agora.rtc2.internal.SurfaceEglRendererHelper
        public void dispose() {
            super.dispose();
            if (this.eglRenderer == null || this.disposed) {
                return;
            }
            logI("dispose()");
            synchronized (this.eglRenderLock) {
                this.disposed = true;
                this.holder.removeCallback(this);
                this.holder.removeCallback(this.eglRenderer);
                this.eglRenderer.release();
            }
            synchronized (this.nativeLock) {
                this.nativeVideoRendererAndroid = 0L;
            }
        }

        @Override // android.view.SurfaceHolder.Callback
        public void surfaceCreated(SurfaceHolder surfaceHolder) {
            logI("surfaceCreated()");
            synchronized (this.nativeLock) {
                if (this.nativeVideoRendererAndroid != 0) {
                    nativeNotifyRequestLastFrame(this.nativeVideoRendererAndroid);
                }
            }
        }

        @Override // android.view.SurfaceHolder.Callback
        public void surfaceChanged(SurfaceHolder surfaceHolder, int i, int i2, int i3) {
            logI("surfaceChanged():" + i2 + " height:" + i3 + " format:" + i);
            synchronized (this.nativeLock) {
                if (this.nativeVideoRendererAndroid != 0) {
                    nativeNotifySurfaceSizeChanged(this.nativeVideoRendererAndroid, i2, i3);
                }
            }
        }

        @Override // android.view.SurfaceHolder.Callback
        public void surfaceDestroyed(SurfaceHolder surfaceHolder) {
            logI("surfaceDestroyed()");
        }
    }

    private static class TextureViewEglRenderHelper extends SurfaceEglRendererHelper implements TextureView.SurfaceTextureListener {
        private final TextureView renderView;

        @Override // android.view.TextureView.SurfaceTextureListener
        public void onSurfaceTextureUpdated(SurfaceTexture surfaceTexture) {
        }

        TextureViewEglRenderHelper(long j, TextureView textureView) {
            super(j, textureView);
            this.renderView = textureView;
        }

        @Override // io.agora.rtc2.internal.SurfaceEglRendererHelper
        public boolean initImpl(EglBase.Context context, RenderConfig renderConfig) {
            if (!super.initImpl(context, renderConfig)) {
                return false;
            }
            this.renderView.setSurfaceTextureListener(this);
            return true;
        }

        @Override // io.agora.rtc2.internal.SurfaceEglRendererHelper
        protected void checkAndSetExistSurface() {
            logI("checkAndSetExistSurface()");
            ThreadUtils.checkIsOnMainThread();
            synchronized (this.eglRenderLock) {
                if (this.disposed) {
                    return;
                }
                SurfaceTexture surfaceTexture = this.renderView.getSurfaceTexture();
                if (surfaceTexture != null) {
                    onSurfaceTextureAvailable(surfaceTexture, 0, 0);
                    onSurfaceTextureSizeChanged(surfaceTexture, this.renderView.getWidth(), this.renderView.getHeight());
                }
            }
        }

        @Override // io.agora.rtc2.internal.SurfaceEglRendererHelper
        protected void reInit(EglBase.Context context) {
            logI("reInit()");
            synchronized (this.eglRenderLock) {
                if (this.disposed) {
                    return;
                }
                this.renderView.setSurfaceTextureListener(null);
                this.eglRenderer.release();
                this.eglRenderer = new SurfaceEglRenderer(this.resourceName);
                this.eglRenderer.isRenderOnSurfaceView(false);
                initImpl(context, this.renderConfig);
            }
        }

        @Override // io.agora.rtc2.internal.SurfaceEglRendererHelper
        public void dispose() {
            logI("dispose()");
            super.dispose();
            if (this.eglRenderer == null || this.disposed) {
                return;
            }
            synchronized (this.eglRenderLock) {
                this.disposed = true;
                logI("setSurfaceTextureListener()");
                this.renderView.setSurfaceTextureListener(null);
                this.eglRenderer.release();
            }
            synchronized (this.nativeLock) {
                this.nativeVideoRendererAndroid = 0L;
            }
        }

        @Override // android.view.TextureView.SurfaceTextureListener
        public void onSurfaceTextureAvailable(SurfaceTexture surfaceTexture, int i, int i2) {
            logI("onSurfaceTextureAvailable = " + surfaceTexture);
            ThreadUtils.checkIsOnMainThread();
            this.eglRenderer.onSurfaceTextureAvailable(surfaceTexture, i, i2);
            synchronized (this.nativeLock) {
                if (this.nativeVideoRendererAndroid != 0) {
                    nativeNotifyRequestLastFrame(this.nativeVideoRendererAndroid);
                }
            }
        }

        @Override // android.view.TextureView.SurfaceTextureListener
        public void onSurfaceTextureSizeChanged(SurfaceTexture surfaceTexture, int i, int i2) {
            logI("onSurfaceTextureSizeChanged = " + surfaceTexture);
            this.eglRenderer.onSurfaceTextureSizeChanged(surfaceTexture, i, i2);
            synchronized (this.nativeLock) {
                if (this.nativeVideoRendererAndroid != 0) {
                    nativeNotifySurfaceSizeChanged(this.nativeVideoRendererAndroid, i, i2);
                }
            }
        }

        @Override // android.view.TextureView.SurfaceTextureListener
        public boolean onSurfaceTextureDestroyed(SurfaceTexture surfaceTexture) {
            logI("onSurfaceTextureDestroyed = " + surfaceTexture);
            this.eglRenderer.onSurfaceTextureDestroyed(surfaceTexture);
            return true;
        }
    }

    private static class SurfaceTextureEglRenderHelper extends SurfaceEglRendererHelper {
        private final SurfaceTexture renderSurfaceTexture;
        private int surfaceTextureHeight;
        private int surfaceTextureWidth;

        @Override // io.agora.rtc2.internal.SurfaceEglRendererHelper
        protected void checkAndSetExistSurface() {
        }

        @Override // io.agora.rtc2.internal.SurfaceEglRendererHelper, android.view.View.OnLayoutChangeListener
        public void onLayoutChange(View view, int i, int i2, int i3, int i4, int i5, int i6, int i7, int i8) {
        }

        @Override // io.agora.rtc2.internal.SurfaceEglRendererHelper
        protected void updateRenderSettings() {
        }

        SurfaceTextureEglRenderHelper(long j, SurfaceTexture surfaceTexture) {
            super(j, surfaceTexture);
            this.surfaceTextureWidth = -1;
            this.surfaceTextureHeight = -1;
            logI("SurfaceTextureEglRenderHelper constructor");
            this.renderSurfaceTexture = surfaceTexture;
        }

        @Override // io.agora.rtc2.internal.SurfaceEglRendererHelper
        protected boolean initImpl(EglBase.Context context, RenderConfig renderConfig) {
            logI("SurfaceTextureEglRenderHelper initImpl");
            if (!super.initImpl(context, renderConfig)) {
                return false;
            }
            this.eglRenderer.createEglSurface(this.renderSurfaceTexture);
            return true;
        }

        @Override // io.agora.rtc2.internal.SurfaceEglRendererHelper
        protected void reInit(EglBase.Context context) {
            logI("SurfaceTextureEglRenderHelper reInit");
            synchronized (this.eglRenderLock) {
                if (this.disposed) {
                    return;
                }
                this.eglRenderer.release();
                this.eglRenderer = new SurfaceEglRenderer(this.resourceName);
                this.eglRenderer.isRenderOnSurfaceView(false);
                initImpl(context, this.renderConfig);
            }
        }

        @Override // io.agora.rtc2.internal.SurfaceEglRendererHelper
        public void dispose() {
            logI("dispose()");
            if (this.eglRenderer == null) {
                return;
            }
            super.dispose();
            if (this.disposed) {
                return;
            }
            synchronized (this.eglRenderLock) {
                this.disposed = true;
                this.eglRenderer.release();
            }
            synchronized (this.nativeLock) {
                this.nativeVideoRendererAndroid = 0L;
            }
        }

        @Override // io.agora.rtc2.internal.SurfaceEglRendererHelper, io.agora.base.internal.video.VideoSink
        public void onFrame(VideoFrame videoFrame) {
            int i;
            if (this.disposed || videoFrame == null || videoFrame.getBuffer() == null) {
                logI("SurfaceTextureEglRenderHelper onFrame(), disposed" + this.disposed);
                if (videoFrame == null || videoFrame.getBuffer() == null) {
                    logI("null frame");
                    return;
                }
                return;
            }
            if (this.surfaceTextureWidth != videoFrame.getBuffer().getWidth() || this.surfaceTextureHeight != videoFrame.getBuffer().getHeight()) {
                this.surfaceTextureWidth = videoFrame.getBuffer().getWidth();
                int height = videoFrame.getBuffer().getHeight();
                this.surfaceTextureHeight = height;
                SurfaceTexture surfaceTexture = this.renderSurfaceTexture;
                if (surfaceTexture != null && (i = this.surfaceTextureWidth) > 0 && height > 0) {
                    surfaceTexture.setDefaultBufferSize(i, height);
                }
            }
            super.onFrame(videoFrame);
        }
    }

    public SurfaceEglRendererHelper(long j, View view) {
        this.eglRenderer = null;
        this.nativeVideoRendererAndroid = j;
        this.view = view;
        String resourceName = getResourceName(view);
        this.resourceName = resourceName;
        this.eglRenderer = new SurfaceEglRenderer(resourceName);
        this.handler = new Handler(Looper.getMainLooper());
        this.disposed = false;
        this.viewWidth = view.getWidth();
        this.viewHeight = view.getHeight();
        view.addOnLayoutChangeListener(this);
        registerDisplayListener();
    }

    public SurfaceEglRendererHelper(long j, SurfaceTexture surfaceTexture) {
        this.eglRenderer = null;
        this.nativeVideoRendererAndroid = j;
        String string = toString();
        this.resourceName = string;
        this.view = null;
        this.eglRenderer = new SurfaceEglRenderer(string);
        this.handler = new Handler(Looper.getMainLooper());
        this.disposed = false;
    }

    protected boolean initImpl(EglBase.Context context, RenderConfig renderConfig) {
        this.sharedContext = context;
        this.renderConfig.setMirror(renderConfig.isMirror());
        this.renderConfig.enableAlphaMask(renderConfig.isEnableAlphaMask());
        logI("init() [mirror: " + renderConfig.isMirror() + ", renderMode: " + renderConfig.getRenderMode() + "] , transfer: " + this.transfer + "]");
        this.eglRenderer.enableAlphaMask(renderConfig.isEnableAlphaMask());
        this.eglRenderer.init(context, this, this.transfer, new GlRectDrawer(), renderConfig.isUseVsync());
        this.eglRenderer.setMirror(renderConfig.isMirror());
        if (renderConfig.getRect() != null) {
            this.eglRenderer.updateCropArea(renderConfig.getRect());
        }
        setRenderMode(renderConfig.getRenderMode());
        postOrRun(new Runnable() { // from class: io.agora.rtc2.internal.SurfaceEglRendererHelper.1
            @Override // java.lang.Runnable
            public void run() {
                Logging.i(SurfaceEglRendererHelper.TAG, "run check Surface.");
                SurfaceEglRendererHelper.this.checkAndSetExistSurface();
            }
        });
        this.isInitialized = true;
        return true;
    }

    public final boolean init(EglBase.Context context, boolean z, int i, boolean z2, boolean z3) {
        try {
            this.renderConfig.setRenderMode(i);
            this.renderConfig.setMirror(z);
            this.renderConfig.setUseVsync(z2);
            this.renderConfig.enableAlphaMask(z3);
            this.transfer = 0;
            this.mIs10bitLumaBitDepth = false;
            return initImpl(context, this.renderConfig);
        } catch (Throwable th) {
            Logging.w(TAG, " Failed to init eglRender", th);
            return false;
        }
    }

    public final boolean isInitialized() {
        return this.isInitialized;
    }

    @Override // android.view.View.OnLayoutChangeListener
    public void onLayoutChange(View view, int i, int i2, int i3, int i4, int i5, int i6, int i7, int i8) {
        if (view != this.view) {
            return;
        }
        int width = view.getWidth();
        int height = view.getHeight();
        if (this.viewWidth == width && this.viewHeight == height) {
            return;
        }
        logI("onLayoutChange()");
        this.viewWidth = width;
        this.viewHeight = height;
        updateRenderSettings();
        synchronized (this.nativeLock) {
            long j = this.nativeVideoRendererAndroid;
            if (j != 0) {
                nativeNotifyRequestLastFrame(j);
            }
        }
    }

    public void dispose() {
        if (this.view != null) {
            logI("removeOnLayoutChangeListener()");
            this.view.removeOnLayoutChangeListener(this);
        }
        unregisterDisplayListener();
        this.isInitialized = false;
    }

    public void destroyNativeInstance() {
        synchronized (this.nativeLock) {
            this.nativeVideoRendererAndroid = 0L;
        }
    }

    public void setMirror(boolean z) {
        logI("setMirror() [mirror: " + z + "]");
        if (this.disposed) {
            return;
        }
        this.renderConfig.setMirror(z);
        this.eglRenderer.setMirror(z);
    }

    public void updateCropArea(int i, int i2, int i3, int i4) {
        Rect rect = new Rect(i, i2, i3, i4);
        logI("updateCropArea() [rect: " + rect.toString() + "]");
        if (this.disposed) {
            return;
        }
        this.renderConfig.setRect(rect);
        this.eglRenderer.updateCropArea(rect);
    }

    public void setBackgroundColor(int i) {
        logI("setBackgroudColor() [colr: " + i + "]");
        if (this.disposed) {
            return;
        }
        this.eglRenderer.setBackgroundColor(i);
    }

    public void setRenderMode(int i) {
        logI("setRenderMode() [renderMode: " + i + "]");
        if (this.disposed) {
            return;
        }
        this.renderConfig.setRenderMode(i);
        updateRenderSettings();
    }

    public void resetFirstFrameFlag() {
        logI("resetFirstFrameFlag");
        if (this.disposed) {
            return;
        }
        this.eglRenderer.resetFirstFrameFlag();
    }

    public int getFrameDrawn() {
        return this.eglRenderer.getFrameDrawn();
    }

    @Override // io.agora.base.internal.video.VideoSink
    public void onFrame(VideoFrame videoFrame) {
        if (this.disposed) {
            return;
        }
        int transfer = (videoFrame.getColorSpace() == null || videoFrame.getColorSpace().getTransfer() == null) ? 0 : videoFrame.getColorSpace().getTransfer().getTransfer();
        VideoFrame.Buffer buffer = videoFrame.getBuffer();
        boolean z = buffer instanceof VideoFrame.TextureBuffer;
        boolean zIs10BitLumaDepth = HdrUtil.is10BitLumaDepth(transfer);
        boolean z2 = zIs10BitLumaDepth != this.mIs10bitLumaBitDepth;
        if (z) {
            EglBase.Context eglBaseContext = ((VideoFrame.TextureBuffer) buffer).getEglBaseContext();
            if (!objectsEquals(this.sharedContext, eglBaseContext) || z2) {
                if (z2) {
                    this.transfer = transfer;
                    this.mIs10bitLumaBitDepth = zIs10BitLumaDepth;
                    logI("onFrame() texture, reInit transfer: " + this.transfer + " buffer transfer: " + transfer);
                }
                reInit(eglBaseContext);
            }
        } else if (z2) {
            this.transfer = transfer;
            this.mIs10bitLumaBitDepth = zIs10BitLumaDepth;
            logI("onFrame() yuv, reInit transfer: " + this.transfer + " buffer transfer: " + transfer);
            reInit(this.sharedContext);
        }
        synchronized (this.eglRenderLock) {
            if (this.disposed) {
                return;
            }
            this.eglRenderer.onFrame(videoFrame);
            if (this.transfer == -1) {
                this.transfer = transfer;
            }
        }
    }

    private String getResourceName(View view) {
        try {
            return view.getContext().getResources().getResourceEntryName(view.getId());
        } catch (Exception unused) {
            return "" + Math.abs(new Random().nextInt());
        }
    }

    @Override // io.agora.base.internal.video.RendererCommon.RendererEvents
    public void onFirstFrameRendered(int i, int i2, int i3) {
        logI("onFirstFrameRendered videoWidth:" + i + " videoHeight:" + i2 + " rotation:" + i3);
        synchronized (this.nativeLock) {
            long j = this.nativeVideoRendererAndroid;
            if (j != 0) {
                nativeNotifyFirstVideoFrame(j, i, i2, i3);
            }
        }
    }

    @Override // io.agora.base.internal.video.RendererCommon.RendererEvents
    public void onFrameDrawn(long j, long j2) {
        synchronized (this.nativeLock) {
            long j3 = this.nativeVideoRendererAndroid;
            if (j3 != 0) {
                nativeNofityFrameDrawn(j3, j, j2);
            }
        }
    }

    @Override // io.agora.base.internal.video.RendererCommon.RendererEvents
    public void onFrameDropped() {
        synchronized (this.nativeLock) {
            long j = this.nativeVideoRendererAndroid;
            if (j != 0) {
                nativeNofityFrameDropped(j);
            }
        }
    }

    private int getViewWidth() {
        if (this.viewWidth == 0) {
            this.viewWidth = this.view.getWidth();
        }
        return this.viewWidth;
    }

    private int getViewHeight() {
        if (this.viewHeight == 0) {
            this.viewHeight = this.view.getHeight();
        }
        return this.viewHeight;
    }

    protected void updateRenderSettings() {
        logI("updateRenderSettings()");
        synchronized (this.eglRenderLock) {
            if (this.disposed) {
                return;
            }
            int viewWidth = getViewWidth();
            int viewHeight = getViewHeight();
            logI("updateRenderSettings. Layout size: " + viewWidth + "x" + viewHeight);
            this.eglRenderer.setViewSize(viewWidth, viewHeight);
            this.eglRenderer.setRenderMode(this.renderConfig.getRenderMode());
        }
    }

    private void registerDisplayListener() {
        logI("registerDisplayListener");
        if ((ContextUtils.getApplicationContext() != null ? (WindowManager) ContextUtils.getApplicationContext().getSystemService("window") : null) != null && ContextUtils.getApplicationContext() != null) {
            this.displayListener = maybeBuildDefaultDisplayListenerV17(ContextUtils.getApplicationContext());
        } else {
            this.displayListener = null;
        }
        if (this.displayListener != null) {
            this.displayListener.register();
        }
    }

    private void unregisterDisplayListener() {
        if (this.displayListener != null) {
            logI("unregisterDisplayListener()");
            this.displayListener.unregister();
        }
    }

    private DefaultDisplayListener maybeBuildDefaultDisplayListenerV17(Context context) {
        DisplayManager displayManager;
        if (ContextUtils.getApplicationContext() == null || (displayManager = (DisplayManager) ContextUtils.getApplicationContext().getSystemService("display")) == null) {
            return null;
        }
        return new DefaultDisplayListener(displayManager);
    }

    /* JADX INFO: Access modifiers changed from: private */
    public void updateDefaultDisplayRefreshRateParams() {
        if (ContextUtils.getApplicationContext() == null) {
            this.vsyncDurationNs = 0L;
            return;
        }
        WindowManager windowManager = (WindowManager) ContextUtils.getApplicationContext().getSystemService("window");
        if (windowManager != null) {
            Display defaultDisplay = windowManager.getDefaultDisplay();
            if (defaultDisplay != null) {
                double refreshRate = defaultDisplay.getRefreshRate();
                if (refreshRate == 0.0d) {
                    refreshRate = 60.0d;
                }
                this.vsyncDurationNs = (long) (1.0E9d / refreshRate);
            } else {
                logI("Unable to query display refresh rate, set to default 60 fps");
                this.vsyncDurationNs = 16666666L;
            }
            SurfaceEglRenderer surfaceEglRenderer = this.eglRenderer;
            if (surfaceEglRenderer != null) {
                surfaceEglRenderer.updateVsyncDuration(this.vsyncDurationNs);
            }
        }
    }

    private class RenderConfig {
        private volatile boolean enableAlphaMask;
        private volatile boolean mirror;
        private volatile Rect rect;
        private volatile int renderMode;
        private volatile boolean useVsync;

        public RenderConfig() {
            this.mirror = true;
            this.renderMode = 2;
            this.useVsync = false;
            this.enableAlphaMask = false;
        }

        public RenderConfig(boolean z, int i, boolean z2) {
            this.mirror = z;
            this.renderMode = i;
            this.useVsync = z2;
        }

        public RenderConfig(boolean z, int i, boolean z2, Rect rect) {
            this.mirror = z;
            this.renderMode = i;
            this.useVsync = z2;
            this.rect = rect;
        }

        public boolean isMirror() {
            return this.mirror;
        }

        public void setMirror(boolean z) {
            this.mirror = z;
        }

        public int getRenderMode() {
            return this.renderMode;
        }

        public void setRenderMode(int i) {
            this.renderMode = i;
        }

        public boolean isUseVsync() {
            return this.useVsync;
        }

        public void setUseVsync(boolean z) {
            this.useVsync = z;
        }

        public Rect getRect() {
            return this.rect;
        }

        public void setRect(Rect rect) {
            this.rect = rect;
        }

        public boolean isEnableAlphaMask() {
            return this.enableAlphaMask;
        }

        public void enableAlphaMask(boolean z) {
            this.enableAlphaMask = z;
        }
    }

    private final class DefaultDisplayListener implements DisplayManager.DisplayListener {
        private final DisplayManager displayManager;

        @Override // android.hardware.display.DisplayManager.DisplayListener
        public void onDisplayAdded(int i) {
        }

        @Override // android.hardware.display.DisplayManager.DisplayListener
        public void onDisplayRemoved(int i) {
        }

        public DefaultDisplayListener(DisplayManager displayManager) {
            this.displayManager = displayManager;
        }

        public void register() {
            this.displayManager.registerDisplayListener(this, SurfaceEglRendererHelper.this.handler);
        }

        public void unregister() {
            this.displayManager.unregisterDisplayListener(this);
        }

        @Override // android.hardware.display.DisplayManager.DisplayListener
        public void onDisplayChanged(int i) {
            if (i == 0) {
                SurfaceEglRendererHelper.this.updateDefaultDisplayRefreshRateParams();
            }
        }
    }

    private void postOrRun(Runnable runnable) {
        if (Thread.currentThread() == this.handler.getLooper().getThread()) {
            runnable.run();
        } else {
            this.handler.post(runnable);
        }
    }

    protected void logD(String str) {
        Logging.d(TAG, this.resourceName + ": " + str);
    }

    protected void logI(String str) {
        Logging.i(TAG, this.resourceName + ": " + str);
    }

    protected void logE(String str) {
        Logging.e(TAG, this.resourceName + ": " + str);
    }

    private static boolean objectsEquals(Object obj, Object obj2) {
        return obj == obj2 || (obj != null && obj.equals(obj2));
    }
}
