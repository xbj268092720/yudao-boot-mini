package io.rong.imlib.model;

/* loaded from: classes3.dex */
public enum GroupApplicationDirection {
    ApplicationSent,
    InvitationSent,
    InvitationReceived,
    ApplicationReceived;

    public static GroupApplicationDirection ordinalOf(int ordinal) {
        if (ordinal == -1) {
            return null;
        }
        for (GroupApplicationDirection groupApplicationDirection : values()) {
            if (groupApplicationDirection.ordinal() == ordinal) {
                return groupApplicationDirection;
            }
        }
        return ApplicationSent;
    }
}
