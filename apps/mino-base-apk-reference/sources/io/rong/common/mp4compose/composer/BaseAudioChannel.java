package io.rong.common.mp4compose.composer;

import android.media.MediaCodec;
import android.media.MediaFormat;
import java.nio.ShortBuffer;
import java.util.ArrayDeque;
import java.util.Queue;

/* loaded from: classes2.dex */
abstract class BaseAudioChannel {
    static final int BUFFER_INDEX_END_OF_STREAM = -1;
    protected static final int BYTES_PER_SHORT = 2;
    protected static final int BYTE_PER_SAMPLE = 2;
    protected static final long MICROSECS_PER_SEC = 1000000;
    protected MediaFormat actualDecodedFormat;
    protected final MediaCodec decoder;
    protected final MediaFormat encodeFormat;
    protected final MediaCodec encoder;
    protected int inputChannelCount;
    protected int inputSampleRate;
    protected int outputChannelCount;
    protected final Queue<AudioBuffer> emptyBuffers = new ArrayDeque();
    protected final Queue<AudioBuffer> filledBuffers = new ArrayDeque();
    protected final AudioBuffer overflowBuffer = new AudioBuffer();

    protected abstract void drainDecoderBufferAndQueue(final int bufferIndex, final long presentationTimeUs);

    protected abstract boolean feedEncoder(long timeoutUs);

    protected abstract long sampleCountToDurationUs(final long sampleCount, final int sampleRate, final int channelCount);

    protected static class AudioBuffer {
        int bufferIndex;
        ShortBuffer data;
        long presentationTimeUs;

        protected AudioBuffer() {
        }
    }

    protected static class BufferInfo {
        long presentationTimeUs;
        long totaldata;

        protected BufferInfo() {
        }
    }

    BaseAudioChannel(final MediaCodec decoder, final MediaCodec encoder, final MediaFormat encodeFormat) {
        this.decoder = decoder;
        this.encoder = encoder;
        this.encodeFormat = encodeFormat;
    }

    public void setActualDecodedFormat(final MediaFormat decodedFormat) {
        this.actualDecodedFormat = decodedFormat;
        int integer = decodedFormat.getInteger("sample-rate");
        this.inputSampleRate = integer;
        if (integer != this.encodeFormat.getInteger("sample-rate")) {
            throw new UnsupportedOperationException("Audio sample rate conversion not supported yet.");
        }
        this.inputChannelCount = this.actualDecodedFormat.getInteger("channel-count");
        int integer2 = this.encodeFormat.getInteger("channel-count");
        this.outputChannelCount = integer2;
        if (integer2 != 1 && integer2 != 2) {
            throw new UnsupportedOperationException("Output channel count (" + this.outputChannelCount + ") not supported.");
        }
        this.overflowBuffer.presentationTimeUs = 0L;
    }
}
