package io.rong.common.mp4compose.composer;

import android.media.MediaCodec;
import android.media.MediaFormat;
import io.rong.common.mp4compose.composer.BaseAudioChannel;
import java.nio.ByteBuffer;
import java.nio.ByteOrder;
import java.nio.ShortBuffer;

/* loaded from: classes2.dex */
class AudioChannel extends BaseAudioChannel {
    AudioChannel(final MediaCodec decoder, final MediaCodec encoder, final MediaFormat encodeFormat) {
        super(decoder, encoder, encodeFormat);
    }

    @Override // io.rong.common.mp4compose.composer.BaseAudioChannel
    public void setActualDecodedFormat(MediaFormat decodedFormat) {
        super.setActualDecodedFormat(decodedFormat);
        if (this.inputChannelCount != 1 && this.inputChannelCount != 2) {
            throw new UnsupportedOperationException("Input channel count (" + this.inputChannelCount + ") not supported.");
        }
    }

    @Override // io.rong.common.mp4compose.composer.BaseAudioChannel
    public void drainDecoderBufferAndQueue(int bufferIndex, long presentationTimeUs) {
        if (this.actualDecodedFormat == null) {
            throw new RuntimeException("Buffer received before format!");
        }
        ByteBuffer outputBuffer = bufferIndex == -1 ? null : this.decoder.getOutputBuffer(bufferIndex);
        BaseAudioChannel.AudioBuffer audioBufferPoll = this.emptyBuffers.poll();
        if (audioBufferPoll == null) {
            audioBufferPoll = new BaseAudioChannel.AudioBuffer();
        }
        audioBufferPoll.bufferIndex = bufferIndex;
        audioBufferPoll.presentationTimeUs = presentationTimeUs;
        audioBufferPoll.data = outputBuffer != null ? outputBuffer.asShortBuffer() : null;
        if (this.overflowBuffer.data == null) {
            this.overflowBuffer.data = ByteBuffer.allocateDirect(outputBuffer == null ? 0 : outputBuffer.capacity()).order(ByteOrder.nativeOrder()).asShortBuffer();
            this.overflowBuffer.data.clear().flip();
        }
        this.filledBuffers.add(audioBufferPoll);
    }

    @Override // io.rong.common.mp4compose.composer.BaseAudioChannel
    public boolean feedEncoder(long timeoutUs) throws MediaCodec.CryptoException {
        int iDequeueInputBuffer;
        boolean z = this.overflowBuffer.data != null && this.overflowBuffer.data.hasRemaining();
        if ((this.filledBuffers.isEmpty() && !z) || (iDequeueInputBuffer = this.encoder.dequeueInputBuffer(timeoutUs)) < 0) {
            return false;
        }
        ShortBuffer shortBufferAsShortBuffer = this.encoder.getInputBuffer(iDequeueInputBuffer).asShortBuffer();
        if (z) {
            this.encoder.queueInputBuffer(iDequeueInputBuffer, 0, shortBufferAsShortBuffer.position() * 2, drainOverflow(shortBufferAsShortBuffer), 0);
            return true;
        }
        BaseAudioChannel.AudioBuffer audioBufferPoll = this.filledBuffers.poll();
        if (audioBufferPoll != null && audioBufferPoll.bufferIndex == -1) {
            this.encoder.queueInputBuffer(iDequeueInputBuffer, 0, 0, 0L, 4);
            return false;
        }
        this.encoder.queueInputBuffer(iDequeueInputBuffer, 0, shortBufferAsShortBuffer.position() * 2, audioBufferPoll != null ? remixAndMaybeFillOverflow(audioBufferPoll, shortBufferAsShortBuffer) : 0L, 0);
        if (audioBufferPoll != null) {
            this.decoder.releaseOutputBuffer(audioBufferPoll.bufferIndex, false);
            this.emptyBuffers.add(audioBufferPoll);
        }
        return true;
    }

    @Override // io.rong.common.mp4compose.composer.BaseAudioChannel
    protected long sampleCountToDurationUs(long sampleCount, int sampleRate, int channelCount) {
        return (sampleCount / (sampleRate * 1000000)) / channelCount;
    }

    private long drainOverflow(final ShortBuffer outBuff) {
        ShortBuffer shortBuffer = this.overflowBuffer.data;
        int iLimit = shortBuffer.limit();
        int iRemaining = shortBuffer.remaining();
        long jSampleCountToDurationUs = this.overflowBuffer.presentationTimeUs + sampleCountToDurationUs(shortBuffer.position(), this.inputSampleRate, this.outputChannelCount);
        outBuff.clear();
        shortBuffer.limit(outBuff.capacity());
        outBuff.put(shortBuffer);
        if (iRemaining >= outBuff.capacity()) {
            shortBuffer.clear().limit(0);
        } else {
            shortBuffer.limit(iLimit);
        }
        return jSampleCountToDurationUs;
    }

    private long remixAndMaybeFillOverflow(final BaseAudioChannel.AudioBuffer input, final ShortBuffer outBuff) {
        ShortBuffer shortBuffer = input.data;
        ShortBuffer shortBuffer2 = this.overflowBuffer.data;
        outBuff.clear();
        shortBuffer.clear();
        if (shortBuffer.remaining() > outBuff.remaining()) {
            shortBuffer.limit(outBuff.capacity());
            outBuff.put(shortBuffer);
            shortBuffer.limit(shortBuffer.capacity());
            long jSampleCountToDurationUs = sampleCountToDurationUs(shortBuffer.position(), this.inputSampleRate, this.inputChannelCount);
            shortBuffer2.put(shortBuffer);
            shortBuffer2.flip();
            this.overflowBuffer.presentationTimeUs = input.presentationTimeUs + jSampleCountToDurationUs;
        } else {
            outBuff.put(shortBuffer);
        }
        return input.presentationTimeUs;
    }
}
