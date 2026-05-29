package io.rong.imlib.model;

/* loaded from: classes3.dex */
public enum GroupApplicationType {
    Application,
    Invitation;

    public static GroupApplicationType ordinalOf(int ordinal) {
        if (ordinal == -1) {
            return null;
        }
        for (GroupApplicationType groupApplicationType : values()) {
            if (groupApplicationType.ordinal() == ordinal) {
                return groupApplicationType;
            }
        }
        return Application;
    }
}
