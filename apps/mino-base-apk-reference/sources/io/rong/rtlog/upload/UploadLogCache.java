package io.rong.rtlog.upload;

/* loaded from: classes3.dex */
public abstract class UploadLogCache {
    protected static final String COMMA = ",";
    protected final String appKey;
    protected final String deviceId;
    protected boolean isCloudControl = false;
    protected final String logId;
    protected final String uri;
    protected final String userId;
    protected final String version;

    abstract String toCSV();

    public UploadLogCache(String version, String deviceId, String appKey, String uri, String userId, String logId) {
        this.version = version;
        this.deviceId = deviceId;
        this.appKey = appKey;
        this.uri = uri;
        this.userId = userId;
        this.logId = logId;
    }

    String getVersion() {
        return this.version;
    }

    String getDeviceId() {
        return this.deviceId;
    }

    String getAppKey() {
        return this.appKey;
    }

    String getUserId() {
        return this.userId;
    }

    String getUri() {
        return this.uri;
    }

    String getLogId() {
        return this.logId;
    }

    boolean getCloudControl() {
        return this.isCloudControl;
    }
}
