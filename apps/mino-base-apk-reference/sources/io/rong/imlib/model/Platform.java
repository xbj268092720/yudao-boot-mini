package io.rong.imlib.model;

/* loaded from: classes3.dex */
public enum Platform {
    Platform_Other(0),
    Platform_iOS(1),
    Platform_Android(2),
    Platform_Web(3),
    Platform_PC(4),
    Platform_MiniWeb(5),
    Platform_HarmonyOS(6);

    private int code;

    Platform(int code) {
        this.code = code;
    }

    public int getValue() {
        return this.code;
    }

    public static Platform valueOf(int code) {
        for (Platform platform : values()) {
            if (code == platform.getValue()) {
                return platform;
            }
        }
        return Platform_Other;
    }
}
