package io.rong.rtlog.upload;

import io.rong.imlib.common.DeviceUtils;
import java.util.ArrayList;

/* loaded from: classes3.dex */
public abstract class PassiveUploadLogTask extends UploadLogTask {
    private static final String FULL_UPLOAD_URL_FORMAT = "%s?version=%s&appkey=%s&userId=%s&logId=%s&deviceId=%s&deviceInfo=%s&platform=Android";
    private static final String MODULE_NOT_INIT_CONTENT = "no log module ";
    public static final String NO_DATA_LOG_CONTENT = "no data";
    public static final int RC_LOG_QUERY_ERROR_DEFAULT = 0;
    public static final int RC_LOG_QUERY_ERROR_FILE_GZIP_FAILED = -31;
    public static final int RC_LOG_QUERY_ERROR_FILE_WRITE_FAILED = -33;
    public static final int RC_LOG_QUERY_ERROR_QUERY_CONTENT_EMPTY = -21;
    public static final int RC_LOG_QUERY_ERROR_QUERY_UID_EMPTY = -11;
    private final String appKey;
    private final String deviceId;
    protected final String logId;
    private final String uploadUrl;
    private final String userId;
    private final String version;

    protected abstract String getLogFile();

    protected abstract ArrayList<String> getLogFiles();

    PassiveUploadLogTask(String version, String deviceId, String appKey, String uploadUrl, String userId, String logId) {
        this.version = version;
        this.deviceId = deviceId;
        this.appKey = appKey;
        this.uploadUrl = uploadUrl;
        this.userId = userId;
        this.logId = logId;
    }

    @Override // io.rong.rtlog.upload.UploadLogTask
    public boolean execute() {
        ArrayList<String> logFiles = getLogFiles();
        if (logFiles.isEmpty()) {
            return false;
        }
        return upload(logFiles);
    }

    @Override // io.rong.rtlog.upload.UploadLogTask
    protected String getUploadUrl() {
        String str = String.format(FULL_UPLOAD_URL_FORMAT, this.uploadUrl, encodeParams(this.version), encodeParams(this.appKey), encodeParams(this.userId), encodeParams(this.logId), encodeParams(this.deviceId), encodeParams(DeviceUtils.getDeviceBandModelVersion()));
        return this.isCloudControl ? str + "&source=cloud" : str;
    }

    public String getLogId() {
        return this.logId;
    }
}
