package io.rong.imlib.params;

import android.os.Parcel;
import android.os.Parcelable;
import io.rong.common.ParcelUtils;
import io.rong.imlib.model.ConversationIdentifier;
import java.util.List;

/* loaded from: classes3.dex */
public class RefreshReferenceMessageParams implements Parcelable {
    public static final Parcelable.Creator<RefreshReferenceMessageParams> CREATOR = new Parcelable.Creator<RefreshReferenceMessageParams>() { // from class: io.rong.imlib.params.RefreshReferenceMessageParams.1
        /* JADX WARN: Can't rename method to resolve collision */
        @Override // android.os.Parcelable.Creator
        public RefreshReferenceMessageParams createFromParcel(Parcel in) {
            return new RefreshReferenceMessageParams(in);
        }

        /* JADX WARN: Can't rename method to resolve collision */
        @Override // android.os.Parcelable.Creator
        public RefreshReferenceMessageParams[] newArray(int size) {
            return new RefreshReferenceMessageParams[size];
        }
    };
    private ConversationIdentifier conversationIdentifier;
    private List<String> messageUIds;

    @Override // android.os.Parcelable
    public int describeContents() {
        return 0;
    }

    public RefreshReferenceMessageParams(ConversationIdentifier conversationIdentifier, List<String> messageUIds) {
        this.conversationIdentifier = conversationIdentifier;
        this.messageUIds = messageUIds;
    }

    public ConversationIdentifier getConversationIdentifier() {
        return this.conversationIdentifier;
    }

    public List<String> getMessageUIds() {
        return this.messageUIds;
    }

    public void setConversationIdentifier(ConversationIdentifier conversationIdentifier) {
        this.conversationIdentifier = conversationIdentifier;
    }

    public void setMessageUIds(List<String> messageUIds) {
        this.messageUIds = messageUIds;
    }

    protected RefreshReferenceMessageParams(Parcel in) {
        this.conversationIdentifier = (ConversationIdentifier) ParcelUtils.readFromParcel(in, ConversationIdentifier.class);
        this.messageUIds = ParcelUtils.readListFromParcel(in, String.class);
    }

    @Override // android.os.Parcelable
    public void writeToParcel(Parcel dest, int flags) {
        ParcelUtils.writeToParcel(dest, this.conversationIdentifier);
        ParcelUtils.writeListToParcel(dest, this.messageUIds);
    }

    public String toString() {
        return "RefreshReferenceMessageParams{conversationIdentifier=" + this.conversationIdentifier + ", messageUIds=" + this.messageUIds + '}';
    }
}
