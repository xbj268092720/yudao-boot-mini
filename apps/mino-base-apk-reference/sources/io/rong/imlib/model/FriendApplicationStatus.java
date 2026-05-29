package io.rong.imlib.model;

/* loaded from: classes3.dex */
public enum FriendApplicationStatus {
    UnHandled,
    Accepted,
    Refused,
    Expired;

    public static FriendApplicationStatus ordinalOf(int ordinal) {
        if (ordinal == -1) {
            return null;
        }
        for (FriendApplicationStatus friendApplicationStatus : values()) {
            if (ordinal == friendApplicationStatus.ordinal()) {
                return friendApplicationStatus;
            }
        }
        return UnHandled;
    }
}
