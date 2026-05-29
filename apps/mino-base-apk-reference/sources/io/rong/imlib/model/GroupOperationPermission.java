package io.rong.imlib.model;

/* loaded from: classes3.dex */
public enum GroupOperationPermission {
    Owner,
    OwnerOrManager,
    Everyone;

    public static GroupOperationPermission ordinalOf(int ordinal) {
        if (ordinal == -1) {
            return null;
        }
        for (GroupOperationPermission groupOperationPermission : values()) {
            if (ordinal == groupOperationPermission.ordinal()) {
                return groupOperationPermission;
            }
        }
        return Owner;
    }
}
