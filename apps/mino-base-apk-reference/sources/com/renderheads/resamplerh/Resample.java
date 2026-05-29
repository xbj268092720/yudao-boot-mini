package com.renderheads.resamplerh;

/* loaded from: classes2.dex */
public class Resample {
    public static final int eQuality_Default = 1;
    public static final int eQuality_High = 2;
    public static final int eQuality_Low = 0;
    public static final int eQuality_Medium = 1;
    public static final int eQuality_VeryHigh = 3;

    public static native void Destroy(int i);

    public static native void Flush(int i);

    public static native void Initialise(int i, int i2, int i3, int i4, int i5);

    public static native int Resample(int i, byte[] bArr, int i2, int i3, float[] fArr, int i4, boolean z);

    static {
        System.loadLibrary("resample-rh");
    }
}
