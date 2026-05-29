package io.rong.imlib.filetransfer.upload.uploader;

import android.content.Context;
import android.media.MediaMetadataRetriever;
import android.net.Uri;
import androidx.media3.datasource.cache.CacheDataSink;
import androidx.media3.extractor.text.ttml.TtmlNode;
import com.alipay.sdk.m.n.a;
import io.rong.common.FileInfo;
import io.rong.common.FileUtils;
import io.rong.common.LibStorageUtils;
import io.rong.common.RLog;
import io.rong.common.fwlog.FwLog;
import io.rong.common.mp4compose.VideoFormatMimeType;
import io.rong.common.mp4compose.composer.Mp4Composer;
import io.rong.common.videoslimmer.VideoSlimEncoder;
import io.rong.common.videoslimmer.listner.SlimProgressListener;
import io.rong.imlib.IRongCoreEnum;
import io.rong.imlib.NativeClient;
import io.rong.imlib.NativeObject;
import io.rong.imlib.RCConfiguration;
import io.rong.imlib.RongCoreClientImpl;
import io.rong.imlib.common.DeviceUtils;
import io.rong.imlib.common.ExecutorFactory;
import io.rong.imlib.common.NetUtils;
import io.rong.imlib.filetransfer.Call;
import io.rong.imlib.filetransfer.CallDispatcher;
import io.rong.imlib.filetransfer.Configuration;
import io.rong.imlib.filetransfer.FtConst;
import io.rong.imlib.filetransfer.FtUtilities;
import io.rong.imlib.filetransfer.Request;
import io.rong.imlib.filetransfer.RequestCallBack;
import io.rong.imlib.filetransfer.RequestOption;
import io.rong.imlib.filetransfer.upload.FilePlatformInfo;
import io.rong.imlib.filetransfer.upload.MediaUploadAuthorInfo;
import io.rong.imlib.filetransfer.upload.MediaUploadEngine;
import io.rong.imlib.model.Message;
import io.rong.imlib.model.Size;
import io.rong.message.FileMessage;
import io.rong.message.MediaMessageContent;
import io.rong.message.SightMessage;
import java.io.File;
import java.util.concurrent.CountDownLatch;
import java.util.concurrent.LinkedBlockingQueue;
import java.util.concurrent.ThreadPoolExecutor;
import java.util.concurrent.TimeUnit;
import org.json.JSONException;
import org.json.JSONObject;

/* loaded from: classes2.dex */
public abstract class BaseMediaUploader implements RequestCallBack, IMediaUploader {
    private static final String COMPRESS = "compress";
    private static final int DEFAULT_VIDEO_COMPRESS_HEIGHT = 960;
    private static final int DEFAULT_VIDEO_COMPRESS_WIDTH = 544;
    private static final int ROUTAION_270 = 270;
    private static final int ROUTAION_90 = 90;
    private static final String TAG = "BaseMediaUploader";
    private static final int VIDEO_COMPRESS_FACTOR = 16;
    private static final ThreadPoolExecutor compressExecutor;
    protected MediaUploadEngine.IMediaUploadResultCallback callback;
    protected Configuration configuration;
    protected long fileSize;
    protected boolean isCancel;
    protected String mAppKey;
    protected String mCurUserId;
    protected Message message;
    protected NativeObject nativeObj;
    protected RequestOption.Upload option;
    protected FilePlatformInfo platform;
    protected Request request;
    protected long uploadId;

    public interface IGetUrlResultCallback {
        void onError(int errorCode);

        void onSuccess(String url);
    }

    protected abstract Configuration getConfiguration();

    static {
        ThreadPoolExecutor threadPoolExecutor = new ThreadPoolExecutor(1, 1, 60L, TimeUnit.SECONDS, new LinkedBlockingQueue(), ExecutorFactory.threadFactory(COMPRESS));
        compressExecutor = threadPoolExecutor;
        threadPoolExecutor.allowCoreThreadTimeOut(true);
    }

    protected BaseMediaUploader(FilePlatformInfo platform, NativeObject nativeObj, Message message) {
        Configuration configurationBuild;
        this.platform = platform;
        this.nativeObj = nativeObj;
        this.message = message;
        if (getConfiguration() != null) {
            configurationBuild = getConfiguration();
        } else {
            configurationBuild = new Configuration.Builder().connectTimeout(30).readTimeout(60).build();
        }
        this.configuration = configurationBuild;
    }

    protected static boolean needMultiUpload(Message message) {
        return (message.getContent() instanceof FileMessage) && ((FileMessage) message.getContent()).getSize() > 10485760;
    }

    @Override // io.rong.imlib.filetransfer.upload.uploader.IMediaUploader
    public void run(final CallDispatcher dispatcher, final FileInfo fileInfo, final MediaUploadEngine.IMediaUploadResultCallback callback) {
        if (this.isCancel) {
            return;
        }
        this.callback = callback;
        final String string = ((MediaMessageContent) this.message.getContent()).getLocalPath().toString();
        if (needVideoCompress(this.message)) {
            try {
                Size sizeCalculateVideo = calculateVideo(NativeClient.getApplicationContext(), string);
                final String str = LibStorageUtils.getMediaDownloadDir(NativeClient.getApplicationContext(), "video") + File.separator + System.currentTimeMillis() + ".mp4";
                compress(NativeClient.getApplicationContext(), string, str, sizeCalculateVideo, new Mp4Composer.Listener() { // from class: io.rong.imlib.filetransfer.upload.uploader.BaseMediaUploader.1
                    @Override // io.rong.common.mp4compose.composer.Mp4Composer.Listener
                    public void onProgress(double v) {
                        RLog.d(BaseMediaUploader.TAG, "compress onProgress" + v);
                    }

                    @Override // io.rong.common.mp4compose.composer.Mp4Composer.Listener
                    public void onCurrentWrittenVideoTime(long l) {
                        RLog.d(BaseMediaUploader.TAG, "compress onCurrentWrittenVideoTime" + l);
                    }

                    @Override // io.rong.common.mp4compose.composer.Mp4Composer.Listener
                    public void onCompleted() {
                        if (BaseMediaUploader.this.isCancel) {
                            return;
                        }
                        String str2 = String.format("file://%s", str);
                        if (BaseMediaUploader.this.message.getContent() instanceof SightMessage) {
                            Uri uri = Uri.parse(str2);
                            FileInfo fileInfoByUri = FileUtils.getFileInfoByUri(NativeClient.getApplicationContext(), uri);
                            ((SightMessage) BaseMediaUploader.this.message.getContent()).setLocalPath(uri);
                            ((SightMessage) BaseMediaUploader.this.message.getContent()).setSize(fileInfoByUri.getSize());
                        }
                        BaseMediaUploader.this.upload(dispatcher, fileInfo);
                    }

                    @Override // io.rong.common.mp4compose.composer.Mp4Composer.Listener
                    public void onCanceled() {
                        RLog.d(BaseMediaUploader.TAG, "compress onCanceled");
                    }

                    @Override // io.rong.common.mp4compose.composer.Mp4Composer.Listener
                    public void onFailed(Exception e) {
                        RLog.e(BaseMediaUploader.TAG, "compress video error", e);
                        callback.onError(IRongCoreEnum.CoreErrorCode.RC_VIDEO_COMPRESS_FAILED.code, string);
                    }
                });
                return;
            } catch (Exception e) {
                RLog.e(TAG, "compress video error", e);
                callback.onError(IRongCoreEnum.CoreErrorCode.RC_VIDEO_COMPRESS_FAILED.code, string);
                return;
            }
        }
        upload(dispatcher, fileInfo);
    }

    /* JADX INFO: Access modifiers changed from: private */
    public static boolean needVideoCompress(Message message) {
        if ((message.getContent() instanceof SightMessage) && !((SightMessage) message.getContent()).isOriginal()) {
            return !((SightMessage) message.getContent()).getLocalPath().toString().contains("RONGCLOUD_");
        }
        return false;
    }

    protected Size calculateVideo(Context context, String fileUri) throws Exception {
        MediaMetadataRetriever mediaMetadataRetriever = null;
        try {
            MediaMetadataRetriever mediaMetadataRetriever2 = new MediaMetadataRetriever();
            try {
                if (FileUtils.uriStartWithFile(Uri.parse(fileUri))) {
                    mediaMetadataRetriever2.setDataSource(fileUri.substring(7));
                } else {
                    mediaMetadataRetriever2.setDataSource(context, Uri.parse(fileUri));
                }
                String strExtractMetadata = mediaMetadataRetriever2.extractMetadata(18);
                String strExtractMetadata2 = mediaMetadataRetriever2.extractMetadata(19);
                String strExtractMetadata3 = mediaMetadataRetriever2.extractMetadata(24);
                int i = Integer.parseInt(strExtractMetadata);
                int i2 = Integer.parseInt(strExtractMetadata2);
                int i3 = Integer.parseInt(strExtractMetadata3);
                int iDelivery = delivery(i);
                int iDelivery2 = delivery(i2);
                Size defaultCompressSize = getDefaultCompressSize();
                int height = defaultCompressSize.getHeight();
                int width = defaultCompressSize.getWidth();
                if (iDelivery2 >= iDelivery) {
                    if (iDelivery2 > height || iDelivery > width) {
                        if (iDelivery2 <= height) {
                            iDelivery2 = (((int) ((iDelivery2 / iDelivery) * width)) / 16) * 16;
                            iDelivery = width;
                        } else {
                            iDelivery = (((int) ((iDelivery / iDelivery2) * height)) / 16) * 16;
                            iDelivery2 = height;
                        }
                    }
                } else if (iDelivery > height || iDelivery2 > width) {
                    if (iDelivery <= height) {
                        iDelivery = (((int) ((iDelivery / iDelivery2) * width)) / 16) * 16;
                        iDelivery2 = width;
                    } else {
                        iDelivery2 = (((int) ((iDelivery2 / iDelivery) * height)) / 16) * 16;
                        iDelivery = height;
                    }
                }
                if (i3 == 90 || i3 == 270) {
                    int i4 = iDelivery2;
                    iDelivery2 = iDelivery;
                    iDelivery = i4;
                }
                Size size = new Size(iDelivery, iDelivery2);
                mediaMetadataRetriever2.release();
                return size;
            } catch (Throwable th) {
                th = th;
                mediaMetadataRetriever = mediaMetadataRetriever2;
                if (mediaMetadataRetriever != null) {
                    mediaMetadataRetriever.release();
                }
                throw th;
            }
        } catch (Throwable th2) {
            th = th2;
        }
    }

    protected void compress(final Context context, final String srcPath, final String destPath, final Size size, final Mp4Composer.Listener listener) {
        if (DeviceUtils.isBuildVersionFromAndroidL()) {
            compressExecutor.submit(new Runnable() { // from class: io.rong.imlib.filetransfer.upload.uploader.BaseMediaUploader.2
                @Override // java.lang.Runnable
                public void run() throws Throwable {
                    new Mp4Composer(Uri.parse(srcPath), destPath, context).size(size.getWidth(), size.getHeight()).videoFormatMimeType(VideoFormatMimeType.AVC).listener(listener).startCurrentThread();
                }
            });
        } else {
            compressExecutor.execute(new Runnable() { // from class: io.rong.imlib.filetransfer.upload.uploader.BaseMediaUploader.3
                @Override // java.lang.Runnable
                public void run() {
                    boolean zConvertVideo = new VideoSlimEncoder().convertVideo(srcPath, destPath, size.getWidth(), size.getHeight(), (size.getWidth() / 2) * (size.getHeight() / 2) * 10, new SlimProgressListener() { // from class: io.rong.imlib.filetransfer.upload.uploader.BaseMediaUploader.3.1
                        @Override // io.rong.common.videoslimmer.listner.SlimProgressListener
                        public void onProgress(float percent) {
                            if (listener != null) {
                                listener.onProgress(percent / 100.0f);
                            }
                        }
                    });
                    Mp4Composer.Listener listener2 = listener;
                    if (listener2 == null) {
                        return;
                    }
                    if (zConvertVideo) {
                        listener2.onCompleted();
                    } else {
                        listener2.onFailed(new Exception("compress error"));
                    }
                }
            });
        }
    }

    /* JADX INFO: Access modifiers changed from: private */
    public void upload(final CallDispatcher dispatcher, FileInfo fileInfo) {
        FtConst.MimeType mimeType = FtUtilities.getMimeType(this.message);
        FtConst.MediaType mediaType = FtUtilities.getMediaType(this.message);
        String str = FtUtilities.generateKey(this.mAppKey, this.mCurUserId) + FtUtilities.getSuffixName(fileInfo.getName());
        Uri localPath = ((MediaMessageContent) this.message.getContent()).getLocalPath();
        Message message = this.message;
        this.option = RequestOption.Upload.newBuilder(localPath, str, mimeType, mediaType, message, message.getMessageId(), this.platform.getHost()).requestCallback(null).build();
        Call.create(dispatcher, buildRequest()).enqueue();
    }

    private int delivery(int value) {
        return value % 16 != 0 ? (value / 16) * 16 : value;
    }

    public static Size getDefaultCompressSize() {
        return new Size(RCConfiguration.getInstance().getSightCompressWidth(), RCConfiguration.getInstance().getSightCompressHeight());
    }

    protected String handleURL(String url) {
        if (url.toLowerCase().startsWith(a.s)) {
            return url;
        }
        return (NetUtils.isHttpsEnable() ? "https://" : "http://") + url;
    }

    @Override // io.rong.imlib.filetransfer.RequestCallBack
    public void onError(Request request, int code) {
        MediaUploadEngine.IMediaUploadResultCallback iMediaUploadResultCallback = this.callback;
        if (iMediaUploadResultCallback != null) {
            iMediaUploadResultCallback.onError(code, this.platform.getHost());
        }
    }

    @Override // io.rong.imlib.filetransfer.RequestCallBack
    public void onComplete(final String url) {
        buildDownloadUrl(url, new IGetUrlResultCallback() { // from class: io.rong.imlib.filetransfer.upload.uploader.BaseMediaUploader.4
            @Override // io.rong.imlib.filetransfer.upload.uploader.BaseMediaUploader.IGetUrlResultCallback
            public void onSuccess(String url2) {
                if (BaseMediaUploader.this.callback != null) {
                    BaseMediaUploader.this.callback.onComplete(url2);
                }
            }

            @Override // io.rong.imlib.filetransfer.upload.uploader.BaseMediaUploader.IGetUrlResultCallback
            public void onError(int errorCode) {
                if (BaseMediaUploader.this.callback != null) {
                    BaseMediaUploader.this.callback.onError(errorCode, url);
                }
            }
        });
    }

    @Override // io.rong.imlib.filetransfer.RequestCallBack
    public void onProgress(Request request, int progress) {
        MediaUploadEngine.IMediaUploadResultCallback iMediaUploadResultCallback;
        if (request.isCancel || (iMediaUploadResultCallback = this.callback) == null) {
            return;
        }
        iMediaUploadResultCallback.onProgress(progress);
    }

    @Override // io.rong.imlib.filetransfer.RequestCallBack
    public void onCanceled(String tag) {
        MediaUploadEngine.IMediaUploadResultCallback iMediaUploadResultCallback = this.callback;
        if (iMediaUploadResultCallback != null) {
            iMediaUploadResultCallback.onCanceled(tag, this.platform.getHost());
        }
    }

    protected MediaUploadAuthorInfo getAuth(int fileType, String fileName, String httpMethod, String queryInfo) {
        return getAuth(fileType, fileName, httpMethod, queryInfo, "");
    }

    protected MediaUploadAuthorInfo getAuth(int fileType, String fileName, String httpMethod, String queryInfo, String extra) {
        FwLog.write(4, 0, FwLog.LogTag.L_MEDIA_AUTH_T.getTag(), TtmlNode.ATTR_ID, Long.valueOf(this.uploadId));
        final MediaUploadAuthorInfo[] mediaUploadAuthorInfoArr = {new MediaUploadAuthorInfo()};
        final CountDownLatch countDownLatch = new CountDownLatch(1);
        NativeClient.getInstance().getUploadToken(fileType, fileName, httpMethod, queryInfo, "", extra, (long) Math.ceil(this.fileSize / 1024.0d), new NativeObject.FileTokenListener() { // from class: io.rong.imlib.filetransfer.upload.uploader.BaseMediaUploader.5
            @Override // io.rong.imlib.NativeObject.FileTokenListener
            public void OnError(int errorCode, final String token, final String alternative, final String date, final String path, final String ossToken, final String ossPolicy, final String ossSignature, final String ossBucketName, final String s3Credential, final String s3Algorithm, final String s3Date, final String s3Policy, final String s3Signature, final String s3BucketName, final String stcAuthorization, final String stcContentSha256, final String stcDate, final String stcBucketName, final String minioAuthorization, final String minioContentSha256, final String minioDate, final String minioBucketName, String downloadAuthInfo, String ossConfig) {
                if (errorCode == 0) {
                    mediaUploadAuthorInfoArr[0].setCode(errorCode);
                    mediaUploadAuthorInfoArr[0].setToken(token);
                    mediaUploadAuthorInfoArr[0].setAlternative(alternative);
                    mediaUploadAuthorInfoArr[0].setPath(path);
                    mediaUploadAuthorInfoArr[0].setDate(date);
                    mediaUploadAuthorInfoArr[0].setOssAccessKeyId(ossToken);
                    mediaUploadAuthorInfoArr[0].setOssPolicy(ossPolicy);
                    mediaUploadAuthorInfoArr[0].setOssSignature(ossSignature);
                    mediaUploadAuthorInfoArr[0].setBucketName(ossBucketName);
                    mediaUploadAuthorInfoArr[0].setS3Credential(s3Credential);
                    mediaUploadAuthorInfoArr[0].setS3Algorithm(s3Algorithm);
                    mediaUploadAuthorInfoArr[0].setS3Policy(s3Policy);
                    mediaUploadAuthorInfoArr[0].setS3Date(s3Date);
                    mediaUploadAuthorInfoArr[0].setS3Signature(s3Signature);
                    mediaUploadAuthorInfoArr[0].setS3BucketName(s3BucketName);
                    mediaUploadAuthorInfoArr[0].setStcAuthorization(stcAuthorization);
                    mediaUploadAuthorInfoArr[0].setStcContentSha256(stcContentSha256);
                    mediaUploadAuthorInfoArr[0].setStcDate(stcDate);
                    mediaUploadAuthorInfoArr[0].setStcBucketName(stcBucketName);
                    mediaUploadAuthorInfoArr[0].setMinioAuthorization(minioAuthorization);
                    mediaUploadAuthorInfoArr[0].setMinioContentSha256(minioContentSha256);
                    mediaUploadAuthorInfoArr[0].setMinioDate(minioDate);
                    mediaUploadAuthorInfoArr[0].setMinioBucketName(minioBucketName);
                    mediaUploadAuthorInfoArr[0].setDownloadAuthInfo(downloadAuthInfo);
                } else {
                    mediaUploadAuthorInfoArr[0].setCode(errorCode);
                }
                countDownLatch.countDown();
            }
        });
        try {
            if (countDownLatch.await(10L, TimeUnit.SECONDS)) {
                FwLog.write(4, 0, FwLog.LogTag.L_MEDIA_AUTH_R.getTag(), "id|code", Long.valueOf(this.uploadId), Integer.valueOf(mediaUploadAuthorInfoArr[0].getCode()));
                return mediaUploadAuthorInfoArr[0];
            }
            mediaUploadAuthorInfoArr[0].setCode(IRongCoreEnum.CoreErrorCode.RC_NET_UNAVAILABLE.getValue());
            FwLog.write(4, 0, FwLog.LogTag.L_MEDIA_AUTH_R.getTag(), "id|code", Long.valueOf(this.uploadId), Integer.valueOf(mediaUploadAuthorInfoArr[0].getCode()));
            return mediaUploadAuthorInfoArr[0];
        } catch (InterruptedException unused) {
            mediaUploadAuthorInfoArr[0].setCode(IRongCoreEnum.CoreErrorCode.RC_NET_UNAVAILABLE.getValue());
            FwLog.write(4, 0, FwLog.LogTag.L_MEDIA_AUTH_R.getTag(), "id|code", Long.valueOf(this.uploadId), Integer.valueOf(mediaUploadAuthorInfoArr[0].getCode()));
            Thread.currentThread().interrupt();
            return mediaUploadAuthorInfoArr[0];
        }
    }

    protected void getDownloadUrl(int fileType, String mimeKey, String fileName, NativeObject.TokenListener callback, int serverType) {
        getDownloadUrl(fileType, mimeKey, fileName, serverType, "", callback);
    }

    protected void getDownloadUrl(int fileType, String mimeKey, String fileName, int serverType, String extra, NativeObject.TokenListener callback) {
        NativeClient.getInstance().getDownloadUrl(fileType, mimeKey, fileName, serverType, extra, (long) Math.ceil(this.fileSize / 1024.0d), callback);
    }

    protected String getDownloadExtra() throws JSONException {
        if (!RongCoreClientImpl.isPrivateSDK()) {
            return "";
        }
        if (!(this instanceof MinioMediaUploader) && !(this instanceof MinioVideoMediaUploader) && !(this instanceof MinioSliceMediaUploader)) {
            return "";
        }
        JSONObject jSONObject = new JSONObject();
        String serverIp = this.option.getServerIp();
        if (!serverIp.toLowerCase().startsWith(a.s)) {
            serverIp = "https://" + serverIp;
        }
        try {
            jSONObject.put("url", serverIp);
            return jSONObject.toString();
        } catch (JSONException e) {
            RLog.e(TAG, "getExtra", e);
            return "";
        }
    }

    public void setFileSize(long fileSize) {
        this.fileSize = fileSize;
    }

    protected String getAuthExtra() throws JSONException {
        if (!RongCoreClientImpl.isPrivateSDK()) {
            return "";
        }
        if (!(this instanceof MinioMediaUploader) && !(this instanceof MinioVideoMediaUploader) && !(this instanceof MinioSliceMediaUploader)) {
            return "";
        }
        JSONObject jSONObject = new JSONObject();
        try {
            jSONObject.put("uploadDomain", this.option.getServerIp());
            return jSONObject.toString();
        } catch (JSONException e) {
            RLog.e(TAG, "getExtra", e);
            return "";
        }
    }

    public static class Factory {
        public static final int MULTI_UPLOAD_LIMIT = 10485760;

        private Factory() {
        }

        public static BaseMediaUploader create(long uploadId, FilePlatformInfo platform, NativeObject nativeObj, Message message, String appKey, String curUserId) {
            BaseMediaUploader qiniuMediaUploader;
            switch (AnonymousClass6.$SwitchMap$io$rong$imlib$filetransfer$FtConst$ServiceType[platform.getType().ordinal()]) {
                case 1:
                    qiniuMediaUploader = new QiniuMediaUploader(platform, nativeObj, message);
                    break;
                case 2:
                    qiniuMediaUploader = new BDMediaUploader(platform, nativeObj, message);
                    break;
                case 3:
                    qiniuMediaUploader = new AliMediaUploader(platform, nativeObj, message);
                    break;
                case 4:
                    if ((message.getContent() instanceof MediaMessageContent ? FileUtils.getFileLengthWithUri(NativeClient.getApplicationContext(), ((MediaMessageContent) message.getContent()).getLocalPath()) : 0L) <= CacheDataSink.DEFAULT_FRAGMENT_SIZE) {
                        qiniuMediaUploader = new PrivateMediaUploader(platform, nativeObj, message);
                        break;
                    } else {
                        qiniuMediaUploader = new PrivateSliceMediaUploader(platform, nativeObj, message);
                        break;
                    }
                case 5:
                    qiniuMediaUploader = new AwsS3MediaUploader(platform, nativeObj, message);
                    break;
                case 6:
                    if (BaseMediaUploader.needVideoCompress(message) && DeviceUtils.isBuildVersionFromAndroidL()) {
                        qiniuMediaUploader = new StcS3VideoMediaUploader(platform, nativeObj, message);
                        break;
                    } else if (BaseMediaUploader.needMultiUpload(message)) {
                        qiniuMediaUploader = new StcS3SliceMediaUploader(platform, nativeObj, message);
                        break;
                    } else {
                        qiniuMediaUploader = new StcS3MediaUploader(platform, nativeObj, message);
                        break;
                    }
                case 7:
                    if (BaseMediaUploader.needVideoCompress(message) && DeviceUtils.isBuildVersionFromAndroidL()) {
                        qiniuMediaUploader = new MinioVideoMediaUploader(platform, nativeObj, message);
                        break;
                    } else if (BaseMediaUploader.needMultiUpload(message)) {
                        qiniuMediaUploader = new MinioSliceMediaUploader(platform, nativeObj, message);
                        break;
                    } else {
                        qiniuMediaUploader = new MinioMediaUploader(platform, nativeObj, message);
                        break;
                    }
                    break;
                default:
                    qiniuMediaUploader = null;
                    break;
            }
            if (qiniuMediaUploader != null) {
                qiniuMediaUploader.uploadId = uploadId;
                qiniuMediaUploader.mAppKey = appKey;
                qiniuMediaUploader.mCurUserId = curUserId;
            }
            return qiniuMediaUploader;
        }
    }

    /* renamed from: io.rong.imlib.filetransfer.upload.uploader.BaseMediaUploader$6, reason: invalid class name */
    static /* synthetic */ class AnonymousClass6 {
        static final /* synthetic */ int[] $SwitchMap$io$rong$imlib$filetransfer$FtConst$ServiceType;

        static {
            int[] iArr = new int[FtConst.ServiceType.values().length];
            $SwitchMap$io$rong$imlib$filetransfer$FtConst$ServiceType = iArr;
            try {
                iArr[FtConst.ServiceType.QI_NIU.ordinal()] = 1;
            } catch (NoSuchFieldError unused) {
            }
            try {
                $SwitchMap$io$rong$imlib$filetransfer$FtConst$ServiceType[FtConst.ServiceType.BAI_DU.ordinal()] = 2;
            } catch (NoSuchFieldError unused2) {
            }
            try {
                $SwitchMap$io$rong$imlib$filetransfer$FtConst$ServiceType[FtConst.ServiceType.ALI_OSS.ordinal()] = 3;
            } catch (NoSuchFieldError unused3) {
            }
            try {
                $SwitchMap$io$rong$imlib$filetransfer$FtConst$ServiceType[FtConst.ServiceType.PRIVATE_CLOUD.ordinal()] = 4;
            } catch (NoSuchFieldError unused4) {
            }
            try {
                $SwitchMap$io$rong$imlib$filetransfer$FtConst$ServiceType[FtConst.ServiceType.AWS_S3.ordinal()] = 5;
            } catch (NoSuchFieldError unused5) {
            }
            try {
                $SwitchMap$io$rong$imlib$filetransfer$FtConst$ServiceType[FtConst.ServiceType.STC.ordinal()] = 6;
            } catch (NoSuchFieldError unused6) {
            }
            try {
                $SwitchMap$io$rong$imlib$filetransfer$FtConst$ServiceType[FtConst.ServiceType.MINIO.ordinal()] = 7;
            } catch (NoSuchFieldError unused7) {
            }
        }
    }

    public void cancel() {
        this.isCancel = true;
    }
}
