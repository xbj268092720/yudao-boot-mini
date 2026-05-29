package io.rong.imlib.model;

/* loaded from: classes3.dex */
public enum UserType {
    NORMAL(0),
    ROBOT(1);

    private final int value;

    UserType(int value) {
        this.value = value;
    }

    public int getValue() {
        return this.value;
    }

    public static UserType fromValue(int value) {
        for (UserType userType : values()) {
            if (userType.value == value) {
                return userType;
            }
        }
        return NORMAL;
    }
}
