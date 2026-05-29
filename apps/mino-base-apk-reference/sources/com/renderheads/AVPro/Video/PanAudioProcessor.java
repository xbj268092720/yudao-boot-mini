package com.renderheads.AVPro.Video;

import androidx.media3.common.audio.AudioProcessor;
import androidx.media3.common.audio.BaseAudioProcessor;
import java.nio.ByteBuffer;

/* loaded from: classes2.dex */
public class PanAudioProcessor extends BaseAudioProcessor {
    private AudioInfoListener m_AudioInfoListener;
    private float m_fPan = 0.0f;

    public PanAudioProcessor(AudioInfoListener audioInfoListener) {
        this.m_AudioInfoListener = audioInfoListener;
    }

    @Override // androidx.media3.common.audio.BaseAudioProcessor
    public AudioProcessor.AudioFormat onConfigure(AudioProcessor.AudioFormat audioFormat) throws AudioProcessor.UnhandledAudioFormatException {
        AudioInfoListener audioInfoListener = this.m_AudioInfoListener;
        if (audioInfoListener != null) {
            audioInfoListener.NumberOfChannelsChanged(audioFormat.channelCount);
        }
        if (audioFormat.encoding == 2) {
            return new AudioProcessor.AudioFormat(audioFormat.sampleRate, audioFormat.channelCount, 2);
        }
        throw new AudioProcessor.UnhandledAudioFormatException(audioFormat);
    }

    @Override // androidx.media3.common.audio.AudioProcessor
    public void queueInput(ByteBuffer byteBuffer) {
        int i;
        if (this.inputAudioFormat.channelCount != 2) {
            int iRemaining = byteBuffer.remaining();
            if (iRemaining > 0) {
                replaceOutputBuffer(iRemaining).put(byteBuffer).flip();
                return;
            }
            return;
        }
        int iPosition = byteBuffer.position();
        int iLimit = byteBuffer.limit();
        ByteBuffer byteBufferReplaceOutputBuffer = replaceOutputBuffer(((iLimit - iPosition) / this.inputAudioFormat.bytesPerFrame) * this.outputAudioFormat.bytesPerFrame);
        float fMax = Math.max(Math.min(Math.abs(this.m_fPan - 1.0f), 1.0f), 0.0f);
        float fMax2 = Math.max(Math.min(this.m_fPan + 1.0f, 1.0f), 0.0f);
        while (iPosition < iLimit) {
            int i2 = 0;
            float f = fMax;
            while (true) {
                i = this.inputAudioFormat.channelCount;
                if (i2 < i) {
                    byteBufferReplaceOutputBuffer.putShort((short) (byteBuffer.getShort((i2 * 2) + iPosition) * f));
                    i2++;
                    f = fMax2;
                }
            }
            iPosition += i * 2;
        }
        byteBuffer.position(iLimit);
        byteBufferReplaceOutputBuffer.flip();
    }

    public void setPan(float f) {
        this.m_fPan = Math.max(-1.0f, Math.min(1.0f, f));
    }
}
