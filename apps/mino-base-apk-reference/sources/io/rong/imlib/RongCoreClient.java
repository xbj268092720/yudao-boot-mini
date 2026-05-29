package io.rong.imlib;

import android.app.Activity;
import android.content.Context;
import android.os.RemoteException;
import io.rong.common.rlog.RLogReporter;
import io.rong.imlib.IRongCoreCallback;
import io.rong.imlib.IRongCoreEnum;
import io.rong.imlib.IRongCoreListener;
import io.rong.imlib.RongCommonDefine;
import io.rong.imlib.filetransfer.upload.MediaUploadAuthorInfo;
import io.rong.imlib.listener.FriendEventListener;
import io.rong.imlib.listener.GroupEventListener;
import io.rong.imlib.listener.OnReceiveMessageWrapperListener;
import io.rong.imlib.listener.OnSubscribeEventListener;
import io.rong.imlib.model.AppSettings;
import io.rong.imlib.model.ConnectOption;
import io.rong.imlib.model.Conversation;
import io.rong.imlib.model.ConversationIdentifier;
import io.rong.imlib.model.ConversationTagInfo;
import io.rong.imlib.model.ConversationTopOption;
import io.rong.imlib.model.ConversationsContainingRobotsOption;
import io.rong.imlib.model.DirectionType;
import io.rong.imlib.model.DownloadInfo;
import io.rong.imlib.model.EditedMessageDraft;
import io.rong.imlib.model.FollowInfo;
import io.rong.imlib.model.FriendAddPermission;
import io.rong.imlib.model.FriendApplicationInfo;
import io.rong.imlib.model.FriendApplicationStatus;
import io.rong.imlib.model.FriendApplicationType;
import io.rong.imlib.model.FriendInfo;
import io.rong.imlib.model.FriendRelationInfo;
import io.rong.imlib.model.GetGroupMembersOption;
import io.rong.imlib.model.GroupApplicationDirection;
import io.rong.imlib.model.GroupApplicationInfo;
import io.rong.imlib.model.GroupApplicationStatus;
import io.rong.imlib.model.GroupInfo;
import io.rong.imlib.model.GroupMemberInfo;
import io.rong.imlib.model.GroupMemberRole;
import io.rong.imlib.model.GroupMessageReader;
import io.rong.imlib.model.HistoryMessageOption;
import io.rong.imlib.model.InitOption;
import io.rong.imlib.model.Message;
import io.rong.imlib.model.MessageContent;
import io.rong.imlib.model.MessageIdentifier;
import io.rong.imlib.model.PagingQueryOption;
import io.rong.imlib.model.QueryFriendsDirectionType;
import io.rong.imlib.model.QuitGroupConfig;
import io.rong.imlib.model.RCIMProxy;
import io.rong.imlib.model.ReadReceiptInfoV5;
import io.rong.imlib.model.ReadReceiptUsersOption;
import io.rong.imlib.model.ReadReceiptUsersResult;
import io.rong.imlib.model.RecallMessageOption;
import io.rong.imlib.model.ReceivedProfile;
import io.rong.imlib.model.RemoteHistoryMsgOption;
import io.rong.imlib.model.RobotInfo;
import io.rong.imlib.model.SearchConversationResult;
import io.rong.imlib.model.SendMessageOption;
import io.rong.imlib.model.SubscribeEventRequest;
import io.rong.imlib.model.SubscribeInfoEvent;
import io.rong.imlib.model.SubscribeUserOnlineStatus;
import io.rong.imlib.model.TagInfo;
import io.rong.imlib.model.TranslateMessagesParams;
import io.rong.imlib.model.TranslateTextsParams;
import io.rong.imlib.model.TranslationInfo;
import io.rong.imlib.model.UserProfile;
import io.rong.imlib.model.UserProfileVisibility;
import io.rong.imlib.params.ConversationBatchDeletionParams;
import io.rong.imlib.params.GetUnreadMentionMeConversationListParams;
import io.rong.imlib.params.ModifyMessageParams;
import io.rong.imlib.params.RefreshReferenceMessageParams;
import io.rong.imlib.params.SearchMessageParams;
import io.rong.imlib.params.StreamMessageRequestParams;
import io.rong.imlib.typingmessage.TypingMessageManager;
import io.rong.imlib.typingmessage.TypingStatus;
import io.rong.message.RecallNotificationMessage;
import java.util.ArrayList;
import java.util.Collection;
import java.util.List;
import java.util.Map;

/* loaded from: classes2.dex */
public abstract class RongCoreClient {
    public static String getCommitId() {
        return io.rong.libcore.BuildConfig.IMSDK_COMMIT_ID;
    }

    public static String getVersion() {
        return "5.36.0";
    }

    public abstract void acceptFriendApplication(final String userId, final IRongCoreCallback.OperationCallback callback);

    public abstract void acceptGroupApplication(final String groupId, final String inviterId, final String applicantId, final IRongCoreCallback.ResultCallback<IRongCoreEnum.CoreErrorCode> callback);

    public abstract void acceptGroupInvite(final String groupId, final String inviterId, final IRongCoreCallback.OperationCallback callback);

    public abstract void addConversationStatusListener(final IRongCoreListener.ConversationStatusListener listener);

    public abstract void addConversationsToTag(final String tagId, final List<ConversationIdentifier> conversationIdentifierList, final IRongCoreCallback.OperationCallback callback);

    public abstract void addDatabaseStatusListener(IRongCoreListener.DatabaseUpgradeStatusListener listener);

    public abstract void addFriend(final String userId, final DirectionType directionType, final String extra, final IRongCoreCallback.ResultCallback<IRongCoreEnum.CoreErrorCode> callback);

    public abstract void addGroupFollows(final String groupId, final List<String> userIds, final IRongCoreCallback.OperationCallback callback);

    public abstract void addGroupManagers(final String groupId, final List<String> userIds, final IRongCoreCallback.OperationCallback callback);

    public abstract boolean addMessageModifiedListener(IRongCoreListener.MessageModifiedListener listener);

    public abstract boolean addMessageReadReceiptV5Listener(IRongCoreListener.MessageReadReceiptV5Listener listener);

    public abstract void addRobotEventListener(IRongCoreListener.RobotEventListener listener);

    public abstract void addSpeechToTextListener(IRongCoreListener.SpeechToTextListener listener);

    public abstract boolean addStreamMessageRequestEventListener(IRongCoreListener.StreamMessageRequestEventListener listener);

    public abstract void addSubscribeEventListener(OnSubscribeEventListener listener);

    public abstract void addTag(final TagInfo tagInfo, final IRongCoreCallback.OperationCallback callback);

    public abstract void addToBlacklist(final String userId, final IRongCoreCallback.OperationCallback callback);

    public abstract void addTranslationListener(IRongCoreListener.TranslationListener listener);

    public abstract void addUserSettingsListener(IRongCoreListener.UserSettingsListener listener);

    public abstract void appOnStart();

    public abstract void batchDeleteConversations(final ConversationBatchDeletionParams params, final IRongCoreCallback.OperationCallback callback);

    public abstract void batchInsertMessage(final List<Message> messages, final IRongCoreCallback.ResultCallback<Boolean> callback);

    public abstract void batchInsertMessage(final List<Message> messages, boolean enableCheck, final IRongCoreCallback.ResultCallback<Boolean> callback);

    public abstract void batchSetConversationTranslateStrategy(final List<ConversationIdentifier> identifiers, final IRongCoreEnum.TranslateStrategy strategy, final IRongCoreCallback.OperationCallback callback);

    public abstract void beginDestructMessage(Message message, IRongCoreListener.DestructCountDownTimerListener pListener);

    public abstract void cancelDownloadMediaMessage(final Message message, final IRongCoreCallback.OperationCallback callback);

    public abstract void cancelSDKHeartBeat();

    public abstract void cancelSendMediaMessage(final Message message, final IRongCoreCallback.OperationCallback callback);

    public abstract void checkFriends(final List<String> userIds, final DirectionType directionType, final IRongCoreCallback.ResultCallback<List<FriendRelationInfo>> callback);

    public abstract void cleanHistoryMessages(final Conversation.ConversationType conversationType, final String targetId, final long recordTime, final boolean cleanRemote, final IRongCoreCallback.OperationCallback callback);

    public abstract void cleanRemoteHistoryMessages(final Conversation.ConversationType conversationType, final String targetId, final long recordTime, final IRongCoreCallback.OperationCallback callback);

    public abstract void clearConversations(final IRongCoreCallback.ResultCallback<Boolean> callback, final Conversation.ConversationType... conversationTypes);

    public abstract void clearConversationsByTag(final String tagId, final boolean deleteMessage, final IRongCoreCallback.ResultCallback<Boolean> callback);

    public abstract void clearEditedMessageDraft(final ConversationIdentifier identifier, final IRongCoreCallback.OperationCallback callback);

    public abstract void clearMessages(final Conversation.ConversationType conversationType, final String targetId, final IRongCoreCallback.ResultCallback<Boolean> callback);

    public abstract void clearMessagesUnreadStatus(final Conversation.ConversationType conversationType, final String targetId, final long timestamp, final IRongCoreCallback.OperationCallback callback);

    public abstract void clearMessagesUnreadStatus(final Conversation.ConversationType conversationType, final String targetId, final IRongCoreCallback.ResultCallback<Boolean> callback);

    public abstract void clearMessagesUnreadStatusByTag(final String tagId, final IRongCoreCallback.ResultCallback<Boolean> callback);

    public abstract void clearTextMessageDraft(Conversation.ConversationType conversationType, String targetId, final IRongCoreCallback.ResultCallback<Boolean> callback);

    @Deprecated
    public abstract void createGroup(final GroupInfo groupInfo, final List<String> inviteeUserIds, final IRongCoreCallback.CreateGroupCallback callback);

    public abstract void createGroup(final GroupInfo groupInfo, final List<String> inviteeUserIds, final IRongCoreCallback.ExamineCreateGroupCallback callback);

    public abstract void deleteFriends(final List<String> userIds, final DirectionType directionType, final IRongCoreCallback.OperationCallback callback);

    public abstract void deleteMessages(final Conversation.ConversationType conversationType, final String targetId, final IRongCoreCallback.ResultCallback<Boolean> callback);

    public abstract void deleteMessages(final int[] messageIds, final IRongCoreCallback.ResultCallback<Boolean> callback);

    public abstract void deleteRemoteMessages(final Conversation.ConversationType conversationType, final String targetId, final Message[] messages, final IRongCoreCallback.OperationCallback callback);

    public abstract void disconnect();

    @Deprecated
    public abstract void disconnect(final boolean isReceivePush);

    public abstract void dismissGroup(final String groupId, final IRongCoreCallback.OperationCallback callback);

    public abstract Map doMethod(final String clazzName, final String methodKey, final Map param) throws RemoteException;

    public abstract void downloadMedia(Conversation.ConversationType conversationType, String targetId, final IRongCoreEnum.MediaType mediaType, final String imageUrl, final IRongCoreCallback.DownloadMediaCallback callback);

    public abstract void downloadMediaFile(final String fileUniqueId, final String fileUrl, final String fileName, final String path, final IRongCoreCallback.IDownloadMediaFileCallback callback);

    public abstract void downloadMediaMessage(final Message message, final IRongCoreCallback.IDownloadMediaMessageCallback callback);

    public abstract void enableSingleProcess(boolean enable);

    public abstract String getAIAddress();

    public abstract void getAllRobots(final IRongCoreCallback.ResultCallback<List<RobotInfo>> callback);

    public abstract AppSettings getAppSettings();

    public abstract void getAutoTranslateEnabled(final IRongCoreCallback.ResultCallback<Boolean> callback);

    public abstract void getBlacklist(final IRongCoreCallback.GetBlacklistCallback callback);

    public abstract void getBlacklistStatus(final String userId, final IRongCoreCallback.ResultCallback<IRongCoreEnum.BlacklistStatus> callback);

    public abstract void getBlockedConversationList(final IRongCoreCallback.ResultCallback<List<Conversation>> callback, final Conversation.ConversationType... conversationTypes);

    public abstract void getConversation(final Conversation.ConversationType conversationType, final String targetId, final IRongCoreCallback.ResultCallback<Conversation> callback);

    public abstract void getConversationList(final IRongCoreCallback.ResultCallback<List<Conversation>> callback);

    public abstract void getConversationList(final IRongCoreCallback.ResultCallback<List<Conversation>> callback, final Conversation.ConversationType... conversationTypes);

    public abstract void getConversationListByPage(final IRongCoreCallback.ResultCallback<List<Conversation>> callback, final long timeStamp, final int count, final boolean topPriority, final Conversation.ConversationType... conversationTypes);

    public abstract void getConversationListByPage(final IRongCoreCallback.ResultCallback<List<Conversation>> callback, final long timeStamp, final int count, final Conversation.ConversationType... conversationTypes);

    public abstract void getConversationNotificationStatus(final Conversation.ConversationType conversationType, final String targetId, final IRongCoreCallback.ResultCallback<Conversation.ConversationNotificationStatus> callback);

    public abstract void getConversationTopStatus(final String targetId, final Conversation.ConversationType conversationType, final IRongCoreCallback.ResultCallback<Boolean> callback);

    public abstract void getConversationTopStatusInTag(final ConversationIdentifier conversationIdentifier, final String tagId, final IRongCoreCallback.ResultCallback<Boolean> callback);

    public abstract void getConversations(final List<ConversationIdentifier> conversationIdentifiers, final IRongCoreCallback.ResultCallback<List<Conversation>> callback);

    public abstract void getConversationsFromTagByPage(final String tagId, final long ts, int count, final IRongCoreCallback.ResultCallback<List<Conversation>> callback);

    public abstract void getConversationsIncludingRobots(final ConversationsContainingRobotsOption option, final IRongCoreCallback.ResultCallback<List<Conversation>> callback);

    public abstract IRongCoreListener.ConnectionStatusListener.ConnectionStatus getCurrentConnectionStatus();

    public abstract RCIMProxy getCurrentProxy();

    public abstract String getCurrentUserId();

    public abstract long getDeltaTime();

    public abstract void getDownloadInfo(final String tag, final IRongCoreCallback.ResultCallback<DownloadInfo> callback);

    public abstract void getEditedMessageDraft(final ConversationIdentifier identifier, final IRongCoreCallback.ResultCallback<EditedMessageDraft> callback);

    public abstract void getFriendAddPermission(final IRongCoreCallback.ResultCallback<FriendAddPermission> callback);

    public abstract void getFriendApplications(final PagingQueryOption option, final FriendApplicationType[] types, final FriendApplicationStatus[] status, final IRongCoreCallback.PageResultCallback<FriendApplicationInfo> callback);

    public abstract void getFriends(final QueryFriendsDirectionType type, final IRongCoreCallback.ResultCallback<List<FriendInfo>> callback);

    public abstract void getFriendsInfo(final List<String> userIds, final IRongCoreCallback.ResultCallback<List<FriendInfo>> callback);

    public abstract int getGIFLimitSize();

    public abstract void getGroupApplications(final PagingQueryOption option, final GroupApplicationDirection[] directions, final GroupApplicationStatus[] status, final IRongCoreCallback.PageResultCallback<GroupApplicationInfo> callback);

    public abstract void getGroupFollows(final String groupId, final IRongCoreCallback.ResultCallback<List<FollowInfo>> callback);

    public abstract void getGroupMembers(final String groupId, final List<String> userIds, final IRongCoreCallback.ResultCallback<List<GroupMemberInfo>> callback);

    public abstract void getGroupMembersByRole(final String groupId, final GroupMemberRole role, final GetGroupMembersOption option, final IRongCoreCallback.PageResultCallback<GroupMemberInfo> callback);

    public abstract void getGroupMembersByRole(final String groupId, final GroupMemberRole role, final PagingQueryOption option, final IRongCoreCallback.PageResultCallback<GroupMemberInfo> callback);

    public abstract void getGroupsInfo(final List<String> groupIds, final IRongCoreCallback.ResultCallback<List<GroupInfo>> callback);

    @Deprecated
    public abstract List<Message> getHistoryMessages(Conversation.ConversationType conversationType, String targetId, int oldestMessageId, int count);

    @Deprecated
    public abstract List<Message> getHistoryMessages(Conversation.ConversationType conversationType, String targetId, String objectName, int oldestMessageId, int count);

    public abstract void getHistoryMessages(final Conversation.ConversationType conversationType, final String targetId, final int oldestMessageId, final int count, final IRongCoreCallback.ResultCallback<List<Message>> callback);

    public abstract void getHistoryMessages(final Conversation.ConversationType conversationType, final String targetId, final long sentTime, final int before, final int after, final IRongCoreCallback.ResultCallback<List<Message>> resultCallback);

    public abstract void getHistoryMessages(final Conversation.ConversationType conversationType, final String targetId, final String objectName, final int oldestMessageId, final int count, final IRongCoreCallback.ResultCallback<List<Message>> callback);

    public abstract void getHistoryMessages(final Conversation.ConversationType conversationType, final String targetId, final String objectName, final int baseMessageId, final int count, final RongCommonDefine.GetMessageDirection direction, final IRongCoreCallback.ResultCallback<List<Message>> callback);

    public abstract void getHistoryMessages(final Conversation.ConversationType conversationType, final String targetId, final List<String> objectNames, final long timestamp, final int count, final RongCommonDefine.GetMessageDirection direction, final IRongCoreCallback.ResultCallback<List<Message>> callback);

    public abstract void getJoinedGroups(final List<String> groupIds, final IRongCoreCallback.ResultCallback<List<GroupInfo>> callback);

    public abstract void getJoinedGroupsByRole(final GroupMemberRole role, final PagingQueryOption option, final IRongCoreCallback.PageResultCallback<GroupInfo> callback);

    public abstract void getLatestMessages(final Conversation.ConversationType conversationType, final String targetId, final int count, final IRongCoreCallback.ResultCallback<List<Message>> callback);

    public abstract void getMediaUploadAuthorInfo(final String fileName, String url, final IRongCoreCallback.ResultCallback<MediaUploadAuthorInfo> callback);

    public abstract void getMessage(final int messageId, final IRongCoreCallback.ResultCallback<Message> callback);

    public abstract void getMessageByUid(final String uid, final IRongCoreCallback.ResultCallback<Message> callback);

    public abstract void getMessageCount(final Conversation.ConversationType conversationType, final String targetId, final IRongCoreCallback.ResultCallback<Integer> callback);

    public abstract void getMessageReadReceiptInfoV5(final ConversationIdentifier identifier, final List<String> messageUIds, final IRongCoreCallback.ResultCallback<List<ReadReceiptInfoV5>> callback);

    public abstract void getMessageReadReceiptInfoV5ByIdentifiers(final List<MessageIdentifier> identifiers, final IRongCoreCallback.ResultCallback<List<ReadReceiptInfoV5>> callback);

    public abstract void getMessageReadReceiptV4(String targetId, String messageUID, IRongCoreCallback.ResultCallbackEx<Integer, Integer, List<GroupMessageReader>> callback);

    public abstract void getMessages(final Conversation.ConversationType conversationType, final String targetId, final HistoryMessageOption historyMsgOption, final IRongCoreCallback.IGetMessageCallback callback);

    public abstract void getMessagesReadReceiptByUsersV5(ConversationIdentifier identifier, String messageUId, List<String> userIds, final IRongCoreCallback.ResultCallback<ReadReceiptUsersResult> callback);

    public abstract void getMessagesReadReceiptUsersByPageV5(final ConversationIdentifier identifier, final String messageUId, final ReadReceiptUsersOption option, final IRongCoreCallback.ResultCallback<ReadReceiptUsersResult> callback);

    public abstract String getMinioOSSAddr();

    public abstract void getMyUserProfile(IRongCoreCallback.ResultCallback<UserProfile> callback);

    public abstract void getMyUserProfileVisibility(IRongCoreCallback.ResultCallback<UserProfileVisibility> callback);

    public abstract void getNotificationQuietHours(final IRongCoreCallback.GetNotificationQuietHoursCallback callback);

    public abstract void getOfflineMessageDuration(final IRongCoreCallback.ResultCallback<String> callback);

    @Deprecated
    public abstract void getPrivateDownloadToken(String fileName, IRongCoreCallback.ResultCallback<String> callback);

    public abstract void getPushContentShowStatus(final IRongCoreCallback.ResultCallback<Boolean> callback);

    public abstract void getPushLanguage(final IRongCoreCallback.ResultCallback<IRongCoreEnum.PushLanguage> callback);

    public abstract void getPushReceiveStatus(final IRongCoreCallback.ResultCallback<Boolean> callback);

    public abstract RCConfiguration getRCConfiguration();

    public abstract void getRemoteConversations(IRongCoreCallback.OperationCallback callback);

    public abstract void getRemoteHistoryMessages(final Conversation.ConversationType conversationType, final String targetId, final long dateTime, final int count, final IRongCoreCallback.ResultCallback<List<Message>> callback);

    public abstract void getRemoteHistoryMessages(final Conversation.ConversationType conversationType, final String targetId, final RemoteHistoryMsgOption remoteHistoryMsgOption, final IRongCoreCallback.ResultCallback<List<Message>> callback);

    public abstract void getRobotById(final String robotId, final IRongCoreCallback.ResultCallback<RobotInfo> callback);

    public abstract long getSendTimeByMessageId(int messageId);

    public abstract void getSubscribeUsersOnlineStatus(final List<String> userIds, final IRongCoreCallback.ResultCallback<List<SubscribeUserOnlineStatus>> callback);

    public abstract void getTags(final IRongCoreCallback.ResultCallback<List<TagInfo>> callback);

    public abstract void getTagsFromConversation(final ConversationIdentifier conversationIdentifier, final IRongCoreCallback.ResultCallback<List<ConversationTagInfo>> callback);

    public abstract void getTextMessageDraft(final Conversation.ConversationType conversationType, final String targetId, final IRongCoreCallback.ResultCallback<String> callback);

    public abstract void getTheFirstUnreadMessage(final Conversation.ConversationType conversationType, final String targetId, final IRongCoreCallback.ResultCallback<Message> callback);

    public abstract void getTopConversationList(final IRongCoreCallback.ResultCallback<List<Conversation>> callback, final Conversation.ConversationType... conversationTypes);

    @Deprecated
    public abstract Activity getTopForegroundActivity();

    public abstract void getTotalUnreadCount(final IRongCoreCallback.ResultCallback<Integer> callback);

    public abstract void getTotalUnreadCount(final IRongCoreCallback.ResultCallback<Integer> callback, final Conversation... conversations);

    public abstract TranslationInfo getTranslationInfo(int messageId, String language);

    public abstract void getTranslationLanguage(final IRongCoreCallback.ResultCallback<String> callback);

    public abstract Collection<TypingStatus> getTypingUserListFromConversation(Conversation.ConversationType conversationType, String targetId);

    public abstract void getUnreadConversationList(final IRongCoreCallback.ResultCallback<List<Conversation>> callback, final Conversation.ConversationType... conversationTypes);

    public abstract void getUnreadCount(final IRongCoreCallback.ResultCallback<Integer> callback, final Conversation.ConversationType... conversationTypes);

    public abstract void getUnreadCount(final Conversation.ConversationType conversationType, final String targetId, final IRongCoreCallback.ResultCallback<Integer> callback);

    public abstract void getUnreadCount(String targetId, Conversation.ConversationType conversationType, String[] objectNames, IRongCoreCallback.ResultCallback<Integer> callback);

    public abstract void getUnreadCount(final Conversation.ConversationType[] conversationTypes, final IRongCoreCallback.ResultCallback<Integer> callback);

    public abstract void getUnreadCount(final Conversation.ConversationType[] conversationTypes, final boolean containBlocked, final IRongCoreCallback.ResultCallback<Integer> callback);

    public abstract void getUnreadCountByTag(final String tagId, final boolean containBlocked, final IRongCoreCallback.ResultCallback<Integer> callback);

    public abstract void getUnreadMentionMeConversationList(final GetUnreadMentionMeConversationListParams params, final IRongCoreCallback.ResultCallback<List<Conversation>> callback);

    public abstract void getUnreadMentionedMessages(final Conversation.ConversationType conversationType, final String targetId, final int count, final boolean desc, final IRongCoreCallback.ResultCallback<List<Message>> callback);

    public abstract void getUnreadMentionedMessages(final Conversation.ConversationType conversationType, final String targetId, final IRongCoreCallback.ResultCallback<List<Message>> callback);

    public abstract void getUntaggedConversationListByPage(final long timestamp, final int count, final boolean topPriority, final IRongCoreCallback.ResultCallback<List<Conversation>> callback);

    public abstract void getUserProfiles(List<String> userIdList, IRongCoreCallback.ResultCallback<List<UserProfile>> callback);

    public abstract void getVendorToken(final IRongCoreCallback.ResultCallback<String> resultCallback);

    public abstract int getVideoLimitTime();

    public abstract void insertIncomingMessage(final Conversation.ConversationType type, final String targetId, final String senderUserId, final Message.ReceivedStatus receivedStatus, final MessageContent content, final long sentTime, final IRongCoreCallback.ResultCallback<Message> resultCallback);

    public abstract void insertIncomingMessage(Conversation.ConversationType type, String targetId, String senderUserId, Message.ReceivedStatus receivedStatus, MessageContent content, IRongCoreCallback.ResultCallback<Message> resultCallback);

    public abstract void insertOutgoingMessage(final Conversation.ConversationType type, final String targetId, final Message.SentStatus sentStatus, final MessageContent content, final long sentTime, final IRongCoreCallback.ResultCallback<Message> resultCallback);

    public abstract void insertOutgoingMessage(Conversation.ConversationType type, String targetId, Message.SentStatus sentStatus, MessageContent content, IRongCoreCallback.ResultCallback<Message> resultCallback);

    public abstract void inviteUsersToGroup(final String groupId, final List<String> userIds, final IRongCoreCallback.ResultCallback<IRongCoreEnum.CoreErrorCode> callback);

    public abstract boolean isFileDownloading(Object uid);

    public abstract boolean isTextTranslationSupported();

    public abstract void joinGroup(final String groupId, final IRongCoreCallback.ResultCallback<IRongCoreEnum.CoreErrorCode> callback);

    public abstract void kickGroupMembers(final String groupId, final List<String> userIds, final QuitGroupConfig config, final IRongCoreCallback.OperationCallback callback);

    @Deprecated
    public abstract void logout();

    public abstract void logout(IRongCoreCallback.OperationCallback callback);

    public abstract void modifyMessageWithParams(final ModifyMessageParams params, final IRongCoreCallback.ModifyMessageCallback callback);

    public abstract void pauseDownloadMediaFile(final String fileUniqueId, final IRongCoreCallback.OperationCallback callback);

    public abstract void pauseDownloadMediaMessage(final Message message, final IRongCoreCallback.OperationCallback callback);

    public abstract void querySubscribeEvent(SubscribeEventRequest request, int pageSize, int startIndex, IRongCoreCallback.ResultCallback<List<SubscribeInfoEvent>> callback);

    public abstract void querySubscribeEvent(SubscribeEventRequest request, IRongCoreCallback.ResultCallback<List<SubscribeInfoEvent>> callback);

    public abstract void quitGroup(final String groupId, final QuitGroupConfig config, final IRongCoreCallback.OperationCallback callback);

    public abstract void recallMessage(final Message message, final RecallMessageOption recallMessageOption, final String pushContent, final IRongCoreCallback.ResultCallback<Message> callback);

    public abstract void recallMessage(final Message message, final String pushContent, final IRongCoreCallback.ResultCallback<RecallNotificationMessage> callback);

    public abstract void refreshReferenceMessageWithParams(final RefreshReferenceMessageParams params, final IRongCoreCallback.RefreshReferenceMessageCallback callback);

    public abstract void refuseFriendApplication(final String userId, final IRongCoreCallback.OperationCallback callback);

    public abstract void refuseGroupApplication(final String groupId, final String inviterId, final String applicantId, final String reason, final IRongCoreCallback.OperationCallback callback);

    public abstract void refuseGroupInvite(final String groupId, final String inviterId, final String reason, final IRongCoreCallback.OperationCallback callback);

    @Deprecated
    public abstract void removeConversation(final Conversation.ConversationType conversationType, final String targetId, final IRongCoreCallback.ResultCallback<Boolean> callback);

    public abstract void removeConversation(final Conversation.ConversationType conversationType, final String targetId, final boolean isDeleteRemote, final IRongCoreCallback.OperationCallback callback);

    public abstract void removeConversationStatusListener(final IRongCoreListener.ConversationStatusListener listener);

    public abstract void removeConversationsFromTag(final String tagId, final List<ConversationIdentifier> conversationIdentifierList, final IRongCoreCallback.OperationCallback callback);

    public abstract IRongCoreEnum.CoreErrorCode removeDatabase(String userId);

    public abstract void removeDatabaseStatusListener(IRongCoreListener.DatabaseUpgradeStatusListener listener);

    public abstract void removeFromBlacklist(final String userId, final IRongCoreCallback.OperationCallback callback);

    public abstract void removeGroupFollows(final String groupId, final List<String> userIds, final IRongCoreCallback.OperationCallback callback);

    public abstract void removeGroupManagers(final String groupId, final List<String> userIds, final IRongCoreCallback.OperationCallback callback);

    public abstract void removeMessageExpansion(final List<String> keyArray, final String messageUId, final IRongCoreCallback.OperationCallback callback);

    public abstract void removeMessageModifiedListener(IRongCoreListener.MessageModifiedListener listener);

    public abstract void removeMessageReadReceiptV5Listener(IRongCoreListener.MessageReadReceiptV5Listener listener);

    public abstract void removeNotificationQuietHours(final IRongCoreCallback.OperationCallback callback);

    public abstract void removeRobotEventListener(IRongCoreListener.RobotEventListener listener);

    public abstract void removeSpeechToTextListener(IRongCoreListener.SpeechToTextListener listener);

    public abstract void removeStreamMessageRequestEventListener(IRongCoreListener.StreamMessageRequestEventListener listener);

    public abstract void removeTag(final String tagId, final IRongCoreCallback.OperationCallback callback);

    public abstract void removeTagsFromConversation(final ConversationIdentifier conversationIdentifier, final List<String> tagIds, final IRongCoreCallback.OperationCallback callback);

    public abstract void removeTranslationListener(IRongCoreListener.TranslationListener listener);

    public abstract void removeUserSettingsListener(IRongCoreListener.UserSettingsListener listener);

    public abstract void requestSpeechToTextForMessage(final String messageUId, final IRongCoreCallback.OperationCallback callback);

    public abstract void requestStreamMessageContent(StreamMessageRequestParams params, IRongCoreCallback.OperationCallback callback);

    public abstract void saveEditedMessageDraft(final EditedMessageDraft draft, final ConversationIdentifier identifier, final IRongCoreCallback.OperationCallback callback);

    public abstract void saveMessageTranslation(int messageId, String content, String targetLanguage);

    public abstract void saveTextMessageDraft(Conversation.ConversationType conversationType, String targetId, final String content, final IRongCoreCallback.ResultCallback<Boolean> callback);

    public abstract void searchConversations(final String keyword, final Conversation.ConversationType[] conversationTypes, final String[] objectNames, final IRongCoreCallback.ResultCallback<List<SearchConversationResult>> resultCallback);

    public abstract void searchFriendsInfo(final String name, final IRongCoreCallback.ResultCallback<List<FriendInfo>> callback);

    public abstract void searchGroupMembers(final String groupId, final String name, final PagingQueryOption option, final IRongCoreCallback.PageResultCallback<GroupMemberInfo> callback);

    public abstract void searchJoinedGroups(final String groupName, final PagingQueryOption option, final IRongCoreCallback.PageResultCallback<GroupInfo> callback);

    public abstract void searchMessages(final Conversation.ConversationType conversationType, final String targetId, final String keyword, final int count, final long beginTime, final IRongCoreCallback.ResultCallback<List<Message>> resultCallback);

    public abstract void searchMessages(final Conversation.ConversationType conversationType, final String targetId, final String keyword, final long startTime, final long endTime, final int offset, final int limit, final IRongCoreCallback.ResultCallback<List<Message>> resultCallback);

    public abstract void searchMessages(final ConversationIdentifier conversationIdentifier, final String keyword, final String[] objectNameList, final int limit, final long startTime, final IRongCoreCallback.ResultCallback<List<Message>> resultCallback);

    public abstract void searchMessagesByUser(final Conversation.ConversationType conversationType, final String targetId, final String userId, final int count, final long beginTime, final IRongCoreCallback.ResultCallback<List<Message>> resultCallback);

    public abstract void searchMessagesWithParams(SearchMessageParams params, IRongCoreCallback.ExResultCallback<List<Message>, Integer> callback);

    public abstract void searchUserProfileByUniqueId(String uniqueId, IRongCoreCallback.ResultCallback<UserProfile> callback);

    public abstract void sendDirectionalMediaMessage(final Message message, final String[] userIds, final String pushContent, final String pushData, final IRongCoreCallback.ISendMediaMessageCallback callback);

    public abstract void sendDirectionalMessage(Conversation.ConversationType type, String targetId, MessageContent content, final String[] userIds, final String pushContent, final String pushData, final IRongCoreCallback.ISendMessageCallback callback);

    public abstract void sendDirectionalMessage(Conversation.ConversationType type, String targetId, MessageContent content, final String[] userIds, final String pushContent, final String pushData, final SendMessageOption option, final IRongCoreCallback.ISendMessageCallback callback);

    public abstract void sendDirectionalMessage(final Message message, final String[] userIds, final String pushContent, final String pushData, final IRongCoreCallback.ISendMessageCallback callback);

    public abstract void sendDirectionalMessage(final Message message, final String[] userIds, final String pushContent, final String pushData, final SendMessageOption option, final IRongCoreCallback.ISendMessageCallback callback);

    public abstract void sendImageMessage(Conversation.ConversationType type, String targetId, MessageContent content, String pushContent, String pushData, final IRongCoreCallback.SendImageMessageCallback callback);

    public abstract void sendImageMessage(Message message, final String pushContent, final String pushData, final IRongCoreCallback.SendImageMessageCallback callback);

    public abstract void sendImageMessage(final Message message, final String pushContent, final String pushData, final IRongCoreCallback.SendImageMessageWithUploadListenerCallback callback);

    public abstract void sendMediaMessage(final Message message, final String pushContent, final String pushData, final IRongCoreCallback.ISendMediaMessageCallback callback);

    public abstract void sendMediaMessage(final Message message, final String pushContent, final String pushData, final IRongCoreCallback.ISendMediaMessageCallbackWithUploader callback);

    public abstract void sendMediaMessage(final Message message, final String pushContent, final String pushData, final SendMessageOption option, final IRongCoreCallback.ISendMediaMessageCallback callback);

    public abstract void sendMediaMessage(final Message message, final String pushContent, final String pushData, final SendMessageOption option, final IRongCoreCallback.ISendMediaMessageCallbackWithUploader callback);

    public abstract void sendMessage(final Conversation.ConversationType type, final String targetId, final MessageContent content, final String pushContent, final String pushData, IRongCoreCallback.ISendMessageCallback callback);

    public abstract void sendMessage(final Message message, final String pushContent, final String pushData, final IRongCoreCallback.ISendMessageCallback callback);

    public abstract void sendMessage(final Message message, final String pushContent, final String pushData, final SendMessageOption option, final IRongCoreCallback.ISendMessageCallback callback);

    public abstract void sendPing();

    @Deprecated
    public abstract void sendReadReceiptMessage(Conversation.ConversationType conversationType, String targetId, long timestamp);

    public abstract void sendReadReceiptMessage(Conversation.ConversationType conversationType, String targetId, long timestamp, final IRongCoreCallback.ISendMessageCallback callback);

    public abstract void sendReadReceiptMessageV4(Conversation.ConversationType conversationType, String targetId, String startMessageUID, String endMessageUID, IRongCoreCallback.OperationCallback callback);

    public abstract void sendReadReceiptRequest(final Message message, final IRongCoreCallback.OperationCallback callback);

    public abstract void sendReadReceiptResponse(Conversation.ConversationType type, String targetId, final List<Message> messageList, final IRongCoreCallback.OperationCallback callback);

    public abstract void sendReadReceiptResponseV5(final ConversationIdentifier identifier, final List<String> messageUIds, final IRongCoreCallback.OperationCallback callback);

    public abstract void sendTypingStatus(Conversation.ConversationType conversationType, String targetId, String typingContentType);

    public abstract void setAppVer(String appVer);

    public abstract void setAutoTranslateEnable(final boolean enable, final IRongCoreCallback.OperationCallback callback);

    public abstract void setCheckDuplicateMessage(boolean enableCheck);

    public abstract void setConversationListener(final IRongCoreListener.ConversationListener listener);

    public abstract void setConversationNotificationStatus(final Conversation.ConversationType conversationType, final String targetId, final Conversation.ConversationNotificationStatus notificationStatus, final IRongCoreCallback.ResultCallback<Conversation.ConversationNotificationStatus> callback);

    @Deprecated
    public abstract void setConversationStatusListener(final IRongCoreListener.ConversationStatusListener listener);

    public abstract void setConversationTagListener(final IRongCoreListener.ConversationTagListener listener);

    public abstract void setConversationToTop(Conversation.ConversationType conversationType, String targetId, boolean isTop, IRongCoreCallback.ResultCallback<Boolean> callback);

    @Deprecated
    public abstract void setConversationToTop(final Conversation.ConversationType conversationType, final String targetId, final boolean isTop, final boolean needCreate, final IRongCoreCallback.ResultCallback<Boolean> callback);

    public abstract void setConversationToTop(final Conversation.ConversationType conversationType, final String id, final boolean isTop, final boolean needCreate, final boolean needUpdateTime, final IRongCoreCallback.ResultCallback<Boolean> callback);

    public abstract void setConversationToTopInTag(final String tagId, final ConversationIdentifier conversationIdentifier, final boolean isTop, final IRongCoreCallback.OperationCallback callback);

    public abstract void setConversationsToTop(List<ConversationIdentifier> conversationIdentifiers, boolean isTop, ConversationTopOption option, IRongCoreCallback.ResultCallback<Boolean> callback);

    public abstract void setDatabaseOperationTimeThreshold(int milliseconds);

    public abstract void setFriendAddPermission(final FriendAddPermission permission, final IRongCoreCallback.OperationCallback callback);

    public abstract void setFriendEventListener(final FriendEventListener listener);

    public abstract void setFriendInfo(final String userId, final String remark, final Map<String, String> extProfile, final IRongCoreCallback.ExamineOperationCallback callback);

    @Deprecated
    public abstract void setFriendInfo(final String userId, final String remark, final Map<String, String> extProfile, final IRongCoreCallback.OperationCallback callback);

    public abstract void setGroupEventListener(final GroupEventListener listener);

    public abstract void setGroupMemberInfo(final String groupId, final String userId, final String nickname, final String extra, final IRongCoreCallback.ExamineOperationCallback callback);

    @Deprecated
    public abstract void setGroupMemberInfo(final String groupId, final String userId, final String nickname, final String extra, final IRongCoreCallback.OperationCallback callback);

    public abstract void setGroupRemark(final String groupId, final String remark, final IRongCoreCallback.OperationCallback callback);

    public abstract void setMessageBlockListener(IRongCoreListener.MessageBlockListener listener);

    public abstract void setMessageContent(final int messageId, final MessageContent content, final String objectName, final List<String> searchWords, final IRongCoreCallback.ResultCallback<Boolean> resultCallback);

    public abstract void setMessageExpansionListener(IRongCoreListener.MessageExpansionListener listener);

    public abstract void setMessageExtra(final int messageId, final String value, final IRongCoreCallback.ResultCallback<Boolean> callback);

    public abstract void setMessageReadTime(final long messageId, final long timestamp, final IRongCoreCallback.OperationCallback callback);

    public abstract void setMessageReceivedStatus(final int messageId, final Message.ReceivedStatus receivedStatus, final IRongCoreCallback.ResultCallback<Boolean> callback);

    public abstract void setMessageSentStatus(final Message message, final IRongCoreCallback.ResultCallback<Boolean> callback);

    public abstract void setMessageSpeechToTextVisible(final int messageId, final boolean isVisible, final IRongCoreCallback.OperationCallback callback);

    public abstract void setNotificationQuietHours(final String startTime, final int spanMinutes, final IRongCoreCallback.OperationCallback callback);

    public abstract void setOfflineMessageDuration(final int duration, IRongCoreCallback.ResultCallback<Long> callback);

    public abstract void setOnReceiveDestructionMessageListener(IRongCoreListener.OnReceiveDestructionMessageListener listener);

    public abstract void setPingTimeOut(int time);

    public abstract boolean setProxy(RCIMProxy proxy);

    public abstract void setPushContentShowStatus(boolean showStatus, IRongCoreCallback.OperationCallback callback);

    public abstract void setPushLanguage(IRongCoreEnum.PushLanguage language, IRongCoreCallback.OperationCallback callback);

    public abstract void setPushLanguageCode(String language, IRongCoreCallback.OperationCallback callback);

    public abstract void setPushNotificationListener(final IRongCoreListener.PushNotificationListener listener);

    public abstract void setPushReceiveStatus(boolean receiveStatus, IRongCoreCallback.OperationCallback callback);

    public abstract void setRLogFileMaxSize(long pSize);

    public abstract void setRLogLevel(int pLevel);

    public abstract void setReadReceiptV4Listener(final IRongCoreListener.ReadReceiptV4Listener listener);

    public abstract void setReconnectKickEnable(final boolean enable);

    public abstract void setSyncConversationReadStatusListener(IRongCoreListener.SyncConversationReadStatusListener listener);

    public abstract void setTagListener(final IRongCoreListener.TagListener listener);

    public abstract void setTranslationLanguage(final String language, final IRongCoreCallback.OperationCallback callback);

    @Deprecated
    public abstract void setUploadCallback(RLogReporter.UploadCallback pCallback);

    public abstract void stopDestructMessage(Message message);

    public abstract void subscribeEvent(SubscribeEventRequest request, IRongCoreCallback.SubscribeEventCallback<List<String>> callback);

    public abstract void supportResumeBrokenTransfer(final String url, final IRongCoreCallback.ResultCallback<Boolean> callback);

    public abstract void switchAppKey(final String appKey);

    public abstract void syncConversationReadStatus(Conversation.ConversationType type, String targetId, long timestamp, final IRongCoreCallback.OperationCallback callback);

    public abstract void transferGroupOwner(final String groupId, final String newOwnerId, final boolean quitGroup, final QuitGroupConfig config, final IRongCoreCallback.OperationCallback callback);

    public abstract void translateMessagesWithParams(final TranslateMessagesParams params, final IRongCoreCallback.OperationCallback callback);

    public abstract void translateTextsWithParams(final TranslateTextsParams params, final IRongCoreCallback.OperationCallback callback);

    public abstract void unSubscribeEvent(SubscribeEventRequest request, IRongCoreCallback.SubscribeEventCallback<List<String>> callback);

    public abstract void updateConversationInfo(final Conversation.ConversationType conversationType, final String targetId, final String title, final String portrait, final IRongCoreCallback.ResultCallback<Boolean> callback);

    public abstract void updateGroupInfo(final GroupInfo groupInfo, final IRongCoreCallback.ExamineOperationCallback callback);

    @Deprecated
    public abstract void updateGroupInfo(final GroupInfo groupInfo, final IRongCoreCallback.OperationCallbackEx<String> callback);

    public abstract void updateMessageExpansion(final Map<String, String> expansion, final String messageUId, final IRongCoreCallback.OperationCallback callback);

    public abstract void updateMyUserProfile(UserProfile profile, IRongCoreCallback.ExamineOperationCallback callback);

    @Deprecated
    public abstract void updateMyUserProfile(UserProfile profile, IRongCoreCallback.UpdateUserProfileCallback callback);

    public abstract void updateMyUserProfileVisibility(UserProfileVisibility visibility, IRongCoreCallback.ResultCallback<Boolean> callback);

    public abstract void updateRcConfiguration(RCConfiguration configuration);

    public abstract void updateTag(final TagInfo tagInfo, final IRongCoreCallback.OperationCallback callback);

    public static RongCoreClient getInstance() {
        return RongCoreClientImpl.getInstanceForInterior();
    }

    public static void init(Context context) {
        init(context, "", true, null);
    }

    public static void init(Context context, String appKey) {
        init(context, appKey, true, null);
    }

    public static void init(Context context, String appKey, boolean enablePush) {
        init(context, appKey, enablePush, null);
    }

    public static void init(Context context, String appKey, boolean enablePush, Boolean isMainProcess) {
        init(context, appKey, new InitOption.Builder().enablePush(enablePush).setMainProcess(isMainProcess).build());
    }

    public static void init(Context context, String appKey, InitOption option) {
        RongCoreClientImpl instanceForInterior = RongCoreClientImpl.getInstanceForInterior();
        if (option == null) {
            option = new InitOption.Builder().build();
        }
        instanceForInterior.initSDK(context, appKey, option);
    }

    public static RongCoreClient connect(final String token, final IRongCoreCallback.ConnectCallback connectCallback) {
        return connect(token, -1, connectCallback);
    }

    public static RongCoreClient connect(final String token, final int timeLimit, final IRongCoreCallback.ConnectCallback connectCallback) {
        return connect(token, timeLimit, null, connectCallback);
    }

    public static RongCoreClient connect(final String token, final int timeLimit, final String userId, final IRongCoreCallback.ConnectCallback connectCallback) {
        return RongCoreClientImpl.connect(ConnectOption.obtain(token, timeLimit, null, userId), connectCallback);
    }

    public static boolean addConnectionStatusListener(final IRongCoreListener.ConnectionStatusListener listener) {
        return RongCoreClientImpl.addConnectionStatusListenerForInterior(listener);
    }

    @Deprecated
    public static void setConnectionStatusListener(final IRongCoreListener.ConnectionStatusListener listener) {
        addConnectionStatusListener(listener);
    }

    public static boolean removeConnectionStatusListener(final IRongCoreListener.ConnectionStatusListener listener) {
        return RongCoreClientImpl.removeConnectionStatusListenerForInterior(listener);
    }

    public static boolean addOnReceiveMessageListener(OnReceiveMessageWrapperListener listener) {
        return RongCoreClientImpl.addOnReceiveMessageListenerForInterior(listener);
    }

    @Deprecated
    public static void setOnReceiveMessageListener(final IRongCoreListener.OnReceiveMessageListener listener) {
        addOnReceiveMessageListener(new OnReceiveMessageWrapperListener() { // from class: io.rong.imlib.RongCoreClient.1
            @Override // io.rong.imlib.listener.OnReceiveMessageWrapperListener
            public void onReceivedMessage(Message message, ReceivedProfile profile) {
                listener.onReceived(message, profile);
            }
        });
    }

    public static boolean removeOnReceiveMessageListener(OnReceiveMessageWrapperListener listener) {
        return RongCoreClientImpl.removeOnReceiveMessageListenerForInterior(listener);
    }

    public static void setServerInfo(final String naviServer, final String fileServer) {
        RongCoreClientImpl.setServerInfoForInterior(naviServer, fileServer);
    }

    public static void setStatisticDomain(String domain) {
        RongCoreClientImpl.setStatisticDomainForInterior(domain);
    }

    @Deprecated
    public static void registerMessageType(final Class<? extends MessageContent> messageContentClass) {
        ArrayList arrayList = new ArrayList();
        arrayList.add(messageContentClass);
        registerMessageType(arrayList);
    }

    public static void registerMessageType(final List<Class<? extends MessageContent>> messageContentClassList) {
        RongCoreClientImpl.getInstanceForInterior().registerMessageTypeForInterior(messageContentClassList);
    }

    public static void setOnRecallMessageListener(final IRongCoreListener.OnRecallMessageListener listener) {
        RongCoreClientImpl.setOnRecallMessageListenerForInterior(listener);
    }

    public static void setTypingStatusListener(final IRongCoreListener.TypingStatusListener listener) {
        TypingMessageManager.getInstance().setTypingMessageStatusListener(listener);
    }

    public static void setReadReceiptListener(final IRongCoreListener.ReadReceiptListener listener) {
        RongCoreClientImpl.getInstanceForInterior().setReadReceiptListenerForInterior(listener);
    }

    public static void setRCLogInfoListener(final IRongCoreListener.RCLogInfoListener listener) {
        RongCoreClientImpl.setRCLogInfoListenerForInterior(listener);
    }
}
