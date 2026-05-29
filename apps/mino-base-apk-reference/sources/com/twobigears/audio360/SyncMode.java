package com.twobigears.audio360;

/* loaded from: classes2.dex */
public enum SyncMode {
    INTERNAL,
    EXTERNAL;

    private final int swigValue;

    public final int swigValue() {
        return this.swigValue;
    }

    public static SyncMode swigToEnum(int i) {
        SyncMode[] syncModeArr = (SyncMode[]) SyncMode.class.getEnumConstants();
        if (i < syncModeArr.length && i >= 0) {
            SyncMode syncMode = syncModeArr[i];
            if (syncMode.swigValue == i) {
                return syncMode;
            }
        }
        for (SyncMode syncMode2 : syncModeArr) {
            if (syncMode2.swigValue == i) {
                return syncMode2;
            }
        }
        throw new IllegalArgumentException("No enum " + SyncMode.class + " with value " + i);
    }

    SyncMode() {
        this.swigValue = SwigNext.access$008();
    }

    SyncMode(int i) {
        this.swigValue = i;
        int unused = SwigNext.next = i + 1;
    }

    SyncMode(SyncMode syncMode) {
        int i = syncMode.swigValue;
        this.swigValue = i;
        int unused = SwigNext.next = i + 1;
    }

    private static class SwigNext {
        private static int next;

        private SwigNext() {
        }

        static /* synthetic */ int access$008() {
            int i = next;
            next = i + 1;
            return i;
        }
    }
}
