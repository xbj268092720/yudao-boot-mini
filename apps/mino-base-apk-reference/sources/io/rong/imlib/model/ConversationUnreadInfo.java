package io.rong.imlib.model;

import android.os.Parcel;
import android.os.Parcelable;
import io.rong.common.ParcelUtils;
import io.rong.imlib.IRongCoreEnum;
import io.rong.imlib.model.Conversation;

/* loaded from: classes3.dex */
public class ConversationUnreadInfo implements Parcelable {
    public static final Parcelable.Creator<ConversationUnreadInfo> CREATOR = new Parcelable.Creator<ConversationUnreadInfo>() { // from class: io.rong.imlib.model.ConversationUnreadInfo.1
        /* JADX WARN: Can't rename method to resolve collision */
        @Override // android.os.Parcelable.Creator
        public ConversationUnreadInfo createFromParcel(Parcel in) {
            return new ConversationUnreadInfo(in);
        }

        /* JADX WARN: Can't rename method to resolve collision */
        @Override // android.os.Parcelable.Creator
        public ConversationUnreadInfo[] newArray(int size) {
            return new ConversationUnreadInfo[size];
        }
    };
    private String channelId;
    private int mentionedCount;
    private int mentionedMeCount;
    private String targetId;
    private int unreadMessageCount;
    private Conversation.ConversationType type = Conversation.ConversationType.setValue(0);
    private IRongCoreEnum.PushNotificationLevel pushNotificationLevel = IRongCoreEnum.PushNotificationLevel.NONE;

    @Override // android.os.Parcelable
    public int describeContents() {
        return 0;
    }

    public ConversationUnreadInfo() {
    }

    protected ConversationUnreadInfo(Parcel in) {
        setType(Conversation.ConversationType.setValue(ParcelUtils.readIntFromParcel(in).intValue()));
        setTargetId(in.readString());
        setChannelId(in.readString());
        setUnreadMessageCount(in.readInt());
        setMentionedCount(in.readInt());
        setMentionedMeCount(in.readInt());
        setPushNotificationLevel(IRongCoreEnum.PushNotificationLevel.setValue(ParcelUtils.readIntFromParcel(in).intValue()));
    }

    @Override // android.os.Parcelable
    public void writeToParcel(Parcel dest, int flags) {
        ParcelUtils.writeToParcel(dest, Integer.valueOf(getType() == null ? 0 : getType().getValue()));
        dest.writeString(getTargetId());
        dest.writeString(getChannelId());
        dest.writeInt(getUnreadMessageCount());
        dest.writeInt(getMentionedCount());
        dest.writeInt(getMentionedMeCount());
        dest.writeInt(getPushNotificationLevel() != null ? getPushNotificationLevel().getValue() : 0);
    }

    public Conversation.ConversationType getType() {
        return this.type;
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

    public void setChannelId(String channelId) {
        this.channelId = channelId;
    }

    public int getUnreadMessageCount() {
        return this.unreadMessageCount;
    }

    public void setUnreadMessageCount(int unreadMessageCount) {
        this.unreadMessageCount = unreadMessageCount;
    }

    public void setMentionedCount(int count) {
        this.mentionedCount = count;
    }

    public int getMentionedCount() {
        return this.mentionedCount;
    }

    public void setMentionedMeCount(int count) {
        this.mentionedMeCount = count;
    }

    public int getMentionedMeCount() {
        return this.mentionedMeCount;
    }

    public IRongCoreEnum.PushNotificationLevel getPushNotificationLevel() {
        return this.pushNotificationLevel;
    }

    public void setPushNotificationLevel(IRongCoreEnum.PushNotificationLevel pushNotificationLevel) {
        this.pushNotificationLevel = pushNotificationLevel;
    }

    public String toString() {
        return "ConversationUnreadInfo{type=" + getType() + "targetId=" + getTargetId() + "channelId=" + getChannelId() + "unreadMessageCount=" + this.unreadMessageCount + ", mentionedCount=" + this.mentionedCount + ", mentionedMeCount=" + this.mentionedMeCount + ", pushNotificationLevel=" + this.pushNotificationLevel + '}';
    }
}
