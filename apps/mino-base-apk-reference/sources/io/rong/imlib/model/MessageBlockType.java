package io.rong.imlib.model;

import io.rong.common.rlog.RLog;

/* loaded from: classes3.dex */
public enum MessageBlockType {
    UNKNOWN(0),
    BLOCK_GLOBAL(1),
    BLOCK_CUSTOM(2),
    BLOCK_THIRD_PATY(3);

    private static final String TAG = MessageBlockType.class.getCanonicalName();
    public int value;

    MessageBlockType(int value) {
        this.value = value;
    }

    public static MessageBlockType valueOf(int value) {
        for (MessageBlockType messageBlockType : values()) {
            if (value == messageBlockType.value) {
                return messageBlockType;
            }
        }
        RLog.d(TAG, "valueOf,InterceptType:" + value);
        MessageBlockType messageBlockType2 = UNKNOWN;
        messageBlockType2.value = value;
        return messageBlockType2;
    }
}
