package io.rong.imlib;

import android.os.Binder;
import android.os.IBinder;
import android.os.IInterface;
import android.os.Parcel;
import android.os.Parcelable;
import android.os.RemoteException;
import io.rong.imlib.ConversationStatusListener;
import io.rong.imlib.IBooleanCallback;
import io.rong.imlib.IConnectStringCallback;
import io.rong.imlib.IConnectionStatusListener;
import io.rong.imlib.IConversationListener;
import io.rong.imlib.IDownloadMediaCallback;
import io.rong.imlib.IDownloadMediaFileCallback;
import io.rong.imlib.IDownloadMediaMessageCallback;
import io.rong.imlib.IExamineCallback;
import io.rong.imlib.IFriendEventListener;
import io.rong.imlib.IGetBatchRemoteUltraGroupMessageCallback;
import io.rong.imlib.IGetGroupMessageDeliverCallback;
import io.rong.imlib.IGetMessageReaderCallback;
import io.rong.imlib.IGetMessageReaderV4Callback;
import io.rong.imlib.IGetMessageWithProcessCallback;
import io.rong.imlib.IGetNotificationQuietHoursCallback;
import io.rong.imlib.IGetUltraGroupUnreadMentionedDigestsCallback;
import io.rong.imlib.IGroupCallSignalCallBack;
import io.rong.imlib.IGroupCallSignalListener;
import io.rong.imlib.IGroupEventListener;
import io.rong.imlib.IIntegerCallback;
import io.rong.imlib.ILongCallback;
import io.rong.imlib.IMessageDeliverListener;
import io.rong.imlib.IMessageExpansionListener;
import io.rong.imlib.IMessageModifiedListener;
import io.rong.imlib.IMessageReadReceiptV5Listener;
import io.rong.imlib.IModifyMessageCallback;
import io.rong.imlib.INavigationObserver;
import io.rong.imlib.IOnDatabaseStatusListener;
import io.rong.imlib.IOnSubscribeEventListener;
import io.rong.imlib.IOperationCallback;
import io.rong.imlib.IOperationCallbackEx;
import io.rong.imlib.IPageResultCallback;
import io.rong.imlib.IProgressExResultCallback;
import io.rong.imlib.IProgressResultCallback;
import io.rong.imlib.IRTCHeartbeatListenerEx;
import io.rong.imlib.IRTCRoomEventListener;
import io.rong.imlib.IRTCSignalingCallback;
import io.rong.imlib.IRefreshReferenceMessageCallback;
import io.rong.imlib.IResultCallback;
import io.rong.imlib.IResultCallbackEx;
import io.rong.imlib.IRobotEventListener;
import io.rong.imlib.ISendMediaMessageCallback;
import io.rong.imlib.ISendMessageCallback;
import io.rong.imlib.ISendReadReceiptMessageCallback;
import io.rong.imlib.ISolveServerHostsCallBack;
import io.rong.imlib.ISpeechToTextListener;
import io.rong.imlib.IStreamMessageRequestEventListener;
import io.rong.imlib.IStringCallback;
import io.rong.imlib.ISubscribeEventCallback;
import io.rong.imlib.ITranslateListener;
import io.rong.imlib.IUpdateUserProfileCallback;
import io.rong.imlib.IUploadCallback;
import io.rong.imlib.IUserSettingsListener;
import io.rong.imlib.OnReceiveMessageListener;
import io.rong.imlib.ReceiveUltraGroupEventListener;
import io.rong.imlib.UserProfileSettingListener;
import io.rong.imlib.model.ClearMessageOption;
import io.rong.imlib.model.ConnectOption;
import io.rong.imlib.model.Conversation;
import io.rong.imlib.model.ConversationIdentifier;
import io.rong.imlib.model.ConversationTopOption;
import io.rong.imlib.model.ConversationsContainingRobotsOption;
import io.rong.imlib.model.CustomMessageInfo;
import io.rong.imlib.model.EditedMessageDraft;
import io.rong.imlib.model.GetGroupMembersOption;
import io.rong.imlib.model.GroupInfo;
import io.rong.imlib.model.InitOption;
import io.rong.imlib.model.Message;
import io.rong.imlib.model.MessageIdentifier;
import io.rong.imlib.model.PagingQueryOption;
import io.rong.imlib.model.QuitGroupConfig;
import io.rong.imlib.model.RCIMProxy;
import io.rong.imlib.model.ReadReceiptUsersOption;
import io.rong.imlib.model.RemoteHistoryMsgOption;
import io.rong.imlib.model.SendMessageOption;
import io.rong.imlib.model.SubscribeEventRequest;
import io.rong.imlib.model.TagInfo;
import io.rong.imlib.model.TranslateMessagesParams;
import io.rong.imlib.model.TranslateTextsParams;
import io.rong.imlib.model.TranslationInfo;
import io.rong.imlib.model.UserProfile;
import io.rong.imlib.navigation.SlowTaskConfig;
import io.rong.imlib.params.ConversationBatchDeletionParams;
import io.rong.imlib.params.ConversationListOption;
import io.rong.imlib.params.ConversationTypeFilter;
import io.rong.imlib.params.GetUnreadMentionMeConversationListParams;
import io.rong.imlib.params.RefreshReferenceMessageParams;
import io.rong.imlib.params.SearchMessageParams;
import io.rong.imlib.params.StreamMessageRequestParams;
import java.util.List;
import java.util.Map;

/* loaded from: classes2.dex */
public interface IHandler extends IInterface {
    public static final String DESCRIPTOR = "io.rong.imlib.IHandler";

    public static class Default implements IHandler {
        @Override // io.rong.imlib.IHandler
        public int CancelRTCSignaling(int[] requestId) throws RemoteException {
            return 0;
        }

        @Override // io.rong.imlib.IHandler
        public void MessageReadReceiptV5Listener(IMessageReadReceiptV5Listener listener) throws RemoteException {
        }

        @Override // io.rong.imlib.IHandler
        public void SendRTCHeartbeat(String[] roomId, int timeout) throws RemoteException {
        }

        @Override // io.rong.imlib.IHandler
        public int SendRTCSignaling(String roomId, String signalingName, boolean isQuery, byte[] pbBuffer, int timeout, IRTCSignalingCallback callback) throws RemoteException {
            return 0;
        }

        @Override // io.rong.imlib.IHandler
        public int SetDataBaseLogConfig(int time) throws RemoteException {
            return 0;
        }

        @Override // io.rong.imlib.IHandler
        public void SetRTCHeartbeatListener(IRTCHeartbeatListenerEx listener) throws RemoteException {
        }

        @Override // io.rong.imlib.IHandler
        public void SetRTCRoomEventListener(IRTCRoomEventListener listener) throws RemoteException {
        }

        @Override // io.rong.imlib.IHandler
        public void addConversationsToTag(String tagId, List<ConversationIdentifier> conversationIdentifierList, IOperationCallback callback) throws RemoteException {
        }

        @Override // io.rong.imlib.IHandler
        public void addDatabaseStatusListener(IOnDatabaseStatusListener listener) throws RemoteException {
        }

        @Override // io.rong.imlib.IHandler
        public void addFriend(String userId, int type, String extra, IOperationCallbackEx callback) throws RemoteException {
        }

        @Override // io.rong.imlib.IHandler
        public void addNaviObserver(INavigationObserver observer) throws RemoteException {
        }

        @Override // io.rong.imlib.IHandler
        public void addSubscribeEventListener(IOnSubscribeEventListener listener) throws RemoteException {
        }

        @Override // io.rong.imlib.IHandler
        public void addTag(TagInfo tagInfo, IOperationCallback callback) throws RemoteException {
        }

        @Override // io.rong.imlib.IHandler
        public void addToBlacklist(String userId, IOperationCallback callback) throws RemoteException {
        }

        @Override // android.os.IInterface
        public IBinder asBinder() {
            return null;
        }

        @Override // io.rong.imlib.IHandler
        public void batchDeleteConversations(ConversationBatchDeletionParams params, IOperationCallback callback) throws RemoteException {
        }

        @Override // io.rong.imlib.IHandler
        public boolean batchInsertMessage(List<Message> messages, boolean enableCheck) throws RemoteException {
            return false;
        }

        @Override // io.rong.imlib.IHandler
        public void batchSetConversationTranslateStrategy(List<ConversationIdentifier> identifiers, int strategy, IOperationCallback callback) throws RemoteException {
        }

        @Override // io.rong.imlib.IHandler
        public void cancelAllDownloadMediaMessage(IOperationCallback callback) throws RemoteException {
        }

        @Override // io.rong.imlib.IHandler
        public void cancelDownloadMediaMessage(Message message, IOperationCallback callback) throws RemoteException {
        }

        @Override // io.rong.imlib.IHandler
        public void cancelSDKHeartBeat() throws RemoteException {
        }

        @Override // io.rong.imlib.IHandler
        public void cancelSendMediaMessage(Message message, IOperationCallback callback) throws RemoteException {
        }

        @Override // io.rong.imlib.IHandler
        public void checkFriends(List<String> userIds, int type, IProgressResultCallback callback) throws RemoteException {
        }

        @Override // io.rong.imlib.IHandler
        public void cleanHistoryMessages(Conversation conversation, long recordTime, IOperationCallback callback) throws RemoteException {
        }

        @Override // io.rong.imlib.IHandler
        public void cleanRemoteHistoryMessages(Conversation conversation, long recordTime, IOperationCallback callback) throws RemoteException {
        }

        @Override // io.rong.imlib.IHandler
        public void clearConversations(String channelId, int[] types, IBooleanCallback callback) throws RemoteException {
        }

        @Override // io.rong.imlib.IHandler
        public void clearConversationsByTag(String tagId, boolean deleteMessage, IBooleanCallback callback) throws RemoteException {
        }

        @Override // io.rong.imlib.IHandler
        public void clearEditedMessageDraft(ConversationIdentifier identifier, IOperationCallback callback) throws RemoteException {
        }

        @Override // io.rong.imlib.IHandler
        public void clearMessages(Conversation conversation, IBooleanCallback callback) throws RemoteException {
        }

        @Override // io.rong.imlib.IHandler
        public void clearMessagesByBatch(List<ClearMessageOption> clearMessageOptionList, IBooleanCallback callback) throws RemoteException {
        }

        @Override // io.rong.imlib.IHandler
        public void clearMessagesUnreadStatus(Conversation conversation, IBooleanCallback callback) throws RemoteException {
        }

        @Override // io.rong.imlib.IHandler
        public void clearMessagesUnreadStatusByTag(String tagId, IBooleanCallback callback) throws RemoteException {
        }

        @Override // io.rong.imlib.IHandler
        public void clearRemoteMessagesByBatch(List<ClearMessageOption> clearMessageOptionList, boolean isDeleteLocal, IOperationCallback callback) throws RemoteException {
        }

        @Override // io.rong.imlib.IHandler
        public void clearTextMessageDraft(Conversation conversation, IBooleanCallback callback) throws RemoteException {
        }

        @Override // io.rong.imlib.IHandler
        public void clearUnreadByReceipt(int conversationType, String targetId, String channelId, long timestamp, IBooleanCallback callback) throws RemoteException {
        }

        @Override // io.rong.imlib.IHandler
        public void connect(ConnectOption option, boolean isReconnect, boolean inForeground, int rsn, IConnectStringCallback callback) throws RemoteException {
        }

        @Override // io.rong.imlib.IHandler
        public void createGroup(GroupInfo groupInfo, List<String> inviteeUserIds, IExamineCallback callback) throws RemoteException {
        }

        @Override // io.rong.imlib.IHandler
        public void deleteConversationMessage(int conversationType, String targetId, String channelId, IBooleanCallback callback) throws RemoteException {
        }

        @Override // io.rong.imlib.IHandler
        public void deleteFriendApplication(String userId, int type, IOperationCallback callback) throws RemoteException {
        }

        @Override // io.rong.imlib.IHandler
        public void deleteFriends(List<String> userIds, int type, IOperationCallback callback) throws RemoteException {
        }

        @Override // io.rong.imlib.IHandler
        public boolean deleteMessage(int[] ids) throws RemoteException {
            return false;
        }

        @Override // io.rong.imlib.IHandler
        public void deleteMessages(int conversationType, String targetId, String channelId, Message[] messages, IOperationCallback callback) throws RemoteException {
        }

        @Override // io.rong.imlib.IHandler
        public void deleteRemoteUltraGroupMessages(String targetId, String channelId, long timestamp, IOperationCallback callback) throws RemoteException {
        }

        @Override // io.rong.imlib.IHandler
        public void deleteUltraGroupMessages(String targetId, String channelId, long timestamp, IBooleanCallback callback) throws RemoteException {
        }

        @Override // io.rong.imlib.IHandler
        public void deleteUltraGroupMessagesForAllChannel(String targetId, long timestamp, IBooleanCallback callback) throws RemoteException {
        }

        @Override // io.rong.imlib.IHandler
        public void disconnect(boolean isReceivePush, IOperationCallback callback) throws RemoteException {
        }

        @Override // io.rong.imlib.IHandler
        public void dismissGroup(String groupId, IOperationCallback callback) throws RemoteException {
        }

        @Override // io.rong.imlib.IHandler
        public Map doMethod(String className, String methodKey, Map param) throws RemoteException {
            return null;
        }

        @Override // io.rong.imlib.IHandler
        public void downloadMedia(Conversation conversation, int mediaType, String imageUrl, IDownloadMediaCallback callback) throws RemoteException {
        }

        @Override // io.rong.imlib.IHandler
        public void downloadMediaFile(String uid, String fileUrl, String fileName, String path, IDownloadMediaFileCallback callback) throws RemoteException {
        }

        @Override // io.rong.imlib.IHandler
        public void downloadMediaMessage(Message message, IDownloadMediaMessageCallback callback) throws RemoteException {
        }

        @Override // io.rong.imlib.IHandler
        public void forceReconnect(IConnectStringCallback callback) throws RemoteException {
        }

        @Override // io.rong.imlib.IHandler
        public String getAiAddress() throws RemoteException {
            return null;
        }

        @Override // io.rong.imlib.IHandler
        public void getAllRobots(IProgressResultCallback callback) throws RemoteException {
        }

        @Override // io.rong.imlib.IHandler
        public Map getAppSettings() throws RemoteException {
            return null;
        }

        @Override // io.rong.imlib.IHandler
        public void getBatchLocalMessage(int type, String targetId, String channelId, List<String> messageUIDs, IProgressResultCallback callback) throws RemoteException {
        }

        @Override // io.rong.imlib.IHandler
        public void getBatchRemoteUltraGroupMessages(List<Message> msgList, IGetBatchRemoteUltraGroupMessageCallback callback) throws RemoteException {
        }

        @Override // io.rong.imlib.IHandler
        public void getBlacklist(IStringCallback callback) throws RemoteException {
        }

        @Override // io.rong.imlib.IHandler
        public void getBlacklistStatus(String userId, IIntegerCallback callback) throws RemoteException {
        }

        @Override // io.rong.imlib.IHandler
        public void getBlockedConversationList(int[] types, String channelId, IProgressResultCallback callback) throws RemoteException {
        }

        @Override // io.rong.imlib.IHandler
        public int getCachedReadReceiptVersion() throws RemoteException {
            return 0;
        }

        @Override // io.rong.imlib.IHandler
        public void getContinuousMessages(Conversation conversation, RemoteHistoryMsgOption remoteHistoryMsgOption, IResultCallbackEx callback) throws RemoteException {
        }

        @Override // io.rong.imlib.IHandler
        public void getConversation(int type, String targetId, String channelId, IResultCallback callback) throws RemoteException {
        }

        @Override // io.rong.imlib.IHandler
        public void getConversationChannelNotificationLevel(int type, String targetId, String channelId, ILongCallback callback) throws RemoteException {
        }

        @Override // io.rong.imlib.IHandler
        public void getConversationListByBatch(String channelId, int countPerBatch, IProgressResultCallback callback) throws RemoteException {
        }

        @Override // io.rong.imlib.IHandler
        public void getConversationListByFilters(List<ConversationTypeFilter> filters, ConversationListOption option, IProgressResultCallback callback) throws RemoteException {
        }

        @Override // io.rong.imlib.IHandler
        public void getConversationListByPage(int[] types, long timeStamp, int count, String channelId, boolean topPriority, int countPerBatch, IProgressResultCallback callback) throws RemoteException {
        }

        @Override // io.rong.imlib.IHandler
        public void getConversationListForAllChannel(int conversationType, String targetId, int countPerBatch, IProgressResultCallback callback) throws RemoteException {
        }

        @Override // io.rong.imlib.IHandler
        public void getConversationListOfTypesByBatch(String channelId, int[] types, int countPerBatch, IProgressResultCallback callback) throws RemoteException {
        }

        @Override // io.rong.imlib.IHandler
        public void getConversationListWithAllChannel(int[] types, int countPerBatch, IProgressResultCallback callback) throws RemoteException {
        }

        @Override // io.rong.imlib.IHandler
        public void getConversationListWithAllChannelByPage(int[] types, long ts, int count, int countPerBatch, IProgressResultCallback callback) throws RemoteException {
        }

        @Override // io.rong.imlib.IHandler
        public void getConversationMessageCountByTimeRange(String targetId, int type, long startTime, long endTime, IIntegerCallback callback) throws RemoteException {
        }

        @Override // io.rong.imlib.IHandler
        public void getConversationNotificationLevel(int type, String targetId, ILongCallback callback) throws RemoteException {
        }

        @Override // io.rong.imlib.IHandler
        public void getConversationNotificationStatus(int type, String targetId, String channelId, ILongCallback callback) throws RemoteException {
        }

        @Override // io.rong.imlib.IHandler
        public void getConversationTopStatusInTag(ConversationIdentifier conversationIdentifier, String tagId, IBooleanCallback callback) throws RemoteException {
        }

        @Override // io.rong.imlib.IHandler
        public void getConversationTypeNotificationLevel(int type, ILongCallback callback) throws RemoteException {
        }

        @Override // io.rong.imlib.IHandler
        public void getConversations(List<ConversationIdentifier> conversationIdentifierList, IProgressResultCallback callback) throws RemoteException {
        }

        @Override // io.rong.imlib.IHandler
        public void getConversationsFromTagByPage(String tagId, long ts, int count, IProgressResultCallback callback) throws RemoteException {
        }

        @Override // io.rong.imlib.IHandler
        public void getConversationsIncludingRobots(ConversationsContainingRobotsOption option, IProgressResultCallback callback) throws RemoteException {
        }

        @Override // io.rong.imlib.IHandler
        public String getCurrentUserId() throws RemoteException {
            return null;
        }

        @Override // io.rong.imlib.IHandler
        public long getDeltaTime() throws RemoteException {
            return 0L;
        }

        @Override // io.rong.imlib.IHandler
        public void getDownloadInfo(String tag, IResultCallback callback) throws RemoteException {
        }

        @Override // io.rong.imlib.IHandler
        public void getEditedMessageDraft(ConversationIdentifier identifier, IResultCallback callback) throws RemoteException {
        }

        @Override // io.rong.imlib.IHandler
        public boolean getFileDownloadingStatus(String uid) throws RemoteException {
            return false;
        }

        @Override // io.rong.imlib.IHandler
        public void getFriendAddPermission(IIntegerCallback callback) throws RemoteException {
        }

        @Override // io.rong.imlib.IHandler
        public void getFriendApplications(int[] types, int[] status, PagingQueryOption option, IPageResultCallback callback) throws RemoteException {
        }

        @Override // io.rong.imlib.IHandler
        public void getFriends(int type, IProgressResultCallback callback) throws RemoteException {
        }

        @Override // io.rong.imlib.IHandler
        public void getFriendsInfo(List<String> userIds, IProgressResultCallback callback) throws RemoteException {
        }

        @Override // io.rong.imlib.IHandler
        public int getGIFLimitSize() throws RemoteException {
            return 0;
        }

        @Override // io.rong.imlib.IHandler
        public void getGroupApplications(int[] directionArray, int[] statusArray, PagingQueryOption option, IPageResultCallback callback) throws RemoteException {
        }

        @Override // io.rong.imlib.IHandler
        public void getGroupFollows(String groupId, IProgressResultCallback callback) throws RemoteException {
        }

        @Override // io.rong.imlib.IHandler
        public void getGroupMembers(String groupId, List<String> userIds, IProgressResultCallback callback) throws RemoteException {
        }

        @Override // io.rong.imlib.IHandler
        public void getGroupMembersByRole(String groupId, int role, PagingQueryOption option, IPageResultCallback callback) throws RemoteException {
        }

        @Override // io.rong.imlib.IHandler
        public void getGroupMembersByRoleNew(String groupId, int role, GetGroupMembersOption option, IPageResultCallback callback) throws RemoteException {
        }

        @Override // io.rong.imlib.IHandler
        public void getGroupMessageDeliverList(String groupId, String channelId, String msgUId, IGetGroupMessageDeliverCallback callback) throws RemoteException {
        }

        @Override // io.rong.imlib.IHandler
        public void getGroupsInfo(List<String> groupIds, IProgressResultCallback callback) throws RemoteException {
        }

        @Override // io.rong.imlib.IHandler
        public void getJoinedGroups(List<String> groupIds, IProgressResultCallback callback) throws RemoteException {
        }

        @Override // io.rong.imlib.IHandler
        public void getJoinedGroupsByRole(int role, PagingQueryOption option, IPageResultCallback callback) throws RemoteException {
        }

        @Override // io.rong.imlib.IHandler
        public void getLevelUnreadCount(int[] types, int[] levels, IIntegerCallback callback) throws RemoteException {
        }

        @Override // io.rong.imlib.IHandler
        public void getMatchedMessages(String targetId, int conversationType, String channelId, long timestamp, int before, int after, IProgressResultCallback callback) throws RemoteException {
        }

        @Override // io.rong.imlib.IHandler
        public void getMediaUploadAuthorInfo(String fileName, String url, IResultCallback callback) throws RemoteException {
        }

        @Override // io.rong.imlib.IHandler
        public void getMessage(int messageId, IResultCallback callback) throws RemoteException {
        }

        @Override // io.rong.imlib.IHandler
        public Message getMessageByUid(String uid) throws RemoteException {
            return null;
        }

        @Override // io.rong.imlib.IHandler
        public void getMessageCount(int type, String targetId, String channelId, IIntegerCallback callback) throws RemoteException {
        }

        @Override // io.rong.imlib.IHandler
        public long getMessageDeliverTime(String msgUId) throws RemoteException {
            return 0L;
        }

        @Override // io.rong.imlib.IHandler
        public void getMessageReadReceipt(String targetId, String channelId, String msgUId, IGetMessageReaderV4Callback callback) throws RemoteException {
        }

        @Override // io.rong.imlib.IHandler
        public void getMessageReadReceiptInfoV5(ConversationIdentifier identifier, List<String> messageUIds, IProgressResultCallback callback) throws RemoteException {
        }

        @Override // io.rong.imlib.IHandler
        public void getMessageReadReceiptInfoV5ByIdentifier(List<MessageIdentifier> identifiers, IProgressResultCallback callback) throws RemoteException {
        }

        @Override // io.rong.imlib.IHandler
        public void getMessageReadUserList(String groupId, String channelId, String msgUId, IGetMessageReaderCallback callback) throws RemoteException {
        }

        @Override // io.rong.imlib.IHandler
        public void getMessages(Conversation conversation, long timestamp, int count, boolean flag, IGetMessageWithProcessCallback callback) throws RemoteException {
        }

        @Override // io.rong.imlib.IHandler
        public void getMessagesReadReceiptByUsersV5(ConversationIdentifier identifier, String messageUId, List<String> userIds, IResultCallback callback) throws RemoteException {
        }

        @Override // io.rong.imlib.IHandler
        public void getMessagesReadReceiptUsersByPageV5(ConversationIdentifier identifier, String messageUId, ReadReceiptUsersOption option, IResultCallback callback) throws RemoteException {
        }

        @Override // io.rong.imlib.IHandler
        public String getMinioOSSAddr() throws RemoteException {
            return null;
        }

        @Override // io.rong.imlib.IHandler
        public void getMyUserProfile(IResultCallback callback) throws RemoteException {
        }

        @Override // io.rong.imlib.IHandler
        public void getMyUserProfileVisibility(IIntegerCallback callback) throws RemoteException {
        }

        @Override // io.rong.imlib.IHandler
        public String getNavPreferenceValue(String navPreferenceKey) throws RemoteException {
            return null;
        }

        @Override // io.rong.imlib.IHandler
        public void getNewestMessages(Conversation conversation, int count, IProgressResultCallback callback) throws RemoteException {
        }

        @Override // io.rong.imlib.IHandler
        public void getNotificationQuietHours(IGetNotificationQuietHoursCallback callback) throws RemoteException {
        }

        @Override // io.rong.imlib.IHandler
        public void getOfflineMessageDuration(IStringCallback callback) throws RemoteException {
        }

        @Override // io.rong.imlib.IHandler
        public void getOlderMessages(Conversation conversation, long flagId, int count, IProgressResultCallback callback) throws RemoteException {
        }

        @Override // io.rong.imlib.IHandler
        public void getOlderMessagesByObjectName(Conversation conversation, String objectName, long flagId, int count, boolean flag, IProgressResultCallback callback) throws RemoteException {
        }

        @Override // io.rong.imlib.IHandler
        public void getOlderMessagesByObjectNames(Conversation conversation, List<String> objectNames, long timestamp, int count, boolean flag, IProgressResultCallback callback) throws RemoteException {
        }

        @Override // io.rong.imlib.IHandler
        public void getOlderMessagesByObjectNamesSync(Conversation conversation, List<String> objectNames, long timestamp, int count, boolean flag, IProgressResultCallback callback) throws RemoteException {
        }

        @Override // io.rong.imlib.IHandler
        public void getPrivateMessageDeliverTime(String channelId, String uid, ILongCallback callback) throws RemoteException {
        }

        @Override // io.rong.imlib.IHandler
        public void getPushSetting(int key, IStringCallback callback) throws RemoteException {
        }

        @Override // io.rong.imlib.IHandler
        public void getRemoteConversations(IOperationCallback callback) throws RemoteException {
        }

        @Override // io.rong.imlib.IHandler
        public void getRemoteHistoryMessages(Conversation conversation, long dataTime, int count, IResultCallbackEx callback) throws RemoteException {
        }

        @Override // io.rong.imlib.IHandler
        public void getRemoteHistoryMessagesOption(Conversation conversation, RemoteHistoryMsgOption remoteHistoryMsgOption, IResultCallbackEx callback) throws RemoteException {
        }

        @Override // io.rong.imlib.IHandler
        public void getRobotById(String robotId, IResultCallback callback) throws RemoteException {
        }

        @Override // io.rong.imlib.IHandler
        public long getSendTimeByMessageId(int messageId) throws RemoteException {
            return 0L;
        }

        @Override // io.rong.imlib.IHandler
        public SlowTaskConfig getSlowTaskConfig() throws RemoteException {
            return null;
        }

        @Override // io.rong.imlib.IHandler
        public void getSubscribeStatusByUserIds(SubscribeEventRequest request, IProgressResultCallback callback) throws RemoteException {
        }

        @Override // io.rong.imlib.IHandler
        public void getSubscribeUserList(SubscribeEventRequest request, int pageCount, int index, IProgressResultCallback callback) throws RemoteException {
        }

        @Override // io.rong.imlib.IHandler
        public void getSubscribeUsersOnlineStatus(List<String> userIds, IProgressResultCallback callback) throws RemoteException {
        }

        @Override // io.rong.imlib.IHandler
        public void getTags(IProgressResultCallback callback) throws RemoteException {
        }

        @Override // io.rong.imlib.IHandler
        public void getTagsFromConversation(ConversationIdentifier conversationIdentifier, IProgressResultCallback callback) throws RemoteException {
        }

        @Override // io.rong.imlib.IHandler
        public void getTextMessageDraft(Conversation conversation, IStringCallback callback) throws RemoteException {
        }

        @Override // io.rong.imlib.IHandler
        public void getTheFirstUnreadMessage(int conversationType, String targetId, String channelId, IResultCallback callback) throws RemoteException {
        }

        @Override // io.rong.imlib.IHandler
        public void getTopConversationList(int[] types, String channelId, int countPerBatch, IProgressResultCallback callback) throws RemoteException {
        }

        @Override // io.rong.imlib.IHandler
        public void getTopStatus(String targetId, int conversationType, String channelId, IBooleanCallback callback) throws RemoteException {
        }

        @Override // io.rong.imlib.IHandler
        public void getTotalUnreadCount(String channelId, boolean containBlocked, IIntegerCallback callback) throws RemoteException {
        }

        @Override // io.rong.imlib.IHandler
        public TranslationInfo getTranslationInfo(int messageId, String language) throws RemoteException {
            return null;
        }

        @Override // io.rong.imlib.IHandler
        public void getUltraGroupAllUnreadCount(IIntegerCallback callback) throws RemoteException {
        }

        @Override // io.rong.imlib.IHandler
        public void getUltraGroupAllUnreadMentionedCount(IIntegerCallback callback) throws RemoteException {
        }

        @Override // io.rong.imlib.IHandler
        public void getUltraGroupChannelList(String targetId, int channelType, int countPerBatch, IProgressResultCallback callback) throws RemoteException {
        }

        @Override // io.rong.imlib.IHandler
        public void getUltraGroupConversationChannelDefaultNotificationLevel(String targetId, String channelId, ILongCallback callback) throws RemoteException {
        }

        @Override // io.rong.imlib.IHandler
        public void getUltraGroupConversationDefaultNotificationLevel(String targetId, ILongCallback callback) throws RemoteException {
        }

        @Override // io.rong.imlib.IHandler
        public void getUltraGroupConversationListByBatch(int countPerBatch, IProgressResultCallback callback) throws RemoteException {
        }

        @Override // io.rong.imlib.IHandler
        public void getUltraGroupConversationUnreadInfoList(String[] targetIds, int countPerBatch, IProgressResultCallback callback) throws RemoteException {
        }

        @Override // io.rong.imlib.IHandler
        public void getUltraGroupMentionCount(String targetId, IIntegerCallback callback) throws RemoteException {
        }

        @Override // io.rong.imlib.IHandler
        public void getUltraGroupMessageCountByTimeRange(String targetId, String[] channelIdList, long startTime, long endTime, IIntegerCallback callback) throws RemoteException {
        }

        @Override // io.rong.imlib.IHandler
        public void getUltraGroupUnreadCount(String targetId, IIntegerCallback callback) throws RemoteException {
        }

        @Override // io.rong.imlib.IHandler
        public void getUltraGroupUnreadCountByLevels(String targetId, int[] levels, IIntegerCallback callback) throws RemoteException {
        }

        @Override // io.rong.imlib.IHandler
        public void getUltraGroupUnreadMentionedCount(String targetId, int[] levels, IIntegerCallback callback) throws RemoteException {
        }

        @Override // io.rong.imlib.IHandler
        public void getUltraGroupUnreadMentionedDigests(String targetId, String channelId, long sendTime, int count, IGetUltraGroupUnreadMentionedDigestsCallback callback) throws RemoteException {
        }

        @Override // io.rong.imlib.IHandler
        public void getUnreadConversationListOfTypesByBatch(int[] types, int countPerBatch, IProgressResultCallback callback) throws RemoteException {
        }

        @Override // io.rong.imlib.IHandler
        public void getUnreadCount(String channelId, int[] types, IIntegerCallback callback) throws RemoteException {
        }

        @Override // io.rong.imlib.IHandler
        public void getUnreadCountByConversation(Conversation[] conversations, IIntegerCallback callback) throws RemoteException {
        }

        @Override // io.rong.imlib.IHandler
        public void getUnreadCountById(int type, String targetId, String channelId, IIntegerCallback callback) throws RemoteException {
        }

        @Override // io.rong.imlib.IHandler
        public void getUnreadCountByObjectName(String targetId, int conversationType, String[] objectNames, String channelId, IIntegerCallback callback) throws RemoteException {
        }

        @Override // io.rong.imlib.IHandler
        public void getUnreadCountByTag(String tagId, boolean containBlocked, IIntegerCallback callback) throws RemoteException {
        }

        @Override // io.rong.imlib.IHandler
        public void getUnreadCountWithDND(String channelId, int[] types, boolean withDND, IIntegerCallback callback) throws RemoteException {
        }

        @Override // io.rong.imlib.IHandler
        public void getUnreadMentionMeConversationList(GetUnreadMentionMeConversationListParams params, IProgressResultCallback callback) throws RemoteException {
        }

        @Override // io.rong.imlib.IHandler
        public void getUnreadMentionedCount(int[] types, int[] levels, IIntegerCallback callback) throws RemoteException {
        }

        @Override // io.rong.imlib.IHandler
        public void getUnreadMentionedMessages(int conversationType, String targetId, String channelId, int count, boolean desc, int countPerBatch, IProgressResultCallback callback) throws RemoteException {
        }

        @Override // io.rong.imlib.IHandler
        public void getUntaggedConversationListByPage(long timestamp, int count, boolean topPriority, IProgressResultCallback callback) throws RemoteException {
        }

        @Override // io.rong.imlib.IHandler
        public void getUserProfiles(List<String> userIdList, IProgressResultCallback callback) throws RemoteException {
        }

        @Override // io.rong.imlib.IHandler
        public void getVendorToken(IStringCallback callback) throws RemoteException {
        }

        @Override // io.rong.imlib.IHandler
        public int getVideoLimitTime() throws RemoteException {
            return 0;
        }

        @Override // io.rong.imlib.IHandler
        public String getVoIPCallInfo() throws RemoteException {
            return null;
        }

        @Override // io.rong.imlib.IHandler
        public void getVoIPKey(int engineType, String channelName, String extra, IStringCallback callback) throws RemoteException {
        }

        @Override // io.rong.imlib.IHandler
        public void handleFriendApplication(String userId, String reason, boolean isAccept, IOperationCallback callback) throws RemoteException {
        }

        @Override // io.rong.imlib.IHandler
        public void handleGroupInvite(String groupId, String inviterUserId, String joinId, String reason, boolean isAgree, boolean isAdmin, IOperationCallbackEx callback) throws RemoteException {
        }

        @Override // io.rong.imlib.IHandler
        public void initAppendixModule() throws RemoteException {
        }

        @Override // io.rong.imlib.IHandler
        public void initHttpDns() throws RemoteException {
        }

        @Override // io.rong.imlib.IHandler
        public void initIPCEnviroment(ConnectOption option, int status) throws RemoteException {
        }

        @Override // io.rong.imlib.IHandler
        public Message insertSettingMessage(Message message) throws RemoteException {
            return null;
        }

        @Override // io.rong.imlib.IHandler
        public void inviteUsersToGroup(String groupId, List<String> userIds, IOperationCallbackEx callback) throws RemoteException {
        }

        @Override // io.rong.imlib.IHandler
        public boolean isDnsEnabled() throws RemoteException {
            return false;
        }

        @Override // io.rong.imlib.IHandler
        public boolean isGROpened() throws RemoteException {
            return false;
        }

        @Override // io.rong.imlib.IHandler
        public boolean isGzipEnabled() throws RemoteException {
            return false;
        }

        @Override // io.rong.imlib.IHandler
        public boolean isOpenSessionConversation() throws RemoteException {
            return false;
        }

        @Override // io.rong.imlib.IHandler
        public boolean isSubscribeEnabled(int subscribeType) throws RemoteException {
            return false;
        }

        @Override // io.rong.imlib.IHandler
        public boolean isSupportTranslation() throws RemoteException {
            return false;
        }

        @Override // io.rong.imlib.IHandler
        public boolean isUserProfileEnabled() throws RemoteException {
            return false;
        }

        @Override // io.rong.imlib.IHandler
        public void joinGroup(String groupId, IOperationCallbackEx callback) throws RemoteException {
        }

        @Override // io.rong.imlib.IHandler
        public void kickGroupMembers(String groupId, List<String> userIds, QuitGroupConfig config, IOperationCallback callback) throws RemoteException {
        }

        @Override // io.rong.imlib.IHandler
        public void modifyMessage(String uid, byte[] messageContent, List<String> searchableWord, String objName, IModifyMessageCallback callback) throws RemoteException {
        }

        @Override // io.rong.imlib.IHandler
        public void modifyUltraGroupMessage(String uid, byte[] messageContent, List<String> searchableWord, IOperationCallback callback) throws RemoteException {
        }

        @Override // io.rong.imlib.IHandler
        public void notifyAppBackgroundChanged(boolean isInBackground) throws RemoteException {
        }

        @Override // io.rong.imlib.IHandler
        public void notifyAppNetworkChanged() throws RemoteException {
        }

        @Override // io.rong.imlib.IHandler
        public void pauseTransferMediaFile(String tag, IOperationCallback callback) throws RemoteException {
        }

        @Override // io.rong.imlib.IHandler
        public void pauseTransferMediaMessage(Message message, IOperationCallback callback) throws RemoteException {
        }

        @Override // io.rong.imlib.IHandler
        public void quitGroup(String groupId, QuitGroupConfig config, IOperationCallback callback) throws RemoteException {
        }

        @Override // io.rong.imlib.IHandler
        public void recallMessage(String objectName, byte[] content, String pushContent, Message message, boolean disablePush, IOperationCallback callback) throws RemoteException {
        }

        @Override // io.rong.imlib.IHandler
        public void refreshReferenceMessageWithParams(RefreshReferenceMessageParams params, IRefreshReferenceMessageCallback listener) throws RemoteException {
        }

        @Override // io.rong.imlib.IHandler
        public void registerCmdMsgType(String objName) throws RemoteException {
        }

        @Override // io.rong.imlib.IHandler
        public void registerCmdMsgTypes(List<String> objNameList) throws RemoteException {
        }

        @Override // io.rong.imlib.IHandler
        public void registerDeleteMessageType(List<String> objNames) throws RemoteException {
        }

        @Override // io.rong.imlib.IHandler
        public void registerMessageType(String className) throws RemoteException {
        }

        @Override // io.rong.imlib.IHandler
        public void registerMessageTypeByCustomMessageInfos(List<CustomMessageInfo> list) throws RemoteException {
        }

        @Override // io.rong.imlib.IHandler
        public void registerMessageTypes(List<String> classNameList) throws RemoteException {
        }

        @Override // io.rong.imlib.IHandler
        public void registerModule(Map map) throws RemoteException {
        }

        @Override // io.rong.imlib.IHandler
        public void removeConversation(int type, String targetId, String channelId, IBooleanCallback callback) throws RemoteException {
        }

        @Override // io.rong.imlib.IHandler
        public void removeConversations(List<ConversationIdentifier> conversationIdentifierList, IBooleanCallback callback) throws RemoteException {
        }

        @Override // io.rong.imlib.IHandler
        public void removeConversationsFromTag(String tagId, List<ConversationIdentifier> conversationIdentifierList, IOperationCallback callback) throws RemoteException {
        }

        @Override // io.rong.imlib.IHandler
        public void removeDatabaseStatusListener(IOnDatabaseStatusListener listener) throws RemoteException {
        }

        @Override // io.rong.imlib.IHandler
        public void removeFromBlacklist(String userId, IOperationCallback callback) throws RemoteException {
        }

        @Override // io.rong.imlib.IHandler
        public void removeMessageExpansion(List<String> keyArray, String messageUId, IOperationCallback callback) throws RemoteException {
        }

        @Override // io.rong.imlib.IHandler
        public void removeNotificationQuietHours(IOperationCallback callback) throws RemoteException {
        }

        @Override // io.rong.imlib.IHandler
        public void removeRemoteConversation(ConversationIdentifier conversationIdentifier, IOperationCallback callback) throws RemoteException {
        }

        @Override // io.rong.imlib.IHandler
        public void removeRemoteConversations(List<ConversationIdentifier> conversationIdentifierList, IOperationCallback callback) throws RemoteException {
        }

        @Override // io.rong.imlib.IHandler
        public void removeTag(String tagId, IOperationCallback callback) throws RemoteException {
        }

        @Override // io.rong.imlib.IHandler
        public void removeTagsFromConversation(ConversationIdentifier conversationIdentifier, List<String> tagIds, IOperationCallback callback) throws RemoteException {
        }

        @Override // io.rong.imlib.IHandler
        public void removeUltraMessageExpansion(List<String> keyArray, String messageUId, IOperationCallback callback) throws RemoteException {
        }

        @Override // io.rong.imlib.IHandler
        public void requestNav(String appKey, String token, boolean notify, int reason) throws RemoteException {
        }

        @Override // io.rong.imlib.IHandler
        public void requestSpeechToTextForMessage(String messageUId, IOperationCallback callback) throws RemoteException {
        }

        @Override // io.rong.imlib.IHandler
        public void requestStreamMessageContent(StreamMessageRequestParams params, IOperationCallback callback) throws RemoteException {
        }

        @Override // io.rong.imlib.IHandler
        public void saveEditedMessageDraft(EditedMessageDraft draft, ConversationIdentifier identifier, IOperationCallback callback) throws RemoteException {
        }

        @Override // io.rong.imlib.IHandler
        public void saveMessageTranslation(int message, String content, String targetLanguage) throws RemoteException {
        }

        @Override // io.rong.imlib.IHandler
        public void saveTextMessageDraft(Conversation conversation, String content, IBooleanCallback callback) throws RemoteException {
        }

        @Override // io.rong.imlib.IHandler
        public void searchConversationForAllChannel(String keyword, int[] types, String[] objName, IProgressResultCallback callback) throws RemoteException {
        }

        @Override // io.rong.imlib.IHandler
        public void searchConversations(String keyword, int[] conversationTypes, String[] objName, String channelId, IProgressResultCallback callback) throws RemoteException {
        }

        @Override // io.rong.imlib.IHandler
        public void searchFriendsInfo(String name, IProgressResultCallback callback) throws RemoteException {
        }

        @Override // io.rong.imlib.IHandler
        public void searchGroupMembers(String groupId, String nickname, PagingQueryOption option, IPageResultCallback callback) throws RemoteException {
        }

        @Override // io.rong.imlib.IHandler
        public void searchJoinedGroups(String groupName, PagingQueryOption option, IPageResultCallback callback) throws RemoteException {
        }

        @Override // io.rong.imlib.IHandler
        public void searchMessageByTimestampForAllChannel(String targetId, int categoryId, String keyword, long startTime, long endTime, int offset, int limit, IProgressResultCallback callback) throws RemoteException {
        }

        @Override // io.rong.imlib.IHandler
        public void searchMessageForAllChannel(String targetId, int categoryId, String keyword, int count, long timestamp, IProgressResultCallback callback) throws RemoteException {
        }

        @Override // io.rong.imlib.IHandler
        public void searchMessages(String targetId, int conversationType, String channelId, String keyword, int count, long timestamp, IProgressResultCallback callback) throws RemoteException {
        }

        @Override // io.rong.imlib.IHandler
        public List<Message> searchMessagesByContent(String targetId, int conversationType, String channelId, String keyword, String[] objectNameList, int limit, long startTime) throws RemoteException {
            return null;
        }

        @Override // io.rong.imlib.IHandler
        public void searchMessagesByTimestamp(String targetId, int conversationType, String channelId, String keyword, long startTime, long endTime, int offset, int limit, IProgressResultCallback callback) throws RemoteException {
        }

        @Override // io.rong.imlib.IHandler
        public void searchMessagesByUser(String targetId, int conversationType, String channelId, String userId, int count, long timestamp, IProgressResultCallback callback) throws RemoteException {
        }

        @Override // io.rong.imlib.IHandler
        public void searchMessagesByUserForAllChannel(String targetId, int conversationType, String userId, int limit, long timestamp, IProgressResultCallback callback) throws RemoteException {
        }

        @Override // io.rong.imlib.IHandler
        public void searchMessagesByUserForChannels(String targetId, int conversationType, String[] channelIds, String userId, int limit, long timestamp, IProgressResultCallback callback) throws RemoteException {
        }

        @Override // io.rong.imlib.IHandler
        public void searchMessagesForChannels(String targetId, int conversationType, String[] channelIds, String keyword, int limit, long timestamp, IProgressResultCallback callback) throws RemoteException {
        }

        @Override // io.rong.imlib.IHandler
        public void searchMessagesWithParams(SearchMessageParams params, IProgressExResultCallback callback) throws RemoteException {
        }

        @Override // io.rong.imlib.IHandler
        public void searchUserProfileByUniqueId(String uniqueId, IResultCallback callback) throws RemoteException {
        }

        @Override // io.rong.imlib.IHandler
        public void sendDirectionalMediaMessage(Message message, String[] userIds, String pushContent, String pushData, ISendMediaMessageCallback callback) throws RemoteException {
        }

        @Override // io.rong.imlib.IHandler
        public void sendDirectionalMessage(Message message, String pushContent, String pushData, String[] userIds, ISendMessageCallback callback) throws RemoteException {
        }

        @Override // io.rong.imlib.IHandler
        public void sendDirectionalMessageOption(Message message, String pushContent, String pushData, String[] userIds, SendMessageOption option, ISendMessageCallback callback) throws RemoteException {
        }

        @Override // io.rong.imlib.IHandler
        public void sendGroupCallSignalInfo(String targetId, String key, String signalInfo, IGroupCallSignalCallBack callback) throws RemoteException {
        }

        @Override // io.rong.imlib.IHandler
        public void sendMediaMessage(Message message, String pushContent, String pushData, ISendMediaMessageCallback callback) throws RemoteException {
        }

        @Override // io.rong.imlib.IHandler
        public void sendMediaMessageOption(Message message, String pushContent, String pushData, SendMessageOption option, ISendMediaMessageCallback callback) throws RemoteException {
        }

        @Override // io.rong.imlib.IHandler
        public void sendMessageOption(Message message, String pushContent, String pushData, SendMessageOption option, ISendMessageCallback callback) throws RemoteException {
        }

        @Override // io.rong.imlib.IHandler
        public void sendPing() throws RemoteException {
        }

        @Override // io.rong.imlib.IHandler
        public void sendRTCDirectionalMessage(Message message, String pushContent, String pushData, String[] userIds, SendMessageOption option, boolean isFilterBlackList, ISendMessageCallback callback) throws RemoteException {
        }

        @Override // io.rong.imlib.IHandler
        public void sendReadReceiptMessage(String groupId, String channelId, String[] msgUId, ISendReadReceiptMessageCallback callback) throws RemoteException {
        }

        @Override // io.rong.imlib.IHandler
        public void sendReadReceiptMessageV4(int conversationType, String targetId, String channelId, String startMsgUid, String endMsgUid, ISendReadReceiptMessageCallback callback) throws RemoteException {
        }

        @Override // io.rong.imlib.IHandler
        public void sendReadReceiptResponseV5(ConversationIdentifier identifier, List<String> messageUIds, IOperationCallback callback) throws RemoteException {
        }

        @Override // io.rong.imlib.IHandler
        public void sendUltraGroupTypingStatus(String targetId, String channelId, int operateType, IOperationCallback callback) throws RemoteException {
        }

        @Override // io.rong.imlib.IHandler
        public void setCheckDuplicateMessage(boolean enableCheck) throws RemoteException {
        }

        @Override // io.rong.imlib.IHandler
        public void setConnectionStatusListener(IConnectionStatusListener callback) throws RemoteException {
        }

        @Override // io.rong.imlib.IHandler
        public void setConversationListener(IConversationListener listener) throws RemoteException {
        }

        @Override // io.rong.imlib.IHandler
        public void setConversationNotificationLevel(int type, String targetId, int level, IOperationCallback callback) throws RemoteException {
        }

        @Override // io.rong.imlib.IHandler
        public void setConversationNotificationStatus(int type, String targetId, String channelId, int level, IOperationCallback callback) throws RemoteException {
        }

        @Override // io.rong.imlib.IHandler
        public void setConversationStatusListener(ConversationStatusListener listener) throws RemoteException {
        }

        @Override // io.rong.imlib.IHandler
        public void setConversationToTopInTag(String tagId, ConversationIdentifier conversationIdentifier, boolean isTop, IOperationCallback callback) throws RemoteException {
        }

        @Override // io.rong.imlib.IHandler
        public void setConversationTopStatus(int type, String targetId, String channelId, boolean isTop, boolean needCreate, boolean needUpdateTime, IBooleanCallback callback) throws RemoteException {
        }

        @Override // io.rong.imlib.IHandler
        public void setConversationTypeNotificationLevel(int type, int level, IOperationCallback callback) throws RemoteException {
        }

        @Override // io.rong.imlib.IHandler
        public void setConversationsNotificationLevel(List<ConversationIdentifier> conversationIdentifierList, int level, IOperationCallback callback) throws RemoteException {
        }

        @Override // io.rong.imlib.IHandler
        public void setConversationsToTop(List<ConversationIdentifier> conversationIdentifierList, boolean isTop, ConversationTopOption option, IBooleanCallback callback) throws RemoteException {
        }

        @Override // io.rong.imlib.IHandler
        public void setConversationsTopStatus(List<ConversationIdentifier> conversationIdentifierList, boolean isTop, boolean needCreate, IBooleanCallback callback) throws RemoteException {
        }

        @Override // io.rong.imlib.IHandler
        public void setFriendAddPermission(int permission, IOperationCallback callback) throws RemoteException {
        }

        @Override // io.rong.imlib.IHandler
        public void setFriendEventListener(IFriendEventListener listener) throws RemoteException {
        }

        @Override // io.rong.imlib.IHandler
        public void setFriendInfo(String userId, String remark, Map extFields, IExamineCallback callback) throws RemoteException {
        }

        @Override // io.rong.imlib.IHandler
        public void setGroupCallSignalListener(IGroupCallSignalListener listener) throws RemoteException {
        }

        @Override // io.rong.imlib.IHandler
        public void setGroupEventListener(IGroupEventListener listener) throws RemoteException {
        }

        @Override // io.rong.imlib.IHandler
        public void setGroupMemberInfo(String groupId, String userId, String nickname, String extra, IExamineCallback callback) throws RemoteException {
        }

        @Override // io.rong.imlib.IHandler
        public void setGroupRemark(String groupId, String remark, IOperationCallback callback) throws RemoteException {
        }

        @Override // io.rong.imlib.IHandler
        public void setIMProxy(RCIMProxy proxy) throws RemoteException {
        }

        @Override // io.rong.imlib.IHandler
        public void setInitOption(InitOption initOption) throws RemoteException {
        }

        @Override // io.rong.imlib.IHandler
        public void setLogListener(IStringCallback listener) throws RemoteException {
        }

        @Override // io.rong.imlib.IHandler
        public boolean setMessageContent(int messageId, byte[] messageContent, String objectName, String searchWord) throws RemoteException {
            return false;
        }

        @Override // io.rong.imlib.IHandler
        public void setMessageDeliverListener(IMessageDeliverListener listener) throws RemoteException {
        }

        @Override // io.rong.imlib.IHandler
        public void setMessageExpansionListener(IMessageExpansionListener listener) throws RemoteException {
        }

        @Override // io.rong.imlib.IHandler
        public void setMessageExtra(int messageId, String values, IBooleanCallback callback) throws RemoteException {
        }

        @Override // io.rong.imlib.IHandler
        public void setMessageModifiedListener(IMessageModifiedListener listener) throws RemoteException {
        }

        @Override // io.rong.imlib.IHandler
        public void setMessageReadTime(long messageId, long timestamp, IBooleanCallback callback) throws RemoteException {
        }

        @Override // io.rong.imlib.IHandler
        public boolean setMessageReceivedStatus(int messageId, int status) throws RemoteException {
            return false;
        }

        @Override // io.rong.imlib.IHandler
        public void setMessageSentStatus(int messageId, int status, IBooleanCallback callback) throws RemoteException {
        }

        @Override // io.rong.imlib.IHandler
        public void setMessageSpeechToTextVisible(int messageId, boolean isVisible, IOperationCallback callback) throws RemoteException {
        }

        @Override // io.rong.imlib.IHandler
        public void setNotificationQuietHours(String startTime, int spanMinute, String timeZone, int level, IOperationCallback callback) throws RemoteException {
        }

        @Override // io.rong.imlib.IHandler
        public void setOfflineMessageDuration(String duration, ILongCallback callback) throws RemoteException {
        }

        @Override // io.rong.imlib.IHandler
        public void setOnReceiveMessageListener(OnReceiveMessageListener callback) throws RemoteException {
        }

        @Override // io.rong.imlib.IHandler
        public void setPushSetting(int key, String value, IOperationCallback callback) throws RemoteException {
        }

        @Override // io.rong.imlib.IHandler
        public void setRLogLevel(int level) throws RemoteException {
        }

        @Override // io.rong.imlib.IHandler
        public void setReadTimestamp(String targetId, String channelId, int categoryId, long timestamp, IOperationCallback callback) throws RemoteException {
        }

        @Override // io.rong.imlib.IHandler
        public void setReconnectKickEnable(boolean enable) throws RemoteException {
        }

        @Override // io.rong.imlib.IHandler
        public void setRobotEventListener(IRobotEventListener listener) throws RemoteException {
        }

        @Override // io.rong.imlib.IHandler
        public void setSpeechToTextListener(ISpeechToTextListener listener) throws RemoteException {
        }

        @Override // io.rong.imlib.IHandler
        public void setStreamMessageRequestEventListener(IStreamMessageRequestEventListener listener) throws RemoteException {
        }

        @Override // io.rong.imlib.IHandler
        public void setTranslateListener(ITranslateListener listener) throws RemoteException {
        }

        @Override // io.rong.imlib.IHandler
        public void setUltraGroupConversationChannelDefaultNotificationLevel(String targetId, String channelId, int level, IOperationCallback callback) throws RemoteException {
        }

        @Override // io.rong.imlib.IHandler
        public void setUltraGroupConversationDefaultNotificationLevel(String targetId, int level, IOperationCallback callback) throws RemoteException {
        }

        @Override // io.rong.imlib.IHandler
        public void setUltraGroupEventListener(ReceiveUltraGroupEventListener listener) throws RemoteException {
        }

        @Override // io.rong.imlib.IHandler
        public void setUserPolicy(boolean enable) throws RemoteException {
        }

        @Override // io.rong.imlib.IHandler
        public void setUserProfileListener(UserProfileSettingListener listener) throws RemoteException {
        }

        @Override // io.rong.imlib.IHandler
        public void setUserSettingsListener(IUserSettingsListener listener) throws RemoteException {
        }

        @Override // io.rong.imlib.IHandler
        public void solveServerHosts(String server, ISolveServerHostsCallBack callback) throws RemoteException {
        }

        @Override // io.rong.imlib.IHandler
        public void subscribeEvent(SubscribeEventRequest request, ISubscribeEventCallback callback) throws RemoteException {
        }

        @Override // io.rong.imlib.IHandler
        public void supportResumeBrokenTransfer(String url, IBooleanCallback callback) throws RemoteException {
        }

        @Override // io.rong.imlib.IHandler
        public void switchAppKey(String appKey, String deviceId) throws RemoteException {
        }

        @Override // io.rong.imlib.IHandler
        public void syncRcConfiguration(RCConfiguration configuration) throws RemoteException {
        }

        @Override // io.rong.imlib.IHandler
        public void syncUltraGroupReadStatus(String targetId, String channelId, long timestamp, IOperationCallback callback) throws RemoteException {
        }

        @Override // io.rong.imlib.IHandler
        public void transferGroupOwner(String groupId, String newOwnerId, boolean quitGroup, QuitGroupConfig config, IOperationCallback callback) throws RemoteException {
        }

        @Override // io.rong.imlib.IHandler
        public void translateMessagesWithParams(TranslateMessagesParams params, IOperationCallback callback) throws RemoteException {
        }

        @Override // io.rong.imlib.IHandler
        public void translateTextsWithParams(TranslateTextsParams params, IOperationCallback callback) throws RemoteException {
        }

        @Override // io.rong.imlib.IHandler
        public void unSubscribeEvent(SubscribeEventRequest request, ISubscribeEventCallback callback) throws RemoteException {
        }

        @Override // io.rong.imlib.IHandler
        public boolean unreadCountDroveByServer() throws RemoteException {
            return false;
        }

        @Override // io.rong.imlib.IHandler
        public void updateConversationInfo(int type, String targetId, String channelId, String title, String portait, IBooleanCallback callback) throws RemoteException {
        }

        @Override // io.rong.imlib.IHandler
        public void updateConversationReadTime(int conversationType, String targetId, String channelId, long readTime, IOperationCallback callback) throws RemoteException {
        }

        @Override // io.rong.imlib.IHandler
        public void updateGroupFollows(String groupId, List<String> userIds, boolean isSetFollows, IOperationCallback callback) throws RemoteException {
        }

        @Override // io.rong.imlib.IHandler
        public void updateGroupInfo(GroupInfo groupInfo, IExamineCallback callback) throws RemoteException {
        }

        @Override // io.rong.imlib.IHandler
        public void updateGroupManagers(String groupId, List<String> managerUserIds, boolean isRemoveManager, IOperationCallback callback) throws RemoteException {
        }

        @Override // io.rong.imlib.IHandler
        public void updateMessageExpansion(Map expansion, String messageUId, IOperationCallback callback) throws RemoteException {
        }

        @Override // io.rong.imlib.IHandler
        public void updateMessageReceiptStatus(String targetId, int categoryId, String channelId, long timestamp, IBooleanCallback callback) throws RemoteException {
        }

        @Override // io.rong.imlib.IHandler
        public void updateMyUserProfile(UserProfile userProfile, IUpdateUserProfileCallback callback) throws RemoteException {
        }

        @Override // io.rong.imlib.IHandler
        public void updateMyUserProfileVisibility(int visibility, IBooleanCallback callback) throws RemoteException {
        }

        @Override // io.rong.imlib.IHandler
        public boolean updateReadReceiptRequestInfo(String msgUId, String info) throws RemoteException {
            return false;
        }

        @Override // io.rong.imlib.IHandler
        public void updateTag(TagInfo tagInfo, IOperationCallback callback) throws RemoteException {
        }

        @Override // io.rong.imlib.IHandler
        public void updateUltraGroupMessageExpansion(Map expansion, String messageUId, IOperationCallback callback) throws RemoteException {
        }

        @Override // io.rong.imlib.IHandler
        public void uploadMedia(Message message, IUploadCallback callback) throws RemoteException {
        }

        @Override // io.rong.imlib.IHandler
        public void uploadSDKVersion(String version, String appVersion) throws RemoteException {
        }

        @Override // io.rong.imlib.IHandler
        public void writeFwLog(int level, int type, String tag, String metaJson, long timestamp, boolean writeDb) throws RemoteException {
        }
    }

    int CancelRTCSignaling(int[] requestId) throws RemoteException;

    void MessageReadReceiptV5Listener(IMessageReadReceiptV5Listener listener) throws RemoteException;

    void SendRTCHeartbeat(String[] roomId, int timeout) throws RemoteException;

    int SendRTCSignaling(String roomId, String signalingName, boolean isQuery, byte[] pbBuffer, int timeout, IRTCSignalingCallback callback) throws RemoteException;

    int SetDataBaseLogConfig(int time) throws RemoteException;

    void SetRTCHeartbeatListener(IRTCHeartbeatListenerEx listener) throws RemoteException;

    void SetRTCRoomEventListener(IRTCRoomEventListener listener) throws RemoteException;

    void addConversationsToTag(String tagId, List<ConversationIdentifier> conversationIdentifierList, IOperationCallback callback) throws RemoteException;

    void addDatabaseStatusListener(IOnDatabaseStatusListener listener) throws RemoteException;

    void addFriend(String userId, int type, String extra, IOperationCallbackEx callback) throws RemoteException;

    void addNaviObserver(INavigationObserver observer) throws RemoteException;

    void addSubscribeEventListener(IOnSubscribeEventListener listener) throws RemoteException;

    void addTag(TagInfo tagInfo, IOperationCallback callback) throws RemoteException;

    void addToBlacklist(String userId, IOperationCallback callback) throws RemoteException;

    void batchDeleteConversations(ConversationBatchDeletionParams params, IOperationCallback callback) throws RemoteException;

    boolean batchInsertMessage(List<Message> messages, boolean enableCheck) throws RemoteException;

    void batchSetConversationTranslateStrategy(List<ConversationIdentifier> identifiers, int strategy, IOperationCallback callback) throws RemoteException;

    void cancelAllDownloadMediaMessage(IOperationCallback callback) throws RemoteException;

    void cancelDownloadMediaMessage(Message message, IOperationCallback callback) throws RemoteException;

    void cancelSDKHeartBeat() throws RemoteException;

    void cancelSendMediaMessage(Message message, IOperationCallback callback) throws RemoteException;

    void checkFriends(List<String> userIds, int type, IProgressResultCallback callback) throws RemoteException;

    void cleanHistoryMessages(Conversation conversation, long recordTime, IOperationCallback callback) throws RemoteException;

    void cleanRemoteHistoryMessages(Conversation conversation, long recordTime, IOperationCallback callback) throws RemoteException;

    void clearConversations(String channelId, int[] types, IBooleanCallback callback) throws RemoteException;

    void clearConversationsByTag(String tagId, boolean deleteMessage, IBooleanCallback callback) throws RemoteException;

    void clearEditedMessageDraft(ConversationIdentifier identifier, IOperationCallback callback) throws RemoteException;

    void clearMessages(Conversation conversation, IBooleanCallback callback) throws RemoteException;

    void clearMessagesByBatch(List<ClearMessageOption> clearMessageOptionList, IBooleanCallback callback) throws RemoteException;

    void clearMessagesUnreadStatus(Conversation conversation, IBooleanCallback callback) throws RemoteException;

    void clearMessagesUnreadStatusByTag(String tagId, IBooleanCallback callback) throws RemoteException;

    void clearRemoteMessagesByBatch(List<ClearMessageOption> clearMessageOptionList, boolean isDeleteLocal, IOperationCallback callback) throws RemoteException;

    void clearTextMessageDraft(Conversation conversation, IBooleanCallback callback) throws RemoteException;

    void clearUnreadByReceipt(int conversationType, String targetId, String channelId, long timestamp, IBooleanCallback callback) throws RemoteException;

    void connect(ConnectOption option, boolean isReconnect, boolean inForeground, int rsn, IConnectStringCallback callback) throws RemoteException;

    void createGroup(GroupInfo groupInfo, List<String> inviteeUserIds, IExamineCallback callback) throws RemoteException;

    void deleteConversationMessage(int conversationType, String targetId, String channelId, IBooleanCallback callback) throws RemoteException;

    void deleteFriendApplication(String userId, int type, IOperationCallback callback) throws RemoteException;

    void deleteFriends(List<String> userIds, int type, IOperationCallback callback) throws RemoteException;

    boolean deleteMessage(int[] ids) throws RemoteException;

    void deleteMessages(int conversationType, String targetId, String channelId, Message[] messages, IOperationCallback callback) throws RemoteException;

    void deleteRemoteUltraGroupMessages(String targetId, String channelId, long timestamp, IOperationCallback callback) throws RemoteException;

    void deleteUltraGroupMessages(String targetId, String channelId, long timestamp, IBooleanCallback callback) throws RemoteException;

    void deleteUltraGroupMessagesForAllChannel(String targetId, long timestamp, IBooleanCallback callback) throws RemoteException;

    void disconnect(boolean isReceivePush, IOperationCallback callback) throws RemoteException;

    void dismissGroup(String groupId, IOperationCallback callback) throws RemoteException;

    Map doMethod(String className, String methodKey, Map param) throws RemoteException;

    void downloadMedia(Conversation conversation, int mediaType, String imageUrl, IDownloadMediaCallback callback) throws RemoteException;

    void downloadMediaFile(String uid, String fileUrl, String fileName, String path, IDownloadMediaFileCallback callback) throws RemoteException;

    void downloadMediaMessage(Message message, IDownloadMediaMessageCallback callback) throws RemoteException;

    void forceReconnect(IConnectStringCallback callback) throws RemoteException;

    String getAiAddress() throws RemoteException;

    void getAllRobots(IProgressResultCallback callback) throws RemoteException;

    Map getAppSettings() throws RemoteException;

    void getBatchLocalMessage(int type, String targetId, String channelId, List<String> messageUIDs, IProgressResultCallback callback) throws RemoteException;

    void getBatchRemoteUltraGroupMessages(List<Message> msgList, IGetBatchRemoteUltraGroupMessageCallback callback) throws RemoteException;

    void getBlacklist(IStringCallback callback) throws RemoteException;

    void getBlacklistStatus(String userId, IIntegerCallback callback) throws RemoteException;

    void getBlockedConversationList(int[] types, String channelId, IProgressResultCallback callback) throws RemoteException;

    int getCachedReadReceiptVersion() throws RemoteException;

    void getContinuousMessages(Conversation conversation, RemoteHistoryMsgOption remoteHistoryMsgOption, IResultCallbackEx callback) throws RemoteException;

    void getConversation(int type, String targetId, String channelId, IResultCallback callback) throws RemoteException;

    void getConversationChannelNotificationLevel(int type, String targetId, String channelId, ILongCallback callback) throws RemoteException;

    void getConversationListByBatch(String channelId, int countPerBatch, IProgressResultCallback callback) throws RemoteException;

    void getConversationListByFilters(List<ConversationTypeFilter> filters, ConversationListOption option, IProgressResultCallback callback) throws RemoteException;

    void getConversationListByPage(int[] types, long timeStamp, int count, String channelId, boolean topPriority, int countPerBatch, IProgressResultCallback callback) throws RemoteException;

    void getConversationListForAllChannel(int conversationType, String targetId, int countPerBatch, IProgressResultCallback callback) throws RemoteException;

    void getConversationListOfTypesByBatch(String channelId, int[] types, int countPerBatch, IProgressResultCallback callback) throws RemoteException;

    void getConversationListWithAllChannel(int[] types, int countPerBatch, IProgressResultCallback callback) throws RemoteException;

    void getConversationListWithAllChannelByPage(int[] types, long ts, int count, int countPerBatch, IProgressResultCallback callback) throws RemoteException;

    void getConversationMessageCountByTimeRange(String targetId, int type, long startTime, long endTime, IIntegerCallback callback) throws RemoteException;

    void getConversationNotificationLevel(int type, String targetId, ILongCallback callback) throws RemoteException;

    void getConversationNotificationStatus(int type, String targetId, String channelId, ILongCallback callback) throws RemoteException;

    void getConversationTopStatusInTag(ConversationIdentifier conversationIdentifier, String tagId, IBooleanCallback callback) throws RemoteException;

    void getConversationTypeNotificationLevel(int type, ILongCallback callback) throws RemoteException;

    void getConversations(List<ConversationIdentifier> conversationIdentifierList, IProgressResultCallback callback) throws RemoteException;

    void getConversationsFromTagByPage(String tagId, long ts, int count, IProgressResultCallback callback) throws RemoteException;

    void getConversationsIncludingRobots(ConversationsContainingRobotsOption option, IProgressResultCallback callback) throws RemoteException;

    String getCurrentUserId() throws RemoteException;

    long getDeltaTime() throws RemoteException;

    void getDownloadInfo(String tag, IResultCallback callback) throws RemoteException;

    void getEditedMessageDraft(ConversationIdentifier identifier, IResultCallback callback) throws RemoteException;

    boolean getFileDownloadingStatus(String uid) throws RemoteException;

    void getFriendAddPermission(IIntegerCallback callback) throws RemoteException;

    void getFriendApplications(int[] types, int[] status, PagingQueryOption option, IPageResultCallback callback) throws RemoteException;

    void getFriends(int type, IProgressResultCallback callback) throws RemoteException;

    void getFriendsInfo(List<String> userIds, IProgressResultCallback callback) throws RemoteException;

    int getGIFLimitSize() throws RemoteException;

    void getGroupApplications(int[] directionArray, int[] statusArray, PagingQueryOption option, IPageResultCallback callback) throws RemoteException;

    void getGroupFollows(String groupId, IProgressResultCallback callback) throws RemoteException;

    void getGroupMembers(String groupId, List<String> userIds, IProgressResultCallback callback) throws RemoteException;

    void getGroupMembersByRole(String groupId, int role, PagingQueryOption option, IPageResultCallback callback) throws RemoteException;

    void getGroupMembersByRoleNew(String groupId, int role, GetGroupMembersOption option, IPageResultCallback callback) throws RemoteException;

    void getGroupMessageDeliverList(String groupId, String channelId, String msgUId, IGetGroupMessageDeliverCallback callback) throws RemoteException;

    void getGroupsInfo(List<String> groupIds, IProgressResultCallback callback) throws RemoteException;

    void getJoinedGroups(List<String> groupIds, IProgressResultCallback callback) throws RemoteException;

    void getJoinedGroupsByRole(int role, PagingQueryOption option, IPageResultCallback callback) throws RemoteException;

    void getLevelUnreadCount(int[] types, int[] levels, IIntegerCallback callback) throws RemoteException;

    void getMatchedMessages(String targetId, int conversationType, String channelId, long timestamp, int before, int after, IProgressResultCallback callback) throws RemoteException;

    void getMediaUploadAuthorInfo(String fileName, String url, IResultCallback callback) throws RemoteException;

    void getMessage(int messageId, IResultCallback callback) throws RemoteException;

    Message getMessageByUid(String uid) throws RemoteException;

    void getMessageCount(int type, String targetId, String channelId, IIntegerCallback callback) throws RemoteException;

    long getMessageDeliverTime(String msgUId) throws RemoteException;

    void getMessageReadReceipt(String targetId, String channelId, String msgUId, IGetMessageReaderV4Callback callback) throws RemoteException;

    void getMessageReadReceiptInfoV5(ConversationIdentifier identifier, List<String> messageUIds, IProgressResultCallback callback) throws RemoteException;

    void getMessageReadReceiptInfoV5ByIdentifier(List<MessageIdentifier> identifiers, IProgressResultCallback callback) throws RemoteException;

    void getMessageReadUserList(String groupId, String channelId, String msgUId, IGetMessageReaderCallback callback) throws RemoteException;

    void getMessages(Conversation conversation, long timestamp, int count, boolean flag, IGetMessageWithProcessCallback callback) throws RemoteException;

    void getMessagesReadReceiptByUsersV5(ConversationIdentifier identifier, String messageUId, List<String> userIds, IResultCallback callback) throws RemoteException;

    void getMessagesReadReceiptUsersByPageV5(ConversationIdentifier identifier, String messageUId, ReadReceiptUsersOption option, IResultCallback callback) throws RemoteException;

    String getMinioOSSAddr() throws RemoteException;

    void getMyUserProfile(IResultCallback callback) throws RemoteException;

    void getMyUserProfileVisibility(IIntegerCallback callback) throws RemoteException;

    String getNavPreferenceValue(String navPreferenceKey) throws RemoteException;

    void getNewestMessages(Conversation conversation, int count, IProgressResultCallback callback) throws RemoteException;

    void getNotificationQuietHours(IGetNotificationQuietHoursCallback callback) throws RemoteException;

    void getOfflineMessageDuration(IStringCallback callback) throws RemoteException;

    void getOlderMessages(Conversation conversation, long flagId, int count, IProgressResultCallback callback) throws RemoteException;

    void getOlderMessagesByObjectName(Conversation conversation, String objectName, long flagId, int count, boolean flag, IProgressResultCallback callback) throws RemoteException;

    void getOlderMessagesByObjectNames(Conversation conversation, List<String> objectNames, long timestamp, int count, boolean flag, IProgressResultCallback callback) throws RemoteException;

    void getOlderMessagesByObjectNamesSync(Conversation conversation, List<String> objectNames, long timestamp, int count, boolean flag, IProgressResultCallback callback) throws RemoteException;

    void getPrivateMessageDeliverTime(String channelId, String uid, ILongCallback callback) throws RemoteException;

    void getPushSetting(int key, IStringCallback callback) throws RemoteException;

    void getRemoteConversations(IOperationCallback callback) throws RemoteException;

    void getRemoteHistoryMessages(Conversation conversation, long dataTime, int count, IResultCallbackEx callback) throws RemoteException;

    void getRemoteHistoryMessagesOption(Conversation conversation, RemoteHistoryMsgOption remoteHistoryMsgOption, IResultCallbackEx callback) throws RemoteException;

    void getRobotById(String robotId, IResultCallback callback) throws RemoteException;

    long getSendTimeByMessageId(int messageId) throws RemoteException;

    SlowTaskConfig getSlowTaskConfig() throws RemoteException;

    void getSubscribeStatusByUserIds(SubscribeEventRequest request, IProgressResultCallback callback) throws RemoteException;

    void getSubscribeUserList(SubscribeEventRequest request, int pageCount, int index, IProgressResultCallback callback) throws RemoteException;

    void getSubscribeUsersOnlineStatus(List<String> userIds, IProgressResultCallback callback) throws RemoteException;

    void getTags(IProgressResultCallback callback) throws RemoteException;

    void getTagsFromConversation(ConversationIdentifier conversationIdentifier, IProgressResultCallback callback) throws RemoteException;

    void getTextMessageDraft(Conversation conversation, IStringCallback callback) throws RemoteException;

    void getTheFirstUnreadMessage(int conversationType, String targetId, String channelId, IResultCallback callback) throws RemoteException;

    void getTopConversationList(int[] types, String channelId, int countPerBatch, IProgressResultCallback callback) throws RemoteException;

    void getTopStatus(String targetId, int conversationType, String channelId, IBooleanCallback callback) throws RemoteException;

    void getTotalUnreadCount(String channelId, boolean containBlocked, IIntegerCallback callback) throws RemoteException;

    TranslationInfo getTranslationInfo(int messageId, String language) throws RemoteException;

    void getUltraGroupAllUnreadCount(IIntegerCallback callback) throws RemoteException;

    void getUltraGroupAllUnreadMentionedCount(IIntegerCallback callback) throws RemoteException;

    void getUltraGroupChannelList(String targetId, int channelType, int countPerBatch, IProgressResultCallback callback) throws RemoteException;

    void getUltraGroupConversationChannelDefaultNotificationLevel(String targetId, String channelId, ILongCallback callback) throws RemoteException;

    void getUltraGroupConversationDefaultNotificationLevel(String targetId, ILongCallback callback) throws RemoteException;

    void getUltraGroupConversationListByBatch(int countPerBatch, IProgressResultCallback callback) throws RemoteException;

    void getUltraGroupConversationUnreadInfoList(String[] targetIds, int countPerBatch, IProgressResultCallback callback) throws RemoteException;

    void getUltraGroupMentionCount(String targetId, IIntegerCallback callback) throws RemoteException;

    void getUltraGroupMessageCountByTimeRange(String targetId, String[] channelIdList, long startTime, long endTime, IIntegerCallback callback) throws RemoteException;

    void getUltraGroupUnreadCount(String targetId, IIntegerCallback callback) throws RemoteException;

    void getUltraGroupUnreadCountByLevels(String targetId, int[] levels, IIntegerCallback callback) throws RemoteException;

    void getUltraGroupUnreadMentionedCount(String targetId, int[] levels, IIntegerCallback callback) throws RemoteException;

    void getUltraGroupUnreadMentionedDigests(String targetId, String channelId, long sendTime, int count, IGetUltraGroupUnreadMentionedDigestsCallback callback) throws RemoteException;

    void getUnreadConversationListOfTypesByBatch(int[] types, int countPerBatch, IProgressResultCallback callback) throws RemoteException;

    void getUnreadCount(String channelId, int[] types, IIntegerCallback callback) throws RemoteException;

    void getUnreadCountByConversation(Conversation[] conversations, IIntegerCallback callback) throws RemoteException;

    void getUnreadCountById(int type, String targetId, String channelId, IIntegerCallback callback) throws RemoteException;

    void getUnreadCountByObjectName(String targetId, int conversationType, String[] objectNames, String channelId, IIntegerCallback callback) throws RemoteException;

    void getUnreadCountByTag(String tagId, boolean containBlocked, IIntegerCallback callback) throws RemoteException;

    void getUnreadCountWithDND(String channelId, int[] types, boolean withDND, IIntegerCallback callback) throws RemoteException;

    void getUnreadMentionMeConversationList(GetUnreadMentionMeConversationListParams params, IProgressResultCallback callback) throws RemoteException;

    void getUnreadMentionedCount(int[] types, int[] levels, IIntegerCallback callback) throws RemoteException;

    void getUnreadMentionedMessages(int conversationType, String targetId, String channelId, int count, boolean desc, int countPerBatch, IProgressResultCallback callback) throws RemoteException;

    void getUntaggedConversationListByPage(long timestamp, int count, boolean topPriority, IProgressResultCallback callback) throws RemoteException;

    void getUserProfiles(List<String> userIdList, IProgressResultCallback callback) throws RemoteException;

    void getVendorToken(IStringCallback callback) throws RemoteException;

    int getVideoLimitTime() throws RemoteException;

    String getVoIPCallInfo() throws RemoteException;

    void getVoIPKey(int engineType, String channelName, String extra, IStringCallback callback) throws RemoteException;

    void handleFriendApplication(String userId, String reason, boolean isAccept, IOperationCallback callback) throws RemoteException;

    void handleGroupInvite(String groupId, String inviterUserId, String joinId, String reason, boolean isAgree, boolean isAdmin, IOperationCallbackEx callback) throws RemoteException;

    void initAppendixModule() throws RemoteException;

    void initHttpDns() throws RemoteException;

    void initIPCEnviroment(ConnectOption option, int status) throws RemoteException;

    Message insertSettingMessage(Message message) throws RemoteException;

    void inviteUsersToGroup(String groupId, List<String> userIds, IOperationCallbackEx callback) throws RemoteException;

    boolean isDnsEnabled() throws RemoteException;

    boolean isGROpened() throws RemoteException;

    boolean isGzipEnabled() throws RemoteException;

    boolean isOpenSessionConversation() throws RemoteException;

    boolean isSubscribeEnabled(int subscribeType) throws RemoteException;

    boolean isSupportTranslation() throws RemoteException;

    boolean isUserProfileEnabled() throws RemoteException;

    void joinGroup(String groupId, IOperationCallbackEx callback) throws RemoteException;

    void kickGroupMembers(String groupId, List<String> userIds, QuitGroupConfig config, IOperationCallback callback) throws RemoteException;

    void modifyMessage(String uid, byte[] messageContent, List<String> searchableWord, String objName, IModifyMessageCallback callback) throws RemoteException;

    void modifyUltraGroupMessage(String uid, byte[] messageContent, List<String> searchableWord, IOperationCallback callback) throws RemoteException;

    void notifyAppBackgroundChanged(boolean isInBackground) throws RemoteException;

    void notifyAppNetworkChanged() throws RemoteException;

    void pauseTransferMediaFile(String tag, IOperationCallback callback) throws RemoteException;

    void pauseTransferMediaMessage(Message message, IOperationCallback callback) throws RemoteException;

    void quitGroup(String groupId, QuitGroupConfig config, IOperationCallback callback) throws RemoteException;

    void recallMessage(String objectName, byte[] content, String pushContent, Message message, boolean disablePush, IOperationCallback callback) throws RemoteException;

    void refreshReferenceMessageWithParams(RefreshReferenceMessageParams params, IRefreshReferenceMessageCallback listener) throws RemoteException;

    void registerCmdMsgType(String objName) throws RemoteException;

    void registerCmdMsgTypes(List<String> objNameList) throws RemoteException;

    void registerDeleteMessageType(List<String> objNames) throws RemoteException;

    void registerMessageType(String className) throws RemoteException;

    void registerMessageTypeByCustomMessageInfos(List<CustomMessageInfo> list) throws RemoteException;

    void registerMessageTypes(List<String> classNameList) throws RemoteException;

    void registerModule(Map map) throws RemoteException;

    void removeConversation(int type, String targetId, String channelId, IBooleanCallback callback) throws RemoteException;

    void removeConversations(List<ConversationIdentifier> conversationIdentifierList, IBooleanCallback callback) throws RemoteException;

    void removeConversationsFromTag(String tagId, List<ConversationIdentifier> conversationIdentifierList, IOperationCallback callback) throws RemoteException;

    void removeDatabaseStatusListener(IOnDatabaseStatusListener listener) throws RemoteException;

    void removeFromBlacklist(String userId, IOperationCallback callback) throws RemoteException;

    void removeMessageExpansion(List<String> keyArray, String messageUId, IOperationCallback callback) throws RemoteException;

    void removeNotificationQuietHours(IOperationCallback callback) throws RemoteException;

    void removeRemoteConversation(ConversationIdentifier conversationIdentifier, IOperationCallback callback) throws RemoteException;

    void removeRemoteConversations(List<ConversationIdentifier> conversationIdentifierList, IOperationCallback callback) throws RemoteException;

    void removeTag(String tagId, IOperationCallback callback) throws RemoteException;

    void removeTagsFromConversation(ConversationIdentifier conversationIdentifier, List<String> tagIds, IOperationCallback callback) throws RemoteException;

    void removeUltraMessageExpansion(List<String> keyArray, String messageUId, IOperationCallback callback) throws RemoteException;

    void requestNav(String appKey, String token, boolean notify, int reason) throws RemoteException;

    void requestSpeechToTextForMessage(String messageUId, IOperationCallback callback) throws RemoteException;

    void requestStreamMessageContent(StreamMessageRequestParams params, IOperationCallback callback) throws RemoteException;

    void saveEditedMessageDraft(EditedMessageDraft draft, ConversationIdentifier identifier, IOperationCallback callback) throws RemoteException;

    void saveMessageTranslation(int message, String content, String targetLanguage) throws RemoteException;

    void saveTextMessageDraft(Conversation conversation, String content, IBooleanCallback callback) throws RemoteException;

    void searchConversationForAllChannel(String keyword, int[] types, String[] objName, IProgressResultCallback callback) throws RemoteException;

    void searchConversations(String keyword, int[] conversationTypes, String[] objName, String channelId, IProgressResultCallback callback) throws RemoteException;

    void searchFriendsInfo(String name, IProgressResultCallback callback) throws RemoteException;

    void searchGroupMembers(String groupId, String nickname, PagingQueryOption option, IPageResultCallback callback) throws RemoteException;

    void searchJoinedGroups(String groupName, PagingQueryOption option, IPageResultCallback callback) throws RemoteException;

    void searchMessageByTimestampForAllChannel(String targetId, int categoryId, String keyword, long startTime, long endTime, int offset, int limit, IProgressResultCallback callback) throws RemoteException;

    void searchMessageForAllChannel(String targetId, int categoryId, String keyword, int count, long timestamp, IProgressResultCallback callback) throws RemoteException;

    void searchMessages(String targetId, int conversationType, String channelId, String keyword, int count, long timestamp, IProgressResultCallback callback) throws RemoteException;

    List<Message> searchMessagesByContent(String targetId, int conversationType, String channelId, String keyword, String[] objectNameList, int limit, long startTime) throws RemoteException;

    void searchMessagesByTimestamp(String targetId, int conversationType, String channelId, String keyword, long startTime, long endTime, int offset, int limit, IProgressResultCallback callback) throws RemoteException;

    void searchMessagesByUser(String targetId, int conversationType, String channelId, String userId, int count, long timestamp, IProgressResultCallback callback) throws RemoteException;

    void searchMessagesByUserForAllChannel(String targetId, int conversationType, String userId, int limit, long timestamp, IProgressResultCallback callback) throws RemoteException;

    void searchMessagesByUserForChannels(String targetId, int conversationType, String[] channelIds, String userId, int limit, long timestamp, IProgressResultCallback callback) throws RemoteException;

    void searchMessagesForChannels(String targetId, int conversationType, String[] channelIds, String keyword, int limit, long timestamp, IProgressResultCallback callback) throws RemoteException;

    void searchMessagesWithParams(SearchMessageParams params, IProgressExResultCallback callback) throws RemoteException;

    void searchUserProfileByUniqueId(String uniqueId, IResultCallback callback) throws RemoteException;

    void sendDirectionalMediaMessage(Message message, String[] userIds, String pushContent, String pushData, ISendMediaMessageCallback callback) throws RemoteException;

    void sendDirectionalMessage(Message message, String pushContent, String pushData, String[] userIds, ISendMessageCallback callback) throws RemoteException;

    void sendDirectionalMessageOption(Message message, String pushContent, String pushData, String[] userIds, SendMessageOption option, ISendMessageCallback callback) throws RemoteException;

    void sendGroupCallSignalInfo(String targetId, String key, String signalInfo, IGroupCallSignalCallBack callback) throws RemoteException;

    void sendMediaMessage(Message message, String pushContent, String pushData, ISendMediaMessageCallback callback) throws RemoteException;

    void sendMediaMessageOption(Message message, String pushContent, String pushData, SendMessageOption option, ISendMediaMessageCallback callback) throws RemoteException;

    void sendMessageOption(Message message, String pushContent, String pushData, SendMessageOption option, ISendMessageCallback callback) throws RemoteException;

    void sendPing() throws RemoteException;

    void sendRTCDirectionalMessage(Message message, String pushContent, String pushData, String[] userIds, SendMessageOption option, boolean isFilterBlackList, ISendMessageCallback callback) throws RemoteException;

    void sendReadReceiptMessage(String groupId, String channelId, String[] msgUId, ISendReadReceiptMessageCallback callback) throws RemoteException;

    void sendReadReceiptMessageV4(int conversationType, String targetId, String channelId, String startMsgUid, String endMsgUid, ISendReadReceiptMessageCallback callback) throws RemoteException;

    void sendReadReceiptResponseV5(ConversationIdentifier identifier, List<String> messageUIds, IOperationCallback callback) throws RemoteException;

    void sendUltraGroupTypingStatus(String targetId, String channelId, int operateType, IOperationCallback callback) throws RemoteException;

    void setCheckDuplicateMessage(boolean enableCheck) throws RemoteException;

    void setConnectionStatusListener(IConnectionStatusListener callback) throws RemoteException;

    void setConversationListener(IConversationListener listener) throws RemoteException;

    void setConversationNotificationLevel(int type, String targetId, int level, IOperationCallback callback) throws RemoteException;

    void setConversationNotificationStatus(int type, String targetId, String channelId, int level, IOperationCallback callback) throws RemoteException;

    void setConversationStatusListener(ConversationStatusListener listener) throws RemoteException;

    void setConversationToTopInTag(String tagId, ConversationIdentifier conversationIdentifier, boolean isTop, IOperationCallback callback) throws RemoteException;

    void setConversationTopStatus(int type, String targetId, String channelId, boolean isTop, boolean needCreate, boolean needUpdateTime, IBooleanCallback callback) throws RemoteException;

    void setConversationTypeNotificationLevel(int type, int level, IOperationCallback callback) throws RemoteException;

    void setConversationsNotificationLevel(List<ConversationIdentifier> conversationIdentifierList, int level, IOperationCallback callback) throws RemoteException;

    void setConversationsToTop(List<ConversationIdentifier> conversationIdentifierList, boolean isTop, ConversationTopOption option, IBooleanCallback callback) throws RemoteException;

    void setConversationsTopStatus(List<ConversationIdentifier> conversationIdentifierList, boolean isTop, boolean needCreate, IBooleanCallback callback) throws RemoteException;

    void setFriendAddPermission(int permission, IOperationCallback callback) throws RemoteException;

    void setFriendEventListener(IFriendEventListener listener) throws RemoteException;

    void setFriendInfo(String userId, String remark, Map extFields, IExamineCallback callback) throws RemoteException;

    void setGroupCallSignalListener(IGroupCallSignalListener listener) throws RemoteException;

    void setGroupEventListener(IGroupEventListener listener) throws RemoteException;

    void setGroupMemberInfo(String groupId, String userId, String nickname, String extra, IExamineCallback callback) throws RemoteException;

    void setGroupRemark(String groupId, String remark, IOperationCallback callback) throws RemoteException;

    void setIMProxy(RCIMProxy proxy) throws RemoteException;

    void setInitOption(InitOption initOption) throws RemoteException;

    void setLogListener(IStringCallback listener) throws RemoteException;

    boolean setMessageContent(int messageId, byte[] messageContent, String objectName, String searchWord) throws RemoteException;

    void setMessageDeliverListener(IMessageDeliverListener listener) throws RemoteException;

    void setMessageExpansionListener(IMessageExpansionListener listener) throws RemoteException;

    void setMessageExtra(int messageId, String values, IBooleanCallback callback) throws RemoteException;

    void setMessageModifiedListener(IMessageModifiedListener listener) throws RemoteException;

    void setMessageReadTime(long messageId, long timestamp, IBooleanCallback callback) throws RemoteException;

    boolean setMessageReceivedStatus(int messageId, int status) throws RemoteException;

    void setMessageSentStatus(int messageId, int status, IBooleanCallback callback) throws RemoteException;

    void setMessageSpeechToTextVisible(int messageId, boolean isVisible, IOperationCallback callback) throws RemoteException;

    void setNotificationQuietHours(String startTime, int spanMinute, String timeZone, int level, IOperationCallback callback) throws RemoteException;

    void setOfflineMessageDuration(String duration, ILongCallback callback) throws RemoteException;

    void setOnReceiveMessageListener(OnReceiveMessageListener callback) throws RemoteException;

    void setPushSetting(int key, String value, IOperationCallback callback) throws RemoteException;

    void setRLogLevel(int level) throws RemoteException;

    void setReadTimestamp(String targetId, String channelId, int categoryId, long timestamp, IOperationCallback callback) throws RemoteException;

    void setReconnectKickEnable(boolean enable) throws RemoteException;

    void setRobotEventListener(IRobotEventListener listener) throws RemoteException;

    void setSpeechToTextListener(ISpeechToTextListener listener) throws RemoteException;

    void setStreamMessageRequestEventListener(IStreamMessageRequestEventListener listener) throws RemoteException;

    void setTranslateListener(ITranslateListener listener) throws RemoteException;

    void setUltraGroupConversationChannelDefaultNotificationLevel(String targetId, String channelId, int level, IOperationCallback callback) throws RemoteException;

    void setUltraGroupConversationDefaultNotificationLevel(String targetId, int level, IOperationCallback callback) throws RemoteException;

    void setUltraGroupEventListener(ReceiveUltraGroupEventListener listener) throws RemoteException;

    void setUserPolicy(boolean enable) throws RemoteException;

    void setUserProfileListener(UserProfileSettingListener listener) throws RemoteException;

    void setUserSettingsListener(IUserSettingsListener listener) throws RemoteException;

    void solveServerHosts(String server, ISolveServerHostsCallBack callback) throws RemoteException;

    void subscribeEvent(SubscribeEventRequest request, ISubscribeEventCallback callback) throws RemoteException;

    void supportResumeBrokenTransfer(String url, IBooleanCallback callback) throws RemoteException;

    void switchAppKey(String appKey, String deviceId) throws RemoteException;

    void syncRcConfiguration(RCConfiguration configuration) throws RemoteException;

    void syncUltraGroupReadStatus(String targetId, String channelId, long timestamp, IOperationCallback callback) throws RemoteException;

    void transferGroupOwner(String groupId, String newOwnerId, boolean quitGroup, QuitGroupConfig config, IOperationCallback callback) throws RemoteException;

    void translateMessagesWithParams(TranslateMessagesParams params, IOperationCallback callback) throws RemoteException;

    void translateTextsWithParams(TranslateTextsParams params, IOperationCallback callback) throws RemoteException;

    void unSubscribeEvent(SubscribeEventRequest request, ISubscribeEventCallback callback) throws RemoteException;

    boolean unreadCountDroveByServer() throws RemoteException;

    void updateConversationInfo(int type, String targetId, String channelId, String title, String portait, IBooleanCallback callback) throws RemoteException;

    void updateConversationReadTime(int conversationType, String targetId, String channelId, long readTime, IOperationCallback callback) throws RemoteException;

    void updateGroupFollows(String groupId, List<String> userIds, boolean isSetFollows, IOperationCallback callback) throws RemoteException;

    void updateGroupInfo(GroupInfo groupInfo, IExamineCallback callback) throws RemoteException;

    void updateGroupManagers(String groupId, List<String> managerUserIds, boolean isRemoveManager, IOperationCallback callback) throws RemoteException;

    void updateMessageExpansion(Map expansion, String messageUId, IOperationCallback callback) throws RemoteException;

    void updateMessageReceiptStatus(String targetId, int categoryId, String channelId, long timestamp, IBooleanCallback callback) throws RemoteException;

    void updateMyUserProfile(UserProfile userProfile, IUpdateUserProfileCallback callback) throws RemoteException;

    void updateMyUserProfileVisibility(int visibility, IBooleanCallback callback) throws RemoteException;

    boolean updateReadReceiptRequestInfo(String msgUId, String info) throws RemoteException;

    void updateTag(TagInfo tagInfo, IOperationCallback callback) throws RemoteException;

    void updateUltraGroupMessageExpansion(Map expansion, String messageUId, IOperationCallback callback) throws RemoteException;

    void uploadMedia(Message message, IUploadCallback callback) throws RemoteException;

    void uploadSDKVersion(String version, String appVersion) throws RemoteException;

    void writeFwLog(int level, int type, String tag, String metaJson, long timestamp, boolean writeDb) throws RemoteException;

    public static abstract class Stub extends Binder implements IHandler {
        static final int TRANSACTION_CancelRTCSignaling = 173;
        static final int TRANSACTION_MessageReadReceiptV5Listener = 308;
        static final int TRANSACTION_SendRTCHeartbeat = 151;
        static final int TRANSACTION_SendRTCSignaling = 172;
        static final int TRANSACTION_SetDataBaseLogConfig = 294;
        static final int TRANSACTION_SetRTCHeartbeatListener = 150;
        static final int TRANSACTION_SetRTCRoomEventListener = 174;
        static final int TRANSACTION_addConversationsToTag = 161;
        static final int TRANSACTION_addDatabaseStatusListener = 295;
        static final int TRANSACTION_addFriend = 277;
        static final int TRANSACTION_addNaviObserver = 102;
        static final int TRANSACTION_addSubscribeEventListener = 244;
        static final int TRANSACTION_addTag = 155;
        static final int TRANSACTION_addToBlacklist = 85;
        static final int TRANSACTION_batchDeleteConversations = 59;
        static final int TRANSACTION_batchInsertMessage = 154;
        static final int TRANSACTION_batchSetConversationTranslateStrategy = 316;
        static final int TRANSACTION_cancelAllDownloadMediaMessage = 82;
        static final int TRANSACTION_cancelDownloadMediaMessage = 76;
        static final int TRANSACTION_cancelSDKHeartBeat = 128;
        static final int TRANSACTION_cancelSendMediaMessage = 75;
        static final int TRANSACTION_checkFriends = 281;
        static final int TRANSACTION_cleanHistoryMessages = 29;
        static final int TRANSACTION_cleanRemoteHistoryMessages = 28;
        static final int TRANSACTION_clearConversations = 64;
        static final int TRANSACTION_clearConversationsByTag = 178;
        static final int TRANSACTION_clearEditedMessageDraft = 323;
        static final int TRANSACTION_clearMessages = 39;
        static final int TRANSACTION_clearMessagesByBatch = 40;
        static final int TRANSACTION_clearMessagesUnreadStatus = 42;
        static final int TRANSACTION_clearMessagesUnreadStatusByTag = 177;
        static final int TRANSACTION_clearRemoteMessagesByBatch = 41;
        static final int TRANSACTION_clearTextMessageDraft = 89;
        static final int TRANSACTION_clearUnreadByReceipt = 94;
        static final int TRANSACTION_connect = 2;
        static final int TRANSACTION_createGroup = 254;
        static final int TRANSACTION_deleteConversationMessage = 38;
        static final int TRANSACTION_deleteFriendApplication = 284;
        static final int TRANSACTION_deleteFriends = 278;
        static final int TRANSACTION_deleteMessage = 36;
        static final int TRANSACTION_deleteMessages = 37;
        static final int TRANSACTION_deleteRemoteUltraGroupMessages = 189;
        static final int TRANSACTION_deleteUltraGroupMessages = 188;
        static final int TRANSACTION_deleteUltraGroupMessagesForAllChannel = 187;
        static final int TRANSACTION_disconnect = 3;
        static final int TRANSACTION_dismissGroup = 259;
        static final int TRANSACTION_doMethod = 152;
        static final int TRANSACTION_downloadMedia = 72;
        static final int TRANSACTION_downloadMediaFile = 74;
        static final int TRANSACTION_downloadMediaMessage = 73;
        static final int TRANSACTION_forceReconnect = 183;
        static final int TRANSACTION_getAiAddress = 201;
        static final int TRANSACTION_getAllRobots = 289;
        static final int TRANSACTION_getAppSettings = 311;
        static final int TRANSACTION_getBatchLocalMessage = 226;
        static final int TRANSACTION_getBatchRemoteUltraGroupMessages = 192;
        static final int TRANSACTION_getBlacklist = 90;
        static final int TRANSACTION_getBlacklistStatus = 91;
        static final int TRANSACTION_getBlockedConversationList = 52;
        static final int TRANSACTION_getCachedReadReceiptVersion = 168;
        static final int TRANSACTION_getContinuousMessages = 238;
        static final int TRANSACTION_getConversation = 53;
        static final int TRANSACTION_getConversationChannelNotificationLevel = 204;
        static final int TRANSACTION_getConversationListByBatch = 48;
        static final int TRANSACTION_getConversationListByFilters = 55;
        static final int TRANSACTION_getConversationListByPage = 51;
        static final int TRANSACTION_getConversationListForAllChannel = 193;
        static final int TRANSACTION_getConversationListOfTypesByBatch = 50;
        static final int TRANSACTION_getConversationListWithAllChannel = 214;
        static final int TRANSACTION_getConversationListWithAllChannelByPage = 215;
        static final int TRANSACTION_getConversationMessageCountByTimeRange = 234;
        static final int TRANSACTION_getConversationNotificationLevel = 208;
        static final int TRANSACTION_getConversationNotificationStatus = 60;
        static final int TRANSACTION_getConversationTopStatusInTag = 160;
        static final int TRANSACTION_getConversationTypeNotificationLevel = 209;
        static final int TRANSACTION_getConversations = 54;
        static final int TRANSACTION_getConversationsFromTagByPage = 164;
        static final int TRANSACTION_getConversationsIncludingRobots = 292;
        static final int TRANSACTION_getCurrentUserId = 99;
        static final int TRANSACTION_getDeltaTime = 83;
        static final int TRANSACTION_getDownloadInfo = 80;
        static final int TRANSACTION_getEditedMessageDraft = 322;
        static final int TRANSACTION_getFileDownloadingStatus = 79;
        static final int TRANSACTION_getFriendAddPermission = 288;
        static final int TRANSACTION_getFriendApplications = 283;
        static final int TRANSACTION_getFriends = 282;
        static final int TRANSACTION_getFriendsInfo = 285;
        static final int TRANSACTION_getGIFLimitSize = 133;
        static final int TRANSACTION_getGroupApplications = 269;
        static final int TRANSACTION_getGroupFollows = 275;
        static final int TRANSACTION_getGroupMembers = 263;
        static final int TRANSACTION_getGroupMembersByRole = 262;
        static final int TRANSACTION_getGroupMembersByRoleNew = 291;
        static final int TRANSACTION_getGroupMessageDeliverList = 180;
        static final int TRANSACTION_getGroupsInfo = 256;
        static final int TRANSACTION_getJoinedGroups = 272;
        static final int TRANSACTION_getJoinedGroupsByRole = 270;
        static final int TRANSACTION_getLevelUnreadCount = 221;
        static final int TRANSACTION_getMatchedMessages = 119;
        static final int TRANSACTION_getMediaUploadAuthorInfo = 92;
        static final int TRANSACTION_getMessage = 16;
        static final int TRANSACTION_getMessageByUid = 46;
        static final int TRANSACTION_getMessageCount = 12;
        static final int TRANSACTION_getMessageDeliverTime = 182;
        static final int TRANSACTION_getMessageReadReceipt = 236;
        static final int TRANSACTION_getMessageReadReceiptInfoV5 = 304;
        static final int TRANSACTION_getMessageReadReceiptInfoV5ByIdentifier = 305;
        static final int TRANSACTION_getMessageReadUserList = 170;
        static final int TRANSACTION_getMessages = 34;
        static final int TRANSACTION_getMessagesReadReceiptByUsersV5 = 307;
        static final int TRANSACTION_getMessagesReadReceiptUsersByPageV5 = 306;
        static final int TRANSACTION_getMinioOSSAddr = 134;
        static final int TRANSACTION_getMyUserProfile = 248;
        static final int TRANSACTION_getMyUserProfileVisibility = 250;
        static final int TRANSACTION_getNavPreferenceValue = 100;
        static final int TRANSACTION_getNewestMessages = 24;
        static final int TRANSACTION_getNotificationQuietHours = 67;
        static final int TRANSACTION_getOfflineMessageDuration = 123;
        static final int TRANSACTION_getOlderMessages = 25;
        static final int TRANSACTION_getOlderMessagesByObjectName = 32;
        static final int TRANSACTION_getOlderMessagesByObjectNames = 33;
        static final int TRANSACTION_getOlderMessagesByObjectNamesSync = 35;
        static final int TRANSACTION_getPrivateMessageDeliverTime = 179;
        static final int TRANSACTION_getPushSetting = 31;
        static final int TRANSACTION_getRemoteConversations = 301;
        static final int TRANSACTION_getRemoteHistoryMessages = 26;
        static final int TRANSACTION_getRemoteHistoryMessagesOption = 27;
        static final int TRANSACTION_getRobotById = 290;
        static final int TRANSACTION_getSendTimeByMessageId = 95;
        static final int TRANSACTION_getSlowTaskConfig = 203;
        static final int TRANSACTION_getSubscribeStatusByUserIds = 242;
        static final int TRANSACTION_getSubscribeUserList = 241;
        static final int TRANSACTION_getSubscribeUsersOnlineStatus = 243;
        static final int TRANSACTION_getTags = 158;
        static final int TRANSACTION_getTagsFromConversation = 159;
        static final int TRANSACTION_getTextMessageDraft = 87;
        static final int TRANSACTION_getTheFirstUnreadMessage = 126;
        static final int TRANSACTION_getTopConversationList = 47;
        static final int TRANSACTION_getTopStatus = 175;
        static final int TRANSACTION_getTotalUnreadCount = 7;
        static final int TRANSACTION_getTranslationInfo = 198;
        static final int TRANSACTION_getUltraGroupAllUnreadCount = 195;
        static final int TRANSACTION_getUltraGroupAllUnreadMentionedCount = 196;
        static final int TRANSACTION_getUltraGroupChannelList = 219;
        static final int TRANSACTION_getUltraGroupConversationChannelDefaultNotificationLevel = 211;
        static final int TRANSACTION_getUltraGroupConversationDefaultNotificationLevel = 210;
        static final int TRANSACTION_getUltraGroupConversationListByBatch = 49;
        static final int TRANSACTION_getUltraGroupConversationUnreadInfoList = 232;
        static final int TRANSACTION_getUltraGroupMentionCount = 184;
        static final int TRANSACTION_getUltraGroupMessageCountByTimeRange = 233;
        static final int TRANSACTION_getUltraGroupUnreadCount = 194;
        static final int TRANSACTION_getUltraGroupUnreadCountByLevels = 223;
        static final int TRANSACTION_getUltraGroupUnreadMentionedCount = 224;
        static final int TRANSACTION_getUltraGroupUnreadMentionedDigests = 225;
        static final int TRANSACTION_getUnreadConversationListOfTypesByBatch = 69;
        static final int TRANSACTION_getUnreadCount = 9;
        static final int TRANSACTION_getUnreadCountByConversation = 8;
        static final int TRANSACTION_getUnreadCountById = 11;
        static final int TRANSACTION_getUnreadCountByObjectName = 176;
        static final int TRANSACTION_getUnreadCountByTag = 166;
        static final int TRANSACTION_getUnreadCountWithDND = 10;
        static final int TRANSACTION_getUnreadMentionMeConversationList = 56;
        static final int TRANSACTION_getUnreadMentionedCount = 222;
        static final int TRANSACTION_getUnreadMentionedMessages = 105;
        static final int TRANSACTION_getUntaggedConversationListByPage = 165;
        static final int TRANSACTION_getUserProfiles = 247;
        static final int TRANSACTION_getVendorToken = 120;
        static final int TRANSACTION_getVideoLimitTime = 132;
        static final int TRANSACTION_getVoIPCallInfo = 97;
        static final int TRANSACTION_getVoIPKey = 96;
        static final int TRANSACTION_handleFriendApplication = 279;
        static final int TRANSACTION_handleGroupInvite = 268;
        static final int TRANSACTION_initAppendixModule = 1;
        static final int TRANSACTION_initHttpDns = 138;
        static final int TRANSACTION_initIPCEnviroment = 15;
        static final int TRANSACTION_insertSettingMessage = 17;
        static final int TRANSACTION_inviteUsersToGroup = 267;
        static final int TRANSACTION_isDnsEnabled = 140;
        static final int TRANSACTION_isGROpened = 141;
        static final int TRANSACTION_isGzipEnabled = 98;
        static final int TRANSACTION_isOpenSessionConversation = 202;
        static final int TRANSACTION_isSubscribeEnabled = 245;
        static final int TRANSACTION_isSupportTranslation = 200;
        static final int TRANSACTION_isUserProfileEnabled = 252;
        static final int TRANSACTION_joinGroup = 266;
        static final int TRANSACTION_kickGroupMembers = 257;
        static final int TRANSACTION_modifyMessage = 318;
        static final int TRANSACTION_modifyUltraGroupMessage = 190;
        static final int TRANSACTION_notifyAppBackgroundChanged = 144;
        static final int TRANSACTION_notifyAppNetworkChanged = 145;
        static final int TRANSACTION_pauseTransferMediaFile = 78;
        static final int TRANSACTION_pauseTransferMediaMessage = 77;
        static final int TRANSACTION_quitGroup = 258;
        static final int TRANSACTION_recallMessage = 84;
        static final int TRANSACTION_refreshReferenceMessageWithParams = 320;
        static final int TRANSACTION_registerCmdMsgType = 107;
        static final int TRANSACTION_registerCmdMsgTypes = 108;
        static final int TRANSACTION_registerDeleteMessageType = 109;
        static final int TRANSACTION_registerMessageType = 4;
        static final int TRANSACTION_registerMessageTypeByCustomMessageInfos = 6;
        static final int TRANSACTION_registerMessageTypes = 5;
        static final int TRANSACTION_registerModule = 153;
        static final int TRANSACTION_removeConversation = 57;
        static final int TRANSACTION_removeConversations = 58;
        static final int TRANSACTION_removeConversationsFromTag = 162;
        static final int TRANSACTION_removeDatabaseStatusListener = 296;
        static final int TRANSACTION_removeFromBlacklist = 86;
        static final int TRANSACTION_removeMessageExpansion = 148;
        static final int TRANSACTION_removeNotificationQuietHours = 66;
        static final int TRANSACTION_removeRemoteConversation = 302;
        static final int TRANSACTION_removeRemoteConversations = 297;
        static final int TRANSACTION_removeTag = 156;
        static final int TRANSACTION_removeTagsFromConversation = 163;
        static final int TRANSACTION_removeUltraMessageExpansion = 191;
        static final int TRANSACTION_requestNav = 101;
        static final int TRANSACTION_requestSpeechToTextForMessage = 310;
        static final int TRANSACTION_requestStreamMessageContent = 299;
        static final int TRANSACTION_saveEditedMessageDraft = 321;
        static final int TRANSACTION_saveMessageTranslation = 199;
        static final int TRANSACTION_saveTextMessageDraft = 88;
        static final int TRANSACTION_searchConversationForAllChannel = 218;
        static final int TRANSACTION_searchConversations = 117;
        static final int TRANSACTION_searchFriendsInfo = 286;
        static final int TRANSACTION_searchGroupMembers = 265;
        static final int TRANSACTION_searchJoinedGroups = 271;
        static final int TRANSACTION_searchMessageByTimestampForAllChannel = 217;
        static final int TRANSACTION_searchMessageForAllChannel = 216;
        static final int TRANSACTION_searchMessages = 113;
        static final int TRANSACTION_searchMessagesByContent = 116;
        static final int TRANSACTION_searchMessagesByTimestamp = 115;
        static final int TRANSACTION_searchMessagesByUser = 114;
        static final int TRANSACTION_searchMessagesByUserForAllChannel = 112;
        static final int TRANSACTION_searchMessagesByUserForChannels = 111;
        static final int TRANSACTION_searchMessagesForChannels = 110;
        static final int TRANSACTION_searchMessagesWithParams = 118;
        static final int TRANSACTION_searchUserProfileByUniqueId = 251;
        static final int TRANSACTION_sendDirectionalMediaMessage = 23;
        static final int TRANSACTION_sendDirectionalMessage = 19;
        static final int TRANSACTION_sendDirectionalMessageOption = 20;
        static final int TRANSACTION_sendGroupCallSignalInfo = 227;
        static final int TRANSACTION_sendMediaMessage = 21;
        static final int TRANSACTION_sendMediaMessageOption = 22;
        static final int TRANSACTION_sendMessageOption = 18;
        static final int TRANSACTION_sendPing = 129;
        static final int TRANSACTION_sendRTCDirectionalMessage = 143;
        static final int TRANSACTION_sendReadReceiptMessage = 169;
        static final int TRANSACTION_sendReadReceiptMessageV4 = 235;
        static final int TRANSACTION_sendReadReceiptResponseV5 = 303;
        static final int TRANSACTION_sendUltraGroupTypingStatus = 186;
        static final int TRANSACTION_setCheckDuplicateMessage = 230;
        static final int TRANSACTION_setConnectionStatusListener = 14;
        static final int TRANSACTION_setConversationListener = 137;
        static final int TRANSACTION_setConversationNotificationLevel = 205;
        static final int TRANSACTION_setConversationNotificationStatus = 61;
        static final int TRANSACTION_setConversationStatusListener = 136;
        static final int TRANSACTION_setConversationToTopInTag = 167;
        static final int TRANSACTION_setConversationTopStatus = 62;
        static final int TRANSACTION_setConversationTypeNotificationLevel = 207;
        static final int TRANSACTION_setConversationsNotificationLevel = 206;
        static final int TRANSACTION_setConversationsToTop = 70;
        static final int TRANSACTION_setConversationsTopStatus = 63;
        static final int TRANSACTION_setFriendAddPermission = 287;
        static final int TRANSACTION_setFriendEventListener = 276;
        static final int TRANSACTION_setFriendInfo = 280;
        static final int TRANSACTION_setGroupCallSignalListener = 228;
        static final int TRANSACTION_setGroupEventListener = 253;
        static final int TRANSACTION_setGroupMemberInfo = 264;
        static final int TRANSACTION_setGroupRemark = 273;
        static final int TRANSACTION_setIMProxy = 229;
        static final int TRANSACTION_setInitOption = 103;
        static final int TRANSACTION_setLogListener = 122;
        static final int TRANSACTION_setMessageContent = 104;
        static final int TRANSACTION_setMessageDeliverListener = 181;
        static final int TRANSACTION_setMessageExpansionListener = 149;
        static final int TRANSACTION_setMessageExtra = 43;
        static final int TRANSACTION_setMessageModifiedListener = 319;
        static final int TRANSACTION_setMessageReadTime = 127;
        static final int TRANSACTION_setMessageReceivedStatus = 44;
        static final int TRANSACTION_setMessageSentStatus = 45;
        static final int TRANSACTION_setMessageSpeechToTextVisible = 312;
        static final int TRANSACTION_setNotificationQuietHours = 65;
        static final int TRANSACTION_setOfflineMessageDuration = 124;
        static final int TRANSACTION_setOnReceiveMessageListener = 13;
        static final int TRANSACTION_setPushSetting = 30;
        static final int TRANSACTION_setRLogLevel = 220;
        static final int TRANSACTION_setReadTimestamp = 298;
        static final int TRANSACTION_setReconnectKickEnable = 131;
        static final int TRANSACTION_setRobotEventListener = 293;
        static final int TRANSACTION_setSpeechToTextListener = 309;
        static final int TRANSACTION_setStreamMessageRequestEventListener = 300;
        static final int TRANSACTION_setTranslateListener = 313;
        static final int TRANSACTION_setUltraGroupConversationChannelDefaultNotificationLevel = 213;
        static final int TRANSACTION_setUltraGroupConversationDefaultNotificationLevel = 212;
        static final int TRANSACTION_setUltraGroupEventListener = 231;
        static final int TRANSACTION_setUserPolicy = 130;
        static final int TRANSACTION_setUserProfileListener = 135;
        static final int TRANSACTION_setUserSettingsListener = 317;
        static final int TRANSACTION_solveServerHosts = 139;
        static final int TRANSACTION_subscribeEvent = 239;
        static final int TRANSACTION_supportResumeBrokenTransfer = 81;
        static final int TRANSACTION_switchAppKey = 125;
        static final int TRANSACTION_syncRcConfiguration = 197;
        static final int TRANSACTION_syncUltraGroupReadStatus = 185;
        static final int TRANSACTION_transferGroupOwner = 260;
        static final int TRANSACTION_translateMessagesWithParams = 314;
        static final int TRANSACTION_translateTextsWithParams = 315;
        static final int TRANSACTION_unSubscribeEvent = 240;
        static final int TRANSACTION_unreadCountDroveByServer = 142;
        static final int TRANSACTION_updateConversationInfo = 68;
        static final int TRANSACTION_updateConversationReadTime = 237;
        static final int TRANSACTION_updateGroupFollows = 274;
        static final int TRANSACTION_updateGroupInfo = 255;
        static final int TRANSACTION_updateGroupManagers = 261;
        static final int TRANSACTION_updateMessageExpansion = 146;
        static final int TRANSACTION_updateMessageReceiptStatus = 93;
        static final int TRANSACTION_updateMyUserProfile = 246;
        static final int TRANSACTION_updateMyUserProfileVisibility = 249;
        static final int TRANSACTION_updateReadReceiptRequestInfo = 106;
        static final int TRANSACTION_updateTag = 157;
        static final int TRANSACTION_updateUltraGroupMessageExpansion = 147;
        static final int TRANSACTION_uploadMedia = 71;
        static final int TRANSACTION_uploadSDKVersion = 171;
        static final int TRANSACTION_writeFwLog = 121;

        @Override // android.os.IInterface
        public IBinder asBinder() {
            return this;
        }

        public Stub() {
            attachInterface(this, IHandler.DESCRIPTOR);
        }

        public static IHandler asInterface(IBinder obj) {
            if (obj == null) {
                return null;
            }
            IInterface iInterfaceQueryLocalInterface = obj.queryLocalInterface(IHandler.DESCRIPTOR);
            if (iInterfaceQueryLocalInterface != null && (iInterfaceQueryLocalInterface instanceof IHandler)) {
                return (IHandler) iInterfaceQueryLocalInterface;
            }
            return new Proxy(obj);
        }

        @Override // android.os.Binder
        public boolean onTransact(int i, Parcel parcel, Parcel parcel2, int i2) throws RemoteException {
            if (i >= 1 && i <= 16777215) {
                parcel.enforceInterface(IHandler.DESCRIPTOR);
            }
            if (i == 1598968902) {
                parcel2.writeString(IHandler.DESCRIPTOR);
                return true;
            }
            switch (i) {
                case 1:
                    initAppendixModule();
                    parcel2.writeNoException();
                    return true;
                case 2:
                    return onTransact$connect$(parcel, parcel2);
                case 3:
                    disconnect(parcel.readInt() != 0, IOperationCallback.Stub.asInterface(parcel.readStrongBinder()));
                    parcel2.writeNoException();
                    return true;
                case 4:
                    registerMessageType(parcel.readString());
                    parcel2.writeNoException();
                    return true;
                case 5:
                    registerMessageTypes(parcel.createStringArrayList());
                    parcel2.writeNoException();
                    return true;
                case 6:
                    registerMessageTypeByCustomMessageInfos(parcel.createTypedArrayList(CustomMessageInfo.CREATOR));
                    parcel2.writeNoException();
                    return true;
                case 7:
                    getTotalUnreadCount(parcel.readString(), parcel.readInt() != 0, IIntegerCallback.Stub.asInterface(parcel.readStrongBinder()));
                    parcel2.writeNoException();
                    return true;
                case 8:
                    getUnreadCountByConversation((Conversation[]) parcel.createTypedArray(Conversation.CREATOR), IIntegerCallback.Stub.asInterface(parcel.readStrongBinder()));
                    parcel2.writeNoException();
                    return true;
                case 9:
                    getUnreadCount(parcel.readString(), parcel.createIntArray(), IIntegerCallback.Stub.asInterface(parcel.readStrongBinder()));
                    parcel2.writeNoException();
                    return true;
                case 10:
                    getUnreadCountWithDND(parcel.readString(), parcel.createIntArray(), parcel.readInt() != 0, IIntegerCallback.Stub.asInterface(parcel.readStrongBinder()));
                    parcel2.writeNoException();
                    return true;
                case 11:
                    getUnreadCountById(parcel.readInt(), parcel.readString(), parcel.readString(), IIntegerCallback.Stub.asInterface(parcel.readStrongBinder()));
                    parcel2.writeNoException();
                    return true;
                case 12:
                    getMessageCount(parcel.readInt(), parcel.readString(), parcel.readString(), IIntegerCallback.Stub.asInterface(parcel.readStrongBinder()));
                    parcel2.writeNoException();
                    return true;
                case 13:
                    setOnReceiveMessageListener(OnReceiveMessageListener.Stub.asInterface(parcel.readStrongBinder()));
                    parcel2.writeNoException();
                    return true;
                case 14:
                    setConnectionStatusListener(IConnectionStatusListener.Stub.asInterface(parcel.readStrongBinder()));
                    parcel2.writeNoException();
                    return true;
                case 15:
                    initIPCEnviroment((ConnectOption) _Parcel.readTypedObject(parcel, ConnectOption.CREATOR), parcel.readInt());
                    parcel2.writeNoException();
                    return true;
                case 16:
                    getMessage(parcel.readInt(), IResultCallback.Stub.asInterface(parcel.readStrongBinder()));
                    parcel2.writeNoException();
                    return true;
                case 17:
                    Message messageInsertSettingMessage = insertSettingMessage((Message) _Parcel.readTypedObject(parcel, Message.CREATOR));
                    parcel2.writeNoException();
                    _Parcel.writeTypedObject(parcel2, messageInsertSettingMessage, 1);
                    return true;
                case 18:
                    return onTransact$sendMessageOption$(parcel, parcel2);
                case 19:
                    return onTransact$sendDirectionalMessage$(parcel, parcel2);
                case 20:
                    return onTransact$sendDirectionalMessageOption$(parcel, parcel2);
                case 21:
                    sendMediaMessage((Message) _Parcel.readTypedObject(parcel, Message.CREATOR), parcel.readString(), parcel.readString(), ISendMediaMessageCallback.Stub.asInterface(parcel.readStrongBinder()));
                    parcel2.writeNoException();
                    return true;
                case 22:
                    return onTransact$sendMediaMessageOption$(parcel, parcel2);
                case 23:
                    return onTransact$sendDirectionalMediaMessage$(parcel, parcel2);
                case 24:
                    getNewestMessages((Conversation) _Parcel.readTypedObject(parcel, Conversation.CREATOR), parcel.readInt(), IProgressResultCallback.Stub.asInterface(parcel.readStrongBinder()));
                    parcel2.writeNoException();
                    return true;
                case 25:
                    getOlderMessages((Conversation) _Parcel.readTypedObject(parcel, Conversation.CREATOR), parcel.readLong(), parcel.readInt(), IProgressResultCallback.Stub.asInterface(parcel.readStrongBinder()));
                    parcel2.writeNoException();
                    return true;
                case 26:
                    getRemoteHistoryMessages((Conversation) _Parcel.readTypedObject(parcel, Conversation.CREATOR), parcel.readLong(), parcel.readInt(), IResultCallbackEx.Stub.asInterface(parcel.readStrongBinder()));
                    parcel2.writeNoException();
                    return true;
                case 27:
                    getRemoteHistoryMessagesOption((Conversation) _Parcel.readTypedObject(parcel, Conversation.CREATOR), (RemoteHistoryMsgOption) _Parcel.readTypedObject(parcel, RemoteHistoryMsgOption.CREATOR), IResultCallbackEx.Stub.asInterface(parcel.readStrongBinder()));
                    parcel2.writeNoException();
                    return true;
                case 28:
                    cleanRemoteHistoryMessages((Conversation) _Parcel.readTypedObject(parcel, Conversation.CREATOR), parcel.readLong(), IOperationCallback.Stub.asInterface(parcel.readStrongBinder()));
                    parcel2.writeNoException();
                    return true;
                case 29:
                    cleanHistoryMessages((Conversation) _Parcel.readTypedObject(parcel, Conversation.CREATOR), parcel.readLong(), IOperationCallback.Stub.asInterface(parcel.readStrongBinder()));
                    parcel2.writeNoException();
                    return true;
                case 30:
                    setPushSetting(parcel.readInt(), parcel.readString(), IOperationCallback.Stub.asInterface(parcel.readStrongBinder()));
                    parcel2.writeNoException();
                    return true;
                case 31:
                    getPushSetting(parcel.readInt(), IStringCallback.Stub.asInterface(parcel.readStrongBinder()));
                    parcel2.writeNoException();
                    return true;
                case 32:
                    return onTransact$getOlderMessagesByObjectName$(parcel, parcel2);
                case 33:
                    return onTransact$getOlderMessagesByObjectNames$(parcel, parcel2);
                case 34:
                    return onTransact$getMessages$(parcel, parcel2);
                case 35:
                    return onTransact$getOlderMessagesByObjectNamesSync$(parcel, parcel2);
                case 36:
                    boolean zDeleteMessage = deleteMessage(parcel.createIntArray());
                    parcel2.writeNoException();
                    parcel2.writeInt(zDeleteMessage ? 1 : 0);
                    return true;
                case 37:
                    return onTransact$deleteMessages$(parcel, parcel2);
                case 38:
                    deleteConversationMessage(parcel.readInt(), parcel.readString(), parcel.readString(), IBooleanCallback.Stub.asInterface(parcel.readStrongBinder()));
                    parcel2.writeNoException();
                    return true;
                case 39:
                    clearMessages((Conversation) _Parcel.readTypedObject(parcel, Conversation.CREATOR), IBooleanCallback.Stub.asInterface(parcel.readStrongBinder()));
                    parcel2.writeNoException();
                    return true;
                case 40:
                    clearMessagesByBatch(parcel.createTypedArrayList(ClearMessageOption.CREATOR), IBooleanCallback.Stub.asInterface(parcel.readStrongBinder()));
                    parcel2.writeNoException();
                    return true;
                case 41:
                    clearRemoteMessagesByBatch(parcel.createTypedArrayList(ClearMessageOption.CREATOR), parcel.readInt() != 0, IOperationCallback.Stub.asInterface(parcel.readStrongBinder()));
                    parcel2.writeNoException();
                    return true;
                case 42:
                    clearMessagesUnreadStatus((Conversation) _Parcel.readTypedObject(parcel, Conversation.CREATOR), IBooleanCallback.Stub.asInterface(parcel.readStrongBinder()));
                    parcel2.writeNoException();
                    return true;
                case 43:
                    setMessageExtra(parcel.readInt(), parcel.readString(), IBooleanCallback.Stub.asInterface(parcel.readStrongBinder()));
                    parcel2.writeNoException();
                    return true;
                case 44:
                    boolean messageReceivedStatus = setMessageReceivedStatus(parcel.readInt(), parcel.readInt());
                    parcel2.writeNoException();
                    parcel2.writeInt(messageReceivedStatus ? 1 : 0);
                    return true;
                case 45:
                    setMessageSentStatus(parcel.readInt(), parcel.readInt(), IBooleanCallback.Stub.asInterface(parcel.readStrongBinder()));
                    parcel2.writeNoException();
                    return true;
                case 46:
                    Message messageByUid = getMessageByUid(parcel.readString());
                    parcel2.writeNoException();
                    _Parcel.writeTypedObject(parcel2, messageByUid, 1);
                    return true;
                case 47:
                    getTopConversationList(parcel.createIntArray(), parcel.readString(), parcel.readInt(), IProgressResultCallback.Stub.asInterface(parcel.readStrongBinder()));
                    parcel2.writeNoException();
                    return true;
                case 48:
                    getConversationListByBatch(parcel.readString(), parcel.readInt(), IProgressResultCallback.Stub.asInterface(parcel.readStrongBinder()));
                    parcel2.writeNoException();
                    return true;
                case 49:
                    getUltraGroupConversationListByBatch(parcel.readInt(), IProgressResultCallback.Stub.asInterface(parcel.readStrongBinder()));
                    parcel2.writeNoException();
                    return true;
                case 50:
                    getConversationListOfTypesByBatch(parcel.readString(), parcel.createIntArray(), parcel.readInt(), IProgressResultCallback.Stub.asInterface(parcel.readStrongBinder()));
                    parcel2.writeNoException();
                    return true;
                case 51:
                    return onTransact$getConversationListByPage$(parcel, parcel2);
                case 52:
                    getBlockedConversationList(parcel.createIntArray(), parcel.readString(), IProgressResultCallback.Stub.asInterface(parcel.readStrongBinder()));
                    parcel2.writeNoException();
                    return true;
                case 53:
                    getConversation(parcel.readInt(), parcel.readString(), parcel.readString(), IResultCallback.Stub.asInterface(parcel.readStrongBinder()));
                    parcel2.writeNoException();
                    return true;
                case 54:
                    getConversations(parcel.createTypedArrayList(ConversationIdentifier.CREATOR), IProgressResultCallback.Stub.asInterface(parcel.readStrongBinder()));
                    parcel2.writeNoException();
                    return true;
                case 55:
                    getConversationListByFilters(parcel.createTypedArrayList(ConversationTypeFilter.CREATOR), (ConversationListOption) _Parcel.readTypedObject(parcel, ConversationListOption.CREATOR), IProgressResultCallback.Stub.asInterface(parcel.readStrongBinder()));
                    parcel2.writeNoException();
                    return true;
                case 56:
                    getUnreadMentionMeConversationList((GetUnreadMentionMeConversationListParams) _Parcel.readTypedObject(parcel, GetUnreadMentionMeConversationListParams.CREATOR), IProgressResultCallback.Stub.asInterface(parcel.readStrongBinder()));
                    parcel2.writeNoException();
                    return true;
                case 57:
                    removeConversation(parcel.readInt(), parcel.readString(), parcel.readString(), IBooleanCallback.Stub.asInterface(parcel.readStrongBinder()));
                    parcel2.writeNoException();
                    return true;
                case 58:
                    removeConversations(parcel.createTypedArrayList(ConversationIdentifier.CREATOR), IBooleanCallback.Stub.asInterface(parcel.readStrongBinder()));
                    parcel2.writeNoException();
                    return true;
                case 59:
                    batchDeleteConversations((ConversationBatchDeletionParams) _Parcel.readTypedObject(parcel, ConversationBatchDeletionParams.CREATOR), IOperationCallback.Stub.asInterface(parcel.readStrongBinder()));
                    parcel2.writeNoException();
                    return true;
                case 60:
                    getConversationNotificationStatus(parcel.readInt(), parcel.readString(), parcel.readString(), ILongCallback.Stub.asInterface(parcel.readStrongBinder()));
                    parcel2.writeNoException();
                    return true;
                case 61:
                    return onTransact$setConversationNotificationStatus$(parcel, parcel2);
                case 62:
                    return onTransact$setConversationTopStatus$(parcel, parcel2);
                case 63:
                    setConversationsTopStatus(parcel.createTypedArrayList(ConversationIdentifier.CREATOR), parcel.readInt() != 0, parcel.readInt() != 0, IBooleanCallback.Stub.asInterface(parcel.readStrongBinder()));
                    parcel2.writeNoException();
                    return true;
                case 64:
                    clearConversations(parcel.readString(), parcel.createIntArray(), IBooleanCallback.Stub.asInterface(parcel.readStrongBinder()));
                    parcel2.writeNoException();
                    return true;
                case 65:
                    return onTransact$setNotificationQuietHours$(parcel, parcel2);
                case 66:
                    removeNotificationQuietHours(IOperationCallback.Stub.asInterface(parcel.readStrongBinder()));
                    parcel2.writeNoException();
                    return true;
                case 67:
                    getNotificationQuietHours(IGetNotificationQuietHoursCallback.Stub.asInterface(parcel.readStrongBinder()));
                    parcel2.writeNoException();
                    return true;
                case 68:
                    return onTransact$updateConversationInfo$(parcel, parcel2);
                case 69:
                    getUnreadConversationListOfTypesByBatch(parcel.createIntArray(), parcel.readInt(), IProgressResultCallback.Stub.asInterface(parcel.readStrongBinder()));
                    parcel2.writeNoException();
                    return true;
                case 70:
                    setConversationsToTop(parcel.createTypedArrayList(ConversationIdentifier.CREATOR), parcel.readInt() != 0, (ConversationTopOption) _Parcel.readTypedObject(parcel, ConversationTopOption.CREATOR), IBooleanCallback.Stub.asInterface(parcel.readStrongBinder()));
                    parcel2.writeNoException();
                    return true;
                case 71:
                    uploadMedia((Message) _Parcel.readTypedObject(parcel, Message.CREATOR), IUploadCallback.Stub.asInterface(parcel.readStrongBinder()));
                    parcel2.writeNoException();
                    return true;
                case 72:
                    downloadMedia((Conversation) _Parcel.readTypedObject(parcel, Conversation.CREATOR), parcel.readInt(), parcel.readString(), IDownloadMediaCallback.Stub.asInterface(parcel.readStrongBinder()));
                    parcel2.writeNoException();
                    return true;
                case 73:
                    downloadMediaMessage((Message) _Parcel.readTypedObject(parcel, Message.CREATOR), IDownloadMediaMessageCallback.Stub.asInterface(parcel.readStrongBinder()));
                    parcel2.writeNoException();
                    return true;
                case 74:
                    return onTransact$downloadMediaFile$(parcel, parcel2);
                case 75:
                    cancelSendMediaMessage((Message) _Parcel.readTypedObject(parcel, Message.CREATOR), IOperationCallback.Stub.asInterface(parcel.readStrongBinder()));
                    parcel2.writeNoException();
                    return true;
                case 76:
                    cancelDownloadMediaMessage((Message) _Parcel.readTypedObject(parcel, Message.CREATOR), IOperationCallback.Stub.asInterface(parcel.readStrongBinder()));
                    parcel2.writeNoException();
                    return true;
                case 77:
                    pauseTransferMediaMessage((Message) _Parcel.readTypedObject(parcel, Message.CREATOR), IOperationCallback.Stub.asInterface(parcel.readStrongBinder()));
                    parcel2.writeNoException();
                    return true;
                case 78:
                    pauseTransferMediaFile(parcel.readString(), IOperationCallback.Stub.asInterface(parcel.readStrongBinder()));
                    parcel2.writeNoException();
                    return true;
                case 79:
                    boolean fileDownloadingStatus = getFileDownloadingStatus(parcel.readString());
                    parcel2.writeNoException();
                    parcel2.writeInt(fileDownloadingStatus ? 1 : 0);
                    return true;
                case 80:
                    getDownloadInfo(parcel.readString(), IResultCallback.Stub.asInterface(parcel.readStrongBinder()));
                    parcel2.writeNoException();
                    return true;
                case 81:
                    supportResumeBrokenTransfer(parcel.readString(), IBooleanCallback.Stub.asInterface(parcel.readStrongBinder()));
                    parcel2.writeNoException();
                    return true;
                case 82:
                    cancelAllDownloadMediaMessage(IOperationCallback.Stub.asInterface(parcel.readStrongBinder()));
                    parcel2.writeNoException();
                    return true;
                case 83:
                    long deltaTime = getDeltaTime();
                    parcel2.writeNoException();
                    parcel2.writeLong(deltaTime);
                    return true;
                case 84:
                    return onTransact$recallMessage$(parcel, parcel2);
                case 85:
                    addToBlacklist(parcel.readString(), IOperationCallback.Stub.asInterface(parcel.readStrongBinder()));
                    parcel2.writeNoException();
                    return true;
                case 86:
                    removeFromBlacklist(parcel.readString(), IOperationCallback.Stub.asInterface(parcel.readStrongBinder()));
                    parcel2.writeNoException();
                    return true;
                case 87:
                    getTextMessageDraft((Conversation) _Parcel.readTypedObject(parcel, Conversation.CREATOR), IStringCallback.Stub.asInterface(parcel.readStrongBinder()));
                    parcel2.writeNoException();
                    return true;
                case 88:
                    saveTextMessageDraft((Conversation) _Parcel.readTypedObject(parcel, Conversation.CREATOR), parcel.readString(), IBooleanCallback.Stub.asInterface(parcel.readStrongBinder()));
                    parcel2.writeNoException();
                    return true;
                case 89:
                    clearTextMessageDraft((Conversation) _Parcel.readTypedObject(parcel, Conversation.CREATOR), IBooleanCallback.Stub.asInterface(parcel.readStrongBinder()));
                    parcel2.writeNoException();
                    return true;
                case 90:
                    getBlacklist(IStringCallback.Stub.asInterface(parcel.readStrongBinder()));
                    parcel2.writeNoException();
                    return true;
                case 91:
                    getBlacklistStatus(parcel.readString(), IIntegerCallback.Stub.asInterface(parcel.readStrongBinder()));
                    parcel2.writeNoException();
                    return true;
                case 92:
                    getMediaUploadAuthorInfo(parcel.readString(), parcel.readString(), IResultCallback.Stub.asInterface(parcel.readStrongBinder()));
                    parcel2.writeNoException();
                    return true;
                case 93:
                    return onTransact$updateMessageReceiptStatus$(parcel, parcel2);
                case 94:
                    return onTransact$clearUnreadByReceipt$(parcel, parcel2);
                case 95:
                    long sendTimeByMessageId = getSendTimeByMessageId(parcel.readInt());
                    parcel2.writeNoException();
                    parcel2.writeLong(sendTimeByMessageId);
                    return true;
                case 96:
                    getVoIPKey(parcel.readInt(), parcel.readString(), parcel.readString(), IStringCallback.Stub.asInterface(parcel.readStrongBinder()));
                    parcel2.writeNoException();
                    return true;
                case 97:
                    String voIPCallInfo = getVoIPCallInfo();
                    parcel2.writeNoException();
                    parcel2.writeString(voIPCallInfo);
                    return true;
                case 98:
                    boolean zIsGzipEnabled = isGzipEnabled();
                    parcel2.writeNoException();
                    parcel2.writeInt(zIsGzipEnabled ? 1 : 0);
                    return true;
                case 99:
                    String currentUserId = getCurrentUserId();
                    parcel2.writeNoException();
                    parcel2.writeString(currentUserId);
                    return true;
                case 100:
                    String navPreferenceValue = getNavPreferenceValue(parcel.readString());
                    parcel2.writeNoException();
                    parcel2.writeString(navPreferenceValue);
                    return true;
                case 101:
                    requestNav(parcel.readString(), parcel.readString(), parcel.readInt() != 0, parcel.readInt());
                    parcel2.writeNoException();
                    return true;
                case 102:
                    addNaviObserver(INavigationObserver.Stub.asInterface(parcel.readStrongBinder()));
                    parcel2.writeNoException();
                    return true;
                case 103:
                    setInitOption((InitOption) _Parcel.readTypedObject(parcel, InitOption.CREATOR));
                    parcel2.writeNoException();
                    return true;
                case 104:
                    boolean messageContent = setMessageContent(parcel.readInt(), parcel.createByteArray(), parcel.readString(), parcel.readString());
                    parcel2.writeNoException();
                    parcel2.writeInt(messageContent ? 1 : 0);
                    return true;
                case 105:
                    return onTransact$getUnreadMentionedMessages$(parcel, parcel2);
                case 106:
                    boolean zUpdateReadReceiptRequestInfo = updateReadReceiptRequestInfo(parcel.readString(), parcel.readString());
                    parcel2.writeNoException();
                    parcel2.writeInt(zUpdateReadReceiptRequestInfo ? 1 : 0);
                    return true;
                case 107:
                    registerCmdMsgType(parcel.readString());
                    parcel2.writeNoException();
                    return true;
                case 108:
                    registerCmdMsgTypes(parcel.createStringArrayList());
                    parcel2.writeNoException();
                    return true;
                case 109:
                    registerDeleteMessageType(parcel.createStringArrayList());
                    parcel2.writeNoException();
                    return true;
                case 110:
                    return onTransact$searchMessagesForChannels$(parcel, parcel2);
                case 111:
                    return onTransact$searchMessagesByUserForChannels$(parcel, parcel2);
                case 112:
                    return onTransact$searchMessagesByUserForAllChannel$(parcel, parcel2);
                case 113:
                    return onTransact$searchMessages$(parcel, parcel2);
                case 114:
                    return onTransact$searchMessagesByUser$(parcel, parcel2);
                case 115:
                    return onTransact$searchMessagesByTimestamp$(parcel, parcel2);
                case 116:
                    return onTransact$searchMessagesByContent$(parcel, parcel2);
                case 117:
                    return onTransact$searchConversations$(parcel, parcel2);
                case 118:
                    searchMessagesWithParams((SearchMessageParams) _Parcel.readTypedObject(parcel, SearchMessageParams.CREATOR), IProgressExResultCallback.Stub.asInterface(parcel.readStrongBinder()));
                    parcel2.writeNoException();
                    return true;
                case 119:
                    return onTransact$getMatchedMessages$(parcel, parcel2);
                case 120:
                    getVendorToken(IStringCallback.Stub.asInterface(parcel.readStrongBinder()));
                    parcel2.writeNoException();
                    return true;
                case 121:
                    return onTransact$writeFwLog$(parcel, parcel2);
                case 122:
                    setLogListener(IStringCallback.Stub.asInterface(parcel.readStrongBinder()));
                    parcel2.writeNoException();
                    return true;
                case 123:
                    getOfflineMessageDuration(IStringCallback.Stub.asInterface(parcel.readStrongBinder()));
                    parcel2.writeNoException();
                    return true;
                case 124:
                    setOfflineMessageDuration(parcel.readString(), ILongCallback.Stub.asInterface(parcel.readStrongBinder()));
                    parcel2.writeNoException();
                    return true;
                case 125:
                    switchAppKey(parcel.readString(), parcel.readString());
                    parcel2.writeNoException();
                    return true;
                case 126:
                    getTheFirstUnreadMessage(parcel.readInt(), parcel.readString(), parcel.readString(), IResultCallback.Stub.asInterface(parcel.readStrongBinder()));
                    parcel2.writeNoException();
                    return true;
                case TRANSACTION_setMessageReadTime /* 127 */:
                    setMessageReadTime(parcel.readLong(), parcel.readLong(), IBooleanCallback.Stub.asInterface(parcel.readStrongBinder()));
                    parcel2.writeNoException();
                    return true;
                case 128:
                    cancelSDKHeartBeat();
                    parcel2.writeNoException();
                    return true;
                case 129:
                    sendPing();
                    parcel2.writeNoException();
                    return true;
                case 130:
                    setUserPolicy(parcel.readInt() != 0);
                    parcel2.writeNoException();
                    return true;
                case 131:
                    setReconnectKickEnable(parcel.readInt() != 0);
                    parcel2.writeNoException();
                    return true;
                case TRANSACTION_getVideoLimitTime /* 132 */:
                    int videoLimitTime = getVideoLimitTime();
                    parcel2.writeNoException();
                    parcel2.writeInt(videoLimitTime);
                    return true;
                case 133:
                    int gIFLimitSize = getGIFLimitSize();
                    parcel2.writeNoException();
                    parcel2.writeInt(gIFLimitSize);
                    return true;
                case 134:
                    String minioOSSAddr = getMinioOSSAddr();
                    parcel2.writeNoException();
                    parcel2.writeString(minioOSSAddr);
                    return true;
                case 135:
                    setUserProfileListener(UserProfileSettingListener.Stub.asInterface(parcel.readStrongBinder()));
                    parcel2.writeNoException();
                    return true;
                case 136:
                    setConversationStatusListener(ConversationStatusListener.Stub.asInterface(parcel.readStrongBinder()));
                    parcel2.writeNoException();
                    return true;
                case TRANSACTION_setConversationListener /* 137 */:
                    setConversationListener(IConversationListener.Stub.asInterface(parcel.readStrongBinder()));
                    parcel2.writeNoException();
                    return true;
                case 138:
                    initHttpDns();
                    parcel2.writeNoException();
                    return true;
                case TRANSACTION_solveServerHosts /* 139 */:
                    solveServerHosts(parcel.readString(), ISolveServerHostsCallBack.Stub.asInterface(parcel.readStrongBinder()));
                    parcel2.writeNoException();
                    return true;
                case TRANSACTION_isDnsEnabled /* 140 */:
                    boolean zIsDnsEnabled = isDnsEnabled();
                    parcel2.writeNoException();
                    parcel2.writeInt(zIsDnsEnabled ? 1 : 0);
                    return true;
                case TRANSACTION_isGROpened /* 141 */:
                    boolean zIsGROpened = isGROpened();
                    parcel2.writeNoException();
                    parcel2.writeInt(zIsGROpened ? 1 : 0);
                    return true;
                case 142:
                    boolean zUnreadCountDroveByServer = unreadCountDroveByServer();
                    parcel2.writeNoException();
                    parcel2.writeInt(zUnreadCountDroveByServer ? 1 : 0);
                    return true;
                case TRANSACTION_sendRTCDirectionalMessage /* 143 */:
                    return onTransact$sendRTCDirectionalMessage$(parcel, parcel2);
                case TRANSACTION_notifyAppBackgroundChanged /* 144 */:
                    notifyAppBackgroundChanged(parcel.readInt() != 0);
                    parcel2.writeNoException();
                    return true;
                case TRANSACTION_notifyAppNetworkChanged /* 145 */:
                    notifyAppNetworkChanged();
                    parcel2.writeNoException();
                    return true;
                case TRANSACTION_updateMessageExpansion /* 146 */:
                    updateMessageExpansion(parcel.readHashMap(getClass().getClassLoader()), parcel.readString(), IOperationCallback.Stub.asInterface(parcel.readStrongBinder()));
                    parcel2.writeNoException();
                    return true;
                case TRANSACTION_updateUltraGroupMessageExpansion /* 147 */:
                    updateUltraGroupMessageExpansion(parcel.readHashMap(getClass().getClassLoader()), parcel.readString(), IOperationCallback.Stub.asInterface(parcel.readStrongBinder()));
                    parcel2.writeNoException();
                    return true;
                case 148:
                    removeMessageExpansion(parcel.createStringArrayList(), parcel.readString(), IOperationCallback.Stub.asInterface(parcel.readStrongBinder()));
                    parcel2.writeNoException();
                    return true;
                case 149:
                    setMessageExpansionListener(IMessageExpansionListener.Stub.asInterface(parcel.readStrongBinder()));
                    parcel2.writeNoException();
                    return true;
                case TRANSACTION_SetRTCHeartbeatListener /* 150 */:
                    SetRTCHeartbeatListener(IRTCHeartbeatListenerEx.Stub.asInterface(parcel.readStrongBinder()));
                    parcel2.writeNoException();
                    return true;
                case 151:
                    SendRTCHeartbeat(parcel.createStringArray(), parcel.readInt());
                    parcel2.writeNoException();
                    return true;
                case TRANSACTION_doMethod /* 152 */:
                    Map mapDoMethod = doMethod(parcel.readString(), parcel.readString(), parcel.readHashMap(getClass().getClassLoader()));
                    parcel2.writeNoException();
                    parcel2.writeMap(mapDoMethod);
                    return true;
                case 153:
                    registerModule(parcel.readHashMap(getClass().getClassLoader()));
                    parcel2.writeNoException();
                    return true;
                case 154:
                    boolean zBatchInsertMessage = batchInsertMessage(parcel.createTypedArrayList(Message.CREATOR), parcel.readInt() != 0);
                    parcel2.writeNoException();
                    parcel2.writeInt(zBatchInsertMessage ? 1 : 0);
                    return true;
                case TRANSACTION_addTag /* 155 */:
                    addTag((TagInfo) _Parcel.readTypedObject(parcel, TagInfo.CREATOR), IOperationCallback.Stub.asInterface(parcel.readStrongBinder()));
                    parcel2.writeNoException();
                    return true;
                case TRANSACTION_removeTag /* 156 */:
                    removeTag(parcel.readString(), IOperationCallback.Stub.asInterface(parcel.readStrongBinder()));
                    parcel2.writeNoException();
                    return true;
                case 157:
                    updateTag((TagInfo) _Parcel.readTypedObject(parcel, TagInfo.CREATOR), IOperationCallback.Stub.asInterface(parcel.readStrongBinder()));
                    parcel2.writeNoException();
                    return true;
                case 158:
                    getTags(IProgressResultCallback.Stub.asInterface(parcel.readStrongBinder()));
                    parcel2.writeNoException();
                    return true;
                case 159:
                    getTagsFromConversation((ConversationIdentifier) _Parcel.readTypedObject(parcel, ConversationIdentifier.CREATOR), IProgressResultCallback.Stub.asInterface(parcel.readStrongBinder()));
                    parcel2.writeNoException();
                    return true;
                case 160:
                    getConversationTopStatusInTag((ConversationIdentifier) _Parcel.readTypedObject(parcel, ConversationIdentifier.CREATOR), parcel.readString(), IBooleanCallback.Stub.asInterface(parcel.readStrongBinder()));
                    parcel2.writeNoException();
                    return true;
                case 161:
                    addConversationsToTag(parcel.readString(), parcel.createTypedArrayList(ConversationIdentifier.CREATOR), IOperationCallback.Stub.asInterface(parcel.readStrongBinder()));
                    parcel2.writeNoException();
                    return true;
                case 162:
                    removeConversationsFromTag(parcel.readString(), parcel.createTypedArrayList(ConversationIdentifier.CREATOR), IOperationCallback.Stub.asInterface(parcel.readStrongBinder()));
                    parcel2.writeNoException();
                    return true;
                case 163:
                    removeTagsFromConversation((ConversationIdentifier) _Parcel.readTypedObject(parcel, ConversationIdentifier.CREATOR), parcel.createStringArrayList(), IOperationCallback.Stub.asInterface(parcel.readStrongBinder()));
                    parcel2.writeNoException();
                    return true;
                case TRANSACTION_getConversationsFromTagByPage /* 164 */:
                    getConversationsFromTagByPage(parcel.readString(), parcel.readLong(), parcel.readInt(), IProgressResultCallback.Stub.asInterface(parcel.readStrongBinder()));
                    parcel2.writeNoException();
                    return true;
                case 165:
                    getUntaggedConversationListByPage(parcel.readLong(), parcel.readInt(), parcel.readInt() != 0, IProgressResultCallback.Stub.asInterface(parcel.readStrongBinder()));
                    parcel2.writeNoException();
                    return true;
                case 166:
                    getUnreadCountByTag(parcel.readString(), parcel.readInt() != 0, IIntegerCallback.Stub.asInterface(parcel.readStrongBinder()));
                    parcel2.writeNoException();
                    return true;
                case 167:
                    setConversationToTopInTag(parcel.readString(), (ConversationIdentifier) _Parcel.readTypedObject(parcel, ConversationIdentifier.CREATOR), parcel.readInt() != 0, IOperationCallback.Stub.asInterface(parcel.readStrongBinder()));
                    parcel2.writeNoException();
                    return true;
                case TRANSACTION_getCachedReadReceiptVersion /* 168 */:
                    int cachedReadReceiptVersion = getCachedReadReceiptVersion();
                    parcel2.writeNoException();
                    parcel2.writeInt(cachedReadReceiptVersion);
                    return true;
                case 169:
                    sendReadReceiptMessage(parcel.readString(), parcel.readString(), parcel.createStringArray(), ISendReadReceiptMessageCallback.Stub.asInterface(parcel.readStrongBinder()));
                    parcel2.writeNoException();
                    return true;
                case TRANSACTION_getMessageReadUserList /* 170 */:
                    getMessageReadUserList(parcel.readString(), parcel.readString(), parcel.readString(), IGetMessageReaderCallback.Stub.asInterface(parcel.readStrongBinder()));
                    parcel2.writeNoException();
                    return true;
                case TRANSACTION_uploadSDKVersion /* 171 */:
                    uploadSDKVersion(parcel.readString(), parcel.readString());
                    parcel2.writeNoException();
                    return true;
                case 172:
                    return onTransact$SendRTCSignaling$(parcel, parcel2);
                case TRANSACTION_CancelRTCSignaling /* 173 */:
                    int iCancelRTCSignaling = CancelRTCSignaling(parcel.createIntArray());
                    parcel2.writeNoException();
                    parcel2.writeInt(iCancelRTCSignaling);
                    return true;
                case TRANSACTION_SetRTCRoomEventListener /* 174 */:
                    SetRTCRoomEventListener(IRTCRoomEventListener.Stub.asInterface(parcel.readStrongBinder()));
                    parcel2.writeNoException();
                    return true;
                case TRANSACTION_getTopStatus /* 175 */:
                    getTopStatus(parcel.readString(), parcel.readInt(), parcel.readString(), IBooleanCallback.Stub.asInterface(parcel.readStrongBinder()));
                    parcel2.writeNoException();
                    return true;
                case 176:
                    return onTransact$getUnreadCountByObjectName$(parcel, parcel2);
                case 177:
                    clearMessagesUnreadStatusByTag(parcel.readString(), IBooleanCallback.Stub.asInterface(parcel.readStrongBinder()));
                    parcel2.writeNoException();
                    return true;
                case 178:
                    clearConversationsByTag(parcel.readString(), parcel.readInt() != 0, IBooleanCallback.Stub.asInterface(parcel.readStrongBinder()));
                    parcel2.writeNoException();
                    return true;
                case TRANSACTION_getPrivateMessageDeliverTime /* 179 */:
                    getPrivateMessageDeliverTime(parcel.readString(), parcel.readString(), ILongCallback.Stub.asInterface(parcel.readStrongBinder()));
                    parcel2.writeNoException();
                    return true;
                case 180:
                    getGroupMessageDeliverList(parcel.readString(), parcel.readString(), parcel.readString(), IGetGroupMessageDeliverCallback.Stub.asInterface(parcel.readStrongBinder()));
                    parcel2.writeNoException();
                    return true;
                case 181:
                    setMessageDeliverListener(IMessageDeliverListener.Stub.asInterface(parcel.readStrongBinder()));
                    parcel2.writeNoException();
                    return true;
                case 182:
                    long messageDeliverTime = getMessageDeliverTime(parcel.readString());
                    parcel2.writeNoException();
                    parcel2.writeLong(messageDeliverTime);
                    return true;
                case 183:
                    forceReconnect(IConnectStringCallback.Stub.asInterface(parcel.readStrongBinder()));
                    parcel2.writeNoException();
                    return true;
                case 184:
                    getUltraGroupMentionCount(parcel.readString(), IIntegerCallback.Stub.asInterface(parcel.readStrongBinder()));
                    parcel2.writeNoException();
                    return true;
                case 185:
                    syncUltraGroupReadStatus(parcel.readString(), parcel.readString(), parcel.readLong(), IOperationCallback.Stub.asInterface(parcel.readStrongBinder()));
                    parcel2.writeNoException();
                    return true;
                case TRANSACTION_sendUltraGroupTypingStatus /* 186 */:
                    sendUltraGroupTypingStatus(parcel.readString(), parcel.readString(), parcel.readInt(), IOperationCallback.Stub.asInterface(parcel.readStrongBinder()));
                    parcel2.writeNoException();
                    return true;
                case 187:
                    deleteUltraGroupMessagesForAllChannel(parcel.readString(), parcel.readLong(), IBooleanCallback.Stub.asInterface(parcel.readStrongBinder()));
                    parcel2.writeNoException();
                    return true;
                case 188:
                    deleteUltraGroupMessages(parcel.readString(), parcel.readString(), parcel.readLong(), IBooleanCallback.Stub.asInterface(parcel.readStrongBinder()));
                    parcel2.writeNoException();
                    return true;
                case 189:
                    deleteRemoteUltraGroupMessages(parcel.readString(), parcel.readString(), parcel.readLong(), IOperationCallback.Stub.asInterface(parcel.readStrongBinder()));
                    parcel2.writeNoException();
                    return true;
                case TRANSACTION_modifyUltraGroupMessage /* 190 */:
                    modifyUltraGroupMessage(parcel.readString(), parcel.createByteArray(), parcel.createStringArrayList(), IOperationCallback.Stub.asInterface(parcel.readStrongBinder()));
                    parcel2.writeNoException();
                    return true;
                case TRANSACTION_removeUltraMessageExpansion /* 191 */:
                    removeUltraMessageExpansion(parcel.createStringArrayList(), parcel.readString(), IOperationCallback.Stub.asInterface(parcel.readStrongBinder()));
                    parcel2.writeNoException();
                    return true;
                case 192:
                    getBatchRemoteUltraGroupMessages(parcel.createTypedArrayList(Message.CREATOR), IGetBatchRemoteUltraGroupMessageCallback.Stub.asInterface(parcel.readStrongBinder()));
                    parcel2.writeNoException();
                    return true;
                case 193:
                    getConversationListForAllChannel(parcel.readInt(), parcel.readString(), parcel.readInt(), IProgressResultCallback.Stub.asInterface(parcel.readStrongBinder()));
                    parcel2.writeNoException();
                    return true;
                case TRANSACTION_getUltraGroupUnreadCount /* 194 */:
                    getUltraGroupUnreadCount(parcel.readString(), IIntegerCallback.Stub.asInterface(parcel.readStrongBinder()));
                    parcel2.writeNoException();
                    return true;
                case TRANSACTION_getUltraGroupAllUnreadCount /* 195 */:
                    getUltraGroupAllUnreadCount(IIntegerCallback.Stub.asInterface(parcel.readStrongBinder()));
                    parcel2.writeNoException();
                    return true;
                case TRANSACTION_getUltraGroupAllUnreadMentionedCount /* 196 */:
                    getUltraGroupAllUnreadMentionedCount(IIntegerCallback.Stub.asInterface(parcel.readStrongBinder()));
                    parcel2.writeNoException();
                    return true;
                case TRANSACTION_syncRcConfiguration /* 197 */:
                    syncRcConfiguration((RCConfiguration) _Parcel.readTypedObject(parcel, RCConfiguration.CREATOR));
                    parcel2.writeNoException();
                    return true;
                case 198:
                    TranslationInfo translationInfo = getTranslationInfo(parcel.readInt(), parcel.readString());
                    parcel2.writeNoException();
                    _Parcel.writeTypedObject(parcel2, translationInfo, 1);
                    return true;
                case 199:
                    saveMessageTranslation(parcel.readInt(), parcel.readString(), parcel.readString());
                    parcel2.writeNoException();
                    return true;
                case 200:
                    boolean zIsSupportTranslation = isSupportTranslation();
                    parcel2.writeNoException();
                    parcel2.writeInt(zIsSupportTranslation ? 1 : 0);
                    return true;
                case 201:
                    String aiAddress = getAiAddress();
                    parcel2.writeNoException();
                    parcel2.writeString(aiAddress);
                    return true;
                case TRANSACTION_isOpenSessionConversation /* 202 */:
                    boolean zIsOpenSessionConversation = isOpenSessionConversation();
                    parcel2.writeNoException();
                    parcel2.writeInt(zIsOpenSessionConversation ? 1 : 0);
                    return true;
                case TRANSACTION_getSlowTaskConfig /* 203 */:
                    SlowTaskConfig slowTaskConfig = getSlowTaskConfig();
                    parcel2.writeNoException();
                    _Parcel.writeTypedObject(parcel2, slowTaskConfig, 1);
                    return true;
                case TRANSACTION_getConversationChannelNotificationLevel /* 204 */:
                    getConversationChannelNotificationLevel(parcel.readInt(), parcel.readString(), parcel.readString(), ILongCallback.Stub.asInterface(parcel.readStrongBinder()));
                    parcel2.writeNoException();
                    return true;
                case TRANSACTION_setConversationNotificationLevel /* 205 */:
                    setConversationNotificationLevel(parcel.readInt(), parcel.readString(), parcel.readInt(), IOperationCallback.Stub.asInterface(parcel.readStrongBinder()));
                    parcel2.writeNoException();
                    return true;
                case TRANSACTION_setConversationsNotificationLevel /* 206 */:
                    setConversationsNotificationLevel(parcel.createTypedArrayList(ConversationIdentifier.CREATOR), parcel.readInt(), IOperationCallback.Stub.asInterface(parcel.readStrongBinder()));
                    parcel2.writeNoException();
                    return true;
                case TRANSACTION_setConversationTypeNotificationLevel /* 207 */:
                    setConversationTypeNotificationLevel(parcel.readInt(), parcel.readInt(), IOperationCallback.Stub.asInterface(parcel.readStrongBinder()));
                    parcel2.writeNoException();
                    return true;
                case TRANSACTION_getConversationNotificationLevel /* 208 */:
                    getConversationNotificationLevel(parcel.readInt(), parcel.readString(), ILongCallback.Stub.asInterface(parcel.readStrongBinder()));
                    parcel2.writeNoException();
                    return true;
                case TRANSACTION_getConversationTypeNotificationLevel /* 209 */:
                    getConversationTypeNotificationLevel(parcel.readInt(), ILongCallback.Stub.asInterface(parcel.readStrongBinder()));
                    parcel2.writeNoException();
                    return true;
                case TRANSACTION_getUltraGroupConversationDefaultNotificationLevel /* 210 */:
                    getUltraGroupConversationDefaultNotificationLevel(parcel.readString(), ILongCallback.Stub.asInterface(parcel.readStrongBinder()));
                    parcel2.writeNoException();
                    return true;
                case TRANSACTION_getUltraGroupConversationChannelDefaultNotificationLevel /* 211 */:
                    getUltraGroupConversationChannelDefaultNotificationLevel(parcel.readString(), parcel.readString(), ILongCallback.Stub.asInterface(parcel.readStrongBinder()));
                    parcel2.writeNoException();
                    return true;
                case TRANSACTION_setUltraGroupConversationDefaultNotificationLevel /* 212 */:
                    setUltraGroupConversationDefaultNotificationLevel(parcel.readString(), parcel.readInt(), IOperationCallback.Stub.asInterface(parcel.readStrongBinder()));
                    parcel2.writeNoException();
                    return true;
                case TRANSACTION_setUltraGroupConversationChannelDefaultNotificationLevel /* 213 */:
                    setUltraGroupConversationChannelDefaultNotificationLevel(parcel.readString(), parcel.readString(), parcel.readInt(), IOperationCallback.Stub.asInterface(parcel.readStrongBinder()));
                    parcel2.writeNoException();
                    return true;
                case TRANSACTION_getConversationListWithAllChannel /* 214 */:
                    getConversationListWithAllChannel(parcel.createIntArray(), parcel.readInt(), IProgressResultCallback.Stub.asInterface(parcel.readStrongBinder()));
                    parcel2.writeNoException();
                    return true;
                case TRANSACTION_getConversationListWithAllChannelByPage /* 215 */:
                    return onTransact$getConversationListWithAllChannelByPage$(parcel, parcel2);
                case TRANSACTION_searchMessageForAllChannel /* 216 */:
                    return onTransact$searchMessageForAllChannel$(parcel, parcel2);
                case TRANSACTION_searchMessageByTimestampForAllChannel /* 217 */:
                    return onTransact$searchMessageByTimestampForAllChannel$(parcel, parcel2);
                case TRANSACTION_searchConversationForAllChannel /* 218 */:
                    searchConversationForAllChannel(parcel.readString(), parcel.createIntArray(), parcel.createStringArray(), IProgressResultCallback.Stub.asInterface(parcel.readStrongBinder()));
                    parcel2.writeNoException();
                    return true;
                case TRANSACTION_getUltraGroupChannelList /* 219 */:
                    getUltraGroupChannelList(parcel.readString(), parcel.readInt(), parcel.readInt(), IProgressResultCallback.Stub.asInterface(parcel.readStrongBinder()));
                    parcel2.writeNoException();
                    return true;
                case TRANSACTION_setRLogLevel /* 220 */:
                    setRLogLevel(parcel.readInt());
                    parcel2.writeNoException();
                    return true;
                case TRANSACTION_getLevelUnreadCount /* 221 */:
                    getLevelUnreadCount(parcel.createIntArray(), parcel.createIntArray(), IIntegerCallback.Stub.asInterface(parcel.readStrongBinder()));
                    parcel2.writeNoException();
                    return true;
                case 222:
                    getUnreadMentionedCount(parcel.createIntArray(), parcel.createIntArray(), IIntegerCallback.Stub.asInterface(parcel.readStrongBinder()));
                    parcel2.writeNoException();
                    return true;
                case 223:
                    getUltraGroupUnreadCountByLevels(parcel.readString(), parcel.createIntArray(), IIntegerCallback.Stub.asInterface(parcel.readStrongBinder()));
                    parcel2.writeNoException();
                    return true;
                case 224:
                    getUltraGroupUnreadMentionedCount(parcel.readString(), parcel.createIntArray(), IIntegerCallback.Stub.asInterface(parcel.readStrongBinder()));
                    parcel2.writeNoException();
                    return true;
                case TRANSACTION_getUltraGroupUnreadMentionedDigests /* 225 */:
                    return onTransact$getUltraGroupUnreadMentionedDigests$(parcel, parcel2);
                case TRANSACTION_getBatchLocalMessage /* 226 */:
                    return onTransact$getBatchLocalMessage$(parcel, parcel2);
                case TRANSACTION_sendGroupCallSignalInfo /* 227 */:
                    sendGroupCallSignalInfo(parcel.readString(), parcel.readString(), parcel.readString(), IGroupCallSignalCallBack.Stub.asInterface(parcel.readStrongBinder()));
                    parcel2.writeNoException();
                    return true;
                case TRANSACTION_setGroupCallSignalListener /* 228 */:
                    setGroupCallSignalListener(IGroupCallSignalListener.Stub.asInterface(parcel.readStrongBinder()));
                    parcel2.writeNoException();
                    return true;
                case TRANSACTION_setIMProxy /* 229 */:
                    setIMProxy((RCIMProxy) _Parcel.readTypedObject(parcel, RCIMProxy.CREATOR));
                    parcel2.writeNoException();
                    return true;
                case TRANSACTION_setCheckDuplicateMessage /* 230 */:
                    setCheckDuplicateMessage(parcel.readInt() != 0);
                    parcel2.writeNoException();
                    return true;
                case TRANSACTION_setUltraGroupEventListener /* 231 */:
                    setUltraGroupEventListener(ReceiveUltraGroupEventListener.Stub.asInterface(parcel.readStrongBinder()));
                    parcel2.writeNoException();
                    return true;
                case TRANSACTION_getUltraGroupConversationUnreadInfoList /* 232 */:
                    getUltraGroupConversationUnreadInfoList(parcel.createStringArray(), parcel.readInt(), IProgressResultCallback.Stub.asInterface(parcel.readStrongBinder()));
                    parcel2.writeNoException();
                    return true;
                case TRANSACTION_getUltraGroupMessageCountByTimeRange /* 233 */:
                    return onTransact$getUltraGroupMessageCountByTimeRange$(parcel, parcel2);
                case TRANSACTION_getConversationMessageCountByTimeRange /* 234 */:
                    return onTransact$getConversationMessageCountByTimeRange$(parcel, parcel2);
                case TRANSACTION_sendReadReceiptMessageV4 /* 235 */:
                    return onTransact$sendReadReceiptMessageV4$(parcel, parcel2);
                case TRANSACTION_getMessageReadReceipt /* 236 */:
                    getMessageReadReceipt(parcel.readString(), parcel.readString(), parcel.readString(), IGetMessageReaderV4Callback.Stub.asInterface(parcel.readStrongBinder()));
                    parcel2.writeNoException();
                    return true;
                case TRANSACTION_updateConversationReadTime /* 237 */:
                    return onTransact$updateConversationReadTime$(parcel, parcel2);
                case TRANSACTION_getContinuousMessages /* 238 */:
                    getContinuousMessages((Conversation) _Parcel.readTypedObject(parcel, Conversation.CREATOR), (RemoteHistoryMsgOption) _Parcel.readTypedObject(parcel, RemoteHistoryMsgOption.CREATOR), IResultCallbackEx.Stub.asInterface(parcel.readStrongBinder()));
                    parcel2.writeNoException();
                    return true;
                case TRANSACTION_subscribeEvent /* 239 */:
                    subscribeEvent((SubscribeEventRequest) _Parcel.readTypedObject(parcel, SubscribeEventRequest.CREATOR), ISubscribeEventCallback.Stub.asInterface(parcel.readStrongBinder()));
                    parcel2.writeNoException();
                    return true;
                case 240:
                    unSubscribeEvent((SubscribeEventRequest) _Parcel.readTypedObject(parcel, SubscribeEventRequest.CREATOR), ISubscribeEventCallback.Stub.asInterface(parcel.readStrongBinder()));
                    parcel2.writeNoException();
                    return true;
                case TRANSACTION_getSubscribeUserList /* 241 */:
                    getSubscribeUserList((SubscribeEventRequest) _Parcel.readTypedObject(parcel, SubscribeEventRequest.CREATOR), parcel.readInt(), parcel.readInt(), IProgressResultCallback.Stub.asInterface(parcel.readStrongBinder()));
                    parcel2.writeNoException();
                    return true;
                case TRANSACTION_getSubscribeStatusByUserIds /* 242 */:
                    getSubscribeStatusByUserIds((SubscribeEventRequest) _Parcel.readTypedObject(parcel, SubscribeEventRequest.CREATOR), IProgressResultCallback.Stub.asInterface(parcel.readStrongBinder()));
                    parcel2.writeNoException();
                    return true;
                case TRANSACTION_getSubscribeUsersOnlineStatus /* 243 */:
                    getSubscribeUsersOnlineStatus(parcel.createStringArrayList(), IProgressResultCallback.Stub.asInterface(parcel.readStrongBinder()));
                    parcel2.writeNoException();
                    return true;
                case TRANSACTION_addSubscribeEventListener /* 244 */:
                    addSubscribeEventListener(IOnSubscribeEventListener.Stub.asInterface(parcel.readStrongBinder()));
                    parcel2.writeNoException();
                    return true;
                case TRANSACTION_isSubscribeEnabled /* 245 */:
                    boolean zIsSubscribeEnabled = isSubscribeEnabled(parcel.readInt());
                    parcel2.writeNoException();
                    parcel2.writeInt(zIsSubscribeEnabled ? 1 : 0);
                    return true;
                case TRANSACTION_updateMyUserProfile /* 246 */:
                    updateMyUserProfile((UserProfile) _Parcel.readTypedObject(parcel, UserProfile.CREATOR), IUpdateUserProfileCallback.Stub.asInterface(parcel.readStrongBinder()));
                    parcel2.writeNoException();
                    return true;
                case TRANSACTION_getUserProfiles /* 247 */:
                    getUserProfiles(parcel.createStringArrayList(), IProgressResultCallback.Stub.asInterface(parcel.readStrongBinder()));
                    parcel2.writeNoException();
                    return true;
                case TRANSACTION_getMyUserProfile /* 248 */:
                    getMyUserProfile(IResultCallback.Stub.asInterface(parcel.readStrongBinder()));
                    parcel2.writeNoException();
                    return true;
                case TRANSACTION_updateMyUserProfileVisibility /* 249 */:
                    updateMyUserProfileVisibility(parcel.readInt(), IBooleanCallback.Stub.asInterface(parcel.readStrongBinder()));
                    parcel2.writeNoException();
                    return true;
                case 250:
                    getMyUserProfileVisibility(IIntegerCallback.Stub.asInterface(parcel.readStrongBinder()));
                    parcel2.writeNoException();
                    return true;
                case TRANSACTION_searchUserProfileByUniqueId /* 251 */:
                    searchUserProfileByUniqueId(parcel.readString(), IResultCallback.Stub.asInterface(parcel.readStrongBinder()));
                    parcel2.writeNoException();
                    return true;
                case TRANSACTION_isUserProfileEnabled /* 252 */:
                    boolean zIsUserProfileEnabled = isUserProfileEnabled();
                    parcel2.writeNoException();
                    parcel2.writeInt(zIsUserProfileEnabled ? 1 : 0);
                    return true;
                case TRANSACTION_setGroupEventListener /* 253 */:
                    setGroupEventListener(IGroupEventListener.Stub.asInterface(parcel.readStrongBinder()));
                    parcel2.writeNoException();
                    return true;
                case 254:
                    createGroup((GroupInfo) _Parcel.readTypedObject(parcel, GroupInfo.CREATOR), parcel.createStringArrayList(), IExamineCallback.Stub.asInterface(parcel.readStrongBinder()));
                    parcel2.writeNoException();
                    return true;
                case 255:
                    updateGroupInfo((GroupInfo) _Parcel.readTypedObject(parcel, GroupInfo.CREATOR), IExamineCallback.Stub.asInterface(parcel.readStrongBinder()));
                    parcel2.writeNoException();
                    return true;
                case 256:
                    getGroupsInfo(parcel.createStringArrayList(), IProgressResultCallback.Stub.asInterface(parcel.readStrongBinder()));
                    parcel2.writeNoException();
                    return true;
                case 257:
                    kickGroupMembers(parcel.readString(), parcel.createStringArrayList(), (QuitGroupConfig) _Parcel.readTypedObject(parcel, QuitGroupConfig.CREATOR), IOperationCallback.Stub.asInterface(parcel.readStrongBinder()));
                    parcel2.writeNoException();
                    return true;
                case TRANSACTION_quitGroup /* 258 */:
                    quitGroup(parcel.readString(), (QuitGroupConfig) _Parcel.readTypedObject(parcel, QuitGroupConfig.CREATOR), IOperationCallback.Stub.asInterface(parcel.readStrongBinder()));
                    parcel2.writeNoException();
                    return true;
                case TRANSACTION_dismissGroup /* 259 */:
                    dismissGroup(parcel.readString(), IOperationCallback.Stub.asInterface(parcel.readStrongBinder()));
                    parcel2.writeNoException();
                    return true;
                case TRANSACTION_transferGroupOwner /* 260 */:
                    return onTransact$transferGroupOwner$(parcel, parcel2);
                case TRANSACTION_updateGroupManagers /* 261 */:
                    updateGroupManagers(parcel.readString(), parcel.createStringArrayList(), parcel.readInt() != 0, IOperationCallback.Stub.asInterface(parcel.readStrongBinder()));
                    parcel2.writeNoException();
                    return true;
                case TRANSACTION_getGroupMembersByRole /* 262 */:
                    getGroupMembersByRole(parcel.readString(), parcel.readInt(), (PagingQueryOption) _Parcel.readTypedObject(parcel, PagingQueryOption.CREATOR), IPageResultCallback.Stub.asInterface(parcel.readStrongBinder()));
                    parcel2.writeNoException();
                    return true;
                case TRANSACTION_getGroupMembers /* 263 */:
                    getGroupMembers(parcel.readString(), parcel.createStringArrayList(), IProgressResultCallback.Stub.asInterface(parcel.readStrongBinder()));
                    parcel2.writeNoException();
                    return true;
                case TRANSACTION_setGroupMemberInfo /* 264 */:
                    return onTransact$setGroupMemberInfo$(parcel, parcel2);
                case TRANSACTION_searchGroupMembers /* 265 */:
                    searchGroupMembers(parcel.readString(), parcel.readString(), (PagingQueryOption) _Parcel.readTypedObject(parcel, PagingQueryOption.CREATOR), IPageResultCallback.Stub.asInterface(parcel.readStrongBinder()));
                    parcel2.writeNoException();
                    return true;
                case TRANSACTION_joinGroup /* 266 */:
                    joinGroup(parcel.readString(), IOperationCallbackEx.Stub.asInterface(parcel.readStrongBinder()));
                    parcel2.writeNoException();
                    return true;
                case TRANSACTION_inviteUsersToGroup /* 267 */:
                    inviteUsersToGroup(parcel.readString(), parcel.createStringArrayList(), IOperationCallbackEx.Stub.asInterface(parcel.readStrongBinder()));
                    parcel2.writeNoException();
                    return true;
                case TRANSACTION_handleGroupInvite /* 268 */:
                    return onTransact$handleGroupInvite$(parcel, parcel2);
                case TRANSACTION_getGroupApplications /* 269 */:
                    getGroupApplications(parcel.createIntArray(), parcel.createIntArray(), (PagingQueryOption) _Parcel.readTypedObject(parcel, PagingQueryOption.CREATOR), IPageResultCallback.Stub.asInterface(parcel.readStrongBinder()));
                    parcel2.writeNoException();
                    return true;
                case 270:
                    getJoinedGroupsByRole(parcel.readInt(), (PagingQueryOption) _Parcel.readTypedObject(parcel, PagingQueryOption.CREATOR), IPageResultCallback.Stub.asInterface(parcel.readStrongBinder()));
                    parcel2.writeNoException();
                    return true;
                case TRANSACTION_searchJoinedGroups /* 271 */:
                    searchJoinedGroups(parcel.readString(), (PagingQueryOption) _Parcel.readTypedObject(parcel, PagingQueryOption.CREATOR), IPageResultCallback.Stub.asInterface(parcel.readStrongBinder()));
                    parcel2.writeNoException();
                    return true;
                case TRANSACTION_getJoinedGroups /* 272 */:
                    getJoinedGroups(parcel.createStringArrayList(), IProgressResultCallback.Stub.asInterface(parcel.readStrongBinder()));
                    parcel2.writeNoException();
                    return true;
                case TRANSACTION_setGroupRemark /* 273 */:
                    setGroupRemark(parcel.readString(), parcel.readString(), IOperationCallback.Stub.asInterface(parcel.readStrongBinder()));
                    parcel2.writeNoException();
                    return true;
                case TRANSACTION_updateGroupFollows /* 274 */:
                    updateGroupFollows(parcel.readString(), parcel.createStringArrayList(), parcel.readInt() != 0, IOperationCallback.Stub.asInterface(parcel.readStrongBinder()));
                    parcel2.writeNoException();
                    return true;
                case TRANSACTION_getGroupFollows /* 275 */:
                    getGroupFollows(parcel.readString(), IProgressResultCallback.Stub.asInterface(parcel.readStrongBinder()));
                    parcel2.writeNoException();
                    return true;
                case TRANSACTION_setFriendEventListener /* 276 */:
                    setFriendEventListener(IFriendEventListener.Stub.asInterface(parcel.readStrongBinder()));
                    parcel2.writeNoException();
                    return true;
                case TRANSACTION_addFriend /* 277 */:
                    addFriend(parcel.readString(), parcel.readInt(), parcel.readString(), IOperationCallbackEx.Stub.asInterface(parcel.readStrongBinder()));
                    parcel2.writeNoException();
                    return true;
                case TRANSACTION_deleteFriends /* 278 */:
                    deleteFriends(parcel.createStringArrayList(), parcel.readInt(), IOperationCallback.Stub.asInterface(parcel.readStrongBinder()));
                    parcel2.writeNoException();
                    return true;
                case TRANSACTION_handleFriendApplication /* 279 */:
                    handleFriendApplication(parcel.readString(), parcel.readString(), parcel.readInt() != 0, IOperationCallback.Stub.asInterface(parcel.readStrongBinder()));
                    parcel2.writeNoException();
                    return true;
                case TRANSACTION_setFriendInfo /* 280 */:
                    setFriendInfo(parcel.readString(), parcel.readString(), parcel.readHashMap(getClass().getClassLoader()), IExamineCallback.Stub.asInterface(parcel.readStrongBinder()));
                    parcel2.writeNoException();
                    return true;
                case TRANSACTION_checkFriends /* 281 */:
                    checkFriends(parcel.createStringArrayList(), parcel.readInt(), IProgressResultCallback.Stub.asInterface(parcel.readStrongBinder()));
                    parcel2.writeNoException();
                    return true;
                case TRANSACTION_getFriends /* 282 */:
                    getFriends(parcel.readInt(), IProgressResultCallback.Stub.asInterface(parcel.readStrongBinder()));
                    parcel2.writeNoException();
                    return true;
                case TRANSACTION_getFriendApplications /* 283 */:
                    getFriendApplications(parcel.createIntArray(), parcel.createIntArray(), (PagingQueryOption) _Parcel.readTypedObject(parcel, PagingQueryOption.CREATOR), IPageResultCallback.Stub.asInterface(parcel.readStrongBinder()));
                    parcel2.writeNoException();
                    return true;
                case TRANSACTION_deleteFriendApplication /* 284 */:
                    deleteFriendApplication(parcel.readString(), parcel.readInt(), IOperationCallback.Stub.asInterface(parcel.readStrongBinder()));
                    parcel2.writeNoException();
                    return true;
                case TRANSACTION_getFriendsInfo /* 285 */:
                    getFriendsInfo(parcel.createStringArrayList(), IProgressResultCallback.Stub.asInterface(parcel.readStrongBinder()));
                    parcel2.writeNoException();
                    return true;
                case TRANSACTION_searchFriendsInfo /* 286 */:
                    searchFriendsInfo(parcel.readString(), IProgressResultCallback.Stub.asInterface(parcel.readStrongBinder()));
                    parcel2.writeNoException();
                    return true;
                case TRANSACTION_setFriendAddPermission /* 287 */:
                    setFriendAddPermission(parcel.readInt(), IOperationCallback.Stub.asInterface(parcel.readStrongBinder()));
                    parcel2.writeNoException();
                    return true;
                case TRANSACTION_getFriendAddPermission /* 288 */:
                    getFriendAddPermission(IIntegerCallback.Stub.asInterface(parcel.readStrongBinder()));
                    parcel2.writeNoException();
                    return true;
                case TRANSACTION_getAllRobots /* 289 */:
                    getAllRobots(IProgressResultCallback.Stub.asInterface(parcel.readStrongBinder()));
                    parcel2.writeNoException();
                    return true;
                case TRANSACTION_getRobotById /* 290 */:
                    getRobotById(parcel.readString(), IResultCallback.Stub.asInterface(parcel.readStrongBinder()));
                    parcel2.writeNoException();
                    return true;
                case TRANSACTION_getGroupMembersByRoleNew /* 291 */:
                    getGroupMembersByRoleNew(parcel.readString(), parcel.readInt(), (GetGroupMembersOption) _Parcel.readTypedObject(parcel, GetGroupMembersOption.CREATOR), IPageResultCallback.Stub.asInterface(parcel.readStrongBinder()));
                    parcel2.writeNoException();
                    return true;
                case TRANSACTION_getConversationsIncludingRobots /* 292 */:
                    getConversationsIncludingRobots((ConversationsContainingRobotsOption) _Parcel.readTypedObject(parcel, ConversationsContainingRobotsOption.CREATOR), IProgressResultCallback.Stub.asInterface(parcel.readStrongBinder()));
                    parcel2.writeNoException();
                    return true;
                case TRANSACTION_setRobotEventListener /* 293 */:
                    setRobotEventListener(IRobotEventListener.Stub.asInterface(parcel.readStrongBinder()));
                    parcel2.writeNoException();
                    return true;
                case TRANSACTION_SetDataBaseLogConfig /* 294 */:
                    int iSetDataBaseLogConfig = SetDataBaseLogConfig(parcel.readInt());
                    parcel2.writeNoException();
                    parcel2.writeInt(iSetDataBaseLogConfig);
                    return true;
                case TRANSACTION_addDatabaseStatusListener /* 295 */:
                    addDatabaseStatusListener(IOnDatabaseStatusListener.Stub.asInterface(parcel.readStrongBinder()));
                    parcel2.writeNoException();
                    return true;
                case TRANSACTION_removeDatabaseStatusListener /* 296 */:
                    removeDatabaseStatusListener(IOnDatabaseStatusListener.Stub.asInterface(parcel.readStrongBinder()));
                    parcel2.writeNoException();
                    return true;
                case TRANSACTION_removeRemoteConversations /* 297 */:
                    removeRemoteConversations(parcel.createTypedArrayList(ConversationIdentifier.CREATOR), IOperationCallback.Stub.asInterface(parcel.readStrongBinder()));
                    parcel2.writeNoException();
                    return true;
                case TRANSACTION_setReadTimestamp /* 298 */:
                    return onTransact$setReadTimestamp$(parcel, parcel2);
                case TRANSACTION_requestStreamMessageContent /* 299 */:
                    requestStreamMessageContent((StreamMessageRequestParams) _Parcel.readTypedObject(parcel, StreamMessageRequestParams.CREATOR), IOperationCallback.Stub.asInterface(parcel.readStrongBinder()));
                    parcel2.writeNoException();
                    return true;
                case 300:
                    setStreamMessageRequestEventListener(IStreamMessageRequestEventListener.Stub.asInterface(parcel.readStrongBinder()));
                    parcel2.writeNoException();
                    return true;
                case 301:
                    getRemoteConversations(IOperationCallback.Stub.asInterface(parcel.readStrongBinder()));
                    parcel2.writeNoException();
                    return true;
                case 302:
                    removeRemoteConversation((ConversationIdentifier) _Parcel.readTypedObject(parcel, ConversationIdentifier.CREATOR), IOperationCallback.Stub.asInterface(parcel.readStrongBinder()));
                    parcel2.writeNoException();
                    return true;
                case 303:
                    sendReadReceiptResponseV5((ConversationIdentifier) _Parcel.readTypedObject(parcel, ConversationIdentifier.CREATOR), parcel.createStringArrayList(), IOperationCallback.Stub.asInterface(parcel.readStrongBinder()));
                    parcel2.writeNoException();
                    return true;
                case 304:
                    getMessageReadReceiptInfoV5((ConversationIdentifier) _Parcel.readTypedObject(parcel, ConversationIdentifier.CREATOR), parcel.createStringArrayList(), IProgressResultCallback.Stub.asInterface(parcel.readStrongBinder()));
                    parcel2.writeNoException();
                    return true;
                case 305:
                    getMessageReadReceiptInfoV5ByIdentifier(parcel.createTypedArrayList(MessageIdentifier.CREATOR), IProgressResultCallback.Stub.asInterface(parcel.readStrongBinder()));
                    parcel2.writeNoException();
                    return true;
                case 306:
                    getMessagesReadReceiptUsersByPageV5((ConversationIdentifier) _Parcel.readTypedObject(parcel, ConversationIdentifier.CREATOR), parcel.readString(), (ReadReceiptUsersOption) _Parcel.readTypedObject(parcel, ReadReceiptUsersOption.CREATOR), IResultCallback.Stub.asInterface(parcel.readStrongBinder()));
                    parcel2.writeNoException();
                    return true;
                case 307:
                    getMessagesReadReceiptByUsersV5((ConversationIdentifier) _Parcel.readTypedObject(parcel, ConversationIdentifier.CREATOR), parcel.readString(), parcel.createStringArrayList(), IResultCallback.Stub.asInterface(parcel.readStrongBinder()));
                    parcel2.writeNoException();
                    return true;
                case 308:
                    MessageReadReceiptV5Listener(IMessageReadReceiptV5Listener.Stub.asInterface(parcel.readStrongBinder()));
                    parcel2.writeNoException();
                    return true;
                case 309:
                    setSpeechToTextListener(ISpeechToTextListener.Stub.asInterface(parcel.readStrongBinder()));
                    parcel2.writeNoException();
                    return true;
                case 310:
                    requestSpeechToTextForMessage(parcel.readString(), IOperationCallback.Stub.asInterface(parcel.readStrongBinder()));
                    parcel2.writeNoException();
                    return true;
                case 311:
                    Map appSettings = getAppSettings();
                    parcel2.writeNoException();
                    parcel2.writeMap(appSettings);
                    return true;
                case 312:
                    setMessageSpeechToTextVisible(parcel.readInt(), parcel.readInt() != 0, IOperationCallback.Stub.asInterface(parcel.readStrongBinder()));
                    parcel2.writeNoException();
                    return true;
                case 313:
                    setTranslateListener(ITranslateListener.Stub.asInterface(parcel.readStrongBinder()));
                    parcel2.writeNoException();
                    return true;
                case 314:
                    translateMessagesWithParams((TranslateMessagesParams) _Parcel.readTypedObject(parcel, TranslateMessagesParams.CREATOR), IOperationCallback.Stub.asInterface(parcel.readStrongBinder()));
                    parcel2.writeNoException();
                    return true;
                case TRANSACTION_translateTextsWithParams /* 315 */:
                    translateTextsWithParams((TranslateTextsParams) _Parcel.readTypedObject(parcel, TranslateTextsParams.CREATOR), IOperationCallback.Stub.asInterface(parcel.readStrongBinder()));
                    parcel2.writeNoException();
                    return true;
                case TRANSACTION_batchSetConversationTranslateStrategy /* 316 */:
                    batchSetConversationTranslateStrategy(parcel.createTypedArrayList(ConversationIdentifier.CREATOR), parcel.readInt(), IOperationCallback.Stub.asInterface(parcel.readStrongBinder()));
                    parcel2.writeNoException();
                    return true;
                case TRANSACTION_setUserSettingsListener /* 317 */:
                    setUserSettingsListener(IUserSettingsListener.Stub.asInterface(parcel.readStrongBinder()));
                    parcel2.writeNoException();
                    return true;
                case TRANSACTION_modifyMessage /* 318 */:
                    return onTransact$modifyMessage$(parcel, parcel2);
                case TRANSACTION_setMessageModifiedListener /* 319 */:
                    setMessageModifiedListener(IMessageModifiedListener.Stub.asInterface(parcel.readStrongBinder()));
                    parcel2.writeNoException();
                    return true;
                case TRANSACTION_refreshReferenceMessageWithParams /* 320 */:
                    refreshReferenceMessageWithParams((RefreshReferenceMessageParams) _Parcel.readTypedObject(parcel, RefreshReferenceMessageParams.CREATOR), IRefreshReferenceMessageCallback.Stub.asInterface(parcel.readStrongBinder()));
                    parcel2.writeNoException();
                    return true;
                case TRANSACTION_saveEditedMessageDraft /* 321 */:
                    saveEditedMessageDraft((EditedMessageDraft) _Parcel.readTypedObject(parcel, EditedMessageDraft.CREATOR), (ConversationIdentifier) _Parcel.readTypedObject(parcel, ConversationIdentifier.CREATOR), IOperationCallback.Stub.asInterface(parcel.readStrongBinder()));
                    parcel2.writeNoException();
                    return true;
                case TRANSACTION_getEditedMessageDraft /* 322 */:
                    getEditedMessageDraft((ConversationIdentifier) _Parcel.readTypedObject(parcel, ConversationIdentifier.CREATOR), IResultCallback.Stub.asInterface(parcel.readStrongBinder()));
                    parcel2.writeNoException();
                    return true;
                case TRANSACTION_clearEditedMessageDraft /* 323 */:
                    clearEditedMessageDraft((ConversationIdentifier) _Parcel.readTypedObject(parcel, ConversationIdentifier.CREATOR), IOperationCallback.Stub.asInterface(parcel.readStrongBinder()));
                    parcel2.writeNoException();
                    return true;
                default:
                    return super.onTransact(i, parcel, parcel2, i2);
            }
        }

        private static class Proxy implements IHandler {
            private IBinder mRemote;

            public String getInterfaceDescriptor() {
                return IHandler.DESCRIPTOR;
            }

            Proxy(IBinder remote) {
                this.mRemote = remote;
            }

            @Override // android.os.IInterface
            public IBinder asBinder() {
                return this.mRemote;
            }

            @Override // io.rong.imlib.IHandler
            public void initAppendixModule() throws RemoteException {
                Parcel parcelObtain = Parcel.obtain();
                Parcel parcelObtain2 = Parcel.obtain();
                try {
                    parcelObtain.writeInterfaceToken(IHandler.DESCRIPTOR);
                    this.mRemote.transact(1, parcelObtain, parcelObtain2, 0);
                    parcelObtain2.readException();
                } finally {
                    parcelObtain2.recycle();
                    parcelObtain.recycle();
                }
            }

            @Override // io.rong.imlib.IHandler
            public void connect(ConnectOption option, boolean isReconnect, boolean inForeground, int rsn, IConnectStringCallback callback) throws RemoteException {
                Parcel parcelObtain = Parcel.obtain();
                Parcel parcelObtain2 = Parcel.obtain();
                try {
                    parcelObtain.writeInterfaceToken(IHandler.DESCRIPTOR);
                    _Parcel.writeTypedObject(parcelObtain, option, 0);
                    int i = 1;
                    parcelObtain.writeInt(isReconnect ? 1 : 0);
                    if (!inForeground) {
                        i = 0;
                    }
                    parcelObtain.writeInt(i);
                    parcelObtain.writeInt(rsn);
                    parcelObtain.writeStrongInterface(callback);
                    this.mRemote.transact(2, parcelObtain, parcelObtain2, 0);
                    parcelObtain2.readException();
                } finally {
                    parcelObtain2.recycle();
                    parcelObtain.recycle();
                }
            }

            @Override // io.rong.imlib.IHandler
            public void disconnect(boolean isReceivePush, IOperationCallback callback) throws RemoteException {
                Parcel parcelObtain = Parcel.obtain();
                Parcel parcelObtain2 = Parcel.obtain();
                try {
                    parcelObtain.writeInterfaceToken(IHandler.DESCRIPTOR);
                    parcelObtain.writeInt(isReceivePush ? 1 : 0);
                    parcelObtain.writeStrongInterface(callback);
                    this.mRemote.transact(3, parcelObtain, parcelObtain2, 0);
                    parcelObtain2.readException();
                } finally {
                    parcelObtain2.recycle();
                    parcelObtain.recycle();
                }
            }

            @Override // io.rong.imlib.IHandler
            public void registerMessageType(String className) throws RemoteException {
                Parcel parcelObtain = Parcel.obtain();
                Parcel parcelObtain2 = Parcel.obtain();
                try {
                    parcelObtain.writeInterfaceToken(IHandler.DESCRIPTOR);
                    parcelObtain.writeString(className);
                    this.mRemote.transact(4, parcelObtain, parcelObtain2, 0);
                    parcelObtain2.readException();
                } finally {
                    parcelObtain2.recycle();
                    parcelObtain.recycle();
                }
            }

            @Override // io.rong.imlib.IHandler
            public void registerMessageTypes(List<String> classNameList) throws RemoteException {
                Parcel parcelObtain = Parcel.obtain();
                Parcel parcelObtain2 = Parcel.obtain();
                try {
                    parcelObtain.writeInterfaceToken(IHandler.DESCRIPTOR);
                    parcelObtain.writeStringList(classNameList);
                    this.mRemote.transact(5, parcelObtain, parcelObtain2, 0);
                    parcelObtain2.readException();
                } finally {
                    parcelObtain2.recycle();
                    parcelObtain.recycle();
                }
            }

            @Override // io.rong.imlib.IHandler
            public void registerMessageTypeByCustomMessageInfos(List<CustomMessageInfo> list) throws RemoteException {
                Parcel parcelObtain = Parcel.obtain();
                Parcel parcelObtain2 = Parcel.obtain();
                try {
                    parcelObtain.writeInterfaceToken(IHandler.DESCRIPTOR);
                    _Parcel.writeTypedList(parcelObtain, list, 0);
                    this.mRemote.transact(6, parcelObtain, parcelObtain2, 0);
                    parcelObtain2.readException();
                } finally {
                    parcelObtain2.recycle();
                    parcelObtain.recycle();
                }
            }

            @Override // io.rong.imlib.IHandler
            public void getTotalUnreadCount(String channelId, boolean containBlocked, IIntegerCallback callback) throws RemoteException {
                Parcel parcelObtain = Parcel.obtain();
                Parcel parcelObtain2 = Parcel.obtain();
                try {
                    parcelObtain.writeInterfaceToken(IHandler.DESCRIPTOR);
                    parcelObtain.writeString(channelId);
                    parcelObtain.writeInt(containBlocked ? 1 : 0);
                    parcelObtain.writeStrongInterface(callback);
                    this.mRemote.transact(7, parcelObtain, parcelObtain2, 0);
                    parcelObtain2.readException();
                } finally {
                    parcelObtain2.recycle();
                    parcelObtain.recycle();
                }
            }

            @Override // io.rong.imlib.IHandler
            public void getUnreadCountByConversation(Conversation[] conversations, IIntegerCallback callback) throws RemoteException {
                Parcel parcelObtain = Parcel.obtain();
                Parcel parcelObtain2 = Parcel.obtain();
                try {
                    parcelObtain.writeInterfaceToken(IHandler.DESCRIPTOR);
                    parcelObtain.writeTypedArray(conversations, 0);
                    parcelObtain.writeStrongInterface(callback);
                    this.mRemote.transact(8, parcelObtain, parcelObtain2, 0);
                    parcelObtain2.readException();
                } finally {
                    parcelObtain2.recycle();
                    parcelObtain.recycle();
                }
            }

            @Override // io.rong.imlib.IHandler
            public void getUnreadCount(String channelId, int[] types, IIntegerCallback callback) throws RemoteException {
                Parcel parcelObtain = Parcel.obtain();
                Parcel parcelObtain2 = Parcel.obtain();
                try {
                    parcelObtain.writeInterfaceToken(IHandler.DESCRIPTOR);
                    parcelObtain.writeString(channelId);
                    parcelObtain.writeIntArray(types);
                    parcelObtain.writeStrongInterface(callback);
                    this.mRemote.transact(9, parcelObtain, parcelObtain2, 0);
                    parcelObtain2.readException();
                } finally {
                    parcelObtain2.recycle();
                    parcelObtain.recycle();
                }
            }

            @Override // io.rong.imlib.IHandler
            public void getUnreadCountWithDND(String channelId, int[] types, boolean withDND, IIntegerCallback callback) throws RemoteException {
                Parcel parcelObtain = Parcel.obtain();
                Parcel parcelObtain2 = Parcel.obtain();
                try {
                    parcelObtain.writeInterfaceToken(IHandler.DESCRIPTOR);
                    parcelObtain.writeString(channelId);
                    parcelObtain.writeIntArray(types);
                    parcelObtain.writeInt(withDND ? 1 : 0);
                    parcelObtain.writeStrongInterface(callback);
                    this.mRemote.transact(10, parcelObtain, parcelObtain2, 0);
                    parcelObtain2.readException();
                } finally {
                    parcelObtain2.recycle();
                    parcelObtain.recycle();
                }
            }

            @Override // io.rong.imlib.IHandler
            public void getUnreadCountById(int type, String targetId, String channelId, IIntegerCallback callback) throws RemoteException {
                Parcel parcelObtain = Parcel.obtain();
                Parcel parcelObtain2 = Parcel.obtain();
                try {
                    parcelObtain.writeInterfaceToken(IHandler.DESCRIPTOR);
                    parcelObtain.writeInt(type);
                    parcelObtain.writeString(targetId);
                    parcelObtain.writeString(channelId);
                    parcelObtain.writeStrongInterface(callback);
                    this.mRemote.transact(11, parcelObtain, parcelObtain2, 0);
                    parcelObtain2.readException();
                } finally {
                    parcelObtain2.recycle();
                    parcelObtain.recycle();
                }
            }

            @Override // io.rong.imlib.IHandler
            public void getMessageCount(int type, String targetId, String channelId, IIntegerCallback callback) throws RemoteException {
                Parcel parcelObtain = Parcel.obtain();
                Parcel parcelObtain2 = Parcel.obtain();
                try {
                    parcelObtain.writeInterfaceToken(IHandler.DESCRIPTOR);
                    parcelObtain.writeInt(type);
                    parcelObtain.writeString(targetId);
                    parcelObtain.writeString(channelId);
                    parcelObtain.writeStrongInterface(callback);
                    this.mRemote.transact(12, parcelObtain, parcelObtain2, 0);
                    parcelObtain2.readException();
                } finally {
                    parcelObtain2.recycle();
                    parcelObtain.recycle();
                }
            }

            @Override // io.rong.imlib.IHandler
            public void setOnReceiveMessageListener(OnReceiveMessageListener callback) throws RemoteException {
                Parcel parcelObtain = Parcel.obtain();
                Parcel parcelObtain2 = Parcel.obtain();
                try {
                    parcelObtain.writeInterfaceToken(IHandler.DESCRIPTOR);
                    parcelObtain.writeStrongInterface(callback);
                    this.mRemote.transact(13, parcelObtain, parcelObtain2, 0);
                    parcelObtain2.readException();
                } finally {
                    parcelObtain2.recycle();
                    parcelObtain.recycle();
                }
            }

            @Override // io.rong.imlib.IHandler
            public void setConnectionStatusListener(IConnectionStatusListener callback) throws RemoteException {
                Parcel parcelObtain = Parcel.obtain();
                Parcel parcelObtain2 = Parcel.obtain();
                try {
                    parcelObtain.writeInterfaceToken(IHandler.DESCRIPTOR);
                    parcelObtain.writeStrongInterface(callback);
                    this.mRemote.transact(14, parcelObtain, parcelObtain2, 0);
                    parcelObtain2.readException();
                } finally {
                    parcelObtain2.recycle();
                    parcelObtain.recycle();
                }
            }

            @Override // io.rong.imlib.IHandler
            public void initIPCEnviroment(ConnectOption option, int status) throws RemoteException {
                Parcel parcelObtain = Parcel.obtain();
                Parcel parcelObtain2 = Parcel.obtain();
                try {
                    parcelObtain.writeInterfaceToken(IHandler.DESCRIPTOR);
                    _Parcel.writeTypedObject(parcelObtain, option, 0);
                    parcelObtain.writeInt(status);
                    this.mRemote.transact(15, parcelObtain, parcelObtain2, 0);
                    parcelObtain2.readException();
                } finally {
                    parcelObtain2.recycle();
                    parcelObtain.recycle();
                }
            }

            @Override // io.rong.imlib.IHandler
            public void getMessage(int messageId, IResultCallback callback) throws RemoteException {
                Parcel parcelObtain = Parcel.obtain();
                Parcel parcelObtain2 = Parcel.obtain();
                try {
                    parcelObtain.writeInterfaceToken(IHandler.DESCRIPTOR);
                    parcelObtain.writeInt(messageId);
                    parcelObtain.writeStrongInterface(callback);
                    this.mRemote.transact(16, parcelObtain, parcelObtain2, 0);
                    parcelObtain2.readException();
                } finally {
                    parcelObtain2.recycle();
                    parcelObtain.recycle();
                }
            }

            @Override // io.rong.imlib.IHandler
            public Message insertSettingMessage(Message message) throws RemoteException {
                Parcel parcelObtain = Parcel.obtain();
                Parcel parcelObtain2 = Parcel.obtain();
                try {
                    parcelObtain.writeInterfaceToken(IHandler.DESCRIPTOR);
                    _Parcel.writeTypedObject(parcelObtain, message, 0);
                    this.mRemote.transact(17, parcelObtain, parcelObtain2, 0);
                    parcelObtain2.readException();
                    return (Message) _Parcel.readTypedObject(parcelObtain2, Message.CREATOR);
                } finally {
                    parcelObtain2.recycle();
                    parcelObtain.recycle();
                }
            }

            @Override // io.rong.imlib.IHandler
            public void sendMessageOption(Message message, String pushContent, String pushData, SendMessageOption option, ISendMessageCallback callback) throws RemoteException {
                Parcel parcelObtain = Parcel.obtain();
                Parcel parcelObtain2 = Parcel.obtain();
                try {
                    parcelObtain.writeInterfaceToken(IHandler.DESCRIPTOR);
                    _Parcel.writeTypedObject(parcelObtain, message, 0);
                    parcelObtain.writeString(pushContent);
                    parcelObtain.writeString(pushData);
                    _Parcel.writeTypedObject(parcelObtain, option, 0);
                    parcelObtain.writeStrongInterface(callback);
                    this.mRemote.transact(18, parcelObtain, parcelObtain2, 0);
                    parcelObtain2.readException();
                } finally {
                    parcelObtain2.recycle();
                    parcelObtain.recycle();
                }
            }

            @Override // io.rong.imlib.IHandler
            public void sendDirectionalMessage(Message message, String pushContent, String pushData, String[] userIds, ISendMessageCallback callback) throws RemoteException {
                Parcel parcelObtain = Parcel.obtain();
                Parcel parcelObtain2 = Parcel.obtain();
                try {
                    parcelObtain.writeInterfaceToken(IHandler.DESCRIPTOR);
                    _Parcel.writeTypedObject(parcelObtain, message, 0);
                    parcelObtain.writeString(pushContent);
                    parcelObtain.writeString(pushData);
                    parcelObtain.writeStringArray(userIds);
                    parcelObtain.writeStrongInterface(callback);
                    this.mRemote.transact(19, parcelObtain, parcelObtain2, 0);
                    parcelObtain2.readException();
                } finally {
                    parcelObtain2.recycle();
                    parcelObtain.recycle();
                }
            }

            @Override // io.rong.imlib.IHandler
            public void sendDirectionalMessageOption(Message message, String pushContent, String pushData, String[] userIds, SendMessageOption option, ISendMessageCallback callback) throws RemoteException {
                Parcel parcelObtain = Parcel.obtain();
                Parcel parcelObtain2 = Parcel.obtain();
                try {
                    parcelObtain.writeInterfaceToken(IHandler.DESCRIPTOR);
                    _Parcel.writeTypedObject(parcelObtain, message, 0);
                    parcelObtain.writeString(pushContent);
                    parcelObtain.writeString(pushData);
                    parcelObtain.writeStringArray(userIds);
                    _Parcel.writeTypedObject(parcelObtain, option, 0);
                    parcelObtain.writeStrongInterface(callback);
                    this.mRemote.transact(20, parcelObtain, parcelObtain2, 0);
                    parcelObtain2.readException();
                } finally {
                    parcelObtain2.recycle();
                    parcelObtain.recycle();
                }
            }

            @Override // io.rong.imlib.IHandler
            public void sendMediaMessage(Message message, String pushContent, String pushData, ISendMediaMessageCallback callback) throws RemoteException {
                Parcel parcelObtain = Parcel.obtain();
                Parcel parcelObtain2 = Parcel.obtain();
                try {
                    parcelObtain.writeInterfaceToken(IHandler.DESCRIPTOR);
                    _Parcel.writeTypedObject(parcelObtain, message, 0);
                    parcelObtain.writeString(pushContent);
                    parcelObtain.writeString(pushData);
                    parcelObtain.writeStrongInterface(callback);
                    this.mRemote.transact(21, parcelObtain, parcelObtain2, 0);
                    parcelObtain2.readException();
                } finally {
                    parcelObtain2.recycle();
                    parcelObtain.recycle();
                }
            }

            @Override // io.rong.imlib.IHandler
            public void sendMediaMessageOption(Message message, String pushContent, String pushData, SendMessageOption option, ISendMediaMessageCallback callback) throws RemoteException {
                Parcel parcelObtain = Parcel.obtain();
                Parcel parcelObtain2 = Parcel.obtain();
                try {
                    parcelObtain.writeInterfaceToken(IHandler.DESCRIPTOR);
                    _Parcel.writeTypedObject(parcelObtain, message, 0);
                    parcelObtain.writeString(pushContent);
                    parcelObtain.writeString(pushData);
                    _Parcel.writeTypedObject(parcelObtain, option, 0);
                    parcelObtain.writeStrongInterface(callback);
                    this.mRemote.transact(22, parcelObtain, parcelObtain2, 0);
                    parcelObtain2.readException();
                } finally {
                    parcelObtain2.recycle();
                    parcelObtain.recycle();
                }
            }

            @Override // io.rong.imlib.IHandler
            public void sendDirectionalMediaMessage(Message message, String[] userIds, String pushContent, String pushData, ISendMediaMessageCallback callback) throws RemoteException {
                Parcel parcelObtain = Parcel.obtain();
                Parcel parcelObtain2 = Parcel.obtain();
                try {
                    parcelObtain.writeInterfaceToken(IHandler.DESCRIPTOR);
                    _Parcel.writeTypedObject(parcelObtain, message, 0);
                    parcelObtain.writeStringArray(userIds);
                    parcelObtain.writeString(pushContent);
                    parcelObtain.writeString(pushData);
                    parcelObtain.writeStrongInterface(callback);
                    this.mRemote.transact(23, parcelObtain, parcelObtain2, 0);
                    parcelObtain2.readException();
                } finally {
                    parcelObtain2.recycle();
                    parcelObtain.recycle();
                }
            }

            @Override // io.rong.imlib.IHandler
            public void getNewestMessages(Conversation conversation, int count, IProgressResultCallback callback) throws RemoteException {
                Parcel parcelObtain = Parcel.obtain();
                Parcel parcelObtain2 = Parcel.obtain();
                try {
                    parcelObtain.writeInterfaceToken(IHandler.DESCRIPTOR);
                    _Parcel.writeTypedObject(parcelObtain, conversation, 0);
                    parcelObtain.writeInt(count);
                    parcelObtain.writeStrongInterface(callback);
                    this.mRemote.transact(24, parcelObtain, parcelObtain2, 0);
                    parcelObtain2.readException();
                } finally {
                    parcelObtain2.recycle();
                    parcelObtain.recycle();
                }
            }

            @Override // io.rong.imlib.IHandler
            public void getOlderMessages(Conversation conversation, long flagId, int count, IProgressResultCallback callback) throws RemoteException {
                Parcel parcelObtain = Parcel.obtain();
                Parcel parcelObtain2 = Parcel.obtain();
                try {
                    parcelObtain.writeInterfaceToken(IHandler.DESCRIPTOR);
                    _Parcel.writeTypedObject(parcelObtain, conversation, 0);
                    parcelObtain.writeLong(flagId);
                    parcelObtain.writeInt(count);
                    parcelObtain.writeStrongInterface(callback);
                    this.mRemote.transact(25, parcelObtain, parcelObtain2, 0);
                    parcelObtain2.readException();
                } finally {
                    parcelObtain2.recycle();
                    parcelObtain.recycle();
                }
            }

            @Override // io.rong.imlib.IHandler
            public void getRemoteHistoryMessages(Conversation conversation, long dataTime, int count, IResultCallbackEx callback) throws RemoteException {
                Parcel parcelObtain = Parcel.obtain();
                Parcel parcelObtain2 = Parcel.obtain();
                try {
                    parcelObtain.writeInterfaceToken(IHandler.DESCRIPTOR);
                    _Parcel.writeTypedObject(parcelObtain, conversation, 0);
                    parcelObtain.writeLong(dataTime);
                    parcelObtain.writeInt(count);
                    parcelObtain.writeStrongInterface(callback);
                    this.mRemote.transact(26, parcelObtain, parcelObtain2, 0);
                    parcelObtain2.readException();
                } finally {
                    parcelObtain2.recycle();
                    parcelObtain.recycle();
                }
            }

            @Override // io.rong.imlib.IHandler
            public void getRemoteHistoryMessagesOption(Conversation conversation, RemoteHistoryMsgOption remoteHistoryMsgOption, IResultCallbackEx callback) throws RemoteException {
                Parcel parcelObtain = Parcel.obtain();
                Parcel parcelObtain2 = Parcel.obtain();
                try {
                    parcelObtain.writeInterfaceToken(IHandler.DESCRIPTOR);
                    _Parcel.writeTypedObject(parcelObtain, conversation, 0);
                    _Parcel.writeTypedObject(parcelObtain, remoteHistoryMsgOption, 0);
                    parcelObtain.writeStrongInterface(callback);
                    this.mRemote.transact(27, parcelObtain, parcelObtain2, 0);
                    parcelObtain2.readException();
                } finally {
                    parcelObtain2.recycle();
                    parcelObtain.recycle();
                }
            }

            @Override // io.rong.imlib.IHandler
            public void cleanRemoteHistoryMessages(Conversation conversation, long recordTime, IOperationCallback callback) throws RemoteException {
                Parcel parcelObtain = Parcel.obtain();
                Parcel parcelObtain2 = Parcel.obtain();
                try {
                    parcelObtain.writeInterfaceToken(IHandler.DESCRIPTOR);
                    _Parcel.writeTypedObject(parcelObtain, conversation, 0);
                    parcelObtain.writeLong(recordTime);
                    parcelObtain.writeStrongInterface(callback);
                    this.mRemote.transact(28, parcelObtain, parcelObtain2, 0);
                    parcelObtain2.readException();
                } finally {
                    parcelObtain2.recycle();
                    parcelObtain.recycle();
                }
            }

            @Override // io.rong.imlib.IHandler
            public void cleanHistoryMessages(Conversation conversation, long recordTime, IOperationCallback callback) throws RemoteException {
                Parcel parcelObtain = Parcel.obtain();
                Parcel parcelObtain2 = Parcel.obtain();
                try {
                    parcelObtain.writeInterfaceToken(IHandler.DESCRIPTOR);
                    _Parcel.writeTypedObject(parcelObtain, conversation, 0);
                    parcelObtain.writeLong(recordTime);
                    parcelObtain.writeStrongInterface(callback);
                    this.mRemote.transact(29, parcelObtain, parcelObtain2, 0);
                    parcelObtain2.readException();
                } finally {
                    parcelObtain2.recycle();
                    parcelObtain.recycle();
                }
            }

            @Override // io.rong.imlib.IHandler
            public void setPushSetting(int key, String value, IOperationCallback callback) throws RemoteException {
                Parcel parcelObtain = Parcel.obtain();
                Parcel parcelObtain2 = Parcel.obtain();
                try {
                    parcelObtain.writeInterfaceToken(IHandler.DESCRIPTOR);
                    parcelObtain.writeInt(key);
                    parcelObtain.writeString(value);
                    parcelObtain.writeStrongInterface(callback);
                    this.mRemote.transact(30, parcelObtain, parcelObtain2, 0);
                    parcelObtain2.readException();
                } finally {
                    parcelObtain2.recycle();
                    parcelObtain.recycle();
                }
            }

            @Override // io.rong.imlib.IHandler
            public void getPushSetting(int key, IStringCallback callback) throws RemoteException {
                Parcel parcelObtain = Parcel.obtain();
                Parcel parcelObtain2 = Parcel.obtain();
                try {
                    parcelObtain.writeInterfaceToken(IHandler.DESCRIPTOR);
                    parcelObtain.writeInt(key);
                    parcelObtain.writeStrongInterface(callback);
                    this.mRemote.transact(31, parcelObtain, parcelObtain2, 0);
                    parcelObtain2.readException();
                } finally {
                    parcelObtain2.recycle();
                    parcelObtain.recycle();
                }
            }

            @Override // io.rong.imlib.IHandler
            public void getOlderMessagesByObjectName(Conversation conversation, String objectName, long flagId, int count, boolean flag, IProgressResultCallback callback) throws RemoteException {
                Parcel parcelObtain = Parcel.obtain();
                Parcel parcelObtain2 = Parcel.obtain();
                try {
                    parcelObtain.writeInterfaceToken(IHandler.DESCRIPTOR);
                    _Parcel.writeTypedObject(parcelObtain, conversation, 0);
                    parcelObtain.writeString(objectName);
                    parcelObtain.writeLong(flagId);
                    parcelObtain.writeInt(count);
                    parcelObtain.writeInt(flag ? 1 : 0);
                    parcelObtain.writeStrongInterface(callback);
                    this.mRemote.transact(32, parcelObtain, parcelObtain2, 0);
                    parcelObtain2.readException();
                } finally {
                    parcelObtain2.recycle();
                    parcelObtain.recycle();
                }
            }

            @Override // io.rong.imlib.IHandler
            public void getOlderMessagesByObjectNames(Conversation conversation, List<String> objectNames, long timestamp, int count, boolean flag, IProgressResultCallback callback) throws RemoteException {
                Parcel parcelObtain = Parcel.obtain();
                Parcel parcelObtain2 = Parcel.obtain();
                try {
                    parcelObtain.writeInterfaceToken(IHandler.DESCRIPTOR);
                    _Parcel.writeTypedObject(parcelObtain, conversation, 0);
                    parcelObtain.writeStringList(objectNames);
                    parcelObtain.writeLong(timestamp);
                    parcelObtain.writeInt(count);
                    parcelObtain.writeInt(flag ? 1 : 0);
                    parcelObtain.writeStrongInterface(callback);
                    this.mRemote.transact(33, parcelObtain, parcelObtain2, 0);
                    parcelObtain2.readException();
                } finally {
                    parcelObtain2.recycle();
                    parcelObtain.recycle();
                }
            }

            @Override // io.rong.imlib.IHandler
            public void getMessages(Conversation conversation, long timestamp, int count, boolean flag, IGetMessageWithProcessCallback callback) throws RemoteException {
                Parcel parcelObtain = Parcel.obtain();
                Parcel parcelObtain2 = Parcel.obtain();
                try {
                    parcelObtain.writeInterfaceToken(IHandler.DESCRIPTOR);
                    _Parcel.writeTypedObject(parcelObtain, conversation, 0);
                    parcelObtain.writeLong(timestamp);
                    parcelObtain.writeInt(count);
                    parcelObtain.writeInt(flag ? 1 : 0);
                    parcelObtain.writeStrongInterface(callback);
                    this.mRemote.transact(34, parcelObtain, parcelObtain2, 0);
                    parcelObtain2.readException();
                } finally {
                    parcelObtain2.recycle();
                    parcelObtain.recycle();
                }
            }

            @Override // io.rong.imlib.IHandler
            public void getOlderMessagesByObjectNamesSync(Conversation conversation, List<String> objectNames, long timestamp, int count, boolean flag, IProgressResultCallback callback) throws RemoteException {
                Parcel parcelObtain = Parcel.obtain();
                Parcel parcelObtain2 = Parcel.obtain();
                try {
                    parcelObtain.writeInterfaceToken(IHandler.DESCRIPTOR);
                    _Parcel.writeTypedObject(parcelObtain, conversation, 0);
                    parcelObtain.writeStringList(objectNames);
                    parcelObtain.writeLong(timestamp);
                    parcelObtain.writeInt(count);
                    parcelObtain.writeInt(flag ? 1 : 0);
                    parcelObtain.writeStrongInterface(callback);
                    this.mRemote.transact(35, parcelObtain, parcelObtain2, 0);
                    parcelObtain2.readException();
                } finally {
                    parcelObtain2.recycle();
                    parcelObtain.recycle();
                }
            }

            @Override // io.rong.imlib.IHandler
            public boolean deleteMessage(int[] ids) throws RemoteException {
                Parcel parcelObtain = Parcel.obtain();
                Parcel parcelObtain2 = Parcel.obtain();
                try {
                    parcelObtain.writeInterfaceToken(IHandler.DESCRIPTOR);
                    parcelObtain.writeIntArray(ids);
                    this.mRemote.transact(36, parcelObtain, parcelObtain2, 0);
                    parcelObtain2.readException();
                    return parcelObtain2.readInt() != 0;
                } finally {
                    parcelObtain2.recycle();
                    parcelObtain.recycle();
                }
            }

            @Override // io.rong.imlib.IHandler
            public void deleteMessages(int conversationType, String targetId, String channelId, Message[] messages, IOperationCallback callback) throws RemoteException {
                Parcel parcelObtain = Parcel.obtain();
                Parcel parcelObtain2 = Parcel.obtain();
                try {
                    parcelObtain.writeInterfaceToken(IHandler.DESCRIPTOR);
                    parcelObtain.writeInt(conversationType);
                    parcelObtain.writeString(targetId);
                    parcelObtain.writeString(channelId);
                    parcelObtain.writeTypedArray(messages, 0);
                    parcelObtain.writeStrongInterface(callback);
                    this.mRemote.transact(37, parcelObtain, parcelObtain2, 0);
                    parcelObtain2.readException();
                } finally {
                    parcelObtain2.recycle();
                    parcelObtain.recycle();
                }
            }

            @Override // io.rong.imlib.IHandler
            public void deleteConversationMessage(int conversationType, String targetId, String channelId, IBooleanCallback callback) throws RemoteException {
                Parcel parcelObtain = Parcel.obtain();
                Parcel parcelObtain2 = Parcel.obtain();
                try {
                    parcelObtain.writeInterfaceToken(IHandler.DESCRIPTOR);
                    parcelObtain.writeInt(conversationType);
                    parcelObtain.writeString(targetId);
                    parcelObtain.writeString(channelId);
                    parcelObtain.writeStrongInterface(callback);
                    this.mRemote.transact(38, parcelObtain, parcelObtain2, 0);
                    parcelObtain2.readException();
                } finally {
                    parcelObtain2.recycle();
                    parcelObtain.recycle();
                }
            }

            @Override // io.rong.imlib.IHandler
            public void clearMessages(Conversation conversation, IBooleanCallback callback) throws RemoteException {
                Parcel parcelObtain = Parcel.obtain();
                Parcel parcelObtain2 = Parcel.obtain();
                try {
                    parcelObtain.writeInterfaceToken(IHandler.DESCRIPTOR);
                    _Parcel.writeTypedObject(parcelObtain, conversation, 0);
                    parcelObtain.writeStrongInterface(callback);
                    this.mRemote.transact(39, parcelObtain, parcelObtain2, 0);
                    parcelObtain2.readException();
                } finally {
                    parcelObtain2.recycle();
                    parcelObtain.recycle();
                }
            }

            @Override // io.rong.imlib.IHandler
            public void clearMessagesByBatch(List<ClearMessageOption> clearMessageOptionList, IBooleanCallback callback) throws RemoteException {
                Parcel parcelObtain = Parcel.obtain();
                Parcel parcelObtain2 = Parcel.obtain();
                try {
                    parcelObtain.writeInterfaceToken(IHandler.DESCRIPTOR);
                    _Parcel.writeTypedList(parcelObtain, clearMessageOptionList, 0);
                    parcelObtain.writeStrongInterface(callback);
                    this.mRemote.transact(40, parcelObtain, parcelObtain2, 0);
                    parcelObtain2.readException();
                } finally {
                    parcelObtain2.recycle();
                    parcelObtain.recycle();
                }
            }

            @Override // io.rong.imlib.IHandler
            public void clearRemoteMessagesByBatch(List<ClearMessageOption> clearMessageOptionList, boolean isDeleteLocal, IOperationCallback callback) throws RemoteException {
                Parcel parcelObtain = Parcel.obtain();
                Parcel parcelObtain2 = Parcel.obtain();
                try {
                    parcelObtain.writeInterfaceToken(IHandler.DESCRIPTOR);
                    _Parcel.writeTypedList(parcelObtain, clearMessageOptionList, 0);
                    parcelObtain.writeInt(isDeleteLocal ? 1 : 0);
                    parcelObtain.writeStrongInterface(callback);
                    this.mRemote.transact(41, parcelObtain, parcelObtain2, 0);
                    parcelObtain2.readException();
                } finally {
                    parcelObtain2.recycle();
                    parcelObtain.recycle();
                }
            }

            @Override // io.rong.imlib.IHandler
            public void clearMessagesUnreadStatus(Conversation conversation, IBooleanCallback callback) throws RemoteException {
                Parcel parcelObtain = Parcel.obtain();
                Parcel parcelObtain2 = Parcel.obtain();
                try {
                    parcelObtain.writeInterfaceToken(IHandler.DESCRIPTOR);
                    _Parcel.writeTypedObject(parcelObtain, conversation, 0);
                    parcelObtain.writeStrongInterface(callback);
                    this.mRemote.transact(42, parcelObtain, parcelObtain2, 0);
                    parcelObtain2.readException();
                } finally {
                    parcelObtain2.recycle();
                    parcelObtain.recycle();
                }
            }

            @Override // io.rong.imlib.IHandler
            public void setMessageExtra(int messageId, String values, IBooleanCallback callback) throws RemoteException {
                Parcel parcelObtain = Parcel.obtain();
                Parcel parcelObtain2 = Parcel.obtain();
                try {
                    parcelObtain.writeInterfaceToken(IHandler.DESCRIPTOR);
                    parcelObtain.writeInt(messageId);
                    parcelObtain.writeString(values);
                    parcelObtain.writeStrongInterface(callback);
                    this.mRemote.transact(43, parcelObtain, parcelObtain2, 0);
                    parcelObtain2.readException();
                } finally {
                    parcelObtain2.recycle();
                    parcelObtain.recycle();
                }
            }

            @Override // io.rong.imlib.IHandler
            public boolean setMessageReceivedStatus(int messageId, int status) throws RemoteException {
                Parcel parcelObtain = Parcel.obtain();
                Parcel parcelObtain2 = Parcel.obtain();
                try {
                    parcelObtain.writeInterfaceToken(IHandler.DESCRIPTOR);
                    parcelObtain.writeInt(messageId);
                    parcelObtain.writeInt(status);
                    this.mRemote.transact(44, parcelObtain, parcelObtain2, 0);
                    parcelObtain2.readException();
                    return parcelObtain2.readInt() != 0;
                } finally {
                    parcelObtain2.recycle();
                    parcelObtain.recycle();
                }
            }

            @Override // io.rong.imlib.IHandler
            public void setMessageSentStatus(int messageId, int status, IBooleanCallback callback) throws RemoteException {
                Parcel parcelObtain = Parcel.obtain();
                Parcel parcelObtain2 = Parcel.obtain();
                try {
                    parcelObtain.writeInterfaceToken(IHandler.DESCRIPTOR);
                    parcelObtain.writeInt(messageId);
                    parcelObtain.writeInt(status);
                    parcelObtain.writeStrongInterface(callback);
                    this.mRemote.transact(45, parcelObtain, parcelObtain2, 0);
                    parcelObtain2.readException();
                } finally {
                    parcelObtain2.recycle();
                    parcelObtain.recycle();
                }
            }

            @Override // io.rong.imlib.IHandler
            public Message getMessageByUid(String uid) throws RemoteException {
                Parcel parcelObtain = Parcel.obtain();
                Parcel parcelObtain2 = Parcel.obtain();
                try {
                    parcelObtain.writeInterfaceToken(IHandler.DESCRIPTOR);
                    parcelObtain.writeString(uid);
                    this.mRemote.transact(46, parcelObtain, parcelObtain2, 0);
                    parcelObtain2.readException();
                    return (Message) _Parcel.readTypedObject(parcelObtain2, Message.CREATOR);
                } finally {
                    parcelObtain2.recycle();
                    parcelObtain.recycle();
                }
            }

            @Override // io.rong.imlib.IHandler
            public void getTopConversationList(int[] types, String channelId, int countPerBatch, IProgressResultCallback callback) throws RemoteException {
                Parcel parcelObtain = Parcel.obtain();
                Parcel parcelObtain2 = Parcel.obtain();
                try {
                    parcelObtain.writeInterfaceToken(IHandler.DESCRIPTOR);
                    parcelObtain.writeIntArray(types);
                    parcelObtain.writeString(channelId);
                    parcelObtain.writeInt(countPerBatch);
                    parcelObtain.writeStrongInterface(callback);
                    this.mRemote.transact(47, parcelObtain, parcelObtain2, 0);
                    parcelObtain2.readException();
                } finally {
                    parcelObtain2.recycle();
                    parcelObtain.recycle();
                }
            }

            @Override // io.rong.imlib.IHandler
            public void getConversationListByBatch(String channelId, int countPerBatch, IProgressResultCallback callback) throws RemoteException {
                Parcel parcelObtain = Parcel.obtain();
                Parcel parcelObtain2 = Parcel.obtain();
                try {
                    parcelObtain.writeInterfaceToken(IHandler.DESCRIPTOR);
                    parcelObtain.writeString(channelId);
                    parcelObtain.writeInt(countPerBatch);
                    parcelObtain.writeStrongInterface(callback);
                    this.mRemote.transact(48, parcelObtain, parcelObtain2, 0);
                    parcelObtain2.readException();
                } finally {
                    parcelObtain2.recycle();
                    parcelObtain.recycle();
                }
            }

            @Override // io.rong.imlib.IHandler
            public void getUltraGroupConversationListByBatch(int countPerBatch, IProgressResultCallback callback) throws RemoteException {
                Parcel parcelObtain = Parcel.obtain();
                Parcel parcelObtain2 = Parcel.obtain();
                try {
                    parcelObtain.writeInterfaceToken(IHandler.DESCRIPTOR);
                    parcelObtain.writeInt(countPerBatch);
                    parcelObtain.writeStrongInterface(callback);
                    this.mRemote.transact(49, parcelObtain, parcelObtain2, 0);
                    parcelObtain2.readException();
                } finally {
                    parcelObtain2.recycle();
                    parcelObtain.recycle();
                }
            }

            @Override // io.rong.imlib.IHandler
            public void getConversationListOfTypesByBatch(String channelId, int[] types, int countPerBatch, IProgressResultCallback callback) throws RemoteException {
                Parcel parcelObtain = Parcel.obtain();
                Parcel parcelObtain2 = Parcel.obtain();
                try {
                    parcelObtain.writeInterfaceToken(IHandler.DESCRIPTOR);
                    parcelObtain.writeString(channelId);
                    parcelObtain.writeIntArray(types);
                    parcelObtain.writeInt(countPerBatch);
                    parcelObtain.writeStrongInterface(callback);
                    this.mRemote.transact(50, parcelObtain, parcelObtain2, 0);
                    parcelObtain2.readException();
                } finally {
                    parcelObtain2.recycle();
                    parcelObtain.recycle();
                }
            }

            @Override // io.rong.imlib.IHandler
            public void getConversationListByPage(int[] types, long timeStamp, int count, String channelId, boolean topPriority, int countPerBatch, IProgressResultCallback callback) throws RemoteException {
                Parcel parcelObtain = Parcel.obtain();
                Parcel parcelObtain2 = Parcel.obtain();
                try {
                    parcelObtain.writeInterfaceToken(IHandler.DESCRIPTOR);
                    parcelObtain.writeIntArray(types);
                    parcelObtain.writeLong(timeStamp);
                    parcelObtain.writeInt(count);
                    parcelObtain.writeString(channelId);
                    parcelObtain.writeInt(topPriority ? 1 : 0);
                    parcelObtain.writeInt(countPerBatch);
                    parcelObtain.writeStrongInterface(callback);
                    this.mRemote.transact(51, parcelObtain, parcelObtain2, 0);
                    parcelObtain2.readException();
                } finally {
                    parcelObtain2.recycle();
                    parcelObtain.recycle();
                }
            }

            @Override // io.rong.imlib.IHandler
            public void getBlockedConversationList(int[] types, String channelId, IProgressResultCallback callback) throws RemoteException {
                Parcel parcelObtain = Parcel.obtain();
                Parcel parcelObtain2 = Parcel.obtain();
                try {
                    parcelObtain.writeInterfaceToken(IHandler.DESCRIPTOR);
                    parcelObtain.writeIntArray(types);
                    parcelObtain.writeString(channelId);
                    parcelObtain.writeStrongInterface(callback);
                    this.mRemote.transact(52, parcelObtain, parcelObtain2, 0);
                    parcelObtain2.readException();
                } finally {
                    parcelObtain2.recycle();
                    parcelObtain.recycle();
                }
            }

            @Override // io.rong.imlib.IHandler
            public void getConversation(int type, String targetId, String channelId, IResultCallback callback) throws RemoteException {
                Parcel parcelObtain = Parcel.obtain();
                Parcel parcelObtain2 = Parcel.obtain();
                try {
                    parcelObtain.writeInterfaceToken(IHandler.DESCRIPTOR);
                    parcelObtain.writeInt(type);
                    parcelObtain.writeString(targetId);
                    parcelObtain.writeString(channelId);
                    parcelObtain.writeStrongInterface(callback);
                    this.mRemote.transact(53, parcelObtain, parcelObtain2, 0);
                    parcelObtain2.readException();
                } finally {
                    parcelObtain2.recycle();
                    parcelObtain.recycle();
                }
            }

            @Override // io.rong.imlib.IHandler
            public void getConversations(List<ConversationIdentifier> conversationIdentifierList, IProgressResultCallback callback) throws RemoteException {
                Parcel parcelObtain = Parcel.obtain();
                Parcel parcelObtain2 = Parcel.obtain();
                try {
                    parcelObtain.writeInterfaceToken(IHandler.DESCRIPTOR);
                    _Parcel.writeTypedList(parcelObtain, conversationIdentifierList, 0);
                    parcelObtain.writeStrongInterface(callback);
                    this.mRemote.transact(54, parcelObtain, parcelObtain2, 0);
                    parcelObtain2.readException();
                } finally {
                    parcelObtain2.recycle();
                    parcelObtain.recycle();
                }
            }

            @Override // io.rong.imlib.IHandler
            public void getConversationListByFilters(List<ConversationTypeFilter> filters, ConversationListOption option, IProgressResultCallback callback) throws RemoteException {
                Parcel parcelObtain = Parcel.obtain();
                Parcel parcelObtain2 = Parcel.obtain();
                try {
                    parcelObtain.writeInterfaceToken(IHandler.DESCRIPTOR);
                    _Parcel.writeTypedList(parcelObtain, filters, 0);
                    _Parcel.writeTypedObject(parcelObtain, option, 0);
                    parcelObtain.writeStrongInterface(callback);
                    this.mRemote.transact(55, parcelObtain, parcelObtain2, 0);
                    parcelObtain2.readException();
                } finally {
                    parcelObtain2.recycle();
                    parcelObtain.recycle();
                }
            }

            @Override // io.rong.imlib.IHandler
            public void getUnreadMentionMeConversationList(GetUnreadMentionMeConversationListParams params, IProgressResultCallback callback) throws RemoteException {
                Parcel parcelObtain = Parcel.obtain();
                Parcel parcelObtain2 = Parcel.obtain();
                try {
                    parcelObtain.writeInterfaceToken(IHandler.DESCRIPTOR);
                    _Parcel.writeTypedObject(parcelObtain, params, 0);
                    parcelObtain.writeStrongInterface(callback);
                    this.mRemote.transact(56, parcelObtain, parcelObtain2, 0);
                    parcelObtain2.readException();
                } finally {
                    parcelObtain2.recycle();
                    parcelObtain.recycle();
                }
            }

            @Override // io.rong.imlib.IHandler
            public void removeConversation(int type, String targetId, String channelId, IBooleanCallback callback) throws RemoteException {
                Parcel parcelObtain = Parcel.obtain();
                Parcel parcelObtain2 = Parcel.obtain();
                try {
                    parcelObtain.writeInterfaceToken(IHandler.DESCRIPTOR);
                    parcelObtain.writeInt(type);
                    parcelObtain.writeString(targetId);
                    parcelObtain.writeString(channelId);
                    parcelObtain.writeStrongInterface(callback);
                    this.mRemote.transact(57, parcelObtain, parcelObtain2, 0);
                    parcelObtain2.readException();
                } finally {
                    parcelObtain2.recycle();
                    parcelObtain.recycle();
                }
            }

            @Override // io.rong.imlib.IHandler
            public void removeConversations(List<ConversationIdentifier> conversationIdentifierList, IBooleanCallback callback) throws RemoteException {
                Parcel parcelObtain = Parcel.obtain();
                Parcel parcelObtain2 = Parcel.obtain();
                try {
                    parcelObtain.writeInterfaceToken(IHandler.DESCRIPTOR);
                    _Parcel.writeTypedList(parcelObtain, conversationIdentifierList, 0);
                    parcelObtain.writeStrongInterface(callback);
                    this.mRemote.transact(58, parcelObtain, parcelObtain2, 0);
                    parcelObtain2.readException();
                } finally {
                    parcelObtain2.recycle();
                    parcelObtain.recycle();
                }
            }

            @Override // io.rong.imlib.IHandler
            public void batchDeleteConversations(ConversationBatchDeletionParams params, IOperationCallback callback) throws RemoteException {
                Parcel parcelObtain = Parcel.obtain();
                Parcel parcelObtain2 = Parcel.obtain();
                try {
                    parcelObtain.writeInterfaceToken(IHandler.DESCRIPTOR);
                    _Parcel.writeTypedObject(parcelObtain, params, 0);
                    parcelObtain.writeStrongInterface(callback);
                    this.mRemote.transact(59, parcelObtain, parcelObtain2, 0);
                    parcelObtain2.readException();
                } finally {
                    parcelObtain2.recycle();
                    parcelObtain.recycle();
                }
            }

            @Override // io.rong.imlib.IHandler
            public void getConversationNotificationStatus(int type, String targetId, String channelId, ILongCallback callback) throws RemoteException {
                Parcel parcelObtain = Parcel.obtain();
                Parcel parcelObtain2 = Parcel.obtain();
                try {
                    parcelObtain.writeInterfaceToken(IHandler.DESCRIPTOR);
                    parcelObtain.writeInt(type);
                    parcelObtain.writeString(targetId);
                    parcelObtain.writeString(channelId);
                    parcelObtain.writeStrongInterface(callback);
                    this.mRemote.transact(60, parcelObtain, parcelObtain2, 0);
                    parcelObtain2.readException();
                } finally {
                    parcelObtain2.recycle();
                    parcelObtain.recycle();
                }
            }

            @Override // io.rong.imlib.IHandler
            public void setConversationNotificationStatus(int type, String targetId, String channelId, int level, IOperationCallback callback) throws RemoteException {
                Parcel parcelObtain = Parcel.obtain();
                Parcel parcelObtain2 = Parcel.obtain();
                try {
                    parcelObtain.writeInterfaceToken(IHandler.DESCRIPTOR);
                    parcelObtain.writeInt(type);
                    parcelObtain.writeString(targetId);
                    parcelObtain.writeString(channelId);
                    parcelObtain.writeInt(level);
                    parcelObtain.writeStrongInterface(callback);
                    this.mRemote.transact(61, parcelObtain, parcelObtain2, 0);
                    parcelObtain2.readException();
                } finally {
                    parcelObtain2.recycle();
                    parcelObtain.recycle();
                }
            }

            @Override // io.rong.imlib.IHandler
            public void setConversationTopStatus(int type, String targetId, String channelId, boolean isTop, boolean needCreate, boolean needUpdateTime, IBooleanCallback callback) throws RemoteException {
                Parcel parcelObtain = Parcel.obtain();
                Parcel parcelObtain2 = Parcel.obtain();
                try {
                    parcelObtain.writeInterfaceToken(IHandler.DESCRIPTOR);
                    parcelObtain.writeInt(type);
                    parcelObtain.writeString(targetId);
                    parcelObtain.writeString(channelId);
                    int i = 1;
                    parcelObtain.writeInt(isTop ? 1 : 0);
                    parcelObtain.writeInt(needCreate ? 1 : 0);
                    if (!needUpdateTime) {
                        i = 0;
                    }
                    parcelObtain.writeInt(i);
                    parcelObtain.writeStrongInterface(callback);
                    this.mRemote.transact(62, parcelObtain, parcelObtain2, 0);
                    parcelObtain2.readException();
                } finally {
                    parcelObtain2.recycle();
                    parcelObtain.recycle();
                }
            }

            @Override // io.rong.imlib.IHandler
            public void setConversationsTopStatus(List<ConversationIdentifier> conversationIdentifierList, boolean isTop, boolean needCreate, IBooleanCallback callback) throws RemoteException {
                Parcel parcelObtain = Parcel.obtain();
                Parcel parcelObtain2 = Parcel.obtain();
                try {
                    parcelObtain.writeInterfaceToken(IHandler.DESCRIPTOR);
                    _Parcel.writeTypedList(parcelObtain, conversationIdentifierList, 0);
                    int i = 1;
                    parcelObtain.writeInt(isTop ? 1 : 0);
                    if (!needCreate) {
                        i = 0;
                    }
                    parcelObtain.writeInt(i);
                    parcelObtain.writeStrongInterface(callback);
                    this.mRemote.transact(63, parcelObtain, parcelObtain2, 0);
                    parcelObtain2.readException();
                } finally {
                    parcelObtain2.recycle();
                    parcelObtain.recycle();
                }
            }

            @Override // io.rong.imlib.IHandler
            public void clearConversations(String channelId, int[] types, IBooleanCallback callback) throws RemoteException {
                Parcel parcelObtain = Parcel.obtain();
                Parcel parcelObtain2 = Parcel.obtain();
                try {
                    parcelObtain.writeInterfaceToken(IHandler.DESCRIPTOR);
                    parcelObtain.writeString(channelId);
                    parcelObtain.writeIntArray(types);
                    parcelObtain.writeStrongInterface(callback);
                    this.mRemote.transact(64, parcelObtain, parcelObtain2, 0);
                    parcelObtain2.readException();
                } finally {
                    parcelObtain2.recycle();
                    parcelObtain.recycle();
                }
            }

            @Override // io.rong.imlib.IHandler
            public void setNotificationQuietHours(String startTime, int spanMinute, String timeZone, int level, IOperationCallback callback) throws RemoteException {
                Parcel parcelObtain = Parcel.obtain();
                Parcel parcelObtain2 = Parcel.obtain();
                try {
                    parcelObtain.writeInterfaceToken(IHandler.DESCRIPTOR);
                    parcelObtain.writeString(startTime);
                    parcelObtain.writeInt(spanMinute);
                    parcelObtain.writeString(timeZone);
                    parcelObtain.writeInt(level);
                    parcelObtain.writeStrongInterface(callback);
                    this.mRemote.transact(65, parcelObtain, parcelObtain2, 0);
                    parcelObtain2.readException();
                } finally {
                    parcelObtain2.recycle();
                    parcelObtain.recycle();
                }
            }

            @Override // io.rong.imlib.IHandler
            public void removeNotificationQuietHours(IOperationCallback callback) throws RemoteException {
                Parcel parcelObtain = Parcel.obtain();
                Parcel parcelObtain2 = Parcel.obtain();
                try {
                    parcelObtain.writeInterfaceToken(IHandler.DESCRIPTOR);
                    parcelObtain.writeStrongInterface(callback);
                    this.mRemote.transact(66, parcelObtain, parcelObtain2, 0);
                    parcelObtain2.readException();
                } finally {
                    parcelObtain2.recycle();
                    parcelObtain.recycle();
                }
            }

            @Override // io.rong.imlib.IHandler
            public void getNotificationQuietHours(IGetNotificationQuietHoursCallback callback) throws RemoteException {
                Parcel parcelObtain = Parcel.obtain();
                Parcel parcelObtain2 = Parcel.obtain();
                try {
                    parcelObtain.writeInterfaceToken(IHandler.DESCRIPTOR);
                    parcelObtain.writeStrongInterface(callback);
                    this.mRemote.transact(67, parcelObtain, parcelObtain2, 0);
                    parcelObtain2.readException();
                } finally {
                    parcelObtain2.recycle();
                    parcelObtain.recycle();
                }
            }

            @Override // io.rong.imlib.IHandler
            public void updateConversationInfo(int type, String targetId, String channelId, String title, String portait, IBooleanCallback callback) throws RemoteException {
                Parcel parcelObtain = Parcel.obtain();
                Parcel parcelObtain2 = Parcel.obtain();
                try {
                    parcelObtain.writeInterfaceToken(IHandler.DESCRIPTOR);
                    parcelObtain.writeInt(type);
                    parcelObtain.writeString(targetId);
                    parcelObtain.writeString(channelId);
                    parcelObtain.writeString(title);
                    parcelObtain.writeString(portait);
                    parcelObtain.writeStrongInterface(callback);
                    this.mRemote.transact(68, parcelObtain, parcelObtain2, 0);
                    parcelObtain2.readException();
                } finally {
                    parcelObtain2.recycle();
                    parcelObtain.recycle();
                }
            }

            @Override // io.rong.imlib.IHandler
            public void getUnreadConversationListOfTypesByBatch(int[] types, int countPerBatch, IProgressResultCallback callback) throws RemoteException {
                Parcel parcelObtain = Parcel.obtain();
                Parcel parcelObtain2 = Parcel.obtain();
                try {
                    parcelObtain.writeInterfaceToken(IHandler.DESCRIPTOR);
                    parcelObtain.writeIntArray(types);
                    parcelObtain.writeInt(countPerBatch);
                    parcelObtain.writeStrongInterface(callback);
                    this.mRemote.transact(69, parcelObtain, parcelObtain2, 0);
                    parcelObtain2.readException();
                } finally {
                    parcelObtain2.recycle();
                    parcelObtain.recycle();
                }
            }

            @Override // io.rong.imlib.IHandler
            public void setConversationsToTop(List<ConversationIdentifier> conversationIdentifierList, boolean isTop, ConversationTopOption option, IBooleanCallback callback) throws RemoteException {
                Parcel parcelObtain = Parcel.obtain();
                Parcel parcelObtain2 = Parcel.obtain();
                try {
                    parcelObtain.writeInterfaceToken(IHandler.DESCRIPTOR);
                    _Parcel.writeTypedList(parcelObtain, conversationIdentifierList, 0);
                    parcelObtain.writeInt(isTop ? 1 : 0);
                    _Parcel.writeTypedObject(parcelObtain, option, 0);
                    parcelObtain.writeStrongInterface(callback);
                    this.mRemote.transact(70, parcelObtain, parcelObtain2, 0);
                    parcelObtain2.readException();
                } finally {
                    parcelObtain2.recycle();
                    parcelObtain.recycle();
                }
            }

            @Override // io.rong.imlib.IHandler
            public void uploadMedia(Message message, IUploadCallback callback) throws RemoteException {
                Parcel parcelObtain = Parcel.obtain();
                Parcel parcelObtain2 = Parcel.obtain();
                try {
                    parcelObtain.writeInterfaceToken(IHandler.DESCRIPTOR);
                    _Parcel.writeTypedObject(parcelObtain, message, 0);
                    parcelObtain.writeStrongInterface(callback);
                    this.mRemote.transact(71, parcelObtain, parcelObtain2, 0);
                    parcelObtain2.readException();
                } finally {
                    parcelObtain2.recycle();
                    parcelObtain.recycle();
                }
            }

            @Override // io.rong.imlib.IHandler
            public void downloadMedia(Conversation conversation, int mediaType, String imageUrl, IDownloadMediaCallback callback) throws RemoteException {
                Parcel parcelObtain = Parcel.obtain();
                Parcel parcelObtain2 = Parcel.obtain();
                try {
                    parcelObtain.writeInterfaceToken(IHandler.DESCRIPTOR);
                    _Parcel.writeTypedObject(parcelObtain, conversation, 0);
                    parcelObtain.writeInt(mediaType);
                    parcelObtain.writeString(imageUrl);
                    parcelObtain.writeStrongInterface(callback);
                    this.mRemote.transact(72, parcelObtain, parcelObtain2, 0);
                    parcelObtain2.readException();
                } finally {
                    parcelObtain2.recycle();
                    parcelObtain.recycle();
                }
            }

            @Override // io.rong.imlib.IHandler
            public void downloadMediaMessage(Message message, IDownloadMediaMessageCallback callback) throws RemoteException {
                Parcel parcelObtain = Parcel.obtain();
                Parcel parcelObtain2 = Parcel.obtain();
                try {
                    parcelObtain.writeInterfaceToken(IHandler.DESCRIPTOR);
                    _Parcel.writeTypedObject(parcelObtain, message, 0);
                    parcelObtain.writeStrongInterface(callback);
                    this.mRemote.transact(73, parcelObtain, parcelObtain2, 0);
                    parcelObtain2.readException();
                } finally {
                    parcelObtain2.recycle();
                    parcelObtain.recycle();
                }
            }

            @Override // io.rong.imlib.IHandler
            public void downloadMediaFile(String uid, String fileUrl, String fileName, String path, IDownloadMediaFileCallback callback) throws RemoteException {
                Parcel parcelObtain = Parcel.obtain();
                Parcel parcelObtain2 = Parcel.obtain();
                try {
                    parcelObtain.writeInterfaceToken(IHandler.DESCRIPTOR);
                    parcelObtain.writeString(uid);
                    parcelObtain.writeString(fileUrl);
                    parcelObtain.writeString(fileName);
                    parcelObtain.writeString(path);
                    parcelObtain.writeStrongInterface(callback);
                    this.mRemote.transact(74, parcelObtain, parcelObtain2, 0);
                    parcelObtain2.readException();
                } finally {
                    parcelObtain2.recycle();
                    parcelObtain.recycle();
                }
            }

            @Override // io.rong.imlib.IHandler
            public void cancelSendMediaMessage(Message message, IOperationCallback callback) throws RemoteException {
                Parcel parcelObtain = Parcel.obtain();
                Parcel parcelObtain2 = Parcel.obtain();
                try {
                    parcelObtain.writeInterfaceToken(IHandler.DESCRIPTOR);
                    _Parcel.writeTypedObject(parcelObtain, message, 0);
                    parcelObtain.writeStrongInterface(callback);
                    this.mRemote.transact(75, parcelObtain, parcelObtain2, 0);
                    parcelObtain2.readException();
                } finally {
                    parcelObtain2.recycle();
                    parcelObtain.recycle();
                }
            }

            @Override // io.rong.imlib.IHandler
            public void cancelDownloadMediaMessage(Message message, IOperationCallback callback) throws RemoteException {
                Parcel parcelObtain = Parcel.obtain();
                Parcel parcelObtain2 = Parcel.obtain();
                try {
                    parcelObtain.writeInterfaceToken(IHandler.DESCRIPTOR);
                    _Parcel.writeTypedObject(parcelObtain, message, 0);
                    parcelObtain.writeStrongInterface(callback);
                    this.mRemote.transact(76, parcelObtain, parcelObtain2, 0);
                    parcelObtain2.readException();
                } finally {
                    parcelObtain2.recycle();
                    parcelObtain.recycle();
                }
            }

            @Override // io.rong.imlib.IHandler
            public void pauseTransferMediaMessage(Message message, IOperationCallback callback) throws RemoteException {
                Parcel parcelObtain = Parcel.obtain();
                Parcel parcelObtain2 = Parcel.obtain();
                try {
                    parcelObtain.writeInterfaceToken(IHandler.DESCRIPTOR);
                    _Parcel.writeTypedObject(parcelObtain, message, 0);
                    parcelObtain.writeStrongInterface(callback);
                    this.mRemote.transact(77, parcelObtain, parcelObtain2, 0);
                    parcelObtain2.readException();
                } finally {
                    parcelObtain2.recycle();
                    parcelObtain.recycle();
                }
            }

            @Override // io.rong.imlib.IHandler
            public void pauseTransferMediaFile(String tag, IOperationCallback callback) throws RemoteException {
                Parcel parcelObtain = Parcel.obtain();
                Parcel parcelObtain2 = Parcel.obtain();
                try {
                    parcelObtain.writeInterfaceToken(IHandler.DESCRIPTOR);
                    parcelObtain.writeString(tag);
                    parcelObtain.writeStrongInterface(callback);
                    this.mRemote.transact(78, parcelObtain, parcelObtain2, 0);
                    parcelObtain2.readException();
                } finally {
                    parcelObtain2.recycle();
                    parcelObtain.recycle();
                }
            }

            @Override // io.rong.imlib.IHandler
            public boolean getFileDownloadingStatus(String uid) throws RemoteException {
                Parcel parcelObtain = Parcel.obtain();
                Parcel parcelObtain2 = Parcel.obtain();
                try {
                    parcelObtain.writeInterfaceToken(IHandler.DESCRIPTOR);
                    parcelObtain.writeString(uid);
                    this.mRemote.transact(79, parcelObtain, parcelObtain2, 0);
                    parcelObtain2.readException();
                    return parcelObtain2.readInt() != 0;
                } finally {
                    parcelObtain2.recycle();
                    parcelObtain.recycle();
                }
            }

            @Override // io.rong.imlib.IHandler
            public void getDownloadInfo(String tag, IResultCallback callback) throws RemoteException {
                Parcel parcelObtain = Parcel.obtain();
                Parcel parcelObtain2 = Parcel.obtain();
                try {
                    parcelObtain.writeInterfaceToken(IHandler.DESCRIPTOR);
                    parcelObtain.writeString(tag);
                    parcelObtain.writeStrongInterface(callback);
                    this.mRemote.transact(80, parcelObtain, parcelObtain2, 0);
                    parcelObtain2.readException();
                } finally {
                    parcelObtain2.recycle();
                    parcelObtain.recycle();
                }
            }

            @Override // io.rong.imlib.IHandler
            public void supportResumeBrokenTransfer(String url, IBooleanCallback callback) throws RemoteException {
                Parcel parcelObtain = Parcel.obtain();
                Parcel parcelObtain2 = Parcel.obtain();
                try {
                    parcelObtain.writeInterfaceToken(IHandler.DESCRIPTOR);
                    parcelObtain.writeString(url);
                    parcelObtain.writeStrongInterface(callback);
                    this.mRemote.transact(81, parcelObtain, parcelObtain2, 0);
                    parcelObtain2.readException();
                } finally {
                    parcelObtain2.recycle();
                    parcelObtain.recycle();
                }
            }

            @Override // io.rong.imlib.IHandler
            public void cancelAllDownloadMediaMessage(IOperationCallback callback) throws RemoteException {
                Parcel parcelObtain = Parcel.obtain();
                Parcel parcelObtain2 = Parcel.obtain();
                try {
                    parcelObtain.writeInterfaceToken(IHandler.DESCRIPTOR);
                    parcelObtain.writeStrongInterface(callback);
                    this.mRemote.transact(82, parcelObtain, parcelObtain2, 0);
                    parcelObtain2.readException();
                } finally {
                    parcelObtain2.recycle();
                    parcelObtain.recycle();
                }
            }

            @Override // io.rong.imlib.IHandler
            public long getDeltaTime() throws RemoteException {
                Parcel parcelObtain = Parcel.obtain();
                Parcel parcelObtain2 = Parcel.obtain();
                try {
                    parcelObtain.writeInterfaceToken(IHandler.DESCRIPTOR);
                    this.mRemote.transact(83, parcelObtain, parcelObtain2, 0);
                    parcelObtain2.readException();
                    return parcelObtain2.readLong();
                } finally {
                    parcelObtain2.recycle();
                    parcelObtain.recycle();
                }
            }

            @Override // io.rong.imlib.IHandler
            public void recallMessage(String objectName, byte[] content, String pushContent, Message message, boolean disablePush, IOperationCallback callback) throws RemoteException {
                Parcel parcelObtain = Parcel.obtain();
                Parcel parcelObtain2 = Parcel.obtain();
                try {
                    parcelObtain.writeInterfaceToken(IHandler.DESCRIPTOR);
                    parcelObtain.writeString(objectName);
                    parcelObtain.writeByteArray(content);
                    parcelObtain.writeString(pushContent);
                    _Parcel.writeTypedObject(parcelObtain, message, 0);
                    parcelObtain.writeInt(disablePush ? 1 : 0);
                    parcelObtain.writeStrongInterface(callback);
                    this.mRemote.transact(84, parcelObtain, parcelObtain2, 0);
                    parcelObtain2.readException();
                } finally {
                    parcelObtain2.recycle();
                    parcelObtain.recycle();
                }
            }

            @Override // io.rong.imlib.IHandler
            public void addToBlacklist(String userId, IOperationCallback callback) throws RemoteException {
                Parcel parcelObtain = Parcel.obtain();
                Parcel parcelObtain2 = Parcel.obtain();
                try {
                    parcelObtain.writeInterfaceToken(IHandler.DESCRIPTOR);
                    parcelObtain.writeString(userId);
                    parcelObtain.writeStrongInterface(callback);
                    this.mRemote.transact(85, parcelObtain, parcelObtain2, 0);
                    parcelObtain2.readException();
                } finally {
                    parcelObtain2.recycle();
                    parcelObtain.recycle();
                }
            }

            @Override // io.rong.imlib.IHandler
            public void removeFromBlacklist(String userId, IOperationCallback callback) throws RemoteException {
                Parcel parcelObtain = Parcel.obtain();
                Parcel parcelObtain2 = Parcel.obtain();
                try {
                    parcelObtain.writeInterfaceToken(IHandler.DESCRIPTOR);
                    parcelObtain.writeString(userId);
                    parcelObtain.writeStrongInterface(callback);
                    this.mRemote.transact(86, parcelObtain, parcelObtain2, 0);
                    parcelObtain2.readException();
                } finally {
                    parcelObtain2.recycle();
                    parcelObtain.recycle();
                }
            }

            @Override // io.rong.imlib.IHandler
            public void getTextMessageDraft(Conversation conversation, IStringCallback callback) throws RemoteException {
                Parcel parcelObtain = Parcel.obtain();
                Parcel parcelObtain2 = Parcel.obtain();
                try {
                    parcelObtain.writeInterfaceToken(IHandler.DESCRIPTOR);
                    _Parcel.writeTypedObject(parcelObtain, conversation, 0);
                    parcelObtain.writeStrongInterface(callback);
                    this.mRemote.transact(87, parcelObtain, parcelObtain2, 0);
                    parcelObtain2.readException();
                } finally {
                    parcelObtain2.recycle();
                    parcelObtain.recycle();
                }
            }

            @Override // io.rong.imlib.IHandler
            public void saveTextMessageDraft(Conversation conversation, String content, IBooleanCallback callback) throws RemoteException {
                Parcel parcelObtain = Parcel.obtain();
                Parcel parcelObtain2 = Parcel.obtain();
                try {
                    parcelObtain.writeInterfaceToken(IHandler.DESCRIPTOR);
                    _Parcel.writeTypedObject(parcelObtain, conversation, 0);
                    parcelObtain.writeString(content);
                    parcelObtain.writeStrongInterface(callback);
                    this.mRemote.transact(88, parcelObtain, parcelObtain2, 0);
                    parcelObtain2.readException();
                } finally {
                    parcelObtain2.recycle();
                    parcelObtain.recycle();
                }
            }

            @Override // io.rong.imlib.IHandler
            public void clearTextMessageDraft(Conversation conversation, IBooleanCallback callback) throws RemoteException {
                Parcel parcelObtain = Parcel.obtain();
                Parcel parcelObtain2 = Parcel.obtain();
                try {
                    parcelObtain.writeInterfaceToken(IHandler.DESCRIPTOR);
                    _Parcel.writeTypedObject(parcelObtain, conversation, 0);
                    parcelObtain.writeStrongInterface(callback);
                    this.mRemote.transact(89, parcelObtain, parcelObtain2, 0);
                    parcelObtain2.readException();
                } finally {
                    parcelObtain2.recycle();
                    parcelObtain.recycle();
                }
            }

            @Override // io.rong.imlib.IHandler
            public void getBlacklist(IStringCallback callback) throws RemoteException {
                Parcel parcelObtain = Parcel.obtain();
                Parcel parcelObtain2 = Parcel.obtain();
                try {
                    parcelObtain.writeInterfaceToken(IHandler.DESCRIPTOR);
                    parcelObtain.writeStrongInterface(callback);
                    this.mRemote.transact(90, parcelObtain, parcelObtain2, 0);
                    parcelObtain2.readException();
                } finally {
                    parcelObtain2.recycle();
                    parcelObtain.recycle();
                }
            }

            @Override // io.rong.imlib.IHandler
            public void getBlacklistStatus(String userId, IIntegerCallback callback) throws RemoteException {
                Parcel parcelObtain = Parcel.obtain();
                Parcel parcelObtain2 = Parcel.obtain();
                try {
                    parcelObtain.writeInterfaceToken(IHandler.DESCRIPTOR);
                    parcelObtain.writeString(userId);
                    parcelObtain.writeStrongInterface(callback);
                    this.mRemote.transact(91, parcelObtain, parcelObtain2, 0);
                    parcelObtain2.readException();
                } finally {
                    parcelObtain2.recycle();
                    parcelObtain.recycle();
                }
            }

            @Override // io.rong.imlib.IHandler
            public void getMediaUploadAuthorInfo(String fileName, String url, IResultCallback callback) throws RemoteException {
                Parcel parcelObtain = Parcel.obtain();
                Parcel parcelObtain2 = Parcel.obtain();
                try {
                    parcelObtain.writeInterfaceToken(IHandler.DESCRIPTOR);
                    parcelObtain.writeString(fileName);
                    parcelObtain.writeString(url);
                    parcelObtain.writeStrongInterface(callback);
                    this.mRemote.transact(92, parcelObtain, parcelObtain2, 0);
                    parcelObtain2.readException();
                } finally {
                    parcelObtain2.recycle();
                    parcelObtain.recycle();
                }
            }

            @Override // io.rong.imlib.IHandler
            public void updateMessageReceiptStatus(String targetId, int categoryId, String channelId, long timestamp, IBooleanCallback callback) throws RemoteException {
                Parcel parcelObtain = Parcel.obtain();
                Parcel parcelObtain2 = Parcel.obtain();
                try {
                    parcelObtain.writeInterfaceToken(IHandler.DESCRIPTOR);
                    parcelObtain.writeString(targetId);
                    parcelObtain.writeInt(categoryId);
                    parcelObtain.writeString(channelId);
                    parcelObtain.writeLong(timestamp);
                    parcelObtain.writeStrongInterface(callback);
                    this.mRemote.transact(93, parcelObtain, parcelObtain2, 0);
                    parcelObtain2.readException();
                } finally {
                    parcelObtain2.recycle();
                    parcelObtain.recycle();
                }
            }

            @Override // io.rong.imlib.IHandler
            public void clearUnreadByReceipt(int conversationType, String targetId, String channelId, long timestamp, IBooleanCallback callback) throws RemoteException {
                Parcel parcelObtain = Parcel.obtain();
                Parcel parcelObtain2 = Parcel.obtain();
                try {
                    parcelObtain.writeInterfaceToken(IHandler.DESCRIPTOR);
                    parcelObtain.writeInt(conversationType);
                    parcelObtain.writeString(targetId);
                    parcelObtain.writeString(channelId);
                    parcelObtain.writeLong(timestamp);
                    parcelObtain.writeStrongInterface(callback);
                    this.mRemote.transact(94, parcelObtain, parcelObtain2, 0);
                    parcelObtain2.readException();
                } finally {
                    parcelObtain2.recycle();
                    parcelObtain.recycle();
                }
            }

            @Override // io.rong.imlib.IHandler
            public long getSendTimeByMessageId(int messageId) throws RemoteException {
                Parcel parcelObtain = Parcel.obtain();
                Parcel parcelObtain2 = Parcel.obtain();
                try {
                    parcelObtain.writeInterfaceToken(IHandler.DESCRIPTOR);
                    parcelObtain.writeInt(messageId);
                    this.mRemote.transact(95, parcelObtain, parcelObtain2, 0);
                    parcelObtain2.readException();
                    return parcelObtain2.readLong();
                } finally {
                    parcelObtain2.recycle();
                    parcelObtain.recycle();
                }
            }

            @Override // io.rong.imlib.IHandler
            public void getVoIPKey(int engineType, String channelName, String extra, IStringCallback callback) throws RemoteException {
                Parcel parcelObtain = Parcel.obtain();
                Parcel parcelObtain2 = Parcel.obtain();
                try {
                    parcelObtain.writeInterfaceToken(IHandler.DESCRIPTOR);
                    parcelObtain.writeInt(engineType);
                    parcelObtain.writeString(channelName);
                    parcelObtain.writeString(extra);
                    parcelObtain.writeStrongInterface(callback);
                    this.mRemote.transact(96, parcelObtain, parcelObtain2, 0);
                    parcelObtain2.readException();
                } finally {
                    parcelObtain2.recycle();
                    parcelObtain.recycle();
                }
            }

            @Override // io.rong.imlib.IHandler
            public String getVoIPCallInfo() throws RemoteException {
                Parcel parcelObtain = Parcel.obtain();
                Parcel parcelObtain2 = Parcel.obtain();
                try {
                    parcelObtain.writeInterfaceToken(IHandler.DESCRIPTOR);
                    this.mRemote.transact(97, parcelObtain, parcelObtain2, 0);
                    parcelObtain2.readException();
                    return parcelObtain2.readString();
                } finally {
                    parcelObtain2.recycle();
                    parcelObtain.recycle();
                }
            }

            @Override // io.rong.imlib.IHandler
            public boolean isGzipEnabled() throws RemoteException {
                Parcel parcelObtain = Parcel.obtain();
                Parcel parcelObtain2 = Parcel.obtain();
                try {
                    parcelObtain.writeInterfaceToken(IHandler.DESCRIPTOR);
                    this.mRemote.transact(98, parcelObtain, parcelObtain2, 0);
                    parcelObtain2.readException();
                    return parcelObtain2.readInt() != 0;
                } finally {
                    parcelObtain2.recycle();
                    parcelObtain.recycle();
                }
            }

            @Override // io.rong.imlib.IHandler
            public String getCurrentUserId() throws RemoteException {
                Parcel parcelObtain = Parcel.obtain();
                Parcel parcelObtain2 = Parcel.obtain();
                try {
                    parcelObtain.writeInterfaceToken(IHandler.DESCRIPTOR);
                    this.mRemote.transact(99, parcelObtain, parcelObtain2, 0);
                    parcelObtain2.readException();
                    return parcelObtain2.readString();
                } finally {
                    parcelObtain2.recycle();
                    parcelObtain.recycle();
                }
            }

            @Override // io.rong.imlib.IHandler
            public String getNavPreferenceValue(String navPreferenceKey) throws RemoteException {
                Parcel parcelObtain = Parcel.obtain();
                Parcel parcelObtain2 = Parcel.obtain();
                try {
                    parcelObtain.writeInterfaceToken(IHandler.DESCRIPTOR);
                    parcelObtain.writeString(navPreferenceKey);
                    this.mRemote.transact(100, parcelObtain, parcelObtain2, 0);
                    parcelObtain2.readException();
                    return parcelObtain2.readString();
                } finally {
                    parcelObtain2.recycle();
                    parcelObtain.recycle();
                }
            }

            @Override // io.rong.imlib.IHandler
            public void requestNav(String appKey, String token, boolean notify, int reason) throws RemoteException {
                Parcel parcelObtain = Parcel.obtain();
                Parcel parcelObtain2 = Parcel.obtain();
                try {
                    parcelObtain.writeInterfaceToken(IHandler.DESCRIPTOR);
                    parcelObtain.writeString(appKey);
                    parcelObtain.writeString(token);
                    parcelObtain.writeInt(notify ? 1 : 0);
                    parcelObtain.writeInt(reason);
                    this.mRemote.transact(101, parcelObtain, parcelObtain2, 0);
                    parcelObtain2.readException();
                } finally {
                    parcelObtain2.recycle();
                    parcelObtain.recycle();
                }
            }

            @Override // io.rong.imlib.IHandler
            public void addNaviObserver(INavigationObserver observer) throws RemoteException {
                Parcel parcelObtain = Parcel.obtain();
                Parcel parcelObtain2 = Parcel.obtain();
                try {
                    parcelObtain.writeInterfaceToken(IHandler.DESCRIPTOR);
                    parcelObtain.writeStrongInterface(observer);
                    this.mRemote.transact(102, parcelObtain, parcelObtain2, 0);
                    parcelObtain2.readException();
                } finally {
                    parcelObtain2.recycle();
                    parcelObtain.recycle();
                }
            }

            @Override // io.rong.imlib.IHandler
            public void setInitOption(InitOption initOption) throws RemoteException {
                Parcel parcelObtain = Parcel.obtain();
                Parcel parcelObtain2 = Parcel.obtain();
                try {
                    parcelObtain.writeInterfaceToken(IHandler.DESCRIPTOR);
                    _Parcel.writeTypedObject(parcelObtain, initOption, 0);
                    this.mRemote.transact(103, parcelObtain, parcelObtain2, 0);
                    parcelObtain2.readException();
                } finally {
                    parcelObtain2.recycle();
                    parcelObtain.recycle();
                }
            }

            @Override // io.rong.imlib.IHandler
            public boolean setMessageContent(int messageId, byte[] messageContent, String objectName, String searchWord) throws RemoteException {
                Parcel parcelObtain = Parcel.obtain();
                Parcel parcelObtain2 = Parcel.obtain();
                try {
                    parcelObtain.writeInterfaceToken(IHandler.DESCRIPTOR);
                    parcelObtain.writeInt(messageId);
                    parcelObtain.writeByteArray(messageContent);
                    parcelObtain.writeString(objectName);
                    parcelObtain.writeString(searchWord);
                    this.mRemote.transact(104, parcelObtain, parcelObtain2, 0);
                    parcelObtain2.readException();
                    return parcelObtain2.readInt() != 0;
                } finally {
                    parcelObtain2.recycle();
                    parcelObtain.recycle();
                }
            }

            @Override // io.rong.imlib.IHandler
            public void getUnreadMentionedMessages(int conversationType, String targetId, String channelId, int count, boolean desc, int countPerBatch, IProgressResultCallback callback) throws RemoteException {
                Parcel parcelObtain = Parcel.obtain();
                Parcel parcelObtain2 = Parcel.obtain();
                try {
                    parcelObtain.writeInterfaceToken(IHandler.DESCRIPTOR);
                    parcelObtain.writeInt(conversationType);
                    parcelObtain.writeString(targetId);
                    parcelObtain.writeString(channelId);
                    parcelObtain.writeInt(count);
                    parcelObtain.writeInt(desc ? 1 : 0);
                    parcelObtain.writeInt(countPerBatch);
                    parcelObtain.writeStrongInterface(callback);
                    this.mRemote.transact(105, parcelObtain, parcelObtain2, 0);
                    parcelObtain2.readException();
                } finally {
                    parcelObtain2.recycle();
                    parcelObtain.recycle();
                }
            }

            @Override // io.rong.imlib.IHandler
            public boolean updateReadReceiptRequestInfo(String msgUId, String info) throws RemoteException {
                Parcel parcelObtain = Parcel.obtain();
                Parcel parcelObtain2 = Parcel.obtain();
                try {
                    parcelObtain.writeInterfaceToken(IHandler.DESCRIPTOR);
                    parcelObtain.writeString(msgUId);
                    parcelObtain.writeString(info);
                    this.mRemote.transact(106, parcelObtain, parcelObtain2, 0);
                    parcelObtain2.readException();
                    return parcelObtain2.readInt() != 0;
                } finally {
                    parcelObtain2.recycle();
                    parcelObtain.recycle();
                }
            }

            @Override // io.rong.imlib.IHandler
            public void registerCmdMsgType(String objName) throws RemoteException {
                Parcel parcelObtain = Parcel.obtain();
                Parcel parcelObtain2 = Parcel.obtain();
                try {
                    parcelObtain.writeInterfaceToken(IHandler.DESCRIPTOR);
                    parcelObtain.writeString(objName);
                    this.mRemote.transact(107, parcelObtain, parcelObtain2, 0);
                    parcelObtain2.readException();
                } finally {
                    parcelObtain2.recycle();
                    parcelObtain.recycle();
                }
            }

            @Override // io.rong.imlib.IHandler
            public void registerCmdMsgTypes(List<String> objNameList) throws RemoteException {
                Parcel parcelObtain = Parcel.obtain();
                Parcel parcelObtain2 = Parcel.obtain();
                try {
                    parcelObtain.writeInterfaceToken(IHandler.DESCRIPTOR);
                    parcelObtain.writeStringList(objNameList);
                    this.mRemote.transact(108, parcelObtain, parcelObtain2, 0);
                    parcelObtain2.readException();
                } finally {
                    parcelObtain2.recycle();
                    parcelObtain.recycle();
                }
            }

            @Override // io.rong.imlib.IHandler
            public void registerDeleteMessageType(List<String> objNames) throws RemoteException {
                Parcel parcelObtain = Parcel.obtain();
                Parcel parcelObtain2 = Parcel.obtain();
                try {
                    parcelObtain.writeInterfaceToken(IHandler.DESCRIPTOR);
                    parcelObtain.writeStringList(objNames);
                    this.mRemote.transact(109, parcelObtain, parcelObtain2, 0);
                    parcelObtain2.readException();
                } finally {
                    parcelObtain2.recycle();
                    parcelObtain.recycle();
                }
            }

            @Override // io.rong.imlib.IHandler
            public void searchMessagesForChannels(String targetId, int conversationType, String[] channelIds, String keyword, int limit, long timestamp, IProgressResultCallback callback) throws RemoteException {
                Parcel parcelObtain = Parcel.obtain();
                Parcel parcelObtain2 = Parcel.obtain();
                try {
                    parcelObtain.writeInterfaceToken(IHandler.DESCRIPTOR);
                    parcelObtain.writeString(targetId);
                    parcelObtain.writeInt(conversationType);
                    parcelObtain.writeStringArray(channelIds);
                    parcelObtain.writeString(keyword);
                    parcelObtain.writeInt(limit);
                    parcelObtain.writeLong(timestamp);
                    parcelObtain.writeStrongInterface(callback);
                    this.mRemote.transact(110, parcelObtain, parcelObtain2, 0);
                    parcelObtain2.readException();
                } finally {
                    parcelObtain2.recycle();
                    parcelObtain.recycle();
                }
            }

            @Override // io.rong.imlib.IHandler
            public void searchMessagesByUserForChannels(String targetId, int conversationType, String[] channelIds, String userId, int limit, long timestamp, IProgressResultCallback callback) throws RemoteException {
                Parcel parcelObtain = Parcel.obtain();
                Parcel parcelObtain2 = Parcel.obtain();
                try {
                    parcelObtain.writeInterfaceToken(IHandler.DESCRIPTOR);
                    parcelObtain.writeString(targetId);
                    parcelObtain.writeInt(conversationType);
                    parcelObtain.writeStringArray(channelIds);
                    parcelObtain.writeString(userId);
                    parcelObtain.writeInt(limit);
                    parcelObtain.writeLong(timestamp);
                    parcelObtain.writeStrongInterface(callback);
                    this.mRemote.transact(111, parcelObtain, parcelObtain2, 0);
                    parcelObtain2.readException();
                } finally {
                    parcelObtain2.recycle();
                    parcelObtain.recycle();
                }
            }

            @Override // io.rong.imlib.IHandler
            public void searchMessagesByUserForAllChannel(String targetId, int conversationType, String userId, int limit, long timestamp, IProgressResultCallback callback) throws RemoteException {
                Parcel parcelObtain = Parcel.obtain();
                Parcel parcelObtain2 = Parcel.obtain();
                try {
                    parcelObtain.writeInterfaceToken(IHandler.DESCRIPTOR);
                    parcelObtain.writeString(targetId);
                    parcelObtain.writeInt(conversationType);
                    parcelObtain.writeString(userId);
                    parcelObtain.writeInt(limit);
                    parcelObtain.writeLong(timestamp);
                    parcelObtain.writeStrongInterface(callback);
                    this.mRemote.transact(112, parcelObtain, parcelObtain2, 0);
                    parcelObtain2.readException();
                } finally {
                    parcelObtain2.recycle();
                    parcelObtain.recycle();
                }
            }

            @Override // io.rong.imlib.IHandler
            public void searchMessages(String targetId, int conversationType, String channelId, String keyword, int count, long timestamp, IProgressResultCallback callback) throws RemoteException {
                Parcel parcelObtain = Parcel.obtain();
                Parcel parcelObtain2 = Parcel.obtain();
                try {
                    parcelObtain.writeInterfaceToken(IHandler.DESCRIPTOR);
                    parcelObtain.writeString(targetId);
                    parcelObtain.writeInt(conversationType);
                    parcelObtain.writeString(channelId);
                    parcelObtain.writeString(keyword);
                    parcelObtain.writeInt(count);
                    parcelObtain.writeLong(timestamp);
                    parcelObtain.writeStrongInterface(callback);
                    this.mRemote.transact(113, parcelObtain, parcelObtain2, 0);
                    parcelObtain2.readException();
                } finally {
                    parcelObtain2.recycle();
                    parcelObtain.recycle();
                }
            }

            @Override // io.rong.imlib.IHandler
            public void searchMessagesByUser(String targetId, int conversationType, String channelId, String userId, int count, long timestamp, IProgressResultCallback callback) throws RemoteException {
                Parcel parcelObtain = Parcel.obtain();
                Parcel parcelObtain2 = Parcel.obtain();
                try {
                    parcelObtain.writeInterfaceToken(IHandler.DESCRIPTOR);
                    parcelObtain.writeString(targetId);
                    parcelObtain.writeInt(conversationType);
                    parcelObtain.writeString(channelId);
                    parcelObtain.writeString(userId);
                    parcelObtain.writeInt(count);
                    parcelObtain.writeLong(timestamp);
                    parcelObtain.writeStrongInterface(callback);
                    this.mRemote.transact(114, parcelObtain, parcelObtain2, 0);
                    parcelObtain2.readException();
                } finally {
                    parcelObtain2.recycle();
                    parcelObtain.recycle();
                }
            }

            @Override // io.rong.imlib.IHandler
            public void searchMessagesByTimestamp(String targetId, int conversationType, String channelId, String keyword, long startTime, long endTime, int offset, int limit, IProgressResultCallback callback) throws RemoteException {
                Parcel parcelObtain = Parcel.obtain();
                Parcel parcelObtain2 = Parcel.obtain();
                try {
                    parcelObtain.writeInterfaceToken(IHandler.DESCRIPTOR);
                    parcelObtain.writeString(targetId);
                    parcelObtain.writeInt(conversationType);
                    parcelObtain.writeString(channelId);
                    parcelObtain.writeString(keyword);
                    parcelObtain.writeLong(startTime);
                    parcelObtain.writeLong(endTime);
                    parcelObtain.writeInt(offset);
                    parcelObtain.writeInt(limit);
                    parcelObtain.writeStrongInterface(callback);
                    this.mRemote.transact(115, parcelObtain, parcelObtain2, 0);
                    parcelObtain2.readException();
                } finally {
                    parcelObtain2.recycle();
                    parcelObtain.recycle();
                }
            }

            @Override // io.rong.imlib.IHandler
            public List<Message> searchMessagesByContent(String targetId, int conversationType, String channelId, String keyword, String[] objectNameList, int limit, long startTime) throws RemoteException {
                Parcel parcelObtain = Parcel.obtain();
                Parcel parcelObtain2 = Parcel.obtain();
                try {
                    parcelObtain.writeInterfaceToken(IHandler.DESCRIPTOR);
                    parcelObtain.writeString(targetId);
                    parcelObtain.writeInt(conversationType);
                    parcelObtain.writeString(channelId);
                    parcelObtain.writeString(keyword);
                    parcelObtain.writeStringArray(objectNameList);
                    parcelObtain.writeInt(limit);
                    parcelObtain.writeLong(startTime);
                    this.mRemote.transact(116, parcelObtain, parcelObtain2, 0);
                    parcelObtain2.readException();
                    return parcelObtain2.createTypedArrayList(Message.CREATOR);
                } finally {
                    parcelObtain2.recycle();
                    parcelObtain.recycle();
                }
            }

            @Override // io.rong.imlib.IHandler
            public void searchConversations(String keyword, int[] conversationTypes, String[] objName, String channelId, IProgressResultCallback callback) throws RemoteException {
                Parcel parcelObtain = Parcel.obtain();
                Parcel parcelObtain2 = Parcel.obtain();
                try {
                    parcelObtain.writeInterfaceToken(IHandler.DESCRIPTOR);
                    parcelObtain.writeString(keyword);
                    parcelObtain.writeIntArray(conversationTypes);
                    parcelObtain.writeStringArray(objName);
                    parcelObtain.writeString(channelId);
                    parcelObtain.writeStrongInterface(callback);
                    this.mRemote.transact(117, parcelObtain, parcelObtain2, 0);
                    parcelObtain2.readException();
                } finally {
                    parcelObtain2.recycle();
                    parcelObtain.recycle();
                }
            }

            @Override // io.rong.imlib.IHandler
            public void searchMessagesWithParams(SearchMessageParams params, IProgressExResultCallback callback) throws RemoteException {
                Parcel parcelObtain = Parcel.obtain();
                Parcel parcelObtain2 = Parcel.obtain();
                try {
                    parcelObtain.writeInterfaceToken(IHandler.DESCRIPTOR);
                    _Parcel.writeTypedObject(parcelObtain, params, 0);
                    parcelObtain.writeStrongInterface(callback);
                    this.mRemote.transact(118, parcelObtain, parcelObtain2, 0);
                    parcelObtain2.readException();
                } finally {
                    parcelObtain2.recycle();
                    parcelObtain.recycle();
                }
            }

            @Override // io.rong.imlib.IHandler
            public void getMatchedMessages(String targetId, int conversationType, String channelId, long timestamp, int before, int after, IProgressResultCallback callback) throws RemoteException {
                Parcel parcelObtain = Parcel.obtain();
                Parcel parcelObtain2 = Parcel.obtain();
                try {
                    parcelObtain.writeInterfaceToken(IHandler.DESCRIPTOR);
                    parcelObtain.writeString(targetId);
                    parcelObtain.writeInt(conversationType);
                    parcelObtain.writeString(channelId);
                    parcelObtain.writeLong(timestamp);
                    parcelObtain.writeInt(before);
                    parcelObtain.writeInt(after);
                    parcelObtain.writeStrongInterface(callback);
                    this.mRemote.transact(119, parcelObtain, parcelObtain2, 0);
                    parcelObtain2.readException();
                } finally {
                    parcelObtain2.recycle();
                    parcelObtain.recycle();
                }
            }

            @Override // io.rong.imlib.IHandler
            public void getVendorToken(IStringCallback callback) throws RemoteException {
                Parcel parcelObtain = Parcel.obtain();
                Parcel parcelObtain2 = Parcel.obtain();
                try {
                    parcelObtain.writeInterfaceToken(IHandler.DESCRIPTOR);
                    parcelObtain.writeStrongInterface(callback);
                    this.mRemote.transact(120, parcelObtain, parcelObtain2, 0);
                    parcelObtain2.readException();
                } finally {
                    parcelObtain2.recycle();
                    parcelObtain.recycle();
                }
            }

            @Override // io.rong.imlib.IHandler
            public void writeFwLog(int level, int type, String tag, String metaJson, long timestamp, boolean writeDb) throws RemoteException {
                Parcel parcelObtain = Parcel.obtain();
                Parcel parcelObtain2 = Parcel.obtain();
                try {
                    parcelObtain.writeInterfaceToken(IHandler.DESCRIPTOR);
                    parcelObtain.writeInt(level);
                    parcelObtain.writeInt(type);
                    parcelObtain.writeString(tag);
                    parcelObtain.writeString(metaJson);
                    parcelObtain.writeLong(timestamp);
                    parcelObtain.writeInt(writeDb ? 1 : 0);
                    this.mRemote.transact(121, parcelObtain, parcelObtain2, 0);
                    parcelObtain2.readException();
                } finally {
                    parcelObtain2.recycle();
                    parcelObtain.recycle();
                }
            }

            @Override // io.rong.imlib.IHandler
            public void setLogListener(IStringCallback listener) throws RemoteException {
                Parcel parcelObtain = Parcel.obtain();
                Parcel parcelObtain2 = Parcel.obtain();
                try {
                    parcelObtain.writeInterfaceToken(IHandler.DESCRIPTOR);
                    parcelObtain.writeStrongInterface(listener);
                    this.mRemote.transact(122, parcelObtain, parcelObtain2, 0);
                    parcelObtain2.readException();
                } finally {
                    parcelObtain2.recycle();
                    parcelObtain.recycle();
                }
            }

            @Override // io.rong.imlib.IHandler
            public void getOfflineMessageDuration(IStringCallback callback) throws RemoteException {
                Parcel parcelObtain = Parcel.obtain();
                Parcel parcelObtain2 = Parcel.obtain();
                try {
                    parcelObtain.writeInterfaceToken(IHandler.DESCRIPTOR);
                    parcelObtain.writeStrongInterface(callback);
                    this.mRemote.transact(123, parcelObtain, parcelObtain2, 0);
                    parcelObtain2.readException();
                } finally {
                    parcelObtain2.recycle();
                    parcelObtain.recycle();
                }
            }

            @Override // io.rong.imlib.IHandler
            public void setOfflineMessageDuration(String duration, ILongCallback callback) throws RemoteException {
                Parcel parcelObtain = Parcel.obtain();
                Parcel parcelObtain2 = Parcel.obtain();
                try {
                    parcelObtain.writeInterfaceToken(IHandler.DESCRIPTOR);
                    parcelObtain.writeString(duration);
                    parcelObtain.writeStrongInterface(callback);
                    this.mRemote.transact(124, parcelObtain, parcelObtain2, 0);
                    parcelObtain2.readException();
                } finally {
                    parcelObtain2.recycle();
                    parcelObtain.recycle();
                }
            }

            @Override // io.rong.imlib.IHandler
            public void switchAppKey(String appKey, String deviceId) throws RemoteException {
                Parcel parcelObtain = Parcel.obtain();
                Parcel parcelObtain2 = Parcel.obtain();
                try {
                    parcelObtain.writeInterfaceToken(IHandler.DESCRIPTOR);
                    parcelObtain.writeString(appKey);
                    parcelObtain.writeString(deviceId);
                    this.mRemote.transact(125, parcelObtain, parcelObtain2, 0);
                    parcelObtain2.readException();
                } finally {
                    parcelObtain2.recycle();
                    parcelObtain.recycle();
                }
            }

            @Override // io.rong.imlib.IHandler
            public void getTheFirstUnreadMessage(int conversationType, String targetId, String channelId, IResultCallback callback) throws RemoteException {
                Parcel parcelObtain = Parcel.obtain();
                Parcel parcelObtain2 = Parcel.obtain();
                try {
                    parcelObtain.writeInterfaceToken(IHandler.DESCRIPTOR);
                    parcelObtain.writeInt(conversationType);
                    parcelObtain.writeString(targetId);
                    parcelObtain.writeString(channelId);
                    parcelObtain.writeStrongInterface(callback);
                    this.mRemote.transact(126, parcelObtain, parcelObtain2, 0);
                    parcelObtain2.readException();
                } finally {
                    parcelObtain2.recycle();
                    parcelObtain.recycle();
                }
            }

            @Override // io.rong.imlib.IHandler
            public void setMessageReadTime(long messageId, long timestamp, IBooleanCallback callback) throws RemoteException {
                Parcel parcelObtain = Parcel.obtain();
                Parcel parcelObtain2 = Parcel.obtain();
                try {
                    parcelObtain.writeInterfaceToken(IHandler.DESCRIPTOR);
                    parcelObtain.writeLong(messageId);
                    parcelObtain.writeLong(timestamp);
                    parcelObtain.writeStrongInterface(callback);
                    this.mRemote.transact(Stub.TRANSACTION_setMessageReadTime, parcelObtain, parcelObtain2, 0);
                    parcelObtain2.readException();
                } finally {
                    parcelObtain2.recycle();
                    parcelObtain.recycle();
                }
            }

            @Override // io.rong.imlib.IHandler
            public void cancelSDKHeartBeat() throws RemoteException {
                Parcel parcelObtain = Parcel.obtain();
                Parcel parcelObtain2 = Parcel.obtain();
                try {
                    parcelObtain.writeInterfaceToken(IHandler.DESCRIPTOR);
                    this.mRemote.transact(128, parcelObtain, parcelObtain2, 0);
                    parcelObtain2.readException();
                } finally {
                    parcelObtain2.recycle();
                    parcelObtain.recycle();
                }
            }

            @Override // io.rong.imlib.IHandler
            public void sendPing() throws RemoteException {
                Parcel parcelObtain = Parcel.obtain();
                Parcel parcelObtain2 = Parcel.obtain();
                try {
                    parcelObtain.writeInterfaceToken(IHandler.DESCRIPTOR);
                    this.mRemote.transact(129, parcelObtain, parcelObtain2, 0);
                    parcelObtain2.readException();
                } finally {
                    parcelObtain2.recycle();
                    parcelObtain.recycle();
                }
            }

            @Override // io.rong.imlib.IHandler
            public void setUserPolicy(boolean enable) throws RemoteException {
                Parcel parcelObtain = Parcel.obtain();
                Parcel parcelObtain2 = Parcel.obtain();
                try {
                    parcelObtain.writeInterfaceToken(IHandler.DESCRIPTOR);
                    parcelObtain.writeInt(enable ? 1 : 0);
                    this.mRemote.transact(130, parcelObtain, parcelObtain2, 0);
                    parcelObtain2.readException();
                } finally {
                    parcelObtain2.recycle();
                    parcelObtain.recycle();
                }
            }

            @Override // io.rong.imlib.IHandler
            public void setReconnectKickEnable(boolean enable) throws RemoteException {
                Parcel parcelObtain = Parcel.obtain();
                Parcel parcelObtain2 = Parcel.obtain();
                try {
                    parcelObtain.writeInterfaceToken(IHandler.DESCRIPTOR);
                    parcelObtain.writeInt(enable ? 1 : 0);
                    this.mRemote.transact(131, parcelObtain, parcelObtain2, 0);
                    parcelObtain2.readException();
                } finally {
                    parcelObtain2.recycle();
                    parcelObtain.recycle();
                }
            }

            @Override // io.rong.imlib.IHandler
            public int getVideoLimitTime() throws RemoteException {
                Parcel parcelObtain = Parcel.obtain();
                Parcel parcelObtain2 = Parcel.obtain();
                try {
                    parcelObtain.writeInterfaceToken(IHandler.DESCRIPTOR);
                    this.mRemote.transact(Stub.TRANSACTION_getVideoLimitTime, parcelObtain, parcelObtain2, 0);
                    parcelObtain2.readException();
                    return parcelObtain2.readInt();
                } finally {
                    parcelObtain2.recycle();
                    parcelObtain.recycle();
                }
            }

            @Override // io.rong.imlib.IHandler
            public int getGIFLimitSize() throws RemoteException {
                Parcel parcelObtain = Parcel.obtain();
                Parcel parcelObtain2 = Parcel.obtain();
                try {
                    parcelObtain.writeInterfaceToken(IHandler.DESCRIPTOR);
                    this.mRemote.transact(133, parcelObtain, parcelObtain2, 0);
                    parcelObtain2.readException();
                    return parcelObtain2.readInt();
                } finally {
                    parcelObtain2.recycle();
                    parcelObtain.recycle();
                }
            }

            @Override // io.rong.imlib.IHandler
            public String getMinioOSSAddr() throws RemoteException {
                Parcel parcelObtain = Parcel.obtain();
                Parcel parcelObtain2 = Parcel.obtain();
                try {
                    parcelObtain.writeInterfaceToken(IHandler.DESCRIPTOR);
                    this.mRemote.transact(134, parcelObtain, parcelObtain2, 0);
                    parcelObtain2.readException();
                    return parcelObtain2.readString();
                } finally {
                    parcelObtain2.recycle();
                    parcelObtain.recycle();
                }
            }

            @Override // io.rong.imlib.IHandler
            public void setUserProfileListener(UserProfileSettingListener listener) throws RemoteException {
                Parcel parcelObtain = Parcel.obtain();
                Parcel parcelObtain2 = Parcel.obtain();
                try {
                    parcelObtain.writeInterfaceToken(IHandler.DESCRIPTOR);
                    parcelObtain.writeStrongInterface(listener);
                    this.mRemote.transact(135, parcelObtain, parcelObtain2, 0);
                    parcelObtain2.readException();
                } finally {
                    parcelObtain2.recycle();
                    parcelObtain.recycle();
                }
            }

            @Override // io.rong.imlib.IHandler
            public void setConversationStatusListener(ConversationStatusListener listener) throws RemoteException {
                Parcel parcelObtain = Parcel.obtain();
                Parcel parcelObtain2 = Parcel.obtain();
                try {
                    parcelObtain.writeInterfaceToken(IHandler.DESCRIPTOR);
                    parcelObtain.writeStrongInterface(listener);
                    this.mRemote.transact(136, parcelObtain, parcelObtain2, 0);
                    parcelObtain2.readException();
                } finally {
                    parcelObtain2.recycle();
                    parcelObtain.recycle();
                }
            }

            @Override // io.rong.imlib.IHandler
            public void setConversationListener(IConversationListener listener) throws RemoteException {
                Parcel parcelObtain = Parcel.obtain();
                Parcel parcelObtain2 = Parcel.obtain();
                try {
                    parcelObtain.writeInterfaceToken(IHandler.DESCRIPTOR);
                    parcelObtain.writeStrongInterface(listener);
                    this.mRemote.transact(Stub.TRANSACTION_setConversationListener, parcelObtain, parcelObtain2, 0);
                    parcelObtain2.readException();
                } finally {
                    parcelObtain2.recycle();
                    parcelObtain.recycle();
                }
            }

            @Override // io.rong.imlib.IHandler
            public void initHttpDns() throws RemoteException {
                Parcel parcelObtain = Parcel.obtain();
                Parcel parcelObtain2 = Parcel.obtain();
                try {
                    parcelObtain.writeInterfaceToken(IHandler.DESCRIPTOR);
                    this.mRemote.transact(138, parcelObtain, parcelObtain2, 0);
                    parcelObtain2.readException();
                } finally {
                    parcelObtain2.recycle();
                    parcelObtain.recycle();
                }
            }

            @Override // io.rong.imlib.IHandler
            public void solveServerHosts(String server, ISolveServerHostsCallBack callback) throws RemoteException {
                Parcel parcelObtain = Parcel.obtain();
                Parcel parcelObtain2 = Parcel.obtain();
                try {
                    parcelObtain.writeInterfaceToken(IHandler.DESCRIPTOR);
                    parcelObtain.writeString(server);
                    parcelObtain.writeStrongInterface(callback);
                    this.mRemote.transact(Stub.TRANSACTION_solveServerHosts, parcelObtain, parcelObtain2, 0);
                    parcelObtain2.readException();
                } finally {
                    parcelObtain2.recycle();
                    parcelObtain.recycle();
                }
            }

            @Override // io.rong.imlib.IHandler
            public boolean isDnsEnabled() throws RemoteException {
                Parcel parcelObtain = Parcel.obtain();
                Parcel parcelObtain2 = Parcel.obtain();
                try {
                    parcelObtain.writeInterfaceToken(IHandler.DESCRIPTOR);
                    this.mRemote.transact(Stub.TRANSACTION_isDnsEnabled, parcelObtain, parcelObtain2, 0);
                    parcelObtain2.readException();
                    return parcelObtain2.readInt() != 0;
                } finally {
                    parcelObtain2.recycle();
                    parcelObtain.recycle();
                }
            }

            @Override // io.rong.imlib.IHandler
            public boolean isGROpened() throws RemoteException {
                Parcel parcelObtain = Parcel.obtain();
                Parcel parcelObtain2 = Parcel.obtain();
                try {
                    parcelObtain.writeInterfaceToken(IHandler.DESCRIPTOR);
                    this.mRemote.transact(Stub.TRANSACTION_isGROpened, parcelObtain, parcelObtain2, 0);
                    parcelObtain2.readException();
                    return parcelObtain2.readInt() != 0;
                } finally {
                    parcelObtain2.recycle();
                    parcelObtain.recycle();
                }
            }

            @Override // io.rong.imlib.IHandler
            public boolean unreadCountDroveByServer() throws RemoteException {
                Parcel parcelObtain = Parcel.obtain();
                Parcel parcelObtain2 = Parcel.obtain();
                try {
                    parcelObtain.writeInterfaceToken(IHandler.DESCRIPTOR);
                    this.mRemote.transact(142, parcelObtain, parcelObtain2, 0);
                    parcelObtain2.readException();
                    return parcelObtain2.readInt() != 0;
                } finally {
                    parcelObtain2.recycle();
                    parcelObtain.recycle();
                }
            }

            @Override // io.rong.imlib.IHandler
            public void sendRTCDirectionalMessage(Message message, String pushContent, String pushData, String[] userIds, SendMessageOption option, boolean isFilterBlackList, ISendMessageCallback callback) throws RemoteException {
                Parcel parcelObtain = Parcel.obtain();
                Parcel parcelObtain2 = Parcel.obtain();
                try {
                    parcelObtain.writeInterfaceToken(IHandler.DESCRIPTOR);
                    _Parcel.writeTypedObject(parcelObtain, message, 0);
                    parcelObtain.writeString(pushContent);
                    parcelObtain.writeString(pushData);
                    parcelObtain.writeStringArray(userIds);
                    _Parcel.writeTypedObject(parcelObtain, option, 0);
                    parcelObtain.writeInt(isFilterBlackList ? 1 : 0);
                    parcelObtain.writeStrongInterface(callback);
                    this.mRemote.transact(Stub.TRANSACTION_sendRTCDirectionalMessage, parcelObtain, parcelObtain2, 0);
                    parcelObtain2.readException();
                } finally {
                    parcelObtain2.recycle();
                    parcelObtain.recycle();
                }
            }

            @Override // io.rong.imlib.IHandler
            public void notifyAppBackgroundChanged(boolean isInBackground) throws RemoteException {
                Parcel parcelObtain = Parcel.obtain();
                Parcel parcelObtain2 = Parcel.obtain();
                try {
                    parcelObtain.writeInterfaceToken(IHandler.DESCRIPTOR);
                    parcelObtain.writeInt(isInBackground ? 1 : 0);
                    this.mRemote.transact(Stub.TRANSACTION_notifyAppBackgroundChanged, parcelObtain, parcelObtain2, 0);
                    parcelObtain2.readException();
                } finally {
                    parcelObtain2.recycle();
                    parcelObtain.recycle();
                }
            }

            @Override // io.rong.imlib.IHandler
            public void notifyAppNetworkChanged() throws RemoteException {
                Parcel parcelObtain = Parcel.obtain();
                Parcel parcelObtain2 = Parcel.obtain();
                try {
                    parcelObtain.writeInterfaceToken(IHandler.DESCRIPTOR);
                    this.mRemote.transact(Stub.TRANSACTION_notifyAppNetworkChanged, parcelObtain, parcelObtain2, 0);
                    parcelObtain2.readException();
                } finally {
                    parcelObtain2.recycle();
                    parcelObtain.recycle();
                }
            }

            @Override // io.rong.imlib.IHandler
            public void updateMessageExpansion(Map expansion, String messageUId, IOperationCallback callback) throws RemoteException {
                Parcel parcelObtain = Parcel.obtain();
                Parcel parcelObtain2 = Parcel.obtain();
                try {
                    parcelObtain.writeInterfaceToken(IHandler.DESCRIPTOR);
                    parcelObtain.writeMap(expansion);
                    parcelObtain.writeString(messageUId);
                    parcelObtain.writeStrongInterface(callback);
                    this.mRemote.transact(Stub.TRANSACTION_updateMessageExpansion, parcelObtain, parcelObtain2, 0);
                    parcelObtain2.readException();
                } finally {
                    parcelObtain2.recycle();
                    parcelObtain.recycle();
                }
            }

            @Override // io.rong.imlib.IHandler
            public void updateUltraGroupMessageExpansion(Map expansion, String messageUId, IOperationCallback callback) throws RemoteException {
                Parcel parcelObtain = Parcel.obtain();
                Parcel parcelObtain2 = Parcel.obtain();
                try {
                    parcelObtain.writeInterfaceToken(IHandler.DESCRIPTOR);
                    parcelObtain.writeMap(expansion);
                    parcelObtain.writeString(messageUId);
                    parcelObtain.writeStrongInterface(callback);
                    this.mRemote.transact(Stub.TRANSACTION_updateUltraGroupMessageExpansion, parcelObtain, parcelObtain2, 0);
                    parcelObtain2.readException();
                } finally {
                    parcelObtain2.recycle();
                    parcelObtain.recycle();
                }
            }

            @Override // io.rong.imlib.IHandler
            public void removeMessageExpansion(List<String> keyArray, String messageUId, IOperationCallback callback) throws RemoteException {
                Parcel parcelObtain = Parcel.obtain();
                Parcel parcelObtain2 = Parcel.obtain();
                try {
                    parcelObtain.writeInterfaceToken(IHandler.DESCRIPTOR);
                    parcelObtain.writeStringList(keyArray);
                    parcelObtain.writeString(messageUId);
                    parcelObtain.writeStrongInterface(callback);
                    this.mRemote.transact(148, parcelObtain, parcelObtain2, 0);
                    parcelObtain2.readException();
                } finally {
                    parcelObtain2.recycle();
                    parcelObtain.recycle();
                }
            }

            @Override // io.rong.imlib.IHandler
            public void setMessageExpansionListener(IMessageExpansionListener listener) throws RemoteException {
                Parcel parcelObtain = Parcel.obtain();
                Parcel parcelObtain2 = Parcel.obtain();
                try {
                    parcelObtain.writeInterfaceToken(IHandler.DESCRIPTOR);
                    parcelObtain.writeStrongInterface(listener);
                    this.mRemote.transact(149, parcelObtain, parcelObtain2, 0);
                    parcelObtain2.readException();
                } finally {
                    parcelObtain2.recycle();
                    parcelObtain.recycle();
                }
            }

            @Override // io.rong.imlib.IHandler
            public void SetRTCHeartbeatListener(IRTCHeartbeatListenerEx listener) throws RemoteException {
                Parcel parcelObtain = Parcel.obtain();
                Parcel parcelObtain2 = Parcel.obtain();
                try {
                    parcelObtain.writeInterfaceToken(IHandler.DESCRIPTOR);
                    parcelObtain.writeStrongInterface(listener);
                    this.mRemote.transact(Stub.TRANSACTION_SetRTCHeartbeatListener, parcelObtain, parcelObtain2, 0);
                    parcelObtain2.readException();
                } finally {
                    parcelObtain2.recycle();
                    parcelObtain.recycle();
                }
            }

            @Override // io.rong.imlib.IHandler
            public void SendRTCHeartbeat(String[] roomId, int timeout) throws RemoteException {
                Parcel parcelObtain = Parcel.obtain();
                Parcel parcelObtain2 = Parcel.obtain();
                try {
                    parcelObtain.writeInterfaceToken(IHandler.DESCRIPTOR);
                    parcelObtain.writeStringArray(roomId);
                    parcelObtain.writeInt(timeout);
                    this.mRemote.transact(151, parcelObtain, parcelObtain2, 0);
                    parcelObtain2.readException();
                } finally {
                    parcelObtain2.recycle();
                    parcelObtain.recycle();
                }
            }

            @Override // io.rong.imlib.IHandler
            public Map doMethod(String className, String methodKey, Map param) throws RemoteException {
                Parcel parcelObtain = Parcel.obtain();
                Parcel parcelObtain2 = Parcel.obtain();
                try {
                    parcelObtain.writeInterfaceToken(IHandler.DESCRIPTOR);
                    parcelObtain.writeString(className);
                    parcelObtain.writeString(methodKey);
                    parcelObtain.writeMap(param);
                    this.mRemote.transact(Stub.TRANSACTION_doMethod, parcelObtain, parcelObtain2, 0);
                    parcelObtain2.readException();
                    return parcelObtain2.readHashMap(getClass().getClassLoader());
                } finally {
                    parcelObtain2.recycle();
                    parcelObtain.recycle();
                }
            }

            @Override // io.rong.imlib.IHandler
            public void registerModule(Map map) throws RemoteException {
                Parcel parcelObtain = Parcel.obtain();
                Parcel parcelObtain2 = Parcel.obtain();
                try {
                    parcelObtain.writeInterfaceToken(IHandler.DESCRIPTOR);
                    parcelObtain.writeMap(map);
                    this.mRemote.transact(153, parcelObtain, parcelObtain2, 0);
                    parcelObtain2.readException();
                } finally {
                    parcelObtain2.recycle();
                    parcelObtain.recycle();
                }
            }

            @Override // io.rong.imlib.IHandler
            public boolean batchInsertMessage(List<Message> messages, boolean enableCheck) throws RemoteException {
                Parcel parcelObtain = Parcel.obtain();
                Parcel parcelObtain2 = Parcel.obtain();
                try {
                    parcelObtain.writeInterfaceToken(IHandler.DESCRIPTOR);
                    _Parcel.writeTypedList(parcelObtain, messages, 0);
                    parcelObtain.writeInt(enableCheck ? 1 : 0);
                    this.mRemote.transact(154, parcelObtain, parcelObtain2, 0);
                    parcelObtain2.readException();
                    return parcelObtain2.readInt() != 0;
                } finally {
                    parcelObtain2.recycle();
                    parcelObtain.recycle();
                }
            }

            @Override // io.rong.imlib.IHandler
            public void addTag(TagInfo tagInfo, IOperationCallback callback) throws RemoteException {
                Parcel parcelObtain = Parcel.obtain();
                Parcel parcelObtain2 = Parcel.obtain();
                try {
                    parcelObtain.writeInterfaceToken(IHandler.DESCRIPTOR);
                    _Parcel.writeTypedObject(parcelObtain, tagInfo, 0);
                    parcelObtain.writeStrongInterface(callback);
                    this.mRemote.transact(Stub.TRANSACTION_addTag, parcelObtain, parcelObtain2, 0);
                    parcelObtain2.readException();
                } finally {
                    parcelObtain2.recycle();
                    parcelObtain.recycle();
                }
            }

            @Override // io.rong.imlib.IHandler
            public void removeTag(String tagId, IOperationCallback callback) throws RemoteException {
                Parcel parcelObtain = Parcel.obtain();
                Parcel parcelObtain2 = Parcel.obtain();
                try {
                    parcelObtain.writeInterfaceToken(IHandler.DESCRIPTOR);
                    parcelObtain.writeString(tagId);
                    parcelObtain.writeStrongInterface(callback);
                    this.mRemote.transact(Stub.TRANSACTION_removeTag, parcelObtain, parcelObtain2, 0);
                    parcelObtain2.readException();
                } finally {
                    parcelObtain2.recycle();
                    parcelObtain.recycle();
                }
            }

            @Override // io.rong.imlib.IHandler
            public void updateTag(TagInfo tagInfo, IOperationCallback callback) throws RemoteException {
                Parcel parcelObtain = Parcel.obtain();
                Parcel parcelObtain2 = Parcel.obtain();
                try {
                    parcelObtain.writeInterfaceToken(IHandler.DESCRIPTOR);
                    _Parcel.writeTypedObject(parcelObtain, tagInfo, 0);
                    parcelObtain.writeStrongInterface(callback);
                    this.mRemote.transact(157, parcelObtain, parcelObtain2, 0);
                    parcelObtain2.readException();
                } finally {
                    parcelObtain2.recycle();
                    parcelObtain.recycle();
                }
            }

            @Override // io.rong.imlib.IHandler
            public void getTags(IProgressResultCallback callback) throws RemoteException {
                Parcel parcelObtain = Parcel.obtain();
                Parcel parcelObtain2 = Parcel.obtain();
                try {
                    parcelObtain.writeInterfaceToken(IHandler.DESCRIPTOR);
                    parcelObtain.writeStrongInterface(callback);
                    this.mRemote.transact(158, parcelObtain, parcelObtain2, 0);
                    parcelObtain2.readException();
                } finally {
                    parcelObtain2.recycle();
                    parcelObtain.recycle();
                }
            }

            @Override // io.rong.imlib.IHandler
            public void getTagsFromConversation(ConversationIdentifier conversationIdentifier, IProgressResultCallback callback) throws RemoteException {
                Parcel parcelObtain = Parcel.obtain();
                Parcel parcelObtain2 = Parcel.obtain();
                try {
                    parcelObtain.writeInterfaceToken(IHandler.DESCRIPTOR);
                    _Parcel.writeTypedObject(parcelObtain, conversationIdentifier, 0);
                    parcelObtain.writeStrongInterface(callback);
                    this.mRemote.transact(159, parcelObtain, parcelObtain2, 0);
                    parcelObtain2.readException();
                } finally {
                    parcelObtain2.recycle();
                    parcelObtain.recycle();
                }
            }

            @Override // io.rong.imlib.IHandler
            public void getConversationTopStatusInTag(ConversationIdentifier conversationIdentifier, String tagId, IBooleanCallback callback) throws RemoteException {
                Parcel parcelObtain = Parcel.obtain();
                Parcel parcelObtain2 = Parcel.obtain();
                try {
                    parcelObtain.writeInterfaceToken(IHandler.DESCRIPTOR);
                    _Parcel.writeTypedObject(parcelObtain, conversationIdentifier, 0);
                    parcelObtain.writeString(tagId);
                    parcelObtain.writeStrongInterface(callback);
                    this.mRemote.transact(160, parcelObtain, parcelObtain2, 0);
                    parcelObtain2.readException();
                } finally {
                    parcelObtain2.recycle();
                    parcelObtain.recycle();
                }
            }

            @Override // io.rong.imlib.IHandler
            public void addConversationsToTag(String tagId, List<ConversationIdentifier> conversationIdentifierList, IOperationCallback callback) throws RemoteException {
                Parcel parcelObtain = Parcel.obtain();
                Parcel parcelObtain2 = Parcel.obtain();
                try {
                    parcelObtain.writeInterfaceToken(IHandler.DESCRIPTOR);
                    parcelObtain.writeString(tagId);
                    _Parcel.writeTypedList(parcelObtain, conversationIdentifierList, 0);
                    parcelObtain.writeStrongInterface(callback);
                    this.mRemote.transact(161, parcelObtain, parcelObtain2, 0);
                    parcelObtain2.readException();
                } finally {
                    parcelObtain2.recycle();
                    parcelObtain.recycle();
                }
            }

            @Override // io.rong.imlib.IHandler
            public void removeConversationsFromTag(String tagId, List<ConversationIdentifier> conversationIdentifierList, IOperationCallback callback) throws RemoteException {
                Parcel parcelObtain = Parcel.obtain();
                Parcel parcelObtain2 = Parcel.obtain();
                try {
                    parcelObtain.writeInterfaceToken(IHandler.DESCRIPTOR);
                    parcelObtain.writeString(tagId);
                    _Parcel.writeTypedList(parcelObtain, conversationIdentifierList, 0);
                    parcelObtain.writeStrongInterface(callback);
                    this.mRemote.transact(162, parcelObtain, parcelObtain2, 0);
                    parcelObtain2.readException();
                } finally {
                    parcelObtain2.recycle();
                    parcelObtain.recycle();
                }
            }

            @Override // io.rong.imlib.IHandler
            public void removeTagsFromConversation(ConversationIdentifier conversationIdentifier, List<String> tagIds, IOperationCallback callback) throws RemoteException {
                Parcel parcelObtain = Parcel.obtain();
                Parcel parcelObtain2 = Parcel.obtain();
                try {
                    parcelObtain.writeInterfaceToken(IHandler.DESCRIPTOR);
                    _Parcel.writeTypedObject(parcelObtain, conversationIdentifier, 0);
                    parcelObtain.writeStringList(tagIds);
                    parcelObtain.writeStrongInterface(callback);
                    this.mRemote.transact(163, parcelObtain, parcelObtain2, 0);
                    parcelObtain2.readException();
                } finally {
                    parcelObtain2.recycle();
                    parcelObtain.recycle();
                }
            }

            @Override // io.rong.imlib.IHandler
            public void getConversationsFromTagByPage(String tagId, long ts, int count, IProgressResultCallback callback) throws RemoteException {
                Parcel parcelObtain = Parcel.obtain();
                Parcel parcelObtain2 = Parcel.obtain();
                try {
                    parcelObtain.writeInterfaceToken(IHandler.DESCRIPTOR);
                    parcelObtain.writeString(tagId);
                    parcelObtain.writeLong(ts);
                    parcelObtain.writeInt(count);
                    parcelObtain.writeStrongInterface(callback);
                    this.mRemote.transact(Stub.TRANSACTION_getConversationsFromTagByPage, parcelObtain, parcelObtain2, 0);
                    parcelObtain2.readException();
                } finally {
                    parcelObtain2.recycle();
                    parcelObtain.recycle();
                }
            }

            @Override // io.rong.imlib.IHandler
            public void getUntaggedConversationListByPage(long timestamp, int count, boolean topPriority, IProgressResultCallback callback) throws RemoteException {
                Parcel parcelObtain = Parcel.obtain();
                Parcel parcelObtain2 = Parcel.obtain();
                try {
                    parcelObtain.writeInterfaceToken(IHandler.DESCRIPTOR);
                    parcelObtain.writeLong(timestamp);
                    parcelObtain.writeInt(count);
                    parcelObtain.writeInt(topPriority ? 1 : 0);
                    parcelObtain.writeStrongInterface(callback);
                    this.mRemote.transact(165, parcelObtain, parcelObtain2, 0);
                    parcelObtain2.readException();
                } finally {
                    parcelObtain2.recycle();
                    parcelObtain.recycle();
                }
            }

            @Override // io.rong.imlib.IHandler
            public void getUnreadCountByTag(String tagId, boolean containBlocked, IIntegerCallback callback) throws RemoteException {
                Parcel parcelObtain = Parcel.obtain();
                Parcel parcelObtain2 = Parcel.obtain();
                try {
                    parcelObtain.writeInterfaceToken(IHandler.DESCRIPTOR);
                    parcelObtain.writeString(tagId);
                    parcelObtain.writeInt(containBlocked ? 1 : 0);
                    parcelObtain.writeStrongInterface(callback);
                    this.mRemote.transact(166, parcelObtain, parcelObtain2, 0);
                    parcelObtain2.readException();
                } finally {
                    parcelObtain2.recycle();
                    parcelObtain.recycle();
                }
            }

            @Override // io.rong.imlib.IHandler
            public void setConversationToTopInTag(String tagId, ConversationIdentifier conversationIdentifier, boolean isTop, IOperationCallback callback) throws RemoteException {
                Parcel parcelObtain = Parcel.obtain();
                Parcel parcelObtain2 = Parcel.obtain();
                try {
                    parcelObtain.writeInterfaceToken(IHandler.DESCRIPTOR);
                    parcelObtain.writeString(tagId);
                    _Parcel.writeTypedObject(parcelObtain, conversationIdentifier, 0);
                    parcelObtain.writeInt(isTop ? 1 : 0);
                    parcelObtain.writeStrongInterface(callback);
                    this.mRemote.transact(167, parcelObtain, parcelObtain2, 0);
                    parcelObtain2.readException();
                } finally {
                    parcelObtain2.recycle();
                    parcelObtain.recycle();
                }
            }

            @Override // io.rong.imlib.IHandler
            public int getCachedReadReceiptVersion() throws RemoteException {
                Parcel parcelObtain = Parcel.obtain();
                Parcel parcelObtain2 = Parcel.obtain();
                try {
                    parcelObtain.writeInterfaceToken(IHandler.DESCRIPTOR);
                    this.mRemote.transact(Stub.TRANSACTION_getCachedReadReceiptVersion, parcelObtain, parcelObtain2, 0);
                    parcelObtain2.readException();
                    return parcelObtain2.readInt();
                } finally {
                    parcelObtain2.recycle();
                    parcelObtain.recycle();
                }
            }

            @Override // io.rong.imlib.IHandler
            public void sendReadReceiptMessage(String groupId, String channelId, String[] msgUId, ISendReadReceiptMessageCallback callback) throws RemoteException {
                Parcel parcelObtain = Parcel.obtain();
                Parcel parcelObtain2 = Parcel.obtain();
                try {
                    parcelObtain.writeInterfaceToken(IHandler.DESCRIPTOR);
                    parcelObtain.writeString(groupId);
                    parcelObtain.writeString(channelId);
                    parcelObtain.writeStringArray(msgUId);
                    parcelObtain.writeStrongInterface(callback);
                    this.mRemote.transact(169, parcelObtain, parcelObtain2, 0);
                    parcelObtain2.readException();
                } finally {
                    parcelObtain2.recycle();
                    parcelObtain.recycle();
                }
            }

            @Override // io.rong.imlib.IHandler
            public void getMessageReadUserList(String groupId, String channelId, String msgUId, IGetMessageReaderCallback callback) throws RemoteException {
                Parcel parcelObtain = Parcel.obtain();
                Parcel parcelObtain2 = Parcel.obtain();
                try {
                    parcelObtain.writeInterfaceToken(IHandler.DESCRIPTOR);
                    parcelObtain.writeString(groupId);
                    parcelObtain.writeString(channelId);
                    parcelObtain.writeString(msgUId);
                    parcelObtain.writeStrongInterface(callback);
                    this.mRemote.transact(Stub.TRANSACTION_getMessageReadUserList, parcelObtain, parcelObtain2, 0);
                    parcelObtain2.readException();
                } finally {
                    parcelObtain2.recycle();
                    parcelObtain.recycle();
                }
            }

            @Override // io.rong.imlib.IHandler
            public void uploadSDKVersion(String version, String appVersion) throws RemoteException {
                Parcel parcelObtain = Parcel.obtain();
                Parcel parcelObtain2 = Parcel.obtain();
                try {
                    parcelObtain.writeInterfaceToken(IHandler.DESCRIPTOR);
                    parcelObtain.writeString(version);
                    parcelObtain.writeString(appVersion);
                    this.mRemote.transact(Stub.TRANSACTION_uploadSDKVersion, parcelObtain, parcelObtain2, 0);
                    parcelObtain2.readException();
                } finally {
                    parcelObtain2.recycle();
                    parcelObtain.recycle();
                }
            }

            @Override // io.rong.imlib.IHandler
            public int SendRTCSignaling(String roomId, String signalingName, boolean isQuery, byte[] pbBuffer, int timeout, IRTCSignalingCallback callback) throws RemoteException {
                Parcel parcelObtain = Parcel.obtain();
                Parcel parcelObtain2 = Parcel.obtain();
                try {
                    parcelObtain.writeInterfaceToken(IHandler.DESCRIPTOR);
                    parcelObtain.writeString(roomId);
                    parcelObtain.writeString(signalingName);
                    parcelObtain.writeInt(isQuery ? 1 : 0);
                    parcelObtain.writeByteArray(pbBuffer);
                    parcelObtain.writeInt(timeout);
                    parcelObtain.writeStrongInterface(callback);
                    this.mRemote.transact(172, parcelObtain, parcelObtain2, 0);
                    parcelObtain2.readException();
                    return parcelObtain2.readInt();
                } finally {
                    parcelObtain2.recycle();
                    parcelObtain.recycle();
                }
            }

            @Override // io.rong.imlib.IHandler
            public int CancelRTCSignaling(int[] requestId) throws RemoteException {
                Parcel parcelObtain = Parcel.obtain();
                Parcel parcelObtain2 = Parcel.obtain();
                try {
                    parcelObtain.writeInterfaceToken(IHandler.DESCRIPTOR);
                    parcelObtain.writeIntArray(requestId);
                    this.mRemote.transact(Stub.TRANSACTION_CancelRTCSignaling, parcelObtain, parcelObtain2, 0);
                    parcelObtain2.readException();
                    return parcelObtain2.readInt();
                } finally {
                    parcelObtain2.recycle();
                    parcelObtain.recycle();
                }
            }

            @Override // io.rong.imlib.IHandler
            public void SetRTCRoomEventListener(IRTCRoomEventListener listener) throws RemoteException {
                Parcel parcelObtain = Parcel.obtain();
                Parcel parcelObtain2 = Parcel.obtain();
                try {
                    parcelObtain.writeInterfaceToken(IHandler.DESCRIPTOR);
                    parcelObtain.writeStrongInterface(listener);
                    this.mRemote.transact(Stub.TRANSACTION_SetRTCRoomEventListener, parcelObtain, parcelObtain2, 0);
                    parcelObtain2.readException();
                } finally {
                    parcelObtain2.recycle();
                    parcelObtain.recycle();
                }
            }

            @Override // io.rong.imlib.IHandler
            public void getTopStatus(String targetId, int conversationType, String channelId, IBooleanCallback callback) throws RemoteException {
                Parcel parcelObtain = Parcel.obtain();
                Parcel parcelObtain2 = Parcel.obtain();
                try {
                    parcelObtain.writeInterfaceToken(IHandler.DESCRIPTOR);
                    parcelObtain.writeString(targetId);
                    parcelObtain.writeInt(conversationType);
                    parcelObtain.writeString(channelId);
                    parcelObtain.writeStrongInterface(callback);
                    this.mRemote.transact(Stub.TRANSACTION_getTopStatus, parcelObtain, parcelObtain2, 0);
                    parcelObtain2.readException();
                } finally {
                    parcelObtain2.recycle();
                    parcelObtain.recycle();
                }
            }

            @Override // io.rong.imlib.IHandler
            public void getUnreadCountByObjectName(String targetId, int conversationType, String[] objectNames, String channelId, IIntegerCallback callback) throws RemoteException {
                Parcel parcelObtain = Parcel.obtain();
                Parcel parcelObtain2 = Parcel.obtain();
                try {
                    parcelObtain.writeInterfaceToken(IHandler.DESCRIPTOR);
                    parcelObtain.writeString(targetId);
                    parcelObtain.writeInt(conversationType);
                    parcelObtain.writeStringArray(objectNames);
                    parcelObtain.writeString(channelId);
                    parcelObtain.writeStrongInterface(callback);
                    this.mRemote.transact(176, parcelObtain, parcelObtain2, 0);
                    parcelObtain2.readException();
                } finally {
                    parcelObtain2.recycle();
                    parcelObtain.recycle();
                }
            }

            @Override // io.rong.imlib.IHandler
            public void clearMessagesUnreadStatusByTag(String tagId, IBooleanCallback callback) throws RemoteException {
                Parcel parcelObtain = Parcel.obtain();
                Parcel parcelObtain2 = Parcel.obtain();
                try {
                    parcelObtain.writeInterfaceToken(IHandler.DESCRIPTOR);
                    parcelObtain.writeString(tagId);
                    parcelObtain.writeStrongInterface(callback);
                    this.mRemote.transact(177, parcelObtain, parcelObtain2, 0);
                    parcelObtain2.readException();
                } finally {
                    parcelObtain2.recycle();
                    parcelObtain.recycle();
                }
            }

            @Override // io.rong.imlib.IHandler
            public void clearConversationsByTag(String tagId, boolean deleteMessage, IBooleanCallback callback) throws RemoteException {
                Parcel parcelObtain = Parcel.obtain();
                Parcel parcelObtain2 = Parcel.obtain();
                try {
                    parcelObtain.writeInterfaceToken(IHandler.DESCRIPTOR);
                    parcelObtain.writeString(tagId);
                    parcelObtain.writeInt(deleteMessage ? 1 : 0);
                    parcelObtain.writeStrongInterface(callback);
                    this.mRemote.transact(178, parcelObtain, parcelObtain2, 0);
                    parcelObtain2.readException();
                } finally {
                    parcelObtain2.recycle();
                    parcelObtain.recycle();
                }
            }

            @Override // io.rong.imlib.IHandler
            public void getPrivateMessageDeliverTime(String channelId, String uid, ILongCallback callback) throws RemoteException {
                Parcel parcelObtain = Parcel.obtain();
                Parcel parcelObtain2 = Parcel.obtain();
                try {
                    parcelObtain.writeInterfaceToken(IHandler.DESCRIPTOR);
                    parcelObtain.writeString(channelId);
                    parcelObtain.writeString(uid);
                    parcelObtain.writeStrongInterface(callback);
                    this.mRemote.transact(Stub.TRANSACTION_getPrivateMessageDeliverTime, parcelObtain, parcelObtain2, 0);
                    parcelObtain2.readException();
                } finally {
                    parcelObtain2.recycle();
                    parcelObtain.recycle();
                }
            }

            @Override // io.rong.imlib.IHandler
            public void getGroupMessageDeliverList(String groupId, String channelId, String msgUId, IGetGroupMessageDeliverCallback callback) throws RemoteException {
                Parcel parcelObtain = Parcel.obtain();
                Parcel parcelObtain2 = Parcel.obtain();
                try {
                    parcelObtain.writeInterfaceToken(IHandler.DESCRIPTOR);
                    parcelObtain.writeString(groupId);
                    parcelObtain.writeString(channelId);
                    parcelObtain.writeString(msgUId);
                    parcelObtain.writeStrongInterface(callback);
                    this.mRemote.transact(180, parcelObtain, parcelObtain2, 0);
                    parcelObtain2.readException();
                } finally {
                    parcelObtain2.recycle();
                    parcelObtain.recycle();
                }
            }

            @Override // io.rong.imlib.IHandler
            public void setMessageDeliverListener(IMessageDeliverListener listener) throws RemoteException {
                Parcel parcelObtain = Parcel.obtain();
                Parcel parcelObtain2 = Parcel.obtain();
                try {
                    parcelObtain.writeInterfaceToken(IHandler.DESCRIPTOR);
                    parcelObtain.writeStrongInterface(listener);
                    this.mRemote.transact(181, parcelObtain, parcelObtain2, 0);
                    parcelObtain2.readException();
                } finally {
                    parcelObtain2.recycle();
                    parcelObtain.recycle();
                }
            }

            @Override // io.rong.imlib.IHandler
            public long getMessageDeliverTime(String msgUId) throws RemoteException {
                Parcel parcelObtain = Parcel.obtain();
                Parcel parcelObtain2 = Parcel.obtain();
                try {
                    parcelObtain.writeInterfaceToken(IHandler.DESCRIPTOR);
                    parcelObtain.writeString(msgUId);
                    this.mRemote.transact(182, parcelObtain, parcelObtain2, 0);
                    parcelObtain2.readException();
                    return parcelObtain2.readLong();
                } finally {
                    parcelObtain2.recycle();
                    parcelObtain.recycle();
                }
            }

            @Override // io.rong.imlib.IHandler
            public void forceReconnect(IConnectStringCallback callback) throws RemoteException {
                Parcel parcelObtain = Parcel.obtain();
                Parcel parcelObtain2 = Parcel.obtain();
                try {
                    parcelObtain.writeInterfaceToken(IHandler.DESCRIPTOR);
                    parcelObtain.writeStrongInterface(callback);
                    this.mRemote.transact(183, parcelObtain, parcelObtain2, 0);
                    parcelObtain2.readException();
                } finally {
                    parcelObtain2.recycle();
                    parcelObtain.recycle();
                }
            }

            @Override // io.rong.imlib.IHandler
            public void getUltraGroupMentionCount(String targetId, IIntegerCallback callback) throws RemoteException {
                Parcel parcelObtain = Parcel.obtain();
                Parcel parcelObtain2 = Parcel.obtain();
                try {
                    parcelObtain.writeInterfaceToken(IHandler.DESCRIPTOR);
                    parcelObtain.writeString(targetId);
                    parcelObtain.writeStrongInterface(callback);
                    this.mRemote.transact(184, parcelObtain, parcelObtain2, 0);
                    parcelObtain2.readException();
                } finally {
                    parcelObtain2.recycle();
                    parcelObtain.recycle();
                }
            }

            @Override // io.rong.imlib.IHandler
            public void syncUltraGroupReadStatus(String targetId, String channelId, long timestamp, IOperationCallback callback) throws RemoteException {
                Parcel parcelObtain = Parcel.obtain();
                Parcel parcelObtain2 = Parcel.obtain();
                try {
                    parcelObtain.writeInterfaceToken(IHandler.DESCRIPTOR);
                    parcelObtain.writeString(targetId);
                    parcelObtain.writeString(channelId);
                    parcelObtain.writeLong(timestamp);
                    parcelObtain.writeStrongInterface(callback);
                    this.mRemote.transact(185, parcelObtain, parcelObtain2, 0);
                    parcelObtain2.readException();
                } finally {
                    parcelObtain2.recycle();
                    parcelObtain.recycle();
                }
            }

            @Override // io.rong.imlib.IHandler
            public void sendUltraGroupTypingStatus(String targetId, String channelId, int operateType, IOperationCallback callback) throws RemoteException {
                Parcel parcelObtain = Parcel.obtain();
                Parcel parcelObtain2 = Parcel.obtain();
                try {
                    parcelObtain.writeInterfaceToken(IHandler.DESCRIPTOR);
                    parcelObtain.writeString(targetId);
                    parcelObtain.writeString(channelId);
                    parcelObtain.writeInt(operateType);
                    parcelObtain.writeStrongInterface(callback);
                    this.mRemote.transact(Stub.TRANSACTION_sendUltraGroupTypingStatus, parcelObtain, parcelObtain2, 0);
                    parcelObtain2.readException();
                } finally {
                    parcelObtain2.recycle();
                    parcelObtain.recycle();
                }
            }

            @Override // io.rong.imlib.IHandler
            public void deleteUltraGroupMessagesForAllChannel(String targetId, long timestamp, IBooleanCallback callback) throws RemoteException {
                Parcel parcelObtain = Parcel.obtain();
                Parcel parcelObtain2 = Parcel.obtain();
                try {
                    parcelObtain.writeInterfaceToken(IHandler.DESCRIPTOR);
                    parcelObtain.writeString(targetId);
                    parcelObtain.writeLong(timestamp);
                    parcelObtain.writeStrongInterface(callback);
                    this.mRemote.transact(187, parcelObtain, parcelObtain2, 0);
                    parcelObtain2.readException();
                } finally {
                    parcelObtain2.recycle();
                    parcelObtain.recycle();
                }
            }

            @Override // io.rong.imlib.IHandler
            public void deleteUltraGroupMessages(String targetId, String channelId, long timestamp, IBooleanCallback callback) throws RemoteException {
                Parcel parcelObtain = Parcel.obtain();
                Parcel parcelObtain2 = Parcel.obtain();
                try {
                    parcelObtain.writeInterfaceToken(IHandler.DESCRIPTOR);
                    parcelObtain.writeString(targetId);
                    parcelObtain.writeString(channelId);
                    parcelObtain.writeLong(timestamp);
                    parcelObtain.writeStrongInterface(callback);
                    this.mRemote.transact(188, parcelObtain, parcelObtain2, 0);
                    parcelObtain2.readException();
                } finally {
                    parcelObtain2.recycle();
                    parcelObtain.recycle();
                }
            }

            @Override // io.rong.imlib.IHandler
            public void deleteRemoteUltraGroupMessages(String targetId, String channelId, long timestamp, IOperationCallback callback) throws RemoteException {
                Parcel parcelObtain = Parcel.obtain();
                Parcel parcelObtain2 = Parcel.obtain();
                try {
                    parcelObtain.writeInterfaceToken(IHandler.DESCRIPTOR);
                    parcelObtain.writeString(targetId);
                    parcelObtain.writeString(channelId);
                    parcelObtain.writeLong(timestamp);
                    parcelObtain.writeStrongInterface(callback);
                    this.mRemote.transact(189, parcelObtain, parcelObtain2, 0);
                    parcelObtain2.readException();
                } finally {
                    parcelObtain2.recycle();
                    parcelObtain.recycle();
                }
            }

            @Override // io.rong.imlib.IHandler
            public void modifyUltraGroupMessage(String uid, byte[] messageContent, List<String> searchableWord, IOperationCallback callback) throws RemoteException {
                Parcel parcelObtain = Parcel.obtain();
                Parcel parcelObtain2 = Parcel.obtain();
                try {
                    parcelObtain.writeInterfaceToken(IHandler.DESCRIPTOR);
                    parcelObtain.writeString(uid);
                    parcelObtain.writeByteArray(messageContent);
                    parcelObtain.writeStringList(searchableWord);
                    parcelObtain.writeStrongInterface(callback);
                    this.mRemote.transact(Stub.TRANSACTION_modifyUltraGroupMessage, parcelObtain, parcelObtain2, 0);
                    parcelObtain2.readException();
                } finally {
                    parcelObtain2.recycle();
                    parcelObtain.recycle();
                }
            }

            @Override // io.rong.imlib.IHandler
            public void removeUltraMessageExpansion(List<String> keyArray, String messageUId, IOperationCallback callback) throws RemoteException {
                Parcel parcelObtain = Parcel.obtain();
                Parcel parcelObtain2 = Parcel.obtain();
                try {
                    parcelObtain.writeInterfaceToken(IHandler.DESCRIPTOR);
                    parcelObtain.writeStringList(keyArray);
                    parcelObtain.writeString(messageUId);
                    parcelObtain.writeStrongInterface(callback);
                    this.mRemote.transact(Stub.TRANSACTION_removeUltraMessageExpansion, parcelObtain, parcelObtain2, 0);
                    parcelObtain2.readException();
                } finally {
                    parcelObtain2.recycle();
                    parcelObtain.recycle();
                }
            }

            @Override // io.rong.imlib.IHandler
            public void getBatchRemoteUltraGroupMessages(List<Message> msgList, IGetBatchRemoteUltraGroupMessageCallback callback) throws RemoteException {
                Parcel parcelObtain = Parcel.obtain();
                Parcel parcelObtain2 = Parcel.obtain();
                try {
                    parcelObtain.writeInterfaceToken(IHandler.DESCRIPTOR);
                    _Parcel.writeTypedList(parcelObtain, msgList, 0);
                    parcelObtain.writeStrongInterface(callback);
                    this.mRemote.transact(192, parcelObtain, parcelObtain2, 0);
                    parcelObtain2.readException();
                } finally {
                    parcelObtain2.recycle();
                    parcelObtain.recycle();
                }
            }

            @Override // io.rong.imlib.IHandler
            public void getConversationListForAllChannel(int conversationType, String targetId, int countPerBatch, IProgressResultCallback callback) throws RemoteException {
                Parcel parcelObtain = Parcel.obtain();
                Parcel parcelObtain2 = Parcel.obtain();
                try {
                    parcelObtain.writeInterfaceToken(IHandler.DESCRIPTOR);
                    parcelObtain.writeInt(conversationType);
                    parcelObtain.writeString(targetId);
                    parcelObtain.writeInt(countPerBatch);
                    parcelObtain.writeStrongInterface(callback);
                    this.mRemote.transact(193, parcelObtain, parcelObtain2, 0);
                    parcelObtain2.readException();
                } finally {
                    parcelObtain2.recycle();
                    parcelObtain.recycle();
                }
            }

            @Override // io.rong.imlib.IHandler
            public void getUltraGroupUnreadCount(String targetId, IIntegerCallback callback) throws RemoteException {
                Parcel parcelObtain = Parcel.obtain();
                Parcel parcelObtain2 = Parcel.obtain();
                try {
                    parcelObtain.writeInterfaceToken(IHandler.DESCRIPTOR);
                    parcelObtain.writeString(targetId);
                    parcelObtain.writeStrongInterface(callback);
                    this.mRemote.transact(Stub.TRANSACTION_getUltraGroupUnreadCount, parcelObtain, parcelObtain2, 0);
                    parcelObtain2.readException();
                } finally {
                    parcelObtain2.recycle();
                    parcelObtain.recycle();
                }
            }

            @Override // io.rong.imlib.IHandler
            public void getUltraGroupAllUnreadCount(IIntegerCallback callback) throws RemoteException {
                Parcel parcelObtain = Parcel.obtain();
                Parcel parcelObtain2 = Parcel.obtain();
                try {
                    parcelObtain.writeInterfaceToken(IHandler.DESCRIPTOR);
                    parcelObtain.writeStrongInterface(callback);
                    this.mRemote.transact(Stub.TRANSACTION_getUltraGroupAllUnreadCount, parcelObtain, parcelObtain2, 0);
                    parcelObtain2.readException();
                } finally {
                    parcelObtain2.recycle();
                    parcelObtain.recycle();
                }
            }

            @Override // io.rong.imlib.IHandler
            public void getUltraGroupAllUnreadMentionedCount(IIntegerCallback callback) throws RemoteException {
                Parcel parcelObtain = Parcel.obtain();
                Parcel parcelObtain2 = Parcel.obtain();
                try {
                    parcelObtain.writeInterfaceToken(IHandler.DESCRIPTOR);
                    parcelObtain.writeStrongInterface(callback);
                    this.mRemote.transact(Stub.TRANSACTION_getUltraGroupAllUnreadMentionedCount, parcelObtain, parcelObtain2, 0);
                    parcelObtain2.readException();
                } finally {
                    parcelObtain2.recycle();
                    parcelObtain.recycle();
                }
            }

            @Override // io.rong.imlib.IHandler
            public void syncRcConfiguration(RCConfiguration configuration) throws RemoteException {
                Parcel parcelObtain = Parcel.obtain();
                Parcel parcelObtain2 = Parcel.obtain();
                try {
                    parcelObtain.writeInterfaceToken(IHandler.DESCRIPTOR);
                    _Parcel.writeTypedObject(parcelObtain, configuration, 0);
                    this.mRemote.transact(Stub.TRANSACTION_syncRcConfiguration, parcelObtain, parcelObtain2, 0);
                    parcelObtain2.readException();
                } finally {
                    parcelObtain2.recycle();
                    parcelObtain.recycle();
                }
            }

            @Override // io.rong.imlib.IHandler
            public TranslationInfo getTranslationInfo(int messageId, String language) throws RemoteException {
                Parcel parcelObtain = Parcel.obtain();
                Parcel parcelObtain2 = Parcel.obtain();
                try {
                    parcelObtain.writeInterfaceToken(IHandler.DESCRIPTOR);
                    parcelObtain.writeInt(messageId);
                    parcelObtain.writeString(language);
                    this.mRemote.transact(198, parcelObtain, parcelObtain2, 0);
                    parcelObtain2.readException();
                    return (TranslationInfo) _Parcel.readTypedObject(parcelObtain2, TranslationInfo.CREATOR);
                } finally {
                    parcelObtain2.recycle();
                    parcelObtain.recycle();
                }
            }

            @Override // io.rong.imlib.IHandler
            public void saveMessageTranslation(int message, String content, String targetLanguage) throws RemoteException {
                Parcel parcelObtain = Parcel.obtain();
                Parcel parcelObtain2 = Parcel.obtain();
                try {
                    parcelObtain.writeInterfaceToken(IHandler.DESCRIPTOR);
                    parcelObtain.writeInt(message);
                    parcelObtain.writeString(content);
                    parcelObtain.writeString(targetLanguage);
                    this.mRemote.transact(199, parcelObtain, parcelObtain2, 0);
                    parcelObtain2.readException();
                } finally {
                    parcelObtain2.recycle();
                    parcelObtain.recycle();
                }
            }

            @Override // io.rong.imlib.IHandler
            public boolean isSupportTranslation() throws RemoteException {
                Parcel parcelObtain = Parcel.obtain();
                Parcel parcelObtain2 = Parcel.obtain();
                try {
                    parcelObtain.writeInterfaceToken(IHandler.DESCRIPTOR);
                    this.mRemote.transact(200, parcelObtain, parcelObtain2, 0);
                    parcelObtain2.readException();
                    return parcelObtain2.readInt() != 0;
                } finally {
                    parcelObtain2.recycle();
                    parcelObtain.recycle();
                }
            }

            @Override // io.rong.imlib.IHandler
            public String getAiAddress() throws RemoteException {
                Parcel parcelObtain = Parcel.obtain();
                Parcel parcelObtain2 = Parcel.obtain();
                try {
                    parcelObtain.writeInterfaceToken(IHandler.DESCRIPTOR);
                    this.mRemote.transact(201, parcelObtain, parcelObtain2, 0);
                    parcelObtain2.readException();
                    return parcelObtain2.readString();
                } finally {
                    parcelObtain2.recycle();
                    parcelObtain.recycle();
                }
            }

            @Override // io.rong.imlib.IHandler
            public boolean isOpenSessionConversation() throws RemoteException {
                Parcel parcelObtain = Parcel.obtain();
                Parcel parcelObtain2 = Parcel.obtain();
                try {
                    parcelObtain.writeInterfaceToken(IHandler.DESCRIPTOR);
                    this.mRemote.transact(Stub.TRANSACTION_isOpenSessionConversation, parcelObtain, parcelObtain2, 0);
                    parcelObtain2.readException();
                    return parcelObtain2.readInt() != 0;
                } finally {
                    parcelObtain2.recycle();
                    parcelObtain.recycle();
                }
            }

            @Override // io.rong.imlib.IHandler
            public SlowTaskConfig getSlowTaskConfig() throws RemoteException {
                Parcel parcelObtain = Parcel.obtain();
                Parcel parcelObtain2 = Parcel.obtain();
                try {
                    parcelObtain.writeInterfaceToken(IHandler.DESCRIPTOR);
                    this.mRemote.transact(Stub.TRANSACTION_getSlowTaskConfig, parcelObtain, parcelObtain2, 0);
                    parcelObtain2.readException();
                    return (SlowTaskConfig) _Parcel.readTypedObject(parcelObtain2, SlowTaskConfig.CREATOR);
                } finally {
                    parcelObtain2.recycle();
                    parcelObtain.recycle();
                }
            }

            @Override // io.rong.imlib.IHandler
            public void getConversationChannelNotificationLevel(int type, String targetId, String channelId, ILongCallback callback) throws RemoteException {
                Parcel parcelObtain = Parcel.obtain();
                Parcel parcelObtain2 = Parcel.obtain();
                try {
                    parcelObtain.writeInterfaceToken(IHandler.DESCRIPTOR);
                    parcelObtain.writeInt(type);
                    parcelObtain.writeString(targetId);
                    parcelObtain.writeString(channelId);
                    parcelObtain.writeStrongInterface(callback);
                    this.mRemote.transact(Stub.TRANSACTION_getConversationChannelNotificationLevel, parcelObtain, parcelObtain2, 0);
                    parcelObtain2.readException();
                } finally {
                    parcelObtain2.recycle();
                    parcelObtain.recycle();
                }
            }

            @Override // io.rong.imlib.IHandler
            public void setConversationNotificationLevel(int type, String targetId, int level, IOperationCallback callback) throws RemoteException {
                Parcel parcelObtain = Parcel.obtain();
                Parcel parcelObtain2 = Parcel.obtain();
                try {
                    parcelObtain.writeInterfaceToken(IHandler.DESCRIPTOR);
                    parcelObtain.writeInt(type);
                    parcelObtain.writeString(targetId);
                    parcelObtain.writeInt(level);
                    parcelObtain.writeStrongInterface(callback);
                    this.mRemote.transact(Stub.TRANSACTION_setConversationNotificationLevel, parcelObtain, parcelObtain2, 0);
                    parcelObtain2.readException();
                } finally {
                    parcelObtain2.recycle();
                    parcelObtain.recycle();
                }
            }

            @Override // io.rong.imlib.IHandler
            public void setConversationsNotificationLevel(List<ConversationIdentifier> conversationIdentifierList, int level, IOperationCallback callback) throws RemoteException {
                Parcel parcelObtain = Parcel.obtain();
                Parcel parcelObtain2 = Parcel.obtain();
                try {
                    parcelObtain.writeInterfaceToken(IHandler.DESCRIPTOR);
                    _Parcel.writeTypedList(parcelObtain, conversationIdentifierList, 0);
                    parcelObtain.writeInt(level);
                    parcelObtain.writeStrongInterface(callback);
                    this.mRemote.transact(Stub.TRANSACTION_setConversationsNotificationLevel, parcelObtain, parcelObtain2, 0);
                    parcelObtain2.readException();
                } finally {
                    parcelObtain2.recycle();
                    parcelObtain.recycle();
                }
            }

            @Override // io.rong.imlib.IHandler
            public void setConversationTypeNotificationLevel(int type, int level, IOperationCallback callback) throws RemoteException {
                Parcel parcelObtain = Parcel.obtain();
                Parcel parcelObtain2 = Parcel.obtain();
                try {
                    parcelObtain.writeInterfaceToken(IHandler.DESCRIPTOR);
                    parcelObtain.writeInt(type);
                    parcelObtain.writeInt(level);
                    parcelObtain.writeStrongInterface(callback);
                    this.mRemote.transact(Stub.TRANSACTION_setConversationTypeNotificationLevel, parcelObtain, parcelObtain2, 0);
                    parcelObtain2.readException();
                } finally {
                    parcelObtain2.recycle();
                    parcelObtain.recycle();
                }
            }

            @Override // io.rong.imlib.IHandler
            public void getConversationNotificationLevel(int type, String targetId, ILongCallback callback) throws RemoteException {
                Parcel parcelObtain = Parcel.obtain();
                Parcel parcelObtain2 = Parcel.obtain();
                try {
                    parcelObtain.writeInterfaceToken(IHandler.DESCRIPTOR);
                    parcelObtain.writeInt(type);
                    parcelObtain.writeString(targetId);
                    parcelObtain.writeStrongInterface(callback);
                    this.mRemote.transact(Stub.TRANSACTION_getConversationNotificationLevel, parcelObtain, parcelObtain2, 0);
                    parcelObtain2.readException();
                } finally {
                    parcelObtain2.recycle();
                    parcelObtain.recycle();
                }
            }

            @Override // io.rong.imlib.IHandler
            public void getConversationTypeNotificationLevel(int type, ILongCallback callback) throws RemoteException {
                Parcel parcelObtain = Parcel.obtain();
                Parcel parcelObtain2 = Parcel.obtain();
                try {
                    parcelObtain.writeInterfaceToken(IHandler.DESCRIPTOR);
                    parcelObtain.writeInt(type);
                    parcelObtain.writeStrongInterface(callback);
                    this.mRemote.transact(Stub.TRANSACTION_getConversationTypeNotificationLevel, parcelObtain, parcelObtain2, 0);
                    parcelObtain2.readException();
                } finally {
                    parcelObtain2.recycle();
                    parcelObtain.recycle();
                }
            }

            @Override // io.rong.imlib.IHandler
            public void getUltraGroupConversationDefaultNotificationLevel(String targetId, ILongCallback callback) throws RemoteException {
                Parcel parcelObtain = Parcel.obtain();
                Parcel parcelObtain2 = Parcel.obtain();
                try {
                    parcelObtain.writeInterfaceToken(IHandler.DESCRIPTOR);
                    parcelObtain.writeString(targetId);
                    parcelObtain.writeStrongInterface(callback);
                    this.mRemote.transact(Stub.TRANSACTION_getUltraGroupConversationDefaultNotificationLevel, parcelObtain, parcelObtain2, 0);
                    parcelObtain2.readException();
                } finally {
                    parcelObtain2.recycle();
                    parcelObtain.recycle();
                }
            }

            @Override // io.rong.imlib.IHandler
            public void getUltraGroupConversationChannelDefaultNotificationLevel(String targetId, String channelId, ILongCallback callback) throws RemoteException {
                Parcel parcelObtain = Parcel.obtain();
                Parcel parcelObtain2 = Parcel.obtain();
                try {
                    parcelObtain.writeInterfaceToken(IHandler.DESCRIPTOR);
                    parcelObtain.writeString(targetId);
                    parcelObtain.writeString(channelId);
                    parcelObtain.writeStrongInterface(callback);
                    this.mRemote.transact(Stub.TRANSACTION_getUltraGroupConversationChannelDefaultNotificationLevel, parcelObtain, parcelObtain2, 0);
                    parcelObtain2.readException();
                } finally {
                    parcelObtain2.recycle();
                    parcelObtain.recycle();
                }
            }

            @Override // io.rong.imlib.IHandler
            public void setUltraGroupConversationDefaultNotificationLevel(String targetId, int level, IOperationCallback callback) throws RemoteException {
                Parcel parcelObtain = Parcel.obtain();
                Parcel parcelObtain2 = Parcel.obtain();
                try {
                    parcelObtain.writeInterfaceToken(IHandler.DESCRIPTOR);
                    parcelObtain.writeString(targetId);
                    parcelObtain.writeInt(level);
                    parcelObtain.writeStrongInterface(callback);
                    this.mRemote.transact(Stub.TRANSACTION_setUltraGroupConversationDefaultNotificationLevel, parcelObtain, parcelObtain2, 0);
                    parcelObtain2.readException();
                } finally {
                    parcelObtain2.recycle();
                    parcelObtain.recycle();
                }
            }

            @Override // io.rong.imlib.IHandler
            public void setUltraGroupConversationChannelDefaultNotificationLevel(String targetId, String channelId, int level, IOperationCallback callback) throws RemoteException {
                Parcel parcelObtain = Parcel.obtain();
                Parcel parcelObtain2 = Parcel.obtain();
                try {
                    parcelObtain.writeInterfaceToken(IHandler.DESCRIPTOR);
                    parcelObtain.writeString(targetId);
                    parcelObtain.writeString(channelId);
                    parcelObtain.writeInt(level);
                    parcelObtain.writeStrongInterface(callback);
                    this.mRemote.transact(Stub.TRANSACTION_setUltraGroupConversationChannelDefaultNotificationLevel, parcelObtain, parcelObtain2, 0);
                    parcelObtain2.readException();
                } finally {
                    parcelObtain2.recycle();
                    parcelObtain.recycle();
                }
            }

            @Override // io.rong.imlib.IHandler
            public void getConversationListWithAllChannel(int[] types, int countPerBatch, IProgressResultCallback callback) throws RemoteException {
                Parcel parcelObtain = Parcel.obtain();
                Parcel parcelObtain2 = Parcel.obtain();
                try {
                    parcelObtain.writeInterfaceToken(IHandler.DESCRIPTOR);
                    parcelObtain.writeIntArray(types);
                    parcelObtain.writeInt(countPerBatch);
                    parcelObtain.writeStrongInterface(callback);
                    this.mRemote.transact(Stub.TRANSACTION_getConversationListWithAllChannel, parcelObtain, parcelObtain2, 0);
                    parcelObtain2.readException();
                } finally {
                    parcelObtain2.recycle();
                    parcelObtain.recycle();
                }
            }

            @Override // io.rong.imlib.IHandler
            public void getConversationListWithAllChannelByPage(int[] types, long ts, int count, int countPerBatch, IProgressResultCallback callback) throws RemoteException {
                Parcel parcelObtain = Parcel.obtain();
                Parcel parcelObtain2 = Parcel.obtain();
                try {
                    parcelObtain.writeInterfaceToken(IHandler.DESCRIPTOR);
                    parcelObtain.writeIntArray(types);
                    parcelObtain.writeLong(ts);
                    parcelObtain.writeInt(count);
                    parcelObtain.writeInt(countPerBatch);
                    parcelObtain.writeStrongInterface(callback);
                    this.mRemote.transact(Stub.TRANSACTION_getConversationListWithAllChannelByPage, parcelObtain, parcelObtain2, 0);
                    parcelObtain2.readException();
                } finally {
                    parcelObtain2.recycle();
                    parcelObtain.recycle();
                }
            }

            @Override // io.rong.imlib.IHandler
            public void searchMessageForAllChannel(String targetId, int categoryId, String keyword, int count, long timestamp, IProgressResultCallback callback) throws RemoteException {
                Parcel parcelObtain = Parcel.obtain();
                Parcel parcelObtain2 = Parcel.obtain();
                try {
                    parcelObtain.writeInterfaceToken(IHandler.DESCRIPTOR);
                    parcelObtain.writeString(targetId);
                    parcelObtain.writeInt(categoryId);
                    parcelObtain.writeString(keyword);
                    parcelObtain.writeInt(count);
                    parcelObtain.writeLong(timestamp);
                    parcelObtain.writeStrongInterface(callback);
                    this.mRemote.transact(Stub.TRANSACTION_searchMessageForAllChannel, parcelObtain, parcelObtain2, 0);
                    parcelObtain2.readException();
                } finally {
                    parcelObtain2.recycle();
                    parcelObtain.recycle();
                }
            }

            @Override // io.rong.imlib.IHandler
            public void searchMessageByTimestampForAllChannel(String targetId, int categoryId, String keyword, long startTime, long endTime, int offset, int limit, IProgressResultCallback callback) throws RemoteException {
                Parcel parcelObtain = Parcel.obtain();
                Parcel parcelObtain2 = Parcel.obtain();
                try {
                    parcelObtain.writeInterfaceToken(IHandler.DESCRIPTOR);
                    parcelObtain.writeString(targetId);
                    parcelObtain.writeInt(categoryId);
                    parcelObtain.writeString(keyword);
                    parcelObtain.writeLong(startTime);
                    parcelObtain.writeLong(endTime);
                    parcelObtain.writeInt(offset);
                    parcelObtain.writeInt(limit);
                    parcelObtain.writeStrongInterface(callback);
                    this.mRemote.transact(Stub.TRANSACTION_searchMessageByTimestampForAllChannel, parcelObtain, parcelObtain2, 0);
                    parcelObtain2.readException();
                } finally {
                    parcelObtain2.recycle();
                    parcelObtain.recycle();
                }
            }

            @Override // io.rong.imlib.IHandler
            public void searchConversationForAllChannel(String keyword, int[] types, String[] objName, IProgressResultCallback callback) throws RemoteException {
                Parcel parcelObtain = Parcel.obtain();
                Parcel parcelObtain2 = Parcel.obtain();
                try {
                    parcelObtain.writeInterfaceToken(IHandler.DESCRIPTOR);
                    parcelObtain.writeString(keyword);
                    parcelObtain.writeIntArray(types);
                    parcelObtain.writeStringArray(objName);
                    parcelObtain.writeStrongInterface(callback);
                    this.mRemote.transact(Stub.TRANSACTION_searchConversationForAllChannel, parcelObtain, parcelObtain2, 0);
                    parcelObtain2.readException();
                } finally {
                    parcelObtain2.recycle();
                    parcelObtain.recycle();
                }
            }

            @Override // io.rong.imlib.IHandler
            public void getUltraGroupChannelList(String targetId, int channelType, int countPerBatch, IProgressResultCallback callback) throws RemoteException {
                Parcel parcelObtain = Parcel.obtain();
                Parcel parcelObtain2 = Parcel.obtain();
                try {
                    parcelObtain.writeInterfaceToken(IHandler.DESCRIPTOR);
                    parcelObtain.writeString(targetId);
                    parcelObtain.writeInt(channelType);
                    parcelObtain.writeInt(countPerBatch);
                    parcelObtain.writeStrongInterface(callback);
                    this.mRemote.transact(Stub.TRANSACTION_getUltraGroupChannelList, parcelObtain, parcelObtain2, 0);
                    parcelObtain2.readException();
                } finally {
                    parcelObtain2.recycle();
                    parcelObtain.recycle();
                }
            }

            @Override // io.rong.imlib.IHandler
            public void setRLogLevel(int level) throws RemoteException {
                Parcel parcelObtain = Parcel.obtain();
                Parcel parcelObtain2 = Parcel.obtain();
                try {
                    parcelObtain.writeInterfaceToken(IHandler.DESCRIPTOR);
                    parcelObtain.writeInt(level);
                    this.mRemote.transact(Stub.TRANSACTION_setRLogLevel, parcelObtain, parcelObtain2, 0);
                    parcelObtain2.readException();
                } finally {
                    parcelObtain2.recycle();
                    parcelObtain.recycle();
                }
            }

            @Override // io.rong.imlib.IHandler
            public void getLevelUnreadCount(int[] types, int[] levels, IIntegerCallback callback) throws RemoteException {
                Parcel parcelObtain = Parcel.obtain();
                Parcel parcelObtain2 = Parcel.obtain();
                try {
                    parcelObtain.writeInterfaceToken(IHandler.DESCRIPTOR);
                    parcelObtain.writeIntArray(types);
                    parcelObtain.writeIntArray(levels);
                    parcelObtain.writeStrongInterface(callback);
                    this.mRemote.transact(Stub.TRANSACTION_getLevelUnreadCount, parcelObtain, parcelObtain2, 0);
                    parcelObtain2.readException();
                } finally {
                    parcelObtain2.recycle();
                    parcelObtain.recycle();
                }
            }

            @Override // io.rong.imlib.IHandler
            public void getUnreadMentionedCount(int[] types, int[] levels, IIntegerCallback callback) throws RemoteException {
                Parcel parcelObtain = Parcel.obtain();
                Parcel parcelObtain2 = Parcel.obtain();
                try {
                    parcelObtain.writeInterfaceToken(IHandler.DESCRIPTOR);
                    parcelObtain.writeIntArray(types);
                    parcelObtain.writeIntArray(levels);
                    parcelObtain.writeStrongInterface(callback);
                    this.mRemote.transact(222, parcelObtain, parcelObtain2, 0);
                    parcelObtain2.readException();
                } finally {
                    parcelObtain2.recycle();
                    parcelObtain.recycle();
                }
            }

            @Override // io.rong.imlib.IHandler
            public void getUltraGroupUnreadCountByLevels(String targetId, int[] levels, IIntegerCallback callback) throws RemoteException {
                Parcel parcelObtain = Parcel.obtain();
                Parcel parcelObtain2 = Parcel.obtain();
                try {
                    parcelObtain.writeInterfaceToken(IHandler.DESCRIPTOR);
                    parcelObtain.writeString(targetId);
                    parcelObtain.writeIntArray(levels);
                    parcelObtain.writeStrongInterface(callback);
                    this.mRemote.transact(223, parcelObtain, parcelObtain2, 0);
                    parcelObtain2.readException();
                } finally {
                    parcelObtain2.recycle();
                    parcelObtain.recycle();
                }
            }

            @Override // io.rong.imlib.IHandler
            public void getUltraGroupUnreadMentionedCount(String targetId, int[] levels, IIntegerCallback callback) throws RemoteException {
                Parcel parcelObtain = Parcel.obtain();
                Parcel parcelObtain2 = Parcel.obtain();
                try {
                    parcelObtain.writeInterfaceToken(IHandler.DESCRIPTOR);
                    parcelObtain.writeString(targetId);
                    parcelObtain.writeIntArray(levels);
                    parcelObtain.writeStrongInterface(callback);
                    this.mRemote.transact(224, parcelObtain, parcelObtain2, 0);
                    parcelObtain2.readException();
                } finally {
                    parcelObtain2.recycle();
                    parcelObtain.recycle();
                }
            }

            @Override // io.rong.imlib.IHandler
            public void getUltraGroupUnreadMentionedDigests(String targetId, String channelId, long sendTime, int count, IGetUltraGroupUnreadMentionedDigestsCallback callback) throws RemoteException {
                Parcel parcelObtain = Parcel.obtain();
                Parcel parcelObtain2 = Parcel.obtain();
                try {
                    parcelObtain.writeInterfaceToken(IHandler.DESCRIPTOR);
                    parcelObtain.writeString(targetId);
                    parcelObtain.writeString(channelId);
                    parcelObtain.writeLong(sendTime);
                    parcelObtain.writeInt(count);
                    parcelObtain.writeStrongInterface(callback);
                    this.mRemote.transact(Stub.TRANSACTION_getUltraGroupUnreadMentionedDigests, parcelObtain, parcelObtain2, 0);
                    parcelObtain2.readException();
                } finally {
                    parcelObtain2.recycle();
                    parcelObtain.recycle();
                }
            }

            @Override // io.rong.imlib.IHandler
            public void getBatchLocalMessage(int type, String targetId, String channelId, List<String> messageUIDs, IProgressResultCallback callback) throws RemoteException {
                Parcel parcelObtain = Parcel.obtain();
                Parcel parcelObtain2 = Parcel.obtain();
                try {
                    parcelObtain.writeInterfaceToken(IHandler.DESCRIPTOR);
                    parcelObtain.writeInt(type);
                    parcelObtain.writeString(targetId);
                    parcelObtain.writeString(channelId);
                    parcelObtain.writeStringList(messageUIDs);
                    parcelObtain.writeStrongInterface(callback);
                    this.mRemote.transact(Stub.TRANSACTION_getBatchLocalMessage, parcelObtain, parcelObtain2, 0);
                    parcelObtain2.readException();
                } finally {
                    parcelObtain2.recycle();
                    parcelObtain.recycle();
                }
            }

            @Override // io.rong.imlib.IHandler
            public void sendGroupCallSignalInfo(String targetId, String key, String signalInfo, IGroupCallSignalCallBack callback) throws RemoteException {
                Parcel parcelObtain = Parcel.obtain();
                Parcel parcelObtain2 = Parcel.obtain();
                try {
                    parcelObtain.writeInterfaceToken(IHandler.DESCRIPTOR);
                    parcelObtain.writeString(targetId);
                    parcelObtain.writeString(key);
                    parcelObtain.writeString(signalInfo);
                    parcelObtain.writeStrongInterface(callback);
                    this.mRemote.transact(Stub.TRANSACTION_sendGroupCallSignalInfo, parcelObtain, parcelObtain2, 0);
                    parcelObtain2.readException();
                } finally {
                    parcelObtain2.recycle();
                    parcelObtain.recycle();
                }
            }

            @Override // io.rong.imlib.IHandler
            public void setGroupCallSignalListener(IGroupCallSignalListener listener) throws RemoteException {
                Parcel parcelObtain = Parcel.obtain();
                Parcel parcelObtain2 = Parcel.obtain();
                try {
                    parcelObtain.writeInterfaceToken(IHandler.DESCRIPTOR);
                    parcelObtain.writeStrongInterface(listener);
                    this.mRemote.transact(Stub.TRANSACTION_setGroupCallSignalListener, parcelObtain, parcelObtain2, 0);
                    parcelObtain2.readException();
                } finally {
                    parcelObtain2.recycle();
                    parcelObtain.recycle();
                }
            }

            @Override // io.rong.imlib.IHandler
            public void setIMProxy(RCIMProxy proxy) throws RemoteException {
                Parcel parcelObtain = Parcel.obtain();
                Parcel parcelObtain2 = Parcel.obtain();
                try {
                    parcelObtain.writeInterfaceToken(IHandler.DESCRIPTOR);
                    _Parcel.writeTypedObject(parcelObtain, proxy, 0);
                    this.mRemote.transact(Stub.TRANSACTION_setIMProxy, parcelObtain, parcelObtain2, 0);
                    parcelObtain2.readException();
                } finally {
                    parcelObtain2.recycle();
                    parcelObtain.recycle();
                }
            }

            @Override // io.rong.imlib.IHandler
            public void setCheckDuplicateMessage(boolean enableCheck) throws RemoteException {
                Parcel parcelObtain = Parcel.obtain();
                Parcel parcelObtain2 = Parcel.obtain();
                try {
                    parcelObtain.writeInterfaceToken(IHandler.DESCRIPTOR);
                    parcelObtain.writeInt(enableCheck ? 1 : 0);
                    this.mRemote.transact(Stub.TRANSACTION_setCheckDuplicateMessage, parcelObtain, parcelObtain2, 0);
                    parcelObtain2.readException();
                } finally {
                    parcelObtain2.recycle();
                    parcelObtain.recycle();
                }
            }

            @Override // io.rong.imlib.IHandler
            public void setUltraGroupEventListener(ReceiveUltraGroupEventListener listener) throws RemoteException {
                Parcel parcelObtain = Parcel.obtain();
                Parcel parcelObtain2 = Parcel.obtain();
                try {
                    parcelObtain.writeInterfaceToken(IHandler.DESCRIPTOR);
                    parcelObtain.writeStrongInterface(listener);
                    this.mRemote.transact(Stub.TRANSACTION_setUltraGroupEventListener, parcelObtain, parcelObtain2, 0);
                    parcelObtain2.readException();
                } finally {
                    parcelObtain2.recycle();
                    parcelObtain.recycle();
                }
            }

            @Override // io.rong.imlib.IHandler
            public void getUltraGroupConversationUnreadInfoList(String[] targetIds, int countPerBatch, IProgressResultCallback callback) throws RemoteException {
                Parcel parcelObtain = Parcel.obtain();
                Parcel parcelObtain2 = Parcel.obtain();
                try {
                    parcelObtain.writeInterfaceToken(IHandler.DESCRIPTOR);
                    parcelObtain.writeStringArray(targetIds);
                    parcelObtain.writeInt(countPerBatch);
                    parcelObtain.writeStrongInterface(callback);
                    this.mRemote.transact(Stub.TRANSACTION_getUltraGroupConversationUnreadInfoList, parcelObtain, parcelObtain2, 0);
                    parcelObtain2.readException();
                } finally {
                    parcelObtain2.recycle();
                    parcelObtain.recycle();
                }
            }

            @Override // io.rong.imlib.IHandler
            public void getUltraGroupMessageCountByTimeRange(String targetId, String[] channelIdList, long startTime, long endTime, IIntegerCallback callback) throws RemoteException {
                Parcel parcelObtain = Parcel.obtain();
                Parcel parcelObtain2 = Parcel.obtain();
                try {
                    parcelObtain.writeInterfaceToken(IHandler.DESCRIPTOR);
                    parcelObtain.writeString(targetId);
                    parcelObtain.writeStringArray(channelIdList);
                    parcelObtain.writeLong(startTime);
                    parcelObtain.writeLong(endTime);
                    parcelObtain.writeStrongInterface(callback);
                    this.mRemote.transact(Stub.TRANSACTION_getUltraGroupMessageCountByTimeRange, parcelObtain, parcelObtain2, 0);
                    parcelObtain2.readException();
                } finally {
                    parcelObtain2.recycle();
                    parcelObtain.recycle();
                }
            }

            @Override // io.rong.imlib.IHandler
            public void getConversationMessageCountByTimeRange(String targetId, int type, long startTime, long endTime, IIntegerCallback callback) throws RemoteException {
                Parcel parcelObtain = Parcel.obtain();
                Parcel parcelObtain2 = Parcel.obtain();
                try {
                    parcelObtain.writeInterfaceToken(IHandler.DESCRIPTOR);
                    parcelObtain.writeString(targetId);
                    parcelObtain.writeInt(type);
                    parcelObtain.writeLong(startTime);
                    parcelObtain.writeLong(endTime);
                    parcelObtain.writeStrongInterface(callback);
                    this.mRemote.transact(Stub.TRANSACTION_getConversationMessageCountByTimeRange, parcelObtain, parcelObtain2, 0);
                    parcelObtain2.readException();
                } finally {
                    parcelObtain2.recycle();
                    parcelObtain.recycle();
                }
            }

            @Override // io.rong.imlib.IHandler
            public void sendReadReceiptMessageV4(int conversationType, String targetId, String channelId, String startMsgUid, String endMsgUid, ISendReadReceiptMessageCallback callback) throws RemoteException {
                Parcel parcelObtain = Parcel.obtain();
                Parcel parcelObtain2 = Parcel.obtain();
                try {
                    parcelObtain.writeInterfaceToken(IHandler.DESCRIPTOR);
                    parcelObtain.writeInt(conversationType);
                    parcelObtain.writeString(targetId);
                    parcelObtain.writeString(channelId);
                    parcelObtain.writeString(startMsgUid);
                    parcelObtain.writeString(endMsgUid);
                    parcelObtain.writeStrongInterface(callback);
                    this.mRemote.transact(Stub.TRANSACTION_sendReadReceiptMessageV4, parcelObtain, parcelObtain2, 0);
                    parcelObtain2.readException();
                } finally {
                    parcelObtain2.recycle();
                    parcelObtain.recycle();
                }
            }

            @Override // io.rong.imlib.IHandler
            public void getMessageReadReceipt(String targetId, String channelId, String msgUId, IGetMessageReaderV4Callback callback) throws RemoteException {
                Parcel parcelObtain = Parcel.obtain();
                Parcel parcelObtain2 = Parcel.obtain();
                try {
                    parcelObtain.writeInterfaceToken(IHandler.DESCRIPTOR);
                    parcelObtain.writeString(targetId);
                    parcelObtain.writeString(channelId);
                    parcelObtain.writeString(msgUId);
                    parcelObtain.writeStrongInterface(callback);
                    this.mRemote.transact(Stub.TRANSACTION_getMessageReadReceipt, parcelObtain, parcelObtain2, 0);
                    parcelObtain2.readException();
                } finally {
                    parcelObtain2.recycle();
                    parcelObtain.recycle();
                }
            }

            @Override // io.rong.imlib.IHandler
            public void updateConversationReadTime(int conversationType, String targetId, String channelId, long readTime, IOperationCallback callback) throws RemoteException {
                Parcel parcelObtain = Parcel.obtain();
                Parcel parcelObtain2 = Parcel.obtain();
                try {
                    parcelObtain.writeInterfaceToken(IHandler.DESCRIPTOR);
                    parcelObtain.writeInt(conversationType);
                    parcelObtain.writeString(targetId);
                    parcelObtain.writeString(channelId);
                    parcelObtain.writeLong(readTime);
                    parcelObtain.writeStrongInterface(callback);
                    this.mRemote.transact(Stub.TRANSACTION_updateConversationReadTime, parcelObtain, parcelObtain2, 0);
                    parcelObtain2.readException();
                } finally {
                    parcelObtain2.recycle();
                    parcelObtain.recycle();
                }
            }

            @Override // io.rong.imlib.IHandler
            public void getContinuousMessages(Conversation conversation, RemoteHistoryMsgOption remoteHistoryMsgOption, IResultCallbackEx callback) throws RemoteException {
                Parcel parcelObtain = Parcel.obtain();
                Parcel parcelObtain2 = Parcel.obtain();
                try {
                    parcelObtain.writeInterfaceToken(IHandler.DESCRIPTOR);
                    _Parcel.writeTypedObject(parcelObtain, conversation, 0);
                    _Parcel.writeTypedObject(parcelObtain, remoteHistoryMsgOption, 0);
                    parcelObtain.writeStrongInterface(callback);
                    this.mRemote.transact(Stub.TRANSACTION_getContinuousMessages, parcelObtain, parcelObtain2, 0);
                    parcelObtain2.readException();
                } finally {
                    parcelObtain2.recycle();
                    parcelObtain.recycle();
                }
            }

            @Override // io.rong.imlib.IHandler
            public void subscribeEvent(SubscribeEventRequest request, ISubscribeEventCallback callback) throws RemoteException {
                Parcel parcelObtain = Parcel.obtain();
                Parcel parcelObtain2 = Parcel.obtain();
                try {
                    parcelObtain.writeInterfaceToken(IHandler.DESCRIPTOR);
                    _Parcel.writeTypedObject(parcelObtain, request, 0);
                    parcelObtain.writeStrongInterface(callback);
                    this.mRemote.transact(Stub.TRANSACTION_subscribeEvent, parcelObtain, parcelObtain2, 0);
                    parcelObtain2.readException();
                } finally {
                    parcelObtain2.recycle();
                    parcelObtain.recycle();
                }
            }

            @Override // io.rong.imlib.IHandler
            public void unSubscribeEvent(SubscribeEventRequest request, ISubscribeEventCallback callback) throws RemoteException {
                Parcel parcelObtain = Parcel.obtain();
                Parcel parcelObtain2 = Parcel.obtain();
                try {
                    parcelObtain.writeInterfaceToken(IHandler.DESCRIPTOR);
                    _Parcel.writeTypedObject(parcelObtain, request, 0);
                    parcelObtain.writeStrongInterface(callback);
                    this.mRemote.transact(240, parcelObtain, parcelObtain2, 0);
                    parcelObtain2.readException();
                } finally {
                    parcelObtain2.recycle();
                    parcelObtain.recycle();
                }
            }

            @Override // io.rong.imlib.IHandler
            public void getSubscribeUserList(SubscribeEventRequest request, int pageCount, int index, IProgressResultCallback callback) throws RemoteException {
                Parcel parcelObtain = Parcel.obtain();
                Parcel parcelObtain2 = Parcel.obtain();
                try {
                    parcelObtain.writeInterfaceToken(IHandler.DESCRIPTOR);
                    _Parcel.writeTypedObject(parcelObtain, request, 0);
                    parcelObtain.writeInt(pageCount);
                    parcelObtain.writeInt(index);
                    parcelObtain.writeStrongInterface(callback);
                    this.mRemote.transact(Stub.TRANSACTION_getSubscribeUserList, parcelObtain, parcelObtain2, 0);
                    parcelObtain2.readException();
                } finally {
                    parcelObtain2.recycle();
                    parcelObtain.recycle();
                }
            }

            @Override // io.rong.imlib.IHandler
            public void getSubscribeStatusByUserIds(SubscribeEventRequest request, IProgressResultCallback callback) throws RemoteException {
                Parcel parcelObtain = Parcel.obtain();
                Parcel parcelObtain2 = Parcel.obtain();
                try {
                    parcelObtain.writeInterfaceToken(IHandler.DESCRIPTOR);
                    _Parcel.writeTypedObject(parcelObtain, request, 0);
                    parcelObtain.writeStrongInterface(callback);
                    this.mRemote.transact(Stub.TRANSACTION_getSubscribeStatusByUserIds, parcelObtain, parcelObtain2, 0);
                    parcelObtain2.readException();
                } finally {
                    parcelObtain2.recycle();
                    parcelObtain.recycle();
                }
            }

            @Override // io.rong.imlib.IHandler
            public void getSubscribeUsersOnlineStatus(List<String> userIds, IProgressResultCallback callback) throws RemoteException {
                Parcel parcelObtain = Parcel.obtain();
                Parcel parcelObtain2 = Parcel.obtain();
                try {
                    parcelObtain.writeInterfaceToken(IHandler.DESCRIPTOR);
                    parcelObtain.writeStringList(userIds);
                    parcelObtain.writeStrongInterface(callback);
                    this.mRemote.transact(Stub.TRANSACTION_getSubscribeUsersOnlineStatus, parcelObtain, parcelObtain2, 0);
                    parcelObtain2.readException();
                } finally {
                    parcelObtain2.recycle();
                    parcelObtain.recycle();
                }
            }

            @Override // io.rong.imlib.IHandler
            public void addSubscribeEventListener(IOnSubscribeEventListener listener) throws RemoteException {
                Parcel parcelObtain = Parcel.obtain();
                Parcel parcelObtain2 = Parcel.obtain();
                try {
                    parcelObtain.writeInterfaceToken(IHandler.DESCRIPTOR);
                    parcelObtain.writeStrongInterface(listener);
                    this.mRemote.transact(Stub.TRANSACTION_addSubscribeEventListener, parcelObtain, parcelObtain2, 0);
                    parcelObtain2.readException();
                } finally {
                    parcelObtain2.recycle();
                    parcelObtain.recycle();
                }
            }

            @Override // io.rong.imlib.IHandler
            public boolean isSubscribeEnabled(int subscribeType) throws RemoteException {
                Parcel parcelObtain = Parcel.obtain();
                Parcel parcelObtain2 = Parcel.obtain();
                try {
                    parcelObtain.writeInterfaceToken(IHandler.DESCRIPTOR);
                    parcelObtain.writeInt(subscribeType);
                    this.mRemote.transact(Stub.TRANSACTION_isSubscribeEnabled, parcelObtain, parcelObtain2, 0);
                    parcelObtain2.readException();
                    return parcelObtain2.readInt() != 0;
                } finally {
                    parcelObtain2.recycle();
                    parcelObtain.recycle();
                }
            }

            @Override // io.rong.imlib.IHandler
            public void updateMyUserProfile(UserProfile userProfile, IUpdateUserProfileCallback callback) throws RemoteException {
                Parcel parcelObtain = Parcel.obtain();
                Parcel parcelObtain2 = Parcel.obtain();
                try {
                    parcelObtain.writeInterfaceToken(IHandler.DESCRIPTOR);
                    _Parcel.writeTypedObject(parcelObtain, userProfile, 0);
                    parcelObtain.writeStrongInterface(callback);
                    this.mRemote.transact(Stub.TRANSACTION_updateMyUserProfile, parcelObtain, parcelObtain2, 0);
                    parcelObtain2.readException();
                } finally {
                    parcelObtain2.recycle();
                    parcelObtain.recycle();
                }
            }

            @Override // io.rong.imlib.IHandler
            public void getUserProfiles(List<String> userIdList, IProgressResultCallback callback) throws RemoteException {
                Parcel parcelObtain = Parcel.obtain();
                Parcel parcelObtain2 = Parcel.obtain();
                try {
                    parcelObtain.writeInterfaceToken(IHandler.DESCRIPTOR);
                    parcelObtain.writeStringList(userIdList);
                    parcelObtain.writeStrongInterface(callback);
                    this.mRemote.transact(Stub.TRANSACTION_getUserProfiles, parcelObtain, parcelObtain2, 0);
                    parcelObtain2.readException();
                } finally {
                    parcelObtain2.recycle();
                    parcelObtain.recycle();
                }
            }

            @Override // io.rong.imlib.IHandler
            public void getMyUserProfile(IResultCallback callback) throws RemoteException {
                Parcel parcelObtain = Parcel.obtain();
                Parcel parcelObtain2 = Parcel.obtain();
                try {
                    parcelObtain.writeInterfaceToken(IHandler.DESCRIPTOR);
                    parcelObtain.writeStrongInterface(callback);
                    this.mRemote.transact(Stub.TRANSACTION_getMyUserProfile, parcelObtain, parcelObtain2, 0);
                    parcelObtain2.readException();
                } finally {
                    parcelObtain2.recycle();
                    parcelObtain.recycle();
                }
            }

            @Override // io.rong.imlib.IHandler
            public void updateMyUserProfileVisibility(int visibility, IBooleanCallback callback) throws RemoteException {
                Parcel parcelObtain = Parcel.obtain();
                Parcel parcelObtain2 = Parcel.obtain();
                try {
                    parcelObtain.writeInterfaceToken(IHandler.DESCRIPTOR);
                    parcelObtain.writeInt(visibility);
                    parcelObtain.writeStrongInterface(callback);
                    this.mRemote.transact(Stub.TRANSACTION_updateMyUserProfileVisibility, parcelObtain, parcelObtain2, 0);
                    parcelObtain2.readException();
                } finally {
                    parcelObtain2.recycle();
                    parcelObtain.recycle();
                }
            }

            @Override // io.rong.imlib.IHandler
            public void getMyUserProfileVisibility(IIntegerCallback callback) throws RemoteException {
                Parcel parcelObtain = Parcel.obtain();
                Parcel parcelObtain2 = Parcel.obtain();
                try {
                    parcelObtain.writeInterfaceToken(IHandler.DESCRIPTOR);
                    parcelObtain.writeStrongInterface(callback);
                    this.mRemote.transact(250, parcelObtain, parcelObtain2, 0);
                    parcelObtain2.readException();
                } finally {
                    parcelObtain2.recycle();
                    parcelObtain.recycle();
                }
            }

            @Override // io.rong.imlib.IHandler
            public void searchUserProfileByUniqueId(String uniqueId, IResultCallback callback) throws RemoteException {
                Parcel parcelObtain = Parcel.obtain();
                Parcel parcelObtain2 = Parcel.obtain();
                try {
                    parcelObtain.writeInterfaceToken(IHandler.DESCRIPTOR);
                    parcelObtain.writeString(uniqueId);
                    parcelObtain.writeStrongInterface(callback);
                    this.mRemote.transact(Stub.TRANSACTION_searchUserProfileByUniqueId, parcelObtain, parcelObtain2, 0);
                    parcelObtain2.readException();
                } finally {
                    parcelObtain2.recycle();
                    parcelObtain.recycle();
                }
            }

            @Override // io.rong.imlib.IHandler
            public boolean isUserProfileEnabled() throws RemoteException {
                Parcel parcelObtain = Parcel.obtain();
                Parcel parcelObtain2 = Parcel.obtain();
                try {
                    parcelObtain.writeInterfaceToken(IHandler.DESCRIPTOR);
                    this.mRemote.transact(Stub.TRANSACTION_isUserProfileEnabled, parcelObtain, parcelObtain2, 0);
                    parcelObtain2.readException();
                    return parcelObtain2.readInt() != 0;
                } finally {
                    parcelObtain2.recycle();
                    parcelObtain.recycle();
                }
            }

            @Override // io.rong.imlib.IHandler
            public void setGroupEventListener(IGroupEventListener listener) throws RemoteException {
                Parcel parcelObtain = Parcel.obtain();
                Parcel parcelObtain2 = Parcel.obtain();
                try {
                    parcelObtain.writeInterfaceToken(IHandler.DESCRIPTOR);
                    parcelObtain.writeStrongInterface(listener);
                    this.mRemote.transact(Stub.TRANSACTION_setGroupEventListener, parcelObtain, parcelObtain2, 0);
                    parcelObtain2.readException();
                } finally {
                    parcelObtain2.recycle();
                    parcelObtain.recycle();
                }
            }

            @Override // io.rong.imlib.IHandler
            public void createGroup(GroupInfo groupInfo, List<String> inviteeUserIds, IExamineCallback callback) throws RemoteException {
                Parcel parcelObtain = Parcel.obtain();
                Parcel parcelObtain2 = Parcel.obtain();
                try {
                    parcelObtain.writeInterfaceToken(IHandler.DESCRIPTOR);
                    _Parcel.writeTypedObject(parcelObtain, groupInfo, 0);
                    parcelObtain.writeStringList(inviteeUserIds);
                    parcelObtain.writeStrongInterface(callback);
                    this.mRemote.transact(254, parcelObtain, parcelObtain2, 0);
                    parcelObtain2.readException();
                } finally {
                    parcelObtain2.recycle();
                    parcelObtain.recycle();
                }
            }

            @Override // io.rong.imlib.IHandler
            public void updateGroupInfo(GroupInfo groupInfo, IExamineCallback callback) throws RemoteException {
                Parcel parcelObtain = Parcel.obtain();
                Parcel parcelObtain2 = Parcel.obtain();
                try {
                    parcelObtain.writeInterfaceToken(IHandler.DESCRIPTOR);
                    _Parcel.writeTypedObject(parcelObtain, groupInfo, 0);
                    parcelObtain.writeStrongInterface(callback);
                    this.mRemote.transact(255, parcelObtain, parcelObtain2, 0);
                    parcelObtain2.readException();
                } finally {
                    parcelObtain2.recycle();
                    parcelObtain.recycle();
                }
            }

            @Override // io.rong.imlib.IHandler
            public void getGroupsInfo(List<String> groupIds, IProgressResultCallback callback) throws RemoteException {
                Parcel parcelObtain = Parcel.obtain();
                Parcel parcelObtain2 = Parcel.obtain();
                try {
                    parcelObtain.writeInterfaceToken(IHandler.DESCRIPTOR);
                    parcelObtain.writeStringList(groupIds);
                    parcelObtain.writeStrongInterface(callback);
                    this.mRemote.transact(256, parcelObtain, parcelObtain2, 0);
                    parcelObtain2.readException();
                } finally {
                    parcelObtain2.recycle();
                    parcelObtain.recycle();
                }
            }

            @Override // io.rong.imlib.IHandler
            public void kickGroupMembers(String groupId, List<String> userIds, QuitGroupConfig config, IOperationCallback callback) throws RemoteException {
                Parcel parcelObtain = Parcel.obtain();
                Parcel parcelObtain2 = Parcel.obtain();
                try {
                    parcelObtain.writeInterfaceToken(IHandler.DESCRIPTOR);
                    parcelObtain.writeString(groupId);
                    parcelObtain.writeStringList(userIds);
                    _Parcel.writeTypedObject(parcelObtain, config, 0);
                    parcelObtain.writeStrongInterface(callback);
                    this.mRemote.transact(257, parcelObtain, parcelObtain2, 0);
                    parcelObtain2.readException();
                } finally {
                    parcelObtain2.recycle();
                    parcelObtain.recycle();
                }
            }

            @Override // io.rong.imlib.IHandler
            public void quitGroup(String groupId, QuitGroupConfig config, IOperationCallback callback) throws RemoteException {
                Parcel parcelObtain = Parcel.obtain();
                Parcel parcelObtain2 = Parcel.obtain();
                try {
                    parcelObtain.writeInterfaceToken(IHandler.DESCRIPTOR);
                    parcelObtain.writeString(groupId);
                    _Parcel.writeTypedObject(parcelObtain, config, 0);
                    parcelObtain.writeStrongInterface(callback);
                    this.mRemote.transact(Stub.TRANSACTION_quitGroup, parcelObtain, parcelObtain2, 0);
                    parcelObtain2.readException();
                } finally {
                    parcelObtain2.recycle();
                    parcelObtain.recycle();
                }
            }

            @Override // io.rong.imlib.IHandler
            public void dismissGroup(String groupId, IOperationCallback callback) throws RemoteException {
                Parcel parcelObtain = Parcel.obtain();
                Parcel parcelObtain2 = Parcel.obtain();
                try {
                    parcelObtain.writeInterfaceToken(IHandler.DESCRIPTOR);
                    parcelObtain.writeString(groupId);
                    parcelObtain.writeStrongInterface(callback);
                    this.mRemote.transact(Stub.TRANSACTION_dismissGroup, parcelObtain, parcelObtain2, 0);
                    parcelObtain2.readException();
                } finally {
                    parcelObtain2.recycle();
                    parcelObtain.recycle();
                }
            }

            @Override // io.rong.imlib.IHandler
            public void transferGroupOwner(String groupId, String newOwnerId, boolean quitGroup, QuitGroupConfig config, IOperationCallback callback) throws RemoteException {
                Parcel parcelObtain = Parcel.obtain();
                Parcel parcelObtain2 = Parcel.obtain();
                try {
                    parcelObtain.writeInterfaceToken(IHandler.DESCRIPTOR);
                    parcelObtain.writeString(groupId);
                    parcelObtain.writeString(newOwnerId);
                    parcelObtain.writeInt(quitGroup ? 1 : 0);
                    _Parcel.writeTypedObject(parcelObtain, config, 0);
                    parcelObtain.writeStrongInterface(callback);
                    this.mRemote.transact(Stub.TRANSACTION_transferGroupOwner, parcelObtain, parcelObtain2, 0);
                    parcelObtain2.readException();
                } finally {
                    parcelObtain2.recycle();
                    parcelObtain.recycle();
                }
            }

            @Override // io.rong.imlib.IHandler
            public void updateGroupManagers(String groupId, List<String> managerUserIds, boolean isRemoveManager, IOperationCallback callback) throws RemoteException {
                Parcel parcelObtain = Parcel.obtain();
                Parcel parcelObtain2 = Parcel.obtain();
                try {
                    parcelObtain.writeInterfaceToken(IHandler.DESCRIPTOR);
                    parcelObtain.writeString(groupId);
                    parcelObtain.writeStringList(managerUserIds);
                    parcelObtain.writeInt(isRemoveManager ? 1 : 0);
                    parcelObtain.writeStrongInterface(callback);
                    this.mRemote.transact(Stub.TRANSACTION_updateGroupManagers, parcelObtain, parcelObtain2, 0);
                    parcelObtain2.readException();
                } finally {
                    parcelObtain2.recycle();
                    parcelObtain.recycle();
                }
            }

            @Override // io.rong.imlib.IHandler
            public void getGroupMembersByRole(String groupId, int role, PagingQueryOption option, IPageResultCallback callback) throws RemoteException {
                Parcel parcelObtain = Parcel.obtain();
                Parcel parcelObtain2 = Parcel.obtain();
                try {
                    parcelObtain.writeInterfaceToken(IHandler.DESCRIPTOR);
                    parcelObtain.writeString(groupId);
                    parcelObtain.writeInt(role);
                    _Parcel.writeTypedObject(parcelObtain, option, 0);
                    parcelObtain.writeStrongInterface(callback);
                    this.mRemote.transact(Stub.TRANSACTION_getGroupMembersByRole, parcelObtain, parcelObtain2, 0);
                    parcelObtain2.readException();
                } finally {
                    parcelObtain2.recycle();
                    parcelObtain.recycle();
                }
            }

            @Override // io.rong.imlib.IHandler
            public void getGroupMembers(String groupId, List<String> userIds, IProgressResultCallback callback) throws RemoteException {
                Parcel parcelObtain = Parcel.obtain();
                Parcel parcelObtain2 = Parcel.obtain();
                try {
                    parcelObtain.writeInterfaceToken(IHandler.DESCRIPTOR);
                    parcelObtain.writeString(groupId);
                    parcelObtain.writeStringList(userIds);
                    parcelObtain.writeStrongInterface(callback);
                    this.mRemote.transact(Stub.TRANSACTION_getGroupMembers, parcelObtain, parcelObtain2, 0);
                    parcelObtain2.readException();
                } finally {
                    parcelObtain2.recycle();
                    parcelObtain.recycle();
                }
            }

            @Override // io.rong.imlib.IHandler
            public void setGroupMemberInfo(String groupId, String userId, String nickname, String extra, IExamineCallback callback) throws RemoteException {
                Parcel parcelObtain = Parcel.obtain();
                Parcel parcelObtain2 = Parcel.obtain();
                try {
                    parcelObtain.writeInterfaceToken(IHandler.DESCRIPTOR);
                    parcelObtain.writeString(groupId);
                    parcelObtain.writeString(userId);
                    parcelObtain.writeString(nickname);
                    parcelObtain.writeString(extra);
                    parcelObtain.writeStrongInterface(callback);
                    this.mRemote.transact(Stub.TRANSACTION_setGroupMemberInfo, parcelObtain, parcelObtain2, 0);
                    parcelObtain2.readException();
                } finally {
                    parcelObtain2.recycle();
                    parcelObtain.recycle();
                }
            }

            @Override // io.rong.imlib.IHandler
            public void searchGroupMembers(String groupId, String nickname, PagingQueryOption option, IPageResultCallback callback) throws RemoteException {
                Parcel parcelObtain = Parcel.obtain();
                Parcel parcelObtain2 = Parcel.obtain();
                try {
                    parcelObtain.writeInterfaceToken(IHandler.DESCRIPTOR);
                    parcelObtain.writeString(groupId);
                    parcelObtain.writeString(nickname);
                    _Parcel.writeTypedObject(parcelObtain, option, 0);
                    parcelObtain.writeStrongInterface(callback);
                    this.mRemote.transact(Stub.TRANSACTION_searchGroupMembers, parcelObtain, parcelObtain2, 0);
                    parcelObtain2.readException();
                } finally {
                    parcelObtain2.recycle();
                    parcelObtain.recycle();
                }
            }

            @Override // io.rong.imlib.IHandler
            public void joinGroup(String groupId, IOperationCallbackEx callback) throws RemoteException {
                Parcel parcelObtain = Parcel.obtain();
                Parcel parcelObtain2 = Parcel.obtain();
                try {
                    parcelObtain.writeInterfaceToken(IHandler.DESCRIPTOR);
                    parcelObtain.writeString(groupId);
                    parcelObtain.writeStrongInterface(callback);
                    this.mRemote.transact(Stub.TRANSACTION_joinGroup, parcelObtain, parcelObtain2, 0);
                    parcelObtain2.readException();
                } finally {
                    parcelObtain2.recycle();
                    parcelObtain.recycle();
                }
            }

            @Override // io.rong.imlib.IHandler
            public void inviteUsersToGroup(String groupId, List<String> userIds, IOperationCallbackEx callback) throws RemoteException {
                Parcel parcelObtain = Parcel.obtain();
                Parcel parcelObtain2 = Parcel.obtain();
                try {
                    parcelObtain.writeInterfaceToken(IHandler.DESCRIPTOR);
                    parcelObtain.writeString(groupId);
                    parcelObtain.writeStringList(userIds);
                    parcelObtain.writeStrongInterface(callback);
                    this.mRemote.transact(Stub.TRANSACTION_inviteUsersToGroup, parcelObtain, parcelObtain2, 0);
                    parcelObtain2.readException();
                } finally {
                    parcelObtain2.recycle();
                    parcelObtain.recycle();
                }
            }

            @Override // io.rong.imlib.IHandler
            public void handleGroupInvite(String groupId, String inviterUserId, String joinId, String reason, boolean isAgree, boolean isAdmin, IOperationCallbackEx callback) throws RemoteException {
                Parcel parcelObtain = Parcel.obtain();
                Parcel parcelObtain2 = Parcel.obtain();
                try {
                    parcelObtain.writeInterfaceToken(IHandler.DESCRIPTOR);
                    parcelObtain.writeString(groupId);
                    parcelObtain.writeString(inviterUserId);
                    parcelObtain.writeString(joinId);
                    parcelObtain.writeString(reason);
                    int i = 1;
                    parcelObtain.writeInt(isAgree ? 1 : 0);
                    if (!isAdmin) {
                        i = 0;
                    }
                    parcelObtain.writeInt(i);
                    parcelObtain.writeStrongInterface(callback);
                    this.mRemote.transact(Stub.TRANSACTION_handleGroupInvite, parcelObtain, parcelObtain2, 0);
                    parcelObtain2.readException();
                } finally {
                    parcelObtain2.recycle();
                    parcelObtain.recycle();
                }
            }

            @Override // io.rong.imlib.IHandler
            public void getGroupApplications(int[] directionArray, int[] statusArray, PagingQueryOption option, IPageResultCallback callback) throws RemoteException {
                Parcel parcelObtain = Parcel.obtain();
                Parcel parcelObtain2 = Parcel.obtain();
                try {
                    parcelObtain.writeInterfaceToken(IHandler.DESCRIPTOR);
                    parcelObtain.writeIntArray(directionArray);
                    parcelObtain.writeIntArray(statusArray);
                    _Parcel.writeTypedObject(parcelObtain, option, 0);
                    parcelObtain.writeStrongInterface(callback);
                    this.mRemote.transact(Stub.TRANSACTION_getGroupApplications, parcelObtain, parcelObtain2, 0);
                    parcelObtain2.readException();
                } finally {
                    parcelObtain2.recycle();
                    parcelObtain.recycle();
                }
            }

            @Override // io.rong.imlib.IHandler
            public void getJoinedGroupsByRole(int role, PagingQueryOption option, IPageResultCallback callback) throws RemoteException {
                Parcel parcelObtain = Parcel.obtain();
                Parcel parcelObtain2 = Parcel.obtain();
                try {
                    parcelObtain.writeInterfaceToken(IHandler.DESCRIPTOR);
                    parcelObtain.writeInt(role);
                    _Parcel.writeTypedObject(parcelObtain, option, 0);
                    parcelObtain.writeStrongInterface(callback);
                    this.mRemote.transact(270, parcelObtain, parcelObtain2, 0);
                    parcelObtain2.readException();
                } finally {
                    parcelObtain2.recycle();
                    parcelObtain.recycle();
                }
            }

            @Override // io.rong.imlib.IHandler
            public void searchJoinedGroups(String groupName, PagingQueryOption option, IPageResultCallback callback) throws RemoteException {
                Parcel parcelObtain = Parcel.obtain();
                Parcel parcelObtain2 = Parcel.obtain();
                try {
                    parcelObtain.writeInterfaceToken(IHandler.DESCRIPTOR);
                    parcelObtain.writeString(groupName);
                    _Parcel.writeTypedObject(parcelObtain, option, 0);
                    parcelObtain.writeStrongInterface(callback);
                    this.mRemote.transact(Stub.TRANSACTION_searchJoinedGroups, parcelObtain, parcelObtain2, 0);
                    parcelObtain2.readException();
                } finally {
                    parcelObtain2.recycle();
                    parcelObtain.recycle();
                }
            }

            @Override // io.rong.imlib.IHandler
            public void getJoinedGroups(List<String> groupIds, IProgressResultCallback callback) throws RemoteException {
                Parcel parcelObtain = Parcel.obtain();
                Parcel parcelObtain2 = Parcel.obtain();
                try {
                    parcelObtain.writeInterfaceToken(IHandler.DESCRIPTOR);
                    parcelObtain.writeStringList(groupIds);
                    parcelObtain.writeStrongInterface(callback);
                    this.mRemote.transact(Stub.TRANSACTION_getJoinedGroups, parcelObtain, parcelObtain2, 0);
                    parcelObtain2.readException();
                } finally {
                    parcelObtain2.recycle();
                    parcelObtain.recycle();
                }
            }

            @Override // io.rong.imlib.IHandler
            public void setGroupRemark(String groupId, String remark, IOperationCallback callback) throws RemoteException {
                Parcel parcelObtain = Parcel.obtain();
                Parcel parcelObtain2 = Parcel.obtain();
                try {
                    parcelObtain.writeInterfaceToken(IHandler.DESCRIPTOR);
                    parcelObtain.writeString(groupId);
                    parcelObtain.writeString(remark);
                    parcelObtain.writeStrongInterface(callback);
                    this.mRemote.transact(Stub.TRANSACTION_setGroupRemark, parcelObtain, parcelObtain2, 0);
                    parcelObtain2.readException();
                } finally {
                    parcelObtain2.recycle();
                    parcelObtain.recycle();
                }
            }

            @Override // io.rong.imlib.IHandler
            public void updateGroupFollows(String groupId, List<String> userIds, boolean isSetFollows, IOperationCallback callback) throws RemoteException {
                Parcel parcelObtain = Parcel.obtain();
                Parcel parcelObtain2 = Parcel.obtain();
                try {
                    parcelObtain.writeInterfaceToken(IHandler.DESCRIPTOR);
                    parcelObtain.writeString(groupId);
                    parcelObtain.writeStringList(userIds);
                    parcelObtain.writeInt(isSetFollows ? 1 : 0);
                    parcelObtain.writeStrongInterface(callback);
                    this.mRemote.transact(Stub.TRANSACTION_updateGroupFollows, parcelObtain, parcelObtain2, 0);
                    parcelObtain2.readException();
                } finally {
                    parcelObtain2.recycle();
                    parcelObtain.recycle();
                }
            }

            @Override // io.rong.imlib.IHandler
            public void getGroupFollows(String groupId, IProgressResultCallback callback) throws RemoteException {
                Parcel parcelObtain = Parcel.obtain();
                Parcel parcelObtain2 = Parcel.obtain();
                try {
                    parcelObtain.writeInterfaceToken(IHandler.DESCRIPTOR);
                    parcelObtain.writeString(groupId);
                    parcelObtain.writeStrongInterface(callback);
                    this.mRemote.transact(Stub.TRANSACTION_getGroupFollows, parcelObtain, parcelObtain2, 0);
                    parcelObtain2.readException();
                } finally {
                    parcelObtain2.recycle();
                    parcelObtain.recycle();
                }
            }

            @Override // io.rong.imlib.IHandler
            public void setFriendEventListener(IFriendEventListener listener) throws RemoteException {
                Parcel parcelObtain = Parcel.obtain();
                Parcel parcelObtain2 = Parcel.obtain();
                try {
                    parcelObtain.writeInterfaceToken(IHandler.DESCRIPTOR);
                    parcelObtain.writeStrongInterface(listener);
                    this.mRemote.transact(Stub.TRANSACTION_setFriendEventListener, parcelObtain, parcelObtain2, 0);
                    parcelObtain2.readException();
                } finally {
                    parcelObtain2.recycle();
                    parcelObtain.recycle();
                }
            }

            @Override // io.rong.imlib.IHandler
            public void addFriend(String userId, int type, String extra, IOperationCallbackEx callback) throws RemoteException {
                Parcel parcelObtain = Parcel.obtain();
                Parcel parcelObtain2 = Parcel.obtain();
                try {
                    parcelObtain.writeInterfaceToken(IHandler.DESCRIPTOR);
                    parcelObtain.writeString(userId);
                    parcelObtain.writeInt(type);
                    parcelObtain.writeString(extra);
                    parcelObtain.writeStrongInterface(callback);
                    this.mRemote.transact(Stub.TRANSACTION_addFriend, parcelObtain, parcelObtain2, 0);
                    parcelObtain2.readException();
                } finally {
                    parcelObtain2.recycle();
                    parcelObtain.recycle();
                }
            }

            @Override // io.rong.imlib.IHandler
            public void deleteFriends(List<String> userIds, int type, IOperationCallback callback) throws RemoteException {
                Parcel parcelObtain = Parcel.obtain();
                Parcel parcelObtain2 = Parcel.obtain();
                try {
                    parcelObtain.writeInterfaceToken(IHandler.DESCRIPTOR);
                    parcelObtain.writeStringList(userIds);
                    parcelObtain.writeInt(type);
                    parcelObtain.writeStrongInterface(callback);
                    this.mRemote.transact(Stub.TRANSACTION_deleteFriends, parcelObtain, parcelObtain2, 0);
                    parcelObtain2.readException();
                } finally {
                    parcelObtain2.recycle();
                    parcelObtain.recycle();
                }
            }

            @Override // io.rong.imlib.IHandler
            public void handleFriendApplication(String userId, String reason, boolean isAccept, IOperationCallback callback) throws RemoteException {
                Parcel parcelObtain = Parcel.obtain();
                Parcel parcelObtain2 = Parcel.obtain();
                try {
                    parcelObtain.writeInterfaceToken(IHandler.DESCRIPTOR);
                    parcelObtain.writeString(userId);
                    parcelObtain.writeString(reason);
                    parcelObtain.writeInt(isAccept ? 1 : 0);
                    parcelObtain.writeStrongInterface(callback);
                    this.mRemote.transact(Stub.TRANSACTION_handleFriendApplication, parcelObtain, parcelObtain2, 0);
                    parcelObtain2.readException();
                } finally {
                    parcelObtain2.recycle();
                    parcelObtain.recycle();
                }
            }

            @Override // io.rong.imlib.IHandler
            public void setFriendInfo(String userId, String remark, Map extFields, IExamineCallback callback) throws RemoteException {
                Parcel parcelObtain = Parcel.obtain();
                Parcel parcelObtain2 = Parcel.obtain();
                try {
                    parcelObtain.writeInterfaceToken(IHandler.DESCRIPTOR);
                    parcelObtain.writeString(userId);
                    parcelObtain.writeString(remark);
                    parcelObtain.writeMap(extFields);
                    parcelObtain.writeStrongInterface(callback);
                    this.mRemote.transact(Stub.TRANSACTION_setFriendInfo, parcelObtain, parcelObtain2, 0);
                    parcelObtain2.readException();
                } finally {
                    parcelObtain2.recycle();
                    parcelObtain.recycle();
                }
            }

            @Override // io.rong.imlib.IHandler
            public void checkFriends(List<String> userIds, int type, IProgressResultCallback callback) throws RemoteException {
                Parcel parcelObtain = Parcel.obtain();
                Parcel parcelObtain2 = Parcel.obtain();
                try {
                    parcelObtain.writeInterfaceToken(IHandler.DESCRIPTOR);
                    parcelObtain.writeStringList(userIds);
                    parcelObtain.writeInt(type);
                    parcelObtain.writeStrongInterface(callback);
                    this.mRemote.transact(Stub.TRANSACTION_checkFriends, parcelObtain, parcelObtain2, 0);
                    parcelObtain2.readException();
                } finally {
                    parcelObtain2.recycle();
                    parcelObtain.recycle();
                }
            }

            @Override // io.rong.imlib.IHandler
            public void getFriends(int type, IProgressResultCallback callback) throws RemoteException {
                Parcel parcelObtain = Parcel.obtain();
                Parcel parcelObtain2 = Parcel.obtain();
                try {
                    parcelObtain.writeInterfaceToken(IHandler.DESCRIPTOR);
                    parcelObtain.writeInt(type);
                    parcelObtain.writeStrongInterface(callback);
                    this.mRemote.transact(Stub.TRANSACTION_getFriends, parcelObtain, parcelObtain2, 0);
                    parcelObtain2.readException();
                } finally {
                    parcelObtain2.recycle();
                    parcelObtain.recycle();
                }
            }

            @Override // io.rong.imlib.IHandler
            public void getFriendApplications(int[] types, int[] status, PagingQueryOption option, IPageResultCallback callback) throws RemoteException {
                Parcel parcelObtain = Parcel.obtain();
                Parcel parcelObtain2 = Parcel.obtain();
                try {
                    parcelObtain.writeInterfaceToken(IHandler.DESCRIPTOR);
                    parcelObtain.writeIntArray(types);
                    parcelObtain.writeIntArray(status);
                    _Parcel.writeTypedObject(parcelObtain, option, 0);
                    parcelObtain.writeStrongInterface(callback);
                    this.mRemote.transact(Stub.TRANSACTION_getFriendApplications, parcelObtain, parcelObtain2, 0);
                    parcelObtain2.readException();
                } finally {
                    parcelObtain2.recycle();
                    parcelObtain.recycle();
                }
            }

            @Override // io.rong.imlib.IHandler
            public void deleteFriendApplication(String userId, int type, IOperationCallback callback) throws RemoteException {
                Parcel parcelObtain = Parcel.obtain();
                Parcel parcelObtain2 = Parcel.obtain();
                try {
                    parcelObtain.writeInterfaceToken(IHandler.DESCRIPTOR);
                    parcelObtain.writeString(userId);
                    parcelObtain.writeInt(type);
                    parcelObtain.writeStrongInterface(callback);
                    this.mRemote.transact(Stub.TRANSACTION_deleteFriendApplication, parcelObtain, parcelObtain2, 0);
                    parcelObtain2.readException();
                } finally {
                    parcelObtain2.recycle();
                    parcelObtain.recycle();
                }
            }

            @Override // io.rong.imlib.IHandler
            public void getFriendsInfo(List<String> userIds, IProgressResultCallback callback) throws RemoteException {
                Parcel parcelObtain = Parcel.obtain();
                Parcel parcelObtain2 = Parcel.obtain();
                try {
                    parcelObtain.writeInterfaceToken(IHandler.DESCRIPTOR);
                    parcelObtain.writeStringList(userIds);
                    parcelObtain.writeStrongInterface(callback);
                    this.mRemote.transact(Stub.TRANSACTION_getFriendsInfo, parcelObtain, parcelObtain2, 0);
                    parcelObtain2.readException();
                } finally {
                    parcelObtain2.recycle();
                    parcelObtain.recycle();
                }
            }

            @Override // io.rong.imlib.IHandler
            public void searchFriendsInfo(String name, IProgressResultCallback callback) throws RemoteException {
                Parcel parcelObtain = Parcel.obtain();
                Parcel parcelObtain2 = Parcel.obtain();
                try {
                    parcelObtain.writeInterfaceToken(IHandler.DESCRIPTOR);
                    parcelObtain.writeString(name);
                    parcelObtain.writeStrongInterface(callback);
                    this.mRemote.transact(Stub.TRANSACTION_searchFriendsInfo, parcelObtain, parcelObtain2, 0);
                    parcelObtain2.readException();
                } finally {
                    parcelObtain2.recycle();
                    parcelObtain.recycle();
                }
            }

            @Override // io.rong.imlib.IHandler
            public void setFriendAddPermission(int permission, IOperationCallback callback) throws RemoteException {
                Parcel parcelObtain = Parcel.obtain();
                Parcel parcelObtain2 = Parcel.obtain();
                try {
                    parcelObtain.writeInterfaceToken(IHandler.DESCRIPTOR);
                    parcelObtain.writeInt(permission);
                    parcelObtain.writeStrongInterface(callback);
                    this.mRemote.transact(Stub.TRANSACTION_setFriendAddPermission, parcelObtain, parcelObtain2, 0);
                    parcelObtain2.readException();
                } finally {
                    parcelObtain2.recycle();
                    parcelObtain.recycle();
                }
            }

            @Override // io.rong.imlib.IHandler
            public void getFriendAddPermission(IIntegerCallback callback) throws RemoteException {
                Parcel parcelObtain = Parcel.obtain();
                Parcel parcelObtain2 = Parcel.obtain();
                try {
                    parcelObtain.writeInterfaceToken(IHandler.DESCRIPTOR);
                    parcelObtain.writeStrongInterface(callback);
                    this.mRemote.transact(Stub.TRANSACTION_getFriendAddPermission, parcelObtain, parcelObtain2, 0);
                    parcelObtain2.readException();
                } finally {
                    parcelObtain2.recycle();
                    parcelObtain.recycle();
                }
            }

            @Override // io.rong.imlib.IHandler
            public void getAllRobots(IProgressResultCallback callback) throws RemoteException {
                Parcel parcelObtain = Parcel.obtain();
                Parcel parcelObtain2 = Parcel.obtain();
                try {
                    parcelObtain.writeInterfaceToken(IHandler.DESCRIPTOR);
                    parcelObtain.writeStrongInterface(callback);
                    this.mRemote.transact(Stub.TRANSACTION_getAllRobots, parcelObtain, parcelObtain2, 0);
                    parcelObtain2.readException();
                } finally {
                    parcelObtain2.recycle();
                    parcelObtain.recycle();
                }
            }

            @Override // io.rong.imlib.IHandler
            public void getRobotById(String robotId, IResultCallback callback) throws RemoteException {
                Parcel parcelObtain = Parcel.obtain();
                Parcel parcelObtain2 = Parcel.obtain();
                try {
                    parcelObtain.writeInterfaceToken(IHandler.DESCRIPTOR);
                    parcelObtain.writeString(robotId);
                    parcelObtain.writeStrongInterface(callback);
                    this.mRemote.transact(Stub.TRANSACTION_getRobotById, parcelObtain, parcelObtain2, 0);
                    parcelObtain2.readException();
                } finally {
                    parcelObtain2.recycle();
                    parcelObtain.recycle();
                }
            }

            @Override // io.rong.imlib.IHandler
            public void getGroupMembersByRoleNew(String groupId, int role, GetGroupMembersOption option, IPageResultCallback callback) throws RemoteException {
                Parcel parcelObtain = Parcel.obtain();
                Parcel parcelObtain2 = Parcel.obtain();
                try {
                    parcelObtain.writeInterfaceToken(IHandler.DESCRIPTOR);
                    parcelObtain.writeString(groupId);
                    parcelObtain.writeInt(role);
                    _Parcel.writeTypedObject(parcelObtain, option, 0);
                    parcelObtain.writeStrongInterface(callback);
                    this.mRemote.transact(Stub.TRANSACTION_getGroupMembersByRoleNew, parcelObtain, parcelObtain2, 0);
                    parcelObtain2.readException();
                } finally {
                    parcelObtain2.recycle();
                    parcelObtain.recycle();
                }
            }

            @Override // io.rong.imlib.IHandler
            public void getConversationsIncludingRobots(ConversationsContainingRobotsOption option, IProgressResultCallback callback) throws RemoteException {
                Parcel parcelObtain = Parcel.obtain();
                Parcel parcelObtain2 = Parcel.obtain();
                try {
                    parcelObtain.writeInterfaceToken(IHandler.DESCRIPTOR);
                    _Parcel.writeTypedObject(parcelObtain, option, 0);
                    parcelObtain.writeStrongInterface(callback);
                    this.mRemote.transact(Stub.TRANSACTION_getConversationsIncludingRobots, parcelObtain, parcelObtain2, 0);
                    parcelObtain2.readException();
                } finally {
                    parcelObtain2.recycle();
                    parcelObtain.recycle();
                }
            }

            @Override // io.rong.imlib.IHandler
            public void setRobotEventListener(IRobotEventListener listener) throws RemoteException {
                Parcel parcelObtain = Parcel.obtain();
                Parcel parcelObtain2 = Parcel.obtain();
                try {
                    parcelObtain.writeInterfaceToken(IHandler.DESCRIPTOR);
                    parcelObtain.writeStrongInterface(listener);
                    this.mRemote.transact(Stub.TRANSACTION_setRobotEventListener, parcelObtain, parcelObtain2, 0);
                    parcelObtain2.readException();
                } finally {
                    parcelObtain2.recycle();
                    parcelObtain.recycle();
                }
            }

            @Override // io.rong.imlib.IHandler
            public int SetDataBaseLogConfig(int time) throws RemoteException {
                Parcel parcelObtain = Parcel.obtain();
                Parcel parcelObtain2 = Parcel.obtain();
                try {
                    parcelObtain.writeInterfaceToken(IHandler.DESCRIPTOR);
                    parcelObtain.writeInt(time);
                    this.mRemote.transact(Stub.TRANSACTION_SetDataBaseLogConfig, parcelObtain, parcelObtain2, 0);
                    parcelObtain2.readException();
                    return parcelObtain2.readInt();
                } finally {
                    parcelObtain2.recycle();
                    parcelObtain.recycle();
                }
            }

            @Override // io.rong.imlib.IHandler
            public void addDatabaseStatusListener(IOnDatabaseStatusListener listener) throws RemoteException {
                Parcel parcelObtain = Parcel.obtain();
                Parcel parcelObtain2 = Parcel.obtain();
                try {
                    parcelObtain.writeInterfaceToken(IHandler.DESCRIPTOR);
                    parcelObtain.writeStrongInterface(listener);
                    this.mRemote.transact(Stub.TRANSACTION_addDatabaseStatusListener, parcelObtain, parcelObtain2, 0);
                    parcelObtain2.readException();
                } finally {
                    parcelObtain2.recycle();
                    parcelObtain.recycle();
                }
            }

            @Override // io.rong.imlib.IHandler
            public void removeDatabaseStatusListener(IOnDatabaseStatusListener listener) throws RemoteException {
                Parcel parcelObtain = Parcel.obtain();
                Parcel parcelObtain2 = Parcel.obtain();
                try {
                    parcelObtain.writeInterfaceToken(IHandler.DESCRIPTOR);
                    parcelObtain.writeStrongInterface(listener);
                    this.mRemote.transact(Stub.TRANSACTION_removeDatabaseStatusListener, parcelObtain, parcelObtain2, 0);
                    parcelObtain2.readException();
                } finally {
                    parcelObtain2.recycle();
                    parcelObtain.recycle();
                }
            }

            @Override // io.rong.imlib.IHandler
            public void removeRemoteConversations(List<ConversationIdentifier> conversationIdentifierList, IOperationCallback callback) throws RemoteException {
                Parcel parcelObtain = Parcel.obtain();
                Parcel parcelObtain2 = Parcel.obtain();
                try {
                    parcelObtain.writeInterfaceToken(IHandler.DESCRIPTOR);
                    _Parcel.writeTypedList(parcelObtain, conversationIdentifierList, 0);
                    parcelObtain.writeStrongInterface(callback);
                    this.mRemote.transact(Stub.TRANSACTION_removeRemoteConversations, parcelObtain, parcelObtain2, 0);
                    parcelObtain2.readException();
                } finally {
                    parcelObtain2.recycle();
                    parcelObtain.recycle();
                }
            }

            @Override // io.rong.imlib.IHandler
            public void setReadTimestamp(String targetId, String channelId, int categoryId, long timestamp, IOperationCallback callback) throws RemoteException {
                Parcel parcelObtain = Parcel.obtain();
                Parcel parcelObtain2 = Parcel.obtain();
                try {
                    parcelObtain.writeInterfaceToken(IHandler.DESCRIPTOR);
                    parcelObtain.writeString(targetId);
                    parcelObtain.writeString(channelId);
                    parcelObtain.writeInt(categoryId);
                    parcelObtain.writeLong(timestamp);
                    parcelObtain.writeStrongInterface(callback);
                    this.mRemote.transact(Stub.TRANSACTION_setReadTimestamp, parcelObtain, parcelObtain2, 0);
                    parcelObtain2.readException();
                } finally {
                    parcelObtain2.recycle();
                    parcelObtain.recycle();
                }
            }

            @Override // io.rong.imlib.IHandler
            public void requestStreamMessageContent(StreamMessageRequestParams params, IOperationCallback callback) throws RemoteException {
                Parcel parcelObtain = Parcel.obtain();
                Parcel parcelObtain2 = Parcel.obtain();
                try {
                    parcelObtain.writeInterfaceToken(IHandler.DESCRIPTOR);
                    _Parcel.writeTypedObject(parcelObtain, params, 0);
                    parcelObtain.writeStrongInterface(callback);
                    this.mRemote.transact(Stub.TRANSACTION_requestStreamMessageContent, parcelObtain, parcelObtain2, 0);
                    parcelObtain2.readException();
                } finally {
                    parcelObtain2.recycle();
                    parcelObtain.recycle();
                }
            }

            @Override // io.rong.imlib.IHandler
            public void setStreamMessageRequestEventListener(IStreamMessageRequestEventListener listener) throws RemoteException {
                Parcel parcelObtain = Parcel.obtain();
                Parcel parcelObtain2 = Parcel.obtain();
                try {
                    parcelObtain.writeInterfaceToken(IHandler.DESCRIPTOR);
                    parcelObtain.writeStrongInterface(listener);
                    this.mRemote.transact(300, parcelObtain, parcelObtain2, 0);
                    parcelObtain2.readException();
                } finally {
                    parcelObtain2.recycle();
                    parcelObtain.recycle();
                }
            }

            @Override // io.rong.imlib.IHandler
            public void getRemoteConversations(IOperationCallback callback) throws RemoteException {
                Parcel parcelObtain = Parcel.obtain();
                Parcel parcelObtain2 = Parcel.obtain();
                try {
                    parcelObtain.writeInterfaceToken(IHandler.DESCRIPTOR);
                    parcelObtain.writeStrongInterface(callback);
                    this.mRemote.transact(301, parcelObtain, parcelObtain2, 0);
                    parcelObtain2.readException();
                } finally {
                    parcelObtain2.recycle();
                    parcelObtain.recycle();
                }
            }

            @Override // io.rong.imlib.IHandler
            public void removeRemoteConversation(ConversationIdentifier conversationIdentifier, IOperationCallback callback) throws RemoteException {
                Parcel parcelObtain = Parcel.obtain();
                Parcel parcelObtain2 = Parcel.obtain();
                try {
                    parcelObtain.writeInterfaceToken(IHandler.DESCRIPTOR);
                    _Parcel.writeTypedObject(parcelObtain, conversationIdentifier, 0);
                    parcelObtain.writeStrongInterface(callback);
                    this.mRemote.transact(302, parcelObtain, parcelObtain2, 0);
                    parcelObtain2.readException();
                } finally {
                    parcelObtain2.recycle();
                    parcelObtain.recycle();
                }
            }

            @Override // io.rong.imlib.IHandler
            public void sendReadReceiptResponseV5(ConversationIdentifier identifier, List<String> messageUIds, IOperationCallback callback) throws RemoteException {
                Parcel parcelObtain = Parcel.obtain();
                Parcel parcelObtain2 = Parcel.obtain();
                try {
                    parcelObtain.writeInterfaceToken(IHandler.DESCRIPTOR);
                    _Parcel.writeTypedObject(parcelObtain, identifier, 0);
                    parcelObtain.writeStringList(messageUIds);
                    parcelObtain.writeStrongInterface(callback);
                    this.mRemote.transact(303, parcelObtain, parcelObtain2, 0);
                    parcelObtain2.readException();
                } finally {
                    parcelObtain2.recycle();
                    parcelObtain.recycle();
                }
            }

            @Override // io.rong.imlib.IHandler
            public void getMessageReadReceiptInfoV5(ConversationIdentifier identifier, List<String> messageUIds, IProgressResultCallback callback) throws RemoteException {
                Parcel parcelObtain = Parcel.obtain();
                Parcel parcelObtain2 = Parcel.obtain();
                try {
                    parcelObtain.writeInterfaceToken(IHandler.DESCRIPTOR);
                    _Parcel.writeTypedObject(parcelObtain, identifier, 0);
                    parcelObtain.writeStringList(messageUIds);
                    parcelObtain.writeStrongInterface(callback);
                    this.mRemote.transact(304, parcelObtain, parcelObtain2, 0);
                    parcelObtain2.readException();
                } finally {
                    parcelObtain2.recycle();
                    parcelObtain.recycle();
                }
            }

            @Override // io.rong.imlib.IHandler
            public void getMessageReadReceiptInfoV5ByIdentifier(List<MessageIdentifier> identifiers, IProgressResultCallback callback) throws RemoteException {
                Parcel parcelObtain = Parcel.obtain();
                Parcel parcelObtain2 = Parcel.obtain();
                try {
                    parcelObtain.writeInterfaceToken(IHandler.DESCRIPTOR);
                    _Parcel.writeTypedList(parcelObtain, identifiers, 0);
                    parcelObtain.writeStrongInterface(callback);
                    this.mRemote.transact(305, parcelObtain, parcelObtain2, 0);
                    parcelObtain2.readException();
                } finally {
                    parcelObtain2.recycle();
                    parcelObtain.recycle();
                }
            }

            @Override // io.rong.imlib.IHandler
            public void getMessagesReadReceiptUsersByPageV5(ConversationIdentifier identifier, String messageUId, ReadReceiptUsersOption option, IResultCallback callback) throws RemoteException {
                Parcel parcelObtain = Parcel.obtain();
                Parcel parcelObtain2 = Parcel.obtain();
                try {
                    parcelObtain.writeInterfaceToken(IHandler.DESCRIPTOR);
                    _Parcel.writeTypedObject(parcelObtain, identifier, 0);
                    parcelObtain.writeString(messageUId);
                    _Parcel.writeTypedObject(parcelObtain, option, 0);
                    parcelObtain.writeStrongInterface(callback);
                    this.mRemote.transact(306, parcelObtain, parcelObtain2, 0);
                    parcelObtain2.readException();
                } finally {
                    parcelObtain2.recycle();
                    parcelObtain.recycle();
                }
            }

            @Override // io.rong.imlib.IHandler
            public void getMessagesReadReceiptByUsersV5(ConversationIdentifier identifier, String messageUId, List<String> userIds, IResultCallback callback) throws RemoteException {
                Parcel parcelObtain = Parcel.obtain();
                Parcel parcelObtain2 = Parcel.obtain();
                try {
                    parcelObtain.writeInterfaceToken(IHandler.DESCRIPTOR);
                    _Parcel.writeTypedObject(parcelObtain, identifier, 0);
                    parcelObtain.writeString(messageUId);
                    parcelObtain.writeStringList(userIds);
                    parcelObtain.writeStrongInterface(callback);
                    this.mRemote.transact(307, parcelObtain, parcelObtain2, 0);
                    parcelObtain2.readException();
                } finally {
                    parcelObtain2.recycle();
                    parcelObtain.recycle();
                }
            }

            @Override // io.rong.imlib.IHandler
            public void MessageReadReceiptV5Listener(IMessageReadReceiptV5Listener listener) throws RemoteException {
                Parcel parcelObtain = Parcel.obtain();
                Parcel parcelObtain2 = Parcel.obtain();
                try {
                    parcelObtain.writeInterfaceToken(IHandler.DESCRIPTOR);
                    parcelObtain.writeStrongInterface(listener);
                    this.mRemote.transact(308, parcelObtain, parcelObtain2, 0);
                    parcelObtain2.readException();
                } finally {
                    parcelObtain2.recycle();
                    parcelObtain.recycle();
                }
            }

            @Override // io.rong.imlib.IHandler
            public void setSpeechToTextListener(ISpeechToTextListener listener) throws RemoteException {
                Parcel parcelObtain = Parcel.obtain();
                Parcel parcelObtain2 = Parcel.obtain();
                try {
                    parcelObtain.writeInterfaceToken(IHandler.DESCRIPTOR);
                    parcelObtain.writeStrongInterface(listener);
                    this.mRemote.transact(309, parcelObtain, parcelObtain2, 0);
                    parcelObtain2.readException();
                } finally {
                    parcelObtain2.recycle();
                    parcelObtain.recycle();
                }
            }

            @Override // io.rong.imlib.IHandler
            public void requestSpeechToTextForMessage(String messageUId, IOperationCallback callback) throws RemoteException {
                Parcel parcelObtain = Parcel.obtain();
                Parcel parcelObtain2 = Parcel.obtain();
                try {
                    parcelObtain.writeInterfaceToken(IHandler.DESCRIPTOR);
                    parcelObtain.writeString(messageUId);
                    parcelObtain.writeStrongInterface(callback);
                    this.mRemote.transact(310, parcelObtain, parcelObtain2, 0);
                    parcelObtain2.readException();
                } finally {
                    parcelObtain2.recycle();
                    parcelObtain.recycle();
                }
            }

            @Override // io.rong.imlib.IHandler
            public Map getAppSettings() throws RemoteException {
                Parcel parcelObtain = Parcel.obtain();
                Parcel parcelObtain2 = Parcel.obtain();
                try {
                    parcelObtain.writeInterfaceToken(IHandler.DESCRIPTOR);
                    this.mRemote.transact(311, parcelObtain, parcelObtain2, 0);
                    parcelObtain2.readException();
                    return parcelObtain2.readHashMap(getClass().getClassLoader());
                } finally {
                    parcelObtain2.recycle();
                    parcelObtain.recycle();
                }
            }

            @Override // io.rong.imlib.IHandler
            public void setMessageSpeechToTextVisible(int messageId, boolean isVisible, IOperationCallback callback) throws RemoteException {
                Parcel parcelObtain = Parcel.obtain();
                Parcel parcelObtain2 = Parcel.obtain();
                try {
                    parcelObtain.writeInterfaceToken(IHandler.DESCRIPTOR);
                    parcelObtain.writeInt(messageId);
                    parcelObtain.writeInt(isVisible ? 1 : 0);
                    parcelObtain.writeStrongInterface(callback);
                    this.mRemote.transact(312, parcelObtain, parcelObtain2, 0);
                    parcelObtain2.readException();
                } finally {
                    parcelObtain2.recycle();
                    parcelObtain.recycle();
                }
            }

            @Override // io.rong.imlib.IHandler
            public void setTranslateListener(ITranslateListener listener) throws RemoteException {
                Parcel parcelObtain = Parcel.obtain();
                Parcel parcelObtain2 = Parcel.obtain();
                try {
                    parcelObtain.writeInterfaceToken(IHandler.DESCRIPTOR);
                    parcelObtain.writeStrongInterface(listener);
                    this.mRemote.transact(313, parcelObtain, parcelObtain2, 0);
                    parcelObtain2.readException();
                } finally {
                    parcelObtain2.recycle();
                    parcelObtain.recycle();
                }
            }

            @Override // io.rong.imlib.IHandler
            public void translateMessagesWithParams(TranslateMessagesParams params, IOperationCallback callback) throws RemoteException {
                Parcel parcelObtain = Parcel.obtain();
                Parcel parcelObtain2 = Parcel.obtain();
                try {
                    parcelObtain.writeInterfaceToken(IHandler.DESCRIPTOR);
                    _Parcel.writeTypedObject(parcelObtain, params, 0);
                    parcelObtain.writeStrongInterface(callback);
                    this.mRemote.transact(314, parcelObtain, parcelObtain2, 0);
                    parcelObtain2.readException();
                } finally {
                    parcelObtain2.recycle();
                    parcelObtain.recycle();
                }
            }

            @Override // io.rong.imlib.IHandler
            public void translateTextsWithParams(TranslateTextsParams params, IOperationCallback callback) throws RemoteException {
                Parcel parcelObtain = Parcel.obtain();
                Parcel parcelObtain2 = Parcel.obtain();
                try {
                    parcelObtain.writeInterfaceToken(IHandler.DESCRIPTOR);
                    _Parcel.writeTypedObject(parcelObtain, params, 0);
                    parcelObtain.writeStrongInterface(callback);
                    this.mRemote.transact(Stub.TRANSACTION_translateTextsWithParams, parcelObtain, parcelObtain2, 0);
                    parcelObtain2.readException();
                } finally {
                    parcelObtain2.recycle();
                    parcelObtain.recycle();
                }
            }

            @Override // io.rong.imlib.IHandler
            public void batchSetConversationTranslateStrategy(List<ConversationIdentifier> identifiers, int strategy, IOperationCallback callback) throws RemoteException {
                Parcel parcelObtain = Parcel.obtain();
                Parcel parcelObtain2 = Parcel.obtain();
                try {
                    parcelObtain.writeInterfaceToken(IHandler.DESCRIPTOR);
                    _Parcel.writeTypedList(parcelObtain, identifiers, 0);
                    parcelObtain.writeInt(strategy);
                    parcelObtain.writeStrongInterface(callback);
                    this.mRemote.transact(Stub.TRANSACTION_batchSetConversationTranslateStrategy, parcelObtain, parcelObtain2, 0);
                    parcelObtain2.readException();
                } finally {
                    parcelObtain2.recycle();
                    parcelObtain.recycle();
                }
            }

            @Override // io.rong.imlib.IHandler
            public void setUserSettingsListener(IUserSettingsListener listener) throws RemoteException {
                Parcel parcelObtain = Parcel.obtain();
                Parcel parcelObtain2 = Parcel.obtain();
                try {
                    parcelObtain.writeInterfaceToken(IHandler.DESCRIPTOR);
                    parcelObtain.writeStrongInterface(listener);
                    this.mRemote.transact(Stub.TRANSACTION_setUserSettingsListener, parcelObtain, parcelObtain2, 0);
                    parcelObtain2.readException();
                } finally {
                    parcelObtain2.recycle();
                    parcelObtain.recycle();
                }
            }

            @Override // io.rong.imlib.IHandler
            public void modifyMessage(String uid, byte[] messageContent, List<String> searchableWord, String objName, IModifyMessageCallback callback) throws RemoteException {
                Parcel parcelObtain = Parcel.obtain();
                Parcel parcelObtain2 = Parcel.obtain();
                try {
                    parcelObtain.writeInterfaceToken(IHandler.DESCRIPTOR);
                    parcelObtain.writeString(uid);
                    parcelObtain.writeByteArray(messageContent);
                    parcelObtain.writeStringList(searchableWord);
                    parcelObtain.writeString(objName);
                    parcelObtain.writeStrongInterface(callback);
                    this.mRemote.transact(Stub.TRANSACTION_modifyMessage, parcelObtain, parcelObtain2, 0);
                    parcelObtain2.readException();
                } finally {
                    parcelObtain2.recycle();
                    parcelObtain.recycle();
                }
            }

            @Override // io.rong.imlib.IHandler
            public void setMessageModifiedListener(IMessageModifiedListener listener) throws RemoteException {
                Parcel parcelObtain = Parcel.obtain();
                Parcel parcelObtain2 = Parcel.obtain();
                try {
                    parcelObtain.writeInterfaceToken(IHandler.DESCRIPTOR);
                    parcelObtain.writeStrongInterface(listener);
                    this.mRemote.transact(Stub.TRANSACTION_setMessageModifiedListener, parcelObtain, parcelObtain2, 0);
                    parcelObtain2.readException();
                } finally {
                    parcelObtain2.recycle();
                    parcelObtain.recycle();
                }
            }

            @Override // io.rong.imlib.IHandler
            public void refreshReferenceMessageWithParams(RefreshReferenceMessageParams params, IRefreshReferenceMessageCallback listener) throws RemoteException {
                Parcel parcelObtain = Parcel.obtain();
                Parcel parcelObtain2 = Parcel.obtain();
                try {
                    parcelObtain.writeInterfaceToken(IHandler.DESCRIPTOR);
                    _Parcel.writeTypedObject(parcelObtain, params, 0);
                    parcelObtain.writeStrongInterface(listener);
                    this.mRemote.transact(Stub.TRANSACTION_refreshReferenceMessageWithParams, parcelObtain, parcelObtain2, 0);
                    parcelObtain2.readException();
                } finally {
                    parcelObtain2.recycle();
                    parcelObtain.recycle();
                }
            }

            @Override // io.rong.imlib.IHandler
            public void saveEditedMessageDraft(EditedMessageDraft draft, ConversationIdentifier identifier, IOperationCallback callback) throws RemoteException {
                Parcel parcelObtain = Parcel.obtain();
                Parcel parcelObtain2 = Parcel.obtain();
                try {
                    parcelObtain.writeInterfaceToken(IHandler.DESCRIPTOR);
                    _Parcel.writeTypedObject(parcelObtain, draft, 0);
                    _Parcel.writeTypedObject(parcelObtain, identifier, 0);
                    parcelObtain.writeStrongInterface(callback);
                    this.mRemote.transact(Stub.TRANSACTION_saveEditedMessageDraft, parcelObtain, parcelObtain2, 0);
                    parcelObtain2.readException();
                } finally {
                    parcelObtain2.recycle();
                    parcelObtain.recycle();
                }
            }

            @Override // io.rong.imlib.IHandler
            public void getEditedMessageDraft(ConversationIdentifier identifier, IResultCallback callback) throws RemoteException {
                Parcel parcelObtain = Parcel.obtain();
                Parcel parcelObtain2 = Parcel.obtain();
                try {
                    parcelObtain.writeInterfaceToken(IHandler.DESCRIPTOR);
                    _Parcel.writeTypedObject(parcelObtain, identifier, 0);
                    parcelObtain.writeStrongInterface(callback);
                    this.mRemote.transact(Stub.TRANSACTION_getEditedMessageDraft, parcelObtain, parcelObtain2, 0);
                    parcelObtain2.readException();
                } finally {
                    parcelObtain2.recycle();
                    parcelObtain.recycle();
                }
            }

            @Override // io.rong.imlib.IHandler
            public void clearEditedMessageDraft(ConversationIdentifier identifier, IOperationCallback callback) throws RemoteException {
                Parcel parcelObtain = Parcel.obtain();
                Parcel parcelObtain2 = Parcel.obtain();
                try {
                    parcelObtain.writeInterfaceToken(IHandler.DESCRIPTOR);
                    _Parcel.writeTypedObject(parcelObtain, identifier, 0);
                    parcelObtain.writeStrongInterface(callback);
                    this.mRemote.transact(Stub.TRANSACTION_clearEditedMessageDraft, parcelObtain, parcelObtain2, 0);
                    parcelObtain2.readException();
                } finally {
                    parcelObtain2.recycle();
                    parcelObtain.recycle();
                }
            }
        }

        private boolean onTransact$connect$(Parcel data, Parcel reply) throws RemoteException {
            connect((ConnectOption) _Parcel.readTypedObject(data, ConnectOption.CREATOR), data.readInt() != 0, data.readInt() != 0, data.readInt(), IConnectStringCallback.Stub.asInterface(data.readStrongBinder()));
            reply.writeNoException();
            return true;
        }

        private boolean onTransact$sendMessageOption$(Parcel data, Parcel reply) throws RemoteException {
            sendMessageOption((Message) _Parcel.readTypedObject(data, Message.CREATOR), data.readString(), data.readString(), (SendMessageOption) _Parcel.readTypedObject(data, SendMessageOption.CREATOR), ISendMessageCallback.Stub.asInterface(data.readStrongBinder()));
            reply.writeNoException();
            return true;
        }

        private boolean onTransact$sendDirectionalMessage$(Parcel data, Parcel reply) throws RemoteException {
            sendDirectionalMessage((Message) _Parcel.readTypedObject(data, Message.CREATOR), data.readString(), data.readString(), data.createStringArray(), ISendMessageCallback.Stub.asInterface(data.readStrongBinder()));
            reply.writeNoException();
            return true;
        }

        private boolean onTransact$sendDirectionalMessageOption$(Parcel data, Parcel reply) throws RemoteException {
            sendDirectionalMessageOption((Message) _Parcel.readTypedObject(data, Message.CREATOR), data.readString(), data.readString(), data.createStringArray(), (SendMessageOption) _Parcel.readTypedObject(data, SendMessageOption.CREATOR), ISendMessageCallback.Stub.asInterface(data.readStrongBinder()));
            reply.writeNoException();
            return true;
        }

        private boolean onTransact$sendMediaMessageOption$(Parcel data, Parcel reply) throws RemoteException {
            sendMediaMessageOption((Message) _Parcel.readTypedObject(data, Message.CREATOR), data.readString(), data.readString(), (SendMessageOption) _Parcel.readTypedObject(data, SendMessageOption.CREATOR), ISendMediaMessageCallback.Stub.asInterface(data.readStrongBinder()));
            reply.writeNoException();
            return true;
        }

        private boolean onTransact$sendDirectionalMediaMessage$(Parcel data, Parcel reply) throws RemoteException {
            sendDirectionalMediaMessage((Message) _Parcel.readTypedObject(data, Message.CREATOR), data.createStringArray(), data.readString(), data.readString(), ISendMediaMessageCallback.Stub.asInterface(data.readStrongBinder()));
            reply.writeNoException();
            return true;
        }

        private boolean onTransact$getOlderMessagesByObjectName$(Parcel data, Parcel reply) throws RemoteException {
            getOlderMessagesByObjectName((Conversation) _Parcel.readTypedObject(data, Conversation.CREATOR), data.readString(), data.readLong(), data.readInt(), data.readInt() != 0, IProgressResultCallback.Stub.asInterface(data.readStrongBinder()));
            reply.writeNoException();
            return true;
        }

        private boolean onTransact$getOlderMessagesByObjectNames$(Parcel data, Parcel reply) throws RemoteException {
            getOlderMessagesByObjectNames((Conversation) _Parcel.readTypedObject(data, Conversation.CREATOR), data.createStringArrayList(), data.readLong(), data.readInt(), data.readInt() != 0, IProgressResultCallback.Stub.asInterface(data.readStrongBinder()));
            reply.writeNoException();
            return true;
        }

        private boolean onTransact$getMessages$(Parcel data, Parcel reply) throws RemoteException {
            getMessages((Conversation) _Parcel.readTypedObject(data, Conversation.CREATOR), data.readLong(), data.readInt(), data.readInt() != 0, IGetMessageWithProcessCallback.Stub.asInterface(data.readStrongBinder()));
            reply.writeNoException();
            return true;
        }

        private boolean onTransact$getOlderMessagesByObjectNamesSync$(Parcel data, Parcel reply) throws RemoteException {
            getOlderMessagesByObjectNamesSync((Conversation) _Parcel.readTypedObject(data, Conversation.CREATOR), data.createStringArrayList(), data.readLong(), data.readInt(), data.readInt() != 0, IProgressResultCallback.Stub.asInterface(data.readStrongBinder()));
            reply.writeNoException();
            return true;
        }

        private boolean onTransact$deleteMessages$(Parcel data, Parcel reply) throws RemoteException {
            deleteMessages(data.readInt(), data.readString(), data.readString(), (Message[]) data.createTypedArray(Message.CREATOR), IOperationCallback.Stub.asInterface(data.readStrongBinder()));
            reply.writeNoException();
            return true;
        }

        private boolean onTransact$getConversationListByPage$(Parcel data, Parcel reply) throws RemoteException {
            getConversationListByPage(data.createIntArray(), data.readLong(), data.readInt(), data.readString(), data.readInt() != 0, data.readInt(), IProgressResultCallback.Stub.asInterface(data.readStrongBinder()));
            reply.writeNoException();
            return true;
        }

        private boolean onTransact$setConversationNotificationStatus$(Parcel data, Parcel reply) throws RemoteException {
            setConversationNotificationStatus(data.readInt(), data.readString(), data.readString(), data.readInt(), IOperationCallback.Stub.asInterface(data.readStrongBinder()));
            reply.writeNoException();
            return true;
        }

        private boolean onTransact$setConversationTopStatus$(Parcel data, Parcel reply) throws RemoteException {
            setConversationTopStatus(data.readInt(), data.readString(), data.readString(), data.readInt() != 0, data.readInt() != 0, data.readInt() != 0, IBooleanCallback.Stub.asInterface(data.readStrongBinder()));
            reply.writeNoException();
            return true;
        }

        private boolean onTransact$setNotificationQuietHours$(Parcel data, Parcel reply) throws RemoteException {
            setNotificationQuietHours(data.readString(), data.readInt(), data.readString(), data.readInt(), IOperationCallback.Stub.asInterface(data.readStrongBinder()));
            reply.writeNoException();
            return true;
        }

        private boolean onTransact$updateConversationInfo$(Parcel data, Parcel reply) throws RemoteException {
            updateConversationInfo(data.readInt(), data.readString(), data.readString(), data.readString(), data.readString(), IBooleanCallback.Stub.asInterface(data.readStrongBinder()));
            reply.writeNoException();
            return true;
        }

        private boolean onTransact$downloadMediaFile$(Parcel data, Parcel reply) throws RemoteException {
            downloadMediaFile(data.readString(), data.readString(), data.readString(), data.readString(), IDownloadMediaFileCallback.Stub.asInterface(data.readStrongBinder()));
            reply.writeNoException();
            return true;
        }

        private boolean onTransact$recallMessage$(Parcel data, Parcel reply) throws RemoteException {
            recallMessage(data.readString(), data.createByteArray(), data.readString(), (Message) _Parcel.readTypedObject(data, Message.CREATOR), data.readInt() != 0, IOperationCallback.Stub.asInterface(data.readStrongBinder()));
            reply.writeNoException();
            return true;
        }

        private boolean onTransact$updateMessageReceiptStatus$(Parcel data, Parcel reply) throws RemoteException {
            updateMessageReceiptStatus(data.readString(), data.readInt(), data.readString(), data.readLong(), IBooleanCallback.Stub.asInterface(data.readStrongBinder()));
            reply.writeNoException();
            return true;
        }

        private boolean onTransact$clearUnreadByReceipt$(Parcel data, Parcel reply) throws RemoteException {
            clearUnreadByReceipt(data.readInt(), data.readString(), data.readString(), data.readLong(), IBooleanCallback.Stub.asInterface(data.readStrongBinder()));
            reply.writeNoException();
            return true;
        }

        private boolean onTransact$getUnreadMentionedMessages$(Parcel data, Parcel reply) throws RemoteException {
            getUnreadMentionedMessages(data.readInt(), data.readString(), data.readString(), data.readInt(), data.readInt() != 0, data.readInt(), IProgressResultCallback.Stub.asInterface(data.readStrongBinder()));
            reply.writeNoException();
            return true;
        }

        private boolean onTransact$searchMessagesForChannels$(Parcel data, Parcel reply) throws RemoteException {
            searchMessagesForChannels(data.readString(), data.readInt(), data.createStringArray(), data.readString(), data.readInt(), data.readLong(), IProgressResultCallback.Stub.asInterface(data.readStrongBinder()));
            reply.writeNoException();
            return true;
        }

        private boolean onTransact$searchMessagesByUserForChannels$(Parcel data, Parcel reply) throws RemoteException {
            searchMessagesByUserForChannels(data.readString(), data.readInt(), data.createStringArray(), data.readString(), data.readInt(), data.readLong(), IProgressResultCallback.Stub.asInterface(data.readStrongBinder()));
            reply.writeNoException();
            return true;
        }

        private boolean onTransact$searchMessagesByUserForAllChannel$(Parcel data, Parcel reply) throws RemoteException {
            searchMessagesByUserForAllChannel(data.readString(), data.readInt(), data.readString(), data.readInt(), data.readLong(), IProgressResultCallback.Stub.asInterface(data.readStrongBinder()));
            reply.writeNoException();
            return true;
        }

        private boolean onTransact$searchMessages$(Parcel data, Parcel reply) throws RemoteException {
            searchMessages(data.readString(), data.readInt(), data.readString(), data.readString(), data.readInt(), data.readLong(), IProgressResultCallback.Stub.asInterface(data.readStrongBinder()));
            reply.writeNoException();
            return true;
        }

        private boolean onTransact$searchMessagesByUser$(Parcel data, Parcel reply) throws RemoteException {
            searchMessagesByUser(data.readString(), data.readInt(), data.readString(), data.readString(), data.readInt(), data.readLong(), IProgressResultCallback.Stub.asInterface(data.readStrongBinder()));
            reply.writeNoException();
            return true;
        }

        private boolean onTransact$searchMessagesByTimestamp$(Parcel data, Parcel reply) throws RemoteException {
            searchMessagesByTimestamp(data.readString(), data.readInt(), data.readString(), data.readString(), data.readLong(), data.readLong(), data.readInt(), data.readInt(), IProgressResultCallback.Stub.asInterface(data.readStrongBinder()));
            reply.writeNoException();
            return true;
        }

        private boolean onTransact$searchMessagesByContent$(Parcel data, Parcel reply) throws RemoteException {
            List<Message> listSearchMessagesByContent = searchMessagesByContent(data.readString(), data.readInt(), data.readString(), data.readString(), data.createStringArray(), data.readInt(), data.readLong());
            reply.writeNoException();
            _Parcel.writeTypedList(reply, listSearchMessagesByContent, 1);
            return true;
        }

        private boolean onTransact$searchConversations$(Parcel data, Parcel reply) throws RemoteException {
            searchConversations(data.readString(), data.createIntArray(), data.createStringArray(), data.readString(), IProgressResultCallback.Stub.asInterface(data.readStrongBinder()));
            reply.writeNoException();
            return true;
        }

        private boolean onTransact$getMatchedMessages$(Parcel data, Parcel reply) throws RemoteException {
            getMatchedMessages(data.readString(), data.readInt(), data.readString(), data.readLong(), data.readInt(), data.readInt(), IProgressResultCallback.Stub.asInterface(data.readStrongBinder()));
            reply.writeNoException();
            return true;
        }

        private boolean onTransact$writeFwLog$(Parcel data, Parcel reply) throws RemoteException {
            writeFwLog(data.readInt(), data.readInt(), data.readString(), data.readString(), data.readLong(), data.readInt() != 0);
            reply.writeNoException();
            return true;
        }

        private boolean onTransact$sendRTCDirectionalMessage$(Parcel data, Parcel reply) throws RemoteException {
            sendRTCDirectionalMessage((Message) _Parcel.readTypedObject(data, Message.CREATOR), data.readString(), data.readString(), data.createStringArray(), (SendMessageOption) _Parcel.readTypedObject(data, SendMessageOption.CREATOR), data.readInt() != 0, ISendMessageCallback.Stub.asInterface(data.readStrongBinder()));
            reply.writeNoException();
            return true;
        }

        private boolean onTransact$SendRTCSignaling$(Parcel data, Parcel reply) throws RemoteException {
            int iSendRTCSignaling = SendRTCSignaling(data.readString(), data.readString(), data.readInt() != 0, data.createByteArray(), data.readInt(), IRTCSignalingCallback.Stub.asInterface(data.readStrongBinder()));
            reply.writeNoException();
            reply.writeInt(iSendRTCSignaling);
            return true;
        }

        private boolean onTransact$getUnreadCountByObjectName$(Parcel data, Parcel reply) throws RemoteException {
            getUnreadCountByObjectName(data.readString(), data.readInt(), data.createStringArray(), data.readString(), IIntegerCallback.Stub.asInterface(data.readStrongBinder()));
            reply.writeNoException();
            return true;
        }

        private boolean onTransact$getConversationListWithAllChannelByPage$(Parcel data, Parcel reply) throws RemoteException {
            getConversationListWithAllChannelByPage(data.createIntArray(), data.readLong(), data.readInt(), data.readInt(), IProgressResultCallback.Stub.asInterface(data.readStrongBinder()));
            reply.writeNoException();
            return true;
        }

        private boolean onTransact$searchMessageForAllChannel$(Parcel data, Parcel reply) throws RemoteException {
            searchMessageForAllChannel(data.readString(), data.readInt(), data.readString(), data.readInt(), data.readLong(), IProgressResultCallback.Stub.asInterface(data.readStrongBinder()));
            reply.writeNoException();
            return true;
        }

        private boolean onTransact$searchMessageByTimestampForAllChannel$(Parcel data, Parcel reply) throws RemoteException {
            searchMessageByTimestampForAllChannel(data.readString(), data.readInt(), data.readString(), data.readLong(), data.readLong(), data.readInt(), data.readInt(), IProgressResultCallback.Stub.asInterface(data.readStrongBinder()));
            reply.writeNoException();
            return true;
        }

        private boolean onTransact$getUltraGroupUnreadMentionedDigests$(Parcel data, Parcel reply) throws RemoteException {
            getUltraGroupUnreadMentionedDigests(data.readString(), data.readString(), data.readLong(), data.readInt(), IGetUltraGroupUnreadMentionedDigestsCallback.Stub.asInterface(data.readStrongBinder()));
            reply.writeNoException();
            return true;
        }

        private boolean onTransact$getBatchLocalMessage$(Parcel data, Parcel reply) throws RemoteException {
            getBatchLocalMessage(data.readInt(), data.readString(), data.readString(), data.createStringArrayList(), IProgressResultCallback.Stub.asInterface(data.readStrongBinder()));
            reply.writeNoException();
            return true;
        }

        private boolean onTransact$getUltraGroupMessageCountByTimeRange$(Parcel data, Parcel reply) throws RemoteException {
            getUltraGroupMessageCountByTimeRange(data.readString(), data.createStringArray(), data.readLong(), data.readLong(), IIntegerCallback.Stub.asInterface(data.readStrongBinder()));
            reply.writeNoException();
            return true;
        }

        private boolean onTransact$getConversationMessageCountByTimeRange$(Parcel data, Parcel reply) throws RemoteException {
            getConversationMessageCountByTimeRange(data.readString(), data.readInt(), data.readLong(), data.readLong(), IIntegerCallback.Stub.asInterface(data.readStrongBinder()));
            reply.writeNoException();
            return true;
        }

        private boolean onTransact$sendReadReceiptMessageV4$(Parcel data, Parcel reply) throws RemoteException {
            sendReadReceiptMessageV4(data.readInt(), data.readString(), data.readString(), data.readString(), data.readString(), ISendReadReceiptMessageCallback.Stub.asInterface(data.readStrongBinder()));
            reply.writeNoException();
            return true;
        }

        private boolean onTransact$updateConversationReadTime$(Parcel data, Parcel reply) throws RemoteException {
            updateConversationReadTime(data.readInt(), data.readString(), data.readString(), data.readLong(), IOperationCallback.Stub.asInterface(data.readStrongBinder()));
            reply.writeNoException();
            return true;
        }

        private boolean onTransact$transferGroupOwner$(Parcel data, Parcel reply) throws RemoteException {
            transferGroupOwner(data.readString(), data.readString(), data.readInt() != 0, (QuitGroupConfig) _Parcel.readTypedObject(data, QuitGroupConfig.CREATOR), IOperationCallback.Stub.asInterface(data.readStrongBinder()));
            reply.writeNoException();
            return true;
        }

        private boolean onTransact$setGroupMemberInfo$(Parcel data, Parcel reply) throws RemoteException {
            setGroupMemberInfo(data.readString(), data.readString(), data.readString(), data.readString(), IExamineCallback.Stub.asInterface(data.readStrongBinder()));
            reply.writeNoException();
            return true;
        }

        private boolean onTransact$handleGroupInvite$(Parcel data, Parcel reply) throws RemoteException {
            handleGroupInvite(data.readString(), data.readString(), data.readString(), data.readString(), data.readInt() != 0, data.readInt() != 0, IOperationCallbackEx.Stub.asInterface(data.readStrongBinder()));
            reply.writeNoException();
            return true;
        }

        private boolean onTransact$setReadTimestamp$(Parcel data, Parcel reply) throws RemoteException {
            setReadTimestamp(data.readString(), data.readString(), data.readInt(), data.readLong(), IOperationCallback.Stub.asInterface(data.readStrongBinder()));
            reply.writeNoException();
            return true;
        }

        private boolean onTransact$modifyMessage$(Parcel data, Parcel reply) throws RemoteException {
            modifyMessage(data.readString(), data.createByteArray(), data.createStringArrayList(), data.readString(), IModifyMessageCallback.Stub.asInterface(data.readStrongBinder()));
            reply.writeNoException();
            return true;
        }
    }

    public static class _Parcel {
        /* JADX INFO: Access modifiers changed from: private */
        public static <T> T readTypedObject(Parcel parcel, Parcelable.Creator<T> c) {
            if (parcel.readInt() != 0) {
                return c.createFromParcel(parcel);
            }
            return null;
        }

        /* JADX INFO: Access modifiers changed from: private */
        public static <T extends Parcelable> void writeTypedObject(Parcel parcel, T value, int parcelableFlags) {
            if (value != null) {
                parcel.writeInt(1);
                value.writeToParcel(parcel, parcelableFlags);
            } else {
                parcel.writeInt(0);
            }
        }

        /* JADX INFO: Access modifiers changed from: private */
        public static <T extends Parcelable> void writeTypedList(Parcel parcel, List<T> value, int parcelableFlags) {
            if (value == null) {
                parcel.writeInt(-1);
                return;
            }
            int size = value.size();
            parcel.writeInt(size);
            for (int i = 0; i < size; i++) {
                writeTypedObject(parcel, value.get(i), parcelableFlags);
            }
        }
    }
}
