package io.rong.imlib.model;

import android.os.Parcel;
import android.os.Parcelable;

/* loaded from: classes3.dex */
public class UltraGroupChannelUserKickedInfo implements Parcelable {
    public static final Parcelable.Creator<UltraGroupChannelUserKickedInfo> CREATOR = new Parcelable.Creator<UltraGroupChannelUserKickedInfo>() { // from class: io.rong.imlib.model.UltraGroupChannelUserKickedInfo.1
        /* JADX WARN: Can't rename method to resolve collision */
        @Override // android.os.Parcelable.Creator
        public UltraGroupChannelUserKickedInfo createFromParcel(Parcel source) {
            return new UltraGroupChannelUserKickedInfo(source);
        }

        /* JADX WARN: Can't rename method to resolve collision */
        @Override // android.os.Parcelable.Creator
        public UltraGroupChannelUserKickedInfo[] newArray(int size) {
            return new UltraGroupChannelUserKickedInfo[size];
        }
    };
    private UltraGroupChannelChangeInfo changeInfo;
    private String userId;

    @Override // android.os.Parcelable
    public int describeContents() {
        return 0;
    }

    public UltraGroupChannelChangeInfo getChangeInfo() {
        return this.changeInfo;
    }

    public void setChangeInfo(UltraGroupChannelChangeInfo changeInfo) {
        this.changeInfo = changeInfo;
    }

    public String getUserId() {
        return this.userId;
    }

    public void setUserId(String userId) {
        this.userId = userId;
    }

    @Override // android.os.Parcelable
    public void writeToParcel(Parcel dest, int flags) {
        dest.writeParcelable(this.changeInfo, flags);
        dest.writeString(this.userId);
    }

    public void readFromParcel(Parcel source) {
        this.changeInfo = (UltraGroupChannelChangeInfo) source.readParcelable(UltraGroupChannelChangeInfo.class.getClassLoader());
        this.userId = source.readString();
    }

    public UltraGroupChannelUserKickedInfo() {
    }

    protected UltraGroupChannelUserKickedInfo(Parcel in) {
        this.changeInfo = (UltraGroupChannelChangeInfo) in.readParcelable(UltraGroupChannelChangeInfo.class.getClassLoader());
        this.userId = in.readString();
    }
}
