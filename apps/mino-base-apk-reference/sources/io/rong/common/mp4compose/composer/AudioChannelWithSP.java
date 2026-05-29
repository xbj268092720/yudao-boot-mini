package io.rong.common.mp4compose.composer;

import android.media.MediaCodec;
import android.media.MediaFormat;
import java.nio.ByteBuffer;
import java.nio.ShortBuffer;

/* loaded from: classes2.dex */
public class AudioChannelWithSP extends BaseAudioChannel {
    private static final String TAG = "AUDIO_CHANNEL_WITH_SONIC";
    private int BUFFER_CAPACITY;
    private boolean isAffectInPitch;
    boolean isEOF;
    private boolean isPendingFeeding;
    private int pendingDecoderOutputBuffIndx;
    private SonicAudioProcessor stream;
    private float timeScale;
    private long totalDataAdded;

    @Override // io.rong.common.mp4compose.composer.BaseAudioChannel
    protected long sampleCountToDurationUs(long sampleCount, int sampleRate, int channelCount) {
        return (long) (((sampleCount * 1.0f) * 1000000.0f) / ((sampleRate * 1.0f) * channelCount));
    }

    AudioChannelWithSP(MediaCodec decoder, MediaCodec encoder, MediaFormat encodeFormat, float timeScale, boolean isPitchChanged) {
        super(decoder, encoder, encodeFormat);
        this.stream = null;
        this.isEOF = false;
        this.BUFFER_CAPACITY = 2048;
        this.totalDataAdded = 0L;
        this.pendingDecoderOutputBuffIndx = -1;
        this.isPendingFeeding = true;
        this.isAffectInPitch = isPitchChanged;
        this.timeScale = timeScale;
    }

    @Override // io.rong.common.mp4compose.composer.BaseAudioChannel
    public void setActualDecodedFormat(MediaFormat decodedFormat) {
        super.setActualDecodedFormat(decodedFormat);
        if (this.inputChannelCount > 2) {
            throw new UnsupportedOperationException("Input channel count (" + this.inputChannelCount + ") not supported.");
        }
        SonicAudioProcessor sonicAudioProcessor = new SonicAudioProcessor(this.inputSampleRate, this.outputChannelCount);
        this.stream = sonicAudioProcessor;
        this.isEOF = false;
        this.totalDataAdded = 0L;
        this.isPendingFeeding = true;
        if (this.isAffectInPitch) {
            sonicAudioProcessor.setRate(this.timeScale);
        } else {
            sonicAudioProcessor.setSpeed(this.timeScale);
        }
    }

    @Override // io.rong.common.mp4compose.composer.BaseAudioChannel
    public void drainDecoderBufferAndQueue(int bufferIndex, long presentationTimeUs) {
        if (this.actualDecodedFormat == null) {
            throw new RuntimeException("Buffer received before format!");
        }
        ByteBuffer outputBuffer = bufferIndex == -1 ? null : this.decoder.getOutputBuffer(bufferIndex);
        if (outputBuffer != null) {
            writeToSonicSteam(outputBuffer.asShortBuffer());
            this.pendingDecoderOutputBuffIndx = bufferIndex;
            this.isEOF = false;
            this.decoder.releaseOutputBuffer(bufferIndex, false);
            return;
        }
        this.stream.flushStream();
        this.isEOF = true;
    }

    @Override // io.rong.common.mp4compose.composer.BaseAudioChannel
    public boolean feedEncoder(long timeoutUs) {
        SonicAudioProcessor sonicAudioProcessor;
        SonicAudioProcessor sonicAudioProcessor2 = this.stream;
        boolean z = sonicAudioProcessor2 == null || !this.isPendingFeeding || (!this.isEOF && sonicAudioProcessor2.samplesAvailable() == 0);
        boolean z2 = !this.isEOF && this.timeScale < 1.0f && (sonicAudioProcessor = this.stream) != null && sonicAudioProcessor.samplesAvailable() > 0 && this.stream.samplesAvailable() * this.outputChannelCount < this.BUFFER_CAPACITY;
        if (z || z2) {
            updatePendingDecoderStatus();
            return false;
        }
        int iDequeueInputBuffer = this.encoder.dequeueInputBuffer(timeoutUs);
        if (iDequeueInputBuffer < 0) {
            return false;
        }
        if (this.timeScale < 1.0f) {
            return slowTimeBufferProcess(iDequeueInputBuffer);
        }
        return fastOrNormalTimeBufferProcess(iDequeueInputBuffer);
    }

    private void updatePendingDecoderStatus() {
        if (this.pendingDecoderOutputBuffIndx != -1) {
            this.pendingDecoderOutputBuffIndx = -1;
        }
    }

    private boolean fastOrNormalTimeBufferProcess(int encoderInBuffIndex) {
        int iSamplesAvailable = this.stream.samplesAvailable();
        int i = this.outputChannelCount * iSamplesAvailable;
        int i2 = this.BUFFER_CAPACITY;
        if (i >= i2) {
            return readStreamDataAndQueueToEncoder(i2, encoderInBuffIndex);
        }
        if (i > 0 && i < i2) {
            return readStreamDataAndQueueToEncoder(i, encoderInBuffIndex);
        }
        if (this.isEOF && iSamplesAvailable == 0) {
            return finalizeEncoderQueue(encoderInBuffIndex);
        }
        return false;
    }

    private boolean slowTimeBufferProcess(final int encoderInBuffIndex) {
        int iSamplesAvailable = this.stream.samplesAvailable() * this.outputChannelCount;
        int i = this.BUFFER_CAPACITY;
        if (iSamplesAvailable >= i) {
            return readStreamDataAndQueueToEncoder(i, encoderInBuffIndex);
        }
        boolean z = this.isEOF;
        if (z && iSamplesAvailable > 0 && iSamplesAvailable < i) {
            return readStreamDataAndQueueToEncoder(iSamplesAvailable, encoderInBuffIndex);
        }
        if (z && iSamplesAvailable == 0) {
            return finalizeEncoderQueue(encoderInBuffIndex);
        }
        return false;
    }

    private boolean finalizeEncoderQueue(final int encoderInBuffIndex) {
        this.isPendingFeeding = false;
        return queueInputBufferInEncoder(null, encoderInBuffIndex);
    }

    private boolean readStreamDataAndQueueToEncoder(final int capacity, final int encoderInBuffIndex) {
        short[] sArr = new short[capacity];
        this.stream.readShortFromStream(sArr, capacity / this.outputChannelCount);
        return queueInputBufferInEncoder(sArr, encoderInBuffIndex);
    }

    private boolean queueInputBufferInEncoder(final short[] rawData, final int encoderInBuffIndex) throws MediaCodec.CryptoException {
        ShortBuffer shortBufferAsShortBuffer = this.encoder.getInputBuffer(encoderInBuffIndex).asShortBuffer();
        shortBufferAsShortBuffer.clear();
        if (rawData != null) {
            shortBufferAsShortBuffer.put(rawData);
            long length = this.totalDataAdded + rawData.length;
            this.totalDataAdded = length;
            this.encoder.queueInputBuffer(encoderInBuffIndex, 0, rawData.length * 2, sampleCountToDurationUs(length, this.inputSampleRate, this.outputChannelCount), 0);
            return false;
        }
        this.encoder.queueInputBuffer(encoderInBuffIndex, 0, 0, 0L, 4);
        return false;
    }

    private void writeToSonicSteam(final ShortBuffer data) {
        int iCapacity = data.capacity();
        short[] sArr = new short[iCapacity];
        data.get(sArr);
        data.rewind();
        this.stream.writeShortToStream(sArr, iCapacity / this.outputChannelCount);
    }

    public boolean isAnyPendingBuffIndex() {
        return this.pendingDecoderOutputBuffIndx != -1;
    }
}
