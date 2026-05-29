package com.renderheads.AVPro.Video;

import androidx.core.view.MotionEventCompat;
import androidx.media3.common.audio.AudioProcessor;
import androidx.media3.common.audio.BaseAudioProcessor;
import androidx.media3.common.util.Assertions;
import com.renderheads.resamplerh.Resample;
import java.nio.ByteBuffer;

/* loaded from: classes2.dex */
public final class ZeroingAudioProcessor extends BaseAudioProcessor {
    private AudioBufferSink m_AudioBufferSink;
    private long m_DebugRunningCount;
    private int m_DebugRunningLog;
    private double m_DebugRunningTime;
    private ByteBuffer m_OutputBuffer;
    private Resample m_Resampler;
    private float[] m_TempOutBuffer;
    private float[] m_afPullSamplesCachedBuffer;
    private boolean m_bInputEnded;
    private int m_iBufferSize;
    private int m_iOutputSampleRate;
    private int m_iPlayerIndex;
    private int m_iPullSamplesCachedBufferSize;

    public interface AudioBufferSink {
    }

    public ZeroingAudioProcessor() {
        this.m_AudioBufferSink = null;
        this.m_OutputBuffer = BaseAudioProcessor.EMPTY_BUFFER;
        this.m_iPlayerIndex = -1;
        this.m_Resampler = new Resample();
        this.m_iBufferSize = 0;
        this.m_TempOutBuffer = null;
        this.m_afPullSamplesCachedBuffer = null;
        this.m_iPullSamplesCachedBufferSize = 0;
        this.m_bInputEnded = false;
        this.m_iOutputSampleRate = 48000;
        this.m_DebugRunningTime = 0.0d;
        this.m_DebugRunningCount = 0L;
        this.m_DebugRunningLog = 0;
    }

    private void CreateAudioBuffers(int i, int i2, int i3, int i4, int i5) {
        int i6 = (int) ((16 / 8.0f) * i4 * i2 * 5);
        if (this.m_iBufferSize != i6) {
            Manager.AudioCaptureBuffer_Initialise(this.m_iPlayerIndex, i6);
            Manager.AudioCaptureBuffer_Reset(this.m_iPlayerIndex);
            Resample.Initialise(this.m_iPlayerIndex, i3, this.m_iOutputSampleRate, i2, 0);
            this.m_iBufferSize = i6;
        }
    }

    private void OfferBufferToAudioBuffer(ByteBuffer byteBuffer) {
        int i;
        byte[] bArr = null;
        if (this.m_iOutputSampleRate != this.inputAudioFormat.sampleRate) {
            if (!byteBuffer.hasArray()) {
                bArr = new byte[byteBuffer.remaining()];
                byteBuffer.get(bArr);
            }
            byte[] bArr2 = bArr;
            int length = (bArr2 != null ? bArr2.length : byteBuffer.remaining()) / 2;
            float f = this.m_iOutputSampleRate;
            int i2 = (int) (((f / r2.sampleRate) * length) + 0.5f);
            int iFloor = this.inputAudioFormat.channelCount * ((int) Math.floor(Math.abs(i2 / r1)));
            float[] fArr = this.m_TempOutBuffer;
            int i3 = iFloor * 2;
            if (fArr.length < i3) {
                int length2 = fArr.length;
                while (length2 < i3) {
                    length2 += 10240;
                }
                this.m_TempOutBuffer = new float[length2];
            }
            Manager.AudioCaptureBuffer_OfferBytes(this.m_iPlayerIndex, this.m_TempOutBuffer, bArr2 != null ? Resample.Resample(this.m_iPlayerIndex, bArr2, 0, length, this.m_TempOutBuffer, iFloor, false) : Resample.Resample(this.m_iPlayerIndex, byteBuffer.array(), byteBuffer.arrayOffset(), length, this.m_TempOutBuffer, iFloor, false));
            return;
        }
        if (!byteBuffer.hasArray()) {
            bArr = new byte[byteBuffer.remaining()];
            byteBuffer.get(bArr);
        }
        int length3 = bArr != null ? bArr.length : byteBuffer.limit() / 2;
        float[] fArr2 = this.m_TempOutBuffer;
        if (fArr2.length < length3) {
            int length4 = fArr2.length;
            while (length4 < length3) {
                length4 += 10240;
            }
            this.m_TempOutBuffer = new float[length4];
        }
        int i4 = 0;
        if (bArr == null) {
            int iLimit = byteBuffer.limit();
            i = 0;
            while (i4 < iLimit) {
                short s = (short) (((byteBuffer.get(i4 + 1) << 8) & MotionEventCompat.ACTION_POINTER_INDEX_MASK) | (byteBuffer.get(i4) & 255));
                if (s > 0) {
                    this.m_TempOutBuffer[i] = Math.max(Math.min(s * 3.051851E-5f, 1.0f), -1.0f);
                } else if (s < 0) {
                    this.m_TempOutBuffer[i] = Math.max(Math.min(s * 3.0517578E-5f, 1.0f), -1.0f);
                } else {
                    this.m_TempOutBuffer[i] = 0.0f;
                }
                i++;
                i4 += 2;
            }
        } else {
            int i5 = 0;
            while (i4 < bArr.length) {
                short s2 = (short) (((bArr[i4 + 1] << 8) & MotionEventCompat.ACTION_POINTER_INDEX_MASK) | (bArr[i4] & 255));
                if (s2 > 0) {
                    this.m_TempOutBuffer[i5] = Math.max(Math.min(s2 * 3.051851E-5f, 1.0f), -1.0f);
                } else if (s2 < 0) {
                    this.m_TempOutBuffer[i5] = Math.max(Math.min(s2 * 3.0517578E-5f, 1.0f), -1.0f);
                } else {
                    this.m_TempOutBuffer[i5] = 0.0f;
                }
                i5++;
                i4 += 2;
            }
            i = i5;
        }
        Manager.AudioCaptureBuffer_OfferBytes(this.m_iPlayerIndex, this.m_TempOutBuffer, i);
    }

    private void flushSinkIfActive() {
        isActive();
        Manager.AudioCaptureBuffer_GetSpaceUsed(this.m_iPlayerIndex);
        if (isActive() && !this.m_bInputEnded) {
            AudioBufferSink audioBufferSink = this.m_AudioBufferSink;
            AudioProcessor.AudioFormat audioFormat = this.inputAudioFormat;
            int i = audioFormat.sampleRate;
            int i2 = audioFormat.channelCount;
            int i3 = audioFormat.encoding;
            audioBufferSink.getClass();
            Resample.Flush(this.m_iPlayerIndex);
            Manager.AudioCaptureBuffer_Reset(this.m_iPlayerIndex);
        }
        this.m_bInputEnded = false;
    }

    public int GetAudioBufferedSampleCount() {
        return Manager.AudioCaptureBuffer_GetSpaceUsed(this.m_iPlayerIndex);
    }

    public float[] PullAudioFromBuffer(int i, int i2) {
        if (i > Manager.AudioCaptureBuffer_GetSpaceUsed(this.m_iPlayerIndex)) {
            return null;
        }
        if (i > this.m_iPullSamplesCachedBufferSize) {
            this.m_iPullSamplesCachedBufferSize = i;
            this.m_afPullSamplesCachedBuffer = new float[i];
        }
        if (Manager.AudioCaptureBuffer_Poll(this.m_afPullSamplesCachedBuffer, i) == i) {
            return this.m_afPullSamplesCachedBuffer;
        }
        return null;
    }

    public void SetOutputSampleRate(int i) {
        if (this.m_iPlayerIndex <= -1 || i == this.m_iOutputSampleRate) {
            return;
        }
        this.m_iOutputSampleRate = i;
        AudioProcessor.AudioFormat audioFormat = this.inputAudioFormat;
        int i2 = audioFormat.channelCount;
        if (i2 > 0) {
            int i3 = audioFormat.encoding;
            CreateAudioBuffers(i3, i2, audioFormat.sampleRate, i, i3);
        }
    }

    @Override // androidx.media3.common.audio.BaseAudioProcessor
    public AudioProcessor.AudioFormat onConfigure(AudioProcessor.AudioFormat audioFormat) {
        audioFormat.toString();
        this.m_bInputEnded = false;
        if (this.m_TempOutBuffer == null) {
            this.m_TempOutBuffer = new float[32768];
        }
        if (this.m_iPlayerIndex < 0) {
            return audioFormat;
        }
        int i = audioFormat.encoding;
        CreateAudioBuffers(i, audioFormat.channelCount, audioFormat.sampleRate, this.m_iOutputSampleRate, i);
        return audioFormat;
    }

    @Override // androidx.media3.common.audio.BaseAudioProcessor
    public void onFlush() {
        super.onFlush();
        flushSinkIfActive();
    }

    @Override // androidx.media3.common.audio.BaseAudioProcessor
    public void onQueueEndOfStream() {
        super.onQueueEndOfStream();
        this.m_bInputEnded = true;
    }

    @Override // androidx.media3.common.audio.BaseAudioProcessor
    public void onReset() {
        super.onReset();
        flushSinkIfActive();
    }

    @Override // androidx.media3.common.audio.AudioProcessor
    public void queueInput(ByteBuffer byteBuffer) {
        int iRemaining = byteBuffer.remaining();
        if (iRemaining != 0) {
            int iLimit = byteBuffer.limit();
            OfferBufferToAudioBuffer(byteBuffer);
            byteBuffer.position(iLimit);
            ByteBuffer byteBufferReplaceOutputBuffer = replaceOutputBuffer(iRemaining);
            for (int i = 0; i < iRemaining; i++) {
                byteBufferReplaceOutputBuffer.put((byte) 0);
            }
            byteBufferReplaceOutputBuffer.flip();
        }
    }

    public ZeroingAudioProcessor(int i, AudioBufferSink audioBufferSink) {
        this.m_AudioBufferSink = null;
        this.m_OutputBuffer = BaseAudioProcessor.EMPTY_BUFFER;
        this.m_iPlayerIndex = -1;
        this.m_Resampler = new Resample();
        this.m_iBufferSize = 0;
        this.m_TempOutBuffer = null;
        this.m_afPullSamplesCachedBuffer = null;
        this.m_iPullSamplesCachedBufferSize = 0;
        this.m_bInputEnded = false;
        this.m_iOutputSampleRate = 48000;
        this.m_DebugRunningTime = 0.0d;
        this.m_DebugRunningCount = 0L;
        this.m_DebugRunningLog = 0;
        this.m_iPlayerIndex = i;
        this.m_AudioBufferSink = (AudioBufferSink) Assertions.checkNotNull(audioBufferSink);
        this.m_iPullSamplesCachedBufferSize = 2048;
        this.m_afPullSamplesCachedBuffer = new float[2048];
    }
}
