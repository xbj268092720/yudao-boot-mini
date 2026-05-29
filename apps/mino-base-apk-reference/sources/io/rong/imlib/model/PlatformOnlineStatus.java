package io.rong.imlib.model;

import android.os.Parcel;
import android.os.Parcelable;

/* loaded from: classes3.dex */
public class PlatformOnlineStatus implements Parcelable {
    public static final Parcelable.Creator<PlatformOnlineStatus> CREATOR = new Parcelable.Creator<PlatformOnlineStatus>() { // from class: io.rong.imlib.model.PlatformOnlineStatus.1
        /* JADX WARN: Can't rename method to resolve collision */
        @Override // android.os.Parcelable.Creator
        public PlatformOnlineStatus createFromParcel(Parcel in) {
            return new PlatformOnlineStatus(in);
        }

        /* JADX WARN: Can't rename method to resolve collision */
        @Override // android.os.Parcelable.Creator
        public PlatformOnlineStatus[] newArray(int size) {
            return new PlatformOnlineStatus[size];
        }
    };
    private boolean isOnline;
    private Platform platform;
    private long updateTime;

    @Override // android.os.Parcelable
    public int describeContents() {
        return 0;
    }

    public PlatformOnlineStatus(boolean isOnline, Platform platform, long updateTime) {
        this.isOnline = isOnline;
        this.platform = platform;
        this.updateTime = updateTime;
    }

    protected PlatformOnlineStatus(Parcel in) {
        this.isOnline = in.readByte() != 0;
        this.updateTime = in.readLong();
        this.platform = Platform.valueOf(in.readInt());
    }

    @Override // android.os.Parcelable
    public void writeToParcel(Parcel parcel, int i) {
        parcel.writeByte(this.isOnline ? (byte) 1 : (byte) 0);
        parcel.writeLong(this.updateTime);
        parcel.writeInt(this.platform.getValue());
    }

    public boolean isOnline() {
        return this.isOnline;
    }

    public Platform getPlatform() {
        return this.platform;
    }

    public long getUpdateTime() {
        return this.updateTime;
    }

    public String toString() {
        return "PlatformOnlineStatus{isOnline=" + this.isOnline + ", platform=" + this.platform + ", updateTime=" + this.updateTime + '}';
    }
}
