package io.rong.imlib.model;

import android.os.Parcel;
import android.os.Parcelable;
import io.rong.common.ParcelUtils;
import java.util.List;

/* loaded from: classes3.dex */
public class ReadReceiptResponseV5 implements Parcelable {
    public static final Parcelable.Creator<ReadReceiptResponseV5> CREATOR = new Parcelable.Creator<ReadReceiptResponseV5>() { // from class: io.rong.imlib.model.ReadReceiptResponseV5.1
        /* JADX WARN: Can't rename method to resolve collision */
        @Override // android.os.Parcelable.Creator
        public ReadReceiptResponseV5 createFromParcel(Parcel in) {
            return new ReadReceiptResponseV5(in);
        }

        /* JADX WARN: Can't rename method to resolve collision */
        @Override // android.os.Parcelable.Creator
        public ReadReceiptResponseV5[] newArray(int size) {
            return new ReadReceiptResponseV5[size];
        }
    };
    protected ConversationIdentifier identifier;
    protected String messageUId;
    protected int readCount;
    protected int totalCount;
    protected int unreadCount;
    protected List<ReadReceiptUser> users;

    @Override // android.os.Parcelable
    public int describeContents() {
        return 0;
    }

    public ReadReceiptResponseV5() {
    }

    protected ReadReceiptResponseV5(Parcel in) {
        this.identifier = (ConversationIdentifier) ParcelUtils.readFromParcel(in, ConversationIdentifier.class);
        this.messageUId = in.readString();
        this.users = in.createTypedArrayList(ReadReceiptUser.CREATOR);
        this.readCount = in.readInt();
        this.unreadCount = in.readInt();
        this.totalCount = in.readInt();
    }

    @Override // android.os.Parcelable
    public void writeToParcel(Parcel dest, int flags) {
        ParcelUtils.writeToParcel(dest, this.identifier);
        dest.writeString(this.messageUId);
        dest.writeTypedList(this.users);
        dest.writeInt(this.readCount);
        dest.writeInt(this.unreadCount);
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

    public List<ReadReceiptUser> getUsers() {
        return this.users;
    }

    public void setUsers(List<ReadReceiptUser> users) {
        this.users = users;
    }

    public void setReadCount(int readCount) {
        this.readCount = readCount;
    }

    public int getReadCount() {
        return this.readCount;
    }

    public int getUnreadCount() {
        return this.unreadCount;
    }

    public void setUnreadCount(int unreadCount) {
        this.unreadCount = unreadCount;
    }

    public void setTotalCount(int totalCount) {
        this.totalCount = totalCount;
    }

    public int getTotalCount() {
        return this.totalCount;
    }

    public String toString() {
        return "ReadReceiptResponseV5{identifier=" + this.identifier + ", messageUId='" + this.messageUId + "', users=" + this.users + ", readCount=" + this.readCount + ", unreadCount=" + this.unreadCount + ", totalCount=" + this.totalCount + '}';
    }
}
