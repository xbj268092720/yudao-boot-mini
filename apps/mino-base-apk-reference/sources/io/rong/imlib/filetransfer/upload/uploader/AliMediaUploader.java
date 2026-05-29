package io.rong.imlib.filetransfer.upload.uploader;

import android.net.Uri;
import androidx.exifinterface.media.ExifInterface;
import io.rong.common.FileInfo;
import io.rong.common.FileUtils;
import io.rong.common.fwlog.FwLog;
import io.rong.common.rlog.RLog;
import io.rong.imlib.IRongCoreEnum;
import io.rong.imlib.NativeClient;
import io.rong.imlib.NativeObject;
import io.rong.imlib.filetransfer.AliUploadRequest;
import io.rong.imlib.filetransfer.Configuration;
import io.rong.imlib.filetransfer.Request;
import io.rong.imlib.filetransfer.download.BaseRequest;
import io.rong.imlib.filetransfer.upload.FilePlatformInfo;
import io.rong.imlib.filetransfer.upload.MediaUploadAuthorInfo;
import io.rong.imlib.filetransfer.upload.uploader.BaseMediaUploader;
import io.rong.imlib.model.Message;
import io.rong.message.MediaMessageContent;

/* loaded from: classes2.dex */
public class AliMediaUploader extends BaseMediaUploader {
    private static final String TAG = "AliMediaUploader";

    @Override // io.rong.imlib.filetransfer.upload.uploader.BaseMediaUploader
    protected Configuration getConfiguration() {
        return null;
    }

    public AliMediaUploader(FilePlatformInfo platform, NativeObject nativeObj, Message message) {
        super(platform, nativeObj, message);
    }

    @Override // io.rong.imlib.filetransfer.upload.uploader.IMediaUploader
    public void buildDownloadUrl(String url, final BaseMediaUploader.IGetUrlResultCallback buildUrlCallback) {
        FileInfo fileInfoByUri = FileUtils.getFileInfoByUri(NativeClient.getApplicationContext(), Uri.parse(this.option.getFilePath()));
        FwLog.write(4, 0, FwLog.LogTag.L_MEDIA_URL_T.getTag(), "id|type", Long.valueOf(this.uploadId), ExifInterface.GPS_MEASUREMENT_IN_PROGRESS);
        getDownloadUrl(this.option.getMediaType().getValue(), this.option.getFileName(), fileInfoByUri.getName(), new NativeObject.TokenListener() { // from class: io.rong.imlib.filetransfer.upload.uploader.AliMediaUploader.1
            @Override // io.rong.imlib.NativeObject.TokenListener
            public void OnError(int errorCode, String token) {
                if (errorCode == 0) {
                    FwLog.write(4, 0, FwLog.LogTag.L_MEDIA_URL_R.getTag(), "id|type|code", Long.valueOf(AliMediaUploader.this.uploadId), ExifInterface.GPS_MEASUREMENT_IN_PROGRESS, 0);
                    buildUrlCallback.onSuccess(token);
                } else {
                    FwLog.write(4, 0, FwLog.LogTag.L_MEDIA_URL_R.getTag(), "id|type|code", Long.valueOf(AliMediaUploader.this.uploadId), ExifInterface.GPS_MEASUREMENT_IN_PROGRESS, Integer.valueOf(errorCode));
                    RLog.d(AliMediaUploader.TAG, "GetDownloadUrl onError code =" + errorCode);
                    buildUrlCallback.onError(errorCode);
                }
            }
        }, 1);
    }

    @Override // io.rong.imlib.filetransfer.upload.uploader.IMediaUploader
    public Request buildRequest() {
        AliUploadRequest aliUploadRequest = new AliUploadRequest(this.configuration, this);
        aliUploadRequest.setContext(NativeClient.getApplicationContext());
        aliUploadRequest.mimeType = this.option.getMimeType();
        aliUploadRequest.method = BaseRequest.METHOD_POST;
        aliUploadRequest.filePath = this.option.getFilePath();
        aliUploadRequest.tag = String.valueOf(this.option.getMessageId());
        aliUploadRequest.fileName = this.option.getFileName();
        aliUploadRequest.isMessage = true;
        aliUploadRequest.uploadId = this.uploadId;
        return aliUploadRequest;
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
            request.serverIp = handleURL(auth.getBucketName() + "." + this.option.getServerIp());
            request.ossAccessKeyId = auth.getOssAccessKeyId();
            request.signature = auth.getOssSignature();
            request.policy = auth.getOssPolicy();
            if (this.message.getContent() instanceof MediaMessageContent) {
                request.filePath = ((MediaMessageContent) this.message.getContent()).getLocalPath().toString();
            }
        }
        return auth.getCode();
    }
}
