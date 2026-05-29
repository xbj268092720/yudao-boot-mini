package io.rong.imlib.model;

import android.os.Parcel;
import android.os.Parcelable;
import io.rong.imlib.model.Conversation;
import java.util.ArrayList;
import java.util.Iterator;
import java.util.List;

/* loaded from: classes3.dex */
public class ConversationsContainingRobotsOption implements Parcelable {
    public static final Parcelable.Creator<ConversationsContainingRobotsOption> CREATOR = new Parcelable.Creator<ConversationsContainingRobotsOption>() { // from class: io.rong.imlib.model.ConversationsContainingRobotsOption.1
        /* JADX WARN: Can't rename method to resolve collision */
        @Override // android.os.Parcelable.Creator
        public ConversationsContainingRobotsOption createFromParcel(Parcel in) {
            return new ConversationsContainingRobotsOption(in);
        }

        /* JADX WARN: Can't rename method to resolve collision */
        @Override // android.os.Parcelable.Creator
        public ConversationsContainingRobotsOption[] newArray(int size) {
            return new ConversationsContainingRobotsOption[size];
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

    public ConversationsContainingRobotsOption() {
    }

    protected ConversationsContainingRobotsOption(Parcel in) {
        this.timestamp = in.readLong();
        int i = in.readInt();
        this.conversationTypes = new ArrayList();
        for (int i2 = 0; i2 < i; i2++) {
            this.conversationTypes.add(Conversation.ConversationType.values()[in.readInt()]);
        }
        this.count = in.readInt();
        this.topPriority = in.readByte() != 0;
    }

    public long getTimestamp() {
        return this.timestamp;
    }

    public void setTimestamp(long timestamp) {
        this.timestamp = timestamp;
    }

    public List<Conversation.ConversationType> getConversationTypes() {
        return this.conversationTypes;
    }

    public void setConversationTypes(List<Conversation.ConversationType> conversationTypes) {
        this.conversationTypes = conversationTypes;
    }

    public int getCount() {
        return this.count;
    }

    public void setCount(int count) {
        this.count = count;
    }

    public boolean isTopPriority() {
        return this.topPriority;
    }

    public void setTopPriority(boolean topPriority) {
        this.topPriority = topPriority;
    }

    public String toString() {
        return "ConversationsContainingRobotsOption{timestamp=" + this.timestamp + ", conversationTypes=" + this.conversationTypes + ", count=" + this.count + ", topPriority=" + this.topPriority + '}';
    }

    @Override // android.os.Parcelable
    public void writeToParcel(Parcel parcel, int i) {
        parcel.writeLong(this.timestamp);
        parcel.writeInt(this.conversationTypes.size());
        Iterator<Conversation.ConversationType> it = this.conversationTypes.iterator();
        while (it.hasNext()) {
            parcel.writeInt(it.next().ordinal());
        }
        parcel.writeInt(this.count);
        parcel.writeByte(this.topPriority ? (byte) 1 : (byte) 0);
    }
}
