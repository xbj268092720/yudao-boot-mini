package io.rong.imlib.model;

/* loaded from: classes3.dex */
public enum FriendRelationType {
    None,
    InMyFriendList,
    InOtherFriendList,
    BothWay;

    public static FriendRelationType ordinalOf(int ordinal) {
        if (ordinal == -1) {
            return null;
        }
        for (FriendRelationType friendRelationType : values()) {
            if (ordinal == friendRelationType.ordinal()) {
                return friendRelationType;
            }
        }
        return None;
    }
}
