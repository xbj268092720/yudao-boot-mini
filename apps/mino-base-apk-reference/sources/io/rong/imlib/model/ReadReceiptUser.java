package io.rong.imlib.model;

import android.os.Parcel;
import android.os.Parcelable;

/* loaded from: classes3.dex */
public class ReadReceiptUser implements Parcelable {
    public static final Parcelable.Creator<ReadReceiptUser> CREATOR = new Parcelable.Creator<ReadReceiptUser>() { // from class: io.rong.imlib.model.ReadReceiptUser.1
        /* JADX WARN: Can't rename method to resolve collision */
        @Override // android.os.Parcelable.Creator
        public ReadReceiptUser createFromParcel(Parcel in) {
            return new ReadReceiptUser(in);
        }

        /* JADX WARN: Can't rename method to resolve collision */
        @Override // android.os.Parcelable.Creator
        public ReadReceiptUser[] newArray(int size) {
            return new ReadReceiptUser[size];
        }
    };
    protected boolean isMentioned;
    protected long timestamp;
    protected String userId;

    @Override // android.os.Parcelable
    public int describeContents() {
        return 0;
    }

    public ReadReceiptUser() {
    }

    protected ReadReceiptUser(Parcel in) {
        this.userId = in.readString();
        this.timestamp = in.readLong();
        this.isMentioned = in.readInt() != 0;
    }

    @Override // android.os.Parcelable
    public void writeToParcel(Parcel parcel, int i) {
        parcel.writeString(this.userId);
        parcel.writeLong(this.timestamp);
        parcel.writeInt(this.isMentioned ? 1 : 0);
    }

    public String getUserId() {
        return this.userId;
    }

    public void setUserId(String userId) {
        this.userId = userId;
    }

    public long getTimestamp() {
        return this.timestamp;
    }

    public void setTimestamp(long timestamp) {
        this.timestamp = timestamp;
    }

    public boolean isMentioned() {
        return this.isMentioned;
    }

    public void setMentioned(boolean mentioned) {
        this.isMentioned = mentioned;
    }

    public String toString() {
        return "ReadReceiptUser{userId='" + this.userId + "', timestamp=" + this.timestamp + ", isMentioned=" + this.isMentioned + '}';
    }
}
