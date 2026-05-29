package io.agora.rtc2.video;

import androidx.core.view.ViewCompat;

/* loaded from: classes2.dex */
public class VirtualBackgroundSource {
    public static final int BACKGROUND_BLUR = 3;
    public static final int BACKGROUND_COLOR = 1;
    public static final int BACKGROUND_IMG = 2;
    public static final int BACKGROUND_NONE = 0;
    public static final int BACKGROUND_VIDEO = 4;
    public static final int BLUR_DEGREE_HIGH = 3;
    public static final int BLUR_DEGREE_LOW = 1;
    public static final int BLUR_DEGREE_MEDIUM = 2;
    public int backgroundSourceType;
    public int blurDegree;
    public int color;
    public String source;

    public VirtualBackgroundSource() {
        this.backgroundSourceType = 1;
        this.color = ViewCompat.MEASURED_SIZE_MASK;
        this.source = "";
        this.blurDegree = 3;
    }

    public VirtualBackgroundSource(int backgroundSourceType, int color, String source, int blurDegree) {
        this.backgroundSourceType = backgroundSourceType;
        this.color = color;
        this.source = source;
        this.blurDegree = blurDegree;
    }
}
