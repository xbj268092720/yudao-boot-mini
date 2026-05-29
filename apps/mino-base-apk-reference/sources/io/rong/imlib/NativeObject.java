package io.rong.imlib;

import android.content.Context;
import android.text.TextUtils;
import androidx.media3.extractor.text.ttml.TtmlNode;
import io.rong.common.rlog.IRealTimeLogListener;
import io.rong.common.rlog.RLog;
import io.rong.imlib.NativeClient;
import io.rong.imlib.dynamic.LoadLibraryUtil;
import io.rong.imlib.model.ChangedChannelInfo;
import io.rong.imlib.model.ChangedUserGroupInfo;
import io.rong.imlib.model.ChatroomStatus;
import io.rong.imlib.model.RCEncryptedSession;
import io.rong.imlib.model.RTCUser;
import io.rong.imlib.model.RecallMsgInfo;
import io.rong.imlib.model.UltraGroupTypingStatusInfo;
import io.rong.imlib.relinker.ReLinker;
import java.util.Arrays;
import java.util.HashMap;
import java.util.List;
import java.util.Map;
import org.json.JSONObject;

/* loaded from: classes2.dex */
public class NativeObject {
    private static final String TAG = "NativeObject";
    private static volatile boolean soLoadFinished = false;

    public interface AccountInfoListener {
        void OnError(int status);

        void onReceived(AccountInfo[] info);
    }

    public interface BizAckListener {
        void operationComplete(int opStatus, int status);
    }

    public interface CallInfoCallback {
        void OnError(int code);

        void OnSuccess(String key, String value);
    }

    public interface CallInfoListener {
        void OnInfoReceived(HashMap<String, String> KV);
    }

    public interface ChatroomEventListener {
        void OnChatroomDestroyed(String roomId, int type);
    }

    public interface ChatroomInfoListener {
        void OnError(int status);

        void OnSuccess(int members, UserInfo[] users);
    }

    public interface ChatroomKVCallback {
        void OnKVComplete(int code, ChatroomStatus[] chatroomStatus);
    }

    public interface ChatroomPullMessageTypeCallback {
        void OnError(int code);

        void OnSuccess(ChatroomMessagePullInfo[] infos);
    }

    public interface ConnectionStatusListener {
        void OnDatabaseOpened(int code, boolean recreate, int recreateReason);

        void OnDatabaseUpgradeComplete(int code);

        void OnDatabaseUpgradeStart();

        void OnDatabaseUpgrading(int progress);

        void OnHandshakeComplete(ConnectionEntry entry, String context);

        void OnPongReceived();

        void OnRmtpComplete(int status, String userId, int code, int duration, String logInfo, String context, String cid, String ssid);

        void OnRmtpDisconnected(int status, int errorCode, long connectDuration, String logInfo, String context);
    }

    public interface ContinuousMessageCallback {
        void OnError(int status);

        void onReceived(Message[] msgs, long timestamp, boolean hasMsg);
    }

    public interface ConversationStatusListener {
        void OnConversationReadTimeChanged(int conversationType, String targetId, String channelId, long readTime);

        void OnConversationTagChanged();

        void OnConversationUnreadChanged(Conversation[] conversations);

        void OnConversationUnreadInfoSyncDone();

        void OnStatusChanged(io.rong.imlib.model.ConversationStatus[] conversationStatus);

        void OnStatusSyncDone(int code);
    }

    public interface CreateDiscussionCallback {
        void OnError(int errorCode);

        void OnSuccess(String discussionId);
    }

    public interface DiscussionInfoListener {
        void OnError(int status);

        void onReceived(DiscussionInfo info);
    }

    public interface EditMessageCallback {
        void onEditComplete(int code, Message msg);
    }

    public interface EntrustGroupListener {
        void OnFavoriteMembersChanged(String groupId, int operationType, String[] userIds, long operationTime);

        void OnGroupInfoChanged(int changeType, String groupId, GroupMemberInfo nOperatorInfo, GroupInfo fullGroupInfo, GroupInfo changeGroupInfo, long operationTime);

        void OnGroupMemberInfoChanged(String groupId, GroupMemberInfo nOperatorInfo, GroupMemberInfo nMemberInfo, long operationTime);

        void OnGroupOperationChanged(GroupMemberInfo nOperatorInfo, int operationType, long operationTime, GroupInfo nGroupInfo, GroupMemberInfo[] nMemberInfos);

        void OnGroupRequestChanged(int operationType, GroupInfo groupInfo, GroupRequestInfo requestInfo, long operationTime);
    }

    public interface FileTokenListener {
        void OnError(int errorCode, String token, String alternative, String date, String path, String ossToken, String ossPolicy, String ossSignature, String ossBucketName, String s3Credential, String s3Algorithm, String s3Date, String s3Policy, String s3Signature, String s3BucketName, String stcAuthorization, String stcContentSha256, String stcDate, String stcBucketName, String minioAuthorization, String minioContentSha256, String minioDate, String minioBucketName, String downloadAuthInfo, String ossConfig);
    }

    public interface FriendEventListener {
        void OnFriendAdd(int directionType, String userId, String name, String portrait, long operationTime);

        void OnFriendApplicationStatusChanged(String userId, int friendApplicationType, int friendApplicationStatus, int directionType, long operationTime, String extra);

        void OnFriendDelete(int directionType, String[] userIds, long operationTime);

        void OnFriendInfoChangedSync(String userId, String remark, Profile[] extProfile, long operationTime);

        void OnFriendsClearedFromServer(long operationTime);
    }

    public interface GetConversationsCallback {
        void OnGetConversationsComplete(int code, Conversation[] conversations);
    }

    public interface GetFriendAuthPermissionCallback {
        void OnGetFriendAuthPermissionComplete(int code, int type);
    }

    public interface GetFriendListCallback {
        void OnGetFriendListComplete(int code, FriendUserInfo[] data);
    }

    public interface GetFriendRelationshipCallback {
        void OnGetFriendRelationshipComplete(int code, FriendshipResult[] data);
    }

    public interface GetFriendRequestListByPageCallback {
        void OnGetFriendListComplete(int code, String pageToken, FriendRequestInfo[] data);
    }

    public interface GetGroupInfoCallback {
        void OnGetGroupInfoComplete(int code, String pageToken, int count, GroupInfo[] data);
    }

    public interface GetGroupMembersCallback {
        void OnGetGroupMembersComplete(int code, String pageToken, int count, GroupMemberInfo[] data);
    }

    public interface GetGroupRequestsCallback {
        void OnGetGroupRequestsComplete(int code, String pageToken, int group_requests_count, GroupRequestInfo[] data);
    }

    public interface GetReadReceiptCountCallback {
        void OnGetReadReceiptCountComplete(int code, ReadReceiptInfo[] infos);
    }

    public interface GetReadReceiptsCallback {
        void OnGetReadReceiptsComplete(int code, String pageToken, ReadReceiptUser[] users, int totalCount);
    }

    public interface GetRobotsCallback {
        void OnGetRobotsComplete(int code, RobotInfo[] robots);
    }

    public interface GetSearchableWordListener {
        byte[] getSearchableWord(String objectName, byte[] content);

        Message onEncryptedMessage(Message message);
    }

    public interface GetSubscribeStatusCallback {
        void OnGetSubscribeStatusComplete(int code, SubscribeEvent[] items);
    }

    public interface GetUserDataListener {
        void OnError(int errorCode);

        void OnSuccess(String ext);
    }

    public interface GetUserProfileCallback {
        void OnGetUserProfileComplete(int code, UserProfile userProfile);
    }

    public interface GetUserProfilePermissionCallback {
        void OnGetUserProfilePermissionComplete(int code, int permission);
    }

    public interface GetUserProfilesCallback {
        void OnGetUserProfilesComplete(int code, UserProfile[] userProfiles);
    }

    public interface HistoryMessageListener {
        void onError(int status);

        void onReceived(Message[] msgs, long timestamp, boolean hasMsg);
    }

    public interface IMSignalingCallback {
        void OnError(int code);

        void OnSuccess(String data);
    }

    public interface JoinChatroomCallback {
        void operationComplete(int code, ChatroomInfo info);
    }

    public interface MentionedDigestCallback {
        void onError(int code);

        void onSuccess(MessageDigestInfo[] messageDigest);
    }

    public interface NativeLogInfoListener {
        void OnLogInfo(String log, boolean upload);
    }

    public interface OperationCallback {
        void OnOperationComplete(int code, int pCode, String context);
    }

    public interface OperationStringVectorCallback {
        void OnOperationComplete(int code, int pCode, String context, String[] errorKeys);
    }

    public interface PostQueryCallback {
        void OnQueryComplete(int code);
    }

    public interface PublishAckListener {
        void operationComplete(int code, String msgUId, long sendTime);
    }

    public interface PushSettingCallback {
        void OnError(int status);

        void OnSuccess(String startTime, int spanMins, int level, String timeZone);
    }

    public interface QuotedMessageCallback {
        void OnMessage(int code, Message[] messages);
    }

    public interface QuotingMessageCallback {
        void onError(int code);

        void onLocalMessage(QuotingMessageInfo[] info);

        void onRemoteMessage(QuotingMessageInfo[] info);
    }

    public interface RCJGetCronLogCallback {
        void OnLogMessageCronAsync(String recordItem);

        void OnLogMessageCronAsyncEnd(int result, String firstTableName, String lastTableName, int lastRecordId);
    }

    public interface RCJGetFullLogCallback {
        void OnLogMessageFullAsync(String recordItem);

        void OnLogMessageFullAsyncEnd(int result, long timestamp, int count);
    }

    public interface RCJLogListener {
        void onLog(String log);
    }

    public interface RTCConfigListener {
        void onError(int status);

        void onSuccess(String config, long version);
    }

    public interface RTCDataListener {
        void OnError(int status);

        void OnSuccess(Map<String, String> data);
    }

    public interface RTCHeartbeatListener {
        void OnRTCHeartbeat(int code, String roomId);

        void OnRTCHeartbeatSend(String roomId, int seqId);

        void OnRTCHeartbeatWithSeqId(int code, String roomId, int seqId, long version);
    }

    public interface RTCRoomEventListener {
        void OnEventReceived(byte[] pbBuffer);
    }

    public interface RTCSignalingCallback {
        void OnError(int code);

        void OnSuccess(byte[] buffer);
    }

    public interface RTCUserInfoListener {
        void OnError(int status);

        void OnSuccess(RTCUser[] data, String token, String sessionId, HashMap<String, String> room_data);
    }

    public interface RTConversationListener {
        void OnConversationPulled(int code);

        void OnConversationReceived();
    }

    public interface ReadReceiptCallback {
        void onError(int errorCode);

        void onSuccess(int totalCount, int readCount, ReadReceipt[] readReceipt);
    }

    public interface ReadReceiptListener {
        void OnReadReceiptReceivedForMessages(ConversationIdentifier identifier, ReadReceiptInfo[] infos);
    }

    public static abstract class ReceiveMessageListener {
        public abstract void OnMessageUpdated(Message[] messages, boolean hasMsg, int type);

        public abstract void onExcluded(String msgUid, int count, int type);

        public abstract void onReceived(Message message, int left, boolean offline, boolean hasMsg, int cmdLeft);

        public abstract void onReceived(Message[] messages, boolean hasMsg, int cmdLeft);
    }

    public interface ReceiveUltraGroupEventListener {
        void onUltraGroupChannelChanged(ChangedChannelInfo[] changedChannelInfos);

        void onUltraGroupModifyMsgReceived(Message[] messages);

        void onUltraGroupReadTimeReceived(String targetId, String channelId, long time);

        void onUltraGroupRecallMsgReceived(RecallMsgInfo[] recallMsgInfos);

        void onUltraGroupSessionReceived(long time);

        void onUltraGroupTypingStatusChanged(UltraGroupTypingStatusInfo[] infoList);

        void onUltraGroupUpdateExtraReceived(Message[] messages);

        void onUltraGroupUserGroupEvent(ChangedUserGroupInfo[] changedUserGroupInfos);
    }

    public interface RobotEventListener {
        void OnRobotSyncCompleted(int code, RobotInfo[] robots);
    }

    public interface SearchMessageByContentAndObjectNameListener {
        void operationComplete(int code, Message[] msgs, int total);
    }

    public interface SearchMessageCallback {
        void OnSearchMessageComplete(int code, SearchMessageResult result);
    }

    public interface SetBlacklistListener {
        void OnError(int errorCode);

        void OnSuccess(String userIds);
    }

    public interface SetChatroomKVCallback {
        void OnKVComplete(int code, HashMap<String, String> failedKV);
    }

    interface SetOfflineMessageDurationListener {
        void onError(int code);

        void onSuccess(long version);
    }

    public interface SetPushSettingListener {
        void onError(int code);

        void onSuccess(long version);
    }

    public interface SpeechToTextResultCallback {
        void OnSpeechToTextResult(int code, SpeechToTextPayload payload);
    }

    public interface StatusNotificationListener {
        void OnKVChanged(ChatroomStatus[] chatroomStatus);

        void OnStatusChanged(String roomId);
    }

    public interface SubscribeEventListener {
        void OnOwnUserSubscriptionChangedOnOtherDevice(SubscribeEvent[] subscribeEvents);

        void OnSubscribedEventChanged(SubscribeEvent[] subscribeEvents);

        void OnUserRelationshipDetailSyncCompleted(int subscribeType);

        void OnUserRelationshipSyncCompleted();
    }

    public static class TargetBlockPushItem {
        public String channelId;
        public int conversationType;
        public int notifyLevel;
        public String targetId;
    }

    public static class TargetConversationItem {
        public String channelId;
        public int conversationType;
        public String targetId;
    }

    public static class TargetIsTopItem {
        public String channelId;
        public int conversationType;
        public boolean isTop;
        public String targetId;
    }

    public static class TargetRecallMessageItem {
        public String channelId;
        public byte[] content;
        public boolean disableNotification;
        public boolean disableUpdateLastMessage;
        public String[] getDirectedUserIds;
        public String msgUid;
        public String objectName;
        public PushConfig profile;
    }

    public static class TargetSendTimeItem {
        public String channelId;
        public int conversationType;
        public long sendTime;
        public String targetId;
    }

    public interface TokenListener {
        void OnError(int errorCode, String token);
    }

    public interface TranslateEventListener {
        void OnTranslateCompleted(TranslateMessageResult[] translateResults);
    }

    public interface TranslateResultCallback {
        void OnTranslateResult(int code, byte[] result);
    }

    public interface UidsHistoryMessageListener {
        void onError(int code);

        void onReceived(Message[] messages);
    }

    public interface UpdateSubscribeStatusCallback {
        void onError(int errorCode, String[] userIdList);

        void onSuccess();
    }

    public interface UpdateUserProfileCallback {
        void OnUpdateUserProfileComplete(int code, String[] errorKeys);
    }

    public interface UserProfileListener {
        void OnOwnUserProfileChangedOnOtherDevice(UserProfile userProfile);

        void OnUserProfileSyncCompleted(int subscribeType);
    }

    public interface UserStatusListener {
        void onStatusReceived(String objName, String content);
    }

    protected native int AcceptFriendRequest(String userId, String extra, OperationCallback callback);

    protected native void AddConversationsForTag(String tagId, Conversation[] conversations, PublishAckListener callback);

    protected native int AddFriend(String userId, int type, String extra, OperationCallback callback);

    protected native int AddPushSetting(String startTime, int spanMins, String timeZone, PostQueryCallback callback, int level);

    protected native void AddTag(String tagId, String tagName, PublishAckListener callback);

    protected native void AddToBlacklist(String userId, PublishAckListener callback);

    protected native int BatchDeleteConversations(ConversationBatchDeletionParams params, PostQueryCallback callback);

    public native void BindRTCRoomForChatroom(String chatRoomId, String rtcRoomId, PublishAckListener listener);

    protected native int CancelRTCSignaling(int[] requestId);

    protected native boolean CheckDuplicateMessage(boolean enable);

    protected native int CheckFriendRelationship(String[] userIds, int type, GetFriendRelationshipCallback callback);

    protected native boolean CleanHistoryMessages(int conversationType, String targetId, long recordTime, String channelId);

    protected native void CleanRemoteHistoryMessage(int conversationType, String targetId, long recordTime, PublishAckListener callback, String channelId);

    protected native boolean CleanUltraGroupHistoryMessages(String targetId, long timestamp);

    public native boolean ClearChatroomMessageAndKV(String roomId, boolean clearMsg, boolean clearKV);

    public native boolean ClearConversationForTag(String tagId, boolean deleteMessage);

    protected native int ClearConversations(ConversationQueryParam[] queryParam);

    protected native boolean ClearEncryptedConversations();

    public native boolean ClearMessages(int conversationType, String targetId, boolean clearDB, String channelId);

    protected native boolean ClearUnread(int conversationType, String targetId, String channelId);

    protected native boolean ClearUnreadByReceipt(String targetId, int categoryId, long timestamp, String channelId);

    public native boolean ClearUnreadCountForTag(String tagId);

    protected native int Connect(String token, ConnectionEntry[] connectionEntities, String userId, ConnectProfile connectProfile);

    protected native boolean CreateEncryptedConversation(String targetId, String encTargetId, String encRemoteId, String encKey, String encXa, int encStatus);

    protected native int CreateGroup(String groupId, String[] inviteeUserIds, Profile[] baseProfile, Profile[] extraProfile, OperationStringVectorCallback callback);

    public native void CreateInviteDiscussion(String name, String[] userIds, CreateDiscussionCallback callback);

    public native void DeleteChatRoomKV(String roomId, StatusData[] status, StatusNotification notification, SetChatroomKVCallback callback);

    public native void DeleteChatRoomStatus(String roomId, StatusData statusData, StatusNotification statusNotification, PublishAckListener callback);

    protected native boolean DeleteMessageBySendTimeInBatches(TargetSendTimeItem[] item_array);

    protected native boolean DeleteMessages(long[] idList);

    protected native void DeleteRemoteMessageBySendTimeInBatches(TargetSendTimeItem[] item_array, boolean isDeleteLocal, PublishAckListener callback);

    protected native void DeleteRemoteMessages(int conversationType, String targetId, Message[] messageList, boolean isDeleteLocal, PublishAckListener callback, String channelId);

    protected native void DeleteTag(String tagId, PublishAckListener callback);

    protected native boolean DeleteTranslation(long messageId);

    protected native int DisbandGroup(String groupId, OperationCallback callback);

    protected native void Disconnect(int state, boolean isCloseDB, PostQueryCallback callback);

    protected native void EditMessage(String messageUId, String content, String searchContent, EditMessageCallback callback);

    protected native int EnableCreateEmptyTopConversation(boolean enable);

    protected native int EnvironmentChangeNotify(int type);

    protected native int GetAllRobots(GetRobotsCallback callback);

    protected native void GetBlacklist(SetBlacklistListener callback);

    protected native void GetBlacklistStatus(String userId, BizAckListener callback);

    protected native int GetBlockPushLevel(String targetId, int conversationType, String channelId);

    protected native int GetBlockPushLevelForType(int conversationType);

    protected native Conversation[] GetBlockedConversations(ConversationQueryParam[] queryParam);

    public native void GetChatRoomKV(String roomId, ChatroomKVCallback callback);

    public native HashMap<String, String> GetChatRoomStatus(String roomId);

    public native String GetChatRoomStatusByKey(String roomId, String key);

    public native void GetChatroomHistoryMessage(String targetId, long dataTime, int count, int order, HistoryMessageListener callback, String channelId);

    public native void GetChatroomPullMessageType(String[] roomids, ChatroomPullMessageTypeCallback callback);

    protected native void GetContinuousMessages(String targetId, int categoryId, long sendTime, int count, ContinuousMessageCallback callback, boolean pullOrder, String channelId);

    protected native Conversation GetConversationEx(String targetId, int conversationType, String channelId);

    protected native int GetConversationMessageCountByTimeRange(String targetId, int conversationType, long startTime, long endTime);

    protected native Profile[] GetConversationMetadata(ConversationIdentifier identifier);

    protected native ConversationStatus[] GetConversationStatus(ConversationQueryParam[] queryParams);

    protected native int GetConversationUnreadCountForTag(String tagId, boolean containBlocked);

    protected native Conversation[] GetConversations(ConversationQueryParam[] queryParam);

    protected native Conversation[] GetConversationsByIdentifications(ConversationQueryParam[] queryParam);

    protected native Conversation[] GetConversationsByPageWithTagId(ConversationQueryParam[] queryParam, String tagId, long timestamp, int count);

    protected native Conversation[] GetConversationsByPageWithTopPriority(ConversationQueryParam[] queryParam, long timeStamp, int count, boolean topPriority);

    protected native Conversation[] GetConversationsByPageWithoutTag(long timestamp, int count, boolean topPriority);

    protected native int GetConversationsIncludingRobots(ConversationQueryParam[] param, long timestamp, int count, boolean topPriority, GetConversationsCallback callback);

    protected native void GetCronLog(int level, boolean needColName, RCJGetCronLogCallback callback);

    protected native int GetDNDUnreadCount(Conversation[] conversations);

    protected native void GetDefaultBlockPushLevel(String targetId, String chcannelId, int conversationType, BizAckListener callback);

    protected native long GetDeltaTime();

    public native void GetDiscussionInfo(String discussionId, DiscussionInfoListener callback);

    public native DiscussionInfo GetDiscussionInfoSync(String discussionId);

    public native void GetDownloadUrl(int fileType, String mimeKey, String fileName, int server_type, String extra, long fileSize, int ipType, TokenListener callback);

    protected native RCEncryptedSession GetEncryptedConversationInfo(String targetId);

    protected native List<RCEncryptedSession> GetEncryptedConversations();

    protected native int GetFriendAuthPermission(GetFriendAuthPermissionCallback callback);

    protected native int GetFriendByIds(String[] userIds, GetFriendListCallback callBack);

    protected native int GetFriendByNickname(String nickName, GetFriendListCallback callBack);

    protected native int GetFriendRequestListByPage(int requestType, int[] requestStatus, int count, String pageToken, int order, GetFriendRequestListByPageCallback callback);

    protected native int GetFriends(int type, int order, GetFriendListCallback callback);

    protected native void GetFullLog(int level, long startTime, long endTime, boolean needColName, RCJGetFullLogCallback callback);

    protected native int GetGroupFavoriteMembers(String groupId, String pageToken, int count, int order, GetGroupMembersCallback callback);

    protected native int GetGroupInfoByIds(String[] groupIds, GetGroupInfoCallback callback);

    protected native int GetGroupMembers(String groupId, int[] roles, String pageToken, int count, int order, int filterRobotType, GetGroupMembersCallback callback);

    protected native int GetGroupMembersByIds(String groupId, String[] userIds, GetGroupMembersCallback callback);

    protected native int GetGroupMembersByNickname(String groupId, String nickname, String pageToken, int count, int order, GetGroupMembersCallback callback);

    protected native void GetGroupMessageDeliverList(String groupId, String channelId, String msgUId, ChatroomInfoListener callback);

    protected native int GetGroupRequests(int[] types, int[] status, String groupId, String pageToken, int count, int order, GetGroupRequestsCallback callback);

    protected native int GetGroups(int[] roles, String pageToken, int count, int order, GetGroupInfoCallback callback);

    protected native int GetGroupsByGroupName(String groupName, String pageToken, int count, int order, GetGroupInfoCallback callback);

    protected native int GetGroupsByIds(String[] groupIds, GetGroupInfoCallback callback);

    protected native Message[] GetHistoryMessagesByObjectNames(String targetId, int category, String[] clazzNames, long timestamp, int count, boolean flag, String channelId);

    protected native Message[] GetHistoryMessagesEx(String targetId, int category, String clazzName, long lastId, int count, boolean flag, String channelId);

    protected native String GetHttpDnsAccountId();

    protected native String GetHttpDnsSecret();

    protected native Conversation[] GetInfoForConversations(String[] targetIds);

    protected native Message[] GetMatchedMessages(String targetId, int categoryId, long timestamp, int before, int after, String channelId);

    protected native Message[] GetMentionMessages(String targetId, int categoryId, String channelId, int limit, boolean desc);

    protected native int GetMentionUnreadCount(ConversationQueryParam[] queryParam, int[] notifyLevels);

    protected native Message GetMessageById(long messageId);

    protected native Message[] GetMessageByMsgUIds(String targetId, String channelId, int conversationType, String[] messageUIds);

    protected native Message[] GetMessageBySenderForAllChannel(String targetId, int conversationType, String senderId, int limit, long sentTime);

    protected native Message[] GetMessageBySenderForChannel(String targetId, int conversationType, String[] channelIds, String senderId, int limit, long sentTime);

    protected native Message GetMessageByUId(String messageUId);

    protected native Message[] GetMessageByUIds(String[] uidArray);

    protected native int GetMessageByUids(String[] messageUIds, QuotedMessageCallback localCallback, QuotedMessageCallback remoteCallback);

    protected native int GetMessageCount(String targetId, int conversationType, String channelId);

    protected native long GetMessageDeliverTime(String msgUid);

    protected native void GetMessageReadReceipt(String targetId, String channelId, String msgUId, ReadReceiptCallback callback);

    protected native void GetMessageReader(String groupId, String channelId, String msgUId, ChatroomInfoListener callback);

    public native MsgUidInfo GetMessageUid(String targetId, int conversationType, String channelId, long startTime, long endTime, int limit);

    protected native Message[] GetMessages(String targetId, int conversationType, long sentTime, int count, boolean flag, String channelId);

    protected native String GetOfflineMessageDuration();

    protected native int GetOwnUserProfile(GetUserProfileCallback listener);

    protected native void GetPrivateMessageDeliverList(String channelId, String msgUId, ChatroomInfoListener callback);

    protected native String GetPushSetting(int key);

    protected native void GetQuotingMessageByUId(String targetId, int conversationType, String channelId, String[] quotingMsgUid, QuotingMessageCallback callback);

    protected native String GetRTCProfile();

    protected native int GetReadReceiptCount(int type, String targetId, String channelId, String[] messageUIds, GetReadReceiptCountCallback callback);

    protected native int GetReadReceiptCount(MessageIdentifier[] messageIdentifiers, GetReadReceiptCountCallback callback);

    protected native int GetReadReceiptStatusForUsersInMessage(int type, String targetId, String channelId, String msgUid, String[] userIds, GetReadReceiptsCallback callback);

    protected native int GetReadReceiptUsersByUid(int type, String targetId, String channelId, String msgUid, String pageToken, boolean isRead, int pageCount, boolean desc, GetReadReceiptsCallback callback);

    public native int GetRemoteConversations();

    protected native long GetSendTimeByMessageId(long messageId);

    protected native int GetSubscribeStatusByUserIds(int[] subscribe_types, String[] userList, GetSubscribeStatusCallback callback);

    protected native SubscribeEvent[] GetSubscribeUserList(int subScribeType, int pageCount, int index);

    protected native ConversationTag GetTagForConversation(String tagId, String targetId, int categoryId, String channelId);

    protected native ConversationTag[] GetTags();

    protected native ConversationTag[] GetTagsForConversation(String targetId, int categoryId, String channelId);

    protected native String GetTextMessageDraft(int conversationType, String targetId, String channelId);

    protected native Message GetTheFirstUnreadMessage(int conversationType, String targetId, String channelId);

    protected native Conversation[] GetTopConversations(ConversationQueryParam[] queryParam);

    protected native int GetTotalUnreadCount(String channelId);

    protected native int GetTotalUnreadCount(String channelId, boolean containBlocked);

    protected native TranslationInfo GetTranslation(long messageId);

    protected native int GetUltraGroupAllMentionCount();

    protected native int GetUltraGroupAllUnreadCount();

    protected native Conversation[] GetUltraGroupChannelList(String targetId, int channelType);

    protected native Conversation[] GetUltraGroupConversationListForAllChannel();

    protected native int GetUltraGroupMentionCount(String targetId);

    protected native int GetUltraGroupMessageCountByTimeRange(String targetId, String[] channelIdList, long startTime, long endTime);

    protected native int GetUltraGroupUnreadCount(String targetId);

    protected native int GetUltraGroupUnreadCountByLevel(String targetId, int[] notifyLevels);

    protected native int GetUltraGroupUnreadMentionedCount(String targetId, int[] notifyLevels);

    protected native void GetUltraGroupUnreadMentionedDigest(String targetId, String channelId, long requestTime, int count, MentionedDigestCallback callback);

    protected native Conversation[] GetUnreadConversations(ConversationQueryParam[] queryParam);

    protected native int GetUnreadCount(ConversationQueryParam[] queryParam, int[] levels);

    public native int GetUnreadCountByObjectName(String tagId, int conversationType, String[] objectNames, String channelId);

    protected native Conversation[] GetUnreadMentionMeConversationsByPageWithTopPriority(ConversationQueryParam[] queryParam, long timeStamp, int count, boolean topPriority);

    public native void GetUploadToken(int fileType, String fileName, String httpMethod, String queryInfo, String downloadUrl, String extra, long fileSize, int ipType, FileTokenListener callback);

    public native UserInfo GetUserInfoExSync(String userId, int categoryId);

    protected native int GetUserProfileByUniqueId(String uniqueId, GetUserProfileCallback listener);

    protected native int GetUserProfilePermission(GetUserProfilePermissionCallback listener);

    protected native int GetUserProfiles(String[] userIds, GetUserProfilesCallback listener);

    protected native void GetUserStatus(String userId, CreateDiscussionCallback pushSettingListener);

    protected native void GetVendorToken(String name, TokenListener callback);

    protected native void GetVoIPKey(int engineType, String channelName, String extra, TokenListener callback);

    protected native int HandleGroupInvite(String groupId, String joinId, String inviterId, int handle_type, int is_admin, String reason, OperationCallback callback);

    protected native void IMSignaling(String targetId, String name, String data, IMSignalingCallback callback);

    protected native int InitClient(String appid, String packageName, String deviceId, String dbPath, String sdkVersion, String sessionId);

    public native void InviteMemberToDiscussion(String discussionId, String[] userIds, PublishAckListener callback);

    protected native int InviteUsersToGroup(String groupId, String[] userIds, OperationCallback callback);

    public native void JoinChatRoom(String targetId, int categoryId, int messageCount, boolean flag, JoinChatroomCallback callback, int joinMode, String extra);

    public native void JoinExistingChatroom(String targetId, int categoryId, int messageCount, JoinChatroomCallback callback, boolean keepMsg, int joinMode, String extra);

    protected native int JoinGroup(String groupId, OperationCallback callback);

    protected native void JoinGroup(String groupId, String groupName, PublishAckListener callback);

    protected native void JoinRTCRoomAndGetData(String roomId, int roomType, int broadcastType, RTCUserInfoListener listener);

    protected native int KickOutGroupMember(String groupId, String[] userIds, QuitGroupConfig config, OperationCallback callback);

    public native AccountInfo[] LoadAccountInfo();

    protected native void LoadHistoryMessage(String targetId, int categoryId, long dataTime, int count, HistoryMessageListener callback, String channelId);

    protected native void LoadHistoryMessageByUids(String targetId, int categoryId, String[] uidArray, String[] channelIdArray, long[] timeArray, UidsHistoryMessageListener callback);

    protected native void LoadHistoryMessageOption(String targetId, int categoryId, long dataTime, int count, int order, boolean needDup, HistoryMessageListener callback, String channelId, boolean needList);

    protected native void ModifyUltraGroupMessage(String targetId, String uId, long sentTime, String content, String searchContent, PublishAckListener callback, String channelId);

    public native boolean QueryChatroomInfo(String targetId, int count, int order, ChatroomInfoListener callback);

    protected native int QueryPushSetting(PushSettingCallback callback);

    public native void QuitChatRoom(String targetId, int categoryId, PublishAckListener callback, String extra);

    public native void QuitDiscussion(String discussionId, PublishAckListener callback);

    protected native int QuitGroup(String groupId, QuitGroupConfig config, OperationCallback callback);

    protected native void QuitGroup(String groupId, PublishAckListener callback);

    protected native void RTCSignaling(String roomId, String signalingName, boolean isQuery, byte[] pbBuffer, RTCSignalingCallback callback, int timeout);

    protected native void RecallMessage(boolean disableUpdateLastMessage, String objectName, byte[] content, PushConfig profile, PublishAckListener callback, boolean disableNotification, String channelId, String[] directUserIds);

    protected native void RecallMessageInBatches(TargetRecallMessageItem[] item_array, PublishAckListener callback);

    protected native int RegisterCmdMsgType(String[] msgObjectNames);

    protected native int RegisterDeleteMessageType(String[] msgObjectNames);

    protected native int RegisterEncryptMessage(boolean isEncrypt);

    protected native int RegisterMessage(Conversation[] objectArray);

    protected native int RegisterMessageType(String objName, int flag);

    protected native int RejectFriendRequest(String userId, String extra, OperationCallback callback);

    protected native boolean RemoveConversation(int conversationType, String targetId, String channelId);

    protected native int RemoveConversationMetadata(ConversationIdentifier identifier, String[] keys);

    protected native void RemoveConversationsForTag(String tagId, Conversation[] conversations, PublishAckListener callback);

    protected native boolean RemoveEncryptedConversation(String targetId);

    protected native int RemoveFriendRequest(String userId, int requestType, OperationCallback callback);

    protected native int RemoveFriends(String[] userIds, int type, OperationCallback callback);

    protected native void RemoveFromBlacklist(String userId, PublishAckListener callback);

    public native void RemoveMemberFromDiscussion(String discussionId, String userId, PublishAckListener callback);

    public native boolean RemoveMemberFromDiscussionSync(String discussionId, String userId);

    protected native void RemovePushSetting(PublishAckListener callback);

    public native void RemoveRemoteConversation(int conversationType, String targetId, String channelId, PublishAckListener callback);

    protected native void RemoveRemoteConversations(Conversation[] conversationTypes, PublishAckListener listener);

    protected native void RemoveTagsForConversation(String targetId, int categoryId, String channelId, String[] tagIds, PublishAckListener callback);

    public native void RenameDiscussion(String targetId, String discussionName, PublishAckListener publishAckListener);

    protected native void RenameTag(String tagId, String tagName, PublishAckListener callback);

    protected native int SaveEditedMessageDraft(ConversationIdentifier identifier, String messageUid, String content);

    protected native long SaveMessage(String targetId, int category, String objectName, String senderUserId, byte[] content, String[] userIds, boolean direction, int readStatus, int sendStatus, long timeMillis, String searchableWord, int markUnread, String msgUid, boolean disableNotification, boolean supportExtension, String extMsg, String channelId, boolean disableUpdateLastMessage, boolean needReceipt);

    protected native boolean SaveMessages(Message[] messages, boolean enableCheck);

    protected native boolean SaveTranslation(long messageId, String content, String language);

    public native void SearchAccount(String keyWords, int businessType, int searchType, AccountInfoListener callback);

    protected native Conversation[] SearchConversationByContent(ConversationQueryParam[] queryParam, String keyword, String[] objectName);

    protected native int SearchMessage(ConversationQueryParam[] conversationQueryParams, SearchMessageParam params, SearchMessageCallback callback);

    protected native Message[] SearchMessageByContent(String targetId, int conversationType, String channelId, boolean containAllChannel, String keyword, String[] objectNameList, int limit, long startTime);

    protected native void SearchMessageByContentAndObjectName(String targetId, int conversationType, String channelId, boolean containAllChannel, String keyword, String[] objectNameList, int limit, long startTime, int total, SearchMessageByContentAndObjectNameListener listener);

    protected native Message[] SearchMessageByContentForChannel(String targetId, int conversationType, String[] channelIds, String keyword, int limit, long sentTime);

    protected native Message[] SearchMessageByTimestampWithAllChannel(String targetId, int categoryId, String keyword, long startTime, long endTime, int offset, int limit);

    protected native SearchMessageResult SearchMessageSync(ConversationQueryParam[] conversationQueryParams, SearchMessageParam params);

    protected native Message[] SearchMessageWithAllChannel(String targetId, int categoryId, String keyword, int count, long timestamp);

    protected native Message[] SearchMessages(String targetId, int categoryId, String keyword, int count, long timestamp, String channelId);

    protected native Message[] SearchMessagesByTimestamp(String targetId, int categoryId, String keyword, long startTime, long endTime, int offset, int limit, String channelId);

    protected native Message[] SearchMessagesByUser(String targetId, int categoryId, String userId, int count, long timestamp, String channelId);

    protected native void SendMessage(String targetId, int categoryId, int transferType, String objectName, byte[] message, PushConfig profile, long messageId, String[] userIds, PublishAckListener callback, boolean mention, boolean disableNotification, boolean supportExtension, String extMsg, String channelId, boolean disableUpdateLastMessage, boolean needReceipt);

    protected native void SendMessageReadReceipt(int conversationType, String targetId, String channelId, String startMsgUid, String endMsgUid, PublishAckListener callback);

    protected native void SendRTCHeartbeat(String[] roomId, int timeout);

    protected native int SendRTCSignaling(String roomId, String signalingName, boolean isQuery, byte[] pbBuffer, int timeout, RTCSignalingCallback callback);

    protected native int SendReadReceiptByReadReceiptType(int type, String targetId, String channelId, int readType, String[] messageUIds, OperationCallback callback);

    protected native void SendReadReceiptMessage(String groupId, String channelId, String[] msgUId, PublishAckListener callback);

    protected native void SendUltraGroupOperateStatus(String targetId, int operateType, PublishAckListener callback, String channelId);

    protected native void SetBlockPush(String targetId, int categoryId, boolean block, PublishAckListener callback, String channelId);

    protected native void SetBlockPushLevel(String targetId, int conversationType, int notifyLevel, PublishAckListener callback, String channelId);

    protected native void SetBlockPushLevelForType(int conversationType, int notifyLevel, PublishAckListener callback);

    protected native void SetBlockPushLevelInBatches(TargetBlockPushItem[] item_array, PublishAckListener callback);

    protected native void SetCallInfo(String targetId, String key, String value, CallInfoCallback callback);

    protected native void SetCallInfoListener(CallInfoListener listener);

    public native void SetChatRoomKV(String roomId, StatusData[] status, StatusNotification notification, SetChatroomKVCallback callback);

    public native void SetChatRoomStatus(String roomId, StatusData statusData, StatusNotification statusNotification, PublishAckListener callback);

    public native void SetChatRoomStatusNotificationListener(StatusNotificationListener listener);

    public native void SetChatroomEventListener(ChatroomEventListener listener);

    public native int SetChatroomPullMessageType(ChatroomMessagePullInfo[] chatroomMessagePullInfos);

    protected native void SetCloudConfig(CloudConfig config);

    protected native void SetConnectionStatusListener(ConnectionStatusListener listener);

    protected native void SetConsoleLogLevel(int level);

    protected native void SetConversationStatusListener(ConversationStatusListener listener);

    protected native void SetConversationToTopForTag(String tagId, String targetId, int categoryId, String channelId, boolean isTop, PublishAckListener callback);

    public native int SetDataBaseLogConfig(int time);

    protected native void SetDefaultBlockPushLevel(String targetId, String channelId, int conversationType, int notifyLevel, PublishAckListener callback);

    protected native int SetDeviceInfo(String manufacturer, String model, String osVersion, String netWork, String netWorkOperator);

    public native int SetDuplicateMessageConfig(int[] conversationTypes, int deduplication_type, boolean enable);

    protected native boolean SetEncryptedConversationInfo(String targetId, String encTargetId, String encRemoteId, String encKey, String encXa, int encStatus);

    protected native int SetEntrustGroupListener(EntrustGroupListener listener);

    protected native int SetEnvironment(boolean isPrivate);

    protected native boolean SetExtraMessageAttribute(String targetId, int type, String msgUId, String extMsg, String channelId);

    protected native int SetFriendAuthPermission(int permission, OperationCallback callback);

    protected native int SetFriendEventListener(FriendEventListener listener);

    protected native int SetFriendInfo(String userId, String remark, Profile[] profile, OperationStringVectorCallback callback);

    protected native void SetGetSearchableWordListener(GetSearchableWordListener listener);

    protected native void SetHeartbeatInterval(int interval, PublishAckListener callback);

    public native void SetInviteStatus(String targetId, int status, PublishAckListener callback);

    protected native void SetLogListener(RCJLogListener listener);

    protected native void SetLogStatus(int level, NativeLogInfoListener listener);

    protected native boolean SetMessageContent(long messageId, byte[] content, String objectName, String searchWord);

    protected native boolean SetMessageDeliverTime(Message[] messageArray);

    protected native boolean SetMessageExtra(long messageId, String value);

    protected native void SetMessageListener(ReceiveMessageListener listener);

    protected native int SetNaviInfo(String info);

    protected native void SetOfflineMessageDuration(String duration, SetOfflineMessageDurationListener listener);

    protected native void SetPushNotificationListener(NativeClient.PushNotificationListener listener);

    protected native void SetPushSetting(int key, String value, SetPushSettingListener setPushSettingListener);

    protected native void SetRTCHeartbeatListener(RTCHeartbeatListener listener);

    protected native void SetRTCRoomEventListener(RTCRoomEventListener listener);

    protected native void SetRTConversationListener(RTConversationListener rtConversationListener);

    protected native int SetReadReceiptListener(ReadReceiptListener listener);

    protected native boolean SetReadStatus(long messageId, int status);

    protected native boolean SetReadTime(long messageId, long timestamp);

    protected native int SetReadTimestamp(String targetId, int categoryId, long time, PublishAckListener callback, String channelId);

    protected native void SetRealTimeLogListener(IRealTimeLogListener listener);

    protected native int SetRobotEventListener(RobotEventListener listener);

    protected native boolean SetSendStatus(long messageId, int status);

    protected native void SetSubscribeEventListener(SubscribeEventListener listener);

    protected native void SetSubscribeStatusListener(UserStatusListener listener);

    protected native boolean SetTextMessageDraft(int conversationType, String targetId, String content, String channelId);

    protected native int SetTranslateEventListener(TranslateEventListener listener);

    protected native void SetUltraGroupEventListener(ReceiveUltraGroupEventListener listener);

    protected native void SetUserData(String ext, PublishAckListener callback);

    protected native int SetUserProfileListener(UserProfileListener listener);

    protected native void SetUserStatus(int status, PublishAckListener callback);

    protected native int SpeechToText(String messageUId, SpeechToTextResultCallback callback);

    public native void SubscribeAccount(String targetId, int categoryId, boolean subscribe, PublishAckListener callback);

    protected native void SubscribeStatus(String[] userIds, PublishAckListener listener);

    protected native void SyncGroups(String[] groupIds, String[] groupNames, PublishAckListener callback);

    protected native int TransferGroup(String groupId, String newOwnerId, boolean quitGroup, QuitGroupConfig config, OperationCallback callback);

    protected native int TranslateMessages(TranslateMessageParam[] messages, TranslateOptions options, OperationCallback callback);

    protected native boolean UpdateConversationInfo(String targetId, int categoryId, String title, String portraitUrl, String channelId);

    protected native void UpdateConversationReadTime(int conversationType, String targetId, String channelId, long readTime, PublishAckListener callback);

    protected native int UpdateConversationStatus(ConversationStatusOperation[] operations, PostQueryCallback callback);

    protected native void UpdateCronUploadTime(String firstTableName, String lastTableName, int lastRecordId, long timestamp);

    protected native int UpdateFavoriteMembers(String groupId, String[] userIds, int type, OperationCallback callback);

    protected native int UpdateGroupAdmins(String groupId, String[] userIds, int type, OperationCallback callback);

    protected native int UpdateGroupInfo(String groupId, Profile[] baseProfile, Profile[] extraProfile, OperationStringVectorCallback callback);

    protected native int UpdateGroupMemberInfo(String groupId, String userId, String nickname, String extra, OperationStringVectorCallback callback);

    protected native int UpdateGroupRemark(String groupId, String remark, int type, OperationCallback callback);

    protected native boolean UpdateMessageForResend(long messageId, int sendStatus, boolean extSupport, String extMsg, byte[] content);

    protected native boolean UpdateMessageReceiptStatus(String targetId, int categoryId, long timestamp, String channelId);

    protected native boolean UpdateReadReceiptRequestInfo(String msgUId, String info);

    protected native int UpdateSpeechToTextVisible(int messageId, boolean visible);

    protected native void UpdateSubscribeStatus(int eventType, int operationType, String[] userIdList, UpdateSubscribeStatusCallback callback, int expiryTime);

    protected native void UpdateUltraGroupMessageExpansion(String targetId, String messageUId, long sentTime, String extMsg, PublishAckListener callback, String channelId);

    protected native int UpdateUserProfile(Profile[] profiles, Profile[] extProfiles, UpdateUserProfileCallback listener);

    protected native int UpdateUserProfilePermission(int permission, PublishAckListener listener);

    protected native void UploadSDKVersion(String version, String appVersion);

    protected native void WriteLog(int type, int level, String tag, long timestamp, String content, boolean writeDb);

    protected native boolean isSubscribeEnabled();

    protected native void sendMessageWithOption(String targetId, int categoryId, int transferType, String objectName, byte[] message, PushConfig profile, long messageId, String[] userIds, PublishAckListener callback, boolean mention, boolean isVoIPPush, boolean isFilterBlackList, boolean disableNotification, boolean supportExtension, String extMsg, String channelId, boolean disableUpdateLastMessage, boolean needReceipt);

    NativeObject() {
    }

    public void init(Context context, String soDir) {
        if (!TextUtils.isEmpty(soDir)) {
            RLog.d(TAG, "loading soDir" + soDir);
            try {
                LoadLibraryUtil.installNativeLibraryPath(context.getApplicationContext().getClassLoader(), soDir);
            } catch (Throwable th) {
                RLog.e(TAG, "load so:", th);
            }
        }
        ReLinker.log(new ReLinker.Logger() { // from class: io.rong.imlib.NativeObject$$ExternalSyntheticLambda1
            @Override // io.rong.imlib.relinker.ReLinker.Logger
            public final void log(String str) {
                RLog.d(NativeObject.TAG, "load RongIMLib:" + str);
            }
        }).recursively().loadLibrary(context.getApplicationContext(), "RongIMLib");
        soLoadFinished = true;
    }

    public boolean isSoLoadFinished() {
        return soLoadFinished;
    }

    protected int ping() {
        return EnvironmentChangeNotify(105);
    }

    protected void networkUnavailable() {
        EnvironmentChangeNotify(101);
    }

    protected void sdkBackgroundChanged(boolean isInBackground) {
        if (isInBackground) {
            EnvironmentChangeNotify(102);
        } else {
            EnvironmentChangeNotify(103);
        }
    }

    public static class ReadReceipt {
        private long receiptTime;
        private String userId;

        public String getUserId() {
            return this.userId;
        }

        public void setUserId(String userId) {
            this.userId = userId;
        }

        public long getReceiptTime() {
            return this.receiptTime;
        }

        public void setReceiptTime(long receiptTime) {
            this.receiptTime = receiptTime;
        }
    }

    public static class ChatroomInfo {
        long createTime;
        boolean isAllChatroomBanned;
        boolean isCurrentChatroomBanned;
        boolean isCurrentChatroomInBannedWhitelist;
        boolean isCurrentUserBanned;
        long joinTime;
        int memberCount;

        public long getCreateTime() {
            return this.createTime;
        }

        public void setCreateTime(long createTime) {
            this.createTime = createTime;
        }

        public int getMemberCount() {
            return this.memberCount;
        }

        public void setMemberCount(int memberCount) {
            this.memberCount = memberCount;
        }

        public boolean isAllChatroomBanned() {
            return this.isAllChatroomBanned;
        }

        public void setAllChatroomBanned(boolean isAllChatroomBanned) {
            this.isAllChatroomBanned = isAllChatroomBanned;
        }

        public boolean isCurrentUserBanned() {
            return this.isCurrentUserBanned;
        }

        public void setCurrentUserBanned(boolean isCurrentUserBanned) {
            this.isCurrentUserBanned = isCurrentUserBanned;
        }

        public boolean isCurrentChatroomBanned() {
            return this.isCurrentChatroomBanned;
        }

        public void setCurrentChatroomBanned(boolean isCurrentChatroomBanned) {
            this.isCurrentChatroomBanned = isCurrentChatroomBanned;
        }

        public boolean isCurrentChatroomInBannedWhitelist() {
            return this.isCurrentChatroomInBannedWhitelist;
        }

        public void setCurrentChatroomInBannedWhitelist(boolean isCurrentChatroomInBannedWhitelist) {
            this.isCurrentChatroomInBannedWhitelist = isCurrentChatroomInBannedWhitelist;
        }

        public long getJoinTime() {
            return this.joinTime;
        }

        public void setJoinTime(long joinTime) {
            this.joinTime = joinTime;
        }
    }

    public static class ChatroomMessagePullInfo {
        private int pullType;
        private String roomId;

        public ChatroomMessagePullInfo() {
        }

        public ChatroomMessagePullInfo(String roomId, int pullType) {
            this.roomId = roomId;
            this.pullType = pullType;
        }

        public String getRoomId() {
            return this.roomId;
        }

        public void setRoomId(String roomId) {
            this.roomId = roomId;
        }

        public int getPullType() {
            return this.pullType;
        }

        public void setPullType(int pullType) {
            this.pullType = pullType;
        }
    }

    public static class MsgUidInfo {
        private int count;
        private String msgUid;
        private long timestamp;

        public String getMsgUid() {
            return this.msgUid;
        }

        public void setMsgUid(String msgUid) {
            this.msgUid = msgUid;
        }

        public int getCount() {
            return this.count;
        }

        public void setCount(int count) {
            this.count = count;
        }

        public long getTimestamp() {
            return this.timestamp;
        }

        public void setTimestamp(long timestamp) {
            this.timestamp = timestamp;
        }
    }

    public static class Message {
        private String UId;
        private String channelId;
        private byte[] content;
        private String contentRecognition;
        private int conversationType;
        private String convertExt;
        private String[] directedUsers;
        private boolean disableNotification;
        private boolean disablePushTitle;
        private boolean disableUpdateLastMessage;
        private String editContent;
        private int editStatus;
        private long editTime;
        private String extMsg;
        private boolean extSupport;
        private String extra;
        private boolean forcePushDetail;
        private String groupReadReceiptInfoV2;
        private boolean hasChanged;
        private boolean hasMoreMsg;
        private String imageUrl;
        private boolean isOffLine;
        private boolean messageDirection;
        private long messageId;
        private boolean needReceipt;
        private String objectName;
        private String pushConfig;
        private String pushContent;
        private String pushId;
        private String pushTemplateId;
        private String pushTitle;
        private int quotedMsgStatus;
        private String readReceiptInfo;
        private int readStatus;
        private long readTime;
        private long receivedTime;
        private boolean sendReceipt;
        private String senderUserId;
        private int sentStatus;
        private long sentTime;
        private String targetId;

        public Message(JSONObject jsonObj) {
            this.conversationType = jsonObj.optInt("conversation_category");
            this.targetId = jsonObj.optString("target_id");
            this.channelId = jsonObj.optString("channel_id");
            this.messageId = jsonObj.optLong(TtmlNode.ATTR_ID);
            this.messageDirection = jsonObj.optBoolean("message_direction");
            this.senderUserId = jsonObj.optString("sender_user_id");
            this.readStatus = jsonObj.optInt("read_status");
            this.sentStatus = jsonObj.optInt("send_status");
            this.receivedTime = jsonObj.optLong("receive_time");
            this.sentTime = jsonObj.optLong("send_time");
            this.objectName = jsonObj.optString("object_name");
            this.content = jsonObj.optString("content").getBytes();
            this.contentRecognition = jsonObj.optString("contentRecognition");
            this.extra = jsonObj.optString("extra");
            this.pushContent = jsonObj.optString("push");
            this.extSupport = jsonObj.optBoolean("ext_support");
            this.extMsg = jsonObj.optString("ext_msg");
            this.disablePushTitle = jsonObj.optBoolean("disable_push_title");
            this.forcePushDetail = jsonObj.optBoolean("force_push_detail");
            this.pushTitle = jsonObj.optString("push_title");
            this.pushId = jsonObj.optString("push_id");
            this.pushConfig = jsonObj.optString("push_config");
            this.pushTemplateId = jsonObj.optString("push_template_id");
            this.imageUrl = jsonObj.optString("image_url");
            this.hasMoreMsg = jsonObj.optBoolean("has_more_msg");
            this.hasChanged = jsonObj.optBoolean("has_changed");
            this.disableUpdateLastMessage = jsonObj.optBoolean("disable_update_last_message");
            this.editTime = jsonObj.optLong("edit_time", 0L);
            this.editContent = jsonObj.optString("edit_content_");
            this.editStatus = jsonObj.optInt("edit_status_");
            this.quotedMsgStatus = jsonObj.optInt("quoted_msg_status_");
        }

        public Message() {
        }

        public String getUId() {
            return this.UId;
        }

        public void setUId(String UId) {
            this.UId = UId;
        }

        public String getPushContent() {
            return this.pushContent;
        }

        public void setPushContent(String pushContent) {
            this.pushContent = pushContent;
        }

        public int getConversationType() {
            return this.conversationType;
        }

        public void setConversationType(int conversationType) {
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

        public long getMessageId() {
            return this.messageId;
        }

        public void setMessageId(long messageId) {
            this.messageId = messageId;
        }

        public boolean getMessageDirection() {
            return this.messageDirection;
        }

        public void setMessageDirection(boolean messageDirection) {
            this.messageDirection = messageDirection;
        }

        public int getReadStatus() {
            return this.readStatus;
        }

        public void setReadStatus(int readStatus) {
            this.readStatus = readStatus;
        }

        public int getSentStatus() {
            return this.sentStatus;
        }

        public void setSentStatus(int sentStatus) {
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

        public byte[] getContent() {
            return this.content;
        }

        public void setContent(byte[] content) {
            this.content = content;
        }

        public String getContentRecognition() {
            return this.contentRecognition;
        }

        public void setContentRecognition(String contentRecognition) {
            this.contentRecognition = contentRecognition;
        }

        public String getConvertExt() {
            return this.convertExt;
        }

        public void setConvertExt(String convertExt) {
            this.convertExt = convertExt;
        }

        public String getExtra() {
            return this.extra;
        }

        public void setExtra(String extra) {
            this.extra = extra;
        }

        public String getSenderUserId() {
            return this.senderUserId;
        }

        public void setSenderUserId(String senderUserId) {
            this.senderUserId = senderUserId;
        }

        public long getEditTime() {
            return this.editTime;
        }

        public void setEditTime(long editTime) {
            this.editTime = editTime;
        }

        public String getEditContent() {
            return this.editContent;
        }

        public void setEditContent(String editContent) {
            this.editContent = editContent;
        }

        public int getEditStatus() {
            return this.editStatus;
        }

        public void setEditStatus(int ditStatus) {
            this.editStatus = ditStatus;
        }

        public int getQuotedMessageStatus() {
            return this.quotedMsgStatus;
        }

        public void setQuotedMessageStatus(int quotedMsgStatus) {
            this.quotedMsgStatus = quotedMsgStatus;
        }

        public String getReadReceiptInfo() {
            if (NativeClient.getInstance().getCachedReadReceiptVersion() == 0) {
                return this.readReceiptInfo;
            }
            return null;
        }

        public void setReadReceiptInfo(String readReceiptInfo) {
            this.readReceiptInfo = readReceiptInfo;
        }

        public String getGroupReadReceiptInfoV2() {
            this.groupReadReceiptInfoV2 = this.readReceiptInfo != null ? new String(this.readReceiptInfo) : null;
            int cachedReadReceiptVersion = NativeClient.getInstance().getCachedReadReceiptVersion();
            if (cachedReadReceiptVersion == 1 || cachedReadReceiptVersion == 3) {
                return this.groupReadReceiptInfoV2;
            }
            return null;
        }

        public void setGroupReadReceiptInfoV2(String groupReadReceiptInfoV2) {
            this.groupReadReceiptInfoV2 = groupReadReceiptInfoV2;
        }

        public boolean isOffLine() {
            return this.isOffLine;
        }

        public void setOffLine(boolean offLine) {
            this.isOffLine = offLine;
        }

        public boolean isDisableNotification() {
            return this.disableNotification;
        }

        public void setDisableNotification(boolean disableNotification) {
            this.disableNotification = disableNotification;
        }

        public boolean isExtSupport() {
            return this.extSupport;
        }

        public void setExtSupport(boolean extSupport) {
            this.extSupport = extSupport;
        }

        public String getExtMsg() {
            return this.extMsg;
        }

        public void setExtMsg(String extMsg) {
            this.extMsg = extMsg;
        }

        public boolean isDisablePushTitle() {
            return this.disablePushTitle;
        }

        public void setDisablePushTitle(boolean disablePushTitle) {
            this.disablePushTitle = disablePushTitle;
        }

        public boolean isForcePushDetail() {
            return this.forcePushDetail;
        }

        public void setForcePushDetail(boolean forcePushDetail) {
            this.forcePushDetail = forcePushDetail;
        }

        public String getPushTitle() {
            return this.pushTitle;
        }

        public void setPushTitle(String pushTitle) {
            this.pushTitle = pushTitle;
        }

        public String getPushId() {
            return this.pushId;
        }

        public void setPushId(String pushId) {
            this.pushId = pushId;
        }

        public String getPushConfig() {
            return this.pushConfig;
        }

        public void setPushConfig(String pushConfig) {
            this.pushConfig = pushConfig;
        }

        public String getPushTemplateId() {
            return this.pushTemplateId;
        }

        public void setPushTemplateId(String pushTemplateId) {
            this.pushTemplateId = pushTemplateId;
        }

        public String getImageUrl() {
            return this.imageUrl;
        }

        public void setImageUrl(String imageUrl) {
            this.imageUrl = imageUrl;
        }

        public boolean isHasMoreMsg() {
            return this.hasMoreMsg;
        }

        public void setHasMoreMsg(boolean hasMoreMsg) {
            this.hasMoreMsg = hasMoreMsg;
        }

        public boolean isHasChanged() {
            return this.hasChanged;
        }

        public void setHasChanged(boolean hasChanged) {
            this.hasChanged = hasChanged;
        }

        public String[] getDirectedUsers() {
            return this.directedUsers;
        }

        public void setDirectedUsers(String[] directedUsers) {
            this.directedUsers = directedUsers;
        }

        public boolean getDisableUpdateLastMessage() {
            return this.disableUpdateLastMessage;
        }

        public void setDisableUpdateLastMessage(boolean disableUpdateLastMessage) {
            this.disableUpdateLastMessage = disableUpdateLastMessage;
        }

        public void setNeedReceipt(boolean needReceipt) {
            this.needReceipt = needReceipt;
        }

        public void setSendReceipt(boolean sendReceipt) {
            this.sendReceipt = sendReceipt;
        }

        public boolean isNeedReceipt() {
            return this.needReceipt;
        }

        public boolean isSendReceipt() {
            return this.sendReceipt;
        }
    }

    public static class UserInfo {
        private String accountExtra;
        private int categoryId;
        private long joinTime;
        private String url;
        private String userId;
        private String userName;

        public String getUserId() {
            return this.userId;
        }

        public void setUserId(String userId) {
            this.userId = userId;
        }

        public int getCategoryId() {
            return this.categoryId;
        }

        public void setCategoryId(int categoryId) {
            this.categoryId = categoryId;
        }

        public String getUserName() {
            return this.userName;
        }

        public void setUserName(String userName) {
            this.userName = userName;
        }

        public String getUrl() {
            return this.url;
        }

        public void setUrl(String url) {
            this.url = url;
        }

        public String getAccountExtra() {
            return this.accountExtra;
        }

        public void setAccountExtra(String accountExtra) {
            this.accountExtra = accountExtra;
        }

        public long getJoinTime() {
            return this.joinTime;
        }

        public void setJoinTime(long joinTime) {
            this.joinTime = joinTime;
        }
    }

    public static class Conversation {
        private String channelId;
        private int channelType;
        private String conversationTitle;
        private int conversationType;
        private String draft;
        private EntrustInfo entrustInfo;
        private long firstUnreadMsgSendTime;
        private boolean hasChanged;
        private boolean hasMoreMsg;
        private boolean includeRobot;
        private boolean isOffLine;
        private boolean isTop;
        private boolean isTopForTag;
        private long lastTime;
        private int matchCount;
        private int mentionCount;
        private int mentionMeCount;
        private Message message;
        private String messageContent;
        private String metadata;
        private String portraitUrl;
        private int pushLevel;
        private long readTime;
        private int receiveStatus;
        private String senderName;
        private String targetId;
        private int translateStrategy;
        private int unreadMessageCount;
        private String userId;
        private String userName;
        private String userPortrait;

        public Conversation(String jsonObj) {
        }

        public Conversation() {
        }

        public int getMatchCount() {
            return this.matchCount;
        }

        public void setMatchCount(int matchCount) {
            this.matchCount = matchCount;
        }

        public void setIsTop(boolean isTop) {
            this.isTop = isTop;
        }

        public int getConversationType() {
            return this.conversationType;
        }

        public void setConversationType(int conversationType) {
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

        public void setConversationTitle(byte[] conversationTitle) {
            this.conversationTitle = new String(conversationTitle);
        }

        public boolean isTop() {
            return this.isTop;
        }

        public void setTop(boolean isTop) {
            this.isTop = isTop;
        }

        public void setTopForTag(boolean isTopForTag) {
            this.isTopForTag = isTopForTag;
        }

        public boolean isTopForTag() {
            return this.isTopForTag;
        }

        public String getDraft() {
            return this.draft;
        }

        public void setDraft(String draft) {
            this.draft = draft;
        }

        public int getUnreadMessageCount() {
            return this.unreadMessageCount;
        }

        public void setUnreadMessageCount(int unreadMessageCount) {
            this.unreadMessageCount = unreadMessageCount;
        }

        public int getReceiveStatus() {
            return this.receiveStatus;
        }

        public void setReceiveStatus(int receiveStatus) {
            this.receiveStatus = receiveStatus;
        }

        public String getSenderName() {
            return this.senderName;
        }

        public void setSenderName(String senderName) {
            this.senderName = senderName;
        }

        public String getMessageContent() {
            return this.messageContent;
        }

        public void setMessageContent(String messageContent) {
            this.messageContent = messageContent;
        }

        public int getPushLevel() {
            return this.pushLevel;
        }

        public void setPushLevel(int pushLevel) {
            this.pushLevel = pushLevel;
        }

        public long getLastTime() {
            return this.lastTime;
        }

        public void setLastTime(long lastTime) {
            this.lastTime = lastTime;
        }

        public String getUserId() {
            return this.userId;
        }

        public void setUserId(String userId) {
            this.userId = userId;
        }

        public String getUserName() {
            return this.userName;
        }

        public void setUserName(String userName) {
            this.userName = userName;
        }

        public String getUserPortrait() {
            return this.userPortrait;
        }

        public void setUserPortrait(String userPortrait) {
            this.userPortrait = userPortrait;
        }

        public String getPortraitUrl() {
            return this.portraitUrl;
        }

        public void setPortraitUrl(String portraitUrl) {
            this.portraitUrl = portraitUrl;
        }

        public int getMentionCount() {
            return this.mentionCount;
        }

        public void setMentionCount(int mentionCount) {
            this.mentionCount = mentionCount;
        }

        public int getMentionMeCount() {
            return this.mentionMeCount;
        }

        void setMentionMeCount(int mentionMeCount) {
            this.mentionMeCount = mentionMeCount;
        }

        public boolean isOffLine() {
            return this.isOffLine;
        }

        public void setOffLine(boolean offLine) {
            this.isOffLine = offLine;
        }

        public long getReadTime() {
            return this.readTime;
        }

        public void setReadTime(long readTime) {
            this.readTime = readTime;
        }

        public boolean isHasMoreMsg() {
            return this.hasMoreMsg;
        }

        public void setHasMoreMsg(boolean hasMoreMsg) {
            this.hasMoreMsg = hasMoreMsg;
        }

        public boolean isHasChanged() {
            return this.hasChanged;
        }

        public void setHasChanged(boolean hasChanged) {
            this.hasChanged = hasChanged;
        }

        public int getChannelType() {
            return this.channelType;
        }

        public void setChannelType(int channelType) {
            this.channelType = channelType;
        }

        public void setFirstUnreadMsgSendTime(long firstUnreadMsgSendTime) {
            this.firstUnreadMsgSendTime = firstUnreadMsgSendTime;
        }

        public long getFirstUnreadMsgSendTime() {
            return this.firstUnreadMsgSendTime;
        }

        public Message getMessage() {
            return this.message;
        }

        public void setMessage(Message message) {
            this.message = message;
        }

        public int getTranslateStrategy() {
            return this.translateStrategy;
        }

        public void setTranslateStrategy(int translateStrategy) {
            this.translateStrategy = translateStrategy;
        }

        public String getMetadata() {
            return this.metadata;
        }

        public void setMetadata(String metadata) {
            this.metadata = metadata;
        }

        public boolean isIncludeRobot() {
            return this.includeRobot;
        }

        public void setIncludeRobot(boolean includeRobot) {
            this.includeRobot = includeRobot;
        }

        public EntrustInfo getEntrustInfo() {
            return this.entrustInfo;
        }

        public void setEntrustInfo(EntrustInfo entrustInfo) {
            this.entrustInfo = entrustInfo;
        }
    }

    public static class EntrustInfo {
        private String name;
        private String portraitUrl;

        public String getName() {
            return this.name;
        }

        public void setName(String name) {
            this.name = name;
        }

        public String getPortraitUrl() {
            return this.portraitUrl;
        }

        public void setPortraitUrl(String portraitUrl) {
            this.portraitUrl = portraitUrl;
        }
    }

    public static class DiscussionInfo {
        private String adminId;
        private String discussionId;
        private String discussionName;
        private int inviteStatus;
        private String userIds;

        public String getDiscussionId() {
            return this.discussionId;
        }

        public void setDiscussionId(String discussionId) {
            this.discussionId = discussionId;
        }

        public String getDiscussionName() {
            return this.discussionName;
        }

        public void setDiscussionName(byte[] data) {
            this.discussionName = new String(data);
        }

        public String getAdminId() {
            return this.adminId;
        }

        public void setAdminId(String adminId) {
            this.adminId = adminId;
        }

        public String getUserIds() {
            return this.userIds;
        }

        public void setUserIds(String userIds) {
            this.userIds = userIds;
        }

        public int getInviteStatus() {
            return this.inviteStatus;
        }

        public void setInviteStatus(int inviteStatus) {
            this.inviteStatus = inviteStatus;
        }
    }

    public static class ConversationTag {
        private int conversationCount;
        private long createTime;
        private String tagId;
        private String tagName;
        boolean toTop;

        public String getTagId() {
            return this.tagId;
        }

        public void setTagId(String tagId) {
            this.tagId = tagId;
        }

        public String getTagName() {
            return this.tagName;
        }

        public void setTagName(String tagName) {
            this.tagName = tagName;
        }

        public long getCreateTime() {
            return this.createTime;
        }

        public void setCreateTime(long createTime) {
            this.createTime = createTime;
        }

        public int getConversationCount() {
            return this.conversationCount;
        }

        public void setConversationCount(int conversationCount) {
            this.conversationCount = conversationCount;
        }

        public boolean isToTop() {
            return this.toTop;
        }

        public void setToTop(boolean toTop) {
            this.toTop = toTop;
        }
    }

    public static class AccountInfo {
        private byte[] accountId;
        private byte[] accountName;
        private int accountType;
        private byte[] accountUri;
        private byte[] extra;

        public byte[] getAccountId() {
            return this.accountId;
        }

        public void setAccountId(byte[] accountId) {
            this.accountId = accountId;
        }

        public byte[] getAccountName() {
            return this.accountName;
        }

        public void setAccountName(byte[] accountName) {
            this.accountName = accountName;
        }

        public byte[] getAccountUri() {
            return this.accountUri;
        }

        public void setAccountUri(byte[] accountUri) {
            this.accountUri = accountUri;
        }

        public byte[] getExtra() {
            return this.extra;
        }

        public void setExtra(byte[] extra) {
            this.extra = extra;
        }

        public int getAccountType() {
            return this.accountType;
        }

        public void setAccountType(int accountType) {
            this.accountType = accountType;
        }
    }

    public static class ReceiptInfo {
        private byte[] targetId;
        private long timestamp;

        public byte[] getTargetId() {
            return this.targetId;
        }

        public void setTargetId(byte[] targetId) {
            this.targetId = targetId;
        }

        public long getTimestamp() {
            return this.timestamp;
        }

        public void setTimestamp(long timestamp) {
            this.timestamp = timestamp;
        }
    }

    public static class ConnectionEntry {
        private String connectIP;
        private int dnsDuration;
        private int duration;
        private String host;
        private int index;
        private boolean isQuic;
        private int netType;
        private int port;
        private boolean race;
        private int weight;
        private int error = -1;
        private int mode = 1;

        public String getHost() {
            return this.host;
        }

        public void setHost(String host) {
            this.host = host;
        }

        public int getPort() {
            return this.port;
        }

        public void setPort(int port) {
            this.port = port;
        }

        public int getNetType() {
            return this.netType;
        }

        public void setNetType(int netType) {
            this.netType = netType;
        }

        public int getDuration() {
            return this.duration;
        }

        public void setDuration(int duration) {
            this.duration = duration;
        }

        public int getError() {
            return this.error;
        }

        public void setError(int error) {
            this.error = error;
        }

        public int getDnsDuration() {
            return this.dnsDuration;
        }

        public void setDnsDuration(int dnsDuration) {
            this.dnsDuration = dnsDuration;
        }

        public String getConnectIP() {
            return this.connectIP;
        }

        public void setConnectIP(String connectIP) {
            this.connectIP = connectIP;
        }

        public int getMode() {
            return this.mode;
        }

        public void setMode(int mode) {
            this.mode = mode;
        }

        public int getWeight() {
            return this.weight;
        }

        public void setWeight(int weight) {
            this.weight = weight;
        }

        public int getIndex() {
            return this.index;
        }

        public void setIndex(int index) {
            this.index = index;
        }

        public boolean isQuic() {
            return this.isQuic;
        }

        public void setIsQuic(boolean quic) {
            this.isQuic = quic;
        }

        public boolean isRace() {
            return this.race;
        }

        public void setRace(boolean race) {
            this.race = race;
        }

        public int hashCode() {
            String str = this.host;
            return ((str != null ? str.hashCode() : 0) * 31) + this.port;
        }

        public boolean equals(Object o) {
            if (this == o) {
                return true;
            }
            if (o == null || getClass() != o.getClass()) {
                return false;
            }
            ConnectionEntry connectionEntry = (ConnectionEntry) o;
            if (this.port != connectionEntry.port) {
                return false;
            }
            String str = this.host;
            String str2 = connectionEntry.host;
            return str != null ? str.equals(str2) : str2 == null;
        }

        public String toString() {
            return "ConnectionEntry{host='" + this.host + "', port=" + this.port + ", netType=" + this.netType + ", duration=" + this.duration + ", error=" + this.error + ", dnsDuration=" + this.dnsDuration + ", connectIP='" + this.connectIP + "', mode='" + this.mode + "', weight='" + this.weight + "', index=" + this.index + '}';
        }
    }

    public static class ConnectProfile {
        boolean apiReconnect;
        boolean callPlusEnabled;
        String cid;
        String clientIp;
        String context;
        int enableChatroomGzip;
        boolean enableNtfChangeToOptClient;
        int eventDriven;
        int groupMessageLimit;
        int heartbeat;
        String identification;
        int ipType;
        boolean ipv6Preferred;
        boolean isAntiEnabled;
        boolean isBackupCorruptedDb;
        boolean isEnableServerDriveUnread;
        boolean isSubscribeEnabled;
        boolean isUserProfileEnabled;
        boolean kvStorageOpened;
        boolean msgShortagesEnabled;
        String proxyHost;
        String proxyName;
        String proxyPassword;
        int proxyPort;
        int proxyType = 0;
        boolean publicService;
        boolean pushSetting;
        boolean sdkReconnect;
        int sessionConfig;
        int sessionExpiry;
        int subDriven;
        String tagBlacklist;
        String tokenExt;
        boolean ultraGroupEnabled;

        public String getTokenExt() {
            return this.tokenExt;
        }

        public void setTokenExt(String tokenExt) {
            this.tokenExt = tokenExt;
        }

        public boolean isApiReconnect() {
            return this.apiReconnect;
        }

        public void setApiReconnect(boolean apiReconnect) {
            this.apiReconnect = apiReconnect;
        }

        public boolean isKvStorageOpened() {
            return this.kvStorageOpened;
        }

        public void setKvStorageOpened(boolean kvStorageOpened) {
            this.kvStorageOpened = kvStorageOpened;
        }

        public boolean isIpv6Preferred() {
            return this.ipv6Preferred;
        }

        public void setIpv6Preferred(boolean ipv6Preferred) {
            this.ipv6Preferred = ipv6Preferred;
        }

        public boolean isPublicService() {
            return this.publicService;
        }

        public void setPublicService(boolean publicService) {
            this.publicService = publicService;
        }

        public boolean isPushSetting() {
            return this.pushSetting;
        }

        public void setPushSetting(boolean pushSetting) {
            this.pushSetting = pushSetting;
        }

        public boolean isSdkReconnect() {
            return this.sdkReconnect;
        }

        public void setSdkReconnect(boolean sdkReconnect) {
            this.sdkReconnect = sdkReconnect;
        }

        public int getGroupMessageLimit() {
            return this.groupMessageLimit;
        }

        public void setGroupMessageLimit(int groupMessageLimit) {
            this.groupMessageLimit = groupMessageLimit;
        }

        public String getClientIp() {
            return this.clientIp;
        }

        public void setClientIp(String clientIp) {
            this.clientIp = clientIp;
        }

        public String getIdentification() {
            return this.identification;
        }

        public void setIdentification(String identification) {
            this.identification = identification;
        }

        public boolean isBackupCorruptedDb() {
            return this.isBackupCorruptedDb;
        }

        public void setBackupCorruptedDb(boolean backupCorruptedDb) {
            this.isBackupCorruptedDb = backupCorruptedDb;
        }

        public boolean getEnableServerDriveUnread() {
            return this.isEnableServerDriveUnread;
        }

        public void setEnableServerDriveUnread(boolean enableServerDriveUnread) {
            this.isEnableServerDriveUnread = enableServerDriveUnread;
        }

        public int getIpType() {
            return this.ipType;
        }

        public void setIpType(int ipType) {
            this.ipType = ipType;
        }

        public int getSessionConfig() {
            return this.sessionConfig;
        }

        public void setSessionConfig(int sessionConfig) {
            this.sessionConfig = sessionConfig;
        }

        public int getSessionExpiry() {
            return this.sessionExpiry;
        }

        public void setSessionExpiry(int sessionExpiry) {
            this.sessionExpiry = sessionExpiry;
        }

        public boolean isAntiEnabled() {
            return this.isAntiEnabled;
        }

        public void setAntiEnabled(boolean antiEnabled) {
            this.isAntiEnabled = antiEnabled;
        }

        public boolean isMsgShortagesEnabled() {
            return this.msgShortagesEnabled;
        }

        public void setMsgShortagesEnabled(boolean msgShortagesEnabled) {
            this.msgShortagesEnabled = msgShortagesEnabled;
        }

        public boolean isUltraGroupEnabled() {
            return this.ultraGroupEnabled;
        }

        public void setUltraGroupEnabled(boolean ultraGroupEnabled) {
            this.ultraGroupEnabled = ultraGroupEnabled;
        }

        public int getHeartbeat() {
            return this.heartbeat;
        }

        public void setHeartbeat(int heartbeat) {
            this.heartbeat = heartbeat;
        }

        public String getProxyName() {
            return this.proxyName;
        }

        public void setProxyName(String proxyName) {
            this.proxyName = proxyName;
        }

        public String getProxyPassword() {
            return this.proxyPassword;
        }

        public void setProxyPassword(String proxyPassword) {
            this.proxyPassword = proxyPassword;
        }

        public String getProxyHost() {
            return this.proxyHost;
        }

        public void setProxyHost(String proxyHost) {
            this.proxyHost = proxyHost;
        }

        public int getProxyPort() {
            return this.proxyPort;
        }

        public void setProxyPort(int proxyPort) {
            this.proxyPort = proxyPort;
        }

        public int getProxyType() {
            return this.proxyType;
        }

        public void setProxyType(int proxyType) {
            this.proxyType = proxyType;
        }

        public String getContext() {
            return this.context;
        }

        public void setContext(String context) {
            this.context = context;
        }

        public String getCID() {
            return this.cid;
        }

        public void setCID(String cid) {
            this.cid = cid;
        }

        public boolean isCallPlusEnabled() {
            return this.callPlusEnabled;
        }

        public void setCallPlusEnabled(boolean callPlusEnabled) {
            this.callPlusEnabled = callPlusEnabled;
        }

        public String getTagBlacklist() {
            return this.tagBlacklist;
        }

        public void setTagBlacklist(String tagBlacklist) {
            this.tagBlacklist = tagBlacklist;
        }

        public boolean isSubscribeEnabled() {
            return this.isSubscribeEnabled;
        }

        public void setSubscribeEnabled(boolean subscribeEnabled) {
            this.isSubscribeEnabled = subscribeEnabled;
        }

        public int getSubDriven() {
            return this.subDriven;
        }

        public void setSubDriven(int subDriven) {
            this.subDriven = subDriven;
        }

        public boolean getUserProfile() {
            return this.isUserProfileEnabled;
        }

        public void setUserProfileEnabled(boolean userProfileEnabled) {
            this.isUserProfileEnabled = userProfileEnabled;
        }

        public int getEventDriven() {
            return this.eventDriven;
        }

        public void setEventDriven(int eventDriven) {
            this.eventDriven = eventDriven;
        }

        public boolean getEnableNtfChangeToOptClient() {
            return this.enableNtfChangeToOptClient;
        }

        public void setEnableNtfChangeToOptClient(boolean enableNtfChangeToOptClient) {
            this.enableNtfChangeToOptClient = enableNtfChangeToOptClient;
        }

        public int getEnableChatroomGzip() {
            return this.enableChatroomGzip;
        }

        public void setEnableChatroomGzip(int enableChatroomGzip) {
            this.enableChatroomGzip = enableChatroomGzip;
        }
    }

    public static class StatusData {
        boolean autoDelete;
        String key;
        boolean overwrite;
        String value;

        public String getKey() {
            return this.key;
        }

        public void setKey(String key) {
            this.key = key;
        }

        public String getValue() {
            return this.value;
        }

        public void setValue(String value) {
            this.value = value;
        }

        public boolean isAutoDelete() {
            return this.autoDelete;
        }

        public void setAutoDelete(boolean autoDelete) {
            this.autoDelete = autoDelete;
        }

        public boolean isOverwrite() {
            return this.overwrite;
        }

        public void setOverwrite(boolean overwrite) {
            this.overwrite = overwrite;
        }
    }

    public static class StatusNotification {
        int attributeFlag;
        int conversationType;
        String messageContent;
        boolean notifyAll;
        String objectName;

        public boolean isNotifyAll() {
            return this.notifyAll;
        }

        public void setNotifyAll(boolean notifyAll) {
            this.notifyAll = notifyAll;
        }

        public int getConversationType() {
            return this.conversationType;
        }

        public void setConversationType(int conversationType) {
            this.conversationType = conversationType;
        }

        public int getAttributeFlag() {
            return this.attributeFlag;
        }

        public void setAttributeFlag(int attributeFlag) {
            this.attributeFlag = attributeFlag;
        }

        public String getObjectName() {
            return this.objectName;
        }

        public void setObjectName(String objectName) {
            this.objectName = objectName;
        }

        public String getMessageContent() {
            return this.messageContent;
        }

        public void setMessageContent(String messageContent) {
            this.messageContent = messageContent;
        }
    }

    public static class PushConfig {
        private String channelConfig;
        private boolean disablePushTitle;
        private boolean forceShowDetailContent;
        private String imageUrl;
        private String notificationId;
        private String pushContent;
        private String pushData;
        private String pushTitle;
        private String templateId;

        public String getNotificationId() {
            return this.notificationId;
        }

        public void setNotificationId(String notificationId) {
            this.notificationId = notificationId;
        }

        public boolean isDisablePushTitle() {
            return this.disablePushTitle;
        }

        public void setDisablePushTitle(boolean disablePushTitle) {
            this.disablePushTitle = disablePushTitle;
        }

        public String getPushTitle() {
            return this.pushTitle;
        }

        public void setPushTitle(String pushTitle) {
            this.pushTitle = pushTitle;
        }

        public String getPushContent() {
            return this.pushContent;
        }

        public void setPushContent(String pushContent) {
            this.pushContent = pushContent;
        }

        public String getPushData() {
            return this.pushData;
        }

        public void setPushData(String pushData) {
            this.pushData = pushData;
        }

        public boolean isForceShowDetailContent() {
            return this.forceShowDetailContent;
        }

        public void setForceShowDetailContent(boolean forceShowDetailContent) {
            this.forceShowDetailContent = forceShowDetailContent;
        }

        public String getChannelConfig() {
            return this.channelConfig;
        }

        public void setChannelConfig(String channelConfig) {
            this.channelConfig = channelConfig;
        }

        public String getTemplateId() {
            return this.templateId;
        }

        public void setTemplateId(String templateId) {
            this.templateId = templateId;
        }

        public String getImageUrl() {
            return this.imageUrl;
        }

        public void setImageUrl(String imageUrl) {
            this.imageUrl = imageUrl;
        }
    }

    public static class TranslationInfo {
        long messageId;
        String targetLanguage;
        String text;

        public long getMessageId() {
            return this.messageId;
        }

        public void setMessageId(long messageId) {
            this.messageId = messageId;
        }

        public String getText() {
            return this.text;
        }

        public void setText(String text) {
            this.text = text;
        }

        public String getTargetLanguage() {
            return this.targetLanguage;
        }

        public void setTargetLanguage(String targetLanguage) {
            this.targetLanguage = targetLanguage;
        }
    }

    public static class MessageDigestInfo {
        private String channelId;
        private int conversationType;
        private boolean isMentionAll;
        private String messageUid;
        private String objectName;
        private long sentTime;
        private String targetId;

        public int getConversationType() {
            return this.conversationType;
        }

        public void setConversationType(int conversationType) {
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
    }

    public static class CloudConfig {
        private double mrtrChatroom;
        private double mrtrGroup;
        private double mrtrPrivate;
        private double mrtrUltraGroup;

        public double getMrtrChatroom() {
            return this.mrtrChatroom;
        }

        public void setMrtrChatroom(double mrtrChatroom) {
            this.mrtrChatroom = mrtrChatroom;
        }

        public double getMrtrGroup() {
            return this.mrtrGroup;
        }

        public void setMrtrGroup(double mrtrGroup) {
            this.mrtrGroup = mrtrGroup;
        }

        public double getMrtrPrivate() {
            return this.mrtrPrivate;
        }

        public void setMrtrPrivate(double mrtrPrivate) {
            this.mrtrPrivate = mrtrPrivate;
        }

        public double getMrtrUltraGroup() {
            return this.mrtrUltraGroup;
        }

        public void setMrtrUltraGroup(double mrtrUltraGroup) {
            this.mrtrUltraGroup = mrtrUltraGroup;
        }
    }

    public static class SubscribeEvent {
        private SubscribeStatus[] details;
        private int expiryTime;
        private int operationType;
        private long subscribeTime;
        private int subscribeType;
        private String userId;
        private UserProfile userProfile;

        public String getUserId() {
            return this.userId;
        }

        public void setUserId(String userId) {
            this.userId = userId;
        }

        public int getSubscribeType() {
            return this.subscribeType;
        }

        public void setSubscribeType(int subscribeType) {
            this.subscribeType = subscribeType;
        }

        public int getExpiryTime() {
            return this.expiryTime;
        }

        public void setExpiryTime(int expiryTime) {
            this.expiryTime = expiryTime;
        }

        public int getOperationType() {
            return this.operationType;
        }

        public void setOperationType(int operationType) {
            this.operationType = operationType;
        }

        public long getSubscribeTime() {
            return this.subscribeTime;
        }

        public void setSubscribeTime(long subscribeTime) {
            this.subscribeTime = subscribeTime;
        }

        public SubscribeStatus[] getDetails() {
            return this.details;
        }

        public void setDetails(SubscribeStatus[] details) {
            this.details = details;
        }

        public UserProfile getProfile() {
            return this.userProfile;
        }

        public void setProfile(UserProfile userProfile) {
            this.userProfile = userProfile;
        }
    }

    public static class SubscribeStatus {
        private long changeTime;
        private int changeValue;
        private int platform;

        public int getPlatform() {
            return this.platform;
        }

        public void setPlatform(int platform) {
            this.platform = platform;
        }

        public long getChangeTime() {
            return this.changeTime;
        }

        public void setChangeTime(long changeTime) {
            this.changeTime = changeTime;
        }

        public int getChangeValue() {
            return this.changeValue;
        }

        public void setChangeValue(int changeValue) {
            this.changeValue = changeValue;
        }
    }

    public static class ConversationQueryParam {
        private boolean channelIdValid;
        private int conversationType;
        private String targetId = "";
        private String channelId = "";

        public int getConversationType() {
            return this.conversationType;
        }

        public void setConversationType(int conversationType) {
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

        public boolean isChannelIdValid() {
            return this.channelIdValid;
        }

        public void setChannelIdValid(boolean channelIdValid) {
            this.channelIdValid = channelIdValid;
        }
    }

    static class UserProfile {
        private Profile[] userExtProfile;
        private String userId;
        private Profile[] userProfile;
        private long version;

        public String getUserId() {
            return this.userId;
        }

        public void setUserId(String userId) {
            this.userId = userId;
        }

        public long getVersion() {
            return this.version;
        }

        public void setVersion(long version) {
            this.version = version;
        }

        public Profile[] getUserProfile() {
            return this.userProfile;
        }

        public void setUserProfile(Profile[] userProfile) {
            this.userProfile = userProfile;
        }

        public Profile[] getUserExtProfile() {
            return this.userExtProfile;
        }

        public void setUserExtProfile(Profile[] userExtProfile) {
            this.userExtProfile = userExtProfile;
        }
    }

    static class GroupInfo {
        private Profile[] baseInfo;
        private long createTime;
        private String createUserId;
        private Profile[] extraInfo;
        private String groupId;
        private int groupStatus;
        private long groupStatusUpdateTime;
        private int joinStatus;
        private long joinTime;
        private int memberCount;
        private long operationTime;
        private String ownerId;
        private String remark;
        private int role;

        public String getGroupId() {
            return this.groupId;
        }

        public void setGroupId(String groupId) {
            this.groupId = groupId;
        }

        public String getCreateUserId() {
            return this.createUserId;
        }

        public void setCreateUserId(String createUserId) {
            this.createUserId = createUserId;
        }

        public String getOwnerId() {
            return this.ownerId;
        }

        public void setOwnerId(String ownerId) {
            this.ownerId = ownerId;
        }

        public long getCreateTime() {
            return this.createTime;
        }

        public void setCreateTime(long createTime) {
            this.createTime = createTime;
        }

        public int getMemberCount() {
            return this.memberCount;
        }

        public void setMemberCount(int memberCount) {
            this.memberCount = memberCount;
        }

        public String getRemark() {
            return this.remark;
        }

        public void setRemark(String remark) {
            this.remark = remark;
        }

        public long getJoinTime() {
            return this.joinTime;
        }

        public void setJoinTime(long joinTime) {
            this.joinTime = joinTime;
        }

        public int getRole() {
            return this.role;
        }

        public void setRole(int role) {
            this.role = role;
        }

        public long getOperationTime() {
            return this.operationTime;
        }

        public void setOperationTime(long operationTime) {
            this.operationTime = operationTime;
        }

        public int getJoinStatus() {
            return this.joinStatus;
        }

        public void setJoinStatus(int joinStatus) {
            this.joinStatus = joinStatus;
        }

        public Profile[] getBaseInfo() {
            return this.baseInfo;
        }

        public void setBaseInfo(Profile[] baseInfo) {
            this.baseInfo = baseInfo;
        }

        public Profile[] getExtraInfo() {
            return this.extraInfo;
        }

        public void setExtraInfo(Profile[] extraInfo) {
            this.extraInfo = extraInfo;
        }

        public int getGroupStatus() {
            return this.groupStatus;
        }

        public void setGroupStatus(int groupStatus) {
            this.groupStatus = groupStatus;
        }

        public long getGroupStatusUpdateTime() {
            return this.groupStatusUpdateTime;
        }

        public void setGroupStatusUpdateTime(long groupStatusUpdateTime) {
            this.groupStatusUpdateTime = groupStatusUpdateTime;
        }

        public String toString() {
            return "GroupInfo{groupId='" + this.groupId + "', baseInfo=" + Arrays.toString(this.baseInfo) + ", extraInfo=" + Arrays.toString(this.extraInfo) + ", createUserId='" + this.createUserId + "', ownerId='" + this.ownerId + "', createTime=" + this.createTime + ", memberCount=" + this.memberCount + ", remark='" + this.remark + "', joinTime=" + this.joinTime + ", role=" + this.role + ", operationTime=" + this.operationTime + ", joinStatus=" + this.joinStatus + ", groupStatus=" + this.groupStatus + ", groupStatusUpdateTime=" + this.groupStatusUpdateTime + '}';
        }
    }

    static class GroupMemberInfo {
        private String extra;
        private long followTime;
        private String groupNickname;
        private boolean isRobot;
        private long joinTime;
        private String nickname;
        private String portraitUrl;
        private int role;
        private String userId;

        public String getUserId() {
            return this.userId;
        }

        public void setUserId(String userId) {
            this.userId = userId;
        }

        public String getNickname() {
            return this.nickname;
        }

        public void setNickname(String nickname) {
            this.nickname = nickname;
        }

        public String getGroupNickname() {
            return this.groupNickname;
        }

        public void setGroupNickname(String groupNickname) {
            this.groupNickname = groupNickname;
        }

        public String getPortraitUrl() {
            return this.portraitUrl;
        }

        public void setPortraitUrl(String portraitUrl) {
            this.portraitUrl = portraitUrl;
        }

        public long getJoinTime() {
            return this.joinTime;
        }

        public void setJoinTime(long joinTime) {
            this.joinTime = joinTime;
        }

        public long getFollowTime() {
            return this.followTime;
        }

        public void setFollowTime(long followTime) {
            this.followTime = followTime;
        }

        public int getRole() {
            return this.role;
        }

        public void setRole(int role) {
            this.role = role;
        }

        public String getExtra() {
            return this.extra;
        }

        public void setExtra(String extra) {
            this.extra = extra;
        }

        public boolean isRobot() {
            return this.isRobot;
        }

        public void setIsRobot(boolean robot) {
            this.isRobot = robot;
        }
    }

    static class GroupRequestInfo {
        private GroupMemberInfo approverUser;
        private int direction;
        private String groupId;
        private GroupMemberInfo inviterUser;
        private GroupMemberInfo joinUser;
        private long operateTime;
        private String remark;
        private int status;
        int type;

        public String getGroupId() {
            return this.groupId;
        }

        public void setGroupId(String groupId) {
            this.groupId = groupId;
        }

        public GroupMemberInfo getJoinUser() {
            return this.joinUser;
        }

        public void setJoinUser(GroupMemberInfo joinUser) {
            this.joinUser = joinUser;
        }

        public GroupMemberInfo getApproverUser() {
            return this.approverUser;
        }

        public void setApproverUser(GroupMemberInfo approverUser) {
            this.approverUser = approverUser;
        }

        public GroupMemberInfo getInviterUser() {
            return this.inviterUser;
        }

        public void setInviterUser(GroupMemberInfo inviterUser) {
            this.inviterUser = inviterUser;
        }

        public int getType() {
            return this.type;
        }

        public void setType(int type) {
            this.type = type;
        }

        public int getStatus() {
            return this.status;
        }

        public void setStatus(int status) {
            this.status = status;
        }

        public int getDirection() {
            return this.direction;
        }

        public void setDirection(int direction) {
            this.direction = direction;
        }

        public long getOperateTime() {
            return this.operateTime;
        }

        public void setOperateTime(long operateTime) {
            this.operateTime = operateTime;
        }

        public String getRemark() {
            return this.remark;
        }

        public void setRemark(String remark) {
            this.remark = remark;
        }

        public String toString() {
            return "GroupRequestInfo{groupId='" + this.groupId + "\n', joinUser=" + this.joinUser + "\n, approverUser=" + this.approverUser + "\n, inviterUser=" + this.inviterUser + "\n, type=" + this.type + "\n, status=" + this.status + "\n, direction=" + this.direction + "\n, operateTime=" + this.operateTime + "\n, remark='" + this.remark + "'}";
        }
    }

    static class FriendshipResult {
        private int friendType;
        private int status;
        private String userId;

        public String getUserId() {
            return this.userId;
        }

        public void setUserId(String userId) {
            this.userId = userId;
        }

        public int getStatus() {
            return this.status;
        }

        public void setStatus(int status) {
            this.status = status;
        }

        public int getFriendType() {
            return this.friendType;
        }

        public void setFriendType(int friendType) {
            this.friendType = friendType;
        }
    }

    static class FriendUserInfo {
        private long addTime;
        private Profile[] extProfiles;
        private int friendAttribute;
        private int friendType;
        private String portraitUrl;
        private String remark;
        private String userId;
        private String userName;

        public String getUserId() {
            return this.userId;
        }

        public void setUserId(String userId) {
            this.userId = userId;
        }

        public String getUserName() {
            return this.userName;
        }

        public void setUserName(String userName) {
            this.userName = userName;
        }

        public String getPortraitUrl() {
            return this.portraitUrl;
        }

        public void setPortraitUrl(String portraitUrl) {
            this.portraitUrl = portraitUrl;
        }

        public String getRemark() {
            return this.remark;
        }

        public void setRemark(String remark) {
            this.remark = remark;
        }

        public Profile[] getExtProfiles() {
            return this.extProfiles;
        }

        public void setExtProfiles(Profile[] extProfiles) {
            this.extProfiles = extProfiles;
        }

        public long getAddTime() {
            return this.addTime;
        }

        public void setAddTime(long addTime) {
            this.addTime = addTime;
        }

        public int getFriendType() {
            return this.friendType;
        }

        public void setFriendType(int friendType) {
            this.friendType = friendType;
        }

        public int getFriendAttribute() {
            return this.friendAttribute;
        }

        public void setFriendAttribute(int friendAttribute) {
            this.friendAttribute = friendAttribute;
        }

        public String toString() {
            return "FriendUserInfo{userId='" + this.userId + "', userName='" + this.userName + "', portraitUrl='" + this.portraitUrl + "', remark='" + this.remark + "', addTime=" + this.addTime + ", friendType=" + this.friendType + ", extProfiles=" + Arrays.toString(this.extProfiles) + ", friendAttribute=" + this.friendAttribute + '}';
        }
    }

    static class FriendRequestInfo {
        private String extra;
        private int friendRequestType;
        private int friendType;
        private String name;
        private long operationTime;
        private String portraitUrl;
        private int requestStatus;
        private String userId;

        public String getUserId() {
            return this.userId;
        }

        public void setUserId(String userId) {
            this.userId = userId;
        }

        public String getName() {
            return this.name;
        }

        public void setName(String name) {
            this.name = name;
        }

        public String getPortraitUrl() {
            return this.portraitUrl;
        }

        public void setPortraitUrl(String portraitUrl) {
            this.portraitUrl = portraitUrl;
        }

        public int getFriendRequestType() {
            return this.friendRequestType;
        }

        public void setFriendRequestType(int friendRequestType) {
            this.friendRequestType = friendRequestType;
        }

        public int getRequestStatus() {
            return this.requestStatus;
        }

        public void setRequestStatus(int requestStatus) {
            this.requestStatus = requestStatus;
        }

        public long getOperateTime() {
            return this.operationTime;
        }

        public void setOperateTime(long operationTime) {
            this.operationTime = operationTime;
        }

        public String getExtra() {
            return this.extra;
        }

        public void setExtra(String extra) {
            this.extra = extra;
        }

        public int getFriendType() {
            return this.friendType;
        }

        public void setFriendType(int friendType) {
            this.friendType = friendType;
        }

        public String toString() {
            return "FriendRequestInfo{userId='" + this.userId + "', name='" + this.name + "', portraitUrl='" + this.portraitUrl + "', friendRequestType=" + this.friendRequestType + ", requestStatus=" + this.requestStatus + ", operationTime=" + this.operationTime + ", extra='" + this.extra + "'}";
        }
    }

    static class Profile {
        private String key;
        private String value;

        public Profile() {
        }

        public Profile(String key, String value) {
            this.key = key == null ? "" : key;
            this.value = value == null ? "" : value;
        }

        public String getKey() {
            return this.key;
        }

        public void setKey(String key) {
            this.key = key;
        }

        public String getValue() {
            return this.value;
        }

        public void setValue(String value) {
            this.value = value;
        }

        public String toString() {
            return "Profile{k='" + this.key + "', v='" + this.value + "'}";
        }
    }

    static class QuitGroupConfig {
        private boolean removeFavoriteMembers;
        private boolean removeMute;
        private boolean removeWhiteList;

        public QuitGroupConfig() {
            this.removeMute = true;
            this.removeWhiteList = true;
            this.removeFavoriteMembers = true;
        }

        QuitGroupConfig(io.rong.imlib.model.QuitGroupConfig config) {
            this.removeMute = true;
            this.removeWhiteList = true;
            this.removeFavoriteMembers = true;
            if (config != null) {
                this.removeMute = config.isRemoveMuteStatus();
                this.removeWhiteList = config.isRemoveWhiteList();
                this.removeFavoriteMembers = config.isRemoveFollow();
            } else {
                this.removeMute = true;
                this.removeWhiteList = true;
                this.removeFavoriteMembers = true;
            }
        }

        public boolean isRemoveMute() {
            return this.removeMute;
        }

        public void setRemoveMute(boolean removeMute) {
            this.removeMute = removeMute;
        }

        public boolean isRemoveWhiteList() {
            return this.removeWhiteList;
        }

        public void setRemoveWhiteList(boolean removeWhiteList) {
            this.removeWhiteList = removeWhiteList;
        }

        public boolean isRemoveFavoriteMembers() {
            return this.removeFavoriteMembers;
        }

        public void setRemoveFavoriteMembers(boolean removeFavoriteMembers) {
            this.removeFavoriteMembers = removeFavoriteMembers;
        }
    }

    public enum ConversationStatusOp {
        KEEP_UNCHANGED(-1),
        SET_FALSE(0),
        SET_TRUE(1);

        private int value;

        ConversationStatusOp(int value) {
            this.value = value;
        }

        public int getValue() {
            return this.value;
        }
    }

    public enum ConversationSettingOp {
        KEEP_UNCHANGED(-1),
        DEFAULT(0),
        AUTO_ON(1),
        AUTO_OFF(2);

        private int value;

        ConversationSettingOp(int value) {
            this.value = value;
        }

        public int getValue() {
            return this.value;
        }

        public static ConversationSettingOp from(int value) {
            for (ConversationSettingOp conversationSettingOp : values()) {
                if (conversationSettingOp.value == value) {
                    return conversationSettingOp;
                }
            }
            return KEEP_UNCHANGED;
        }
    }

    public static class ConversationStatusOperation {
        ConversationStatusOp blockOp;
        private boolean createConversation;
        private ConversationQueryParam queryParam;
        ConversationStatusOp topOp;
        ConversationSettingOp translateStrategyOp;
        private boolean updateTime;

        public ConversationQueryParam getConversationQueryParam() {
            return this.queryParam;
        }

        public void setConversationQueryParam(ConversationQueryParam queryParam) {
            this.queryParam = queryParam;
        }

        public int getTopOp() {
            return this.topOp.getValue();
        }

        public void setTopOp(ConversationStatusOp topOp) {
            this.topOp = topOp;
        }

        public int getBlockOp() {
            return this.blockOp.getValue();
        }

        public void setBlockOp(ConversationStatusOp blockOp) {
            this.blockOp = blockOp;
        }

        public boolean isCreateConversation() {
            return this.createConversation;
        }

        public void setCreateConversation(boolean createConversation) {
            this.createConversation = createConversation;
        }

        public boolean isUpdateTime() {
            return this.updateTime;
        }

        public void setUpdateTime(boolean updateTime) {
            this.updateTime = updateTime;
        }

        public int getTranslateStrategyOp() {
            ConversationSettingOp conversationSettingOp = this.translateStrategyOp;
            if (conversationSettingOp != null) {
                return conversationSettingOp.getValue();
            }
            return ConversationSettingOp.KEEP_UNCHANGED.getValue();
        }

        public void setTranslateStrategyOp(ConversationSettingOp translateStrategyOp) {
            this.translateStrategyOp = translateStrategyOp;
        }
    }

    public static class ConversationStatus {
        private boolean isBlock;
        private boolean isTop;
        private ConversationQueryParam queryParam;
        private int translateStrategy;

        public ConversationQueryParam getConversationQueryParam() {
            return this.queryParam;
        }

        public void setConversationQueryParam(ConversationQueryParam queryParam) {
            this.queryParam = queryParam;
        }

        public boolean isIsTop() {
            return this.isTop;
        }

        public void setIsTop(boolean top) {
            this.isTop = top;
        }

        public boolean isIsBlock() {
            return this.isBlock;
        }

        public void setIsBlock(boolean block) {
            this.isBlock = block;
        }
    }

    static class ReadReceiptUser {
        private boolean isMentioned;
        private long receiptTime;
        private String userId;

        ReadReceiptUser() {
        }

        public String getUserId() {
            return this.userId;
        }

        public void setUserId(String userId) {
            this.userId = userId;
        }

        public long getReceiptTime() {
            return this.receiptTime;
        }

        public void setReceiptTime(long receiptTime) {
            this.receiptTime = receiptTime;
        }

        public boolean isMentioned() {
            return this.isMentioned;
        }

        public void setMentioned(boolean mentioned) {
            this.isMentioned = mentioned;
        }
    }

    static class ReadReceiptInfo {
        private ConversationIdentifier identifier;
        private int memberCacheStatus;
        private String msgUid;
        private long operationTime;
        private int readCount;
        private ReadReceiptUser[] readUsers;
        private long sentTime;
        private int totalCount;
        private int unreadCount;

        ReadReceiptInfo() {
        }

        public String getMsgUid() {
            return this.msgUid;
        }

        public void setMsgUid(String msgUid) {
            this.msgUid = msgUid;
        }

        public long getSentTime() {
            return this.sentTime;
        }

        public void setSentTime(long sentTime) {
            this.sentTime = sentTime;
        }

        public int getReadCount() {
            return this.readCount;
        }

        public void setReadCount(int readCount) {
            this.readCount = readCount;
        }

        public int getUnreadCount() {
            return this.unreadCount;
        }

        public void setUnreadCount(int unreadCount) {
            this.unreadCount = unreadCount;
        }

        public int getTotalCount() {
            return this.totalCount;
        }

        public void setTotalCount(int totalCount) {
            this.totalCount = totalCount;
        }

        public int getMemberCacheStatus() {
            return this.memberCacheStatus;
        }

        public void setMemberCacheStatus(int memberCacheStatus) {
            this.memberCacheStatus = memberCacheStatus;
        }

        public ReadReceiptUser[] getReadUsers() {
            return this.readUsers;
        }

        public void setReadUsers(ReadReceiptUser[] readUsers) {
            this.readUsers = readUsers;
        }

        public ConversationIdentifier getConIdentifier() {
            return this.identifier;
        }

        public void setConIdentifier(ConversationIdentifier identifier) {
            this.identifier = identifier;
        }

        public long getOperationTime() {
            return this.operationTime;
        }

        public void setOperationTime(long operationTime) {
            this.operationTime = operationTime;
        }
    }

    static class ConversationIdentifier {
        private String channelId;
        private String targetId;
        private int type;

        ConversationIdentifier() {
        }

        public int getType() {
            return this.type;
        }

        public void setType(int type) {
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
    }

    static class MessageIdentifier {
        private ConversationIdentifier identifier;
        private String messageUid;

        MessageIdentifier() {
        }

        public ConversationIdentifier getConIdentifier() {
            return this.identifier;
        }

        public void setConIdentifier(ConversationIdentifier identifier) {
            this.identifier = identifier;
        }

        public String getUid() {
            return this.messageUid;
        }

        public void setUid(String messageUid) {
            this.messageUid = messageUid;
        }
    }

    public static class SpeechToTextPayload {
        private int status;
        private String text;
        private boolean visible;

        public int getStatus() {
            return this.status;
        }

        public void setStatus(int status) {
            this.status = status;
        }

        public String getText() {
            return this.text;
        }

        public void setText(String text) {
            this.text = text;
        }

        public boolean isVisible() {
            return this.visible;
        }

        public void setVisible(boolean visible) {
            this.visible = visible;
        }
    }

    public static class MessageRecognitionIdentifier {
        private String customText;
        private int inputSource;
        private String messageUid;

        public String getMessageUid() {
            return this.messageUid;
        }

        public void setMessageUid(String messageUid) {
            this.messageUid = messageUid;
        }

        public String getCustomText() {
            return this.customText;
        }

        public void setCustomText(String customText) {
            this.customText = customText;
        }

        public int getInputSource() {
            return this.inputSource;
        }

        public void setInputSource(int inputSource) {
            this.inputSource = inputSource;
        }
    }

    public static class TranslateMessageParam {
        private MessageRecognitionIdentifier messageRecognitionIdentifier;
        private String sourceLanguage;
        private String targetLanguage;

        public MessageRecognitionIdentifier getMessageRecognitionIdentifier() {
            return this.messageRecognitionIdentifier;
        }

        public void setMessageRecognitionIdentifier(MessageRecognitionIdentifier messageRecognitionIdentifier) {
            this.messageRecognitionIdentifier = messageRecognitionIdentifier;
        }

        public String getSourceLanguage() {
            return this.sourceLanguage;
        }

        public void setSourceLanguage(String sourceLanguage) {
            this.sourceLanguage = sourceLanguage;
        }

        public String getTargetLanguage() {
            return this.targetLanguage;
        }

        public void setTargetLanguage(String targetLanguage) {
            this.targetLanguage = targetLanguage;
        }
    }

    public static class TranslateOptions {
        private boolean forceRetranslate;
        private int translationServiceType;

        public boolean isForceRetranslate() {
            return this.forceRetranslate;
        }

        public void setForceRetranslate(boolean forceRetranslate) {
            this.forceRetranslate = forceRetranslate;
        }

        public int getTranslationServiceType() {
            return this.translationServiceType;
        }

        public void setTranslationServiceType(int translationServiceType) {
            this.translationServiceType = translationServiceType;
        }
    }

    public static class TranslateResult {
        private String sourceLanguage;
        private String targetLanguage;
        private int translateServiceType;
        private int translateStatus;
        private String translatedText;

        public String getSourceLanguage() {
            return this.sourceLanguage;
        }

        public void setSourceLanguage(String sourceLanguage) {
            this.sourceLanguage = sourceLanguage;
        }

        public String getTranslatedText() {
            return this.translatedText;
        }

        public void setTranslatedText(String translatedText) {
            this.translatedText = translatedText;
        }

        public String getTargetLanguage() {
            return this.targetLanguage;
        }

        public void setTargetLanguage(String targetLanguage) {
            this.targetLanguage = targetLanguage;
        }

        public int getTranslateServiceType() {
            return this.translateServiceType;
        }

        public void setTranslateServiceType(int translateServiceType) {
            this.translateServiceType = translateServiceType;
        }

        public int getTranslateStatus() {
            return this.translateStatus;
        }

        public void setTranslateStatus(int translateStatus) {
            this.translateStatus = translateStatus;
        }
    }

    public static class TranslateMessageResult {
        private int code;
        private MessageRecognitionIdentifier messageRecognitionIdentifier;
        private TranslateResult translateResult;

        public int getCode() {
            return this.code;
        }

        public void setCode(int code) {
            this.code = code;
        }

        public MessageRecognitionIdentifier getMessageRecognitionIdentifier() {
            return this.messageRecognitionIdentifier;
        }

        public void setMessageRecognitionIdentifier(MessageRecognitionIdentifier messageRecognitionIdentifier) {
            this.messageRecognitionIdentifier = messageRecognitionIdentifier;
        }

        public TranslateResult getTranslateResult() {
            return this.translateResult;
        }

        public void setTranslateResult(TranslateResult translateResult) {
            this.translateResult = translateResult;
        }
    }

    public static class SearchMessageParam {
        private boolean desc = true;
        private long endTime;
        private boolean isNeedMatchCount;
        private String keyword;
        private int limit;
        private String[] objectNames;
        private int offset;
        private String[] senderIds;
        private long startTime;

        public String getKeyword() {
            return this.keyword;
        }

        public void setKeyword(String keyword) {
            this.keyword = keyword;
        }

        public long getStartTime() {
            return this.startTime;
        }

        public void setStartTime(long startTime) {
            this.startTime = startTime;
        }

        public long getEndTime() {
            return this.endTime;
        }

        public void setEndTime(long endTime) {
            this.endTime = endTime;
        }

        public int getLimit() {
            return this.limit;
        }

        public void setLimit(int limit) {
            this.limit = limit;
        }

        public int getOffset() {
            return this.offset;
        }

        public void setOffset(int offset) {
            this.offset = offset;
        }

        public boolean isDesc() {
            return this.desc;
        }

        public void setDesc(boolean desc) {
            this.desc = desc;
        }

        public boolean isNeedMatchCount() {
            return this.isNeedMatchCount;
        }

        public void setNeedMatchCount(boolean needMatchCount) {
            this.isNeedMatchCount = needMatchCount;
        }

        public String[] getSenderIds() {
            return this.senderIds;
        }

        public void setSenderIds(String[] senderIds) {
            this.senderIds = senderIds;
        }

        public String[] getObjectNames() {
            return this.objectNames;
        }

        public void setObjectNames(String[] objectNames) {
            this.objectNames = objectNames;
        }
    }

    public static class SearchMessageResult {
        private int conditionsMatched;
        private Message[] messages;
        private int totalMatched;

        public Message[] getMessages() {
            return this.messages;
        }

        public void setMessages(Message[] messages) {
            this.messages = messages;
        }

        public int getTotalMatched() {
            return this.totalMatched;
        }

        public void setTotalMatched(int totalMatched) {
            this.totalMatched = totalMatched;
        }

        public int getConditionsMatched() {
            return this.conditionsMatched;
        }

        public void setConditionsMatched(int conditionsMatched) {
            this.conditionsMatched = conditionsMatched;
        }
    }

    public static class QuotingMessageInfo {
        private int code;
        private Message message;
        private String messageUid;

        public int getCode() {
            return this.code;
        }

        public void setCode(int code) {
            this.code = code;
        }

        public String getMessageUid() {
            return this.messageUid;
        }

        public void setMessageUid(String messageUid) {
            this.messageUid = messageUid;
        }

        public Message getMessage() {
            return this.message;
        }

        public void setMessage(Message message) {
            this.message = message;
        }
    }

    public static class ConversationBatchDeletionParams {
        private ConversationIdentifier[] identifiers;
        private boolean isDeleteMessages;
        private boolean isDeleteRemotely;

        public ConversationIdentifier[] getConversationIdentifiers() {
            return this.identifiers;
        }

        public void setConversationIdentifiers(ConversationIdentifier[] identifiers) {
            this.identifiers = identifiers;
        }

        public boolean isDeleteRemotely() {
            return this.isDeleteRemotely;
        }

        public void setDeleteRemotely(boolean deleteRemotely) {
            this.isDeleteRemotely = deleteRemotely;
        }

        public boolean isDeleteMessages() {
            return this.isDeleteMessages;
        }

        public void setDeleteMessages(boolean deleteMessages) {
            this.isDeleteMessages = deleteMessages;
        }
    }

    public static class RobotInfo {
        private long createTime;
        private String id;
        private String metadata;
        private String name;
        private String portrait;
        private String type;
        private long updateTime;

        public String getId() {
            return this.id;
        }

        public void setId(String id) {
            this.id = id;
        }

        public String getName() {
            return this.name;
        }

        public void setName(String name) {
            this.name = name;
        }

        public String getPortrait() {
            return this.portrait;
        }

        public void setPortrait(String portrait) {
            this.portrait = portrait;
        }

        public String getType() {
            return this.type;
        }

        public void setType(String type) {
            this.type = type;
        }

        public String getMetadata() {
            return this.metadata;
        }

        public void setMetadata(String metadata) {
            this.metadata = metadata;
        }

        public long getCreateTime() {
            return this.createTime;
        }

        public void setCreateTime(long createTime) {
            this.createTime = createTime;
        }

        public long getUpdateTime() {
            return this.updateTime;
        }

        public void setUpdateTime(long updateTime) {
            this.updateTime = updateTime;
        }
    }
}
