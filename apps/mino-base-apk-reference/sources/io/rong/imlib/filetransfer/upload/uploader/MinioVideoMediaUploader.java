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
import io.rong.imlib.filetransfer.MinioSliceCompleteRequest;
import io.rong.imlib.filetransfer.MinioSliceInitRequest;
import io.rong.imlib.filetransfer.MinioSliceUploadRequest;
import io.rong.imlib.filetransfer.Request;
import io.rong.imlib.filetransfer.RequestOption;
import io.rong.imlib.filetransfer.SliceRequestCallBack;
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
public class MinioVideoMediaUploader extends BaseMediaUploader implements SliceRequestCallBack {
    private static final String TAG = "MinioVideoMediaUploader";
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

    public MinioVideoMediaUploader(FilePlatformInfo platform, NativeObject nativeObj, Message message) {
        super(platform, nativeObj, message);
        this.partCount = 0;
        this.compressFinish = true;
        this.errorCode = 0;
        this.mResultList = new ArrayList();
        this.currentProgress = 0;
        this.errorProgress = 0;
    }

    private Request buildInitRequest() {
        MinioSliceInitRequest minioSliceInitRequest = new MinioSliceInitRequest(this.configuration, this);
        minioSliceInitRequest.setContext(NativeClient.getApplicationContext());
        minioSliceInitRequest.mimeType = this.option.getMimeType();
        minioSliceInitRequest.method = BaseRequest.METHOD_POST;
        minioSliceInitRequest.filePath = this.option.getFilePath();
        minioSliceInitRequest.tag = String.valueOf(this.option.getMessageId());
        minioSliceInitRequest.fileName = this.option.getFileName();
        minioSliceInitRequest.isMessage = true;
        minioSliceInitRequest.uploadId = this.uploadId;
        return minioSliceInitRequest;
    }

    @Override // io.rong.imlib.filetransfer.upload.uploader.IMediaUploader
    public void buildDownloadUrl(String url, final BaseMediaUploader.IGetUrlResultCallback buildUrlCallback) {
        FileInfo fileInfoByUri = FileUtils.getFileInfoByUri(NativeClient.getApplicationContext(), Uri.parse(this.option.getFilePath()));
        FwLog.write(4, 0, FwLog.LogTag.L_MEDIA_URL_T.getTag(), "id|type", Long.valueOf(this.uploadId), "MINIO");
        if (fileInfoByUri != null) {
            getDownloadUrl(this.option.getMediaType().getValue(), this.option.getFileName(), fileInfoByUri.getName(), 4, getDownloadExtra(), new NativeObject.TokenListener() { // from class: io.rong.imlib.filetransfer.upload.uploader.MinioVideoMediaUploader.1
                @Override // io.rong.imlib.NativeObject.TokenListener
                public void OnError(int errorCode, String token) {
                    if (errorCode == 0) {
                        FwLog.write(4, 0, FwLog.LogTag.L_MEDIA_URL_R.getTag(), "id|type|code", Long.valueOf(MinioVideoMediaUploader.this.uploadId), "MINIO", 0);
                        buildUrlCallback.onSuccess(token);
                    } else {
                        FwLog.write(4, 0, FwLog.LogTag.L_MEDIA_URL_R.getTag(), "id|type|code", Long.valueOf(MinioVideoMediaUploader.this.uploadId), "MINIO", Integer.valueOf(errorCode));
                        RLog.d(MinioVideoMediaUploader.TAG, "GetDownloadUrl onError code =" + errorCode);
                        buildUrlCallback.onError(errorCode);
                    }
                }
            });
        }
    }

    private Request buildSliceUploadRequest(UploadFileInfo fileInfo) {
        MinioSliceUploadRequest minioSliceUploadRequest = new MinioSliceUploadRequest(this.configuration, this, fileInfo);
        minioSliceUploadRequest.setContext(NativeClient.getApplicationContext());
        minioSliceUploadRequest.mimeType = this.option.getMimeType();
        minioSliceUploadRequest.method = BaseRequest.METHOD_PUT;
        minioSliceUploadRequest.filePath = this.option.getFilePath();
        minioSliceUploadRequest.tag = String.valueOf(this.option.getMessageId());
        minioSliceUploadRequest.fileName = this.option.getFileName();
        minioSliceUploadRequest.isMessage = true;
        minioSliceUploadRequest.uploadId = this.uploadId;
        return minioSliceUploadRequest;
    }

    private Request buildEndRequest(String uploadId) {
        Collections.sort(this.mResultList, new Comparator<StcSliceUploadResult>() { // from class: io.rong.imlib.filetransfer.upload.uploader.MinioVideoMediaUploader.2
            @Override // java.util.Comparator
            public int compare(StcSliceUploadResult o1, StcSliceUploadResult o2) {
                return o1.getPartNumber() - o2.getPartNumber();
            }
        });
        MinioSliceCompleteRequest minioSliceCompleteRequest = new MinioSliceCompleteRequest(this.configuration, this, this.mResultList);
        minioSliceCompleteRequest.setContext(NativeClient.getApplicationContext());
        minioSliceCompleteRequest.mimeType = this.option.getMimeType();
        minioSliceCompleteRequest.method = BaseRequest.METHOD_POST;
        minioSliceCompleteRequest.filePath = this.option.getFilePath();
        minioSliceCompleteRequest.tag = String.valueOf(this.option.getMessageId());
        minioSliceCompleteRequest.fileName = this.option.getFileName();
        minioSliceCompleteRequest.isMessage = true;
        return minioSliceCompleteRequest;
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
            compress(NativeClient.getApplicationContext(), string, str, sizeCalculateVideo, new Mp4Composer.Listener() { // from class: io.rong.imlib.filetransfer.upload.uploader.MinioVideoMediaUploader.3
                int compressProgress = 0;

                @Override // io.rong.common.mp4compose.composer.Mp4Composer.Listener
                public void onCurrentWrittenVideoTime(long l) {
                }

                @Override // io.rong.common.mp4compose.composer.Mp4Composer.Listener
                public void onProgress(double v) {
                    if (!MinioVideoMediaUploader.this.isCancel && MinioVideoMediaUploader.this.errorCode == 0) {
                        int i = (int) (v * 100.0d);
                        int i2 = (i * 4) / 10;
                        int i3 = this.compressProgress;
                        if (i3 < i2) {
                            MinioVideoMediaUploader.this.onSliceProgress(i2 - i3);
                            this.compressProgress = i2;
                        }
                        UploadFileInfo uploadFileInfoCheckProgressUpload = videoSliceHelper.checkProgressUpload(i);
                        if (uploadFileInfoCheckProgressUpload != null) {
                            MinioVideoMediaUploader.this.uploadPart(uploadFileInfoCheckProgressUpload);
                        }
                    }
                }

                @Override // io.rong.common.mp4compose.composer.Mp4Composer.Listener
                public void onCompleted() {
                    if (MinioVideoMediaUploader.this.isCancel) {
                        return;
                    }
                    RLog.d(a0.KEY_UPLOAD_CONFIG, "compress completed");
                    String str2 = String.format("file://%s", str);
                    if (MinioVideoMediaUploader.this.message.getContent() instanceof SightMessage) {
                        Uri uri = Uri.parse(str2);
                        FileInfo fileInfoByUri = FileUtils.getFileInfoByUri(NativeClient.getApplicationContext(), uri);
                        ((SightMessage) MinioVideoMediaUploader.this.message.getContent()).setLocalPath(uri);
                        ((SightMessage) MinioVideoMediaUploader.this.message.getContent()).setSize(fileInfoByUri.getSize());
                    }
                    if (MinioVideoMediaUploader.this.errorCode != 0) {
                        MinioVideoMediaUploader.this.callback.onError(MinioVideoMediaUploader.this.errorCode, MinioVideoMediaUploader.this.platform.getHost());
                        return;
                    }
                    int i = this.compressProgress;
                    if (i < 40) {
                        MinioVideoMediaUploader.this.onSliceProgress(40 - i);
                        this.compressProgress = 40;
                    }
                    for (UploadFileInfo uploadFileInfo : videoSliceHelper.checkCompletedUpload()) {
                        if (uploadFileInfo != null) {
                            MinioVideoMediaUploader.this.uploadPart(uploadFileInfo);
                        }
                    }
                    MinioVideoMediaUploader.this.compressFinish = true;
                }

                @Override // io.rong.common.mp4compose.composer.Mp4Composer.Listener
                public void onCanceled() {
                    MinioVideoMediaUploader.this.compressFinish = true;
                    if (MinioVideoMediaUploader.this.errorCode != 0) {
                        MinioVideoMediaUploader.this.callback.onError(MinioVideoMediaUploader.this.errorCode, MinioVideoMediaUploader.this.platform.getHost());
                    }
                }

                @Override // io.rong.common.mp4compose.composer.Mp4Composer.Listener
                public void onFailed(Exception e) {
                    MinioVideoMediaUploader.this.compressFinish = true;
                    RLog.e(MinioVideoMediaUploader.TAG, "compress video error", e);
                    MinioVideoMediaUploader.this.callback.onError(IRongCoreEnum.CoreErrorCode.RC_VIDEO_COMPRESS_FAILED.code, string);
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
        StatsDataManager.getInstance().recordMediaUpload(true, "MINIO", this.request.serverIp, (int) this.fileSize, (int) (SystemClock.elapsedRealtime() - this.startTs));
    }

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
            CallDispatcher callDispatcher = this.dispatcher;
            if (callDispatcher != null) {
                callDispatcher.pause(String.valueOf(this.message.getMessageId()), null);
            }
            if (this.compressFinish) {
                if (this.callback != null) {
                    this.callback.onError(code, this.platform.getHost());
                }
                this.errorCode = 0;
            } else {
                this.errorCode = code;
            }
        } else {
            if (request instanceof MinioSliceUploadRequest) {
                synchronized (this) {
                    this.errorProgress += ((MinioSliceUploadRequest) request).getCurProportion();
                }
            }
            request.retry++;
            Call.create(this.dispatcher, request).enqueue();
        }
        StatsDataManager.getInstance().recordMediaUpload(false, "MINIO", request.serverIp, -1, -1);
    }

    @Override // io.rong.imlib.filetransfer.RequestCallBack
    public int doAuth(Request request) {
        if (request instanceof MinioSliceInitRequest) {
            MediaUploadAuthorInfo auth = getAuth(this.option.getMediaType().getValue(), this.option.getFileName(), BaseRequest.METHOD_POST, RequestParameters.SUBRESOURCE_UPLOADS, getAuthExtra());
            if (auth.getCode() == 0) {
                request.minioAuthorization = auth.getMinioAuthorization();
                request.minioContentSha256 = auth.getMinioContentSha256();
                request.minioDate = auth.getMinioDate();
                String str = this.option.getServerIp() + "/" + auth.getMinioBucketName() + "/" + this.option.getFileName() + "?uploads";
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
        if (request instanceof MinioSliceUploadRequest) {
            UploadFileInfo uploadFileInfo = ((MinioSliceUploadRequest) request).getUploadFileInfo();
            MediaUploadAuthorInfo auth2 = getAuth(this.option.getMediaType().getValue(), this.option.getFileName(), BaseRequest.METHOD_PUT, "partNumber=" + uploadFileInfo.getPartNumber() + "&uploadId=" + uploadFileInfo.getUploadId(), getAuthExtra());
            if (auth2.getCode() == 0) {
                request.minioAuthorization = auth2.getMinioAuthorization();
                request.minioContentSha256 = auth2.getMinioContentSha256();
                request.minioDate = auth2.getMinioDate();
                String str2 = this.option.getServerIp() + "/" + auth2.getMinioBucketName() + "/" + this.option.getFileName() + "?partNumber=" + uploadFileInfo.getPartNumber() + "&uploadId=" + uploadFileInfo.getUploadId();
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
        if (request instanceof MinioSliceCompleteRequest) {
            String uploadId = ((MinioSliceCompleteRequest) request).getUploadId();
            MediaUploadAuthorInfo auth3 = getAuth(this.option.getMediaType().getValue(), this.option.getFileName(), BaseRequest.METHOD_POST, "uploadId=" + uploadId, getAuthExtra());
            if (auth3.getCode() == 0) {
                request.minioAuthorization = auth3.getMinioAuthorization();
                request.minioContentSha256 = auth3.getMinioContentSha256();
                request.minioDate = auth3.getMinioDate();
                String str3 = this.option.getServerIp() + "/" + auth3.getMinioBucketName() + "/" + this.option.getFileName() + "?uploadId=" + uploadId;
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
