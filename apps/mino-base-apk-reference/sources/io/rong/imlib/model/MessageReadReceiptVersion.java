package io.rong.imlib.model;

/* loaded from: classes3.dex */
public enum MessageReadReceiptVersion {
    UNKNOWN(-1),
    V1(0),
    V2(1),
    V4(3),
    V5(4);

    private int version;

    MessageReadReceiptVersion(int value) {
        this.version = value;
    }

    public int getVersion() {
        return this.version;
    }

    public static MessageReadReceiptVersion valueOf(int version) {
        for (MessageReadReceiptVersion messageReadReceiptVersion : values()) {
            if (version == messageReadReceiptVersion.getVersion()) {
                return messageReadReceiptVersion;
            }
        }
        MessageReadReceiptVersion messageReadReceiptVersion2 = UNKNOWN;
        messageReadReceiptVersion2.version = version;
        return messageReadReceiptVersion2;
    }
}
