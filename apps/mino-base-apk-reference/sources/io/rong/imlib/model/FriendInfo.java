package io.rong.imlib.model;

import android.os.Parcel;
import android.os.Parcelable;
import io.rong.common.ParcelUtils;
import java.util.HashMap;
import java.util.Map;

/* loaded from: classes3.dex */
public class FriendInfo implements Parcelable {
    public static final Parcelable.Creator<FriendInfo> CREATOR = new Parcelable.Creator<FriendInfo>() { // from class: io.rong.imlib.model.FriendInfo.1
        /* JADX WARN: Can't rename method to resolve collision */
        @Override // android.os.Parcelable.Creator
        public FriendInfo createFromParcel(Parcel source) {
            return new FriendInfo(source);
        }

        /* JADX WARN: Can't rename method to resolve collision */
        @Override // android.os.Parcelable.Creator
        public FriendInfo[] newArray(int size) {
            return new FriendInfo[size];
        }
    };
    private long addTime;
    private DirectionType directionType;
    private HashMap<String, String> extProfile;
    private String name;
    private String portraitUri;
    private String remark;
    private String userId;

    @Override // android.os.Parcelable
    public int describeContents() {
        return 0;
    }

    public FriendInfo() {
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

    public String getRemark() {
        return this.remark;
    }

    public void setRemark(String remark) {
        this.remark = remark;
    }

    public HashMap<String, String> getExtProfile() {
        return this.extProfile;
    }

    public void setExtProfile(HashMap<String, String> extProfile) {
        this.extProfile = extProfile;
    }

    public long getAddTime() {
        return this.addTime;
    }

    public void setAddTime(long addTime) {
        this.addTime = addTime;
    }

    public DirectionType getDirectionType() {
        return this.directionType;
    }

    public void setDirectionType(DirectionType directionType) {
        this.directionType = directionType;
    }

    public FriendInfo(Parcel in) {
        setUserId(ParcelUtils.readFromParcel(in));
        setName(ParcelUtils.readFromParcel(in));
        setPortraitUri(ParcelUtils.readFromParcel(in));
        setRemark(ParcelUtils.readFromParcel(in));
        Map mapFromParcel = ParcelUtils.readMapFromParcel(in);
        setExtProfile(mapFromParcel != null ? (HashMap) mapFromParcel : null);
        setAddTime(ParcelUtils.readLongFromParcel(in).longValue());
        setDirectionType(DirectionType.valueOf(ParcelUtils.readIntFromParcel(in).intValue()));
    }

    @Override // android.os.Parcelable
    public void writeToParcel(Parcel dest, int flags) {
        ParcelUtils.writeToParcel(dest, getUserId());
        ParcelUtils.writeToParcel(dest, getName());
        ParcelUtils.writeToParcel(dest, getPortraitUri());
        ParcelUtils.writeToParcel(dest, getRemark());
        ParcelUtils.writeToParcel(dest, getExtProfile());
        ParcelUtils.writeToParcel(dest, Long.valueOf(getAddTime()));
        DirectionType directionType = this.directionType;
        ParcelUtils.writeToParcel(dest, Integer.valueOf(directionType != null ? directionType.getValue() : -1));
    }

    public String toString() {
        return "FriendInfo{userId='" + this.userId + "', name='" + this.name + "', portraitUri='" + this.portraitUri + "', remark='" + this.remark + "', extProfile=" + this.extProfile + ", addTime=" + this.addTime + ", directionType=" + this.directionType + '}';
    }
}
