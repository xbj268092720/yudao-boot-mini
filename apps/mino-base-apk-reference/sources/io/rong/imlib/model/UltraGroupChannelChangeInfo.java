package io.rong.imlib.model;

import android.os.Parcel;
import android.os.Parcelable;

/* loaded from: classes3.dex */
public class UltraGroupChannelChangeInfo implements Parcelable {
    public static final Parcelable.Creator<UltraGroupChannelChangeInfo> CREATOR = new Parcelable.Creator<UltraGroupChannelChangeInfo>() { // from class: io.rong.imlib.model.UltraGroupChannelChangeInfo.1
        /* JADX WARN: Can't rename method to resolve collision */
        @Override // android.os.Parcelable.Creator
        public UltraGroupChannelChangeInfo createFromParcel(Parcel source) {
            return new UltraGroupChannelChangeInfo(source);
        }

        /* JADX WARN: Can't rename method to resolve collision */
        @Override // android.os.Parcelable.Creator
        public UltraGroupChannelChangeInfo[] newArray(int size) {
            return new UltraGroupChannelChangeInfo[size];
        }
    };
    private String channelId;
    private String targetId;
    private long time;

    @Override // android.os.Parcelable
    public int describeContents() {
        return 0;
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

    public long getTime() {
        return this.time;
    }

    public void setTime(long time) {
        this.time = time;
    }

    @Override // android.os.Parcelable
    public void writeToParcel(Parcel dest, int flags) {
        dest.writeString(this.targetId);
        dest.writeString(this.channelId);
        dest.writeLong(this.time);
    }

    public void readFromParcel(Parcel source) {
        this.targetId = source.readString();
        this.channelId = source.readString();
        this.time = source.readLong();
    }

    public UltraGroupChannelChangeInfo() {
    }

    protected UltraGroupChannelChangeInfo(Parcel in) {
        this.targetId = in.readString();
        this.channelId = in.readString();
        this.time = in.readLong();
    }
}
