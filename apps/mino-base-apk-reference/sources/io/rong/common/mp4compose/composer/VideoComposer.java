package io.rong.common.mp4compose.composer;

import android.media.MediaCodec;
import android.media.MediaCodecList;
import android.media.MediaCrypto;
import android.media.MediaExtractor;
import android.media.MediaFormat;
import android.opengl.EGLContext;
import android.text.TextUtils;
import android.util.Size;
import android.view.Surface;
import io.rong.common.mp4compose.FillMode;
import io.rong.common.mp4compose.FillModeCustomItem;
import io.rong.common.mp4compose.Rotation;
import io.rong.common.mp4compose.SampleType;
import io.rong.common.mp4compose.filter.GlFilter;
import io.rong.common.mp4compose.logger.Logger;
import io.rong.imlib.RongRuntimeException;
import java.io.IOException;
import java.util.concurrent.TimeUnit;

/* loaded from: classes2.dex */
class VideoComposer {
    private static final int DRAIN_STATE_CONSUMED = 2;
    private static final int DRAIN_STATE_NONE = 0;
    private static final int DRAIN_STATE_SHOULD_RETRY_IMMEDIATELY = 1;
    private static final String TAG = "VideoComposer";
    private MediaFormat actualOutputFormat;
    private final MediaCodec.BufferInfo bufferInfo = new MediaCodec.BufferInfo();
    private MediaCodec decoder;
    private boolean decoderStarted;
    private DecoderSurface decoderSurface;
    private MediaCodec encoder;
    private boolean encoderStarted;
    private EncoderSurface encoderSurface;
    private boolean isDecoderEOS;
    private boolean isEncoderEOS;
    private boolean isExtractorEOS;
    private final Logger logger;
    private final MediaExtractor mediaExtractor;
    private final MuxRender muxRender;
    private final MediaFormat outputFormat;
    private final float timeScale;
    private final int trackIndex;
    private final long trimEndUs;
    private final long trimStartUs;
    private long writtenPresentationTimeUs;

    VideoComposer(MediaExtractor mediaExtractor, int trackIndex, MediaFormat outputFormat, MuxRender muxRender, float timeScale, final long trimStartMs, final long trimEndMs, Logger logger) {
        this.mediaExtractor = mediaExtractor;
        this.trackIndex = trackIndex;
        this.outputFormat = outputFormat;
        this.muxRender = muxRender;
        this.timeScale = timeScale;
        this.trimStartUs = TimeUnit.MILLISECONDS.toMicros(trimStartMs);
        this.trimEndUs = trimEndMs != -1 ? TimeUnit.MILLISECONDS.toMicros(trimEndMs) : trimEndMs;
        this.logger = logger;
    }

    void setUp(GlFilter filter, Rotation rotation, Size outputResolution, Size inputResolution, FillMode fillMode, FillModeCustomItem fillModeCustomItem, final boolean flipVertical, final boolean flipHorizontal, final EGLContext shareContext) {
        try {
            if (rotation.getRotation() == Rotation.ROTATION_90.getRotation() || rotation.getRotation() == Rotation.ROTATION_270.getRotation()) {
                int integer = this.outputFormat.getInteger("width");
                int integer2 = this.outputFormat.getInteger("height");
                this.outputFormat.setInteger("height", integer);
                this.outputFormat.setInteger("width", integer2);
            }
            String supportMediaCodecName = getSupportMediaCodecName(this.outputFormat, true);
            if (!TextUtils.isEmpty(supportMediaCodecName)) {
                this.encoder = MediaCodec.createByCodecName(supportMediaCodecName);
            } else {
                this.encoder = MediaCodec.createEncoderByType(this.outputFormat.getString("mime"));
            }
            this.encoder.configure(this.outputFormat, (Surface) null, (MediaCrypto) null, 1);
            EncoderSurface encoderSurface = new EncoderSurface(this.encoder.createInputSurface(), shareContext);
            this.encoderSurface = encoderSurface;
            encoderSurface.makeCurrent();
            this.encoder.start();
            this.encoderStarted = true;
            MediaFormat trackFormat = this.mediaExtractor.getTrackFormat(this.trackIndex);
            this.mediaExtractor.seekTo(this.trimStartUs, 0);
            if (trackFormat.containsKey("rotation-degrees")) {
                trackFormat.setInteger("rotation-degrees", 0);
            }
            DecoderSurface decoderSurface = new DecoderSurface(filter, this.logger);
            this.decoderSurface = decoderSurface;
            decoderSurface.setRotation(rotation);
            this.decoderSurface.setOutputResolution(outputResolution);
            this.decoderSurface.setInputResolution(inputResolution);
            this.decoderSurface.setFillMode(fillMode);
            this.decoderSurface.setFillModeCustomItem(fillModeCustomItem);
            this.decoderSurface.setFlipHorizontal(flipHorizontal);
            this.decoderSurface.setFlipVertical(flipVertical);
            this.decoderSurface.completeParams();
            try {
                String supportMediaCodecName2 = getSupportMediaCodecName(trackFormat, false);
                if (!TextUtils.isEmpty(supportMediaCodecName2)) {
                    this.decoder = MediaCodec.createByCodecName(supportMediaCodecName2);
                } else {
                    this.decoder = MediaCodec.createDecoderByType(trackFormat.getString("mime"));
                }
                this.decoder.configure(trackFormat, this.decoderSurface.getSurface(), (MediaCrypto) null, 0);
                this.decoder.start();
                this.decoderStarted = true;
            } catch (IOException e) {
                throw new IllegalStateException(e);
            }
        } catch (IOException e2) {
            throw new IllegalStateException(e2);
        }
    }

    private String getSupportMediaCodecName(MediaFormat mediaFormat, boolean isEncoder) {
        MediaCodecList mediaCodecList = new MediaCodecList(0);
        if (isEncoder) {
            return mediaCodecList.findEncoderForFormat(mediaFormat);
        }
        return mediaCodecList.findDecoderForFormat(mediaFormat);
    }

    boolean stepPipeline() {
        int iDrainDecoder;
        boolean z = false;
        while (drainEncoder() != 0) {
            z = true;
        }
        do {
            iDrainDecoder = drainDecoder();
            if (iDrainDecoder != 0) {
                z = true;
            }
        } while (iDrainDecoder == 1);
        while (drainExtractor() != 0) {
            z = true;
        }
        return z;
    }

    long getWrittenPresentationTimeUs() {
        return (long) (this.writtenPresentationTimeUs * this.timeScale);
    }

    boolean isFinished() {
        return this.isEncoderEOS;
    }

    void release() {
        DecoderSurface decoderSurface = this.decoderSurface;
        if (decoderSurface != null) {
            decoderSurface.release();
            this.decoderSurface = null;
        }
        EncoderSurface encoderSurface = this.encoderSurface;
        if (encoderSurface != null) {
            encoderSurface.release();
            this.encoderSurface = null;
        }
        MediaCodec mediaCodec = this.decoder;
        if (mediaCodec != null) {
            if (this.decoderStarted) {
                mediaCodec.stop();
            }
            this.decoder.release();
            this.decoder = null;
        }
        MediaCodec mediaCodec2 = this.encoder;
        if (mediaCodec2 != null) {
            if (this.encoderStarted) {
                mediaCodec2.stop();
            }
            this.encoder.release();
            this.encoder = null;
        }
    }

    private int drainExtractor() throws MediaCodec.CryptoException {
        int iDequeueInputBuffer;
        if (this.isExtractorEOS) {
            return 0;
        }
        int sampleTrackIndex = this.mediaExtractor.getSampleTrackIndex();
        this.logger.debug(TAG, "drainExtractor trackIndex:" + sampleTrackIndex);
        if ((sampleTrackIndex >= 0 && sampleTrackIndex != this.trackIndex) || (iDequeueInputBuffer = this.decoder.dequeueInputBuffer(0L)) < 0) {
            return 0;
        }
        if (sampleTrackIndex >= 0) {
            long j = this.writtenPresentationTimeUs;
            long j2 = this.trimEndUs;
            if (j < j2 || j2 == -1) {
                this.decoder.queueInputBuffer(iDequeueInputBuffer, 0, this.mediaExtractor.readSampleData(this.decoder.getInputBuffer(iDequeueInputBuffer), 0), (long) (this.mediaExtractor.getSampleTime() / this.timeScale), (this.mediaExtractor.getSampleFlags() & 1) != 0 ? 1 : 0);
                this.mediaExtractor.advance();
                return 2;
            }
        }
        this.isExtractorEOS = true;
        this.decoder.queueInputBuffer(iDequeueInputBuffer, 0, 0, 0L, 4);
        this.mediaExtractor.unselectTrack(this.trackIndex);
        return 0;
    }

    private int drainDecoder() {
        boolean z = false;
        if (this.isDecoderEOS) {
            return 0;
        }
        int iDequeueOutputBuffer = this.decoder.dequeueOutputBuffer(this.bufferInfo, 0L);
        if (iDequeueOutputBuffer == -3 || iDequeueOutputBuffer == -2) {
            return 1;
        }
        if (iDequeueOutputBuffer == -1) {
            return 0;
        }
        if ((this.bufferInfo.flags & 4) != 0) {
            this.encoder.signalEndOfInputStream();
            this.isDecoderEOS = true;
            this.bufferInfo.size = 0;
        }
        if (this.bufferInfo.size > 0 && this.bufferInfo.presentationTimeUs >= this.trimStartUs) {
            long j = this.bufferInfo.presentationTimeUs;
            long j2 = this.trimEndUs;
            if (j <= j2 || j2 == -1) {
                z = true;
            }
        }
        this.decoder.releaseOutputBuffer(iDequeueOutputBuffer, z);
        if (!z) {
            if (this.bufferInfo.presentationTimeUs == 0) {
                return 2;
            }
            this.writtenPresentationTimeUs = this.bufferInfo.presentationTimeUs;
            return 2;
        }
        this.decoderSurface.awaitNewImage();
        this.decoderSurface.drawImage();
        this.encoderSurface.setPresentationTime(this.bufferInfo.presentationTimeUs * 1000);
        this.encoderSurface.swapBuffers();
        return 2;
    }

    private int drainEncoder() {
        if (this.isEncoderEOS) {
            return 0;
        }
        int iDequeueOutputBuffer = this.encoder.dequeueOutputBuffer(this.bufferInfo, 0L);
        if (iDequeueOutputBuffer == -3) {
            return 1;
        }
        if (iDequeueOutputBuffer == -2) {
            if (this.actualOutputFormat != null) {
                throw new RongRuntimeException("Video output format changed twice.");
            }
            this.actualOutputFormat = this.encoder.getOutputFormat();
            this.muxRender.setOutputFormat(SampleType.VIDEO, this.actualOutputFormat);
            this.muxRender.onSetOutputFormat();
            return 1;
        }
        if (iDequeueOutputBuffer == -1) {
            return 0;
        }
        if (this.actualOutputFormat == null) {
            throw new RongRuntimeException("Could not determine actual output format.");
        }
        if ((this.bufferInfo.flags & 4) != 0) {
            this.isEncoderEOS = true;
            MediaCodec.BufferInfo bufferInfo = this.bufferInfo;
            bufferInfo.set(0, 0, 0L, bufferInfo.flags);
        }
        if ((this.bufferInfo.flags & 2) != 0) {
            this.encoder.releaseOutputBuffer(iDequeueOutputBuffer, false);
            return 1;
        }
        this.muxRender.writeSampleData(SampleType.VIDEO, this.encoder.getOutputBuffer(iDequeueOutputBuffer), this.bufferInfo);
        this.writtenPresentationTimeUs = this.bufferInfo.presentationTimeUs;
        this.encoder.releaseOutputBuffer(iDequeueOutputBuffer, false);
        return 2;
    }
}
