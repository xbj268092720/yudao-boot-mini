package io.rong.common.mp4compose.composer;

import android.media.MediaCodecList;
import android.media.MediaExtractor;
import android.media.MediaFormat;
import android.media.MediaMetadataRetriever;
import android.media.MediaMuxer;
import android.opengl.EGLContext;
import android.util.Size;
import androidx.media3.common.MimeTypes;
import io.rong.common.mp4compose.FillMode;
import io.rong.common.mp4compose.FillModeCustomItem;
import io.rong.common.mp4compose.Rotation;
import io.rong.common.mp4compose.VideoFormatMimeType;
import io.rong.common.mp4compose.filter.GlFilter;
import io.rong.common.mp4compose.logger.Logger;
import io.rong.common.mp4compose.source.DataSource;
import java.io.FileDescriptor;

/* loaded from: classes2.dex */
class Mp4ComposerEngine {
    private static final String AUDIO_PREFIX = "audio/";
    private static final long PROGRESS_INTERVAL_STEPS = 10;
    private static final double PROGRESS_UNKNOWN = -1.0d;
    private static final long SLEEP_TO_WAIT_TRACK_TRANSCODERS = 10;
    private static final String TAG = "Mp4ComposerEngine";
    private static final String VIDEO_PREFIX = "video/";
    private IAudioComposer audioComposer;
    private volatile boolean canceled;
    private long durationUs;
    private final Logger logger;
    private MediaExtractor mediaExtractor;
    private MediaMetadataRetriever mediaMetadataRetriever;
    private MediaMuxer mediaMuxer;
    private ProgressCallback progressCallback;
    private long trimEndMs;
    private long trimStartMs;
    private VideoComposer videoComposer;

    interface ProgressCallback {
        void onCurrentWrittenVideoTime(long timeUs);

        void onProgress(double progress);
    }

    Mp4ComposerEngine(final Logger logger) {
        this.logger = logger;
    }

    void setProgressCallback(ProgressCallback progressCallback) {
        this.progressCallback = progressCallback;
    }

    /* JADX WARN: Multi-variable type inference failed */
    /* JADX WARN: Removed duplicated region for block: B:102:0x0219 A[Catch: RuntimeException -> 0x0228, TryCatch #6 {RuntimeException -> 0x0228, blocks: (B:97:0x020c, B:99:0x0210, B:100:0x0215, B:102:0x0219, B:103:0x021e, B:105:0x0222), top: B:134:0x020c }] */
    /* JADX WARN: Removed duplicated region for block: B:105:0x0222 A[Catch: RuntimeException -> 0x0228, TRY_LEAVE, TryCatch #6 {RuntimeException -> 0x0228, blocks: (B:97:0x020c, B:99:0x0210, B:100:0x0215, B:102:0x0219, B:103:0x021e, B:105:0x0222), top: B:134:0x020c }] */
    /* JADX WARN: Removed duplicated region for block: B:111:0x0232 A[Catch: RuntimeException -> 0x0238, TRY_LEAVE, TryCatch #0 {RuntimeException -> 0x0238, blocks: (B:109:0x022e, B:111:0x0232), top: B:122:0x022e }] */
    /* JADX WARN: Removed duplicated region for block: B:117:0x0242 A[Catch: RuntimeException -> 0x0248, TRY_LEAVE, TryCatch #5 {RuntimeException -> 0x0248, blocks: (B:115:0x023e, B:117:0x0242), top: B:132:0x023e }] */
    /* JADX WARN: Removed duplicated region for block: B:153:? A[RETURN, SYNTHETIC] */
    /* JADX WARN: Removed duplicated region for block: B:155:? A[SYNTHETIC] */
    /* JADX WARN: Removed duplicated region for block: B:56:0x0191  */
    /* JADX WARN: Removed duplicated region for block: B:79:0x01d3 A[Catch: RuntimeException -> 0x01d9, TRY_LEAVE, TryCatch #11 {RuntimeException -> 0x01d9, blocks: (B:77:0x01cf, B:79:0x01d3), top: B:144:0x01cf }] */
    /* JADX WARN: Removed duplicated region for block: B:85:0x01e5 A[Catch: RuntimeException -> 0x01eb, TRY_LEAVE, TryCatch #4 {RuntimeException -> 0x01eb, blocks: (B:83:0x01e1, B:85:0x01e5), top: B:130:0x01e1 }] */
    /* JADX WARN: Removed duplicated region for block: B:99:0x0210 A[Catch: RuntimeException -> 0x0228, TryCatch #6 {RuntimeException -> 0x0228, blocks: (B:97:0x020c, B:99:0x0210, B:100:0x0215, B:102:0x0219, B:103:0x021e, B:105:0x0222), top: B:134:0x020c }] */
    /* JADX WARN: Type inference failed for: r2v1 */
    /* JADX WARN: Type inference failed for: r2v2, types: [android.media.MediaExtractor, android.media.MediaMetadataRetriever, android.media.MediaMuxer, io.rong.common.mp4compose.composer.IAudioComposer, io.rong.common.mp4compose.composer.VideoComposer] */
    /* JADX WARN: Type inference failed for: r2v21 */
    /* JADX WARN: Type inference failed for: r2v22 */
    /* JADX WARN: Type inference failed for: r2v23, types: [android.media.MediaMetadataRetriever, android.media.MediaMuxer] */
    /* JADX WARN: Type inference failed for: r2v25 */
    /* JADX WARN: Type inference failed for: r2v26 */
    /* JADX WARN: Type inference failed for: r2v27, types: [android.media.MediaExtractor, io.rong.common.mp4compose.composer.IAudioComposer] */
    /* JADX WARN: Type inference failed for: r2v28 */
    /* JADX WARN: Type inference failed for: r2v31 */
    /* JADX WARN: Type inference failed for: r2v32 */
    /* JADX WARN: Type inference failed for: r2v33 */
    /* JADX WARN: Type inference failed for: r2v5 */
    /*
        Code decompiled incorrectly, please refer to instructions dump.
    */
    void compose(DataSource dataSource, String str, FileDescriptor fileDescriptor, Size size, GlFilter glFilter, int i, boolean z, Rotation rotation, Size size2, FillMode fillMode, FillModeCustomItem fillModeCustomItem, float f, boolean z2, boolean z3, boolean z4, long j, long j2, VideoFormatMimeType videoFormatMimeType, EGLContext eGLContext) throws Throwable {
        String str2;
        String str3;
        String str4;
        String str5;
        ?? r2;
        Throwable th;
        MediaMetadataRetriever mediaMetadataRetriever;
        MediaMuxer mediaMuxer;
        VideoComposer videoComposer;
        IAudioComposer iAudioComposer;
        MediaExtractor mediaExtractor;
        ?? r22;
        String str6;
        ?? r23;
        MediaMetadataRetriever mediaMetadataRetriever2;
        MediaMuxer mediaMuxer2;
        try {
            MediaExtractor mediaExtractor2 = new MediaExtractor();
            this.mediaExtractor = mediaExtractor2;
            dataSource.setMediaExtractorDataSource(mediaExtractor2);
            if (str == null) {
                try {
                    this.mediaMuxer = new MediaMuxer(fileDescriptor, 0);
                } catch (Throwable th2) {
                    th = th2;
                    str2 = "Could not shutdown mediaExtractor, codecs and mediaMuxer pipeline.";
                    str3 = TAG;
                    str4 = "Failed to release mediaMuxer.";
                    str5 = "Failed to release mediaMetadataRetriever.";
                    r2 = 0;
                    try {
                        videoComposer = this.videoComposer;
                        if (videoComposer != null) {
                        }
                        iAudioComposer = this.audioComposer;
                        if (iAudioComposer != null) {
                        }
                        mediaExtractor = this.mediaExtractor;
                        if (mediaExtractor != null) {
                        }
                    } catch (RuntimeException e) {
                        this.logger.error(str3, str2, e);
                    }
                    try {
                        mediaMuxer = this.mediaMuxer;
                        if (mediaMuxer != null) {
                        }
                    } catch (RuntimeException e2) {
                        this.logger.error(str3, str4, e2);
                    }
                    try {
                        mediaMetadataRetriever = this.mediaMetadataRetriever;
                        if (mediaMetadataRetriever != null) {
                        }
                    } catch (RuntimeException e3) {
                        this.logger.error(str3, str5, e3);
                        throw th;
                    }
                }
            } else {
                this.mediaMuxer = new MediaMuxer(str, 0);
            }
            MediaMetadataRetriever mediaMetadataRetriever3 = new MediaMetadataRetriever();
            this.mediaMetadataRetriever = mediaMetadataRetriever3;
            dataSource.setMediaMetadataRetrieverDataSource(mediaMetadataRetriever3);
            this.trimStartMs = j;
            this.trimEndMs = j2;
            if (j2 != -1) {
                this.durationUs = (j2 - j) * 1000;
            } else {
                try {
                    this.durationUs = Long.parseLong(this.mediaMetadataRetriever.extractMetadata(9)) * 1000;
                } catch (NumberFormatException unused) {
                    this.durationUs = -1L;
                }
            }
            this.logger.debug(TAG, "Duration (us): " + this.durationUs);
            MuxRender muxRender = new MuxRender(this.mediaMuxer, this.logger);
            int i2 = -1;
            int i3 = -1;
            for (int i4 = 0; i4 < this.mediaExtractor.getTrackCount(); i4++) {
                String string = this.mediaExtractor.getTrackFormat(i4).getString("mime");
                if (string != null) {
                    if (string.startsWith(VIDEO_PREFIX)) {
                        i3 = i4;
                    } else if (string.startsWith(AUDIO_PREFIX)) {
                        i2 = i4;
                    }
                }
            }
            try {
                int i5 = i2;
                int i6 = i3;
                try {
                    VideoComposer videoComposer2 = new VideoComposer(this.mediaExtractor, i3, createVideoOutputFormatWithAvailableEncoders(videoFormatMimeType, i, size, rotation), muxRender, f, j, j2, this.logger);
                    this.videoComposer = videoComposer2;
                    videoComposer2.setUp(glFilter, rotation, size, size2, fillMode, fillModeCustomItem, z3, z4, eGLContext);
                    this.mediaExtractor.selectTrack(i6);
                    if (i5 >= 0) {
                        try {
                            if (this.mediaMetadataRetriever.extractMetadata(16) != null && !z) {
                                MediaFormat trackFormat = this.mediaExtractor.getTrackFormat(i5);
                                MediaFormat mediaFormatCreateAudioOutputFormat = createAudioOutputFormat(trackFormat);
                                double d = f;
                                if (d >= 0.99d && d <= 1.01d && mediaFormatCreateAudioOutputFormat.equals(trackFormat)) {
                                    this.audioComposer = new AudioComposer(this.mediaExtractor, i5, muxRender, j, j2, this.logger);
                                } else {
                                    this.audioComposer = new RemixAudioComposer(this.mediaExtractor, i5, mediaFormatCreateAudioOutputFormat, muxRender, f, z2, j, j2);
                                }
                                this.audioComposer.setup();
                                this.mediaExtractor.selectTrack(i5);
                                this.mediaExtractor.seekTo(j * 1000, 0);
                                runPipelines();
                            } else {
                                this.mediaExtractor.seekTo(j * 1000, 0);
                                runPipelinesNoAudio();
                            }
                        } catch (Throwable th3) {
                            th = th3;
                            str5 = "Failed to release mediaMetadataRetriever.";
                            str3 = TAG;
                            str2 = "Could not shutdown mediaExtractor, codecs and mediaMuxer pipeline.";
                            str4 = "Failed to release mediaMuxer.";
                            r2 = 0;
                            videoComposer = this.videoComposer;
                            if (videoComposer != null) {
                                videoComposer.release();
                                this.videoComposer = r2;
                            }
                            iAudioComposer = this.audioComposer;
                            if (iAudioComposer != null) {
                                iAudioComposer.release();
                                this.audioComposer = r2;
                            }
                            mediaExtractor = this.mediaExtractor;
                            if (mediaExtractor != null) {
                                mediaExtractor.release();
                                this.mediaExtractor = r2;
                            }
                            mediaMuxer = this.mediaMuxer;
                            if (mediaMuxer != null) {
                                mediaMuxer.release();
                                this.mediaMuxer = r2;
                            }
                            mediaMetadataRetriever = this.mediaMetadataRetriever;
                            if (mediaMetadataRetriever != null) {
                                mediaMetadataRetriever.release();
                                this.mediaMetadataRetriever = r2;
                                throw th;
                            }
                            throw th;
                        }
                    }
                    this.mediaMuxer.stop();
                    try {
                        VideoComposer videoComposer3 = this.videoComposer;
                        if (videoComposer3 != null) {
                            videoComposer3.release();
                            r22 = 0;
                            r22 = 0;
                            try {
                                this.videoComposer = null;
                            } catch (RuntimeException e4) {
                                e = e4;
                                Logger logger = this.logger;
                                str6 = TAG;
                                logger.error(str6, "Could not shutdown mediaExtractor, codecs and mediaMuxer pipeline.", e);
                                r23 = r22;
                                mediaMuxer2 = this.mediaMuxer;
                                if (mediaMuxer2 != null) {
                                }
                                mediaMetadataRetriever2 = this.mediaMetadataRetriever;
                                if (mediaMetadataRetriever2 == null) {
                                }
                            }
                        } else {
                            r22 = 0;
                        }
                        IAudioComposer iAudioComposer2 = this.audioComposer;
                        if (iAudioComposer2 != null) {
                            iAudioComposer2.release();
                            this.audioComposer = r22;
                        }
                        MediaExtractor mediaExtractor3 = this.mediaExtractor;
                        if (mediaExtractor3 != null) {
                            mediaExtractor3.release();
                            this.mediaExtractor = r22;
                        }
                        str6 = TAG;
                        r23 = r22;
                    } catch (RuntimeException e5) {
                        e = e5;
                        r22 = 0;
                    }
                    try {
                        mediaMuxer2 = this.mediaMuxer;
                        if (mediaMuxer2 != null) {
                            mediaMuxer2.release();
                            this.mediaMuxer = r23;
                        }
                    } catch (RuntimeException e6) {
                        this.logger.error(str6, "Failed to release mediaMuxer.", e6);
                    }
                    try {
                        mediaMetadataRetriever2 = this.mediaMetadataRetriever;
                        if (mediaMetadataRetriever2 == null) {
                            mediaMetadataRetriever2.release();
                            this.mediaMetadataRetriever = r23;
                        }
                    } catch (RuntimeException e7) {
                        this.logger.error(str6, "Failed to release mediaMetadataRetriever.", e7);
                    }
                } catch (Throwable th4) {
                    th = th4;
                    str5 = "Failed to release mediaMetadataRetriever.";
                    str3 = TAG;
                    str2 = "Could not shutdown mediaExtractor, codecs and mediaMuxer pipeline.";
                    str4 = "Failed to release mediaMuxer.";
                    r2 = 0;
                    th = th;
                    videoComposer = this.videoComposer;
                    if (videoComposer != null) {
                    }
                    iAudioComposer = this.audioComposer;
                    if (iAudioComposer != null) {
                    }
                    mediaExtractor = this.mediaExtractor;
                    if (mediaExtractor != null) {
                    }
                    mediaMuxer = this.mediaMuxer;
                    if (mediaMuxer != null) {
                    }
                    mediaMetadataRetriever = this.mediaMetadataRetriever;
                    if (mediaMetadataRetriever != null) {
                    }
                }
            } catch (Throwable th5) {
                th = th5;
                str2 = "Could not shutdown mediaExtractor, codecs and mediaMuxer pipeline.";
                str3 = TAG;
                str5 = "Failed to release mediaMetadataRetriever.";
                str4 = "Failed to release mediaMuxer.";
            }
        } catch (Throwable th6) {
            th = th6;
            str2 = "Could not shutdown mediaExtractor, codecs and mediaMuxer pipeline.";
            str3 = TAG;
            str4 = "Failed to release mediaMuxer.";
            str5 = "Failed to release mediaMetadataRetriever.";
        }
    }

    void cancel() {
        this.canceled = true;
    }

    boolean isCanceled() {
        return this.canceled;
    }

    private static MediaFormat createVideoOutputFormatWithAvailableEncoders(final VideoFormatMimeType mimeType, final int bitrate, final Size outputResolution, Rotation rotation) {
        MediaCodecList mediaCodecList = new MediaCodecList(0);
        if (mimeType != VideoFormatMimeType.AUTO) {
            MediaFormat mediaFormatCreateVideoFormat = createVideoFormat(mimeType.getFormat(), bitrate, outputResolution, rotation);
            if (mediaCodecList.findEncoderForFormat(mediaFormatCreateVideoFormat) != null) {
                return mediaFormatCreateVideoFormat;
            }
        }
        MediaFormat mediaFormatCreateVideoFormat2 = createVideoFormat(VideoFormatMimeType.HEVC.getFormat(), bitrate, outputResolution, rotation);
        if (mediaCodecList.findEncoderForFormat(mediaFormatCreateVideoFormat2) != null) {
            return mediaFormatCreateVideoFormat2;
        }
        MediaFormat mediaFormatCreateVideoFormat3 = createVideoFormat(VideoFormatMimeType.AVC.getFormat(), bitrate, outputResolution, rotation);
        if (mediaCodecList.findEncoderForFormat(mediaFormatCreateVideoFormat3) != null) {
            return mediaFormatCreateVideoFormat3;
        }
        MediaFormat mediaFormatCreateVideoFormat4 = createVideoFormat(VideoFormatMimeType.MPEG4.getFormat(), bitrate, outputResolution, rotation);
        return mediaCodecList.findEncoderForFormat(mediaFormatCreateVideoFormat4) != null ? mediaFormatCreateVideoFormat4 : createVideoFormat(VideoFormatMimeType.AVC.getFormat(), bitrate, outputResolution, rotation);
    }

    private static MediaFormat createAudioOutputFormat(final MediaFormat inputFormat) {
        if (MimeTypes.AUDIO_AAC.equals(inputFormat.getString("mime"))) {
            return inputFormat;
        }
        MediaFormat mediaFormat = new MediaFormat();
        mediaFormat.setString("mime", MimeTypes.AUDIO_AAC);
        mediaFormat.setInteger("aac-profile", 2);
        mediaFormat.setInteger("sample-rate", inputFormat.getInteger("sample-rate"));
        mediaFormat.setInteger("bitrate", 128000);
        mediaFormat.setInteger("channel-count", inputFormat.getInteger("channel-count"));
        return mediaFormat;
    }

    private static MediaFormat createVideoFormat(final String mimeType, final int bitrate, final Size outputResolution, Rotation rotation) {
        int width = outputResolution.getWidth();
        int height = outputResolution.getHeight();
        if (rotation.getRotation() == Rotation.ROTATION_90.getRotation() || rotation.getRotation() == Rotation.ROTATION_270.getRotation()) {
            width = outputResolution.getHeight();
            height = outputResolution.getWidth();
        }
        MediaFormat mediaFormatCreateVideoFormat = MediaFormat.createVideoFormat(mimeType, width, height);
        mediaFormatCreateVideoFormat.setInteger("bitrate", bitrate);
        mediaFormatCreateVideoFormat.setInteger("frame-rate", 30);
        mediaFormatCreateVideoFormat.setInteger("i-frame-interval", 1);
        mediaFormatCreateVideoFormat.setInteger("color-format", 2130708361);
        return mediaFormatCreateVideoFormat;
    }

    private void runPipelines() throws InterruptedException {
        ProgressCallback progressCallback;
        long j = 0;
        if (this.durationUs <= 0 && (progressCallback = this.progressCallback) != null) {
            progressCallback.onProgress(PROGRESS_UNKNOWN);
        }
        long j2 = 0;
        while (!this.canceled) {
            if (this.videoComposer.isFinished() && this.audioComposer.isFinished()) {
                return;
            }
            boolean z = this.videoComposer.stepPipeline() || this.audioComposer.stepPipeline();
            j2++;
            if (this.durationUs > j && j2 % 10 == j) {
                long writtenPresentationTimeUs = this.videoComposer.getWrittenPresentationTimeUs();
                ProgressCallback progressCallback2 = this.progressCallback;
                if (progressCallback2 != null) {
                    progressCallback2.onCurrentWrittenVideoTime(writtenPresentationTimeUs);
                }
                double dMin = ((this.videoComposer.isFinished() ? 1.0d : Math.min(1.0d, getWrittenPresentationTimeUs(writtenPresentationTimeUs) / this.durationUs)) + (this.audioComposer.isFinished() ? 1.0d : Math.min(1.0d, getWrittenPresentationTimeUs(this.audioComposer.getWrittenPresentationTimeUs()) / this.durationUs))) / 2.0d;
                ProgressCallback progressCallback3 = this.progressCallback;
                if (progressCallback3 != null) {
                    progressCallback3.onProgress(dMin);
                }
            }
            if (!z) {
                try {
                    Thread.sleep(10L);
                } catch (InterruptedException unused) {
                    Thread.currentThread().interrupt();
                }
            }
            j = 0;
        }
    }

    private long getWrittenPresentationTimeUs(long time) {
        return Math.max(0L, time - (this.trimStartMs * 1000));
    }

    private void runPipelinesNoAudio() throws InterruptedException {
        ProgressCallback progressCallback;
        if (this.durationUs <= 0 && (progressCallback = this.progressCallback) != null) {
            progressCallback.onProgress(PROGRESS_UNKNOWN);
        }
        long j = 0;
        while (!this.canceled && !this.videoComposer.isFinished()) {
            boolean zStepPipeline = this.videoComposer.stepPipeline();
            j++;
            if (this.durationUs > 0 && j % 10 == 0) {
                long writtenPresentationTimeUs = this.videoComposer.getWrittenPresentationTimeUs();
                ProgressCallback progressCallback2 = this.progressCallback;
                if (progressCallback2 != null) {
                    progressCallback2.onCurrentWrittenVideoTime(writtenPresentationTimeUs);
                }
                double dMin = this.videoComposer.isFinished() ? 1.0d : Math.min(1.0d, getWrittenPresentationTimeUs(writtenPresentationTimeUs) / this.durationUs);
                ProgressCallback progressCallback3 = this.progressCallback;
                if (progressCallback3 != null) {
                    progressCallback3.onProgress(dMin);
                }
            }
            if (!zStepPipeline) {
                try {
                    Thread.sleep(10L);
                } catch (InterruptedException unused) {
                    Thread.currentThread().interrupt();
                }
            }
        }
    }
}
