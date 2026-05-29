package io.rong.imlib.filetransfer.download;

/* loaded from: classes2.dex */
public interface RequestCallback {
    void onCancel(String tag);

    void onError(BaseDownloadRequest request, Throwable e);

    void onProgress(int progress);

    void onSuccess(String savePath);
}
