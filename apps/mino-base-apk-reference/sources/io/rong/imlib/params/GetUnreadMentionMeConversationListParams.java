package io.rong.imlib.params;

import android.os.Parcel;
import android.os.Parcelable;
import io.rong.imlib.model.Conversation;
import java.util.ArrayList;
import java.util.Iterator;
import java.util.List;

/* loaded from: classes3.dex */
public class GetUnreadMentionMeConversationListParams implements Parcelable {
    public static final Parcelable.Creator<GetUnreadMentionMeConversationListParams> CREATOR = new Parcelable.Creator<GetUnreadMentionMeConversationListParams>() { // from class: io.rong.imlib.params.GetUnreadMentionMeConversationListParams.1
        /* JADX WARN: Can't rename method to resolve collision */
        @Override // android.os.Parcelable.Creator
        public GetUnreadMentionMeConversationListParams createFromParcel(Parcel in) {
            return new GetUnreadMentionMeConversationListParams(in);
        }

        /* JADX WARN: Can't rename method to resolve collision */
        @Override // android.os.Parcelable.Creator
        public GetUnreadMentionMeConversationListParams[] newArray(int size) {
            return new GetUnreadMentionMeConversationListParams[size];
        }
    };
    private List<Conversation.ConversationType> conversationTypes;
    private int count;
    private long timestamp;
    private boolean topPriority;

    @Override // android.os.Parcelable
    public int describeContents() {
        return 0;
    }

    public GetUnreadMentionMeConversationListParams() {
    }

    protected GetUnreadMentionMeConversationListParams(Parcel in) {
        int i = in.readInt();
        this.conversationTypes = new ArrayList();
        for (int i2 = 0; i2 < i; i2++) {
            this.conversationTypes.add(Conversation.ConversationType.values()[in.readInt()]);
        }
        this.topPriority = in.readByte() != 0;
        this.timestamp = in.readLong();
        this.count = in.readInt();
    }

    public List<Conversation.ConversationType> getConversationTypes() {
        return this.conversationTypes;
    }

    public void setConversationTypes(List<Conversation.ConversationType> conversationTypes) {
        this.conversationTypes = conversationTypes;
    }

    public boolean isTopPriority() {
        return this.topPriority;
    }

    public void setTopPriority(boolean topPriority) {
        this.topPriority = topPriority;
    }

    public long getTimestamp() {
        return this.timestamp;
    }

    public void setTimestamp(long timestamp) {
        this.timestamp = timestamp;
    }

    public int getCount() {
        return this.count;
    }

    public void setCount(int count) {
        this.count = count;
    }

    @Override // android.os.Parcelable
    public void writeToParcel(Parcel parcel, int i) {
        parcel.writeInt(this.conversationTypes.size());
        Iterator<Conversation.ConversationType> it = this.conversationTypes.iterator();
        while (it.hasNext()) {
            parcel.writeInt(it.next().ordinal());
        }
        parcel.writeByte(this.topPriority ? (byte) 1 : (byte) 0);
        parcel.writeLong(this.timestamp);
        parcel.writeInt(this.count);
    }

    public String toString() {
        return "GetUnreadMentionMeConversationListParams{conversationTypes=" + this.conversationTypes + ", topPriority=" + this.topPriority + ", timestamp=" + this.timestamp + ", count=" + this.count + '}';
    }
}
