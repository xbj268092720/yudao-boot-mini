package io.rong.imlib.model;

/* loaded from: classes3.dex */
public enum UserProfileVisibility {
    NotSet(0),
    Invisible(1),
    Everyone(2),
    FriendVisible(3);

    private int value;

    UserProfileVisibility(int value) {
        this.value = value;
    }

    public int getValue() {
        return this.value;
    }

    public static UserProfileVisibility valueOf(int value) {
        for (UserProfileVisibility userProfileVisibility : values()) {
            if (value == userProfileVisibility.value) {
                return userProfileVisibility;
            }
        }
        return Invisible;
    }
}
