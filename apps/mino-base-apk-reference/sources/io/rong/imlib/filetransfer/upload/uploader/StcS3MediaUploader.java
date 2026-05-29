package io.rong.imlib.filetransfer.upload.uploader;

import android.net.Uri;
import com.alipay.sdk.m.n.a;
import io.rong.common.FileInfo;
import io.rong.common.FileUtils;
import io.rong.common.fwlog.FwLog;
import io.rong.common.rlog.RLog;
import io.rong.imlib.IRongCoreEnum;
import io.rong.imlib.NativeClient;
import io.rong.imlib.NativeObject;
import io.rong.imlib.filetransfer.Configuration;
import io.rong.imlib.filetransfer.Request;
import io.rong.imlib.filetransfer.StcUploadRequest;
import io.rong.imlib.filetransfer.download.BaseRequest;
import io.rong.imlib.filetransfer.upload.FilePlatformInfo;
import io.rong.imlib.filetransfer.upload.MediaUploadAuthorInfo;
import io.rong.imlib.filetransfer.upload.uploader.BaseMediaUploader;
import io.rong.imlib.model.Message;
import io.rong.message.MediaMessageContent;

/* loaded from: classes2.dex */
public class StcS3MediaUploader extends BaseMediaUploader {
    private static final String TAG = "StcS3MediaUploader";

    @Override // io.rong.imlib.filetransfer.upload.uploader.BaseMediaUploader
    protected Configuration getConfiguration() {
        return null;
    }

    public StcS3MediaUploader(FilePlatformInfo platform, NativeObject nativeObj, Message message) {
        super(platform, nativeObj, message);
    }

    @Override // io.rong.imlib.filetransfer.upload.uploader.IMediaUploader
    public void buildDownloadUrl(String url, final BaseMediaUploader.IGetUrlResultCallback buildUrlCallback) {
        FileInfo fileInfoByUri = FileUtils.getFileInfoByUri(NativeClient.getApplicationContext(), Uri.parse(this.option.getFilePath()));
        FwLog.write(4, 0, FwLog.LogTag.L_MEDIA_URL_T.getTag(), "id|type", Long.valueOf(this.uploadId), "SS3");
        if (fileInfoByUri != null) {
            getDownloadUrl(this.option.getMediaType().getValue(), this.option.getFileName(), fileInfoByUri.getName(), new NativeObject.TokenListener() { // from class: io.rong.imlib.filetransfer.upload.uploader.StcS3MediaUploader.1
                @Override // io.rong.imlib.NativeObject.TokenListener
                public void OnError(int errorCode, String token) {
                    if (errorCode == 0) {
                        FwLog.write(4, 0, FwLog.LogTag.L_MEDIA_URL_R.getTag(), "id|type|code", Long.valueOf(StcS3MediaUploader.this.uploadId), "SS3", 0);
                        buildUrlCallback.onSuccess(token);
                    } else {
                        FwLog.write(4, 0, FwLog.LogTag.L_MEDIA_URL_R.getTag(), "id|type|code", Long.valueOf(StcS3MediaUploader.this.uploadId), "SS3", Integer.valueOf(errorCode));
                        RLog.d(StcS3MediaUploader.TAG, "GetDownloadUrl onError code =" + errorCode);
                        buildUrlCallback.onError(errorCode);
                    }
                }
            }, 3);
        }
    }

    @Override // io.rong.imlib.filetransfer.upload.uploader.IMediaUploader
    public Request buildRequest() {
        StcUploadRequest stcUploadRequest = new StcUploadRequest(this.configuration, this);
        stcUploadRequest.setContext(NativeClient.getApplicationContext());
        stcUploadRequest.mimeType = this.option.getMimeType();
        stcUploadRequest.method = BaseRequest.METHOD_PUT;
        stcUploadRequest.filePath = this.option.getFilePath();
        stcUploadRequest.tag = String.valueOf(this.option.getMessageId());
        stcUploadRequest.fileName = this.option.getFileName();
        stcUploadRequest.isMessage = true;
        stcUploadRequest.uploadId = this.uploadId;
        return stcUploadRequest;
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
            request.stcAuthorization = auth.getStcAuthorization();
            request.stcContentSha256 = auth.getStcContentSha256();
            request.stcDate = auth.getStcDate();
            String str = this.option.getServerIp() + "/" + auth.getStcBucketName() + "/" + this.option.getFileName();
            if (!str.toLowerCase().startsWith(a.s)) {
                str = "https://" + str;
            }
            request.serverIp = str;
            if (this.message.getContent() instanceof MediaMessageContent) {
                request.filePath = ((MediaMessageContent) this.message.getContent()).getLocalPath().toString();
            }
        }
        return auth.getCode();
    }
}
