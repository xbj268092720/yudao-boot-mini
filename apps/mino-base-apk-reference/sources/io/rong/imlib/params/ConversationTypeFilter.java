package io.rong.imlib.params;

import android.os.Parcel;
import android.os.Parcelable;
import io.rong.common.ParcelUtils;
import io.rong.imlib.model.Conversation;

/* loaded from: classes3.dex */
public class ConversationTypeFilter implements Parcelable {
    public static final Parcelable.Creator<ConversationTypeFilter> CREATOR = new Parcelable.Creator<ConversationTypeFilter>() { // from class: io.rong.imlib.params.ConversationTypeFilter.1
        /* JADX WARN: Can't rename method to resolve collision */
        @Override // android.os.Parcelable.Creator
        public ConversationTypeFilter createFromParcel(Parcel in) {
            return new ConversationTypeFilter(in);
        }

        /* JADX WARN: Can't rename method to resolve collision */
        @Override // android.os.Parcelable.Creator
        public ConversationTypeFilter[] newArray(int size) {
            return new ConversationTypeFilter[size];
        }
    };
    private String channelId;
    private Conversation.ConversationType type;

    @Override // android.os.Parcelable
    public int describeContents() {
        return 0;
    }

    public ConversationTypeFilter() {
    }

    public ConversationTypeFilter(Conversation.ConversationType conversationType) {
        this.type = conversationType;
    }

    public ConversationTypeFilter(Conversation.ConversationType conversationType, String channelId) {
        this.type = conversationType;
        this.channelId = channelId;
    }

    protected ConversationTypeFilter(Parcel in) {
        this.type = Conversation.ConversationType.setValue(ParcelUtils.readIntFromParcel(in).intValue());
        this.channelId = in.readString();
    }

    public Conversation.ConversationType getType() {
        return this.type;
    }

    public void setType(Conversation.ConversationType type) {
        this.type = type;
    }

    public String getChannelId() {
        return this.channelId;
    }

    public void setChannelId(String channelId) {
        this.channelId = channelId;
    }

    @Override // android.os.Parcelable
    public void writeToParcel(Parcel dest, int flags) {
        dest.writeInt(this.type.getValue());
        dest.writeString(this.channelId);
    }

    public String toString() {
        return "ConversationTypeFilter{type=" + this.type + ", channelId='" + this.channelId + "'}";
    }
}
