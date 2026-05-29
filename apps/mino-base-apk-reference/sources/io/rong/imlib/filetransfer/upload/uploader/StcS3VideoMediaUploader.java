package io.rong.imlib.filetransfer.upload.uploader;

import android.net.Uri;
import android.os.SystemClock;
import com.alibaba.sdk.android.oss.common.RequestParameters;
import com.alipay.sdk.m.n.a;
import faceverify.a0;
import io.rong.common.FileInfo;
import io.rong.common.FileUtils;
import io.rong.common.LibStorageUtils;
import io.rong.common.fwlog.FwLog;
import io.rong.common.mp4compose.composer.Mp4Composer;
import io.rong.common.rlog.RLog;
import io.rong.imlib.IRongCoreEnum;
import io.rong.imlib.NativeClient;
import io.rong.imlib.NativeObject;
import io.rong.imlib.filetransfer.Call;
import io.rong.imlib.filetransfer.CallDispatcher;
import io.rong.imlib.filetransfer.Configuration;
import io.rong.imlib.filetransfer.FtConst;
import io.rong.imlib.filetransfer.FtUtilities;
import io.rong.imlib.filetransfer.Request;
import io.rong.imlib.filetransfer.RequestOption;
import io.rong.imlib.filetransfer.SliceRequestCallBack;
import io.rong.imlib.filetransfer.StcSliceCompleteRequest;
import io.rong.imlib.filetransfer.StcSliceInitRequest;
import io.rong.imlib.filetransfer.StcSliceUploadRequest;
import io.rong.imlib.filetransfer.download.BaseRequest;
import io.rong.imlib.filetransfer.upload.FilePlatformInfo;
import io.rong.imlib.filetransfer.upload.MediaUploadAuthorInfo;
import io.rong.imlib.filetransfer.upload.MediaUploadEngine;
import io.rong.imlib.filetransfer.upload.StcSliceUploadResult;
import io.rong.imlib.filetransfer.upload.uploader.BaseMediaUploader;
import io.rong.imlib.model.Message;
import io.rong.imlib.model.Size;
import io.rong.imlib.stats.StatsDataManager;
import io.rong.message.MediaMessageContent;
import io.rong.message.SightMessage;
import java.io.File;
import java.util.ArrayList;
import java.util.Collections;
import java.util.Comparator;
import java.util.List;

/* loaded from: classes2.dex */
public class StcS3VideoMediaUploader extends BaseMediaUploader implements SliceRequestCallBack {
    private static final String TAG = "StcS3VideoMediaUploader";
    private boolean compressFinish;
    int currentProgress;
    private CallDispatcher dispatcher;
    private int errorCode;
    private int errorProgress;
    private long fileSize;
    private List<StcSliceUploadResult> mResultList;
    private FtConst.MediaType mediaType;
    private String mimeKey;
    private FtConst.MimeType mimeType;
    protected boolean notifyCancel;
    private int partCount;
    private long startTs;

    @Override // io.rong.imlib.filetransfer.upload.uploader.IMediaUploader
    public Request buildRequest() {
        return null;
    }

    @Override // io.rong.imlib.filetransfer.upload.uploader.BaseMediaUploader
    protected Configuration getConfiguration() {
        return null;
    }

    public StcS3VideoMediaUploader(FilePlatformInfo platform, NativeObject nativeObj, Message message) {
        super(platform, nativeObj, message);
        this.partCount = 0;
        this.compressFinish = true;
        this.errorCode = 0;
        this.mResultList = new ArrayList();
        this.currentProgress = 0;
        this.errorProgress = 0;
    }

    private Request buildInitRequest() {
        StcSliceInitRequest stcSliceInitRequest = new StcSliceInitRequest(this.configuration, this);
        stcSliceInitRequest.setContext(NativeClient.getApplicationContext());
        stcSliceInitRequest.mimeType = this.option.getMimeType();
        stcSliceInitRequest.method = BaseRequest.METHOD_POST;
        stcSliceInitRequest.filePath = this.option.getFilePath();
        stcSliceInitRequest.tag = String.valueOf(this.option.getMessageId());
        stcSliceInitRequest.fileName = this.option.getFileName();
        stcSliceInitRequest.isMessage = true;
        stcSliceInitRequest.uploadId = this.uploadId;
        return stcSliceInitRequest;
    }

    @Override // io.rong.imlib.filetransfer.upload.uploader.IMediaUploader
    public void buildDownloadUrl(String url, final BaseMediaUploader.IGetUrlResultCallback buildUrlCallback) {
        FileInfo fileInfoByUri = FileUtils.getFileInfoByUri(NativeClient.getApplicationContext(), Uri.parse(this.option.getFilePath()));
        FwLog.write(4, 0, FwLog.LogTag.L_MEDIA_URL_T.getTag(), "id|type", Long.valueOf(this.uploadId), "SS3");
        if (fileInfoByUri != null) {
            getDownloadUrl(this.option.getMediaType().getValue(), this.option.getFileName(), fileInfoByUri.getName(), new NativeObject.TokenListener() { // from class: io.rong.imlib.filetransfer.upload.uploader.StcS3VideoMediaUploader.1
                @Override // io.rong.imlib.NativeObject.TokenListener
                public void OnError(int errorCode, String token) {
                    if (errorCode == 0) {
                        FwLog.write(4, 0, FwLog.LogTag.L_MEDIA_URL_R.getTag(), "id|type|code", Long.valueOf(StcS3VideoMediaUploader.this.uploadId), "SS3", 0);
                        buildUrlCallback.onSuccess(token);
                    } else {
                        FwLog.write(4, 0, FwLog.LogTag.L_MEDIA_URL_R.getTag(), "id|type|code", Long.valueOf(StcS3VideoMediaUploader.this.uploadId), "SS3", Integer.valueOf(errorCode));
                        RLog.d(StcS3VideoMediaUploader.TAG, "GetDownloadUrl onError code =" + errorCode);
                        buildUrlCallback.onError(errorCode);
                    }
                }
            }, 3);
        }
    }

    private Request buildSliceUploadRequest(UploadFileInfo fileInfo) {
        StcSliceUploadRequest stcSliceUploadRequest = new StcSliceUploadRequest(this.configuration, this, fileInfo);
        stcSliceUploadRequest.setContext(NativeClient.getApplicationContext());
        stcSliceUploadRequest.mimeType = this.option.getMimeType();
        stcSliceUploadRequest.method = BaseRequest.METHOD_PUT;
        stcSliceUploadRequest.filePath = this.option.getFilePath();
        stcSliceUploadRequest.tag = String.valueOf(this.option.getMessageId());
        stcSliceUploadRequest.fileName = this.option.getFileName();
        stcSliceUploadRequest.isMessage = true;
        stcSliceUploadRequest.uploadId = this.uploadId;
        return stcSliceUploadRequest;
    }

    private Request buildEndRequest(String uploadId) {
        Collections.sort(this.mResultList, new Comparator<StcSliceUploadResult>() { // from class: io.rong.imlib.filetransfer.upload.uploader.StcS3VideoMediaUploader.2
            @Override // java.util.Comparator
            public int compare(StcSliceUploadResult o1, StcSliceUploadResult o2) {
                return o1.getPartNumber() - o2.getPartNumber();
            }
        });
        StcSliceCompleteRequest stcSliceCompleteRequest = new StcSliceCompleteRequest(this.configuration, this, this.mResultList);
        stcSliceCompleteRequest.setContext(NativeClient.getApplicationContext());
        stcSliceCompleteRequest.mimeType = this.option.getMimeType();
        stcSliceCompleteRequest.method = BaseRequest.METHOD_POST;
        stcSliceCompleteRequest.filePath = this.option.getFilePath();
        stcSliceCompleteRequest.tag = String.valueOf(this.option.getMessageId());
        stcSliceCompleteRequest.fileName = this.option.getFileName();
        stcSliceCompleteRequest.isMessage = true;
        return stcSliceCompleteRequest;
    }

    @Override // io.rong.imlib.filetransfer.upload.uploader.BaseMediaUploader, io.rong.imlib.filetransfer.upload.uploader.IMediaUploader
    public void run(final CallDispatcher dispatcher, FileInfo fileInfo, final MediaUploadEngine.IMediaUploadResultCallback callback) {
        if (this.isCancel) {
            return;
        }
        this.callback = callback;
        this.mimeType = FtUtilities.getMimeType(this.message);
        this.mediaType = FtUtilities.getMediaType(this.message);
        this.mimeKey = FtUtilities.generateKey(this.mAppKey, this.mCurUserId) + FtUtilities.getSuffixName(fileInfo.getName());
        this.dispatcher = dispatcher;
        this.option = RequestOption.Upload.newBuilder(((MediaMessageContent) this.message.getContent()).getLocalPath(), this.mimeKey, this.mimeType, this.mediaType, this.message, this.message.getMessageId(), this.platform.getHost()).build();
        this.request = buildInitRequest();
        Call.create(dispatcher, this.request).enqueue();
    }

    @Override // io.rong.imlib.filetransfer.SliceRequestCallBack
    public void onSliceInitComplete(final String uploadId) {
        if (this.isCancel) {
            return;
        }
        if (NativeClient.getInstance().hasIPCMessageInterceptor()) {
            this.message = NativeClient.getInstance().getMessageInterceptor().onUploadMediaMessage(this.message);
            if (this.message == null || this.message.getContent() == null) {
                FwLog.write(3, 0, FwLog.LogTag.L_INTERCEPT_MSG_S.getTag(), "method|code", "onUploadMediaMessage", Integer.valueOf(IRongCoreEnum.CoreErrorCode.RC_MESSAGE_NULL_EXCEPTION.code));
                if (this.callback != null) {
                    this.callback.onError(IRongCoreEnum.CoreErrorCode.RC_MESSAGE_NULL_EXCEPTION.code, null);
                    return;
                }
                return;
            }
        }
        this.compressFinish = false;
        final String string = ((MediaMessageContent) this.message.getContent()).getLocalPath().toString();
        try {
            Size sizeCalculateVideo = calculateVideo(NativeClient.getApplicationContext(), string);
            final String str = LibStorageUtils.getMediaDownloadDir(NativeClient.getApplicationContext(), "video") + File.separator + "RONGCLOUD_" + uploadId + ".mp4";
            final VideoSliceHelper videoSliceHelper = new VideoSliceHelper(Uri.parse(str), uploadId);
            RLog.d(a0.KEY_UPLOAD_CONFIG, "compress start");
            compress(NativeClient.getApplicationContext(), string, str, sizeCalculateVideo, new Mp4Composer.Listener() { // from class: io.rong.imlib.filetransfer.upload.uploader.StcS3VideoMediaUploader.3
                int compressProgress = 0;

                @Override // io.rong.common.mp4compose.composer.Mp4Composer.Listener
                public void onCurrentWrittenVideoTime(long l) {
                }

                @Override // io.rong.common.mp4compose.composer.Mp4Composer.Listener
                public void onProgress(double v) {
                    if (!StcS3VideoMediaUploader.this.isCancel && StcS3VideoMediaUploader.this.errorCode == 0) {
                        int i = (int) (v * 100.0d);
                        int i2 = (i * 4) / 10;
                        int i3 = this.compressProgress;
                        if (i3 < i2) {
                            StcS3VideoMediaUploader.this.onSliceProgress(i2 - i3);
                            this.compressProgress = i2;
                        }
                        UploadFileInfo uploadFileInfoCheckProgressUpload = videoSliceHelper.checkProgressUpload(i);
                        if (uploadFileInfoCheckProgressUpload != null) {
                            StcS3VideoMediaUploader.this.uploadPart(uploadFileInfoCheckProgressUpload);
                        }
                    }
                }

                @Override // io.rong.common.mp4compose.composer.Mp4Composer.Listener
                public void onCompleted() {
                    if (StcS3VideoMediaUploader.this.isCancel) {
                        return;
                    }
                    RLog.d(a0.KEY_UPLOAD_CONFIG, "compress completed");
                    String str2 = String.format("file://%s", str);
                    if (StcS3VideoMediaUploader.this.message.getContent() instanceof SightMessage) {
                        Uri uri = Uri.parse(str2);
                        FileInfo fileInfoByUri = FileUtils.getFileInfoByUri(NativeClient.getApplicationContext(), uri);
                        ((SightMessage) StcS3VideoMediaUploader.this.message.getContent()).setLocalPath(uri);
                        ((SightMessage) StcS3VideoMediaUploader.this.message.getContent()).setSize(fileInfoByUri.getSize());
                    }
                    if (StcS3VideoMediaUploader.this.errorCode != 0) {
                        StcS3VideoMediaUploader.this.callback.onError(StcS3VideoMediaUploader.this.errorCode, StcS3VideoMediaUploader.this.platform.getHost());
                        return;
                    }
                    int i = this.compressProgress;
                    if (i < 40) {
                        StcS3VideoMediaUploader.this.onSliceProgress(40 - i);
                        this.compressProgress = 40;
                    }
                    for (UploadFileInfo uploadFileInfo : videoSliceHelper.checkCompletedUpload()) {
                        if (uploadFileInfo != null) {
                            StcS3VideoMediaUploader.this.uploadPart(uploadFileInfo);
                        }
                    }
                    StcS3VideoMediaUploader.this.compressFinish = true;
                }

                @Override // io.rong.common.mp4compose.composer.Mp4Composer.Listener
                public void onCanceled() {
                    StcS3VideoMediaUploader.this.compressFinish = true;
                    if (StcS3VideoMediaUploader.this.errorCode != 0) {
                        StcS3VideoMediaUploader.this.callback.onError(StcS3VideoMediaUploader.this.errorCode, StcS3VideoMediaUploader.this.platform.getHost());
                    }
                }

                @Override // io.rong.common.mp4compose.composer.Mp4Composer.Listener
                public void onFailed(Exception e) {
                    StcS3VideoMediaUploader.this.compressFinish = true;
                    RLog.e(StcS3VideoMediaUploader.TAG, "compress video error", e);
                    StcS3VideoMediaUploader.this.callback.onError(IRongCoreEnum.CoreErrorCode.RC_VIDEO_COMPRESS_FAILED.code, string);
                }
            });
        } catch (Exception e) {
            this.compressFinish = true;
            RLog.e(TAG, "compress video error", e);
            this.callback.onError(IRongCoreEnum.CoreErrorCode.RC_VIDEO_COMPRESS_FAILED.code, string);
        }
    }

    /* JADX INFO: Access modifiers changed from: private */
    public void uploadPart(final UploadFileInfo uploadFileInfo) {
        synchronized (this) {
            this.partCount++;
        }
        this.option = RequestOption.Upload.newBuilder(((MediaMessageContent) this.message.getContent()).getLocalPath(), this.mimeKey, this.mimeType, this.mediaType, this.message, this.message.getMessageId(), this.platform.getHost()).build();
        Call.create(this.dispatcher, buildSliceUploadRequest(uploadFileInfo)).enqueue();
    }

    @Override // io.rong.imlib.filetransfer.SliceRequestCallBack
    public void onSliceUploadComplete(final StcSliceUploadResult result) {
        if (this.isCancel) {
            return;
        }
        this.mResultList.add(result);
        if (this.compressFinish && this.partCount == this.mResultList.size()) {
            RLog.d(a0.KEY_UPLOAD_CONFIG, "auth upload  end start");
            this.option = RequestOption.Upload.newBuilder(((MediaMessageContent) this.message.getContent()).getLocalPath(), this.mimeKey, this.mimeType, this.mediaType, this.message, this.message.getMessageId(), this.platform.getHost()).build();
            this.request = buildEndRequest(result.getUploadId());
            Call.create(this.dispatcher, this.request).enqueue();
        }
        StatsDataManager.getInstance().recordMediaUpload(true, "SS3", this.request.serverIp, (int) this.fileSize, (int) (SystemClock.elapsedRealtime() - this.startTs));
    }

    /* JADX INFO: Access modifiers changed from: private */
    public void onSliceProgress(int additionalProgress) {
        synchronized (this) {
            int i = this.errorProgress;
            if (i == 0) {
                int i2 = this.currentProgress + additionalProgress;
                this.currentProgress = i2;
                if (i2 > 100) {
                    this.currentProgress = 100;
                }
            } else if (i >= additionalProgress) {
                this.errorProgress = i - additionalProgress;
            } else {
                this.errorProgress = 0;
                int i3 = this.currentProgress + (additionalProgress - i);
                this.currentProgress = i3;
                if (i3 > 100) {
                    this.currentProgress = 100;
                }
            }
        }
        this.callback.onProgress(this.currentProgress);
    }

    @Override // io.rong.imlib.filetransfer.SliceRequestCallBack
    public void onSliceProgress(Request request, int additionalProgress) {
        synchronized (this) {
            int i = this.errorProgress;
            if (i == 0) {
                int i2 = this.currentProgress + additionalProgress;
                this.currentProgress = i2;
                if (i2 > 100) {
                    this.currentProgress = 100;
                }
            } else if (i >= additionalProgress) {
                this.errorProgress = i - additionalProgress;
            } else {
                this.errorProgress = 0;
                int i3 = this.currentProgress + (additionalProgress - i);
                this.currentProgress = i3;
                if (i3 > 100) {
                    this.currentProgress = 100;
                }
            }
        }
        onProgress(request, this.currentProgress);
    }

    @Override // io.rong.imlib.filetransfer.upload.uploader.BaseMediaUploader, io.rong.imlib.filetransfer.RequestCallBack
    public void onError(Request request, int code) {
        if (request.retry > 0) {
            this.dispatcher.cancel(String.valueOf(this.message.getMessageId()), null);
            if (this.compressFinish) {
                if (this.callback != null) {
                    this.callback.onError(code, this.platform.getHost());
                }
                this.errorCode = 0;
            } else {
                this.errorCode = code;
            }
        } else {
            if (request instanceof StcSliceUploadRequest) {
                synchronized (this) {
                    this.errorProgress += ((StcSliceUploadRequest) request).getCurProportion();
                }
            }
            request.retry++;
            Call.create(this.dispatcher, request).enqueue();
        }
        StatsDataManager.getInstance().recordMediaUpload(false, "SS3", request.serverIp, -1, -1);
    }

    @Override // io.rong.imlib.filetransfer.RequestCallBack
    public int doAuth(Request request) {
        if (request instanceof StcSliceInitRequest) {
            MediaUploadAuthorInfo auth = getAuth(this.option.getMediaType().getValue(), this.option.getFileName(), BaseRequest.METHOD_POST, RequestParameters.SUBRESOURCE_UPLOADS);
            if (auth.getCode() == 0) {
                request.stcAuthorization = auth.getStcAuthorization();
                request.stcContentSha256 = auth.getStcContentSha256();
                request.stcDate = auth.getStcDate();
                String str = this.option.getServerIp() + "/" + auth.getStcBucketName() + "/" + this.option.getFileName() + "?uploads";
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
        if (request instanceof StcSliceUploadRequest) {
            UploadFileInfo uploadFileInfo = ((StcSliceUploadRequest) request).getUploadFileInfo();
            MediaUploadAuthorInfo auth2 = getAuth(this.option.getMediaType().getValue(), this.option.getFileName(), BaseRequest.METHOD_PUT, "partNumber=" + uploadFileInfo.getPartNumber() + "&uploadId=" + uploadFileInfo.getUploadId());
            if (auth2.getCode() == 0) {
                request.stcAuthorization = auth2.getStcAuthorization();
                request.stcContentSha256 = auth2.getStcContentSha256();
                request.stcDate = auth2.getStcDate();
                String str2 = this.option.getServerIp() + "/" + auth2.getStcBucketName() + "/" + this.option.getFileName() + "?partNumber=" + uploadFileInfo.getPartNumber() + "&uploadId=" + uploadFileInfo.getUploadId();
                if (!str2.toLowerCase().startsWith(a.s)) {
                    str2 = "https://" + str2;
                }
                request.serverIp = str2;
                if (this.message.getContent() instanceof MediaMessageContent) {
                    request.filePath = ((MediaMessageContent) this.message.getContent()).getLocalPath().toString();
                }
            }
            return auth2.getCode();
        }
        if (request instanceof StcSliceCompleteRequest) {
            String uploadId = ((StcSliceCompleteRequest) request).getUploadId();
            MediaUploadAuthorInfo auth3 = getAuth(this.option.getMediaType().getValue(), this.option.getFileName(), BaseRequest.METHOD_POST, "uploadId=" + uploadId);
            if (auth3.getCode() == 0) {
                request.stcAuthorization = auth3.getStcAuthorization();
                request.stcContentSha256 = auth3.getStcContentSha256();
                request.stcDate = auth3.getStcDate();
                String str3 = this.option.getServerIp() + "/" + auth3.getStcBucketName() + "/" + this.option.getFileName() + "?uploadId=" + uploadId;
                if (!str3.toLowerCase().startsWith(a.s)) {
                    str3 = "https://" + str3;
                }
                request.serverIp = str3;
                if (this.message.getContent() instanceof MediaMessageContent) {
                    request.filePath = ((MediaMessageContent) this.message.getContent()).getLocalPath().toString();
                }
            }
            return auth3.getCode();
        }
        return IRongCoreEnum.CoreErrorCode.RC_NET_UNAVAILABLE.getValue();
    }

    @Override // io.rong.imlib.filetransfer.upload.uploader.BaseMediaUploader, io.rong.imlib.filetransfer.RequestCallBack
    public void onCanceled(String tag) {
        if (this.callback == null || this.notifyCancel) {
            return;
        }
        this.notifyCancel = true;
        this.callback.onCanceled(tag, this.platform.getHost());
    }
}
