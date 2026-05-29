package io.rong.message.custommessage;

/* loaded from: classes3.dex */
public enum CustomMessageType {
    NONE(0),
    NORMAL(1),
    MEDIA(2);

    private int value;

    CustomMessageType(int value) {
        this.value = value;
    }

    public int getValue() {
        return this.value;
    }

    public static CustomMessageType valueOf(int value) {
        for (CustomMessageType customMessageType : values()) {
            if (customMessageType.getValue() == value) {
                return customMessageType;
            }
        }
        return NONE;
    }
}
