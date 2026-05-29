package com.twobigears.audio360;

/* loaded from: classes2.dex */
public enum AudioFormatQuality {
    LOW,
    MEDIUM,
    HIGH,
    VERY_HIGH;

    private final int swigValue;

    public final int swigValue() {
        return this.swigValue;
    }

    public static AudioFormatQuality swigToEnum(int i) {
        AudioFormatQuality[] audioFormatQualityArr = (AudioFormatQuality[]) AudioFormatQuality.class.getEnumConstants();
        if (i < audioFormatQualityArr.length && i >= 0) {
            AudioFormatQuality audioFormatQuality = audioFormatQualityArr[i];
            if (audioFormatQuality.swigValue == i) {
                return audioFormatQuality;
            }
        }
        for (AudioFormatQuality audioFormatQuality2 : audioFormatQualityArr) {
            if (audioFormatQuality2.swigValue == i) {
                return audioFormatQuality2;
            }
        }
        throw new IllegalArgumentException("No enum " + AudioFormatQuality.class + " with value " + i);
    }

    AudioFormatQuality() {
        this.swigValue = SwigNext.access$008();
    }

    AudioFormatQuality(int i) {
        this.swigValue = i;
        int unused = SwigNext.next = i + 1;
    }

    AudioFormatQuality(AudioFormatQuality audioFormatQuality) {
        int i = audioFormatQuality.swigValue;
        this.swigValue = i;
        int unused = SwigNext.next = i + 1;
    }

    private static class SwigNext {
        private static int next;

        private SwigNext() {
        }

        static /* synthetic */ int access$008() {
            int i = next;
            next = i + 1;
            return i;
        }
    }
}
