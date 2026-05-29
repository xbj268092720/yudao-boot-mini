package io.rong.imlib.model;

import android.os.Parcel;
import android.os.Parcelable;
import io.rong.imlib.model.Conversation;

/* loaded from: classes3.dex */
public class MessageDigestInfo implements Parcelable {
    public static final Parcelable.Creator<MessageDigestInfo> CREATOR = new Parcelable.Creator<MessageDigestInfo>() { // from class: io.rong.imlib.model.MessageDigestInfo.1
        /* JADX WARN: Can't rename method to resolve collision */
        @Override // android.os.Parcelable.Creator
        public MessageDigestInfo createFromParcel(Parcel source) {
            return new MessageDigestInfo(source);
        }

        /* JADX WARN: Can't rename method to resolve collision */
        @Override // android.os.Parcelable.Creator
        public MessageDigestInfo[] newArray(int size) {
            return new MessageDigestInfo[size];
        }
    };
    private String channelId;
    private Conversation.ConversationType conversationType;
    private boolean isMentionAll;
    private String messageUid;
    private String objectName;
    private long sentTime;
    private String targetId;

    @Override // android.os.Parcelable
    public int describeContents() {
        return 0;
    }

    public MessageDigestInfo() {
    }

    public MessageDigestInfo(Conversation.ConversationType conversationType, String targetId, String channelId, String messageUid, long sentTime, boolean isMentionAll) {
        this.conversationType = conversationType;
        this.targetId = targetId;
        this.channelId = channelId;
        this.messageUid = messageUid;
        this.sentTime = sentTime;
        this.isMentionAll = isMentionAll;
    }

    public Conversation.ConversationType getConversationType() {
        return this.conversationType;
    }

    public void setConversationType(Conversation.ConversationType conversationType) {
        this.conversationType = conversationType;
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

    public void setChannelId(String channelId) {
        this.channelId = channelId;
    }

    public String getMessageUid() {
        return this.messageUid;
    }

    public void setMessageUid(String messageUid) {
        this.messageUid = messageUid;
    }

    public String getObjectName() {
        return this.objectName;
    }

    public void setObjectName(String objectName) {
        this.objectName = objectName;
    }

    public long getSentTime() {
        return this.sentTime;
    }

    public void setSentTime(long sentTime) {
        this.sentTime = sentTime;
    }

    public boolean isMentionAll() {
        return this.isMentionAll;
    }

    public void setMentionAll(boolean mentionAll) {
        this.isMentionAll = mentionAll;
    }

    public String toString() {
        return "MessageDigestInfo{conversationType=" + this.conversationType + ", targetId='" + this.targetId + "', channelId='" + this.channelId + "', messageUid='" + this.messageUid + "', objectName='" + this.objectName + "', sentTime=" + this.sentTime + ", isMentionAll=" + this.isMentionAll + '}';
    }

    @Override // android.os.Parcelable
    public void writeToParcel(Parcel parcel, int i) {
        Conversation.ConversationType conversationType = this.conversationType;
        parcel.writeInt(conversationType == null ? -1 : conversationType.ordinal());
        parcel.writeString(this.targetId);
        parcel.writeString(this.channelId);
        parcel.writeString(this.messageUid);
        parcel.writeLong(this.sentTime);
        parcel.writeByte(this.isMentionAll ? (byte) 1 : (byte) 0);
        parcel.writeString(this.objectName);
    }

    protected MessageDigestInfo(Parcel in) {
        int i = in.readInt();
        this.conversationType = i == -1 ? null : Conversation.ConversationType.values()[i];
        this.targetId = in.readString();
        this.channelId = in.readString();
        this.messageUid = in.readString();
        this.sentTime = in.readLong();
        this.isMentionAll = in.readByte() != 0;
        this.objectName = in.readString();
    }
}
