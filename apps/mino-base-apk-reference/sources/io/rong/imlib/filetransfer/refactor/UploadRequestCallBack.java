package io.rong.imlib.filetransfer.refactor;

import io.rong.imlib.filetransfer.upload.MediaUploadAuthorInfo;

/* loaded from: classes2.dex */
public interface UploadRequestCallBack extends RequestCallBack {
    MediaUploadAuthorInfo doAuth();

    void onCancel(String tag);
}
