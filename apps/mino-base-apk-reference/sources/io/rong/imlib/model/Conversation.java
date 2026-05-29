package io.rong.imlib.model;

import android.os.Parcel;
import android.os.Parcelable;
import io.rong.common.ParcelUtils;
import io.rong.imlib.IRongCoreEnum;
import io.rong.imlib.model.Message;
import io.rong.imlib.model.MessageConfig;
import java.util.HashMap;
import java.util.Map;

/* loaded from: classes3.dex */
public class Conversation implements Parcelable {
    public static final Parcelable.Creator<Conversation> CREATOR = new Parcelable.Creator<Conversation>() { // from class: io.rong.imlib.model.Conversation.1
        /* JADX WARN: Can't rename method to resolve collision */
        @Override // android.os.Parcelable.Creator
        public Conversation createFromParcel(Parcel source) {
            return new Conversation(source);
        }

        /* JADX WARN: Can't rename method to resolve collision */
        @Override // android.os.Parcelable.Creator
        public Conversation[] newArray(int size) {
            return new Conversation[size];
        }
    };
    private static final String TAG = "Conversation";
    private String channelId;
    private String conversationTitle;
    private ConversationType conversationType;
    private DataManagementInfo dataMgmtInfo;
    private String draft;
    private EditedMessageDraft editedMessageDraft;
    private long firstUnreadMsgSendTime;
    private boolean includeRobot;
    private boolean isTop;
    private boolean isTopForTag;
    private Message latestMessage;
    private int mentionedCount;
    private int mentionedMeCount;
    private long operationTime;
    private String portraitUrl;
    private int pushNotificationLevel;
    private String senderUserName;
    private String targetId;
    private IRongCoreEnum.TranslateStrategy translateStrategy;
    private int unreadMessageCount;
    private ConversationNotificationStatus notificationStatus = ConversationNotificationStatus.setValue(-1);
    private IRongCoreEnum.UltraGroupChannelType channelType = IRongCoreEnum.UltraGroupChannelType.valueOf(0);

    @Override // android.os.Parcelable
    public int describeContents() {
        return 0;
    }

    public Conversation() {
    }

    public static Conversation obtain(ConversationType type, String id, String title) {
        Conversation conversation = new Conversation();
        conversation.setConversationType(type);
        conversation.setTargetId(id);
        conversation.setConversationTitle(title);
        return conversation;
    }

    public Conversation(Parcel in) {
        setConversationType(ConversationType.setValue(ParcelUtils.readIntFromParcel(in).intValue()));
        setTargetId(ParcelUtils.readFromParcel(in));
        setChannelId(ParcelUtils.readFromParcel(in));
        setConversationTitle(ParcelUtils.readFromParcel(in));
        setUnreadMessageCount(ParcelUtils.readIntFromParcel(in).intValue());
        setTop(ParcelUtils.readIntFromParcel(in).intValue() == 1);
        setTopForTag(ParcelUtils.readIntFromParcel(in).intValue() == 1);
        setOperationTime(ParcelUtils.readLongFromParcel(in).longValue());
        setSenderUserName(ParcelUtils.readFromParcel(in));
        setDraft(ParcelUtils.readFromParcel(in));
        setPortraitUrl(ParcelUtils.readFromParcel(in));
        int iIntValue = ParcelUtils.readIntFromParcel(in).intValue();
        if (iIntValue != -1) {
            setNotificationStatus(ConversationNotificationStatus.setValue(iIntValue));
        }
        int iIntValue2 = ParcelUtils.readIntFromParcel(in).intValue();
        if (iIntValue2 > 0) {
            setMentionedCount(iIntValue2);
        }
        int iIntValue3 = ParcelUtils.readIntFromParcel(in).intValue();
        if (iIntValue3 > 0) {
            setMentionedMeCount(iIntValue3);
        }
        setPushNotificationLevel(ParcelUtils.readIntFromParcel(in).intValue());
        setChannelType(IRongCoreEnum.UltraGroupChannelType.valueOf(ParcelUtils.readIntFromParcel(in).intValue()));
        setFirstUnreadMsgSendTime(ParcelUtils.readLongFromParcel(in).longValue());
        setMessage((Message) ParcelUtils.readFromParcel(in, Message.class));
        setTranslateStrategy(IRongCoreEnum.TranslateStrategy.fromValue(ParcelUtils.readIntFromParcel(in).intValue()));
        setEditedMessageDraft((EditedMessageDraft) ParcelUtils.readFromParcel(in, EditedMessageDraft.class));
        setIncludeRobot(ParcelUtils.readIntFromParcel(in).intValue() == 1);
        setDataMgmtInfo((DataManagementInfo) ParcelUtils.readFromParcel(in, DataManagementInfo.class));
    }

    @Override // android.os.Parcelable
    public void writeToParcel(Parcel parcel, int i) {
        ParcelUtils.writeToParcel(parcel, Integer.valueOf(getConversationType().getValue()));
        ParcelUtils.writeToParcel(parcel, getTargetId());
        ParcelUtils.writeToParcel(parcel, getChannelId());
        ParcelUtils.writeToParcel(parcel, getConversationTitle());
        ParcelUtils.writeToParcel(parcel, Integer.valueOf(getUnreadMessageCount()));
        ParcelUtils.writeToParcel(parcel, Integer.valueOf(isTop() ? 1 : 0));
        ParcelUtils.writeToParcel(parcel, Integer.valueOf(isTopForTag() ? 1 : 0));
        ParcelUtils.writeToParcel(parcel, Long.valueOf(getOperationTime()));
        ParcelUtils.writeToParcel(parcel, this.senderUserName);
        ParcelUtils.writeToParcel(parcel, getDraft());
        ParcelUtils.writeToParcel(parcel, getPortraitUrl());
        ParcelUtils.writeToParcel(parcel, Integer.valueOf(getNotificationStatus() == null ? -1 : getNotificationStatus().getValue()));
        ParcelUtils.writeToParcel(parcel, Integer.valueOf(getUnreadMentionedCount()));
        ParcelUtils.writeToParcel(parcel, Integer.valueOf(getUnreadMentionedMeCount()));
        ParcelUtils.writeToParcel(parcel, Integer.valueOf(getPushNotificationLevel()));
        ParcelUtils.writeToParcel(parcel, Integer.valueOf(getChannelType() == null ? 0 : getChannelType().getValue()));
        ParcelUtils.writeToParcel(parcel, Long.valueOf(getFirstUnreadMsgSendTime()));
        ParcelUtils.writeToParcel(parcel, getMessage());
        ParcelUtils.writeToParcel(parcel, Integer.valueOf(getTranslateStrategy() != null ? getTranslateStrategy().getValue() : 0));
        ParcelUtils.writeToParcel(parcel, getEditedMessageDraft());
        ParcelUtils.writeToParcel(parcel, Integer.valueOf(isIncludeRobot() ? 1 : 0));
        ParcelUtils.writeToParcel(parcel, getDataMgmtInfo());
    }

    public ConversationType getConversationType() {
        return this.conversationType;
    }

    public void setConversationType(ConversationType conversationType) {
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

    public String getConversationTitle() {
        return this.conversationTitle;
    }

    public void setConversationTitle(String conversationTitle) {
        this.conversationTitle = conversationTitle;
    }

    public String getPortraitUrl() {
        return this.portraitUrl;
    }

    public void setPortraitUrl(String portraitUrl) {
        this.portraitUrl = portraitUrl;
    }

    public int getUnreadMessageCount() {
        return this.unreadMessageCount;
    }

    public void setUnreadMessageCount(int unreadMessageCount) {
        this.unreadMessageCount = unreadMessageCount;
    }

    public boolean isTop() {
        return this.isTop;
    }

    public void setTop(boolean isTop) {
        this.isTop = isTop;
    }

    public boolean isTopForTag() {
        return this.isTopForTag;
    }

    public void setTopForTag(boolean isTopForTag) {
        this.isTopForTag = isTopForTag;
    }

    public Message.ReceivedStatus getReceivedStatus() {
        Message message = this.latestMessage;
        if (message != null) {
            return message.getReceivedStatus();
        }
        return new Message.ReceivedStatus(0);
    }

    public void setReceivedStatus(Message.ReceivedStatus receivedStatus) {
        Message message = this.latestMessage;
        if (message != null) {
            message.setReceivedStatus(receivedStatus);
        }
    }

    public Message.SentStatus getSentStatus() {
        Message message = this.latestMessage;
        if (message != null) {
            return message.getSentStatus();
        }
        return null;
    }

    public void setSentStatus(Message.SentStatus sentStatus) {
        Message message = this.latestMessage;
        if (message != null) {
            message.setSentStatus(sentStatus);
        }
    }

    public long getReceivedTime() {
        Message message = this.latestMessage;
        if (message != null) {
            return message.getReceivedTime();
        }
        return 0L;
    }

    public void setReceivedTime(long receivedTime) {
        Message message = this.latestMessage;
        if (message != null) {
            message.setReceivedTime(receivedTime);
        }
    }

    public long getSentTime() {
        Message message = this.latestMessage;
        if (message != null) {
            return message.getSentTime();
        }
        return 0L;
    }

    public void setSentTime(long sentTime) {
        Message message = this.latestMessage;
        if (message != null) {
            message.setSentTime(sentTime);
        }
    }

    public long getOperationTime() {
        return this.operationTime;
    }

    public void setOperationTime(long operationTime) {
        this.operationTime = operationTime;
    }

    public String getObjectName() {
        Message message = this.latestMessage;
        return message != null ? message.getObjectName() : "";
    }

    public void setObjectName(String objectName) {
        Message message = this.latestMessage;
        if (message != null) {
            message.setObjectName(objectName);
        }
    }

    public String getSenderUserId() {
        Message message = this.latestMessage;
        return message != null ? message.getSenderUserId() : "";
    }

    public void setSenderUserId(String senderUserId) {
        Message message = this.latestMessage;
        if (message != null) {
            message.setSenderUserId(senderUserId);
        }
    }

    public String getSenderUserName() {
        return this.senderUserName;
    }

    public void setSenderUserName(String senderUserName) {
        this.senderUserName = senderUserName;
    }

    public int getLatestMessageId() {
        Message message = this.latestMessage;
        if (message != null) {
            return message.getMessageId();
        }
        return 0;
    }

    public void setLatestMessageId(int latestMessageId) {
        Message message = this.latestMessage;
        if (message != null) {
            message.setMessageId(latestMessageId);
        }
    }

    public MessageContent getLatestMessage() {
        Message message = this.latestMessage;
        if (message != null) {
            return message.getContent();
        }
        return null;
    }

    public void setLatestMessage(MessageContent latestMessageContent) {
        Message message = this.latestMessage;
        if (message != null) {
            message.setContent(latestMessageContent);
        }
    }

    public String getDraft() {
        return this.draft;
    }

    public void setDraft(String draft) {
        this.draft = draft;
    }

    public ConversationNotificationStatus getNotificationStatus() {
        if (this.notificationStatus == null) {
            this.notificationStatus = ConversationNotificationStatus.setValue(-1);
        }
        return this.notificationStatus;
    }

    public void setNotificationStatus(ConversationNotificationStatus notificationStatus) {
        this.notificationStatus = notificationStatus;
    }

    @Deprecated
    public int getMentionedCount() {
        return getUnreadMentionedCount();
    }

    public void setMentionedCount(int count) {
        this.mentionedCount = count;
    }

    public int getUnreadMentionedCount() {
        return this.mentionedCount;
    }

    public void setMentionedMeCount(int count) {
        this.mentionedMeCount = count;
    }

    public int getUnreadMentionedMeCount() {
        return this.mentionedMeCount;
    }

    public Message.MessageDirection getLatestMessageDirection() {
        Message message = this.latestMessage;
        if (message != null) {
            return message.getMessageDirection();
        }
        return Message.MessageDirection.setValue(0);
    }

    public void setLatestMessageDirection(Message.MessageDirection latestMessageDirection) {
        Message message = this.latestMessage;
        if (message != null) {
            message.setMessageDirection(latestMessageDirection);
        }
    }

    public String getLatestMessageExtra() {
        Message message = this.latestMessage;
        return message != null ? message.getExtra() : "";
    }

    public void setLatestMessageExtra(String latestMessageExtra) {
        Message message = this.latestMessage;
        if (message != null) {
            message.setExtra(latestMessageExtra);
        }
    }

    public String getLatestMessageUId() {
        Message message = this.latestMessage;
        return message != null ? message.getUId() : "";
    }

    public void setLatestMessageUId(String latestMessageUId) {
        Message message = this.latestMessage;
        if (message != null) {
            message.setUId(latestMessageUId);
        }
    }

    public ReadReceiptInfo getLatestMessageReadReceiptInfo() {
        Message message = this.latestMessage;
        if (message != null) {
            return message.getReadReceiptInfo();
        }
        return new ReadReceiptInfo("");
    }

    public void setLatestMessageReadReceiptInfo(ReadReceiptInfo latestMessageReadReceiptInfo) {
        Message message = this.latestMessage;
        if (message != null) {
            message.setReadReceiptInfo(latestMessageReadReceiptInfo);
        }
    }

    public MessageConfig getLatestMessageConfig() {
        Message message = this.latestMessage;
        if (message != null) {
            return message.getMessageConfig();
        }
        return new MessageConfig.Builder().setDisableNotification(false).build();
    }

    public void setLatestMessageConfig(MessageConfig latestMessageConfig) {
        Message message = this.latestMessage;
        if (message != null) {
            message.setMessageConfig(latestMessageConfig);
        }
    }

    public boolean isLatestCanIncludeExpansion() {
        Message message = this.latestMessage;
        if (message != null) {
            return message.isCanIncludeExpansion();
        }
        return false;
    }

    public void setLatestCanIncludeExpansion(boolean latestCanIncludeExpansion) {
        Message message = this.latestMessage;
        if (message != null) {
            message.setCanIncludeExpansion(latestCanIncludeExpansion);
        }
    }

    public Map<String, String> getLatestExpansion() {
        Message message = this.latestMessage;
        if (message != null) {
            return message.getExpansion();
        }
        return new HashMap();
    }

    public void setLatestExpansion(Map<String, String> latestExpansion) {
        Message message;
        if (latestExpansion == null || latestExpansion.isEmpty() || (message = this.latestMessage) == null) {
            return;
        }
        message.setExpansion(new HashMap<>(latestExpansion));
    }

    public int getPushNotificationLevel() {
        return this.pushNotificationLevel;
    }

    public void setPushNotificationLevel(int pushNotificationLevel) {
        this.pushNotificationLevel = pushNotificationLevel;
    }

    public IRongCoreEnum.UltraGroupChannelType getChannelType() {
        if (this.channelType == null) {
            this.channelType = IRongCoreEnum.UltraGroupChannelType.valueOf(0);
        }
        return this.channelType;
    }

    public void setChannelType(IRongCoreEnum.UltraGroupChannelType channelType) {
        this.channelType = channelType;
    }

    public long getFirstUnreadMsgSendTime() {
        return this.firstUnreadMsgSendTime;
    }

    public void setFirstUnreadMsgSendTime(long firstUnreadMsgSendTime) {
        this.firstUnreadMsgSendTime = firstUnreadMsgSendTime;
    }

    public Message getMessage() {
        return this.latestMessage;
    }

    public void setMessage(Message latestMessage) {
        this.latestMessage = latestMessage;
    }

    public IRongCoreEnum.TranslateStrategy getTranslateStrategy() {
        return this.translateStrategy;
    }

    public void setTranslateStrategy(IRongCoreEnum.TranslateStrategy translateStrategy) {
        this.translateStrategy = translateStrategy;
    }

    public EditedMessageDraft getEditedMessageDraft() {
        return this.editedMessageDraft;
    }

    public void setEditedMessageDraft(EditedMessageDraft editedMessageDraft) {
        this.editedMessageDraft = editedMessageDraft;
    }

    public boolean isIncludeRobot() {
        return this.includeRobot;
    }

    public void setIncludeRobot(boolean includeRobot) {
        this.includeRobot = includeRobot;
    }

    public DataManagementInfo getDataMgmtInfo() {
        return this.dataMgmtInfo;
    }

    public void setDataMgmtInfo(DataManagementInfo dataMgmtInfo) {
        this.dataMgmtInfo = dataMgmtInfo;
    }

    public enum PublicServiceType {
        APP_PUBLIC_SERVICE(7, "app_public_service"),
        PUBLIC_SERVICE(8, "public_service");

        private final String name;
        private final int value;

        PublicServiceType(int value, String name) {
            this.value = value;
            this.name = name;
        }

        public int getValue() {
            return this.value;
        }

        public String getName() {
            return this.name;
        }

        public static PublicServiceType setValue(int code) {
            for (PublicServiceType publicServiceType : values()) {
                if (code == publicServiceType.getValue()) {
                    return publicServiceType;
                }
            }
            return null;
        }
    }

    public enum ConversationType {
        NONE(0, "none"),
        PRIVATE(1, "private"),
        DISCUSSION(2, "discussion"),
        GROUP(3, "group"),
        CHATROOM(4, "chatroom"),
        CUSTOMER_SERVICE(5, "customer_service"),
        SYSTEM(6, "system"),
        APP_PUBLIC_SERVICE(7, "app_public_service"),
        PUBLIC_SERVICE(8, "public_service"),
        PUSH_SERVICE(9, "push_service"),
        ULTRA_GROUP(10, "ULTRA_GROUP"),
        ENCRYPTED(11, "encrypted"),
        RTC_ROOM(12, "rtc_room");

        private final String name;
        private final int value;

        ConversationType(int value, String name) {
            this.value = value;
            this.name = name;
        }

        public int getValue() {
            return this.value;
        }

        public String getName() {
            return this.name;
        }

        public static ConversationType setValue(int code) {
            for (ConversationType conversationType : values()) {
                if (code == conversationType.getValue()) {
                    return conversationType;
                }
            }
            return PRIVATE;
        }
    }

    public enum ConversationNotificationStatus {
        DO_NOT_DISTURB(0),
        NOTIFY(1);

        private final int value;

        ConversationNotificationStatus(int value) {
            this.value = value;
        }

        public int getValue() {
            return this.value;
        }

        public static ConversationNotificationStatus setValue(int code) {
            for (ConversationNotificationStatus conversationNotificationStatus : values()) {
                if (code == conversationNotificationStatus.getValue()) {
                    return conversationNotificationStatus;
                }
            }
            return NOTIFY;
        }
    }
}
