package io.rong.imlib.params;

import android.os.Parcel;
import android.os.Parcelable;
import io.rong.imlib.model.Conversation;
import java.util.ArrayList;
import java.util.Iterator;
import java.util.List;

/* loaded from: classes3.dex */
public class ConversationFilter implements Parcelable {
    public static final Parcelable.Creator<ConversationFilter> CREATOR = new Parcelable.Creator<ConversationFilter>() { // from class: io.rong.imlib.params.ConversationFilter.1
        /* JADX WARN: Can't rename method to resolve collision */
        @Override // android.os.Parcelable.Creator
        public ConversationFilter createFromParcel(Parcel in) {
            return new ConversationFilter(in);
        }

        /* JADX WARN: Can't rename method to resolve collision */
        @Override // android.os.Parcelable.Creator
        public ConversationFilter[] newArray(int size) {
            return new ConversationFilter[size];
        }
    };
    private List<String> channelIds;
    private List<Conversation.ConversationType> conversationTypes;
    private List<String> targetIds;

    @Override // android.os.Parcelable
    public int describeContents() {
        return 0;
    }

    public ConversationFilter() {
    }

    protected ConversationFilter(Parcel in) {
        int i = in.readInt();
        this.conversationTypes = new ArrayList();
        for (int i2 = 0; i2 < i; i2++) {
            this.conversationTypes.add(Conversation.ConversationType.values()[in.readInt()]);
        }
        this.targetIds = in.createStringArrayList();
        this.channelIds = in.createStringArrayList();
    }

    public List<Conversation.ConversationType> getConversationTypes() {
        return this.conversationTypes;
    }

    public void setConversationTypes(List<Conversation.ConversationType> conversationTypes) {
        this.conversationTypes = conversationTypes;
    }

    public List<String> getTargetIds() {
        return this.targetIds;
    }

    public void setTargetIds(List<String> targetIds) {
        this.targetIds = targetIds;
    }

    public List<String> getChannelIds() {
        return this.channelIds;
    }

    public void setChannelIds(List<String> channelIds) {
        this.channelIds = channelIds;
    }

    @Override // android.os.Parcelable
    public void writeToParcel(Parcel dest, int flags) {
        dest.writeInt(this.conversationTypes.size());
        Iterator<Conversation.ConversationType> it = this.conversationTypes.iterator();
        while (it.hasNext()) {
            dest.writeInt(it.next().ordinal());
        }
        dest.writeStringList(this.targetIds);
        dest.writeStringList(this.channelIds);
    }

    public String toString() {
        return "ConversationFilter{conversationTypes=" + this.conversationTypes + ", targetIds=" + this.targetIds + ", channelIds=" + this.channelIds + '}';
    }
}
