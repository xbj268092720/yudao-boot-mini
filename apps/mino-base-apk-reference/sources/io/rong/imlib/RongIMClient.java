package io.rong.imlib;

import android.app.Activity;
import android.app.Application;
import android.content.Context;
import io.rong.common.fwlog.FwLog;
import io.rong.common.rlog.RLog;
import io.rong.common.rlog.RLogReporter;
import io.rong.imlib.IOperationCallback;
import io.rong.imlib.IRongCallback;
import io.rong.imlib.IRongCoreCallback;
import io.rong.imlib.IRongCoreEnum;
import io.rong.imlib.IRongCoreListener;
import io.rong.imlib.RongCommonDefine;
import io.rong.imlib.chatroom.base.RongChatRoomClient;
import io.rong.imlib.cs.CustomServiceConfig;
import io.rong.imlib.cs.CustomServiceManager;
import io.rong.imlib.cs.ICustomServiceListener;
import io.rong.imlib.cs.model.CSCustomServiceInfo;
import io.rong.imlib.discussion.model.Discussion;
import io.rong.imlib.ipc.IpcCallbackProxy;
import io.rong.imlib.location.RealTimeLocationConstant;
import io.rong.imlib.location.RealTimeLocationType;
import io.rong.imlib.model.ChatRoomInfo;
import io.rong.imlib.model.ConnectOption;
import io.rong.imlib.model.Conversation;
import io.rong.imlib.model.ConversationStatus;
import io.rong.imlib.model.DownloadInfo;
import io.rong.imlib.model.Message;
import io.rong.imlib.model.MessageContent;
import io.rong.imlib.model.RCIMProxy;
import io.rong.imlib.model.RemoteHistoryMsgOption;
import io.rong.imlib.model.SearchConversationResult;
import io.rong.imlib.model.SendMessageOption;
import io.rong.imlib.publicservice.model.PublicServiceProfile;
import io.rong.imlib.publicservice.model.PublicServiceProfileList;
import io.rong.imlib.typingmessage.TypingMessageManager;
import io.rong.imlib.typingmessage.TypingStatus;
import io.rong.message.RecallNotificationMessage;
import java.util.Collection;
import java.util.HashMap;
import java.util.List;
import java.util.Map;

/* loaded from: classes2.dex */
public abstract class RongIMClient {
    private static final String TAG = "RongIMClient";

    public interface ChatRoomActionListener {
        void onError(String chatRoomId, ErrorCode code);

        void onJoined(String chatRoomId);

        void onJoining(String chatRoomId);

        void onQuited(String chatRoomId);
    }

    public interface ConversationStatusListener {
        void onStatusChanged(ConversationStatus[] conversationStatus);
    }

    public static abstract class CreateDiscussionCallback extends ResultCallback<String> {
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

    public static abstract class GetBlacklistCallback extends ResultCallback<String[]> {
    }

    public interface KVStatusListener {
        void onChatRoomKVRemove(String roomId, Map<String, String> chatRoomKvMap);

        void onChatRoomKVSync(String roomId);

        void onChatRoomKVUpdate(String roomId, Map<String, String> chatRoomKvMap);
    }

    public interface MessageExpansionListener {
        void onMessageExpansionRemove(List<String> keyArray, Message message);

        void onMessageExpansionUpdate(Map<String, String> expansion, Message message);
    }

    public interface OnRecallMessageListener {
        boolean onMessageRecalled(Message message, RecallNotificationMessage recallNotificationMessage);
    }

    public interface OnReceiveDestructionMessageListener {
        void onReceive(Message message);
    }

    public interface OnReceiveMessageListener extends IRongCoreListener.OnReceiveMessageListener {
    }

    public static abstract class OnReceiveMessageWrapperListener extends IRongCoreListener.OnReceiveMessageWrapperListener {
    }

    public static abstract class OperationCallback extends Callback {
    }

    public interface RCLogInfoListener {
        void onRCLogInfoOccurred(String logStr);
    }

    public interface ReadReceiptListener {
        void onMessageReceiptRequest(Conversation.ConversationType type, String targetId, String messageUId);

        void onMessageReceiptResponse(Conversation.ConversationType type, String targetId, String messageUId, HashMap<String, Long> respondUserIdList);

        void onReadReceiptReceived(Message message);
    }

    public interface RealTimeLocationListener {
        void onError(RealTimeLocationConstant.RealTimeLocationErrorCode errorCode);

        void onParticipantsJoin(String userId);

        void onParticipantsQuit(String userId);

        void onReceiveLocation(double latitude, double longitude, String userId);

        void onReceiveLocationWithType(double latitude, double longitude, RealTimeLocationType type, String userId);

        void onStatusChange(RealTimeLocationConstant.RealTimeLocationStatus status);
    }

    public static abstract class SendMediaMessageCallback extends SendImageMessageCallback {
    }

    public interface SyncConversationReadStatusListener {
        void onSyncConversationReadStatus(Conversation.ConversationType type, String targetId);
    }

    public enum TimestampOrder {
        RC_TIMESTAMP_DESC,
        RC_TIMESTAMP_ASC
    }

    public interface TypingStatusListener {
        void onTypingStatusChanged(Conversation.ConversationType type, String targetId, Collection<TypingStatus> typingStatusSet);
    }

    public static String getVersion() {
        return "5.36.0";
    }

    public abstract void addMemberToDiscussion(final String discussionId, final List<String> userIdList, final OperationCallback callback);

    public abstract void addRealTimeLocationListener(final Conversation.ConversationType conversationType, final String targetId, final RealTimeLocationListener listener);

    public abstract void addToBlacklist(final String userId, final OperationCallback callback);

    public abstract void appOnStart();

    public abstract void batchInsertMessage(final List<Message> messages, final ResultCallback<Boolean> callback);

    public abstract void beginDestructMessage(Message message, final DestructCountDownTimerListener pListener);

    public abstract void bindChatRoomWithRTCRoom(String chatRoomId, String RTCRoomId, final OperationCallback callback);

    public abstract void cancelDownloadMediaMessage(final Message message, final OperationCallback callback);

    public abstract void cancelSDKHeartBeat();

    public abstract void cancelSendMediaMessage(final Message message, final OperationCallback callback);

    public abstract void cleanHistoryMessages(final Conversation.ConversationType conversationType, final String targetId, final long recordTime, final boolean cleanRemote, final OperationCallback callback);

    public abstract void cleanRemoteHistoryMessages(final Conversation.ConversationType conversationType, final String targetId, final long recordTime, final OperationCallback callback);

    public abstract void clearConversations(final ResultCallback callback, final Conversation.ConversationType... conversationTypes);

    public abstract void clearMessages(final Conversation.ConversationType conversationType, final String targetId, final ResultCallback<Boolean> callback);

    public abstract void clearMessagesUnreadStatus(final Conversation.ConversationType conversationType, final String targetId, final long timestamp, final OperationCallback callback);

    public abstract void clearMessagesUnreadStatus(final Conversation.ConversationType conversationType, final String targetId, final ResultCallback<Boolean> callback);

    public abstract void clearTextMessageDraft(Conversation.ConversationType conversationType, String targetId, final ResultCallback<Boolean> callback);

    public abstract void createDiscussion(final String name, final List<String> userIdList, final CreateDiscussionCallback callback);

    public abstract void deleteMessages(final Conversation.ConversationType conversationType, final String targetId, final ResultCallback<Boolean> callback);

    public abstract void deleteMessages(final int[] messageIds, final ResultCallback<Boolean> callback);

    public abstract void deleteRemoteMessages(final Conversation.ConversationType conversationType, final String targetId, final Message[] messages, final OperationCallback callback);

    public abstract void disconnect();

    public abstract void disconnect(final boolean isReceivePush);

    public abstract void downloadMedia(Conversation.ConversationType conversationType, String targetId, final MediaType mediaType, final String imageUrl, final DownloadMediaCallback callback);

    public abstract void downloadMediaFile(final String fileUniqueId, final String fileUrl, final String fileName, final String path, final IRongCallback.IDownloadMediaFileCallback callback);

    public abstract void downloadMediaMessage(final Message message, final IRongCallback.IDownloadMediaMessageCallback callback);

    public abstract void evaluateCustomService(String kefuId, int source, CustomServiceConfig.CSEvaSolveStatus solveStatus, String suggest, String dialogId);

    public abstract void evaluateCustomService(String kefuId, int source, CustomServiceConfig.CSEvaSolveStatus resolvestatus, String tagText, String suggest, String dialogId, String extra);

    public abstract void evaluateCustomService(String kefuId, int source, String suggest, String dialogId);

    public abstract void evaluateCustomService(String kefuId, boolean isRobotResolved, String knowledgeId);

    public abstract void forceRemoveChatRoomEntry(final String chatRoomId, final String key, final Boolean sendNotification, final String notificationExtra, final OperationCallback callback);

    public abstract void forceSetChatRoomEntry(final String chatRoomId, final String key, final String value, final boolean sendNotification, final boolean autoDelete, final String notificationExtra, final OperationCallback callback);

    public abstract void getAllChatRoomEntries(final String chatRoomId, final ResultCallback<Map<String, String>> callback);

    public abstract void getBlacklist(final GetBlacklistCallback callback);

    public abstract void getBlacklistStatus(final String userId, final ResultCallback<BlacklistStatus> callback);

    public abstract void getBlockedConversationList(final ResultCallback<List<Conversation>> callback, final Conversation.ConversationType... conversationTypes);

    public abstract void getChatRoomEntry(final String chatRoomId, final String key, final ResultCallback<Map<String, String>> callback);

    public abstract void getChatRoomInfo(final String chatRoomId, final int defMemberCount, final ChatRoomInfo.ChatRoomMemberOrder order, final ResultCallback<ChatRoomInfo> callback);

    public abstract void getChatroomHistoryMessages(final String targetId, final long recordTime, final int count, final TimestampOrder order, final IRongCallback.IChatRoomHistoryMessageCallback callback);

    public abstract void getConversation(final Conversation.ConversationType conversationType, final String targetId, final ResultCallback<Conversation> callback);

    public abstract void getConversationList(final ResultCallback<List<Conversation>> callback);

    public abstract void getConversationList(final ResultCallback<List<Conversation>> callback, final Conversation.ConversationType... conversationTypes);

    public abstract void getConversationListByPage(final ResultCallback<List<Conversation>> callback, final long timeStamp, final int count, final Conversation.ConversationType... conversationTypes);

    public abstract void getConversationNotificationStatus(final Conversation.ConversationType conversationType, final String targetId, final ResultCallback<Conversation.ConversationNotificationStatus> callback);

    public abstract ConnectionStatusListener.ConnectionStatus getCurrentConnectionStatus();

    public abstract RCIMProxy getCurrentProxy();

    public abstract String getCurrentUserId();

    public abstract long getDeltaTime();

    public abstract void getDiscussion(final String discussionId, final ResultCallback<Discussion> callback);

    public abstract void getDownloadInfo(String tag, final ResultCallback<DownloadInfo> callback);

    public abstract int getGIFLimitSize();

    @Deprecated
    public abstract List<Message> getHistoryMessages(Conversation.ConversationType conversationType, String targetId, int oldestMessageId, int count);

    @Deprecated
    public abstract List<Message> getHistoryMessages(Conversation.ConversationType conversationType, String targetId, String objectName, int oldestMessageId, int count);

    public abstract void getHistoryMessages(final Conversation.ConversationType conversationType, final String targetId, final int oldestMessageId, final int count, final ResultCallback<List<Message>> callback);

    public abstract void getHistoryMessages(final Conversation.ConversationType conversationType, final String targetId, final long sentTime, final int before, final int after, final ResultCallback<List<Message>> resultCallback);

    public abstract void getHistoryMessages(final Conversation.ConversationType conversationType, final String targetId, final String objectName, final int baseMessageId, final int count, final RongCommonDefine.GetMessageDirection direction, final ResultCallback<List<Message>> callback);

    public abstract void getHistoryMessages(final Conversation.ConversationType conversationType, final String targetId, final String objectName, final int oldestMessageId, final int count, final ResultCallback<List<Message>> callback);

    public abstract void getHistoryMessages(final Conversation.ConversationType conversationType, final String targetId, final List<String> objectNames, final long timestamp, final int count, final RongCommonDefine.GetMessageDirection direction, final ResultCallback<List<Message>> callback);

    public abstract void getLatestMessages(final Conversation.ConversationType conversationType, final String targetId, final int count, final ResultCallback<List<Message>> callback);

    public abstract void getMessage(final int messageId, final ResultCallback<Message> callback);

    public abstract void getMessageByUid(final String uid, final ResultCallback<Message> callback);

    public abstract void getMessageCount(final Conversation.ConversationType conversationType, final String targetId, final ResultCallback<Integer> callback);

    public abstract void getNotificationQuietHours(final GetNotificationQuietHoursCallback callback);

    public abstract void getOfflineMessageDuration(final ResultCallback<String> callback);

    @Deprecated
    public abstract void getPrivateDownloadToken(final String fileName, final IRongCoreCallback.ResultCallback<String> callback);

    public abstract void getPublicServiceList(final ResultCallback<PublicServiceProfileList> callback);

    public abstract void getPublicServiceProfile(final Conversation.PublicServiceType publicServiceType, final String publicServiceId, final ResultCallback<PublicServiceProfile> callback);

    public abstract void getPushContentShowStatus(final ResultCallback<Boolean> callback);

    public abstract void getPushLanguage(final ResultCallback<PushLanguage> callback);

    public abstract void getPushReceiveStatus(final ResultCallback<Boolean> callback);

    public abstract RealTimeLocationConstant.RealTimeLocationErrorCode getRealTimeLocation(Conversation.ConversationType conversationType, String targetId);

    public abstract RealTimeLocationConstant.RealTimeLocationStatus getRealTimeLocationCurrentState(Conversation.ConversationType conversationType, String targetId);

    public abstract List<String> getRealTimeLocationParticipants(Conversation.ConversationType conversationType, String targetId);

    public abstract void getRemoteHistoryMessages(final Conversation.ConversationType conversationType, final String targetId, final long dateTime, final int count, final ResultCallback<List<Message>> callback);

    public abstract void getRemoteHistoryMessages(final Conversation.ConversationType conversationType, final String targetId, final RemoteHistoryMsgOption remoteHistoryMsgOption, final ResultCallback<List<Message>> callback);

    public abstract long getSendTimeByMessageId(int messageId);

    public abstract void getTextMessageDraft(final Conversation.ConversationType conversationType, final String targetId, final ResultCallback<String> callback);

    public abstract void getTheFirstUnreadMessage(final Conversation.ConversationType conversationType, final String targetId, final ResultCallback<Message> callback);

    public abstract void getTopConversationList(final ResultCallback<List<Conversation>> callback, final Conversation.ConversationType... conversationTypes);

    public abstract Activity getTopForegroundActivity();

    public abstract void getTotalUnreadCount(final ResultCallback<Integer> callback);

    public abstract void getTotalUnreadCount(final ResultCallback<Integer> callback, final Conversation... conversations);

    public abstract Collection<TypingStatus> getTypingUserListFromConversation(Conversation.ConversationType conversationType, String targetId);

    public abstract void getUnreadCount(final ResultCallback<Integer> callback, final Conversation.ConversationType... conversationTypes);

    public abstract void getUnreadCount(final Conversation.ConversationType conversationType, final String targetId, final ResultCallback<Integer> callback);

    public abstract void getUnreadCount(final Conversation.ConversationType[] conversationTypes, final ResultCallback<Integer> callback);

    public abstract void getUnreadCount(final Conversation.ConversationType[] conversationTypes, final boolean containBlocked, final ResultCallback<Integer> callback);

    public abstract void getUnreadMentionedMessages(final Conversation.ConversationType conversationType, final String targetId, final ResultCallback<List<Message>> callback);

    public abstract void getVendorToken(final ResultCallback<String> resultCallback);

    public abstract int getVideoLimitTime();

    public abstract void insertIncomingMessage(final Conversation.ConversationType type, final String targetId, final String senderUserId, final Message.ReceivedStatus receivedStatus, final MessageContent content, final long sentTime, final ResultCallback<Message> resultCallback);

    public abstract void insertIncomingMessage(Conversation.ConversationType type, String targetId, String senderUserId, Message.ReceivedStatus receivedStatus, MessageContent content, ResultCallback<Message> resultCallback);

    public abstract void insertOutgoingMessage(final Conversation.ConversationType type, final String targetId, final Message.SentStatus sentStatus, final MessageContent content, final long sentTime, final ResultCallback<Message> resultCallback);

    public abstract void insertOutgoingMessage(Conversation.ConversationType type, String targetId, Message.SentStatus sentStatus, MessageContent content, ResultCallback<Message> resultCallback);

    public abstract boolean isFileDownloading(int messageId);

    public abstract boolean isFileDownloading(String uid);

    public abstract void joinChatRoom(final String chatRoomId, final int defMessageCount, final OperationCallback callback);

    public abstract void joinExistChatRoom(final String chatRoomId, final int defMessageCount, final OperationCallback callback);

    public abstract RealTimeLocationConstant.RealTimeLocationErrorCode joinRealTimeLocation(final Conversation.ConversationType conversationType, final String targetId);

    public abstract void leaveMessageCustomService(String kefuId, Map<String, String> contentMap, final OperationCallback operationCallback);

    public abstract void logout();

    public abstract void pauseDownloadMediaFile(final String fileUniqueId, final OperationCallback callback);

    public abstract void pauseDownloadMediaMessage(final Message message, final OperationCallback callback);

    public abstract void quitChatRoom(final String chatRoomId, final OperationCallback callback);

    public abstract void quitDiscussion(final String discussionId, final OperationCallback callback);

    public abstract void quitRealTimeLocation(final Conversation.ConversationType conversationType, final String targetId);

    public abstract void recallMessage(final Message message, final String pushContent, final ResultCallback<RecallNotificationMessage> callback);

    public abstract void removeChatRoomEntry(final String chatRoomId, final String key, final Boolean sendNotification, final String notificationExtra, final OperationCallback callback);

    public abstract void removeConversation(final Conversation.ConversationType conversationType, final String targetId, final ResultCallback<Boolean> callback);

    public abstract void removeFromBlacklist(final String userId, final OperationCallback callback);

    public abstract void removeMemberFromDiscussion(final String discussionId, final String userId, final OperationCallback callback);

    public abstract void removeMessageExpansion(final List<String> keyArray, final String messageUId, final OperationCallback callback);

    public abstract void removeNotificationQuietHours(final OperationCallback callback);

    public abstract void removeRealTimeLocationObserver(final Conversation.ConversationType conversationType, final String targetId);

    public abstract void saveTextMessageDraft(Conversation.ConversationType conversationType, String targetId, final String content, final ResultCallback<Boolean> callback);

    public abstract void searchConversations(final String keyword, final Conversation.ConversationType[] conversationTypes, final String[] objectNames, final ResultCallback<List<SearchConversationResult>> resultCallback);

    public abstract void searchMessages(final Conversation.ConversationType conversationType, final String targetId, final String keyword, final int count, final long beginTime, final ResultCallback<List<Message>> resultCallback);

    public abstract void searchMessagesByUser(final Conversation.ConversationType conversationType, final String targetId, final String userId, final int count, final long beginTime, final ResultCallback<List<Message>> resultCallback);

    public abstract void searchPublicService(final SearchType searchType, final String keywords, final ResultCallback<PublicServiceProfileList> callback);

    public abstract void searchPublicServiceByType(Conversation.PublicServiceType publicServiceType, final SearchType searchType, final String keywords, final ResultCallback<PublicServiceProfileList> callback);

    public abstract void selectCustomServiceGroup(String kefuId, String groupId);

    public abstract void sendDirectionalMediaMessage(final Message message, final String[] userIds, final String pushContent, final String pushData, final IRongCallback.ISendMediaMessageCallback callback);

    public abstract void sendDirectionalMessage(Conversation.ConversationType type, String targetId, MessageContent content, final String[] userIds, final String pushContent, final String pushData, final IRongCallback.ISendMessageCallback callback);

    public abstract void sendImageMessage(Conversation.ConversationType type, String targetId, MessageContent content, String pushContent, String pushData, final SendImageMessageCallback callback);

    public abstract void sendImageMessage(Message message, final String pushContent, final String pushData, final SendImageMessageCallback callback);

    public abstract void sendImageMessage(final Message message, final String pushContent, final String pushData, final SendImageMessageWithUploadListenerCallback callback);

    public abstract void sendLocationMessage(final Message message, final String pushContent, final String pushData, final IRongCallback.ISendMessageCallback sendMessageCallback);

    public abstract void sendMediaMessage(final Message message, final String pushContent, final String pushData, final IRongCallback.ISendMediaMessageCallback callback);

    public abstract void sendMediaMessage(final Message message, final String pushContent, final String pushData, final IRongCallback.ISendMediaMessageCallbackWithUploader callback);

    public abstract void sendMediaMessage(final Message message, final String pushContent, final String pushData, final SendMessageOption option, final IRongCallback.ISendMediaMessageCallback callback);

    public abstract void sendMediaMessage(final Message message, final String pushContent, final String pushData, final SendMessageOption option, final IRongCallback.ISendMediaMessageCallbackWithUploader callback);

    public abstract void sendMessage(final Conversation.ConversationType type, final String targetId, final MessageContent content, final String pushContent, final String pushData, IRongCallback.ISendMessageCallback callback);

    public abstract void sendMessage(final Message message, final String pushContent, final String pushData, final IRongCallback.ISendMessageCallback callback);

    public abstract void sendMessage(final Message message, final String pushContent, final String pushData, final SendMessageOption option, final IRongCallback.ISendMessageCallback callback);

    public abstract void sendPing();

    public abstract void sendReadReceiptMessage(Conversation.ConversationType conversationType, String targetId, long timestamp);

    public abstract void sendReadReceiptMessage(Conversation.ConversationType conversationType, String targetId, long timestamp, final IRongCallback.ISendMessageCallback callback);

    public abstract void sendReadReceiptRequest(final Message message, final OperationCallback callback);

    public abstract void sendReadReceiptResponse(Conversation.ConversationType type, String targetId, final List<Message> messageList, final OperationCallback callback);

    public abstract void sendTypingStatus(Conversation.ConversationType conversationType, String targetId, String typingContentType);

    public abstract void setAppVer(String appVer);

    public abstract void setChatRoomEntry(final String chatRoomId, final String key, final String value, final boolean sendNotification, final boolean autoDelete, final String notificationExtra, final OperationCallback callback);

    public abstract void setConversationNotificationStatus(final Conversation.ConversationType conversationType, final String targetId, final Conversation.ConversationNotificationStatus notificationStatus, final ResultCallback<Conversation.ConversationNotificationStatus> callback);

    public abstract void setConversationStatusListener(final ConversationStatusListener listener);

    public abstract void setConversationToTop(final Conversation.ConversationType conversationType, final String id, final boolean isTop, final ResultCallback<Boolean> callback);

    public abstract void setConversationToTop(final Conversation.ConversationType conversationType, final String id, final boolean isTop, final boolean needCreate, final ResultCallback<Boolean> callback);

    public abstract void setCustomServiceHumanEvaluateListener(CustomServiceManager.OnHumanEvaluateListener listener);

    public abstract void setDiscussionInviteStatus(final String discussionId, final DiscussionInviteStatus status, final OperationCallback callback);

    public abstract void setDiscussionName(final String discussionId, final String name, final OperationCallback callback);

    public abstract void setKVStatusListener(final KVStatusListener listener);

    public abstract void setMessageBlockListener(IRongCoreListener.MessageBlockListener listener);

    public abstract void setMessageExpansionListener(final MessageExpansionListener listener);

    public abstract void setMessageExtra(final int messageId, final String value, final ResultCallback<Boolean> callback);

    public abstract void setMessageReadTime(final long messageId, final long timestamp, final OperationCallback callback);

    public abstract void setMessageReceivedStatus(final int messageId, final Message.ReceivedStatus receivedStatus, final ResultCallback<Boolean> callback);

    public abstract void setMessageSentStatus(final Message message, final ResultCallback<Boolean> callback);

    public abstract void setNotificationQuietHours(final String startTime, final int spanMinutes, final OperationCallback callback);

    public abstract void setOfflineMessageDuration(final int duration, final ResultCallback<Long> callback);

    public abstract void setOnReceiveDestructionMessageListener(final OnReceiveDestructionMessageListener listener);

    public abstract boolean setProxy(RCIMProxy proxy);

    public abstract void setPushContentShowStatus(boolean showStatus, final OperationCallback callback);

    public abstract void setPushLanguage(PushLanguage language, final OperationCallback callback);

    public abstract void setPushLanguageCode(String language, final OperationCallback callback);

    public abstract void setPushReceiveStatus(boolean receiveStatus, final OperationCallback callback);

    public abstract void setRLogFileMaxSize(long pSize);

    public abstract void setRLogLevel(int pLevel);

    public abstract void setReconnectKickEnable(final boolean enable);

    public abstract void setSyncConversationReadStatusListener(final SyncConversationReadStatusListener listener);

    public abstract void setUploadCallback(RLogReporter.UploadCallback pCallback);

    public abstract void startCustomService(String kefuId, ICustomServiceListener listener, CSCustomServiceInfo customServiceInfo);

    public abstract RealTimeLocationConstant.RealTimeLocationErrorCode startRealTimeLocation(final Conversation.ConversationType conversationType, final String targetId);

    public abstract void stopCustomService(String kefuId);

    public abstract void stopDestructMessage(Message message);

    public abstract void subscribePublicService(final Conversation.PublicServiceType publicServiceType, final String publicServiceId, final OperationCallback callback);

    public abstract void supportResumeBrokenTransfer(final String url, final ResultCallback<Boolean> callback);

    public abstract void switchAppKey(final String appKey);

    public abstract void switchToHumanMode(String kefuId);

    public abstract void syncConversationReadStatus(Conversation.ConversationType type, String targetId, long timestamp, final OperationCallback callback);

    public abstract void testProxy(RCIMProxy proxy, String testHost, Callback callback);

    public abstract void unsubscribePublicService(final Conversation.PublicServiceType publicServiceType, final String publicServiceId, final OperationCallback callback);

    public abstract void updateConversationInfo(final Conversation.ConversationType conversationType, final String targetId, final String title, final String portrait, final ResultCallback callback);

    public abstract void updateMessageExpansion(final Map<String, String> expansion, final String messageUId, final OperationCallback callback);

    public abstract void updateRealTimeLocationStatus(Conversation.ConversationType conversationType, String targetId, double latitude, double longitude, RealTimeLocationType realTimeLocationType);

    public abstract void uploadRLog();

    public static RongIMClient getInstance() {
        return RongIMClientImpl.getInstanceForInterior();
    }

    public static void init(Application application, String appKey) {
        RongCoreClient.init(application, appKey, true, null);
    }

    public static void init(Context context) {
        RongCoreClient.init(context, null, true, null);
    }

    public static void init(Context context, String appKey) {
        RongCoreClient.init(context, appKey, true, null);
    }

    public static void init(Context context, String appKey, boolean enablePush) {
        RongCoreClient.init(context, appKey, enablePush, null);
    }

    public static void init(Context context, String appKey, boolean enablePush, Boolean isMainProcess) {
        RongCoreClient.init(context, appKey, enablePush, isMainProcess);
    }

    public static RongIMClient connect(final String token, final ConnectCallback connectCallback) {
        return connect(token, -1, connectCallback);
    }

    public static RongIMClient connect(final String token, final int timeLimit, final ConnectCallback connectCallback) {
        return RongIMClientImpl.connectForInterior(ConnectOption.obtain(token, timeLimit), connectCallback);
    }

    public static void setConnectionStatusListener(final ConnectionStatusListener listener) {
        RongCoreClient.setConnectionStatusListener(new IRongCoreListener.ConnectionStatusListener() { // from class: io.rong.imlib.RongIMClient.1
            @Override // io.rong.imlib.IRongCoreListener.ConnectionStatusListener
            public void onChanged(IRongCoreListener.ConnectionStatusListener.ConnectionStatus status) {
                ConnectionStatusListener connectionStatusListener = listener;
                if (connectionStatusListener != null) {
                    connectionStatusListener.onChanged(ConnectionStatusListener.ConnectionStatus.valueOf(status.getValue()));
                }
            }
        });
    }

    @Deprecated
    public static void setOnReceiveMessageListener(final IRongCoreListener.OnReceiveMessageListener listener) {
        RongCoreClient.setOnReceiveMessageListener(listener);
    }

    public static boolean addOnReceiveMessageListener(io.rong.imlib.listener.OnReceiveMessageWrapperListener listener) {
        return RongCoreClient.addOnReceiveMessageListener(listener);
    }

    public static boolean removeOnReceiveMessageListener(io.rong.imlib.listener.OnReceiveMessageWrapperListener listener) {
        return RongCoreClient.removeOnReceiveMessageListener(listener);
    }

    @Deprecated
    public static void registerMessageType(Class<? extends MessageContent> messageContentClass) {
        RongCoreClient.registerMessageType(messageContentClass);
    }

    public static void registerMessageType(List<Class<? extends MessageContent>> messageContentClassList) {
        RongCoreClient.registerMessageType(messageContentClassList);
    }

    public static void setTypingStatusListener(final TypingStatusListener listener) {
        TypingMessageManager.getInstance().setTypingMessageStatusListener(new IRongCoreListener.TypingStatusListener() { // from class: io.rong.imlib.RongIMClient.2
            @Override // io.rong.imlib.IRongCoreListener.TypingStatusListener
            public void onTypingStatusChanged(Conversation.ConversationType type, String targetId, Collection<TypingStatus> typingStatusSet) {
                TypingStatusListener typingStatusListener = listener;
                if (typingStatusListener != null) {
                    typingStatusListener.onTypingStatusChanged(type, targetId, typingStatusSet);
                }
            }
        });
    }

    public static void setRCLogInfoListener(final RCLogInfoListener listener) {
        FwLog.setLogListener(new FwLog.ILogListener() { // from class: io.rong.imlib.RongIMClient.3
            @Override // io.rong.common.fwlog.FwLog.ILogListener
            public void onLogEvent(String log) {
                listener.onRCLogInfoOccurred(log);
            }
        });
    }

    public static void setReadReceiptListener(final ReadReceiptListener listener) {
        RongCoreClient.setReadReceiptListener(new IRongCoreListener.ReadReceiptListener() { // from class: io.rong.imlib.RongIMClient.4
            @Override // io.rong.imlib.IRongCoreListener.ReadReceiptListener
            public void onReadReceiptReceived(Message message) {
                ReadReceiptListener readReceiptListener = listener;
                if (readReceiptListener != null) {
                    readReceiptListener.onReadReceiptReceived(message);
                }
            }

            @Override // io.rong.imlib.IRongCoreListener.ReadReceiptListener
            public void onMessageReceiptRequest(Conversation.ConversationType type, String targetId, String messageUId) {
                ReadReceiptListener readReceiptListener = listener;
                if (readReceiptListener != null) {
                    readReceiptListener.onMessageReceiptRequest(type, targetId, messageUId);
                }
            }

            @Override // io.rong.imlib.IRongCoreListener.ReadReceiptListener
            public void onMessageReceiptResponse(Conversation.ConversationType type, String targetId, String messageUId, HashMap<String, Long> respondUserIdList) {
                ReadReceiptListener readReceiptListener = listener;
                if (readReceiptListener != null) {
                    readReceiptListener.onMessageReceiptResponse(type, targetId, messageUId, respondUserIdList);
                }
            }
        });
    }

    public static void setServerInfo(final String naviServer, final String fileServer) {
        RongCoreClient.getInstance();
        RongCoreClient.setServerInfo(naviServer, fileServer);
    }

    public static void setStatisticDomain(String domain) {
        RongCoreClient.setStatisticDomain(domain);
    }

    public static void setOnRecallMessageListener(final OnRecallMessageListener listener) {
        RongCoreClient.getInstance();
        RongCoreClient.setOnRecallMessageListener(new IRongCoreListener.OnRecallMessageListener() { // from class: io.rong.imlib.RongIMClient.5
            @Override // io.rong.imlib.IRongCoreListener.OnRecallMessageListener
            public boolean onMessageRecalled(Message message, RecallNotificationMessage recallNotificationMessage) {
                OnRecallMessageListener onRecallMessageListener = listener;
                if (onRecallMessageListener != null) {
                    return onRecallMessageListener.onMessageRecalled(message, recallNotificationMessage);
                }
                return false;
            }
        });
    }

    public static void setChatRoomActionListener(final ChatRoomActionListener listener) {
        RongChatRoomClient.setChatRoomActionListener(new RongChatRoomClient.ChatRoomActionListener() { // from class: io.rong.imlib.RongIMClient.6
            @Override // io.rong.imlib.chatroom.base.RongChatRoomClient.ChatRoomActionListener
            public void onJoining(String chatRoomId) {
                ChatRoomActionListener chatRoomActionListener = listener;
                if (chatRoomActionListener != null) {
                    chatRoomActionListener.onJoining(chatRoomId);
                }
            }

            @Override // io.rong.imlib.chatroom.base.RongChatRoomClient.ChatRoomActionListener
            public void onJoined(String chatRoomId) {
                ChatRoomActionListener chatRoomActionListener = listener;
                if (chatRoomActionListener != null) {
                    chatRoomActionListener.onJoined(chatRoomId);
                }
            }

            @Override // io.rong.imlib.chatroom.base.RongChatRoomClient.ChatRoomActionListener
            public void onQuited(String chatRoomId) {
                ChatRoomActionListener chatRoomActionListener = listener;
                if (chatRoomActionListener != null) {
                    chatRoomActionListener.onQuited(chatRoomId);
                }
            }

            @Override // io.rong.imlib.chatroom.base.RongChatRoomClient.ChatRoomActionListener
            public void onError(String chatRoomId, IRongCoreEnum.CoreErrorCode code) {
                ChatRoomActionListener chatRoomActionListener = listener;
                if (chatRoomActionListener != null) {
                    chatRoomActionListener.onError(chatRoomId, ErrorCode.valueOf(code.getValue()));
                }
            }
        });
    }

    public enum ConnectionErrorCode {
        IPC_DISCONNECT(ErrorCode.IPC_DISCONNECT.getValue()),
        RC_CONN_ID_REJECT(ErrorCode.RC_CONN_ID_REJECT.getValue()),
        RC_CONN_TOKEN_INCORRECT(ErrorCode.RC_CONN_USER_OR_PASSWD_ERROR.getValue()),
        RC_CONN_NOT_AUTHRORIZED(ErrorCode.RC_CONN_NOT_AUTHRORIZED.getValue()),
        RC_CONN_PACKAGE_NAME_INVALID(ErrorCode.RC_CONN_PACKAGE_NAME_INVALID.getValue()),
        RC_CONN_APP_BLOCKED_OR_DELETED(ErrorCode.RC_CONN_APP_BLOCKED_OR_DELETED.getValue()),
        RC_CONN_USER_BLOCKED(ErrorCode.RC_CONN_USER_BLOCKED.getValue()),
        RC_DISCONN_KICK(ErrorCode.RC_DISCONN_KICK.getValue()),
        RC_CONN_OTHER_DEVICE_LOGIN(ErrorCode.RC_CONN_OTHER_DEVICE_LOGIN.getValue()),
        RC_CLIENT_NOT_INIT(ErrorCode.BIZ_ERROR_CLIENT_NOT_INIT.getValue()),
        RC_INVALID_PARAMETER(ErrorCode.PARAMETER_ERROR.getValue()),
        RC_CONNECTION_EXIST(ErrorCode.RC_CONNECTION_EXIST.getValue()),
        RC_ENVIRONMENT_ERROR(ErrorCode.RC_ENVIRONMENT_ERROR.getValue()),
        RC_CONNECT_TIMEOUT(ErrorCode.RC_CONNECT_TIMEOUT.getValue()),
        RC_CONN_CLUSTER_ERROR(ErrorCode.RC_CONN_CLUSTER_ERROR.getValue()),
        RC_CONN_APP_AUTH_FAILED(ErrorCode.RC_CONN_APP_AUTH_FAILED.getValue()),
        RC_CONN_DISPOSABLE_TOKEN_USED(ErrorCode.RC_CONN_DISPOSABLE_TOKEN_USED.getValue()),
        RC_CONN_TOKEN_EXPIRE(ErrorCode.RC_CONN_TOKEN_EXPIRE.getValue()),
        RC_CONN_USER_ABANDON(ErrorCode.RC_CONN_USER_ABANDON.getValue()),
        RC_CONN_APP_LICENSE_EXPIRED(IRongCoreEnum.CoreErrorCode.RC_CONN_APP_LICENSE_EXPIRED.getValue()),
        UNKNOWN(-1);

        private int code;

        ConnectionErrorCode(int code) {
            this.code = code;
        }

        public static ConnectionErrorCode valueOf(int code) {
            for (ConnectionErrorCode connectionErrorCode : values()) {
                if (code == connectionErrorCode.getValue()) {
                    return connectionErrorCode;
                }
            }
            RLog.d(RongIMClient.TAG, "valueOf,ConnectionErrorCode:" + code);
            ConnectionErrorCode connectionErrorCode2 = UNKNOWN;
            connectionErrorCode2.code = code;
            return connectionErrorCode2;
        }

        public int getValue() {
            return this.code;
        }
    }

    public enum ErrorCode {
        APP_NOT_CONNECT(-4, "APP hasn't call connect function."),
        PARAMETER_ERROR(IRongCoreEnum.CoreErrorCode.PARAMETER_ERROR.getValue(), "the parameter is error."),
        IPC_DISCONNECT(-2, "IPC is not connected"),
        UNKNOWN(-1, "unknown"),
        CONNECTED(0, "connected"),
        MSG_SEND_OVERFREQUENCY(IRongCoreEnum.CoreErrorCode.MSG_SEND_OVERFREQUENCY.getValue(), "message send over frequency."),
        RC_OPERATION_BLOCKED(IRongCoreEnum.CoreErrorCode.RC_OPERATION_BLOCKED.getValue(), ""),
        RC_OPERATION_NOT_SUPPORT(IRongCoreEnum.CoreErrorCode.RC_OPERATION_NOT_SUPPORT.getValue(), ""),
        RC_REQUEST_OVERFREQUENCY(IRongCoreEnum.CoreErrorCode.RC_REQUEST_OVERFREQUENCY.getValue(), ""),
        MSG_ROAMING_SERVICE_UNAVAILABLE(IRongCoreEnum.CoreErrorCode.MSG_ROAMING_SERVICE_UNAVAILABLE.getValue(), "Message roaming service unavailable"),
        RC_CHATROOM_RESET(IRongCoreEnum.CoreErrorCode.RC_CHATROOM_RESET.getValue(), "Chat room reset."),
        NOT_IN_DISCUSSION(21406, ""),
        RC_MSG_BLOCKED_SENSITIVE_WORD(IRongCoreEnum.CoreErrorCode.RC_MSG_BLOCKED_SENSITIVE_WORD.getValue(), "word is blocked"),
        RC_MSG_REPLACED_SENSITIVE_WORD(IRongCoreEnum.CoreErrorCode.RC_MSG_REPLACED_SENSITIVE_WORD.getValue(), "word is replaced"),
        NOT_IN_GROUP(IRongCoreEnum.CoreErrorCode.NOT_IN_GROUP.getValue(), ""),
        FORBIDDEN_IN_GROUP(IRongCoreEnum.CoreErrorCode.FORBIDDEN_IN_GROUP.getValue(), ""),
        NOT_IN_CHATROOM(IRongCoreEnum.CoreErrorCode.NOT_IN_CHATROOM.getValue(), ""),
        FORBIDDEN_IN_CHATROOM(IRongCoreEnum.CoreErrorCode.FORBIDDEN_IN_CHATROOM.getValue(), ""),
        KICKED_FROM_CHATROOM(IRongCoreEnum.CoreErrorCode.KICKED_FROM_CHATROOM.getValue(), ""),
        RC_CHATROOM_NOT_EXIST(IRongCoreEnum.CoreErrorCode.RC_CHATROOM_NOT_EXIST.getValue(), "Chat room does not exist"),
        RC_CHATROOM_IS_FULL(IRongCoreEnum.CoreErrorCode.RC_CHATROOM_IS_FULL.getValue(), "Chat room is full"),
        RC_CHATROOM_ILLEGAL_ARGUMENT(IRongCoreEnum.CoreErrorCode.RC_CHATROOM_ILLEGAL_ARGUMENT.getValue(), "illegal argument."),
        RC_SETTING_SYNC_FAILED(IRongCoreEnum.CoreErrorCode.RC_SETTING_SYNC_FAILED.getValue(), ""),
        RC_APP_PUBLICSERVICE_DEFFOLLOWED(29102, ""),
        RC_APP_PUBLICSERVICE_FOLLOWED(29103, ""),
        RC_APP_PUBLICSERVICE_DEFUNFOLLOWED(29104, ""),
        RC_APP_PUBLICSERVICE_UNFOLLOWED(29105, ""),
        RC_APP_PUBLICSERVICE_UNFOLLOW(29106, ""),
        RC_PUBLICSERVICE_ERROR_TYPE(29201, ""),
        RC_PUBLICSERVICE_DEFFOLLOWED(29202, ""),
        RC_PUBLICSERVICE_FOLLOWED(29203, ""),
        RC_PUBLICSERVICE_DEFUNFOLLOWED(29204, ""),
        RC_PUBLICSERVICE_UNFOLLOWED(29205, ""),
        RC_PUBLICSERVICE_UNFOLLOW(29206, ""),
        REJECTED_BY_BLACKLIST(IRongCoreEnum.CoreErrorCode.REJECTED_BY_BLACKLIST.getValue(), "rejected by blacklist"),
        NOT_IN_WHITELIST(com.alipay.alipaysecuritysdk.common.exception.ErrorCode.E_SCP_INIT_FAILED, ""),
        RC_NET_CHANNEL_INVALID(IRongCoreEnum.CoreErrorCode.RC_NET_CHANNEL_INVALID.getValue(), "Socket does not exist"),
        RC_NET_UNAVAILABLE(IRongCoreEnum.CoreErrorCode.RC_NET_UNAVAILABLE.getValue(), ""),
        RC_MSG_RESP_TIMEOUT(IRongCoreEnum.CoreErrorCode.RC_MSG_RESP_TIMEOUT.getValue(), ""),
        RC_HTTP_SEND_FAIL(IRongCoreEnum.CoreErrorCode.RC_HTTP_SEND_FAIL.getValue(), ""),
        RC_HTTP_REQ_TIMEOUT(IRongCoreEnum.CoreErrorCode.RC_HTTP_REQ_TIMEOUT.getValue(), ""),
        RC_HTTP_RECV_FAIL(IRongCoreEnum.CoreErrorCode.RC_HTTP_RECV_FAIL.getValue(), ""),
        RC_NAVI_RESOURCE_ERROR(IRongCoreEnum.CoreErrorCode.RC_NAVI_RESOURCE_ERROR.getValue(), ""),
        RC_NODE_NOT_FOUND(IRongCoreEnum.CoreErrorCode.RC_NODE_NOT_FOUND.getValue(), ""),
        RC_DOMAIN_NOT_RESOLVE(IRongCoreEnum.CoreErrorCode.RC_DOMAIN_NOT_RESOLVE.getValue(), ""),
        RC_SOCKET_NOT_CREATED(IRongCoreEnum.CoreErrorCode.RC_SOCKET_NOT_CREATED.getValue(), ""),
        RC_SOCKET_DISCONNECTED(IRongCoreEnum.CoreErrorCode.RC_SOCKET_DISCONNECTED.getValue(), ""),
        RC_PING_SEND_FAIL(IRongCoreEnum.CoreErrorCode.RC_PING_SEND_FAIL.getValue(), ""),
        RC_PONG_RECV_FAIL(IRongCoreEnum.CoreErrorCode.RC_PONG_RECV_FAIL.getValue(), ""),
        RC_MSG_SEND_FAIL(IRongCoreEnum.CoreErrorCode.RC_MSG_SEND_FAIL.getValue(), ""),
        RC_CONN_OVERFREQUENCY(IRongCoreEnum.CoreErrorCode.RC_CONN_OVERFREQUENCY.getValue(), "Connect over frequency."),
        RC_MSG_SIZE_OUT_OF_LIMIT(IRongCoreEnum.CoreErrorCode.RC_MSG_SIZE_OUT_OF_LIMIT.getValue(), ""),
        RC_NETWORK_IS_DOWN_OR_UNREACHABLE(IRongCoreEnum.CoreErrorCode.RC_NETWORK_IS_DOWN_OR_UNREACHABLE.getValue(), ""),
        RC_CONN_ACK_TIMEOUT(IRongCoreEnum.CoreErrorCode.RC_CONN_ACK_TIMEOUT.getValue(), ""),
        RC_CONN_PROTO_VERSION_ERROR(IRongCoreEnum.CoreErrorCode.RC_CONN_PROTO_VERSION_ERROR.getValue(), ""),
        RC_CONN_ID_REJECT(IRongCoreEnum.CoreErrorCode.RC_CONN_ID_REJECT.getValue(), ""),
        RC_CONN_SERVER_UNAVAILABLE(IRongCoreEnum.CoreErrorCode.RC_CONN_SERVER_UNAVAILABLE.getValue(), ""),
        RC_CONN_USER_OR_PASSWD_ERROR(IRongCoreEnum.CoreErrorCode.RC_CONN_USER_OR_PASSWD_ERROR.getValue(), ""),
        RC_CONN_NOT_AUTHRORIZED(IRongCoreEnum.CoreErrorCode.RC_CONN_NOT_AUTHRORIZED.getValue(), ""),
        RC_CONN_REDIRECTED(IRongCoreEnum.CoreErrorCode.RC_CONN_REDIRECTED.getValue(), ""),
        RC_CONN_PACKAGE_NAME_INVALID(IRongCoreEnum.CoreErrorCode.RC_CONN_PACKAGE_NAME_INVALID.getValue(), ""),
        RC_CONN_APP_BLOCKED_OR_DELETED(IRongCoreEnum.CoreErrorCode.RC_CONN_APP_BLOCKED_OR_DELETED.getValue(), ""),
        RC_CONN_USER_BLOCKED(IRongCoreEnum.CoreErrorCode.RC_CONN_USER_BLOCKED.getValue(), ""),
        RC_DISCONN_KICK(IRongCoreEnum.CoreErrorCode.RC_DISCONN_KICK.getValue(), ""),
        RC_DISCONN_USER_BLOCKED(IRongCoreEnum.CoreErrorCode.RC_DISCONN_USER_BLOCKED.getValue(), ""),
        RC_CONN_TOKEN_EXPIRE(IRongCoreEnum.CoreErrorCode.RC_CONN_TOKEN_EXPIRE.getValue(), ""),
        RC_CONN_OTHER_DEVICE_LOGIN(IRongCoreEnum.CoreErrorCode.RC_CONN_OTHER_DEVICE_LOGIN.getValue(), ""),
        CONCURRENT_LIMIT_ERROR(IRongCoreEnum.CoreErrorCode.CONCURRENT_LIMIT_ERROR.getValue(), ""),
        RC_CONN_CLUSTER_ERROR(IRongCoreEnum.CoreErrorCode.RC_CONN_CLUSTER_ERROR.getValue(), ""),
        RC_CONN_APP_AUTH_FAILED(IRongCoreEnum.CoreErrorCode.RC_CONN_APP_AUTH_FAILED.getValue(), ""),
        RC_CONN_DISPOSABLE_TOKEN_USED(IRongCoreEnum.CoreErrorCode.RC_CONN_DISPOSABLE_TOKEN_USED.getValue(), ""),
        RC_CONN_USER_ABANDON(IRongCoreEnum.CoreErrorCode.RC_CONN_USER_ABANDON.getValue(), "user is logout!"),
        RC_QUERY_ACK_NO_DATA(IRongCoreEnum.CoreErrorCode.RC_QUERY_ACK_NO_DATA.getValue(), ""),
        RC_MSG_DATA_INCOMPLETE(IRongCoreEnum.CoreErrorCode.RC_MSG_DATA_INCOMPLETE.getValue(), ""),
        RC_CONN_REFUSED(IRongCoreEnum.CoreErrorCode.RC_CONN_REFUSED.getValue(), "connection is refused"),
        RC_CONNECTION_RESET_BY_PEER(IRongCoreEnum.CoreErrorCode.RC_CONNECTION_RESET_BY_PEER.getValue(), "connection reset by peer"),
        BIZ_ERROR_CLIENT_NOT_INIT(IRongCoreEnum.CoreErrorCode.BIZ_ERROR_CLIENT_NOT_INIT.getValue(), ""),
        BIZ_ERROR_DATABASE_ERROR(IRongCoreEnum.CoreErrorCode.BIZ_ERROR_DATABASE_ERROR.getValue(), ""),
        BIZ_ERROR_NO_CHANNEL(33004, ""),
        BIZ_ERROR_RECONNECT_SUCCESS(33005, ""),
        BIZ_ERROR_CONNECTING(33006, ""),
        RC_TAG_INVALID_FOR_CONVERSATION(IRongCoreEnum.CoreErrorCode.RC_TAG_INVALID_FOR_CONVERSATION.getValue(), ""),
        ROAMING_SERVICE_UNAVAILABLE_CHATROOM(IRongCoreEnum.CoreErrorCode.ROAMING_SERVICE_UNAVAILABLE_CHATROOM.getValue(), ""),
        EXCCED_MAX_KV_SIZE(IRongCoreEnum.CoreErrorCode.EXCCED_MAX_KV_SIZE.getValue(), ""),
        TRY_OVERWRITE_INVALID_KEY(IRongCoreEnum.CoreErrorCode.TRY_OVERWRITE_INVALID_KEY.getValue(), ""),
        EXCCED_MAX_CALL_API_SIZE(IRongCoreEnum.CoreErrorCode.EXCCED_MAX_CALL_API_SIZE.getValue(), ""),
        KV_STORE_NOT_AVAILABLE(IRongCoreEnum.CoreErrorCode.KV_STORE_NOT_AVAILABLE.getValue(), ""),
        KEY_NOT_EXIST(IRongCoreEnum.CoreErrorCode.KEY_NOT_EXIST.getValue(), ""),
        KV_STORE_NOT_ALL_SUCCESS(IRongCoreEnum.CoreErrorCode.KV_STORE_NOT_ALL_SUCCESS.getValue(), ""),
        KV_STORE_OUT_OF_LIMIT(IRongCoreEnum.CoreErrorCode.KV_STORE_OUT_OF_LIMIT.getValue(), ""),
        RC_CONNECTION_EXIST(IRongCoreEnum.CoreErrorCode.RC_CONNECTION_EXIST.getValue(), ""),
        KV_STORE_NOT_SYNC(IRongCoreEnum.CoreErrorCode.KV_STORE_NOT_SYNC.getValue(), ""),
        RC_RECALL_PARAMETER_INVALID(IRongCoreEnum.CoreErrorCode.RC_RECALL_PARAMETER_INVALID.getValue(), ""),
        RC_RECALL_MESSAGE_USER_INVALID(IRongCoreEnum.CoreErrorCode.RC_RECALL_MESSAGE_USER_INVALID.getValue(), ""),
        RC_PUSHSETTING_PARAMETER_INVALID(IRongCoreEnum.CoreErrorCode.RC_PUSHSETTING_PARAMETER_INVALID.getValue(), ""),
        RC_SIGHT_SERVICE_UNAVAILABLE(26101, ""),
        RC_SIGHT_MSG_DURATION_LIMIT_EXCEED(IRongCoreEnum.CoreErrorCode.RC_SIGHT_MSG_DURATION_LIMIT_EXCEED.getValue(), ""),
        RC_GIF_MSG_SIZE_LIMIT_EXCEED(IRongCoreEnum.CoreErrorCode.RC_GIF_MSG_SIZE_LIMIT_EXCEED.getValue(), ""),
        RC_ENVIRONMENT_ERROR(IRongCoreEnum.CoreErrorCode.RC_ENVIRONMENT_ERROR.getValue(), ""),
        RC_CONNECT_TIMEOUT(IRongCoreEnum.CoreErrorCode.RC_CONNECT_TIMEOUT.getValue(), "Time out."),
        RC_PUBLIC_SERVICE_PROFILE_NOT_EXIST(IRongCoreEnum.CoreErrorCode.RC_PUBLIC_SERVICE_PROFILE_NOT_EXIST.getValue(), ""),
        RC_MESSAGE_CANT_EXPAND(IRongCoreEnum.CoreErrorCode.RC_MESSAGE_CANT_EXPAND.getValue(), ""),
        RC_MESSAGE_EXPAND_FAIL(IRongCoreEnum.CoreErrorCode.RC_MESSAGE_EXPAND_FAIL.getValue(), ""),
        RC_MSG_EXPANSION_SIZE_LIMIT_EXCEED(IRongCoreEnum.CoreErrorCode.RC_MSG_EXPANSION_SIZE_LIMIT_EXCEED.getValue(), ""),
        RC_FILE_UPLOAD_FAILED(IRongCoreEnum.CoreErrorCode.RC_FILE_UPLOAD_FAILED.getValue(), ""),
        RC_VIDEO_COMPRESS_FAILED(IRongCoreEnum.CoreErrorCode.RC_VIDEO_COMPRESS_FAILED.getValue(), ""),
        RC_MESSAGE_NULL_EXCEPTION(IRongCoreEnum.CoreErrorCode.RC_MESSAGE_NULL_EXCEPTION.getValue(), ""),
        RC_MEDIA_EXCEPTION(IRongCoreEnum.CoreErrorCode.RC_MEDIA_EXCEPTION.getValue(), "media is not exists or media length is zero"),
        RC_FILE_EXPIRED(IRongCoreEnum.CoreErrorCode.RC_FILE_EXPIRED.getValue(), "the file is expired or deleted!");

        public int code;
        public String msg;

        ErrorCode(int code, String msg) {
            this.code = code;
            this.msg = msg;
        }

        public static ErrorCode valueOf(int code) {
            for (ErrorCode errorCode : values()) {
                if (code == errorCode.getValue()) {
                    return errorCode;
                }
            }
            RLog.d(RongIMClient.TAG, "valueOf,ErrorCode:" + code);
            ErrorCode errorCode2 = UNKNOWN;
            errorCode2.code = code;
            errorCode2.msg = code + "";
            return errorCode2;
        }

        public int getValue() {
            return this.code;
        }

        public String getMessage() {
            return this.msg;
        }
    }

    public enum DatabaseOpenStatus {
        DATABASE_OPEN_SUCCESS(0),
        DATABASE_OPEN_ERROR(IRongCoreEnum.CoreErrorCode.BIZ_ERROR_DATABASE_ERROR.code);

        private int code;

        DatabaseOpenStatus(int code) {
            this.code = code;
        }

        public static DatabaseOpenStatus valueOf(int code) {
            for (DatabaseOpenStatus databaseOpenStatus : values()) {
                if (code == databaseOpenStatus.getValue()) {
                    return databaseOpenStatus;
                }
            }
            return DATABASE_OPEN_ERROR;
        }

        public int getValue() {
            return this.code;
        }
    }

    public enum MediaType {
        IMAGE(1),
        AUDIO(2),
        VIDEO(3),
        FILE(4);

        private int value;

        MediaType(int value) {
            this.value = value;
        }

        public int getValue() {
            return this.value;
        }

        public static MediaType setValue(int code) {
            for (MediaType mediaType : values()) {
                if (code == mediaType.getValue()) {
                    return mediaType;
                }
            }
            return IMAGE;
        }
    }

    public enum BlacklistStatus {
        IN_BLACK_LIST(0),
        NOT_IN_BLACK_LIST(1);

        private int value;

        BlacklistStatus(int value) {
            this.value = value;
        }

        public int getValue() {
            return this.value;
        }

        public static BlacklistStatus setValue(int code) {
            for (BlacklistStatus blacklistStatus : values()) {
                if (code == blacklistStatus.getValue()) {
                    return blacklistStatus;
                }
            }
            return NOT_IN_BLACK_LIST;
        }
    }

    public enum SearchType {
        EXACT(0),
        FUZZY(1);

        private int value;

        SearchType(int value) {
            this.value = value;
        }

        public int getValue() {
            return this.value;
        }

        public void setValue(int value) {
            this.value = value;
        }
    }

    public enum PushLanguage {
        EN_US(1, "en_us"),
        ZH_CN(2, "zh_cn"),
        AR_SA(3, "ar_sa");

        private String msg;
        private int value;

        PushLanguage(int value, String msg) {
            this.value = value;
            this.msg = msg;
        }

        public static PushLanguage valueOf(int code) {
            for (PushLanguage pushLanguage : values()) {
                if (code == pushLanguage.getValue()) {
                    return pushLanguage;
                }
            }
            RLog.d(RongIMClient.TAG, "valueOf,PushLanguage:" + code);
            PushLanguage pushLanguage2 = EN_US;
            pushLanguage2.value = code;
            pushLanguage2.msg = code + "";
            return pushLanguage2;
        }

        public int getValue() {
            return this.value;
        }

        public void setValue(int value) {
            this.value = value;
        }

        public String getMsg() {
            return this.msg;
        }
    }

    public enum DiscussionInviteStatus {
        CLOSED(1),
        OPENED(0);

        private int value;

        DiscussionInviteStatus(int value) {
            this.value = value;
        }

        public int getValue() {
            return this.value;
        }

        public static DiscussionInviteStatus setValue(int code) {
            for (DiscussionInviteStatus discussionInviteStatus : values()) {
                if (code == discussionInviteStatus.getValue()) {
                    return discussionInviteStatus;
                }
            }
            return OPENED;
        }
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
            USER_LOGOUT(19, "user is logout!");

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
                RLog.d(RongIMClient.TAG, "valueOf,ErrorCode:" + code);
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

    public static class DefaultOperationCallback extends IOperationCallback.Stub {
        private IpcCallbackProxy<OperationCallback> ipcCallbackProxy;

        public DefaultOperationCallback(IpcCallbackProxy<OperationCallback> ipcCallbackProxy) {
            this.ipcCallbackProxy = ipcCallbackProxy;
        }

        @Override // io.rong.imlib.IOperationCallback
        public void onComplete() {
            if (this.ipcCallbackProxy.callback != null) {
                this.ipcCallbackProxy.callback.onCallback();
                this.ipcCallbackProxy.callback = null;
            }
        }

        @Override // io.rong.imlib.IOperationCallback
        public void onFailure(final int errorCode) {
            if (this.ipcCallbackProxy.callback != null) {
                this.ipcCallbackProxy.callback.onFail(errorCode);
                this.ipcCallbackProxy.callback = null;
            }
        }
    }

    public static abstract class Callback {
        public abstract void onError(ErrorCode errorCode);

        public abstract void onSuccess();

        public void onCallback() {
            onSuccess();
        }

        public void onFail(final int errorCode) {
            onError(ErrorCode.valueOf(errorCode));
        }

        public void onFail(final ErrorCode errorCode) {
            onError(errorCode);
        }
    }

    public static abstract class ResultCallback<T> {

        public static class Result<T> {
            public T t;
        }

        public abstract void onError(ErrorCode e);

        public abstract void onSuccess(T t);

        public void onFail(final int errorCode) {
            onError(ErrorCode.valueOf(errorCode));
        }

        public void onFail(final ErrorCode errorCode) {
            onError(errorCode);
        }

        public void onCallback(final T t) {
            onSuccess(t);
        }
    }

    public static abstract class ConnectCallback {
        public abstract void onDatabaseOpened(DatabaseOpenStatus code);

        public void onDatabaseOpened(DatabaseOpenStatus code, boolean recreate) {
        }

        public abstract void onError(ConnectionErrorCode e);

        public abstract void onSuccess(String t);

        protected ConnectCallback() {
        }

        void onFail(final int errorCode) {
            onError(ConnectionErrorCode.valueOf(errorCode));
        }

        void onFail(final ConnectionErrorCode errorCode) {
            onError(errorCode);
        }

        void onCallback(final String t) {
            onSuccess(t);
        }
    }

    public static abstract class SyncCallback<T> extends ResultCallback<T> {
        @Override // io.rong.imlib.RongIMClient.ResultCallback
        public void onFail(int errorCode) {
            onError(ErrorCode.valueOf(errorCode));
        }

        @Override // io.rong.imlib.RongIMClient.ResultCallback
        public void onFail(ErrorCode errorCode) {
            onError(errorCode);
        }

        @Override // io.rong.imlib.RongIMClient.ResultCallback
        public void onCallback(T t) {
            onSuccess(t);
        }
    }

    public static abstract class SendMessageCallback extends ResultCallback<Integer> {
        @Override // io.rong.imlib.RongIMClient.ResultCallback
        public final void onError(ErrorCode e) {
        }

        public abstract void onError(Integer messageId, ErrorCode e);

        @Override // io.rong.imlib.RongIMClient.ResultCallback
        public final void onFail(int errorCode) {
            super.onFail(errorCode);
        }

        @Override // io.rong.imlib.RongIMClient.ResultCallback
        public final void onFail(ErrorCode errorCode) {
            super.onFail(errorCode);
        }

        public final void onFail(final Integer messageId, final int errorCode) {
            onError(messageId, ErrorCode.valueOf(errorCode));
        }

        public final void onFail(final Integer messageId, final ErrorCode errorCode) {
            onError(messageId, errorCode);
        }
    }

    public static abstract class SendImageMessageWithUploadListenerCallback extends IRongCoreCallback.SendImageMessageWithUploadListenerCallback {
        public abstract void onAttached(Message message, UploadImageStatusListener watcher);

        public abstract void onError(Message message, ErrorCode code);

        @Override // io.rong.imlib.IRongCoreCallback.SendImageMessageWithUploadListenerCallback
        public void onAttached(Message message, IRongCoreListener.UploadImageStatusListener watcher) {
            onAttached(message, new UploadImageStatusListener(watcher));
        }

        @Override // io.rong.imlib.IRongCoreCallback.SendImageMessageWithUploadListenerCallback
        public void onError(Message message, IRongCoreEnum.CoreErrorCode code) {
            onError(message, ErrorCode.valueOf(code.getValue()));
        }
    }

    public static abstract class SendImageMessageCallback extends SendMessageCallback {
        public abstract void onAttached(Message message);

        public abstract void onError(Message message, ErrorCode code);

        @Override // io.rong.imlib.RongIMClient.SendMessageCallback
        public void onError(Integer messageId, ErrorCode e) {
        }

        public abstract void onProgress(Message message, int progress);

        public abstract void onSuccess(Message message);

        @Override // io.rong.imlib.RongIMClient.ResultCallback
        public void onSuccess(Integer integer) {
        }

        void onProgressCallback(final Message message, final int progress) {
            onProgress(message, progress);
        }

        void onAttachedCallback(final Message message) {
            onAttached(message);
        }

        void onFail(final Message message, final ErrorCode code) {
            onError(message, code);
        }
    }

    public static abstract class UploadMediaCallback extends ResultCallback<Message> {
        @Override // io.rong.imlib.RongIMClient.ResultCallback
        public void onError(ErrorCode e) {
        }

        public abstract void onError(Message message, ErrorCode errorCode);

        public abstract void onProgress(Message message, int progress);

        void onProgressCallback(final Message message, final int progress) {
            onProgress(message, progress);
        }

        void onFail(final Message message, final ErrorCode code) {
            onError(message, code);
        }
    }

    public static abstract class DownloadMediaCallback extends ResultCallback<String> {
        public abstract void onProgress(int progress);

        void onProgressCallback(final int progress) {
            onProgress(progress);
        }
    }

    public static abstract class GetNotificationQuietHoursCallback extends ResultCallback<String> {
        @Override // io.rong.imlib.RongIMClient.ResultCallback
        public abstract void onError(ErrorCode errorCode);

        public abstract void onSuccess(String startTime, int spanMinutes);

        @Override // io.rong.imlib.RongIMClient.ResultCallback
        public final void onSuccess(String s) {
            throw new RuntimeException("not support");
        }

        void onCallback(final String startTime, final int spanMinutes) {
            onSuccess(startTime, spanMinutes);
        }
    }

    public static class UploadImageStatusListener extends IRongCoreListener.UploadImageStatusListener {
        public UploadImageStatusListener(IRongCoreListener.UploadImageStatusListener listener) {
            super(listener.message, listener.pushContent, listener.pushData, listener.callback);
        }

        public UploadImageStatusListener(Message message, String pushContent, String pushData, SendImageMessageWithUploadListenerCallback callback) {
            super(message, pushContent, pushData, callback);
        }
    }
}
