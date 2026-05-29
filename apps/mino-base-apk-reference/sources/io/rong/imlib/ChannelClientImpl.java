package io.rong.imlib;

import android.os.RemoteException;
import android.text.TextUtils;
import androidx.media3.extractor.text.ttml.TtmlNode;
import com.alipay.sdk.m.c0.d;
import com.alipay.sdk.m.w.a;
import com.alipay.sdk.m.y.l;
import com.dtf.toyger.base.face.ToygerFaceService;
import com.mobile.auth.gatewayauth.Constant;
import com.nirvana.tools.logger.cache.db.DBHelpTool;
import io.rong.common.CollectionUtils;
import io.rong.common.ExpansionUtils;
import io.rong.common.FileUtils;
import io.rong.common.SystemUtils;
import io.rong.common.fwlog.FwLog;
import io.rong.common.rlog.RLog;
import io.rong.imlib.IBooleanCallback;
import io.rong.imlib.IConversationChannelListener;
import io.rong.imlib.IDownloadMediaCallback;
import io.rong.imlib.IGetBatchRemoteUltraGroupMessageCallback;
import io.rong.imlib.IGetGroupMessageDeliverCallback;
import io.rong.imlib.IGetMessageReaderV4Callback;
import io.rong.imlib.IGetMessageWithProcessCallback;
import io.rong.imlib.IGetNotificationQuietHoursCallback;
import io.rong.imlib.IGetUltraGroupUnreadMentionedDigestsCallback;
import io.rong.imlib.IIntegerCallback;
import io.rong.imlib.ILongCallback;
import io.rong.imlib.IOperationCallback;
import io.rong.imlib.IProgressExResultCallback;
import io.rong.imlib.IProgressResultCallback;
import io.rong.imlib.IResultCallback;
import io.rong.imlib.IResultCallbackEx;
import io.rong.imlib.IRongCoreCallback;
import io.rong.imlib.IRongCoreEnum;
import io.rong.imlib.IRongCoreListener;
import io.rong.imlib.ISendMediaMessageCallback;
import io.rong.imlib.ISendMessageCallback;
import io.rong.imlib.ISendReadReceiptMessageCallback;
import io.rong.imlib.IStringCallback;
import io.rong.imlib.ReadReceiptV2Manager;
import io.rong.imlib.ReceiveUltraGroupEventListener;
import io.rong.imlib.RongCommonDefine;
import io.rong.imlib.databuried.TrackPoint;
import io.rong.imlib.filetransfer.sse.SSEManager;
import io.rong.imlib.ipc.IpcCallbackProxy;
import io.rong.imlib.model.ClearMessageOption;
import io.rong.imlib.model.Conversation;
import io.rong.imlib.model.ConversationIdentifier;
import io.rong.imlib.model.ConversationTopOption;
import io.rong.imlib.model.ConversationUnreadInfo;
import io.rong.imlib.model.GroupMessageDeliverUser;
import io.rong.imlib.model.GroupMessageReader;
import io.rong.imlib.model.HistoryMessageOption;
import io.rong.imlib.model.Message;
import io.rong.imlib.model.MessageContent;
import io.rong.imlib.model.MessageDigestInfo;
import io.rong.imlib.model.NotificationQuietHoursSetting;
import io.rong.imlib.model.ReadReceiptInfo;
import io.rong.imlib.model.ReadReceiptInfoV4;
import io.rong.imlib.model.RemoteHistoryMsgOption;
import io.rong.imlib.model.RemoteModelWrap;
import io.rong.imlib.model.RongListWrap;
import io.rong.imlib.model.SearchConversationResult;
import io.rong.imlib.model.SendMessageOption;
import io.rong.imlib.model.UltraGroupChannelChangeTypeInfo;
import io.rong.imlib.model.UltraGroupChannelDisbandedInfo;
import io.rong.imlib.model.UltraGroupChannelUserKickedInfo;
import io.rong.imlib.model.UltraGroupTypingStatusInfo;
import io.rong.imlib.params.ConversationBatchDeletionParams;
import io.rong.imlib.params.ConversationListOption;
import io.rong.imlib.params.ConversationTypeFilter;
import io.rong.imlib.stats.StatsDataManager;
import io.rong.imlib.typingmessage.TypingMessageManager;
import io.rong.imlib.typingmessage.TypingStatus;
import io.rong.imlib.typingmessage.TypingStatusMessage;
import io.rong.message.MediaMessageContent;
import io.rong.message.ReadReceiptMessage;
import io.rong.message.ReadReceiptResponseMessage;
import io.rong.message.RecallCommandMessage;
import io.rong.message.RecallNotificationMessage;
import io.rong.message.SyncReadStatusMessage;
import io.rong.message.TextMessage;
import io.rong.push.common.PushConst;
import io.rong.rtslog.RtsLogConst;
import java.util.ArrayList;
import java.util.Arrays;
import java.util.Collection;
import java.util.Collections;
import java.util.HashMap;
import java.util.HashSet;
import java.util.Iterator;
import java.util.List;
import java.util.Map;
import java.util.concurrent.CountDownLatch;
import java.util.concurrent.TimeUnit;
import java.util.regex.Pattern;

/* loaded from: classes2.dex */
public class ChannelClientImpl extends ChannelClient {
    private static final int CONVERSATION_NUMBER_OF_ONE_BATCH = 10;
    private static final String DELETE_MESSAGES = "deleteMessages";
    private static final int DIRECTIONAL_MESSAGE_MAX_USERS_SIZE = 300;
    private static final String GET_HISTORY_MESSAGES = "getHistoryMessages";
    public static final int KEY_WORLD_MAX_LENGTH = 1000;
    private static final int MESSAGE_NUMBER_OF_MENTION_MAX = 100;
    private static final int MESSAGE_NUMBER_OF_ONE_BATCH = 10;
    private static final int MESSAGE_UID_MAX_LENGTH = 64;
    private static final int SEARCH_LIMIT_MAX = 100;
    private static final String TAG = "ChannelClient";
    private static final int TARGET_ID_ARRAY_MAX_LENGTH = 20;
    private static final long TIME_OUT_INVOKE_IPC_METHOD = 1000;
    protected static IConversationChannelListener.ConversationChannelSyncConversationReadStatusListener mConversationChannelSyncConversationReadStatusListener;
    private IRongCoreListener.PushNotifyLevelListener pushNotifyLevelListener;
    private IRongCoreListener.UltraGroupChannelListener ultraGroupChannelListener;
    private IRongCoreListener.UltraGroupConversationListener ultraGroupConversationListener;
    private IRongCoreListener.UltraGroupMessageChangeListener ultraGroupMessageChangeListener;
    private IRongCoreListener.UltraGroupReadTimeListener ultraGroupReadTimeListener;
    private IRongCoreListener.UltraGroupTypingStatusListener ultraGroupTypingStatusListener;
    private IRongCoreListener.UserGroupStatusListener userGroupStatusListener;

    private int amendMessageCount(int count) {
        int i = count <= 0 ? 0 : count;
        if (count >= 100) {
            return 100;
        }
        return i;
    }

    @Deprecated
    public void onServiceConnected(IHandler iHandler) {
    }

    @Deprecated
    public void onServiceDisconnected() {
    }

    private ChannelClientImpl() {
    }

    public static ChannelClientImpl getInstanceForInterior() {
        return SingletonHolder.sInstance;
    }

    @Override // io.rong.imlib.ChannelClient
    @TrackPoint(tag = FwLog.DataBuriedTag.A_GET_CONVERSATION_LIST)
    public void getConversationList(final IRongCoreCallback.ResultCallback<List<Conversation>> callback, final String channelId) {
        HashMap map = new HashMap();
        map.put("channelId", channelId);
        final IRongCoreCallback.ResultCallback resultCallbackAdapter = DataBuriedHelper.adapter((IRongCoreCallback.ResultCallback) callback, FwLog.DataBuriedTag.A_GET_CONVERSATION_LIST, "io.rong.imlib.ChannelClientImpl", "getConversationList", (Boolean) false, (Map<String, Object>) map, (Boolean) false);
        if (resultCallbackAdapter == null) {
            RLog.e(TAG, "getConversationList callback is null");
        } else {
            if (LibParamsVerify.checkInvalid(LibParamsVerify.checkInit(), resultCallbackAdapter) || LibParamsVerify.checkInvalid(LibParamsVerify.checkChannelId(channelId), resultCallbackAdapter)) {
                return;
            }
            runOnWorkThreadForIpc(new IIpcAction() { // from class: io.rong.imlib.ChannelClientImpl.1
                @Override // io.rong.imlib.IIpcAction
                public void onAction(IHandler iHandler) throws Exception {
                    iHandler.getConversationListByBatch(channelId, 10, new ProgressResultCallback(resultCallbackAdapter));
                }

                @Override // io.rong.imlib.IIpcAction
                public void onIpcError(IRongCoreEnum.CoreErrorCode errorCode) {
                    RLog.e(ChannelClientImpl.TAG, "getConversationList" + errorCode);
                    resultCallbackAdapter.onFail(IRongCoreEnum.CoreErrorCode.IPC_DISCONNECT);
                }
            });
        }
    }

    @Override // io.rong.imlib.ChannelClient
    @TrackPoint(tag = FwLog.DataBuriedTag.A_GET_CONVERSATION_LIST_BY_FILTER)
    public void getConversationListByFilters(final List<ConversationTypeFilter> filters, final ConversationListOption option, final IRongCoreCallback.ResultCallback<List<Conversation>> callback) {
        HashMap map = new HashMap();
        map.put("filter", filters);
        map.put("option", option);
        final IRongCoreCallback.ResultCallback resultCallbackAdapter = DataBuriedHelper.adapter((IRongCoreCallback.ResultCallback) callback, FwLog.DataBuriedTag.A_GET_CONVERSATION_LIST_BY_FILTER, "io.rong.imlib.ChannelClientImpl", "getConversationListByFilters", (Boolean) false, (Map<String, Object>) map, (Boolean) false);
        if (resultCallbackAdapter == null) {
            RLog.e(TAG, "getConversationList callback is null");
            return;
        }
        if (LibParamsVerify.checkInvalid(LibParamsVerify.checkInit(), resultCallbackAdapter)) {
            return;
        }
        if (filters == null || filters.isEmpty() || filters.size() > 300) {
            resultCallbackAdapter.onError(IRongCoreEnum.CoreErrorCode.PARAMETER_ERROR);
            return;
        }
        for (ConversationTypeFilter conversationTypeFilter : filters) {
            if (LibParamsVerify.checkInvalid(LibParamsVerify.checkConversationType(conversationTypeFilter.getType()), resultCallbackAdapter) || LibParamsVerify.checkInvalid(LibParamsVerify.checkChannelId(conversationTypeFilter.getChannelId()), resultCallbackAdapter)) {
                return;
            }
        }
        if (option == null || option.getCount() <= 0) {
            resultCallbackAdapter.onError(IRongCoreEnum.CoreErrorCode.INVALID_PARAMETER_COUNT);
            return;
        }
        option.setCount(Math.min(300, option.getCount()));
        if (option.getStartTime() < 0) {
            resultCallbackAdapter.onError(IRongCoreEnum.CoreErrorCode.INVALID_PARAMETER_START_TIME);
        } else {
            runOnWorkThreadForIpc(new IIpcAction() { // from class: io.rong.imlib.ChannelClientImpl.2
                @Override // io.rong.imlib.IIpcAction
                public void onAction(IHandler iHandler) throws Exception {
                    iHandler.getConversationListByFilters(filters, option, new ProgressResultCallback(resultCallbackAdapter));
                }

                @Override // io.rong.imlib.IIpcAction
                public void onIpcError(IRongCoreEnum.CoreErrorCode errorCode) {
                    RLog.e(ChannelClientImpl.TAG, "getConversationListByFilters" + errorCode);
                    resultCallbackAdapter.onError(errorCode);
                }
            });
        }
    }

    @Override // io.rong.imlib.ChannelClient
    @TrackPoint(tag = FwLog.DataBuriedTag.A_GET_CONVERSATION_LIST)
    public void getConversationList(final String channelId, final IRongCoreCallback.ResultCallback<List<Conversation>> callback, final Conversation.ConversationType... conversationTypes) {
        HashMap map = new HashMap();
        map.put("channelId", channelId);
        map.put("conversationType", conversationTypes);
        final IRongCoreCallback.ResultCallback resultCallbackAdapter = DataBuriedHelper.adapter((IRongCoreCallback.ResultCallback) callback, FwLog.DataBuriedTag.A_GET_CONVERSATION_LIST, "io.rong.imlib.ChannelClientImpl", "getConversationList", (Boolean) false, (Map<String, Object>) map, (Boolean) false);
        if (resultCallbackAdapter == null) {
            RLog.e(TAG, "getConversationList callback is null");
        } else {
            if (LibParamsVerify.checkInvalid(LibParamsVerify.checkInit(), resultCallbackAdapter) || LibParamsVerify.checkInvalid(LibParamsVerify.checkChannelId(channelId), resultCallbackAdapter) || LibParamsVerify.checkInvalid(LibParamsVerify.checkConversationTypes(conversationTypes), resultCallbackAdapter)) {
                return;
            }
            runOnWorkThreadForIpc(new IIpcAction() { // from class: io.rong.imlib.ChannelClientImpl.3
                @Override // io.rong.imlib.IIpcAction
                public void onAction(IHandler iHandler) throws Exception {
                    iHandler.getConversationListOfTypesByBatch(channelId, ChannelClientImpl.this.convertTypes(conversationTypes), 10, new ProgressResultCallback(resultCallbackAdapter));
                }

                @Override // io.rong.imlib.IIpcAction
                public void onIpcError(IRongCoreEnum.CoreErrorCode errorCode) {
                    RLog.e(ChannelClientImpl.TAG, "getConversationList" + errorCode);
                    resultCallbackAdapter.onFail(errorCode);
                }
            });
        }
    }

    @Override // io.rong.imlib.ChannelClient
    @TrackPoint(tag = FwLog.DataBuriedTag.A_GET_TOP_CONVERSATION_LIST)
    public void getTopConversationList(final IRongCoreCallback.ResultCallback<List<Conversation>> callback, final String channelId, final Conversation.ConversationType... conversationTypes) {
        HashMap map = new HashMap();
        map.put("channelId", channelId);
        map.put("conversationTypes", conversationTypes);
        final IRongCoreCallback.ResultCallback resultCallbackAdapter = DataBuriedHelper.adapter((IRongCoreCallback.ResultCallback) callback, FwLog.DataBuriedTag.A_GET_TOP_CONVERSATION_LIST, "io.rong.imlib.ChannelClientImpl", "getTopConversationList", (Boolean) false, (Map<String, Object>) map, (Boolean) false);
        if (resultCallbackAdapter == null) {
            RLog.e(TAG, "getTopConversationList callback is null");
        } else {
            if (LibParamsVerify.checkInvalid(LibParamsVerify.checkInit(), resultCallbackAdapter) || LibParamsVerify.checkInvalid(LibParamsVerify.checkChannelId(channelId), resultCallbackAdapter) || LibParamsVerify.checkInvalid(LibParamsVerify.checkConversationTypes(conversationTypes), resultCallbackAdapter)) {
                return;
            }
            runOnWorkThreadForIpc(new IIpcAction() { // from class: io.rong.imlib.ChannelClientImpl.4
                @Override // io.rong.imlib.IIpcAction
                public void onAction(IHandler iHandler) throws Exception {
                    iHandler.getTopConversationList(ChannelClientImpl.this.convertTypes(conversationTypes), channelId, 10, new ProgressResultCallback(resultCallbackAdapter));
                }

                @Override // io.rong.imlib.IIpcAction
                public void onIpcError(IRongCoreEnum.CoreErrorCode errorCode) {
                    RLog.e(ChannelClientImpl.TAG, "getTopConversationList" + errorCode);
                    resultCallbackAdapter.onFail(IRongCoreEnum.CoreErrorCode.IPC_DISCONNECT);
                }
            });
        }
    }

    @Override // io.rong.imlib.ChannelClient
    public void getConversationListByPage(IRongCoreCallback.ResultCallback<List<Conversation>> callback, long timeStamp, int count, String channelId, Conversation.ConversationType... conversationTypes) {
        getConversationListByPage(callback, timeStamp, count, channelId, true, conversationTypes);
    }

    @Override // io.rong.imlib.ChannelClient
    @TrackPoint(tag = FwLog.DataBuriedTag.A_GET_CONVERSATION_LIST_BY_PAGE)
    public void getConversationListByPage(final IRongCoreCallback.ResultCallback<List<Conversation>> callback, final long timeStamp, final int count, final String channelId, final boolean topPriority, final Conversation.ConversationType... conversationTypes) {
        HashMap map = new HashMap();
        map.put("timeStamp", Long.valueOf(timeStamp));
        map.put(StatsDataManager.COUNT, Integer.valueOf(count));
        map.put("channelId", channelId);
        map.put("conversationTypes", conversationTypes);
        final IRongCoreCallback.ResultCallback resultCallbackAdapter = DataBuriedHelper.adapter((IRongCoreCallback.ResultCallback) callback, FwLog.DataBuriedTag.A_GET_CONVERSATION_LIST_BY_PAGE, "io.rong.imlib.ChannelClientImpl", "getConversationListByPage", (Boolean) false, (Map<String, Object>) map, (Boolean) false);
        if (resultCallbackAdapter == null || LibParamsVerify.checkInvalid(LibParamsVerify.checkInit(), resultCallbackAdapter) || LibParamsVerify.checkInvalid(LibParamsVerify.checkChannelId(channelId), resultCallbackAdapter) || LibParamsVerify.checkInvalid(LibParamsVerify.checkConversationTypes(conversationTypes), resultCallbackAdapter)) {
            return;
        }
        if (count <= 0) {
            resultCallbackAdapter.onFail(IRongCoreEnum.CoreErrorCode.INVALID_PARAMETER_COUNT);
        } else {
            runOnWorkThreadForIpc(new IIpcAction() { // from class: io.rong.imlib.ChannelClientImpl.5
                @Override // io.rong.imlib.IIpcAction
                public void onAction(IHandler iHandler) throws Exception {
                    iHandler.getConversationListByPage(ChannelClientImpl.this.convertTypes(conversationTypes), timeStamp, count, channelId, topPriority, 10, new ProgressResultCallback(resultCallbackAdapter));
                }

                @Override // io.rong.imlib.IIpcAction
                public void onIpcError(IRongCoreEnum.CoreErrorCode errorCode) {
                    RLog.e(ChannelClientImpl.TAG, "getConversationListByPage" + errorCode);
                    resultCallbackAdapter.onFail(IRongCoreEnum.CoreErrorCode.IPC_DISCONNECT);
                }
            });
        }
    }

    @Override // io.rong.imlib.ChannelClient
    @TrackPoint(tag = FwLog.DataBuriedTag.A_GET_BLOCKED_CONVERSATION_LIST)
    public void getBlockedConversationList(final IRongCoreCallback.ResultCallback<List<Conversation>> callback, final String channelId, final Conversation.ConversationType... conversationTypes) {
        HashMap map = new HashMap();
        map.put("channelId", channelId);
        map.put("conversationTypes", conversationTypes);
        final IRongCoreCallback.ResultCallback resultCallbackAdapter = DataBuriedHelper.adapter((IRongCoreCallback.ResultCallback) callback, FwLog.DataBuriedTag.A_GET_BLOCKED_CONVERSATION_LIST, "io.rong.imlib.ChannelClientImpl", "getBlockedConversationList", (Boolean) false, (Map<String, Object>) map, (Boolean) false);
        if (resultCallbackAdapter == null) {
            RLog.e(TAG, "getBlockedConversationList callback is null");
        } else {
            if (LibParamsVerify.checkInvalid(LibParamsVerify.checkInit(), resultCallbackAdapter) || LibParamsVerify.checkInvalid(LibParamsVerify.checkChannelId(channelId), resultCallbackAdapter) || LibParamsVerify.checkInvalid(LibParamsVerify.checkConversationTypes(conversationTypes), resultCallbackAdapter)) {
                return;
            }
            runOnCurrentThreadForIpc(new IIpcAction() { // from class: io.rong.imlib.ChannelClientImpl.6
                @Override // io.rong.imlib.IIpcAction
                public void onAction(IHandler iHandler) throws Exception {
                    iHandler.getBlockedConversationList(ChannelClientImpl.this.convertTypes(conversationTypes), channelId, new ProgressResultCallback(resultCallbackAdapter));
                }

                @Override // io.rong.imlib.IIpcAction
                public void onIpcError(IRongCoreEnum.CoreErrorCode errorCode) {
                    RLog.e(ChannelClientImpl.TAG, "getBlockedConversationList" + errorCode);
                    resultCallbackAdapter.onFail(IRongCoreEnum.CoreErrorCode.IPC_DISCONNECT);
                }
            });
        }
    }

    @Override // io.rong.imlib.ChannelClient
    @TrackPoint(tag = FwLog.DataBuriedTag.A_GET_UNREAD_CONVERSATION_LIST)
    public void getUnreadConversationList(final IRongCoreCallback.ResultCallback<List<Conversation>> callback, final Conversation.ConversationType... conversationTypes) {
        HashMap map = new HashMap();
        map.put("conversationTypes", conversationTypes);
        final IRongCoreCallback.ResultCallback resultCallbackAdapter = DataBuriedHelper.adapter((IRongCoreCallback.ResultCallback) callback, FwLog.DataBuriedTag.A_GET_UNREAD_CONVERSATION_LIST, "io.rong.imlib.ChannelClientImpl", "getUnreadConversationList", (Boolean) false, (Map<String, Object>) map, (Boolean) false);
        if (resultCallbackAdapter == null) {
            RLog.e(TAG, "getUnreadConversationList callback is null");
            return;
        }
        if (LibParamsVerify.checkInvalid(LibParamsVerify.checkInit(), resultCallbackAdapter) || LibParamsVerify.checkInvalid(LibParamsVerify.checkConversationTypes(conversationTypes), resultCallbackAdapter)) {
            return;
        }
        for (Conversation.ConversationType conversationType : conversationTypes) {
            if (!(Conversation.ConversationType.PRIVATE.equals(conversationType) || Conversation.ConversationType.GROUP.equals(conversationType) || Conversation.ConversationType.SYSTEM.equals(conversationType) || Conversation.ConversationType.ULTRA_GROUP.equals(conversationType))) {
                resultCallbackAdapter.onFail(IRongCoreEnum.CoreErrorCode.RC_INVALID_PARAMETER_CONVERSATION_TYPE_NOT_SUPPORT);
                return;
            }
        }
        runOnWorkThreadForIpc(new IIpcAction() { // from class: io.rong.imlib.ChannelClientImpl.7
            @Override // io.rong.imlib.IIpcAction
            public void onAction(IHandler iHandler) throws Exception {
                iHandler.getUnreadConversationListOfTypesByBatch(ChannelClientImpl.this.convertTypes(conversationTypes), 10, new ProgressResultCallback(resultCallbackAdapter));
            }

            @Override // io.rong.imlib.IIpcAction
            public void onIpcError(IRongCoreEnum.CoreErrorCode errorCode) {
                RLog.e(ChannelClientImpl.TAG, "getUnreadConversationList" + errorCode);
                resultCallbackAdapter.onFail(IRongCoreEnum.CoreErrorCode.IPC_DISCONNECT);
            }
        });
    }

    @Override // io.rong.imlib.ChannelClient
    @TrackPoint(tag = FwLog.DataBuriedTag.A_GET_CONVERSATION)
    public void getConversation(final Conversation.ConversationType conversationType, final String targetId, final String channelId, final IRongCoreCallback.ResultCallback<Conversation> callback) {
        HashMap map = new HashMap();
        map.put("conversationType", conversationType);
        map.put("targetId", targetId);
        map.put("channelId", channelId);
        final IRongCoreCallback.ResultCallback resultCallbackAdapter = DataBuriedHelper.adapter((IRongCoreCallback.ResultCallback) callback, FwLog.DataBuriedTag.A_GET_CONVERSATION, "io.rong.imlib.ChannelClientImpl", "getConversation", (Boolean) false, (Map<String, Object>) map, (Boolean) false);
        if (resultCallbackAdapter == null) {
            RLog.i(TAG, "getConversation callback is null");
        } else {
            if (LibParamsVerify.checkInvalid(LibParamsVerify.checkInit(), resultCallbackAdapter) || LibParamsVerify.checkInvalid(LibParamsVerify.checkConversationIdentifier(conversationType, targetId, channelId), resultCallbackAdapter)) {
                return;
            }
            runOnWorkThreadForIpc(new IIpcAction() { // from class: io.rong.imlib.ChannelClientImpl.8
                @Override // io.rong.imlib.IIpcAction
                public void onAction(IHandler iHandler) throws Exception {
                    iHandler.getConversation(conversationType.getValue(), targetId, channelId, new ResultCallback(resultCallbackAdapter));
                }

                @Override // io.rong.imlib.IIpcAction
                public void onIpcError(IRongCoreEnum.CoreErrorCode errorCode) {
                    RLog.e(ChannelClientImpl.TAG, "getConversation" + errorCode);
                    resultCallbackAdapter.onFail(IRongCoreEnum.CoreErrorCode.IPC_DISCONNECT);
                }
            });
        }
    }

    @Override // io.rong.imlib.ChannelClient
    @TrackPoint(tag = FwLog.DataBuriedTag.A_GET_CONVERSATIONS)
    public void getConversations(final List<ConversationIdentifier> conversationIdentifiers, final IRongCoreCallback.ResultCallback<List<Conversation>> callback) {
        HashMap map = new HashMap();
        map.put("conversationIdentifiers", conversationIdentifiers);
        final IRongCoreCallback.ResultCallback resultCallbackAdapter = DataBuriedHelper.adapter((IRongCoreCallback.ResultCallback) callback, FwLog.DataBuriedTag.A_GET_CONVERSATIONS, "io.rong.imlib.ChannelClientImpl", "getConversations", (Boolean) false, (Map<String, Object>) map, (Boolean) false);
        if (resultCallbackAdapter == null) {
            RLog.i(TAG, "getConversations callback is null");
            return;
        }
        if (LibParamsVerify.checkInvalid(LibParamsVerify.checkInit(), resultCallbackAdapter) || LibParamsVerify.checkInvalid(LibParamsVerify.checkConversationIdentifiersByBatch(conversationIdentifiers, 100), resultCallbackAdapter)) {
            return;
        }
        Iterator<ConversationIdentifier> it = conversationIdentifiers.iterator();
        while (it.hasNext()) {
            IRongCoreEnum.CoreErrorCode coreErrorCodeCheckRemoveConversationsType = checkRemoveConversationsType(it.next().getType());
            if (LibParamsVerify.checkInvalid(coreErrorCodeCheckRemoveConversationsType)) {
                RLog.e(TAG, "getConversations: conversation type not support");
                resultCallbackAdapter.onFail(coreErrorCodeCheckRemoveConversationsType);
                return;
            }
        }
        final ArrayList arrayList = new ArrayList(conversationIdentifiers);
        runOnWorkThreadForIpc(new IIpcAction() { // from class: io.rong.imlib.ChannelClientImpl.9
            @Override // io.rong.imlib.IIpcAction
            public void onAction(IHandler iHandler) throws Exception {
                iHandler.getConversations(arrayList, new ProgressResultCallback(resultCallbackAdapter));
            }

            @Override // io.rong.imlib.IIpcAction
            public void onIpcError(IRongCoreEnum.CoreErrorCode errorCode) {
                RLog.e(ChannelClientImpl.TAG, "getConversations" + errorCode);
                resultCallbackAdapter.onFail(IRongCoreEnum.CoreErrorCode.IPC_DISCONNECT);
            }
        });
    }

    /* JADX INFO: Access modifiers changed from: private */
    public boolean isMessageUidInvalid(String messageUid) {
        boolean z = TextUtils.isEmpty(messageUid) || messageUid.length() > 64;
        if (z) {
            RLog.e(TAG, "messageUid is invalid");
        }
        return z;
    }

    private boolean isConversationTypeInvalid(Conversation.ConversationType conversationType) {
        boolean z = conversationType == null;
        if (z) {
            RLog.e(TAG, "ConversationType is invalid");
        }
        return z;
    }

    private IRongCoreEnum.CoreErrorCode check(ClearMessageOption option) {
        if (option == null) {
            return IRongCoreEnum.CoreErrorCode.RC_INVALID_PARAMETER_CONVERSATION_IDENTIFIER;
        }
        IRongCoreEnum.CoreErrorCode coreErrorCodeCheckConversationIdentifier = LibParamsVerify.checkConversationIdentifier(option.getType(), option.getTargetId(), option.getChannelId());
        if (LibParamsVerify.checkInvalid(coreErrorCodeCheckConversationIdentifier)) {
            return coreErrorCodeCheckConversationIdentifier;
        }
        IRongCoreEnum.CoreErrorCode coreErrorCodeCheckTime = LibParamsVerify.checkTime(option.getTimestamp());
        if (LibParamsVerify.checkInvalid(coreErrorCodeCheckTime)) {
            return coreErrorCodeCheckTime;
        }
        if (!Conversation.ConversationType.PRIVATE.equals(option.getType()) && !Conversation.ConversationType.GROUP.equals(option.getType()) && !Conversation.ConversationType.SYSTEM.equals(option.getType()) && !Conversation.ConversationType.CHATROOM.equals(option.getType())) {
            return IRongCoreEnum.CoreErrorCode.RC_INVALID_PARAMETER_CONVERSATION_TYPE_NOT_SUPPORT;
        }
        return IRongCoreEnum.CoreErrorCode.SUCCESS;
    }

    private IRongCoreEnum.CoreErrorCode checkRemoveConversationsType(Conversation.ConversationType type) {
        if (!Conversation.ConversationType.PRIVATE.equals(type) && !Conversation.ConversationType.GROUP.equals(type) && !Conversation.ConversationType.SYSTEM.equals(type)) {
            return IRongCoreEnum.CoreErrorCode.RC_INVALID_PARAMETER_CONVERSATION_TYPE_NOT_SUPPORT;
        }
        return IRongCoreEnum.CoreErrorCode.SUCCESS;
    }

    @Override // io.rong.imlib.ChannelClient
    @TrackPoint(tag = FwLog.DataBuriedTag.A_UPDATE_CONVERSATION_INFO)
    public void updateConversationInfo(final Conversation.ConversationType conversationType, final String targetId, final String channelId, final String title, final String portrait, final IRongCoreCallback.ResultCallback<Boolean> callback) {
        HashMap map = new HashMap();
        map.put("targetId", targetId);
        map.put("channelId", channelId);
        map.put(d.w, title);
        map.put("portrait", portrait);
        final IRongCoreCallback.ResultCallback resultCallbackAdapter = DataBuriedHelper.adapter((IRongCoreCallback.ResultCallback) callback, FwLog.DataBuriedTag.A_UPDATE_CONVERSATION_INFO, "io.rong.imlib.ChannelClientImpl", "updateConversationInfo", (Boolean) false, (Map<String, Object>) map, (Boolean) true);
        if (LibParamsVerify.checkInvalid(LibParamsVerify.checkInit(), resultCallbackAdapter) || isUpdateConversationInfoParaInvalid(conversationType, targetId, channelId, title, portrait, resultCallbackAdapter)) {
            return;
        }
        runOnWorkThreadForIpc(new IIpcAction() { // from class: io.rong.imlib.ChannelClientImpl.10
            @Override // io.rong.imlib.IIpcAction
            public void onAction(IHandler iHandler) throws Exception {
                iHandler.updateConversationInfo(conversationType.getValue(), targetId, channelId, title, portrait, new BooleanCallback((IRongCoreCallback.ResultCallback<Boolean>) resultCallbackAdapter));
            }

            @Override // io.rong.imlib.IIpcAction
            public void onIpcError(IRongCoreEnum.CoreErrorCode errorCode) {
                RLog.e(ChannelClientImpl.TAG, "updateConversationInfo" + errorCode);
                IRongCoreCallback.ResultCallback resultCallback = resultCallbackAdapter;
                if (resultCallback != null) {
                    resultCallback.onFail(IRongCoreEnum.CoreErrorCode.IPC_DISCONNECT);
                }
            }
        });
    }

    private boolean isUpdateConversationInfoParaInvalid(Conversation.ConversationType conversationType, String targetId, String channelId, String title, String portrait, IRongCoreCallback.ResultCallback callback) {
        if (LibParamsVerify.checkInvalid(LibParamsVerify.checkConversationIdentifier(conversationType, targetId, channelId), callback)) {
            return true;
        }
        if (TextUtils.isEmpty(title) || TextUtils.isEmpty(title.trim())) {
            if (callback != null) {
                callback.onFail(IRongCoreEnum.CoreErrorCode.INVALID_PARAMETER_TITLE);
            }
            return true;
        }
        if (!TextUtils.isEmpty(portrait) && !TextUtils.isEmpty(portrait.trim())) {
            return false;
        }
        if (callback != null) {
            callback.onFail(IRongCoreEnum.CoreErrorCode.INVALID_PARAMETER_PORTRAIT);
        }
        return true;
    }

    @Override // io.rong.imlib.ChannelClient
    @TrackPoint(tag = FwLog.DataBuriedTag.A_REMOVE_CONVERSATION)
    public void removeConversation(final Conversation.ConversationType conversationType, final String targetId, final String channelId, final IRongCoreCallback.ResultCallback<Boolean> callback) {
        HashMap map = new HashMap();
        map.put("conversationType", conversationType);
        map.put("targetId", targetId);
        map.put("channelId", channelId);
        final IRongCoreCallback.ResultCallback resultCallbackAdapter = DataBuriedHelper.adapter((IRongCoreCallback.ResultCallback) callback, FwLog.DataBuriedTag.A_REMOVE_CONVERSATION, "io.rong.imlib.ChannelClientImpl", "removeConversation", (Boolean) false, (Map<String, Object>) map, (Boolean) true);
        if (LibParamsVerify.checkInvalid(LibParamsVerify.checkInit(), resultCallbackAdapter) || LibParamsVerify.checkInvalid(LibParamsVerify.checkConversationIdentifier(conversationType, targetId, channelId), resultCallbackAdapter) || LibParamsVerify.checkInvalid(LibParamsVerify.checkConnection(), resultCallbackAdapter)) {
            return;
        }
        runOnWorkThreadForIpc(new IIpcAction() { // from class: io.rong.imlib.ChannelClientImpl.11
            @Override // io.rong.imlib.IIpcAction
            public void onAction(IHandler iHandler) throws Exception {
                iHandler.removeConversation(conversationType.getValue(), targetId, channelId, new BooleanCallback((IRongCoreCallback.ResultCallback<Boolean>) resultCallbackAdapter));
            }

            @Override // io.rong.imlib.IIpcAction
            public void onIpcError(IRongCoreEnum.CoreErrorCode errorCode) {
                RLog.e(ChannelClientImpl.TAG, "removeConversation" + errorCode);
                IRongCoreCallback.ResultCallback resultCallback = resultCallbackAdapter;
                if (resultCallback != null) {
                    resultCallback.onFail(IRongCoreEnum.CoreErrorCode.IPC_DISCONNECT);
                }
            }
        });
    }

    @Override // io.rong.imlib.ChannelClient
    @TrackPoint(tag = FwLog.DataBuriedTag.A_REMOVE_CONVERSATION)
    public void removeConversation(final Conversation.ConversationType conversationType, final String targetId, final String channelId, final boolean isDeleteRemote, final IRongCoreCallback.OperationCallback callback) {
        HashMap map = new HashMap();
        map.put("conversationType", conversationType);
        map.put("targetId", targetId);
        map.put("channelId", channelId);
        map.put("isDeleteRemote", Boolean.valueOf(isDeleteRemote));
        final IRongCoreCallback.OperationCallback operationCallbackAdapter = DataBuriedHelper.adapter(callback, FwLog.DataBuriedTag.A_REMOVE_CONVERSATION, "io.rong.imlib.ChannelClientImpl", "removeConversation", (Boolean) false, (Map<String, Object>) map, (Boolean) true);
        if (!isDeleteRemote) {
            removeConversation(conversationType, targetId, channelId, new IRongCoreCallback.ResultCallback<Boolean>() { // from class: io.rong.imlib.ChannelClientImpl.12
                @Override // io.rong.imlib.IRongCoreCallback.ResultCallback
                public void onError(IRongCoreEnum.CoreErrorCode e) {
                }

                @Override // io.rong.imlib.IRongCoreCallback.ResultCallback
                public void onSuccess(Boolean aBoolean) {
                }

                @Override // io.rong.imlib.IRongCoreCallback.ResultCallback
                public void onCallback(Boolean aBoolean) {
                    IRongCoreCallback.OperationCallback operationCallback = operationCallbackAdapter;
                    if (operationCallback != null) {
                        operationCallback.onSuccess();
                    }
                }

                @Override // io.rong.imlib.IRongCoreCallback.ResultCallback
                public void onFail(int errorCode) {
                    IRongCoreCallback.OperationCallback operationCallback = operationCallbackAdapter;
                    if (operationCallback != null) {
                        operationCallback.onFail(errorCode);
                    }
                }

                @Override // io.rong.imlib.IRongCoreCallback.ResultCallback
                public void onFail(IRongCoreEnum.CoreErrorCode coreErrorCode) {
                    IRongCoreCallback.OperationCallback operationCallback = operationCallbackAdapter;
                    if (operationCallback != null) {
                        operationCallback.onFail(coreErrorCode);
                    }
                }
            });
        } else {
            if (LibParamsVerify.checkInvalid(LibParamsVerify.checkInit(), operationCallbackAdapter) || LibParamsVerify.checkInvalid(LibParamsVerify.checkConversationIdentifier(conversationType, targetId, channelId), operationCallbackAdapter) || LibParamsVerify.checkInvalid(LibParamsVerify.checkConnection(), operationCallbackAdapter)) {
                return;
            }
            final IRongCoreCallback.OperationCallback operationCallback = new IRongCoreCallback.OperationCallback() { // from class: io.rong.imlib.ChannelClientImpl.13
                @Override // io.rong.imlib.IRongCoreCallback.Callback
                public void onError(IRongCoreEnum.CoreErrorCode coreErrorCode) {
                }

                @Override // io.rong.imlib.IRongCoreCallback.Callback
                public void onSuccess() {
                }

                @Override // io.rong.imlib.IRongCoreCallback.Callback
                public void onCallback() {
                    ChannelClientImpl.this.removeConversation(conversationType, targetId, channelId, new IRongCoreCallback.ResultCallback<Boolean>() { // from class: io.rong.imlib.ChannelClientImpl.13.1
                        @Override // io.rong.imlib.IRongCoreCallback.ResultCallback
                        public void onError(IRongCoreEnum.CoreErrorCode e) {
                        }

                        @Override // io.rong.imlib.IRongCoreCallback.ResultCallback
                        public void onSuccess(Boolean aBoolean) {
                        }

                        @Override // io.rong.imlib.IRongCoreCallback.ResultCallback
                        public void onCallback(Boolean aBoolean) {
                            if (operationCallbackAdapter != null) {
                                operationCallbackAdapter.onCallback();
                            }
                        }

                        @Override // io.rong.imlib.IRongCoreCallback.ResultCallback
                        public void onFail(IRongCoreEnum.CoreErrorCode coreErrorCode) {
                            if (operationCallbackAdapter != null) {
                                operationCallbackAdapter.onFail(coreErrorCode);
                            }
                        }

                        @Override // io.rong.imlib.IRongCoreCallback.ResultCallback
                        public void onFail(int errorCode) {
                            if (operationCallbackAdapter != null) {
                                operationCallbackAdapter.onFail(errorCode);
                            }
                        }
                    });
                }

                @Override // io.rong.imlib.IRongCoreCallback.Callback
                public void onFail(int errorCode) {
                    IRongCoreCallback.OperationCallback operationCallback2 = operationCallbackAdapter;
                    if (operationCallback2 != null) {
                        operationCallback2.onFail(errorCode);
                    }
                }

                @Override // io.rong.imlib.IRongCoreCallback.Callback
                public void onFail(IRongCoreEnum.CoreErrorCode coreErrorCode) {
                    IRongCoreCallback.OperationCallback operationCallback2 = operationCallbackAdapter;
                    if (operationCallback2 != null) {
                        operationCallback2.onFail(coreErrorCode);
                    }
                }
            };
            runOnWorkThreadForIpc(new IIpcAction() { // from class: io.rong.imlib.ChannelClientImpl.14
                @Override // io.rong.imlib.IIpcAction
                public void onAction(IHandler iHandler) throws Exception {
                    iHandler.removeRemoteConversation(ConversationIdentifier.obtain(conversationType, targetId, channelId), new IRongCoreCallback.DefaultOperationCallback(operationCallback));
                }

                @Override // io.rong.imlib.IIpcAction
                public void onIpcError(IRongCoreEnum.CoreErrorCode errorCode) {
                    RLog.e(ChannelClientImpl.TAG, "removeConversation" + errorCode);
                    IRongCoreCallback.OperationCallback operationCallback2 = operationCallbackAdapter;
                    if (operationCallback2 != null) {
                        operationCallback2.onFail(IRongCoreEnum.CoreErrorCode.IPC_DISCONNECT);
                    }
                }
            });
        }
    }

    @Override // io.rong.imlib.ChannelClient
    @TrackPoint(tag = FwLog.DataBuriedTag.A_REMOVE_CONVERSATIONS)
    public void removeConversations(List<ConversationIdentifier> conversationIdentifiers, IRongCoreCallback.ResultCallback<Boolean> callback) {
        HashMap map = new HashMap();
        map.put("conversationIdentifiers", conversationIdentifiers);
        final IRongCoreCallback.ResultCallback resultCallbackAdapter = DataBuriedHelper.adapter((IRongCoreCallback.ResultCallback) callback, FwLog.DataBuriedTag.A_REMOVE_CONVERSATIONS, "io.rong.imlib.ChannelClientImpl", "removeConversations", (Boolean) false, (Map<String, Object>) map, (Boolean) true);
        if (LibParamsVerify.checkInvalid(LibParamsVerify.checkInit(), resultCallbackAdapter) || LibParamsVerify.checkInvalid(LibParamsVerify.checkConversationIdentifiersByBatch(conversationIdentifiers, 20), resultCallbackAdapter)) {
            return;
        }
        Iterator<ConversationIdentifier> it = conversationIdentifiers.iterator();
        while (it.hasNext()) {
            IRongCoreEnum.CoreErrorCode coreErrorCodeCheckRemoveConversationsType = checkRemoveConversationsType(it.next().getType());
            if (LibParamsVerify.checkInvalid(coreErrorCodeCheckRemoveConversationsType)) {
                RLog.e(TAG, "removeConversations: conversation type not support");
                if (resultCallbackAdapter != null) {
                    resultCallbackAdapter.onFail(coreErrorCodeCheckRemoveConversationsType);
                    return;
                }
                return;
            }
        }
        if (LibParamsVerify.checkInvalid(LibParamsVerify.checkConnection(), resultCallbackAdapter)) {
            return;
        }
        final ArrayList arrayList = new ArrayList(conversationIdentifiers);
        runOnWorkThreadForIpc(new IIpcAction() { // from class: io.rong.imlib.ChannelClientImpl.15
            @Override // io.rong.imlib.IIpcAction
            public void onAction(IHandler iHandler) throws Exception {
                iHandler.removeConversations(arrayList, new BooleanCallback((IRongCoreCallback.ResultCallback<Boolean>) resultCallbackAdapter));
            }

            @Override // io.rong.imlib.IIpcAction
            public void onIpcError(IRongCoreEnum.CoreErrorCode errorCode) {
                RLog.e(ChannelClientImpl.TAG, "removeConversations" + errorCode);
                IRongCoreCallback.ResultCallback resultCallback = resultCallbackAdapter;
                if (resultCallback != null) {
                    resultCallback.onFail(IRongCoreEnum.CoreErrorCode.IPC_DISCONNECT);
                }
            }
        });
    }

    @Override // io.rong.imlib.ChannelClient
    @TrackPoint(tag = FwLog.DataBuriedTag.A_BATCH_DELETE_CONVERSATIONS)
    public void batchDeleteConversations(final ConversationBatchDeletionParams params, final IRongCoreCallback.OperationCallback callback) {
        HashMap map = new HashMap();
        map.put("params", params);
        final IRongCoreCallback.OperationCallback operationCallbackAdapter = DataBuriedHelper.adapter(callback, FwLog.DataBuriedTag.A_BATCH_DELETE_CONVERSATIONS, "io.rong.imlib.ChannelClientImpl", "batchDeleteConversations", (Boolean) false, (Map<String, Object>) map, (Boolean) true);
        if (LibParamsVerify.checkInvalid(LibParamsVerify.checkInit(), operationCallbackAdapter) || LibParamsVerify.checkInvalid(LibParamsVerify.checkConversationBatchDeletionParams(params), operationCallbackAdapter)) {
            return;
        }
        Iterator<ConversationIdentifier> it = params.getIdentifiers().iterator();
        while (it.hasNext()) {
            ConversationIdentifier next = it.next();
            if (LibParamsVerify.checkInvalid(LibParamsVerify.checkConversationIdentifier(next)) || LibParamsVerify.checkInvalid(LibParamsVerify.checkConversationIdentifierType(next))) {
                it.remove();
            }
        }
        if (params.getIdentifiers().isEmpty()) {
            if (operationCallbackAdapter != null) {
                operationCallbackAdapter.onSuccess();
            }
        } else {
            if (LibParamsVerify.checkInvalid(LibParamsVerify.checkConnection(), operationCallbackAdapter)) {
                return;
            }
            runOnWorkThreadForIpc(new IIpcAction() { // from class: io.rong.imlib.ChannelClientImpl.16
                @Override // io.rong.imlib.IIpcAction
                public void onAction(IHandler iHandler) throws Exception {
                    iHandler.batchDeleteConversations(params, new IRongCoreCallback.DefaultOperationCallback(operationCallbackAdapter));
                }

                @Override // io.rong.imlib.IIpcAction
                public void onIpcError(IRongCoreEnum.CoreErrorCode errorCode) {
                    RLog.e(ChannelClientImpl.TAG, "batchDeleteConversations" + errorCode);
                    IRongCoreCallback.OperationCallback operationCallback = operationCallbackAdapter;
                    if (operationCallback != null) {
                        operationCallback.onFail(IRongCoreEnum.CoreErrorCode.IPC_DISCONNECT);
                    }
                }
            });
        }
    }

    @Override // io.rong.imlib.ChannelClient
    public void setConversationToTop(final Conversation.ConversationType conversationType, final String targetId, final String channelId, final boolean isTop, final IRongCoreCallback.ResultCallback<Boolean> callback) {
        setConversationToTop(conversationType, targetId, channelId, isTop, true, callback);
    }

    @Override // io.rong.imlib.ChannelClient
    public void setConversationToTop(final Conversation.ConversationType conversationType, final String targetId, final String channelId, final boolean isTop, final boolean needCreate, final IRongCoreCallback.ResultCallback<Boolean> callback) {
        setConversationToTop(conversationType, targetId, channelId, isTop, needCreate, false, callback);
    }

    @Override // io.rong.imlib.ChannelClient
    @TrackPoint(tag = FwLog.DataBuriedTag.A_SET_CONVERSATION_TO_TOP)
    public void setConversationToTop(final Conversation.ConversationType conversationType, final String targetId, final String channelId, final boolean isTop, final boolean needCreate, final boolean needUpdateTime, final IRongCoreCallback.ResultCallback<Boolean> callback) {
        HashMap map = new HashMap();
        map.put("conversationType", conversationType);
        map.put("targetId", targetId);
        map.put("channelId", channelId);
        map.put("isTop", Boolean.valueOf(isTop));
        map.put("needCreate", Boolean.valueOf(needCreate));
        map.put("needUpdateTime", Boolean.valueOf(needUpdateTime));
        final IRongCoreCallback.ResultCallback resultCallbackAdapter = DataBuriedHelper.adapter((IRongCoreCallback.ResultCallback) callback, FwLog.DataBuriedTag.A_SET_CONVERSATION_TO_TOP, "io.rong.imlib.ChannelClientImpl", "setConversationToTop", (Boolean) false, (Map<String, Object>) map, (Boolean) true);
        if (LibParamsVerify.checkInvalid(LibParamsVerify.checkInit(), resultCallbackAdapter) || LibParamsVerify.checkInvalid(LibParamsVerify.checkConversationIdentifier(conversationType, targetId, channelId), resultCallbackAdapter) || LibParamsVerify.checkInvalid(LibParamsVerify.checkConnection(), resultCallbackAdapter) || LibParamsVerify.checkInvalid(LibParamsVerify.checkUltraGroupWithChannelID(ConversationIdentifier.obtain(conversationType, targetId, channelId)), resultCallbackAdapter)) {
            return;
        }
        runOnWorkThreadForIpc(new IIpcAction() { // from class: io.rong.imlib.ChannelClientImpl.17
            @Override // io.rong.imlib.IIpcAction
            public void onAction(IHandler iHandler) throws Exception {
                iHandler.setConversationTopStatus(conversationType.getValue(), targetId, channelId, isTop, needCreate, needUpdateTime, new BooleanCallback((IRongCoreCallback.ResultCallback<Boolean>) resultCallbackAdapter));
            }

            @Override // io.rong.imlib.IIpcAction
            public void onIpcError(IRongCoreEnum.CoreErrorCode errorCode) {
                RLog.e(ChannelClientImpl.TAG, "setConversationToTop" + errorCode);
                IRongCoreCallback.ResultCallback resultCallback = resultCallbackAdapter;
                if (resultCallback != null) {
                    resultCallback.onFail(IRongCoreEnum.CoreErrorCode.IPC_DISCONNECT);
                }
            }
        });
    }

    @Override // io.rong.imlib.ChannelClient
    @TrackPoint(tag = FwLog.DataBuriedTag.A_SET_CONVERSATIONS_TO_TOP)
    public void setConversationsToTop(List<ConversationIdentifier> conversationIdentifiers, final boolean isTop, final boolean needCreate, IRongCoreCallback.ResultCallback<Boolean> callback) {
        HashMap map = new HashMap();
        map.put("conversationIdentifiers", conversationIdentifiers);
        map.put("isTop", Boolean.valueOf(isTop));
        map.put("needCreate", Boolean.valueOf(needCreate));
        final IRongCoreCallback.ResultCallback resultCallbackAdapter = DataBuriedHelper.adapter((IRongCoreCallback.ResultCallback) callback, FwLog.DataBuriedTag.A_SET_CONVERSATIONS_TO_TOP, "io.rong.imlib.ChannelClientImpl", "setConversationsToTop", (Boolean) false, (Map<String, Object>) map, (Boolean) true);
        if (LibParamsVerify.checkInvalid(LibParamsVerify.checkInit(), resultCallbackAdapter) || LibParamsVerify.checkInvalid(LibParamsVerify.checkConversationIdentifiersByBatch(conversationIdentifiers, 20), resultCallbackAdapter) || LibParamsVerify.checkInvalid(LibParamsVerify.checkConnection(), resultCallbackAdapter)) {
            return;
        }
        final ArrayList arrayList = new ArrayList(conversationIdentifiers);
        runOnWorkThreadForIpc(new IIpcAction() { // from class: io.rong.imlib.ChannelClientImpl.18
            @Override // io.rong.imlib.IIpcAction
            public void onAction(IHandler iHandler) throws Exception {
                iHandler.setConversationsTopStatus(arrayList, isTop, needCreate, new BooleanCallback((IRongCoreCallback.ResultCallback<Boolean>) resultCallbackAdapter));
            }

            @Override // io.rong.imlib.IIpcAction
            public void onIpcError(IRongCoreEnum.CoreErrorCode errorCode) {
                RLog.e(ChannelClientImpl.TAG, "setConversationsToTop" + errorCode);
                IRongCoreCallback.ResultCallback resultCallback = resultCallbackAdapter;
                if (resultCallback != null) {
                    resultCallback.onFail(IRongCoreEnum.CoreErrorCode.IPC_DISCONNECT);
                }
            }
        });
    }

    @Override // io.rong.imlib.ChannelClient
    @TrackPoint(tag = FwLog.DataBuriedTag.A_UPDATE_CONVERSATION_STATUS)
    public void setConversationsToTop(List<ConversationIdentifier> conversationIdentifiers, final boolean isTop, final ConversationTopOption option, IRongCoreCallback.ResultCallback<Boolean> callback) {
        HashMap map = new HashMap();
        map.put("conversationIdentifiers", conversationIdentifiers);
        map.put("isTop", Boolean.valueOf(isTop));
        map.put("option", option);
        final IRongCoreCallback.ResultCallback resultCallbackAdapter = DataBuriedHelper.adapter((IRongCoreCallback.ResultCallback) callback, FwLog.DataBuriedTag.A_UPDATE_CONVERSATION_STATUS, "io.rong.imlib.ChannelClientImpl", "setConversationsToTop", (Boolean) false, (Map<String, Object>) map, (Boolean) true);
        if (LibParamsVerify.checkInvalid(LibParamsVerify.checkInit(), resultCallbackAdapter) || LibParamsVerify.checkInvalid(LibParamsVerify.checkConversationIdentifiersByBatch(conversationIdentifiers, 20), resultCallbackAdapter)) {
            return;
        }
        for (ConversationIdentifier conversationIdentifier : conversationIdentifiers) {
            if (LibParamsVerify.checkInvalid(LibParamsVerify.checkConversationIdentifierType(conversationIdentifier), resultCallbackAdapter) || LibParamsVerify.checkInvalid(LibParamsVerify.checkUltraGroupWithChannelID(conversationIdentifier), resultCallbackAdapter)) {
                return;
            }
        }
        if (LibParamsVerify.checkInvalid(LibParamsVerify.checkConnection(), resultCallbackAdapter)) {
            return;
        }
        final ArrayList arrayList = new ArrayList(conversationIdentifiers);
        runOnWorkThreadForIpc(new IIpcAction() { // from class: io.rong.imlib.ChannelClientImpl.19
            @Override // io.rong.imlib.IIpcAction
            public void onAction(IHandler iHandler) throws Exception {
                iHandler.setConversationsToTop(arrayList, isTop, option, new BooleanCallback((IRongCoreCallback.ResultCallback<Boolean>) resultCallbackAdapter));
            }

            @Override // io.rong.imlib.IIpcAction
            public void onIpcError(IRongCoreEnum.CoreErrorCode errorCode) {
                RLog.e(ChannelClientImpl.TAG, "updateConversationStatus" + errorCode);
                IRongCoreCallback.ResultCallback resultCallback = resultCallbackAdapter;
                if (resultCallback != null) {
                    resultCallback.onFail(IRongCoreEnum.CoreErrorCode.IPC_DISCONNECT);
                }
            }
        });
    }

    @Override // io.rong.imlib.ChannelClient
    public void getTotalUnreadCount(final String channelId, final IRongCoreCallback.ResultCallback<Integer> callback) {
        getTotalUnreadCount(channelId, true, callback);
    }

    @Override // io.rong.imlib.ChannelClient
    @TrackPoint(tag = FwLog.DataBuriedTag.A_GET_TOTAL_UNREAD_COUNT)
    public void getTotalUnreadCount(final String channelId, final boolean containBlocked, final IRongCoreCallback.ResultCallback<Integer> callback) {
        HashMap map = new HashMap();
        map.put("channelId", channelId);
        map.put("containBlocked", Boolean.valueOf(containBlocked));
        final IRongCoreCallback.ResultCallback resultCallbackAdapter = DataBuriedHelper.adapter((IRongCoreCallback.ResultCallback) callback, FwLog.DataBuriedTag.A_GET_TOTAL_UNREAD_COUNT, "io.rong.imlib.ChannelClientImpl", "getTotalUnreadCount", (Boolean) false, (Map<String, Object>) map, (Boolean) false);
        if (resultCallbackAdapter == null) {
            RLog.i(TAG, "getTotalUnreadCount callback is null");
        } else {
            if (LibParamsVerify.checkInvalid(LibParamsVerify.checkInit(), resultCallbackAdapter) || LibParamsVerify.checkInvalid(LibParamsVerify.checkChannelId(channelId), resultCallbackAdapter)) {
                return;
            }
            runOnWorkThreadForIpc(new IIpcAction() { // from class: io.rong.imlib.ChannelClientImpl.20
                @Override // io.rong.imlib.IIpcAction
                public void onAction(IHandler iHandler) throws Exception {
                    iHandler.getTotalUnreadCount(channelId, containBlocked, new IntegerCallback(resultCallbackAdapter));
                }

                @Override // io.rong.imlib.IIpcAction
                public void onIpcError(IRongCoreEnum.CoreErrorCode errorCode) {
                    RLog.d(ChannelClientImpl.TAG, "getTotalUnreadCount " + errorCode);
                    resultCallbackAdapter.onFail(errorCode);
                }
            });
        }
    }

    @Override // io.rong.imlib.ChannelClient
    @TrackPoint(tag = FwLog.DataBuriedTag.A_GET_UNREAD_COUNT)
    public void getUnreadCount(final Conversation.ConversationType conversationType, final String targetId, final String channelId, final IRongCoreCallback.ResultCallback<Integer> callback) {
        HashMap map = new HashMap();
        map.put("conversationType", conversationType);
        map.put("targetId", targetId);
        map.put("channelId", channelId);
        final IRongCoreCallback.ResultCallback resultCallbackAdapter = DataBuriedHelper.adapter((IRongCoreCallback.ResultCallback) callback, FwLog.DataBuriedTag.A_GET_UNREAD_COUNT, "io.rong.imlib.ChannelClientImpl", "getUnreadCount", (Boolean) false, (Map<String, Object>) map, (Boolean) false);
        if (resultCallbackAdapter == null) {
            RLog.e(TAG, "getUnreadCount callback is null. Return directly!!!");
        } else {
            if (LibParamsVerify.checkInvalid(LibParamsVerify.checkInit(), resultCallbackAdapter) || LibParamsVerify.checkInvalid(LibParamsVerify.checkConversationIdentifier(conversationType, targetId, channelId), resultCallbackAdapter)) {
                return;
            }
            runOnWorkThreadForIpc(new IIpcAction() { // from class: io.rong.imlib.ChannelClientImpl.21
                @Override // io.rong.imlib.IIpcAction
                public void onAction(IHandler iHandler) throws Exception {
                    iHandler.getUnreadCountById(conversationType.getValue(), targetId, channelId, new IntegerCallback(resultCallbackAdapter));
                }

                @Override // io.rong.imlib.IIpcAction
                public void onIpcError(IRongCoreEnum.CoreErrorCode errorCode) {
                    RLog.e(ChannelClientImpl.TAG, "getUnreadCount " + errorCode);
                    resultCallbackAdapter.onFail(IRongCoreEnum.CoreErrorCode.IPC_DISCONNECT);
                }
            });
        }
    }

    @Override // io.rong.imlib.ChannelClient
    @TrackPoint(tag = FwLog.DataBuriedTag.A_GET_UNREAD_COUNT)
    public void getUnreadCount(final IRongCoreCallback.ResultCallback<Integer> callback, final String channelId, final Conversation.ConversationType... conversationTypes) {
        HashMap map = new HashMap();
        map.put("channelId", channelId);
        map.put("conversationTypes", conversationTypes);
        final IRongCoreCallback.ResultCallback resultCallbackAdapter = DataBuriedHelper.adapter((IRongCoreCallback.ResultCallback) callback, FwLog.DataBuriedTag.A_GET_UNREAD_COUNT, "io.rong.imlib.ChannelClientImpl", "getUnreadCount", (Boolean) false, (Map<String, Object>) map, (Boolean) false);
        if (resultCallbackAdapter == null) {
            RLog.e(TAG, "callback is null. Return directly!!!");
        } else {
            if (LibParamsVerify.checkInvalid(LibParamsVerify.checkInit(), resultCallbackAdapter) || LibParamsVerify.checkInvalid(LibParamsVerify.checkConversationTypes(conversationTypes), resultCallbackAdapter) || LibParamsVerify.checkInvalid(LibParamsVerify.checkChannelId(channelId), resultCallbackAdapter)) {
                return;
            }
            runOnWorkThreadForIpc(new IIpcAction() { // from class: io.rong.imlib.ChannelClientImpl.22
                @Override // io.rong.imlib.IIpcAction
                public void onAction(IHandler iHandler) throws Exception {
                    iHandler.getUnreadCount(channelId, ChannelClientImpl.this.convertTypes(conversationTypes), new IntegerCallback(resultCallbackAdapter));
                }

                @Override // io.rong.imlib.IIpcAction
                public void onIpcError(IRongCoreEnum.CoreErrorCode errorCode) {
                    RLog.e(ChannelClientImpl.TAG, "getUnreadCount " + errorCode);
                    resultCallbackAdapter.onFail(IRongCoreEnum.CoreErrorCode.IPC_DISCONNECT);
                }
            });
        }
    }

    @Override // io.rong.imlib.ChannelClient
    @TrackPoint(tag = FwLog.DataBuriedTag.A_GET_UNREAD_COUNT)
    public void getUnreadCount(final Conversation.ConversationType[] conversationTypes, final String channelId, final boolean containBlocked, final IRongCoreCallback.ResultCallback<Integer> callback) {
        HashMap map = new HashMap();
        map.put("conversationTypes", conversationTypes);
        map.put("channelId", channelId);
        map.put("containBlocked", Boolean.valueOf(containBlocked));
        final IRongCoreCallback.ResultCallback<Integer> resultCallbackAdapter = DataBuriedHelper.adapter((IRongCoreCallback.ResultCallback) callback, FwLog.DataBuriedTag.A_GET_UNREAD_COUNT, "io.rong.imlib.ChannelClientImpl", "getUnreadCount", (Boolean) false, (Map<String, Object>) map, (Boolean) false);
        if (resultCallbackAdapter == null) {
            RLog.e(TAG, "getUnreadCount callback is null. Return directly!!!");
        } else {
            if (LibParamsVerify.checkInvalid(LibParamsVerify.checkInit(), resultCallbackAdapter) || isGetUnreadCountParaInvalid(conversationTypes, channelId, resultCallbackAdapter)) {
                return;
            }
            runOnWorkThreadForIpc(new IIpcAction() { // from class: io.rong.imlib.ChannelClientImpl.23
                @Override // io.rong.imlib.IIpcAction
                public void onAction(IHandler iHandler) throws Exception {
                    iHandler.getUnreadCountWithDND(channelId, ChannelClientImpl.this.convertTypes(conversationTypes), containBlocked, new IntegerCallback(resultCallbackAdapter));
                }

                @Override // io.rong.imlib.IIpcAction
                public void onIpcError(IRongCoreEnum.CoreErrorCode errorCode) {
                    RLog.e(ChannelClientImpl.TAG, "getUnreadCount" + errorCode);
                    resultCallbackAdapter.onFail(IRongCoreEnum.CoreErrorCode.IPC_DISCONNECT);
                }
            });
        }
    }

    private boolean isGetUnreadCountParaInvalid(Conversation.ConversationType[] conversationTypes, String channelId, IRongCoreCallback.ResultCallback<Integer> callback) {
        if (conversationTypes != null && conversationTypes.length != 0) {
            return LibParamsVerify.checkInvalid(LibParamsVerify.checkChannelId(channelId), callback);
        }
        RLog.e(TAG, "conversationTypes is null. Return directly!!!");
        if (callback != null) {
            callback.onFail(IRongCoreEnum.CoreErrorCode.RC_INVALID_PARAMETER_CONVERSATION_TYPE);
        }
        return true;
    }

    @Override // io.rong.imlib.ChannelClient
    @TrackPoint(tag = FwLog.DataBuriedTag.A_GET_MSG_COUNT)
    public void getMessageCount(final Conversation.ConversationType conversationType, final String targetId, final String channelId, final IRongCoreCallback.ResultCallback<Integer> callback) {
        HashMap map = new HashMap();
        map.put("channelId", channelId);
        final IRongCoreCallback.ResultCallback resultCallbackAdapter = DataBuriedHelper.adapter((IRongCoreCallback.ResultCallback) callback, FwLog.DataBuriedTag.A_GET_MSG_COUNT, "io.rong.imlib.ChannelClientImpl", "getMessageCount", (Boolean) false, (Map<String, Object>) map, (Boolean) false);
        if (resultCallbackAdapter == null) {
            RLog.e(TAG, "getMessageCount callback is null. Return directly!!!");
        } else {
            if (LibParamsVerify.checkInvalid(LibParamsVerify.checkInit(), resultCallbackAdapter) || LibParamsVerify.checkInvalid(LibParamsVerify.checkConversationIdentifier(conversationType, targetId, channelId), resultCallbackAdapter)) {
                return;
            }
            runOnWorkThreadForIpc(new IIpcAction() { // from class: io.rong.imlib.ChannelClientImpl.24
                @Override // io.rong.imlib.IIpcAction
                public void onAction(IHandler iHandler) throws Exception {
                    iHandler.getMessageCount(conversationType.getValue(), targetId, channelId, new IntegerCallback(resultCallbackAdapter));
                }

                @Override // io.rong.imlib.IIpcAction
                public void onIpcError(IRongCoreEnum.CoreErrorCode errorCode) {
                    RLog.e(ChannelClientImpl.TAG, "getMessageCount " + errorCode);
                    resultCallbackAdapter.onFail(IRongCoreEnum.CoreErrorCode.IPC_DISCONNECT);
                }
            });
        }
    }

    @Override // io.rong.imlib.ChannelClient
    @TrackPoint(tag = FwLog.DataBuriedTag.A_GET_LATEST_MSGS)
    public void getLatestMessages(final Conversation.ConversationType conversationType, final String targetId, final String channelId, final int count, final IRongCoreCallback.ResultCallback<List<Message>> callback) {
        HashMap map = new HashMap();
        map.put("conversationType", conversationType);
        map.put("targetId", targetId);
        map.put("channelId", channelId);
        map.put(StatsDataManager.COUNT, Integer.valueOf(count));
        final IRongCoreCallback.ResultCallback resultCallbackAdapter = DataBuriedHelper.adapter((IRongCoreCallback.ResultCallback) callback, FwLog.DataBuriedTag.A_GET_LATEST_MSGS, "io.rong.imlib.ChannelClientImpl", "getLatestMessages", (Boolean) false, (Map<String, Object>) map, (Boolean) false);
        if (resultCallbackAdapter == null) {
            RLog.e(TAG, "getLatestMessages callback is null. Return directly!!!");
            return;
        }
        if (LibParamsVerify.checkInvalid(LibParamsVerify.checkInit(), resultCallbackAdapter)) {
            return;
        }
        if (count <= 0) {
            resultCallbackAdapter.onFail(IRongCoreEnum.CoreErrorCode.INVALID_PARAMETER_COUNT);
        } else {
            if (LibParamsVerify.checkInvalid(LibParamsVerify.checkConversationIdentifier(conversationType, targetId, channelId), resultCallbackAdapter)) {
                return;
            }
            runOnWorkThreadForIpc(new IIpcAction() { // from class: io.rong.imlib.ChannelClientImpl.25
                @Override // io.rong.imlib.IIpcAction
                public void onAction(IHandler iHandler) throws Exception {
                    Conversation conversation = new Conversation();
                    conversation.setConversationType(conversationType);
                    conversation.setTargetId(targetId);
                    conversation.setChannelId(channelId);
                    iHandler.getNewestMessages(conversation, count, new ProgressResultCallback(resultCallbackAdapter));
                }

                @Override // io.rong.imlib.IIpcAction
                public void onIpcError(IRongCoreEnum.CoreErrorCode errorCode) {
                    RLog.e(ChannelClientImpl.TAG, "getLatestMessages " + errorCode);
                    resultCallbackAdapter.onFail(IRongCoreEnum.CoreErrorCode.IPC_DISCONNECT);
                }
            });
        }
    }

    @Override // io.rong.imlib.ChannelClient
    @TrackPoint(tag = FwLog.DataBuriedTag.A_GET_HISTORY_MSGS)
    public void getHistoryMessages(final Conversation.ConversationType conversationType, final String targetId, final String channelId, final String objectName, final int oldestMessageId, final int count, final IRongCoreCallback.ResultCallback<List<Message>> callback) {
        HashMap map = new HashMap();
        map.put("conversationType", conversationType);
        map.put("targetId", targetId);
        map.put("channelId", channelId);
        map.put("objectName", objectName);
        map.put("oldestMessageId", Integer.valueOf(oldestMessageId));
        map.put(StatsDataManager.COUNT, Integer.valueOf(count));
        final IRongCoreCallback.ResultCallback resultCallbackAdapter = DataBuriedHelper.adapter((IRongCoreCallback.ResultCallback) callback, FwLog.DataBuriedTag.A_GET_HISTORY_MSGS, "io.rong.imlib.ChannelClientImpl", GET_HISTORY_MESSAGES, (Boolean) false, (Map<String, Object>) map, (Boolean) false);
        if (resultCallbackAdapter == null) {
            RLog.e(TAG, "getHistoryMessages callback is null. Return directly!!");
            return;
        }
        if (LibParamsVerify.checkInvalid(LibParamsVerify.checkInit(), resultCallbackAdapter) || LibParamsVerify.checkInvalid(LibParamsVerify.checkConversationIdentifier(conversationType, targetId, channelId), resultCallbackAdapter)) {
            return;
        }
        if (TextUtils.isEmpty(objectName)) {
            RLog.e(TAG, "objectName is error!");
            resultCallbackAdapter.onFail(IRongCoreEnum.CoreErrorCode.INVALID_PARAMETER_MESSAGE_OBJECT_NAME);
        } else if (count <= 0) {
            RLog.e(TAG, "count is error!");
            resultCallbackAdapter.onFail(IRongCoreEnum.CoreErrorCode.INVALID_PARAMETER_COUNT);
        } else {
            runOnWorkThreadForIpc(new IIpcAction() { // from class: io.rong.imlib.ChannelClientImpl.26
                @Override // io.rong.imlib.IIpcAction
                public void onAction(IHandler iHandler) throws Exception {
                    Conversation conversation = new Conversation();
                    conversation.setConversationType(conversationType);
                    conversation.setTargetId(targetId);
                    conversation.setChannelId(channelId);
                    iHandler.getOlderMessagesByObjectName(conversation, objectName, oldestMessageId, count, true, new ProgressResultCallback<Message>(resultCallbackAdapter) { // from class: io.rong.imlib.ChannelClientImpl.26.1
                        @Override // io.rong.imlib.ChannelClientImpl.ProgressResultCallback, io.rong.imlib.IProgressResultCallback
                        public void onComplete() {
                            if (getCallback() != null) {
                                getCallback().onCallback(ChannelClientImpl.this.filterDestructionMessage(conversationType, targetId, channelId, getResult()));
                            }
                        }
                    });
                }

                @Override // io.rong.imlib.IIpcAction
                public void onIpcError(IRongCoreEnum.CoreErrorCode errorCode) {
                    RLog.e(ChannelClientImpl.TAG, ChannelClientImpl.GET_HISTORY_MESSAGES + errorCode);
                    resultCallbackAdapter.onFail(IRongCoreEnum.CoreErrorCode.IPC_DISCONNECT);
                }
            });
        }
    }

    @Override // io.rong.imlib.ChannelClient
    @TrackPoint(tag = FwLog.DataBuriedTag.A_GET_HISTORY_MSGS)
    public void getHistoryMessages(final Conversation.ConversationType conversationType, final String targetId, final String channelId, final String objectName, final int baseMessageId, final int count, final RongCommonDefine.GetMessageDirection direction, final IRongCoreCallback.ResultCallback<List<Message>> callback) {
        HashMap map = new HashMap();
        map.put("conversationType", conversationType);
        map.put("targetId", targetId);
        map.put("channelId", channelId);
        map.put("objectName", objectName);
        map.put("baseMessageId", Integer.valueOf(baseMessageId));
        map.put(StatsDataManager.COUNT, Integer.valueOf(count));
        map.put("direction", direction);
        final IRongCoreCallback.ResultCallback resultCallbackAdapter = DataBuriedHelper.adapter((IRongCoreCallback.ResultCallback) callback, FwLog.DataBuriedTag.A_GET_HISTORY_MSGS, "io.rong.imlib.ChannelClientImpl", GET_HISTORY_MESSAGES, (Boolean) false, (Map<String, Object>) map, (Boolean) false);
        if (resultCallbackAdapter == null) {
            RLog.e(TAG, "getHistoryMessages callback is null. Return directly!");
            return;
        }
        if (LibParamsVerify.checkInvalid(LibParamsVerify.checkInit(), resultCallbackAdapter) || LibParamsVerify.checkInvalid(LibParamsVerify.checkConversationIdentifier(conversationType, targetId, channelId), resultCallbackAdapter)) {
            return;
        }
        if (TextUtils.isEmpty(objectName)) {
            RLog.e(TAG, "the parameter of objectName is error!");
            resultCallbackAdapter.onFail(IRongCoreEnum.CoreErrorCode.INVALID_PARAMETER_MESSAGE_OBJECT_NAME);
        } else if (count <= 0) {
            RLog.e(TAG, "the parameter of count is error!");
            resultCallbackAdapter.onFail(IRongCoreEnum.CoreErrorCode.INVALID_PARAMETER_COUNT);
        } else if (direction == null) {
            RLog.e(TAG, "the parameter of direction is error!");
            resultCallbackAdapter.onFail(IRongCoreEnum.CoreErrorCode.INVALID_PARAMETER_MESSAGE_DIRECTION);
        } else {
            runOnWorkThreadForIpc(new IIpcAction() { // from class: io.rong.imlib.ChannelClientImpl.27
                @Override // io.rong.imlib.IIpcAction
                public void onAction(IHandler iHandler) throws Exception {
                    Conversation conversation = new Conversation();
                    conversation.setConversationType(conversationType);
                    conversation.setTargetId(targetId);
                    conversation.setChannelId(channelId);
                    iHandler.getOlderMessagesByObjectName(conversation, objectName, baseMessageId, count, direction.equals(RongCommonDefine.GetMessageDirection.FRONT), new ProgressResultCallback<Message>(resultCallbackAdapter) { // from class: io.rong.imlib.ChannelClientImpl.27.1
                        @Override // io.rong.imlib.ChannelClientImpl.ProgressResultCallback, io.rong.imlib.IProgressResultCallback
                        public void onComplete() {
                            if (getCallback() != null) {
                                getCallback().onCallback(ChannelClientImpl.this.filterDestructionMessage(conversationType, targetId, channelId, getResult()));
                            }
                        }
                    });
                }

                @Override // io.rong.imlib.IIpcAction
                public void onIpcError(IRongCoreEnum.CoreErrorCode errorCode) {
                    RLog.e(ChannelClientImpl.TAG, ChannelClientImpl.GET_HISTORY_MESSAGES + errorCode);
                    resultCallbackAdapter.onFail(IRongCoreEnum.CoreErrorCode.IPC_DISCONNECT);
                }
            });
        }
    }

    @Override // io.rong.imlib.ChannelClient
    @TrackPoint(tag = FwLog.DataBuriedTag.A_GET_HISTORY_MSGS)
    public void getHistoryMessages(final Conversation.ConversationType conversationType, final String targetId, final String channelId, final List<String> objectNames, final long timestamp, final int count, final RongCommonDefine.GetMessageDirection direction, final IRongCoreCallback.ResultCallback<List<Message>> callback) {
        HashMap map = new HashMap();
        map.put("conversationType", conversationType);
        map.put("targetId", targetId);
        map.put("channelId", channelId);
        map.put("objectNames", objectNames);
        map.put("timestamp", Long.valueOf(timestamp));
        map.put(StatsDataManager.COUNT, Integer.valueOf(count));
        map.put("direction", direction);
        final IRongCoreCallback.ResultCallback resultCallbackAdapter = DataBuriedHelper.adapter((IRongCoreCallback.ResultCallback) callback, FwLog.DataBuriedTag.A_GET_HISTORY_MSGS, "io.rong.imlib.ChannelClientImpl", GET_HISTORY_MESSAGES, (Boolean) false, (Map<String, Object>) map, (Boolean) false);
        if (resultCallbackAdapter == null) {
            RLog.e(TAG, "getHistoryMessages callback is null. Return!");
            return;
        }
        if (LibParamsVerify.checkInvalid(LibParamsVerify.checkInit(), resultCallbackAdapter) || LibParamsVerify.checkInvalid(LibParamsVerify.checkConversationIdentifier(conversationType, targetId, channelId), resultCallbackAdapter)) {
            return;
        }
        if (count <= 0) {
            RLog.e(TAG, "the parameter count is error!");
            resultCallbackAdapter.onFail(IRongCoreEnum.CoreErrorCode.INVALID_PARAMETER_COUNT);
        } else if (objectNames == null || objectNames.isEmpty()) {
            RLog.e(TAG, "the parameter objectNames is error!");
            resultCallbackAdapter.onFail(IRongCoreEnum.CoreErrorCode.INVALID_PARAMETER_MESSAGE_OBJECT_NAME_LIST);
        } else if (direction == null) {
            RLog.e(TAG, "the parameter direction is error!");
            resultCallbackAdapter.onFail(IRongCoreEnum.CoreErrorCode.INVALID_PARAMETER_MESSAGE_DIRECTION);
        } else {
            runOnWorkThreadOnly(new Runnable() { // from class: io.rong.imlib.ChannelClientImpl.28
                @Override // java.lang.Runnable
                public void run() {
                    ChannelClientImpl.this.handlerHistoryMessage(conversationType, targetId, channelId, objectNames, timestamp, count, direction, resultCallbackAdapter);
                }
            });
        }
    }

    /* JADX INFO: Access modifiers changed from: private */
    public void handlerHistoryMessage(final Conversation.ConversationType conversationType, final String targetId, final String channelId, final List<String> objectNames, final long timestamp, final int count, final RongCommonDefine.GetMessageDirection direction, final IRongCoreCallback.ResultCallback<List<Message>> callback) {
        if (LibParamsVerify.checkInvalid(LibParamsVerify.checkConversationIdentifier(conversationType, targetId, channelId), callback)) {
            return;
        }
        final Conversation conversation = new Conversation();
        conversation.setConversationType(conversationType);
        conversation.setTargetId(targetId);
        conversation.setChannelId(channelId);
        runOnCurrentThreadForIpc(new IIpcAction() { // from class: io.rong.imlib.ChannelClientImpl.29
            @Override // io.rong.imlib.IIpcAction
            public void onAction(IHandler iHandler) throws Exception {
                iHandler.getOlderMessagesByObjectNames(conversation, objectNames, timestamp, count, direction.equals(RongCommonDefine.GetMessageDirection.FRONT), new ProgressResultCallback(callback));
            }

            @Override // io.rong.imlib.IIpcAction
            public void onIpcError(IRongCoreEnum.CoreErrorCode errorCode) {
                RLog.e(ChannelClientImpl.TAG, ChannelClientImpl.GET_HISTORY_MESSAGES + errorCode);
                IRongCoreCallback.ResultCallback resultCallback = callback;
                if (resultCallback != null) {
                    resultCallback.onFail(IRongCoreEnum.CoreErrorCode.IPC_DISCONNECT);
                }
            }
        });
    }

    @Override // io.rong.imlib.ChannelClient
    @TrackPoint(tag = FwLog.DataBuriedTag.A_GET_REMOTE_HISTORY_MSGS)
    public void getRemoteHistoryMessages(final Conversation.ConversationType conversationType, final String targetId, final String channelId, final long dateTime, final int count, final IRongCoreCallback.ResultCallback<List<Message>> callback) {
        HashMap map = new HashMap();
        map.put("conversationType", conversationType);
        map.put("targetId", targetId);
        map.put("channelId", channelId);
        map.put("dateTime", Long.valueOf(dateTime));
        map.put(StatsDataManager.COUNT, Integer.valueOf(count));
        IRongCoreCallback.ResultCallback resultCallbackAdapter = DataBuriedHelper.adapter((IRongCoreCallback.ResultCallback) callback, FwLog.DataBuriedTag.A_GET_REMOTE_HISTORY_MSGS, "io.rong.imlib.ChannelClientImpl", "getRemoteHistoryMessages", (Boolean) false, (Map<String, Object>) map, (Boolean) false);
        if (resultCallbackAdapter == null) {
            RLog.e(TAG, "getRemoteHistoryMessages callback is null. Return directly!!!");
            return;
        }
        if (LibParamsVerify.checkInvalid(LibParamsVerify.checkInit(), resultCallbackAdapter) || LibParamsVerify.checkInvalid(LibParamsVerify.checkConversationIdentifier(conversationType, targetId, channelId), resultCallbackAdapter) || LibParamsVerify.checkInvalid(LibParamsVerify.checkNotChatRoom(conversationType), resultCallbackAdapter) || LibParamsVerify.checkInvalid(LibParamsVerify.checkConnection(), resultCallbackAdapter)) {
            return;
        }
        final int iAmendMessageCount = amendMessageCount(count);
        final IpcCallbackProxy ipcCallbackProxy = new IpcCallbackProxy(resultCallbackAdapter);
        runOnWorkThreadForIpc(new IIpcAction() { // from class: io.rong.imlib.ChannelClientImpl.30
            @Override // io.rong.imlib.IIpcAction
            public void onAction(IHandler iHandler) throws Exception {
                Conversation conversation = new Conversation();
                conversation.setConversationType(conversationType);
                conversation.setTargetId(targetId);
                conversation.setChannelId(channelId);
                iHandler.getRemoteHistoryMessages(conversation, dateTime, iAmendMessageCount, new IResultCallbackEx.Stub() { // from class: io.rong.imlib.ChannelClientImpl.30.1
                    final List result = new ArrayList();

                    @Override // io.rong.imlib.IResultCallbackEx
                    public void onNext(final RemoteModelWrap model, long timestamp, boolean hasMsg) {
                        if (ipcCallbackProxy.callback == 0 || model == null || model.getContent() == null || !(model.getContent() instanceof RongListWrap)) {
                            return;
                        }
                        this.result.addAll(((RongListWrap) model.getContent()).getList());
                    }

                    /* JADX WARN: Multi-variable type inference failed */
                    @Override // io.rong.imlib.IResultCallbackEx
                    public void onFailure(final int errorCode) {
                        if (ipcCallbackProxy.callback != 0) {
                            ((IRongCoreCallback.ResultCallback) ipcCallbackProxy.callback).onFail(IRongCoreEnum.CoreErrorCode.valueOf(errorCode));
                            ipcCallbackProxy.callback = null;
                        }
                    }

                    /* JADX WARN: Multi-variable type inference failed */
                    @Override // io.rong.imlib.IResultCallbackEx
                    public void onComplete() {
                        if (ipcCallbackProxy.callback != 0) {
                            ((IRongCoreCallback.ResultCallback) ipcCallbackProxy.callback).onCallback(this.result);
                            ipcCallbackProxy.callback = null;
                        }
                    }
                });
            }

            /* JADX WARN: Multi-variable type inference failed */
            @Override // io.rong.imlib.IIpcAction
            public void onIpcError(IRongCoreEnum.CoreErrorCode errorCode) {
                RLog.e(ChannelClientImpl.TAG, "getRemoteHistoryMessages" + errorCode);
                if (ipcCallbackProxy.callback != 0) {
                    ((IRongCoreCallback.ResultCallback) ipcCallbackProxy.callback).onFail(IRongCoreEnum.CoreErrorCode.IPC_DISCONNECT);
                    ipcCallbackProxy.callback = null;
                }
            }
        });
    }

    @Override // io.rong.imlib.ChannelClient
    @TrackPoint(tag = FwLog.DataBuriedTag.A_GET_REMOTE_HISTORY_MSGS)
    public void getRemoteHistoryMessages(final Conversation.ConversationType conversationType, final String targetId, final String channelId, final RemoteHistoryMsgOption remoteHistoryMsgOption, final IRongCoreCallback.ResultCallback<List<Message>> callback) {
        HashMap map = new HashMap();
        map.put("conversationType", conversationType);
        map.put("targetId", targetId);
        map.put("channelId", channelId);
        map.put("remoteHistoryMsgOption", remoteHistoryMsgOption);
        IRongCoreCallback.ResultCallback resultCallbackAdapter = DataBuriedHelper.adapter((IRongCoreCallback.ResultCallback) callback, FwLog.DataBuriedTag.A_GET_REMOTE_HISTORY_MSGS, "io.rong.imlib.ChannelClientImpl", "getRemoteHistoryMessages", (Boolean) false, (Map<String, Object>) map, (Boolean) false);
        if (resultCallbackAdapter == null) {
            RLog.e(TAG, "getRemoteHistoryMessages callback is null. Return directly!!!");
            return;
        }
        if (LibParamsVerify.checkInvalid(LibParamsVerify.checkInit(), resultCallbackAdapter) || LibParamsVerify.checkInvalid(LibParamsVerify.checkConversationIdentifier(conversationType, targetId, channelId), resultCallbackAdapter) || LibParamsVerify.checkInvalid(LibParamsVerify.checkNotChatRoom(conversationType), resultCallbackAdapter)) {
            return;
        }
        if (remoteHistoryMsgOption == null) {
            resultCallbackAdapter.onFail(IRongCoreEnum.CoreErrorCode.RC_INVALID_PARAMETER_HISTORY_MESSAGE_OPTION_COUNT);
        } else {
            if (LibParamsVerify.checkInvalid(LibParamsVerify.checkConnection(), resultCallbackAdapter)) {
                return;
            }
            final IpcCallbackProxy ipcCallbackProxy = new IpcCallbackProxy(resultCallbackAdapter);
            runOnWorkThreadForIpc(new IIpcAction() { // from class: io.rong.imlib.ChannelClientImpl.31
                @Override // io.rong.imlib.IIpcAction
                public void onAction(IHandler iHandler) throws Exception {
                    Conversation conversation = new Conversation();
                    conversation.setConversationType(conversationType);
                    conversation.setTargetId(targetId);
                    conversation.setChannelId(channelId);
                    iHandler.getRemoteHistoryMessagesOption(conversation, remoteHistoryMsgOption, new IResultCallbackEx.Stub() { // from class: io.rong.imlib.ChannelClientImpl.31.1
                        final List result = new ArrayList();

                        @Override // io.rong.imlib.IResultCallbackEx
                        public void onNext(final RemoteModelWrap model, long timestamp, boolean hasMsg) {
                            if (ipcCallbackProxy.callback == 0 || model == null || model.getContent() == null || !(model.getContent() instanceof RongListWrap)) {
                                return;
                            }
                            this.result.addAll(((RongListWrap) model.getContent()).getList());
                        }

                        /* JADX WARN: Multi-variable type inference failed */
                        @Override // io.rong.imlib.IResultCallbackEx
                        public void onFailure(final int errorCode) {
                            if (ipcCallbackProxy.callback != 0) {
                                ((IRongCoreCallback.ResultCallback) ipcCallbackProxy.callback).onFail(IRongCoreEnum.CoreErrorCode.valueOf(errorCode));
                                ipcCallbackProxy.callback = null;
                            }
                        }

                        /* JADX WARN: Multi-variable type inference failed */
                        @Override // io.rong.imlib.IResultCallbackEx
                        public void onComplete() {
                            if (ipcCallbackProxy.callback != 0) {
                                ((IRongCoreCallback.ResultCallback) ipcCallbackProxy.callback).onCallback(this.result);
                                ipcCallbackProxy.callback = null;
                            }
                        }
                    });
                }

                /* JADX WARN: Multi-variable type inference failed */
                @Override // io.rong.imlib.IIpcAction
                public void onIpcError(IRongCoreEnum.CoreErrorCode errorCode) {
                    RLog.e(ChannelClientImpl.TAG, "getRemoteHistoryMessages " + errorCode);
                    if (ipcCallbackProxy.callback != 0) {
                        ((IRongCoreCallback.ResultCallback) ipcCallbackProxy.callback).onFail(IRongCoreEnum.CoreErrorCode.IPC_DISCONNECT);
                        ipcCallbackProxy.callback = null;
                    }
                }
            });
        }
    }

    @Override // io.rong.imlib.ChannelClient
    @TrackPoint(tag = FwLog.DataBuriedTag.A_CLEAN_REMOTE_HISTORY_MSGS)
    public void cleanRemoteHistoryMessages(final Conversation.ConversationType conversationType, final String targetId, final String channelId, final long recordTime, final IRongCoreCallback.OperationCallback callback) {
        HashMap map = new HashMap();
        map.put("conversationType", conversationType);
        map.put("targetId", targetId);
        map.put("channelId", channelId);
        map.put("recordTime", Long.valueOf(recordTime));
        IRongCoreCallback.OperationCallback operationCallbackAdapter = DataBuriedHelper.adapter(callback, FwLog.DataBuriedTag.A_CLEAN_REMOTE_HISTORY_MSGS, "io.rong.imlib.ChannelClientImpl", "cleanRemoteHistoryMessages", (Boolean) false, (Map<String, Object>) map, (Boolean) true);
        if (LibParamsVerify.checkInvalid(LibParamsVerify.checkInit(), operationCallbackAdapter) || LibParamsVerify.checkInvalid(LibParamsVerify.checkConversationIdentifier(conversationType, targetId, channelId), operationCallbackAdapter) || LibParamsVerify.checkInvalid(LibParamsVerify.checkConnection(), operationCallbackAdapter)) {
            return;
        }
        final IpcCallbackProxy ipcCallbackProxy = new IpcCallbackProxy(operationCallbackAdapter);
        runOnWorkThreadOnly(new Runnable() { // from class: io.rong.imlib.ChannelClientImpl.32
            @Override // java.lang.Runnable
            public void run() {
                ChannelClientImpl.this.cleanRemoteHistoryMessagesExecuteRun(ipcCallbackProxy, conversationType, targetId, channelId, recordTime);
            }
        });
    }

    /* JADX INFO: Access modifiers changed from: private */
    public void cleanRemoteHistoryMessagesExecuteRun(final IpcCallbackProxy<IRongCoreCallback.OperationCallback> ipcCallbackProxy, Conversation.ConversationType conversationType, String targetId, String channelId, final long recordTime) {
        final Conversation conversation = new Conversation();
        conversation.setConversationType(conversationType);
        conversation.setTargetId(targetId);
        conversation.setChannelId(channelId);
        runOnCurrentThreadForIpc(new IIpcAction() { // from class: io.rong.imlib.ChannelClientImpl.33
            @Override // io.rong.imlib.IIpcAction
            public void onAction(IHandler iHandler) throws Exception {
                iHandler.cleanRemoteHistoryMessages(conversation, recordTime, new IOperationCallback.Stub() { // from class: io.rong.imlib.ChannelClientImpl.33.1
                    /* JADX WARN: Multi-variable type inference failed */
                    @Override // io.rong.imlib.IOperationCallback
                    public void onComplete() {
                        if (ipcCallbackProxy.callback != 0) {
                            ((IRongCoreCallback.OperationCallback) ipcCallbackProxy.callback).onCallback();
                            ipcCallbackProxy.callback = null;
                        }
                    }

                    /* JADX WARN: Multi-variable type inference failed */
                    @Override // io.rong.imlib.IOperationCallback
                    public void onFailure(int errorCode) {
                        if (ipcCallbackProxy.callback != 0) {
                            ((IRongCoreCallback.OperationCallback) ipcCallbackProxy.callback).onFail(IRongCoreEnum.CoreErrorCode.valueOf(errorCode));
                            ipcCallbackProxy.callback = null;
                        }
                    }
                });
            }

            /* JADX WARN: Multi-variable type inference failed */
            @Override // io.rong.imlib.IIpcAction
            public void onIpcError(IRongCoreEnum.CoreErrorCode errorCode) {
                RLog.e(ChannelClientImpl.TAG, "cleanRemoteHistoryMessages" + errorCode);
                if (ipcCallbackProxy.callback != 0) {
                    ((IRongCoreCallback.OperationCallback) ipcCallbackProxy.callback).onFail(IRongCoreEnum.CoreErrorCode.IPC_DISCONNECT);
                    ipcCallbackProxy.callback = null;
                }
            }
        });
    }

    @Override // io.rong.imlib.ChannelClient
    @TrackPoint(tag = FwLog.DataBuriedTag.A_CLEAR_HISTORY_MSG)
    public void cleanHistoryMessages(final Conversation.ConversationType conversationType, final String targetId, final String channelId, final long recordTime, final boolean cleanRemote, final IRongCoreCallback.OperationCallback callback) {
        HashMap map = new HashMap();
        map.put("conversationType", conversationType);
        map.put("targetId", targetId);
        map.put("channelId", channelId);
        map.put("recordTime", Long.valueOf(recordTime));
        map.put("cleanRemote", Boolean.valueOf(cleanRemote));
        IRongCoreCallback.OperationCallback operationCallbackAdapter = DataBuriedHelper.adapter(callback, FwLog.DataBuriedTag.A_CLEAR_HISTORY_MSG, "io.rong.imlib.ChannelClientImpl", "cleanHistoryMessages", (Boolean) false, (Map<String, Object>) map, (Boolean) true);
        if (LibParamsVerify.checkInvalid(LibParamsVerify.checkInit(), operationCallbackAdapter) || LibParamsVerify.checkInvalid(LibParamsVerify.checkConversationIdentifier(conversationType, targetId, channelId), operationCallbackAdapter) || LibParamsVerify.checkInvalid(LibParamsVerify.checkConnection(), operationCallbackAdapter)) {
            return;
        }
        final IpcCallbackProxy ipcCallbackProxy = new IpcCallbackProxy(operationCallbackAdapter);
        runOnWorkThreadForIpc(new IIpcAction() { // from class: io.rong.imlib.ChannelClientImpl.34
            @Override // io.rong.imlib.IIpcAction
            public void onAction(IHandler iHandler) throws Exception {
                final Conversation conversation = new Conversation();
                conversation.setConversationType(conversationType);
                conversation.setTargetId(targetId);
                conversation.setChannelId(channelId);
                if (!cleanRemote) {
                    ChannelClientImpl.this.cleanLocalHistoryMessages(conversation, recordTime, ipcCallbackProxy);
                } else {
                    iHandler.cleanRemoteHistoryMessages(conversation, recordTime, new IOperationCallback.Stub() { // from class: io.rong.imlib.ChannelClientImpl.34.1
                        @Override // io.rong.imlib.IOperationCallback
                        public void onComplete() {
                            ChannelClientImpl.this.cleanLocalHistoryMessages(conversation, recordTime, ipcCallbackProxy);
                        }

                        /* JADX WARN: Multi-variable type inference failed */
                        @Override // io.rong.imlib.IOperationCallback
                        public void onFailure(int errorCode) {
                            RLog.e(ChannelClientImpl.TAG, "cleanHistoryMessages errorCode :" + errorCode);
                            if (ipcCallbackProxy.callback != 0) {
                                ((IRongCoreCallback.OperationCallback) ipcCallbackProxy.callback).onFail(IRongCoreEnum.CoreErrorCode.valueOf(errorCode));
                                ipcCallbackProxy.callback = null;
                            }
                        }
                    });
                }
            }

            /* JADX WARN: Multi-variable type inference failed */
            @Override // io.rong.imlib.IIpcAction
            public void onIpcError(IRongCoreEnum.CoreErrorCode errorCode) {
                RLog.e(ChannelClientImpl.TAG, "cleanHistoryMessages " + errorCode);
                if (ipcCallbackProxy.callback != 0) {
                    ((IRongCoreCallback.OperationCallback) ipcCallbackProxy.callback).onFail(errorCode);
                    ipcCallbackProxy.callback = null;
                }
            }
        });
    }

    /* JADX INFO: Access modifiers changed from: private */
    public void cleanLocalHistoryMessages(final Conversation conversation, final long recordTime, final IpcCallbackProxy<IRongCoreCallback.OperationCallback> ipcCallbackProxy) {
        runOnCurrentThreadForIpc(new IIpcAction() { // from class: io.rong.imlib.ChannelClientImpl.35
            @Override // io.rong.imlib.IIpcAction
            public void onAction(IHandler iHandler) throws Exception {
                iHandler.cleanHistoryMessages(conversation, recordTime, new IOperationCallback.Stub() { // from class: io.rong.imlib.ChannelClientImpl.35.1
                    /* JADX WARN: Multi-variable type inference failed */
                    @Override // io.rong.imlib.IOperationCallback
                    public void onComplete() {
                        if (ipcCallbackProxy.callback != 0) {
                            ((IRongCoreCallback.OperationCallback) ipcCallbackProxy.callback).onCallback();
                            ipcCallbackProxy.callback = null;
                        }
                    }

                    /* JADX WARN: Multi-variable type inference failed */
                    @Override // io.rong.imlib.IOperationCallback
                    public void onFailure(int errorCode) {
                        RLog.e(ChannelClientImpl.TAG, "cleanLocalHistoryMessages errorCode" + errorCode);
                        if (ipcCallbackProxy.callback != 0) {
                            ((IRongCoreCallback.OperationCallback) ipcCallbackProxy.callback).onFail(IRongCoreEnum.CoreErrorCode.valueOf(errorCode));
                            ipcCallbackProxy.callback = null;
                        }
                    }
                });
            }

            /* JADX WARN: Multi-variable type inference failed */
            @Override // io.rong.imlib.IIpcAction
            public void onIpcError(IRongCoreEnum.CoreErrorCode errorCode) {
                RLog.e(ChannelClientImpl.TAG, "cleanLocalHistoryMessages" + errorCode);
                if (ipcCallbackProxy.callback != 0) {
                    ((IRongCoreCallback.OperationCallback) ipcCallbackProxy.callback).onFail(IRongCoreEnum.CoreErrorCode.IPC_DISCONNECT);
                    ipcCallbackProxy.callback = null;
                }
            }
        });
    }

    @Override // io.rong.imlib.ChannelClient
    @TrackPoint(tag = FwLog.DataBuriedTag.A_GET_HISTORY_MSGS)
    public void getHistoryMessages(final Conversation.ConversationType conversationType, final String targetId, final int oldestMessageId, final int count, final String channelId, final IRongCoreCallback.ResultCallback<List<Message>> callback) {
        HashMap map = new HashMap();
        map.put("conversationType", conversationType);
        map.put("targetId", targetId);
        map.put("oldestMessageId", Integer.valueOf(oldestMessageId));
        map.put(StatsDataManager.COUNT, Integer.valueOf(count));
        map.put("channelId", channelId);
        final IRongCoreCallback.ResultCallback resultCallbackAdapter = DataBuriedHelper.adapter((IRongCoreCallback.ResultCallback) callback, FwLog.DataBuriedTag.A_GET_HISTORY_MSGS, "io.rong.imlib.ChannelClientImpl", GET_HISTORY_MESSAGES, (Boolean) false, (Map<String, Object>) map, (Boolean) false);
        if (resultCallbackAdapter == null) {
            RLog.e(TAG, "getHistoryMessages callback is null. Return directly!!!");
            return;
        }
        if (LibParamsVerify.checkInvalid(LibParamsVerify.checkInit(), resultCallbackAdapter) || LibParamsVerify.checkInvalid(LibParamsVerify.checkConversationIdentifier(conversationType, targetId, channelId), resultCallbackAdapter)) {
            return;
        }
        if (count <= 0) {
            RLog.e(TAG, "count is error!");
            resultCallbackAdapter.onFail(IRongCoreEnum.CoreErrorCode.INVALID_PARAMETER_COUNT);
        } else {
            runOnWorkThreadForIpc(new IIpcAction() { // from class: io.rong.imlib.ChannelClientImpl.36
                @Override // io.rong.imlib.IIpcAction
                public void onAction(IHandler iHandler) throws Exception {
                    Conversation conversation = new Conversation();
                    conversation.setConversationType(conversationType);
                    conversation.setTargetId(targetId);
                    conversation.setChannelId(channelId);
                    iHandler.getOlderMessages(conversation, oldestMessageId, count, new ProgressResultCallback<Message>(resultCallbackAdapter) { // from class: io.rong.imlib.ChannelClientImpl.36.1
                        @Override // io.rong.imlib.ChannelClientImpl.ProgressResultCallback, io.rong.imlib.IProgressResultCallback
                        public void onComplete() {
                            if (getCallback() != null) {
                                getCallback().onCallback(ChannelClientImpl.this.filterDestructionMessage(conversationType, targetId, channelId, getResult()));
                            }
                        }
                    });
                }

                @Override // io.rong.imlib.IIpcAction
                public void onIpcError(IRongCoreEnum.CoreErrorCode errorCode) {
                    RLog.e(ChannelClientImpl.TAG, ChannelClientImpl.DELETE_MESSAGES + errorCode);
                    resultCallbackAdapter.onFail(IRongCoreEnum.CoreErrorCode.IPC_DISCONNECT);
                }
            });
        }
    }

    @Override // io.rong.imlib.ChannelClient
    @TrackPoint(tag = FwLog.DataBuriedTag.A_DELETE_MSGS)
    public void deleteMessages(final Conversation.ConversationType conversationType, final String targetId, final String channelId, final IRongCoreCallback.ResultCallback<Boolean> callback) {
        HashMap map = new HashMap();
        map.put("conversationType", conversationType);
        map.put("targetId", targetId);
        map.put("channelId", channelId);
        final IRongCoreCallback.ResultCallback resultCallbackAdapter = DataBuriedHelper.adapter((IRongCoreCallback.ResultCallback) callback, FwLog.DataBuriedTag.A_DELETE_MSGS, "io.rong.imlib.ChannelClientImpl", DELETE_MESSAGES, (Boolean) false, (Map<String, Object>) map, (Boolean) true);
        if (LibParamsVerify.checkInvalid(LibParamsVerify.checkInit(), resultCallbackAdapter) || LibParamsVerify.checkInvalid(LibParamsVerify.checkConversationIdentifier(conversationType, targetId, channelId), resultCallbackAdapter)) {
            return;
        }
        runOnWorkThreadForIpc(new IIpcAction() { // from class: io.rong.imlib.ChannelClientImpl.37
            @Override // io.rong.imlib.IIpcAction
            public void onAction(IHandler iHandler) throws Exception {
                iHandler.deleteConversationMessage(conversationType.getValue(), targetId, channelId, new BooleanCallback((IRongCoreCallback.ResultCallback<Boolean>) resultCallbackAdapter));
            }

            @Override // io.rong.imlib.IIpcAction
            public void onIpcError(IRongCoreEnum.CoreErrorCode errorCode) {
                RLog.e(ChannelClientImpl.TAG, ChannelClientImpl.DELETE_MESSAGES + errorCode);
                IRongCoreCallback.ResultCallback resultCallback = resultCallbackAdapter;
                if (resultCallback != null) {
                    resultCallback.onFail(IRongCoreEnum.CoreErrorCode.IPC_DISCONNECT);
                }
            }
        });
    }

    @Override // io.rong.imlib.ChannelClient
    @TrackPoint(tag = FwLog.DataBuriedTag.A_DELETE_REMOTE_MSGS)
    public void deleteRemoteMessages(final Conversation.ConversationType conversationType, final String targetId, final String channelId, final Message[] messages, final IRongCoreCallback.OperationCallback callback) {
        HashMap map = new HashMap();
        map.put("conversationType", conversationType);
        map.put("targetId", targetId);
        map.put("channelId", channelId);
        map.put("messages", messages);
        IRongCoreCallback.OperationCallback operationCallbackAdapter = DataBuriedHelper.adapter(callback, FwLog.DataBuriedTag.A_DELETE_REMOTE_MSGS, "io.rong.imlib.ChannelClientImpl", "deleteRemoteMessages", (Boolean) false, (Map<String, Object>) map, (Boolean) true);
        if (LibParamsVerify.checkInvalid(LibParamsVerify.checkInit(), operationCallbackAdapter) || isDeleteRemoteMessagesParaInvalid(conversationType, targetId, channelId, messages, operationCallbackAdapter) || LibParamsVerify.checkInvalid(LibParamsVerify.checkConnection(), operationCallbackAdapter)) {
            return;
        }
        final IpcCallbackProxy ipcCallbackProxy = new IpcCallbackProxy(operationCallbackAdapter);
        runOnWorkThreadForIpc(new IIpcAction() { // from class: io.rong.imlib.ChannelClientImpl.38
            @Override // io.rong.imlib.IIpcAction
            public void onAction(IHandler iHandler) throws Exception {
                iHandler.deleteMessages(conversationType.getValue(), targetId, channelId, messages, new IRongCoreCallback.DefaultOperationCallback((IpcCallbackProxy<IRongCoreCallback.OperationCallback>) ipcCallbackProxy));
            }

            /* JADX WARN: Multi-variable type inference failed */
            @Override // io.rong.imlib.IIpcAction
            public void onIpcError(IRongCoreEnum.CoreErrorCode errorCode) {
                RLog.e(ChannelClientImpl.TAG, ChannelClientImpl.DELETE_MESSAGES + errorCode);
                if (ipcCallbackProxy.callback != 0) {
                    ((IRongCoreCallback.OperationCallback) ipcCallbackProxy.callback).onFail(IRongCoreEnum.CoreErrorCode.IPC_DISCONNECT);
                    ipcCallbackProxy.callback = null;
                }
            }
        });
    }

    private boolean isDeleteRemoteMessagesParaInvalid(Conversation.ConversationType conversationType, String targetId, String channelId, Message[] messages, IRongCoreCallback.OperationCallback callback) {
        if (LibParamsVerify.checkInvalid(LibParamsVerify.checkConversationIdentifier(conversationType, targetId, channelId), callback) || LibParamsVerify.checkInvalid(LibParamsVerify.checkNotChatRoom(conversationType), callback)) {
            return true;
        }
        if (messages != null && messages.length != 0 && messages.length <= 100) {
            return false;
        }
        RLog.e(TAG, "the messages size is error!");
        if (callback != null) {
            callback.onFail(IRongCoreEnum.CoreErrorCode.RC_INVALID_PARAMETER_MESSAGE_LIST);
        }
        return true;
    }

    @Override // io.rong.imlib.ChannelClient
    @TrackPoint(tag = FwLog.DataBuriedTag.A_CLEAR_MSGS)
    public void clearMessages(final Conversation.ConversationType conversationType, final String targetId, final String channelId, final IRongCoreCallback.ResultCallback<Boolean> callback) {
        HashMap map = new HashMap();
        map.put("conversationType", conversationType);
        map.put("targetId", targetId);
        map.put("channelId", channelId);
        final IRongCoreCallback.ResultCallback resultCallbackAdapter = DataBuriedHelper.adapter((IRongCoreCallback.ResultCallback) callback, FwLog.DataBuriedTag.A_CLEAR_MSGS, "io.rong.imlib.ChannelClientImpl", "clearMessages", (Boolean) false, (Map<String, Object>) map, (Boolean) true);
        if (LibParamsVerify.checkInvalid(LibParamsVerify.checkInit(), resultCallbackAdapter) || LibParamsVerify.checkInvalid(LibParamsVerify.checkConversationIdentifier(conversationType, targetId, channelId), resultCallbackAdapter)) {
            return;
        }
        runOnWorkThreadForIpc(new IIpcAction() { // from class: io.rong.imlib.ChannelClientImpl.39
            @Override // io.rong.imlib.IIpcAction
            public void onAction(IHandler iHandler) throws Exception {
                Conversation conversation = new Conversation();
                conversation.setConversationType(conversationType);
                conversation.setTargetId(targetId);
                conversation.setChannelId(channelId);
                iHandler.clearMessages(conversation, new BooleanCallback((IRongCoreCallback.ResultCallback<Boolean>) resultCallbackAdapter));
            }

            @Override // io.rong.imlib.IIpcAction
            public void onIpcError(IRongCoreEnum.CoreErrorCode errorCode) {
                RLog.e(ChannelClientImpl.TAG, "clearMessages" + errorCode);
                IRongCoreCallback.ResultCallback resultCallback = resultCallbackAdapter;
                if (resultCallback != null) {
                    resultCallback.onFail(IRongCoreEnum.CoreErrorCode.IPC_DISCONNECT);
                }
            }
        });
    }

    @Override // io.rong.imlib.ChannelClient
    @TrackPoint(tag = FwLog.DataBuriedTag.A_CLEAR_MSGS)
    public void clearMessages(List<ClearMessageOption> clearMessageOptions, IRongCoreCallback.ResultCallback<Boolean> callback) {
        HashMap map = new HashMap();
        map.put("clearMessageOptions", clearMessageOptions);
        final IRongCoreCallback.ResultCallback resultCallbackAdapter = DataBuriedHelper.adapter((IRongCoreCallback.ResultCallback) callback, FwLog.DataBuriedTag.A_CLEAR_MSGS, "io.rong.imlib.ChannelClientImpl", "clearMessages", (Boolean) false, (Map<String, Object>) map, (Boolean) true);
        if (LibParamsVerify.checkInvalid(LibParamsVerify.checkInit(), resultCallbackAdapter)) {
            return;
        }
        if (clearMessageOptions == null || clearMessageOptions.isEmpty() || clearMessageOptions.size() > 20) {
            RLog.e(TAG, "clearMessages: clearMessageOptionList invalid!");
            if (resultCallbackAdapter != null) {
                resultCallbackAdapter.onFail(IRongCoreEnum.CoreErrorCode.INVALID_PARAMETER_CLEAR_MESSAGE_OPTION_LIST);
                return;
            }
            return;
        }
        Iterator<ClearMessageOption> it = clearMessageOptions.iterator();
        while (it.hasNext()) {
            IRongCoreEnum.CoreErrorCode coreErrorCodeCheck = check(it.next());
            if (LibParamsVerify.checkInvalid(coreErrorCodeCheck)) {
                RLog.e(TAG, "clearMessages: ClearMessageOption invalid, e:" + coreErrorCodeCheck);
                if (resultCallbackAdapter != null) {
                    resultCallbackAdapter.onFail(coreErrorCodeCheck);
                    return;
                }
                return;
            }
        }
        final ArrayList arrayList = new ArrayList(clearMessageOptions);
        runOnWorkThreadForIpc(new IIpcAction() { // from class: io.rong.imlib.ChannelClientImpl.40
            @Override // io.rong.imlib.IIpcAction
            public void onAction(IHandler iHandler) throws Exception {
                iHandler.clearMessagesByBatch(arrayList, new BooleanCallback((IRongCoreCallback.ResultCallback<Boolean>) resultCallbackAdapter));
            }

            @Override // io.rong.imlib.IIpcAction
            public void onIpcError(IRongCoreEnum.CoreErrorCode errorCode) {
                RLog.e(ChannelClientImpl.TAG, "clearMessages" + errorCode);
                IRongCoreCallback.ResultCallback resultCallback = resultCallbackAdapter;
                if (resultCallback != null) {
                    resultCallback.onFail(IRongCoreEnum.CoreErrorCode.IPC_DISCONNECT);
                }
            }
        });
    }

    @Override // io.rong.imlib.ChannelClient
    @TrackPoint(tag = FwLog.DataBuriedTag.A_CLEAR_REMOTE_MSGS)
    public void clearRemoteMessages(List<ClearMessageOption> clearMessageOptions, final boolean isDeleteLocal, IRongCoreCallback.OperationCallback callback) {
        HashMap map = new HashMap();
        map.put("clearMessageOptions", clearMessageOptions);
        final IRongCoreCallback.OperationCallback operationCallbackAdapter = DataBuriedHelper.adapter(callback, FwLog.DataBuriedTag.A_CLEAR_REMOTE_MSGS, "io.rong.imlib.ChannelClientImpl", "clearRemoteMessages", (Boolean) false, (Map<String, Object>) map, (Boolean) true);
        if (LibParamsVerify.checkInvalid(LibParamsVerify.checkInit(), operationCallbackAdapter)) {
            return;
        }
        if (clearMessageOptions == null || clearMessageOptions.isEmpty() || clearMessageOptions.size() > 20) {
            RLog.e(TAG, "clearRemoteMessages: clearMessageOptionList invalid!");
            if (operationCallbackAdapter != null) {
                operationCallbackAdapter.onFail(IRongCoreEnum.CoreErrorCode.INVALID_PARAMETER_CLEAR_MESSAGE_OPTION_LIST);
                return;
            }
            return;
        }
        Iterator<ClearMessageOption> it = clearMessageOptions.iterator();
        while (it.hasNext()) {
            IRongCoreEnum.CoreErrorCode coreErrorCodeCheck = check(it.next());
            if (LibParamsVerify.checkInvalid(coreErrorCodeCheck)) {
                RLog.e(TAG, "clearRemoteMessages: ClearMessageOption invalid, e:" + coreErrorCodeCheck);
                if (operationCallbackAdapter != null) {
                    operationCallbackAdapter.onFail(coreErrorCodeCheck);
                    return;
                }
                return;
            }
        }
        if (LibParamsVerify.checkInvalid(LibParamsVerify.checkConnection(), operationCallbackAdapter)) {
            return;
        }
        final IpcCallbackProxy ipcCallbackProxy = new IpcCallbackProxy(operationCallbackAdapter);
        final ArrayList arrayList = new ArrayList(clearMessageOptions);
        runOnWorkThreadForIpc(new IIpcAction() { // from class: io.rong.imlib.ChannelClientImpl.41
            @Override // io.rong.imlib.IIpcAction
            public void onAction(IHandler iHandler) throws Exception {
                iHandler.clearRemoteMessagesByBatch(arrayList, isDeleteLocal, new IRongCoreCallback.DefaultOperationCallback((IpcCallbackProxy<IRongCoreCallback.OperationCallback>) ipcCallbackProxy));
            }

            @Override // io.rong.imlib.IIpcAction
            public void onIpcError(IRongCoreEnum.CoreErrorCode errorCode) {
                RLog.e(ChannelClientImpl.TAG, "clearRemoteMessages" + errorCode);
                IRongCoreCallback.OperationCallback operationCallback = operationCallbackAdapter;
                if (operationCallback != null) {
                    operationCallback.onFail(IRongCoreEnum.CoreErrorCode.IPC_DISCONNECT);
                }
            }
        });
    }

    @Override // io.rong.imlib.ChannelClient
    @TrackPoint(tag = FwLog.DataBuriedTag.A_CLEAR_MSGS_UNREAD_STATUS)
    public void clearMessagesUnreadStatus(final Conversation.ConversationType conversationType, final String targetId, final String channelId, final IRongCoreCallback.ResultCallback<Boolean> callback) {
        HashMap map = new HashMap();
        map.put("conversationType", conversationType);
        map.put("targetId", targetId);
        map.put("channelId", channelId);
        final IRongCoreCallback.ResultCallback resultCallbackAdapter = DataBuriedHelper.adapter((IRongCoreCallback.ResultCallback) callback, FwLog.DataBuriedTag.A_CLEAR_MSGS_UNREAD_STATUS, "io.rong.imlib.ChannelClientImpl", "clearMessagesUnreadStatus", (Boolean) false, (Map<String, Object>) map, (Boolean) true);
        if (LibParamsVerify.checkInvalid(LibParamsVerify.checkInit(), resultCallbackAdapter) || LibParamsVerify.checkInvalid(LibParamsVerify.checkConversationIdentifier(conversationType, targetId, channelId), resultCallbackAdapter) || LibParamsVerify.checkInvalid(LibParamsVerify.checkNotChatRoomAndUltraGroup(conversationType), resultCallbackAdapter)) {
            return;
        }
        runOnWorkThreadForIpc(new IIpcAction() { // from class: io.rong.imlib.ChannelClientImpl.42
            @Override // io.rong.imlib.IIpcAction
            public void onAction(IHandler iHandler) throws Exception {
                Conversation conversation = new Conversation();
                conversation.setConversationType(conversationType);
                conversation.setTargetId(targetId);
                conversation.setChannelId(channelId);
                iHandler.clearMessagesUnreadStatus(conversation, new BooleanCallback((IRongCoreCallback.ResultCallback<Boolean>) resultCallbackAdapter));
            }

            @Override // io.rong.imlib.IIpcAction
            public void onIpcError(IRongCoreEnum.CoreErrorCode errorCode) {
                RLog.e(ChannelClientImpl.TAG, "clearMessagesUnreadStatus" + errorCode);
                IRongCoreCallback.ResultCallback resultCallback = resultCallbackAdapter;
                if (resultCallback != null) {
                    resultCallback.onFail(IRongCoreEnum.CoreErrorCode.IPC_DISCONNECT);
                }
            }
        });
    }

    @Override // io.rong.imlib.ChannelClient
    @TrackPoint(tag = FwLog.DataBuriedTag.A_GET_DRAFT)
    public void getTextMessageDraft(final Conversation.ConversationType conversationType, final String targetId, final String channelId, final IRongCoreCallback.ResultCallback<String> callback) {
        HashMap map = new HashMap();
        map.put("conversationType", conversationType);
        map.put("targetId", targetId);
        map.put("channelId", channelId);
        final IRongCoreCallback.ResultCallback resultCallbackAdapter = DataBuriedHelper.adapter((IRongCoreCallback.ResultCallback) callback, FwLog.DataBuriedTag.A_GET_DRAFT, "io.rong.imlib.ChannelClientImpl", "getTextMessageDraft", (Boolean) false, (Map<String, Object>) map, (Boolean) false);
        if (resultCallbackAdapter == null) {
            RLog.e(TAG, "getTextMessageDraft callback is null. Return directly!!!");
            return;
        }
        if (LibParamsVerify.checkInvalid(LibParamsVerify.checkInit(), resultCallbackAdapter) || LibParamsVerify.checkInvalid(LibParamsVerify.checkConversationIdentifier(conversationType, targetId, channelId), resultCallbackAdapter)) {
            return;
        }
        final Conversation conversation = new Conversation();
        conversation.setConversationType(conversationType);
        conversation.setTargetId(targetId);
        conversation.setChannelId(channelId);
        runOnWorkThreadForIpc(new IIpcAction() { // from class: io.rong.imlib.ChannelClientImpl.43
            @Override // io.rong.imlib.IIpcAction
            public void onAction(IHandler iHandler) throws Exception {
                iHandler.getTextMessageDraft(conversation, new StringCallback(resultCallbackAdapter));
            }

            @Override // io.rong.imlib.IIpcAction
            public void onIpcError(IRongCoreEnum.CoreErrorCode errorCode) {
                RLog.e(ChannelClientImpl.TAG, "getTextMessageDraft" + errorCode);
                resultCallbackAdapter.onFail(IRongCoreEnum.CoreErrorCode.IPC_DISCONNECT);
            }
        });
    }

    @Override // io.rong.imlib.ChannelClient
    @TrackPoint(tag = FwLog.DataBuriedTag.A_SAVE_DRAFT)
    public void saveTextMessageDraft(Conversation.ConversationType conversationType, String targetId, String channelId, final String content, final IRongCoreCallback.ResultCallback<Boolean> callback) {
        HashMap map = new HashMap();
        map.put("conversationType", conversationType);
        map.put("targetId", targetId);
        map.put("channelId", channelId);
        map.put("content", content);
        final IRongCoreCallback.ResultCallback resultCallbackAdapter = DataBuriedHelper.adapter((IRongCoreCallback.ResultCallback) callback, FwLog.DataBuriedTag.A_SAVE_DRAFT, "io.rong.imlib.ChannelClientImpl", "saveTextMessageDraft", (Boolean) false, (Map<String, Object>) map, (Boolean) true);
        if (LibParamsVerify.checkInvalid(LibParamsVerify.checkInit(), resultCallbackAdapter) || LibParamsVerify.checkInvalid(LibParamsVerify.checkConversationIdentifier(conversationType, targetId, channelId), resultCallbackAdapter)) {
            return;
        }
        final Conversation conversation = new Conversation();
        conversation.setConversationType(conversationType);
        conversation.setTargetId(targetId);
        conversation.setChannelId(channelId);
        runOnWorkThreadForIpc(new IIpcAction() { // from class: io.rong.imlib.ChannelClientImpl.44
            @Override // io.rong.imlib.IIpcAction
            public void onAction(IHandler iHandler) throws Exception {
                iHandler.saveTextMessageDraft(conversation, content, new BooleanCallback((IRongCoreCallback.ResultCallback<Boolean>) resultCallbackAdapter));
            }

            @Override // io.rong.imlib.IIpcAction
            public void onIpcError(IRongCoreEnum.CoreErrorCode errorCode) {
                RLog.e(ChannelClientImpl.TAG, "saveTextMessageDraft" + errorCode);
                IRongCoreCallback.ResultCallback resultCallback = resultCallbackAdapter;
                if (resultCallback != null) {
                    resultCallback.onFail(IRongCoreEnum.CoreErrorCode.IPC_DISCONNECT);
                }
            }
        });
    }

    @Override // io.rong.imlib.ChannelClient
    @TrackPoint(tag = FwLog.DataBuriedTag.A_CLEAR_DRAFT)
    public void clearTextMessageDraft(Conversation.ConversationType conversationType, String targetId, String channelId, final IRongCoreCallback.ResultCallback<Boolean> callback) {
        HashMap map = new HashMap();
        map.put("conversationType", conversationType);
        map.put("targetId", targetId);
        map.put("channelId", channelId);
        final IRongCoreCallback.ResultCallback resultCallbackAdapter = DataBuriedHelper.adapter((IRongCoreCallback.ResultCallback) callback, FwLog.DataBuriedTag.A_CLEAR_DRAFT, "io.rong.imlib.ChannelClientImpl", "clearTextMessageDraft", (Boolean) false, (Map<String, Object>) map, (Boolean) true);
        if (LibParamsVerify.checkInvalid(LibParamsVerify.checkInit(), resultCallbackAdapter) || LibParamsVerify.checkInvalid(LibParamsVerify.checkConversationIdentifier(conversationType, targetId, channelId), resultCallbackAdapter)) {
            return;
        }
        final Conversation conversation = new Conversation();
        conversation.setConversationType(conversationType);
        conversation.setTargetId(targetId);
        conversation.setChannelId(channelId);
        runOnWorkThreadForIpc(new IIpcAction() { // from class: io.rong.imlib.ChannelClientImpl.45
            @Override // io.rong.imlib.IIpcAction
            public void onAction(IHandler iHandler) throws Exception {
                iHandler.clearTextMessageDraft(conversation, new BooleanCallback((IRongCoreCallback.ResultCallback<Boolean>) resultCallbackAdapter));
            }

            @Override // io.rong.imlib.IIpcAction
            public void onIpcError(IRongCoreEnum.CoreErrorCode errorCode) {
                RLog.e(ChannelClientImpl.TAG, "clearTextMessageDraft" + errorCode);
                IRongCoreCallback.ResultCallback resultCallback = resultCallbackAdapter;
                if (resultCallback != null) {
                    resultCallback.onFail(IRongCoreEnum.CoreErrorCode.IPC_DISCONNECT);
                }
            }
        });
    }

    @Override // io.rong.imlib.ChannelClient
    public void insertOutgoingMessage(final Conversation.ConversationType type, final String targetId, final String channelId, final Message.SentStatus sentStatus, final MessageContent content, final long sentTime, final IRongCoreCallback.ResultCallback<Message> resultCallback) {
        insertOutgoingMessage(type, targetId, channelId, false, sentStatus, content, sentTime, resultCallback);
    }

    @Override // io.rong.imlib.ChannelClient
    @TrackPoint(tag = FwLog.DataBuriedTag.A_INSERT_OUTGOING_MSG)
    public void insertOutgoingMessage(final Conversation.ConversationType type, final String targetId, final String channelId, final boolean canIncludeExpansion, final Message.SentStatus sentStatus, final MessageContent content, final long sentTime, final IRongCoreCallback.ResultCallback<Message> callback) {
        HashMap map = new HashMap();
        map.put("conversationType", type);
        map.put("targetId", targetId);
        map.put("channelId", channelId);
        map.put("canIncludeExpansion", Boolean.valueOf(canIncludeExpansion));
        map.put("sentStatus", sentStatus);
        map.put("content", content);
        map.put("sentTime", Long.valueOf(sentTime));
        IRongCoreCallback.ResultCallback<Message> resultCallbackAdapter = DataBuriedHelper.adapter((IRongCoreCallback.ResultCallback) callback, FwLog.DataBuriedTag.A_INSERT_OUTGOING_MSG, "io.rong.imlib.ChannelClientImpl", "insertOutgoingMessage", (Boolean) false, (Map<String, Object>) map, (Boolean) true);
        if (LibParamsVerify.checkInvalid(LibParamsVerify.checkInit(), resultCallbackAdapter)) {
            return;
        }
        Message messageObtain = Message.obtain(targetId, type, channelId, content);
        messageObtain.setSentTime(sentTime);
        messageObtain.setSentStatus(sentStatus);
        messageObtain.setSenderUserId(RongCoreClient.getInstance().getCurrentUserId());
        messageObtain.setMessageDirection(Message.MessageDirection.SEND);
        messageObtain.setCanIncludeExpansion(canIncludeExpansion);
        insertMessage(messageObtain, resultCallbackAdapter);
    }

    @Override // io.rong.imlib.ChannelClient
    @TrackPoint(tag = FwLog.DataBuriedTag.A_INSERT_INCOMING_MSG)
    public void insertIncomingMessage(final Conversation.ConversationType type, final String targetId, final String channelId, final String senderUserId, final Message.ReceivedStatus receivedStatus, final MessageContent content, final long sentTime, final IRongCoreCallback.ResultCallback<Message> callback) {
        HashMap map = new HashMap();
        map.put("conversationType", type);
        map.put("targetId", targetId);
        map.put("channelId", channelId);
        map.put("senderUserId", senderUserId);
        map.put("receivedStatus", receivedStatus);
        map.put("content", content);
        map.put("sentTime", Long.valueOf(sentTime));
        IRongCoreCallback.ResultCallback<Message> resultCallbackAdapter = DataBuriedHelper.adapter((IRongCoreCallback.ResultCallback) callback, FwLog.DataBuriedTag.A_INSERT_INCOMING_MSG, "io.rong.imlib.ChannelClientImpl", "insertIncomingMessage", (Boolean) false, (Map<String, Object>) map, (Boolean) true);
        if (LibParamsVerify.checkInvalid(LibParamsVerify.checkInit(), resultCallbackAdapter)) {
            return;
        }
        Message messageObtain = Message.obtain(targetId, type, channelId, content);
        messageObtain.setSentTime(sentTime);
        messageObtain.setReceivedStatus(receivedStatus);
        messageObtain.setSenderUserId(senderUserId);
        messageObtain.setMessageDirection(Message.MessageDirection.RECEIVE);
        insertMessage(messageObtain, resultCallbackAdapter);
    }

    @Override // io.rong.imlib.ChannelClient
    public void insertMessage(final Message message, final IRongCoreCallback.ResultCallback<Message> callback) {
        if (message == null) {
            LibParamsVerify.checkInvalid(IRongCoreEnum.CoreErrorCode.RC_MESSAGE_NULL_EXCEPTION, callback);
            return;
        }
        if (LibParamsVerify.checkInvalid(LibParamsVerify.checkSendMessage(message), callback) || LibParamsVerify.checkInvalid(LibParamsVerify.checkInit(), callback)) {
            return;
        }
        MessageTagInfo messageTagInfo = getMessageTagInfo(message.getContent());
        if (messageTagInfo == null) {
            if (callback != null) {
                callback.onFail(IRongCoreEnum.CoreErrorCode.RC_INVALID_PARAMETER_MSG_TAG);
            }
            RLog.e(TAG, "insertIncomingMessage Message is missing MessageTag");
        } else {
            if ((messageTagInfo.flag() & 1) != 1) {
                if (callback != null) {
                    callback.onError(IRongCoreEnum.CoreErrorCode.RC_INVALID_PARAMETER_MSG_TAG);
                }
                RLog.e(TAG, "insertIncomingMessage Message is missing MessageTag.ISPERSISTED");
                return;
            }
            runOnCurrentThreadForIpc(new IIpcAction() { // from class: io.rong.imlib.ChannelClientImpl.46
                @Override // io.rong.imlib.IIpcAction
                public void onAction(IHandler iHandler) throws Exception {
                    Message messageInsertSettingMessage = iHandler.insertSettingMessage(message);
                    IRongCoreCallback.ResultCallback resultCallback = callback;
                    if (resultCallback != null) {
                        if (messageInsertSettingMessage == null) {
                            resultCallback.onFail(IRongCoreEnum.CoreErrorCode.RC_INVALID_PARAMETER_MESSAGE);
                        } else if (messageInsertSettingMessage.getMessageId() < 0) {
                            callback.onFail(IRongCoreEnum.CoreErrorCode.BIZ_SAVE_MESSAGE_ERROR);
                        } else {
                            callback.onCallback(messageInsertSettingMessage);
                        }
                    }
                }

                @Override // io.rong.imlib.IIpcAction
                public void onIpcError(IRongCoreEnum.CoreErrorCode errorCode) {
                    RLog.e(ChannelClientImpl.TAG, "insertIncomingMessage" + errorCode);
                    IRongCoreCallback.ResultCallback resultCallback = callback;
                    if (resultCallback != null) {
                        resultCallback.onFail(IRongCoreEnum.CoreErrorCode.IPC_DISCONNECT);
                    }
                }
            });
        }
    }

    @Override // io.rong.imlib.ChannelClient
    public void sendMessage(final Conversation.ConversationType type, final String targetId, final String channelId, final MessageContent content, final String pushContent, final String pushData, IRongCoreCallback.ISendMessageCallback callback) {
        RongCoreClient.getInstance().sendMessage(Message.obtain(targetId, type, channelId, content), pushContent, pushData, callback);
    }

    @Override // io.rong.imlib.ChannelClient
    public void sendDirectionalMessage(Conversation.ConversationType type, String targetId, String channelId, MessageContent content, final String[] userIds, final String pushContent, final String pushData, final SendMessageOption option, final IRongCoreCallback.ISendMessageCallback callback) {
        sendDirectionalMessage(Message.obtain(targetId, type, channelId, content), userIds, pushContent, pushData, option, callback);
    }

    @Override // io.rong.imlib.ChannelClient
    @TrackPoint(tag = FwLog.DataBuriedTag.A_SEND_DIRECTIONAL_MSG)
    public void sendDirectionalMessage(final Message message, final String[] userIds, final String pushContent, final String pushData, final SendMessageOption option, final IRongCoreCallback.ISendMessageCallback callback) {
        HashMap map = new HashMap();
        map.put(PushConst.MESSAGE, message);
        map.put("userIds", userIds);
        map.put("pushContent", pushContent);
        map.put("pushData", pushData);
        map.put("SendMessageOption", option);
        IRongCoreCallback.ISendMessageCallback iSendMessageCallbackAdapter = DataBuriedHelper.adapter(callback, FwLog.DataBuriedTag.A_SEND_DIRECTIONAL_MSG, "io.rong.imlib.ChannelClientImpl", "sendDirectionalMessage", (Boolean) false, (Map<String, Object>) map, (Boolean) true);
        if (LibParamsVerify.checkInvalid(LibParamsVerify.checkInit(), message, iSendMessageCallbackAdapter)) {
            return;
        }
        IRongCoreEnum.CoreErrorCode coreErrorCodeCheckSendMessage = LibParamsVerify.checkSendMessage(message);
        if (LibParamsVerify.checkInvalid(coreErrorCodeCheckSendMessage)) {
            if (iSendMessageCallbackAdapter != null) {
                iSendMessageCallbackAdapter.onError(message, coreErrorCodeCheckSendMessage);
                return;
            }
            return;
        }
        if (getMessageTagInfo(message.getContent()) == null) {
            RLog.e(TAG, "sendDirectionalMessage 自定义消息没有加注解信息。");
            if (iSendMessageCallbackAdapter != null) {
                iSendMessageCallbackAdapter.onError(message, IRongCoreEnum.CoreErrorCode.RC_INVALID_PARAMETER_MSG_TAG);
                return;
            }
            return;
        }
        IRongCoreEnum.CoreErrorCode coreErrorCodeCheckDirectionalUserIds = LibParamsVerify.checkDirectionalUserIds(userIds, message.getConversationType());
        if (LibParamsVerify.checkInvalid(coreErrorCodeCheckDirectionalUserIds)) {
            if (iSendMessageCallbackAdapter != null) {
                iSendMessageCallbackAdapter.onError(message, coreErrorCodeCheckDirectionalUserIds);
                return;
            }
            return;
        }
        if (userIds != null && userIds.length > 300) {
            userIds = (String[]) Arrays.copyOfRange(userIds, 0, 300);
        }
        final String[] strArr = userIds;
        if (TypingMessageManager.getInstance().isShowMessageTyping() && !(message.getContent() instanceof TypingStatusMessage) && !(message.getContent() instanceof ReadReceiptMessage)) {
            TypingMessageManager.getInstance().setTypingEnd(message.getConversationType(), message.getTargetId(), message.getChannelId());
        }
        final IpcCallbackProxy ipcCallbackProxy = new IpcCallbackProxy(iSendMessageCallbackAdapter);
        runOnWorkThreadOnly(new Runnable() { // from class: io.rong.imlib.ChannelClientImpl.47
            @Override // java.lang.Runnable
            public void run() {
                ChannelClientImpl.this.sendDirectionalMessageExecuteRun(ipcCallbackProxy, message, pushContent, pushData, strArr);
            }
        });
    }

    /* renamed from: io.rong.imlib.ChannelClientImpl$48, reason: invalid class name */
    class AnonymousClass48 implements IIpcAction {
        final /* synthetic */ IpcCallbackProxy val$ipcCallbackProxy;
        final /* synthetic */ Message val$message;
        final /* synthetic */ String val$pushContent;
        final /* synthetic */ String val$pushData;
        final /* synthetic */ String[] val$userIds;

        AnonymousClass48(final Message val$message, final String val$pushContent, final String val$pushData, final String[] val$userIds, final IpcCallbackProxy val$ipcCallbackProxy) {
            this.val$message = val$message;
            this.val$pushContent = val$pushContent;
            this.val$pushData = val$pushData;
            this.val$userIds = val$userIds;
            this.val$ipcCallbackProxy = val$ipcCallbackProxy;
        }

        @Override // io.rong.imlib.IIpcAction
        public void onAction(IHandler iHandler) throws Exception {
            iHandler.sendDirectionalMessage(this.val$message, this.val$pushContent, this.val$pushData, this.val$userIds, new ISendMessageCallback.Stub() { // from class: io.rong.imlib.ChannelClientImpl.48.1
                @Override // io.rong.imlib.ISendMessageCallback
                public void onAttached(final Message msg) {
                    ChannelClientImpl.this.runOnUiThreadSafety(new Runnable() { // from class: io.rong.imlib.ChannelClientImpl.48.1.1
                        @Override // java.lang.Runnable
                        public void run() {
                            if (AnonymousClass48.this.val$ipcCallbackProxy.callback != 0) {
                                ((IRongCoreCallback.ISendMessageCallback) AnonymousClass48.this.val$ipcCallbackProxy.callback).onAttached(msg);
                            }
                        }
                    });
                }

                @Override // io.rong.imlib.ISendMessageCallback
                public void onSuccess(final Message msg) {
                    ChannelClientImpl.this.runOnUiThreadSafety(new Runnable() { // from class: io.rong.imlib.ChannelClientImpl.48.1.2
                        @Override // java.lang.Runnable
                        public void run() {
                            if (AnonymousClass48.this.val$ipcCallbackProxy.callback != 0) {
                                ((IRongCoreCallback.ISendMessageCallback) AnonymousClass48.this.val$ipcCallbackProxy.callback).onSuccess(msg);
                                AnonymousClass48.this.val$ipcCallbackProxy.callback = null;
                            }
                        }
                    });
                }

                @Override // io.rong.imlib.ISendMessageCallback
                public void onError(final Message msg, final int errorCode) {
                    ChannelClientImpl.this.runOnUiThreadSafety(new Runnable() { // from class: io.rong.imlib.ChannelClientImpl.48.1.3
                        @Override // java.lang.Runnable
                        public void run() {
                            if (AnonymousClass48.this.val$ipcCallbackProxy.callback != 0) {
                                ((IRongCoreCallback.ISendMessageCallback) AnonymousClass48.this.val$ipcCallbackProxy.callback).onError(msg, IRongCoreEnum.CoreErrorCode.valueOf(errorCode));
                                AnonymousClass48.this.val$ipcCallbackProxy.callback = null;
                            }
                        }
                    });
                }
            });
        }

        @Override // io.rong.imlib.IIpcAction
        public void onIpcError(final IRongCoreEnum.CoreErrorCode errorCode) {
            RLog.e(ChannelClientImpl.TAG, "sendDirectionalMessage exception : " + errorCode);
            ChannelClientImpl.this.runOnUiThreadSafety(new Runnable() { // from class: io.rong.imlib.ChannelClientImpl.48.2
                @Override // java.lang.Runnable
                public void run() {
                    if (AnonymousClass48.this.val$ipcCallbackProxy.callback != 0) {
                        ((IRongCoreCallback.ISendMessageCallback) AnonymousClass48.this.val$ipcCallbackProxy.callback).onError(AnonymousClass48.this.val$message, errorCode);
                        AnonymousClass48.this.val$ipcCallbackProxy.callback = null;
                    }
                }
            });
        }
    }

    /* JADX INFO: Access modifiers changed from: private */
    public void sendDirectionalMessageExecuteRun(IpcCallbackProxy<IRongCoreCallback.ISendMessageCallback> ipcCallbackProxy, Message message, String pushContent, String pushData, String[] userIds) {
        runOnCurrentThreadForIpc(new AnonymousClass48(message, pushContent, pushData, userIds, ipcCallbackProxy));
    }

    @Override // io.rong.imlib.ChannelClient
    @TrackPoint(tag = FwLog.DataBuriedTag.A_SEND_DIRECTIONAL_MEDIA_MSG)
    public void sendDirectionalMediaMessage(Message message, String[] userIds, String pushContent, String pushData, IRongCoreCallback.ISendMediaMessageCallback callback) {
        String[] strArr = userIds;
        HashMap map = new HashMap();
        map.put(PushConst.MESSAGE, message);
        map.put("userIds", userIds);
        map.put("pushContent", pushContent);
        map.put("pushData", pushData);
        IRongCoreCallback.ISendMediaMessageCallback iSendMediaMessageCallbackAdapter = DataBuriedHelper.adapter(callback, FwLog.DataBuriedTag.A_SEND_DIRECTIONAL_MEDIA_MSG, "io.rong.imlib.ChannelClientImpl", "sendDirectionalMediaMessage", (Boolean) false, (Map<String, Object>) map, (Boolean) true);
        if (LibParamsVerify.checkInvalid(LibParamsVerify.checkInit(), message, iSendMediaMessageCallbackAdapter)) {
            return;
        }
        IRongCoreEnum.CoreErrorCode coreErrorCodeCheckSendMessage = LibParamsVerify.checkSendMessage(message);
        if (LibParamsVerify.checkInvalid(coreErrorCodeCheckSendMessage)) {
            if (iSendMediaMessageCallbackAdapter != null) {
                iSendMediaMessageCallbackAdapter.onError(message, coreErrorCodeCheckSendMessage);
                return;
            }
            return;
        }
        IRongCoreEnum.CoreErrorCode coreErrorCodeCheckDirectionalUserIds = LibParamsVerify.checkDirectionalUserIds(userIds, message.getConversationType());
        if (LibParamsVerify.checkInvalid(coreErrorCodeCheckDirectionalUserIds)) {
            if (iSendMediaMessageCallbackAdapter != null) {
                iSendMediaMessageCallbackAdapter.onError(message, coreErrorCodeCheckDirectionalUserIds);
                return;
            }
            return;
        }
        if (strArr != null && strArr.length > 300) {
            strArr = (String[]) Arrays.copyOfRange(userIds, 0, 300);
        }
        String[] strArr2 = strArr;
        if (!(message.getContent() instanceof MediaMessageContent)) {
            RLog.e(TAG, "sendMediaMessage. message content is not MediaMessageContent。");
            if (iSendMediaMessageCallbackAdapter != null) {
                iSendMediaMessageCallbackAdapter.onError(message, IRongCoreEnum.CoreErrorCode.RC_INVALID_PARAMETER_NOT_MEDIA_MESSAGE);
                return;
            }
            return;
        }
        MediaMessageContent mediaMessageContent = (MediaMessageContent) message.getContent();
        if (mediaMessageContent.getMediaUrl() != null) {
            RongCoreClient.getInstance().sendDirectionalMessage(message, strArr2, pushContent, pushData, iSendMediaMessageCallbackAdapter);
        } else if (!FileUtils.isFileExistsWithUri(RongCoreClientImpl.getInstanceForInterior().getContext(), mediaMessageContent.getLocalPath())) {
            RLog.e(TAG, "Media file does not exist!");
            iSendMediaMessageCallbackAdapter.onError(message, IRongCoreEnum.CoreErrorCode.RC_INVALID_PARAMETER_LOCAL_PATH);
        } else {
            runOnWorkThreadForIpc(new AnonymousClass49(message, strArr2, pushContent, pushData, new IpcCallbackProxy(iSendMediaMessageCallbackAdapter)));
        }
    }

    /* renamed from: io.rong.imlib.ChannelClientImpl$49, reason: invalid class name */
    class AnonymousClass49 implements IIpcAction {
        final /* synthetic */ IpcCallbackProxy val$ipcCallbackProxy;
        final /* synthetic */ Message val$message;
        final /* synthetic */ String val$pushContent;
        final /* synthetic */ String val$pushData;
        final /* synthetic */ String[] val$userIdsFixed;

        AnonymousClass49(final Message val$message, final String[] val$userIdsFixed, final String val$pushContent, final String val$pushData, final IpcCallbackProxy val$ipcCallbackProxy) {
            this.val$message = val$message;
            this.val$userIdsFixed = val$userIdsFixed;
            this.val$pushContent = val$pushContent;
            this.val$pushData = val$pushData;
            this.val$ipcCallbackProxy = val$ipcCallbackProxy;
        }

        @Override // io.rong.imlib.IIpcAction
        public void onAction(IHandler iHandler) throws Exception {
            iHandler.sendDirectionalMediaMessage(this.val$message, this.val$userIdsFixed, this.val$pushContent, this.val$pushData, new ISendMediaMessageCallback.Stub() { // from class: io.rong.imlib.ChannelClientImpl.49.1
                @Override // io.rong.imlib.ISendMediaMessageCallback
                public void onAttached(final Message message) {
                    ChannelClientImpl.this.runOnUiThreadSafety(new Runnable() { // from class: io.rong.imlib.ChannelClientImpl.49.1.1
                        @Override // java.lang.Runnable
                        public void run() {
                            if (AnonymousClass49.this.val$ipcCallbackProxy.callback != 0) {
                                ((IRongCoreCallback.ISendMediaMessageCallback) AnonymousClass49.this.val$ipcCallbackProxy.callback).onAttached(message);
                            }
                        }
                    });
                }

                @Override // io.rong.imlib.ISendMediaMessageCallback
                public void onProgress(final Message message, final int progress) {
                    ChannelClientImpl.this.runOnUiThreadSafety(new Runnable() { // from class: io.rong.imlib.ChannelClientImpl.49.1.2
                        @Override // java.lang.Runnable
                        public void run() {
                            if (AnonymousClass49.this.val$ipcCallbackProxy.callback != 0) {
                                ((IRongCoreCallback.ISendMediaMessageCallback) AnonymousClass49.this.val$ipcCallbackProxy.callback).onProgress(message, progress);
                            }
                        }
                    });
                }

                @Override // io.rong.imlib.ISendMediaMessageCallback
                public void onSuccess(final Message message) {
                    ChannelClientImpl.this.runOnUiThreadSafety(new Runnable() { // from class: io.rong.imlib.ChannelClientImpl.49.1.3
                        @Override // java.lang.Runnable
                        public void run() {
                            if (AnonymousClass49.this.val$ipcCallbackProxy.callback != 0) {
                                ((IRongCoreCallback.ISendMediaMessageCallback) AnonymousClass49.this.val$ipcCallbackProxy.callback).onSuccess(message);
                                AnonymousClass49.this.val$ipcCallbackProxy.callback = null;
                            }
                        }
                    });
                }

                @Override // io.rong.imlib.ISendMediaMessageCallback
                public void onError(final Message message, final int errorCode) {
                    ChannelClientImpl.this.runOnUiThreadSafety(new Runnable() { // from class: io.rong.imlib.ChannelClientImpl.49.1.4
                        @Override // java.lang.Runnable
                        public void run() {
                            if (AnonymousClass49.this.val$ipcCallbackProxy.callback != 0) {
                                ((IRongCoreCallback.ISendMediaMessageCallback) AnonymousClass49.this.val$ipcCallbackProxy.callback).onError(message, IRongCoreEnum.CoreErrorCode.valueOf(errorCode));
                                AnonymousClass49.this.val$ipcCallbackProxy.callback = null;
                            }
                        }
                    });
                }

                @Override // io.rong.imlib.ISendMediaMessageCallback
                public void onCanceled(final Message message) {
                    ChannelClientImpl.this.runOnUiThreadSafety(new Runnable() { // from class: io.rong.imlib.ChannelClientImpl.49.1.5
                        @Override // java.lang.Runnable
                        public void run() {
                            if (AnonymousClass49.this.val$ipcCallbackProxy.callback != 0) {
                                ((IRongCoreCallback.ISendMediaMessageCallback) AnonymousClass49.this.val$ipcCallbackProxy.callback).onCanceled(message);
                                AnonymousClass49.this.val$ipcCallbackProxy.callback = null;
                            }
                        }
                    });
                }
            });
        }

        @Override // io.rong.imlib.IIpcAction
        public void onIpcError(IRongCoreEnum.CoreErrorCode errorCode) {
            RLog.e(ChannelClientImpl.TAG, "sendDirectionalMediaMessage" + errorCode);
            if (this.val$ipcCallbackProxy.callback != 0) {
                ((IRongCoreCallback.ISendMediaMessageCallback) this.val$ipcCallbackProxy.callback).onError(this.val$message, IRongCoreEnum.CoreErrorCode.IPC_DISCONNECT);
                this.val$ipcCallbackProxy.callback = null;
            }
        }
    }

    @Override // io.rong.imlib.ChannelClient
    public void sendImageMessage(Conversation.ConversationType type, String targetId, String channelId, MessageContent content, String pushContent, String pushData, final IRongCoreCallback.SendImageMessageCallback callback) {
        Message messageObtain = Message.obtain(targetId, type, channelId, content);
        if (LibParamsVerify.checkInvalid(LibParamsVerify.checkInit(), messageObtain, callback)) {
            return;
        }
        IRongCoreEnum.CoreErrorCode coreErrorCodeCheckSendMessage = LibParamsVerify.checkSendMessage(messageObtain);
        if (!LibParamsVerify.checkInvalid(coreErrorCodeCheckSendMessage)) {
            RongCoreClient.getInstance().sendImageMessage(messageObtain, pushContent, pushData, callback);
        } else if (callback != null) {
            callback.onError(messageObtain, coreErrorCodeCheckSendMessage);
        }
    }

    @Override // io.rong.imlib.ChannelClient
    @TrackPoint(tag = FwLog.DataBuriedTag.A_DOWNLOAD_MEDIA)
    public void downloadMedia(Conversation.ConversationType conversationType, String targetId, String channelId, final IRongCoreEnum.MediaType mediaType, final String mediaUrl, final IRongCoreCallback.DownloadMediaCallback callback) {
        HashMap map = new HashMap();
        map.put("conversationType", conversationType);
        map.put("targetId", targetId);
        map.put("channelId", channelId);
        map.put("mediaType", mediaType);
        map.put("mediaUrl", mediaUrl);
        IRongCoreCallback.DownloadMediaCallback downloadMediaCallbackAdapter = DataBuriedHelper.adapter(callback, FwLog.DataBuriedTag.A_DOWNLOAD_MEDIA, "io.rong.imlib.ChannelClientImpl", "downloadMedia", (Boolean) false, (Map<String, Object>) map, (Boolean) true);
        if (LibParamsVerify.checkInvalid(LibParamsVerify.checkInit(), downloadMediaCallbackAdapter)) {
            return;
        }
        if (mediaType == null) {
            if (downloadMediaCallbackAdapter != null) {
                downloadMediaCallbackAdapter.onFail(IRongCoreEnum.CoreErrorCode.RC_INVALID_PARAMETER_MEDIA_TYPE);
            }
        } else if (TextUtils.isEmpty(mediaUrl)) {
            if (downloadMediaCallbackAdapter != null) {
                downloadMediaCallbackAdapter.onFail(IRongCoreEnum.CoreErrorCode.RC_INVALID_PARAMETER_MEDIA_URL);
            }
        } else {
            if (LibParamsVerify.checkInvalid(LibParamsVerify.checkConversationIdentifier(conversationType, targetId, channelId), downloadMediaCallbackAdapter) || LibParamsVerify.checkInvalid(LibParamsVerify.checkConnection(), downloadMediaCallbackAdapter)) {
                return;
            }
            final Conversation conversation = new Conversation();
            conversation.setTargetId(targetId);
            conversation.setConversationType(conversationType);
            conversation.setChannelId(channelId);
            final IpcCallbackProxy ipcCallbackProxy = new IpcCallbackProxy(downloadMediaCallbackAdapter);
            runOnWorkThreadForIpc(new IIpcAction() { // from class: io.rong.imlib.ChannelClientImpl.50
                @Override // io.rong.imlib.IIpcAction
                public void onAction(IHandler iHandler) throws Exception {
                    iHandler.downloadMedia(conversation, mediaType.getValue(), mediaUrl, new IDownloadMediaCallback.Stub() { // from class: io.rong.imlib.ChannelClientImpl.50.1
                        /* JADX WARN: Multi-variable type inference failed */
                        @Override // io.rong.imlib.IDownloadMediaCallback
                        public void onComplete(final String url) {
                            if (ipcCallbackProxy.callback != 0) {
                                ((IRongCoreCallback.DownloadMediaCallback) ipcCallbackProxy.callback).onCallback(url);
                                ipcCallbackProxy.callback = null;
                            }
                        }

                        /* JADX WARN: Multi-variable type inference failed */
                        @Override // io.rong.imlib.IDownloadMediaCallback
                        public void onFailure(final int errorCode) {
                            if (ipcCallbackProxy.callback != 0) {
                                ((IRongCoreCallback.DownloadMediaCallback) ipcCallbackProxy.callback).onFail(IRongCoreEnum.CoreErrorCode.valueOf(errorCode));
                                ipcCallbackProxy.callback = null;
                            }
                        }

                        /* JADX WARN: Multi-variable type inference failed */
                        @Override // io.rong.imlib.IDownloadMediaCallback
                        public void onProgress(final int progress) {
                            if (ipcCallbackProxy.callback != 0) {
                                ((IRongCoreCallback.DownloadMediaCallback) ipcCallbackProxy.callback).onProgressCallback(progress);
                            }
                        }
                    });
                }

                /* JADX WARN: Multi-variable type inference failed */
                @Override // io.rong.imlib.IIpcAction
                public void onIpcError(IRongCoreEnum.CoreErrorCode errorCode) {
                    RLog.e(ChannelClientImpl.TAG, "downloadMedia" + errorCode);
                    if (ipcCallbackProxy.callback != 0) {
                        ((IRongCoreCallback.DownloadMediaCallback) ipcCallbackProxy.callback).onFail(IRongCoreEnum.CoreErrorCode.IPC_DISCONNECT);
                        ipcCallbackProxy.callback = null;
                    }
                }
            });
        }
    }

    @Override // io.rong.imlib.ChannelClient
    public void setConversationNotificationStatus(final Conversation.ConversationType conversationType, final String targetId, final String channelId, final Conversation.ConversationNotificationStatus notificationStatus, final IRongCoreCallback.ResultCallback<Conversation.ConversationNotificationStatus> callback) {
        IRongCoreEnum.PushNotificationLevel pushNotificationLevel;
        if (notificationStatus == null) {
            pushNotificationLevel = null;
        } else if (notificationStatus.equals(Conversation.ConversationNotificationStatus.DO_NOT_DISTURB)) {
            pushNotificationLevel = IRongCoreEnum.PushNotificationLevel.PUSH_NOTIFICATION_LEVEL_MENTION;
        } else {
            pushNotificationLevel = IRongCoreEnum.PushNotificationLevel.PUSH_NOTIFICATION_LEVEL_DEFAULT;
        }
        setConversationChannelNotificationLevel(conversationType, targetId, channelId, pushNotificationLevel, new IRongCoreCallback.OperationCallback() { // from class: io.rong.imlib.ChannelClientImpl.51
            @Override // io.rong.imlib.IRongCoreCallback.Callback
            public void onSuccess() {
                IRongCoreCallback.ResultCallback resultCallback = callback;
                if (resultCallback != null) {
                    resultCallback.onSuccess(notificationStatus);
                }
            }

            @Override // io.rong.imlib.IRongCoreCallback.Callback
            public void onError(IRongCoreEnum.CoreErrorCode coreErrorCode) {
                IRongCoreCallback.ResultCallback resultCallback = callback;
                if (resultCallback != null) {
                    resultCallback.onError(coreErrorCode);
                }
            }
        });
    }

    @Override // io.rong.imlib.ChannelClient
    @TrackPoint(tag = FwLog.DataBuriedTag.A_GET_CONVERSATION_NOTIFICATION_STATUS)
    public void getConversationNotificationStatus(final Conversation.ConversationType conversationType, final String targetId, final String channelId, final IRongCoreCallback.ResultCallback<Conversation.ConversationNotificationStatus> callback) {
        HashMap map = new HashMap();
        map.put("conversationType", conversationType);
        map.put("targetId", targetId);
        map.put("channelId", channelId);
        IRongCoreCallback.ResultCallback resultCallbackAdapter = DataBuriedHelper.adapter((IRongCoreCallback.ResultCallback) callback, FwLog.DataBuriedTag.A_GET_CONVERSATION_NOTIFICATION_STATUS, "io.rong.imlib.ChannelClientImpl", "getConversationNotificationStatus", (Boolean) false, (Map<String, Object>) map, (Boolean) false);
        if (LibParamsVerify.checkInvalid(LibParamsVerify.checkTargetChannelId(targetId, channelId), resultCallbackAdapter) || LibParamsVerify.checkInvalid(LibParamsVerify.checkNotChatRoom(conversationType), resultCallbackAdapter)) {
            return;
        }
        final IpcCallbackProxy ipcCallbackProxy = new IpcCallbackProxy(resultCallbackAdapter);
        runOnWorkThreadForIpc(new IIpcAction() { // from class: io.rong.imlib.ChannelClientImpl.52
            @Override // io.rong.imlib.IIpcAction
            public void onAction(IHandler iHandler) throws Exception {
                iHandler.getConversationNotificationStatus(conversationType.getValue(), targetId, channelId, new ILongCallback.Stub() { // from class: io.rong.imlib.ChannelClientImpl.52.1
                    /* JADX WARN: Multi-variable type inference failed */
                    @Override // io.rong.imlib.ILongCallback
                    public void onComplete(final long result) {
                        if (ipcCallbackProxy.callback != 0) {
                            ((IRongCoreCallback.ResultCallback) ipcCallbackProxy.callback).onCallback(Conversation.ConversationNotificationStatus.setValue((int) result));
                            ipcCallbackProxy.callback = null;
                        }
                    }

                    /* JADX WARN: Multi-variable type inference failed */
                    @Override // io.rong.imlib.ILongCallback
                    public void onFailure(final int errorCode) {
                        if (ipcCallbackProxy.callback != 0) {
                            ((IRongCoreCallback.ResultCallback) ipcCallbackProxy.callback).onFail(IRongCoreEnum.CoreErrorCode.valueOf(errorCode));
                            ipcCallbackProxy.callback = null;
                        }
                    }
                });
            }

            /* JADX WARN: Multi-variable type inference failed */
            @Override // io.rong.imlib.IIpcAction
            public void onIpcError(IRongCoreEnum.CoreErrorCode errorCode) {
                RLog.e(ChannelClientImpl.TAG, "getConversationNotificationStatus" + errorCode);
                if (ipcCallbackProxy.callback != 0) {
                    ((IRongCoreCallback.ResultCallback) ipcCallbackProxy.callback).onFail(IRongCoreEnum.CoreErrorCode.IPC_DISCONNECT);
                }
            }
        });
    }

    @Override // io.rong.imlib.ChannelClient
    @TrackPoint(tag = FwLog.DataBuriedTag.A_CLEAR_CONVERSATIONS)
    public void clearConversations(final IRongCoreCallback.ResultCallback<Boolean> callback, final String channelId, final Conversation.ConversationType... conversationTypes) {
        HashMap map = new HashMap();
        map.put("channelId", channelId);
        map.put("conversationTypes", conversationTypes);
        final IRongCoreCallback.ResultCallback resultCallbackAdapter = DataBuriedHelper.adapter((IRongCoreCallback.ResultCallback) callback, FwLog.DataBuriedTag.A_CLEAR_CONVERSATIONS, "io.rong.imlib.ChannelClientImpl", "clearConversations", (Boolean) false, (Map<String, Object>) map, (Boolean) true);
        if (LibParamsVerify.checkInvalid(LibParamsVerify.checkInit(), resultCallbackAdapter) || LibParamsVerify.checkInvalid(LibParamsVerify.checkConversationTypes(conversationTypes), resultCallbackAdapter)) {
            return;
        }
        runOnWorkThreadForIpc(new IIpcAction() { // from class: io.rong.imlib.ChannelClientImpl.53
            @Override // io.rong.imlib.IIpcAction
            public void onAction(IHandler iHandler) throws Exception {
                iHandler.clearConversations(channelId, ChannelClientImpl.this.convertTypes(conversationTypes), new BooleanCallback((IRongCoreCallback.ResultCallback<Boolean>) resultCallbackAdapter));
            }

            @Override // io.rong.imlib.IIpcAction
            public void onIpcError(IRongCoreEnum.CoreErrorCode errorCode) {
                RLog.e(ChannelClientImpl.TAG, "clearConversations" + errorCode);
                IRongCoreCallback.ResultCallback resultCallback = resultCallbackAdapter;
                if (resultCallback != null) {
                    resultCallback.onFail(IRongCoreEnum.CoreErrorCode.IPC_DISCONNECT);
                }
            }
        });
    }

    @TrackPoint(tag = FwLog.DataBuriedTag.A_UPDATE_MSG_RECEIPT_STATUS)
    void updateMessageReceiptStatus(final Conversation.ConversationType conversationType, final String targetId, final String channelId, final long timestamp, final IRongCoreCallback.OperationCallback callback) {
        HashMap map = new HashMap();
        map.put("conversationType", conversationType);
        map.put("targetId", targetId);
        map.put("channelId", channelId);
        map.put("timestamp", Long.valueOf(timestamp));
        final IRongCoreCallback.OperationCallback operationCallbackAdapter = DataBuriedHelper.adapter(callback, FwLog.DataBuriedTag.A_UPDATE_MSG_RECEIPT_STATUS, "io.rong.imlib.ChannelClientImpl", "updateMessageReceiptStatus", (Boolean) false, (Map<String, Object>) map, (Boolean) true);
        if (LibParamsVerify.checkInvalid(LibParamsVerify.checkConnection(), operationCallbackAdapter)) {
            return;
        }
        runOnWorkThreadForIpc(new IIpcAction() { // from class: io.rong.imlib.ChannelClientImpl.54
            @Override // io.rong.imlib.IIpcAction
            public void onAction(IHandler iHandler) throws Exception {
                iHandler.updateMessageReceiptStatus(targetId, conversationType.getValue(), channelId, timestamp, new BooleanCallback(operationCallbackAdapter, IRongCoreEnum.CoreErrorCode.UPDATE_MESSAGE_RECEIPT_STATUS_ERROR));
            }

            @Override // io.rong.imlib.IIpcAction
            public void onIpcError(IRongCoreEnum.CoreErrorCode errorCode) {
                RLog.e(ChannelClientImpl.TAG, "updateMessageReceiptStatus" + errorCode);
                IRongCoreCallback.OperationCallback operationCallback = operationCallbackAdapter;
                if (operationCallback != null) {
                    operationCallback.onFail(IRongCoreEnum.CoreErrorCode.IPC_DISCONNECT);
                }
            }
        });
    }

    @Override // io.rong.imlib.ChannelClient
    public Collection<TypingStatus> getTypingUserListFromConversation(Conversation.ConversationType conversationType, String targetId, String channelId) {
        return TypingMessageManager.getInstance().getTypingUserListFromConversation(conversationType, targetId, channelId);
    }

    @Override // io.rong.imlib.ChannelClient
    public void sendTypingStatus(Conversation.ConversationType conversationType, String targetId, String channelId, String typingContentType) {
        if (RongCoreClientImpl.getInstance().getCurrentConnectionStatus() != IRongCoreListener.ConnectionStatusListener.ConnectionStatus.CONNECTED) {
            RLog.e(TAG, "sendTypingStatus fail, because not connect.");
        } else {
            TypingMessageManager.getInstance().sendTypingMessage(conversationType, targetId, channelId, typingContentType);
        }
    }

    @Override // io.rong.imlib.ChannelClient
    public void sendReadReceiptMessage(Conversation.ConversationType conversationType, String targetId, String channelId, long timestamp) {
        if (conversationType != Conversation.ConversationType.PRIVATE && conversationType != Conversation.ConversationType.ENCRYPTED) {
            RLog.e(TAG, "sendReadReceiptMessage conversationType only support PRIVATE and ENCRYPTED");
            return;
        }
        if (LibParamsVerify.checkInvalid(LibParamsVerify.checkConversationIdentifier(conversationType, targetId, channelId)) || SystemUtils.nonSupportSuperGroup(conversationType)) {
            return;
        }
        if (timestamp <= 0) {
            RLog.e(TAG, "sendReadReceiptMessage timestamp is error");
        } else {
            sendMessage(conversationType, targetId, channelId, new ReadReceiptMessage(timestamp), null, null, null);
        }
    }

    @Override // io.rong.imlib.ChannelClient
    public void sendReadReceiptMessage(Conversation.ConversationType conversationType, String targetId, String channelId, long timestamp, IRongCoreCallback.ISendMessageCallback callback) {
        if (LibParamsVerify.checkInvalid(LibParamsVerify.checkInit(), (Message) null, callback)) {
            return;
        }
        IRongCoreEnum.CoreErrorCode coreErrorCodeCheckConversationIdentifier = LibParamsVerify.checkConversationIdentifier(conversationType, targetId, channelId);
        if (LibParamsVerify.checkInvalid(coreErrorCodeCheckConversationIdentifier)) {
            if (callback != null) {
                callback.onError(null, coreErrorCodeCheckConversationIdentifier);
            }
        } else {
            if (conversationType != Conversation.ConversationType.PRIVATE && conversationType != Conversation.ConversationType.ENCRYPTED) {
                RLog.e(TAG, "sendReadReceiptMessage conversationType only support PRIVATE and ENCRYPTED");
                if (callback != null) {
                    callback.onError(null, IRongCoreEnum.CoreErrorCode.RC_INVALID_PARAMETER_CONVERSATION_TYPE);
                    return;
                }
                return;
            }
            if (timestamp <= 0) {
                RLog.e(TAG, "sendReadReceiptMessage timestamp is error");
                if (callback != null) {
                    callback.onError(null, IRongCoreEnum.CoreErrorCode.RC_INVALID_PARAMETER_TIMESTAMP);
                    return;
                }
                return;
            }
            sendMessage(conversationType, targetId, channelId, new ReadReceiptMessage(timestamp), null, null, callback);
        }
    }

    @Override // io.rong.imlib.ChannelClient
    public void getUnreadMentionedMessages(final Conversation.ConversationType conversationType, final String targetId, final String channelId, final IRongCoreCallback.ResultCallback<List<Message>> callback) {
        if (LibParamsVerify.checkInvalid(LibParamsVerify.checkInit(), callback)) {
            return;
        }
        getUnreadMentionedMessages(conversationType, targetId, channelId, 10, true, callback);
    }

    @Override // io.rong.imlib.ChannelClient
    @TrackPoint(tag = FwLog.DataBuriedTag.A_CLEAR_MSGS_UNREAD_STATUS)
    public void clearMessagesUnreadStatus(final Conversation.ConversationType conversationType, final String targetId, final String channelId, final long timestamp, final IRongCoreCallback.OperationCallback callback) {
        HashMap map = new HashMap();
        map.put("conversationType", conversationType);
        map.put("targetId", targetId);
        map.put("channelId", channelId);
        map.put("timestamp", Long.valueOf(timestamp));
        final IRongCoreCallback.OperationCallback operationCallbackAdapter = DataBuriedHelper.adapter(callback, FwLog.DataBuriedTag.A_CLEAR_MSGS_UNREAD_STATUS, "io.rong.imlib.ChannelClientImpl", "clearMessagesUnreadStatus", (Boolean) false, (Map<String, Object>) map, (Boolean) true);
        if (LibParamsVerify.checkInvalid(LibParamsVerify.checkInit(), operationCallbackAdapter) || LibParamsVerify.checkInvalid(LibParamsVerify.checkConversationIdentifier(conversationType, targetId, channelId), operationCallbackAdapter) || LibParamsVerify.checkInvalid(LibParamsVerify.checkNotChatRoomAndUltraGroup(conversationType), operationCallbackAdapter)) {
            return;
        }
        runOnWorkThreadForIpc(new IIpcAction() { // from class: io.rong.imlib.ChannelClientImpl.55
            @Override // io.rong.imlib.IIpcAction
            public void onAction(IHandler iHandler) throws Exception {
                iHandler.clearUnreadByReceipt(conversationType.getValue(), targetId, channelId, timestamp, new BooleanCallback(operationCallbackAdapter, IRongCoreEnum.CoreErrorCode.CLEAR_MESSAGE_UNREAD_STATUS_ERROR));
            }

            @Override // io.rong.imlib.IIpcAction
            public void onIpcError(IRongCoreEnum.CoreErrorCode errorCode) {
                RLog.e(ChannelClientImpl.TAG, "clearMessagesUnreadStatus" + errorCode);
                IRongCoreCallback.OperationCallback operationCallback = operationCallbackAdapter;
                if (operationCallback != null) {
                    operationCallback.onFail(IRongCoreEnum.CoreErrorCode.IPC_DISCONNECT);
                }
            }
        });
    }

    @Override // io.rong.imlib.ChannelClient
    public void sendReadReceiptResponse(Conversation.ConversationType type, String targetId, String channelId, final List<Message> messageList, final IRongCoreCallback.OperationCallback callback) {
        if (LibParamsVerify.checkInvalid(LibParamsVerify.checkInit(), callback) || LibParamsVerify.checkInvalid(LibParamsVerify.checkConversationIdentifier(type, targetId, channelId), callback)) {
            return;
        }
        if (!Conversation.ConversationType.GROUP.equals(type) && !Conversation.ConversationType.DISCUSSION.equals(type)) {
            RLog.e(TAG, "ConversationType is null!");
            if (callback != null) {
                callback.onError(IRongCoreEnum.CoreErrorCode.RC_INVALID_PARAMETER_CONVERSATION_TYPE);
                return;
            }
            return;
        }
        if (CollectionUtils.checkNullOrEmptyOrContainsNull(messageList)) {
            if (callback != null) {
                callback.onError(IRongCoreEnum.CoreErrorCode.RC_INVALID_PARAMETER_MESSAGE_LIST);
            }
        } else {
            if (LibParamsVerify.checkInvalid(LibParamsVerify.checkConnection(), callback)) {
                return;
            }
            runOnCurrentThreadForIpc(new AnonymousClass56(callback, messageList, type, targetId, channelId));
        }
    }

    /* renamed from: io.rong.imlib.ChannelClientImpl$56, reason: invalid class name */
    class AnonymousClass56 implements IIpcAction {
        final /* synthetic */ IRongCoreCallback.OperationCallback val$callback;
        final /* synthetic */ String val$channelId;
        final /* synthetic */ List val$messageList;
        final /* synthetic */ String val$targetId;
        final /* synthetic */ Conversation.ConversationType val$type;

        AnonymousClass56(final IRongCoreCallback.OperationCallback val$callback, final List val$messageList, final Conversation.ConversationType val$type, final String val$targetId, final String val$channelId) {
            this.val$callback = val$callback;
            this.val$messageList = val$messageList;
            this.val$type = val$type;
            this.val$targetId = val$targetId;
            this.val$channelId = val$channelId;
        }

        @Override // io.rong.imlib.IIpcAction
        public void onAction(IHandler iHandler) throws Exception {
            if (ReadReceiptV2Manager.GroupReadReceiptVersion.valueOf(iHandler.getCachedReadReceiptVersion()) != ReadReceiptV2Manager.GroupReadReceiptVersion.GROUP_READ_RECEIPT_V1) {
                IRongCoreCallback.OperationCallback operationCallback = this.val$callback;
                if (operationCallback != null) {
                    operationCallback.onError(IRongCoreEnum.CoreErrorCode.RC_GROUP_READ_RECEIPT_VERSION_NOT_SUPPORT);
                    return;
                }
                return;
            }
            final ArrayList arrayList = new ArrayList(this.val$messageList);
            ReadReceiptResponseMessage readReceiptResponseMessage = new ReadReceiptResponseMessage(arrayList);
            ChannelClientImpl.this.sendDirectionalMessage(this.val$type, this.val$targetId, this.val$channelId, readReceiptResponseMessage, (String[]) readReceiptResponseMessage.getSenderIdSet().toArray(new String[readReceiptResponseMessage.getSenderIdSet().size()]), null, null, null, new IRongCoreCallback.ISendMessageCallback() { // from class: io.rong.imlib.ChannelClientImpl.56.1
                @Override // io.rong.imlib.IRongCoreCallback.ISendMessageCallback
                public void onAttached(Message message) {
                }

                @Override // io.rong.imlib.IRongCoreCallback.ISendMessageCallback
                public void onSuccess(Message message) {
                    ChannelClientImpl.this.runOnWorkThreadForIpc(new IIpcAction() { // from class: io.rong.imlib.ChannelClientImpl.56.1.1
                        @Override // io.rong.imlib.IIpcAction
                        public void onAction(IHandler iHandler2) throws Exception {
                            for (Message message2 : arrayList) {
                                ReadReceiptInfo readReceiptInfo = message2.getReadReceiptInfo();
                                if (readReceiptInfo == null) {
                                    readReceiptInfo = new ReadReceiptInfo();
                                    message2.setReadReceiptInfo(readReceiptInfo);
                                }
                                readReceiptInfo.setHasRespond(true);
                                iHandler2.updateReadReceiptRequestInfo(message2.getUId(), readReceiptInfo.toJSON().toString());
                            }
                            if (AnonymousClass56.this.val$callback != null) {
                                AnonymousClass56.this.val$callback.onCallback();
                            }
                        }

                        @Override // io.rong.imlib.IIpcAction
                        public void onIpcError(IRongCoreEnum.CoreErrorCode errorCode) {
                            RLog.e(ChannelClientImpl.TAG, "sendReadReceiptResponse" + errorCode);
                            if (AnonymousClass56.this.val$callback != null) {
                                AnonymousClass56.this.val$callback.onFail(IRongCoreEnum.CoreErrorCode.IPC_DISCONNECT);
                            }
                        }
                    });
                }

                @Override // io.rong.imlib.IRongCoreCallback.ISendMessageCallback
                public void onError(Message message, IRongCoreEnum.CoreErrorCode errorCode) {
                    if (AnonymousClass56.this.val$callback != null) {
                        AnonymousClass56.this.val$callback.onError(errorCode);
                    }
                }
            });
        }

        @Override // io.rong.imlib.IIpcAction
        public void onIpcError(IRongCoreEnum.CoreErrorCode errorCode) {
            IRongCoreCallback.OperationCallback operationCallback = this.val$callback;
            if (operationCallback != null) {
                operationCallback.onError(errorCode);
            }
        }
    }

    @Override // io.rong.imlib.ChannelClient
    @TrackPoint(tag = FwLog.DataBuriedTag.A_SYNC_CONVERSATION_READ_STATUS)
    public void syncConversationReadStatus(final Conversation.ConversationType type, final String targetId, final String channelId, final long timestamp, final IRongCoreCallback.OperationCallback callback) {
        HashMap map = new HashMap();
        map.put("conversationType", type);
        map.put("targetId", targetId);
        map.put("channelId", channelId);
        map.put("timestamp", Long.valueOf(timestamp));
        final IRongCoreCallback.OperationCallback operationCallbackAdapter = DataBuriedHelper.adapter(callback, FwLog.DataBuriedTag.A_SYNC_CONVERSATION_READ_STATUS, "io.rong.imlib.ChannelClientImpl", "syncConversationReadStatus", (Boolean) false, (Map<String, Object>) map, (Boolean) true);
        if (LibParamsVerify.checkInvalid(LibParamsVerify.checkInit(), operationCallbackAdapter) || LibParamsVerify.checkInvalid(LibParamsVerify.checkConnection(), operationCallbackAdapter)) {
            return;
        }
        runOnWorkThreadForIpc(new IIpcAction() { // from class: io.rong.imlib.ChannelClientImpl.57
            @Override // io.rong.imlib.IIpcAction
            public void onAction(IHandler iHandler) throws Exception {
                if (iHandler.unreadCountDroveByServer()) {
                    ChannelClientImpl.this.sendConversationReadtimeSignal(type, targetId, channelId, timestamp, iHandler, operationCallbackAdapter);
                } else {
                    ChannelClientImpl.this.sendConversationReadTimeMsg(type, targetId, channelId, timestamp, operationCallbackAdapter);
                }
            }

            @Override // io.rong.imlib.IIpcAction
            public void onIpcError(IRongCoreEnum.CoreErrorCode errorCode) {
                RLog.e(ChannelClientImpl.TAG, "sendReadReceiptMessage " + errorCode);
                IRongCoreCallback.OperationCallback operationCallback = operationCallbackAdapter;
                if (operationCallback != null) {
                    operationCallback.onFail(IRongCoreEnum.CoreErrorCode.IPC_DISCONNECT);
                }
            }
        });
    }

    /* JADX INFO: Access modifiers changed from: private */
    public void sendConversationReadTimeMsg(Conversation.ConversationType type, String targetId, String channelId, long timestamp, final IRongCoreCallback.OperationCallback callback) {
        if (LibParamsVerify.checkInvalid(LibParamsVerify.checkConversationIdentifier(type, targetId, channelId), callback)) {
            return;
        }
        if (SystemUtils.nonSupportSuperGroup(type)) {
            if (callback != null) {
                callback.onFail(IRongCoreEnum.CoreErrorCode.RC_ULTRA_GROUP_NOT_SUPPORT);
                return;
            }
            return;
        }
        IRongCoreCallback.ISendMessageCallback iSendMessageCallback = new IRongCoreCallback.ISendMessageCallback() { // from class: io.rong.imlib.ChannelClientImpl.58
            @Override // io.rong.imlib.IRongCoreCallback.ISendMessageCallback
            public void onAttached(Message message) {
            }

            @Override // io.rong.imlib.IRongCoreCallback.ISendMessageCallback
            public void onSuccess(Message message) {
                IRongCoreCallback.OperationCallback operationCallback = callback;
                if (operationCallback != null) {
                    operationCallback.onCallback();
                }
            }

            @Override // io.rong.imlib.IRongCoreCallback.ISendMessageCallback
            public void onError(Message message, IRongCoreEnum.CoreErrorCode errorCode) {
                IRongCoreCallback.OperationCallback operationCallback = callback;
                if (operationCallback != null) {
                    operationCallback.onFail(errorCode);
                }
            }
        };
        SyncReadStatusMessage syncReadStatusMessage = new SyncReadStatusMessage(timestamp);
        if (Conversation.ConversationType.PRIVATE.equals(type) || Conversation.ConversationType.SYSTEM.equals(type)) {
            sendMessage(type, targetId, channelId, syncReadStatusMessage, null, null, iSendMessageCallback);
        } else {
            sendDirectionalMessage(type, targetId, channelId, syncReadStatusMessage, new String[]{RongCoreClient.getInstance().getCurrentUserId()}, null, null, null, iSendMessageCallback);
        }
    }

    /* JADX INFO: Access modifiers changed from: private */
    public void sendConversationReadtimeSignal(Conversation.ConversationType type, String targetId, String channelId, long timestamp, IHandler iHandler, final IRongCoreCallback.OperationCallback callback) throws Exception {
        if (LibParamsVerify.checkInvalid(LibParamsVerify.checkConversationIdentifier(type, targetId, channelId), callback) || LibParamsVerify.checkInvalid(LibParamsVerify.checkTimeContainZero(timestamp), callback)) {
            return;
        }
        iHandler.updateConversationReadTime(type.getValue(), targetId, channelId, timestamp, new IRongCoreCallback.DefaultOperationCallback(callback));
    }

    @Override // io.rong.imlib.ChannelClient
    @TrackPoint(tag = FwLog.DataBuriedTag.A_SEARCH_CONVERSATIONS)
    public void searchConversations(final String keyword, final Conversation.ConversationType[] conversationTypes, final String channelId, final String[] objectNames, final IRongCoreCallback.ResultCallback<List<SearchConversationResult>> callback) {
        HashMap map = new HashMap();
        map.put("keyword", keyword);
        map.put("conversationTypes", conversationTypes);
        map.put("channelId", channelId);
        map.put("objectNames", objectNames);
        final IRongCoreCallback.ResultCallback resultCallbackAdapter = DataBuriedHelper.adapter((IRongCoreCallback.ResultCallback) callback, FwLog.DataBuriedTag.A_SEARCH_CONVERSATIONS, "io.rong.imlib.ChannelClientImpl", "searchConversations", (Boolean) false, (Map<String, Object>) map, (Boolean) false);
        if (resultCallbackAdapter == null) {
            RLog.e(TAG, "searchConversations callback is null");
            return;
        }
        if (LibParamsVerify.checkInvalid(LibParamsVerify.checkInit(), resultCallbackAdapter)) {
            return;
        }
        if (TextUtils.isEmpty(keyword)) {
            resultCallbackAdapter.onFail(IRongCoreEnum.CoreErrorCode.INVALID_PARAMETER_KEYWORD);
            return;
        }
        if (objectNames == null || objectNames.length == 0) {
            resultCallbackAdapter.onFail(IRongCoreEnum.CoreErrorCode.INVALID_PARAMETER_MESSAGE_OBJECT_NAME_LIST);
        } else {
            if (LibParamsVerify.checkInvalid(LibParamsVerify.checkConversationTypes(conversationTypes), resultCallbackAdapter)) {
                return;
            }
            runOnWorkThreadForIpc(new IIpcAction() { // from class: io.rong.imlib.ChannelClientImpl.59
                @Override // io.rong.imlib.IIpcAction
                public void onAction(IHandler iHandler) throws Exception {
                    iHandler.searchConversations(keyword, ChannelClientImpl.this.convertTypes(conversationTypes), objectNames, channelId, new ProgressResultCallback(resultCallbackAdapter));
                }

                @Override // io.rong.imlib.IIpcAction
                public void onIpcError(IRongCoreEnum.CoreErrorCode errorCode) {
                    RLog.e(ChannelClientImpl.TAG, "searchConversations" + errorCode);
                    resultCallbackAdapter.onFail(IRongCoreEnum.CoreErrorCode.IPC_DISCONNECT);
                }
            });
        }
    }

    @Override // io.rong.imlib.ChannelClient
    @TrackPoint(tag = FwLog.DataBuriedTag.A_SEARCH_MSG)
    public void searchMessages(final Conversation.ConversationType conversationType, final String targetId, final String channelId, final String keyword, final int count, final long beginTime, final IRongCoreCallback.ResultCallback<List<Message>> callback) {
        HashMap map = new HashMap();
        map.put("conversationType", conversationType);
        map.put("targetId", targetId);
        map.put("channelId", channelId);
        map.put("keyword", keyword);
        map.put(StatsDataManager.COUNT, Integer.valueOf(count));
        map.put("beginTime", Long.valueOf(beginTime));
        final IRongCoreCallback.ResultCallback resultCallbackAdapter = DataBuriedHelper.adapter((IRongCoreCallback.ResultCallback) callback, FwLog.DataBuriedTag.A_SEARCH_MSG, "io.rong.imlib.ChannelClientImpl", "searchMessages", (Boolean) false, (Map<String, Object>) map, (Boolean) false);
        if (resultCallbackAdapter == null) {
            RLog.e(TAG, "searchMessages callback is null");
            return;
        }
        if (LibParamsVerify.checkInvalid(LibParamsVerify.checkInit(), resultCallbackAdapter)) {
            return;
        }
        if (TextUtils.isEmpty(keyword)) {
            resultCallbackAdapter.onFail(IRongCoreEnum.CoreErrorCode.INVALID_PARAMETER_KEYWORD);
            return;
        }
        if (count < 0) {
            resultCallbackAdapter.onFail(IRongCoreEnum.CoreErrorCode.INVALID_PARAMETER_COUNT);
            return;
        }
        final int i = count == 0 ? Integer.MAX_VALUE : count;
        if (LibParamsVerify.checkInvalid(LibParamsVerify.checkConversationIdentifier(conversationType, targetId, channelId), resultCallbackAdapter)) {
            return;
        }
        runOnWorkThreadForIpc(new IIpcAction() { // from class: io.rong.imlib.ChannelClientImpl.60
            @Override // io.rong.imlib.IIpcAction
            public void onAction(IHandler iHandler) throws Exception {
                iHandler.searchMessages(targetId, conversationType.getValue(), channelId, keyword, i, beginTime, new ProgressResultCallback(resultCallbackAdapter));
            }

            @Override // io.rong.imlib.IIpcAction
            public void onIpcError(IRongCoreEnum.CoreErrorCode errorCode) {
                RLog.e(ChannelClientImpl.TAG, "searchMessages" + errorCode);
                resultCallbackAdapter.onFail(IRongCoreEnum.CoreErrorCode.IPC_DISCONNECT);
            }
        });
    }

    @Override // io.rong.imlib.ChannelClient
    @TrackPoint(tag = FwLog.DataBuriedTag.A_SEARCH_MSG)
    public void searchMessages(final Conversation.ConversationType conversationType, final String targetId, final String channelId, final String keyword, final long startTime, final long endTime, final int offset, final int limit, final IRongCoreCallback.ResultCallback<List<Message>> callback) {
        HashMap map = new HashMap();
        map.put("conversationType", conversationType);
        map.put("targetId", targetId);
        map.put("channelId", channelId);
        map.put("keyword", keyword);
        map.put(Constant.START_TIME, Long.valueOf(startTime));
        map.put("endTime", Long.valueOf(endTime));
        map.put("offset", Integer.valueOf(offset));
        map.put("limit", Integer.valueOf(limit));
        final IRongCoreCallback.ResultCallback resultCallbackAdapter = DataBuriedHelper.adapter((IRongCoreCallback.ResultCallback) callback, FwLog.DataBuriedTag.A_SEARCH_MSG, "io.rong.imlib.ChannelClientImpl", "searchMessages", (Boolean) false, (Map<String, Object>) map, (Boolean) false);
        if (resultCallbackAdapter == null) {
            RLog.e(TAG, "searchMessages callback is null");
            return;
        }
        if (LibParamsVerify.checkInvalid(LibParamsVerify.checkInit(), resultCallbackAdapter) || LibParamsVerify.checkInvalid(LibParamsVerify.checkConversationIdentifier(conversationType, targetId, channelId), resultCallbackAdapter)) {
            return;
        }
        if (offset < 0) {
            resultCallbackAdapter.onFail(IRongCoreEnum.CoreErrorCode.INVALID_PARAMETER_OFFSET);
            return;
        }
        if (startTime < 0) {
            resultCallbackAdapter.onFail(IRongCoreEnum.CoreErrorCode.INVALID_PARAMETER_START_TIME);
            return;
        }
        if (endTime < 0) {
            resultCallbackAdapter.onFail(IRongCoreEnum.CoreErrorCode.INVALID_PARAMETER_END_TIME);
            return;
        }
        if (startTime > endTime) {
            resultCallbackAdapter.onFail(IRongCoreEnum.CoreErrorCode.INVALID_PARAMETER_START_TIME);
        } else if (limit <= 0) {
            resultCallbackAdapter.onFail(IRongCoreEnum.CoreErrorCode.INVALID_PARAMETER_LIMIT);
        } else {
            final int iMin = Math.min(limit, 100);
            runOnWorkThreadForIpc(new IIpcAction() { // from class: io.rong.imlib.ChannelClientImpl.61
                @Override // io.rong.imlib.IIpcAction
                public void onAction(IHandler iHandler) throws Exception {
                    iHandler.searchMessagesByTimestamp(targetId, conversationType.getValue(), channelId, keyword, startTime, endTime, offset, iMin, new ProgressResultCallback(resultCallbackAdapter));
                }

                @Override // io.rong.imlib.IIpcAction
                public void onIpcError(IRongCoreEnum.CoreErrorCode errorCode) {
                    RLog.e(ChannelClientImpl.TAG, "searchMessages" + errorCode);
                    resultCallbackAdapter.onFail(IRongCoreEnum.CoreErrorCode.IPC_DISCONNECT);
                }
            });
        }
    }

    @Override // io.rong.imlib.ChannelClient
    @TrackPoint(tag = FwLog.DataBuriedTag.A_SEARCH_MSG)
    public void searchMessages(final ConversationIdentifier conversationIdentifier, final String keyword, final String[] objectNameList, final int limit, final long startTime, final IRongCoreCallback.ResultCallback<List<Message>> resultCallback) {
        HashMap map = new HashMap();
        map.put("conversationIdentifier", conversationIdentifier);
        map.put("keyword", keyword);
        map.put("objectNameList", objectNameList);
        map.put("limit", Integer.valueOf(limit));
        map.put(Constant.START_TIME, Long.valueOf(startTime));
        final IRongCoreCallback.ResultCallback resultCallbackAdapter = DataBuriedHelper.adapter((IRongCoreCallback.ResultCallback) resultCallback, FwLog.DataBuriedTag.A_SEARCH_MSG, "io.rong.imlib.ChannelClientImpl", "searchMessages", (Boolean) false, (Map<String, Object>) map, (Boolean) false);
        if (resultCallbackAdapter == null) {
            RLog.e(TAG, "searchMessages resultCallback is null");
            return;
        }
        if (LibParamsVerify.checkInvalid(LibParamsVerify.checkInit(), resultCallbackAdapter) || LibParamsVerify.checkInvalid(LibParamsVerify.checkConversationIdentifier(conversationIdentifier), resultCallbackAdapter)) {
            return;
        }
        if (TextUtils.isEmpty(keyword) || keyword.length() > 1000) {
            resultCallbackAdapter.onError(IRongCoreEnum.CoreErrorCode.INVALID_PARAMETER_KEYWORD);
            return;
        }
        if (limit <= 0) {
            resultCallbackAdapter.onError(IRongCoreEnum.CoreErrorCode.INVALID_PARAMETER_LIMIT);
            return;
        }
        if (startTime < 0) {
            resultCallbackAdapter.onError(IRongCoreEnum.CoreErrorCode.RC_INVALID_PARAMETER_TIMESTAMP);
            return;
        }
        if (objectNameList == null || objectNameList.length == 0) {
            resultCallbackAdapter.onError(IRongCoreEnum.CoreErrorCode.INVALID_PARAMETER_MESSAGE_OBJECT_NAME_LIST);
            return;
        }
        final String[] strArr = (String[]) Arrays.copyOf(objectNameList, Math.min(objectNameList.length, 300));
        for (String str : strArr) {
            if (TextUtils.isEmpty(str) || str.length() > 128) {
                resultCallbackAdapter.onError(IRongCoreEnum.CoreErrorCode.INVALID_PARAMETER_MESSAGE_OBJECT_NAME);
                return;
            }
        }
        final int iMin = Math.min(limit, 100);
        runOnWorkThreadForIpc(new IIpcAction() { // from class: io.rong.imlib.ChannelClientImpl.62
            @Override // io.rong.imlib.IIpcAction
            public void onAction(IHandler iHandler) throws Exception {
                resultCallbackAdapter.onCallback(iHandler.searchMessagesByContent(conversationIdentifier.getTargetId(), conversationIdentifier.getType().getValue(), conversationIdentifier.getChannelId(), keyword, strArr, iMin, startTime));
            }

            @Override // io.rong.imlib.IIpcAction
            public void onIpcError(IRongCoreEnum.CoreErrorCode errorCode) {
                RLog.e(ChannelClientImpl.TAG, "searchMessages" + errorCode);
                resultCallbackAdapter.onFail(IRongCoreEnum.CoreErrorCode.IPC_DISCONNECT);
            }
        });
    }

    @Override // io.rong.imlib.ChannelClient
    @TrackPoint(tag = FwLog.DataBuriedTag.A_SEARCH_USER_MSG)
    public void searchMessagesByUser(final Conversation.ConversationType conversationType, final String targetId, final String channelId, final String userId, final int count, final long beginTime, final IRongCoreCallback.ResultCallback<List<Message>> callback) {
        final int i;
        HashMap map = new HashMap();
        map.put("conversationType", conversationType);
        map.put("targetId", targetId);
        map.put("channelId", channelId);
        map.put("userId", userId);
        map.put(StatsDataManager.COUNT, Integer.valueOf(count));
        map.put("beginTime", Long.valueOf(beginTime));
        final IRongCoreCallback.ResultCallback resultCallbackAdapter = DataBuriedHelper.adapter((IRongCoreCallback.ResultCallback) callback, FwLog.DataBuriedTag.A_SEARCH_USER_MSG, "io.rong.imlib.ChannelClientImpl", "searchMessagesByUser", (Boolean) false, (Map<String, Object>) map, (Boolean) false);
        if (resultCallbackAdapter == null) {
            RLog.e(TAG, "searchMessagesByUser callback is null");
            return;
        }
        if (LibParamsVerify.checkInvalid(LibParamsVerify.checkInit(), resultCallbackAdapter)) {
            return;
        }
        if (count <= 0) {
            RLog.e(TAG, "searchMessagesByUser : count count <= 0 !");
            resultCallbackAdapter.onFail(IRongCoreEnum.CoreErrorCode.INVALID_PARAMETER_COUNT);
            return;
        }
        if (count > 100) {
            RLog.i(TAG, "searchMessagesByUser : count > 100.");
            i = 100;
        } else {
            i = count;
        }
        if (LibParamsVerify.checkInvalid(LibParamsVerify.checkUserId(userId), resultCallbackAdapter) || LibParamsVerify.checkInvalid(LibParamsVerify.checkConversationIdentifier(conversationType, targetId, channelId), resultCallbackAdapter)) {
            return;
        }
        runOnWorkThreadForIpc(new IIpcAction() { // from class: io.rong.imlib.ChannelClientImpl.63
            @Override // io.rong.imlib.IIpcAction
            public void onAction(IHandler iHandler) throws Exception {
                iHandler.searchMessagesByUser(targetId, conversationType.getValue(), channelId, userId, i, beginTime, new ProgressResultCallback(resultCallbackAdapter));
            }

            @Override // io.rong.imlib.IIpcAction
            public void onIpcError(IRongCoreEnum.CoreErrorCode errorCode) {
                RLog.e(ChannelClientImpl.TAG, "searchMessagesByUser" + errorCode);
                resultCallbackAdapter.onFail(IRongCoreEnum.CoreErrorCode.IPC_DISCONNECT);
            }
        });
    }

    @Override // io.rong.imlib.ChannelClient
    @TrackPoint(tag = FwLog.DataBuriedTag.A_SEARCH_MSGS_FOR_CHANNELS)
    public void searchMessagesForChannels(final Conversation.ConversationType conversationType, final String targetId, final String[] channelIds, final String keyword, final long startTime, final int limit, final IRongCoreCallback.ResultCallback<List<Message>> callback) {
        final int i;
        HashMap map = new HashMap();
        map.put("conversationType", conversationType);
        map.put("targetId", targetId);
        map.put("channelIds", channelIds);
        map.put("keyword", keyword);
        map.put(Constant.START_TIME, Long.valueOf(startTime));
        map.put("limit", Integer.valueOf(limit));
        final IRongCoreCallback.ResultCallback resultCallbackAdapter = DataBuriedHelper.adapter((IRongCoreCallback.ResultCallback) callback, FwLog.DataBuriedTag.A_SEARCH_MSGS_FOR_CHANNELS, "io.rong.imlib.ChannelClientImpl", "searchMessagesForChannels", (Boolean) false, (Map<String, Object>) map, (Boolean) false);
        if (resultCallbackAdapter == null) {
            RLog.e(TAG, "searchMessagesForChannels callback is null");
            return;
        }
        if (LibParamsVerify.checkInvalid(LibParamsVerify.checkInit(), resultCallbackAdapter)) {
            return;
        }
        if (limit <= 0) {
            RLog.e(TAG, "searchMessagesByUser : limit <= 0 !");
            resultCallbackAdapter.onFail(IRongCoreEnum.CoreErrorCode.INVALID_PARAMETER_LIMIT);
            return;
        }
        if (limit > 100) {
            RLog.i(TAG, "searchMessagesByUser : count > 100.");
            i = 100;
        } else {
            i = limit;
        }
        if (startTime < 0) {
            RLog.e(TAG, "the parameter of startTime < 0!");
            resultCallbackAdapter.onFail(IRongCoreEnum.CoreErrorCode.RC_INVALID_PARAMETER_TIMESTAMP);
        } else if (TextUtils.isEmpty(keyword) || keyword.length() > 1000) {
            RLog.e(TAG, "the parameter of keyword is null or length > 1000)!");
            resultCallbackAdapter.onFail(IRongCoreEnum.CoreErrorCode.INVALID_PARAMETER_KEYWORD);
        } else {
            if (LibParamsVerify.checkInvalid(LibParamsVerify.checkTargetId(targetId), resultCallbackAdapter) || LibParamsVerify.checkInvalid(LibParamsVerify.checkConversationType(conversationType), resultCallbackAdapter) || LibParamsVerify.checkInvalid(LibParamsVerify.checkChannelIds(channelIds), resultCallbackAdapter)) {
                return;
            }
            runOnWorkThreadForIpc(new IIpcAction() { // from class: io.rong.imlib.ChannelClientImpl.64
                @Override // io.rong.imlib.IIpcAction
                public void onAction(IHandler iHandler) throws Exception {
                    iHandler.searchMessagesForChannels(targetId, conversationType.getValue(), channelIds, keyword, i, startTime, new ProgressResultCallback(resultCallbackAdapter));
                }

                @Override // io.rong.imlib.IIpcAction
                public void onIpcError(IRongCoreEnum.CoreErrorCode errorCode) {
                    RLog.e(ChannelClientImpl.TAG, "searchMessagesForChannels" + errorCode);
                    resultCallbackAdapter.onFail(IRongCoreEnum.CoreErrorCode.IPC_DISCONNECT);
                }
            });
        }
    }

    @Override // io.rong.imlib.ChannelClient
    @TrackPoint(tag = FwLog.DataBuriedTag.A_SEARCH_MSGS_BY_USER_FOR_CHANNELS)
    public void searchMessagesByUserForChannels(final Conversation.ConversationType conversationType, final String targetId, final String[] channelIds, final String userId, final long startTime, final int limit, final IRongCoreCallback.ResultCallback<List<Message>> callback) {
        final int i;
        HashMap map = new HashMap();
        map.put("conversationType", conversationType);
        map.put("targetId", targetId);
        map.put("channelIds", channelIds);
        map.put("userId", userId);
        map.put(Constant.START_TIME, Long.valueOf(startTime));
        map.put("limit", Integer.valueOf(limit));
        final IRongCoreCallback.ResultCallback resultCallbackAdapter = DataBuriedHelper.adapter((IRongCoreCallback.ResultCallback) callback, FwLog.DataBuriedTag.A_SEARCH_MSGS_BY_USER_FOR_CHANNELS, "io.rong.imlib.ChannelClientImpl", "searchMessagesByUserForChannels", (Boolean) false, (Map<String, Object>) map, (Boolean) false);
        if (resultCallbackAdapter == null) {
            RLog.e(TAG, "searchMessagesByUserForChannels callback is null");
            return;
        }
        if (LibParamsVerify.checkInvalid(LibParamsVerify.checkInit(), resultCallbackAdapter)) {
            return;
        }
        if (limit <= 0) {
            RLog.e(TAG, "searchMessagesByUserForChannels : limit <= 0 !");
            resultCallbackAdapter.onFail(IRongCoreEnum.CoreErrorCode.INVALID_PARAMETER_LIMIT);
            return;
        }
        if (limit > 100) {
            RLog.i(TAG, "searchMessagesByUserForChannels : count > 100.");
            i = 100;
        } else {
            i = limit;
        }
        if (startTime < 0) {
            RLog.e(TAG, "the parameter of startTime < 0!");
            resultCallbackAdapter.onFail(IRongCoreEnum.CoreErrorCode.RC_INVALID_PARAMETER_TIMESTAMP);
        } else {
            if (LibParamsVerify.checkInvalid(LibParamsVerify.checkUserId(userId), resultCallbackAdapter) || LibParamsVerify.checkInvalid(LibParamsVerify.checkConversationType(conversationType), resultCallbackAdapter) || LibParamsVerify.checkInvalid(LibParamsVerify.checkTargetId(targetId), resultCallbackAdapter) || LibParamsVerify.checkInvalid(LibParamsVerify.checkChannelIds(channelIds), resultCallbackAdapter)) {
                return;
            }
            runOnWorkThreadForIpc(new IIpcAction() { // from class: io.rong.imlib.ChannelClientImpl.65
                @Override // io.rong.imlib.IIpcAction
                public void onAction(IHandler iHandler) throws Exception {
                    iHandler.searchMessagesByUserForChannels(targetId, conversationType.getValue(), channelIds, userId, i, startTime, new ProgressResultCallback(resultCallbackAdapter));
                }

                @Override // io.rong.imlib.IIpcAction
                public void onIpcError(IRongCoreEnum.CoreErrorCode errorCode) {
                    RLog.e(ChannelClientImpl.TAG, "searchMessagesByUserForChannels" + errorCode);
                    resultCallbackAdapter.onFail(IRongCoreEnum.CoreErrorCode.IPC_DISCONNECT);
                }
            });
        }
    }

    @Override // io.rong.imlib.ChannelClient
    @TrackPoint(tag = FwLog.DataBuriedTag.A_SEARCH_MSGS_BY_USER_FOR_ALL_CHANNEL)
    public void searchMessagesByUserForAllChannel(final Conversation.ConversationType conversationType, final String targetId, final String userId, final long startTime, final int limit, final IRongCoreCallback.ResultCallback<List<Message>> callback) {
        final int i;
        HashMap map = new HashMap();
        map.put("conversationType", conversationType);
        map.put("targetId", targetId);
        map.put("userId", userId);
        map.put(Constant.START_TIME, Long.valueOf(startTime));
        map.put("limit", Integer.valueOf(limit));
        final IRongCoreCallback.ResultCallback resultCallbackAdapter = DataBuriedHelper.adapter((IRongCoreCallback.ResultCallback) callback, FwLog.DataBuriedTag.A_SEARCH_MSGS_BY_USER_FOR_ALL_CHANNEL, "io.rong.imlib.ChannelClientImpl", "searchMessagesByUserForAllChannel", (Boolean) false, (Map<String, Object>) map, (Boolean) false);
        if (resultCallbackAdapter == null) {
            RLog.e(TAG, "searchMessagesByUserForAllChannel callback is null");
            return;
        }
        if (LibParamsVerify.checkInvalid(LibParamsVerify.checkInit(), resultCallbackAdapter)) {
            return;
        }
        if (limit <= 0) {
            RLog.e(TAG, "searchMessagesByUserForAllChannels : limit <= 0 !");
            resultCallbackAdapter.onFail(IRongCoreEnum.CoreErrorCode.INVALID_PARAMETER_LIMIT);
            return;
        }
        if (limit > 100) {
            RLog.i(TAG, "searchMessagesByUserForAllChannels : count > 100.");
            i = 100;
        } else {
            i = limit;
        }
        if (startTime < 0) {
            RLog.e(TAG, "the parameter of startTime < 0!");
            resultCallbackAdapter.onFail(IRongCoreEnum.CoreErrorCode.RC_INVALID_PARAMETER_TIMESTAMP);
        } else {
            if (LibParamsVerify.checkInvalid(LibParamsVerify.checkUserId(userId), resultCallbackAdapter) || LibParamsVerify.checkInvalid(LibParamsVerify.checkConversationType(conversationType), resultCallbackAdapter) || LibParamsVerify.checkInvalid(LibParamsVerify.checkTargetId(targetId), resultCallbackAdapter)) {
                return;
            }
            runOnWorkThreadForIpc(new IIpcAction() { // from class: io.rong.imlib.ChannelClientImpl.66
                @Override // io.rong.imlib.IIpcAction
                public void onAction(IHandler iHandler) throws Exception {
                    iHandler.searchMessagesByUserForAllChannel(targetId, conversationType.getValue(), userId, i, startTime, new ProgressResultCallback(resultCallbackAdapter));
                }

                @Override // io.rong.imlib.IIpcAction
                public void onIpcError(IRongCoreEnum.CoreErrorCode errorCode) {
                    RLog.e(ChannelClientImpl.TAG, "searchMessagesByUserForAllChannel" + errorCode);
                    resultCallbackAdapter.onFail(IRongCoreEnum.CoreErrorCode.IPC_DISCONNECT);
                }
            });
        }
    }

    @Override // io.rong.imlib.ChannelClient
    @TrackPoint(tag = FwLog.DataBuriedTag.A_GET_HISTORY_MSGS)
    public void getHistoryMessages(final Conversation.ConversationType conversationType, final String targetId, final String channelId, final long sentTime, final int before, final int after, final IRongCoreCallback.ResultCallback<List<Message>> callback) {
        HashMap map = new HashMap();
        map.put("conversationType", conversationType);
        map.put("targetId", targetId);
        map.put("channelId", channelId);
        map.put("sentTime", Long.valueOf(sentTime));
        map.put(TtmlNode.ANNOTATION_POSITION_BEFORE, Integer.valueOf(before));
        map.put(TtmlNode.ANNOTATION_POSITION_AFTER, Integer.valueOf(after));
        final IRongCoreCallback.ResultCallback resultCallbackAdapter = DataBuriedHelper.adapter((IRongCoreCallback.ResultCallback) callback, FwLog.DataBuriedTag.A_GET_HISTORY_MSGS, "io.rong.imlib.ChannelClientImpl", GET_HISTORY_MESSAGES, (Boolean) false, (Map<String, Object>) map, (Boolean) false);
        if (resultCallbackAdapter == null) {
            RLog.e(TAG, "getHistoryMessages callback is null");
            return;
        }
        if (LibParamsVerify.checkInvalid(LibParamsVerify.checkInit(), resultCallbackAdapter) || LibParamsVerify.checkInvalid(LibParamsVerify.checkConversationIdentifier(conversationType, targetId, channelId), resultCallbackAdapter)) {
            return;
        }
        if (sentTime < 0) {
            resultCallbackAdapter.onFail(IRongCoreEnum.CoreErrorCode.RC_INVALID_PARAMETER_TIMESTAMP);
            return;
        }
        if (before < 0) {
            resultCallbackAdapter.onFail(IRongCoreEnum.CoreErrorCode.INVALID_PARAMETER_BEFORE);
        } else if (after < 0) {
            resultCallbackAdapter.onFail(IRongCoreEnum.CoreErrorCode.INVALID_PARAMETER_AFTER);
        } else {
            runOnWorkThreadForIpc(new IIpcAction() { // from class: io.rong.imlib.ChannelClientImpl.67
                @Override // io.rong.imlib.IIpcAction
                public void onAction(IHandler iHandler) throws Exception {
                    iHandler.getMatchedMessages(targetId, conversationType.getValue(), channelId, sentTime, before, after, new ProgressResultCallback<Message>(resultCallbackAdapter) { // from class: io.rong.imlib.ChannelClientImpl.67.1
                        @Override // io.rong.imlib.ChannelClientImpl.ProgressResultCallback, io.rong.imlib.IProgressResultCallback
                        public void onComplete() {
                            if (getCallback() != null) {
                                getCallback().onCallback(ChannelClientImpl.this.filterDestructionMessage(conversationType, targetId, channelId, getResult()));
                            }
                        }
                    });
                }

                @Override // io.rong.imlib.IIpcAction
                public void onIpcError(IRongCoreEnum.CoreErrorCode errorCode) {
                    RLog.e(ChannelClientImpl.TAG, ChannelClientImpl.GET_HISTORY_MESSAGES + errorCode);
                    resultCallbackAdapter.onError(IRongCoreEnum.CoreErrorCode.IPC_DISCONNECT);
                }
            });
        }
    }

    @Override // io.rong.imlib.ChannelClient
    @TrackPoint(tag = FwLog.DataBuriedTag.A_GET_FIRST_UNREAD_MSG)
    public void getTheFirstUnreadMessage(final Conversation.ConversationType conversationType, final String targetId, final String channelId, final IRongCoreCallback.ResultCallback<Message> callback) {
        HashMap map = new HashMap();
        map.put("conversationType", conversationType);
        map.put("targetId", targetId);
        map.put("channelId", channelId);
        final IRongCoreCallback.ResultCallback resultCallbackAdapter = DataBuriedHelper.adapter((IRongCoreCallback.ResultCallback) callback, FwLog.DataBuriedTag.A_GET_FIRST_UNREAD_MSG, "io.rong.imlib.ChannelClientImpl", "getTheFirstUnreadMessage", (Boolean) false, (Map<String, Object>) map, (Boolean) false);
        if (resultCallbackAdapter == null) {
            RLog.e(TAG, "getTheFirstUnreadMessage callback is null");
        } else {
            if (LibParamsVerify.checkInvalid(LibParamsVerify.checkInit(), resultCallbackAdapter) || LibParamsVerify.checkInvalid(LibParamsVerify.checkConversationIdentifier(conversationType, targetId, channelId), resultCallbackAdapter)) {
                return;
            }
            runOnWorkThreadForIpc(new IIpcAction() { // from class: io.rong.imlib.ChannelClientImpl.68
                @Override // io.rong.imlib.IIpcAction
                public void onAction(IHandler iHandler) throws Exception {
                    iHandler.getTheFirstUnreadMessage(conversationType.getValue(), targetId, channelId, new ResultCallback(resultCallbackAdapter));
                }

                @Override // io.rong.imlib.IIpcAction
                public void onIpcError(IRongCoreEnum.CoreErrorCode errorCode) {
                    RLog.e(ChannelClientImpl.TAG, "getTheFirstUnreadMessage" + errorCode);
                    resultCallbackAdapter.onFail(IRongCoreEnum.CoreErrorCode.IPC_DISCONNECT);
                }
            });
        }
    }

    /* JADX INFO: Access modifiers changed from: private */
    public int[] convertTypes(Conversation.ConversationType[] conversationTypes) {
        ArrayList arrayList = new ArrayList();
        for (Conversation.ConversationType conversationType : conversationTypes) {
            if (conversationType != null) {
                arrayList.add(Integer.valueOf(conversationType.getValue()));
            }
        }
        return toIntArray(arrayList);
    }

    private int[] toIntArray(Collection<Integer> intCollection) {
        int i = 0;
        if (intCollection == null || intCollection.isEmpty()) {
            return new int[0];
        }
        int[] iArr = new int[intCollection.size()];
        Iterator<Integer> it = intCollection.iterator();
        while (it.hasNext()) {
            iArr[i] = it.next().intValue();
            i++;
        }
        return iArr;
    }

    /* JADX INFO: Access modifiers changed from: private */
    public List<Message> filterDestructionMessage(Conversation.ConversationType conversationType, String targetId, String channelId, List<Message> messages) {
        if (messages == null) {
            return Collections.emptyList();
        }
        ArrayList arrayList = new ArrayList();
        ArrayList arrayList2 = new ArrayList();
        for (Message message : messages) {
            if (message.getContent().isDestruct() && message.getReadTime() > 0) {
                if (!message.getMessageDirection().equals(Message.MessageDirection.RECEIVE)) {
                    arrayList2.add(message);
                } else if ((System.currentTimeMillis() - message.getReadTime()) / 1000 >= message.getContent().getDestructTime()) {
                    arrayList2.add(message);
                }
            }
            arrayList.add(message);
        }
        if (!arrayList2.isEmpty()) {
            int size = arrayList2.size();
            int[] iArr = new int[size];
            for (int i = 0; i < size; i++) {
                iArr[i] = ((Message) arrayList2.get(i)).getMessageId();
            }
            Message[] messageArr = new Message[size];
            arrayList2.toArray(messageArr);
            deleteRemoteMessages(conversationType, targetId, channelId, messageArr, null);
            RongCoreClient.getInstance().deleteMessages(iArr, null);
        }
        return arrayList;
    }

    @Override // io.rong.imlib.ChannelClient
    public void setSyncConversationReadStatusListener(IConversationChannelListener.ConversationChannelSyncConversationReadStatusListener listener) {
        mConversationChannelSyncConversationReadStatusListener = listener;
    }

    @Override // io.rong.imlib.ChannelClient
    public void setConversationChannelTypingStatusListener(final IConversationChannelListener.ConversationChannelTypingStatusListener listener) {
        TypingMessageManager.getInstance().setConversationChannelTypingStatusListener(listener);
    }

    @Override // io.rong.imlib.ChannelClient
    @Deprecated
    public void getMessages(final Conversation.ConversationType conversationType, final String targetId, final String channelId, final HistoryMessageOption historyMessageOption, final IRongCoreCallback.IGetMessageCallback callback) {
        getMessages(conversationType, targetId, channelId, historyMessageOption, new IRongCoreCallback.IGetMessageCallbackEx() { // from class: io.rong.imlib.ChannelClientImpl.69
            @Override // io.rong.imlib.IRongCoreCallback.IGetMessageCallbackEx
            public void onComplete(List<Message> messageList, long timestamp, boolean hasMsg, IRongCoreEnum.CoreErrorCode errorCode) {
                IRongCoreCallback.IGetMessageCallback iGetMessageCallback = callback;
                if (iGetMessageCallback != null) {
                    iGetMessageCallback.onComplete(messageList, errorCode);
                }
            }

            @Override // io.rong.imlib.IRongCoreCallback.IGetMessageCallbackEx
            public void onFail(IRongCoreEnum.CoreErrorCode errorCode) {
                IRongCoreCallback.IGetMessageCallback iGetMessageCallback = callback;
                if (iGetMessageCallback != null) {
                    iGetMessageCallback.onComplete(Collections.emptyList(), errorCode);
                }
            }
        });
    }

    @Override // io.rong.imlib.ChannelClient
    @TrackPoint(tag = FwLog.DataBuriedTag.A_GET_MESSAGES)
    public void getMessages(final Conversation.ConversationType conversationType, final String targetId, final String channelId, final HistoryMessageOption historyMessageOption, final IRongCoreCallback.IGetMessageCallbackEx callback) {
        HashMap map = new HashMap();
        map.put("conversationType", conversationType);
        map.put("targetId", targetId);
        map.put("channelId", channelId);
        map.put("historyMessageOption", historyMessageOption);
        final IRongCoreCallback.IGetMessageCallbackEx iGetMessageCallbackExAdapter = DataBuriedHelper.adapter(callback, FwLog.DataBuriedTag.A_GET_MESSAGES, "io.rong.imlib.ChannelClientImpl", "getMessages", (Boolean) false, (Map<String, Object>) map, (Boolean) false);
        if (iGetMessageCallbackExAdapter == null) {
            RLog.i(TAG, "Callback is null");
            return;
        }
        if (LibParamsVerify.checkInvalid(LibParamsVerify.checkInit(), iGetMessageCallbackExAdapter)) {
            return;
        }
        IRongCoreEnum.CoreErrorCode coreErrorCodeCheckConversationIdentifier = LibParamsVerify.checkConversationIdentifier(conversationType, targetId, channelId);
        if (LibParamsVerify.checkInvalid(coreErrorCodeCheckConversationIdentifier)) {
            if (iGetMessageCallbackExAdapter != null) {
                iGetMessageCallbackExAdapter.onFail(coreErrorCodeCheckConversationIdentifier);
                return;
            }
            return;
        }
        IRongCoreEnum.CoreErrorCode coreErrorCodeCheckNotChatRoom = LibParamsVerify.checkNotChatRoom(conversationType);
        if (LibParamsVerify.checkInvalid(coreErrorCodeCheckNotChatRoom)) {
            if (iGetMessageCallbackExAdapter != null) {
                iGetMessageCallbackExAdapter.onFail(coreErrorCodeCheckNotChatRoom);
            }
        } else if (historyMessageOption == null || historyMessageOption.getCount() <= 0) {
            iGetMessageCallbackExAdapter.onFail(IRongCoreEnum.CoreErrorCode.RC_INVALID_PARAMETER_HISTORY_MESSAGE_OPTION_COUNT);
        } else {
            if (LibParamsVerify.checkInvalid(LibParamsVerify.checkConnection(), iGetMessageCallbackExAdapter)) {
                return;
            }
            runOnWorkThreadOnly(new Runnable() { // from class: io.rong.imlib.ChannelClientImpl$$ExternalSyntheticLambda0
                @Override // java.lang.Runnable
                public final void run() {
                    this.f$0.m302lambda$getMessages$0$iorongimlibChannelClientImpl(conversationType, targetId, channelId, historyMessageOption, iGetMessageCallbackExAdapter);
                }
            });
        }
    }

    /* renamed from: lambda$getMessages$0$io-rong-imlib-ChannelClientImpl, reason: not valid java name */
    /* synthetic */ void m302lambda$getMessages$0$iorongimlibChannelClientImpl(Conversation.ConversationType conversationType, String str, String str2, HistoryMessageOption historyMessageOption, IRongCoreCallback.IGetMessageCallbackEx iGetMessageCallbackEx) {
        if (conversationType == Conversation.ConversationType.PRIVATE || conversationType == Conversation.ConversationType.GROUP) {
            getContinuousMessages(conversationType, str, str2, historyMessageOption, iGetMessageCallbackEx);
        } else {
            getFirstLocalMessages(conversationType, str, str2, historyMessageOption, iGetMessageCallbackEx);
        }
    }

    private final class GetFirstMessageCallback extends IGetMessageWithProcessCallback.Stub {
        private final IRongCoreCallback.IGetMessageCallbackEx callback;
        private Conversation conversation;
        private boolean enabled;
        final List<Message> messages = new ArrayList();
        private HistoryMessageOption option;

        public GetFirstMessageCallback(boolean enabled, Conversation conversation, HistoryMessageOption option, IRongCoreCallback.IGetMessageCallbackEx callback) {
            this.enabled = enabled;
            this.conversation = conversation;
            this.option = option;
            this.callback = callback;
        }

        @Override // io.rong.imlib.IGetMessageWithProcessCallback
        public void onProcess(List<Message> list) throws RemoteException {
            this.messages.addAll(list);
        }

        @Override // io.rong.imlib.IGetMessageWithProcessCallback
        public void onComplete() throws RemoteException {
            if (!useMessageLossLogic()) {
                processMessages();
            } else {
                processMessageLossLogic();
            }
        }

        private boolean useMessageLossLogic() {
            return Conversation.ConversationType.ULTRA_GROUP.equals(this.conversation.getConversationType()) || this.enabled;
        }

        private void processMessages() {
            List<Message> listModifyMessagesByNoMore = ChannelClientImpl.this.modifyMessagesByNoMore(this.messages, this.option);
            this.callback.onComplete(listModifyMessagesByNoMore, ChannelClientImpl.this.getModifiedTimestamp(listModifyMessagesByNoMore, this.option), true, IRongCoreEnum.CoreErrorCode.SUCCESS);
        }

        private void processMessageLossLogic() {
            long dataTime;
            boolean z = true;
            if (this.messages.isEmpty() || this.messages.size() < this.option.getFirstLocalCount()) {
                dataTime = this.option.getDataTime();
            } else {
                dataTime = 0;
                if (this.option.getDataTime() == 0) {
                    dataTime = this.option.getDataTime();
                } else if (!this.messages.isEmpty() && this.messages.get(0).getSentTime() != this.option.getDataTime()) {
                    dataTime = this.option.getDataTime();
                } else if (this.option.isForward()) {
                    for (int i = 0; i < this.messages.size(); i++) {
                        if (this.messages.get(i).isMayHasMoreMessagesBefore() || this.messages.get(i).isEmptyContent()) {
                            dataTime = this.messages.get(i).getSentTime();
                            break;
                        }
                    }
                    z = false;
                } else if (this.option.isForward()) {
                    z = false;
                } else {
                    for (int i2 = 1; i2 < this.messages.size(); i2++) {
                        if (this.messages.get(i2).isMayHasMoreMessagesBefore() || this.messages.get(i2).isEmptyContent()) {
                            dataTime = this.messages.get(i2 - 1).getSentTime();
                            break;
                        }
                    }
                    z = false;
                }
            }
            long j = dataTime;
            if (z) {
                ChannelClientImpl.this.getRemoteMessages(this.conversation, this.option, j, this.callback, this.messages);
            } else {
                processMessages();
            }
        }
    }

    private void getFirstLocalMessages(final Conversation.ConversationType conversationType, final String targetId, final String channelId, final HistoryMessageOption historyMessageOption, final IRongCoreCallback.IGetMessageCallbackEx callback) {
        runOnCurrentThreadForIpc(new IIpcAction() { // from class: io.rong.imlib.ChannelClientImpl.70
            @Override // io.rong.imlib.IIpcAction
            public void onAction(IHandler iHandler) throws Exception {
                Conversation conversation = new Conversation();
                conversation.setConversationType(conversationType);
                conversation.setTargetId(targetId);
                conversation.setChannelId(channelId);
                iHandler.getMessages(conversation, historyMessageOption.getFirstTime(), historyMessageOption.getFirstLocalCount(), historyMessageOption.isForward(), ChannelClientImpl.this.new GetFirstMessageCallback(iHandler.isGROpened(), conversation, historyMessageOption, callback));
            }

            @Override // io.rong.imlib.IIpcAction
            public void onIpcError(IRongCoreEnum.CoreErrorCode errorCode) {
                callback.onFail(errorCode);
            }
        });
    }

    private void getContinuousMessages(Conversation.ConversationType conversationType, String targetId, String channelId, HistoryMessageOption historyMessageOption, final IRongCoreCallback.IGetMessageCallbackEx callback) {
        RemoteHistoryMsgOption.PullOrder pullOrder;
        final Conversation conversation = new Conversation();
        conversation.setConversationType(conversationType);
        conversation.setTargetId(targetId);
        conversation.setChannelId(channelId);
        final RemoteHistoryMsgOption remoteHistoryMsgOption = new RemoteHistoryMsgOption();
        remoteHistoryMsgOption.setDataTime(historyMessageOption.getDataTime());
        if (historyMessageOption.isForward()) {
            pullOrder = RemoteHistoryMsgOption.PullOrder.DESCEND;
        } else {
            pullOrder = RemoteHistoryMsgOption.PullOrder.ASCEND;
        }
        remoteHistoryMsgOption.setOrder(pullOrder);
        remoteHistoryMsgOption.setCount(historyMessageOption.getCount());
        remoteHistoryMsgOption.setIncludeLocalExistMessage(true);
        runOnCurrentThreadForIpc(new IIpcAction() { // from class: io.rong.imlib.ChannelClientImpl.71
            @Override // io.rong.imlib.IIpcAction
            public void onAction(IHandler iHandler) throws Exception {
                iHandler.getContinuousMessages(conversation, remoteHistoryMsgOption, new IResultCallbackEx.Stub() { // from class: io.rong.imlib.ChannelClientImpl.71.1
                    boolean hasMsg;
                    ArrayList result = new ArrayList();
                    long timestamp;

                    @Override // io.rong.imlib.IResultCallbackEx
                    public void onNext(final RemoteModelWrap model, long timestamp, boolean hasMsg) throws RemoteException {
                        this.timestamp = timestamp;
                        this.hasMsg = hasMsg;
                        if (model == null || model.getContent() == null || !(model.getContent() instanceof RongListWrap)) {
                            return;
                        }
                        this.result.addAll(((RongListWrap) model.getContent()).getList());
                    }

                    @Override // io.rong.imlib.IResultCallbackEx
                    public void onFailure(final int errorCode) throws RemoteException {
                        if (callback != null) {
                            callback.onFail(IRongCoreEnum.CoreErrorCode.valueOf(errorCode));
                        }
                    }

                    @Override // io.rong.imlib.IResultCallbackEx
                    public void onComplete() throws RemoteException {
                        if (callback != null) {
                            IRongCoreCallback.IGetMessageCallbackEx iGetMessageCallbackEx = callback;
                            ArrayList arrayList = this.result;
                            if (arrayList == null) {
                                arrayList = new ArrayList();
                            }
                            iGetMessageCallbackEx.onComplete(arrayList, this.timestamp, this.hasMsg, IRongCoreEnum.CoreErrorCode.SUCCESS);
                        }
                    }
                });
            }

            @Override // io.rong.imlib.IIpcAction
            public void onIpcError(IRongCoreEnum.CoreErrorCode errorCode) {
                callback.onFail(errorCode);
            }
        });
    }

    private final class GetRemoteMessageCallback extends IRongCoreCallback.SyncResultCallbackEx<List<Message>, Long, Boolean> {
        private final IRongCoreCallback.IGetMessageCallbackEx callback;
        private final Conversation conversation;
        private final List<Message> onErrorMessageList;
        private final HistoryMessageOption option;

        public GetRemoteMessageCallback(Conversation conversation, HistoryMessageOption option, IRongCoreCallback.IGetMessageCallbackEx callback, List<Message> onErrorMessageList) {
            this.conversation = conversation;
            this.option = option;
            this.callback = callback;
            this.onErrorMessageList = onErrorMessageList;
        }

        @Override // io.rong.imlib.IRongCoreCallback.SyncResultCallbackEx
        public void onSuccess(List<Message> messages, final Long timestamp, final Boolean hasMsg) {
            ChannelClientImpl.this.getLastLocalMessage(this.conversation, this.option, this.callback, this.onErrorMessageList, timestamp.longValue(), hasMsg);
        }

        @Override // io.rong.imlib.IRongCoreCallback.SyncResultCallbackEx
        public void onError(IRongCoreEnum.CoreErrorCode e) {
            List<Message> listModifyMessagesByNoMore = ChannelClientImpl.this.modifyMessagesByNoMore(this.onErrorMessageList, this.option);
            this.callback.onComplete(listModifyMessagesByNoMore, ChannelClientImpl.this.getModifiedTimestamp(listModifyMessagesByNoMore, this.option), true, e);
        }
    }

    /* JADX INFO: Access modifiers changed from: private */
    public void getRemoteMessages(final Conversation conversation, final HistoryMessageOption option, long remoteDataTime, final IRongCoreCallback.IGetMessageCallbackEx callback, final List<Message> onErrorMessageList) {
        RemoteHistoryMsgOption.PullOrder pullOrder;
        final RemoteHistoryMsgOption remoteHistoryMsgOption = new RemoteHistoryMsgOption();
        remoteHistoryMsgOption.setDataTime(remoteDataTime);
        if (option.isForward()) {
            pullOrder = RemoteHistoryMsgOption.PullOrder.DESCEND;
        } else {
            pullOrder = RemoteHistoryMsgOption.PullOrder.ASCEND;
        }
        remoteHistoryMsgOption.setOrder(pullOrder);
        remoteHistoryMsgOption.setCount(option.getRemoteCount());
        remoteHistoryMsgOption.setIncludeLocalExistMessage(true);
        remoteHistoryMsgOption.setNeedList(false);
        final IpcCallbackProxy ipcCallbackProxy = new IpcCallbackProxy(new GetRemoteMessageCallback(conversation, option, callback, onErrorMessageList));
        runOnCurrentThreadForIpc(new IIpcAction() { // from class: io.rong.imlib.ChannelClientImpl.72
            @Override // io.rong.imlib.IIpcAction
            public void onAction(IHandler iHandler) throws Exception {
                iHandler.getRemoteHistoryMessagesOption(conversation, remoteHistoryMsgOption, new IResultCallbackEx.Stub() { // from class: io.rong.imlib.ChannelClientImpl.72.1
                    boolean hasMsg;
                    ArrayList result = new ArrayList();
                    long timestamp;

                    @Override // io.rong.imlib.IResultCallbackEx
                    public void onNext(final RemoteModelWrap model, long timestamp, boolean hasMsg) throws RemoteException {
                        this.timestamp = timestamp;
                        this.hasMsg = hasMsg;
                        if (ipcCallbackProxy.callback == 0 || model == null || model.getContent() == null || !(model.getContent() instanceof RongListWrap)) {
                            return;
                        }
                        this.result.addAll(((RongListWrap) model.getContent()).getList());
                    }

                    /* JADX WARN: Multi-variable type inference failed */
                    @Override // io.rong.imlib.IResultCallbackEx
                    public void onFailure(final int errorCode) throws RemoteException {
                        if (ipcCallbackProxy.callback != 0) {
                            ((IRongCoreCallback.SyncResultCallbackEx) ipcCallbackProxy.callback).onFail(IRongCoreEnum.CoreErrorCode.valueOf(errorCode));
                            ipcCallbackProxy.callback = null;
                        }
                    }

                    /* JADX WARN: Multi-variable type inference failed */
                    @Override // io.rong.imlib.IResultCallbackEx
                    public void onComplete() throws RemoteException {
                        if (ipcCallbackProxy.callback != 0) {
                            IRongCoreCallback.SyncResultCallbackEx syncResultCallbackEx = (IRongCoreCallback.SyncResultCallbackEx) ipcCallbackProxy.callback;
                            ArrayList arrayList = this.result;
                            if (arrayList == null) {
                                arrayList = new ArrayList();
                            }
                            syncResultCallbackEx.onCallback(arrayList, Long.valueOf(this.timestamp), Boolean.valueOf(this.hasMsg));
                            ipcCallbackProxy.callback = null;
                        }
                    }
                });
            }

            @Override // io.rong.imlib.IIpcAction
            public void onIpcError(IRongCoreEnum.CoreErrorCode errorCode) {
                List<Message> listModifyMessagesByNoMore = ChannelClientImpl.this.modifyMessagesByNoMore(onErrorMessageList, option);
                callback.onComplete(listModifyMessagesByNoMore, ChannelClientImpl.this.getModifiedTimestamp(listModifyMessagesByNoMore, option), true, errorCode);
            }
        });
    }

    /* JADX INFO: Access modifiers changed from: private */
    public void getLastLocalMessage(final Conversation conversation, final HistoryMessageOption option, final IRongCoreCallback.IGetMessageCallbackEx callback, final List<Message> onErrorMessageList, final long remoteTime, final Boolean hasMsg) {
        runOnCurrentThreadForIpc(new IIpcAction() { // from class: io.rong.imlib.ChannelClientImpl.73
            @Override // io.rong.imlib.IIpcAction
            public void onAction(IHandler iHandler) throws Exception {
                iHandler.getMessages(conversation, option.getDataTime(), option.getCount(), option.isForward(), new IGetMessageWithProcessCallback.Stub() { // from class: io.rong.imlib.ChannelClientImpl.73.1
                    List<Message> msgList = new ArrayList();

                    @Override // io.rong.imlib.IGetMessageWithProcessCallback
                    public void onProcess(List<Message> list) throws RemoteException {
                        this.msgList.addAll(list);
                    }

                    @Override // io.rong.imlib.IGetMessageWithProcessCallback
                    public void onComplete() throws RemoteException {
                        boolean zBooleanValue = hasMsg.booleanValue();
                        long modifiedTimestamp = ChannelClientImpl.this.getModifiedTimestamp(this.msgList, option);
                        ArrayList arrayList = new ArrayList(this.msgList);
                        if (hasMsg.booleanValue()) {
                            if (option.isForward()) {
                                modifiedTimestamp = Math.max(remoteTime, modifiedTimestamp);
                            } else {
                                modifiedTimestamp = Math.min(remoteTime, modifiedTimestamp);
                            }
                            for (int size = this.msgList.size() - 1; size >= 0; size--) {
                                Message message = this.msgList.get(size);
                                if (option.isForward()) {
                                    if (message.getSentTime() >= modifiedTimestamp) {
                                        break;
                                    }
                                    arrayList.remove(size);
                                } else {
                                    if (message.getSentTime() <= modifiedTimestamp) {
                                        break;
                                    }
                                    arrayList.remove(size);
                                }
                            }
                        } else {
                            zBooleanValue = arrayList.size() == option.getCount();
                        }
                        callback.onComplete(arrayList, modifiedTimestamp, zBooleanValue, IRongCoreEnum.CoreErrorCode.SUCCESS);
                    }
                });
            }

            @Override // io.rong.imlib.IIpcAction
            public void onIpcError(IRongCoreEnum.CoreErrorCode errorCode) {
                List<Message> listModifyMessagesByNoMore = ChannelClientImpl.this.modifyMessagesByNoMore(onErrorMessageList, option);
                callback.onComplete(listModifyMessagesByNoMore, ChannelClientImpl.this.getModifiedTimestamp(listModifyMessagesByNoMore, option), hasMsg.booleanValue(), IRongCoreEnum.CoreErrorCode.IPC_DISCONNECT);
            }
        });
    }

    /* JADX INFO: Access modifiers changed from: private */
    public List<Message> modifyMessagesByNoMore(List<Message> messages, HistoryMessageOption option) {
        ArrayList arrayList = new ArrayList(messages);
        if (!arrayList.isEmpty() && option.getDataTime() == ((Message) arrayList.get(0)).getSentTime()) {
            arrayList.remove(0);
        }
        if (arrayList.size() > option.getCount()) {
            arrayList.remove(arrayList.size() - 1);
        }
        return arrayList;
    }

    /* JADX INFO: Access modifiers changed from: private */
    public long getModifiedTimestamp(List<Message> messages, HistoryMessageOption option) {
        if (messages.isEmpty()) {
            return option.getDataTime();
        }
        return messages.get(messages.size() - 1).getSentTime();
    }

    public static String createLogMsgFromMessageList(List<Message> messageList) {
        StringBuilder sb = new StringBuilder();
        for (Message message : messageList) {
            sb.append("{").append(message.getUId()).append("},{").append(message.getSentTime()).append("};");
        }
        return sb.toString();
    }

    @Override // io.rong.imlib.ChannelClient
    @TrackPoint(tag = FwLog.DataBuriedTag.A_GET_CONVERSATION_TOP_STATUS)
    public void getConversationTopStatus(final String targetId, final Conversation.ConversationType conversationType, final String channelId, final IRongCoreCallback.ResultCallback<Boolean> callback) {
        HashMap map = new HashMap();
        map.put("targetId", targetId);
        map.put("conversationType", conversationType);
        map.put("channelId", channelId);
        final IRongCoreCallback.ResultCallback resultCallbackAdapter = DataBuriedHelper.adapter((IRongCoreCallback.ResultCallback) callback, FwLog.DataBuriedTag.A_GET_CONVERSATION_TOP_STATUS, "io.rong.imlib.ChannelClientImpl", "getConversationTopStatus", (Boolean) false, (Map<String, Object>) map, (Boolean) false);
        if (resultCallbackAdapter == null) {
            RLog.e(TAG, "getTopStatus error, callback is null");
        } else {
            if (LibParamsVerify.checkInvalid(LibParamsVerify.checkInit(), resultCallbackAdapter) || LibParamsVerify.checkInvalid(LibParamsVerify.checkConversationType(conversationType), resultCallbackAdapter) || LibParamsVerify.checkInvalid(LibParamsVerify.checkTargetId(targetId), resultCallbackAdapter)) {
                return;
            }
            runOnWorkThreadForIpc(new IIpcAction() { // from class: io.rong.imlib.ChannelClientImpl.74
                @Override // io.rong.imlib.IIpcAction
                public void onAction(IHandler iHandler) throws Exception {
                    iHandler.getTopStatus(targetId, conversationType.getValue(), channelId, new BooleanCallback((IRongCoreCallback.ResultCallback<Boolean>) resultCallbackAdapter));
                }

                @Override // io.rong.imlib.IIpcAction
                public void onIpcError(IRongCoreEnum.CoreErrorCode errorCode) {
                    RLog.e(ChannelClientImpl.TAG, "getTopStatus error" + errorCode);
                    resultCallbackAdapter.onFail(IRongCoreEnum.CoreErrorCode.IPC_DISCONNECT);
                }
            });
        }
    }

    @Override // io.rong.imlib.ChannelClient
    @TrackPoint(tag = FwLog.DataBuriedTag.A_GET_UNREAD_COUNT)
    public void getUnreadCount(final String targetId, final Conversation.ConversationType conversationType, final String[] objectNames, final String channelId, final IRongCoreCallback.ResultCallback<Integer> callback) {
        HashMap map = new HashMap();
        map.put("targetId", targetId);
        map.put("conversationType", conversationType);
        map.put("objectNames", objectNames);
        map.put("channelId", channelId);
        final IRongCoreCallback.ResultCallback resultCallbackAdapter = DataBuriedHelper.adapter((IRongCoreCallback.ResultCallback) callback, FwLog.DataBuriedTag.A_GET_UNREAD_COUNT, "io.rong.imlib.ChannelClientImpl", "getUnreadCount", (Boolean) false, (Map<String, Object>) map, (Boolean) false);
        if (resultCallbackAdapter == null) {
            RLog.e(TAG, "getUnreadCount error， callback is null");
            return;
        }
        if (LibParamsVerify.checkInvalid(LibParamsVerify.checkInit(), resultCallbackAdapter) || LibParamsVerify.checkInvalid(LibParamsVerify.checkConversationIdentifier(conversationType, targetId, channelId), resultCallbackAdapter)) {
            return;
        }
        if (objectNames == null || objectNames.length == 0) {
            RLog.e(TAG, "getUnreadCount error, objectNames is invalid");
            resultCallbackAdapter.onFail(IRongCoreEnum.CoreErrorCode.INVALID_PARAMETER_MESSAGE_OBJECT_NAME_LIST);
        } else if (SystemUtils.nonSupportSuperGroup(conversationType)) {
            resultCallbackAdapter.onFail(IRongCoreEnum.CoreErrorCode.RC_ULTRA_GROUP_NOT_SUPPORT);
        } else {
            runOnWorkThreadForIpc(new IIpcAction() { // from class: io.rong.imlib.ChannelClientImpl.75
                @Override // io.rong.imlib.IIpcAction
                public void onAction(IHandler iHandler) throws Exception {
                    iHandler.getUnreadCountByObjectName(targetId, conversationType.getValue(), objectNames, channelId, new IntegerCallback(resultCallbackAdapter));
                }

                @Override // io.rong.imlib.IIpcAction
                public void onIpcError(IRongCoreEnum.CoreErrorCode errorCode) {
                    RLog.e(ChannelClientImpl.TAG, "getUnreadCountByObjectName error " + errorCode);
                    resultCallbackAdapter.onFail(IRongCoreEnum.CoreErrorCode.IPC_DISCONNECT);
                }
            });
        }
    }

    private static final class SingletonHolder {
        private static final ChannelClientImpl sInstance = new ChannelClientImpl();

        private SingletonHolder() {
        }
    }

    @Override // io.rong.imlib.ChannelClient
    @TrackPoint(tag = FwLog.DataBuriedTag.A_GET_PRIVATE_MSG_DELIVER_TIME)
    public void getPrivateMessageDeliverTime(final String uid, final String channelId, final IRongCoreCallback.ResultCallback<Long> callback) {
        HashMap map = new HashMap();
        map.put(ToygerFaceService.KEY_TOYGER_UID, uid);
        map.put("channelId", channelId);
        final IRongCoreCallback.ResultCallback resultCallbackAdapter = DataBuriedHelper.adapter((IRongCoreCallback.ResultCallback) callback, FwLog.DataBuriedTag.A_GET_PRIVATE_MSG_DELIVER_TIME, "io.rong.imlib.ChannelClientImpl", "getPrivateMessageDeliverTime", (Boolean) false, (Map<String, Object>) map, (Boolean) false);
        if (resultCallbackAdapter == null) {
            RLog.e(TAG, "getPrivateMessageDeliverTime callback is null. Return directly!!!");
            return;
        }
        if (LibParamsVerify.checkInvalid(LibParamsVerify.checkInit(), resultCallbackAdapter)) {
            return;
        }
        if (TextUtils.isEmpty(uid)) {
            RLog.e(TAG, "uid is empty!");
            resultCallbackAdapter.onFail(IRongCoreEnum.CoreErrorCode.RC_INVALID_PARAMETER_MESSAGE_UID);
        } else {
            if (LibParamsVerify.checkInvalid(LibParamsVerify.checkChannelId(channelId), resultCallbackAdapter)) {
                return;
            }
            getMessageByUid(uid, new IRongCoreCallback.ResultCallback<Message>() { // from class: io.rong.imlib.ChannelClientImpl.76
                @Override // io.rong.imlib.IRongCoreCallback.ResultCallback
                public void onSuccess(Message message) throws InterruptedException {
                    if (message == null) {
                        resultCallbackAdapter.onFail(IRongCoreEnum.CoreErrorCode.RC_INVALID_PARAMETER_MESSAGE_UID);
                        return;
                    }
                    if (message.getMessageDirection() != Message.MessageDirection.SEND) {
                        resultCallbackAdapter.onFail(IRongCoreEnum.CoreErrorCode.INVALID_MESSAGE_DIRECTION);
                        return;
                    }
                    if (SystemUtils.nonSupportSuperGroup(message.getConversationType())) {
                        resultCallbackAdapter.onFail(IRongCoreEnum.CoreErrorCode.RC_ULTRA_GROUP_NOT_SUPPORT);
                        return;
                    }
                    if (message.getSentStatus() == Message.SentStatus.RECEIVED || message.getSentStatus() == Message.SentStatus.READ) {
                        long messageDeliverTime = ChannelClientImpl.this.getMessageDeliverTime(uid);
                        if (messageDeliverTime > 0) {
                            resultCallbackAdapter.onCallback(Long.valueOf(messageDeliverTime));
                            return;
                        } else {
                            final IpcCallbackProxy ipcCallbackProxy = new IpcCallbackProxy(resultCallbackAdapter);
                            ChannelClientImpl.this.runOnWorkThreadForIpc(new IIpcAction() { // from class: io.rong.imlib.ChannelClientImpl.76.1
                                @Override // io.rong.imlib.IIpcAction
                                public void onAction(IHandler iHandler) throws Exception {
                                    iHandler.getPrivateMessageDeliverTime(channelId, uid, new ILongCallback.Stub() { // from class: io.rong.imlib.ChannelClientImpl.76.1.1
                                        /* JADX WARN: Multi-variable type inference failed */
                                        @Override // io.rong.imlib.ILongCallback
                                        public void onComplete(final long result) {
                                            if (ipcCallbackProxy.callback != 0) {
                                                ((IRongCoreCallback.ResultCallback) ipcCallbackProxy.callback).onCallback(Long.valueOf(result));
                                                ipcCallbackProxy.callback = null;
                                            }
                                        }

                                        /* JADX WARN: Multi-variable type inference failed */
                                        @Override // io.rong.imlib.ILongCallback
                                        public void onFailure(final int errorCode) {
                                            if (ipcCallbackProxy.callback != 0) {
                                                ((IRongCoreCallback.ResultCallback) ipcCallbackProxy.callback).onFail(IRongCoreEnum.CoreErrorCode.valueOf(errorCode));
                                                ipcCallbackProxy.callback = null;
                                            }
                                        }
                                    });
                                }

                                /* JADX WARN: Multi-variable type inference failed */
                                @Override // io.rong.imlib.IIpcAction
                                public void onIpcError(IRongCoreEnum.CoreErrorCode errorCode) {
                                    RLog.e(ChannelClientImpl.TAG, "getPrivateMessageDeliverTime" + errorCode);
                                    if (ipcCallbackProxy.callback != 0) {
                                        ((IRongCoreCallback.ResultCallback) ipcCallbackProxy.callback).onFail(IRongCoreEnum.CoreErrorCode.IPC_DISCONNECT);
                                    }
                                }
                            });
                            return;
                        }
                    }
                    resultCallbackAdapter.onFail(IRongCoreEnum.CoreErrorCode.INVALID_MESSAGE_SENT_STATUS);
                }

                @Override // io.rong.imlib.IRongCoreCallback.ResultCallback
                public void onError(IRongCoreEnum.CoreErrorCode e) {
                    resultCallbackAdapter.onFail(IRongCoreEnum.CoreErrorCode.RC_INVALID_PARAMETER_MESSAGE_UID);
                }
            });
        }
    }

    @Override // io.rong.imlib.ChannelClient
    @TrackPoint(tag = FwLog.DataBuriedTag.A_GET_GROUP_MSG_DELIVER_LIST)
    public void getGroupMessageDeliverList(final String uid, final String targetId, final String channelId, final IRongCoreListener.IGetGroupMessageDeliverListCallback callback) {
        HashMap map = new HashMap();
        map.put(ToygerFaceService.KEY_TOYGER_UID, uid);
        map.put("targetId", targetId);
        map.put("channelId", channelId);
        IRongCoreListener.IGetGroupMessageDeliverListCallback iGetGroupMessageDeliverListCallbackAdapter = DataBuriedHelper.adapter(callback, FwLog.DataBuriedTag.A_GET_GROUP_MSG_DELIVER_LIST, "io.rong.imlib.ChannelClientImpl", "getGroupMessageDeliverList", (Boolean) false, (Map<String, Object>) map, (Boolean) false);
        if (iGetGroupMessageDeliverListCallbackAdapter == null) {
            RLog.e(TAG, "getGroupMessageDeliverList callback is null. Return directly!!");
            return;
        }
        if (LibParamsVerify.checkInvalid(LibParamsVerify.checkInit(), iGetGroupMessageDeliverListCallbackAdapter)) {
            return;
        }
        IRongCoreEnum.CoreErrorCode coreErrorCodeCheckTargetChannelId = LibParamsVerify.checkTargetChannelId(targetId, channelId);
        if (LibParamsVerify.checkInvalid(coreErrorCodeCheckTargetChannelId)) {
            iGetGroupMessageDeliverListCallbackAdapter.onError(coreErrorCodeCheckTargetChannelId);
            return;
        }
        IRongCoreEnum.CoreErrorCode coreErrorCodeCheckMessageUid = LibParamsVerify.checkMessageUid(uid);
        if (LibParamsVerify.checkInvalid(coreErrorCodeCheckMessageUid)) {
            iGetGroupMessageDeliverListCallbackAdapter.onError(coreErrorCodeCheckMessageUid);
        } else {
            getMessageByUid(uid, new AnonymousClass77(iGetGroupMessageDeliverListCallbackAdapter, targetId, channelId, uid));
        }
    }

    /* renamed from: io.rong.imlib.ChannelClientImpl$77, reason: invalid class name */
    class AnonymousClass77 extends IRongCoreCallback.ResultCallback<Message> {
        final /* synthetic */ IRongCoreListener.IGetGroupMessageDeliverListCallback val$callback;
        final /* synthetic */ String val$channelId;
        final /* synthetic */ String val$targetId;
        final /* synthetic */ String val$uid;

        AnonymousClass77(final IRongCoreListener.IGetGroupMessageDeliverListCallback val$callback, final String val$targetId, final String val$channelId, final String val$uid) {
            this.val$callback = val$callback;
            this.val$targetId = val$targetId;
            this.val$channelId = val$channelId;
            this.val$uid = val$uid;
        }

        @Override // io.rong.imlib.IRongCoreCallback.ResultCallback
        public void onSuccess(Message message) {
            if (message == null) {
                this.val$callback.onError(IRongCoreEnum.CoreErrorCode.RC_INVALID_PARAMETER_MESSAGE_UID);
                return;
            }
            if (message.getMessageDirection() != Message.MessageDirection.SEND) {
                this.val$callback.onError(IRongCoreEnum.CoreErrorCode.INVALID_MESSAGE_DIRECTION);
                return;
            }
            if (message.getSentStatus() != Message.SentStatus.SENT && message.getSentStatus() != Message.SentStatus.READ && message.getSentStatus() != Message.SentStatus.RECEIVED) {
                this.val$callback.onError(IRongCoreEnum.CoreErrorCode.INVALID_MESSAGE_SENT_STATUS);
            } else if (!SystemUtils.nonSupportSuperGroup(message.getConversationType())) {
                ChannelClientImpl.this.runOnWorkThreadForIpc(new AnonymousClass1());
            } else {
                this.val$callback.onError(IRongCoreEnum.CoreErrorCode.RC_ULTRA_GROUP_NOT_SUPPORT);
            }
        }

        /* renamed from: io.rong.imlib.ChannelClientImpl$77$1, reason: invalid class name */
        class AnonymousClass1 implements IIpcAction {
            AnonymousClass1() {
            }

            @Override // io.rong.imlib.IIpcAction
            public void onAction(IHandler iHandler) throws Exception {
                iHandler.getGroupMessageDeliverList(AnonymousClass77.this.val$targetId, AnonymousClass77.this.val$channelId, AnonymousClass77.this.val$uid, new IGetGroupMessageDeliverCallback.Stub() { // from class: io.rong.imlib.ChannelClientImpl.77.1.1
                    @Override // io.rong.imlib.IGetGroupMessageDeliverCallback
                    public void onSuccess(final int totalCount, final List<GroupMessageDeliverUser> users) {
                        ChannelClientImpl.this.runOnUiThreadSafety(new Runnable() { // from class: io.rong.imlib.ChannelClientImpl.77.1.1.1
                            @Override // java.lang.Runnable
                            public void run() {
                                AnonymousClass77.this.val$callback.onSuccess(totalCount, users);
                            }
                        });
                    }

                    @Override // io.rong.imlib.IGetGroupMessageDeliverCallback
                    public void onError(final int code) {
                        ChannelClientImpl.this.runOnUiThreadSafety(new Runnable() { // from class: io.rong.imlib.ChannelClientImpl.77.1.1.2
                            @Override // java.lang.Runnable
                            public void run() {
                                AnonymousClass77.this.val$callback.onError(IRongCoreEnum.CoreErrorCode.valueOf(code));
                            }
                        });
                    }
                });
            }

            @Override // io.rong.imlib.IIpcAction
            public void onIpcError(IRongCoreEnum.CoreErrorCode errorCode) {
                RLog.e(ChannelClientImpl.TAG, "getGroupMessageDeliverList : " + errorCode);
                AnonymousClass77.this.val$callback.onError(IRongCoreEnum.CoreErrorCode.IPC_DISCONNECT);
            }
        }

        @Override // io.rong.imlib.IRongCoreCallback.ResultCallback
        public void onError(IRongCoreEnum.CoreErrorCode e) {
            this.val$callback.onError(IRongCoreEnum.CoreErrorCode.RC_INVALID_PARAMETER_MESSAGE_UID);
        }
    }

    /* JADX INFO: Access modifiers changed from: private */
    /* JADX WARN: Multi-variable type inference failed */
    /* JADX WARN: Type inference failed for: r3v1, types: [T, java.lang.Long] */
    public long getMessageDeliverTime(final String uid) throws InterruptedException {
        final IRongCoreCallback.ResultCallback.Result result = new IRongCoreCallback.ResultCallback.Result();
        result.t = 0L;
        final CountDownLatch countDownLatch = new CountDownLatch(1);
        runOnWorkThreadForIpc(new IIpcAction() { // from class: io.rong.imlib.ChannelClientImpl.78
            /* JADX WARN: Type inference failed for: r4v1, types: [T, java.lang.Long] */
            @Override // io.rong.imlib.IIpcAction
            public void onAction(IHandler iHandler) throws Exception {
                result.t = Long.valueOf(iHandler.getMessageDeliverTime(uid));
                countDownLatch.countDown();
            }

            @Override // io.rong.imlib.IIpcAction
            public void onIpcError(IRongCoreEnum.CoreErrorCode errorCode) {
                RLog.e(ChannelClientImpl.TAG, "getMessageDeliverTime" + errorCode);
                countDownLatch.countDown();
            }
        });
        try {
            RLog.i(TAG, "getMessageDeliverTime await result " + countDownLatch.await(1000L, TimeUnit.MILLISECONDS));
        } catch (InterruptedException e) {
            RLog.e(TAG, "getMessageDeliverTime ", e);
            Thread.currentThread().interrupt();
        }
        return ((Long) result.t).longValue();
    }

    @Override // io.rong.imlib.ChannelClient
    @TrackPoint(tag = FwLog.DataBuriedTag.A_GET_UID_MSG)
    public void getMessageByUid(final String uid, final IRongCoreCallback.ResultCallback<Message> callback) {
        HashMap map = new HashMap();
        map.put(ToygerFaceService.KEY_TOYGER_UID, uid);
        final IRongCoreCallback.ResultCallback resultCallbackAdapter = DataBuriedHelper.adapter((IRongCoreCallback.ResultCallback) callback, FwLog.DataBuriedTag.A_GET_UID_MSG, "io.rong.imlib.ChannelClientImpl", "getMessageByUid", (Boolean) false, (Map<String, Object>) map, (Boolean) false);
        if (resultCallbackAdapter == null) {
            RLog.e(TAG, "callback is null!");
        } else {
            if (LibParamsVerify.checkInvalid(LibParamsVerify.checkInit(), resultCallbackAdapter) || LibParamsVerify.checkInvalid(LibParamsVerify.checkMessageUid(uid), resultCallbackAdapter)) {
                return;
            }
            runOnWorkThreadForIpc(new IIpcAction() { // from class: io.rong.imlib.ChannelClientImpl.79
                @Override // io.rong.imlib.IIpcAction
                public void onAction(IHandler iHandler) throws Exception {
                    Message messageByUid = iHandler.getMessageByUid(uid);
                    if (messageByUid == null) {
                        resultCallbackAdapter.onFail(IRongCoreEnum.CoreErrorCode.RC_DB_DATA_NOT_FOUND);
                    } else {
                        resultCallbackAdapter.onCallback(messageByUid);
                    }
                }

                @Override // io.rong.imlib.IIpcAction
                public void onIpcError(IRongCoreEnum.CoreErrorCode errorCode) {
                    RLog.e(ChannelClientImpl.TAG, "getMessageByUid " + errorCode);
                    resultCallbackAdapter.onFail(IRongCoreEnum.CoreErrorCode.IPC_DISCONNECT);
                }
            });
        }
    }

    @Override // io.rong.imlib.ChannelClient
    @TrackPoint(tag = FwLog.DataBuriedTag.A_GET_UG_UNREAD_MENTIONED_COUNT)
    public void getUltraGroupUnreadMentionedCount(final String targetId, final IRongCoreCallback.ResultCallback<Integer> callback) {
        HashMap map = new HashMap();
        map.put("targetId", targetId);
        final IRongCoreCallback.ResultCallback resultCallbackAdapter = DataBuriedHelper.adapter((IRongCoreCallback.ResultCallback) callback, FwLog.DataBuriedTag.A_GET_UG_UNREAD_MENTIONED_COUNT, "io.rong.imlib.ChannelClientImpl", "getUltraGroupUnreadMentionedCount", (Boolean) false, (Map<String, Object>) map, (Boolean) false);
        if (resultCallbackAdapter == null) {
            RLog.e(TAG, "getUltraGroupUnreadMentionedCount callback is null");
        } else {
            if (LibParamsVerify.checkInvalid(LibParamsVerify.checkInit(), resultCallbackAdapter) || LibParamsVerify.checkInvalid(LibParamsVerify.checkTargetId(targetId), resultCallbackAdapter)) {
                return;
            }
            runOnWorkThreadForIpc(new IIpcAction() { // from class: io.rong.imlib.ChannelClientImpl.80
                @Override // io.rong.imlib.IIpcAction
                public void onAction(IHandler iHandler) throws Exception {
                    iHandler.getUltraGroupMentionCount(targetId, new IntegerCallback(resultCallbackAdapter));
                }

                @Override // io.rong.imlib.IIpcAction
                public void onIpcError(IRongCoreEnum.CoreErrorCode errorCode) {
                    RLog.e(ChannelClientImpl.TAG, "getUltraGroupUnreadMentionedCount " + errorCode);
                    resultCallbackAdapter.onFail(IRongCoreEnum.CoreErrorCode.IPC_DISCONNECT);
                }
            });
        }
    }

    @Override // io.rong.imlib.ChannelClient
    @TrackPoint(tag = FwLog.DataBuriedTag.A_SEND_UG_TYPING_STATUS)
    public void sendUltraGroupTypingStatus(final String targetId, final String channelId, final IRongCoreEnum.UltraGroupTypingStatus typingStatus, final IRongCoreCallback.OperationCallback callback) {
        HashMap map = new HashMap();
        map.put("targetId", targetId);
        map.put("channelId", channelId);
        map.put("typingStatus", typingStatus);
        IRongCoreCallback.OperationCallback operationCallbackAdapter = DataBuriedHelper.adapter(callback, FwLog.DataBuriedTag.A_SEND_UG_TYPING_STATUS, "io.rong.imlib.ChannelClientImpl", "sendUltraGroupTypingStatus", (Boolean) false, (Map<String, Object>) map, (Boolean) true);
        if (LibParamsVerify.checkInvalid(LibParamsVerify.checkInit(), operationCallbackAdapter) || LibParamsVerify.checkInvalid(LibParamsVerify.checkTargetChannelId(targetId, channelId), operationCallbackAdapter)) {
            return;
        }
        if (typingStatus == null) {
            if (operationCallbackAdapter != null) {
                operationCallbackAdapter.onFail(IRongCoreEnum.CoreErrorCode.INVALID_PARAMETER_STATUS);
            }
        } else {
            if (LibParamsVerify.checkInvalid(LibParamsVerify.checkConnection(), operationCallbackAdapter)) {
                return;
            }
            final IpcCallbackProxy ipcCallbackProxy = new IpcCallbackProxy(operationCallbackAdapter);
            runOnWorkThreadForIpc(new IIpcAction() { // from class: io.rong.imlib.ChannelClientImpl.81
                @Override // io.rong.imlib.IIpcAction
                public void onAction(IHandler iHandler) throws Exception {
                    iHandler.sendUltraGroupTypingStatus(targetId, channelId, typingStatus.ordinal(), new IRongCoreCallback.DefaultOperationCallback((IpcCallbackProxy<IRongCoreCallback.OperationCallback>) ipcCallbackProxy));
                }

                /* JADX WARN: Multi-variable type inference failed */
                @Override // io.rong.imlib.IIpcAction
                public void onIpcError(IRongCoreEnum.CoreErrorCode errorCode) {
                    RLog.e(ChannelClientImpl.TAG, "sendUltraGroupTypingStatus" + errorCode);
                    if (ipcCallbackProxy.callback != 0) {
                        ((IRongCoreCallback.OperationCallback) ipcCallbackProxy.callback).onFail(IRongCoreEnum.CoreErrorCode.IPC_DISCONNECT);
                        ipcCallbackProxy.callback = null;
                    }
                }
            });
        }
    }

    @Override // io.rong.imlib.ChannelClient
    @TrackPoint(tag = FwLog.DataBuriedTag.A_DELETE_UG_MSGS_FOR_ALL_CHANNEL)
    public void deleteUltraGroupMessagesForAllChannel(final String targetId, final long timestamp, final IRongCoreCallback.ResultCallback<Boolean> callback) {
        HashMap map = new HashMap();
        map.put("targetId", targetId);
        map.put("timestamp", Long.valueOf(timestamp));
        final IRongCoreCallback.ResultCallback<Boolean> resultCallbackAdapter = DataBuriedHelper.adapter((IRongCoreCallback.ResultCallback) callback, FwLog.DataBuriedTag.A_DELETE_UG_MSGS_FOR_ALL_CHANNEL, "io.rong.imlib.ChannelClientImpl", "deleteUltraGroupMessagesForAllChannel", (Boolean) false, (Map<String, Object>) map, (Boolean) true);
        if (isDeleteUltraGroupMessagesInvalid(targetId, timestamp, resultCallbackAdapter) || LibParamsVerify.checkInvalid(LibParamsVerify.checkInit(), resultCallbackAdapter)) {
            return;
        }
        runOnWorkThreadForIpc(new IIpcAction() { // from class: io.rong.imlib.ChannelClientImpl.82
            @Override // io.rong.imlib.IIpcAction
            public void onAction(IHandler iHandler) throws Exception {
                iHandler.deleteUltraGroupMessagesForAllChannel(targetId, timestamp, new BooleanCallback((IRongCoreCallback.ResultCallback<Boolean>) resultCallbackAdapter));
            }

            @Override // io.rong.imlib.IIpcAction
            public void onIpcError(IRongCoreEnum.CoreErrorCode errorCode) {
                RLog.e(ChannelClientImpl.TAG, ChannelClientImpl.DELETE_MESSAGES + errorCode);
                IRongCoreCallback.ResultCallback resultCallback = resultCallbackAdapter;
                if (resultCallback != null) {
                    resultCallback.onFail(IRongCoreEnum.CoreErrorCode.IPC_DISCONNECT);
                }
            }
        });
    }

    @Override // io.rong.imlib.ChannelClient
    @TrackPoint(tag = FwLog.DataBuriedTag.A_DELETE_UG_MSGS)
    public void deleteUltraGroupMessages(final String targetId, final String channelId, final long timestamp, final IRongCoreCallback.ResultCallback<Boolean> callback) {
        HashMap map = new HashMap();
        map.put("targetId", targetId);
        map.put("channelId", channelId);
        map.put("timestamp", Long.valueOf(timestamp));
        final IRongCoreCallback.ResultCallback resultCallbackAdapter = DataBuriedHelper.adapter((IRongCoreCallback.ResultCallback) callback, FwLog.DataBuriedTag.A_DELETE_UG_MSGS, "io.rong.imlib.ChannelClientImpl", "deleteUltraGroupMessages", (Boolean) false, (Map<String, Object>) map, (Boolean) true);
        if (LibParamsVerify.checkInvalid(LibParamsVerify.checkInit(), resultCallbackAdapter) || LibParamsVerify.checkInvalid(LibParamsVerify.checkTargetChannelId(targetId, channelId), resultCallbackAdapter) || LibParamsVerify.checkInvalid(LibParamsVerify.checkTime(timestamp), resultCallbackAdapter)) {
            return;
        }
        runOnWorkThreadForIpc(new IIpcAction() { // from class: io.rong.imlib.ChannelClientImpl.83
            @Override // io.rong.imlib.IIpcAction
            public void onAction(IHandler iHandler) throws Exception {
                iHandler.deleteUltraGroupMessages(targetId, channelId, timestamp, new BooleanCallback((IRongCoreCallback.ResultCallback<Boolean>) resultCallbackAdapter));
            }

            @Override // io.rong.imlib.IIpcAction
            public void onIpcError(IRongCoreEnum.CoreErrorCode errorCode) {
                RLog.e(ChannelClientImpl.TAG, ChannelClientImpl.DELETE_MESSAGES + errorCode);
                IRongCoreCallback.ResultCallback resultCallback = resultCallbackAdapter;
                if (resultCallback != null) {
                    resultCallback.onFail(IRongCoreEnum.CoreErrorCode.IPC_DISCONNECT);
                }
            }
        });
    }

    private boolean isDeleteUltraGroupMessagesInvalid(String targetId, long timestamp, IRongCoreCallback.ResultCallback<Boolean> callback) {
        if (TextUtils.isEmpty(targetId)) {
            if (callback != null) {
                callback.onFail(IRongCoreEnum.CoreErrorCode.RC_INVALID_PARAMETER_TARGET_ID);
            }
            return true;
        }
        if (timestamp >= 0) {
            return false;
        }
        if (callback != null) {
            callback.onFail(IRongCoreEnum.CoreErrorCode.RC_INVALID_PARAMETER_TIMESTAMP);
        }
        return true;
    }

    @Override // io.rong.imlib.ChannelClient
    @TrackPoint(tag = FwLog.DataBuriedTag.A_DELETE_REMOTE_UG_MSGS)
    public void deleteRemoteUltraGroupMessages(final String targetId, final String channelId, final long timestamp, final IRongCoreCallback.OperationCallback callback) {
        HashMap map = new HashMap();
        map.put("targetId", targetId);
        map.put("channelId", channelId);
        map.put("timestamp", Long.valueOf(timestamp));
        IRongCoreCallback.OperationCallback operationCallbackAdapter = DataBuriedHelper.adapter(callback, FwLog.DataBuriedTag.A_DELETE_REMOTE_UG_MSGS, "io.rong.imlib.ChannelClientImpl", "deleteRemoteUltraGroupMessages", (Boolean) false, (Map<String, Object>) map, (Boolean) true);
        if (LibParamsVerify.checkInvalid(LibParamsVerify.checkInit(), operationCallbackAdapter) || LibParamsVerify.checkInvalid(LibParamsVerify.checkTargetChannelId(targetId, channelId), operationCallbackAdapter) || LibParamsVerify.checkInvalid(LibParamsVerify.checkTime(timestamp), operationCallbackAdapter) || LibParamsVerify.checkInvalid(LibParamsVerify.checkConnection(), operationCallbackAdapter)) {
            return;
        }
        final IpcCallbackProxy ipcCallbackProxy = new IpcCallbackProxy(operationCallbackAdapter);
        runOnWorkThreadForIpc(new IIpcAction() { // from class: io.rong.imlib.ChannelClientImpl.84
            @Override // io.rong.imlib.IIpcAction
            public void onAction(IHandler iHandler) throws Exception {
                iHandler.deleteRemoteUltraGroupMessages(targetId, channelId, timestamp, new IRongCoreCallback.DefaultOperationCallback((IpcCallbackProxy<IRongCoreCallback.OperationCallback>) ipcCallbackProxy));
            }

            /* JADX WARN: Multi-variable type inference failed */
            @Override // io.rong.imlib.IIpcAction
            public void onIpcError(IRongCoreEnum.CoreErrorCode errorCode) {
                RLog.e(ChannelClientImpl.TAG, ChannelClientImpl.DELETE_MESSAGES + errorCode);
                if (ipcCallbackProxy.callback != 0) {
                    ((IRongCoreCallback.OperationCallback) ipcCallbackProxy.callback).onFail(IRongCoreEnum.CoreErrorCode.IPC_DISCONNECT);
                    ipcCallbackProxy.callback = null;
                }
            }
        });
    }

    @Override // io.rong.imlib.ChannelClient
    @TrackPoint(tag = FwLog.DataBuriedTag.A_MODIFY_UG_MSG)
    public void modifyUltraGroupMessage(final String msgUid, final MessageContent content, final IRongCoreCallback.OperationCallback callback) {
        HashMap map = new HashMap();
        map.put("msgUid", msgUid);
        map.put("content", content);
        IRongCoreCallback.OperationCallback operationCallbackAdapter = DataBuriedHelper.adapter(callback, FwLog.DataBuriedTag.A_MODIFY_UG_MSG, "io.rong.imlib.ChannelClientImpl", "modifyUltraGroupMessage", (Boolean) false, (Map<String, Object>) map, (Boolean) true);
        if (LibParamsVerify.checkInvalid(LibParamsVerify.checkInit(), operationCallbackAdapter) || LibParamsVerify.checkInvalid(LibParamsVerify.checkMessageUid(msgUid), operationCallbackAdapter) || LibParamsVerify.checkInvalid(LibParamsVerify.checkMessageContent(content), operationCallbackAdapter) || LibParamsVerify.checkInvalid(LibParamsVerify.checkConnection(), operationCallbackAdapter)) {
            return;
        }
        final IpcCallbackProxy ipcCallbackProxy = new IpcCallbackProxy(operationCallbackAdapter);
        runOnWorkThreadForIpc(new IIpcAction() { // from class: io.rong.imlib.ChannelClientImpl.85
            @Override // io.rong.imlib.IIpcAction
            public void onAction(IHandler iHandler) throws Exception {
                iHandler.modifyUltraGroupMessage(msgUid, content.encode(), content.getSearchableWord(), new IRongCoreCallback.DefaultOperationCallback((IpcCallbackProxy<IRongCoreCallback.OperationCallback>) ipcCallbackProxy));
            }

            /* JADX WARN: Multi-variable type inference failed */
            @Override // io.rong.imlib.IIpcAction
            public void onIpcError(IRongCoreEnum.CoreErrorCode errorCode) {
                RLog.e(ChannelClientImpl.TAG, ChannelClientImpl.DELETE_MESSAGES + errorCode);
                if (ipcCallbackProxy.callback != 0) {
                    ((IRongCoreCallback.OperationCallback) ipcCallbackProxy.callback).onFail(IRongCoreEnum.CoreErrorCode.IPC_DISCONNECT);
                    ipcCallbackProxy.callback = null;
                }
            }
        });
    }

    @Override // io.rong.imlib.ChannelClient
    @TrackPoint(tag = FwLog.DataBuriedTag.A_SYNC_UG_READ_STATUS)
    public void syncUltraGroupReadStatus(final String targetId, final String channelId, final long timestamp, final IRongCoreCallback.OperationCallback callback) {
        HashMap map = new HashMap();
        map.put("targetId", targetId);
        map.put("channelId", channelId);
        map.put("timestamp", Long.valueOf(timestamp));
        IRongCoreCallback.OperationCallback operationCallbackAdapter = DataBuriedHelper.adapter(callback, FwLog.DataBuriedTag.A_SYNC_UG_READ_STATUS, "io.rong.imlib.ChannelClientImpl", "syncUltraGroupReadStatus", (Boolean) false, (Map<String, Object>) map, (Boolean) true);
        if (LibParamsVerify.checkInvalid(LibParamsVerify.checkInit(), operationCallbackAdapter) || LibParamsVerify.checkInvalid(LibParamsVerify.checkTargetChannelId(targetId, channelId), operationCallbackAdapter) || LibParamsVerify.checkInvalid(LibParamsVerify.checkTime(timestamp), operationCallbackAdapter) || LibParamsVerify.checkInvalid(LibParamsVerify.checkConnection(), operationCallbackAdapter)) {
            return;
        }
        final IpcCallbackProxy ipcCallbackProxy = new IpcCallbackProxy(operationCallbackAdapter);
        runOnWorkThreadForIpc(new IIpcAction() { // from class: io.rong.imlib.ChannelClientImpl.86
            @Override // io.rong.imlib.IIpcAction
            public void onAction(IHandler iHandler) throws Exception {
                iHandler.syncUltraGroupReadStatus(targetId, channelId, timestamp, new IRongCoreCallback.DefaultOperationCallback((IpcCallbackProxy<IRongCoreCallback.OperationCallback>) ipcCallbackProxy));
            }

            /* JADX WARN: Multi-variable type inference failed */
            @Override // io.rong.imlib.IIpcAction
            public void onIpcError(IRongCoreEnum.CoreErrorCode errorCode) {
                RLog.e(ChannelClientImpl.TAG, "syncSuperGroupReadStatus" + errorCode);
                if (ipcCallbackProxy.callback != 0) {
                    ((IRongCoreCallback.OperationCallback) ipcCallbackProxy.callback).onFail(IRongCoreEnum.CoreErrorCode.IPC_DISCONNECT);
                    ipcCallbackProxy.callback = null;
                }
            }
        });
    }

    @Override // io.rong.imlib.ChannelClient
    public void setUltraGroupReadTimeListener(IRongCoreListener.UltraGroupReadTimeListener listener) {
        this.ultraGroupReadTimeListener = listener;
    }

    @Override // io.rong.imlib.ChannelClient
    public void setUltraGroupTypingStatusListener(IRongCoreListener.UltraGroupTypingStatusListener listener) {
        this.ultraGroupTypingStatusListener = listener;
    }

    @Override // io.rong.imlib.ChannelClient
    public void setUltraGroupMessageChangeListener(IRongCoreListener.UltraGroupMessageChangeListener listener) {
        this.ultraGroupMessageChangeListener = listener;
    }

    @Override // io.rong.imlib.ChannelClient
    public void setUserGroupStatusListener(IRongCoreListener.UserGroupStatusListener userGroupStatusListener) {
        this.userGroupStatusListener = userGroupStatusListener;
    }

    @Override // io.rong.imlib.ChannelClient
    @TrackPoint(tag = FwLog.DataBuriedTag.A_GET_UG_CONVERSATION_UNREAD_INFO_LIST)
    public void getUltraGroupConversationUnreadInfoList(final String[] targetIds, final IRongCoreCallback.ResultCallback<List<ConversationUnreadInfo>> callback) {
        HashMap map = new HashMap();
        map.put("targetIds", targetIds);
        final IRongCoreCallback.ResultCallback resultCallbackAdapter = DataBuriedHelper.adapter((IRongCoreCallback.ResultCallback) callback, FwLog.DataBuriedTag.A_GET_UG_CONVERSATION_UNREAD_INFO_LIST, "io.rong.imlib.ChannelClientImpl", "getUltraGroupConversationUnreadInfoList", (Boolean) false, (Map<String, Object>) map, (Boolean) false);
        if (resultCallbackAdapter == null) {
            RLog.e(TAG, "getUltraGroupConversationUnreadInfoList callback is null!");
            return;
        }
        if (LibParamsVerify.checkInvalid(LibParamsVerify.checkInit(), resultCallbackAdapter)) {
            return;
        }
        if (targetIds == null || targetIds.length == 0 || targetIds.length > 20) {
            RLog.e(TAG, "getUltraGroupConversationUnreadInfoList targetIds is invalid!");
            resultCallbackAdapter.onFail(IRongCoreEnum.CoreErrorCode.INVALID_PARAMETER_TARGETID_LIST);
        } else {
            runOnWorkThreadForIpc(new IIpcAction() { // from class: io.rong.imlib.ChannelClientImpl.87
                @Override // io.rong.imlib.IIpcAction
                public void onAction(IHandler iHandler) throws Exception {
                    iHandler.getUltraGroupConversationUnreadInfoList(targetIds, 10, new ProgressResultCallback(resultCallbackAdapter));
                }

                @Override // io.rong.imlib.IIpcAction
                public void onIpcError(IRongCoreEnum.CoreErrorCode errorCode) {
                    RLog.e(ChannelClientImpl.TAG, "getUltraGroupConversationUnreadInfoList " + errorCode);
                    resultCallbackAdapter.onFail(IRongCoreEnum.CoreErrorCode.IPC_DISCONNECT);
                }
            });
        }
    }

    @Override // io.rong.imlib.ChannelClient
    @TrackPoint(tag = FwLog.DataBuriedTag.A_GET_UG_MSG_COUNT_BY_TIME_RANGE)
    public void getUltraGroupMessageCountByTimeRange(final String targetId, final String[] channelIds, final long startTime, final long endTime, IRongCoreCallback.ResultCallback<Integer> callback) {
        HashMap map = new HashMap();
        map.put("targetId", targetId);
        map.put("channelIds", channelIds);
        map.put(Constant.START_TIME, Long.valueOf(startTime));
        map.put("endTime", Long.valueOf(endTime));
        final IRongCoreCallback.ResultCallback resultCallbackAdapter = DataBuriedHelper.adapter((IRongCoreCallback.ResultCallback) callback, FwLog.DataBuriedTag.A_GET_UG_MSG_COUNT_BY_TIME_RANGE, "io.rong.imlib.ChannelClientImpl", "getUltraGroupMessageCountByTimeRange", (Boolean) false, (Map<String, Object>) map, (Boolean) false);
        if (resultCallbackAdapter == null) {
            RLog.e(TAG, "getUltraGroupMessageCountByTimeRange callback is null. Return directly!!!");
            return;
        }
        if (LibParamsVerify.checkInvalid(LibParamsVerify.checkTargetId(targetId), resultCallbackAdapter) || LibParamsVerify.checkInvalid(LibParamsVerify.checkInit(), resultCallbackAdapter)) {
            return;
        }
        if (startTime < 0 || endTime < 0 || startTime > endTime) {
            resultCallbackAdapter.onFail(IRongCoreEnum.CoreErrorCode.RC_INVALID_PARAMETER_TIMESTAMP);
        } else {
            runOnWorkThreadForIpc(new IIpcAction() { // from class: io.rong.imlib.ChannelClientImpl.88
                @Override // io.rong.imlib.IIpcAction
                public void onAction(IHandler iHandler) throws Exception {
                    String[] strArr = channelIds;
                    if (strArr == null) {
                        strArr = new String[0];
                    }
                    iHandler.getUltraGroupMessageCountByTimeRange(targetId, strArr, startTime, endTime, new IntegerCallback(resultCallbackAdapter));
                }

                @Override // io.rong.imlib.IIpcAction
                public void onIpcError(IRongCoreEnum.CoreErrorCode errorCode) {
                    RLog.e(ChannelClientImpl.TAG, "getUltraGroupMessageCountByTimeRange " + errorCode);
                    resultCallbackAdapter.onFail(IRongCoreEnum.CoreErrorCode.IPC_DISCONNECT);
                }
            });
        }
    }

    @Override // io.rong.imlib.ChannelClient
    @TrackPoint(tag = FwLog.DataBuriedTag.A_GET_MSG_COUNT_BY_TIME_RANGE)
    public void getMessageCountByTimeRange(final String targetId, final Conversation.ConversationType conversationType, final long startTime, final long endTime, IRongCoreCallback.ResultCallback<Integer> callback) {
        HashMap map = new HashMap();
        map.put("targetId", targetId);
        map.put("conversationType", conversationType);
        map.put(Constant.START_TIME, Long.valueOf(startTime));
        map.put("endTime", Long.valueOf(endTime));
        final IRongCoreCallback.ResultCallback resultCallbackAdapter = DataBuriedHelper.adapter((IRongCoreCallback.ResultCallback) callback, FwLog.DataBuriedTag.A_GET_MSG_COUNT_BY_TIME_RANGE, "io.rong.imlib.ChannelClientImpl", "getMessageCountByTimeRange", (Boolean) false, (Map<String, Object>) map, (Boolean) false);
        if (resultCallbackAdapter == null) {
            RLog.e(TAG, "getMessageCountByTimeRange callback is null. Return directly!!!");
            return;
        }
        if (LibParamsVerify.checkInvalid(LibParamsVerify.checkInit(), resultCallbackAdapter) || LibParamsVerify.checkInvalid(LibParamsVerify.checkTargetId(targetId), resultCallbackAdapter)) {
            return;
        }
        if (isConversationTypeInvalid(conversationType) || !(Conversation.ConversationType.ULTRA_GROUP.equals(conversationType) || Conversation.ConversationType.PRIVATE.equals(conversationType) || Conversation.ConversationType.GROUP.equals(conversationType))) {
            resultCallbackAdapter.onFail(IRongCoreEnum.CoreErrorCode.RC_INVALID_PARAMETER_CONVERSATION_TYPE);
        } else if (startTime < 0 || endTime < 0 || startTime > endTime) {
            resultCallbackAdapter.onFail(IRongCoreEnum.CoreErrorCode.RC_INVALID_PARAMETER_TIMESTAMP);
        } else {
            runOnWorkThreadForIpc(new IIpcAction() { // from class: io.rong.imlib.ChannelClientImpl.89
                @Override // io.rong.imlib.IIpcAction
                public void onAction(IHandler iHandler) throws Exception {
                    iHandler.getConversationMessageCountByTimeRange(targetId, conversationType.getValue(), startTime, endTime, new IntegerCallback(resultCallbackAdapter));
                }

                @Override // io.rong.imlib.IIpcAction
                public void onIpcError(IRongCoreEnum.CoreErrorCode errorCode) {
                    RLog.e(ChannelClientImpl.TAG, "getUltraGroupMessageCountByTimeRange " + errorCode);
                    resultCallbackAdapter.onFail(IRongCoreEnum.CoreErrorCode.IPC_DISCONNECT);
                }
            });
        }
    }

    @Override // io.rong.imlib.ChannelClient
    @TrackPoint(tag = FwLog.DataBuriedTag.A_SEND_READ_RECEIPT_MSG_V4)
    public void sendReadReceiptMessageV4(final Conversation.ConversationType conversationType, final String targetId, final String channelId, final String startMessageUID, final String endMessageUID, final IRongCoreCallback.OperationCallback callback) {
        HashMap map = new HashMap();
        map.put("conversationType", conversationType);
        map.put("targetId", targetId);
        map.put("channelId", channelId);
        map.put("startMessageUID", startMessageUID);
        map.put("endMessageUID", endMessageUID);
        final IRongCoreCallback.OperationCallback operationCallbackAdapter = DataBuriedHelper.adapter(callback, FwLog.DataBuriedTag.A_SEND_READ_RECEIPT_MSG_V4, "io.rong.imlib.ChannelClientImpl", "sendReadReceiptMessageV4", (Boolean) false, (Map<String, Object>) map, (Boolean) true);
        if (LibParamsVerify.checkInvalid(LibParamsVerify.checkInit(), operationCallbackAdapter)) {
            return;
        }
        runOnWorkThreadForIpc(new IIpcAction() { // from class: io.rong.imlib.ChannelClientImpl.90
            @Override // io.rong.imlib.IIpcAction
            public void onAction(IHandler iHandler) throws Exception {
                String str;
                if (ReadReceiptV2Manager.GroupReadReceiptVersion.GROUP_READ_RECEIPT_V4 != ReadReceiptV2Manager.GroupReadReceiptVersion.valueOf(iHandler.getCachedReadReceiptVersion())) {
                    IRongCoreCallback.OperationCallback operationCallback = operationCallbackAdapter;
                    if (operationCallback != null) {
                        operationCallback.onFail(IRongCoreEnum.CoreErrorCode.RC_GROUP_READ_RECEIPT_VERSION_NOT_SUPPORT);
                        return;
                    }
                    return;
                }
                if (!Conversation.ConversationType.PRIVATE.equals(conversationType) && !Conversation.ConversationType.GROUP.equals(conversationType)) {
                    IRongCoreCallback.OperationCallback operationCallback2 = operationCallbackAdapter;
                    if (operationCallback2 != null) {
                        operationCallback2.onFail(IRongCoreEnum.CoreErrorCode.RC_INVALID_PARAMETER_CONVERSATION_TYPE_NOT_SUPPORT);
                        return;
                    }
                    return;
                }
                if (LibParamsVerify.checkInvalid(LibParamsVerify.checkTargetChannelId(targetId, channelId), operationCallbackAdapter)) {
                    return;
                }
                if (Conversation.ConversationType.GROUP.equals(conversationType) && ChannelClientImpl.this.isMessageUidInvalid(startMessageUID)) {
                    IRongCoreCallback.OperationCallback operationCallback3 = operationCallbackAdapter;
                    if (operationCallback3 != null) {
                        operationCallback3.onFail(IRongCoreEnum.CoreErrorCode.INVALID_PARAMETER_START_MESSAGE_UID);
                        return;
                    }
                    return;
                }
                if (!Conversation.ConversationType.PRIVATE.equals(conversationType) || (str = startMessageUID) == null || str.length() <= 64) {
                    if (ChannelClientImpl.this.isMessageUidInvalid(endMessageUID)) {
                        IRongCoreCallback.OperationCallback operationCallback4 = operationCallbackAdapter;
                        if (operationCallback4 != null) {
                            operationCallback4.onFail(IRongCoreEnum.CoreErrorCode.INVALID_PARAMETER_END_MESSAGE_UID);
                            return;
                        }
                        return;
                    }
                    iHandler.sendReadReceiptMessageV4(conversationType.getValue(), targetId, channelId, startMessageUID, endMessageUID, new ISendReadReceiptMessageCallback.Stub() { // from class: io.rong.imlib.ChannelClientImpl.90.1
                        @Override // io.rong.imlib.ISendReadReceiptMessageCallback
                        public void onSuccess(String msgUId, long sendTime) throws RemoteException {
                            if (operationCallbackAdapter != null) {
                                operationCallbackAdapter.onCallback();
                            }
                        }

                        @Override // io.rong.imlib.ISendReadReceiptMessageCallback
                        public void onError(int code) throws RemoteException {
                            if (operationCallbackAdapter != null) {
                                operationCallbackAdapter.onFail(code);
                            }
                        }
                    });
                    return;
                }
                IRongCoreCallback.OperationCallback operationCallback5 = operationCallbackAdapter;
                if (operationCallback5 != null) {
                    operationCallback5.onFail(IRongCoreEnum.CoreErrorCode.INVALID_PARAMETER_START_MESSAGE_UID);
                }
            }

            @Override // io.rong.imlib.IIpcAction
            public void onIpcError(IRongCoreEnum.CoreErrorCode errorCode) {
                RLog.e(ChannelClientImpl.TAG, "sendReadReceiptMessage " + errorCode);
                IRongCoreCallback.OperationCallback operationCallback = operationCallbackAdapter;
                if (operationCallback != null) {
                    operationCallback.onFail(IRongCoreEnum.CoreErrorCode.IPC_DISCONNECT);
                }
            }
        });
    }

    @Override // io.rong.imlib.ChannelClient
    @TrackPoint(tag = FwLog.DataBuriedTag.A_GET_READ_RECEIPT_MSG_V4)
    public void getMessageReadReceiptV4(final String targetId, final String channelId, final String messageUID, IRongCoreCallback.ResultCallbackEx<Integer, Integer, List<GroupMessageReader>> callback) {
        HashMap map = new HashMap();
        map.put("targetId", targetId);
        map.put("channelId", channelId);
        map.put(SSEManager.MESSAGE_UID, messageUID);
        final IRongCoreCallback.ResultCallbackEx resultCallbackExAdapter = DataBuriedHelper.adapter((IRongCoreCallback.ResultCallbackEx) callback, FwLog.DataBuriedTag.A_GET_READ_RECEIPT_MSG_V4, "io.rong.imlib.ChannelClientImpl", "getMessageReadReceiptV4", (Boolean) false, (Map<String, Object>) map, (Boolean) false);
        if (resultCallbackExAdapter == null) {
            RLog.e(TAG, "getMessageReadReceiptV4 callback is null");
        } else {
            if (LibParamsVerify.checkInvalid(LibParamsVerify.checkInit(), resultCallbackExAdapter) || LibParamsVerify.checkInvalid(LibParamsVerify.checkConnection(), resultCallbackExAdapter)) {
                return;
            }
            runOnWorkThreadForIpc(new IIpcAction() { // from class: io.rong.imlib.ChannelClientImpl.91
                @Override // io.rong.imlib.IIpcAction
                public void onAction(final IHandler iHandler) throws Exception {
                    if (ReadReceiptV2Manager.GroupReadReceiptVersion.GROUP_READ_RECEIPT_V4 != ReadReceiptV2Manager.GroupReadReceiptVersion.valueOf(iHandler.getCachedReadReceiptVersion())) {
                        resultCallbackExAdapter.onFail(IRongCoreEnum.CoreErrorCode.RC_GROUP_READ_RECEIPT_VERSION_NOT_SUPPORT);
                        return;
                    }
                    IRongCoreEnum.CoreErrorCode coreErrorCodeCheckTargetChannelId = LibParamsVerify.checkTargetChannelId(targetId, channelId);
                    if (!LibParamsVerify.checkInvalid(coreErrorCodeCheckTargetChannelId)) {
                        if (ChannelClientImpl.this.isMessageUidInvalid(messageUID)) {
                            resultCallbackExAdapter.onFail(IRongCoreEnum.CoreErrorCode.RC_INVALID_PARAMETER_MESSAGE_UID);
                            return;
                        } else {
                            final IRongCoreCallback.ResultCallbackEx<Integer, Integer, List<GroupMessageReader>> resultCallbackEx = new IRongCoreCallback.ResultCallbackEx<Integer, Integer, List<GroupMessageReader>>() { // from class: io.rong.imlib.ChannelClientImpl.91.1
                                @Override // io.rong.imlib.IRongCoreCallback.ResultCallbackEx
                                public void onSuccess(Integer totalCount, Integer readCount, List<GroupMessageReader> groupMessageReaders) {
                                    try {
                                        Message messageByUid = iHandler.getMessageByUid(messageUID);
                                        if (messageByUid == null) {
                                            resultCallbackExAdapter.onCallback(totalCount, readCount, groupMessageReaders);
                                            return;
                                        }
                                        ReadReceiptInfoV4 readReceiptInfoV4 = messageByUid.getReadReceiptInfoV4();
                                        if (readReceiptInfoV4 == null) {
                                            readReceiptInfoV4 = new ReadReceiptInfoV4();
                                        }
                                        if (groupMessageReaders != null && !groupMessageReaders.isEmpty()) {
                                            boolean z = false;
                                            int size = groupMessageReaders == null ? 0 : groupMessageReaders.size();
                                            int size2 = readReceiptInfoV4.getRespondUserIdList() == null ? 0 : readReceiptInfoV4.getRespondUserIdList().size();
                                            boolean z2 = true;
                                            if (totalCount.intValue() > readReceiptInfoV4.getTotalCount()) {
                                                readReceiptInfoV4.setTotalCount(totalCount.intValue());
                                                z = true;
                                            }
                                            if (readCount.intValue() > readReceiptInfoV4.getReadCount()) {
                                                readReceiptInfoV4.setReadCount(readCount.intValue());
                                                z = true;
                                            }
                                            if (size > size2) {
                                                readReceiptInfoV4.setRespondUserIdList(groupMessageReaders);
                                            } else {
                                                z2 = z;
                                            }
                                            if (z2) {
                                                iHandler.updateReadReceiptRequestInfo(messageUID, readReceiptInfoV4.toJSON().toString());
                                            }
                                            resultCallbackExAdapter.onCallback(Integer.valueOf(readReceiptInfoV4.getTotalCount()), Integer.valueOf(readReceiptInfoV4.getReadCount()), readReceiptInfoV4.getRespondUserIdList());
                                            return;
                                        }
                                        resultCallbackExAdapter.onCallback(Integer.valueOf(readReceiptInfoV4.getTotalCount()), Integer.valueOf(readReceiptInfoV4.getTotalCount()), readReceiptInfoV4.getRespondUserIdList());
                                    } catch (Exception unused) {
                                        resultCallbackExAdapter.onFail(IRongCoreEnum.CoreErrorCode.IPC_DISCONNECT);
                                    }
                                }

                                @Override // io.rong.imlib.IRongCoreCallback.ResultCallbackEx
                                public void onError(IRongCoreEnum.CoreErrorCode e) {
                                    resultCallbackExAdapter.onFail(e);
                                }
                            };
                            iHandler.getMessageReadReceipt(targetId, channelId, messageUID, new IGetMessageReaderV4Callback.Stub() { // from class: io.rong.imlib.ChannelClientImpl.91.2
                                List<GroupMessageReader> result = new ArrayList();

                                @Override // io.rong.imlib.IGetMessageReaderV4Callback
                                public void onNext(List<GroupMessageReader> model) throws RemoteException {
                                    if (model != null) {
                                        this.result.addAll(model);
                                    }
                                }

                                @Override // io.rong.imlib.IGetMessageReaderV4Callback
                                public void onComplete(int totalCount, int readCount) throws RemoteException {
                                    resultCallbackEx.onCallback(Integer.valueOf(totalCount), Integer.valueOf(readCount), this.result);
                                }

                                @Override // io.rong.imlib.IGetMessageReaderV4Callback
                                public void onFailure(int errorCode) throws RemoteException {
                                    resultCallbackEx.onFail(errorCode);
                                }
                            });
                            return;
                        }
                    }
                    resultCallbackExAdapter.onFail(coreErrorCodeCheckTargetChannelId);
                }

                @Override // io.rong.imlib.IIpcAction
                public void onIpcError(IRongCoreEnum.CoreErrorCode errorCode) {
                    RLog.e(ChannelClientImpl.TAG, "sendReadReceiptMessage " + errorCode);
                    resultCallbackExAdapter.onFail(IRongCoreEnum.CoreErrorCode.IPC_DISCONNECT);
                }
            });
        }
    }

    @Override // io.rong.imlib.ChannelClient
    public void removeRemoteConversations(final List<ConversationIdentifier> conversationIdentifiers, final IRongCoreCallback.OperationCallback callback) {
        if (LibParamsVerify.checkInvalid(LibParamsVerify.checkConversationIdentifiersByBatch(conversationIdentifiers, 20), callback)) {
            return;
        }
        runOnWorkThreadForIpc(new IIpcAction() { // from class: io.rong.imlib.ChannelClientImpl.92
            @Override // io.rong.imlib.IIpcAction
            public void onAction(IHandler iHandler) throws Exception {
                if (!iHandler.isOpenSessionConversation()) {
                    IRongCoreCallback.OperationCallback operationCallback = callback;
                    if (operationCallback != null) {
                        operationCallback.onFail(IRongCoreEnum.CoreErrorCode.RC_REAL_TIME_CONVERSATION_UNAVAILABLE);
                        return;
                    }
                    return;
                }
                iHandler.removeRemoteConversations(conversationIdentifiers, new IRongCoreCallback.DefaultOperationCallback(callback));
            }

            @Override // io.rong.imlib.IIpcAction
            public void onIpcError(IRongCoreEnum.CoreErrorCode errorCode) {
                RLog.e(ChannelClientImpl.TAG, ChannelClientImpl.DELETE_MESSAGES + errorCode);
                IRongCoreCallback.OperationCallback operationCallback = callback;
                if (operationCallback != null) {
                    operationCallback.onFail(IRongCoreEnum.CoreErrorCode.IPC_DISCONNECT);
                }
            }
        });
    }

    @Override // io.rong.imlib.ChannelClient
    public void setReadTimestamp(final ConversationIdentifier conversationIdentifier, final long timestamp, final IRongCoreCallback.OperationCallback callback) {
        if (LibParamsVerify.checkInvalid(LibParamsVerify.checkConversationIdentifier(conversationIdentifier), callback)) {
            return;
        }
        runOnWorkThreadForIpc(new IIpcAction() { // from class: io.rong.imlib.ChannelClientImpl.93
            @Override // io.rong.imlib.IIpcAction
            public void onAction(IHandler iHandler) throws Exception {
                if (!iHandler.isOpenSessionConversation()) {
                    IRongCoreCallback.OperationCallback operationCallback = callback;
                    if (operationCallback != null) {
                        operationCallback.onFail(IRongCoreEnum.CoreErrorCode.RC_REAL_TIME_CONVERSATION_UNAVAILABLE);
                        return;
                    }
                    return;
                }
                iHandler.setReadTimestamp(conversationIdentifier.getTargetId(), conversationIdentifier.getChannelId(), conversationIdentifier.getTypeValue(), timestamp, new IRongCoreCallback.DefaultOperationCallback(callback));
            }

            @Override // io.rong.imlib.IIpcAction
            public void onIpcError(IRongCoreEnum.CoreErrorCode errorCode) {
                RLog.e(ChannelClientImpl.TAG, ChannelClientImpl.DELETE_MESSAGES + errorCode);
                IRongCoreCallback.OperationCallback operationCallback = callback;
                if (operationCallback != null) {
                    operationCallback.onFail(IRongCoreEnum.CoreErrorCode.IPC_DISCONNECT);
                }
            }
        });
    }

    private void setPushNotifyLevelListener(IRongCoreListener.PushNotifyLevelListener listener) {
        this.pushNotifyLevelListener = listener;
    }

    void initReceiver(IHandler iHandler) {
        try {
            iHandler.setUltraGroupEventListener(new ReceiveUltraGroupEventListener.Stub() { // from class: io.rong.imlib.ChannelClientImpl.94
                @Override // io.rong.imlib.ReceiveUltraGroupEventListener
                public void onUltraGroupReadTimeReceived(final String targetId, final String channelId, final long time) {
                    ChannelClientImpl.this.runOnWorkThreadOnly(new Runnable() { // from class: io.rong.imlib.ChannelClientImpl.94.1
                        @Override // java.lang.Runnable
                        public void run() {
                            try {
                                IRongCoreListener.UltraGroupReadTimeListener ultraGroupReadTimeListener = ChannelClientImpl.this.ultraGroupReadTimeListener;
                                if (ultraGroupReadTimeListener != null) {
                                    ultraGroupReadTimeListener.onUltraGroupReadTimeReceived(targetId, channelId, time);
                                }
                            } catch (Exception e) {
                                RLog.e(ChannelClientImpl.TAG, "onUltraGroupReadTimeReceived, e:" + e);
                            }
                        }
                    });
                }

                @Override // io.rong.imlib.ReceiveUltraGroupEventListener
                public void onUltraGroupTypingStatusChanged(final List<UltraGroupTypingStatusInfo> infoList) {
                    ChannelClientImpl.this.runOnWorkThreadOnly(new Runnable() { // from class: io.rong.imlib.ChannelClientImpl.94.2
                        @Override // java.lang.Runnable
                        public void run() {
                            try {
                                IRongCoreListener.UltraGroupTypingStatusListener ultraGroupTypingStatusListener = ChannelClientImpl.this.ultraGroupTypingStatusListener;
                                if (ultraGroupTypingStatusListener != null) {
                                    ultraGroupTypingStatusListener.onUltraGroupTypingStatusChanged(infoList);
                                }
                            } catch (Exception e) {
                                RLog.e(ChannelClientImpl.TAG, "onUltraGroupTypingStatusChanged, e:" + e);
                            }
                        }
                    });
                }

                @Override // io.rong.imlib.ReceiveUltraGroupEventListener
                public void onUltraGroupMessageExpansionUpdated(final List<Message> messages) {
                    ChannelClientImpl.this.runOnWorkThreadOnly(new Runnable() { // from class: io.rong.imlib.ChannelClientImpl.94.3
                        @Override // java.lang.Runnable
                        public void run() {
                            try {
                                IRongCoreListener.UltraGroupMessageChangeListener ultraGroupMessageChangeListener = ChannelClientImpl.this.ultraGroupMessageChangeListener;
                                if (ultraGroupMessageChangeListener != null) {
                                    ultraGroupMessageChangeListener.onUltraGroupMessageExpansionUpdated(messages);
                                }
                            } catch (Exception e) {
                                RLog.e(ChannelClientImpl.TAG, "onUltraGroupTypingStatusChanged, e:" + e);
                            }
                        }
                    });
                }

                @Override // io.rong.imlib.ReceiveUltraGroupEventListener
                public void onUltraGroupMessageModified(final List<Message> messages) {
                    ChannelClientImpl.this.runOnWorkThreadOnly(new Runnable() { // from class: io.rong.imlib.ChannelClientImpl.94.4
                        @Override // java.lang.Runnable
                        public void run() {
                            try {
                                IRongCoreListener.UltraGroupMessageChangeListener ultraGroupMessageChangeListener = ChannelClientImpl.this.ultraGroupMessageChangeListener;
                                if (ultraGroupMessageChangeListener != null) {
                                    ultraGroupMessageChangeListener.onUltraGroupMessageModified(messages);
                                }
                            } catch (Exception e) {
                                RLog.e(ChannelClientImpl.TAG, "onUltraGroupTypingStatusChanged, e:" + e);
                            }
                        }
                    });
                }

                @Override // io.rong.imlib.ReceiveUltraGroupEventListener
                public void onUltraGroupMessageRecalled(final List<Message> messages) {
                    ChannelClientImpl.this.runOnWorkThreadOnly(new Runnable() { // from class: io.rong.imlib.ChannelClientImpl.94.5
                        @Override // java.lang.Runnable
                        public void run() {
                            try {
                                IRongCoreListener.UltraGroupMessageChangeListener ultraGroupMessageChangeListener = ChannelClientImpl.this.ultraGroupMessageChangeListener;
                                if (ultraGroupMessageChangeListener != null) {
                                    ultraGroupMessageChangeListener.onUltraGroupMessageRecalled(messages);
                                }
                            } catch (Exception e) {
                                RLog.e(ChannelClientImpl.TAG, "onUltraGroupTypingStatusChanged, e:" + e);
                            }
                        }
                    });
                }

                @Override // io.rong.imlib.ReceiveUltraGroupEventListener
                public void ultraGroupChannelTypeDidChanged(final List<UltraGroupChannelChangeTypeInfo> infoList) {
                    ChannelClientImpl.this.runOnWorkThreadOnly(new Runnable() { // from class: io.rong.imlib.ChannelClientImpl.94.6
                        @Override // java.lang.Runnable
                        public void run() {
                            try {
                                IRongCoreListener.UltraGroupChannelListener ultraGroupChannelListener = ChannelClientImpl.this.ultraGroupChannelListener;
                                if (ultraGroupChannelListener != null) {
                                    ultraGroupChannelListener.ultraGroupChannelTypeDidChanged(infoList);
                                }
                            } catch (Exception e) {
                                RLog.e(ChannelClientImpl.TAG, "onUltraGroupTypingStatusChanged, e:" + e);
                            }
                        }
                    });
                }

                @Override // io.rong.imlib.ReceiveUltraGroupEventListener
                public void ultraGroupChannelUserDidKicked(final List<UltraGroupChannelUserKickedInfo> infoList) {
                    ChannelClientImpl.this.runOnWorkThreadOnly(new Runnable() { // from class: io.rong.imlib.ChannelClientImpl.94.7
                        @Override // java.lang.Runnable
                        public void run() {
                            try {
                                IRongCoreListener.UltraGroupChannelListener ultraGroupChannelListener = ChannelClientImpl.this.ultraGroupChannelListener;
                                if (ultraGroupChannelListener != null) {
                                    ultraGroupChannelListener.ultraGroupChannelUserDidKicked(infoList);
                                }
                            } catch (Exception e) {
                                RLog.e(ChannelClientImpl.TAG, "onUltraGroupTypingStatusChanged, e:" + e);
                            }
                        }
                    });
                }

                @Override // io.rong.imlib.ReceiveUltraGroupEventListener
                public void ultraGroupChannelDidDisbanded(final List<UltraGroupChannelDisbandedInfo> infoList) {
                    ChannelClientImpl.this.runOnWorkThreadOnly(new Runnable() { // from class: io.rong.imlib.ChannelClientImpl.94.8
                        @Override // java.lang.Runnable
                        public void run() {
                            try {
                                IRongCoreListener.UltraGroupChannelListener ultraGroupChannelListener = ChannelClientImpl.this.ultraGroupChannelListener;
                                if (ultraGroupChannelListener != null) {
                                    ultraGroupChannelListener.ultraGroupChannelDidDisbanded(infoList);
                                }
                            } catch (Exception e) {
                                RLog.e(ChannelClientImpl.TAG, "onUltraGroupTypingStatusChanged, e:" + e);
                            }
                        }
                    });
                }

                @Override // io.rong.imlib.ReceiveUltraGroupEventListener
                public void ultraGroupConversationListDidSync(long time) {
                    ChannelClientImpl.this.runOnWorkThreadOnly(new Runnable() { // from class: io.rong.imlib.ChannelClientImpl.94.9
                        @Override // java.lang.Runnable
                        public void run() {
                            try {
                                IRongCoreListener.UltraGroupConversationListener ultraGroupConversationListener = ChannelClientImpl.this.ultraGroupConversationListener;
                                if (ultraGroupConversationListener != null) {
                                    ultraGroupConversationListener.ultraGroupConversationListDidSync();
                                }
                            } catch (Exception e) {
                                RLog.e(ChannelClientImpl.TAG, "onUltraGroupTypingStatusChanged, e:" + e);
                            }
                        }
                    });
                }

                @Override // io.rong.imlib.ReceiveUltraGroupEventListener
                public void onUltraGroupUserGroupEvent(int eventType, final int channelType, final String targetId, final String channelId, final String[] userGroupId) {
                    final IRongCoreListener.UserGroupEventType userGroupEventTypeValueOfCode = IRongCoreListener.UserGroupEventType.valueOfCode(eventType);
                    if (userGroupEventTypeValueOfCode != IRongCoreListener.UserGroupEventType.UNKNOWN) {
                        ChannelClientImpl.this.runOnWorkThreadOnly(new Runnable() { // from class: io.rong.imlib.ChannelClientImpl.94.10
                            @Override // java.lang.Runnable
                            public void run() {
                                if (ChannelClientImpl.this.userGroupStatusListener != null) {
                                    try {
                                        ChannelClientImpl.this.onUserGroupStatusCallback(userGroupEventTypeValueOfCode, ConversationIdentifier.obtain(Conversation.ConversationType.ULTRA_GROUP, targetId, channelId), IRongCoreEnum.UltraGroupChannelType.valueOf(channelType), userGroupId);
                                        return;
                                    } catch (Exception e) {
                                        RLog.e(ChannelClientImpl.TAG, "onUltraGroupUserGroupEvent, e:" + e);
                                        return;
                                    }
                                }
                                RLog.e(ChannelClientImpl.TAG, "onUltraGroupUserGroupEvent, listener null");
                            }
                        });
                    } else {
                        RLog.e(ChannelClientImpl.TAG, "onUltraGroupUserGroupEvent, unknown type:" + eventType);
                    }
                }
            });
        } catch (Exception e) {
            RLog.e(TAG, "setUltraGroupEventListener error, " + e);
        }
    }

    /* renamed from: io.rong.imlib.ChannelClientImpl$137, reason: invalid class name */
    static /* synthetic */ class AnonymousClass137 {
        static final /* synthetic */ int[] $SwitchMap$io$rong$imlib$IRongCoreListener$UserGroupEventType;

        static {
            int[] iArr = new int[IRongCoreListener.UserGroupEventType.values().length];
            $SwitchMap$io$rong$imlib$IRongCoreListener$UserGroupEventType = iArr;
            try {
                iArr[IRongCoreListener.UserGroupEventType.DELETED_GROUP.ordinal()] = 1;
            } catch (NoSuchFieldError unused) {
            }
            try {
                $SwitchMap$io$rong$imlib$IRongCoreListener$UserGroupEventType[IRongCoreListener.UserGroupEventType.ADD_USER.ordinal()] = 2;
            } catch (NoSuchFieldError unused2) {
            }
            try {
                $SwitchMap$io$rong$imlib$IRongCoreListener$UserGroupEventType[IRongCoreListener.UserGroupEventType.DELETE_USER.ordinal()] = 3;
            } catch (NoSuchFieldError unused3) {
            }
            try {
                $SwitchMap$io$rong$imlib$IRongCoreListener$UserGroupEventType[IRongCoreListener.UserGroupEventType.BIND_GROUP.ordinal()] = 4;
            } catch (NoSuchFieldError unused4) {
            }
            try {
                $SwitchMap$io$rong$imlib$IRongCoreListener$UserGroupEventType[IRongCoreListener.UserGroupEventType.DISBAND_GROUP.ordinal()] = 5;
            } catch (NoSuchFieldError unused5) {
            }
        }
    }

    /* JADX INFO: Access modifiers changed from: private */
    public void onUserGroupStatusCallback(IRongCoreListener.UserGroupEventType type, ConversationIdentifier conversationIdentifier, IRongCoreEnum.UltraGroupChannelType ultraGroupChannelType, String[] userGroupId) {
        int i = AnonymousClass137.$SwitchMap$io$rong$imlib$IRongCoreListener$UserGroupEventType[type.ordinal()];
        if (i == 1) {
            this.userGroupStatusListener.userGroupDisbandFrom(conversationIdentifier, userGroupId);
            return;
        }
        if (i == 2) {
            this.userGroupStatusListener.userAddedTo(conversationIdentifier, userGroupId);
            return;
        }
        if (i == 3) {
            this.userGroupStatusListener.userRemovedFrom(conversationIdentifier, userGroupId);
        } else if (i == 4) {
            this.userGroupStatusListener.userGroupBindTo(conversationIdentifier, ultraGroupChannelType, userGroupId);
        } else {
            if (i != 5) {
                return;
            }
            this.userGroupStatusListener.userGroupUnbindFrom(conversationIdentifier, ultraGroupChannelType, userGroupId);
        }
    }

    @Override // io.rong.imlib.ChannelClient
    @TrackPoint(tag = FwLog.DataBuriedTag.A_UPDATE_UG_MSG_EX)
    public void updateUltraGroupMessageExpansion(final Map<String, String> expansion, final String messageUId, final IRongCoreCallback.OperationCallback callback) {
        HashMap map = new HashMap();
        map.put("expansion", expansion);
        map.put("messageUId", messageUId);
        IRongCoreCallback.OperationCallback operationCallbackAdapter = DataBuriedHelper.adapter(callback, FwLog.DataBuriedTag.A_UPDATE_UG_MSG_EX, "io.rong.imlib.ChannelClientImpl", "updateUltraGroupMessageExpansion", (Boolean) false, (Map<String, Object>) map, (Boolean) true);
        if (LibParamsVerify.checkInvalid(LibParamsVerify.checkInit(), operationCallbackAdapter) || isUpdateUltraGroupMesExpParaInvalid(expansion, messageUId, operationCallbackAdapter) || LibParamsVerify.checkInvalid(LibParamsVerify.checkConnection(), operationCallbackAdapter)) {
            return;
        }
        final IpcCallbackProxy ipcCallbackProxy = new IpcCallbackProxy(operationCallbackAdapter);
        runOnWorkThreadForIpc(new IIpcAction() { // from class: io.rong.imlib.ChannelClientImpl.95
            @Override // io.rong.imlib.IIpcAction
            public void onAction(IHandler iHandler) throws Exception {
                iHandler.updateUltraGroupMessageExpansion(expansion, messageUId, new IRongCoreCallback.DefaultOperationCallback((IpcCallbackProxy<IRongCoreCallback.OperationCallback>) ipcCallbackProxy));
            }

            /* JADX WARN: Multi-variable type inference failed */
            @Override // io.rong.imlib.IIpcAction
            public void onIpcError(IRongCoreEnum.CoreErrorCode errorCode) {
                RLog.e(ChannelClientImpl.TAG, "updateMessageExpansion" + errorCode);
                if (ipcCallbackProxy.callback != 0) {
                    ((IRongCoreCallback.OperationCallback) ipcCallbackProxy.callback).onFail(IRongCoreEnum.CoreErrorCode.IPC_DISCONNECT);
                    ipcCallbackProxy.callback = null;
                }
            }
        });
    }

    private boolean isUpdateUltraGroupMesExpParaInvalid(Map<String, String> expansion, String messageUId, IRongCoreCallback.OperationCallback callback) {
        if (SystemUtils.judgeMapInvalid(expansion, callback) || SystemUtils.judgeUIDInvalid(messageUId, callback)) {
            return true;
        }
        if (ExpansionUtils.judgeKVExceedLimit(expansion)) {
            if (callback != null) {
                callback.onFail(IRongCoreEnum.CoreErrorCode.RC_MSG_EXPANSION_SIZE_LIMIT_EXCEED);
            }
            return true;
        }
        if (!ExpansionUtils.judgeKVIllegality(expansion)) {
            return false;
        }
        if (callback != null) {
            callback.onFail(IRongCoreEnum.CoreErrorCode.RC_INVALID_PARAMETER_MESSAGE_EXPANSION);
        }
        return true;
    }

    @Override // io.rong.imlib.ChannelClient
    @TrackPoint(tag = FwLog.DataBuriedTag.A_UPDATE_UG_MSG_EXPANSION)
    public void removeUltraGroupMessageExpansion(final String messageUId, final List<String> keyArray, final IRongCoreCallback.OperationCallback callback) {
        HashMap map = new HashMap();
        map.put("messageUId", messageUId);
        map.put("keyArray", keyArray);
        IRongCoreCallback.OperationCallback operationCallbackAdapter = DataBuriedHelper.adapter(callback, FwLog.DataBuriedTag.A_UPDATE_UG_MSG_EXPANSION, "io.rong.imlib.ChannelClientImpl", "removeUltraGroupMessageExpansion", (Boolean) false, (Map<String, Object>) map, (Boolean) true);
        if (LibParamsVerify.checkInvalid(LibParamsVerify.checkInit(), operationCallbackAdapter) || removeUltraGroupMesExpansionParaInvalid(messageUId, keyArray, operationCallbackAdapter) || LibParamsVerify.checkInvalid(LibParamsVerify.checkConnection(), operationCallbackAdapter)) {
            return;
        }
        final IpcCallbackProxy ipcCallbackProxy = new IpcCallbackProxy(operationCallbackAdapter);
        runOnWorkThreadForIpc(new IIpcAction() { // from class: io.rong.imlib.ChannelClientImpl.96
            @Override // io.rong.imlib.IIpcAction
            public void onAction(IHandler iHandler) throws Exception {
                iHandler.removeUltraMessageExpansion(keyArray, messageUId, new IRongCoreCallback.DefaultOperationCallback((IpcCallbackProxy<IRongCoreCallback.OperationCallback>) ipcCallbackProxy));
            }

            /* JADX WARN: Multi-variable type inference failed */
            @Override // io.rong.imlib.IIpcAction
            public void onIpcError(IRongCoreEnum.CoreErrorCode errorCode) {
                RLog.e(ChannelClientImpl.TAG, "removeMessageExpansion" + errorCode);
                if (ipcCallbackProxy.callback != 0) {
                    ((IRongCoreCallback.OperationCallback) ipcCallbackProxy.callback).onFail(IRongCoreEnum.CoreErrorCode.IPC_DISCONNECT);
                    ipcCallbackProxy.callback = null;
                }
            }
        });
    }

    private boolean removeUltraGroupMesExpansionParaInvalid(String messageUId, List<String> keyArray, IRongCoreCallback.OperationCallback callback) {
        if (SystemUtils.judgeListInvalid(keyArray, callback) || SystemUtils.judgeUIDInvalid(messageUId, callback)) {
            return true;
        }
        if (keyArray != null && !keyArray.isEmpty()) {
            return false;
        }
        if (callback != null) {
            callback.onFail(IRongCoreEnum.CoreErrorCode.RC_INVALID_PARAMETER_ULTRA_GROUP_MESSAGE_EXPANSION_KEY_ARRAY);
        }
        return true;
    }

    @Override // io.rong.imlib.ChannelClient
    public void recallUltraGroupMessage(Message message, IRongCoreCallback.ResultCallback<RecallNotificationMessage> callback) {
        recallUltraGroupMessage(message, false, callback);
    }

    @Override // io.rong.imlib.ChannelClient
    @TrackPoint(tag = FwLog.DataBuriedTag.A_RECALL_UG_MSG)
    public void recallUltraGroupMessage(final Message message, final boolean isDelete, final IRongCoreCallback.ResultCallback<RecallNotificationMessage> callback) {
        HashMap map = new HashMap();
        map.put(PushConst.MESSAGE, message);
        map.put("isDelete", Boolean.valueOf(isDelete));
        final IRongCoreCallback.ResultCallback resultCallbackAdapter = DataBuriedHelper.adapter((IRongCoreCallback.ResultCallback) callback, FwLog.DataBuriedTag.A_RECALL_UG_MSG, "io.rong.imlib.ChannelClientImpl", "recallUltraGroupMessage", (Boolean) false, (Map<String, Object>) map, (Boolean) true);
        if (LibParamsVerify.checkInvalid(LibParamsVerify.checkInit(), resultCallbackAdapter)) {
            return;
        }
        if (message == null) {
            if (resultCallbackAdapter != null) {
                resultCallbackAdapter.onFail(IRongCoreEnum.CoreErrorCode.RC_INVALID_PARAMETER_MESSAGE);
            }
        } else {
            if (LibParamsVerify.checkInvalid(LibParamsVerify.checkConversationType(message.getConversationType()), resultCallbackAdapter) || LibParamsVerify.checkInvalid(LibParamsVerify.checkMessageContent(message.getContent()), resultCallbackAdapter)) {
                return;
            }
            final MessageTag messageTag = (MessageTag) message.getContent().getClass().getAnnotation(MessageTag.class);
            if (messageTag == null || !TextUtils.equals("RC:RcNtf", messageTag.value())) {
                if (LibParamsVerify.checkInvalid(LibParamsVerify.checkConnection(), resultCallbackAdapter)) {
                    return;
                }
                runOnWorkThreadForIpc(new IIpcAction() { // from class: io.rong.imlib.ChannelClientImpl.97
                    @Override // io.rong.imlib.IIpcAction
                    public void onAction(final IHandler iHandler) throws Exception {
                        final String objectName;
                        MessageTag messageTag2 = messageTag;
                        String strValue = messageTag2 != null ? messageTag2.value() : "";
                        final RecallCommandMessage recallCommandMessage = new RecallCommandMessage(message.getUId());
                        recallCommandMessage.setConversationType(message.getConversationType().getValue());
                        recallCommandMessage.setTargetId(message.getTargetId());
                        recallCommandMessage.setSentTime(message.getSentTime());
                        recallCommandMessage.setUserInfo(message.getContent().getUserInfo());
                        recallCommandMessage.setDelete(isDelete);
                        byte[] bArrEncode = recallCommandMessage.encode();
                        MessageTagInfo messageTagInfo = ChannelClientImpl.this.getMessageTagInfo(message.getContent());
                        if (messageTagInfo != null && !TextUtils.isEmpty(messageTagInfo.value())) {
                            objectName = messageTagInfo.value();
                        } else {
                            objectName = message.getObjectName();
                        }
                        IOperationCallback.Stub stub = new IOperationCallback.Stub() { // from class: io.rong.imlib.ChannelClientImpl.97.1
                            @Override // io.rong.imlib.IOperationCallback
                            public void onComplete() {
                                RecallNotificationMessage recallNotificationMessage = new RecallNotificationMessage(RongCoreClient.getInstance().getCurrentUserId(), message.getSentTime(), objectName, recallCommandMessage.isAdmin(), recallCommandMessage.isDelete());
                                MessageContent content = message.getContent();
                                if (content instanceof TextMessage) {
                                    recallNotificationMessage.setRecallContent(((TextMessage) content).getContent());
                                    recallNotificationMessage.setRecallActionTime(System.currentTimeMillis());
                                }
                                recallNotificationMessage.setUserInfo(recallCommandMessage.getUserInfo());
                                recallNotificationMessage.setOriginalMessageContent(content);
                                byte[] bArrEncode2 = recallNotificationMessage.encode();
                                MessageTag messageTag3 = (MessageTag) RecallNotificationMessage.class.getAnnotation(MessageTag.class);
                                if (recallCommandMessage.isDelete()) {
                                    RongCoreClient.getInstance().deleteMessages(new int[]{message.getMessageId()}, null);
                                    if (resultCallbackAdapter != null) {
                                        resultCallbackAdapter.onCallback(recallNotificationMessage);
                                        return;
                                    }
                                    return;
                                }
                                try {
                                    iHandler.setMessageContent(message.getMessageId(), bArrEncode2, messageTag3 == null ? "" : messageTag3.value(), "");
                                    if (resultCallbackAdapter != null) {
                                        resultCallbackAdapter.onCallback(recallNotificationMessage);
                                    }
                                } catch (Exception e) {
                                    RLog.e(ChannelClientImpl.TAG, "recallUltraGroupMessage", e);
                                    if (resultCallbackAdapter != null) {
                                        resultCallbackAdapter.onFail(IRongCoreEnum.CoreErrorCode.IPC_DISCONNECT);
                                    }
                                }
                            }

                            @Override // io.rong.imlib.IOperationCallback
                            public void onFailure(int errorCode) {
                                if (resultCallbackAdapter != null) {
                                    resultCallbackAdapter.onFail(IRongCoreEnum.CoreErrorCode.valueOf(errorCode));
                                }
                            }
                        };
                        iHandler.recallMessage(strValue, bArrEncode, null, message, message.getMessageConfig() != null ? message.getMessageConfig().isDisableNotification() : false, stub);
                    }

                    @Override // io.rong.imlib.IIpcAction
                    public void onIpcError(IRongCoreEnum.CoreErrorCode errorCode) {
                        RLog.e(ChannelClientImpl.TAG, "recallUltraGroupMessage" + errorCode);
                        IRongCoreCallback.ResultCallback resultCallback = resultCallbackAdapter;
                        if (resultCallback != null) {
                            resultCallback.onFail(IRongCoreEnum.CoreErrorCode.IPC_DISCONNECT);
                        }
                    }
                });
            } else if (resultCallbackAdapter != null) {
                resultCallbackAdapter.onFail(IRongCoreEnum.CoreErrorCode.RC_INVALID_PARAMETER_ULTRA_GROUP_MESSAGE_OBJECT_NAME);
            }
        }
    }

    @Override // io.rong.imlib.ChannelClient
    @TrackPoint(tag = FwLog.DataBuriedTag.A_GET_UG_CONVERSATION_LIST_FOR_ALL_CHANNEL)
    public void getUltraGroupConversationListForAllChannel(final IRongCoreCallback.ResultCallback<List<Conversation>> callback) {
        final IRongCoreCallback.ResultCallback resultCallbackAdapter = DataBuriedHelper.adapter((IRongCoreCallback.ResultCallback) callback, FwLog.DataBuriedTag.A_GET_UG_CONVERSATION_LIST_FOR_ALL_CHANNEL, "io.rong.imlib.ChannelClientImpl", "getUltraGroupConversationListForAllChannel", (Boolean) false, (Map<String, Object>) new HashMap(), (Boolean) false);
        if (resultCallbackAdapter == null) {
            RLog.e(TAG, "getUltraGroupConversationListForAllChannel callback is null");
        } else {
            if (LibParamsVerify.checkInvalid(LibParamsVerify.checkInit(), resultCallbackAdapter) || LibParamsVerify.checkInvalid(LibParamsVerify.checkConnection(), resultCallbackAdapter)) {
                return;
            }
            runOnWorkThreadForIpc(new IIpcAction() { // from class: io.rong.imlib.ChannelClientImpl.98
                @Override // io.rong.imlib.IIpcAction
                public void onAction(IHandler iHandler) throws Exception {
                    iHandler.getUltraGroupConversationListByBatch(10, new ProgressResultCallback(resultCallbackAdapter));
                }

                @Override // io.rong.imlib.IIpcAction
                public void onIpcError(IRongCoreEnum.CoreErrorCode errorCode) {
                    RLog.e(ChannelClientImpl.TAG, "getUltraGroupConversationListForAllChannel" + errorCode);
                    IRongCoreCallback.ResultCallback resultCallback = resultCallbackAdapter;
                    if (resultCallback != null) {
                        resultCallback.onFail(IRongCoreEnum.CoreErrorCode.IPC_DISCONNECT);
                    }
                }
            });
        }
    }

    @Override // io.rong.imlib.ChannelClient
    @TrackPoint(tag = FwLog.DataBuriedTag.A_GET_BATCH_REMOTE_UG_MSG)
    public void getBatchRemoteUltraGroupMessages(final List<Message> msgList, final IRongCoreCallback.IGetBatchRemoteUltraGroupMessageCallback callback) {
        HashMap map = new HashMap();
        map.put("msgList", msgList);
        final IRongCoreCallback.IGetBatchRemoteUltraGroupMessageCallback iGetBatchRemoteUltraGroupMessageCallbackAdapter = DataBuriedHelper.adapter(callback, FwLog.DataBuriedTag.A_GET_BATCH_REMOTE_UG_MSG, "io.rong.imlib.ChannelClientImpl", "getBatchRemoteUltraGroupMessages", (Boolean) false, (Map<String, Object>) map, (Boolean) false);
        if (iGetBatchRemoteUltraGroupMessageCallbackAdapter == null) {
            RLog.e(TAG, "getBatchRemoteUltraGroupMessages callback is null");
            return;
        }
        if (LibParamsVerify.checkInvalid(LibParamsVerify.checkInit(), iGetBatchRemoteUltraGroupMessageCallbackAdapter)) {
            return;
        }
        if (CollectionUtils.checkNullOrEmptyOrContainsNull(msgList)) {
            iGetBatchRemoteUltraGroupMessageCallbackAdapter.onFail(IRongCoreEnum.CoreErrorCode.RC_INVALID_PARAMETER_MESSAGE_LIST);
        } else {
            if (LibParamsVerify.checkInvalid(LibParamsVerify.checkConnection(), iGetBatchRemoteUltraGroupMessageCallbackAdapter)) {
                return;
            }
            runOnCurrentThreadForIpc(new IIpcAction() { // from class: io.rong.imlib.ChannelClientImpl.99
                @Override // io.rong.imlib.IIpcAction
                public void onAction(IHandler iHandler) throws Exception {
                    iHandler.getBatchRemoteUltraGroupMessages(msgList, new IGetBatchRemoteUltraGroupMessageCallback.Stub() { // from class: io.rong.imlib.ChannelClientImpl.99.1
                        @Override // io.rong.imlib.IGetBatchRemoteUltraGroupMessageCallback
                        public void onSuccess(List<Message> matchedMsgList, List<Message> notMatchedMsgList) {
                            iGetBatchRemoteUltraGroupMessageCallbackAdapter.callback(matchedMsgList, notMatchedMsgList);
                        }

                        @Override // io.rong.imlib.IGetBatchRemoteUltraGroupMessageCallback
                        public void onError(final int code) {
                            iGetBatchRemoteUltraGroupMessageCallbackAdapter.onFail(IRongCoreEnum.CoreErrorCode.valueOf(code));
                        }
                    });
                }

                @Override // io.rong.imlib.IIpcAction
                public void onIpcError(IRongCoreEnum.CoreErrorCode errorCode) {
                    RLog.e(ChannelClientImpl.TAG, "getBatchRemoteUltraGroupMessages : " + errorCode);
                    iGetBatchRemoteUltraGroupMessageCallbackAdapter.onFail(IRongCoreEnum.CoreErrorCode.IPC_DISCONNECT);
                }
            });
        }
    }

    @Override // io.rong.imlib.ChannelClient
    @TrackPoint(tag = FwLog.DataBuriedTag.A_GET_ALL_CHANNEL_CONVERSATION)
    public void getConversationListForAllChannel(final Conversation.ConversationType conversationType, final String targetId, final IRongCoreCallback.ResultCallback<List<Conversation>> callback) {
        HashMap map = new HashMap();
        map.put("conversationType", conversationType);
        map.put("targetId", targetId);
        final IRongCoreCallback.ResultCallback resultCallbackAdapter = DataBuriedHelper.adapter((IRongCoreCallback.ResultCallback) callback, FwLog.DataBuriedTag.A_GET_ALL_CHANNEL_CONVERSATION, "io.rong.imlib.ChannelClientImpl", "getConversationListForAllChannel", (Boolean) false, (Map<String, Object>) map, (Boolean) false);
        if (resultCallbackAdapter == null) {
            RLog.e(TAG, "getConversationListForAllChannel callback is null");
            return;
        }
        if (LibParamsVerify.checkInvalid(LibParamsVerify.checkInit(), resultCallbackAdapter) || LibParamsVerify.checkInvalid(LibParamsVerify.checkTargetId(targetId), resultCallbackAdapter) || LibParamsVerify.checkInvalid(LibParamsVerify.checkConversationType(conversationType), resultCallbackAdapter)) {
            return;
        }
        if (!Conversation.ConversationType.ULTRA_GROUP.equals(conversationType) && !Conversation.ConversationType.PRIVATE.equals(conversationType) && !Conversation.ConversationType.GROUP.equals(conversationType)) {
            resultCallbackAdapter.onFail(IRongCoreEnum.CoreErrorCode.RC_INVALID_PARAMETER_CONVERSATION_TYPE);
        } else {
            runOnWorkThreadForIpc(new IIpcAction() { // from class: io.rong.imlib.ChannelClientImpl.100
                @Override // io.rong.imlib.IIpcAction
                public void onAction(IHandler iHandler) throws Exception {
                    iHandler.getConversationListForAllChannel(conversationType.getValue(), targetId, 10, new ProgressResultCallback(resultCallbackAdapter));
                }

                @Override // io.rong.imlib.IIpcAction
                public void onIpcError(IRongCoreEnum.CoreErrorCode errorCode) {
                    RLog.e(ChannelClientImpl.TAG, "getConversationListForAllChannel" + errorCode);
                    resultCallbackAdapter.onFail(IRongCoreEnum.CoreErrorCode.IPC_DISCONNECT);
                }
            });
        }
    }

    @Override // io.rong.imlib.ChannelClient
    @TrackPoint(tag = FwLog.DataBuriedTag.SET_NOTIFICATION_QUIET_HOURS_LEVEL)
    public void setNotificationQuietHoursLevel(final NotificationQuietHoursSetting setting, IRongCoreCallback.OperationCallback callback) {
        HashMap map = new HashMap();
        map.put(a.x, setting);
        DataBuriedHelper.obtainDirectStat(FwLog.DataBuriedTag.SET_NOTIFICATION_QUIET_HOURS_LEVEL, "io.rong.imlib.ChannelClientImpl", "setNotificationQuietHoursLevel", false, map).finish();
        if (setting == null) {
            RLog.e(TAG, "The setting parameters are abnormal。");
            if (callback != null) {
                callback.onFail(IRongCoreEnum.CoreErrorCode.UNKNOWN);
                return;
            }
            return;
        }
        setNotificationQuietHoursLevel(setting.getStartTime(), setting.getSpanMinutes(), setting.getTimeZone(), setting.getLevel(), callback);
    }

    @Override // io.rong.imlib.ChannelClient
    @TrackPoint(tag = FwLog.DataBuriedTag.SET_NOTIFICATION_QUIET_HOURS_LEVEL)
    public void setNotificationQuietHoursLevel(final String startTime, final int spanMinutes, final IRongCoreEnum.PushNotificationQuietHoursLevel level, final IRongCoreCallback.OperationCallback callback) {
        HashMap map = new HashMap();
        map.put(Constant.START_TIME, startTime);
        map.put("spanMinutes", Integer.valueOf(spanMinutes));
        map.put(DBHelpTool.RecordEntry.COLUMN_NAME_LEVEL, level);
        setNotificationQuietHoursLevel(startTime, spanMinutes, null, level, DataBuriedHelper.adapter(callback, FwLog.DataBuriedTag.SET_NOTIFICATION_QUIET_HOURS_LEVEL, "io.rong.imlib.ChannelClientImpl", "setNotificationQuietHoursLevel", (Boolean) false, (Map<String, Object>) map, (Boolean) true));
    }

    private void setNotificationQuietHoursLevel(final String startTime, final int spanMinutes, final String timeZone, final IRongCoreEnum.PushNotificationQuietHoursLevel level, final IRongCoreCallback.OperationCallback callback) {
        if (LibParamsVerify.checkInvalid(LibParamsVerify.checkInit(), callback) || isSetNotifiQuietHourParaInvalid(startTime, spanMinutes, level, callback)) {
            return;
        }
        if (IRongCoreEnum.PushNotificationQuietHoursLevel.PUSH_NOTIFICATION_QUIET_HOURS_LEVEL_DEFAULT.equals(level)) {
            removeNotificationQuietHours(callback);
        } else {
            if (LibParamsVerify.checkInvalid(LibParamsVerify.checkConnection(), callback)) {
                return;
            }
            final IpcCallbackProxy ipcCallbackProxy = new IpcCallbackProxy(callback);
            runOnWorkThreadForIpc(new IIpcAction() { // from class: io.rong.imlib.ChannelClientImpl.101
                @Override // io.rong.imlib.IIpcAction
                public void onAction(IHandler iHandler) throws Exception {
                    iHandler.setNotificationQuietHours(startTime, spanMinutes, timeZone, level.getValue(), new IRongCoreCallback.DefaultOperationCallback(ipcCallbackProxy) { // from class: io.rong.imlib.ChannelClientImpl.101.1
                        @Override // io.rong.imlib.IRongCoreCallback.DefaultOperationCallback, io.rong.imlib.IOperationCallback
                        public void onComplete() {
                            super.onComplete();
                            if (ChannelClientImpl.this.pushNotifyLevelListener != null) {
                                ChannelClientImpl.this.pushNotifyLevelListener.OnNotifyQuietHour(level.getValue(), startTime, spanMinutes);
                            }
                        }
                    });
                }

                /* JADX WARN: Multi-variable type inference failed */
                @Override // io.rong.imlib.IIpcAction
                public void onIpcError(IRongCoreEnum.CoreErrorCode errorCode) {
                    RLog.e(ChannelClientImpl.TAG, "setNotificationQuietHours" + errorCode);
                    if (ipcCallbackProxy.callback != 0) {
                        ((IRongCoreCallback.OperationCallback) ipcCallbackProxy.callback).onFail(IRongCoreEnum.CoreErrorCode.IPC_DISCONNECT);
                        ipcCallbackProxy.callback = null;
                    }
                }
            });
        }
    }

    private boolean isSetNotifiQuietHourParaInvalid(String startTime, int spanMinutes, IRongCoreEnum.PushNotificationQuietHoursLevel level, IRongCoreCallback.OperationCallback callback) {
        if (spanMinutes <= 0 || spanMinutes >= 1440) {
            RLog.e(TAG, "The spanminutes parameters are abnormal。");
            if (callback != null) {
                callback.onFail(IRongCoreEnum.CoreErrorCode.INVALID_PARAMETER_SPAN_MINUTES);
            }
            return true;
        }
        if (TextUtils.isEmpty(startTime)) {
            RLog.e(TAG, "The starttime parameters are abnormal。");
            if (callback != null) {
                callback.onFail(IRongCoreEnum.CoreErrorCode.RC_INVALID_PARAMETER_TIME_STRING);
            }
            return true;
        }
        if (!Pattern.compile("^(([0-1][0-9])|2[0-3]):[0-5][0-9]:([0-5][0-9])$").matcher(startTime).find()) {
            RLog.e(TAG, "The startTime parameter is abnormal。");
            if (callback != null) {
                callback.onFail(IRongCoreEnum.CoreErrorCode.RC_INVALID_PARAMETER_TIME_STRING);
            }
            return true;
        }
        if (validPushLevel(level)) {
            return false;
        }
        if (callback != null) {
            RLog.e(TAG, "The level parameter is abnormal");
            callback.onFail(IRongCoreEnum.CoreErrorCode.RC_INVALID_PARAMETER_NOTIFICATION_LEVEL);
        }
        return true;
    }

    @Override // io.rong.imlib.ChannelClient
    @TrackPoint(tag = FwLog.DataBuriedTag.A_REMOVE_NOTIFICATION_QUIET_HOURS)
    public void removeNotificationQuietHours(final IRongCoreCallback.OperationCallback callback) {
        IRongCoreCallback.OperationCallback operationCallbackAdapter = DataBuriedHelper.adapter(callback, FwLog.DataBuriedTag.A_REMOVE_NOTIFICATION_QUIET_HOURS, "io.rong.imlib.ChannelClientImpl", "removeNotificationQuietHours", (Boolean) false, (Map<String, Object>) new HashMap(), (Boolean) true);
        if (LibParamsVerify.checkInvalid(LibParamsVerify.checkInit(), operationCallbackAdapter) || LibParamsVerify.checkInvalid(LibParamsVerify.checkConnection(), operationCallbackAdapter)) {
            return;
        }
        final IpcCallbackProxy ipcCallbackProxy = new IpcCallbackProxy(operationCallbackAdapter);
        runOnWorkThreadForIpc(new IIpcAction() { // from class: io.rong.imlib.ChannelClientImpl.102
            @Override // io.rong.imlib.IIpcAction
            public void onAction(IHandler iHandler) throws Exception {
                iHandler.removeNotificationQuietHours(new IRongCoreCallback.DefaultOperationCallback(ipcCallbackProxy) { // from class: io.rong.imlib.ChannelClientImpl.102.1
                    @Override // io.rong.imlib.IRongCoreCallback.DefaultOperationCallback, io.rong.imlib.IOperationCallback
                    public void onComplete() {
                        super.onComplete();
                        if (ChannelClientImpl.this.pushNotifyLevelListener != null) {
                            ChannelClientImpl.this.pushNotifyLevelListener.OnNotifyQuietHour(0, "", 0);
                        }
                    }
                });
            }

            /* JADX WARN: Multi-variable type inference failed */
            @Override // io.rong.imlib.IIpcAction
            public void onIpcError(IRongCoreEnum.CoreErrorCode errorCode) {
                RLog.e(ChannelClientImpl.TAG, "removeNotificationQuietHours" + errorCode);
                if (ipcCallbackProxy.callback != 0) {
                    ((IRongCoreCallback.OperationCallback) ipcCallbackProxy.callback).onFail(IRongCoreEnum.CoreErrorCode.IPC_DISCONNECT);
                    ipcCallbackProxy.callback = null;
                }
            }
        });
    }

    @Override // io.rong.imlib.ChannelClient
    @TrackPoint(tag = FwLog.DataBuriedTag.A_GET_NOTIFICATION_QUIET_HOURS_LEVEL)
    public void getNotificationQuietHoursLevel(final IRongCoreCallback.ResultCallback<NotificationQuietHoursSetting> callback) {
        IRongCoreCallback.ResultCallback resultCallbackAdapter = DataBuriedHelper.adapter((IRongCoreCallback.ResultCallback) callback, FwLog.DataBuriedTag.A_GET_NOTIFICATION_QUIET_HOURS_LEVEL, "io.rong.imlib.ChannelClientImpl", "getNotificationQuietHoursLevel", (Boolean) false, (Map<String, Object>) new HashMap(), (Boolean) false);
        if (LibParamsVerify.checkInvalid(LibParamsVerify.checkInit(), resultCallbackAdapter) || LibParamsVerify.checkInvalid(LibParamsVerify.checkConnection(), resultCallbackAdapter)) {
            return;
        }
        getNotificationQuietHoursLevel(null, new IpcCallbackProxy<>(resultCallbackAdapter));
    }

    @Override // io.rong.imlib.ChannelClient
    @TrackPoint(tag = FwLog.DataBuriedTag.A_GET_NOTIFICATION_QUIET_HOURS_LEVEL)
    public void getNotificationQuietHoursLevel(final IRongCoreCallback.GetNotificationQuietHoursCallbackEx callback) {
        getNotificationQuietHoursLevel(new IpcCallbackProxy<>(DataBuriedHelper.adapter(callback, FwLog.DataBuriedTag.A_GET_NOTIFICATION_QUIET_HOURS_LEVEL, "io.rong.imlib.ChannelClientImpl", "getNotificationQuietHoursLevel", (Boolean) false, (Map<String, Object>) new HashMap(), (Boolean) false)), null);
    }

    private void getNotificationQuietHoursLevel(final IpcCallbackProxy<IRongCoreCallback.GetNotificationQuietHoursCallbackEx> ipcOldCallback, final IpcCallbackProxy<IRongCoreCallback.ResultCallback<NotificationQuietHoursSetting>> ipcNewCallback) {
        runOnWorkThreadForIpc(new IIpcAction() { // from class: io.rong.imlib.ChannelClientImpl.103
            @Override // io.rong.imlib.IIpcAction
            public void onAction(IHandler iHandler) throws Exception {
                iHandler.getNotificationQuietHours(new IGetNotificationQuietHoursCallback.Stub() { // from class: io.rong.imlib.ChannelClientImpl.103.1
                    /* JADX WARN: Multi-variable type inference failed */
                    @Override // io.rong.imlib.IGetNotificationQuietHoursCallback
                    public void onSuccess(String startTime, int spanMin, String timeZone, int level) {
                        if (ipcOldCallback != null && ipcOldCallback.callback != 0) {
                            ((IRongCoreCallback.GetNotificationQuietHoursCallbackEx) ipcOldCallback.callback).onCallback(startTime, spanMin, IRongCoreEnum.PushNotificationQuietHoursLevel.setValue(level));
                            ipcOldCallback.callback = null;
                        }
                        if (ipcNewCallback == null || ipcNewCallback.callback == 0) {
                            return;
                        }
                        ((IRongCoreCallback.ResultCallback) ipcNewCallback.callback).onCallback(new NotificationQuietHoursSetting(startTime, spanMin, timeZone, IRongCoreEnum.PushNotificationQuietHoursLevel.setValue(level)));
                        ipcNewCallback.callback = null;
                    }

                    /* JADX WARN: Multi-variable type inference failed */
                    @Override // io.rong.imlib.IGetNotificationQuietHoursCallback
                    public void onError(int code) {
                        if (ipcOldCallback != null && ipcOldCallback.callback != 0) {
                            ((IRongCoreCallback.GetNotificationQuietHoursCallbackEx) ipcOldCallback.callback).onFail(IRongCoreEnum.CoreErrorCode.valueOf(code));
                            ipcOldCallback.callback = null;
                        }
                        if (ipcNewCallback == null || ipcNewCallback.callback == 0) {
                            return;
                        }
                        ((IRongCoreCallback.ResultCallback) ipcNewCallback.callback).onFail(IRongCoreEnum.CoreErrorCode.valueOf(code));
                        ipcNewCallback.callback = null;
                    }
                });
            }

            /* JADX WARN: Multi-variable type inference failed */
            @Override // io.rong.imlib.IIpcAction
            public void onIpcError(IRongCoreEnum.CoreErrorCode errorCode) {
                RLog.e(ChannelClientImpl.TAG, "getNotificationQuietHours" + errorCode);
                IpcCallbackProxy ipcCallbackProxy = ipcOldCallback;
                if (ipcCallbackProxy != null && ipcCallbackProxy.callback != 0) {
                    ((IRongCoreCallback.GetNotificationQuietHoursCallbackEx) ipcOldCallback.callback).onFail(IRongCoreEnum.CoreErrorCode.IPC_DISCONNECT);
                    ipcOldCallback.callback = null;
                }
                IpcCallbackProxy ipcCallbackProxy2 = ipcNewCallback;
                if (ipcCallbackProxy2 == null || ipcCallbackProxy2.callback == 0) {
                    return;
                }
                ((IRongCoreCallback.ResultCallback) ipcNewCallback.callback).onFail(IRongCoreEnum.CoreErrorCode.IPC_DISCONNECT);
                ipcNewCallback.callback = null;
            }
        });
    }

    @Override // io.rong.imlib.ChannelClient
    @TrackPoint(tag = FwLog.DataBuriedTag.A_SET_CONVERSATION_CHANNEL_NOTIFICATION_LEVEL)
    public void setConversationChannelNotificationLevel(final Conversation.ConversationType conversationType, final String targetId, final String channelId, final IRongCoreEnum.PushNotificationLevel level, final IRongCoreCallback.OperationCallback callback) {
        HashMap map = new HashMap();
        map.put("conversationType", conversationType);
        map.put("targetId", targetId);
        map.put("channelId", channelId);
        map.put(DBHelpTool.RecordEntry.COLUMN_NAME_LEVEL, level);
        IRongCoreCallback.OperationCallback operationCallbackAdapter = DataBuriedHelper.adapter(callback, FwLog.DataBuriedTag.A_SET_CONVERSATION_CHANNEL_NOTIFICATION_LEVEL, "io.rong.imlib.ChannelClientImpl", "setConversationChannelNotificationLevel", (Boolean) false, (Map<String, Object>) map, (Boolean) true);
        if (LibParamsVerify.checkInvalid(LibParamsVerify.checkInit(), operationCallbackAdapter) || isSetCovChannelNotifiParaInvalid(conversationType, targetId, channelId, level, operationCallbackAdapter) || LibParamsVerify.checkInvalid(LibParamsVerify.checkConnection(), operationCallbackAdapter)) {
            return;
        }
        final IpcCallbackProxy ipcCallbackProxy = new IpcCallbackProxy(operationCallbackAdapter);
        runOnWorkThreadForIpc(new IIpcAction() { // from class: io.rong.imlib.ChannelClientImpl.104
            @Override // io.rong.imlib.IIpcAction
            public void onAction(IHandler iHandler) throws Exception {
                iHandler.setConversationNotificationStatus(conversationType.getValue(), targetId, channelId, level.getValue(), new IRongCoreCallback.DefaultOperationCallback(ipcCallbackProxy) { // from class: io.rong.imlib.ChannelClientImpl.104.1
                    @Override // io.rong.imlib.IRongCoreCallback.DefaultOperationCallback, io.rong.imlib.IOperationCallback
                    public void onComplete() {
                        super.onComplete();
                        if (ChannelClientImpl.this.pushNotifyLevelListener != null) {
                            ChannelClientImpl.this.pushNotifyLevelListener.onNotifyLevelUpdate(conversationType.getValue() + ";;;" + targetId + l.b + channelId, level.getValue());
                        }
                    }
                });
            }

            /* JADX WARN: Multi-variable type inference failed */
            @Override // io.rong.imlib.IIpcAction
            public void onIpcError(IRongCoreEnum.CoreErrorCode errorCode) {
                RLog.e(ChannelClientImpl.TAG, "setConversationNotificationStatus" + errorCode);
                if (ipcCallbackProxy.callback != 0) {
                    ((IRongCoreCallback.OperationCallback) ipcCallbackProxy.callback).onFail(IRongCoreEnum.CoreErrorCode.IPC_DISCONNECT);
                    ipcCallbackProxy.callback = null;
                }
            }
        });
    }

    private boolean isSetCovChannelNotifiParaInvalid(Conversation.ConversationType conversationType, String targetId, String channelId, IRongCoreEnum.PushNotificationLevel level, IRongCoreCallback.OperationCallback callback) {
        if (LibParamsVerify.checkInvalid(LibParamsVerify.checkConversationIdentifier(conversationType, targetId, channelId), callback)) {
            return true;
        }
        if (Conversation.ConversationType.CHATROOM.equals(conversationType)) {
            if (callback != null) {
                callback.onFail(IRongCoreEnum.CoreErrorCode.RC_INVALID_PARAMETER_CONVERSATION_TYPE);
            }
            return true;
        }
        if (validLevel(level)) {
            return false;
        }
        if (callback != null) {
            callback.onFail(IRongCoreEnum.CoreErrorCode.RC_INVALID_PARAMETER_NOTIFICATION_LEVEL);
        }
        return true;
    }

    @Override // io.rong.imlib.ChannelClient
    @TrackPoint(tag = FwLog.DataBuriedTag.A_SET_CONVERSATIONS_NOTIFICATION_LEVEL)
    public void setConversationsNotificationLevel(List<ConversationIdentifier> conversationIdentifiers, final IRongCoreEnum.PushNotificationLevel level, IRongCoreCallback.OperationCallback callback) {
        HashMap map = new HashMap();
        map.put("conversationIdentifiers", conversationIdentifiers);
        map.put(DBHelpTool.RecordEntry.COLUMN_NAME_LEVEL, level);
        final IRongCoreCallback.OperationCallback operationCallbackAdapter = DataBuriedHelper.adapter(callback, FwLog.DataBuriedTag.A_SET_CONVERSATIONS_NOTIFICATION_LEVEL, "io.rong.imlib.ChannelClientImpl", "setConversationsNotificationLevel", (Boolean) false, (Map<String, Object>) map, (Boolean) true);
        if (LibParamsVerify.checkInvalid(LibParamsVerify.checkInit(), operationCallbackAdapter) || LibParamsVerify.checkInvalid(LibParamsVerify.checkConversationIdentifiersByBatch(conversationIdentifiers, 20), operationCallbackAdapter)) {
            return;
        }
        if (level == null) {
            RLog.e(TAG, "setConversationsNotificationLevel: PushNotificationLevel invalid!");
            if (operationCallbackAdapter != null) {
                operationCallbackAdapter.onFail(IRongCoreEnum.CoreErrorCode.RC_INVALID_PARAMETER_NOTIFICATION_LEVEL);
                return;
            }
            return;
        }
        if (LibParamsVerify.checkInvalid(LibParamsVerify.checkConnection(), operationCallbackAdapter)) {
            return;
        }
        final IpcCallbackProxy ipcCallbackProxy = new IpcCallbackProxy(operationCallbackAdapter);
        final ArrayList arrayList = new ArrayList(conversationIdentifiers);
        runOnWorkThreadForIpc(new IIpcAction() { // from class: io.rong.imlib.ChannelClientImpl.105
            @Override // io.rong.imlib.IIpcAction
            public void onAction(IHandler iHandler) throws Exception {
                iHandler.setConversationsNotificationLevel(arrayList, level.getValue(), new IRongCoreCallback.DefaultOperationCallback(ipcCallbackProxy) { // from class: io.rong.imlib.ChannelClientImpl.105.1
                    @Override // io.rong.imlib.IRongCoreCallback.DefaultOperationCallback, io.rong.imlib.IOperationCallback
                    public void onComplete() {
                        super.onComplete();
                        if (ChannelClientImpl.this.pushNotifyLevelListener != null) {
                            for (ConversationIdentifier conversationIdentifier : arrayList) {
                                ChannelClientImpl.this.pushNotifyLevelListener.onNotifyLevelUpdate(conversationIdentifier.getTypeValue() + ";;;" + conversationIdentifier.getTargetId() + l.b + conversationIdentifier.getChannelId(), level.getValue());
                            }
                        }
                    }
                });
            }

            @Override // io.rong.imlib.IIpcAction
            public void onIpcError(IRongCoreEnum.CoreErrorCode errorCode) {
                RLog.e(ChannelClientImpl.TAG, "setConversationsNotificationLevel" + errorCode);
                IRongCoreCallback.OperationCallback operationCallback = operationCallbackAdapter;
                if (operationCallback != null) {
                    operationCallback.onFail(IRongCoreEnum.CoreErrorCode.IPC_DISCONNECT);
                }
            }
        });
    }

    @Override // io.rong.imlib.ChannelClient
    @TrackPoint(tag = FwLog.DataBuriedTag.A_GET_CONVERSATION_CHANNEL_NOTIFICATION_LEVEL)
    public void getConversationChannelNotificationLevel(final Conversation.ConversationType conversationType, final String targetId, final String channelId, final IRongCoreCallback.ResultCallback<IRongCoreEnum.PushNotificationLevel> callback) {
        HashMap map = new HashMap();
        map.put("conversationType", conversationType);
        map.put("targetId", targetId);
        map.put("channelId", channelId);
        IRongCoreCallback.ResultCallback resultCallbackAdapter = DataBuriedHelper.adapter((IRongCoreCallback.ResultCallback) callback, FwLog.DataBuriedTag.A_GET_CONVERSATION_CHANNEL_NOTIFICATION_LEVEL, "io.rong.imlib.ChannelClientImpl", "getConversationChannelNotificationLevel", (Boolean) false, (Map<String, Object>) map, (Boolean) false);
        if (LibParamsVerify.checkInvalid(LibParamsVerify.checkInit(), resultCallbackAdapter) || LibParamsVerify.checkInvalid(LibParamsVerify.checkConversationIdentifier(conversationType, targetId, channelId), resultCallbackAdapter)) {
            return;
        }
        if (!Conversation.ConversationType.CHATROOM.equals(conversationType)) {
            final IpcCallbackProxy ipcCallbackProxy = new IpcCallbackProxy(resultCallbackAdapter);
            runOnWorkThreadOnly(new Runnable() { // from class: io.rong.imlib.ChannelClientImpl.106
                @Override // java.lang.Runnable
                public void run() {
                    ChannelClientImpl.this.getConversationChannelNotificationLevelExecuteRun(ipcCallbackProxy, conversationType, targetId, channelId);
                }
            });
        } else if (resultCallbackAdapter != null) {
            resultCallbackAdapter.onFail(IRongCoreEnum.CoreErrorCode.RC_INVALID_PARAMETER_CONVERSATION_TYPE);
        }
    }

    /* JADX INFO: Access modifiers changed from: private */
    public void getConversationChannelNotificationLevelExecuteRun(final IpcCallbackProxy<IRongCoreCallback.ResultCallback<IRongCoreEnum.PushNotificationLevel>> ipcCallbackProxy, final Conversation.ConversationType conversationType, final String targetId, final String channelId) {
        runOnCurrentThreadForIpc(new IIpcAction() { // from class: io.rong.imlib.ChannelClientImpl.107
            @Override // io.rong.imlib.IIpcAction
            public void onAction(IHandler iHandler) throws Exception {
                iHandler.getConversationChannelNotificationLevel(conversationType.getValue(), targetId, channelId, new ILongCallback.Stub() { // from class: io.rong.imlib.ChannelClientImpl.107.1
                    /* JADX WARN: Multi-variable type inference failed */
                    @Override // io.rong.imlib.ILongCallback
                    public void onComplete(final long result) {
                        if (ipcCallbackProxy.callback != 0) {
                            ((IRongCoreCallback.ResultCallback) ipcCallbackProxy.callback).onCallback(IRongCoreEnum.PushNotificationLevel.setValue((int) result));
                            ipcCallbackProxy.callback = null;
                        }
                    }

                    /* JADX WARN: Multi-variable type inference failed */
                    @Override // io.rong.imlib.ILongCallback
                    public void onFailure(final int errorCode) {
                        if (ipcCallbackProxy.callback != 0) {
                            ((IRongCoreCallback.ResultCallback) ipcCallbackProxy.callback).onFail(IRongCoreEnum.CoreErrorCode.valueOf(errorCode));
                            ipcCallbackProxy.callback = null;
                        }
                    }
                });
            }

            /* JADX WARN: Multi-variable type inference failed */
            @Override // io.rong.imlib.IIpcAction
            public void onIpcError(IRongCoreEnum.CoreErrorCode errorCode) {
                RLog.e(ChannelClientImpl.TAG, "getConversationNotificationStatus" + errorCode);
                if (ipcCallbackProxy.callback != 0) {
                    ((IRongCoreCallback.ResultCallback) ipcCallbackProxy.callback).onFail(IRongCoreEnum.CoreErrorCode.IPC_DISCONNECT);
                    ipcCallbackProxy.callback = null;
                }
            }
        });
    }

    @Override // io.rong.imlib.ChannelClient
    @TrackPoint(tag = FwLog.DataBuriedTag.A_SET_CONVERSATION_NOTIFICATION_LEVEL)
    public void setConversationNotificationLevel(final Conversation.ConversationType conversationType, final String targetId, final IRongCoreEnum.PushNotificationLevel level, final IRongCoreCallback.OperationCallback callback) {
        HashMap map = new HashMap();
        map.put("conversationType", conversationType);
        map.put("targetId", targetId);
        map.put(DBHelpTool.RecordEntry.COLUMN_NAME_LEVEL, level);
        IRongCoreCallback.OperationCallback operationCallbackAdapter = DataBuriedHelper.adapter(callback, FwLog.DataBuriedTag.A_SET_CONVERSATION_NOTIFICATION_LEVEL, "io.rong.imlib.ChannelClientImpl", "setConversationNotificationLevel", (Boolean) false, (Map<String, Object>) map, (Boolean) true);
        if (LibParamsVerify.checkInvalid(LibParamsVerify.checkConnection(), operationCallbackAdapter) || isSetConversationNotificationLevelParaInvalid(conversationType, targetId, level, operationCallbackAdapter)) {
            return;
        }
        final IpcCallbackProxy ipcCallbackProxy = new IpcCallbackProxy(operationCallbackAdapter);
        runOnWorkThreadForIpc(new IIpcAction() { // from class: io.rong.imlib.ChannelClientImpl.108
            @Override // io.rong.imlib.IIpcAction
            public void onAction(IHandler iHandler) throws Exception {
                iHandler.setConversationNotificationLevel(conversationType.getValue(), targetId, level.getValue(), new IRongCoreCallback.DefaultOperationCallback(ipcCallbackProxy) { // from class: io.rong.imlib.ChannelClientImpl.108.1
                    @Override // io.rong.imlib.IRongCoreCallback.DefaultOperationCallback, io.rong.imlib.IOperationCallback
                    public void onComplete() {
                        super.onComplete();
                        if (ChannelClientImpl.this.pushNotifyLevelListener != null) {
                            ChannelClientImpl.this.pushNotifyLevelListener.onNotifyLevelUpdate(conversationType.getValue() + ";;;" + targetId + l.b, level.getValue());
                        }
                    }
                });
            }

            /* JADX WARN: Multi-variable type inference failed */
            @Override // io.rong.imlib.IIpcAction
            public void onIpcError(IRongCoreEnum.CoreErrorCode errorCode) {
                RLog.e(ChannelClientImpl.TAG, "setConversationNotificationLevel" + errorCode);
                if (ipcCallbackProxy.callback != 0) {
                    ((IRongCoreCallback.OperationCallback) ipcCallbackProxy.callback).onFail(IRongCoreEnum.CoreErrorCode.IPC_DISCONNECT);
                    ipcCallbackProxy.callback = null;
                }
            }
        });
    }

    private boolean isSetConversationNotificationLevelParaInvalid(Conversation.ConversationType conversationType, String targetId, IRongCoreEnum.PushNotificationLevel level, IRongCoreCallback.OperationCallback callback) {
        if (LibParamsVerify.checkInvalid(LibParamsVerify.checkTargetId(targetId), callback) || LibParamsVerify.checkInvalid(LibParamsVerify.checkNotChatRoom(conversationType), callback)) {
            return true;
        }
        if (validLevel(level)) {
            return false;
        }
        if (callback != null) {
            callback.onFail(IRongCoreEnum.CoreErrorCode.RC_INVALID_PARAMETER_NOTIFICATION_LEVEL);
        }
        return true;
    }

    @Override // io.rong.imlib.ChannelClient
    @TrackPoint(tag = FwLog.DataBuriedTag.A_GET_CONVERSATION_NOTIFICATION_LEVEL)
    public void getConversationNotificationLevel(final Conversation.ConversationType conversationType, final String targetId, final IRongCoreCallback.ResultCallback<IRongCoreEnum.PushNotificationLevel> callback) {
        HashMap map = new HashMap();
        map.put("conversationType", conversationType);
        map.put("targetId", targetId);
        IRongCoreCallback.ResultCallback resultCallbackAdapter = DataBuriedHelper.adapter((IRongCoreCallback.ResultCallback) callback, FwLog.DataBuriedTag.A_GET_CONVERSATION_NOTIFICATION_LEVEL, "io.rong.imlib.ChannelClientImpl", "getConversationNotificationLevel", (Boolean) false, (Map<String, Object>) map, (Boolean) false);
        if (LibParamsVerify.checkInvalid(LibParamsVerify.checkInit(), resultCallbackAdapter) || LibParamsVerify.checkInvalid(LibParamsVerify.checkTargetId(targetId), resultCallbackAdapter) || LibParamsVerify.checkInvalid(LibParamsVerify.checkNotChatRoom(conversationType), resultCallbackAdapter)) {
            return;
        }
        final IpcCallbackProxy ipcCallbackProxy = new IpcCallbackProxy(resultCallbackAdapter);
        runOnWorkThreadOnly(new Runnable() { // from class: io.rong.imlib.ChannelClientImpl.109
            @Override // java.lang.Runnable
            public void run() {
                ChannelClientImpl.this.getConversationNotificationLevelExecuteRun(ipcCallbackProxy, conversationType, targetId);
            }
        });
    }

    /* JADX INFO: Access modifiers changed from: private */
    public void getConversationNotificationLevelExecuteRun(final IpcCallbackProxy<IRongCoreCallback.ResultCallback<IRongCoreEnum.PushNotificationLevel>> ipcCallbackProxy, final Conversation.ConversationType conversationType, final String targetId) {
        runOnCurrentThreadForIpc(new IIpcAction() { // from class: io.rong.imlib.ChannelClientImpl.110
            @Override // io.rong.imlib.IIpcAction
            public void onAction(IHandler iHandler) throws Exception {
                iHandler.getConversationNotificationLevel(conversationType.getValue(), targetId, new ILongCallback.Stub() { // from class: io.rong.imlib.ChannelClientImpl.110.1
                    /* JADX WARN: Multi-variable type inference failed */
                    @Override // io.rong.imlib.ILongCallback
                    public void onComplete(final long result) {
                        if (ipcCallbackProxy.callback != 0) {
                            ((IRongCoreCallback.ResultCallback) ipcCallbackProxy.callback).onCallback(IRongCoreEnum.PushNotificationLevel.setValue((int) result));
                            ipcCallbackProxy.callback = null;
                        }
                    }

                    /* JADX WARN: Multi-variable type inference failed */
                    @Override // io.rong.imlib.ILongCallback
                    public void onFailure(final int errorCode) {
                        if (ipcCallbackProxy.callback != 0) {
                            ((IRongCoreCallback.ResultCallback) ipcCallbackProxy.callback).onFail(IRongCoreEnum.CoreErrorCode.valueOf(errorCode));
                            ipcCallbackProxy.callback = null;
                        }
                    }
                });
            }

            /* JADX WARN: Multi-variable type inference failed */
            @Override // io.rong.imlib.IIpcAction
            public void onIpcError(IRongCoreEnum.CoreErrorCode errorCode) {
                RLog.e(ChannelClientImpl.TAG, "getConversationNotificationLevel" + errorCode);
                if (ipcCallbackProxy.callback != 0) {
                    ((IRongCoreCallback.ResultCallback) ipcCallbackProxy.callback).onFail(IRongCoreEnum.CoreErrorCode.IPC_DISCONNECT);
                    ipcCallbackProxy.callback = null;
                }
            }
        });
    }

    @Override // io.rong.imlib.ChannelClient
    @TrackPoint(tag = FwLog.DataBuriedTag.A_SET_CONVERSATION_TYPE_NOTIFICATION_LEVEL)
    public void setConversationTypeNotificationLevel(final Conversation.ConversationType conversationType, final IRongCoreEnum.PushNotificationLevel level, final IRongCoreCallback.OperationCallback callback) {
        HashMap map = new HashMap();
        map.put("conversationType", conversationType);
        map.put(DBHelpTool.RecordEntry.COLUMN_NAME_LEVEL, level);
        IRongCoreCallback.OperationCallback operationCallbackAdapter = DataBuriedHelper.adapter(callback, FwLog.DataBuriedTag.A_SET_CONVERSATION_TYPE_NOTIFICATION_LEVEL, "io.rong.imlib.ChannelClientImpl", "setConversationTypeNotificationLevel", (Boolean) false, (Map<String, Object>) map, (Boolean) true);
        if (LibParamsVerify.checkInvalid(LibParamsVerify.checkInit(), operationCallbackAdapter) || isSetConversationTypeNotificationLevelParaInvalid(conversationType, level, operationCallbackAdapter) || LibParamsVerify.checkInvalid(LibParamsVerify.checkConnection(), operationCallbackAdapter)) {
            return;
        }
        final IpcCallbackProxy ipcCallbackProxy = new IpcCallbackProxy(operationCallbackAdapter);
        runOnWorkThreadForIpc(new IIpcAction() { // from class: io.rong.imlib.ChannelClientImpl.111
            @Override // io.rong.imlib.IIpcAction
            public void onAction(IHandler iHandler) throws Exception {
                iHandler.setConversationTypeNotificationLevel(conversationType.getValue(), level.getValue(), new IRongCoreCallback.DefaultOperationCallback(ipcCallbackProxy) { // from class: io.rong.imlib.ChannelClientImpl.111.1
                    @Override // io.rong.imlib.IRongCoreCallback.DefaultOperationCallback, io.rong.imlib.IOperationCallback
                    public void onComplete() {
                        super.onComplete();
                        if (ChannelClientImpl.this.pushNotifyLevelListener != null) {
                            ChannelClientImpl.this.pushNotifyLevelListener.onNotifyLevelUpdate(conversationType.getValue() + ";;;;", level.getValue());
                        }
                    }
                });
            }

            /* JADX WARN: Multi-variable type inference failed */
            @Override // io.rong.imlib.IIpcAction
            public void onIpcError(IRongCoreEnum.CoreErrorCode errorCode) {
                RLog.e(ChannelClientImpl.TAG, "setConversationTypeNotificationLevel" + errorCode);
                if (ipcCallbackProxy.callback != 0) {
                    ((IRongCoreCallback.OperationCallback) ipcCallbackProxy.callback).onFail(IRongCoreEnum.CoreErrorCode.IPC_DISCONNECT);
                    ipcCallbackProxy.callback = null;
                }
            }
        });
    }

    private boolean isSetConversationTypeNotificationLevelParaInvalid(Conversation.ConversationType conversationType, IRongCoreEnum.PushNotificationLevel level, IRongCoreCallback.OperationCallback callback) {
        if (!validLevel(level)) {
            if (callback != null) {
                callback.onFail(IRongCoreEnum.CoreErrorCode.RC_INVALID_PARAMETER_NOTIFICATION_LEVEL);
            }
            return true;
        }
        if (!isConversationTypeInvalid(conversationType) && (conversationType.equals(Conversation.ConversationType.PRIVATE) || conversationType.equals(Conversation.ConversationType.GROUP) || conversationType.equals(Conversation.ConversationType.ULTRA_GROUP) || conversationType.equals(Conversation.ConversationType.SYSTEM))) {
            return false;
        }
        RLog.e(TAG, "Not support ChatRoom ConversationType!");
        if (callback != null) {
            callback.onFail(IRongCoreEnum.CoreErrorCode.RC_INVALID_PARAMETER_CONVERSATION_TYPE);
        }
        return true;
    }

    @Override // io.rong.imlib.ChannelClient
    @TrackPoint(tag = FwLog.DataBuriedTag.A_GET_CONVERSATION_TYPE_NOTIFICATION_LEVEL)
    public void getConversationTypeNotificationLevel(final Conversation.ConversationType conversationType, final IRongCoreCallback.ResultCallback<IRongCoreEnum.PushNotificationLevel> callback) {
        HashMap map = new HashMap();
        map.put("conversationType", conversationType);
        IRongCoreCallback.ResultCallback resultCallbackAdapter = DataBuriedHelper.adapter((IRongCoreCallback.ResultCallback) callback, FwLog.DataBuriedTag.A_GET_CONVERSATION_TYPE_NOTIFICATION_LEVEL, "io.rong.imlib.ChannelClientImpl", "getConversationTypeNotificationLevel", (Boolean) false, (Map<String, Object>) map, (Boolean) false);
        if (resultCallbackAdapter == null) {
            RLog.i(TAG, "getConversationTypeNotificationLevel callback is null");
            return;
        }
        if (LibParamsVerify.checkInvalid(LibParamsVerify.checkInit(), resultCallbackAdapter) || LibParamsVerify.checkInvalid(LibParamsVerify.checkConversationType(conversationType), resultCallbackAdapter)) {
            return;
        }
        if (isConversationTypeInvalid(conversationType) || conversationType.equals(Conversation.ConversationType.CHATROOM)) {
            resultCallbackAdapter.onFail(IRongCoreEnum.CoreErrorCode.RC_INVALID_PARAMETER_CONVERSATION_TYPE);
        } else {
            final IpcCallbackProxy ipcCallbackProxy = new IpcCallbackProxy(resultCallbackAdapter);
            runOnWorkThreadOnly(new Runnable() { // from class: io.rong.imlib.ChannelClientImpl.112
                @Override // java.lang.Runnable
                public void run() {
                    ChannelClientImpl.this.getConversationTypeNotificationLevelExceuteRun(ipcCallbackProxy, conversationType);
                }
            });
        }
    }

    /* JADX INFO: Access modifiers changed from: private */
    public void getConversationTypeNotificationLevelExceuteRun(final IpcCallbackProxy<IRongCoreCallback.ResultCallback<IRongCoreEnum.PushNotificationLevel>> ipcCallbackProxy, final Conversation.ConversationType conversationType) {
        runOnCurrentThreadForIpc(new IIpcAction() { // from class: io.rong.imlib.ChannelClientImpl.113
            @Override // io.rong.imlib.IIpcAction
            public void onAction(IHandler iHandler) throws Exception {
                iHandler.getConversationTypeNotificationLevel(conversationType.getValue(), new ILongCallback.Stub() { // from class: io.rong.imlib.ChannelClientImpl.113.1
                    /* JADX WARN: Multi-variable type inference failed */
                    @Override // io.rong.imlib.ILongCallback
                    public void onComplete(final long result) {
                        if (ipcCallbackProxy.callback != 0) {
                            ((IRongCoreCallback.ResultCallback) ipcCallbackProxy.callback).onCallback(IRongCoreEnum.PushNotificationLevel.setValue((int) result));
                            ipcCallbackProxy.callback = null;
                        }
                    }

                    /* JADX WARN: Multi-variable type inference failed */
                    @Override // io.rong.imlib.ILongCallback
                    public void onFailure(final int errorCode) {
                        if (ipcCallbackProxy.callback != 0) {
                            ((IRongCoreCallback.ResultCallback) ipcCallbackProxy.callback).onFail(IRongCoreEnum.CoreErrorCode.valueOf(errorCode));
                            ipcCallbackProxy.callback = null;
                        }
                    }
                });
            }

            /* JADX WARN: Multi-variable type inference failed */
            @Override // io.rong.imlib.IIpcAction
            public void onIpcError(IRongCoreEnum.CoreErrorCode errorCode) {
                RLog.e(ChannelClientImpl.TAG, "getConversationNotificationLevel" + errorCode);
                if (ipcCallbackProxy.callback != 0) {
                    ((IRongCoreCallback.ResultCallback) ipcCallbackProxy.callback).onFail(IRongCoreEnum.CoreErrorCode.IPC_DISCONNECT);
                    ipcCallbackProxy.callback = null;
                }
            }
        });
    }

    @Override // io.rong.imlib.ChannelClient
    @TrackPoint(tag = FwLog.DataBuriedTag.A_GET_ULTRA_GROUP_CONVERSATION_DEFAULT_NOTIFICATION_LEVEL)
    public void getUltraGroupConversationDefaultNotificationLevel(final String targetId, final IRongCoreCallback.ResultCallback<IRongCoreEnum.PushNotificationLevel> callback) {
        HashMap map = new HashMap();
        map.put("targetId", targetId);
        IRongCoreCallback.ResultCallback resultCallbackAdapter = DataBuriedHelper.adapter((IRongCoreCallback.ResultCallback) callback, FwLog.DataBuriedTag.A_GET_ULTRA_GROUP_CONVERSATION_DEFAULT_NOTIFICATION_LEVEL, "io.rong.imlib.ChannelClientImpl", "getUltraGroupConversationDefaultNotificationLevel", (Boolean) false, (Map<String, Object>) map, (Boolean) false);
        if (resultCallbackAdapter == null) {
            RLog.i(TAG, "getUltraGroupConversationDefaultNotificationLevel callback is null");
        } else {
            if (LibParamsVerify.checkInvalid(LibParamsVerify.checkInit(), resultCallbackAdapter) || LibParamsVerify.checkInvalid(LibParamsVerify.checkTargetId(targetId), resultCallbackAdapter) || LibParamsVerify.checkInvalid(LibParamsVerify.checkConnection(), resultCallbackAdapter)) {
                return;
            }
            final IpcCallbackProxy ipcCallbackProxy = new IpcCallbackProxy(resultCallbackAdapter);
            runOnWorkThreadOnly(new Runnable() { // from class: io.rong.imlib.ChannelClientImpl.114
                @Override // java.lang.Runnable
                public void run() {
                    ChannelClientImpl.this.getUltraGroupConversationDefaultNotificationLevelRun(ipcCallbackProxy, targetId);
                }
            });
        }
    }

    /* JADX INFO: Access modifiers changed from: private */
    public void getUltraGroupConversationDefaultNotificationLevelRun(final IpcCallbackProxy<IRongCoreCallback.ResultCallback<IRongCoreEnum.PushNotificationLevel>> ipcCallbackProxy, final String targetId) {
        runOnCurrentThreadForIpc(new IIpcAction() { // from class: io.rong.imlib.ChannelClientImpl.115
            @Override // io.rong.imlib.IIpcAction
            public void onAction(IHandler iHandler) throws Exception {
                iHandler.getUltraGroupConversationDefaultNotificationLevel(targetId, new ILongCallback.Stub() { // from class: io.rong.imlib.ChannelClientImpl.115.1
                    /* JADX WARN: Multi-variable type inference failed */
                    @Override // io.rong.imlib.ILongCallback
                    public void onComplete(final long result) {
                        if (ipcCallbackProxy.callback != 0) {
                            ((IRongCoreCallback.ResultCallback) ipcCallbackProxy.callback).onCallback(IRongCoreEnum.PushNotificationLevel.setValue((int) result));
                            ipcCallbackProxy.callback = null;
                        }
                    }

                    /* JADX WARN: Multi-variable type inference failed */
                    @Override // io.rong.imlib.ILongCallback
                    public void onFailure(final int errorCode) {
                        if (ipcCallbackProxy.callback != 0) {
                            ((IRongCoreCallback.ResultCallback) ipcCallbackProxy.callback).onFail(IRongCoreEnum.CoreErrorCode.valueOf(errorCode));
                            ipcCallbackProxy.callback = null;
                        }
                    }
                });
            }

            /* JADX WARN: Multi-variable type inference failed */
            @Override // io.rong.imlib.IIpcAction
            public void onIpcError(IRongCoreEnum.CoreErrorCode errorCode) {
                RLog.e(ChannelClientImpl.TAG, "getUltraGroupConversationDefaultNotificationLevel" + errorCode);
                if (ipcCallbackProxy.callback != 0) {
                    ((IRongCoreCallback.ResultCallback) ipcCallbackProxy.callback).onFail(IRongCoreEnum.CoreErrorCode.IPC_DISCONNECT);
                    ipcCallbackProxy.callback = null;
                }
            }
        });
    }

    @Override // io.rong.imlib.ChannelClient
    @TrackPoint(tag = FwLog.DataBuriedTag.A_GET_UG_CONVERSATION_CHANNEL_DEFAULT_NOTIFICATION_LEVEL)
    public void getUltraGroupConversationChannelDefaultNotificationLevel(final String targetId, final String channelId, final IRongCoreCallback.ResultCallback<IRongCoreEnum.PushNotificationLevel> callback) {
        HashMap map = new HashMap();
        map.put("targetId", targetId);
        map.put("channelId", channelId);
        IRongCoreCallback.ResultCallback resultCallbackAdapter = DataBuriedHelper.adapter((IRongCoreCallback.ResultCallback) callback, FwLog.DataBuriedTag.A_GET_UG_CONVERSATION_CHANNEL_DEFAULT_NOTIFICATION_LEVEL, "io.rong.imlib.ChannelClientImpl", "getUltraGroupConversationChannelDefaultNotificationLevel", (Boolean) false, (Map<String, Object>) map, (Boolean) false);
        if (resultCallbackAdapter == null) {
            RLog.i(TAG, "getUltraGroupConversationChannelDefaultNotificationLevel callback is null");
        } else {
            if (LibParamsVerify.checkInvalid(LibParamsVerify.checkInit(), resultCallbackAdapter) || LibParamsVerify.checkInvalid(LibParamsVerify.checkTargetChannelId(targetId, channelId), resultCallbackAdapter) || LibParamsVerify.checkInvalid(LibParamsVerify.checkConnection(), resultCallbackAdapter)) {
                return;
            }
            final IpcCallbackProxy ipcCallbackProxy = new IpcCallbackProxy(resultCallbackAdapter);
            runOnWorkThreadOnly(new Runnable() { // from class: io.rong.imlib.ChannelClientImpl.116
                @Override // java.lang.Runnable
                public void run() {
                    ChannelClientImpl.this.executeRun(ipcCallbackProxy, targetId, channelId);
                }
            });
        }
    }

    /* JADX INFO: Access modifiers changed from: private */
    public void executeRun(final IpcCallbackProxy<IRongCoreCallback.ResultCallback<IRongCoreEnum.PushNotificationLevel>> ipcCallbackProxy, final String targetId, final String channelId) {
        runOnCurrentThreadForIpc(new IIpcAction() { // from class: io.rong.imlib.ChannelClientImpl.117
            @Override // io.rong.imlib.IIpcAction
            public void onAction(IHandler iHandler) throws Exception {
                iHandler.getUltraGroupConversationChannelDefaultNotificationLevel(targetId, channelId, new ILongCallback.Stub() { // from class: io.rong.imlib.ChannelClientImpl.117.1
                    /* JADX WARN: Multi-variable type inference failed */
                    @Override // io.rong.imlib.ILongCallback
                    public void onComplete(final long result) {
                        if (ipcCallbackProxy.callback != 0) {
                            ((IRongCoreCallback.ResultCallback) ipcCallbackProxy.callback).onCallback(IRongCoreEnum.PushNotificationLevel.setValue((int) result));
                            ipcCallbackProxy.callback = null;
                        }
                    }

                    /* JADX WARN: Multi-variable type inference failed */
                    @Override // io.rong.imlib.ILongCallback
                    public void onFailure(final int errorCode) {
                        if (ipcCallbackProxy.callback != 0) {
                            ((IRongCoreCallback.ResultCallback) ipcCallbackProxy.callback).onFail(IRongCoreEnum.CoreErrorCode.valueOf(errorCode));
                            ipcCallbackProxy.callback = null;
                        }
                    }
                });
            }

            /* JADX WARN: Multi-variable type inference failed */
            @Override // io.rong.imlib.IIpcAction
            public void onIpcError(IRongCoreEnum.CoreErrorCode errorCode) {
                RLog.e(ChannelClientImpl.TAG, "getUltraGroupConversationDefaultNotificationLevel" + errorCode);
                if (ipcCallbackProxy.callback != 0) {
                    ((IRongCoreCallback.ResultCallback) ipcCallbackProxy.callback).onFail(IRongCoreEnum.CoreErrorCode.IPC_DISCONNECT);
                    ipcCallbackProxy.callback = null;
                }
            }
        });
    }

    @Override // io.rong.imlib.ChannelClient
    @TrackPoint(tag = FwLog.DataBuriedTag.A_SET_UG_CONVERSATION_DEFAULT_NOTIFICATION_LEVEL)
    public void setUltraGroupConversationDefaultNotificationLevel(final String targetId, final IRongCoreEnum.PushNotificationLevel level, final IRongCoreCallback.OperationCallback callback) {
        HashMap map = new HashMap();
        map.put("targetId", targetId);
        map.put(DBHelpTool.RecordEntry.COLUMN_NAME_LEVEL, level);
        IRongCoreCallback.OperationCallback operationCallbackAdapter = DataBuriedHelper.adapter(callback, FwLog.DataBuriedTag.A_SET_UG_CONVERSATION_DEFAULT_NOTIFICATION_LEVEL, "io.rong.imlib.ChannelClientImpl", "setUltraGroupConversationDefaultNotificationLevel", (Boolean) false, (Map<String, Object>) map, (Boolean) true);
        if (LibParamsVerify.checkInvalid(LibParamsVerify.checkInit(), operationCallbackAdapter) || setUltraGpCovDefNotifyLevParaInvalid(targetId, level, operationCallbackAdapter) || LibParamsVerify.checkInvalid(LibParamsVerify.checkConnection(), operationCallbackAdapter)) {
            return;
        }
        final IpcCallbackProxy ipcCallbackProxy = new IpcCallbackProxy(operationCallbackAdapter);
        runOnWorkThreadForIpc(new IIpcAction() { // from class: io.rong.imlib.ChannelClientImpl.118
            @Override // io.rong.imlib.IIpcAction
            public void onAction(IHandler iHandler) throws Exception {
                iHandler.setUltraGroupConversationDefaultNotificationLevel(targetId, level.getValue(), new IRongCoreCallback.DefaultOperationCallback((IpcCallbackProxy<IRongCoreCallback.OperationCallback>) ipcCallbackProxy));
            }

            /* JADX WARN: Multi-variable type inference failed */
            @Override // io.rong.imlib.IIpcAction
            public void onIpcError(IRongCoreEnum.CoreErrorCode errorCode) {
                RLog.e(ChannelClientImpl.TAG, "setUltraGroupConversationDefaultNotificationLevel" + errorCode);
                if (ipcCallbackProxy.callback != 0) {
                    ((IRongCoreCallback.OperationCallback) ipcCallbackProxy.callback).onFail(IRongCoreEnum.CoreErrorCode.IPC_DISCONNECT);
                    ipcCallbackProxy.callback = null;
                }
            }
        });
    }

    private boolean setUltraGpCovDefNotifyLevParaInvalid(String targetId, IRongCoreEnum.PushNotificationLevel level, IRongCoreCallback.OperationCallback callback) {
        if (LibParamsVerify.checkInvalid(LibParamsVerify.checkTargetId(targetId), callback)) {
            return true;
        }
        if (validLevel(level)) {
            return false;
        }
        if (callback != null) {
            callback.onFail(IRongCoreEnum.CoreErrorCode.RC_INVALID_PARAMETER_NOTIFICATION_LEVEL);
        }
        return true;
    }

    @Override // io.rong.imlib.ChannelClient
    @TrackPoint(tag = FwLog.DataBuriedTag.A_SET_UG_CONVERSATION_CHANNEL_DEFAULT_NOTIFICATION_LEVEL)
    public void setUltraGroupConversationChannelDefaultNotificationLevel(final String targetId, final String channelId, final IRongCoreEnum.PushNotificationLevel level, final IRongCoreCallback.OperationCallback callback) {
        HashMap map = new HashMap();
        map.put("targetId", targetId);
        map.put("channelId", channelId);
        map.put(DBHelpTool.RecordEntry.COLUMN_NAME_LEVEL, level);
        IRongCoreCallback.OperationCallback operationCallbackAdapter = DataBuriedHelper.adapter(callback, FwLog.DataBuriedTag.A_SET_UG_CONVERSATION_CHANNEL_DEFAULT_NOTIFICATION_LEVEL, "io.rong.imlib.ChannelClientImpl", "setUltraGroupConversationChannelDefaultNotificationLevel", (Boolean) false, (Map<String, Object>) map, (Boolean) true);
        if (LibParamsVerify.checkInvalid(LibParamsVerify.checkInit(), operationCallbackAdapter) || setUltraGpCovChannelDefNotifyLevParaInvalid(targetId, channelId, level, operationCallbackAdapter) || LibParamsVerify.checkInvalid(LibParamsVerify.checkConnection(), operationCallbackAdapter)) {
            return;
        }
        final IpcCallbackProxy ipcCallbackProxy = new IpcCallbackProxy(operationCallbackAdapter);
        runOnWorkThreadForIpc(new IIpcAction() { // from class: io.rong.imlib.ChannelClientImpl.119
            @Override // io.rong.imlib.IIpcAction
            public void onAction(IHandler iHandler) throws Exception {
                iHandler.setUltraGroupConversationChannelDefaultNotificationLevel(targetId, channelId, level.getValue(), new IRongCoreCallback.DefaultOperationCallback((IpcCallbackProxy<IRongCoreCallback.OperationCallback>) ipcCallbackProxy));
            }

            /* JADX WARN: Multi-variable type inference failed */
            @Override // io.rong.imlib.IIpcAction
            public void onIpcError(IRongCoreEnum.CoreErrorCode errorCode) {
                RLog.e(ChannelClientImpl.TAG, "setConversationTypeNotificationLevel" + errorCode);
                if (ipcCallbackProxy.callback != 0) {
                    ((IRongCoreCallback.OperationCallback) ipcCallbackProxy.callback).onFail(IRongCoreEnum.CoreErrorCode.IPC_DISCONNECT);
                    ipcCallbackProxy.callback = null;
                }
            }
        });
    }

    @Override // io.rong.imlib.ChannelClient
    @TrackPoint(tag = FwLog.DataBuriedTag.A_GET_UG_UNREAD_COUNT)
    public void getUltraGroupUnreadCount(final String targetId, IRongCoreCallback.ResultCallback<Integer> callback) {
        HashMap map = new HashMap();
        map.put("targetId", targetId);
        final IRongCoreCallback.ResultCallback resultCallbackAdapter = DataBuriedHelper.adapter((IRongCoreCallback.ResultCallback) callback, FwLog.DataBuriedTag.A_GET_UG_UNREAD_COUNT, "io.rong.imlib.ChannelClientImpl", "getUltraGroupUnreadCount", (Boolean) false, (Map<String, Object>) map, (Boolean) false);
        if (resultCallbackAdapter == null) {
            RLog.i(TAG, "getUltraGroupUnreadCount callback is null");
        } else {
            if (LibParamsVerify.checkInvalid(LibParamsVerify.checkInit(), resultCallbackAdapter) || LibParamsVerify.checkInvalid(LibParamsVerify.checkTargetId(targetId), resultCallbackAdapter)) {
                return;
            }
            runOnWorkThreadForIpc(new IIpcAction() { // from class: io.rong.imlib.ChannelClientImpl.120
                @Override // io.rong.imlib.IIpcAction
                public void onAction(IHandler iHandler) throws Exception {
                    if (IRongCoreListener.ConnectionStatusListener.ConnectionStatus.UNCONNECTED.equals(RongCoreClient.getInstance().getCurrentConnectionStatus())) {
                        RLog.d(ChannelClientImpl.TAG, "getUltraGroupUnreadCount return 0 as disconnected.");
                        resultCallbackAdapter.onCallback(0);
                    } else {
                        iHandler.getUltraGroupUnreadCount(targetId, new IntegerCallback(resultCallbackAdapter));
                    }
                }

                @Override // io.rong.imlib.IIpcAction
                public void onIpcError(IRongCoreEnum.CoreErrorCode errorCode) {
                    RLog.e(ChannelClientImpl.TAG, "getUltraGroupUnreadCount " + errorCode);
                    resultCallbackAdapter.onFail(IRongCoreEnum.CoreErrorCode.IPC_DISCONNECT);
                }
            });
        }
    }

    private boolean setUltraGpCovChannelDefNotifyLevParaInvalid(String targetId, String channelId, IRongCoreEnum.PushNotificationLevel level, IRongCoreCallback.OperationCallback callback) {
        if (LibParamsVerify.checkInvalid(LibParamsVerify.checkTargetChannelId(targetId, channelId), callback)) {
            return true;
        }
        if (validLevel(level)) {
            return false;
        }
        if (callback != null) {
            callback.onFail(IRongCoreEnum.CoreErrorCode.RC_INVALID_PARAMETER_NOTIFICATION_LEVEL);
        }
        return true;
    }

    @Override // io.rong.imlib.ChannelClient
    @TrackPoint(tag = FwLog.DataBuriedTag.A_GET_UG_ALL_UNREAD_COUNT)
    public void getUltraGroupAllUnreadCount(IRongCoreCallback.ResultCallback<Integer> callback) {
        final IRongCoreCallback.ResultCallback resultCallbackAdapter = DataBuriedHelper.adapter((IRongCoreCallback.ResultCallback) callback, FwLog.DataBuriedTag.A_GET_UG_ALL_UNREAD_COUNT, "io.rong.imlib.ChannelClientImpl", "getUltraGroupAllUnreadCount", (Boolean) false, (Map<String, Object>) new HashMap(), (Boolean) false);
        if (resultCallbackAdapter == null) {
            RLog.i(TAG, "getUltraGroupAllUnreadCount callback is null");
        } else {
            if (LibParamsVerify.checkInvalid(LibParamsVerify.checkInit(), resultCallbackAdapter)) {
                return;
            }
            runOnWorkThreadForIpc(new IIpcAction() { // from class: io.rong.imlib.ChannelClientImpl.121
                @Override // io.rong.imlib.IIpcAction
                public void onAction(IHandler iHandler) throws Exception {
                    if (IRongCoreListener.ConnectionStatusListener.ConnectionStatus.UNCONNECTED.equals(RongCoreClient.getInstance().getCurrentConnectionStatus())) {
                        RLog.d(ChannelClientImpl.TAG, "getUltraGroupAllUnreadCount return 0 as disconnected.");
                        resultCallbackAdapter.onCallback(0);
                    } else {
                        iHandler.getUltraGroupAllUnreadCount(new IntegerCallback(resultCallbackAdapter));
                    }
                }

                @Override // io.rong.imlib.IIpcAction
                public void onIpcError(IRongCoreEnum.CoreErrorCode errorCode) {
                    RLog.e(ChannelClientImpl.TAG, "getUltraGroupAllUnreadCount " + errorCode);
                    resultCallbackAdapter.onFail(IRongCoreEnum.CoreErrorCode.IPC_DISCONNECT);
                }
            });
        }
    }

    @Override // io.rong.imlib.ChannelClient
    @TrackPoint(tag = FwLog.DataBuriedTag.A_GET_UG_ALL_UNREAD_MENTIONED_COUNT)
    public void getUltraGroupAllUnreadMentionedCount(IRongCoreCallback.ResultCallback<Integer> callback) {
        final IRongCoreCallback.ResultCallback resultCallbackAdapter = DataBuriedHelper.adapter((IRongCoreCallback.ResultCallback) callback, FwLog.DataBuriedTag.A_GET_UG_ALL_UNREAD_MENTIONED_COUNT, "io.rong.imlib.ChannelClientImpl", "getUltraGroupAllUnreadMentionedCount", (Boolean) false, (Map<String, Object>) new HashMap(), (Boolean) false);
        if (resultCallbackAdapter == null) {
            RLog.i(TAG, "getUltraGroupAllUnreadMentionedCount callback is null");
        } else {
            if (LibParamsVerify.checkInvalid(LibParamsVerify.checkInit(), resultCallbackAdapter)) {
                return;
            }
            runOnWorkThreadForIpc(new IIpcAction() { // from class: io.rong.imlib.ChannelClientImpl.122
                @Override // io.rong.imlib.IIpcAction
                public void onAction(IHandler iHandler) throws Exception {
                    if (IRongCoreListener.ConnectionStatusListener.ConnectionStatus.UNCONNECTED.equals(RongCoreClient.getInstance().getCurrentConnectionStatus())) {
                        RLog.d(ChannelClientImpl.TAG, "getUltraGroupAllUnreadMentionedCount return 0 as disconnected.");
                        resultCallbackAdapter.onCallback(0);
                    } else {
                        iHandler.getUltraGroupAllUnreadMentionedCount(new IntegerCallback(resultCallbackAdapter));
                    }
                }

                @Override // io.rong.imlib.IIpcAction
                public void onIpcError(IRongCoreEnum.CoreErrorCode errorCode) {
                    RLog.e(ChannelClientImpl.TAG, "getUltraGroupAllUnreadMentionedCount " + errorCode);
                    resultCallbackAdapter.onFail(IRongCoreEnum.CoreErrorCode.IPC_DISCONNECT);
                }
            });
        }
    }

    @Override // io.rong.imlib.ChannelClient
    public void setUltraGroupConversationListener(IRongCoreListener.UltraGroupConversationListener listener) {
        this.ultraGroupConversationListener = listener;
    }

    @Override // io.rong.imlib.ChannelClient
    @TrackPoint(tag = FwLog.DataBuriedTag.A_GET_UG_CHANNEL_LIST)
    public void getUltraGroupChannelList(final String targetId, final IRongCoreEnum.UltraGroupChannelType channelType, final IRongCoreCallback.ResultCallback<List<Conversation>> callback) {
        HashMap map = new HashMap();
        map.put("targetId", targetId);
        map.put("channelType", channelType);
        final IRongCoreCallback.ResultCallback resultCallbackAdapter = DataBuriedHelper.adapter((IRongCoreCallback.ResultCallback) callback, FwLog.DataBuriedTag.A_GET_UG_CHANNEL_LIST, "io.rong.imlib.ChannelClientImpl", "getUltraGroupChannelList", (Boolean) false, (Map<String, Object>) map, (Boolean) false);
        if (resultCallbackAdapter == null) {
            RLog.i(TAG, "getUltraGroupChannelList: Callback is null");
            return;
        }
        if (LibParamsVerify.checkInvalid(LibParamsVerify.checkInit(), resultCallbackAdapter) || LibParamsVerify.checkInvalid(LibParamsVerify.checkTargetId(targetId), resultCallbackAdapter)) {
            return;
        }
        if (channelType == null) {
            resultCallbackAdapter.onFail(IRongCoreEnum.CoreErrorCode.INVALID_PARAMETER_CHANNEL_TYPE);
        } else {
            runOnWorkThreadForIpc(new IIpcAction() { // from class: io.rong.imlib.ChannelClientImpl.123
                @Override // io.rong.imlib.IIpcAction
                public void onAction(IHandler iHandler) throws Exception {
                    iHandler.getUltraGroupChannelList(targetId, channelType.getValue(), 10, new ProgressResultCallback(resultCallbackAdapter));
                }

                @Override // io.rong.imlib.IIpcAction
                public void onIpcError(IRongCoreEnum.CoreErrorCode errorCode) {
                    RLog.e(ChannelClientImpl.TAG, "getUltraGroupChannelList" + errorCode);
                    resultCallbackAdapter.onFail(IRongCoreEnum.CoreErrorCode.IPC_DISCONNECT);
                }
            });
        }
    }

    @Override // io.rong.imlib.ChannelClient
    public void setUltraGroupChannelListener(IRongCoreListener.UltraGroupChannelListener ultraGroupChannelListener) {
        this.ultraGroupChannelListener = ultraGroupChannelListener;
    }

    @Override // io.rong.imlib.ChannelClient
    @TrackPoint(tag = FwLog.DataBuriedTag.A_GET_CONVERSATION_LIST_WITH_ALL_CHANNEL)
    public void getConversationListWithAllChannel(final IRongCoreCallback.ResultCallback<List<Conversation>> callback, final Conversation.ConversationType[] conversationTypes) {
        HashMap map = new HashMap();
        map.put("conversationTypes", conversationTypes);
        final IRongCoreCallback.ResultCallback resultCallbackAdapter = DataBuriedHelper.adapter((IRongCoreCallback.ResultCallback) callback, FwLog.DataBuriedTag.A_GET_CONVERSATION_LIST_WITH_ALL_CHANNEL, "io.rong.imlib.ChannelClientImpl", "getConversationListWithAllChannel", (Boolean) false, (Map<String, Object>) map, (Boolean) false);
        if (resultCallbackAdapter == null) {
            RLog.e(TAG, "getConversationListByPage callback is null");
            return;
        }
        if (LibParamsVerify.checkInvalid(LibParamsVerify.checkInit(), resultCallbackAdapter)) {
            return;
        }
        if (conversationTypes == null || conversationTypes.length == 0) {
            resultCallbackAdapter.onFail(IRongCoreEnum.CoreErrorCode.INVALID_PARAMETER_CONVERSATION_TYPE_LIST);
        } else {
            runOnWorkThreadForIpc(new IIpcAction() { // from class: io.rong.imlib.ChannelClientImpl.124
                @Override // io.rong.imlib.IIpcAction
                public void onAction(IHandler iHandler) throws Exception {
                    iHandler.getConversationListWithAllChannel(ChannelClientImpl.this.convertTypes(conversationTypes), 10, new ProgressResultCallback(resultCallbackAdapter));
                }

                @Override // io.rong.imlib.IIpcAction
                public void onIpcError(IRongCoreEnum.CoreErrorCode errorCode) {
                    RLog.e(ChannelClientImpl.TAG, "getConversationListByPage" + errorCode);
                    resultCallbackAdapter.onFail(IRongCoreEnum.CoreErrorCode.IPC_DISCONNECT);
                }
            });
        }
    }

    @Override // io.rong.imlib.ChannelClient
    @TrackPoint(tag = FwLog.DataBuriedTag.A_GET_CONVERSATION_LIST_WITH_ALL_CHANNEL_BY_PAGE)
    public void getConversationListWithAllChannelByPage(final IRongCoreCallback.ResultCallback<List<Conversation>> callback, final Conversation.ConversationType[] conversationTypes, final long timeStamp, final int count) {
        HashMap map = new HashMap();
        map.put("conversationTypes", conversationTypes);
        map.put("timeStamp", Long.valueOf(timeStamp));
        map.put(StatsDataManager.COUNT, Integer.valueOf(count));
        final IRongCoreCallback.ResultCallback resultCallbackAdapter = DataBuriedHelper.adapter((IRongCoreCallback.ResultCallback) callback, FwLog.DataBuriedTag.A_GET_CONVERSATION_LIST_WITH_ALL_CHANNEL_BY_PAGE, "io.rong.imlib.ChannelClientImpl", "getConversationListWithAllChannelByPage", (Boolean) false, (Map<String, Object>) map, (Boolean) false);
        if (resultCallbackAdapter == null) {
            RLog.e(TAG, "getConversationListByPage callback is null");
            return;
        }
        if (LibParamsVerify.checkInvalid(LibParamsVerify.checkInit(), resultCallbackAdapter)) {
            return;
        }
        if (conversationTypes == null || conversationTypes.length == 0) {
            resultCallbackAdapter.onFail(IRongCoreEnum.CoreErrorCode.INVALID_PARAMETER_CONVERSATION_TYPE_LIST);
        } else {
            runOnWorkThreadForIpc(new IIpcAction() { // from class: io.rong.imlib.ChannelClientImpl.125
                @Override // io.rong.imlib.IIpcAction
                public void onAction(IHandler iHandler) throws Exception {
                    iHandler.getConversationListWithAllChannelByPage(ChannelClientImpl.this.convertTypes(conversationTypes), timeStamp, count, 10, new ProgressResultCallback(resultCallbackAdapter));
                }

                @Override // io.rong.imlib.IIpcAction
                public void onIpcError(IRongCoreEnum.CoreErrorCode errorCode) {
                    RLog.e(ChannelClientImpl.TAG, "getConversationListByPage" + errorCode);
                    resultCallbackAdapter.onFail(IRongCoreEnum.CoreErrorCode.IPC_DISCONNECT);
                }
            });
        }
    }

    /* JADX INFO: Access modifiers changed from: private */
    public List filterDestructionMessage(List list) {
        if (list == null || list.isEmpty() || !(list.get(0) instanceof Message)) {
            return list;
        }
        ArrayList arrayList = new ArrayList();
        ArrayList<Message> arrayList2 = new ArrayList();
        for (Object obj : list) {
            if (obj instanceof Message) {
                Message message = (Message) obj;
                if (message.getContent().isDestruct() && message.getReadTime() > 0) {
                    if (!message.getMessageDirection().equals(Message.MessageDirection.RECEIVE)) {
                        arrayList2.add(message);
                    } else if ((System.currentTimeMillis() - message.getReadTime()) / 1000 >= message.getContent().getDestructTime()) {
                        arrayList2.add(message);
                    }
                }
                arrayList.add(message);
            }
        }
        if (!arrayList2.isEmpty()) {
            for (Message message2 : arrayList2) {
                deleteRemoteMessages(message2.getConversationType(), message2.getTargetId(), message2.getChannelId(), new Message[]{message2}, null);
                RongCoreClient.getInstance().deleteMessages(new int[]{message2.getMessageId()}, null);
            }
        }
        return arrayList;
    }

    @Override // io.rong.imlib.ChannelClient
    @TrackPoint(tag = FwLog.DataBuriedTag.A_SEARCH_ALL_CHANNEL_MSG)
    public void searchMessageForAllChannel(final String targetId, final Conversation.ConversationType conversationType, final String keyword, final int count, final long timestamp, final IRongCoreCallback.ResultCallback<List<Message>> callback) {
        HashMap map = new HashMap();
        map.put("targetId", targetId);
        map.put("conversationType", conversationType);
        map.put("keyword", keyword);
        map.put(StatsDataManager.COUNT, Integer.valueOf(count));
        map.put("timestamp", Long.valueOf(timestamp));
        final IRongCoreCallback.ResultCallback resultCallbackAdapter = DataBuriedHelper.adapter((IRongCoreCallback.ResultCallback) callback, FwLog.DataBuriedTag.A_SEARCH_ALL_CHANNEL_MSG, "io.rong.imlib.ChannelClientImpl", "searchMessageForAllChannel", (Boolean) false, (Map<String, Object>) map, (Boolean) false);
        if (resultCallbackAdapter == null) {
            RLog.i(TAG, "searchMessageForAllChannel: Callback is null");
        } else {
            if (LibParamsVerify.checkInvalid(LibParamsVerify.checkInit(), resultCallbackAdapter) || LibParamsVerify.checkInvalid(LibParamsVerify.checkConversationType(conversationType), resultCallbackAdapter) || LibParamsVerify.checkInvalid(LibParamsVerify.checkTargetId(targetId), resultCallbackAdapter)) {
                return;
            }
            runOnWorkThreadForIpc(new IIpcAction() { // from class: io.rong.imlib.ChannelClientImpl.126
                @Override // io.rong.imlib.IIpcAction
                public void onAction(IHandler iHandler) throws Exception {
                    iHandler.searchMessageForAllChannel(targetId, conversationType.getValue(), keyword, count, timestamp, new ProgressResultCallback(resultCallbackAdapter));
                }

                @Override // io.rong.imlib.IIpcAction
                public void onIpcError(IRongCoreEnum.CoreErrorCode errorCode) {
                    RLog.e(ChannelClientImpl.TAG, ChannelClientImpl.GET_HISTORY_MESSAGES + errorCode);
                    resultCallbackAdapter.onFail(IRongCoreEnum.CoreErrorCode.IPC_DISCONNECT);
                }
            });
        }
    }

    @Override // io.rong.imlib.ChannelClient
    @TrackPoint(tag = FwLog.DataBuriedTag.A_SEARCH_MSG_BY_TIMESTAMP_FOR_ALL_CHANNEL)
    public void searchMessageByTimestampForAllChannel(final String targetId, final Conversation.ConversationType conversationType, final String keyword, final long startTime, final long endTime, final int offset, final int limit, final IRongCoreCallback.ResultCallback<List<Message>> callback) {
        HashMap map = new HashMap();
        map.put("targetId", targetId);
        map.put("conversationType", conversationType);
        map.put("keyword", keyword);
        map.put(Constant.START_TIME, Long.valueOf(startTime));
        map.put("endTime", Long.valueOf(endTime));
        map.put("offset", Integer.valueOf(offset));
        map.put("limit", Integer.valueOf(limit));
        final IRongCoreCallback.ResultCallback resultCallbackAdapter = DataBuriedHelper.adapter((IRongCoreCallback.ResultCallback) callback, FwLog.DataBuriedTag.A_SEARCH_MSG_BY_TIMESTAMP_FOR_ALL_CHANNEL, "io.rong.imlib.ChannelClientImpl", "searchMessageByTimestampForAllChannel", (Boolean) false, (Map<String, Object>) map, (Boolean) false);
        if (resultCallbackAdapter == null) {
            RLog.i(TAG, "searchMessageByTimestampForAllChannel: Callback is null");
        } else {
            if (LibParamsVerify.checkInvalid(LibParamsVerify.checkInit(), resultCallbackAdapter) || LibParamsVerify.checkInvalid(LibParamsVerify.checkConversationType(conversationType), resultCallbackAdapter) || LibParamsVerify.checkInvalid(LibParamsVerify.checkTargetId(targetId), resultCallbackAdapter)) {
                return;
            }
            runOnWorkThreadForIpc(new IIpcAction() { // from class: io.rong.imlib.ChannelClientImpl.127
                @Override // io.rong.imlib.IIpcAction
                public void onAction(IHandler iHandler) throws Exception {
                    iHandler.searchMessageByTimestampForAllChannel(targetId, conversationType.getValue(), keyword, startTime, endTime, offset, limit, new ProgressResultCallback(resultCallbackAdapter));
                }

                @Override // io.rong.imlib.IIpcAction
                public void onIpcError(IRongCoreEnum.CoreErrorCode errorCode) {
                    RLog.e(ChannelClientImpl.TAG, ChannelClientImpl.GET_HISTORY_MESSAGES + errorCode);
                    resultCallbackAdapter.onFail(IRongCoreEnum.CoreErrorCode.IPC_DISCONNECT);
                }
            });
        }
    }

    @Override // io.rong.imlib.ChannelClient
    @TrackPoint(tag = FwLog.DataBuriedTag.A_SEARCH_CONVERSATION_FOR_ALL_CHANNEL)
    public void searchConversationForAllChannel(final String keyword, final Conversation.ConversationType[] conversationTypes, final String[] objName, final IRongCoreCallback.ResultCallback<List<SearchConversationResult>> callback) {
        HashMap map = new HashMap();
        map.put("keyword", keyword);
        map.put("conversationTypes", conversationTypes);
        map.put("objName", objName);
        final IRongCoreCallback.ResultCallback resultCallbackAdapter = DataBuriedHelper.adapter((IRongCoreCallback.ResultCallback) callback, FwLog.DataBuriedTag.A_SEARCH_CONVERSATION_FOR_ALL_CHANNEL, "io.rong.imlib.ChannelClientImpl", "searchConversationForAllChannel", (Boolean) false, (Map<String, Object>) map, (Boolean) false);
        if (resultCallbackAdapter == null) {
            RLog.e(TAG, "searchConversationForAllChannel callback is null");
            return;
        }
        if (LibParamsVerify.checkInvalid(LibParamsVerify.checkInit(), resultCallbackAdapter)) {
            return;
        }
        if (conversationTypes == null || conversationTypes.length == 0) {
            resultCallbackAdapter.onFail(IRongCoreEnum.CoreErrorCode.INVALID_PARAMETER_CONVERSATION_TYPE_LIST);
        } else {
            runOnWorkThreadForIpc(new IIpcAction() { // from class: io.rong.imlib.ChannelClientImpl.128
                @Override // io.rong.imlib.IIpcAction
                public void onAction(IHandler iHandler) throws Exception {
                    iHandler.searchConversationForAllChannel(keyword, ChannelClientImpl.this.convertTypes(conversationTypes), objName, new ProgressResultCallback(resultCallbackAdapter));
                }

                @Override // io.rong.imlib.IIpcAction
                public void onIpcError(IRongCoreEnum.CoreErrorCode errorCode) {
                    RLog.e(ChannelClientImpl.TAG, "getConversationListByPage" + errorCode);
                    resultCallbackAdapter.onFail(IRongCoreEnum.CoreErrorCode.IPC_DISCONNECT);
                }
            });
        }
    }

    @Override // io.rong.imlib.ChannelClient
    @TrackPoint(tag = FwLog.DataBuriedTag.A_GET_UNREAD_COUNT)
    public void getUnreadCount(List<Conversation.ConversationType> conversationTypes, List<IRongCoreEnum.PushNotificationLevel> levels, IRongCoreCallback.ResultCallback<Integer> callback) {
        HashMap map = new HashMap();
        map.put("conversationTypes", conversationTypes);
        map.put("levels", levels);
        final IRongCoreCallback.ResultCallback resultCallbackAdapter = DataBuriedHelper.adapter((IRongCoreCallback.ResultCallback) callback, FwLog.DataBuriedTag.A_GET_UNREAD_COUNT, "io.rong.imlib.ChannelClientImpl", "getUnreadCount", (Boolean) false, (Map<String, Object>) map, (Boolean) false);
        if (resultCallbackAdapter == null) {
            RLog.e(TAG, "getUnreadCount callback is null");
            return;
        }
        if (LibParamsVerify.checkInvalid(LibParamsVerify.checkInit(), resultCallbackAdapter)) {
            return;
        }
        if (conversationTypes == null || conversationTypes.isEmpty()) {
            resultCallbackAdapter.onFail(IRongCoreEnum.CoreErrorCode.RC_INVALID_PARAMETER_CONVERSATION_TYPE);
            return;
        }
        if (levels == null || levels.isEmpty()) {
            resultCallbackAdapter.onFail(IRongCoreEnum.CoreErrorCode.RC_INVALID_PARAMETER_NOTIFICATION_LEVEL);
            return;
        }
        for (Conversation.ConversationType conversationType : conversationTypes) {
            if (!(Conversation.ConversationType.PRIVATE.equals(conversationType) || Conversation.ConversationType.GROUP.equals(conversationType) || Conversation.ConversationType.ULTRA_GROUP.equals(conversationType) || Conversation.ConversationType.SYSTEM.equals(conversationType))) {
                resultCallbackAdapter.onFail(IRongCoreEnum.CoreErrorCode.RC_INVALID_PARAMETER_CONVERSATION_TYPE_NOT_SUPPORT);
                return;
            }
        }
        Iterator<IRongCoreEnum.PushNotificationLevel> it = levels.iterator();
        while (it.hasNext()) {
            if (!validLevel(it.next())) {
                resultCallbackAdapter.onFail(IRongCoreEnum.CoreErrorCode.RC_INVALID_PARAMETER_NOTIFICATION_LEVEL);
                return;
            }
        }
        final ArrayList arrayList = new ArrayList(conversationTypes);
        final ArrayList arrayList2 = new ArrayList(levels);
        runOnWorkThreadForIpc(new IIpcAction() { // from class: io.rong.imlib.ChannelClientImpl.129
            @Override // io.rong.imlib.IIpcAction
            public void onAction(IHandler iHandler) throws Exception {
                int size = arrayList.size();
                int size2 = arrayList2.size();
                int[] iArr = new int[size];
                int[] iArr2 = new int[size2];
                for (int i = 0; i < size; i++) {
                    iArr[i] = ((Conversation.ConversationType) arrayList.get(i)).getValue();
                }
                for (int i2 = 0; i2 < size2; i2++) {
                    iArr2[i2] = ((IRongCoreEnum.PushNotificationLevel) arrayList2.get(i2)).getValue();
                }
                iHandler.getLevelUnreadCount(iArr, iArr2, new IntegerCallback(resultCallbackAdapter));
            }

            @Override // io.rong.imlib.IIpcAction
            public void onIpcError(IRongCoreEnum.CoreErrorCode errorCode) {
                RLog.e(ChannelClientImpl.TAG, "getUnreadCount" + errorCode);
                resultCallbackAdapter.onFail(IRongCoreEnum.CoreErrorCode.IPC_DISCONNECT);
            }
        });
    }

    @Override // io.rong.imlib.ChannelClient
    @TrackPoint(tag = FwLog.DataBuriedTag.A_GET_UNREAD_MENTIONED_COUNT)
    public void getUnreadMentionedCount(List<Conversation.ConversationType> conversationTypes, List<IRongCoreEnum.PushNotificationLevel> levels, IRongCoreCallback.ResultCallback<Integer> callback) {
        HashMap map = new HashMap();
        map.put("conversationTypes", conversationTypes);
        map.put("levels", levels);
        final IRongCoreCallback.ResultCallback resultCallbackAdapter = DataBuriedHelper.adapter((IRongCoreCallback.ResultCallback) callback, FwLog.DataBuriedTag.A_GET_UNREAD_MENTIONED_COUNT, "io.rong.imlib.ChannelClientImpl", "getUnreadMentionedCount", (Boolean) false, (Map<String, Object>) map, (Boolean) false);
        if (resultCallbackAdapter == null) {
            RLog.e(TAG, "getUnreadMentionedCount callback is null");
            return;
        }
        if (LibParamsVerify.checkInvalid(LibParamsVerify.checkInit(), resultCallbackAdapter)) {
            return;
        }
        if (conversationTypes == null || conversationTypes.isEmpty()) {
            resultCallbackAdapter.onFail(IRongCoreEnum.CoreErrorCode.RC_INVALID_PARAMETER_CONVERSATION_TYPE);
            return;
        }
        if (levels == null || levels.isEmpty()) {
            resultCallbackAdapter.onFail(IRongCoreEnum.CoreErrorCode.RC_INVALID_PARAMETER_NOTIFICATION_LEVEL);
            return;
        }
        for (Conversation.ConversationType conversationType : conversationTypes) {
            if (!(Conversation.ConversationType.PRIVATE.equals(conversationType) || Conversation.ConversationType.GROUP.equals(conversationType) || Conversation.ConversationType.ULTRA_GROUP.equals(conversationType))) {
                resultCallbackAdapter.onFail(IRongCoreEnum.CoreErrorCode.RC_INVALID_PARAMETER_CONVERSATION_TYPE_NOT_SUPPORT);
                return;
            }
        }
        Iterator<IRongCoreEnum.PushNotificationLevel> it = levels.iterator();
        while (it.hasNext()) {
            if (!validLevel(it.next())) {
                resultCallbackAdapter.onFail(IRongCoreEnum.CoreErrorCode.RC_INVALID_PARAMETER_NOTIFICATION_LEVEL);
                return;
            }
        }
        final ArrayList arrayList = new ArrayList(conversationTypes);
        final ArrayList arrayList2 = new ArrayList(levels);
        runOnWorkThreadForIpc(new IIpcAction() { // from class: io.rong.imlib.ChannelClientImpl.130
            @Override // io.rong.imlib.IIpcAction
            public void onAction(IHandler iHandler) throws Exception {
                int size = arrayList.size();
                int size2 = arrayList2.size();
                int[] iArr = new int[size];
                int[] iArr2 = new int[size2];
                for (int i = 0; i < size; i++) {
                    iArr[i] = ((Conversation.ConversationType) arrayList.get(i)).getValue();
                }
                for (int i2 = 0; i2 < size2; i2++) {
                    iArr2[i2] = ((IRongCoreEnum.PushNotificationLevel) arrayList2.get(i2)).getValue();
                }
                iHandler.getUnreadMentionedCount(iArr, iArr2, new IntegerCallback(resultCallbackAdapter));
            }

            @Override // io.rong.imlib.IIpcAction
            public void onIpcError(IRongCoreEnum.CoreErrorCode errorCode) {
                RLog.e(ChannelClientImpl.TAG, "getUnreadMentionedCount" + errorCode);
                resultCallbackAdapter.onFail(IRongCoreEnum.CoreErrorCode.IPC_DISCONNECT);
            }
        });
    }

    @Override // io.rong.imlib.ChannelClient
    @TrackPoint(tag = FwLog.DataBuriedTag.A_GET_UG_UNREAD_COUNT)
    public void getUltraGroupUnreadCount(final String targetId, List<IRongCoreEnum.PushNotificationLevel> levels, IRongCoreCallback.ResultCallback<Integer> callback) {
        HashMap map = new HashMap();
        map.put("targetId", targetId);
        map.put("levels", levels);
        final IRongCoreCallback.ResultCallback resultCallbackAdapter = DataBuriedHelper.adapter((IRongCoreCallback.ResultCallback) callback, FwLog.DataBuriedTag.A_GET_UG_UNREAD_COUNT, "io.rong.imlib.ChannelClientImpl", "getUltraGroupUnreadCount", (Boolean) false, (Map<String, Object>) map, (Boolean) false);
        if (resultCallbackAdapter == null) {
            RLog.i(TAG, "getUltraGroupUnreadCount: Callback is null");
            return;
        }
        if (LibParamsVerify.checkInvalid(LibParamsVerify.checkInit(), resultCallbackAdapter) || LibParamsVerify.checkInvalid(LibParamsVerify.checkTargetId(targetId), resultCallbackAdapter)) {
            return;
        }
        if (levels == null || levels.isEmpty()) {
            resultCallbackAdapter.onFail(IRongCoreEnum.CoreErrorCode.RC_INVALID_PARAMETER_NOTIFICATION_LEVEL);
            return;
        }
        Iterator<IRongCoreEnum.PushNotificationLevel> it = levels.iterator();
        while (it.hasNext()) {
            if (!validLevel(it.next())) {
                resultCallbackAdapter.onFail(IRongCoreEnum.CoreErrorCode.RC_INVALID_PARAMETER_NOTIFICATION_LEVEL);
                return;
            }
        }
        final ArrayList arrayList = new ArrayList(levels);
        runOnWorkThreadForIpc(new IIpcAction() { // from class: io.rong.imlib.ChannelClientImpl.131
            @Override // io.rong.imlib.IIpcAction
            public void onAction(IHandler iHandler) throws Exception {
                int size = arrayList.size();
                int[] iArr = new int[size];
                for (int i = 0; i < size; i++) {
                    iArr[i] = ((IRongCoreEnum.PushNotificationLevel) arrayList.get(i)).getValue();
                }
                iHandler.getUltraGroupUnreadCountByLevels(targetId, iArr, new IntegerCallback(resultCallbackAdapter));
            }

            @Override // io.rong.imlib.IIpcAction
            public void onIpcError(IRongCoreEnum.CoreErrorCode errorCode) {
                RLog.e(ChannelClientImpl.TAG, "getUltraGroupUnreadCount" + errorCode);
                resultCallbackAdapter.onFail(IRongCoreEnum.CoreErrorCode.IPC_DISCONNECT);
            }
        });
    }

    @Override // io.rong.imlib.ChannelClient
    @TrackPoint(tag = FwLog.DataBuriedTag.A_GET_UG_UNREAD_MENTIONED_COUNT)
    public void getUltraGroupUnreadMentionedCount(final String targetId, List<IRongCoreEnum.PushNotificationLevel> levels, IRongCoreCallback.ResultCallback<Integer> callback) {
        HashMap map = new HashMap();
        map.put("targetId", targetId);
        map.put("levels", levels);
        final IRongCoreCallback.ResultCallback resultCallbackAdapter = DataBuriedHelper.adapter((IRongCoreCallback.ResultCallback) callback, FwLog.DataBuriedTag.A_GET_UG_UNREAD_MENTIONED_COUNT, "io.rong.imlib.ChannelClientImpl", "getUltraGroupUnreadMentionedCount", (Boolean) false, (Map<String, Object>) map, (Boolean) false);
        if (resultCallbackAdapter == null) {
            RLog.i(TAG, "getUltraGroupUnreadMentionedCount: Callback is null");
            return;
        }
        if (LibParamsVerify.checkInvalid(LibParamsVerify.checkInit(), resultCallbackAdapter) || LibParamsVerify.checkInvalid(LibParamsVerify.checkTargetId(targetId), resultCallbackAdapter)) {
            return;
        }
        if (levels == null || levels.isEmpty()) {
            resultCallbackAdapter.onFail(IRongCoreEnum.CoreErrorCode.RC_INVALID_PARAMETER_NOTIFICATION_LEVEL);
            return;
        }
        Iterator<IRongCoreEnum.PushNotificationLevel> it = levels.iterator();
        while (it.hasNext()) {
            if (!validLevel(it.next())) {
                resultCallbackAdapter.onFail(IRongCoreEnum.CoreErrorCode.RC_INVALID_PARAMETER_NOTIFICATION_LEVEL);
                return;
            }
        }
        final ArrayList arrayList = new ArrayList(levels);
        runOnWorkThreadForIpc(new IIpcAction() { // from class: io.rong.imlib.ChannelClientImpl.132
            @Override // io.rong.imlib.IIpcAction
            public void onAction(IHandler iHandler) throws Exception {
                int size = arrayList.size();
                int[] iArr = new int[size];
                for (int i = 0; i < size; i++) {
                    iArr[i] = ((IRongCoreEnum.PushNotificationLevel) arrayList.get(i)).getValue();
                }
                iHandler.getUltraGroupUnreadMentionedCount(targetId, iArr, new IntegerCallback(resultCallbackAdapter));
            }

            @Override // io.rong.imlib.IIpcAction
            public void onIpcError(IRongCoreEnum.CoreErrorCode errorCode) {
                RLog.e(ChannelClientImpl.TAG, "getUltraGroupUnreadMentionedCount" + errorCode);
                resultCallbackAdapter.onFail(IRongCoreEnum.CoreErrorCode.IPC_DISCONNECT);
            }
        });
    }

    private boolean validLevel(IRongCoreEnum.PushNotificationLevel level) {
        return (level == null || level == IRongCoreEnum.PushNotificationLevel.NONE) ? false : true;
    }

    private boolean validPushLevel(IRongCoreEnum.PushNotificationQuietHoursLevel level) {
        return (level == null || level == IRongCoreEnum.PushNotificationQuietHoursLevel.NONE) ? false : true;
    }

    @Override // io.rong.imlib.ChannelClient
    @TrackPoint(tag = FwLog.DataBuriedTag.A_GET_UNREAD_MENTIONED_MSGS)
    public void getUnreadMentionedMessages(final Conversation.ConversationType conversationType, final String targetId, final String channelId, int count, final boolean desc, final IRongCoreCallback.ResultCallback<List<Message>> callback) {
        HashMap map = new HashMap();
        map.put("conversationType", conversationType);
        map.put("targetId", targetId);
        map.put("channelId", channelId);
        map.put(StatsDataManager.COUNT, Integer.valueOf(count));
        map.put("desc", Boolean.valueOf(desc));
        final IRongCoreCallback.ResultCallback resultCallbackAdapter = DataBuriedHelper.adapter((IRongCoreCallback.ResultCallback) callback, FwLog.DataBuriedTag.A_GET_UNREAD_MENTIONED_MSGS, "io.rong.imlib.ChannelClientImpl", "getUnreadMentionedMessages", (Boolean) false, (Map<String, Object>) map, (Boolean) false);
        if (resultCallbackAdapter == null) {
            RLog.i(TAG, "getUnreadMentionedMessages: Callback is null");
        } else {
            if (LibParamsVerify.checkInvalid(LibParamsVerify.checkInit(), resultCallbackAdapter) || LibParamsVerify.checkInvalid(LibParamsVerify.checkConversationIdentifier(conversationType, targetId, channelId), resultCallbackAdapter)) {
                return;
            }
            final int iMin = Math.min(Math.max(count, 1), 100);
            runOnWorkThreadForIpc(new IIpcAction() { // from class: io.rong.imlib.ChannelClientImpl.133
                @Override // io.rong.imlib.IIpcAction
                public void onAction(IHandler iHandler) throws Exception {
                    iHandler.getUnreadMentionedMessages(conversationType.getValue(), targetId, channelId, iMin, desc, 10, new ProgressResultCallback(resultCallbackAdapter));
                }

                @Override // io.rong.imlib.IIpcAction
                public void onIpcError(IRongCoreEnum.CoreErrorCode errorCode) {
                    RLog.e(ChannelClientImpl.TAG, "getUnreadMentionedMessages" + errorCode);
                    resultCallbackAdapter.onFail(IRongCoreEnum.CoreErrorCode.IPC_DISCONNECT);
                }
            });
        }
    }

    private class GetMessageProcessCallBackWrapper extends IGetMessageWithProcessCallback.Stub {
        private List<Message> messageList = new ArrayList();
        private IRongCoreCallback.ResultCallback<List<Message>> resultCallback;

        GetMessageProcessCallBackWrapper(IRongCoreCallback.ResultCallback<List<Message>> callback) {
            this.resultCallback = callback;
        }

        @Override // io.rong.imlib.IGetMessageWithProcessCallback
        public void onProcess(List<Message> list) {
            this.messageList.addAll(list);
        }

        @Override // io.rong.imlib.IGetMessageWithProcessCallback
        public void onComplete() {
            if (this.resultCallback != null) {
                if (this.messageList.isEmpty()) {
                    this.resultCallback.onCallback(Collections.emptyList());
                } else {
                    this.resultCallback.onCallback(this.messageList);
                }
                this.resultCallback = null;
            }
        }
    }

    @Override // io.rong.imlib.ChannelClient
    @TrackPoint(tag = FwLog.DataBuriedTag.A_GET_UG_DIGESTS)
    public void getUltraGroupUnreadMentionedDigests(final String targetId, final String channelId, final long sendTime, final int count, IRongCoreCallback.ResultCallback<List<MessageDigestInfo>> callback) {
        HashMap map = new HashMap();
        map.put("targetId", targetId);
        map.put("channelId", channelId);
        map.put("sendTime", Long.valueOf(sendTime));
        map.put(StatsDataManager.COUNT, Integer.valueOf(count));
        final IRongCoreCallback.ResultCallback resultCallbackAdapter = DataBuriedHelper.adapter((IRongCoreCallback.ResultCallback) callback, FwLog.DataBuriedTag.A_GET_UG_DIGESTS, "io.rong.imlib.ChannelClientImpl", "getUltraGroupUnreadMentionedDigests", (Boolean) false, (Map<String, Object>) map, (Boolean) false);
        if (resultCallbackAdapter == null) {
            RLog.i(TAG, "getUltraGroupUnreadMentionedDigests: Callback is null");
            return;
        }
        if (LibParamsVerify.checkInvalid(LibParamsVerify.checkConnection(), resultCallbackAdapter) || LibParamsVerify.checkInvalid(LibParamsVerify.checkTargetChannelId(targetId, channelId), resultCallbackAdapter)) {
            return;
        }
        if (count <= 0 || count > 50) {
            RLog.e(TAG, "count limit (0,50] !");
            resultCallbackAdapter.onFail(IRongCoreEnum.CoreErrorCode.INVALID_PARAMETER_COUNT);
        } else if (sendTime < 0) {
            RLog.e(TAG, "sendTime less than 0 !");
            resultCallbackAdapter.onFail(IRongCoreEnum.CoreErrorCode.INVALID_PARAMETER_SEND_TIME);
        } else {
            final IpcCallbackProxy ipcCallbackProxy = new IpcCallbackProxy(resultCallbackAdapter);
            runOnWorkThreadForIpc(new IIpcAction() { // from class: io.rong.imlib.ChannelClientImpl.134
                @Override // io.rong.imlib.IIpcAction
                public void onAction(IHandler iHandler) throws Exception {
                    if (IRongCoreListener.ConnectionStatusListener.ConnectionStatus.UNCONNECTED.equals(RongCoreClient.getInstance().getCurrentConnectionStatus())) {
                        RLog.d(ChannelClientImpl.TAG, "getUltraGroupUnreadMentionedDigests return 0 as disconnected.");
                        IRongCoreCallback.ResultCallback resultCallback = resultCallbackAdapter;
                        if (resultCallback != null) {
                            resultCallback.onCallback(new ArrayList());
                            return;
                        }
                    }
                    iHandler.getUltraGroupUnreadMentionedDigests(targetId, channelId, sendTime, count, new IGetUltraGroupUnreadMentionedDigestsCallback.Stub() { // from class: io.rong.imlib.ChannelClientImpl.134.1
                        /* JADX WARN: Multi-variable type inference failed */
                        @Override // io.rong.imlib.IGetUltraGroupUnreadMentionedDigestsCallback
                        public void onSuccess(List<MessageDigestInfo> msgList) {
                            if (ipcCallbackProxy.callback != 0) {
                                ((IRongCoreCallback.ResultCallback) ipcCallbackProxy.callback).onCallback(msgList);
                                ipcCallbackProxy.callback = null;
                            }
                        }

                        /* JADX WARN: Multi-variable type inference failed */
                        @Override // io.rong.imlib.IGetUltraGroupUnreadMentionedDigestsCallback
                        public void onError(int errorCode) {
                            if (ipcCallbackProxy.callback != 0) {
                                ((IRongCoreCallback.ResultCallback) ipcCallbackProxy.callback).onFail(IRongCoreEnum.CoreErrorCode.valueOf(errorCode));
                                ipcCallbackProxy.callback = null;
                            }
                        }
                    });
                }

                /* JADX WARN: Multi-variable type inference failed */
                @Override // io.rong.imlib.IIpcAction
                public void onIpcError(IRongCoreEnum.CoreErrorCode errorCode) {
                    RLog.e(ChannelClientImpl.TAG, "getUltraGroupUnreadMentionedDigests" + errorCode);
                    if (ipcCallbackProxy.callback != 0) {
                        ((IRongCoreCallback.ResultCallback) ipcCallbackProxy.callback).onFail(IRongCoreEnum.CoreErrorCode.IPC_DISCONNECT);
                        ipcCallbackProxy.callback = null;
                    }
                }
            });
        }
    }

    @Override // io.rong.imlib.ChannelClient
    @TrackPoint(tag = FwLog.DataBuriedTag.A_GET_BATCH_LOCAL_MSG)
    public void getBatchLocalMessages(final Conversation.ConversationType conversationType, final String targetId, final String channelId, final List<String> messageUIDs, final IRongCoreCallback.IGetMessagesByUIDsCallback callback) {
        HashMap map = new HashMap();
        map.put("conversationType", conversationType);
        map.put("targetId", targetId);
        map.put("channelId", channelId);
        map.put("uidList", messageUIDs);
        final IRongCoreCallback.IGetMessagesByUIDsCallback iGetMessagesByUIDsCallbackAdapter = DataBuriedHelper.adapter(callback, FwLog.DataBuriedTag.A_GET_BATCH_LOCAL_MSG, "io.rong.imlib.ChannelClientImpl", "getBatchLocalMessages", (Boolean) false, (Map<String, Object>) map, (Boolean) false);
        if (iGetMessagesByUIDsCallbackAdapter == null) {
            RLog.i(TAG, "getBatchLocalMessages: Callback is null");
            return;
        }
        if (LibParamsVerify.checkInvalid(LibParamsVerify.checkInit(), iGetMessagesByUIDsCallbackAdapter)) {
            return;
        }
        IRongCoreEnum.CoreErrorCode coreErrorCodeCheckConversationIdentifier = LibParamsVerify.checkConversationIdentifier(conversationType, targetId, channelId);
        if (LibParamsVerify.checkInvalid(coreErrorCodeCheckConversationIdentifier)) {
            iGetMessagesByUIDsCallbackAdapter.onError(coreErrorCodeCheckConversationIdentifier);
            return;
        }
        if (conversationType != Conversation.ConversationType.PRIVATE && conversationType != Conversation.ConversationType.CHATROOM && conversationType != Conversation.ConversationType.GROUP && conversationType != Conversation.ConversationType.ULTRA_GROUP) {
            RLog.e(TAG, "getBatchLocalMessages: not support conversation type:" + conversationType);
            iGetMessagesByUIDsCallbackAdapter.onFail(IRongCoreEnum.CoreErrorCode.RC_INVALID_PARAMETER_CONVERSATION_TYPE);
            return;
        }
        if (messageUIDs == null || messageUIDs.size() > 20 || messageUIDs.isEmpty()) {
            RLog.e(TAG, "getBatchLocalMessages: count limit (0,20] !");
            iGetMessagesByUIDsCallbackAdapter.onFail(IRongCoreEnum.CoreErrorCode.RC_INVALID_PARAMETER_MESSAGE_LIST);
            return;
        }
        Iterator<String> it = messageUIDs.iterator();
        while (it.hasNext()) {
            if (TextUtils.isEmpty(it.next())) {
                RLog.e(TAG, "getBatchLocalMessages: UID can not be empty !");
                iGetMessagesByUIDsCallbackAdapter.onFail(IRongCoreEnum.CoreErrorCode.RC_INVALID_PARAMETER_MESSAGE_LIST);
                return;
            }
        }
        final HashSet hashSet = new HashSet(messageUIDs);
        final IRongCoreCallback.ResultCallback<List<Message>> resultCallback = new IRongCoreCallback.ResultCallback<List<Message>>() { // from class: io.rong.imlib.ChannelClientImpl.135
            @Override // io.rong.imlib.IRongCoreCallback.ResultCallback
            public void onSuccess(final List<Message> messages) {
                Iterator<Message> it2 = messages.iterator();
                while (it2.hasNext()) {
                    hashSet.remove(it2.next().getUId());
                }
                ChannelClientImpl.this.runOnUiThreadSafety(new Runnable() { // from class: io.rong.imlib.ChannelClientImpl.135.1
                    @Override // java.lang.Runnable
                    public void run() {
                        if (iGetMessagesByUIDsCallbackAdapter != null) {
                            iGetMessagesByUIDsCallbackAdapter.onSuccess(messages, new ArrayList(hashSet));
                        }
                    }
                });
            }

            @Override // io.rong.imlib.IRongCoreCallback.ResultCallback
            public void onError(final IRongCoreEnum.CoreErrorCode errorCode) {
                ChannelClientImpl.this.runOnUiThreadSafety(new Runnable() { // from class: io.rong.imlib.ChannelClientImpl.135.2
                    @Override // java.lang.Runnable
                    public void run() {
                        iGetMessagesByUIDsCallbackAdapter.onError(errorCode);
                    }
                });
            }
        };
        runOnWorkThreadForIpc(new IIpcAction() { // from class: io.rong.imlib.ChannelClientImpl.136
            @Override // io.rong.imlib.IIpcAction
            public void onAction(IHandler iHandler) throws Exception {
                iHandler.getBatchLocalMessage(conversationType.getValue(), targetId, channelId, messageUIDs, new ProgressResultCallback(resultCallback));
            }

            @Override // io.rong.imlib.IIpcAction
            public void onIpcError(IRongCoreEnum.CoreErrorCode errorCode) {
                RLog.e(ChannelClientImpl.TAG, "getBatchLocalMessages" + errorCode);
                resultCallback.onFail(IRongCoreEnum.CoreErrorCode.IPC_DISCONNECT);
            }
        });
    }

    public static class StringCallback extends IStringCallback.Stub {
        private IRongCoreCallback.ResultCallback<String> callback;

        StringCallback(IRongCoreCallback.ResultCallback<String> callback) {
            this.callback = callback;
        }

        @Override // io.rong.imlib.IStringCallback
        public void onComplete(String result) {
            IRongCoreCallback.ResultCallback<String> resultCallback = this.callback;
            if (resultCallback != null) {
                resultCallback.onCallback(result);
            }
        }

        @Override // io.rong.imlib.IStringCallback
        public void onFailure(int coreErrorCode) {
            IRongCoreCallback.ResultCallback<String> resultCallback = this.callback;
            if (resultCallback != null) {
                resultCallback.onFail(coreErrorCode);
            }
        }
    }

    public static class IntegerCallback extends IIntegerCallback.Stub {
        private IRongCoreCallback.ResultCallback<Integer> callback;

        IntegerCallback(IRongCoreCallback.ResultCallback<Integer> callback) {
            this.callback = callback;
        }

        @Override // io.rong.imlib.IIntegerCallback
        public void onComplete(int result) {
            IRongCoreCallback.ResultCallback<Integer> resultCallback = this.callback;
            if (resultCallback != null) {
                resultCallback.onCallback(Integer.valueOf(result));
            }
        }

        @Override // io.rong.imlib.IIntegerCallback
        public void onFailure(int coreErrorCode) {
            IRongCoreCallback.ResultCallback<Integer> resultCallback = this.callback;
            if (resultCallback != null) {
                resultCallback.onFail(coreErrorCode);
            }
        }
    }

    public static class BooleanCallback extends IBooleanCallback.Stub {
        private IRongCoreCallback.OperationCallback callback;
        private IRongCoreEnum.CoreErrorCode callbackErrorCode;
        private IRongCoreCallback.ResultCallback<Boolean> resultCallback;

        BooleanCallback(IRongCoreCallback.OperationCallback callback, IRongCoreEnum.CoreErrorCode errorCode) {
            IRongCoreEnum.CoreErrorCode coreErrorCode = IRongCoreEnum.CoreErrorCode.UNKNOWN;
            this.callback = callback;
            this.callbackErrorCode = errorCode;
        }

        BooleanCallback(IRongCoreCallback.OperationCallback callback) {
            this.callbackErrorCode = IRongCoreEnum.CoreErrorCode.UNKNOWN;
            this.callback = callback;
        }

        BooleanCallback(IRongCoreCallback.ResultCallback<Boolean> resultCallback) {
            this.callbackErrorCode = IRongCoreEnum.CoreErrorCode.UNKNOWN;
            this.resultCallback = resultCallback;
        }

        @Override // io.rong.imlib.IBooleanCallback
        public void onComplete(boolean result) {
            if (result) {
                IRongCoreCallback.OperationCallback operationCallback = this.callback;
                if (operationCallback != null) {
                    operationCallback.onCallback();
                }
            } else {
                IRongCoreCallback.OperationCallback operationCallback2 = this.callback;
                if (operationCallback2 != null) {
                    operationCallback2.onFail(this.callbackErrorCode.getValue());
                }
            }
            IRongCoreCallback.ResultCallback<Boolean> resultCallback = this.resultCallback;
            if (resultCallback != null) {
                resultCallback.onCallback(Boolean.valueOf(result));
            }
        }

        @Override // io.rong.imlib.IBooleanCallback
        public void onFailure(int coreErrorCode) {
            IRongCoreCallback.OperationCallback operationCallback = this.callback;
            if (operationCallback != null) {
                operationCallback.onFail(coreErrorCode);
            }
            IRongCoreCallback.ResultCallback<Boolean> resultCallback = this.resultCallback;
            if (resultCallback != null) {
                resultCallback.onFail(coreErrorCode);
            }
        }
    }

    public static class ResultCallback<T> extends IResultCallback.Stub {
        private IRongCoreCallback.ResultCallback<T> callback;

        ResultCallback(IRongCoreCallback.ResultCallback<T> callback) {
            this.callback = callback;
        }

        @Override // io.rong.imlib.IResultCallback
        public void onComplete(RemoteModelWrap remoteModelWrap) {
            IRongCoreCallback.ResultCallback<T> resultCallback = this.callback;
            if (resultCallback != null) {
                resultCallback.onCallback(remoteModelWrap.getContent());
            }
        }

        @Override // io.rong.imlib.IResultCallback
        public void onFailure(int coreErrorCode) {
            IRongCoreCallback.ResultCallback<T> resultCallback = this.callback;
            if (resultCallback != null) {
                resultCallback.onFail(coreErrorCode);
            }
        }
    }

    public static class ProgressResultCallback<T> extends IProgressResultCallback.Stub {
        private IRongCoreCallback.ResultCallback<List<T>> callback;
        protected final List<T> result = new ArrayList();

        ProgressResultCallback(IRongCoreCallback.ResultCallback<List<T>> callback) {
            this.callback = callback;
        }

        @Override // io.rong.imlib.IProgressResultCallback
        public void onNext(List model) {
            this.result.addAll(model);
        }

        public void onComplete() {
            List<T> listFilterDestructionMessage = ChannelClientImpl.getInstanceForInterior().filterDestructionMessage(this.result);
            IRongCoreCallback.ResultCallback<List<T>> resultCallback = this.callback;
            if (resultCallback != null) {
                resultCallback.onCallback(listFilterDestructionMessage);
            }
        }

        @Override // io.rong.imlib.IProgressResultCallback
        public void onFailure(int coreErrorCode) {
            IRongCoreCallback.ResultCallback<List<T>> resultCallback = this.callback;
            if (resultCallback != null) {
                resultCallback.onFail(coreErrorCode);
            }
        }

        public IRongCoreCallback.ResultCallback<List<T>> getCallback() {
            return this.callback;
        }

        public List<T> getResult() {
            return this.result;
        }
    }

    public static class ProgressExResultCallback<T, V> extends IProgressExResultCallback.Stub {
        private IRongCoreCallback.ExResultCallback<List<T>, V> callback;
        protected final List<T> result = new ArrayList();

        ProgressExResultCallback(IRongCoreCallback.ExResultCallback<List<T>, V> callback) {
            this.callback = callback;
        }

        @Override // io.rong.imlib.IProgressExResultCallback
        public void onNext(List model) {
            this.result.addAll(model);
        }

        /* JADX WARN: Multi-variable type inference failed */
        @Override // io.rong.imlib.IProgressExResultCallback
        public void onComplete(Map map) throws RemoteException {
            List<T> listFilterDestructionMessage = ChannelClientImpl.getInstanceForInterior().filterDestructionMessage(this.result);
            if (this.callback != null) {
                if (map != null && !map.isEmpty()) {
                    this.callback.onCallback(listFilterDestructionMessage, map.get("totalCount"));
                } else {
                    this.callback.onCallback(listFilterDestructionMessage, 0);
                }
            }
        }

        @Override // io.rong.imlib.IProgressExResultCallback
        public void onFailure(int coreErrorCode) {
            IRongCoreCallback.ExResultCallback<List<T>, V> exResultCallback = this.callback;
            if (exResultCallback != null) {
                exResultCallback.onFail(coreErrorCode);
            }
        }

        public IRongCoreCallback.ExResultCallback<List<T>, V> getCallback() {
            return this.callback;
        }

        public List<T> getResult() {
            return this.result;
        }
    }

    /* JADX INFO: Access modifiers changed from: private */
    public void runOnWorkThreadOnly(Runnable runnable) {
        RongCoreClientImpl.getInstanceForInterior().runOnWorkThreadOnly(runnable);
    }

    /* JADX INFO: Access modifiers changed from: private */
    public void runOnWorkThreadForIpc(IIpcAction action) {
        RongCoreClientImpl.getInstanceForInterior().runOnWorkThreadForIpc(action);
    }

    private void runOnCurrentThreadForIpc(IIpcAction action) {
        RongCoreClientImpl.getInstanceForInterior().runOnCurrentThreadForIpc(action);
    }

    /* JADX INFO: Access modifiers changed from: private */
    public void runOnUiThreadSafety(Runnable runnable) {
        RongCoreClientImpl.getInstanceForInterior().runOnUiThreadSafety(runnable);
    }

    /* JADX INFO: Access modifiers changed from: private */
    public MessageTagInfo getMessageTagInfo(MessageContent messageContent) {
        return RongCoreClientImpl.getInstanceForInterior().getMessageTagInfo(messageContent);
    }

    public static String printUid(Collection<String> list) {
        if (list == null) {
            return "";
        }
        StringBuilder sb = new StringBuilder();
        Iterator<String> it = list.iterator();
        while (it.hasNext()) {
            sb.append(it.next()).append(RtsLogConst.COMMA);
        }
        if (sb.length() > 0) {
            return sb.substring(0, sb.length() - 1);
        }
        return sb.toString();
    }

    String printMsgUid(List<Message> list) {
        if (list == null) {
            return "";
        }
        StringBuilder sb = new StringBuilder();
        Iterator<Message> it = list.iterator();
        while (it.hasNext()) {
            sb.append(it.next().getUId()).append(RtsLogConst.COMMA);
        }
        if (sb.length() > 0) {
            return sb.substring(0, sb.length() - 1);
        }
        return sb.toString();
    }

    private String printKey(Map<String, String> map) {
        if (map == null || map.isEmpty()) {
            return "";
        }
        StringBuilder sb = new StringBuilder();
        Iterator<Map.Entry<String, String>> it = map.entrySet().iterator();
        while (it.hasNext()) {
            sb.append(it.next().getKey());
            sb.append(RtsLogConst.COMMA);
        }
        if (sb.length() > 0) {
            return sb.substring(0, sb.length() - 1);
        }
        return sb.toString();
    }

    private String printConversationIdentifier(List<ConversationIdentifier> list) {
        if (list == null || list.isEmpty()) {
            return "";
        }
        StringBuilder sb = new StringBuilder();
        Iterator<ConversationIdentifier> it = list.iterator();
        while (it.hasNext()) {
            ConversationIdentifier next = it.next();
            sb.append(next != null ? next.toString() : "item_null");
            sb.append(RtsLogConst.COMMA);
        }
        if (sb.length() > 0) {
            return sb.substring(0, sb.length() - 1);
        }
        return sb.toString();
    }
}
