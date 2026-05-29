package io.rong.common.mp4compose;

import io.agora.rtc2.Constants;

/* loaded from: classes2.dex */
public enum Rotation {
    NORMAL(0),
    ROTATION_90(90),
    ROTATION_180(180),
    ROTATION_270(Constants.VIDEO_ORIENTATION_270);

    private final int rotation;

    Rotation(int rotation) {
        this.rotation = rotation;
    }

    public int getRotation() {
        return this.rotation;
    }

    public static Rotation fromInt(int rotate) {
        if (rotate > 360) {
            rotate -= 360;
        }
        for (Rotation rotation : values()) {
            if (rotate == rotation.getRotation()) {
                return rotation;
            }
        }
        return NORMAL;
    }
}
