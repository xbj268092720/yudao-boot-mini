package io.rong.imlib.model;

/* loaded from: classes3.dex */
public enum GroupMemberInfoEditPermission {
    OwnerOrManagerOrSelf,
    OwnerOrSelf,
    Self;

    public static GroupMemberInfoEditPermission ordinalOf(int ordinal) {
        if (ordinal == -1) {
            return null;
        }
        for (GroupMemberInfoEditPermission groupMemberInfoEditPermission : values()) {
            if (ordinal == groupMemberInfoEditPermission.ordinal()) {
                return groupMemberInfoEditPermission;
            }
        }
        return OwnerOrManagerOrSelf;
    }
}
