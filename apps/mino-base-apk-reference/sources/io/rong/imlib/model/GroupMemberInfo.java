package io.rong.imlib.model;

import android.os.Parcel;
import android.os.Parcelable;
import io.rong.common.ParcelUtils;

/* loaded from: classes3.dex */
public class GroupMemberInfo implements Parcelable {
    public static final Parcelable.Creator<GroupMemberInfo> CREATOR = new Parcelable.Creator<GroupMemberInfo>() { // from class: io.rong.imlib.model.GroupMemberInfo.1
        /* JADX WARN: Can't rename method to resolve collision */
        @Override // android.os.Parcelable.Creator
        public GroupMemberInfo createFromParcel(Parcel source) {
            return new GroupMemberInfo(source);
        }

        /* JADX WARN: Can't rename method to resolve collision */
        @Override // android.os.Parcelable.Creator
        public GroupMemberInfo[] newArray(int size) {
            return new GroupMemberInfo[size];
        }
    };
    private String extra;
    private boolean isRobot;
    private long joinedTime;
    private String name;
    private String nickname;
    private String portraitUri;
    private GroupMemberRole role;
    private String userId;

    @Override // android.os.Parcelable
    public int describeContents() {
        return 0;
    }

    public GroupMemberInfo() {
    }

    public GroupMemberInfo(String userId, String name) {
        this.userId = userId;
        this.name = name;
    }

    public String getUserId() {
        return this.userId;
    }

    public void setUserId(String userId) {
        this.userId = userId;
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

    public String getNickname() {
        return this.nickname;
    }

    public void setNickname(String nickname) {
        this.nickname = nickname;
    }

    public String getExtra() {
        return this.extra;
    }

    public void setExtra(String extra) {
        this.extra = extra;
    }

    public GroupMemberRole getRole() {
        return this.role;
    }

    public void setRole(GroupMemberRole role) {
        this.role = role;
    }

    public long getJoinedTime() {
        return this.joinedTime;
    }

    public void setJoinedTime(long joinedTime) {
        this.joinedTime = joinedTime;
    }

    public boolean isRobot() {
        return this.isRobot;
    }

    public void setRobot(boolean robot) {
        this.isRobot = robot;
    }

    public GroupMemberInfo(Parcel in) {
        setUserId(ParcelUtils.readFromParcel(in));
        setName(ParcelUtils.readFromParcel(in));
        setPortraitUri(ParcelUtils.readFromParcel(in));
        setNickname(ParcelUtils.readFromParcel(in));
        setExtra(ParcelUtils.readFromParcel(in));
        setRole(GroupMemberRole.ordinalOf(ParcelUtils.readIntFromParcel(in).intValue()));
        setJoinedTime(ParcelUtils.readLongFromParcel(in).longValue());
        setRobot(ParcelUtils.readIntFromParcel(in).intValue() == 1);
    }

    @Override // android.os.Parcelable
    public void writeToParcel(Parcel parcel, int i) {
        ParcelUtils.writeToParcel(parcel, getUserId());
        ParcelUtils.writeToParcel(parcel, getName());
        ParcelUtils.writeToParcel(parcel, getPortraitUri());
        ParcelUtils.writeToParcel(parcel, getNickname());
        ParcelUtils.writeToParcel(parcel, getExtra());
        ParcelUtils.writeToParcel(parcel, Integer.valueOf(getRole() != null ? getRole().ordinal() : -1));
        ParcelUtils.writeToParcel(parcel, Long.valueOf(getJoinedTime()));
        ParcelUtils.writeToParcel(parcel, Integer.valueOf(isRobot() ? 1 : 0));
    }

    public String toString() {
        return "GroupMemberInfo{userId='" + this.userId + "', name='" + this.name + "', portraitUri='" + this.portraitUri + "', nickname='" + this.nickname + "', extra='" + this.extra + "', role=" + this.role + ", joinedTime=" + this.joinedTime + ", isRobot=" + this.isRobot + '}';
    }
}
