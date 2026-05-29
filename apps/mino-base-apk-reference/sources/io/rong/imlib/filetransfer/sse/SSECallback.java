package io.rong.imlib.filetransfer.sse;

/* loaded from: classes2.dex */
public interface SSECallback {
    void onConnected();

    void onConnectionFailure(int code, String errorBody);

    void onEvent(Object tag, SSEEventType eventType, String data);

    void onFailure(Exception ex);
}
