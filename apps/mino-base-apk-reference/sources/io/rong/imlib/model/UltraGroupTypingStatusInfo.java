package io.rong.imlib.model;

import android.os.Parcel;
import android.os.Parcelable;
import io.rong.imlib.IRongCoreEnum;

/* loaded from: classes3.dex */
public class UltraGroupTypingStatusInfo implements Parcelable {
    public static final Parcelable.Creator<UltraGroupTypingStatusInfo> CREATOR = new Parcelable.Creator<UltraGroupTypingStatusInfo>() { // from class: io.rong.imlib.model.UltraGroupTypingStatusInfo.1
        /* JADX WARN: Can't rename method to resolve collision */
        @Override // android.os.Parcelable.Creator
        public UltraGroupTypingStatusInfo createFromParcel(Parcel in) {
            return new UltraGroupTypingStatusInfo(in);
        }

        /* JADX WARN: Can't rename method to resolve collision */
        @Override // android.os.Parcelable.Creator
        public UltraGroupTypingStatusInfo[] newArray(int size) {
            return new UltraGroupTypingStatusInfo[size];
        }
    };
    private String channelId;
    private IRongCoreEnum.UltraGroupTypingStatus status;
    private String targetId;
    private long timestamp;
    private String userId;
    private int userNums;

    @Override // android.os.Parcelable
    public int describeContents() {
        return 0;
    }

    public UltraGroupTypingStatusInfo() {
    }

    protected UltraGroupTypingStatusInfo(Parcel in) {
        this.targetId = in.readString();
        this.channelId = in.readString();
        this.userId = in.readString();
        this.status = IRongCoreEnum.UltraGroupTypingStatus.valueOf(in.readInt());
        this.timestamp = in.readLong();
        this.userNums = in.readInt();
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

    public String getUserId() {
        return this.userId;
    }

    public void setUserId(String userId) {
        this.userId = userId;
    }

    public IRongCoreEnum.UltraGroupTypingStatus getStatus() {
        return this.status;
    }

    public void setStatus(int status) {
        this.status = IRongCoreEnum.UltraGroupTypingStatus.valueOf(status);
    }

    public long getTimestamp() {
        return this.timestamp;
    }

    public void setTimestamp(long timestamp) {
        this.timestamp = timestamp;
    }

    public int getUserNums() {
        return this.userNums;
    }

    public void setUserNums(int userNums) {
        this.userNums = userNums;
    }

    @Override // android.os.Parcelable
    public void writeToParcel(Parcel dest, int flags) {
        dest.writeString(this.targetId);
        dest.writeString(this.channelId);
        dest.writeString(this.userId);
        dest.writeInt(this.status.getType());
        dest.writeLong(this.timestamp);
        dest.writeInt(this.userNums);
    }

    public String toString() {
        return "UltraGroupTypingStatusInfo{targetId='" + this.targetId + "', channelId='" + this.channelId + "', userId='" + this.userId + "', status=" + this.status + ", timestamp=" + this.timestamp + ", userNums=" + this.userNums + '}';
    }
}
