package io.rong.imlib.model;

/* loaded from: classes3.dex */
public enum DirectionType {
    Both(2);

    private final int value;

    DirectionType(int value) {
        this.value = value;
    }

    public int getValue() {
        return this.value;
    }

    public static DirectionType valueOf(int value) {
        for (DirectionType directionType : values()) {
            if (value == directionType.getValue()) {
                return directionType;
            }
        }
        return Both;
    }
}
