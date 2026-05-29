package io.rong.imlib.model;

/* loaded from: classes3.dex */
public enum QueryFriendsDirectionType {
    Both(2);

    private final int value;

    QueryFriendsDirectionType(int value) {
        this.value = value;
    }

    public int getValue() {
        return this.value;
    }

    public static QueryFriendsDirectionType ordinalOf(int ordinal) {
        if (ordinal == -1) {
            return null;
        }
        for (QueryFriendsDirectionType queryFriendsDirectionType : values()) {
            if (ordinal == queryFriendsDirectionType.ordinal()) {
                return queryFriendsDirectionType;
            }
        }
        return Both;
    }
}
