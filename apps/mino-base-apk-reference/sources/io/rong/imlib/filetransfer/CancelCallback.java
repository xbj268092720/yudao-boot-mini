package io.rong.imlib.filetransfer;

/* loaded from: classes2.dex */
public interface CancelCallback {
    void onCanceled(Object tag);

    void onError(int code);
}
