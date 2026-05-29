package io.rong.common.mp4compose.composer;

import android.media.MediaCodec;
import android.media.MediaCrypto;
import android.media.MediaExtractor;
import android.media.MediaFormat;
import android.view.Surface;
import androidx.media3.common.MimeTypes;
import io.rong.common.mp4compose.SampleType;
import java.io.IOException;
import java.util.concurrent.TimeUnit;

/* loaded from: classes2.dex */
class RemixAudioComposer implements IAudioComposer {
    private static final int DRAIN_STATE_CONSUMED = 2;
    private static final int DRAIN_STATE_NONE = 0;
    private static final int DRAIN_STATE_SHOULD_RETRY_IMMEDIATELY = 1;
    private static final SampleType SAMPLE_TYPE = SampleType.AUDIO;
    private MediaFormat actualOutputFormat;
    private boolean addPrimingDelay;
    private AudioChannelWithSP audioChannel;
    private MediaCodec decoder;
    private boolean decoderStarted;
    private MediaCodec encoder;
    private boolean encoderStarted;
    private final MediaExtractor extractor;
    private int frameCounter;
    private boolean isDecoderEOS;
    private boolean isEncoderEOS;
    private boolean isExtractorEOS;
    private final boolean isPitchChanged;
    private final MuxRender muxer;
    private final MediaFormat outputFormat;
    private long primingDelay;
    private final float timeScale;
    private final int trackIndex;
    private final long trimEndUs;
    private final long trimStartUs;
    private long writtenPresentationTimeUs;
    private final MediaCodec.BufferInfo bufferInfo = new MediaCodec.BufferInfo();
    int numTracks = 0;

    RemixAudioComposer(MediaExtractor extractor, int trackIndex, MediaFormat outputFormat, MuxRender muxer, float timeScale, boolean isPitchChanged, long trimStartMs, long trimEndMs) {
        this.extractor = extractor;
        this.trackIndex = trackIndex;
        this.outputFormat = outputFormat;
        this.muxer = muxer;
        this.timeScale = timeScale;
        this.isPitchChanged = isPitchChanged;
        this.trimStartUs = TimeUnit.MILLISECONDS.toMicros(trimStartMs);
        this.trimEndUs = trimEndMs != -1 ? TimeUnit.MILLISECONDS.toMicros(trimEndMs) : trimEndMs;
    }

    @Override // io.rong.common.mp4compose.composer.IAudioComposer
    public void setup() throws IOException {
        this.extractor.selectTrack(this.trackIndex);
        try {
            MediaCodec mediaCodecCreateEncoderByType = MediaCodec.createEncoderByType(this.outputFormat.getString("mime"));
            this.encoder = mediaCodecCreateEncoderByType;
            mediaCodecCreateEncoderByType.configure(this.outputFormat, (Surface) null, (MediaCrypto) null, 1);
            this.encoder.start();
            this.encoderStarted = true;
            MediaFormat trackFormat = this.extractor.getTrackFormat(this.trackIndex);
            try {
                MediaCodec mediaCodecCreateDecoderByType = MediaCodec.createDecoderByType(trackFormat.getString("mime"));
                this.decoder = mediaCodecCreateDecoderByType;
                mediaCodecCreateDecoderByType.configure(trackFormat, (Surface) null, (MediaCrypto) null, 0);
                this.decoder.start();
                this.decoderStarted = true;
                this.audioChannel = new AudioChannelWithSP(this.decoder, this.encoder, this.outputFormat, this.timeScale, this.isPitchChanged);
            } catch (IOException e) {
                throw new IllegalStateException(e);
            }
        } catch (IOException e2) {
            throw new IllegalStateException(e2);
        }
    }

    @Override // io.rong.common.mp4compose.composer.IAudioComposer
    public boolean stepPipeline() {
        boolean z = false;
        while (drainEncoder(0L) != 0) {
            z = true;
        }
        while (!this.audioChannel.isAnyPendingBuffIndex()) {
            int iDrainDecoder = drainDecoder(0L);
            if (iDrainDecoder != 0) {
                z = true;
            }
            if (iDrainDecoder != 1) {
                break;
            }
        }
        while (this.audioChannel.feedEncoder(0L)) {
            z = true;
        }
        while (drainExtractor(0L) != 0) {
            z = true;
        }
        return z;
    }

    private int drainExtractor(long timeoutUs) throws MediaCodec.CryptoException {
        int iDequeueInputBuffer;
        if (this.isExtractorEOS) {
            return 0;
        }
        int sampleTrackIndex = this.extractor.getSampleTrackIndex();
        if ((sampleTrackIndex >= 0 && sampleTrackIndex != this.trackIndex) || (iDequeueInputBuffer = this.decoder.dequeueInputBuffer(timeoutUs)) < 0) {
            return 0;
        }
        if (sampleTrackIndex >= 0) {
            long j = this.writtenPresentationTimeUs;
            long j2 = this.trimEndUs;
            if (j < j2 || j2 == -1) {
                this.decoder.queueInputBuffer(iDequeueInputBuffer, 0, this.extractor.readSampleData(this.decoder.getInputBuffer(iDequeueInputBuffer), 0), this.extractor.getSampleTime(), (this.extractor.getSampleFlags() & 1) != 0 ? 1 : 0);
                this.extractor.advance();
                this.numTracks++;
                return 2;
            }
        }
        this.isExtractorEOS = true;
        this.decoder.queueInputBuffer(iDequeueInputBuffer, 0, 0, 0L, 4);
        this.extractor.unselectTrack(this.trackIndex);
        return 0;
    }

    private int drainDecoder(long timeoutUs) {
        if (this.isDecoderEOS) {
            return 0;
        }
        int iDequeueOutputBuffer = this.decoder.dequeueOutputBuffer(this.bufferInfo, timeoutUs);
        if (iDequeueOutputBuffer != -3) {
            if (iDequeueOutputBuffer != -2) {
                if (iDequeueOutputBuffer == -1) {
                    return 0;
                }
                if ((this.bufferInfo.flags & 4) != 0) {
                    this.isDecoderEOS = true;
                    this.audioChannel.drainDecoderBufferAndQueue(-1, 0L);
                    return 2;
                }
                if (this.bufferInfo.size <= 0) {
                    return 2;
                }
                this.audioChannel.drainDecoderBufferAndQueue(iDequeueOutputBuffer, this.bufferInfo.presentationTimeUs);
                return 2;
            }
            this.audioChannel.setActualDecodedFormat(this.decoder.getOutputFormat());
        }
        return 1;
    }

    private int drainEncoder(long timeoutUs) {
        if (this.isEncoderEOS) {
            return 0;
        }
        int iDequeueOutputBuffer = this.encoder.dequeueOutputBuffer(this.bufferInfo, timeoutUs);
        if (iDequeueOutputBuffer == -3) {
            return 1;
        }
        if (iDequeueOutputBuffer == -2) {
            if (this.actualOutputFormat != null) {
                throw new RuntimeException("Audio output format changed twice.");
            }
            MediaFormat outputFormat = this.encoder.getOutputFormat();
            this.actualOutputFormat = outputFormat;
            this.addPrimingDelay = MimeTypes.AUDIO_AAC.equals(outputFormat.getString("mime"));
            this.muxer.setOutputFormat(SAMPLE_TYPE, this.actualOutputFormat);
            return 1;
        }
        if (iDequeueOutputBuffer == -1) {
            return 0;
        }
        if (this.actualOutputFormat == null) {
            throw new RuntimeException("Could not determine actual output format.");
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
        this.muxer.writeSampleData(SAMPLE_TYPE, this.encoder.getOutputBuffer(iDequeueOutputBuffer), this.bufferInfo);
        this.writtenPresentationTimeUs = this.bufferInfo.presentationTimeUs;
        this.encoder.releaseOutputBuffer(iDequeueOutputBuffer, false);
        return 2;
    }

    @Override // io.rong.common.mp4compose.composer.IAudioComposer
    public long getWrittenPresentationTimeUs() {
        return (long) (this.writtenPresentationTimeUs * this.timeScale);
    }

    @Override // io.rong.common.mp4compose.composer.IAudioComposer
    public boolean isFinished() {
        return this.isEncoderEOS;
    }

    @Override // io.rong.common.mp4compose.composer.IAudioComposer
    public void release() {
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
}
