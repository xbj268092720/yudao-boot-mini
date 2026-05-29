package io.rong.imlib.model;

/* loaded from: classes3.dex */
public enum GroupStatus {
    Using,
    Dismissed,
    Banned,
    Muted;

    public static GroupStatus ordinalOf(int ordinal) {
        if (ordinal == -1) {
            return null;
        }
        for (GroupStatus groupStatus : values()) {
            if (groupStatus.ordinal() == ordinal) {
                return groupStatus;
            }
        }
        return Using;
    }
}
