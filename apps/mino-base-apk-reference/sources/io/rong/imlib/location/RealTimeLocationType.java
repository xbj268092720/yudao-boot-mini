package io.rong.imlib.location;

/* loaded from: classes.dex */
public enum RealTimeLocationType {
    UNKNOWN(0),
    WGS84(1),
    GCJ02(2),
    BD09(3);

    int value;

    RealTimeLocationType(int value) {
        this.value = value;
    }

    public int getValue() {
        return this.value;
    }

    public static RealTimeLocationType valueOf(int value) {
        for (RealTimeLocationType realTimeLocationType : values()) {
            if (value == realTimeLocationType.ordinal()) {
                return realTimeLocationType;
            }
        }
        return UNKNOWN;
    }
}
