package io.rong.imlib.params;

import android.os.Parcel;
import android.os.Parcelable;
import io.rong.imlib.model.ConversationIdentifier;
import java.util.List;

/* loaded from: classes3.dex */
public class ConversationBatchDeletionParams implements Parcelable {
    public static final Parcelable.Creator<ConversationBatchDeletionParams> CREATOR = new Parcelable.Creator<ConversationBatchDeletionParams>() { // from class: io.rong.imlib.params.ConversationBatchDeletionParams.1
        /* JADX WARN: Can't rename method to resolve collision */
        @Override // android.os.Parcelable.Creator
        public ConversationBatchDeletionParams createFromParcel(Parcel in) {
            return new ConversationBatchDeletionParams(in);
        }

        /* JADX WARN: Can't rename method to resolve collision */
        @Override // android.os.Parcelable.Creator
        public ConversationBatchDeletionParams[] newArray(int size) {
            return new ConversationBatchDeletionParams[size];
        }
    };
    private boolean deleteMessages;
    private boolean deleteRemotely;
    private List<ConversationIdentifier> identifiers;

    @Override // android.os.Parcelable
    public int describeContents() {
        return 0;
    }

    public ConversationBatchDeletionParams() {
    }

    public ConversationBatchDeletionParams(List<ConversationIdentifier> identifiers) {
        this.identifiers = identifiers;
    }

    public ConversationBatchDeletionParams(List<ConversationIdentifier> identifiers, boolean deleteRemotely, boolean deleteMessages) {
        this.identifiers = identifiers;
        this.deleteRemotely = deleteRemotely;
        this.deleteMessages = deleteMessages;
    }

    protected ConversationBatchDeletionParams(Parcel in) {
        this.identifiers = in.createTypedArrayList(ConversationIdentifier.CREATOR);
        this.deleteRemotely = in.readByte() != 0;
        this.deleteMessages = in.readByte() != 0;
    }

    @Override // android.os.Parcelable
    public void writeToParcel(Parcel parcel, int i) {
        parcel.writeTypedList(this.identifiers);
        parcel.writeByte(this.deleteRemotely ? (byte) 1 : (byte) 0);
        parcel.writeByte(this.deleteMessages ? (byte) 1 : (byte) 0);
    }

    public List<ConversationIdentifier> getIdentifiers() {
        return this.identifiers;
    }

    public void setIdentifiers(List<ConversationIdentifier> identifiers) {
        this.identifiers = identifiers;
    }

    public boolean isDeleteRemotely() {
        return this.deleteRemotely;
    }

    public void setDeleteRemotely(boolean deleteRemotely) {
        this.deleteRemotely = deleteRemotely;
    }

    public boolean isDeleteMessages() {
        return this.deleteMessages;
    }

    public void setDeleteMessages(boolean deleteMessages) {
        this.deleteMessages = deleteMessages;
    }

    public String toString() {
        return "ConversationBatchDeletionParams{identifiers=" + this.identifiers + ", deleteRemotely=" + this.deleteRemotely + ", deleteMessages=" + this.deleteMessages + '}';
    }
}
