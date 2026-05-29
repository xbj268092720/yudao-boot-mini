package io.rong.imlib.filetransfer;

/* loaded from: classes2.dex */
public interface PauseCallback {
    void onError(int code);

    void onPaused(Object tag);
}
