package io.rong.imlib.model;

/* loaded from: classes3.dex */
public enum FilterRobotType {
    ALL(0),
    EXCLUDE_ROBOT(1),
    EXCLUDE_ONLY(2);

    private final int value;

    FilterRobotType(int value) {
        this.value = value;
    }

    public int getValue() {
        return this.value;
    }

    public static FilterRobotType fromValue(int code) {
        for (FilterRobotType filterRobotType : values()) {
            if (code == filterRobotType.getValue()) {
                return filterRobotType;
            }
        }
        return ALL;
    }
}
