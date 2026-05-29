package io.rong.imlib.model;

import android.os.Parcel;
import android.os.Parcelable;
import io.rong.common.ParcelUtils;

/* loaded from: classes3.dex */
public class FriendApplicationInfo implements Parcelable {
    public static final Parcelable.Creator<FriendApplicationInfo> CREATOR = new Parcelable.Creator<FriendApplicationInfo>() { // from class: io.rong.imlib.model.FriendApplicationInfo.1
        /* JADX WARN: Can't rename method to resolve collision */
        @Override // android.os.Parcelable.Creator
        public FriendApplicationInfo createFromParcel(Parcel source) {
            return new FriendApplicationInfo(source);
        }

        /* JADX WARN: Can't rename method to resolve collision */
        @Override // android.os.Parcelable.Creator
        public FriendApplicationInfo[] newArray(int size) {
            return new FriendApplicationInfo[size];
        }
    };
    private FriendApplicationStatus applicationStatus;
    private FriendApplicationType applicationType;
    private String extra;
    private String name;
    private long operationTime;
    private String portraitUri;
    private String userId;

    @Override // android.os.Parcelable
    public int describeContents() {
        return 0;
    }

    public FriendApplicationInfo() {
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

    public FriendApplicationType getApplicationType() {
        return this.applicationType;
    }

    public void setApplicationType(FriendApplicationType applicationType) {
        this.applicationType = applicationType;
    }

    public FriendApplicationStatus getApplicationStatus() {
        return this.applicationStatus;
    }

    public void setApplicationStatus(FriendApplicationStatus applicationStatus) {
        this.applicationStatus = applicationStatus;
    }

    public long getOperationTime() {
        return this.operationTime;
    }

    public void setOperationTime(long operationTime) {
        this.operationTime = operationTime;
    }

    public String getExtra() {
        return this.extra;
    }

    public void setExtra(String extra) {
        this.extra = extra;
    }

    public FriendApplicationInfo(Parcel in) {
        setUserId(ParcelUtils.readFromParcel(in));
        setName(ParcelUtils.readFromParcel(in));
        setPortraitUri(ParcelUtils.readFromParcel(in));
        setExtra(ParcelUtils.readFromParcel(in));
        setOperationTime(ParcelUtils.readLongFromParcel(in).longValue());
        setApplicationType(FriendApplicationType.valueOf(ParcelUtils.readIntFromParcel(in).intValue()));
        setApplicationStatus(FriendApplicationStatus.ordinalOf(ParcelUtils.readIntFromParcel(in).intValue()));
    }

    @Override // android.os.Parcelable
    public void writeToParcel(Parcel dest, int flags) {
        ParcelUtils.writeToParcel(dest, getUserId());
        ParcelUtils.writeToParcel(dest, getName());
        ParcelUtils.writeToParcel(dest, getPortraitUri());
        ParcelUtils.writeToParcel(dest, getExtra());
        ParcelUtils.writeToParcel(dest, Long.valueOf(getOperationTime()));
        FriendApplicationType friendApplicationType = this.applicationType;
        ParcelUtils.writeToParcel(dest, Integer.valueOf(friendApplicationType != null ? friendApplicationType.getValue() : -1));
        FriendApplicationStatus friendApplicationStatus = this.applicationStatus;
        ParcelUtils.writeToParcel(dest, Integer.valueOf(friendApplicationStatus != null ? friendApplicationStatus.ordinal() : -1));
    }
}
