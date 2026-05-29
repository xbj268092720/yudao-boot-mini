package io.rong.imlib.filetransfer.upload.uploader;

import android.net.Uri;
import io.rong.common.FileInfo;
import io.rong.common.FileUtils;
import io.rong.common.fwlog.FwLog;
import io.rong.common.rlog.RLog;
import io.rong.imlib.IRongCoreEnum;
import io.rong.imlib.NativeClient;
import io.rong.imlib.NativeObject;
import io.rong.imlib.filetransfer.AwsS3UploadRequest;
import io.rong.imlib.filetransfer.Configuration;
import io.rong.imlib.filetransfer.Request;
import io.rong.imlib.filetransfer.download.BaseRequest;
import io.rong.imlib.filetransfer.upload.FilePlatformInfo;
import io.rong.imlib.filetransfer.upload.MediaUploadAuthorInfo;
import io.rong.imlib.filetransfer.upload.uploader.BaseMediaUploader;
import io.rong.imlib.model.Message;
import io.rong.message.MediaMessageContent;

/* loaded from: classes2.dex */
class AwsS3MediaUploader extends BaseMediaUploader {
    private static final String TAG = "AwsS3MediaUploader";

    @Override // io.rong.imlib.filetransfer.upload.uploader.BaseMediaUploader
    protected Configuration getConfiguration() {
        return null;
    }

    public AwsS3MediaUploader(FilePlatformInfo platform, NativeObject nativeObj, Message message) {
        super(platform, nativeObj, message);
    }

    @Override // io.rong.imlib.filetransfer.upload.uploader.IMediaUploader
    public void buildDownloadUrl(String url, final BaseMediaUploader.IGetUrlResultCallback buildUrlCallback) {
        FileInfo fileInfoByUri = FileUtils.getFileInfoByUri(NativeClient.getApplicationContext(), Uri.parse(this.option.getFilePath()));
        FwLog.write(4, 0, FwLog.LogTag.L_MEDIA_URL_T.getTag(), "id|type", Long.valueOf(this.uploadId), "AS3");
        getDownloadUrl(this.option.getMediaType().getValue(), this.option.getFileName(), fileInfoByUri.getName(), new NativeObject.TokenListener() { // from class: io.rong.imlib.filetransfer.upload.uploader.AwsS3MediaUploader.1
            @Override // io.rong.imlib.NativeObject.TokenListener
            public void OnError(int errorCode, String token) {
                if (errorCode == 0) {
                    FwLog.write(4, 0, FwLog.LogTag.L_MEDIA_URL_R.getTag(), "id|type|code", Long.valueOf(AwsS3MediaUploader.this.uploadId), "AS3", 0);
                    buildUrlCallback.onSuccess(token);
                } else {
                    FwLog.write(4, 0, FwLog.LogTag.L_MEDIA_URL_R.getTag(), "id|type|code", Long.valueOf(AwsS3MediaUploader.this.uploadId), "AS3", Integer.valueOf(errorCode));
                    RLog.d(AwsS3MediaUploader.TAG, "GetDownloadUrl onError code =" + errorCode);
                    buildUrlCallback.onError(errorCode);
                }
            }
        }, 2);
    }

    @Override // io.rong.imlib.filetransfer.upload.uploader.IMediaUploader
    public Request buildRequest() {
        AwsS3UploadRequest awsS3UploadRequest = new AwsS3UploadRequest(this.configuration, this);
        awsS3UploadRequest.setContext(NativeClient.getApplicationContext());
        awsS3UploadRequest.mimeType = this.option.getMimeType();
        awsS3UploadRequest.method = BaseRequest.METHOD_POST;
        awsS3UploadRequest.filePath = this.option.getFilePath();
        awsS3UploadRequest.tag = String.valueOf(this.option.getMessageId());
        awsS3UploadRequest.fileName = this.option.getFileName();
        awsS3UploadRequest.isMessage = true;
        awsS3UploadRequest.uploadId = this.uploadId;
        return awsS3UploadRequest;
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
            request.s3Credential = auth.getS3Credential();
            request.s3Algorithm = auth.getS3Algorithm();
            request.s3Date = auth.getS3Date();
            request.s3Policy = auth.getS3Policy();
            request.s3Signature = auth.getS3Signature();
            request.serverIp = handleURL(auth.getS3BucketName() + "." + this.option.getServerIp());
            if (this.message.getContent() instanceof MediaMessageContent) {
                request.filePath = ((MediaMessageContent) this.message.getContent()).getLocalPath().toString();
            }
        }
        return auth.getCode();
    }
}
