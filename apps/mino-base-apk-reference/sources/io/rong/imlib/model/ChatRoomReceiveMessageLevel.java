package io.rong.imlib.model;

/* loaded from: classes3.dex */
public enum ChatRoomReceiveMessageLevel {
    WHITE_LIST(1),
    HIGH(2),
    LOW(4);

    private final int value;

    ChatRoomReceiveMessageLevel(int value) {
        this.value = value;
    }

    public int getValue() {
        return this.value;
    }
}
