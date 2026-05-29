package io.rong.imlib.model;

/* loaded from: classes3.dex */
public enum GroupInviteHandlePermission {
    Free,
    InviteeVerify;

    public static GroupInviteHandlePermission ordinalOf(int ordinal) {
        if (ordinal == -1) {
            return null;
        }
        for (GroupInviteHandlePermission groupInviteHandlePermission : values()) {
            if (ordinal == groupInviteHandlePermission.ordinal()) {
                return groupInviteHandlePermission;
            }
        }
        return Free;
    }
}
