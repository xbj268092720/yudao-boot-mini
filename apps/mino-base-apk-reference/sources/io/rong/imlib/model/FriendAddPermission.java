package io.rong.imlib.model;

/* loaded from: classes3.dex */
public enum FriendAddPermission {
    Free(1),
    NeedVerify(2),
    NoOneAllowed(3);

    private final int value;

    FriendAddPermission(int value) {
        this.value = value;
    }

    public int getValue() {
        return this.value;
    }

    public static FriendAddPermission valueOf(int value) {
        for (FriendAddPermission friendAddPermission : values()) {
            if (value == friendAddPermission.getValue()) {
                return friendAddPermission;
            }
        }
        return Free;
    }
}
