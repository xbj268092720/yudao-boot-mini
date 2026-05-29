package io.rong.imlib.filetransfer.download;

import android.text.TextUtils;
import com.alipay.blueshield.ITrustedSignatureModule;
import io.rong.common.FileUtils;
import io.rong.common.fwlog.FwLog;
import io.rong.common.rlog.RLog;
import io.rong.common.utils.function.Action1;
import io.rong.imlib.IRongCoreEnum;
import io.rong.imlib.NativeClient;
import io.rong.imlib.NativeObject;
import io.rong.imlib.RCConfiguration;
import io.rong.imlib.RongCoreClientImpl;
import io.rong.imlib.common.NetUtils;
import io.rong.imlib.filetransfer.FtConst;
import io.rong.imlib.filetransfer.Request;
import io.rong.imlib.filetransfer.exception.RCHttpException;
import io.rong.imlib.filetransfer.exception.RongException;
import io.rong.imlib.filetransfer.upload.MediaUploadAuthorInfo;
import io.rong.imlib.model.DownloadInfo;
import io.rong.imlib.navigation.NavigationClient;
import io.rong.imlib.thread.IAction;
import io.rong.imlib.thread.WorkThreadPool;
import java.io.File;
import java.io.FileInputStream;
import java.io.FileOutputStream;
import java.io.IOException;
import java.net.HttpURLConnection;
import java.net.ProtocolException;
import java.nio.channels.FileChannel;
import java.util.Collections;
import java.util.Comparator;
import java.util.HashMap;
import java.util.Iterator;
import java.util.Map;
import java.util.concurrent.CountDownLatch;
import java.util.concurrent.TimeUnit;
import org.json.JSONArray;
import org.json.JSONException;
import org.json.JSONObject;

/* loaded from: classes2.dex */
public class MediaDownloadEngine extends BaseMediaEngine {
    private static final String END_RANGE = "endRange";
    private static final String FILE_PATH = "filePath";
    private static final String INFO_PATH = "infoPath";
    private static final String IS_DOWN_LOADING = "isDownLoading";
    private static final String LENGTH = "length";
    private static final String MAX_LENGTH = "maxLength";
    private static final String PART_NUMBER = "partNumber";
    private static final String PROPORTION = "proportion";
    private static final int SLICE_COUNT = 4;
    private static final String SLICE_INFO_PATH_LIST = "sliceInfoPathList";
    private static final String SLICE_PATH = "slicePath";
    private static final String START_RANGE = "startRange";
    private static final String TAG = "MediaDownloadEngine";
    private static final String TASK_TAG = "tag";
    private static final int TIMEOUT = 5000;
    private static final String URL = "url";
    private HttpDownloadInterceptor interceptor;

    public interface DownloadEngineCallback {
        void onCanceled(String tag);

        void onComplete(String savePath);

        void onError(int errorCode);

        void onProgress(int progress);
    }

    private MediaDownloadEngine() {
        this.interceptor = new HttpDownloadInterceptor() { // from class: io.rong.imlib.filetransfer.download.MediaDownloadEngine.1
        };
    }

    public static MediaDownloadEngine getInstance() {
        return SingletonHolder.INSTANCE;
    }

    public static DownloadInfo getFileInfoFromJson(String jsonString) throws JSONException {
        try {
            DownloadInfo downloadInfo = new DownloadInfo();
            JSONObject jSONObject = new JSONObject(jsonString);
            downloadInfo.setFilePath(jSONObject.getString(FILE_PATH));
            downloadInfo.setInfoPath(jSONObject.getString(INFO_PATH));
            downloadInfo.setUrl(jSONObject.getString("url"));
            downloadInfo.setLength(jSONObject.getLong("length"));
            downloadInfo.setTag(jSONObject.getString(TASK_TAG));
            downloadInfo.setDownLoading(jSONObject.getBoolean(IS_DOWN_LOADING));
            JSONArray jSONArray = jSONObject.getJSONArray(SLICE_INFO_PATH_LIST);
            for (int i = 0; i < jSONArray.length(); i++) {
                String string = jSONArray.getString(i);
                DownloadInfo.SliceInfo sliceInfoFromJson = getSliceInfoFromJson(FileUtils.getStringFromFile(string));
                sliceInfoFromJson.setTag(downloadInfo.getTag());
                sliceInfoFromJson.setUrl(downloadInfo.getUrl());
                downloadInfo.addSliceInfo(sliceInfoFromJson);
                downloadInfo.addSliceInfoPath(string);
            }
            return downloadInfo;
        } catch (JSONException e) {
            RLog.e(TAG, "getFileInfoFromJson", e);
            return null;
        }
    }

    public static String getFileInfoToJson(DownloadInfo info) throws JSONException {
        JSONObject jSONObject = new JSONObject();
        try {
            jSONObject.put(FILE_PATH, info.getFilePath());
            jSONObject.put(TASK_TAG, info.getTag());
            jSONObject.put(INFO_PATH, info.getInfoPath());
            jSONObject.put("url", info.getUrl());
            jSONObject.put("length", info.getLength());
            jSONObject.put(IS_DOWN_LOADING, info.isDownLoading());
            JSONArray jSONArray = new JSONArray();
            Iterator<String> it = info.getSliceInfoPathList().iterator();
            while (it.hasNext()) {
                jSONArray.put(it.next());
            }
            jSONObject.put(SLICE_INFO_PATH_LIST, jSONArray);
        } catch (JSONException e) {
            RLog.e(TAG, "getSaveJsonString", e);
        }
        return jSONObject.toString();
    }

    public static DownloadInfo.SliceInfo getSliceInfoFromJson(String json) throws JSONException {
        DownloadInfo.SliceInfo sliceInfo = new DownloadInfo.SliceInfo();
        JSONObject jSONObject = new JSONObject(json);
        sliceInfo.setPartNumber(jSONObject.getInt("partNumber"));
        sliceInfo.setInfoPath(jSONObject.getString(INFO_PATH));
        sliceInfo.setSlicePath(jSONObject.getString(SLICE_PATH));
        sliceInfo.setStartRange(jSONObject.getLong(START_RANGE));
        sliceInfo.setEndRange(jSONObject.getLong(END_RANGE));
        sliceInfo.setMaxLength(jSONObject.getLong(MAX_LENGTH));
        sliceInfo.setProportion(jSONObject.getInt(PROPORTION));
        sliceInfo.setCurrentLength(new File(sliceInfo.getSlicePath()).length());
        return sliceInfo;
    }

    public static String getSliceInfoToJson(DownloadInfo.SliceInfo info) throws JSONException {
        JSONObject jSONObject = new JSONObject();
        try {
            jSONObject.put("partNumber", info.getPartNumber());
            jSONObject.put(INFO_PATH, info.getInfoPath());
            jSONObject.put(SLICE_PATH, info.getSlicePath());
            jSONObject.put(MAX_LENGTH, info.getMaxLength());
            jSONObject.put(START_RANGE, info.getStartRange());
            jSONObject.put(END_RANGE, info.getEndRange());
            jSONObject.put(MAX_LENGTH, info.getMaxLength());
            jSONObject.put(PROPORTION, info.getProportion());
        } catch (JSONException e) {
            RLog.e(TAG, "getSaveJsonString", e);
        }
        return jSONObject.toString();
    }

    public void download(final String tag, final String downloadUrl, final String savePath, final DownloadEngineCallback callback) {
        if (existsTask(tag)) {
            return;
        }
        addTag(tag);
        final HashMap map = new HashMap();
        String fileNameWithPath = FileUtils.getFileNameWithPath(savePath);
        if (RongCoreClientImpl.isPrivateSDK()) {
            MediaUploadAuthorInfo auth = getAuth(fileNameWithPath, downloadUrl, NavigationClient.getInstance().getEnv());
            if (auth == null) {
                FwLog.info(FwLog.LogTag.L_MEDIA_S, FwLog.param("url", downloadUrl).add("error", "download auth timeout"));
            } else {
                String token = auth.getToken();
                if (!TextUtils.isEmpty(token)) {
                    map.put("authorization", token);
                } else if (auth.getDownloadAuthInfo() != null && auth.getDownloadAuthInfo().getType() == 1) {
                    downloadUrl = auth.getDownloadAuthInfo().getUrl();
                }
            }
        }
        final Thread threadCurrentThread = Thread.currentThread();
        final String str = downloadUrl;
        checkSupportResumeTransfer(downloadUrl, map, new Action1<Boolean>() { // from class: io.rong.imlib.filetransfer.download.MediaDownloadEngine.2
            @Override // io.rong.common.utils.function.Action1
            public void call(final Boolean support) throws ProtocolException {
                if (support == null) {
                    callback.onError(IRongCoreEnum.CoreErrorCode.RC_REQUEST_INTERCEPTOR_NULL_EXCEPTION.getValue());
                } else if (Thread.currentThread().equals(threadCurrentThread)) {
                    MediaDownloadEngine.this.downloadInner(support, str, tag, savePath, map, callback);
                } else {
                    WorkThreadPool.getInstance().execute(new IAction() { // from class: io.rong.imlib.filetransfer.download.MediaDownloadEngine.2.1
                        @Override // io.rong.imlib.thread.IAction
                        public void action() throws ProtocolException {
                            MediaDownloadEngine.this.downloadInner(support, str, tag, savePath, map, callback);
                        }
                    });
                }
            }
        });
    }

    /* JADX INFO: Access modifiers changed from: private */
    public void downloadInner(final Boolean support, final String finalUrl, final String tag, final String savePath, final Map<String, String> header, final DownloadEngineCallback callback) throws ProtocolException {
        if (existsTask(tag)) {
            final Thread threadCurrentThread = Thread.currentThread();
            getMediaLength(finalUrl, header, new Action1<Long>() { // from class: io.rong.imlib.filetransfer.download.MediaDownloadEngine.3
                @Override // io.rong.common.utils.function.Action1
                public void call(final Long mediaLength) throws Throwable {
                    if (mediaLength == null) {
                        callback.onError(IRongCoreEnum.CoreErrorCode.RC_REQUEST_INTERCEPTOR_NULL_EXCEPTION.getValue());
                    } else if (Thread.currentThread().equals(threadCurrentThread)) {
                        MediaDownloadEngine.this.downloadRequest(mediaLength, support, tag, savePath, finalUrl, header, callback);
                    } else {
                        MediaDownloadEngine.getInstance().execute(new Runnable() { // from class: io.rong.imlib.filetransfer.download.MediaDownloadEngine.3.1
                            @Override // java.lang.Runnable
                            public void run() throws Throwable {
                                MediaDownloadEngine.this.downloadRequest(mediaLength, support, tag, savePath, finalUrl, header, callback);
                            }
                        });
                    }
                }
            });
        }
    }

    /* JADX INFO: Access modifiers changed from: private */
    public void downloadRequest(Long mediaLength, Boolean support, String tag, String savePath, String finalUrl, Map<String, String> header, DownloadEngineCallback callback) throws Throwable {
        if (existsTask(tag)) {
            if (!support.booleanValue() || mediaLength.longValue() <= 0) {
                TotalDownloadInfo totalDownloadInfo = new TotalDownloadInfo(tag, savePath, finalUrl, mediaLength.longValue(), header);
                this.taskDispatcher.enqueue(new TotalDownloadRequest(totalDownloadInfo, new TotalCallback(callback, totalDownloadInfo, this.interceptor)));
                return;
            }
            DownloadInfo fileInfo = getFileInfo(tag, FileUtils.getTempFilePath(this.mContext, tag), mediaLength.longValue(), savePath, finalUrl, getDownloadEachSliceLength());
            for (DownloadInfo.SliceInfo sliceInfo : fileInfo.getSliceInfoList()) {
                if (!sliceInfo.isFinish()) {
                    sliceInfo.setHeader(header);
                    this.taskDispatcher.enqueue(new SliceDownloadRequest(fileInfo, sliceInfo, new SliceCallback(callback, fileInfo, sliceInfo, this.interceptor)));
                }
            }
        }
    }

    public void checkSupportResumeTransfer(String url, Map<String, String> header, final Action1<Boolean> callback) throws ProtocolException {
        HttpURLConnection httpURLConnectionCreateURLConnection;
        HttpURLConnection httpURLConnection = null;
        try {
            httpURLConnectionCreateURLConnection = NetUtils.createURLConnection(url);
        } catch (Exception e) {
            e = e;
        }
        try {
            for (Map.Entry<String, String> entry : header.entrySet()) {
                httpURLConnectionCreateURLConnection.setRequestProperty(entry.getKey(), entry.getValue());
            }
            httpURLConnectionCreateURLConnection.setRequestMethod(BaseRequest.METHOD_GET);
            httpURLConnectionCreateURLConnection.setReadTimeout(5000);
            httpURLConnectionCreateURLConnection.setConnectTimeout(5000);
            httpURLConnectionCreateURLConnection.setRequestProperty("Range", BaseRequest.RANGE_0_1);
            httpURLConnectionCreateURLConnection.setRequestProperty("Accept-Encoding", BaseRequest.ACCEPT_ENCODING_IDENTITY);
            HttpDownloadInterceptor httpDownloadInterceptor = this.interceptor;
            if (httpDownloadInterceptor != null) {
                this.interceptor.onDownloadConnect(httpDownloadInterceptor.onDownloadConnect(httpURLConnectionCreateURLConnection, null), null, new HttpDownloadInterceptor.Callback() { // from class: io.rong.imlib.filetransfer.download.MediaDownloadEngine.4
                    @Override // io.rong.imlib.filetransfer.download.MediaDownloadEngine.HttpDownloadInterceptor.Callback
                    public void onComplete(HttpURLConnection t) {
                        if (t != null) {
                            MediaDownloadEngine.this.checkSupportResumeTransferInner(t, callback);
                        } else {
                            callback.call(null);
                        }
                    }
                });
            } else {
                checkSupportResumeTransferInner(httpURLConnectionCreateURLConnection, callback);
            }
        } catch (Exception e2) {
            e = e2;
            httpURLConnection = httpURLConnectionCreateURLConnection;
            RLog.e(TAG, "checkSupportResumeTransfer", e);
            if (httpURLConnection != null) {
                httpURLConnection.disconnect();
            }
            callback.call(false);
        }
    }

    /* JADX INFO: Access modifiers changed from: private */
    public void checkSupportResumeTransferInner(HttpURLConnection conn, Action1<Boolean> callback) {
        try {
            try {
                conn.connect();
            } catch (Exception e) {
                RLog.e(TAG, "checkSupportResumeTransfer", e);
                if (conn != null) {
                }
            }
            if (conn.getResponseCode() == 206) {
                callback.call(Boolean.valueOf(!TextUtils.isEmpty(conn.getHeaderField("Content-Range"))));
            } else {
                if (conn != null) {
                    conn.disconnect();
                }
                callback.call(false);
            }
        } finally {
            if (conn != null) {
                conn.disconnect();
            }
        }
    }

    private void getMediaLength(String url, Map<String, String> header, final Action1<Long> callback) throws ProtocolException {
        HttpURLConnection httpURLConnectionCreateURLConnection;
        HttpURLConnection httpURLConnection = null;
        try {
            httpURLConnectionCreateURLConnection = NetUtils.createURLConnection(url);
        } catch (Exception e) {
            e = e;
        }
        try {
            for (Map.Entry<String, String> entry : header.entrySet()) {
                httpURLConnectionCreateURLConnection.setRequestProperty(entry.getKey(), entry.getValue());
            }
            httpURLConnectionCreateURLConnection.setRequestMethod(BaseRequest.METHOD_GET);
            httpURLConnectionCreateURLConnection.setConnectTimeout(5000);
            httpURLConnectionCreateURLConnection.setReadTimeout(5000);
            httpURLConnectionCreateURLConnection.setRequestProperty("Accept-Encoding", BaseRequest.ACCEPT_ENCODING_IDENTITY);
            httpURLConnectionCreateURLConnection.setRequestProperty("Connection", BaseRequest.CONNECTION_CLOSE);
            HttpDownloadInterceptor httpDownloadInterceptor = this.interceptor;
            if (httpDownloadInterceptor != null) {
                httpURLConnectionCreateURLConnection = httpDownloadInterceptor.onDownloadConnect(httpURLConnectionCreateURLConnection, null);
                this.interceptor.onDownloadConnect(httpURLConnectionCreateURLConnection, null, new HttpDownloadInterceptor.Callback() { // from class: io.rong.imlib.filetransfer.download.MediaDownloadEngine.5
                    @Override // io.rong.imlib.filetransfer.download.MediaDownloadEngine.HttpDownloadInterceptor.Callback
                    public void onComplete(HttpURLConnection t) {
                        if (t != null) {
                            MediaDownloadEngine.this.getMediaLengthInner(t, callback);
                        } else {
                            callback.call(null);
                        }
                    }
                });
            }
        } catch (Exception e2) {
            e = e2;
            httpURLConnection = httpURLConnectionCreateURLConnection;
            RLog.e(TAG, "getMediaLength", e);
            if (httpURLConnection != null) {
                try {
                    httpURLConnection.disconnect();
                } catch (Exception e3) {
                    RLog.e(TAG, "getMediaLength", e3);
                }
            }
            callback.call(0L);
        }
    }

    /* JADX INFO: Access modifiers changed from: private */
    public void getMediaLengthInner(HttpURLConnection connection, Action1<Long> callback) {
        try {
            try {
                try {
                    connection.connect();
                } catch (Throwable th) {
                    if (connection != null) {
                        try {
                            connection.disconnect();
                        } catch (Exception e) {
                            RLog.e(TAG, "getMediaLength", e);
                        }
                    }
                    throw th;
                }
            } catch (Exception e2) {
                RLog.e(TAG, "getMediaLength", e2);
                if (connection != null) {
                    connection.disconnect();
                }
            }
        } catch (Exception e3) {
            RLog.e(TAG, "getMediaLength", e3);
        }
        if (connection.getResponseCode() < 200 || connection.getResponseCode() >= 300) {
            if (connection != null) {
                connection.disconnect();
            }
            callback.call(0L);
            return;
        }
        callback.call(Long.valueOf(Long.parseLong(connection.getHeaderField("Content-Length"))));
        if (connection != null) {
            try {
                connection.disconnect();
            } catch (Exception e4) {
                RLog.e(TAG, "getMediaLength", e4);
            }
        }
    }

    public int getDownloadEachSliceLength() {
        return RCConfiguration.getInstance().getResumeFileTransferSizeEachSlice();
    }

    private DownloadInfo getFileInfo(String tag, String pausedPath, long fileLength, String filePath, String downloadUrl, int sliceLimit) throws Throwable {
        DownloadInfo downloadInfoCreateFileInfo = null;
        try {
            String stringFromFile = FileUtils.getStringFromFile(pausedPath);
            if (!TextUtils.isEmpty(stringFromFile)) {
                downloadInfoCreateFileInfo = getFileInfoFromJson(stringFromFile);
            }
        } catch (Exception e) {
            RLog.e(TAG, "getFileInfo", e);
        }
        if (downloadInfoCreateFileInfo == null) {
            downloadInfoCreateFileInfo = createFileInfo(tag, pausedPath, fileLength, filePath, downloadUrl, sliceLimit);
            FileUtils.saveFile(getFileInfoToJson(downloadInfoCreateFileInfo), pausedPath);
        }
        downloadInfoCreateFileInfo.setDownLoading(true);
        return downloadInfoCreateFileInfo;
    }

    private DownloadInfo createFileInfo(String tag, String pausedPath, long fileLength, String filePath, String downloadUrl, int sliceLimit) throws Throwable {
        long j;
        DownloadInfo downloadInfo = new DownloadInfo();
        downloadInfo.setUrl(downloadUrl);
        downloadInfo.setFilePath(filePath);
        downloadInfo.setInfoPath(pausedPath);
        downloadInfo.setLength(fileLength);
        downloadInfo.setTag(tag);
        if (sliceLimit >= fileLength) {
            DownloadInfo.SliceInfo sliceInfo = new DownloadInfo.SliceInfo();
            String tempFilePath = FileUtils.getTempFilePath(this.mContext, tag + "_0");
            sliceInfo.setInfoPath(tempFilePath);
            sliceInfo.setSlicePath(filePath + "_0");
            sliceInfo.setPartNumber(0);
            sliceInfo.setProportion(100);
            sliceInfo.setStartRange(0L);
            sliceInfo.setEndRange(fileLength - 1);
            sliceInfo.setMaxLength(fileLength);
            sliceInfo.setUrl(downloadUrl);
            sliceInfo.setTag(tag);
            FileUtils.saveFile(getSliceInfoToJson(sliceInfo), tempFilePath);
            downloadInfo.addSliceInfo(sliceInfo);
            downloadInfo.addSliceInfoPath(sliceInfo.getInfoPath());
            return downloadInfo;
        }
        long j2 = fileLength / 4;
        long j3 = fileLength % 4;
        long endRange = 0;
        for (int i = 0; i < 4; i++) {
            DownloadInfo.SliceInfo sliceInfo2 = new DownloadInfo.SliceInfo();
            String tempFilePath2 = FileUtils.getTempFilePath(this.mContext, tag + "_" + i);
            sliceInfo2.setInfoPath(tempFilePath2);
            sliceInfo2.setSlicePath(filePath + "_" + i);
            sliceInfo2.setPartNumber(i);
            sliceInfo2.setProportion(25);
            sliceInfo2.setUrl(downloadUrl);
            sliceInfo2.setTag(tag);
            sliceInfo2.setStartRange(endRange);
            if (j3 > 0) {
                sliceInfo2.setEndRange(endRange + j2);
                j = 1;
                sliceInfo2.setMaxLength(j2 + 1);
                j3--;
            } else {
                j = 1;
                sliceInfo2.setEndRange((endRange + j2) - 1);
                sliceInfo2.setMaxLength(j2);
            }
            endRange = sliceInfo2.getEndRange() + j;
            FileUtils.saveFile(getSliceInfoToJson(sliceInfo2), tempFilePath2);
            downloadInfo.addSliceInfo(sliceInfo2);
            downloadInfo.addSliceInfoPath(sliceInfo2.getInfoPath());
        }
        return downloadInfo;
    }

    public HttpDownloadInterceptor getInterceptor() {
        return this.interceptor;
    }

    public void setInterceptor(HttpDownloadInterceptor interceptor) {
        this.interceptor = interceptor;
    }

    public boolean getFileDownloadingStatus(String tag) throws Throwable {
        DownloadInfo downloadInfo = getDownloadInfo(tag);
        if (downloadInfo == null) {
            return false;
        }
        return downloadInfo.isDownLoading();
    }

    public DownloadInfo getDownloadInfo(String tag) throws Throwable {
        if (existsTask(tag) && getTask(tag).size() > 0) {
            Task task = getTask(tag).get(0);
            if (task.getRequest() instanceof SliceDownloadRequest) {
                return ((SliceDownloadRequest) task.getRequest()).getInfo();
            }
            return null;
        }
        try {
            String stringFromFile = FileUtils.getStringFromFile(FileUtils.getTempFilePath(this.mContext, tag));
            if (TextUtils.isEmpty(stringFromFile)) {
                return null;
            }
            return getFileInfoFromJson(stringFromFile);
        } catch (Exception e) {
            RLog.e(TAG, "getFileInfo", e);
            return null;
        }
    }

    public MediaUploadAuthorInfo getAuth(String fileName, String url, String env) throws JSONException {
        JSONObject jSONObject = new JSONObject();
        try {
            jSONObject.put(ITrustedSignatureModule.SIGN_PARAM_KEY_SIGN_ENV, env);
        } catch (JSONException e) {
            RLog.e(TAG, "getAuth env error", e);
        }
        return getAuth(FtConst.MediaType.MEDIA_TYPE_FILE.getValue(), fileName, "", "", url, jSONObject.toString());
    }

    public MediaUploadAuthorInfo getAuth(int fileType, final String fileName, String httpMethod, String queryInfo, String downloadUrl, String extra) {
        FwLog.write(4, 0, FwLog.LogTag.L_MEDIA_AUTH_T.getTag(), "fileName|url|httpMethod|queryInfo|extra", fileName, downloadUrl, httpMethod, queryInfo, extra);
        final MediaUploadAuthorInfo mediaUploadAuthorInfo = new MediaUploadAuthorInfo();
        final CountDownLatch countDownLatch = new CountDownLatch(1);
        NativeClient.getInstance().getUploadToken(fileType, fileName, httpMethod, queryInfo, downloadUrl, extra, -1L, new NativeObject.FileTokenListener() { // from class: io.rong.imlib.filetransfer.download.MediaDownloadEngine.6
            @Override // io.rong.imlib.NativeObject.FileTokenListener
            public void OnError(int errorCode, String token, String alternative, String date, String path, String ossToken, String ossPolicy, String ossSignature, String ossBucketName, String s3Credential, String s3Algorithm, String s3Date, String s3Policy, String s3Signature, String s3BucketName, String stcAuthorization, String stcContentSha256, String stcDate, String stcBucketName, String minioAuthorization, String minioContentSha256, String minioDate, String minioBucketName, String downloadAuthInfo, String ossConfig) {
                if (errorCode == 0) {
                    FwLog.write(4, 0, FwLog.LogTag.L_MEDIA_AUTH_R.getTag(), "fileName|code", fileName, 0);
                    mediaUploadAuthorInfo.setToken(token);
                    mediaUploadAuthorInfo.setAlternative(alternative);
                    mediaUploadAuthorInfo.setPath(path);
                    mediaUploadAuthorInfo.setDate(date);
                    mediaUploadAuthorInfo.setOssAccessKeyId(ossToken);
                    mediaUploadAuthorInfo.setOssPolicy(ossPolicy);
                    mediaUploadAuthorInfo.setOssSignature(ossSignature);
                    mediaUploadAuthorInfo.setBucketName(ossBucketName);
                    mediaUploadAuthorInfo.setS3Credential(s3Credential);
                    mediaUploadAuthorInfo.setS3Algorithm(s3Algorithm);
                    mediaUploadAuthorInfo.setS3Policy(s3Policy);
                    mediaUploadAuthorInfo.setS3Date(s3Date);
                    mediaUploadAuthorInfo.setS3Signature(s3Signature);
                    mediaUploadAuthorInfo.setS3BucketName(s3BucketName);
                    mediaUploadAuthorInfo.setStcAuthorization(stcAuthorization);
                    mediaUploadAuthorInfo.setStcContentSha256(stcContentSha256);
                    mediaUploadAuthorInfo.setStcDate(stcDate);
                    mediaUploadAuthorInfo.setStcBucketName(stcBucketName);
                    mediaUploadAuthorInfo.setMinioAuthorization(minioAuthorization);
                    mediaUploadAuthorInfo.setMinioContentSha256(minioContentSha256);
                    mediaUploadAuthorInfo.setMinioDate(minioDate);
                    mediaUploadAuthorInfo.setMinioBucketName(minioBucketName);
                    mediaUploadAuthorInfo.setDownloadAuthInfo(downloadAuthInfo);
                } else {
                    FwLog.write(3, 0, FwLog.LogTag.L_MEDIA_AUTH_R.getTag(), "fileName|code", fileName, Integer.valueOf(errorCode));
                }
                countDownLatch.countDown();
            }
        });
        try {
            if (countDownLatch.await(10L, TimeUnit.SECONDS)) {
                RLog.e(TAG, "getAuth success");
                return mediaUploadAuthorInfo;
            }
            FwLog.write(3, 0, FwLog.LogTag.L_MEDIA_AUTH_R.getTag(), "fileName|code", fileName, Integer.valueOf(IRongCoreEnum.CoreErrorCode.RC_NET_UNAVAILABLE.getValue()));
            return null;
        } catch (InterruptedException unused) {
            FwLog.write(3, 0, FwLog.LogTag.L_MEDIA_AUTH_R.getTag(), "fileName|code", fileName, Integer.valueOf(IRongCoreEnum.CoreErrorCode.RC_NET_UNAVAILABLE.getValue()));
            Thread.currentThread().interrupt();
            return null;
        }
    }

    public void getAuthAsync(NativeObject nativeObj, int fileType, final String fileName, String httpMethod, String queryInfo, String url, String extra, final NativeClient.IResultCallback<MediaUploadAuthorInfo> callback) {
        FwLog.write(4, 0, FwLog.LogTag.L_MEDIA_AUTH_T.getTag(), "fileName", fileName);
        final MediaUploadAuthorInfo mediaUploadAuthorInfo = new MediaUploadAuthorInfo();
        NativeClient.getInstance().getUploadToken(fileType, fileName, httpMethod, queryInfo, url, extra, -1L, new NativeObject.FileTokenListener() { // from class: io.rong.imlib.filetransfer.download.MediaDownloadEngine.7
            @Override // io.rong.imlib.NativeObject.FileTokenListener
            public void OnError(int errorCode, String token, String alternative, String date, String path, String ossToken, String ossPolicy, String ossSignature, String ossBucketName, String s3Credential, String s3Algorithm, String s3Date, String s3Policy, String s3Signature, String s3BucketName, String stcAuthorization, String stcContentSha256, String stcDate, String stcBucketName, String minioAuthorization, String minioContentSha256, String minioDate, String minioBucketName, String downloadAuthInfo, String ossConfig) {
                if (errorCode == 0) {
                    FwLog.write(4, 0, FwLog.LogTag.L_MEDIA_AUTH_R.getTag(), "fileName|code", fileName, 0);
                    mediaUploadAuthorInfo.setToken(token);
                    mediaUploadAuthorInfo.setAlternative(alternative);
                    mediaUploadAuthorInfo.setPath(path);
                    mediaUploadAuthorInfo.setDate(date);
                    mediaUploadAuthorInfo.setOssAccessKeyId(ossToken);
                    mediaUploadAuthorInfo.setOssPolicy(ossPolicy);
                    mediaUploadAuthorInfo.setOssSignature(ossSignature);
                    mediaUploadAuthorInfo.setBucketName(ossBucketName);
                    mediaUploadAuthorInfo.setS3Credential(s3Credential);
                    mediaUploadAuthorInfo.setS3Algorithm(s3Algorithm);
                    mediaUploadAuthorInfo.setS3Policy(s3Policy);
                    mediaUploadAuthorInfo.setS3Date(s3Date);
                    mediaUploadAuthorInfo.setS3Signature(s3Signature);
                    mediaUploadAuthorInfo.setS3BucketName(s3BucketName);
                    mediaUploadAuthorInfo.setStcAuthorization(stcAuthorization);
                    mediaUploadAuthorInfo.setStcContentSha256(stcContentSha256);
                    mediaUploadAuthorInfo.setStcDate(stcDate);
                    mediaUploadAuthorInfo.setStcBucketName(stcBucketName);
                    mediaUploadAuthorInfo.setMinioAuthorization(minioAuthorization);
                    mediaUploadAuthorInfo.setMinioContentSha256(minioContentSha256);
                    mediaUploadAuthorInfo.setMinioDate(minioDate);
                    mediaUploadAuthorInfo.setMinioBucketName(minioBucketName);
                    mediaUploadAuthorInfo.setDownloadAuthInfo(downloadAuthInfo);
                    NativeClient.IResultCallback iResultCallback = callback;
                    if (iResultCallback != null) {
                        iResultCallback.onSuccess(mediaUploadAuthorInfo);
                        return;
                    }
                    return;
                }
                FwLog.write(3, 0, FwLog.LogTag.L_MEDIA_AUTH_R.getTag(), "fileName|code", fileName, Integer.valueOf(errorCode));
                NativeClient.IResultCallback iResultCallback2 = callback;
                if (iResultCallback2 != null) {
                    iResultCallback2.onError(errorCode);
                }
            }
        });
    }

    public interface HttpDownloadInterceptor {

        public interface Callback {
            void onComplete(HttpURLConnection t);
        }

        @Deprecated
        default HttpURLConnection onDownloadConnect(HttpURLConnection conn, IDownloadInfo downloadInfo) {
            return conn;
        }

        default void onUploadConnect(HttpURLConnection conn, Request request, Callback callback) {
            callback.onComplete(conn);
        }

        default void onDownloadConnect(HttpURLConnection conn, IDownloadInfo downloadInfo, Callback callback) {
            callback.onComplete(conn);
        }
    }

    private static class SingletonHolder {
        private static final MediaDownloadEngine INSTANCE = new MediaDownloadEngine();

        private SingletonHolder() {
        }
    }

    private static class TotalCallback implements DownloadCallback {
        private DownloadEngineCallback callback;
        private HttpDownloadInterceptor interceptor;
        private TotalDownloadInfo totalDownloadInfo;

        public TotalCallback(DownloadEngineCallback callback) {
            this.callback = callback;
        }

        public TotalCallback(DownloadEngineCallback callback, TotalDownloadInfo totalDownloadInfo, HttpDownloadInterceptor interceptor) {
            this.callback = callback;
            this.interceptor = interceptor;
            this.totalDownloadInfo = totalDownloadInfo;
        }

        @Override // io.rong.imlib.filetransfer.download.RequestCallback
        public void onSuccess(String savePath) {
            this.callback.onComplete(savePath);
        }

        @Override // io.rong.imlib.filetransfer.download.RequestCallback
        public void onError(BaseDownloadRequest request, Throwable e) {
            if (e instanceof RongException) {
                RongException rongException = (RongException) e;
                if (rongException.getErrorCode() == IRongCoreEnum.CoreErrorCode.RC_REQUEST_INTERCEPTOR_NULL_EXCEPTION) {
                    this.callback.onError(rongException.getErrorCode().getCode());
                    return;
                }
            }
            if (request.retryCount > 0) {
                if (!(e instanceof RCHttpException)) {
                    this.callback.onError(IRongCoreEnum.CoreErrorCode.RC_NET_UNAVAILABLE.getValue());
                    return;
                }
                RCHttpException rCHttpException = (RCHttpException) e;
                if (rCHttpException.getErrorCode() == 403) {
                    this.callback.onError(IRongCoreEnum.CoreErrorCode.RC_MEDIA_DOWNLOAD_FORBIDDEN.code);
                    return;
                } else {
                    if (rCHttpException.getErrorCode() == 404) {
                        this.callback.onError(IRongCoreEnum.CoreErrorCode.RC_FILE_EXPIRED.code);
                        return;
                    }
                    FwLog.write(3, 0, FwLog.LogTag.L_MEDIA_S.getTag(), "errcode", rCHttpException.getErrorCode() + "");
                    this.callback.onError(IRongCoreEnum.CoreErrorCode.RC_NET_UNAVAILABLE.getValue());
                    return;
                }
            }
            request.retryCount++;
            request.retry();
        }

        @Override // io.rong.imlib.filetransfer.download.RequestCallback
        public void onProgress(int progress) {
            this.callback.onProgress(progress);
        }

        @Override // io.rong.imlib.filetransfer.download.RequestCallback
        public void onCancel(String tag) {
            this.callback.onCanceled(tag);
        }

        @Override // io.rong.imlib.filetransfer.download.DownloadCallback
        public HttpURLConnection onConnect(HttpURLConnection conn) {
            HttpDownloadInterceptor httpDownloadInterceptor = this.interceptor;
            return httpDownloadInterceptor != null ? httpDownloadInterceptor.onDownloadConnect(conn, this.totalDownloadInfo) : conn;
        }
    }

    private static class SliceCallback implements DownloadCallback {
        private final DownloadEngineCallback callback;
        private final DownloadInfo downloadInfo;
        private HttpDownloadInterceptor interceptor;
        private boolean isCancel;
        private boolean isError;
        private final DownloadInfo.SliceInfo sliceInfo;
        int totalProgress;

        public SliceCallback(DownloadEngineCallback callback, DownloadInfo downloadInfo, DownloadInfo.SliceInfo sliceInfo, HttpDownloadInterceptor interceptor) {
            this.callback = callback;
            this.downloadInfo = downloadInfo;
            this.sliceInfo = sliceInfo;
            this.totalProgress = downloadInfo.currentProgress();
            this.interceptor = interceptor;
        }

        @Override // io.rong.imlib.filetransfer.download.RequestCallback
        public synchronized void onSuccess(String sliceSavePath) {
            if (this.downloadInfo.isFinished()) {
                File file = new File(this.downloadInfo.getFilePath());
                try {
                    if (!file.exists()) {
                        if (!file.getParentFile().exists() && !file.getParentFile().mkdirs()) {
                            RLog.e(MediaDownloadEngine.TAG, "mkdirs error");
                            this.callback.onError(IRongCoreEnum.CoreErrorCode.FILE_SAVED_FAILED.code);
                            return;
                        } else if (!file.createNewFile()) {
                            RLog.e(MediaDownloadEngine.TAG, "createNewFile error");
                            this.callback.onError(IRongCoreEnum.CoreErrorCode.FILE_SAVED_FAILED.code);
                            return;
                        }
                    }
                    try {
                        FileOutputStream fileOutputStream = new FileOutputStream(file);
                        try {
                            FileChannel channel = fileOutputStream.getChannel();
                            try {
                                Collections.sort(this.downloadInfo.getSliceInfoList(), new Comparator<DownloadInfo.SliceInfo>() { // from class: io.rong.imlib.filetransfer.download.MediaDownloadEngine.SliceCallback.1
                                    @Override // java.util.Comparator
                                    public int compare(DownloadInfo.SliceInfo o1, DownloadInfo.SliceInfo o2) {
                                        return o1.getPartNumber() - o2.getPartNumber();
                                    }
                                });
                                Iterator<DownloadInfo.SliceInfo> it = this.downloadInfo.getSliceInfoList().iterator();
                                while (it.hasNext()) {
                                    FileInputStream fileInputStream = new FileInputStream(it.next().getSlicePath());
                                    try {
                                        FileChannel channel2 = fileInputStream.getChannel();
                                        try {
                                            channel.transferFrom(channel2, channel.size(), channel2.size());
                                            if (channel2 != null) {
                                                channel2.close();
                                            }
                                            fileInputStream.close();
                                        } finally {
                                        }
                                    } finally {
                                    }
                                }
                                for (DownloadInfo.SliceInfo sliceInfo : this.downloadInfo.getSliceInfoList()) {
                                    deleteFile(sliceInfo.getSlicePath());
                                    deleteFile(sliceInfo.getInfoPath());
                                }
                                deleteFile(this.downloadInfo.getInfoPath());
                                this.downloadInfo.setDownLoading(false);
                                this.callback.onComplete(this.downloadInfo.getFilePath());
                                if (channel != null) {
                                    channel.close();
                                }
                                fileOutputStream.close();
                            } finally {
                            }
                        } catch (Throwable th) {
                            try {
                                fileOutputStream.close();
                            } catch (Throwable th2) {
                                th.addSuppressed(th2);
                            }
                            throw th;
                        }
                    } catch (Exception e) {
                        RLog.e(MediaDownloadEngine.TAG, "compound error", e);
                        this.callback.onError(IRongCoreEnum.CoreErrorCode.FILE_SAVED_FAILED.code);
                    }
                } catch (IOException unused) {
                    this.callback.onError(IRongCoreEnum.CoreErrorCode.FILE_SAVED_FAILED.code);
                }
            }
        }

        @Override // io.rong.imlib.filetransfer.download.RequestCallback
        public void onError(BaseDownloadRequest request, Throwable e) {
            if (e instanceof RongException) {
                RongException rongException = (RongException) e;
                if (rongException.getErrorCode() == IRongCoreEnum.CoreErrorCode.RC_REQUEST_INTERCEPTOR_NULL_EXCEPTION) {
                    if (this.isError) {
                        return;
                    }
                    this.isError = true;
                    this.callback.onError(rongException.getErrorCode().getCode());
                    return;
                }
            }
            if (request.retryCount > 0) {
                if (this.isError) {
                    return;
                }
                this.isError = true;
                if (e instanceof RCHttpException) {
                    RCHttpException rCHttpException = (RCHttpException) e;
                    if (rCHttpException.getErrorCode() == 403) {
                        this.callback.onError(IRongCoreEnum.CoreErrorCode.RC_MEDIA_DOWNLOAD_FORBIDDEN.code);
                    }
                    if (rCHttpException.getErrorCode() == 404) {
                        this.callback.onError(IRongCoreEnum.CoreErrorCode.RC_FILE_EXPIRED.code);
                        return;
                    }
                    return;
                }
                this.callback.onError(IRongCoreEnum.CoreErrorCode.RC_NET_UNAVAILABLE.getValue());
                return;
            }
            request.retryCount++;
            request.retry();
        }

        @Override // io.rong.imlib.filetransfer.download.RequestCallback
        public synchronized void onProgress(int progress) {
            int iCurrentProgress = this.downloadInfo.currentProgress();
            if (this.totalProgress != iCurrentProgress) {
                this.totalProgress = iCurrentProgress;
                this.callback.onProgress(iCurrentProgress);
            }
        }

        @Override // io.rong.imlib.filetransfer.download.RequestCallback
        public synchronized void onCancel(String tag) {
            if (this.isCancel) {
                return;
            }
            this.isCancel = true;
            this.callback.onCanceled(tag);
        }

        private void deleteFile(String path) {
            try {
                if (new File(path).delete()) {
                    return;
                }
                RLog.d(MediaDownloadEngine.TAG, "delete fail path is " + path);
            } catch (SecurityException unused) {
                RLog.d(MediaDownloadEngine.TAG, "delete fail path is " + path);
            }
        }

        @Override // io.rong.imlib.filetransfer.download.DownloadCallback
        public HttpURLConnection onConnect(HttpURLConnection conn) {
            HttpDownloadInterceptor httpDownloadInterceptor = this.interceptor;
            return httpDownloadInterceptor != null ? httpDownloadInterceptor.onDownloadConnect(conn, this.sliceInfo) : conn;
        }
    }
}
