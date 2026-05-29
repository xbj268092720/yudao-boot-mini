package io.rong.imlib.stats.model;

/* loaded from: classes3.dex */
public enum ConnectStatsContext {
    INDEX_UUID(0),
    INDEX_RETRY_COUNT(1),
    INDEX_REASON(2);

    int value;

    ConnectStatsContext(int value) {
        this.value = value;
    }

    public int getValue() {
        return this.value;
    }

    public static ConnectStatsContext setValue(int value) {
        for (ConnectStatsContext connectStatsContext : values()) {
            if (value == connectStatsContext.getValue()) {
                return connectStatsContext;
            }
        }
        return INDEX_UUID;
    }

    public static int getAllIndexLength() {
        return values().length;
    }
}
