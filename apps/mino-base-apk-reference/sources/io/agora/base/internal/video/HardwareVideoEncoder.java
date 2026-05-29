package io.agora.base.internal.video;

import android.media.MediaCodec;
import android.media.MediaCodecInfo;
import android.media.MediaFormat;
import android.opengl.GLES20;
import android.os.Build;
import android.os.Bundle;
import android.os.Handler;
import android.os.HandlerThread;
import android.os.SystemClock;
import android.text.TextUtils;
import android.util.Range;
import android.view.Surface;
import androidx.media3.exoplayer.ExoPlayer;
import com.google.android.gms.common.Scopes;
import com.nirvana.tools.logger.cache.db.DBHelpTool;
import io.agora.base.VideoFrame;
import io.agora.base.internal.Logging;
import io.agora.base.internal.ThreadUtils;
import io.agora.base.internal.video.EglBase;
import io.agora.base.internal.video.EglBase10;
import io.agora.base.internal.video.EglBase14;
import io.agora.base.internal.video.EncodedImage;
import io.agora.base.internal.video.VideoEncoder;
import java.nio.ByteBuffer;
import java.util.Arrays;
import java.util.Map;
import java.util.Queue;
import java.util.concurrent.BlockingDeque;
import java.util.concurrent.Callable;
import java.util.concurrent.ConcurrentHashMap;
import java.util.concurrent.ConcurrentLinkedQueue;
import java.util.concurrent.LinkedBlockingDeque;
import java.util.concurrent.TimeUnit;
import java.util.concurrent.locks.Condition;
import java.util.concurrent.locks.ReentrantLock;
import org.json.JSONException;

/* loaded from: classes2.dex */
public class HardwareVideoEncoder implements VideoEncoder {
    private static final int DEFAULT_HEIGHT_ALIGNMENT = 4;
    private static final int DEFAULT_WIDTH_ALIGNMENT = 16;
    private static final int DEQUEUE_OUTPUT_BUFFER_TIMEOUT_US = 100000;
    private static final int DEQUEUE_OUTPUT_BUFFER_TIMEWAIT_US = 0;
    private static final int INT_INTERVAL_UPPER_LIMIT = 100;
    private static final int INT_SETTING_INTERVAL_VALUE = 10;
    private static final String KEY_AV_ENC_VIDEO_ADJUSTMENT_RESET = "av_enc_video_adjustment_reset";
    private static final String KEY_AV_ENC_VIDEO_ENABLE_DEQUEUE_TIMEWAIT = "av_enc_video_enable_dequeue_timewait";
    private static final String KEY_AV_ENC_VIDEO_FORCE_ALIGNMENT = "av_enc_video_force_alignment";
    private static final String KEY_AV_ENC_VIDEO_HEIGHT_ALIGNMENT = "av_enc_video_height_alignment";
    private static final String KEY_AV_ENC_VIDEO_WIDTH_ALIGNMENT = "av_enc_video_width_alignment";
    private static final String KEY_BITRATE_MODE = "bitrate-mode";
    private static final int MAX_ENCODER_Q_SIZE = 5;
    private static final int MAX_ENCODER_Q_WAIT_TIMEOUT_MS = 2000;
    private static final int MAX_ENCODE_TIME_MS = 2000;
    private static final int MAX_NO_INPUT_LIMIT = 5;
    private static final int MAX_VIDEO_FRAMERATE = 60;
    private static final int MEDIA_CODEC_RELEASE_TIMEOUT_MS = 5000;
    private static final int MIN_VIDEO_FRAMERATE = 2;
    private static final String TAG = "HardwareVideoEncoder";
    private static final int VIDEO_AVC_LEVEL_3_1 = 512;
    private static final int VIDEO_AVC_PROFILE_HIGH = 8;
    private static final int VIDEO_ControlQualityConstant = 0;
    private static final int VIDEO_ControlRateConstant = 2;
    private static final int VIDEO_ControlRateVariable = 1;
    private static final int VIDEO_HEVC_MAINLEVEL_31 = 256;
    private static final int VIDEO_HEVC_PROFILE_MAIN = 1;
    private static final boolean debug = false;
    private static final int kMaxVuiSpsIncrease = 64;
    private int adjustedBitrate;
    private int alignedHeight;
    private int alignedWidth;
    private boolean automaticResizeOn;
    private final BitrateAdjuster bitrateAdjuster;
    private int bitrateAdjustment;
    private int bitrateMode;
    private VideoEncoder.Callback callback;
    private MediaCodecWrapper codec;
    private final String codecName;
    private Map<Long, CodecSpecificInfo> codecSpecificInfoMap;
    private final VideoCodecType codecType;
    private Condition condition;
    private ByteBuffer configBuffer;
    private String customConfigJson;
    private boolean deliveredVideoFrame;
    private final Queue<TimeStamps> encodeTimeStamps;
    private VideoEncoder.EncoderStyle encoderStyle;
    private long firstEncoderQueueFullMs;
    private final long forcedKeyFrameNs;
    private int height;
    private int inputDropCount;
    private int keyFrameIntervalSec;
    private long lastKeyFrameNs;
    private long lastPresentationTimestampUs;
    private ReentrantLock lock;
    private int maxFramerate;
    private final MediaCodecWrapperFactory mediaCodecWrapperFactory;
    private Thread outputThread;
    private final Map<String, String> params;
    private Handler proxyThreadHandler;
    private volatile boolean running;
    private EglBase.Context sharedContext;
    private boolean shouldFallbackSoftware;
    private boolean shouldResetCodec;
    private boolean shouldUseBaseline;
    private volatile Exception shutdownException;
    private final int supportCodecs;
    private final Integer surfaceColorFormat;
    private EglBase textureEglBase;
    private Surface textureInputSurface;
    private boolean useSurfaceMode;
    private int width;
    private final Integer yuvColorFormat;
    private final YuvFormat yuvFormat;
    private static Map<String, Boolean> codecUnavailableMap = new ConcurrentHashMap();
    private static boolean mockEncoderQueueFull = false;
    private static final String[] H264_HW_EXCEPTION_MODELS = {"SAMSUNG-SGH-I337", "Nexus 7", "Nexus 4", "P6-C00", "HM 2A", "XT105", "XT109", "XT1060"};
    private static final String[] INTERVAL_HW_EXCEPTION_MODELS = {"vivo X21A", "MI 8", "MI 6", "MI 8 Lite", "Redmi Note 7"};
    private int maxSupportedWidth = 32768;
    private int maxSupportedHeight = 32768;
    private int minSupportedWidth = 2;
    private int minSupportedHeight = 2;
    private int maxSupportedBitrate = 0;
    private int minSupportedBitrate = 0;
    private int widthAlignment = 16;
    private int heightAlignment = 4;
    private boolean forceAlignment = true;
    private volatile boolean forceDequeueTimeWait = false;
    private String profileLevelId = "";
    private final GlRectDrawer textureDrawer = new GlRectDrawer();
    private final VideoFrameDrawer videoFrameDrawer = new VideoFrameDrawer();
    private final BlockingDeque<EncodedImage.Builder> outputBuilders = new LinkedBlockingDeque();

    @Override // io.agora.base.internal.video.VideoEncoder
    public long createNativeVideoEncoder() {
        return 0L;
    }

    @Override // io.agora.base.internal.video.VideoEncoder
    public String getImplementationName() {
        return "HWEncoder";
    }

    @Override // io.agora.base.internal.video.VideoEncoder
    public long getResetCoolDownTimeMs() {
        return 10000L;
    }

    @Override // io.agora.base.internal.video.VideoEncoder
    public boolean isHardwareEncoder() {
        return true;
    }

    static /* synthetic */ int access$1008(HardwareVideoEncoder hardwareVideoEncoder) {
        int i = hardwareVideoEncoder.inputDropCount;
        hardwareVideoEncoder.inputDropCount = i + 1;
        return i;
    }

    static /* synthetic */ long access$1604(HardwareVideoEncoder hardwareVideoEncoder) {
        long j = hardwareVideoEncoder.lastPresentationTimestampUs + 1;
        hardwareVideoEncoder.lastPresentationTimestampUs = j;
        return j;
    }

    private static class TimeStamps {
        private final long encodecStartTimeMs;
        private final long presentationTimeStampUs;

        public TimeStamps(long j, long j2) {
            this.encodecStartTimeMs = j;
            this.presentationTimeStampUs = j2;
        }
    }

    public static void setMockEncoderQueueFull(boolean z) {
        mockEncoderQueueFull = z;
    }

    public HardwareVideoEncoder(MediaCodecWrapperFactory mediaCodecWrapperFactory, String str, VideoCodecType videoCodecType, Integer num, Integer num2, Map<String, String> map, int i, int i2, int i3, BitrateAdjuster bitrateAdjuster, EglBase.Context context) {
        ReentrantLock reentrantLock = new ReentrantLock();
        this.lock = reentrantLock;
        this.condition = reentrantLock.newCondition();
        this.lastPresentationTimestampUs = 0L;
        this.encodeTimeStamps = new ConcurrentLinkedQueue();
        this.configBuffer = null;
        this.running = false;
        this.shutdownException = null;
        this.codecSpecificInfoMap = new ConcurrentHashMap();
        this.firstEncoderQueueFullMs = -1L;
        this.mediaCodecWrapperFactory = mediaCodecWrapperFactory;
        this.codecName = str;
        this.codecType = videoCodecType;
        this.surfaceColorFormat = num;
        this.yuvColorFormat = num2;
        this.yuvFormat = YuvFormat.valueOf(num2.intValue(), MediaCodecUtils.yuv420spPreferNV21(str));
        this.params = map;
        this.keyFrameIntervalSec = i;
        this.forcedKeyFrameNs = TimeUnit.MILLISECONDS.toNanos(i2);
        this.supportCodecs = i3;
        this.bitrateAdjuster = bitrateAdjuster;
        this.sharedContext = context;
    }

    @Override // io.agora.base.internal.video.VideoEncoder
    public VideoCodecStatus attachProxyThread() {
        if (this.proxyThreadHandler == null) {
            Logging.i(TAG, "attach encoder proxyThread");
            try {
                HandlerThread handlerThread = new HandlerThread("proxyThread-Encoder");
                handlerThread.start();
                this.proxyThreadHandler = new Handler(handlerThread.getLooper());
            } catch (Exception e) {
                Logging.w(TAG, "attach encoder proxyThread fail!, " + e.getMessage());
            }
        }
        return VideoCodecStatus.OK;
    }

    @Override // io.agora.base.internal.video.VideoEncoder
    public VideoCodecStatus initEncode(VideoEncoder.Settings settings, VideoEncoder.Callback callback) {
        if (this.running) {
            Logging.w(TAG, "already initialized!");
            return VideoCodecStatus.OK;
        }
        this.callback = callback;
        this.automaticResizeOn = settings.automaticResizeOn;
        this.width = settings.width;
        this.height = settings.height;
        this.alignedWidth = settings.width;
        this.alignedHeight = settings.height;
        this.encodeTimeStamps.clear();
        this.maxFramerate = settings.maxFramerate;
        if (settings.rateControlMode >= 0) {
            this.bitrateMode = settings.rateControlMode;
        } else {
            this.bitrateMode = 1;
        }
        this.useSurfaceMode = canUseSurface(this.sharedContext) && settings.expectTexture;
        this.shouldUseBaseline = VideoEncoderWrapper.shouldUseBaseline();
        this.shouldFallbackSoftware = false;
        this.shouldResetCodec = false;
        this.deliveredVideoFrame = false;
        if (settings.startBitrate != 0 && settings.maxFramerate != 0) {
            this.bitrateAdjuster.setTargets(settings.startBitrate * 1000, settings.maxFramerate);
        }
        this.adjustedBitrate = this.bitrateAdjuster.getAdjustedBitrateBps();
        if (settings.keyFrameInterval != 0 && settings.maxFramerate != 0) {
            this.keyFrameIntervalSec = settings.keyFrameInterval;
        }
        if (Arrays.asList(INTERVAL_HW_EXCEPTION_MODELS).contains(Build.MODEL) && this.keyFrameIntervalSec >= 100) {
            Logging.i(TAG, "Model: " + Build.MODEL + " , need to modify interval. original keyInterval: " + this.keyFrameIntervalSec);
            this.keyFrameIntervalSec = 10;
        }
        Logging.w(TAG, "initEncode: " + this.width + " x " + this.height + ". @ " + settings.startBitrate + "kbps. Fps: " + settings.maxFramerate + " Use surface mode: " + this.useSurfaceMode + " keyFrameIntervalSec: " + this.keyFrameIntervalSec + " bitrateMode: " + this.bitrateMode);
        return initEncodeInternal();
    }

    private VideoCodecStatus initEncodeInternal() throws JSONException {
        int codecConfigFramerate;
        Logging.i(TAG, "initEncodeInternal");
        if (this.outputThread != null) {
            Logging.e(TAG, "initEncodeInternal called while the codec is already running");
            return VideoCodecStatus.FALLBACK_SOFTWARE;
        }
        if (this.proxyThreadHandler == null) {
            return VideoCodecStatus.FALLBACK_SOFTWARE;
        }
        Boolean bool = codecUnavailableMap.get(this.codecName);
        if (bool != null && bool.booleanValue()) {
            Logging.e(TAG, "initEncodeInternal failed, by createByCodecName.");
            return VideoCodecStatus.FALLBACK_SOFTWARE;
        }
        this.lastKeyFrameNs = -1L;
        this.firstEncoderQueueFullMs = -1L;
        try {
            VideoCodecStatus videoCodecStatus = (VideoCodecStatus) ThreadUtils.invokeAtFrontUninterruptibly(this.proxyThreadHandler, ExoPlayer.DEFAULT_DETACH_SURFACE_TIMEOUT_MS, new Callable<VideoCodecStatus>() { // from class: io.agora.base.internal.video.HardwareVideoEncoder.1
                /* JADX WARN: Can't rename method to resolve collision */
                @Override // java.util.concurrent.Callable
                public VideoCodecStatus call() throws Exception {
                    VideoCodecStatus videoCodecStatus2 = VideoCodecStatus.OK;
                    HardwareVideoEncoder.this.lock.lock();
                    try {
                        try {
                            HardwareVideoEncoder hardwareVideoEncoder = HardwareVideoEncoder.this;
                            hardwareVideoEncoder.codec = hardwareVideoEncoder.mediaCodecWrapperFactory.createByCodecName(HardwareVideoEncoder.this.codecName);
                        } catch (Exception unused) {
                            Logging.e(HardwareVideoEncoder.TAG, "Cannot create media encoder " + HardwareVideoEncoder.this.codecName);
                            videoCodecStatus2 = VideoCodecStatus.FALLBACK_SOFTWARE;
                        }
                        return videoCodecStatus2;
                    } finally {
                        HardwareVideoEncoder.this.lock.unlock();
                    }
                }
            });
            if (videoCodecStatus == null) {
                codecUnavailableMap.put(this.codecName, true);
                return VideoCodecStatus.FALLBACK_SOFTWARE;
            }
            if (videoCodecStatus != VideoCodecStatus.OK) {
                codecUnavailableMap.put(this.codecName, true);
                return videoCodecStatus;
            }
            getEncoderStyle();
            readVideoCapabilities();
            parseTimeWaitFromParam();
            resolutionAlignmentChecker();
            int i = this.alignedHeight;
            int i2 = this.alignedWidth;
            if (i * i2 > this.maxSupportedHeight * this.maxSupportedWidth || Math.max(i2, i) > Math.max(this.maxSupportedHeight, this.maxSupportedWidth)) {
                Logging.w(TAG, "initEncode: Not supported size " + this.alignedHeight + "x" + this.alignedWidth);
                return VideoCodecStatus.FALLBACK_SOFTWARE;
            }
            int i3 = this.alignedHeight;
            int i4 = this.alignedWidth;
            if (i3 * i4 < this.minSupportedHeight * this.minSupportedWidth || Math.min(i4, i3) < Math.min(this.minSupportedHeight, this.minSupportedWidth)) {
                Logging.w(TAG, "initEncode: Not supported size " + this.alignedHeight + "x" + this.alignedWidth);
                return VideoCodecStatus.FALLBACK_SOFTWARE;
            }
            int iIntValue = (this.useSurfaceMode ? this.surfaceColorFormat : this.yuvColorFormat).intValue();
            if (this.bitrateAdjustment == 2) {
                codecConfigFramerate = this.bitrateAdjuster.getCodecConfigFramerate();
            } else {
                codecConfigFramerate = this.maxFramerate;
            }
            final MediaFormat mediaFormatCreateVideoFormat = MediaFormat.createVideoFormat(this.codecType.mimeType(), this.alignedWidth, this.alignedHeight);
            mediaFormatCreateVideoFormat.setInteger("bitrate", Math.max(this.adjustedBitrate, this.minSupportedBitrate));
            mediaFormatCreateVideoFormat.setInteger(KEY_BITRATE_MODE, this.bitrateMode);
            mediaFormatCreateVideoFormat.setInteger("color-format", iIntValue);
            mediaFormatCreateVideoFormat.setInteger("frame-rate", codecConfigFramerate);
            mediaFormatCreateVideoFormat.setInteger("i-frame-interval", this.keyFrameIntervalSec);
            if (this.codecType == VideoCodecType.H264) {
                this.profileLevelId = this.params.get("profile-level-id");
                String str = this.params.get(VideoCodecInfo.H264_IS_HIGH_PROFILE_SUPPORTED);
                if (this.profileLevelId != null) {
                    Logging.i(TAG, "h264_profile:" + this.profileLevelId);
                }
                if (str != null) {
                    Logging.i(TAG, "is-highprofile-supported:" + str);
                }
                if (this.profileLevelId == null || str == null || str.equals("false") || this.shouldUseBaseline) {
                    this.profileLevelId = "";
                }
                if ("640c1f".equals(this.profileLevelId)) {
                    mediaFormatCreateVideoFormat.setInteger(Scopes.PROFILE, 8);
                    mediaFormatCreateVideoFormat.setInteger(DBHelpTool.RecordEntry.COLUMN_NAME_LEVEL, 512);
                } else if (VideoCodecInfo.H264_CONSTRAINED_MAIN_3_1.equals(this.profileLevelId)) {
                    mediaFormatCreateVideoFormat.setInteger(Scopes.PROFILE, 2);
                } else if ("42e01f".equals(this.profileLevelId)) {
                    mediaFormatCreateVideoFormat.setInteger(Scopes.PROFILE, 1);
                } else {
                    Logging.w(TAG, "Unknown profile level id: " + this.profileLevelId);
                }
            } else if (this.codecType == VideoCodecType.H265) {
                mediaFormatCreateVideoFormat.setInteger(Scopes.PROFILE, 1);
                mediaFormatCreateVideoFormat.setInteger(DBHelpTool.RecordEntry.COLUMN_NAME_LEVEL, 256);
                mediaFormatCreateVideoFormat.setInteger(KEY_BITRATE_MODE, this.bitrateMode);
            }
            String str2 = this.params.get(VideoCodecInfo.KEY_AV_ENC_VIDEO_HWENC_CONFIG);
            this.customConfigJson = str2;
            MediaCodecUtils.applyCustomConfig(mediaFormatCreateVideoFormat, str2);
            Logging.w(TAG, "Format: " + mediaFormatCreateVideoFormat);
            final String str3 = this.profileLevelId;
            try {
                VideoCodecStatus videoCodecStatus2 = (VideoCodecStatus) ThreadUtils.invokeAtFrontUninterruptibly(this.proxyThreadHandler, ExoPlayer.DEFAULT_DETACH_SURFACE_TIMEOUT_MS, new Callable<VideoCodecStatus>() { // from class: io.agora.base.internal.video.HardwareVideoEncoder.2
                    /* JADX WARN: Can't rename method to resolve collision */
                    @Override // java.util.concurrent.Callable
                    public VideoCodecStatus call() throws Exception {
                        try {
                            HardwareVideoEncoder.this.codec.configure(mediaFormatCreateVideoFormat, null, null, 1);
                            if (HardwareVideoEncoder.this.useSurfaceMode) {
                                if (HardwareVideoEncoder.this.sharedContext instanceof EglBase10.Context) {
                                    Logging.w(HardwareVideoEncoder.TAG, "Encoders will use EglBase10");
                                    HardwareVideoEncoder.this.textureEglBase = new EglBase10((EglBase10.Context) HardwareVideoEncoder.this.sharedContext, EglBase.CONFIG_RECORDABLE);
                                } else {
                                    Logging.w(HardwareVideoEncoder.TAG, "Encoders will use EglBase14");
                                    HardwareVideoEncoder.this.textureEglBase = new EglBase14((EglBase14.Context) HardwareVideoEncoder.this.sharedContext, EglBase.CONFIG_RECORDABLE);
                                }
                                HardwareVideoEncoder hardwareVideoEncoder = HardwareVideoEncoder.this;
                                hardwareVideoEncoder.textureInputSurface = hardwareVideoEncoder.codec.createInputSurface();
                                HardwareVideoEncoder.this.textureEglBase.createSurface(HardwareVideoEncoder.this.textureInputSurface);
                                HardwareVideoEncoder.this.textureEglBase.makeCurrent();
                            }
                            HardwareVideoEncoder.this.codec.start();
                            Logging.i(HardwareVideoEncoder.TAG, "media encoder started");
                            return VideoCodecStatus.OK;
                        } catch (Throwable th) {
                            Logging.e(HardwareVideoEncoder.TAG, "initEncodeInternal failed. " + th.getMessage());
                            HardwareVideoEncoder.this.release();
                            if ((th instanceof RuntimeException) && !TextUtils.isEmpty(str3) && MediaCodecUtils.isMediaCodecException(th) == VideoCodecStatus.ERROR) {
                                return VideoCodecStatus.FALLBACK_DEFAULT_PROFILE;
                            }
                            return VideoCodecStatus.FALLBACK_SOFTWARE;
                        }
                    }
                });
                if (videoCodecStatus2 == null) {
                    return VideoCodecStatus.FALLBACK_SOFTWARE;
                }
                if (videoCodecStatus2 != VideoCodecStatus.OK) {
                    return videoCodecStatus2;
                }
                this.running = true;
                Thread threadCreateOutputThread = createOutputThread();
                this.outputThread = threadCreateOutputThread;
                threadCreateOutputThread.start();
                return videoCodecStatus2;
            } catch (Exception unused) {
                return VideoCodecStatus.FALLBACK_SOFTWARE;
            }
        } catch (Exception unused2) {
            codecUnavailableMap.put(this.codecName, true);
            return VideoCodecStatus.FALLBACK_SOFTWARE;
        }
    }

    private void parseTimeWaitFromParam() {
        boolean z = false;
        try {
            String str = this.params.get(KEY_AV_ENC_VIDEO_ENABLE_DEQUEUE_TIMEWAIT);
            Boolean boolValueOf = str != null ? Boolean.valueOf(Boolean.parseBoolean(str)) : null;
            this.forceDequeueTimeWait = boolValueOf != null && boolValueOf.booleanValue();
            z = true;
        } catch (Exception unused) {
            Logging.i(TAG, "fail to convert timeAwaitMode");
        }
        if (z) {
            Logging.i(TAG, "parse timeWaitFromParam success, value : " + this.forceDequeueTimeWait);
        }
    }

    private boolean parseAlignmentFromParam() {
        try {
            String str = this.params.get(KEY_AV_ENC_VIDEO_WIDTH_ALIGNMENT);
            String str2 = this.params.get(KEY_AV_ENC_VIDEO_HEIGHT_ALIGNMENT);
            String str3 = this.params.get(KEY_AV_ENC_VIDEO_FORCE_ALIGNMENT);
            if (str != null) {
                this.widthAlignment = Integer.parseInt(str);
            }
            if (str2 != null) {
                this.heightAlignment = Integer.parseInt(str2);
            }
            if (str3 != null) {
                this.forceAlignment = Boolean.parseBoolean(str3);
            }
            return (str == null || str2 == null) ? false : true;
        } catch (Exception unused) {
            Logging.i(TAG, "fail to convert alignment");
            return false;
        }
    }

    private int parseAdjustmentTypeFromParam() {
        int i;
        try {
            String str = this.params.get(VideoCodecInfo.KEY_AV_DEC_VIDEO_BITRATE_ADJUSTMENT_TYPE);
            if (str == null || (i = Integer.parseInt(str)) < 0 || i > 4) {
                return -1;
            }
            Logging.i(TAG, "parse from param, bitrate adjustment type: " + str);
            return i;
        } catch (Exception unused) {
            Logging.i(TAG, "fail to convert adjustmentType.");
            return -1;
        }
    }

    private boolean parseAdjustmentRebootScheme() {
        try {
            String str = this.params.get(KEY_AV_ENC_VIDEO_ADJUSTMENT_RESET);
            if (str == null) {
                return false;
            }
            boolean z = Boolean.parseBoolean(str);
            Logging.i(TAG, "parse from param, bitrate adjustment rebootScheme: " + z);
            return z;
        } catch (Exception unused) {
            Logging.i(TAG, "fail to convert adjustment rebootScheme.");
            return false;
        }
    }

    private void readVideoCapabilities() {
        MediaCodecInfo.CodecCapabilities codecInfo;
        MediaCodecInfo.VideoCapabilities videoCapabilities;
        boolean alignmentFromParam = parseAlignmentFromParam();
        if (alignmentFromParam) {
            Logging.w(TAG, "parse from param, align size: " + this.widthAlignment + "x" + this.heightAlignment + " ");
        }
        try {
            codecInfo = this.codec.getCodecInfo(this.codecType.mimeType());
        } catch (Exception unused) {
            Logging.e(TAG, "Cannot get CodecInfo " + this.codecName);
            codecInfo = null;
        }
        if (codecInfo == null || (videoCapabilities = codecInfo.getVideoCapabilities()) == null) {
            return;
        }
        if (!alignmentFromParam) {
            this.widthAlignment = Math.max(videoCapabilities.getWidthAlignment(), 16);
            this.heightAlignment = Math.max(videoCapabilities.getHeightAlignment(), 4);
        }
        Range<Integer> supportedWidths = videoCapabilities.getSupportedWidths();
        if (supportedWidths != null) {
            this.maxSupportedWidth = ((Integer) supportedWidths.getUpper()).intValue();
            this.minSupportedWidth = ((Integer) supportedWidths.getLower()).intValue();
        }
        Range<Integer> supportedHeights = videoCapabilities.getSupportedHeights();
        if (supportedHeights != null) {
            this.maxSupportedHeight = ((Integer) supportedHeights.getUpper()).intValue();
            this.minSupportedHeight = ((Integer) supportedHeights.getLower()).intValue();
        }
        Range<Integer> bitrateRange = videoCapabilities.getBitrateRange();
        if (bitrateRange != null) {
            this.maxSupportedBitrate = ((Integer) bitrateRange.getUpper()).intValue();
            this.minSupportedBitrate = ((Integer) bitrateRange.getLower()).intValue();
        }
        Logging.w(TAG, this.codecType.mimeType() + "  max supported size:" + this.maxSupportedWidth + "x" + this.maxSupportedHeight + " min supported size:" + this.minSupportedWidth + "x" + this.minSupportedHeight + " align size: " + this.widthAlignment + "x" + this.heightAlignment + " bitrate range: " + this.maxSupportedBitrate + " -> " + this.minSupportedBitrate);
        Logging.w(TAG, "max supported instance: " + codecInfo.getMaxSupportedInstances());
    }

    private void resolutionAlignmentChecker() {
        if (this.useSurfaceMode) {
            if (!this.forceAlignment) {
                return;
            } else {
                Logging.w(TAG, "force resolution alignment in surface mode");
            }
        }
        int i = this.width;
        int i2 = this.widthAlignment;
        this.alignedWidth = (((i + i2) - 1) / i2) * i2;
        int i3 = this.height;
        int i4 = this.heightAlignment;
        this.alignedHeight = (((i3 + i4) - 1) / i4) * i4;
        Logging.v(TAG, "resolutionAlignmentChecker, alignedWidth : " + this.alignedWidth + ", alignedHeight: " + this.alignedHeight);
    }

    @Override // io.agora.base.internal.video.VideoEncoder
    public VideoCodecStatus release() {
        Logging.i(TAG, "release encoder...");
        VideoCodecStatus videoCodecStatusReleaseInternal = releaseInternal();
        if (videoCodecStatusReleaseInternal != VideoCodecStatus.OK) {
            return videoCodecStatusReleaseInternal;
        }
        this.inputDropCount = 0;
        this.outputBuilders.clear();
        this.encodeTimeStamps.clear();
        this.codecSpecificInfoMap.clear();
        this.shouldFallbackSoftware = false;
        this.shouldResetCodec = false;
        this.deliveredVideoFrame = false;
        Logging.i(TAG, "release encoder done");
        return videoCodecStatusReleaseInternal;
    }

    @Override // io.agora.base.internal.video.VideoEncoder
    public VideoCodecStatus flush() {
        if (this.codec == null || this.callback == null || this.proxyThreadHandler == null) {
            Logging.i(TAG, "[HWS] encode uninitalized, codec: " + (this.codec != null) + ", callback: " + this.callback);
            return VideoCodecStatus.UNINITIALIZED;
        }
        Logging.e(TAG, "[HWS] signalEndOfInputStream " + this.codecName + " useSurfaceMode = " + this.useSurfaceMode);
        if (this.useSurfaceMode) {
        } else {
            try {
                Logging.e(TAG, "[HWS] dequeueInputBuffer for flush");
                int iDequeueInputBuffer = this.codec.dequeueInputBuffer(0L);
                if (iDequeueInputBuffer < 0) {
                    Logging.e(TAG, "[HWS] inputIndex < 0");
                    return VideoCodecStatus.ERROR;
                }
                try {
                    Logging.e(TAG, "[HWS] set end of stream flag");
                    this.codec.queueInputBuffer(iDequeueInputBuffer, 0, 0, 0L, 4);
                } catch (Exception e) {
                    Logging.e(TAG, "[HWS] queueInputBuffer failed", e);
                    return VideoCodecStatus.ERROR;
                }
            } catch (Exception e2) {
                Logging.e(TAG, "[HWS] dequeueInputBuffer failed", e2);
                return VideoCodecStatus.ERROR;
            }
        }
        return VideoCodecStatus.OK;
    }

    @Override // io.agora.base.internal.video.VideoEncoder
    public VideoCodecStatus resume() {
        if (this.codec == null || this.callback == null || this.proxyThreadHandler == null) {
            Logging.i(TAG, "[HWS] encode uninitalized, codec: " + (this.codec != null) + ", callback: " + this.callback);
            return VideoCodecStatus.UNINITIALIZED;
        }
        Logging.e(TAG, "[HWS] Resume " + this.codecName + " useSurfaceMode = " + this.useSurfaceMode);
        if (this.useSurfaceMode) {
        } else {
            try {
                this.codec.flush();
            } catch (Throwable th) {
                Logging.e(TAG, "[HWS] flush failed", th);
                return VideoCodecStatus.ERROR;
            }
        }
        return VideoCodecStatus.OK;
    }

    @Override // io.agora.base.internal.video.VideoEncoder
    public VideoCodecStatus detachProxyThread() {
        Handler handler = this.proxyThreadHandler;
        if (handler != null) {
            handler.removeCallbacksAndMessages(null);
            this.proxyThreadHandler.getLooper().quitSafely();
            this.proxyThreadHandler = null;
            Logging.i(TAG, "detach encoder proxyThread");
        }
        return VideoCodecStatus.OK;
    }

    private VideoCodecStatus releaseInternal() {
        Logging.i(TAG, "releaseInternal");
        if (this.proxyThreadHandler == null) {
            return VideoCodecStatus.ERROR;
        }
        if (!this.running) {
            Logging.w(TAG, "release: encoder is not running.");
            return VideoCodecStatus.NO_OUTPUT;
        }
        if (this.outputThread == null) {
            return VideoCodecStatus.NO_OUTPUT;
        }
        this.running = false;
        try {
            VideoCodecStatus videoCodecStatus = (VideoCodecStatus) ThreadUtils.invokeAtFrontUninterruptibly(this.proxyThreadHandler, 5000L, new Callable<VideoCodecStatus>() { // from class: io.agora.base.internal.video.HardwareVideoEncoder.5
                /* JADX WARN: Can't rename method to resolve collision */
                @Override // java.util.concurrent.Callable
                public VideoCodecStatus call() throws Exception {
                    HardwareVideoEncoder.this.lock.lock();
                    try {
                        try {
                            Logging.i(HardwareVideoEncoder.TAG, "stop media encoder...");
                            HardwareVideoEncoder.this.codec.stop();
                            Logging.i(HardwareVideoEncoder.TAG, "release media encoder...");
                            HardwareVideoEncoder.this.codec.release();
                            HardwareVideoEncoder.this.textureDrawer.release();
                            HardwareVideoEncoder.this.videoFrameDrawer.release();
                            if (HardwareVideoEncoder.this.textureEglBase != null) {
                                HardwareVideoEncoder.this.textureEglBase.release();
                                HardwareVideoEncoder.this.textureEglBase = null;
                            }
                            if (HardwareVideoEncoder.this.textureInputSurface != null) {
                                HardwareVideoEncoder.this.textureInputSurface.release();
                                HardwareVideoEncoder.this.textureInputSurface = null;
                            }
                            HardwareVideoEncoder.this.codec = null;
                            HardwareVideoEncoder.this.inputDropCount = 0;
                            HardwareVideoEncoder.this.outputThread = null;
                            HardwareVideoEncoder.this.configBuffer = null;
                            HardwareVideoEncoder.this.outputBuilders.clear();
                            HardwareVideoEncoder.this.encodeTimeStamps.clear();
                            HardwareVideoEncoder.this.codecSpecificInfoMap.clear();
                            HardwareVideoEncoder.this.lock.unlock();
                            Logging.i(HardwareVideoEncoder.TAG, "release media encoder done");
                            return VideoCodecStatus.OK;
                        } catch (Exception e) {
                            Logging.e(HardwareVideoEncoder.TAG, "Media encoder release failed", e);
                            VideoCodecStatus videoCodecStatus2 = VideoCodecStatus.ERROR;
                            HardwareVideoEncoder.this.textureDrawer.release();
                            HardwareVideoEncoder.this.videoFrameDrawer.release();
                            if (HardwareVideoEncoder.this.textureEglBase != null) {
                                HardwareVideoEncoder.this.textureEglBase.release();
                                HardwareVideoEncoder.this.textureEglBase = null;
                            }
                            if (HardwareVideoEncoder.this.textureInputSurface != null) {
                                HardwareVideoEncoder.this.textureInputSurface.release();
                                HardwareVideoEncoder.this.textureInputSurface = null;
                            }
                            HardwareVideoEncoder.this.codec = null;
                            HardwareVideoEncoder.this.inputDropCount = 0;
                            HardwareVideoEncoder.this.outputThread = null;
                            HardwareVideoEncoder.this.configBuffer = null;
                            HardwareVideoEncoder.this.outputBuilders.clear();
                            HardwareVideoEncoder.this.encodeTimeStamps.clear();
                            HardwareVideoEncoder.this.codecSpecificInfoMap.clear();
                            HardwareVideoEncoder.this.lock.unlock();
                            return videoCodecStatus2;
                        }
                    } catch (Throwable th) {
                        HardwareVideoEncoder.this.textureDrawer.release();
                        HardwareVideoEncoder.this.videoFrameDrawer.release();
                        if (HardwareVideoEncoder.this.textureEglBase != null) {
                            HardwareVideoEncoder.this.textureEglBase.release();
                            HardwareVideoEncoder.this.textureEglBase = null;
                        }
                        if (HardwareVideoEncoder.this.textureInputSurface != null) {
                            HardwareVideoEncoder.this.textureInputSurface.release();
                            HardwareVideoEncoder.this.textureInputSurface = null;
                        }
                        HardwareVideoEncoder.this.codec = null;
                        HardwareVideoEncoder.this.inputDropCount = 0;
                        HardwareVideoEncoder.this.outputThread = null;
                        HardwareVideoEncoder.this.configBuffer = null;
                        HardwareVideoEncoder.this.outputBuilders.clear();
                        HardwareVideoEncoder.this.encodeTimeStamps.clear();
                        HardwareVideoEncoder.this.codecSpecificInfoMap.clear();
                        HardwareVideoEncoder.this.lock.unlock();
                        throw th;
                    }
                }
            });
            return videoCodecStatus != null ? videoCodecStatus : VideoCodecStatus.ERROR;
        } catch (Exception unused) {
            return VideoCodecStatus.ERROR;
        }
    }

    @Override // io.agora.base.internal.video.VideoEncoder
    public VideoCodecStatus encode(VideoFrame videoFrame, VideoEncoder.EncodeInfo encodeInfo, CodecSpecificInfo codecSpecificInfo) {
        VideoCodecStatus videoCodecStatusEncodeByteBuffer;
        if (this.codec == null || this.callback == null || this.proxyThreadHandler == null) {
            Logging.i(TAG, "encode uninitalized, codec: " + (this.codec != null) + ", callback: " + this.callback);
            return VideoCodecStatus.UNINITIALIZED;
        }
        if (videoFrame.getBuffer() == null) {
            Logging.e(TAG, "encode() - no input data");
            return VideoCodecStatus.ERR_PARAMETER;
        }
        VideoFrame.Buffer buffer = videoFrame.getBuffer();
        boolean z = buffer instanceof VideoFrame.TextureBuffer;
        EglBase.Context eglBaseContext = z ? ((VideoFrame.TextureBuffer) buffer).getEglBaseContext() : null;
        int width = videoFrame.getBuffer().getWidth();
        int height = videoFrame.getBuffer().getHeight();
        boolean z2 = z && canUseSurface(eglBaseContext);
        boolean z3 = z2 && !objectsEquals(this.sharedContext, eglBaseContext);
        boolean zShouldUseBaseline = VideoEncoderWrapper.shouldUseBaseline();
        if (width != this.width || height != this.height || z2 != this.useSurfaceMode || z3 || this.shouldUseBaseline != zShouldUseBaseline || this.shouldResetCodec) {
            Logging.w(TAG, "[HWS] profile changed new profile : " + width + " " + height + " " + z2 + " " + z3 + " " + zShouldUseBaseline + " " + this.shouldResetCodec);
            Logging.w(TAG, "[HWS] profile changed old profile : " + this.width + " " + this.height + " " + this.useSurfaceMode + " " + z3 + " " + this.shouldUseBaseline + " " + this.shouldResetCodec);
            VideoCodecStatus videoCodecStatusResetCodec = resetCodec(width, height, z2, zShouldUseBaseline, eglBaseContext);
            if (videoCodecStatusResetCodec != VideoCodecStatus.OK) {
                Logging.w(TAG, "Failed to reset the codec: " + videoCodecStatusResetCodec);
                return VideoCodecStatus.FALLBACK_SOFTWARE;
            }
        }
        if (this.shouldFallbackSoftware) {
            release();
            Logging.w(TAG, "Fallback to software encoder");
            return VideoCodecStatus.FALLBACK_SOFTWARE;
        }
        if (this.inputDropCount > 5) {
            release();
            Logging.w(TAG, "Fallback to software, no input buffers available");
            return VideoCodecStatus.FALLBACK_SOFTWARE;
        }
        long j = 0;
        if (this.outputBuilders.size() > 5 || mockEncoderQueueFull) {
            Logging.e(TAG, "Dropped frame, encoder queue full");
            long jCurrentTimeMillis = System.currentTimeMillis();
            if (this.firstEncoderQueueFullMs < 0) {
                this.firstEncoderQueueFullMs = jCurrentTimeMillis;
            }
            if (jCurrentTimeMillis - this.firstEncoderQueueFullMs > ExoPlayer.DEFAULT_DETACH_SURFACE_TIMEOUT_MS) {
                Logging.e(TAG, "Fallback to software, encoder queue full");
                release();
                return VideoCodecStatus.FALLBACK_SOFTWARE;
            }
            VideoEncoder.Callback callback = this.callback;
            if (callback != null && codecSpecificInfo != null) {
                callback.onEncodeBufferPrepared(codecSpecificInfo.opaque);
            }
            return VideoCodecStatus.NO_OUTPUT;
        }
        if (this.forceDequeueTimeWait && this.outputBuilders.size() != 0) {
            this.lock.lock();
            this.condition.signalAll();
            this.lock.unlock();
        }
        this.firstEncoderQueueFullMs = -1L;
        EncodedImage.FrameType[] frameTypeArr = encodeInfo.frameTypes;
        int length = frameTypeArr.length;
        int i = 0;
        while (true) {
            if (i >= length) {
                break;
            }
            if (frameTypeArr[i] == EncodedImage.FrameType.VideoFrameKey) {
                z = true;
                break;
            }
            i++;
        }
        boolean zShouldForceKeyFrame = shouldForceKeyFrame(videoFrame.getTimestampNs());
        if (z || zShouldForceKeyFrame) {
            Logging.i(TAG, "request KeyFrame: " + z + ". shouldForce KeyFrame: " + zShouldForceKeyFrame);
            requestKeyFrame(videoFrame.getTimestampNs());
        }
        int i2 = ((this.alignedWidth * this.alignedHeight) * 3) / 2;
        this.outputBuilders.offer(EncodedImage.builder().setCaptureTimeNs(videoFrame.getTimestampNs()).setCompleteFrame(true).setEncodedWidth(this.width).setEncodedHeight(this.height).setRotation(videoFrame.getRotation()));
        if (this.callback != null) {
            if (codecSpecificInfo != null) {
                j = codecSpecificInfo.opaque;
            } else {
                Logging.w(TAG, "onEncodeBufferPrepared fail, cannot get opaque.");
            }
            this.callback.onEncodeBufferPrepared(j);
        }
        if (this.useSurfaceMode) {
            videoCodecStatusEncodeByteBuffer = encodeTextureBuffer(videoFrame, codecSpecificInfo);
        } else {
            videoCodecStatusEncodeByteBuffer = encodeByteBuffer(videoFrame, buffer, i2, codecSpecificInfo);
        }
        if (videoCodecStatusEncodeByteBuffer != VideoCodecStatus.OK) {
            this.outputBuilders.pollLast();
        }
        if (this.forceDequeueTimeWait && this.outputBuilders.size() != 0) {
            this.lock.lock();
            this.condition.signalAll();
            this.lock.unlock();
        }
        return videoCodecStatusEncodeByteBuffer;
    }

    private VideoCodecStatus encodeTextureBuffer(final VideoFrame videoFrame, final CodecSpecificInfo codecSpecificInfo) {
        if (this.proxyThreadHandler == null) {
            return VideoCodecStatus.ERROR;
        }
        if (!this.running) {
            Logging.e(TAG, "encodeTextureBuffer fail, encoder is not initialized!");
            return VideoCodecStatus.ERROR;
        }
        try {
            VideoCodecStatus videoCodecStatus = (VideoCodecStatus) ThreadUtils.invokeAtFrontUninterruptibly(this.proxyThreadHandler, ExoPlayer.DEFAULT_DETACH_SURFACE_TIMEOUT_MS, new Callable<VideoCodecStatus>() { // from class: io.agora.base.internal.video.HardwareVideoEncoder.6
                /* JADX WARN: Can't rename method to resolve collision */
                @Override // java.util.concurrent.Callable
                public VideoCodecStatus call() throws Exception {
                    long timestampNs = (videoFrame.getTimestampNs() + 500) / 1000;
                    TimeStamps timeStamps = new TimeStamps(SystemClock.elapsedRealtime(), timestampNs);
                    HardwareVideoEncoder.this.encodeTimeStamps.add(timeStamps);
                    try {
                        if (codecSpecificInfo != null) {
                            HardwareVideoEncoder.this.codecSpecificInfoMap.put(Long.valueOf(timestampNs), codecSpecificInfo);
                        }
                        GLES20.glClear(16384);
                        HardwareVideoEncoder.this.videoFrameDrawer.drawFrame(new VideoFrame(videoFrame.getBuffer(), 0, videoFrame.getTimestampNs()), HardwareVideoEncoder.this.textureDrawer, null);
                        HardwareVideoEncoder.this.textureEglBase.swapBuffers(videoFrame.getTimestampNs());
                        return VideoCodecStatus.OK;
                    } catch (RuntimeException e) {
                        Logging.e(HardwareVideoEncoder.TAG, "encodeTexture failed", e);
                        HardwareVideoEncoder.this.codecSpecificInfoMap.remove(Long.valueOf(timestampNs));
                        HardwareVideoEncoder.this.encodeTimeStamps.remove(timeStamps);
                        return VideoCodecStatus.ERROR;
                    }
                }
            });
            return videoCodecStatus != null ? videoCodecStatus : VideoCodecStatus.ERROR;
        } catch (Exception unused) {
            return VideoCodecStatus.ERROR;
        }
    }

    private VideoCodecStatus encodeByteBuffer(final VideoFrame videoFrame, final VideoFrame.Buffer buffer, final int i, final CodecSpecificInfo codecSpecificInfo) {
        if (this.proxyThreadHandler == null) {
            return VideoCodecStatus.ERROR;
        }
        if (!this.running) {
            Logging.e(TAG, "encodeByteBuffer fail, encoder is not initialized!");
            return VideoCodecStatus.ERROR;
        }
        try {
            VideoCodecStatus videoCodecStatus = (VideoCodecStatus) ThreadUtils.invokeAtFrontUninterruptibly(this.proxyThreadHandler, ExoPlayer.DEFAULT_DETACH_SURFACE_TIMEOUT_MS, new Callable<VideoCodecStatus>() { // from class: io.agora.base.internal.video.HardwareVideoEncoder.7
                /* JADX WARN: Can't rename method to resolve collision */
                @Override // java.util.concurrent.Callable
                public VideoCodecStatus call() throws Exception {
                    long timestampNs = (videoFrame.getTimestampNs() + 500) / 1000;
                    if (HardwareVideoEncoder.this.lastPresentationTimestampUs != timestampNs) {
                        HardwareVideoEncoder.this.lastPresentationTimestampUs = timestampNs;
                    } else {
                        timestampNs = HardwareVideoEncoder.access$1604(HardwareVideoEncoder.this);
                    }
                    try {
                        int iDequeueInputBuffer = HardwareVideoEncoder.this.codec.dequeueInputBuffer(0L);
                        if (iDequeueInputBuffer != -1) {
                            HardwareVideoEncoder.this.inputDropCount = 0;
                            try {
                                HardwareVideoEncoder.this.fillInputBuffer(HardwareVideoEncoder.this.codec.getInputBuffers()[iDequeueInputBuffer], buffer);
                                TimeStamps timeStamps = new TimeStamps(SystemClock.elapsedRealtime(), timestampNs);
                                try {
                                    if (codecSpecificInfo != null) {
                                        HardwareVideoEncoder.this.codecSpecificInfoMap.put(Long.valueOf(timestampNs), codecSpecificInfo);
                                    }
                                    HardwareVideoEncoder.this.codec.queueInputBuffer(iDequeueInputBuffer, 0, i, timestampNs, 0);
                                    HardwareVideoEncoder.this.encodeTimeStamps.add(timeStamps);
                                    return VideoCodecStatus.OK;
                                } catch (RuntimeException e) {
                                    Logging.e(HardwareVideoEncoder.TAG, "queueInputBuffer failed", e);
                                    HardwareVideoEncoder.this.codecSpecificInfoMap.remove(Long.valueOf(timestampNs));
                                    HardwareVideoEncoder.this.encodeTimeStamps.remove(timeStamps);
                                    if (!HardwareVideoEncoder.this.deliveredVideoFrame) {
                                        return VideoCodecStatus.FALLBACK_SOFTWARE;
                                    }
                                    return MediaCodecUtils.isMediaCodecException(e);
                                }
                            } catch (IllegalStateException e2) {
                                Logging.e(HardwareVideoEncoder.TAG, "getInputBuffers failed", e2);
                                if (!HardwareVideoEncoder.this.deliveredVideoFrame) {
                                    return VideoCodecStatus.FALLBACK_SOFTWARE;
                                }
                                return MediaCodecUtils.isMediaCodecException(e2);
                            }
                        }
                        HardwareVideoEncoder.access$1008(HardwareVideoEncoder.this);
                        Logging.i(HardwareVideoEncoder.TAG, "Dropped frame, no input buffers available");
                        return VideoCodecStatus.NO_OUTPUT;
                    } catch (IllegalStateException e3) {
                        Logging.e(HardwareVideoEncoder.TAG, "dequeueInputBuffer failed", e3);
                        if (!HardwareVideoEncoder.this.deliveredVideoFrame) {
                            return VideoCodecStatus.FALLBACK_SOFTWARE;
                        }
                        return MediaCodecUtils.isMediaCodecException(e3);
                    }
                }
            });
            return videoCodecStatus != null ? videoCodecStatus : VideoCodecStatus.FALLBACK_SOFTWARE;
        } catch (Exception unused) {
            return VideoCodecStatus.FALLBACK_SOFTWARE;
        }
    }

    @Override // io.agora.base.internal.video.VideoEncoder
    public VideoCodecStatus setChannelParameters(short s, long j) {
        return VideoCodecStatus.OK;
    }

    @Override // io.agora.base.internal.video.VideoEncoder
    public VideoCodecStatus setRateAllocation(VideoEncoder.BitrateAllocation bitrateAllocation, int i) {
        float sum;
        if (i > 60) {
            i = 60;
        }
        if (i <= 2) {
            i = 2;
        }
        int sum2 = bitrateAllocation.getSum();
        int i2 = this.maxFramerate;
        if (i2 > 0 && this.bitrateAdjustment == 4) {
            if (i > i2) {
                sum = bitrateAllocation.getSum() * (i / this.maxFramerate);
            } else if (i < i2) {
                sum = bitrateAllocation.getSum() / (i / this.maxFramerate);
            }
            sum2 = (int) sum;
        }
        Logging.i(TAG, "setRateAllocation, bitrate:" + bitrateAllocation.getSum() + " ,framerate: " + i + " ,maxFramerate: " + this.maxFramerate + " adjustBitrate: " + sum2);
        this.bitrateAdjuster.setTargets(Math.max(sum2, this.minSupportedBitrate), i);
        return VideoCodecStatus.OK;
    }

    @Override // io.agora.base.internal.video.VideoEncoder
    public boolean isQcomHardware() {
        Logging.w(TAG, "[qualcom hardware] codecName:" + this.codecName);
        return this.codecName.startsWith("OMX.qcom") || this.codecName.startsWith("c2.qti.");
    }

    @Override // io.agora.base.internal.video.VideoEncoder
    public VideoEncoder.ScalingSettings getScalingSettings() {
        if (this.automaticResizeOn) {
            if (this.codecType == VideoCodecType.VP8) {
                return new VideoEncoder.ScalingSettings(29, 95);
            }
            if (this.codecType == VideoCodecType.H264) {
                return new VideoEncoder.ScalingSettings(28, 35);
            }
            if (this.codecType == VideoCodecType.H265) {
                return new VideoEncoder.ScalingSettings(28, 35);
            }
        }
        return VideoEncoder.ScalingSettings.OFF;
    }

    private VideoCodecStatus resetCodec(int i, int i2, boolean z, boolean z2, EglBase.Context context) {
        VideoCodecStatus videoCodecStatusReleaseInternal = releaseInternal();
        VideoEncoder.Callback callback = this.callback;
        if (callback != null) {
            callback.onEncodeReset();
        }
        if (videoCodecStatusReleaseInternal != VideoCodecStatus.OK) {
            return videoCodecStatusReleaseInternal;
        }
        this.width = i;
        this.height = i2;
        this.sharedContext = context;
        this.useSurfaceMode = z;
        this.shouldUseBaseline = z2;
        if (context != null) {
            Logging.w(TAG, "resetCodec. contains shared EglBase.Context. Encoders will use texture mode.");
        } else {
            Logging.w(TAG, "resetCodec. No shared EglBase.Context. Encoders will not use texture mode.");
        }
        return initEncodeInternal();
    }

    private boolean shouldForceKeyFrame(long j) {
        long j2 = this.forcedKeyFrameNs;
        return j2 > 0 && j > this.lastKeyFrameNs + j2;
    }

    private void requestKeyFrame(final long j) {
        if (this.proxyThreadHandler == null) {
            return;
        }
        if (!this.running) {
            Logging.e(TAG, "requestKeyFrame fail, encoder is not initialized!");
            return;
        }
        try {
            ThreadUtils.invokeAtFrontUninterruptibly(this.proxyThreadHandler, ExoPlayer.DEFAULT_DETACH_SURFACE_TIMEOUT_MS, new Callable<VideoCodecStatus>() { // from class: io.agora.base.internal.video.HardwareVideoEncoder.8
                /* JADX WARN: Can't rename method to resolve collision */
                @Override // java.util.concurrent.Callable
                public VideoCodecStatus call() throws Exception {
                    try {
                        Bundle bundle = new Bundle();
                        bundle.putInt("request-sync", 0);
                        HardwareVideoEncoder.this.codec.setParameters(bundle);
                        HardwareVideoEncoder.this.lastKeyFrameNs = j;
                        return VideoCodecStatus.OK;
                    } catch (IllegalStateException e) {
                        Logging.e(HardwareVideoEncoder.TAG, "requestKeyFrame failed", e);
                        return VideoCodecStatus.ERROR;
                    }
                }
            });
        } catch (Exception e) {
            Logging.e(TAG, "requestKeyFrame failed", e);
        }
    }

    private Thread createOutputThread() {
        return new Thread() { // from class: io.agora.base.internal.video.HardwareVideoEncoder.9
            @Override // java.lang.Thread, java.lang.Runnable
            public void run() throws InterruptedException {
                while (HardwareVideoEncoder.this.running) {
                    HardwareVideoEncoder.this.deliverEncodedImage();
                }
            }
        };
    }

    /* JADX WARN: Removed duplicated region for block: B:76:0x0241 A[Catch: all -> 0x025a, Exception -> 0x025c, IllegalStateException -> 0x0285, TryCatch #4 {IllegalStateException -> 0x0285, Exception -> 0x025c, blocks: (B:27:0x008c, B:31:0x009d, B:35:0x00a9, B:37:0x00c5, B:77:0x0252, B:38:0x00f6, B:40:0x0107, B:41:0x010a, B:46:0x0114, B:48:0x011b, B:50:0x0121, B:52:0x0127, B:55:0x017f, B:57:0x0184, B:59:0x01a3, B:60:0x01a8, B:61:0x01b1, B:63:0x01b9, B:65:0x01c3, B:67:0x01cd, B:69:0x01f6, B:74:0x023d, B:76:0x0241, B:70:0x0210, B:72:0x021e, B:56:0x0182, B:53:0x0179), top: B:98:0x008c, outer: #2 }] */
    /*
        Code decompiled incorrectly, please refer to instructions dump.
    */
    protected void deliverEncodedImage() throws InterruptedException {
        ReentrantLock reentrantLock;
        MediaCodec.BufferInfo bufferInfo;
        int iDequeueOutputBuffer;
        ByteBuffer byteBufferSlice;
        EncodedImage.FrameType frameType;
        int iElapsedRealtime;
        int i;
        if (this.forceDequeueTimeWait) {
            this.lock.lock();
            if (!this.running || this.codec == null) {
                Logging.e(TAG, "[HWS] deliverEncodedImage fail, encoder is not initialized! codec " + this.codecName);
                return;
            }
            while (this.running && this.outputBuilders.size() == 0) {
                try {
                    this.condition.await(1000 / Math.min(90, Math.max(10, this.maxFramerate)), TimeUnit.MILLISECONDS);
                } catch (Exception e) {
                    Logging.e(TAG, "codec = " + this.codecName + " deliverOutput failed " + e);
                }
            }
            this.lock.unlock();
        }
        this.lock.lock();
        if (!this.running || this.codec == null) {
            Logging.e(TAG, "[HWS] deliverEncodedImage fail, encoder is not initialized! codec " + this.codecName);
            return;
        }
        try {
            try {
                bufferInfo = new MediaCodec.BufferInfo();
                iDequeueOutputBuffer = this.codec.dequeueOutputBuffer(bufferInfo, this.forceDequeueTimeWait ? 0L : 100000L);
            } finally {
                this.lock.unlock();
            }
        } catch (IllegalStateException e2) {
            Logging.e(TAG, "codec = " + this.codecName + " deliverOutput failed " + e2);
            if (!this.deliveredVideoFrame || MediaCodecUtils.isMediaCodecException(e2) != VideoCodecStatus.ERROR) {
                this.shouldFallbackSoftware = true;
            } else {
                this.shouldResetCodec = true;
            }
        } catch (Exception e3) {
            Logging.e(TAG, "codec = " + this.codecName + " deliverOutput error " + e3);
            this.shouldFallbackSoftware = true;
        }
        if (iDequeueOutputBuffer < 0) {
            return;
        }
        ByteBuffer byteBuffer = this.codec.getOutputBuffers()[iDequeueOutputBuffer];
        byteBuffer.position(bufferInfo.offset);
        byteBuffer.limit(bufferInfo.offset + bufferInfo.size);
        if ((bufferInfo.flags & 2) != 0) {
            Logging.i(TAG, "Config frame generated. Offset: " + bufferInfo.offset + ". Size: " + bufferInfo.size);
            ByteBuffer byteBufferAllocateDirect = ByteBuffer.allocateDirect(bufferInfo.size);
            this.configBuffer = byteBufferAllocateDirect;
            byteBufferAllocateDirect.put(byteBuffer);
        } else {
            this.bitrateAdjuster.reportEncodedFrame(bufferInfo.size);
            if (this.adjustedBitrate != this.bitrateAdjuster.getAdjustedBitrateBps()) {
                updateBitrate();
            }
            boolean z = (bufferInfo.flags & 1) != 0;
            if (z) {
                Logging.i(TAG, "Sync frame generated");
            }
            if (z && (this.codecType == VideoCodecType.H264 || this.codecType == VideoCodecType.H265)) {
                Logging.i(TAG, "Prepending config frame of size " + this.configBuffer.capacity() + " to output buffer with offset " + bufferInfo.offset + ", size " + bufferInfo.size);
                byteBufferSlice = ByteBuffer.allocateDirect(bufferInfo.size + this.configBuffer.capacity());
                this.configBuffer.rewind();
                byteBufferSlice.put(this.configBuffer);
                byteBufferSlice.put(byteBuffer);
                byteBufferSlice.flip();
            } else {
                byteBufferSlice = byteBuffer.slice();
            }
            if (z) {
                frameType = EncodedImage.FrameType.VideoFrameKey;
            } else {
                frameType = EncodedImage.FrameType.VideoFrameDelta;
            }
            EncodedImage.Builder builderPoll = this.outputBuilders.poll();
            builderPoll.setBuffer(byteBufferSlice).setFrameType(frameType);
            CodecSpecificInfo codecSpecificInfoRemove = this.codecSpecificInfoMap.remove(Long.valueOf(bufferInfo.presentationTimeUs));
            if (codecSpecificInfoRemove == null) {
                codecSpecificInfoRemove = new CodecSpecificInfo();
            }
            CodecSpecificInfo codecSpecificInfo = codecSpecificInfoRemove;
            int size = this.encodeTimeStamps.size();
            TimeStamps timeStampsPoll = null;
            while (!this.encodeTimeStamps.isEmpty() && (timeStampsPoll = this.encodeTimeStamps.poll()) != null && timeStampsPoll.presentationTimeStampUs != bufferInfo.presentationTimeUs) {
                Logging.i(TAG, "HW encodeTimeStamps. cannot find: " + timeStampsPoll.presentationTimeStampUs + "  presentationTimeUs: " + bufferInfo.presentationTimeUs);
            }
            if (timeStampsPoll != null) {
                iElapsedRealtime = (int) (SystemClock.elapsedRealtime() - timeStampsPoll.encodecStartTimeMs);
                if (iElapsedRealtime > 2000) {
                    Logging.w(TAG, "Very high encode time: " + iElapsedRealtime + "ms.");
                    i = 2000;
                }
                if (this.running) {
                    this.callback.onEncodedFrame(builderPoll.createEncodedImage(), i, size, this.supportCodecs, this.bitrateMode, this.bitrateAdjustment, codecSpecificInfo);
                }
            } else {
                Logging.e(TAG, "HW encodeTimeStamps empty. cannot find: " + bufferInfo.presentationTimeUs);
                iElapsedRealtime = -1;
            }
            i = iElapsedRealtime;
            if (this.running) {
            }
        }
        this.codec.releaseOutputBuffer(iDequeueOutputBuffer, false);
        this.deliveredVideoFrame = true;
    }

    private VideoCodecStatus updateBitrate() {
        if (!this.running) {
            Logging.e(TAG, "update bitrate fail, encoder is not initialized!");
            return VideoCodecStatus.NO_OUTPUT;
        }
        this.adjustedBitrate = this.bitrateAdjuster.getAdjustedBitrateBps();
        try {
            Bundle bundle = new Bundle();
            bundle.putInt("video-bitrate", this.adjustedBitrate);
            this.codec.setParameters(bundle);
            return VideoCodecStatus.OK;
        } catch (IllegalStateException e) {
            Logging.e(TAG, "updateBitrate failed", e);
            return MediaCodecUtils.isMediaCodecException(e);
        }
    }

    private boolean canUseSurface(EglBase.Context context) {
        return (context == null || this.surfaceColorFormat == null) ? false : true;
    }

    protected void fillInputBuffer(ByteBuffer byteBuffer, VideoFrame.Buffer buffer) {
        this.yuvFormat.fillBuffer(byteBuffer, this.alignedWidth, this.alignedHeight, buffer);
    }

    private enum YuvFormat {
        I420 { // from class: io.agora.base.internal.video.HardwareVideoEncoder.YuvFormat.1
            @Override // io.agora.base.internal.video.HardwareVideoEncoder.YuvFormat
            void fillBuffer(ByteBuffer byteBuffer, int i, int i2, VideoFrame.Buffer buffer) {
                VideoFrame.I420Buffer i420 = buffer.toI420();
                int i3 = (i + 1) / 2;
                int i4 = i * i2;
                int i5 = ((i2 + 1) / 2) * i3;
                int i6 = (i5 * 2) + i4;
                if (byteBuffer.capacity() < i6) {
                    throw new IllegalArgumentException("Expected destination buffer capacity to be at least " + i6 + " was " + byteBuffer.capacity());
                }
                byteBuffer.position(0);
                ByteBuffer byteBufferSlice = byteBuffer.slice();
                byteBuffer.position(i4);
                ByteBuffer byteBufferSlice2 = byteBuffer.slice();
                byteBuffer.position(i5 + i4);
                YuvHelper.I420Copy(i420.getDataY(), i420.getStrideY(), i420.getDataU(), i420.getStrideU(), i420.getDataV(), i420.getStrideV(), byteBufferSlice, i, byteBufferSlice2, i3, byteBuffer.slice(), i3, i420.getWidth(), i420.getHeight());
                i420.release();
            }
        },
        NV12 { // from class: io.agora.base.internal.video.HardwareVideoEncoder.YuvFormat.2
            @Override // io.agora.base.internal.video.HardwareVideoEncoder.YuvFormat
            void fillBuffer(ByteBuffer byteBuffer, int i, int i2, VideoFrame.Buffer buffer) {
                fillNV12Buffer(byteBuffer, i, i2, buffer, false);
            }
        },
        NV21 { // from class: io.agora.base.internal.video.HardwareVideoEncoder.YuvFormat.3
            @Override // io.agora.base.internal.video.HardwareVideoEncoder.YuvFormat
            void fillBuffer(ByteBuffer byteBuffer, int i, int i2, VideoFrame.Buffer buffer) {
                fillNV12Buffer(byteBuffer, i, i2, buffer, true);
            }
        };

        abstract void fillBuffer(ByteBuffer byteBuffer, int i, int i2, VideoFrame.Buffer buffer);

        static void fillNV12Buffer(ByteBuffer byteBuffer, int i, int i2, VideoFrame.Buffer buffer, boolean z) {
            VideoFrame.I420Buffer i420 = buffer.toI420();
            int i3 = (i + 1) / 2;
            int i4 = i * i2;
            int i5 = (((i2 + 1) / 2) * i3 * 2) + i4;
            if (byteBuffer.capacity() < i5) {
                throw new IllegalArgumentException("Expected destination buffer capacity to be at least " + i5 + " was " + byteBuffer.capacity());
            }
            byteBuffer.position(0);
            ByteBuffer byteBufferSlice = byteBuffer.slice();
            byteBuffer.position(i4);
            YuvHelper.I420ToNV12(i420.getDataY(), i420.getStrideY(), z ? i420.getDataV() : i420.getDataU(), z ? i420.getStrideV() : i420.getStrideU(), z ? i420.getDataU() : i420.getDataV(), z ? i420.getStrideU() : i420.getStrideV(), byteBufferSlice, i, byteBuffer.slice(), i3 * 2, i420.getWidth(), i420.getHeight());
            i420.release();
        }

        static YuvFormat valueOf(int i, boolean z) {
            if (i == 19) {
                return I420;
            }
            if (i == 21 || i == 2141391872 || i == 2141391876) {
                return z ? NV21 : NV12;
            }
            throw new IllegalArgumentException("Unsupported colorFormat: " + i);
        }
    }

    static boolean objectsEquals(Object obj, Object obj2) {
        return obj == obj2 || (obj != null && obj.equals(obj2));
    }

    @Override // io.agora.base.internal.video.VideoEncoder
    public VideoEncoder.EncoderStyle getEncoderStyle() {
        VideoEncoder.EncoderStyle encoderStyle = this.encoderStyle;
        if (encoderStyle != null) {
            return encoderStyle;
        }
        String cpuName = VideoEncoderWrapper.getCpuName();
        int adjustmentTypeFromParam = parseAdjustmentTypeFromParam();
        VideoEncoder.EncoderStyle encoderStyle2 = BitrateAdjusterHelper.getEncoderStyle(this.codecName, cpuName, parseAdjustmentRebootScheme());
        this.encoderStyle = encoderStyle2;
        if (adjustmentTypeFromParam >= 0) {
            encoderStyle2.bitrateAdjustment = adjustmentTypeFromParam;
        }
        Logging.i(TAG, "encoderStyle: " + this.encoderStyle + " cpuName: " + cpuName);
        BitrateAdjuster bitrateAdjuster = this.bitrateAdjuster;
        if (bitrateAdjuster instanceof FactorBitrateAdjuster) {
            this.encoderStyle.bitrateAdjustNumerator = FactorBitrateAdjuster.FACTOR_LEVEL1;
            VideoEncoder.EncoderStyle encoderStyle3 = this.encoderStyle;
            encoderStyle3.bitrateAdjustDenominator = 1000;
        }
        this.bitrateAdjustment = this.encoderStyle.bitrateAdjustment;
        return this.encoderStyle;
    }

    @Override // io.agora.base.internal.video.VideoEncoder
    public VideoEncoder.VideoHWCodecSpec getVideoHWCodecSpec() {
        int i;
        int i2 = 0;
        String str = this.profileLevelId;
        if (str == null) {
            return new VideoEncoder.VideoHWCodecSpec(this.codecName, this.maxSupportedWidth + "x" + this.maxSupportedHeight, this.bitrateMode, this.useSurfaceMode ? 1 : 0, 0, this.minSupportedBitrate);
        }
        if ("640c1f".equals(str)) {
            i2 = 3;
        } else {
            if (!VideoCodecInfo.H264_CONSTRAINED_MAIN_3_1.equals(this.profileLevelId)) {
                if ("42e01f".equals(this.profileLevelId)) {
                    i = 1;
                }
                return new VideoEncoder.VideoHWCodecSpec(this.codecName, this.maxSupportedWidth + "x" + this.maxSupportedHeight, this.bitrateMode, !this.useSurfaceMode ? 1 : 0, i, this.minSupportedBitrate);
            }
            i2 = 2;
        }
        i = i2;
        return new VideoEncoder.VideoHWCodecSpec(this.codecName, this.maxSupportedWidth + "x" + this.maxSupportedHeight, this.bitrateMode, !this.useSurfaceMode ? 1 : 0, i, this.minSupportedBitrate);
    }
}
