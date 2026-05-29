package io.rong.common.mp4compose.composer;

import android.content.Context;
import android.media.MediaCodec;
import android.media.MediaMetadataRetriever;
import android.net.Uri;
import android.opengl.EGL14;
import android.opengl.EGLContext;
import android.util.Size;
import io.rong.common.mp4compose.FillMode;
import io.rong.common.mp4compose.FillModeCustomItem;
import io.rong.common.mp4compose.Rotation;
import io.rong.common.mp4compose.VideoFormatMimeType;
import io.rong.common.mp4compose.composer.Mp4ComposerEngine;
import io.rong.common.mp4compose.filter.GlFilter;
import io.rong.common.mp4compose.logger.AndroidLogger;
import io.rong.common.mp4compose.logger.Logger;
import io.rong.common.mp4compose.source.DataSource;
import io.rong.common.mp4compose.source.UriDataSource;
import java.io.FileDescriptor;
import java.util.concurrent.ExecutorService;
import java.util.concurrent.Executors;

/* loaded from: classes2.dex */
public class Mp4Composer {
    private static final String TAG = "Mp4Composer";
    private int bitrate;
    private FileDescriptor destFileDescriptor;
    private final String destPath;
    private Mp4ComposerEngine engine;
    private ExecutorService executorService;
    private FillMode fillMode;
    private FillModeCustomItem fillModeCustomItem;
    private GlFilter filter;
    private boolean flipHorizontal;
    private boolean flipVertical;
    private boolean isPitchChanged;
    private Listener listener;
    private Logger logger;
    private boolean mute;
    private Size outputResolution;
    private Rotation rotation;
    private EGLContext shareContext;
    private final DataSource srcDataSource;
    private float timeScale;
    private long trimEndMs;
    private long trimStartMs;
    private VideoFormatMimeType videoFormatMimeType;

    public interface Listener {
        void onCanceled();

        void onCompleted();

        void onCurrentWrittenVideoTime(long timeUs);

        void onFailed(Exception exception);

        void onProgress(double progress);
    }

    public Mp4Composer(final Uri srcUri, final String destPath, final Context context) {
        this(srcUri, destPath, context, new AndroidLogger());
    }

    public Mp4Composer(final Uri srcUri, final String destPath, final Context context, final Logger logger) {
        this.bitrate = -1;
        this.mute = false;
        this.rotation = Rotation.NORMAL;
        this.fillMode = FillMode.PRESERVE_ASPECT_FIT;
        this.timeScale = 1.0f;
        this.isPitchChanged = false;
        this.flipVertical = false;
        this.flipHorizontal = false;
        this.trimStartMs = 0L;
        this.trimEndMs = -1L;
        this.videoFormatMimeType = VideoFormatMimeType.AUTO;
        this.logger = logger;
        this.srcDataSource = new UriDataSource(srcUri, context);
        this.destPath = destPath;
    }

    public Mp4Composer filter(GlFilter filter) {
        this.filter = filter;
        return this;
    }

    public Mp4Composer size(int width, int height) {
        this.outputResolution = new Size(width, height);
        return this;
    }

    public Mp4Composer videoBitrate(int bitrate) {
        this.bitrate = bitrate;
        return this;
    }

    public Mp4Composer mute(boolean mute) {
        this.mute = mute;
        return this;
    }

    public Mp4Composer flipVertical(boolean flipVertical) {
        this.flipVertical = flipVertical;
        return this;
    }

    public Mp4Composer flipHorizontal(boolean flipHorizontal) {
        this.flipHorizontal = flipHorizontal;
        return this;
    }

    public Mp4Composer rotation(Rotation rotation) {
        this.rotation = rotation;
        return this;
    }

    public Mp4Composer fillMode(FillMode fillMode) {
        this.fillMode = fillMode;
        return this;
    }

    public Mp4Composer customFillMode(FillModeCustomItem fillModeCustomItem) {
        this.fillModeCustomItem = fillModeCustomItem;
        this.fillMode = FillMode.CUSTOM;
        return this;
    }

    public Mp4Composer listener(Listener listener) {
        this.listener = listener;
        return this;
    }

    public Mp4Composer timeScale(final float timeScale) {
        this.timeScale = timeScale;
        return this;
    }

    public Mp4Composer changePitch(final boolean isPitchChanged) {
        this.isPitchChanged = isPitchChanged;
        return this;
    }

    public Mp4Composer videoFormatMimeType(VideoFormatMimeType videoFormatMimeType) {
        this.videoFormatMimeType = videoFormatMimeType;
        return this;
    }

    public Mp4Composer logger(final Logger logger) {
        this.logger = logger;
        return this;
    }

    public Mp4Composer trim(final long trimStartMs, final long trimEndMs) {
        this.trimStartMs = trimStartMs;
        this.trimEndMs = trimEndMs;
        return this;
    }

    public Mp4Composer shareContext(EGLContext shareContext) {
        this.shareContext = shareContext;
        return this;
    }

    private ExecutorService getExecutorService() {
        if (this.executorService == null) {
            this.executorService = Executors.newSingleThreadExecutor();
        }
        return this.executorService;
    }

    public void startCurrentThread() throws Throwable {
        if (this.engine != null) {
            return;
        }
        if (this.logger == null) {
            this.logger = new AndroidLogger();
        }
        Mp4ComposerEngine mp4ComposerEngine = new Mp4ComposerEngine(this.logger);
        this.engine = mp4ComposerEngine;
        mp4ComposerEngine.setProgressCallback(new Mp4ComposerEngine.ProgressCallback() { // from class: io.rong.common.mp4compose.composer.Mp4Composer.1
            @Override // io.rong.common.mp4compose.composer.Mp4ComposerEngine.ProgressCallback
            public void onProgress(final double progress) {
                if (Mp4Composer.this.listener != null) {
                    Mp4Composer.this.listener.onProgress(progress);
                }
            }

            @Override // io.rong.common.mp4compose.composer.Mp4ComposerEngine.ProgressCallback
            public void onCurrentWrittenVideoTime(long timeUs) {
                if (Mp4Composer.this.listener != null) {
                    Mp4Composer.this.listener.onCurrentWrittenVideoTime(timeUs);
                }
            }
        });
        Integer videoRotation = getVideoRotation(this.srcDataSource);
        Size videoResolution = getVideoResolution(this.srcDataSource);
        if (videoResolution == null || videoRotation == null) {
            notifyListenerOfFailureAndShutdown(new UnsupportedOperationException("File type unsupported, path: " + this.srcDataSource));
            return;
        }
        if (this.filter == null) {
            this.filter = new GlFilter();
        }
        if (this.fillMode == null) {
            this.fillMode = FillMode.PRESERVE_ASPECT_FIT;
        }
        if (this.fillMode == FillMode.CUSTOM && this.fillModeCustomItem == null) {
            notifyListenerOfFailureAndShutdown(new IllegalAccessException("FillMode.CUSTOM must need fillModeCustomItem."));
            return;
        }
        if (this.fillModeCustomItem != null) {
            this.fillMode = FillMode.CUSTOM;
        }
        if (this.outputResolution == null) {
            if (this.fillMode == FillMode.CUSTOM) {
                this.outputResolution = videoResolution;
            } else {
                Rotation rotationFromInt = Rotation.fromInt(this.rotation.getRotation() + videoRotation.intValue());
                if (rotationFromInt == Rotation.ROTATION_90 || rotationFromInt == Rotation.ROTATION_270) {
                    this.outputResolution = new Size(videoResolution.getHeight(), videoResolution.getWidth());
                } else {
                    this.outputResolution = videoResolution;
                }
            }
        }
        float f = this.timeScale;
        if (f < 0.125f) {
            this.timeScale = 0.125f;
        } else if (f > 8.0f) {
            this.timeScale = 8.0f;
        }
        if (this.shareContext == null) {
            this.shareContext = EGL14.EGL_NO_CONTEXT;
        }
        Logger logger = this.logger;
        String str = TAG;
        logger.debug(str, "rotation = " + (this.rotation.getRotation() + videoRotation.intValue()));
        this.logger.debug(str, "rotation = " + Rotation.fromInt(this.rotation.getRotation() + videoRotation.intValue()));
        this.logger.debug(str, "inputResolution width = " + videoResolution.getWidth() + " height = " + videoResolution.getHeight());
        this.logger.debug(str, "outputResolution width = " + this.outputResolution.getWidth() + " height = " + this.outputResolution.getHeight());
        this.logger.debug(str, "fillMode = " + this.fillMode);
        try {
            if (this.bitrate < 0) {
                this.bitrate = calcBitRate(this.outputResolution.getWidth(), this.outputResolution.getHeight());
            }
            this.engine.compose(this.srcDataSource, this.destPath, this.destFileDescriptor, this.outputResolution, this.filter, this.bitrate, this.mute, Rotation.fromInt(this.rotation.getRotation() + videoRotation.intValue()), videoResolution, this.fillMode, this.fillModeCustomItem, this.timeScale, this.isPitchChanged, this.flipVertical, this.flipHorizontal, this.trimStartMs, this.trimEndMs, this.videoFormatMimeType, this.shareContext);
            if (this.listener != null) {
                if (this.engine.isCanceled()) {
                    this.listener.onCanceled();
                } else {
                    this.listener.onCompleted();
                }
            }
            this.engine = null;
        } catch (Exception e) {
            if (e instanceof MediaCodec.CodecException) {
                this.logger.error(TAG, "This devicel cannot codec with that setting. Check width, height, bitrate and video format.", e);
                notifyListenerOfFailureAndShutdown(e);
            } else {
                this.logger.error(TAG, "Unable to compose the engine", e);
                notifyListenerOfFailureAndShutdown(e);
            }
        }
    }

    public Mp4Composer start() {
        if (this.engine != null) {
            return this;
        }
        getExecutorService().execute(new Runnable() { // from class: io.rong.common.mp4compose.composer.Mp4Composer.2
            @Override // java.lang.Runnable
            public void run() throws Throwable {
                if (Mp4Composer.this.logger == null) {
                    Mp4Composer.this.logger = new AndroidLogger();
                }
                Mp4Composer.this.engine = new Mp4ComposerEngine(Mp4Composer.this.logger);
                Mp4Composer.this.engine.setProgressCallback(new Mp4ComposerEngine.ProgressCallback() { // from class: io.rong.common.mp4compose.composer.Mp4Composer.2.1
                    @Override // io.rong.common.mp4compose.composer.Mp4ComposerEngine.ProgressCallback
                    public void onProgress(final double progress) {
                        if (Mp4Composer.this.listener != null) {
                            Mp4Composer.this.listener.onProgress(progress);
                        }
                    }

                    @Override // io.rong.common.mp4compose.composer.Mp4ComposerEngine.ProgressCallback
                    public void onCurrentWrittenVideoTime(long timeUs) {
                        if (Mp4Composer.this.listener != null) {
                            Mp4Composer.this.listener.onCurrentWrittenVideoTime(timeUs);
                        }
                    }
                });
                Mp4Composer mp4Composer = Mp4Composer.this;
                Integer videoRotation = mp4Composer.getVideoRotation(mp4Composer.srcDataSource);
                Mp4Composer mp4Composer2 = Mp4Composer.this;
                Size videoResolution = mp4Composer2.getVideoResolution(mp4Composer2.srcDataSource);
                if (videoResolution == null || videoRotation == null) {
                    Mp4Composer.this.notifyListenerOfFailureAndShutdown(new UnsupportedOperationException("File type unsupported, path: " + Mp4Composer.this.srcDataSource));
                    return;
                }
                if (Mp4Composer.this.filter == null) {
                    Mp4Composer.this.filter = new GlFilter();
                }
                if (Mp4Composer.this.fillMode == null) {
                    Mp4Composer.this.fillMode = FillMode.PRESERVE_ASPECT_FIT;
                }
                if (Mp4Composer.this.fillMode != FillMode.CUSTOM || Mp4Composer.this.fillModeCustomItem != null) {
                    if (Mp4Composer.this.fillModeCustomItem != null) {
                        Mp4Composer.this.fillMode = FillMode.CUSTOM;
                    }
                    if (Mp4Composer.this.outputResolution == null) {
                        if (Mp4Composer.this.fillMode == FillMode.CUSTOM) {
                            Mp4Composer.this.outputResolution = videoResolution;
                        } else {
                            Rotation rotationFromInt = Rotation.fromInt(Mp4Composer.this.rotation.getRotation() + videoRotation.intValue());
                            if (rotationFromInt != Rotation.ROTATION_90 && rotationFromInt != Rotation.ROTATION_270) {
                                Mp4Composer.this.outputResolution = videoResolution;
                            } else {
                                Mp4Composer.this.outputResolution = new Size(videoResolution.getHeight(), videoResolution.getWidth());
                            }
                        }
                    }
                    if (Mp4Composer.this.timeScale < 0.125f) {
                        Mp4Composer.this.timeScale = 0.125f;
                    } else if (Mp4Composer.this.timeScale > 8.0f) {
                        Mp4Composer.this.timeScale = 8.0f;
                    }
                    if (Mp4Composer.this.shareContext == null) {
                        Mp4Composer.this.shareContext = EGL14.EGL_NO_CONTEXT;
                    }
                    Mp4Composer.this.logger.debug(Mp4Composer.TAG, "rotation = " + (Mp4Composer.this.rotation.getRotation() + videoRotation.intValue()));
                    Mp4Composer.this.logger.debug(Mp4Composer.TAG, "rotation = " + Rotation.fromInt(Mp4Composer.this.rotation.getRotation() + videoRotation.intValue()));
                    Mp4Composer.this.logger.debug(Mp4Composer.TAG, "inputResolution width = " + videoResolution.getWidth() + " height = " + videoResolution.getHeight());
                    Mp4Composer.this.logger.debug(Mp4Composer.TAG, "outputResolution width = " + Mp4Composer.this.outputResolution.getWidth() + " height = " + Mp4Composer.this.outputResolution.getHeight());
                    Mp4Composer.this.logger.debug(Mp4Composer.TAG, "fillMode = " + Mp4Composer.this.fillMode);
                    try {
                        if (Mp4Composer.this.bitrate < 0) {
                            Mp4Composer mp4Composer3 = Mp4Composer.this;
                            mp4Composer3.bitrate = mp4Composer3.calcBitRate(mp4Composer3.outputResolution.getWidth(), Mp4Composer.this.outputResolution.getHeight());
                        }
                        Mp4Composer.this.engine.compose(Mp4Composer.this.srcDataSource, Mp4Composer.this.destPath, Mp4Composer.this.destFileDescriptor, Mp4Composer.this.outputResolution, Mp4Composer.this.filter, Mp4Composer.this.bitrate, Mp4Composer.this.mute, Rotation.fromInt(Mp4Composer.this.rotation.getRotation() + videoRotation.intValue()), videoResolution, Mp4Composer.this.fillMode, Mp4Composer.this.fillModeCustomItem, Mp4Composer.this.timeScale, Mp4Composer.this.isPitchChanged, Mp4Composer.this.flipVertical, Mp4Composer.this.flipHorizontal, Mp4Composer.this.trimStartMs, Mp4Composer.this.trimEndMs, Mp4Composer.this.videoFormatMimeType, Mp4Composer.this.shareContext);
                        if (Mp4Composer.this.listener != null) {
                            if (Mp4Composer.this.engine.isCanceled()) {
                                Mp4Composer.this.listener.onCanceled();
                            } else {
                                Mp4Composer.this.listener.onCompleted();
                            }
                        }
                        Mp4Composer.this.executorService.shutdown();
                        Mp4Composer.this.engine = null;
                        return;
                    } catch (Exception e) {
                        if (!(e instanceof MediaCodec.CodecException)) {
                            Mp4Composer.this.logger.error(Mp4Composer.TAG, "Unable to compose the engine", e);
                            Mp4Composer.this.notifyListenerOfFailureAndShutdown(e);
                            return;
                        } else {
                            Mp4Composer.this.logger.error(Mp4Composer.TAG, "This devicel cannot codec with that setting. Check width, height, bitrate and video format.", e);
                            Mp4Composer.this.notifyListenerOfFailureAndShutdown(e);
                            return;
                        }
                    }
                }
                Mp4Composer.this.notifyListenerOfFailureAndShutdown(new IllegalAccessException("FillMode.CUSTOM must need fillModeCustomItem."));
            }
        });
        return this;
    }

    /* JADX INFO: Access modifiers changed from: private */
    public void notifyListenerOfFailureAndShutdown(final Exception failure) {
        Listener listener = this.listener;
        if (listener != null) {
            listener.onFailed(failure);
        }
        ExecutorService executorService = this.executorService;
        if (executorService != null) {
            executorService.shutdown();
        }
    }

    public void cancel() {
        Mp4ComposerEngine mp4ComposerEngine = this.engine;
        if (mp4ComposerEngine != null) {
            mp4ComposerEngine.cancel();
        }
    }

    /* JADX INFO: Access modifiers changed from: private */
    public Integer getVideoRotation(DataSource dataSource) throws Throwable {
        MediaMetadataRetriever mediaMetadataRetriever;
        MediaMetadataRetriever mediaMetadataRetriever2 = null;
        try {
            try {
                mediaMetadataRetriever = new MediaMetadataRetriever();
            } catch (Throwable th) {
                th = th;
            }
        } catch (IllegalArgumentException e) {
            e = e;
        } catch (RuntimeException e2) {
            e = e2;
        } catch (Exception e3) {
            e = e3;
        }
        try {
            dataSource.setMediaMetadataRetrieverDataSource(mediaMetadataRetriever);
            String strExtractMetadata = mediaMetadataRetriever.extractMetadata(24);
            if (strExtractMetadata == null) {
                try {
                    mediaMetadataRetriever.release();
                } catch (Exception e4) {
                    this.logger.error(TAG, "Failed to release mediaMetadataRetriever.", e4);
                }
                return null;
            }
            Integer numValueOf = Integer.valueOf(strExtractMetadata);
            try {
                mediaMetadataRetriever.release();
            } catch (Exception e5) {
                this.logger.error(TAG, "Failed to release mediaMetadataRetriever.", e5);
            }
            return numValueOf;
        } catch (IllegalArgumentException e6) {
            e = e6;
            mediaMetadataRetriever2 = mediaMetadataRetriever;
            this.logger.error("MediaMetadataRetriever", "getVideoRotation IllegalArgumentException", e);
            if (mediaMetadataRetriever2 != null) {
                try {
                    mediaMetadataRetriever2.release();
                } catch (Exception e7) {
                    this.logger.error(TAG, "Failed to release mediaMetadataRetriever.", e7);
                }
            }
            return 0;
        } catch (RuntimeException e8) {
            e = e8;
            mediaMetadataRetriever2 = mediaMetadataRetriever;
            this.logger.error("MediaMetadataRetriever", "getVideoRotation RuntimeException", e);
            if (mediaMetadataRetriever2 != null) {
                try {
                    mediaMetadataRetriever2.release();
                } catch (Exception e9) {
                    this.logger.error(TAG, "Failed to release mediaMetadataRetriever.", e9);
                }
            }
            return 0;
        } catch (Exception e10) {
            e = e10;
            mediaMetadataRetriever2 = mediaMetadataRetriever;
            this.logger.error("MediaMetadataRetriever", "getVideoRotation Exception", e);
            if (mediaMetadataRetriever2 != null) {
                try {
                    mediaMetadataRetriever2.release();
                } catch (Exception e11) {
                    this.logger.error(TAG, "Failed to release mediaMetadataRetriever.", e11);
                }
            }
            return 0;
        } catch (Throwable th2) {
            th = th2;
            mediaMetadataRetriever2 = mediaMetadataRetriever;
            if (mediaMetadataRetriever2 != null) {
                try {
                    mediaMetadataRetriever2.release();
                } catch (Exception e12) {
                    this.logger.error(TAG, "Failed to release mediaMetadataRetriever.", e12);
                }
            }
            throw th;
        }
    }

    /* JADX INFO: Access modifiers changed from: private */
    public int calcBitRate(int width, int height) {
        int i = (int) (width * 7.5d * height);
        this.logger.debug(TAG, "bitrate=" + i);
        return i;
    }

    /* JADX INFO: Access modifiers changed from: private */
    /* JADX WARN: Not initialized variable reg: 3, insn: 0x0096: MOVE (r2 I:??[OBJECT, ARRAY]) = (r3 I:??[OBJECT, ARRAY]), block:B:55:0x0096 */
    /* JADX WARN: Removed duplicated region for block: B:68:0x0099 A[EXC_TOP_SPLITTER, SYNTHETIC] */
    /*
        Code decompiled incorrectly, please refer to instructions dump.
    */
    public Size getVideoResolution(DataSource dataSource) throws Throwable {
        MediaMetadataRetriever mediaMetadataRetriever;
        MediaMetadataRetriever mediaMetadataRetriever2;
        MediaMetadataRetriever mediaMetadataRetriever3 = null;
        try {
            try {
                mediaMetadataRetriever = new MediaMetadataRetriever();
                try {
                    dataSource.setMediaMetadataRetrieverDataSource(mediaMetadataRetriever);
                    String strExtractMetadata = mediaMetadataRetriever.extractMetadata(18);
                    String strExtractMetadata2 = mediaMetadataRetriever.extractMetadata(19);
                    if (strExtractMetadata != null && strExtractMetadata2 != null) {
                        Size size = new Size(Integer.parseInt(strExtractMetadata), Integer.parseInt(strExtractMetadata2));
                        try {
                            mediaMetadataRetriever.release();
                        } catch (Exception e) {
                            this.logger.error(TAG, "Failed to release mediaMetadataRetriever.", e);
                        }
                        return size;
                    }
                    try {
                        mediaMetadataRetriever.release();
                    } catch (Exception e2) {
                        this.logger.error(TAG, "Failed to release mediaMetadataRetriever.", e2);
                    }
                    return null;
                } catch (IllegalArgumentException e3) {
                    e = e3;
                    this.logger.error("MediaMetadataRetriever", "getVideoResolution IllegalArgumentException", e);
                    if (mediaMetadataRetriever != null) {
                        try {
                            mediaMetadataRetriever.release();
                        } catch (Exception e4) {
                            this.logger.error(TAG, "Failed to release mediaMetadataRetriever.", e4);
                        }
                    }
                    return null;
                } catch (RuntimeException e5) {
                    e = e5;
                    this.logger.error("MediaMetadataRetriever", "getVideoResolution RuntimeException", e);
                    if (mediaMetadataRetriever != null) {
                        try {
                            mediaMetadataRetriever.release();
                        } catch (Exception e6) {
                            this.logger.error(TAG, "Failed to release mediaMetadataRetriever.", e6);
                        }
                    }
                    return null;
                } catch (Exception e7) {
                    e = e7;
                    this.logger.error("MediaMetadataRetriever", "getVideoResolution Exception", e);
                    if (mediaMetadataRetriever != null) {
                        try {
                            mediaMetadataRetriever.release();
                        } catch (Exception e8) {
                            this.logger.error(TAG, "Failed to release mediaMetadataRetriever.", e8);
                        }
                    }
                    return null;
                }
            } catch (Throwable th) {
                th = th;
                mediaMetadataRetriever3 = mediaMetadataRetriever2;
                if (mediaMetadataRetriever3 != null) {
                    try {
                        mediaMetadataRetriever3.release();
                    } catch (Exception e9) {
                        this.logger.error(TAG, "Failed to release mediaMetadataRetriever.", e9);
                    }
                }
                throw th;
            }
        } catch (IllegalArgumentException e10) {
            e = e10;
            mediaMetadataRetriever = null;
        } catch (RuntimeException e11) {
            e = e11;
            mediaMetadataRetriever = null;
        } catch (Exception e12) {
            e = e12;
            mediaMetadataRetriever = null;
        } catch (Throwable th2) {
            th = th2;
            if (mediaMetadataRetriever3 != null) {
            }
            throw th;
        }
    }
}
