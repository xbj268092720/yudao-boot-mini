package io.rong.imlib.filetransfer;

import io.rong.imlib.filetransfer.upload.StcSliceUploadResult;

/* loaded from: classes2.dex */
public interface SliceRequestCallBack extends RequestCallBack {
    void onSliceInitComplete(String uploadId);

    void onSliceProgress(Request request, int additionalProgress);

    void onSliceUploadComplete(StcSliceUploadResult result);
}
