package io.rong.common.mp4compose;

/* loaded from: classes2.dex */
public enum FillMode {
    PRESERVE_ASPECT_FIT,
    PRESERVE_ASPECT_CROP,
    CUSTOM;

    public static float[] getScaleAspectFit(int angle, int widthIn, int heightIn, int widthOut, int heightOut) {
        float[] fArr = {1.0f, 1.0f};
        fArr[1] = 1.0f;
        fArr[0] = 1.0f;
        if (angle == 90 || angle == 270) {
            heightIn = widthIn;
            widthIn = heightIn;
        }
        float f = widthIn / heightIn;
        float f2 = widthOut;
        float f3 = f2 / f;
        float f4 = heightOut;
        if (f3 < f4) {
            fArr[1] = f3 / f4;
        } else {
            fArr[0] = (f4 * f) / f2;
        }
        return fArr;
    }

    public static float[] getScaleAspectCrop(int angle, int widthIn, int heightIn, int widthOut, int heightOut) {
        float[] fArr = {1.0f, 1.0f};
        fArr[1] = 1.0f;
        fArr[0] = 1.0f;
        if (angle == 90 || angle == 270) {
            heightIn = widthIn;
            widthIn = heightIn;
        }
        float f = widthIn / heightIn;
        float f2 = widthOut;
        float f3 = heightOut;
        if (f > f2 / f3) {
            fArr[0] = (f3 * f) / f2;
        } else {
            fArr[1] = (f2 / f) / f3;
        }
        return fArr;
    }
}
