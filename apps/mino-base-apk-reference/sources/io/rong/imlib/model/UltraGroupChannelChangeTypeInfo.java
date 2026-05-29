package io.rong.imlib.model;

import android.os.Parcel;
import android.os.Parcelable;
import io.rong.imlib.IRongCoreEnum;

/* loaded from: classes3.dex */
public class UltraGroupChannelChangeTypeInfo implements Parcelable {
    public static final Parcelable.Creator<UltraGroupChannelChangeTypeInfo> CREATOR = new Parcelable.Creator<UltraGroupChannelChangeTypeInfo>() { // from class: io.rong.imlib.model.UltraGroupChannelChangeTypeInfo.1
        /* JADX WARN: Can't rename method to resolve collision */
        @Override // android.os.Parcelable.Creator
        public UltraGroupChannelChangeTypeInfo createFromParcel(Parcel source) {
            return new UltraGroupChannelChangeTypeInfo(source);
        }

        /* JADX WARN: Can't rename method to resolve collision */
        @Override // android.os.Parcelable.Creator
        public UltraGroupChannelChangeTypeInfo[] newArray(int size) {
            return new UltraGroupChannelChangeTypeInfo[size];
        }
    };
    private UltraGroupChannelChangeInfo changeInfo;
    private IRongCoreEnum.UltraGroupChannelChangeType changeType;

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

    public IRongCoreEnum.UltraGroupChannelChangeType getChangeType() {
        return this.changeType;
    }

    public void setChangeType(IRongCoreEnum.UltraGroupChannelChangeType changeType) {
        this.changeType = changeType;
    }

    @Override // android.os.Parcelable
    public void writeToParcel(Parcel dest, int flags) {
        dest.writeParcelable(this.changeInfo, flags);
        IRongCoreEnum.UltraGroupChannelChangeType ultraGroupChannelChangeType = this.changeType;
        dest.writeInt(ultraGroupChannelChangeType == null ? -1 : ultraGroupChannelChangeType.getValue());
    }

    public void readFromParcel(Parcel source) {
        this.changeInfo = (UltraGroupChannelChangeInfo) source.readParcelable(UltraGroupChannelChangeInfo.class.getClassLoader());
        int i = source.readInt();
        this.changeType = i == -1 ? null : IRongCoreEnum.UltraGroupChannelChangeType.valueOf(i);
    }

    public UltraGroupChannelChangeTypeInfo() {
    }

    protected UltraGroupChannelChangeTypeInfo(Parcel in) {
        this.changeInfo = (UltraGroupChannelChangeInfo) in.readParcelable(UltraGroupChannelChangeInfo.class.getClassLoader());
        int i = in.readInt();
        this.changeType = i == -1 ? null : IRongCoreEnum.UltraGroupChannelChangeType.valueOf(i);
    }
}
