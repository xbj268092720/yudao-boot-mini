package io.rong.imlib.filetransfer.upload.uploader;

import io.rong.common.FileInfo;
import io.rong.imlib.filetransfer.CallDispatcher;
import io.rong.imlib.filetransfer.Request;
import io.rong.imlib.filetransfer.upload.MediaUploadEngine;
import io.rong.imlib.filetransfer.upload.uploader.BaseMediaUploader;

/* loaded from: classes2.dex */
public interface IMediaUploader {
    void buildDownloadUrl(String url, BaseMediaUploader.IGetUrlResultCallback iBuildUrlResultCallback);

    Request buildRequest();

    void run(CallDispatcher dispatcher, FileInfo fileInfo, MediaUploadEngine.IMediaUploadResultCallback callback);
}
