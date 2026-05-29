package io.rong.common.mp4compose.composer;

import android.media.MediaCodec;
import android.media.MediaExtractor;
import android.media.MediaFormat;
import io.rong.common.mp4compose.SampleType;
import io.rong.common.mp4compose.logger.Logger;
import java.nio.ByteBuffer;
import java.nio.ByteOrder;
import java.util.concurrent.TimeUnit;

/* loaded from: classes2.dex */
class AudioComposer implements IAudioComposer {
    private static final String TAG = "AudioComposer";
    private static final SampleType sampleType = SampleType.AUDIO;
    private ByteBuffer buffer;
    private final MediaCodec.BufferInfo bufferInfo = new MediaCodec.BufferInfo();
    private int bufferSize;
    private boolean isEOS;
    private final Logger logger;
    private final MediaExtractor mediaExtractor;
    private final MuxRender muxRender;
    private final int trackIndex;
    private final long trimEndUs;
    private final long trimStartUs;
    private long writtenPresentationTimeUs;

    @Override // io.rong.common.mp4compose.composer.IAudioComposer
    public void release() {
    }

    @Override // io.rong.common.mp4compose.composer.IAudioComposer
    public void setup() {
    }

    AudioComposer(MediaExtractor mediaExtractor, int trackIndex, MuxRender muxRender, long trimStartMs, long trimEndMs, Logger logger) {
        this.mediaExtractor = mediaExtractor;
        this.trackIndex = trackIndex;
        this.muxRender = muxRender;
        long micros = TimeUnit.MILLISECONDS.toMicros(trimStartMs);
        this.trimStartUs = micros;
        this.trimEndUs = trimEndMs != -1 ? TimeUnit.MILLISECONDS.toMicros(trimEndMs) : trimEndMs;
        this.logger = logger;
        MediaFormat trackFormat = mediaExtractor.getTrackFormat(trackIndex);
        muxRender.setOutputFormat(sampleType, trackFormat);
        int integer = trackFormat.containsKey("max-input-size") ? trackFormat.getInteger("max-input-size") : 65536;
        this.bufferSize = integer;
        this.buffer = ByteBuffer.allocateDirect(integer).order(ByteOrder.nativeOrder());
        mediaExtractor.seekTo(micros, 0);
    }

    @Override // io.rong.common.mp4compose.composer.IAudioComposer
    public boolean stepPipeline() {
        if (this.isEOS) {
            return false;
        }
        int sampleTrackIndex = this.mediaExtractor.getSampleTrackIndex();
        this.logger.debug(TAG, "stepPipeline trackIndex:" + sampleTrackIndex);
        if (sampleTrackIndex >= 0) {
            long j = this.writtenPresentationTimeUs;
            long j2 = this.trimEndUs;
            if (j < j2 || j2 == -1) {
                if (sampleTrackIndex != this.trackIndex) {
                    return false;
                }
                this.buffer.clear();
                int sampleData = this.mediaExtractor.readSampleData(this.buffer, 0);
                if (sampleData > this.bufferSize) {
                    this.logger.warning(TAG, "Sample size smaller than buffer size, resizing buffer: " + sampleData);
                    int i = sampleData * 2;
                    this.bufferSize = i;
                    this.buffer = ByteBuffer.allocateDirect(i).order(ByteOrder.nativeOrder());
                }
                int i2 = (this.mediaExtractor.getSampleFlags() & 1) != 0 ? 1 : 0;
                if (this.mediaExtractor.getSampleTime() >= this.trimStartUs) {
                    long sampleTime = this.mediaExtractor.getSampleTime();
                    long j3 = this.trimEndUs;
                    if (sampleTime <= j3 || j3 == -1) {
                        this.bufferInfo.set(0, sampleData, this.mediaExtractor.getSampleTime(), i2);
                        this.muxRender.writeSampleData(sampleType, this.buffer, this.bufferInfo);
                    }
                }
                this.writtenPresentationTimeUs = this.mediaExtractor.getSampleTime();
                this.mediaExtractor.advance();
                return true;
            }
        }
        this.buffer.clear();
        this.bufferInfo.set(0, 0, 0L, 4);
        this.muxRender.writeSampleData(sampleType, this.buffer, this.bufferInfo);
        this.isEOS = true;
        this.mediaExtractor.unselectTrack(this.trackIndex);
        return true;
    }

    @Override // io.rong.common.mp4compose.composer.IAudioComposer
    public long getWrittenPresentationTimeUs() {
        return this.writtenPresentationTimeUs;
    }

    @Override // io.rong.common.mp4compose.composer.IAudioComposer
    public boolean isFinished() {
        return this.isEOS;
    }
}
