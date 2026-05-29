package io.rong.rtlog.upload;

/* loaded from: classes3.dex */
public class RtLogBean {
    private String metaJson;
    private String tag;
    private long timestamp;
    private String type;
    private int writeLevel;

    public int getWriteLevel() {
        return this.writeLevel;
    }

    public void setWriteLevel(int writeLevel) {
        this.writeLevel = writeLevel;
    }

    public String getType() {
        return this.type;
    }

    public void setType(String type) {
        this.type = type;
    }

    public String getTag() {
        return this.tag;
    }

    public void setTag(String tag) {
        this.tag = tag;
    }

    public String getMetaJson() {
        return this.metaJson;
    }

    public void setMetaJson(String metaJson) {
        this.metaJson = metaJson;
    }

    public long getTimestamp() {
        return this.timestamp;
    }

    public void setTimestamp(long timestamp) {
        this.timestamp = timestamp;
    }
}
