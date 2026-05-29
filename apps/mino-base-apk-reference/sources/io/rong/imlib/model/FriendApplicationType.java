package io.rong.imlib.model;

/* loaded from: classes3.dex */
public enum FriendApplicationType {
    Sent(1),
    Received(2);

    private final int value;

    FriendApplicationType(int value) {
        this.value = value;
    }

    public int getValue() {
        return this.value;
    }

    public static FriendApplicationType valueOf(int value) {
        for (FriendApplicationType friendApplicationType : values()) {
            if (value == friendApplicationType.getValue()) {
                return friendApplicationType;
            }
        }
        return Sent;
    }

    public static int[] valueArray(FriendApplicationType[] types) {
        if (types == null || types.length == 0) {
            return new int[0];
        }
        int[] iArr = new int[types.length];
        for (int i = 0; i < types.length; i++) {
            FriendApplicationType friendApplicationType = types[i];
            iArr[i] = friendApplicationType != null ? friendApplicationType.getValue() : 0;
        }
        return iArr;
    }
}
