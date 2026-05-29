package io.rong.imlib.model;

import android.os.Parcel;
import android.os.Parcelable;
import android.text.TextUtils;
import io.rong.common.ParcelUtils;
import io.rong.imlib.MessageModifyInfo;
import io.rong.imlib.model.Conversation;
import io.rong.push.common.RLog;
import java.util.HashMap;
import java.util.List;
import java.util.Map;

/* loaded from: classes3.dex */
public class Message implements Parcelable {
    public static final Parcelable.Creator<Message> CREATOR = new Parcelable.Creator<Message>() { // from class: io.rong.imlib.model.Message.1
        /* JADX WARN: Can't rename method to resolve collision */
        @Override // android.os.Parcelable.Creator
        public Message createFromParcel(Parcel source) {
            return new Message(source);
        }

        /* JADX WARN: Can't rename method to resolve collision */
        @Override // android.os.Parcelable.Creator
        public Message[] newArray(int size) {
            return new Message[size];
        }
    };
    private static final String TAG = "Message";
    private String UId;
    private boolean canIncludeExpansion;
    private String channelId;
    private MessageContent content;
    private List<String> directedUserIds;
    private boolean disableUpdateLastMessage;
    private Map<String, String> expansion;
    private Map<String, MessageExpansion> expansionEx;
    private String extra;
    private boolean hasChanged;
    private boolean isEmptyContent;
    private boolean isOffline;
    private boolean mayHasMoreMessagesBefore;
    private MessageConfig messageConfig;
    private int messageId;
    private MessagePushConfig messagePushConfig;
    private MessageModifyInfo modifyInfo;
    private boolean needReceipt;
    private String objectName;
    private ReadReceiptInfo readReceiptInfo;
    private ReadReceiptInfoV4 readReceiptInfoV4;
    private long readTime;
    private long receivedTime;
    private String senderUserId;
    private boolean sentReceipt;
    private long sentTime;
    private String targetId;
    private Conversation.ConversationType conversationType = Conversation.ConversationType.setValue(0);
    private MessageDirection messageDirection = MessageDirection.setValue(0);
    private ReceivedStatus receivedStatus = new ReceivedStatus(0);
    private SentStatus sentStatus = SentStatus.setValue(0);

    @Override // android.os.Parcelable
    public int describeContents() {
        return 0;
    }

    public Message() {
    }

    public static Message obtain(String targetId, Conversation.ConversationType type, MessageContent content) {
        return obtain(targetId, type, "", content);
    }

    public static Message obtain(ConversationIdentifier conversationIdentifier, MessageContent content) {
        if (conversationIdentifier == null) {
            RLog.e(TAG, "obtain conversationIdentifier is null");
            Message message = new Message();
            message.setContent(content);
            return message;
        }
        return obtain(conversationIdentifier.getTargetId(), conversationIdentifier.getType(), conversationIdentifier.getChannelId(), content);
    }

    public static Message obtain(String targetId, Conversation.ConversationType type, String channelId, MessageContent content) {
        Message message = new Message();
        message.setTargetId(targetId);
        message.setConversationType(type);
        message.setChannelId(channelId);
        message.setContent(content);
        return message;
    }

    public Message(Parcel in) throws ClassNotFoundException {
        Class cls;
        String fromParcel = ParcelUtils.readFromParcel(in);
        if (fromParcel != null) {
            try {
                cls = Class.forName(fromParcel);
            } catch (ClassNotFoundException e) {
                RLog.e(TAG, "Message class catch exception :" + e);
                cls = UnknownMessage.class;
            }
        } else {
            cls = UnknownMessage.class;
            RLog.e(TAG, "ClassName is null! Illegal messageContent");
        }
        setTargetId(ParcelUtils.readFromParcel(in));
        this.channelId = ParcelUtils.readFromParcel(in);
        setMessageId(ParcelUtils.readIntFromParcel(in).intValue());
        String fromParcel2 = ParcelUtils.readFromParcel(in);
        setSenderUserId(TextUtils.isEmpty(fromParcel2) ? "" : fromParcel2);
        setReceivedTime(ParcelUtils.readLongFromParcel(in).longValue());
        setSentTime(ParcelUtils.readLongFromParcel(in).longValue());
        setReadTime(ParcelUtils.readLongFromParcel(in).longValue());
        setObjectName(ParcelUtils.readFromParcel(in));
        setContent((MessageContent) ParcelUtils.readFromParcel(in, cls));
        setExtra(ParcelUtils.readFromParcel(in));
        setUId(ParcelUtils.readFromParcel(in));
        setConversationType(Conversation.ConversationType.setValue(ParcelUtils.readIntFromParcel(in).intValue()));
        setMessageDirection(MessageDirection.setValue(ParcelUtils.readIntFromParcel(in).intValue()));
        setReceivedStatus(new ReceivedStatus(ParcelUtils.readIntFromParcel(in).intValue()));
        setSentStatus(SentStatus.setValue(ParcelUtils.readIntFromParcel(in).intValue()));
        setReadReceiptInfo((ReadReceiptInfo) ParcelUtils.readFromParcel(in, ReadReceiptInfo.class));
        setMessageConfig((MessageConfig) ParcelUtils.readFromParcel(in, MessageConfig.class));
        setMessagePushConfig((MessagePushConfig) ParcelUtils.readFromParcel(in, MessagePushConfig.class));
        setCanIncludeExpansion(ParcelUtils.readIntFromParcel(in).intValue() == 1);
        setExpansion((HashMap) ParcelUtils.readMapFromParcel(in));
        setReadReceiptInfoV4((ReadReceiptInfoV4) ParcelUtils.readFromParcel(in, ReadReceiptInfoV4.class));
        setMayHasMoreMessagesBefore(ParcelUtils.readIntFromParcel(in).intValue() == 1);
        this.isEmptyContent = ParcelUtils.readIntFromParcel(in).intValue() == 1;
        setHasChanged(ParcelUtils.readIntFromParcel(in).intValue() == 1);
        setDisableUpdateLastMessage(ParcelUtils.readIntFromParcel(in).intValue() == 1);
        setOffline(ParcelUtils.readIntFromParcel(in).intValue() == 1);
        setDirectedUserIds(ParcelUtils.readListFromParcel(in, String.class));
        setNeedReceipt(ParcelUtils.readIntFromParcel(in).intValue() == 1);
        setSentReceipt(ParcelUtils.readIntFromParcel(in).intValue() == 1);
        setModifyInfo((MessageModifyInfo) ParcelUtils.readFromParcel(in, MessageModifyInfo.class));
    }

    @Override // android.os.Parcelable
    public void writeToParcel(Parcel parcel, int i) {
        ParcelUtils.writeToParcel(parcel, getContent() != null ? getContent().getClass().getName() : null);
        ParcelUtils.writeToParcel(parcel, getTargetId());
        ParcelUtils.writeToParcel(parcel, getChannelId());
        ParcelUtils.writeToParcel(parcel, Integer.valueOf(getMessageId()));
        ParcelUtils.writeToParcel(parcel, getSenderUserId());
        ParcelUtils.writeToParcel(parcel, Long.valueOf(getReceivedTime()));
        ParcelUtils.writeToParcel(parcel, Long.valueOf(getSentTime()));
        ParcelUtils.writeToParcel(parcel, Long.valueOf(getReadTime()));
        ParcelUtils.writeToParcel(parcel, getObjectName());
        ParcelUtils.writeToParcel(parcel, getContent());
        ParcelUtils.writeToParcel(parcel, getExtra());
        ParcelUtils.writeToParcel(parcel, getUId());
        ParcelUtils.writeToParcel(parcel, Integer.valueOf(getConversationType() == null ? 0 : getConversationType().getValue()));
        ParcelUtils.writeToParcel(parcel, Integer.valueOf(getMessageDirection() == null ? 0 : getMessageDirection().getValue()));
        ParcelUtils.writeToParcel(parcel, Integer.valueOf(getReceivedStatus() == null ? 0 : getReceivedStatus().getFlag()));
        ParcelUtils.writeToParcel(parcel, Integer.valueOf(getSentStatus() != null ? getSentStatus().getValue() : 0));
        ParcelUtils.writeToParcel(parcel, getReadReceiptInfo());
        ParcelUtils.writeToParcel(parcel, getMessageConfig());
        ParcelUtils.writeToParcel(parcel, getMessagePushConfig());
        ParcelUtils.writeToParcel(parcel, Integer.valueOf(isCanIncludeExpansion() ? 1 : 0));
        ParcelUtils.writeToParcel(parcel, getExpansion());
        ParcelUtils.writeToParcel(parcel, getGroupReadReceiptInfoV2());
        ParcelUtils.writeToParcel(parcel, Integer.valueOf(isMayHasMoreMessagesBefore() ? 1 : 0));
        ParcelUtils.writeToParcel(parcel, Integer.valueOf(isEmptyContent() ? 1 : 0));
        ParcelUtils.writeToParcel(parcel, Integer.valueOf(isHasChanged() ? 1 : 0));
        ParcelUtils.writeToParcel(parcel, Integer.valueOf(isDisableUpdateLastMessage() ? 1 : 0));
        ParcelUtils.writeToParcel(parcel, Integer.valueOf(isOffline() ? 1 : 0));
        ParcelUtils.writeListToParcel(parcel, getDirectedUserIds());
        ParcelUtils.writeToParcel(parcel, Integer.valueOf(isNeedReceipt() ? 1 : 0));
        ParcelUtils.writeToParcel(parcel, Integer.valueOf(isSentReceipt() ? 1 : 0));
        ParcelUtils.writeToParcel(parcel, getModifyInfo());
    }

    public Conversation.ConversationType getConversationType() {
        if (this.conversationType == null) {
            this.conversationType = Conversation.ConversationType.setValue(0);
        }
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

    public int getMessageId() {
        return this.messageId;
    }

    public void setMessageId(int messageId) {
        this.messageId = messageId;
    }

    public MessageDirection getMessageDirection() {
        if (this.messageDirection == null) {
            this.messageDirection = MessageDirection.setValue(0);
        }
        return this.messageDirection;
    }

    public void setMessageDirection(MessageDirection messageDirection) {
        this.messageDirection = messageDirection;
    }

    public String getSenderUserId() {
        return this.senderUserId;
    }

    public void setSenderUserId(String senderUserId) {
        this.senderUserId = senderUserId;
    }

    public ReceivedStatus getReceivedStatus() {
        if (this.receivedStatus == null) {
            this.receivedStatus = new ReceivedStatus(0);
        }
        return this.receivedStatus;
    }

    public void setReceivedStatus(ReceivedStatus receivedStatus) {
        this.receivedStatus = receivedStatus;
    }

    public SentStatus getSentStatus() {
        if (this.sentStatus == null) {
            this.sentStatus = SentStatus.setValue(0);
        }
        return this.sentStatus;
    }

    public void setSentStatus(SentStatus sentStatus) {
        this.sentStatus = sentStatus;
    }

    public long getReceivedTime() {
        return this.receivedTime;
    }

    public void setReceivedTime(long receivedTime) {
        this.receivedTime = receivedTime;
    }

    public long getSentTime() {
        return this.sentTime;
    }

    public void setSentTime(long sentTime) {
        this.sentTime = sentTime;
    }

    public long getReadTime() {
        return this.readTime;
    }

    public void setReadTime(long readTime) {
        this.readTime = readTime;
    }

    public String getObjectName() {
        return this.objectName;
    }

    public void setObjectName(String objectName) {
        this.objectName = objectName;
    }

    public MessageContent getContent() {
        return this.content;
    }

    public void setContent(MessageContent content) {
        this.content = content;
    }

    public String getExtra() {
        return this.extra;
    }

    public void setExtra(String extra) {
        this.extra = extra;
    }

    public String getUId() {
        return this.UId;
    }

    public void setUId(String UId) {
        this.UId = UId;
    }

    public ReadReceiptInfo getReadReceiptInfo() {
        return this.readReceiptInfo;
    }

    public void setReadReceiptInfo(ReadReceiptInfo readReceiptInfo) {
        this.readReceiptInfo = readReceiptInfo;
    }

    public GroupReadReceiptInfoV2 getGroupReadReceiptInfoV2() {
        return this.readReceiptInfoV4;
    }

    public void setGroupReadReceiptInfoV2(GroupReadReceiptInfoV2 v2) {
        this.readReceiptInfoV4 = new ReadReceiptInfoV4(v2);
    }

    public ReadReceiptInfoV4 getReadReceiptInfoV4() {
        return this.readReceiptInfoV4;
    }

    public void setReadReceiptInfoV4(ReadReceiptInfoV4 readReceiptInfo) {
        this.readReceiptInfoV4 = readReceiptInfo;
    }

    public MessageConfig getMessageConfig() {
        return this.messageConfig;
    }

    public void setMessageConfig(MessageConfig messageConfig) {
        this.messageConfig = messageConfig;
    }

    public MessagePushConfig getMessagePushConfig() {
        return this.messagePushConfig;
    }

    public void setMessagePushConfig(MessagePushConfig messagePushConfig) {
        this.messagePushConfig = messagePushConfig;
    }

    public boolean isOffline() {
        return this.isOffline;
    }

    public void setOffline(boolean offLine) {
        this.isOffline = offLine;
    }

    public boolean isCanIncludeExpansion() {
        return this.canIncludeExpansion;
    }

    public void setCanIncludeExpansion(boolean canIncludeExpansion) {
        this.canIncludeExpansion = canIncludeExpansion;
    }

    public Map<String, String> getExpansion() {
        return this.expansion;
    }

    public void setExpansion(HashMap<String, String> expansion) {
        this.expansion = expansion;
    }

    public boolean isMayHasMoreMessagesBefore() {
        return this.mayHasMoreMessagesBefore;
    }

    private void setMayHasMoreMessagesBefore(boolean mayHasMoreMessagesBefore) {
        this.mayHasMoreMessagesBefore = mayHasMoreMessagesBefore;
    }

    public boolean isEmptyContent() {
        return this.isEmptyContent;
    }

    public boolean isHasChanged() {
        return this.hasChanged;
    }

    public void setHasChanged(boolean hasChanged) {
        this.hasChanged = hasChanged;
    }

    public boolean isDisableUpdateLastMessage() {
        return this.disableUpdateLastMessage;
    }

    public void setDisableUpdateLastMessage(boolean disableUpdateLastMessage) {
        this.disableUpdateLastMessage = disableUpdateLastMessage;
    }

    public List<String> getDirectedUserIds() {
        if (getConversationType() == Conversation.ConversationType.PRIVATE) {
            return null;
        }
        return this.directedUserIds;
    }

    public void setDirectedUserIds(List<String> directedUserIds) {
        this.directedUserIds = directedUserIds;
    }

    public boolean isNeedReceipt() {
        return this.needReceipt;
    }

    public void setNeedReceipt(boolean needReceipt) {
        this.needReceipt = needReceipt;
    }

    public boolean isSentReceipt() {
        return this.sentReceipt;
    }

    public void setSentReceipt(boolean sentReceipt) {
        this.sentReceipt = sentReceipt;
    }

    public MessageModifyInfo getModifyInfo() {
        return this.modifyInfo;
    }

    public void setModifyInfo(MessageModifyInfo modifyInfo) {
        this.modifyInfo = modifyInfo;
    }

    public MessageIdentifier getMessageIdentifier() {
        if (TextUtils.isEmpty(getTargetId()) || TextUtils.isEmpty(getUId()) || getConversationType() == null || Conversation.ConversationType.NONE.equals(getConversationType())) {
            return null;
        }
        return new MessageIdentifier(ConversationIdentifier.obtain(getConversationType(), getTargetId(), getChannelId()), getUId());
    }

    public int hashCode() {
        return super.hashCode();
    }

    public boolean equals(Object o) {
        if (o == null) {
            return false;
        }
        if (o instanceof Message) {
            return this.messageId == ((Message) o).getMessageId();
        }
        return super.equals(o);
    }

    public String toString() {
        return "Message{conversationType=" + this.conversationType + ", targetId='" + this.targetId + "', channelId='" + this.channelId + "', messageId=" + this.messageId + ", messageDirection=" + this.messageDirection + ", senderUserId='" + this.senderUserId + "', receivedStatus=" + this.receivedStatus + ", sentStatus=" + this.sentStatus + ", receivedTime=" + this.receivedTime + ", sentTime=" + this.sentTime + ", readTime=" + this.readTime + ", objectName='" + this.objectName + "', content=" + this.content + ", extra='" + this.extra + "', readReceiptInfo=" + this.readReceiptInfo + ", readReceiptInfoV4=" + this.readReceiptInfoV4 + ", messageConfig=" + this.messageConfig + ", messagePushConfig=" + this.messagePushConfig + ", isOffline=" + this.isOffline + ", canIncludeExpansion=" + this.canIncludeExpansion + ", expansion=" + this.expansion + ", expansionEx=" + this.expansionEx + ", UId='" + this.UId + "', directedUserIds=" + this.directedUserIds + ", mayHasMoreMessagesBefore=" + this.mayHasMoreMessagesBefore + ", isEmptyContent=" + this.isEmptyContent + ", hasChanged=" + this.hasChanged + ", disableUpdateLastMessage=" + this.disableUpdateLastMessage + ", needReceipt=" + this.needReceipt + ", sentReceipt=" + this.sentReceipt + ", modifyInfo=" + this.modifyInfo + '}';
    }

    public enum MessageDirection {
        SEND(1),
        RECEIVE(2);

        private final int value;

        MessageDirection(int value) {
            this.value = value;
        }

        public int getValue() {
            return this.value;
        }

        public static MessageDirection setValue(int code) {
            for (MessageDirection messageDirection : values()) {
                if (code == messageDirection.getValue()) {
                    return messageDirection;
                }
            }
            return SEND;
        }
    }

    public enum SentStatus {
        SENDING(10),
        FAILED(20),
        SENT(30),
        RECEIVED(40),
        READ(50),
        DESTROYED(60),
        CANCELED(70);

        private final int value;

        SentStatus(int value) {
            this.value = value;
        }

        public int getValue() {
            return this.value;
        }

        public static SentStatus setValue(int code) {
            for (SentStatus sentStatus : values()) {
                if (code == sentStatus.getValue()) {
                    return sentStatus;
                }
            }
            return SENDING;
        }
    }

    public static class ReceivedStatus {
        private static final int DOWNLOADED = 4;
        private static final int LISTENED = 2;
        private static final int MULTIPLERECEIVE = 16;
        private static final int READ = 1;
        private static final int RETRIEVED = 8;
        private int flag;
        private boolean isDownload;
        private boolean isListened;
        private boolean isMultipleReceive;
        private boolean isRead;
        private boolean isRetrieved;

        public ReceivedStatus(int flag) {
            this.flag = flag;
            this.isRead = (flag & 1) == 1;
            this.isListened = (flag & 2) == 2;
            this.isDownload = (flag & 4) == 4;
            this.isRetrieved = (flag & 8) == 8;
            this.isMultipleReceive = (flag & 16) == 16;
        }

        public int getFlag() {
            return this.flag;
        }

        public boolean isRead() {
            return this.isRead;
        }

        public void setRead() {
            this.flag |= 1;
            this.isRead = true;
        }

        public boolean isListened() {
            return this.isListened;
        }

        public void setListened() {
            this.flag |= 2;
            this.isListened = true;
        }

        public boolean isDownload() {
            return this.isDownload;
        }

        public void setDownload() {
            this.flag |= 4;
            this.isDownload = true;
        }

        public boolean isRetrieved() {
            return this.isRetrieved;
        }

        public void setRetrieved() {
            this.flag |= 8;
            this.isRetrieved = true;
        }

        public boolean isMultipleReceive() {
            return this.isMultipleReceive;
        }

        public void setMultipleReceive() {
            this.flag |= 16;
            this.isMultipleReceive = true;
        }
    }
}
