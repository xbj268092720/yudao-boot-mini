package io.rong.imlib.filetransfer.refactor;

import io.rong.imlib.filetransfer.refactor.UploadRequestCallBack;
import io.rong.imlib.filetransfer.upload.MediaUploadAuthorInfo;

/* loaded from: classes2.dex */
public abstract class UploadRequest<T extends UploadRequestCallBack> extends Request<T> {
    abstract void upload(MediaUploadAuthorInfo authorInfo);

    protected UploadRequest(String tag, T callback, String url) {
        super(tag, callback, url);
    }

    @Override // io.rong.imlib.filetransfer.refactor.Request
    public void send() {
        MediaUploadAuthorInfo mediaUploadAuthorInfoDoAuth = ((UploadRequestCallBack) this.callback).doAuth();
        if (mediaUploadAuthorInfoDoAuth == null) {
            ((UploadRequestCallBack) this.callback).onError(this.tag, new RCAuthException());
        } else {
            upload(mediaUploadAuthorInfoDoAuth);
        }
    }
}
