package io.rong.imlib;

import android.app.Activity;
import android.app.Application;
import android.content.Context;
import android.content.IntentFilter;
import android.content.SharedPreferences;
import android.content.pm.PackageManager;
import android.net.Uri;
import android.os.Build;
import android.os.Bundle;
import android.os.Parcel;
import android.os.RemoteException;
import android.text.TextUtils;
import android.util.Log;
import androidx.media3.exoplayer.offline.DownloadService;
import com.alibaba.sdk.android.oss.signer.SignParameters;
import com.alipay.alipaysecuritysdk.common.config.Constant;
import com.alipay.sdk.m.u0.b;
import com.alipay.sdk.m.y.o;
import com.google.android.gms.common.Scopes;
import com.google.gson.JsonObject;
import com.nirvana.tools.logger.cache.db.DBHelpTool;
import io.rong.common.CollectionUtils;
import io.rong.common.ExpansionUtils;
import io.rong.common.FileUtils;
import io.rong.common.LibStorageUtils;
import io.rong.common.SystemUtils;
import io.rong.common.fwlog.FwLog;
import io.rong.common.fwlog.FwLogUtil;
import io.rong.common.fwlog.IFwLogWriter;
import io.rong.common.rlog.RLog;
import io.rong.common.rlog.RLogReporter;
import io.rong.common.utils.function.Action0;
import io.rong.common.utils.function.Action1;
import io.rong.common.utils.function.NullObjectAction;
import io.rong.imlib.ChannelClientImpl;
import io.rong.imlib.ConversationStatusListener;
import io.rong.imlib.DataBuriedHelper;
import io.rong.imlib.GroupCallListener;
import io.rong.imlib.IBooleanCallback;
import io.rong.imlib.IConnectStringCallback;
import io.rong.imlib.IConnectionStatusListener;
import io.rong.imlib.IConversationListener;
import io.rong.imlib.IDownloadMediaFileCallback;
import io.rong.imlib.IDownloadMediaMessageCallback;
import io.rong.imlib.IFriendEventListener;
import io.rong.imlib.IGroupEventListener;
import io.rong.imlib.IIntegerCallback;
import io.rong.imlib.ILongCallback;
import io.rong.imlib.IMessageDeliverListener;
import io.rong.imlib.IMessageExpansionListener;
import io.rong.imlib.IMessageModifiedListener;
import io.rong.imlib.IMessageReadReceiptV5Listener;
import io.rong.imlib.IModifyMessageCallback;
import io.rong.imlib.IOnDatabaseStatusListener;
import io.rong.imlib.IOnSubscribeEventListener;
import io.rong.imlib.IOperationCallback;
import io.rong.imlib.IRefreshReferenceMessageCallback;
import io.rong.imlib.IResultCallback;
import io.rong.imlib.IRobotEventListener;
import io.rong.imlib.IRongCoreCallback;
import io.rong.imlib.IRongCoreEnum;
import io.rong.imlib.IRongCoreListener;
import io.rong.imlib.ISendMediaMessageCallback;
import io.rong.imlib.ISendMessageCallback;
import io.rong.imlib.ISpeechToTextListener;
import io.rong.imlib.IStreamMessageRequestEventListener;
import io.rong.imlib.IStringCallback;
import io.rong.imlib.ITranslateListener;
import io.rong.imlib.IUploadCallback;
import io.rong.imlib.IUserSettingsListener;
import io.rong.imlib.OnReceiveMessageListener;
import io.rong.imlib.ReadReceiptV2Manager;
import io.rong.imlib.RongCommonDefine;
import io.rong.imlib.RongCoreClientImpl;
import io.rong.imlib.UserProfileSettingListener;
import io.rong.imlib.cloudcontroller.CloudController;
import io.rong.imlib.cloudcontroller.CloudInfoMessage;
import io.rong.imlib.common.DeviceUtils;
import io.rong.imlib.common.ExecutorFactory;
import io.rong.imlib.common.NetUtils;
import io.rong.imlib.common.RongLibConst;
import io.rong.imlib.common.SharedPreferencesUtils;
import io.rong.imlib.common.SingleThreadWorkExecutor;
import io.rong.imlib.config.RongCoreConfig;
import io.rong.imlib.databuried.TrackPoint;
import io.rong.imlib.destruct.DestructionTaskManager;
import io.rong.imlib.destruct.MessageBufferPool;
import io.rong.imlib.filetransfer.upload.MediaUploadAuthorInfo;
import io.rong.imlib.ipc.IpcCallbackProxy;
import io.rong.imlib.listener.FriendEventListener;
import io.rong.imlib.listener.GroupEventExListener;
import io.rong.imlib.listener.GroupEventListener;
import io.rong.imlib.listener.OnReceiveMessageWrapperListener;
import io.rong.imlib.listener.OnSubscribeEventListener;
import io.rong.imlib.model.AppSettings;
import io.rong.imlib.model.BlockedMessageInfo;
import io.rong.imlib.model.ConnectOption;
import io.rong.imlib.model.Conversation;
import io.rong.imlib.model.ConversationIdentifier;
import io.rong.imlib.model.ConversationStatus;
import io.rong.imlib.model.ConversationTagInfo;
import io.rong.imlib.model.ConversationTopOption;
import io.rong.imlib.model.ConversationsContainingRobotsOption;
import io.rong.imlib.model.CustomMessageInfo;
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
import io.rong.imlib.model.GroupInfoKeys;
import io.rong.imlib.model.GroupMemberInfo;
import io.rong.imlib.model.GroupMemberRole;
import io.rong.imlib.model.GroupMessageDeliverInfo;
import io.rong.imlib.model.GroupMessageDeliverUser;
import io.rong.imlib.model.GroupMessageReader;
import io.rong.imlib.model.GroupOperation;
import io.rong.imlib.model.GroupOperationType;
import io.rong.imlib.model.HistoryMessageOption;
import io.rong.imlib.model.InitOption;
import io.rong.imlib.model.Message;
import io.rong.imlib.model.MessageContent;
import io.rong.imlib.model.MessageIdentifier;
import io.rong.imlib.model.MessageReadReceiptVersion;
import io.rong.imlib.model.MessageResult;
import io.rong.imlib.model.PagingQueryOption;
import io.rong.imlib.model.PrivateMessageDeliverInfo;
import io.rong.imlib.model.QueryFriendsDirectionType;
import io.rong.imlib.model.QuitGroupConfig;
import io.rong.imlib.model.RCIMProxy;
import io.rong.imlib.model.ReadReceiptInfo;
import io.rong.imlib.model.ReadReceiptInfoV4;
import io.rong.imlib.model.ReadReceiptInfoV5;
import io.rong.imlib.model.ReadReceiptResponseV5;
import io.rong.imlib.model.ReadReceiptUsersOption;
import io.rong.imlib.model.ReadReceiptUsersResult;
import io.rong.imlib.model.RecallMessageOption;
import io.rong.imlib.model.ReceivedProfile;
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
import io.rong.imlib.model.TranslateItem;
import io.rong.imlib.model.TranslateMessagesParams;
import io.rong.imlib.model.TranslateTextsParams;
import io.rong.imlib.model.TranslationInfo;
import io.rong.imlib.model.UserProfile;
import io.rong.imlib.model.UserProfileVisibility;
import io.rong.imlib.navigation.SlowTaskConfig;
import io.rong.imlib.params.ConversationBatchDeletionParams;
import io.rong.imlib.params.GetUnreadMentionMeConversationListParams;
import io.rong.imlib.params.ModifyMessageParams;
import io.rong.imlib.params.RefreshReferenceMessageParams;
import io.rong.imlib.params.SearchMessageParams;
import io.rong.imlib.params.StreamMessageRequestParams;
import io.rong.imlib.proxy.IMProxyManager;
import io.rong.imlib.statistics.CrashDetails;
import io.rong.imlib.statistics.Statistics;
import io.rong.imlib.stats.QAStatisticsHelper;
import io.rong.imlib.stats.StatsDataManager;
import io.rong.imlib.thread.IAction;
import io.rong.imlib.thread.LogThreadPool;
import io.rong.imlib.typingmessage.TypingMessageManager;
import io.rong.imlib.typingmessage.TypingStatus;
import io.rong.imlib.typingmessage.TypingStatusMessage;
import io.rong.message.BlockMessage;
import io.rong.message.CombineV2Message;
import io.rong.message.CommandMessage;
import io.rong.message.CommandNotificationMessage;
import io.rong.message.ContactNotificationMessage;
import io.rong.message.DeliverMessage;
import io.rong.message.DestructionCmdMessage;
import io.rong.message.FileMessage;
import io.rong.message.GIFMessage;
import io.rong.message.GroupDeliverReportMessage;
import io.rong.message.GroupNotificationMessage;
import io.rong.message.GroupReadReceiptV2Message;
import io.rong.message.HQVoiceMessage;
import io.rong.message.HandshakeMessage;
import io.rong.message.HistoryDividerMessage;
import io.rong.message.ImageMessage;
import io.rong.message.InformationNotificationMessage;
import io.rong.message.LogCmdMessage;
import io.rong.message.MediaMessageContent;
import io.rong.message.MessageExpansionMessage;
import io.rong.message.ProfileNotificationMessage;
import io.rong.message.QueryContentMessage;
import io.rong.message.QueryUidMessage;
import io.rong.message.ReadReceiptMessage;
import io.rong.message.ReadReceiptRequestMessage;
import io.rong.message.ReadReceiptResponseMessage;
import io.rong.message.ReadReceiptV4Message;
import io.rong.message.RecallCommandMessage;
import io.rong.message.RecallNotificationMessage;
import io.rong.message.ReferenceMessage;
import io.rong.message.RichContentMessage;
import io.rong.message.StreamMessage;
import io.rong.message.SuspendMessage;
import io.rong.message.SyncReadStatusMessage;
import io.rong.message.TextMessage;
import io.rong.message.VoiceMessage;
import io.rong.message.custommessage.CustomMessageType;
import io.rong.message.custommessage.ICustomMessageContent;
import io.rong.push.PushManager;
import io.rong.push.RongPushClient;
import io.rong.push.common.PushCacheHelper;
import io.rong.push.common.PushConst;
import io.rong.rtlog.upload.InitLogManager;
import java.io.File;
import java.lang.Thread;
import java.lang.ref.WeakReference;
import java.lang.reflect.Field;
import java.util.ArrayList;
import java.util.Collection;
import java.util.HashMap;
import java.util.HashSet;
import java.util.Iterator;
import java.util.LinkedList;
import java.util.List;
import java.util.Map;
import java.util.Objects;
import java.util.Set;
import java.util.concurrent.CopyOnWriteArrayList;
import java.util.concurrent.CopyOnWriteArraySet;
import java.util.concurrent.CountDownLatch;
import java.util.concurrent.LinkedBlockingQueue;
import java.util.concurrent.ThreadPoolExecutor;
import java.util.concurrent.TimeUnit;
import java.util.concurrent.atomic.AtomicReference;

/* loaded from: classes2.dex */
public class RongCoreClientImpl extends RongCoreClient {
    private static final String A_CONNECT_R = "A-connect-R";
    private static final int CALLBACK_LIMIT = 5;
    private static final int GET_TAG_MAX = 100;
    private static final int GET_TAG_MIN = 20;
    private static final int MESSAGE_NUMBER_INSERT_MAX = 500;
    private static final int MESSAGE_NUMBER_OF_ONE_BATCH = 10;
    private static final int OBJECT_NAME_MAX_LENGTH = 128;
    private static final int OBJECT_NAME_SIZE_MAX_LENGTH = 300;
    private static final String TAG = "RongCoreClientImpl";
    private static final int TAG_MAX_NUMBER = 20;
    private static final long TIME_OUT_INVOKE_IPC_METHOD = 1000;
    private static final int TOKEN_LENGTH_LIMIT = 256;
    private static final int USER_ID_MAX_LENGTH = 64;
    private static volatile boolean isInForeground;
    private static volatile boolean needCallBackDBOpen;
    private static IRongCoreListener.OnRecallMessageListener sOnRecallMessageListener;
    private static boolean userPolicy;
    Application.ActivityLifecycleCallbacks activityLifecycleCallbacks;
    private String appVer;
    private ReadReceiptV2Manager.GroupReadReceiptVersion cacheGrpRRVersion;
    private volatile boolean cancelSDKHeartBeatEnabled;
    private IRongCoreListener.ConversationListener conversationListener;
    private final Map<Object, List<IRongCoreCallback.IDownloadMediaMessageCallback>> downloadMap;
    private final IMLibExtensionModuleManager imLibExtensionModuleManager;
    private boolean isSingleProcess;
    private boolean kickReconnectDevice;
    private String mAppKey;
    private final Set<String> mCmdObjectNameList;
    private final ConnectChangeReceiver mConnectChangeReceiver;
    private ConnectRunnable mConnectRunnable;
    private IRongCoreListener.ConnectionStatusListener.ConnectionStatus mConnectionStatus;
    private Context mContext;
    private String mCurrentUserId;
    private CopyOnWriteArrayList<IRongCoreListener.DatabaseUpgradeStatusListener> mDBUpgradeStatusListeners;
    private int mDataBaseOperationTimeThreshold;
    private IOnDatabaseStatusListener mDataBaseStatusListener;
    private final Set<String> mDeleteObjectNameList;
    private IRongCoreListener.EncryptedSessionConnectionListener mEncSessionConListener;
    private FriendEventListener mFriendEventListener;
    private GroupCallListener.GroupCallSignalListener mGroupCallSignalListener;
    private GroupEventListener mGroupEventListener;
    private boolean mIsBackupCorruptedDb;
    private IRongCoreListener.MessageBlockListener mMessageBlockListener;
    private IRongCoreListener.OnReceiveDestructionMessageListener mOnReceiveDestructionMessageListener;
    private OnSubscribeEventListener mOnSubscribeEventListener;
    private final AtomicReference<ConnectOption> mOption;
    private IRongCoreListener.PushNotificationListener mPushNotificationListener;
    private IRongCoreListener.MessageReadReceiptV5Listener mReadReceiptV5Listener;
    private final HashMap<String, String> mRegCache;
    private final HashMap<String, CustomMessageInfo> mRegCustomCache;
    private final RongCoreConfig mRongCoreConfig;
    private IRongCoreListener.SpeechToTextListener mSpeechToTextListener;
    private StatusListener mStatusListener;
    private IRongCoreListener.SyncConversationReadStatusListener mSyncConversationReadStatusListener;
    private IRongCoreListener.TagListener mTagListener;
    private IRongCoreListener.MessageDeliverListener messageDeliverListener;
    private IRongCoreListener.MessageExpansionListener messageExpansionListener;
    private int pingTimeout;
    private IRongCoreEnum.ProcessModeEnum processMode;
    private final ThreadPoolExecutor protocolReceivedExecutor;
    private ServiceProvider provider;
    private volatile int rLogLevel;
    private IRongCoreListener.RCLogInfoListener rcLogInfoListener;
    private IRongCoreListener.ConversationTagListener sConversationTagListener;
    private IRongCoreListener.ReadReceiptListener sReadReceiptListener;
    private IRongCoreListener.ReadReceiptV4Listener sReadReceiptV4Listener;
    private ArrayList<String> sdkTypeWhiteArray;
    private String soDir;
    private WeakReference<Activity> topForegroundActivity;
    private final JsonObject versionJson;
    private static final List<IRongCoreListener.OnReceiveMessageListener> receiveMessageListeners = new CopyOnWriteArrayList();
    private static final OnReceiveMessageWrapperListener sReceiveMessageListener = new OnReceiveMessageWrapperListener() { // from class: io.rong.imlib.RongCoreClientImpl.1
        @Override // io.rong.imlib.listener.OnReceiveMessageWrapperListener
        public void onReceivedMessage(Message message, ReceivedProfile profile) {
            for (IRongCoreListener.OnReceiveMessageListener onReceiveMessageListener : RongCoreClientImpl.receiveMessageListeners) {
                try {
                    if (onReceiveMessageListener instanceof OnReceiveMessageWrapperListener) {
                        ((OnReceiveMessageWrapperListener) onReceiveMessageListener).onReceivedMessage(message, profile);
                    } else if (onReceiveMessageListener instanceof IRongCoreListener.OnReceiveMessageWrapperListener) {
                        ((IRongCoreListener.OnReceiveMessageWrapperListener) onReceiveMessageListener).onReceived(message, profile.getLeft(), profile.hasPackage(), profile.isOffline());
                    } else {
                        onReceiveMessageListener.onReceived(message, profile.getLeft());
                    }
                } catch (Exception e) {
                    RLog.e(RongCoreClientImpl.TAG, "dispatch onReceivedMessage error, e:" + e);
                }
            }
        }

        @Override // io.rong.imlib.IRongCoreListener.OnReceiveMessageWrapperListener
        public void onOfflineMessageSyncCompleted() {
            for (IRongCoreListener.OnReceiveMessageListener onReceiveMessageListener : RongCoreClientImpl.receiveMessageListeners) {
                try {
                    if (onReceiveMessageListener instanceof OnReceiveMessageWrapperListener) {
                        ((OnReceiveMessageWrapperListener) onReceiveMessageListener).onOfflineMessageSyncCompleted();
                    } else if (onReceiveMessageListener instanceof IRongCoreListener.OnReceiveMessageWrapperListener) {
                        ((IRongCoreListener.OnReceiveMessageWrapperListener) onReceiveMessageListener).onOfflineMessageSyncCompleted();
                    }
                } catch (Exception e) {
                    RLog.e(RongCoreClientImpl.TAG, "dispatch onOfflineMessageSyncCompleted error, e:" + e);
                }
            }
        }
    };
    private static final List<IRongCoreListener.ConnectionStatusListener> connectionListeners = new CopyOnWriteArrayList();
    private static final IRongCoreListener.ConnectionStatusListener sConnectionListener = new IRongCoreListener.ConnectionStatusListener() { // from class: io.rong.imlib.RongCoreClientImpl.2
        @Override // io.rong.imlib.IRongCoreListener.ConnectionStatusListener
        public void onChanged(IRongCoreListener.ConnectionStatusListener.ConnectionStatus status) {
            if (!RongCoreClientImpl.connectionListeners.isEmpty()) {
                for (IRongCoreListener.ConnectionStatusListener connectionStatusListener : RongCoreClientImpl.connectionListeners) {
                    if (connectionStatusListener != null) {
                        try {
                            connectionStatusListener.onChanged(status);
                        } catch (Exception e) {
                            RLog.e(RongCoreClientImpl.TAG, "dispatch ConnectionListener onChanged error, e:" + e);
                        }
                    }
                }
                return;
            }
            RLog.i(RongCoreClientImpl.TAG, "connectionListeners size is empty!");
        }
    };
    private static final Map<String, Map<String, Integer>> invalidTokenInfo = new HashMap(1);
    private static String mManualNaviServer = null;
    private static String mManualFileServer = null;
    private static String mManualStatisticServer = null;
    private static final List<IRongCoreListener.StreamMessageRequestEventListener> streamMessageListeners = new CopyOnWriteArrayList();
    private static final List<IRongCoreListener.MessageModifiedListener> messageModifiedListeners = new CopyOnWriteArrayList();
    private static final List<IRongCoreListener.MessageReadReceiptV5Listener> mesasgeReadReceiptV5Listeners = new CopyOnWriteArrayList();
    private static final List<IRongCoreListener.TranslationListener> translationListeners = new CopyOnWriteArrayList();
    private static final List<IRongCoreListener.SpeechToTextListener> speechToTextListeners = new CopyOnWriteArrayList();
    private static final List<IRongCoreListener.ConversationStatusListener> conversationStatusListeners = new CopyOnWriteArrayList();
    private static final List<IRongCoreListener.UserSettingsListener> userSettingsListeners = new CopyOnWriteArrayList();
    private static final List<IRongCoreListener.RobotEventListener> robotEventListeners = new CopyOnWriteArrayList();
    private static InitOption mInitOption = new InitOption.Builder().build();
    private static volatile boolean isHandlingException = false;

    public static boolean isPrivateSDK() {
        return false;
    }

    @Override // io.rong.imlib.RongCoreClient
    public void setUploadCallback(RLogReporter.UploadCallback pCallback) {
    }

    @Deprecated
    void uploadRLog() {
    }

    private RongCoreClientImpl() {
        this.mRongCoreConfig = new RongCoreConfig();
        this.cacheGrpRRVersion = ReadReceiptV2Manager.GroupReadReceiptVersion.GROUP_READ_RECEIPT_V1;
        this.processMode = IRongCoreEnum.ProcessModeEnum.AUTO;
        this.cancelSDKHeartBeatEnabled = false;
        this.provider = new SingleProcessServiceProvider();
        this.mOption = new AtomicReference<>();
        this.mIsBackupCorruptedDb = false;
        this.mConnectionStatus = IRongCoreListener.ConnectionStatusListener.ConnectionStatus.UNCONNECTED;
        this.kickReconnectDevice = false;
        this.downloadMap = new HashMap();
        this.versionJson = new JsonObject();
        this.rLogLevel = 0;
        this.mDataBaseStatusListener = null;
        this.mDataBaseOperationTimeThreshold = -1;
        this.mDBUpgradeStatusListeners = new CopyOnWriteArrayList<>();
        this.sdkTypeWhiteArray = new ArrayList<>();
        this.activityLifecycleCallbacks = new Application.ActivityLifecycleCallbacks() { // from class: io.rong.imlib.RongCoreClientImpl.3
            @Override // android.app.Application.ActivityLifecycleCallbacks
            public void onActivityCreated(Activity activity, Bundle savedInstanceState) {
            }

            @Override // android.app.Application.ActivityLifecycleCallbacks
            public void onActivityDestroyed(Activity activity) {
            }

            @Override // android.app.Application.ActivityLifecycleCallbacks
            public void onActivityPaused(Activity activity) {
            }

            @Override // android.app.Application.ActivityLifecycleCallbacks
            public void onActivitySaveInstanceState(Activity activity, Bundle outState) {
            }

            @Override // android.app.Application.ActivityLifecycleCallbacks
            public void onActivityStarted(Activity activity) {
            }

            @Override // android.app.Application.ActivityLifecycleCallbacks
            public void onActivityResumed(Activity activity) {
                if (RongCoreClientImpl.this.topForegroundActivity == null) {
                    RLog.i(RongCoreClientImpl.TAG, "in Foreground");
                    RongCoreClientImpl.this.onAppBackgroundChanged(true);
                }
                RongCoreClientImpl.this.topForegroundActivity = new WeakReference(activity);
            }

            @Override // android.app.Application.ActivityLifecycleCallbacks
            public void onActivityStopped(Activity activity) {
                if (RongCoreClientImpl.this.topForegroundActivity == null || RongCoreClientImpl.this.topForegroundActivity.get() != activity) {
                    return;
                }
                RLog.i(RongCoreClientImpl.TAG, "in Background");
                RongCoreClientImpl.this.onAppBackgroundChanged(false);
                RongCoreClientImpl.this.topForegroundActivity.clear();
                RongCoreClientImpl.this.topForegroundActivity = null;
            }
        };
        RLog.i(TAG, "RongCoreClientImpl construction");
        this.protocolReceivedExecutor = new ThreadPoolExecutor(1, 1, 60L, TimeUnit.SECONDS, new LinkedBlockingQueue(), ExecutorFactory.threadFactory("IPC_MAIN_RECEIVED_WORK"));
        this.mRegCache = new HashMap<>();
        this.mRegCustomCache = new HashMap<>();
        this.mStatusListener = new StatusListener();
        this.mConnectChangeReceiver = new ConnectChangeReceiver();
        this.mCmdObjectNameList = new CopyOnWriteArraySet();
        this.mDeleteObjectNameList = new HashSet();
        this.imLibExtensionModuleManager = IMLibExtensionModuleManager.getInstance();
    }

    static RongCoreClientImpl connect(final ConnectOption option, final IRongCoreCallback.ConnectCallback connectCallback) {
        Object[] objArr = new Object[1];
        IRongCoreEnum.ConnectionErrorCode cachedErrorCode = null;
        objArr[0] = option == null ? null : option.getToken();
        FwLog.write(4, 0, "A-connect-T", "token", objArr);
        if (option != null) {
            QAStatisticsHelper.INSTANCE.setCachedToken(option.getToken());
            QAStatisticsHelper.INSTANCE.setCachedUserId(option.getUserId());
        }
        if (!hasInitialized("")) {
            cachedErrorCode = IRongCoreEnum.ConnectionErrorCode.CLIENT_NOT_INIT;
            QAStatisticsHelper.INSTANCE.reportConnectFailed(cachedErrorCode.getValue(), "appKey", "");
        } else if (option == null) {
            cachedErrorCode = IRongCoreEnum.ConnectionErrorCode.RC_INVALID_PARAMETER_CONNECTION_OPTION_NULL;
        } else if (!isValidToken(option.getToken())) {
            cachedErrorCode = getCachedErrorCode(option.getToken());
            QAStatisticsHelper.INSTANCE.reportConnectFailed(IRongCoreEnum.ConnectionErrorCode.RC_CONN_TOKEN_INCORRECT.getValue(), "token", option.getToken());
        }
        if (cachedErrorCode != null && cachedErrorCode != IRongCoreEnum.ConnectionErrorCode.UNKNOWN) {
            FwLog.write(4, 0, A_CONNECT_R, "code", cachedErrorCode);
            if (connectCallback != null) {
                connectCallback.onError(cachedErrorCode);
            }
            return SingletonHolder.sInstance;
        }
        needCallBackDBOpen = true;
        SingletonHolder.sInstance.m421lambda$connectServer$0$iorongimlibRongCoreClientImpl(option, false, IRongCoreEnum.ConnectReason.APP_CONNECT.value, new IRongCoreCallback.ConnectCallback() { // from class: io.rong.imlib.RongCoreClientImpl.4
            @Override // io.rong.imlib.IRongCoreCallback.ConnectCallback
            public void onSuccess(String userId) {
                FwLog.write(4, 0, RongCoreClientImpl.A_CONNECT_R, "code|user_id", 0, userId);
                IRongCoreCallback.ConnectCallback connectCallback2 = connectCallback;
                if (connectCallback2 != null) {
                    connectCallback2.onSuccess(userId);
                }
            }

            @Override // io.rong.imlib.IRongCoreCallback.ConnectCallback
            public void onError(IRongCoreEnum.ConnectionErrorCode code) {
                FwLog.write(3, 0, RongCoreClientImpl.A_CONNECT_R, "code", Integer.valueOf(code.getValue()));
                QAStatisticsHelper.INSTANCE.reportConnectFailed(code.getValue(), "others", "");
                IRongCoreCallback.ConnectCallback connectCallback2 = connectCallback;
                if (connectCallback2 != null) {
                    connectCallback2.onError(code);
                }
            }

            @Override // io.rong.imlib.IRongCoreCallback.ConnectCallback
            public void onDatabaseOpened(IRongCoreEnum.DatabaseOpenStatus code) {
                FwLog.write(4, 0, "A-connect-S", "code", Integer.valueOf(code.getValue()));
                RLog.i(RongCoreClientImpl.TAG, "DatabaseOpenStatus = " + code.getValue());
                IRongCoreCallback.ConnectCallback connectCallback2 = connectCallback;
                if (connectCallback2 != null) {
                    connectCallback2.onDatabaseOpened(code);
                }
            }

            @Override // io.rong.imlib.IRongCoreCallback.ConnectCallback
            public void onDatabaseOpened(IRongCoreEnum.DatabaseOpenStatus code, boolean recreate) {
                FwLog.write(4, 0, "A-connect-S", "code|recreate", code.getValue(), recreate);
                RLog.i(RongCoreClientImpl.TAG, "DatabaseOpenStatus = " + code.getValue() + " recreate = " + recreate);
                IRongCoreCallback.ConnectCallback connectCallback2 = connectCallback;
                if (connectCallback2 != null) {
                    connectCallback2.onDatabaseOpened(code, recreate);
                }
            }
        });
        return SingletonHolder.sInstance;
    }

    public static boolean hasInitialized(String appKey) {
        if (!TextUtils.isEmpty(appKey)) {
            return appKey.equals(SingletonHolder.sInstance.mAppKey);
        }
        return !TextUtils.isEmpty(SingletonHolder.sInstance.mAppKey);
    }

    private static boolean isValidToken(String token) {
        Map<String, Integer> map;
        boolean z = !TextUtils.isEmpty(token) && token.length() <= 256;
        if (z) {
            Map<String, Map<String, Integer>> map2 = invalidTokenInfo;
            if (!map2.isEmpty() && (map = map2.get(SingletonHolder.sInstance.mAppKey)) != null && map.containsKey(token)) {
                return false;
            }
        }
        return z;
    }

    private static IRongCoreEnum.ConnectionErrorCode getCachedErrorCode(String token) {
        Map<String, Map<String, Integer>> map = invalidTokenInfo;
        Map<String, Integer> map2 = map.get(SingletonHolder.sInstance.mAppKey);
        if (map2 != null && map2.containsKey(token) && map2.get(token) != null) {
            Integer num = map2.get(token);
            connectionErrorCodeValueOf = num != null ? IRongCoreEnum.ConnectionErrorCode.valueOf(num.intValue()) : null;
            if (IRongCoreEnum.ConnectionErrorCode.UNKNOWN.equals(connectionErrorCodeValueOf)) {
                map.clear();
            }
        }
        return connectionErrorCodeValueOf;
    }

    static RongCoreClientImpl getInstanceForInterior() {
        return SingletonHolder.sInstance;
    }

    static boolean addConnectionStatusListenerForInterior(final IRongCoreListener.ConnectionStatusListener listener) {
        if (listener == null) {
            return false;
        }
        List<IRongCoreListener.ConnectionStatusListener> list = connectionListeners;
        if (list.contains(listener)) {
            return false;
        }
        return list.add(listener);
    }

    static boolean removeConnectionStatusListenerForInterior(final IRongCoreListener.ConnectionStatusListener listener) {
        return connectionListeners.remove(listener);
    }

    private void initDatabaseOperation() {
        if (this.provider.getService() == null) {
            RLog.e(TAG, "provider.getService() is null, initDatabaseOperation failed.");
            return;
        }
        int i = this.mDataBaseOperationTimeThreshold;
        if (i != -1) {
            setDatabaseOperationTimeThreshold(i);
        }
        if (this.mDataBaseStatusListener == null) {
            this.mDataBaseStatusListener = new IOnDatabaseStatusListener.Stub() { // from class: io.rong.imlib.RongCoreClientImpl.5
                @Override // io.rong.imlib.IOnDatabaseStatusListener
                public void databaseUpgradeWillStart() throws RemoteException {
                    for (int i2 = 0; i2 <= RongCoreClientImpl.this.mDBUpgradeStatusListeners.size() - 1; i2++) {
                        ((IRongCoreListener.DatabaseUpgradeStatusListener) RongCoreClientImpl.this.mDBUpgradeStatusListeners.get(i2)).databaseUpgradeWillStart();
                    }
                }

                @Override // io.rong.imlib.IOnDatabaseStatusListener
                public void databaseIsUpgrading(int progress) throws RemoteException {
                    for (int i2 = 0; i2 <= RongCoreClientImpl.this.mDBUpgradeStatusListeners.size() - 1; i2++) {
                        ((IRongCoreListener.DatabaseUpgradeStatusListener) RongCoreClientImpl.this.mDBUpgradeStatusListeners.get(i2)).databaseIsUpgrading(progress);
                    }
                }

                @Override // io.rong.imlib.IOnDatabaseStatusListener
                public void databaseUpgradeDidComplete(int code) throws RemoteException {
                    IRongCoreEnum.CoreErrorCode coreErrorCode;
                    if (code == 0) {
                        coreErrorCode = IRongCoreEnum.CoreErrorCode.SUCCESS;
                    } else {
                        coreErrorCode = IRongCoreEnum.CoreErrorCode.RC_DB_UPGRADE_FAILED;
                    }
                    for (int i2 = 0; i2 <= RongCoreClientImpl.this.mDBUpgradeStatusListeners.size() - 1; i2++) {
                        ((IRongCoreListener.DatabaseUpgradeStatusListener) RongCoreClientImpl.this.mDBUpgradeStatusListeners.get(i2)).databaseUpgradeDidComplete(coreErrorCode);
                    }
                }
            };
        }
        try {
            this.provider.getService().addDatabaseStatusListener(this.mDataBaseStatusListener);
        } catch (RemoteException e) {
            FwLogUtil.handleRemoteException(e, NativeClient.getApplicationContext());
        }
    }

    @Override // io.rong.imlib.RongCoreClient
    public void addDatabaseStatusListener(IRongCoreListener.DatabaseUpgradeStatusListener listener) {
        if (listener == null) {
            return;
        }
        this.mDBUpgradeStatusListeners.add(listener);
    }

    @Override // io.rong.imlib.RongCoreClient
    public void removeDatabaseStatusListener(IRongCoreListener.DatabaseUpgradeStatusListener listener) {
        this.mDBUpgradeStatusListeners.remove(listener);
    }

    protected void onAppNetworkChanged() {
        if (SingletonHolder.sInstance.mOption.get() == null) {
            RLog.w(TAG, "no connect option info.");
        } else {
            runOnWorkThreadForIpc(new IIpcAction() { // from class: io.rong.imlib.RongCoreClientImpl.6
                @Override // io.rong.imlib.IIpcAction
                public void onAction(IHandler iHandler) throws Exception {
                    iHandler.notifyAppNetworkChanged();
                }

                @Override // io.rong.imlib.IIpcAction
                public void onIpcError(IRongCoreEnum.CoreErrorCode errorCode) {
                    if (RongCoreClientImpl.isInForeground) {
                        RLog.e(RongCoreClientImpl.TAG, "rebind RongService: " + RongCoreClientImpl.this.mConnectionStatus);
                        RongCoreClientImpl.this.initBindService();
                    }
                }
            });
        }
    }

    static boolean addOnReceiveMessageListenerForInterior(OnReceiveMessageWrapperListener listener) {
        if (listener == null) {
            return false;
        }
        List<IRongCoreListener.OnReceiveMessageListener> list = receiveMessageListeners;
        if (list.contains(listener)) {
            return false;
        }
        return list.add(listener);
    }

    static boolean removeOnReceiveMessageListenerForInterior(OnReceiveMessageWrapperListener listener) {
        return receiveMessageListeners.remove(listener);
    }

    protected void registerMessageTypeForInterior(final List<Class<? extends MessageContent>> messageContentClassList) {
        if (!isMessageContentClassListValid(messageContentClassList)) {
            FwLog.write(3, 0, FwLog.LogTag.L_REGTYPE_E.getTag(), "messageContentClassList", "messageContentClassList is empty");
        } else {
            runOnWorkThreadOnly(new Runnable() { // from class: io.rong.imlib.RongCoreClientImpl.7
                @Override // java.lang.Runnable
                public void run() {
                    final ArrayList arrayList = new ArrayList();
                    for (Class cls : new ArrayList(messageContentClassList)) {
                        if (cls != null) {
                            String canonicalName = cls.getCanonicalName();
                            if (!SingletonHolder.sInstance.mRegCache.containsKey(canonicalName)) {
                                try {
                                    MessageTag messageTag = (MessageTag) cls.getAnnotation(MessageTag.class);
                                    if (messageTag != null && !TextUtils.isEmpty(messageTag.value())) {
                                        RongCoreClientImpl.this.mRegCache.put(canonicalName, messageTag.value());
                                        arrayList.add(canonicalName);
                                    }
                                } catch (Exception e) {
                                    RLog.e(RongCoreClientImpl.TAG, "registerMessageType error:" + e);
                                }
                            }
                        }
                    }
                    RongCoreClientImpl.this.runOnCurrentThreadForIpc(new IIpcAction() { // from class: io.rong.imlib.RongCoreClientImpl.7.1
                        @Override // io.rong.imlib.IIpcAction
                        public void onAction(IHandler iHandler) throws Exception {
                            iHandler.registerMessageTypes(arrayList);
                        }

                        @Override // io.rong.imlib.IIpcAction
                        public void onIpcError(IRongCoreEnum.CoreErrorCode errorCode) {
                            RLog.e(RongCoreClientImpl.TAG, "registerMessageType error:" + errorCode);
                        }
                    });
                }
            });
        }
    }

    private static boolean isMessageContentClassListValid(List<Class<? extends MessageContent>> messageContentClassList) {
        return (messageContentClassList == null || messageContentClassList.isEmpty()) ? false : true;
    }

    private void registerCustomMessageTypeForInterior(String objName, int flag, CustomMessageType type) {
        ArrayList arrayList = new ArrayList();
        arrayList.add(new CustomMessageInfo(objName, flag, type));
        registerCustomMessageInfoListForInterior(arrayList);
    }

    private void registerCustomMessageInfoListForInterior(List<CustomMessageInfo> customMessageInfoList) {
        FwLog.write(3, 0, FwLog.LogTag.A_REGISTER_CUSTOM_MSG_T.getTag(), "registerList", customMessageInfoList);
        if (customMessageInfoList == null || customMessageInfoList.isEmpty()) {
            FwLog.write(3, 0, FwLog.LogTag.A_REGISTER_CUSTOM_MSG_R.getTag(), o.c, "registerList is empty");
            return;
        }
        final ArrayList arrayList = new ArrayList();
        for (CustomMessageInfo customMessageInfo : customMessageInfoList) {
            if (customMessageInfo != null) {
                if (TextUtils.isEmpty(customMessageInfo.value()) || customMessageInfo.getCustomMessageType() == null || customMessageInfo.getCustomMessageType() == CustomMessageType.NONE) {
                    FwLog.write(3, 0, FwLog.LogTag.A_REGISTER_CUSTOM_MSG_R.getTag(), o.c, "register by invalid parameter");
                } else if (this.mRegCache.containsValue(customMessageInfo.value())) {
                    FwLog.write(3, 0, FwLog.LogTag.A_REGISTER_CUSTOM_MSG_R.getTag(), o.c, "objName " + customMessageInfo.value() + " is registered by internal message type.");
                } else {
                    SingletonHolder.sInstance.mRegCustomCache.put(customMessageInfo.value(), customMessageInfo);
                    arrayList.add(customMessageInfo);
                }
            }
        }
        if (arrayList.isEmpty()) {
            FwLog.write(3, 0, FwLog.LogTag.A_REGISTER_CUSTOM_MSG_R.getTag(), o.c, "registerList is empty");
        } else {
            runOnWorkThreadOnly(new Runnable() { // from class: io.rong.imlib.RongCoreClientImpl.8
                @Override // java.lang.Runnable
                public void run() {
                    RongCoreClientImpl.this.runOnCurrentThreadForIpc(new IIpcAction() { // from class: io.rong.imlib.RongCoreClientImpl.8.1
                        @Override // io.rong.imlib.IIpcAction
                        public void onAction(IHandler iHandler) throws Exception {
                            iHandler.registerMessageTypeByCustomMessageInfos(arrayList);
                            FwLog.write(3, 0, FwLog.LogTag.A_REGISTER_CUSTOM_MSG_R.getTag(), o.c, "register success");
                        }

                        @Override // io.rong.imlib.IIpcAction
                        public void onIpcError(IRongCoreEnum.CoreErrorCode errorCode) {
                            FwLog.write(3, 0, FwLog.LogTag.A_REGISTER_CUSTOM_MSG_R.getTag(), o.c, "errorCode " + errorCode.code);
                        }
                    });
                }
            });
        }
    }

    static void setRCLogInfoListenerForInterior(final IRongCoreListener.RCLogInfoListener listener) {
        if (listener == null) {
            RLog.e(TAG, "setRCLogInfoListenerForInterior listener is null.");
            return;
        }
        RongCoreClientImpl rongCoreClientImpl = SingletonHolder.sInstance;
        if (rongCoreClientImpl != null) {
            rongCoreClientImpl.rcLogInfoListener = listener;
        }
    }

    public void setEncryptedSessionConnectionListener(IRongCoreListener.EncryptedSessionConnectionListener encryptedSessionConnectionListener) {
        this.mEncSessionConListener = encryptedSessionConnectionListener;
    }

    private void setSoDir(String soDir) {
        this.soDir = soDir;
    }

    void setReadReceiptListenerForInterior(final IRongCoreListener.ReadReceiptListener listener) {
        this.sReadReceiptListener = listener;
    }

    static void setServerInfoForInterior(final String naviServer, final String fileServer) {
        RLog.d(TAG, "setServerInfo naviServer :" + naviServer + ", fileServer:" + fileServer);
        if (TextUtils.isEmpty(naviServer)) {
            RLog.e(TAG, "setServerInfo naviServer should not be null.");
            return;
        }
        if (!TextUtils.isEmpty(fileServer) && !NetUtils.isLegalServer(fileServer)) {
            RLog.e(TAG, "Invalid url,check validity of naviServer and fileServer.");
            return;
        }
        FwLog.write(4, 0, FwLog.LogTag.A_SET_SERVER_O.getTag(), "navi|file", naviServer, fileServer);
        if (naviServer != null) {
            mManualNaviServer = naviServer.trim();
        }
        if (fileServer != null) {
            mManualFileServer = fileServer;
        }
    }

    static void setStatisticDomainForInterior(String domain) {
        if (TextUtils.isEmpty(domain)) {
            RLog.e(TAG, "setStatisticDomainForInterior domain should not be null.");
        } else {
            FwLog.write(4, 0, FwLog.LogTag.A_SET_STATISTIC_SERVER_O.getTag(), "domain", domain);
            mManualStatisticServer = domain;
        }
    }

    static void setOnRecallMessageListenerForInterior(final IRongCoreListener.OnRecallMessageListener listener) {
        sOnRecallMessageListener = listener;
    }

    /* JADX INFO: Access modifiers changed from: private */
    /* renamed from: connectServer, reason: merged with bridge method [inline-methods] */
    public void m421lambda$connectServer$0$iorongimlibRongCoreClientImpl(final ConnectOption option, final boolean isReconnect, final int rsn, final IRongCoreCallback.ConnectCallback callback) {
        if (Thread.currentThread().getId() != SingleThreadWorkExecutor.getWorkExecutorThreadId()) {
            ExecutorFactory.getInstance().getWorkExecutor().execute(new Runnable() { // from class: io.rong.imlib.RongCoreClientImpl$$ExternalSyntheticLambda4
                @Override // java.lang.Runnable
                public final void run() {
                    this.f$0.m421lambda$connectServer$0$iorongimlibRongCoreClientImpl(option, isReconnect, rsn, callback);
                }
            });
            return;
        }
        if (option == null || TextUtils.isEmpty(option.getToken())) {
            if (callback != null) {
                callback.onFail(IRongCoreEnum.ConnectionErrorCode.RC_CONN_TOKEN_INCORRECT);
            }
        } else if (checkSDKVersion()) {
            this.mOption.set(option);
            runOnCurrentThreadForIpc(new IIpcAction() { // from class: io.rong.imlib.RongCoreClientImpl.9
                @Override // io.rong.imlib.IIpcAction
                public void onAction(IHandler iHandler) throws Exception {
                    RLog.d(RongCoreClientImpl.TAG, "[connect] connect");
                    iHandler.connect(option, isReconnect, RongCoreClientImpl.isInForeground, rsn, new IConnectStringCallback.Stub() { // from class: io.rong.imlib.RongCoreClientImpl.9.1
                        @Override // io.rong.imlib.IConnectStringCallback
                        public void onComplete(String userId) {
                            RLog.d(RongCoreClientImpl.TAG, "[connect] callback onComplete");
                            SingletonHolder.sInstance.imLibExtensionModuleManager.onConnected(userId, option.getToken());
                            RongCoreClientImpl.this.mCurrentUserId = userId;
                            SharedPreferences sharedPreferences = SharedPreferencesUtils.get(RongCoreClientImpl.this.mContext, RongLibConst.SP_STATISTICS, 0);
                            if (sharedPreferences != null) {
                                sharedPreferences.edit().putString("userId", userId).commit();
                            }
                            RongCoreClientImpl.this.mConnectRunnable = null;
                            if (callback != null) {
                                callback.onCallback(userId);
                            }
                            if (RongCoreClientImpl.mInitOption.isEnablePush()) {
                                PushManager.getInstance().updatePushServerInfoFromToken(option.getToken());
                            }
                            RongCoreClientImpl.this.uploadSDKVersion();
                            DataBuriedHelper.LogCallBackHelper.updateSlowTaskConfig();
                        }

                        @Override // io.rong.imlib.IConnectStringCallback
                        public void onFailure(int errorCode) throws RemoteException {
                            RLog.e(RongCoreClientImpl.TAG, "[connect] callback onFailure, errorCode = " + errorCode);
                            RongCoreClientImpl.this.mConnectRunnable = null;
                            if (IRongCoreEnum.CoreErrorCode.RC_CONN_USER_OR_PASSWD_ERROR.getValue() == errorCode || IRongCoreEnum.CoreErrorCode.RC_ENVIRONMENT_ERROR.getValue() == errorCode || IRongCoreEnum.CoreErrorCode.RC_CONN_TOKEN_EXPIRE.getValue() == errorCode || IRongCoreEnum.CoreErrorCode.RC_CONN_DISPOSABLE_TOKEN_USED.getValue() == errorCode) {
                                RongCoreClientImpl.invalidTokenInfo.clear();
                                HashMap map = new HashMap();
                                map.put(option.getToken(), Integer.valueOf(errorCode));
                                RongCoreClientImpl.invalidTokenInfo.put(RongCoreClientImpl.this.mAppKey, map);
                            }
                            if (callback != null) {
                                callback.onFail(IRongCoreEnum.ConnectionErrorCode.valueOf(errorCode));
                            }
                        }

                        @Override // io.rong.imlib.IConnectStringCallback
                        public void OnDatabaseOpened(int code, boolean recreate) throws RemoteException {
                            if (RongCoreClientImpl.needCallBackDBOpen) {
                                if (callback != null) {
                                    IRongCoreEnum.DatabaseOpenStatus databaseOpenStatusValueOf = IRongCoreEnum.DatabaseOpenStatus.valueOf(code);
                                    callback.onDatabaseOpened(databaseOpenStatusValueOf);
                                    callback.onDatabaseOpened(databaseOpenStatusValueOf, recreate);
                                }
                                boolean unused = RongCoreClientImpl.needCallBackDBOpen = false;
                            }
                        }
                    });
                }

                @Override // io.rong.imlib.IIpcAction
                public void onIpcError(IRongCoreEnum.CoreErrorCode errorCode) {
                    FwLog.write(4, 0, isReconnect ? "L-reconnect-T" : "L-connect-T", "sequences", 0);
                    FwLog.write(3, 0, isReconnect ? "L-reconnect-R" : "L-connect-R", "code|network|sequences", IRongCoreEnum.CoreErrorCode.IPC_DISCONNECT, DeviceUtils.getNetworkType(RongCoreClientImpl.this.mContext), 0);
                    RongCoreClientImpl.this.mConnectRunnable = RongCoreClientImpl.this.new ConnectRunnable(option, rsn, callback);
                    RongCoreClientImpl.this.initBindService();
                }
            });
        } else if (callback != null) {
            callback.onFail(IRongCoreEnum.ConnectionErrorCode.RC_INVALID_PARAMETER_SDK_VERSION);
        }
    }

    /* JADX INFO: Access modifiers changed from: private */
    public void initBindService() {
        if (this.isSingleProcess) {
            if (this.provider instanceof MultiProcessServiceProvider) {
                this.provider = new SingleProcessServiceProvider();
            }
            this.provider.bindService();
        } else {
            if (this.provider instanceof SingleProcessServiceProvider) {
                this.provider = new MultiProcessServiceProvider();
            }
            this.provider.getOption().ifSome(new Action1() { // from class: io.rong.imlib.RongCoreClientImpl$$ExternalSyntheticLambda1
                @Override // io.rong.common.utils.function.Action1
                public final void call(Object obj) {
                    this.f$0.m422lambda$initBindService$1$iorongimlibRongCoreClientImpl((IHandler) obj);
                }
            }).ifNone(new Action0() { // from class: io.rong.imlib.RongCoreClientImpl$$ExternalSyntheticLambda2
                @Override // io.rong.common.utils.function.Action0
                public final void call() {
                    this.f$0.m423lambda$initBindService$2$iorongimlibRongCoreClientImpl();
                }
            });
        }
    }

    /* renamed from: lambda$initBindService$1$io-rong-imlib-RongCoreClientImpl, reason: not valid java name */
    /* synthetic */ void m422lambda$initBindService$1$iorongimlibRongCoreClientImpl(IHandler iHandler) {
        setIPCListenersAfterRebind();
    }

    /* renamed from: lambda$initBindService$2$io-rong-imlib-RongCoreClientImpl, reason: not valid java name */
    /* synthetic */ void m423lambda$initBindService$2$iorongimlibRongCoreClientImpl() {
        this.provider.bindService();
    }

    /* JADX INFO: Access modifiers changed from: private */
    public void initProcessMode(String appKey) {
        int i = AnonymousClass133.$SwitchMap$io$rong$imlib$IRongCoreEnum$ProcessModeEnum[this.processMode.ordinal()];
        if (i == 1) {
            this.isSingleProcess = false;
        } else if (i == 2) {
            this.isSingleProcess = true;
        } else {
            this.isSingleProcess = CloudController.getAndroidConfigFromDiskStorage(this.mContext, appKey).isSingleProcess();
        }
    }

    /* JADX INFO: Access modifiers changed from: private */
    public void initWithMetaData() {
        Bundle bundle;
        ArrayList<String> arrayList = new ArrayList<>();
        Context context = this.mContext;
        if (context != null) {
            try {
                bundle = context.getPackageManager().getApplicationInfo(this.mContext.getPackageName(), 128).metaData;
            } catch (PackageManager.NameNotFoundException e) {
                RLog.i(TAG, "initWithMetaData  exception: " + e);
                bundle = null;
            }
            if (bundle == null) {
                return;
            }
            Iterator<String> it = bundle.keySet().iterator();
            while (it.hasNext()) {
                resolveMetaData(arrayList, bundle, it.next());
            }
        }
        this.versionJson.addProperty("imlib", RongCoreClient.getVersion());
        compatibleWithSDKVersion(this.versionJson);
        FwLog.listenUncaughtException(this.mContext, getPackagePrefixList(arrayList));
    }

    private void resolveMetaData(ArrayList<String> moduleClassList, Bundle metaData, String key) {
        try {
        } catch (Exception e) {
            RLog.i(TAG, "uploadSDKVersion, exception: " + e);
        }
        if (key.startsWith("rc")) {
            String[] strArrSplit = key.split("\\.");
            if (strArrSplit.length != 2) {
                return;
            }
            String str = strArrSplit[1];
            if (!TextUtils.isEmpty(str) && this.sdkTypeWhiteArray.contains(str)) {
                String strInvokeGetVersion = invokeGetVersion(metaData.getString(key));
                moduleClassList.add(metaData.getString(key));
                if (TextUtils.isEmpty(strInvokeGetVersion)) {
                    return;
                }
                this.versionJson.addProperty(str, strInvokeGetVersion);
                this.versionJson.addProperty("imlib", RongCoreClient.getVersion());
                compatibleWithSDKVersion(this.versionJson);
            }
        }
    }

    /* JADX INFO: Access modifiers changed from: private */
    public void uploadSDKVersion() {
        runOnWorkThreadForIpc(new IIpcAction() { // from class: io.rong.imlib.RongCoreClientImpl.10
            @Override // io.rong.imlib.IIpcAction
            public void onAction(IHandler iHandler) throws Exception {
                iHandler.uploadSDKVersion(RongCoreClientImpl.this.versionJson.toString(), RongCoreClientImpl.this.appVer);
                RLog.i(RongCoreClientImpl.TAG, "uploadSDKVersion: The SDK information =  " + RongCoreClientImpl.this.versionJson.toString());
            }

            @Override // io.rong.imlib.IIpcAction
            public void onIpcError(IRongCoreEnum.CoreErrorCode errorCode) {
                RLog.i(RongCoreClientImpl.TAG, "uploadSDKVersion error: " + errorCode);
            }
        });
    }

    private ArrayList<String> getPackagePrefixList(ArrayList<String> classNameList) {
        ArrayList<String> arrayList = new ArrayList<>();
        Iterator<String> it = classNameList.iterator();
        while (it.hasNext()) {
            String next = it.next();
            if (!TextUtils.isEmpty(next)) {
                String[] strArrSplit = next.split("\\.");
                if (strArrSplit.length >= 2) {
                    String str = strArrSplit[0] + '.' + strArrSplit[1];
                    if (!arrayList.contains(str)) {
                        arrayList.add(str);
                    }
                }
            }
        }
        return arrayList;
    }

    private void compatibleWithSDKVersion(JsonObject jsonObject) {
        if (!jsonObject.has("imkit")) {
            addVersionProperty(jsonObject, "imkit", invokeBeforeGetVersion("io.rong.imkit.RongIM"));
        }
        if (!jsonObject.has("rtclib")) {
            addVersionProperty(jsonObject, "rtclib", invokeBeforeGetVersion("cn.rongcloud.rtc.api.RCRTCEngine"));
        }
        if (!jsonObject.has("calllib")) {
            addVersionProperty(jsonObject, "calllib", invokeBeforeGetVersion("io.rong.calllib.RongCallClient"));
        }
        if (!jsonObject.has("callkit")) {
            addVersionProperty(jsonObject, "callkit", invokeBeforeGetVersion("io.rong.callkit.RongCallKit"));
        }
        if (!jsonObject.has("flutterimlib")) {
            addVersionProperty(jsonObject, "flutterimlib", invokeBeforeGetVersion("io.rong.flutter.imlib.RCIMFlutterWrapper"));
        }
        if (!jsonObject.has("flutterrtclib")) {
            addVersionProperty(jsonObject, "flutterrtclib", invokeBeforeGetVersion("io.rong.flutter.rtclib.agent.RCFlutterEngine"));
        }
        if (!jsonObject.has("voiceroomlib")) {
            addVersionProperty(jsonObject, "voiceroomlib", invokeBeforeGetVersion("cn.rongcloud.voiceroom.api.RCVoiceRoomEngine"));
        }
        if (!jsonObject.has("flutterrtclibiw")) {
            addVersionProperty(jsonObject, "flutterrtclibiw", invokeBeforeGetVersion("cn.rongcloud.rongcloud_rtc_wrapper_plugin.RCRTCWrapperPlugin"));
        }
        if (jsonObject.has("community")) {
            return;
        }
        addVersionProperty(jsonObject, "community", invokeBeforeGetVersion("cn.rc.community.helper.UltraGroupCenter"));
    }

    private void addVersionProperty(JsonObject jsonObject, String key, String version) {
        if (TextUtils.isEmpty(version)) {
            return;
        }
        jsonObject.addProperty(key, version);
    }

    private String invokeGetVersion(String clsName) throws NoSuchFieldException, ClassNotFoundException {
        String strInvokeBeforeGetVersion = invokeBeforeGetVersion(clsName);
        if (strInvokeBeforeGetVersion != null) {
            return strInvokeBeforeGetVersion;
        }
        try {
            Class<?> cls = Class.forName(clsName);
            Field field = cls.getField("SDK_VERSION");
            return field.getType().equals(String.class) ? (String) field.get(cls) : strInvokeBeforeGetVersion;
        } catch (Exception e) {
            RLog.i(TAG, "invokeGetVersion " + e);
            return strInvokeBeforeGetVersion;
        }
    }

    private String invokeBeforeGetVersion(String clsName) {
        try {
            return (String) Class.forName(clsName).getMethod("getVersion", new Class[0]).invoke(null, new Object[0]);
        } catch (Exception e) {
            RLog.i(TAG, "invokeGetVersion " + e);
            return null;
        }
    }

    private void setIPCListenersAfterRebind() {
        RLog.i(TAG, "initMessageReceiver");
        runOnCurrentThreadForIpc(new AnonymousClass11());
    }

    /* renamed from: io.rong.imlib.RongCoreClientImpl$11, reason: invalid class name */
    class AnonymousClass11 implements IIpcAction {
        AnonymousClass11() {
        }

        @Override // io.rong.imlib.IIpcAction
        public void onAction(IHandler iHandler) throws Exception {
            iHandler.setInitOption(RongCoreClientImpl.mInitOption);
            iHandler.initHttpDns();
            iHandler.setUserPolicy(RongCoreClientImpl.userPolicy);
            if (RongCoreClientImpl.this.mStatusListener == null) {
                RongCoreClientImpl.this.mStatusListener = RongCoreClientImpl.this.new StatusListener();
            }
            iHandler.setConnectionStatusListener(RongCoreClientImpl.this.mStatusListener);
            iHandler.setReconnectKickEnable(RongCoreClientImpl.this.kickReconnectDevice);
            iHandler.setOnReceiveMessageListener(new OnReceiveMessageListener.Stub() { // from class: io.rong.imlib.RongCoreClientImpl.11.1
                @Override // io.rong.imlib.OnReceiveMessageListener.Stub, android.os.Binder
                public boolean onTransact(int code, Parcel data, Parcel reply, int flags) throws RemoteException {
                    try {
                        return super.onTransact(code, data, reply, flags);
                    } catch (RuntimeException e) {
                        RLog.e(RongCoreClientImpl.TAG, "setOnReceiveMessageListener Unexpected remote exception", e);
                        throw e;
                    }
                }

                @Override // io.rong.imlib.OnReceiveMessageListener
                public boolean onReceived(final Message message, final int left, final boolean offline, final boolean hasPackage, final int cmdLeft) throws RemoteException {
                    RongCoreClientImpl.this.protocolReceivedExecutor.execute(new Runnable() { // from class: io.rong.imlib.RongCoreClientImpl.11.1.1
                        @Override // java.lang.Runnable
                        public void run() {
                            if (message.getContent() == null) {
                                RLog.e(RongCoreClientImpl.TAG, "message content is null. Return directly!");
                                return;
                            }
                            if (!hasPackage) {
                                RLog.i(RongCoreClientImpl.TAG, "onReceived : " + message.getTargetId() + " " + message.getObjectName() + ", sender = " + message.getSenderUserId() + ", uid = " + message.getUId() + ", offline:" + offline);
                            }
                            if (RongCoreClientImpl.this.handleCmdMessages(message, left, hasPackage, offline, cmdLeft)) {
                                return;
                            }
                            RongCoreClientImpl.sReceiveMessageListener.onReceivedMessage(message, new ReceivedProfile(left - cmdLeft, hasPackage, offline));
                        }
                    });
                    return false;
                }

                @Override // io.rong.imlib.OnReceiveMessageListener
                public void onOfflineMessageSyncCompleted() throws RemoteException {
                    RongCoreClientImpl.this.protocolReceivedExecutor.execute(new Runnable() { // from class: io.rong.imlib.RongCoreClientImpl.11.1.2
                        @Override // java.lang.Runnable
                        public void run() {
                            try {
                                RongCoreClientImpl.sReceiveMessageListener.onOfflineMessageSyncCompleted();
                            } catch (Exception unused) {
                            }
                        }
                    });
                }
            });
            iHandler.setUserProfileListener(new UserProfileSettingListener.Stub() { // from class: io.rong.imlib.RongCoreClientImpl.11.2
                @Override // io.rong.imlib.UserProfileSettingListener
                public void OnPushNotificationChanged(long version) throws RemoteException {
                    RongCoreClientImpl.this.getPushContentShowStatus(new IRongCoreCallback.ResultCallback<Boolean>() { // from class: io.rong.imlib.RongCoreClientImpl.11.2.1
                        @Override // io.rong.imlib.IRongCoreCallback.ResultCallback
                        public void onSuccess(Boolean aBoolean) {
                            RLog.i(RongCoreClientImpl.TAG, "OnPushNotificationChanged onSuccess  " + aBoolean);
                            RongPushClient.updatePushContentShowStatus(RongCoreClientImpl.this.mContext, aBoolean.booleanValue());
                        }

                        @Override // io.rong.imlib.IRongCoreCallback.ResultCallback
                        public void onError(IRongCoreEnum.CoreErrorCode e) {
                            RLog.i(RongCoreClientImpl.TAG, "OnPushNotificationChanged onError  " + e);
                        }
                    });
                    if (RongCoreClientImpl.this.mPushNotificationListener != null) {
                        RongCoreClientImpl.this.mPushNotificationListener.OnPushNotificationChanged(version);
                    }
                }

                @Override // io.rong.imlib.UserProfileSettingListener
                public void onTagChanged() throws RemoteException {
                    if (RongCoreClientImpl.this.mTagListener != null) {
                        RongCoreClientImpl.this.mTagListener.onTagChanged();
                    }
                }
            });
            iHandler.setConversationStatusListener(new ConversationStatusListener.Stub() { // from class: io.rong.imlib.RongCoreClientImpl.11.3
                @Override // io.rong.imlib.ConversationStatusListener
                public void onStatusChanged(ConversationStatus[] conversationStatus) {
                    Iterator it = RongCoreClientImpl.conversationStatusListeners.iterator();
                    while (it.hasNext()) {
                        ((IRongCoreListener.ConversationStatusListener) it.next()).onStatusChanged(conversationStatus);
                    }
                }

                @Override // io.rong.imlib.ConversationStatusListener
                public void onConversationTagChanged() throws RemoteException {
                    if (RongCoreClientImpl.this.sConversationTagListener != null) {
                        RongCoreClientImpl.this.sConversationTagListener.onConversationTagChanged();
                    }
                }

                @Override // io.rong.imlib.ConversationStatusListener
                public void onConversationReadTimeChanged(int conversationType, String targetId, String channelId, long readTime) throws RemoteException {
                    ChannelClientImpl.getInstance().clearMessagesUnreadStatus(Conversation.ConversationType.setValue(conversationType), targetId, channelId, readTime, null);
                    if (ChannelClientImpl.mConversationChannelSyncConversationReadStatusListener != null) {
                        ChannelClientImpl.mConversationChannelSyncConversationReadStatusListener.onSyncConversationReadTime(Conversation.ConversationType.setValue(conversationType), targetId, channelId, readTime);
                    }
                }

                @Override // io.rong.imlib.ConversationStatusListener
                public void OnStatusSyncDone(int code) throws RemoteException {
                    Iterator it = RongCoreClientImpl.conversationStatusListeners.iterator();
                    while (it.hasNext()) {
                        ((IRongCoreListener.ConversationStatusListener) it.next()).onConversationStatusSync(IRongCoreEnum.CoreErrorCode.valueOf(code));
                    }
                }
            });
            iHandler.setConversationListener(new IConversationListener.Stub() { // from class: io.rong.imlib.RongCoreClientImpl.11.4
                @Override // io.rong.imlib.IConversationListener
                public void onConversationSync() throws RemoteException {
                    if (RongCoreClientImpl.this.conversationListener != null) {
                        RongCoreClientImpl.this.conversationListener.onConversationSync();
                    }
                }

                @Override // io.rong.imlib.IConversationListener
                public void onConversationPulled(int code) throws RemoteException {
                    if (RongCoreClientImpl.this.conversationListener != null) {
                        RongCoreClientImpl.this.conversationListener.onConversationPulled(code);
                    }
                }
            });
            iHandler.setLogListener(new IStringCallback.Stub() { // from class: io.rong.imlib.RongCoreClientImpl.11.5
                @Override // io.rong.imlib.IStringCallback
                public void onFailure(int coreErrorCode) {
                }

                @Override // io.rong.imlib.IStringCallback
                public void onComplete(String string) {
                    if (RongCoreClientImpl.this.rcLogInfoListener != null) {
                        RongCoreClientImpl.this.rcLogInfoListener.onRCLogInfoOccurred(string);
                    }
                }
            });
            iHandler.setMessageExpansionListener(new IMessageExpansionListener.Stub() { // from class: io.rong.imlib.RongCoreClientImpl.11.6
                @Override // io.rong.imlib.IMessageExpansionListener
                public void onMessageExpansionUpdate(Map expansion, Message message) {
                    if (RongCoreClientImpl.this.messageExpansionListener != null) {
                        RongCoreClientImpl.this.messageExpansionListener.onMessageExpansionUpdate(expansion, message);
                    }
                }

                @Override // io.rong.imlib.IMessageExpansionListener
                public void onMessageExpansionRemove(List<String> keyArray, Message message) {
                    if (RongCoreClientImpl.this.messageExpansionListener != null) {
                        RongCoreClientImpl.this.messageExpansionListener.onMessageExpansionRemove(keyArray, message);
                    }
                }
            });
            iHandler.setMessageDeliverListener(new IMessageDeliverListener.Stub() { // from class: io.rong.imlib.RongCoreClientImpl.11.7
                @Override // io.rong.imlib.IMessageDeliverListener
                public void onPrivateMessageDelivered(List<PrivateMessageDeliverInfo> privateMessageDeliverInfoList) throws RemoteException {
                    if (RongCoreClientImpl.this.messageDeliverListener != null) {
                        RongCoreClientImpl.this.messageDeliverListener.onPrivateMessageDelivered(privateMessageDeliverInfoList);
                    }
                }

                @Override // io.rong.imlib.IMessageDeliverListener
                public void onGroupMessageDelivered(String targetId, String channelId, int totalCount, List<GroupMessageDeliverInfo> groupMessageDeliverInfoList) throws RemoteException {
                    if (RongCoreClientImpl.this.messageDeliverListener != null) {
                        RongCoreClientImpl.this.messageDeliverListener.onGroupMessageDelivered(targetId, channelId, totalCount, groupMessageDeliverInfoList);
                    }
                }
            });
            iHandler.addSubscribeEventListener(new IOnSubscribeEventListener.Stub() { // from class: io.rong.imlib.RongCoreClientImpl.11.8
                @Override // io.rong.imlib.IOnSubscribeEventListener
                public void onSubscriptionSyncCompleted() throws RemoteException {
                }

                @Override // io.rong.imlib.IOnSubscribeEventListener
                public void onEventChange(List<SubscribeInfoEvent> subscribeEvents) throws RemoteException {
                    if (RongCoreClientImpl.this.mOnSubscribeEventListener != null) {
                        RongCoreClientImpl.this.mOnSubscribeEventListener.onEventChange(subscribeEvents);
                    }
                }

                @Override // io.rong.imlib.IOnSubscribeEventListener
                public void onSubscriptionChangedOnOtherDevices(List<SubscribeEvent> subscribeEvents) throws RemoteException {
                    if (RongCoreClientImpl.this.mOnSubscribeEventListener != null) {
                        RongCoreClientImpl.this.mOnSubscribeEventListener.onSubscriptionChangedOnOtherDevices(subscribeEvents);
                    }
                }

                @Override // io.rong.imlib.IOnSubscribeEventListener
                public void onSubscriptionDetailSyncCompleted(int subscribeType) throws RemoteException {
                    if (RongCoreClientImpl.this.mOnSubscribeEventListener != null) {
                        RongCoreClientImpl.this.mOnSubscribeEventListener.onSubscriptionSyncCompleted(SubscribeEvent.SubscribeType.valueOf(subscribeType));
                    }
                }
            });
            iHandler.setGroupEventListener(new IGroupEventListener.Stub() { // from class: io.rong.imlib.RongCoreClientImpl.11.9
                @Override // io.rong.imlib.IGroupEventListener
                public void onGroupOperation(String groupId, GroupMemberInfo operatorInfo, GroupInfo groupInfo, int operationType, List<GroupMemberInfo> memberInfos, long operationTime) throws RemoteException {
                    if (RongCoreClientImpl.this.mGroupEventListener != null) {
                        RongCoreClientImpl.this.mGroupEventListener.onGroupOperation(groupId, operatorInfo, groupInfo, GroupOperation.ordinalOf(operationType), memberInfos, operationTime);
                    }
                }

                @Override // io.rong.imlib.IGroupEventListener
                public void onGroupInfoChanged(GroupMemberInfo operatorInfo, GroupInfo fullGroupInfo, GroupInfo changeGroupInfo, List<String> updateKeys, long operationTime) throws RemoteException {
                    if (RongCoreClientImpl.this.mGroupEventListener != null) {
                        List<GroupInfoKeys> listConvert = GroupInfoKeys.convert(updateKeys);
                        if (RongCoreClientImpl.this.mGroupEventListener instanceof GroupEventExListener) {
                            GroupEventExListener groupEventExListener = (GroupEventExListener) RongCoreClientImpl.this.mGroupEventListener;
                            groupEventExListener.onGroupInfoChanged(operatorInfo, fullGroupInfo, changeGroupInfo, operationTime);
                            groupEventExListener.onGroupInfoChangedEx(operatorInfo, fullGroupInfo, GroupInfo.convert(updateKeys), operationTime);
                            return;
                        }
                        RongCoreClientImpl.this.mGroupEventListener.onGroupInfoChanged(operatorInfo, changeGroupInfo, listConvert, operationTime);
                    }
                }

                @Override // io.rong.imlib.IGroupEventListener
                public void onGroupMemberInfoChanged(String groupId, GroupMemberInfo nOperatorInfo, GroupMemberInfo nMemberInfo, long operationTime) throws RemoteException {
                    if (RongCoreClientImpl.this.mGroupEventListener != null) {
                        RongCoreClientImpl.this.mGroupEventListener.onGroupMemberInfoChanged(groupId, nOperatorInfo, nMemberInfo, operationTime);
                    }
                }

                @Override // io.rong.imlib.IGroupEventListener
                public void onGroupApplicationEvent(GroupApplicationInfo info) throws RemoteException {
                    if (RongCoreClientImpl.this.mGroupEventListener != null) {
                        RongCoreClientImpl.this.mGroupEventListener.onGroupApplicationEvent(info);
                    }
                }

                @Override // io.rong.imlib.IGroupEventListener
                public void onGroupRemarkChangedSync(String groupId, int operationType, String groupRemark, long operationTime) throws RemoteException {
                    if (RongCoreClientImpl.this.mGroupEventListener != null) {
                        RongCoreClientImpl.this.mGroupEventListener.onGroupRemarkChangedSync(groupId, GroupOperationType.valueOf(operationType), groupRemark, operationTime);
                    }
                }

                @Override // io.rong.imlib.IGroupEventListener
                public void onGroupFollowsChangedSync(String groupId, int operationType, List<String> userIds, long operationTime) throws RemoteException {
                    if (RongCoreClientImpl.this.mGroupEventListener != null) {
                        RongCoreClientImpl.this.mGroupEventListener.onGroupFollowsChangedSync(groupId, GroupOperationType.valueOf(operationType), userIds, operationTime);
                    }
                }
            });
            iHandler.setFriendEventListener(new IFriendEventListener.Stub() { // from class: io.rong.imlib.RongCoreClientImpl.11.10
                @Override // io.rong.imlib.IFriendEventListener
                public void onFriendAdd(int directionType, String userId, String name, String portrait, long operationTime) throws RemoteException {
                    if (RongCoreClientImpl.this.mFriendEventListener != null) {
                        RongCoreClientImpl.this.mFriendEventListener.onFriendAdd(DirectionType.valueOf(directionType), userId, name, portrait, operationTime);
                    }
                }

                @Override // io.rong.imlib.IFriendEventListener
                public void onFriendDelete(int directionType, List<String> userIds, long operationTime) throws RemoteException {
                    if (RongCoreClientImpl.this.mFriendEventListener != null) {
                        RongCoreClientImpl.this.mFriendEventListener.onFriendDelete(DirectionType.valueOf(directionType), userIds, operationTime);
                    }
                }

                @Override // io.rong.imlib.IFriendEventListener
                public void onFriendApplicationStatusChanged(String userId, int applicationType, int status, int directionType, long operationTime, String extra) throws RemoteException {
                    if (RongCoreClientImpl.this.mFriendEventListener != null) {
                        RongCoreClientImpl.this.mFriendEventListener.onFriendApplicationStatusChanged(userId, FriendApplicationType.valueOf(applicationType), FriendApplicationStatus.ordinalOf(status), DirectionType.valueOf(directionType), operationTime, extra);
                    }
                }

                @Override // io.rong.imlib.IFriendEventListener
                public void onFriendCleared(long operationTime) throws RemoteException {
                    if (RongCoreClientImpl.this.mFriendEventListener != null) {
                        RongCoreClientImpl.this.mFriendEventListener.onFriendCleared(operationTime);
                    }
                }

                @Override // io.rong.imlib.IFriendEventListener
                public void onFriendInfoChangedSync(String userId, String remark, Map extProfile, long time) throws RemoteException {
                    if (RongCoreClientImpl.this.mFriendEventListener != null) {
                        RongCoreClientImpl.this.mFriendEventListener.onFriendInfoChangedSync(userId, remark, extProfile, time);
                    }
                }
            });
            iHandler.setStreamMessageRequestEventListener(new IStreamMessageRequestEventListener.Stub() { // from class: io.rong.imlib.RongCoreClientImpl.11.11
                @Override // io.rong.imlib.IStreamMessageRequestEventListener
                public void onInit(String messageUid) throws RemoteException {
                    Iterator it = RongCoreClientImpl.streamMessageListeners.iterator();
                    while (it.hasNext()) {
                        ((IRongCoreListener.StreamMessageRequestEventListener) it.next()).onInit(messageUid);
                    }
                }

                @Override // io.rong.imlib.IStreamMessageRequestEventListener
                public void onData(Message message, StreamMessageChunkInfo info) throws RemoteException {
                    Iterator it = RongCoreClientImpl.streamMessageListeners.iterator();
                    while (it.hasNext()) {
                        ((IRongCoreListener.StreamMessageRequestEventListener) it.next()).onData(message, info);
                    }
                }

                @Override // io.rong.imlib.IStreamMessageRequestEventListener
                public void onComplete(String messageUid, int coreErrorCode) throws RemoteException {
                    Iterator it = RongCoreClientImpl.streamMessageListeners.iterator();
                    while (it.hasNext()) {
                        ((IRongCoreListener.StreamMessageRequestEventListener) it.next()).onComplete(messageUid, IRongCoreEnum.CoreErrorCode.valueOf(coreErrorCode));
                    }
                }
            });
            iHandler.MessageReadReceiptV5Listener(new IMessageReadReceiptV5Listener.Stub() { // from class: io.rong.imlib.RongCoreClientImpl.11.12
                @Override // io.rong.imlib.IMessageReadReceiptV5Listener
                public void onMessageReceiptResponse(List<ReadReceiptResponseV5> list) throws RemoteException {
                    Iterator it = RongCoreClientImpl.mesasgeReadReceiptV5Listeners.iterator();
                    while (it.hasNext()) {
                        ((IRongCoreListener.MessageReadReceiptV5Listener) it.next()).onMessageReceiptResponse(list);
                    }
                }
            });
            iHandler.setSpeechToTextListener(new ISpeechToTextListener.Stub() { // from class: io.rong.imlib.RongCoreClientImpl.11.13
                @Override // io.rong.imlib.ISpeechToTextListener
                public void onSpeechToTextComplete(SpeechToTextInfo info, String messageUId, int errorCode) throws RemoteException {
                    Iterator it = RongCoreClientImpl.speechToTextListeners.iterator();
                    while (it.hasNext()) {
                        ((IRongCoreListener.SpeechToTextListener) it.next()).onSpeechToTextComplete(info, messageUId, IRongCoreEnum.CoreErrorCode.valueOf(errorCode));
                    }
                }
            });
            iHandler.setTranslateListener(new ITranslateListener.Stub() { // from class: io.rong.imlib.RongCoreClientImpl.11.14
                @Override // io.rong.imlib.ITranslateListener
                public void onTranslationDidFinished(List<TranslateItem> items) throws RemoteException {
                    Iterator it = RongCoreClientImpl.translationListeners.iterator();
                    while (it.hasNext()) {
                        ((IRongCoreListener.TranslationListener) it.next()).onTranslationDidFinished(items);
                    }
                }

                @Override // io.rong.imlib.ITranslateListener
                public void onTranslationLanguageDidChange(String language) throws RemoteException {
                    Iterator it = RongCoreClientImpl.translationListeners.iterator();
                    while (it.hasNext()) {
                        ((IRongCoreListener.TranslationListener) it.next()).onTranslationLanguageDidChange(language);
                    }
                }

                @Override // io.rong.imlib.ITranslateListener
                public void onAutoTranslateStateDidChange(boolean enabled) throws RemoteException {
                    Iterator it = RongCoreClientImpl.translationListeners.iterator();
                    while (it.hasNext()) {
                        ((IRongCoreListener.TranslationListener) it.next()).onAutoTranslateStateDidChange(enabled);
                    }
                }
            });
            iHandler.setUserSettingsListener(new IUserSettingsListener.Stub() { // from class: io.rong.imlib.RongCoreClientImpl.11.15
                @Override // io.rong.imlib.IUserSettingsListener
                public void onUserSettingsSync(int code) throws RemoteException {
                    for (IRongCoreListener.UserSettingsListener userSettingsListener : RongCoreClientImpl.userSettingsListeners) {
                        if (userSettingsListener != null) {
                            userSettingsListener.onUserSettingsSync(IRongCoreEnum.CoreErrorCode.valueOf(code));
                        }
                    }
                }
            });
            iHandler.setMessageModifiedListener(new IMessageModifiedListener.Stub() { // from class: io.rong.imlib.RongCoreClientImpl.11.16
                @Override // io.rong.imlib.IMessageModifiedListener
                public void onMessageModified(List<Message> messages) throws RemoteException {
                    Iterator it = RongCoreClientImpl.messageModifiedListeners.iterator();
                    while (it.hasNext()) {
                        ((IRongCoreListener.MessageModifiedListener) it.next()).onMessageModified(messages);
                    }
                }

                @Override // io.rong.imlib.IMessageModifiedListener
                public void onModifiedMessageSyncCompleted() throws RemoteException {
                    Iterator it = RongCoreClientImpl.messageModifiedListeners.iterator();
                    while (it.hasNext()) {
                        ((IRongCoreListener.MessageModifiedListener) it.next()).onModifiedMessageSyncCompleted();
                    }
                }
            });
            iHandler.setRobotEventListener(new IRobotEventListener.Stub() { // from class: io.rong.imlib.RongCoreClientImpl.11.17
                @Override // io.rong.imlib.IRobotEventListener
                public void onRobotSyncCompleted(int code, List<RobotInfo> robotInfos) throws RemoteException {
                    Iterator it = RongCoreClientImpl.robotEventListeners.iterator();
                    while (it.hasNext()) {
                        ((IRongCoreListener.RobotEventListener) it.next()).onRobotSyncCompleted(robotInfos, IRongCoreEnum.CoreErrorCode.valueOf(code));
                    }
                }
            });
            ChannelClientImpl.getInstanceForInterior().initReceiver(iHandler);
            iHandler.registerMessageTypes(new ArrayList(RongCoreClientImpl.this.mRegCache.keySet()));
            iHandler.registerCmdMsgTypes(new ArrayList(RongCoreClientImpl.this.mCmdObjectNameList));
            iHandler.registerDeleteMessageType(new ArrayList(RongCoreClientImpl.this.mDeleteObjectNameList));
            if (!RongCoreClientImpl.this.mRegCustomCache.isEmpty()) {
                iHandler.registerMessageTypeByCustomMessageInfos(new ArrayList(RongCoreClientImpl.this.mRegCustomCache.values()));
            }
            if (RongCoreClientImpl.this.cancelSDKHeartBeatEnabled) {
                iHandler.cancelSDKHeartBeat();
            }
        }

        @Override // io.rong.imlib.IIpcAction
        public void onIpcError(IRongCoreEnum.CoreErrorCode errorCode) {
            RLog.e(RongCoreClientImpl.TAG, "initReceiver" + errorCode);
        }
    }

    /* JADX INFO: Access modifiers changed from: private */
    public boolean handleCmdMessages(final Message message, final int left, final boolean hasPackage, final boolean offline, final int cmdLeft) {
        boolean zRouteMessage = ModuleManager.routeMessage(message, left, offline, cmdLeft);
        boolean z = false;
        boolean zOnReceiveMessage = !zRouteMessage ? this.imLibExtensionModuleManager.onReceiveMessage(message, left, offline, cmdLeft) : false;
        if (!zRouteMessage && !zOnReceiveMessage) {
            if (TypingMessageManager.getInstance().isShowMessageTyping()) {
                MessageTagInfo messageTagInfo = getMessageTagInfo(message.getContent());
                if (messageTagInfo != null && (messageTagInfo.flag() & 1) == 1) {
                    z = true;
                }
                if (TypingMessageManager.getInstance().onReceiveMessage(message, z)) {
                    return true;
                }
            }
            if ((message.getContent() instanceof ReadReceiptMessage) || (message.getContent() instanceof GroupReadReceiptV2Message) || (message.getContent() instanceof ReadReceiptV4Message) || (message.getContent() instanceof ReadReceiptRequestMessage) || (message.getContent() instanceof ReadReceiptResponseMessage)) {
                try {
                    this.cacheGrpRRVersion = ReadReceiptV2Manager.GroupReadReceiptVersion.valueOf(this.provider.getService().getCachedReadReceiptVersion());
                } catch (Exception e) {
                    Log.e(TAG, "on received msg ipc disconnect", e);
                }
                if (message.getContent() instanceof ReadReceiptMessage) {
                    int i = AnonymousClass133.$SwitchMap$io$rong$imlib$ReadReceiptV2Manager$GroupReadReceiptVersion[this.cacheGrpRRVersion.ordinal()];
                    if (i == 1) {
                        handleReadReceiptMessage(message, offline);
                    } else if (i == 2) {
                        ReadReceiptV2Manager.handleReadReceiptMessage(message);
                    }
                } else if (message.getContent() instanceof GroupReadReceiptV2Message) {
                    if (AnonymousClass133.$SwitchMap$io$rong$imlib$ReadReceiptV2Manager$GroupReadReceiptVersion[this.cacheGrpRRVersion.ordinal()] == 2) {
                        ReadReceiptV2Manager.handleGroupReadReceiptV2Message(message, this.provider.getService());
                    }
                } else if (message.getContent() instanceof ReadReceiptV4Message) {
                    if (AnonymousClass133.$SwitchMap$io$rong$imlib$ReadReceiptV2Manager$GroupReadReceiptVersion[this.cacheGrpRRVersion.ordinal()] == 3) {
                        handleReadReceiptV4Message(message, (ReadReceiptV4Message) message.getContent());
                    }
                } else if (message.getContent() instanceof ReadReceiptRequestMessage) {
                    if (AnonymousClass133.$SwitchMap$io$rong$imlib$ReadReceiptV2Manager$GroupReadReceiptVersion[this.cacheGrpRRVersion.ordinal()] == 1) {
                        handleReadReceiptRequestMessage(message);
                    }
                } else if ((message.getContent() instanceof ReadReceiptResponseMessage) && AnonymousClass133.$SwitchMap$io$rong$imlib$ReadReceiptV2Manager$GroupReadReceiptVersion[this.cacheGrpRRVersion.ordinal()] == 1) {
                    handleReadReceiptResponseMessage(message);
                }
            } else {
                if (message.getContent() instanceof SyncReadStatusMessage) {
                    if (!offline) {
                        try {
                            if (this.provider.getService() != null) {
                                if (this.provider.getService().unreadCountDroveByServer()) {
                                    return true;
                                }
                            }
                        } catch (Exception e2) {
                            RLog.e(TAG, "handler SyncReadStatusMessage ", e2);
                        }
                    }
                    if (message.getMessageDirection() == Message.MessageDirection.SEND) {
                        IRongCoreListener.SyncConversationReadStatusListener syncConversationReadStatusListener = this.mSyncConversationReadStatusListener;
                        if (syncConversationReadStatusListener != null) {
                            syncConversationReadStatusListener.onSyncConversationReadStatus(message.getConversationType(), message.getTargetId());
                        }
                        if (ChannelClientImpl.mConversationChannelSyncConversationReadStatusListener != null) {
                            ChannelClientImpl.mConversationChannelSyncConversationReadStatusListener.onSyncConversationReadStatus(message, offline);
                        }
                    }
                    return true;
                }
                if (message.getContent() instanceof RecallCommandMessage) {
                    final RecallCommandMessage recallCommandMessage = (RecallCommandMessage) message.getContent();
                    ChannelClient.getInstance().getMessageByUid(recallCommandMessage.getMessageUId(), new IRongCoreCallback.ResultCallback<Message>() { // from class: io.rong.imlib.RongCoreClientImpl.12
                        @Override // io.rong.imlib.IRongCoreCallback.ResultCallback
                        public void onSuccess(Message message2) {
                        }

                        @Override // io.rong.imlib.IRongCoreCallback.ResultCallback
                        public void onCallback(final Message msg) {
                            if (msg == null || !(msg.getContent() instanceof RecallNotificationMessage)) {
                                if (msg != null && (msg.getContent() instanceof MediaMessageContent)) {
                                    RongCoreClientImpl.this.cancelDownloadMediaMessage(msg, null);
                                }
                                if (recallCommandMessage.isDelete()) {
                                    if (msg != null) {
                                        int[] iArr = {msg.getMessageId()};
                                        FwLog.write(5, 0, FwLog.LogTag.P_DELETE_MSG_S.getTag(), "isDelete|messageId|messageUId", Boolean.valueOf(recallCommandMessage.isDelete()), iArr, recallCommandMessage.getMessageUId());
                                        msg.setMessagePushConfig(message.getMessagePushConfig());
                                        RongCoreClientImpl.this.deleteMessages(iArr, new IRongCoreCallback.ResultCallback<Boolean>() { // from class: io.rong.imlib.RongCoreClientImpl.12.1
                                            @Override // io.rong.imlib.IRongCoreCallback.ResultCallback
                                            public void onSuccess(Boolean aBoolean) {
                                                RLog.i(RongCoreClientImpl.TAG, "deleteMessage success");
                                                if (RongCoreClientImpl.sOnRecallMessageListener != null) {
                                                    RongCoreClientImpl.sOnRecallMessageListener.onMessageRecalled(msg, null);
                                                }
                                            }

                                            @Override // io.rong.imlib.IRongCoreCallback.ResultCallback
                                            public void onError(IRongCoreEnum.CoreErrorCode e3) {
                                                RLog.e(RongCoreClientImpl.TAG, "deleteMessage when recall, error " + e3.code);
                                            }
                                        });
                                        return;
                                    }
                                    return;
                                }
                                if (msg == null) {
                                    return;
                                }
                                final RecallNotificationMessage recallNotificationMessage = new RecallNotificationMessage(message.getSenderUserId(), recallCommandMessage.getSentTime(), msg.getObjectName(), recallCommandMessage.isAdmin(), recallCommandMessage.isDelete());
                                msg.setMessagePushConfig(message.getMessagePushConfig());
                                msg.getReceivedStatus().setRead();
                                RongCoreClientImpl.this.doSetMessageReceivedStatusOnCurrentThread(msg.getMessageId(), msg.getReceivedStatus(), null);
                                if (recallCommandMessage.getUserInfo() != null) {
                                    recallNotificationMessage.setUserInfo(recallCommandMessage.getUserInfo());
                                }
                                if (recallCommandMessage.getExtra() != null) {
                                    recallNotificationMessage.setExtra(recallCommandMessage.getExtra());
                                }
                                if (msg.getContent() instanceof RecallNotificationMessage) {
                                    RecallNotificationMessage recallNotificationMessage2 = (RecallNotificationMessage) msg.getContent();
                                    if (recallNotificationMessage2.getRecallActionTime() > 0) {
                                        recallNotificationMessage.setRecallActionTime(recallNotificationMessage2.getRecallActionTime());
                                    }
                                    if (!TextUtils.isEmpty(recallNotificationMessage2.getRecallContent())) {
                                        recallNotificationMessage.setRecallContent(recallNotificationMessage2.getRecallContent());
                                    }
                                    if (recallNotificationMessage2.getOriginalMessageContent() != null) {
                                        recallNotificationMessage.setOriginalMessageContent(recallNotificationMessage2.getOriginalMessageContent());
                                    }
                                } else {
                                    recallNotificationMessage.setOriginalMessageContent(msg.getContent());
                                }
                                final String str = "RC:RcNtf";
                                try {
                                    RongCoreClientImpl.this.provider.getService().setMessageContent(msg.getMessageId(), recallNotificationMessage.encode(), "RC:RcNtf", "");
                                    final IRongCoreListener.OnRecallMessageListener onRecallMessageListener = RongCoreClientImpl.sOnRecallMessageListener;
                                    if (onRecallMessageListener == null) {
                                        return;
                                    }
                                    RongCoreClientImpl.this.runOnUiThreadSafety(new Runnable() { // from class: io.rong.imlib.RongCoreClientImpl.12.2
                                        @Override // java.lang.Runnable
                                        public void run() {
                                            if (onRecallMessageListener != null) {
                                                msg.setObjectName(str);
                                                msg.setContent(recallNotificationMessage);
                                                onRecallMessageListener.onMessageRecalled(msg, recallNotificationMessage);
                                            }
                                        }
                                    });
                                } catch (Exception e3) {
                                    RLog.e(RongCoreClientImpl.TAG, "handleCmdMessages", e3);
                                }
                            }
                        }

                        @Override // io.rong.imlib.IRongCoreCallback.ResultCallback
                        public void onError(IRongCoreEnum.CoreErrorCode code) {
                            RLog.e(RongCoreClientImpl.TAG, "recall message received, but getMessageByUid failed");
                        }
                    });
                    return true;
                }
                if (message.getContent() instanceof BlockMessage) {
                    runOnUiThreadSafety(new Runnable() { // from class: io.rong.imlib.RongCoreClientImpl.13
                        @Override // java.lang.Runnable
                        public void run() {
                            if (RongCoreClientImpl.this.mMessageBlockListener != null) {
                                BlockMessage blockMessage = (BlockMessage) message.getContent();
                                RongCoreClientImpl.this.mMessageBlockListener.onMessageBlock(BlockedMessageInfo.obtain(message.getConversationType(), message.getTargetId(), blockMessage.getBlockMsgUId(), blockMessage.getInterceptType(), message.getChannelId(), blockMessage.getExtra(), blockMessage.getSourceType(), blockMessage.getSourceContent()));
                            }
                        }
                    });
                    return true;
                }
                if (message.getContent() instanceof DestructionCmdMessage) {
                    Iterator<String> it = ((DestructionCmdMessage) message.getContent()).getBurnMessageUIds().iterator();
                    while (it.hasNext()) {
                        getMessageByUid(it.next(), new IRongCoreCallback.ResultCallback<Message>() { // from class: io.rong.imlib.RongCoreClientImpl.14
                            @Override // io.rong.imlib.IRongCoreCallback.ResultCallback
                            public void onError(IRongCoreEnum.CoreErrorCode e3) {
                            }

                            @Override // io.rong.imlib.IRongCoreCallback.ResultCallback
                            public void onSuccess(Message msg) {
                                if (msg != null) {
                                    RongCoreClientImpl.this.setMessageReadTime(msg.getMessageId(), message.getSentTime(), null);
                                    msg.setReadTime(message.getSentTime());
                                    RongCoreClientImpl.getInstanceForInterior().deleteRemoteMessages(msg.getConversationType(), msg.getTargetId(), new Message[]{msg}, null);
                                    RongCoreClientImpl.getInstanceForInterior().deleteMessages(new int[]{msg.getMessageId()}, null);
                                    if (RongCoreClientImpl.this.mOnReceiveDestructionMessageListener != null) {
                                        RongCoreClientImpl.this.mOnReceiveDestructionMessageListener.onReceive(msg);
                                    }
                                }
                            }
                        });
                    }
                    return true;
                }
                return this.mCmdObjectNameList.contains(message.getObjectName());
            }
        }
        return true;
    }

    /* renamed from: io.rong.imlib.RongCoreClientImpl$133, reason: invalid class name */
    static /* synthetic */ class AnonymousClass133 {
        static final /* synthetic */ int[] $SwitchMap$io$rong$imlib$IRongCoreEnum$ProcessModeEnum;
        static final /* synthetic */ int[] $SwitchMap$io$rong$imlib$ReadReceiptV2Manager$GroupReadReceiptVersion;

        static {
            int[] iArr = new int[ReadReceiptV2Manager.GroupReadReceiptVersion.values().length];
            $SwitchMap$io$rong$imlib$ReadReceiptV2Manager$GroupReadReceiptVersion = iArr;
            try {
                iArr[ReadReceiptV2Manager.GroupReadReceiptVersion.GROUP_READ_RECEIPT_V1.ordinal()] = 1;
            } catch (NoSuchFieldError unused) {
            }
            try {
                $SwitchMap$io$rong$imlib$ReadReceiptV2Manager$GroupReadReceiptVersion[ReadReceiptV2Manager.GroupReadReceiptVersion.GROUP_READ_RECEIPT_V2.ordinal()] = 2;
            } catch (NoSuchFieldError unused2) {
            }
            try {
                $SwitchMap$io$rong$imlib$ReadReceiptV2Manager$GroupReadReceiptVersion[ReadReceiptV2Manager.GroupReadReceiptVersion.GROUP_READ_RECEIPT_V4.ordinal()] = 3;
            } catch (NoSuchFieldError unused3) {
            }
            int[] iArr2 = new int[IRongCoreEnum.ProcessModeEnum.values().length];
            $SwitchMap$io$rong$imlib$IRongCoreEnum$ProcessModeEnum = iArr2;
            try {
                iArr2[IRongCoreEnum.ProcessModeEnum.MULTI.ordinal()] = 1;
            } catch (NoSuchFieldError unused4) {
            }
            try {
                $SwitchMap$io$rong$imlib$IRongCoreEnum$ProcessModeEnum[IRongCoreEnum.ProcessModeEnum.SINGLE.ordinal()] = 2;
            } catch (NoSuchFieldError unused5) {
            }
        }
    }

    @Override // io.rong.imlib.RongCoreClient
    @TrackPoint(tag = FwLog.DataBuriedTag.A_GET_PUSH_CONTENT_SHOW_STATUS)
    public void getPushContentShowStatus(final IRongCoreCallback.ResultCallback<Boolean> callback) {
        final IRongCoreCallback.ResultCallback resultCallbackAdapter = DataBuriedHelper.adapter((IRongCoreCallback.ResultCallback) callback, FwLog.DataBuriedTag.A_GET_PUSH_CONTENT_SHOW_STATUS, "io.rong.imlib.RongCoreClientImpl", "getPushContentShowStatus", (Boolean) false, (Map<String, Object>) new HashMap(), (Boolean) false);
        if (resultCallbackAdapter == null) {
            RLog.e(TAG, "getPushContentShowStatus callback is null");
        } else {
            runOnWorkThreadForIpc(new IIpcAction() { // from class: io.rong.imlib.RongCoreClientImpl.15
                @Override // io.rong.imlib.IIpcAction
                public void onAction(IHandler iHandler) throws Exception {
                    iHandler.getPushSetting(PushSettings.PUSH_SETTINGS_SHOW_CONTENT.getValue(), new IStringCallback.Stub() { // from class: io.rong.imlib.RongCoreClientImpl.15.1
                        @Override // io.rong.imlib.IStringCallback
                        public void onComplete(String string) throws RemoteException {
                            resultCallbackAdapter.onCallback(Boolean.valueOf(TextUtils.equals(string, PushStatus.STATUS_ON.getValue())));
                        }

                        @Override // io.rong.imlib.IStringCallback
                        public void onFailure(int coreErrorCode) throws RemoteException {
                            resultCallbackAdapter.onFail(IRongCoreEnum.CoreErrorCode.valueOf(coreErrorCode));
                        }
                    });
                }

                @Override // io.rong.imlib.IIpcAction
                public void onIpcError(IRongCoreEnum.CoreErrorCode errorCode) {
                    resultCallbackAdapter.onFail(errorCode);
                    RLog.e(RongCoreClientImpl.TAG, "getPushContentShowStatus error:" + errorCode);
                }
            });
        }
    }

    private void handleReadReceiptMessage(final Message message, boolean offline) {
        if (message.getMessageDirection().equals(Message.MessageDirection.SEND)) {
            IRongCoreListener.SyncConversationReadStatusListener syncConversationReadStatusListener = this.mSyncConversationReadStatusListener;
            if (syncConversationReadStatusListener != null) {
                syncConversationReadStatusListener.onSyncConversationReadStatus(message.getConversationType(), message.getTargetId());
            }
            if (ChannelClientImpl.mConversationChannelSyncConversationReadStatusListener != null) {
                ChannelClientImpl.mConversationChannelSyncConversationReadStatusListener.onSyncConversationReadStatus(message, offline);
                return;
            }
            return;
        }
        IRongCoreListener.ReadReceiptListener readReceiptListener = this.sReadReceiptListener;
        if (readReceiptListener != null) {
            readReceiptListener.onReadReceiptReceived(message);
        }
    }

    private void handleReadReceiptRequestMessage(final Message message) {
        if (message.getConversationType().equals(Conversation.ConversationType.GROUP) || message.getConversationType().equals(Conversation.ConversationType.DISCUSSION)) {
            ReadReceiptRequestMessage readReceiptRequestMessage = (ReadReceiptRequestMessage) message.getContent();
            try {
                Message messageByUid = this.provider.getService().getMessageByUid(readReceiptRequestMessage.getMessageUId());
                if (messageByUid != null) {
                    ReadReceiptInfo readReceiptInfo = messageByUid.getReadReceiptInfo();
                    if (readReceiptInfo == null) {
                        readReceiptInfo = new ReadReceiptInfo();
                        messageByUid.setReadReceiptInfo(readReceiptInfo);
                    }
                    readReceiptInfo.setIsReadReceiptMessage(true);
                    readReceiptInfo.setHasRespond(false);
                    this.provider.getService().updateReadReceiptRequestInfo(readReceiptRequestMessage.getMessageUId(), readReceiptInfo.toJSON().toString());
                    if (this.sReadReceiptListener == null || !TextUtils.isEmpty(messageByUid.getChannelId())) {
                        return;
                    }
                    this.sReadReceiptListener.onMessageReceiptRequest(message.getConversationType(), message.getTargetId(), readReceiptRequestMessage.getMessageUId());
                }
            } catch (Exception e) {
                RLog.e(TAG, "handleCmdMessages", e);
            }
        }
    }

    private void handleReadReceiptResponseMessage(Message message) {
        if (message.getMessageDirection().equals(Message.MessageDirection.SEND)) {
            return;
        }
        if (message.getConversationType().equals(Conversation.ConversationType.GROUP) || message.getConversationType().equals(Conversation.ConversationType.DISCUSSION)) {
            ArrayList<String> messageUIdListBySenderId = ((ReadReceiptResponseMessage) message.getContent()).getMessageUIdListBySenderId(getCurrentUserId());
            String senderUserId = message.getSenderUserId();
            if (messageUIdListBySenderId != null) {
                Iterator<String> it = messageUIdListBySenderId.iterator();
                while (it.hasNext()) {
                    String next = it.next();
                    try {
                        Message messageByUid = this.provider.getService().getMessageByUid(next);
                        if (messageByUid != null) {
                            ReadReceiptInfo readReceiptInfo = messageByUid.getReadReceiptInfo();
                            if (readReceiptInfo == null) {
                                readReceiptInfo = new ReadReceiptInfo();
                                messageByUid.setReadReceiptInfo(readReceiptInfo);
                            }
                            readReceiptInfo.setIsReadReceiptMessage(true);
                            HashMap<String, Long> respondUserIdList = readReceiptInfo.getRespondUserIdList();
                            if (respondUserIdList == null) {
                                respondUserIdList = new HashMap<>();
                                readReceiptInfo.setRespondUserIdList(respondUserIdList);
                            }
                            respondUserIdList.put(senderUserId, Long.valueOf(message.getSentTime()));
                            this.provider.getService().updateReadReceiptRequestInfo(next, readReceiptInfo.toJSON().toString());
                            if (this.sReadReceiptListener != null && TextUtils.isEmpty(messageByUid.getChannelId())) {
                                this.sReadReceiptListener.onMessageReceiptResponse(message.getConversationType(), message.getTargetId(), next, respondUserIdList);
                            }
                        }
                    } catch (Exception e) {
                        RLog.e(TAG, "#handleCmdMessages", e);
                    }
                }
            }
        }
    }

    @Override // io.rong.imlib.RongCoreClient
    public String getCurrentUserId() {
        try {
            if (TextUtils.isEmpty(SingletonHolder.sInstance.mCurrentUserId) && this.provider.getService() != null) {
                SingletonHolder.sInstance.mCurrentUserId = this.provider.getService().getCurrentUserId();
            }
        } catch (Exception e) {
            RLog.e(TAG, "getCurrentUserId", e);
        }
        if (SingletonHolder.sInstance.mCurrentUserId == null) {
            RLog.w(TAG, "ipc process does not created");
            Context context = this.mContext;
            if (context != null) {
                SharedPreferences sharedPreferences = SharedPreferencesUtils.get(context, RongLibConst.SP_STATISTICS, 0);
                if (sharedPreferences != null) {
                    SingletonHolder.sInstance.mCurrentUserId = sharedPreferences.getString("userId", "");
                }
            } else {
                SingletonHolder.sInstance.mCurrentUserId = null;
            }
        }
        return SingletonHolder.sInstance.mCurrentUserId;
    }

    @Override // io.rong.imlib.RongCoreClient
    public void getMessageByUid(final String uid, final IRongCoreCallback.ResultCallback<Message> callback) {
        if (LibParamsVerify.checkInvalid(LibParamsVerify.checkInit(), callback)) {
            return;
        }
        ChannelClient.getInstance().getMessageByUid(uid, new IRongCoreCallback.ResultCallback<Message>() { // from class: io.rong.imlib.RongCoreClientImpl.16
            @Override // io.rong.imlib.IRongCoreCallback.ResultCallback
            public void onSuccess(Message message) {
                IRongCoreCallback.ResultCallback resultCallback = callback;
                if (resultCallback != null) {
                    resultCallback.onSuccess(message);
                }
            }

            @Override // io.rong.imlib.IRongCoreCallback.ResultCallback
            public void onError(IRongCoreEnum.CoreErrorCode e) {
                IRongCoreCallback.ResultCallback resultCallback = callback;
                if (resultCallback != null) {
                    resultCallback.onFail(e);
                }
            }
        });
    }

    @Override // io.rong.imlib.RongCoreClient
    @TrackPoint(tag = FwLog.DataBuriedTag.A_DELETE_MSGS)
    public void deleteMessages(final int[] messageIds, final IRongCoreCallback.ResultCallback<Boolean> callback) {
        HashMap map = new HashMap();
        map.put("messageIds", messageIds);
        final IRongCoreCallback.ResultCallback<Boolean> resultCallbackAdapter = DataBuriedHelper.adapter((IRongCoreCallback.ResultCallback) callback, FwLog.DataBuriedTag.A_DELETE_MSGS, "io.rong.imlib.RongCoreClientImpl", "deleteMessages", (Boolean) false, (Map<String, Object>) map, (Boolean) true);
        if (!LibParamsVerify.checkInvalid(LibParamsVerify.checkInit(), resultCallbackAdapter) && isMessageIdValid(messageIds, resultCallbackAdapter)) {
            runOnWorkThreadForIpc(new IIpcAction() { // from class: io.rong.imlib.RongCoreClientImpl.17
                @Override // io.rong.imlib.IIpcAction
                public void onAction(IHandler iHandler) throws Exception {
                    boolean zDeleteMessage = iHandler.deleteMessage(messageIds);
                    IRongCoreCallback.ResultCallback resultCallback = resultCallbackAdapter;
                    if (resultCallback != null) {
                        resultCallback.onCallback(Boolean.valueOf(zDeleteMessage));
                    }
                }

                @Override // io.rong.imlib.IIpcAction
                public void onIpcError(IRongCoreEnum.CoreErrorCode errorCode) {
                    RLog.e(RongCoreClientImpl.TAG, "deleteMessages" + errorCode);
                    RongCoreClientImpl.this.ipcDisconnectBooleanCallback(resultCallbackAdapter);
                }
            });
        }
    }

    /* JADX INFO: Access modifiers changed from: private */
    public void ipcDisconnectBooleanCallback(IRongCoreCallback.ResultCallback<Boolean> callback) {
        if (callback != null) {
            callback.onFail(IRongCoreEnum.CoreErrorCode.IPC_DISCONNECT);
        }
    }

    private void messageIdInvalidCallback(IRongCoreCallback.ResultCallback<Boolean> callback) {
        if (callback != null) {
            callback.onFail(IRongCoreEnum.CoreErrorCode.RC_INVALID_PARAMETER_MESSAGE_ID);
        }
    }

    private boolean isMessageIdValid(int[] messageIds, IRongCoreCallback.ResultCallback<Boolean> callback) {
        if (messageIds != null && messageIds.length != 0) {
            return true;
        }
        RLog.e(TAG, "the messageIds is null!");
        if (callback == null) {
            return false;
        }
        callback.onFail(IRongCoreEnum.CoreErrorCode.RC_INVALID_PARAMETER_MESSAGE_ARRAY);
        return false;
    }

    @Override // io.rong.imlib.RongCoreClient
    @TrackPoint(tag = FwLog.DataBuriedTag.A_SET_MSG_RECEIVED_STATUS)
    public void setMessageReceivedStatus(final int messageId, final Message.ReceivedStatus receivedStatus, final IRongCoreCallback.ResultCallback<Boolean> callback) {
        HashMap map = new HashMap();
        map.put("messageId", Integer.valueOf(messageId));
        map.put("receivedStatus", receivedStatus);
        final IRongCoreCallback.ResultCallback resultCallbackAdapter = DataBuriedHelper.adapter((IRongCoreCallback.ResultCallback) callback, FwLog.DataBuriedTag.A_SET_MSG_RECEIVED_STATUS, "io.rong.imlib.RongCoreClientImpl", "setMessageReceivedStatus", (Boolean) false, (Map<String, Object>) map, (Boolean) true);
        if (LibParamsVerify.checkInvalid(LibParamsVerify.checkInit(), resultCallbackAdapter)) {
            return;
        }
        ExecutorFactory.getInstance().getWorkExecutor().execute(new Runnable() { // from class: io.rong.imlib.RongCoreClientImpl.18
            @Override // java.lang.Runnable
            public void run() {
                RongCoreClientImpl.this.doSetMessageReceivedStatusOnCurrentThread(messageId, receivedStatus, resultCallbackAdapter);
            }
        });
    }

    /* JADX INFO: Access modifiers changed from: private */
    public void doSetMessageReceivedStatusOnCurrentThread(final int messageId, final Message.ReceivedStatus receivedStatus, final IRongCoreCallback.ResultCallback<Boolean> callback) {
        if (isSetMessageReceivedStatusParaInvalid(messageId, receivedStatus, callback)) {
            return;
        }
        runOnCurrentThreadForIpc(new IIpcAction() { // from class: io.rong.imlib.RongCoreClientImpl.19
            @Override // io.rong.imlib.IIpcAction
            public void onAction(IHandler iHandler) throws Exception {
                boolean messageReceivedStatus = iHandler.setMessageReceivedStatus(messageId, receivedStatus.getFlag());
                IRongCoreCallback.ResultCallback resultCallback = callback;
                if (resultCallback != null) {
                    resultCallback.onCallback(Boolean.valueOf(messageReceivedStatus));
                }
            }

            @Override // io.rong.imlib.IIpcAction
            public void onIpcError(IRongCoreEnum.CoreErrorCode errorCode) {
                RLog.e(RongCoreClientImpl.TAG, "setMessageReceivedStatus" + errorCode);
                RongCoreClientImpl.this.ipcDisconnectBooleanCallback(callback);
            }
        });
    }

    private boolean isSetMessageReceivedStatusParaInvalid(int messageId, Message.ReceivedStatus receivedStatus, IRongCoreCallback.ResultCallback<Boolean> callback) {
        if (messageId <= 0) {
            RLog.e(TAG, "Error.messageid is less than 0!");
            messageIdInvalidCallback(callback);
            return true;
        }
        if (receivedStatus != null) {
            return false;
        }
        RLog.e(TAG, "receivedStatus is null !");
        if (callback != null) {
            callback.onError(IRongCoreEnum.CoreErrorCode.RC_INVALID_PARAMETER_RECEIVED_STATUS);
        }
        return true;
    }

    @Override // io.rong.imlib.RongCoreClient
    @TrackPoint(tag = FwLog.DataBuriedTag.A_SET_MSG_READ_TIME)
    public void setMessageReadTime(final long messageId, final long timestamp, final IRongCoreCallback.OperationCallback callback) {
        HashMap map = new HashMap();
        map.put("messageId", Long.valueOf(messageId));
        map.put("timestamp", Long.valueOf(timestamp));
        final IRongCoreCallback.OperationCallback operationCallbackAdapter = DataBuriedHelper.adapter(callback, FwLog.DataBuriedTag.A_SET_MSG_READ_TIME, "io.rong.imlib.RongCoreClientImpl", "setMessageReadTime", (Boolean) false, (Map<String, Object>) map, (Boolean) true);
        if (LibParamsVerify.checkInvalid(LibParamsVerify.checkInit(), operationCallbackAdapter) || setMessageReadTimeParaInvalid(messageId, timestamp, operationCallbackAdapter)) {
            return;
        }
        runOnWorkThreadForIpc(new IIpcAction() { // from class: io.rong.imlib.RongCoreClientImpl.20
            @Override // io.rong.imlib.IIpcAction
            public void onAction(IHandler iHandler) throws Exception {
                iHandler.setMessageReadTime(messageId, timestamp, new ChannelClientImpl.BooleanCallback(operationCallbackAdapter, IRongCoreEnum.CoreErrorCode.SET_MESSAGE_READ_TIME_ERROR));
            }

            @Override // io.rong.imlib.IIpcAction
            public void onIpcError(IRongCoreEnum.CoreErrorCode errorCode) {
                RLog.e(RongCoreClientImpl.TAG, "setMessageReadTime" + errorCode);
                RongCoreClientImpl.this.ipcDisconnectCallback(operationCallbackAdapter);
            }
        });
    }

    /* JADX INFO: Access modifiers changed from: private */
    public void ipcDisconnectCallback(IRongCoreCallback.OperationCallback callback) {
        if (callback != null) {
            callback.onFail(IRongCoreEnum.CoreErrorCode.IPC_DISCONNECT);
        }
    }

    private boolean setMessageReadTimeParaInvalid(long messageId, long timestamp, IRongCoreCallback.OperationCallback callback) {
        if (messageId <= 0) {
            RLog.e(TAG, "messageId is 0 or less than 0!");
            if (callback != null) {
                callback.onFail(IRongCoreEnum.CoreErrorCode.RC_INVALID_PARAMETER_MESSAGE_ID);
            }
            return true;
        }
        if (timestamp >= 0) {
            return false;
        }
        RLog.e(TAG, "timestamp is not valid!");
        if (callback != null) {
            callback.onFail(IRongCoreEnum.CoreErrorCode.RC_INVALID_PARAMETER_TIMESTAMP);
        }
        return true;
    }

    @Override // io.rong.imlib.RongCoreClient
    public IRongCoreListener.ConnectionStatusListener.ConnectionStatus getCurrentConnectionStatus() {
        return this.mConnectionStatus;
    }

    private void initCmdMsgType() {
        try {
            this.mCmdObjectNameList.add(((MessageTag) ReadReceiptMessage.class.getAnnotation(MessageTag.class)).value());
            this.mCmdObjectNameList.add(((MessageTag) ReadReceiptRequestMessage.class.getAnnotation(MessageTag.class)).value());
            this.mCmdObjectNameList.add(((MessageTag) ReadReceiptResponseMessage.class.getAnnotation(MessageTag.class)).value());
            this.mCmdObjectNameList.add(((MessageTag) TypingStatusMessage.class.getAnnotation(MessageTag.class)).value());
            this.mCmdObjectNameList.add(((MessageTag) RecallCommandMessage.class.getAnnotation(MessageTag.class)).value());
            this.mCmdObjectNameList.add(((MessageTag) SyncReadStatusMessage.class.getAnnotation(MessageTag.class)).value());
            this.mCmdObjectNameList.add(((MessageTag) LogCmdMessage.class.getAnnotation(MessageTag.class)).value());
            this.mCmdObjectNameList.add(((MessageTag) QueryUidMessage.class.getAnnotation(MessageTag.class)).value());
            this.mCmdObjectNameList.add(((MessageTag) QueryContentMessage.class.getAnnotation(MessageTag.class)).value());
            this.mCmdObjectNameList.add(((MessageTag) MessageExpansionMessage.class.getAnnotation(MessageTag.class)).value());
            this.mCmdObjectNameList.add(((MessageTag) GroupReadReceiptV2Message.class.getAnnotation(MessageTag.class)).value());
            this.mCmdObjectNameList.add(((MessageTag) ReadReceiptV4Message.class.getAnnotation(MessageTag.class)).value());
            this.mCmdObjectNameList.add(((MessageTag) BlockMessage.class.getAnnotation(MessageTag.class)).value());
            this.mCmdObjectNameList.add(((MessageTag) DeliverMessage.class.getAnnotation(MessageTag.class)).value());
            this.mCmdObjectNameList.add(((MessageTag) GroupDeliverReportMessage.class.getAnnotation(MessageTag.class)).value());
            List<Class<? extends MessageContent>> cmdMessageContentList = this.imLibExtensionModuleManager.getCmdMessageContentList();
            if (cmdMessageContentList != null) {
                Iterator<Class<? extends MessageContent>> it = cmdMessageContentList.iterator();
                while (it.hasNext()) {
                    this.mCmdObjectNameList.add(((MessageTag) it.next().getAnnotation(MessageTag.class)).value());
                }
            }
        } catch (ArrayIndexOutOfBoundsException e) {
            RLog.e(TAG, "Exception when register command messages. e:" + e.getMessage());
        } catch (IncompatibleClassChangeError e2) {
            RLog.e(TAG, "error when register command message. error message:" + e2.getMessage());
        }
    }

    private void initDeleteMessageType() {
        try {
            this.mDeleteObjectNameList.add(((MessageTag) ReadReceiptMessage.class.getAnnotation(MessageTag.class)).value());
            this.mDeleteObjectNameList.add(((MessageTag) SyncReadStatusMessage.class.getAnnotation(MessageTag.class)).value());
        } catch (ArrayIndexOutOfBoundsException e) {
            RLog.e(TAG, "Exception when register deleted messages. e:" + e.getMessage());
        }
    }

    /* JADX INFO: Access modifiers changed from: private */
    public void registerReconnectIntentFilter() {
        try {
            IntentFilter intentFilter = new IntentFilter();
            intentFilter.addAction("android.net.conn.CONNECTIVITY_CHANGE");
            intentFilter.addAction("android.intent.action.USER_PRESENT");
            SystemUtils.registerReceiverCompat(this.mContext, this.mConnectChangeReceiver, intentFilter);
        } catch (Exception e) {
            RLog.e(TAG, "registerReconnectIntentFilter failed: " + e.getMessage());
        }
    }

    /* JADX INFO: Access modifiers changed from: private */
    public void initStatistics(Context context, String appKey) {
        if (Statistics.sharedInstance().isInitialized()) {
            return;
        }
        Statistics.sharedInstance().init(context, mInitOption, appKey, DeviceUtils.getDeviceId(context));
        SharedPreferences sharedPreferences = SharedPreferencesUtils.get(context, RongLibConst.SP_STATISTICS, 0);
        if (sharedPreferences != null) {
            sharedPreferences.edit().putString("appKey", this.mAppKey).apply();
        }
        Statistics.sharedInstance().setLoggingEnabled(false);
        Statistics.sharedInstance().onStart();
    }

    /* JADX INFO: Access modifiers changed from: private */
    public void onAppBackgroundChanged(boolean inForeground) {
        FwLog.write(4, 0, FwLog.LogTag.L_APP_STATE_S.getTag(), DownloadService.KEY_FOREGROUND, Boolean.valueOf(inForeground));
        isInForeground = inForeground;
        runOnWorkThreadForIpc(new IIpcAction() { // from class: io.rong.imlib.RongCoreClientImpl.21
            @Override // io.rong.imlib.IIpcAction
            public void onAction(IHandler iHandler) throws Exception {
                iHandler.notifyAppBackgroundChanged(!RongCoreClientImpl.isInForeground);
            }

            @Override // io.rong.imlib.IIpcAction
            public void onIpcError(IRongCoreEnum.CoreErrorCode errorCode) {
                if (RongCoreClientImpl.isInForeground) {
                    RLog.e(RongCoreClientImpl.TAG, "rebind RongService: " + RongCoreClientImpl.this.mConnectionStatus);
                    RongCoreClientImpl.this.initBindService();
                }
            }
        });
    }

    private boolean isValidInit(Context context, String appKey, Boolean isMainProcess) {
        if (context == null) {
            RLog.d(TAG, "Can't init SDK with null context!");
            return false;
        }
        SystemUtils.setApplicationContext(context);
        if (isMainProcess == null) {
            if (SystemUtils.isMainProcess(context)) {
                return true;
            }
            RLog.d(TAG, "don't need init in non-main process!");
            return false;
        }
        if (!Boolean.FALSE.equals(isMainProcess)) {
            return true;
        }
        RLog.d(TAG, "don't need init in non-main process! isMainProcess false");
        return false;
    }

    private boolean setAppKey(Context context, String appKey) {
        if (TextUtils.isEmpty(appKey)) {
            RLog.d(TAG, "use SDK appKey!");
            appKey = getManifestAppKey(context);
        }
        if (!SystemUtils.isValidAppKey(appKey)) {
            RLog.i(TAG, "Can't init with invalid appKey!");
            return false;
        }
        if (!TextUtils.isEmpty(this.mAppKey) && !TextUtils.isEmpty(appKey) && !this.mAppKey.equals(appKey)) {
            clearLastAppKeyCache(context, appKey);
        }
        if (!TextUtils.isEmpty(this.mAppKey) && this.mAppKey.equals(appKey)) {
            RLog.i(TAG, "The SDK has been initialized");
            return false;
        }
        this.mAppKey = appKey;
        return true;
    }

    private void clearLastAppKeyCache(Context context, String newAppKey) {
        switchAppKey(newAppKey);
        PushCacheHelper.getInstance().clearAll(context);
    }

    private String getManifestAppKey(Context context) {
        try {
            return context.getPackageManager().getApplicationInfo(context.getPackageName(), 128).metaData.getString("RONG_CLOUD_APP_KEY");
        } catch (Exception e) {
            RLog.d("no appkey found!", e.getMessage());
            return "";
        }
    }

    private void initSDKTypeWhiteArray() {
        this.sdkTypeWhiteArray.clear();
        this.sdkTypeWhiteArray.add("imkit");
        this.sdkTypeWhiteArray.add("imlib");
        this.sdkTypeWhiteArray.add("rtclib");
        this.sdkTypeWhiteArray.add("calllib");
        this.sdkTypeWhiteArray.add("callkit");
        this.sdkTypeWhiteArray.add("player");
        this.sdkTypeWhiteArray.add("facebeautifier");
        this.sdkTypeWhiteArray.add("voicebeautifier");
        this.sdkTypeWhiteArray.add("callplus");
        this.sdkTypeWhiteArray.add("Global_IM_UIKit");
        this.sdkTypeWhiteArray.add("beautyflutter");
        this.sdkTypeWhiteArray.add("beautyuniapp");
        this.sdkTypeWhiteArray.add("calluniapp");
        this.sdkTypeWhiteArray.add("imflutter");
        this.sdkTypeWhiteArray.add("imuniapp");
        this.sdkTypeWhiteArray.add("imwrapperflutter");
        this.sdkTypeWhiteArray.add("imwrapperuni");
        this.sdkTypeWhiteArray.add("imwrapperunity");
        this.sdkTypeWhiteArray.add("pushuniapp");
        this.sdkTypeWhiteArray.add("rtcuniapp");
        this.sdkTypeWhiteArray.add("rtcwrapperflutter");
        this.sdkTypeWhiteArray.add("callreactnative");
        this.sdkTypeWhiteArray.add("imwrapperrn");
        this.sdkTypeWhiteArray.add("rtcwrapperrn");
        this.sdkTypeWhiteArray.add("callpluswrapper");
        this.sdkTypeWhiteArray.add("fubeautifier");
    }

    void initSDK(final Context context, final String appKey, final InitOption option) {
        RLog.d(TAG, "initSDK: option = " + option);
        if (context != null) {
            this.mContext = context.getApplicationContext();
            InitLogManager.getInstance().init(this.mContext);
        }
        initSDKTypeWhiteArray();
        if (!isValidInit(context, appKey, option.isMainProcess())) {
            RLog.d(TAG, "Illegal init, return directly.");
            return;
        }
        if (!setAppKey(context, appKey)) {
            RLog.d(TAG, "Set new appKey failed.");
            return;
        }
        if (option != null) {
            mInitOption = option;
        }
        Thread.setDefaultUncaughtExceptionHandler(new RongUncaughtExceptionHandler());
        this.mIsBackupCorruptedDb = option.isBackupCorruptedDb();
        updateInitOptionForServers();
        ((Application) this.mContext).registerActivityLifecycleCallbacks(this.activityLifecycleCallbacks);
        RCConfiguration.getInstance().init(context);
        this.imLibExtensionModuleManager.loadAllIMLibExtensionModules();
        this.imLibExtensionModuleManager.onCreate(context, this.mAppKey);
        ExecutorFactory.getInstance().getWorkExecutor().execute(new Runnable() { // from class: io.rong.imlib.RongCoreClientImpl.22
            @Override // java.lang.Runnable
            public void run() {
                RongCoreClientImpl.this.initSDKMessageTypes();
                RongCoreClientImpl.this.initProcessMode(appKey);
                RongCoreClientImpl.this.initBindService();
                RongCoreClientImpl.this.registerReconnectIntentFilter();
                RongCoreClientImpl rongCoreClientImpl = RongCoreClientImpl.this;
                rongCoreClientImpl.initStatistics(context, rongCoreClientImpl.mAppKey);
                RongPushClient.init(context, RongCoreClientImpl.this.mAppKey, RongCoreClientImpl.mInitOption, option.isEnablePush());
                RongCoreClientImpl.this.initWithMetaData();
                SharedPreferencesUtils.init(RongCoreClientImpl.this.mContext);
                TypingMessageManager.getInstance().init(context);
                FwLog.write(4, 0, FwLog.LogTag.A_INIT_O.getTag(), "appkey|platform|model|sdk", RongCoreClientImpl.this.mAppKey, "Android-" + Build.VERSION.SDK_INT, Build.MODEL, RongCoreClient.getVersion());
            }
        });
    }

    private void updateInitOptionForServers() {
        String str = mManualNaviServer;
        if (str != null) {
            mInitOption.setNaviServer(str);
        }
        String str2 = mManualFileServer;
        if (str2 != null) {
            mInitOption.setFileServer(str2);
        }
        String str3 = mManualStatisticServer;
        if (str3 != null) {
            mInitOption.setStatisticServer(str3);
        }
    }

    /* JADX INFO: Access modifiers changed from: private */
    public void initSDKMessageTypes() {
        ArrayList<Class> arrayList = new ArrayList();
        arrayList.add(TextMessage.class);
        arrayList.add(ReferenceMessage.class);
        arrayList.add(VoiceMessage.class);
        arrayList.add(HQVoiceMessage.class);
        arrayList.add(ImageMessage.class);
        arrayList.add(GIFMessage.class);
        arrayList.add(CommandNotificationMessage.class);
        arrayList.add(ContactNotificationMessage.class);
        arrayList.add(RichContentMessage.class);
        arrayList.add(ProfileNotificationMessage.class);
        arrayList.add(HandshakeMessage.class);
        arrayList.add(InformationNotificationMessage.class);
        arrayList.add(SuspendMessage.class);
        arrayList.add(ReadReceiptMessage.class);
        arrayList.add(CommandMessage.class);
        arrayList.add(TypingStatusMessage.class);
        arrayList.add(RecallCommandMessage.class);
        arrayList.add(RecallNotificationMessage.class);
        arrayList.add(ReadReceiptRequestMessage.class);
        arrayList.add(ReadReceiptResponseMessage.class);
        arrayList.add(SyncReadStatusMessage.class);
        arrayList.add(GroupNotificationMessage.class);
        arrayList.add(FileMessage.class);
        arrayList.add(HistoryDividerMessage.class);
        arrayList.add(DestructionCmdMessage.class);
        arrayList.add(LogCmdMessage.class);
        arrayList.add(QueryUidMessage.class);
        arrayList.add(QueryContentMessage.class);
        arrayList.add(CloudInfoMessage.class);
        arrayList.add(MessageExpansionMessage.class);
        arrayList.add(GroupReadReceiptV2Message.class);
        arrayList.add(ReadReceiptV4Message.class);
        arrayList.add(BlockMessage.class);
        arrayList.add(DeliverMessage.class);
        arrayList.add(GroupDeliverReportMessage.class);
        arrayList.add(CombineV2Message.class);
        arrayList.add(StreamMessage.class);
        List<Class<? extends MessageContent>> messageContentList = this.imLibExtensionModuleManager.getMessageContentList();
        if (messageContentList != null) {
            arrayList.addAll(messageContentList);
        }
        for (Class cls : arrayList) {
            try {
                MessageTag messageTag = (MessageTag) cls.getAnnotation(MessageTag.class);
                if (messageTag != null && !TextUtils.isEmpty(messageTag.value())) {
                    this.mRegCache.put(cls.getCanonicalName(), messageTag.value());
                }
            } catch (Exception e) {
                RLog.e(TAG, "registerMessageType error:" + e);
            }
        }
        initCmdMsgType();
        initDeleteMessageType();
    }

    @Override // io.rong.imlib.RongCoreClient
    public Activity getTopForegroundActivity() {
        WeakReference<Activity> weakReference = this.topForegroundActivity;
        if (weakReference != null) {
            return weakReference.get();
        }
        return null;
    }

    @Override // io.rong.imlib.RongCoreClient
    public void logout() {
        disconnect(false);
        this.imLibExtensionModuleManager.onLogout();
    }

    @Override // io.rong.imlib.RongCoreClient
    public void logout(IRongCoreCallback.OperationCallback callback) {
        disconnect(false, callback);
        this.imLibExtensionModuleManager.onLogout();
    }

    @Override // io.rong.imlib.RongCoreClient
    public void disconnect() {
        disconnect(true);
    }

    @Override // io.rong.imlib.RongCoreClient
    public void disconnect(final boolean isReceivePush) {
        disconnect(isReceivePush, null);
    }

    private void disconnect(final boolean isReceivePush, final IRongCoreCallback.OperationCallback callback) {
        SharedPreferences sharedPreferences;
        FwLog.write(4, 0, FwLog.LogTag.A_DISCONNECT_O.getTag(), "push", Boolean.valueOf(isReceivePush));
        Context context = this.mContext;
        if (context != null && !isReceivePush && (sharedPreferences = SharedPreferencesUtils.get(context, RongLibConst.SP_STATISTICS, 0)) != null) {
            sharedPreferences.edit().putString("userId", "").apply();
        }
        ServiceProvider serviceProvider = this.provider;
        if (serviceProvider != null && serviceProvider.getService() == null) {
            this.mStatusListener.onConnectionStatusChange(IRongCoreListener.ConnectionStatusListener.ConnectionStatus.SIGN_OUT);
        } else {
            this.mConnectionStatus = IRongCoreListener.ConnectionStatusListener.ConnectionStatus.SIGN_OUT;
        }
        runOnWorkThreadOnly(new AnonymousClass23(isReceivePush, callback));
        clearToken();
    }

    /* renamed from: io.rong.imlib.RongCoreClientImpl$23, reason: invalid class name */
    class AnonymousClass23 implements Runnable {
        final /* synthetic */ IRongCoreCallback.OperationCallback val$callback;
        final /* synthetic */ boolean val$isReceivePush;

        AnonymousClass23(final boolean val$isReceivePush, final IRongCoreCallback.OperationCallback val$callback) {
            this.val$isReceivePush = val$isReceivePush;
            this.val$callback = val$callback;
        }

        @Override // java.lang.Runnable
        public void run() {
            RongCoreClientImpl.this.cancelAllDownloadMediaMessage(null);
            RongCoreClientImpl.this.runOnCurrentThreadForIpc(new IIpcAction() { // from class: io.rong.imlib.RongCoreClientImpl.23.1
                @Override // io.rong.imlib.IIpcAction
                public void onAction(IHandler iHandler) throws Exception {
                    iHandler.disconnect(AnonymousClass23.this.val$isReceivePush, new IOperationCallback.Stub() { // from class: io.rong.imlib.RongCoreClientImpl.23.1.1
                        @Override // io.rong.imlib.IOperationCallback
                        public void onComplete() throws RemoteException {
                            RongCoreClientImpl.this.imLibExtensionModuleManager.onDisconnect();
                            if (AnonymousClass23.this.val$callback != null) {
                                AnonymousClass23.this.val$callback.onSuccess();
                            }
                        }

                        @Override // io.rong.imlib.IOperationCallback
                        public void onFailure(int code) throws RemoteException {
                            if (AnonymousClass23.this.val$callback != null) {
                                AnonymousClass23.this.val$callback.onError(IRongCoreEnum.CoreErrorCode.valueOf(code));
                            }
                        }
                    });
                }

                @Override // io.rong.imlib.IIpcAction
                public void onIpcError(IRongCoreEnum.CoreErrorCode errorCode) {
                    RLog.e(RongCoreClientImpl.TAG, "disconnect " + errorCode);
                    RongCoreClientImpl.this.imLibExtensionModuleManager.onDisconnect();
                }
            });
        }
    }

    /* JADX INFO: Access modifiers changed from: private */
    public void cancelAllDownloadMediaMessage(final IRongCoreCallback.OperationCallback callback) {
        final IpcCallbackProxy ipcCallbackProxy = new IpcCallbackProxy(callback);
        runOnWorkThreadForIpc(new IIpcAction() { // from class: io.rong.imlib.RongCoreClientImpl.24
            @Override // io.rong.imlib.IIpcAction
            public void onAction(IHandler iHandler) throws Exception {
                RongCoreClientImpl.this.downloadMap.clear();
                iHandler.cancelAllDownloadMediaMessage(new IRongCoreCallback.DefaultOperationCallback((IpcCallbackProxy<IRongCoreCallback.OperationCallback>) ipcCallbackProxy));
            }

            /* JADX WARN: Multi-variable type inference failed */
            @Override // io.rong.imlib.IIpcAction
            public void onIpcError(IRongCoreEnum.CoreErrorCode errorCode) {
                if (ipcCallbackProxy.callback != 0) {
                    ((IRongCoreCallback.OperationCallback) ipcCallbackProxy.callback).onFail(IRongCoreEnum.CoreErrorCode.IPC_DISCONNECT);
                    ipcCallbackProxy.callback = null;
                }
            }
        });
    }

    private void clearToken() {
        RLog.d(TAG, "clear token");
        this.mOption.set(null);
        invalidTokenInfo.clear();
    }

    @Override // io.rong.imlib.RongCoreClient
    @TrackPoint(tag = FwLog.DataBuriedTag.A_GET_TOTAL_UNREAD_COUNT)
    public void getTotalUnreadCount(final IRongCoreCallback.ResultCallback<Integer> callback, final Conversation... conversations) {
        HashMap map = new HashMap();
        map.put("conversations", conversations);
        final IRongCoreCallback.ResultCallback resultCallbackAdapter = DataBuriedHelper.adapter((IRongCoreCallback.ResultCallback) callback, FwLog.DataBuriedTag.A_GET_TOTAL_UNREAD_COUNT, "io.rong.imlib.RongCoreClientImpl", "getTotalUnreadCount", (Boolean) false, (Map<String, Object>) map, (Boolean) false);
        if (resultCallbackAdapter == null) {
            RLog.e(TAG, "getTotalUnreadCount callback is null !");
            return;
        }
        if (LibParamsVerify.checkInvalid(LibParamsVerify.checkInit(), resultCallbackAdapter)) {
            return;
        }
        if (conversations == null) {
            RLog.e(TAG, "conversations can't be null !");
            resultCallbackAdapter.onFail(IRongCoreEnum.CoreErrorCode.RC_INVALID_PARAMETER_CONVERSATIONS);
            return;
        }
        for (Conversation conversation : conversations) {
            if (conversation == null) {
                RLog.e(TAG, "conversation can't be null !");
                resultCallbackAdapter.onFail(IRongCoreEnum.CoreErrorCode.RC_INVALID_PARAMETER_CONVERSATIONS);
                return;
            } else {
                if (LibParamsVerify.checkInvalid(LibParamsVerify.checkConversationType(conversation.getConversationType()), resultCallbackAdapter) || LibParamsVerify.checkInvalid(LibParamsVerify.checkTargetId(conversation.getTargetId()), resultCallbackAdapter)) {
                    return;
                }
            }
        }
        runOnWorkThreadForIpc(new IIpcAction() { // from class: io.rong.imlib.RongCoreClientImpl.25
            @Override // io.rong.imlib.IIpcAction
            public void onAction(IHandler iHandler) throws Exception {
                iHandler.getUnreadCountByConversation(conversations, new ChannelClientImpl.IntegerCallback(resultCallbackAdapter));
            }

            @Override // io.rong.imlib.IIpcAction
            public void onIpcError(IRongCoreEnum.CoreErrorCode errorCode) {
                resultCallbackAdapter.onFail(IRongCoreEnum.CoreErrorCode.IPC_DISCONNECT);
            }
        });
    }

    @Override // io.rong.imlib.RongCoreClient
    @Deprecated
    public List<Message> getHistoryMessages(Conversation.ConversationType conversationType, String targetId, int oldestMessageId, int count) throws InterruptedException {
        final CountDownLatch countDownLatch = new CountDownLatch(1);
        final IRongCoreCallback.ResultCallback.Result result = new IRongCoreCallback.ResultCallback.Result();
        getHistoryMessages(conversationType, targetId, oldestMessageId, count, new IRongCoreCallback.SyncCallback<List<Message>>() { // from class: io.rong.imlib.RongCoreClientImpl.26
            /* JADX WARN: Multi-variable type inference failed */
            @Override // io.rong.imlib.IRongCoreCallback.ResultCallback
            public void onSuccess(List<Message> messages) {
                result.t = messages;
                countDownLatch.countDown();
            }

            @Override // io.rong.imlib.IRongCoreCallback.ResultCallback
            public void onError(IRongCoreEnum.CoreErrorCode e) {
                countDownLatch.countDown();
            }
        });
        try {
            countDownLatch.await();
        } catch (InterruptedException e) {
            RLog.e(TAG, "getHistoryMessages", e);
            Thread.currentThread().interrupt();
        }
        return (List) result.t;
    }

    @Override // io.rong.imlib.RongCoreClient
    @Deprecated
    public List<Message> getHistoryMessages(Conversation.ConversationType conversationType, String targetId, String objectName, int oldestMessageId, int count) throws InterruptedException {
        final CountDownLatch countDownLatch = new CountDownLatch(1);
        final IRongCoreCallback.ResultCallback.Result result = new IRongCoreCallback.ResultCallback.Result();
        getHistoryMessages(conversationType, targetId, objectName, oldestMessageId, count, new IRongCoreCallback.SyncCallback<List<Message>>() { // from class: io.rong.imlib.RongCoreClientImpl.27
            /* JADX WARN: Multi-variable type inference failed */
            @Override // io.rong.imlib.IRongCoreCallback.ResultCallback
            public void onSuccess(List<Message> messages) {
                result.t = messages;
                countDownLatch.countDown();
            }

            @Override // io.rong.imlib.IRongCoreCallback.ResultCallback
            public void onError(IRongCoreEnum.CoreErrorCode e) {
                countDownLatch.countDown();
            }
        });
        try {
            countDownLatch.await();
        } catch (InterruptedException e) {
            RLog.e(TAG, "getHistoryMessages", e);
            Thread.currentThread().interrupt();
        }
        return (List) result.t;
    }

    @Override // io.rong.imlib.RongCoreClient
    @TrackPoint(tag = FwLog.DataBuriedTag.A_SET_MSG_EX)
    public void setMessageExtra(final int messageId, final String value, final IRongCoreCallback.ResultCallback<Boolean> callback) {
        HashMap map = new HashMap();
        map.put("messageId", Integer.valueOf(messageId));
        map.put(b.d, value);
        final IRongCoreCallback.ResultCallback resultCallbackAdapter = DataBuriedHelper.adapter((IRongCoreCallback.ResultCallback) callback, FwLog.DataBuriedTag.A_SET_MSG_EX, "io.rong.imlib.RongCoreClientImpl", "setMessageExtra", (Boolean) false, (Map<String, Object>) map, (Boolean) true);
        if (LibParamsVerify.checkInvalid(LibParamsVerify.checkInit(), resultCallbackAdapter) || LibParamsVerify.checkInvalid(LibParamsVerify.checkMessageId(messageId), resultCallbackAdapter)) {
            return;
        }
        runOnWorkThreadForIpc(new IIpcAction() { // from class: io.rong.imlib.RongCoreClientImpl.28
            @Override // io.rong.imlib.IIpcAction
            public void onAction(IHandler iHandler) throws Exception {
                iHandler.setMessageExtra(messageId, value, new ChannelClientImpl.BooleanCallback((IRongCoreCallback.ResultCallback<Boolean>) resultCallbackAdapter));
            }

            @Override // io.rong.imlib.IIpcAction
            public void onIpcError(IRongCoreEnum.CoreErrorCode errorCode) {
                RLog.e(RongCoreClientImpl.TAG, "setMessageExtra" + errorCode);
                RongCoreClientImpl.this.ipcDisconnectBooleanCallback(resultCallbackAdapter);
            }
        });
    }

    @Override // io.rong.imlib.RongCoreClient
    @TrackPoint(tag = FwLog.DataBuriedTag.A_GET_MSG)
    public void getMessage(final int messageId, final IRongCoreCallback.ResultCallback<Message> callback) {
        HashMap map = new HashMap();
        map.put("messageId", Integer.valueOf(messageId));
        final IRongCoreCallback.ResultCallback resultCallbackAdapter = DataBuriedHelper.adapter((IRongCoreCallback.ResultCallback) callback, FwLog.DataBuriedTag.A_GET_MSG, "io.rong.imlib.RongCoreClientImpl", "getMessage", (Boolean) false, (Map<String, Object>) map, (Boolean) false);
        if (LibParamsVerify.checkInvalid(LibParamsVerify.checkInit(), resultCallbackAdapter) || LibParamsVerify.checkInvalid(LibParamsVerify.checkMessageId(messageId), resultCallbackAdapter)) {
            return;
        }
        runOnWorkThreadForIpc(new IIpcAction() { // from class: io.rong.imlib.RongCoreClientImpl.29
            @Override // io.rong.imlib.IIpcAction
            public void onAction(IHandler iHandler) throws Exception {
                iHandler.getMessage(messageId, new ChannelClientImpl.ResultCallback(resultCallbackAdapter));
            }

            @Override // io.rong.imlib.IIpcAction
            public void onIpcError(IRongCoreEnum.CoreErrorCode errorCode) {
                RLog.e(RongCoreClientImpl.TAG, "getMessage" + errorCode);
                IRongCoreCallback.ResultCallback resultCallback = resultCallbackAdapter;
                if (resultCallback != null) {
                    resultCallback.onFail(IRongCoreEnum.CoreErrorCode.IPC_DISCONNECT);
                }
            }
        });
    }

    /* JADX WARN: Multi-variable type inference failed */
    @Override // io.rong.imlib.RongCoreClient
    @TrackPoint(tag = FwLog.DataBuriedTag.A_SEND_IMAGE_MSG)
    public void sendImageMessage(final Message message, final String pushContent, final String pushData, final IRongCoreCallback.SendImageMessageCallback callback) {
        HashMap map = new HashMap();
        map.put(PushConst.MESSAGE, message);
        map.put("pushContent", pushContent);
        map.put("pushData", pushData);
        final IRongCoreCallback.SendImageMessageCallback sendImageMessageCallbackAdapter = DataBuriedHelper.adapter(callback, FwLog.DataBuriedTag.A_SEND_IMAGE_MSG, "io.rong.imlib.RongCoreClientImpl", "sendImageMessage", (Boolean) false, (Map<String, Object>) map, (Boolean) true);
        if (LibParamsVerify.checkInvalid(LibParamsVerify.checkInit(), message, sendImageMessageCallbackAdapter)) {
            return;
        }
        IRongCoreEnum.CoreErrorCode coreErrorCodeCheckSendMessage = LibParamsVerify.checkSendMessage(message);
        if (LibParamsVerify.checkInvalid(coreErrorCodeCheckSendMessage)) {
            if (sendImageMessageCallbackAdapter != null) {
                sendImageMessageCallbackAdapter.onError(message, coreErrorCodeCheckSendMessage);
                return;
            }
            return;
        }
        final IRongCoreCallback.ResultCallback.Result result = new IRongCoreCallback.ResultCallback.Result();
        result.t = message;
        final IRongCoreCallback.UploadMediaCallback uploadMediaCallback = new IRongCoreCallback.UploadMediaCallback() { // from class: io.rong.imlib.RongCoreClientImpl.30
            @Override // io.rong.imlib.IRongCoreCallback.UploadMediaCallback
            public void onProgress(Message message2, int progress) {
                IRongCoreCallback.SendImageMessageCallback sendImageMessageCallback = sendImageMessageCallbackAdapter;
                if (sendImageMessageCallback != null) {
                    sendImageMessageCallback.onProgressCallback(message2, progress);
                }
            }

            @Override // io.rong.imlib.IRongCoreCallback.UploadMediaCallback
            public void onError(Message message2, IRongCoreEnum.CoreErrorCode e) {
                message2.setSentStatus(Message.SentStatus.FAILED);
                RongCoreClientImpl.this.setMessageSentStatus(message2, new IRongCoreCallback.ResultCallback<Boolean>() { // from class: io.rong.imlib.RongCoreClientImpl.30.1
                    @Override // io.rong.imlib.IRongCoreCallback.ResultCallback
                    public void onError(IRongCoreEnum.CoreErrorCode e2) {
                    }

                    @Override // io.rong.imlib.IRongCoreCallback.ResultCallback
                    public void onSuccess(Boolean aBoolean) {
                    }
                });
                IRongCoreCallback.SendImageMessageCallback sendImageMessageCallback = sendImageMessageCallbackAdapter;
                if (sendImageMessageCallback != null) {
                    sendImageMessageCallback.onFail(message2, e);
                }
            }

            @Override // io.rong.imlib.IRongCoreCallback.ResultCallback
            public void onSuccess(final Message message2) {
                RongCoreClientImpl.this.internalSendImageMessage(message2, pushContent, pushData, sendImageMessageCallbackAdapter);
            }
        };
        IRongCoreCallback.ResultCallback<Message> resultCallback = new IRongCoreCallback.ResultCallback<Message>() { // from class: io.rong.imlib.RongCoreClientImpl.31
            /* JADX WARN: Multi-variable type inference failed */
            @Override // io.rong.imlib.IRongCoreCallback.ResultCallback
            public void onSuccess(Message insertMessage) {
                if (insertMessage == 0) {
                    RLog.e(RongCoreClientImpl.TAG, "The Message is null！");
                    IRongCoreCallback.SendImageMessageCallback sendImageMessageCallback = sendImageMessageCallbackAdapter;
                    if (sendImageMessageCallback != null) {
                        sendImageMessageCallback.onError(message, IRongCoreEnum.CoreErrorCode.RC_INVALID_PARAMETER_MESSAGE);
                        return;
                    }
                    return;
                }
                result.t = insertMessage;
                insertMessage.setSentStatus(Message.SentStatus.SENDING);
                RongCoreClientImpl.this.setMessageSentStatus(insertMessage, null);
                IRongCoreCallback.SendImageMessageCallback sendImageMessageCallback2 = sendImageMessageCallbackAdapter;
                if (sendImageMessageCallback2 != null) {
                    sendImageMessageCallback2.onAttachedCallback(insertMessage);
                }
                RongCoreClientImpl.this.uploadMedia(insertMessage, uploadMediaCallback);
            }

            @Override // io.rong.imlib.IRongCoreCallback.ResultCallback
            public void onError(IRongCoreEnum.CoreErrorCode e) {
                IRongCoreCallback.SendImageMessageCallback sendImageMessageCallback = sendImageMessageCallbackAdapter;
                if (sendImageMessageCallback != null) {
                    sendImageMessageCallback.onError(message, e);
                }
            }
        };
        if (message.getMessageId() <= 0) {
            insertSettingMessage(message, resultCallback);
            return;
        }
        message.setSentStatus(Message.SentStatus.SENDING);
        setMessageSentStatus(message, new IRongCoreCallback.ResultCallback<Boolean>() { // from class: io.rong.imlib.RongCoreClientImpl.32
            @Override // io.rong.imlib.IRongCoreCallback.ResultCallback
            public void onError(IRongCoreEnum.CoreErrorCode e) {
            }

            @Override // io.rong.imlib.IRongCoreCallback.ResultCallback
            public void onSuccess(Boolean aBoolean) {
            }
        });
        uploadMedia(message, uploadMediaCallback);
    }

    @Override // io.rong.imlib.RongCoreClient
    @TrackPoint(tag = FwLog.DataBuriedTag.A_SET_MSG_SENT_STATUS)
    public void setMessageSentStatus(final Message message, final IRongCoreCallback.ResultCallback<Boolean> callback) {
        HashMap map = new HashMap();
        map.put(PushConst.MESSAGE, message);
        final IRongCoreCallback.ResultCallback resultCallbackAdapter = DataBuriedHelper.adapter((IRongCoreCallback.ResultCallback) callback, FwLog.DataBuriedTag.A_SET_MSG_SENT_STATUS, "io.rong.imlib.RongCoreClientImpl", "setMessageSentStatus", (Boolean) false, (Map<String, Object>) map, (Boolean) true);
        if (LibParamsVerify.checkInvalid(LibParamsVerify.checkInit(), resultCallbackAdapter)) {
            return;
        }
        if (message == null) {
            RLog.e(TAG, "setMessageSentStatus Error. message can't be null!");
            if (resultCallbackAdapter != null) {
                resultCallbackAdapter.onFail(IRongCoreEnum.CoreErrorCode.RC_INVALID_PARAMETER_MESSAGE);
                return;
            }
            return;
        }
        if (message.getSentStatus() == null || Message.SentStatus.SENDING.equals(message.getSentStatus())) {
            RLog.e(TAG, "setMessageSentStatus Error. the sentStatus of message can't be null!");
            if (resultCallbackAdapter != null) {
                resultCallbackAdapter.onFail(IRongCoreEnum.CoreErrorCode.RC_INVALID_PARAMETER_SENT_STATUS);
                return;
            }
            return;
        }
        if (LibParamsVerify.checkInvalid(LibParamsVerify.checkMessageId(message.getMessageId()), resultCallbackAdapter)) {
            return;
        }
        runOnWorkThreadForIpc(new IIpcAction() { // from class: io.rong.imlib.RongCoreClientImpl.33
            @Override // io.rong.imlib.IIpcAction
            public void onAction(IHandler iHandler) throws Exception {
                iHandler.setMessageSentStatus(message.getMessageId(), message.getSentStatus().getValue(), new ChannelClientImpl.BooleanCallback((IRongCoreCallback.ResultCallback<Boolean>) resultCallbackAdapter));
            }

            @Override // io.rong.imlib.IIpcAction
            public void onIpcError(IRongCoreEnum.CoreErrorCode errorCode) {
                RLog.e(RongCoreClientImpl.TAG, "setMessageSentStatus" + errorCode);
                RongCoreClientImpl.this.ipcDisconnectBooleanCallback(resultCallbackAdapter);
            }
        });
    }

    @Override // io.rong.imlib.RongCoreClient
    @TrackPoint(tag = FwLog.DataBuriedTag.A_CLEAR_UNREAD_STATUS_BY_TAG)
    public void clearMessagesUnreadStatusByTag(final String tagId, final IRongCoreCallback.ResultCallback<Boolean> callback) {
        HashMap map = new HashMap();
        map.put("tagId", tagId);
        final IRongCoreCallback.ResultCallback resultCallbackAdapter = DataBuriedHelper.adapter((IRongCoreCallback.ResultCallback) callback, FwLog.DataBuriedTag.A_CLEAR_UNREAD_STATUS_BY_TAG, "io.rong.imlib.RongCoreClientImpl", "clearMessagesUnreadStatusByTag", (Boolean) false, (Map<String, Object>) map, (Boolean) false);
        if (resultCallbackAdapter == null) {
            RLog.e(TAG, "clearMessagesUnreadStatusByTag error,callback is null");
        } else {
            if (LibParamsVerify.checkInvalid(LibParamsVerify.checkInit(), resultCallbackAdapter) || LibParamsVerify.checkInvalid(LibParamsVerify.checkTagId(tagId), resultCallbackAdapter)) {
                return;
            }
            runOnWorkThreadForIpc(new IIpcAction() { // from class: io.rong.imlib.RongCoreClientImpl.34
                @Override // io.rong.imlib.IIpcAction
                public void onAction(IHandler iHandler) throws Exception {
                    iHandler.clearMessagesUnreadStatusByTag(tagId, new ChannelClientImpl.BooleanCallback((IRongCoreCallback.ResultCallback<Boolean>) resultCallbackAdapter));
                }

                @Override // io.rong.imlib.IIpcAction
                public void onIpcError(IRongCoreEnum.CoreErrorCode errorCode) {
                    RLog.e(RongCoreClientImpl.TAG, "clearMessagesUnreadStatusByTag error" + errorCode);
                    resultCallbackAdapter.onFail(IRongCoreEnum.CoreErrorCode.IPC_DISCONNECT);
                }
            });
        }
    }

    @Override // io.rong.imlib.RongCoreClient
    @TrackPoint(tag = FwLog.DataBuriedTag.A_CLEAR_CONVERSATIONS_BY_TAG)
    public void clearConversationsByTag(final String tagId, final boolean deleteMessage, final IRongCoreCallback.ResultCallback<Boolean> callback) {
        HashMap map = new HashMap();
        map.put("tagId", tagId);
        map.put("deleteMessage", Boolean.valueOf(deleteMessage));
        final IRongCoreCallback.ResultCallback resultCallbackAdapter = DataBuriedHelper.adapter((IRongCoreCallback.ResultCallback) callback, FwLog.DataBuriedTag.A_CLEAR_CONVERSATIONS_BY_TAG, "io.rong.imlib.RongCoreClientImpl", "clearConversationsByTag", (Boolean) false, (Map<String, Object>) map, (Boolean) false);
        if (LibParamsVerify.checkInvalid(LibParamsVerify.checkInit(), resultCallbackAdapter)) {
            return;
        }
        if (resultCallbackAdapter == null) {
            RLog.e(TAG, "clearConversationsByTag error,callback is null");
        } else {
            if (LibParamsVerify.checkInvalid(LibParamsVerify.checkTagId(tagId), resultCallbackAdapter)) {
                return;
            }
            runOnWorkThreadForIpc(new IIpcAction() { // from class: io.rong.imlib.RongCoreClientImpl.35
                @Override // io.rong.imlib.IIpcAction
                public void onAction(IHandler iHandler) throws Exception {
                    iHandler.clearConversationsByTag(tagId, deleteMessage, new ChannelClientImpl.BooleanCallback((IRongCoreCallback.ResultCallback<Boolean>) resultCallbackAdapter));
                }

                @Override // io.rong.imlib.IIpcAction
                public void onIpcError(IRongCoreEnum.CoreErrorCode errorCode) {
                    RLog.e(RongCoreClientImpl.TAG, "clearConversationsByTag error" + errorCode);
                    resultCallbackAdapter.onFail(IRongCoreEnum.CoreErrorCode.IPC_DISCONNECT);
                }
            });
        }
    }

    public void internalSendImageMessage(final Message message, final String pushContent, final String pushData, final IRongCoreCallback.SendImageMessageCallback callback) {
        runOnWorkThreadForIpc(new AnonymousClass36(message, pushContent, pushData, new IpcCallbackProxy(callback), callback));
    }

    /* renamed from: io.rong.imlib.RongCoreClientImpl$36, reason: invalid class name */
    class AnonymousClass36 implements IIpcAction {
        final /* synthetic */ IRongCoreCallback.SendImageMessageCallback val$callback;
        final /* synthetic */ IpcCallbackProxy val$ipcCallbackProxy;
        final /* synthetic */ Message val$message;
        final /* synthetic */ String val$pushContent;
        final /* synthetic */ String val$pushData;

        AnonymousClass36(final Message val$message, final String val$pushContent, final String val$pushData, final IpcCallbackProxy val$ipcCallbackProxy, final IRongCoreCallback.SendImageMessageCallback val$callback) {
            this.val$message = val$message;
            this.val$pushContent = val$pushContent;
            this.val$pushData = val$pushData;
            this.val$ipcCallbackProxy = val$ipcCallbackProxy;
            this.val$callback = val$callback;
        }

        @Override // io.rong.imlib.IIpcAction
        public void onAction(IHandler iHandler) throws Exception {
            iHandler.sendMediaMessage(this.val$message, this.val$pushContent, this.val$pushData, new ISendMediaMessageCallback.Stub() { // from class: io.rong.imlib.RongCoreClientImpl.36.1
                @Override // io.rong.imlib.ISendMediaMessageCallback
                public void onAttached(final Message message) throws RemoteException {
                }

                @Override // io.rong.imlib.ISendMediaMessageCallback
                public void onCanceled(final Message message) throws RemoteException {
                }

                @Override // io.rong.imlib.ISendMediaMessageCallback
                public void onProgress(final Message message, final int progress) throws RemoteException {
                }

                @Override // io.rong.imlib.ISendMediaMessageCallback
                public void onSuccess(final Message message) throws RemoteException {
                    RongCoreClientImpl.this.runOnUiThreadSafety(new Runnable() { // from class: io.rong.imlib.RongCoreClientImpl.36.1.1
                        /* JADX WARN: Multi-variable type inference failed */
                        @Override // java.lang.Runnable
                        public void run() {
                            if (AnonymousClass36.this.val$ipcCallbackProxy.callback != 0) {
                                ((IRongCoreCallback.SendImageMessageCallback) AnonymousClass36.this.val$ipcCallbackProxy.callback).onSuccess(message);
                                AnonymousClass36.this.val$ipcCallbackProxy.callback = null;
                            }
                        }
                    });
                }

                @Override // io.rong.imlib.ISendMediaMessageCallback
                public void onError(final Message message, final int errorCode) throws RemoteException {
                    RongCoreClientImpl.this.runOnUiThreadSafety(new Runnable() { // from class: io.rong.imlib.RongCoreClientImpl.36.1.2
                        /* JADX WARN: Multi-variable type inference failed */
                        @Override // java.lang.Runnable
                        public void run() {
                            if (AnonymousClass36.this.val$ipcCallbackProxy.callback != 0) {
                                ((IRongCoreCallback.SendImageMessageCallback) AnonymousClass36.this.val$ipcCallbackProxy.callback).onError(message, IRongCoreEnum.CoreErrorCode.valueOf(errorCode));
                                AnonymousClass36.this.val$ipcCallbackProxy.callback = null;
                            }
                        }
                    });
                }
            });
        }

        @Override // io.rong.imlib.IIpcAction
        public void onIpcError(final IRongCoreEnum.CoreErrorCode errorCode) {
            RLog.e(RongCoreClientImpl.TAG, "internalSendImageMessage" + errorCode);
            RongCoreClientImpl.this.runOnUiThreadSafety(new Runnable() { // from class: io.rong.imlib.RongCoreClientImpl.36.2
                @Override // java.lang.Runnable
                public void run() {
                    if (AnonymousClass36.this.val$callback != null) {
                        AnonymousClass36.this.val$callback.onError(AnonymousClass36.this.val$message, errorCode);
                    }
                }
            });
        }
    }

    /* JADX INFO: Access modifiers changed from: private */
    public void uploadMedia(final Message message, final IRongCoreCallback.UploadMediaCallback callback) {
        if (isUploadMediaParaValid(message, callback)) {
            final IpcCallbackProxy ipcCallbackProxy = new IpcCallbackProxy(callback);
            runOnWorkThreadForIpc(new IIpcAction() { // from class: io.rong.imlib.RongCoreClientImpl.37
                @Override // io.rong.imlib.IIpcAction
                public void onAction(IHandler iHandler) throws Exception {
                    iHandler.uploadMedia(message, new IUploadCallback.Stub() { // from class: io.rong.imlib.RongCoreClientImpl.37.1
                        @Override // io.rong.imlib.IUploadCallback
                        public void onComplete(final String url) throws RemoteException {
                            RLog.i(RongCoreClientImpl.TAG, "uploadMedia onComplete url = " + url);
                            setRemoteUrl(url);
                            completeCallback();
                        }

                        @Override // io.rong.imlib.IUploadCallback
                        public void onFailure(final int errorCode) throws RemoteException {
                            RLog.e(RongCoreClientImpl.TAG, "uploadMedia onFailure: " + errorCode);
                            failCallback(errorCode);
                        }

                        @Override // io.rong.imlib.IUploadCallback
                        public void onProgress(final int progress) throws RemoteException {
                            progressCallback(progress);
                        }
                    });
                }

                @Override // io.rong.imlib.IIpcAction
                public void onIpcError(IRongCoreEnum.CoreErrorCode errorCode) {
                    RLog.e(RongCoreClientImpl.TAG, "uploadMedia" + errorCode);
                    ipcDisconnectCallback(ipcCallbackProxy);
                }

                /* JADX INFO: Access modifiers changed from: private */
                public void setRemoteUrl(String url) {
                    MessageContent content = message.getContent();
                    if (content instanceof ImageMessage) {
                        ((ImageMessage) content).setRemoteUri(Uri.parse(url));
                    }
                }

                /* JADX INFO: Access modifiers changed from: private */
                /* JADX WARN: Multi-variable type inference failed */
                public void completeCallback() {
                    if (ipcCallbackProxy.callback != 0) {
                        ((IRongCoreCallback.UploadMediaCallback) ipcCallbackProxy.callback).onCallback(message);
                        ipcCallbackProxy.callback = null;
                    }
                }

                /* JADX INFO: Access modifiers changed from: private */
                /* JADX WARN: Multi-variable type inference failed */
                public void failCallback(int errorCode) {
                    if (ipcCallbackProxy.callback != 0) {
                        ((IRongCoreCallback.UploadMediaCallback) ipcCallbackProxy.callback).onFail(message, IRongCoreEnum.CoreErrorCode.valueOf(errorCode));
                        ipcCallbackProxy.callback = null;
                    }
                }

                /* JADX INFO: Access modifiers changed from: private */
                /* JADX WARN: Multi-variable type inference failed */
                public void progressCallback(int progress) {
                    if (ipcCallbackProxy.callback != 0) {
                        ((IRongCoreCallback.UploadMediaCallback) ipcCallbackProxy.callback).onProgressCallback(message, progress);
                    }
                }

                private void ipcDisconnectCallback(IpcCallbackProxy<IRongCoreCallback.UploadMediaCallback> ipcCallbackProxy2) {
                    if (ipcCallbackProxy2.callback != null) {
                        ipcCallbackProxy2.callback.onFail(IRongCoreEnum.CoreErrorCode.IPC_DISCONNECT);
                        ipcCallbackProxy2.callback = null;
                    }
                }
            });
        }
    }

    private boolean isUploadMediaParaValid(Message message, IRongCoreCallback.UploadMediaCallback callback) {
        IRongCoreEnum.CoreErrorCode coreErrorCodeCheckSendMessage = LibParamsVerify.checkSendMessage(message);
        if (LibParamsVerify.checkInvalid(coreErrorCodeCheckSendMessage)) {
            if (callback != null) {
                callback.onError(message, coreErrorCodeCheckSendMessage);
            }
            return false;
        }
        Uri localPath = getLocalPath(message);
        if (FileUtils.isFileExistsWithUri(this.mContext, localPath)) {
            return true;
        }
        RLog.e(TAG, "uploadMedia Uri :[" + localPath + "file does not exist");
        if (callback != null) {
            callback.onError(message, IRongCoreEnum.CoreErrorCode.RC_INVALID_PARAMETER_LOCAL_PATH);
        }
        return false;
    }

    private Uri getLocalPath(Message message) {
        if (message.getContent() instanceof ImageMessage) {
            return ((ImageMessage) message.getContent()).getLocalUri();
        }
        if (message.getContent() instanceof GIFMessage) {
            return ((GIFMessage) message.getContent()).getLocalUri();
        }
        return null;
    }

    /* JADX INFO: Access modifiers changed from: private */
    public void insertSettingMessage(final Message message, final IRongCoreCallback.ResultCallback<Message> resultCallback) {
        runOnWorkThreadForIpc(new IIpcAction() { // from class: io.rong.imlib.RongCoreClientImpl.38
            @Override // io.rong.imlib.IIpcAction
            public void onAction(IHandler iHandler) throws Exception {
                message.setSentTime(System.currentTimeMillis());
                message.setSentStatus(null);
                message.setSenderUserId(RongCoreClientImpl.this.mCurrentUserId);
                message.setMessageDirection(Message.MessageDirection.SEND);
                Message messageInsertSettingMessage = iHandler.insertSettingMessage(message);
                IRongCoreCallback.ResultCallback resultCallback2 = resultCallback;
                if (resultCallback2 != null) {
                    if (messageInsertSettingMessage == null) {
                        resultCallback2.onFail(IRongCoreEnum.CoreErrorCode.RC_INVALID_PARAMETER_MESSAGE);
                    } else if (messageInsertSettingMessage.getMessageId() < 0) {
                        resultCallback.onFail(IRongCoreEnum.CoreErrorCode.BIZ_SAVE_MESSAGE_ERROR);
                    } else {
                        resultCallback.onCallback(messageInsertSettingMessage);
                    }
                }
            }

            @Override // io.rong.imlib.IIpcAction
            public void onIpcError(IRongCoreEnum.CoreErrorCode errorCode) {
                RLog.e(RongCoreClientImpl.TAG, "insertOutgoingMessage" + errorCode);
                IRongCoreCallback.ResultCallback resultCallback2 = resultCallback;
                if (resultCallback2 != null) {
                    resultCallback2.onFail(errorCode);
                }
            }
        });
    }

    @Override // io.rong.imlib.RongCoreClient
    @TrackPoint(tag = FwLog.DataBuriedTag.A_SEND_IMAGE_MSG)
    public void sendImageMessage(final Message message, final String pushContent, final String pushData, final IRongCoreCallback.SendImageMessageWithUploadListenerCallback callback) {
        HashMap map = new HashMap();
        map.put(PushConst.MESSAGE, message);
        map.put("pushContent", pushContent);
        map.put("pushData", pushData);
        final IRongCoreCallback.SendImageMessageWithUploadListenerCallback sendImageMessageWithUploadListenerCallbackAdapter = DataBuriedHelper.adapter(callback, FwLog.DataBuriedTag.A_SEND_IMAGE_MSG, "io.rong.imlib.RongCoreClientImpl", "sendImageMessage", (Boolean) false, (Map<String, Object>) map, (Boolean) true);
        if (LibParamsVerify.checkInvalid(LibParamsVerify.checkInit(), message, sendImageMessageWithUploadListenerCallbackAdapter)) {
            return;
        }
        IRongCoreEnum.CoreErrorCode coreErrorCodeCheckSendMessage = LibParamsVerify.checkSendMessage(message);
        if (!LibParamsVerify.checkInvalid(coreErrorCodeCheckSendMessage)) {
            runOnWorkThreadOnly(new Runnable() { // from class: io.rong.imlib.RongCoreClientImpl.39
                @Override // java.lang.Runnable
                public void run() {
                    RongCoreClientImpl.this.insertSettingMessage(message, new IRongCoreCallback.ResultCallback<Message>() { // from class: io.rong.imlib.RongCoreClientImpl.39.1
                        @Override // io.rong.imlib.IRongCoreCallback.ResultCallback
                        public void onSuccess(Message insertMessage) {
                            if (insertMessage == null) {
                                RLog.e(RongCoreClientImpl.TAG, "The Message is null！");
                                if (sendImageMessageWithUploadListenerCallbackAdapter != null) {
                                    sendImageMessageWithUploadListenerCallbackAdapter.onError(message, IRongCoreEnum.CoreErrorCode.RC_INVALID_PARAMETER_MESSAGE);
                                    return;
                                }
                                return;
                            }
                            insertMessage.setSentStatus(Message.SentStatus.SENDING);
                            RongCoreClientImpl.this.setMessageSentStatus(insertMessage, null);
                            if (sendImageMessageWithUploadListenerCallbackAdapter != null) {
                                sendImageMessageWithUploadListenerCallbackAdapter.onAttachedCallback(insertMessage, new IRongCoreListener.UploadImageStatusListener(insertMessage, pushContent, pushData, sendImageMessageWithUploadListenerCallbackAdapter));
                            }
                        }

                        @Override // io.rong.imlib.IRongCoreCallback.ResultCallback
                        public void onError(IRongCoreEnum.CoreErrorCode e) {
                            if (sendImageMessageWithUploadListenerCallbackAdapter != null) {
                                sendImageMessageWithUploadListenerCallbackAdapter.onError(message, e);
                            }
                        }
                    });
                }
            });
        } else if (sendImageMessageWithUploadListenerCallbackAdapter != null) {
            sendImageMessageWithUploadListenerCallbackAdapter.onFail(message, coreErrorCodeCheckSendMessage);
        }
    }

    @Override // io.rong.imlib.RongCoreClient
    public void downloadMedia(Conversation.ConversationType conversationType, String targetId, final IRongCoreEnum.MediaType mediaType, final String imageUrl, final IRongCoreCallback.DownloadMediaCallback callback) {
        ChannelClient.getInstance().downloadMedia(conversationType, targetId, "", mediaType, imageUrl, callback);
    }

    @Override // io.rong.imlib.RongCoreClient
    @TrackPoint(tag = FwLog.DataBuriedTag.A_DOWNLOAD_MEDIA_MSG)
    public void downloadMediaMessage(final Message message, final IRongCoreCallback.IDownloadMediaMessageCallback callback) {
        HashMap map = new HashMap();
        map.put(PushConst.MESSAGE, message);
        IRongCoreCallback.IDownloadMediaMessageCallback iDownloadMediaMessageCallbackAdapter = DataBuriedHelper.adapter(callback, FwLog.DataBuriedTag.A_DOWNLOAD_MEDIA_MSG, "io.rong.imlib.RongCoreClientImpl", "downloadMediaMessage", (Boolean) false, (Map<String, Object>) map, (Boolean) true);
        if (LibParamsVerify.checkInvalid(LibParamsVerify.checkInit(), message, iDownloadMediaMessageCallbackAdapter)) {
            return;
        }
        if (message == null) {
            if (iDownloadMediaMessageCallbackAdapter != null) {
                iDownloadMediaMessageCallbackAdapter.onError(null, IRongCoreEnum.CoreErrorCode.RC_INVALID_PARAMETER_MESSAGE);
                return;
            }
            return;
        }
        if (message.getConversationType() == null) {
            if (iDownloadMediaMessageCallbackAdapter != null) {
                iDownloadMediaMessageCallbackAdapter.onError(message, IRongCoreEnum.CoreErrorCode.RC_INVALID_PARAMETER_CONVERSATION_TYPE);
                return;
            }
            return;
        }
        if (TextUtils.isEmpty(message.getTargetId())) {
            if (iDownloadMediaMessageCallbackAdapter != null) {
                iDownloadMediaMessageCallbackAdapter.onError(message, IRongCoreEnum.CoreErrorCode.RC_INVALID_PARAMETER_TARGET_ID);
                return;
            }
            return;
        }
        if (!(message.getContent() instanceof MediaMessageContent)) {
            if (iDownloadMediaMessageCallbackAdapter != null) {
                iDownloadMediaMessageCallbackAdapter.onError(message, IRongCoreEnum.CoreErrorCode.RC_INVALID_PARAMETER_NOT_MEDIA_MESSAGE);
                return;
            }
            return;
        }
        if (LibParamsVerify.checkInvalid(LibParamsVerify.checkConnection(), message, iDownloadMediaMessageCallbackAdapter)) {
            return;
        }
        if (iDownloadMediaMessageCallbackAdapter != null) {
            synchronized (this.downloadMap) {
                if (this.downloadMap.containsKey(Integer.valueOf(message.getMessageId()))) {
                    List<IRongCoreCallback.IDownloadMediaMessageCallback> list = this.downloadMap.get(Integer.valueOf(message.getMessageId()));
                    if (list != null) {
                        list.add(iDownloadMediaMessageCallbackAdapter);
                        if (list.size() > 5) {
                            list.remove(0);
                        }
                    }
                    return;
                }
                LinkedList linkedList = new LinkedList();
                linkedList.add(iDownloadMediaMessageCallbackAdapter);
                this.downloadMap.put(Integer.valueOf(message.getMessageId()), linkedList);
            }
        }
        runOnWorkThreadForIpc(new AnonymousClass40(message, iDownloadMediaMessageCallbackAdapter));
    }

    /* renamed from: io.rong.imlib.RongCoreClientImpl$40, reason: invalid class name */
    class AnonymousClass40 implements IIpcAction {
        final /* synthetic */ IRongCoreCallback.IDownloadMediaMessageCallback val$callback;
        final /* synthetic */ Message val$message;

        AnonymousClass40(final Message val$message, final IRongCoreCallback.IDownloadMediaMessageCallback val$callback) {
            this.val$message = val$message;
            this.val$callback = val$callback;
        }

        @Override // io.rong.imlib.IIpcAction
        public void onAction(IHandler iHandler) throws Exception {
            iHandler.downloadMediaMessage(this.val$message, new IDownloadMediaMessageCallback.Stub() { // from class: io.rong.imlib.RongCoreClientImpl.40.1
                @Override // io.rong.imlib.IDownloadMediaMessageCallback
                public void onComplete(final Message innerMessage) throws RemoteException {
                    AnonymousClass40.this.val$message.setContent(innerMessage.getContent());
                    RongCoreClientImpl.this.runOnUiThreadSafety(new Runnable() { // from class: io.rong.imlib.RongCoreClientImpl.40.1.1
                        @Override // java.lang.Runnable
                        public synchronized void run() {
                            if (RongCoreClientImpl.this.downloadMap.containsKey(Integer.valueOf(innerMessage.getMessageId()))) {
                                List list = (List) RongCoreClientImpl.this.downloadMap.get(Integer.valueOf(innerMessage.getMessageId()));
                                if (list != null) {
                                    Iterator it = new ArrayList(list).iterator();
                                    while (it.hasNext()) {
                                        IRongCoreCallback.IDownloadMediaMessageCallback iDownloadMediaMessageCallback = (IRongCoreCallback.IDownloadMediaMessageCallback) it.next();
                                        if (iDownloadMediaMessageCallback != null) {
                                            iDownloadMediaMessageCallback.onSuccess(innerMessage);
                                        }
                                    }
                                    list.clear();
                                }
                                RongCoreClientImpl.this.downloadMap.remove(Integer.valueOf(innerMessage.getMessageId()));
                            }
                        }
                    });
                }

                @Override // io.rong.imlib.IDownloadMediaMessageCallback
                public void onFailure(final int errorCode) throws RemoteException {
                    RongCoreClientImpl.this.runOnUiThreadSafety(new Runnable() { // from class: io.rong.imlib.RongCoreClientImpl.40.1.2
                        @Override // java.lang.Runnable
                        public synchronized void run() {
                            if (RongCoreClientImpl.this.downloadMap.containsKey(Integer.valueOf(AnonymousClass40.this.val$message.getMessageId()))) {
                                List list = (List) RongCoreClientImpl.this.downloadMap.get(Integer.valueOf(AnonymousClass40.this.val$message.getMessageId()));
                                if (list != null) {
                                    Iterator it = new ArrayList(list).iterator();
                                    while (it.hasNext()) {
                                        IRongCoreCallback.IDownloadMediaMessageCallback iDownloadMediaMessageCallback = (IRongCoreCallback.IDownloadMediaMessageCallback) it.next();
                                        if (iDownloadMediaMessageCallback != null) {
                                            iDownloadMediaMessageCallback.onError(AnonymousClass40.this.val$message, IRongCoreEnum.CoreErrorCode.valueOf(errorCode));
                                        }
                                    }
                                    list.clear();
                                }
                                RongCoreClientImpl.this.downloadMap.remove(Integer.valueOf(AnonymousClass40.this.val$message.getMessageId()));
                            }
                        }
                    });
                }

                @Override // io.rong.imlib.IDownloadMediaMessageCallback
                public void onProgress(final int progress) throws RemoteException {
                    RongCoreClientImpl.this.runOnUiThreadSafety(new Runnable() { // from class: io.rong.imlib.RongCoreClientImpl.40.1.3
                        @Override // java.lang.Runnable
                        public void run() {
                            List list;
                            if (!RongCoreClientImpl.this.downloadMap.containsKey(Integer.valueOf(AnonymousClass40.this.val$message.getMessageId())) || (list = (List) RongCoreClientImpl.this.downloadMap.get(Integer.valueOf(AnonymousClass40.this.val$message.getMessageId()))) == null) {
                                return;
                            }
                            Iterator it = new ArrayList(list).iterator();
                            while (it.hasNext()) {
                                IRongCoreCallback.IDownloadMediaMessageCallback iDownloadMediaMessageCallback = (IRongCoreCallback.IDownloadMediaMessageCallback) it.next();
                                if (iDownloadMediaMessageCallback != null) {
                                    iDownloadMediaMessageCallback.onProgress(AnonymousClass40.this.val$message, progress);
                                }
                            }
                        }
                    });
                }

                @Override // io.rong.imlib.IDownloadMediaMessageCallback
                public void onCanceled() throws RemoteException {
                    RongCoreClientImpl.this.runOnUiThreadSafety(new Runnable() { // from class: io.rong.imlib.RongCoreClientImpl.40.1.4
                        @Override // java.lang.Runnable
                        public synchronized void run() {
                            if (RongCoreClientImpl.this.downloadMap.containsKey(Integer.valueOf(AnonymousClass40.this.val$message.getMessageId()))) {
                                List list = (List) RongCoreClientImpl.this.downloadMap.get(Integer.valueOf(AnonymousClass40.this.val$message.getMessageId()));
                                if (list != null) {
                                    Iterator it = new ArrayList(list).iterator();
                                    while (it.hasNext()) {
                                        IRongCoreCallback.IDownloadMediaMessageCallback iDownloadMediaMessageCallback = (IRongCoreCallback.IDownloadMediaMessageCallback) it.next();
                                        if (iDownloadMediaMessageCallback != null) {
                                            iDownloadMediaMessageCallback.onCanceled(AnonymousClass40.this.val$message);
                                        }
                                    }
                                    list.clear();
                                }
                                RongCoreClientImpl.this.downloadMap.remove(Integer.valueOf(AnonymousClass40.this.val$message.getMessageId()));
                            }
                        }
                    });
                }
            });
        }

        @Override // io.rong.imlib.IIpcAction
        public void onIpcError(IRongCoreEnum.CoreErrorCode errorCode) {
            RLog.e(RongCoreClientImpl.TAG, "downloadMediaMessage" + errorCode);
            RongCoreClientImpl.this.runOnUiThreadSafety(new Runnable() { // from class: io.rong.imlib.RongCoreClientImpl.40.2
                @Override // java.lang.Runnable
                public void run() {
                    if (AnonymousClass40.this.val$callback != null) {
                        AnonymousClass40.this.val$callback.onError(AnonymousClass40.this.val$message, IRongCoreEnum.CoreErrorCode.IPC_DISCONNECT);
                    }
                }
            });
        }
    }

    @Override // io.rong.imlib.RongCoreClient
    @TrackPoint(tag = FwLog.DataBuriedTag.A_DOWNLOAD_MEDIA_FILE)
    public void downloadMediaFile(final String fileUniqueId, final String fileUrl, final String fileName, final String path, final IRongCoreCallback.IDownloadMediaFileCallback callback) {
        HashMap map = new HashMap();
        map.put("fileUniqueId", fileUniqueId);
        map.put("fileUrl", fileUrl);
        map.put("fileName", fileName);
        map.put("path", path);
        IRongCoreCallback.IDownloadMediaFileCallback iDownloadMediaFileCallbackAdapter = DataBuriedHelper.adapter(callback, FwLog.DataBuriedTag.A_DOWNLOAD_MEDIA_FILE, "io.rong.imlib.RongCoreClientImpl", "downloadMediaFile", (Boolean) false, (Map<String, Object>) map, (Boolean) true);
        if (LibParamsVerify.checkInvalid(LibParamsVerify.checkInit(), iDownloadMediaFileCallbackAdapter) || LibParamsVerify.checkInvalid(LibParamsVerify.checkConnection(), iDownloadMediaFileCallbackAdapter)) {
            return;
        }
        runOnWorkThreadForIpc(new AnonymousClass41(fileUniqueId, fileUrl, fileName, path, iDownloadMediaFileCallbackAdapter, new IpcCallbackProxy(iDownloadMediaFileCallbackAdapter)));
    }

    /* renamed from: io.rong.imlib.RongCoreClientImpl$41, reason: invalid class name */
    class AnonymousClass41 implements IIpcAction {
        final /* synthetic */ IRongCoreCallback.IDownloadMediaFileCallback val$callback;
        final /* synthetic */ String val$fileName;
        final /* synthetic */ String val$fileUniqueId;
        final /* synthetic */ String val$fileUrl;
        final /* synthetic */ IpcCallbackProxy val$ipcCallbackProxy;
        final /* synthetic */ String val$path;

        AnonymousClass41(final String val$fileUniqueId, final String val$fileUrl, final String val$fileName, final String val$path, final IRongCoreCallback.IDownloadMediaFileCallback val$callback, final IpcCallbackProxy val$ipcCallbackProxy) {
            this.val$fileUniqueId = val$fileUniqueId;
            this.val$fileUrl = val$fileUrl;
            this.val$fileName = val$fileName;
            this.val$path = val$path;
            this.val$callback = val$callback;
            this.val$ipcCallbackProxy = val$ipcCallbackProxy;
        }

        @Override // io.rong.imlib.IIpcAction
        public void onAction(IHandler iHandler) throws Exception {
            iHandler.downloadMediaFile(this.val$fileUniqueId, this.val$fileUrl, this.val$fileName, this.val$path, new AnonymousClass1());
        }

        /* renamed from: io.rong.imlib.RongCoreClientImpl$41$1, reason: invalid class name */
        class AnonymousClass1 extends IDownloadMediaFileCallback.Stub {
            AnonymousClass1() {
            }

            @Override // io.rong.imlib.IDownloadMediaFileCallback
            public void onFileNameChanged(String newFileName) {
                AnonymousClass41.this.val$callback.onFileNameChanged(AnonymousClass41.this.val$fileUniqueId, newFileName);
            }

            @Override // io.rong.imlib.IDownloadMediaFileCallback
            public void onComplete(final String localPath) throws RemoteException {
                if (AnonymousClass41.this.val$ipcCallbackProxy.callback != 0) {
                    RongCoreClientImpl rongCoreClientImpl = RongCoreClientImpl.this;
                    final IpcCallbackProxy ipcCallbackProxy = AnonymousClass41.this.val$ipcCallbackProxy;
                    final String str = AnonymousClass41.this.val$fileUniqueId;
                    rongCoreClientImpl.runOnUiThreadSafety(new Runnable() { // from class: io.rong.imlib.RongCoreClientImpl$41$1$$ExternalSyntheticLambda2
                        @Override // java.lang.Runnable
                        public final void run() {
                            RongCoreClientImpl.AnonymousClass41.AnonymousClass1.lambda$onComplete$0(ipcCallbackProxy, str, localPath);
                        }
                    });
                }
            }

            static /* synthetic */ void lambda$onComplete$0(IpcCallbackProxy ipcCallbackProxy, String str, String str2) {
                if (ipcCallbackProxy.callback != 0) {
                    ((IRongCoreCallback.IDownloadMediaFileCallback) ipcCallbackProxy.callback).onSuccess(str, str2);
                    ipcCallbackProxy.callback = null;
                }
            }

            @Override // io.rong.imlib.IDownloadMediaFileCallback
            public void onFailure(final int errorCode) throws RemoteException {
                if (AnonymousClass41.this.val$ipcCallbackProxy.callback != 0) {
                    RongCoreClientImpl rongCoreClientImpl = RongCoreClientImpl.this;
                    final IpcCallbackProxy ipcCallbackProxy = AnonymousClass41.this.val$ipcCallbackProxy;
                    final String str = AnonymousClass41.this.val$fileUniqueId;
                    rongCoreClientImpl.runOnUiThreadSafety(new Runnable() { // from class: io.rong.imlib.RongCoreClientImpl$41$1$$ExternalSyntheticLambda3
                        @Override // java.lang.Runnable
                        public final void run() {
                            RongCoreClientImpl.AnonymousClass41.AnonymousClass1.lambda$onFailure$1(ipcCallbackProxy, str, errorCode);
                        }
                    });
                }
            }

            static /* synthetic */ void lambda$onFailure$1(IpcCallbackProxy ipcCallbackProxy, String str, int i) {
                if (ipcCallbackProxy.callback != 0) {
                    ((IRongCoreCallback.IDownloadMediaFileCallback) ipcCallbackProxy.callback).onError(str, IRongCoreEnum.CoreErrorCode.valueOf(i));
                    ipcCallbackProxy.callback = null;
                }
            }

            @Override // io.rong.imlib.IDownloadMediaFileCallback
            public void onProgress(final int progress) throws RemoteException {
                RongCoreClientImpl rongCoreClientImpl = RongCoreClientImpl.this;
                final IpcCallbackProxy ipcCallbackProxy = AnonymousClass41.this.val$ipcCallbackProxy;
                final String str = AnonymousClass41.this.val$fileUniqueId;
                rongCoreClientImpl.runOnUiThreadSafety(new Runnable() { // from class: io.rong.imlib.RongCoreClientImpl$41$1$$ExternalSyntheticLambda1
                    @Override // java.lang.Runnable
                    public final void run() {
                        RongCoreClientImpl.AnonymousClass41.AnonymousClass1.lambda$onProgress$2(ipcCallbackProxy, str, progress);
                    }
                });
            }

            static /* synthetic */ void lambda$onProgress$2(IpcCallbackProxy ipcCallbackProxy, String str, int i) {
                if (ipcCallbackProxy.callback != 0) {
                    ((IRongCoreCallback.IDownloadMediaFileCallback) ipcCallbackProxy.callback).onProgress(str, i);
                }
            }

            @Override // io.rong.imlib.IDownloadMediaFileCallback
            public void onCanceled() throws RemoteException {
                if (AnonymousClass41.this.val$ipcCallbackProxy.callback != 0) {
                    RongCoreClientImpl rongCoreClientImpl = RongCoreClientImpl.this;
                    final IpcCallbackProxy ipcCallbackProxy = AnonymousClass41.this.val$ipcCallbackProxy;
                    final String str = AnonymousClass41.this.val$fileUniqueId;
                    rongCoreClientImpl.runOnUiThreadSafety(new Runnable() { // from class: io.rong.imlib.RongCoreClientImpl$41$1$$ExternalSyntheticLambda0
                        @Override // java.lang.Runnable
                        public final void run() {
                            RongCoreClientImpl.AnonymousClass41.AnonymousClass1.lambda$onCanceled$3(ipcCallbackProxy, str);
                        }
                    });
                }
            }

            static /* synthetic */ void lambda$onCanceled$3(IpcCallbackProxy ipcCallbackProxy, String str) {
                if (ipcCallbackProxy.callback != 0) {
                    ((IRongCoreCallback.IDownloadMediaFileCallback) ipcCallbackProxy.callback).onCanceled(str);
                    ipcCallbackProxy.callback = null;
                }
            }
        }

        @Override // io.rong.imlib.IIpcAction
        public void onIpcError(IRongCoreEnum.CoreErrorCode errorCode) {
            RLog.e(RongCoreClientImpl.TAG, "downloadMediaFile" + errorCode);
            RongCoreClientImpl rongCoreClientImpl = RongCoreClientImpl.this;
            final IRongCoreCallback.IDownloadMediaFileCallback iDownloadMediaFileCallback = this.val$callback;
            final String str = this.val$fileUniqueId;
            rongCoreClientImpl.runOnUiThreadSafety(new Runnable() { // from class: io.rong.imlib.RongCoreClientImpl$41$$ExternalSyntheticLambda0
                @Override // java.lang.Runnable
                public final void run() {
                    RongCoreClientImpl.AnonymousClass41.lambda$onIpcError$0(iDownloadMediaFileCallback, str);
                }
            });
        }

        static /* synthetic */ void lambda$onIpcError$0(IRongCoreCallback.IDownloadMediaFileCallback iDownloadMediaFileCallback, String str) {
            if (iDownloadMediaFileCallback != null) {
                iDownloadMediaFileCallback.onError(str, IRongCoreEnum.CoreErrorCode.IPC_DISCONNECT);
            }
        }
    }

    @Override // io.rong.imlib.RongCoreClient
    @TrackPoint(tag = FwLog.DataBuriedTag.A_CANCEL_SEND_MEDIA_MSG)
    public void cancelSendMediaMessage(final Message message, final IRongCoreCallback.OperationCallback callback) {
        HashMap map = new HashMap();
        map.put(PushConst.MESSAGE, message);
        IRongCoreCallback.OperationCallback operationCallbackAdapter = DataBuriedHelper.adapter(callback, FwLog.DataBuriedTag.A_CANCEL_SEND_MEDIA_MSG, "io.rong.imlib.RongCoreClientImpl", "cancelSendMediaMessage", (Boolean) false, (Map<String, Object>) map, (Boolean) true);
        if (!LibParamsVerify.checkInvalid(LibParamsVerify.checkInit(), operationCallbackAdapter) && isCancelSendMediaMesParavalid(message, operationCallbackAdapter)) {
            final IpcCallbackProxy ipcCallbackProxy = new IpcCallbackProxy(operationCallbackAdapter);
            runOnWorkThreadForIpc(new IIpcAction() { // from class: io.rong.imlib.RongCoreClientImpl.42
                @Override // io.rong.imlib.IIpcAction
                public void onAction(IHandler iHandler) throws Exception {
                    iHandler.cancelSendMediaMessage(message, new IRongCoreCallback.DefaultOperationCallback((IpcCallbackProxy<IRongCoreCallback.OperationCallback>) ipcCallbackProxy));
                }

                /* JADX WARN: Multi-variable type inference failed */
                @Override // io.rong.imlib.IIpcAction
                public void onIpcError(IRongCoreEnum.CoreErrorCode errorCode) {
                    RLog.e(RongCoreClientImpl.TAG, "cancelSendMediaMessage" + errorCode);
                    if (ipcCallbackProxy.callback != 0) {
                        ((IRongCoreCallback.OperationCallback) ipcCallbackProxy.callback).onFail(IRongCoreEnum.CoreErrorCode.IPC_DISCONNECT);
                        ipcCallbackProxy.callback = null;
                    }
                }
            });
        }
    }

    private boolean isCancelSendMediaMesParavalid(Message message, IRongCoreCallback.OperationCallback callback) {
        if (message == null) {
            RLog.e(TAG, "message is null。");
            if (callback != null) {
                callback.onFail(IRongCoreEnum.CoreErrorCode.RC_INVALID_PARAMETER_MESSAGE);
            }
            return false;
        }
        if (message.getMessageId() <= 0) {
            RLog.e(TAG, "cancelSendMediaMessage, parameter is abnormal。");
            if (callback != null) {
                callback.onFail(IRongCoreEnum.CoreErrorCode.RC_INVALID_PARAMETER_MESSAGE_ID);
            }
            return false;
        }
        if (!(message.getContent() instanceof MediaMessageContent)) {
            RLog.e(TAG, "cancelSendMediaMessage, MessageContent is abnormal。");
            if (callback != null) {
                callback.onFail(IRongCoreEnum.CoreErrorCode.RC_INVALID_PARAMETER_NOT_MEDIA_MESSAGE);
            }
            return false;
        }
        if (((MediaMessageContent) message.getContent()).getLocalPath() != null) {
            return true;
        }
        RLog.e(TAG, "cancelSendMediaMessage, parameter is abnormal。");
        if (callback != null) {
            callback.onFail(IRongCoreEnum.CoreErrorCode.RC_INVALID_PARAMETER_LOCAL_PATH);
        }
        return false;
    }

    @Override // io.rong.imlib.RongCoreClient
    @TrackPoint(tag = FwLog.DataBuriedTag.A_CANCEL_DOWNLOAD_MEDIA_MSG)
    public void cancelDownloadMediaMessage(final Message message, final IRongCoreCallback.OperationCallback callback) {
        HashMap map = new HashMap();
        map.put(PushConst.MESSAGE, message);
        IRongCoreCallback.OperationCallback operationCallbackAdapter = DataBuriedHelper.adapter(callback, FwLog.DataBuriedTag.A_CANCEL_DOWNLOAD_MEDIA_MSG, "io.rong.imlib.RongCoreClientImpl", "cancelDownloadMediaMessage", (Boolean) false, (Map<String, Object>) map, (Boolean) true);
        if (!LibParamsVerify.checkInvalid(LibParamsVerify.checkInit(), operationCallbackAdapter) && isCancelDownloadMediaMessageParaValid(message, operationCallbackAdapter)) {
            final IpcCallbackProxy ipcCallbackProxy = new IpcCallbackProxy(operationCallbackAdapter);
            runOnWorkThreadForIpc(new IIpcAction() { // from class: io.rong.imlib.RongCoreClientImpl.43
                @Override // io.rong.imlib.IIpcAction
                public void onAction(IHandler iHandler) throws Exception {
                    RongCoreClientImpl.this.downloadMap.remove(Integer.valueOf(message.getMessageId()));
                    iHandler.cancelDownloadMediaMessage(message, new IRongCoreCallback.DefaultOperationCallback((IpcCallbackProxy<IRongCoreCallback.OperationCallback>) ipcCallbackProxy));
                }

                @Override // io.rong.imlib.IIpcAction
                public void onIpcError(IRongCoreEnum.CoreErrorCode errorCode) {
                    RLog.e(RongCoreClientImpl.TAG, "cancelDownloadMediaMessage" + errorCode);
                    ipcDisconnectCallback(ipcCallbackProxy);
                }

                private void ipcDisconnectCallback(IpcCallbackProxy<IRongCoreCallback.OperationCallback> ipcCallbackProxy2) {
                    if (ipcCallbackProxy2.callback != null) {
                        ipcCallbackProxy2.callback.onFail(IRongCoreEnum.CoreErrorCode.IPC_DISCONNECT);
                        ipcCallbackProxy2.callback = null;
                    }
                }
            });
        }
    }

    @Override // io.rong.imlib.RongCoreClient
    public void getPrivateDownloadToken(String fileName, IRongCoreCallback.ResultCallback<String> callback) {
        if (callback == null) {
            return;
        }
        callback.onSuccess("");
    }

    private boolean isCancelDownloadMediaMessageParaValid(Message message, IRongCoreCallback.OperationCallback callback) {
        if (message == null) {
            RLog.e(TAG, "cancelDownloadMediaMessage. message is null");
            if (callback != null) {
                callback.onFail(IRongCoreEnum.CoreErrorCode.RC_INVALID_PARAMETER_MESSAGE);
            }
            return false;
        }
        if (message.getMessageId() <= 0) {
            RLog.e(TAG, "cancelDownloadMediaMessage. Parameter exception.");
            if (callback != null) {
                callback.onFail(IRongCoreEnum.CoreErrorCode.RC_INVALID_PARAMETER_MESSAGE_ID);
            }
            return false;
        }
        if (!(message.getContent() instanceof MediaMessageContent)) {
            RLog.e(TAG, "cancelDownloadMediaMessage. message content is not MediaMessageContent.");
            if (callback != null) {
                callback.onFail(IRongCoreEnum.CoreErrorCode.RC_INVALID_PARAMETER_NOT_MEDIA_MESSAGE);
            }
            return false;
        }
        if (((MediaMessageContent) message.getContent()).getMediaUrl() != null) {
            return true;
        }
        RLog.e(TAG, "cancelDownloadMediaMessage. media url is null.");
        if (callback != null) {
            callback.onFail(IRongCoreEnum.CoreErrorCode.RC_INVALID_PARAMETER_MEDIA_URL);
        }
        return false;
    }

    @Override // io.rong.imlib.RongCoreClient
    @TrackPoint(tag = FwLog.DataBuriedTag.A_GET_MEDIA_UPLOAD_AUTHOR_INFO)
    public void getMediaUploadAuthorInfo(final String fileName, final String url, IRongCoreCallback.ResultCallback<MediaUploadAuthorInfo> callback) {
        HashMap map = new HashMap();
        map.put("fileName", fileName);
        map.put("url", url);
        final IRongCoreCallback.ResultCallback resultCallbackAdapter = DataBuriedHelper.adapter((IRongCoreCallback.ResultCallback) callback, FwLog.DataBuriedTag.A_GET_MEDIA_UPLOAD_AUTHOR_INFO, "io.rong.imlib.RongCoreClientImpl", "getMediaUploadAuthorInfo", (Boolean) false, (Map<String, Object>) map, (Boolean) false);
        runOnCurrentThreadForIpc(new IIpcAction() { // from class: io.rong.imlib.RongCoreClientImpl.44
            @Override // io.rong.imlib.IIpcAction
            public void onAction(IHandler iHandler) throws Exception {
                iHandler.getMediaUploadAuthorInfo(fileName, url, new IResultCallback.Stub() { // from class: io.rong.imlib.RongCoreClientImpl.44.1
                    @Override // io.rong.imlib.IResultCallback
                    public void onComplete(RemoteModelWrap model) throws RemoteException {
                        if (model != null && model.getContent() != null && (model.getContent() instanceof MediaUploadAuthorInfo)) {
                            if (resultCallbackAdapter != null) {
                                resultCallbackAdapter.onCallback((MediaUploadAuthorInfo) model.getContent());
                            }
                        } else if (resultCallbackAdapter != null) {
                            resultCallbackAdapter.onCallback(null);
                        }
                    }

                    @Override // io.rong.imlib.IResultCallback
                    public void onFailure(int errorCode) throws RemoteException {
                        if (resultCallbackAdapter != null) {
                            resultCallbackAdapter.onFail(errorCode);
                        }
                    }
                });
            }

            @Override // io.rong.imlib.IIpcAction
            public void onIpcError(IRongCoreEnum.CoreErrorCode errorCode) {
                IRongCoreCallback.ResultCallback resultCallback = resultCallbackAdapter;
                if (resultCallback != null) {
                    resultCallback.onFail(errorCode);
                }
            }
        });
    }

    @Override // io.rong.imlib.RongCoreClient
    @TrackPoint(tag = FwLog.DataBuriedTag.A_PAUSE_DOWNLOAD_MEDIA_MSG)
    public void pauseDownloadMediaMessage(final Message message, final IRongCoreCallback.OperationCallback callback) {
        HashMap map = new HashMap();
        map.put(PushConst.MESSAGE, message);
        IRongCoreCallback.OperationCallback operationCallbackAdapter = DataBuriedHelper.adapter(callback, FwLog.DataBuriedTag.A_PAUSE_DOWNLOAD_MEDIA_MSG, "io.rong.imlib.RongCoreClientImpl", "pauseDownloadMediaMessage", (Boolean) false, (Map<String, Object>) map, (Boolean) true);
        if (!LibParamsVerify.checkInvalid(LibParamsVerify.checkInit(), operationCallbackAdapter) && isPauseDownloadMediaMesParaValid(message, operationCallbackAdapter)) {
            final IpcCallbackProxy ipcCallbackProxy = new IpcCallbackProxy(operationCallbackAdapter);
            runOnWorkThreadForIpc(new IIpcAction() { // from class: io.rong.imlib.RongCoreClientImpl.45
                @Override // io.rong.imlib.IIpcAction
                public void onAction(IHandler iHandler) throws Exception {
                    RongCoreClientImpl.this.downloadMap.remove(Integer.valueOf(message.getMessageId()));
                    iHandler.pauseTransferMediaMessage(message, new IRongCoreCallback.DefaultOperationCallback((IpcCallbackProxy<IRongCoreCallback.OperationCallback>) ipcCallbackProxy));
                }

                @Override // io.rong.imlib.IIpcAction
                public void onIpcError(IRongCoreEnum.CoreErrorCode errorCode) {
                    RLog.e(RongCoreClientImpl.TAG, "pauseDownloadMediaMessage" + errorCode);
                    ipcDisconnectCallback(ipcCallbackProxy);
                }

                private void ipcDisconnectCallback(IpcCallbackProxy<IRongCoreCallback.OperationCallback> ipcCallbackProxy2) {
                    if (ipcCallbackProxy2.callback != null) {
                        ipcCallbackProxy2.callback.onFail(IRongCoreEnum.CoreErrorCode.IPC_DISCONNECT);
                        ipcCallbackProxy2.callback = null;
                    }
                }
            });
        }
    }

    private boolean isPauseDownloadMediaMesParaValid(Message message, IRongCoreCallback.OperationCallback callback) {
        if (message == null) {
            RLog.e(TAG, "pauseDownloadMediaMessage. message is null。");
            if (callback != null) {
                callback.onFail(IRongCoreEnum.CoreErrorCode.RC_INVALID_PARAMETER_MESSAGE);
            }
            return false;
        }
        if (message.getMessageId() <= 0) {
            RLog.e(TAG, "pauseDownloadMediaMessage. message id is less than 0。");
            if (callback != null) {
                callback.onFail(IRongCoreEnum.CoreErrorCode.RC_INVALID_PARAMETER_MESSAGE_ID);
            }
            return false;
        }
        if (!(message.getContent() instanceof MediaMessageContent)) {
            RLog.e(TAG, "pauseDownloadMediaMessage. message content is not MediaMessageContent。");
            if (callback != null) {
                callback.onFail(IRongCoreEnum.CoreErrorCode.RC_INVALID_PARAMETER_NOT_MEDIA_MESSAGE);
            }
            return false;
        }
        if (((MediaMessageContent) message.getContent()).getMediaUrl() != null) {
            return true;
        }
        RLog.e(TAG, "pauseDownloadMediaMessage. media url is null。");
        if (callback != null) {
            callback.onFail(IRongCoreEnum.CoreErrorCode.RC_INVALID_PARAMETER_MEDIA_URL);
        }
        return false;
    }

    @Override // io.rong.imlib.RongCoreClient
    @TrackPoint(tag = FwLog.DataBuriedTag.A_PAUSE_DOWNLOAD_MEDIA_FILE)
    public void pauseDownloadMediaFile(final String fileUniqueId, final IRongCoreCallback.OperationCallback callback) {
        HashMap map = new HashMap();
        map.put("fileUniqueId", fileUniqueId);
        IRongCoreCallback.OperationCallback operationCallbackAdapter = DataBuriedHelper.adapter(callback, FwLog.DataBuriedTag.A_PAUSE_DOWNLOAD_MEDIA_FILE, "io.rong.imlib.RongCoreClientImpl", "pauseDownloadMediaFile", (Boolean) false, (Map<String, Object>) map, (Boolean) true);
        if (LibParamsVerify.checkInvalid(LibParamsVerify.checkInit(), operationCallbackAdapter)) {
            return;
        }
        if (!LibParamsVerify.isUniqueIdInvalid(fileUniqueId)) {
            final IpcCallbackProxy ipcCallbackProxy = new IpcCallbackProxy(operationCallbackAdapter);
            runOnWorkThreadForIpc(new IIpcAction() { // from class: io.rong.imlib.RongCoreClientImpl.46
                @Override // io.rong.imlib.IIpcAction
                public void onAction(IHandler iHandler) throws Exception {
                    iHandler.pauseTransferMediaFile(fileUniqueId, new IRongCoreCallback.DefaultOperationCallback((IpcCallbackProxy<IRongCoreCallback.OperationCallback>) ipcCallbackProxy));
                }

                /* JADX WARN: Multi-variable type inference failed */
                @Override // io.rong.imlib.IIpcAction
                public void onIpcError(IRongCoreEnum.CoreErrorCode errorCode) {
                    RLog.e(RongCoreClientImpl.TAG, "pauseDownloadMediaFile" + errorCode);
                    if (ipcCallbackProxy.callback != 0) {
                        ((IRongCoreCallback.OperationCallback) ipcCallbackProxy.callback).onFail(IRongCoreEnum.CoreErrorCode.IPC_DISCONNECT);
                    }
                    ipcCallbackProxy.callback = null;
                }
            });
        } else if (operationCallbackAdapter != null) {
            operationCallbackAdapter.onFail(IRongCoreEnum.CoreErrorCode.RC_INVALID_PARAMETER_UNIQUE_ID);
        }
    }

    /* JADX WARN: Multi-variable type inference failed */
    /* JADX WARN: Type inference failed for: r2v1, types: [T, java.lang.Long] */
    @Override // io.rong.imlib.RongCoreClient
    public long getDeltaTime() throws InterruptedException {
        if (this.provider.getService() == null) {
            return 0L;
        }
        if (!ExecutorFactory.isMainThread()) {
            try {
                return this.provider.getService().getDeltaTime();
            } catch (Exception e) {
                RLog.e(TAG, "getDeltaTime", e);
                return 0L;
            }
        }
        final IRongCoreCallback.ResultCallback.Result result = new IRongCoreCallback.ResultCallback.Result();
        result.t = 0L;
        final CountDownLatch countDownLatch = new CountDownLatch(1);
        runOnWorkThreadForIpc(new IIpcAction() { // from class: io.rong.imlib.RongCoreClientImpl.47
            /* JADX WARN: Type inference failed for: r4v1, types: [T, java.lang.Long] */
            @Override // io.rong.imlib.IIpcAction
            public void onAction(IHandler iHandler) throws Exception {
                result.t = Long.valueOf(iHandler.getDeltaTime());
                countDownLatch.countDown();
            }

            @Override // io.rong.imlib.IIpcAction
            public void onIpcError(IRongCoreEnum.CoreErrorCode errorCode) {
                RLog.e(RongCoreClientImpl.TAG, "getDeltaTime" + errorCode);
                countDownLatch.countDown();
            }
        });
        try {
            RLog.i(TAG, "getDeltaTime await result " + countDownLatch.await(1000L, TimeUnit.MILLISECONDS));
        } catch (InterruptedException e2) {
            RLog.e(TAG, "getDeltaTime", e2);
            Thread.currentThread().interrupt();
        }
        return ((Long) result.t).longValue();
    }

    @Override // io.rong.imlib.RongCoreClient
    @TrackPoint(tag = FwLog.DataBuriedTag.A_ADD_TO_BLACK_LIST)
    public void addToBlacklist(final String userId, final IRongCoreCallback.OperationCallback callback) {
        HashMap map = new HashMap();
        map.put("userId", userId);
        IRongCoreCallback.OperationCallback operationCallbackAdapter = DataBuriedHelper.adapter(callback, FwLog.DataBuriedTag.A_ADD_TO_BLACK_LIST, "io.rong.imlib.RongCoreClientImpl", "addToBlacklist", (Boolean) false, (Map<String, Object>) map, (Boolean) true);
        if (LibParamsVerify.checkInvalid(LibParamsVerify.checkInit(), operationCallbackAdapter) || LibParamsVerify.checkInvalid(LibParamsVerify.checkUserId(userId), operationCallbackAdapter) || LibParamsVerify.checkInvalid(LibParamsVerify.checkConnection(), operationCallbackAdapter)) {
            return;
        }
        final IpcCallbackProxy ipcCallbackProxy = new IpcCallbackProxy(operationCallbackAdapter);
        runOnWorkThreadForIpc(new IIpcAction() { // from class: io.rong.imlib.RongCoreClientImpl.48
            @Override // io.rong.imlib.IIpcAction
            public void onAction(IHandler iHandler) throws Exception {
                iHandler.addToBlacklist(userId, new IRongCoreCallback.DefaultOperationCallback((IpcCallbackProxy<IRongCoreCallback.OperationCallback>) ipcCallbackProxy));
            }

            /* JADX WARN: Multi-variable type inference failed */
            @Override // io.rong.imlib.IIpcAction
            public void onIpcError(IRongCoreEnum.CoreErrorCode errorCode) {
                RLog.e(RongCoreClientImpl.TAG, "addToBlacklist" + errorCode);
                if (ipcCallbackProxy.callback != 0) {
                    ((IRongCoreCallback.OperationCallback) ipcCallbackProxy.callback).onFail(IRongCoreEnum.CoreErrorCode.IPC_DISCONNECT);
                    ipcCallbackProxy.callback = null;
                }
            }
        });
    }

    @Override // io.rong.imlib.RongCoreClient
    @TrackPoint(tag = FwLog.DataBuriedTag.A_REMOVE_FROM_BLACK_LIST)
    public void removeFromBlacklist(final String userId, final IRongCoreCallback.OperationCallback callback) {
        HashMap map = new HashMap();
        map.put("userId", userId);
        IRongCoreCallback.OperationCallback operationCallbackAdapter = DataBuriedHelper.adapter(callback, FwLog.DataBuriedTag.A_REMOVE_FROM_BLACK_LIST, "io.rong.imlib.RongCoreClientImpl", "removeFromBlacklist", (Boolean) false, (Map<String, Object>) map, (Boolean) true);
        if (LibParamsVerify.checkInvalid(LibParamsVerify.checkInit(), operationCallbackAdapter) || LibParamsVerify.checkInvalid(LibParamsVerify.checkUserId(userId), operationCallbackAdapter) || LibParamsVerify.checkInvalid(LibParamsVerify.checkConnection(), operationCallbackAdapter)) {
            return;
        }
        final IpcCallbackProxy ipcCallbackProxy = new IpcCallbackProxy(operationCallbackAdapter);
        runOnWorkThreadForIpc(new IIpcAction() { // from class: io.rong.imlib.RongCoreClientImpl.49
            @Override // io.rong.imlib.IIpcAction
            public void onAction(IHandler iHandler) throws Exception {
                iHandler.removeFromBlacklist(userId, new IRongCoreCallback.DefaultOperationCallback((IpcCallbackProxy<IRongCoreCallback.OperationCallback>) ipcCallbackProxy));
            }

            /* JADX WARN: Multi-variable type inference failed */
            @Override // io.rong.imlib.IIpcAction
            public void onIpcError(IRongCoreEnum.CoreErrorCode errorCode) {
                RLog.e(RongCoreClientImpl.TAG, "removeFromBlacklist" + errorCode);
                if (ipcCallbackProxy.callback != 0) {
                    ((IRongCoreCallback.OperationCallback) ipcCallbackProxy.callback).onFail(IRongCoreEnum.CoreErrorCode.IPC_DISCONNECT);
                    ipcCallbackProxy.callback = null;
                }
            }
        });
    }

    @Override // io.rong.imlib.RongCoreClient
    @TrackPoint(tag = FwLog.DataBuriedTag.A_GET_BLACK_LIST_STATUS)
    public void getBlacklistStatus(final String userId, final IRongCoreCallback.ResultCallback<IRongCoreEnum.BlacklistStatus> callback) {
        HashMap map = new HashMap();
        map.put("userId", userId);
        IRongCoreCallback.ResultCallback resultCallbackAdapter = DataBuriedHelper.adapter((IRongCoreCallback.ResultCallback) callback, FwLog.DataBuriedTag.A_GET_BLACK_LIST_STATUS, "io.rong.imlib.RongCoreClientImpl", "getBlacklistStatus", (Boolean) false, (Map<String, Object>) map, (Boolean) false);
        if (resultCallbackAdapter == null) {
            RLog.e(TAG, "getBlacklistStatus callback is null!");
        } else {
            if (LibParamsVerify.checkInvalid(LibParamsVerify.checkInit(), resultCallbackAdapter) || LibParamsVerify.checkInvalid(LibParamsVerify.checkUserId(userId), resultCallbackAdapter) || LibParamsVerify.checkInvalid(LibParamsVerify.checkConnection(), resultCallbackAdapter)) {
                return;
            }
            final IpcCallbackProxy ipcCallbackProxy = new IpcCallbackProxy(resultCallbackAdapter);
            runOnWorkThreadForIpc(new IIpcAction() { // from class: io.rong.imlib.RongCoreClientImpl.50
                @Override // io.rong.imlib.IIpcAction
                public void onAction(IHandler iHandler) throws Exception {
                    iHandler.getBlacklistStatus(userId, new IIntegerCallback.Stub() { // from class: io.rong.imlib.RongCoreClientImpl.50.1
                        /* JADX WARN: Multi-variable type inference failed */
                        @Override // io.rong.imlib.IIntegerCallback
                        public void onComplete(final int result) throws RemoteException {
                            if (ipcCallbackProxy.callback != 0) {
                                ((IRongCoreCallback.ResultCallback) ipcCallbackProxy.callback).onCallback(IRongCoreEnum.BlacklistStatus.setValue(result));
                                ipcCallbackProxy.callback = null;
                            }
                        }

                        /* JADX WARN: Multi-variable type inference failed */
                        @Override // io.rong.imlib.IIntegerCallback
                        public void onFailure(final int errorCode) throws RemoteException {
                            if (ipcCallbackProxy.callback != 0) {
                                ((IRongCoreCallback.ResultCallback) ipcCallbackProxy.callback).onFail(errorCode);
                                ipcCallbackProxy.callback = null;
                            }
                        }
                    });
                }

                @Override // io.rong.imlib.IIpcAction
                public void onIpcError(IRongCoreEnum.CoreErrorCode errorCode) {
                    RLog.e(RongCoreClientImpl.TAG, "getBlacklistStatus" + errorCode);
                    ipccallbackFail(ipcCallbackProxy);
                }

                private void ipccallbackFail(IpcCallbackProxy<IRongCoreCallback.ResultCallback<IRongCoreEnum.BlacklistStatus>> ipcCallbackProxy2) {
                    if (ipcCallbackProxy2.callback != null) {
                        ipcCallbackProxy2.callback.onFail(IRongCoreEnum.CoreErrorCode.IPC_DISCONNECT);
                        ipcCallbackProxy2.callback = null;
                    }
                }
            });
        }
    }

    @Override // io.rong.imlib.RongCoreClient
    @TrackPoint(tag = FwLog.DataBuriedTag.A_GET_BLACK_LIST)
    public void getBlacklist(final IRongCoreCallback.GetBlacklistCallback callback) {
        IRongCoreCallback.GetBlacklistCallback getBlacklistCallbackAdapter = DataBuriedHelper.adapter(callback, FwLog.DataBuriedTag.A_GET_BLACK_LIST, "io.rong.imlib.RongCoreClientImpl", "getBlacklist", (Boolean) false, (Map<String, Object>) new HashMap(), (Boolean) false);
        if (getBlacklistCallbackAdapter == null) {
            RLog.i(TAG, "getBlacklist callback is null");
        } else {
            if (LibParamsVerify.checkInvalid(LibParamsVerify.checkInit(), getBlacklistCallbackAdapter) || LibParamsVerify.checkInvalid(LibParamsVerify.checkConnection(), getBlacklistCallbackAdapter)) {
                return;
            }
            final IpcCallbackProxy ipcCallbackProxy = new IpcCallbackProxy(getBlacklistCallbackAdapter);
            runOnWorkThreadForIpc(new IIpcAction() { // from class: io.rong.imlib.RongCoreClientImpl.51
                @Override // io.rong.imlib.IIpcAction
                public void onAction(IHandler iHandler) throws Exception {
                    iHandler.getBlacklist(new IStringCallback.Stub() { // from class: io.rong.imlib.RongCoreClientImpl.51.1
                        /* JADX WARN: Multi-variable type inference failed */
                        @Override // io.rong.imlib.IStringCallback
                        public void onComplete(final String result) throws RemoteException {
                            if (ipcCallbackProxy.callback == 0) {
                                return;
                            }
                            String[] strArrSplit = new String[0];
                            if (!TextUtils.isEmpty(result)) {
                                strArrSplit = result.split(SignParameters.NEW_LINE);
                            }
                            ((IRongCoreCallback.ResultCallback) ipcCallbackProxy.callback).onSuccess(strArrSplit);
                            ipcCallbackProxy.callback = null;
                        }

                        /* JADX WARN: Multi-variable type inference failed */
                        @Override // io.rong.imlib.IStringCallback
                        public void onFailure(final int errorCode) throws RemoteException {
                            if (ipcCallbackProxy.callback == 0) {
                                return;
                            }
                            ((IRongCoreCallback.ResultCallback) ipcCallbackProxy.callback).onFail(errorCode);
                            ipcCallbackProxy.callback = null;
                        }
                    });
                }

                @Override // io.rong.imlib.IIpcAction
                public void onIpcError(IRongCoreEnum.CoreErrorCode errorCode) {
                    RLog.e(RongCoreClientImpl.TAG, "getBlacklist" + errorCode);
                    ipccallbackDisconnect(ipcCallbackProxy, errorCode);
                }

                private void ipccallbackDisconnect(IpcCallbackProxy<IRongCoreCallback.ResultCallback<String[]>> ipcCallbackProxy2, IRongCoreEnum.CoreErrorCode errorCode) {
                    if (ipcCallbackProxy2.callback != null) {
                        ipcCallbackProxy2.callback.onFail(errorCode);
                        ipcCallbackProxy2.callback = null;
                    }
                }
            });
        }
    }

    @Override // io.rong.imlib.RongCoreClient
    public void setNotificationQuietHours(final String startTime, final int spanMinutes, final IRongCoreCallback.OperationCallback callback) {
        ChannelClient.getInstance().setNotificationQuietHoursLevel(startTime, spanMinutes, IRongCoreEnum.PushNotificationQuietHoursLevel.PUSH_NOTIFICATION_QUIET_HOURS_LEVEL_MENTION_MESSAGE, callback);
    }

    @Override // io.rong.imlib.RongCoreClient
    public void removeNotificationQuietHours(final IRongCoreCallback.OperationCallback callback) {
        ChannelClient.getInstance().removeNotificationQuietHours(callback);
    }

    @Override // io.rong.imlib.RongCoreClient
    public long getSendTimeByMessageId(int messageId) {
        try {
            if (this.provider.getService() == null) {
                RLog.e(TAG, "getSendTimeByMessageId provider.getService() is null!");
                return 0L;
            }
            return this.provider.getService().getSendTimeByMessageId(messageId);
        } catch (Exception e) {
            RLog.e(TAG, "getSendTimeByMessageId", e);
            return 0L;
        }
    }

    @Override // io.rong.imlib.RongCoreClient
    public void getNotificationQuietHours(final IRongCoreCallback.GetNotificationQuietHoursCallback callback) {
        ChannelClient.getInstance().getNotificationQuietHoursLevel(new IRongCoreCallback.GetNotificationQuietHoursCallbackEx() { // from class: io.rong.imlib.RongCoreClientImpl.52
            @Override // io.rong.imlib.IRongCoreCallback.GetNotificationQuietHoursCallbackEx
            public void onSuccess(String startTime, int spanMinutes, IRongCoreEnum.PushNotificationQuietHoursLevel level) {
                IRongCoreCallback.GetNotificationQuietHoursCallback getNotificationQuietHoursCallback = callback;
                if (getNotificationQuietHoursCallback != null) {
                    getNotificationQuietHoursCallback.onSuccess(startTime, spanMinutes);
                }
            }

            @Override // io.rong.imlib.IRongCoreCallback.GetNotificationQuietHoursCallbackEx, io.rong.imlib.IRongCoreCallback.ResultCallback
            public void onError(IRongCoreEnum.CoreErrorCode coreErrorCode) {
                IRongCoreCallback.GetNotificationQuietHoursCallback getNotificationQuietHoursCallback = callback;
                if (getNotificationQuietHoursCallback != null) {
                    getNotificationQuietHoursCallback.onError(coreErrorCode);
                }
            }
        });
    }

    private void setIPCLogListener() {
        runOnCurrentThreadForIpc(new IIpcAction() { // from class: io.rong.imlib.RongCoreClientImpl.53
            @Override // io.rong.imlib.IIpcAction
            public void onAction(IHandler iHandler) throws Exception {
                RongCoreClientImpl.this.initMainProcessLogListener(iHandler);
            }

            @Override // io.rong.imlib.IIpcAction
            public void onIpcError(IRongCoreEnum.CoreErrorCode errorCode) {
                RLog.e(RongCoreClientImpl.TAG, "setIPCLogListener" + errorCode);
            }
        });
    }

    /* JADX INFO: Access modifiers changed from: private */
    public void initMainProcessLogListener(final IHandler iHandler) {
        FwLog.setProxyWriter(new IFwLogWriter() { // from class: io.rong.imlib.RongCoreClientImpl$$ExternalSyntheticLambda0
            @Override // io.rong.common.fwlog.IFwLogWriter
            public final void write(int i, int i2, String str, String str2, long j, boolean z) {
                LogThreadPool.getInstance().execute(new IAction() { // from class: io.rong.imlib.RongCoreClientImpl$$ExternalSyntheticLambda3
                    @Override // io.rong.imlib.thread.IAction
                    public final void action() throws RemoteException {
                        iHandler.writeFwLog(i, i2, str, str2, j, z);
                    }
                });
            }
        });
    }

    @Override // io.rong.imlib.RongCoreClient
    public void switchAppKey(final String appKey) {
        RLog.d(TAG, "switchAppKey.");
        if (TextUtils.isEmpty(appKey) || appKey.equals(SingletonHolder.sInstance.mAppKey)) {
            RLog.e(TAG, "switchAppKey is null or nochange");
        } else {
            runOnCurrentThreadForIpc(new IIpcAction() { // from class: io.rong.imlib.RongCoreClientImpl.54
                @Override // io.rong.imlib.IIpcAction
                public void onAction(IHandler iHandler) throws Exception {
                    if (SystemUtils.isValidAppKey(appKey)) {
                        RongCoreClientImpl.invalidTokenInfo.clear();
                        try {
                            iHandler.switchAppKey(appKey, DeviceUtils.getDeviceId(RongCoreClientImpl.this.mContext));
                        } catch (RemoteException e) {
                            RLog.e(RongCoreClientImpl.TAG, "switchAppKey", e);
                        }
                        RongCoreClientImpl.this.mAppKey = null;
                        if (RongCoreClientImpl.mInitOption.isEnablePush()) {
                            RongCoreClientImpl.clearServerInfo();
                            RongPushClient.stopService(RongCoreClientImpl.this.mContext);
                            return;
                        }
                        return;
                    }
                    RLog.e(RongCoreClientImpl.TAG, "appKey is invalid");
                }

                @Override // io.rong.imlib.IIpcAction
                public void onIpcError(IRongCoreEnum.CoreErrorCode errorCode) {
                    RLog.e(RongCoreClientImpl.TAG, "switchAppKey" + errorCode);
                }
            });
        }
    }

    /* JADX INFO: Access modifiers changed from: private */
    public static void clearServerInfo() {
        mInitOption.setNaviServer(null);
        mInitOption.setFileServer(null);
    }

    @Override // io.rong.imlib.RongCoreClient
    public void setOnReceiveDestructionMessageListener(IRongCoreListener.OnReceiveDestructionMessageListener listener) {
        this.mOnReceiveDestructionMessageListener = listener;
    }

    @Override // io.rong.imlib.RongCoreClient
    public void recallMessage(final Message message, final String pushContent, final IRongCoreCallback.ResultCallback<RecallNotificationMessage> callback) {
        recallMessage(message, new RecallMessageOption(false, false, (message == null || message.getMessageConfig() == null) ? false : message.getMessageConfig().isDisableNotification()), pushContent, new IRongCoreCallback.ResultCallback<Message>() { // from class: io.rong.imlib.RongCoreClientImpl.55
            @Override // io.rong.imlib.IRongCoreCallback.ResultCallback
            public void onSuccess(Message message2) {
                if (message2.getContent() instanceof RecallNotificationMessage) {
                    callback.onSuccess((RecallNotificationMessage) message2.getContent());
                } else {
                    callback.onError(IRongCoreEnum.CoreErrorCode.UNKNOWN);
                }
            }

            @Override // io.rong.imlib.IRongCoreCallback.ResultCallback
            public void onError(IRongCoreEnum.CoreErrorCode e) {
                callback.onError(e);
            }
        });
    }

    @Override // io.rong.imlib.RongCoreClient
    @TrackPoint(tag = FwLog.DataBuriedTag.A_RECALL_UG_MSG)
    public void recallMessage(final Message message, final RecallMessageOption option, final String pushContent, final IRongCoreCallback.ResultCallback<Message> callback) {
        HashMap map = new HashMap();
        map.put(PushConst.MESSAGE, message);
        map.put("option", option);
        map.put("pushContent", pushContent);
        final IRongCoreCallback.ResultCallback resultCallbackAdapter = DataBuriedHelper.adapter((IRongCoreCallback.ResultCallback) callback, FwLog.DataBuriedTag.A_RECALL_UG_MSG, "io.rong.imlib.RongCoreClientImpl", "recallMessage", (Boolean) false, (Map<String, Object>) map, (Boolean) true);
        if (LibParamsVerify.checkInvalid(LibParamsVerify.checkInit(), resultCallbackAdapter) || LibParamsVerify.checkInvalid(LibParamsVerify.checkConnection(), resultCallbackAdapter)) {
            return;
        }
        runOnWorkThreadForIpc(new IIpcAction() { // from class: io.rong.imlib.RongCoreClientImpl.56
            @Override // io.rong.imlib.IIpcAction
            public void onAction(final IHandler iHandler) throws Exception {
                final String objectName;
                MessageTag messageTag = (MessageTag) RecallCommandMessage.class.getAnnotation(MessageTag.class);
                String strValue = messageTag != null ? messageTag.value() : "";
                Message message2 = message;
                if (message2 == null || message2.getConversationType() == null || TextUtils.isEmpty(message.getTargetId()) || message.getContent() == null) {
                    RLog.e(RongCoreClientImpl.TAG, "recallMessage message is null");
                    IRongCoreCallback.ResultCallback resultCallback = resultCallbackAdapter;
                    if (resultCallback != null) {
                        resultCallback.onError(IRongCoreEnum.CoreErrorCode.RC_RECALL_PARAMETER_INVALID);
                        return;
                    }
                    return;
                }
                final RecallCommandMessage recallCommandMessage = new RecallCommandMessage(message.getUId());
                if (message.getConversationType() != null) {
                    recallCommandMessage.setConversationType(message.getConversationType().getValue());
                }
                recallCommandMessage.setTargetId(message.getTargetId());
                recallCommandMessage.setSentTime(message.getSentTime());
                recallCommandMessage.setUserInfo(message.getContent().getUserInfo());
                recallCommandMessage.setExtra(message.getContent().getExtra());
                recallCommandMessage.setAdmin(option.isAdmin());
                recallCommandMessage.setDelete(option.isDelete());
                byte[] bArrEncode = recallCommandMessage.encode();
                MessageTagInfo messageTagInfo = RongCoreClientImpl.this.getMessageTagInfo(message.getContent());
                if (messageTagInfo != null && !TextUtils.isEmpty(messageTagInfo.value())) {
                    objectName = messageTagInfo.value();
                } else {
                    objectName = message.getObjectName();
                }
                iHandler.recallMessage(strValue, bArrEncode, pushContent, message, option.isDisableNotification(), new IOperationCallback.Stub() { // from class: io.rong.imlib.RongCoreClientImpl.56.1
                    @Override // io.rong.imlib.IOperationCallback
                    public void onComplete() throws RemoteException {
                        if (recallCommandMessage.isDelete()) {
                            RongCoreClientImpl.this.deleteMessages(new int[]{message.getMessageId()}, null);
                            if (resultCallbackAdapter != null) {
                                resultCallbackAdapter.onCallback(message);
                                return;
                            }
                            return;
                        }
                        RecallNotificationMessage recallNotificationMessage = new RecallNotificationMessage(RongCoreClientImpl.this.getCurrentUserId(), message.getSentTime(), objectName, recallCommandMessage.isAdmin(), recallCommandMessage.isDelete());
                        MessageContent content = message.getContent();
                        if (content instanceof TextMessage) {
                            recallNotificationMessage.setRecallContent(((TextMessage) content).getContent());
                            recallNotificationMessage.setRecallActionTime(System.currentTimeMillis());
                        }
                        recallNotificationMessage.setUserInfo(recallCommandMessage.getUserInfo());
                        recallNotificationMessage.setOriginalMessageContent(content);
                        recallNotificationMessage.setExtra(recallCommandMessage.getExtra());
                        byte[] bArrEncode2 = recallNotificationMessage.encode();
                        MessageTag messageTag2 = (MessageTag) RecallNotificationMessage.class.getAnnotation(MessageTag.class);
                        iHandler.setMessageContent(message.getMessageId(), bArrEncode2, messageTag2 != null ? messageTag2.value() : "", "");
                        if (resultCallbackAdapter != null) {
                            if (messageTag2 != null) {
                                message.setObjectName(messageTag2.value());
                            } else {
                                message.setObjectName("RC:RcNtf");
                            }
                            message.setContent(recallNotificationMessage);
                            resultCallbackAdapter.onCallback(message);
                        }
                    }

                    @Override // io.rong.imlib.IOperationCallback
                    public void onFailure(int errorCode) throws RemoteException {
                        if (resultCallbackAdapter != null) {
                            resultCallbackAdapter.onFail(IRongCoreEnum.CoreErrorCode.valueOf(errorCode));
                        }
                    }
                });
            }

            @Override // io.rong.imlib.IIpcAction
            public void onIpcError(IRongCoreEnum.CoreErrorCode errorCode) {
                RLog.e(RongCoreClientImpl.TAG, "recallMessage" + errorCode);
                IRongCoreCallback.ResultCallback resultCallback = resultCallbackAdapter;
                if (resultCallback != null) {
                    resultCallback.onError(IRongCoreEnum.CoreErrorCode.IPC_DISCONNECT);
                }
            }
        });
    }

    @Override // io.rong.imlib.RongCoreClient
    public void sendMediaMessage(final Message message, final String pushContent, final String pushData, final IRongCoreCallback.ISendMediaMessageCallback callback) {
        sendMediaMessage(message, pushContent, pushData, new SendMessageOption(), callback);
    }

    @Override // io.rong.imlib.RongCoreClient
    @TrackPoint(tag = FwLog.DataBuriedTag.A_SEND_MEDIA_MSG)
    public void sendMediaMessage(final Message message, final String pushContent, final String pushData, final SendMessageOption option, final IRongCoreCallback.ISendMediaMessageCallback callback) {
        HashMap map = new HashMap();
        map.put(PushConst.MESSAGE, message);
        map.put("pushContent", pushContent);
        map.put("pushData", pushData);
        map.put("option", option);
        IRongCoreCallback.ISendMediaMessageCallback iSendMediaMessageCallbackAdapter = DataBuriedHelper.adapter(callback, FwLog.DataBuriedTag.A_SEND_MEDIA_MSG, "io.rong.imlib.RongCoreClientImpl", "sendMediaMessage", (Boolean) false, (Map<String, Object>) map, (Boolean) true);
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
        if (!(message.getContent() instanceof MediaMessageContent)) {
            RLog.e(TAG, "sendMediaMessage. message content is not MediaMessageContent。");
            if (iSendMediaMessageCallbackAdapter != null) {
                iSendMediaMessageCallbackAdapter.onError(message, IRongCoreEnum.CoreErrorCode.RC_INVALID_PARAMETER_NOT_MEDIA_MESSAGE);
                return;
            }
            return;
        }
        updateMessageNeedReceiptValue(message, getMessageTagInfo(message.getContent()));
        MediaMessageContent mediaMessageContent = (MediaMessageContent) message.getContent();
        if (isBySendMessage(mediaMessageContent)) {
            sendMessage(message, pushContent, pushData, iSendMediaMessageCallbackAdapter);
            return;
        }
        if (!FileUtils.isFileExistsWithUri(this.mContext, mediaMessageContent.getLocalPath())) {
            RLog.e(TAG, "localPath does not exist!");
            if (iSendMediaMessageCallbackAdapter != null) {
                iSendMediaMessageCallbackAdapter.onError(message, IRongCoreEnum.CoreErrorCode.RC_INVALID_PARAMETER_LOCAL_PATH);
                return;
            }
            return;
        }
        runOnWorkThreadForIpc(new AnonymousClass57(new IpcCallbackProxy(iSendMediaMessageCallbackAdapter), message, pushContent, pushData, option));
    }

    /* renamed from: io.rong.imlib.RongCoreClientImpl$57, reason: invalid class name */
    class AnonymousClass57 implements IIpcAction {
        final /* synthetic */ IpcCallbackProxy val$ipcCallbackProxy;
        final /* synthetic */ Message val$message;
        final /* synthetic */ SendMessageOption val$option;
        final /* synthetic */ String val$pushContent;
        final /* synthetic */ String val$pushData;

        AnonymousClass57(final IpcCallbackProxy val$ipcCallbackProxy, final Message val$message, final String val$pushContent, final String val$pushData, final SendMessageOption val$option) {
            this.val$ipcCallbackProxy = val$ipcCallbackProxy;
            this.val$message = val$message;
            this.val$pushContent = val$pushContent;
            this.val$pushData = val$pushData;
            this.val$option = val$option;
        }

        @Override // io.rong.imlib.IIpcAction
        public void onAction(IHandler iHandler) throws Exception {
            iHandler.sendMediaMessageOption(this.val$message, this.val$pushContent, this.val$pushData, this.val$option, new ISendMediaMessageCallback.Stub() { // from class: io.rong.imlib.RongCoreClientImpl.57.1
                @Override // io.rong.imlib.ISendMediaMessageCallback
                public void onAttached(final Message message) throws RemoteException {
                    RongCoreClientImpl.this.runOnUiThreadSafety(new Runnable() { // from class: io.rong.imlib.RongCoreClientImpl.57.1.1
                        @Override // java.lang.Runnable
                        public void run() {
                            if (AnonymousClass57.this.val$ipcCallbackProxy.callback != 0) {
                                ((IRongCoreCallback.ISendMediaMessageCallback) AnonymousClass57.this.val$ipcCallbackProxy.callback).onAttached(message);
                            }
                        }
                    });
                }

                @Override // io.rong.imlib.ISendMediaMessageCallback
                public void onProgress(final Message message, final int progress) throws RemoteException {
                    RongCoreClientImpl.this.runOnUiThreadSafety(new Runnable() { // from class: io.rong.imlib.RongCoreClientImpl.57.1.2
                        @Override // java.lang.Runnable
                        public void run() {
                            if (AnonymousClass57.this.val$ipcCallbackProxy.callback != 0) {
                                ((IRongCoreCallback.ISendMediaMessageCallback) AnonymousClass57.this.val$ipcCallbackProxy.callback).onProgress(message, progress);
                            }
                        }
                    });
                }

                @Override // io.rong.imlib.ISendMediaMessageCallback
                public void onSuccess(final Message message) throws RemoteException {
                    RongCoreClientImpl.this.runOnUiThreadSafety(new Runnable() { // from class: io.rong.imlib.RongCoreClientImpl.57.1.3
                        @Override // java.lang.Runnable
                        public void run() {
                            if (AnonymousClass57.this.val$ipcCallbackProxy.callback != 0) {
                                ((IRongCoreCallback.ISendMediaMessageCallback) AnonymousClass57.this.val$ipcCallbackProxy.callback).onSuccess(message);
                                AnonymousClass57.this.val$ipcCallbackProxy.callback = null;
                            }
                        }
                    });
                }

                @Override // io.rong.imlib.ISendMediaMessageCallback
                public void onError(final Message message, final int errorCode) throws RemoteException {
                    RongCoreClientImpl.this.runOnUiThreadSafety(new Runnable() { // from class: io.rong.imlib.RongCoreClientImpl.57.1.4
                        @Override // java.lang.Runnable
                        public void run() {
                            if (AnonymousClass57.this.val$ipcCallbackProxy.callback != 0) {
                                ((IRongCoreCallback.ISendMediaMessageCallback) AnonymousClass57.this.val$ipcCallbackProxy.callback).onError(message, IRongCoreEnum.CoreErrorCode.valueOf(errorCode));
                                AnonymousClass57.this.val$ipcCallbackProxy.callback = null;
                            }
                        }
                    });
                }

                @Override // io.rong.imlib.ISendMediaMessageCallback
                public void onCanceled(final Message message) throws RemoteException {
                    RongCoreClientImpl.this.runOnUiThreadSafety(new Runnable() { // from class: io.rong.imlib.RongCoreClientImpl.57.1.5
                        @Override // java.lang.Runnable
                        public void run() {
                            if (AnonymousClass57.this.val$ipcCallbackProxy.callback != 0) {
                                ((IRongCoreCallback.ISendMediaMessageCallback) AnonymousClass57.this.val$ipcCallbackProxy.callback).onCanceled(message);
                                AnonymousClass57.this.val$ipcCallbackProxy.callback = null;
                            }
                        }
                    });
                }
            });
        }

        @Override // io.rong.imlib.IIpcAction
        public void onIpcError(IRongCoreEnum.CoreErrorCode errorCode) {
            RLog.e(RongCoreClientImpl.TAG, "sendMediaMessage" + errorCode);
            if (this.val$ipcCallbackProxy.callback != 0) {
                ((IRongCoreCallback.ISendMediaMessageCallback) this.val$ipcCallbackProxy.callback).onError(this.val$message, IRongCoreEnum.CoreErrorCode.IPC_DISCONNECT);
                this.val$ipcCallbackProxy.callback = null;
            }
        }
    }

    private boolean isBySendMessage(MediaMessageContent mediaMessageContent) {
        boolean z = mediaMessageContent instanceof CombineV2Message;
        if (z || mediaMessageContent.getMediaUrl() == null) {
            return z && TextUtils.isEmpty(((CombineV2Message) mediaMessageContent).getJsonMsgKey());
        }
        return true;
    }

    @Override // io.rong.imlib.RongCoreClient
    public void sendMessage(final Conversation.ConversationType type, final String targetId, final MessageContent content, final String pushContent, final String pushData, IRongCoreCallback.ISendMessageCallback callback) {
        ChannelClient.getInstance().sendMessage(type, targetId, "", content, pushContent, pushData, callback);
    }

    @Override // io.rong.imlib.RongCoreClient
    public void sendMessage(Message message, String pushContent, String pushData, IRongCoreCallback.ISendMessageCallback callback) {
        sendMessage(message, pushContent, pushData, null, callback);
    }

    @Override // io.rong.imlib.RongCoreClient
    @TrackPoint(tag = FwLog.DataBuriedTag.A_SEND_MSG)
    public void sendMessage(final Message message, final String pushContent, final String pushData, final SendMessageOption option, final IRongCoreCallback.ISendMessageCallback callback) {
        HashMap map = new HashMap();
        map.put(PushConst.MESSAGE, message);
        map.put("pushContent", pushContent);
        map.put("pushData", pushData);
        map.put("option", option);
        IRongCoreCallback.ISendMessageCallback iSendMessageCallbackAdapter = DataBuriedHelper.adapter(callback, FwLog.DataBuriedTag.A_SEND_MSG, "io.rong.imlib.RongCoreClientImpl", "sendMessage", (Boolean) false, (Map<String, Object>) map, (Boolean) true);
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
        MessageContent content = message.getContent();
        if ((content instanceof MediaMessageContent) && ((MediaMessageContent) content).getMediaUrl() == null) {
            RLog.w(TAG, "Use sendMediaMessage to send subclass of RCMediaMessageContent.");
        }
        MessageTagInfo messageTagInfo = getMessageTagInfo(content);
        if (messageTagInfo == null || TextUtils.isEmpty(messageTagInfo.value())) {
            RLog.e(TAG, "sendMessage Custom messages have no annotated information.");
            FwLog.write(3, 0, FwLog.LogTag.L_SEND_MESSAGES_S.getTag(), "the tag of this message is empty! className", message.getContent().getClass().getCanonicalName());
            if (iSendMessageCallbackAdapter != null) {
                iSendMessageCallbackAdapter.onError(message, IRongCoreEnum.CoreErrorCode.RC_INVALID_PARAMETER_MSG_TAG);
                return;
            }
            return;
        }
        updateMessageNeedReceiptValue(message, messageTagInfo);
        if (TypingMessageManager.getInstance().isShowMessageTyping() && !(content instanceof TypingStatusMessage) && !(content instanceof ReadReceiptMessage)) {
            TypingMessageManager.getInstance().setTypingEnd(message.getConversationType(), message.getTargetId(), message.getChannelId());
        }
        runOnWorkThreadForIpc(new AnonymousClass58(message, pushContent, pushData, option, new IpcCallbackProxy(iSendMessageCallbackAdapter), messageTagInfo));
    }

    /* renamed from: io.rong.imlib.RongCoreClientImpl$58, reason: invalid class name */
    class AnonymousClass58 implements IIpcAction {
        final /* synthetic */ IpcCallbackProxy val$ipcCallbackProxy;
        final /* synthetic */ Message val$message;
        final /* synthetic */ MessageTagInfo val$msgTag;
        final /* synthetic */ SendMessageOption val$option;
        final /* synthetic */ String val$pushContent;
        final /* synthetic */ String val$pushData;

        AnonymousClass58(final Message val$message, final String val$pushContent, final String val$pushData, final SendMessageOption val$option, final IpcCallbackProxy val$ipcCallbackProxy, final MessageTagInfo val$msgTag) {
            this.val$message = val$message;
            this.val$pushContent = val$pushContent;
            this.val$pushData = val$pushData;
            this.val$option = val$option;
            this.val$ipcCallbackProxy = val$ipcCallbackProxy;
            this.val$msgTag = val$msgTag;
        }

        @Override // io.rong.imlib.IIpcAction
        public void onAction(IHandler iHandler) throws Exception {
            iHandler.sendMessageOption(this.val$message, this.val$pushContent, this.val$pushData, this.val$option, new ISendMessageCallback.Stub() { // from class: io.rong.imlib.RongCoreClientImpl.58.1
                @Override // io.rong.imlib.ISendMessageCallback
                public void onAttached(final Message msg) throws RemoteException {
                    RongCoreClientImpl.this.runOnUiThreadSafety(new Runnable() { // from class: io.rong.imlib.RongCoreClientImpl.58.1.1
                        @Override // java.lang.Runnable
                        public void run() {
                            if (AnonymousClass58.this.val$ipcCallbackProxy.callback != 0) {
                                ((IRongCoreCallback.ISendMessageCallback) AnonymousClass58.this.val$ipcCallbackProxy.callback).onAttached(msg);
                            }
                        }
                    });
                }

                @Override // io.rong.imlib.ISendMessageCallback
                public void onSuccess(final Message msg) throws RemoteException {
                    RongCoreClientImpl.this.runOnUiThreadSafety(new Runnable() { // from class: io.rong.imlib.RongCoreClientImpl.58.1.2
                        @Override // java.lang.Runnable
                        public void run() {
                            if (AnonymousClass58.this.val$ipcCallbackProxy.callback != 0) {
                                ((IRongCoreCallback.ISendMessageCallback) AnonymousClass58.this.val$ipcCallbackProxy.callback).onSuccess(msg);
                                AnonymousClass58.this.val$ipcCallbackProxy.callback = null;
                            }
                        }
                    });
                }

                @Override // io.rong.imlib.ISendMessageCallback
                public void onError(final Message msg, final int errorCode) throws RemoteException {
                    RongCoreClientImpl.this.runOnUiThreadSafety(new Runnable() { // from class: io.rong.imlib.RongCoreClientImpl.58.1.3
                        @Override // java.lang.Runnable
                        public void run() {
                            FwLog.write(4, 0, FwLog.LogTag.L_SEND_MESSAGES_S.getTag(), "messageId|errorCode|objName|className", Integer.valueOf(msg.getMessageId()), Integer.valueOf(errorCode), AnonymousClass58.this.val$msgTag.value(), AnonymousClass58.this.val$message.getContent().getClass().getCanonicalName());
                            if (AnonymousClass58.this.val$ipcCallbackProxy.callback != 0) {
                                ((IRongCoreCallback.ISendMessageCallback) AnonymousClass58.this.val$ipcCallbackProxy.callback).onError(msg, IRongCoreEnum.CoreErrorCode.valueOf(errorCode));
                                AnonymousClass58.this.val$ipcCallbackProxy.callback = null;
                            }
                        }
                    });
                }
            });
        }

        @Override // io.rong.imlib.IIpcAction
        public void onIpcError(IRongCoreEnum.CoreErrorCode errorCode) {
            RLog.e(RongCoreClientImpl.TAG, "sendMessage exception : " + errorCode);
            if (this.val$ipcCallbackProxy.callback != 0) {
                FwLog.write(4, 0, FwLog.LogTag.L_SEND_MESSAGES_S.getTag(), "messageId|errorCode", Integer.valueOf(this.val$message.getMessageId()), Integer.valueOf(IRongCoreEnum.CoreErrorCode.IPC_DISCONNECT.getValue()));
                ((IRongCoreCallback.ISendMessageCallback) this.val$ipcCallbackProxy.callback).onError(this.val$message, IRongCoreEnum.CoreErrorCode.IPC_DISCONNECT);
                this.val$ipcCallbackProxy.callback = null;
            }
        }
    }

    @Override // io.rong.imlib.RongCoreClient
    public void sendDirectionalMediaMessage(final Message message, final String[] userIds, final String pushContent, final String pushData, final IRongCoreCallback.ISendMediaMessageCallback callback) {
        ChannelClient.getInstance().sendDirectionalMediaMessage(message, userIds, pushContent, pushData, callback);
    }

    @Override // io.rong.imlib.RongCoreClient
    @TrackPoint(tag = FwLog.DataBuriedTag.A_SEND_MEDIA_MSG)
    public void sendMediaMessage(final Message message, final String pushContent, final String pushData, final IRongCoreCallback.ISendMediaMessageCallbackWithUploader callback) {
        HashMap map = new HashMap();
        map.put(PushConst.MESSAGE, message);
        map.put("pushContent", pushContent);
        map.put("pushData", pushData);
        final IRongCoreCallback.ISendMediaMessageCallbackWithUploader iSendMediaMessageCallbackWithUploaderAdapter = DataBuriedHelper.adapter(callback, FwLog.DataBuriedTag.A_SEND_MEDIA_MSG, "io.rong.imlib.RongCoreClientImpl", "sendMediaMessage", (Boolean) false, (Map<String, Object>) map, (Boolean) true);
        if (LibParamsVerify.checkInvalid(LibParamsVerify.checkInit(), message, iSendMediaMessageCallbackWithUploaderAdapter)) {
            return;
        }
        IRongCoreEnum.CoreErrorCode coreErrorCodeCheckSendMessage = LibParamsVerify.checkSendMessage(message);
        if (LibParamsVerify.checkInvalid(coreErrorCodeCheckSendMessage)) {
            if (iSendMediaMessageCallbackWithUploaderAdapter != null) {
                iSendMediaMessageCallbackWithUploaderAdapter.onError(message, coreErrorCodeCheckSendMessage);
                return;
            }
            return;
        }
        if (!(message.getContent() instanceof MediaMessageContent)) {
            RLog.e(TAG, "sendMediaMessage. message content is not MediaMessageContent。");
            if (iSendMediaMessageCallbackWithUploaderAdapter != null) {
                iSendMediaMessageCallbackWithUploaderAdapter.onError(message, IRongCoreEnum.CoreErrorCode.RC_INVALID_PARAMETER_NOT_MEDIA_MESSAGE);
                return;
            }
            return;
        }
        if (!FileUtils.isFileExistsWithUri(this.mContext, ((MediaMessageContent) message.getContent()).getLocalPath())) {
            RLog.e(TAG, "Media file does not exist!");
            if (iSendMediaMessageCallbackWithUploaderAdapter != null) {
                iSendMediaMessageCallbackWithUploaderAdapter.onError(message, IRongCoreEnum.CoreErrorCode.RC_INVALID_PARAMETER_LOCAL_PATH);
                return;
            }
            return;
        }
        updateMessageNeedReceiptValue(message, getMessageTagInfo(message.getContent()));
        insertSettingMessage(message, new IRongCoreCallback.ResultCallback<Message>() { // from class: io.rong.imlib.RongCoreClientImpl.59
            @Override // io.rong.imlib.IRongCoreCallback.ResultCallback
            public void onSuccess(Message message2) {
                message2.setSentStatus(Message.SentStatus.SENDING);
                RongCoreClientImpl.this.setMessageSentStatus(message2, null);
                IRongCoreCallback.ISendMediaMessageCallbackWithUploader iSendMediaMessageCallbackWithUploader = iSendMediaMessageCallbackWithUploaderAdapter;
                if (iSendMediaMessageCallbackWithUploader != null) {
                    iSendMediaMessageCallbackWithUploader.onAttached(message2, new IRongCoreCallback.MediaMessageUploader(message2, pushContent, pushData, new SendMessageOption(), iSendMediaMessageCallbackWithUploaderAdapter));
                }
            }

            @Override // io.rong.imlib.IRongCoreCallback.ResultCallback
            public void onError(IRongCoreEnum.CoreErrorCode e) {
                IRongCoreCallback.ISendMediaMessageCallbackWithUploader iSendMediaMessageCallbackWithUploader = iSendMediaMessageCallbackWithUploaderAdapter;
                if (iSendMediaMessageCallbackWithUploader != null) {
                    iSendMediaMessageCallbackWithUploader.onError(message, IRongCoreEnum.CoreErrorCode.RC_MSG_SEND_FAIL);
                }
            }
        });
    }

    @Override // io.rong.imlib.RongCoreClient
    @TrackPoint(tag = FwLog.DataBuriedTag.A_SEND_MEDIA_MSG)
    public void sendMediaMessage(final Message message, final String pushContent, final String pushData, final SendMessageOption option, final IRongCoreCallback.ISendMediaMessageCallbackWithUploader callback) {
        HashMap map = new HashMap();
        map.put(PushConst.MESSAGE, message);
        map.put("pushContent", pushContent);
        map.put("pushData", pushData);
        map.put("option", option);
        final IRongCoreCallback.ISendMediaMessageCallbackWithUploader iSendMediaMessageCallbackWithUploaderAdapter = DataBuriedHelper.adapter(callback, FwLog.DataBuriedTag.A_SEND_MEDIA_MSG, "io.rong.imlib.RongCoreClientImpl", "sendMediaMessage", (Boolean) false, (Map<String, Object>) map, (Boolean) true);
        if (LibParamsVerify.checkInvalid(LibParamsVerify.checkInit(), message, iSendMediaMessageCallbackWithUploaderAdapter)) {
            return;
        }
        IRongCoreEnum.CoreErrorCode coreErrorCodeCheckSendMessage = LibParamsVerify.checkSendMessage(message);
        if (LibParamsVerify.checkInvalid(coreErrorCodeCheckSendMessage)) {
            if (iSendMediaMessageCallbackWithUploaderAdapter != null) {
                iSendMediaMessageCallbackWithUploaderAdapter.onError(message, coreErrorCodeCheckSendMessage);
                return;
            }
            return;
        }
        if (!(message.getContent() instanceof MediaMessageContent)) {
            RLog.e(TAG, "sendMediaMessage. message content is not MediaMessageContent。");
            if (iSendMediaMessageCallbackWithUploaderAdapter != null) {
                iSendMediaMessageCallbackWithUploaderAdapter.onError(message, IRongCoreEnum.CoreErrorCode.RC_INVALID_PARAMETER_NOT_MEDIA_MESSAGE);
                return;
            }
            return;
        }
        if (!FileUtils.isFileExistsWithUri(this.mContext, ((MediaMessageContent) message.getContent()).getLocalPath())) {
            RLog.e(TAG, "Media file does not exist!");
            if (iSendMediaMessageCallbackWithUploaderAdapter != null) {
                iSendMediaMessageCallbackWithUploaderAdapter.onError(message, IRongCoreEnum.CoreErrorCode.RC_INVALID_PARAMETER_LOCAL_PATH);
                return;
            }
            return;
        }
        updateMessageNeedReceiptValue(message, getMessageTagInfo(message.getContent()));
        insertSettingMessage(message, new IRongCoreCallback.ResultCallback<Message>() { // from class: io.rong.imlib.RongCoreClientImpl.60
            @Override // io.rong.imlib.IRongCoreCallback.ResultCallback
            public void onSuccess(Message message2) {
                message2.setSentStatus(Message.SentStatus.SENDING);
                RongCoreClientImpl.this.setMessageSentStatus(message2, null);
                IRongCoreCallback.ISendMediaMessageCallbackWithUploader iSendMediaMessageCallbackWithUploader = iSendMediaMessageCallbackWithUploaderAdapter;
                if (iSendMediaMessageCallbackWithUploader != null) {
                    iSendMediaMessageCallbackWithUploader.onAttached(message2, new IRongCoreCallback.MediaMessageUploader(message2, pushContent, pushData, option, iSendMediaMessageCallbackWithUploaderAdapter));
                }
            }

            @Override // io.rong.imlib.IRongCoreCallback.ResultCallback
            public void onError(IRongCoreEnum.CoreErrorCode e) {
                IRongCoreCallback.ISendMediaMessageCallbackWithUploader iSendMediaMessageCallbackWithUploader = iSendMediaMessageCallbackWithUploaderAdapter;
                if (iSendMediaMessageCallbackWithUploader != null) {
                    iSendMediaMessageCallbackWithUploader.onError(message, IRongCoreEnum.CoreErrorCode.RC_MSG_SEND_FAIL);
                }
            }
        });
    }

    @Override // io.rong.imlib.RongCoreClient
    @TrackPoint(tag = FwLog.DataBuriedTag.A_SEND_READ_RECEIPT_REQUEST)
    public void sendReadReceiptRequest(final Message message, final IRongCoreCallback.OperationCallback callback) {
        HashMap map = new HashMap();
        map.put(PushConst.MESSAGE, message);
        final IRongCoreCallback.OperationCallback operationCallbackAdapter = DataBuriedHelper.adapter(callback, FwLog.DataBuriedTag.A_SEND_READ_RECEIPT_REQUEST, "io.rong.imlib.RongCoreClientImpl", "sendReadReceiptRequest", (Boolean) false, (Map<String, Object>) map, (Boolean) true);
        if (LibParamsVerify.checkInvalid(LibParamsVerify.checkInit(), operationCallbackAdapter)) {
            return;
        }
        if (message == null) {
            if (operationCallbackAdapter != null) {
                operationCallbackAdapter.onFail(IRongCoreEnum.CoreErrorCode.RC_INVALID_PARAMETER_MESSAGE);
                return;
            }
            return;
        }
        if (!Conversation.ConversationType.GROUP.equals(message.getConversationType()) && !Conversation.ConversationType.DISCUSSION.equals(message.getConversationType())) {
            RLog.w(TAG, "only group and discussion could send read receipt request.");
            if (operationCallbackAdapter != null) {
                operationCallbackAdapter.onFail(IRongCoreEnum.CoreErrorCode.RC_INVALID_PARAMETER_CONVERSATION_TYPE_NOT_SUPPORT);
                return;
            }
            return;
        }
        if (this.provider.getService() == null) {
            ipcDisconnectCallback(operationCallbackAdapter);
            return;
        }
        ReadReceiptV2Manager.GroupReadReceiptVersion groupReadReceiptVersionValueOf = ReadReceiptV2Manager.GroupReadReceiptVersion.UNKNOWN;
        try {
            groupReadReceiptVersionValueOf = ReadReceiptV2Manager.GroupReadReceiptVersion.valueOf(this.provider.getService().getCachedReadReceiptVersion());
        } catch (RemoteException e) {
            RLog.e(TAG, "sendReadReceiptRequest", e);
        }
        if (groupReadReceiptVersionValueOf != ReadReceiptV2Manager.GroupReadReceiptVersion.GROUP_READ_RECEIPT_V1) {
            if (operationCallbackAdapter != null) {
                operationCallbackAdapter.onFail(IRongCoreEnum.CoreErrorCode.RC_GROUP_READ_RECEIPT_VERSION_NOT_SUPPORT);
            }
        } else {
            if (LibParamsVerify.checkInvalid(LibParamsVerify.checkConnection(), operationCallbackAdapter)) {
                return;
            }
            ChannelClient.getInstance().sendMessage(message.getConversationType(), message.getTargetId(), message.getChannelId(), new ReadReceiptRequestMessage(message.getUId()), null, null, new IRongCoreCallback.ISendMessageCallback() { // from class: io.rong.imlib.RongCoreClientImpl.61
                @Override // io.rong.imlib.IRongCoreCallback.ISendMessageCallback
                public void onAttached(Message msg) {
                }

                @Override // io.rong.imlib.IRongCoreCallback.ISendMessageCallback
                public void onSuccess(Message msg) {
                    RongCoreClientImpl.this.runOnCurrentThreadForIpc(new IIpcAction() { // from class: io.rong.imlib.RongCoreClientImpl.61.1
                        @Override // io.rong.imlib.IIpcAction
                        public void onAction(IHandler iHandler) throws Exception {
                            ReadReceiptInfo readReceiptInfo = message.getReadReceiptInfo();
                            if (readReceiptInfo == null) {
                                readReceiptInfo = new ReadReceiptInfo();
                                message.setReadReceiptInfo(readReceiptInfo);
                            }
                            readReceiptInfo.setIsReadReceiptMessage(true);
                            iHandler.updateReadReceiptRequestInfo(message.getUId(), readReceiptInfo.toJSON().toString());
                            if (operationCallbackAdapter != null) {
                                operationCallbackAdapter.onSuccess();
                            }
                        }

                        @Override // io.rong.imlib.IIpcAction
                        public void onIpcError(IRongCoreEnum.CoreErrorCode errorCode) {
                            RLog.e(RongCoreClientImpl.TAG, "sendReadReceiptRequest" + errorCode);
                            RongCoreClientImpl.this.ipcDisconnectCallback(operationCallbackAdapter);
                        }
                    });
                }

                @Override // io.rong.imlib.IRongCoreCallback.ISendMessageCallback
                public void onError(Message msg, IRongCoreEnum.CoreErrorCode coreErrorCode) {
                    IRongCoreCallback.OperationCallback operationCallback = operationCallbackAdapter;
                    if (operationCallback != null) {
                        operationCallback.onError(coreErrorCode);
                    }
                }
            });
        }
    }

    @Override // io.rong.imlib.RongCoreClient
    public void setSyncConversationReadStatusListener(IRongCoreListener.SyncConversationReadStatusListener listener) {
        this.mSyncConversationReadStatusListener = listener;
    }

    @Override // io.rong.imlib.RongCoreClient
    @TrackPoint(tag = FwLog.DataBuriedTag.A_GET_VENDOR_TOKEN)
    public void getVendorToken(final IRongCoreCallback.ResultCallback<String> callback) {
        IRongCoreCallback.ResultCallback resultCallbackAdapter = DataBuriedHelper.adapter((IRongCoreCallback.ResultCallback) callback, FwLog.DataBuriedTag.A_GET_VENDOR_TOKEN, "io.rong.imlib.RongCoreClientImpl", "getVendorToken", (Boolean) false, (Map<String, Object>) new HashMap(), (Boolean) false);
        if (resultCallbackAdapter == null) {
            RLog.e(TAG, "getVendorToken callback is null");
        } else {
            if (LibParamsVerify.checkInvalid(LibParamsVerify.checkInit(), resultCallbackAdapter) || LibParamsVerify.checkInvalid(LibParamsVerify.checkConnection(), resultCallbackAdapter)) {
                return;
            }
            final IpcCallbackProxy ipcCallbackProxy = new IpcCallbackProxy(resultCallbackAdapter);
            runOnWorkThreadForIpc(new IIpcAction() { // from class: io.rong.imlib.RongCoreClientImpl.62
                @Override // io.rong.imlib.IIpcAction
                public void onAction(IHandler iHandler) throws Exception {
                    iHandler.getVendorToken(new IStringCallback.Stub() { // from class: io.rong.imlib.RongCoreClientImpl.62.1
                        /* JADX WARN: Multi-variable type inference failed */
                        @Override // io.rong.imlib.IStringCallback
                        public void onComplete(String string) throws RemoteException {
                            if (ipcCallbackProxy.callback != 0) {
                                ((IRongCoreCallback.ResultCallback) ipcCallbackProxy.callback).onCallback(string);
                                ipcCallbackProxy.callback = null;
                            }
                        }

                        /* JADX WARN: Multi-variable type inference failed */
                        @Override // io.rong.imlib.IStringCallback
                        public void onFailure(int errorCode) throws RemoteException {
                            if (ipcCallbackProxy.callback != 0) {
                                ((IRongCoreCallback.ResultCallback) ipcCallbackProxy.callback).onFail(IRongCoreEnum.CoreErrorCode.valueOf(errorCode));
                                ipcCallbackProxy.callback = null;
                            }
                        }
                    });
                }

                @Override // io.rong.imlib.IIpcAction
                public void onIpcError(IRongCoreEnum.CoreErrorCode errorCode) {
                    RLog.e(RongCoreClientImpl.TAG, "getVendorToken" + errorCode);
                    ipcDisconnectCallback(ipcCallbackProxy);
                }

                private void ipcDisconnectCallback(IpcCallbackProxy<IRongCoreCallback.ResultCallback<String>> ipcCallbackProxy2) {
                    if (ipcCallbackProxy2.callback != null) {
                        ipcCallbackProxy2.callback.onFail(IRongCoreEnum.CoreErrorCode.IPC_DISCONNECT);
                        ipcCallbackProxy2.callback = null;
                    }
                }
            });
        }
    }

    @Override // io.rong.imlib.RongCoreClient
    @TrackPoint(tag = FwLog.DataBuriedTag.A_SET_PUSH_LANGUAGE)
    public void setPushLanguage(final IRongCoreEnum.PushLanguage language, final IRongCoreCallback.OperationCallback callback) {
        HashMap map = new HashMap();
        map.put("language", language);
        IRongCoreCallback.OperationCallback operationCallbackAdapter = DataBuriedHelper.adapter(callback, FwLog.DataBuriedTag.A_SET_PUSH_LANGUAGE, "io.rong.imlib.RongCoreClientImpl", "setPushLanguage", (Boolean) false, (Map<String, Object>) map, (Boolean) true);
        if (LibParamsVerify.checkInvalid(LibParamsVerify.checkInit(), operationCallbackAdapter)) {
            return;
        }
        if (language == null) {
            RLog.d(TAG, "setPushLanguage language is null");
            operationCallbackAdapter.onFail(IRongCoreEnum.CoreErrorCode.RC_INVALID_PARAMETER_LANGUAGE);
        } else {
            if (LibParamsVerify.checkInvalid(LibParamsVerify.checkConnection(), operationCallbackAdapter)) {
                return;
            }
            setPushSetting(PushSettings.PUSH_SETTINGS_LANGUAGE, language.getMsg(), operationCallbackAdapter);
        }
    }

    @Override // io.rong.imlib.RongCoreClient
    public void setDatabaseOperationTimeThreshold(int milliseconds) {
        if (this.provider.getService() != null) {
            try {
                this.provider.getService().SetDataBaseLogConfig(milliseconds);
            } catch (RemoteException e) {
                e.printStackTrace();
            }
        }
        this.mDataBaseOperationTimeThreshold = milliseconds;
    }

    private void setPushSetting(final PushSettings status, final String value, IRongCoreCallback.OperationCallback callback) {
        final IpcCallbackProxy ipcCallbackProxy = new IpcCallbackProxy(callback);
        runOnWorkThreadForIpc(new IIpcAction() { // from class: io.rong.imlib.RongCoreClientImpl.63
            @Override // io.rong.imlib.IIpcAction
            public void onAction(IHandler iHandler) throws Exception {
                iHandler.setPushSetting(status.getValue(), value, new IOperationCallback.Stub() { // from class: io.rong.imlib.RongCoreClientImpl.63.1
                    /* JADX WARN: Multi-variable type inference failed */
                    @Override // io.rong.imlib.IOperationCallback
                    public void onComplete() throws RemoteException {
                        if (ipcCallbackProxy.callback != 0) {
                            ((IRongCoreCallback.OperationCallback) ipcCallbackProxy.callback).onCallback();
                            ipcCallbackProxy.callback = null;
                        }
                    }

                    /* JADX WARN: Multi-variable type inference failed */
                    @Override // io.rong.imlib.IOperationCallback
                    public void onFailure(int errorCode) throws RemoteException {
                        if (ipcCallbackProxy.callback != 0) {
                            ((IRongCoreCallback.OperationCallback) ipcCallbackProxy.callback).onFail(IRongCoreEnum.CoreErrorCode.valueOf(errorCode));
                            ipcCallbackProxy.callback = null;
                        }
                    }
                });
            }

            @Override // io.rong.imlib.IIpcAction
            public void onIpcError(IRongCoreEnum.CoreErrorCode errorCode) {
                RLog.e(RongCoreClientImpl.TAG, "setPushSetting" + errorCode);
                ipcProxyDisconnectCallback(ipcCallbackProxy);
            }

            private void ipcProxyDisconnectCallback(IpcCallbackProxy<IRongCoreCallback.OperationCallback> ipcCallbackProxy2) {
                if (ipcCallbackProxy2.callback != null) {
                    ipcCallbackProxy2.callback.onFail(IRongCoreEnum.CoreErrorCode.IPC_DISCONNECT);
                    ipcCallbackProxy2.callback = null;
                }
            }
        });
    }

    @Override // io.rong.imlib.RongCoreClient
    @TrackPoint(tag = FwLog.DataBuriedTag.A_SET_PUSH_LANGUAGE_CODE)
    public void setPushLanguageCode(final String language, final IRongCoreCallback.OperationCallback callback) {
        HashMap map = new HashMap();
        map.put("language", language);
        IRongCoreCallback.OperationCallback operationCallbackAdapter = DataBuriedHelper.adapter(callback, FwLog.DataBuriedTag.A_SET_PUSH_LANGUAGE_CODE, "io.rong.imlib.RongCoreClientImpl", "setPushLanguageCode", (Boolean) false, (Map<String, Object>) map, (Boolean) true);
        if (LibParamsVerify.checkInvalid(LibParamsVerify.checkInit(), operationCallbackAdapter)) {
            return;
        }
        if (TextUtils.isEmpty(language)) {
            RLog.d(TAG, "setPushLanguageCode language is empty");
            operationCallbackAdapter.onFail(IRongCoreEnum.CoreErrorCode.RC_INVALID_PARAMETER_LANGUAGE);
        } else {
            if (LibParamsVerify.checkInvalid(LibParamsVerify.checkConnection(), operationCallbackAdapter)) {
                return;
            }
            setPushSetting(PushSettings.PUSH_SETTINGS_LANGUAGE, language, operationCallbackAdapter);
        }
    }

    @Override // io.rong.imlib.RongCoreClient
    @TrackPoint(tag = FwLog.DataBuriedTag.A_SET_PUSH_CONTENT_SHOW_STATUS)
    public void setPushContentShowStatus(boolean showStatus, IRongCoreCallback.OperationCallback callback) {
        HashMap map = new HashMap();
        map.put("showStatus", Boolean.valueOf(showStatus));
        IRongCoreCallback.OperationCallback operationCallbackAdapter = DataBuriedHelper.adapter(callback, FwLog.DataBuriedTag.A_SET_PUSH_CONTENT_SHOW_STATUS, "io.rong.imlib.RongCoreClientImpl", "setPushContentShowStatus", (Boolean) false, (Map<String, Object>) map, (Boolean) true);
        if (LibParamsVerify.checkInvalid(LibParamsVerify.checkInit(), operationCallbackAdapter) || LibParamsVerify.checkInvalid(LibParamsVerify.checkConnection(), operationCallbackAdapter)) {
            return;
        }
        setPushSetting(PushSettings.PUSH_SETTINGS_SHOW_CONTENT, (showStatus ? PushStatus.STATUS_ON : PushStatus.STATUS_OFF).getValue(), operationCallbackAdapter);
        PushCacheHelper.getInstance().setPushContentShowStatus(this.mContext, showStatus);
    }

    @Override // io.rong.imlib.RongCoreClient
    @TrackPoint(tag = FwLog.DataBuriedTag.A_SET_PUSH_RECEIVE_STATUS)
    public void setPushReceiveStatus(boolean receiveStatus, IRongCoreCallback.OperationCallback callback) {
        HashMap map = new HashMap();
        map.put("receiveStatus", Boolean.valueOf(receiveStatus));
        IRongCoreCallback.OperationCallback operationCallbackAdapter = DataBuriedHelper.adapter(callback, FwLog.DataBuriedTag.A_SET_PUSH_RECEIVE_STATUS, "io.rong.imlib.RongCoreClientImpl", "setPushReceiveStatus", (Boolean) false, (Map<String, Object>) map, (Boolean) true);
        if (LibParamsVerify.checkInvalid(LibParamsVerify.checkInit(), operationCallbackAdapter) || LibParamsVerify.checkInvalid(LibParamsVerify.checkConnection(), operationCallbackAdapter)) {
            return;
        }
        setPushSetting(PushSettings.PUSH_SETTINGS_RECEIVE, (receiveStatus ? PushStatus.STATUS_ON : PushStatus.STATUS_OFF).getValue(), operationCallbackAdapter);
    }

    @Override // io.rong.imlib.RongCoreClient
    @TrackPoint(tag = FwLog.DataBuriedTag.A_GET_PUSH_LANGUAGE)
    public void getPushLanguage(final IRongCoreCallback.ResultCallback<IRongCoreEnum.PushLanguage> callback) {
        final IRongCoreCallback.ResultCallback resultCallbackAdapter = DataBuriedHelper.adapter((IRongCoreCallback.ResultCallback) callback, FwLog.DataBuriedTag.A_GET_PUSH_LANGUAGE, "io.rong.imlib.RongCoreClientImpl", "getPushLanguage", (Boolean) false, (Map<String, Object>) new HashMap(), (Boolean) false);
        if (resultCallbackAdapter == null) {
            RLog.e(TAG, "getPushLanguage callback is null!");
        } else {
            if (LibParamsVerify.checkInvalid(LibParamsVerify.checkInit(), resultCallbackAdapter)) {
                return;
            }
            runOnWorkThreadForIpc(new IIpcAction() { // from class: io.rong.imlib.RongCoreClientImpl.64
                @Override // io.rong.imlib.IIpcAction
                public void onAction(IHandler iHandler) throws Exception {
                    iHandler.getPushSetting(PushSettings.PUSH_SETTINGS_LANGUAGE.getValue(), new IStringCallback.Stub() { // from class: io.rong.imlib.RongCoreClientImpl.64.1
                        @Override // io.rong.imlib.IStringCallback
                        public void onComplete(String string) throws RemoteException {
                            if (TextUtils.isEmpty(string)) {
                                resultCallbackAdapter.onFail(IRongCoreEnum.CoreErrorCode.UNKNOWN);
                                return;
                            }
                            if (string.equalsIgnoreCase(IRongCoreEnum.PushLanguage.EN_US.getMsg())) {
                                resultCallbackAdapter.onCallback(IRongCoreEnum.PushLanguage.EN_US);
                            } else if (string.equalsIgnoreCase(IRongCoreEnum.PushLanguage.AR_SA.getMsg())) {
                                resultCallbackAdapter.onCallback(IRongCoreEnum.PushLanguage.AR_SA);
                            } else {
                                resultCallbackAdapter.onCallback(IRongCoreEnum.PushLanguage.ZH_CN);
                            }
                        }

                        @Override // io.rong.imlib.IStringCallback
                        public void onFailure(int coreErrorCode) throws RemoteException {
                            resultCallbackAdapter.onFail(IRongCoreEnum.CoreErrorCode.valueOf(coreErrorCode));
                        }
                    });
                }

                @Override // io.rong.imlib.IIpcAction
                public void onIpcError(IRongCoreEnum.CoreErrorCode errorCode) {
                    RLog.e(RongCoreClientImpl.TAG, "getIRongCoreEnum.PushLanguage " + errorCode);
                    resultCallbackAdapter.onFail(IRongCoreEnum.CoreErrorCode.IPC_DISCONNECT);
                }
            });
        }
    }

    @Override // io.rong.imlib.RongCoreClient
    @TrackPoint(tag = FwLog.DataBuriedTag.A_GET_PUSH_RECEIVE_STATUS)
    public void getPushReceiveStatus(final IRongCoreCallback.ResultCallback<Boolean> callback) {
        final IRongCoreCallback.ResultCallback resultCallbackAdapter = DataBuriedHelper.adapter((IRongCoreCallback.ResultCallback) callback, FwLog.DataBuriedTag.A_GET_PUSH_RECEIVE_STATUS, "io.rong.imlib.RongCoreClientImpl", "getPushReceiveStatus", (Boolean) false, (Map<String, Object>) new HashMap(), (Boolean) false);
        if (resultCallbackAdapter == null) {
            RLog.e(TAG, "getPushReceiveStatus callback is null!");
        } else {
            if (LibParamsVerify.checkInvalid(LibParamsVerify.checkInit(), resultCallbackAdapter)) {
                return;
            }
            runOnWorkThreadForIpc(new IIpcAction() { // from class: io.rong.imlib.RongCoreClientImpl.65
                @Override // io.rong.imlib.IIpcAction
                public void onAction(IHandler iHandler) throws Exception {
                    iHandler.getPushSetting(PushSettings.PUSH_SETTINGS_RECEIVE.getValue(), new IStringCallback.Stub() { // from class: io.rong.imlib.RongCoreClientImpl.65.1
                        @Override // io.rong.imlib.IStringCallback
                        public void onComplete(String string) throws RemoteException {
                            resultCallbackAdapter.onCallback(Boolean.valueOf(TextUtils.equals(string, PushStatus.STATUS_ON.getValue())));
                        }

                        @Override // io.rong.imlib.IStringCallback
                        public void onFailure(int coreErrorCode) throws RemoteException {
                            resultCallbackAdapter.onFail(IRongCoreEnum.CoreErrorCode.valueOf(coreErrorCode));
                        }
                    });
                }

                @Override // io.rong.imlib.IIpcAction
                public void onIpcError(IRongCoreEnum.CoreErrorCode errorCode) {
                    RLog.e(RongCoreClientImpl.TAG, "getPushReceiveStatus " + errorCode);
                    resultCallbackAdapter.onFail(errorCode);
                }
            });
        }
    }

    @Override // io.rong.imlib.RongCoreClient
    @TrackPoint(tag = FwLog.DataBuriedTag.A_GET_OFFLINE_MSG_DURATION)
    public void getOfflineMessageDuration(final IRongCoreCallback.ResultCallback<String> callback) {
        final IRongCoreCallback.ResultCallback resultCallbackAdapter = DataBuriedHelper.adapter((IRongCoreCallback.ResultCallback) callback, FwLog.DataBuriedTag.A_GET_OFFLINE_MSG_DURATION, "io.rong.imlib.RongCoreClientImpl", "getOfflineMessageDuration", (Boolean) false, (Map<String, Object>) new HashMap(), (Boolean) false);
        if (LibParamsVerify.checkInvalid(LibParamsVerify.checkInit(), resultCallbackAdapter)) {
            return;
        }
        runOnWorkThreadForIpc(new IIpcAction() { // from class: io.rong.imlib.RongCoreClientImpl.66
            @Override // io.rong.imlib.IIpcAction
            public void onAction(IHandler iHandler) throws Exception {
                iHandler.getOfflineMessageDuration(new ChannelClientImpl.StringCallback(resultCallbackAdapter));
            }

            @Override // io.rong.imlib.IIpcAction
            public void onIpcError(IRongCoreEnum.CoreErrorCode errorCode) {
                RLog.e(RongCoreClientImpl.TAG, "getOfflineMessageDuration" + errorCode);
                IRongCoreCallback.ResultCallback resultCallback = resultCallbackAdapter;
                if (resultCallback != null) {
                    resultCallback.onFail(IRongCoreEnum.CoreErrorCode.IPC_DISCONNECT);
                }
            }
        });
    }

    @Override // io.rong.imlib.RongCoreClient
    @TrackPoint(tag = FwLog.DataBuriedTag.A_SET_OFFLINE_MSG_DURATION)
    public void setOfflineMessageDuration(final int duration, final IRongCoreCallback.ResultCallback<Long> callback) {
        HashMap map = new HashMap();
        map.put("duration", Integer.valueOf(duration));
        IRongCoreCallback.ResultCallback resultCallbackAdapter = DataBuriedHelper.adapter((IRongCoreCallback.ResultCallback) callback, FwLog.DataBuriedTag.A_SET_OFFLINE_MSG_DURATION, "io.rong.imlib.RongCoreClientImpl", "setOfflineMessageDuration", (Boolean) false, (Map<String, Object>) map, (Boolean) true);
        if (duration < 1 || duration > 7) {
            RLog.e(TAG, "setOfflineMessageDuration Parameter is error!");
            if (resultCallbackAdapter != null) {
                resultCallbackAdapter.onFail(IRongCoreEnum.CoreErrorCode.RC_INVALID_PARAMETER_OFFLINE_DURATION);
                return;
            }
            return;
        }
        if (LibParamsVerify.checkInvalid(LibParamsVerify.checkInit(), resultCallbackAdapter)) {
            return;
        }
        final IpcCallbackProxy ipcCallbackProxy = new IpcCallbackProxy(resultCallbackAdapter);
        runOnWorkThreadForIpc(new IIpcAction() { // from class: io.rong.imlib.RongCoreClientImpl.67
            @Override // io.rong.imlib.IIpcAction
            public void onAction(IHandler iHandler) throws Exception {
                iHandler.setOfflineMessageDuration(String.valueOf(duration), new ILongCallback.Stub() { // from class: io.rong.imlib.RongCoreClientImpl.67.1
                    /* JADX WARN: Multi-variable type inference failed */
                    @Override // io.rong.imlib.ILongCallback
                    public void onComplete(final long result) throws RemoteException {
                        if (ipcCallbackProxy.callback != 0) {
                            ((IRongCoreCallback.ResultCallback) ipcCallbackProxy.callback).onCallback(Long.valueOf(result));
                            ipcCallbackProxy.callback = null;
                        }
                    }

                    /* JADX WARN: Multi-variable type inference failed */
                    @Override // io.rong.imlib.ILongCallback
                    public void onFailure(final int errorCode) throws RemoteException {
                        if (ipcCallbackProxy.callback != 0) {
                            ((IRongCoreCallback.ResultCallback) ipcCallbackProxy.callback).onFail(IRongCoreEnum.CoreErrorCode.valueOf(errorCode));
                            ipcCallbackProxy.callback = null;
                        }
                    }
                });
            }

            @Override // io.rong.imlib.IIpcAction
            public void onIpcError(IRongCoreEnum.CoreErrorCode errorCode) {
                RLog.e(RongCoreClientImpl.TAG, "setOfflineMessageDuration" + errorCode);
                ipcDisconnectCallback(ipcCallbackProxy);
            }

            private void ipcDisconnectCallback(IpcCallbackProxy<IRongCoreCallback.ResultCallback<Long>> ipcCallbackProxy2) {
                if (ipcCallbackProxy2.callback != null) {
                    ipcCallbackProxy2.callback.onFail(IRongCoreEnum.CoreErrorCode.IPC_DISCONNECT);
                    ipcCallbackProxy2.callback = null;
                }
            }
        });
    }

    @Override // io.rong.imlib.RongCoreClient
    public void setAppVer(String appVer) {
        this.appVer = appVer;
        FwLog.write(4, 0, FwLog.LogTag.A_APP_VER_S.getTag(), "ver", appVer);
    }

    @Override // io.rong.imlib.RongCoreClient
    public void setPingTimeOut(int time) {
        RLog.d(TAG, "setPingTimeOut:" + time);
        this.pingTimeout = time;
    }

    @Override // io.rong.imlib.RongCoreClient
    public void enableSingleProcess(boolean enable) {
        if (enable) {
            this.processMode = IRongCoreEnum.ProcessModeEnum.SINGLE;
        } else {
            this.processMode = IRongCoreEnum.ProcessModeEnum.MULTI;
        }
    }

    Context getContext() {
        return this.mContext;
    }

    String getAppKey() {
        return this.mAppKey;
    }

    boolean isBackupCorruptedDb() {
        return this.mIsBackupCorruptedDb;
    }

    int getPingTimeout() {
        return this.pingTimeout;
    }

    String getSoDir() {
        return this.soDir;
    }

    boolean isInForeground() {
        return isInForeground;
    }

    StatusListener getStatusListener() {
        return this.mStatusListener;
    }

    IRongCoreListener.ConnectionStatusListener.ConnectionStatus getConnectionStatus() {
        return this.mConnectionStatus;
    }

    @Override // io.rong.imlib.RongCoreClient
    public boolean setProxy(final RCIMProxy proxy) {
        IRongCoreListener.ConnectionStatusListener.ConnectionStatus currentConnectionStatus = getCurrentConnectionStatus();
        if (currentConnectionStatus.equals(IRongCoreListener.ConnectionStatusListener.ConnectionStatus.CONNECTING) || currentConnectionStatus.equals(IRongCoreListener.ConnectionStatusListener.ConnectionStatus.CONNECTED) || currentConnectionStatus.equals(IRongCoreListener.ConnectionStatusListener.ConnectionStatus.SUSPEND)) {
            RLog.d(TAG, "setProxy: current status can not set proxy,current status = " + currentConnectionStatus);
            return false;
        }
        if (proxy != null && proxy.isValid()) {
            IMProxyManager.getInstance().setRCIMProxy(proxy);
            FwLog.write(4, 0, FwLog.LogTag.A_SET_PROXY_O.getTag(), "proxy|host|port|userName|password", 0, proxy.getHost(), Integer.valueOf(proxy.getPort()), proxy.getUserName(), proxy.getPassword());
        } else {
            String tag = FwLog.LogTag.A_REMOVE_PROXY_O.getTag();
            Object[] objArr = new Object[5];
            objArr[0] = 0;
            objArr[1] = proxy == null ? null : proxy.getHost();
            objArr[2] = Integer.valueOf(proxy == null ? -1 : proxy.getPort());
            objArr[3] = proxy == null ? null : proxy.getUserName();
            objArr[4] = proxy == null ? null : proxy.getPassword();
            FwLog.write(4, 0, tag, "proxy|host|port|userName|password", objArr);
            IMProxyManager.getInstance().setRCIMProxy(null);
        }
        runOnWorkThreadForIpc(new IIpcAction() { // from class: io.rong.imlib.RongCoreClientImpl.68
            @Override // io.rong.imlib.IIpcAction
            public void onAction(IHandler iHandler) throws Exception {
                RCIMProxy rCIMProxy = proxy;
                iHandler.setIMProxy((rCIMProxy == null || !rCIMProxy.isValid()) ? null : proxy);
            }

            @Override // io.rong.imlib.IIpcAction
            public void onIpcError(IRongCoreEnum.CoreErrorCode errorCode) {
                RLog.e(RongCoreClientImpl.TAG, "setProxy error " + errorCode);
            }
        });
        return true;
    }

    @Override // io.rong.imlib.RongCoreClient
    public RCIMProxy getCurrentProxy() {
        return IMProxyManager.getInstance().getRCIMProxy();
    }

    @Override // io.rong.imlib.RongCoreClient
    @TrackPoint(tag = "")
    public void supportResumeBrokenTransfer(final String url, final IRongCoreCallback.ResultCallback<Boolean> callback) {
        final IRongCoreCallback.ResultCallback resultCallbackAdapter = DataBuriedHelper.adapter((IRongCoreCallback.ResultCallback) callback, "", "io.rong.imlib.RongCoreClientImpl", "supportResumeBrokenTransfer", (Boolean) false, (Map<String, Object>) new HashMap(), (Boolean) true);
        if (!TextUtils.isEmpty(url)) {
            runOnWorkThreadForIpc(new IIpcAction() { // from class: io.rong.imlib.RongCoreClientImpl.69
                @Override // io.rong.imlib.IIpcAction
                public void onAction(IHandler iHandler) throws Exception {
                    iHandler.supportResumeBrokenTransfer(url, new IBooleanCallback.Stub() { // from class: io.rong.imlib.RongCoreClientImpl.69.1
                        @Override // io.rong.imlib.IBooleanCallback
                        public void onComplete(boolean result) throws RemoteException {
                            if (resultCallbackAdapter != null) {
                                resultCallbackAdapter.onCallback(Boolean.valueOf(result));
                            }
                        }

                        @Override // io.rong.imlib.IBooleanCallback
                        public void onFailure(int coreErrorCode) throws RemoteException {
                            if (resultCallbackAdapter != null) {
                                resultCallbackAdapter.onFail(coreErrorCode);
                            }
                        }
                    });
                }

                @Override // io.rong.imlib.IIpcAction
                public void onIpcError(IRongCoreEnum.CoreErrorCode errorCode) {
                    RLog.e(RongCoreClientImpl.TAG, "supportResumeBrokenTransfer" + errorCode);
                    RongCoreClientImpl.this.ipcDisconnectBooleanCallback(resultCallbackAdapter);
                }
            });
        } else if (resultCallbackAdapter != null) {
            resultCallbackAdapter.onError(IRongCoreEnum.CoreErrorCode.RC_INVALID_PARAMETER_REQUEST_URL);
        }
    }

    @Override // io.rong.imlib.RongCoreClient
    @TrackPoint(tag = "")
    public void getDownloadInfo(final String tag, final IRongCoreCallback.ResultCallback<DownloadInfo> callback) {
        final IRongCoreCallback.ResultCallback resultCallbackAdapter = DataBuriedHelper.adapter((IRongCoreCallback.ResultCallback) callback, "", "io.rong.imlib.RongCoreClientImpl", "getDownloadInfo", (Boolean) false, (Map<String, Object>) new HashMap(), (Boolean) false);
        runOnWorkThreadForIpc(new IIpcAction() { // from class: io.rong.imlib.RongCoreClientImpl.70
            @Override // io.rong.imlib.IIpcAction
            public void onAction(IHandler iHandler) throws Exception {
                iHandler.getDownloadInfo(tag, new IResultCallback.Stub() { // from class: io.rong.imlib.RongCoreClientImpl.70.1
                    @Override // io.rong.imlib.IResultCallback
                    public void onComplete(RemoteModelWrap model) throws RemoteException {
                        DownloadInfo downloadInfo = (model == null || model.getContent() == null || !(model.getContent() instanceof DownloadInfo)) ? null : (DownloadInfo) model.getContent();
                        if (resultCallbackAdapter != null) {
                            resultCallbackAdapter.onCallback(downloadInfo);
                        }
                    }

                    @Override // io.rong.imlib.IResultCallback
                    public void onFailure(int coreErrorCode) throws RemoteException {
                        if (resultCallbackAdapter != null) {
                            resultCallbackAdapter.onCallback(null);
                        }
                    }
                });
            }

            @Override // io.rong.imlib.IIpcAction
            public void onIpcError(IRongCoreEnum.CoreErrorCode errorCode) {
                RLog.e(RongCoreClientImpl.TAG, "getFileInfo" + errorCode);
                IRongCoreCallback.ResultCallback resultCallback = resultCallbackAdapter;
                if (resultCallback != null) {
                    resultCallback.onFail(IRongCoreEnum.CoreErrorCode.IPC_DISCONNECT);
                }
            }
        });
    }

    /* JADX WARN: Multi-variable type inference failed */
    /* JADX WARN: Type inference failed for: r0v1, types: [T, java.lang.Boolean] */
    @Override // io.rong.imlib.RongCoreClient
    public boolean isFileDownloading(Object uid) throws InterruptedException {
        if (uid == null) {
            return false;
        }
        final CountDownLatch countDownLatch = new CountDownLatch(1);
        final IRongCoreCallback.ResultCallback.Result result = new IRongCoreCallback.ResultCallback.Result();
        result.t = false;
        isFileDownloading(uid, new IRongCoreCallback.SyncCallback<Boolean>() { // from class: io.rong.imlib.RongCoreClientImpl.71
            /* JADX WARN: Multi-variable type inference failed */
            @Override // io.rong.imlib.IRongCoreCallback.ResultCallback
            public void onSuccess(Boolean bool) {
                if (bool != 0) {
                    result.t = bool;
                } else {
                    RLog.e(RongCoreClientImpl.TAG, "removeConversation removeConversation is failure!");
                }
                countDownLatch.countDown();
            }

            @Override // io.rong.imlib.IRongCoreCallback.ResultCallback
            public void onError(IRongCoreEnum.CoreErrorCode code) {
                countDownLatch.countDown();
            }
        });
        try {
            countDownLatch.await();
        } catch (InterruptedException e) {
            RLog.e(TAG, "isFileDownloading", e);
            Thread.currentThread().interrupt();
        }
        return ((Boolean) result.t).booleanValue();
    }

    private void isFileDownloading(final Object uid, final IRongCoreCallback.ResultCallback<Boolean> callback) {
        runOnWorkThreadForIpc(new IIpcAction() { // from class: io.rong.imlib.RongCoreClientImpl.72
            @Override // io.rong.imlib.IIpcAction
            public void onAction(IHandler iHandler) throws Exception {
                IRongCoreCallback.ResultCallback resultCallback = callback;
                if (resultCallback != null) {
                    resultCallback.onCallback(Boolean.valueOf(iHandler.getFileDownloadingStatus(uid.toString())));
                }
            }

            @Override // io.rong.imlib.IIpcAction
            public void onIpcError(IRongCoreEnum.CoreErrorCode errorCode) {
                RLog.e(RongCoreClientImpl.TAG, "isFileDownloading" + errorCode);
                IRongCoreCallback.ResultCallback resultCallback = callback;
                if (resultCallback != null) {
                    resultCallback.onFail(IRongCoreEnum.CoreErrorCode.IPC_DISCONNECT);
                }
            }
        });
    }

    @Override // io.rong.imlib.RongCoreClient
    public int getVideoLimitTime() {
        if (this.provider.getService() == null) {
            return -1;
        }
        try {
            return this.provider.getService().getVideoLimitTime();
        } catch (Exception e) {
            RLog.e(TAG, "getVideoLimitTime", e);
            return -1;
        }
    }

    @Override // io.rong.imlib.RongCoreClient
    public int getGIFLimitSize() {
        if (this.provider.getService() == null) {
            return -1;
        }
        try {
            return this.provider.getService().getGIFLimitSize();
        } catch (Exception e) {
            RLog.e(TAG, "getVideoLimitTime", e);
            return -1;
        }
    }

    @Override // io.rong.imlib.RongCoreClient
    public void setReconnectKickEnable(final boolean enable) {
        this.kickReconnectDevice = enable;
    }

    private void updatePushContentShowStatus() {
        getPushContentShowStatus(new IRongCoreCallback.ResultCallback<Boolean>() { // from class: io.rong.imlib.RongCoreClientImpl.73
            @Override // io.rong.imlib.IRongCoreCallback.ResultCallback
            public void onSuccess(Boolean aBoolean) {
                RongPushClient.updatePushContentShowStatus(RongCoreClientImpl.this.mContext, aBoolean.booleanValue());
            }

            @Override // io.rong.imlib.IRongCoreCallback.ResultCallback
            public void onError(IRongCoreEnum.CoreErrorCode e) {
                RLog.e(RongCoreClientImpl.TAG, "Can't get push content show status!");
            }
        });
    }

    @Override // io.rong.imlib.RongCoreClient
    public void appOnStart() {
        if (this.mContext == null) {
            RLog.e(TAG, "Event ignored. Please call this api after init.!");
        } else {
            RLog.d(TAG, "appOnStart()");
            onAppBackgroundChanged(true);
        }
    }

    @Override // io.rong.imlib.RongCoreClient
    public void setRLogLevel(final int pLevel) {
        if (pLevel < 0 || pLevel > 6) {
            RLog.e(TAG, "setRLogLevel: level is illegal: " + pLevel);
        } else {
            runOnCurrentThreadForIpc(new IIpcAction() { // from class: io.rong.imlib.RongCoreClientImpl.74
                @Override // io.rong.imlib.IIpcAction
                public void onAction(IHandler iHandler) throws Exception {
                    iHandler.setRLogLevel(pLevel);
                }

                @Override // io.rong.imlib.IIpcAction
                public void onIpcError(IRongCoreEnum.CoreErrorCode errorCode) {
                    RLog.e(RongCoreClientImpl.TAG, "setRLogLevel" + errorCode);
                    RongCoreClientImpl.this.rLogLevel = pLevel;
                }
            });
        }
    }

    public static int getRLogLevel() {
        RongCoreClientImpl instanceForInterior = getInstanceForInterior();
        if (instanceForInterior != null) {
            return instanceForInterior.rLogLevel;
        }
        return 6;
    }

    @Override // io.rong.imlib.RongCoreClient
    public void setRLogFileMaxSize(long pSize) {
        RLog.setFileMaxSize(pSize);
    }

    @Override // io.rong.imlib.RongCoreClient
    public void beginDestructMessage(Message message, IRongCoreListener.DestructCountDownTimerListener pListener) {
        if (message == null || message.getContent() == null) {
            RLog.e(TAG, "beginDestructMessage : message or content can't be null!");
        } else if (message.getContent().isDestruct() && message.getMessageDirection() == Message.MessageDirection.RECEIVE) {
            DestructionTaskManager.getInstance().BeginDestruct(message, pListener);
        }
    }

    @Override // io.rong.imlib.RongCoreClient
    public void stopDestructMessage(Message message) {
        if (message == null || message.getContent() == null) {
            RLog.e(TAG, "stopDestructMessage : message or content can't be null!");
        } else if (message.getContent().isDestruct() && message.getMessageDirection() == Message.MessageDirection.RECEIVE) {
            DestructionTaskManager.getInstance().messageStopDestruct(message);
        }
    }

    @Override // io.rong.imlib.RongCoreClient
    public void cancelSDKHeartBeat() {
        RLog.d(TAG, "cancelSDKHeartBeat  " + this.cancelSDKHeartBeatEnabled);
        this.cancelSDKHeartBeatEnabled = true;
        RongPushClient.cancelPushHeartBeat(this.mContext);
        runOnWorkThreadForIpc(new IIpcAction() { // from class: io.rong.imlib.RongCoreClientImpl.75
            @Override // io.rong.imlib.IIpcAction
            public void onAction(IHandler iHandler) throws Exception {
                iHandler.cancelSDKHeartBeat();
            }

            @Override // io.rong.imlib.IIpcAction
            public void onIpcError(IRongCoreEnum.CoreErrorCode errorCode) {
                RLog.e(RongCoreClientImpl.TAG, "cancelSDKHeartBeat" + errorCode);
            }
        });
    }

    @Override // io.rong.imlib.RongCoreClient
    public void sendPing() {
        RLog.d(TAG, "sendPing  ");
        if (mInitOption.isEnablePush()) {
            RongPushClient.sendPushPing(this.mContext);
        }
        sendHeartBeatPing();
    }

    void sendHeartBeatPing() {
        runOnWorkThreadForIpc(new IIpcAction() { // from class: io.rong.imlib.RongCoreClientImpl.76
            @Override // io.rong.imlib.IIpcAction
            public void onAction(IHandler iHandler) throws Exception {
                iHandler.sendPing();
            }

            @Override // io.rong.imlib.IIpcAction
            public void onIpcError(IRongCoreEnum.CoreErrorCode errorCode) {
                RLog.e(RongCoreClientImpl.TAG, "sendPing" + errorCode);
            }
        });
    }

    @Override // io.rong.imlib.RongCoreClient
    public void setConversationStatusListener(final IRongCoreListener.ConversationStatusListener listener) {
        addConversationStatusListener(listener);
    }

    @Override // io.rong.imlib.RongCoreClient
    public void addConversationStatusListener(IRongCoreListener.ConversationStatusListener listener) {
        if (listener != null) {
            List<IRongCoreListener.ConversationStatusListener> list = conversationStatusListeners;
            if (list.contains(listener)) {
                return;
            }
            list.add(listener);
        }
    }

    @Override // io.rong.imlib.RongCoreClient
    public void removeConversationStatusListener(IRongCoreListener.ConversationStatusListener listener) {
        conversationStatusListeners.remove(listener);
    }

    @Override // io.rong.imlib.RongCoreClient
    public void setReadReceiptV4Listener(final IRongCoreListener.ReadReceiptV4Listener listener) {
        this.sReadReceiptV4Listener = listener;
    }

    @Override // io.rong.imlib.RongCoreClient
    public void setConversationTagListener(final IRongCoreListener.ConversationTagListener listener) {
        this.sConversationTagListener = listener;
    }

    @Override // io.rong.imlib.RongCoreClient
    public void setConversationListener(final IRongCoreListener.ConversationListener listener) {
        this.conversationListener = listener;
    }

    @Override // io.rong.imlib.RongCoreClient
    public void setMessageExpansionListener(IRongCoreListener.MessageExpansionListener listener) {
        this.messageExpansionListener = listener;
    }

    @Override // io.rong.imlib.RongCoreClient
    @TrackPoint(tag = FwLog.DataBuriedTag.A_UPDATE_MSG_EXPANSION)
    public void updateMessageExpansion(final Map<String, String> expansion, final String messageUId, final IRongCoreCallback.OperationCallback callback) {
        HashMap map = new HashMap();
        map.put("expansion", expansion);
        map.put("messageUId", messageUId);
        IRongCoreCallback.OperationCallback operationCallbackAdapter = DataBuriedHelper.adapter(callback, FwLog.DataBuriedTag.A_UPDATE_MSG_EXPANSION, "io.rong.imlib.RongCoreClientImpl", "updateMessageExpansion", (Boolean) false, (Map<String, Object>) map, (Boolean) true);
        if (LibParamsVerify.checkInvalid(LibParamsVerify.checkInit(), operationCallbackAdapter) || judgeMapInvalid(expansion, operationCallbackAdapter) || judgeUIDInvalid(messageUId, operationCallbackAdapter)) {
            return;
        }
        if (ExpansionUtils.judgeKVExceedLimit(expansion)) {
            if (operationCallbackAdapter != null) {
                operationCallbackAdapter.onFail(IRongCoreEnum.CoreErrorCode.RC_MSG_EXPANSION_SIZE_LIMIT_EXCEED);
            }
        } else if (ExpansionUtils.judgeKVIllegality(expansion)) {
            if (operationCallbackAdapter != null) {
                operationCallbackAdapter.onFail(IRongCoreEnum.CoreErrorCode.RC_INVALID_PARAMETER_MESSAGE_EXPANSION);
            }
        } else {
            if (LibParamsVerify.checkInvalid(LibParamsVerify.checkConnection(), operationCallbackAdapter)) {
                return;
            }
            final IpcCallbackProxy ipcCallbackProxy = new IpcCallbackProxy(operationCallbackAdapter);
            runOnWorkThreadForIpc(new IIpcAction() { // from class: io.rong.imlib.RongCoreClientImpl.77
                @Override // io.rong.imlib.IIpcAction
                public void onAction(IHandler iHandler) throws Exception {
                    iHandler.updateMessageExpansion(expansion, messageUId, new IRongCoreCallback.DefaultOperationCallback((IpcCallbackProxy<IRongCoreCallback.OperationCallback>) ipcCallbackProxy));
                }

                @Override // io.rong.imlib.IIpcAction
                public void onIpcError(IRongCoreEnum.CoreErrorCode errorCode) {
                    RLog.e(RongCoreClientImpl.TAG, "updateMessageExpansion" + errorCode);
                    ipcDisconnectCallback(ipcCallbackProxy);
                }

                private void ipcDisconnectCallback(IpcCallbackProxy<IRongCoreCallback.OperationCallback> ipcCallbackProxy2) {
                    if (ipcCallbackProxy2.callback != null) {
                        ipcCallbackProxy2.callback.onFail(IRongCoreEnum.CoreErrorCode.IPC_DISCONNECT);
                        ipcCallbackProxy2.callback = null;
                    }
                }
            });
        }
    }

    private boolean judgeMapInvalid(Map<String, String> expansion, IRongCoreCallback.OperationCallback callback) {
        if (expansion instanceof HashMap) {
            return false;
        }
        if (callback == null) {
            return true;
        }
        callback.onError(IRongCoreEnum.CoreErrorCode.RC_INVALID_PARAMETER_MESSAGE_EXPANSION);
        RLog.e(TAG, "expansion should be HashMap!");
        return true;
    }

    private boolean judgeUIDInvalid(String messageUId, IRongCoreCallback.OperationCallback callback) {
        if (!TextUtils.isEmpty(messageUId)) {
            return false;
        }
        RLog.e(TAG, "messageUId is empty!");
        if (callback == null) {
            return true;
        }
        callback.onFail(IRongCoreEnum.CoreErrorCode.RC_INVALID_PARAMETER_MESSAGE_UID);
        return true;
    }

    private boolean judgeUIDInvalid(String messageUId, IRongCoreCallback.ResultCallback callback) {
        if (!TextUtils.isEmpty(messageUId)) {
            return false;
        }
        RLog.e(TAG, "messageUId is empty!");
        if (callback == null) {
            return true;
        }
        callback.onFail(IRongCoreEnum.CoreErrorCode.RC_INVALID_PARAMETER_MESSAGE_UID);
        return true;
    }

    @Override // io.rong.imlib.RongCoreClient
    @TrackPoint(tag = FwLog.DataBuriedTag.A_REMOVE_MSG_EXPANSION)
    public void removeMessageExpansion(final List<String> keyArray, final String messageUId, final IRongCoreCallback.OperationCallback callback) {
        HashMap map = new HashMap();
        map.put("keyArray", keyArray);
        map.put("messageUId", messageUId);
        IRongCoreCallback.OperationCallback operationCallbackAdapter = DataBuriedHelper.adapter(callback, FwLog.DataBuriedTag.A_REMOVE_MSG_EXPANSION, "io.rong.imlib.RongCoreClientImpl", "removeMessageExpansion", (Boolean) false, (Map<String, Object>) map, (Boolean) true);
        if (LibParamsVerify.checkInvalid(LibParamsVerify.checkInit(), operationCallbackAdapter)) {
            return;
        }
        if (!(keyArray instanceof ArrayList)) {
            if (operationCallbackAdapter != null) {
                operationCallbackAdapter.onFail(IRongCoreEnum.CoreErrorCode.INVALID_PARAMETER_KEYS);
            }
            RLog.e(TAG, "keyArray should be ArrayList!");
        } else {
            if (judgeUIDInvalid(messageUId, operationCallbackAdapter)) {
                return;
            }
            if (keyArray == null || keyArray.isEmpty()) {
                if (operationCallbackAdapter != null) {
                    operationCallbackAdapter.onFail(IRongCoreEnum.CoreErrorCode.RC_INVALID_PARAMETER_MESSAGE_LIST);
                }
            } else {
                if (LibParamsVerify.checkInvalid(LibParamsVerify.checkMessageUid(messageUId), operationCallbackAdapter) || LibParamsVerify.checkInvalid(LibParamsVerify.checkConnection(), operationCallbackAdapter)) {
                    return;
                }
                final IpcCallbackProxy ipcCallbackProxy = new IpcCallbackProxy(operationCallbackAdapter);
                runOnWorkThreadForIpc(new IIpcAction() { // from class: io.rong.imlib.RongCoreClientImpl.78
                    @Override // io.rong.imlib.IIpcAction
                    public void onAction(IHandler iHandler) throws Exception {
                        iHandler.removeMessageExpansion(keyArray, messageUId, new IRongCoreCallback.DefaultOperationCallback((IpcCallbackProxy<IRongCoreCallback.OperationCallback>) ipcCallbackProxy));
                    }

                    /* JADX WARN: Multi-variable type inference failed */
                    @Override // io.rong.imlib.IIpcAction
                    public void onIpcError(IRongCoreEnum.CoreErrorCode errorCode) {
                        RLog.e(RongCoreClientImpl.TAG, "removeMessageExpansion" + errorCode);
                        if (ipcCallbackProxy.callback != 0) {
                            ((IRongCoreCallback.OperationCallback) ipcCallbackProxy.callback).onFail(IRongCoreEnum.CoreErrorCode.IPC_DISCONNECT);
                            ipcCallbackProxy.callback = null;
                        }
                    }
                });
            }
        }
    }

    @Override // io.rong.imlib.RongCoreClient
    public Map doMethod(final String clazzName, final String methodKey, final Map param) throws RemoteException {
        if (this.provider.getService() == null) {
            throw new RemoteException();
        }
        try {
            return this.provider.getService().doMethod(clazzName, methodKey, param);
        } catch (Exception e) {
            RLog.e(TAG, "doMethod error:" + e + ",name:" + clazzName + ",key:" + methodKey);
            return null;
        }
    }

    private void registerModule(final Map moduleMap) {
        runOnWorkThreadForIpc(new IIpcAction() { // from class: io.rong.imlib.RongCoreClientImpl.79
            @Override // io.rong.imlib.IIpcAction
            public void onAction(final IHandler iHandler) throws Exception {
                Map map = moduleMap;
                if (map != null && !map.isEmpty()) {
                    iHandler.registerModule(moduleMap);
                }
                RongCoreClientImpl.this.runOnUiThreadSafety(new Runnable() { // from class: io.rong.imlib.RongCoreClientImpl.79.1
                    @Override // java.lang.Runnable
                    public void run() {
                        RongCoreClientImpl.this.imLibExtensionModuleManager.onServiceConnected(RongCoreClientImpl.this.mContext, iHandler, RongCoreClientImpl.sReceiveMessageListener);
                    }
                });
            }

            @Override // io.rong.imlib.IIpcAction
            public void onIpcError(IRongCoreEnum.CoreErrorCode errorCode) {
                RLog.e(RongCoreClientImpl.TAG, "registerModule error " + errorCode);
            }
        });
    }

    @Override // io.rong.imlib.RongCoreClient
    public void batchInsertMessage(final List<Message> messages, final IRongCoreCallback.ResultCallback<Boolean> callback) {
        batchInsertMessage(messages, false, callback);
    }

    @Override // io.rong.imlib.RongCoreClient
    @TrackPoint(tag = FwLog.DataBuriedTag.A_BATCH_INSERT_MSG)
    public void batchInsertMessage(final List<Message> messages, boolean enableCheck, final IRongCoreCallback.ResultCallback<Boolean> callback) {
        HashMap map = new HashMap();
        map.put("messages", messages);
        map.put("enableCheck", Boolean.valueOf(enableCheck));
        IRongCoreCallback.ResultCallback<Boolean> resultCallbackAdapter = DataBuriedHelper.adapter((IRongCoreCallback.ResultCallback) callback, FwLog.DataBuriedTag.A_BATCH_INSERT_MSG, "io.rong.imlib.RongCoreClientImpl", "batchInsertMessage", (Boolean) false, (Map<String, Object>) map, (Boolean) true);
        if (LibParamsVerify.checkInvalid(LibParamsVerify.checkInit(), resultCallbackAdapter)) {
            return;
        }
        if (messages == null || messages.isEmpty() || messages.size() > MESSAGE_NUMBER_INSERT_MAX) {
            RLog.e(TAG, "messages should not be null or exceed 500!");
            if (resultCallbackAdapter != null) {
                resultCallbackAdapter.onFail(IRongCoreEnum.CoreErrorCode.RC_INVALID_PARAMETER_MESSAGE_LIST);
                return;
            }
            return;
        }
        ArrayList arrayList = new ArrayList();
        for (Message message : messages) {
            if (message != null) {
                if (Conversation.ConversationType.ULTRA_GROUP.equals(message.getConversationType()) || Conversation.ConversationType.CHATROOM.equals(message.getConversationType())) {
                    if (resultCallbackAdapter != null) {
                        resultCallbackAdapter.onFail(IRongCoreEnum.CoreErrorCode.RC_ULTRA_GROUP_NOT_SUPPORT);
                        return;
                    }
                    return;
                }
                arrayList.add(message);
            }
        }
        if (!arrayList.isEmpty()) {
            batchTransfer(arrayList, enableCheck, resultCallbackAdapter);
        } else if (resultCallbackAdapter != null) {
            resultCallbackAdapter.onFail(IRongCoreEnum.CoreErrorCode.RC_INVALID_PARAMETER_MESSAGE_LIST);
        }
    }

    private void batchTransfer(final List<Message> messages, final boolean enableCheck, final IRongCoreCallback.ResultCallback<Boolean> callback) {
        runOnWorkThreadForIpc(new IIpcAction() { // from class: io.rong.imlib.RongCoreClientImpl.80
            @Override // io.rong.imlib.IIpcAction
            public void onAction(IHandler iHandler) throws Exception {
                ArrayList arrayList = new ArrayList();
                Iterator it = messages.iterator();
                boolean zBatchInsertMessage = false;
                while (it.hasNext()) {
                    arrayList.add((Message) it.next());
                    if (arrayList.size() % 10 == 0) {
                        zBatchInsertMessage = iHandler.batchInsertMessage(arrayList, enableCheck);
                        IRongCoreCallback.ResultCallback resultCallback = callback;
                        if (resultCallback != null && !zBatchInsertMessage) {
                            resultCallback.onCallback(false);
                            return;
                        }
                        arrayList.clear();
                    }
                }
                if (!arrayList.isEmpty()) {
                    zBatchInsertMessage = iHandler.batchInsertMessage(arrayList, enableCheck);
                }
                IRongCoreCallback.ResultCallback resultCallback2 = callback;
                if (resultCallback2 != null) {
                    resultCallback2.onCallback(Boolean.valueOf(zBatchInsertMessage));
                }
            }

            @Override // io.rong.imlib.IIpcAction
            public void onIpcError(IRongCoreEnum.CoreErrorCode errorCode) {
                RLog.e(RongCoreClientImpl.TAG, "batchInsertMessage" + errorCode);
                IRongCoreCallback.ResultCallback resultCallback = callback;
                if (resultCallback != null) {
                    resultCallback.onFail(errorCode);
                }
            }
        });
    }

    @Override // io.rong.imlib.RongCoreClient
    @TrackPoint(tag = FwLog.DataBuriedTag.A_ADD_TAG)
    public void addTag(final TagInfo tagInfo, final IRongCoreCallback.OperationCallback callback) {
        HashMap map = new HashMap();
        map.put("tagInfo", tagInfo);
        IRongCoreCallback.OperationCallback operationCallbackAdapter = DataBuriedHelper.adapter(callback, FwLog.DataBuriedTag.A_ADD_TAG, "io.rong.imlib.RongCoreClientImpl", "addTag", (Boolean) false, (Map<String, Object>) map, (Boolean) true);
        if (LibParamsVerify.checkInvalid(LibParamsVerify.checkInit(), operationCallbackAdapter) || LibParamsVerify.checkInvalid(LibParamsVerify.checkTagInfo(tagInfo), operationCallbackAdapter) || LibParamsVerify.checkInvalid(LibParamsVerify.checkConnection(), operationCallbackAdapter)) {
            return;
        }
        final IpcCallbackProxy ipcCallbackProxy = new IpcCallbackProxy(operationCallbackAdapter);
        runOnWorkThreadForIpc(new IIpcAction() { // from class: io.rong.imlib.RongCoreClientImpl.81
            @Override // io.rong.imlib.IIpcAction
            public void onAction(IHandler iHandler) throws Exception {
                iHandler.addTag(tagInfo, new IRongCoreCallback.DefaultOperationCallback((IpcCallbackProxy<IRongCoreCallback.OperationCallback>) ipcCallbackProxy));
            }

            @Override // io.rong.imlib.IIpcAction
            public void onIpcError(IRongCoreEnum.CoreErrorCode errorCode) {
                RLog.e(RongCoreClientImpl.TAG, "addTag" + errorCode);
                ipcDisconnectCallback(ipcCallbackProxy);
            }

            private void ipcDisconnectCallback(IpcCallbackProxy<IRongCoreCallback.OperationCallback> ipcCallbackProxy2) {
                if (ipcCallbackProxy2.callback != null) {
                    ipcCallbackProxy2.callback.onFail(IRongCoreEnum.CoreErrorCode.IPC_DISCONNECT);
                    ipcCallbackProxy2.callback = null;
                }
            }
        });
    }

    @Override // io.rong.imlib.RongCoreClient
    @TrackPoint(tag = FwLog.DataBuriedTag.A_REMOVE_TAG)
    public void removeTag(final String tagId, final IRongCoreCallback.OperationCallback callback) {
        HashMap map = new HashMap();
        map.put("tagId", tagId);
        IRongCoreCallback.OperationCallback operationCallbackAdapter = DataBuriedHelper.adapter(callback, FwLog.DataBuriedTag.A_REMOVE_TAG, "io.rong.imlib.RongCoreClientImpl", "removeTag", (Boolean) false, (Map<String, Object>) map, (Boolean) true);
        if (LibParamsVerify.checkInvalid(LibParamsVerify.checkInit(), operationCallbackAdapter) || LibParamsVerify.checkInvalid(LibParamsVerify.checkTagId(tagId), operationCallbackAdapter) || LibParamsVerify.checkInvalid(LibParamsVerify.checkConnection(), operationCallbackAdapter)) {
            return;
        }
        final IpcCallbackProxy ipcCallbackProxy = new IpcCallbackProxy(operationCallbackAdapter);
        runOnWorkThreadForIpc(new IIpcAction() { // from class: io.rong.imlib.RongCoreClientImpl.82
            @Override // io.rong.imlib.IIpcAction
            public void onAction(IHandler iHandler) throws Exception {
                iHandler.removeTag(tagId, new IRongCoreCallback.DefaultOperationCallback((IpcCallbackProxy<IRongCoreCallback.OperationCallback>) ipcCallbackProxy));
            }

            /* JADX WARN: Multi-variable type inference failed */
            @Override // io.rong.imlib.IIpcAction
            public void onIpcError(IRongCoreEnum.CoreErrorCode errorCode) {
                RLog.e(RongCoreClientImpl.TAG, "removeTag" + errorCode);
                if (ipcCallbackProxy.callback != 0) {
                    ((IRongCoreCallback.OperationCallback) ipcCallbackProxy.callback).onFail(IRongCoreEnum.CoreErrorCode.IPC_DISCONNECT);
                    ipcCallbackProxy.callback = null;
                }
            }
        });
    }

    @Override // io.rong.imlib.RongCoreClient
    @TrackPoint(tag = "")
    public void updateTag(final TagInfo tagInfo, final IRongCoreCallback.OperationCallback callback) {
        IRongCoreCallback.OperationCallback operationCallbackAdapter = DataBuriedHelper.adapter(callback, "", "io.rong.imlib.RongCoreClientImpl", "updateTag", (Boolean) false, (Map<String, Object>) new HashMap(), (Boolean) true);
        if (LibParamsVerify.checkInvalid(LibParamsVerify.checkInit(), operationCallbackAdapter) || LibParamsVerify.checkInvalid(LibParamsVerify.checkTagInfo(tagInfo), operationCallbackAdapter) || LibParamsVerify.checkInvalid(LibParamsVerify.checkConnection(), operationCallbackAdapter)) {
            return;
        }
        final IpcCallbackProxy ipcCallbackProxy = new IpcCallbackProxy(operationCallbackAdapter);
        runOnWorkThreadForIpc(new IIpcAction() { // from class: io.rong.imlib.RongCoreClientImpl.83
            @Override // io.rong.imlib.IIpcAction
            public void onAction(IHandler iHandler) throws Exception {
                iHandler.updateTag(tagInfo, new IRongCoreCallback.DefaultOperationCallback((IpcCallbackProxy<IRongCoreCallback.OperationCallback>) ipcCallbackProxy));
            }

            @Override // io.rong.imlib.IIpcAction
            public void onIpcError(IRongCoreEnum.CoreErrorCode errorCode) {
                RLog.e(RongCoreClientImpl.TAG, "updateTag" + errorCode);
                ipcDisconnectCallback(ipcCallbackProxy);
            }

            private void ipcDisconnectCallback(IpcCallbackProxy<IRongCoreCallback.OperationCallback> ipcCallbackProxy2) {
                if (ipcCallbackProxy2.callback != null) {
                    ipcCallbackProxy2.callback.onFail(IRongCoreEnum.CoreErrorCode.IPC_DISCONNECT);
                    ipcCallbackProxy2.callback = null;
                }
            }
        });
    }

    @Override // io.rong.imlib.RongCoreClient
    @TrackPoint(tag = FwLog.DataBuriedTag.A_GET_TAG)
    public void getTags(final IRongCoreCallback.ResultCallback<List<TagInfo>> callback) {
        final IRongCoreCallback.ResultCallback resultCallbackAdapter = DataBuriedHelper.adapter((IRongCoreCallback.ResultCallback) callback, FwLog.DataBuriedTag.A_GET_TAG, "io.rong.imlib.RongCoreClientImpl", "getTags", (Boolean) false, (Map<String, Object>) new HashMap(), (Boolean) false);
        if (LibParamsVerify.checkInvalid(LibParamsVerify.checkInit(), resultCallbackAdapter)) {
            return;
        }
        runOnWorkThreadForIpc(new IIpcAction() { // from class: io.rong.imlib.RongCoreClientImpl.84
            @Override // io.rong.imlib.IIpcAction
            public void onAction(IHandler iHandler) throws Exception {
                iHandler.getTags(new ChannelClientImpl.ProgressResultCallback(resultCallbackAdapter));
            }

            @Override // io.rong.imlib.IIpcAction
            public void onIpcError(IRongCoreEnum.CoreErrorCode errorCode) {
                RLog.e(RongCoreClientImpl.TAG, "getTags" + errorCode);
                IRongCoreCallback.ResultCallback resultCallback = resultCallbackAdapter;
                if (resultCallback != null) {
                    resultCallback.onFail(IRongCoreEnum.CoreErrorCode.IPC_DISCONNECT);
                }
            }
        });
    }

    @Override // io.rong.imlib.RongCoreClient
    @TrackPoint(tag = FwLog.DataBuriedTag.A_ADD_CONVERSATION_TAG)
    public void addConversationsToTag(final String tagId, final List<ConversationIdentifier> conversationIdentifierList, final IRongCoreCallback.OperationCallback callback) {
        HashMap map = new HashMap();
        map.put("tagId", tagId);
        map.put("conversationIdentifierListSize", conversationIdentifierList);
        IRongCoreCallback.OperationCallback operationCallbackAdapter = DataBuriedHelper.adapter(callback, FwLog.DataBuriedTag.A_ADD_CONVERSATION_TAG, "io.rong.imlib.RongCoreClientImpl", "addConversationsToTag", (Boolean) false, (Map<String, Object>) map, (Boolean) true);
        if (LibParamsVerify.checkInvalid(LibParamsVerify.checkInit(), operationCallbackAdapter) || LibParamsVerify.checkInvalid(LibParamsVerify.checkTagId(tagId), operationCallbackAdapter) || LibParamsVerify.checkInvalid(LibParamsVerify.checkConversationIdentifiersByTag(conversationIdentifierList), operationCallbackAdapter)) {
            return;
        }
        Iterator<ConversationIdentifier> it = conversationIdentifierList.iterator();
        while (it.hasNext()) {
            if (!isConversationTypeValid(it.next())) {
                if (operationCallbackAdapter != null) {
                    operationCallbackAdapter.onFail(IRongCoreEnum.CoreErrorCode.RC_CONVERSATION_TAG_INVALID_CONVERSATION_TYPE);
                    return;
                }
                return;
            }
        }
        if (LibParamsVerify.checkInvalid(LibParamsVerify.checkConnection(), operationCallbackAdapter)) {
            return;
        }
        final IpcCallbackProxy ipcCallbackProxy = new IpcCallbackProxy(operationCallbackAdapter);
        runOnWorkThreadForIpc(new IIpcAction() { // from class: io.rong.imlib.RongCoreClientImpl.85
            @Override // io.rong.imlib.IIpcAction
            public void onAction(IHandler iHandler) throws Exception {
                iHandler.addConversationsToTag(tagId, conversationIdentifierList, new IRongCoreCallback.DefaultOperationCallback((IpcCallbackProxy<IRongCoreCallback.OperationCallback>) ipcCallbackProxy));
            }

            /* JADX WARN: Multi-variable type inference failed */
            @Override // io.rong.imlib.IIpcAction
            public void onIpcError(IRongCoreEnum.CoreErrorCode errorCode) {
                RLog.e(RongCoreClientImpl.TAG, "addConversationsToTag " + errorCode);
                if (ipcCallbackProxy.callback != 0) {
                    ((IRongCoreCallback.OperationCallback) ipcCallbackProxy.callback).onFail(IRongCoreEnum.CoreErrorCode.IPC_DISCONNECT);
                    ipcCallbackProxy.callback = null;
                }
            }
        });
    }

    @Override // io.rong.imlib.RongCoreClient
    @TrackPoint(tag = FwLog.DataBuriedTag.A_ADD_CONVERSATION_TAG)
    public void removeConversationsFromTag(final String tagId, final List<ConversationIdentifier> conversationIdentifierList, final IRongCoreCallback.OperationCallback callback) {
        HashMap map = new HashMap();
        map.put("tagId", tagId);
        map.put("conversationIdentifierListSize", conversationIdentifierList);
        IRongCoreCallback.OperationCallback operationCallbackAdapter = DataBuriedHelper.adapter(callback, FwLog.DataBuriedTag.A_ADD_CONVERSATION_TAG, "io.rong.imlib.RongCoreClientImpl", "removeConversationsFromTag", (Boolean) false, (Map<String, Object>) map, (Boolean) true);
        if (LibParamsVerify.checkInvalid(LibParamsVerify.checkInit(), operationCallbackAdapter) || LibParamsVerify.checkInvalid(LibParamsVerify.checkTagId(tagId), operationCallbackAdapter) || LibParamsVerify.checkInvalid(LibParamsVerify.checkConversationIdentifiersByTag(conversationIdentifierList), operationCallbackAdapter) || LibParamsVerify.checkInvalid(LibParamsVerify.checkConnection(), operationCallbackAdapter)) {
            return;
        }
        final IpcCallbackProxy ipcCallbackProxy = new IpcCallbackProxy(operationCallbackAdapter);
        runOnWorkThreadForIpc(new IIpcAction() { // from class: io.rong.imlib.RongCoreClientImpl.86
            @Override // io.rong.imlib.IIpcAction
            public void onAction(IHandler iHandler) throws Exception {
                iHandler.removeConversationsFromTag(tagId, conversationIdentifierList, new IRongCoreCallback.DefaultOperationCallback((IpcCallbackProxy<IRongCoreCallback.OperationCallback>) ipcCallbackProxy));
            }

            @Override // io.rong.imlib.IIpcAction
            public void onIpcError(IRongCoreEnum.CoreErrorCode errorCode) {
                RLog.e(RongCoreClientImpl.TAG, "removeConversationsFromTag" + errorCode);
                ipcDisconnectCallback(ipcCallbackProxy);
            }

            private void ipcDisconnectCallback(IpcCallbackProxy<IRongCoreCallback.OperationCallback> ipcCallbackProxy2) {
                if (ipcCallbackProxy2.callback != null) {
                    ipcCallbackProxy2.callback.onFail(IRongCoreEnum.CoreErrorCode.IPC_DISCONNECT);
                    ipcCallbackProxy2.callback = null;
                }
            }
        });
    }

    @Override // io.rong.imlib.RongCoreClient
    @TrackPoint(tag = FwLog.DataBuriedTag.A_REMOVE_TAGS_FROM_CONVERSATION)
    public void removeTagsFromConversation(final ConversationIdentifier conversationIdentifier, final List<String> tagIds, final IRongCoreCallback.OperationCallback callback) {
        HashMap map = new HashMap();
        map.put("conversationIdentifier", conversationIdentifier);
        map.put("tagIds", tagIds);
        IRongCoreCallback.OperationCallback operationCallbackAdapter = DataBuriedHelper.adapter(callback, FwLog.DataBuriedTag.A_REMOVE_TAGS_FROM_CONVERSATION, "io.rong.imlib.RongCoreClientImpl", "removeTagsFromConversation", (Boolean) false, (Map<String, Object>) map, (Boolean) true);
        if (LibParamsVerify.checkInvalid(LibParamsVerify.checkConnection(), operationCallbackAdapter) || LibParamsVerify.checkInvalid(LibParamsVerify.checkConversationIdentifier(conversationIdentifier), operationCallbackAdapter)) {
            return;
        }
        if (tagIds == null || tagIds.isEmpty() || tagIds.size() > 20) {
            if (operationCallbackAdapter != null) {
                operationCallbackAdapter.onFail(IRongCoreEnum.CoreErrorCode.RC_INVALID_PARAMETER_TAG_ID);
            }
        } else if (isConversationTypeValid(conversationIdentifier)) {
            final IpcCallbackProxy ipcCallbackProxy = new IpcCallbackProxy(operationCallbackAdapter);
            runOnWorkThreadForIpc(new IIpcAction() { // from class: io.rong.imlib.RongCoreClientImpl.87
                @Override // io.rong.imlib.IIpcAction
                public void onAction(IHandler iHandler) throws Exception {
                    iHandler.removeTagsFromConversation(conversationIdentifier, tagIds, new IRongCoreCallback.DefaultOperationCallback((IpcCallbackProxy<IRongCoreCallback.OperationCallback>) ipcCallbackProxy));
                }

                /* JADX WARN: Multi-variable type inference failed */
                @Override // io.rong.imlib.IIpcAction
                public void onIpcError(IRongCoreEnum.CoreErrorCode errorCode) {
                    RLog.e(RongCoreClientImpl.TAG, "removeTagsFromConversation" + errorCode);
                    if (ipcCallbackProxy.callback != 0) {
                        ((IRongCoreCallback.OperationCallback) ipcCallbackProxy.callback).onFail(IRongCoreEnum.CoreErrorCode.IPC_DISCONNECT);
                        ipcCallbackProxy.callback = null;
                    }
                }
            });
        } else if (operationCallbackAdapter != null) {
            operationCallbackAdapter.onFail(IRongCoreEnum.CoreErrorCode.RC_CONVERSATION_TAG_INVALID_CONVERSATION_TYPE);
        }
    }

    @Override // io.rong.imlib.RongCoreClient
    @TrackPoint(tag = FwLog.DataBuriedTag.A_GET_TAGS_FROM_CONVERSATION)
    public void getTagsFromConversation(final ConversationIdentifier conversationIdentifier, final IRongCoreCallback.ResultCallback<List<ConversationTagInfo>> callback) {
        HashMap map = new HashMap();
        map.put("conversationIdentifier", conversationIdentifier);
        final IRongCoreCallback.ResultCallback resultCallbackAdapter = DataBuriedHelper.adapter((IRongCoreCallback.ResultCallback) callback, FwLog.DataBuriedTag.A_GET_TAGS_FROM_CONVERSATION, "io.rong.imlib.RongCoreClientImpl", "getTagsFromConversation", (Boolean) false, (Map<String, Object>) map, (Boolean) false);
        if (resultCallbackAdapter == null) {
            RLog.e(TAG, "getTagsFromConversation callback is null!");
            return;
        }
        if (LibParamsVerify.checkInvalid(LibParamsVerify.checkInit(), resultCallbackAdapter) || LibParamsVerify.checkInvalid(LibParamsVerify.checkConversationIdentifier(conversationIdentifier), resultCallbackAdapter)) {
            return;
        }
        if (!isConversationTypeValid(conversationIdentifier)) {
            resultCallbackAdapter.onFail(IRongCoreEnum.CoreErrorCode.RC_CONVERSATION_TAG_INVALID_CONVERSATION_TYPE);
        } else {
            runOnWorkThreadForIpc(new IIpcAction() { // from class: io.rong.imlib.RongCoreClientImpl.88
                @Override // io.rong.imlib.IIpcAction
                public void onAction(IHandler iHandler) throws Exception {
                    iHandler.getTagsFromConversation(conversationIdentifier, new ChannelClientImpl.ProgressResultCallback(resultCallbackAdapter));
                }

                @Override // io.rong.imlib.IIpcAction
                public void onIpcError(IRongCoreEnum.CoreErrorCode errorCode) {
                    RLog.e(RongCoreClientImpl.TAG, "getTagsFromConversation" + errorCode);
                    resultCallbackAdapter.onFail(errorCode);
                }
            });
        }
    }

    private boolean isConversationTypeValid(ConversationIdentifier conversationIdentifier) {
        return conversationIdentifier != null && (Conversation.ConversationType.PRIVATE.equals(conversationIdentifier.getType()) || Conversation.ConversationType.GROUP.equals(conversationIdentifier.getType()) || Conversation.ConversationType.SYSTEM.equals(conversationIdentifier.getType()));
    }

    @Override // io.rong.imlib.RongCoreClient
    @TrackPoint(tag = FwLog.DataBuriedTag.A_GET_CONVERSATION_TOP_STATUS_IN_TAG)
    public void getConversationTopStatusInTag(final ConversationIdentifier conversationIdentifier, final String tagId, final IRongCoreCallback.ResultCallback<Boolean> callback) {
        HashMap map = new HashMap();
        map.put("conversationIdentifier", conversationIdentifier);
        map.put("tagId", tagId);
        final IRongCoreCallback.ResultCallback resultCallbackAdapter = DataBuriedHelper.adapter((IRongCoreCallback.ResultCallback) callback, FwLog.DataBuriedTag.A_GET_CONVERSATION_TOP_STATUS_IN_TAG, "io.rong.imlib.RongCoreClientImpl", "getConversationTopStatusInTag", (Boolean) false, (Map<String, Object>) map, (Boolean) false);
        if (resultCallbackAdapter == null) {
            RLog.e(TAG, "getConversationTopStatusInTag callback is null!");
            return;
        }
        if (LibParamsVerify.checkInvalid(LibParamsVerify.checkInit(), resultCallbackAdapter) || LibParamsVerify.checkInvalid(LibParamsVerify.checkConversationIdentifier(conversationIdentifier), resultCallbackAdapter) || LibParamsVerify.checkInvalid(LibParamsVerify.checkTagId(tagId), resultCallbackAdapter)) {
            return;
        }
        if (SystemUtils.nonSupportSuperGroup(conversationIdentifier.getType())) {
            resultCallbackAdapter.onFail(IRongCoreEnum.CoreErrorCode.RC_ULTRA_GROUP_NOT_SUPPORT);
        } else if (!isConversationTypeValid(conversationIdentifier)) {
            resultCallbackAdapter.onFail(IRongCoreEnum.CoreErrorCode.RC_CONVERSATION_TAG_INVALID_CONVERSATION_TYPE);
        } else {
            runOnWorkThreadForIpc(new IIpcAction() { // from class: io.rong.imlib.RongCoreClientImpl.89
                @Override // io.rong.imlib.IIpcAction
                public void onAction(IHandler iHandler) throws Exception {
                    iHandler.getConversationTopStatusInTag(conversationIdentifier, tagId, new ChannelClientImpl.BooleanCallback((IRongCoreCallback.ResultCallback<Boolean>) resultCallbackAdapter));
                }

                @Override // io.rong.imlib.IIpcAction
                public void onIpcError(IRongCoreEnum.CoreErrorCode errorCode) {
                    RLog.e(RongCoreClientImpl.TAG, "getTagForConversation" + errorCode);
                    RongCoreClientImpl.this.ipcDisconnectBooleanCallback(resultCallbackAdapter);
                }
            });
        }
    }

    @Override // io.rong.imlib.RongCoreClient
    @TrackPoint(tag = FwLog.DataBuriedTag.A_GET_TAGS_FROM_CONVERSATION)
    public void getConversationsFromTagByPage(final String tagId, final long ts, int count, final IRongCoreCallback.ResultCallback<List<Conversation>> callback) {
        HashMap map = new HashMap();
        map.put("tagId", tagId);
        map.put("ts", Long.valueOf(ts));
        map.put(StatsDataManager.COUNT, Integer.valueOf(count));
        final IRongCoreCallback.ResultCallback resultCallbackAdapter = DataBuriedHelper.adapter((IRongCoreCallback.ResultCallback) callback, FwLog.DataBuriedTag.A_GET_TAGS_FROM_CONVERSATION, "io.rong.imlib.RongCoreClientImpl", "getConversationsFromTagByPage", (Boolean) false, (Map<String, Object>) map, (Boolean) false);
        if (resultCallbackAdapter == null) {
            RLog.e(TAG, "getConversationsFromTagByPage callback is null!");
            return;
        }
        if (LibParamsVerify.checkInvalid(LibParamsVerify.checkInit(), resultCallbackAdapter) || LibParamsVerify.checkInvalid(LibParamsVerify.checkTagId(tagId), resultCallbackAdapter)) {
            return;
        }
        if (ts < 0) {
            resultCallbackAdapter.onFail(IRongCoreEnum.CoreErrorCode.INVALID_PARAMETER_START_TIME);
        } else {
            final int iMin = Math.min(Math.max(count, 20), 100);
            runOnWorkThreadForIpc(new IIpcAction() { // from class: io.rong.imlib.RongCoreClientImpl.90
                @Override // io.rong.imlib.IIpcAction
                public void onAction(IHandler iHandler) throws Exception {
                    iHandler.getConversationsFromTagByPage(tagId, ts, iMin, new ChannelClientImpl.ProgressResultCallback(resultCallbackAdapter));
                }

                @Override // io.rong.imlib.IIpcAction
                public void onIpcError(IRongCoreEnum.CoreErrorCode errorCode) {
                    RLog.e(RongCoreClientImpl.TAG, "getConversationsFromTagByPage" + errorCode);
                    resultCallbackAdapter.onFail(IRongCoreEnum.CoreErrorCode.IPC_DISCONNECT);
                }
            });
        }
    }

    @Override // io.rong.imlib.RongCoreClient
    @TrackPoint(tag = FwLog.DataBuriedTag.A_GET_UNTAGGED_CONVERSATION_LIST_BY_PAGE)
    public void getUntaggedConversationListByPage(final long timestamp, final int count, final boolean topPriority, final IRongCoreCallback.ResultCallback<List<Conversation>> callback) {
        HashMap map = new HashMap();
        map.put("timestamp", Long.valueOf(timestamp));
        map.put(StatsDataManager.COUNT, Integer.valueOf(count));
        map.put("topPriority", Boolean.valueOf(topPriority));
        final IRongCoreCallback.ResultCallback resultCallbackAdapter = DataBuriedHelper.adapter((IRongCoreCallback.ResultCallback) callback, FwLog.DataBuriedTag.A_GET_UNTAGGED_CONVERSATION_LIST_BY_PAGE, "io.rong.imlib.RongCoreClientImpl", "getUntaggedConversationListByPage", (Boolean) false, (Map<String, Object>) map, (Boolean) true);
        if (resultCallbackAdapter == null) {
            RLog.e(TAG, "getConversationsFromTagByPage callback is null!");
            return;
        }
        if (LibParamsVerify.checkInvalid(LibParamsVerify.checkInit(), resultCallbackAdapter)) {
            return;
        }
        if (timestamp < 0) {
            resultCallbackAdapter.onFail(IRongCoreEnum.CoreErrorCode.RC_INVALID_PARAMETER_TIMESTAMP);
        } else {
            final int iMin = count <= 0 ? 20 : Math.min(count, 100);
            runOnWorkThreadForIpc(new IIpcAction() { // from class: io.rong.imlib.RongCoreClientImpl.91
                @Override // io.rong.imlib.IIpcAction
                public void onAction(IHandler iHandler) throws Exception {
                    iHandler.getUntaggedConversationListByPage(timestamp, iMin, topPriority, new ChannelClientImpl.ProgressResultCallback(resultCallbackAdapter));
                }

                @Override // io.rong.imlib.IIpcAction
                public void onIpcError(IRongCoreEnum.CoreErrorCode errorCode) {
                    RLog.e(RongCoreClientImpl.TAG, "getConversationsByPageWithoutTag" + errorCode);
                    resultCallbackAdapter.onFail(IRongCoreEnum.CoreErrorCode.IPC_DISCONNECT);
                }
            });
        }
    }

    @Override // io.rong.imlib.RongCoreClient
    @TrackPoint(tag = FwLog.DataBuriedTag.A_GET_UNREAD_MENTION_ME_CONVERSATION_LIST)
    public void getUnreadMentionMeConversationList(final GetUnreadMentionMeConversationListParams params, final IRongCoreCallback.ResultCallback<List<Conversation>> callback) {
        HashMap map = new HashMap();
        map.put("params", params);
        final IRongCoreCallback.ResultCallback resultCallbackAdapter = DataBuriedHelper.adapter((IRongCoreCallback.ResultCallback) callback, FwLog.DataBuriedTag.A_GET_UNREAD_MENTION_ME_CONVERSATION_LIST, "io.rong.imlib.RongCoreClientImpl", "getUnreadMentionMeConversationList", (Boolean) false, (Map<String, Object>) map, (Boolean) true);
        if (resultCallbackAdapter == null) {
            RLog.e(TAG, "getUnreadMentionMeConversationList callback is null!");
            return;
        }
        if (LibParamsVerify.checkInvalid(LibParamsVerify.checkInit(), resultCallbackAdapter)) {
            return;
        }
        if (params == null) {
            resultCallbackAdapter.onError(IRongCoreEnum.CoreErrorCode.PARAMETER_ERROR);
            return;
        }
        if (LibParamsVerify.checkInvalid(LibParamsVerify.checkGetConversationListTypes(params.getConversationTypes()), resultCallbackAdapter)) {
            return;
        }
        if (params.getTimestamp() < 0) {
            resultCallbackAdapter.onFail(IRongCoreEnum.CoreErrorCode.RC_INVALID_PARAMETER_TIMESTAMP);
        } else if (params.getCount() <= 0 || params.getCount() > 100) {
            resultCallbackAdapter.onFail(IRongCoreEnum.CoreErrorCode.INVALID_PARAMETER_COUNT);
        } else {
            runOnWorkThreadForIpc(new IIpcAction() { // from class: io.rong.imlib.RongCoreClientImpl.92
                @Override // io.rong.imlib.IIpcAction
                public void onAction(IHandler iHandler) throws Exception {
                    iHandler.getUnreadMentionMeConversationList(params, new ChannelClientImpl.ProgressResultCallback(resultCallbackAdapter));
                }

                @Override // io.rong.imlib.IIpcAction
                public void onIpcError(IRongCoreEnum.CoreErrorCode errorCode) {
                    RLog.e(RongCoreClientImpl.TAG, "getUnreadMentionMeConversationList" + errorCode);
                    resultCallbackAdapter.onFail(IRongCoreEnum.CoreErrorCode.IPC_DISCONNECT);
                }
            });
        }
    }

    @Override // io.rong.imlib.RongCoreClient
    @TrackPoint(tag = FwLog.DataBuriedTag.A_GET_UNREAD_COUNT_TAG)
    public void getUnreadCountByTag(final String tagId, final boolean containBlocked, final IRongCoreCallback.ResultCallback<Integer> callback) {
        HashMap map = new HashMap();
        map.put("tagId", tagId);
        map.put("containBlocked", Boolean.valueOf(containBlocked));
        final IRongCoreCallback.ResultCallback resultCallbackAdapter = DataBuriedHelper.adapter((IRongCoreCallback.ResultCallback) callback, FwLog.DataBuriedTag.A_GET_UNREAD_COUNT_TAG, "io.rong.imlib.RongCoreClientImpl", "getUnreadCountByTag", (Boolean) false, (Map<String, Object>) map, (Boolean) false);
        if (resultCallbackAdapter == null) {
            RLog.e(TAG, "getUnreadCountByTag callback is null");
        } else {
            if (LibParamsVerify.checkInvalid(LibParamsVerify.checkInit(), resultCallbackAdapter) || LibParamsVerify.checkInvalid(LibParamsVerify.checkTagId(tagId), resultCallbackAdapter)) {
                return;
            }
            runOnWorkThreadForIpc(new IIpcAction() { // from class: io.rong.imlib.RongCoreClientImpl.93
                @Override // io.rong.imlib.IIpcAction
                public void onAction(IHandler iHandler) throws Exception {
                    iHandler.getUnreadCountByTag(tagId, containBlocked, new ChannelClientImpl.IntegerCallback(resultCallbackAdapter));
                }

                @Override // io.rong.imlib.IIpcAction
                public void onIpcError(IRongCoreEnum.CoreErrorCode errorCode) {
                    RLog.e(RongCoreClientImpl.TAG, "getUnreadCountByTag" + errorCode);
                    resultCallbackAdapter.onFail(IRongCoreEnum.CoreErrorCode.IPC_DISCONNECT);
                }
            });
        }
    }

    @Override // io.rong.imlib.RongCoreClient
    @TrackPoint(tag = FwLog.DataBuriedTag.A_SET_CONVERSATION_TO_TOP_IN_TAG)
    public void setConversationToTopInTag(final String tagId, final ConversationIdentifier conversationIdentifier, final boolean isTop, final IRongCoreCallback.OperationCallback callback) {
        HashMap map = new HashMap();
        map.put("tagId", tagId);
        map.put("conversationIdentifier", conversationIdentifier);
        map.put("isTop", Boolean.valueOf(isTop));
        IRongCoreCallback.OperationCallback operationCallbackAdapter = DataBuriedHelper.adapter(callback, FwLog.DataBuriedTag.A_SET_CONVERSATION_TO_TOP_IN_TAG, "io.rong.imlib.RongCoreClientImpl", "setConversationToTopInTag", (Boolean) false, (Map<String, Object>) map, (Boolean) true);
        if (LibParamsVerify.checkInvalid(LibParamsVerify.checkInit(), operationCallbackAdapter) || LibParamsVerify.checkInvalid(LibParamsVerify.checkTagId(tagId), operationCallbackAdapter) || LibParamsVerify.checkInvalid(LibParamsVerify.checkConversationIdentifier(conversationIdentifier), operationCallbackAdapter)) {
            return;
        }
        if (!isConversationTypeValid(conversationIdentifier)) {
            if (operationCallbackAdapter != null) {
                operationCallbackAdapter.onFail(IRongCoreEnum.CoreErrorCode.RC_CONVERSATION_TAG_INVALID_CONVERSATION_TYPE);
            }
        } else {
            if (LibParamsVerify.checkInvalid(LibParamsVerify.checkConnection(), operationCallbackAdapter)) {
                return;
            }
            final IpcCallbackProxy ipcCallbackProxy = new IpcCallbackProxy(operationCallbackAdapter);
            runOnWorkThreadForIpc(new IIpcAction() { // from class: io.rong.imlib.RongCoreClientImpl.94
                @Override // io.rong.imlib.IIpcAction
                public void onAction(IHandler iHandler) throws Exception {
                    iHandler.setConversationToTopInTag(tagId, conversationIdentifier, isTop, new IRongCoreCallback.DefaultOperationCallback((IpcCallbackProxy<IRongCoreCallback.OperationCallback>) ipcCallbackProxy));
                }

                /* JADX WARN: Multi-variable type inference failed */
                @Override // io.rong.imlib.IIpcAction
                public void onIpcError(IRongCoreEnum.CoreErrorCode errorCode) {
                    RLog.e(RongCoreClientImpl.TAG, "setConversationToTopInTag" + errorCode);
                    if (ipcCallbackProxy.callback != 0) {
                        ((IRongCoreCallback.OperationCallback) ipcCallbackProxy.callback).onFail(IRongCoreEnum.CoreErrorCode.IPC_DISCONNECT);
                        ipcCallbackProxy.callback = null;
                    }
                }
            });
        }
    }

    @Override // io.rong.imlib.RongCoreClient
    public void setPushNotificationListener(final IRongCoreListener.PushNotificationListener listener) {
        this.mPushNotificationListener = listener;
    }

    @Override // io.rong.imlib.RongCoreClient
    public void setTagListener(final IRongCoreListener.TagListener listener) {
        this.mTagListener = listener;
    }

    @Override // io.rong.imlib.RongCoreClient
    public void setMessageBlockListener(IRongCoreListener.MessageBlockListener listener) {
        this.mMessageBlockListener = listener;
    }

    @Override // io.rong.imlib.RongCoreClient
    public void cleanHistoryMessages(final Conversation.ConversationType conversationType, final String targetId, final long recordTime, final boolean cleanRemote, final IRongCoreCallback.OperationCallback callback) {
        ChannelClient.getInstance().cleanHistoryMessages(conversationType, targetId, "", recordTime, cleanRemote, callback);
    }

    @Override // io.rong.imlib.RongCoreClient
    public void cleanRemoteHistoryMessages(final Conversation.ConversationType conversationType, final String targetId, final long recordTime, final IRongCoreCallback.OperationCallback callback) {
        ChannelClient.getInstance().cleanRemoteHistoryMessages(conversationType, targetId, "", recordTime, callback);
    }

    @Override // io.rong.imlib.RongCoreClient
    public void clearConversations(final IRongCoreCallback.ResultCallback<Boolean> callback, final Conversation.ConversationType... conversationTypes) {
        if (LibParamsVerify.checkInvalid(LibParamsVerify.checkInit(), callback)) {
            return;
        }
        ChannelClient.getInstance().clearConversations(callback, "", conversationTypes);
    }

    @Override // io.rong.imlib.RongCoreClient
    public void clearMessages(final Conversation.ConversationType conversationType, final String targetId, final IRongCoreCallback.ResultCallback<Boolean> callback) {
        if (LibParamsVerify.checkInvalid(LibParamsVerify.checkInit(), callback)) {
            return;
        }
        ChannelClient.getInstance().clearMessages(conversationType, targetId, "", callback);
    }

    @Override // io.rong.imlib.RongCoreClient
    public void clearMessagesUnreadStatus(final Conversation.ConversationType conversationType, final String targetId, final IRongCoreCallback.ResultCallback<Boolean> callback) {
        if (LibParamsVerify.checkInvalid(LibParamsVerify.checkInit(), callback)) {
            return;
        }
        if (!checkClearMessageUnreadStatusConversationType(conversationType)) {
            RLog.e(TAG, "clearMessagesUnreadStatus:not support chatroom or ultra group");
            if (callback != null) {
                callback.onError(IRongCoreEnum.CoreErrorCode.RC_INVALID_PARAMETER_CONVERSATION_TYPE_NOT_SUPPORT);
                return;
            }
            return;
        }
        ChannelClient.getInstance().clearMessagesUnreadStatus(conversationType, targetId, "", callback);
    }

    @Override // io.rong.imlib.RongCoreClient
    public void clearMessagesUnreadStatus(final Conversation.ConversationType conversationType, final String targetId, final long timestamp, final IRongCoreCallback.OperationCallback callback) {
        if (LibParamsVerify.checkInvalid(LibParamsVerify.checkInit(), callback)) {
            return;
        }
        if (!checkClearMessageUnreadStatusConversationType(conversationType)) {
            RLog.e(TAG, "clearMessagesUnreadStatus:not support chatroom or ultra group");
            if (callback != null) {
                callback.onError(IRongCoreEnum.CoreErrorCode.RC_INVALID_PARAMETER_CONVERSATION_TYPE_NOT_SUPPORT);
                return;
            }
            return;
        }
        ChannelClient.getInstance().clearMessagesUnreadStatus(conversationType, targetId, "", timestamp, callback);
    }

    private boolean checkClearMessageUnreadStatusConversationType(Conversation.ConversationType conversationType) {
        return (Conversation.ConversationType.ULTRA_GROUP.equals(conversationType) || Conversation.ConversationType.CHATROOM.equals(conversationType)) ? false : true;
    }

    @Override // io.rong.imlib.RongCoreClient
    public void clearTextMessageDraft(Conversation.ConversationType conversationType, String targetId, final IRongCoreCallback.ResultCallback<Boolean> callback) {
        if (LibParamsVerify.checkInvalid(LibParamsVerify.checkInit(), callback)) {
            return;
        }
        ChannelClient.getInstance().clearTextMessageDraft(conversationType, targetId, "", callback);
    }

    @Override // io.rong.imlib.RongCoreClient
    public void deleteMessages(final Conversation.ConversationType conversationType, final String targetId, final IRongCoreCallback.ResultCallback<Boolean> callback) {
        if (LibParamsVerify.checkInvalid(LibParamsVerify.checkInit(), callback)) {
            return;
        }
        ChannelClient.getInstance().deleteMessages(conversationType, targetId, "", callback);
    }

    @Override // io.rong.imlib.RongCoreClient
    public void deleteRemoteMessages(final Conversation.ConversationType conversationType, final String targetId, final Message[] messages, final IRongCoreCallback.OperationCallback callback) {
        ChannelClient.getInstance().deleteRemoteMessages(conversationType, targetId, "", messages, callback);
    }

    @Override // io.rong.imlib.RongCoreClient
    public void getBlockedConversationList(final IRongCoreCallback.ResultCallback<List<Conversation>> callback, final Conversation.ConversationType... conversationTypes) {
        if (LibParamsVerify.checkInvalid(LibParamsVerify.checkInit(), callback)) {
            return;
        }
        ChannelClient.getInstance().getBlockedConversationList(callback, "", conversationTypes);
    }

    @Override // io.rong.imlib.RongCoreClient
    public void getConversation(final Conversation.ConversationType conversationType, final String targetId, final IRongCoreCallback.ResultCallback<Conversation> callback) {
        if (LibParamsVerify.checkInvalid(LibParamsVerify.checkInit(), callback)) {
            return;
        }
        ChannelClient.getInstance().getConversation(conversationType, targetId, "", callback);
    }

    @Override // io.rong.imlib.RongCoreClient
    public void getConversations(List<ConversationIdentifier> conversationIdentifiers, IRongCoreCallback.ResultCallback<List<Conversation>> callback) {
        if (LibParamsVerify.checkInvalid(LibParamsVerify.checkInit(), callback)) {
            return;
        }
        ChannelClient.getInstance().getConversations(conversationIdentifiers, callback);
    }

    @Override // io.rong.imlib.RongCoreClient
    public void getConversationList(final IRongCoreCallback.ResultCallback<List<Conversation>> callback) {
        ChannelClient.getInstance().getConversationList(callback, "");
    }

    @Override // io.rong.imlib.RongCoreClient
    public void getConversationList(final IRongCoreCallback.ResultCallback<List<Conversation>> callback, final Conversation.ConversationType... conversationTypes) {
        if (LibParamsVerify.checkInvalid(LibParamsVerify.checkInit(), callback)) {
            return;
        }
        ChannelClient.getInstance().getConversationList("", callback, conversationTypes);
    }

    @Override // io.rong.imlib.RongCoreClient
    public void getTopConversationList(final IRongCoreCallback.ResultCallback<List<Conversation>> callback, final Conversation.ConversationType... conversationTypes) {
        ChannelClient.getInstance().getTopConversationList(callback, "", conversationTypes);
    }

    @Override // io.rong.imlib.RongCoreClient
    public void getUnreadConversationList(final IRongCoreCallback.ResultCallback<List<Conversation>> callback, final Conversation.ConversationType... conversationTypes) {
        if (LibParamsVerify.checkInvalid(LibParamsVerify.checkInit(), callback)) {
            return;
        }
        ChannelClient.getInstance().getUnreadConversationList(callback, conversationTypes);
    }

    @Override // io.rong.imlib.RongCoreClient
    public void getConversationListByPage(final IRongCoreCallback.ResultCallback<List<Conversation>> callback, final long timeStamp, final int count, final Conversation.ConversationType... conversationTypes) {
        if (LibParamsVerify.checkInvalid(LibParamsVerify.checkInit(), callback)) {
            return;
        }
        getConversationListByPage(callback, timeStamp, count, true, conversationTypes);
    }

    @Override // io.rong.imlib.RongCoreClient
    public void getConversationListByPage(final IRongCoreCallback.ResultCallback<List<Conversation>> callback, final long timeStamp, final int count, final boolean topPriority, final Conversation.ConversationType... conversationTypes) {
        if (LibParamsVerify.checkInvalid(LibParamsVerify.checkInit(), callback)) {
            return;
        }
        ChannelClient.getInstance().getConversationListByPage(callback, timeStamp, count, "", topPriority, conversationTypes);
    }

    @Override // io.rong.imlib.RongCoreClient
    @TrackPoint(tag = FwLog.DataBuriedTag.A_GET_REMOTE_CONVERSATIONS)
    public void getRemoteConversations(final IRongCoreCallback.OperationCallback callback) {
        final IRongCoreCallback.OperationCallback operationCallbackAdapter = DataBuriedHelper.adapter(callback, FwLog.DataBuriedTag.A_GET_REMOTE_CONVERSATIONS, "io.rong.imlib.RongCoreClientImpl", "getRemoteConversations", (Boolean) false, (Map<String, Object>) new HashMap(), (Boolean) true);
        runOnWorkThreadForIpc(new IIpcAction() { // from class: io.rong.imlib.RongCoreClientImpl.95
            @Override // io.rong.imlib.IIpcAction
            public void onAction(IHandler iHandler) throws Exception {
                iHandler.getRemoteConversations(new IRongCoreCallback.DefaultOperationCallback(operationCallbackAdapter));
            }

            @Override // io.rong.imlib.IIpcAction
            public void onIpcError(IRongCoreEnum.CoreErrorCode errorCode) {
                IRongCoreCallback.OperationCallback operationCallback = operationCallbackAdapter;
                if (operationCallback != null) {
                    operationCallback.onFail(errorCode);
                }
            }
        });
    }

    @Override // io.rong.imlib.RongCoreClient
    public void getConversationNotificationStatus(final Conversation.ConversationType conversationType, final String targetId, final IRongCoreCallback.ResultCallback<Conversation.ConversationNotificationStatus> callback) {
        if (LibParamsVerify.checkInvalid(LibParamsVerify.checkInit(), callback)) {
            return;
        }
        ChannelClient.getInstance().getConversationNotificationStatus(conversationType, targetId, "", callback);
    }

    @Override // io.rong.imlib.RongCoreClient
    public void setConversationNotificationStatus(final Conversation.ConversationType conversationType, final String targetId, final Conversation.ConversationNotificationStatus notificationStatus, final IRongCoreCallback.ResultCallback<Conversation.ConversationNotificationStatus> callback) {
        if (LibParamsVerify.checkInvalid(LibParamsVerify.checkInit(), callback)) {
            return;
        }
        ChannelClient.getInstance().setConversationNotificationStatus(conversationType, targetId, "", notificationStatus, callback);
    }

    @Override // io.rong.imlib.RongCoreClient
    public void getConversationTopStatus(final String targetId, final Conversation.ConversationType conversationType, final IRongCoreCallback.ResultCallback<Boolean> callback) {
        if (LibParamsVerify.checkInvalid(LibParamsVerify.checkInit(), callback)) {
            return;
        }
        ChannelClient.getInstance().getConversationTopStatus(targetId, conversationType, "", callback);
    }

    @Override // io.rong.imlib.RongCoreClient
    public void setConversationsToTop(List<ConversationIdentifier> conversationIdentifiers, boolean isTop, ConversationTopOption option, IRongCoreCallback.ResultCallback<Boolean> callback) {
        if (LibParamsVerify.checkInvalid(LibParamsVerify.checkInit(), callback)) {
            return;
        }
        ChannelClient.getInstance().setConversationsToTop(conversationIdentifiers, isTop, option, callback);
    }

    @Override // io.rong.imlib.RongCoreClient
    public void getUnreadCount(String targetId, Conversation.ConversationType conversationType, String[] objectNames, IRongCoreCallback.ResultCallback<Integer> callback) {
        if (LibParamsVerify.checkInvalid(LibParamsVerify.checkInit(), callback)) {
            return;
        }
        ChannelClient.getInstance().getUnreadCount(targetId, conversationType, objectNames, "", callback);
    }

    @Override // io.rong.imlib.RongCoreClient
    public void getHistoryMessages(final Conversation.ConversationType conversationType, final String targetId, final int oldestMessageId, final int count, final IRongCoreCallback.ResultCallback<List<Message>> callback) {
        ChannelClient.getInstance().getHistoryMessages(conversationType, targetId, oldestMessageId, count, "", callback);
    }

    @Override // io.rong.imlib.RongCoreClient
    public void getHistoryMessages(final Conversation.ConversationType conversationType, final String targetId, final List<String> objectNames, final long timestamp, final int count, final RongCommonDefine.GetMessageDirection direction, final IRongCoreCallback.ResultCallback<List<Message>> callback) {
        if (LibParamsVerify.checkInvalid(LibParamsVerify.checkInit(), callback)) {
            return;
        }
        ChannelClient.getInstance().getHistoryMessages(conversationType, targetId, "", objectNames, timestamp, count, direction, callback);
    }

    @Override // io.rong.imlib.RongCoreClient
    public void getHistoryMessages(final Conversation.ConversationType conversationType, final String targetId, final String objectName, final int baseMessageId, final int count, final RongCommonDefine.GetMessageDirection direction, final IRongCoreCallback.ResultCallback<List<Message>> callback) {
        if (LibParamsVerify.checkInvalid(LibParamsVerify.checkInit(), callback)) {
            return;
        }
        ChannelClient.getInstance().getHistoryMessages(conversationType, targetId, "", objectName, baseMessageId, count, direction, callback);
    }

    @Override // io.rong.imlib.RongCoreClient
    public void getHistoryMessages(final Conversation.ConversationType conversationType, final String targetId, final String objectName, final int oldestMessageId, final int count, final IRongCoreCallback.ResultCallback<List<Message>> callback) {
        if (LibParamsVerify.checkInvalid(LibParamsVerify.checkInit(), callback)) {
            return;
        }
        ChannelClient.getInstance().getHistoryMessages(conversationType, targetId, "", objectName, oldestMessageId, count, callback);
    }

    @Override // io.rong.imlib.RongCoreClient
    public void getHistoryMessages(final Conversation.ConversationType conversationType, final String targetId, final long sentTime, final int before, final int after, final IRongCoreCallback.ResultCallback<List<Message>> resultCallback) {
        if (LibParamsVerify.checkInvalid(LibParamsVerify.checkInit(), resultCallback)) {
            return;
        }
        ChannelClient.getInstance().getHistoryMessages(conversationType, targetId, "", sentTime, before, after, resultCallback);
    }

    @Override // io.rong.imlib.RongCoreClient
    public void getLatestMessages(final Conversation.ConversationType conversationType, final String targetId, final int count, final IRongCoreCallback.ResultCallback<List<Message>> callback) {
        if (LibParamsVerify.checkInvalid(LibParamsVerify.checkInit(), callback)) {
            return;
        }
        ChannelClient.getInstance().getLatestMessages(conversationType, targetId, "", count, callback);
    }

    @Override // io.rong.imlib.RongCoreClient
    public void getMessageCount(final Conversation.ConversationType conversationType, final String targetId, final IRongCoreCallback.ResultCallback<Integer> callback) {
        if (LibParamsVerify.checkInvalid(LibParamsVerify.checkInit(), callback)) {
            return;
        }
        ChannelClient.getInstance().getMessageCount(conversationType, targetId, "", callback);
    }

    @Override // io.rong.imlib.RongCoreClient
    public void getMessages(final Conversation.ConversationType conversationType, final String targetId, final HistoryMessageOption historyMsgOption, final IRongCoreCallback.IGetMessageCallback callback) {
        ChannelClient.getInstance().getMessages(conversationType, targetId, "", historyMsgOption, callback);
    }

    @Override // io.rong.imlib.RongCoreClient
    public void getRemoteHistoryMessages(final Conversation.ConversationType conversationType, final String targetId, final long dateTime, final int count, final IRongCoreCallback.ResultCallback<List<Message>> callback) {
        ChannelClient.getInstance().getRemoteHistoryMessages(conversationType, targetId, "", dateTime, count, callback);
    }

    @Override // io.rong.imlib.RongCoreClient
    public void getRemoteHistoryMessages(final Conversation.ConversationType conversationType, final String targetId, final RemoteHistoryMsgOption remoteHistoryMsgOption, final IRongCoreCallback.ResultCallback<List<Message>> callback) {
        ChannelClient.getInstance().getRemoteHistoryMessages(conversationType, targetId, "", remoteHistoryMsgOption, callback);
    }

    @Override // io.rong.imlib.RongCoreClient
    public void getTextMessageDraft(final Conversation.ConversationType conversationType, final String targetId, final IRongCoreCallback.ResultCallback<String> callback) {
        if (LibParamsVerify.checkInvalid(LibParamsVerify.checkInit(), callback)) {
            return;
        }
        ChannelClient.getInstance().getTextMessageDraft(conversationType, targetId, "", callback);
    }

    @Override // io.rong.imlib.RongCoreClient
    public void getTheFirstUnreadMessage(final Conversation.ConversationType conversationType, final String targetId, final IRongCoreCallback.ResultCallback<Message> callback) {
        if (LibParamsVerify.checkInvalid(LibParamsVerify.checkInit(), callback)) {
            return;
        }
        ChannelClient.getInstance().getTheFirstUnreadMessage(conversationType, targetId, "", callback);
    }

    @Override // io.rong.imlib.RongCoreClient
    public void getTotalUnreadCount(final IRongCoreCallback.ResultCallback<Integer> callback) {
        if (LibParamsVerify.checkInvalid(LibParamsVerify.checkInit(), callback)) {
            return;
        }
        ChannelClient.getInstance().getTotalUnreadCount("", callback);
    }

    @Override // io.rong.imlib.RongCoreClient
    public Collection<TypingStatus> getTypingUserListFromConversation(Conversation.ConversationType conversationType, String targetId) {
        return ChannelClient.getInstance().getTypingUserListFromConversation(conversationType, targetId, "");
    }

    @Override // io.rong.imlib.RongCoreClient
    public void getUnreadCount(final Conversation.ConversationType conversationType, final String targetId, final IRongCoreCallback.ResultCallback<Integer> callback) {
        if (LibParamsVerify.checkInvalid(LibParamsVerify.checkInit(), callback)) {
            return;
        }
        ChannelClient.getInstance().getUnreadCount(conversationType, targetId, "", callback);
    }

    @Override // io.rong.imlib.RongCoreClient
    public void getUnreadCount(Conversation.ConversationType[] conversationTypes, IRongCoreCallback.ResultCallback<Integer> callback) {
        if (LibParamsVerify.checkInvalid(LibParamsVerify.checkInit(), callback)) {
            return;
        }
        getUnreadCount(callback, conversationTypes);
    }

    @Override // io.rong.imlib.RongCoreClient
    public void getUnreadCount(final Conversation.ConversationType[] conversationTypes, final boolean containBlocked, final IRongCoreCallback.ResultCallback<Integer> callback) {
        if (LibParamsVerify.checkInvalid(LibParamsVerify.checkInit(), callback)) {
            return;
        }
        ChannelClient.getInstance().getUnreadCount(conversationTypes, "", containBlocked, callback);
    }

    @Override // io.rong.imlib.RongCoreClient
    public void getUnreadCount(final IRongCoreCallback.ResultCallback<Integer> callback, final Conversation.ConversationType... conversationTypes) {
        if (LibParamsVerify.checkInvalid(LibParamsVerify.checkInit(), callback)) {
            return;
        }
        ChannelClient.getInstance().getUnreadCount(callback, "", conversationTypes);
    }

    @Override // io.rong.imlib.RongCoreClient
    public void getUnreadMentionedMessages(final Conversation.ConversationType conversationType, final String targetId, final IRongCoreCallback.ResultCallback<List<Message>> callback) {
        if (LibParamsVerify.checkInvalid(LibParamsVerify.checkInit(), callback)) {
            return;
        }
        ChannelClient.getInstance().getUnreadMentionedMessages(conversationType, targetId, "", callback);
    }

    @Override // io.rong.imlib.RongCoreClient
    public void getUnreadMentionedMessages(final Conversation.ConversationType conversationType, final String targetId, final int count, final boolean desc, final IRongCoreCallback.ResultCallback<List<Message>> callback) {
        if (LibParamsVerify.checkInvalid(LibParamsVerify.checkInit(), callback)) {
            return;
        }
        ChannelClient.getInstance().getUnreadMentionedMessages(conversationType, targetId, "", count, desc, callback);
    }

    @Override // io.rong.imlib.RongCoreClient
    public void insertIncomingMessage(final Conversation.ConversationType type, final String targetId, final String senderUserId, final Message.ReceivedStatus receivedStatus, final MessageContent content, final long sentTime, final IRongCoreCallback.ResultCallback<Message> resultCallback) {
        if (LibParamsVerify.checkInvalid(LibParamsVerify.checkInit(), resultCallback)) {
            return;
        }
        ChannelClient.getInstance().insertIncomingMessage(type, targetId, "", senderUserId, receivedStatus, content, sentTime, resultCallback);
    }

    @Override // io.rong.imlib.RongCoreClient
    public void insertIncomingMessage(Conversation.ConversationType type, String targetId, String senderUserId, Message.ReceivedStatus receivedStatus, MessageContent content, IRongCoreCallback.ResultCallback<Message> resultCallback) {
        if (LibParamsVerify.checkInvalid(LibParamsVerify.checkInit(), resultCallback)) {
            return;
        }
        insertIncomingMessage(type, targetId, senderUserId, receivedStatus, content, System.currentTimeMillis(), resultCallback);
    }

    @Override // io.rong.imlib.RongCoreClient
    public void insertOutgoingMessage(final Conversation.ConversationType type, final String targetId, final Message.SentStatus sentStatus, final MessageContent content, final long sentTime, final IRongCoreCallback.ResultCallback<Message> resultCallback) {
        if (LibParamsVerify.checkInvalid(LibParamsVerify.checkInit(), resultCallback)) {
            return;
        }
        ChannelClient.getInstance().insertOutgoingMessage(type, targetId, "", sentStatus, content, sentTime, resultCallback);
    }

    @Override // io.rong.imlib.RongCoreClient
    @TrackPoint(tag = FwLog.DataBuriedTag.A_SET_MESSAGE_CONTENT)
    public void setMessageContent(final int messageId, final MessageContent content, final String objectName, final List<String> searchWords, final IRongCoreCallback.ResultCallback<Boolean> callback) {
        HashMap map = new HashMap();
        map.put("messageId", Integer.valueOf(messageId));
        map.put("content", content);
        map.put("objectName", objectName);
        map.put("searchWords", searchWords);
        final IRongCoreCallback.ResultCallback resultCallbackAdapter = DataBuriedHelper.adapter((IRongCoreCallback.ResultCallback) callback, FwLog.DataBuriedTag.A_SET_MESSAGE_CONTENT, "io.rong.imlib.RongCoreClientImpl", "setMessageContent", (Boolean) false, (Map<String, Object>) map, (Boolean) false);
        if (messageId <= 0) {
            if (resultCallbackAdapter != null) {
                resultCallbackAdapter.onError(IRongCoreEnum.CoreErrorCode.RC_INVALID_PARAMETER_MESSAGE_ID);
                return;
            }
            return;
        }
        if (content == null) {
            if (resultCallbackAdapter != null) {
                resultCallbackAdapter.onError(IRongCoreEnum.CoreErrorCode.RC_INVALID_PARAMETER_MESSAGE_CONTENT);
                return;
            }
            return;
        }
        if (TextUtils.isEmpty(objectName)) {
            if (resultCallbackAdapter != null) {
                resultCallbackAdapter.onError(IRongCoreEnum.CoreErrorCode.INVALID_PARAMETER_MESSAGE_OBJECT_NAME);
                return;
            }
            return;
        }
        StringBuilder sb = new StringBuilder("");
        if (searchWords != null && !searchWords.isEmpty()) {
            for (String str : searchWords) {
                if (str != null) {
                    sb.append(str);
                    sb.append(SignParameters.NEW_LINE);
                }
            }
        }
        final byte[] bArrEncode = content.encode();
        final String string = sb.toString();
        runOnWorkThreadForIpc(new IIpcAction() { // from class: io.rong.imlib.RongCoreClientImpl.96
            @Override // io.rong.imlib.IIpcAction
            public void onAction(IHandler iHandler) throws Exception {
                boolean messageContent = iHandler.setMessageContent(messageId, bArrEncode, objectName, string);
                IRongCoreCallback.ResultCallback resultCallback = resultCallbackAdapter;
                if (resultCallback != null) {
                    resultCallback.onSuccess(Boolean.valueOf(messageContent));
                }
            }

            @Override // io.rong.imlib.IIpcAction
            public void onIpcError(IRongCoreEnum.CoreErrorCode errorCode) {
                RLog.e(RongCoreClientImpl.TAG, "setMessageContent" + errorCode);
                RongCoreClientImpl.this.ipcDisconnectBooleanCallback(resultCallbackAdapter);
            }
        });
    }

    @Override // io.rong.imlib.RongCoreClient
    public void insertOutgoingMessage(Conversation.ConversationType type, String targetId, Message.SentStatus sentStatus, MessageContent content, IRongCoreCallback.ResultCallback<Message> resultCallback) {
        if (LibParamsVerify.checkInvalid(LibParamsVerify.checkInit(), resultCallback)) {
            return;
        }
        insertOutgoingMessage(type, targetId, sentStatus, content, System.currentTimeMillis(), resultCallback);
    }

    @Override // io.rong.imlib.RongCoreClient
    public void removeConversation(final Conversation.ConversationType conversationType, final String targetId, final IRongCoreCallback.ResultCallback<Boolean> callback) {
        ChannelClient.getInstance().removeConversation(conversationType, targetId, "", callback);
    }

    @Override // io.rong.imlib.RongCoreClient
    public void removeConversation(Conversation.ConversationType conversationType, String targetId, boolean isDeleteRemote, IRongCoreCallback.OperationCallback callback) {
        ChannelClient.getInstance().removeConversation(conversationType, targetId, "", isDeleteRemote, callback);
    }

    @Override // io.rong.imlib.RongCoreClient
    public void batchDeleteConversations(ConversationBatchDeletionParams params, IRongCoreCallback.OperationCallback callback) {
        ChannelClient.getInstance().batchDeleteConversations(params, callback);
    }

    @Override // io.rong.imlib.RongCoreClient
    public void saveTextMessageDraft(Conversation.ConversationType conversationType, String targetId, final String content, final IRongCoreCallback.ResultCallback<Boolean> callback) {
        if (LibParamsVerify.checkInvalid(LibParamsVerify.checkInit(), callback)) {
            return;
        }
        ChannelClient.getInstance().saveTextMessageDraft(conversationType, targetId, "", content, callback);
    }

    @Override // io.rong.imlib.RongCoreClient
    public void searchConversations(final String keyword, final Conversation.ConversationType[] conversationTypes, final String[] objectNames, final IRongCoreCallback.ResultCallback<List<SearchConversationResult>> resultCallback) {
        if (LibParamsVerify.checkInvalid(LibParamsVerify.checkInit(), resultCallback)) {
            return;
        }
        ChannelClient.getInstance().searchConversations(keyword, conversationTypes, "", objectNames, resultCallback);
    }

    @Override // io.rong.imlib.RongCoreClient
    public void searchMessages(final Conversation.ConversationType conversationType, final String targetId, final String keyword, final int count, final long beginTime, final IRongCoreCallback.ResultCallback<List<Message>> resultCallback) {
        if (LibParamsVerify.checkInvalid(LibParamsVerify.checkInit(), resultCallback)) {
            return;
        }
        ChannelClient.getInstance().searchMessages(conversationType, targetId, "", keyword, count, beginTime, resultCallback);
    }

    @Override // io.rong.imlib.RongCoreClient
    public void searchMessages(final Conversation.ConversationType conversationType, final String targetId, final String keyword, final long startTime, final long endTime, final int offset, final int limit, final IRongCoreCallback.ResultCallback<List<Message>> resultCallback) {
        if (LibParamsVerify.checkInvalid(LibParamsVerify.checkInit(), resultCallback)) {
            return;
        }
        ChannelClient.getInstance().searchMessages(conversationType, targetId, "", keyword, startTime, endTime, offset, limit, resultCallback);
    }

    @Override // io.rong.imlib.RongCoreClient
    public void searchMessages(ConversationIdentifier conversationIdentifier, String keyword, String[] objectNameList, int limit, long startTime, IRongCoreCallback.ResultCallback<List<Message>> resultCallback) {
        if (LibParamsVerify.checkInvalid(LibParamsVerify.checkInit(), resultCallback)) {
            return;
        }
        ChannelClient.getInstance().searchMessages(conversationIdentifier, keyword, objectNameList, limit, startTime, resultCallback);
    }

    @Override // io.rong.imlib.RongCoreClient
    public void searchMessagesByUser(final Conversation.ConversationType conversationType, final String targetId, final String userId, final int count, final long beginTime, final IRongCoreCallback.ResultCallback<List<Message>> resultCallback) {
        if (LibParamsVerify.checkInvalid(LibParamsVerify.checkInit(), resultCallback)) {
            return;
        }
        ChannelClient.getInstance().searchMessagesByUser(conversationType, targetId, "", userId, count, beginTime, resultCallback);
    }

    @Override // io.rong.imlib.RongCoreClient
    @TrackPoint(tag = FwLog.DataBuriedTag.A_SEARCH_MSG)
    public void searchMessagesWithParams(final SearchMessageParams params, final IRongCoreCallback.ExResultCallback<List<Message>, Integer> callback) {
        HashMap map = new HashMap();
        map.put("params", params);
        final IRongCoreCallback.ExResultCallback exResultCallbackAdapter = DataBuriedHelper.adapter((IRongCoreCallback.ExResultCallback) callback, FwLog.DataBuriedTag.A_SEARCH_MSG, "io.rong.imlib.RongCoreClientImpl", "searchMessagesWithParams", (Boolean) false, (Map<String, Object>) map, (Boolean) true);
        if (LibParamsVerify.checkInvalid(LibParamsVerify.checkInit(), exResultCallbackAdapter)) {
            return;
        }
        if (params == null) {
            exResultCallbackAdapter.onError(IRongCoreEnum.CoreErrorCode.PARAMETER_ERROR);
            return;
        }
        if (!TextUtils.isEmpty(params.getKeyword()) && params.getKeyword().length() > 1000) {
            exResultCallbackAdapter.onError(IRongCoreEnum.CoreErrorCode.INVALID_PARAMETER_KEYWORD);
            return;
        }
        if (params.getLimit() < 0) {
            exResultCallbackAdapter.onError(IRongCoreEnum.CoreErrorCode.INVALID_PARAMETER_LIMIT);
            return;
        }
        if (params.getLimit() <= 0 || params.getLimit() > 100) {
            params.setLimit(100);
        }
        if (params.getOffset() < 0) {
            exResultCallbackAdapter.onFail(IRongCoreEnum.CoreErrorCode.INVALID_PARAMETER_OFFSET);
            return;
        }
        if (params.getTimeRange() != null) {
            if (params.getTimeRange().getStartTime() < 0) {
                exResultCallbackAdapter.onFail(IRongCoreEnum.CoreErrorCode.RC_INVALID_PARAMETER_TIMESTAMP);
                return;
            } else if (params.getTimeRange().getEndTime() < 0) {
                exResultCallbackAdapter.onFail(IRongCoreEnum.CoreErrorCode.RC_INVALID_PARAMETER_TIMESTAMP);
                return;
            } else if (params.getTimeRange().getStartTime() > params.getTimeRange().getEndTime()) {
                exResultCallbackAdapter.onFail(IRongCoreEnum.CoreErrorCode.RC_INVALID_PARAMETER_TIMESTAMP);
                return;
            }
        }
        if (params.getConversationFilter() != null) {
            List<Conversation.ConversationType> conversationTypes = params.getConversationFilter().getConversationTypes();
            if (conversationTypes != null) {
                Iterator<Conversation.ConversationType> it = conversationTypes.iterator();
                while (it.hasNext()) {
                    if (LibParamsVerify.checkInvalid(LibParamsVerify.checkSearchConversationType(it.next()), exResultCallbackAdapter)) {
                        return;
                    }
                }
            }
            List<String> targetIds = params.getConversationFilter().getTargetIds();
            if (targetIds != null && !targetIds.isEmpty()) {
                if (targetIds.size() > 20) {
                    exResultCallbackAdapter.onError(IRongCoreEnum.CoreErrorCode.INVALID_PARAMETER_TARGETID_LIST);
                    return;
                }
                for (String str : targetIds) {
                    if (str.isEmpty() || str.length() > 64) {
                        exResultCallbackAdapter.onError(IRongCoreEnum.CoreErrorCode.INVALID_PARAMETER_TARGETID_LIST);
                        return;
                    }
                }
            }
            List<String> channelIds = params.getConversationFilter().getChannelIds();
            if (channelIds != null && !channelIds.isEmpty()) {
                if (channelIds.size() > 20) {
                    exResultCallbackAdapter.onError(IRongCoreEnum.CoreErrorCode.RC_INVALID_PARAMETER_CHANNEL_ID);
                    return;
                }
                Iterator<String> it2 = channelIds.iterator();
                while (it2.hasNext()) {
                    if (LibParamsVerify.checkInvalid(LibParamsVerify.checkChannelId(it2.next()), exResultCallbackAdapter)) {
                        return;
                    }
                }
            }
        }
        if (params.getMessageFilter() != null) {
            List<String> senderIds = params.getMessageFilter().getSenderIds();
            if (senderIds != null) {
                if (!senderIds.isEmpty() && senderIds.size() > 20) {
                    exResultCallbackAdapter.onError(IRongCoreEnum.CoreErrorCode.RC_INVALID_PARAMETER_USERIDLIST);
                    return;
                }
                for (String str2 : senderIds) {
                    if (str2.isEmpty() || str2.length() > 64) {
                        exResultCallbackAdapter.onError(IRongCoreEnum.CoreErrorCode.RC_INVALID_PARAMETER_USERIDLIST);
                        return;
                    }
                }
            }
            List<String> objectNames = params.getMessageFilter().getObjectNames();
            if (objectNames != null) {
                List<String> listSubList = objectNames.subList(0, Math.min(objectNames.size(), 300));
                params.getMessageFilter().setObjectNames(listSubList);
                for (String str3 : listSubList) {
                    if (TextUtils.isEmpty(str3) || str3.length() > 128) {
                        exResultCallbackAdapter.onError(IRongCoreEnum.CoreErrorCode.INVALID_PARAMETER_MESSAGE_OBJECT_NAME);
                        return;
                    }
                }
            }
        }
        runOnWorkThreadForIpc(new IIpcAction() { // from class: io.rong.imlib.RongCoreClientImpl.97
            @Override // io.rong.imlib.IIpcAction
            public void onAction(IHandler iHandler) throws Exception {
                iHandler.searchMessagesWithParams(params, new ChannelClientImpl.ProgressExResultCallback(exResultCallbackAdapter));
            }

            @Override // io.rong.imlib.IIpcAction
            public void onIpcError(IRongCoreEnum.CoreErrorCode errorCode) {
                RLog.e(RongCoreClientImpl.TAG, "searchMessageWithParams" + errorCode);
                IRongCoreCallback.ExResultCallback exResultCallback = exResultCallbackAdapter;
                if (exResultCallback != null) {
                    exResultCallback.onFail(IRongCoreEnum.CoreErrorCode.IPC_DISCONNECT);
                }
            }
        });
    }

    @Override // io.rong.imlib.RongCoreClient
    public void sendDirectionalMessage(Conversation.ConversationType type, String targetId, MessageContent content, final String[] userIds, final String pushContent, final String pushData, final SendMessageOption option, final IRongCoreCallback.ISendMessageCallback callback) {
        ChannelClient.getInstance().sendDirectionalMessage(type, targetId, "", content, userIds, pushContent, pushData, option, callback);
    }

    @Override // io.rong.imlib.RongCoreClient
    public void sendDirectionalMessage(final Message message, final String[] userIds, final String pushContent, final String pushData, final SendMessageOption option, final IRongCoreCallback.ISendMessageCallback callback) {
        ChannelClient.getInstance().sendDirectionalMessage(message, userIds, pushContent, pushData, option, callback);
    }

    @Override // io.rong.imlib.RongCoreClient
    public void sendDirectionalMessage(Conversation.ConversationType type, String targetId, MessageContent content, String[] userIds, String pushContent, String pushData, IRongCoreCallback.ISendMessageCallback callback) {
        sendDirectionalMessage(type, targetId, content, userIds, pushContent, pushData, null, callback);
    }

    @Override // io.rong.imlib.RongCoreClient
    public void sendDirectionalMessage(Message message, String[] userIds, String pushContent, String pushData, IRongCoreCallback.ISendMessageCallback callback) {
        sendDirectionalMessage(message, userIds, pushContent, pushData, null, callback);
    }

    @Override // io.rong.imlib.RongCoreClient
    public void sendImageMessage(Conversation.ConversationType type, String targetId, MessageContent content, String pushContent, String pushData, final IRongCoreCallback.SendImageMessageCallback callback) {
        ChannelClient.getInstance().sendImageMessage(type, targetId, "", content, pushContent, pushData, callback);
    }

    @Override // io.rong.imlib.RongCoreClient
    public void sendReadReceiptMessage(Conversation.ConversationType conversationType, String targetId, long timestamp, IRongCoreCallback.ISendMessageCallback callback) {
        ChannelClient.getInstance().sendReadReceiptMessage(conversationType, targetId, "", timestamp, callback);
    }

    @Override // io.rong.imlib.RongCoreClient
    public void sendReadReceiptMessage(Conversation.ConversationType conversationType, String targetId, long timestamp) {
        sendReadReceiptMessage(conversationType, targetId, timestamp, null);
    }

    @Override // io.rong.imlib.RongCoreClient
    public void sendReadReceiptResponse(Conversation.ConversationType type, String targetId, final List<Message> messageList, final IRongCoreCallback.OperationCallback callback) {
        ChannelClient.getInstance().sendReadReceiptResponse(type, targetId, "", messageList, callback);
    }

    @Override // io.rong.imlib.RongCoreClient
    public void sendTypingStatus(Conversation.ConversationType conversationType, String targetId, String typingContentType) {
        ChannelClient.getInstance().sendTypingStatus(conversationType, targetId, "", typingContentType);
    }

    @Override // io.rong.imlib.RongCoreClient
    public void setConversationToTop(final Conversation.ConversationType conversationType, final String targetId, final boolean isTop, final boolean needCreate, final IRongCoreCallback.ResultCallback<Boolean> callback) {
        setConversationToTop(conversationType, targetId, isTop, needCreate, true, callback);
    }

    @Override // io.rong.imlib.RongCoreClient
    public void setConversationToTop(final Conversation.ConversationType conversationType, final String targetId, final boolean isTop, final boolean needCreate, final boolean needUpdateTime, final IRongCoreCallback.ResultCallback<Boolean> callback) {
        ChannelClient.getInstance().setConversationToTop(conversationType, targetId, "", isTop, needCreate, needUpdateTime, callback);
    }

    @Override // io.rong.imlib.RongCoreClient
    public void setConversationToTop(Conversation.ConversationType conversationType, String targetId, boolean isTop, IRongCoreCallback.ResultCallback<Boolean> callback) {
        setConversationToTop(conversationType, targetId, isTop, true, callback);
    }

    @Override // io.rong.imlib.RongCoreClient
    public void syncConversationReadStatus(Conversation.ConversationType type, String targetId, long timestamp, final IRongCoreCallback.OperationCallback callback) {
        ChannelClient.getInstance().syncConversationReadStatus(type, targetId, "", timestamp, callback);
    }

    @Override // io.rong.imlib.RongCoreClient
    public void updateConversationInfo(final Conversation.ConversationType conversationType, final String targetId, final String title, final String portrait, final IRongCoreCallback.ResultCallback<Boolean> callback) {
        if (LibParamsVerify.checkInvalid(LibParamsVerify.checkInit(), callback)) {
            return;
        }
        ChannelClient.getInstance().updateConversationInfo(conversationType, targetId, "", title, portrait, callback);
    }

    public String getToken() {
        if (this.mOption.get() == null) {
            return null;
        }
        return this.mOption.get().getToken();
    }

    private enum PushSettings {
        PUSH_SETTINGS_LANGUAGE(1),
        PUSH_SETTINGS_SHOW_CONTENT(2),
        PUSH_SETTINGS_RECEIVE(3);

        private int value;

        PushSettings(int value) {
            this.value = value;
        }

        public int getValue() {
            return this.value;
        }
    }

    private enum PushStatus {
        STATUS_ON("1"),
        STATUS_OFF("0");

        private String value;

        PushStatus(String value) {
            this.value = value;
        }

        public String getValue() {
            return this.value;
        }
    }

    private static class SingletonHolder {
        static RongCoreClientImpl sInstance = new RongCoreClientImpl();

        private SingletonHolder() {
        }
    }

    private class ConnectRunnable implements Runnable {
        IRongCoreCallback.ConnectCallback callback;
        ConnectOption option;
        int rsn;

        ConnectRunnable(ConnectOption option, int rsn, IRongCoreCallback.ConnectCallback callback) {
            RLog.d(RongCoreClientImpl.TAG, "[connect] ConnectRunnable for connect");
            this.option = option;
            this.callback = callback;
        }

        @Override // java.lang.Runnable
        public void run() {
            RLog.d(RongCoreClientImpl.TAG, "[connect] ConnectRunnable do connect!");
            RongCoreClientImpl.this.m421lambda$connectServer$0$iorongimlibRongCoreClientImpl(this.option, false, this.rsn, this.callback);
        }
    }

    class StatusListener extends IConnectionStatusListener.Stub {
        StatusListener() {
        }

        @Override // io.rong.imlib.IConnectionStatusListener.Stub, android.os.Binder
        public boolean onTransact(int code, Parcel data, Parcel reply, int flags) throws RemoteException {
            try {
                return super.onTransact(code, data, reply, flags);
            } catch (RuntimeException e) {
                RLog.e(RongCoreClientImpl.TAG, "StatusListener Unexpected remote exception", e);
                throw e;
            }
        }

        @Override // io.rong.imlib.IConnectionStatusListener
        public void onChanged(int status) throws RemoteException {
            IRongCoreListener.ConnectionStatusListener.ConnectionStatus connectionStatusValueOf = IRongCoreListener.ConnectionStatusListener.ConnectionStatus.valueOf(status);
            RLog.d(RongCoreClientImpl.TAG, "[connect] onChanged cur = " + RongCoreClientImpl.this.mConnectionStatus + ", to = " + connectionStatusValueOf);
            onConnectionStatusChange(connectionStatusValueOf);
        }

        void onConnectionStatusChange(final IRongCoreListener.ConnectionStatusListener.ConnectionStatus status) {
            RongCoreClientImpl.this.mConnectionStatus = status;
            if (status.equals(IRongCoreListener.ConnectionStatusListener.ConnectionStatus.CONNECTED)) {
                MessageBufferPool.getInstance().retrySendMessages();
            }
            ModuleManager.connectivityChanged(status);
            RongCoreClientImpl.this.imLibExtensionModuleManager.onConnectStatusChanged(status);
            RongCoreClientImpl.this.runOnUiThreadSafety(new Runnable() { // from class: io.rong.imlib.RongCoreClientImpl.StatusListener.1
                @Override // java.lang.Runnable
                public void run() {
                    if (RongCoreClientImpl.sConnectionListener != null) {
                        RongCoreClientImpl.sConnectionListener.onChanged(status);
                    }
                }
            });
        }
    }

    private void setMessageDeliverListener(IRongCoreListener.MessageDeliverListener messageDeliverListener) {
        this.messageDeliverListener = messageDeliverListener;
    }

    private void getPrivateMessageDeliverTime(final String uid, final IRongCoreCallback.ResultCallback<Long> callback) {
        ChannelClient.getInstance().getPrivateMessageDeliverTime(uid, "", new IRongCoreCallback.ResultCallback<Long>() { // from class: io.rong.imlib.RongCoreClientImpl.98
            @Override // io.rong.imlib.IRongCoreCallback.ResultCallback
            public void onSuccess(Long deliverTime) {
                IRongCoreCallback.ResultCallback resultCallback = callback;
                if (resultCallback != null) {
                    resultCallback.onSuccess(deliverTime);
                }
            }

            @Override // io.rong.imlib.IRongCoreCallback.ResultCallback
            public void onError(IRongCoreEnum.CoreErrorCode e) {
                IRongCoreCallback.ResultCallback resultCallback = callback;
                if (resultCallback != null) {
                    resultCallback.onError(e);
                }
            }
        });
    }

    private void getGroupMessageDeliverList(final String uid, final String targetId, final IRongCoreListener.IGetGroupMessageDeliverListCallback callback) {
        ChannelClient.getInstance().getGroupMessageDeliverList(uid, targetId, "", new IRongCoreListener.IGetGroupMessageDeliverListCallback() { // from class: io.rong.imlib.RongCoreClientImpl.99
            @Override // io.rong.imlib.IRongCoreListener.IGetGroupMessageDeliverListCallback
            public void onSuccess(int totalCount, List<GroupMessageDeliverUser> users) {
                IRongCoreListener.IGetGroupMessageDeliverListCallback iGetGroupMessageDeliverListCallback = callback;
                if (iGetGroupMessageDeliverListCallback != null) {
                    iGetGroupMessageDeliverListCallback.onSuccess(totalCount, users);
                }
            }

            @Override // io.rong.imlib.IRongCoreListener.IGetGroupMessageDeliverListCallback
            public void onError(IRongCoreEnum.CoreErrorCode coreErrorCode) {
                IRongCoreListener.IGetGroupMessageDeliverListCallback iGetGroupMessageDeliverListCallback = callback;
                if (iGetGroupMessageDeliverListCallback != null) {
                    iGetGroupMessageDeliverListCallback.onError(coreErrorCode);
                }
            }
        });
    }

    private void forceReconnect(final IRongCoreCallback.ConnectCallback callback) {
        runOnWorkThreadForIpc(new IIpcAction() { // from class: io.rong.imlib.RongCoreClientImpl.100
            @Override // io.rong.imlib.IIpcAction
            public void onAction(IHandler iHandler) throws Exception {
                iHandler.forceReconnect(new IConnectStringCallback.Stub() { // from class: io.rong.imlib.RongCoreClientImpl.100.1
                    @Override // io.rong.imlib.IConnectStringCallback
                    public void onComplete(String string) throws RemoteException {
                        if (callback != null) {
                            callback.onCallback(string);
                        }
                    }

                    @Override // io.rong.imlib.IConnectStringCallback
                    public void onFailure(int coreErrorCode) throws RemoteException {
                        if (callback != null) {
                            callback.onFail(coreErrorCode);
                        }
                    }

                    @Override // io.rong.imlib.IConnectStringCallback
                    public void OnDatabaseOpened(int code, boolean recreate) throws RemoteException {
                        if (callback != null) {
                            IRongCoreEnum.DatabaseOpenStatus databaseOpenStatusValueOf = IRongCoreEnum.DatabaseOpenStatus.valueOf(code);
                            callback.onDatabaseOpened(databaseOpenStatusValueOf);
                            callback.onDatabaseOpened(databaseOpenStatusValueOf, recreate);
                        }
                    }
                });
            }

            @Override // io.rong.imlib.IIpcAction
            public void onIpcError(IRongCoreEnum.CoreErrorCode errorCode) {
                IRongCoreCallback.ConnectCallback connectCallback = callback;
                if (connectCallback != null) {
                    connectCallback.onFail(IRongCoreEnum.ConnectionErrorCode.IPC_DISCONNECT);
                }
            }
        });
    }

    private boolean checkSDKVersion() throws NumberFormatException {
        String version = RongCoreClient.getVersion();
        String[] strArrSplit = version.split("\\.");
        if (strArrSplit.length < 3) {
            return false;
        }
        for (String str : strArrSplit) {
            try {
                Integer.parseInt(str);
            } catch (Exception unused) {
                RLog.e(TAG, "check sdk version error,version is " + version);
                return false;
            }
        }
        return true;
    }

    @Override // io.rong.imlib.RongCoreClient
    public RCConfiguration getRCConfiguration() {
        return RCConfiguration.getInstance();
    }

    @Override // io.rong.imlib.RongCoreClient
    public void updateRcConfiguration(final RCConfiguration configuration) {
        if (this.processMode == IRongCoreEnum.ProcessModeEnum.SINGLE) {
            FwLog.write(2, 0, FwLog.LogTag.A_SET_CONFIG_E.getTag(), "desc", "No update is required in a single-process mode.");
            return;
        }
        if (configuration == null) {
            FwLog.write(2, 0, FwLog.LogTag.A_SET_CONFIG_E.getTag(), "desc", "updateRcConfiguration Failed: RCConfiguration is null");
        } else if (!configuration.isInitialized()) {
            FwLog.write(2, 0, FwLog.LogTag.A_SET_CONFIG_E.getTag(), "desc", "updateRcConfiguration Failed: RCConfiguration not initialize");
        } else {
            FwLog.write(5, 0, FwLog.LogTag.A_SET_CONFIG_O.getTag(), "config", configuration.toString());
            runOnWorkThreadForIpc(new IIpcAction() { // from class: io.rong.imlib.RongCoreClientImpl.101
                @Override // io.rong.imlib.IIpcAction
                public void onAction(IHandler iHandler) throws Exception {
                    iHandler.syncRcConfiguration(configuration);
                }

                @Override // io.rong.imlib.IIpcAction
                public void onIpcError(IRongCoreEnum.CoreErrorCode errorCode) {
                    FwLog.write(2, 0, FwLog.LogTag.A_SET_CONFIG_E.getTag(), "config|error", configuration.toString(), errorCode);
                }
            });
        }
    }

    @Override // io.rong.imlib.RongCoreClient
    public boolean isTextTranslationSupported() {
        try {
            if (this.provider.getService() == null || Class.forName("io.rong.imlib.translation.TranslationClient") == null) {
                return false;
            }
            return this.provider.getService().isSupportTranslation();
        } catch (Exception e) {
            RLog.e(TAG, e.toString());
            return false;
        }
    }

    @Override // io.rong.imlib.RongCoreClient
    public TranslationInfo getTranslationInfo(int messageId, String language) {
        try {
            if (this.provider.getService() == null) {
                return null;
            }
            return this.provider.getService().getTranslationInfo(messageId, language);
        } catch (RemoteException e) {
            RLog.e(TAG, e.getMessage());
            return null;
        }
    }

    @Override // io.rong.imlib.RongCoreClient
    public void saveMessageTranslation(final int messageId, final String content, final String targetLanguage) {
        final long jCurrentTimeMillis = System.currentTimeMillis();
        FwLog.info(FwLog.LogTag.A_SAVE_MSG_TRANSLATION_T, FwLog.param("session", Long.valueOf(jCurrentTimeMillis)).add("messageId", Integer.valueOf(messageId)).add("content", content).add("targetLanguage", targetLanguage));
        runOnCurrentThreadForIpc(new IIpcAction() { // from class: io.rong.imlib.RongCoreClientImpl.102
            @Override // io.rong.imlib.IIpcAction
            public void onAction(IHandler iHandler) throws Exception {
                iHandler.saveMessageTranslation(messageId, content, targetLanguage);
                FwLog.info(FwLog.LogTag.A_SAVE_MSG_TRANSLATION_R, FwLog.param("session", Long.valueOf(jCurrentTimeMillis)).add(o.c, DataBuriedHelper.SUCCESS));
            }

            @Override // io.rong.imlib.IIpcAction
            public void onIpcError(IRongCoreEnum.CoreErrorCode errorCode) {
                RLog.e(RongCoreClientImpl.TAG, "saveMessageTranslation" + errorCode);
                FwLog.info(FwLog.LogTag.A_SAVE_MSG_TRANSLATION_R, FwLog.param("session", Long.valueOf(jCurrentTimeMillis)).add("error", errorCode));
            }
        });
    }

    @Override // io.rong.imlib.RongCoreClient
    public String getAIAddress() {
        try {
            if (this.provider.getService() == null) {
                return null;
            }
            return this.provider.getService().getAiAddress();
        } catch (RemoteException e) {
            RLog.e(TAG, e.getMessage());
            return null;
        }
    }

    void bindData() {
        if ((this.mOption.get() == null || TextUtils.isEmpty(getToken())) && canConnectStatus()) {
            this.mConnectionStatus = IRongCoreListener.ConnectionStatusListener.ConnectionStatus.UNCONNECTED;
            RLog.i(TAG, "onServiceConnected token is null；status:" + this.mConnectionStatus);
        }
        setGroupCallSignalListener(this.mGroupCallSignalListener);
        initDatabaseOperation();
        RLog.i(TAG, "initIPCEnviroment token:" + getToken() + " status:" + this.mConnectionStatus);
        runOnCurrentThreadForIpc(new IIpcAction() { // from class: io.rong.imlib.RongCoreClientImpl.103
            @Override // io.rong.imlib.IIpcAction
            public void onAction(IHandler iHandler) throws Exception {
                iHandler.initAppendixModule();
                iHandler.initIPCEnviroment((ConnectOption) RongCoreClientImpl.this.mOption.get(), RongCoreClientImpl.this.mConnectionStatus.getValue());
            }

            @Override // io.rong.imlib.IIpcAction
            public void onIpcError(IRongCoreEnum.CoreErrorCode errorCode) {
                RLog.e(RongCoreClientImpl.TAG, "onServiceConnected initAppendix error" + errorCode);
            }
        });
        setIPCLogListener();
        setIPCListenersAfterRebind();
        ModuleManager.init(this.mAppKey, this.mContext, this.provider.getService(), sReceiveMessageListener);
        registerModule(this.imLibExtensionModuleManager.getExtensionIPCModules());
        IMLibRTCClient.getInstance().OnServiceConnected(this.provider.getService());
        RLog.d(TAG, "onServiceConnected mConnectionStatus = " + this.mConnectionStatus);
        ConnectRunnable connectRunnable = this.mConnectRunnable;
        if (connectRunnable != null) {
            runOnUiThreadSafety(connectRunnable);
        } else if (this.mOption.get() != null) {
            m421lambda$connectServer$0$iorongimlibRongCoreClientImpl(this.mOption.get(), true, IRongCoreEnum.ConnectReason.IPC_DISCONNECT.value, null);
        }
        runOnCurrentThreadForIpc(new IIpcAction() { // from class: io.rong.imlib.RongCoreClientImpl.104
            @Override // io.rong.imlib.IIpcAction
            public void onAction(IHandler iHandler) throws Exception {
                iHandler.setRLogLevel(RongCoreClientImpl.this.rLogLevel);
                iHandler.setIMProxy(IMProxyManager.getInstance().getRCIMProxy());
                iHandler.setCheckDuplicateMessage(RongCoreClientImpl.this.mRongCoreConfig.isCheckDuplicateMessage());
            }

            @Override // io.rong.imlib.IIpcAction
            public void onIpcError(IRongCoreEnum.CoreErrorCode errorCode) {
                RLog.e(RongCoreClientImpl.TAG, "bindData " + errorCode);
            }
        });
    }

    boolean canConnectStatus() {
        return (this.mConnectionStatus.equals(IRongCoreListener.ConnectionStatusListener.ConnectionStatus.SIGN_OUT) || this.mConnectionStatus.equals(IRongCoreListener.ConnectionStatusListener.ConnectionStatus.UNCONNECTED) || this.mConnectionStatus.equals(IRongCoreListener.ConnectionStatusListener.ConnectionStatus.KICKED_OFFLINE_BY_OTHER_CLIENT) || this.mConnectionStatus.equals(IRongCoreListener.ConnectionStatusListener.ConnectionStatus.CONN_USER_BLOCKED) || this.mConnectionStatus.equals(IRongCoreListener.ConnectionStatusListener.ConnectionStatus.USER_ABANDON) || this.mConnectionStatus.equals(IRongCoreListener.ConnectionStatusListener.ConnectionStatus.TOKEN_INCORRECT) || this.mConnectionStatus.equals(IRongCoreListener.ConnectionStatusListener.ConnectionStatus.TIMEOUT)) ? false : true;
    }

    private void sendGroupCallSignalInfo(final String targetId, final String key, final String signalInfo, final GroupCallListener.GroupCallSignalCallBack callback) {
        runOnWorkThreadForIpc(new IIpcAction() { // from class: io.rong.imlib.RongCoreClientImpl.105
            @Override // io.rong.imlib.IIpcAction
            public void onAction(IHandler iHandler) throws Exception {
                iHandler.sendGroupCallSignalInfo(targetId, key, signalInfo, new IRongCoreCallback.DefaultGroupCallSignalCallback(new IpcCallbackProxy(callback)));
            }

            @Override // io.rong.imlib.IIpcAction
            public void onIpcError(IRongCoreEnum.CoreErrorCode errorCode) {
                RLog.e(RongCoreClientImpl.TAG, "sendGroupCallSignalInfo error " + errorCode);
                GroupCallListener.GroupCallSignalCallBack groupCallSignalCallBack = callback;
                if (groupCallSignalCallBack != null) {
                    groupCallSignalCallBack.onError(IRongCoreEnum.CoreErrorCode.IPC_DISCONNECT);
                }
            }
        });
    }

    private void setGroupCallSignalListener(final GroupCallListener.GroupCallSignalListener listener) {
        this.mGroupCallSignalListener = listener;
        runOnWorkThreadForIpc(new IIpcAction() { // from class: io.rong.imlib.RongCoreClientImpl.106
            @Override // io.rong.imlib.IIpcAction
            public void onAction(IHandler iHandler) throws Exception {
                iHandler.setGroupCallSignalListener(new IRongCoreCallback.DefaultGroupCallSignalListener(new IpcCallbackProxy(listener)));
            }

            @Override // io.rong.imlib.IIpcAction
            public void onIpcError(IRongCoreEnum.CoreErrorCode errorCode) {
                RLog.e(RongCoreClientImpl.TAG, "setGroupCallSignalListener() error " + errorCode);
            }
        });
    }

    public RongCoreConfig getRongCoreConfig() {
        return this.mRongCoreConfig;
    }

    @Override // io.rong.imlib.RongCoreClient
    public void setCheckDuplicateMessage(boolean enableCheck) {
        FwLog.write(4, 0, "A-check-duplicate-msg-S", "enable", Boolean.valueOf(enableCheck));
        this.mRongCoreConfig.setCheckDuplicateMessage(enableCheck);
        runOnWorkThreadForIpc(new IIpcAction() { // from class: io.rong.imlib.RongCoreClientImpl.107
            @Override // io.rong.imlib.IIpcAction
            public void onAction(IHandler iHandler) throws Exception {
                iHandler.setCheckDuplicateMessage(RongCoreClientImpl.this.mRongCoreConfig.isCheckDuplicateMessage());
            }

            @Override // io.rong.imlib.IIpcAction
            public void onIpcError(IRongCoreEnum.CoreErrorCode errorCode) {
                RLog.e(RongCoreClientImpl.TAG, "setCheckDuplicateMessage error" + errorCode);
            }
        });
    }

    @Override // io.rong.imlib.RongCoreClient
    public void sendReadReceiptMessageV4(Conversation.ConversationType conversationType, String targetId, String startMessageUID, String endMessageUID, IRongCoreCallback.OperationCallback callback) {
        ChannelClient.getInstance().sendReadReceiptMessageV4(conversationType, targetId, "", startMessageUID, endMessageUID, callback);
    }

    @Override // io.rong.imlib.RongCoreClient
    public void getMessageReadReceiptV4(String targetId, String messageUID, IRongCoreCallback.ResultCallbackEx<Integer, Integer, List<GroupMessageReader>> callback) {
        ChannelClient.getInstance().getMessageReadReceiptV4(targetId, "", messageUID, callback);
    }

    @Override // io.rong.imlib.RongCoreClient
    @TrackPoint(tag = FwLog.DataBuriedTag.A_SUBSCRIBE_EVENT)
    public void subscribeEvent(final SubscribeEventRequest request, final IRongCoreCallback.SubscribeEventCallback<List<String>> callback) {
        HashMap map = new HashMap();
        map.put("request", request);
        IRongCoreCallback.SubscribeEventCallback<List<String>> subscribeEventCallbackAdapter = DataBuriedHelper.adapter((IRongCoreCallback.SubscribeEventCallback) callback, FwLog.DataBuriedTag.A_SUBSCRIBE_EVENT, "io.rong.imlib.RongCoreClientImpl", "subscribeEvent", (Boolean) false, (Map<String, Object>) map, (Boolean) true);
        if (LibParamsVerify.checkInvalid(LibParamsVerify.checkInit(), (IRongCoreCallback.SubscribeEventCallback) subscribeEventCallbackAdapter) || LibParamsVerify.checkInvalid(LibParamsVerify.checkConnection(), (IRongCoreCallback.SubscribeEventCallback) subscribeEventCallbackAdapter)) {
            return;
        }
        LibManagerProvider.getInstance().getUserManager().subscribeEvent(request, subscribeEventCallbackAdapter);
    }

    @Override // io.rong.imlib.RongCoreClient
    @TrackPoint(tag = FwLog.DataBuriedTag.A_UNSUBSCRIBE_EVENT)
    public void unSubscribeEvent(final SubscribeEventRequest request, final IRongCoreCallback.SubscribeEventCallback<List<String>> callback) {
        HashMap map = new HashMap();
        map.put("request", request);
        IRongCoreCallback.SubscribeEventCallback<List<String>> subscribeEventCallbackAdapter = DataBuriedHelper.adapter((IRongCoreCallback.SubscribeEventCallback) callback, FwLog.DataBuriedTag.A_UNSUBSCRIBE_EVENT, "io.rong.imlib.RongCoreClientImpl", "unSubscribeEvent", (Boolean) false, (Map<String, Object>) map, (Boolean) true);
        if (LibParamsVerify.checkInvalid(LibParamsVerify.checkInit(), (IRongCoreCallback.SubscribeEventCallback) subscribeEventCallbackAdapter) || LibParamsVerify.checkInvalid(LibParamsVerify.checkConnection(), (IRongCoreCallback.SubscribeEventCallback) subscribeEventCallbackAdapter)) {
            return;
        }
        LibManagerProvider.getInstance().getUserManager().unSubscribeEvent(request, subscribeEventCallbackAdapter);
    }

    @Override // io.rong.imlib.RongCoreClient
    public void addSubscribeEventListener(OnSubscribeEventListener listener) {
        this.mOnSubscribeEventListener = listener;
    }

    @Override // io.rong.imlib.RongCoreClient
    @TrackPoint(tag = FwLog.DataBuriedTag.A_QUERY_SUBSCRIBE_EVENT)
    public void querySubscribeEvent(final SubscribeEventRequest request, final IRongCoreCallback.ResultCallback<List<SubscribeInfoEvent>> callback) {
        HashMap map = new HashMap();
        map.put("request", request);
        IRongCoreCallback.ResultCallback<List<SubscribeInfoEvent>> resultCallbackAdapter = DataBuriedHelper.adapter((IRongCoreCallback.ResultCallback) callback, FwLog.DataBuriedTag.A_QUERY_SUBSCRIBE_EVENT, "io.rong.imlib.RongCoreClientImpl", "querySubscribeEvent", (Boolean) false, (Map<String, Object>) map, (Boolean) false);
        if (LibParamsVerify.checkInvalid(LibParamsVerify.checkInit(), resultCallbackAdapter)) {
            return;
        }
        LibManagerProvider.getInstance().getUserManager().querySubscribeEvent(request, resultCallbackAdapter);
    }

    @Override // io.rong.imlib.RongCoreClient
    @TrackPoint(tag = FwLog.DataBuriedTag.A_QUERY_SUBSCRIBE_EVENT)
    public void querySubscribeEvent(final SubscribeEventRequest request, final int pageSize, final int startIndex, final IRongCoreCallback.ResultCallback<List<SubscribeInfoEvent>> callback) {
        HashMap map = new HashMap();
        map.put("request", request);
        map.put("pageSize", Integer.valueOf(pageSize));
        map.put("startIndex", Integer.valueOf(startIndex));
        IRongCoreCallback.ResultCallback<List<SubscribeInfoEvent>> resultCallbackAdapter = DataBuriedHelper.adapter((IRongCoreCallback.ResultCallback) callback, FwLog.DataBuriedTag.A_QUERY_SUBSCRIBE_EVENT, "io.rong.imlib.RongCoreClientImpl", "querySubscribeEvent", (Boolean) false, (Map<String, Object>) map, (Boolean) false);
        if (LibParamsVerify.checkInvalid(LibParamsVerify.checkInit(), resultCallbackAdapter)) {
            return;
        }
        LibManagerProvider.getInstance().getUserManager().querySubscribeEvent(request, pageSize, startIndex, resultCallbackAdapter);
    }

    @Override // io.rong.imlib.RongCoreClient
    @TrackPoint(tag = FwLog.DataBuriedTag.A_UPDATE_USER_PROFILE)
    @Deprecated
    public void updateMyUserProfile(final UserProfile profile, final IRongCoreCallback.UpdateUserProfileCallback callback) {
        HashMap map = new HashMap();
        map.put(Scopes.PROFILE, profile);
        IRongCoreCallback.UpdateUserProfileCallback updateUserProfileCallbackAdapter = DataBuriedHelper.adapter(callback, FwLog.DataBuriedTag.A_UPDATE_USER_PROFILE, "io.rong.imlib.RongCoreClientImpl", "updateMyUserProfile", (Boolean) true, (Map<String, Object>) map, (Boolean) true);
        if (LibParamsVerify.checkInvalid(LibParamsVerify.checkInit(), updateUserProfileCallbackAdapter) || LibParamsVerify.checkInvalid(LibParamsVerify.checkConnection(), updateUserProfileCallbackAdapter)) {
            return;
        }
        LibManagerProvider.getInstance().getUserManager().updateMyUserProfile(profile, new IRongCoreCallback.DefaultExamineCallback(updateUserProfileCallbackAdapter));
    }

    @Override // io.rong.imlib.RongCoreClient
    public void updateMyUserProfile(final UserProfile profile, final IRongCoreCallback.ExamineOperationCallback callback) {
        if (LibParamsVerify.checkInvalid(LibParamsVerify.checkInit(), callback) || LibParamsVerify.checkInvalid(LibParamsVerify.checkConnection(), callback)) {
            return;
        }
        LibManagerProvider.getInstance().getUserManager().updateMyUserProfile(profile, new IRongCoreCallback.DefaultExamineCallback(callback));
    }

    @Override // io.rong.imlib.RongCoreClient
    @TrackPoint(tag = FwLog.DataBuriedTag.A_GET_USER_PROFILES)
    public void getUserProfiles(final List<String> userIdList, final IRongCoreCallback.ResultCallback<List<UserProfile>> callback) {
        HashMap map = new HashMap();
        map.put("userIdList", userIdList);
        IRongCoreCallback.ResultCallback<List<UserProfile>> resultCallbackAdapter = DataBuriedHelper.adapter((IRongCoreCallback.ResultCallback) callback, FwLog.DataBuriedTag.A_GET_USER_PROFILES, "io.rong.imlib.RongCoreClientImpl", "getUserProfiles", (Boolean) false, (Map<String, Object>) map, (Boolean) false);
        if (LibParamsVerify.checkInvalid(LibParamsVerify.checkInit(), resultCallbackAdapter)) {
            return;
        }
        LibManagerProvider.getInstance().getUserManager().getUserProfiles(userIdList, resultCallbackAdapter);
    }

    @Override // io.rong.imlib.RongCoreClient
    @TrackPoint(tag = FwLog.DataBuriedTag.A_GET_MY_USER_PROFILE)
    public void getMyUserProfile(final IRongCoreCallback.ResultCallback<UserProfile> callback) {
        IRongCoreCallback.ResultCallback<UserProfile> resultCallbackAdapter = DataBuriedHelper.adapter((IRongCoreCallback.ResultCallback) callback, FwLog.DataBuriedTag.A_GET_MY_USER_PROFILE, "io.rong.imlib.RongCoreClientImpl", "getMyUserProfile", (Boolean) false, (Map<String, Object>) new HashMap(), (Boolean) false);
        if (LibParamsVerify.checkInvalid(LibParamsVerify.checkInit(), resultCallbackAdapter)) {
            return;
        }
        LibManagerProvider.getInstance().getUserManager().getMyUserProfile(resultCallbackAdapter);
    }

    @Override // io.rong.imlib.RongCoreClient
    @TrackPoint(tag = FwLog.DataBuriedTag.A_UPDATE_MY_USER_PROFILE_VISIBILITY)
    public void updateMyUserProfileVisibility(final UserProfileVisibility visibility, final IRongCoreCallback.ResultCallback<Boolean> callback) {
        HashMap map = new HashMap();
        map.put("visibility", visibility);
        IRongCoreCallback.ResultCallback<Boolean> resultCallbackAdapter = DataBuriedHelper.adapter((IRongCoreCallback.ResultCallback) callback, FwLog.DataBuriedTag.A_UPDATE_MY_USER_PROFILE_VISIBILITY, "io.rong.imlib.RongCoreClientImpl", "updateMyUserProfileVisibility", (Boolean) false, (Map<String, Object>) map, (Boolean) true);
        if (LibParamsVerify.checkInvalid(LibParamsVerify.checkInit(), resultCallbackAdapter) || LibParamsVerify.checkInvalid(LibParamsVerify.checkConnection(), resultCallbackAdapter)) {
            return;
        }
        LibManagerProvider.getInstance().getUserManager().updateMyUserProfileVisibility(visibility, resultCallbackAdapter);
    }

    @Override // io.rong.imlib.RongCoreClient
    @TrackPoint(tag = FwLog.DataBuriedTag.A_GET_MY_USER_PROFILE_VISIBILITY)
    public void getMyUserProfileVisibility(final IRongCoreCallback.ResultCallback<UserProfileVisibility> callback) {
        IRongCoreCallback.ResultCallback<UserProfileVisibility> resultCallbackAdapter = DataBuriedHelper.adapter((IRongCoreCallback.ResultCallback) callback, FwLog.DataBuriedTag.A_GET_MY_USER_PROFILE_VISIBILITY, "io.rong.imlib.RongCoreClientImpl", "getMyUserProfileVisibility", (Boolean) false, (Map<String, Object>) new HashMap(), (Boolean) false);
        if (LibParamsVerify.checkInvalid(LibParamsVerify.checkConnection(), resultCallbackAdapter)) {
            return;
        }
        LibManagerProvider.getInstance().getUserManager().getMyUserProfileVisibility(resultCallbackAdapter);
    }

    @Override // io.rong.imlib.RongCoreClient
    @TrackPoint(tag = FwLog.DataBuriedTag.A_SEARCH_USER_PROFILE_BY_UNIQUE_ID)
    public void searchUserProfileByUniqueId(final String uniqueId, final IRongCoreCallback.ResultCallback<UserProfile> callback) {
        HashMap map = new HashMap();
        map.put("uniqueId", uniqueId);
        IRongCoreCallback.ResultCallback<UserProfile> resultCallbackAdapter = DataBuriedHelper.adapter((IRongCoreCallback.ResultCallback) callback, FwLog.DataBuriedTag.A_SEARCH_USER_PROFILE_BY_UNIQUE_ID, "io.rong.imlib.RongCoreClientImpl", "searchUserProfileByUniqueId", (Boolean) false, (Map<String, Object>) map, (Boolean) false);
        if (LibParamsVerify.checkInvalid(LibParamsVerify.checkInit(), resultCallbackAdapter) || LibParamsVerify.checkInvalid(LibParamsVerify.checkConnection(), resultCallbackAdapter)) {
            return;
        }
        LibManagerProvider.getInstance().getUserManager().searchUserProfileByUniqueId(uniqueId, resultCallbackAdapter);
    }

    @Override // io.rong.imlib.RongCoreClient
    @TrackPoint(tag = FwLog.DataBuriedTag.A_CREATE_GROUP)
    @Deprecated
    public void createGroup(final GroupInfo groupInfo, final List<String> inviteeUserIds, final IRongCoreCallback.CreateGroupCallback callback) {
        HashMap map = new HashMap();
        map.put("groupInfo", groupInfo);
        map.put("inviteeUserIds", inviteeUserIds);
        IRongCoreCallback.CreateGroupCallback createGroupCallbackAdapter = DataBuriedHelper.adapter(callback, FwLog.DataBuriedTag.A_CREATE_GROUP, "io.rong.imlib.RongCoreClientImpl", "createGroup", (Boolean) true, (Map<String, Object>) map, (Boolean) true);
        if (LibParamsVerify.checkInvalid(LibParamsVerify.checkInit(), createGroupCallbackAdapter) || LibParamsVerify.checkInvalid(LibParamsVerify.checkConnection(), createGroupCallbackAdapter)) {
            return;
        }
        LibManagerProvider.getInstance().getGroupManager().createGroup(groupInfo, inviteeUserIds, new IRongCoreCallback.DefaultExamineCallback(createGroupCallbackAdapter));
    }

    @Override // io.rong.imlib.RongCoreClient
    @TrackPoint(tag = FwLog.DataBuriedTag.A_CREATE_GROUP)
    public void createGroup(final GroupInfo groupInfo, final List<String> inviteeUserIds, final IRongCoreCallback.ExamineCreateGroupCallback callback) {
        HashMap map = new HashMap();
        map.put("groupInfo", groupInfo);
        map.put("inviteeUserIds", inviteeUserIds);
        IRongCoreCallback.ExamineCreateGroupCallback examineCreateGroupCallbackAdapter = DataBuriedHelper.adapter(callback, FwLog.DataBuriedTag.A_CREATE_GROUP, "io.rong.imlib.RongCoreClientImpl", "createGroup", (Boolean) false, (Map<String, Object>) map, (Boolean) true);
        if (LibParamsVerify.checkInvalid(LibParamsVerify.checkInit(), examineCreateGroupCallbackAdapter) || LibParamsVerify.checkInvalid(LibParamsVerify.checkConnection(), examineCreateGroupCallbackAdapter)) {
            return;
        }
        LibManagerProvider.getInstance().getGroupManager().createGroup(groupInfo, inviteeUserIds, new IRongCoreCallback.DefaultExamineCallback(examineCreateGroupCallbackAdapter));
    }

    @Override // io.rong.imlib.RongCoreClient
    @TrackPoint(tag = FwLog.DataBuriedTag.A_UPDATE_GROUP_INFO)
    @Deprecated
    public void updateGroupInfo(final GroupInfo groupInfo, final IRongCoreCallback.OperationCallbackEx<String> callback) {
        HashMap map = new HashMap();
        map.put("groupInfo", groupInfo);
        IRongCoreCallback.OperationCallbackEx operationCallbackExAdapter = DataBuriedHelper.adapter((IRongCoreCallback.OperationCallbackEx) callback, FwLog.DataBuriedTag.A_UPDATE_GROUP_INFO, "io.rong.imlib.RongCoreClientImpl", "updateGroupInfo", (Boolean) true, (Map<String, Object>) map, (Boolean) true);
        if (LibParamsVerify.checkInvalid(LibParamsVerify.checkInit(), operationCallbackExAdapter) || LibParamsVerify.checkInvalid(LibParamsVerify.checkConnection(), operationCallbackExAdapter)) {
            return;
        }
        LibManagerProvider.getInstance().getGroupManager().updateGroupInfo(groupInfo, new IRongCoreCallback.DefaultExamineCallback((IRongCoreCallback.OperationCallbackEx<String>) operationCallbackExAdapter));
    }

    @Override // io.rong.imlib.RongCoreClient
    public void updateGroupInfo(final GroupInfo groupInfo, final IRongCoreCallback.ExamineOperationCallback callback) {
        if (LibParamsVerify.checkInvalid(LibParamsVerify.checkInit(), callback) || LibParamsVerify.checkInvalid(LibParamsVerify.checkConnection(), callback)) {
            return;
        }
        LibManagerProvider.getInstance().getGroupManager().updateGroupInfo(groupInfo, new IRongCoreCallback.DefaultExamineCallback(callback));
    }

    @Override // io.rong.imlib.RongCoreClient
    @TrackPoint(tag = FwLog.DataBuriedTag.A_GET_GROUPS_INFO)
    public void getGroupsInfo(final List<String> groupIds, final IRongCoreCallback.ResultCallback<List<GroupInfo>> callback) {
        HashMap map = new HashMap();
        map.put("groupIds", groupIds);
        IRongCoreCallback.ResultCallback<List<GroupInfo>> resultCallbackAdapter = DataBuriedHelper.adapter((IRongCoreCallback.ResultCallback) callback, FwLog.DataBuriedTag.A_GET_GROUPS_INFO, "io.rong.imlib.RongCoreClientImpl", "getGroupsInfo", (Boolean) false, (Map<String, Object>) map, (Boolean) false);
        if (LibParamsVerify.checkInvalid(LibParamsVerify.checkInit(), resultCallbackAdapter) || LibParamsVerify.checkInvalid(LibParamsVerify.checkConnection(), resultCallbackAdapter)) {
            return;
        }
        LibManagerProvider.getInstance().getGroupManager().getGroupsInfo(groupIds, resultCallbackAdapter);
    }

    @Override // io.rong.imlib.RongCoreClient
    @TrackPoint(tag = FwLog.DataBuriedTag.A_KICK_GROUP_MEMBERS)
    public void kickGroupMembers(final String groupId, final List<String> userIds, final QuitGroupConfig config, final IRongCoreCallback.OperationCallback callback) {
        HashMap map = new HashMap();
        map.put("groupId", groupId);
        map.put("userIds", userIds);
        map.put("config", config);
        IRongCoreCallback.OperationCallback operationCallbackAdapter = DataBuriedHelper.adapter(callback, FwLog.DataBuriedTag.A_KICK_GROUP_MEMBERS, "io.rong.imlib.RongCoreClientImpl", "kickGroupMembers", (Boolean) false, (Map<String, Object>) map, (Boolean) true);
        if (LibParamsVerify.checkInvalid(LibParamsVerify.checkInit(), operationCallbackAdapter) || LibParamsVerify.checkInvalid(LibParamsVerify.checkConnection(), operationCallbackAdapter)) {
            return;
        }
        LibManagerProvider.getInstance().getGroupManager().kickGroupMembers(groupId, userIds, config, operationCallbackAdapter);
    }

    @Override // io.rong.imlib.RongCoreClient
    @TrackPoint(tag = FwLog.DataBuriedTag.A_QUIT_GROUP)
    public void quitGroup(final String groupId, final QuitGroupConfig config, final IRongCoreCallback.OperationCallback callback) {
        HashMap map = new HashMap();
        map.put("groupId", groupId);
        map.put("config", config);
        IRongCoreCallback.OperationCallback operationCallbackAdapter = DataBuriedHelper.adapter(callback, FwLog.DataBuriedTag.A_QUIT_GROUP, "io.rong.imlib.RongCoreClientImpl", "quitGroup", (Boolean) false, (Map<String, Object>) map, (Boolean) true);
        if (LibParamsVerify.checkInvalid(LibParamsVerify.checkInit(), operationCallbackAdapter) || LibParamsVerify.checkInvalid(LibParamsVerify.checkConnection(), operationCallbackAdapter)) {
            return;
        }
        LibManagerProvider.getInstance().getGroupManager().quitGroup(groupId, config, operationCallbackAdapter);
    }

    @Override // io.rong.imlib.RongCoreClient
    @TrackPoint(tag = FwLog.DataBuriedTag.A_DISMISS_GROUP)
    public void dismissGroup(final String groupId, final IRongCoreCallback.OperationCallback callback) {
        HashMap map = new HashMap();
        map.put("groupId", groupId);
        IRongCoreCallback.OperationCallback operationCallbackAdapter = DataBuriedHelper.adapter(callback, FwLog.DataBuriedTag.A_DISMISS_GROUP, "io.rong.imlib.RongCoreClientImpl", "dismissGroup", (Boolean) false, (Map<String, Object>) map, (Boolean) true);
        if (LibParamsVerify.checkInvalid(LibParamsVerify.checkInit(), operationCallbackAdapter) || LibParamsVerify.checkInvalid(LibParamsVerify.checkConnection(), operationCallbackAdapter)) {
            return;
        }
        LibManagerProvider.getInstance().getGroupManager().dismissGroup(groupId, operationCallbackAdapter);
    }

    @Override // io.rong.imlib.RongCoreClient
    @TrackPoint(tag = FwLog.DataBuriedTag.A_TRANSFER_GROUP_OWNER)
    public void transferGroupOwner(final String groupId, final String newOwnerId, final boolean quitGroup, final QuitGroupConfig config, final IRongCoreCallback.OperationCallback callback) {
        HashMap map = new HashMap();
        map.put("groupId", groupId);
        map.put("newOwnerId", newOwnerId);
        map.put("quitGroup", Boolean.valueOf(quitGroup));
        map.put("config", config);
        IRongCoreCallback.OperationCallback operationCallbackAdapter = DataBuriedHelper.adapter(callback, FwLog.DataBuriedTag.A_TRANSFER_GROUP_OWNER, "io.rong.imlib.RongCoreClientImpl", "transferGroupOwner", (Boolean) false, (Map<String, Object>) map, (Boolean) true);
        if (LibParamsVerify.checkInvalid(LibParamsVerify.checkInit(), operationCallbackAdapter) || LibParamsVerify.checkInvalid(LibParamsVerify.checkConnection(), operationCallbackAdapter)) {
            return;
        }
        LibManagerProvider.getInstance().getGroupManager().transferGroupOwner(groupId, newOwnerId, quitGroup, config, operationCallbackAdapter);
    }

    @Override // io.rong.imlib.RongCoreClient
    @TrackPoint(tag = FwLog.DataBuriedTag.A_ADD_GROUP_MANAGERS)
    public void addGroupManagers(final String groupId, final List<String> userIds, final IRongCoreCallback.OperationCallback callback) {
        HashMap map = new HashMap();
        map.put("groupId", groupId);
        map.put("userIds", userIds);
        IRongCoreCallback.OperationCallback operationCallbackAdapter = DataBuriedHelper.adapter(callback, FwLog.DataBuriedTag.A_ADD_GROUP_MANAGERS, "io.rong.imlib.RongCoreClientImpl", "addGroupManagers", (Boolean) false, (Map<String, Object>) map, (Boolean) true);
        if (LibParamsVerify.checkInvalid(LibParamsVerify.checkInit(), operationCallbackAdapter) || LibParamsVerify.checkInvalid(LibParamsVerify.checkConnection(), operationCallbackAdapter)) {
            return;
        }
        LibManagerProvider.getInstance().getGroupManager().addGroupManagers(groupId, userIds, operationCallbackAdapter);
    }

    @Override // io.rong.imlib.RongCoreClient
    @TrackPoint(tag = FwLog.DataBuriedTag.A_REMOVE_GROUP_MANAGERS)
    public void removeGroupManagers(final String groupId, final List<String> userIds, final IRongCoreCallback.OperationCallback callback) {
        HashMap map = new HashMap();
        map.put("groupId", groupId);
        map.put("userIds", userIds);
        IRongCoreCallback.OperationCallback operationCallbackAdapter = DataBuriedHelper.adapter(callback, FwLog.DataBuriedTag.A_REMOVE_GROUP_MANAGERS, "io.rong.imlib.RongCoreClientImpl", "removeGroupManagers", (Boolean) false, (Map<String, Object>) map, (Boolean) true);
        if (LibParamsVerify.checkInvalid(LibParamsVerify.checkInit(), operationCallbackAdapter) || LibParamsVerify.checkInvalid(LibParamsVerify.checkConnection(), operationCallbackAdapter)) {
            return;
        }
        LibManagerProvider.getInstance().getGroupManager().removeGroupManagers(groupId, userIds, operationCallbackAdapter);
    }

    @Override // io.rong.imlib.RongCoreClient
    @TrackPoint(tag = FwLog.DataBuriedTag.A_GET_GROUP_MEMBERS_BY_ROLE)
    public void getGroupMembersByRole(final String groupId, final GroupMemberRole role, final PagingQueryOption option, final IRongCoreCallback.PageResultCallback<GroupMemberInfo> callback) {
        HashMap map = new HashMap();
        map.put("groupId", groupId);
        map.put("role", role);
        map.put("option", option);
        IRongCoreCallback.PageResultCallback<GroupMemberInfo> pageResultCallbackAdapter = DataBuriedHelper.adapter((IRongCoreCallback.PageResultCallback) callback, FwLog.DataBuriedTag.A_GET_GROUP_MEMBERS_BY_ROLE, "io.rong.imlib.RongCoreClientImpl", "getGroupMembersByRole", (Boolean) false, (Map<String, Object>) map, (Boolean) false);
        if (LibParamsVerify.checkInvalid(LibParamsVerify.checkInit(), pageResultCallbackAdapter) || LibParamsVerify.checkInvalid(LibParamsVerify.checkConnection(), pageResultCallbackAdapter)) {
            return;
        }
        LibManagerProvider.getInstance().getGroupManager().getGroupMembersByRole(groupId, role, option, pageResultCallbackAdapter);
    }

    @Override // io.rong.imlib.RongCoreClient
    @TrackPoint(tag = FwLog.DataBuriedTag.A_GET_GROUP_MEMBERS)
    public void getGroupMembers(final String groupId, final List<String> userIds, final IRongCoreCallback.ResultCallback<List<GroupMemberInfo>> callback) {
        HashMap map = new HashMap();
        map.put("groupId", groupId);
        map.put("userIds", userIds);
        IRongCoreCallback.ResultCallback<List<GroupMemberInfo>> resultCallbackAdapter = DataBuriedHelper.adapter((IRongCoreCallback.ResultCallback) callback, FwLog.DataBuriedTag.A_GET_GROUP_MEMBERS, "io.rong.imlib.RongCoreClientImpl", "getGroupMembers", (Boolean) false, (Map<String, Object>) map, (Boolean) false);
        if (LibParamsVerify.checkInvalid(LibParamsVerify.checkInit(), resultCallbackAdapter) || LibParamsVerify.checkInvalid(LibParamsVerify.checkConnection(), resultCallbackAdapter)) {
            return;
        }
        LibManagerProvider.getInstance().getGroupManager().getGroupMembers(groupId, userIds, resultCallbackAdapter);
    }

    @Override // io.rong.imlib.RongCoreClient
    @TrackPoint(tag = FwLog.DataBuriedTag.A_SET_GROUP_MEMBER_INFO)
    @Deprecated
    public void setGroupMemberInfo(final String groupId, final String userId, final String nickname, final String extra, final IRongCoreCallback.OperationCallback callback) {
        HashMap map = new HashMap();
        map.put("groupId", groupId);
        map.put("userId", userId);
        map.put("nickname", nickname);
        map.put("extra", extra);
        IRongCoreCallback.OperationCallback operationCallbackAdapter = DataBuriedHelper.adapter(callback, FwLog.DataBuriedTag.A_SET_GROUP_MEMBER_INFO, "io.rong.imlib.RongCoreClientImpl", "setGroupMemberInfo", (Boolean) true, (Map<String, Object>) map, (Boolean) true);
        if (LibParamsVerify.checkInvalid(LibParamsVerify.checkInit(), operationCallbackAdapter) || LibParamsVerify.checkInvalid(LibParamsVerify.checkConnection(), operationCallbackAdapter)) {
            return;
        }
        LibManagerProvider.getInstance().getGroupManager().setGroupMemberInfo(groupId, userId, nickname, extra, new IRongCoreCallback.DefaultExamineCallback(operationCallbackAdapter));
    }

    @Override // io.rong.imlib.RongCoreClient
    public void setGroupMemberInfo(final String groupId, final String userId, final String nickname, final String extra, final IRongCoreCallback.ExamineOperationCallback callback) {
        if (LibParamsVerify.checkInvalid(LibParamsVerify.checkInit(), callback) || LibParamsVerify.checkInvalid(LibParamsVerify.checkConnection(), callback)) {
            return;
        }
        LibManagerProvider.getInstance().getGroupManager().setGroupMemberInfo(groupId, userId, nickname, extra, new IRongCoreCallback.DefaultExamineCallback(callback));
    }

    @Override // io.rong.imlib.RongCoreClient
    @TrackPoint(tag = FwLog.DataBuriedTag.A_SEARCH_GROUP_MEMBERS)
    public void searchGroupMembers(final String groupId, final String name, final PagingQueryOption option, final IRongCoreCallback.PageResultCallback<GroupMemberInfo> callback) {
        HashMap map = new HashMap();
        map.put("groupId", groupId);
        map.put("name", name);
        map.put("option", option);
        IRongCoreCallback.PageResultCallback<GroupMemberInfo> pageResultCallbackAdapter = DataBuriedHelper.adapter((IRongCoreCallback.PageResultCallback) callback, FwLog.DataBuriedTag.A_SEARCH_GROUP_MEMBERS, "io.rong.imlib.RongCoreClientImpl", "searchGroupMembers", (Boolean) false, (Map<String, Object>) map, (Boolean) false);
        if (LibParamsVerify.checkInvalid(LibParamsVerify.checkInit(), pageResultCallbackAdapter) || LibParamsVerify.checkInvalid(LibParamsVerify.checkConnection(), pageResultCallbackAdapter)) {
            return;
        }
        LibManagerProvider.getInstance().getGroupManager().searchGroupMembers(groupId, name, option, pageResultCallbackAdapter);
    }

    @Override // io.rong.imlib.RongCoreClient
    @TrackPoint(tag = FwLog.DataBuriedTag.A_JOIN_GROUP)
    public void joinGroup(final String groupId, final IRongCoreCallback.ResultCallback<IRongCoreEnum.CoreErrorCode> callback) {
        HashMap map = new HashMap();
        map.put("groupId", groupId);
        IRongCoreCallback.ResultCallback<IRongCoreEnum.CoreErrorCode> resultCallbackAdapter = DataBuriedHelper.adapter((IRongCoreCallback.ResultCallback) callback, FwLog.DataBuriedTag.A_JOIN_GROUP, "io.rong.imlib.RongCoreClientImpl", "joinGroup", (Boolean) false, (Map<String, Object>) map, (Boolean) true);
        if (LibParamsVerify.checkInvalid(LibParamsVerify.checkInit(), resultCallbackAdapter) || LibParamsVerify.checkInvalid(LibParamsVerify.checkConnection(), resultCallbackAdapter)) {
            return;
        }
        LibManagerProvider.getInstance().getGroupManager().joinGroup(groupId, resultCallbackAdapter);
    }

    @Override // io.rong.imlib.RongCoreClient
    @TrackPoint(tag = FwLog.DataBuriedTag.A_INVITE_USERS_TO_GROUP)
    public void inviteUsersToGroup(final String groupId, final List<String> userIds, final IRongCoreCallback.ResultCallback<IRongCoreEnum.CoreErrorCode> callback) {
        HashMap map = new HashMap();
        map.put("groupId", groupId);
        map.put("userIds", userIds);
        IRongCoreCallback.ResultCallback<IRongCoreEnum.CoreErrorCode> resultCallbackAdapter = DataBuriedHelper.adapter((IRongCoreCallback.ResultCallback) callback, FwLog.DataBuriedTag.A_INVITE_USERS_TO_GROUP, "io.rong.imlib.RongCoreClientImpl", "inviteUsersToGroup", (Boolean) false, (Map<String, Object>) map, (Boolean) true);
        if (LibParamsVerify.checkInvalid(LibParamsVerify.checkInit(), resultCallbackAdapter) || LibParamsVerify.checkInvalid(LibParamsVerify.checkConnection(), resultCallbackAdapter)) {
            return;
        }
        LibManagerProvider.getInstance().getGroupManager().inviteUsersToGroup(groupId, userIds, resultCallbackAdapter);
    }

    @Override // io.rong.imlib.RongCoreClient
    @TrackPoint(tag = FwLog.DataBuriedTag.A_ACCEPT_GROUP_INVITE)
    public void acceptGroupInvite(final String groupId, final String inviterId, final IRongCoreCallback.OperationCallback callback) {
        HashMap map = new HashMap();
        map.put("groupId", groupId);
        map.put("inviterId", inviterId);
        IRongCoreCallback.OperationCallback operationCallbackAdapter = DataBuriedHelper.adapter(callback, FwLog.DataBuriedTag.A_ACCEPT_GROUP_INVITE, "io.rong.imlib.RongCoreClientImpl", "acceptGroupInvite", (Boolean) false, (Map<String, Object>) map, (Boolean) true);
        if (LibParamsVerify.checkInvalid(LibParamsVerify.checkInit(), operationCallbackAdapter) || LibParamsVerify.checkInvalid(LibParamsVerify.checkConnection(), operationCallbackAdapter)) {
            return;
        }
        LibManagerProvider.getInstance().getGroupManager().acceptGroupInvite(groupId, inviterId, operationCallbackAdapter);
    }

    @Override // io.rong.imlib.RongCoreClient
    @TrackPoint(tag = FwLog.DataBuriedTag.A_REFUSE_GROUP_INVITE)
    public void refuseGroupInvite(final String groupId, final String inviterId, final String reason, final IRongCoreCallback.OperationCallback callback) {
        HashMap map = new HashMap();
        map.put("groupId", groupId);
        map.put("inviterId", inviterId);
        map.put(Constant.IN_KEY_REASON, reason);
        IRongCoreCallback.OperationCallback operationCallbackAdapter = DataBuriedHelper.adapter(callback, FwLog.DataBuriedTag.A_REFUSE_GROUP_INVITE, "io.rong.imlib.RongCoreClientImpl", "refuseGroupInvite", (Boolean) false, (Map<String, Object>) map, (Boolean) true);
        if (LibParamsVerify.checkInvalid(LibParamsVerify.checkInit(), operationCallbackAdapter) || LibParamsVerify.checkInvalid(LibParamsVerify.checkConnection(), operationCallbackAdapter)) {
            return;
        }
        LibManagerProvider.getInstance().getGroupManager().refuseGroupInvite(groupId, inviterId, reason, operationCallbackAdapter);
    }

    @Override // io.rong.imlib.RongCoreClient
    @TrackPoint(tag = FwLog.DataBuriedTag.A_ACCEPT_GROUP_APPLICATION)
    public void acceptGroupApplication(final String groupId, final String inviterId, final String applicantId, final IRongCoreCallback.ResultCallback<IRongCoreEnum.CoreErrorCode> callback) {
        HashMap map = new HashMap();
        map.put("groupId", groupId);
        map.put("inviterId", inviterId);
        map.put("applicantId", applicantId);
        IRongCoreCallback.ResultCallback<IRongCoreEnum.CoreErrorCode> resultCallbackAdapter = DataBuriedHelper.adapter((IRongCoreCallback.ResultCallback) callback, FwLog.DataBuriedTag.A_ACCEPT_GROUP_APPLICATION, "io.rong.imlib.RongCoreClientImpl", "acceptGroupApplication", (Boolean) false, (Map<String, Object>) map, (Boolean) true);
        if (LibParamsVerify.checkInvalid(LibParamsVerify.checkInit(), resultCallbackAdapter) || LibParamsVerify.checkInvalid(LibParamsVerify.checkConnection(), resultCallbackAdapter)) {
            return;
        }
        LibManagerProvider.getInstance().getGroupManager().acceptGroupApplication(groupId, inviterId, applicantId, resultCallbackAdapter);
    }

    @Override // io.rong.imlib.RongCoreClient
    @TrackPoint(tag = FwLog.DataBuriedTag.A_REFUSE_GROUP_APPLICATION)
    public void refuseGroupApplication(final String groupId, final String inviterId, final String applicantId, final String reason, final IRongCoreCallback.OperationCallback callback) {
        HashMap map = new HashMap();
        map.put("groupId", groupId);
        map.put("inviterId", inviterId);
        map.put("applicantId", applicantId);
        map.put(Constant.IN_KEY_REASON, reason);
        IRongCoreCallback.OperationCallback operationCallbackAdapter = DataBuriedHelper.adapter(callback, FwLog.DataBuriedTag.A_REFUSE_GROUP_APPLICATION, "io.rong.imlib.RongCoreClientImpl", "refuseGroupApplication", (Boolean) false, (Map<String, Object>) map, (Boolean) true);
        if (LibParamsVerify.checkInvalid(LibParamsVerify.checkInit(), operationCallbackAdapter) || LibParamsVerify.checkInvalid(LibParamsVerify.checkConnection(), operationCallbackAdapter)) {
            return;
        }
        LibManagerProvider.getInstance().getGroupManager().refuseGroupApplication(groupId, inviterId, applicantId, reason, operationCallbackAdapter);
    }

    @Override // io.rong.imlib.RongCoreClient
    @TrackPoint(tag = FwLog.DataBuriedTag.A_GET_GROUP_APPLICATIONS)
    public void getGroupApplications(final PagingQueryOption option, final GroupApplicationDirection[] directions, final GroupApplicationStatus[] status, final IRongCoreCallback.PageResultCallback<GroupApplicationInfo> callback) {
        HashMap map = new HashMap();
        map.put("option", option);
        map.put("directions", directions);
        map.put("status", status);
        IRongCoreCallback.PageResultCallback<GroupApplicationInfo> pageResultCallbackAdapter = DataBuriedHelper.adapter((IRongCoreCallback.PageResultCallback) callback, FwLog.DataBuriedTag.A_GET_GROUP_APPLICATIONS, "io.rong.imlib.RongCoreClientImpl", "getGroupApplications", (Boolean) false, (Map<String, Object>) map, (Boolean) false);
        if (LibParamsVerify.checkInvalid(LibParamsVerify.checkInit(), pageResultCallbackAdapter) || LibParamsVerify.checkInvalid(LibParamsVerify.checkConnection(), pageResultCallbackAdapter)) {
            return;
        }
        LibManagerProvider.getInstance().getGroupManager().getGroupApplications(option, directions, status, pageResultCallbackAdapter);
    }

    @Override // io.rong.imlib.RongCoreClient
    @TrackPoint(tag = FwLog.DataBuriedTag.A_GET_JOINED_GROUPS_BY_ROLE)
    public void getJoinedGroupsByRole(final GroupMemberRole role, final PagingQueryOption option, final IRongCoreCallback.PageResultCallback<GroupInfo> callback) {
        HashMap map = new HashMap();
        map.put("role", role);
        map.put("option", option);
        IRongCoreCallback.PageResultCallback<GroupInfo> pageResultCallbackAdapter = DataBuriedHelper.adapter((IRongCoreCallback.PageResultCallback) callback, FwLog.DataBuriedTag.A_GET_JOINED_GROUPS_BY_ROLE, "io.rong.imlib.RongCoreClientImpl", "getJoinedGroupsByRole", (Boolean) false, (Map<String, Object>) map, (Boolean) false);
        if (LibParamsVerify.checkInvalid(LibParamsVerify.checkInit(), pageResultCallbackAdapter) || LibParamsVerify.checkInvalid(LibParamsVerify.checkConnection(), pageResultCallbackAdapter)) {
            return;
        }
        LibManagerProvider.getInstance().getGroupManager().getJoinedGroupsByRole(role, option, pageResultCallbackAdapter);
    }

    @Override // io.rong.imlib.RongCoreClient
    @TrackPoint(tag = FwLog.DataBuriedTag.A_SEARCH_JOINED_GROUPS)
    public void searchJoinedGroups(final String groupName, final PagingQueryOption option, final IRongCoreCallback.PageResultCallback<GroupInfo> callback) {
        HashMap map = new HashMap();
        map.put("groupName", groupName);
        map.put("option", option);
        IRongCoreCallback.PageResultCallback<GroupInfo> pageResultCallbackAdapter = DataBuriedHelper.adapter((IRongCoreCallback.PageResultCallback) callback, FwLog.DataBuriedTag.A_SEARCH_JOINED_GROUPS, "io.rong.imlib.RongCoreClientImpl", "searchJoinedGroups", (Boolean) false, (Map<String, Object>) map, (Boolean) false);
        if (LibParamsVerify.checkInvalid(LibParamsVerify.checkInit(), pageResultCallbackAdapter) || LibParamsVerify.checkInvalid(LibParamsVerify.checkConnection(), pageResultCallbackAdapter)) {
            return;
        }
        LibManagerProvider.getInstance().getGroupManager().searchJoinedGroups(groupName, option, pageResultCallbackAdapter);
    }

    @Override // io.rong.imlib.RongCoreClient
    @TrackPoint(tag = FwLog.DataBuriedTag.A_GET_JOINED_GROUPS)
    public void getJoinedGroups(final List<String> groupIds, final IRongCoreCallback.ResultCallback<List<GroupInfo>> callback) {
        HashMap map = new HashMap();
        map.put("groupIds", groupIds);
        IRongCoreCallback.ResultCallback<List<GroupInfo>> resultCallbackAdapter = DataBuriedHelper.adapter((IRongCoreCallback.ResultCallback) callback, FwLog.DataBuriedTag.A_GET_JOINED_GROUPS, "io.rong.imlib.RongCoreClientImpl", "getJoinedGroups", (Boolean) false, (Map<String, Object>) map, (Boolean) false);
        if (LibParamsVerify.checkInvalid(LibParamsVerify.checkInit(), resultCallbackAdapter) || LibParamsVerify.checkInvalid(LibParamsVerify.checkConnection(), resultCallbackAdapter)) {
            return;
        }
        LibManagerProvider.getInstance().getGroupManager().getJoinedGroups(groupIds, resultCallbackAdapter);
    }

    @Override // io.rong.imlib.RongCoreClient
    @TrackPoint(tag = FwLog.DataBuriedTag.A_SET_GROUP_REMARK)
    public void setGroupRemark(final String groupId, final String remark, final IRongCoreCallback.OperationCallback callback) {
        HashMap map = new HashMap();
        map.put("groupId", groupId);
        map.put("remark", remark);
        IRongCoreCallback.OperationCallback operationCallbackAdapter = DataBuriedHelper.adapter(callback, FwLog.DataBuriedTag.A_SET_GROUP_REMARK, "io.rong.imlib.RongCoreClientImpl", "setGroupRemark", (Boolean) false, (Map<String, Object>) map, (Boolean) true);
        if (LibParamsVerify.checkInvalid(LibParamsVerify.checkInit(), operationCallbackAdapter) || LibParamsVerify.checkInvalid(LibParamsVerify.checkConnection(), operationCallbackAdapter)) {
            return;
        }
        LibManagerProvider.getInstance().getGroupManager().setGroupRemark(groupId, remark, operationCallbackAdapter);
    }

    @Override // io.rong.imlib.RongCoreClient
    @TrackPoint(tag = FwLog.DataBuriedTag.A_ADD_GROUP_FOLLOWS)
    public void addGroupFollows(final String groupId, final List<String> userIds, final IRongCoreCallback.OperationCallback callback) {
        HashMap map = new HashMap();
        map.put("groupId", groupId);
        map.put("userIds", userIds);
        IRongCoreCallback.OperationCallback operationCallbackAdapter = DataBuriedHelper.adapter(callback, FwLog.DataBuriedTag.A_ADD_GROUP_FOLLOWS, "io.rong.imlib.RongCoreClientImpl", "addGroupFollows", (Boolean) false, (Map<String, Object>) map, (Boolean) true);
        if (LibParamsVerify.checkInvalid(LibParamsVerify.checkInit(), operationCallbackAdapter) || LibParamsVerify.checkInvalid(LibParamsVerify.checkConnection(), operationCallbackAdapter)) {
            return;
        }
        LibManagerProvider.getInstance().getGroupManager().addGroupFollows(groupId, userIds, operationCallbackAdapter);
    }

    @Override // io.rong.imlib.RongCoreClient
    @TrackPoint(tag = FwLog.DataBuriedTag.A_REMOVE_GROUP_FOLLOWS)
    public void removeGroupFollows(final String groupId, final List<String> userIds, final IRongCoreCallback.OperationCallback callback) {
        HashMap map = new HashMap();
        map.put("groupId", groupId);
        map.put("userIds", userIds);
        IRongCoreCallback.OperationCallback operationCallbackAdapter = DataBuriedHelper.adapter(callback, FwLog.DataBuriedTag.A_REMOVE_GROUP_FOLLOWS, "io.rong.imlib.RongCoreClientImpl", "removeGroupFollows", (Boolean) false, (Map<String, Object>) map, (Boolean) true);
        if (LibParamsVerify.checkInvalid(LibParamsVerify.checkInit(), operationCallbackAdapter) || LibParamsVerify.checkInvalid(LibParamsVerify.checkConnection(), operationCallbackAdapter)) {
            return;
        }
        LibManagerProvider.getInstance().getGroupManager().removeGroupFollows(groupId, userIds, operationCallbackAdapter);
    }

    @Override // io.rong.imlib.RongCoreClient
    @TrackPoint(tag = FwLog.DataBuriedTag.A_GET_GROUP_FOLLOWS)
    public void getGroupFollows(final String groupId, final IRongCoreCallback.ResultCallback<List<FollowInfo>> callback) {
        HashMap map = new HashMap();
        map.put("groupId", groupId);
        IRongCoreCallback.ResultCallback<List<FollowInfo>> resultCallbackAdapter = DataBuriedHelper.adapter((IRongCoreCallback.ResultCallback) callback, FwLog.DataBuriedTag.A_GET_GROUP_FOLLOWS, "io.rong.imlib.RongCoreClientImpl", "getGroupFollows", (Boolean) false, (Map<String, Object>) map, (Boolean) false);
        if (LibParamsVerify.checkInvalid(LibParamsVerify.checkInit(), resultCallbackAdapter) || LibParamsVerify.checkInvalid(LibParamsVerify.checkConnection(), resultCallbackAdapter)) {
            return;
        }
        LibManagerProvider.getInstance().getGroupManager().getGroupFollows(groupId, resultCallbackAdapter);
    }

    @Override // io.rong.imlib.RongCoreClient
    @TrackPoint(tag = FwLog.DataBuriedTag.A_GET_ALL_ROBOTS)
    public void getAllRobots(final IRongCoreCallback.ResultCallback<List<RobotInfo>> callback) {
        IRongCoreCallback.ResultCallback<List<RobotInfo>> resultCallbackAdapter = DataBuriedHelper.adapter((IRongCoreCallback.ResultCallback) callback, FwLog.DataBuriedTag.A_GET_ALL_ROBOTS, "io.rong.imlib.RongCoreClientImpl", "getAllRobots", (Boolean) false, (Map<String, Object>) new HashMap(), (Boolean) false);
        if (LibParamsVerify.checkInvalid(LibParamsVerify.checkInit(), resultCallbackAdapter) || LibParamsVerify.checkInvalid(LibParamsVerify.checkConnection(), resultCallbackAdapter)) {
            return;
        }
        LibManagerProvider.getInstance().getRobotManager().getAllRobots(resultCallbackAdapter);
    }

    @Override // io.rong.imlib.RongCoreClient
    @TrackPoint(tag = FwLog.DataBuriedTag.A_GET_ROBOT_BY_ID)
    public void getRobotById(final String robotId, final IRongCoreCallback.ResultCallback<RobotInfo> callback) {
        HashMap map = new HashMap();
        map.put("robotId", robotId);
        IRongCoreCallback.ResultCallback<RobotInfo> resultCallbackAdapter = DataBuriedHelper.adapter((IRongCoreCallback.ResultCallback) callback, FwLog.DataBuriedTag.A_GET_ROBOT_BY_ID, "io.rong.imlib.RongCoreClientImpl", "getRobotById", (Boolean) false, (Map<String, Object>) map, (Boolean) false);
        if (LibParamsVerify.checkInvalid(LibParamsVerify.checkInit(), resultCallbackAdapter) || LibParamsVerify.checkInvalid(LibParamsVerify.checkConnection(), resultCallbackAdapter)) {
            return;
        }
        LibManagerProvider.getInstance().getRobotManager().getRobotById(robotId, resultCallbackAdapter);
    }

    @Override // io.rong.imlib.RongCoreClient
    @TrackPoint(tag = FwLog.DataBuriedTag.A_GET_GROUP_MEMBERS_BY_ROLE)
    public void getGroupMembersByRole(final String groupId, final GroupMemberRole role, final GetGroupMembersOption option, final IRongCoreCallback.PageResultCallback<GroupMemberInfo> callback) {
        HashMap map = new HashMap();
        map.put("groupId", groupId);
        map.put("role", role);
        map.put("option", option);
        IRongCoreCallback.PageResultCallback<GroupMemberInfo> pageResultCallbackAdapter = DataBuriedHelper.adapter((IRongCoreCallback.PageResultCallback) callback, FwLog.DataBuriedTag.A_GET_GROUP_MEMBERS_BY_ROLE, "io.rong.imlib.RongCoreClientImpl", "getGroupMembersByRole", (Boolean) false, (Map<String, Object>) map, (Boolean) false);
        if (LibParamsVerify.checkInvalid(LibParamsVerify.checkInit(), pageResultCallbackAdapter) || LibParamsVerify.checkInvalid(LibParamsVerify.checkConnection(), pageResultCallbackAdapter)) {
            return;
        }
        LibManagerProvider.getInstance().getRobotManager().getGroupMembersByRole(groupId, role, option, pageResultCallbackAdapter);
    }

    @Override // io.rong.imlib.RongCoreClient
    @TrackPoint(tag = FwLog.DataBuriedTag.A_GET_CONV_INCLUDING_ROBOTS)
    public void getConversationsIncludingRobots(ConversationsContainingRobotsOption option, IRongCoreCallback.ResultCallback<List<Conversation>> callback) {
        DataBuriedHelper.obtainDirectStat(FwLog.DataBuriedTag.A_GET_CONV_INCLUDING_ROBOTS, "io.rong.imlib.RongCoreClientImpl", "getConversationsIncludingRobots", false, new HashMap()).finish();
        if (LibParamsVerify.checkInvalid(LibParamsVerify.checkInit(), callback) || LibParamsVerify.checkInvalid(LibParamsVerify.checkConnection(), callback)) {
            return;
        }
        LibManagerProvider.getInstance().getRobotManager().getConversationsIncludingRobots(option, callback);
    }

    @Override // io.rong.imlib.RongCoreClient
    public void addRobotEventListener(IRongCoreListener.RobotEventListener listener) {
        if (listener != null) {
            List<IRongCoreListener.RobotEventListener> list = robotEventListeners;
            if (list.contains(listener)) {
                return;
            }
            list.add(listener);
        }
    }

    @Override // io.rong.imlib.RongCoreClient
    public void removeRobotEventListener(IRongCoreListener.RobotEventListener listener) {
        robotEventListeners.remove(listener);
    }

    @Override // io.rong.imlib.RongCoreClient
    public void setGroupEventListener(GroupEventListener listener) {
        this.mGroupEventListener = listener;
    }

    @Override // io.rong.imlib.RongCoreClient
    @TrackPoint(tag = FwLog.DataBuriedTag.A_ADD_FRIEND)
    public void addFriend(final String userId, final DirectionType directionType, final String extra, final IRongCoreCallback.ResultCallback<IRongCoreEnum.CoreErrorCode> callback) {
        HashMap map = new HashMap();
        map.put("userId", userId);
        map.put("type", directionType);
        map.put("extra", extra);
        IRongCoreCallback.ResultCallback<IRongCoreEnum.CoreErrorCode> resultCallbackAdapter = DataBuriedHelper.adapter((IRongCoreCallback.ResultCallback) callback, FwLog.DataBuriedTag.A_ADD_FRIEND, "io.rong.imlib.RongCoreClientImpl", "addFriend", (Boolean) false, (Map<String, Object>) map, (Boolean) true);
        if (LibParamsVerify.checkInvalid(LibParamsVerify.checkInit(), resultCallbackAdapter) || LibParamsVerify.checkInvalid(LibParamsVerify.checkConnection(), resultCallbackAdapter)) {
            return;
        }
        LibManagerProvider.getInstance().getFriendManager().addFriend(userId, directionType, extra, resultCallbackAdapter);
    }

    @Override // io.rong.imlib.RongCoreClient
    @TrackPoint(tag = FwLog.DataBuriedTag.A_DELETE_FRIENDS)
    public void deleteFriends(final List<String> userIds, final DirectionType directionType, final IRongCoreCallback.OperationCallback callback) {
        HashMap map = new HashMap();
        map.put("userIds", userIds);
        map.put("type", directionType);
        IRongCoreCallback.OperationCallback operationCallbackAdapter = DataBuriedHelper.adapter(callback, FwLog.DataBuriedTag.A_DELETE_FRIENDS, "io.rong.imlib.RongCoreClientImpl", "deleteFriends", (Boolean) false, (Map<String, Object>) map, (Boolean) true);
        if (LibParamsVerify.checkInvalid(LibParamsVerify.checkInit(), operationCallbackAdapter) || LibParamsVerify.checkInvalid(LibParamsVerify.checkConnection(), operationCallbackAdapter)) {
            return;
        }
        LibManagerProvider.getInstance().getFriendManager().deleteFriends(userIds, directionType, operationCallbackAdapter);
    }

    @Override // io.rong.imlib.RongCoreClient
    @TrackPoint(tag = FwLog.DataBuriedTag.A_ACCEPT_FRIEND_APPLICATION)
    public void acceptFriendApplication(final String userId, final IRongCoreCallback.OperationCallback callback) {
        HashMap map = new HashMap();
        map.put("userId", userId);
        IRongCoreCallback.OperationCallback operationCallbackAdapter = DataBuriedHelper.adapter(callback, FwLog.DataBuriedTag.A_ACCEPT_FRIEND_APPLICATION, "io.rong.imlib.RongCoreClientImpl", "acceptFriendApplication", (Boolean) false, (Map<String, Object>) map, (Boolean) true);
        if (LibParamsVerify.checkInvalid(LibParamsVerify.checkInit(), operationCallbackAdapter) || LibParamsVerify.checkInvalid(LibParamsVerify.checkConnection(), operationCallbackAdapter)) {
            return;
        }
        LibManagerProvider.getInstance().getFriendManager().acceptFriendApplication(userId, operationCallbackAdapter);
    }

    @Override // io.rong.imlib.RongCoreClient
    @TrackPoint(tag = FwLog.DataBuriedTag.A_REFUSE_FRIEND_APPLICATION)
    public void refuseFriendApplication(final String userId, final IRongCoreCallback.OperationCallback callback) {
        HashMap map = new HashMap();
        map.put("userId", userId);
        IRongCoreCallback.OperationCallback operationCallbackAdapter = DataBuriedHelper.adapter(callback, FwLog.DataBuriedTag.A_REFUSE_FRIEND_APPLICATION, "io.rong.imlib.RongCoreClientImpl", "refuseFriendApplication", (Boolean) false, (Map<String, Object>) map, (Boolean) true);
        if (LibParamsVerify.checkInvalid(LibParamsVerify.checkInit(), operationCallbackAdapter) || LibParamsVerify.checkInvalid(LibParamsVerify.checkConnection(), operationCallbackAdapter)) {
            return;
        }
        LibManagerProvider.getInstance().getFriendManager().refuseFriendApplication(userId, "", operationCallbackAdapter);
    }

    @Override // io.rong.imlib.RongCoreClient
    @TrackPoint(tag = FwLog.DataBuriedTag.A_SET_FRIEND_INFO)
    @Deprecated
    public void setFriendInfo(final String userId, final String remark, final Map<String, String> extProfile, final IRongCoreCallback.OperationCallback callback) {
        HashMap map = new HashMap();
        map.put("userId", userId);
        map.put("remark", remark);
        map.put("extProfile", extProfile);
        IRongCoreCallback.OperationCallback operationCallbackAdapter = DataBuriedHelper.adapter(callback, FwLog.DataBuriedTag.A_SET_FRIEND_INFO, "io.rong.imlib.RongCoreClientImpl", "setFriendInfo", (Boolean) true, (Map<String, Object>) map, (Boolean) true);
        if (LibParamsVerify.checkInvalid(LibParamsVerify.checkInit(), operationCallbackAdapter) || LibParamsVerify.checkInvalid(LibParamsVerify.checkConnection(), operationCallbackAdapter)) {
            return;
        }
        LibManagerProvider.getInstance().getFriendManager().setFriendInfo(userId, remark, extProfile, new IRongCoreCallback.DefaultExamineCallback(operationCallbackAdapter));
    }

    @Override // io.rong.imlib.RongCoreClient
    public void setFriendInfo(String userId, String remark, Map<String, String> extProfile, IRongCoreCallback.ExamineOperationCallback callback) {
        if (LibParamsVerify.checkInvalid(LibParamsVerify.checkInit(), callback) || LibParamsVerify.checkInvalid(LibParamsVerify.checkConnection(), callback)) {
            return;
        }
        LibManagerProvider.getInstance().getFriendManager().setFriendInfo(userId, remark, extProfile, new IRongCoreCallback.DefaultExamineCallback(callback));
    }

    @Override // io.rong.imlib.RongCoreClient
    @TrackPoint(tag = FwLog.DataBuriedTag.A_CHECK_FRIENDS)
    public void checkFriends(final List<String> userIds, final DirectionType directionType, final IRongCoreCallback.ResultCallback<List<FriendRelationInfo>> callback) {
        HashMap map = new HashMap();
        map.put("userIds", userIds);
        map.put("type", directionType);
        IRongCoreCallback.ResultCallback<List<FriendRelationInfo>> resultCallbackAdapter = DataBuriedHelper.adapter((IRongCoreCallback.ResultCallback) callback, FwLog.DataBuriedTag.A_CHECK_FRIENDS, "io.rong.imlib.RongCoreClientImpl", "checkFriends", (Boolean) false, (Map<String, Object>) map, (Boolean) false);
        if (LibParamsVerify.checkInvalid(LibParamsVerify.checkInit(), resultCallbackAdapter) || LibParamsVerify.checkInvalid(LibParamsVerify.checkConnection(), resultCallbackAdapter)) {
            return;
        }
        LibManagerProvider.getInstance().getFriendManager().checkFriends(userIds, directionType, resultCallbackAdapter);
    }

    @Override // io.rong.imlib.RongCoreClient
    @TrackPoint(tag = FwLog.DataBuriedTag.A_GET_FRIENDS)
    public void getFriends(final QueryFriendsDirectionType type, final IRongCoreCallback.ResultCallback<List<FriendInfo>> callback) {
        HashMap map = new HashMap();
        map.put("type", type);
        IRongCoreCallback.ResultCallback<List<FriendInfo>> resultCallbackAdapter = DataBuriedHelper.adapter((IRongCoreCallback.ResultCallback) callback, FwLog.DataBuriedTag.A_GET_FRIENDS, "io.rong.imlib.RongCoreClientImpl", "getFriends", (Boolean) false, (Map<String, Object>) map, (Boolean) false);
        if (LibParamsVerify.checkInvalid(LibParamsVerify.checkInit(), resultCallbackAdapter) || LibParamsVerify.checkInvalid(LibParamsVerify.checkConnection(), resultCallbackAdapter)) {
            return;
        }
        LibManagerProvider.getInstance().getFriendManager().getFriends(type, resultCallbackAdapter);
    }

    @Override // io.rong.imlib.RongCoreClient
    @TrackPoint(tag = FwLog.DataBuriedTag.A_GET_FRIEND_APPLICATIONS)
    public void getFriendApplications(final PagingQueryOption option, final FriendApplicationType[] types, final FriendApplicationStatus[] status, final IRongCoreCallback.PageResultCallback<FriendApplicationInfo> callback) {
        HashMap map = new HashMap();
        map.put("option", option);
        map.put("types", types);
        map.put("status", status);
        IRongCoreCallback.PageResultCallback<FriendApplicationInfo> pageResultCallbackAdapter = DataBuriedHelper.adapter((IRongCoreCallback.PageResultCallback) callback, FwLog.DataBuriedTag.A_GET_FRIEND_APPLICATIONS, "io.rong.imlib.RongCoreClientImpl", "getFriendApplications", (Boolean) false, (Map<String, Object>) map, (Boolean) false);
        if (LibParamsVerify.checkInvalid(LibParamsVerify.checkInit(), pageResultCallbackAdapter) || LibParamsVerify.checkInvalid(LibParamsVerify.checkConnection(), pageResultCallbackAdapter)) {
            return;
        }
        LibManagerProvider.getInstance().getFriendManager().getFriendApplications(option, types, status, pageResultCallbackAdapter);
    }

    @Override // io.rong.imlib.RongCoreClient
    @TrackPoint(tag = FwLog.DataBuriedTag.A_GET_FRIENDS_INFO)
    public void getFriendsInfo(final List<String> userIds, final IRongCoreCallback.ResultCallback<List<FriendInfo>> callback) {
        HashMap map = new HashMap();
        map.put("userIds", userIds);
        IRongCoreCallback.ResultCallback<List<FriendInfo>> resultCallbackAdapter = DataBuriedHelper.adapter((IRongCoreCallback.ResultCallback) callback, FwLog.DataBuriedTag.A_GET_FRIENDS_INFO, "io.rong.imlib.RongCoreClientImpl", "getFriendsInfo", (Boolean) false, (Map<String, Object>) map, (Boolean) false);
        if (LibParamsVerify.checkInvalid(LibParamsVerify.checkInit(), resultCallbackAdapter) || LibParamsVerify.checkInvalid(LibParamsVerify.checkConnection(), resultCallbackAdapter)) {
            return;
        }
        LibManagerProvider.getInstance().getFriendManager().getFriendsInfo(userIds, resultCallbackAdapter);
    }

    @Override // io.rong.imlib.RongCoreClient
    @TrackPoint(tag = FwLog.DataBuriedTag.A_SEARCH_FRIENDS_INFO)
    public void searchFriendsInfo(final String name, final IRongCoreCallback.ResultCallback<List<FriendInfo>> callback) {
        HashMap map = new HashMap();
        map.put("name", name);
        IRongCoreCallback.ResultCallback<List<FriendInfo>> resultCallbackAdapter = DataBuriedHelper.adapter((IRongCoreCallback.ResultCallback) callback, FwLog.DataBuriedTag.A_SEARCH_FRIENDS_INFO, "io.rong.imlib.RongCoreClientImpl", "searchFriendsInfo", (Boolean) false, (Map<String, Object>) map, (Boolean) false);
        if (LibParamsVerify.checkInvalid(LibParamsVerify.checkInit(), resultCallbackAdapter) || LibParamsVerify.checkInvalid(LibParamsVerify.checkConnection(), resultCallbackAdapter)) {
            return;
        }
        LibManagerProvider.getInstance().getFriendManager().searchFriendsInfo(name, resultCallbackAdapter);
    }

    @Override // io.rong.imlib.RongCoreClient
    @TrackPoint(tag = FwLog.DataBuriedTag.A_SET_FRIEND_ADD_PERMISSION)
    public void setFriendAddPermission(final FriendAddPermission permission, final IRongCoreCallback.OperationCallback callback) {
        HashMap map = new HashMap();
        map.put("permission", permission);
        IRongCoreCallback.OperationCallback operationCallbackAdapter = DataBuriedHelper.adapter(callback, FwLog.DataBuriedTag.A_SET_FRIEND_ADD_PERMISSION, "io.rong.imlib.RongCoreClientImpl", "setFriendAddPermission", (Boolean) false, (Map<String, Object>) map, (Boolean) true);
        if (LibParamsVerify.checkInvalid(LibParamsVerify.checkInit(), operationCallbackAdapter) || LibParamsVerify.checkInvalid(LibParamsVerify.checkConnection(), operationCallbackAdapter)) {
            return;
        }
        LibManagerProvider.getInstance().getFriendManager().setFriendAddPermission(permission, operationCallbackAdapter);
    }

    @Override // io.rong.imlib.RongCoreClient
    @TrackPoint(tag = FwLog.DataBuriedTag.A_GET_FRIEND_ADD_PERMISSION)
    public void getFriendAddPermission(final IRongCoreCallback.ResultCallback<FriendAddPermission> callback) {
        IRongCoreCallback.ResultCallback<FriendAddPermission> resultCallbackAdapter = DataBuriedHelper.adapter((IRongCoreCallback.ResultCallback) callback, FwLog.DataBuriedTag.A_GET_FRIEND_ADD_PERMISSION, "io.rong.imlib.RongCoreClientImpl", "getFriendAddPermission", (Boolean) false, (Map<String, Object>) new HashMap(), (Boolean) false);
        if (LibParamsVerify.checkInvalid(LibParamsVerify.checkInit(), resultCallbackAdapter) || LibParamsVerify.checkInvalid(LibParamsVerify.checkConnection(), resultCallbackAdapter)) {
            return;
        }
        LibManagerProvider.getInstance().getFriendManager().getFriendAddPermission(resultCallbackAdapter);
    }

    @Override // io.rong.imlib.RongCoreClient
    public void setFriendEventListener(FriendEventListener listener) {
        this.mFriendEventListener = listener;
    }

    @Override // io.rong.imlib.RongCoreClient
    @TrackPoint(tag = FwLog.DataBuriedTag.L_REQUEST_STREAM_MESSAGE)
    public void requestStreamMessageContent(final StreamMessageRequestParams params, final IRongCoreCallback.OperationCallback callback) {
        HashMap map = new HashMap();
        map.put("messageUid", params);
        IRongCoreCallback.OperationCallback operationCallbackAdapter = DataBuriedHelper.adapter(callback, FwLog.DataBuriedTag.L_REQUEST_STREAM_MESSAGE, "io.rong.imlib.RongCoreClientImpl", "requestStreamMessageContent", (Boolean) false, (Map<String, Object>) map, (Boolean) true);
        IRongCoreEnum.CoreErrorCode coreErrorCodeCheckStreamParams = LibParamsVerify.checkStreamParams(params);
        if (LibParamsVerify.checkInvalid(coreErrorCodeCheckStreamParams)) {
            operationCallbackAdapter.onError(coreErrorCodeCheckStreamParams);
        } else {
            final IpcCallbackProxy ipcCallbackProxy = new IpcCallbackProxy(operationCallbackAdapter);
            runOnWorkThreadForIpc(new IIpcAction() { // from class: io.rong.imlib.RongCoreClientImpl.108
                @Override // io.rong.imlib.IIpcAction
                public void onAction(IHandler iHandler) throws Exception {
                    iHandler.requestStreamMessageContent(params, new IRongCoreCallback.DefaultOperationCallback((IpcCallbackProxy<IRongCoreCallback.OperationCallback>) ipcCallbackProxy));
                }

                /* JADX WARN: Multi-variable type inference failed */
                @Override // io.rong.imlib.IIpcAction
                public void onIpcError(IRongCoreEnum.CoreErrorCode errorCode) {
                    RLog.e(RongCoreClientImpl.TAG, "requestStreamMessageContent " + errorCode);
                    if (ipcCallbackProxy.callback != 0) {
                        ((IRongCoreCallback.OperationCallback) ipcCallbackProxy.callback).onFail(IRongCoreEnum.CoreErrorCode.IPC_DISCONNECT);
                        ipcCallbackProxy.callback = null;
                    }
                }
            });
        }
    }

    @Override // io.rong.imlib.RongCoreClient
    public boolean addStreamMessageRequestEventListener(IRongCoreListener.StreamMessageRequestEventListener listener) {
        if (listener == null) {
            return false;
        }
        List<IRongCoreListener.StreamMessageRequestEventListener> list = streamMessageListeners;
        if (list.contains(listener)) {
            return false;
        }
        return list.add(listener);
    }

    @Override // io.rong.imlib.RongCoreClient
    public void removeStreamMessageRequestEventListener(IRongCoreListener.StreamMessageRequestEventListener listener) {
        streamMessageListeners.remove(listener);
    }

    @Override // io.rong.imlib.RongCoreClient
    @TrackPoint(tag = FwLog.DataBuriedTag.A_SEND_READ_RECEIPT_RESPONSE_V5)
    public void sendReadReceiptResponseV5(final ConversationIdentifier identifier, final List<String> messageUIds, final IRongCoreCallback.OperationCallback callback) {
        HashMap map = new HashMap();
        map.put("conversationIdentifier", identifier);
        map.put("messageUIds", messageUIds);
        final IRongCoreCallback.OperationCallback operationCallbackAdapter = DataBuriedHelper.adapter(callback, FwLog.DataBuriedTag.A_SEND_READ_RECEIPT_RESPONSE_V5, "io.rong.imlib.RongCoreClientImpl", "sendReadReceiptResponseV5", (Boolean) false, (Map<String, Object>) map, (Boolean) true);
        if (LibParamsVerify.checkInvalid(LibParamsVerify.checkInit(), operationCallbackAdapter) || LibParamsVerify.checkInvalid(LibParamsVerify.checkConversationIdentifier(identifier), operationCallbackAdapter)) {
            return;
        }
        if (!Conversation.ConversationType.PRIVATE.equals(identifier.getType()) && !Conversation.ConversationType.GROUP.equals(identifier.getType())) {
            if (operationCallbackAdapter != null) {
                operationCallbackAdapter.onFail(IRongCoreEnum.CoreErrorCode.RC_INVALID_PARAMETER_CONVERSATION_TYPE);
            }
        } else if (CollectionUtils.checkNullOrEmptyOrContainsNull(messageUIds) || messageUIds.size() > 100) {
            operationCallbackAdapter.onFail(IRongCoreEnum.CoreErrorCode.INVALID_PARAMETER_COUNT);
        } else {
            if (LibParamsVerify.checkInvalid(LibParamsVerify.checkConnection(), operationCallbackAdapter)) {
                return;
            }
            final IpcCallbackProxy ipcCallbackProxy = new IpcCallbackProxy(operationCallbackAdapter);
            runOnWorkThreadForIpc(new IIpcAction() { // from class: io.rong.imlib.RongCoreClientImpl.109
                @Override // io.rong.imlib.IIpcAction
                public void onAction(IHandler iHandler) throws Exception {
                    try {
                        if (ReadReceiptV2Manager.GroupReadReceiptVersion.valueOf(iHandler.getCachedReadReceiptVersion()) != ReadReceiptV2Manager.GroupReadReceiptVersion.GROUP_READ_RECEIPT_V5) {
                            operationCallbackAdapter.onFail(IRongCoreEnum.CoreErrorCode.RC_GROUP_READ_RECEIPT_VERSION_NOT_SUPPORT);
                        } else {
                            iHandler.sendReadReceiptResponseV5(identifier, messageUIds, new IRongCoreCallback.DefaultOperationCallback((IpcCallbackProxy<IRongCoreCallback.OperationCallback>) ipcCallbackProxy));
                        }
                    } catch (Exception unused) {
                        operationCallbackAdapter.onFail(IRongCoreEnum.CoreErrorCode.IPC_DISCONNECT);
                    }
                }

                /* JADX WARN: Multi-variable type inference failed */
                @Override // io.rong.imlib.IIpcAction
                public void onIpcError(IRongCoreEnum.CoreErrorCode errorCode) {
                    RLog.e(RongCoreClientImpl.TAG, "sendReadReceiptResponseV5" + errorCode);
                    if (ipcCallbackProxy.callback != 0) {
                        ((IRongCoreCallback.OperationCallback) ipcCallbackProxy.callback).onFail(IRongCoreEnum.CoreErrorCode.IPC_DISCONNECT);
                        ipcCallbackProxy.callback = null;
                    }
                }
            });
        }
    }

    @Override // io.rong.imlib.RongCoreClient
    @TrackPoint(tag = FwLog.DataBuriedTag.A_GET_MSG_READ_RECEIPT_INFO_V5)
    public void getMessageReadReceiptInfoV5(final ConversationIdentifier identifier, final List<String> messageUIds, final IRongCoreCallback.ResultCallback<List<ReadReceiptInfoV5>> callback) {
        HashMap map = new HashMap();
        map.put("conversationIdentifier", identifier);
        map.put("messageUIds", messageUIds);
        final IRongCoreCallback.ResultCallback resultCallbackAdapter = DataBuriedHelper.adapter((IRongCoreCallback.ResultCallback) callback, FwLog.DataBuriedTag.A_GET_MSG_READ_RECEIPT_INFO_V5, "io.rong.imlib.RongCoreClientImpl", "getMessageReadReceiptInfoV5", (Boolean) false, (Map<String, Object>) map, (Boolean) false);
        if (LibParamsVerify.checkInvalid(LibParamsVerify.checkInit(), resultCallbackAdapter) || LibParamsVerify.checkInvalid(LibParamsVerify.checkConversationIdentifier(identifier), resultCallbackAdapter)) {
            return;
        }
        if (!Conversation.ConversationType.PRIVATE.equals(identifier.getType()) && !Conversation.ConversationType.GROUP.equals(identifier.getType())) {
            if (resultCallbackAdapter != null) {
                resultCallbackAdapter.onFail(IRongCoreEnum.CoreErrorCode.RC_INVALID_PARAMETER_CONVERSATION_TYPE);
            }
        } else if (CollectionUtils.checkNullOrEmptyOrContainsNull(messageUIds) || messageUIds.size() > 100) {
            resultCallbackAdapter.onFail(IRongCoreEnum.CoreErrorCode.INVALID_PARAMETER_COUNT);
        } else {
            if (LibParamsVerify.checkInvalid(LibParamsVerify.checkConnection(), resultCallbackAdapter)) {
                return;
            }
            runOnWorkThreadForIpc(new IIpcAction() { // from class: io.rong.imlib.RongCoreClientImpl.110
                @Override // io.rong.imlib.IIpcAction
                public void onAction(IHandler iHandler) throws Exception {
                    try {
                        if (ReadReceiptV2Manager.GroupReadReceiptVersion.valueOf(iHandler.getCachedReadReceiptVersion()) != ReadReceiptV2Manager.GroupReadReceiptVersion.GROUP_READ_RECEIPT_V5) {
                            resultCallbackAdapter.onFail(IRongCoreEnum.CoreErrorCode.RC_GROUP_READ_RECEIPT_VERSION_NOT_SUPPORT);
                        } else {
                            iHandler.getMessageReadReceiptInfoV5(identifier, messageUIds, new ChannelClientImpl.ProgressResultCallback(resultCallbackAdapter));
                        }
                    } catch (Exception unused) {
                        resultCallbackAdapter.onFail(IRongCoreEnum.CoreErrorCode.IPC_DISCONNECT);
                    }
                }

                @Override // io.rong.imlib.IIpcAction
                public void onIpcError(IRongCoreEnum.CoreErrorCode errorCode) {
                    RLog.e(RongCoreClientImpl.TAG, "getMessageReadReceiptInfoV5" + errorCode);
                    IRongCoreCallback.ResultCallback resultCallback = resultCallbackAdapter;
                    if (resultCallback != null) {
                        resultCallback.onFail(IRongCoreEnum.CoreErrorCode.IPC_DISCONNECT);
                    }
                }
            });
        }
    }

    @Override // io.rong.imlib.RongCoreClient
    @TrackPoint(tag = FwLog.DataBuriedTag.A_GET_MSG_READ_RECEIPT_INFO_V5)
    public void getMessageReadReceiptInfoV5ByIdentifiers(final List<MessageIdentifier> identifiers, final IRongCoreCallback.ResultCallback<List<ReadReceiptInfoV5>> callback) {
        HashMap map = new HashMap();
        map.put("messageIdentifiers", identifiers);
        final IRongCoreCallback.ResultCallback resultCallbackAdapter = DataBuriedHelper.adapter((IRongCoreCallback.ResultCallback) callback, FwLog.DataBuriedTag.A_GET_MSG_READ_RECEIPT_INFO_V5, "io.rong.imlib.RongCoreClientImpl", "getMessageReadReceiptInfoV5ByIdentifiers", (Boolean) false, (Map<String, Object>) map, (Boolean) false);
        if (LibParamsVerify.checkInvalid(LibParamsVerify.checkInit(), resultCallbackAdapter) || LibParamsVerify.checkInvalid(LibParamsVerify.checkMessageIdentifier(identifiers), resultCallbackAdapter) || LibParamsVerify.checkInvalid(LibParamsVerify.checkConnection(), resultCallbackAdapter)) {
            return;
        }
        runOnWorkThreadForIpc(new IIpcAction() { // from class: io.rong.imlib.RongCoreClientImpl.111
            @Override // io.rong.imlib.IIpcAction
            public void onAction(IHandler iHandler) throws Exception {
                try {
                    if (ReadReceiptV2Manager.GroupReadReceiptVersion.valueOf(iHandler.getCachedReadReceiptVersion()) != ReadReceiptV2Manager.GroupReadReceiptVersion.GROUP_READ_RECEIPT_V5) {
                        resultCallbackAdapter.onFail(IRongCoreEnum.CoreErrorCode.RC_GROUP_READ_RECEIPT_VERSION_NOT_SUPPORT);
                    } else {
                        iHandler.getMessageReadReceiptInfoV5ByIdentifier(identifiers, new ChannelClientImpl.ProgressResultCallback(resultCallbackAdapter));
                    }
                } catch (Exception unused) {
                    resultCallbackAdapter.onFail(IRongCoreEnum.CoreErrorCode.IPC_DISCONNECT);
                }
            }

            @Override // io.rong.imlib.IIpcAction
            public void onIpcError(IRongCoreEnum.CoreErrorCode errorCode) {
                RLog.e(RongCoreClientImpl.TAG, "getMessageReadReceiptInfoV5ByIdentifier" + errorCode);
                IRongCoreCallback.ResultCallback resultCallback = resultCallbackAdapter;
                if (resultCallback != null) {
                    resultCallback.onFail(IRongCoreEnum.CoreErrorCode.IPC_DISCONNECT);
                }
            }
        });
    }

    @Override // io.rong.imlib.RongCoreClient
    @TrackPoint(tag = FwLog.DataBuriedTag.A_GET_MSG_READ_RECEIPT_USERS_BY_PAGE_V5)
    public void getMessagesReadReceiptUsersByPageV5(final ConversationIdentifier identifier, final String messageUId, final ReadReceiptUsersOption option, final IRongCoreCallback.ResultCallback<ReadReceiptUsersResult> callback) {
        HashMap map = new HashMap();
        map.put("conversationIdentifier", identifier);
        map.put("messageUId", messageUId);
        map.put("option", option);
        final IRongCoreCallback.ResultCallback resultCallbackAdapter = DataBuriedHelper.adapter((IRongCoreCallback.ResultCallback) callback, FwLog.DataBuriedTag.A_GET_MSG_READ_RECEIPT_USERS_BY_PAGE_V5, "io.rong.imlib.RongCoreClientImpl", "getMessagesReadReceiptUsersByPageV5", (Boolean) false, (Map<String, Object>) map, (Boolean) false);
        if (LibParamsVerify.checkInvalid(LibParamsVerify.checkInit(), resultCallbackAdapter) || LibParamsVerify.checkInvalid(LibParamsVerify.checkConversationIdentifier(identifier), resultCallbackAdapter)) {
            return;
        }
        if (!Conversation.ConversationType.PRIVATE.equals(identifier.getType()) && !Conversation.ConversationType.GROUP.equals(identifier.getType())) {
            if (resultCallbackAdapter != null) {
                resultCallbackAdapter.onFail(IRongCoreEnum.CoreErrorCode.RC_INVALID_PARAMETER_CONVERSATION_TYPE);
            }
        } else {
            if (judgeUIDInvalid(messageUId, resultCallbackAdapter) || LibParamsVerify.checkInvalid(LibParamsVerify.checkReadReceiptUsersOption(option, 100), resultCallbackAdapter) || LibParamsVerify.checkInvalid(LibParamsVerify.checkConnection(), resultCallbackAdapter)) {
                return;
            }
            runOnWorkThreadForIpc(new IIpcAction() { // from class: io.rong.imlib.RongCoreClientImpl.112
                @Override // io.rong.imlib.IIpcAction
                public void onAction(IHandler iHandler) throws Exception {
                    try {
                        if (ReadReceiptV2Manager.GroupReadReceiptVersion.valueOf(iHandler.getCachedReadReceiptVersion()) != ReadReceiptV2Manager.GroupReadReceiptVersion.GROUP_READ_RECEIPT_V5) {
                            resultCallbackAdapter.onFail(IRongCoreEnum.CoreErrorCode.RC_GROUP_READ_RECEIPT_VERSION_NOT_SUPPORT);
                        } else {
                            iHandler.getMessagesReadReceiptUsersByPageV5(identifier, messageUId, option, new ChannelClientImpl.ResultCallback(resultCallbackAdapter));
                        }
                    } catch (Exception unused) {
                        resultCallbackAdapter.onFail(IRongCoreEnum.CoreErrorCode.IPC_DISCONNECT);
                    }
                }

                @Override // io.rong.imlib.IIpcAction
                public void onIpcError(IRongCoreEnum.CoreErrorCode errorCode) {
                    RLog.e(RongCoreClientImpl.TAG, "getMessagesReadReceiptUsersByPageV5" + errorCode);
                    IRongCoreCallback.ResultCallback resultCallback = resultCallbackAdapter;
                    if (resultCallback != null) {
                        resultCallback.onFail(IRongCoreEnum.CoreErrorCode.IPC_DISCONNECT);
                    }
                }
            });
        }
    }

    @Override // io.rong.imlib.RongCoreClient
    @TrackPoint(tag = FwLog.DataBuriedTag.A_GET_MSG_READ_RECEIPT_BY_USER_V5)
    public void getMessagesReadReceiptByUsersV5(final ConversationIdentifier identifier, final String messageUId, final List<String> userIds, final IRongCoreCallback.ResultCallback<ReadReceiptUsersResult> callback) {
        HashMap map = new HashMap();
        map.put("conversationIdentifier", identifier);
        map.put("messageUId", messageUId);
        map.put("userIds", userIds);
        final IRongCoreCallback.ResultCallback resultCallbackAdapter = DataBuriedHelper.adapter((IRongCoreCallback.ResultCallback) callback, FwLog.DataBuriedTag.A_GET_MSG_READ_RECEIPT_BY_USER_V5, "io.rong.imlib.RongCoreClientImpl", "getMessagesReadReceiptByUsersV5", (Boolean) false, (Map<String, Object>) map, (Boolean) false);
        if (LibParamsVerify.checkInvalid(LibParamsVerify.checkInit(), resultCallbackAdapter) || LibParamsVerify.checkInvalid(LibParamsVerify.checkConversationIdentifier(identifier), resultCallbackAdapter)) {
            return;
        }
        if (!Conversation.ConversationType.PRIVATE.equals(identifier.getType()) && !Conversation.ConversationType.GROUP.equals(identifier.getType())) {
            if (resultCallbackAdapter != null) {
                resultCallbackAdapter.onFail(IRongCoreEnum.CoreErrorCode.RC_INVALID_PARAMETER_CONVERSATION_TYPE);
            }
        } else {
            if (judgeUIDInvalid(messageUId, resultCallbackAdapter)) {
                return;
            }
            if (CollectionUtils.checkNullOrEmptyOrContainsNull(userIds) || userIds.size() > 100) {
                resultCallbackAdapter.onFail(IRongCoreEnum.CoreErrorCode.INVALID_PARAMETER_COUNT);
            } else {
                if (LibParamsVerify.checkInvalid(LibParamsVerify.checkConnection(), resultCallbackAdapter)) {
                    return;
                }
                runOnWorkThreadForIpc(new IIpcAction() { // from class: io.rong.imlib.RongCoreClientImpl.113
                    @Override // io.rong.imlib.IIpcAction
                    public void onAction(IHandler iHandler) throws Exception {
                        try {
                            if (ReadReceiptV2Manager.GroupReadReceiptVersion.valueOf(iHandler.getCachedReadReceiptVersion()) != ReadReceiptV2Manager.GroupReadReceiptVersion.GROUP_READ_RECEIPT_V5) {
                                resultCallbackAdapter.onFail(IRongCoreEnum.CoreErrorCode.RC_GROUP_READ_RECEIPT_VERSION_NOT_SUPPORT);
                            } else {
                                iHandler.getMessagesReadReceiptByUsersV5(identifier, messageUId, userIds, new ChannelClientImpl.ResultCallback(resultCallbackAdapter));
                            }
                        } catch (Exception unused) {
                            resultCallbackAdapter.onFail(IRongCoreEnum.CoreErrorCode.IPC_DISCONNECT);
                        }
                    }

                    @Override // io.rong.imlib.IIpcAction
                    public void onIpcError(IRongCoreEnum.CoreErrorCode errorCode) {
                        RLog.e(RongCoreClientImpl.TAG, "getMessagesReadReceiptByUsersV5" + errorCode);
                        IRongCoreCallback.ResultCallback resultCallback = resultCallbackAdapter;
                        if (resultCallback != null) {
                            resultCallback.onFail(IRongCoreEnum.CoreErrorCode.IPC_DISCONNECT);
                        }
                    }
                });
            }
        }
    }

    @Override // io.rong.imlib.RongCoreClient
    public boolean addMessageReadReceiptV5Listener(IRongCoreListener.MessageReadReceiptV5Listener listener) {
        if (listener == null) {
            return false;
        }
        List<IRongCoreListener.MessageReadReceiptV5Listener> list = mesasgeReadReceiptV5Listeners;
        if (list.contains(listener)) {
            return false;
        }
        return list.add(listener);
    }

    @Override // io.rong.imlib.RongCoreClient
    public void removeMessageReadReceiptV5Listener(IRongCoreListener.MessageReadReceiptV5Listener listener) {
        mesasgeReadReceiptV5Listeners.remove(listener);
    }

    @Override // io.rong.imlib.RongCoreClient
    @TrackPoint(tag = FwLog.DataBuriedTag.A_REQUEST_SPEECH_TO_TEXT_FOR_MSG)
    public void requestSpeechToTextForMessage(final String messageUId, final IRongCoreCallback.OperationCallback callback) {
        HashMap map = new HashMap();
        map.put("messageUId", messageUId);
        IRongCoreCallback.OperationCallback operationCallbackAdapter = DataBuriedHelper.adapter(callback, FwLog.DataBuriedTag.A_REQUEST_SPEECH_TO_TEXT_FOR_MSG, "io.rong.imlib.RongCoreClientImpl", "requestSpeechToTextForMessage", (Boolean) false, (Map<String, Object>) map, (Boolean) true);
        if (LibParamsVerify.checkInvalid(LibParamsVerify.checkInit(), operationCallbackAdapter) || judgeUIDInvalid(messageUId, operationCallbackAdapter) || LibParamsVerify.checkInvalid(LibParamsVerify.checkConnection(), operationCallbackAdapter)) {
            return;
        }
        final IpcCallbackProxy ipcCallbackProxy = new IpcCallbackProxy(operationCallbackAdapter);
        runOnWorkThreadForIpc(new IIpcAction() { // from class: io.rong.imlib.RongCoreClientImpl.114
            @Override // io.rong.imlib.IIpcAction
            public void onAction(IHandler iHandler) throws Exception {
                iHandler.requestSpeechToTextForMessage(messageUId, new IRongCoreCallback.DefaultOperationCallback((IpcCallbackProxy<IRongCoreCallback.OperationCallback>) ipcCallbackProxy));
            }

            /* JADX WARN: Multi-variable type inference failed */
            @Override // io.rong.imlib.IIpcAction
            public void onIpcError(IRongCoreEnum.CoreErrorCode errorCode) {
                RLog.e(RongCoreClientImpl.TAG, "convertSoundToText " + errorCode);
                if (ipcCallbackProxy.callback != 0) {
                    ((IRongCoreCallback.OperationCallback) ipcCallbackProxy.callback).onFail(IRongCoreEnum.CoreErrorCode.IPC_DISCONNECT);
                    ipcCallbackProxy.callback = null;
                }
            }
        });
    }

    @Override // io.rong.imlib.RongCoreClient
    @TrackPoint(tag = FwLog.DataBuriedTag.A_SET_MSG_SPEECH_TO_TEXT_VISIBLE)
    public void setMessageSpeechToTextVisible(final int messageId, final boolean isVisible, final IRongCoreCallback.OperationCallback callback) {
        HashMap map = new HashMap();
        map.put("messageId", Integer.valueOf(messageId));
        map.put("isVisible", Boolean.valueOf(isVisible));
        IRongCoreCallback.OperationCallback operationCallbackAdapter = DataBuriedHelper.adapter(callback, FwLog.DataBuriedTag.A_SET_MSG_SPEECH_TO_TEXT_VISIBLE, "io.rong.imlib.RongCoreClientImpl", "setMessageSpeechToTextVisible", (Boolean) false, (Map<String, Object>) map, (Boolean) true);
        if (LibParamsVerify.checkInvalid(LibParamsVerify.checkInit(), operationCallbackAdapter)) {
            return;
        }
        if (messageId > 0) {
            final IpcCallbackProxy ipcCallbackProxy = new IpcCallbackProxy(operationCallbackAdapter);
            runOnWorkThreadForIpc(new IIpcAction() { // from class: io.rong.imlib.RongCoreClientImpl.115
                @Override // io.rong.imlib.IIpcAction
                public void onAction(IHandler iHandler) throws Exception {
                    iHandler.setMessageSpeechToTextVisible(messageId, isVisible, new IRongCoreCallback.DefaultOperationCallback((IpcCallbackProxy<IRongCoreCallback.OperationCallback>) ipcCallbackProxy));
                }

                /* JADX WARN: Multi-variable type inference failed */
                @Override // io.rong.imlib.IIpcAction
                public void onIpcError(IRongCoreEnum.CoreErrorCode errorCode) {
                    RLog.e(RongCoreClientImpl.TAG, "convertSoundToText " + errorCode);
                    if (ipcCallbackProxy.callback != 0) {
                        ((IRongCoreCallback.OperationCallback) ipcCallbackProxy.callback).onFail(IRongCoreEnum.CoreErrorCode.IPC_DISCONNECT);
                        ipcCallbackProxy.callback = null;
                    }
                }
            });
        } else if (operationCallbackAdapter != null) {
            operationCallbackAdapter.onFail(IRongCoreEnum.CoreErrorCode.RC_INVALID_PARAMETER_MESSAGE_ID);
        }
    }

    /* JADX WARN: Multi-variable type inference failed */
    @Override // io.rong.imlib.RongCoreClient
    public AppSettings getAppSettings() throws InterruptedException {
        if (LibParamsVerify.checkInit() != IRongCoreEnum.CoreErrorCode.SUCCESS) {
            RLog.e(TAG, "getAppSettings failed, SDK not initialized.");
            return new AppSettings();
        }
        if (LibParamsVerify.checkConnection() != IRongCoreEnum.CoreErrorCode.SUCCESS) {
            RLog.e(TAG, "getAppSettings failed, SDK not connected.");
            return new AppSettings();
        }
        final CountDownLatch countDownLatch = new CountDownLatch(1);
        final IRongCoreCallback.ResultCallback.Result result = new IRongCoreCallback.ResultCallback.Result();
        runOnWorkThreadForIpc(new IIpcAction() { // from class: io.rong.imlib.RongCoreClientImpl.116
            /* JADX WARN: Type inference failed for: r0v8, types: [T, io.rong.imlib.model.AppSettings] */
            @Override // io.rong.imlib.IIpcAction
            public void onAction(IHandler iHandler) throws Exception {
                Map appSettings = iHandler.getAppSettings();
                boolean zBooleanValue = appSettings.containsKey("SpeechToTextEnable") ? ((Boolean) appSettings.get("SpeechToTextEnable")).booleanValue() : false;
                int iIntValue = appSettings.containsKey("MessageModifiableMinutes") ? ((Integer) appSettings.get("MessageModifiableMinutes")).intValue() : 0;
                result.t = new AppSettings(zBooleanValue, iIntValue, MessageReadReceiptVersion.valueOf(ReadReceiptV2Manager.GroupReadReceiptVersion.valueOf(iHandler.getCachedReadReceiptVersion()).getVersion()), iHandler.isSubscribeEnabled(SubscribeEvent.SubscribeType.FRIEND_ONLINE_STATUS.getType()), iHandler.isSubscribeEnabled(SubscribeEvent.SubscribeType.ONLINE_STATUS.getType()), iHandler.isUserProfileEnabled());
                countDownLatch.countDown();
            }

            /* JADX WARN: Type inference failed for: r0v2, types: [T, io.rong.imlib.model.AppSettings] */
            @Override // io.rong.imlib.IIpcAction
            public void onIpcError(IRongCoreEnum.CoreErrorCode errorCode) {
                RLog.e(RongCoreClientImpl.TAG, "getAppSettings onIpcError: " + errorCode);
                result.t = new AppSettings();
                countDownLatch.countDown();
            }
        });
        try {
            countDownLatch.await();
        } catch (InterruptedException e) {
            RLog.e(TAG, "getAppSettings", e);
            Thread.currentThread().interrupt();
        }
        return (AppSettings) result.t;
    }

    @Override // io.rong.imlib.RongCoreClient
    public void addSpeechToTextListener(IRongCoreListener.SpeechToTextListener listener) {
        if (listener != null) {
            List<IRongCoreListener.SpeechToTextListener> list = speechToTextListeners;
            if (list.contains(listener)) {
                return;
            }
            list.add(listener);
        }
    }

    @Override // io.rong.imlib.RongCoreClient
    public void removeSpeechToTextListener(IRongCoreListener.SpeechToTextListener listener) {
        speechToTextListeners.remove(listener);
    }

    @Override // io.rong.imlib.RongCoreClient
    @TrackPoint(tag = FwLog.DataBuriedTag.A_TRANSLATE_MESSAGES)
    public void translateMessagesWithParams(final TranslateMessagesParams params, final IRongCoreCallback.OperationCallback callback) {
        HashMap map = new HashMap();
        map.put("params", params);
        IRongCoreCallback.OperationCallback operationCallbackAdapter = DataBuriedHelper.adapter(callback, FwLog.DataBuriedTag.A_TRANSLATE_MESSAGES, "io.rong.imlib.RongCoreClientImpl", "translateMessagesWithParams", (Boolean) false, (Map<String, Object>) map, (Boolean) true);
        if (LibParamsVerify.checkInvalid(LibParamsVerify.checkInit(), operationCallbackAdapter) || LibParamsVerify.checkInvalid(LibParamsVerify.checkConnection(), operationCallbackAdapter) || LibParamsVerify.checkInvalid(LibParamsVerify.checkTranslateMessagesParams(params), operationCallbackAdapter)) {
            return;
        }
        final IpcCallbackProxy ipcCallbackProxy = new IpcCallbackProxy(operationCallbackAdapter);
        runOnWorkThreadForIpc(new IIpcAction() { // from class: io.rong.imlib.RongCoreClientImpl.117
            @Override // io.rong.imlib.IIpcAction
            public void onAction(IHandler iHandler) throws Exception {
                iHandler.translateMessagesWithParams(params, new IRongCoreCallback.DefaultOperationCallback((IpcCallbackProxy<IRongCoreCallback.OperationCallback>) ipcCallbackProxy));
            }

            /* JADX WARN: Multi-variable type inference failed */
            @Override // io.rong.imlib.IIpcAction
            public void onIpcError(IRongCoreEnum.CoreErrorCode errorCode) {
                RLog.e(RongCoreClientImpl.TAG, "translateMessagesWithParams " + errorCode);
                if (ipcCallbackProxy.callback != 0) {
                    ((IRongCoreCallback.OperationCallback) ipcCallbackProxy.callback).onFail(IRongCoreEnum.CoreErrorCode.IPC_DISCONNECT);
                    ipcCallbackProxy.callback = null;
                }
            }
        });
    }

    @Override // io.rong.imlib.RongCoreClient
    @TrackPoint(tag = FwLog.DataBuriedTag.A_TRANSLATE_TEXTS)
    public void translateTextsWithParams(final TranslateTextsParams params, final IRongCoreCallback.OperationCallback callback) {
        HashMap map = new HashMap();
        map.put("params", params);
        IRongCoreCallback.OperationCallback operationCallbackAdapter = DataBuriedHelper.adapter(callback, FwLog.DataBuriedTag.A_TRANSLATE_TEXTS, "io.rong.imlib.RongCoreClientImpl", "translateTextsWithParams", (Boolean) false, (Map<String, Object>) map, (Boolean) true);
        if (LibParamsVerify.checkInvalid(LibParamsVerify.checkInit(), operationCallbackAdapter) || LibParamsVerify.checkInvalid(LibParamsVerify.checkConnection(), operationCallbackAdapter) || LibParamsVerify.checkInvalid(LibParamsVerify.checkTranslateTextsParams(params), operationCallbackAdapter)) {
            return;
        }
        final IpcCallbackProxy ipcCallbackProxy = new IpcCallbackProxy(operationCallbackAdapter);
        runOnWorkThreadForIpc(new IIpcAction() { // from class: io.rong.imlib.RongCoreClientImpl.118
            @Override // io.rong.imlib.IIpcAction
            public void onAction(IHandler iHandler) throws Exception {
                iHandler.translateTextsWithParams(params, new IRongCoreCallback.DefaultOperationCallback((IpcCallbackProxy<IRongCoreCallback.OperationCallback>) ipcCallbackProxy));
            }

            /* JADX WARN: Multi-variable type inference failed */
            @Override // io.rong.imlib.IIpcAction
            public void onIpcError(IRongCoreEnum.CoreErrorCode errorCode) {
                RLog.e(RongCoreClientImpl.TAG, "translateTextsWithParams " + errorCode);
                if (ipcCallbackProxy.callback != 0) {
                    ((IRongCoreCallback.OperationCallback) ipcCallbackProxy.callback).onFail(IRongCoreEnum.CoreErrorCode.IPC_DISCONNECT);
                    ipcCallbackProxy.callback = null;
                }
            }
        });
    }

    @Override // io.rong.imlib.RongCoreClient
    @TrackPoint(tag = FwLog.DataBuriedTag.A_SET_TRANSLATION_LANGUAGE)
    public void setTranslationLanguage(final String language, final IRongCoreCallback.OperationCallback callback) {
        HashMap map = new HashMap();
        map.put("language", language);
        IRongCoreCallback.OperationCallback operationCallbackAdapter = DataBuriedHelper.adapter(callback, FwLog.DataBuriedTag.A_SET_TRANSLATION_LANGUAGE, "io.rong.imlib.RongCoreClientImpl", "setTranslationLanguage", (Boolean) false, (Map<String, Object>) map, (Boolean) true);
        if (LibParamsVerify.checkInvalid(LibParamsVerify.checkInit(), operationCallbackAdapter) || LibParamsVerify.checkInvalid(LibParamsVerify.checkConnection(), operationCallbackAdapter)) {
            return;
        }
        if (!TextUtils.isEmpty(language)) {
            final IpcCallbackProxy ipcCallbackProxy = new IpcCallbackProxy(operationCallbackAdapter);
            runOnWorkThreadForIpc(new IIpcAction() { // from class: io.rong.imlib.RongCoreClientImpl.119
                @Override // io.rong.imlib.IIpcAction
                public void onAction(IHandler iHandler) throws Exception {
                    iHandler.setPushSetting(IRongCoreEnum.UserSetting.TRANSLATE_LANGUAGE.getValue(), language, new IRongCoreCallback.DefaultOperationCallback((IpcCallbackProxy<IRongCoreCallback.OperationCallback>) ipcCallbackProxy));
                }

                /* JADX WARN: Multi-variable type inference failed */
                @Override // io.rong.imlib.IIpcAction
                public void onIpcError(IRongCoreEnum.CoreErrorCode errorCode) {
                    RLog.e(RongCoreClientImpl.TAG, "setTranslationLanguage " + errorCode);
                    if (ipcCallbackProxy.callback != 0) {
                        ((IRongCoreCallback.OperationCallback) ipcCallbackProxy.callback).onFail(IRongCoreEnum.CoreErrorCode.IPC_DISCONNECT);
                        ipcCallbackProxy.callback = null;
                    }
                }
            });
        } else if (operationCallbackAdapter != null) {
            operationCallbackAdapter.onFail(IRongCoreEnum.CoreErrorCode.RC_INVALID_PARAMETER_LANGUAGE);
        }
    }

    @Override // io.rong.imlib.RongCoreClient
    @TrackPoint(tag = FwLog.DataBuriedTag.A_GET_TRANSLATION_LANGUAGE)
    public void getTranslationLanguage(final IRongCoreCallback.ResultCallback<String> callback) {
        final IRongCoreCallback.ResultCallback resultCallbackAdapter = DataBuriedHelper.adapter((IRongCoreCallback.ResultCallback) callback, FwLog.DataBuriedTag.A_GET_TRANSLATION_LANGUAGE, "io.rong.imlib.RongCoreClientImpl", "getTranslationLanguage", (Boolean) false, (Map<String, Object>) new HashMap(), (Boolean) true);
        if (LibParamsVerify.checkInvalid(LibParamsVerify.checkInit(), resultCallbackAdapter) || LibParamsVerify.checkInvalid(LibParamsVerify.checkConnection(), resultCallbackAdapter)) {
            return;
        }
        runOnWorkThreadForIpc(new IIpcAction() { // from class: io.rong.imlib.RongCoreClientImpl.120
            @Override // io.rong.imlib.IIpcAction
            public void onAction(IHandler iHandler) throws Exception {
                iHandler.getPushSetting(IRongCoreEnum.UserSetting.TRANSLATE_LANGUAGE.getValue(), new IStringCallback.Stub() { // from class: io.rong.imlib.RongCoreClientImpl.120.1
                    @Override // io.rong.imlib.IStringCallback
                    public void onComplete(String string) throws RemoteException {
                        resultCallbackAdapter.onCallback(string);
                    }

                    @Override // io.rong.imlib.IStringCallback
                    public void onFailure(int coreErrorCode) throws RemoteException {
                        resultCallbackAdapter.onFail(IRongCoreEnum.CoreErrorCode.valueOf(coreErrorCode));
                    }
                });
            }

            @Override // io.rong.imlib.IIpcAction
            public void onIpcError(IRongCoreEnum.CoreErrorCode errorCode) {
                RLog.e(RongCoreClientImpl.TAG, "getTranslationLanguage " + errorCode);
                IRongCoreCallback.ResultCallback resultCallback = resultCallbackAdapter;
                if (resultCallback != null) {
                    resultCallback.onFail(IRongCoreEnum.CoreErrorCode.IPC_DISCONNECT);
                }
            }
        });
    }

    @Override // io.rong.imlib.RongCoreClient
    @TrackPoint(tag = FwLog.DataBuriedTag.A_SET_AUTO_TRANSLATE_ENABLE)
    public void setAutoTranslateEnable(final boolean enable, final IRongCoreCallback.OperationCallback callback) {
        HashMap map = new HashMap();
        map.put("enable", Boolean.valueOf(enable));
        IRongCoreCallback.OperationCallback operationCallbackAdapter = DataBuriedHelper.adapter(callback, FwLog.DataBuriedTag.A_SET_AUTO_TRANSLATE_ENABLE, "io.rong.imlib.RongCoreClientImpl", "setAutoTranslateEnable", (Boolean) false, (Map<String, Object>) map, (Boolean) true);
        if (LibParamsVerify.checkInvalid(LibParamsVerify.checkInit(), operationCallbackAdapter) || LibParamsVerify.checkInvalid(LibParamsVerify.checkConnection(), operationCallbackAdapter)) {
            return;
        }
        final IpcCallbackProxy ipcCallbackProxy = new IpcCallbackProxy(operationCallbackAdapter);
        runOnWorkThreadForIpc(new IIpcAction() { // from class: io.rong.imlib.RongCoreClientImpl.121
            @Override // io.rong.imlib.IIpcAction
            public void onAction(IHandler iHandler) throws Exception {
                iHandler.setPushSetting(IRongCoreEnum.UserSetting.TRANSLATE_AUTO.getValue(), String.valueOf(enable ? 1 : 0), new IRongCoreCallback.DefaultOperationCallback((IpcCallbackProxy<IRongCoreCallback.OperationCallback>) ipcCallbackProxy));
            }

            /* JADX WARN: Multi-variable type inference failed */
            @Override // io.rong.imlib.IIpcAction
            public void onIpcError(IRongCoreEnum.CoreErrorCode errorCode) {
                RLog.e(RongCoreClientImpl.TAG, "setAutoTranslateEnable " + errorCode);
                if (ipcCallbackProxy.callback != 0) {
                    ((IRongCoreCallback.OperationCallback) ipcCallbackProxy.callback).onFail(IRongCoreEnum.CoreErrorCode.IPC_DISCONNECT);
                    ipcCallbackProxy.callback = null;
                }
            }
        });
    }

    @Override // io.rong.imlib.RongCoreClient
    @TrackPoint(tag = FwLog.DataBuriedTag.A_GET_AUTO_TRANSLATE_ENABLED)
    public void getAutoTranslateEnabled(final IRongCoreCallback.ResultCallback<Boolean> callback) {
        IRongCoreCallback.ResultCallback resultCallbackAdapter = DataBuriedHelper.adapter((IRongCoreCallback.ResultCallback) callback, FwLog.DataBuriedTag.A_GET_AUTO_TRANSLATE_ENABLED, "io.rong.imlib.RongCoreClientImpl", "getAutoTranslateEnabled", (Boolean) false, (Map<String, Object>) new HashMap(), (Boolean) true);
        if (LibParamsVerify.checkInvalid(LibParamsVerify.checkInit(), resultCallbackAdapter) || LibParamsVerify.checkInvalid(LibParamsVerify.checkConnection(), resultCallbackAdapter)) {
            return;
        }
        final IpcCallbackProxy ipcCallbackProxy = new IpcCallbackProxy(resultCallbackAdapter);
        runOnWorkThreadForIpc(new IIpcAction() { // from class: io.rong.imlib.RongCoreClientImpl.122
            @Override // io.rong.imlib.IIpcAction
            public void onAction(IHandler iHandler) throws Exception {
                iHandler.getPushSetting(IRongCoreEnum.UserSetting.TRANSLATE_AUTO.getValue(), new IStringCallback.Stub() { // from class: io.rong.imlib.RongCoreClientImpl.122.1
                    /* JADX WARN: Multi-variable type inference failed */
                    @Override // io.rong.imlib.IStringCallback
                    public void onComplete(String string) throws RemoteException {
                        boolean zEquals = Objects.equals(string, "1");
                        if (ipcCallbackProxy.callback != 0) {
                            ((IRongCoreCallback.ResultCallback) ipcCallbackProxy.callback).onCallback(Boolean.valueOf(zEquals));
                            ipcCallbackProxy.callback = null;
                        }
                    }

                    /* JADX WARN: Multi-variable type inference failed */
                    @Override // io.rong.imlib.IStringCallback
                    public void onFailure(int coreErrorCode) throws RemoteException {
                        if (ipcCallbackProxy.callback != 0) {
                            ((IRongCoreCallback.ResultCallback) ipcCallbackProxy.callback).onFail(IRongCoreEnum.CoreErrorCode.valueOf(coreErrorCode));
                            ipcCallbackProxy.callback = null;
                        }
                    }
                });
            }

            /* JADX WARN: Multi-variable type inference failed */
            @Override // io.rong.imlib.IIpcAction
            public void onIpcError(IRongCoreEnum.CoreErrorCode errorCode) {
                RLog.e(RongCoreClientImpl.TAG, "getAutoTranslateEnabled " + errorCode);
                if (ipcCallbackProxy.callback != 0) {
                    ((IRongCoreCallback.ResultCallback) ipcCallbackProxy.callback).onFail(IRongCoreEnum.CoreErrorCode.IPC_DISCONNECT);
                    ipcCallbackProxy.callback = null;
                }
            }
        });
    }

    @Override // io.rong.imlib.RongCoreClient
    @TrackPoint(tag = FwLog.DataBuriedTag.A_BATCH_SET_CONVERSATION_TRANSLATE_STRATEGY)
    public void batchSetConversationTranslateStrategy(final List<ConversationIdentifier> identifiers, final IRongCoreEnum.TranslateStrategy strategy, final IRongCoreCallback.OperationCallback callback) {
        HashMap map = new HashMap();
        map.put("identifiers", identifiers);
        map.put(DBHelpTool.RecordEntry.COLUMN_NAME_STRATEGY, strategy);
        IRongCoreCallback.OperationCallback operationCallbackAdapter = DataBuriedHelper.adapter(callback, FwLog.DataBuriedTag.A_BATCH_SET_CONVERSATION_TRANSLATE_STRATEGY, "io.rong.imlib.RongCoreClientImpl", "batchSetConversationTranslateStrategy", (Boolean) false, (Map<String, Object>) map, (Boolean) true);
        if (LibParamsVerify.checkInvalid(LibParamsVerify.checkInit(), operationCallbackAdapter) || LibParamsVerify.checkInvalid(LibParamsVerify.checkConnection(), operationCallbackAdapter) || LibParamsVerify.checkInvalid(LibParamsVerify.checkConversationIdentifiersByBatch(identifiers, 20), operationCallbackAdapter)) {
            return;
        }
        Iterator<ConversationIdentifier> it = identifiers.iterator();
        while (it.hasNext()) {
            if (it.next().getType() == Conversation.ConversationType.CHATROOM) {
                if (operationCallbackAdapter != null) {
                    operationCallbackAdapter.onFail(IRongCoreEnum.CoreErrorCode.INVALID_PARAMETER_CONVERSATION_IDENTIFIER_LIST);
                    return;
                }
                return;
            }
        }
        if (strategy != null) {
            final IpcCallbackProxy ipcCallbackProxy = new IpcCallbackProxy(operationCallbackAdapter);
            runOnWorkThreadForIpc(new IIpcAction() { // from class: io.rong.imlib.RongCoreClientImpl.123
                @Override // io.rong.imlib.IIpcAction
                public void onAction(IHandler iHandler) throws Exception {
                    iHandler.batchSetConversationTranslateStrategy(identifiers, strategy.getValue(), new IRongCoreCallback.DefaultOperationCallback((IpcCallbackProxy<IRongCoreCallback.OperationCallback>) ipcCallbackProxy));
                }

                /* JADX WARN: Multi-variable type inference failed */
                @Override // io.rong.imlib.IIpcAction
                public void onIpcError(IRongCoreEnum.CoreErrorCode errorCode) {
                    RLog.e(RongCoreClientImpl.TAG, "batchSetConversationTranslateStrategy " + errorCode);
                    if (ipcCallbackProxy.callback != 0) {
                        ((IRongCoreCallback.OperationCallback) ipcCallbackProxy.callback).onFail(IRongCoreEnum.CoreErrorCode.IPC_DISCONNECT);
                        ipcCallbackProxy.callback = null;
                    }
                }
            });
        } else if (operationCallbackAdapter != null) {
            operationCallbackAdapter.onFail(IRongCoreEnum.CoreErrorCode.INVALID_PARAMETER_TRANSLATE_STRATEGY);
        }
    }

    @Override // io.rong.imlib.RongCoreClient
    public void addTranslationListener(IRongCoreListener.TranslationListener listener) {
        if (listener != null) {
            List<IRongCoreListener.TranslationListener> list = translationListeners;
            if (list.contains(listener)) {
                return;
            }
            list.add(listener);
        }
    }

    @Override // io.rong.imlib.RongCoreClient
    public void removeTranslationListener(IRongCoreListener.TranslationListener listener) {
        translationListeners.remove(listener);
    }

    @Override // io.rong.imlib.RongCoreClient
    public void addUserSettingsListener(IRongCoreListener.UserSettingsListener listener) {
        if (listener != null) {
            List<IRongCoreListener.UserSettingsListener> list = userSettingsListeners;
            if (list.contains(listener)) {
                return;
            }
            list.add(listener);
        }
    }

    @Override // io.rong.imlib.RongCoreClient
    public void removeUserSettingsListener(IRongCoreListener.UserSettingsListener listener) {
        userSettingsListeners.remove(listener);
    }

    @Override // io.rong.imlib.RongCoreClient
    @TrackPoint(tag = FwLog.DataBuriedTag.L_MODIFY_MSG)
    public void modifyMessageWithParams(final ModifyMessageParams params, final IRongCoreCallback.ModifyMessageCallback callback) {
        HashMap map = new HashMap();
        map.put("params", params);
        final IRongCoreCallback.ModifyMessageCallback modifyMessageCallbackAdapter = DataBuriedHelper.adapter(callback, FwLog.DataBuriedTag.L_MODIFY_MSG, "io.rong.imlib.RongCoreClientImpl", "modifyMessageWithParams", (Boolean) false, (Map<String, Object>) map, (Boolean) false);
        final String messageUId = params == null ? null : params.getMessageUId();
        final MessageContent messageContent = params == null ? null : params.getMessageContent();
        if (messageContent == null) {
            if (modifyMessageCallbackAdapter != null) {
                modifyMessageCallbackAdapter.onComplete(IRongCoreEnum.CoreErrorCode.PARAMETER_ERROR, null);
                return;
            }
            return;
        }
        if (messageContent.encode() == null) {
            if (modifyMessageCallbackAdapter != null) {
                modifyMessageCallbackAdapter.onComplete(IRongCoreEnum.CoreErrorCode.RC_INVALID_PARAMETER_MESSAGE_CONTENT, null);
                return;
            }
            return;
        }
        if (TextUtils.isEmpty(messageUId)) {
            RLog.e(TAG, "messageUId is empty!");
            if (modifyMessageCallbackAdapter != null) {
                modifyMessageCallbackAdapter.onComplete(IRongCoreEnum.CoreErrorCode.RC_INVALID_PARAMETER_MESSAGE_UID, null);
                return;
            }
            return;
        }
        IRongCoreEnum.CoreErrorCode coreErrorCodeCheckInit = LibParamsVerify.checkInit();
        if (coreErrorCodeCheckInit != IRongCoreEnum.CoreErrorCode.SUCCESS) {
            if (modifyMessageCallbackAdapter != null) {
                modifyMessageCallbackAdapter.onComplete(coreErrorCodeCheckInit, null);
            }
        } else {
            MessageTag messageTag = (MessageTag) messageContent.getClass().getAnnotation(MessageTag.class);
            final String strValue = messageTag == null ? null : messageTag.value();
            runOnWorkThreadForIpc(new IIpcAction() { // from class: io.rong.imlib.RongCoreClientImpl.124
                @Override // io.rong.imlib.IIpcAction
                public void onAction(IHandler iHandler) throws Exception {
                    iHandler.modifyMessage(messageUId, messageContent.encode(), messageContent.getSearchableWord(), strValue, new IModifyMessageCallback.Stub() { // from class: io.rong.imlib.RongCoreClientImpl.124.1
                        @Override // io.rong.imlib.IModifyMessageCallback
                        public void onComplete(int errorCode, Message message) throws RemoteException {
                            if (modifyMessageCallbackAdapter != null) {
                                modifyMessageCallbackAdapter.onComplete(IRongCoreEnum.CoreErrorCode.valueOf(errorCode), message);
                            }
                        }
                    });
                }

                @Override // io.rong.imlib.IIpcAction
                public void onIpcError(IRongCoreEnum.CoreErrorCode errorCode) {
                    IRongCoreCallback.ModifyMessageCallback modifyMessageCallback = modifyMessageCallbackAdapter;
                    if (modifyMessageCallback != null) {
                        modifyMessageCallback.onComplete(IRongCoreEnum.CoreErrorCode.IPC_DISCONNECT, null);
                    }
                }
            });
        }
    }

    @Override // io.rong.imlib.RongCoreClient
    @TrackPoint(tag = FwLog.DataBuriedTag.L_REFRESH_REFRERENCE_MSG_WITH_PARAMS)
    public void refreshReferenceMessageWithParams(final RefreshReferenceMessageParams params, final IRongCoreCallback.RefreshReferenceMessageCallback callback) {
        HashMap map = new HashMap();
        map.put("params", params);
        final IRongCoreCallback.RefreshReferenceMessageCallback refreshReferenceMessageCallbackAdapter = DataBuriedHelper.adapter(callback, FwLog.DataBuriedTag.L_REFRESH_REFRERENCE_MSG_WITH_PARAMS, "io.rong.imlib.RongCoreClientImpl", "refreshReferenceMessageWithParams", (Boolean) false, (Map<String, Object>) map, (Boolean) false);
        if (params == null) {
            if (refreshReferenceMessageCallbackAdapter != null) {
                refreshReferenceMessageCallbackAdapter.onError(IRongCoreEnum.CoreErrorCode.PARAMETER_ERROR);
                return;
            }
            return;
        }
        if (LibParamsVerify.checkInvalid(LibParamsVerify.checkConversationIdentifier(params.getConversationIdentifier()), refreshReferenceMessageCallbackAdapter)) {
            return;
        }
        if (CollectionUtils.checkNullOrEmptyOrContainsNull(params.getMessageUIds())) {
            if (refreshReferenceMessageCallbackAdapter != null) {
                refreshReferenceMessageCallbackAdapter.onError(IRongCoreEnum.CoreErrorCode.RC_INVALID_PARAMETER_MESSAGE_LIST);
                return;
            }
            return;
        }
        if (params.getMessageUIds().size() > 20) {
            if (refreshReferenceMessageCallbackAdapter != null) {
                refreshReferenceMessageCallbackAdapter.onError(IRongCoreEnum.CoreErrorCode.RC_INVALID_PARAMETER_MESSAGE_LIST);
                return;
            }
            return;
        }
        Iterator<String> it = params.getMessageUIds().iterator();
        while (it.hasNext()) {
            if (TextUtils.isEmpty(it.next())) {
                RLog.e(TAG, "messageUId is empty!");
                if (refreshReferenceMessageCallbackAdapter != null) {
                    refreshReferenceMessageCallbackAdapter.onError(IRongCoreEnum.CoreErrorCode.RC_INVALID_PARAMETER_MESSAGE_UID);
                    return;
                }
                return;
            }
        }
        if (LibParamsVerify.checkInvalid(LibParamsVerify.checkConnection(), refreshReferenceMessageCallbackAdapter)) {
            return;
        }
        runOnWorkThreadForIpc(new IIpcAction() { // from class: io.rong.imlib.RongCoreClientImpl.125
            @Override // io.rong.imlib.IIpcAction
            public void onAction(IHandler iHandler) throws Exception {
                iHandler.refreshReferenceMessageWithParams(params, new IRefreshReferenceMessageCallback.Stub() { // from class: io.rong.imlib.RongCoreClientImpl.125.1
                    @Override // io.rong.imlib.IRefreshReferenceMessageCallback
                    public void onLocalMessageBlock(List<MessageResult> msgList) throws RemoteException {
                        if (refreshReferenceMessageCallbackAdapter != null) {
                            refreshReferenceMessageCallbackAdapter.onLocalMessageBlock(msgList);
                        }
                    }

                    @Override // io.rong.imlib.IRefreshReferenceMessageCallback
                    public void onRemoteMessageBlock(List<MessageResult> msgList) throws RemoteException {
                        if (refreshReferenceMessageCallbackAdapter != null) {
                            refreshReferenceMessageCallbackAdapter.onRemoteMessageBlock(msgList);
                        }
                    }

                    @Override // io.rong.imlib.IRefreshReferenceMessageCallback
                    public void onError(int errorCode) throws RemoteException {
                        if (refreshReferenceMessageCallbackAdapter != null) {
                            refreshReferenceMessageCallbackAdapter.onError(IRongCoreEnum.CoreErrorCode.valueOf(errorCode));
                        }
                    }
                });
            }

            @Override // io.rong.imlib.IIpcAction
            public void onIpcError(IRongCoreEnum.CoreErrorCode errorCode) {
                RLog.e(RongCoreClientImpl.TAG, "getMessagesByUIds onIpcError: " + errorCode);
                IRongCoreCallback.RefreshReferenceMessageCallback refreshReferenceMessageCallback = refreshReferenceMessageCallbackAdapter;
                if (refreshReferenceMessageCallback != null) {
                    refreshReferenceMessageCallback.onError(IRongCoreEnum.CoreErrorCode.IPC_DISCONNECT);
                }
            }
        });
    }

    @Override // io.rong.imlib.RongCoreClient
    public boolean addMessageModifiedListener(IRongCoreListener.MessageModifiedListener listener) {
        if (listener == null) {
            return false;
        }
        List<IRongCoreListener.MessageModifiedListener> list = messageModifiedListeners;
        if (list.contains(listener)) {
            return false;
        }
        return list.add(listener);
    }

    @Override // io.rong.imlib.RongCoreClient
    public void removeMessageModifiedListener(IRongCoreListener.MessageModifiedListener listener) {
        messageModifiedListeners.remove(listener);
    }

    @Override // io.rong.imlib.RongCoreClient
    @TrackPoint(tag = FwLog.DataBuriedTag.A_SAVE_EDIT_MSG_DRAFT)
    public void saveEditedMessageDraft(final EditedMessageDraft draft, final ConversationIdentifier identifier, final IRongCoreCallback.OperationCallback callback) {
        HashMap map = new HashMap();
        map.put("draft", draft);
        map.put("identifier", identifier);
        IRongCoreCallback.OperationCallback operationCallbackAdapter = DataBuriedHelper.adapter(callback, FwLog.DataBuriedTag.A_SAVE_EDIT_MSG_DRAFT, "io.rong.imlib.RongCoreClientImpl", "saveEditedMessageDraft", (Boolean) false, (Map<String, Object>) map, (Boolean) false);
        if (LibParamsVerify.checkInvalid(LibParamsVerify.checkInit(), operationCallbackAdapter)) {
            return;
        }
        if ((draft == null || TextUtils.isEmpty(draft.getMessageUId())) && operationCallbackAdapter != null) {
            operationCallbackAdapter.onError(IRongCoreEnum.CoreErrorCode.RC_INVALID_PARAMETER_MESSAGE_UID);
            return;
        }
        if (LibParamsVerify.checkInvalid(LibParamsVerify.checkConversationIdentifier(identifier), operationCallbackAdapter)) {
            return;
        }
        if (!Conversation.ConversationType.PRIVATE.equals(identifier.getType()) && !Conversation.ConversationType.GROUP.equals(identifier.getType()) && !Conversation.ConversationType.ULTRA_GROUP.equals(identifier.getType())) {
            if (operationCallbackAdapter != null) {
                operationCallbackAdapter.onFail(IRongCoreEnum.CoreErrorCode.RC_INVALID_PARAMETER_CONVERSATION_TYPE);
            }
        } else {
            if (LibParamsVerify.checkInvalid(LibParamsVerify.checkConnection(), operationCallbackAdapter)) {
                return;
            }
            final IpcCallbackProxy ipcCallbackProxy = new IpcCallbackProxy(operationCallbackAdapter);
            runOnWorkThreadForIpc(new IIpcAction() { // from class: io.rong.imlib.RongCoreClientImpl.126
                @Override // io.rong.imlib.IIpcAction
                public void onAction(IHandler iHandler) throws Exception {
                    iHandler.saveEditedMessageDraft(draft, identifier, new IRongCoreCallback.DefaultOperationCallback((IpcCallbackProxy<IRongCoreCallback.OperationCallback>) ipcCallbackProxy));
                }

                /* JADX WARN: Multi-variable type inference failed */
                @Override // io.rong.imlib.IIpcAction
                public void onIpcError(IRongCoreEnum.CoreErrorCode errorCode) {
                    RLog.e(RongCoreClientImpl.TAG, "saveEditedMessageDraft " + errorCode);
                    if (ipcCallbackProxy.callback != 0) {
                        ((IRongCoreCallback.OperationCallback) ipcCallbackProxy.callback).onFail(IRongCoreEnum.CoreErrorCode.IPC_DISCONNECT);
                        ipcCallbackProxy.callback = null;
                    }
                }
            });
        }
    }

    @Override // io.rong.imlib.RongCoreClient
    @TrackPoint(tag = FwLog.DataBuriedTag.A_GET_EDIT_MSG_DRAFT)
    public void getEditedMessageDraft(final ConversationIdentifier identifier, final IRongCoreCallback.ResultCallback<EditedMessageDraft> callback) {
        HashMap map = new HashMap();
        map.put("identifier", identifier);
        final IRongCoreCallback.ResultCallback resultCallbackAdapter = DataBuriedHelper.adapter((IRongCoreCallback.ResultCallback) callback, FwLog.DataBuriedTag.A_GET_EDIT_MSG_DRAFT, "io.rong.imlib.RongCoreClientImpl", "getEditedMessageDraft", (Boolean) false, (Map<String, Object>) map, (Boolean) false);
        if (LibParamsVerify.checkInvalid(LibParamsVerify.checkInit(), resultCallbackAdapter) || LibParamsVerify.checkInvalid(LibParamsVerify.checkConversationIdentifier(identifier), resultCallbackAdapter)) {
            return;
        }
        if (Conversation.ConversationType.PRIVATE.equals(identifier.getType()) || Conversation.ConversationType.GROUP.equals(identifier.getType()) || Conversation.ConversationType.ULTRA_GROUP.equals(identifier.getType())) {
            if (LibParamsVerify.checkInvalid(LibParamsVerify.checkConnection(), resultCallbackAdapter)) {
                return;
            }
            runOnWorkThreadForIpc(new IIpcAction() { // from class: io.rong.imlib.RongCoreClientImpl.127
                @Override // io.rong.imlib.IIpcAction
                public void onAction(IHandler iHandler) throws Exception {
                    iHandler.getEditedMessageDraft(identifier, new ChannelClientImpl.ResultCallback(resultCallbackAdapter));
                }

                @Override // io.rong.imlib.IIpcAction
                public void onIpcError(IRongCoreEnum.CoreErrorCode errorCode) {
                    RLog.e(RongCoreClientImpl.TAG, "getEditedMessageDraft" + errorCode);
                    IRongCoreCallback.ResultCallback resultCallback = resultCallbackAdapter;
                    if (resultCallback != null) {
                        resultCallback.onFail(IRongCoreEnum.CoreErrorCode.IPC_DISCONNECT);
                    }
                }
            });
        } else if (resultCallbackAdapter != null) {
            resultCallbackAdapter.onFail(IRongCoreEnum.CoreErrorCode.RC_INVALID_PARAMETER_CONVERSATION_TYPE);
        }
    }

    @Override // io.rong.imlib.RongCoreClient
    @TrackPoint(tag = FwLog.DataBuriedTag.A_CLEAR_EDIT_MSG_DRAFT)
    public void clearEditedMessageDraft(final ConversationIdentifier identifier, final IRongCoreCallback.OperationCallback callback) {
        HashMap map = new HashMap();
        map.put("identifier", identifier);
        IRongCoreCallback.OperationCallback operationCallbackAdapter = DataBuriedHelper.adapter(callback, FwLog.DataBuriedTag.A_CLEAR_EDIT_MSG_DRAFT, "io.rong.imlib.RongCoreClientImpl", "clearEditedMessageDraft", (Boolean) false, (Map<String, Object>) map, (Boolean) false);
        if (LibParamsVerify.checkInvalid(LibParamsVerify.checkInit(), operationCallbackAdapter) || LibParamsVerify.checkInvalid(LibParamsVerify.checkConversationIdentifier(identifier), operationCallbackAdapter)) {
            return;
        }
        if (!Conversation.ConversationType.PRIVATE.equals(identifier.getType()) && !Conversation.ConversationType.GROUP.equals(identifier.getType()) && !Conversation.ConversationType.ULTRA_GROUP.equals(identifier.getType())) {
            if (operationCallbackAdapter != null) {
                operationCallbackAdapter.onFail(IRongCoreEnum.CoreErrorCode.RC_INVALID_PARAMETER_CONVERSATION_TYPE);
            }
        } else {
            if (LibParamsVerify.checkInvalid(LibParamsVerify.checkConnection(), operationCallbackAdapter)) {
                return;
            }
            final IpcCallbackProxy ipcCallbackProxy = new IpcCallbackProxy(operationCallbackAdapter);
            runOnWorkThreadForIpc(new IIpcAction() { // from class: io.rong.imlib.RongCoreClientImpl.128
                @Override // io.rong.imlib.IIpcAction
                public void onAction(IHandler iHandler) throws Exception {
                    iHandler.clearEditedMessageDraft(identifier, new IRongCoreCallback.DefaultOperationCallback((IpcCallbackProxy<IRongCoreCallback.OperationCallback>) ipcCallbackProxy));
                }

                /* JADX WARN: Multi-variable type inference failed */
                @Override // io.rong.imlib.IIpcAction
                public void onIpcError(IRongCoreEnum.CoreErrorCode errorCode) {
                    RLog.e(RongCoreClientImpl.TAG, "clearEditedMessageDraft " + errorCode);
                    if (ipcCallbackProxy.callback != 0) {
                        ((IRongCoreCallback.OperationCallback) ipcCallbackProxy.callback).onFail(IRongCoreEnum.CoreErrorCode.IPC_DISCONNECT);
                        ipcCallbackProxy.callback = null;
                    }
                }
            });
        }
    }

    @Override // io.rong.imlib.RongCoreClient
    @TrackPoint(tag = FwLog.DataBuriedTag.A_GET_SUBSCRIBE_USERS_ONLINE_STATUS)
    public void getSubscribeUsersOnlineStatus(final List<String> userIds, final IRongCoreCallback.ResultCallback<List<SubscribeUserOnlineStatus>> callback) {
        HashMap map = new HashMap();
        map.put("userIds", userIds);
        IRongCoreCallback.ResultCallback<List<SubscribeUserOnlineStatus>> resultCallbackAdapter = DataBuriedHelper.adapter((IRongCoreCallback.ResultCallback) callback, FwLog.DataBuriedTag.A_GET_SUBSCRIBE_USERS_ONLINE_STATUS, "io.rong.imlib.RongCoreClientImpl", "getSubscribeUsersOnlineStatus", (Boolean) false, (Map<String, Object>) map, (Boolean) false);
        if (LibParamsVerify.checkInvalid(LibParamsVerify.checkInit(), resultCallbackAdapter)) {
            return;
        }
        LibManagerProvider.getInstance().getUserManager().getSubscribeUsersOnlineStatus(userIds, resultCallbackAdapter);
    }

    SlowTaskConfig getSlowTaskConfig() {
        try {
            if (this.provider.getService() == null) {
                return null;
            }
            return this.provider.getService().getSlowTaskConfig();
        } catch (RemoteException e) {
            RLog.e(TAG, e.getMessage());
            return null;
        }
    }

    protected void runOnWorkThreadForIpc(final IIpcAction action) {
        ExecutorFactory.getInstance().getWorkExecutor().execute(new Runnable() { // from class: io.rong.imlib.RongCoreClientImpl.129
            @Override // java.lang.Runnable
            public void run() {
                RongCoreClientImpl.this.runOnCurrentThreadForIpc(action);
            }
        });
    }

    protected void runOnWorkThreadOnly(final Runnable runnable) {
        if (runnable == null) {
            return;
        }
        ExecutorFactory.getInstance().getWorkExecutor().execute(new Runnable() { // from class: io.rong.imlib.RongCoreClientImpl.130
            @Override // java.lang.Runnable
            public void run() {
                Runnable runnable2 = runnable;
                if (runnable2 != null) {
                    runnable2.run();
                }
            }
        });
    }

    protected void runOnCurrentThreadForIpc(final IIpcAction action) {
        ServiceProvider serviceProvider = this.provider;
        if (serviceProvider != null) {
            serviceProvider.getOption().ifSome(new NullObjectAction<IHandler>() { // from class: io.rong.imlib.RongCoreClientImpl.132
                @Override // io.rong.common.utils.function.NullObjectAction
                public void doSomeAction(IHandler iHandler) {
                    IIpcAction iIpcAction = action;
                    if (iIpcAction != null) {
                        try {
                            iIpcAction.onAction(iHandler);
                        } catch (Exception e) {
                            onError(e);
                        }
                    }
                }

                @Override // io.rong.common.utils.function.NullObjectAction
                public void onError(Exception e) {
                    IIpcAction iIpcAction = action;
                    if (iIpcAction != null) {
                        iIpcAction.onIpcError(IRongCoreEnum.CoreErrorCode.IPC_DISCONNECT);
                    }
                }
            }).ifNone(new Action0() { // from class: io.rong.imlib.RongCoreClientImpl.131
                @Override // io.rong.common.utils.function.Action0
                public void call() {
                    IIpcAction iIpcAction = action;
                    if (iIpcAction != null) {
                        iIpcAction.onIpcError(IRongCoreEnum.CoreErrorCode.IPC_DISCONNECT);
                    }
                }
            });
        } else if (action != null) {
            action.onIpcError(IRongCoreEnum.CoreErrorCode.IPC_DISCONNECT);
        }
    }

    @Override // io.rong.imlib.RongCoreClient
    public String getMinioOSSAddr() {
        if (isPrivateSDK() && this.provider.getService() != null) {
            try {
                return this.provider.getService().getMinioOSSAddr();
            } catch (Exception e) {
                RLog.e(TAG, "getVideoLimitTime", e);
            }
        }
        return null;
    }

    protected void runOnUiThreadSafety(Runnable runnable) {
        ExecutorFactory.runOnMainThreadSafety(runnable);
    }

    /* JADX WARN: Multi-variable type inference failed */
    MessageTagInfo getMessageTagInfo(MessageContent messageContent) {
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

    private void handleReadReceiptV4Message(Message message, ReadReceiptV4Message content) {
        if (message.getConversationType().equals(Conversation.ConversationType.PRIVATE)) {
            processPrivateReadReceiptV4Message(message, content);
        } else if (message.getConversationType().equals(Conversation.ConversationType.GROUP)) {
            processGroupReadReceiptV4Message(message, content);
        }
    }

    private void processPrivateReadReceiptV4Message(Message message, ReadReceiptV4Message content) {
        ((ChannelClientImpl) ChannelClient.getInstance()).updateMessageReceiptStatus(message.getConversationType(), message.getTargetId(), message.getChannelId(), content.getReadTime(), null);
        IRongCoreListener.ReadReceiptV4Listener readReceiptV4Listener = this.sReadReceiptV4Listener;
        if (readReceiptV4Listener != null) {
            readReceiptV4Listener.onPrivateMessageReceiptResponse(message.getConversationType(), message.getTargetId(), message.getChannelId(), content.getReadTime());
        }
    }

    private void processGroupReadReceiptV4Message(Message message, ReadReceiptV4Message content) {
        String messageUId = content.getMessageUId();
        int readCount = content.getReadCount();
        int totalCount = content.getTotalCount();
        if (TextUtils.isEmpty(messageUId)) {
            return;
        }
        try {
            Message messageByUid = this.provider.getService().getMessageByUid(messageUId);
            if (messageByUid != null) {
                ReadReceiptInfoV4 readReceiptInfoV4 = messageByUid.getReadReceiptInfoV4();
                if (readReceiptInfoV4 == null) {
                    readReceiptInfoV4 = new ReadReceiptInfoV4();
                }
                readReceiptInfoV4.setReadCount(readCount);
                readReceiptInfoV4.setTotalCount(totalCount);
                if (readReceiptInfoV4.getRespondUserIdList() == null) {
                    readReceiptInfoV4.setRespondUserIdList(new ArrayList());
                }
                this.provider.getService().updateReadReceiptRequestInfo(messageUId, readReceiptInfoV4.toJSON().toString());
                IRongCoreListener.ReadReceiptV4Listener readReceiptV4Listener = this.sReadReceiptV4Listener;
                if (readReceiptV4Listener != null) {
                    readReceiptV4Listener.onGroupMessageReceiptResponse(message.getConversationType(), message.getTargetId(), message.getChannelId(), messageUId, readCount, totalCount);
                }
            }
        } catch (Exception e) {
            RLog.e(TAG, "#handleCmdMessages", e);
        }
    }

    @Override // io.rong.imlib.RongCoreClient
    public IRongCoreEnum.CoreErrorCode removeDatabase(String userId) {
        IRongCoreEnum.CoreErrorCode removeDbErrorCode = getRemoveDbErrorCode(this.mContext, this.mAppKey, userId);
        if (!IRongCoreEnum.CoreErrorCode.SUCCESS.equals(removeDbErrorCode)) {
            return removeDbErrorCode;
        }
        ArrayList<String> dbPathList = getDbPathList("/data/data/" + this.mContext.getPackageName() + "/files/" + this.mAppKey + "/" + userId + "/", LibStorageUtils.DB_STORAGE);
        if (dbPathList == null || dbPathList.size() == 0) {
            return IRongCoreEnum.CoreErrorCode.SUCCESS;
        }
        Iterator<String> it = dbPathList.iterator();
        while (it.hasNext()) {
            if (!new File(it.next()).delete()) {
                RLog.e(TAG, "removeDatabase delete file failed.");
            }
        }
        return IRongCoreEnum.CoreErrorCode.SUCCESS;
    }

    private IRongCoreEnum.CoreErrorCode getRemoveDbErrorCode(Context context, String appKey, String userId) {
        if (TextUtils.isEmpty(appKey) || context == null) {
            return IRongCoreEnum.CoreErrorCode.BIZ_ERROR_CLIENT_NOT_INIT;
        }
        if (TextUtils.isEmpty(userId)) {
            return IRongCoreEnum.CoreErrorCode.RC_INVALID_PARAMETER_USER_ID;
        }
        if (SingletonHolder.sInstance.mConnectionStatus.equals(IRongCoreListener.ConnectionStatusListener.ConnectionStatus.CONNECTING) || SingletonHolder.sInstance.mConnectionStatus.equals(IRongCoreListener.ConnectionStatusListener.ConnectionStatus.SUSPEND) || SingletonHolder.sInstance.mConnectionStatus.equals(IRongCoreListener.ConnectionStatusListener.ConnectionStatus.CONNECTED) || SingletonHolder.sInstance.mConnectionStatus.equals(IRongCoreListener.ConnectionStatusListener.ConnectionStatus.NETWORK_UNAVAILABLE)) {
            return IRongCoreEnum.CoreErrorCode.DATABASE_REMOVE_FAILED;
        }
        return IRongCoreEnum.CoreErrorCode.SUCCESS;
    }

    private ArrayList<String> getDbPathList(String fileAbsolutePath, String name) {
        ArrayList<String> arrayList = new ArrayList<>();
        File file = new File(fileAbsolutePath);
        if (!file.exists()) {
            return null;
        }
        File[] fileArrListFiles = file.listFiles();
        for (int i = 0; i < fileArrListFiles.length; i++) {
            if (!fileArrListFiles[i].isDirectory()) {
                String name2 = fileArrListFiles[i].getName();
                if (name2.contains(name)) {
                    arrayList.add(fileAbsolutePath + name2);
                }
            }
        }
        return arrayList;
    }

    private void updateMessageNeedReceiptValue(Message message, MessageTagInfo msgTag) {
        if (message.isNeedReceipt()) {
            if (message.getConversationType() != Conversation.ConversationType.PRIVATE && message.getConversationType() != Conversation.ConversationType.GROUP) {
                message.setNeedReceipt(false);
                return;
            }
            if (msgTag != null && (msgTag.flag() == 0 || msgTag.flag() == 16)) {
                message.setNeedReceipt(false);
            } else {
                if (message.getDirectedUserIds() == null || message.getDirectedUserIds().isEmpty()) {
                    return;
                }
                message.setNeedReceipt(false);
            }
        }
    }

    private class RongUncaughtExceptionHandler implements Thread.UncaughtExceptionHandler {
        private final Thread.UncaughtExceptionHandler defaultExceptionHandler = Thread.getDefaultUncaughtExceptionHandler();

        public RongUncaughtExceptionHandler() {
        }

        @Override // java.lang.Thread.UncaughtExceptionHandler
        public void uncaughtException(Thread t, Throwable e) {
            Thread.UncaughtExceptionHandler uncaughtExceptionHandler;
            if (!RongCoreClientImpl.isHandlingException) {
                try {
                    boolean unused = RongCoreClientImpl.isHandlingException = true;
                    String string = e.toString();
                    if (!TextUtils.isEmpty(string) && string.contains(":")) {
                        string = string.substring(0, string.indexOf(":"));
                    }
                    FwLog.write(1, 0, FwLog.LogTag.L_CRASH_MAIN_TRB_F.getTag(), "stacks|reason|env", FwLog.stackToString(e), string, CrashDetails.getIMCrashData(RongCoreClientImpl.this.mContext, e.toString()));
                    uncaughtExceptionHandler = this.defaultExceptionHandler;
                } catch (Throwable th) {
                    try {
                        RLog.e("RongCoreClient", "Error in uncaughtException handler", th);
                    } finally {
                        Thread.UncaughtExceptionHandler uncaughtExceptionHandler2 = this.defaultExceptionHandler;
                        if (uncaughtExceptionHandler2 != null) {
                            uncaughtExceptionHandler2.uncaughtException(t, e);
                        }
                        boolean unused2 = RongCoreClientImpl.isHandlingException = false;
                    }
                }
                if (uncaughtExceptionHandler != null) {
                }
                return;
            }
            Thread.UncaughtExceptionHandler uncaughtExceptionHandler3 = this.defaultExceptionHandler;
            if (uncaughtExceptionHandler3 != null) {
                uncaughtExceptionHandler3.uncaughtException(t, e);
            }
        }
    }
}
