package io.rong.imlib.filetransfer;

/* loaded from: classes2.dex */
public interface RequestCallBack {
    int doAuth(Request request);

    void onCanceled(String tag);

    void onComplete(String url);

    void onError(Request request, int code);

    void onProgress(Request request, int progress);
}
