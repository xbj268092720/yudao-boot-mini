package io.rong.imlib.filetransfer.upload.uploader;

import io.rong.common.fwlog.FwLog;
import io.rong.imlib.IRongCoreEnum;
import io.rong.imlib.NativeClient;
import io.rong.imlib.NativeObject;
import io.rong.imlib.filetransfer.BaiDuUploadRequest;
import io.rong.imlib.filetransfer.Configuration;
import io.rong.imlib.filetransfer.Request;
import io.rong.imlib.filetransfer.download.BaseRequest;
import io.rong.imlib.filetransfer.upload.FilePlatformInfo;
import io.rong.imlib.filetransfer.upload.MediaUploadAuthorInfo;
import io.rong.imlib.filetransfer.upload.uploader.BaseMediaUploader;
import io.rong.imlib.model.Message;
import io.rong.message.MediaMessageContent;

/* loaded from: classes2.dex */
public class BDMediaUploader extends BaseMediaUploader {
    @Override // io.rong.imlib.filetransfer.upload.uploader.BaseMediaUploader
    protected Configuration getConfiguration() {
        return null;
    }

    public BDMediaUploader(FilePlatformInfo platform, NativeObject nativeObj, Message message) {
        super(platform, nativeObj, message);
    }

    @Override // io.rong.imlib.filetransfer.upload.uploader.IMediaUploader
    public void buildDownloadUrl(String url, BaseMediaUploader.IGetUrlResultCallback buildUrlResultCallback) {
        FwLog.write(4, 0, FwLog.LogTag.L_MEDIA_URL_T.getTag(), "id|type", Long.valueOf(this.uploadId), "B");
        FwLog.write(4, 0, FwLog.LogTag.L_MEDIA_URL_R.getTag(), "id|type|code", Long.valueOf(this.uploadId), "B", 0);
        buildUrlResultCallback.onSuccess(url);
    }

    @Override // io.rong.imlib.filetransfer.upload.uploader.IMediaUploader
    public Request buildRequest() {
        BaiDuUploadRequest baiDuUploadRequest = new BaiDuUploadRequest(this.configuration, this);
        baiDuUploadRequest.setContext(NativeClient.getApplicationContext());
        baiDuUploadRequest.mimeType = this.option.getMimeType();
        baiDuUploadRequest.method = BaseRequest.METHOD_POST;
        baiDuUploadRequest.filePath = this.option.getFilePath();
        baiDuUploadRequest.tag = String.valueOf(this.option.getMessageId());
        baiDuUploadRequest.fileName = this.option.getFileName();
        baiDuUploadRequest.isMessage = true;
        baiDuUploadRequest.uploadId = this.uploadId;
        return baiDuUploadRequest;
    }

    @Override // io.rong.imlib.filetransfer.RequestCallBack
    public int doAuth(Request request) {
        if (NativeClient.getInstance().hasIPCMessageInterceptor()) {
            this.message = NativeClient.getInstance().getMessageInterceptor().onUploadMediaMessage(this.message);
            if (this.message == null || this.message.getContent() == null) {
                FwLog.write(3, 0, FwLog.LogTag.L_INTERCEPT_MSG_S.getTag(), "method|code", "onUploadMediaMessage", Integer.valueOf(IRongCoreEnum.CoreErrorCode.RC_MESSAGE_NULL_EXCEPTION.code));
                return IRongCoreEnum.CoreErrorCode.RC_MESSAGE_NULL_EXCEPTION.code;
            }
        }
        MediaUploadAuthorInfo auth = getAuth(this.option.getMediaType().getValue(), this.option.getFileName(), "", "");
        if (auth.getCode() == 0) {
            request.token = auth.getAlternative();
            request.date = auth.getDate();
            request.serverIp = handleURL(this.option.getServerIp() + auth.getPath());
            if (this.message.getContent() instanceof MediaMessageContent) {
                request.filePath = ((MediaMessageContent) this.message.getContent()).getLocalPath().toString();
            }
        }
        return auth.getCode();
    }
}
