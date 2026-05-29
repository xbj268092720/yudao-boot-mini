package io.rong.imlib.model;

import android.os.Parcel;
import android.os.Parcelable;
import android.text.TextUtils;
import io.rong.common.ParcelUtils;
import io.rong.imlib.model.Conversation;
import java.util.Objects;

/* loaded from: classes3.dex */
public class ConversationIdentifier implements Parcelable {
    public static final Parcelable.Creator<ConversationIdentifier> CREATOR = new Parcelable.Creator<ConversationIdentifier>() { // from class: io.rong.imlib.model.ConversationIdentifier.1
        /* JADX WARN: Can't rename method to resolve collision */
        @Override // android.os.Parcelable.Creator
        public ConversationIdentifier createFromParcel(Parcel in) {
            return new ConversationIdentifier(in);
        }

        /* JADX WARN: Can't rename method to resolve collision */
        @Override // android.os.Parcelable.Creator
        public ConversationIdentifier[] newArray(int size) {
            return new ConversationIdentifier[size];
        }
    };
    private String channelId;
    private boolean channelIdValid;
    private String targetId;
    private Conversation.ConversationType type;

    @Override // android.os.Parcelable
    public int describeContents() {
        return 0;
    }

    public ConversationIdentifier() {
        this.type = Conversation.ConversationType.setValue(0);
    }

    public ConversationIdentifier(Conversation.ConversationType type, String targetId) {
        Conversation.ConversationType.setValue(0);
        this.type = type;
        this.targetId = targetId;
        this.channelId = "";
        this.channelIdValid = false;
    }

    private ConversationIdentifier(Conversation.ConversationType type, String targetId, String channelId) {
        Conversation.ConversationType.setValue(0);
        this.type = type;
        this.targetId = targetId;
        this.channelId = channelId;
        this.channelIdValid = channelId != null;
    }

    public static ConversationIdentifier obtain(Conversation.ConversationType type, String targetId, String channelId) {
        return new ConversationIdentifier(type, targetId, channelId);
    }

    public static ConversationIdentifier obtainUltraGroup(String targetId, String channelId) {
        return new ConversationIdentifier(Conversation.ConversationType.ULTRA_GROUP, targetId, channelId);
    }

    public static ConversationIdentifier obtainGroup(String targetId) {
        return new ConversationIdentifier(Conversation.ConversationType.GROUP, targetId, "");
    }

    public static ConversationIdentifier obtainPrivate(String targetId) {
        return new ConversationIdentifier(Conversation.ConversationType.PRIVATE, targetId, "");
    }

    public static ConversationIdentifier obtainChatroom(String targetId) {
        return new ConversationIdentifier(Conversation.ConversationType.CHATROOM, targetId, "");
    }

    public static ConversationIdentifier obtainCustomer(String targetId) {
        return new ConversationIdentifier(Conversation.ConversationType.CUSTOMER_SERVICE, targetId, "");
    }

    public static ConversationIdentifier obtain(Message message) {
        if (message == null) {
            return new ConversationIdentifier();
        }
        return new ConversationIdentifier(message.getConversationType(), message.getTargetId(), message.getChannelId());
    }

    public static ConversationIdentifier obtain(Conversation conversation) {
        if (conversation == null) {
            return new ConversationIdentifier();
        }
        return new ConversationIdentifier(conversation.getConversationType(), conversation.getTargetId(), conversation.getChannelId());
    }

    protected ConversationIdentifier(Parcel in) {
        this.type = Conversation.ConversationType.setValue(0);
        setType(Conversation.ConversationType.setValue(ParcelUtils.readIntFromParcel(in).intValue()));
        this.targetId = in.readString();
        this.channelId = in.readString();
        this.channelIdValid = in.readInt() == 1;
    }

    public Conversation.ConversationType getType() {
        if (this.type == null) {
            this.type = Conversation.ConversationType.setValue(0);
        }
        return this.type;
    }

    public int getTypeValue() {
        return getType().getValue();
    }

    public void setType(Conversation.ConversationType type) {
        this.type = type;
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

    public String optChannelId() {
        String str = this.channelId;
        return str != null ? str : "";
    }

    public void setChannelId(String channelId) {
        this.channelId = channelId;
    }

    public boolean isValid() {
        return TextUtils.isEmpty(this.targetId) && this.type == null;
    }

    public boolean isValidChannel() {
        return TextUtils.isEmpty(this.targetId) && TextUtils.isEmpty(this.channelId) && this.type == null;
    }

    public boolean isChannelIdValid() {
        return this.channelIdValid;
    }

    @Override // android.os.Parcelable
    public void writeToParcel(Parcel parcel, int i) {
        ParcelUtils.writeToParcel(parcel, Integer.valueOf(getType() == null ? 0 : getType().getValue()));
        parcel.writeString(this.targetId);
        parcel.writeString(this.channelId);
        parcel.writeInt(this.channelIdValid ? 1 : 0);
    }

    public boolean equalsWithMessage(Message message) {
        return message != null && Objects.equals(this.type, message.getConversationType()) && Objects.equals(this.targetId, message.getTargetId()) && Objects.equals(this.channelId, message.getChannelId());
    }

    public String toString() {
        return "ConversationIdentifier{type=" + this.type + ", targetId='" + this.targetId + "', channelId='" + this.channelId + "', channelIdValid='" + this.channelIdValid + "'}";
    }
}
