package com.twobigears.audio360;

/* loaded from: classes2.dex */
public enum EffectParam {
    FILTER_CENTER_FRQUENCY,
    FILTER_Q,
    FILTER_GAIN;

    private final int swigValue;

    public final int swigValue() {
        return this.swigValue;
    }

    public static EffectParam swigToEnum(int i) {
        EffectParam[] effectParamArr = (EffectParam[]) EffectParam.class.getEnumConstants();
        if (i < effectParamArr.length && i >= 0) {
            EffectParam effectParam = effectParamArr[i];
            if (effectParam.swigValue == i) {
                return effectParam;
            }
        }
        for (EffectParam effectParam2 : effectParamArr) {
            if (effectParam2.swigValue == i) {
                return effectParam2;
            }
        }
        throw new IllegalArgumentException("No enum " + EffectParam.class + " with value " + i);
    }

    EffectParam() {
        this.swigValue = SwigNext.access$008();
    }

    EffectParam(int i) {
        this.swigValue = i;
        int unused = SwigNext.next = i + 1;
    }

    EffectParam(EffectParam effectParam) {
        int i = effectParam.swigValue;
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
