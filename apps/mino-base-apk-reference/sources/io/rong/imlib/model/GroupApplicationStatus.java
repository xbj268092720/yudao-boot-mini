package io.rong.imlib.model;

/* loaded from: classes3.dex */
public enum GroupApplicationStatus {
    ManagerUnHandled,
    ManagerRefused,
    InviteeUnHandled,
    InviteeRefused,
    Joined,
    Expired;

    public static GroupApplicationStatus ordinalOf(int ordinal) {
        if (ordinal == -1) {
            return null;
        }
        for (GroupApplicationStatus groupApplicationStatus : values()) {
            if (groupApplicationStatus.ordinal() == ordinal) {
                return groupApplicationStatus;
            }
        }
        return Expired;
    }
}
