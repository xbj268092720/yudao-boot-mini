package io.rong.imlib.model;

import android.os.Parcel;
import android.os.Parcelable;
import io.rong.common.ParcelUtils;
import io.rong.imlib.model.Conversation;

/* loaded from: classes3.dex */
public class BlockedMessageInfo implements Parcelable {
    public static final Parcelable.Creator<BlockedMessageInfo> CREATOR = new Parcelable.Creator<BlockedMessageInfo>() { // from class: io.rong.imlib.model.BlockedMessageInfo.1
        /* JADX WARN: Can't rename method to resolve collision */
        @Override // android.os.Parcelable.Creator
        public BlockedMessageInfo createFromParcel(Parcel in) {
            return new BlockedMessageInfo(in);
        }

        /* JADX WARN: Can't rename method to resolve collision */
        @Override // android.os.Parcelable.Creator
        public BlockedMessageInfo[] newArray(int size) {
            return new BlockedMessageInfo[size];
        }
    };
    private String blockMsgUId;
    private String channelId;
    private Conversation.ConversationType conversationType;
    private String extra;
    private String sourceContent;
    private int sourceType;
    private String targetId;
    private MessageBlockType type;

    @Override // android.os.Parcelable
    public int describeContents() {
        return 0;
    }

    private BlockedMessageInfo(Conversation.ConversationType conversationType, String targetId, String blockMsgUId, MessageBlockType type, String extra) {
        this(conversationType, targetId, blockMsgUId, type, "", extra);
    }

    private BlockedMessageInfo(Conversation.ConversationType conversationType, String targetId, String blockMsgUId, MessageBlockType type, String channelId, String extra) {
        this(conversationType, targetId, blockMsgUId, type, channelId, extra, 0, "");
    }

    protected BlockedMessageInfo(Parcel in) {
        this.conversationType = Conversation.ConversationType.setValue(ParcelUtils.readIntFromParcel(in).intValue());
        this.targetId = ParcelUtils.readFromParcel(in);
        this.channelId = ParcelUtils.readFromParcel(in);
        this.blockMsgUId = ParcelUtils.readFromParcel(in);
        this.type = MessageBlockType.valueOf(ParcelUtils.readIntFromParcel(in).intValue());
        this.extra = ParcelUtils.readFromParcel(in);
        this.sourceType = ParcelUtils.readIntFromParcel(in).intValue();
        this.sourceContent = ParcelUtils.readFromParcel(in);
    }

    private BlockedMessageInfo(Conversation.ConversationType conversationType, String targetId, String blockMsgUId, MessageBlockType type, String channelId, String extra, int sourceType, String sourceContent) {
        this.conversationType = conversationType;
        this.targetId = targetId;
        this.blockMsgUId = blockMsgUId;
        this.type = type;
        this.extra = extra;
        this.channelId = channelId;
        this.sourceType = sourceType;
        this.sourceContent = sourceContent;
    }

    public static BlockedMessageInfo obtain(Conversation.ConversationType conversationType, String targetId, String blockMsgUId, MessageBlockType type, String extra) {
        return new BlockedMessageInfo(conversationType, targetId, blockMsgUId, type, extra);
    }

    public static BlockedMessageInfo obtain(Conversation.ConversationType conversationType, String targetId, String blockMsgUId, MessageBlockType type, String channelId, String extra) {
        return new BlockedMessageInfo(conversationType, targetId, blockMsgUId, type, channelId, extra);
    }

    public static BlockedMessageInfo obtain(Conversation.ConversationType conversationType, String targetId, String blockMsgUId, MessageBlockType type, String channelId, String extra, int sourceType, String sourceContent) {
        return new BlockedMessageInfo(conversationType, targetId, blockMsgUId, type, channelId, extra, sourceType, sourceContent);
    }

    public Conversation.ConversationType getConversationType() {
        return this.conversationType;
    }

    public String getTargetId() {
        return this.targetId;
    }

    public String getBlockMsgUId() {
        return this.blockMsgUId;
    }

    public MessageBlockType getType() {
        return this.type;
    }

    public String getChannelId() {
        return this.channelId;
    }

    public String getExtra() {
        return this.extra;
    }

    public int getSourceType() {
        return this.sourceType;
    }

    public void setSourceType(int sourceType) {
        this.sourceType = sourceType;
    }

    public String getSourceContent() {
        return this.sourceContent;
    }

    public void setSourceContent(String sourceContent) {
        this.sourceContent = sourceContent;
    }

    @Override // android.os.Parcelable
    public void writeToParcel(Parcel dest, int flags) {
        ParcelUtils.writeToParcel(dest, Integer.valueOf(getConversationType().getValue()));
        ParcelUtils.writeToParcel(dest, getTargetId());
        ParcelUtils.writeToParcel(dest, getChannelId());
        ParcelUtils.writeToParcel(dest, getBlockMsgUId());
        ParcelUtils.writeToParcel(dest, Integer.valueOf(getType().value));
        ParcelUtils.writeToParcel(dest, getExtra());
        ParcelUtils.writeToParcel(dest, Integer.valueOf(getSourceType()));
        ParcelUtils.writeToParcel(dest, getSourceContent());
    }

    public String toString() {
        return "InterceptModel{conversationType=" + this.conversationType.name() + ", targetId='" + this.targetId + "', interceptMsgUid='" + this.blockMsgUId + "', type=" + this.type.name() + ", extra='" + this.extra + "', sourceType='" + this.sourceType + "', sourceContent='" + this.sourceContent + "'}";
    }
}
