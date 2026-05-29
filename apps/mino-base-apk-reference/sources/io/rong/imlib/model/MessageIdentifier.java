package io.rong.imlib.model;

import android.os.Parcel;
import android.os.Parcelable;
import io.rong.common.ParcelUtils;

/* loaded from: classes3.dex */
public class MessageIdentifier implements Parcelable {
    public static final Parcelable.Creator<MessageIdentifier> CREATOR = new Parcelable.Creator<MessageIdentifier>() { // from class: io.rong.imlib.model.MessageIdentifier.1
        /* JADX WARN: Can't rename method to resolve collision */
        @Override // android.os.Parcelable.Creator
        public MessageIdentifier createFromParcel(Parcel in) {
            return new MessageIdentifier(in);
        }

        /* JADX WARN: Can't rename method to resolve collision */
        @Override // android.os.Parcelable.Creator
        public MessageIdentifier[] newArray(int size) {
            return new MessageIdentifier[size];
        }
    };
    private ConversationIdentifier identifier;
    private String messageUId;

    @Override // android.os.Parcelable
    public int describeContents() {
        return 0;
    }

    public MessageIdentifier() {
    }

    public MessageIdentifier(ConversationIdentifier identifier, String messageUId) {
        this.identifier = identifier;
        this.messageUId = messageUId;
    }

    protected MessageIdentifier(Parcel in) {
        this.identifier = (ConversationIdentifier) ParcelUtils.readFromParcel(in, ConversationIdentifier.class);
        this.messageUId = in.readString();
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

    @Override // android.os.Parcelable
    public void writeToParcel(Parcel dest, int flags) {
        ParcelUtils.writeToParcel(dest, this.identifier);
        dest.writeString(this.messageUId);
    }

    public String toString() {
        return "MessageIdentifier{identifier=" + this.identifier + ", messageUId='" + this.messageUId + "'}";
    }
}
