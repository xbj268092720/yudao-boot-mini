package io.rong.imlib.model;

/* loaded from: classes3.dex */
public enum MessageAuditType {
    DISALLOW(0),
    ALLOW(1);

    private int value;

    MessageAuditType(int value) {
        this.value = value;
    }

    public int getValue() {
        return this.value;
    }

    public static MessageAuditType valueOf(int value) {
        for (MessageAuditType messageAuditType : values()) {
            if (value == messageAuditType.value) {
                return messageAuditType;
            }
        }
        return DISALLOW;
    }
}
