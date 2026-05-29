package io.rong.imlib.model;

import android.os.Parcel;
import android.os.Parcelable;
import io.rong.common.ParcelUtils;

/* loaded from: classes3.dex */
public class ReadReceiptInfoV5 implements Parcelable {
    public static final Parcelable.Creator<ReadReceiptInfoV5> CREATOR = new Parcelable.Creator<ReadReceiptInfoV5>() { // from class: io.rong.imlib.model.ReadReceiptInfoV5.1
        /* JADX WARN: Can't rename method to resolve collision */
        @Override // android.os.Parcelable.Creator
        public ReadReceiptInfoV5 createFromParcel(Parcel in) {
            return new ReadReceiptInfoV5(in);
        }

        /* JADX WARN: Can't rename method to resolve collision */
        @Override // android.os.Parcelable.Creator
        public ReadReceiptInfoV5[] newArray(int size) {
            return new ReadReceiptInfoV5[size];
        }
    };
    protected ConversationIdentifier identifier;
    protected String messageUId;
    protected int readCount;
    protected int totalCount;
    protected int unreadCount;

    @Override // android.os.Parcelable
    public int describeContents() {
        return 0;
    }

    public ReadReceiptInfoV5() {
    }

    protected ReadReceiptInfoV5(Parcel in) {
        this.identifier = (ConversationIdentifier) ParcelUtils.readFromParcel(in, ConversationIdentifier.class);
        this.messageUId = in.readString();
        this.unreadCount = in.readInt();
        this.readCount = in.readInt();
        this.totalCount = in.readInt();
    }

    @Override // android.os.Parcelable
    public void writeToParcel(Parcel dest, int flags) {
        ParcelUtils.writeToParcel(dest, this.identifier);
        dest.writeString(this.messageUId);
        dest.writeInt(this.unreadCount);
        dest.writeInt(this.readCount);
        dest.writeInt(this.totalCount);
    }

    public ConversationIdentifier getIdentifier() {
        return this.identifier;
    }

    public void setIdentifier(ConversationIdentifier identifier) {
        this.identifier = identifier;
    }

    public String getMessageUId() {
        return this.messageUId;
    }

    public void setMessageUId(String messageUId) {
        this.messageUId = messageUId;
    }

    public int getUnreadCount() {
        return this.unreadCount;
    }

    public void setUnreadCount(int unreadCount) {
        this.unreadCount = unreadCount;
    }

    public int getTotalCount() {
        return this.totalCount;
    }

    public void setTotalCount(int totalCount) {
        this.totalCount = totalCount;
    }

    public int getReadCount() {
        return this.readCount;
    }

    public void setReadCount(int readCount) {
        this.readCount = readCount;
    }

    public String toString() {
        return "ReadReceiptInfoV5{messageUId='" + this.messageUId + "', unreadCount=" + this.unreadCount + ", readCount=" + this.readCount + ", totalCount=" + this.totalCount + '}';
    }
}
