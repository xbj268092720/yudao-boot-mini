package io.rong.imlib.model;

/* loaded from: classes3.dex */
public enum GroupMemberRole {
    Undef,
    Normal,
    Manager,
    Owner;

    public static GroupMemberRole ordinalOf(int ordinal) {
        if (ordinal == -1) {
            return null;
        }
        for (GroupMemberRole groupMemberRole : values()) {
            if (groupMemberRole.ordinal() == ordinal) {
                return groupMemberRole;
            }
        }
        return Normal;
    }
}
