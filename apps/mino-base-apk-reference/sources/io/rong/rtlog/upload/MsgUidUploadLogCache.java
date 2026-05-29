package io.rong.rtlog.upload;

import android.text.TextUtils;
import io.rong.common.rlog.RLog;
import io.rong.rtslog.RtsLogConst;

/* loaded from: classes3.dex */
class MsgUidUploadLogCache extends UploadLogCache {
    private static final String TAG = "MsgUidUploadLogCache";
    private String logFile;

    MsgUidUploadLogCache(String version, String deviceId, String appKey, String uri, String userId, String logId, String logFilePath, boolean isCloudControl) {
        super(version, deviceId, appKey, uri, userId, logId);
        this.logFile = logFilePath;
        this.isCloudControl = isCloudControl;
    }

    String getLogFile() {
        return this.logFile;
    }

    @Override // io.rong.rtlog.upload.UploadLogCache
    String toCSV() {
        return this.version + RtsLogConst.COMMA + this.deviceId + RtsLogConst.COMMA + this.appKey + RtsLogConst.COMMA + this.uri + RtsLogConst.COMMA + this.userId + RtsLogConst.COMMA + this.logId + RtsLogConst.COMMA + this.logFile + RtsLogConst.COMMA + this.isCloudControl;
    }

    static MsgUidUploadLogCache parseFromCSV(String csv) {
        if (TextUtils.isEmpty(csv)) {
            return null;
        }
        try {
            String[] strArrSplit = csv.split(RtsLogConst.COMMA);
            return new MsgUidUploadLogCache(strArrSplit[0], strArrSplit[1], strArrSplit[2], strArrSplit[3], strArrSplit[4], strArrSplit[5], strArrSplit[6], Boolean.parseBoolean(strArrSplit[7]));
        } catch (Exception e) {
            RLog.e(TAG, "parseFromCSV", e);
            return null;
        }
    }
}
