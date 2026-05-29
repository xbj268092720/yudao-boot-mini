package io.rong.imlib;

import android.net.Uri;
import io.rong.common.rlog.RLog;
import io.rong.imlib.IRongCoreCallback;
import io.rong.imlib.IRongCoreEnum;
import io.rong.imlib.model.BlockedMessageInfo;
import io.rong.imlib.model.Conversation;
import io.rong.imlib.model.ConversationIdentifier;
import io.rong.imlib.model.ConversationStatus;
import io.rong.imlib.model.GroupMessageDeliverInfo;
import io.rong.imlib.model.GroupMessageDeliverUser;
import io.rong.imlib.model.Message;
import io.rong.imlib.model.MessageContent;
import io.rong.imlib.model.PrivateMessageDeliverInfo;
import io.rong.imlib.model.ReadReceiptResponseV5;
import io.rong.imlib.model.ReceivedProfile;
import io.rong.imlib.model.RobotInfo;
import io.rong.imlib.model.SpeechToTextInfo;
import io.rong.imlib.model.StreamMessageChunkInfo;
import io.rong.imlib.model.TranslateItem;
import io.rong.imlib.model.UltraGroupChannelChangeTypeInfo;
import io.rong.imlib.model.UltraGroupChannelDisbandedInfo;
import io.rong.imlib.model.UltraGroupChannelUserKickedInfo;
import io.rong.imlib.model.UltraGroupTypingStatusInfo;
import io.rong.imlib.typingmessage.TypingStatus;
import io.rong.message.GIFMessage;
import io.rong.message.ImageMessage;
import io.rong.message.RecallNotificationMessage;
import java.util.Collection;
import java.util.HashMap;
import java.util.List;
import java.util.Map;

/* loaded from: classes2.dex */
public interface IRongCoreListener {

    public interface ConversationListener {
        void onConversationPulled(int code);

        void onConversationSync();
    }

    public interface ConversationStatusListener {
        void onConversationStatusSync(IRongCoreEnum.CoreErrorCode code);

        void onStatusChanged(ConversationStatus[] conversationStatus);
    }

    public interface ConversationTagListener {
        void onConversationTagChanged();
    }

    public interface DatabaseUpgradeStatusListener {
        void databaseIsUpgrading(int progress);

        void databaseUpgradeDidComplete(IRongCoreEnum.CoreErrorCode code);

        void databaseUpgradeWillStart();
    }

    public interface DestructCountDownTimerListener {
        void onStop(String messageId);

        void onTick(long untilFinished, String messageId);
    }

    public interface EncryptedSessionConnectionListener {
        void onEncryptedSessionCanceled(String targetId);

        void onEncryptedSessionEstablished(String targetId);

        void onEncryptedSessionRequest(String targetId, boolean isSuccess);

        void onEncryptedSessionResponse(String targetId);

        void onEncryptedSessionTerminated(String targetId);
    }

    public interface IGetGroupMessageDeliverListCallback {
        void onError(IRongCoreEnum.CoreErrorCode coreErrorCode);

        void onSuccess(int totalCount, List<GroupMessageDeliverUser> users);
    }

    public interface MessageBlockListener {
        void onMessageBlock(BlockedMessageInfo info);
    }

    public interface MessageDeliverListener {
        void onGroupMessageDelivered(String targetId, String channelId, int totalCount, List<GroupMessageDeliverInfo> groupMessageDeliverInfoList);

        void onPrivateMessageDelivered(List<PrivateMessageDeliverInfo> privateMessageDeliverInfoList);
    }

    public interface MessageExpansionListener {
        void onMessageExpansionRemove(List<String> keyArray, Message message);

        void onMessageExpansionUpdate(Map<String, String> expansion, Message message);
    }

    public interface MessageModifiedListener {
        void onMessageModified(List<Message> messages);

        void onModifiedMessageSyncCompleted();
    }

    public interface MessageReadReceiptV5Listener {
        void onMessageReceiptResponse(List<ReadReceiptResponseV5> responses);
    }

    public interface OnRecallMessageListener {
        boolean onMessageRecalled(Message message, RecallNotificationMessage recallNotificationMessage);
    }

    public interface OnReceiveDestructionMessageListener {
        void onReceive(Message message);
    }

    public interface PushNotificationListener {
        void OnPushNotificationChanged(long version);
    }

    public interface PushNotifyLevelListener {
        void OnNotifyQuietHour(int quietLevel, String startTime, int spanTime);

        void onNotifyLevelUpdate(String key, int level);
    }

    public interface RCLogInfoListener {
        void onRCLogInfoOccurred(String logStr);
    }

    public interface ReadReceiptListener {
        void onMessageReceiptRequest(Conversation.ConversationType type, String targetId, String messageUId);

        void onMessageReceiptResponse(Conversation.ConversationType type, String targetId, String messageUId, HashMap<String, Long> respondUserIdList);

        void onReadReceiptReceived(Message message);
    }

    public interface ReadReceiptV4Listener {
        void onGroupMessageReceiptResponse(Conversation.ConversationType type, String targetId, String channelId, String messageUId, int readCount, int totalCount);

        void onPrivateMessageReceiptResponse(Conversation.ConversationType conversationType, String targetId, String channelId, long readTime);
    }

    public interface RobotEventListener {
        void onRobotSyncCompleted(List<RobotInfo> robots, IRongCoreEnum.CoreErrorCode code);
    }

    public interface SpeechToTextListener {
        void onSpeechToTextComplete(SpeechToTextInfo info, String messageUId, IRongCoreEnum.CoreErrorCode coreErrorCode);
    }

    public interface StreamMessageRequestEventListener {
        void onComplete(String messageUid, IRongCoreEnum.CoreErrorCode code);

        void onData(Message message, StreamMessageChunkInfo chunkInfo);

        void onInit(String messageUid);
    }

    public interface SyncConversationReadStatusListener {
        void onSyncConversationReadStatus(Conversation.ConversationType type, String targetId);
    }

    public interface TagListener {
        void onTagChanged();
    }

    public interface TranslationListener {
        void onAutoTranslateStateDidChange(boolean isEnable);

        void onTranslationDidFinished(List<TranslateItem> translateItems);

        void onTranslationLanguageDidChange(String language);
    }

    public interface TypingStatusListener {
        void onTypingStatusChanged(Conversation.ConversationType type, String targetId, Collection<TypingStatus> typingStatusSet);
    }

    public interface UltraGroupChannelListener {
        void ultraGroupChannelDidDisbanded(List<UltraGroupChannelDisbandedInfo> infoList);

        void ultraGroupChannelTypeDidChanged(List<UltraGroupChannelChangeTypeInfo> infoList);

        void ultraGroupChannelUserDidKicked(List<UltraGroupChannelUserKickedInfo> infoList);
    }

    public interface UltraGroupConversationListener {
        void ultraGroupConversationListDidSync();
    }

    public interface UltraGroupMessageChangeListener {
        void onUltraGroupMessageExpansionUpdated(List<Message> messages);

        void onUltraGroupMessageModified(List<Message> messages);

        void onUltraGroupMessageRecalled(List<Message> messages);
    }

    public interface UltraGroupReadTimeListener {
        void onUltraGroupReadTimeReceived(String targetId, String channelId, long time);
    }

    public interface UltraGroupTypingStatusListener {
        void onUltraGroupTypingStatusChanged(List<UltraGroupTypingStatusInfo> infoList);
    }

    public interface UserGroupStatusListener {
        void userAddedTo(ConversationIdentifier identifier, String[] userGroupIds);

        void userGroupBindTo(ConversationIdentifier identifier, IRongCoreEnum.UltraGroupChannelType channelType, String[] userGroupIds);

        void userGroupDisbandFrom(ConversationIdentifier identifier, String[] userGroupIds);

        void userGroupUnbindFrom(ConversationIdentifier identifier, IRongCoreEnum.UltraGroupChannelType channelType, String[] userGroupIds);

        void userRemovedFrom(ConversationIdentifier identifier, String[] userGroupIds);
    }

    public interface UserSettingsListener {
        void onUserSettingsSync(IRongCoreEnum.CoreErrorCode code);
    }

    public interface ConnectionStatusListener {
        void onChanged(ConnectionStatus status);

        public enum ConnectionStatus {
            NETWORK_UNAVAILABLE(-1, "Network is unavailable."),
            CONNECTED(0, "Connect Success."),
            CONNECTING(1, "Connecting"),
            UNCONNECTED(2, "UNCONNECTED"),
            KICKED_OFFLINE_BY_OTHER_CLIENT(3, "Login on the other device, and be kicked offline."),
            TOKEN_INCORRECT(4, "Token incorrect."),
            CONN_USER_BLOCKED(6, "User blocked by admin"),
            SIGN_OUT(12, "user sign out"),
            SUSPEND(13, "SUSPEND"),
            TIMEOUT(14, "TIMEOUT"),
            CONNECTION_STATUS_PROXY_UNAVAILABLE(17, "proxy unavailable"),
            USER_ABANDON(19, "user is logout!");

            private int code;
            private String msg;

            ConnectionStatus(int code, String msg) {
                this.code = code;
                this.msg = msg;
            }

            public static ConnectionStatus valueOf(int code) {
                for (ConnectionStatus connectionStatus : values()) {
                    if (connectionStatus.code == code) {
                        return connectionStatus;
                    }
                }
                RLog.d("ConnectionStatus", "valueOf,IRongCoreEnum.CoreErrorCode:" + code);
                return CONNECTING;
            }

            public int getValue() {
                return this.code;
            }

            public String getMessage() {
                return this.msg;
            }
        }
    }

    public interface OnReceiveMessageListener {
        boolean onReceived(Message message, int left);

        default boolean onReceived(Message message, ReceivedProfile profile) {
            onReceived(message, profile.getLeft());
            return false;
        }
    }

    public static abstract class OnReceiveMessageWrapperListener implements OnReceiveMessageListener {
        public void onOfflineMessageSyncCompleted() {
        }

        public abstract boolean onReceived(Message message, int left, boolean hasPackage, boolean offline);

        @Override // io.rong.imlib.IRongCoreListener.OnReceiveMessageListener
        public final boolean onReceived(Message message, int left) {
            return onReceived(message, left, false, false);
        }

        @Override // io.rong.imlib.IRongCoreListener.OnReceiveMessageListener
        public boolean onReceived(Message message, ReceivedProfile profile) {
            if (profile == null) {
                return onReceived(message, 0, false, false);
            }
            return onReceived(message, profile.getLeft(), profile.hasPackage(), profile.isOffline());
        }
    }

    public static class UploadImageStatusListener {
        protected IRongCoreCallback.SendImageMessageWithUploadListenerCallback callback;
        protected Message message;
        protected String pushContent;
        protected String pushData;

        public UploadImageStatusListener(Message message, String pushContent, String pushData, IRongCoreCallback.SendImageMessageWithUploadListenerCallback callback) {
            this.callback = callback;
            this.message = message;
            this.pushContent = pushContent;
            this.pushData = pushData;
        }

        public IRongCoreCallback.SendImageMessageWithUploadListenerCallback getCallback() {
            return this.callback;
        }

        public Message getMessage() {
            return this.message;
        }

        public String getPushContent() {
            return this.pushContent;
        }

        public String getPushData() {
            return this.pushData;
        }

        public void update(int progress) {
            IRongCoreCallback.SendImageMessageWithUploadListenerCallback sendImageMessageWithUploadListenerCallback = this.callback;
            if (sendImageMessageWithUploadListenerCallback != null) {
                sendImageMessageWithUploadListenerCallback.onProgress(this.message, progress);
            }
        }

        public void error() {
            if (this.callback != null) {
                this.message.setSentStatus(Message.SentStatus.FAILED);
                RongCoreClient.getInstance().setMessageSentStatus(this.message, null);
                this.callback.onFail(this.message, IRongCoreEnum.CoreErrorCode.RC_MSG_SEND_FAIL);
            }
        }

        public void success(final Uri uploadedUri) {
            if (uploadedUri == null) {
                RLog.e("UploadImageStatusListener", "UploadImageStatusListener uri is null.");
                IRongCoreCallback.SendImageMessageWithUploadListenerCallback sendImageMessageWithUploadListenerCallback = this.callback;
                if (sendImageMessageWithUploadListenerCallback != null) {
                    sendImageMessageWithUploadListenerCallback.onFail(this.message, IRongCoreEnum.CoreErrorCode.RC_MSG_SEND_FAIL);
                    return;
                }
                return;
            }
            MessageContent content = this.message.getContent();
            if (content instanceof ImageMessage) {
                ((ImageMessage) content).setRemoteUri(uploadedUri);
            } else if (content instanceof GIFMessage) {
                ((GIFMessage) content).setRemoteUri(uploadedUri);
            }
            RongCoreClientImpl.getInstanceForInterior().internalSendImageMessage(this.message, this.pushContent, this.pushData, new IRongCoreCallback.SendImageMessageCallback() { // from class: io.rong.imlib.IRongCoreListener.UploadImageStatusListener.1
                @Override // io.rong.imlib.IRongCoreCallback.SendImageMessageCallback
                public void onAttached(Message message) {
                }

                @Override // io.rong.imlib.IRongCoreCallback.SendImageMessageCallback
                void onFail(Message message, IRongCoreEnum.CoreErrorCode code) {
                }

                @Override // io.rong.imlib.IRongCoreCallback.SendImageMessageCallback
                public void onProgress(Message message, int progress) {
                }

                @Override // io.rong.imlib.IRongCoreCallback.SendImageMessageCallback
                public void onSuccess(Message message) {
                    if (UploadImageStatusListener.this.callback != null) {
                        UploadImageStatusListener.this.callback.onSuccess(message);
                    }
                }

                @Override // io.rong.imlib.IRongCoreCallback.SendImageMessageCallback
                public void onError(Message message, IRongCoreEnum.CoreErrorCode errorCode) {
                    if (UploadImageStatusListener.this.callback != null) {
                        UploadImageStatusListener.this.callback.onError(message, errorCode);
                    }
                }
            });
        }
    }

    public enum UserGroupEventType {
        UNKNOWN(0),
        DELETED_GROUP(1),
        ADD_USER(2),
        DELETE_USER(3),
        BIND_GROUP(4),
        DISBAND_GROUP(5);

        private int code;

        UserGroupEventType(int code) {
            this.code = code;
        }

        public static UserGroupEventType valueOfCode(int code) {
            for (UserGroupEventType userGroupEventType : values()) {
                if (userGroupEventType.code == code) {
                    return userGroupEventType;
                }
            }
            return UNKNOWN;
        }

        public int getValue() {
            return this.code;
        }
    }
}
