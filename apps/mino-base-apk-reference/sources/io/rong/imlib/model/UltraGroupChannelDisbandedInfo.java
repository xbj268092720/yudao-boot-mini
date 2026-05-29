package io.rong.imlib.model;

import android.os.Parcel;
import android.os.Parcelable;
import io.rong.imlib.IRongCoreEnum;

/* loaded from: classes3.dex */
public class UltraGroupChannelDisbandedInfo implements Parcelable {
    public static final Parcelable.Creator<UltraGroupChannelDisbandedInfo> CREATOR = new Parcelable.Creator<UltraGroupChannelDisbandedInfo>() { // from class: io.rong.imlib.model.UltraGroupChannelDisbandedInfo.1
        /* JADX WARN: Can't rename method to resolve collision */
        @Override // android.os.Parcelable.Creator
        public UltraGroupChannelDisbandedInfo createFromParcel(Parcel source) {
            return new UltraGroupChannelDisbandedInfo(source);
        }

        /* JADX WARN: Can't rename method to resolve collision */
        @Override // android.os.Parcelable.Creator
        public UltraGroupChannelDisbandedInfo[] newArray(int size) {
            return new UltraGroupChannelDisbandedInfo[size];
        }
    };
    private UltraGroupChannelChangeInfo changeInfo;
    private IRongCoreEnum.UltraGroupChannelType channelType;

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

    public IRongCoreEnum.UltraGroupChannelType getChannelType() {
        return this.channelType;
    }

    public void setChannelType(IRongCoreEnum.UltraGroupChannelType channelType) {
        this.channelType = channelType;
    }

    @Override // android.os.Parcelable
    public void writeToParcel(Parcel dest, int flags) {
        dest.writeParcelable(this.changeInfo, flags);
        IRongCoreEnum.UltraGroupChannelType ultraGroupChannelType = this.channelType;
        dest.writeInt(ultraGroupChannelType == null ? -1 : ultraGroupChannelType.getValue());
    }

    public void readFromParcel(Parcel source) {
        this.changeInfo = (UltraGroupChannelChangeInfo) source.readParcelable(UltraGroupChannelChangeInfo.class.getClassLoader());
        int i = source.readInt();
        this.channelType = i == -1 ? null : IRongCoreEnum.UltraGroupChannelType.valueOf(i);
    }

    public UltraGroupChannelDisbandedInfo() {
    }

    protected UltraGroupChannelDisbandedInfo(Parcel in) {
        this.changeInfo = (UltraGroupChannelChangeInfo) in.readParcelable(UltraGroupChannelChangeInfo.class.getClassLoader());
        int i = in.readInt();
        this.channelType = i == -1 ? null : IRongCoreEnum.UltraGroupChannelType.valueOf(i);
    }
}
