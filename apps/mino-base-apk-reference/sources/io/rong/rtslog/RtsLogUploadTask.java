package io.rong.rtslog;

import android.content.Context;
import android.text.TextUtils;
import io.rong.common.rlog.RLog;
import io.rong.imlib.common.DeviceUtils;
import io.rong.imlib.navigation.NavigationCacheHelper;
import io.rong.imlib.stats.QAStatisticsHelper;
import io.rong.rtslog.UplodFileTask;
import java.io.File;

/* loaded from: classes3.dex */
public class RtsLogUploadTask {
    private static final String TAG = "RtsLogUploadTask";
    private static final String TIMING_UPLOAD_URL_FORMAT = "%s?version=%s&appkey=%s&userId=%s&deviceId=%s&deviceInfo=%s&platform=Android";
    private static final int TRACE_FILE_NOT_EXIST = -4;
    private static final int TRACE_FILE_PATH_NULL = -2;
    private static final int TRACE_USER_ID_EMPTY = -3;
    private final String appKey;
    private final Context context;
    private final String deviceId;
    private String logFilePath;
    private String uploadResponse;
    private final String uploadUrl;
    private final String version;

    public RtsLogUploadTask(Context context, String version, String deviceId, String appKey, String uploadUrl, String logFilePath) {
        this.context = context;
        this.version = version;
        this.deviceId = deviceId;
        this.appKey = appKey;
        this.uploadUrl = uploadUrl;
        this.logFilePath = logFilePath;
    }

    public int execute() {
        if (this.logFilePath == null) {
            return -2;
        }
        if (TextUtils.isEmpty(getLocalUserId())) {
            return -3;
        }
        File file = new File(this.logFilePath);
        if (file.exists() && file.length() == 0) {
            if (!file.delete()) {
                return -4;
            }
            RLog.d(TAG, "upload file is empty,so do not upload and delete it.");
            return -4;
        }
        return new UplodFileTask().upload(this.logFilePath, getUploadUrl(), new UplodFileTask.UploadFileResponse() { // from class: io.rong.rtslog.RtsLogUploadTask.1
            @Override // io.rong.rtslog.UplodFileTask.UploadFileResponse
            public void onUploadResponse(String response) {
                RtsLogUploadTask.this.uploadResponse = response;
            }
        });
    }

    protected String getUploadUrl() {
        return String.format(TIMING_UPLOAD_URL_FORMAT, this.uploadUrl, UplodFileTask.encodeParams(this.version), UplodFileTask.encodeParams(this.appKey), UplodFileTask.encodeParams(getLocalUserId()), UplodFileTask.encodeParams(this.deviceId), UplodFileTask.encodeParams(DeviceUtils.getDeviceBandModelVersion()));
    }

    private String getLocalUserId() {
        String userId = NavigationCacheHelper.getUserId(this.context);
        if (TextUtils.isEmpty(userId)) {
            userId = QAStatisticsHelper.INSTANCE.getCachedUserId();
        }
        return TextUtils.isEmpty(userId) ? QAStatisticsHelper.INSTANCE.getCachedToken() : userId;
    }

    public String getUploadResponse() {
        return this.uploadResponse;
    }
}
