package io.rong.imlib.cs.model;

/* loaded from: classes2.dex */
public enum CustomServiceMode {
    CUSTOM_SERVICE_MODE_NO_SERVICE(0),
    CUSTOM_SERVICE_MODE_ROBOT(1),
    CUSTOM_SERVICE_MODE_HUMAN(2),
    CUSTOM_SERVICE_MODE_ROBOT_FIRST(3),
    CUSTOM_SERVICE_MODE_HUMAN_FIRST(4);

    private int mode;

    CustomServiceMode(int mode) {
        this.mode = mode;
    }

    public static CustomServiceMode valueOf(int mode) {
        for (CustomServiceMode customServiceMode : values()) {
            if (customServiceMode.mode == mode) {
                return customServiceMode;
            }
        }
        return CUSTOM_SERVICE_MODE_ROBOT;
    }

    public int getValue() {
        return this.mode;
    }
}
