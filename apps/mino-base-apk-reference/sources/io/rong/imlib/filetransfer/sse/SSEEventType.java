package io.rong.imlib.filetransfer.sse;

/* loaded from: classes2.dex */
public enum SSEEventType {
    INIT("event:init"),
    DATA("event:data"),
    COMPLETE("event:complete");

    private final String value;

    SSEEventType(String value) {
        this.value = value;
    }

    public String getValue() {
        return this.value;
    }
}
