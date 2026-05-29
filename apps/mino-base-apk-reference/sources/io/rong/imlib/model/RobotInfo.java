package io.rong.imlib.model;

import android.os.Parcel;
import android.os.Parcelable;
import io.rong.common.ParcelUtils;
import java.util.HashMap;
import java.util.Map;

/* loaded from: classes3.dex */
public class RobotInfo implements Parcelable {
    public static final Parcelable.Creator<RobotInfo> CREATOR = new Parcelable.Creator<RobotInfo>() { // from class: io.rong.imlib.model.RobotInfo.1
        /* JADX WARN: Can't rename method to resolve collision */
        @Override // android.os.Parcelable.Creator
        public RobotInfo createFromParcel(Parcel in) {
            return new RobotInfo(in);
        }

        /* JADX WARN: Can't rename method to resolve collision */
        @Override // android.os.Parcelable.Creator
        public RobotInfo[] newArray(int size) {
            return new RobotInfo[size];
        }
    };
    private long createTime;
    private Map<String, String> metadata;
    private String name;
    private String portraitUri;
    private String robotId;
    private String robotType;
    private long updateTime;

    @Override // android.os.Parcelable
    public int describeContents() {
        return 0;
    }

    public RobotInfo() {
    }

    protected RobotInfo(Parcel in) {
        this.robotId = in.readString();
        this.name = in.readString();
        this.portraitUri = in.readString();
        this.robotType = in.readString();
        this.metadata = (HashMap) ParcelUtils.readMapFromParcel(in);
        this.createTime = in.readLong();
        this.updateTime = in.readLong();
    }

    public String getRobotId() {
        return this.robotId;
    }

    public void setRobotId(String robotId) {
        this.robotId = robotId;
    }

    public String getName() {
        return this.name;
    }

    public void setName(String name) {
        this.name = name;
    }

    public String getPortraitUri() {
        return this.portraitUri;
    }

    public void setPortraitUri(String portraitUri) {
        this.portraitUri = portraitUri;
    }

    public String getRobotType() {
        return this.robotType;
    }

    public void setRobotType(String robotType) {
        this.robotType = robotType;
    }

    public Map<String, String> getMetadata() {
        return this.metadata;
    }

    public void setMetadata(Map<String, String> metadata) {
        this.metadata = metadata;
    }

    public long getCreateTime() {
        return this.createTime;
    }

    public void setCreateTime(long createTime) {
        this.createTime = createTime;
    }

    public long getUpdateTime() {
        return this.updateTime;
    }

    public void setUpdateTime(long updateTime) {
        this.updateTime = updateTime;
    }

    @Override // android.os.Parcelable
    public void writeToParcel(Parcel dest, int flags) {
        ParcelUtils.writeToParcel(dest, this.robotId);
        ParcelUtils.writeToParcel(dest, this.name);
        ParcelUtils.writeToParcel(dest, this.portraitUri);
        ParcelUtils.writeToParcel(dest, this.robotType);
        ParcelUtils.writeToParcel(dest, this.metadata);
        ParcelUtils.writeToParcel(dest, Long.valueOf(this.createTime));
        ParcelUtils.writeToParcel(dest, Long.valueOf(this.updateTime));
    }

    public String toString() {
        return "RobotInfo{robotId='" + this.robotId + "', name='" + this.name + "', portraitUri='" + this.portraitUri + "', robotType='" + this.robotType + "', metadata=" + this.metadata + ", createTime=" + this.createTime + ", updateTime=" + this.updateTime + '}';
    }
}
