package io.rong.imlib.model;

import android.os.Parcel;
import android.os.Parcelable;

/* loaded from: classes3.dex */
public class GroupMessageDeliverInfo implements Parcelable {
    public static final Parcelable.Creator<GroupMessageDeliverInfo> CREATOR = new Parcelable.Creator<GroupMessageDeliverInfo>() { // from class: io.rong.imlib.model.GroupMessageDeliverInfo.1
        /* JADX WARN: Can't rename method to resolve collision */
        @Override // android.os.Parcelable.Creator
        public GroupMessageDeliverInfo createFromParcel(Parcel source) {
            return new GroupMessageDeliverInfo(source);
        }

        /* JADX WARN: Can't rename method to resolve collision */
        @Override // android.os.Parcelable.Creator
        public GroupMessageDeliverInfo[] newArray(int size) {
            return new GroupMessageDeliverInfo[size];
        }
    };
    private int deliverCount;
    private String messageUId;

    @Override // android.os.Parcelable
    public int describeContents() {
        return 0;
    }

    public String getMessageUId() {
        return this.messageUId;
    }

    public void setMessageUId(String messageUId) {
        this.messageUId = messageUId;
    }

    public int getDeliverCount() {
        return this.deliverCount;
    }

    public void setDeliverCount(int deliverCount) {
        this.deliverCount = deliverCount;
    }

    @Override // android.os.Parcelable
    public void writeToParcel(Parcel dest, int flags) {
        dest.writeString(this.messageUId);
        dest.writeInt(this.deliverCount);
    }

    public void readFromParcel(Parcel source) {
        this.messageUId = source.readString();
        this.deliverCount = source.readInt();
    }

    public GroupMessageDeliverInfo() {
    }

    protected GroupMessageDeliverInfo(Parcel in) {
        this.messageUId = in.readString();
        this.deliverCount = in.readInt();
    }
}
