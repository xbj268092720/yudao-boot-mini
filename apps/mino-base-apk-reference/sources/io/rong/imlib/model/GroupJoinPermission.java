package io.rong.imlib.model;

/* loaded from: classes3.dex */
public enum GroupJoinPermission {
    OwnerVerify,
    Free,
    OwnerOrManagerVerify,
    NoOneAllowed;

    public static GroupJoinPermission ordinalOf(int ordinal) {
        if (ordinal == -1) {
            return null;
        }
        for (GroupJoinPermission groupJoinPermission : values()) {
            if (ordinal == groupJoinPermission.ordinal()) {
                return groupJoinPermission;
            }
        }
        return OwnerVerify;
    }
}
