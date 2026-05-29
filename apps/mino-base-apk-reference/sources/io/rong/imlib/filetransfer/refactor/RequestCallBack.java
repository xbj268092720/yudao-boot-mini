package io.rong.imlib.filetransfer.refactor;

/* loaded from: classes2.dex */
public interface RequestCallBack {
    void onError(String tag, Throwable e);

    void onSuccess(String tag);
}
