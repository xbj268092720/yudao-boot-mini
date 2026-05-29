package io.rong.imlib;

import android.content.Context;
import android.net.Uri;
import android.os.Build;
import android.os.Parcelable;
import android.os.RemoteException;
import android.os.SystemClock;
import android.text.TextUtils;
import android.util.Log;
import com.alibaba.sdk.android.oss.signer.SignParameters;
import com.alipay.sdk.m.y.o;
import com.dtf.toyger.base.face.ToygerFaceService;
import com.google.gson.JsonElement;
import com.google.gson.JsonParser;
import com.mobile.auth.gatewayauth.Constant;
import com.nirvana.tools.logger.cache.db.DBHelpTool;
import com.tencent.mm.opensdk.constants.ConstantsAPI;
import faceverify.a0;
import io.rong.common.AudioInfoUtils;
import io.rong.common.CollectionUtils;
import io.rong.common.DataConvert;
import io.rong.common.FileUtils;
import io.rong.common.JSONUtils;
import io.rong.common.LibStorageUtils;
import io.rong.common.fwlog.FwLog;
import io.rong.common.rlog.IRealTimeLogListener;
import io.rong.common.rlog.RLog;
import io.rong.common.utils.SessionUtils;
import io.rong.imlib.IProgressResultCallback;
import io.rong.imlib.IRongCoreEnum;
import io.rong.imlib.IRongCoreListener;
import io.rong.imlib.MessageModifyInfo;
import io.rong.imlib.NativeClient;
import io.rong.imlib.NativeObject;
import io.rong.imlib.cloudcontroller.CloudController;
import io.rong.imlib.common.DeviceUtils;
import io.rong.imlib.common.NetUtils;
import io.rong.imlib.common.RongLibConst;
import io.rong.imlib.common.SavePathUtils;
import io.rong.imlib.common.SharedPreferencesUtils;
import io.rong.imlib.filetransfer.FtConst;
import io.rong.imlib.filetransfer.FtUtilities;
import io.rong.imlib.filetransfer.download.MediaDownloadEngine;
import io.rong.imlib.filetransfer.sse.SSECallback;
import io.rong.imlib.filetransfer.sse.SSECommon;
import io.rong.imlib.filetransfer.sse.SSEDataModel;
import io.rong.imlib.filetransfer.sse.SSEEventType;
import io.rong.imlib.filetransfer.sse.SSEManager;
import io.rong.imlib.filetransfer.upload.FilePlatformInfo;
import io.rong.imlib.filetransfer.upload.MediaUploadEngine;
import io.rong.imlib.model.ChangedChannelInfo;
import io.rong.imlib.model.ChangedUserGroupInfo;
import io.rong.imlib.model.ClearMessageOption;
import io.rong.imlib.model.ConnectOption;
import io.rong.imlib.model.Conversation;
import io.rong.imlib.model.ConversationIdentifier;
import io.rong.imlib.model.ConversationStatus;
import io.rong.imlib.model.ConversationTagInfo;
import io.rong.imlib.model.ConversationTopOption;
import io.rong.imlib.model.ConversationUnreadInfo;
import io.rong.imlib.model.ConversationsContainingRobotsOption;
import io.rong.imlib.model.CustomMessageInfo;
import io.rong.imlib.model.DataManagementInfo;
import io.rong.imlib.model.DirectionType;
import io.rong.imlib.model.EditedMessageDraft;
import io.rong.imlib.model.FilterRobotType;
import io.rong.imlib.model.FollowInfo;
import io.rong.imlib.model.FriendApplicationInfo;
import io.rong.imlib.model.FriendApplicationStatus;
import io.rong.imlib.model.FriendApplicationType;
import io.rong.imlib.model.FriendInfo;
import io.rong.imlib.model.FriendRelationInfo;
import io.rong.imlib.model.FriendRelationType;
import io.rong.imlib.model.GetGroupMembersOption;
import io.rong.imlib.model.GroupApplicationDirection;
import io.rong.imlib.model.GroupApplicationInfo;
import io.rong.imlib.model.GroupApplicationStatus;
import io.rong.imlib.model.GroupApplicationType;
import io.rong.imlib.model.GroupInfo;
import io.rong.imlib.model.GroupInfoKeys;
import io.rong.imlib.model.GroupInviteHandlePermission;
import io.rong.imlib.model.GroupJoinPermission;
import io.rong.imlib.model.GroupMemberInfo;
import io.rong.imlib.model.GroupMemberInfoEditPermission;
import io.rong.imlib.model.GroupMemberRole;
import io.rong.imlib.model.GroupMessageReader;
import io.rong.imlib.model.GroupOperation;
import io.rong.imlib.model.GroupOperationPermission;
import io.rong.imlib.model.GroupOperationType;
import io.rong.imlib.model.GroupStatus;
import io.rong.imlib.model.InitOption;
import io.rong.imlib.model.Message;
import io.rong.imlib.model.MessageConfig;
import io.rong.imlib.model.MessageContent;
import io.rong.imlib.model.MessageIdentifier;
import io.rong.imlib.model.MessagePushConfig;
import io.rong.imlib.model.MessageResult;
import io.rong.imlib.model.PagingQueryOption;
import io.rong.imlib.model.Platform;
import io.rong.imlib.model.PlatformOnlineStatus;
import io.rong.imlib.model.PrivateMessageDeliverInfo;
import io.rong.imlib.model.QuitGroupConfig;
import io.rong.imlib.model.RCEncryptedSession;
import io.rong.imlib.model.ReadReceiptInfo;
import io.rong.imlib.model.ReadReceiptInfoV4;
import io.rong.imlib.model.ReadReceiptInfoV5;
import io.rong.imlib.model.ReadReceiptResponseV5;
import io.rong.imlib.model.ReadReceiptUser;
import io.rong.imlib.model.ReadReceiptUsersOption;
import io.rong.imlib.model.ReadReceiptUsersResult;
import io.rong.imlib.model.RecallMsgInfo;
import io.rong.imlib.model.RemoteHistoryMsgOption;
import io.rong.imlib.model.RemoteModelWrap;
import io.rong.imlib.model.RobotInfo;
import io.rong.imlib.model.SearchConversationResult;
import io.rong.imlib.model.SendMessageOption;
import io.rong.imlib.model.SpeechToTextInfo;
import io.rong.imlib.model.StreamMessageChunkInfo;
import io.rong.imlib.model.SubscribeEvent;
import io.rong.imlib.model.SubscribeEventRequest;
import io.rong.imlib.model.SubscribeInfoEvent;
import io.rong.imlib.model.SubscribeUserOnlineStatus;
import io.rong.imlib.model.TagInfo;
import io.rong.imlib.model.TranslateInfo;
import io.rong.imlib.model.TranslateItem;
import io.rong.imlib.model.TranslateMessageParam;
import io.rong.imlib.model.TranslateMessagesParams;
import io.rong.imlib.model.TranslateTextParam;
import io.rong.imlib.model.TranslateTextsParams;
import io.rong.imlib.model.UltraGroupTypingStatusInfo;
import io.rong.imlib.model.UnknownMessage;
import io.rong.imlib.model.UserProfile;
import io.rong.imlib.model.UserProfileKeys;
import io.rong.imlib.navigation.NavigationCacheHelper;
import io.rong.imlib.navigation.NavigationClient;
import io.rong.imlib.navigation.NetDetection;
import io.rong.imlib.navigation.ServerAddressData;
import io.rong.imlib.navigation.SlowTaskConfig;
import io.rong.imlib.params.ConversationBatchDeletionParams;
import io.rong.imlib.params.ConversationFilter;
import io.rong.imlib.params.ConversationListOption;
import io.rong.imlib.params.ConversationTypeFilter;
import io.rong.imlib.params.GetUnreadMentionMeConversationListParams;
import io.rong.imlib.params.RefreshReferenceMessageParams;
import io.rong.imlib.params.SearchMessageParams;
import io.rong.imlib.params.StreamMessageRequestParams;
import io.rong.imlib.stats.QAStatisticsHelper;
import io.rong.imlib.stats.StatsDataManager;
import io.rong.imlib.thread.IAction;
import io.rong.imlib.thread.LogThreadPool;
import io.rong.imlib.thread.ProtocolReceiveMessageThreadPool;
import io.rong.imlib.thread.ProtocolSingleThreadPool;
import io.rong.imlib.thread.UploadThreadPool;
import io.rong.imlib.thread.WorkThreadPool;
import io.rong.imlib.url.StaticConfigManager;
import io.rong.message.DefaultMessageHandler;
import io.rong.message.DeliverMessage;
import io.rong.message.FileMessage;
import io.rong.message.GIFMessage;
import io.rong.message.GroupDeliverReportMessage;
import io.rong.message.HQVoiceMessage;
import io.rong.message.ImageMessage;
import io.rong.message.MediaMessageContent;
import io.rong.message.MessageExpansionMessage;
import io.rong.message.MessageHandler;
import io.rong.message.RecallNotificationMessage;
import io.rong.message.ReferenceMessage;
import io.rong.message.SightMessage;
import io.rong.message.StreamMessage;
import io.rong.message.TextMessage;
import io.rong.message.VoiceMessage;
import io.rong.message.custommessage.CustomMediaMessageContent;
import io.rong.message.custommessage.CustomMessageContent;
import io.rong.message.custommessage.CustomMessageType;
import io.rong.message.custommessage.ICustomMessageContent;
import io.rong.rtlog.upload.RtLogUploadManager;
import io.rong.rtslog.RtsLogUploadManager;
import java.io.File;
import java.lang.reflect.Constructor;
import java.lang.reflect.Field;
import java.lang.reflect.InvocationTargetException;
import java.nio.charset.StandardCharsets;
import java.util.ArrayList;
import java.util.Arrays;
import java.util.Collections;
import java.util.Date;
import java.util.HashMap;
import java.util.HashSet;
import java.util.Iterator;
import java.util.List;
import java.util.Map;
import java.util.Set;
import java.util.TreeSet;
import java.util.concurrent.ConcurrentHashMap;
import java.util.concurrent.CountDownLatch;
import java.util.concurrent.ThreadFactory;
import java.util.regex.Pattern;
import org.json.JSONException;
import org.json.JSONObject;

/* loaded from: classes2.dex */
public final class NativeClient {
    private static final String ABNORMAL_CONVERSATION_TYPE_TARGET_ID = "Abnormal conversationType or targetId parameter。";
    private static final int CHANNEL_ID_MAX_LENGTH = 20;
    private static final String CONVERSATION_NOTIFICATION_OR_TARGET_ID_PARA_ABNORMAL = "The conversationType, notificationStatus or targetId parameter is abnormal。";
    private static final String CONVERSATION_OBJECT_NAME_OR_TARGET_ID_PARA_ABNORMAL = "ConversationTypes, objectName or targetId arguments are abnormal。";
    private static final String CONVERSATION_OR_TARGET_ID_PARA_ABNORMAL = "ConversationTypes or targetId arguments are abnormal。";
    private static final String CONVERSATION_PARA_ABNORMAL = "ConversationTypes parameter abnormal。";
    private static final String DOWNLOAD = "download";
    private static final String DOWNLOAD_MEDIA_FILE_KEYS = "type|user_stop|size|fileUri|duration|code";
    private static final String DOWNLOAD_MEDIA_KEYS = "type|media_type|user_stop|size|fileUri|duration|code";
    private static final String EDITED_MESSAGE_DRAFT_DRAFT_KEY = "content";
    private static final String EDITED_MESSAGE_DRAFT_KEY = "edited_message_draft";
    private static final String EDITED_MESSAGE_DRAFT_MSG_UID_KEY = "msg_uid";
    private static final int EXPANSION_MAX_COUNT = 300;
    private static final int EXPANSION_SINGLE_MAX_COUNT = 20;
    private static final int MAX_SIZE_OF_MESSAGE_CONTENT = 512000;
    private static final int MAX_SIZE_OF_PAGE = 10;
    private static final int MESSAGE_NUMBER_OF_ONE_BATCH = 20;
    private static final String MSG_TYPE = "msg_type";
    private static final String MSG_TYPE_STACKS = "msg_type|stacks";
    private static final String NOT_INIT_YET = "NativeClient has not been initialized yet!";
    private static final String PARA_ABNORMAL = "Parameter abnormal。";
    private static final String REASON = "reason:";
    private static final String TAG = "NativeClient";
    private static Context mContext;
    private String appKey;
    private String curUserId;
    private HashMap<String, Long> dbLastModified;
    private String dbPath;
    private String deviceId;
    private ConcurrentHashMap<String, IMLibExtensionModuleIPC> extensionModuleMap;
    private long foregroundTimeMillis;
    private Set<String> mCmdObjectNameSet;
    private NativeObject.ConversationStatusListener mConversationStatusListener;
    private HashMap<String, Constructor<? extends MessageContent>> mCustomMessageContentConstructorMap;
    private long mDeltaTime;
    private long mDeltaTimeCacheTimeMillis;
    private final Set<String> mDownloadingFilePaths;
    private String mFileServer;
    private IFriendEventListener mFriendEventListener;
    private IGroupEventListener mGroupEventListener;
    private boolean mIsBackupDb;
    private OnReceiveMessageListener mMessageListener;
    private IMessageModifiedListener mMessageModifiedListener;
    private IMessageReadReceiptV5Listener mMessageReadReceiptV5Listener;
    private NativeObject.ConversationStatusListener mNativeConversationStatusListener;
    private NativeObject.EntrustGroupListener mNativeEntrustGroupListener;
    private NativeObject.FriendEventListener mNativeFriendEventListener;
    private NativeObject.ReceiveMessageListener mNativeMessageListener;
    private PushNotificationListener mNativePushNotificationListener;
    private NativeObject.RTConversationListener mNativeRTCConversationListener;
    private NativeObject.RTCHeartbeatListener mNativeRTCHeartbeatListener;
    private NativeObject.ReceiveUltraGroupEventListener mNativeReceiveUltraGroupEventListener;
    private NativeObject.RobotEventListener mNativeRobotEventListener;
    private NativeObject.GetSearchableWordListener mNativeSearchableWordListener;
    private NativeObject.SubscribeEventListener mNativeSubscribeEventListener;
    private NativeObject.TranslateEventListener mNativeTranslateListener;
    private NativeObject.UserProfileListener mNativeUserProfileListener;
    private IOnSubscribeEventListener mOnSubscribeEventListener;
    private PushNotificationListener mPushNotificationListener;
    NativeObject.RCJLogListener mRCJLogListener;
    private NativeObject.RTCHeartbeatListener mRTCHeartbeatListener;
    private NativeObject.RTConversationListener mRTConversationListener;
    private NativeObject.ReadReceiptListener mReadReceiptListener;
    private NativeObject.ReceiveUltraGroupEventListener mReceiveUltraGroupEventListener;
    private HashMap<String, CustomMessageInfo> mRegCustomCache;
    private IRobotEventListener mRobotEventListener;
    private ISpeechToTextListener mSpeechToTextListener;
    private IStreamMessageRequestEventListener mStreamMessageListener;
    private final ConcurrentHashMap<String, Message> mStreamMsgMap;
    private ITranslateListener mTranslateListener;
    private IUserSettingsListener mUserSettingsListener;
    private HashMap<String, Constructor<? extends MessageContent>> messageContentConstructorMap;
    private IMessageDeliverListener messageDeliverListener;
    private IMessageExpansionListener messageExpansionListener;
    private MessageHandlerInterceptor messageHandlerInterceptor;
    private HashMap<String, MessageHandler> messageHandlerMap;
    private IPCMessageInterceptor messageInterceptor;
    private volatile boolean messageSyncCompleted;
    private volatile boolean modifiedMessageSyncCompleted;
    private final NativeObject nativeObj;
    private List<OnReceiveMessageListener> receiveMessageListenerList;
    private List<String> unknownMessageTypeList;

    interface GetBatchRemoteUltraGroupMessageCallback {
        void onError(int errorCode);

        void onSuccess(List<Message> matchedMsgList, List<Message> notMatchedMsgList);
    }

    public interface GetNotificationQuietHoursCallback {
        void onError(int code);

        void onSuccess(String start, int min, String timeZone, int level);
    }

    public interface ICodeListener {
        void onChanged(int code);
    }

    public interface IConnectResultCallback<T> extends IResultCallback<T> {
        void OnDatabaseOpened(int code, boolean recreate);
    }

    public interface IDownloadMediaFileCallback<T> extends IDownloadMediaMessageCallback<T> {
        void onFileNameChanged(String newFileName);
    }

    public interface IDownloadMediaMessageCallback<T> {
        void onCanceled();

        void onError(int code);

        void onProgress(int progress);

        void onSuccess(T t);
    }

    public interface IPCMessageInterceptor {
        Message onReceiveMessageBeforeDB(Message message);

        Message onSendMessageAfterDB(Message message);

        Message onUploadMediaMessage(Message message);
    }

    public interface IRTCSignalingCallback {
        void OnError(int code);

        void OnSuccess(byte[] buffer);
    }

    public interface IRemoteMessageResultCallback<T, K, M> {
        void onError(int code);

        void onSuccess(T t, K k, M m);
    }

    public interface IResultCallback<T> {
        void onError(int code);

        void onSuccess(T t);
    }

    public interface IResultCallbackEx<T, K> {
        void onError(int code);

        void onSuccess(T t, K k);
    }

    public interface IResultProgressCallback<T> {
        void onCanceled(int messageId);

        void onError(int code);

        void onProgress(int progress);

        void onSuccess(T t);
    }

    public interface ISendMediaMessageCallback<T> {
        void onAttached(T t);

        void onCanceled(T t);

        void onError(T t, int code);

        void onProgress(T t, int progress);

        void onSuccess(T t);
    }

    public interface ISendMessageCallback<T> {
        void onAttached(T t);

        void onError(T t, int code);

        void onSuccess(T t);
    }

    public interface MessageHandlerInterceptor {
        MessageHandler getMessageHandler(String objName);

        boolean intecept(String objName);
    }

    public interface OnReceiveMessageListener {
        void onOfflineMessageSyncCompleted();

        void onReceived(Message message, int left, boolean offline, boolean hasMsg, int cmdLeft);
    }

    public interface OperationCallback {
        void onError(int code);

        void onSuccess();
    }

    public interface PushNotificationListener {
        void OnGlobalAutoTranslateStateChanged(boolean enabled);

        void OnGlobalTranslateLanguageChanged(String language);

        void OnPushNotificationChanged(long version);

        void OnSettingSyncDone(int code);

        void OnTagChanged();
    }

    private String replaceNullStr(String string) {
        return string == null ? "" : string;
    }

    private NativeClient() {
        this.messageSyncCompleted = false;
        this.modifiedMessageSyncCompleted = false;
        this.mStreamMsgMap = new ConcurrentHashMap<>();
        this.mDownloadingFilePaths = Collections.synchronizedSet(new HashSet());
        this.mDeltaTime = 0L;
        this.mDeltaTimeCacheTimeMillis = 0L;
        this.dbLastModified = new HashMap<>();
        this.mRCJLogListener = null;
        this.nativeObj = new NativeObject();
        initNativeListener();
    }

    private void initNativeListener() {
        this.mNativeMessageListener = new NativeObject.ReceiveMessageListener() { // from class: io.rong.imlib.NativeClient.1
            @Override // io.rong.imlib.NativeObject.ReceiveMessageListener
            public void onReceived(final NativeObject.Message nativeMessage, final int left, final boolean offline, final boolean hasMsg, final int cmdLeft) {
                RLog.d(NativeClient.TAG, "onReceived onLine message: uid " + nativeMessage.getUId());
                ProtocolReceiveMessageThreadPool.getInstance().execute(new IAction() { // from class: io.rong.imlib.NativeClient.1.1
                    @Override // io.rong.imlib.thread.IAction
                    public void action() throws JSONException, IllegalAccessException, NoSuchFieldException, InstantiationException, IllegalArgumentException, InvocationTargetException {
                        OnReceiveMessageListener onReceiveMessageListener = NativeClient.this.mMessageListener;
                        if (onReceiveMessageListener != null) {
                            NativeClient.this.handleReceivedMessage(nativeMessage, left, offline, hasMsg, cmdLeft, onReceiveMessageListener);
                        }
                    }
                });
            }

            @Override // io.rong.imlib.NativeObject.ReceiveMessageListener
            public void onReceived(final NativeObject.Message[] nativeMessages, final boolean hasMsg, final int totalCmd) {
                RLog.d(NativeClient.TAG, "onReceived batch of messages.");
                ProtocolReceiveMessageThreadPool.getInstance().execute(new IAction() { // from class: io.rong.imlib.NativeClient.1.2
                    @Override // io.rong.imlib.thread.IAction
                    public void action() throws JSONException, IllegalAccessException, NoSuchFieldException, InstantiationException, IllegalArgumentException, InvocationTargetException {
                        OnReceiveMessageListener onReceiveMessageListener = NativeClient.this.mMessageListener;
                        if (onReceiveMessageListener != null) {
                            int length = nativeMessages.length;
                            int i = totalCmd;
                            if (length == 0 && !NativeClient.this.messageSyncCompleted) {
                                NativeClient.this.messageSyncCompleted(onReceiveMessageListener);
                                return;
                            }
                            int i2 = 0;
                            boolean z = false;
                            while (i2 < length) {
                                int i3 = (length - i2) - 1;
                                if (NativeClient.this.mCmdObjectNameSet.contains(nativeMessages[i2].getObjectName())) {
                                    i--;
                                }
                                int i4 = i;
                                NativeClient nativeClient = NativeClient.this;
                                NativeObject.Message message = nativeMessages[i2];
                                nativeClient.handleReceivedMessage(message, i3, message.isOffLine(), hasMsg, i4, onReceiveMessageListener);
                                if (!hasMsg && (i2 == length - 1 || !nativeMessages[i2 + 1].isOffLine())) {
                                    z = true;
                                }
                                if (z && !NativeClient.this.messageSyncCompleted) {
                                    NativeClient.this.messageSyncCompleted(onReceiveMessageListener);
                                }
                                i2++;
                                i = i4;
                            }
                        }
                    }
                });
            }

            @Override // io.rong.imlib.NativeObject.ReceiveMessageListener
            public void onExcluded(final String msgUid, final int count, final int type) {
                StatsDataManager.getInstance().recordMessageExcluded(msgUid, count, type);
            }

            @Override // io.rong.imlib.NativeObject.ReceiveMessageListener
            public void OnMessageUpdated(NativeObject.Message[] messages, boolean hasMsg, int type) {
                if (messages == null) {
                    return;
                }
                RLog.d(NativeClient.TAG, "OnMessageUpdated count: " + messages.length + " ,hasMsg: " + hasMsg + " ,type: " + type);
                try {
                    if (type == 1) {
                        NativeClient.this.handleMessageModified(messages, hasMsg);
                    } else if (type != 2) {
                    } else {
                        NativeClient.this.handleMessageModifiedWithRecallCmdMessage(messages);
                    }
                } catch (Exception e) {
                    RLog.e(NativeClient.TAG, "OnMessageUpdated type: " + type + ", ex: " + e.getMessage());
                }
            }
        };
        this.mNativeSearchableWordListener = new NativeObject.GetSearchableWordListener() { // from class: io.rong.imlib.NativeClient.2
            @Override // io.rong.imlib.NativeObject.GetSearchableWordListener
            public byte[] getSearchableWord(String objectName, byte[] content) throws IllegalAccessException, InstantiationException, IllegalArgumentException, InvocationTargetException {
                String searchableWord;
                MessageContent messageContentNewMessageContent = NativeClient.this.newMessageContent(objectName, content);
                if (!(messageContentNewMessageContent instanceof UnknownMessage)) {
                    searchableWord = NativeClient.getInstance().getSearchableWord(messageContentNewMessageContent);
                } else {
                    RLog.e(NativeClient.TAG, "result is UnknownMessage");
                    searchableWord = "";
                }
                return searchableWord.getBytes();
            }

            @Override // io.rong.imlib.NativeObject.GetSearchableWordListener
            public NativeObject.Message onEncryptedMessage(NativeObject.Message nativeMessage) throws JSONException, IllegalAccessException, NoSuchFieldException, InstantiationException, IllegalArgumentException, InvocationTargetException {
                if (nativeMessage == null) {
                    FwLog.write(2, 0, FwLog.LogTag.L_INTERCEPT_MSG_S.getTag(), "method|code|uid", "onEncryptedMessage", Integer.valueOf(IRongCoreEnum.CoreErrorCode.RC_MESSAGE_NULL_EXCEPTION.code), "nullNativeMessage");
                    return null;
                }
                Message messageConvertMessage = NativeClient.convertMessage(nativeMessage);
                messageConvertMessage.setContent(NativeClient.this.newMessageContent(nativeMessage.getObjectName(), nativeMessage.getContent()));
                Message messageOnReceiveMessageBeforeDB = NativeClient.this.messageInterceptor.onReceiveMessageBeforeDB(messageConvertMessage);
                if (messageOnReceiveMessageBeforeDB == null || messageOnReceiveMessageBeforeDB.getContent() == null) {
                    FwLog.write(3, 0, FwLog.LogTag.L_INTERCEPT_MSG_S.getTag(), "method|code|uid", "onReceiveMessageBeforeDB", Integer.valueOf(IRongCoreEnum.CoreErrorCode.RC_MESSAGE_NULL_EXCEPTION.code), nativeMessage.getUId());
                    return nativeMessage;
                }
                return NativeClient.this.transformMessage(messageOnReceiveMessageBeforeDB);
            }
        };
        this.mNativeRTCHeartbeatListener = new NativeObject.RTCHeartbeatListener() { // from class: io.rong.imlib.NativeClient.3
            @Override // io.rong.imlib.NativeObject.RTCHeartbeatListener
            public void OnRTCHeartbeat(int code, String roomId) {
                NativeObject.RTCHeartbeatListener rTCHeartbeatListener = NativeClient.this.mRTCHeartbeatListener;
                if (rTCHeartbeatListener != null) {
                    rTCHeartbeatListener.OnRTCHeartbeat(code, roomId);
                }
            }

            @Override // io.rong.imlib.NativeObject.RTCHeartbeatListener
            public void OnRTCHeartbeatSend(String roomId, int seqId) {
                NativeObject.RTCHeartbeatListener rTCHeartbeatListener = NativeClient.this.mRTCHeartbeatListener;
                if (rTCHeartbeatListener != null) {
                    rTCHeartbeatListener.OnRTCHeartbeatSend(roomId, seqId);
                }
            }

            @Override // io.rong.imlib.NativeObject.RTCHeartbeatListener
            public void OnRTCHeartbeatWithSeqId(int code, String roomId, int seqId, long version) {
                NativeObject.RTCHeartbeatListener rTCHeartbeatListener = NativeClient.this.mRTCHeartbeatListener;
                if (rTCHeartbeatListener != null) {
                    rTCHeartbeatListener.OnRTCHeartbeatWithSeqId(code, roomId, seqId, version);
                }
            }
        };
        this.mNativePushNotificationListener = new PushNotificationListener() { // from class: io.rong.imlib.NativeClient.4
            @Override // io.rong.imlib.NativeClient.PushNotificationListener
            public void OnPushNotificationChanged(long version) {
                PushNotificationListener pushNotificationListener = NativeClient.this.mPushNotificationListener;
                if (pushNotificationListener != null) {
                    pushNotificationListener.OnPushNotificationChanged(version);
                }
            }

            @Override // io.rong.imlib.NativeClient.PushNotificationListener
            public void OnTagChanged() {
                PushNotificationListener pushNotificationListener = NativeClient.this.mPushNotificationListener;
                if (pushNotificationListener != null) {
                    pushNotificationListener.OnTagChanged();
                }
            }

            @Override // io.rong.imlib.NativeClient.PushNotificationListener
            public void OnGlobalAutoTranslateStateChanged(boolean enabled) {
                ITranslateListener iTranslateListener = NativeClient.this.mTranslateListener;
                if (iTranslateListener != null) {
                    try {
                        iTranslateListener.onAutoTranslateStateDidChange(enabled);
                    } catch (RemoteException e) {
                        e.printStackTrace();
                    }
                }
            }

            @Override // io.rong.imlib.NativeClient.PushNotificationListener
            public void OnGlobalTranslateLanguageChanged(String language) {
                ITranslateListener iTranslateListener = NativeClient.this.mTranslateListener;
                if (iTranslateListener != null) {
                    try {
                        iTranslateListener.onTranslationLanguageDidChange(language);
                    } catch (RemoteException e) {
                        e.printStackTrace();
                    }
                }
            }

            @Override // io.rong.imlib.NativeClient.PushNotificationListener
            public void OnSettingSyncDone(int code) {
                if (NativeClient.this.mUserSettingsListener != null) {
                    try {
                        NativeClient.this.mUserSettingsListener.onUserSettingsSync(code);
                    } catch (RemoteException e) {
                        throw new RuntimeException(e);
                    }
                }
            }
        };
        this.mNativeConversationStatusListener = new NativeObject.ConversationStatusListener() { // from class: io.rong.imlib.NativeClient.5
            @Override // io.rong.imlib.NativeObject.ConversationStatusListener
            public void OnConversationUnreadChanged(NativeObject.Conversation[] conversations) {
            }

            @Override // io.rong.imlib.NativeObject.ConversationStatusListener
            public void OnConversationUnreadInfoSyncDone() {
            }

            @Override // io.rong.imlib.NativeObject.ConversationStatusListener
            public void OnStatusChanged(ConversationStatus[] conversationStatus) {
                NativeObject.ConversationStatusListener conversationStatusListener = NativeClient.this.mConversationStatusListener;
                if (conversationStatusListener != null) {
                    conversationStatusListener.OnStatusChanged(conversationStatus);
                }
            }

            @Override // io.rong.imlib.NativeObject.ConversationStatusListener
            public void OnConversationTagChanged() {
                NativeObject.ConversationStatusListener conversationStatusListener = NativeClient.this.mConversationStatusListener;
                if (conversationStatusListener != null) {
                    conversationStatusListener.OnConversationTagChanged();
                }
            }

            @Override // io.rong.imlib.NativeObject.ConversationStatusListener
            public void OnConversationReadTimeChanged(int conversationType, String targetId, String channelId, long readTime) {
                NativeObject.ConversationStatusListener conversationStatusListener = NativeClient.this.mConversationStatusListener;
                if (conversationStatusListener != null) {
                    conversationStatusListener.OnConversationReadTimeChanged(conversationType, targetId, channelId, readTime);
                }
            }

            @Override // io.rong.imlib.NativeObject.ConversationStatusListener
            public void OnStatusSyncDone(int code) {
                NativeObject.ConversationStatusListener conversationStatusListener = NativeClient.this.mConversationStatusListener;
                if (conversationStatusListener != null) {
                    conversationStatusListener.OnStatusSyncDone(code);
                }
            }
        };
        this.mNativeRTCConversationListener = new NativeObject.RTConversationListener() { // from class: io.rong.imlib.NativeClient.6
            @Override // io.rong.imlib.NativeObject.RTConversationListener
            public void OnConversationReceived() {
                NativeObject.RTConversationListener rTConversationListener = NativeClient.this.mRTConversationListener;
                if (rTConversationListener != null) {
                    rTConversationListener.OnConversationReceived();
                }
            }

            @Override // io.rong.imlib.NativeObject.RTConversationListener
            public void OnConversationPulled(int code) {
                NativeObject.RTConversationListener rTConversationListener = NativeClient.this.mRTConversationListener;
                if (rTConversationListener != null) {
                    rTConversationListener.OnConversationPulled(code);
                }
            }
        };
        this.mNativeReceiveUltraGroupEventListener = new NativeObject.ReceiveUltraGroupEventListener() { // from class: io.rong.imlib.NativeClient.7
            @Override // io.rong.imlib.NativeObject.ReceiveUltraGroupEventListener
            public void onUltraGroupReadTimeReceived(final String targetId, final String channelId, final long time) {
                ProtocolSingleThreadPool.getInstance().execute(new IAction() { // from class: io.rong.imlib.NativeClient.7.1
                    @Override // io.rong.imlib.thread.IAction
                    public void action() {
                        NativeObject.ReceiveUltraGroupEventListener receiveUltraGroupEventListener = NativeClient.this.mReceiveUltraGroupEventListener;
                        if (receiveUltraGroupEventListener != null) {
                            receiveUltraGroupEventListener.onUltraGroupReadTimeReceived(targetId, channelId, time);
                        }
                    }
                });
            }

            @Override // io.rong.imlib.NativeObject.ReceiveUltraGroupEventListener
            public void onUltraGroupUpdateExtraReceived(final NativeObject.Message[] messages) {
                ProtocolSingleThreadPool.getInstance().execute(new IAction() { // from class: io.rong.imlib.NativeClient.7.2
                    @Override // io.rong.imlib.thread.IAction
                    public void action() {
                        NativeObject.ReceiveUltraGroupEventListener receiveUltraGroupEventListener = NativeClient.this.mReceiveUltraGroupEventListener;
                        if (receiveUltraGroupEventListener != null) {
                            receiveUltraGroupEventListener.onUltraGroupUpdateExtraReceived(messages);
                        }
                    }
                });
            }

            @Override // io.rong.imlib.NativeObject.ReceiveUltraGroupEventListener
            public void onUltraGroupModifyMsgReceived(final NativeObject.Message[] messages) {
                ProtocolSingleThreadPool.getInstance().execute(new IAction() { // from class: io.rong.imlib.NativeClient.7.3
                    @Override // io.rong.imlib.thread.IAction
                    public void action() {
                        NativeObject.ReceiveUltraGroupEventListener receiveUltraGroupEventListener = NativeClient.this.mReceiveUltraGroupEventListener;
                        if (receiveUltraGroupEventListener != null) {
                            receiveUltraGroupEventListener.onUltraGroupModifyMsgReceived(messages);
                        }
                    }
                });
            }

            @Override // io.rong.imlib.NativeObject.ReceiveUltraGroupEventListener
            public void onUltraGroupRecallMsgReceived(final RecallMsgInfo[] recallMsgInfos) {
                ProtocolSingleThreadPool.getInstance().execute(new IAction() { // from class: io.rong.imlib.NativeClient.7.4
                    @Override // io.rong.imlib.thread.IAction
                    public void action() {
                        NativeObject.ReceiveUltraGroupEventListener receiveUltraGroupEventListener = NativeClient.this.mReceiveUltraGroupEventListener;
                        if (receiveUltraGroupEventListener != null) {
                            receiveUltraGroupEventListener.onUltraGroupRecallMsgReceived(recallMsgInfos);
                        }
                    }
                });
            }

            @Override // io.rong.imlib.NativeObject.ReceiveUltraGroupEventListener
            public void onUltraGroupTypingStatusChanged(final UltraGroupTypingStatusInfo[] infoList) {
                ProtocolSingleThreadPool.getInstance().execute(new IAction() { // from class: io.rong.imlib.NativeClient.7.5
                    @Override // io.rong.imlib.thread.IAction
                    public void action() {
                        NativeObject.ReceiveUltraGroupEventListener receiveUltraGroupEventListener = NativeClient.this.mReceiveUltraGroupEventListener;
                        if (receiveUltraGroupEventListener != null) {
                            receiveUltraGroupEventListener.onUltraGroupTypingStatusChanged(infoList);
                        }
                    }
                });
            }

            @Override // io.rong.imlib.NativeObject.ReceiveUltraGroupEventListener
            public void onUltraGroupChannelChanged(final ChangedChannelInfo[] changedChannelInfos) {
                ProtocolSingleThreadPool.getInstance().execute(new IAction() { // from class: io.rong.imlib.NativeClient.7.6
                    @Override // io.rong.imlib.thread.IAction
                    public void action() {
                        NativeObject.ReceiveUltraGroupEventListener receiveUltraGroupEventListener = NativeClient.this.mReceiveUltraGroupEventListener;
                        if (receiveUltraGroupEventListener != null) {
                            receiveUltraGroupEventListener.onUltraGroupChannelChanged(changedChannelInfos);
                        }
                    }
                });
            }

            @Override // io.rong.imlib.NativeObject.ReceiveUltraGroupEventListener
            public void onUltraGroupSessionReceived(final long time) {
                ProtocolSingleThreadPool.getInstance().execute(new IAction() { // from class: io.rong.imlib.NativeClient.7.7
                    @Override // io.rong.imlib.thread.IAction
                    public void action() {
                        NativeObject.ReceiveUltraGroupEventListener receiveUltraGroupEventListener = NativeClient.this.mReceiveUltraGroupEventListener;
                        if (receiveUltraGroupEventListener != null) {
                            receiveUltraGroupEventListener.onUltraGroupSessionReceived(time);
                        }
                    }
                });
            }

            @Override // io.rong.imlib.NativeObject.ReceiveUltraGroupEventListener
            public void onUltraGroupUserGroupEvent(final ChangedUserGroupInfo[] changedUserGroupInfos) {
                ProtocolSingleThreadPool.getInstance().execute(new IAction() { // from class: io.rong.imlib.NativeClient.7.8
                    @Override // io.rong.imlib.thread.IAction
                    public void action() {
                        NativeObject.ReceiveUltraGroupEventListener receiveUltraGroupEventListener = NativeClient.this.mReceiveUltraGroupEventListener;
                        if (receiveUltraGroupEventListener != null) {
                            receiveUltraGroupEventListener.onUltraGroupUserGroupEvent(changedUserGroupInfos);
                        }
                    }
                });
            }
        };
        this.mNativeSubscribeEventListener = new AnonymousClass8();
        this.mNativeUserProfileListener = new AnonymousClass9();
        this.mNativeEntrustGroupListener = new AnonymousClass10();
        this.mNativeFriendEventListener = new NativeObject.FriendEventListener() { // from class: io.rong.imlib.NativeClient.11
            @Override // io.rong.imlib.NativeObject.FriendEventListener
            public void OnFriendAdd(int directionType, String userId, String userName, String portrait, long operationTime) {
                Log.e(NativeClient.TAG, "EntrustFriend onFriendAdd:  directionType=" + directionType + "\n userId=" + userId + "\n userName=" + userName + "\n portrait=" + portrait + "\n operationTime=" + operationTime);
                if (NativeClient.this.mFriendEventListener == null) {
                    return;
                }
                try {
                    NativeClient.this.mFriendEventListener.onFriendAdd(directionType, userId, userName, portrait, operationTime);
                } catch (RemoteException e) {
                    e.printStackTrace();
                }
            }

            @Override // io.rong.imlib.NativeObject.FriendEventListener
            public void OnFriendDelete(int directionType, String[] userIds, long operationTime) {
                Log.e(NativeClient.TAG, "EntrustFriend onFriendDelete:  directionType=" + directionType + "\n userIds=" + Arrays.toString(userIds) + "\n operationTime=" + operationTime);
                if (NativeClient.this.mFriendEventListener == null) {
                    return;
                }
                try {
                    ArrayList arrayList = new ArrayList();
                    if (userIds != null) {
                        arrayList.addAll(Arrays.asList(userIds));
                    }
                    NativeClient.this.mFriendEventListener.onFriendDelete(directionType, arrayList, operationTime);
                } catch (RemoteException e) {
                    e.printStackTrace();
                }
            }

            @Override // io.rong.imlib.NativeObject.FriendEventListener
            public void OnFriendApplicationStatusChanged(String userId, int friendApplicationType, int friendApplicationStatus, int directionType, long operationTime, String extra) {
                Log.e(NativeClient.TAG, "EntrustFriend OnFriendApplicationStatusChanged:  userId=" + userId + "\n friendApplicationType=" + friendApplicationType + "\n friendApplicationStatus=" + friendApplicationStatus + "\n directionType=" + directionType + "\n extra=" + extra + "\n operationTime=" + operationTime);
                if (NativeClient.this.mFriendEventListener == null) {
                    return;
                }
                try {
                    NativeClient.this.mFriendEventListener.onFriendApplicationStatusChanged(userId, friendApplicationType, friendApplicationStatus, directionType, operationTime, extra);
                } catch (RemoteException e) {
                    e.printStackTrace();
                }
            }

            @Override // io.rong.imlib.NativeObject.FriendEventListener
            public void OnFriendsClearedFromServer(long operationTime) {
                Log.e(NativeClient.TAG, "EntrustFriend OnFriendsClearedFromServer:  operationTime=" + operationTime);
                if (NativeClient.this.mFriendEventListener == null) {
                    return;
                }
                try {
                    NativeClient.this.mFriendEventListener.onFriendCleared(operationTime);
                } catch (RemoteException e) {
                    e.printStackTrace();
                }
            }

            @Override // io.rong.imlib.NativeObject.FriendEventListener
            public void OnFriendInfoChangedSync(String userId, String remark, NativeObject.Profile[] extProfile, long operationTime) {
                Log.e(NativeClient.TAG, "EntrustFriend OnFriendInfoChangedSync:  userId=" + userId + "\n remark=" + remark + "\n operationTime=" + operationTime + "\n extProfile=" + Arrays.toString(extProfile));
                if (NativeClient.this.mFriendEventListener == null) {
                    return;
                }
                try {
                    NativeClient.this.mFriendEventListener.onFriendInfoChangedSync(userId, remark, NativeClient.this.convertProfileMap(extProfile), operationTime);
                } catch (RemoteException e) {
                    e.printStackTrace();
                }
            }
        };
        this.mReadReceiptListener = new NativeObject.ReadReceiptListener() { // from class: io.rong.imlib.NativeClient.12
            @Override // io.rong.imlib.NativeObject.ReadReceiptListener
            public void OnReadReceiptReceivedForMessages(NativeObject.ConversationIdentifier identifier, NativeObject.ReadReceiptInfo[] infos) {
                Log.e(NativeClient.TAG, "EntrustReadReceipt OnReadReceiptReceivedForMessages:  identifier=" + identifier + "\n infos=" + Arrays.toString(infos));
                if (NativeClient.this.mMessageReadReceiptV5Listener == null) {
                    return;
                }
                if (infos == null || infos.length == 0) {
                    RLog.e(NativeClient.TAG, "OnReadReceiptReceivedForMessages infos null");
                    return;
                }
                ArrayList arrayList = new ArrayList();
                for (NativeObject.ReadReceiptInfo readReceiptInfo : infos) {
                    ReadReceiptResponseV5 readReceiptResponseV5 = new ReadReceiptResponseV5();
                    readReceiptResponseV5.setIdentifier(ConversationIdentifier.obtain(Conversation.ConversationType.setValue(identifier.getType()), identifier.getTargetId(), identifier.getChannelId()));
                    readReceiptResponseV5.setMessageUId(readReceiptInfo.getMsgUid());
                    readReceiptResponseV5.setReadCount(readReceiptInfo.getReadCount());
                    readReceiptResponseV5.setUnreadCount(readReceiptInfo.getUnreadCount());
                    readReceiptResponseV5.setTotalCount(readReceiptInfo.getTotalCount());
                    readReceiptResponseV5.setUsers(NativeClient.this.getReadReceiptUsers(readReceiptInfo.getReadUsers()));
                    arrayList.add(readReceiptResponseV5);
                }
                try {
                    NativeClient.this.mMessageReadReceiptV5Listener.onMessageReceiptResponse(arrayList);
                } catch (RemoteException e) {
                    RLog.e(NativeClient.TAG, "EntrustReadReceipt OnReadReceiptReceivedForMessages error", e);
                }
            }
        };
        this.mNativeTranslateListener = new NativeObject.TranslateEventListener() { // from class: io.rong.imlib.NativeClient.13
            @Override // io.rong.imlib.NativeObject.TranslateEventListener
            public void OnTranslateCompleted(NativeObject.TranslateMessageResult[] translateResults) {
                ITranslateListener iTranslateListener = NativeClient.this.mTranslateListener;
                if (iTranslateListener == null || translateResults == null || translateResults.length <= 0) {
                    return;
                }
                ArrayList arrayList = new ArrayList();
                for (NativeObject.TranslateMessageResult translateMessageResult : translateResults) {
                    TranslateItem translateItem = new TranslateItem();
                    if (translateMessageResult.getMessageRecognitionIdentifier() != null) {
                        translateItem.setIdentifier(translateMessageResult.getMessageRecognitionIdentifier().getMessageUid());
                        translateItem.setFrom(TranslateItem.TranslateResultType.fromValue(translateMessageResult.getMessageRecognitionIdentifier().getInputSource()));
                    }
                    if (translateMessageResult.getTranslateResult() != null) {
                        TranslateInfo translateInfo = new TranslateInfo();
                        translateInfo.setTargetLanguage(translateMessageResult.getTranslateResult().getTargetLanguage());
                        translateInfo.setTranslatedText(translateMessageResult.getTranslateResult().getTranslatedText());
                        translateInfo.setStatus(TranslateInfo.TranslateStatus.fromValue(translateMessageResult.getTranslateResult().getTranslateStatus()));
                        translateItem.setTranslateInfo(translateInfo);
                    }
                    translateItem.setCode(IRongCoreEnum.CoreErrorCode.valueOf(translateMessageResult.getCode()));
                    arrayList.add(translateItem);
                }
                try {
                    iTranslateListener.onTranslationDidFinished(arrayList);
                } catch (Exception e) {
                    RLog.e(NativeClient.TAG, "OnTranslateCompleted callback error", e);
                }
            }
        };
        this.mNativeRobotEventListener = new NativeObject.RobotEventListener() { // from class: io.rong.imlib.NativeClient.14
            @Override // io.rong.imlib.NativeObject.RobotEventListener
            public void OnRobotSyncCompleted(int code, NativeObject.RobotInfo[] robots) {
                Log.e(NativeClient.TAG, "RobotEventListener code: " + code);
                if (NativeClient.this.mRobotEventListener == null) {
                    return;
                }
                ArrayList arrayList = new ArrayList();
                if (robots != null) {
                    for (NativeObject.RobotInfo robotInfo : robots) {
                        RobotInfo robotInfoConvert = NativeClient.this.convert(robotInfo);
                        if (robotInfoConvert != null) {
                            arrayList.add(robotInfoConvert);
                        }
                    }
                }
                try {
                    NativeClient.this.mRobotEventListener.onRobotSyncCompleted(code, arrayList);
                } catch (RemoteException e) {
                    Log.e(NativeClient.TAG, "RobotEventListener error", e);
                }
            }
        };
    }

    /* renamed from: io.rong.imlib.NativeClient$8, reason: invalid class name */
    class AnonymousClass8 implements NativeObject.SubscribeEventListener {
        AnonymousClass8() {
        }

        @Override // io.rong.imlib.NativeObject.SubscribeEventListener
        public void OnSubscribedEventChanged(final NativeObject.SubscribeEvent[] subscribeEvents) {
            ProtocolSingleThreadPool.getInstance().execute(new IAction() { // from class: io.rong.imlib.NativeClient$8$$ExternalSyntheticLambda3
                @Override // io.rong.imlib.thread.IAction
                public final void action() {
                    this.f$0.m411lambda$OnSubscribedEventChanged$0$iorongimlibNativeClient$8(subscribeEvents);
                }
            });
        }

        /* renamed from: lambda$OnSubscribedEventChanged$0$io-rong-imlib-NativeClient$8, reason: not valid java name */
        /* synthetic */ void m411lambda$OnSubscribedEventChanged$0$iorongimlibNativeClient$8(NativeObject.SubscribeEvent[] subscribeEventArr) {
            IOnSubscribeEventListener iOnSubscribeEventListener = NativeClient.this.mOnSubscribeEventListener;
            if (iOnSubscribeEventListener != null) {
                try {
                    iOnSubscribeEventListener.onEventChange(NativeClient.this.renderBatchSubscribeInfoEvent(subscribeEventArr, false));
                } catch (RemoteException e) {
                    e.printStackTrace();
                }
            }
        }

        @Override // io.rong.imlib.NativeObject.SubscribeEventListener
        public void OnOwnUserSubscriptionChangedOnOtherDevice(final NativeObject.SubscribeEvent[] subscribeEvents) {
            ProtocolSingleThreadPool.getInstance().execute(new IAction() { // from class: io.rong.imlib.NativeClient$8$$ExternalSyntheticLambda0
                @Override // io.rong.imlib.thread.IAction
                public final void action() {
                    this.f$0.m410x9cfa4c4(subscribeEvents);
                }
            });
        }

        /* renamed from: lambda$OnOwnUserSubscriptionChangedOnOtherDevice$1$io-rong-imlib-NativeClient$8, reason: not valid java name */
        /* synthetic */ void m410x9cfa4c4(NativeObject.SubscribeEvent[] subscribeEventArr) {
            IOnSubscribeEventListener iOnSubscribeEventListener = NativeClient.this.mOnSubscribeEventListener;
            if (iOnSubscribeEventListener != null) {
                ArrayList arrayList = new ArrayList();
                if (subscribeEventArr != null) {
                    for (NativeObject.SubscribeEvent subscribeEvent : subscribeEventArr) {
                        arrayList.add(new SubscribeEvent(subscribeEvent));
                    }
                }
                try {
                    iOnSubscribeEventListener.onSubscriptionChangedOnOtherDevices(arrayList);
                } catch (RemoteException e) {
                    e.printStackTrace();
                }
            }
        }

        @Override // io.rong.imlib.NativeObject.SubscribeEventListener
        public void OnUserRelationshipDetailSyncCompleted(final int subscribeType) {
            ProtocolSingleThreadPool.getInstance().execute(new IAction() { // from class: io.rong.imlib.NativeClient$8$$ExternalSyntheticLambda2
                @Override // io.rong.imlib.thread.IAction
                public final void action() {
                    this.f$0.m412x13e3fda8(subscribeType);
                }
            });
        }

        /* renamed from: lambda$OnUserRelationshipDetailSyncCompleted$2$io-rong-imlib-NativeClient$8, reason: not valid java name */
        /* synthetic */ void m412x13e3fda8(int i) {
            IOnSubscribeEventListener iOnSubscribeEventListener = NativeClient.this.mOnSubscribeEventListener;
            if (iOnSubscribeEventListener != null) {
                try {
                    iOnSubscribeEventListener.onSubscriptionDetailSyncCompleted(i);
                } catch (RemoteException e) {
                    e.printStackTrace();
                }
            }
        }

        @Override // io.rong.imlib.NativeObject.SubscribeEventListener
        public void OnUserRelationshipSyncCompleted() {
            ProtocolSingleThreadPool.getInstance().execute(new IAction() { // from class: io.rong.imlib.NativeClient$8$$ExternalSyntheticLambda1
                @Override // io.rong.imlib.thread.IAction
                public final void action() {
                    this.f$0.m413x74f97596();
                }
            });
        }

        /* renamed from: lambda$OnUserRelationshipSyncCompleted$3$io-rong-imlib-NativeClient$8, reason: not valid java name */
        /* synthetic */ void m413x74f97596() {
            IOnSubscribeEventListener iOnSubscribeEventListener = NativeClient.this.mOnSubscribeEventListener;
            if (iOnSubscribeEventListener != null) {
                try {
                    iOnSubscribeEventListener.onSubscriptionSyncCompleted();
                } catch (RemoteException e) {
                    e.printStackTrace();
                }
            }
        }
    }

    /* renamed from: io.rong.imlib.NativeClient$9, reason: invalid class name */
    class AnonymousClass9 implements NativeObject.UserProfileListener {
        AnonymousClass9() {
        }

        @Override // io.rong.imlib.NativeObject.UserProfileListener
        public void OnUserProfileSyncCompleted(final int subscribeType) {
            ProtocolSingleThreadPool.getInstance().execute(new IAction() { // from class: io.rong.imlib.NativeClient$9$$ExternalSyntheticLambda1
                @Override // io.rong.imlib.thread.IAction
                public final void action() {
                    this.f$0.m415lambda$OnUserProfileSyncCompleted$0$iorongimlibNativeClient$9(subscribeType);
                }
            });
        }

        /* renamed from: lambda$OnUserProfileSyncCompleted$0$io-rong-imlib-NativeClient$9, reason: not valid java name */
        /* synthetic */ void m415lambda$OnUserProfileSyncCompleted$0$iorongimlibNativeClient$9(int i) {
            IOnSubscribeEventListener iOnSubscribeEventListener = NativeClient.this.mOnSubscribeEventListener;
            if (iOnSubscribeEventListener != null) {
                try {
                    iOnSubscribeEventListener.onSubscriptionDetailSyncCompleted(i);
                } catch (RemoteException e) {
                    e.printStackTrace();
                }
            }
        }

        @Override // io.rong.imlib.NativeObject.UserProfileListener
        public void OnOwnUserProfileChangedOnOtherDevice(final NativeObject.UserProfile profile) {
            ProtocolSingleThreadPool.getInstance().execute(new IAction() { // from class: io.rong.imlib.NativeClient$9$$ExternalSyntheticLambda0
                @Override // io.rong.imlib.thread.IAction
                public final void action() {
                    this.f$0.m414x6e640103(profile);
                }
            });
        }

        /* renamed from: lambda$OnOwnUserProfileChangedOnOtherDevice$1$io-rong-imlib-NativeClient$9, reason: not valid java name */
        /* synthetic */ void m414x6e640103(NativeObject.UserProfile userProfile) {
            IOnSubscribeEventListener iOnSubscribeEventListener = NativeClient.this.mOnSubscribeEventListener;
            if (iOnSubscribeEventListener != null) {
                try {
                    iOnSubscribeEventListener.onEventChange(NativeClient.this.renderBatchSubscribeInfoEvent(userProfile));
                } catch (RemoteException e) {
                    e.printStackTrace();
                }
            }
        }
    }

    /* renamed from: io.rong.imlib.NativeClient$10, reason: invalid class name */
    class AnonymousClass10 implements NativeObject.EntrustGroupListener {
        AnonymousClass10() {
        }

        @Override // io.rong.imlib.NativeObject.EntrustGroupListener
        public void OnGroupOperationChanged(NativeObject.GroupMemberInfo nOperatorInfo, int operationType, long operationTime, NativeObject.GroupInfo nGroupInfo, NativeObject.GroupMemberInfo[] nMemberInfos) {
            Log.e(NativeClient.TAG, "EntrustGroup OnGroupOperationChanged:  operatorInfo=" + nOperatorInfo + "\n operationType=" + operationType + "\n operationTime=" + operationTime + "\n nGroupInfo=" + nGroupInfo + "\n nMemberInfos=" + Arrays.toString(nMemberInfos));
            if (NativeClient.this.mGroupEventListener == null) {
                return;
            }
            if (nGroupInfo == null) {
                RLog.e(NativeClient.TAG, "OnGroupOperationChanged nGroupInfo null");
                return;
            }
            try {
                NativeClient.this.mGroupEventListener.onGroupOperation(nGroupInfo.getGroupId(), NativeClient.this.convert(nOperatorInfo), operationType == GroupOperation.Create.ordinal() ? NativeClient.this.convert(nGroupInfo) : null, operationType, NativeClient.this.convert(nMemberInfos, new DataConvert() { // from class: io.rong.imlib.NativeClient$10$$ExternalSyntheticLambda0
                    @Override // io.rong.common.DataConvert
                    public final Object convert(Object obj) {
                        return this.f$0.m382lambda$OnGroupOperationChanged$0$iorongimlibNativeClient$10((NativeObject.GroupMemberInfo) obj);
                    }
                }), operationTime);
            } catch (RemoteException e) {
                e.printStackTrace();
            }
        }

        /* renamed from: lambda$OnGroupOperationChanged$0$io-rong-imlib-NativeClient$10, reason: not valid java name */
        /* synthetic */ GroupMemberInfo m382lambda$OnGroupOperationChanged$0$iorongimlibNativeClient$10(NativeObject.GroupMemberInfo groupMemberInfo) {
            return NativeClient.this.convert(groupMemberInfo);
        }

        @Override // io.rong.imlib.NativeObject.EntrustGroupListener
        public void OnGroupInfoChanged(int changeType, String groupId, NativeObject.GroupMemberInfo nOperatorInfo, NativeObject.GroupInfo fullGroupInfo, NativeObject.GroupInfo changeGroupInfo, long operationTime) {
            Log.e(NativeClient.TAG, "EntrustGroup OnGroupInfoChanged:  changeType=" + changeType + "\n nOperatorInfo=" + nOperatorInfo + "\n fullGroupInfo=" + fullGroupInfo + "\n changeGroupInfo=" + changeGroupInfo + "\n operationTime=" + operationTime);
            if (changeGroupInfo != null && changeType == 0) {
                ArrayList arrayList = new ArrayList();
                if (changeGroupInfo.getBaseInfo() != null) {
                    for (NativeObject.Profile profile : changeGroupInfo.getBaseInfo()) {
                        if (profile != null) {
                            arrayList.add(profile.getKey());
                        }
                    }
                }
                if (changeGroupInfo.getExtraInfo() != null && changeGroupInfo.getExtraInfo().length > 0) {
                    arrayList.add(GroupInfoKeys.EXT_PROFILE.getValue());
                }
                Log.e(NativeClient.TAG, "EntrustGroup OnGroupInfoChanged 2:  keys=" + arrayList);
            }
            if (NativeClient.this.mGroupEventListener == null) {
                return;
            }
            if (changeGroupInfo != null) {
                GroupInfo groupInfoConvert = NativeClient.this.convert(changeGroupInfo);
                if (changeType != 0) {
                    if (changeType == 2 || changeType == 3) {
                        try {
                            NativeClient.this.mGroupEventListener.onGroupRemarkChangedSync(groupInfoConvert.getGroupId(), changeType == 3 ? GroupOperationType.Remove.getValue() : GroupOperationType.Add.getValue(), groupInfoConvert.getRemark(), operationTime);
                            return;
                        } catch (RemoteException e) {
                            e.printStackTrace();
                            return;
                        }
                    }
                    RLog.e(NativeClient.TAG, "OnGroupInfoChanged unknown type " + changeType);
                    return;
                }
                GroupInfo groupInfoConvert2 = NativeClient.this.convert(fullGroupInfo);
                GroupMemberInfo groupMemberInfoConvert = NativeClient.this.convert(nOperatorInfo);
                ArrayList arrayList2 = new ArrayList();
                if (changeGroupInfo.getBaseInfo() != null) {
                    for (NativeObject.Profile profile2 : changeGroupInfo.getBaseInfo()) {
                        if (profile2 != null) {
                            arrayList2.add(profile2.getKey());
                        }
                    }
                }
                if (changeGroupInfo.getExtraInfo() != null && changeGroupInfo.getExtraInfo().length > 0) {
                    arrayList2.add(GroupInfoKeys.EXT_PROFILE.getValue());
                }
                try {
                    NativeClient.this.mGroupEventListener.onGroupInfoChanged(groupMemberInfoConvert, groupInfoConvert2, groupInfoConvert, arrayList2, operationTime);
                    return;
                } catch (RemoteException e2) {
                    e2.printStackTrace();
                    return;
                }
            }
            RLog.e(NativeClient.TAG, "OnGroupInfoChanged nGroupInfo null");
        }

        @Override // io.rong.imlib.NativeObject.EntrustGroupListener
        public void OnGroupMemberInfoChanged(String groupId, NativeObject.GroupMemberInfo nOperatorInfo, NativeObject.GroupMemberInfo nMemberInfo, long operationTime) {
            Log.e(NativeClient.TAG, "EntrustGroup OnGroupMemberInfoChanged:  groupId=" + groupId + "\n nOperatorInfo=" + nOperatorInfo + "\n nMemberInfo=" + nMemberInfo + "\n operationTime=" + operationTime);
            if (NativeClient.this.mGroupEventListener == null) {
                return;
            }
            try {
                NativeClient.this.mGroupEventListener.onGroupMemberInfoChanged(groupId, NativeClient.this.convert(nOperatorInfo), NativeClient.this.convert(nMemberInfo), operationTime);
            } catch (RemoteException e) {
                e.printStackTrace();
            }
        }

        @Override // io.rong.imlib.NativeObject.EntrustGroupListener
        public void OnGroupRequestChanged(int operationType, NativeObject.GroupInfo groupInfo, NativeObject.GroupRequestInfo requestInfo, long operationTime) {
            Log.e(NativeClient.TAG, "EntrustGroup OnGroupRequestChanged:  operationType=" + operationType + "\n requestInfo=" + requestInfo + "\n operationTime=" + operationTime);
            if (NativeClient.this.mGroupEventListener == null) {
                return;
            }
            if (requestInfo != null) {
                GroupApplicationInfo groupApplicationInfoConvert = NativeClient.this.convert(requestInfo);
                if (operationTime > groupApplicationInfoConvert.getOperationTime()) {
                    groupApplicationInfoConvert.setOperationTime(groupApplicationInfoConvert.getOperationTime());
                }
                try {
                    NativeClient.this.mGroupEventListener.onGroupApplicationEvent(groupApplicationInfoConvert);
                    return;
                } catch (RemoteException e) {
                    e.printStackTrace();
                    return;
                }
            }
            RLog.e(NativeClient.TAG, "OnGroupInfoChanged nGroupInfo null");
        }

        @Override // io.rong.imlib.NativeObject.EntrustGroupListener
        public void OnFavoriteMembersChanged(String groupId, int operationType, String[] userIds, long operationTime) {
            Log.e(NativeClient.TAG, "EntrustGroup OnFavoriteMembersChanged:  groupId=" + groupId + " operationType=" + operationType + " userIds=" + Arrays.toString(userIds) + " operationTime=" + operationTime);
            if (NativeClient.this.mGroupEventListener == null) {
                return;
            }
            ArrayList arrayList = new ArrayList();
            if (userIds != null) {
                arrayList.addAll(Arrays.asList(userIds));
            }
            try {
                NativeClient.this.mGroupEventListener.onGroupFollowsChangedSync(groupId, operationType, arrayList, operationTime);
            } catch (RemoteException e) {
                e.printStackTrace();
            }
        }
    }

    public static NativeClient getInstance() {
        return NativeClientHolder.client;
    }

    public static Context getApplicationContext() {
        return mContext;
    }

    public static ThreadFactory threadFactory(final String name, final boolean daemon) {
        return new ThreadFactory() { // from class: io.rong.imlib.NativeClient.15
            @Override // java.util.concurrent.ThreadFactory
            public Thread newThread(Runnable runnable) {
                Thread thread = new Thread(runnable, name);
                thread.setDaemon(daemon);
                return thread;
            }
        };
    }

    public void setIsInBackground(boolean isInBackground) {
        if (!isInBackground) {
            this.foregroundTimeMillis = System.currentTimeMillis();
        } else {
            this.foregroundTimeMillis = 0L;
        }
    }

    public NativeObject.Message transformMessage(Message msg) {
        NativeObject.Message message = new NativeObject.Message();
        message.setConversationType(msg.getConversationType().getValue());
        message.setTargetId(msg.getTargetId());
        message.setChannelId(msg.getChannelId());
        message.setMessageId(msg.getMessageId());
        message.setMessageDirection(!msg.getMessageDirection().equals(Message.MessageDirection.SEND));
        message.setSenderUserId(msg.getSenderUserId());
        message.setReadStatus(msg.getReceivedStatus().getFlag());
        message.setSentStatus(msg.getSentStatus().getValue());
        message.setReceivedTime(msg.getReceivedTime());
        message.setSentTime(msg.getSentTime());
        message.setReadTime(msg.getReadTime());
        message.setObjectName(msg.getObjectName());
        message.setUId(msg.getUId());
        message.setExtra(msg.getExtra());
        message.setExtSupport(msg.isCanIncludeExpansion());
        message.setExtMsg(JSONUtils.hashMapToJson(msg.getExpansion()));
        message.setContent(msg.getContent().encode());
        if (msg.getReadReceiptInfo() != null) {
            message.setReadReceiptInfo(msg.getReadReceiptInfo().toJSON().toString());
        }
        if (msg.getGroupReadReceiptInfoV2() != null) {
            message.setGroupReadReceiptInfoV2(msg.getGroupReadReceiptInfoV2().toJSON().toString());
        }
        if (msg.getMessageConfig() != null) {
            message.setDisableNotification(msg.getMessageConfig().isDisableNotification());
        }
        if (msg.getMessagePushConfig() != null) {
            message.setPushTitle(msg.getMessagePushConfig().getPushTitle());
            message.setPushContent(msg.getMessagePushConfig().getPushContent());
            message.setForcePushDetail(msg.getMessagePushConfig().isForceShowDetailContent());
            if (msg.getMessagePushConfig().getAndroidConfig() != null) {
                message.setPushId(msg.getMessagePushConfig().getAndroidConfig().getNotificationId());
            }
        }
        return message;
    }

    public void init(Context context, String appKey, String deviceId, RCConfiguration configuration, String soDir, boolean isBackupDb, boolean isSingleProcess) {
        RLog.d(TAG, "init: context = " + context + ", appKey = " + appKey + ", deviceId = " + deviceId + ", configuration = " + configuration + ", soDir = " + soDir);
        mContext = context;
        if (!isSingleProcess) {
            RCConfiguration.getInstance().init(context);
            RCConfiguration.getInstance().syncDataForIPC(configuration);
        }
        String appKey2 = NavigationCacheHelper.getAppKey(context);
        if (!TextUtils.isEmpty(appKey2) && !appKey2.equals(appKey)) {
            NavigationCacheHelper.clearCache(context);
        }
        this.appKey = appKey;
        this.deviceId = deviceId;
        this.nativeObj.init(context, soDir);
        this.messageHandlerMap = new HashMap<>();
        this.messageContentConstructorMap = new HashMap<>();
        this.extensionModuleMap = new ConcurrentHashMap<>(8);
        this.mCmdObjectNameSet = new TreeSet();
        this.receiveMessageListenerList = new ArrayList(8);
        this.unknownMessageTypeList = new ArrayList();
        this.mRegCustomCache = new HashMap<>();
        this.mCustomMessageContentConstructorMap = new HashMap<>();
        this.mIsBackupDb = isBackupDb;
        SharedPreferencesUtils.init(mContext);
        this.dbPath = getFile().getPath();
        int iInitClient = this.nativeObj.InitClient(appKey, context.getPackageName(), deviceId, this.dbPath, RongCoreClient.getVersion(), SessionUtils.getSessionId());
        QAStatisticsHelper.INSTANCE.init(context);
        NavigationClient.getInstance().init(context);
        ConnectionService.getInstance().initService(mContext, this.nativeObj, appKey);
        HeartBeatManager.getInstance().init(this.nativeObj, configuration);
        setEnvInfo(mContext);
        this.nativeObj.RegisterEncryptMessage(this.messageInterceptor != null);
        this.nativeObj.SetRealTimeLogListener(new IRealTimeLogListener() { // from class: io.rong.imlib.NativeClient.16
            @Override // io.rong.common.rlog.IRealTimeLogListener
            public void OnLogUpload(final String data) {
                ProtocolSingleThreadPool.getInstance().execute(new IAction() { // from class: io.rong.imlib.NativeClient.16.1
                    @Override // io.rong.imlib.thread.IAction
                    public void action() {
                        try {
                            NativeClient.this.entryAction(new JsonParser().parse(data).getAsJsonObject().entrySet());
                        } catch (Exception e) {
                            RLog.e("OnLogUpload", "json error:" + data, e);
                        }
                    }
                });
            }
        });
        NavigationClient.getInstance().setNaviUpdateListener(new NavigationClient.NaviUpdateListener() { // from class: io.rong.imlib.NativeClient.17
            @Override // io.rong.imlib.navigation.NavigationClient.NaviUpdateListener
            public void onNaviUpdate() {
                RtLogUploadManager.getInstance().updateTimingUploadConfig(NavigationClient.getInstance().getUploadLogConfigInfo(NativeClient.mContext));
                RtsLogUploadManager.getInstance().updateRtsConfig(NavigationClient.getInstance().getUploadLogConfigInfo(NativeClient.mContext));
            }
        });
        FwLog.write(4, 0, FwLog.LogTag.L_INIT_O.getTag(), "appkey|deviceId|dbPath|initResult", appKey, deviceId, this.dbPath, Integer.valueOf(iInitClient));
        StaticConfigManager.getInstance().update(context, appKey);
    }

    protected void setInitOption(InitOption initOption) {
        if (initOption == null) {
            return;
        }
        if (!TextUtils.isEmpty(initOption.getCloudControlServer())) {
            CloudController.configureServerUrl(initOption.getCloudControlServer());
        }
        CloudController.configureAppKey(mContext, this.appKey);
        if (!TextUtils.isEmpty(initOption.getFileServer())) {
            this.mFileServer = initOption.getFileServer();
        }
        enableCreateEmptyTopConversation(initOption.isEnableSyncEmptyTopConversation());
    }

    /* JADX INFO: Access modifiers changed from: private */
    public void entryAction(Set<Map.Entry<String, JsonElement>> entries) {
        for (Map.Entry<String, JsonElement> entry : entries) {
            String key = entry.getKey();
            if (key.equals(DBHelpTool.RecordEntry.COLUMN_NAME_LEVEL)) {
                int asInt = entry.getValue().getAsInt();
                if (asInt >= 0 && asInt <= 6) {
                    RLog.setLogLevel(asInt, false);
                }
            } else {
                key.equals(a0.KEY_UPLOAD_CONFIG);
            }
        }
    }

    private File getFile() {
        File filesDir = mContext.getFilesDir();
        if (filesDir != null && filesDir.exists()) {
            return filesDir;
        }
        if (filesDir == null) {
            return mContext.getDir("rcdb", 0);
        }
        if (filesDir.mkdirs()) {
            return filesDir;
        }
        RLog.e(TAG, "Created folders UnSuccessfully");
        return filesDir;
    }

    public NativeObject getNativeObj() {
        return this.nativeObj;
    }

    public void initAppendixModule() {
        RtLogUploadManager.getInstance().init(mContext, RongCoreClient.getVersion(), this.deviceId, this.appKey);
        RtsLogUploadManager.getInstance().init(mContext, RongCoreClient.getVersion(), this.deviceId, this.appKey);
    }

    public void registerMessageType(Class<? extends MessageContent> msgType) throws NoSuchMethodException, SecurityException {
        try {
            MessageTag messageTag = (MessageTag) msgType.getAnnotation(MessageTag.class);
            if (messageTag != null) {
                String strValue = messageTag.value();
                Constructor<? extends MessageContent> declaredConstructor = msgType.getDeclaredConstructor(byte[].class);
                this.messageHandlerMap.put(strValue, messageTag.messageHandler().getConstructor(Context.class).newInstance(mContext));
                this.messageContentConstructorMap.put(strValue, declaredConstructor);
                registerMessageType(strValue, messageTag.flag());
            } else {
                FwLog.write(2, 0, FwLog.LogTag.L_REGTYPE_E.getTag(), MSG_TYPE, msgType.getName());
            }
        } catch (Exception e) {
            FwLog.write(2, 0, FwLog.LogTag.L_REGTYPE_E.getTag(), MSG_TYPE_STACKS + msgType.getName(), Arrays.toString(e.getStackTrace()));
        } catch (IncompatibleClassChangeError e2) {
            FwLog.write(2, 0, FwLog.LogTag.L_REGTYPE_E.getTag(), MSG_TYPE_STACKS + msgType.getName(), Arrays.toString(e2.getStackTrace()));
        }
    }

    private void registerMessageType(String objName, int flag) {
        if (!this.nativeObj.isSoLoadFinished()) {
            RLog.e(TAG, "Not call init, or so file load failed.");
            return;
        }
        if (flag == 16) {
            flag = 0;
        }
        this.nativeObj.RegisterMessageType(objName, flag);
    }

    public void registerCustomMessageType(List<CustomMessageInfo> list) {
        Constructor<? extends MessageContent> constructor;
        if (!this.nativeObj.isSoLoadFinished()) {
            RLog.e(TAG, "Not call init, or so file load failed.");
            return;
        }
        if (list == null || list.isEmpty()) {
            RLog.e(TAG, "registerCustomMessageType CustomMessageInfo list error.");
            return;
        }
        ArrayList arrayList = new ArrayList();
        Iterator<CustomMessageInfo> it = list.iterator();
        while (true) {
            if (!it.hasNext()) {
                break;
            }
            CustomMessageInfo next = it.next();
            if (next != null && !TextUtils.isEmpty(next.value()) && (constructor = getConstructor(next)) != null) {
                this.mRegCustomCache.put(next.value(), next);
                this.mCustomMessageContentConstructorMap.put(next.value(), constructor);
                NativeObject.Conversation conversation = new NativeObject.Conversation();
                conversation.setTargetId(next.value());
                int iFlag = next.flag();
                conversation.setConversationType((iFlag & 16) != 16 ? iFlag : 0);
                arrayList.add(conversation);
            }
        }
        if (arrayList.isEmpty()) {
            return;
        }
        this.nativeObj.RegisterMessage((NativeObject.Conversation[]) arrayList.toArray(new NativeObject.Conversation[0]));
    }

    public void registerMessageType(List<Class<? extends MessageContent>> msgTypeList) throws NoSuchMethodException, SecurityException {
        if (!this.nativeObj.isSoLoadFinished()) {
            RLog.e(TAG, "Not call init, or so file load failed.");
            return;
        }
        if (msgTypeList == null || msgTypeList.isEmpty()) {
            return;
        }
        ArrayList arrayList = new ArrayList();
        for (Class<? extends MessageContent> cls : msgTypeList) {
            if (cls != null) {
                try {
                    MessageTag messageTag = (MessageTag) cls.getAnnotation(MessageTag.class);
                    if (messageTag != null && !TextUtils.isEmpty(messageTag.value())) {
                        String strValue = messageTag.value();
                        Constructor<? extends MessageContent> declaredConstructor = cls.getDeclaredConstructor(byte[].class);
                        this.messageHandlerMap.put(strValue, messageTag.messageHandler().getConstructor(Context.class).newInstance(mContext));
                        this.messageContentConstructorMap.put(strValue, declaredConstructor);
                        NativeObject.Conversation conversation = new NativeObject.Conversation();
                        conversation.setTargetId(strValue);
                        int iFlag = messageTag.flag();
                        if ((messageTag.flag() & 16) == 16) {
                            iFlag = 0;
                        }
                        conversation.setConversationType(iFlag);
                        arrayList.add(conversation);
                    } else {
                        FwLog.write(2, 0, FwLog.LogTag.L_REGTYPE_E.getTag(), MSG_TYPE, cls.getName());
                    }
                } catch (Exception e) {
                    FwLog.write(2, 0, FwLog.LogTag.L_REGTYPE_E.getTag(), MSG_TYPE_STACKS + cls.getName(), Arrays.toString(e.getStackTrace()));
                }
            }
        }
        if (arrayList.isEmpty()) {
            return;
        }
        this.nativeObj.RegisterMessage((NativeObject.Conversation[]) arrayList.toArray(new NativeObject.Conversation[0]));
    }

    void initIPCEnviroment(ConnectOption option, int status) {
        ConnectionService.getInstance().initIPCEnviroment(option, status);
    }

    void connect(final ConnectOption option, final boolean isReconnect, final boolean inForeground, final int rsn, final IConnectResultCallback<String> callback) {
        RtLogUploadManager.getInstance().startTimingUploadTask();
        this.nativeObj.RegisterEncryptMessage(this.messageInterceptor != null);
        ConnectionService.getInstance().connectWithOption(option, isReconnect, inForeground, rsn, this.mIsBackupDb, callback);
        CloudController.configureToken(option);
    }

    private void setEnvInfo(Context context) {
        if (!this.nativeObj.isSoLoadFinished()) {
            RLog.e(TAG, "Not call init, or so file load failed.");
            return;
        }
        String activeNetworkInfoTypeName = NetUtils.getActiveNetworkInfoTypeName(context);
        String telephonyNetworkOperator = DeviceUtils.getTelephonyNetworkOperator(context);
        String str = Build.MANUFACTURER;
        String str2 = Build.MODEL;
        this.nativeObj.SetDeviceInfo(str == null ? "" : str, str2 == null ? "" : str2, String.valueOf(Build.VERSION.SDK_INT), activeNetworkInfoTypeName, telephonyNetworkOperator);
    }

    public void disconnect() {
        disconnect(true, null);
    }

    public void disconnect(boolean isReceivePush, OperationCallback callback) {
        ConnectionService.getInstance().disconnectOnHandler(isReceivePush, true, callback);
    }

    public void getConversationList(String channelId, IProgressResultCallback callback) {
        getConversationList(new int[]{Conversation.ConversationType.PRIVATE.getValue(), Conversation.ConversationType.DISCUSSION.getValue(), Conversation.ConversationType.GROUP.getValue(), Conversation.ConversationType.SYSTEM.getValue()}, channelId, callback);
    }

    public void getConversationList(final int[] conversationTypeValues, final String channelId, final IProgressResultCallback callback) {
        if (!this.nativeObj.isSoLoadFinished()) {
            RLog.e(TAG, "Not call init, or so file load failed.");
            handleProgressResultCallbackFailure(IRongCoreEnum.CoreErrorCode.BIZ_ERROR_CLIENT_NOT_INIT.getValue(), callback);
        } else {
            WorkThreadPool.getInstance().execute(new IAction() { // from class: io.rong.imlib.NativeClient.18
                @Override // io.rong.imlib.thread.IAction
                public void action() {
                    NativeObject.Conversation[] conversationArrGetConversations;
                    try {
                        NativeObject.ConversationQueryParam[] conversationQueryParamArr = new NativeObject.ConversationQueryParam[conversationTypeValues.length];
                        for (int i = 0; i < conversationTypeValues.length; i++) {
                            NativeObject.ConversationQueryParam conversationQueryParam = new NativeObject.ConversationQueryParam();
                            conversationQueryParam.setConversationType(conversationTypeValues[i]);
                            String strDefaultChannelID = LibParamsVerify.defaultChannelID(conversationTypeValues[i], channelId);
                            conversationQueryParam.setChannelId(strDefaultChannelID);
                            conversationQueryParam.setChannelIdValid(!strDefaultChannelID.isEmpty());
                            conversationQueryParamArr[i] = conversationQueryParam;
                        }
                        conversationArrGetConversations = NativeClient.this.nativeObj.GetConversations(conversationQueryParamArr);
                    } catch (Exception e) {
                        RLog.e(NativeClient.TAG, "getConversationList Exception", e);
                        conversationArrGetConversations = null;
                    }
                    NativeClient.this.handleProgressResultCallbackComplete(NativeClient.this.renderBatchConversationsFromNative(conversationArrGetConversations), callback);
                }
            });
        }
    }

    /* JADX INFO: Access modifiers changed from: private */
    public List<Conversation> renderBatchConversationsFromNative(NativeObject.Conversation[] conversations) {
        if (conversations == null) {
            return Collections.emptyList();
        }
        ArrayList arrayList = new ArrayList();
        for (NativeObject.Conversation conversation : conversations) {
            if (conversation != null) {
                arrayList.add(renderConversationFromNative(conversation));
            }
        }
        return arrayList;
    }

    /* JADX INFO: Access modifiers changed from: private */
    public List<ConversationUnreadInfo> renderBatchConversationUnreadInfoFromNative(NativeObject.Conversation[] conversations) {
        ArrayList arrayList = new ArrayList();
        if (conversations == null) {
            return arrayList;
        }
        for (NativeObject.Conversation conversation : conversations) {
            if (conversation != null) {
                arrayList.add(renderConversationUnreadInfoFromNative(conversation));
            }
        }
        return arrayList;
    }

    /* JADX INFO: Access modifiers changed from: private */
    public Conversation renderConversationFromNative(NativeObject.Conversation conversation) {
        Conversation.ConversationNotificationStatus conversationNotificationStatus;
        Conversation conversation2 = new Conversation();
        conversation2.setTargetId(conversation.getTargetId());
        conversation2.setConversationTitle(conversation.getConversationTitle());
        conversation2.setUnreadMessageCount(conversation.getUnreadMessageCount());
        conversation2.setConversationType(Conversation.ConversationType.setValue(conversation.getConversationType()));
        conversation2.setChannelId(conversation.getChannelId());
        conversation2.setTop(conversation.isTop());
        conversation2.setTopForTag(conversation.isTopForTag());
        conversation2.setSenderUserName(conversation.getSenderName());
        conversation2.setDraft(conversation.getDraft());
        conversation2.setPortraitUrl(conversation.getPortraitUrl());
        if (conversation.getPushLevel() > 0) {
            conversationNotificationStatus = Conversation.ConversationNotificationStatus.DO_NOT_DISTURB;
        } else {
            conversationNotificationStatus = Conversation.ConversationNotificationStatus.NOTIFY;
        }
        conversation2.setNotificationStatus(conversationNotificationStatus);
        conversation2.setPushNotificationLevel(conversation.getPushLevel());
        conversation2.setMentionedCount(conversation.getMentionCount());
        conversation2.setMentionedMeCount(conversation.getMentionMeCount());
        conversation2.setChannelType(IRongCoreEnum.UltraGroupChannelType.valueOf(conversation.getChannelType()));
        conversation2.setFirstUnreadMsgSendTime(conversation.getFirstUnreadMsgSendTime());
        conversation2.setOperationTime(conversation.getLastTime());
        conversation2.setTranslateStrategy(IRongCoreEnum.TranslateStrategy.fromValue(conversation.getTranslateStrategy()));
        conversation2.setEditedMessageDraft(JSONUtils.metadataToJson(conversation.getMetadata()));
        conversation2.setIncludeRobot(conversation.isIncludeRobot());
        if (conversation.getEntrustInfo() != null) {
            DataManagementInfo dataManagementInfo = new DataManagementInfo();
            dataManagementInfo.setName(conversation.getEntrustInfo().getName());
            dataManagementInfo.setPortraitUri(conversation.getEntrustInfo().getPortraitUrl());
            conversation2.setDataMgmtInfo(dataManagementInfo);
        }
        renderConversationMessageFromNative(conversation2, conversation.getMessage());
        return conversation2;
    }

    private void renderConversationMessageFromNative(Conversation result, NativeObject.Message nativeMsg) {
        if (result == null || nativeMsg == null || TextUtils.isEmpty(nativeMsg.getObjectName())) {
            return;
        }
        result.setMessage(convertMessage(nativeMsg));
    }

    private ConversationUnreadInfo renderConversationUnreadInfoFromNative(NativeObject.Conversation conversation) {
        ConversationUnreadInfo conversationUnreadInfo = new ConversationUnreadInfo();
        conversationUnreadInfo.setType(Conversation.ConversationType.setValue(conversation.getConversationType()));
        conversationUnreadInfo.setTargetId(conversation.getTargetId());
        conversationUnreadInfo.setChannelId(conversation.getChannelId());
        conversationUnreadInfo.setUnreadMessageCount(conversation.getUnreadMessageCount());
        conversationUnreadInfo.setMentionedCount(conversation.getMentionCount());
        conversationUnreadInfo.setMentionedMeCount(conversation.getMentionMeCount());
        conversationUnreadInfo.setPushNotificationLevel(IRongCoreEnum.PushNotificationLevel.setValue(conversation.getPushLevel()));
        return conversationUnreadInfo;
    }

    /* JADX INFO: Access modifiers changed from: private */
    public <T, R> List<R> convert(T[] items, DataConvert<T, R> adapter) {
        R rConvert;
        ArrayList arrayList = new ArrayList();
        if (items != null && adapter != null) {
            for (T t : items) {
                if (t != null && (rConvert = adapter.convert(t)) != null) {
                    arrayList.add(rConvert);
                }
            }
        }
        return arrayList;
    }

    /* JADX INFO: Access modifiers changed from: private */
    public UserProfile convert(NativeObject.UserProfile userProfile) {
        UserProfile userProfile2 = new UserProfile();
        if (userProfile != null && !TextUtils.isEmpty(userProfile.getUserId())) {
            userProfile2.setUserId(userProfile.getUserId());
            if (userProfile.getUserProfile() != null && userProfile.getUserProfile().length > 0) {
                setUserProfileFromNative(userProfile.getUserProfile(), userProfile2);
            }
            userProfile2.setUserExtProfile(convertProfileMap(userProfile.getUserExtProfile()));
        }
        return userProfile2;
    }

    private void setUserProfileFromNative(NativeObject.Profile[] profiles, UserProfile userProfile) {
        if (profiles == null) {
            return;
        }
        for (NativeObject.Profile profile : profiles) {
            if (profile != null) {
                if (UserProfileKeys.NAME.equalsWithString(profile.getKey())) {
                    userProfile.setName(profile.getValue());
                } else if (UserProfileKeys.PORTRAIT_URI.equalsWithString(profile.getKey())) {
                    userProfile.setPortraitUri(profile.getValue());
                } else if (UserProfileKeys.UNIQUE_ID.equalsWithString(profile.getKey())) {
                    userProfile.setUniqueId(profile.getValue());
                } else if (UserProfileKeys.EMAIL.equalsWithString(profile.getKey())) {
                    userProfile.setEmail(profile.getValue());
                } else if (UserProfileKeys.BIRTHDAY.equalsWithString(profile.getKey())) {
                    userProfile.setBirthday(profile.getValue());
                } else if (UserProfileKeys.GENDER.equalsWithString(profile.getKey())) {
                    userProfile.setGender(safeToInt(profile.getValue()));
                } else if (UserProfileKeys.LOCATION.equalsWithString(profile.getKey())) {
                    userProfile.setLocation(profile.getValue());
                } else if (UserProfileKeys.ROLE.equalsWithString(profile.getKey())) {
                    userProfile.setRole(safeToInt(profile.getValue()));
                } else if (UserProfileKeys.LEVEL.equalsWithString(profile.getKey())) {
                    userProfile.setLevel(safeToInt(profile.getValue()));
                } else {
                    RLog.e(TAG, "transformUserProfileFromNative unknown key:" + profile.getKey());
                }
            }
        }
    }

    /* JADX INFO: Access modifiers changed from: private */
    public GroupInfo convert(NativeObject.GroupInfo nativeGroup) {
        if (nativeGroup == null || TextUtils.isEmpty(nativeGroup.getGroupId())) {
            return null;
        }
        GroupInfo groupInfo = new GroupInfo();
        groupInfo.setGroupId(nativeGroup.getGroupId());
        if (nativeGroup.getBaseInfo() != null && nativeGroup.getBaseInfo().length > 0) {
            setGroupInfoFromNative(nativeGroup.getBaseInfo(), groupInfo);
        }
        groupInfo.getProfile().clear();
        groupInfo.setExtProfile(convertProfileMap(nativeGroup.getExtraInfo()));
        groupInfo.setCreatorId(nativeGroup.getCreateUserId());
        groupInfo.setOwnerId(nativeGroup.getOwnerId());
        groupInfo.setCreateTime(nativeGroup.getCreateTime());
        groupInfo.setMembersCount(nativeGroup.getMemberCount());
        groupInfo.setRemark(nativeGroup.getRemark());
        groupInfo.setJoinedTime(nativeGroup.getJoinTime());
        groupInfo.setRole(GroupMemberRole.ordinalOf(nativeGroup.getRole()));
        groupInfo.setGroupStatus(GroupStatus.ordinalOf(nativeGroup.getGroupStatus()));
        groupInfo.setGroupStatusUpdateTime(nativeGroup.getGroupStatusUpdateTime());
        return groupInfo;
    }

    private void setGroupInfoFromNative(NativeObject.Profile[] profiles, GroupInfo groupInfo) {
        if (profiles == null) {
            return;
        }
        for (NativeObject.Profile profile : profiles) {
            if (profile != null) {
                if (GroupInfoKeys.NAME.equalsWithString(profile.getKey())) {
                    groupInfo.setGroupName(profile.getValue());
                } else if (GroupInfoKeys.PORTRAIT_URI.equalsWithString(profile.getKey())) {
                    groupInfo.setPortraitUri(profile.getValue());
                } else if (GroupInfoKeys.INTRODUCTION.equalsWithString(profile.getKey())) {
                    groupInfo.setIntroduction(profile.getValue());
                } else if (GroupInfoKeys.NOTICE.equalsWithString(profile.getKey())) {
                    groupInfo.setNotice(profile.getValue());
                } else if (GroupInfoKeys.JOIN_PERMISSION.equalsWithString(profile.getKey())) {
                    groupInfo.setJoinPermission(GroupJoinPermission.ordinalOf(safeToInt(profile.getValue())));
                } else if (GroupInfoKeys.REMOVE_MEMBER_PERMISSION.equalsWithString(profile.getKey())) {
                    groupInfo.setRemoveMemberPermission(GroupOperationPermission.ordinalOf(safeToInt(profile.getValue())));
                } else if (GroupInfoKeys.INVITE_PERMISSION.equalsWithString(profile.getKey())) {
                    groupInfo.setInvitePermission(GroupOperationPermission.ordinalOf(safeToInt(profile.getValue())));
                } else if (GroupInfoKeys.INVITE_HANDLE_PERMISSION.equalsWithString(profile.getKey())) {
                    groupInfo.setInviteHandlePermission(GroupInviteHandlePermission.ordinalOf(safeToInt(profile.getValue())));
                } else if (GroupInfoKeys.GROUP_INFO_EDIT_PERMISSION.equalsWithString(profile.getKey())) {
                    groupInfo.setGroupInfoEditPermission(GroupOperationPermission.ordinalOf(safeToInt(profile.getValue())));
                } else if (GroupInfoKeys.MEMBER_INFO_EDIT_PERMISSION.equalsWithString(profile.getKey())) {
                    groupInfo.setMemberInfoEditPermission(GroupMemberInfoEditPermission.ordinalOf(safeToInt(profile.getValue())));
                } else {
                    RLog.e(TAG, "transformUserProfileFromNative unknown key:" + profile.getKey());
                }
            }
        }
    }

    /* JADX INFO: Access modifiers changed from: private */
    public GroupMemberInfo convert(NativeObject.GroupMemberInfo nInfo) {
        if (nInfo == null || TextUtils.isEmpty(nInfo.getUserId())) {
            return null;
        }
        GroupMemberInfo groupMemberInfo = new GroupMemberInfo();
        groupMemberInfo.setUserId(nInfo.getUserId());
        groupMemberInfo.setName(nInfo.getNickname());
        groupMemberInfo.setPortraitUri(nInfo.getPortraitUrl());
        groupMemberInfo.setNickname(nInfo.getGroupNickname());
        groupMemberInfo.setExtra(nInfo.getExtra());
        groupMemberInfo.setRole(GroupMemberRole.ordinalOf(nInfo.getRole()));
        groupMemberInfo.setJoinedTime(nInfo.getJoinTime());
        groupMemberInfo.setRobot(nInfo.isRobot());
        return groupMemberInfo;
    }

    /* JADX INFO: Access modifiers changed from: private */
    public FollowInfo convertFollow(NativeObject.GroupMemberInfo nInfo) {
        FollowInfo followInfo = new FollowInfo();
        if (nInfo == null) {
            return followInfo;
        }
        followInfo.setUserId(nInfo.getUserId());
        followInfo.setTime(nInfo.getFollowTime());
        return followInfo;
    }

    /* JADX INFO: Access modifiers changed from: private */
    public GroupApplicationInfo convert(NativeObject.GroupRequestInfo nInfo) {
        if (nInfo == null || TextUtils.isEmpty(nInfo.getGroupId())) {
            return null;
        }
        GroupApplicationInfo groupApplicationInfo = new GroupApplicationInfo();
        groupApplicationInfo.setGroupId(nInfo.getGroupId());
        groupApplicationInfo.setJoinMemberInfo(convert(nInfo.getJoinUser()));
        groupApplicationInfo.setInviterInfo(convert(nInfo.getInviterUser()));
        groupApplicationInfo.setOperatorInfo(convert(nInfo.getApproverUser()));
        groupApplicationInfo.setStatus(GroupApplicationStatus.ordinalOf(nInfo.getStatus()));
        groupApplicationInfo.setDirection(GroupApplicationDirection.ordinalOf(nInfo.getDirection()));
        groupApplicationInfo.setType(GroupApplicationType.ordinalOf(nInfo.getType()));
        groupApplicationInfo.setOperationTime(nInfo.getOperateTime());
        groupApplicationInfo.setReason(nInfo.getRemark());
        return groupApplicationInfo;
    }

    /* JADX INFO: Access modifiers changed from: private */
    public FriendRelationInfo convert(NativeObject.FriendshipResult nInfo) {
        if (nInfo == null || TextUtils.isEmpty(nInfo.getUserId())) {
            return null;
        }
        FriendRelationInfo friendRelationInfo = new FriendRelationInfo();
        friendRelationInfo.setUserId(nInfo.getUserId());
        friendRelationInfo.setRelationType(FriendRelationType.ordinalOf(nInfo.getStatus()));
        return friendRelationInfo;
    }

    /* JADX INFO: Access modifiers changed from: private */
    /* renamed from: convert, reason: merged with bridge method [inline-methods] */
    public FriendInfo m320lambda$getFriends$43$iorongimlibNativeClient(NativeObject.FriendUserInfo nInfo) {
        if (nInfo == null || TextUtils.isEmpty(nInfo.getUserId())) {
            return null;
        }
        FriendInfo friendInfo = new FriendInfo();
        friendInfo.setUserId(nInfo.getUserId());
        friendInfo.setName(nInfo.getUserName());
        friendInfo.setPortraitUri(nInfo.getPortraitUrl());
        friendInfo.setRemark(nInfo.getRemark());
        friendInfo.setAddTime(nInfo.getAddTime());
        friendInfo.setDirectionType(DirectionType.valueOf(nInfo.getFriendType()));
        friendInfo.setExtProfile(convertProfileMap(nInfo.getExtProfiles()));
        return friendInfo;
    }

    /* JADX INFO: Access modifiers changed from: private */
    public FriendApplicationInfo convert(NativeObject.FriendRequestInfo nInfo) {
        if (nInfo == null || TextUtils.isEmpty(nInfo.getUserId())) {
            return null;
        }
        FriendApplicationInfo friendApplicationInfo = new FriendApplicationInfo();
        friendApplicationInfo.setUserId(nInfo.getUserId());
        friendApplicationInfo.setName(nInfo.getName());
        friendApplicationInfo.setPortraitUri(nInfo.getPortraitUrl());
        friendApplicationInfo.setApplicationType(FriendApplicationType.valueOf(nInfo.getFriendRequestType()));
        friendApplicationInfo.setApplicationStatus(FriendApplicationStatus.ordinalOf(nInfo.getRequestStatus()));
        friendApplicationInfo.setOperationTime(nInfo.getOperateTime());
        friendApplicationInfo.setExtra(nInfo.getExtra());
        return friendApplicationInfo;
    }

    /* JADX INFO: Access modifiers changed from: private */
    public RobotInfo convert(NativeObject.RobotInfo nInfo) {
        if (nInfo == null || TextUtils.isEmpty(nInfo.getId())) {
            return null;
        }
        RobotInfo robotInfo = new RobotInfo();
        robotInfo.setRobotId(nInfo.getId());
        robotInfo.setName(nInfo.getName());
        robotInfo.setPortraitUri(nInfo.getPortrait());
        robotInfo.setRobotType(nInfo.getType());
        if (!TextUtils.isEmpty(nInfo.getMetadata())) {
            robotInfo.setMetadata(JSONUtils.metadataJSONToMap(nInfo.getMetadata()));
        } else {
            robotInfo.setMetadata(new HashMap());
        }
        robotInfo.setCreateTime(nInfo.getCreateTime());
        robotInfo.setUpdateTime(nInfo.getUpdateTime());
        return robotInfo;
    }

    /* JADX INFO: Access modifiers changed from: private */
    public HashMap<String, String> convertProfileMap(NativeObject.Profile[] items) {
        if (items == null || items.length == 0) {
            return new HashMap<>();
        }
        HashMap<String, String> map = new HashMap<>();
        for (NativeObject.Profile profile : items) {
            if (profile != null) {
                map.put(profile.getKey(), profile.getValue());
            }
        }
        return map;
    }

    private NativeObject.Profile[] convertProfile(Map<String, String> map) {
        if (map == null || map.isEmpty()) {
            return new NativeObject.Profile[0];
        }
        ArrayList arrayList = new ArrayList();
        for (Map.Entry<String, String> entry : map.entrySet()) {
            if (entry != null) {
                arrayList.add(new NativeObject.Profile(entry.getKey(), entry.getValue()));
            }
        }
        return (NativeObject.Profile[]) arrayList.toArray(new NativeObject.Profile[0]);
    }

    /* JADX INFO: Access modifiers changed from: private */
    public List<SubscribeUserOnlineStatus> renderSubscribeUserOnlineStatus(NativeObject.SubscribeEvent[] items) {
        int i;
        int i2;
        ArrayList arrayList = new ArrayList();
        if (items == null) {
            return arrayList;
        }
        int length = items.length;
        int i3 = 0;
        while (i3 < length) {
            NativeObject.SubscribeEvent subscribeEvent = items[i3];
            if (subscribeEvent == null) {
                i = i3;
            } else {
                ArrayList arrayList2 = new ArrayList();
                NativeObject.SubscribeStatus[] details = subscribeEvent.getDetails();
                int length2 = details.length;
                int i4 = 0;
                boolean z = false;
                while (i4 < length2) {
                    NativeObject.SubscribeStatus subscribeStatus = details[i4];
                    if (subscribeStatus == null) {
                        i2 = i3;
                    } else {
                        boolean z2 = subscribeStatus.getChangeValue() == 1;
                        z = z2 || z;
                        i2 = i3;
                        arrayList2.add(new PlatformOnlineStatus(z2, Platform.valueOf(subscribeStatus.getPlatform()), subscribeStatus.getChangeTime()));
                    }
                    i4++;
                    i3 = i2;
                }
                i = i3;
                arrayList.add(new SubscribeUserOnlineStatus(subscribeEvent.getUserId(), arrayList2, z));
            }
            i3 = i + 1;
        }
        return arrayList;
    }

    /* JADX INFO: Access modifiers changed from: private */
    public List<SubscribeInfoEvent> renderBatchSubscribeInfoEvent(NativeObject.SubscribeEvent[] items, boolean complement) {
        ArrayList arrayList = new ArrayList();
        if (items == null) {
            return arrayList;
        }
        for (NativeObject.SubscribeEvent subscribeEvent : items) {
            if (subscribeEvent != null) {
                SubscribeInfoEvent subscribeInfoEvent = new SubscribeInfoEvent(subscribeEvent, complement);
                if (subscribeEvent.getProfile() != null && !TextUtils.isEmpty(subscribeEvent.getProfile().getUserId())) {
                    subscribeInfoEvent.setUserProfile(convert(subscribeEvent.getProfile()));
                }
                arrayList.add(subscribeInfoEvent);
            }
        }
        return arrayList;
    }

    /* JADX INFO: Access modifiers changed from: private */
    public List<SubscribeInfoEvent> renderBatchSubscribeInfoEvent(NativeObject.UserProfile item) {
        ArrayList arrayList = new ArrayList();
        if (item != null && !TextUtils.isEmpty(item.getUserId())) {
            arrayList.add(new SubscribeInfoEvent(convert(item)));
        }
        return arrayList;
    }

    private int safeToInt(String str) {
        if (TextUtils.isEmpty(str)) {
            return 0;
        }
        try {
            return Integer.parseInt(str);
        } catch (Exception unused) {
            return 0;
        }
    }

    private MessageContent renderMessageContent(String objectName, byte[] content, String contentRecognition, String convertExt, Message message) throws IllegalAccessException, InstantiationException, IllegalArgumentException, InvocationTargetException {
        MessageContent messageContentNewMessageContent = newMessageContent(objectName, content);
        if (messageContentNewMessageContent instanceof UnknownMessage) {
            return messageContentNewMessageContent;
        }
        if (messageContentNewMessageContent instanceof TextMessage) {
            ((TextMessage) messageContentNewMessageContent).setTranslateInfo(TextMessage.jsonToTranslateInfo(convertExt));
        } else {
            if (NavigationClient.getInstance().getAIBusinessTypeSub(mContext)) {
                if (messageContentNewMessageContent instanceof HQVoiceMessage) {
                    ((HQVoiceMessage) messageContentNewMessageContent).setSttInfo(HQVoiceMessage.jsonToSpeechToTextInfo(message.getUId(), contentRecognition));
                }
                if (messageContentNewMessageContent instanceof VoiceMessage) {
                    ((VoiceMessage) messageContentNewMessageContent).setSttInfo(VoiceMessage.jsonToSpeechToTextInfo(message.getUId(), contentRecognition));
                }
            }
            MessageHandler<? extends MessageContent> messageHandler = getMessageHandler(objectName);
            if (messageHandler != null) {
                messageHandler.decodeMessage(message, messageContentNewMessageContent);
            } else {
                RLog.e(TAG, "This message is not registered, please call the RegisterMessageType method to register。");
            }
        }
        return messageContentNewMessageContent;
    }

    public MessageContent newMessageContent(String objectName, byte[] content) throws IllegalAccessException, InstantiationException, IllegalArgumentException, InvocationTargetException {
        MessageContent messageContentNewInstance;
        Constructor<? extends MessageContent> constructor = this.mCustomMessageContentConstructorMap.get(objectName);
        if (constructor == null) {
            constructor = this.messageContentConstructorMap.get(objectName);
        }
        if (constructor == null || content == null) {
            if (!this.unknownMessageTypeList.contains(objectName)) {
                this.unknownMessageTypeList.add(objectName);
                FwLog.write(2, 0, FwLog.LogTag.L_DECODE_MSG_E.getTag(), MSG_TYPE, objectName);
            }
            UnknownMessage unknownMessage = new UnknownMessage(content);
            unknownMessage.setRawJsonData(content);
            return unknownMessage;
        }
        try {
            messageContentNewInstance = constructor.newInstance(content);
        } catch (Exception e) {
            UnknownMessage unknownMessage2 = new UnknownMessage(content);
            if (!this.unknownMessageTypeList.contains(objectName)) {
                this.unknownMessageTypeList.add(objectName);
                FwLog.write(2, 0, FwLog.LogTag.L_DECODE_MSG_E.getTag(), MSG_TYPE_STACKS, objectName, FwLog.stackToString(e));
            }
            messageContentNewInstance = unknownMessage2;
        }
        messageContentNewInstance.setRawJsonData(content);
        if (messageContentNewInstance instanceof ICustomMessageContent) {
            ((ICustomMessageContent) messageContentNewInstance).setObjectName(objectName);
        }
        return messageContentNewInstance;
    }

    private Constructor<? extends MessageContent> getConstructor(CustomMessageInfo custom) {
        Class cls;
        if (custom == null) {
            return null;
        }
        if (custom.getCustomMessageType() == CustomMessageType.NORMAL) {
            cls = CustomMessageContent.class;
        } else {
            if (custom.getCustomMessageType() == CustomMessageType.MEDIA) {
                cls = CustomMediaMessageContent.class;
            }
            return null;
        }
        try {
            return cls.getDeclaredConstructor(byte[].class);
        } catch (NoSuchMethodException e) {
            RLog.e(TAG, "getDeclaredConstructor failed. error:" + e.getMessage());
        }
    }

    public MessageHandler<? extends MessageContent> getMessageHandler(String objectName) {
        MessageHandlerInterceptor messageHandlerInterceptor = this.messageHandlerInterceptor;
        if (messageHandlerInterceptor != null && messageHandlerInterceptor.intecept(objectName)) {
            return this.messageHandlerInterceptor.getMessageHandler(objectName);
        }
        if (this.mRegCustomCache.containsKey(objectName)) {
            return new DefaultMessageHandler(mContext);
        }
        return this.messageHandlerMap.get(objectName);
    }

    /* JADX WARN: Multi-variable type inference failed */
    public MessageTagInfo getMessageTagInfo(MessageContent messageContent) {
        if (messageContent == 0) {
            return null;
        }
        if (messageContent instanceof ICustomMessageContent) {
            ICustomMessageContent iCustomMessageContent = (ICustomMessageContent) messageContent;
            HashMap<String, CustomMessageInfo> map = this.mRegCustomCache;
            if (map != null) {
                return map.get(iCustomMessageContent.getObjectName());
            }
            return null;
        }
        MessageTag messageTag = (MessageTag) messageContent.getClass().getAnnotation(MessageTag.class);
        if (messageTag != null) {
            return new MessageTagInfo(messageTag.value(), messageTag.flag());
        }
        return null;
    }

    /* JADX WARN: Multi-variable type inference failed */
    public boolean isRegisterCustomMessage(MessageContent messageContent) {
        CustomMessageInfo customMessageInfo;
        if (this.mRegCustomCache == null) {
            return false;
        }
        ICustomMessageContent iCustomMessageContent = (ICustomMessageContent) messageContent;
        return (iCustomMessageContent.type() == null || (customMessageInfo = this.mRegCustomCache.get(iCustomMessageContent.getObjectName())) == null || iCustomMessageContent.type() != customMessageInfo.getCustomMessageType()) ? false : true;
    }

    public List<Conversation> getConversationList(int[] conversationTypeValues) throws InterruptedException {
        final ArrayList arrayList = new ArrayList();
        final CountDownLatch countDownLatch = new CountDownLatch(1);
        getConversationList(conversationTypeValues, "", new IProgressResultCallback.Stub() { // from class: io.rong.imlib.NativeClient.19
            @Override // io.rong.imlib.IProgressResultCallback
            public void onNext(List model) {
                arrayList.addAll(model);
            }

            @Override // io.rong.imlib.IProgressResultCallback
            public void onComplete() {
                countDownLatch.countDown();
            }

            @Override // io.rong.imlib.IProgressResultCallback
            public void onFailure(int coreErrorCode) {
                countDownLatch.countDown();
            }
        });
        try {
            countDownLatch.await();
        } catch (InterruptedException e) {
            RLog.e(TAG, "getConversationList InterruptedException", e);
            Thread.currentThread().interrupt();
        }
        return arrayList;
    }

    public void getBlockedConversationList(final int[] conversationTypes, final String channelId, final IProgressResultCallback callback) {
        if (!this.nativeObj.isSoLoadFinished()) {
            RLog.e(TAG, "Not call init, or so file load failed.");
            handleProgressResultCallbackFailure(IRongCoreEnum.CoreErrorCode.BIZ_ERROR_CLIENT_NOT_INIT.getValue(), callback);
        } else {
            WorkThreadPool.getInstance().execute(new IAction() { // from class: io.rong.imlib.NativeClient.20
                @Override // io.rong.imlib.thread.IAction
                public void action() {
                    NativeObject.Conversation[] conversationArrGetBlockedConversations;
                    try {
                        NativeObject.ConversationQueryParam[] conversationQueryParamArr = new NativeObject.ConversationQueryParam[conversationTypes.length];
                        for (int i = 0; i < conversationTypes.length; i++) {
                            NativeObject.ConversationQueryParam conversationQueryParam = new NativeObject.ConversationQueryParam();
                            conversationQueryParam.setConversationType(conversationTypes[i]);
                            String strDefaultChannelID = LibParamsVerify.defaultChannelID(conversationTypes[i], channelId);
                            conversationQueryParam.setChannelId(strDefaultChannelID);
                            conversationQueryParam.setChannelIdValid(!strDefaultChannelID.isEmpty());
                            conversationQueryParamArr[i] = conversationQueryParam;
                        }
                        conversationArrGetBlockedConversations = NativeClient.this.nativeObj.GetBlockedConversations(conversationQueryParamArr);
                    } catch (Exception e) {
                        RLog.e(NativeClient.TAG, "getBlockedConversationList Exception", e);
                        conversationArrGetBlockedConversations = null;
                    }
                    NativeClient.this.handleProgressResultCallbackComplete(NativeClient.this.renderBatchConversationsFromNative(conversationArrGetBlockedConversations), callback);
                }
            });
        }
    }

    public void getTopConversationList(final int[] conversationTypes, final String channelId, final IProgressResultCallback callback) {
        if (!this.nativeObj.isSoLoadFinished()) {
            RLog.e(TAG, "Not call init, or so file load failed.");
            handleProgressResultCallbackFailure(IRongCoreEnum.CoreErrorCode.BIZ_ERROR_CLIENT_NOT_INIT.getValue(), callback);
        } else {
            WorkThreadPool.getInstance().execute(new IAction() { // from class: io.rong.imlib.NativeClient.21
                @Override // io.rong.imlib.thread.IAction
                public void action() {
                    NativeObject.Conversation[] conversationArrGetTopConversations;
                    try {
                        NativeObject.ConversationQueryParam[] conversationQueryParamArr = new NativeObject.ConversationQueryParam[conversationTypes.length];
                        for (int i = 0; i < conversationTypes.length; i++) {
                            NativeObject.ConversationQueryParam conversationQueryParam = new NativeObject.ConversationQueryParam();
                            conversationQueryParam.setConversationType(conversationTypes[i]);
                            String strDefaultChannelID = LibParamsVerify.defaultChannelID(conversationTypes[i], channelId);
                            conversationQueryParam.setChannelId(strDefaultChannelID);
                            conversationQueryParam.setChannelIdValid(!strDefaultChannelID.isEmpty());
                            conversationQueryParamArr[i] = conversationQueryParam;
                        }
                        conversationArrGetTopConversations = NativeClient.this.nativeObj.GetTopConversations(conversationQueryParamArr);
                    } catch (Exception e) {
                        RLog.e(NativeClient.TAG, "getTopConversationList Exception", e);
                        conversationArrGetTopConversations = null;
                    }
                    NativeClient.this.handleProgressResultCallbackComplete(NativeClient.this.renderBatchConversationsFromNative(conversationArrGetTopConversations), callback);
                }
            });
        }
    }

    public void getUnreadConversationList(final int[] conversationTypeValues, final IProgressResultCallback callback) {
        if (!this.nativeObj.isSoLoadFinished()) {
            RLog.e(TAG, "Not call init, or so file load failed.");
            handleProgressResultCallbackFailure(IRongCoreEnum.CoreErrorCode.BIZ_ERROR_CLIENT_NOT_INIT.getValue(), callback);
        } else {
            WorkThreadPool.getInstance().execute(new IAction() { // from class: io.rong.imlib.NativeClient.22
                @Override // io.rong.imlib.thread.IAction
                public void action() {
                    NativeObject.Conversation[] conversationArrGetUnreadConversations;
                    try {
                        NativeObject.ConversationQueryParam[] conversationQueryParamArr = new NativeObject.ConversationQueryParam[conversationTypeValues.length];
                        for (int i = 0; i < conversationTypeValues.length; i++) {
                            NativeObject.ConversationQueryParam conversationQueryParam = new NativeObject.ConversationQueryParam();
                            conversationQueryParam.setConversationType(conversationTypeValues[i]);
                            conversationQueryParam.setChannelIdValid(false);
                            conversationQueryParamArr[i] = conversationQueryParam;
                        }
                        conversationArrGetUnreadConversations = NativeClient.this.nativeObj.GetUnreadConversations(conversationQueryParamArr);
                    } catch (Exception e) {
                        RLog.e(NativeClient.TAG, "getUnreadConversationList Exception", e);
                        conversationArrGetUnreadConversations = null;
                    }
                    NativeClient.this.handleProgressResultCallbackComplete(NativeClient.this.renderBatchConversationsFromNative(conversationArrGetUnreadConversations), callback);
                }
            });
        }
    }

    public void getConversationListByPage(final int[] conversationTypeValues, final long timeStamp, final int count, final String channelId, final boolean topPriority, final IProgressResultCallback callback) {
        if (!this.nativeObj.isSoLoadFinished()) {
            RLog.e(TAG, "Not call init, or so file load failed.");
            handleProgressResultCallbackFailure(IRongCoreEnum.CoreErrorCode.BIZ_ERROR_CLIENT_NOT_INIT.getValue(), callback);
        } else {
            WorkThreadPool.getInstance().execute(new IAction() { // from class: io.rong.imlib.NativeClient.23
                @Override // io.rong.imlib.thread.IAction
                public void action() {
                    NativeObject.Conversation[] conversationArrGetConversationsByPageWithTopPriority;
                    try {
                        NativeObject.ConversationQueryParam[] conversationQueryParamArr = new NativeObject.ConversationQueryParam[conversationTypeValues.length];
                        for (int i = 0; i < conversationTypeValues.length; i++) {
                            NativeObject.ConversationQueryParam conversationQueryParam = new NativeObject.ConversationQueryParam();
                            conversationQueryParam.setConversationType(conversationTypeValues[i]);
                            String strDefaultChannelID = LibParamsVerify.defaultChannelID(conversationTypeValues[i], channelId);
                            conversationQueryParam.setChannelId(strDefaultChannelID);
                            conversationQueryParam.setChannelIdValid(!strDefaultChannelID.isEmpty());
                            conversationQueryParamArr[i] = conversationQueryParam;
                        }
                        conversationArrGetConversationsByPageWithTopPriority = NativeClient.this.nativeObj.GetConversationsByPageWithTopPriority(conversationQueryParamArr, timeStamp, count, topPriority);
                    } catch (Exception e) {
                        RLog.e(NativeClient.TAG, "getConversationListByPage Exception", e);
                        conversationArrGetConversationsByPageWithTopPriority = null;
                    }
                    NativeClient.this.handleProgressResultCallbackComplete(NativeClient.this.renderBatchConversationsFromNative(conversationArrGetConversationsByPageWithTopPriority), callback);
                }
            });
        }
    }

    public void getInfoForConversations(final String[] targetIds, final IProgressResultCallback callback) {
        if (!this.nativeObj.isSoLoadFinished()) {
            RLog.e(TAG, "Not call init, or so file load failed.");
            handleProgressResultCallbackFailure(IRongCoreEnum.CoreErrorCode.BIZ_ERROR_CLIENT_NOT_INIT.getValue(), callback);
        } else if (targetIds == null || targetIds.length == 0) {
            RLog.e(TAG, "'targetIds' in getInfoForConversations() should not be null!");
            handleProgressResultCallbackFailure(IRongCoreEnum.CoreErrorCode.RC_INVALID_PARAMETER_TAG_ID.getValue(), callback);
        } else {
            WorkThreadPool.getInstance().execute(new IAction() { // from class: io.rong.imlib.NativeClient.24
                @Override // io.rong.imlib.thread.IAction
                public void action() {
                    NativeObject.Conversation[] conversationArrGetInfoForConversations;
                    try {
                        conversationArrGetInfoForConversations = NativeClient.this.nativeObj.GetInfoForConversations(targetIds);
                    } catch (Exception e) {
                        RLog.e(NativeClient.TAG, "getInfoForConversations Exception", e);
                        conversationArrGetInfoForConversations = null;
                    }
                    NativeClient.this.handleProgressResultCallbackComplete(NativeClient.this.renderBatchConversationUnreadInfoFromNative(conversationArrGetInfoForConversations), callback);
                }
            });
        }
    }

    public void getConversation(final Conversation.ConversationType conversationType, final String targetId, String channelId, final io.rong.imlib.IResultCallback callback) {
        final long jCurrentTimeMillis = System.currentTimeMillis();
        FwLog.debug(FwLog.LogTag.L_GET_CONVERSATION_T, FwLog.param("session", Long.valueOf(jCurrentTimeMillis)).add("conversationType", conversationType).add("targetId", targetId).add("channelId", channelId));
        if (!this.nativeObj.isSoLoadFinished()) {
            RLog.e(TAG, "Not call init, or so file load failed.");
            FwLog.debug(FwLog.LogTag.L_GET_CONVERSATION_R, FwLog.param("session", Long.valueOf(jCurrentTimeMillis)).add("error", Integer.valueOf(IRongCoreEnum.CoreErrorCode.BIZ_ERROR_CLIENT_NOT_INIT.getValue())));
            handleResultCallbackFailure(IRongCoreEnum.CoreErrorCode.BIZ_ERROR_CLIENT_NOT_INIT.getValue(), callback);
            return;
        }
        int iErrorCodeForTypeAndTargetId = errorCodeForTypeAndTargetId(conversationType, targetId);
        if (iErrorCodeForTypeAndTargetId != 0) {
            FwLog.debug(FwLog.LogTag.L_GET_CONVERSATION_R, FwLog.param("session", Long.valueOf(jCurrentTimeMillis)).add("error", Integer.valueOf(iErrorCodeForTypeAndTargetId)));
            handleResultCallbackFailure(iErrorCodeForTypeAndTargetId, callback);
        } else {
            final String strDefaultChannelID = LibParamsVerify.defaultChannelID(conversationType, channelId);
            WorkThreadPool.getInstance().execute(new IAction() { // from class: io.rong.imlib.NativeClient.25
                @Override // io.rong.imlib.thread.IAction
                public void action() {
                    NativeObject.Conversation conversationGetConversationEx = NativeClient.this.nativeObj.GetConversationEx(targetId, conversationType.getValue(), strDefaultChannelID);
                    FwLog.debug(FwLog.LogTag.L_GET_CONVERSATION_R, FwLog.param("session", Long.valueOf(jCurrentTimeMillis)).add(DataBuriedHelper.SUCCESS, Boolean.valueOf(conversationGetConversationEx != null)));
                    if (conversationGetConversationEx == null) {
                        NativeClient.this.handleResultCallbackComplete(null, callback);
                        return;
                    }
                    Conversation conversationRenderConversationFromNative = NativeClient.this.renderConversationFromNative(conversationGetConversationEx);
                    conversationRenderConversationFromNative.setConversationType(conversationType);
                    NativeClient.this.handleResultCallbackComplete(conversationRenderConversationFromNative, callback);
                }
            });
        }
    }

    public void getConversations(final List<ConversationIdentifier> conversationIdentifierList, final IProgressResultCallback callback) {
        if (!this.nativeObj.isSoLoadFinished()) {
            RLog.e(TAG, "Not call init, or so file load failed.");
            handleProgressResultCallbackFailure(IRongCoreEnum.CoreErrorCode.BIZ_ERROR_CLIENT_NOT_INIT.getValue(), callback);
            return;
        }
        int iErrorCodeForIdentifierList = errorCodeForIdentifierList(conversationIdentifierList);
        if (iErrorCodeForIdentifierList != 0) {
            handleProgressResultCallbackFailure(iErrorCodeForIdentifierList, callback);
        } else {
            ProtocolSingleThreadPool.getInstance().execute(new IAction() { // from class: io.rong.imlib.NativeClient.26
                @Override // io.rong.imlib.thread.IAction
                public void action() {
                    NativeClient.this.handleProgressResultCallbackComplete(NativeClient.this.renderBatchConversationsFromNative(NativeClient.this.nativeObj.GetConversations(NativeClient.this.convertConversationIdentifiersToNativeConversations(conversationIdentifierList))), callback);
                }
            });
        }
    }

    public void getConversationListByFilters(final List<ConversationTypeFilter> filters, final ConversationListOption option, final IProgressResultCallback callback) {
        if (!this.nativeObj.isSoLoadFinished()) {
            RLog.e(TAG, "Not call init, or so file load failed.");
            handleProgressResultCallbackFailure(IRongCoreEnum.CoreErrorCode.BIZ_ERROR_CLIENT_NOT_INIT.getValue(), callback);
        } else {
            ProtocolSingleThreadPool.getInstance().execute(new IAction() { // from class: io.rong.imlib.NativeClient.27
                @Override // io.rong.imlib.thread.IAction
                public void action() {
                    NativeObject.Conversation[] conversationArrGetConversationsByPageWithTopPriority;
                    try {
                        NativeObject.ConversationQueryParam[] conversationQueryParamArr = new NativeObject.ConversationQueryParam[filters.size()];
                        boolean z = false;
                        for (int i = 0; i < filters.size(); i++) {
                            conversationQueryParamArr[i] = NativeClient.this.getSingleConversationQueryParam(((ConversationTypeFilter) filters.get(i)).getType().getValue(), "", ((ConversationTypeFilter) filters.get(i)).getChannelId());
                        }
                        ConversationListOption conversationListOption = option;
                        long startTime = conversationListOption == null ? 0L : conversationListOption.getStartTime();
                        ConversationListOption conversationListOption2 = option;
                        int count = conversationListOption2 == null ? 0 : conversationListOption2.getCount();
                        ConversationListOption conversationListOption3 = option;
                        if (conversationListOption3 != null && conversationListOption3.isTopPriority()) {
                            z = true;
                        }
                        conversationArrGetConversationsByPageWithTopPriority = NativeClient.this.nativeObj.GetConversationsByPageWithTopPriority(conversationQueryParamArr, startTime, count, z);
                    } catch (Exception e) {
                        RLog.e(NativeClient.TAG, "getConversationListByFilters Exception", e);
                        conversationArrGetConversationsByPageWithTopPriority = null;
                    }
                    NativeClient.this.handleProgressResultCallbackComplete(NativeClient.this.renderBatchConversationsFromNative(conversationArrGetConversationsByPageWithTopPriority), callback);
                }
            });
        }
    }

    public void getUnreadMentionMeConversationList(final GetUnreadMentionMeConversationListParams mentionParams, final IProgressResultCallback callback) {
        if (!this.nativeObj.isSoLoadFinished()) {
            RLog.e(TAG, "Not call init, or so file load failed.");
            handleProgressResultCallbackFailure(IRongCoreEnum.CoreErrorCode.BIZ_ERROR_CLIENT_NOT_INIT.getValue(), callback);
        } else {
            ProtocolSingleThreadPool.getInstance().execute(new IAction() { // from class: io.rong.imlib.NativeClient.28
                @Override // io.rong.imlib.thread.IAction
                public void action() {
                    NativeObject.Conversation[] conversationArrGetUnreadMentionMeConversationsByPageWithTopPriority;
                    try {
                        int size = mentionParams.getConversationTypes().size();
                        NativeObject.ConversationQueryParam[] conversationQueryParamArr = new NativeObject.ConversationQueryParam[size];
                        for (int i = 0; i < size; i++) {
                            conversationQueryParamArr[i] = NativeClient.this.getSingleConversationQueryParam(mentionParams.getConversationTypes().get(i).getValue(), "", "");
                        }
                        conversationArrGetUnreadMentionMeConversationsByPageWithTopPriority = NativeClient.this.nativeObj.GetUnreadMentionMeConversationsByPageWithTopPriority(conversationQueryParamArr, mentionParams.getTimestamp(), mentionParams.getCount(), mentionParams.isTopPriority());
                    } catch (Exception e) {
                        RLog.e(NativeClient.TAG, "getUnreadMentionMeConversationList Exception", e);
                        conversationArrGetUnreadMentionMeConversationsByPageWithTopPriority = null;
                    }
                    NativeClient.this.handleProgressResultCallbackComplete(NativeClient.this.renderBatchConversationsFromNative(conversationArrGetUnreadMentionMeConversationsByPageWithTopPriority), callback);
                }
            });
        }
    }

    /* JADX INFO: Access modifiers changed from: private */
    public NativeObject.ConversationQueryParam[] convertConversationIdentifiersToNativeConversations(List<ConversationIdentifier> conversationIdentifierList) {
        NativeObject.ConversationQueryParam[] conversationQueryParamArr = new NativeObject.ConversationQueryParam[conversationIdentifierList.size()];
        for (int i = 0; i < conversationIdentifierList.size(); i++) {
            ConversationIdentifier conversationIdentifier = conversationIdentifierList.get(i);
            NativeObject.ConversationQueryParam conversationQueryParam = new NativeObject.ConversationQueryParam();
            conversationQueryParam.setConversationType(conversationIdentifier.getTypeValue());
            conversationQueryParam.setTargetId(conversationIdentifier.getTargetId());
            conversationQueryParam.setChannelId(LibParamsVerify.defaultChannelID(conversationIdentifier.getType(), conversationIdentifier.getChannelId()));
            conversationQueryParam.setChannelIdValid(!r2.isEmpty());
            conversationQueryParamArr[i] = conversationQueryParam;
        }
        return conversationQueryParamArr;
    }

    public void removeConversation(final Conversation.ConversationType conversationType, String tId, String channelId, final IBooleanCallback callback) {
        if (!this.nativeObj.isSoLoadFinished()) {
            RLog.e(TAG, "Not call init, or so file load failed.");
            handleBooleanCallbackFailure(IRongCoreEnum.CoreErrorCode.BIZ_ERROR_CLIENT_NOT_INIT.getValue(), callback);
            return;
        }
        int iErrorCodeForTypeAndTargetId = errorCodeForTypeAndTargetId(conversationType, tId);
        if (iErrorCodeForTypeAndTargetId != 0 && callback != null) {
            handleBooleanCallbackFailure(iErrorCodeForTypeAndTargetId, callback);
            return;
        }
        final String strDefaultChannelID = LibParamsVerify.defaultChannelID(conversationType, channelId);
        final String strTrim = tId.trim();
        ProtocolSingleThreadPool.getInstance().execute(new IAction() { // from class: io.rong.imlib.NativeClient.29
            @Override // io.rong.imlib.thread.IAction
            public void action() {
                NativeClient.this.handleBooleanCallbackComplete(NativeClient.this.nativeObj.RemoveConversation(conversationType.getValue(), strTrim, strDefaultChannelID), callback);
            }
        });
    }

    public void removeConversations(List<ConversationIdentifier> conversationIdentifierList, IBooleanCallback callback) {
        if (!this.nativeObj.isSoLoadFinished()) {
            RLog.e(TAG, "Not call init, or so file load failed.");
            handleBooleanCallbackFailure(IRongCoreEnum.CoreErrorCode.BIZ_ERROR_CLIENT_NOT_INIT.getValue(), callback);
            return;
        }
        int iErrorCodeForIdentifierList = errorCodeForIdentifierList(conversationIdentifierList);
        if (iErrorCodeForIdentifierList != 0) {
            handleBooleanCallbackFailure(iErrorCodeForIdentifierList, callback);
        } else {
            ProtocolSingleThreadPool.getInstance().execute(new AnonymousClass30(conversationIdentifierList, callback));
        }
    }

    /* renamed from: io.rong.imlib.NativeClient$30, reason: invalid class name */
    class AnonymousClass30 implements IAction {
        final /* synthetic */ IBooleanCallback val$callback;
        final /* synthetic */ List val$conversationIdentifierList;

        AnonymousClass30(final List val$conversationIdentifierList, final IBooleanCallback val$callback) {
            this.val$conversationIdentifierList = val$conversationIdentifierList;
            this.val$callback = val$callback;
        }

        @Override // io.rong.imlib.thread.IAction
        public void action() {
            NativeObject.ConversationBatchDeletionParams conversationBatchDeletionParams = new NativeObject.ConversationBatchDeletionParams();
            conversationBatchDeletionParams.setDeleteRemotely(false);
            conversationBatchDeletionParams.setDeleteMessages(false);
            conversationBatchDeletionParams.setConversationIdentifiers(NativeClient.this.getConversationIdentifiers(this.val$conversationIdentifierList));
            NativeObject nativeObject = NativeClient.this.nativeObj;
            final IBooleanCallback iBooleanCallback = this.val$callback;
            int iBatchDeleteConversations = nativeObject.BatchDeleteConversations(conversationBatchDeletionParams, new NativeObject.PostQueryCallback() { // from class: io.rong.imlib.NativeClient$30$$ExternalSyntheticLambda0
                @Override // io.rong.imlib.NativeObject.PostQueryCallback
                public final void OnQueryComplete(int i) {
                    this.f$0.m408lambda$action$0$iorongimlibNativeClient$30(iBooleanCallback, i);
                }
            });
            if (iBatchDeleteConversations == 0) {
                NativeClient.this.handleBooleanCallbackComplete(true, this.val$callback);
            } else {
                NativeClient.this.handleBooleanCallbackFailure(iBatchDeleteConversations, this.val$callback);
            }
        }

        /* renamed from: lambda$action$0$io-rong-imlib-NativeClient$30, reason: not valid java name */
        /* synthetic */ void m408lambda$action$0$iorongimlibNativeClient$30(IBooleanCallback iBooleanCallback, int i) {
            if (i == 0) {
                NativeClient.this.handleBooleanCallbackComplete(true, iBooleanCallback);
            } else {
                NativeClient.this.handleBooleanCallbackFailure(i, iBooleanCallback);
            }
        }
    }

    public void batchDeleteConversations(ConversationBatchDeletionParams params, IOperationCallback callback) {
        if (!this.nativeObj.isSoLoadFinished()) {
            RLog.e(TAG, "Not call init, or so file load failed.");
            handleOperationCallback(IRongCoreEnum.CoreErrorCode.BIZ_ERROR_CLIENT_NOT_INIT.getValue(), callback);
        } else {
            ProtocolSingleThreadPool.getInstance().execute(new AnonymousClass31(params, callback));
        }
    }

    /* renamed from: io.rong.imlib.NativeClient$31, reason: invalid class name */
    class AnonymousClass31 implements IAction {
        final /* synthetic */ IOperationCallback val$callback;
        final /* synthetic */ ConversationBatchDeletionParams val$params;

        AnonymousClass31(final ConversationBatchDeletionParams val$params, final IOperationCallback val$callback) {
            this.val$params = val$params;
            this.val$callback = val$callback;
        }

        @Override // io.rong.imlib.thread.IAction
        public void action() {
            NativeObject.ConversationBatchDeletionParams conversationBatchDeletionParams = new NativeObject.ConversationBatchDeletionParams();
            conversationBatchDeletionParams.setConversationIdentifiers(NativeClient.this.getConversationIdentifiers(this.val$params.getIdentifiers()));
            conversationBatchDeletionParams.setDeleteRemotely(this.val$params.isDeleteRemotely());
            conversationBatchDeletionParams.setDeleteMessages(this.val$params.isDeleteMessages());
            NativeObject nativeObject = NativeClient.this.nativeObj;
            final IOperationCallback iOperationCallback = this.val$callback;
            int iBatchDeleteConversations = nativeObject.BatchDeleteConversations(conversationBatchDeletionParams, new NativeObject.PostQueryCallback() { // from class: io.rong.imlib.NativeClient$31$$ExternalSyntheticLambda0
                @Override // io.rong.imlib.NativeObject.PostQueryCallback
                public final void OnQueryComplete(int i) {
                    this.f$0.m409lambda$action$0$iorongimlibNativeClient$31(iOperationCallback, i);
                }
            });
            if (iBatchDeleteConversations != 0) {
                NativeClient.this.handleOperationCallback(iBatchDeleteConversations, this.val$callback);
            }
        }

        /* renamed from: lambda$action$0$io-rong-imlib-NativeClient$31, reason: not valid java name */
        /* synthetic */ void m409lambda$action$0$iorongimlibNativeClient$31(IOperationCallback iOperationCallback, int i) {
            NativeClient.this.handleOperationCallback(i, iOperationCallback);
        }
    }

    private NativeObject.TargetConversationItem[] convertTargetConversationItem(List<ConversationIdentifier> conversationIdentifierList) {
        NativeObject.TargetConversationItem[] targetConversationItemArr = new NativeObject.TargetConversationItem[conversationIdentifierList.size()];
        for (int i = 0; i < conversationIdentifierList.size(); i++) {
            ConversationIdentifier conversationIdentifier = conversationIdentifierList.get(i);
            NativeObject.TargetConversationItem targetConversationItem = new NativeObject.TargetConversationItem();
            targetConversationItem.conversationType = conversationIdentifier.getTypeValue();
            targetConversationItem.targetId = conversationIdentifier.getTargetId();
            targetConversationItem.channelId = conversationIdentifier.getChannelId();
            targetConversationItemArr[i] = targetConversationItem;
        }
        return targetConversationItemArr;
    }

    public void setConversationToTop(Conversation.ConversationType conversationType, String targetId, String channelId, boolean isTop, boolean needCreate, boolean needUpdateTime, IBooleanCallback callback) {
        if (!this.nativeObj.isSoLoadFinished()) {
            RLog.e(TAG, "Not call init, or so file load failed.");
            handleBooleanCallbackFailure(IRongCoreEnum.CoreErrorCode.BIZ_ERROR_CLIENT_NOT_INIT.getValue(), callback);
            return;
        }
        int iErrorCodeForTypeAndTargetId = errorCodeForTypeAndTargetId(conversationType, targetId);
        if (iErrorCodeForTypeAndTargetId != 0 && callback != null) {
            handleBooleanCallbackFailure(iErrorCodeForTypeAndTargetId, callback);
        } else {
            ProtocolSingleThreadPool.getInstance().execute(new AnonymousClass32(conversationType, targetId, LibParamsVerify.defaultChannelID(conversationType, channelId), isTop, needCreate, needUpdateTime, callback));
        }
    }

    /* renamed from: io.rong.imlib.NativeClient$32, reason: invalid class name */
    class AnonymousClass32 implements IAction {
        final /* synthetic */ IBooleanCallback val$callback;
        final /* synthetic */ Conversation.ConversationType val$conversationType;
        final /* synthetic */ String val$defaultChannelID;
        final /* synthetic */ boolean val$isTop;
        final /* synthetic */ boolean val$needCreate;
        final /* synthetic */ boolean val$needUpdateTime;
        final /* synthetic */ String val$targetId;

        AnonymousClass32(final Conversation.ConversationType val$conversationType, final String val$targetId, final String val$defaultChannelID, final boolean val$isTop, final boolean val$needCreate, final boolean val$needUpdateTime, final IBooleanCallback val$callback) {
            this.val$conversationType = val$conversationType;
            this.val$targetId = val$targetId;
            this.val$defaultChannelID = val$defaultChannelID;
            this.val$isTop = val$isTop;
            this.val$needCreate = val$needCreate;
            this.val$needUpdateTime = val$needUpdateTime;
            this.val$callback = val$callback;
        }

        @Override // io.rong.imlib.thread.IAction
        public void action() {
            NativeObject.ConversationStatusOp conversationStatusOp;
            NativeObject.ConversationQueryParam conversationQueryParamCreateConversationQueryParam = NativeClient.this.createConversationQueryParam(this.val$conversationType.getValue(), this.val$targetId, this.val$defaultChannelID);
            NativeObject.ConversationStatusOperation conversationStatusOperation = new NativeObject.ConversationStatusOperation();
            conversationStatusOperation.setConversationQueryParam(conversationQueryParamCreateConversationQueryParam);
            if (this.val$isTop) {
                conversationStatusOp = NativeObject.ConversationStatusOp.SET_TRUE;
            } else {
                conversationStatusOp = NativeObject.ConversationStatusOp.SET_FALSE;
            }
            conversationStatusOperation.setTopOp(conversationStatusOp);
            conversationStatusOperation.setBlockOp(NativeObject.ConversationStatusOp.KEEP_UNCHANGED);
            conversationStatusOperation.setCreateConversation(this.val$needCreate);
            conversationStatusOperation.setUpdateTime(this.val$needUpdateTime);
            NativeClient.this.handleBooleanCallbackComplete(NativeClient.this.nativeObj.UpdateConversationStatus(new NativeObject.ConversationStatusOperation[]{conversationStatusOperation}, new NativeObject.PostQueryCallback() { // from class: io.rong.imlib.NativeClient$32$$ExternalSyntheticLambda0
                @Override // io.rong.imlib.NativeObject.PostQueryCallback
                public final void OnQueryComplete(int i) {
                    RLog.i(NativeClient.TAG, "setConversationToTop code = " + i);
                }
            }) == 0, this.val$callback);
        }
    }

    public void setConversationsToTop(List<ConversationIdentifier> conversationIdentifierList, boolean isTop, boolean needCreate, IBooleanCallback callback) {
        if (!this.nativeObj.isSoLoadFinished()) {
            RLog.e(TAG, "Not call init, or so file load failed.");
            handleBooleanCallbackFailure(IRongCoreEnum.CoreErrorCode.BIZ_ERROR_CLIENT_NOT_INIT.getValue(), callback);
            return;
        }
        int iErrorCodeForIdentifierList = errorCodeForIdentifierList(conversationIdentifierList);
        if (iErrorCodeForIdentifierList != 0) {
            handleBooleanCallbackFailure(iErrorCodeForIdentifierList, callback);
        } else {
            ProtocolSingleThreadPool.getInstance().execute(new AnonymousClass33(conversationIdentifierList, isTop, needCreate, callback));
        }
    }

    /* renamed from: io.rong.imlib.NativeClient$33, reason: invalid class name */
    class AnonymousClass33 implements IAction {
        final /* synthetic */ IBooleanCallback val$callback;
        final /* synthetic */ List val$conversationIdentifierList;
        final /* synthetic */ boolean val$isTop;
        final /* synthetic */ boolean val$needCreate;

        AnonymousClass33(final List val$conversationIdentifierList, final boolean val$isTop, final boolean val$needCreate, final IBooleanCallback val$callback) {
            this.val$conversationIdentifierList = val$conversationIdentifierList;
            this.val$isTop = val$isTop;
            this.val$needCreate = val$needCreate;
            this.val$callback = val$callback;
        }

        @Override // io.rong.imlib.thread.IAction
        public void action() {
            NativeClient.this.handleBooleanCallbackComplete(NativeClient.this.nativeObj.UpdateConversationStatus(NativeClient.this.convertTargetIsTopItem(this.val$conversationIdentifierList, this.val$isTop, false, this.val$needCreate), new NativeObject.PostQueryCallback() { // from class: io.rong.imlib.NativeClient$33$$ExternalSyntheticLambda0
                @Override // io.rong.imlib.NativeObject.PostQueryCallback
                public final void OnQueryComplete(int i) {
                    RLog.i(NativeClient.TAG, "setConversationsToTop code = " + i);
                }
            }) == 0, this.val$callback);
        }
    }

    public void setConversationsToTop(List<ConversationIdentifier> conversationIdentifierList, boolean isTop, ConversationTopOption option, IBooleanCallback callback) {
        if (!this.nativeObj.isSoLoadFinished()) {
            RLog.e(TAG, "Not call init, or so file load failed.");
            handleBooleanCallbackFailure(IRongCoreEnum.CoreErrorCode.BIZ_ERROR_CLIENT_NOT_INIT.getValue(), callback);
            return;
        }
        int iErrorCodeForIdentifierList = errorCodeForIdentifierList(conversationIdentifierList);
        if (iErrorCodeForIdentifierList != 0) {
            handleBooleanCallbackFailure(iErrorCodeForIdentifierList, callback);
        } else {
            ProtocolSingleThreadPool.getInstance().execute(new AnonymousClass34(conversationIdentifierList, isTop, option, callback));
        }
    }

    /* renamed from: io.rong.imlib.NativeClient$34, reason: invalid class name */
    class AnonymousClass34 implements IAction {
        final /* synthetic */ IBooleanCallback val$callback;
        final /* synthetic */ List val$conversationIdentifierList;
        final /* synthetic */ boolean val$isTop;
        final /* synthetic */ ConversationTopOption val$option;

        AnonymousClass34(final List val$conversationIdentifierList, final boolean val$isTop, final ConversationTopOption val$option, final IBooleanCallback val$callback) {
            this.val$conversationIdentifierList = val$conversationIdentifierList;
            this.val$isTop = val$isTop;
            this.val$option = val$option;
            this.val$callback = val$callback;
        }

        @Override // io.rong.imlib.thread.IAction
        public void action() {
            NativeClient nativeClient = NativeClient.this;
            List list = this.val$conversationIdentifierList;
            boolean z = this.val$isTop;
            ConversationTopOption conversationTopOption = this.val$option;
            boolean z2 = conversationTopOption != null && conversationTopOption.isNeedUpdateTime();
            ConversationTopOption conversationTopOption2 = this.val$option;
            NativeClient.this.handleBooleanCallbackComplete(NativeClient.this.nativeObj.UpdateConversationStatus(nativeClient.convertTargetIsTopItem(list, z, z2, conversationTopOption2 != null && conversationTopOption2.isNeedCreateConversation()), new NativeObject.PostQueryCallback() { // from class: io.rong.imlib.NativeClient$34$$ExternalSyntheticLambda0
                @Override // io.rong.imlib.NativeObject.PostQueryCallback
                public final void OnQueryComplete(int i) {
                    RLog.i(NativeClient.TAG, "setConversationsToTop code = " + i);
                }
            }) == 0, this.val$callback);
        }
    }

    /* JADX INFO: Access modifiers changed from: private */
    public NativeObject.ConversationStatusOperation[] convertTargetIsTopItem(List<ConversationIdentifier> conversationIdentifiers, boolean isTop, boolean needUpdateTime, boolean needCreate) {
        NativeObject.ConversationStatusOp conversationStatusOp;
        NativeObject.ConversationStatusOperation[] conversationStatusOperationArr = new NativeObject.ConversationStatusOperation[conversationIdentifiers.size()];
        for (int i = 0; i < conversationIdentifiers.size(); i++) {
            ConversationIdentifier conversationIdentifier = conversationIdentifiers.get(i);
            NativeObject.ConversationStatusOperation conversationStatusOperation = new NativeObject.ConversationStatusOperation();
            NativeObject.ConversationQueryParam conversationQueryParam = new NativeObject.ConversationQueryParam();
            conversationQueryParam.setConversationType(conversationIdentifier.getTypeValue());
            conversationQueryParam.setTargetId(conversationIdentifier.getTargetId());
            conversationQueryParam.setChannelId(LibParamsVerify.defaultChannelID(conversationIdentifier.getType(), conversationIdentifier.getChannelId()));
            conversationQueryParam.setChannelIdValid(!r2.isEmpty());
            conversationStatusOperation.setConversationQueryParam(conversationQueryParam);
            if (isTop) {
                conversationStatusOp = NativeObject.ConversationStatusOp.SET_TRUE;
            } else {
                conversationStatusOp = NativeObject.ConversationStatusOp.SET_FALSE;
            }
            conversationStatusOperation.setTopOp(conversationStatusOp);
            conversationStatusOperation.setBlockOp(NativeObject.ConversationStatusOp.KEEP_UNCHANGED);
            conversationStatusOperation.setUpdateTime(needUpdateTime);
            conversationStatusOperation.setCreateConversation(needCreate);
            conversationStatusOperationArr[i] = conversationStatusOperation;
        }
        return conversationStatusOperationArr;
    }

    /* JADX INFO: Access modifiers changed from: private */
    public NativeObject.ConversationStatusOperation[] convertTargetIsTopItem(List<ConversationIdentifier> conversationIdentifiers, int strategy) {
        NativeObject.ConversationStatusOperation[] conversationStatusOperationArr = new NativeObject.ConversationStatusOperation[conversationIdentifiers.size()];
        for (int i = 0; i < conversationIdentifiers.size(); i++) {
            ConversationIdentifier conversationIdentifier = conversationIdentifiers.get(i);
            NativeObject.ConversationStatusOperation conversationStatusOperation = new NativeObject.ConversationStatusOperation();
            NativeObject.ConversationQueryParam conversationQueryParam = new NativeObject.ConversationQueryParam();
            conversationQueryParam.setConversationType(conversationIdentifier.getTypeValue());
            conversationQueryParam.setTargetId(conversationIdentifier.getTargetId());
            conversationQueryParam.setChannelId(LibParamsVerify.defaultChannelID(conversationIdentifier.getType(), conversationIdentifier.getChannelId()));
            conversationQueryParam.setChannelIdValid(!r2.isEmpty());
            conversationStatusOperation.setConversationQueryParam(conversationQueryParam);
            conversationStatusOperation.setTopOp(NativeObject.ConversationStatusOp.KEEP_UNCHANGED);
            conversationStatusOperation.setBlockOp(NativeObject.ConversationStatusOp.KEEP_UNCHANGED);
            conversationStatusOperation.setTranslateStrategyOp(NativeObject.ConversationSettingOp.from(strategy));
            conversationStatusOperationArr[i] = conversationStatusOperation;
        }
        return conversationStatusOperationArr;
    }

    public boolean createEncryptedConversation(String targetId, RCEncryptedSession chatInfo) {
        if (!this.nativeObj.isSoLoadFinished()) {
            RLog.e(TAG, "Not call init, or so file load failed.");
            return false;
        }
        if (TextUtils.isEmpty(targetId) || chatInfo == null) {
            return false;
        }
        return this.nativeObj.CreateEncryptedConversation(replaceNullStr(targetId), replaceNullStr(chatInfo.getTargetId()), replaceNullStr(chatInfo.getRemoteEncId()), replaceNullStr(chatInfo.getEncKey()), replaceNullStr(chatInfo.getEncXA()), chatInfo.getEncStatus());
    }

    public RCEncryptedSession getEncryptedConversation(String targetId) {
        if (!this.nativeObj.isSoLoadFinished()) {
            RLog.e(TAG, "Not call init, or so file load failed.");
            return null;
        }
        if (errorCodeForTargetId(targetId) != 0) {
            return null;
        }
        RCEncryptedSession rCEncryptedSessionGetEncryptedConversationInfo = this.nativeObj.GetEncryptedConversationInfo(targetId);
        RLog.d(TAG, "getEncryptedConversation --> " + (rCEncryptedSessionGetEncryptedConversationInfo == null ? "null" : rCEncryptedSessionGetEncryptedConversationInfo.toString()));
        return rCEncryptedSessionGetEncryptedConversationInfo;
    }

    public List<RCEncryptedSession> getAllEncryptedConversations() {
        if (!this.nativeObj.isSoLoadFinished()) {
            RLog.e(TAG, "Not call init, or so file load failed.");
            return null;
        }
        return this.nativeObj.GetEncryptedConversations();
    }

    public boolean setEncryptedConversation(String targetId, RCEncryptedSession chatInfo) {
        if (!this.nativeObj.isSoLoadFinished()) {
            RLog.e(TAG, "Not call init, or so file load failed.");
            return false;
        }
        if (TextUtils.isEmpty(targetId) || chatInfo == null) {
            return false;
        }
        return this.nativeObj.SetEncryptedConversationInfo(replaceNullStr(targetId), replaceNullStr(chatInfo.getTargetId()), replaceNullStr(chatInfo.getRemoteEncId()), replaceNullStr(chatInfo.getEncKey()), replaceNullStr(chatInfo.getEncXA()), chatInfo.getEncStatus());
    }

    public boolean removeEncryptedConversation(String targetId) {
        if (!this.nativeObj.isSoLoadFinished()) {
            RLog.e(TAG, "Not call init, or so file load failed.");
            return false;
        }
        if (errorCodeForTargetId(targetId) != 0) {
            return false;
        }
        return this.nativeObj.RemoveEncryptedConversation(replaceNullStr(targetId));
    }

    public boolean clearEncryptedConversations() {
        if (!this.nativeObj.isSoLoadFinished()) {
            RLog.e(TAG, "Not call init, or so file load failed.");
            return false;
        }
        return this.nativeObj.ClearEncryptedConversations();
    }

    public void enableCreateEmptyTopConversation(final boolean enable) {
        if (!this.nativeObj.isSoLoadFinished()) {
            RLog.e(TAG, "Not call init, or so file load failed.");
        } else {
            RLog.d(TAG, "enableCreateEmptyTopConversation = " + enable);
            WorkThreadPool.getInstance().execute(new IAction() { // from class: io.rong.imlib.NativeClient.35
                @Override // io.rong.imlib.thread.IAction
                public void action() {
                    RLog.d(NativeClient.TAG, "enableCreateEmptyTopConversation = " + NativeClient.this.nativeObj.EnableCreateEmptyTopConversation(enable));
                }
            });
        }
    }

    public void getTotalUnreadCount(final String channelId, final boolean containBlocked, final IIntegerCallback callback) {
        if (!this.nativeObj.isSoLoadFinished()) {
            RLog.e(TAG, "Not call init, or so file load failed.");
            handleIntegerCallbackFailure(IRongCoreEnum.CoreErrorCode.BIZ_ERROR_CLIENT_NOT_INIT.getValue(), callback);
        } else {
            WorkThreadPool.getInstance().execute(new IAction() { // from class: io.rong.imlib.NativeClient.36
                @Override // io.rong.imlib.thread.IAction
                public void action() {
                    NativeClient.this.handleIntegerCallbackComplete(NativeClient.this.nativeObj.GetTotalUnreadCount(channelId, containBlocked), callback);
                }
            });
        }
    }

    /* JADX INFO: Access modifiers changed from: private */
    public void handleIntegerCallbackComplete(int value, IIntegerCallback callback) {
        if (callback == null) {
            return;
        }
        try {
            callback.onComplete(value);
        } catch (RemoteException unused) {
            handleIntegerCallbackFailure(IRongCoreEnum.CoreErrorCode.IPC_DISCONNECT.getValue(), callback);
        }
    }

    /* JADX INFO: Access modifiers changed from: private */
    public void handleIntegerCallbackFailure(int errorCode, IIntegerCallback callback) {
        if (callback == null) {
            return;
        }
        try {
            callback.onFailure(errorCode);
        } catch (RemoteException e) {
            e.printStackTrace();
        }
    }

    /* JADX INFO: Access modifiers changed from: private */
    public void handleBooleanCallbackComplete(boolean value, IBooleanCallback callback) {
        if (callback == null) {
            return;
        }
        try {
            callback.onComplete(value);
        } catch (RemoteException e) {
            try {
                callback.onFailure(IRongCoreEnum.CoreErrorCode.IPC_DISCONNECT.getValue());
            } catch (RemoteException unused) {
                e.printStackTrace();
            }
        }
    }

    /* JADX INFO: Access modifiers changed from: private */
    public void handleBooleanCallbackFailure(int errorCode, IBooleanCallback callback) {
        if (callback == null) {
            return;
        }
        try {
            callback.onFailure(errorCode);
        } catch (RemoteException e) {
            e.printStackTrace();
        }
    }

    /* JADX INFO: Access modifiers changed from: private */
    public void handleStringCallbackComplete(String value, IStringCallback callback) {
        if (callback == null) {
            return;
        }
        try {
            callback.onComplete(value);
        } catch (RemoteException unused) {
            handleStringCallbackFailure(IRongCoreEnum.CoreErrorCode.IPC_DISCONNECT.getValue(), callback);
        }
    }

    /* JADX INFO: Access modifiers changed from: private */
    public void handleStringCallbackFailure(int errorCode, IStringCallback callback) {
        if (callback == null) {
            return;
        }
        try {
            callback.onFailure(errorCode);
        } catch (RemoteException e) {
            e.printStackTrace();
        }
    }

    /* JADX INFO: Access modifiers changed from: private */
    public void handleResultCallbackComplete(Parcelable parcelable, io.rong.imlib.IResultCallback callback) {
        if (callback == null) {
            return;
        }
        try {
            callback.onComplete(new RemoteModelWrap(parcelable));
        } catch (RemoteException e) {
            try {
                callback.onFailure(IRongCoreEnum.CoreErrorCode.IPC_DISCONNECT.getValue());
            } catch (RemoteException unused) {
                e.printStackTrace();
            }
        }
    }

    /* JADX INFO: Access modifiers changed from: private */
    public void handleResultCallbackFailure(int errorCode, io.rong.imlib.IResultCallback callback) {
        if (callback == null) {
            return;
        }
        try {
            callback.onFailure(errorCode);
        } catch (RemoteException e) {
            e.printStackTrace();
        }
    }

    /* JADX INFO: Access modifiers changed from: private */
    public void handleModifyMessageCallback(int code, Message message, IModifyMessageCallback callback) {
        if (callback == null) {
            return;
        }
        try {
            callback.onComplete(code, message);
        } catch (RemoteException e) {
            e.printStackTrace();
        }
    }

    /* JADX INFO: Access modifiers changed from: private */
    public void handleOperationCallback(int code, IOperationCallback callback) {
        if (callback == null) {
            return;
        }
        try {
            if (code == 0) {
                callback.onComplete();
            } else {
                callback.onFailure(code);
            }
        } catch (RemoteException e) {
            if (code == 0) {
                try {
                    callback.onFailure(IRongCoreEnum.CoreErrorCode.IPC_DISCONNECT.getValue());
                } catch (RemoteException unused) {
                    e.printStackTrace();
                }
            }
        }
    }

    /* JADX INFO: Access modifiers changed from: private */
    public void handleExamineCallback(int code, int processCode, List<String> errorKeys, IExamineCallback callback) {
        if (callback == null) {
            return;
        }
        try {
            if (code == 0) {
                callback.onComplete(processCode);
            } else {
                callback.onFailure(code, errorKeys);
            }
        } catch (RemoteException e) {
            if (code == 0) {
                try {
                    callback.onFailure(IRongCoreEnum.CoreErrorCode.IPC_DISCONNECT.getValue(), Collections.emptyList());
                } catch (RemoteException unused) {
                    e.printStackTrace();
                }
            }
        }
    }

    /* JADX INFO: Access modifiers changed from: private */
    /* renamed from: handleOperationExCallback, reason: merged with bridge method [inline-methods] and merged with bridge method [inline-methods] and merged with bridge method [inline-methods] and merged with bridge method [inline-methods] */
    public void m343lambda$joinGroup$25$iorongimlibNativeClient(int code, int processCode, String data, IOperationCallbackEx callback) {
        if (callback == null) {
            return;
        }
        try {
            if (code == 0) {
                callback.onComplete(processCode);
            } else {
                callback.onFailure(code, data);
            }
        } catch (RemoteException e) {
            if (code == 0) {
                try {
                    callback.onFailure(IRongCoreEnum.CoreErrorCode.IPC_DISCONNECT.getValue(), "");
                } catch (RemoteException unused) {
                    e.printStackTrace();
                }
            }
        }
    }

    private void handleOperationExCallback(int code, IOperationCallbackEx callback) {
        m343lambda$joinGroup$25$iorongimlibNativeClient(code, 0, "", callback);
    }

    /* JADX INFO: Access modifiers changed from: private */
    public void handleProgressResultCallbackComplete(List list, IProgressResultCallback callback) {
        int sizeFromObject;
        if (callback == null) {
            return;
        }
        if (list != null) {
            try {
                ArrayList arrayList = new ArrayList();
                loop0: while (true) {
                    sizeFromObject = 0;
                    for (Object obj : list) {
                        arrayList.add(obj);
                        sizeFromObject += getSizeFromObject(obj);
                        if (sizeFromObject >= MAX_SIZE_OF_MESSAGE_CONTENT || arrayList.size() >= 20) {
                            break;
                        }
                    }
                    callback.onNext(arrayList);
                    arrayList.clear();
                }
                if (sizeFromObject > 0) {
                    callback.onNext(arrayList);
                    arrayList.clear();
                }
            } catch (RemoteException e) {
                e.printStackTrace();
                return;
            } catch (RuntimeException unused) {
                handleProgressResultCallbackFailure(IRongCoreEnum.CoreErrorCode.IPC_DISCONNECT.getValue(), callback);
                return;
            }
        }
        callback.onComplete();
    }

    /* JADX INFO: Access modifiers changed from: private */
    public void handleProgressExResultCallbackComplete(List list, int totalCount, IProgressExResultCallback callback) {
        int sizeFromObject;
        if (callback == null) {
            return;
        }
        if (list != null) {
            try {
                ArrayList arrayList = new ArrayList();
                loop0: while (true) {
                    sizeFromObject = 0;
                    for (Object obj : list) {
                        arrayList.add(obj);
                        sizeFromObject += getSizeFromObject(obj);
                        if (sizeFromObject >= MAX_SIZE_OF_MESSAGE_CONTENT || arrayList.size() >= 20) {
                            break;
                        }
                    }
                    callback.onNext(arrayList);
                    arrayList.clear();
                }
                if (sizeFromObject > 0) {
                    callback.onNext(arrayList);
                    arrayList.clear();
                }
            } catch (RemoteException e) {
                e.printStackTrace();
                return;
            } catch (RuntimeException unused) {
                handleProgressExResultCallbackFailure(IRongCoreEnum.CoreErrorCode.IPC_DISCONNECT.getValue(), callback);
                return;
            }
        }
        Map map = new HashMap();
        map.put("totalCount", Integer.valueOf(totalCount));
        callback.onComplete(map);
    }

    /* JADX INFO: Access modifiers changed from: private */
    public void handlePageResultCallbackComplete(List list, String pageToken, int count, IPageResultCallback callback) {
        int sizeFromObject;
        if (callback == null) {
            return;
        }
        if (list != null) {
            try {
                ArrayList arrayList = new ArrayList();
                loop0: while (true) {
                    sizeFromObject = 0;
                    for (Object obj : list) {
                        arrayList.add(obj);
                        sizeFromObject += getSizeFromObject(obj);
                        if (sizeFromObject >= MAX_SIZE_OF_MESSAGE_CONTENT || arrayList.size() >= 20) {
                            break;
                        }
                    }
                    callback.onNext(arrayList);
                    arrayList.clear();
                }
                if (sizeFromObject > 0) {
                    callback.onNext(arrayList);
                    arrayList.clear();
                }
            } catch (RemoteException e) {
                e.printStackTrace();
                return;
            } catch (RuntimeException unused) {
                handlePageResultCallbackFailure(IRongCoreEnum.CoreErrorCode.IPC_DISCONNECT.getValue(), callback);
                return;
            }
        }
        callback.onComplete(pageToken, count);
    }

    /* JADX INFO: Access modifiers changed from: private */
    public void handlePageResultCallbackFailure(int errorCode, IPageResultCallback callback) {
        if (callback == null) {
            return;
        }
        try {
            callback.onFailure(errorCode);
        } catch (RemoteException e) {
            e.printStackTrace();
        }
    }

    /* JADX INFO: Access modifiers changed from: private */
    public void handleGetMessageReaderV4CallbackComplete(int totalCount, int readCount, List<GroupMessageReader> list, IGetMessageReaderV4Callback callback) {
        int sizeFromObject;
        if (callback == null) {
            return;
        }
        if (list != null) {
            try {
                ArrayList arrayList = new ArrayList();
                loop0: while (true) {
                    sizeFromObject = 0;
                    for (GroupMessageReader groupMessageReader : list) {
                        arrayList.add(groupMessageReader);
                        sizeFromObject += getSizeFromObject(groupMessageReader);
                        if (sizeFromObject >= MAX_SIZE_OF_MESSAGE_CONTENT || arrayList.size() >= 20) {
                            break;
                        }
                    }
                    callback.onNext(arrayList);
                    arrayList.clear();
                }
                if (sizeFromObject > 0) {
                    callback.onNext(arrayList);
                    arrayList.clear();
                }
            } catch (RemoteException e) {
                e.printStackTrace();
                return;
            } catch (RuntimeException unused) {
                handleGetMessageReaderV4CallbackFailure(IRongCoreEnum.CoreErrorCode.IPC_DISCONNECT.getValue(), callback);
                return;
            }
        }
        callback.onComplete(totalCount, readCount);
    }

    private void handleSendReadReceiptMessageCallbackFailure(int errorCode, ISendReadReceiptMessageCallback callback) {
        if (callback == null) {
            return;
        }
        try {
            callback.onError(errorCode);
        } catch (RemoteException e) {
            e.printStackTrace();
        }
    }

    private void handleGroupCallSignalCallbackFailure(int errorCode, IGroupCallSignalCallBack callback) {
        if (callback == null) {
            return;
        }
        try {
            callback.onError(errorCode);
        } catch (RemoteException e) {
            e.printStackTrace();
        }
    }

    private void handleUpdateUserProfileCallbackComplete(IUpdateUserProfileCallback callback) {
        if (callback == null) {
            return;
        }
        try {
            callback.onCallback();
        } catch (RemoteException e) {
            try {
                callback.onFail(IRongCoreEnum.CoreErrorCode.IPC_DISCONNECT.getValue(), Collections.EMPTY_LIST);
            } catch (RemoteException unused) {
                e.printStackTrace();
            }
        }
    }

    private void handleUpdateUserProfileCallbackFailure(int errorCode, List<String> errorKey, IUpdateUserProfileCallback callback) {
        if (callback == null) {
            return;
        }
        try {
            callback.onFail(errorCode, errorKey);
        } catch (RemoteException e) {
            e.printStackTrace();
        }
    }

    private int getSizeFromObject(Object object) {
        if (object == null) {
            return 51200;
        }
        if (object instanceof Message) {
            return getSizeFromMessage((Message) object, 51200);
        }
        if (object instanceof Conversation) {
            return getSizeFromConversation((Conversation) object, 51200);
        }
        if (object instanceof SearchConversationResult) {
            return getSizeFromConversation(((SearchConversationResult) object).getConversation(), 51200);
        }
        return 51200;
    }

    private int getSizeFromMessage(final Message message, final int fallback) {
        return message == null ? fallback : getSizeFromMessageContent(message.getContent(), fallback);
    }

    private int getSizeFromConversation(final Conversation conversation, final int fallback) {
        return conversation == null ? fallback : getSizeFromMessageContent(conversation.getLatestMessage(), fallback);
    }

    private int getSizeFromMessageContent(final MessageContent content, final int fallback) {
        byte[] rawJsonData;
        if (content == null || (rawJsonData = content.getRawJsonData()) == null) {
            return fallback;
        }
        int length = rawJsonData.length;
        content.setRawJsonData(null);
        if (length <= 0) {
            return 1;
        }
        return length;
    }

    /* JADX INFO: Access modifiers changed from: private */
    public void handleProgressResultCallbackFailure(int errorCode, IProgressResultCallback callback) {
        if (callback == null) {
            return;
        }
        try {
            callback.onFailure(errorCode);
        } catch (RemoteException e) {
            e.printStackTrace();
        }
    }

    /* JADX INFO: Access modifiers changed from: private */
    public void handleProgressExResultCallbackFailure(int errorCode, IProgressExResultCallback callback) {
        if (callback == null) {
            return;
        }
        try {
            callback.onFailure(errorCode);
        } catch (RemoteException e) {
            e.printStackTrace();
        }
    }

    /* JADX INFO: Access modifiers changed from: private */
    public void handleGetMessageReaderV4CallbackFailure(int errorCode, IGetMessageReaderV4Callback callback) {
        if (callback == null) {
            return;
        }
        try {
            callback.onFailure(errorCode);
        } catch (RemoteException e) {
            e.printStackTrace();
        }
    }

    public void getUnreadCount(final Conversation.ConversationType conversationType, final String targetId, String channelId, final IIntegerCallback callback) {
        if (!this.nativeObj.isSoLoadFinished()) {
            RLog.e(TAG, "Not call init, or so file load failed.");
            handleIntegerCallbackFailure(IRongCoreEnum.CoreErrorCode.BIZ_ERROR_CLIENT_NOT_INIT.getValue(), callback);
            return;
        }
        int iErrorCodeForTypeAndTargetId = errorCodeForTypeAndTargetId(conversationType, targetId);
        if (iErrorCodeForTypeAndTargetId != 0) {
            handleIntegerCallbackFailure(iErrorCodeForTypeAndTargetId, callback);
        } else {
            final String strDefaultChannelID = LibParamsVerify.defaultChannelID(conversationType, channelId);
            WorkThreadPool.getInstance().execute(new IAction() { // from class: io.rong.imlib.NativeClient.37
                @Override // io.rong.imlib.thread.IAction
                public void action() {
                    NativeClient.this.handleIntegerCallbackComplete(NativeClient.this.nativeObj.GetUnreadCount(new NativeObject.ConversationQueryParam[]{NativeClient.this.createConversationQueryParam(conversationType.getValue(), targetId, strDefaultChannelID)}, new int[0]), callback);
                }
            });
        }
    }

    /* JADX INFO: Access modifiers changed from: private */
    public NativeObject.ConversationQueryParam createConversationQueryParam(int conversationType, String targetId, String channelId) {
        NativeObject.ConversationQueryParam conversationQueryParam = new NativeObject.ConversationQueryParam();
        conversationQueryParam.setTargetId(targetId);
        conversationQueryParam.setConversationType(conversationType);
        conversationQueryParam.setChannelId(channelId);
        conversationQueryParam.setChannelIdValid(!channelId.isEmpty());
        return conversationQueryParam;
    }

    public void getMessageCount(final Conversation.ConversationType conversationType, final String targetId, String channelId, final IIntegerCallback callback) {
        if (!this.nativeObj.isSoLoadFinished()) {
            RLog.e(TAG, "Not call init, or so file load failed.");
            handleIntegerCallbackFailure(IRongCoreEnum.CoreErrorCode.BIZ_ERROR_CLIENT_NOT_INIT.getValue(), callback);
            return;
        }
        int iErrorCodeForTypeAndTargetId = errorCodeForTypeAndTargetId(conversationType, targetId);
        if (iErrorCodeForTypeAndTargetId != 0) {
            handleIntegerCallbackFailure(iErrorCodeForTypeAndTargetId, callback);
        } else {
            final String strDefaultChannelID = LibParamsVerify.defaultChannelID(conversationType, channelId);
            WorkThreadPool.getInstance().execute(new IAction() { // from class: io.rong.imlib.NativeClient.38
                @Override // io.rong.imlib.thread.IAction
                public void action() {
                    NativeClient.this.handleIntegerCallbackComplete(NativeClient.this.nativeObj.GetMessageCount(targetId, conversationType.getValue(), strDefaultChannelID), callback);
                }
            });
        }
    }

    public void getTotalUnreadCount(final Conversation[] conversations, final IIntegerCallback callback) {
        if (!this.nativeObj.isSoLoadFinished()) {
            RLog.e(TAG, "Not call init, or so file load failed.");
            handleIntegerCallbackFailure(IRongCoreEnum.CoreErrorCode.BIZ_ERROR_CLIENT_NOT_INIT.getValue(), callback);
        } else if (conversations == null) {
            RLog.e(TAG, "'conversations' in getTotalUnreadCount() should not be null!");
            handleIntegerCallbackComplete(-1, callback);
        } else {
            WorkThreadPool.getInstance().execute(new IAction() { // from class: io.rong.imlib.NativeClient.39
                @Override // io.rong.imlib.thread.IAction
                public void action() {
                    NativeObject.Conversation[] conversationArr = new NativeObject.Conversation[conversations.length];
                    for (int i = 0; i < conversations.length; i++) {
                        NativeObject.Conversation conversation = new NativeObject.Conversation();
                        conversation.setConversationType(conversations[i].getConversationType().getValue());
                        conversation.setTargetId(conversations[i].getTargetId());
                        conversation.setChannelId(LibParamsVerify.defaultChannelID(conversations[i]));
                        conversationArr[i] = conversation;
                    }
                    NativeClient.this.handleIntegerCallbackComplete(NativeClient.this.nativeObj.GetDNDUnreadCount(conversationArr), callback);
                }
            });
        }
    }

    public void getUnreadCount(final String channelId, final Conversation.ConversationType[] conversationTypes, final IIntegerCallback callback) {
        if (!this.nativeObj.isSoLoadFinished()) {
            RLog.e(TAG, "Not call init, or so file load failed.");
            handleIntegerCallbackFailure(IRongCoreEnum.CoreErrorCode.BIZ_ERROR_CLIENT_NOT_INIT.getValue(), callback);
            return;
        }
        int iErrorCodeForTypeList = errorCodeForTypeList(conversationTypes);
        if (iErrorCodeForTypeList != 0) {
            handleIntegerCallbackFailure(iErrorCodeForTypeList, callback);
        } else {
            WorkThreadPool.getInstance().execute(new IAction() { // from class: io.rong.imlib.NativeClient.40
                @Override // io.rong.imlib.thread.IAction
                public void action() {
                    NativeObject.ConversationQueryParam[] conversationQueryParamArr = new NativeObject.ConversationQueryParam[conversationTypes.length];
                    for (int i = 0; i < conversationTypes.length; i++) {
                        NativeObject.ConversationQueryParam conversationQueryParam = new NativeObject.ConversationQueryParam();
                        conversationQueryParam.setConversationType(conversationTypes[i].getValue());
                        conversationQueryParam.setChannelId(LibParamsVerify.defaultChannelID(conversationTypes[i], channelId));
                        conversationQueryParam.setChannelIdValid(!r4.isEmpty());
                        conversationQueryParamArr[i] = conversationQueryParam;
                    }
                    NativeClient.this.handleIntegerCallbackComplete(NativeClient.this.nativeObj.GetUnreadCount(conversationQueryParamArr, new int[0]), callback);
                }
            });
        }
    }

    public void getUnreadCount(final String channelId, final boolean withDND, final Conversation.ConversationType[] conversationTypes, final IIntegerCallback callback) {
        if (!this.nativeObj.isSoLoadFinished()) {
            RLog.e(TAG, "Not call init, or so file load failed.");
            handleIntegerCallbackFailure(IRongCoreEnum.CoreErrorCode.BIZ_ERROR_CLIENT_NOT_INIT.getValue(), callback);
            return;
        }
        int iErrorCodeForTypeList = errorCodeForTypeList(conversationTypes);
        if (iErrorCodeForTypeList != 0) {
            handleIntegerCallbackFailure(iErrorCodeForTypeList, callback);
        } else {
            WorkThreadPool.getInstance().execute(new IAction() { // from class: io.rong.imlib.NativeClient.41
                @Override // io.rong.imlib.thread.IAction
                public void action() {
                    NativeObject.ConversationQueryParam[] conversationQueryParamArr = new NativeObject.ConversationQueryParam[conversationTypes.length];
                    for (int i = 0; i < conversationTypes.length; i++) {
                        NativeObject.ConversationQueryParam conversationQueryParam = new NativeObject.ConversationQueryParam();
                        conversationQueryParam.setConversationType(conversationTypes[i].getValue());
                        String strDefaultChannelID = LibParamsVerify.defaultChannelID(conversationTypes[i], channelId);
                        conversationQueryParam.setChannelId(strDefaultChannelID);
                        conversationQueryParam.setChannelIdValid(true ^ strDefaultChannelID.isEmpty());
                        conversationQueryParamArr[i] = conversationQueryParam;
                    }
                    NativeClient.this.handleIntegerCallbackComplete(NativeClient.this.nativeObj.GetUnreadCount(conversationQueryParamArr, !withDND ? new int[]{IRongCoreEnum.PushNotificationLevel.PUSH_NOTIFICATION_LEVEL_ALL_MESSAGE.getValue(), IRongCoreEnum.PushNotificationLevel.PUSH_NOTIFICATION_LEVEL_DEFAULT.getValue()} : new int[0]), callback);
                }
            });
        }
    }

    public void getLatestMessages(Conversation.ConversationType conversationType, String targetId, String channelId, int count, IProgressResultCallback callback) {
        getHistoryMessages(conversationType, targetId, channelId, -1L, count, callback);
    }

    public void getHistoryMessages(final Conversation.ConversationType conversationType, String targetId, String channelId, final long oldestMessageId, final int count, final IProgressResultCallback callback) {
        if (!this.nativeObj.isSoLoadFinished()) {
            RLog.e(TAG, "Not call init, or so file load failed.");
            handleProgressResultCallbackFailure(IRongCoreEnum.CoreErrorCode.BIZ_ERROR_CLIENT_NOT_INIT.getValue(), callback);
            return;
        }
        int iErrorCodeForTypeAndTargetId = errorCodeForTypeAndTargetId(conversationType, targetId);
        if (iErrorCodeForTypeAndTargetId != 0) {
            handleProgressResultCallbackFailure(iErrorCodeForTypeAndTargetId, callback);
            return;
        }
        final String strTrim = targetId.trim();
        final String strDefaultChannelID = LibParamsVerify.defaultChannelID(conversationType, channelId);
        WorkThreadPool.getInstance().execute(new IAction() { // from class: io.rong.imlib.NativeClient.42
            @Override // io.rong.imlib.thread.IAction
            public void action() {
                NativeClient.this.handleProgressResultCallbackComplete(NativeClient.this.convertMsgFromNativeMessage(NativeClient.this.nativeObj.GetHistoryMessagesEx(strTrim, conversationType.getValue(), "", oldestMessageId, count, true, strDefaultChannelID)), callback);
            }
        });
    }

    public List<Message> getHistoryMessages(Conversation.ConversationType conversationType, String targetId, String channelId, String objectName, long oldestMessageId, int count) {
        if (!this.nativeObj.isSoLoadFinished()) {
            RLog.e(TAG, "Not call init, or so file load failed.");
            return Collections.emptyList();
        }
        if (errorCodeForTypeAndTargetId(conversationType, targetId) != 0) {
            return Collections.emptyList();
        }
        if (errorCodeForString(objectName) != 0) {
            return Collections.emptyList();
        }
        return convertMsgFromNativeMessage(this.nativeObj.GetHistoryMessagesEx(targetId.trim(), conversationType.getValue(), objectName, oldestMessageId, count, true, LibParamsVerify.defaultChannelID(conversationType, channelId)));
    }

    public void getHistoryMessages(final Conversation.ConversationType conversationType, String targetId, String channelId, final String objectName, final long oldestMessageId, final int count, final boolean direction, final IProgressResultCallback callback) {
        if (!this.nativeObj.isSoLoadFinished()) {
            RLog.e(TAG, "Not call init, or so file load failed.");
            handleProgressResultCallbackFailure(IRongCoreEnum.CoreErrorCode.BIZ_ERROR_CLIENT_NOT_INIT.getValue(), callback);
            return;
        }
        int iErrorCodeForTypeAndTargetId = errorCodeForTypeAndTargetId(conversationType, targetId);
        if (iErrorCodeForTypeAndTargetId != 0) {
            handleProgressResultCallbackFailure(iErrorCodeForTypeAndTargetId, callback);
            return;
        }
        int iErrorCodeForString = errorCodeForString(objectName);
        if (iErrorCodeForString != 0) {
            handleProgressResultCallbackFailure(iErrorCodeForString, callback);
            return;
        }
        final String strTrim = targetId.trim();
        final String strDefaultChannelID = LibParamsVerify.defaultChannelID(conversationType, channelId);
        WorkThreadPool.getInstance().execute(new IAction() { // from class: io.rong.imlib.NativeClient.43
            @Override // io.rong.imlib.thread.IAction
            public void action() {
                NativeClient.this.handleProgressResultCallbackComplete(NativeClient.this.convertMsgFromNativeMessage(NativeClient.this.nativeObj.GetHistoryMessagesEx(strTrim, conversationType.getValue(), objectName, oldestMessageId, count, direction, strDefaultChannelID)), callback);
            }
        });
    }

    public void getHistoryMessages(final Conversation.ConversationType conversationType, String targetId, String channelId, List<String> objectNames, final long timestamp, final int count, final boolean direction, final IProgressResultCallback callback) {
        String[] strArr;
        if (!this.nativeObj.isSoLoadFinished()) {
            RLog.e(TAG, "Not call init, or so file load failed.");
            handleProgressResultCallbackFailure(IRongCoreEnum.CoreErrorCode.BIZ_ERROR_CLIENT_NOT_INIT.getValue(), callback);
            return;
        }
        int iErrorCodeForTypeAndTargetId = errorCodeForTypeAndTargetId(conversationType, targetId);
        if (iErrorCodeForTypeAndTargetId != 0) {
            handleProgressResultCallbackFailure(iErrorCodeForTypeAndTargetId, callback);
            return;
        }
        final String strTrim = targetId.trim();
        int size = objectNames.size();
        if (size == 0) {
            strArr = new String[]{""};
        } else {
            strArr = (String[]) objectNames.toArray(new String[size]);
        }
        final String[] strArr2 = strArr;
        final String strDefaultChannelID = LibParamsVerify.defaultChannelID(conversationType, channelId);
        WorkThreadPool.getInstance().execute(new IAction() { // from class: io.rong.imlib.NativeClient.44
            @Override // io.rong.imlib.thread.IAction
            public void action() {
                NativeClient.this.handleProgressResultCallbackComplete(NativeClient.this.convertMsgFromNativeMessage(NativeClient.this.nativeObj.GetHistoryMessagesByObjectNames(strTrim, conversationType.getValue(), strArr2, timestamp, count, direction, strDefaultChannelID)), callback);
            }
        });
    }

    public void getMessages(final Conversation.ConversationType conversationType, String targetId, String channelId, final long timestamp, final int count, final boolean direction, final IProgressResultCallback callback) {
        if (!this.nativeObj.isSoLoadFinished()) {
            RLog.e(TAG, "Not call init, or so file load failed.");
            handleProgressResultCallbackFailure(IRongCoreEnum.CoreErrorCode.BIZ_ERROR_CLIENT_NOT_INIT.getValue(), callback);
            return;
        }
        int iErrorCodeForTypeAndTargetId = errorCodeForTypeAndTargetId(conversationType, targetId);
        if (iErrorCodeForTypeAndTargetId != 0) {
            handleProgressResultCallbackFailure(iErrorCodeForTypeAndTargetId, callback);
            return;
        }
        final String strDefaultChannelID = LibParamsVerify.defaultChannelID(conversationType, channelId);
        final String strTrim = targetId.trim();
        WorkThreadPool.getInstance().execute(new IAction() { // from class: io.rong.imlib.NativeClient.45
            @Override // io.rong.imlib.thread.IAction
            public void action() {
                NativeClient.this.handleProgressResultCallbackComplete(NativeClient.this.convertMsgFromNativeMessage(NativeClient.this.nativeObj.GetMessages(strTrim, conversationType.getValue(), timestamp, count, direction, strDefaultChannelID)), callback);
            }
        });
    }

    public void getRemoteHistoryMessages(final Conversation.ConversationType conversationType, String targetId, String channelId, final long dataTime, final int count, final IRemoteMessageResultCallback<List<Message>, Long, Boolean> callback) {
        if (!this.nativeObj.isSoLoadFinished()) {
            RLog.e(TAG, "Not call init, or so file load failed.");
            if (callback != null) {
                callback.onError(IRongCoreEnum.CoreErrorCode.BIZ_ERROR_CLIENT_NOT_INIT.getValue());
                return;
            }
            return;
        }
        RLog.i(TAG, "getRemoteHistoryMessages call");
        int iErrorCodeForTypeAndTargetId = errorCodeForTypeAndTargetId(conversationType, targetId);
        if (iErrorCodeForTypeAndTargetId != 0) {
            if (callback != null) {
                callback.onError(iErrorCodeForTypeAndTargetId);
            }
        } else if (NavigationClient.getInstance().isGetRemoteHistoryEnabled(mContext) || Conversation.ConversationType.ULTRA_GROUP.equals(conversationType)) {
            final String strTrim = targetId.trim();
            final String strDefaultChannelID = LibParamsVerify.defaultChannelID(conversationType, channelId);
            WorkThreadPool.getInstance().execute(new IAction() { // from class: io.rong.imlib.NativeClient.46
                @Override // io.rong.imlib.thread.IAction
                public void action() {
                    NativeClient.this.nativeObj.LoadHistoryMessage(strTrim, conversationType.getValue(), dataTime, count, new NativeObject.HistoryMessageListener() { // from class: io.rong.imlib.NativeClient.46.1
                        @Override // io.rong.imlib.NativeObject.HistoryMessageListener
                        public void onReceived(NativeObject.Message[] messages, long timestamp, boolean hasMsg) {
                            List listConvertMsgFromNativeMessage = NativeClient.this.convertMsgFromNativeMessage(messages);
                            if (callback != null) {
                                callback.onSuccess(listConvertMsgFromNativeMessage, Long.valueOf(timestamp), Boolean.valueOf(hasMsg));
                            }
                        }

                        @Override // io.rong.imlib.NativeObject.HistoryMessageListener
                        public void onError(int status) {
                            if (callback != null) {
                                callback.onError(status);
                            }
                        }
                    }, strDefaultChannelID);
                }
            });
        } else if (callback != null) {
            callback.onError(IRongCoreEnum.CoreErrorCode.MSG_ROAMING_SERVICE_UNAVAILABLE.getValue());
        }
    }

    public void getRemoteHistoryMessages(final Conversation.ConversationType conversationType, String targetId, String channelId, final RemoteHistoryMsgOption remoteHistoryMsgOption, final IRemoteMessageResultCallback<List<Message>, Long, Boolean> callback) {
        if (!this.nativeObj.isSoLoadFinished()) {
            RLog.e(TAG, "Not call init, or so file load failed.");
            if (callback != null) {
                callback.onError(IRongCoreEnum.CoreErrorCode.BIZ_ERROR_CLIENT_NOT_INIT.getValue());
                return;
            }
            return;
        }
        RLog.i(TAG, "getRemoteHistoryMessages call");
        int iErrorCodeForTypeAndTargetId = errorCodeForTypeAndTargetId(conversationType, targetId);
        if (iErrorCodeForTypeAndTargetId != 0) {
            if (callback != null) {
                callback.onError(iErrorCodeForTypeAndTargetId);
            }
        } else if (NavigationClient.getInstance().isGetRemoteHistoryEnabled(mContext) || Conversation.ConversationType.ULTRA_GROUP.equals(conversationType)) {
            final String strTrim = targetId.trim();
            final String strDefaultChannelID = LibParamsVerify.defaultChannelID(conversationType, channelId);
            WorkThreadPool.getInstance().execute(new IAction() { // from class: io.rong.imlib.NativeClient.47
                @Override // io.rong.imlib.thread.IAction
                public void action() {
                    NativeClient.this.nativeObj.LoadHistoryMessageOption(strTrim, conversationType.getValue(), remoteHistoryMsgOption.getDataTime(), remoteHistoryMsgOption.getConversationCount(conversationType), remoteHistoryMsgOption.getOrder(), remoteHistoryMsgOption.isIncludeLocalExistMessage(), new NativeObject.HistoryMessageListener() { // from class: io.rong.imlib.NativeClient.47.1
                        @Override // io.rong.imlib.NativeObject.HistoryMessageListener
                        public void onReceived(NativeObject.Message[] messages, long timestamp, boolean hasMsg) {
                            List listConvertMsgFromNativeMessage = NativeClient.this.convertMsgFromNativeMessage(messages);
                            if (callback != null) {
                                callback.onSuccess(listConvertMsgFromNativeMessage, Long.valueOf(timestamp), Boolean.valueOf(hasMsg));
                            }
                        }

                        @Override // io.rong.imlib.NativeObject.HistoryMessageListener
                        public void onError(int status) {
                            if (callback != null) {
                                callback.onError(status);
                            }
                        }
                    }, strDefaultChannelID, remoteHistoryMsgOption.isNeedList());
                }
            });
        } else if (callback != null) {
            callback.onError(IRongCoreEnum.CoreErrorCode.MSG_ROAMING_SERVICE_UNAVAILABLE.getValue());
        }
    }

    public void getBatchLocalMessage(final Conversation.ConversationType conversationType, final String targetId, String channelId, final List<String> messageUIDs, final IProgressResultCallback callback) {
        if (!this.nativeObj.isSoLoadFinished()) {
            RLog.e(TAG, "Not call init, or so file load failed.");
            handleProgressResultCallbackFailure(IRongCoreEnum.CoreErrorCode.BIZ_ERROR_CLIENT_NOT_INIT.getValue(), callback);
            return;
        }
        RLog.d(TAG, "getBatchLocalMessage call");
        int iErrorCodeForTypeAndTargetId = errorCodeForTypeAndTargetId(conversationType, targetId);
        if (iErrorCodeForTypeAndTargetId != 0) {
            handleProgressResultCallbackFailure(iErrorCodeForTypeAndTargetId, callback);
        } else {
            final String strDefaultChannelID = LibParamsVerify.defaultChannelID(conversationType, channelId);
            WorkThreadPool.getInstance().execute(new IAction() { // from class: io.rong.imlib.NativeClient.48
                @Override // io.rong.imlib.thread.IAction
                public void action() {
                    NativeClient.this.handleProgressResultCallbackComplete(NativeClient.this.convertMsgFromNativeMessage(NativeClient.this.nativeObj.GetMessageByMsgUIds(targetId.trim(), strDefaultChannelID, conversationType.getValue(), (String[]) messageUIDs.toArray(new String[0]))), callback);
                }
            });
        }
    }

    public void setPushSetting(final int key, final String value, final IResultCallback<Long> resultCallback) {
        if (!this.nativeObj.isSoLoadFinished()) {
            RLog.e(TAG, "Not call init, or so file load failed.");
            if (resultCallback != null) {
                resultCallback.onError(IRongCoreEnum.CoreErrorCode.BIZ_ERROR_CLIENT_NOT_INIT.getValue());
                return;
            }
            return;
        }
        ProtocolSingleThreadPool.getInstance().execute(new IAction() { // from class: io.rong.imlib.NativeClient.49
            @Override // io.rong.imlib.thread.IAction
            public void action() {
                NativeClient.this.nativeObj.SetPushSetting(key, value, new NativeObject.SetPushSettingListener() { // from class: io.rong.imlib.NativeClient.49.1
                    @Override // io.rong.imlib.NativeObject.SetPushSettingListener
                    public void onSuccess(long version) {
                        if (resultCallback != null) {
                            resultCallback.onSuccess(Long.valueOf(version));
                        }
                    }

                    @Override // io.rong.imlib.NativeObject.SetPushSettingListener
                    public void onError(int code) {
                        if (resultCallback != null) {
                            resultCallback.onError(code);
                        }
                    }
                });
            }
        });
    }

    public void getPushSetting(final int key, final IStringCallback callback) {
        if (!this.nativeObj.isSoLoadFinished()) {
            RLog.e(TAG, "Not call init, or so file load failed.");
            handleStringCallbackFailure(IRongCoreEnum.CoreErrorCode.BIZ_ERROR_CLIENT_NOT_INIT.getValue(), callback);
        } else {
            WorkThreadPool.getInstance().execute(new IAction() { // from class: io.rong.imlib.NativeClient.50
                @Override // io.rong.imlib.thread.IAction
                public void action() {
                    NativeClient.this.handleStringCallbackComplete(NativeClient.this.nativeObj.GetPushSetting(key), callback);
                }
            });
        }
    }

    public boolean deleteMessages(int[] messageIds) {
        if (!this.nativeObj.isSoLoadFinished()) {
            RLog.e(TAG, "Not call init, or so file load failed.");
            return false;
        }
        if (messageIds == null || messageIds.length == 0) {
            return false;
        }
        int length = messageIds.length;
        long[] jArr = new long[length];
        for (int i = 0; i < length; i++) {
            jArr[i] = messageIds[i];
        }
        return this.nativeObj.DeleteMessages(jArr);
    }

    public void deleteMessage(final Conversation.ConversationType conversationType, final String targetId, String channelId, final IBooleanCallback callback) {
        if (!this.nativeObj.isSoLoadFinished()) {
            RLog.e(TAG, "Not call init, or so file load failed.");
            handleBooleanCallbackFailure(IRongCoreEnum.CoreErrorCode.BIZ_ERROR_CLIENT_NOT_INIT.getValue(), callback);
        } else {
            final String strDefaultChannelID = LibParamsVerify.defaultChannelID(conversationType, channelId);
            ProtocolSingleThreadPool.getInstance().execute(new IAction() { // from class: io.rong.imlib.NativeClient.51
                @Override // io.rong.imlib.thread.IAction
                public void action() {
                    NativeClient.this.handleBooleanCallbackComplete(NativeClient.this.nativeObj.ClearMessages(conversationType.getValue(), targetId, true, strDefaultChannelID), callback);
                }
            });
        }
    }

    public void deleteMessages(final Conversation.ConversationType conversationType, final String targetId, String channelId, Message[] messages, final OperationCallback callback) {
        if (!this.nativeObj.isSoLoadFinished()) {
            RLog.e(TAG, "Not call init, or so file load failed.");
            if (callback != null) {
                callback.onError(IRongCoreEnum.CoreErrorCode.BIZ_ERROR_CLIENT_NOT_INIT.getValue());
                return;
            }
            return;
        }
        int iErrorCodeForTypeAndTargetId = errorCodeForTypeAndTargetId(conversationType, targetId);
        if (iErrorCodeForTypeAndTargetId != 0) {
            if (callback != null) {
                callback.onError(iErrorCodeForTypeAndTargetId);
                return;
            }
            return;
        }
        if (messages == null || messages.length == 0) {
            if (callback != null) {
                callback.onError(IRongCoreEnum.CoreErrorCode.RC_INVALID_PARAMETER_MESSAGE_LIST.getValue());
                return;
            }
            return;
        }
        final ArrayList arrayList = new ArrayList();
        StringBuilder sb = new StringBuilder();
        for (Message message : messages) {
            if (message != null) {
                NativeObject.Message message2 = new NativeObject.Message();
                message2.setUId(message.getUId());
                message2.setSentTime(message.getSentTime());
                message2.setMessageDirection(message.getMessageDirection().equals(Message.MessageDirection.RECEIVE));
                arrayList.add(message2);
                sb.append(message.getUId()).append("/");
            }
        }
        final String strDefaultChannelID = LibParamsVerify.defaultChannelID(conversationType, channelId);
        FwLog.write(5, 0, FwLog.LogTag.L_DELETE_MESSAGES_S.getTag(), "messageUIds:", sb.toString());
        ProtocolSingleThreadPool.getInstance().execute(new IAction() { // from class: io.rong.imlib.NativeClient.52
            @Override // io.rong.imlib.thread.IAction
            public void action() {
                NativeClient.this.nativeObj.DeleteRemoteMessages(conversationType.getValue(), targetId, (NativeObject.Message[]) arrayList.toArray(new NativeObject.Message[0]), true, new NativeObject.PublishAckListener() { // from class: io.rong.imlib.NativeClient.52.1
                    @Override // io.rong.imlib.NativeObject.PublishAckListener
                    public void operationComplete(int code, String msgUId, long sendTime) {
                        if (callback == null) {
                            return;
                        }
                        if (code == 0) {
                            callback.onSuccess();
                        } else {
                            callback.onError(code);
                        }
                    }
                }, strDefaultChannelID);
            }
        });
    }

    public void clearMessages(final Conversation.ConversationType conversationType, final String targetId, String channelId, final IBooleanCallback callback) {
        if (!this.nativeObj.isSoLoadFinished()) {
            RLog.e(TAG, "Not call init, or so file load failed.");
            handleBooleanCallbackFailure(IRongCoreEnum.CoreErrorCode.BIZ_ERROR_CLIENT_NOT_INIT.getValue(), callback);
            return;
        }
        int iErrorCodeForTypeAndTargetId = errorCodeForTypeAndTargetId(conversationType, targetId);
        if (iErrorCodeForTypeAndTargetId != 0) {
            handleBooleanCallbackFailure(iErrorCodeForTypeAndTargetId, callback);
        } else {
            final String strDefaultChannelID = LibParamsVerify.defaultChannelID(conversationType, channelId);
            ProtocolSingleThreadPool.getInstance().execute(new IAction() { // from class: io.rong.imlib.NativeClient.53
                @Override // io.rong.imlib.thread.IAction
                public void action() {
                    NativeClient.this.handleBooleanCallbackComplete(NativeClient.this.nativeObj.ClearMessages(conversationType.getValue(), targetId, false, strDefaultChannelID), callback);
                }
            });
        }
    }

    public void clearMessages(final List<ClearMessageOption> clearMessageOptionList, final IBooleanCallback callback) {
        if (!this.nativeObj.isSoLoadFinished()) {
            RLog.e(TAG, "Not call init, or so file load failed.");
            handleBooleanCallbackFailure(IRongCoreEnum.CoreErrorCode.BIZ_ERROR_CLIENT_NOT_INIT.getValue(), callback);
            return;
        }
        int iErrorCodeForDeleteMessageOptionList = errorCodeForDeleteMessageOptionList(clearMessageOptionList);
        if (iErrorCodeForDeleteMessageOptionList != 0) {
            handleBooleanCallbackFailure(iErrorCodeForDeleteMessageOptionList, callback);
        } else {
            ProtocolSingleThreadPool.getInstance().execute(new IAction() { // from class: io.rong.imlib.NativeClient.54
                @Override // io.rong.imlib.thread.IAction
                public void action() {
                    NativeClient.this.handleBooleanCallbackComplete(NativeClient.this.nativeObj.DeleteMessageBySendTimeInBatches(NativeClient.this.convertTargetSendTimeItem(clearMessageOptionList)), callback);
                }
            });
        }
    }

    public void clearRemoteMessages(final List<ClearMessageOption> clearMessageOptionList, final boolean isDeleteLocal, final OperationCallback callback) {
        if (!this.nativeObj.isSoLoadFinished()) {
            RLog.e(TAG, "Not call init, or so file load failed.");
            if (callback != null) {
                callback.onError(IRongCoreEnum.CoreErrorCode.BIZ_ERROR_CLIENT_NOT_INIT.getValue());
                return;
            }
            return;
        }
        int iErrorCodeForDeleteMessageOptionList = errorCodeForDeleteMessageOptionList(clearMessageOptionList);
        if (iErrorCodeForDeleteMessageOptionList != 0 && callback != null) {
            callback.onError(iErrorCodeForDeleteMessageOptionList);
        } else {
            final NativeObject.PublishAckListener publishAckListener = new NativeObject.PublishAckListener() { // from class: io.rong.imlib.NativeClient.55
                @Override // io.rong.imlib.NativeObject.PublishAckListener
                public void operationComplete(int code, String msgUId, long sendTime) {
                    if (callback == null) {
                        return;
                    }
                    RLog.d(NativeClient.TAG, "clearRemoteMessages code = " + code);
                    if (code == 0) {
                        callback.onSuccess();
                    } else {
                        callback.onError(code);
                    }
                }
            };
            ProtocolSingleThreadPool.getInstance().execute(new IAction() { // from class: io.rong.imlib.NativeClient.56
                @Override // io.rong.imlib.thread.IAction
                public void action() {
                    NativeClient.this.nativeObj.DeleteRemoteMessageBySendTimeInBatches(NativeClient.this.convertTargetSendTimeItem(clearMessageOptionList), isDeleteLocal, publishAckListener);
                }
            });
        }
    }

    /* JADX INFO: Access modifiers changed from: private */
    public NativeObject.TargetSendTimeItem[] convertTargetSendTimeItem(List<ClearMessageOption> clearMessageOptionList) {
        NativeObject.TargetSendTimeItem[] targetSendTimeItemArr = new NativeObject.TargetSendTimeItem[clearMessageOptionList.size()];
        for (int i = 0; i < clearMessageOptionList.size(); i++) {
            ClearMessageOption clearMessageOption = clearMessageOptionList.get(i);
            NativeObject.TargetSendTimeItem targetSendTimeItem = new NativeObject.TargetSendTimeItem();
            targetSendTimeItem.conversationType = clearMessageOption.getType().getValue();
            targetSendTimeItem.targetId = clearMessageOption.getTargetId();
            targetSendTimeItem.channelId = LibParamsVerify.defaultChannelID(clearMessageOption.getType(), clearMessageOption.getChannelId());
            targetSendTimeItem.sendTime = clearMessageOption.getTimestamp();
            targetSendTimeItemArr[i] = targetSendTimeItem;
        }
        return targetSendTimeItemArr;
    }

    public void cleanRemoteHistoryMessages(final Conversation.ConversationType conversationType, final String targetId, String channelId, final long recordTime, final OperationCallback callback) {
        if (!this.nativeObj.isSoLoadFinished()) {
            RLog.e(TAG, "Not call init, or so file load failed.");
            if (callback != null) {
                callback.onError(IRongCoreEnum.CoreErrorCode.BIZ_ERROR_CLIENT_NOT_INIT.getValue());
                return;
            }
            return;
        }
        int iErrorCodeForTypeAndTargetId = errorCodeForTypeAndTargetId(conversationType, targetId);
        if (iErrorCodeForTypeAndTargetId == 0) {
            final String strDefaultChannelID = LibParamsVerify.defaultChannelID(conversationType, channelId);
            ProtocolSingleThreadPool.getInstance().execute(new IAction() { // from class: io.rong.imlib.NativeClient.57
                @Override // io.rong.imlib.thread.IAction
                public void action() {
                    NativeClient.this.nativeObj.CleanRemoteHistoryMessage(conversationType.getValue(), targetId, recordTime, new NativeObject.PublishAckListener() { // from class: io.rong.imlib.NativeClient.57.1
                        @Override // io.rong.imlib.NativeObject.PublishAckListener
                        public void operationComplete(int opStatus, String msg_uid, long timestamp) {
                            if (callback == null) {
                                return;
                            }
                            if (opStatus == 0) {
                                callback.onSuccess();
                            } else {
                                callback.onError(opStatus);
                            }
                        }
                    }, strDefaultChannelID);
                }
            });
        } else if (callback != null) {
            callback.onError(iErrorCodeForTypeAndTargetId);
        }
    }

    public void cleanHistoryMessages(Conversation.ConversationType conversationType, String targetId, String channelId, long recordTime, final OperationCallback callback) {
        if (!this.nativeObj.isSoLoadFinished()) {
            RLog.e(TAG, "Not call init, or so file load failed.");
            if (callback != null) {
                callback.onError(IRongCoreEnum.CoreErrorCode.BIZ_ERROR_CLIENT_NOT_INIT.getValue());
                return;
            }
            return;
        }
        int iErrorCodeForTypeAndTargetId = errorCodeForTypeAndTargetId(conversationType, targetId);
        if (iErrorCodeForTypeAndTargetId != 0) {
            if (callback != null) {
                callback.onError(iErrorCodeForTypeAndTargetId);
                return;
            }
            return;
        }
        boolean zCleanHistoryMessages = this.nativeObj.CleanHistoryMessages(conversationType.getValue(), targetId, recordTime, LibParamsVerify.defaultChannelID(conversationType, channelId));
        if (callback != null) {
            if (zCleanHistoryMessages) {
                callback.onSuccess();
            } else {
                callback.onError(-1);
            }
        }
    }

    public void clearMessagesUnreadStatus(final Conversation.ConversationType conversationType, final String targetId, final String channelId, final IBooleanCallback callback) {
        if (!this.nativeObj.isSoLoadFinished()) {
            RLog.e(TAG, "Not call init, or so file load failed.");
            handleBooleanCallbackFailure(IRongCoreEnum.CoreErrorCode.BIZ_ERROR_CLIENT_NOT_INIT.getValue(), callback);
            return;
        }
        int iErrorCodeForTypeAndTargetId = errorCodeForTypeAndTargetId(conversationType, targetId);
        if (iErrorCodeForTypeAndTargetId != 0) {
            handleBooleanCallbackFailure(iErrorCodeForTypeAndTargetId, callback);
        } else {
            ProtocolSingleThreadPool.getInstance().execute(new IAction() { // from class: io.rong.imlib.NativeClient.58
                @Override // io.rong.imlib.thread.IAction
                public void action() {
                    NativeClient.this.handleBooleanCallbackComplete(NativeClient.this.nativeObj.ClearUnread(conversationType.getValue(), targetId, channelId), callback);
                }
            });
        }
    }

    public void setMessageExtra(final int messageId, final String value, final IBooleanCallback callback) {
        final long jCurrentTimeMillis = System.currentTimeMillis();
        FwLog.debug(FwLog.LogTag.L_SET_MSG_EX_T, FwLog.param("session", Long.valueOf(jCurrentTimeMillis)).add("messageId", Integer.valueOf(messageId)));
        if (!this.nativeObj.isSoLoadFinished()) {
            RLog.e(TAG, "Not call init, or so file load failed.");
            FwLog.debug(FwLog.LogTag.L_SET_MSG_EX_R, FwLog.param("session", Long.valueOf(jCurrentTimeMillis)).add("error", Integer.valueOf(IRongCoreEnum.CoreErrorCode.BIZ_ERROR_CLIENT_NOT_INIT.getValue())));
            handleBooleanCallbackFailure(IRongCoreEnum.CoreErrorCode.BIZ_ERROR_CLIENT_NOT_INIT.getValue(), callback);
        } else if (messageId <= 0) {
            FwLog.debug(FwLog.LogTag.L_SET_MSG_EX_R, FwLog.param("session", Long.valueOf(jCurrentTimeMillis)).add("error", Integer.valueOf(IRongCoreEnum.CoreErrorCode.RC_INVALID_PARAMETER_MESSAGE_ID.getValue())));
            handleBooleanCallbackFailure(IRongCoreEnum.CoreErrorCode.RC_INVALID_PARAMETER_MESSAGE_ID.getValue(), callback);
        } else {
            ProtocolSingleThreadPool.getInstance().execute(new IAction() { // from class: io.rong.imlib.NativeClient.59
                @Override // io.rong.imlib.thread.IAction
                public void action() {
                    boolean zSetMessageExtra = NativeClient.this.nativeObj.SetMessageExtra(messageId, value);
                    FwLog.debug(FwLog.LogTag.L_SET_MSG_EX_R, FwLog.param("session", Long.valueOf(jCurrentTimeMillis)).add(o.c, Boolean.valueOf(zSetMessageExtra)));
                    NativeClient.this.handleBooleanCallbackComplete(zSetMessageExtra, callback);
                }
            });
        }
    }

    public boolean setMessageReceivedStatus(int messageId, Message.ReceivedStatus receivedStatus) {
        if (!this.nativeObj.isSoLoadFinished()) {
            RLog.e(TAG, "Not call init, or so file load failed.");
            return false;
        }
        if (receivedStatus == null || messageId == 0) {
            return false;
        }
        return this.nativeObj.SetReadStatus(messageId, receivedStatus.getFlag());
    }

    public void setMessageSentStatus(final int messageId, final Message.SentStatus sentStatus, final IBooleanCallback callback) {
        if (!this.nativeObj.isSoLoadFinished()) {
            RLog.e(TAG, "Not call init, or so file load failed.");
            handleBooleanCallbackFailure(IRongCoreEnum.CoreErrorCode.BIZ_ERROR_CLIENT_NOT_INIT.getValue(), callback);
        } else if (sentStatus == null || messageId <= 0) {
            handleBooleanCallbackFailure(IRongCoreEnum.CoreErrorCode.RC_INVALID_PARAMETER_MESSAGE_ID.getValue(), callback);
        } else {
            ProtocolSingleThreadPool.getInstance().execute(new IAction() { // from class: io.rong.imlib.NativeClient.60
                @Override // io.rong.imlib.thread.IAction
                public void action() {
                    NativeClient.this.handleBooleanCallbackComplete(NativeClient.this.nativeObj.SetSendStatus(messageId, sentStatus.getValue()), callback);
                }
            });
        }
    }

    public void clearTextMessageDraft(Conversation.ConversationType conversationType, String targetId, String channelId, IBooleanCallback callback) {
        saveTextMessageDraft(conversationType, targetId, channelId, "", callback);
    }

    public void getTextMessageDraft(final Conversation.ConversationType conversationType, final String targetId, String channelId, final IStringCallback callback) {
        if (!this.nativeObj.isSoLoadFinished()) {
            RLog.e(TAG, "Not call init, or so file load failed.");
            handleStringCallbackFailure(IRongCoreEnum.CoreErrorCode.BIZ_ERROR_CLIENT_NOT_INIT.getValue(), callback);
            return;
        }
        int iErrorCodeForTypeAndTargetId = errorCodeForTypeAndTargetId(conversationType, targetId);
        if (iErrorCodeForTypeAndTargetId != 0) {
            handleStringCallbackFailure(iErrorCodeForTypeAndTargetId, callback);
        } else {
            final String strDefaultChannelID = LibParamsVerify.defaultChannelID(conversationType, channelId);
            WorkThreadPool.getInstance().execute(new IAction() { // from class: io.rong.imlib.NativeClient.61
                @Override // io.rong.imlib.thread.IAction
                public void action() {
                    NativeClient.this.handleStringCallbackComplete(NativeClient.this.nativeObj.GetTextMessageDraft(conversationType.getValue(), targetId, strDefaultChannelID), callback);
                }
            });
        }
    }

    public void saveTextMessageDraft(final Conversation.ConversationType conversationType, final String targetId, String channelId, final String content, final IBooleanCallback callback) {
        if (!this.nativeObj.isSoLoadFinished()) {
            RLog.e(TAG, "Not call init, or so file load failed.");
            handleBooleanCallbackFailure(IRongCoreEnum.CoreErrorCode.BIZ_ERROR_CLIENT_NOT_INIT.getValue(), callback);
            return;
        }
        int iErrorCodeForTypeAndTargetId = errorCodeForTypeAndTargetId(conversationType, targetId);
        if (iErrorCodeForTypeAndTargetId != 0) {
            handleBooleanCallbackFailure(iErrorCodeForTypeAndTargetId, callback);
        } else {
            final String strDefaultChannelID = LibParamsVerify.defaultChannelID(conversationType, channelId);
            ProtocolSingleThreadPool.getInstance().execute(new IAction() { // from class: io.rong.imlib.NativeClient.62
                @Override // io.rong.imlib.thread.IAction
                public void action() {
                    NativeClient.this.handleBooleanCallbackComplete(NativeClient.this.nativeObj.SetTextMessageDraft(conversationType.getValue(), targetId, content, strDefaultChannelID), callback);
                }
            });
        }
    }

    public void getMessage(final int messageId, final io.rong.imlib.IResultCallback callback) {
        final long jCurrentTimeMillis = System.currentTimeMillis();
        FwLog.debug(FwLog.LogTag.L_GET_MSG_T, FwLog.param("session", Long.valueOf(jCurrentTimeMillis)).add("messageId", Integer.valueOf(messageId)));
        if (!this.nativeObj.isSoLoadFinished()) {
            RLog.e(TAG, "Not call init, or so file load failed.");
            FwLog.debug(FwLog.LogTag.L_GET_MSG_R, FwLog.param("session", Long.valueOf(jCurrentTimeMillis)).add("error", Integer.valueOf(IRongCoreEnum.CoreErrorCode.BIZ_ERROR_CLIENT_NOT_INIT.getValue())));
            handleResultCallbackFailure(IRongCoreEnum.CoreErrorCode.BIZ_ERROR_CLIENT_NOT_INIT.getValue(), callback);
            return;
        }
        WorkThreadPool.getInstance().execute(new IAction() { // from class: io.rong.imlib.NativeClient.63
            @Override // io.rong.imlib.thread.IAction
            public void action() {
                Message message = NativeClient.this.getMessage(messageId);
                FwLog.debug(FwLog.LogTag.L_GET_MSG_R, FwLog.param("session", Long.valueOf(jCurrentTimeMillis)).add(o.c, Boolean.valueOf(message != null)));
                NativeClient.this.handleResultCallbackComplete(message, callback);
            }
        });
    }

    /* JADX INFO: Access modifiers changed from: private */
    public Message getMessage(int messageId) {
        if (!this.nativeObj.isSoLoadFinished()) {
            RLog.e(TAG, "Not call init, or so file load failed.");
            return null;
        }
        NativeObject.Message messageGetMessageById = this.nativeObj.GetMessageById(messageId);
        if (messageGetMessageById == null) {
            return null;
        }
        return convertMessage(messageGetMessageById);
    }

    public void getTopStatus(final String targetId, final int conversationType, String channelId, final IBooleanCallback callback) {
        if (!this.nativeObj.isSoLoadFinished()) {
            RLog.e(TAG, "Not call init, or so file load failed.");
            handleBooleanCallbackFailure(IRongCoreEnum.CoreErrorCode.BIZ_ERROR_CLIENT_NOT_INIT.getValue(), callback);
        } else {
            final String strDefaultChannelID = LibParamsVerify.defaultChannelID(conversationType, channelId);
            WorkThreadPool.getInstance().execute(new IAction() { // from class: io.rong.imlib.NativeClient.64
                @Override // io.rong.imlib.thread.IAction
                public void action() {
                    NativeObject.ConversationStatus[] conversationStatusArrGetConversationStatus = NativeClient.this.nativeObj.GetConversationStatus(new NativeObject.ConversationQueryParam[]{NativeClient.this.createConversationQueryParam(conversationType, targetId, strDefaultChannelID)});
                    if (conversationStatusArrGetConversationStatus != null && conversationStatusArrGetConversationStatus.length != 0) {
                        NativeClient.this.handleBooleanCallbackComplete(conversationStatusArrGetConversationStatus[0].isIsTop(), callback);
                    } else {
                        RLog.e(NativeClient.TAG, "getTopStatus status is null");
                    }
                }
            });
        }
    }

    public void getUnreadCountByObjectName(final String targetId, final int conversationType, final String[] objectNames, final String channelId, final IIntegerCallback callback) {
        if (!this.nativeObj.isSoLoadFinished()) {
            RLog.e(TAG, "Not call init, or so file load failed.");
            handleIntegerCallbackFailure(IRongCoreEnum.CoreErrorCode.BIZ_ERROR_CLIENT_NOT_INIT.getValue(), callback);
        } else {
            WorkThreadPool.getInstance().execute(new IAction() { // from class: io.rong.imlib.NativeClient.65
                @Override // io.rong.imlib.thread.IAction
                public void action() {
                    NativeClient.this.handleIntegerCallbackComplete(NativeClient.this.nativeObj.GetUnreadCountByObjectName(targetId, conversationType, objectNames, channelId), callback);
                }
            });
        }
    }

    public void clearMessagesUnreadStatusByTag(final String tagId, final IBooleanCallback callback) {
        if (!this.nativeObj.isSoLoadFinished()) {
            RLog.e(TAG, "Not call init, or so file load failed.");
            handleBooleanCallbackFailure(IRongCoreEnum.CoreErrorCode.BIZ_ERROR_CLIENT_NOT_INIT.getValue(), callback);
        } else {
            ProtocolSingleThreadPool.getInstance().execute(new IAction() { // from class: io.rong.imlib.NativeClient.66
                @Override // io.rong.imlib.thread.IAction
                public void action() {
                    NativeClient.this.handleBooleanCallbackComplete(NativeClient.this.nativeObj.ClearUnreadCountForTag(tagId), callback);
                }
            });
        }
    }

    public void clearConversationsByTag(final String tagId, final boolean deleteMessage, final IBooleanCallback callback) {
        if (!this.nativeObj.isSoLoadFinished()) {
            RLog.e(TAG, "Not call init, or so file load failed.");
            handleBooleanCallbackFailure(IRongCoreEnum.CoreErrorCode.BIZ_ERROR_CLIENT_NOT_INIT.getValue(), callback);
        } else {
            ProtocolSingleThreadPool.getInstance().execute(new IAction() { // from class: io.rong.imlib.NativeClient.67
                @Override // io.rong.imlib.thread.IAction
                public void action() {
                    NativeClient.this.handleBooleanCallbackComplete(NativeClient.this.nativeObj.ClearConversationForTag(tagId, deleteMessage), callback);
                }
            });
        }
    }

    private long timeDisposal(Message message, boolean isSendSuccess) {
        if (isSendSuccess) {
            return message.getSentTime() - 1596211200000L;
        }
        return 0L;
    }

    /* JADX INFO: Access modifiers changed from: private */
    public String getSearchableWord(MessageContent content) {
        return content != null ? getSearchableWordString(content.getSearchableWord()) : "";
    }

    private String getSearchableWordString(List<String> searchableWordList) {
        if (searchableWordList == null || searchableWordList.isEmpty()) {
            return "";
        }
        StringBuilder sb = new StringBuilder();
        Iterator<String> it = searchableWordList.iterator();
        while (it.hasNext()) {
            sb.append(it.next()).append(SignParameters.NEW_LINE);
        }
        return sb.toString();
    }

    /* JADX INFO: Access modifiers changed from: private */
    public void internalSendMessage(final Message message, String pushContent, String pushData, String[] userIds, final ISendMessageCallback<Message> callback, MessageTagInfo msgTag, byte[] data, boolean isMentioned, boolean isVoIPPush, boolean isFilterBlackList) {
        String[] strArr;
        int transferType;
        MessageContent content;
        MessageTagInfo messageTagInfo;
        byte[] bArrEncode;
        int i;
        String base64;
        Message message2;
        byte[] bArr;
        MessageHandler<? extends MessageContent> messageHandler;
        if (!this.nativeObj.isSoLoadFinished()) {
            RLog.e(TAG, "Not call init, or so file load failed.");
            if (callback != null) {
                callback.onError(message, IRongCoreEnum.CoreErrorCode.BIZ_ERROR_CLIENT_NOT_INIT.getValue());
                return;
            }
            return;
        }
        if (msgTag != null) {
            transferType = msgTag.getTransferType();
            strArr = userIds;
        } else {
            strArr = userIds;
            transferType = 0;
        }
        setMessageDirectedUsers(message, strArr);
        if (hasIPCMessageInterceptor()) {
            Message messageOnSendMessageAfterDB = this.messageInterceptor.onSendMessageAfterDB(message);
            if (messageOnSendMessageAfterDB == null || messageOnSendMessageAfterDB.getContent() == null) {
                FwLog.write(3, 0, FwLog.LogTag.L_INTERCEPT_MSG_S.getTag(), "method|code", "onSendMessageAfterDB", Integer.valueOf(IRongCoreEnum.CoreErrorCode.RC_MESSAGE_NULL_EXCEPTION.code));
                this.nativeObj.SetSendStatus(message.getMessageId(), Message.SentStatus.FAILED.getValue());
                message.setSentStatus(Message.SentStatus.FAILED);
                if (callback != null) {
                    callback.onError(message, IRongCoreEnum.CoreErrorCode.RC_MESSAGE_NULL_EXCEPTION.code);
                    return;
                }
                return;
            }
            content = messageOnSendMessageAfterDB.getContent();
            base64 = content instanceof ImageMessage ? ((ImageMessage) content).getBase64() : "";
            if (content instanceof SightMessage) {
                base64 = ((SightMessage) content).getBase64();
            }
            messageTagInfo = getMessageTagInfo(content);
            if (messageTagInfo != null) {
                transferType = messageTagInfo.getTransferType();
            }
            bArrEncode = content.encode();
            i = transferType;
            message2 = messageOnSendMessageAfterDB;
        } else {
            content = message.getContent();
            messageTagInfo = msgTag;
            bArrEncode = data;
            i = transferType;
            base64 = "";
            message2 = message;
        }
        if (message2.getContent() instanceof MediaMessageContent) {
            Uri localPath = ((MediaMessageContent) message2.getContent()).getLocalPath();
            if (messageTagInfo == null) {
                messageHandler = new DefaultMessageHandler(mContext);
            } else {
                messageHandler = getMessageHandler(messageTagInfo.value());
            }
            messageHandler.encodeMessage(message);
            ((MediaMessageContent) message2.getContent()).setLocalPath(null);
            if (!TextUtils.isEmpty(base64)) {
                if (content instanceof ImageMessage) {
                    ((ImageMessage) content).setBase64(base64);
                }
                if (content instanceof SightMessage) {
                    ((SightMessage) content).setBase64(base64);
                }
            }
            byte[] bArrEncode2 = content.encode();
            ((MediaMessageContent) content).setLocalPath(localPath);
            bArr = bArrEncode2;
        } else {
            bArr = bArrEncode;
        }
        MessageConfig messageConfig = message.getMessageConfig();
        boolean zIsDisableNotification = messageConfig != null ? messageConfig.isDisableNotification() : false;
        NativeObject.PushConfig pushConfigBuildPushConfig = buildPushConfig(message, pushContent, pushData);
        String strDefaultChannelID = LibParamsVerify.defaultChannelID(message);
        if (channelIdInvalid(message, callback, strDefaultChannelID)) {
            return;
        }
        RLog.i(TAG, "do send message " + message2.getObjectName());
        String strValue = messageTagInfo != null ? messageTagInfo.value() : "";
        final long jElapsedRealtime = SystemClock.elapsedRealtime();
        if (ConnectionService.getInstance().getConnectionState().getCurrentStatus() != IRongCoreListener.ConnectionStatusListener.ConnectionStatus.CONNECTED && callback != null) {
            callback.onError(message, IRongCoreEnum.CoreErrorCode.RC_NET_UNAVAILABLE.getValue());
        }
        final String str = strValue;
        this.nativeObj.sendMessageWithOption(message2.getTargetId(), message2.getConversationType().getValue(), i, strValue, bArr, pushConfigBuildPushConfig, message2.getMessageId(), userIds, new NativeObject.PublishAckListener() { // from class: io.rong.imlib.NativeClient.68
            @Override // io.rong.imlib.NativeObject.PublishAckListener
            public void operationComplete(int code, String msgUId, long sendTime) {
                RLog.d(NativeClient.TAG, "sendMessage code = " + code + ", id = " + message.getMessageId() + ", uid = " + msgUId + " " + message.getObjectName());
                if (code == 0) {
                    NativeClient.this.sendMessageWithOptionSuccess(msgUId, sendTime, message, callback);
                } else {
                    int value = IRongCoreEnum.CoreErrorCode.INVALID_DISABLE_UPDATE_LAST_MESSAGE.getValue();
                    if (code == value && message.getMessageId() == value) {
                        message.setMessageId(-1);
                    }
                    NativeClient.this.sendMessageWithOptionError(code, msgUId, sendTime, message, str, callback);
                }
                StatsDataManager.getInstance().recordSendMsg(code == 0, (int) (SystemClock.elapsedRealtime() - jElapsedRealtime));
            }
        }, isMentioned, isVoIPPush, isFilterBlackList, zIsDisableNotification, message.isCanIncludeExpansion(), JSONUtils.hashMapToJson(message.getExpansion()), strDefaultChannelID, message2.isDisableUpdateLastMessage(), message.isNeedReceipt());
    }

    /* JADX INFO: Access modifiers changed from: private */
    public void sendMessageWithOptionError(int code, String msgUId, long sendTime, Message message, String msgTagValue, ISendMessageCallback<Message> callback) {
        if (sendTime > 0) {
            message.setSentTime(sendTime);
        }
        if (!this.nativeObj.isSoLoadFinished()) {
            RLog.e(TAG, "Not call init, or so file load failed.");
            if (callback != null) {
                callback.onError(message, IRongCoreEnum.CoreErrorCode.BIZ_ERROR_CLIENT_NOT_INIT.getValue());
                return;
            }
            return;
        }
        FwLog.write(2, 0, FwLog.LogTag.P_SEND_MSG_S.getTag(), "code|type|id|tag", Integer.valueOf(code), Integer.valueOf(message.getConversationType().getValue()), message.getTargetId(), msgTagValue);
        if (code == IRongCoreEnum.CoreErrorCode.RC_MSG_REPLACED_SENSITIVE_WORD.getValue()) {
            this.nativeObj.SetSendStatus(message.getMessageId(), Message.SentStatus.SENT.getValue());
            message.setSentStatus(Message.SentStatus.SENT);
            message.setSentTime(sendTime);
            message.setUId(msgUId);
            StatsDataManager.getInstance().recordSendMessage(message);
        } else if (code == IRongCoreEnum.CoreErrorCode.RC_MSG_RESP_TIMEOUT.getValue()) {
            if (this.foregroundTimeMillis > 0 && System.currentTimeMillis() - this.foregroundTimeMillis < HeartBeatManager.getPingOutTime()) {
                this.foregroundTimeMillis = 0L;
                ConnectionService.getInstance().reconnectBySendMsgError(code);
            }
            message.setSentStatus(Message.SentStatus.FAILED);
        } else {
            this.nativeObj.SetSendStatus(message.getMessageId(), Message.SentStatus.FAILED.getValue());
            message.setSentStatus(Message.SentStatus.FAILED);
        }
        if (callback != null) {
            callback.onError(message, code);
        }
    }

    /* JADX INFO: Access modifiers changed from: private */
    public void sendMessageWithOptionSuccess(String msgUId, long sendTime, Message message, ISendMessageCallback<Message> callback) {
        if (!this.nativeObj.isSoLoadFinished()) {
            RLog.e(TAG, "Not call init, or so file load failed.");
            if (callback != null) {
                callback.onError(message, IRongCoreEnum.CoreErrorCode.BIZ_ERROR_CLIENT_NOT_INIT.getValue());
                return;
            }
            return;
        }
        this.nativeObj.SetSendStatus(message.getMessageId(), Message.SentStatus.SENT.getValue());
        message.setSentStatus(Message.SentStatus.SENT);
        message.setSentTime(sendTime);
        message.setUId(msgUId);
        message.setChannelId(LibParamsVerify.defaultChannelID(message));
        StatsDataManager.getInstance().recordSendMessage(message);
        if (callback != null) {
            callback.onSuccess(message);
        }
    }

    private boolean channelIdInvalid(Message message, ISendMessageCallback<Message> callback, String channelId) {
        if (channelId == null || channelId.length() <= 20) {
            return false;
        }
        RLog.e(TAG, "channelId exceed 20 !");
        if (callback == null) {
            return true;
        }
        callback.onError(message, IRongCoreEnum.CoreErrorCode.RC_INVALID_PARAMETER_CHANNEL_ID.getValue());
        return true;
    }

    public boolean hasIPCMessageInterceptor() {
        return this.messageInterceptor != null;
    }

    private NativeObject.PushConfig buildPushConfig(Message message, String pushContent, String pushData) {
        NativeObject.PushConfig pushConfig = new NativeObject.PushConfig();
        MessagePushConfig messagePushConfig = message.getMessagePushConfig();
        if (messagePushConfig != null) {
            pushConfig.setDisablePushTitle(messagePushConfig.isDisablePushTitle());
            if (!TextUtils.isEmpty(messagePushConfig.getPushTitle())) {
                pushConfig.setPushTitle(messagePushConfig.getPushTitle());
            }
            if (!TextUtils.isEmpty(messagePushConfig.getPushContent())) {
                pushConfig.setPushContent(messagePushConfig.getPushContent());
            } else {
                pushConfig.setPushContent(pushContent);
            }
            if (!TextUtils.isEmpty(messagePushConfig.getPushData())) {
                pushConfig.setPushData(messagePushConfig.getPushData());
            } else {
                pushConfig.setPushData(pushData);
            }
            pushConfig.setForceShowDetailContent(messagePushConfig.isForceShowDetailContent());
            if (messagePushConfig.getAndroidConfig() != null) {
                pushConfig.setNotificationId(messagePushConfig.getAndroidConfig().getNotificationId());
            }
            if (!TextUtils.isEmpty(messagePushConfig.channelToJson())) {
                pushConfig.setChannelConfig(messagePushConfig.channelToJson());
            }
            pushConfig.setTemplateId(messagePushConfig.getTemplateId());
        } else {
            pushConfig.setPushContent(pushContent);
            pushConfig.setPushData(pushData);
        }
        return pushConfig;
    }

    public void sendMediaMessage(final Message message, final String pushContent, final String pushData, final ISendMediaMessageCallback<Message> mediaMessageCallback) {
        if (!this.nativeObj.isSoLoadFinished()) {
            RLog.e(TAG, "Not call init, or so file load failed.");
            if (mediaMessageCallback != null) {
                mediaMessageCallback.onError(message, IRongCoreEnum.CoreErrorCode.BIZ_ERROR_CLIENT_NOT_INIT.getValue());
                return;
            }
            return;
        }
        ProtocolSingleThreadPool.getInstance().execute(new IAction() { // from class: io.rong.imlib.NativeClient.69
            @Override // io.rong.imlib.thread.IAction
            public void action() throws Throwable {
                NativeClient.this.sendMediaMessage(message, null, pushContent, pushData, new SendMessageOption(), mediaMessageCallback);
            }
        });
    }

    public void sendMediaMessage(final Message message, final String[] userIds, final String pushContent, final String pushData, final ISendMediaMessageCallback<Message> mediaMessageCallback) {
        if (!this.nativeObj.isSoLoadFinished()) {
            RLog.e(TAG, "Not call init, or so file load failed.");
            if (mediaMessageCallback != null) {
                mediaMessageCallback.onError(message, IRongCoreEnum.CoreErrorCode.BIZ_ERROR_CLIENT_NOT_INIT.getValue());
                return;
            }
            return;
        }
        ProtocolSingleThreadPool.getInstance().execute(new IAction() { // from class: io.rong.imlib.NativeClient.70
            @Override // io.rong.imlib.thread.IAction
            public void action() throws Throwable {
                NativeClient.this.sendMediaMessage(message, userIds, pushContent, pushData, new SendMessageOption(), mediaMessageCallback);
            }
        });
    }

    public void sendMediaMessage(final Message message, final String pushContent, final String pushData, final SendMessageOption option, final ISendMediaMessageCallback<Message> mediaMessageCallback) {
        if (!this.nativeObj.isSoLoadFinished()) {
            RLog.e(TAG, "Not call init, or so file load failed.");
            if (mediaMessageCallback != null) {
                mediaMessageCallback.onError(message, IRongCoreEnum.CoreErrorCode.BIZ_ERROR_CLIENT_NOT_INIT.getValue());
                return;
            }
            return;
        }
        ProtocolSingleThreadPool.getInstance().execute(new IAction() { // from class: io.rong.imlib.NativeClient.71
            @Override // io.rong.imlib.thread.IAction
            public void action() throws Throwable {
                NativeClient.this.sendMediaMessage(message, null, pushContent, pushData, option, mediaMessageCallback);
            }
        });
    }

    /* JADX INFO: Access modifiers changed from: private */
    public void sendMediaMessage(final Message message, final String[] userIds, final String pushContent, final String pushData, final SendMessageOption option, final ISendMediaMessageCallback<Message> mediaMessageCallback) throws Throwable {
        if (!this.nativeObj.isSoLoadFinished()) {
            RLog.e(TAG, "Not call init, or so file load failed.");
            if (mediaMessageCallback != null) {
                mediaMessageCallback.onError(message, IRongCoreEnum.CoreErrorCode.BIZ_ERROR_CLIENT_NOT_INIT.getValue());
                return;
            }
            return;
        }
        if ((message.getContent() instanceof ICustomMessageContent) && !isRegisterCustomMessage(message.getContent())) {
            RLog.e(TAG, "Invalid Message, please register this type of message first.");
            if (mediaMessageCallback != null) {
                mediaMessageCallback.onError(message, IRongCoreEnum.CoreErrorCode.RC_MESSAGE_NOT_REGISTERED.getValue());
                return;
            }
            return;
        }
        final MessageTagInfo messageTagInfo = getMessageTagInfo(message.getContent());
        String strValue = messageTagInfo != null ? messageTagInfo.value() : "";
        if (TextUtils.isEmpty(message.getSenderUserId())) {
            message.setSenderUserId(this.curUserId);
        }
        message.setSentTime(System.currentTimeMillis());
        message.setObjectName(strValue);
        String strDefaultChannelID = LibParamsVerify.defaultChannelID(message);
        final boolean z = option != null && option.isVoIPPush();
        boolean zIsCanIncludeExpansion = message.isCanIncludeExpansion();
        String strMapTsCombineJson = JSONUtils.mapTsCombineJson(message.getExpansion(), timeDisposal(message, false));
        JSONUtils.hashMapToJson(message.getExpansion());
        byte[] bArr = new byte[1];
        final boolean zIsMentionedMessage = isMentionedMessage(message);
        final MediaMessageContent mediaMessageContent = (MediaMessageContent) message.getContent();
        final MessageHandler<? extends MessageContent> messageHandler = getMessageHandler(strValue);
        if (messageHandler == null) {
            RLog.e(TAG, "sendMediaMessage MessageHandler is null");
            if (mediaMessageCallback != null) {
                mediaMessageCallback.onError(message, IRongCoreEnum.CoreErrorCode.MESSAGE_HANDLER_INVALID.getValue());
                return;
            }
            return;
        }
        if ((mediaMessageContent instanceof HQVoiceMessage) && NavigationClient.getInstance().getAIBusinessTypeSub(mContext)) {
            HQVoiceMessage hQVoiceMessage = (HQVoiceMessage) message.getContent();
            hQVoiceMessage.setSttInfo(new SpeechToTextInfo());
            Map<String, String> audioInfo = AudioInfoUtils.getAudioInfo(mContext, hQVoiceMessage.getLocalPath());
            if (audioInfo != null) {
                String str = audioInfo.get(AudioInfoUtils.KEY_CHANNELS);
                String str2 = audioInfo.get(AudioInfoUtils.KEY_SAMPLE_RATE);
                String str3 = audioInfo.get(AudioInfoUtils.KEY_FORMAT);
                if (!TextUtils.isEmpty(str)) {
                    hQVoiceMessage.setNumberOfChannels(Integer.parseInt(str));
                }
                if (!TextUtils.isEmpty(str2)) {
                    hQVoiceMessage.setSampleRate(Integer.parseInt(str2));
                }
                if (!TextUtils.isEmpty(str3)) {
                    hQVoiceMessage.setFormat(str3);
                }
            }
        }
        if (message.getMessageId() <= 0) {
            MessageConfig messageConfig = message.getMessageConfig();
            int iSaveMessage = (int) this.nativeObj.SaveMessage(message.getTargetId(), message.getConversationType().getValue(), strValue, message.getSenderUserId(), bArr, userIds != null ? userIds : new String[0], false, 0, Message.SentStatus.SENDING.getValue(), System.currentTimeMillis(), getSearchableWord(message.getContent()), 1, "", messageConfig != null ? messageConfig.isDisableNotification() : false, zIsCanIncludeExpansion, strMapTsCombineJson, strDefaultChannelID, message.isDisableUpdateLastMessage(), message.isNeedReceipt());
            if (iSaveMessage < 0 && mediaMessageCallback != null) {
                message.setSentStatus(Message.SentStatus.FAILED);
                mediaMessageCallback.onError(message, IRongCoreEnum.CoreErrorCode.BIZ_SAVE_MESSAGE_ERROR.getValue());
                return;
            }
            message.setMessageId(iSaveMessage);
        } else {
            this.nativeObj.SetSendStatus(message.getMessageId(), Message.SentStatus.SENDING.getValue());
        }
        message.setSentStatus(Message.SentStatus.SENDING);
        message.setMessageDirection(Message.MessageDirection.SEND);
        messageHandler.encodeMessage(message);
        byte[] bArrEncode = message.getContent().encode();
        this.nativeObj.UpdateMessageForResend(message.getMessageId(), message.getSentStatus().getValue(), message.isCanIncludeExpansion(), message.isCanIncludeExpansion() ? JSONUtils.hashMapToJson(message.getExpansion()) : null, bArrEncode);
        if (mediaMessageCallback != null) {
            mediaMessageCallback.onAttached(message);
        }
        if (mediaMessageContent.getMediaUrl() == null || (mediaMessageContent.getMediaUrl() != null && TextUtils.isEmpty(mediaMessageContent.getMediaUrl().toString()))) {
            uploadMedia(message, new IResultProgressCallback<String>() { // from class: io.rong.imlib.NativeClient.72
                @Override // io.rong.imlib.NativeClient.IResultProgressCallback
                public void onSuccess(String s) {
                    if (message.getSentStatus() == Message.SentStatus.CANCELED) {
                        RLog.i(NativeClient.TAG, "upload success but message is canceled,msg=" + message.getMessageId());
                        return;
                    }
                    mediaMessageContent.setMediaUrl(Uri.parse(s));
                    messageHandler.encodeMessage(message);
                    message.setContent(mediaMessageContent);
                    byte[] bArrEncode2 = mediaMessageContent.encode();
                    NativeClient.this.nativeObj.SetMessageContent(message.getMessageId(), bArrEncode2, "", NativeClient.this.getSearchableWord(message.getContent()));
                    NativeClient.this.internalSendMessage(message, pushContent, pushData, userIds, new ISendMessageCallback<Message>() { // from class: io.rong.imlib.NativeClient.72.1
                        @Override // io.rong.imlib.NativeClient.ISendMessageCallback
                        public void onAttached(Message message2) {
                        }

                        @Override // io.rong.imlib.NativeClient.ISendMessageCallback
                        public void onSuccess(Message message2) {
                            if (mediaMessageCallback != null) {
                                mediaMessageCallback.onSuccess(message2);
                            }
                        }

                        @Override // io.rong.imlib.NativeClient.ISendMessageCallback
                        public void onError(Message message2, int code) {
                            if (mediaMessageCallback != null) {
                                mediaMessageCallback.onError(message2, code);
                            }
                        }
                    }, messageTagInfo, bArrEncode2, zIsMentionedMessage, z, false);
                }

                @Override // io.rong.imlib.NativeClient.IResultProgressCallback
                public void onProgress(int progress) {
                    RLog.i(NativeClient.TAG, "upload onProgress " + progress);
                    ISendMediaMessageCallback iSendMediaMessageCallback = mediaMessageCallback;
                    if (iSendMediaMessageCallback != null) {
                        iSendMediaMessageCallback.onProgress(message, progress);
                    }
                }

                @Override // io.rong.imlib.NativeClient.IResultProgressCallback
                public void onError(int code) {
                    message.setSentStatus(Message.SentStatus.FAILED);
                    ISendMediaMessageCallback iSendMediaMessageCallback = mediaMessageCallback;
                    if (iSendMediaMessageCallback != null) {
                        iSendMediaMessageCallback.onError(message, code);
                    }
                    NativeClient.this.nativeObj.SetSendStatus(message.getMessageId(), Message.SentStatus.FAILED.getValue());
                }

                @Override // io.rong.imlib.NativeClient.IResultProgressCallback
                public void onCanceled(int messageId) {
                    message.setSentStatus(Message.SentStatus.CANCELED);
                    ISendMediaMessageCallback iSendMediaMessageCallback = mediaMessageCallback;
                    if (iSendMediaMessageCallback != null) {
                        iSendMediaMessageCallback.onCanceled(message);
                    }
                    NativeClient.this.nativeObj.SetSendStatus(message.getMessageId(), Message.SentStatus.CANCELED.getValue());
                }
            });
        } else {
            this.nativeObj.SetMessageContent(message.getMessageId(), bArrEncode, "", getSearchableWord(message.getContent()));
            internalSendMessage(message, pushContent, pushData, userIds, new ISendMessageCallback<Message>() { // from class: io.rong.imlib.NativeClient.73
                @Override // io.rong.imlib.NativeClient.ISendMessageCallback
                public void onAttached(Message message2) {
                }

                @Override // io.rong.imlib.NativeClient.ISendMessageCallback
                public void onSuccess(Message message2) {
                    ISendMediaMessageCallback iSendMediaMessageCallback = mediaMessageCallback;
                    if (iSendMediaMessageCallback != null) {
                        iSendMediaMessageCallback.onSuccess(message2);
                    }
                }

                @Override // io.rong.imlib.NativeClient.ISendMessageCallback
                public void onError(Message message2, int code) {
                    ISendMediaMessageCallback iSendMediaMessageCallback = mediaMessageCallback;
                    if (iSendMediaMessageCallback != null) {
                        iSendMediaMessageCallback.onError(message2, code);
                    }
                }
            }, messageTagInfo, bArrEncode, zIsMentionedMessage, z, false);
        }
    }

    public void uploadMedia(final Message message, final IResultProgressCallback<String> callback) {
        if (!this.nativeObj.isSoLoadFinished()) {
            RLog.e(TAG, "Not call init, or so file load failed.");
            if (callback != null) {
                callback.onError(IRongCoreEnum.CoreErrorCode.BIZ_ERROR_CLIENT_NOT_INIT.getValue());
                return;
            }
            return;
        }
        if (message == null) {
            RLog.e(TAG, "message can't be null!");
            if (callback != null) {
                callback.onError(IRongCoreEnum.CoreErrorCode.RC_INVALID_PARAMETER_MESSAGE.getValue());
                return;
            }
            return;
        }
        if (message.getConversationType() == null || Conversation.ConversationType.NONE.equals(message.getConversationType())) {
            RLog.e(TAG, "conversation type can't be null!");
            if (callback != null) {
                callback.onError(IRongCoreEnum.CoreErrorCode.RC_INVALID_PARAMETER_CONVERSATION_TYPE.getValue());
                return;
            }
            return;
        }
        if (TextUtils.isEmpty(message.getTargetId())) {
            RLog.e(TAG, "targetId can't be null!");
            if (callback != null) {
                callback.onError(IRongCoreEnum.CoreErrorCode.RC_INVALID_PARAMETER_TARGET_ID.getValue());
                return;
            }
            return;
        }
        if (message.getContent() == null) {
            RLog.e(TAG, "message content can't be null!");
            if (callback != null) {
                callback.onError(IRongCoreEnum.CoreErrorCode.RC_INVALID_PARAMETER_MESSAGE_CONTENT.getValue());
                return;
            }
            return;
        }
        UploadThreadPool.getInstance().execute(new IAction() { // from class: io.rong.imlib.NativeClient.74
            @Override // io.rong.imlib.thread.IAction
            public void action() {
                Uri localPath;
                if (message.getContent() instanceof ImageMessage) {
                    localPath = ((ImageMessage) message.getContent()).getLocalUri();
                } else if (message.getContent() instanceof GIFMessage) {
                    if (((GIFMessage) message.getContent()).getGifDataSize() > NativeClient.this.getGIFLimitSize() * ConstantsAPI.AppSupportContentFlag.MMAPP_SUPPORT_XLS) {
                        RLog.e(NativeClient.TAG, "Gif size is too long! ");
                        callback.onError(IRongCoreEnum.CoreErrorCode.RC_GIF_MSG_SIZE_LIMIT_EXCEED.getValue());
                        return;
                    }
                    localPath = ((GIFMessage) message.getContent()).getLocalPath();
                } else if (message.getObjectName() != null && message.getObjectName().equals("RC:SightMsg")) {
                    if (((SightMessage) message.getContent()).getDuration() > NativeClient.this.getVideoLimitTime()) {
                        RLog.e(NativeClient.TAG, "sight duration is too long! ");
                        callback.onError(IRongCoreEnum.CoreErrorCode.RC_SIGHT_MSG_DURATION_LIMIT_EXCEED.getValue());
                        return;
                    }
                    localPath = ((MediaMessageContent) message.getContent()).getLocalPath();
                } else if (message.getContent() instanceof HQVoiceMessage) {
                    localPath = ((MediaMessageContent) message.getContent()).getLocalPath();
                } else {
                    localPath = ((message.getObjectName() == null || !"RC:CombineMsg".equals(message.getObjectName())) && !(message.getContent() instanceof MediaMessageContent)) ? null : ((MediaMessageContent) message.getContent()).getLocalPath();
                }
                MediaUploadEngine.getInstance().uploadMedia(NativeClient.this.nativeObj, message, localPath, NativeClient.this.mFileServer, NativeClient.this.appKey, NativeClient.this.curUserId, callback);
            }
        });
    }

    public int getGIFLimitSize() {
        return NavigationCacheHelper.getGifSizeLimit(mContext);
    }

    public int getVideoLimitTime() {
        return NavigationCacheHelper.getVideoLimitTime(mContext);
    }

    public String getMinioOSSAddr() {
        for (FilePlatformInfo filePlatformInfo : NavigationClient.getInstance().getMediaServerConfigs(getApplicationContext())) {
            if (filePlatformInfo.getType().equals(FtConst.ServiceType.MINIO)) {
                return filePlatformInfo.getHost();
            }
        }
        return null;
    }

    public Message insertSettingMessage(Message message) {
        return insertSettingMessage(message, "");
    }

    public Message insertSettingMessage(Message message, String msgUid) throws JSONException {
        int value;
        int value2;
        if (!this.nativeObj.isSoLoadFinished()) {
            RLog.e(TAG, "Not call init, or so file load failed.");
            return null;
        }
        if (!isValidMessage(message, null)) {
            return null;
        }
        MessageTagInfo messageTagInfo = getMessageTagInfo(message.getContent());
        if (messageTagInfo == null || messageTagInfo.flag() == 16) {
            RLog.e(TAG, "insertMessage MessageTag can not be STATUS.");
            return null;
        }
        message.setChannelId(LibParamsVerify.defaultChannelID(message));
        String sender = getSender(message.getSenderUserId());
        setMessagePara(message, messageTagInfo.value());
        byte[] bArr = new byte[1];
        if (message.getMessageId() <= 0) {
            boolean z = message.getMessageDirection() != null && message.getMessageDirection().equals(Message.MessageDirection.RECEIVE);
            int i = (message.getMessageDirection() == Message.MessageDirection.RECEIVE && message.getReceivedStatus() != null && message.getReceivedStatus().getFlag() == 0 && messageTagInfo.flag() == 3) ? 0 : 1;
            MessageConfig messageConfig = message.getMessageConfig();
            boolean zIsCanIncludeExpansion = message.isCanIncludeExpansion();
            String strMapTsCombineJson = JSONUtils.mapTsCombineJson(message.getExpansion(), timeDisposal(message, true));
            boolean zIsDisableNotification = messageConfig != null ? messageConfig.isDisableNotification() : false;
            int flag = message.getReceivedStatus() == null ? 0 : message.getReceivedStatus().getFlag();
            String str = !TextUtils.isEmpty(msgUid) ? msgUid : "";
            NativeObject nativeObject = this.nativeObj;
            String targetId = message.getTargetId();
            int value3 = message.getConversationType().getValue();
            String strValue = messageTagInfo.value();
            String[] strArr = new String[0];
            if (message.getSentStatus() == null) {
                value2 = Message.SentStatus.SENDING.getValue();
            } else {
                value2 = message.getSentStatus().getValue();
            }
            message.setMessageId((int) nativeObject.SaveMessage(targetId, value3, strValue, sender, bArr, strArr, z, flag, value2, message.getSentTime(), getSearchableWord(message.getContent()), i, str, zIsDisableNotification, zIsCanIncludeExpansion, strMapTsCombineJson, message.getChannelId(), message.isDisableUpdateLastMessage(), message.isNeedReceipt()));
        }
        MessageHandler<? extends MessageContent> messageHandler = getMessageHandler(messageTagInfo.value());
        if (messageHandler == null) {
            RLog.e(TAG, "InsertMessage.The message is not registered, please call the registerMessageType method to register it。");
            return message;
        }
        messageHandler.encodeMessage(message);
        this.nativeObj.SetMessageContent(message.getMessageId(), message.getContent().encode(), "", getSearchableWord(message.getContent()));
        NativeObject nativeObject2 = this.nativeObj;
        long messageId = message.getMessageId();
        if (message.getSentStatus() == null) {
            value = Message.SentStatus.SENDING.getValue();
        } else {
            value = message.getSentStatus().getValue();
        }
        nativeObject2.SetSendStatus(messageId, value);
        RLog.d(TAG, "insertMessage Inserted, id = " + message.getMessageId());
        return message;
    }

    private void setMessagePara(Message message, String msgTagValue) {
        if (TextUtils.isEmpty(this.curUserId)) {
            message.setMessageDirection(Message.MessageDirection.SEND);
            message.setSentStatus(Message.SentStatus.SENT);
        } else if (message.getMessageDirection().equals(Message.MessageDirection.RECEIVE)) {
            message.setSentStatus(Message.SentStatus.RECEIVED);
        }
        message.setReceivedTime(System.currentTimeMillis());
        message.setObjectName(msgTagValue);
    }

    private String getSender(String sender) {
        return TextUtils.isEmpty(sender) ? this.curUserId : sender;
    }

    public void downloadMedia(final Conversation.ConversationType conversationType, final String targetId, final int type, final String mediaUrl, final IResultProgressCallback<String> callback) {
        int iErrorCodeForTypeAndTargetId = errorCodeForTypeAndTargetId(conversationType, targetId);
        if (iErrorCodeForTypeAndTargetId != 0) {
            if (callback != null) {
                callback.onError(iErrorCodeForTypeAndTargetId);
            }
        } else if (!TextUtils.isEmpty(mediaUrl)) {
            WorkThreadPool.getInstance().execute(new IAction() { // from class: io.rong.imlib.NativeClient.75
                @Override // io.rong.imlib.thread.IAction
                public void action() {
                    String cachePath = FileUtils.getCachePath(NativeClient.mContext, NativeClient.DOWNLOAD);
                    String fileSuffix = FtUtilities.getFileSuffix(mediaUrl);
                    String str = conversationType.getName() + targetId + mediaUrl;
                    final String fileName = FtUtilities.getFileName(cachePath, FtUtilities.extractFileNameFromUrl(mediaUrl, str.hashCode(), fileSuffix), true, NativeClient.this.mDownloadingFilePaths);
                    NativeClient.this.mDownloadingFilePaths.add(fileName);
                    final Date date = new Date(System.currentTimeMillis());
                    MediaDownloadEngine.getInstance().download(str, mediaUrl, fileName, new MediaDownloadEngine.DownloadEngineCallback() { // from class: io.rong.imlib.NativeClient.75.1
                        @Override // io.rong.imlib.filetransfer.download.MediaDownloadEngine.DownloadEngineCallback
                        public void onError(int code) {
                            NativeClient.this.mDownloadingFilePaths.remove(fileName);
                            FwLog.write(2, 0, FwLog.LogTag.L_MEDIA_S.getTag(), NativeClient.DOWNLOAD_MEDIA_KEYS, NativeClient.DOWNLOAD, FtConst.MediaType.setValue(type).getName(), false, 0, mediaUrl, Long.valueOf(new Date(System.currentTimeMillis()).getTime() - date.getTime()), Integer.valueOf(code));
                            RLog.d(NativeClient.TAG, "downloadMedia onError code =" + code);
                            if (callback != null) {
                                callback.onError(code);
                            }
                            StatsDataManager.getInstance().recordMediaDownload(false, mediaUrl, -1, -1);
                        }

                        @Override // io.rong.imlib.filetransfer.download.MediaDownloadEngine.DownloadEngineCallback
                        public void onComplete(String url) {
                            NativeClient.this.mDownloadingFilePaths.remove(fileName);
                            long time = new Date(System.currentTimeMillis()).getTime() - date.getTime();
                            long length = new File(url).length();
                            FwLog.write(5, 0, FwLog.LogTag.L_MEDIA_S.getTag(), NativeClient.DOWNLOAD_MEDIA_KEYS, NativeClient.DOWNLOAD, FtConst.MediaType.setValue(type).getName(), false, Long.valueOf(length / ConstantsAPI.AppSupportContentFlag.MMAPP_SUPPORT_XLS), mediaUrl, Long.valueOf(time), 0);
                            RLog.d(NativeClient.TAG, "downloadMedia onComplete fileUri =" + url);
                            if (callback != null) {
                                callback.onSuccess(url);
                            }
                            StatsDataManager.getInstance().recordMediaDownload(true, mediaUrl, (int) length, (int) time);
                        }

                        @Override // io.rong.imlib.filetransfer.download.MediaDownloadEngine.DownloadEngineCallback
                        public void onProgress(int progress) {
                            if (callback != null) {
                                callback.onProgress(progress);
                            }
                        }

                        @Override // io.rong.imlib.filetransfer.download.MediaDownloadEngine.DownloadEngineCallback
                        public void onCanceled(String tag) {
                            NativeClient.this.mDownloadingFilePaths.remove(fileName);
                            FwLog.write(5, 0, FwLog.LogTag.L_MEDIA_S.getTag(), NativeClient.DOWNLOAD_MEDIA_KEYS, NativeClient.DOWNLOAD, FtConst.MediaType.setValue(type).getName(), true, 0, mediaUrl, Long.valueOf(new Date(System.currentTimeMillis()).getTime() - date.getTime()), 0);
                        }
                    });
                }
            });
        } else if (callback != null) {
            callback.onError(IRongCoreEnum.CoreErrorCode.RC_INVALID_PARAMETER_MEDIA_URL.getValue());
        }
    }

    public void downloadMediaMessage(final Message message, final IDownloadMediaMessageCallback<Message> callback) {
        if (!this.nativeObj.isSoLoadFinished()) {
            RLog.e(TAG, "Not call init, or so file load failed.");
            if (callback != null) {
                callback.onError(IRongCoreEnum.CoreErrorCode.BIZ_ERROR_CLIENT_NOT_INIT.getValue());
                return;
            }
            return;
        }
        WorkThreadPool.getInstance().execute(new IAction() { // from class: io.rong.imlib.NativeClient.76
            @Override // io.rong.imlib.thread.IAction
            public void action() {
                String string;
                String str = "image";
                String fileSuffix = "";
                if ((message.getContent() instanceof ImageMessage) && ((ImageMessage) message.getContent()).getRemoteUri() != null) {
                    string = ((ImageMessage) message.getContent()).getRemoteUri().toString();
                } else if ((message.getContent() instanceof GIFMessage) && ((GIFMessage) message.getContent()).getRemoteUri() != null) {
                    string = ((GIFMessage) message.getContent()).getRemoteUri().toString();
                    fileSuffix = ".gif";
                } else {
                    boolean z = message.getContent() instanceof FileMessage;
                    str = LibStorageUtils.FILE;
                    if (z && ((FileMessage) message.getContent()).getFileUrl() != null) {
                        string = ((FileMessage) message.getContent()).getFileUrl().toString();
                        MediaMessageContent mediaMessageContent = (MediaMessageContent) message.getContent();
                        mediaMessageContent.setLocalPath(null);
                        NativeClient.this.nativeObj.SetMessageContent(message.getMessageId(), mediaMessageContent.encode(), "", NativeClient.this.getSearchableWord(mediaMessageContent));
                    } else if ((message.getContent() instanceof HQVoiceMessage) && ((HQVoiceMessage) message.getContent()).getFileUrl() != null) {
                        string = ((HQVoiceMessage) message.getContent()).getFileUrl().toString();
                        str = "audio";
                    } else if (!(message.getContent() instanceof MediaMessageContent) || ((MediaMessageContent) message.getContent()).getMediaUrl() == null) {
                        str = LibStorageUtils.MEDIA;
                        string = null;
                    } else {
                        string = ((MediaMessageContent) message.getContent()).getMediaUrl().toString();
                        if (message.getContent() instanceof SightMessage) {
                            str = "video";
                        }
                    }
                }
                if (TextUtils.isEmpty(string)) {
                    RLog.e(NativeClient.TAG, "remoteUrl of the media file can't be empty!");
                    IDownloadMediaMessageCallback iDownloadMediaMessageCallback = callback;
                    if (iDownloadMediaMessageCallback != null) {
                        iDownloadMediaMessageCallback.onError(IRongCoreEnum.CoreErrorCode.RC_INVALID_PARAMETER_MEDIA_URL.getValue());
                        return;
                    }
                    return;
                }
                String name = ((MediaMessageContent) message.getContent()).getName();
                if (TextUtils.isEmpty(name)) {
                    if (TextUtils.isEmpty(fileSuffix)) {
                        fileSuffix = FtUtilities.getFileSuffix(((MediaMessageContent) message.getContent()).getName());
                    }
                    name = FtUtilities.extractFileNameFromUrl(string, message.getMessageId(), fileSuffix);
                }
                final String fileName = FtUtilities.getFileName(FileUtils.getMediaDownloadDir(NativeClient.mContext, str), name, true, NativeClient.this.mDownloadingFilePaths);
                NativeClient.this.mDownloadingFilePaths.add(fileName);
                final FtConst.MimeType mimeType = FtUtilities.getMimeType(message);
                final Date date = new Date(System.currentTimeMillis());
                final String str2 = string;
                MediaDownloadEngine.getInstance().download(String.valueOf(message.getMessageId()), string, fileName, new MediaDownloadEngine.DownloadEngineCallback() { // from class: io.rong.imlib.NativeClient.76.1
                    @Override // io.rong.imlib.filetransfer.download.MediaDownloadEngine.DownloadEngineCallback
                    public void onError(int code) {
                        NativeClient.this.mDownloadingFilePaths.remove(fileName);
                        FwLog.write(2, 0, FwLog.LogTag.L_MEDIA_S.getTag(), NativeClient.DOWNLOAD_MEDIA_KEYS, NativeClient.DOWNLOAD, mimeType.getName(), false, 0, str2, Long.valueOf(new Date(System.currentTimeMillis()).getTime() - date.getTime()), Integer.valueOf(code));
                        RLog.d(NativeClient.TAG, "downloadMediaMessage onError code =" + code);
                        if (callback != null) {
                            callback.onError(code);
                        }
                        StatsDataManager.getInstance().recordMediaDownload(false, str2, -1, -1);
                    }

                    @Override // io.rong.imlib.filetransfer.download.MediaDownloadEngine.DownloadEngineCallback
                    public void onComplete(String localUrl) {
                        Message message2;
                        String str3 = localUrl;
                        NativeClient.this.mDownloadingFilePaths.remove(fileName);
                        long time = new Date(System.currentTimeMillis()).getTime() - date.getTime();
                        long length = new File(str3).length();
                        FwLog.write(5, 0, FwLog.LogTag.L_MEDIA_S.getTag(), NativeClient.DOWNLOAD_MEDIA_KEYS, NativeClient.DOWNLOAD, mimeType.getName(), false, Long.valueOf(length / ConstantsAPI.AppSupportContentFlag.MMAPP_SUPPORT_XLS), str2, Long.valueOf(time), 0);
                        RLog.d(NativeClient.TAG, "downloadMediaMessage onComplete fileUri =" + str3);
                        MediaMessageContent mediaMessageContent2 = (MediaMessageContent) message.getContent();
                        if (!FileUtils.isValidateLocalUri(Uri.parse(localUrl))) {
                            str3 = "file://" + str3;
                        }
                        if (TextUtils.isEmpty(message.getUId())) {
                            message2 = NativeClient.this.getMessage(message.getMessageId());
                        } else {
                            message2 = NativeClient.this.getMessageByUid(message.getUId());
                        }
                        if (message2 == null || !(message2.getContent() instanceof RecallNotificationMessage)) {
                            mediaMessageContent2.setLocalPath(Uri.parse(str3));
                            MessageHandler<? extends MessageContent> messageHandler = NativeClient.this.getMessageHandler(message.getObjectName());
                            if (messageHandler != null) {
                                messageHandler.encodeMessage(message);
                            }
                            NativeClient.this.nativeObj.SetMessageContent(message.getMessageId(), mediaMessageContent2.encode(), "", NativeClient.this.getSearchableWord(mediaMessageContent2));
                            if (callback != null) {
                                callback.onSuccess(message);
                            }
                            StatsDataManager.getInstance().recordMediaDownload(true, str2, (int) length, (int) time);
                        }
                    }

                    @Override // io.rong.imlib.filetransfer.download.MediaDownloadEngine.DownloadEngineCallback
                    public void onProgress(int progress) {
                        RLog.i(NativeClient.TAG, "download onProgress " + progress);
                        if (callback != null) {
                            callback.onProgress(progress);
                        }
                    }

                    @Override // io.rong.imlib.filetransfer.download.MediaDownloadEngine.DownloadEngineCallback
                    public void onCanceled(String tag) {
                        NativeClient.this.mDownloadingFilePaths.remove(fileName);
                        FwLog.write(5, 0, FwLog.LogTag.L_MEDIA_S.getTag(), NativeClient.DOWNLOAD_MEDIA_KEYS, NativeClient.DOWNLOAD, mimeType.getName(), true, 0, str2, Long.valueOf(new Date(System.currentTimeMillis()).getTime() - date.getTime()), 0);
                        if (callback != null) {
                            callback.onCanceled();
                        }
                    }
                });
            }
        });
    }

    public void downloadMediaFile(final String uid, final String fileUrl, final String fileName, final String path, final IDownloadMediaFileCallback<String> callback) {
        if (!this.nativeObj.isSoLoadFinished()) {
            RLog.e(TAG, "Not call init, or so file load failed.");
            if (callback != null) {
                callback.onError(IRongCoreEnum.CoreErrorCode.BIZ_ERROR_CLIENT_NOT_INIT.getValue());
                return;
            }
            return;
        }
        WorkThreadPool.getInstance().execute(new IAction() { // from class: io.rong.imlib.NativeClient.77
            @Override // io.rong.imlib.thread.IAction
            public void action() {
                IDownloadMediaFileCallback iDownloadMediaFileCallback;
                final Date date = new Date(System.currentTimeMillis());
                final String str = fileUrl;
                String strExtractFileNameFromUrl = fileName;
                if (TextUtils.isEmpty(strExtractFileNameFromUrl)) {
                    strExtractFileNameFromUrl = FtUtilities.extractFileNameFromUrl(fileUrl, !TextUtils.isEmpty(uid) ? uid.hashCode() : 0L, FtUtilities.getFileSuffix(fileUrl));
                }
                final String fileName2 = FtUtilities.getFileName(path, strExtractFileNameFromUrl, true, NativeClient.this.mDownloadingFilePaths);
                NativeClient.this.mDownloadingFilePaths.add(fileName2);
                if (!new File(FileUtils.getTempFilePath(NativeClient.mContext, uid)).exists()) {
                    try {
                        String strSubstring = fileName2.substring(path.length() + 1);
                        if (!strSubstring.equals(fileName) && (iDownloadMediaFileCallback = callback) != null) {
                            iDownloadMediaFileCallback.onFileNameChanged(strSubstring);
                        }
                    } catch (Exception e) {
                        RLog.e(NativeClient.TAG, "downloadMediaFile", e);
                    }
                }
                MediaDownloadEngine.getInstance().download(uid, fileUrl, fileName2, new MediaDownloadEngine.DownloadEngineCallback() { // from class: io.rong.imlib.NativeClient.77.1
                    @Override // io.rong.imlib.filetransfer.download.MediaDownloadEngine.DownloadEngineCallback
                    public void onError(int code) {
                        NativeClient.this.mDownloadingFilePaths.remove(fileName2);
                        FwLog.write(2, 0, FwLog.LogTag.L_MEDIA_S.getTag(), NativeClient.DOWNLOAD_MEDIA_FILE_KEYS, NativeClient.DOWNLOAD, false, 0, str, Long.valueOf(new Date(System.currentTimeMillis()).getTime() - date.getTime()), Integer.valueOf(code));
                        RLog.d(NativeClient.TAG, "downloadMediaMessage onError code =" + code);
                        if (callback != null) {
                            callback.onError(code);
                        }
                        StatsDataManager.getInstance().recordMediaDownload(false, str, -1, -1);
                    }

                    @Override // io.rong.imlib.filetransfer.download.MediaDownloadEngine.DownloadEngineCallback
                    public void onComplete(String localUrl) {
                        NativeClient.this.mDownloadingFilePaths.remove(fileName2);
                        long time = new Date(System.currentTimeMillis()).getTime() - date.getTime();
                        long length = new File(localUrl).length();
                        FwLog.write(5, 0, FwLog.LogTag.L_MEDIA_S.getTag(), NativeClient.DOWNLOAD_MEDIA_FILE_KEYS, NativeClient.DOWNLOAD, false, Long.valueOf(length / ConstantsAPI.AppSupportContentFlag.MMAPP_SUPPORT_XLS), str, Long.valueOf(time), 0);
                        RLog.d(NativeClient.TAG, "downloadMediaMessage onComplete fileUri =" + localUrl);
                        if (callback != null) {
                            callback.onSuccess(localUrl);
                        }
                        StatsDataManager.getInstance().recordMediaDownload(true, str, (int) length, (int) time);
                    }

                    @Override // io.rong.imlib.filetransfer.download.MediaDownloadEngine.DownloadEngineCallback
                    public void onProgress(int progress) {
                        RLog.i(NativeClient.TAG, "download onProgress " + progress + ",tag:" + uid);
                        if (callback != null) {
                            callback.onProgress(progress);
                        }
                    }

                    @Override // io.rong.imlib.filetransfer.download.MediaDownloadEngine.DownloadEngineCallback
                    public void onCanceled(String tag) {
                        NativeClient.this.mDownloadingFilePaths.remove(fileName2);
                        FwLog.write(5, 0, FwLog.LogTag.L_MEDIA_S.getTag(), NativeClient.DOWNLOAD_MEDIA_FILE_KEYS, NativeClient.DOWNLOAD, true, 0, str, Long.valueOf(new Date(System.currentTimeMillis()).getTime() - date.getTime()), 0);
                        if (callback != null) {
                            callback.onCanceled();
                        }
                    }
                });
            }
        });
    }

    public void getConversationNotificationStatus(final Conversation.ConversationType conversationType, final String targetId, String channelId, final IResultCallback<Integer> callback) {
        if (!this.nativeObj.isSoLoadFinished()) {
            RLog.e(TAG, "Not call init, or so file load failed.");
            if (callback != null) {
                callback.onError(IRongCoreEnum.CoreErrorCode.BIZ_ERROR_CLIENT_NOT_INIT.getValue());
                return;
            }
            return;
        }
        int iErrorCodeForTypeAndTargetId = errorCodeForTypeAndTargetId(conversationType, targetId);
        if (iErrorCodeForTypeAndTargetId == 0) {
            final String strDefaultChannelID = LibParamsVerify.defaultChannelID(conversationType, channelId);
            WorkThreadPool.getInstance().execute(new IAction() { // from class: io.rong.imlib.NativeClient.78
                @Override // io.rong.imlib.thread.IAction
                public void action() {
                    int value;
                    NativeObject.ConversationStatus[] conversationStatusArrGetConversationStatus = NativeClient.this.nativeObj.GetConversationStatus(new NativeObject.ConversationQueryParam[]{NativeClient.this.createConversationQueryParam(conversationType.getValue(), targetId, strDefaultChannelID)});
                    if (conversationStatusArrGetConversationStatus == null || conversationStatusArrGetConversationStatus.length == 0) {
                        RLog.e(NativeClient.TAG, "getConversationNotificationStatus status is null");
                        return;
                    }
                    if (conversationStatusArrGetConversationStatus[0].isIsBlock()) {
                        value = Conversation.ConversationNotificationStatus.DO_NOT_DISTURB.getValue();
                    } else {
                        value = Conversation.ConversationNotificationStatus.NOTIFY.getValue();
                    }
                    IResultCallback iResultCallback = callback;
                    if (iResultCallback != null) {
                        iResultCallback.onSuccess(Integer.valueOf(value));
                    }
                }
            });
        } else if (callback != null) {
            callback.onError(iErrorCodeForTypeAndTargetId);
        }
    }

    public void setConversationNotificationStatus(final Conversation.ConversationType conversationType, final String targetId, String channelId, final int level, final OperationCallback callback) {
        if (!this.nativeObj.isSoLoadFinished()) {
            RLog.e(TAG, "Not call init, or so file load failed.");
            if (callback != null) {
                callback.onError(IRongCoreEnum.CoreErrorCode.BIZ_ERROR_CLIENT_NOT_INIT.getValue());
                return;
            }
            return;
        }
        int iErrorCodeForTypeAndTargetId = errorCodeForTypeAndTargetId(conversationType, targetId);
        if (iErrorCodeForTypeAndTargetId == 0) {
            final String strDefaultChannelID = LibParamsVerify.defaultChannelID(conversationType, channelId);
            ProtocolSingleThreadPool.getInstance().execute(new IAction() { // from class: io.rong.imlib.NativeClient.79
                @Override // io.rong.imlib.thread.IAction
                public void action() {
                    NativeClient.this.nativeObj.SetBlockPushLevel(targetId, conversationType.getValue(), level, new NativeObject.PublishAckListener() { // from class: io.rong.imlib.NativeClient.79.1
                        @Override // io.rong.imlib.NativeObject.PublishAckListener
                        public void operationComplete(int status, String uid, long time) {
                            if (callback != null) {
                                if (status == 0) {
                                    callback.onSuccess();
                                } else {
                                    RLog.d(NativeClient.TAG, "setConversationNotificationStatus operationComplete: status = " + status);
                                    callback.onError(status);
                                }
                            }
                        }
                    }, strDefaultChannelID);
                }
            });
        } else if (callback != null) {
            callback.onError(iErrorCodeForTypeAndTargetId);
        }
    }

    /* JADX INFO: Access modifiers changed from: private */
    public void handleReceivedMessage(NativeObject.Message nativeMessage, int left, final boolean offline, boolean hasMsg, int cmdLeft, OnReceiveMessageListener listener) throws JSONException, IllegalAccessException, NoSuchFieldException, InstantiationException, IllegalArgumentException, InvocationTargetException {
        if (nativeMessage == null) {
            FwLog.write(2, 0, FwLog.LogTag.L_INTERCEPT_MSG_S.getTag(), "method|code|uid", "handleReceivedMessage", Integer.valueOf(IRongCoreEnum.CoreErrorCode.RC_MESSAGE_NULL_EXCEPTION.code), "nullNativeMessage");
            return;
        }
        final Message messageConvertMessage = convertMessage(nativeMessage);
        StatsDataManager.getInstance().recordReceiveMessage(messageConvertMessage);
        if (RtLogUploadManager.getInstance().handleReceivedMessage(messageConvertMessage)) {
            return;
        }
        List<OnReceiveMessageListener> list = this.receiveMessageListenerList;
        if (list != null && !list.isEmpty()) {
            Iterator<OnReceiveMessageListener> it = this.receiveMessageListenerList.iterator();
            while (it.hasNext()) {
                it.next().onReceived(messageConvertMessage, left, offline, hasMsg, cmdLeft);
            }
        }
        if (messageConvertMessage.getContent() instanceof MessageExpansionMessage) {
            ProtocolSingleThreadPool.getInstance().execute(new IAction() { // from class: io.rong.imlib.NativeClient.80
                @Override // io.rong.imlib.thread.IAction
                public void action() throws JSONException {
                    NativeClient.this.handleExpansionMsg(messageConvertMessage);
                }
            });
            return;
        }
        if (messageConvertMessage.getContent() instanceof DeliverMessage) {
            handleDeliverMsg(nativeMessage);
        } else if (messageConvertMessage.getContent() instanceof GroupDeliverReportMessage) {
            handleGroupDeliverMsg(nativeMessage);
        } else if (listener != null) {
            listener.onReceived(messageConvertMessage, left, offline, hasMsg, cmdLeft);
        }
    }

    private void handleGroupDeliverMsg(NativeObject.Message nativeMessage) throws JSONException, IllegalAccessException, NoSuchFieldException, InstantiationException, IllegalArgumentException, InvocationTargetException {
        if (nativeMessage == null) {
            RLog.e(TAG, "handleGroupDeliverMsg: nativeMessage is null");
            return;
        }
        Message messageConvertMessage = convertMessage(nativeMessage);
        MessageContent content = messageConvertMessage.getContent();
        if (!(content instanceof GroupDeliverReportMessage)) {
            RLog.e(TAG, "Content is not an instance of GroupDeliverReportMessage!");
            return;
        }
        GroupDeliverReportMessage groupDeliverReportMessage = (GroupDeliverReportMessage) content;
        IMessageDeliverListener iMessageDeliverListener = this.messageDeliverListener;
        if (iMessageDeliverListener != null) {
            try {
                iMessageDeliverListener.onGroupMessageDelivered(messageConvertMessage.getTargetId(), messageConvertMessage.getChannelId(), groupDeliverReportMessage.getGroupTotalCount(), groupDeliverReportMessage.getDeliverList());
            } catch (RemoteException unused) {
                RLog.e(TAG, "set deliver time RemoteException!");
            }
        }
    }

    private void handleDeliverMsg(NativeObject.Message nativeMessage) {
        if (nativeMessage == null) {
            RLog.e(TAG, "handleDeliverMsg: nativeMessage is null");
            return;
        }
        MessageContent content = convertMessage(nativeMessage).getContent();
        if (!(content instanceof DeliverMessage)) {
            RLog.e(TAG, "Content is not an instance of DeliverMessage!");
            return;
        }
        List<PrivateMessageDeliverInfo> messageDeliverInfoList = ((DeliverMessage) content).getMessageDeliverInfoList();
        if (messageDeliverInfoList == null || messageDeliverInfoList.size() == 0) {
            return;
        }
        int size = messageDeliverInfoList.size();
        NativeObject.Message[] messageArr = new NativeObject.Message[size];
        for (int i = 0; i < size; i++) {
            NativeObject.Message message = new NativeObject.Message();
            messageArr[i] = message;
            message.setSentTime(messageDeliverInfoList.get(i).getDeliverTime());
            messageArr[i].setUId(messageDeliverInfoList.get(i).getOriginalMsgUId());
        }
        if (setMessageDeliverTime(messageArr)) {
            IMessageDeliverListener iMessageDeliverListener = this.messageDeliverListener;
            if (iMessageDeliverListener != null) {
                try {
                    iMessageDeliverListener.onPrivateMessageDelivered(messageDeliverInfoList);
                    return;
                } catch (RemoteException unused) {
                    RLog.e(TAG, "set deliver time RemoteException!");
                    return;
                }
            }
            return;
        }
        RLog.e(TAG, "set deliver time error!");
    }

    public void setOnReceiveMessageListener(final OnReceiveMessageListener listener) {
        if (!this.nativeObj.isSoLoadFinished()) {
            RLog.e(TAG, "Not call init, or so file load failed.");
            return;
        }
        this.mMessageListener = listener;
        this.nativeObj.SetMessageListener(this.mNativeMessageListener);
        this.nativeObj.SetGetSearchableWordListener(this.mNativeSearchableWordListener);
    }

    public void setConnectionStatusListener(final ICodeListener listener) {
        ConnectionService.getInstance().setMainProgressConnectionStatusListener(listener);
    }

    public long getDeltaTime() {
        if (!this.nativeObj.isSoLoadFinished()) {
            RLog.e(TAG, "Not call init, or so file load failed.");
            return this.mDeltaTime;
        }
        long jCurrentTimeMillis = System.currentTimeMillis();
        if (jCurrentTimeMillis - this.mDeltaTimeCacheTimeMillis >= 60000) {
            long jGetDeltaTime = this.nativeObj.GetDeltaTime();
            this.mDeltaTime = jGetDeltaTime;
            if (jGetDeltaTime != 0) {
                this.mDeltaTimeCacheTimeMillis = jCurrentTimeMillis;
            }
        }
        return this.mDeltaTime;
    }

    public void clearConversations(final String channelId, final Conversation.ConversationType[] conversationTypes, final IBooleanCallback callback) {
        if (!this.nativeObj.isSoLoadFinished()) {
            RLog.e(TAG, "Not call init, or so file load failed.");
            handleBooleanCallbackFailure(IRongCoreEnum.CoreErrorCode.BIZ_ERROR_CLIENT_NOT_INIT.getValue(), callback);
            return;
        }
        int iErrorCodeForTypeList = errorCodeForTypeList(conversationTypes);
        if (iErrorCodeForTypeList != 0) {
            handleBooleanCallbackFailure(iErrorCodeForTypeList, callback);
        } else {
            ProtocolSingleThreadPool.getInstance().execute(new IAction() { // from class: io.rong.imlib.NativeClient.81
                @Override // io.rong.imlib.thread.IAction
                public void action() {
                    NativeObject.ConversationQueryParam[] conversationQueryParamArr = new NativeObject.ConversationQueryParam[conversationTypes.length];
                    for (int i = 0; i < conversationTypes.length; i++) {
                        NativeObject.ConversationQueryParam conversationQueryParam = new NativeObject.ConversationQueryParam();
                        conversationQueryParam.setConversationType(conversationTypes[i].getValue());
                        String strDefaultChannelID = LibParamsVerify.defaultChannelID(conversationTypes[i], channelId);
                        conversationQueryParam.setChannelId(strDefaultChannelID);
                        conversationQueryParam.setChannelIdValid(true ^ strDefaultChannelID.isEmpty());
                        conversationQueryParamArr[i] = conversationQueryParam;
                    }
                    NativeClient.this.handleBooleanCallbackComplete(NativeClient.this.nativeObj.ClearConversations(conversationQueryParamArr) == 0, callback);
                }
            });
        }
    }

    public void addToBlacklist(final String userId, final OperationCallback callback) {
        if (!this.nativeObj.isSoLoadFinished()) {
            RLog.e(TAG, "Not call init, or so file load failed.");
            if (callback != null) {
                callback.onError(IRongCoreEnum.CoreErrorCode.BIZ_ERROR_CLIENT_NOT_INIT.getValue());
                return;
            }
            return;
        }
        int iErrorCodeForTargetId = errorCodeForTargetId(userId);
        if (iErrorCodeForTargetId == 0) {
            ProtocolSingleThreadPool.getInstance().execute(new IAction() { // from class: io.rong.imlib.NativeClient.82
                @Override // io.rong.imlib.thread.IAction
                public void action() {
                    NativeClient.this.nativeObj.AddToBlacklist(userId, new NativeObject.PublishAckListener() { // from class: io.rong.imlib.NativeClient.82.1
                        @Override // io.rong.imlib.NativeObject.PublishAckListener
                        public void operationComplete(int code, String msgUId, long timestamp) {
                            if (callback == null) {
                                return;
                            }
                            if (code == 0) {
                                callback.onSuccess();
                            } else {
                                callback.onError(code);
                            }
                        }
                    });
                }
            });
        } else if (callback != null) {
            callback.onError(iErrorCodeForTargetId);
        }
    }

    public void recallMessage(final String objectName, final byte[] content, String pushContent, final Message message, final boolean disablePush, final OperationCallback callback) {
        final long jCurrentTimeMillis = System.currentTimeMillis();
        FwLog.debug(FwLog.LogTag.L_RECALL_UG_MSG_T, FwLog.param("session", Long.valueOf(jCurrentTimeMillis)).add("messageUid", message == null ? "" : message.getUId()));
        if (!this.nativeObj.isSoLoadFinished()) {
            RLog.e(TAG, "Not call init, or so file load failed.");
            FwLog.debug(FwLog.LogTag.L_RECALL_UG_MSG_R, FwLog.param("session", Long.valueOf(jCurrentTimeMillis)).add("error", Integer.valueOf(IRongCoreEnum.CoreErrorCode.BIZ_ERROR_CLIENT_NOT_INIT.getValue())));
            if (callback != null) {
                callback.onError(IRongCoreEnum.CoreErrorCode.BIZ_ERROR_CLIENT_NOT_INIT.getValue());
                return;
            }
            return;
        }
        if (message == null) {
            RLog.e(TAG, "message can't be null!");
            if (callback != null) {
                callback.onError(IRongCoreEnum.CoreErrorCode.RC_INVALID_PARAMETER_MESSAGE.getValue());
                return;
            }
            return;
        }
        final String strDefaultChannelID = LibParamsVerify.defaultChannelID(message);
        final NativeObject.PushConfig pushConfigBuildPushConfig = buildPushConfig(message, pushContent, null);
        ProtocolSingleThreadPool.getInstance().execute(new IAction() { // from class: io.rong.imlib.NativeClient.83
            @Override // io.rong.imlib.thread.IAction
            public void action() {
                NativeClient.this.nativeObj.RecallMessage(message.isDisableUpdateLastMessage(), objectName, content, pushConfigBuildPushConfig, new NativeObject.PublishAckListener() { // from class: io.rong.imlib.NativeClient.83.1
                    @Override // io.rong.imlib.NativeObject.PublishAckListener
                    public void operationComplete(int code, String msgUId, long sendTime) {
                        FwLog.debug(FwLog.LogTag.L_RECALL_UG_MSG_R, FwLog.param("session", Long.valueOf(jCurrentTimeMillis)).add(o.c, Boolean.valueOf(code == 0)));
                        if (callback != null) {
                            if (code == 0) {
                                callback.onSuccess();
                            } else {
                                callback.onError(code);
                            }
                        }
                    }
                }, disablePush, strDefaultChannelID, message.getDirectedUserIds() != null ? (String[]) message.getDirectedUserIds().toArray(new String[0]) : new String[0]);
            }
        });
    }

    public void removeFromBlacklist(final String userId, final OperationCallback callback) {
        if (!this.nativeObj.isSoLoadFinished()) {
            RLog.e(TAG, "Not call init, or so file load failed.");
            if (callback != null) {
                callback.onError(IRongCoreEnum.CoreErrorCode.BIZ_ERROR_CLIENT_NOT_INIT.getValue());
                return;
            }
            return;
        }
        int iErrorCodeForTargetId = errorCodeForTargetId(userId);
        if (iErrorCodeForTargetId == 0) {
            ProtocolSingleThreadPool.getInstance().execute(new IAction() { // from class: io.rong.imlib.NativeClient.84
                @Override // io.rong.imlib.thread.IAction
                public void action() {
                    NativeClient.this.nativeObj.RemoveFromBlacklist(userId, new NativeObject.PublishAckListener() { // from class: io.rong.imlib.NativeClient.84.1
                        @Override // io.rong.imlib.NativeObject.PublishAckListener
                        public void operationComplete(int code, String msgUId, long timestamp) {
                            if (callback == null) {
                                return;
                            }
                            if (code == 0) {
                                callback.onSuccess();
                            } else {
                                callback.onError(code);
                            }
                        }
                    });
                }
            });
        } else if (callback != null) {
            callback.onError(iErrorCodeForTargetId);
        }
    }

    public void getBlacklistStatus(final String userId, final IResultCallback<BlacklistStatus> callback) {
        if (!this.nativeObj.isSoLoadFinished()) {
            RLog.e(TAG, "Not call init, or so file load failed.");
            if (callback != null) {
                callback.onError(IRongCoreEnum.CoreErrorCode.BIZ_ERROR_CLIENT_NOT_INIT.getValue());
                return;
            }
            return;
        }
        int iErrorCodeForTargetId = errorCodeForTargetId(userId);
        if (iErrorCodeForTargetId == 0) {
            WorkThreadPool.getInstance().execute(new IAction() { // from class: io.rong.imlib.NativeClient.85
                @Override // io.rong.imlib.thread.IAction
                public void action() {
                    NativeClient.this.nativeObj.GetBlacklistStatus(userId, new NativeObject.BizAckListener() { // from class: io.rong.imlib.NativeClient.85.1
                        @Override // io.rong.imlib.NativeObject.BizAckListener
                        public void operationComplete(int opStatus, int status) {
                            if (callback == null) {
                                return;
                            }
                            if (opStatus != 0) {
                                callback.onError(opStatus);
                            } else if (status == 0) {
                                callback.onSuccess(BlacklistStatus.EXIT_BLACK_LIST);
                            } else if (status == 101) {
                                callback.onSuccess(BlacklistStatus.NOT_EXIT_BLACK_LIST);
                            }
                        }
                    });
                }
            });
        } else if (callback != null) {
            callback.onError(iErrorCodeForTargetId);
        }
    }

    public void getBlacklist(final IStringCallback callback) {
        if (!this.nativeObj.isSoLoadFinished()) {
            RLog.e(TAG, "Not call init, or so file load failed.");
            handleStringCallbackFailure(IRongCoreEnum.CoreErrorCode.BIZ_ERROR_CLIENT_NOT_INIT.getValue(), callback);
        } else {
            WorkThreadPool.getInstance().execute(new IAction() { // from class: io.rong.imlib.NativeClient.86
                @Override // io.rong.imlib.thread.IAction
                public void action() {
                    NativeClient.this.nativeObj.GetBlacklist(new NativeObject.SetBlacklistListener() { // from class: io.rong.imlib.NativeClient.86.1
                        @Override // io.rong.imlib.NativeObject.SetBlacklistListener
                        public void OnSuccess(String userIds) {
                            NativeClient.this.handleStringCallbackComplete(userIds, callback);
                        }

                        @Override // io.rong.imlib.NativeObject.SetBlacklistListener
                        public void OnError(int errorCode) {
                            NativeClient.this.handleStringCallbackFailure(errorCode, callback);
                        }
                    });
                }
            });
        }
    }

    public void getUploadToken(int fileType, String fileName, String httpMethod, String queryInfo, String downloadUrl, String extra, long fileSize, NativeObject.FileTokenListener callback) {
        this.nativeObj.GetUploadToken(fileType, fileName, httpMethod, queryInfo, downloadUrl, extra, fileSize, NavigationClient.getInstance().getIPType(mContext), callback);
    }

    public void getDownloadUrl(int fileType, String mimeKey, String fileName, int serverType, String extra, long fileSize, NativeObject.TokenListener callback) {
        this.nativeObj.GetDownloadUrl(fileType, mimeKey, fileName, serverType, extra, (long) Math.ceil(fileSize / 1024.0d), NavigationClient.getInstance().getIPType(mContext), callback);
    }

    public void setNotificationQuietHours(String startTime, int spanMinutes, String timeZone, int level, final OperationCallback callback) {
        if (!this.nativeObj.isSoLoadFinished()) {
            RLog.e(TAG, "Not call init, or so file load failed.");
            if (callback != null) {
                callback.onError(IRongCoreEnum.CoreErrorCode.BIZ_ERROR_CLIENT_NOT_INIT.getValue());
                return;
            }
            return;
        }
        if (spanMinutes <= 0 || spanMinutes >= 1440) {
            if (callback != null) {
                callback.onError(IRongCoreEnum.CoreErrorCode.INVALID_PARAMETER_SPAN_MINUTES.getValue());
            }
        } else if (TextUtils.isEmpty(startTime)) {
            if (callback != null) {
                callback.onError(IRongCoreEnum.CoreErrorCode.RC_INVALID_PARAMETER_TIME_STRING.getValue());
            }
        } else if (Pattern.compile("^(([0-1][0-9])|2[0-3]):[0-5][0-9]:([0-5][0-9])$").matcher(startTime).find()) {
            ProtocolSingleThreadPool.getInstance().execute(new AnonymousClass87(startTime, spanMinutes, timeZone, callback, level));
        } else if (callback != null) {
            callback.onError(IRongCoreEnum.CoreErrorCode.RC_INVALID_PARAMETER_TIME_STRING.getValue());
        }
    }

    /* renamed from: io.rong.imlib.NativeClient$87, reason: invalid class name */
    class AnonymousClass87 implements IAction {
        final /* synthetic */ OperationCallback val$callback;
        final /* synthetic */ int val$level;
        final /* synthetic */ int val$spanMinutes;
        final /* synthetic */ String val$startTime;
        final /* synthetic */ String val$timeZone;

        AnonymousClass87(final String val$startTime, final int val$spanMinutes, final String val$timeZone, final OperationCallback val$callback, final int val$level) {
            this.val$startTime = val$startTime;
            this.val$spanMinutes = val$spanMinutes;
            this.val$timeZone = val$timeZone;
            this.val$callback = val$callback;
            this.val$level = val$level;
        }

        @Override // io.rong.imlib.thread.IAction
        public void action() {
            NativeObject nativeObject = NativeClient.this.nativeObj;
            String str = this.val$startTime;
            int i = this.val$spanMinutes;
            String str2 = this.val$timeZone;
            final OperationCallback operationCallback = this.val$callback;
            nativeObject.AddPushSetting(str, i, str2, new NativeObject.PostQueryCallback() { // from class: io.rong.imlib.NativeClient$87$$ExternalSyntheticLambda0
                @Override // io.rong.imlib.NativeObject.PostQueryCallback
                public final void OnQueryComplete(int i2) {
                    NativeClient.AnonymousClass87.lambda$action$0(operationCallback, i2);
                }
            }, this.val$level);
        }

        static /* synthetic */ void lambda$action$0(OperationCallback operationCallback, int i) {
            if (operationCallback == null) {
                return;
            }
            if (i == 0) {
                operationCallback.onSuccess();
            } else {
                operationCallback.onError(i);
            }
        }
    }

    public void removeNotificationQuietHours(final OperationCallback callback) {
        if (!this.nativeObj.isSoLoadFinished()) {
            RLog.e(TAG, "Not call init, or so file load failed.");
            if (callback != null) {
                callback.onError(IRongCoreEnum.CoreErrorCode.BIZ_ERROR_CLIENT_NOT_INIT.getValue());
                return;
            }
            return;
        }
        ProtocolSingleThreadPool.getInstance().execute(new IAction() { // from class: io.rong.imlib.NativeClient.88
            @Override // io.rong.imlib.thread.IAction
            public void action() {
                NativeClient.this.nativeObj.RemovePushSetting(new NativeObject.PublishAckListener() { // from class: io.rong.imlib.NativeClient.88.1
                    @Override // io.rong.imlib.NativeObject.PublishAckListener
                    public void operationComplete(int code, String msgUId, long timestamp) {
                        if (code == 0) {
                            callback.onSuccess();
                        } else {
                            callback.onError(code);
                        }
                    }
                });
            }
        });
    }

    public void getNotificationQuietHours(final GetNotificationQuietHoursCallback callback) {
        if (!this.nativeObj.isSoLoadFinished()) {
            RLog.e(TAG, "Not call init, or so file load failed.");
            if (callback != null) {
                callback.onError(IRongCoreEnum.CoreErrorCode.BIZ_ERROR_CLIENT_NOT_INIT.getValue());
                return;
            }
            return;
        }
        WorkThreadPool.getInstance().execute(new IAction() { // from class: io.rong.imlib.NativeClient.89
            @Override // io.rong.imlib.thread.IAction
            public void action() {
                NativeClient.this.nativeObj.QueryPushSetting(new NativeObject.PushSettingCallback() { // from class: io.rong.imlib.NativeClient.89.1
                    @Override // io.rong.imlib.NativeObject.PushSettingCallback
                    public void OnSuccess(String startTime, int spanMins, int level, String timeZone) {
                        if (callback == null) {
                            return;
                        }
                        callback.onSuccess(startTime, spanMins, timeZone, level);
                    }

                    @Override // io.rong.imlib.NativeObject.PushSettingCallback
                    public void OnError(int status) {
                        if (callback == null) {
                            return;
                        }
                        callback.onError(status);
                    }
                });
            }
        });
    }

    public void updateMessageReceiptStatus(final String targetId, final int categoryId, final String channelId, final long timestamp, final IBooleanCallback callback) {
        if (!this.nativeObj.isSoLoadFinished()) {
            RLog.e(TAG, "Not call init, or so file load failed.");
            handleBooleanCallbackFailure(IRongCoreEnum.CoreErrorCode.BIZ_ERROR_CLIENT_NOT_INIT.getValue(), callback);
        } else {
            ProtocolSingleThreadPool.getInstance().execute(new IAction() { // from class: io.rong.imlib.NativeClient.90
                @Override // io.rong.imlib.thread.IAction
                public void action() {
                    NativeClient.this.handleBooleanCallbackComplete(NativeClient.this.nativeObj.UpdateMessageReceiptStatus(targetId, categoryId, timestamp, channelId), callback);
                }
            });
        }
    }

    public void clearUnreadByReceipt(final int conversationType, final String targetId, final String channelId, final long timestamp, final IBooleanCallback callback) {
        if (!this.nativeObj.isSoLoadFinished()) {
            RLog.e(TAG, "Not call init, or so file load failed.");
            handleBooleanCallbackFailure(IRongCoreEnum.CoreErrorCode.BIZ_ERROR_CLIENT_NOT_INIT.getValue(), callback);
        } else {
            ProtocolSingleThreadPool.getInstance().execute(new IAction() { // from class: io.rong.imlib.NativeClient.91
                @Override // io.rong.imlib.thread.IAction
                public void action() {
                    NativeClient.this.handleBooleanCallbackComplete(NativeClient.this.nativeObj.ClearUnreadByReceipt(targetId, conversationType, timestamp, channelId), callback);
                }
            });
        }
    }

    public long getSendTimeByMessageId(int messageId) {
        if (!this.nativeObj.isSoLoadFinished()) {
            RLog.e(TAG, "Not call init, or so file load failed.");
            return 0L;
        }
        return this.nativeObj.GetSendTimeByMessageId(messageId);
    }

    public void updateConversationInfo(final Conversation.ConversationType conversationType, final String targetId, String channelId, final String title, final String portrait, final IBooleanCallback callback) {
        if (!this.nativeObj.isSoLoadFinished()) {
            RLog.e(TAG, "Not call init, or so file load failed.");
            handleBooleanCallbackFailure(IRongCoreEnum.CoreErrorCode.BIZ_ERROR_CLIENT_NOT_INIT.getValue(), callback);
        } else {
            final String strDefaultChannelID = LibParamsVerify.defaultChannelID(conversationType, channelId);
            ProtocolSingleThreadPool.getInstance().execute(new IAction() { // from class: io.rong.imlib.NativeClient.92
                @Override // io.rong.imlib.thread.IAction
                public void action() {
                    NativeClient.this.handleBooleanCallbackComplete(NativeClient.this.nativeObj.UpdateConversationInfo(targetId, conversationType.getValue(), title, portrait, strDefaultChannelID), callback);
                }
            });
        }
    }

    public void getVoIPKey(int engineType, String channelName, String extra, final IResultCallback<String> callback) {
        if (!this.nativeObj.isSoLoadFinished()) {
            RLog.e(TAG, "Not call init, or so file load failed.");
            if (callback != null) {
                callback.onError(IRongCoreEnum.CoreErrorCode.BIZ_ERROR_CLIENT_NOT_INIT.getValue());
                return;
            }
            return;
        }
        this.nativeObj.GetVoIPKey(engineType, channelName, extra, new NativeObject.TokenListener() { // from class: io.rong.imlib.NativeClient.93
            @Override // io.rong.imlib.NativeObject.TokenListener
            public void OnError(int errorCode, String token) {
                if (errorCode == 0) {
                    callback.onSuccess(token);
                } else {
                    callback.onError(errorCode);
                }
            }
        });
    }

    public String getVoIPCallInfo() {
        return NavigationClient.getInstance().getVoIPCallInfo(mContext);
    }

    public boolean isGzipEnabled() {
        return NavigationClient.getInstance().isGzipEnabled(mContext);
    }

    public boolean isOpenDefaultChannel() {
        return NavigationClient.getInstance().isOpenDefaultChannel(mContext);
    }

    public String getNavPreferenceValue(String key) {
        return NavigationClient.getInstance().getNavPreferenceValue(mContext, key);
    }

    public void requestNav(String appKey, String token, boolean notify) {
        NavigationClient.getInstance().requestNavi(appKey, token, notify);
    }

    public String getSaveCacheDir() {
        File file = new File(SavePathUtils.getSavePath(mContext.getCacheDir().getAbsolutePath()) + File.separator + this.appKey + File.separator + this.curUserId);
        if (!file.exists()) {
            RLog.i(TAG, "result = " + file.mkdirs());
        }
        return file.getAbsolutePath();
    }

    public Uri obtainMediaFileSavedUri() {
        return Uri.parse(SavePathUtils.getSavePath(mContext.getFilesDir().getAbsolutePath()) + File.separator + (DeviceUtils.ShortMD5(2, this.appKey, this.curUserId) + "_" + getDbCacheModified()));
    }

    protected long getDbCacheModified() {
        cacheDbModified();
        String str = this.appKey + "-" + this.curUserId;
        if (this.dbLastModified.get(str) != null) {
            return this.dbLastModified.get(str).longValue();
        }
        return 0L;
    }

    private void cacheDbModified() {
        String str = this.appKey + "-" + this.curUserId;
        if (this.dbLastModified.containsKey(str)) {
            return;
        }
        long dbLastModified = getDbLastModified(mContext, this.appKey, this.curUserId, LibStorageUtils.DB_STORAGE_PRIVATE);
        if (dbLastModified > 0) {
            this.dbLastModified.put(str, Long.valueOf(dbLastModified));
            return;
        }
        long dbLastModified2 = getDbLastModified(mContext, this.appKey, this.curUserId, LibStorageUtils.DB_STORAGE);
        if (dbLastModified2 > 0) {
            this.dbLastModified.put(str, Long.valueOf(dbLastModified2));
        }
    }

    public long getDbLastModified(Context context, String appKey, String userId, String dbName) {
        String dbPath = getDbPath(context, appKey, userId, dbName);
        if (TextUtils.isEmpty(dbPath)) {
            return -1L;
        }
        File file = new File(dbPath);
        if (file.exists()) {
            return file.lastModified();
        }
        return -1L;
    }

    public String getDbPath(Context context, String appKey, String userId, String dbName) {
        String[] strArr = {context.getFilesDir().toString(), appKey, userId, dbName};
        StringBuilder sb = new StringBuilder();
        for (int i = 0; i < 4; i++) {
            sb.append(strArr[i]);
            if (i < 3) {
                sb.append(File.separator);
            }
        }
        return sb.toString();
    }

    public void initHttpDns() {
        if (!this.nativeObj.isSoLoadFinished()) {
            RLog.e(TAG, "Not call init, or so file load failed.");
        } else {
            HttpDnsManager.getInstance().initHttpDns(mContext, this.nativeObj);
        }
    }

    public boolean setMessageContent(int messageId, byte[] messageContent, String objectName, String searchWord) {
        if (!this.nativeObj.isSoLoadFinished()) {
            RLog.e(TAG, "Not call init, or so file load failed.");
            return false;
        }
        return this.nativeObj.SetMessageContent(messageId, messageContent, objectName, searchWord);
    }

    public String getToken() {
        return NavigationCacheHelper.getToken(mContext);
    }

    public boolean isKvStorageEnabled() {
        return NavigationCacheHelper.isKvStorageEnabled(mContext);
    }

    public boolean isDnsEnabled() {
        return NavigationCacheHelper.isDnsEnabled(mContext);
    }

    public boolean unreadCountDroveByServer() {
        return NavigationCacheHelper.unreadCountDroveByServer(mContext);
    }

    public boolean isGROpened() {
        return NavigationCacheHelper.isGetRemoteEnabled(mContext);
    }

    public String getDeviceId() {
        return this.deviceId;
    }

    private boolean isMentionedMessage(Message message) {
        return (message == null || message.getContent() == null || message.getContent().getMentionedInfo() == null) ? false : true;
    }

    public void getUnreadMentionedMessages(final Conversation.ConversationType conversationType, final String targetId, String channelId, final int count, final boolean desc, final IProgressResultCallback callback) {
        if (!this.nativeObj.isSoLoadFinished()) {
            RLog.e(TAG, "Not call init, or so file load failed.");
            handleProgressResultCallbackFailure(IRongCoreEnum.CoreErrorCode.BIZ_ERROR_CLIENT_NOT_INIT.getValue(), callback);
            return;
        }
        int iErrorCodeForTypeAndTargetId = errorCodeForTypeAndTargetId(conversationType, targetId);
        if (iErrorCodeForTypeAndTargetId != 0) {
            handleProgressResultCallbackFailure(iErrorCodeForTypeAndTargetId, callback);
        } else {
            final String strDefaultChannelID = LibParamsVerify.defaultChannelID(conversationType, channelId);
            WorkThreadPool.getInstance().execute(new IAction() { // from class: io.rong.imlib.NativeClient.94
                @Override // io.rong.imlib.thread.IAction
                public void action() {
                    NativeClient.this.handleProgressResultCallbackComplete(NativeClient.this.convertMsgFromNativeMessage(NativeClient.this.nativeObj.GetMentionMessages(targetId.trim(), conversationType.getValue(), strDefaultChannelID, count, desc)), callback);
                }
            });
        }
    }

    boolean updateReadReceiptRequestInfo(String msgUId, String info) {
        if (!this.nativeObj.isSoLoadFinished()) {
            RLog.e(TAG, "Not call init, or so file load failed.");
            return false;
        }
        return this.nativeObj.UpdateReadReceiptRequestInfo(msgUId, info);
    }

    void registerCmdMsgType(String objName) {
        if (!this.nativeObj.isSoLoadFinished()) {
            RLog.e(TAG, "Not call init, or so file load failed.");
            return;
        }
        if (TextUtils.isEmpty(objName)) {
            RLog.d(TAG, "registerCmdMsgType parameter error");
            return;
        }
        if (this.mCmdObjectNameSet != null) {
            RLog.d(TAG, "registerCmdMsgType mCmdObjectNameSet is null");
            this.mCmdObjectNameSet.add(objName);
        }
        if (this.nativeObj != null) {
            RLog.d(TAG, "registerCmdMsgType nativeObj is null");
            this.nativeObj.RegisterCmdMsgType(new String[]{objName});
        }
    }

    void registerCmdMsgType(List<String> objNameList) {
        if (!this.nativeObj.isSoLoadFinished()) {
            RLog.e(TAG, "Not call init, or so file load failed.");
            return;
        }
        if (objNameList == null || objNameList.isEmpty()) {
            RLog.d(TAG, "registerCmdMsgType list is empty");
            return;
        }
        ArrayList arrayList = new ArrayList();
        for (String str : objNameList) {
            if (!TextUtils.isEmpty(str)) {
                arrayList.add(str);
            }
        }
        if (this.mCmdObjectNameSet != null) {
            RLog.d(TAG, "registerCmdMsgType mCmdObjectNameSet is null");
            this.mCmdObjectNameSet.addAll(arrayList);
        }
        if (this.nativeObj != null) {
            RLog.d(TAG, "registerCmdMsgType nativeObj is null");
            this.nativeObj.RegisterCmdMsgType((String[]) arrayList.toArray(new String[0]));
        }
    }

    void registerDeleteMessageType(List<String> objNames) {
        if (!this.nativeObj.isSoLoadFinished()) {
            RLog.e(TAG, "Not call init, or so file load failed.");
        } else {
            if (objNames == null || objNames.isEmpty()) {
                return;
            }
            RLog.e(TAG, "registerDeleteMessageType size: " + objNames.size());
            this.nativeObj.RegisterDeleteMessageType((String[]) objNames.toArray(new String[0]));
        }
    }

    void searchMessages(String targetId, Conversation.ConversationType conversationType, String channelId, String keyword, int count, long timestamp, IProgressResultCallback callback) {
        long jCurrentTimeMillis = System.currentTimeMillis();
        FwLog.debug(FwLog.LogTag.L_SEARCH_MSG_T, FwLog.param("session", Long.valueOf(jCurrentTimeMillis)).add("conversationType", conversationType).add("targetId", targetId).add("channelId", channelId).add("keyword", keyword).add(StatsDataManager.COUNT, Integer.valueOf(count)).add("timestamp", Long.valueOf(timestamp)));
        if (!this.nativeObj.isSoLoadFinished()) {
            RLog.e(TAG, "Not call init, or so file load failed.");
            FwLog.debug(FwLog.LogTag.L_SEARCH_MSG_R, FwLog.param("session", Long.valueOf(jCurrentTimeMillis)).add("error", Integer.valueOf(IRongCoreEnum.CoreErrorCode.BIZ_ERROR_CLIENT_NOT_INIT.getValue())));
            handleProgressResultCallbackFailure(IRongCoreEnum.CoreErrorCode.BIZ_ERROR_CLIENT_NOT_INIT.getValue(), callback);
            return;
        }
        WorkThreadPool.getInstance().execute(new AnonymousClass95(conversationType, targetId, channelId, keyword, count, timestamp, jCurrentTimeMillis, callback));
    }

    /* renamed from: io.rong.imlib.NativeClient$95, reason: invalid class name */
    class AnonymousClass95 implements IAction {
        final /* synthetic */ IProgressResultCallback val$callback;
        final /* synthetic */ String val$channelId;
        final /* synthetic */ Conversation.ConversationType val$conversationType;
        final /* synthetic */ int val$count;
        final /* synthetic */ String val$keyword;
        final /* synthetic */ long val$session;
        final /* synthetic */ String val$targetId;
        final /* synthetic */ long val$timestamp;

        AnonymousClass95(final Conversation.ConversationType val$conversationType, final String val$targetId, final String val$channelId, final String val$keyword, final int val$count, final long val$timestamp, final long val$session, final IProgressResultCallback val$callback) {
            this.val$conversationType = val$conversationType;
            this.val$targetId = val$targetId;
            this.val$channelId = val$channelId;
            this.val$keyword = val$keyword;
            this.val$count = val$count;
            this.val$timestamp = val$timestamp;
            this.val$session = val$session;
            this.val$callback = val$callback;
        }

        @Override // io.rong.imlib.thread.IAction
        public void action() {
            NativeObject.ConversationQueryParam[] singleConversationQueryParams = NativeClient.this.getSingleConversationQueryParams(this.val$conversationType.getValue(), this.val$targetId, this.val$channelId);
            NativeObject.SearchMessageParam searchMessageParam = new NativeObject.SearchMessageParam();
            searchMessageParam.setKeyword(this.val$keyword);
            searchMessageParam.setLimit(this.val$count);
            searchMessageParam.setEndTime(Math.max(0L, this.val$timestamp - 1));
            NativeObject nativeObject = NativeClient.this.nativeObj;
            final long j = this.val$session;
            final IProgressResultCallback iProgressResultCallback = this.val$callback;
            int iSearchMessage = nativeObject.SearchMessage(singleConversationQueryParams, searchMessageParam, new NativeObject.SearchMessageCallback() { // from class: io.rong.imlib.NativeClient$95$$ExternalSyntheticLambda0
                @Override // io.rong.imlib.NativeObject.SearchMessageCallback
                public final void OnSearchMessageComplete(int i, NativeObject.SearchMessageResult searchMessageResult) {
                    this.f$0.m416lambda$action$0$iorongimlibNativeClient$95(j, iProgressResultCallback, i, searchMessageResult);
                }
            });
            if (iSearchMessage != 0) {
                FwLog.debug(FwLog.LogTag.L_SEARCH_MSG_R, FwLog.param("session", Long.valueOf(this.val$session)).add("error", Integer.valueOf(iSearchMessage)));
                NativeClient.this.handleProgressResultCallbackFailure(iSearchMessage, this.val$callback);
            }
        }

        /* renamed from: lambda$action$0$io-rong-imlib-NativeClient$95, reason: not valid java name */
        /* synthetic */ void m416lambda$action$0$iorongimlibNativeClient$95(long j, IProgressResultCallback iProgressResultCallback, int i, NativeObject.SearchMessageResult searchMessageResult) {
            List listConvertMsgFromNativeMessage = NativeClient.this.convertMsgFromNativeMessage(searchMessageResult.getMessages());
            FwLog.debug(FwLog.LogTag.L_SEARCH_MSG_R, FwLog.param("session", Long.valueOf(j)).add(o.c, ChannelClientImpl.createLogMsgFromMessageList(listConvertMsgFromNativeMessage)));
            NativeClient.this.handleProgressResultCallbackComplete(listConvertMsgFromNativeMessage, iProgressResultCallback);
        }
    }

    void searchMessagesByTimestamp(String targetId, int conversationType, String channelId, String keyword, long startTime, long endTime, int offset, int limit, IProgressResultCallback callback) {
        long jCurrentTimeMillis = System.currentTimeMillis();
        FwLog.debug(FwLog.LogTag.L_SEARCH_MSG_BY_TIME_T, FwLog.param("session", Long.valueOf(jCurrentTimeMillis)).add("conversationType", Integer.valueOf(conversationType)).add("targetId", targetId).add("channelId", channelId).add("keyword", keyword).add(Constant.START_TIME, Long.valueOf(startTime)).add("endTime", Long.valueOf(endTime)).add("offset", Integer.valueOf(offset)).add("limit", Integer.valueOf(limit)));
        if (!this.nativeObj.isSoLoadFinished()) {
            RLog.e(TAG, "Not call init, or so file load failed.");
            FwLog.debug(FwLog.LogTag.L_SEARCH_MSG_BY_TIME_R, FwLog.param("session", Long.valueOf(jCurrentTimeMillis)).add("error", Integer.valueOf(IRongCoreEnum.CoreErrorCode.BIZ_ERROR_CLIENT_NOT_INIT.getValue())));
            handleProgressResultCallbackFailure(IRongCoreEnum.CoreErrorCode.BIZ_ERROR_CLIENT_NOT_INIT.getValue(), callback);
            return;
        }
        WorkThreadPool.getInstance().execute(new AnonymousClass96(conversationType, targetId, channelId, keyword, limit, offset, startTime, endTime, jCurrentTimeMillis, callback));
    }

    /* renamed from: io.rong.imlib.NativeClient$96, reason: invalid class name */
    class AnonymousClass96 implements IAction {
        final /* synthetic */ IProgressResultCallback val$callback;
        final /* synthetic */ String val$channelId;
        final /* synthetic */ int val$conversationType;
        final /* synthetic */ long val$endTime;
        final /* synthetic */ String val$keyword;
        final /* synthetic */ int val$limit;
        final /* synthetic */ int val$offset;
        final /* synthetic */ long val$session;
        final /* synthetic */ long val$startTime;
        final /* synthetic */ String val$targetId;

        AnonymousClass96(final int val$conversationType, final String val$targetId, final String val$channelId, final String val$keyword, final int val$limit, final int val$offset, final long val$startTime, final long val$endTime, final long val$session, final IProgressResultCallback val$callback) {
            this.val$conversationType = val$conversationType;
            this.val$targetId = val$targetId;
            this.val$channelId = val$channelId;
            this.val$keyword = val$keyword;
            this.val$limit = val$limit;
            this.val$offset = val$offset;
            this.val$startTime = val$startTime;
            this.val$endTime = val$endTime;
            this.val$session = val$session;
            this.val$callback = val$callback;
        }

        @Override // io.rong.imlib.thread.IAction
        public void action() {
            NativeObject.ConversationQueryParam[] singleConversationQueryParams = NativeClient.this.getSingleConversationQueryParams(this.val$conversationType, this.val$targetId, this.val$channelId);
            NativeObject.SearchMessageParam searchMessageParam = new NativeObject.SearchMessageParam();
            searchMessageParam.setKeyword(this.val$keyword);
            searchMessageParam.setLimit(this.val$limit);
            searchMessageParam.setOffset(this.val$offset);
            searchMessageParam.setStartTime(this.val$startTime);
            searchMessageParam.setEndTime(this.val$endTime);
            NativeObject nativeObject = NativeClient.this.nativeObj;
            final long j = this.val$session;
            final IProgressResultCallback iProgressResultCallback = this.val$callback;
            int iSearchMessage = nativeObject.SearchMessage(singleConversationQueryParams, searchMessageParam, new NativeObject.SearchMessageCallback() { // from class: io.rong.imlib.NativeClient$96$$ExternalSyntheticLambda0
                @Override // io.rong.imlib.NativeObject.SearchMessageCallback
                public final void OnSearchMessageComplete(int i, NativeObject.SearchMessageResult searchMessageResult) {
                    this.f$0.m417lambda$action$0$iorongimlibNativeClient$96(j, iProgressResultCallback, i, searchMessageResult);
                }
            });
            if (iSearchMessage != 0) {
                FwLog.debug(FwLog.LogTag.L_SEARCH_MSG_BY_TIME_R, FwLog.param("session", Long.valueOf(this.val$session)).add("error", Integer.valueOf(iSearchMessage)));
                NativeClient.this.handleProgressResultCallbackFailure(iSearchMessage, this.val$callback);
            }
        }

        /* renamed from: lambda$action$0$io-rong-imlib-NativeClient$96, reason: not valid java name */
        /* synthetic */ void m417lambda$action$0$iorongimlibNativeClient$96(long j, IProgressResultCallback iProgressResultCallback, int i, NativeObject.SearchMessageResult searchMessageResult) {
            List listConvertMsgFromNativeMessage = NativeClient.this.convertMsgFromNativeMessage(searchMessageResult.getMessages());
            FwLog.debug(FwLog.LogTag.L_SEARCH_MSG_BY_TIME_R, FwLog.param("session", Long.valueOf(j)).add(o.c, ChannelClientImpl.createLogMsgFromMessageList(listConvertMsgFromNativeMessage)));
            NativeClient.this.handleProgressResultCallbackComplete(listConvertMsgFromNativeMessage, iProgressResultCallback);
        }
    }

    List<Message> searchMessageByContent(String targetId, int conversationType, String channelId, String keyword, String[] objectNameList, int limit, long startTime) {
        NativeObject.ConversationQueryParam[] singleConversationQueryParams = getSingleConversationQueryParams(conversationType, targetId, channelId);
        NativeObject.SearchMessageParam searchMessageParam = new NativeObject.SearchMessageParam();
        searchMessageParam.setKeyword(keyword);
        searchMessageParam.setLimit(limit);
        searchMessageParam.setEndTime(Math.max(0L, startTime - 1));
        searchMessageParam.setObjectNames(objectNameList);
        NativeObject.SearchMessageResult searchMessageResultSearchMessageSync = this.nativeObj.SearchMessageSync(singleConversationQueryParams, searchMessageParam);
        if (searchMessageResultSearchMessageSync == null) {
            RLog.e(TAG, "searchMessageByContent result is null");
            return Collections.emptyList();
        }
        if (searchMessageResultSearchMessageSync.getMessages() == null) {
            return Collections.emptyList();
        }
        return convertMsgFromNativeMessage(searchMessageResultSearchMessageSync.getMessages());
    }

    void searchMessagesByUser(String targetId, Conversation.ConversationType conversationType, String channelId, String userId, int count, long timestamp, IProgressResultCallback callback) {
        long jCurrentTimeMillis = System.currentTimeMillis();
        FwLog.debug(FwLog.LogTag.L_SEARCH_USER_MSG_T, FwLog.param("session", Long.valueOf(jCurrentTimeMillis)).add("conversationType", conversationType).add("targetId", targetId).add("channelId", channelId).add("userId", userId).add(StatsDataManager.COUNT, Integer.valueOf(count)).add("timestamp", Long.valueOf(timestamp)));
        if (!this.nativeObj.isSoLoadFinished()) {
            RLog.e(TAG, "Not call init, or so file load failed.");
            FwLog.debug(FwLog.LogTag.L_SEARCH_USER_MSG_R, FwLog.param("session", Long.valueOf(jCurrentTimeMillis)).add("error", Integer.valueOf(IRongCoreEnum.CoreErrorCode.BIZ_ERROR_CLIENT_NOT_INIT.getValue())));
            handleProgressResultCallbackFailure(IRongCoreEnum.CoreErrorCode.BIZ_ERROR_CLIENT_NOT_INIT.getValue(), callback);
        } else {
            int iErrorCodeForTypeAndTargetId = errorCodeForTypeAndTargetId(conversationType, targetId);
            if (iErrorCodeForTypeAndTargetId != 0) {
                handleProgressResultCallbackFailure(iErrorCodeForTypeAndTargetId, callback);
            } else {
                WorkThreadPool.getInstance().execute(new AnonymousClass97(conversationType, targetId, channelId, count, timestamp, userId, jCurrentTimeMillis, callback));
            }
        }
    }

    /* renamed from: io.rong.imlib.NativeClient$97, reason: invalid class name */
    class AnonymousClass97 implements IAction {
        final /* synthetic */ IProgressResultCallback val$callback;
        final /* synthetic */ String val$channelId;
        final /* synthetic */ Conversation.ConversationType val$conversationType;
        final /* synthetic */ int val$count;
        final /* synthetic */ long val$session;
        final /* synthetic */ String val$targetId;
        final /* synthetic */ long val$timestamp;
        final /* synthetic */ String val$userId;

        AnonymousClass97(final Conversation.ConversationType val$conversationType, final String val$targetId, final String val$channelId, final int val$count, final long val$timestamp, final String val$userId, final long val$session, final IProgressResultCallback val$callback) {
            this.val$conversationType = val$conversationType;
            this.val$targetId = val$targetId;
            this.val$channelId = val$channelId;
            this.val$count = val$count;
            this.val$timestamp = val$timestamp;
            this.val$userId = val$userId;
            this.val$session = val$session;
            this.val$callback = val$callback;
        }

        @Override // io.rong.imlib.thread.IAction
        public void action() {
            NativeObject.ConversationQueryParam[] singleConversationQueryParams = NativeClient.this.getSingleConversationQueryParams(this.val$conversationType.getValue(), this.val$targetId, this.val$channelId);
            NativeObject.SearchMessageParam searchMessageParam = new NativeObject.SearchMessageParam();
            searchMessageParam.setLimit(this.val$count);
            searchMessageParam.setEndTime(Math.max(0L, this.val$timestamp - 1));
            searchMessageParam.setSenderIds(new String[]{this.val$userId});
            NativeObject nativeObject = NativeClient.this.nativeObj;
            final long j = this.val$session;
            final IProgressResultCallback iProgressResultCallback = this.val$callback;
            int iSearchMessage = nativeObject.SearchMessage(singleConversationQueryParams, searchMessageParam, new NativeObject.SearchMessageCallback() { // from class: io.rong.imlib.NativeClient$97$$ExternalSyntheticLambda0
                @Override // io.rong.imlib.NativeObject.SearchMessageCallback
                public final void OnSearchMessageComplete(int i, NativeObject.SearchMessageResult searchMessageResult) {
                    this.f$0.m418lambda$action$0$iorongimlibNativeClient$97(j, iProgressResultCallback, i, searchMessageResult);
                }
            });
            if (iSearchMessage != 0) {
                FwLog.debug(FwLog.LogTag.L_SEARCH_USER_MSG_R, FwLog.param("session", Long.valueOf(this.val$session)).add("error", Integer.valueOf(iSearchMessage)));
                NativeClient.this.handleProgressResultCallbackFailure(iSearchMessage, this.val$callback);
            }
        }

        /* renamed from: lambda$action$0$io-rong-imlib-NativeClient$97, reason: not valid java name */
        /* synthetic */ void m418lambda$action$0$iorongimlibNativeClient$97(long j, IProgressResultCallback iProgressResultCallback, int i, NativeObject.SearchMessageResult searchMessageResult) {
            List listConvertMsgFromNativeMessage = NativeClient.this.convertMsgFromNativeMessage(searchMessageResult.getMessages());
            FwLog.debug(FwLog.LogTag.L_SEARCH_USER_MSG_R, FwLog.param("session", Long.valueOf(j)).add(o.c, ChannelClientImpl.createLogMsgFromMessageList(listConvertMsgFromNativeMessage)));
            NativeClient.this.handleProgressResultCallbackComplete(listConvertMsgFromNativeMessage, iProgressResultCallback);
        }
    }

    protected void searchMessagesForChannels(String targetId, Conversation.ConversationType conversationType, String[] channelIds, String keyword, int limit, long sentTime, IProgressResultCallback callback) {
        if (!this.nativeObj.isSoLoadFinished()) {
            RLog.e(TAG, "Not call init, or so file load failed.");
            handleProgressResultCallbackFailure(IRongCoreEnum.CoreErrorCode.BIZ_ERROR_CLIENT_NOT_INIT.getValue(), callback);
        } else {
            WorkThreadPool.getInstance().execute(new AnonymousClass98(channelIds, conversationType, targetId, keyword, limit, sentTime, callback));
        }
    }

    /* renamed from: io.rong.imlib.NativeClient$98, reason: invalid class name */
    class AnonymousClass98 implements IAction {
        final /* synthetic */ IProgressResultCallback val$callback;
        final /* synthetic */ String[] val$channelIds;
        final /* synthetic */ Conversation.ConversationType val$conversationType;
        final /* synthetic */ String val$keyword;
        final /* synthetic */ int val$limit;
        final /* synthetic */ long val$sentTime;
        final /* synthetic */ String val$targetId;

        AnonymousClass98(final String[] val$channelIds, final Conversation.ConversationType val$conversationType, final String val$targetId, final String val$keyword, final int val$limit, final long val$sentTime, final IProgressResultCallback val$callback) {
            this.val$channelIds = val$channelIds;
            this.val$conversationType = val$conversationType;
            this.val$targetId = val$targetId;
            this.val$keyword = val$keyword;
            this.val$limit = val$limit;
            this.val$sentTime = val$sentTime;
            this.val$callback = val$callback;
        }

        @Override // io.rong.imlib.thread.IAction
        public void action() {
            NativeObject.ConversationQueryParam[] conversationQueryParamArr = new NativeObject.ConversationQueryParam[this.val$channelIds.length];
            for (int i = 0; i < this.val$channelIds.length; i++) {
                conversationQueryParamArr[i] = NativeClient.this.getSingleConversationQueryParam(this.val$conversationType.getValue(), this.val$targetId, this.val$channelIds[i]);
            }
            NativeObject.SearchMessageParam searchMessageParam = new NativeObject.SearchMessageParam();
            searchMessageParam.setKeyword(this.val$keyword);
            searchMessageParam.setLimit(this.val$limit);
            searchMessageParam.setEndTime(Math.max(0L, this.val$sentTime - 1));
            NativeObject nativeObject = NativeClient.this.nativeObj;
            final IProgressResultCallback iProgressResultCallback = this.val$callback;
            int iSearchMessage = nativeObject.SearchMessage(conversationQueryParamArr, searchMessageParam, new NativeObject.SearchMessageCallback() { // from class: io.rong.imlib.NativeClient$98$$ExternalSyntheticLambda0
                @Override // io.rong.imlib.NativeObject.SearchMessageCallback
                public final void OnSearchMessageComplete(int i2, NativeObject.SearchMessageResult searchMessageResult) {
                    this.f$0.m419lambda$action$0$iorongimlibNativeClient$98(iProgressResultCallback, i2, searchMessageResult);
                }
            });
            if (iSearchMessage != 0) {
                NativeClient.this.handleProgressResultCallbackFailure(iSearchMessage, this.val$callback);
            }
        }

        /* renamed from: lambda$action$0$io-rong-imlib-NativeClient$98, reason: not valid java name */
        /* synthetic */ void m419lambda$action$0$iorongimlibNativeClient$98(IProgressResultCallback iProgressResultCallback, int i, NativeObject.SearchMessageResult searchMessageResult) {
            NativeClient.this.handleProgressResultCallbackComplete(NativeClient.this.convertMsgFromNativeMessage(searchMessageResult.getMessages()), iProgressResultCallback);
        }
    }

    protected void searchMessagesByUserForChannel(String targetId, Conversation.ConversationType conversationType, String[] channelIds, String userId, int limit, long sentTime, IProgressResultCallback callback) {
        if (!this.nativeObj.isSoLoadFinished()) {
            RLog.e(TAG, "Not call init, or so file load failed.");
            handleProgressResultCallbackFailure(IRongCoreEnum.CoreErrorCode.BIZ_ERROR_CLIENT_NOT_INIT.getValue(), callback);
        } else {
            LibParamsVerify.defaultChannelID(conversationType, channelIds);
            WorkThreadPool.getInstance().execute(new AnonymousClass99(channelIds, conversationType, targetId, limit, sentTime, userId, callback));
        }
    }

    /* renamed from: io.rong.imlib.NativeClient$99, reason: invalid class name */
    class AnonymousClass99 implements IAction {
        final /* synthetic */ IProgressResultCallback val$callback;
        final /* synthetic */ String[] val$channelIds;
        final /* synthetic */ Conversation.ConversationType val$conversationType;
        final /* synthetic */ int val$limit;
        final /* synthetic */ long val$sentTime;
        final /* synthetic */ String val$targetId;
        final /* synthetic */ String val$userId;

        AnonymousClass99(final String[] val$channelIds, final Conversation.ConversationType val$conversationType, final String val$targetId, final int val$limit, final long val$sentTime, final String val$userId, final IProgressResultCallback val$callback) {
            this.val$channelIds = val$channelIds;
            this.val$conversationType = val$conversationType;
            this.val$targetId = val$targetId;
            this.val$limit = val$limit;
            this.val$sentTime = val$sentTime;
            this.val$userId = val$userId;
            this.val$callback = val$callback;
        }

        @Override // io.rong.imlib.thread.IAction
        public void action() {
            NativeObject.ConversationQueryParam[] conversationQueryParamArr = new NativeObject.ConversationQueryParam[this.val$channelIds.length];
            for (int i = 0; i < this.val$channelIds.length; i++) {
                conversationQueryParamArr[i] = NativeClient.this.getSingleConversationQueryParam(this.val$conversationType.getValue(), this.val$targetId, this.val$channelIds[i]);
            }
            NativeObject.SearchMessageParam searchMessageParam = new NativeObject.SearchMessageParam();
            searchMessageParam.setLimit(this.val$limit);
            searchMessageParam.setEndTime(Math.max(0L, this.val$sentTime - 1));
            searchMessageParam.setSenderIds(new String[]{this.val$userId});
            NativeObject nativeObject = NativeClient.this.nativeObj;
            final IProgressResultCallback iProgressResultCallback = this.val$callback;
            int iSearchMessage = nativeObject.SearchMessage(conversationQueryParamArr, searchMessageParam, new NativeObject.SearchMessageCallback() { // from class: io.rong.imlib.NativeClient$99$$ExternalSyntheticLambda0
                @Override // io.rong.imlib.NativeObject.SearchMessageCallback
                public final void OnSearchMessageComplete(int i2, NativeObject.SearchMessageResult searchMessageResult) {
                    this.f$0.m420lambda$action$0$iorongimlibNativeClient$99(iProgressResultCallback, i2, searchMessageResult);
                }
            });
            if (iSearchMessage != 0) {
                NativeClient.this.handleProgressResultCallbackFailure(iSearchMessage, this.val$callback);
            }
        }

        /* renamed from: lambda$action$0$io-rong-imlib-NativeClient$99, reason: not valid java name */
        /* synthetic */ void m420lambda$action$0$iorongimlibNativeClient$99(IProgressResultCallback iProgressResultCallback, int i, NativeObject.SearchMessageResult searchMessageResult) {
            NativeClient.this.handleProgressResultCallbackComplete(NativeClient.this.convertMsgFromNativeMessage(searchMessageResult.getMessages()), iProgressResultCallback);
        }
    }

    protected void searchMessagesByUserForAllChannels(String targetId, Conversation.ConversationType conversationType, String userId, int limit, long sentTime, IProgressResultCallback callback) {
        if (!this.nativeObj.isSoLoadFinished()) {
            RLog.e(TAG, "Not call init, or so file load failed.");
            handleProgressResultCallbackFailure(IRongCoreEnum.CoreErrorCode.BIZ_ERROR_CLIENT_NOT_INIT.getValue(), callback);
        } else {
            WorkThreadPool.getInstance().execute(new AnonymousClass100(conversationType, targetId, limit, sentTime, userId, callback));
        }
    }

    /* renamed from: io.rong.imlib.NativeClient$100, reason: invalid class name */
    class AnonymousClass100 implements IAction {
        final /* synthetic */ IProgressResultCallback val$callback;
        final /* synthetic */ Conversation.ConversationType val$conversationType;
        final /* synthetic */ int val$limit;
        final /* synthetic */ long val$sentTime;
        final /* synthetic */ String val$targetId;
        final /* synthetic */ String val$userId;

        AnonymousClass100(final Conversation.ConversationType val$conversationType, final String val$targetId, final int val$limit, final long val$sentTime, final String val$userId, final IProgressResultCallback val$callback) {
            this.val$conversationType = val$conversationType;
            this.val$targetId = val$targetId;
            this.val$limit = val$limit;
            this.val$sentTime = val$sentTime;
            this.val$userId = val$userId;
            this.val$callback = val$callback;
        }

        @Override // io.rong.imlib.thread.IAction
        public void action() {
            NativeObject.ConversationQueryParam[] singleConversationQueryParams = NativeClient.this.getSingleConversationQueryParams(this.val$conversationType.getValue(), this.val$targetId, "");
            NativeObject.SearchMessageParam searchMessageParam = new NativeObject.SearchMessageParam();
            searchMessageParam.setLimit(this.val$limit);
            searchMessageParam.setEndTime(Math.max(0L, this.val$sentTime - 1));
            searchMessageParam.setSenderIds(new String[]{this.val$userId});
            singleConversationQueryParams[0].setChannelIdValid(false);
            NativeObject nativeObject = NativeClient.this.nativeObj;
            final IProgressResultCallback iProgressResultCallback = this.val$callback;
            int iSearchMessage = nativeObject.SearchMessage(singleConversationQueryParams, searchMessageParam, new NativeObject.SearchMessageCallback() { // from class: io.rong.imlib.NativeClient$100$$ExternalSyntheticLambda0
                @Override // io.rong.imlib.NativeObject.SearchMessageCallback
                public final void OnSearchMessageComplete(int i, NativeObject.SearchMessageResult searchMessageResult) {
                    this.f$0.m383lambda$action$0$iorongimlibNativeClient$100(iProgressResultCallback, i, searchMessageResult);
                }
            });
            if (iSearchMessage != 0) {
                NativeClient.this.handleProgressResultCallbackFailure(iSearchMessage, this.val$callback);
            }
        }

        /* renamed from: lambda$action$0$io-rong-imlib-NativeClient$100, reason: not valid java name */
        /* synthetic */ void m383lambda$action$0$iorongimlibNativeClient$100(IProgressResultCallback iProgressResultCallback, int i, NativeObject.SearchMessageResult searchMessageResult) {
            NativeClient.this.handleProgressResultCallbackComplete(NativeClient.this.convertMsgFromNativeMessage(searchMessageResult.getMessages()), iProgressResultCallback);
        }
    }

    /* JADX INFO: Access modifiers changed from: private */
    public List<Message> convertMsgFromNativeMessage(NativeObject.Message[] messages) {
        if (messages == null || messages.length == 0) {
            return Collections.emptyList();
        }
        ArrayList arrayList = new ArrayList();
        for (NativeObject.Message message : messages) {
            if (message != null) {
                arrayList.add(convertMessage(message));
            }
        }
        return arrayList;
    }

    void searchConversations(final String keyword, final int[] conversationTypes, final String[] objName, final String channelId, final IProgressResultCallback callback) {
        if (!this.nativeObj.isSoLoadFinished()) {
            RLog.e(TAG, "Not call init, or so file load failed.");
            handleProgressResultCallbackFailure(IRongCoreEnum.CoreErrorCode.BIZ_ERROR_CLIENT_NOT_INIT.getValue(), callback);
        } else {
            WorkThreadPool.getInstance().execute(new IAction() { // from class: io.rong.imlib.NativeClient.101
                @Override // io.rong.imlib.thread.IAction
                public void action() {
                    NativeObject.ConversationQueryParam[] conversationQueryParamArr = new NativeObject.ConversationQueryParam[conversationTypes.length];
                    for (int i = 0; i < conversationTypes.length; i++) {
                        NativeObject.ConversationQueryParam conversationQueryParam = new NativeObject.ConversationQueryParam();
                        conversationQueryParam.setConversationType(conversationTypes[i]);
                        conversationQueryParam.setChannelId(LibParamsVerify.defaultChannelID(conversationTypes[i], channelId));
                        conversationQueryParam.setChannelIdValid(!r4.isEmpty());
                        conversationQueryParamArr[i] = conversationQueryParam;
                    }
                    NativeObject.Conversation[] conversationArrSearchConversationByContent = NativeClient.this.nativeObj.SearchConversationByContent(conversationQueryParamArr, keyword, objName);
                    ArrayList arrayList = new ArrayList();
                    if (conversationArrSearchConversationByContent != null) {
                        for (NativeObject.Conversation conversation : conversationArrSearchConversationByContent) {
                            Conversation conversationRenderConversationFromNative = NativeClient.this.renderConversationFromNative(conversation);
                            SearchConversationResult searchConversationResult = new SearchConversationResult();
                            searchConversationResult.setConversation(conversationRenderConversationFromNative);
                            searchConversationResult.setMatchCount(conversation.getMatchCount());
                            arrayList.add(searchConversationResult);
                        }
                    }
                    NativeClient.this.handleProgressResultCallbackComplete(arrayList, callback);
                }
            });
        }
    }

    void searchMessageWithParams(SearchMessageParams params, IProgressExResultCallback callback) {
        System.currentTimeMillis();
        if (!this.nativeObj.isSoLoadFinished()) {
            RLog.e(TAG, "Not call init, or so file load failed.");
            handleProgressExResultCallbackFailure(IRongCoreEnum.CoreErrorCode.BIZ_ERROR_CLIENT_NOT_INIT.getValue(), callback);
            return;
        }
        if (params.getConversationFilter() != null) {
            List<Conversation.ConversationType> conversationTypes = params.getConversationFilter().getConversationTypes();
            if (conversationTypes != null && !conversationTypes.isEmpty()) {
                params.getConversationFilter().setConversationTypes(CollectionUtils.getAndDeduplicate(conversationTypes));
            }
            List<String> targetIds = params.getConversationFilter().getTargetIds();
            if (targetIds != null && !targetIds.isEmpty()) {
                params.getConversationFilter().setTargetIds(CollectionUtils.getAndDeduplicate(targetIds));
            }
            List<String> channelIds = params.getConversationFilter().getChannelIds();
            if (channelIds != null && !channelIds.isEmpty()) {
                params.getConversationFilter().setChannelIds(CollectionUtils.getAndDeduplicate(channelIds));
            }
        }
        if (params.getMessageFilter() != null) {
            List<String> senderIds = params.getMessageFilter().getSenderIds();
            if (senderIds != null && !senderIds.isEmpty()) {
                params.getMessageFilter().setSenderIds(CollectionUtils.getAndDeduplicate(senderIds));
            }
            List<String> objectNames = params.getMessageFilter().getObjectNames();
            if (objectNames != null && !objectNames.isEmpty()) {
                params.getMessageFilter().setObjectNames(CollectionUtils.getAndDeduplicate(objectNames));
            }
        }
        WorkThreadPool.getInstance().execute(new AnonymousClass102(params, callback));
    }

    /* renamed from: io.rong.imlib.NativeClient$102, reason: invalid class name */
    class AnonymousClass102 implements IAction {
        final /* synthetic */ IProgressExResultCallback val$callback;
        final /* synthetic */ SearchMessageParams val$params;

        AnonymousClass102(final SearchMessageParams val$params, final IProgressExResultCallback val$callback) {
            this.val$params = val$params;
            this.val$callback = val$callback;
        }

        @Override // io.rong.imlib.thread.IAction
        public void action() {
            List<String> listEmptyList;
            List<String> listEmptyList2;
            List<NativeObject.ConversationQueryParam> conversationQueryParams = getConversationQueryParams();
            long startTime = this.val$params.getTimeRange() != null ? this.val$params.getTimeRange().getStartTime() : 0L;
            long endTime = this.val$params.getTimeRange() != null ? this.val$params.getTimeRange().getEndTime() : 0L;
            if (this.val$params.getMessageFilter() != null && this.val$params.getMessageFilter().getSenderIds() != null) {
                listEmptyList = this.val$params.getMessageFilter().getSenderIds();
            } else {
                listEmptyList = Collections.emptyList();
            }
            if (this.val$params.getMessageFilter() != null && this.val$params.getMessageFilter().getObjectNames() != null) {
                listEmptyList2 = this.val$params.getMessageFilter().getObjectNames();
            } else {
                listEmptyList2 = Collections.emptyList();
            }
            NativeObject.SearchMessageParam searchMessageParam = new NativeObject.SearchMessageParam();
            searchMessageParam.setKeyword(this.val$params.getKeyword());
            searchMessageParam.setStartTime(startTime);
            searchMessageParam.setEndTime(endTime);
            searchMessageParam.setLimit(this.val$params.getLimit());
            searchMessageParam.setOffset(this.val$params.getOffset());
            searchMessageParam.setDesc(this.val$params.getOrder() == SearchMessageParams.Order.DESC);
            searchMessageParam.setSenderIds((String[]) listEmptyList.toArray(new String[0]));
            searchMessageParam.setObjectNames((String[]) listEmptyList2.toArray(new String[0]));
            searchMessageParam.setNeedMatchCount(true);
            NativeObject nativeObject = NativeClient.this.nativeObj;
            NativeObject.ConversationQueryParam[] conversationQueryParamArr = (NativeObject.ConversationQueryParam[]) conversationQueryParams.toArray(new NativeObject.ConversationQueryParam[0]);
            final IProgressExResultCallback iProgressExResultCallback = this.val$callback;
            int iSearchMessage = nativeObject.SearchMessage(conversationQueryParamArr, searchMessageParam, new NativeObject.SearchMessageCallback() { // from class: io.rong.imlib.NativeClient$102$$ExternalSyntheticLambda0
                @Override // io.rong.imlib.NativeObject.SearchMessageCallback
                public final void OnSearchMessageComplete(int i, NativeObject.SearchMessageResult searchMessageResult) {
                    this.f$0.m384lambda$action$0$iorongimlibNativeClient$102(iProgressExResultCallback, i, searchMessageResult);
                }
            });
            if (iSearchMessage != 0) {
                NativeClient.this.handleProgressExResultCallbackFailure(iSearchMessage, this.val$callback);
            }
        }

        /* renamed from: lambda$action$0$io-rong-imlib-NativeClient$102, reason: not valid java name */
        /* synthetic */ void m384lambda$action$0$iorongimlibNativeClient$102(IProgressExResultCallback iProgressExResultCallback, int i, NativeObject.SearchMessageResult searchMessageResult) {
            NativeClient.this.handleProgressExResultCallbackComplete(NativeClient.this.convertMsgFromNativeMessage(searchMessageResult.getMessages()), searchMessageResult.getConditionsMatched(), iProgressExResultCallback);
        }

        private List<NativeObject.ConversationQueryParam> getConversationQueryParams() {
            List<Conversation.ConversationType> listEmptyList;
            List<String> listSingletonList;
            List<String> listSingletonList2;
            ArrayList arrayList = new ArrayList();
            ConversationFilter conversationFilter = this.val$params.getConversationFilter();
            if (conversationFilter == null) {
                return arrayList;
            }
            if (conversationFilter.getConversationTypes() != null) {
                listEmptyList = conversationFilter.getConversationTypes();
            } else {
                listEmptyList = Collections.emptyList();
            }
            if (conversationFilter.getTargetIds() != null && !conversationFilter.getTargetIds().isEmpty()) {
                listSingletonList = conversationFilter.getTargetIds();
            } else {
                listSingletonList = Collections.singletonList("");
            }
            if (conversationFilter.getChannelIds() != null && !conversationFilter.getChannelIds().isEmpty()) {
                listSingletonList2 = conversationFilter.getChannelIds();
            } else {
                listSingletonList2 = Collections.singletonList("");
            }
            if (!listEmptyList.isEmpty()) {
                for (Conversation.ConversationType conversationType : listEmptyList) {
                    for (String str : listSingletonList) {
                        for (String str2 : listSingletonList2) {
                            NativeObject.ConversationQueryParam conversationQueryParam = new NativeObject.ConversationQueryParam();
                            conversationQueryParam.setConversationType(conversationType.getValue());
                            conversationQueryParam.setTargetId(str);
                            conversationQueryParam.setChannelId(LibParamsVerify.defaultChannelID(conversationType, str2));
                            conversationQueryParam.setChannelIdValid(!r8.isEmpty());
                            arrayList.add(conversationQueryParam);
                        }
                    }
                }
            } else {
                for (String str3 : listSingletonList) {
                    for (String str4 : listSingletonList2) {
                        NativeObject.ConversationQueryParam conversationQueryParam2 = new NativeObject.ConversationQueryParam();
                        conversationQueryParam2.setTargetId(str3);
                        conversationQueryParam2.setChannelId(str4);
                        arrayList.add(conversationQueryParam2);
                    }
                }
            }
            return arrayList;
        }
    }

    void getMatchedMessages(final String targetId, final Conversation.ConversationType conversationType, String channelId, final long timestamp, final int before, final int after, final IProgressResultCallback callback) {
        if (!this.nativeObj.isSoLoadFinished()) {
            RLog.e(TAG, "Not call init, or so file load failed.");
            handleProgressResultCallbackFailure(IRongCoreEnum.CoreErrorCode.BIZ_ERROR_CLIENT_NOT_INIT.getValue(), callback);
            return;
        }
        int iErrorCodeForTypeAndTargetId = errorCodeForTypeAndTargetId(conversationType, targetId);
        if (iErrorCodeForTypeAndTargetId != 0) {
            handleProgressResultCallbackFailure(iErrorCodeForTypeAndTargetId, callback);
        } else {
            final String strDefaultChannelID = LibParamsVerify.defaultChannelID(conversationType, channelId);
            WorkThreadPool.getInstance().execute(new IAction() { // from class: io.rong.imlib.NativeClient.103
                @Override // io.rong.imlib.thread.IAction
                public void action() {
                    NativeClient.this.handleProgressResultCallbackComplete(NativeClient.this.convertMsgFromNativeMessage(NativeClient.this.nativeObj.GetMatchedMessages(targetId, conversationType.getValue(), timestamp, before, after, strDefaultChannelID)), callback);
                }
            });
        }
    }

    void getVendorToken(final IResultCallback<String> resultCallback) {
        if (!this.nativeObj.isSoLoadFinished()) {
            RLog.e(TAG, "Not call init, or so file load failed.");
            if (resultCallback != null) {
                resultCallback.onError(IRongCoreEnum.CoreErrorCode.BIZ_ERROR_CLIENT_NOT_INIT.getValue());
                return;
            }
            return;
        }
        WorkThreadPool.getInstance().execute(new IAction() { // from class: io.rong.imlib.NativeClient.104
            @Override // io.rong.imlib.thread.IAction
            public void action() {
                NativeClient.this.nativeObj.GetVendorToken("", new NativeObject.TokenListener() { // from class: io.rong.imlib.NativeClient.104.1
                    @Override // io.rong.imlib.NativeObject.TokenListener
                    public void OnError(int errorCode, String token) {
                        if (resultCallback != null) {
                            if (errorCode == 0) {
                                resultCallback.onSuccess(token);
                            } else {
                                resultCallback.onError(errorCode);
                            }
                        }
                    }
                });
            }
        });
    }

    public void getOfflineMessageDuration(final IStringCallback callback) {
        if (!this.nativeObj.isSoLoadFinished()) {
            RLog.e(TAG, "Not call init, or so file load failed.");
            handleStringCallbackFailure(IRongCoreEnum.CoreErrorCode.BIZ_ERROR_CLIENT_NOT_INIT.getValue(), callback);
        } else {
            WorkThreadPool.getInstance().execute(new IAction() { // from class: io.rong.imlib.NativeClient.105
                @Override // io.rong.imlib.thread.IAction
                public void action() {
                    NativeClient.this.handleStringCallbackComplete(NativeClient.this.nativeObj.GetOfflineMessageDuration(), callback);
                }
            });
        }
    }

    public void setOfflineMessageDuration(final String duration, final IResultCallback<Long> callback) {
        if (!this.nativeObj.isSoLoadFinished()) {
            RLog.e(TAG, "Not call init, or so file load failed.");
            if (callback != null) {
                callback.onError(IRongCoreEnum.CoreErrorCode.BIZ_ERROR_CLIENT_NOT_INIT.getValue());
                return;
            }
            return;
        }
        ProtocolSingleThreadPool.getInstance().execute(new IAction() { // from class: io.rong.imlib.NativeClient.106
            @Override // io.rong.imlib.thread.IAction
            public void action() {
                NativeClient.this.nativeObj.SetOfflineMessageDuration(duration, new NativeObject.SetOfflineMessageDurationListener() { // from class: io.rong.imlib.NativeClient.106.1
                    @Override // io.rong.imlib.NativeObject.SetOfflineMessageDurationListener
                    public void onSuccess(long version) {
                        if (callback != null) {
                            callback.onSuccess(Long.valueOf(version));
                        }
                    }

                    @Override // io.rong.imlib.NativeObject.SetOfflineMessageDurationListener
                    public void onError(int code) {
                        if (callback != null) {
                            callback.onError(code);
                        }
                    }
                });
            }
        });
    }

    public void switchAppKey(String appKey, String deviceId) {
        if (!this.nativeObj.isSoLoadFinished()) {
            RLog.e(TAG, "Not call init, or so file load failed.");
            return;
        }
        ConnectionService.getInstance().m303lambda$disconnectOnHandler$0$iorongimlibConnectionService(false, true, null);
        this.appKey = appKey;
        this.deviceId = deviceId;
        NavigationCacheHelper.clearCache(mContext);
        this.nativeObj.InitClient(appKey, mContext.getPackageName(), deviceId, this.dbPath, RongCoreClient.getVersion(), SessionUtils.getSessionId());
        ConnectionService.getInstance().initService(mContext, this.nativeObj, appKey);
        RtLogUploadManager.getInstance().reset();
        RtsLogUploadManager.getInstance().reset();
        RtLogUploadManager.getInstance().init(mContext, RongCoreClient.getVersion(), deviceId, appKey);
        RtsLogUploadManager.getInstance().reset();
        RtsLogUploadManager.getInstance().init(mContext, RongCoreClient.getVersion(), deviceId, appKey);
        this.mFileServer = null;
    }

    public void getTheFirstUnreadMessage(final int conversationType, final String targetId, String channelId, final io.rong.imlib.IResultCallback callback) {
        final long jCurrentTimeMillis = System.currentTimeMillis();
        FwLog.debug(FwLog.LogTag.L_GET_FIRST_UNREAD_MSG_T, FwLog.param("session", Long.valueOf(jCurrentTimeMillis)).add("conversationType", Integer.valueOf(conversationType)).add("targetId", targetId).add("channelId", channelId));
        if (!this.nativeObj.isSoLoadFinished()) {
            RLog.e(TAG, "Not call init, or so file load failed.");
            FwLog.debug(FwLog.LogTag.L_GET_FIRST_UNREAD_MSG_R, FwLog.param("session", Long.valueOf(jCurrentTimeMillis)).add("error", Integer.valueOf(IRongCoreEnum.CoreErrorCode.BIZ_ERROR_CLIENT_NOT_INIT.getValue())));
            handleResultCallbackFailure(IRongCoreEnum.CoreErrorCode.BIZ_ERROR_CLIENT_NOT_INIT.getValue(), callback);
        } else {
            final String strDefaultChannelID = LibParamsVerify.defaultChannelID(conversationType, channelId);
            WorkThreadPool.getInstance().execute(new IAction() { // from class: io.rong.imlib.NativeClient.107
                @Override // io.rong.imlib.thread.IAction
                public void action() {
                    NativeObject.Message messageGetTheFirstUnreadMessage = NativeClient.this.nativeObj.GetTheFirstUnreadMessage(conversationType, targetId, strDefaultChannelID);
                    FwLog.debug(FwLog.LogTag.L_GET_FIRST_UNREAD_MSG_R, FwLog.param("session", Long.valueOf(jCurrentTimeMillis)).add(o.c, Boolean.valueOf(messageGetTheFirstUnreadMessage != null)));
                    if (messageGetTheFirstUnreadMessage == null) {
                        NativeClient.this.handleResultCallbackComplete(null, callback);
                    } else {
                        NativeClient.this.handleResultCallbackComplete(NativeClient.convertMessage(messageGetTheFirstUnreadMessage), callback);
                    }
                }
            });
        }
    }

    void setMessageReadTime(final long messageId, final long timestamp, final IBooleanCallback callback) {
        if (!this.nativeObj.isSoLoadFinished()) {
            RLog.e(TAG, "Not call init, or so file load failed.");
            handleBooleanCallbackFailure(IRongCoreEnum.CoreErrorCode.BIZ_ERROR_CLIENT_NOT_INIT.getValue(), callback);
        } else {
            ProtocolSingleThreadPool.getInstance().execute(new IAction() { // from class: io.rong.imlib.NativeClient.108
                @Override // io.rong.imlib.thread.IAction
                public void action() {
                    NativeClient.this.handleBooleanCallbackComplete(NativeClient.this.nativeObj.SetReadTime(messageId, timestamp), callback);
                }
            });
        }
    }

    public void setReconnectKickEnable(boolean enable) {
        ConnectionService.getInstance().setReconnectKickEnable(enable);
    }

    public void SetPushNotificationListener(PushNotificationListener listener) {
        if (!this.nativeObj.isSoLoadFinished()) {
            RLog.e(TAG, "Not call init, or so file load failed.");
            return;
        }
        this.mPushNotificationListener = listener;
        if (this.mUserSettingsListener == null) {
            this.nativeObj.SetPushNotificationListener(this.mNativePushNotificationListener);
        }
    }

    public void setUserSettingsListener(IUserSettingsListener listener) {
        if (!this.nativeObj.isSoLoadFinished()) {
            RLog.e(TAG, "Not call init, or so file load failed.");
            return;
        }
        this.mUserSettingsListener = listener;
        if (this.mPushNotificationListener == null) {
            this.nativeObj.SetPushNotificationListener(this.mNativePushNotificationListener);
        }
    }

    public void setConversationStatusListener(NativeObject.ConversationStatusListener listener) {
        if (!this.nativeObj.isSoLoadFinished()) {
            RLog.e(TAG, "Not call init, or so file load failed.");
        } else {
            this.mConversationStatusListener = listener;
            this.nativeObj.SetConversationStatusListener(this.mNativeConversationStatusListener);
        }
    }

    public void setConversationListener(NativeObject.RTConversationListener listener) {
        if (!this.nativeObj.isSoLoadFinished()) {
            RLog.e(TAG, "Not call init, or so file load failed.");
        } else {
            this.mRTConversationListener = listener;
            this.nativeObj.SetRTConversationListener(this.mNativeRTCConversationListener);
        }
    }

    public void setUltraGroupEventListener(NativeObject.ReceiveUltraGroupEventListener listener) {
        if (!this.nativeObj.isSoLoadFinished()) {
            RLog.e(TAG, "Not call init, or so file load failed.");
        } else {
            if (listener == null) {
                return;
            }
            this.mReceiveUltraGroupEventListener = listener;
            this.nativeObj.SetUltraGroupEventListener(this.mNativeReceiveUltraGroupEventListener);
        }
    }

    public String getCurrentAppKey() {
        return this.appKey;
    }

    public String getCurrentUserId() {
        if (TextUtils.isEmpty(this.curUserId)) {
            String userId = NavigationClient.getInstance().getUserId(mContext);
            this.curUserId = userId;
            return userId;
        }
        return this.curUserId;
    }

    void setCurrentUserId(String userId) {
        this.curUserId = userId;
    }

    public String getRTCProfile() {
        if (!this.nativeObj.isSoLoadFinished()) {
            RLog.e(TAG, "Not call init, or so file load failed.");
            return null;
        }
        return this.nativeObj.GetRTCProfile();
    }

    public List<ServerAddressData> getUploadLogConfigAddressDataList() {
        return NavigationClient.getInstance().getUploadLogConfigAddressDataList(mContext);
    }

    public List<ServerAddressData> getLogAddressDataFromNaviCache() {
        String string = SharedPreferencesUtils.getString(SharedPreferencesUtils.get(mContext, RongLibConst.SP_STATISTICS, 0), RongLibConst.LOG_CACHE_HOST, "");
        ArrayList arrayList = new ArrayList();
        if (!string.isEmpty()) {
            ServerAddressData serverAddressDataEmptyData = ServerAddressData.emptyData();
            serverAddressDataEmptyData.addr = string;
            arrayList.add(serverAddressDataEmptyData);
        }
        return arrayList;
    }

    public List<ServerAddressData> getStatsAddressDataList() {
        return NavigationClient.getInstance().getStatsAddressDataList(mContext);
    }

    public void updateVoIPCallInfo(String rtcProfile) {
        NavigationCacheHelper.updateVoIPCallInfo(mContext, rtcProfile);
        NavigationClient.getInstance().onNaviUpdate("voipCallInfo");
    }

    SlowTaskConfig getSlowTaskConfig() {
        return NavigationClient.getInstance().getSlowTaskConfig(mContext);
    }

    public void sdkBackgroundChanged(boolean isInBackground) {
        if (!this.nativeObj.isSoLoadFinished()) {
            RLog.e(TAG, "Not call init, or so file load failed.");
        } else {
            this.nativeObj.sdkBackgroundChanged(isInBackground);
        }
    }

    public void updateMessageExpansion(final Map<String, String> expansion, final String messageUId, final OperationCallback callback) {
        if (!this.nativeObj.isSoLoadFinished()) {
            RLog.e(TAG, "Not call init, or so file load failed.");
            if (callback != null) {
                callback.onError(IRongCoreEnum.CoreErrorCode.BIZ_ERROR_CLIENT_NOT_INIT.getValue());
                return;
            }
            return;
        }
        int iErrorCodeForMessageUid = errorCodeForMessageUid(messageUId);
        if (iErrorCodeForMessageUid != 0) {
            if (callback != null) {
                callback.onError(iErrorCodeForMessageUid);
                return;
            }
            return;
        }
        final NativeObject.Message messageGetMessageByUId = this.nativeObj.GetMessageByUId(messageUId);
        final Message messageByUid = getMessageByUid(messageUId);
        if (updateMessageExpansionInvalid(expansion, callback, messageGetMessageByUId, messageByUid)) {
            return;
        }
        if (messageByUid != null && (messageByUid.getContent() instanceof StreamMessage) && expansion.containsKey("RC_Ext_StreamMsgSummary") && callback != null) {
            callback.onError(IRongCoreEnum.CoreErrorCode.STREAM_MESSAGE_EXPANSION_KEY_ERROR.getValue());
        } else {
            sendMessageOption(Message.obtain(messageByUid.getTargetId(), messageByUid.getConversationType(), messageByUid.getChannelId(), MessageExpansionMessage.obtain(messageUId, expansion)), null, null, null, null, new ISendMessageCallback<Message>() { // from class: io.rong.imlib.NativeClient.109
                @Override // io.rong.imlib.NativeClient.ISendMessageCallback
                public void onAttached(Message message) {
                }

                @Override // io.rong.imlib.NativeClient.ISendMessageCallback
                public void onSuccess(Message message) {
                    NativeObject.Message message2 = messageGetMessageByUId;
                    boolean messageExpansion = NativeClient.this.setMessageExpansion(messageByUid.getTargetId(), messageByUid.getConversationType().getValue(), messageByUid.getChannelId(), messageUId, NativeClient.this.getMessageExpansion(message, expansion, message2 != null ? message2.getExtMsg() : ""));
                    OperationCallback operationCallback = callback;
                    if (operationCallback != null) {
                        if (messageExpansion) {
                            operationCallback.onSuccess();
                        } else {
                            operationCallback.onError(IRongCoreEnum.CoreErrorCode.RC_MESSAGE_EXPAND_FAIL.getValue());
                        }
                    }
                }

                @Override // io.rong.imlib.NativeClient.ISendMessageCallback
                public void onError(Message message, int code) {
                    RLog.i(NativeClient.TAG, "updateMessageExpansion onError = " + code);
                    OperationCallback operationCallback = callback;
                    if (operationCallback != null) {
                        operationCallback.onError(code);
                    }
                }
            });
        }
    }

    private boolean updateMessageExpansionInvalid(Map<String, String> expansion, OperationCallback callback, NativeObject.Message nativeMsg, Message originMsg) {
        if (originMsg == null || !originMsg.isCanIncludeExpansion()) {
            if (callback != null) {
                callback.onError(IRongCoreEnum.CoreErrorCode.RC_MESSAGE_CANT_EXPAND.getValue());
            }
            return true;
        }
        if (!Conversation.ConversationType.PRIVATE.equals(originMsg.getConversationType()) && !Conversation.ConversationType.GROUP.equals(originMsg.getConversationType())) {
            if (callback != null) {
                RLog.e(TAG, "only private or group support expansion");
                callback.onError(IRongCoreEnum.CoreErrorCode.RC_MESSAGE_EXPAND_CONVERSATION_TYPE_NOT_MATCH.getValue());
            }
            return true;
        }
        if (!judgeExpansionExceedLimit(expansion, nativeMsg)) {
            return false;
        }
        if (callback != null) {
            callback.onError(IRongCoreEnum.CoreErrorCode.RC_MSG_EXPANSION_SIZE_LIMIT_EXCEED.getValue());
        }
        return true;
    }

    public Message getMessageByUid(String uid) {
        long jCurrentTimeMillis = System.currentTimeMillis();
        FwLog.debug(FwLog.LogTag.L_GET_UID_MSG_T, FwLog.param("session", Long.valueOf(jCurrentTimeMillis)).add(ToygerFaceService.KEY_TOYGER_UID, uid));
        if (!this.nativeObj.isSoLoadFinished()) {
            RLog.e(TAG, "Not call init, or so file load failed.");
            FwLog.debug(FwLog.LogTag.L_GET_UID_MSG_R, FwLog.param("session", Long.valueOf(jCurrentTimeMillis)).add("error", Integer.valueOf(IRongCoreEnum.CoreErrorCode.BIZ_ERROR_CLIENT_NOT_INIT.getValue())));
            return null;
        }
        NativeObject.Message messageGetMessageByUId = this.nativeObj.GetMessageByUId(uid);
        FwLog.debug(FwLog.LogTag.L_GET_UID_MSG_R, FwLog.param("session", Long.valueOf(jCurrentTimeMillis)).add(o.c, Boolean.valueOf(messageGetMessageByUId != null)));
        if (messageGetMessageByUId == null) {
            return null;
        }
        return convertMessage(messageGetMessageByUId);
    }

    public NativeObject.Message[] getMessageByUIds(String[] uidArray) {
        if (this.nativeObj.isSoLoadFinished()) {
            return (uidArray == null || uidArray.length == 0) ? new NativeObject.Message[0] : this.nativeObj.GetMessageByUIds(uidArray);
        }
        RLog.e(TAG, "Not call init, or so file load failed.");
        return new NativeObject.Message[0];
    }

    private boolean judgeExpansionExceedLimit(Map<String, String> expansion, NativeObject.Message nativeMsg) {
        Set<String> setKeySet = JSONUtils.jsonToExpansionEx(nativeMsg != null ? nativeMsg.getExtMsg() : "").keySet();
        if (expansion.size() > 20 || setKeySet.size() > 300) {
            return true;
        }
        HashSet hashSet = new HashSet(setKeySet);
        Iterator<Map.Entry<String, String>> it = expansion.entrySet().iterator();
        while (it.hasNext()) {
            hashSet.add(it.next().getKey());
            if (hashSet.size() > 300) {
                return true;
            }
        }
        return false;
    }

    public void sendMessageOption(final Message message, final String pushContent, final String pushData, final SendMessageOption option, final String[] userIds, final ISendMessageCallback<Message> callback) {
        if (!this.nativeObj.isSoLoadFinished()) {
            RLog.e(TAG, "Not call init, or so file load failed.");
            if (callback != null) {
                callback.onError(message, IRongCoreEnum.CoreErrorCode.BIZ_ERROR_CLIENT_NOT_INIT.getValue());
                return;
            }
            return;
        }
        ProtocolSingleThreadPool.getInstance().execute(new IAction() { // from class: io.rong.imlib.NativeClient.110
            @Override // io.rong.imlib.thread.IAction
            public void action() {
                NativeClient.this.sendMessageOption(message, pushContent, pushData, option, userIds, false, callback);
            }
        });
    }

    /* JADX INFO: Access modifiers changed from: private */
    public String getMessageExpansion(Message message, Map<String, String> expansion, String expansionExisted) throws JSONException {
        List<String> listMergeJson = JSONUtils.mergeJson(JSONUtils.mapTsCombineJson(expansion, timeDisposal(message, true)), expansionExisted);
        return (listMergeJson == null || listMergeJson.isEmpty()) ? "" : listMergeJson.get(0);
    }

    /* JADX INFO: Access modifiers changed from: private */
    public boolean setMessageExpansion(String targetId, int type, String channelId, String msgUId, String extMsg) {
        if (!this.nativeObj.isSoLoadFinished()) {
            RLog.e(TAG, "Not call init, or so file load failed.");
            return false;
        }
        return this.nativeObj.SetExtraMessageAttribute(targetId, type, msgUId, extMsg, channelId);
    }

    /* JADX WARN: Removed duplicated region for block: B:30:0x00eb A[PHI: r5
  0x00eb: PHI (r5v8 io.rong.imlib.IRongCoreEnum$CoreErrorCode) = (r5v4 io.rong.imlib.IRongCoreEnum$CoreErrorCode), (r5v9 io.rong.imlib.IRongCoreEnum$CoreErrorCode) binds: [B:28:0x00ce, B:20:0x0095] A[DONT_GENERATE, DONT_INLINE]] */
    /*
        Code decompiled incorrectly, please refer to instructions dump.
    */
    private boolean isValidMessage(Message message, ISendMessageCallback<Message> callback) {
        IRongCoreEnum.CoreErrorCode coreErrorCode;
        if (message == null) {
            FwLog.write(3, 0, FwLog.LogTag.L_CHECK_MSG_S.getTag(), REASON, "Invalid Message as key param is null.");
            coreErrorCode = IRongCoreEnum.CoreErrorCode.RC_INVALID_PARAMETER_MESSAGE;
        } else if (message.getConversationType() == null) {
            FwLog.write(3, 0, FwLog.LogTag.L_CHECK_MSG_S.getTag(), REASON, "Invalid Message as key param is null.");
            coreErrorCode = IRongCoreEnum.CoreErrorCode.RC_INVALID_PARAMETER_CONVERSATION_TYPE;
        } else if (TextUtils.isEmpty(message.getTargetId())) {
            FwLog.write(3, 0, FwLog.LogTag.L_CHECK_MSG_S.getTag(), REASON, "Invalid Message as key param is null.");
            coreErrorCode = IRongCoreEnum.CoreErrorCode.RC_INVALID_PARAMETER_TARGET_ID;
        } else if (message.getContent() == null) {
            FwLog.write(3, 0, FwLog.LogTag.L_CHECK_MSG_S.getTag(), REASON, "Invalid Message as key param is null.");
            coreErrorCode = IRongCoreEnum.CoreErrorCode.RC_INVALID_PARAMETER_MESSAGE_CONTENT;
        } else {
            IRongCoreEnum.CoreErrorCode coreErrorCode2 = null;
            if (message.getContent() instanceof ICustomMessageContent) {
                if (TextUtils.isEmpty(((ICustomMessageContent) message.getContent()).getObjectName())) {
                    FwLog.write(3, 0, FwLog.LogTag.L_CHECK_MSG_S.getTag(), REASON, "Invalid Custom Message because of no objectName.");
                    coreErrorCode2 = IRongCoreEnum.CoreErrorCode.RC_MESSAGE_NOT_REGISTERED;
                }
                if (isRegisterCustomMessage(message.getContent())) {
                    coreErrorCode = coreErrorCode2;
                } else {
                    FwLog.write(3, 0, FwLog.LogTag.L_CHECK_MSG_S.getTag(), REASON, "Invalid Message, please register this type of message first.");
                    coreErrorCode = IRongCoreEnum.CoreErrorCode.RC_MESSAGE_NOT_REGISTERED;
                }
            } else {
                MessageTag messageTag = (MessageTag) message.getContent().getClass().getAnnotation(MessageTag.class);
                if (messageTag == null || TextUtils.isEmpty(messageTag.value())) {
                    FwLog.write(3, 0, FwLog.LogTag.L_CHECK_MSG_S.getTag(), REASON, "Invalid Message because of no tag.");
                    coreErrorCode = IRongCoreEnum.CoreErrorCode.RC_MESSAGE_NOT_REGISTERED;
                } else if (getMessageHandler(messageTag.value()) == null) {
                    FwLog.write(3, 0, FwLog.LogTag.L_CHECK_MSG_S.getTag(), "objName|reason", messageTag.value(), "messageHandler not found, please register this type of message first.");
                    coreErrorCode = IRongCoreEnum.CoreErrorCode.RC_MESSAGE_NOT_REGISTERED;
                }
            }
        }
        if (coreErrorCode == null) {
            return true;
        }
        if (callback != null) {
            callback.onError(message, coreErrorCode.getValue());
        }
        return false;
    }

    public void sendMessageOption(final Message message, final String pushContent, final String pushData, SendMessageOption option, String[] userIds, boolean isFilterBlackList, final ISendMessageCallback<Message> callback) {
        if (!this.nativeObj.isSoLoadFinished()) {
            RLog.e(TAG, "Not call init, or so file load failed.");
            if (callback != null) {
                callback.onError(message, IRongCoreEnum.CoreErrorCode.BIZ_ERROR_CLIENT_NOT_INIT.getValue());
                return;
            }
            return;
        }
        if (isValidMessage(message, callback)) {
            String strDefaultChannelID = LibParamsVerify.defaultChannelID(message);
            setMessageProperty(message);
            if ((message.getContent() instanceof VoiceMessage) && NavigationClient.getInstance().getAIBusinessTypeSub(mContext)) {
                ((VoiceMessage) message.getContent()).setSttInfo(new SpeechToTextInfo());
            }
            MessageTagInfo messageTagInfo = getMessageTagInfo(message.getContent());
            message.setObjectName(messageTagInfo != null ? messageTagInfo.value() : "");
            byte[] bArr = new byte[1];
            if (messageTagInfo != null && (messageTagInfo.flag() & 1) == 1 && message.getMessageId() <= 0) {
                int iSaveMessage = (int) this.nativeObj.SaveMessage(message.getTargetId(), message.getConversationType().getValue(), messageTagInfo.value(), message.getSenderUserId(), bArr, userIds != null ? userIds : new String[0], false, 0, Message.SentStatus.SENDING.getValue(), System.currentTimeMillis(), getSearchableWord(message.getContent()), 1, "", message.getMessageConfig() != null && message.getMessageConfig().isDisableNotification(), message.isCanIncludeExpansion(), JSONUtils.mapTsCombineJson(message.getExpansion(), timeDisposal(message, false)), strDefaultChannelID, message.isDisableUpdateLastMessage(), message.isNeedReceipt());
                if (iSaveMessage <= 0) {
                    FwLog.write(3, 0, FwLog.LogTag.L_SEND_MESSAGES_S.getTag(), "Failed to save message! id:" + iSaveMessage, new Object[0]);
                    message.setSentStatus(Message.SentStatus.FAILED);
                    callback.onError(message, IRongCoreEnum.CoreErrorCode.BIZ_SAVE_MESSAGE_ERROR.getValue());
                    return;
                }
                message.setMessageId(iSaveMessage);
            }
            if (messageTagInfo != null) {
                getMessageHandler(messageTagInfo.value()).encodeMessage(message);
            }
            byte[] bArrEncode = message.getContent().encode();
            if (callback != null) {
                callback.onAttached(message);
            }
            if (message.getMessageId() > 0) {
                this.nativeObj.UpdateMessageForResend(message.getMessageId(), message.getSentStatus().getValue(), message.isCanIncludeExpansion(), message.isCanIncludeExpansion() ? JSONUtils.hashMapToJson(message.getExpansion()) : null, bArrEncode);
            }
            internalSendMessage(message, pushContent, pushData, userIds, callback, messageTagInfo, bArrEncode, isMentionedMessage(message), option != null && option.isVoIPPush(), isFilterBlackList);
        }
    }

    private void setMessageProperty(Message message) {
        if (TextUtils.isEmpty(message.getSenderUserId())) {
            message.setSenderUserId(this.curUserId);
        }
        message.setMessageDirection(Message.MessageDirection.SEND);
        message.setSentStatus(Message.SentStatus.SENDING);
        message.setSentTime(System.currentTimeMillis());
        if (TextUtils.isEmpty(message.getUId())) {
            return;
        }
        message.setUId("");
    }

    public void removeMessageAllExpansion(final String messageUId, final OperationCallback callback) {
        int iErrorCodeForMessageUid = errorCodeForMessageUid(messageUId);
        if (iErrorCodeForMessageUid != 0) {
            if (callback != null) {
                callback.onError(iErrorCodeForMessageUid);
                return;
            }
            return;
        }
        final Message messageByUid = getMessageByUid(messageUId);
        if (messageByUid != null && messageByUid.isCanIncludeExpansion()) {
            sendMessageOption(Message.obtain(messageByUid.getTargetId(), messageByUid.getConversationType(), messageByUid.getChannelId(), MessageExpansionMessage.obtain(messageUId, true)), null, null, null, null, new ISendMessageCallback<Message>() { // from class: io.rong.imlib.NativeClient.111
                @Override // io.rong.imlib.NativeClient.ISendMessageCallback
                public void onAttached(Message message) {
                }

                @Override // io.rong.imlib.NativeClient.ISendMessageCallback
                public void onSuccess(Message message) throws JSONException {
                    NativeClient.this.removeKeysInExpansionEx(-1L, false, new ArrayList(), messageByUid, callback);
                }

                @Override // io.rong.imlib.NativeClient.ISendMessageCallback
                public void onError(Message message, int code) {
                    OperationCallback operationCallback = callback;
                    if (operationCallback != null) {
                        operationCallback.onError(code);
                    }
                }
            });
        } else if (callback != null) {
            callback.onError(IRongCoreEnum.CoreErrorCode.RC_MESSAGE_CANT_EXPAND.getValue());
        }
    }

    /* JADX INFO: Access modifiers changed from: private */
    public void removeKeysInExpansionEx(long time, boolean isCallback, List<String> keyArray, Message originMsg, final OperationCallback callback) throws JSONException {
        List<Object> listRemoveKeysTSInExpansionEx;
        if (!this.nativeObj.isSoLoadFinished()) {
            RLog.e(TAG, "Not call init, or so file load failed.");
            if (callback != null) {
                callback.onError(IRongCoreEnum.CoreErrorCode.BIZ_ERROR_CLIENT_NOT_INIT.getValue());
                return;
            }
            return;
        }
        NativeObject.Message messageGetMessageByUId = this.nativeObj.GetMessageByUId(originMsg.getUId());
        if (time == -1) {
            listRemoveKeysTSInExpansionEx = JSONUtils.removeKeysInExpansionEx(keyArray, JSONUtils.jsonToExpansionEx(messageGetMessageByUId.getExtMsg()));
        } else {
            listRemoveKeysTSInExpansionEx = JSONUtils.removeKeysTSInExpansionEx(time, keyArray, JSONUtils.jsonToExpansionEx(messageGetMessageByUId.getExtMsg()));
        }
        HashMap map = (HashMap) listRemoveKeysTSInExpansionEx.get(0);
        List<String> list = (List) listRemoveKeysTSInExpansionEx.get(1);
        String strExMapToJson = JSONUtils.exMapToJson(map);
        boolean messageExpansion = setMessageExpansion(originMsg.getTargetId(), originMsg.getConversationType().getValue(), originMsg.getChannelId(), originMsg.getUId(), strExMapToJson);
        if (callback != null) {
            if (messageExpansion) {
                callback.onSuccess();
            } else {
                callback.onError(IRongCoreEnum.CoreErrorCode.RC_MESSAGE_EXPAND_FAIL.getValue());
            }
        }
        if (this.messageExpansionListener == null || list.isEmpty() || !isCallback) {
            return;
        }
        try {
            originMsg.setExpansion(JSONUtils.expansionExJSONToMap(strExMapToJson));
            this.messageExpansionListener.onMessageExpansionRemove(list, originMsg);
        } catch (RemoteException e) {
            RLog.e(TAG, e.toString());
        }
    }

    public void removeMessageExpansion(final List<String> keyArray, final String messageUId, final OperationCallback callback) {
        if (!this.nativeObj.isSoLoadFinished()) {
            RLog.e(TAG, "Not call init, or so file load failed.");
            if (callback != null) {
                callback.onError(IRongCoreEnum.CoreErrorCode.BIZ_ERROR_CLIENT_NOT_INIT.getValue());
                return;
            }
            return;
        }
        int iErrorCodeForMessageUid = errorCodeForMessageUid(messageUId);
        if (iErrorCodeForMessageUid != 0) {
            if (callback != null) {
                callback.onError(iErrorCodeForMessageUid);
                return;
            }
            return;
        }
        final Message messageByUid = getMessageByUid(messageUId);
        if (messageByUid == null || !messageByUid.isCanIncludeExpansion()) {
            if (callback != null) {
                callback.onError(IRongCoreEnum.CoreErrorCode.RC_MESSAGE_CANT_EXPAND.getValue());
            }
        } else if (!Conversation.ConversationType.PRIVATE.equals(messageByUid.getConversationType()) && !Conversation.ConversationType.GROUP.equals(messageByUid.getConversationType())) {
            if (callback != null) {
                callback.onError(IRongCoreEnum.CoreErrorCode.RC_MESSAGE_EXPAND_CONVERSATION_TYPE_NOT_MATCH.getValue());
            }
        } else if ((messageByUid.getContent() instanceof StreamMessage) && keyArray.contains("RC_Ext_StreamMsgSummary") && callback != null) {
            callback.onError(IRongCoreEnum.CoreErrorCode.STREAM_MESSAGE_EXPANSION_KEY_ERROR.getValue());
        } else {
            sendMessageOption(Message.obtain(messageByUid.getTargetId(), messageByUid.getConversationType(), messageByUid.getChannelId(), MessageExpansionMessage.obtain(messageUId, keyArray)), null, null, null, null, new ISendMessageCallback<Message>() { // from class: io.rong.imlib.NativeClient.112
                @Override // io.rong.imlib.NativeClient.ISendMessageCallback
                public void onAttached(Message message) {
                }

                @Override // io.rong.imlib.NativeClient.ISendMessageCallback
                public void onSuccess(Message message) throws JSONException {
                    NativeClient.this.removeKeysInExpansionEx(-1L, false, keyArray, messageByUid, callback);
                }

                @Override // io.rong.imlib.NativeClient.ISendMessageCallback
                public void onError(Message message, int code) {
                    OperationCallback operationCallback = callback;
                    if (operationCallback != null) {
                        operationCallback.onError(code);
                    }
                }
            });
        }
    }

    /* JADX INFO: Access modifiers changed from: private */
    public void handleExpansionMsg(final Message message) throws JSONException {
        if (!this.nativeObj.isSoLoadFinished()) {
            RLog.e(TAG, "Not call init, or so file load failed.");
            return;
        }
        MessageExpansionMessage messageExpansionMessage = (MessageExpansionMessage) message.getContent();
        String originalMsgUId = messageExpansionMessage.getOriginalMsgUId();
        Message messageByUid = getMessageByUid(originalMsgUId);
        if (messageByUid == null) {
            RLog.e(TAG, "handleMessageExpansionMsg originMsg is null");
            return;
        }
        if (!messageByUid.isCanIncludeExpansion()) {
            RLog.e(TAG, "handleMessageExpansionMsg originMsg can't include expansion");
            return;
        }
        NativeObject.Message messageGetMessageByUId = this.nativeObj.GetMessageByUId(originalMsgUId);
        if (messageGetMessageByUId == null) {
            return;
        }
        Map<String, String> updateExpansion = messageExpansionMessage.getUpdateExpansion();
        List<String> removeExpansionKeyList = messageExpansionMessage.getRemoveExpansionKeyList();
        boolean zIsRemoveAllKeys = messageExpansionMessage.isRemoveAllKeys();
        long jTimeDisposal = timeDisposal(message, true);
        if (zIsRemoveAllKeys) {
            removeKeysInExpansionEx(jTimeDisposal, true, new ArrayList(), messageByUid, null);
            return;
        }
        if (updateExpansion == null) {
            removeKeysInExpansionEx(jTimeDisposal, true, removeExpansionKeyList, messageByUid, null);
            return;
        }
        MessageExpansionHandle messageExpansionHandleInvoke = new MessageExpansionHandle(messageGetMessageByUId, updateExpansion, jTimeDisposal).invoke();
        String extMsgExpansion = messageExpansionHandleInvoke.getExtMsgExpansion();
        String updateStr = messageExpansionHandleInvoke.getUpdateStr();
        boolean messageExpansion = setMessageExpansion(messageByUid.getTargetId(), messageByUid.getConversationType().getValue(), messageByUid.getChannelId(), originalMsgUId, extMsgExpansion);
        if (this.messageExpansionListener != null) {
            try {
                JSONObject jSONObject = new JSONObject(updateStr);
                if (messageExpansion) {
                    messageByUid.setExpansion(JSONUtils.expansionExJSONToMap(extMsgExpansion));
                    if (TextUtils.isEmpty(updateStr) || jSONObject.length() == 0) {
                        return;
                    }
                    this.messageExpansionListener.onMessageExpansionUpdate(JSONUtils.expansionExJSONToMap(updateStr), messageByUid);
                }
            } catch (RemoteException | JSONException e) {
                RLog.e(TAG, e.toString());
            }
        }
    }

    public void SetRTCHeartbeatListener(NativeObject.RTCHeartbeatListener listener) {
        if (!this.nativeObj.isSoLoadFinished()) {
            RLog.e(TAG, "Not call init, or so file load failed.");
        } else {
            this.mRTCHeartbeatListener = listener;
            this.nativeObj.SetRTCHeartbeatListener(this.mNativeRTCHeartbeatListener);
        }
    }

    public void SendRTCHeartbeat(String[] roomId, int timeout) {
        if (!this.nativeObj.isSoLoadFinished()) {
            RLog.e(TAG, "Not call init, or so file load failed.");
        } else {
            this.nativeObj.SendRTCHeartbeat(roomId, timeout);
        }
    }

    public void setMessageExpansionListener(IMessageExpansionListener listener) {
        this.messageExpansionListener = listener;
    }

    public void setModuleReceiveMessageListener(final OnReceiveMessageListener listener) {
        ProtocolReceiveMessageThreadPool.getInstance().execute(new IAction() { // from class: io.rong.imlib.NativeClient$$ExternalSyntheticLambda31
            @Override // io.rong.imlib.thread.IAction
            public final void action() {
                this.f$0.m368x55288e2d(listener);
            }
        });
    }

    /* renamed from: lambda$setModuleReceiveMessageListener$0$io-rong-imlib-NativeClient, reason: not valid java name */
    /* synthetic */ void m368x55288e2d(OnReceiveMessageListener onReceiveMessageListener) {
        List<OnReceiveMessageListener> list = this.receiveMessageListenerList;
        if (list != null) {
            list.add(onReceiveMessageListener);
        }
    }

    public void addModules(Map<String, IMLibExtensionModuleIPC> modules) {
        this.extensionModuleMap.putAll(modules);
    }

    public void onIPCProcessInit() {
        if (!this.nativeObj.isSoLoadFinished()) {
            RLog.e(TAG, "Not call init, or so file load failed.");
            return;
        }
        ConcurrentHashMap<String, IMLibExtensionModuleIPC> concurrentHashMap = this.extensionModuleMap;
        if (concurrentHashMap == null || concurrentHashMap.size() <= 0) {
            return;
        }
        Iterator<Map.Entry<String, IMLibExtensionModuleIPC>> it = this.extensionModuleMap.entrySet().iterator();
        while (it.hasNext()) {
            it.next().getValue().onIPCProcessInit(mContext, this.nativeObj);
        }
    }

    public Map onMethodCall(String className, String methodKey, Map param) {
        if (!this.nativeObj.isSoLoadFinished()) {
            RLog.e(TAG, "Not call init, or so file load failed.");
            return Collections.emptyMap();
        }
        ConcurrentHashMap<String, IMLibExtensionModuleIPC> concurrentHashMap = this.extensionModuleMap;
        if (concurrentHashMap != null && concurrentHashMap.size() > 0) {
            IMLibExtensionModuleIPC iMLibExtensionModuleIPC = this.extensionModuleMap.get(className);
            if (iMLibExtensionModuleIPC == null) {
                return Collections.emptyMap();
            }
            return iMLibExtensionModuleIPC.onMethodCall(className, methodKey, param, this.nativeObj);
        }
        return Collections.emptyMap();
    }

    public boolean batchInsertMessage(final List<Message> messages, boolean enableCheck) {
        if (!this.nativeObj.isSoLoadFinished()) {
            RLog.e(TAG, "Not call init, or so file load failed.");
            return false;
        }
        int size = messages.size();
        ArrayList arrayList = new ArrayList();
        for (int i = 0; i < size; i++) {
            if (messages.get(i) != null && messages.get(i).getContent() != null) {
                setBatchInsertMessageProperty(messages, arrayList, i);
            }
        }
        return this.nativeObj.SaveMessages((NativeObject.Message[]) arrayList.toArray(new NativeObject.Message[0]), enableCheck);
    }

    private void setBatchInsertMessageProperty(List<Message> messages, List<NativeObject.Message> saveMsgList, int i) {
        NativeObject.Message message = new NativeObject.Message();
        message.setTargetId(messages.get(i).getTargetId());
        message.setUId(messages.get(i).getUId());
        Conversation.ConversationType conversationType = messages.get(i).getConversationType();
        if (conversationType != null) {
            message.setConversationType(conversationType.getValue());
        }
        String objectName = messages.get(i).getObjectName();
        MessageTagInfo messageTagInfo = getMessageTagInfo(messages.get(i).getContent());
        if (TextUtils.isEmpty(objectName) && messageTagInfo != null) {
            objectName = messageTagInfo.value();
        }
        message.setObjectName(objectName);
        message.setSenderUserId(messages.get(i).getSenderUserId());
        MessageHandler<? extends MessageContent> messageHandler = getMessageHandler(objectName);
        if (messageHandler != null) {
            messageHandler.encodeMessage(messages.get(i));
        } else {
            RLog.e(TAG, "batchInsertMessage 该消息未注册，请调用 registerMessageType 方法注册 。");
        }
        message.setContent(messages.get(i).getContent().encode());
        message.setMessageDirection(Message.MessageDirection.RECEIVE.equals(messages.get(i).getMessageDirection()));
        Message.ReceivedStatus receivedStatus = messages.get(i).getReceivedStatus();
        if (receivedStatus != null) {
            message.setReadStatus(receivedStatus.getFlag());
        }
        message.setOffLine((!Message.MessageDirection.RECEIVE.equals(messages.get(i).getMessageDirection()) || receivedStatus == null || receivedStatus.isRead() || messageTagInfo == null || messageTagInfo.flag() != 3) ? false : true);
        Message.SentStatus sentStatus = messages.get(i).getSentStatus();
        if (sentStatus != null) {
            message.setSentStatus(sentStatus.getValue());
        }
        message.setSentTime(messages.get(i).getSentTime());
        message.setExtra(messages.get(i).getExtra());
        message.setDisableUpdateLastMessage(messages.get(i).isDisableUpdateLastMessage());
        List<String> directedUserIds = messages.get(i).getDirectedUserIds();
        if (directedUserIds != null && !directedUserIds.isEmpty()) {
            message.setDirectedUsers((String[]) directedUserIds.toArray(new String[0]));
        }
        saveMsgList.add(message);
    }

    public void addTag(final TagInfo tagInfo, final OperationCallback callback) {
        if (!this.nativeObj.isSoLoadFinished()) {
            RLog.e(TAG, "Not call init, or so file load failed.");
            if (callback != null) {
                callback.onError(IRongCoreEnum.CoreErrorCode.BIZ_ERROR_CLIENT_NOT_INIT.getValue());
                return;
            }
            return;
        }
        ProtocolSingleThreadPool.getInstance().execute(new IAction() { // from class: io.rong.imlib.NativeClient.113
            @Override // io.rong.imlib.thread.IAction
            public void action() {
                NativeClient.this.nativeObj.AddTag(tagInfo.getTagId(), tagInfo.getTagName(), new NativeObject.PublishAckListener() { // from class: io.rong.imlib.NativeClient.113.1
                    @Override // io.rong.imlib.NativeObject.PublishAckListener
                    public void operationComplete(int code, String msgUId, long sendTime) {
                        if (callback != null) {
                            if (code == 0) {
                                callback.onSuccess();
                            } else {
                                callback.onError(code);
                            }
                        }
                    }
                });
            }
        });
    }

    public void removeTag(final String tagId, final OperationCallback callback) {
        if (!this.nativeObj.isSoLoadFinished()) {
            RLog.e(TAG, "Not call init, or so file load failed.");
            if (callback != null) {
                callback.onError(IRongCoreEnum.CoreErrorCode.BIZ_ERROR_CLIENT_NOT_INIT.getValue());
                return;
            }
            return;
        }
        ProtocolSingleThreadPool.getInstance().execute(new IAction() { // from class: io.rong.imlib.NativeClient.114
            @Override // io.rong.imlib.thread.IAction
            public void action() {
                NativeClient.this.nativeObj.DeleteTag(tagId, new NativeObject.PublishAckListener() { // from class: io.rong.imlib.NativeClient.114.1
                    @Override // io.rong.imlib.NativeObject.PublishAckListener
                    public void operationComplete(int code, String msgUId, long sendTime) {
                        if (callback != null) {
                            if (code == 0) {
                                callback.onSuccess();
                            } else {
                                callback.onError(code);
                            }
                        }
                    }
                });
            }
        });
    }

    public void updateTag(final TagInfo tagInfo, final OperationCallback callback) {
        if (!this.nativeObj.isSoLoadFinished()) {
            RLog.e(TAG, "Not call init, or so file load failed.");
            if (callback != null) {
                callback.onError(IRongCoreEnum.CoreErrorCode.BIZ_ERROR_CLIENT_NOT_INIT.getValue());
                return;
            }
            return;
        }
        ProtocolSingleThreadPool.getInstance().execute(new IAction() { // from class: io.rong.imlib.NativeClient.115
            @Override // io.rong.imlib.thread.IAction
            public void action() {
                NativeClient.this.nativeObj.RenameTag(tagInfo.getTagId(), tagInfo.getTagName(), new NativeObject.PublishAckListener() { // from class: io.rong.imlib.NativeClient.115.1
                    @Override // io.rong.imlib.NativeObject.PublishAckListener
                    public void operationComplete(int code, String msgUId, long sendTime) {
                        if (callback != null) {
                            if (code == 0) {
                                callback.onSuccess();
                            } else {
                                callback.onError(code);
                            }
                        }
                    }
                });
            }
        });
    }

    public void getTags(final IProgressResultCallback callback) {
        if (!this.nativeObj.isSoLoadFinished()) {
            RLog.e(TAG, "Not call init, or so file load failed.");
            handleProgressResultCallbackFailure(IRongCoreEnum.CoreErrorCode.BIZ_ERROR_CLIENT_NOT_INIT.getValue(), callback);
        } else {
            WorkThreadPool.getInstance().execute(new IAction() { // from class: io.rong.imlib.NativeClient.116
                @Override // io.rong.imlib.thread.IAction
                public void action() {
                    NativeObject.ConversationTag[] conversationTagArrGetTags = NativeClient.this.nativeObj.GetTags();
                    ArrayList arrayList = new ArrayList();
                    if (conversationTagArrGetTags != null && conversationTagArrGetTags.length > 0) {
                        for (NativeObject.ConversationTag conversationTag : conversationTagArrGetTags) {
                            if (conversationTag != null) {
                                TagInfo tagInfo = new TagInfo();
                                tagInfo.setTagId(conversationTag.getTagId());
                                tagInfo.setTagName(conversationTag.getTagName());
                                tagInfo.setCount(conversationTag.getConversationCount());
                                tagInfo.setTimestamp(conversationTag.getCreateTime());
                                arrayList.add(tagInfo);
                            }
                        }
                    }
                    NativeClient.this.handleProgressResultCallbackComplete(arrayList, callback);
                }
            });
        }
    }

    public void getTagsFromConversation(final ConversationIdentifier conversationIdentifier, final IProgressResultCallback callback) {
        if (!this.nativeObj.isSoLoadFinished()) {
            RLog.e(TAG, "Not call init, or so file load failed.");
            handleProgressResultCallbackFailure(IRongCoreEnum.CoreErrorCode.BIZ_ERROR_CLIENT_NOT_INIT.getValue(), callback);
        } else {
            WorkThreadPool.getInstance().execute(new IAction() { // from class: io.rong.imlib.NativeClient.117
                @Override // io.rong.imlib.thread.IAction
                public void action() {
                    NativeObject.ConversationTag[] conversationTagArrGetTagsForConversation = NativeClient.this.nativeObj.GetTagsForConversation(conversationIdentifier.getTargetId(), conversationIdentifier.getType().getValue(), "");
                    ArrayList arrayList = new ArrayList();
                    if (conversationTagArrGetTagsForConversation != null && conversationTagArrGetTagsForConversation.length > 0) {
                        for (NativeObject.ConversationTag conversationTag : conversationTagArrGetTagsForConversation) {
                            if (conversationTag != null) {
                                ConversationTagInfo conversationTagInfo = new ConversationTagInfo();
                                TagInfo tagInfo = new TagInfo();
                                tagInfo.setTagId(conversationTag.getTagId());
                                tagInfo.setTagName(conversationTag.getTagName());
                                tagInfo.setCount(conversationTag.getConversationCount());
                                tagInfo.setTimestamp(conversationTag.getCreateTime());
                                conversationTagInfo.setTagInfo(tagInfo);
                                conversationTagInfo.setTop(conversationTag.isToTop());
                                arrayList.add(conversationTagInfo);
                            }
                        }
                    }
                    NativeClient.this.handleProgressResultCallbackComplete(arrayList, callback);
                }
            });
        }
    }

    public void getConversationTopStatusInTag(final ConversationIdentifier conversationIdentifier, final String tagId, final IBooleanCallback callback) {
        if (!this.nativeObj.isSoLoadFinished()) {
            RLog.e(TAG, "Not call init, or so file load failed.");
            handleBooleanCallbackFailure(IRongCoreEnum.CoreErrorCode.BIZ_ERROR_CLIENT_NOT_INIT.getValue(), callback);
        } else {
            WorkThreadPool.getInstance().execute(new IAction() { // from class: io.rong.imlib.NativeClient.118
                @Override // io.rong.imlib.thread.IAction
                public void action() {
                    NativeObject.ConversationTag conversationTagGetTagForConversation = NativeClient.this.nativeObj.GetTagForConversation(tagId, conversationIdentifier.getTargetId(), conversationIdentifier.getType().getValue(), "");
                    NativeClient.this.handleBooleanCallbackComplete(conversationTagGetTagForConversation != null && conversationTagGetTagForConversation.isToTop(), callback);
                }
            });
        }
    }

    public void addConversationsToTag(final String tagId, List<ConversationIdentifier> conversationIdentifierList, final OperationCallback callback) {
        if (!this.nativeObj.isSoLoadFinished()) {
            RLog.e(TAG, "Not call init, or so file load failed.");
            if (callback != null) {
                callback.onError(IRongCoreEnum.CoreErrorCode.BIZ_ERROR_CLIENT_NOT_INIT.getValue());
                return;
            }
            return;
        }
        final ArrayList arrayList = new ArrayList();
        for (int i = 0; i < conversationIdentifierList.size(); i++) {
            if (conversationIdentifierList.get(i) != null) {
                NativeObject.Conversation conversation = new NativeObject.Conversation();
                Conversation.ConversationType type = conversationIdentifierList.get(i).getType();
                if (type != null) {
                    conversation.setConversationType(type.getValue());
                } else {
                    conversation.setConversationType(Conversation.ConversationType.PRIVATE.getValue());
                }
                conversation.setTargetId(conversationIdentifierList.get(i).getTargetId());
                arrayList.add(conversation);
            }
        }
        ProtocolSingleThreadPool.getInstance().execute(new IAction() { // from class: io.rong.imlib.NativeClient.119
            @Override // io.rong.imlib.thread.IAction
            public void action() {
                NativeClient.this.nativeObj.AddConversationsForTag(tagId, (NativeObject.Conversation[]) arrayList.toArray(new NativeObject.Conversation[0]), new NativeObject.PublishAckListener() { // from class: io.rong.imlib.NativeClient.119.1
                    @Override // io.rong.imlib.NativeObject.PublishAckListener
                    public void operationComplete(int code, String msgUId, long sendTime) {
                        if (callback != null) {
                            if (code == 0) {
                                callback.onSuccess();
                            } else {
                                callback.onError(code);
                            }
                        }
                    }
                });
            }
        });
    }

    public void removeConversationsFromTag(final String tagId, List<ConversationIdentifier> conversationIdentifierList, final OperationCallback callback) {
        if (!this.nativeObj.isSoLoadFinished()) {
            RLog.e(TAG, "Not call init, or so file load failed.");
            if (callback != null) {
                callback.onError(IRongCoreEnum.CoreErrorCode.BIZ_ERROR_CLIENT_NOT_INIT.getValue());
                return;
            }
            return;
        }
        if (removeConversationsFromTagParaInvalid(conversationIdentifierList, callback)) {
            return;
        }
        final ArrayList arrayList = new ArrayList();
        for (int i = 0; i < conversationIdentifierList.size(); i++) {
            if (conversationIdentifierList.get(i) != null) {
                NativeObject.Conversation conversation = new NativeObject.Conversation();
                Conversation.ConversationType type = conversationIdentifierList.get(i).getType();
                if (type != null) {
                    conversation.setConversationType(type.getValue());
                } else {
                    conversation.setConversationType(Conversation.ConversationType.PRIVATE.getValue());
                }
                conversation.setTargetId(conversationIdentifierList.get(i).getTargetId());
                arrayList.add(conversation);
            }
        }
        ProtocolSingleThreadPool.getInstance().execute(new IAction() { // from class: io.rong.imlib.NativeClient.120
            @Override // io.rong.imlib.thread.IAction
            public void action() {
                NativeClient.this.nativeObj.RemoveConversationsForTag(tagId, (NativeObject.Conversation[]) arrayList.toArray(new NativeObject.Conversation[0]), new NativeObject.PublishAckListener() { // from class: io.rong.imlib.NativeClient.120.1
                    @Override // io.rong.imlib.NativeObject.PublishAckListener
                    public void operationComplete(int code, String msgUId, long sendTime) {
                        if (callback != null) {
                            if (code == 0) {
                                callback.onSuccess();
                            } else {
                                callback.onError(code);
                            }
                        }
                    }
                });
            }
        });
    }

    private boolean removeConversationsFromTagParaInvalid(List<ConversationIdentifier> conversationIdentifierList, OperationCallback callback) {
        if (conversationIdentifierList != null) {
            return false;
        }
        RLog.e(TAG, "'conversationIdentifierList' in removeConversationsFromTag() should not be null!");
        if (callback == null) {
            return true;
        }
        callback.onError(IRongCoreEnum.CoreErrorCode.RC_INVALID_PARAMETER_CONVERSATION_IDENTIFIER.code);
        return true;
    }

    public void removeTagsFromConversation(final ConversationIdentifier conversationIdentifier, List<String> tagIds, final OperationCallback callback) {
        if (!this.nativeObj.isSoLoadFinished()) {
            RLog.e(TAG, "Not call init, or so file load failed.");
            if (callback != null) {
                callback.onError(IRongCoreEnum.CoreErrorCode.BIZ_ERROR_CLIENT_NOT_INIT.getValue());
                return;
            }
            return;
        }
        int size = tagIds.size();
        final String[] strArr = new String[size];
        for (int i = 0; i < size; i++) {
            strArr[i] = tagIds.get(i);
        }
        ProtocolSingleThreadPool.getInstance().execute(new IAction() { // from class: io.rong.imlib.NativeClient.121
            @Override // io.rong.imlib.thread.IAction
            public void action() {
                NativeClient.this.nativeObj.RemoveTagsForConversation(conversationIdentifier.getTargetId(), conversationIdentifier.getType().getValue(), "", strArr, new NativeObject.PublishAckListener() { // from class: io.rong.imlib.NativeClient.121.1
                    @Override // io.rong.imlib.NativeObject.PublishAckListener
                    public void operationComplete(int code, String msgUId, long sendTime) {
                        if (callback != null) {
                            if (code == 0) {
                                callback.onSuccess();
                            } else {
                                callback.onError(code);
                            }
                        }
                    }
                });
            }
        });
    }

    public void getConversationsFromTagByPage(final String tagId, final long ts, final int count, final IProgressResultCallback callback) {
        if (!this.nativeObj.isSoLoadFinished()) {
            RLog.e(TAG, "Not call init, or so file load failed.");
            handleProgressResultCallbackFailure(IRongCoreEnum.CoreErrorCode.BIZ_ERROR_CLIENT_NOT_INIT.getValue(), callback);
        } else {
            WorkThreadPool.getInstance().execute(new IAction() { // from class: io.rong.imlib.NativeClient.122
                @Override // io.rong.imlib.thread.IAction
                public void action() {
                    NativeObject.Conversation[] conversationArrGetConversationsByPageWithTagId;
                    try {
                        NativeObject.ConversationQueryParam conversationQueryParam = new NativeObject.ConversationQueryParam();
                        conversationQueryParam.setChannelIdValid(false);
                        conversationArrGetConversationsByPageWithTagId = NativeClient.this.nativeObj.GetConversationsByPageWithTagId(new NativeObject.ConversationQueryParam[]{conversationQueryParam}, tagId, ts, count);
                    } catch (Exception e) {
                        RLog.e(NativeClient.TAG, "getConversationsFromTagByPage exception", e);
                        conversationArrGetConversationsByPageWithTagId = null;
                    }
                    NativeClient.this.handleProgressResultCallbackComplete(NativeClient.this.renderBatchConversationsFromNative(conversationArrGetConversationsByPageWithTagId), callback);
                }
            });
        }
    }

    public void getUntaggedConversationListByPage(final long timestamp, final int count, final boolean topPriority, final IProgressResultCallback callback) {
        if (!this.nativeObj.isSoLoadFinished()) {
            RLog.e(TAG, "Not call init, or so file load failed.");
            handleProgressResultCallbackFailure(IRongCoreEnum.CoreErrorCode.BIZ_ERROR_CLIENT_NOT_INIT.getValue(), callback);
        } else {
            WorkThreadPool.getInstance().execute(new IAction() { // from class: io.rong.imlib.NativeClient.123
                @Override // io.rong.imlib.thread.IAction
                public void action() {
                    NativeObject.Conversation[] conversationArrGetConversationsByPageWithoutTag;
                    try {
                        conversationArrGetConversationsByPageWithoutTag = NativeClient.this.nativeObj.GetConversationsByPageWithoutTag(timestamp, count, topPriority);
                    } catch (Exception e) {
                        RLog.e(NativeClient.TAG, "getUntaggedConversationListByPage exception", e);
                        conversationArrGetConversationsByPageWithoutTag = null;
                    }
                    NativeClient.this.handleProgressResultCallbackComplete(NativeClient.this.renderBatchConversationsFromNative(conversationArrGetConversationsByPageWithoutTag), callback);
                }
            });
        }
    }

    public void getUnreadCountByTag(final String tagId, final boolean containBlocked, final IIntegerCallback callback) {
        if (!this.nativeObj.isSoLoadFinished()) {
            RLog.e(TAG, "Not call init, or so file load failed.");
            handleIntegerCallbackFailure(IRongCoreEnum.CoreErrorCode.BIZ_ERROR_CLIENT_NOT_INIT.getValue(), callback);
        } else {
            WorkThreadPool.getInstance().execute(new IAction() { // from class: io.rong.imlib.NativeClient.124
                @Override // io.rong.imlib.thread.IAction
                public void action() {
                    NativeClient.this.handleIntegerCallbackComplete(NativeClient.this.nativeObj.GetConversationUnreadCountForTag(tagId, containBlocked), callback);
                }
            });
        }
    }

    public void setConversationToTopInTag(final String tagId, final ConversationIdentifier conversationIdentifier, final String channelId, final boolean isTop, final OperationCallback callback) {
        if (!this.nativeObj.isSoLoadFinished()) {
            RLog.e(TAG, "Not call init, or so file load failed.");
            if (callback != null) {
                callback.onError(IRongCoreEnum.CoreErrorCode.BIZ_ERROR_CLIENT_NOT_INIT.getValue());
                return;
            }
            return;
        }
        ProtocolSingleThreadPool.getInstance().execute(new IAction() { // from class: io.rong.imlib.NativeClient.125
            @Override // io.rong.imlib.thread.IAction
            public void action() {
                NativeClient.this.nativeObj.SetConversationToTopForTag(tagId, conversationIdentifier.getTargetId(), conversationIdentifier.getType().getValue(), channelId, isTop, new NativeObject.PublishAckListener() { // from class: io.rong.imlib.NativeClient.125.1
                    @Override // io.rong.imlib.NativeObject.PublishAckListener
                    public void operationComplete(int code, String msgUId, long sendTime) {
                        if (callback != null) {
                            if (code == 0) {
                                callback.onSuccess();
                            } else {
                                callback.onError(code);
                            }
                        }
                    }
                });
            }
        });
    }

    public int getCachedReadReceiptVersion() {
        return NavigationCacheHelper.getCachedReadReceiptVersion(mContext);
    }

    public void sendReadReceiptMessage(final String targetId, final String channelId, final String[] msgUId, final ISendReadReceiptMessageCallback callback) {
        if (!this.nativeObj.isSoLoadFinished()) {
            RLog.e(TAG, "Not call init, or so file load failed.");
            handleSendReadReceiptMessageCallbackFailure(IRongCoreEnum.CoreErrorCode.BIZ_ERROR_CLIENT_NOT_INIT.getValue(), callback);
        } else {
            ProtocolSingleThreadPool.getInstance().execute(new IAction() { // from class: io.rong.imlib.NativeClient.126
                @Override // io.rong.imlib.thread.IAction
                public void action() {
                    NativeClient.this.nativeObj.SendReadReceiptMessage(targetId, channelId, msgUId, new NativeObject.PublishAckListener() { // from class: io.rong.imlib.NativeClient.126.1
                        @Override // io.rong.imlib.NativeObject.PublishAckListener
                        public void operationComplete(int code, String msgUId2, long sendTime) {
                            if (callback != null) {
                                try {
                                    if (code == 0) {
                                        callback.onSuccess(msgUId2, sendTime);
                                    } else {
                                        callback.onError(code);
                                    }
                                } catch (RemoteException e) {
                                    RLog.e(NativeClient.TAG, "sendReadReceiptMessage RemoteException", e);
                                }
                            }
                        }
                    });
                }
            });
        }
    }

    public void getMessageReadUserList(final String groupId, final String channelId, final String msgUId, final IResultCallbackEx<Integer, NativeObject.UserInfo[]> callback) {
        if (!this.nativeObj.isSoLoadFinished()) {
            RLog.e(TAG, "Not call init, or so file load failed.");
            if (callback != null) {
                callback.onError(IRongCoreEnum.CoreErrorCode.BIZ_ERROR_CLIENT_NOT_INIT.getValue());
                return;
            }
            return;
        }
        WorkThreadPool.getInstance().execute(new IAction() { // from class: io.rong.imlib.NativeClient.127
            @Override // io.rong.imlib.thread.IAction
            public void action() {
                NativeClient.this.nativeObj.GetMessageReader(groupId, channelId, msgUId, new NativeObject.ChatroomInfoListener() { // from class: io.rong.imlib.NativeClient.127.1
                    @Override // io.rong.imlib.NativeObject.ChatroomInfoListener
                    public void OnSuccess(int members, NativeObject.UserInfo[] users) {
                        if (callback != null) {
                            callback.onSuccess(Integer.valueOf(members), users);
                        }
                    }

                    @Override // io.rong.imlib.NativeObject.ChatroomInfoListener
                    public void OnError(int status) {
                        if (callback != null) {
                            callback.onError(status);
                        }
                    }
                });
            }
        });
    }

    public void updateSDKVersion(String version, String appVersion) {
        if (!this.nativeObj.isSoLoadFinished()) {
            RLog.e(TAG, "Not call init, or so file load failed.");
        } else {
            this.nativeObj.UploadSDKVersion(version, appVersion);
        }
    }

    public int SendRTCSignaling(String roomId, String signalingName, boolean isQuery, byte[] pbBuffer, int timeout, final IResultCallback<byte[]> callback) {
        if (!this.nativeObj.isSoLoadFinished()) {
            RLog.e(TAG, "Not call init, or so file load failed.");
            if (callback == null) {
                return -1;
            }
            callback.onError(IRongCoreEnum.CoreErrorCode.BIZ_ERROR_CLIENT_NOT_INIT.getValue());
            return -1;
        }
        return this.nativeObj.SendRTCSignaling(roomId, signalingName, isQuery, pbBuffer, timeout, new NativeObject.RTCSignalingCallback() { // from class: io.rong.imlib.NativeClient.128
            @Override // io.rong.imlib.NativeObject.RTCSignalingCallback
            public void OnSuccess(byte[] buffer) {
                IResultCallback iResultCallback = callback;
                if (iResultCallback != null) {
                    iResultCallback.onSuccess(buffer);
                }
            }

            @Override // io.rong.imlib.NativeObject.RTCSignalingCallback
            public void OnError(int code) {
                IResultCallback iResultCallback = callback;
                if (iResultCallback != null) {
                    iResultCallback.onError(code);
                }
            }
        });
    }

    public int CancelRTCSignaling(int[] requestId) throws RemoteException {
        if (!this.nativeObj.isSoLoadFinished()) {
            RLog.e(TAG, "Not call init, or so file load failed.");
            return IRongCoreEnum.CoreErrorCode.BIZ_ERROR_CLIENT_NOT_INIT.getValue();
        }
        return this.nativeObj.CancelRTCSignaling(requestId);
    }

    public void SetRTCRoomEventListener(NativeObject.RTCRoomEventListener listener) {
        if (!this.nativeObj.isSoLoadFinished()) {
            RLog.e(TAG, "Not call init, or so file load failed.");
        } else {
            this.nativeObj.SetRTCRoomEventListener(listener);
        }
    }

    private void detectNaviIfNeedByMesssage(Context context, final int error) {
        if (IRongCoreEnum.CoreErrorCode.REJECTED_BY_BLACKLIST.getValue() == error || IRongCoreEnum.CoreErrorCode.MSG_SEND_OVERFREQUENCY.getValue() == error || IRongCoreEnum.CoreErrorCode.RC_REQUEST_OVERFREQUENCY.getValue() == error || IRongCoreEnum.CoreErrorCode.NOT_IN_GROUP.getValue() == error || IRongCoreEnum.CoreErrorCode.FORBIDDEN_IN_GROUP.getValue() == error || IRongCoreEnum.CoreErrorCode.NOT_IN_CHATROOM.getValue() == error || IRongCoreEnum.CoreErrorCode.FORBIDDEN_IN_CHATROOM.getValue() == error || IRongCoreEnum.CoreErrorCode.KICKED_FROM_CHATROOM.getValue() == error || IRongCoreEnum.CoreErrorCode.RC_CHATROOM_NOT_EXIST.getValue() == error || IRongCoreEnum.CoreErrorCode.PARAMETER_ERROR.getValue() == error || IRongCoreEnum.CoreErrorCode.RC_SIGHT_MSG_DURATION_LIMIT_EXCEED.getValue() == error || IRongCoreEnum.CoreErrorCode.RC_GIF_MSG_SIZE_LIMIT_EXCEED.getValue() == error || IRongCoreEnum.CoreErrorCode.RC_MESSAGE_CANT_EXPAND.getValue() == error || IRongCoreEnum.CoreErrorCode.RC_MESSAGE_EXPAND_FAIL.getValue() == error || IRongCoreEnum.CoreErrorCode.RC_MSG_BLOCKED_SENSITIVE_WORD.getValue() == error || IRongCoreEnum.CoreErrorCode.RC_MSG_EXPANSION_SIZE_LIMIT_EXCEED.getValue() == error || IRongCoreEnum.CoreErrorCode.RC_MSG_REPLACED_SENSITIVE_WORD.getValue() == error || IRongCoreEnum.CoreErrorCode.RC_FILE_UPLOAD_FAILED.code == error) {
            return;
        }
        NetDetection.detectNavi(context, true, new NetDetection.DetectionCallback() { // from class: io.rong.imlib.NativeClient.129
            @Override // io.rong.imlib.navigation.NetDetection.DetectionCallback
            public void onError() {
            }

            @Override // io.rong.imlib.navigation.NetDetection.DetectionCallback
            public void onSuccess(String navi, String ip, String net2) {
                FwLog.write(2, 0, FwLog.LogTag.L_DETECT_MSG_S.getTag(), "code|navi|ip|net", Integer.valueOf(error), navi, ip, net2);
            }
        });
    }

    public NativeObject.MsgUidInfo getMessageUid(String targetId, int conversationType, String channelId, long startTime, long endTime, int limit) {
        if (!this.nativeObj.isSoLoadFinished()) {
            RLog.e(TAG, "Not call init, or so file load failed.");
            return null;
        }
        return this.nativeObj.GetMessageUid(targetId, conversationType, channelId, startTime, endTime, limit);
    }

    public IPCMessageInterceptor getMessageInterceptor() {
        return this.messageInterceptor;
    }

    public void setMessageInterceptor(IPCMessageInterceptor listener) {
        this.messageInterceptor = listener;
    }

    public void setHttpDownloadInterceptor(MediaDownloadEngine.HttpDownloadInterceptor interceptor) {
        MediaDownloadEngine.getInstance().setInterceptor(interceptor);
    }

    public void getUltraGroupChannelList(final String targetId, final int channelType, final IProgressResultCallback callback) {
        if (!this.nativeObj.isSoLoadFinished()) {
            RLog.e(TAG, "Not call init, or so file load failed.");
            handleProgressResultCallbackFailure(IRongCoreEnum.CoreErrorCode.BIZ_ERROR_CLIENT_NOT_INIT.getValue(), callback);
        } else {
            WorkThreadPool.getInstance().execute(new IAction() { // from class: io.rong.imlib.NativeClient.130
                @Override // io.rong.imlib.thread.IAction
                public void action() {
                    NativeObject.Conversation[] conversationArrGetUltraGroupChannelList;
                    try {
                        conversationArrGetUltraGroupChannelList = NativeClient.this.nativeObj.GetUltraGroupChannelList(targetId, channelType);
                    } catch (Exception e) {
                        RLog.e(NativeClient.TAG, "getUltraGroupChannelList Exception", e);
                        conversationArrGetUltraGroupChannelList = null;
                    }
                    NativeClient.this.handleProgressResultCallbackComplete(NativeClient.this.renderBatchConversationsFromNative(conversationArrGetUltraGroupChannelList), callback);
                }
            });
        }
    }

    public void setCheckDuplicateMessage(final boolean enableCheck) {
        if (!this.nativeObj.isSoLoadFinished()) {
            RLog.e(TAG, "Not call init, or so file load failed.");
        } else {
            ProtocolSingleThreadPool.getInstance().execute(new IAction() { // from class: io.rong.imlib.NativeClient.131
                @Override // io.rong.imlib.thread.IAction
                public void action() {
                    NativeClient.this.nativeObj.CheckDuplicateMessage(enableCheck);
                }
            });
        }
    }

    public enum BlacklistStatus {
        EXIT_BLACK_LIST(0),
        NOT_EXIT_BLACK_LIST(1);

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
            return NOT_EXIT_BLACK_LIST;
        }
    }

    private static class NativeClientHolder {
        private static final NativeClient client = new NativeClient();

        private NativeClientHolder() {
        }
    }

    private static class MessageExpansionHandle {
        private String extMsgExpansion;
        private final NativeObject.Message nativeMsg;
        private final long ts;
        private final Map<String, String> updateExpansion;
        private String updateStr;

        MessageExpansionHandle(NativeObject.Message nativeMsg, Map<String, String> updateExpansion, long ts) {
            this.nativeMsg = nativeMsg;
            this.updateExpansion = updateExpansion;
            this.ts = ts;
        }

        String getExtMsgExpansion() {
            return this.extMsgExpansion;
        }

        String getUpdateStr() {
            return this.updateStr;
        }

        MessageExpansionHandle invoke() throws JSONException {
            List<String> listMergeJson = JSONUtils.mergeJson(JSONUtils.mapTsCombineJson(this.updateExpansion, this.ts), this.nativeMsg.getExtMsg());
            if (listMergeJson != null && !listMergeJson.isEmpty()) {
                this.extMsgExpansion = listMergeJson.get(0);
                this.updateStr = listMergeJson.get(1);
            } else {
                this.extMsgExpansion = "";
                this.updateStr = "";
            }
            return this;
        }
    }

    private boolean setMessageDeliverTime(NativeObject.Message[] messageArray) {
        if (!this.nativeObj.isSoLoadFinished()) {
            RLog.e(TAG, "Not call init, or so file load failed.");
            return false;
        }
        return this.nativeObj.SetMessageDeliverTime(messageArray);
    }

    public void getPrivateMessageDeliverTime(final String channelId, final String uid, final IResultCallback<Long> callback) {
        if (!this.nativeObj.isSoLoadFinished()) {
            RLog.e(TAG, "Not call init, or so file load failed.");
            if (callback != null) {
                callback.onError(IRongCoreEnum.CoreErrorCode.BIZ_ERROR_CLIENT_NOT_INIT.getValue());
                return;
            }
            return;
        }
        WorkThreadPool.getInstance().execute(new IAction() { // from class: io.rong.imlib.NativeClient.132
            @Override // io.rong.imlib.thread.IAction
            public void action() {
                NativeClient.this.nativeObj.GetPrivateMessageDeliverList(channelId, uid, new NativeObject.ChatroomInfoListener() { // from class: io.rong.imlib.NativeClient.132.1
                    @Override // io.rong.imlib.NativeObject.ChatroomInfoListener
                    public void OnSuccess(int members, NativeObject.UserInfo[] users) {
                        if (users == null || users.length == 0) {
                            if (callback != null) {
                                callback.onError(IRongCoreEnum.CoreErrorCode.PARAMETER_ERROR.getValue());
                            }
                        } else if (callback != null) {
                            callback.onSuccess(Long.valueOf(users[0].getJoinTime()));
                        }
                    }

                    @Override // io.rong.imlib.NativeObject.ChatroomInfoListener
                    public void OnError(int status) {
                        if (callback != null) {
                            callback.onError(status);
                        }
                    }
                });
            }
        });
    }

    public void getGroupMessageDeliverList(final String groupId, final String channelId, final String msgUId, final IResultCallbackEx<Integer, NativeObject.UserInfo[]> callback) {
        if (!this.nativeObj.isSoLoadFinished()) {
            RLog.e(TAG, "Not call init, or so file load failed.");
            if (callback != null) {
                callback.onError(IRongCoreEnum.CoreErrorCode.BIZ_ERROR_CLIENT_NOT_INIT.getValue());
                return;
            }
            return;
        }
        WorkThreadPool.getInstance().execute(new IAction() { // from class: io.rong.imlib.NativeClient.133
            @Override // io.rong.imlib.thread.IAction
            public void action() {
                NativeClient.this.nativeObj.GetGroupMessageDeliverList(groupId, channelId, msgUId, new NativeObject.ChatroomInfoListener() { // from class: io.rong.imlib.NativeClient.133.1
                    @Override // io.rong.imlib.NativeObject.ChatroomInfoListener
                    public void OnSuccess(int members, NativeObject.UserInfo[] users) {
                        if (callback != null) {
                            callback.onSuccess(Integer.valueOf(members), users);
                        }
                    }

                    @Override // io.rong.imlib.NativeObject.ChatroomInfoListener
                    public void OnError(int status) {
                        if (callback != null) {
                            callback.onError(status);
                        }
                    }
                });
            }
        });
    }

    public void setMessageDeliverListener(IMessageDeliverListener listener) {
        if (listener == null) {
            return;
        }
        this.messageDeliverListener = listener;
    }

    public long getMessageDeliverTime(String msgUid) {
        if (!this.nativeObj.isSoLoadFinished()) {
            RLog.e(TAG, "Not call init, or so file load failed.");
            return 0L;
        }
        return this.nativeObj.GetMessageDeliverTime(msgUid);
    }

    public void syncUltraGroupReadStatus(final String targetId, String channelId, final long timestamp, final OperationCallback callback) {
        final long jCurrentTimeMillis = System.currentTimeMillis();
        FwLog.debug(FwLog.LogTag.L_SYNC_UG_READ_STATUS_T, FwLog.param("session", Long.valueOf(jCurrentTimeMillis)).add("targetId", targetId).add("channelId", channelId).add("timestamp", Long.valueOf(timestamp)));
        if (!this.nativeObj.isSoLoadFinished()) {
            RLog.e(TAG, "Not call init, or so file load failed.");
            FwLog.debug(FwLog.LogTag.L_SYNC_UG_READ_STATUS_R, FwLog.param("session", Long.valueOf(jCurrentTimeMillis)).add("error", Integer.valueOf(IRongCoreEnum.CoreErrorCode.BIZ_ERROR_CLIENT_NOT_INIT.getValue())));
            if (callback != null) {
                callback.onError(IRongCoreEnum.CoreErrorCode.BIZ_ERROR_CLIENT_NOT_INIT.getValue());
                return;
            }
            return;
        }
        final String strDefaultUltraGroupChannelID = LibParamsVerify.defaultUltraGroupChannelID(channelId);
        ProtocolSingleThreadPool.getInstance().execute(new IAction() { // from class: io.rong.imlib.NativeClient.134
            @Override // io.rong.imlib.thread.IAction
            public void action() {
                NativeClient.this.nativeObj.SetReadTimestamp(targetId, Conversation.ConversationType.ULTRA_GROUP.getValue(), timestamp, new NativeObject.PublishAckListener() { // from class: io.rong.imlib.NativeClient.134.1
                    @Override // io.rong.imlib.NativeObject.PublishAckListener
                    public void operationComplete(int code, String msgUId, long sendTime) {
                        FwLog.debug(FwLog.LogTag.L_SYNC_UG_READ_STATUS_R, FwLog.param("session", Long.valueOf(jCurrentTimeMillis)).add(o.c, Integer.valueOf(code)));
                        if (callback != null) {
                            if (code == 0) {
                                callback.onSuccess();
                            } else {
                                callback.onError(code);
                            }
                        }
                    }
                }, strDefaultUltraGroupChannelID);
            }
        });
    }

    public void sendUltraGroupTypingStatus(final String targetId, String channelId, final int operateType, final OperationCallback callback) {
        if (!this.nativeObj.isSoLoadFinished()) {
            RLog.e(TAG, "Not call init, or so file load failed.");
            if (callback != null) {
                callback.onError(IRongCoreEnum.CoreErrorCode.BIZ_ERROR_CLIENT_NOT_INIT.getValue());
                return;
            }
            return;
        }
        final String strDefaultUltraGroupChannelID = LibParamsVerify.defaultUltraGroupChannelID(channelId);
        ProtocolSingleThreadPool.getInstance().execute(new IAction() { // from class: io.rong.imlib.NativeClient.135
            @Override // io.rong.imlib.thread.IAction
            public void action() {
                NativeClient.this.nativeObj.SendUltraGroupOperateStatus(targetId, operateType, new NativeObject.PublishAckListener() { // from class: io.rong.imlib.NativeClient.135.1
                    @Override // io.rong.imlib.NativeObject.PublishAckListener
                    public void operationComplete(int code, String msgUId, long sendTime) {
                        if (callback != null) {
                            if (code == 0) {
                                callback.onSuccess();
                            } else {
                                callback.onError(code);
                            }
                        }
                    }
                }, strDefaultUltraGroupChannelID);
            }
        });
    }

    public void getUltraGroupMentionCount(final String targetId, final IIntegerCallback callback) {
        if (!this.nativeObj.isSoLoadFinished()) {
            RLog.e(TAG, "Not call init, or so file load failed.");
            handleIntegerCallbackFailure(IRongCoreEnum.CoreErrorCode.BIZ_ERROR_CLIENT_NOT_INIT.getValue(), callback);
        } else {
            WorkThreadPool.getInstance().execute(new IAction() { // from class: io.rong.imlib.NativeClient.136
                @Override // io.rong.imlib.thread.IAction
                public void action() {
                    NativeClient.this.handleIntegerCallbackComplete(NativeClient.this.nativeObj.GetUltraGroupMentionCount(targetId), callback);
                }
            });
        }
    }

    public void deleteUltraGroupMessagesForAllChannel(final String targetId, final long timestamp, final IBooleanCallback callback) {
        if (!this.nativeObj.isSoLoadFinished()) {
            RLog.e(TAG, "Not call init, or so file load failed.");
            handleBooleanCallbackFailure(IRongCoreEnum.CoreErrorCode.BIZ_ERROR_CLIENT_NOT_INIT.getValue(), callback);
        } else {
            ProtocolSingleThreadPool.getInstance().execute(new IAction() { // from class: io.rong.imlib.NativeClient.137
                @Override // io.rong.imlib.thread.IAction
                public void action() {
                    NativeClient.this.handleBooleanCallbackComplete(NativeClient.this.nativeObj.CleanUltraGroupHistoryMessages(targetId, timestamp), callback);
                }
            });
        }
    }

    public void deleteUltraGroupMessages(final String targetId, final String channelId, final long timestamp, final IBooleanCallback callback) {
        if (!this.nativeObj.isSoLoadFinished()) {
            RLog.e(TAG, "Not call init, or so file load failed.");
            handleBooleanCallbackFailure(IRongCoreEnum.CoreErrorCode.BIZ_ERROR_CLIENT_NOT_INIT.getValue(), callback);
        } else {
            final String strDefaultUltraGroupChannelID = LibParamsVerify.defaultUltraGroupChannelID(channelId);
            ProtocolSingleThreadPool.getInstance().execute(new IAction() { // from class: io.rong.imlib.NativeClient.138
                @Override // io.rong.imlib.thread.IAction
                public void action() {
                    NativeClient.this.handleBooleanCallbackComplete(NativeClient.this.nativeObj.CleanHistoryMessages(Conversation.ConversationType.ULTRA_GROUP.getValue(), targetId, timestamp, strDefaultUltraGroupChannelID), callback);
                }
            });
        }
    }

    public void deleteRemoteUltraGroupMessages(final String targetId, final String channelId, final long timestamp, final OperationCallback callback) {
        if (!this.nativeObj.isSoLoadFinished()) {
            RLog.e(TAG, "Not call init, or so file load failed.");
            if (callback != null) {
                callback.onError(IRongCoreEnum.CoreErrorCode.BIZ_ERROR_CLIENT_NOT_INIT.getValue());
                return;
            }
            return;
        }
        final String strDefaultUltraGroupChannelID = LibParamsVerify.defaultUltraGroupChannelID(channelId);
        ProtocolSingleThreadPool.getInstance().execute(new IAction() { // from class: io.rong.imlib.NativeClient.139
            @Override // io.rong.imlib.thread.IAction
            public void action() {
                NativeClient.this.nativeObj.CleanRemoteHistoryMessage(Conversation.ConversationType.ULTRA_GROUP.getValue(), targetId, timestamp, new NativeObject.PublishAckListener() { // from class: io.rong.imlib.NativeClient.139.1
                    @Override // io.rong.imlib.NativeObject.PublishAckListener
                    public void operationComplete(int opStatus, String msg_uid, long timestamp2) {
                        if (callback == null) {
                            return;
                        }
                        if (opStatus == 0) {
                            callback.onSuccess();
                        } else {
                            callback.onError(opStatus);
                        }
                    }
                }, strDefaultUltraGroupChannelID);
            }
        });
    }

    public void modifyUltraGroupMessage(final String uid, final byte[] messageContent, final List<String> searchableWord, final OperationCallback callback) {
        final long jCurrentTimeMillis = System.currentTimeMillis();
        FwLog.debug(FwLog.LogTag.L_MODIFY_UG_MSG_T, FwLog.param("session", Long.valueOf(jCurrentTimeMillis)).add("msgUid", uid));
        if (!this.nativeObj.isSoLoadFinished()) {
            RLog.e(TAG, "Not call init, or so file load failed.");
            FwLog.debug(FwLog.LogTag.L_MODIFY_UG_MSG_R, FwLog.param("session", Long.valueOf(jCurrentTimeMillis)).add("error", Integer.valueOf(IRongCoreEnum.CoreErrorCode.BIZ_ERROR_CLIENT_NOT_INIT.getValue())));
            if (callback != null) {
                callback.onError(IRongCoreEnum.CoreErrorCode.BIZ_ERROR_CLIENT_NOT_INIT.getValue());
                return;
            }
            return;
        }
        if (TextUtils.isEmpty(uid)) {
            FwLog.debug(FwLog.LogTag.L_MODIFY_UG_MSG_R, FwLog.param("session", Long.valueOf(jCurrentTimeMillis)).add("error", Integer.valueOf(IRongCoreEnum.CoreErrorCode.RC_INVALID_PARAMETER_MESSAGE_UID.getValue())));
            if (callback != null) {
                callback.onError(IRongCoreEnum.CoreErrorCode.RC_INVALID_PARAMETER_MESSAGE_UID.code);
                return;
            }
            return;
        }
        if (messageContent == null || messageContent.length == 0) {
            FwLog.debug(FwLog.LogTag.L_MODIFY_UG_MSG_R, FwLog.param("session", Long.valueOf(jCurrentTimeMillis)).add("error", Integer.valueOf(IRongCoreEnum.CoreErrorCode.RC_INVALID_PARAMETER_MESSAGE_CONTENT.getValue())));
            if (callback != null) {
                callback.onError(IRongCoreEnum.CoreErrorCode.RC_INVALID_PARAMETER_MESSAGE_CONTENT.code);
                return;
            }
            return;
        }
        final Message messageByUid = getMessageByUid(uid);
        if (messageByUid == null || !messageByUid.getConversationType().equals(Conversation.ConversationType.ULTRA_GROUP)) {
            FwLog.debug(FwLog.LogTag.L_MODIFY_UG_MSG_R, FwLog.param("session", Long.valueOf(jCurrentTimeMillis)).add("error", Integer.valueOf(IRongCoreEnum.CoreErrorCode.RC_MESSAGE_EXPAND_CONVERSATION_TYPE_NOT_MATCH.getValue())));
            if (callback != null) {
                callback.onError(IRongCoreEnum.CoreErrorCode.RC_MESSAGE_EXPAND_CONVERSATION_TYPE_NOT_MATCH.code);
                return;
            }
            return;
        }
        final String str = new String(messageContent, StandardCharsets.UTF_8);
        final String searchableWordString = getSearchableWordString(searchableWord);
        ProtocolSingleThreadPool.getInstance().execute(new IAction() { // from class: io.rong.imlib.NativeClient.140
            @Override // io.rong.imlib.thread.IAction
            public void action() {
                NativeClient.this.nativeObj.ModifyUltraGroupMessage(messageByUid.getTargetId(), uid, messageByUid.getSentTime(), str, searchableWordString, new NativeObject.PublishAckListener() { // from class: io.rong.imlib.NativeClient.140.1
                    @Override // io.rong.imlib.NativeObject.PublishAckListener
                    public void operationComplete(int opStatus, String msg_uid, long timestamp) {
                        FwLog.debug(FwLog.LogTag.L_MODIFY_UG_MSG_R, FwLog.param("session", Long.valueOf(jCurrentTimeMillis)).add(o.c, Boolean.valueOf(opStatus == 0)));
                        if (callback == null) {
                            return;
                        }
                        if (opStatus == 0) {
                            callback.onSuccess();
                        } else {
                            callback.onError(opStatus);
                        }
                    }
                }, messageByUid.getChannelId());
            }
        });
    }

    public void getBatchRemoteUltraGroupMessages(final List<Message> msgList, final GetBatchRemoteUltraGroupMessageCallback callback) {
        boolean z;
        final long jCurrentTimeMillis = System.currentTimeMillis();
        FwLog.debug(FwLog.LogTag.L_GET_BATCH_REMOTE_UG_MSG_T, FwLog.param("session", Long.valueOf(jCurrentTimeMillis)));
        if (!this.nativeObj.isSoLoadFinished()) {
            RLog.e(TAG, "Not call init, or so file load failed.");
            FwLog.debug(FwLog.LogTag.L_GET_BATCH_REMOTE_UG_MSG_R, FwLog.param("session", Long.valueOf(jCurrentTimeMillis)).add("error", Integer.valueOf(IRongCoreEnum.CoreErrorCode.BIZ_ERROR_CLIENT_NOT_INIT.getValue())));
            if (callback != null) {
                callback.onError(IRongCoreEnum.CoreErrorCode.BIZ_ERROR_CLIENT_NOT_INIT.getValue());
                return;
            }
            return;
        }
        if (msgList == null || msgList.isEmpty()) {
            FwLog.debug(FwLog.LogTag.L_GET_BATCH_REMOTE_UG_MSG_R, FwLog.param("session", Long.valueOf(jCurrentTimeMillis)).add("error", Integer.valueOf(IRongCoreEnum.CoreErrorCode.RC_INVALID_PARAMETER_MESSAGE_LIST.getValue())));
            if (callback != null) {
                callback.onError(IRongCoreEnum.CoreErrorCode.RC_INVALID_PARAMETER_MESSAGE_LIST.code);
                return;
            }
            return;
        }
        if (msgList.size() > 20) {
            FwLog.debug(FwLog.LogTag.L_GET_BATCH_REMOTE_UG_MSG_R, FwLog.param("session", Long.valueOf(jCurrentTimeMillis)).add("error", Integer.valueOf(IRongCoreEnum.CoreErrorCode.RC_INVALID_PARAMETER_MESSAGE_LIST.getValue())));
            if (callback != null) {
                callback.onError(IRongCoreEnum.CoreErrorCode.RC_INVALID_PARAMETER_MESSAGE_LIST.code);
                return;
            }
            return;
        }
        String targetId = msgList.get(0).getTargetId();
        final ArrayList arrayList = new ArrayList();
        final ArrayList arrayList2 = new ArrayList();
        for (Message message : msgList) {
            if (message == null || !message.getTargetId().equals(targetId) || !Conversation.ConversationType.ULTRA_GROUP.equals(message.getConversationType())) {
                z = false;
                break;
            }
        }
        z = true;
        if (!z) {
            FwLog.debug(FwLog.LogTag.L_GET_BATCH_REMOTE_UG_MSG_R, FwLog.param("session", Long.valueOf(jCurrentTimeMillis)).add("error", Integer.valueOf(IRongCoreEnum.CoreErrorCode.RC_INVALID_PARAMETER_MESSAGE_LIST.getValue())));
            if (callback != null) {
                callback.onError(IRongCoreEnum.CoreErrorCode.RC_INVALID_PARAMETER_MESSAGE_LIST.code);
                return;
            }
            return;
        }
        for (Message message2 : msgList) {
            if (message2.getUId() == null || message2.getSentTime() <= 0) {
                arrayList.add(message2);
            } else {
                arrayList2.add(message2);
            }
        }
        if (arrayList2.isEmpty()) {
            FwLog.debug(FwLog.LogTag.L_GET_BATCH_REMOTE_UG_MSG_R, FwLog.param("session", Long.valueOf(jCurrentTimeMillis)).add("error", Integer.valueOf(IRongCoreEnum.CoreErrorCode.RC_INVALID_PARAMETER_MESSAGE_UID.getValue())));
            if (callback != null) {
                callback.onError(IRongCoreEnum.CoreErrorCode.RC_INVALID_PARAMETER_MESSAGE_UID.code);
                return;
            }
            return;
        }
        final String targetId2 = msgList.get(0).getTargetId();
        final int value = msgList.get(0).getConversationType().getValue();
        final String[] strArr = new String[arrayList2.size()];
        final String[] strArr2 = new String[arrayList2.size()];
        final long[] jArr = new long[arrayList2.size()];
        for (int i = 0; i < arrayList2.size(); i++) {
            strArr[i] = ((Message) arrayList2.get(i)).getUId();
            strArr2[i] = LibParamsVerify.defaultChannelID((Message) arrayList2.get(i));
            jArr[i] = ((Message) arrayList2.get(i)).getSentTime();
        }
        WorkThreadPool.getInstance().execute(new IAction() { // from class: io.rong.imlib.NativeClient.141
            @Override // io.rong.imlib.thread.IAction
            public void action() {
                NativeClient.this.nativeObj.LoadHistoryMessageByUids(targetId2, value, strArr, strArr2, jArr, new NativeObject.UidsHistoryMessageListener() { // from class: io.rong.imlib.NativeClient.141.1
                    @Override // io.rong.imlib.NativeObject.UidsHistoryMessageListener
                    public void onReceived(NativeObject.Message[] messages) {
                        if (messages != null && messages.length != 0) {
                            List<Message> listConvertMsgFromNativeMessage = NativeClient.this.convertMsgFromNativeMessage(messages);
                            Iterator it = arrayList2.iterator();
                            while (true) {
                                if (!it.hasNext()) {
                                    break;
                                }
                                Message message3 = (Message) it.next();
                                Iterator<Message> it2 = listConvertMsgFromNativeMessage.iterator();
                                while (true) {
                                    if (!it2.hasNext()) {
                                        break;
                                    } else if (it2.next().getUId().equals(message3.getUId())) {
                                        i = 1;
                                        break;
                                    }
                                }
                                if (i == 0) {
                                    arrayList.add(message3);
                                }
                            }
                            FwLog.debug(FwLog.LogTag.L_GET_BATCH_REMOTE_UG_MSG_R, FwLog.param("session", Long.valueOf(jCurrentTimeMillis)).add("matched", Integer.valueOf(listConvertMsgFromNativeMessage.size())).add("nomatched", Integer.valueOf(arrayList != null ? arrayList.size() : 0)).add("list", ChannelClientImpl.createLogMsgFromMessageList(listConvertMsgFromNativeMessage)));
                            if (callback != null) {
                                callback.onSuccess(listConvertMsgFromNativeMessage, arrayList);
                                return;
                            }
                            return;
                        }
                        if (callback != null) {
                            callback.onSuccess(Collections.emptyList(), msgList);
                        }
                    }

                    @Override // io.rong.imlib.NativeObject.UidsHistoryMessageListener
                    public void onError(int code) {
                        if (callback != null) {
                            callback.onError(code);
                        }
                    }
                });
            }
        });
    }

    public void getConversationListForAllChannel(final int conversationType, final String targetId, final IProgressResultCallback callback) {
        final long jCurrentTimeMillis = System.currentTimeMillis();
        FwLog.debug(FwLog.LogTag.L_GET_ALL_CHANNEL_CONVERSATION_T, FwLog.param("session", Long.valueOf(jCurrentTimeMillis)).add("conversationType", Integer.valueOf(conversationType)).add("targetId", targetId));
        if (!this.nativeObj.isSoLoadFinished()) {
            RLog.e(TAG, "Not call init, or so file load failed.");
            FwLog.debug(FwLog.LogTag.L_GET_ALL_CHANNEL_CONVERSATION_R, FwLog.param("session", Long.valueOf(jCurrentTimeMillis)).add("error", Integer.valueOf(IRongCoreEnum.CoreErrorCode.BIZ_ERROR_CLIENT_NOT_INIT.getValue())));
            handleProgressResultCallbackFailure(IRongCoreEnum.CoreErrorCode.BIZ_ERROR_CLIENT_NOT_INIT.getValue(), callback);
            return;
        }
        WorkThreadPool.getInstance().execute(new IAction() { // from class: io.rong.imlib.NativeClient.142
            @Override // io.rong.imlib.thread.IAction
            public void action() {
                NativeObject.Conversation[] conversationArrGetConversations;
                try {
                    NativeObject.ConversationQueryParam conversationQueryParam = new NativeObject.ConversationQueryParam();
                    conversationQueryParam.setConversationType(conversationType);
                    conversationQueryParam.setTargetId(targetId);
                    conversationQueryParam.setChannelIdValid(false);
                    conversationArrGetConversations = NativeClient.this.nativeObj.GetConversations(new NativeObject.ConversationQueryParam[]{conversationQueryParam});
                } catch (Exception e) {
                    RLog.e(NativeClient.TAG, "getConversationListForAllChannel Exception", e);
                    conversationArrGetConversations = null;
                }
                List listRenderBatchConversationsFromNative = NativeClient.this.renderBatchConversationsFromNative(conversationArrGetConversations);
                FwLog.debug(FwLog.LogTag.L_GET_ALL_CHANNEL_CONVERSATION_R, FwLog.param("session", Long.valueOf(jCurrentTimeMillis)).add("size", Integer.valueOf(listRenderBatchConversationsFromNative.size())));
                NativeClient.this.handleProgressResultCallbackComplete(listRenderBatchConversationsFromNative, callback);
            }
        });
    }

    public void removeUltraGroupMessageExpansion(final List<String> keyArray, final String messageUId, final OperationCallback callback) {
        if (!this.nativeObj.isSoLoadFinished()) {
            RLog.e(TAG, "Not call init, or so file load failed.");
            if (callback != null) {
                callback.onError(IRongCoreEnum.CoreErrorCode.BIZ_ERROR_CLIENT_NOT_INIT.getValue());
                return;
            }
            return;
        }
        int iErrorCodeForMessageUid = errorCodeForMessageUid(messageUId);
        if (iErrorCodeForMessageUid != 0) {
            if (callback != null) {
                callback.onError(iErrorCodeForMessageUid);
            }
        } else {
            final Message messageByUid = getMessageByUid(messageUId);
            if (removeUltraGroupMessageExpansionInvalid(callback, messageByUid)) {
                return;
            }
            final String str = new String(MessageExpansionMessage.obtain(messageUId, keyArray).encode(), StandardCharsets.UTF_8);
            ProtocolSingleThreadPool.getInstance().execute(new IAction() { // from class: io.rong.imlib.NativeClient.143
                @Override // io.rong.imlib.thread.IAction
                public void action() {
                    NativeClient.this.nativeObj.UpdateUltraGroupMessageExpansion(messageByUid.getTargetId(), messageUId, messageByUid.getSentTime(), str, new NativeObject.PublishAckListener() { // from class: io.rong.imlib.NativeClient.143.1
                        @Override // io.rong.imlib.NativeObject.PublishAckListener
                        public void operationComplete(int code, String msgUId, long sendTime) throws JSONException {
                            NativeObject.Message messageGetMessageByUId = NativeClient.this.nativeObj.GetMessageByUId(messageByUid.getUId());
                            if (messageGetMessageByUId == null) {
                                return;
                            }
                            NativeClient.this.setMessageExpansion(messageByUid.getTargetId(), messageByUid.getConversationType().getValue(), messageByUid.getChannelId(), messageUId, JSONUtils.exMapToJson((HashMap) JSONUtils.removeKeysInExpansionEx(keyArray, JSONUtils.jsonToExpansionEx(messageGetMessageByUId.getExtMsg())).get(0)));
                            if (callback != null) {
                                if (code == 0) {
                                    callback.onSuccess();
                                } else {
                                    callback.onError(IRongCoreEnum.CoreErrorCode.RC_MESSAGE_EXPAND_FAIL.getValue());
                                }
                            }
                        }
                    }, messageByUid.getChannelId());
                }
            });
        }
    }

    private boolean removeUltraGroupMessageExpansionInvalid(OperationCallback callback, Message originMsg) {
        if (originMsg == null) {
            if (callback != null) {
                callback.onError(IRongCoreEnum.CoreErrorCode.RC_ORIGINAL_MESSAGE_NOT_EXIST.getValue());
            }
            return true;
        }
        if (!originMsg.isCanIncludeExpansion()) {
            if (callback != null) {
                callback.onError(IRongCoreEnum.CoreErrorCode.RC_ORIGINAL_MESSAGE_CANT_EXPAND.getValue());
            }
            return true;
        }
        if (Conversation.ConversationType.ULTRA_GROUP.equals(originMsg.getConversationType())) {
            return false;
        }
        if (callback != null) {
            RLog.e(TAG, "only ultra group support expansion");
            callback.onError(IRongCoreEnum.CoreErrorCode.RC_MESSAGE_CANT_EXPAND.getValue());
        }
        return true;
    }

    public void updateUltraGroupMessageExpansion(final Map expansion, final String messageUId, final OperationCallback callback) {
        final long jCurrentTimeMillis = System.currentTimeMillis();
        FwLog.debug(FwLog.LogTag.L_UPDATE_UG_MSG_EX_T, FwLog.param("session", Long.valueOf(jCurrentTimeMillis)).add("messageUId", messageUId));
        if (!this.nativeObj.isSoLoadFinished()) {
            RLog.e(TAG, "Not call init, or so file load failed.");
            FwLog.debug(FwLog.LogTag.L_UPDATE_UG_MSG_EX_R, FwLog.param("session", Long.valueOf(jCurrentTimeMillis)).add("error", Integer.valueOf(IRongCoreEnum.CoreErrorCode.BIZ_ERROR_CLIENT_NOT_INIT.getValue())));
            if (callback != null) {
                callback.onError(IRongCoreEnum.CoreErrorCode.BIZ_ERROR_CLIENT_NOT_INIT.getValue());
                return;
            }
            return;
        }
        int iErrorCodeForMessageUid = errorCodeForMessageUid(messageUId);
        if (iErrorCodeForMessageUid != 0) {
            FwLog.debug(FwLog.LogTag.L_UPDATE_UG_MSG_EX_R, FwLog.param("session", Long.valueOf(jCurrentTimeMillis)).add("error", Integer.valueOf(iErrorCodeForMessageUid)));
            if (callback != null) {
                callback.onError(iErrorCodeForMessageUid);
                return;
            }
            return;
        }
        final NativeObject.Message messageGetMessageByUId = this.nativeObj.GetMessageByUId(messageUId);
        final Message messageByUid = getMessageByUid(messageUId);
        int iInvalid = invalid(expansion, callback, messageGetMessageByUId, messageByUid);
        if (iInvalid != 0) {
            FwLog.debug(FwLog.LogTag.L_UPDATE_UG_MSG_EX_R, FwLog.param("session", Long.valueOf(jCurrentTimeMillis)).add("error", Integer.valueOf(iInvalid)));
        } else {
            final String str = new String(MessageExpansionMessage.obtain(messageUId, (Map<String, String>) expansion).encode(), StandardCharsets.UTF_8);
            ProtocolSingleThreadPool.getInstance().execute(new IAction() { // from class: io.rong.imlib.NativeClient.144
                @Override // io.rong.imlib.thread.IAction
                public void action() {
                    NativeClient.this.nativeObj.UpdateUltraGroupMessageExpansion(messageByUid.getTargetId(), messageUId, messageByUid.getSentTime(), str, new NativeObject.PublishAckListener() { // from class: io.rong.imlib.NativeClient.144.1
                        @Override // io.rong.imlib.NativeObject.PublishAckListener
                        public void operationComplete(int code, String msgUId, long sendTime) {
                            NativeClient.this.setMessageExpansion(messageByUid.getTargetId(), messageByUid.getConversationType().getValue(), messageByUid.getChannelId(), messageUId, NativeClient.this.getMessageExpansion(messageByUid, expansion, messageGetMessageByUId != null ? messageGetMessageByUId.getExtMsg() : ""));
                            FwLog.debug(FwLog.LogTag.L_UPDATE_UG_MSG_EX_R, FwLog.param("session", Long.valueOf(jCurrentTimeMillis)).add(o.c, Integer.valueOf(code)));
                            if (callback != null) {
                                if (code == 0) {
                                    callback.onSuccess();
                                } else {
                                    callback.onError(IRongCoreEnum.CoreErrorCode.RC_MESSAGE_EXPAND_FAIL.getValue());
                                }
                            }
                        }
                    }, messageByUid.getChannelId());
                }
            });
        }
    }

    private int invalid(Map expansion, OperationCallback callback, NativeObject.Message nativeMsg, Message originMsg) {
        if (originMsg == null) {
            if (callback != null) {
                callback.onError(IRongCoreEnum.CoreErrorCode.RC_ORIGINAL_MESSAGE_NOT_EXIST.getValue());
            }
            return IRongCoreEnum.CoreErrorCode.RC_ORIGINAL_MESSAGE_NOT_EXIST.getValue();
        }
        if (!originMsg.isCanIncludeExpansion()) {
            if (callback != null) {
                callback.onError(IRongCoreEnum.CoreErrorCode.RC_ORIGINAL_MESSAGE_CANT_EXPAND.getValue());
            }
            return IRongCoreEnum.CoreErrorCode.RC_ORIGINAL_MESSAGE_CANT_EXPAND.getValue();
        }
        if (!Conversation.ConversationType.ULTRA_GROUP.equals(originMsg.getConversationType())) {
            if (callback != null) {
                RLog.e(TAG, "only ultra group support expansion");
                callback.onError(IRongCoreEnum.CoreErrorCode.RC_MESSAGE_EXPAND_CONVERSATION_TYPE_NOT_MATCH.getValue());
            }
            return IRongCoreEnum.CoreErrorCode.RC_MESSAGE_EXPAND_CONVERSATION_TYPE_NOT_MATCH.getValue();
        }
        if (!judgeExpansionExceedLimit(expansion, nativeMsg)) {
            return 0;
        }
        if (callback != null) {
            callback.onError(IRongCoreEnum.CoreErrorCode.RC_MSG_EXPANSION_SIZE_LIMIT_EXCEED.getValue());
        }
        return IRongCoreEnum.CoreErrorCode.RC_MSG_EXPANSION_SIZE_LIMIT_EXCEED.getValue();
    }

    public void getUltraGroupConversationList(final IProgressResultCallback callback) {
        if (!this.nativeObj.isSoLoadFinished()) {
            RLog.e(TAG, "Not call init, or so file load failed.");
            handleProgressResultCallbackFailure(IRongCoreEnum.CoreErrorCode.BIZ_ERROR_CLIENT_NOT_INIT.getValue(), callback);
        } else {
            WorkThreadPool.getInstance().execute(new IAction() { // from class: io.rong.imlib.NativeClient.145
                @Override // io.rong.imlib.thread.IAction
                public void action() {
                    NativeObject.Conversation[] conversationArrGetUltraGroupConversationListForAllChannel = null;
                    try {
                        long jElapsedRealtime = SystemClock.elapsedRealtime();
                        conversationArrGetUltraGroupConversationListForAllChannel = NativeClient.this.nativeObj.GetUltraGroupConversationListForAllChannel();
                        StatsDataManager.getInstance().recordMethodCall(true, getClass().getName() + "." + Thread.currentThread().getStackTrace()[1].getMethodName(), (int) (SystemClock.elapsedRealtime() - jElapsedRealtime));
                    } catch (Exception e) {
                        RLog.e(NativeClient.TAG, "getConversationList Exception", e);
                    }
                    NativeClient.this.handleProgressResultCallbackComplete(NativeClient.this.renderBatchConversationsFromNative(conversationArrGetUltraGroupConversationListForAllChannel), callback);
                }
            });
        }
    }

    public NativeObject.TranslationInfo getTranslationInfo(int messageId, String language) {
        if (!this.nativeObj.isSoLoadFinished()) {
            RLog.e(TAG, "Not call init, or so file load failed.");
            return null;
        }
        try {
            long j = messageId;
            NativeObject.TranslationInfo translationInfoGetTranslation = this.nativeObj.GetTranslation(j);
            if (translationInfoGetTranslation == null) {
                return null;
            }
            if (TextUtils.equals(language, translationInfoGetTranslation.getTargetLanguage())) {
                return translationInfoGetTranslation;
            }
            this.nativeObj.DeleteTranslation(j);
            return null;
        } catch (RongRuntimeException e) {
            e.printStackTrace();
            return null;
        }
    }

    public void saveMessageTranslation(final int message, final String content, final String targetLanguage) {
        if (!this.nativeObj.isSoLoadFinished()) {
            RLog.e(TAG, "Not call init, or so file load failed.");
        } else {
            ProtocolSingleThreadPool.getInstance().execute(new IAction() { // from class: io.rong.imlib.NativeClient.146
                @Override // io.rong.imlib.thread.IAction
                public void action() {
                    try {
                        NativeClient.this.nativeObj.SaveTranslation(message, content, targetLanguage);
                    } catch (RongRuntimeException e) {
                        e.printStackTrace();
                    }
                }
            });
        }
    }

    public boolean isSupportTranslation() {
        return NavigationCacheHelper.isTranslationEnable(mContext);
    }

    public String getAiAddress() {
        return NavigationCacheHelper.getAIAddress(mContext);
    }

    public String getStreamServer() {
        return NavigationCacheHelper.getStreamServer(mContext);
    }

    public boolean isOpenSessionConversation() {
        return (NavigationCacheHelper.getSessionMode(mContext) & 1) == 1;
    }

    public void getConversationChannelNotificationLevel(final Conversation.ConversationType conversationType, final String targetId, String channelId, final IResultCallback<Integer> callback) {
        if (!this.nativeObj.isSoLoadFinished()) {
            RLog.e(TAG, "Not call init, or so file load failed.");
            if (callback != null) {
                callback.onError(IRongCoreEnum.CoreErrorCode.BIZ_ERROR_CLIENT_NOT_INIT.getValue());
                return;
            }
            return;
        }
        int iErrorCodeForTypeAndTargetId = errorCodeForTypeAndTargetId(conversationType, targetId);
        if (iErrorCodeForTypeAndTargetId == 0) {
            final String strDefaultChannelID = LibParamsVerify.defaultChannelID(conversationType, channelId);
            WorkThreadPool.getInstance().execute(new IAction() { // from class: io.rong.imlib.NativeClient.147
                @Override // io.rong.imlib.thread.IAction
                public void action() {
                    int iGetBlockPushLevel = NativeClient.this.nativeObj.GetBlockPushLevel(targetId, conversationType.getValue(), strDefaultChannelID);
                    IResultCallback iResultCallback = callback;
                    if (iResultCallback != null) {
                        iResultCallback.onSuccess(Integer.valueOf(iGetBlockPushLevel));
                    }
                }
            });
        } else if (callback != null) {
            callback.onError(iErrorCodeForTypeAndTargetId);
        }
    }

    public void setConversationNotificationLevel(Conversation.ConversationType conversationType, String targetId, final int level, final OperationCallback callback) {
        if (!this.nativeObj.isSoLoadFinished()) {
            RLog.e(TAG, "Not call init, or so file load failed.");
            if (callback != null) {
                callback.onError(IRongCoreEnum.CoreErrorCode.BIZ_ERROR_CLIENT_NOT_INIT.getValue());
                return;
            }
            return;
        }
        int iErrorCodeForTypeAndTargetId = errorCodeForTypeAndTargetId(conversationType, targetId);
        if (iErrorCodeForTypeAndTargetId == 0) {
            ProtocolSingleThreadPool.getInstance().execute(new AnonymousClass148(targetId, conversationType, level, callback, LibParamsVerify.defaultChannelID(conversationType, "")));
        } else if (callback != null) {
            callback.onError(iErrorCodeForTypeAndTargetId);
        }
    }

    /* renamed from: io.rong.imlib.NativeClient$148, reason: invalid class name */
    class AnonymousClass148 implements IAction {
        final /* synthetic */ OperationCallback val$callback;
        final /* synthetic */ Conversation.ConversationType val$conversationType;
        final /* synthetic */ String val$defaultChannelID;
        final /* synthetic */ int val$level;
        final /* synthetic */ String val$targetId;

        AnonymousClass148(final String val$targetId, final Conversation.ConversationType val$conversationType, final int val$level, final OperationCallback val$callback, final String val$defaultChannelID) {
            this.val$targetId = val$targetId;
            this.val$conversationType = val$conversationType;
            this.val$level = val$level;
            this.val$callback = val$callback;
            this.val$defaultChannelID = val$defaultChannelID;
        }

        @Override // io.rong.imlib.thread.IAction
        public void action() {
            NativeObject nativeObject = NativeClient.this.nativeObj;
            String str = this.val$targetId;
            int value = this.val$conversationType.getValue();
            int i = this.val$level;
            final OperationCallback operationCallback = this.val$callback;
            nativeObject.SetBlockPushLevel(str, value, i, new NativeObject.PublishAckListener() { // from class: io.rong.imlib.NativeClient$148$$ExternalSyntheticLambda0
                @Override // io.rong.imlib.NativeObject.PublishAckListener
                public final void operationComplete(int i2, String str2, long j) {
                    NativeClient.AnonymousClass148.lambda$action$0(operationCallback, i2, str2, j);
                }
            }, this.val$defaultChannelID);
        }

        static /* synthetic */ void lambda$action$0(OperationCallback operationCallback, int i, String str, long j) {
            if (operationCallback == null) {
                return;
            }
            if (i == 0) {
                operationCallback.onSuccess();
            } else {
                RLog.d(NativeClient.TAG, "setConversationNotificationLevel operationComplete: status = " + i);
                operationCallback.onError(i);
            }
        }
    }

    public void setConversationsNotificationLevel(final List<ConversationIdentifier> conversationIdentifierList, final int level, final OperationCallback callback) {
        if (!this.nativeObj.isSoLoadFinished()) {
            RLog.e(TAG, "Not call init, or so file load failed.");
            if (callback != null) {
                callback.onError(IRongCoreEnum.CoreErrorCode.BIZ_ERROR_CLIENT_NOT_INIT.getValue());
                return;
            }
            return;
        }
        int iErrorCodeForIdentifierList = errorCodeForIdentifierList(conversationIdentifierList);
        if (iErrorCodeForIdentifierList != 0 && callback != null) {
            callback.onError(iErrorCodeForIdentifierList);
        } else {
            final NativeObject.PublishAckListener publishAckListener = new NativeObject.PublishAckListener() { // from class: io.rong.imlib.NativeClient.149
                @Override // io.rong.imlib.NativeObject.PublishAckListener
                public void operationComplete(int code, String msgUId, long sendTime) {
                    if (callback == null) {
                        return;
                    }
                    RLog.d(NativeClient.TAG, "setConversationsNotificationLevel code = " + code);
                    if (code == 0) {
                        callback.onSuccess();
                    } else {
                        callback.onError(code);
                    }
                }
            };
            ProtocolSingleThreadPool.getInstance().execute(new IAction() { // from class: io.rong.imlib.NativeClient.150
                @Override // io.rong.imlib.thread.IAction
                public void action() {
                    NativeClient.this.nativeObj.SetBlockPushLevelInBatches(NativeClient.this.convertTargetBlockPushItem(conversationIdentifierList, level), publishAckListener);
                }
            });
        }
    }

    /* JADX INFO: Access modifiers changed from: private */
    public NativeObject.TargetBlockPushItem[] convertTargetBlockPushItem(List<ConversationIdentifier> conversationIdentifierList, int level) {
        NativeObject.TargetBlockPushItem[] targetBlockPushItemArr = new NativeObject.TargetBlockPushItem[conversationIdentifierList.size()];
        for (int i = 0; i < conversationIdentifierList.size(); i++) {
            ConversationIdentifier conversationIdentifier = conversationIdentifierList.get(i);
            NativeObject.TargetBlockPushItem targetBlockPushItem = new NativeObject.TargetBlockPushItem();
            targetBlockPushItem.conversationType = conversationIdentifier.getTypeValue();
            targetBlockPushItem.targetId = conversationIdentifier.getTargetId();
            targetBlockPushItem.channelId = LibParamsVerify.defaultChannelID(conversationIdentifier);
            targetBlockPushItem.notifyLevel = level;
            targetBlockPushItemArr[i] = targetBlockPushItem;
        }
        return targetBlockPushItemArr;
    }

    public void getConversationNotificationLevel(final Conversation.ConversationType conversationType, final String targetId, final IResultCallback<Integer> callback) {
        if (!this.nativeObj.isSoLoadFinished()) {
            RLog.e(TAG, "Not call init, or so file load failed.");
            if (callback != null) {
                callback.onError(IRongCoreEnum.CoreErrorCode.BIZ_ERROR_CLIENT_NOT_INIT.getValue());
                return;
            }
            return;
        }
        int iErrorCodeForTypeAndTargetId = errorCodeForTypeAndTargetId(conversationType, targetId);
        if (iErrorCodeForTypeAndTargetId == 0) {
            final String strDefaultChannelID = LibParamsVerify.defaultChannelID(conversationType, "");
            WorkThreadPool.getInstance().execute(new IAction() { // from class: io.rong.imlib.NativeClient.151
                @Override // io.rong.imlib.thread.IAction
                public void action() {
                    int iGetBlockPushLevel = NativeClient.this.nativeObj.GetBlockPushLevel(targetId, conversationType.getValue(), strDefaultChannelID);
                    IResultCallback iResultCallback = callback;
                    if (iResultCallback != null) {
                        iResultCallback.onSuccess(Integer.valueOf(iGetBlockPushLevel));
                    }
                }
            });
        } else if (callback != null) {
            callback.onError(iErrorCodeForTypeAndTargetId);
        }
    }

    public void setConversationTypeNotificationLevel(final Conversation.ConversationType conversationType, final int level, final OperationCallback callback) {
        if (!this.nativeObj.isSoLoadFinished()) {
            RLog.e(TAG, "Not call init, or so file load failed.");
            if (callback != null) {
                callback.onError(IRongCoreEnum.CoreErrorCode.BIZ_ERROR_CLIENT_NOT_INIT.getValue());
                return;
            }
            return;
        }
        int iErrorCodeForType = errorCodeForType(conversationType);
        if (iErrorCodeForType == 0) {
            ProtocolSingleThreadPool.getInstance().execute(new IAction() { // from class: io.rong.imlib.NativeClient.152
                @Override // io.rong.imlib.thread.IAction
                public void action() {
                    NativeClient.this.nativeObj.SetBlockPushLevelForType(conversationType.getValue(), level, new NativeObject.PublishAckListener() { // from class: io.rong.imlib.NativeClient.152.1
                        @Override // io.rong.imlib.NativeObject.PublishAckListener
                        public void operationComplete(int status, String uid, long time) {
                            if (callback == null) {
                                return;
                            }
                            if (status == 0) {
                                callback.onSuccess();
                            } else {
                                RLog.d(NativeClient.TAG, "setConversationTypeNotificationLevel operationComplete: status = " + status);
                                callback.onError(status);
                            }
                        }
                    });
                }
            });
        } else if (callback != null) {
            callback.onError(iErrorCodeForType);
        }
    }

    public void getConversationTypeNotificationLevel(final Conversation.ConversationType conversationType, final IResultCallback<Integer> callback) {
        if (!this.nativeObj.isSoLoadFinished()) {
            RLog.e(TAG, "Not call init, or so file load failed.");
            if (callback != null) {
                callback.onError(IRongCoreEnum.CoreErrorCode.BIZ_ERROR_CLIENT_NOT_INIT.getValue());
                return;
            }
            return;
        }
        int iErrorCodeForType = errorCodeForType(conversationType);
        if (iErrorCodeForType == 0) {
            WorkThreadPool.getInstance().execute(new IAction() { // from class: io.rong.imlib.NativeClient.153
                @Override // io.rong.imlib.thread.IAction
                public void action() {
                    int iGetBlockPushLevelForType = NativeClient.this.nativeObj.GetBlockPushLevelForType(conversationType.getValue());
                    IResultCallback iResultCallback = callback;
                    if (iResultCallback != null) {
                        iResultCallback.onSuccess(Integer.valueOf(iGetBlockPushLevelForType));
                    }
                }
            });
        } else if (callback != null) {
            callback.onError(iErrorCodeForType);
        }
    }

    public void getUltraGroupConversationDefaultNotificationLevel(final String targetId, final IResultCallback<Integer> callback) {
        if (!this.nativeObj.isSoLoadFinished()) {
            RLog.e(TAG, "Not call init, or so file load failed.");
            if (callback != null) {
                callback.onError(IRongCoreEnum.CoreErrorCode.BIZ_ERROR_CLIENT_NOT_INIT.getValue());
                return;
            }
            return;
        }
        int iErrorCodeForTargetId = errorCodeForTargetId(targetId);
        if (iErrorCodeForTargetId == 0) {
            final String strDefaultUltraGroupChannelID = LibParamsVerify.defaultUltraGroupChannelID("");
            WorkThreadPool.getInstance().execute(new IAction() { // from class: io.rong.imlib.NativeClient.154
                @Override // io.rong.imlib.thread.IAction
                public void action() {
                    NativeClient.this.nativeObj.GetDefaultBlockPushLevel(targetId, strDefaultUltraGroupChannelID, Conversation.ConversationType.ULTRA_GROUP.getValue(), new NativeObject.BizAckListener() { // from class: io.rong.imlib.NativeClient.154.1
                        @Override // io.rong.imlib.NativeObject.BizAckListener
                        public void operationComplete(int opStatus, int status) {
                            if (callback != null) {
                                callback.onSuccess(Integer.valueOf(status));
                            }
                        }
                    });
                }
            });
        } else if (callback != null) {
            callback.onError(iErrorCodeForTargetId);
        }
    }

    public void getUltraGroupConversationChannelDefaultNotificationLevel(final String targetId, String channelId, final IResultCallback<Integer> callback) {
        if (!this.nativeObj.isSoLoadFinished()) {
            RLog.e(TAG, "Not call init, or so file load failed.");
            if (callback != null) {
                callback.onError(IRongCoreEnum.CoreErrorCode.BIZ_ERROR_CLIENT_NOT_INIT.getValue());
                return;
            }
            return;
        }
        int iErrorCodeForTargetId = errorCodeForTargetId(targetId);
        if (iErrorCodeForTargetId == 0) {
            final String strDefaultUltraGroupChannelID = LibParamsVerify.defaultUltraGroupChannelID(channelId);
            WorkThreadPool.getInstance().execute(new IAction() { // from class: io.rong.imlib.NativeClient.155
                @Override // io.rong.imlib.thread.IAction
                public void action() {
                    NativeClient.this.nativeObj.GetDefaultBlockPushLevel(targetId, strDefaultUltraGroupChannelID, Conversation.ConversationType.ULTRA_GROUP.getValue(), new NativeObject.BizAckListener() { // from class: io.rong.imlib.NativeClient.155.1
                        @Override // io.rong.imlib.NativeObject.BizAckListener
                        public void operationComplete(int opStatus, int status) {
                            if (callback != null) {
                                callback.onSuccess(Integer.valueOf(status));
                            }
                        }
                    });
                }
            });
        } else if (callback != null) {
            callback.onError(iErrorCodeForTargetId);
        }
    }

    public void setUltraGroupConversationDefaultNotificationLevel(String targetId, int level, OperationCallback callback) {
        if (!this.nativeObj.isSoLoadFinished()) {
            RLog.e(TAG, "Not call init, or so file load failed.");
            if (callback != null) {
                callback.onError(IRongCoreEnum.CoreErrorCode.BIZ_ERROR_CLIENT_NOT_INIT.getValue());
                return;
            }
            return;
        }
        ProtocolSingleThreadPool.getInstance().execute(new AnonymousClass156(targetId, LibParamsVerify.defaultUltraGroupChannelID(""), level, callback));
    }

    /* renamed from: io.rong.imlib.NativeClient$156, reason: invalid class name */
    class AnonymousClass156 implements IAction {
        final /* synthetic */ OperationCallback val$callback;
        final /* synthetic */ String val$defaultChannelID;
        final /* synthetic */ int val$level;
        final /* synthetic */ String val$targetId;

        AnonymousClass156(final String val$targetId, final String val$defaultChannelID, final int val$level, final OperationCallback val$callback) {
            this.val$targetId = val$targetId;
            this.val$defaultChannelID = val$defaultChannelID;
            this.val$level = val$level;
            this.val$callback = val$callback;
        }

        @Override // io.rong.imlib.thread.IAction
        public void action() {
            NativeObject nativeObject = NativeClient.this.nativeObj;
            String str = this.val$targetId;
            String str2 = this.val$defaultChannelID;
            int value = Conversation.ConversationType.ULTRA_GROUP.getValue();
            int i = this.val$level;
            final OperationCallback operationCallback = this.val$callback;
            nativeObject.SetDefaultBlockPushLevel(str, str2, value, i, new NativeObject.PublishAckListener() { // from class: io.rong.imlib.NativeClient$156$$ExternalSyntheticLambda0
                @Override // io.rong.imlib.NativeObject.PublishAckListener
                public final void operationComplete(int i2, String str3, long j) {
                    NativeClient.AnonymousClass156.lambda$action$0(operationCallback, i2, str3, j);
                }
            });
        }

        static /* synthetic */ void lambda$action$0(OperationCallback operationCallback, int i, String str, long j) {
            if (operationCallback == null) {
                return;
            }
            if (i == 0) {
                operationCallback.onSuccess();
            } else {
                RLog.d(NativeClient.TAG, "setUltraGroupConversationDefaultNotificationLevel operationComplete: status = " + i);
                operationCallback.onError(i);
            }
        }
    }

    public void setUltraGroupConversationChannelDefaultNotificationLevel(final String targetId, String channelId, final int level, final OperationCallback callback) {
        if (!this.nativeObj.isSoLoadFinished()) {
            RLog.e(TAG, "Not call init, or so file load failed.");
            if (callback != null) {
                callback.onError(IRongCoreEnum.CoreErrorCode.BIZ_ERROR_CLIENT_NOT_INIT.getValue());
                return;
            }
            return;
        }
        int iErrorCodeForTargetId = errorCodeForTargetId(targetId);
        if (iErrorCodeForTargetId == 0) {
            final String strDefaultUltraGroupChannelID = LibParamsVerify.defaultUltraGroupChannelID(channelId);
            ProtocolSingleThreadPool.getInstance().execute(new IAction() { // from class: io.rong.imlib.NativeClient.157
                @Override // io.rong.imlib.thread.IAction
                public void action() {
                    NativeClient.this.nativeObj.SetDefaultBlockPushLevel(targetId, strDefaultUltraGroupChannelID, Conversation.ConversationType.ULTRA_GROUP.getValue(), level, new NativeObject.PublishAckListener() { // from class: io.rong.imlib.NativeClient.157.1
                        @Override // io.rong.imlib.NativeObject.PublishAckListener
                        public void operationComplete(int status, String uid, long time) {
                            if (callback == null) {
                                return;
                            }
                            if (status == 0) {
                                callback.onSuccess();
                            } else {
                                RLog.d(NativeClient.TAG, "setUltraGroupConversationChannelDefaultNotificationLevel operationComplete: status = " + status);
                                callback.onError(status);
                            }
                        }
                    });
                }
            });
        } else if (callback != null) {
            callback.onError(iErrorCodeForTargetId);
        }
    }

    public void getUltraGroupUnreadCount(final String targetId, final IIntegerCallback callback) {
        if (!this.nativeObj.isSoLoadFinished()) {
            RLog.e(TAG, "Not call init, or so file load failed.");
            handleIntegerCallbackFailure(IRongCoreEnum.CoreErrorCode.BIZ_ERROR_CLIENT_NOT_INIT.getValue(), callback);
        } else {
            WorkThreadPool.getInstance().execute(new IAction() { // from class: io.rong.imlib.NativeClient.158
                @Override // io.rong.imlib.thread.IAction
                public void action() {
                    NativeClient.this.handleIntegerCallbackComplete(NativeClient.this.nativeObj.GetUltraGroupUnreadCount(targetId), callback);
                }
            });
        }
    }

    public void getUltraGroupAllUnreadCount(final IIntegerCallback callback) {
        if (!this.nativeObj.isSoLoadFinished()) {
            RLog.e(TAG, "Not call init, or so file load failed.");
            handleIntegerCallbackFailure(IRongCoreEnum.CoreErrorCode.BIZ_ERROR_CLIENT_NOT_INIT.getValue(), callback);
        } else {
            WorkThreadPool.getInstance().execute(new IAction() { // from class: io.rong.imlib.NativeClient.159
                @Override // io.rong.imlib.thread.IAction
                public void action() {
                    NativeClient.this.handleIntegerCallbackComplete(NativeClient.this.nativeObj.GetUltraGroupAllUnreadCount(), callback);
                }
            });
        }
    }

    public void getUltraGroupAllUnreadMentionedCount(final IIntegerCallback callback) {
        if (!this.nativeObj.isSoLoadFinished()) {
            RLog.e(TAG, "Not call init, or so file load failed.");
            handleIntegerCallbackFailure(IRongCoreEnum.CoreErrorCode.BIZ_ERROR_CLIENT_NOT_INIT.getValue(), callback);
        } else {
            WorkThreadPool.getInstance().execute(new IAction() { // from class: io.rong.imlib.NativeClient.160
                @Override // io.rong.imlib.thread.IAction
                public void action() {
                    NativeClient.this.handleIntegerCallbackComplete(NativeClient.this.nativeObj.GetUltraGroupAllMentionCount(), callback);
                }
            });
        }
    }

    /* JADX INFO: Access modifiers changed from: private */
    public void messageSyncCompleted(OnReceiveMessageListener listener) {
        listener.onOfflineMessageSyncCompleted();
        List<OnReceiveMessageListener> list = this.receiveMessageListenerList;
        if (list != null && !list.isEmpty()) {
            Iterator<OnReceiveMessageListener> it = this.receiveMessageListenerList.iterator();
            while (it.hasNext()) {
                it.next().onOfflineMessageSyncCompleted();
            }
        }
        this.messageSyncCompleted = true;
    }

    void setMessageSyncCompleted(boolean messageSyncCompleted) {
        this.messageSyncCompleted = messageSyncCompleted;
    }

    public void setMessageHandlerInterceptor(MessageHandlerInterceptor messageHandlerInterceptor) {
        this.messageHandlerInterceptor = messageHandlerInterceptor;
    }

    public void getConversationListWithAllChannel(final int[] conversationTypes, final IProgressResultCallback callback) {
        if (!this.nativeObj.isSoLoadFinished()) {
            RLog.e(TAG, "Not call init, or so file load failed.");
            handleProgressResultCallbackFailure(IRongCoreEnum.CoreErrorCode.BIZ_ERROR_CLIENT_NOT_INIT.getValue(), callback);
        } else {
            WorkThreadPool.getInstance().execute(new IAction() { // from class: io.rong.imlib.NativeClient.161
                @Override // io.rong.imlib.thread.IAction
                public void action() {
                    NativeObject.Conversation[] conversationArrGetConversations;
                    try {
                        NativeObject.ConversationQueryParam[] conversationQueryParamArr = new NativeObject.ConversationQueryParam[conversationTypes.length];
                        for (int i = 0; i < conversationTypes.length; i++) {
                            NativeObject.ConversationQueryParam conversationQueryParam = new NativeObject.ConversationQueryParam();
                            conversationQueryParam.setConversationType(conversationTypes[i]);
                            conversationQueryParam.setChannelIdValid(false);
                            conversationQueryParamArr[i] = conversationQueryParam;
                        }
                        conversationArrGetConversations = NativeClient.this.nativeObj.GetConversations(conversationQueryParamArr);
                    } catch (Exception e) {
                        RLog.e(NativeClient.TAG, "getConversationListWithAllChannel exception: " + e.getMessage());
                        conversationArrGetConversations = null;
                    }
                    NativeClient.this.handleProgressResultCallbackComplete(NativeClient.this.renderBatchConversationsFromNative(conversationArrGetConversations), callback);
                }
            });
        }
    }

    public void getConversationListWithAllChannelByPage(final int[] conversationTypes, final long timeStamp, final int count, final IProgressResultCallback callback) {
        if (!this.nativeObj.isSoLoadFinished()) {
            RLog.e(TAG, "Not call init, or so file load failed.");
            handleProgressResultCallbackFailure(IRongCoreEnum.CoreErrorCode.BIZ_ERROR_CLIENT_NOT_INIT.getValue(), callback);
        } else {
            WorkThreadPool.getInstance().execute(new IAction() { // from class: io.rong.imlib.NativeClient.162
                @Override // io.rong.imlib.thread.IAction
                public void action() {
                    NativeObject.Conversation[] conversationArrGetConversationsByPageWithTopPriority;
                    try {
                        NativeObject.ConversationQueryParam[] conversationQueryParamArr = new NativeObject.ConversationQueryParam[conversationTypes.length];
                        for (int i = 0; i < conversationTypes.length; i++) {
                            NativeObject.ConversationQueryParam conversationQueryParam = new NativeObject.ConversationQueryParam();
                            conversationQueryParam.setConversationType(conversationTypes[i]);
                            conversationQueryParam.setChannelIdValid(false);
                            conversationQueryParamArr[i] = conversationQueryParam;
                        }
                        conversationArrGetConversationsByPageWithTopPriority = NativeClient.this.nativeObj.GetConversationsByPageWithTopPriority(conversationQueryParamArr, timeStamp, count, true);
                    } catch (Exception e) {
                        RLog.e(NativeClient.TAG, "getConversationListWithAllChannelByPage exception: " + e.getMessage());
                        conversationArrGetConversationsByPageWithTopPriority = null;
                    }
                    NativeClient.this.handleProgressResultCallbackComplete(NativeClient.this.renderBatchConversationsFromNative(conversationArrGetConversationsByPageWithTopPriority), callback);
                }
            });
        }
    }

    public void searchMessageForAllChannel(String targetId, int categoryId, String keyword, int count, long timestamp, IProgressResultCallback callback) {
        long jCurrentTimeMillis = System.currentTimeMillis();
        FwLog.debug(FwLog.LogTag.L_SEARCH_ALL_CHANNEL_MSG_T, FwLog.param("session", Long.valueOf(jCurrentTimeMillis)).add("conversationType", Integer.valueOf(categoryId)).add("targetId", targetId).add("keyword", keyword).add(StatsDataManager.COUNT, Integer.valueOf(count)).add("timestamp", Long.valueOf(timestamp)));
        if (!this.nativeObj.isSoLoadFinished()) {
            RLog.e(TAG, "Not call init, or so file load failed.");
            FwLog.debug(FwLog.LogTag.L_SEARCH_ALL_CHANNEL_MSG_R, FwLog.param("session", Long.valueOf(jCurrentTimeMillis)).add("error", Integer.valueOf(IRongCoreEnum.CoreErrorCode.BIZ_ERROR_CLIENT_NOT_INIT.getValue())));
            handleProgressResultCallbackFailure(IRongCoreEnum.CoreErrorCode.BIZ_ERROR_CLIENT_NOT_INIT.getValue(), callback);
            return;
        }
        WorkThreadPool.getInstance().execute(new AnonymousClass163(categoryId, targetId, keyword, count, timestamp, jCurrentTimeMillis, callback));
    }

    /* renamed from: io.rong.imlib.NativeClient$163, reason: invalid class name */
    class AnonymousClass163 implements IAction {
        final /* synthetic */ IProgressResultCallback val$callback;
        final /* synthetic */ int val$categoryId;
        final /* synthetic */ int val$count;
        final /* synthetic */ String val$keyword;
        final /* synthetic */ long val$session;
        final /* synthetic */ String val$targetId;
        final /* synthetic */ long val$timestamp;

        AnonymousClass163(final int val$categoryId, final String val$targetId, final String val$keyword, final int val$count, final long val$timestamp, final long val$session, final IProgressResultCallback val$callback) {
            this.val$categoryId = val$categoryId;
            this.val$targetId = val$targetId;
            this.val$keyword = val$keyword;
            this.val$count = val$count;
            this.val$timestamp = val$timestamp;
            this.val$session = val$session;
            this.val$callback = val$callback;
        }

        @Override // io.rong.imlib.thread.IAction
        public void action() {
            NativeObject.ConversationQueryParam[] singleConversationQueryParams = NativeClient.this.getSingleConversationQueryParams(this.val$categoryId, this.val$targetId, "");
            NativeObject.SearchMessageParam searchMessageParam = new NativeObject.SearchMessageParam();
            searchMessageParam.setKeyword(this.val$keyword);
            searchMessageParam.setLimit(this.val$count);
            searchMessageParam.setDesc(true);
            searchMessageParam.setEndTime(Math.max(0L, this.val$timestamp - 1));
            NativeObject nativeObject = NativeClient.this.nativeObj;
            final long j = this.val$session;
            final IProgressResultCallback iProgressResultCallback = this.val$callback;
            int iSearchMessage = nativeObject.SearchMessage(singleConversationQueryParams, searchMessageParam, new NativeObject.SearchMessageCallback() { // from class: io.rong.imlib.NativeClient$163$$ExternalSyntheticLambda0
                @Override // io.rong.imlib.NativeObject.SearchMessageCallback
                public final void OnSearchMessageComplete(int i, NativeObject.SearchMessageResult searchMessageResult) {
                    this.f$0.m385lambda$action$0$iorongimlibNativeClient$163(j, iProgressResultCallback, i, searchMessageResult);
                }
            });
            if (iSearchMessage != 0) {
                RLog.e(NativeClient.TAG, "searchMessageForAllChannel failed, code: " + iSearchMessage + ", targetId: " + this.val$targetId + ", categoryId: " + this.val$categoryId + ", keyword: " + this.val$keyword);
                FwLog.debug(FwLog.LogTag.L_SEARCH_ALL_CHANNEL_MSG_R, FwLog.param("session", Long.valueOf(this.val$session)).add("error", Integer.valueOf(iSearchMessage)));
                NativeClient.this.handleProgressResultCallbackFailure(iSearchMessage, this.val$callback);
            }
        }

        /* renamed from: lambda$action$0$io-rong-imlib-NativeClient$163, reason: not valid java name */
        /* synthetic */ void m385lambda$action$0$iorongimlibNativeClient$163(long j, IProgressResultCallback iProgressResultCallback, int i, NativeObject.SearchMessageResult searchMessageResult) {
            List listConvertMsgFromNativeMessage = NativeClient.this.convertMsgFromNativeMessage(searchMessageResult.getMessages());
            FwLog.debug(FwLog.LogTag.L_SEARCH_ALL_CHANNEL_MSG_R, FwLog.param("session", Long.valueOf(j)).add(o.c, ChannelClientImpl.createLogMsgFromMessageList(listConvertMsgFromNativeMessage)));
            NativeClient.this.handleProgressResultCallbackComplete(listConvertMsgFromNativeMessage, iProgressResultCallback);
        }
    }

    public void searchMessageByTimestampForAllChannel(String targetId, int categoryId, String keyword, long startTime, long endTime, int offset, int limit, IProgressResultCallback callback) {
        if (!this.nativeObj.isSoLoadFinished()) {
            RLog.e(TAG, "Not call init, or so file load failed.");
            handleProgressResultCallbackFailure(IRongCoreEnum.CoreErrorCode.BIZ_ERROR_CLIENT_NOT_INIT.getValue(), callback);
        } else {
            WorkThreadPool.getInstance().execute(new AnonymousClass164(categoryId, targetId, keyword, limit, offset, startTime, endTime, callback));
        }
    }

    /* renamed from: io.rong.imlib.NativeClient$164, reason: invalid class name */
    class AnonymousClass164 implements IAction {
        final /* synthetic */ IProgressResultCallback val$callback;
        final /* synthetic */ int val$categoryId;
        final /* synthetic */ long val$endTime;
        final /* synthetic */ String val$keyword;
        final /* synthetic */ int val$limit;
        final /* synthetic */ int val$offset;
        final /* synthetic */ long val$startTime;
        final /* synthetic */ String val$targetId;

        AnonymousClass164(final int val$categoryId, final String val$targetId, final String val$keyword, final int val$limit, final int val$offset, final long val$startTime, final long val$endTime, final IProgressResultCallback val$callback) {
            this.val$categoryId = val$categoryId;
            this.val$targetId = val$targetId;
            this.val$keyword = val$keyword;
            this.val$limit = val$limit;
            this.val$offset = val$offset;
            this.val$startTime = val$startTime;
            this.val$endTime = val$endTime;
            this.val$callback = val$callback;
        }

        @Override // io.rong.imlib.thread.IAction
        public void action() {
            NativeObject.ConversationQueryParam[] singleConversationQueryParams = NativeClient.this.getSingleConversationQueryParams(this.val$categoryId, this.val$targetId, "");
            NativeObject.SearchMessageParam searchMessageParam = new NativeObject.SearchMessageParam();
            searchMessageParam.setKeyword(this.val$keyword);
            searchMessageParam.setLimit(this.val$limit);
            searchMessageParam.setOffset(this.val$offset);
            searchMessageParam.setStartTime(this.val$startTime);
            searchMessageParam.setEndTime(this.val$endTime);
            NativeObject nativeObject = NativeClient.this.nativeObj;
            final IProgressResultCallback iProgressResultCallback = this.val$callback;
            nativeObject.SearchMessage(singleConversationQueryParams, searchMessageParam, new NativeObject.SearchMessageCallback() { // from class: io.rong.imlib.NativeClient$164$$ExternalSyntheticLambda0
                @Override // io.rong.imlib.NativeObject.SearchMessageCallback
                public final void OnSearchMessageComplete(int i, NativeObject.SearchMessageResult searchMessageResult) {
                    this.f$0.m386lambda$action$0$iorongimlibNativeClient$164(iProgressResultCallback, i, searchMessageResult);
                }
            });
        }

        /* renamed from: lambda$action$0$io-rong-imlib-NativeClient$164, reason: not valid java name */
        /* synthetic */ void m386lambda$action$0$iorongimlibNativeClient$164(IProgressResultCallback iProgressResultCallback, int i, NativeObject.SearchMessageResult searchMessageResult) {
            NativeClient.this.handleProgressResultCallbackComplete(NativeClient.this.convertMsgFromNativeMessage(searchMessageResult.getMessages()), iProgressResultCallback);
        }
    }

    public void searchConversationForAllChannel(final String keyword, final int[] types, final String[] objName, final IProgressResultCallback callback) {
        if (!this.nativeObj.isSoLoadFinished()) {
            RLog.e(TAG, "Not call init, or so file load failed.");
            handleProgressResultCallbackFailure(IRongCoreEnum.CoreErrorCode.BIZ_ERROR_CLIENT_NOT_INIT.getValue(), callback);
        } else {
            WorkThreadPool.getInstance().execute(new IAction() { // from class: io.rong.imlib.NativeClient.165
                @Override // io.rong.imlib.thread.IAction
                public void action() {
                    NativeObject.Conversation[] conversationArrSearchConversationByContent;
                    try {
                        NativeObject.ConversationQueryParam[] conversationQueryParamArr = new NativeObject.ConversationQueryParam[types.length];
                        for (int i = 0; i < types.length; i++) {
                            NativeObject.ConversationQueryParam conversationQueryParam = new NativeObject.ConversationQueryParam();
                            conversationQueryParam.setConversationType(types[i]);
                            conversationQueryParam.setChannelIdValid(false);
                            conversationQueryParamArr[i] = conversationQueryParam;
                        }
                        conversationArrSearchConversationByContent = NativeClient.this.nativeObj.SearchConversationByContent(conversationQueryParamArr, keyword, objName);
                    } catch (Exception e) {
                        RLog.e(NativeClient.TAG, "searchConversationForAllChannel exception: " + e.getMessage());
                        conversationArrSearchConversationByContent = null;
                    }
                    ArrayList arrayList = new ArrayList();
                    if (conversationArrSearchConversationByContent != null) {
                        for (NativeObject.Conversation conversation : conversationArrSearchConversationByContent) {
                            Conversation conversationRenderConversationFromNative = NativeClient.this.renderConversationFromNative(conversation);
                            SearchConversationResult searchConversationResult = new SearchConversationResult();
                            searchConversationResult.setConversation(conversationRenderConversationFromNative);
                            searchConversationResult.setMatchCount(conversation.getMatchCount());
                            arrayList.add(searchConversationResult);
                        }
                    }
                    NativeClient.this.handleProgressResultCallbackComplete(arrayList, callback);
                }
            });
        }
    }

    public void getLevelUnreadCount(final int[] types, final int[] levels, final IIntegerCallback callback) {
        if (!this.nativeObj.isSoLoadFinished()) {
            RLog.e(TAG, "Not call init, or so file load failed.");
            handleIntegerCallbackFailure(IRongCoreEnum.CoreErrorCode.BIZ_ERROR_CLIENT_NOT_INIT.getValue(), callback);
        } else {
            WorkThreadPool.getInstance().execute(new IAction() { // from class: io.rong.imlib.NativeClient.166
                @Override // io.rong.imlib.thread.IAction
                public void action() {
                    NativeObject.ConversationQueryParam[] conversationQueryParamArr = new NativeObject.ConversationQueryParam[types.length];
                    for (int i = 0; i < types.length; i++) {
                        NativeObject.ConversationQueryParam conversationQueryParam = new NativeObject.ConversationQueryParam();
                        conversationQueryParam.setConversationType(types[i]);
                        conversationQueryParam.setChannelIdValid(false);
                        conversationQueryParamArr[i] = conversationQueryParam;
                    }
                    NativeClient.this.handleIntegerCallbackComplete(NativeClient.this.nativeObj.GetUnreadCount(conversationQueryParamArr, levels), callback);
                }
            });
        }
    }

    public void getUnreadMentionedCount(final int[] types, final int[] levels, final IIntegerCallback callback) {
        if (!this.nativeObj.isSoLoadFinished()) {
            RLog.e(TAG, "Not call init, or so file load failed.");
            handleIntegerCallbackFailure(IRongCoreEnum.CoreErrorCode.BIZ_ERROR_CLIENT_NOT_INIT.getValue(), callback);
        } else {
            WorkThreadPool.getInstance().execute(new IAction() { // from class: io.rong.imlib.NativeClient.167
                @Override // io.rong.imlib.thread.IAction
                public void action() {
                    NativeObject.ConversationQueryParam[] conversationQueryParamArr = new NativeObject.ConversationQueryParam[types.length];
                    for (int i = 0; i < types.length; i++) {
                        NativeObject.ConversationQueryParam conversationQueryParam = new NativeObject.ConversationQueryParam();
                        conversationQueryParam.setConversationType(types[i]);
                        conversationQueryParam.setChannelIdValid(false);
                        conversationQueryParamArr[i] = conversationQueryParam;
                    }
                    NativeClient.this.handleIntegerCallbackComplete(NativeClient.this.nativeObj.GetMentionUnreadCount(conversationQueryParamArr, levels), callback);
                }
            });
        }
    }

    public void getUltraGroupUnreadCountByLevels(final String targetId, final int[] levels, final IIntegerCallback callback) {
        if (!this.nativeObj.isSoLoadFinished()) {
            RLog.e(TAG, "Not call init, or so file load failed.");
            handleIntegerCallbackFailure(IRongCoreEnum.CoreErrorCode.BIZ_ERROR_CLIENT_NOT_INIT.getValue(), callback);
        } else {
            WorkThreadPool.getInstance().execute(new IAction() { // from class: io.rong.imlib.NativeClient.168
                @Override // io.rong.imlib.thread.IAction
                public void action() {
                    NativeClient.this.handleIntegerCallbackComplete(NativeClient.this.nativeObj.GetUltraGroupUnreadCountByLevel(targetId, levels), callback);
                }
            });
        }
    }

    public void getUltraGroupUnreadMentionedCount(final String targetId, final int[] levels, final IIntegerCallback callback) {
        if (!this.nativeObj.isSoLoadFinished()) {
            RLog.e(TAG, "Not call init, or so file load failed.");
            handleIntegerCallbackFailure(IRongCoreEnum.CoreErrorCode.BIZ_ERROR_CLIENT_NOT_INIT.getValue(), callback);
        } else {
            WorkThreadPool.getInstance().execute(new IAction() { // from class: io.rong.imlib.NativeClient.169
                @Override // io.rong.imlib.thread.IAction
                public void action() {
                    NativeClient.this.handleIntegerCallbackComplete(NativeClient.this.nativeObj.GetUltraGroupUnreadMentionedCount(targetId, levels), callback);
                }
            });
        }
    }

    public void getUltraGroupUnreadMentionedDigests(final String targetId, String channelId, final long sendTime, final int count, final NativeObject.MentionedDigestCallback callback) {
        final long jCurrentTimeMillis = System.currentTimeMillis();
        FwLog.debug(FwLog.LogTag.L_GET_UG_DIGESTS_T, FwLog.param("session", Long.valueOf(jCurrentTimeMillis)).add("targetId", targetId).add("channelId", channelId).add("sendTime", Long.valueOf(sendTime)).add(StatsDataManager.COUNT, Integer.valueOf(count)));
        if (!this.nativeObj.isSoLoadFinished()) {
            RLog.e(TAG, "Not call init, or so file load failed.");
            FwLog.debug(FwLog.LogTag.L_GET_UG_DIGESTS_R, FwLog.param("session", Long.valueOf(jCurrentTimeMillis)).add("error", Integer.valueOf(IRongCoreEnum.CoreErrorCode.BIZ_ERROR_CLIENT_NOT_INIT.getValue())));
            if (callback != null) {
                callback.onError(IRongCoreEnum.CoreErrorCode.BIZ_ERROR_CLIENT_NOT_INIT.getValue());
                return;
            }
            return;
        }
        final String strDefaultUltraGroupChannelID = LibParamsVerify.defaultUltraGroupChannelID(channelId);
        WorkThreadPool.getInstance().execute(new IAction() { // from class: io.rong.imlib.NativeClient.170
            @Override // io.rong.imlib.thread.IAction
            public void action() {
                NativeClient.this.nativeObj.GetUltraGroupUnreadMentionedDigest(targetId, strDefaultUltraGroupChannelID, sendTime, count, new NativeObject.MentionedDigestCallback() { // from class: io.rong.imlib.NativeClient.170.1
                    @Override // io.rong.imlib.NativeObject.MentionedDigestCallback
                    public void onSuccess(NativeObject.MessageDigestInfo[] messageDigest) {
                        FwLog.debug(FwLog.LogTag.L_GET_UG_DIGESTS_R, FwLog.param("session", Long.valueOf(jCurrentTimeMillis)).add("size", Integer.valueOf(messageDigest == null ? 0 : messageDigest.length)));
                        if (callback != null) {
                            callback.onSuccess(messageDigest);
                        }
                    }

                    @Override // io.rong.imlib.NativeObject.MentionedDigestCallback
                    public void onError(int code) {
                        FwLog.debug(FwLog.LogTag.L_GET_UG_DIGESTS_R, FwLog.param("session", Long.valueOf(jCurrentTimeMillis)).add("error", Integer.valueOf(code)));
                        if (callback != null) {
                            callback.onError(code);
                        }
                    }
                });
            }
        });
    }

    public void sendGroupCallSignalInfo(String targetId, String key, String signalInfo, final IGroupCallSignalCallBack callback) {
        if (!this.nativeObj.isSoLoadFinished()) {
            RLog.e(TAG, "Not call init, or so file load failed.");
            handleGroupCallSignalCallbackFailure(IRongCoreEnum.CoreErrorCode.BIZ_ERROR_CLIENT_NOT_INIT.getValue(), callback);
        } else {
            this.nativeObj.SetCallInfo(targetId, key, signalInfo, new NativeObject.CallInfoCallback() { // from class: io.rong.imlib.NativeClient.171
                @Override // io.rong.imlib.NativeObject.CallInfoCallback
                public void OnSuccess(String key2, String value) {
                    IGroupCallSignalCallBack iGroupCallSignalCallBack = callback;
                    if (iGroupCallSignalCallBack != null) {
                        try {
                            iGroupCallSignalCallBack.onSuccess(key2, value);
                        } catch (RemoteException e) {
                            e.printStackTrace();
                        }
                    }
                }

                @Override // io.rong.imlib.NativeObject.CallInfoCallback
                public void OnError(int code) {
                    IGroupCallSignalCallBack iGroupCallSignalCallBack = callback;
                    if (iGroupCallSignalCallBack != null) {
                        try {
                            iGroupCallSignalCallBack.onError(code);
                        } catch (RemoteException e) {
                            e.printStackTrace();
                        }
                    }
                }
            });
        }
    }

    public void getUltraGroupMessageCountByTimeRange(final String targetId, String[] channelIdList, final long startTime, final long endTime, final IIntegerCallback callback) {
        if (!this.nativeObj.isSoLoadFinished()) {
            RLog.e(TAG, "Not call init, or so file load failed.");
            handleIntegerCallbackFailure(IRongCoreEnum.CoreErrorCode.BIZ_ERROR_CLIENT_NOT_INIT.getValue(), callback);
        } else {
            final String[] strArrDefaultChannelID = LibParamsVerify.defaultChannelID(Conversation.ConversationType.ULTRA_GROUP, channelIdList);
            WorkThreadPool.getInstance().execute(new IAction() { // from class: io.rong.imlib.NativeClient.172
                @Override // io.rong.imlib.thread.IAction
                public void action() {
                    NativeClient.this.handleIntegerCallbackComplete(NativeClient.this.nativeObj.GetUltraGroupMessageCountByTimeRange(targetId, strArrDefaultChannelID, startTime, endTime), callback);
                }
            });
        }
    }

    public void getConversationMessageCountByTimeRange(final String targetId, final int conversationType, final long startTime, final long endTime, final IIntegerCallback callback) {
        if (!this.nativeObj.isSoLoadFinished()) {
            RLog.e(TAG, "Not call init, or so file load failed.");
            handleIntegerCallbackFailure(IRongCoreEnum.CoreErrorCode.BIZ_ERROR_CLIENT_NOT_INIT.getValue(), callback);
        } else {
            WorkThreadPool.getInstance().execute(new IAction() { // from class: io.rong.imlib.NativeClient.173
                @Override // io.rong.imlib.thread.IAction
                public void action() {
                    NativeClient.this.handleIntegerCallbackComplete(NativeClient.this.nativeObj.GetConversationMessageCountByTimeRange(targetId, conversationType, startTime, endTime), callback);
                }
            });
        }
    }

    public void setGroupCallSignalListener(final IGroupCallSignalListener listener) {
        if (!this.nativeObj.isSoLoadFinished()) {
            RLog.e(TAG, "Not call init, or so file load failed.");
        } else {
            this.nativeObj.SetCallInfoListener(new NativeObject.CallInfoListener() { // from class: io.rong.imlib.NativeClient.174
                @Override // io.rong.imlib.NativeObject.CallInfoListener
                public void OnInfoReceived(HashMap<String, String> KV) {
                    IGroupCallSignalListener iGroupCallSignalListener = listener;
                    if (iGroupCallSignalListener != null) {
                        try {
                            iGroupCallSignalListener.onCallSignalReceived(KV);
                        } catch (RemoteException e) {
                            e.printStackTrace();
                        }
                    }
                }
            });
        }
    }

    void notifyNetworkUnavailable() {
        if (this.nativeObj.isSoLoadFinished()) {
            this.nativeObj.networkUnavailable();
        }
    }

    public void sendReadReceiptMessage(final int conversationType, final String targetId, final String channelId, final String startMsgUid, final String endMsgUid, final ISendReadReceiptMessageCallback callback) {
        ProtocolSingleThreadPool.getInstance().execute(new IAction() { // from class: io.rong.imlib.NativeClient.175
            @Override // io.rong.imlib.thread.IAction
            public void action() {
                NativeClient.this.nativeObj.SendMessageReadReceipt(conversationType, targetId, channelId, startMsgUid, endMsgUid, new NativeObject.PublishAckListener() { // from class: io.rong.imlib.NativeClient.175.1
                    @Override // io.rong.imlib.NativeObject.PublishAckListener
                    public void operationComplete(int code, String msgUId, long sendTime) {
                        if (callback != null) {
                            try {
                                if (code == 0) {
                                    callback.onSuccess(msgUId, sendTime);
                                } else {
                                    callback.onError(code);
                                }
                            } catch (RemoteException e) {
                                RLog.e(NativeClient.TAG, "sendReadReceiptMessage RemoteException", e);
                            }
                        }
                    }
                });
            }
        });
    }

    public void getMessageReadReceipt(final String targetId, final String channelId, final String msgUId, final IGetMessageReaderV4Callback callback) {
        WorkThreadPool.getInstance().execute(new IAction() { // from class: io.rong.imlib.NativeClient.176
            @Override // io.rong.imlib.thread.IAction
            public void action() {
                NativeClient.this.nativeObj.GetMessageReadReceipt(targetId, channelId, msgUId, new NativeObject.ReadReceiptCallback() { // from class: io.rong.imlib.NativeClient.176.1
                    @Override // io.rong.imlib.NativeObject.ReadReceiptCallback
                    public void onSuccess(int totalCount, int readCount, NativeObject.ReadReceipt[] readReceipt) {
                        ArrayList arrayList = new ArrayList();
                        for (NativeObject.ReadReceipt readReceipt2 : readReceipt) {
                            GroupMessageReader groupMessageReader = new GroupMessageReader();
                            groupMessageReader.setReadTime(readReceipt2.getReceiptTime());
                            groupMessageReader.setUserId(readReceipt2.getUserId());
                            arrayList.add(groupMessageReader);
                        }
                        NativeClient.this.handleGetMessageReaderV4CallbackComplete(totalCount, readCount, arrayList, callback);
                    }

                    @Override // io.rong.imlib.NativeObject.ReadReceiptCallback
                    public void onError(int errorCode) {
                        NativeClient.this.handleGetMessageReaderV4CallbackFailure(errorCode, callback);
                    }
                });
            }
        });
    }

    public void updateConversationReadTime(final int conversationType, final String targetId, String channelId, final long readTime, final OperationCallback callback) {
        final String strDefaultChannelID = LibParamsVerify.defaultChannelID(conversationType, channelId);
        ProtocolSingleThreadPool.getInstance().execute(new IAction() { // from class: io.rong.imlib.NativeClient.177
            @Override // io.rong.imlib.thread.IAction
            public void action() {
                NativeClient.this.nativeObj.UpdateConversationReadTime(conversationType, targetId, strDefaultChannelID, readTime, new NativeObject.PublishAckListener() { // from class: io.rong.imlib.NativeClient.177.1
                    @Override // io.rong.imlib.NativeObject.PublishAckListener
                    public void operationComplete(int code, String msgUId, long sendTime) {
                        if (code == 0) {
                            callback.onSuccess();
                        } else {
                            callback.onError(code);
                        }
                    }
                });
            }
        });
    }

    void getContinuousMessages(final Conversation.ConversationType conversationType, String targetId, String channelId, final RemoteHistoryMsgOption remoteHistoryMsgOption, final IRemoteMessageResultCallback<List<Message>, Long, Boolean> callback) {
        if (!this.nativeObj.isSoLoadFinished()) {
            RLog.e(TAG, "Not call init, or so file load failed.");
            if (callback != null) {
                callback.onError(IRongCoreEnum.CoreErrorCode.BIZ_ERROR_CLIENT_NOT_INIT.getValue());
                return;
            }
            return;
        }
        RLog.i(TAG, "getRemoteHistoryMessages call");
        final String strDefaultChannelID = LibParamsVerify.defaultChannelID(conversationType, channelId);
        if (!NavigationClient.getInstance().isGetRemoteHistoryEnabled(mContext)) {
            getLocalMessages(conversationType, targetId, strDefaultChannelID, remoteHistoryMsgOption.getDataTime(), remoteHistoryMsgOption.getCount(), remoteHistoryMsgOption.getOrder() == RemoteHistoryMsgOption.PullOrder.DESCEND.ordinal(), callback);
        } else {
            final String strTrim = targetId.trim();
            WorkThreadPool.getInstance().execute(new IAction() { // from class: io.rong.imlib.NativeClient.178
                @Override // io.rong.imlib.thread.IAction
                public void action() {
                    NativeClient.this.nativeObj.GetContinuousMessages(strTrim, conversationType.getValue(), remoteHistoryMsgOption.getDataTime(), remoteHistoryMsgOption.getConversationCount(conversationType), new NativeObject.ContinuousMessageCallback() { // from class: io.rong.imlib.NativeClient.178.1
                        @Override // io.rong.imlib.NativeObject.ContinuousMessageCallback
                        public void onReceived(NativeObject.Message[] messages, long timestamp, boolean hasMsg) {
                            List listConvertMsgFromNativeMessage = NativeClient.this.convertMsgFromNativeMessage(messages);
                            if (callback != null) {
                                callback.onSuccess(listConvertMsgFromNativeMessage, Long.valueOf(timestamp), Boolean.valueOf(hasMsg));
                            }
                        }

                        @Override // io.rong.imlib.NativeObject.ContinuousMessageCallback
                        public void OnError(int status) {
                            if (callback != null) {
                                callback.onError(status);
                            }
                        }
                    }, remoteHistoryMsgOption.getOrder() == 0, strDefaultChannelID);
                }
            });
        }
    }

    private void getLocalMessages(final Conversation.ConversationType conversationType, String targetId, String channelId, final long timestamp, final int count, final boolean direction, final IRemoteMessageResultCallback<List<Message>, Long, Boolean> callback) {
        if (!this.nativeObj.isSoLoadFinished()) {
            RLog.e(TAG, "Not call init, or so file load failed.");
            callback.onError(IRongCoreEnum.CoreErrorCode.BIZ_ERROR_CLIENT_NOT_INIT.getValue());
        } else {
            final String strTrim = targetId.trim();
            final String strDefaultChannelID = LibParamsVerify.defaultChannelID(conversationType, channelId);
            WorkThreadPool.getInstance().execute(new IAction() { // from class: io.rong.imlib.NativeClient.179
                @Override // io.rong.imlib.thread.IAction
                public void action() {
                    NativeObject.Message[] messageArrGetMessages = NativeClient.this.nativeObj.GetMessages(strTrim, conversationType.getValue(), timestamp, count, direction, strDefaultChannelID);
                    if (messageArrGetMessages != null) {
                        List listConvertMsgFromNativeMessage = NativeClient.this.convertMsgFromNativeMessage(messageArrGetMessages);
                        callback.onSuccess(listConvertMsgFromNativeMessage, Long.valueOf(((Message) listConvertMsgFromNativeMessage.get(listConvertMsgFromNativeMessage.size() - 1)).getSentTime()), Boolean.valueOf(listConvertMsgFromNativeMessage.size() >= count));
                    } else {
                        callback.onSuccess(Collections.emptyList(), Long.valueOf(timestamp), false);
                    }
                }
            });
        }
    }

    public void getRemoteConversations(final OperationCallback callback) {
        if (this.nativeObj.isSoLoadFinished()) {
            LogThreadPool.getInstance().execute(new IAction() { // from class: io.rong.imlib.NativeClient.180
                @Override // io.rong.imlib.thread.IAction
                public void action() {
                    int iGetRemoteConversations = NativeClient.this.nativeObj.GetRemoteConversations();
                    if (iGetRemoteConversations == 0) {
                        callback.onSuccess();
                    } else {
                        callback.onError(iGetRemoteConversations);
                    }
                }
            });
        }
    }

    public void removeRemoteConversation(final ConversationIdentifier identifier, final OperationCallback callback) {
        if (!this.nativeObj.isSoLoadFinished()) {
            RLog.e(TAG, "Not call init, or so file load failed.");
        } else {
            LogThreadPool.getInstance().execute(new IAction() { // from class: io.rong.imlib.NativeClient.181
                @Override // io.rong.imlib.thread.IAction
                public void action() {
                    NativeClient.this.nativeObj.RemoveRemoteConversation(identifier.getTypeValue(), identifier.getTargetId(), identifier.getChannelId(), new NativeObject.PublishAckListener() { // from class: io.rong.imlib.NativeClient.181.1
                        @Override // io.rong.imlib.NativeObject.PublishAckListener
                        public void operationComplete(int code, String msgUId, long sendTime) {
                            if (code == 0) {
                                callback.onSuccess();
                            } else {
                                callback.onError(code);
                            }
                        }
                    });
                }
            });
        }
    }

    public void writeLog(Context mContext2, int level, final int type, final String tag, String metaJson, final long timestamp, final boolean writeDb) {
        if (!this.nativeObj.isSoLoadFinished()) {
            RLog.e(TAG, "Not call init, or so file load failed.");
        } else if (FwLog.canWriteLog(level, tag, metaJson, timestamp, mContext2)) {
            final int writeLevel = FwLog.getWriteLevel(level, mContext2);
            final String writeContent = FwLog.getWriteContent(level, metaJson);
            LogThreadPool.getInstance().execute(new IAction() { // from class: io.rong.imlib.NativeClient.182
                @Override // io.rong.imlib.thread.IAction
                public void action() {
                    NativeClient.this.nativeObj.WriteLog(type, writeLevel, tag, timestamp, writeContent, writeDb);
                }
            });
        }
    }

    public void getCronLog(final int level, final boolean needColName, final NativeObject.RCJGetCronLogCallback callback) {
        if (this.nativeObj.isSoLoadFinished() && callback != null) {
            LogThreadPool.getInstance().execute(new IAction() { // from class: io.rong.imlib.NativeClient.183
                @Override // io.rong.imlib.thread.IAction
                public void action() {
                    NativeClient.this.nativeObj.GetCronLog(level, needColName, callback);
                }
            });
        }
    }

    public void updateCronUploadTime(final String firstTableName, final String lastTableName, final int lastRecordId, final long timestamp) {
        if (!this.nativeObj.isSoLoadFinished() || TextUtils.isEmpty(firstTableName) || TextUtils.isEmpty(lastTableName)) {
            return;
        }
        LogThreadPool.getInstance().execute(new IAction() { // from class: io.rong.imlib.NativeClient.184
            @Override // io.rong.imlib.thread.IAction
            public void action() {
                NativeClient.this.nativeObj.UpdateCronUploadTime(firstTableName, lastTableName, lastRecordId, timestamp);
            }
        });
    }

    public void getFullLog(final int level, final long startTime, final long endTime, final boolean needColName, final NativeObject.RCJGetFullLogCallback callback) {
        if (this.nativeObj.isSoLoadFinished() && callback != null) {
            LogThreadPool.getInstance().execute(new IAction() { // from class: io.rong.imlib.NativeClient.185
                @Override // io.rong.imlib.thread.IAction
                public void action() {
                    NativeClient.this.nativeObj.GetFullLog(level, startTime, endTime, needColName, callback);
                }
            });
        }
    }

    public void setConsoleLogLevel(final int level) {
        if (this.nativeObj.isSoLoadFinished()) {
            LogThreadPool.getInstance().execute(new IAction() { // from class: io.rong.imlib.NativeClient.186
                @Override // io.rong.imlib.thread.IAction
                public void action() {
                    NativeClient.this.nativeObj.SetConsoleLogLevel(level);
                }
            });
        }
    }

    public void setLogListener(final NativeObject.RCJLogListener listener) {
        if (this.nativeObj.isSoLoadFinished() && this.mRCJLogListener == null) {
            this.mRCJLogListener = listener;
            ProtocolSingleThreadPool.getInstance().execute(new IAction() { // from class: io.rong.imlib.NativeClient.187
                @Override // io.rong.imlib.thread.IAction
                public void action() {
                    NativeClient.this.nativeObj.SetLogListener(listener);
                }
            });
        }
    }

    public void updateCloudConfigToProtocol(NativeObject.CloudConfig config) {
        if (this.nativeObj.isSoLoadFinished() && config != null) {
            this.nativeObj.SetCloudConfig(config);
        }
    }

    public void updateSubscribeStatus(final SubscribeEventRequest request, final SubscribeEvent.OperationType type, final ISubscribeEventCallback callback) {
        if (!this.nativeObj.isSoLoadFinished()) {
            RLog.e(TAG, "Not call init, or so file load failed.");
            if (callback == null) {
                return;
            }
            try {
                callback.onError(IRongCoreEnum.CoreErrorCode.BIZ_ERROR_CLIENT_NOT_INIT.getValue(), null);
                return;
            } catch (RemoteException e) {
                e.printStackTrace();
                return;
            }
        }
        WorkThreadPool.getInstance().execute(new IAction() { // from class: io.rong.imlib.NativeClient.188
            @Override // io.rong.imlib.thread.IAction
            public void action() {
                NativeClient.this.nativeObj.UpdateSubscribeStatus(request.getSubscribeType().getType(), type.getType(), (String[]) request.getUserIds().toArray(new String[0]), new NativeObject.UpdateSubscribeStatusCallback() { // from class: io.rong.imlib.NativeClient.188.1
                    @Override // io.rong.imlib.NativeObject.UpdateSubscribeStatusCallback
                    public void onSuccess() {
                        try {
                            callback.onSuccess();
                        } catch (RemoteException e2) {
                            e2.printStackTrace();
                        }
                    }

                    @Override // io.rong.imlib.NativeObject.UpdateSubscribeStatusCallback
                    public void onError(int errorCode, String[] userIdList) {
                        try {
                            callback.onError(errorCode, new ArrayList(Arrays.asList(userIdList)));
                        } catch (RemoteException e2) {
                            e2.printStackTrace();
                        }
                    }
                }, request.getExpiry());
            }
        });
    }

    public void addSubscribeEventListener(IOnSubscribeEventListener listener) {
        if (this.nativeObj.isSoLoadFinished()) {
            this.mOnSubscribeEventListener = listener;
            this.nativeObj.SetSubscribeEventListener(this.mNativeSubscribeEventListener);
            this.nativeObj.SetUserProfileListener(this.mNativeUserProfileListener);
        }
    }

    public void getSubscribeUserList(final SubscribeEventRequest request, final int pageCount, final int index, final IProgressResultCallback callback) {
        if (!this.nativeObj.isSoLoadFinished()) {
            RLog.e(TAG, "Not call init, or so file load failed.");
            handleProgressResultCallbackFailure(IRongCoreEnum.CoreErrorCode.BIZ_ERROR_CLIENT_NOT_INIT.getValue(), callback);
        } else {
            WorkThreadPool.getInstance().execute(new IAction() { // from class: io.rong.imlib.NativeClient$$ExternalSyntheticLambda14
                @Override // io.rong.imlib.thread.IAction
                public final void action() {
                    this.f$0.m334lambda$getSubscribeUserList$1$iorongimlibNativeClient(request, pageCount, index, callback);
                }
            });
        }
    }

    /* renamed from: lambda$getSubscribeUserList$1$io-rong-imlib-NativeClient, reason: not valid java name */
    /* synthetic */ void m334lambda$getSubscribeUserList$1$iorongimlibNativeClient(SubscribeEventRequest subscribeEventRequest, int i, int i2, IProgressResultCallback iProgressResultCallback) {
        handleProgressResultCallbackComplete(renderBatchSubscribeInfoEvent(this.nativeObj.GetSubscribeUserList(subscribeEventRequest.getSubscribeType().getType(), i, i2), subscribeEventRequest.getSubscribeType() == SubscribeEvent.SubscribeType.ONLINE_STATUS), iProgressResultCallback);
    }

    public void getSubscribeStatusByUserIds(final SubscribeEventRequest request, final IProgressResultCallback callback) {
        if (!this.nativeObj.isSoLoadFinished()) {
            RLog.e(TAG, "Not call init, or so file load failed.");
            handleProgressResultCallbackFailure(IRongCoreEnum.CoreErrorCode.BIZ_ERROR_CLIENT_NOT_INIT.getValue(), callback);
        } else {
            WorkThreadPool.getInstance().execute(new IAction() { // from class: io.rong.imlib.NativeClient$$ExternalSyntheticLambda73
                @Override // io.rong.imlib.thread.IAction
                public final void action() {
                    this.f$0.m333lambda$getSubscribeStatusByUserIds$2$iorongimlibNativeClient(request, callback);
                }
            });
        }
    }

    /* renamed from: lambda$getSubscribeStatusByUserIds$2$io-rong-imlib-NativeClient, reason: not valid java name */
    /* synthetic */ void m333lambda$getSubscribeStatusByUserIds$2$iorongimlibNativeClient(final SubscribeEventRequest subscribeEventRequest, final IProgressResultCallback iProgressResultCallback) {
        int iGetSubscribeStatusByUserIds = this.nativeObj.GetSubscribeStatusByUserIds(new int[]{subscribeEventRequest.getSubscribeType().getType()}, (String[]) subscribeEventRequest.getUserIds().toArray(new String[0]), new NativeObject.GetSubscribeStatusCallback() { // from class: io.rong.imlib.NativeClient.189
            @Override // io.rong.imlib.NativeObject.GetSubscribeStatusCallback
            public void OnGetSubscribeStatusComplete(int code, NativeObject.SubscribeEvent[] items) {
                if (code == 0) {
                    NativeClient.this.handleProgressResultCallbackComplete(NativeClient.this.renderBatchSubscribeInfoEvent(items, subscribeEventRequest.getSubscribeType() == SubscribeEvent.SubscribeType.ONLINE_STATUS), iProgressResultCallback);
                } else {
                    NativeClient.this.handleProgressResultCallbackFailure(code, iProgressResultCallback);
                }
            }
        });
        if (iGetSubscribeStatusByUserIds != 0) {
            handleProgressResultCallbackFailure(iGetSubscribeStatusByUserIds, iProgressResultCallback);
        }
    }

    public void getSubscribeUsersOnlineStatus(final List<String> userIds, final IProgressResultCallback callback) {
        if (!this.nativeObj.isSoLoadFinished()) {
            RLog.e(TAG, "Not call init, or so file load failed.");
            handleProgressResultCallbackFailure(IRongCoreEnum.CoreErrorCode.BIZ_ERROR_CLIENT_NOT_INIT.getValue(), callback);
        } else {
            WorkThreadPool.getInstance().execute(new IAction() { // from class: io.rong.imlib.NativeClient$$ExternalSyntheticLambda5
                @Override // io.rong.imlib.thread.IAction
                public final void action() {
                    this.f$0.m335x682049d7(userIds, callback);
                }
            });
        }
    }

    /* renamed from: lambda$getSubscribeUsersOnlineStatus$3$io-rong-imlib-NativeClient, reason: not valid java name */
    /* synthetic */ void m335x682049d7(List list, final IProgressResultCallback iProgressResultCallback) {
        int iGetSubscribeStatusByUserIds = this.nativeObj.GetSubscribeStatusByUserIds(new int[]{SubscribeEvent.SubscribeType.ONLINE_STATUS.getType(), SubscribeEvent.SubscribeType.FRIEND_ONLINE_STATUS.getType()}, (String[]) list.toArray(new String[0]), new NativeObject.GetSubscribeStatusCallback() { // from class: io.rong.imlib.NativeClient.190
            @Override // io.rong.imlib.NativeObject.GetSubscribeStatusCallback
            public void OnGetSubscribeStatusComplete(int code, NativeObject.SubscribeEvent[] items) {
                if (code == 0) {
                    NativeClient.this.handleProgressResultCallbackComplete(NativeClient.this.renderSubscribeUserOnlineStatus(items), iProgressResultCallback);
                } else {
                    NativeClient.this.handleProgressResultCallbackFailure(code, iProgressResultCallback);
                }
            }
        });
        if (iGetSubscribeStatusByUserIds != 0) {
            handleProgressResultCallbackFailure(iGetSubscribeStatusByUserIds, iProgressResultCallback);
        }
    }

    public boolean isSubscribeEnabled(int subscribeType) {
        return NavigationCacheHelper.isSubscribeEnabled(mContext, subscribeType);
    }

    public boolean isUserProfileEnabled() {
        return NavigationCacheHelper.isUserProfileEnabled(mContext);
    }

    public void updateMyUserProfile(final UserProfile userProfile, final IUpdateUserProfileCallback callback) {
        if (!this.nativeObj.isSoLoadFinished()) {
            RLog.e(TAG, "Not call init, or so file load failed.");
            handleUpdateUserProfileCallbackFailure(IRongCoreEnum.CoreErrorCode.BIZ_ERROR_CLIENT_NOT_INIT.getValue(), Collections.EMPTY_LIST, callback);
        } else {
            WorkThreadPool.getInstance().execute(new IAction() { // from class: io.rong.imlib.NativeClient$$ExternalSyntheticLambda18
                @Override // io.rong.imlib.thread.IAction
                public final void action() {
                    this.f$0.m380lambda$updateMyUserProfile$5$iorongimlibNativeClient(userProfile, callback);
                }
            });
        }
    }

    /* renamed from: lambda$updateMyUserProfile$5$io-rong-imlib-NativeClient, reason: not valid java name */
    /* synthetic */ void m380lambda$updateMyUserProfile$5$iorongimlibNativeClient(UserProfile userProfile, final IUpdateUserProfileCallback iUpdateUserProfileCallback) {
        this.nativeObj.UpdateUserProfile(convertProfile(userProfile.getUserProfile()), convertProfile(userProfile.getUserExtProfile()), new NativeObject.UpdateUserProfileCallback() { // from class: io.rong.imlib.NativeClient$$ExternalSyntheticLambda51
            @Override // io.rong.imlib.NativeObject.UpdateUserProfileCallback
            public final void OnUpdateUserProfileComplete(int i, String[] strArr) {
                this.f$0.m379lambda$updateMyUserProfile$4$iorongimlibNativeClient(iUpdateUserProfileCallback, i, strArr);
            }
        });
    }

    /* renamed from: lambda$updateMyUserProfile$4$io-rong-imlib-NativeClient, reason: not valid java name */
    /* synthetic */ void m379lambda$updateMyUserProfile$4$iorongimlibNativeClient(IUpdateUserProfileCallback iUpdateUserProfileCallback, int i, String[] strArr) {
        if (i == 0) {
            handleUpdateUserProfileCallbackComplete(iUpdateUserProfileCallback);
        } else {
            handleUpdateUserProfileCallbackFailure(i, Arrays.asList(strArr), iUpdateUserProfileCallback);
        }
    }

    public void getUserProfiles(final List<String> userIdList, final IProgressResultCallback callback) {
        if (!this.nativeObj.isSoLoadFinished()) {
            RLog.e(TAG, "Not call init, or so file load failed.");
            handleProgressResultCallbackFailure(IRongCoreEnum.CoreErrorCode.BIZ_ERROR_CLIENT_NOT_INIT.getValue(), callback);
        } else {
            WorkThreadPool.getInstance().execute(new IAction() { // from class: io.rong.imlib.NativeClient$$ExternalSyntheticLambda2
                @Override // io.rong.imlib.thread.IAction
                public final void action() {
                    this.f$0.m336lambda$getUserProfiles$6$iorongimlibNativeClient(userIdList, callback);
                }
            });
        }
    }

    /* renamed from: lambda$getUserProfiles$6$io-rong-imlib-NativeClient, reason: not valid java name */
    /* synthetic */ void m336lambda$getUserProfiles$6$iorongimlibNativeClient(List list, IProgressResultCallback iProgressResultCallback) {
        this.nativeObj.GetUserProfiles((String[]) list.toArray(new String[0]), new AnonymousClass191(iProgressResultCallback));
    }

    /* renamed from: io.rong.imlib.NativeClient$191, reason: invalid class name */
    class AnonymousClass191 implements NativeObject.GetUserProfilesCallback {
        final /* synthetic */ IProgressResultCallback val$callback;

        AnonymousClass191(final IProgressResultCallback val$callback) {
            this.val$callback = val$callback;
        }

        @Override // io.rong.imlib.NativeObject.GetUserProfilesCallback
        public void OnGetUserProfilesComplete(int code, NativeObject.UserProfile[] data) {
            if (code != 0) {
                NativeClient.this.handleProgressResultCallbackFailure(code, this.val$callback);
            } else {
                NativeClient nativeClient = NativeClient.this;
                nativeClient.handleProgressResultCallbackComplete(nativeClient.convert(data, new DataConvert() { // from class: io.rong.imlib.NativeClient$191$$ExternalSyntheticLambda0
                    @Override // io.rong.common.DataConvert
                    public final Object convert(Object obj) {
                        return this.f$0.m387x2dfd2893((NativeObject.UserProfile) obj);
                    }
                }), this.val$callback);
            }
        }

        /* renamed from: lambda$OnGetUserProfilesComplete$0$io-rong-imlib-NativeClient$191, reason: not valid java name */
        /* synthetic */ UserProfile m387x2dfd2893(NativeObject.UserProfile userProfile) {
            return NativeClient.this.convert(userProfile);
        }
    }

    public void getMyUserProfile(final io.rong.imlib.IResultCallback callback) {
        if (!this.nativeObj.isSoLoadFinished()) {
            RLog.e(TAG, "Not call init, or so file load failed.");
            handleResultCallbackFailure(IRongCoreEnum.CoreErrorCode.BIZ_ERROR_CLIENT_NOT_INIT.getValue(), callback);
        } else {
            WorkThreadPool.getInstance().execute(new IAction() { // from class: io.rong.imlib.NativeClient$$ExternalSyntheticLambda36
                @Override // io.rong.imlib.thread.IAction
                public final void action() {
                    this.f$0.m331lambda$getMyUserProfile$7$iorongimlibNativeClient(callback);
                }
            });
        }
    }

    /* renamed from: lambda$getMyUserProfile$7$io-rong-imlib-NativeClient, reason: not valid java name */
    /* synthetic */ void m331lambda$getMyUserProfile$7$iorongimlibNativeClient(final io.rong.imlib.IResultCallback iResultCallback) {
        this.nativeObj.GetOwnUserProfile(new NativeObject.GetUserProfileCallback() { // from class: io.rong.imlib.NativeClient.192
            @Override // io.rong.imlib.NativeObject.GetUserProfileCallback
            public void OnGetUserProfileComplete(int code, NativeObject.UserProfile item) {
                if (code != 0) {
                    NativeClient.this.handleResultCallbackFailure(code, iResultCallback);
                } else {
                    NativeClient nativeClient = NativeClient.this;
                    nativeClient.handleResultCallbackComplete(nativeClient.convert(item), iResultCallback);
                }
            }
        });
    }

    public void updateMyUserProfileVisibility(final int visibility, final IBooleanCallback callback) {
        if (!this.nativeObj.isSoLoadFinished()) {
            RLog.e(TAG, "Not call init, or so file load failed.");
            handleBooleanCallbackFailure(IRongCoreEnum.CoreErrorCode.BIZ_ERROR_CLIENT_NOT_INIT.getValue(), callback);
        } else {
            WorkThreadPool.getInstance().execute(new IAction() { // from class: io.rong.imlib.NativeClient$$ExternalSyntheticLambda50
                @Override // io.rong.imlib.thread.IAction
                public final void action() {
                    this.f$0.m381x7410b450(visibility, callback);
                }
            });
        }
    }

    /* renamed from: lambda$updateMyUserProfileVisibility$8$io-rong-imlib-NativeClient, reason: not valid java name */
    /* synthetic */ void m381x7410b450(int i, final IBooleanCallback iBooleanCallback) {
        this.nativeObj.UpdateUserProfilePermission(i, new NativeObject.PublishAckListener() { // from class: io.rong.imlib.NativeClient.193
            @Override // io.rong.imlib.NativeObject.PublishAckListener
            public void operationComplete(int code, String msgUId, long sendTime) {
                if (code == 0) {
                    NativeClient.this.handleBooleanCallbackComplete(true, iBooleanCallback);
                } else {
                    NativeClient.this.handleBooleanCallbackFailure(code, iBooleanCallback);
                }
            }
        });
    }

    public void getMyUserProfileVisibility(final IIntegerCallback callback) {
        if (!this.nativeObj.isSoLoadFinished()) {
            RLog.e(TAG, "Not call init, or so file load failed.");
            handleIntegerCallbackFailure(IRongCoreEnum.CoreErrorCode.BIZ_ERROR_CLIENT_NOT_INIT.getValue(), callback);
        } else {
            WorkThreadPool.getInstance().execute(new IAction() { // from class: io.rong.imlib.NativeClient$$ExternalSyntheticLambda68
                @Override // io.rong.imlib.thread.IAction
                public final void action() {
                    this.f$0.m332lambda$getMyUserProfileVisibility$9$iorongimlibNativeClient(callback);
                }
            });
        }
    }

    /* renamed from: lambda$getMyUserProfileVisibility$9$io-rong-imlib-NativeClient, reason: not valid java name */
    /* synthetic */ void m332lambda$getMyUserProfileVisibility$9$iorongimlibNativeClient(final IIntegerCallback iIntegerCallback) {
        this.nativeObj.GetUserProfilePermission(new NativeObject.GetUserProfilePermissionCallback() { // from class: io.rong.imlib.NativeClient.194
            @Override // io.rong.imlib.NativeObject.GetUserProfilePermissionCallback
            public void OnGetUserProfilePermissionComplete(int code, int permission) {
                if (code == 0) {
                    NativeClient.this.handleIntegerCallbackComplete(permission, iIntegerCallback);
                } else {
                    NativeClient.this.handleIntegerCallbackFailure(code, iIntegerCallback);
                }
            }
        });
    }

    public void searchUserProfileByUniqueId(final String uniqueId, final io.rong.imlib.IResultCallback callback) {
        if (!this.nativeObj.isSoLoadFinished()) {
            RLog.e(TAG, "Not call init, or so file load failed.");
            handleResultCallbackFailure(IRongCoreEnum.CoreErrorCode.BIZ_ERROR_CLIENT_NOT_INIT.getValue(), callback);
        } else {
            WorkThreadPool.getInstance().execute(new IAction() { // from class: io.rong.imlib.NativeClient$$ExternalSyntheticLambda62
                @Override // io.rong.imlib.thread.IAction
                public final void action() {
                    this.f$0.m356lambda$searchUserProfileByUniqueId$10$iorongimlibNativeClient(uniqueId, callback);
                }
            });
        }
    }

    /* renamed from: lambda$searchUserProfileByUniqueId$10$io-rong-imlib-NativeClient, reason: not valid java name */
    /* synthetic */ void m356lambda$searchUserProfileByUniqueId$10$iorongimlibNativeClient(String str, final io.rong.imlib.IResultCallback iResultCallback) {
        this.nativeObj.GetUserProfileByUniqueId(str, new NativeObject.GetUserProfileCallback() { // from class: io.rong.imlib.NativeClient.195
            @Override // io.rong.imlib.NativeObject.GetUserProfileCallback
            public void OnGetUserProfileComplete(int code, NativeObject.UserProfile item) {
                if (code != 0) {
                    NativeClient.this.handleResultCallbackFailure(code, iResultCallback);
                } else {
                    NativeClient nativeClient = NativeClient.this;
                    nativeClient.handleResultCallbackComplete(nativeClient.convert(item), iResultCallback);
                }
            }
        });
    }

    public void setGroupEventListener(IGroupEventListener listener) {
        if (this.nativeObj.isSoLoadFinished()) {
            this.mGroupEventListener = listener;
            this.nativeObj.SetEntrustGroupListener(this.mNativeEntrustGroupListener);
        }
    }

    public void setFriendEventListener(IFriendEventListener listener) {
        if (this.nativeObj.isSoLoadFinished()) {
            this.mFriendEventListener = listener;
            this.nativeObj.SetFriendEventListener(this.mNativeFriendEventListener);
        }
    }

    public void createGroup(final GroupInfo groupInfo, final List<String> userIds, final IExamineCallback callback) {
        if (!this.nativeObj.isSoLoadFinished()) {
            RLog.e(TAG, "Not call init, or so file load failed.");
            handleExamineCallback(IRongCoreEnum.CoreErrorCode.BIZ_ERROR_CLIENT_NOT_INIT.getValue(), IRongCoreEnum.CoreErrorCode.BIZ_ERROR_CLIENT_NOT_INIT.getValue(), Collections.emptyList(), callback);
        } else {
            WorkThreadPool.executeTask(new IAction() { // from class: io.rong.imlib.NativeClient$$ExternalSyntheticLambda45
                @Override // io.rong.imlib.thread.IAction
                public final void action() {
                    this.f$0.m309lambda$createGroup$11$iorongimlibNativeClient(groupInfo, userIds, callback);
                }
            });
        }
    }

    /* renamed from: lambda$createGroup$11$io-rong-imlib-NativeClient, reason: not valid java name */
    /* synthetic */ void m309lambda$createGroup$11$iorongimlibNativeClient(GroupInfo groupInfo, List list, final IExamineCallback iExamineCallback) {
        int iCreateGroup = this.nativeObj.CreateGroup(groupInfo.getGroupId(), list != null ? (String[]) list.toArray(new String[0]) : null, convertProfile(groupInfo.getProfile()), convertProfile(groupInfo.getExtProfile()), new NativeObject.OperationStringVectorCallback() { // from class: io.rong.imlib.NativeClient.196
            @Override // io.rong.imlib.NativeObject.OperationStringVectorCallback
            public void OnOperationComplete(int code, int pCode, String context, String[] errorKeys) {
                NativeClient nativeClient = NativeClient.this;
                nativeClient.handleExamineCallback(code, pCode, nativeClient.mappingGroupErrorKeys(errorKeys), iExamineCallback);
            }
        });
        if (iCreateGroup != 0) {
            handleExamineCallback(iCreateGroup, iCreateGroup, Collections.emptyList(), iExamineCallback);
        }
    }

    public void updateGroupInfo(final GroupInfo groupInfo, final IExamineCallback callback) {
        if (!this.nativeObj.isSoLoadFinished()) {
            RLog.e(TAG, "Not call init, or so file load failed.");
            handleExamineCallback(IRongCoreEnum.CoreErrorCode.BIZ_ERROR_CLIENT_NOT_INIT.getValue(), IRongCoreEnum.CoreErrorCode.BIZ_ERROR_CLIENT_NOT_INIT.getValue(), Collections.emptyList(), callback);
        } else {
            WorkThreadPool.executeTask(new IAction() { // from class: io.rong.imlib.NativeClient$$ExternalSyntheticLambda48
                @Override // io.rong.imlib.thread.IAction
                public final void action() {
                    this.f$0.m376lambda$updateGroupInfo$12$iorongimlibNativeClient(groupInfo, callback);
                }
            });
        }
    }

    /* renamed from: lambda$updateGroupInfo$12$io-rong-imlib-NativeClient, reason: not valid java name */
    /* synthetic */ void m376lambda$updateGroupInfo$12$iorongimlibNativeClient(GroupInfo groupInfo, final IExamineCallback iExamineCallback) {
        int iUpdateGroupInfo = this.nativeObj.UpdateGroupInfo(groupInfo.getGroupId(), convertProfile(groupInfo.getProfile()), convertProfile(groupInfo.getExtProfile()), new NativeObject.OperationStringVectorCallback() { // from class: io.rong.imlib.NativeClient.197
            @Override // io.rong.imlib.NativeObject.OperationStringVectorCallback
            public void OnOperationComplete(int code, int pCode, String context, String[] errorKeys) {
                NativeClient nativeClient = NativeClient.this;
                nativeClient.handleExamineCallback(code, pCode, nativeClient.mappingGroupErrorKeys(errorKeys), iExamineCallback);
            }
        });
        if (iUpdateGroupInfo != 0) {
            handleExamineCallback(iUpdateGroupInfo, iUpdateGroupInfo, Collections.emptyList(), iExamineCallback);
        }
    }

    public void getGroupsInfo(final List<String> groupIds, final IProgressResultCallback callback) {
        if (!this.nativeObj.isSoLoadFinished()) {
            RLog.e(TAG, "Not call init, or so file load failed.");
            handleProgressResultCallbackFailure(IRongCoreEnum.CoreErrorCode.BIZ_ERROR_CLIENT_NOT_INIT.getValue(), callback);
        } else {
            WorkThreadPool.executeTask(new IAction() { // from class: io.rong.imlib.NativeClient.198
                @Override // io.rong.imlib.thread.IAction
                public void action() {
                    int iGetGroupInfoByIds = NativeClient.this.nativeObj.GetGroupInfoByIds((String[]) groupIds.toArray(new String[0]), new AnonymousClass1());
                    if (iGetGroupInfoByIds != 0) {
                        NativeClient.this.handleProgressResultCallbackFailure(iGetGroupInfoByIds, callback);
                    }
                }

                /* renamed from: io.rong.imlib.NativeClient$198$1, reason: invalid class name */
                class AnonymousClass1 implements NativeObject.GetGroupInfoCallback {
                    AnonymousClass1() {
                    }

                    @Override // io.rong.imlib.NativeObject.GetGroupInfoCallback
                    public void OnGetGroupInfoComplete(int code, String pageToken, int count, NativeObject.GroupInfo[] data) {
                        if (code == 0) {
                            NativeClient.this.handleProgressResultCallbackComplete(NativeClient.this.convert(data, new DataConvert() { // from class: io.rong.imlib.NativeClient$198$1$$ExternalSyntheticLambda0
                                @Override // io.rong.common.DataConvert
                                public final Object convert(Object obj) {
                                    return this.f$0.m388lambda$OnGetGroupInfoComplete$0$iorongimlibNativeClient$198$1((NativeObject.GroupInfo) obj);
                                }
                            }), callback);
                        } else {
                            NativeClient.this.handleProgressResultCallbackFailure(code, callback);
                        }
                    }

                    /* renamed from: lambda$OnGetGroupInfoComplete$0$io-rong-imlib-NativeClient$198$1, reason: not valid java name */
                    /* synthetic */ GroupInfo m388lambda$OnGetGroupInfoComplete$0$iorongimlibNativeClient$198$1(NativeObject.GroupInfo groupInfo) {
                        return NativeClient.this.convert(groupInfo);
                    }
                }
            });
        }
    }

    public void kickGroupMembers(final String groupId, final List<String> userIds, final QuitGroupConfig config, final IOperationCallback callback) {
        if (!this.nativeObj.isSoLoadFinished()) {
            RLog.e(TAG, "Not call init, or so file load failed.");
            handleOperationCallback(IRongCoreEnum.CoreErrorCode.BIZ_ERROR_CLIENT_NOT_INIT.getValue(), callback);
        } else {
            WorkThreadPool.executeTask(new IAction() { // from class: io.rong.imlib.NativeClient$$ExternalSyntheticLambda6
                @Override // io.rong.imlib.thread.IAction
                public final void action() {
                    this.f$0.m346lambda$kickGroupMembers$14$iorongimlibNativeClient(groupId, userIds, config, callback);
                }
            });
        }
    }

    /* renamed from: lambda$kickGroupMembers$14$io-rong-imlib-NativeClient, reason: not valid java name */
    /* synthetic */ void m346lambda$kickGroupMembers$14$iorongimlibNativeClient(String str, List list, QuitGroupConfig quitGroupConfig, final IOperationCallback iOperationCallback) {
        int iKickOutGroupMember = this.nativeObj.KickOutGroupMember(str, (String[]) list.toArray(new String[0]), new NativeObject.QuitGroupConfig(quitGroupConfig), new NativeObject.OperationCallback() { // from class: io.rong.imlib.NativeClient$$ExternalSyntheticLambda55
            @Override // io.rong.imlib.NativeObject.OperationCallback
            public final void OnOperationComplete(int i, int i2, String str2) {
                this.f$0.m345lambda$kickGroupMembers$13$iorongimlibNativeClient(iOperationCallback, i, i2, str2);
            }
        });
        if (iKickOutGroupMember != 0) {
            handleOperationCallback(iKickOutGroupMember, iOperationCallback);
        }
    }

    /* renamed from: lambda$kickGroupMembers$13$io-rong-imlib-NativeClient, reason: not valid java name */
    /* synthetic */ void m345lambda$kickGroupMembers$13$iorongimlibNativeClient(IOperationCallback iOperationCallback, int i, int i2, String str) {
        handleOperationCallback(i, iOperationCallback);
    }

    public void quitGroup(final String groupId, final QuitGroupConfig config, final IOperationCallback callback) {
        if (!this.nativeObj.isSoLoadFinished()) {
            RLog.e(TAG, "Not call init, or so file load failed.");
            handleOperationCallback(IRongCoreEnum.CoreErrorCode.BIZ_ERROR_CLIENT_NOT_INIT.getValue(), callback);
        } else {
            WorkThreadPool.executeTask(new IAction() { // from class: io.rong.imlib.NativeClient$$ExternalSyntheticLambda24
                @Override // io.rong.imlib.thread.IAction
                public final void action() {
                    this.f$0.m349lambda$quitGroup$16$iorongimlibNativeClient(groupId, config, callback);
                }
            });
        }
    }

    /* renamed from: lambda$quitGroup$16$io-rong-imlib-NativeClient, reason: not valid java name */
    /* synthetic */ void m349lambda$quitGroup$16$iorongimlibNativeClient(String str, QuitGroupConfig quitGroupConfig, final IOperationCallback iOperationCallback) {
        int iQuitGroup = this.nativeObj.QuitGroup(str, new NativeObject.QuitGroupConfig(quitGroupConfig), new NativeObject.OperationCallback() { // from class: io.rong.imlib.NativeClient$$ExternalSyntheticLambda58
            @Override // io.rong.imlib.NativeObject.OperationCallback
            public final void OnOperationComplete(int i, int i2, String str2) {
                this.f$0.m348lambda$quitGroup$15$iorongimlibNativeClient(iOperationCallback, i, i2, str2);
            }
        });
        if (iQuitGroup != 0) {
            handleOperationCallback(iQuitGroup, iOperationCallback);
        }
    }

    /* renamed from: lambda$quitGroup$15$io-rong-imlib-NativeClient, reason: not valid java name */
    /* synthetic */ void m348lambda$quitGroup$15$iorongimlibNativeClient(IOperationCallback iOperationCallback, int i, int i2, String str) {
        handleOperationCallback(i, iOperationCallback);
    }

    public void dismissGroup(final String groupId, final IOperationCallback callback) {
        if (!this.nativeObj.isSoLoadFinished()) {
            RLog.e(TAG, "Not call init, or so file load failed.");
            handleOperationCallback(IRongCoreEnum.CoreErrorCode.BIZ_ERROR_CLIENT_NOT_INIT.getValue(), callback);
        } else {
            WorkThreadPool.executeTask(new IAction() { // from class: io.rong.imlib.NativeClient$$ExternalSyntheticLambda32
                @Override // io.rong.imlib.thread.IAction
                public final void action() {
                    this.f$0.m315lambda$dismissGroup$18$iorongimlibNativeClient(groupId, callback);
                }
            });
        }
    }

    /* renamed from: lambda$dismissGroup$18$io-rong-imlib-NativeClient, reason: not valid java name */
    /* synthetic */ void m315lambda$dismissGroup$18$iorongimlibNativeClient(String str, final IOperationCallback iOperationCallback) {
        int iDisbandGroup = this.nativeObj.DisbandGroup(str, new NativeObject.OperationCallback() { // from class: io.rong.imlib.NativeClient$$ExternalSyntheticLambda71
            @Override // io.rong.imlib.NativeObject.OperationCallback
            public final void OnOperationComplete(int i, int i2, String str2) {
                this.f$0.m314lambda$dismissGroup$17$iorongimlibNativeClient(iOperationCallback, i, i2, str2);
            }
        });
        if (iDisbandGroup != 0) {
            handleOperationCallback(iDisbandGroup, iOperationCallback);
        }
    }

    /* renamed from: lambda$dismissGroup$17$io-rong-imlib-NativeClient, reason: not valid java name */
    /* synthetic */ void m314lambda$dismissGroup$17$iorongimlibNativeClient(IOperationCallback iOperationCallback, int i, int i2, String str) {
        handleOperationCallback(i, iOperationCallback);
    }

    public void transferGroupOwner(final String groupId, final String newOwnerId, final boolean quitGroup, final QuitGroupConfig config, final IOperationCallback callback) {
        if (!this.nativeObj.isSoLoadFinished()) {
            RLog.e(TAG, "Not call init, or so file load failed.");
            handleOperationCallback(IRongCoreEnum.CoreErrorCode.BIZ_ERROR_CLIENT_NOT_INIT.getValue(), callback);
        } else {
            WorkThreadPool.executeTask(new IAction() { // from class: io.rong.imlib.NativeClient$$ExternalSyntheticLambda8
                @Override // io.rong.imlib.thread.IAction
                public final void action() {
                    this.f$0.m371lambda$transferGroupOwner$20$iorongimlibNativeClient(groupId, newOwnerId, quitGroup, config, callback);
                }
            });
        }
    }

    /* renamed from: lambda$transferGroupOwner$20$io-rong-imlib-NativeClient, reason: not valid java name */
    /* synthetic */ void m371lambda$transferGroupOwner$20$iorongimlibNativeClient(String str, String str2, boolean z, QuitGroupConfig quitGroupConfig, final IOperationCallback iOperationCallback) {
        int iTransferGroup = this.nativeObj.TransferGroup(str, str2, z, new NativeObject.QuitGroupConfig(quitGroupConfig), new NativeObject.OperationCallback() { // from class: io.rong.imlib.NativeClient$$ExternalSyntheticLambda49
            @Override // io.rong.imlib.NativeObject.OperationCallback
            public final void OnOperationComplete(int i, int i2, String str3) {
                this.f$0.m370lambda$transferGroupOwner$19$iorongimlibNativeClient(iOperationCallback, i, i2, str3);
            }
        });
        if (iTransferGroup != 0) {
            handleOperationCallback(iTransferGroup, iOperationCallback);
        }
    }

    /* renamed from: lambda$transferGroupOwner$19$io-rong-imlib-NativeClient, reason: not valid java name */
    /* synthetic */ void m370lambda$transferGroupOwner$19$iorongimlibNativeClient(IOperationCallback iOperationCallback, int i, int i2, String str) {
        handleOperationCallback(i, iOperationCallback);
    }

    public void updateGroupManagers(final String groupId, final List<String> userIds, final boolean isAddManager, final IOperationCallback callback) {
        if (!this.nativeObj.isSoLoadFinished()) {
            RLog.e(TAG, "Not call init, or so file load failed.");
            handleOperationCallback(IRongCoreEnum.CoreErrorCode.BIZ_ERROR_CLIENT_NOT_INIT.getValue(), callback);
        } else {
            WorkThreadPool.executeTask(new IAction() { // from class: io.rong.imlib.NativeClient$$ExternalSyntheticLambda26
                @Override // io.rong.imlib.thread.IAction
                public final void action() {
                    this.f$0.m378lambda$updateGroupManagers$22$iorongimlibNativeClient(groupId, userIds, isAddManager, callback);
                }
            });
        }
    }

    /* renamed from: lambda$updateGroupManagers$22$io-rong-imlib-NativeClient, reason: not valid java name */
    /* synthetic */ void m378lambda$updateGroupManagers$22$iorongimlibNativeClient(String str, List list, boolean z, final IOperationCallback iOperationCallback) {
        int iUpdateGroupAdmins = this.nativeObj.UpdateGroupAdmins(str, (String[]) list.toArray(new String[0]), z ? 1 : 2, new NativeObject.OperationCallback() { // from class: io.rong.imlib.NativeClient$$ExternalSyntheticLambda61
            @Override // io.rong.imlib.NativeObject.OperationCallback
            public final void OnOperationComplete(int i, int i2, String str2) {
                this.f$0.m377lambda$updateGroupManagers$21$iorongimlibNativeClient(iOperationCallback, i, i2, str2);
            }
        });
        if (iUpdateGroupAdmins != 0) {
            handleOperationCallback(iUpdateGroupAdmins, iOperationCallback);
        }
    }

    /* renamed from: lambda$updateGroupManagers$21$io-rong-imlib-NativeClient, reason: not valid java name */
    /* synthetic */ void m377lambda$updateGroupManagers$21$iorongimlibNativeClient(IOperationCallback iOperationCallback, int i, int i2, String str) {
        handleOperationCallback(i, iOperationCallback);
    }

    public void getGroupMembersByRole(final String groupId, final int role, final PagingQueryOption option, final IPageResultCallback callback) {
        if (!this.nativeObj.isSoLoadFinished()) {
            RLog.e(TAG, "Not call init, or so file load failed.");
            handlePageResultCallbackFailure(IRongCoreEnum.CoreErrorCode.BIZ_ERROR_CLIENT_NOT_INIT.getValue(), callback);
        } else {
            WorkThreadPool.executeTask(new IAction() { // from class: io.rong.imlib.NativeClient.199
                @Override // io.rong.imlib.thread.IAction
                public void action() {
                    int iGetGroupMembers = NativeClient.this.nativeObj.GetGroupMembers(groupId, NativeClient.this.getRolesNative(role), option.getPageToken(), option.getCount(), option.getOrderValue(), FilterRobotType.ALL.getValue(), new AnonymousClass1());
                    if (iGetGroupMembers != 0) {
                        NativeClient.this.handlePageResultCallbackFailure(iGetGroupMembers, callback);
                    }
                }

                /* renamed from: io.rong.imlib.NativeClient$199$1, reason: invalid class name */
                class AnonymousClass1 implements NativeObject.GetGroupMembersCallback {
                    AnonymousClass1() {
                    }

                    @Override // io.rong.imlib.NativeObject.GetGroupMembersCallback
                    public void OnGetGroupMembersComplete(int code, String pageToken, int count, NativeObject.GroupMemberInfo[] data) {
                        if (code == 0) {
                            NativeClient.this.handlePageResultCallbackComplete(NativeClient.this.convert(data, new DataConvert() { // from class: io.rong.imlib.NativeClient$199$1$$ExternalSyntheticLambda0
                                @Override // io.rong.common.DataConvert
                                public final Object convert(Object obj) {
                                    return this.f$0.m389x3091c83((NativeObject.GroupMemberInfo) obj);
                                }
                            }), pageToken, count, callback);
                        } else {
                            NativeClient.this.handlePageResultCallbackFailure(code, callback);
                        }
                    }

                    /* renamed from: lambda$OnGetGroupMembersComplete$0$io-rong-imlib-NativeClient$199$1, reason: not valid java name */
                    /* synthetic */ GroupMemberInfo m389x3091c83(NativeObject.GroupMemberInfo groupMemberInfo) {
                        return NativeClient.this.convert(groupMemberInfo);
                    }
                }
            });
        }
    }

    /* JADX INFO: Access modifiers changed from: private */
    public int[] getRolesNative(int role) {
        return role == GroupMemberRole.Undef.ordinal() ? new int[]{GroupMemberRole.Normal.ordinal(), GroupMemberRole.Manager.ordinal(), GroupMemberRole.Owner.ordinal()} : new int[]{role};
    }

    public void getGroupMembers(final String groupId, final List<String> userIds, final IProgressResultCallback callback) {
        if (!this.nativeObj.isSoLoadFinished()) {
            RLog.e(TAG, "Not call init, or so file load failed.");
            handleProgressResultCallbackFailure(IRongCoreEnum.CoreErrorCode.BIZ_ERROR_CLIENT_NOT_INIT.getValue(), callback);
        } else {
            WorkThreadPool.executeTask(new IAction() { // from class: io.rong.imlib.NativeClient.200
                @Override // io.rong.imlib.thread.IAction
                public void action() {
                    int iGetGroupMembersByIds = NativeClient.this.nativeObj.GetGroupMembersByIds(groupId, (String[]) userIds.toArray(new String[0]), new AnonymousClass1());
                    if (iGetGroupMembersByIds != 0) {
                        NativeClient.this.handleProgressResultCallbackFailure(iGetGroupMembersByIds, callback);
                    }
                }

                /* renamed from: io.rong.imlib.NativeClient$200$1, reason: invalid class name */
                class AnonymousClass1 implements NativeObject.GetGroupMembersCallback {
                    AnonymousClass1() {
                    }

                    @Override // io.rong.imlib.NativeObject.GetGroupMembersCallback
                    public void OnGetGroupMembersComplete(int code, String pageToken, int count, NativeObject.GroupMemberInfo[] data) {
                        if (code == 0) {
                            NativeClient.this.handleProgressResultCallbackComplete(NativeClient.this.convert(data, new DataConvert() { // from class: io.rong.imlib.NativeClient$200$1$$ExternalSyntheticLambda0
                                @Override // io.rong.common.DataConvert
                                public final Object convert(Object obj) {
                                    return this.f$0.m390x312fae4((NativeObject.GroupMemberInfo) obj);
                                }
                            }), callback);
                        } else {
                            NativeClient.this.handleProgressResultCallbackFailure(code, callback);
                        }
                    }

                    /* renamed from: lambda$OnGetGroupMembersComplete$0$io-rong-imlib-NativeClient$200$1, reason: not valid java name */
                    /* synthetic */ GroupMemberInfo m390x312fae4(NativeObject.GroupMemberInfo groupMemberInfo) {
                        return NativeClient.this.convert(groupMemberInfo);
                    }
                }
            });
        }
    }

    public void setGroupMemberInfo(final String groupId, final String userId, final String nickname, final String extra, final IExamineCallback callback) {
        if (!this.nativeObj.isSoLoadFinished()) {
            RLog.e(TAG, "Not call init, or so file load failed.");
            handleExamineCallback(IRongCoreEnum.CoreErrorCode.BIZ_ERROR_CLIENT_NOT_INIT.getValue(), IRongCoreEnum.CoreErrorCode.BIZ_ERROR_CLIENT_NOT_INIT.getValue(), Collections.emptyList(), callback);
        } else {
            WorkThreadPool.executeTask(new IAction() { // from class: io.rong.imlib.NativeClient$$ExternalSyntheticLambda20
                @Override // io.rong.imlib.thread.IAction
                public final void action() {
                    this.f$0.m364lambda$setGroupMemberInfo$24$iorongimlibNativeClient(groupId, userId, nickname, extra, callback);
                }
            });
        }
    }

    /* renamed from: lambda$setGroupMemberInfo$24$io-rong-imlib-NativeClient, reason: not valid java name */
    /* synthetic */ void m364lambda$setGroupMemberInfo$24$iorongimlibNativeClient(String str, String str2, String str3, String str4, final IExamineCallback iExamineCallback) {
        int iUpdateGroupMemberInfo = this.nativeObj.UpdateGroupMemberInfo(str, str2, str3 != null ? str3 : "", str4 != null ? str4 : "", new NativeObject.OperationStringVectorCallback() { // from class: io.rong.imlib.NativeClient$$ExternalSyntheticLambda66
            @Override // io.rong.imlib.NativeObject.OperationStringVectorCallback
            public final void OnOperationComplete(int i, int i2, String str5, String[] strArr) {
                this.f$0.m363lambda$setGroupMemberInfo$23$iorongimlibNativeClient(iExamineCallback, i, i2, str5, strArr);
            }
        });
        if (iUpdateGroupMemberInfo != 0) {
            handleExamineCallback(iUpdateGroupMemberInfo, iUpdateGroupMemberInfo, Collections.emptyList(), iExamineCallback);
        }
    }

    /* renamed from: lambda$setGroupMemberInfo$23$io-rong-imlib-NativeClient, reason: not valid java name */
    /* synthetic */ void m363lambda$setGroupMemberInfo$23$iorongimlibNativeClient(IExamineCallback iExamineCallback, int i, int i2, String str, String[] strArr) {
        handleExamineCallback(i, i, Arrays.asList(strArr), iExamineCallback);
    }

    public void searchGroupMembers(final String groupId, final String nickname, final PagingQueryOption option, final IPageResultCallback callback) {
        if (!this.nativeObj.isSoLoadFinished()) {
            RLog.e(TAG, "Not call init, or so file load failed.");
            handlePageResultCallbackFailure(IRongCoreEnum.CoreErrorCode.BIZ_ERROR_CLIENT_NOT_INIT.getValue(), callback);
        } else {
            WorkThreadPool.executeTask(new IAction() { // from class: io.rong.imlib.NativeClient.201
                @Override // io.rong.imlib.thread.IAction
                public void action() {
                    int iGetGroupMembersByNickname = NativeClient.this.nativeObj.GetGroupMembersByNickname(groupId, nickname, option.getPageToken(), option.getCount(), option.getOrderValue(), new AnonymousClass1());
                    if (iGetGroupMembersByNickname != 0) {
                        NativeClient.this.handlePageResultCallbackFailure(iGetGroupMembersByNickname, callback);
                    }
                }

                /* renamed from: io.rong.imlib.NativeClient$201$1, reason: invalid class name */
                class AnonymousClass1 implements NativeObject.GetGroupMembersCallback {
                    AnonymousClass1() {
                    }

                    @Override // io.rong.imlib.NativeObject.GetGroupMembersCallback
                    public void OnGetGroupMembersComplete(int code, String pageToken, int count, NativeObject.GroupMemberInfo[] data) {
                        if (code == 0) {
                            NativeClient.this.handlePageResultCallbackComplete(NativeClient.this.convert(data, new DataConvert() { // from class: io.rong.imlib.NativeClient$201$1$$ExternalSyntheticLambda0
                                @Override // io.rong.common.DataConvert
                                public final Object convert(Object obj) {
                                    return this.f$0.m391x312fea5((NativeObject.GroupMemberInfo) obj);
                                }
                            }), pageToken, count, callback);
                        } else {
                            NativeClient.this.handlePageResultCallbackFailure(code, callback);
                        }
                    }

                    /* renamed from: lambda$OnGetGroupMembersComplete$0$io-rong-imlib-NativeClient$201$1, reason: not valid java name */
                    /* synthetic */ GroupMemberInfo m391x312fea5(NativeObject.GroupMemberInfo groupMemberInfo) {
                        return NativeClient.this.convert(groupMemberInfo);
                    }
                }
            });
        }
    }

    public void joinGroup(final String groupId, final IOperationCallbackEx callback) {
        if (!this.nativeObj.isSoLoadFinished()) {
            RLog.e(TAG, "Not call init, or so file load failed.");
            handleOperationExCallback(IRongCoreEnum.CoreErrorCode.BIZ_ERROR_CLIENT_NOT_INIT.getValue(), callback);
        } else {
            WorkThreadPool.executeTask(new IAction() { // from class: io.rong.imlib.NativeClient$$ExternalSyntheticLambda56
                @Override // io.rong.imlib.thread.IAction
                public final void action() {
                    this.f$0.m344lambda$joinGroup$26$iorongimlibNativeClient(groupId, callback);
                }
            });
        }
    }

    /* renamed from: lambda$joinGroup$26$io-rong-imlib-NativeClient, reason: not valid java name */
    /* synthetic */ void m344lambda$joinGroup$26$iorongimlibNativeClient(String str, final IOperationCallbackEx iOperationCallbackEx) {
        int iJoinGroup = this.nativeObj.JoinGroup(str, new NativeObject.OperationCallback() { // from class: io.rong.imlib.NativeClient$$ExternalSyntheticLambda42
            @Override // io.rong.imlib.NativeObject.OperationCallback
            public final void OnOperationComplete(int i, int i2, String str2) {
                this.f$0.m343lambda$joinGroup$25$iorongimlibNativeClient(iOperationCallbackEx, i, i2, str2);
            }
        });
        if (iJoinGroup != 0) {
            handleOperationExCallback(iJoinGroup, iOperationCallbackEx);
        }
    }

    public void inviteUsersToGroup(final String groupId, final List<String> userIds, final IOperationCallbackEx callback) {
        if (!this.nativeObj.isSoLoadFinished()) {
            RLog.e(TAG, "Not call init, or so file load failed.");
            handleOperationExCallback(IRongCoreEnum.CoreErrorCode.BIZ_ERROR_CLIENT_NOT_INIT.getValue(), callback);
        } else {
            WorkThreadPool.executeTask(new IAction() { // from class: io.rong.imlib.NativeClient$$ExternalSyntheticLambda13
                @Override // io.rong.imlib.thread.IAction
                public final void action() {
                    this.f$0.m342lambda$inviteUsersToGroup$28$iorongimlibNativeClient(groupId, userIds, callback);
                }
            });
        }
    }

    /* renamed from: lambda$inviteUsersToGroup$28$io-rong-imlib-NativeClient, reason: not valid java name */
    /* synthetic */ void m342lambda$inviteUsersToGroup$28$iorongimlibNativeClient(String str, List list, final IOperationCallbackEx iOperationCallbackEx) {
        int iInviteUsersToGroup = this.nativeObj.InviteUsersToGroup(str, (String[]) list.toArray(new String[0]), new NativeObject.OperationCallback() { // from class: io.rong.imlib.NativeClient$$ExternalSyntheticLambda65
            @Override // io.rong.imlib.NativeObject.OperationCallback
            public final void OnOperationComplete(int i, int i2, String str2) {
                this.f$0.m341lambda$inviteUsersToGroup$27$iorongimlibNativeClient(iOperationCallbackEx, i, i2, str2);
            }
        });
        if (iInviteUsersToGroup != 0) {
            handleOperationExCallback(iInviteUsersToGroup, iOperationCallbackEx);
        }
    }

    public void handleGroupInvite(final String groupId, final String joinId, final String inviterUserId, final String reason, final boolean isAgree, final boolean isAdmin, final IOperationCallbackEx callback) {
        if (!this.nativeObj.isSoLoadFinished()) {
            RLog.e(TAG, "Not call init, or so file load failed.");
            handleOperationExCallback(IRongCoreEnum.CoreErrorCode.BIZ_ERROR_CLIENT_NOT_INIT.getValue(), callback);
        } else {
            WorkThreadPool.executeTask(new IAction() { // from class: io.rong.imlib.NativeClient$$ExternalSyntheticLambda23
                @Override // io.rong.imlib.thread.IAction
                public final void action() {
                    this.f$0.m340lambda$handleGroupInvite$30$iorongimlibNativeClient(groupId, isAdmin, joinId, inviterUserId, isAgree, reason, callback);
                }
            });
        }
    }

    /* renamed from: lambda$handleGroupInvite$30$io-rong-imlib-NativeClient, reason: not valid java name */
    /* synthetic */ void m340lambda$handleGroupInvite$30$iorongimlibNativeClient(String str, boolean z, String str2, String str3, boolean z2, String str4, final IOperationCallbackEx iOperationCallbackEx) {
        NativeObject nativeObject = this.nativeObj;
        if (!z) {
            str2 = "";
        }
        NativeObject.OperationCallback operationCallback = new NativeObject.OperationCallback() { // from class: io.rong.imlib.NativeClient$$ExternalSyntheticLambda11
            @Override // io.rong.imlib.NativeObject.OperationCallback
            public final void OnOperationComplete(int i, int i2, String str5) {
                this.f$0.m339lambda$handleGroupInvite$29$iorongimlibNativeClient(iOperationCallbackEx, i, i2, str5);
            }
        };
        int iHandleGroupInvite = nativeObject.HandleGroupInvite(str, str2, str3, z2 ? 1 : 0, z ? 1 : 0, str4, operationCallback);
        if (iHandleGroupInvite != 0) {
            handleOperationExCallback(iHandleGroupInvite, iOperationCallbackEx);
        }
    }

    public void getGroupApplications(final PagingQueryOption option, final int[] directionArray, final int[] statusArray, final IPageResultCallback callback) {
        if (!this.nativeObj.isSoLoadFinished()) {
            RLog.e(TAG, "Not call init, or so file load failed.");
            handlePageResultCallbackFailure(IRongCoreEnum.CoreErrorCode.BIZ_ERROR_CLIENT_NOT_INIT.getValue(), callback);
        } else {
            WorkThreadPool.executeTask(new IAction() { // from class: io.rong.imlib.NativeClient.202
                @Override // io.rong.imlib.thread.IAction
                public void action() {
                    int iGetGroupRequests = NativeClient.this.nativeObj.GetGroupRequests(directionArray, statusArray, "", option.getPageToken(), option.getCount(), option.getOrderValue(), new AnonymousClass1());
                    if (iGetGroupRequests != 0) {
                        NativeClient.this.handlePageResultCallbackFailure(iGetGroupRequests, callback);
                    }
                }

                /* renamed from: io.rong.imlib.NativeClient$202$1, reason: invalid class name */
                class AnonymousClass1 implements NativeObject.GetGroupRequestsCallback {
                    AnonymousClass1() {
                    }

                    @Override // io.rong.imlib.NativeObject.GetGroupRequestsCallback
                    public void OnGetGroupRequestsComplete(int code, String pageToken, int count, NativeObject.GroupRequestInfo[] data) {
                        if (code == 0) {
                            NativeClient.this.handlePageResultCallbackComplete(NativeClient.this.convert(data, new DataConvert() { // from class: io.rong.imlib.NativeClient$202$1$$ExternalSyntheticLambda0
                                @Override // io.rong.common.DataConvert
                                public final Object convert(Object obj) {
                                    return this.f$0.m392x516363f1((NativeObject.GroupRequestInfo) obj);
                                }
                            }), pageToken, count, callback);
                        } else {
                            NativeClient.this.handlePageResultCallbackFailure(code, callback);
                        }
                    }

                    /* renamed from: lambda$OnGetGroupRequestsComplete$0$io-rong-imlib-NativeClient$202$1, reason: not valid java name */
                    /* synthetic */ GroupApplicationInfo m392x516363f1(NativeObject.GroupRequestInfo groupRequestInfo) {
                        return NativeClient.this.convert(groupRequestInfo);
                    }
                }
            });
        }
    }

    public void getJoinedGroupsByRole(final int role, final PagingQueryOption option, final IPageResultCallback callback) {
        if (!this.nativeObj.isSoLoadFinished()) {
            RLog.e(TAG, "Not call init, or so file load failed.");
            handlePageResultCallbackFailure(IRongCoreEnum.CoreErrorCode.BIZ_ERROR_CLIENT_NOT_INIT.getValue(), callback);
        } else {
            WorkThreadPool.executeTask(new IAction() { // from class: io.rong.imlib.NativeClient.203
                @Override // io.rong.imlib.thread.IAction
                public void action() {
                    int iGetGroups = NativeClient.this.nativeObj.GetGroups(NativeClient.this.getRolesNative(role), option.getPageToken(), option.getCount(), option.getOrderValue(), new AnonymousClass1());
                    if (iGetGroups != 0) {
                        NativeClient.this.handlePageResultCallbackFailure(iGetGroups, callback);
                    }
                }

                /* renamed from: io.rong.imlib.NativeClient$203$1, reason: invalid class name */
                class AnonymousClass1 implements NativeObject.GetGroupInfoCallback {
                    AnonymousClass1() {
                    }

                    @Override // io.rong.imlib.NativeObject.GetGroupInfoCallback
                    public void OnGetGroupInfoComplete(int code, String pageToken, int count, NativeObject.GroupInfo[] data) {
                        if (code == 0) {
                            NativeClient.this.handlePageResultCallbackComplete(NativeClient.this.convert(data, new DataConvert() { // from class: io.rong.imlib.NativeClient$203$1$$ExternalSyntheticLambda0
                                @Override // io.rong.common.DataConvert
                                public final Object convert(Object obj) {
                                    return this.f$0.m393lambda$OnGetGroupInfoComplete$0$iorongimlibNativeClient$203$1((NativeObject.GroupInfo) obj);
                                }
                            }), pageToken, count, callback);
                        } else {
                            NativeClient.this.handlePageResultCallbackFailure(code, callback);
                        }
                    }

                    /* renamed from: lambda$OnGetGroupInfoComplete$0$io-rong-imlib-NativeClient$203$1, reason: not valid java name */
                    /* synthetic */ GroupInfo m393lambda$OnGetGroupInfoComplete$0$iorongimlibNativeClient$203$1(NativeObject.GroupInfo groupInfo) {
                        return NativeClient.this.convert(groupInfo);
                    }
                }
            });
        }
    }

    public void searchJoinedGroups(final String groupName, final PagingQueryOption option, final IPageResultCallback callback) {
        if (!this.nativeObj.isSoLoadFinished()) {
            RLog.e(TAG, "Not call init, or so file load failed.");
            handlePageResultCallbackFailure(IRongCoreEnum.CoreErrorCode.BIZ_ERROR_CLIENT_NOT_INIT.getValue(), callback);
        } else {
            WorkThreadPool.executeTask(new IAction() { // from class: io.rong.imlib.NativeClient.204
                @Override // io.rong.imlib.thread.IAction
                public void action() {
                    int iGetGroupsByGroupName = NativeClient.this.nativeObj.GetGroupsByGroupName(groupName, option.getPageToken(), option.getCount(), option.getOrderValue(), new AnonymousClass1());
                    if (iGetGroupsByGroupName != 0) {
                        NativeClient.this.handlePageResultCallbackFailure(iGetGroupsByGroupName, callback);
                    }
                }

                /* renamed from: io.rong.imlib.NativeClient$204$1, reason: invalid class name */
                class AnonymousClass1 implements NativeObject.GetGroupInfoCallback {
                    AnonymousClass1() {
                    }

                    @Override // io.rong.imlib.NativeObject.GetGroupInfoCallback
                    public void OnGetGroupInfoComplete(int code, String pageToken, int count, NativeObject.GroupInfo[] data) {
                        if (code == 0) {
                            NativeClient.this.handlePageResultCallbackComplete(NativeClient.this.convert(data, new DataConvert() { // from class: io.rong.imlib.NativeClient$204$1$$ExternalSyntheticLambda0
                                @Override // io.rong.common.DataConvert
                                public final Object convert(Object obj) {
                                    return this.f$0.m394lambda$OnGetGroupInfoComplete$0$iorongimlibNativeClient$204$1((NativeObject.GroupInfo) obj);
                                }
                            }), pageToken, count, callback);
                        } else {
                            NativeClient.this.handlePageResultCallbackFailure(code, callback);
                        }
                    }

                    /* renamed from: lambda$OnGetGroupInfoComplete$0$io-rong-imlib-NativeClient$204$1, reason: not valid java name */
                    /* synthetic */ GroupInfo m394lambda$OnGetGroupInfoComplete$0$iorongimlibNativeClient$204$1(NativeObject.GroupInfo groupInfo) {
                        return NativeClient.this.convert(groupInfo);
                    }
                }
            });
        }
    }

    public void getJoinedGroups(List<String> groupIds, final IProgressResultCallback callback) {
        if (!this.nativeObj.isSoLoadFinished()) {
            RLog.e(TAG, "Not call init, or so file load failed.");
            handleProgressResultCallbackFailure(IRongCoreEnum.CoreErrorCode.BIZ_ERROR_CLIENT_NOT_INIT.getValue(), callback);
        } else {
            final String[] strArr = (String[]) groupIds.toArray(new String[0]);
            WorkThreadPool.executeTask(new IAction() { // from class: io.rong.imlib.NativeClient.205
                @Override // io.rong.imlib.thread.IAction
                public void action() {
                    int iGetGroupsByIds = NativeClient.this.nativeObj.GetGroupsByIds(strArr, new AnonymousClass1());
                    if (iGetGroupsByIds != 0) {
                        NativeClient.this.handleProgressResultCallbackFailure(iGetGroupsByIds, callback);
                    }
                }

                /* renamed from: io.rong.imlib.NativeClient$205$1, reason: invalid class name */
                class AnonymousClass1 implements NativeObject.GetGroupInfoCallback {
                    AnonymousClass1() {
                    }

                    @Override // io.rong.imlib.NativeObject.GetGroupInfoCallback
                    public void OnGetGroupInfoComplete(int code, String pageToken, int count, NativeObject.GroupInfo[] data) {
                        if (code == 0) {
                            NativeClient.this.handleProgressResultCallbackComplete(NativeClient.this.convert(data, new DataConvert() { // from class: io.rong.imlib.NativeClient$205$1$$ExternalSyntheticLambda0
                                @Override // io.rong.common.DataConvert
                                public final Object convert(Object obj) {
                                    return this.f$0.m395lambda$OnGetGroupInfoComplete$0$iorongimlibNativeClient$205$1((NativeObject.GroupInfo) obj);
                                }
                            }), callback);
                        } else {
                            NativeClient.this.handleProgressResultCallbackFailure(code, callback);
                        }
                    }

                    /* renamed from: lambda$OnGetGroupInfoComplete$0$io-rong-imlib-NativeClient$205$1, reason: not valid java name */
                    /* synthetic */ GroupInfo m395lambda$OnGetGroupInfoComplete$0$iorongimlibNativeClient$205$1(NativeObject.GroupInfo groupInfo) {
                        return NativeClient.this.convert(groupInfo);
                    }
                }
            });
        }
    }

    public void setGroupRemark(final String groupId, final String remark, final IOperationCallback callback) {
        if (!this.nativeObj.isSoLoadFinished()) {
            RLog.e(TAG, "Not call init, or so file load failed.");
            handleOperationCallback(IRongCoreEnum.CoreErrorCode.BIZ_ERROR_CLIENT_NOT_INIT.getValue(), callback);
        } else {
            WorkThreadPool.executeTask(new IAction() { // from class: io.rong.imlib.NativeClient$$ExternalSyntheticLambda64
                @Override // io.rong.imlib.thread.IAction
                public final void action() {
                    this.f$0.m366lambda$setGroupRemark$32$iorongimlibNativeClient(groupId, remark, callback);
                }
            });
        }
    }

    /* renamed from: lambda$setGroupRemark$32$io-rong-imlib-NativeClient, reason: not valid java name */
    /* synthetic */ void m366lambda$setGroupRemark$32$iorongimlibNativeClient(String str, String str2, final IOperationCallback iOperationCallback) {
        int iUpdateGroupRemark = this.nativeObj.UpdateGroupRemark(str, str2 != null ? str2 : "", TextUtils.isEmpty(str2) ? 2 : 1, new NativeObject.OperationCallback() { // from class: io.rong.imlib.NativeClient$$ExternalSyntheticLambda47
            @Override // io.rong.imlib.NativeObject.OperationCallback
            public final void OnOperationComplete(int i, int i2, String str3) {
                this.f$0.m365lambda$setGroupRemark$31$iorongimlibNativeClient(iOperationCallback, i, i2, str3);
            }
        });
        if (iUpdateGroupRemark != 0) {
            handleOperationCallback(iUpdateGroupRemark, iOperationCallback);
        }
    }

    /* renamed from: lambda$setGroupRemark$31$io-rong-imlib-NativeClient, reason: not valid java name */
    /* synthetic */ void m365lambda$setGroupRemark$31$iorongimlibNativeClient(IOperationCallback iOperationCallback, int i, int i2, String str) {
        handleOperationCallback(i, iOperationCallback);
    }

    public void updateGroupFollows(final String groupId, final List<String> userIds, final boolean isSetFollows, final IOperationCallback callback) {
        if (!this.nativeObj.isSoLoadFinished()) {
            RLog.e(TAG, "Not call init, or so file load failed.");
            handleOperationCallback(IRongCoreEnum.CoreErrorCode.BIZ_ERROR_CLIENT_NOT_INIT.getValue(), callback);
        } else {
            WorkThreadPool.executeTask(new IAction() { // from class: io.rong.imlib.NativeClient$$ExternalSyntheticLambda12
                @Override // io.rong.imlib.thread.IAction
                public final void action() {
                    this.f$0.m375lambda$updateGroupFollows$34$iorongimlibNativeClient(groupId, userIds, isSetFollows, callback);
                }
            });
        }
    }

    /* renamed from: lambda$updateGroupFollows$34$io-rong-imlib-NativeClient, reason: not valid java name */
    /* synthetic */ void m375lambda$updateGroupFollows$34$iorongimlibNativeClient(String str, List list, boolean z, final IOperationCallback iOperationCallback) {
        int iUpdateFavoriteMembers = this.nativeObj.UpdateFavoriteMembers(str, (String[]) list.toArray(new String[0]), z ? 1 : 2, new NativeObject.OperationCallback() { // from class: io.rong.imlib.NativeClient$$ExternalSyntheticLambda9
            @Override // io.rong.imlib.NativeObject.OperationCallback
            public final void OnOperationComplete(int i, int i2, String str2) {
                this.f$0.m374lambda$updateGroupFollows$33$iorongimlibNativeClient(iOperationCallback, i, i2, str2);
            }
        });
        if (iUpdateFavoriteMembers != 0) {
            handleOperationCallback(iUpdateFavoriteMembers, iOperationCallback);
        }
    }

    /* renamed from: lambda$updateGroupFollows$33$io-rong-imlib-NativeClient, reason: not valid java name */
    /* synthetic */ void m374lambda$updateGroupFollows$33$iorongimlibNativeClient(IOperationCallback iOperationCallback, int i, int i2, String str) {
        handleOperationCallback(i, iOperationCallback);
    }

    public void getGroupFollows(final String groupId, final IProgressResultCallback callback) {
        if (!this.nativeObj.isSoLoadFinished()) {
            RLog.e(TAG, "Not call init, or so file load failed.");
            handleProgressResultCallbackFailure(IRongCoreEnum.CoreErrorCode.BIZ_ERROR_CLIENT_NOT_INIT.getValue(), callback);
        } else {
            WorkThreadPool.executeTask(new IAction() { // from class: io.rong.imlib.NativeClient.206
                @Override // io.rong.imlib.thread.IAction
                public void action() {
                    int iGetGroupFavoriteMembers = NativeClient.this.nativeObj.GetGroupFavoriteMembers(groupId, "", 1000, 0, new AnonymousClass1());
                    if (iGetGroupFavoriteMembers != 0) {
                        NativeClient.this.handleProgressResultCallbackFailure(iGetGroupFavoriteMembers, callback);
                    }
                }

                /* renamed from: io.rong.imlib.NativeClient$206$1, reason: invalid class name */
                class AnonymousClass1 implements NativeObject.GetGroupMembersCallback {
                    AnonymousClass1() {
                    }

                    @Override // io.rong.imlib.NativeObject.GetGroupMembersCallback
                    public void OnGetGroupMembersComplete(int code, String pageToken, int count, NativeObject.GroupMemberInfo[] data) {
                        if (code == 0) {
                            NativeClient.this.handleProgressResultCallbackComplete(NativeClient.this.convert(data, new DataConvert() { // from class: io.rong.imlib.NativeClient$206$1$$ExternalSyntheticLambda0
                                @Override // io.rong.common.DataConvert
                                public final Object convert(Object obj) {
                                    return this.f$0.m396x313116a((NativeObject.GroupMemberInfo) obj);
                                }
                            }), callback);
                        } else {
                            NativeClient.this.handleProgressResultCallbackFailure(code, callback);
                        }
                    }

                    /* renamed from: lambda$OnGetGroupMembersComplete$0$io-rong-imlib-NativeClient$206$1, reason: not valid java name */
                    /* synthetic */ FollowInfo m396x313116a(NativeObject.GroupMemberInfo groupMemberInfo) {
                        return NativeClient.this.convertFollow(groupMemberInfo);
                    }
                }
            });
        }
    }

    public void addFriend(final String userId, final int directionType, final String extra, final IOperationCallbackEx callback) {
        if (!this.nativeObj.isSoLoadFinished()) {
            RLog.e(TAG, "Not call init, or so file load failed.");
            handleOperationExCallback(IRongCoreEnum.CoreErrorCode.BIZ_ERROR_CLIENT_NOT_INIT.getValue(), callback);
        } else {
            WorkThreadPool.executeTask(new IAction() { // from class: io.rong.imlib.NativeClient$$ExternalSyntheticLambda0
                @Override // io.rong.imlib.thread.IAction
                public final void action() {
                    this.f$0.m307lambda$addFriend$36$iorongimlibNativeClient(userId, directionType, extra, callback);
                }
            });
        }
    }

    /* renamed from: lambda$addFriend$36$io-rong-imlib-NativeClient, reason: not valid java name */
    /* synthetic */ void m307lambda$addFriend$36$iorongimlibNativeClient(String str, int i, String str2, final IOperationCallbackEx iOperationCallbackEx) {
        int iAddFriend = this.nativeObj.AddFriend(str, i, str2, new NativeObject.OperationCallback() { // from class: io.rong.imlib.NativeClient$$ExternalSyntheticLambda69
            @Override // io.rong.imlib.NativeObject.OperationCallback
            public final void OnOperationComplete(int i2, int i3, String str3) {
                this.f$0.m306lambda$addFriend$35$iorongimlibNativeClient(iOperationCallbackEx, i2, i3, str3);
            }
        });
        if (iAddFriend != 0) {
            handleOperationExCallback(iAddFriend, iOperationCallbackEx);
        }
    }

    public void deleteFriends(final List<String> userIds, final int friendType, final IOperationCallback callback) {
        if (!this.nativeObj.isSoLoadFinished()) {
            RLog.e(TAG, "Not call init, or so file load failed.");
            handleOperationCallback(IRongCoreEnum.CoreErrorCode.BIZ_ERROR_CLIENT_NOT_INIT.getValue(), callback);
        } else {
            WorkThreadPool.executeTask(new IAction() { // from class: io.rong.imlib.NativeClient$$ExternalSyntheticLambda60
                @Override // io.rong.imlib.thread.IAction
                public final void action() {
                    this.f$0.m313lambda$deleteFriends$38$iorongimlibNativeClient(userIds, friendType, callback);
                }
            });
        }
    }

    /* renamed from: lambda$deleteFriends$38$io-rong-imlib-NativeClient, reason: not valid java name */
    /* synthetic */ void m313lambda$deleteFriends$38$iorongimlibNativeClient(List list, int i, final IOperationCallback iOperationCallback) {
        int iRemoveFriends = this.nativeObj.RemoveFriends((String[]) list.toArray(new String[0]), i, new NativeObject.OperationCallback() { // from class: io.rong.imlib.NativeClient$$ExternalSyntheticLambda35
            @Override // io.rong.imlib.NativeObject.OperationCallback
            public final void OnOperationComplete(int i2, int i3, String str) {
                this.f$0.m312lambda$deleteFriends$37$iorongimlibNativeClient(iOperationCallback, i2, i3, str);
            }
        });
        if (iRemoveFriends != 0) {
            handleOperationCallback(iRemoveFriends, iOperationCallback);
        }
    }

    /* renamed from: lambda$deleteFriends$37$io-rong-imlib-NativeClient, reason: not valid java name */
    /* synthetic */ void m312lambda$deleteFriends$37$iorongimlibNativeClient(IOperationCallback iOperationCallback, int i, int i2, String str) {
        handleOperationCallback(i, iOperationCallback);
    }

    public void handleFriendApplication(final String userId, final String reason, final boolean isAccept, final IOperationCallback callback) {
        if (!this.nativeObj.isSoLoadFinished()) {
            RLog.e(TAG, "Not call init, or so file load failed.");
            handleOperationCallback(IRongCoreEnum.CoreErrorCode.BIZ_ERROR_CLIENT_NOT_INIT.getValue(), callback);
        } else {
            WorkThreadPool.executeTask(new IAction() { // from class: io.rong.imlib.NativeClient$$ExternalSyntheticLambda74
                @Override // io.rong.imlib.thread.IAction
                public final void action() {
                    this.f$0.m338lambda$handleFriendApplication$40$iorongimlibNativeClient(callback, isAccept, userId, reason);
                }
            });
        }
    }

    /* renamed from: lambda$handleFriendApplication$40$io-rong-imlib-NativeClient, reason: not valid java name */
    /* synthetic */ void m338lambda$handleFriendApplication$40$iorongimlibNativeClient(final IOperationCallback iOperationCallback, boolean z, String str, String str2) {
        int iRejectFriendRequest;
        NativeObject.OperationCallback operationCallback = new NativeObject.OperationCallback() { // from class: io.rong.imlib.NativeClient$$ExternalSyntheticLambda43
            @Override // io.rong.imlib.NativeObject.OperationCallback
            public final void OnOperationComplete(int i, int i2, String str3) {
                this.f$0.m337lambda$handleFriendApplication$39$iorongimlibNativeClient(iOperationCallback, i, i2, str3);
            }
        };
        if (z) {
            iRejectFriendRequest = this.nativeObj.AcceptFriendRequest(str, str2, operationCallback);
        } else {
            iRejectFriendRequest = this.nativeObj.RejectFriendRequest(str, str2, operationCallback);
        }
        if (iRejectFriendRequest != 0) {
            handleOperationCallback(iRejectFriendRequest, iOperationCallback);
        }
    }

    /* renamed from: lambda$handleFriendApplication$39$io-rong-imlib-NativeClient, reason: not valid java name */
    /* synthetic */ void m337lambda$handleFriendApplication$39$iorongimlibNativeClient(IOperationCallback iOperationCallback, int i, int i2, String str) {
        handleOperationCallback(i, iOperationCallback);
    }

    public void setFriendInfo(final String userId, final String remark, final Map<String, String> extFields, final IExamineCallback callback) {
        if (!this.nativeObj.isSoLoadFinished()) {
            RLog.e(TAG, "Not call init, or so file load failed.");
            handleExamineCallback(IRongCoreEnum.CoreErrorCode.BIZ_ERROR_CLIENT_NOT_INIT.getValue(), IRongCoreEnum.CoreErrorCode.BIZ_ERROR_CLIENT_NOT_INIT.getValue(), Collections.emptyList(), callback);
        } else {
            WorkThreadPool.executeTask(new IAction() { // from class: io.rong.imlib.NativeClient$$ExternalSyntheticLambda28
                @Override // io.rong.imlib.thread.IAction
                public final void action() {
                    this.f$0.m362lambda$setFriendInfo$42$iorongimlibNativeClient(userId, remark, extFields, callback);
                }
            });
        }
    }

    /* renamed from: lambda$setFriendInfo$42$io-rong-imlib-NativeClient, reason: not valid java name */
    /* synthetic */ void m362lambda$setFriendInfo$42$iorongimlibNativeClient(String str, String str2, Map map, final IExamineCallback iExamineCallback) {
        NativeObject nativeObject = this.nativeObj;
        if (str2 == null) {
            str2 = "";
        }
        int iSetFriendInfo = nativeObject.SetFriendInfo(str, str2, convertProfile(map), new NativeObject.OperationStringVectorCallback() { // from class: io.rong.imlib.NativeClient$$ExternalSyntheticLambda22
            @Override // io.rong.imlib.NativeObject.OperationStringVectorCallback
            public final void OnOperationComplete(int i, int i2, String str3, String[] strArr) {
                this.f$0.m361lambda$setFriendInfo$41$iorongimlibNativeClient(iExamineCallback, i, i2, str3, strArr);
            }
        });
        if (iSetFriendInfo != 0) {
            handleExamineCallback(iSetFriendInfo, iSetFriendInfo, Collections.emptyList(), iExamineCallback);
        }
    }

    /* renamed from: lambda$setFriendInfo$41$io-rong-imlib-NativeClient, reason: not valid java name */
    /* synthetic */ void m361lambda$setFriendInfo$41$iorongimlibNativeClient(IExamineCallback iExamineCallback, int i, int i2, String str, String[] strArr) {
        handleExamineCallback(i, i2, Arrays.asList(strArr), iExamineCallback);
    }

    public void checkFriends(final List<String> userIds, final int type, final IProgressResultCallback callback) {
        if (!this.nativeObj.isSoLoadFinished()) {
            RLog.e(TAG, "Not call init, or so file load failed.");
            handleProgressResultCallbackFailure(IRongCoreEnum.CoreErrorCode.BIZ_ERROR_CLIENT_NOT_INIT.getValue(), callback);
        } else {
            WorkThreadPool.executeTask(new IAction() { // from class: io.rong.imlib.NativeClient.207
                @Override // io.rong.imlib.thread.IAction
                public void action() {
                    int iCheckFriendRelationship = NativeClient.this.nativeObj.CheckFriendRelationship((String[]) userIds.toArray(new String[0]), type, new AnonymousClass1());
                    if (iCheckFriendRelationship != 0) {
                        NativeClient.this.handleProgressResultCallbackFailure(iCheckFriendRelationship, callback);
                    }
                }

                /* renamed from: io.rong.imlib.NativeClient$207$1, reason: invalid class name */
                class AnonymousClass1 implements NativeObject.GetFriendRelationshipCallback {
                    AnonymousClass1() {
                    }

                    @Override // io.rong.imlib.NativeObject.GetFriendRelationshipCallback
                    public void OnGetFriendRelationshipComplete(int code, NativeObject.FriendshipResult[] data) {
                        if (code == 0) {
                            NativeClient.this.handleProgressResultCallbackComplete(NativeClient.this.convert(data, new DataConvert() { // from class: io.rong.imlib.NativeClient$207$1$$ExternalSyntheticLambda0
                                @Override // io.rong.common.DataConvert
                                public final Object convert(Object obj) {
                                    return this.f$0.m397x3a2d04cf((NativeObject.FriendshipResult) obj);
                                }
                            }), callback);
                        } else {
                            NativeClient.this.handleProgressResultCallbackFailure(code, callback);
                        }
                    }

                    /* renamed from: lambda$OnGetFriendRelationshipComplete$0$io-rong-imlib-NativeClient$207$1, reason: not valid java name */
                    /* synthetic */ FriendRelationInfo m397x3a2d04cf(NativeObject.FriendshipResult friendshipResult) {
                        return NativeClient.this.convert(friendshipResult);
                    }
                }
            });
        }
    }

    public void getFriends(final int type, final IProgressResultCallback callback) {
        if (!this.nativeObj.isSoLoadFinished()) {
            RLog.e(TAG, "Not call init, or so file load failed.");
            handleProgressResultCallbackFailure(IRongCoreEnum.CoreErrorCode.BIZ_ERROR_CLIENT_NOT_INIT.getValue(), callback);
        } else {
            WorkThreadPool.executeTask(new IAction() { // from class: io.rong.imlib.NativeClient$$ExternalSyntheticLambda46
                @Override // io.rong.imlib.thread.IAction
                public final void action() {
                    this.f$0.m322lambda$getFriends$45$iorongimlibNativeClient(type, callback);
                }
            });
        }
    }

    /* renamed from: lambda$getFriends$45$io-rong-imlib-NativeClient, reason: not valid java name */
    /* synthetic */ void m322lambda$getFriends$45$iorongimlibNativeClient(int i, final IProgressResultCallback iProgressResultCallback) {
        int iGetFriends = this.nativeObj.GetFriends(i, 0, new NativeObject.GetFriendListCallback() { // from class: io.rong.imlib.NativeClient$$ExternalSyntheticLambda4
            @Override // io.rong.imlib.NativeObject.GetFriendListCallback
            public final void OnGetFriendListComplete(int i2, NativeObject.FriendUserInfo[] friendUserInfoArr) {
                this.f$0.m321lambda$getFriends$44$iorongimlibNativeClient(iProgressResultCallback, i2, friendUserInfoArr);
            }
        });
        if (iGetFriends != 0) {
            handleProgressResultCallbackFailure(iGetFriends, iProgressResultCallback);
        }
    }

    /* renamed from: lambda$getFriends$44$io-rong-imlib-NativeClient, reason: not valid java name */
    /* synthetic */ void m321lambda$getFriends$44$iorongimlibNativeClient(IProgressResultCallback iProgressResultCallback, int i, NativeObject.FriendUserInfo[] friendUserInfoArr) {
        if (i == 0) {
            handleProgressResultCallbackComplete(convert(friendUserInfoArr, new DataConvert() { // from class: io.rong.imlib.NativeClient$$ExternalSyntheticLambda70
                @Override // io.rong.common.DataConvert
                public final Object convert(Object obj) {
                    return this.f$0.m320lambda$getFriends$43$iorongimlibNativeClient((NativeObject.FriendUserInfo) obj);
                }
            }), iProgressResultCallback);
        } else {
            handleProgressResultCallbackFailure(i, iProgressResultCallback);
        }
    }

    public void getFriendApplications(int[] types, final int[] status, final PagingQueryOption option, final IPageResultCallback callback) {
        if (!this.nativeObj.isSoLoadFinished()) {
            RLog.e(TAG, "Not call init, or so file load failed.");
            handlePageResultCallbackFailure(IRongCoreEnum.CoreErrorCode.BIZ_ERROR_CLIENT_NOT_INIT.getValue(), callback);
        } else {
            final int iConvertRequestType = convertRequestType(types);
            WorkThreadPool.executeTask(new IAction() { // from class: io.rong.imlib.NativeClient$$ExternalSyntheticLambda25
                @Override // io.rong.imlib.thread.IAction
                public final void action() {
                    this.f$0.m319lambda$getFriendApplications$46$iorongimlibNativeClient(iConvertRequestType, status, option, callback);
                }
            });
        }
    }

    /* renamed from: lambda$getFriendApplications$46$io-rong-imlib-NativeClient, reason: not valid java name */
    /* synthetic */ void m319lambda$getFriendApplications$46$iorongimlibNativeClient(int i, int[] iArr, PagingQueryOption pagingQueryOption, IPageResultCallback iPageResultCallback) {
        int iGetFriendRequestListByPage = this.nativeObj.GetFriendRequestListByPage(i, iArr, pagingQueryOption.getCount(), pagingQueryOption.getPageToken(), pagingQueryOption.getOrderValue(), new AnonymousClass208(iPageResultCallback));
        if (iGetFriendRequestListByPage != 0) {
            handlePageResultCallbackFailure(iGetFriendRequestListByPage, iPageResultCallback);
        }
    }

    /* renamed from: io.rong.imlib.NativeClient$208, reason: invalid class name */
    class AnonymousClass208 implements NativeObject.GetFriendRequestListByPageCallback {
        final /* synthetic */ IPageResultCallback val$callback;

        AnonymousClass208(final IPageResultCallback val$callback) {
            this.val$callback = val$callback;
        }

        @Override // io.rong.imlib.NativeObject.GetFriendRequestListByPageCallback
        public void OnGetFriendListComplete(int code, String pageToken, NativeObject.FriendRequestInfo[] data) {
            if (code != 0) {
                NativeClient.this.handlePageResultCallbackFailure(code, this.val$callback);
            } else {
                NativeClient nativeClient = NativeClient.this;
                nativeClient.handlePageResultCallbackComplete(nativeClient.convert(data, new DataConvert() { // from class: io.rong.imlib.NativeClient$208$$ExternalSyntheticLambda0
                    @Override // io.rong.common.DataConvert
                    public final Object convert(Object obj) {
                        return this.f$0.m398lambda$OnGetFriendListComplete$0$iorongimlibNativeClient$208((NativeObject.FriendRequestInfo) obj);
                    }
                }), pageToken, -1, this.val$callback);
            }
        }

        /* renamed from: lambda$OnGetFriendListComplete$0$io-rong-imlib-NativeClient$208, reason: not valid java name */
        /* synthetic */ FriendApplicationInfo m398lambda$OnGetFriendListComplete$0$iorongimlibNativeClient$208(NativeObject.FriendRequestInfo friendRequestInfo) {
            return NativeClient.this.convert(friendRequestInfo);
        }
    }

    private int convertRequestType(int[] types) {
        HashSet hashSet = new HashSet();
        for (int i : types) {
            hashSet.add(Integer.valueOf(i));
        }
        if (hashSet.size() == FriendApplicationType.values().length) {
            return 3;
        }
        for (FriendApplicationType friendApplicationType : FriendApplicationType.values()) {
            if (hashSet.contains(Integer.valueOf(friendApplicationType.getValue()))) {
                return friendApplicationType.getValue();
            }
        }
        return 3;
    }

    public void deleteFriendApplication(final String userId, final int type, final IOperationCallback callback) {
        if (!this.nativeObj.isSoLoadFinished()) {
            RLog.e(TAG, "Not call init, or so file load failed.");
            handleOperationCallback(IRongCoreEnum.CoreErrorCode.BIZ_ERROR_CLIENT_NOT_INIT.getValue(), callback);
        } else {
            WorkThreadPool.executeTask(new IAction() { // from class: io.rong.imlib.NativeClient$$ExternalSyntheticLambda33
                @Override // io.rong.imlib.thread.IAction
                public final void action() {
                    this.f$0.m311lambda$deleteFriendApplication$48$iorongimlibNativeClient(userId, type, callback);
                }
            });
        }
    }

    /* renamed from: lambda$deleteFriendApplication$48$io-rong-imlib-NativeClient, reason: not valid java name */
    /* synthetic */ void m311lambda$deleteFriendApplication$48$iorongimlibNativeClient(String str, int i, final IOperationCallback iOperationCallback) {
        int iRemoveFriendRequest = this.nativeObj.RemoveFriendRequest(str, i, new NativeObject.OperationCallback() { // from class: io.rong.imlib.NativeClient$$ExternalSyntheticLambda53
            @Override // io.rong.imlib.NativeObject.OperationCallback
            public final void OnOperationComplete(int i2, int i3, String str2) {
                this.f$0.m310lambda$deleteFriendApplication$47$iorongimlibNativeClient(iOperationCallback, i2, i3, str2);
            }
        });
        if (iRemoveFriendRequest != 0) {
            handleOperationCallback(iRemoveFriendRequest, iOperationCallback);
        }
    }

    /* renamed from: lambda$deleteFriendApplication$47$io-rong-imlib-NativeClient, reason: not valid java name */
    /* synthetic */ void m310lambda$deleteFriendApplication$47$iorongimlibNativeClient(IOperationCallback iOperationCallback, int i, int i2, String str) {
        handleOperationCallback(i, iOperationCallback);
    }

    public void getFriendsInfo(final List<String> userIds, final IProgressResultCallback callback) {
        if (!this.nativeObj.isSoLoadFinished()) {
            RLog.e(TAG, "Not call init, or so file load failed.");
            handleProgressResultCallbackFailure(IRongCoreEnum.CoreErrorCode.BIZ_ERROR_CLIENT_NOT_INIT.getValue(), callback);
        } else {
            WorkThreadPool.executeTask(new IAction() { // from class: io.rong.imlib.NativeClient.209
                @Override // io.rong.imlib.thread.IAction
                public void action() {
                    int iGetFriendByIds = NativeClient.this.nativeObj.GetFriendByIds((String[]) userIds.toArray(new String[0]), new AnonymousClass1());
                    if (iGetFriendByIds != 0) {
                        NativeClient.this.handleProgressResultCallbackFailure(iGetFriendByIds, callback);
                    }
                }

                /* renamed from: io.rong.imlib.NativeClient$209$1, reason: invalid class name */
                class AnonymousClass1 implements NativeObject.GetFriendListCallback {
                    AnonymousClass1() {
                    }

                    @Override // io.rong.imlib.NativeObject.GetFriendListCallback
                    public void OnGetFriendListComplete(int code, NativeObject.FriendUserInfo[] data) {
                        if (code == 0) {
                            NativeClient.this.handleProgressResultCallbackComplete(NativeClient.this.convert(data, new DataConvert() { // from class: io.rong.imlib.NativeClient$209$1$$ExternalSyntheticLambda0
                                @Override // io.rong.common.DataConvert
                                public final Object convert(Object obj) {
                                    return this.f$0.m399xf3aef62b((NativeObject.FriendUserInfo) obj);
                                }
                            }), callback);
                        } else {
                            NativeClient.this.handleProgressResultCallbackFailure(code, callback);
                        }
                    }

                    /* renamed from: lambda$OnGetFriendListComplete$0$io-rong-imlib-NativeClient$209$1, reason: not valid java name */
                    /* synthetic */ FriendInfo m399xf3aef62b(NativeObject.FriendUserInfo friendUserInfo) {
                        return NativeClient.this.m320lambda$getFriends$43$iorongimlibNativeClient(friendUserInfo);
                    }
                }
            });
        }
    }

    public void searchFriendsInfo(final String name, final IProgressResultCallback callback) {
        if (!this.nativeObj.isSoLoadFinished()) {
            RLog.e(TAG, "Not call init, or so file load failed.");
            handleProgressResultCallbackFailure(IRongCoreEnum.CoreErrorCode.BIZ_ERROR_CLIENT_NOT_INIT.getValue(), callback);
        } else {
            WorkThreadPool.executeTask(new IAction() { // from class: io.rong.imlib.NativeClient$$ExternalSyntheticLambda75
                @Override // io.rong.imlib.thread.IAction
                public final void action() {
                    this.f$0.m355lambda$searchFriendsInfo$49$iorongimlibNativeClient(name, callback);
                }
            });
        }
    }

    /* renamed from: lambda$searchFriendsInfo$49$io-rong-imlib-NativeClient, reason: not valid java name */
    /* synthetic */ void m355lambda$searchFriendsInfo$49$iorongimlibNativeClient(String str, IProgressResultCallback iProgressResultCallback) {
        int iGetFriendByNickname = this.nativeObj.GetFriendByNickname(str, new AnonymousClass210(iProgressResultCallback));
        if (iGetFriendByNickname != 0) {
            handleProgressResultCallbackFailure(iGetFriendByNickname, iProgressResultCallback);
        }
    }

    /* renamed from: io.rong.imlib.NativeClient$210, reason: invalid class name */
    class AnonymousClass210 implements NativeObject.GetFriendListCallback {
        final /* synthetic */ IProgressResultCallback val$callback;

        AnonymousClass210(final IProgressResultCallback val$callback) {
            this.val$callback = val$callback;
        }

        @Override // io.rong.imlib.NativeObject.GetFriendListCallback
        public void OnGetFriendListComplete(int code, NativeObject.FriendUserInfo[] data) {
            if (code != 0) {
                NativeClient.this.handleProgressResultCallbackFailure(code, this.val$callback);
            } else {
                NativeClient nativeClient = NativeClient.this;
                nativeClient.handleProgressResultCallbackComplete(nativeClient.convert(data, new DataConvert() { // from class: io.rong.imlib.NativeClient$210$$ExternalSyntheticLambda0
                    @Override // io.rong.common.DataConvert
                    public final Object convert(Object obj) {
                        return this.f$0.m400lambda$OnGetFriendListComplete$0$iorongimlibNativeClient$210((NativeObject.FriendUserInfo) obj);
                    }
                }), this.val$callback);
            }
        }

        /* renamed from: lambda$OnGetFriendListComplete$0$io-rong-imlib-NativeClient$210, reason: not valid java name */
        /* synthetic */ FriendInfo m400lambda$OnGetFriendListComplete$0$iorongimlibNativeClient$210(NativeObject.FriendUserInfo friendUserInfo) {
            return NativeClient.this.m320lambda$getFriends$43$iorongimlibNativeClient(friendUserInfo);
        }
    }

    public void setFriendAddPermission(final int permission, final IOperationCallback callback) {
        if (!this.nativeObj.isSoLoadFinished()) {
            RLog.e(TAG, "Not call init, or so file load failed.");
            handleOperationCallback(IRongCoreEnum.CoreErrorCode.BIZ_ERROR_CLIENT_NOT_INIT.getValue(), callback);
        } else {
            WorkThreadPool.executeTask(new IAction() { // from class: io.rong.imlib.NativeClient$$ExternalSyntheticLambda54
                @Override // io.rong.imlib.thread.IAction
                public final void action() {
                    this.f$0.m360lambda$setFriendAddPermission$51$iorongimlibNativeClient(permission, callback);
                }
            });
        }
    }

    /* renamed from: lambda$setFriendAddPermission$51$io-rong-imlib-NativeClient, reason: not valid java name */
    /* synthetic */ void m360lambda$setFriendAddPermission$51$iorongimlibNativeClient(int i, final IOperationCallback iOperationCallback) {
        int iSetFriendAuthPermission = this.nativeObj.SetFriendAuthPermission(i, new NativeObject.OperationCallback() { // from class: io.rong.imlib.NativeClient$$ExternalSyntheticLambda29
            @Override // io.rong.imlib.NativeObject.OperationCallback
            public final void OnOperationComplete(int i2, int i3, String str) {
                this.f$0.m359lambda$setFriendAddPermission$50$iorongimlibNativeClient(iOperationCallback, i2, i3, str);
            }
        });
        if (iSetFriendAuthPermission != 0) {
            handleOperationCallback(iSetFriendAuthPermission, iOperationCallback);
        }
    }

    /* renamed from: lambda$setFriendAddPermission$50$io-rong-imlib-NativeClient, reason: not valid java name */
    /* synthetic */ void m359lambda$setFriendAddPermission$50$iorongimlibNativeClient(IOperationCallback iOperationCallback, int i, int i2, String str) {
        handleOperationCallback(i, iOperationCallback);
    }

    public void getFriendAddPermission(final IIntegerCallback callback) {
        if (!this.nativeObj.isSoLoadFinished()) {
            RLog.e(TAG, "Not call init, or so file load failed.");
            handleIntegerCallbackFailure(IRongCoreEnum.CoreErrorCode.BIZ_ERROR_CLIENT_NOT_INIT.getValue(), callback);
        } else {
            WorkThreadPool.executeTask(new IAction() { // from class: io.rong.imlib.NativeClient$$ExternalSyntheticLambda17
                @Override // io.rong.imlib.thread.IAction
                public final void action() {
                    this.f$0.m318lambda$getFriendAddPermission$53$iorongimlibNativeClient(callback);
                }
            });
        }
    }

    /* renamed from: lambda$getFriendAddPermission$53$io-rong-imlib-NativeClient, reason: not valid java name */
    /* synthetic */ void m318lambda$getFriendAddPermission$53$iorongimlibNativeClient(final IIntegerCallback iIntegerCallback) {
        int iGetFriendAuthPermission = this.nativeObj.GetFriendAuthPermission(new NativeObject.GetFriendAuthPermissionCallback() { // from class: io.rong.imlib.NativeClient$$ExternalSyntheticLambda52
            @Override // io.rong.imlib.NativeObject.GetFriendAuthPermissionCallback
            public final void OnGetFriendAuthPermissionComplete(int i, int i2) {
                this.f$0.m317lambda$getFriendAddPermission$52$iorongimlibNativeClient(iIntegerCallback, i, i2);
            }
        });
        if (iGetFriendAuthPermission != 0) {
            handleIntegerCallbackFailure(iGetFriendAuthPermission, iIntegerCallback);
        }
    }

    /* renamed from: lambda$getFriendAddPermission$52$io-rong-imlib-NativeClient, reason: not valid java name */
    /* synthetic */ void m317lambda$getFriendAddPermission$52$iorongimlibNativeClient(IIntegerCallback iIntegerCallback, int i, int i2) {
        if (i == 0) {
            handleIntegerCallbackComplete(i2, iIntegerCallback);
        } else {
            handleIntegerCallbackFailure(i, iIntegerCallback);
        }
    }

    public void getAllRobots(IProgressResultCallback callback) {
        if (!this.nativeObj.isSoLoadFinished()) {
            RLog.e(TAG, "Not call init, or so file load failed.");
            handleProgressResultCallbackFailure(IRongCoreEnum.CoreErrorCode.BIZ_ERROR_CLIENT_NOT_INIT.getValue(), callback);
        } else {
            WorkThreadPool.executeTask(new AnonymousClass211(callback));
        }
    }

    /* renamed from: io.rong.imlib.NativeClient$211, reason: invalid class name */
    class AnonymousClass211 implements IAction {
        final /* synthetic */ IProgressResultCallback val$callback;

        AnonymousClass211(final IProgressResultCallback val$callback) {
            this.val$callback = val$callback;
        }

        @Override // io.rong.imlib.thread.IAction
        public void action() {
            NativeObject nativeObject = NativeClient.this.nativeObj;
            final IProgressResultCallback iProgressResultCallback = this.val$callback;
            int iGetAllRobots = nativeObject.GetAllRobots(new NativeObject.GetRobotsCallback() { // from class: io.rong.imlib.NativeClient$211$$ExternalSyntheticLambda1
                @Override // io.rong.imlib.NativeObject.GetRobotsCallback
                public final void OnGetRobotsComplete(int i, NativeObject.RobotInfo[] robotInfoArr) {
                    this.f$0.m402lambda$action$1$iorongimlibNativeClient$211(iProgressResultCallback, i, robotInfoArr);
                }
            });
            if (iGetAllRobots != 0) {
                NativeClient.this.handleProgressResultCallbackFailure(iGetAllRobots, this.val$callback);
            }
        }

        /* renamed from: lambda$action$1$io-rong-imlib-NativeClient$211, reason: not valid java name */
        /* synthetic */ void m402lambda$action$1$iorongimlibNativeClient$211(IProgressResultCallback iProgressResultCallback, int i, NativeObject.RobotInfo[] robotInfoArr) {
            if (i != 0) {
                NativeClient.this.handleProgressResultCallbackFailure(i, iProgressResultCallback);
            } else {
                NativeClient nativeClient = NativeClient.this;
                nativeClient.handleProgressResultCallbackComplete(nativeClient.convert(robotInfoArr, new DataConvert() { // from class: io.rong.imlib.NativeClient$211$$ExternalSyntheticLambda0
                    @Override // io.rong.common.DataConvert
                    public final Object convert(Object obj) {
                        return this.f$0.m401lambda$action$0$iorongimlibNativeClient$211((NativeObject.RobotInfo) obj);
                    }
                }), iProgressResultCallback);
            }
        }

        /* renamed from: lambda$action$0$io-rong-imlib-NativeClient$211, reason: not valid java name */
        /* synthetic */ RobotInfo m401lambda$action$0$iorongimlibNativeClient$211(NativeObject.RobotInfo robotInfo) {
            return NativeClient.this.convert(robotInfo);
        }
    }

    public void getRobotById(String robotId, io.rong.imlib.IResultCallback callback) {
        if (!this.nativeObj.isSoLoadFinished()) {
            RLog.e(TAG, "Not call init, or so file load failed.");
            handleResultCallbackFailure(IRongCoreEnum.CoreErrorCode.BIZ_ERROR_CLIENT_NOT_INIT.getValue(), callback);
        } else {
            WorkThreadPool.executeTask(new AnonymousClass212(callback, robotId));
        }
    }

    /* renamed from: io.rong.imlib.NativeClient$212, reason: invalid class name */
    class AnonymousClass212 implements IAction {
        final /* synthetic */ io.rong.imlib.IResultCallback val$callback;
        final /* synthetic */ String val$robotId;

        AnonymousClass212(final io.rong.imlib.IResultCallback val$callback, final String val$robotId) {
            this.val$callback = val$callback;
            this.val$robotId = val$robotId;
        }

        @Override // io.rong.imlib.thread.IAction
        public void action() {
            NativeObject nativeObject = NativeClient.this.nativeObj;
            final io.rong.imlib.IResultCallback iResultCallback = this.val$callback;
            final String str = this.val$robotId;
            int iGetAllRobots = nativeObject.GetAllRobots(new NativeObject.GetRobotsCallback() { // from class: io.rong.imlib.NativeClient$212$$ExternalSyntheticLambda0
                @Override // io.rong.imlib.NativeObject.GetRobotsCallback
                public final void OnGetRobotsComplete(int i, NativeObject.RobotInfo[] robotInfoArr) {
                    this.f$0.m404lambda$action$1$iorongimlibNativeClient$212(iResultCallback, str, i, robotInfoArr);
                }
            });
            if (iGetAllRobots != 0) {
                NativeClient.this.handleResultCallbackFailure(iGetAllRobots, this.val$callback);
            }
        }

        /* renamed from: lambda$action$1$io-rong-imlib-NativeClient$212, reason: not valid java name */
        /* synthetic */ void m404lambda$action$1$iorongimlibNativeClient$212(io.rong.imlib.IResultCallback iResultCallback, String str, int i, NativeObject.RobotInfo[] robotInfoArr) {
            if (i != 0) {
                NativeClient.this.handleResultCallbackFailure(i, iResultCallback);
                return;
            }
            RobotInfo robotInfo = null;
            if (robotInfoArr == null) {
                NativeClient.this.handleResultCallbackComplete(null, iResultCallback);
                return;
            }
            Iterator it = NativeClient.this.convert(robotInfoArr, new DataConvert() { // from class: io.rong.imlib.NativeClient$212$$ExternalSyntheticLambda1
                @Override // io.rong.common.DataConvert
                public final Object convert(Object obj) {
                    return this.f$0.m403lambda$action$0$iorongimlibNativeClient$212((NativeObject.RobotInfo) obj);
                }
            }).iterator();
            while (true) {
                if (!it.hasNext()) {
                    break;
                }
                RobotInfo robotInfo2 = (RobotInfo) it.next();
                if (robotInfo2.getRobotId().equals(str)) {
                    robotInfo = robotInfo2;
                    break;
                }
            }
            NativeClient.this.handleResultCallbackComplete(robotInfo, iResultCallback);
        }

        /* renamed from: lambda$action$0$io-rong-imlib-NativeClient$212, reason: not valid java name */
        /* synthetic */ RobotInfo m403lambda$action$0$iorongimlibNativeClient$212(NativeObject.RobotInfo robotInfo) {
            return NativeClient.this.convert(robotInfo);
        }
    }

    public void getGroupMembersByRoleNew(String groupId, int role, GetGroupMembersOption option, IPageResultCallback callback) {
        if (!this.nativeObj.isSoLoadFinished()) {
            RLog.e(TAG, "Not call init, or so file load failed.");
            handlePageResultCallbackFailure(IRongCoreEnum.CoreErrorCode.BIZ_ERROR_CLIENT_NOT_INIT.getValue(), callback);
        } else {
            WorkThreadPool.executeTask(new AnonymousClass213(groupId, role, option, callback));
        }
    }

    /* renamed from: io.rong.imlib.NativeClient$213, reason: invalid class name */
    class AnonymousClass213 implements IAction {
        final /* synthetic */ IPageResultCallback val$callback;
        final /* synthetic */ String val$groupId;
        final /* synthetic */ GetGroupMembersOption val$option;
        final /* synthetic */ int val$role;

        AnonymousClass213(final String val$groupId, final int val$role, final GetGroupMembersOption val$option, final IPageResultCallback val$callback) {
            this.val$groupId = val$groupId;
            this.val$role = val$role;
            this.val$option = val$option;
            this.val$callback = val$callback;
        }

        @Override // io.rong.imlib.thread.IAction
        public void action() {
            NativeObject nativeObject = NativeClient.this.nativeObj;
            String str = this.val$groupId;
            int[] rolesNative = NativeClient.this.getRolesNative(this.val$role);
            String pageToken = this.val$option.getPageToken();
            int count = this.val$option.getCount();
            int orderValue = this.val$option.getOrderValue();
            int value = this.val$option.getFilterRobotType().getValue();
            final IPageResultCallback iPageResultCallback = this.val$callback;
            int iGetGroupMembers = nativeObject.GetGroupMembers(str, rolesNative, pageToken, count, orderValue, value, new NativeObject.GetGroupMembersCallback() { // from class: io.rong.imlib.NativeClient$213$$ExternalSyntheticLambda0
                @Override // io.rong.imlib.NativeObject.GetGroupMembersCallback
                public final void OnGetGroupMembersComplete(int i, String str2, int i2, NativeObject.GroupMemberInfo[] groupMemberInfoArr) {
                    this.f$0.m406lambda$action$1$iorongimlibNativeClient$213(iPageResultCallback, i, str2, i2, groupMemberInfoArr);
                }
            });
            if (iGetGroupMembers != 0) {
                NativeClient.this.handlePageResultCallbackFailure(iGetGroupMembers, this.val$callback);
            }
        }

        /* renamed from: lambda$action$1$io-rong-imlib-NativeClient$213, reason: not valid java name */
        /* synthetic */ void m406lambda$action$1$iorongimlibNativeClient$213(IPageResultCallback iPageResultCallback, int i, String str, int i2, NativeObject.GroupMemberInfo[] groupMemberInfoArr) {
            if (i != 0) {
                NativeClient.this.handlePageResultCallbackFailure(i, iPageResultCallback);
            } else {
                NativeClient nativeClient = NativeClient.this;
                nativeClient.handlePageResultCallbackComplete(nativeClient.convert(groupMemberInfoArr, new DataConvert() { // from class: io.rong.imlib.NativeClient$213$$ExternalSyntheticLambda1
                    @Override // io.rong.common.DataConvert
                    public final Object convert(Object obj) {
                        return this.f$0.m405lambda$action$0$iorongimlibNativeClient$213((NativeObject.GroupMemberInfo) obj);
                    }
                }), str, i2, iPageResultCallback);
            }
        }

        /* renamed from: lambda$action$0$io-rong-imlib-NativeClient$213, reason: not valid java name */
        /* synthetic */ GroupMemberInfo m405lambda$action$0$iorongimlibNativeClient$213(NativeObject.GroupMemberInfo groupMemberInfo) {
            return NativeClient.this.convert(groupMemberInfo);
        }
    }

    public void getConversationsIncludingRobots(ConversationsContainingRobotsOption option, IProgressResultCallback callback) {
        if (!this.nativeObj.isSoLoadFinished()) {
            RLog.e(TAG, "Not call init, or so file load failed.");
            handleProgressResultCallbackFailure(IRongCoreEnum.CoreErrorCode.BIZ_ERROR_CLIENT_NOT_INIT.getValue(), callback);
        } else {
            WorkThreadPool.executeTask(new AnonymousClass214(option, callback));
        }
    }

    /* renamed from: io.rong.imlib.NativeClient$214, reason: invalid class name */
    class AnonymousClass214 implements IAction {
        final /* synthetic */ IProgressResultCallback val$callback;
        final /* synthetic */ ConversationsContainingRobotsOption val$option;

        AnonymousClass214(final ConversationsContainingRobotsOption val$option, final IProgressResultCallback val$callback) {
            this.val$option = val$option;
            this.val$callback = val$callback;
        }

        @Override // io.rong.imlib.thread.IAction
        public void action() {
            try {
                List<Conversation.ConversationType> conversationTypes = this.val$option.getConversationTypes();
                NativeObject.ConversationQueryParam[] conversationQueryParamArr = new NativeObject.ConversationQueryParam[conversationTypes.size()];
                for (int i = 0; i < conversationTypes.size(); i++) {
                    NativeObject.ConversationQueryParam conversationQueryParam = new NativeObject.ConversationQueryParam();
                    conversationQueryParam.setConversationType(conversationTypes.get(i).getValue());
                    conversationQueryParamArr[i] = conversationQueryParam;
                }
                NativeObject nativeObject = NativeClient.this.nativeObj;
                long timestamp = this.val$option.getTimestamp();
                int count = this.val$option.getCount();
                boolean zIsTopPriority = this.val$option.isTopPriority();
                final IProgressResultCallback iProgressResultCallback = this.val$callback;
                int iGetConversationsIncludingRobots = nativeObject.GetConversationsIncludingRobots(conversationQueryParamArr, timestamp, count, zIsTopPriority, new NativeObject.GetConversationsCallback() { // from class: io.rong.imlib.NativeClient$214$$ExternalSyntheticLambda0
                    @Override // io.rong.imlib.NativeObject.GetConversationsCallback
                    public final void OnGetConversationsComplete(int i2, NativeObject.Conversation[] conversationArr) {
                        this.f$0.m407lambda$action$0$iorongimlibNativeClient$214(iProgressResultCallback, i2, conversationArr);
                    }
                });
                if (iGetConversationsIncludingRobots != 0) {
                    NativeClient.this.handleProgressResultCallbackFailure(iGetConversationsIncludingRobots, this.val$callback);
                }
            } catch (Exception e) {
                RLog.e(NativeClient.TAG, "getConversationsIncludingRobots exception: " + e.getMessage());
            }
        }

        /* renamed from: lambda$action$0$io-rong-imlib-NativeClient$214, reason: not valid java name */
        /* synthetic */ void m407lambda$action$0$iorongimlibNativeClient$214(IProgressResultCallback iProgressResultCallback, int i, NativeObject.Conversation[] conversationArr) {
            if (i != 0) {
                NativeClient.this.handleProgressResultCallbackFailure(i, iProgressResultCallback);
            } else {
                NativeClient nativeClient = NativeClient.this;
                nativeClient.handleProgressResultCallbackComplete(nativeClient.renderBatchConversationsFromNative(conversationArr), iProgressResultCallback);
            }
        }
    }

    public void setRobotEventListener(IRobotEventListener listener) {
        if (this.nativeObj.isSoLoadFinished()) {
            this.mRobotEventListener = listener;
            this.nativeObj.SetRobotEventListener(this.mNativeRobotEventListener);
        }
    }

    private int errorCodeForTypeAndTargetId(Conversation.ConversationType conversationType, String targetId) {
        int iErrorCodeForType = errorCodeForType(conversationType);
        if (iErrorCodeForType != IRongCoreEnum.CoreErrorCode.SUCCESS.getValue()) {
            return iErrorCodeForType;
        }
        int iErrorCodeForTargetId = errorCodeForTargetId(targetId);
        return iErrorCodeForTargetId != IRongCoreEnum.CoreErrorCode.SUCCESS.getValue() ? iErrorCodeForTargetId : IRongCoreEnum.CoreErrorCode.SUCCESS.getValue();
    }

    private int errorCodeForType(Conversation.ConversationType conversationType) {
        if (conversationType == null) {
            return IRongCoreEnum.CoreErrorCode.RC_INVALID_PARAMETER_CONVERSATION_TYPE.getValue();
        }
        return IRongCoreEnum.CoreErrorCode.SUCCESS.getValue();
    }

    private int errorCodeForTypeList(Conversation.ConversationType[] conversationTypes) {
        if (conversationTypes == null || conversationTypes.length == 0) {
            return IRongCoreEnum.CoreErrorCode.RC_INVALID_PARAMETER_CONVERSATION_TYPE.getValue();
        }
        return IRongCoreEnum.CoreErrorCode.SUCCESS.getValue();
    }

    private int errorCodeForTargetId(String targetId) {
        if (TextUtils.isEmpty(targetId)) {
            return IRongCoreEnum.CoreErrorCode.RC_INVALID_PARAMETER_TARGET_ID.getValue();
        }
        return IRongCoreEnum.CoreErrorCode.SUCCESS.getValue();
    }

    private int errorCodeForString(String objectName) {
        if (TextUtils.isEmpty(objectName)) {
            return IRongCoreEnum.CoreErrorCode.INVALID_PARAMETER_MESSAGE_OBJECT_NAME.getValue();
        }
        return IRongCoreEnum.CoreErrorCode.SUCCESS.getValue();
    }

    private int errorCodeForChannelId(String channelId) {
        if (channelId != null && channelId.length() > 20) {
            return IRongCoreEnum.CoreErrorCode.RC_INVALID_PARAMETER_CHANNEL_ID.getValue();
        }
        return IRongCoreEnum.CoreErrorCode.SUCCESS.getValue();
    }

    private int errorCodeForIdentifier(ConversationIdentifier identifier) {
        if (identifier == null) {
            return IRongCoreEnum.CoreErrorCode.RC_INVALID_PARAMETER_CONVERSATION_IDENTIFIER.getValue();
        }
        int iErrorCodeForType = errorCodeForType(identifier.getType());
        if (iErrorCodeForType != IRongCoreEnum.CoreErrorCode.SUCCESS.getValue()) {
            return iErrorCodeForType;
        }
        int iErrorCodeForTargetId = errorCodeForTargetId(identifier.getTargetId());
        if (iErrorCodeForTargetId != IRongCoreEnum.CoreErrorCode.SUCCESS.getValue()) {
            return iErrorCodeForTargetId;
        }
        int iErrorCodeForChannelId = errorCodeForChannelId(identifier.getChannelId());
        return iErrorCodeForChannelId != IRongCoreEnum.CoreErrorCode.SUCCESS.getValue() ? iErrorCodeForChannelId : IRongCoreEnum.CoreErrorCode.SUCCESS.getValue();
    }

    private int errorCodeForIdentifierList(List<ConversationIdentifier> identifierList) {
        if (identifierList == null || identifierList.isEmpty()) {
            return IRongCoreEnum.CoreErrorCode.INVALID_PARAMETER_CONVERSATION_IDENTIFIER_LIST.getValue();
        }
        Iterator<ConversationIdentifier> it = identifierList.iterator();
        while (it.hasNext()) {
            int iErrorCodeForIdentifier = errorCodeForIdentifier(it.next());
            if (iErrorCodeForIdentifier != 0) {
                return iErrorCodeForIdentifier;
            }
        }
        return IRongCoreEnum.CoreErrorCode.SUCCESS.getValue();
    }

    private int errorCodeForDeleteMessageOption(ClearMessageOption option) {
        if (option == null) {
            return IRongCoreEnum.CoreErrorCode.RC_INVALID_PARAMETER_CONVERSATION_IDENTIFIER.getValue();
        }
        int iErrorCodeForType = errorCodeForType(option.getType());
        if (iErrorCodeForType != IRongCoreEnum.CoreErrorCode.SUCCESS.getValue()) {
            return iErrorCodeForType;
        }
        int iErrorCodeForTargetId = errorCodeForTargetId(option.getTargetId());
        if (iErrorCodeForTargetId != IRongCoreEnum.CoreErrorCode.SUCCESS.getValue()) {
            return iErrorCodeForTargetId;
        }
        int iErrorCodeForChannelId = errorCodeForChannelId(option.getChannelId());
        return iErrorCodeForChannelId != IRongCoreEnum.CoreErrorCode.SUCCESS.getValue() ? iErrorCodeForChannelId : IRongCoreEnum.CoreErrorCode.SUCCESS.getValue();
    }

    private int errorCodeForDeleteMessageOptionList(List<ClearMessageOption> deleteMessageOptionList) {
        if (deleteMessageOptionList == null || deleteMessageOptionList.isEmpty()) {
            return IRongCoreEnum.CoreErrorCode.INVALID_PARAMETER_CLEAR_MESSAGE_OPTION_LIST.getValue();
        }
        Iterator<ClearMessageOption> it = deleteMessageOptionList.iterator();
        while (it.hasNext()) {
            int iErrorCodeForDeleteMessageOption = errorCodeForDeleteMessageOption(it.next());
            if (iErrorCodeForDeleteMessageOption != 0) {
                return iErrorCodeForDeleteMessageOption;
            }
        }
        return IRongCoreEnum.CoreErrorCode.SUCCESS.getValue();
    }

    private int errorCodeForMessageUid(String uid) {
        if (TextUtils.isEmpty(uid)) {
            return IRongCoreEnum.CoreErrorCode.RC_INVALID_PARAMETER_MESSAGE_UID.getValue();
        }
        return IRongCoreEnum.CoreErrorCode.SUCCESS.getValue();
    }

    public static Message convertMessage(NativeObject.Message source) throws JSONException, IllegalAccessException, NoSuchFieldException, InstantiationException, IllegalArgumentException, InvocationTargetException {
        Message.MessageDirection messageDirection;
        if (source == null) {
            return null;
        }
        Message message = new Message();
        message.setDisableUpdateLastMessage(source.getDisableUpdateLastMessage());
        message.setConversationType(Conversation.ConversationType.setValue(source.getConversationType()));
        message.setTargetId(source.getTargetId());
        message.setChannelId(source.getChannelId());
        message.setMessageId((int) source.getMessageId());
        if (!source.getMessageDirection()) {
            messageDirection = Message.MessageDirection.SEND;
        } else {
            messageDirection = Message.MessageDirection.RECEIVE;
        }
        message.setMessageDirection(messageDirection);
        message.setSenderUserId(source.getSenderUserId());
        message.setReceivedStatus(new Message.ReceivedStatus(source.getReadStatus()));
        message.setSentStatus(Message.SentStatus.setValue(source.getSentStatus()));
        message.setReceivedTime(source.getReceivedTime());
        message.setSentTime(source.getSentTime());
        message.setReadTime(source.getReadTime());
        message.setObjectName(source.getObjectName());
        message.setUId(source.getUId());
        message.setExtra(source.getExtra());
        message.setReadReceiptInfo(new ReadReceiptInfo(source.getReadReceiptInfo()));
        message.setReadReceiptInfoV4(new ReadReceiptInfoV4(source.getGroupReadReceiptInfoV2()));
        message.setMessageConfig(new MessageConfig.Builder().setDisableNotification(source.isDisableNotification()).build());
        MessagePushConfig messagePushConfigBuild = new MessagePushConfig.Builder().setPushTitle(source.getPushTitle()).setPushContent(source.getPushContent()).setDisablePushTitle(source.isDisablePushTitle()).setForceShowDetailContent(source.isForcePushDetail()).build();
        messagePushConfigBuild.setChannelFromJson(source.getPushConfig());
        messagePushConfigBuild.setTemplateId(source.getPushTemplateId());
        if (messagePushConfigBuild.getAndroidConfig() != null) {
            messagePushConfigBuild.getAndroidConfig().setNotificationId(source.getPushId());
        }
        message.setMessagePushConfig(messagePushConfigBuild);
        message.setOffline(source.isOffLine());
        message.setCanIncludeExpansion(source.isExtSupport());
        message.setExpansion(JSONUtils.expansionExToMap(JSONUtils.jsonToExpansionEx(source.getExtMsg())));
        boolean z = true;
        try {
            Field declaredField = message.getClass().getDeclaredField("mayHasMoreMessagesBefore");
            declaredField.setAccessible(true);
            declaredField.set(message, Boolean.valueOf(source.isHasMoreMsg()));
        } catch (Exception e) {
            RLog.e(TAG, "set mayHasMoreMessagesBefore error", e);
        }
        try {
            Field declaredField2 = message.getClass().getDeclaredField("isEmptyContent");
            declaredField2.setAccessible(true);
            if (source.getContent() != null) {
                z = false;
            }
            declaredField2.set(message, Boolean.valueOf(z));
        } catch (Exception e2) {
            RLog.e(TAG, "set isEmptyContent error", e2);
        }
        message.setHasChanged(source.isHasChanged());
        setMessageDirectedUsers(message, source.getDirectedUsers());
        message.setNeedReceipt(source.isNeedReceipt());
        message.setSentReceipt(source.isSendReceipt());
        message.setModifyInfo(new MessageModifyInfo(source.getEditTime(), TextUtils.isEmpty(source.getEditContent()) ? null : getInstance().renderMessageContent(source.getObjectName(), source.getEditContent().getBytes(), source.getContentRecognition(), source.getConvertExt(), message), MessageModifyInfo.MessageModifyStatus.setValue(source.getEditStatus())));
        MessageContent messageContentRenderMessageContent = getInstance().renderMessageContent(source.getObjectName(), source.getContent(), source.getContentRecognition(), source.getConvertExt(), message);
        if (messageContentRenderMessageContent != null && (messageContentRenderMessageContent instanceof ReferenceMessage)) {
            ((ReferenceMessage) messageContentRenderMessageContent).setReferMsgStatus(ReferenceMessage.ReferenceMessageStatus.setValue(source.getQuotedMessageStatus()));
        }
        message.setContent(messageContentRenderMessageContent);
        return message;
    }

    private static void setMessageDirectedUsers(Message message, String[] directedUsers) {
        if (message == null || directedUsers == null || directedUsers.length == 0) {
            return;
        }
        ArrayList arrayList = new ArrayList();
        for (String str : directedUsers) {
            if (!TextUtils.isEmpty(str)) {
                arrayList.add(str);
            }
        }
        if (arrayList.isEmpty()) {
            return;
        }
        message.setDirectedUserIds(arrayList);
    }

    public int setDataBaseLogConfig(int time) {
        NativeObject nativeObject = this.nativeObj;
        if (nativeObject == null) {
            return 0;
        }
        nativeObject.SetDataBaseLogConfig(time);
        return 0;
    }

    public void removeRemoteConversations(final List<ConversationIdentifier> conversationIdentifiers, final IOperationCallback callback) {
        if (!this.nativeObj.isSoLoadFinished()) {
            RLog.e(TAG, "Not call init, or so file load failed.");
            handleOperationCallback(IRongCoreEnum.CoreErrorCode.BIZ_ERROR_CLIENT_NOT_INIT.getValue(), callback);
        } else {
            WorkThreadPool.executeTask(new IAction() { // from class: io.rong.imlib.NativeClient$$ExternalSyntheticLambda1
                @Override // io.rong.imlib.thread.IAction
                public final void action() {
                    this.f$0.m351lambda$removeRemoteConversations$54$iorongimlibNativeClient(conversationIdentifiers, callback);
                }
            });
        }
    }

    /* renamed from: lambda$removeRemoteConversations$54$io-rong-imlib-NativeClient, reason: not valid java name */
    /* synthetic */ void m351lambda$removeRemoteConversations$54$iorongimlibNativeClient(List list, final IOperationCallback iOperationCallback) {
        NativeObject.Conversation[] conversationArr = new NativeObject.Conversation[list.size()];
        for (int i = 0; i < list.size(); i++) {
            NativeObject.Conversation conversation = new NativeObject.Conversation();
            conversation.setConversationType(((ConversationIdentifier) list.get(i)).getTypeValue());
            conversation.setTargetId(((ConversationIdentifier) list.get(i)).getTargetId());
            conversation.setChannelId(((ConversationIdentifier) list.get(i)).getChannelId());
            conversationArr[i] = conversation;
        }
        this.nativeObj.RemoveRemoteConversations(conversationArr, new NativeObject.PublishAckListener() { // from class: io.rong.imlib.NativeClient.215
            @Override // io.rong.imlib.NativeObject.PublishAckListener
            public void operationComplete(int code, String msgUId, long sendTime) {
                RLog.d(NativeClient.TAG, "removeRemoteConversation code is :" + code + ": msgUId is " + msgUId + " : sendTime is " + sendTime);
                NativeClient.this.handleOperationCallback(code, iOperationCallback);
            }
        });
    }

    public void setReadTimestamp(final String targetId, final String channelId, final int categoryId, final long timestamp, final IOperationCallback callback) {
        if (!this.nativeObj.isSoLoadFinished()) {
            RLog.e(TAG, "Not call init, or so file load failed.");
            handleOperationCallback(IRongCoreEnum.CoreErrorCode.BIZ_ERROR_CLIENT_NOT_INIT.getValue(), callback);
        } else {
            WorkThreadPool.executeTask(new IAction() { // from class: io.rong.imlib.NativeClient$$ExternalSyntheticLambda34
                @Override // io.rong.imlib.thread.IAction
                public final void action() {
                    this.f$0.m369lambda$setReadTimestamp$55$iorongimlibNativeClient(targetId, categoryId, timestamp, callback, channelId);
                }
            });
        }
    }

    /* renamed from: lambda$setReadTimestamp$55$io-rong-imlib-NativeClient, reason: not valid java name */
    /* synthetic */ void m369lambda$setReadTimestamp$55$iorongimlibNativeClient(String str, int i, long j, final IOperationCallback iOperationCallback, String str2) {
        int iSetReadTimestamp = this.nativeObj.SetReadTimestamp(str, i, j, new NativeObject.PublishAckListener() { // from class: io.rong.imlib.NativeClient.216
            @Override // io.rong.imlib.NativeObject.PublishAckListener
            public void operationComplete(int code, String msgUId, long sendTime) {
                RLog.d(NativeClient.TAG, "setReadTimestamp code is :" + code + ": msgUId is " + msgUId);
                NativeClient.this.handleOperationCallback(code, iOperationCallback);
            }
        }, str2);
        if (iSetReadTimestamp != 0) {
            handleOperationCallback(iSetReadTimestamp, iOperationCallback);
        }
    }

    /* JADX INFO: Access modifiers changed from: private */
    public List<String> mappingGroupErrorKeys(String[] errorKeys) {
        ArrayList arrayList = new ArrayList();
        for (String str : errorKeys) {
            if ("name".equals(str)) {
                arrayList.add("groupName");
            } else if ("announcement".equals(str)) {
                arrayList.add("notice");
            } else if ("portraitUrl".equals(str)) {
                arrayList.add("portraitUri");
            } else {
                arrayList.add(str);
            }
        }
        return arrayList;
    }

    public void setStreamMessageRequestEventListener(IStreamMessageRequestEventListener listener) {
        this.mStreamMessageListener = listener;
    }

    public void requestStreamMessageContent(StreamMessageRequestParams params, final IOperationCallback callback) {
        if (!this.nativeObj.isSoLoadFinished()) {
            RLog.e(TAG, "Not call init, or so file load failed.");
            handleOperationCallback(IRongCoreEnum.CoreErrorCode.BIZ_ERROR_CLIENT_NOT_INIT.getValue(), callback);
            return;
        }
        if (this.mStreamMsgMap.get(params.getMessageUid()) != null) {
            handleOperationCallback(IRongCoreEnum.CoreErrorCode.STREAM_MESSAGE_REQUEST_IN_PROCESS.getValue(), callback);
            return;
        }
        final String messageUid = params.getMessageUid();
        Message messageByUid = getMessageByUid(messageUid);
        if (messageByUid == null) {
            handleOperationCallback(IRongCoreEnum.CoreErrorCode.RC_DB_DATA_NOT_FOUND.getValue(), callback);
            return;
        }
        if ((messageByUid.getContent() instanceof StreamMessage) && ((StreamMessage) messageByUid.getContent()).isSync()) {
            handleOperationCallback(IRongCoreEnum.CoreErrorCode.SUCCESS.getValue(), callback);
            return;
        }
        String streamServer = getStreamServer();
        if (TextUtils.isEmpty(streamServer)) {
            handleOperationCallback(IRongCoreEnum.CoreErrorCode.STREAM_MESSAGE_DISABLE.getValue(), callback);
            return;
        }
        if (SSEManager.getInstance().getCurrentRequests() >= 3) {
            handleOperationCallback(IRongCoreEnum.CoreErrorCode.STREAM_MESSAGE_REQUEST_COUNT_LIMIT_EXCEEDED.getValue(), callback);
            return;
        }
        FwLog.info(FwLog.LogTag.L_REQUEST_STREAM_MESSAGE_O, FwLog.param(ToygerFaceService.KEY_TOYGER_UID, messageUid));
        this.mStreamMsgMap.put(messageUid, messageByUid);
        SSEManager.getInstance().addRequest(new SSEManager.SSERequest.Builder().setTag(messageUid).url(SSECommon.getRequestUrl(streamServer)).addHeader(SSEManager.APP_KEY, this.appKey).addHeader("Authorization", SSEManager.BEARER + getToken()).addParam(SSEManager.SDK_VERSION, RongCoreClient.getVersion()).addParam(SSEManager.MESSAGE_UID, messageUid).addParam(SSEManager.PLATFORM, SSEManager.PLATFORM_VALUE).setCallback(new SSECallback() { // from class: io.rong.imlib.NativeClient.217
            @Override // io.rong.imlib.filetransfer.sse.SSECallback
            public void onConnected() {
                int value = IRongCoreEnum.CoreErrorCode.SUCCESS.getValue();
                FwLog.info(FwLog.LogTag.L_REQUEST_STREAM_MESSAGE_S, FwLog.param(ToygerFaceService.KEY_TOYGER_UID, messageUid).add("respCode", Integer.valueOf(value)));
                NativeClient.this.handleOperationCallback(value, callback);
            }

            @Override // io.rong.imlib.filetransfer.sse.SSECallback
            public void onConnectionFailure(int code, String errorBody) {
                FwLog.error(FwLog.LogTag.L_REQUEST_STREAM_MESSAGE_E, FwLog.param(ToygerFaceService.KEY_TOYGER_UID, messageUid).add("respCode", Integer.valueOf(code)).add("errorBody", errorBody));
                NativeClient.this.mStreamMsgMap.remove(messageUid);
                NativeClient.this.handleOperationCallback(IRongCoreEnum.CoreErrorCode.STREAM_MESSAGE_REQUEST_FAIL.getValue(), callback);
            }

            @Override // io.rong.imlib.filetransfer.sse.SSECallback
            public void onEvent(Object tag, SSEEventType eventType, String data) {
                RLog.d(NativeClient.TAG, "onEvent: uid = " + tag + " eventType = " + eventType.getValue() + " data = " + data);
                FwLog.info(FwLog.LogTag.L_RECEIVE_STREAM_EVENT_S, FwLog.param(ToygerFaceService.KEY_TOYGER_UID, messageUid).add(ToygerFaceService.KEY_TOYGER_UID, tag).add("eventType", eventType.getValue()).add("data", eventType == SSEEventType.COMPLETE ? data : ""));
                if (NativeClient.this.mStreamMessageListener == null) {
                    return;
                }
                try {
                    NativeClient.this.handleSSEEvent((String) tag, eventType, data);
                } catch (Exception e) {
                    RLog.e(NativeClient.TAG, "handleSSEEvent error", e);
                }
            }

            @Override // io.rong.imlib.filetransfer.sse.SSECallback
            public void onFailure(Exception ex) {
                FwLog.error(FwLog.LogTag.L_REQUEST_STREAM_MESSAGE_E, FwLog.param(ToygerFaceService.KEY_TOYGER_UID, messageUid).add("ex_message", ex.getMessage()));
                NativeClient.this.mStreamMsgMap.remove(messageUid);
                try {
                    NativeClient.this.mStreamMessageListener.onComplete(messageUid, IRongCoreEnum.CoreErrorCode.STREAM_MESSAGE_REQUEST_FAIL.getValue());
                } catch (Exception e) {
                    RLog.e(NativeClient.TAG, "handleSSEEvent error", e);
                }
            }
        }).build());
    }

    /* JADX INFO: Access modifiers changed from: private */
    public void handleSSEEvent(String messageUid, SSEEventType eventType, String data) throws Exception {
        Message message = this.mStreamMsgMap.get(messageUid);
        if (message == null) {
            RLog.i(TAG, "handleSSEEvent message is null");
            return;
        }
        StreamMessage streamMessage = (StreamMessage) message.getContent();
        SSEDataModel json = SSECommon.parseJson(data);
        int i = AnonymousClass223.$SwitchMap$io$rong$imlib$filetransfer$sse$SSEEventType[eventType.ordinal()];
        if (i == 1) {
            streamMessage.setContent("");
            setMessageContent(message.getMessageId(), streamMessage.encode(), message.getObjectName(), getSearchableWord(streamMessage));
            this.mStreamMessageListener.onInit(messageUid);
        } else if (i == 2) {
            SSECommon.updateStreamMessage(eventType, streamMessage, json);
            setMessageContent(message.getMessageId(), streamMessage.encode(), message.getObjectName(), getSearchableWord(streamMessage));
            this.mStreamMessageListener.onData(message, new StreamMessageChunkInfo(json.getContent()));
        } else {
            SSECommon.updateStreamMessage(eventType, streamMessage, json);
            setMessageContent(message.getMessageId(), streamMessage.encode(), message.getObjectName(), getSearchableWord(streamMessage));
            this.mStreamMsgMap.remove(messageUid);
            this.mStreamMessageListener.onComplete(messageUid, json.getStopReason());
        }
    }

    /* renamed from: io.rong.imlib.NativeClient$223, reason: invalid class name */
    static /* synthetic */ class AnonymousClass223 {
        static final /* synthetic */ int[] $SwitchMap$io$rong$imlib$filetransfer$sse$SSEEventType;

        static {
            int[] iArr = new int[SSEEventType.values().length];
            $SwitchMap$io$rong$imlib$filetransfer$sse$SSEEventType = iArr;
            try {
                iArr[SSEEventType.INIT.ordinal()] = 1;
            } catch (NoSuchFieldError unused) {
            }
            try {
                $SwitchMap$io$rong$imlib$filetransfer$sse$SSEEventType[SSEEventType.DATA.ordinal()] = 2;
            } catch (NoSuchFieldError unused2) {
            }
        }
    }

    public void sendReadReceiptResponseV5(final ConversationIdentifier identifier, final List<String> messageUIds, final IOperationCallback callback) {
        if (!this.nativeObj.isSoLoadFinished()) {
            RLog.e(TAG, "Not call init, or so file load failed.");
            handleOperationCallback(IRongCoreEnum.CoreErrorCode.BIZ_ERROR_CLIENT_NOT_INIT.getValue(), callback);
        } else {
            WorkThreadPool.executeTask(new IAction() { // from class: io.rong.imlib.NativeClient$$ExternalSyntheticLambda7
                @Override // io.rong.imlib.thread.IAction
                public final void action() {
                    this.f$0.m358lambda$sendReadReceiptResponseV5$57$iorongimlibNativeClient(messageUIds, identifier, callback);
                }
            });
        }
    }

    /* renamed from: lambda$sendReadReceiptResponseV5$57$io-rong-imlib-NativeClient, reason: not valid java name */
    /* synthetic */ void m358lambda$sendReadReceiptResponseV5$57$iorongimlibNativeClient(List list, ConversationIdentifier conversationIdentifier, final IOperationCallback iOperationCallback) {
        String[] strArr = (String[]) list.toArray(new String[0]);
        NativeObject.Message[] messageByUIds = getMessageByUIds(strArr);
        if (messageByUIds != null && messageByUIds.length > 0) {
            for (NativeObject.Message message : messageByUIds) {
                if (message != null) {
                    getMessageTagInfo(convertMessage(message).getContent());
                    if (message.getConversationType() != conversationIdentifier.getType().getValue() || !message.getTargetId().equals(conversationIdentifier.getTargetId())) {
                        Arrays.fill(messageByUIds, (Object) null);
                        handleOperationCallback(IRongCoreEnum.CoreErrorCode.RC_INVALID_PARAMETER_MESSAGE_LIST.getValue(), iOperationCallback);
                        return;
                    } else if (!message.isNeedReceipt() || !message.getMessageDirection()) {
                        Arrays.fill(messageByUIds, (Object) null);
                        handleOperationCallback(IRongCoreEnum.CoreErrorCode.MESSAGE_READ_RECEIPT_NOT_SUPPORT.getValue(), iOperationCallback);
                        return;
                    }
                }
            }
            Arrays.fill(messageByUIds, (Object) null);
        }
        int iSendReadReceiptByReadReceiptType = this.nativeObj.SendReadReceiptByReadReceiptType(conversationIdentifier.getTypeValue(), conversationIdentifier.getTargetId(), conversationIdentifier.getChannelId(), 0, strArr, new NativeObject.OperationCallback() { // from class: io.rong.imlib.NativeClient$$ExternalSyntheticLambda41
            @Override // io.rong.imlib.NativeObject.OperationCallback
            public final void OnOperationComplete(int i, int i2, String str) {
                this.f$0.m357lambda$sendReadReceiptResponseV5$56$iorongimlibNativeClient(iOperationCallback, i, i2, str);
            }
        });
        if (iSendReadReceiptByReadReceiptType != 0) {
            handleOperationCallback(iSendReadReceiptByReadReceiptType, iOperationCallback);
        }
    }

    /* renamed from: lambda$sendReadReceiptResponseV5$56$io-rong-imlib-NativeClient, reason: not valid java name */
    /* synthetic */ void m357lambda$sendReadReceiptResponseV5$56$iorongimlibNativeClient(IOperationCallback iOperationCallback, int i, int i2, String str) {
        handleOperationCallback(i, iOperationCallback);
    }

    public void getMessageReadReceiptInfoV5(final ConversationIdentifier identifier, final List<String> messageUIds, final IProgressResultCallback callback) {
        if (!this.nativeObj.isSoLoadFinished()) {
            RLog.e(TAG, "Not call init, or so file load failed.");
            handleProgressResultCallbackFailure(IRongCoreEnum.CoreErrorCode.BIZ_ERROR_CLIENT_NOT_INIT.getValue(), callback);
        } else {
            WorkThreadPool.executeTask(new IAction() { // from class: io.rong.imlib.NativeClient$$ExternalSyntheticLambda16
                @Override // io.rong.imlib.thread.IAction
                public final void action() {
                    this.f$0.m324lambda$getMessageReadReceiptInfoV5$59$iorongimlibNativeClient(messageUIds, identifier, callback);
                }
            });
        }
    }

    /* renamed from: lambda$getMessageReadReceiptInfoV5$59$io-rong-imlib-NativeClient, reason: not valid java name */
    /* synthetic */ void m324lambda$getMessageReadReceiptInfoV5$59$iorongimlibNativeClient(List list, ConversationIdentifier conversationIdentifier, final IProgressResultCallback iProgressResultCallback) {
        NativeObject.Message[] messageByUIds = getMessageByUIds((String[]) list.toArray(new String[0]));
        if (messageByUIds != null && messageByUIds.length > 0) {
            for (NativeObject.Message message : messageByUIds) {
                if (message != null) {
                    if (message.getConversationType() != conversationIdentifier.getType().getValue() || !message.getTargetId().equals(conversationIdentifier.getTargetId())) {
                        Arrays.fill(messageByUIds, (Object) null);
                        handleProgressResultCallbackFailure(IRongCoreEnum.CoreErrorCode.RC_INVALID_PARAMETER_MESSAGE_LIST.getValue(), iProgressResultCallback);
                        return;
                    } else if (!message.isNeedReceipt() || message.getMessageDirection()) {
                        Arrays.fill(messageByUIds, (Object) null);
                        handleProgressResultCallbackFailure(IRongCoreEnum.CoreErrorCode.MESSAGE_READ_RECEIPT_NOT_SUPPORT.getValue(), iProgressResultCallback);
                        return;
                    }
                }
            }
            Arrays.fill(messageByUIds, (Object) null);
        }
        NativeObject.MessageIdentifier[] messageIdentifierArr = new NativeObject.MessageIdentifier[list.size()];
        for (int i = 0; i < list.size(); i++) {
            messageIdentifierArr[i] = getMessageIdentifier(ConversationIdentifier.obtain(Conversation.ConversationType.setValue(conversationIdentifier.getTypeValue()), conversationIdentifier.getTargetId(), conversationIdentifier.getChannelId()), (String) list.get(i));
        }
        int iGetReadReceiptCount = this.nativeObj.GetReadReceiptCount(messageIdentifierArr, new NativeObject.GetReadReceiptCountCallback() { // from class: io.rong.imlib.NativeClient$$ExternalSyntheticLambda44
            @Override // io.rong.imlib.NativeObject.GetReadReceiptCountCallback
            public final void OnGetReadReceiptCountComplete(int i2, NativeObject.ReadReceiptInfo[] readReceiptInfoArr) {
                this.f$0.m323lambda$getMessageReadReceiptInfoV5$58$iorongimlibNativeClient(iProgressResultCallback, i2, readReceiptInfoArr);
            }
        });
        if (iGetReadReceiptCount != 0) {
            handleProgressResultCallbackFailure(iGetReadReceiptCount, iProgressResultCallback);
        }
    }

    /* renamed from: lambda$getMessageReadReceiptInfoV5$58$io-rong-imlib-NativeClient, reason: not valid java name */
    /* synthetic */ void m323lambda$getMessageReadReceiptInfoV5$58$iorongimlibNativeClient(IProgressResultCallback iProgressResultCallback, int i, NativeObject.ReadReceiptInfo[] readReceiptInfoArr) {
        if (i != 0) {
            handleProgressResultCallbackFailure(i, iProgressResultCallback);
            return;
        }
        ArrayList arrayList = new ArrayList();
        if (readReceiptInfoArr == null || readReceiptInfoArr.length == 0) {
            handleProgressResultCallbackComplete(arrayList, iProgressResultCallback);
            return;
        }
        for (NativeObject.ReadReceiptInfo readReceiptInfo : readReceiptInfoArr) {
            arrayList.add(getReadReceiptInfoV5(readReceiptInfo));
        }
        handleProgressResultCallbackComplete(arrayList, iProgressResultCallback);
    }

    public void getMessageReadReceiptInfoV5ByIdentifier(final List<MessageIdentifier> identifiers, final IProgressResultCallback callback) {
        if (!this.nativeObj.isSoLoadFinished()) {
            RLog.e(TAG, "Not call init, or so file load failed.");
            handleProgressResultCallbackFailure(IRongCoreEnum.CoreErrorCode.BIZ_ERROR_CLIENT_NOT_INIT.getValue(), callback);
        } else {
            WorkThreadPool.executeTask(new IAction() { // from class: io.rong.imlib.NativeClient$$ExternalSyntheticLambda72
                @Override // io.rong.imlib.thread.IAction
                public final void action() {
                    this.f$0.m326x62afc544(identifiers, callback);
                }
            });
        }
    }

    /* renamed from: lambda$getMessageReadReceiptInfoV5ByIdentifier$61$io-rong-imlib-NativeClient, reason: not valid java name */
    /* synthetic */ void m326x62afc544(List list, final IProgressResultCallback iProgressResultCallback) {
        NativeObject.MessageIdentifier[] messageIdentifierArr = new NativeObject.MessageIdentifier[list.size()];
        for (int i = 0; i < list.size(); i++) {
            messageIdentifierArr[i] = getMessageIdentifier(((MessageIdentifier) list.get(i)).getIdentifier(), ((MessageIdentifier) list.get(i)).getMessageUId());
        }
        int iGetReadReceiptCount = this.nativeObj.GetReadReceiptCount(messageIdentifierArr, new NativeObject.GetReadReceiptCountCallback() { // from class: io.rong.imlib.NativeClient$$ExternalSyntheticLambda37
            @Override // io.rong.imlib.NativeObject.GetReadReceiptCountCallback
            public final void OnGetReadReceiptCountComplete(int i2, NativeObject.ReadReceiptInfo[] readReceiptInfoArr) {
                this.f$0.m325x71debde5(iProgressResultCallback, i2, readReceiptInfoArr);
            }
        });
        if (iGetReadReceiptCount != 0) {
            handleProgressResultCallbackFailure(iGetReadReceiptCount, iProgressResultCallback);
        }
    }

    /* renamed from: lambda$getMessageReadReceiptInfoV5ByIdentifier$60$io-rong-imlib-NativeClient, reason: not valid java name */
    /* synthetic */ void m325x71debde5(IProgressResultCallback iProgressResultCallback, int i, NativeObject.ReadReceiptInfo[] readReceiptInfoArr) {
        if (i != 0) {
            handleProgressResultCallbackFailure(i, iProgressResultCallback);
            return;
        }
        ArrayList arrayList = new ArrayList();
        if (readReceiptInfoArr == null || readReceiptInfoArr.length == 0) {
            handleProgressResultCallbackComplete(arrayList, iProgressResultCallback);
            return;
        }
        for (NativeObject.ReadReceiptInfo readReceiptInfo : readReceiptInfoArr) {
            arrayList.add(getReadReceiptInfoV5(readReceiptInfo));
        }
        handleProgressResultCallbackComplete(arrayList, iProgressResultCallback);
    }

    public void getMessagesReadReceiptUsersByPageV5(final ConversationIdentifier identifier, final String messageUId, final ReadReceiptUsersOption option, final io.rong.imlib.IResultCallback callback) {
        if (!this.nativeObj.isSoLoadFinished()) {
            RLog.e(TAG, "Not call init, or so file load failed.");
            handleResultCallbackFailure(IRongCoreEnum.CoreErrorCode.BIZ_ERROR_CLIENT_NOT_INIT.getValue(), callback);
        } else {
            WorkThreadPool.executeTask(new IAction() { // from class: io.rong.imlib.NativeClient$$ExternalSyntheticLambda63
                @Override // io.rong.imlib.thread.IAction
                public final void action() {
                    this.f$0.m330x66a69271(messageUId, identifier, callback, option);
                }
            });
        }
    }

    /* renamed from: lambda$getMessagesReadReceiptUsersByPageV5$63$io-rong-imlib-NativeClient, reason: not valid java name */
    /* synthetic */ void m330x66a69271(String str, ConversationIdentifier conversationIdentifier, final io.rong.imlib.IResultCallback iResultCallback, ReadReceiptUsersOption readReceiptUsersOption) {
        Message messageByUid = getMessageByUid(str);
        if (messageByUid != null) {
            if (messageByUid.getConversationType().getValue() != conversationIdentifier.getType().getValue() || !messageByUid.getTargetId().equals(conversationIdentifier.getTargetId())) {
                handleResultCallbackFailure(IRongCoreEnum.CoreErrorCode.RC_INVALID_PARAMETER_MESSAGE_UID.getValue(), iResultCallback);
                return;
            } else if (!messageByUid.isNeedReceipt() || messageByUid.getMessageDirection() == Message.MessageDirection.RECEIVE) {
                handleResultCallbackFailure(IRongCoreEnum.CoreErrorCode.MESSAGE_READ_RECEIPT_NOT_SUPPORT.getValue(), iResultCallback);
                return;
            }
        }
        int iGetReadReceiptUsersByUid = this.nativeObj.GetReadReceiptUsersByUid(conversationIdentifier.getTypeValue(), conversationIdentifier.getTargetId(), conversationIdentifier.getChannelId(), str, readReceiptUsersOption.getPageToken(), readReceiptUsersOption.getReadStatus() == 0, readReceiptUsersOption.getPageCount(), readReceiptUsersOption.getOrder() == 0, new NativeObject.GetReadReceiptsCallback() { // from class: io.rong.imlib.NativeClient$$ExternalSyntheticLambda67
            @Override // io.rong.imlib.NativeObject.GetReadReceiptsCallback
            public final void OnGetReadReceiptsComplete(int i, String str2, NativeObject.ReadReceiptUser[] readReceiptUserArr, int i2) {
                this.f$0.m329x75d58b12(iResultCallback, i, str2, readReceiptUserArr, i2);
            }
        });
        if (iGetReadReceiptUsersByUid != 0) {
            handleResultCallbackFailure(iGetReadReceiptUsersByUid, iResultCallback);
        }
    }

    /* renamed from: lambda$getMessagesReadReceiptUsersByPageV5$62$io-rong-imlib-NativeClient, reason: not valid java name */
    /* synthetic */ void m329x75d58b12(io.rong.imlib.IResultCallback iResultCallback, int i, String str, NativeObject.ReadReceiptUser[] readReceiptUserArr, int i2) {
        if (i != 0) {
            handleResultCallbackFailure(i, iResultCallback);
            return;
        }
        ReadReceiptUsersResult readReceiptUsersResult = new ReadReceiptUsersResult(getReadReceiptUsers(readReceiptUserArr));
        readReceiptUsersResult.setPageToken(str);
        readReceiptUsersResult.setTotalCount(i2);
        handleResultCallbackComplete(readReceiptUsersResult, iResultCallback);
    }

    public void getMessagesReadReceiptByUsersV5(final ConversationIdentifier identifier, final String messageUId, final List<String> userIds, final io.rong.imlib.IResultCallback callback) {
        if (!this.nativeObj.isSoLoadFinished()) {
            RLog.e(TAG, "Not call init, or so file load failed.");
            handleResultCallbackFailure(IRongCoreEnum.CoreErrorCode.BIZ_ERROR_CLIENT_NOT_INIT.getValue(), callback);
        } else {
            WorkThreadPool.executeTask(new IAction() { // from class: io.rong.imlib.NativeClient$$ExternalSyntheticLambda19
                @Override // io.rong.imlib.thread.IAction
                public final void action() {
                    this.f$0.m328x85fd9af2(messageUId, identifier, callback, userIds);
                }
            });
        }
    }

    /* renamed from: lambda$getMessagesReadReceiptByUsersV5$65$io-rong-imlib-NativeClient, reason: not valid java name */
    /* synthetic */ void m328x85fd9af2(String str, ConversationIdentifier conversationIdentifier, final io.rong.imlib.IResultCallback iResultCallback, List list) {
        Message messageByUid = getMessageByUid(str);
        if (messageByUid != null) {
            if (messageByUid.getConversationType().getValue() != conversationIdentifier.getType().getValue() || !messageByUid.getTargetId().equals(conversationIdentifier.getTargetId())) {
                handleResultCallbackFailure(IRongCoreEnum.CoreErrorCode.RC_INVALID_PARAMETER_MESSAGE_UID.getValue(), iResultCallback);
                return;
            } else if (!messageByUid.isNeedReceipt()) {
                handleResultCallbackFailure(IRongCoreEnum.CoreErrorCode.MESSAGE_READ_RECEIPT_NOT_SUPPORT.getValue(), iResultCallback);
                return;
            }
        }
        int iGetReadReceiptStatusForUsersInMessage = this.nativeObj.GetReadReceiptStatusForUsersInMessage(conversationIdentifier.getTypeValue(), conversationIdentifier.getTargetId(), conversationIdentifier.getChannelId(), str, (String[]) list.toArray(new String[0]), new NativeObject.GetReadReceiptsCallback() { // from class: io.rong.imlib.NativeClient$$ExternalSyntheticLambda21
            @Override // io.rong.imlib.NativeObject.GetReadReceiptsCallback
            public final void OnGetReadReceiptsComplete(int i, String str2, NativeObject.ReadReceiptUser[] readReceiptUserArr, int i2) {
                this.f$0.m327x952c9393(iResultCallback, i, str2, readReceiptUserArr, i2);
            }
        });
        if (iGetReadReceiptStatusForUsersInMessage != 0) {
            handleResultCallbackFailure(iGetReadReceiptStatusForUsersInMessage, iResultCallback);
        }
    }

    /* renamed from: lambda$getMessagesReadReceiptByUsersV5$64$io-rong-imlib-NativeClient, reason: not valid java name */
    /* synthetic */ void m327x952c9393(io.rong.imlib.IResultCallback iResultCallback, int i, String str, NativeObject.ReadReceiptUser[] readReceiptUserArr, int i2) {
        if (i != 0) {
            handleResultCallbackFailure(i, iResultCallback);
            return;
        }
        ReadReceiptUsersResult readReceiptUsersResult = new ReadReceiptUsersResult(getReadReceiptUsers(readReceiptUserArr));
        readReceiptUsersResult.setPageToken(str);
        readReceiptUsersResult.setTotalCount(i2);
        handleResultCallbackComplete(readReceiptUsersResult, iResultCallback);
    }

    public void MessageReadReceiptV5Listener(IMessageReadReceiptV5Listener listener) {
        if (this.nativeObj.isSoLoadFinished()) {
            this.mMessageReadReceiptV5Listener = listener;
            this.nativeObj.SetReadReceiptListener(this.mReadReceiptListener);
        }
    }

    public void setSpeechToTextListener(ISpeechToTextListener listener) {
        if (this.mSpeechToTextListener == null) {
            this.mSpeechToTextListener = listener;
        }
    }

    public void requestSpeechToTextForMessage(final String messageUId, final IOperationCallback callback) {
        if (!this.nativeObj.isSoLoadFinished()) {
            RLog.e(TAG, "Not call init, or so file load failed.");
            handleOperationCallback(IRongCoreEnum.CoreErrorCode.BIZ_ERROR_CLIENT_NOT_INIT.getValue(), callback);
        } else if (!NavigationClient.getInstance().getAIBusinessTypeSub(mContext)) {
            handleOperationCallback(IRongCoreEnum.CoreErrorCode.SPEECH_TO_TEXT_DISABLE.getValue(), callback);
        } else if (getMessageByUid(messageUId) == null) {
            handleOperationCallback(IRongCoreEnum.CoreErrorCode.RC_DB_DATA_NOT_FOUND.getValue(), callback);
        } else {
            WorkThreadPool.executeTask(new IAction() { // from class: io.rong.imlib.NativeClient$$ExternalSyntheticLambda30
                @Override // io.rong.imlib.thread.IAction
                public final void action() {
                    this.f$0.m353x83d0af77(messageUId, callback);
                }
            });
        }
    }

    /* renamed from: lambda$requestSpeechToTextForMessage$67$io-rong-imlib-NativeClient, reason: not valid java name */
    /* synthetic */ void m353x83d0af77(final String str, IOperationCallback iOperationCallback) {
        int iSpeechToText = this.nativeObj.SpeechToText(str, new NativeObject.SpeechToTextResultCallback() { // from class: io.rong.imlib.NativeClient$$ExternalSyntheticLambda59
            @Override // io.rong.imlib.NativeObject.SpeechToTextResultCallback
            public final void OnSpeechToTextResult(int i, NativeObject.SpeechToTextPayload speechToTextPayload) {
                this.f$0.m352x92ffa818(str, i, speechToTextPayload);
            }
        });
        if (iSpeechToText != 0) {
            handleOperationCallback(iSpeechToText, iOperationCallback);
        } else {
            handleOperationCallback(IRongCoreEnum.CoreErrorCode.SUCCESS.getValue(), iOperationCallback);
        }
    }

    /* renamed from: lambda$requestSpeechToTextForMessage$66$io-rong-imlib-NativeClient, reason: not valid java name */
    /* synthetic */ void m352x92ffa818(String str, int i, NativeObject.SpeechToTextPayload speechToTextPayload) {
        if (this.mSpeechToTextListener == null) {
            return;
        }
        try {
            this.mSpeechToTextListener.onSpeechToTextComplete(new SpeechToTextInfo(SpeechToTextInfo.SpeechToTextStatus.fromValue(speechToTextPayload.getStatus()), speechToTextPayload.getText(), speechToTextPayload.isVisible()), str, i);
        } catch (RemoteException e) {
            e.printStackTrace();
        }
    }

    public void setMessageSpeechToTextVisible(final int messageId, final boolean isVisible, final IOperationCallback callback) {
        if (!this.nativeObj.isSoLoadFinished()) {
            RLog.e(TAG, "Not call init, or so file load failed.");
            handleOperationCallback(IRongCoreEnum.CoreErrorCode.BIZ_ERROR_CLIENT_NOT_INIT.getValue(), callback);
        } else {
            WorkThreadPool.executeTask(new IAction() { // from class: io.rong.imlib.NativeClient$$ExternalSyntheticLambda38
                @Override // io.rong.imlib.thread.IAction
                public final void action() {
                    this.f$0.m367xd32ef5c2(messageId, isVisible, callback);
                }
            });
        }
    }

    /* renamed from: lambda$setMessageSpeechToTextVisible$68$io-rong-imlib-NativeClient, reason: not valid java name */
    /* synthetic */ void m367xd32ef5c2(int i, boolean z, IOperationCallback iOperationCallback) {
        int iUpdateSpeechToTextVisible = this.nativeObj.UpdateSpeechToTextVisible(i, z);
        if (iUpdateSpeechToTextVisible != 0) {
            handleOperationCallback(iUpdateSpeechToTextVisible, iOperationCallback);
        } else {
            handleOperationCallback(IRongCoreEnum.CoreErrorCode.SUCCESS.getValue(), iOperationCallback);
        }
    }

    public void setTranslateListener(ITranslateListener listener) {
        if (this.mTranslateListener == null) {
            this.mTranslateListener = listener;
        }
    }

    public void translateMessagesWithParams(final TranslateMessagesParams params, final IOperationCallback callback) {
        if (!this.nativeObj.isSoLoadFinished()) {
            RLog.e(TAG, "Not call init, or so file load failed.");
            handleOperationCallback(IRongCoreEnum.CoreErrorCode.BIZ_ERROR_CLIENT_NOT_INIT.getValue(), callback);
        } else if (params == null || params.getList() == null) {
            handleOperationCallback(IRongCoreEnum.CoreErrorCode.PARAMETER_ERROR.getValue(), callback);
        } else {
            WorkThreadPool.executeTask(new IAction() { // from class: io.rong.imlib.NativeClient$$ExternalSyntheticLambda39
                @Override // io.rong.imlib.thread.IAction
                public final void action() {
                    this.f$0.m372lambda$translateMessagesWithParams$69$iorongimlibNativeClient(params, callback);
                }
            });
        }
    }

    /* renamed from: lambda$translateMessagesWithParams$69$io-rong-imlib-NativeClient, reason: not valid java name */
    /* synthetic */ void m372lambda$translateMessagesWithParams$69$iorongimlibNativeClient(TranslateMessagesParams translateMessagesParams, final IOperationCallback iOperationCallback) {
        try {
            List<TranslateMessageParam> list = translateMessagesParams.getList();
            NativeObject.TranslateMessageParam[] translateMessageParamArr = new NativeObject.TranslateMessageParam[list.size()];
            for (int i = 0; i < list.size(); i++) {
                TranslateMessageParam translateMessageParam = list.get(i);
                NativeObject.TranslateMessageParam translateMessageParam2 = new NativeObject.TranslateMessageParam();
                NativeObject.MessageRecognitionIdentifier messageRecognitionIdentifier = new NativeObject.MessageRecognitionIdentifier();
                messageRecognitionIdentifier.setMessageUid(translateMessageParam.getIdentifier());
                messageRecognitionIdentifier.setInputSource(0);
                translateMessageParam2.setMessageRecognitionIdentifier(messageRecognitionIdentifier);
                translateMessageParam2.setSourceLanguage(translateMessageParam.getSourceLanguage());
                translateMessageParam2.setTargetLanguage(translateMessageParam.getTargetLanguage());
                translateMessageParamArr[i] = translateMessageParam2;
            }
            NativeObject.TranslateOptions translateOptions = new NativeObject.TranslateOptions();
            translateOptions.setForceRetranslate(translateMessagesParams.isForce());
            translateOptions.setTranslationServiceType(translateMessagesParams.getMode() != null ? translateMessagesParams.getMode().getValue() : 0);
            int iTranslateMessages = this.nativeObj.TranslateMessages(translateMessageParamArr, translateOptions, new NativeObject.OperationCallback() { // from class: io.rong.imlib.NativeClient.218
                @Override // io.rong.imlib.NativeObject.OperationCallback
                public void OnOperationComplete(int code, int pCode, String context) {
                    NativeClient.this.handleOperationCallback(code, iOperationCallback);
                }
            });
            if (iTranslateMessages != 0) {
                handleOperationCallback(iTranslateMessages, iOperationCallback);
            }
        } catch (Exception e) {
            RLog.e(TAG, "translateMessagesWithParams", e);
            handleOperationCallback(IRongCoreEnum.CoreErrorCode.PARAMETER_ERROR.getValue(), iOperationCallback);
        }
    }

    public void translateTextsWithParams(final TranslateTextsParams params, final IOperationCallback callback) {
        if (!this.nativeObj.isSoLoadFinished()) {
            RLog.e(TAG, "Not call init, or so file load failed.");
            handleOperationCallback(IRongCoreEnum.CoreErrorCode.BIZ_ERROR_CLIENT_NOT_INIT.getValue(), callback);
        } else if (params == null || params.getList() == null) {
            handleOperationCallback(IRongCoreEnum.CoreErrorCode.PARAMETER_ERROR.getValue(), callback);
        } else {
            WorkThreadPool.executeTask(new IAction() { // from class: io.rong.imlib.NativeClient$$ExternalSyntheticLambda40
                @Override // io.rong.imlib.thread.IAction
                public final void action() {
                    this.f$0.m373lambda$translateTextsWithParams$70$iorongimlibNativeClient(params, callback);
                }
            });
        }
    }

    /* renamed from: lambda$translateTextsWithParams$70$io-rong-imlib-NativeClient, reason: not valid java name */
    /* synthetic */ void m373lambda$translateTextsWithParams$70$iorongimlibNativeClient(TranslateTextsParams translateTextsParams, final IOperationCallback iOperationCallback) {
        try {
            List<TranslateTextParam> list = translateTextsParams.getList();
            NativeObject.TranslateMessageParam[] translateMessageParamArr = new NativeObject.TranslateMessageParam[list.size()];
            for (int i = 0; i < list.size(); i++) {
                TranslateTextParam translateTextParam = list.get(i);
                NativeObject.TranslateMessageParam translateMessageParam = new NativeObject.TranslateMessageParam();
                NativeObject.MessageRecognitionIdentifier messageRecognitionIdentifier = new NativeObject.MessageRecognitionIdentifier();
                messageRecognitionIdentifier.setMessageUid(translateTextParam.getIdentifier());
                messageRecognitionIdentifier.setCustomText(translateTextParam.getText());
                messageRecognitionIdentifier.setInputSource(1);
                translateMessageParam.setMessageRecognitionIdentifier(messageRecognitionIdentifier);
                translateMessageParam.setSourceLanguage(translateTextParam.getSourceLanguage());
                translateMessageParam.setTargetLanguage(translateTextParam.getTargetLanguage());
                translateMessageParamArr[i] = translateMessageParam;
            }
            NativeObject.TranslateOptions translateOptions = new NativeObject.TranslateOptions();
            translateOptions.setForceRetranslate(false);
            translateOptions.setTranslationServiceType(translateTextsParams.getMode() != null ? translateTextsParams.getMode().getValue() : 0);
            int iTranslateMessages = this.nativeObj.TranslateMessages(translateMessageParamArr, translateOptions, new NativeObject.OperationCallback() { // from class: io.rong.imlib.NativeClient.219
                @Override // io.rong.imlib.NativeObject.OperationCallback
                public void OnOperationComplete(int code, int pCode, String context) {
                    NativeClient.this.handleOperationCallback(code, iOperationCallback);
                }
            });
            if (iTranslateMessages != 0) {
                handleOperationCallback(iTranslateMessages, iOperationCallback);
            }
        } catch (Exception e) {
            RLog.e(TAG, "translateTextsWithParams", e);
            handleOperationCallback(IRongCoreEnum.CoreErrorCode.PARAMETER_ERROR.getValue(), iOperationCallback);
        }
    }

    public void batchSetConversationTranslateStrategy(List<ConversationIdentifier> identifiers, int strategy, IOperationCallback callback) {
        if (!this.nativeObj.isSoLoadFinished()) {
            RLog.e(TAG, "Not call init, or so file load failed.");
            handleOperationCallback(IRongCoreEnum.CoreErrorCode.BIZ_ERROR_CLIENT_NOT_INIT.getValue(), callback);
            return;
        }
        int iErrorCodeForIdentifierList = errorCodeForIdentifierList(identifiers);
        if (iErrorCodeForIdentifierList != 0) {
            handleOperationCallback(iErrorCodeForIdentifierList, callback);
        } else {
            ProtocolSingleThreadPool.getInstance().execute(new AnonymousClass220(identifiers, strategy, callback));
        }
    }

    /* renamed from: io.rong.imlib.NativeClient$220, reason: invalid class name */
    class AnonymousClass220 implements IAction {
        final /* synthetic */ IOperationCallback val$callback;
        final /* synthetic */ List val$identifiers;
        final /* synthetic */ int val$strategy;

        AnonymousClass220(final List val$identifiers, final int val$strategy, final IOperationCallback val$callback) {
            this.val$identifiers = val$identifiers;
            this.val$strategy = val$strategy;
            this.val$callback = val$callback;
        }

        @Override // io.rong.imlib.thread.IAction
        public void action() {
            NativeClient.this.handleOperationCallback(NativeClient.this.nativeObj.UpdateConversationStatus(NativeClient.this.convertTargetIsTopItem(this.val$identifiers, this.val$strategy), new NativeObject.PostQueryCallback() { // from class: io.rong.imlib.NativeClient$220$$ExternalSyntheticLambda0
                @Override // io.rong.imlib.NativeObject.PostQueryCallback
                public final void OnQueryComplete(int i) {
                    RLog.i(NativeClient.TAG, "batchSetConversationTranslateStrategy code = " + i);
                }
            }), this.val$callback);
        }
    }

    public void setTranslateEventListener(ITranslateListener listener) {
        if (!this.nativeObj.isSoLoadFinished()) {
            RLog.e(TAG, "Not call init, or so file load failed.");
        } else {
            this.mTranslateListener = listener;
            this.nativeObj.SetTranslateEventListener(this.mNativeTranslateListener);
        }
    }

    public void modifyMessage(final String uid, final byte[] messageContent, final List<String> searchableWord, final String objName, final IModifyMessageCallback callback) {
        if (!this.nativeObj.isSoLoadFinished()) {
            RLog.e(TAG, "Not call init, or so file load failed.");
            handleModifyMessageCallback(IRongCoreEnum.CoreErrorCode.BIZ_ERROR_CLIENT_NOT_INIT.getValue(), null, callback);
            return;
        }
        Message messageByUid = getMessageByUid(uid);
        if (messageByUid == null) {
            if (callback != null) {
                handleModifyMessageCallback(IRongCoreEnum.CoreErrorCode.RC_INVALID_PARAMETER_MESSAGE_CONTENT.getValue(), null, callback);
            }
        } else if (TextUtils.equals(messageByUid.getObjectName(), objName)) {
            final String str = new String(messageContent, StandardCharsets.UTF_8);
            final String searchableWordString = getSearchableWordString(searchableWord);
            WorkThreadPool.executeTask(new IAction() { // from class: io.rong.imlib.NativeClient$$ExternalSyntheticLambda3
                @Override // io.rong.imlib.thread.IAction
                public final void action() {
                    this.f$0.m347lambda$modifyMessage$71$iorongimlibNativeClient(uid, str, searchableWordString, callback);
                }
            });
        } else if (callback != null) {
            handleModifyMessageCallback(IRongCoreEnum.CoreErrorCode.RC_INVALID_PARAMETER_MESSAGE_CONTENT.getValue(), null, callback);
        }
    }

    /* renamed from: lambda$modifyMessage$71$io-rong-imlib-NativeClient, reason: not valid java name */
    /* synthetic */ void m347lambda$modifyMessage$71$iorongimlibNativeClient(String str, String str2, String str3, final IModifyMessageCallback iModifyMessageCallback) {
        this.nativeObj.EditMessage(str, str2, str3, new NativeObject.EditMessageCallback() { // from class: io.rong.imlib.NativeClient.221
            @Override // io.rong.imlib.NativeObject.EditMessageCallback
            public void onEditComplete(int code, NativeObject.Message msg) {
                NativeClient.this.handleModifyMessageCallback(code, (msg == null || msg.getMessageId() <= 0) ? null : NativeClient.convertMessage(msg), iModifyMessageCallback);
            }
        });
    }

    public void setMessageModifiedListener(IMessageModifiedListener listener) {
        this.mMessageModifiedListener = listener;
    }

    public void resetModifiedMessageSyncCompletedValue() {
        this.modifiedMessageSyncCompleted = false;
    }

    public void refreshReferenceMessageWithParams(final RefreshReferenceMessageParams params, final IRefreshReferenceMessageCallback callback) {
        if (!this.nativeObj.isSoLoadFinished()) {
            RLog.e(TAG, "Not call init, or so file load failed.");
            if (callback != null) {
                try {
                    callback.onError(IRongCoreEnum.CoreErrorCode.BIZ_ERROR_CLIENT_NOT_INIT.getValue());
                    return;
                } catch (RemoteException e) {
                    throw new RuntimeException(e);
                }
            }
            return;
        }
        WorkThreadPool.executeTask(new IAction() { // from class: io.rong.imlib.NativeClient$$ExternalSyntheticLambda27
            @Override // io.rong.imlib.thread.IAction
            public final void action() {
                this.f$0.m350x4bb43f49(params, callback);
            }
        });
    }

    /* renamed from: lambda$refreshReferenceMessageWithParams$72$io-rong-imlib-NativeClient, reason: not valid java name */
    /* synthetic */ void m350x4bb43f49(RefreshReferenceMessageParams refreshReferenceMessageParams, final IRefreshReferenceMessageCallback iRefreshReferenceMessageCallback) {
        this.nativeObj.GetQuotingMessageByUId(refreshReferenceMessageParams.getConversationIdentifier().getTargetId(), refreshReferenceMessageParams.getConversationIdentifier().getTypeValue(), refreshReferenceMessageParams.getConversationIdentifier().getChannelId(), (String[]) refreshReferenceMessageParams.getMessageUIds().toArray(new String[0]), new NativeObject.QuotingMessageCallback() { // from class: io.rong.imlib.NativeClient.222
            @Override // io.rong.imlib.NativeObject.QuotingMessageCallback
            public void onError(int code) {
                IRefreshReferenceMessageCallback iRefreshReferenceMessageCallback2 = iRefreshReferenceMessageCallback;
                if (iRefreshReferenceMessageCallback2 != null) {
                    try {
                        iRefreshReferenceMessageCallback2.onError(code);
                    } catch (RemoteException e) {
                        throw new RuntimeException(e);
                    }
                }
            }

            @Override // io.rong.imlib.NativeObject.QuotingMessageCallback
            public void onLocalMessage(NativeObject.QuotingMessageInfo[] info) {
                if (iRefreshReferenceMessageCallback != null) {
                    ArrayList arrayList = new ArrayList();
                    if (info != null && info.length > 0) {
                        for (NativeObject.QuotingMessageInfo quotingMessageInfo : info) {
                            IRongCoreEnum.CoreErrorCode coreErrorCodeValueOf = IRongCoreEnum.CoreErrorCode.valueOf(quotingMessageInfo.getCode());
                            arrayList.add(new MessageResult(coreErrorCodeValueOf, quotingMessageInfo.getMessageUid(), coreErrorCodeValueOf == IRongCoreEnum.CoreErrorCode.SUCCESS ? NativeClient.convertMessage(quotingMessageInfo.getMessage()) : null));
                        }
                    }
                    try {
                        iRefreshReferenceMessageCallback.onLocalMessageBlock(arrayList);
                    } catch (RemoteException e) {
                        throw new RuntimeException(e);
                    }
                }
            }

            @Override // io.rong.imlib.NativeObject.QuotingMessageCallback
            public void onRemoteMessage(NativeObject.QuotingMessageInfo[] info) {
                if (iRefreshReferenceMessageCallback != null) {
                    ArrayList arrayList = new ArrayList();
                    if (info != null && info.length > 0) {
                        for (NativeObject.QuotingMessageInfo quotingMessageInfo : info) {
                            arrayList.add(new MessageResult(IRongCoreEnum.CoreErrorCode.valueOf(quotingMessageInfo.getCode()), quotingMessageInfo.getMessageUid(), NativeClient.convertMessage(quotingMessageInfo.getMessage())));
                        }
                    }
                    try {
                        iRefreshReferenceMessageCallback.onRemoteMessageBlock(arrayList);
                    } catch (RemoteException e) {
                        throw new RuntimeException(e);
                    }
                }
            }
        });
    }

    public void saveEditedMessageDraft(final EditedMessageDraft draft, final ConversationIdentifier identifier, final IOperationCallback callback) {
        if (!this.nativeObj.isSoLoadFinished()) {
            RLog.e(TAG, "Not call init, or so file load failed.");
            handleOperationCallback(IRongCoreEnum.CoreErrorCode.BIZ_ERROR_CLIENT_NOT_INIT.getValue(), callback);
        } else {
            WorkThreadPool.executeTask(new IAction() { // from class: io.rong.imlib.NativeClient$$ExternalSyntheticLambda10
                @Override // io.rong.imlib.thread.IAction
                public final void action() {
                    this.f$0.m354lambda$saveEditedMessageDraft$73$iorongimlibNativeClient(identifier, draft, callback);
                }
            });
        }
    }

    /* renamed from: lambda$saveEditedMessageDraft$73$io-rong-imlib-NativeClient, reason: not valid java name */
    /* synthetic */ void m354lambda$saveEditedMessageDraft$73$iorongimlibNativeClient(ConversationIdentifier conversationIdentifier, EditedMessageDraft editedMessageDraft, IOperationCallback iOperationCallback) {
        handleOperationCallback(this.nativeObj.SaveEditedMessageDraft(getConversationIdentifier(conversationIdentifier), editedMessageDraft.getMessageUId(), editedMessageDraft.getContent() == null ? "" : editedMessageDraft.getContent()), iOperationCallback);
    }

    public void getEditedMessageDraft(final ConversationIdentifier identifier, final io.rong.imlib.IResultCallback callback) {
        if (!this.nativeObj.isSoLoadFinished()) {
            RLog.e(TAG, "Not call init, or so file load failed.");
            handleResultCallbackFailure(IRongCoreEnum.CoreErrorCode.BIZ_ERROR_CLIENT_NOT_INIT.getValue(), callback);
        } else {
            WorkThreadPool.executeTask(new IAction() { // from class: io.rong.imlib.NativeClient$$ExternalSyntheticLambda15
                @Override // io.rong.imlib.thread.IAction
                public final void action() {
                    this.f$0.m316lambda$getEditedMessageDraft$74$iorongimlibNativeClient(identifier, callback);
                }
            });
        }
    }

    /* renamed from: lambda$getEditedMessageDraft$74$io-rong-imlib-NativeClient, reason: not valid java name */
    /* synthetic */ void m316lambda$getEditedMessageDraft$74$iorongimlibNativeClient(ConversationIdentifier conversationIdentifier, io.rong.imlib.IResultCallback iResultCallback) {
        HashMap<String, String> mapConvertProfileMap = convertProfileMap(this.nativeObj.GetConversationMetadata(getConversationIdentifier(conversationIdentifier)));
        EditedMessageDraft editedMessageDraft = new EditedMessageDraft();
        if (mapConvertProfileMap.containsKey(EDITED_MESSAGE_DRAFT_KEY)) {
            try {
                JSONObject jSONObject = new JSONObject(mapConvertProfileMap.get(EDITED_MESSAGE_DRAFT_KEY));
                editedMessageDraft.setContent(jSONObject.getString("content"));
                editedMessageDraft.setMessageUId(jSONObject.getString(EDITED_MESSAGE_DRAFT_MSG_UID_KEY));
            } catch (JSONException unused) {
                RLog.e(TAG, "getEditedMessageDraft JSONException!");
            }
        }
        handleResultCallbackComplete(editedMessageDraft, iResultCallback);
    }

    public void clearEditedMessageDraft(final ConversationIdentifier identifier, final IOperationCallback callback) {
        if (!this.nativeObj.isSoLoadFinished()) {
            RLog.e(TAG, "Not call init, or so file load failed.");
            handleOperationCallback(IRongCoreEnum.CoreErrorCode.BIZ_ERROR_CLIENT_NOT_INIT.getValue(), callback);
        } else {
            WorkThreadPool.executeTask(new IAction() { // from class: io.rong.imlib.NativeClient$$ExternalSyntheticLambda57
                @Override // io.rong.imlib.thread.IAction
                public final void action() {
                    this.f$0.m308lambda$clearEditedMessageDraft$75$iorongimlibNativeClient(identifier, callback);
                }
            });
        }
    }

    /* renamed from: lambda$clearEditedMessageDraft$75$io-rong-imlib-NativeClient, reason: not valid java name */
    /* synthetic */ void m308lambda$clearEditedMessageDraft$75$iorongimlibNativeClient(ConversationIdentifier conversationIdentifier, IOperationCallback iOperationCallback) {
        String[] strArr = {EDITED_MESSAGE_DRAFT_KEY};
        handleOperationCallback(this.nativeObj.RemoveConversationMetadata(getConversationIdentifier(conversationIdentifier), strArr), iOperationCallback);
    }

    /* JADX INFO: Access modifiers changed from: private */
    public void handleMessageModified(NativeObject.Message[] messages, boolean hasMsg) {
        if (this.mMessageModifiedListener != null) {
            ArrayList arrayList = new ArrayList();
            if (messages != null) {
                for (NativeObject.Message message : messages) {
                    arrayList.add(convertMessage(message));
                }
            }
            try {
                this.mMessageModifiedListener.onMessageModified(arrayList);
                if (hasMsg || this.modifiedMessageSyncCompleted) {
                    return;
                }
                this.modifiedMessageSyncCompleted = true;
                try {
                    this.mMessageModifiedListener.onModifiedMessageSyncCompleted();
                    return;
                } catch (RemoteException e) {
                    throw new RuntimeException(e);
                }
            } catch (RemoteException e2) {
                throw new RuntimeException(e2);
            }
        }
        if (hasMsg || this.modifiedMessageSyncCompleted) {
            return;
        }
        this.modifiedMessageSyncCompleted = true;
    }

    /* JADX INFO: Access modifiers changed from: private */
    public void handleMessageModifiedWithRecallCmdMessage(NativeObject.Message[] messages) throws JSONException, IllegalAccessException, NoSuchFieldException, InstantiationException, IllegalArgumentException, InvocationTargetException {
        OnReceiveMessageListener onReceiveMessageListener = this.mMessageListener;
        if (onReceiveMessageListener == null) {
            return;
        }
        int length = messages.length;
        for (int i = 0; i < length; i++) {
            NativeObject.Message message = messages[i];
            handleReceivedMessage(message, (length - i) - 1, message.isOffLine(), false, length, onReceiveMessageListener);
        }
    }

    private NativeObject.MessageIdentifier getMessageIdentifier(ConversationIdentifier identifier, String messageUId) {
        NativeObject.MessageIdentifier messageIdentifier = new NativeObject.MessageIdentifier();
        NativeObject.ConversationIdentifier conversationIdentifier = new NativeObject.ConversationIdentifier();
        conversationIdentifier.setType(identifier.getTypeValue());
        conversationIdentifier.setTargetId(identifier.getTargetId());
        conversationIdentifier.setChannelId(identifier.getChannelId());
        messageIdentifier.setConIdentifier(conversationIdentifier);
        messageIdentifier.setUid(messageUId);
        return messageIdentifier;
    }

    private ReadReceiptInfoV5 getReadReceiptInfoV5(NativeObject.ReadReceiptInfo info) {
        ReadReceiptInfoV5 readReceiptInfoV5 = new ReadReceiptInfoV5();
        readReceiptInfoV5.setIdentifier(ConversationIdentifier.obtain(Conversation.ConversationType.setValue(info.getConIdentifier().getType()), info.getConIdentifier().getTargetId(), info.getConIdentifier().getChannelId()));
        readReceiptInfoV5.setMessageUId(info.getMsgUid());
        readReceiptInfoV5.setUnreadCount(info.getUnreadCount());
        readReceiptInfoV5.setReadCount(info.getReadCount());
        readReceiptInfoV5.setTotalCount(info.getTotalCount());
        return readReceiptInfoV5;
    }

    /* JADX INFO: Access modifiers changed from: private */
    public List<ReadReceiptUser> getReadReceiptUsers(NativeObject.ReadReceiptUser[] users) {
        ArrayList arrayList = new ArrayList();
        if (users == null) {
            return arrayList;
        }
        for (NativeObject.ReadReceiptUser readReceiptUser : users) {
            ReadReceiptUser readReceiptUser2 = new ReadReceiptUser();
            readReceiptUser2.setUserId(readReceiptUser.getUserId());
            readReceiptUser2.setTimestamp(readReceiptUser.getReceiptTime());
            readReceiptUser2.setMentioned(readReceiptUser.isMentioned());
            arrayList.add(readReceiptUser2);
        }
        return arrayList;
    }

    /* JADX INFO: Access modifiers changed from: private */
    public NativeObject.ConversationQueryParam getSingleConversationQueryParam(int conversationType, String targetId, String channelId) {
        NativeObject.ConversationQueryParam conversationQueryParam = new NativeObject.ConversationQueryParam();
        conversationQueryParam.setConversationType(conversationType);
        conversationQueryParam.setTargetId(targetId);
        conversationQueryParam.setChannelId(LibParamsVerify.defaultChannelID(conversationType, channelId));
        conversationQueryParam.setChannelIdValid(!r2.isEmpty());
        return conversationQueryParam;
    }

    /* JADX INFO: Access modifiers changed from: private */
    public NativeObject.ConversationQueryParam[] getSingleConversationQueryParams(int conversationType, String targetId, String channelId) {
        return new NativeObject.ConversationQueryParam[]{getSingleConversationQueryParam(conversationType, targetId, channelId)};
    }

    /* JADX INFO: Access modifiers changed from: private */
    public NativeObject.ConversationIdentifier[] getConversationIdentifiers(List<ConversationIdentifier> identifiers) {
        NativeObject.ConversationIdentifier[] conversationIdentifierArr = new NativeObject.ConversationIdentifier[identifiers.size()];
        for (int i = 0; i < identifiers.size(); i++) {
            conversationIdentifierArr[i] = getConversationIdentifier(identifiers.get(i));
        }
        return conversationIdentifierArr;
    }

    private NativeObject.ConversationIdentifier getConversationIdentifier(ConversationIdentifier identifier) {
        NativeObject.ConversationIdentifier conversationIdentifier = new NativeObject.ConversationIdentifier();
        conversationIdentifier.setType(identifier.getTypeValue());
        conversationIdentifier.setTargetId(identifier.getTargetId());
        conversationIdentifier.setChannelId(LibParamsVerify.defaultChannelID(identifier.getTypeValue(), identifier.getChannelId()));
        return conversationIdentifier;
    }
}
