package io.rong.imlib.model;

import android.os.Parcel;
import android.os.Parcelable;
import java.util.Arrays;

/* loaded from: classes3.dex */
public class ChangedUserGroupInfo implements Parcelable {
    public static final Parcelable.Creator<ChangedUserGroupInfo> CREATOR = new Parcelable.Creator<ChangedUserGroupInfo>() { // from class: io.rong.imlib.model.ChangedUserGroupInfo.1
        /* JADX WARN: Can't rename method to resolve collision */
        @Override // android.os.Parcelable.Creator
        public ChangedUserGroupInfo createFromParcel(Parcel in) {
            return new ChangedUserGroupInfo(in);
        }

        /* JADX WARN: Can't rename method to resolve collision */
        @Override // android.os.Parcelable.Creator
        public ChangedUserGroupInfo[] newArray(int size) {
            return new ChangedUserGroupInfo[size];
        }
    };
    private String channelId;
    private int channelType;
    private int eventType;
    private String targetId;
    private String[] userGroupId;

    @Override // android.os.Parcelable
    public int describeContents() {
        return 0;
    }

    public ChangedUserGroupInfo() {
    }

    protected ChangedUserGroupInfo(Parcel in) {
        this.eventType = in.readInt();
        this.channelType = in.readInt();
        this.targetId = in.readString();
        this.channelId = in.readString();
        this.userGroupId = in.createStringArray();
    }

    public void setEventType(int eventType) {
        this.eventType = eventType;
    }

    public void setChannelType(int channelType) {
        this.channelType = channelType;
    }

    public void setTargetId(String targetId) {
        this.targetId = targetId;
    }

    public void setChannelId(String channelId) {
        this.channelId = channelId;
    }

    public void setUserGroupId(String[] userGroupId) {
        this.userGroupId = userGroupId;
    }

    public int getEventType() {
        return this.eventType;
    }

    public int getChannelType() {
        return this.channelType;
    }

    public String getTargetId() {
        return this.targetId;
    }

    public String getChannelId() {
        return this.channelId;
    }

    public String[] getUserGroupId() {
        return this.userGroupId;
    }

    public String toString() {
        return "ChangedUserGroupInfo{eventType=" + this.eventType + ", channelType=" + this.channelType + ", targetId='" + this.targetId + "', channelId='" + this.channelId + "', userGroupId=" + Arrays.toString(this.userGroupId) + '}';
    }

    @Override // android.os.Parcelable
    public void writeToParcel(Parcel dest, int flags) {
        dest.writeInt(this.eventType);
        dest.writeInt(this.channelType);
        dest.writeString(this.targetId);
        dest.writeString(this.channelId);
        dest.writeStringArray(this.userGroupId);
    }
}
