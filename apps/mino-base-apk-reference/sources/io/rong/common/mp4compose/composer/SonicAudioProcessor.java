package io.rong.common.mp4compose.composer;

import com.alipay.sdk.m.p.a;
import com.google.common.primitives.UnsignedBytes;
import io.rong.common.rlog.RLog;

/* loaded from: classes2.dex */
class SonicAudioProcessor {
    static final /* synthetic */ boolean $assertionsDisabled = false;
    private static final int SONIC_AMDF_FREQ = 4000;
    private static final int SONIC_MAX_PITCH = 400;
    private static final int SONIC_MIN_PITCH = 65;
    private short[] downSampleBuffer;
    private short[] inputBuffer;
    private int inputBufferSize;
    private int maxDiff;
    private int maxPeriod;
    private int maxRequired;
    private int minDiff;
    private int minPeriod;
    private int newRatePosition;
    private int numChannels;
    private int numInputSamples;
    private int numOutputSamples;
    private int numPitchSamples;
    private int oldRatePosition;
    private short[] outputBuffer;
    private int outputBufferSize;
    private float pitch;
    private short[] pitchBuffer;
    private int pitchBufferSize;
    private int prevMinDiff;
    private int prevPeriod;
    private int quality;
    private float rate;
    private int remainingInputToCopy;
    private int sampleRate;
    private float speed;
    private boolean useChordPitch;
    private float volume;

    private int getSign(int value) {
        return value >= 0 ? 1 : -1;
    }

    SonicAudioProcessor(int sampleRate, int numChannels) {
        allocateStreamBuffers(sampleRate, numChannels);
        this.speed = 1.0f;
        this.pitch = 1.0f;
        this.volume = 1.0f;
        this.rate = 1.0f;
        this.oldRatePosition = 0;
        this.newRatePosition = 0;
        this.useChordPitch = false;
        this.quality = 0;
    }

    private short[] resize(short[] oldArray, int newLength) {
        int length = newLength * this.numChannels;
        short[] sArr = new short[length];
        if (oldArray.length <= length) {
            length = oldArray.length;
        }
        System.arraycopy(oldArray, 0, sArr, 0, length);
        return sArr;
    }

    private void move(short[] dest, int destPos, short[] source, int sourcePos, int numSamples) {
        int i = this.numChannels;
        System.arraycopy(source, sourcePos * i, dest, destPos * i, numSamples * i);
    }

    /* JADX WARN: Removed duplicated region for block: B:6:0x0014 A[PHI: r1
  0x0014: PHI (r1v2 int) = (r1v0 int), (r1v1 int) binds: [B:5:0x0012, B:8:0x0018] A[DONT_GENERATE, DONT_INLINE]] */
    /*
        Code decompiled incorrectly, please refer to instructions dump.
    */
    private void scaleSamples(short[] samples, int position, int numSamples, float volume) {
        int i = (int) (volume * 4096.0f);
        int i2 = this.numChannels;
        int i3 = position * i2;
        int i4 = (numSamples * i2) + i3;
        while (i3 < i4) {
            int i5 = (samples[i3] * i) >> 12;
            int i6 = 32767;
            if (i5 > 32767) {
                i5 = i6;
            } else {
                i6 = -32767;
                if (i5 < -32767) {
                }
            }
            samples[i3] = (short) i5;
            i3++;
        }
    }

    public float getSpeed() {
        return this.speed;
    }

    public void setSpeed(float speed) {
        this.speed = speed;
    }

    public float getPitch() {
        return this.pitch;
    }

    public void setPitch(float pitch) {
        this.pitch = pitch;
    }

    public float getRate() {
        return this.rate;
    }

    public void setRate(float rate) {
        this.rate = rate;
        this.oldRatePosition = 0;
        this.newRatePosition = 0;
    }

    public boolean getChordPitch() {
        return this.useChordPitch;
    }

    public void setChordPitch(boolean useChordPitch) {
        this.useChordPitch = useChordPitch;
    }

    public int getQuality() {
        return this.quality;
    }

    public void setQuality(int quality) {
        this.quality = quality;
    }

    public float getVolume() {
        return this.volume;
    }

    public void setVolume(float volume) {
        this.volume = volume;
    }

    private void allocateStreamBuffers(int sampleRate, int numChannels) {
        this.sampleRate = sampleRate;
        this.numChannels = numChannels;
        this.minPeriod = sampleRate / 400;
        int i = sampleRate / 65;
        this.maxPeriod = i;
        int i2 = i * 2;
        this.maxRequired = i2;
        this.inputBufferSize = i2;
        this.inputBuffer = new short[i2 * numChannels];
        this.outputBufferSize = i2;
        this.outputBuffer = new short[i2 * numChannels];
        this.pitchBufferSize = i2;
        this.pitchBuffer = new short[numChannels * i2];
        this.downSampleBuffer = new short[i2];
        this.oldRatePosition = 0;
        this.newRatePosition = 0;
        this.prevPeriod = 0;
    }

    public int getSampleRate() {
        return this.sampleRate;
    }

    public int getNumChannels() {
        return this.numChannels;
    }

    private void enlargeOutputBufferIfNeeded(int numSamples) {
        int i = this.numOutputSamples + numSamples;
        int i2 = this.outputBufferSize;
        if (i > i2) {
            int i3 = i2 + (i2 >> 1) + numSamples;
            this.outputBufferSize = i3;
            this.outputBuffer = resize(this.outputBuffer, i3);
        }
    }

    private void enlargeInputBufferIfNeeded(int numSamples) {
        int i = this.numInputSamples + numSamples;
        int i2 = this.inputBufferSize;
        if (i > i2) {
            int i3 = i2 + (i2 >> 1) + numSamples;
            this.inputBufferSize = i3;
            this.inputBuffer = resize(this.inputBuffer, i3);
        }
    }

    private void addFloatSamplesToInputBuffer(float[] samples, int numSamples) {
        if (numSamples == 0) {
            return;
        }
        enlargeInputBufferIfNeeded(numSamples);
        int i = this.numInputSamples * this.numChannels;
        int i2 = 0;
        while (i2 < this.numChannels * numSamples) {
            this.inputBuffer[i] = (short) (samples[i2] * 32767.0f);
            i2++;
            i++;
        }
        this.numInputSamples += numSamples;
    }

    private void addShortSamplesToInputBuffer(short[] samples, int numSamples) {
        if (numSamples == 0) {
            return;
        }
        enlargeInputBufferIfNeeded(numSamples);
        move(this.inputBuffer, this.numInputSamples, samples, 0, numSamples);
        this.numInputSamples += numSamples;
    }

    private void addUnsignedByteSamplesToInputBuffer(byte[] samples, int numSamples) {
        enlargeInputBufferIfNeeded(numSamples);
        int i = this.numInputSamples * this.numChannels;
        int i2 = 0;
        while (i2 < this.numChannels * numSamples) {
            this.inputBuffer[i] = (short) (((short) ((samples[i2] & UnsignedBytes.MAX_VALUE) + a.g)) << 8);
            i2++;
            i++;
        }
        this.numInputSamples += numSamples;
    }

    private void addBytesToInputBuffer(byte[] inBuffer, int numBytes) {
        int i = numBytes / (this.numChannels * 2);
        enlargeInputBufferIfNeeded(i);
        int i2 = this.numInputSamples * this.numChannels;
        int i3 = 0;
        while (true) {
            int i4 = i3 + 1;
            if (i4 < numBytes) {
                this.inputBuffer[i2] = (short) ((inBuffer[i4] << 8) | (inBuffer[i3] & UnsignedBytes.MAX_VALUE));
                i3 += 2;
                i2++;
            } else {
                this.numInputSamples += i;
                return;
            }
        }
    }

    private void removeInputSamples(int position) {
        int i = this.numInputSamples - position;
        short[] sArr = this.inputBuffer;
        move(sArr, 0, sArr, position, i);
        this.numInputSamples = i;
    }

    private void copyToOutput(short[] samples, int position, int numSamples) {
        enlargeOutputBufferIfNeeded(numSamples);
        move(this.outputBuffer, this.numOutputSamples, samples, position, numSamples);
        this.numOutputSamples += numSamples;
    }

    private int copyInputToOutput(int position) {
        int iMin = Math.min(this.maxRequired, this.remainingInputToCopy);
        copyToOutput(this.inputBuffer, position, iMin);
        this.remainingInputToCopy -= iMin;
        return iMin;
    }

    private int readFloatFromStream(float[] samples, int maxSamples) {
        int i;
        int i2 = this.numOutputSamples;
        if (i2 == 0) {
            return 0;
        }
        if (i2 > maxSamples) {
            i = i2 - maxSamples;
        } else {
            maxSamples = i2;
            i = 0;
        }
        for (int i3 = 0; i3 < this.numChannels * maxSamples; i3++) {
            samples[i3] = this.outputBuffer[i3] / 32767.0f;
        }
        short[] sArr = this.outputBuffer;
        move(sArr, 0, sArr, maxSamples, i);
        this.numOutputSamples = i;
        return maxSamples;
    }

    public int readShortFromStream(short[] samples, int maxSamples) {
        int i = this.numOutputSamples;
        int i2 = 0;
        if (i == 0) {
            return 0;
        }
        if (i > maxSamples) {
            i2 = i - maxSamples;
        } else {
            maxSamples = i;
        }
        move(samples, 0, this.outputBuffer, 0, maxSamples);
        short[] sArr = this.outputBuffer;
        move(sArr, 0, sArr, maxSamples, i2);
        this.numOutputSamples = i2;
        return maxSamples;
    }

    private int readUnsignedByteFromStream(byte[] samples, int maxSamples) {
        int i;
        int i2 = this.numOutputSamples;
        if (i2 == 0) {
            return 0;
        }
        if (i2 > maxSamples) {
            i = i2 - maxSamples;
        } else {
            maxSamples = i2;
            i = 0;
        }
        for (int i3 = 0; i3 < this.numChannels * maxSamples; i3++) {
            samples[i3] = (byte) ((this.outputBuffer[i3] >> 8) + 128);
        }
        short[] sArr = this.outputBuffer;
        move(sArr, 0, sArr, maxSamples, i);
        this.numOutputSamples = i;
        return maxSamples;
    }

    private int readBytesFromStream(byte[] outBuffer, int maxBytes) {
        int i;
        int i2 = maxBytes / (this.numChannels * 2);
        int i3 = this.numOutputSamples;
        if (i3 == 0 || i2 == 0) {
            return 0;
        }
        if (i3 > i2) {
            i = i3 - i2;
        } else {
            i2 = i3;
            i = 0;
        }
        for (int i4 = 0; i4 < this.numChannels * i2; i4++) {
            short s = this.outputBuffer[i4];
            int i5 = i4 << 1;
            outBuffer[i5] = (byte) (s & 255);
            outBuffer[i5 + 1] = (byte) (s >> 8);
        }
        short[] sArr = this.outputBuffer;
        move(sArr, 0, sArr, i2, i);
        this.numOutputSamples = i;
        return i2 * 2 * this.numChannels;
    }

    public void flushStream() {
        int i;
        int i2 = this.numInputSamples;
        float f = this.speed;
        float f2 = this.pitch;
        int i3 = this.numOutputSamples + ((int) ((((i2 / (f / f2)) + this.numPitchSamples) / (this.rate * f2)) + 0.5f));
        enlargeInputBufferIfNeeded((this.maxRequired * 2) + i2);
        int i4 = 0;
        while (true) {
            i = this.maxRequired;
            int i5 = this.numChannels;
            if (i4 >= i * 2 * i5) {
                break;
            }
            this.inputBuffer[(i5 * i2) + i4] = 0;
            i4++;
        }
        this.numInputSamples += i * 2;
        writeShortToStream(null, 0);
        if (this.numOutputSamples > i3) {
            this.numOutputSamples = i3;
        }
        this.numInputSamples = 0;
        this.remainingInputToCopy = 0;
        this.numPitchSamples = 0;
    }

    public int samplesAvailable() {
        return this.numOutputSamples;
    }

    private void downSampleInput(short[] samples, int position, int skip) {
        int i = this.maxRequired / skip;
        int i2 = this.numChannels;
        int i3 = skip * i2;
        int i4 = position * i2;
        for (int i5 = 0; i5 < i; i5++) {
            int i6 = 0;
            for (int i7 = 0; i7 < i3; i7++) {
                i6 += samples[(i5 * i3) + i4 + i7];
            }
            this.downSampleBuffer[i5] = (short) (i6 / i3);
        }
    }

    private int findPitchPeriodInRange(short[] samples, int position, int minPeriod, int maxPeriod) {
        int i = position * this.numChannels;
        int i2 = 255;
        int i3 = 1;
        int i4 = 0;
        int i5 = 0;
        while (minPeriod <= maxPeriod) {
            int i6 = 0;
            for (int i7 = 0; i7 < minPeriod; i7++) {
                short s = samples[i + i7];
                short s2 = samples[i + minPeriod + i7];
                i6 += s >= s2 ? s - s2 : s2 - s;
            }
            if (i6 * i4 < i3 * minPeriod) {
                i4 = minPeriod;
                i3 = i6;
            }
            if (i6 * i2 > i5 * minPeriod) {
                i2 = minPeriod;
                i5 = i6;
            }
            minPeriod++;
        }
        if (i4 != 0) {
            this.minDiff = i3 / i4;
        }
        if (i2 != 0) {
            this.maxDiff = i5 / i2;
        }
        return i4;
    }

    private boolean prevPeriodBetter(int minDiff, int maxDiff, boolean preferNewPeriod) {
        if (minDiff == 0 || this.prevPeriod == 0) {
            return false;
        }
        return preferNewPeriod ? maxDiff <= minDiff * 3 && minDiff * 2 > this.prevMinDiff * 3 : minDiff > this.prevMinDiff;
    }

    private int findPitchPeriod(short[] samples, int position, boolean preferNewPeriod) {
        int iFindPitchPeriodInRange;
        int i = this.sampleRate;
        int i2 = (i <= 4000 || this.quality != 0) ? 1 : i / 4000;
        if (this.numChannels == 1 && i2 == 1) {
            iFindPitchPeriodInRange = findPitchPeriodInRange(samples, position, this.minPeriod, this.maxPeriod);
        } else {
            downSampleInput(samples, position, i2);
            int iFindPitchPeriodInRange2 = findPitchPeriodInRange(this.downSampleBuffer, 0, this.minPeriod / i2, this.maxPeriod / i2);
            if (i2 != 1) {
                int i3 = iFindPitchPeriodInRange2 * i2;
                int i4 = i2 << 2;
                int i5 = i3 - i4;
                int i6 = i3 + i4;
                int i7 = this.minPeriod;
                if (i5 < i7) {
                    i5 = i7;
                }
                int i8 = this.maxPeriod;
                if (i6 > i8) {
                    i6 = i8;
                }
                if (this.numChannels == 1) {
                    iFindPitchPeriodInRange = findPitchPeriodInRange(samples, position, i5, i6);
                } else {
                    downSampleInput(samples, position, 1);
                    iFindPitchPeriodInRange = findPitchPeriodInRange(this.downSampleBuffer, 0, i5, i6);
                }
            } else {
                iFindPitchPeriodInRange = iFindPitchPeriodInRange2;
            }
        }
        int i9 = prevPeriodBetter(this.minDiff, this.maxDiff, preferNewPeriod) ? this.prevPeriod : iFindPitchPeriodInRange;
        this.prevMinDiff = this.minDiff;
        this.prevPeriod = iFindPitchPeriodInRange;
        return i9;
    }

    private static void overlapAdd(int frameCount, int channelCount, short[] out, int outPosition, short[] rampDown, int rampDownPosition, short[] rampUp, int rampUpPosition) {
        for (int i = 0; i < channelCount; i++) {
            int i2 = (outPosition * channelCount) + i;
            int i3 = (rampUpPosition * channelCount) + i;
            int i4 = (rampDownPosition * channelCount) + i;
            for (int i5 = 0; i5 < frameCount; i5++) {
                out[i2] = (short) (((rampDown[i4] * (frameCount - i5)) + (rampUp[i3] * i5)) / frameCount);
                i2 += channelCount;
                i4 += channelCount;
                i3 += channelCount;
            }
        }
    }

    private void overlapAddWithSeparation(int numSamples, int numChannels, int separation, short[] out, int outPos, short[] rampDown, int rampDownPos, short[] rampUp, int rampUpPos) {
        for (int i = 0; i < numChannels; i++) {
            int i2 = (outPos * numChannels) + i;
            int i3 = (rampUpPos * numChannels) + i;
            int i4 = (rampDownPos * numChannels) + i;
            for (int i5 = 0; i5 < numSamples + separation; i5++) {
                if (i5 < separation) {
                    out[i2] = (short) ((rampDown[i4] * (numSamples - i5)) / numSamples);
                    i4 += numChannels;
                } else {
                    if (i5 < numSamples) {
                        out[i2] = (short) (((rampDown[i4] * (numSamples - i5)) + (rampUp[i3] * (i5 - separation))) / numSamples);
                        i4 += numChannels;
                    } else {
                        out[i2] = (short) ((rampUp[i3] * (i5 - separation)) / numSamples);
                    }
                    i3 += numChannels;
                }
                i2 += numChannels;
            }
        }
    }

    private void moveNewSamplesToPitchBuffer(int originalNumOutputSamples) {
        int i = this.numOutputSamples - originalNumOutputSamples;
        int i2 = this.numPitchSamples + i;
        int i3 = this.pitchBufferSize;
        if (i2 > i3) {
            int i4 = i3 + (i3 >> 1) + i;
            this.pitchBufferSize = i4;
            this.pitchBuffer = resize(this.pitchBuffer, i4);
        }
        move(this.pitchBuffer, this.numPitchSamples, this.outputBuffer, originalNumOutputSamples, i);
        this.numOutputSamples = originalNumOutputSamples;
        this.numPitchSamples += i;
    }

    private void removePitchSamples(int numSamples) {
        if (numSamples == 0) {
            return;
        }
        short[] sArr = this.pitchBuffer;
        move(sArr, 0, sArr, numSamples, this.numPitchSamples - numSamples);
        this.numPitchSamples -= numSamples;
    }

    private void adjustPitch(int originalNumOutputSamples) {
        if (this.numOutputSamples == originalNumOutputSamples) {
            return;
        }
        moveNewSamplesToPitchBuffer(originalNumOutputSamples);
        int i = 0;
        while (this.numPitchSamples - i >= this.maxRequired) {
            int iFindPitchPeriod = findPitchPeriod(this.pitchBuffer, i, false);
            int i2 = (int) (iFindPitchPeriod / this.pitch);
            enlargeOutputBufferIfNeeded(i2);
            if (this.pitch >= 1.0f) {
                int i3 = this.numChannels;
                short[] sArr = this.outputBuffer;
                int i4 = this.numOutputSamples;
                short[] sArr2 = this.pitchBuffer;
                overlapAdd(i2, i3, sArr, i4, sArr2, i, sArr2, (i + iFindPitchPeriod) - i2);
            } else {
                RLog.d("audio r", "adjustPitch: ");
                int i5 = this.numChannels;
                short[] sArr3 = this.outputBuffer;
                int i6 = this.numOutputSamples;
                short[] sArr4 = this.pitchBuffer;
                overlapAddWithSeparation(iFindPitchPeriod, i5, i2 - iFindPitchPeriod, sArr3, i6, sArr4, i, sArr4, i);
            }
            this.numOutputSamples += i2;
            i += iFindPitchPeriod;
        }
        removePitchSamples(i);
    }

    private short interpolate(short[] in, int inPos, int oldSampleRate, int newSampleRate) {
        short s = in[inPos];
        short s2 = in[inPos + this.numChannels];
        int i = this.newRatePosition * oldSampleRate;
        int i2 = this.oldRatePosition;
        int i3 = i2 * newSampleRate;
        int i4 = (i2 + 1) * newSampleRate;
        int i5 = i4 - i;
        int i6 = i4 - i3;
        return (short) (((s * i5) + ((i6 - i5) * s2)) / i6);
    }

    private void adjustRate(float rate, int originalNumOutputSamples) {
        int i;
        int i2;
        if (this.numOutputSamples == originalNumOutputSamples) {
            return;
        }
        int i3 = this.sampleRate;
        int i4 = (int) (i3 / rate);
        while (true) {
            if (i4 <= 16384 && i3 <= 16384) {
                break;
            }
            i4 >>= 1;
            i3 >>= 1;
        }
        moveNewSamplesToPitchBuffer(originalNumOutputSamples);
        int i5 = 0;
        while (true) {
            int i6 = this.numPitchSamples;
            if (i5 < i6 - 1) {
                while (true) {
                    i = this.oldRatePosition;
                    int i7 = (i + 1) * i4;
                    i2 = this.newRatePosition;
                    if (i7 <= i2 * i3) {
                        break;
                    }
                    enlargeOutputBufferIfNeeded(1);
                    int i8 = 0;
                    while (true) {
                        int i9 = this.numChannels;
                        if (i8 < i9) {
                            this.outputBuffer[(this.numOutputSamples * i9) + i8] = interpolate(this.pitchBuffer, (i9 * i5) + i8, i3, i4);
                            i8++;
                        }
                    }
                    this.newRatePosition++;
                    this.numOutputSamples++;
                }
                int i10 = i + 1;
                this.oldRatePosition = i10;
                if (i10 == i3) {
                    this.oldRatePosition = 0;
                    if (i2 != i4) {
                        RLog.e("SonicAudioProcessor", "Assertion failed: newRatePosition != newSampleRate");
                    }
                    this.newRatePosition = 0;
                }
                i5++;
            } else {
                removePitchSamples(i6 - 1);
                return;
            }
        }
    }

    private int skipPitchPeriod(short[] samples, int position, float speed, int period) {
        int i;
        if (speed >= 2.0f) {
            i = (int) (period / (speed - 1.0f));
        } else {
            this.remainingInputToCopy = (int) ((period * (2.0f - speed)) / (speed - 1.0f));
            i = period;
        }
        enlargeOutputBufferIfNeeded(i);
        overlapAdd(i, this.numChannels, this.outputBuffer, this.numOutputSamples, samples, position, samples, position + period);
        this.numOutputSamples += i;
        return i;
    }

    private int insertPitchPeriod(short[] samples, int position, float speed, int period) {
        int i;
        if (speed < 0.5f) {
            i = (int) ((period * speed) / (1.0f - speed));
        } else {
            this.remainingInputToCopy = (int) ((period * ((2.0f * speed) - 1.0f)) / (1.0f - speed));
            i = period;
        }
        int i2 = period + i;
        enlargeOutputBufferIfNeeded(i2);
        move(this.outputBuffer, this.numOutputSamples, samples, position, period);
        overlapAdd(i, this.numChannels, this.outputBuffer, this.numOutputSamples + period, samples, position + period, samples, position);
        this.numOutputSamples += i2;
        return i;
    }

    private void changeSpeed(float speed) {
        int iInsertPitchPeriod;
        int i = this.numInputSamples;
        if (i < this.maxRequired) {
            return;
        }
        int i2 = 0;
        do {
            if (this.remainingInputToCopy > 0) {
                iInsertPitchPeriod = copyInputToOutput(i2);
            } else {
                int iFindPitchPeriod = findPitchPeriod(this.inputBuffer, i2, true);
                if (speed > 1.0d) {
                    iInsertPitchPeriod = iFindPitchPeriod + skipPitchPeriod(this.inputBuffer, i2, speed, iFindPitchPeriod);
                } else {
                    iInsertPitchPeriod = insertPitchPeriod(this.inputBuffer, i2, speed, iFindPitchPeriod);
                }
            }
            i2 += iInsertPitchPeriod;
        } while (this.maxRequired + i2 <= i);
        removeInputSamples(i2);
    }

    private void processStreamInput() {
        int i = this.numOutputSamples;
        float f = this.speed;
        float f2 = this.pitch;
        float f3 = f / f2;
        float f4 = this.rate;
        if (!this.useChordPitch) {
            f4 *= f2;
        }
        double d = f3;
        if (d > 1.00001d || d < 0.99999d) {
            changeSpeed(f3);
        } else {
            copyToOutput(this.inputBuffer, 0, this.numInputSamples);
            this.numInputSamples = 0;
        }
        if (this.useChordPitch) {
            if (this.pitch != 1.0f) {
                adjustPitch(i);
            }
        } else if (f4 != 1.0f) {
            adjustRate(f4, i);
        }
        float f5 = this.volume;
        if (f5 != 1.0f) {
            scaleSamples(this.outputBuffer, i, this.numOutputSamples - i, f5);
        }
    }

    public void writeFloatToStream(float[] samples, int numSamples) {
        addFloatSamplesToInputBuffer(samples, numSamples);
        processStreamInput();
    }

    public void writeShortToStream(short[] samples, int numSamples) {
        addShortSamplesToInputBuffer(samples, numSamples);
        processStreamInput();
    }

    private void writeUnsignedByteToStream(byte[] samples, int numSamples) {
        addUnsignedByteSamplesToInputBuffer(samples, numSamples);
        processStreamInput();
    }

    private void writeBytesToStream(byte[] inBuffer, int numBytes) {
        addBytesToInputBuffer(inBuffer, numBytes);
        processStreamInput();
    }

    private static int changeFloatSpeed(float[] samples, int numSamples, float speed, float pitch, float rate, float volume, boolean useChordPitch, int sampleRate, int numChannels) {
        SonicAudioProcessor sonicAudioProcessor = new SonicAudioProcessor(sampleRate, numChannels);
        sonicAudioProcessor.setSpeed(speed);
        sonicAudioProcessor.setPitch(pitch);
        sonicAudioProcessor.setRate(rate);
        sonicAudioProcessor.setVolume(volume);
        sonicAudioProcessor.setChordPitch(useChordPitch);
        sonicAudioProcessor.writeFloatToStream(samples, numSamples);
        sonicAudioProcessor.flushStream();
        int iSamplesAvailable = sonicAudioProcessor.samplesAvailable();
        sonicAudioProcessor.readFloatFromStream(samples, iSamplesAvailable);
        return iSamplesAvailable;
    }

    private int sonicChangeShortSpeed(short[] samples, int numSamples, float speed, float pitch, float rate, float volume, boolean useChordPitch, int sampleRate, int numChannels) {
        SonicAudioProcessor sonicAudioProcessor = new SonicAudioProcessor(sampleRate, numChannels);
        sonicAudioProcessor.setSpeed(speed);
        sonicAudioProcessor.setPitch(pitch);
        sonicAudioProcessor.setRate(rate);
        sonicAudioProcessor.setVolume(volume);
        sonicAudioProcessor.setChordPitch(useChordPitch);
        sonicAudioProcessor.writeShortToStream(samples, numSamples);
        sonicAudioProcessor.flushStream();
        int iSamplesAvailable = sonicAudioProcessor.samplesAvailable();
        sonicAudioProcessor.readShortFromStream(samples, iSamplesAvailable);
        return iSamplesAvailable;
    }
}
