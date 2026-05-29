package io.rong.imlib;

import io.rong.imlib.IConversationChannelListener;
import io.rong.imlib.IRongCoreCallback;
import io.rong.imlib.IRongCoreEnum;
import io.rong.imlib.IRongCoreListener;
import io.rong.imlib.RongCommonDefine;
import io.rong.imlib.model.ClearMessageOption;
import io.rong.imlib.model.Conversation;
import io.rong.imlib.model.ConversationIdentifier;
import io.rong.imlib.model.ConversationTopOption;
import io.rong.imlib.model.ConversationUnreadInfo;
import io.rong.imlib.model.GroupMessageReader;
import io.rong.imlib.model.HistoryMessageOption;
import io.rong.imlib.model.Message;
import io.rong.imlib.model.MessageContent;
import io.rong.imlib.model.MessageDigestInfo;
import io.rong.imlib.model.NotificationQuietHoursSetting;
import io.rong.imlib.model.RemoteHistoryMsgOption;
import io.rong.imlib.model.SearchConversationResult;
import io.rong.imlib.model.SendMessageOption;
import io.rong.imlib.params.ConversationBatchDeletionParams;
import io.rong.imlib.params.ConversationListOption;
import io.rong.imlib.params.ConversationTypeFilter;
import io.rong.imlib.typingmessage.TypingStatus;
import io.rong.message.RecallNotificationMessage;
import java.util.Collection;
import java.util.List;
import java.util.Map;

/* loaded from: classes2.dex */
public abstract class ChannelClient {
    public abstract void batchDeleteConversations(final ConversationBatchDeletionParams params, final IRongCoreCallback.OperationCallback callback);

    public abstract void cleanHistoryMessages(final Conversation.ConversationType conversationType, final String targetId, final String channelId, final long recordTime, final boolean cleanRemote, final IRongCoreCallback.OperationCallback callback);

    public abstract void cleanRemoteHistoryMessages(final Conversation.ConversationType conversationType, final String targetId, final String channelId, final long recordTime, final IRongCoreCallback.OperationCallback callback);

    public abstract void clearConversations(final IRongCoreCallback.ResultCallback<Boolean> callback, final String channelId, final Conversation.ConversationType... conversationTypes);

    public abstract void clearMessages(final Conversation.ConversationType conversationType, final String targetId, final String channelId, final IRongCoreCallback.ResultCallback<Boolean> callback);

    public abstract void clearMessages(List<ClearMessageOption> clearMessageOptions, final IRongCoreCallback.ResultCallback<Boolean> callback);

    public abstract void clearMessagesUnreadStatus(final Conversation.ConversationType conversationType, final String targetId, final String channelId, final long timestamp, final IRongCoreCallback.OperationCallback callback);

    public abstract void clearMessagesUnreadStatus(final Conversation.ConversationType conversationType, final String targetId, final String channelId, final IRongCoreCallback.ResultCallback<Boolean> callback);

    public abstract void clearRemoteMessages(final List<ClearMessageOption> clearMessageOptions, final boolean isDeleteLocal, final IRongCoreCallback.OperationCallback callback);

    public abstract void clearTextMessageDraft(Conversation.ConversationType conversationType, String targetId, String channelId, final IRongCoreCallback.ResultCallback<Boolean> callback);

    public abstract void deleteMessages(final Conversation.ConversationType conversationType, final String targetId, final String channelId, final IRongCoreCallback.ResultCallback<Boolean> callback);

    public abstract void deleteRemoteMessages(final Conversation.ConversationType conversationType, final String targetId, final String channelId, final Message[] messages, final IRongCoreCallback.OperationCallback callback);

    public abstract void deleteRemoteUltraGroupMessages(final String targetId, final String channelId, final long timestamp, final IRongCoreCallback.OperationCallback callback);

    public abstract void deleteUltraGroupMessages(final String targetId, final String channelId, final long timestamp, final IRongCoreCallback.ResultCallback<Boolean> callback);

    public abstract void deleteUltraGroupMessagesForAllChannel(final String targetId, final long timestamp, final IRongCoreCallback.ResultCallback<Boolean> callback);

    public abstract void downloadMedia(Conversation.ConversationType conversationType, String targetId, String channelId, final IRongCoreEnum.MediaType mediaType, final String imageUrl, final IRongCoreCallback.DownloadMediaCallback callback);

    public abstract void getBatchLocalMessages(Conversation.ConversationType conversationType, String targetId, String channelId, List<String> messageUIDs, final IRongCoreCallback.IGetMessagesByUIDsCallback callback);

    public abstract void getBatchRemoteUltraGroupMessages(final List<Message> msgList, final IRongCoreCallback.IGetBatchRemoteUltraGroupMessageCallback callback);

    public abstract void getBlockedConversationList(final IRongCoreCallback.ResultCallback<List<Conversation>> callback, final String channelId, final Conversation.ConversationType... conversationTypes);

    public abstract void getConversation(final Conversation.ConversationType conversationType, final String targetId, final String channelId, final IRongCoreCallback.ResultCallback<Conversation> callback);

    public abstract void getConversationChannelNotificationLevel(final Conversation.ConversationType conversationType, final String targetId, final String channelId, final IRongCoreCallback.ResultCallback<IRongCoreEnum.PushNotificationLevel> callback);

    public abstract void getConversationList(final IRongCoreCallback.ResultCallback<List<Conversation>> callback, final String channelId);

    public abstract void getConversationList(final String channelId, final IRongCoreCallback.ResultCallback<List<Conversation>> callback, final Conversation.ConversationType... conversationTypes);

    public abstract void getConversationListByFilters(final List<ConversationTypeFilter> filters, final ConversationListOption option, final IRongCoreCallback.ResultCallback<List<Conversation>> callback);

    public abstract void getConversationListByPage(final IRongCoreCallback.ResultCallback<List<Conversation>> callback, final long timeStamp, final int count, final String channelId, final boolean topPriority, final Conversation.ConversationType... conversationTypes);

    public abstract void getConversationListByPage(final IRongCoreCallback.ResultCallback<List<Conversation>> callback, final long timeStamp, final int count, final String channelId, final Conversation.ConversationType... conversationTypes);

    public abstract void getConversationListForAllChannel(final Conversation.ConversationType conversationType, final String targetId, final IRongCoreCallback.ResultCallback<List<Conversation>> callback);

    public abstract void getConversationListWithAllChannel(final IRongCoreCallback.ResultCallback<List<Conversation>> callback, final Conversation.ConversationType[] conversationTypes);

    public abstract void getConversationListWithAllChannelByPage(final IRongCoreCallback.ResultCallback<List<Conversation>> callback, final Conversation.ConversationType[] conversationTypes, final long timeStamp, final int count);

    public abstract void getConversationNotificationLevel(final Conversation.ConversationType conversationType, final String targetId, final IRongCoreCallback.ResultCallback<IRongCoreEnum.PushNotificationLevel> callback);

    public abstract void getConversationNotificationStatus(final Conversation.ConversationType conversationType, final String targetId, final String channelId, final IRongCoreCallback.ResultCallback<Conversation.ConversationNotificationStatus> callback);

    public abstract void getConversationTopStatus(final String targetId, final Conversation.ConversationType conversationType, final String channelId, final IRongCoreCallback.ResultCallback<Boolean> callback);

    public abstract void getConversationTypeNotificationLevel(final Conversation.ConversationType conversationType, final IRongCoreCallback.ResultCallback<IRongCoreEnum.PushNotificationLevel> callback);

    public abstract void getConversations(final List<ConversationIdentifier> conversationIdentifiers, final IRongCoreCallback.ResultCallback<List<Conversation>> callback);

    public abstract void getGroupMessageDeliverList(final String uid, final String targetId, final String channelId, final IRongCoreListener.IGetGroupMessageDeliverListCallback callback);

    public abstract void getHistoryMessages(final Conversation.ConversationType conversationType, final String targetId, final int oldestMessageId, final int count, final String channelId, final IRongCoreCallback.ResultCallback<List<Message>> callback);

    public abstract void getHistoryMessages(final Conversation.ConversationType conversationType, final String targetId, final String channelId, final long sentTime, final int before, final int after, final IRongCoreCallback.ResultCallback<List<Message>> resultCallback);

    public abstract void getHistoryMessages(final Conversation.ConversationType conversationType, final String targetId, final String channelId, final String objectName, final int oldestMessageId, final int count, final IRongCoreCallback.ResultCallback<List<Message>> callback);

    public abstract void getHistoryMessages(final Conversation.ConversationType conversationType, final String targetId, final String channelId, final String objectName, final int baseMessageId, final int count, final RongCommonDefine.GetMessageDirection direction, final IRongCoreCallback.ResultCallback<List<Message>> callback);

    public abstract void getHistoryMessages(final Conversation.ConversationType conversationType, final String targetId, final String channelId, final List<String> objectNames, final long timestamp, final int count, final RongCommonDefine.GetMessageDirection direction, final IRongCoreCallback.ResultCallback<List<Message>> callback);

    public abstract void getLatestMessages(final Conversation.ConversationType conversationType, final String targetId, final String channelId, final int count, final IRongCoreCallback.ResultCallback<List<Message>> callback);

    public abstract void getMessageByUid(final String uid, final IRongCoreCallback.ResultCallback<Message> callback);

    public abstract void getMessageCount(final Conversation.ConversationType conversationType, final String targetId, final String channelId, final IRongCoreCallback.ResultCallback<Integer> callback);

    public abstract void getMessageCountByTimeRange(String targetId, Conversation.ConversationType conversationType, long startTime, long endTime, IRongCoreCallback.ResultCallback<Integer> callback);

    public abstract void getMessageReadReceiptV4(String targetId, String channelId, String messageUID, IRongCoreCallback.ResultCallbackEx<Integer, Integer, List<GroupMessageReader>> callback);

    public abstract void getMessages(final Conversation.ConversationType conversationType, final String targetId, final String channelId, final HistoryMessageOption historyMessageOption, final IRongCoreCallback.IGetMessageCallback callback);

    public abstract void getMessages(final Conversation.ConversationType conversationType, final String targetId, final String channelId, final HistoryMessageOption historyMessageOption, final IRongCoreCallback.IGetMessageCallbackEx getMessageCallback);

    public abstract void getNotificationQuietHoursLevel(final IRongCoreCallback.GetNotificationQuietHoursCallbackEx callback);

    public abstract void getNotificationQuietHoursLevel(final IRongCoreCallback.ResultCallback<NotificationQuietHoursSetting> callback);

    public abstract void getPrivateMessageDeliverTime(final String uid, final String channelId, final IRongCoreCallback.ResultCallback<Long> callback);

    public abstract void getRemoteHistoryMessages(final Conversation.ConversationType conversationType, final String targetId, final String channelId, final long dateTime, final int count, final IRongCoreCallback.ResultCallback<List<Message>> callback);

    public abstract void getRemoteHistoryMessages(final Conversation.ConversationType conversationType, final String targetId, final String channelId, final RemoteHistoryMsgOption remoteHistoryMsgOption, final IRongCoreCallback.ResultCallback<List<Message>> callback);

    public abstract void getTextMessageDraft(final Conversation.ConversationType conversationType, final String targetId, final String channelId, final IRongCoreCallback.ResultCallback<String> callback);

    public abstract void getTheFirstUnreadMessage(final Conversation.ConversationType conversationType, final String targetId, final String channelId, final IRongCoreCallback.ResultCallback<Message> callback);

    public abstract void getTopConversationList(final IRongCoreCallback.ResultCallback<List<Conversation>> callback, final String channelId, final Conversation.ConversationType... conversationTypes);

    public abstract void getTotalUnreadCount(final String channelId, final IRongCoreCallback.ResultCallback<Integer> callback);

    public abstract void getTotalUnreadCount(final String channelId, boolean containBlocked, final IRongCoreCallback.ResultCallback<Integer> callback);

    public abstract Collection<TypingStatus> getTypingUserListFromConversation(Conversation.ConversationType conversationType, String targetId, String channelId);

    public abstract void getUltraGroupAllUnreadCount(final IRongCoreCallback.ResultCallback<Integer> callback);

    public abstract void getUltraGroupAllUnreadMentionedCount(final IRongCoreCallback.ResultCallback<Integer> callback);

    public abstract void getUltraGroupChannelList(String targetId, IRongCoreEnum.UltraGroupChannelType channelType, IRongCoreCallback.ResultCallback<List<Conversation>> callback);

    public abstract void getUltraGroupConversationChannelDefaultNotificationLevel(final String targetId, final String channelId, final IRongCoreCallback.ResultCallback<IRongCoreEnum.PushNotificationLevel> callback);

    public abstract void getUltraGroupConversationDefaultNotificationLevel(final String targetId, final IRongCoreCallback.ResultCallback<IRongCoreEnum.PushNotificationLevel> callback);

    public abstract void getUltraGroupConversationListForAllChannel(final IRongCoreCallback.ResultCallback<List<Conversation>> callback);

    public abstract void getUltraGroupConversationUnreadInfoList(String[] targetIds, IRongCoreCallback.ResultCallback<List<ConversationUnreadInfo>> callback);

    public abstract void getUltraGroupMessageCountByTimeRange(String targetId, String[] channelIds, long startTime, long endTime, IRongCoreCallback.ResultCallback<Integer> callback);

    public abstract void getUltraGroupUnreadCount(String targetId, final IRongCoreCallback.ResultCallback<Integer> callback);

    public abstract void getUltraGroupUnreadCount(String targetId, List<IRongCoreEnum.PushNotificationLevel> levels, IRongCoreCallback.ResultCallback<Integer> callback);

    public abstract void getUltraGroupUnreadMentionedCount(final String targetId, final IRongCoreCallback.ResultCallback<Integer> callback);

    public abstract void getUltraGroupUnreadMentionedCount(String targetId, List<IRongCoreEnum.PushNotificationLevel> levels, IRongCoreCallback.ResultCallback<Integer> callback);

    public abstract void getUltraGroupUnreadMentionedDigests(String targetId, String channelId, long sendTime, int count, IRongCoreCallback.ResultCallback<List<MessageDigestInfo>> callback);

    public abstract void getUnreadConversationList(final IRongCoreCallback.ResultCallback<List<Conversation>> callback, final Conversation.ConversationType... conversationTypes);

    public abstract void getUnreadCount(final IRongCoreCallback.ResultCallback<Integer> callback, final String channelId, final Conversation.ConversationType... conversationTypes);

    public abstract void getUnreadCount(final Conversation.ConversationType conversationType, final String targetId, final String channelId, final IRongCoreCallback.ResultCallback<Integer> callback);

    public abstract void getUnreadCount(final String targetId, final Conversation.ConversationType conversationType, final String[] objectNames, final String channelId, final IRongCoreCallback.ResultCallback<Integer> callback);

    public abstract void getUnreadCount(List<Conversation.ConversationType> conversationTypes, List<IRongCoreEnum.PushNotificationLevel> levels, IRongCoreCallback.ResultCallback<Integer> callback);

    public abstract void getUnreadCount(final Conversation.ConversationType[] conversationTypes, final String channelId, final boolean containBlocked, final IRongCoreCallback.ResultCallback<Integer> callback);

    public abstract void getUnreadMentionedCount(List<Conversation.ConversationType> conversationTypes, List<IRongCoreEnum.PushNotificationLevel> levels, IRongCoreCallback.ResultCallback<Integer> callback);

    public abstract void getUnreadMentionedMessages(final Conversation.ConversationType conversationType, final String targetId, final String channelId, int count, final boolean desc, final IRongCoreCallback.ResultCallback<List<Message>> callback);

    public abstract void getUnreadMentionedMessages(final Conversation.ConversationType conversationType, final String targetId, final String channelId, final IRongCoreCallback.ResultCallback<List<Message>> callback);

    public abstract void insertIncomingMessage(final Conversation.ConversationType type, final String targetId, final String channelId, final String senderUserId, final Message.ReceivedStatus receivedStatus, final MessageContent content, final long sentTime, final IRongCoreCallback.ResultCallback<Message> resultCallback);

    public abstract void insertMessage(Message message, IRongCoreCallback.ResultCallback<Message> resultCallback);

    public abstract void insertOutgoingMessage(final Conversation.ConversationType type, final String targetId, final String channelId, final Message.SentStatus sentStatus, final MessageContent content, final long sentTime, final IRongCoreCallback.ResultCallback<Message> resultCallback);

    public abstract void insertOutgoingMessage(final Conversation.ConversationType type, final String targetId, final String channelId, final boolean canIncludeExpansion, final Message.SentStatus sentStatus, final MessageContent content, final long sentTime, final IRongCoreCallback.ResultCallback<Message> resultCallback);

    public abstract void modifyUltraGroupMessage(final String msgUid, final MessageContent content, final IRongCoreCallback.OperationCallback callback);

    public abstract void recallUltraGroupMessage(final Message message, final IRongCoreCallback.ResultCallback<RecallNotificationMessage> callback);

    public abstract void recallUltraGroupMessage(final Message message, final boolean isDelete, final IRongCoreCallback.ResultCallback<RecallNotificationMessage> callback);

    @Deprecated
    public abstract void removeConversation(final Conversation.ConversationType conversationType, final String targetId, final String channelId, final IRongCoreCallback.ResultCallback<Boolean> callback);

    public abstract void removeConversation(final Conversation.ConversationType conversationType, final String targetId, final String channelId, final boolean isDeleteRemote, final IRongCoreCallback.OperationCallback callback);

    public abstract void removeConversations(List<ConversationIdentifier> conversationIdentifiers, final IRongCoreCallback.ResultCallback<Boolean> callback);

    public abstract void removeNotificationQuietHours(final IRongCoreCallback.OperationCallback callback);

    public abstract void removeRemoteConversations(List<ConversationIdentifier> conversationIdentifiers, IRongCoreCallback.OperationCallback callback);

    public abstract void removeUltraGroupMessageExpansion(final String messageUId, final List<String> keyArray, final IRongCoreCallback.OperationCallback callback);

    public abstract void saveTextMessageDraft(Conversation.ConversationType conversationType, String targetId, String channelId, final String content, final IRongCoreCallback.ResultCallback<Boolean> callback);

    public abstract void searchConversationForAllChannel(final String keyword, final Conversation.ConversationType[] conversationTypes, final String[] objName, final IRongCoreCallback.ResultCallback<List<SearchConversationResult>> callback);

    public abstract void searchConversations(final String keyword, final Conversation.ConversationType[] conversationTypes, final String channelId, final String[] objectNames, final IRongCoreCallback.ResultCallback<List<SearchConversationResult>> resultCallback);

    public abstract void searchMessageByTimestampForAllChannel(final String targetId, final Conversation.ConversationType conversationType, final String keyword, final long startTime, final long endTime, final int offset, final int limit, final IRongCoreCallback.ResultCallback<List<Message>> callback);

    public abstract void searchMessageForAllChannel(final String targetId, final Conversation.ConversationType conversationType, final String keyword, final int count, final long timestamp, final IRongCoreCallback.ResultCallback<List<Message>> callback);

    public abstract void searchMessages(final Conversation.ConversationType conversationType, final String targetId, final String channelId, final String keyword, final int count, final long beginTime, final IRongCoreCallback.ResultCallback<List<Message>> resultCallback);

    public abstract void searchMessages(final Conversation.ConversationType conversationType, final String targetId, final String channelId, final String keyword, final long startTime, final long endTime, final int offset, int limit, final IRongCoreCallback.ResultCallback<List<Message>> resultCallback);

    public abstract void searchMessages(final ConversationIdentifier conversationIdentifier, final String keyword, final String[] objectNameList, final int limit, final long startTime, final IRongCoreCallback.ResultCallback<List<Message>> resultCallback);

    public abstract void searchMessagesByUser(final Conversation.ConversationType conversationType, final String targetId, final String channelId, final String userId, final int count, final long beginTime, final IRongCoreCallback.ResultCallback<List<Message>> resultCallback);

    public abstract void searchMessagesByUserForAllChannel(final Conversation.ConversationType conversationType, final String targetId, final String userId, final long startTime, final int limit, final IRongCoreCallback.ResultCallback<List<Message>> resultCallback);

    public abstract void searchMessagesByUserForChannels(final Conversation.ConversationType conversationType, final String targetId, final String[] channelIds, final String userId, final long startTime, final int limit, final IRongCoreCallback.ResultCallback<List<Message>> resultCallback);

    public abstract void searchMessagesForChannels(final Conversation.ConversationType conversationType, final String targetId, final String[] channelIds, final String keyword, final long startTime, final int limit, final IRongCoreCallback.ResultCallback<List<Message>> resultCallback);

    public abstract void sendDirectionalMediaMessage(final Message message, final String[] userIds, final String pushContent, final String pushData, final IRongCoreCallback.ISendMediaMessageCallback callback);

    public abstract void sendDirectionalMessage(Conversation.ConversationType type, String targetId, String channelId, MessageContent content, final String[] userIds, final String pushContent, final String pushData, final SendMessageOption option, final IRongCoreCallback.ISendMessageCallback callback);

    public abstract void sendDirectionalMessage(final Message message, final String[] userIds, final String pushContent, final String pushData, final SendMessageOption option, final IRongCoreCallback.ISendMessageCallback callback);

    public abstract void sendImageMessage(Conversation.ConversationType type, String targetId, String channelId, MessageContent content, String pushContent, String pushData, final IRongCoreCallback.SendImageMessageCallback callback);

    public abstract void sendMessage(final Conversation.ConversationType type, final String targetId, final String channelId, final MessageContent content, final String pushContent, final String pushData, IRongCoreCallback.ISendMessageCallback callback);

    public abstract void sendReadReceiptMessage(Conversation.ConversationType conversationType, String targetId, String channelId, long timestamp);

    public abstract void sendReadReceiptMessage(Conversation.ConversationType conversationType, String targetId, String channelId, long timestamp, IRongCoreCallback.ISendMessageCallback callback);

    public abstract void sendReadReceiptMessageV4(Conversation.ConversationType conversationType, String targetId, String channelId, String startMessageUID, String endMessageUID, IRongCoreCallback.OperationCallback callback);

    public abstract void sendReadReceiptResponse(Conversation.ConversationType type, String targetId, String channelId, final List<Message> messageList, final IRongCoreCallback.OperationCallback callback);

    public abstract void sendTypingStatus(Conversation.ConversationType conversationType, String targetId, String channelId, String typingContentType);

    public abstract void sendUltraGroupTypingStatus(final String targetId, final String channelId, final IRongCoreEnum.UltraGroupTypingStatus typingStatus, final IRongCoreCallback.OperationCallback callback);

    public abstract void setConversationChannelNotificationLevel(final Conversation.ConversationType conversationType, final String targetId, final String channelId, final IRongCoreEnum.PushNotificationLevel level, final IRongCoreCallback.OperationCallback callback);

    public abstract void setConversationChannelTypingStatusListener(final IConversationChannelListener.ConversationChannelTypingStatusListener listener);

    public abstract void setConversationNotificationLevel(final Conversation.ConversationType conversationType, final String targetId, final IRongCoreEnum.PushNotificationLevel level, final IRongCoreCallback.OperationCallback callback);

    public abstract void setConversationNotificationStatus(final Conversation.ConversationType conversationType, final String targetId, final String channelId, final Conversation.ConversationNotificationStatus notificationStatus, final IRongCoreCallback.ResultCallback<Conversation.ConversationNotificationStatus> callback);

    public abstract void setConversationToTop(final Conversation.ConversationType conversationType, final String targetId, final String channelId, final boolean isTop, final IRongCoreCallback.ResultCallback<Boolean> callback);

    @Deprecated
    public abstract void setConversationToTop(final Conversation.ConversationType conversationType, final String targetId, final String channelId, final boolean isTop, final boolean needCreate, final IRongCoreCallback.ResultCallback<Boolean> callback);

    public abstract void setConversationToTop(final Conversation.ConversationType conversationType, final String id, final String channelId, final boolean isTop, final boolean needCreate, final boolean needUpdateTime, final IRongCoreCallback.ResultCallback<Boolean> callback);

    public abstract void setConversationTypeNotificationLevel(final Conversation.ConversationType conversationType, final IRongCoreEnum.PushNotificationLevel level, final IRongCoreCallback.OperationCallback callback);

    public abstract void setConversationsNotificationLevel(List<ConversationIdentifier> conversationIdentifiers, IRongCoreEnum.PushNotificationLevel level, IRongCoreCallback.OperationCallback callback);

    public abstract void setConversationsToTop(List<ConversationIdentifier> conversationIdentifiers, boolean isTop, ConversationTopOption option, IRongCoreCallback.ResultCallback<Boolean> callback);

    public abstract void setConversationsToTop(List<ConversationIdentifier> conversationIdentifiers, boolean isTop, boolean needCreate, IRongCoreCallback.ResultCallback<Boolean> callback);

    public abstract void setNotificationQuietHoursLevel(NotificationQuietHoursSetting setting, IRongCoreCallback.OperationCallback callback);

    public abstract void setNotificationQuietHoursLevel(final String startTime, final int spanMinutes, final IRongCoreEnum.PushNotificationQuietHoursLevel level, final IRongCoreCallback.OperationCallback callback);

    public abstract void setReadTimestamp(ConversationIdentifier conversationIdentifier, long timestamp, IRongCoreCallback.OperationCallback callback);

    public abstract void setSyncConversationReadStatusListener(IConversationChannelListener.ConversationChannelSyncConversationReadStatusListener listener);

    public abstract void setUltraGroupChannelListener(IRongCoreListener.UltraGroupChannelListener listener);

    public abstract void setUltraGroupConversationChannelDefaultNotificationLevel(final String targetId, final String channelId, final IRongCoreEnum.PushNotificationLevel level, final IRongCoreCallback.OperationCallback callback);

    public abstract void setUltraGroupConversationDefaultNotificationLevel(final String targetId, final IRongCoreEnum.PushNotificationLevel level, final IRongCoreCallback.OperationCallback callback);

    public abstract void setUltraGroupConversationListener(IRongCoreListener.UltraGroupConversationListener listener);

    public abstract void setUltraGroupMessageChangeListener(IRongCoreListener.UltraGroupMessageChangeListener listener);

    public abstract void setUltraGroupReadTimeListener(IRongCoreListener.UltraGroupReadTimeListener listener);

    public abstract void setUltraGroupTypingStatusListener(IRongCoreListener.UltraGroupTypingStatusListener listener);

    public abstract void setUserGroupStatusListener(IRongCoreListener.UserGroupStatusListener userGroupStatusListener);

    public abstract void syncConversationReadStatus(Conversation.ConversationType type, String targetId, String channelId, long timestamp, final IRongCoreCallback.OperationCallback callback);

    public abstract void syncUltraGroupReadStatus(final String targetId, final String channelId, final long timestamp, final IRongCoreCallback.OperationCallback callback);

    public abstract void updateConversationInfo(final Conversation.ConversationType conversationType, final String targetId, final String channelId, final String title, final String portrait, final IRongCoreCallback.ResultCallback<Boolean> callback);

    public abstract void updateUltraGroupMessageExpansion(final Map<String, String> expansion, final String messageUId, final IRongCoreCallback.OperationCallback callback);

    public static ChannelClient getInstance() {
        return ChannelClientImpl.getInstanceForInterior();
    }
}
