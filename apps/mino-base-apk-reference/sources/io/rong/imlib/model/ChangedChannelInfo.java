package io.rong.imlib.model;

import android.os.Parcel;
import android.os.Parcelable;

/* loaded from: classes3.dex */
public class ChangedChannelInfo implements Parcelable {
    public static final Parcelable.Creator<ChangedChannelInfo> CREATOR = new Parcelable.Creator<ChangedChannelInfo>() { // from class: io.rong.imlib.model.ChangedChannelInfo.1
        /* JADX WARN: Can't rename method to resolve collision */
        @Override // android.os.Parcelable.Creator
        public ChangedChannelInfo createFromParcel(Parcel source) {
            return new ChangedChannelInfo(source);
        }

        /* JADX WARN: Can't rename method to resolve collision */
        @Override // android.os.Parcelable.Creator
        public ChangedChannelInfo[] newArray(int size) {
            return new ChangedChannelInfo[size];
        }
    };
    private int changedType;
    private String channelId;
    private int channelType;
    private String targetId;
    private long timestamp;
    private String userId;

    @Override // android.os.Parcelable
    public int describeContents() {
        return 0;
    }

    @Override // android.os.Parcelable
    public void writeToParcel(Parcel dest, int flags) {
        dest.writeString(this.targetId);
        dest.writeString(this.channelId);
        dest.writeLong(this.timestamp);
        dest.writeInt(this.changedType);
        dest.writeString(this.userId);
        dest.writeInt(this.channelType);
    }

    public void readFromParcel(Parcel source) {
        this.targetId = source.readString();
        this.channelId = source.readString();
        this.timestamp = source.readLong();
        this.changedType = source.readInt();
        this.userId = source.readString();
        this.channelType = source.readInt();
    }

    public ChangedChannelInfo() {
    }

    protected ChangedChannelInfo(Parcel in) {
        this.targetId = in.readString();
        this.channelId = in.readString();
        this.timestamp = in.readLong();
        this.changedType = in.readInt();
        this.userId = in.readString();
        this.channelType = in.readInt();
    }

    public String getTargetId() {
        return this.targetId;
    }

    public void setTargetId(String targetId) {
        this.targetId = targetId;
    }

    public String getChannelId() {
        return this.channelId;
    }

    public void setChannelId(String channelId) {
        this.channelId = channelId;
    }

    public long getTimestamp() {
        return this.timestamp;
    }

    public void setTimestamp(long timestamp) {
        this.timestamp = timestamp;
    }

    public int getChangedType() {
        return this.changedType;
    }

    public void setChangedType(int changedType) {
        this.changedType = changedType;
    }

    public String getUserId() {
        return this.userId;
    }

    public void setUserId(String userId) {
        this.userId = userId;
    }

    public int getChannelType() {
        return this.channelType;
    }

    public void setChannelType(int channelType) {
        this.channelType = channelType;
    }

    public String toString() {
        return "ChangedChannelInfo{targetId='" + this.targetId + "', channelId='" + this.channelId + "', timestamp=" + this.timestamp + ", changedType=" + this.changedType + ", userId='" + this.userId + "', channelType=" + this.channelType + '}';
    }
}
