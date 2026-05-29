package io.rong.imlib.filetransfer.upload;

import android.net.Uri;
import android.os.SystemClock;
import android.text.TextUtils;
import androidx.media3.extractor.text.ttml.TtmlNode;
import com.alipay.sdk.m.u0.b;
import com.google.gson.JsonElement;
import com.google.gson.JsonParser;
import com.tencent.mm.opensdk.constants.ConstantsAPI;
import io.rong.common.FileInfo;
import io.rong.common.FileUtils;
import io.rong.common.fwlog.FwLog;
import io.rong.common.rlog.RLog;
import io.rong.imlib.IRongCoreEnum;
import io.rong.imlib.NativeClient;
import io.rong.imlib.NativeObject;
import io.rong.imlib.filetransfer.CancelCallback;
import io.rong.imlib.filetransfer.FtConst;
import io.rong.imlib.filetransfer.FtUtilities;
import io.rong.imlib.filetransfer.download.MediaDownloadEngine;
import io.rong.imlib.filetransfer.upload.uploader.BaseMediaUploader;
import io.rong.imlib.model.Message;
import io.rong.imlib.navigation.NavigationCacheHelper;
import io.rong.imlib.navigation.NavigationClient;
import java.util.ArrayList;
import java.util.Collections;
import java.util.Hashtable;
import java.util.Iterator;
import java.util.List;

/* loaded from: classes2.dex */
public class MediaUploadEngine extends AbstractMediaFileService {
    private static final String KEYS = "type|media_type|user_stop|size|fileUri|duration|code";
    private static final String TAG = "MediaUploadEngine";
    private static final String TYPE = "upload";
    private final Hashtable<Integer, Integer> cacheProgress;
    private Hashtable<String, BaseMediaUploader> taskMap;

    public interface IMediaUploadResultCallback {
        void onCanceled(String tag, String url);

        void onComplete(String url);

        void onError(int code, String url);

        void onProgress(int progress);
    }

    private MediaUploadEngine() {
        this.cacheProgress = new Hashtable<>(10);
        this.taskMap = new Hashtable<>();
    }

    public static MediaUploadEngine getInstance() {
        return SingletonHolder.INSTANCE;
    }

    private static class SingletonHolder {
        private static final MediaUploadEngine INSTANCE = new MediaUploadEngine();

        private SingletonHolder() {
        }
    }

    public void uploadMedia(final NativeObject nativeObj, final Message message, Uri fileUri, final String enterServer, final String appKey, final String curUserId, final NativeClient.IResultProgressCallback<String> callback) {
        final FileInfo fileInfoByUri = FileUtils.getFileInfoByUri(NativeClient.getApplicationContext(), fileUri);
        if (fileInfoByUri == null) {
            RLog.e(TAG, "Uri error path is " + fileUri.toString());
            callback.onError(IRongCoreEnum.CoreErrorCode.RC_MEDIA_EXCEPTION.getValue());
            return;
        }
        if (fileInfoByUri.getSize() <= 0) {
            RLog.e(TAG, "file is not exists or length is 0");
            callback.onError(IRongCoreEnum.CoreErrorCode.RC_MEDIA_EXCEPTION.getValue());
        } else {
            if (!nativeObj.isSoLoadFinished()) {
                RLog.e(TAG, "Not call init, or so file load failed.");
                if (callback != null) {
                    callback.onError(IRongCoreEnum.CoreErrorCode.BIZ_ERROR_CLIENT_NOT_INIT.getValue());
                    return;
                }
                return;
            }
            NativeClient.getInstance().getUploadToken(FtUtilities.getMediaType(message).getValue(), fileInfoByUri.getName(), "", "", "", "", (long) Math.ceil(fileInfoByUri.getSize() / 1024.0d), new NativeObject.FileTokenListener() { // from class: io.rong.imlib.filetransfer.upload.MediaUploadEngine.1
                @Override // io.rong.imlib.NativeObject.FileTokenListener
                public void OnError(int errorCode, String token, String alternative, String date, String path, String ossToken, String ossPolicy, String ossSignature, String ossBucketName, String s3Credential, String s3Algorithm, String s3Date, String s3Policy, String s3Signature, String s3BucketName, String stcAuthorization, String stcContentSha256, String stcDate, String stcBucketName, String minioAuthorization, String minioContentSha256, String minioDate, String minioBucketName, String downloadAuthInfo, String ossConfig) {
                    List listBuildUploaderListSorted = MediaUploadEngine.this.buildUploaderListSorted(ossConfig, nativeObj, message, appKey, curUserId, fileInfoByUri.getSize());
                    if (listBuildUploaderListSorted.isEmpty()) {
                        listBuildUploaderListSorted = MediaUploadEngine.this.buildUploaderListSorted(nativeObj, enterServer, message, appKey, curUserId, fileInfoByUri.getSize());
                    }
                    if (!listBuildUploaderListSorted.isEmpty()) {
                        MediaUploadEngine.this.doUpload(listBuildUploaderListSorted, fileInfoByUri, message, callback);
                    } else {
                        callback.onError(IRongCoreEnum.CoreErrorCode.RC_FILE_UPLOAD_FAILED.code);
                    }
                }
            });
        }
    }

    /* JADX INFO: Access modifiers changed from: private */
    public void doUpload(final List<BaseMediaUploader> sortedUploaderList, final FileInfo fileInfo, final Message message, final NativeClient.IResultProgressCallback<String> callback) {
        if (sortedUploaderList == null || sortedUploaderList.isEmpty()) {
            return;
        }
        BaseMediaUploader baseMediaUploaderRemove = sortedUploaderList.remove(0);
        this.taskMap.put(String.valueOf(message.getMessageId()), baseMediaUploaderRemove);
        final long jElapsedRealtime = SystemClock.elapsedRealtime();
        baseMediaUploaderRemove.run(dispatcher(), fileInfo, new IMediaUploadResultCallback() { // from class: io.rong.imlib.filetransfer.upload.MediaUploadEngine.2
            @Override // io.rong.imlib.filetransfer.upload.MediaUploadEngine.IMediaUploadResultCallback
            public void onError(int code, String url) {
                if (code != IRongCoreEnum.CoreErrorCode.RC_VIDEO_COMPRESS_FAILED.code && code != IRongCoreEnum.CoreErrorCode.RC_MESSAGE_NULL_EXCEPTION.code && code != IRongCoreEnum.CoreErrorCode.RC_MEDIA_FILE_FORMAT_NOT_SUPPORTED.code && code != IRongCoreEnum.CoreErrorCode.RC_REQUEST_INTERCEPTOR_NULL_EXCEPTION.code && code != IRongCoreEnum.CoreErrorCode.RC_FILE_SIZE_EXCEED_LIMIT.code && code != IRongCoreEnum.CoreErrorCode.INVALID_PARAMETER_SIZE_NOT_FOUND.code && !sortedUploaderList.isEmpty()) {
                    MediaUploadEngine.this.doUpload(sortedUploaderList, fileInfo, message, callback);
                    return;
                }
                FwLog.write(2, 0, FwLog.LogTag.L_MEDIA_S.getTag(), MediaUploadEngine.KEYS, "upload", FtUtilities.getMediaType(message), false, Long.valueOf(fileInfo.getSize() / ConstantsAPI.AppSupportContentFlag.MMAPP_SUPPORT_XLS), url, Long.valueOf(SystemClock.elapsedRealtime() - jElapsedRealtime), Integer.valueOf(code));
                NativeClient.IResultProgressCallback iResultProgressCallback = callback;
                if (code != IRongCoreEnum.CoreErrorCode.RC_VIDEO_COMPRESS_FAILED.code && code != IRongCoreEnum.CoreErrorCode.RC_MESSAGE_NULL_EXCEPTION.code && code != IRongCoreEnum.CoreErrorCode.RC_MEDIA_FILE_FORMAT_NOT_SUPPORTED.code && code != IRongCoreEnum.CoreErrorCode.RC_REQUEST_INTERCEPTOR_NULL_EXCEPTION.code && code != IRongCoreEnum.CoreErrorCode.RC_FILE_SIZE_EXCEED_LIMIT.code && code != IRongCoreEnum.CoreErrorCode.INVALID_PARAMETER_SIZE_NOT_FOUND.code) {
                    code = IRongCoreEnum.CoreErrorCode.RC_FILE_UPLOAD_FAILED.code;
                }
                iResultProgressCallback.onError(code);
                MediaUploadEngine.this.cacheProgress.remove(Integer.valueOf(message.getMessageId()));
            }

            @Override // io.rong.imlib.filetransfer.upload.MediaUploadEngine.IMediaUploadResultCallback
            public void onComplete(String url) {
                MediaUploadEngine.this.taskMap.remove(String.valueOf(message.getMessageId()));
                MediaUploadEngine.this.cacheProgress.remove(Integer.valueOf(message.getMessageId()));
                callback.onSuccess(url);
                FwLog.write(5, 0, FwLog.LogTag.L_MEDIA_S.getTag(), MediaUploadEngine.KEYS, "upload", FtUtilities.getMediaType(message), false, Long.valueOf(fileInfo.getSize() / ConstantsAPI.AppSupportContentFlag.MMAPP_SUPPORT_XLS), url, Long.valueOf(SystemClock.elapsedRealtime() - jElapsedRealtime), 0);
            }

            @Override // io.rong.imlib.filetransfer.upload.MediaUploadEngine.IMediaUploadResultCallback
            public void onProgress(int progress) {
                if (progress >= 100) {
                    progress = 99;
                }
                Integer num = (Integer) MediaUploadEngine.this.cacheProgress.get(Integer.valueOf(message.getMessageId()));
                if (num == null || num.intValue() < progress) {
                    callback.onProgress(progress);
                    MediaUploadEngine.this.cacheProgress.put(Integer.valueOf(message.getMessageId()), Integer.valueOf(progress));
                }
            }

            @Override // io.rong.imlib.filetransfer.upload.MediaUploadEngine.IMediaUploadResultCallback
            public void onCanceled(String tag, String url) {
                FwLog.write(5, 0, FwLog.LogTag.L_MEDIA_S.getTag(), MediaUploadEngine.KEYS, "upload", FtUtilities.getMediaType(message), true, Long.valueOf(fileInfo.getSize() / ConstantsAPI.AppSupportContentFlag.MMAPP_SUPPORT_XLS), url, Long.valueOf(jElapsedRealtime - SystemClock.elapsedRealtime()), 0);
                callback.onCanceled(message.getMessageId());
                MediaUploadEngine.this.cacheProgress.remove(Integer.valueOf(message.getMessageId()));
            }
        });
    }

    /* JADX INFO: Access modifiers changed from: private */
    public List<BaseMediaUploader> buildUploaderListSorted(String ossConfig, NativeObject nativeObj, Message message, String appKey, String curUserId, long fileSize) {
        List<FilePlatformInfo> ossConfig2 = getOssConfig(ossConfig);
        ArrayList arrayList = new ArrayList();
        long jCurrentTimeMillis = System.currentTimeMillis();
        Iterator<FilePlatformInfo> it = ossConfig2.iterator();
        while (it.hasNext()) {
            BaseMediaUploader baseMediaUploaderCreate = BaseMediaUploader.Factory.create(jCurrentTimeMillis, it.next(), nativeObj, message, appKey, curUserId);
            if (baseMediaUploaderCreate != null) {
                baseMediaUploaderCreate.setFileSize(fileSize);
                arrayList.add(baseMediaUploaderCreate);
            }
        }
        return arrayList;
    }

    /* JADX INFO: Access modifiers changed from: private */
    public List<BaseMediaUploader> buildUploaderListSorted(NativeObject nativeObj, String enterServer, Message message, String appKey, String curUserId, long fileSize) {
        List<FilePlatformInfo> arrayList = new ArrayList<>();
        if (NavigationCacheHelper.getPrivateCloudConfig(NativeClient.getApplicationContext()) && !TextUtils.isEmpty(enterServer)) {
            arrayList.add(new FilePlatformInfo(enterServer, "0", FtConst.ServiceType.PRIVATE_CLOUD));
        } else {
            arrayList = NavigationClient.getInstance().getMediaServerConfigs(NativeClient.getApplicationContext());
        }
        if (arrayList == null || arrayList.isEmpty()) {
            return Collections.emptyList();
        }
        long jCurrentTimeMillis = System.currentTimeMillis();
        ArrayList arrayList2 = new ArrayList();
        Iterator<FilePlatformInfo> it = arrayList.iterator();
        while (it.hasNext()) {
            BaseMediaUploader baseMediaUploaderCreate = BaseMediaUploader.Factory.create(jCurrentTimeMillis, it.next(), nativeObj, message, appKey, curUserId);
            if (baseMediaUploaderCreate != null) {
                baseMediaUploaderCreate.setFileSize(fileSize);
                arrayList2.add(baseMediaUploaderCreate);
            }
        }
        return arrayList2;
    }

    @Override // io.rong.imlib.filetransfer.upload.AbstractMediaFileService
    public void cancel(String id, CancelCallback callback) {
        if (this.taskMap.containsKey(id)) {
            this.taskMap.get(id).cancel();
            this.taskMap.remove(id);
            callback.onCanceled(id);
        }
        super.cancel(id, (CancelCallback) null);
    }

    public MediaDownloadEngine.HttpDownloadInterceptor getInterceptor() {
        return MediaDownloadEngine.getInstance().getInterceptor();
    }

    private static List<FilePlatformInfo> getOssConfig(String ossConfig) {
        ArrayList arrayList = new ArrayList();
        if (TextUtils.isEmpty(ossConfig)) {
            RLog.i(TAG, "getMediaServerConfig: mediaServerConfigJson is empty.");
            return arrayList;
        }
        try {
            Iterator<JsonElement> it = JsonParser.parseString(ossConfig).getAsJsonArray().iterator();
            while (it.hasNext()) {
                JsonElement next = it.next();
                String asString = "";
                FtConst.ServiceType serviceTypeReverse = null;
                String asString2 = null;
                for (String str : next.getAsJsonObject().keySet()) {
                    if (TextUtils.equals(str, FtConst.ServiceType.QI_NIU.getName())) {
                        serviceTypeReverse = FtConst.ServiceType.reverse(str);
                        asString2 = next.getAsJsonObject().get(str).getAsString();
                    } else if (TextUtils.equals(str, FtConst.ServiceType.BAI_DU.getName())) {
                        serviceTypeReverse = FtConst.ServiceType.reverse(str);
                        asString2 = next.getAsJsonObject().get(str).getAsString();
                    } else if (TextUtils.equals(str, FtConst.ServiceType.ALI_OSS.getName())) {
                        serviceTypeReverse = FtConst.ServiceType.reverse(str);
                        asString2 = next.getAsJsonObject().get(str).getAsString();
                    } else if (TextUtils.equals(str, FtConst.ServiceType.AWS_S3.getName())) {
                        serviceTypeReverse = FtConst.ServiceType.reverse(str);
                        asString2 = next.getAsJsonObject().get(str).getAsString();
                    } else if (TextUtils.equals(str, FtConst.ServiceType.STC.getName())) {
                        serviceTypeReverse = FtConst.ServiceType.reverse(str);
                        asString2 = next.getAsJsonObject().get(str).getAsString();
                    } else if (TextUtils.equals(str, FtConst.ServiceType.MINIO.getName())) {
                        serviceTypeReverse = FtConst.ServiceType.reverse(str);
                        asString2 = next.getAsJsonObject().get(str).getAsString();
                    } else if (TextUtils.equals(str, TtmlNode.TAG_P)) {
                        asString = next.getAsJsonObject().get(str).getAsString();
                    }
                }
                if (serviceTypeReverse != null) {
                    arrayList.add(new FilePlatformInfo(asString2, asString, serviceTypeReverse));
                }
            }
            Collections.sort(arrayList);
        } catch (Exception unused) {
            FwLog.write(3, 0, "L-check_ossconfig_data-S", b.d, ossConfig);
            arrayList.clear();
        }
        return arrayList;
    }
}
