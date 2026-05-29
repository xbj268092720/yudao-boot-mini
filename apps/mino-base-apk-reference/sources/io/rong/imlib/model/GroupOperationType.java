package io.rong.imlib.model;

/* loaded from: classes3.dex */
public enum GroupOperationType {
    Add(1),
    Remove(2);

    public int value;

    GroupOperationType(int value) {
        this.value = value;
    }

    public int getValue() {
        return this.value;
    }

    public static GroupOperationType valueOf(int value) {
        for (GroupOperationType groupOperationType : values()) {
            if (groupOperationType.getValue() == value) {
                return groupOperationType;
            }
        }
        return Add;
    }
}
