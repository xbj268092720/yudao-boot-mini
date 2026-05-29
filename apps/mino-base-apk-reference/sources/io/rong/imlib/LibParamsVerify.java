package io.rong.imlib;

import android.text.TextUtils;
import io.rong.common.ExpansionUtils;
import io.rong.common.rlog.RLog;
import io.rong.imlib.IRongCoreCallback;
import io.rong.imlib.IRongCoreEnum;
import io.rong.imlib.IRongCoreListener;
import io.rong.imlib.model.Conversation;
import io.rong.imlib.model.ConversationIdentifier;
import io.rong.imlib.model.ConversationsContainingRobotsOption;
import io.rong.imlib.model.DirectionType;
import io.rong.imlib.model.FriendAddPermission;
import io.rong.imlib.model.FriendApplicationStatus;
import io.rong.imlib.model.FriendApplicationType;
import io.rong.imlib.model.GroupApplicationDirection;
import io.rong.imlib.model.GroupApplicationStatus;
import io.rong.imlib.model.GroupInfo;
import io.rong.imlib.model.GroupMemberRole;
import io.rong.imlib.model.Message;
import io.rong.imlib.model.MessageContent;
import io.rong.imlib.model.MessageIdentifier;
import io.rong.imlib.model.PagingQueryOption;
import io.rong.imlib.model.QueryFriendsDirectionType;
import io.rong.imlib.model.ReadReceiptUsersOption;
import io.rong.imlib.model.TagInfo;
import io.rong.imlib.model.TranslateMessagesParams;
import io.rong.imlib.model.TranslateTextsParams;
import io.rong.imlib.model.UserProfile;
import io.rong.imlib.model.UserProfileVisibility;
import io.rong.imlib.params.ConversationBatchDeletionParams;
import io.rong.imlib.params.StreamMessageRequestParams;
import io.rong.message.StreamMessage;
import io.rong.message.SyncReadStatusMessage;
import java.util.ArrayList;
import java.util.Arrays;
import java.util.Collections;
import java.util.HashSet;
import java.util.Iterator;
import java.util.List;
import java.util.regex.Pattern;

/* loaded from: classes2.dex */
class LibParamsVerify {
    static final int CHANNEL_IDS_MAX_NUM = 50;
    private static final int CHANNEL_ID_MAX_LENGTH = 20;
    static final String CHANNEL_ID_RC_DEFAULT = "RCDefault";
    static final int DELETE_CONVERSATION_MAX_NUM = 100;
    private static final int EXTRA_MAX_LENGTH = 128;
    private static final int GROUP_NAME_MAX_LENGTH = 64;
    private static final int GROUP_NICK_NAME_MAX_LENGTH = 64;
    static final int MAX_LENGTH_FOR_BATCH_OPERATION = 20;
    static final int MAX_LENGTH_FOR_BATCH_OPERATION_100 = 100;
    static final int MAX_SIZE_FOR_USER_LIST = 200;
    private static final int RC_CONVERSATION_TAG_MAX = 1000;
    private static final int REMARK_MAX_LENGTH = 64;
    private static final String TAG = "LibParamsVerify";
    private static final int TAG_ID_MAX_LENGTH = 10;
    private static final int TAG_NAME_MAX_LENGTH = 15;
    private static final int TARGET_ID_MAX_LENGTH = 64;
    private List<Task> list = new ArrayList();

    interface Task {
        IRongCoreEnum.CoreErrorCode verify();
    }

    private LibParamsVerify() {
    }

    static LibParamsVerify obtain() {
        return new LibParamsVerify();
    }

    static boolean checkInvalid(IRongCoreEnum.CoreErrorCode errorCode) {
        return !IRongCoreEnum.CoreErrorCode.SUCCESS.equals(errorCode);
    }

    static <T> boolean checkInvalid(IRongCoreEnum.CoreErrorCode errorCode, IRongCoreCallback.ResultCallback<T> resultCallback) {
        if (!checkInvalid(errorCode)) {
            return false;
        }
        if (resultCallback == null) {
            return true;
        }
        resultCallback.onError(errorCode);
        return true;
    }

    static boolean checkInvalid(IRongCoreEnum.CoreErrorCode errorCode, final IRongCoreCallback.OperationCallback resultCallback) {
        if (!checkInvalid(errorCode)) {
            return false;
        }
        if (resultCallback == null) {
            return true;
        }
        resultCallback.onError(errorCode);
        return true;
    }

    static boolean checkInvalid(IRongCoreEnum.CoreErrorCode errorCode, final IRongCoreCallback.ExamineOperationCallback resultCallback) {
        if (!checkInvalid(errorCode)) {
            return false;
        }
        if (resultCallback == null) {
            return true;
        }
        resultCallback.onError(errorCode, Collections.emptyList());
        return true;
    }

    static boolean checkInvalid(IRongCoreEnum.CoreErrorCode errorCode, final IRongCoreCallback.CreateGroupCallback resultCallback) {
        if (!checkInvalid(errorCode)) {
            return false;
        }
        if (resultCallback == null) {
            return true;
        }
        resultCallback.onError(errorCode, null);
        return true;
    }

    static boolean checkInvalid(IRongCoreEnum.CoreErrorCode errorCode, final IRongCoreCallback.ExamineCreateGroupCallback resultCallback) {
        if (!checkInvalid(errorCode)) {
            return false;
        }
        if (resultCallback == null) {
            return true;
        }
        resultCallback.onError(errorCode, Collections.emptyList());
        return true;
    }

    static boolean checkInvalid(IRongCoreEnum.CoreErrorCode errorCode, final IRongCoreCallback.IDownloadMediaFileCallback resultCallback) {
        if (!checkInvalid(errorCode)) {
            return false;
        }
        if (resultCallback == null) {
            return true;
        }
        resultCallback.onError(errorCode);
        return true;
    }

    static boolean checkInvalid(IRongCoreEnum.CoreErrorCode errorCode, final Message message, final IRongCoreCallback.IDownloadMediaMessageCallback resultCallback) {
        if (!checkInvalid(errorCode)) {
            return false;
        }
        if (resultCallback == null) {
            return true;
        }
        resultCallback.onError(message, errorCode);
        return true;
    }

    static boolean checkInvalid(IRongCoreEnum.CoreErrorCode errorCode, final IRongCoreCallback.PageResultCallback resultCallback) {
        if (!checkInvalid(errorCode)) {
            return false;
        }
        if (resultCallback == null) {
            return true;
        }
        resultCallback.onError(errorCode);
        return true;
    }

    static boolean checkInvalid(IRongCoreEnum.CoreErrorCode errorCode, final IRongCoreCallback.ResultCallbackEx resultCallback) {
        if (!checkInvalid(errorCode)) {
            return false;
        }
        if (resultCallback == null) {
            return true;
        }
        resultCallback.onError(errorCode);
        return true;
    }

    static boolean checkInvalid(IRongCoreEnum.CoreErrorCode errorCode, final IRongCoreCallback.IGetMessageCallback resultCallback) {
        if (!checkInvalid(errorCode)) {
            return false;
        }
        if (resultCallback == null) {
            return true;
        }
        resultCallback.onComplete(null, errorCode);
        return true;
    }

    static boolean checkInvalid(IRongCoreEnum.CoreErrorCode errorCode, final Message message, final IRongCoreCallback.ISendMessageCallback resultCallback) {
        if (!checkInvalid(errorCode)) {
            return false;
        }
        if (resultCallback == null) {
            return true;
        }
        resultCallback.onError(message, errorCode);
        return true;
    }

    static boolean checkInvalid(IRongCoreEnum.CoreErrorCode errorCode, final Message message, final IRongCoreCallback.SendImageMessageWithUploadListenerCallback resultCallback) {
        if (!checkInvalid(errorCode)) {
            return false;
        }
        if (resultCallback == null) {
            return true;
        }
        resultCallback.onError(message, errorCode);
        return true;
    }

    static boolean checkInvalid(IRongCoreEnum.CoreErrorCode errorCode, final Message message, final IRongCoreCallback.ISendMediaMessageCallbackWithUploader resultCallback) {
        if (!checkInvalid(errorCode)) {
            return false;
        }
        if (resultCallback == null) {
            return true;
        }
        resultCallback.onError(message, errorCode);
        return true;
    }

    static boolean checkInvalid(IRongCoreEnum.CoreErrorCode errorCode, final IRongCoreCallback.SubscribeEventCallback resultCallback) {
        if (!checkInvalid(errorCode)) {
            return false;
        }
        if (resultCallback == null) {
            return true;
        }
        resultCallback.onError(errorCode.getCode(), (int) null);
        return true;
    }

    static boolean checkInvalid(IRongCoreEnum.CoreErrorCode errorCode, final IRongCoreCallback.OperationCallbackEx resultCallback) {
        if (!checkInvalid(errorCode)) {
            return false;
        }
        if (resultCallback == null) {
            return true;
        }
        resultCallback.onError(errorCode, null);
        return true;
    }

    static boolean checkInvalid(IRongCoreEnum.CoreErrorCode errorCode, final IRongCoreCallback.ExResultCallback resultCallback) {
        if (!checkInvalid(errorCode)) {
            return false;
        }
        if (resultCallback == null) {
            return true;
        }
        resultCallback.onError(errorCode);
        return true;
    }

    static boolean checkInvalid(IRongCoreEnum.CoreErrorCode errorCode, final IRongCoreCallback.UpdateUserProfileCallback resultCallback) {
        if (!checkInvalid(errorCode)) {
            return false;
        }
        if (resultCallback == null) {
            return true;
        }
        resultCallback.onError(errorCode.getValue(), (String) null);
        return true;
    }

    static boolean checkInvalid(IRongCoreEnum.CoreErrorCode errorCode, final IRongCoreCallback.IGetMessageCallbackEx resultCallback) {
        if (!checkInvalid(errorCode)) {
            return false;
        }
        if (resultCallback == null) {
            return true;
        }
        resultCallback.onFail(errorCode);
        return true;
    }

    static boolean checkInvalid(IRongCoreEnum.CoreErrorCode errorCode, final IRongCoreListener.IGetGroupMessageDeliverListCallback resultCallback) {
        if (!checkInvalid(errorCode)) {
            return false;
        }
        if (resultCallback == null) {
            return true;
        }
        resultCallback.onError(errorCode);
        return true;
    }

    static boolean checkInvalid(IRongCoreEnum.CoreErrorCode errorCode, final IRongCoreCallback.IGetBatchRemoteUltraGroupMessageCallback resultCallback) {
        if (!checkInvalid(errorCode)) {
            return false;
        }
        if (resultCallback == null) {
            return true;
        }
        resultCallback.onError(errorCode);
        return true;
    }

    static boolean checkInvalid(IRongCoreEnum.CoreErrorCode errorCode, final IRongCoreCallback.IGetMessagesByUIDsCallback resultCallback) {
        if (!checkInvalid(errorCode)) {
            return false;
        }
        if (resultCallback == null) {
            return true;
        }
        resultCallback.onError(errorCode);
        return true;
    }

    static boolean checkInvalid(IRongCoreEnum.CoreErrorCode errorCode, final IRongCoreCallback.RefreshReferenceMessageCallback resultCallback) {
        if (!checkInvalid(errorCode)) {
            return false;
        }
        if (resultCallback == null) {
            return true;
        }
        resultCallback.onError(errorCode);
        return true;
    }

    static boolean checkInvalid(IRongCoreEnum.CoreErrorCode errorCode, final Message message, final IRongCoreCallback.SendImageMessageCallback resultCallback) {
        if (!checkInvalid(errorCode)) {
            return false;
        }
        if (resultCallback == null) {
            return true;
        }
        resultCallback.onError(message, errorCode);
        return true;
    }

    static IRongCoreEnum.CoreErrorCode checkInit() {
        if (!RongCoreClientImpl.hasInitialized("")) {
            return IRongCoreEnum.CoreErrorCode.BIZ_ERROR_CLIENT_NOT_INIT;
        }
        return IRongCoreEnum.CoreErrorCode.SUCCESS;
    }

    static IRongCoreEnum.CoreErrorCode checkConnection() {
        if (RongCoreClientImpl.getInstance().getCurrentConnectionStatus() != IRongCoreListener.ConnectionStatusListener.ConnectionStatus.CONNECTED) {
            return IRongCoreEnum.CoreErrorCode.RC_NET_UNAVAILABLE;
        }
        return IRongCoreEnum.CoreErrorCode.SUCCESS;
    }

    /* JADX INFO: Access modifiers changed from: package-private */
    public static IRongCoreEnum.CoreErrorCode checkUserId(String userid) {
        if (isUserIdInvalid(userid)) {
            return IRongCoreEnum.CoreErrorCode.RC_INVALID_PARAMETER_USER_ID;
        }
        return IRongCoreEnum.CoreErrorCode.SUCCESS;
    }

    /* JADX INFO: Access modifiers changed from: package-private */
    public static IRongCoreEnum.CoreErrorCode checkUserId(String userid, boolean nullable) {
        if (TextUtils.isEmpty(userid)) {
            if (nullable) {
                return IRongCoreEnum.CoreErrorCode.SUCCESS;
            }
            return IRongCoreEnum.CoreErrorCode.RC_INVALID_PARAMETER_USER_ID;
        }
        if (userid.length() > 64) {
            return IRongCoreEnum.CoreErrorCode.RC_INVALID_PARAMETER_USER_ID;
        }
        return IRongCoreEnum.CoreErrorCode.SUCCESS;
    }

    static IRongCoreEnum.CoreErrorCode checkDirectionalUserIds(String[] userIds, Conversation.ConversationType type) {
        if (userIds == null || userIds.length == 0) {
            return IRongCoreEnum.CoreErrorCode.RC_INVALID_PARAMETER_USERIDLIST;
        }
        if (Conversation.ConversationType.GROUP != type && Conversation.ConversationType.ULTRA_GROUP != type && Conversation.ConversationType.DISCUSSION != type && Conversation.ConversationType.RTC_ROOM != type && Conversation.ConversationType.APP_PUBLIC_SERVICE != type && Conversation.ConversationType.PUBLIC_SERVICE != type) {
            return IRongCoreEnum.CoreErrorCode.RC_DIRECTIONAL_MESSAGE_INVALID_CONVERSATION_TYPE;
        }
        for (String str : userIds) {
            if (isUserIdInvalid(str)) {
                return IRongCoreEnum.CoreErrorCode.RC_INVALID_PARAMETER_USERIDLIST;
            }
        }
        return IRongCoreEnum.CoreErrorCode.SUCCESS;
    }

    static IRongCoreEnum.CoreErrorCode checkTime(long time) {
        if (isTimeInvalid(time)) {
            return IRongCoreEnum.CoreErrorCode.RC_INVALID_PARAMETER_TIMESTAMP;
        }
        return IRongCoreEnum.CoreErrorCode.SUCCESS;
    }

    static IRongCoreEnum.CoreErrorCode checkTimeContainZero(long time) {
        if (isTimeInvalidContainZero(time)) {
            return IRongCoreEnum.CoreErrorCode.RC_INVALID_PARAMETER_TIMESTAMP;
        }
        return IRongCoreEnum.CoreErrorCode.SUCCESS;
    }

    static IRongCoreEnum.CoreErrorCode checkTagId(String tagId) {
        if (TextUtils.isEmpty(tagId) || tagId.length() > 10) {
            return IRongCoreEnum.CoreErrorCode.RC_INVALID_PARAMETER_TAG_ID;
        }
        return IRongCoreEnum.CoreErrorCode.SUCCESS;
    }

    static IRongCoreEnum.CoreErrorCode checkTagInfo(TagInfo tagInfo) {
        if (tagInfo == null || checkInvalid(checkTagId(tagInfo.getTagId()))) {
            return IRongCoreEnum.CoreErrorCode.RC_INVALID_PARAMETER_TAG_ID;
        }
        if (TextUtils.isEmpty(tagInfo.getTagName()) || tagInfo.getTagName().length() > 15) {
            RLog.e(TAG, "TagName is invalid");
            return IRongCoreEnum.CoreErrorCode.RC_INVALID_PARAMETER_TAG_NAME;
        }
        return IRongCoreEnum.CoreErrorCode.SUCCESS;
    }

    static IRongCoreEnum.CoreErrorCode checkTargetId(String targetId) {
        if (isTargetIdInvalid(targetId)) {
            return IRongCoreEnum.CoreErrorCode.RC_INVALID_PARAMETER_TARGET_ID;
        }
        return IRongCoreEnum.CoreErrorCode.SUCCESS;
    }

    static IRongCoreEnum.CoreErrorCode checkChannelId(String channelId) {
        if (isChannelIdInvalid(channelId)) {
            return IRongCoreEnum.CoreErrorCode.RC_INVALID_PARAMETER_CHANNEL_ID;
        }
        return IRongCoreEnum.CoreErrorCode.SUCCESS;
    }

    static IRongCoreEnum.CoreErrorCode checkChannelIds(String[] channelIds) {
        if (channelIds == null || channelIds.length == 0 || channelIds.length > 50) {
            RLog.e(TAG, "channelIds is empty or > 50");
            return IRongCoreEnum.CoreErrorCode.RC_INVALID_PARAMETER_CHANNEL_ID;
        }
        for (String str : channelIds) {
            if (isChannelIdInvalid(str)) {
                return IRongCoreEnum.CoreErrorCode.RC_INVALID_PARAMETER_CHANNEL_ID;
            }
        }
        return IRongCoreEnum.CoreErrorCode.SUCCESS;
    }

    static IRongCoreEnum.CoreErrorCode checkConversationType(Conversation.ConversationType conversationType) {
        if (isConversationTypeInvalid(conversationType)) {
            return IRongCoreEnum.CoreErrorCode.RC_INVALID_PARAMETER_CONVERSATION_TYPE;
        }
        return IRongCoreEnum.CoreErrorCode.SUCCESS;
    }

    static IRongCoreEnum.CoreErrorCode checkConversationTypes(Conversation.ConversationType... conversationTypes) {
        if (isConversationTypeListInvalid(conversationTypes)) {
            return IRongCoreEnum.CoreErrorCode.INVALID_PARAMETER_CONVERSATION_TYPE_LIST;
        }
        return IRongCoreEnum.CoreErrorCode.SUCCESS;
    }

    static IRongCoreEnum.CoreErrorCode checkTargetChannelId(String targetId, String channelId) {
        IRongCoreEnum.CoreErrorCode coreErrorCodeCheckTargetId = checkTargetId(targetId);
        return checkInvalid(coreErrorCodeCheckTargetId) ? coreErrorCodeCheckTargetId : checkChannelId(channelId);
    }

    static IRongCoreEnum.CoreErrorCode checkConversationIdentifier(Conversation.ConversationType conversationType, String targetId, String channelId) {
        IRongCoreEnum.CoreErrorCode coreErrorCodeCheckConversationType = checkConversationType(conversationType);
        if (checkInvalid(coreErrorCodeCheckConversationType)) {
            return coreErrorCodeCheckConversationType;
        }
        IRongCoreEnum.CoreErrorCode coreErrorCodeCheckTargetId = checkTargetId(targetId);
        return checkInvalid(coreErrorCodeCheckTargetId) ? coreErrorCodeCheckTargetId : checkChannelId(channelId);
    }

    static IRongCoreEnum.CoreErrorCode checkConversationIdentifier(ConversationIdentifier conversationIdentifier) {
        if (conversationIdentifier == null) {
            return IRongCoreEnum.CoreErrorCode.RC_INVALID_PARAMETER_CONVERSATION_IDENTIFIER;
        }
        return checkConversationIdentifier(conversationIdentifier.getType(), conversationIdentifier.getTargetId(), conversationIdentifier.getChannelId());
    }

    static IRongCoreEnum.CoreErrorCode checkMessageIdentifier(List<MessageIdentifier> identifiers) {
        if (identifiers == null || identifiers.isEmpty()) {
            return IRongCoreEnum.CoreErrorCode.RC_INVALID_PARAMETER_MESSAGE_LIST;
        }
        if (identifiers.size() > 100) {
            return IRongCoreEnum.CoreErrorCode.INVALID_PARAMETER_COUNT;
        }
        for (MessageIdentifier messageIdentifier : identifiers) {
            IRongCoreEnum.CoreErrorCode coreErrorCodeCheckConversationIdentifier = checkConversationIdentifier(messageIdentifier.getIdentifier());
            if (coreErrorCodeCheckConversationIdentifier != IRongCoreEnum.CoreErrorCode.SUCCESS) {
                return coreErrorCodeCheckConversationIdentifier;
            }
            if (!Conversation.ConversationType.PRIVATE.equals(messageIdentifier.getIdentifier().getType()) && !Conversation.ConversationType.GROUP.equals(messageIdentifier.getIdentifier().getType())) {
                return IRongCoreEnum.CoreErrorCode.RC_INVALID_PARAMETER_MESSAGE_LIST;
            }
        }
        return IRongCoreEnum.CoreErrorCode.SUCCESS;
    }

    static IRongCoreEnum.CoreErrorCode checkConversationIdentifiersByBatch(List<ConversationIdentifier> conversationIdentifierList, final int maxBatchLength) {
        if (conversationIdentifierList == null || conversationIdentifierList.isEmpty()) {
            return IRongCoreEnum.CoreErrorCode.INVALID_PARAMETER_CONVERSATION_IDENTIFIER_LIST;
        }
        if (isConversationIdentifierInvalid(conversationIdentifierList, maxBatchLength)) {
            return IRongCoreEnum.CoreErrorCode.INVALID_PARAMETER_CONVERSATION_IDENTIFIER_LIST;
        }
        Iterator<ConversationIdentifier> it = conversationIdentifierList.iterator();
        while (it.hasNext()) {
            IRongCoreEnum.CoreErrorCode coreErrorCodeCheckConversationIdentifier = checkConversationIdentifier(it.next());
            if (checkInvalid(coreErrorCodeCheckConversationIdentifier)) {
                return coreErrorCodeCheckConversationIdentifier;
            }
        }
        return IRongCoreEnum.CoreErrorCode.SUCCESS;
    }

    public static IRongCoreEnum.CoreErrorCode checkConversationIdentifierType(ConversationIdentifier identifier) {
        if (identifier == null || identifier.getType() == null) {
            return IRongCoreEnum.CoreErrorCode.RC_INVALID_PARAMETER_CONVERSATION_IDENTIFIER;
        }
        if (!Conversation.ConversationType.PRIVATE.equals(identifier.getType()) && !Conversation.ConversationType.GROUP.equals(identifier.getType()) && !Conversation.ConversationType.SYSTEM.equals(identifier.getType()) && !Conversation.ConversationType.PUBLIC_SERVICE.equals(identifier.getType()) && !Conversation.ConversationType.APP_PUBLIC_SERVICE.equals(identifier.getType()) && !Conversation.ConversationType.ULTRA_GROUP.equals(identifier.getType())) {
            return IRongCoreEnum.CoreErrorCode.RC_INVALID_PARAMETER_CONVERSATION_TYPE_NOT_SUPPORT;
        }
        return IRongCoreEnum.CoreErrorCode.SUCCESS;
    }

    public static IRongCoreEnum.CoreErrorCode checkSearchConversationType(Conversation.ConversationType conversationType) {
        if (conversationType == null) {
            return IRongCoreEnum.CoreErrorCode.RC_INVALID_PARAMETER_CONVERSATION_IDENTIFIER;
        }
        if (!Conversation.ConversationType.PRIVATE.equals(conversationType) && !Conversation.ConversationType.GROUP.equals(conversationType) && !Conversation.ConversationType.SYSTEM.equals(conversationType) && !Conversation.ConversationType.PUBLIC_SERVICE.equals(conversationType) && !Conversation.ConversationType.APP_PUBLIC_SERVICE.equals(conversationType) && !Conversation.ConversationType.ULTRA_GROUP.equals(conversationType)) {
            return IRongCoreEnum.CoreErrorCode.INVALID_PARAMETER_CONVERSATION_TYPE_LIST;
        }
        return IRongCoreEnum.CoreErrorCode.SUCCESS;
    }

    public static IRongCoreEnum.CoreErrorCode checkGetConversationListTypes(List<Conversation.ConversationType> conversationTypes) {
        if (conversationTypes.isEmpty()) {
            return IRongCoreEnum.CoreErrorCode.INVALID_PARAMETER_CONVERSATION_TYPE_LIST;
        }
        for (Conversation.ConversationType conversationType : conversationTypes) {
            IRongCoreEnum.CoreErrorCode coreErrorCodeCheckConversationType = checkConversationType(conversationType);
            if (checkInvalid(coreErrorCodeCheckConversationType)) {
                return coreErrorCodeCheckConversationType;
            }
            if (!Conversation.ConversationType.PRIVATE.equals(conversationType) && !Conversation.ConversationType.GROUP.equals(conversationType) && !Conversation.ConversationType.SYSTEM.equals(conversationType) && !Conversation.ConversationType.ULTRA_GROUP.equals(conversationType)) {
                return IRongCoreEnum.CoreErrorCode.INVALID_PARAMETER_CONVERSATION_TYPE_LIST;
            }
        }
        return IRongCoreEnum.CoreErrorCode.SUCCESS;
    }

    public static IRongCoreEnum.CoreErrorCode checkUltraGroupWithChannelID(ConversationIdentifier identifier) {
        if (identifier == null || identifier.getType() == null) {
            return IRongCoreEnum.CoreErrorCode.RC_INVALID_PARAMETER_CONVERSATION_IDENTIFIER;
        }
        if (Conversation.ConversationType.ULTRA_GROUP.equals(identifier.getType()) && !TextUtils.isEmpty(identifier.getChannelId()) && !CHANNEL_ID_RC_DEFAULT.equals(identifier.getChannelId())) {
            return IRongCoreEnum.CoreErrorCode.ONLY_DEFAULT_CHANNEL_SUPPORTS_PINNING;
        }
        return IRongCoreEnum.CoreErrorCode.SUCCESS;
    }

    static IRongCoreEnum.CoreErrorCode checkConversationIdentifiersByTag(List<ConversationIdentifier> conversationIdentifierList) {
        if (conversationIdentifierList == null || conversationIdentifierList.isEmpty()) {
            return IRongCoreEnum.CoreErrorCode.INVALID_PARAMETER_CONVERSATION_IDENTIFIER_LIST;
        }
        if (isConversationIdentifierInvalid(conversationIdentifierList, 1000)) {
            return IRongCoreEnum.CoreErrorCode.RC_CONVERSATION_TAG_LIMIT_EXCEED;
        }
        Iterator<ConversationIdentifier> it = conversationIdentifierList.iterator();
        while (it.hasNext()) {
            IRongCoreEnum.CoreErrorCode coreErrorCodeCheckConversationIdentifier = checkConversationIdentifier(it.next());
            if (checkInvalid(coreErrorCodeCheckConversationIdentifier)) {
                return coreErrorCodeCheckConversationIdentifier;
            }
        }
        return IRongCoreEnum.CoreErrorCode.SUCCESS;
    }

    static IRongCoreEnum.CoreErrorCode checkConversationBatchDeletionParams(ConversationBatchDeletionParams params) {
        if (params == null || params.getIdentifiers() == null || params.getIdentifiers().isEmpty() || params.getIdentifiers().size() > 100) {
            return IRongCoreEnum.CoreErrorCode.INVALID_PARAMETER_CONVERSATION_IDENTIFIER_LIST;
        }
        return IRongCoreEnum.CoreErrorCode.SUCCESS;
    }

    static IRongCoreEnum.CoreErrorCode checkMessageUid(String uid) {
        if (isMessageUidInvalid(uid)) {
            return IRongCoreEnum.CoreErrorCode.RC_INVALID_PARAMETER_MESSAGE_UID;
        }
        return IRongCoreEnum.CoreErrorCode.SUCCESS;
    }

    static IRongCoreEnum.CoreErrorCode checkStreamParams(StreamMessageRequestParams params) {
        if (params == null || TextUtils.isEmpty(params.getMessageUid())) {
            return IRongCoreEnum.CoreErrorCode.RC_INVALID_PARAMETER_MESSAGE_UID;
        }
        return IRongCoreEnum.CoreErrorCode.SUCCESS;
    }

    static IRongCoreEnum.CoreErrorCode checkMessageId(long messageId) {
        if (isMessageIdValid(messageId)) {
            return IRongCoreEnum.CoreErrorCode.RC_INVALID_PARAMETER_MESSAGE_ID;
        }
        return IRongCoreEnum.CoreErrorCode.SUCCESS;
    }

    static IRongCoreEnum.CoreErrorCode checkMessageContent(MessageContent messageContent) {
        if (isMessageContentInvalid(messageContent)) {
            return IRongCoreEnum.CoreErrorCode.RC_INVALID_PARAMETER_MESSAGE_CONTENT;
        }
        return IRongCoreEnum.CoreErrorCode.SUCCESS;
    }

    static IRongCoreEnum.CoreErrorCode checkSendMessage(Message message) {
        if (isMessageInvalid(message)) {
            return IRongCoreEnum.CoreErrorCode.RC_INVALID_PARAMETER_MESSAGE;
        }
        if (isConversationTypeInvalid(message.getConversationType())) {
            return IRongCoreEnum.CoreErrorCode.RC_INVALID_PARAMETER_CONVERSATION_TYPE;
        }
        if (isTargetIdInvalid(message.getTargetId())) {
            return IRongCoreEnum.CoreErrorCode.RC_INVALID_PARAMETER_TARGET_ID;
        }
        if (isMessageContentInvalid(message.getContent())) {
            return IRongCoreEnum.CoreErrorCode.RC_INVALID_PARAMETER_MESSAGE_CONTENT;
        }
        if (message.getContent() instanceof StreamMessage) {
            return IRongCoreEnum.CoreErrorCode.MESSAGE_NOT_SUPPORT_SENDING;
        }
        if (message.getConversationType() == Conversation.ConversationType.SYSTEM && !(message.getContent() instanceof SyncReadStatusMessage)) {
            RLog.e(TAG, "filterSendMessage : conversation type can't be system exclude SyncReadStatusMessage!");
            return IRongCoreEnum.CoreErrorCode.RC_INVALID_PARAMETER_CONVERSATION_TYPE_NOT_SUPPORT;
        }
        if (ExpansionUtils.filterSendMessage(message) != null) {
            return ExpansionUtils.filterSendMessage(message);
        }
        return IRongCoreEnum.CoreErrorCode.SUCCESS;
    }

    static IRongCoreEnum.CoreErrorCode checkNotChatRoom(Conversation.ConversationType conversationType) {
        if (isConversationTypeInvalid(conversationType)) {
            return IRongCoreEnum.CoreErrorCode.RC_INVALID_PARAMETER_CONVERSATION_TYPE;
        }
        if (Conversation.ConversationType.CHATROOM.equals(conversationType)) {
            return IRongCoreEnum.CoreErrorCode.RC_INVALID_PARAMETER_CONVERSATION_TYPE;
        }
        return IRongCoreEnum.CoreErrorCode.SUCCESS;
    }

    static IRongCoreEnum.CoreErrorCode checkNotChatRoomAndUltraGroup(Conversation.ConversationType conversationType) {
        if (isConversationTypeInvalid(conversationType)) {
            return IRongCoreEnum.CoreErrorCode.RC_INVALID_PARAMETER_CONVERSATION_TYPE;
        }
        if (Conversation.ConversationType.ULTRA_GROUP.equals(conversationType) || Conversation.ConversationType.CHATROOM.equals(conversationType)) {
            return IRongCoreEnum.CoreErrorCode.RC_INVALID_PARAMETER_CONVERSATION_TYPE_NOT_SUPPORT;
        }
        return IRongCoreEnum.CoreErrorCode.SUCCESS;
    }

    static IRongCoreEnum.CoreErrorCode checkMessageList(List<Message> messageList) {
        if (messageList == null || messageList.isEmpty()) {
            return IRongCoreEnum.CoreErrorCode.RC_INVALID_PARAMETER_MESSAGE_LIST;
        }
        Iterator<Message> it = messageList.iterator();
        while (it.hasNext()) {
            if (isMessageInvalid(it.next())) {
                return IRongCoreEnum.CoreErrorCode.RC_INVALID_PARAMETER_MESSAGE_LIST;
            }
        }
        return IRongCoreEnum.CoreErrorCode.SUCCESS;
    }

    static boolean isUserListInvalid(List<String> userList, int maxSize) {
        boolean z = true;
        if (userList != null && !userList.isEmpty() && userList.size() <= maxSize) {
            Iterator<String> it = userList.iterator();
            while (true) {
                if (!it.hasNext()) {
                    z = false;
                    break;
                }
                String next = it.next();
                if (TextUtils.isEmpty(next) || next.length() > 64) {
                    break;
                }
            }
        }
        if (z) {
            RLog.e(TAG, "userList is invalid");
        }
        return z;
    }

    static boolean isUniqueIdInvalid(String uniqueId) {
        if (!TextUtils.isEmpty(uniqueId)) {
            return false;
        }
        RLog.e(TAG, "uniqueId is invalid");
        return true;
    }

    /* JADX INFO: Access modifiers changed from: package-private */
    public static IRongCoreEnum.CoreErrorCode checkUserProfile(UserProfile profile) {
        if (profile == null) {
            return IRongCoreEnum.CoreErrorCode.INVALID_PARAMETER_USER_PROFILE;
        }
        return IRongCoreEnum.CoreErrorCode.SUCCESS;
    }

    /* JADX INFO: Access modifiers changed from: package-private */
    public static IRongCoreEnum.CoreErrorCode checkUniqueIdInvalid(String uniqueId) {
        if (TextUtils.isEmpty(uniqueId)) {
            return IRongCoreEnum.CoreErrorCode.RC_INVALID_PARAMETER_UNIQUE_ID;
        }
        return IRongCoreEnum.CoreErrorCode.SUCCESS;
    }

    /* JADX INFO: Access modifiers changed from: package-private */
    public static IRongCoreEnum.CoreErrorCode checkRobotId(String robotId) {
        if (isTargetIdInvalid(robotId)) {
            return IRongCoreEnum.CoreErrorCode.RC_INVALID_PARAMETER_TARGET_ID;
        }
        return IRongCoreEnum.CoreErrorCode.SUCCESS;
    }

    /* JADX INFO: Access modifiers changed from: package-private */
    public static IRongCoreEnum.CoreErrorCode checkGroupId(String groupId) {
        if (isTargetIdInvalid(groupId)) {
            return IRongCoreEnum.CoreErrorCode.INVALID_PARAMETER_GROUP_ID;
        }
        return IRongCoreEnum.CoreErrorCode.SUCCESS;
    }

    public static boolean validateGroupIdCharacter(String groupId) {
        return Pattern.compile("^[a-zA-Z0-9\\+\\=\\-\\_\\|\\:]*$").matcher(groupId).matches();
    }

    /* JADX INFO: Access modifiers changed from: package-private */
    public static IRongCoreEnum.CoreErrorCode checkGroupInfo(GroupInfo groupInfo, boolean validateGroupIdCharacter) {
        if (groupInfo == null) {
            return IRongCoreEnum.CoreErrorCode.INVALID_PARAMETER_GROUP_INFO;
        }
        if (isTargetIdInvalid(groupInfo.getGroupId())) {
            return IRongCoreEnum.CoreErrorCode.INVALID_PARAMETER_GROUP_ID;
        }
        if (validateGroupIdCharacter && !validateGroupIdCharacter(groupInfo.getGroupId())) {
            return IRongCoreEnum.CoreErrorCode.INVALID_PARAMETER_GROUP_ID;
        }
        return IRongCoreEnum.CoreErrorCode.SUCCESS;
    }

    /* JADX INFO: Access modifiers changed from: package-private */
    public static IRongCoreEnum.CoreErrorCode checkGroupName(String groupName, boolean nullable) {
        if (TextUtils.isEmpty(groupName)) {
            if (nullable) {
                return IRongCoreEnum.CoreErrorCode.SUCCESS;
            }
            return IRongCoreEnum.CoreErrorCode.INVALID_PARAMETER_GROUP_NAME;
        }
        if (groupName.trim().isEmpty() || groupName.length() > 64) {
            return IRongCoreEnum.CoreErrorCode.INVALID_PARAMETER_GROUP_NAME;
        }
        return IRongCoreEnum.CoreErrorCode.SUCCESS;
    }

    /* JADX INFO: Access modifiers changed from: package-private */
    public static IRongCoreEnum.CoreErrorCode checkUserIds(List<String> userIds, int max, boolean nullable) {
        if (userIds == null || userIds.isEmpty()) {
            if (nullable) {
                return IRongCoreEnum.CoreErrorCode.SUCCESS;
            }
            return IRongCoreEnum.CoreErrorCode.RC_INVALID_PARAMETER_USERIDLIST;
        }
        if (userIds.size() > max) {
            return IRongCoreEnum.CoreErrorCode.RC_INVALID_PARAMETER_USERIDLIST;
        }
        Iterator<String> it = userIds.iterator();
        while (it.hasNext()) {
            if (isUserIdInvalid(it.next())) {
                return IRongCoreEnum.CoreErrorCode.RC_INVALID_PARAMETER_USERIDLIST;
            }
        }
        return IRongCoreEnum.CoreErrorCode.SUCCESS;
    }

    /* JADX INFO: Access modifiers changed from: package-private */
    public static IRongCoreEnum.CoreErrorCode checkUserIds(List<String> userIds) {
        return checkUserIds(userIds, Integer.MAX_VALUE, false);
    }

    /* JADX INFO: Access modifiers changed from: package-private */
    public static IRongCoreEnum.CoreErrorCode checkUserIds(List<String> userIds, int max) {
        return checkUserIds(userIds, max, false);
    }

    /* JADX INFO: Access modifiers changed from: package-private */
    public static IRongCoreEnum.CoreErrorCode checkGroupIds(List<String> groupIds, int max) {
        if (groupIds == null || groupIds.isEmpty()) {
            return IRongCoreEnum.CoreErrorCode.INVALID_PARAMETER_GROUP_IDS;
        }
        if (groupIds.size() > max) {
            return IRongCoreEnum.CoreErrorCode.INVALID_PARAMETER_GROUP_IDS;
        }
        Iterator<String> it = groupIds.iterator();
        while (it.hasNext()) {
            if (isTargetIdInvalid(it.next())) {
                return IRongCoreEnum.CoreErrorCode.INVALID_PARAMETER_GROUP_IDS;
            }
        }
        return IRongCoreEnum.CoreErrorCode.SUCCESS;
    }

    static IRongCoreEnum.CoreErrorCode checkGroupIds(List<String> groupIds) {
        return checkGroupIds(groupIds, Integer.MAX_VALUE);
    }

    /* JADX INFO: Access modifiers changed from: package-private */
    public static <T extends Enum<T>> IRongCoreEnum.CoreErrorCode checkEnums(T[] t, Class<T> c) {
        if (t == null || t.length == 0) {
            return getEnumErrorCode(c);
        }
        for (T t2 : t) {
            if (t2 == null) {
                return getEnumErrorCode(c);
            }
        }
        return IRongCoreEnum.CoreErrorCode.SUCCESS;
    }

    /* JADX INFO: Access modifiers changed from: package-private */
    public static <T extends Enum<T>> IRongCoreEnum.CoreErrorCode checkEnum(T t, Class<T> c) {
        return t == null ? getEnumErrorCode(c) : IRongCoreEnum.CoreErrorCode.SUCCESS;
    }

    private static <T extends Enum<T>> IRongCoreEnum.CoreErrorCode getEnumErrorCode(Class<T> clazz) {
        if (clazz == null) {
            return IRongCoreEnum.CoreErrorCode.SUCCESS;
        }
        if (clazz == UserProfileVisibility.class) {
            return IRongCoreEnum.CoreErrorCode.INVALID_PARAMETER_USER_PROFILE_VISIBILITY;
        }
        if (clazz == QueryFriendsDirectionType.class) {
            return IRongCoreEnum.CoreErrorCode.INVALID_PARAMETER_QUERY_FRIENDS_DIRECTION_TYPE;
        }
        if (clazz == GroupMemberRole.class) {
            return IRongCoreEnum.CoreErrorCode.INVALID_PARAMETER_GROUP_MEMBER_ROLE;
        }
        if (clazz == GroupApplicationDirection.class) {
            return IRongCoreEnum.CoreErrorCode.INVALID_PARAMETER_GROUP_APPLICATION_DIRECTION;
        }
        if (clazz == GroupApplicationStatus.class) {
            return IRongCoreEnum.CoreErrorCode.INVALID_PARAMETER_GROUP_APPLICATION_STATUS;
        }
        if (clazz == FriendApplicationType.class) {
            return IRongCoreEnum.CoreErrorCode.INVALID_PARAMETER_FRIEND_APPLICATION_TYPE;
        }
        if (clazz == FriendApplicationStatus.class) {
            return IRongCoreEnum.CoreErrorCode.INVALID_PARAMETER_FRIEND_APPLICATION_STATUS;
        }
        if (clazz == FriendAddPermission.class) {
            return IRongCoreEnum.CoreErrorCode.INVALID_PARAMETER_FRIEND_ADD_PERMISSION;
        }
        if (clazz == DirectionType.class) {
            return IRongCoreEnum.CoreErrorCode.INVALID_PARAMETER_DIRECTION_TYPE;
        }
        return IRongCoreEnum.CoreErrorCode.SUCCESS;
    }

    /* JADX INFO: Access modifiers changed from: package-private */
    public static IRongCoreEnum.CoreErrorCode checkPagingQueryOption(PagingQueryOption option, int maxCount) {
        if (option == null) {
            return IRongCoreEnum.CoreErrorCode.INVALID_PARAMETER_PAGING_QUERY_OPTION;
        }
        if (option.getCount() <= 0 || option.getCount() > maxCount) {
            return IRongCoreEnum.CoreErrorCode.INVALID_PARAMETER_COUNT;
        }
        return IRongCoreEnum.CoreErrorCode.SUCCESS;
    }

    static IRongCoreEnum.CoreErrorCode checkReadReceiptUsersOption(ReadReceiptUsersOption option, int maxCount) {
        if (option == null) {
            return IRongCoreEnum.CoreErrorCode.INVALID_PARAMETER_READ_RECEIPT_USERS_OPTION;
        }
        if (option.getPageCount() <= 0 || option.getPageCount() > maxCount) {
            return IRongCoreEnum.CoreErrorCode.INVALID_PARAMETER_COUNT;
        }
        return IRongCoreEnum.CoreErrorCode.SUCCESS;
    }

    /* JADX INFO: Access modifiers changed from: package-private */
    public static IRongCoreEnum.CoreErrorCode checkConversationsContainingRobotsOption(ConversationsContainingRobotsOption option, int maxCount) {
        if (option == null) {
            return IRongCoreEnum.CoreErrorCode.RC_INVALID_PARAMETER_TIMESTAMP;
        }
        if (option.getTimestamp() < 0) {
            return IRongCoreEnum.CoreErrorCode.RC_INVALID_PARAMETER_TIMESTAMP;
        }
        if (option.getConversationTypes().isEmpty()) {
            return IRongCoreEnum.CoreErrorCode.INVALID_PARAMETER_CONVERSATION_TYPE_LIST;
        }
        for (Conversation.ConversationType conversationType : option.getConversationTypes()) {
            if (conversationType != Conversation.ConversationType.PRIVATE && conversationType != Conversation.ConversationType.SYSTEM) {
                return IRongCoreEnum.CoreErrorCode.INVALID_PARAMETER_CONVERSATION_TYPE_LIST;
            }
        }
        if (option.getCount() <= 0 || option.getCount() > maxCount) {
            return IRongCoreEnum.CoreErrorCode.INVALID_PARAMETER_COUNT;
        }
        return IRongCoreEnum.CoreErrorCode.SUCCESS;
    }

    /* JADX INFO: Access modifiers changed from: package-private */
    public static IRongCoreEnum.CoreErrorCode checkNickname(String nickname, boolean nullable) {
        if (TextUtils.isEmpty(nickname)) {
            if (nullable) {
                return IRongCoreEnum.CoreErrorCode.SUCCESS;
            }
            return IRongCoreEnum.CoreErrorCode.INVALID_PARAMETER_NICK_NAME;
        }
        if (nickname.trim().isEmpty() || nickname.length() > 64) {
            return IRongCoreEnum.CoreErrorCode.INVALID_PARAMETER_NICK_NAME;
        }
        return IRongCoreEnum.CoreErrorCode.SUCCESS;
    }

    /* JADX INFO: Access modifiers changed from: package-private */
    public static IRongCoreEnum.CoreErrorCode checkExtra(String extra, boolean nullable) {
        if (TextUtils.isEmpty(extra)) {
            if (nullable) {
                return IRongCoreEnum.CoreErrorCode.SUCCESS;
            }
            return IRongCoreEnum.CoreErrorCode.INVALID_PARAMETER_EXTRA;
        }
        if (extra.length() > 128) {
            return IRongCoreEnum.CoreErrorCode.INVALID_PARAMETER_EXTRA;
        }
        return IRongCoreEnum.CoreErrorCode.SUCCESS;
    }

    /* JADX INFO: Access modifiers changed from: package-private */
    public static IRongCoreEnum.CoreErrorCode checkReason(String reason, int max) {
        if (TextUtils.isEmpty(reason)) {
            return IRongCoreEnum.CoreErrorCode.SUCCESS;
        }
        if (reason.length() > max) {
            return IRongCoreEnum.CoreErrorCode.INVALID_PARAMETER_REASON;
        }
        return IRongCoreEnum.CoreErrorCode.SUCCESS;
    }

    /* JADX INFO: Access modifiers changed from: package-private */
    public static IRongCoreEnum.CoreErrorCode checkRemark(String remark) {
        if (!TextUtils.isEmpty(remark) && (remark.trim().isEmpty() || remark.length() > 64)) {
            return IRongCoreEnum.CoreErrorCode.INVALID_PARAMETER_REMARK;
        }
        return IRongCoreEnum.CoreErrorCode.SUCCESS;
    }

    static IRongCoreEnum.CoreErrorCode checkTranslateMessagesParams(TranslateMessagesParams params) {
        if (params == null || params.getList() == null) {
            return IRongCoreEnum.CoreErrorCode.TRANSLATION_PARAMS_TYPE_INVALID;
        }
        if (params.getList().isEmpty() || params.getList().size() > 10) {
            return IRongCoreEnum.CoreErrorCode.TRANSLATION_PARAMS_LIST_INVALID;
        }
        if (params.getMode() == null) {
            return IRongCoreEnum.CoreErrorCode.INVALID_PARAMETER_TRANSLATE_MODE;
        }
        return IRongCoreEnum.CoreErrorCode.SUCCESS;
    }

    static IRongCoreEnum.CoreErrorCode checkTranslateTextsParams(TranslateTextsParams params) {
        if (params == null) {
            return IRongCoreEnum.CoreErrorCode.TRANSLATION_PARAMS_TYPE_INVALID;
        }
        if (params.getList() == null || params.getList().isEmpty() || params.getList().size() > 10) {
            return IRongCoreEnum.CoreErrorCode.TRANSLATION_PARAMS_LIST_INVALID;
        }
        if (params.getMode() == null) {
            return IRongCoreEnum.CoreErrorCode.INVALID_PARAMETER_TRANSLATE_MODE;
        }
        return IRongCoreEnum.CoreErrorCode.SUCCESS;
    }

    static String defaultChannelID(Conversation.ConversationType type, String targetChannelID) {
        return (Conversation.ConversationType.ULTRA_GROUP.equals(type) && TextUtils.isEmpty(targetChannelID) && NativeClient.getInstance().isOpenDefaultChannel()) ? CHANNEL_ID_RC_DEFAULT : targetChannelID == null ? "" : targetChannelID;
    }

    static String[] defaultChannelID(Conversation.ConversationType type, String[] targetChannelIDs) {
        if (targetChannelIDs == null || targetChannelIDs.length == 0) {
            return targetChannelIDs;
        }
        boolean z = Conversation.ConversationType.ULTRA_GROUP.equals(type) && NativeClient.getInstance().isOpenDefaultChannel();
        HashSet hashSet = new HashSet();
        for (String str : targetChannelIDs) {
            if (z && TextUtils.isEmpty(str)) {
                str = CHANNEL_ID_RC_DEFAULT;
            }
            hashSet.add(str);
        }
        return (String[]) hashSet.toArray(new String[0]);
    }

    static String defaultChannelID(int type, String targetChannelID) {
        return (Conversation.ConversationType.ULTRA_GROUP.getValue() == type && TextUtils.isEmpty(targetChannelID) && NativeClient.getInstance().isOpenDefaultChannel()) ? CHANNEL_ID_RC_DEFAULT : targetChannelID;
    }

    static String defaultChannelID(ConversationIdentifier i) {
        return i == null ? "" : defaultChannelID(i.getType(), i.getChannelId());
    }

    static String defaultChannelID(Conversation c) {
        return c == null ? "" : defaultChannelID(c.getConversationType(), c.getChannelId());
    }

    static String defaultChannelID(Message msg) {
        return msg == null ? "" : defaultChannelID(msg.getConversationType(), msg.getChannelId());
    }

    static String defaultUltraGroupChannelID(String targetChannelID) {
        return defaultChannelID(Conversation.ConversationType.ULTRA_GROUP, targetChannelID);
    }

    private static boolean isConversationTypeInvalid(Conversation.ConversationType conversationType) {
        boolean z = conversationType == null || Conversation.ConversationType.NONE.equals(conversationType);
        if (z) {
            RLog.e(TAG, "ConversationType is invalid");
        }
        return z;
    }

    private static boolean isConversationIdentifierInvalid(List<ConversationIdentifier> conversationIdentifierList, int maxSize) {
        boolean z = conversationIdentifierList == null || conversationIdentifierList.size() > maxSize;
        if (z) {
            RLog.e(TAG, "conversationIdentifierList is invalid");
        }
        return z;
    }

    private static boolean isTargetIdInvalid(String targetId) {
        boolean z = TextUtils.isEmpty(targetId) || targetId.length() > 64;
        if (z) {
            RLog.e(TAG, "the parameter of targetId is null!");
        }
        return z;
    }

    private static boolean isUserIdInvalid(String userid) {
        boolean z = TextUtils.isEmpty(userid) || userid.length() > 64;
        if (z) {
            RLog.e(TAG, "the parameter of userId is null!");
        }
        return z;
    }

    private static boolean isChannelIdInvalid(String channelId) {
        boolean z = channelId == null || channelId.length() > 20;
        if (z) {
            RLog.e(TAG, "channelId is invalid");
        }
        return z;
    }

    private static boolean isMessageUidInvalid(String uid) {
        boolean zIsEmpty = TextUtils.isEmpty(uid);
        if (zIsEmpty) {
            RLog.e(TAG, "messageUid is invalid");
        }
        return zIsEmpty;
    }

    private static boolean isMessageIdValid(long messageId) {
        boolean z = messageId <= 0;
        if (z) {
            RLog.e(TAG, "the messageId is null!");
        }
        return z;
    }

    private static boolean isTimeInvalid(long timestamp) {
        boolean z = timestamp < 0;
        if (z) {
            RLog.e(TAG, "time is invalid");
        }
        return z;
    }

    private static boolean isTimeInvalidContainZero(long timestamp) {
        boolean z = timestamp <= 0;
        if (z) {
            RLog.e(TAG, "time is invalid");
        }
        return z;
    }

    private static boolean isMessageContentInvalid(MessageContent messageContent) {
        boolean z = messageContent == null;
        if (z) {
            RLog.e(TAG, "messageContent is invalid");
        }
        return z;
    }

    private static boolean isMessageInvalid(Message message) {
        boolean z = message == null;
        if (z) {
            RLog.e(TAG, "message is invalid");
        }
        return z;
    }

    private static boolean isConversationTypeListInvalid(Conversation.ConversationType... conversationTypes) {
        boolean z = true;
        if (conversationTypes != null && conversationTypes.length != 0 && conversationTypes.length <= 300) {
            int length = conversationTypes.length;
            int i = 0;
            while (true) {
                if (i >= length) {
                    z = false;
                    break;
                }
                if (conversationTypes[i] == null) {
                    break;
                }
                i++;
            }
        }
        if (z) {
            RLog.e(TAG, "ConversationType array is invalid");
        }
        return z;
    }

    LibParamsVerify addAll(Task... tasks) {
        if (tasks != null && tasks.length > 0) {
            this.list.addAll(Arrays.asList(tasks));
        }
        return this;
    }

    boolean checkInvalid(Object callback) {
        IRongCoreEnum.CoreErrorCode coreErrorCodeVerify = verify();
        if (!checkInvalid(coreErrorCodeVerify)) {
            return false;
        }
        try {
            if (callback instanceof IRongCoreCallback.PageResultCallback) {
                ((IRongCoreCallback.PageResultCallback) callback).onFail(coreErrorCodeVerify);
            } else if (callback instanceof IRongCoreCallback.OperationCallback) {
                ((IRongCoreCallback.OperationCallback) callback).onFail(coreErrorCodeVerify);
            } else if (callback instanceof IRongCoreCallback.OperationCallbackEx) {
                ((IRongCoreCallback.OperationCallbackEx) callback).onFail(coreErrorCodeVerify, (IRongCoreEnum.CoreErrorCode) "");
            } else if (callback instanceof IRongCoreCallback.ResultCallback) {
                ((IRongCoreCallback.ResultCallback) callback).onFail(coreErrorCodeVerify);
            } else if (callback instanceof IRongCoreCallback.CreateGroupCallback) {
                ((IRongCoreCallback.CreateGroupCallback) callback).onFail(coreErrorCodeVerify, "");
            } else if (callback instanceof IRongCoreCallback.DefaultOperationCallbackEx) {
                ((IRongCoreCallback.DefaultOperationCallbackEx) callback).onFailure(coreErrorCodeVerify.getCode(), "");
            } else if (callback instanceof IRongCoreCallback.DefaultExamineCallback) {
                ((IRongCoreCallback.DefaultExamineCallback) callback).onFailure(coreErrorCodeVerify.getCode(), Collections.emptyList());
            }
            return true;
        } catch (Exception e) {
            RLog.e(TAG, "onFail", e);
            return true;
        }
    }

    private IRongCoreEnum.CoreErrorCode verify() {
        if (this.list.isEmpty()) {
            return IRongCoreEnum.CoreErrorCode.SUCCESS;
        }
        for (int i = 0; i < this.list.size(); i++) {
            IRongCoreEnum.CoreErrorCode coreErrorCodeVerify = this.list.get(i).verify();
            if (checkInvalid(coreErrorCodeVerify)) {
                return coreErrorCodeVerify;
            }
        }
        return IRongCoreEnum.CoreErrorCode.SUCCESS;
    }
}
