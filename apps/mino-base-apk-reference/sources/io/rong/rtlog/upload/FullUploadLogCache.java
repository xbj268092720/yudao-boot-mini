package io.rong.rtlog.upload;

import android.text.TextUtils;
import io.rong.common.rlog.RLog;

/* loaded from: classes3.dex */
class FullUploadLogCache extends UploadLogCache {
    private static final String COMMA = ",";
    private static final String TAG = "FullUploadLogCache";
    private long endTime;
    private long startTime;

    FullUploadLogCache(String version, String deviceId, String appKey, String uri, String userId, String logId, long startTime, long endTime, boolean isCloudControl) {
        super(version, deviceId, appKey, uri, userId, logId);
        this.startTime = startTime;
        this.endTime = endTime;
        this.isCloudControl = isCloudControl;
    }

    long getStartTime() {
        return this.startTime;
    }

    long getEndTime() {
        return this.endTime;
    }

    @Override // io.rong.rtlog.upload.UploadLogCache
    String toCSV() {
        return this.version + "," + this.deviceId + "," + this.appKey + "," + this.uri + "," + this.userId + "," + this.logId + "," + this.startTime + "," + this.endTime + "," + this.isCloudControl;
    }

    static FullUploadLogCache parseFromCSV(String csv) {
        if (TextUtils.isEmpty(csv)) {
            return null;
        }
        try {
            String[] strArrSplit = csv.split(",");
            return new FullUploadLogCache(strArrSplit[0], strArrSplit[1], strArrSplit[2], strArrSplit[3], strArrSplit[4], strArrSplit[5], Long.parseLong(strArrSplit[6]), Long.parseLong(strArrSplit[7]), Boolean.parseBoolean(strArrSplit[8]));
        } catch (Exception e) {
            RLog.e(TAG, "parseFromCSV", e);
            return null;
        }
    }
}
