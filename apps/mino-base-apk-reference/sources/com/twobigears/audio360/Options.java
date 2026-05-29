package com.twobigears.audio360;

/* loaded from: classes2.dex */
public enum Options {
    DEFAULT(0),
    DECODE_IN_AUDIO_CALLBACK(1);

    private final int swigValue;

    public final int swigValue() {
        return this.swigValue;
    }

    public static Options swigToEnum(int i) {
        Options[] optionsArr = (Options[]) Options.class.getEnumConstants();
        if (i < optionsArr.length && i >= 0) {
            Options options = optionsArr[i];
            if (options.swigValue == i) {
                return options;
            }
        }
        for (Options options2 : optionsArr) {
            if (options2.swigValue == i) {
                return options2;
            }
        }
        throw new IllegalArgumentException("No enum " + Options.class + " with value " + i);
    }

    Options() {
        this.swigValue = SwigNext.access$008();
    }

    Options(int i) {
        this.swigValue = i;
        int unused = SwigNext.next = i + 1;
    }

    Options(Options options) {
        int i = options.swigValue;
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
