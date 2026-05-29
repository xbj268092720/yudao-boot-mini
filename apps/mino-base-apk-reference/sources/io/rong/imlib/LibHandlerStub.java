package io.rong.imlib;

import android.content.Context;
import android.os.RemoteException;
import android.os.SystemClock;
import android.text.TextUtils;
import com.alipay.blueshield.ITrustedSignatureModule;
import com.alipay.sdk.m.u0.b;
import io.rong.common.FileUtils;
import io.rong.common.fwlog.FwLog;
import io.rong.common.rlog.RLog;
import io.rong.common.utils.function.Action1;
import io.rong.imlib.IBooleanCallback;
import io.rong.imlib.IExamineCallback;
import io.rong.imlib.IGetMessageReaderV4Callback;
import io.rong.imlib.IHandler;
import io.rong.imlib.IIntegerCallback;
import io.rong.imlib.IModifyMessageCallback;
import io.rong.imlib.IOperationCallback;
import io.rong.imlib.IOperationCallbackEx;
import io.rong.imlib.IPageResultCallback;
import io.rong.imlib.IProgressExResultCallback;
import io.rong.imlib.IProgressResultCallback;
import io.rong.imlib.IRefreshReferenceMessageCallback;
import io.rong.imlib.IResultCallback;
import io.rong.imlib.IRongCoreEnum;
import io.rong.imlib.ISendReadReceiptMessageCallback;
import io.rong.imlib.IStringCallback;
import io.rong.imlib.ISubscribeEventCallback;
import io.rong.imlib.IUpdateUserProfileCallback;
import io.rong.imlib.NativeClient;
import io.rong.imlib.NativeObject;
import io.rong.imlib.cloudcontroller.CloudController;
import io.rong.imlib.filetransfer.CancelCallback;
import io.rong.imlib.filetransfer.FtConst;
import io.rong.imlib.filetransfer.download.MediaDownloadEngine;
import io.rong.imlib.filetransfer.upload.MediaUploadAuthorInfo;
import io.rong.imlib.filetransfer.upload.MediaUploadEngine;
import io.rong.imlib.httpdns.HttpDnsCompletion;
import io.rong.imlib.httpdns.RongHttpDns;
import io.rong.imlib.httpdns.RongHttpDnsResult;
import io.rong.imlib.model.ChangedChannelInfo;
import io.rong.imlib.model.ChangedUserGroupInfo;
import io.rong.imlib.model.ClearMessageOption;
import io.rong.imlib.model.ConnectOption;
import io.rong.imlib.model.Conversation;
import io.rong.imlib.model.ConversationIdentifier;
import io.rong.imlib.model.ConversationStatus;
import io.rong.imlib.model.ConversationTopOption;
import io.rong.imlib.model.ConversationsContainingRobotsOption;
import io.rong.imlib.model.CustomMessageInfo;
import io.rong.imlib.model.EditedMessageDraft;
import io.rong.imlib.model.GetGroupMembersOption;
import io.rong.imlib.model.GroupInfo;
import io.rong.imlib.model.GroupMessageDeliverUser;
import io.rong.imlib.model.GroupMessageReader;
import io.rong.imlib.model.InitOption;
import io.rong.imlib.model.Message;
import io.rong.imlib.model.MessageContent;
import io.rong.imlib.model.MessageDigestInfo;
import io.rong.imlib.model.MessageIdentifier;
import io.rong.imlib.model.MessageResult;
import io.rong.imlib.model.PagingQueryOption;
import io.rong.imlib.model.QuitGroupConfig;
import io.rong.imlib.model.RCIMProxy;
import io.rong.imlib.model.ReadReceiptUsersOption;
import io.rong.imlib.model.RecallMsgInfo;
import io.rong.imlib.model.RemoteHistoryMsgOption;
import io.rong.imlib.model.RemoteModelWrap;
import io.rong.imlib.model.RongListWrap;
import io.rong.imlib.model.SendMessageOption;
import io.rong.imlib.model.SubscribeEvent;
import io.rong.imlib.model.SubscribeEventRequest;
import io.rong.imlib.model.TagInfo;
import io.rong.imlib.model.TranslateMessagesParams;
import io.rong.imlib.model.TranslateTextsParams;
import io.rong.imlib.model.TranslationInfo;
import io.rong.imlib.model.UltraGroupChannelChangeInfo;
import io.rong.imlib.model.UltraGroupChannelChangeTypeInfo;
import io.rong.imlib.model.UltraGroupChannelDisbandedInfo;
import io.rong.imlib.model.UltraGroupChannelUserKickedInfo;
import io.rong.imlib.model.UltraGroupTypingStatusInfo;
import io.rong.imlib.model.UserProfile;
import io.rong.imlib.navigation.NavigationCacheHelper;
import io.rong.imlib.navigation.NavigationClient;
import io.rong.imlib.navigation.NavigationObserver;
import io.rong.imlib.navigation.SlowTaskConfig;
import io.rong.imlib.params.ConversationBatchDeletionParams;
import io.rong.imlib.params.ConversationListOption;
import io.rong.imlib.params.ConversationTypeFilter;
import io.rong.imlib.params.GetUnreadMentionMeConversationListParams;
import io.rong.imlib.params.RefreshReferenceMessageParams;
import io.rong.imlib.params.SearchMessageParams;
import io.rong.imlib.params.StreamMessageRequestParams;
import io.rong.imlib.proxy.IMProxyManager;
import io.rong.imlib.stats.QAStatisticsHelper;
import io.rong.imlib.stats.StatsDataManager;
import io.rong.message.RecallNotificationMessage;
import io.rong.rtlog.upload.RtLogUploadManager;
import java.io.PrintWriter;
import java.io.StringWriter;
import java.net.ProtocolException;
import java.util.ArrayList;
import java.util.Arrays;
import java.util.Collections;
import java.util.HashMap;
import java.util.Iterator;
import java.util.List;
import java.util.Map;
import org.json.JSONException;
import org.json.JSONObject;

/* loaded from: classes2.dex */
public class LibHandlerStub extends IHandler.Stub {
    private static final int MAX_SIZE_OF_PAGE = 10;
    private static final String TAG = "LibHandlerStub";
    private static final int ULTRA_GROUP_CHANGE_TYPE_DELETE = 1;
    private static final int ULTRA_GROUP_CHANGE_TYPE_TO_PRIVATE = 2;
    private static final int ULTRA_GROUP_CHANGE_TYPE_TO_PUBLIC = 3;
    private static final int ULTRA_GROUP_CHANGE_TYPE_UNKNOWN = 0;
    private static final int ULTRA_GROUP_CHANGE_TYPE_USER_JOINED = 4;
    private static final int ULTRA_GROUP_CHANGE_TYPE_USER_LEFT = 5;
    private static final int ULTRA_GROUP_CHANGE_TYPE_USER_NOT_IN = 6;
    private final NativeClient mClient;
    private final Context mContext;

    public LibHandlerStub(Context context, String appKey, String deviceId, RCConfiguration configuration, String soDir, int pingTimeout, boolean isBackupDb, boolean isSingleProcess) {
        this.mContext = context;
        NativeClient nativeClient = NativeClient.getInstance();
        this.mClient = nativeClient;
        nativeClient.init(context, appKey, deviceId, configuration, soDir, isBackupDb, isSingleProcess);
        HeartBeatManager.getInstance().setFirstPingTimeout(pingTimeout);
    }

    @Override // io.rong.imlib.IHandler
    public void initAppendixModule() {
        this.mClient.initAppendixModule();
    }

    @Override // io.rong.imlib.IHandler
    public void connect(ConnectOption option, boolean isReconnect, boolean inForeground, int rsn, final IConnectStringCallback callback) {
        this.mClient.connect(option, isReconnect, inForeground, rsn, new NativeClient.IConnectResultCallback<String>() { // from class: io.rong.imlib.LibHandlerStub.1
            @Override // io.rong.imlib.NativeClient.IConnectResultCallback
            public void OnDatabaseOpened(int code, boolean recreate) {
                IConnectStringCallback iConnectStringCallback = callback;
                if (iConnectStringCallback != null) {
                    try {
                        iConnectStringCallback.OnDatabaseOpened(code, recreate);
                    } catch (Exception e) {
                        LibHandlerStub.handleRemoteException(e);
                    }
                }
            }

            @Override // io.rong.imlib.NativeClient.IResultCallback
            public void onSuccess(final String userId) {
                if (callback != null) {
                    HeartBeatManager.getInstance().scheduleHeartbeat(LibHandlerStub.this.mContext);
                    try {
                        callback.onComplete(userId);
                    } catch (Exception e) {
                        LibHandlerStub.handleRemoteException(e);
                    }
                }
            }

            @Override // io.rong.imlib.NativeClient.IResultCallback
            public void onError(final int code) {
                HeartBeatManager.getInstance().removeHeartbeatFromAM(LibHandlerStub.this.mContext);
                IConnectStringCallback iConnectStringCallback = callback;
                if (iConnectStringCallback != null) {
                    try {
                        iConnectStringCallback.onFailure(code);
                    } catch (Exception e) {
                        LibHandlerStub.handleRemoteException(e);
                    }
                }
            }
        });
    }

    @Override // io.rong.imlib.IHandler
    public void disconnect(boolean isReceivePush, final IOperationCallback callback) {
        this.mClient.disconnect(isReceivePush, new NativeClient.OperationCallback() { // from class: io.rong.imlib.LibHandlerStub.2
            @Override // io.rong.imlib.NativeClient.OperationCallback
            public void onSuccess() {
                IOperationCallback iOperationCallback = callback;
                if (iOperationCallback != null) {
                    try {
                        iOperationCallback.onComplete();
                    } catch (Exception e) {
                        LibHandlerStub.handleRemoteException(e);
                    }
                }
            }

            @Override // io.rong.imlib.NativeClient.OperationCallback
            public void onError(int code) {
                IOperationCallback iOperationCallback = callback;
                if (iOperationCallback != null) {
                    try {
                        iOperationCallback.onFailure(code);
                    } catch (Exception e) {
                        LibHandlerStub.handleRemoteException(e);
                    }
                }
            }
        });
    }

    /* JADX WARN: Multi-variable type inference failed */
    @Override // io.rong.imlib.IHandler
    public void registerMessageType(String className) {
        try {
            this.mClient.registerMessageType((Class<? extends MessageContent>) Class.forName(className));
        } catch (Exception e) {
            FwLog.write(2, 0, FwLog.LogTag.L_REGTYPE_E.getTag(), "msg_type|stacks", className, Arrays.toString(e.getStackTrace()));
            StringWriter stringWriter = new StringWriter();
            e.printStackTrace(new PrintWriter(stringWriter));
            RLog.e(TAG, "registerMessageType Exception :\n" + stringWriter.toString());
        }
    }

    @Override // io.rong.imlib.IHandler
    public void registerMessageTypes(List<String> classNameList) throws NoSuchMethodException, SecurityException, RemoteException {
        if (classNameList == null || classNameList.size() == 0) {
            return;
        }
        ArrayList arrayList = new ArrayList();
        ArrayList arrayList2 = new ArrayList();
        Iterator<String> it = classNameList.iterator();
        while (it.hasNext()) {
            addMessageTypes(it.next(), arrayList, arrayList2);
        }
        if (!arrayList2.isEmpty()) {
            Iterator<String> it2 = arrayList2.iterator();
            while (it2.hasNext()) {
                addMessageTypes(it2.next(), arrayList, null);
            }
        }
        this.mClient.registerMessageType(arrayList);
    }

    @Override // io.rong.imlib.IHandler
    public void registerMessageTypeByCustomMessageInfos(List<CustomMessageInfo> list) throws RemoteException {
        this.mClient.registerCustomMessageType(list);
    }

    /* JADX WARN: Multi-variable type inference failed */
    private void addMessageTypes(String className, List<Class<? extends MessageContent>> classList, List<String> failedClassList) {
        try {
            classList.add(Class.forName(className));
        } catch (Exception e) {
            if (failedClassList != null) {
                failedClassList.add(className);
            }
            FwLog.write(2, 0, FwLog.LogTag.L_REGTYPE_E.getTag(), "msg_type|stacks", className, Arrays.toString(e.getStackTrace()));
            StringWriter stringWriter = new StringWriter();
            e.printStackTrace(new PrintWriter(stringWriter));
            RLog.e(TAG, "registerMessageTypeList Exception :\n" + stringWriter);
        }
    }

    @Override // io.rong.imlib.IHandler
    public void getTotalUnreadCount(String channelId, boolean containBlocked, final IIntegerCallback callback) {
        final long jElapsedRealtime = SystemClock.elapsedRealtime();
        final String currentMethodName = StatsDataManager.getInstance().getCurrentMethodName(getClass(), new Object() { // from class: io.rong.imlib.LibHandlerStub.3
        }.getClass().getEnclosingMethod());
        this.mClient.getTotalUnreadCount(channelId, containBlocked, new IIntegerCallback.Stub() { // from class: io.rong.imlib.LibHandlerStub.4
            @Override // io.rong.imlib.IIntegerCallback
            public void onComplete(int result) throws RemoteException {
                IIntegerCallback iIntegerCallback = callback;
                if (iIntegerCallback != null) {
                    iIntegerCallback.onComplete(result);
                }
                StatsDataManager.getInstance().recordMethodCall(true, currentMethodName, (int) (SystemClock.elapsedRealtime() - jElapsedRealtime));
            }

            @Override // io.rong.imlib.IIntegerCallback
            public void onFailure(int coreErrorCode) throws RemoteException {
                IIntegerCallback iIntegerCallback = callback;
                if (iIntegerCallback != null) {
                    iIntegerCallback.onFailure(coreErrorCode);
                }
                StatsDataManager.getInstance().recordMethodCall(false, currentMethodName, (int) (SystemClock.elapsedRealtime() - jElapsedRealtime));
            }
        });
    }

    @Override // io.rong.imlib.IHandler
    public void getUnreadCountByConversation(Conversation[] conversations, final IIntegerCallback callback) {
        final long jElapsedRealtime = SystemClock.elapsedRealtime();
        final String currentMethodName = StatsDataManager.getInstance().getCurrentMethodName(getClass(), new Object() { // from class: io.rong.imlib.LibHandlerStub.5
        }.getClass().getEnclosingMethod());
        this.mClient.getTotalUnreadCount(conversations, new IIntegerCallback.Stub() { // from class: io.rong.imlib.LibHandlerStub.6
            @Override // io.rong.imlib.IIntegerCallback
            public void onComplete(int result) throws RemoteException {
                IIntegerCallback iIntegerCallback = callback;
                if (iIntegerCallback != null) {
                    iIntegerCallback.onComplete(result);
                }
                StatsDataManager.getInstance().recordMethodCall(true, currentMethodName, (int) (SystemClock.elapsedRealtime() - jElapsedRealtime));
            }

            @Override // io.rong.imlib.IIntegerCallback
            public void onFailure(int coreErrorCode) throws RemoteException {
                IIntegerCallback iIntegerCallback = callback;
                if (iIntegerCallback != null) {
                    iIntegerCallback.onFailure(coreErrorCode);
                }
                StatsDataManager.getInstance().recordMethodCall(false, currentMethodName, (int) (SystemClock.elapsedRealtime() - jElapsedRealtime));
            }
        });
    }

    @Override // io.rong.imlib.IHandler
    public void getUnreadCount(String channelId, int[] types, final IIntegerCallback callback) {
        if (types == null || types.length == 0) {
            try {
                callback.onFailure(IRongCoreEnum.CoreErrorCode.RC_INVALID_PARAMETER_CONVERSATION_TYPE.getValue());
                return;
            } catch (RemoteException e) {
                handleRemoteException(e);
                return;
            }
        }
        final long jElapsedRealtime = SystemClock.elapsedRealtime();
        final String currentMethodName = StatsDataManager.getInstance().getCurrentMethodName(getClass(), new Object() { // from class: io.rong.imlib.LibHandlerStub.7
        }.getClass().getEnclosingMethod());
        Conversation.ConversationType[] conversationTypeArr = new Conversation.ConversationType[types.length];
        for (int i = 0; i < types.length; i++) {
            conversationTypeArr[i] = Conversation.ConversationType.setValue(types[i]);
        }
        this.mClient.getUnreadCount(channelId, conversationTypeArr, new IIntegerCallback.Stub() { // from class: io.rong.imlib.LibHandlerStub.8
            @Override // io.rong.imlib.IIntegerCallback
            public void onComplete(int result) throws RemoteException {
                IIntegerCallback iIntegerCallback = callback;
                if (iIntegerCallback != null) {
                    iIntegerCallback.onComplete(result);
                }
                StatsDataManager.getInstance().recordMethodCall(true, currentMethodName, (int) (SystemClock.elapsedRealtime() - jElapsedRealtime));
            }

            @Override // io.rong.imlib.IIntegerCallback
            public void onFailure(int coreErrorCode) throws RemoteException {
                IIntegerCallback iIntegerCallback = callback;
                if (iIntegerCallback != null) {
                    iIntegerCallback.onFailure(coreErrorCode);
                }
                StatsDataManager.getInstance().recordMethodCall(false, currentMethodName, (int) (SystemClock.elapsedRealtime() - jElapsedRealtime));
            }
        });
    }

    @Override // io.rong.imlib.IHandler
    public void getUnreadCountWithDND(String channelId, int[] types, boolean withDND, final IIntegerCallback callback) {
        if (types == null || types.length == 0) {
            try {
                callback.onFailure(IRongCoreEnum.CoreErrorCode.RC_INVALID_PARAMETER_CONVERSATION_TYPE.getValue());
                return;
            } catch (RemoteException e) {
                handleRemoteException(e);
                return;
            }
        }
        final long jElapsedRealtime = SystemClock.elapsedRealtime();
        final String currentMethodName = StatsDataManager.getInstance().getCurrentMethodName(getClass(), new Object() { // from class: io.rong.imlib.LibHandlerStub.9
        }.getClass().getEnclosingMethod());
        Conversation.ConversationType[] conversationTypeArr = new Conversation.ConversationType[types.length];
        for (int i = 0; i < types.length; i++) {
            conversationTypeArr[i] = Conversation.ConversationType.setValue(types[i]);
        }
        this.mClient.getUnreadCount(channelId, withDND, conversationTypeArr, new IIntegerCallback.Stub() { // from class: io.rong.imlib.LibHandlerStub.10
            @Override // io.rong.imlib.IIntegerCallback
            public void onComplete(int result) throws RemoteException {
                IIntegerCallback iIntegerCallback = callback;
                if (iIntegerCallback != null) {
                    iIntegerCallback.onComplete(result);
                }
                StatsDataManager.getInstance().recordMethodCall(true, currentMethodName, (int) (SystemClock.elapsedRealtime() - jElapsedRealtime));
            }

            @Override // io.rong.imlib.IIntegerCallback
            public void onFailure(int coreErrorCode) throws RemoteException {
                IIntegerCallback iIntegerCallback = callback;
                if (iIntegerCallback != null) {
                    iIntegerCallback.onFailure(coreErrorCode);
                }
                StatsDataManager.getInstance().recordMethodCall(false, currentMethodName, (int) (SystemClock.elapsedRealtime() - jElapsedRealtime));
            }
        });
    }

    @Override // io.rong.imlib.IHandler
    public void getUnreadCountById(int type, String id, String channelId, final IIntegerCallback callback) {
        Conversation.ConversationType value = Conversation.ConversationType.setValue(type);
        if (value == null || id == null) {
            try {
                callback.onFailure(IRongCoreEnum.CoreErrorCode.RC_INVALID_PARAMETER_CONVERSATION_TYPE.getValue());
                return;
            } catch (RemoteException e) {
                handleRemoteException(e);
                return;
            }
        }
        final long jElapsedRealtime = SystemClock.elapsedRealtime();
        final String currentMethodName = StatsDataManager.getInstance().getCurrentMethodName(getClass(), new Object() { // from class: io.rong.imlib.LibHandlerStub.11
        }.getClass().getEnclosingMethod());
        this.mClient.getUnreadCount(value, id, channelId, new IIntegerCallback.Stub() { // from class: io.rong.imlib.LibHandlerStub.12
            @Override // io.rong.imlib.IIntegerCallback
            public void onComplete(int result) throws RemoteException {
                IIntegerCallback iIntegerCallback = callback;
                if (iIntegerCallback != null) {
                    iIntegerCallback.onComplete(result);
                }
                StatsDataManager.getInstance().recordMethodCall(true, currentMethodName, (int) (SystemClock.elapsedRealtime() - jElapsedRealtime));
            }

            @Override // io.rong.imlib.IIntegerCallback
            public void onFailure(int coreErrorCode) throws RemoteException {
                IIntegerCallback iIntegerCallback = callback;
                if (iIntegerCallback != null) {
                    iIntegerCallback.onFailure(coreErrorCode);
                }
                StatsDataManager.getInstance().recordMethodCall(false, currentMethodName, (int) (SystemClock.elapsedRealtime() - jElapsedRealtime));
            }
        });
    }

    @Override // io.rong.imlib.IHandler
    public void getMessageCount(int type, String id, String channelId, final IIntegerCallback callback) {
        Conversation.ConversationType value = Conversation.ConversationType.setValue(type);
        if (value == null || id == null) {
            try {
                callback.onFailure(IRongCoreEnum.CoreErrorCode.RC_INVALID_PARAMETER_CONVERSATION_TYPE.getValue());
                return;
            } catch (RemoteException e) {
                handleRemoteException(e);
                return;
            }
        }
        final long jElapsedRealtime = SystemClock.elapsedRealtime();
        final String currentMethodName = StatsDataManager.getInstance().getCurrentMethodName(getClass(), new Object() { // from class: io.rong.imlib.LibHandlerStub.13
        }.getClass().getEnclosingMethod());
        this.mClient.getMessageCount(value, id, channelId, new IIntegerCallback.Stub() { // from class: io.rong.imlib.LibHandlerStub.14
            @Override // io.rong.imlib.IIntegerCallback
            public void onComplete(int result) throws RemoteException {
                IIntegerCallback iIntegerCallback = callback;
                if (iIntegerCallback != null) {
                    iIntegerCallback.onComplete(result);
                }
                StatsDataManager.getInstance().recordMethodCall(true, currentMethodName, (int) (SystemClock.elapsedRealtime() - jElapsedRealtime));
            }

            @Override // io.rong.imlib.IIntegerCallback
            public void onFailure(int coreErrorCode) throws RemoteException {
                IIntegerCallback iIntegerCallback = callback;
                if (iIntegerCallback != null) {
                    iIntegerCallback.onFailure(coreErrorCode);
                }
                StatsDataManager.getInstance().recordMethodCall(false, currentMethodName, (int) (SystemClock.elapsedRealtime() - jElapsedRealtime));
            }
        });
    }

    @Override // io.rong.imlib.IHandler
    public void setOnReceiveMessageListener(final OnReceiveMessageListener listener) {
        if (listener == null) {
            return;
        }
        this.mClient.setOnReceiveMessageListener(new NativeClient.OnReceiveMessageListener() { // from class: io.rong.imlib.LibHandlerStub.15
            @Override // io.rong.imlib.NativeClient.OnReceiveMessageListener
            public void onReceived(Message message, int left, boolean offline, boolean hasMsg, int cmdLeft) {
                try {
                    listener.onReceived(message, left, offline, hasMsg, cmdLeft);
                } catch (Exception e) {
                    RLog.e(LibHandlerStub.TAG, e.toString());
                }
            }

            @Override // io.rong.imlib.NativeClient.OnReceiveMessageListener
            public void onOfflineMessageSyncCompleted() {
                try {
                    listener.onOfflineMessageSyncCompleted();
                } catch (Exception e) {
                    RLog.e(LibHandlerStub.TAG, e.toString());
                }
            }
        });
    }

    @Override // io.rong.imlib.IHandler
    public void setConnectionStatusListener(final IConnectionStatusListener listener) {
        this.mClient.setConnectionStatusListener(new NativeClient.ICodeListener() { // from class: io.rong.imlib.LibHandlerStub.16
            @Override // io.rong.imlib.NativeClient.ICodeListener
            public void onChanged(int status) {
                RLog.d(LibHandlerStub.TAG, "[connect] onChanged status:" + status);
                HeartBeatManager.getInstance().onConnectionStatusChange(LibHandlerStub.this.mContext, status);
                StatsDataManager.getInstance().onConnectionStatusChange(status);
                QAStatisticsHelper.INSTANCE.notifyImDisconnected(status);
                IConnectionStatusListener iConnectionStatusListener = listener;
                if (iConnectionStatusListener != null) {
                    try {
                        iConnectionStatusListener.onChanged(status);
                    } catch (Exception e) {
                        LibHandlerStub.handleRemoteException(e);
                    }
                }
            }
        });
    }

    @Override // io.rong.imlib.IHandler
    public void initIPCEnviroment(ConnectOption option, int status) {
        this.mClient.initIPCEnviroment(option, status);
    }

    @Override // io.rong.imlib.IHandler
    public void getMessage(int messageId, final IResultCallback callback) {
        final long jElapsedRealtime = SystemClock.elapsedRealtime();
        final String currentMethodName = StatsDataManager.getInstance().getCurrentMethodName(getClass(), new Object() { // from class: io.rong.imlib.LibHandlerStub.17
        }.getClass().getEnclosingMethod());
        this.mClient.getMessage(messageId, new IResultCallback.Stub() { // from class: io.rong.imlib.LibHandlerStub.18
            @Override // io.rong.imlib.IResultCallback
            public void onComplete(RemoteModelWrap model) throws RemoteException {
                IResultCallback iResultCallback = callback;
                if (iResultCallback != null) {
                    iResultCallback.onComplete(model);
                }
                StatsDataManager.getInstance().recordMethodCall(true, currentMethodName, (int) (SystemClock.elapsedRealtime() - jElapsedRealtime));
            }

            @Override // io.rong.imlib.IResultCallback
            public void onFailure(int coreErrorCode) throws RemoteException {
                IResultCallback iResultCallback = callback;
                if (iResultCallback != null) {
                    iResultCallback.onFailure(coreErrorCode);
                }
                StatsDataManager.getInstance().recordMethodCall(false, currentMethodName, (int) (SystemClock.elapsedRealtime() - jElapsedRealtime));
            }
        });
    }

    @Override // io.rong.imlib.IHandler
    public Message insertSettingMessage(Message message) {
        return insertSettingMessageWithUid(message, "");
    }

    /* JADX INFO: Access modifiers changed from: private */
    public Message insertSettingMessageWithUid(Message message, String uid) throws JSONException {
        boolean z;
        long jElapsedRealtime = SystemClock.elapsedRealtime();
        String currentMethodName = StatsDataManager.getInstance().getCurrentMethodName(getClass(), Object.class.getEnclosingMethod());
        try {
            message = this.mClient.insertSettingMessage(message, uid);
            z = true;
        } catch (RuntimeException e) {
            handleRuntimeException(e);
            message.setMessageId(-1);
            z = false;
        }
        StatsDataManager.getInstance().recordMethodCall(z, currentMethodName, (int) (SystemClock.elapsedRealtime() - jElapsedRealtime));
        return message;
    }

    @Override // io.rong.imlib.IHandler
    public void sendMessageOption(final Message message, final String pushContent, final String pushData, final SendMessageOption option, final ISendMessageCallback callback) throws RemoteException {
        final long jElapsedRealtime = SystemClock.elapsedRealtime();
        final String currentMethodName = StatsDataManager.getInstance().getCurrentMethodName(getClass(), new Object() { // from class: io.rong.imlib.LibHandlerStub.19
        }.getClass().getEnclosingMethod());
        this.mClient.sendMessageOption(message, pushContent, pushData, option, null, new NativeClient.ISendMessageCallback<Message>() { // from class: io.rong.imlib.LibHandlerStub.20
            @Override // io.rong.imlib.NativeClient.ISendMessageCallback
            public void onAttached(final Message message2) {
                ISendMessageCallback iSendMessageCallback = callback;
                if (iSendMessageCallback != null) {
                    try {
                        iSendMessageCallback.onAttached(message2);
                    } catch (Exception e) {
                        LibHandlerStub.handleRemoteException(e);
                    }
                }
            }

            @Override // io.rong.imlib.NativeClient.ISendMessageCallback
            public void onSuccess(final Message message2) {
                boolean z;
                ISendMessageCallback iSendMessageCallback = callback;
                if (iSendMessageCallback != null) {
                    try {
                        iSendMessageCallback.onSuccess(message2);
                        z = true;
                    } catch (Exception e) {
                        LibHandlerStub.handleRemoteException(e);
                        z = false;
                    }
                } else {
                    z = true;
                }
                StatsDataManager.getInstance().recordMethodCall(z, currentMethodName, (int) (SystemClock.elapsedRealtime() - jElapsedRealtime));
            }

            @Override // io.rong.imlib.NativeClient.ISendMessageCallback
            public void onError(final Message message2, final int code) {
                ISendMessageCallback iSendMessageCallback = callback;
                if (iSendMessageCallback != null) {
                    try {
                        iSendMessageCallback.onError(message2, code);
                    } catch (Exception e) {
                        LibHandlerStub.handleRemoteException(e);
                    }
                }
                StatsDataManager.getInstance().recordMethodCall(false, currentMethodName, (int) (SystemClock.elapsedRealtime() - jElapsedRealtime));
            }
        });
    }

    @Override // io.rong.imlib.IHandler
    public void sendDirectionalMessage(Message message, String pushContent, String pushData, String[] userIds, final ISendMessageCallback callback) {
        sendDirectionalMessageOption(message, pushContent, pushData, userIds, null, callback);
    }

    @Override // io.rong.imlib.IHandler
    public void sendDirectionalMessageOption(final Message message, final String pushContent, final String pushData, final String[] userIds, final SendMessageOption option, final ISendMessageCallback callback) {
        final long jElapsedRealtime = SystemClock.elapsedRealtime();
        final String currentMethodName = StatsDataManager.getInstance().getCurrentMethodName(getClass(), new Object() { // from class: io.rong.imlib.LibHandlerStub.21
        }.getClass().getEnclosingMethod());
        this.mClient.sendMessageOption(message, pushContent, pushData, option, userIds, new NativeClient.ISendMessageCallback<Message>() { // from class: io.rong.imlib.LibHandlerStub.22
            @Override // io.rong.imlib.NativeClient.ISendMessageCallback
            public void onAttached(final Message message2) {
                ISendMessageCallback iSendMessageCallback = callback;
                if (iSendMessageCallback != null) {
                    try {
                        iSendMessageCallback.onAttached(message2);
                    } catch (Exception e) {
                        LibHandlerStub.handleRemoteException(e);
                    }
                }
            }

            @Override // io.rong.imlib.NativeClient.ISendMessageCallback
            public void onSuccess(final Message message2) {
                boolean z;
                ISendMessageCallback iSendMessageCallback = callback;
                if (iSendMessageCallback != null) {
                    try {
                        iSendMessageCallback.onSuccess(message2);
                        z = true;
                    } catch (Exception e) {
                        LibHandlerStub.handleRemoteException(e);
                        z = false;
                    }
                } else {
                    z = true;
                }
                StatsDataManager.getInstance().recordMethodCall(z, currentMethodName, (int) (SystemClock.elapsedRealtime() - jElapsedRealtime));
            }

            @Override // io.rong.imlib.NativeClient.ISendMessageCallback
            public void onError(final Message message2, final int code) {
                ISendMessageCallback iSendMessageCallback = callback;
                if (iSendMessageCallback != null) {
                    try {
                        iSendMessageCallback.onError(message2, code);
                    } catch (Exception e) {
                        LibHandlerStub.handleRemoteException(e);
                    }
                }
                StatsDataManager.getInstance().recordMethodCall(false, currentMethodName, (int) (SystemClock.elapsedRealtime() - jElapsedRealtime));
            }
        });
    }

    @Override // io.rong.imlib.IHandler
    public void sendMediaMessage(final Message message, final String pushContent, final String pushData, final ISendMediaMessageCallback sendMediaMessageCallback) {
        this.mClient.sendMediaMessage(message, pushContent, pushData, new NativeClient.ISendMediaMessageCallback<Message>() { // from class: io.rong.imlib.LibHandlerStub.23
            @Override // io.rong.imlib.NativeClient.ISendMediaMessageCallback
            public void onAttached(Message message2) {
                ISendMediaMessageCallback iSendMediaMessageCallback = sendMediaMessageCallback;
                if (iSendMediaMessageCallback != null) {
                    try {
                        iSendMediaMessageCallback.onAttached(message2);
                    } catch (Exception e) {
                        LibHandlerStub.handleRemoteException(e);
                    }
                }
            }

            @Override // io.rong.imlib.NativeClient.ISendMediaMessageCallback
            public void onSuccess(Message message2) {
                ISendMediaMessageCallback iSendMediaMessageCallback = sendMediaMessageCallback;
                if (iSendMediaMessageCallback != null) {
                    try {
                        iSendMediaMessageCallback.onSuccess(message2);
                    } catch (Exception e) {
                        LibHandlerStub.handleRemoteException(e);
                    }
                }
            }

            @Override // io.rong.imlib.NativeClient.ISendMediaMessageCallback
            public void onProgress(Message message2, int progress) {
                ISendMediaMessageCallback iSendMediaMessageCallback = sendMediaMessageCallback;
                if (iSendMediaMessageCallback != null) {
                    try {
                        iSendMediaMessageCallback.onProgress(message2, progress);
                    } catch (Exception e) {
                        LibHandlerStub.handleRemoteException(e);
                    }
                }
            }

            @Override // io.rong.imlib.NativeClient.ISendMediaMessageCallback
            public void onError(Message message2, int code) {
                ISendMediaMessageCallback iSendMediaMessageCallback = sendMediaMessageCallback;
                if (iSendMediaMessageCallback != null) {
                    try {
                        iSendMediaMessageCallback.onError(message2, code);
                    } catch (Exception e) {
                        LibHandlerStub.handleRemoteException(e);
                    }
                }
            }

            @Override // io.rong.imlib.NativeClient.ISendMediaMessageCallback
            public void onCanceled(Message message2) {
                ISendMediaMessageCallback iSendMediaMessageCallback = sendMediaMessageCallback;
                if (iSendMediaMessageCallback != null) {
                    try {
                        iSendMediaMessageCallback.onCanceled(message2);
                    } catch (Exception e) {
                        LibHandlerStub.handleRemoteException(e);
                    }
                }
            }
        });
    }

    @Override // io.rong.imlib.IHandler
    public void sendMediaMessageOption(Message message, String pushContent, String pushData, SendMessageOption option, final ISendMediaMessageCallback sendMediaMessageCallback) throws RemoteException {
        this.mClient.sendMediaMessage(message, pushContent, pushData, option, new NativeClient.ISendMediaMessageCallback<Message>() { // from class: io.rong.imlib.LibHandlerStub.24
            @Override // io.rong.imlib.NativeClient.ISendMediaMessageCallback
            public void onAttached(Message message2) {
                ISendMediaMessageCallback iSendMediaMessageCallback = sendMediaMessageCallback;
                if (iSendMediaMessageCallback != null) {
                    try {
                        iSendMediaMessageCallback.onAttached(message2);
                    } catch (Exception e) {
                        LibHandlerStub.handleRemoteException(e);
                    }
                }
            }

            @Override // io.rong.imlib.NativeClient.ISendMediaMessageCallback
            public void onSuccess(Message message2) {
                ISendMediaMessageCallback iSendMediaMessageCallback = sendMediaMessageCallback;
                if (iSendMediaMessageCallback != null) {
                    try {
                        iSendMediaMessageCallback.onSuccess(message2);
                    } catch (Exception e) {
                        LibHandlerStub.handleRemoteException(e);
                    }
                }
            }

            @Override // io.rong.imlib.NativeClient.ISendMediaMessageCallback
            public void onProgress(Message message2, int progress) {
                ISendMediaMessageCallback iSendMediaMessageCallback = sendMediaMessageCallback;
                if (iSendMediaMessageCallback != null) {
                    try {
                        iSendMediaMessageCallback.onProgress(message2, progress);
                    } catch (Exception e) {
                        LibHandlerStub.handleRemoteException(e);
                    }
                }
            }

            @Override // io.rong.imlib.NativeClient.ISendMediaMessageCallback
            public void onError(Message message2, int code) {
                ISendMediaMessageCallback iSendMediaMessageCallback = sendMediaMessageCallback;
                if (iSendMediaMessageCallback != null) {
                    try {
                        iSendMediaMessageCallback.onError(message2, code);
                    } catch (Exception e) {
                        LibHandlerStub.handleRemoteException(e);
                    }
                }
            }

            @Override // io.rong.imlib.NativeClient.ISendMediaMessageCallback
            public void onCanceled(Message message2) {
                ISendMediaMessageCallback iSendMediaMessageCallback = sendMediaMessageCallback;
                if (iSendMediaMessageCallback != null) {
                    try {
                        iSendMediaMessageCallback.onCanceled(message2);
                    } catch (Exception e) {
                        LibHandlerStub.handleRemoteException(e);
                    }
                }
            }
        });
    }

    @Override // io.rong.imlib.IHandler
    public void sendDirectionalMediaMessage(final Message message, final String[] userIds, final String pushContent, final String pushData, final ISendMediaMessageCallback sendMediaMessageCallback) {
        this.mClient.sendMediaMessage(message, userIds, pushContent, pushData, new NativeClient.ISendMediaMessageCallback<Message>() { // from class: io.rong.imlib.LibHandlerStub.25
            @Override // io.rong.imlib.NativeClient.ISendMediaMessageCallback
            public void onAttached(Message message2) {
                try {
                    ISendMediaMessageCallback iSendMediaMessageCallback = sendMediaMessageCallback;
                    if (iSendMediaMessageCallback != null) {
                        iSendMediaMessageCallback.onAttached(message2);
                    }
                } catch (Exception e) {
                    LibHandlerStub.handleRemoteException(e);
                }
            }

            @Override // io.rong.imlib.NativeClient.ISendMediaMessageCallback
            public void onSuccess(Message message2) {
                try {
                    ISendMediaMessageCallback iSendMediaMessageCallback = sendMediaMessageCallback;
                    if (iSendMediaMessageCallback != null) {
                        iSendMediaMessageCallback.onSuccess(message2);
                    }
                } catch (Exception e) {
                    LibHandlerStub.handleRemoteException(e);
                }
            }

            @Override // io.rong.imlib.NativeClient.ISendMediaMessageCallback
            public void onProgress(Message message2, int progress) {
                try {
                    ISendMediaMessageCallback iSendMediaMessageCallback = sendMediaMessageCallback;
                    if (iSendMediaMessageCallback != null) {
                        iSendMediaMessageCallback.onProgress(message2, progress);
                    }
                } catch (Exception e) {
                    LibHandlerStub.handleRemoteException(e);
                }
            }

            @Override // io.rong.imlib.NativeClient.ISendMediaMessageCallback
            public void onError(Message message2, int code) {
                try {
                    ISendMediaMessageCallback iSendMediaMessageCallback = sendMediaMessageCallback;
                    if (iSendMediaMessageCallback != null) {
                        iSendMediaMessageCallback.onError(message2, code);
                    }
                } catch (Exception e) {
                    LibHandlerStub.handleRemoteException(e);
                }
            }

            @Override // io.rong.imlib.NativeClient.ISendMediaMessageCallback
            public void onCanceled(Message message2) {
                try {
                    ISendMediaMessageCallback iSendMediaMessageCallback = sendMediaMessageCallback;
                    if (iSendMediaMessageCallback != null) {
                        iSendMediaMessageCallback.onCanceled(message2);
                    }
                } catch (Exception e) {
                    LibHandlerStub.handleRemoteException(e);
                }
            }
        });
    }

    @Override // io.rong.imlib.IHandler
    public void getNewestMessages(Conversation conversation, int count, final IProgressResultCallback callback) {
        final long jElapsedRealtime = SystemClock.elapsedRealtime();
        final String currentMethodName = StatsDataManager.getInstance().getCurrentMethodName(getClass(), new Object() { // from class: io.rong.imlib.LibHandlerStub.26
        }.getClass().getEnclosingMethod());
        this.mClient.getLatestMessages(conversation.getConversationType(), conversation.getTargetId(), conversation.getChannelId(), count, new IProgressResultCallback.Stub() { // from class: io.rong.imlib.LibHandlerStub.27
            @Override // io.rong.imlib.IProgressResultCallback
            public void onNext(List model) throws RemoteException {
                IProgressResultCallback iProgressResultCallback = callback;
                if (iProgressResultCallback != null) {
                    iProgressResultCallback.onNext(model);
                }
            }

            @Override // io.rong.imlib.IProgressResultCallback
            public void onComplete() throws RemoteException {
                IProgressResultCallback iProgressResultCallback = callback;
                if (iProgressResultCallback != null) {
                    iProgressResultCallback.onComplete();
                }
                StatsDataManager.getInstance().recordMethodCall(true, currentMethodName, (int) (SystemClock.elapsedRealtime() - jElapsedRealtime));
            }

            @Override // io.rong.imlib.IProgressResultCallback
            public void onFailure(int coreErrorCode) throws RemoteException {
                IProgressResultCallback iProgressResultCallback = callback;
                if (iProgressResultCallback != null) {
                    iProgressResultCallback.onFailure(coreErrorCode);
                }
                StatsDataManager.getInstance().recordMethodCall(false, currentMethodName, (int) (SystemClock.elapsedRealtime() - jElapsedRealtime));
            }
        });
    }

    @Override // io.rong.imlib.IHandler
    public void getOlderMessages(Conversation conversation, long flagId, int count, final IProgressResultCallback callback) {
        final long jElapsedRealtime = SystemClock.elapsedRealtime();
        final String currentMethodName = StatsDataManager.getInstance().getCurrentMethodName(getClass(), new Object() { // from class: io.rong.imlib.LibHandlerStub.28
        }.getClass().getEnclosingMethod());
        this.mClient.getHistoryMessages(conversation.getConversationType(), conversation.getTargetId(), conversation.getChannelId(), flagId, count, new IProgressResultCallback.Stub() { // from class: io.rong.imlib.LibHandlerStub.29
            @Override // io.rong.imlib.IProgressResultCallback
            public void onNext(List model) throws RemoteException {
                IProgressResultCallback iProgressResultCallback = callback;
                if (iProgressResultCallback != null) {
                    iProgressResultCallback.onNext(model);
                }
            }

            @Override // io.rong.imlib.IProgressResultCallback
            public void onComplete() throws RemoteException {
                IProgressResultCallback iProgressResultCallback = callback;
                if (iProgressResultCallback != null) {
                    iProgressResultCallback.onComplete();
                }
                StatsDataManager.getInstance().recordMethodCall(true, currentMethodName, (int) (SystemClock.elapsedRealtime() - jElapsedRealtime));
            }

            @Override // io.rong.imlib.IProgressResultCallback
            public void onFailure(int coreErrorCode) throws RemoteException {
                IProgressResultCallback iProgressResultCallback = callback;
                if (iProgressResultCallback != null) {
                    iProgressResultCallback.onFailure(coreErrorCode);
                }
                StatsDataManager.getInstance().recordMethodCall(false, currentMethodName, (int) (SystemClock.elapsedRealtime() - jElapsedRealtime));
            }
        });
    }

    @Override // io.rong.imlib.IHandler
    public void getRemoteHistoryMessages(final Conversation conversation, final long dataTime, final int count, final IResultCallbackEx callback) {
        final long jElapsedRealtime = SystemClock.elapsedRealtime();
        final String currentMethodName = StatsDataManager.getInstance().getCurrentMethodName(getClass(), new Object() { // from class: io.rong.imlib.LibHandlerStub.30
        }.getClass().getEnclosingMethod());
        this.mClient.getRemoteHistoryMessages(conversation.getConversationType(), conversation.getTargetId(), conversation.getChannelId(), dataTime, count, new NativeClient.IRemoteMessageResultCallback<List<Message>, Long, Boolean>() { // from class: io.rong.imlib.LibHandlerStub.31
            @Override // io.rong.imlib.NativeClient.IRemoteMessageResultCallback
            public void onSuccess(List<Message> messages, Long timestamp, Boolean hasMsg) {
                boolean z;
                if (callback != null) {
                    z = false;
                    if (messages != null) {
                        try {
                            if (messages.size() == 0) {
                                callback.onNext(null, timestamp.longValue(), hasMsg.booleanValue());
                                callback.onComplete();
                                z = true;
                            } else {
                                int i = 0;
                                while (true) {
                                    int i2 = i * 10;
                                    if (i2 >= messages.size()) {
                                        break;
                                    }
                                    i++;
                                    callback.onNext(new RemoteModelWrap(RongListWrap.obtain(messages.subList(i2, Math.min(messages.size(), i * 10)), Message.class)), timestamp.longValue(), hasMsg.booleanValue());
                                }
                                callback.onComplete();
                                z = true;
                            }
                        } catch (Exception e) {
                            LibHandlerStub.handleRemoteException(e);
                        }
                    } else {
                        callback.onNext(null, timestamp.longValue(), hasMsg.booleanValue());
                        callback.onComplete();
                        z = true;
                    }
                } else {
                    z = true;
                }
                StatsDataManager.getInstance().recordMethodCall(z, currentMethodName, (int) (SystemClock.elapsedRealtime() - jElapsedRealtime));
            }

            @Override // io.rong.imlib.NativeClient.IRemoteMessageResultCallback
            public void onError(int code) {
                IResultCallbackEx iResultCallbackEx = callback;
                if (iResultCallbackEx != null) {
                    try {
                        iResultCallbackEx.onFailure(code);
                    } catch (Exception e) {
                        LibHandlerStub.handleRemoteException(e);
                    }
                }
                StatsDataManager.getInstance().recordMethodCall(false, currentMethodName, (int) (SystemClock.elapsedRealtime() - jElapsedRealtime));
            }
        });
    }

    @Override // io.rong.imlib.IHandler
    public void getRemoteHistoryMessagesOption(final Conversation conversation, final RemoteHistoryMsgOption remoteHistoryMsgOption, final IResultCallbackEx callback) throws RemoteException {
        final long jElapsedRealtime = SystemClock.elapsedRealtime();
        final String currentMethodName = StatsDataManager.getInstance().getCurrentMethodName(getClass(), new Object() { // from class: io.rong.imlib.LibHandlerStub.32
        }.getClass().getEnclosingMethod());
        this.mClient.getRemoteHistoryMessages(conversation.getConversationType(), conversation.getTargetId(), conversation.getChannelId(), remoteHistoryMsgOption, new NativeClient.IRemoteMessageResultCallback<List<Message>, Long, Boolean>() { // from class: io.rong.imlib.LibHandlerStub.33
            @Override // io.rong.imlib.NativeClient.IRemoteMessageResultCallback
            public void onSuccess(List<Message> messages, Long timestamp, Boolean hasMsg) {
                boolean z;
                if (callback != null) {
                    z = false;
                    if (messages != null) {
                        try {
                            if (messages.size() == 0) {
                                callback.onNext(null, timestamp.longValue(), hasMsg.booleanValue());
                                callback.onComplete();
                                callback.onComplete();
                                z = true;
                            } else {
                                int i = 0;
                                while (true) {
                                    int i2 = i * 10;
                                    if (i2 >= messages.size()) {
                                        break;
                                    }
                                    i++;
                                    callback.onNext(new RemoteModelWrap(RongListWrap.obtain(messages.subList(i2, Math.min(messages.size(), i * 10)), Message.class)), timestamp.longValue(), hasMsg.booleanValue());
                                }
                                callback.onComplete();
                                z = true;
                            }
                        } catch (Exception e) {
                            LibHandlerStub.handleRemoteException(e);
                        }
                    } else {
                        callback.onNext(null, timestamp.longValue(), hasMsg.booleanValue());
                        callback.onComplete();
                        callback.onComplete();
                        z = true;
                    }
                } else {
                    z = true;
                }
                StatsDataManager.getInstance().recordMethodCall(z, currentMethodName, (int) (SystemClock.elapsedRealtime() - jElapsedRealtime));
            }

            @Override // io.rong.imlib.NativeClient.IRemoteMessageResultCallback
            public void onError(int code) {
                IResultCallbackEx iResultCallbackEx = callback;
                if (iResultCallbackEx != null) {
                    try {
                        iResultCallbackEx.onFailure(code);
                    } catch (Exception e) {
                        LibHandlerStub.handleRemoteException(e);
                    }
                }
                StatsDataManager.getInstance().recordMethodCall(false, currentMethodName, (int) (SystemClock.elapsedRealtime() - jElapsedRealtime));
            }
        });
    }

    @Override // io.rong.imlib.IHandler
    public void cleanRemoteHistoryMessages(final Conversation conversation, final long recordTime, final IOperationCallback callback) {
        final long jElapsedRealtime = SystemClock.elapsedRealtime();
        final String currentMethodName = StatsDataManager.getInstance().getCurrentMethodName(getClass(), new Object() { // from class: io.rong.imlib.LibHandlerStub.34
        }.getClass().getEnclosingMethod());
        this.mClient.cleanRemoteHistoryMessages(conversation.getConversationType(), conversation.getTargetId(), conversation.getChannelId(), recordTime, new NativeClient.OperationCallback() { // from class: io.rong.imlib.LibHandlerStub.35
            @Override // io.rong.imlib.NativeClient.OperationCallback
            public void onSuccess() {
                boolean z;
                IOperationCallback iOperationCallback = callback;
                if (iOperationCallback != null) {
                    try {
                        iOperationCallback.onComplete();
                        z = true;
                    } catch (Exception e) {
                        LibHandlerStub.handleRemoteException(e);
                        z = false;
                    }
                } else {
                    z = true;
                }
                StatsDataManager.getInstance().recordMethodCall(z, currentMethodName, (int) (SystemClock.elapsedRealtime() - jElapsedRealtime));
            }

            @Override // io.rong.imlib.NativeClient.OperationCallback
            public void onError(int code) {
                IOperationCallback iOperationCallback = callback;
                if (iOperationCallback != null) {
                    try {
                        iOperationCallback.onFailure(code);
                    } catch (Exception e) {
                        LibHandlerStub.handleRemoteException(e);
                    }
                }
                StatsDataManager.getInstance().recordMethodCall(false, currentMethodName, (int) (SystemClock.elapsedRealtime() - jElapsedRealtime));
            }
        });
    }

    @Override // io.rong.imlib.IHandler
    public void cleanHistoryMessages(Conversation conversation, long recordTime, final IOperationCallback callback) {
        final long jElapsedRealtime = SystemClock.elapsedRealtime();
        final String currentMethodName = StatsDataManager.getInstance().getCurrentMethodName(getClass(), new Object() { // from class: io.rong.imlib.LibHandlerStub.36
        }.getClass().getEnclosingMethod());
        this.mClient.cleanHistoryMessages(conversation.getConversationType(), conversation.getTargetId(), conversation.getChannelId(), recordTime, new NativeClient.OperationCallback() { // from class: io.rong.imlib.LibHandlerStub.37
            @Override // io.rong.imlib.NativeClient.OperationCallback
            public void onSuccess() {
                boolean z;
                IOperationCallback iOperationCallback = callback;
                if (iOperationCallback != null) {
                    try {
                        iOperationCallback.onComplete();
                        z = true;
                    } catch (Exception e) {
                        LibHandlerStub.handleRemoteException(e);
                        z = false;
                    }
                } else {
                    z = true;
                }
                StatsDataManager.getInstance().recordMethodCall(z, currentMethodName, (int) (SystemClock.elapsedRealtime() - jElapsedRealtime));
            }

            @Override // io.rong.imlib.NativeClient.OperationCallback
            public void onError(int code) {
                IOperationCallback iOperationCallback = callback;
                if (iOperationCallback != null) {
                    try {
                        iOperationCallback.onFailure(code);
                    } catch (Exception e) {
                        LibHandlerStub.handleRemoteException(e);
                    }
                }
                StatsDataManager.getInstance().recordMethodCall(false, currentMethodName, (int) (SystemClock.elapsedRealtime() - jElapsedRealtime));
            }
        });
    }

    @Override // io.rong.imlib.IHandler
    public void setPushSetting(final int key, final String value, final IOperationCallback callback) {
        final long jElapsedRealtime = SystemClock.elapsedRealtime();
        final String currentMethodName = StatsDataManager.getInstance().getCurrentMethodName(getClass(), new Object() { // from class: io.rong.imlib.LibHandlerStub.38
        }.getClass().getEnclosingMethod());
        this.mClient.setPushSetting(key, value, new NativeClient.IResultCallback<Long>() { // from class: io.rong.imlib.LibHandlerStub.39
            @Override // io.rong.imlib.NativeClient.IResultCallback
            public void onSuccess(Long aLong) {
                boolean z;
                IOperationCallback iOperationCallback = callback;
                if (iOperationCallback != null) {
                    try {
                        iOperationCallback.onComplete();
                        z = true;
                    } catch (Exception e) {
                        LibHandlerStub.handleRemoteException(e);
                        z = false;
                    }
                } else {
                    z = true;
                }
                StatsDataManager.getInstance().recordMethodCall(z, currentMethodName, (int) (SystemClock.elapsedRealtime() - jElapsedRealtime));
            }

            @Override // io.rong.imlib.NativeClient.IResultCallback
            public void onError(int code) {
                try {
                    callback.onFailure(code);
                } catch (Exception e) {
                    LibHandlerStub.handleRemoteException(e);
                }
                StatsDataManager.getInstance().recordMethodCall(false, currentMethodName, (int) (SystemClock.elapsedRealtime() - jElapsedRealtime));
            }
        });
    }

    @Override // io.rong.imlib.IHandler
    public void getPushSetting(int key, final IStringCallback callback) {
        final long jElapsedRealtime = SystemClock.elapsedRealtime();
        final String currentMethodName = StatsDataManager.getInstance().getCurrentMethodName(getClass(), new Object() { // from class: io.rong.imlib.LibHandlerStub.40
        }.getClass().getEnclosingMethod());
        this.mClient.getPushSetting(key, new IStringCallback.Stub() { // from class: io.rong.imlib.LibHandlerStub.41
            @Override // io.rong.imlib.IStringCallback
            public void onComplete(String string) throws RemoteException {
                IStringCallback iStringCallback = callback;
                if (iStringCallback != null) {
                    iStringCallback.onComplete(string);
                }
                StatsDataManager.getInstance().recordMethodCall(!TextUtils.isEmpty(string), currentMethodName, (int) (SystemClock.elapsedRealtime() - jElapsedRealtime));
            }

            @Override // io.rong.imlib.IStringCallback
            public void onFailure(int coreErrorCode) throws RemoteException {
                IStringCallback iStringCallback = callback;
                if (iStringCallback != null) {
                    iStringCallback.onFailure(coreErrorCode);
                }
                StatsDataManager.getInstance().recordMethodCall(false, currentMethodName, (int) (SystemClock.elapsedRealtime() - jElapsedRealtime));
            }
        });
    }

    @Override // io.rong.imlib.IHandler
    public void getOlderMessagesByObjectName(Conversation conversation, String objectName, long flagId, int count, boolean flag, final IProgressResultCallback callback) {
        final long jElapsedRealtime = SystemClock.elapsedRealtime();
        final String currentMethodName = StatsDataManager.getInstance().getCurrentMethodName(getClass(), new Object() { // from class: io.rong.imlib.LibHandlerStub.42
        }.getClass().getEnclosingMethod());
        this.mClient.getHistoryMessages(conversation.getConversationType(), conversation.getTargetId(), conversation.getChannelId(), objectName, flagId, count, flag, new IProgressResultCallback.Stub() { // from class: io.rong.imlib.LibHandlerStub.43
            @Override // io.rong.imlib.IProgressResultCallback
            public void onNext(List model) throws RemoteException {
                IProgressResultCallback iProgressResultCallback = callback;
                if (iProgressResultCallback != null) {
                    iProgressResultCallback.onNext(model);
                }
            }

            @Override // io.rong.imlib.IProgressResultCallback
            public void onComplete() throws RemoteException {
                IProgressResultCallback iProgressResultCallback = callback;
                if (iProgressResultCallback != null) {
                    iProgressResultCallback.onComplete();
                }
                StatsDataManager.getInstance().recordMethodCall(true, currentMethodName, (int) (SystemClock.elapsedRealtime() - jElapsedRealtime));
            }

            @Override // io.rong.imlib.IProgressResultCallback
            public void onFailure(int coreErrorCode) throws RemoteException {
                IProgressResultCallback iProgressResultCallback = callback;
                if (iProgressResultCallback != null) {
                    iProgressResultCallback.onFailure(coreErrorCode);
                }
                StatsDataManager.getInstance().recordMethodCall(false, currentMethodName, (int) (SystemClock.elapsedRealtime() - jElapsedRealtime));
            }
        });
    }

    @Override // io.rong.imlib.IHandler
    public void getOlderMessagesByObjectNames(Conversation conversation, List<String> objectNames, long flagId, int count, boolean flag, final IProgressResultCallback callback) throws RemoteException {
        final long jElapsedRealtime = SystemClock.elapsedRealtime();
        final String currentMethodName = StatsDataManager.getInstance().getCurrentMethodName(getClass(), new Object() { // from class: io.rong.imlib.LibHandlerStub.44
        }.getClass().getEnclosingMethod());
        this.mClient.getHistoryMessages(conversation.getConversationType(), conversation.getTargetId(), conversation.getChannelId(), objectNames, flagId, count, flag, new IProgressResultCallback.Stub() { // from class: io.rong.imlib.LibHandlerStub.45
            @Override // io.rong.imlib.IProgressResultCallback
            public void onNext(List model) throws RemoteException {
                IProgressResultCallback iProgressResultCallback = callback;
                if (iProgressResultCallback != null) {
                    iProgressResultCallback.onNext(model);
                }
            }

            @Override // io.rong.imlib.IProgressResultCallback
            public void onComplete() throws RemoteException {
                IProgressResultCallback iProgressResultCallback = callback;
                if (iProgressResultCallback != null) {
                    iProgressResultCallback.onComplete();
                }
                StatsDataManager.getInstance().recordMethodCall(true, currentMethodName, (int) (SystemClock.elapsedRealtime() - jElapsedRealtime));
            }

            @Override // io.rong.imlib.IProgressResultCallback
            public void onFailure(int coreErrorCode) throws RemoteException {
                IProgressResultCallback iProgressResultCallback = callback;
                if (iProgressResultCallback != null) {
                    iProgressResultCallback.onComplete();
                }
                StatsDataManager.getInstance().recordMethodCall(false, currentMethodName, (int) (SystemClock.elapsedRealtime() - jElapsedRealtime));
            }
        });
    }

    @Override // io.rong.imlib.IHandler
    public void getMessages(Conversation conversation, long timestamp, int count, boolean flag, final IGetMessageWithProcessCallback callback) throws RemoteException {
        final long jElapsedRealtime = SystemClock.elapsedRealtime();
        final String currentMethodName = StatsDataManager.getInstance().getCurrentMethodName(getClass(), new Object() { // from class: io.rong.imlib.LibHandlerStub.46
        }.getClass().getEnclosingMethod());
        this.mClient.getMessages(conversation.getConversationType(), conversation.getTargetId(), conversation.getChannelId(), timestamp, count, flag, new IProgressResultCallback.Stub() { // from class: io.rong.imlib.LibHandlerStub.47
            @Override // io.rong.imlib.IProgressResultCallback
            public void onNext(List model) throws RemoteException {
                IGetMessageWithProcessCallback iGetMessageWithProcessCallback = callback;
                if (iGetMessageWithProcessCallback != null) {
                    iGetMessageWithProcessCallback.onProcess(model);
                }
            }

            @Override // io.rong.imlib.IProgressResultCallback
            public void onComplete() throws RemoteException {
                IGetMessageWithProcessCallback iGetMessageWithProcessCallback = callback;
                if (iGetMessageWithProcessCallback != null) {
                    iGetMessageWithProcessCallback.onComplete();
                }
                StatsDataManager.getInstance().recordMethodCall(true, currentMethodName, (int) (SystemClock.elapsedRealtime() - jElapsedRealtime));
            }

            @Override // io.rong.imlib.IProgressResultCallback
            public void onFailure(int coreErrorCode) throws RemoteException {
                IGetMessageWithProcessCallback iGetMessageWithProcessCallback = callback;
                if (iGetMessageWithProcessCallback != null) {
                    iGetMessageWithProcessCallback.onComplete();
                }
                StatsDataManager.getInstance().recordMethodCall(false, currentMethodName, (int) (SystemClock.elapsedRealtime() - jElapsedRealtime));
            }
        });
    }

    @Override // io.rong.imlib.IHandler
    public void getOlderMessagesByObjectNamesSync(Conversation conversation, List<String> objectNames, long timestamp, int count, boolean flag, final IProgressResultCallback callback) throws RemoteException {
        final long jElapsedRealtime = SystemClock.elapsedRealtime();
        final String currentMethodName = StatsDataManager.getInstance().getCurrentMethodName(getClass(), new Object() { // from class: io.rong.imlib.LibHandlerStub.48
        }.getClass().getEnclosingMethod());
        this.mClient.getHistoryMessages(conversation.getConversationType(), conversation.getTargetId(), conversation.getChannelId(), objectNames, timestamp, count, flag, new IProgressResultCallback.Stub() { // from class: io.rong.imlib.LibHandlerStub.49
            @Override // io.rong.imlib.IProgressResultCallback
            public void onNext(List model) throws RemoteException {
                IProgressResultCallback iProgressResultCallback = callback;
                if (iProgressResultCallback != null) {
                    iProgressResultCallback.onNext(model);
                }
            }

            @Override // io.rong.imlib.IProgressResultCallback
            public void onComplete() throws RemoteException {
                IProgressResultCallback iProgressResultCallback = callback;
                if (iProgressResultCallback != null) {
                    iProgressResultCallback.onComplete();
                }
                StatsDataManager.getInstance().recordMethodCall(true, currentMethodName, (int) (SystemClock.elapsedRealtime() - jElapsedRealtime));
            }

            @Override // io.rong.imlib.IProgressResultCallback
            public void onFailure(int coreErrorCode) throws RemoteException {
                IProgressResultCallback iProgressResultCallback = callback;
                if (iProgressResultCallback != null) {
                    iProgressResultCallback.onFailure(coreErrorCode);
                }
                StatsDataManager.getInstance().recordMethodCall(false, currentMethodName, (int) (SystemClock.elapsedRealtime() - jElapsedRealtime));
            }
        });
    }

    @Override // io.rong.imlib.IHandler
    public boolean deleteMessage(int[] ids) {
        if (ids == null || ids.length == 0) {
            return false;
        }
        long jElapsedRealtime = SystemClock.elapsedRealtime();
        String currentMethodName = StatsDataManager.getInstance().getCurrentMethodName(getClass(), new Object() { // from class: io.rong.imlib.LibHandlerStub.50
        }.getClass().getEnclosingMethod());
        boolean zDeleteMessages = this.mClient.deleteMessages(ids);
        StatsDataManager.getInstance().recordMethodCall(zDeleteMessages, currentMethodName, (int) (SystemClock.elapsedRealtime() - jElapsedRealtime));
        return zDeleteMessages;
    }

    @Override // io.rong.imlib.IHandler
    public void deleteMessages(final int conversationType, final String targetId, final String channelId, final Message[] messages, final IOperationCallback callback) {
        Conversation.ConversationType value = Conversation.ConversationType.setValue(conversationType);
        if (value.equals(Conversation.ConversationType.CHATROOM)) {
            RLog.e(TAG, "this conversationType isn't supported!");
            try {
                callback.onFailure(IRongCoreEnum.CoreErrorCode.RC_INVALID_PARAMETER_CONVERSATION_TYPE_NOT_SUPPORT.getValue());
                return;
            } catch (RemoteException e) {
                handleRemoteException(e);
                return;
            }
        }
        if (messages == null || messages.length == 0) {
            RLog.e(TAG, "the messages size is error!");
            try {
                callback.onFailure(IRongCoreEnum.CoreErrorCode.RC_INVALID_PARAMETER_MESSAGE_LIST.getValue());
                return;
            } catch (RemoteException e2) {
                handleRemoteException(e2);
                return;
            }
        }
        long jElapsedRealtime = SystemClock.elapsedRealtime();
        String currentMethodName = StatsDataManager.getInstance().getCurrentMethodName(getClass(), new Object() { // from class: io.rong.imlib.LibHandlerStub.51
        }.getClass().getEnclosingMethod());
        this.mClient.deleteMessages(value, targetId, channelId, messages, new OperationCallback(callback));
        StatsDataManager.getInstance().recordMethodCall(true, currentMethodName, (int) (SystemClock.elapsedRealtime() - jElapsedRealtime));
    }

    @Override // io.rong.imlib.IHandler
    public void deleteConversationMessage(int conversationType, String targetId, String channelId, final IBooleanCallback callback) {
        final long jElapsedRealtime = SystemClock.elapsedRealtime();
        final String currentMethodName = StatsDataManager.getInstance().getCurrentMethodName(getClass(), new Object() { // from class: io.rong.imlib.LibHandlerStub.52
        }.getClass().getEnclosingMethod());
        this.mClient.deleteMessage(Conversation.ConversationType.setValue(conversationType), targetId, channelId, new IBooleanCallback.Stub() { // from class: io.rong.imlib.LibHandlerStub.53
            @Override // io.rong.imlib.IBooleanCallback
            public void onComplete(boolean result) throws RemoteException {
                IBooleanCallback iBooleanCallback = callback;
                if (iBooleanCallback != null) {
                    iBooleanCallback.onComplete(result);
                }
                StatsDataManager.getInstance().recordMethodCall(result, currentMethodName, (int) (SystemClock.elapsedRealtime() - jElapsedRealtime));
            }

            @Override // io.rong.imlib.IBooleanCallback
            public void onFailure(int coreErrorCode) throws RemoteException {
                IBooleanCallback iBooleanCallback = callback;
                if (iBooleanCallback != null) {
                    iBooleanCallback.onFailure(coreErrorCode);
                }
                StatsDataManager.getInstance().recordMethodCall(false, currentMethodName, (int) (SystemClock.elapsedRealtime() - jElapsedRealtime));
            }
        });
    }

    @Override // io.rong.imlib.IHandler
    public void clearMessages(Conversation conversation, final IBooleanCallback callback) {
        final long jElapsedRealtime = SystemClock.elapsedRealtime();
        final String currentMethodName = StatsDataManager.getInstance().getCurrentMethodName(getClass(), new Object() { // from class: io.rong.imlib.LibHandlerStub.54
        }.getClass().getEnclosingMethod());
        this.mClient.clearMessages(conversation.getConversationType(), conversation.getTargetId(), conversation.getChannelId(), new IBooleanCallback.Stub() { // from class: io.rong.imlib.LibHandlerStub.55
            @Override // io.rong.imlib.IBooleanCallback
            public void onComplete(boolean result) throws RemoteException {
                IBooleanCallback iBooleanCallback = callback;
                if (iBooleanCallback != null) {
                    iBooleanCallback.onComplete(result);
                }
                StatsDataManager.getInstance().recordMethodCall(result, currentMethodName, (int) (SystemClock.elapsedRealtime() - jElapsedRealtime));
            }

            @Override // io.rong.imlib.IBooleanCallback
            public void onFailure(int coreErrorCode) throws RemoteException {
                IBooleanCallback iBooleanCallback = callback;
                if (iBooleanCallback != null) {
                    iBooleanCallback.onFailure(coreErrorCode);
                }
                StatsDataManager.getInstance().recordMethodCall(false, currentMethodName, (int) (SystemClock.elapsedRealtime() - jElapsedRealtime));
            }
        });
    }

    @Override // io.rong.imlib.IHandler
    public void clearMessagesByBatch(List<ClearMessageOption> clearMessageOptionList, final IBooleanCallback callback) {
        final long jElapsedRealtime = SystemClock.elapsedRealtime();
        final String currentMethodName = StatsDataManager.getInstance().getCurrentMethodName(getClass(), new Object() { // from class: io.rong.imlib.LibHandlerStub.56
        }.getClass().getEnclosingMethod());
        this.mClient.clearMessages(clearMessageOptionList, new IBooleanCallback.Stub() { // from class: io.rong.imlib.LibHandlerStub.57
            @Override // io.rong.imlib.IBooleanCallback
            public void onComplete(boolean result) throws RemoteException {
                IBooleanCallback iBooleanCallback = callback;
                if (iBooleanCallback != null) {
                    iBooleanCallback.onComplete(result);
                }
                StatsDataManager.getInstance().recordMethodCall(result, currentMethodName, (int) (SystemClock.elapsedRealtime() - jElapsedRealtime));
            }

            @Override // io.rong.imlib.IBooleanCallback
            public void onFailure(int coreErrorCode) throws RemoteException {
                IBooleanCallback iBooleanCallback = callback;
                if (iBooleanCallback != null) {
                    iBooleanCallback.onFailure(coreErrorCode);
                }
                StatsDataManager.getInstance().recordMethodCall(false, currentMethodName, (int) (SystemClock.elapsedRealtime() - jElapsedRealtime));
            }
        });
    }

    @Override // io.rong.imlib.IHandler
    public void clearRemoteMessagesByBatch(List<ClearMessageOption> clearMessageOptionList, boolean isDeleteLocal, final IOperationCallback callback) {
        final long jElapsedRealtime = SystemClock.elapsedRealtime();
        final String currentMethodName = StatsDataManager.getInstance().getCurrentMethodName(getClass(), new Object() { // from class: io.rong.imlib.LibHandlerStub.58
        }.getClass().getEnclosingMethod());
        this.mClient.clearRemoteMessages(clearMessageOptionList, isDeleteLocal, new NativeClient.OperationCallback() { // from class: io.rong.imlib.LibHandlerStub.59
            @Override // io.rong.imlib.NativeClient.OperationCallback
            public void onSuccess() {
                IOperationCallback iOperationCallback = callback;
                if (iOperationCallback != null) {
                    try {
                        iOperationCallback.onComplete();
                    } catch (Exception e) {
                        LibHandlerStub.handleRemoteException(e);
                    }
                }
                StatsDataManager.getInstance().recordMethodCall(true, currentMethodName, (int) (SystemClock.elapsedRealtime() - jElapsedRealtime));
            }

            @Override // io.rong.imlib.NativeClient.OperationCallback
            public void onError(final int errorCode) {
                IOperationCallback iOperationCallback = callback;
                if (iOperationCallback != null) {
                    try {
                        iOperationCallback.onFailure(errorCode);
                    } catch (Exception e) {
                        LibHandlerStub.handleRemoteException(e);
                    }
                }
                StatsDataManager.getInstance().recordMethodCall(false, currentMethodName, (int) (SystemClock.elapsedRealtime() - jElapsedRealtime));
            }
        });
    }

    @Override // io.rong.imlib.IHandler
    public void clearMessagesUnreadStatus(Conversation conversation, final IBooleanCallback callback) {
        final long jElapsedRealtime = SystemClock.elapsedRealtime();
        final String currentMethodName = StatsDataManager.getInstance().getCurrentMethodName(getClass(), new Object() { // from class: io.rong.imlib.LibHandlerStub.60
        }.getClass().getEnclosingMethod());
        this.mClient.clearMessagesUnreadStatus(conversation.getConversationType(), conversation.getTargetId(), conversation.getChannelId(), new IBooleanCallback.Stub() { // from class: io.rong.imlib.LibHandlerStub.61
            @Override // io.rong.imlib.IBooleanCallback
            public void onComplete(boolean result) throws RemoteException {
                IBooleanCallback iBooleanCallback = callback;
                if (iBooleanCallback != null) {
                    iBooleanCallback.onComplete(result);
                }
                StatsDataManager.getInstance().recordMethodCall(result, currentMethodName, (int) (SystemClock.elapsedRealtime() - jElapsedRealtime));
            }

            @Override // io.rong.imlib.IBooleanCallback
            public void onFailure(int coreErrorCode) throws RemoteException {
                IBooleanCallback iBooleanCallback = callback;
                if (iBooleanCallback != null) {
                    iBooleanCallback.onFailure(coreErrorCode);
                }
                StatsDataManager.getInstance().recordMethodCall(false, currentMethodName, (int) (SystemClock.elapsedRealtime() - jElapsedRealtime));
            }
        });
    }

    @Override // io.rong.imlib.IHandler
    public void setMessageExtra(int messageId, String values, final IBooleanCallback callback) {
        final long jElapsedRealtime = SystemClock.elapsedRealtime();
        final String currentMethodName = StatsDataManager.getInstance().getCurrentMethodName(getClass(), new Object() { // from class: io.rong.imlib.LibHandlerStub.62
        }.getClass().getEnclosingMethod());
        this.mClient.setMessageExtra(messageId, values, new IBooleanCallback.Stub() { // from class: io.rong.imlib.LibHandlerStub.63
            @Override // io.rong.imlib.IBooleanCallback
            public void onComplete(boolean result) throws RemoteException {
                IBooleanCallback iBooleanCallback = callback;
                if (iBooleanCallback != null) {
                    iBooleanCallback.onComplete(result);
                }
                StatsDataManager.getInstance().recordMethodCall(result, currentMethodName, (int) (SystemClock.elapsedRealtime() - jElapsedRealtime));
            }

            @Override // io.rong.imlib.IBooleanCallback
            public void onFailure(int coreErrorCode) throws RemoteException {
                IBooleanCallback iBooleanCallback = callback;
                if (iBooleanCallback != null) {
                    iBooleanCallback.onFailure(coreErrorCode);
                }
                StatsDataManager.getInstance().recordMethodCall(false, currentMethodName, (int) (SystemClock.elapsedRealtime() - jElapsedRealtime));
            }
        });
    }

    @Override // io.rong.imlib.IHandler
    public boolean setMessageReceivedStatus(int messageId, int status) {
        long jElapsedRealtime = SystemClock.elapsedRealtime();
        String currentMethodName = StatsDataManager.getInstance().getCurrentMethodName(getClass(), new Object() { // from class: io.rong.imlib.LibHandlerStub.64
        }.getClass().getEnclosingMethod());
        boolean messageReceivedStatus = this.mClient.setMessageReceivedStatus(messageId, new Message.ReceivedStatus(status));
        StatsDataManager.getInstance().recordMethodCall(messageReceivedStatus, currentMethodName, (int) (SystemClock.elapsedRealtime() - jElapsedRealtime));
        return messageReceivedStatus;
    }

    @Override // io.rong.imlib.IHandler
    public void setMessageSentStatus(int messageId, int status, final IBooleanCallback callback) {
        final long jElapsedRealtime = SystemClock.elapsedRealtime();
        final String currentMethodName = StatsDataManager.getInstance().getCurrentMethodName(getClass(), new Object() { // from class: io.rong.imlib.LibHandlerStub.65
        }.getClass().getEnclosingMethod());
        this.mClient.setMessageSentStatus(messageId, Message.SentStatus.setValue(status), new IBooleanCallback.Stub() { // from class: io.rong.imlib.LibHandlerStub.66
            @Override // io.rong.imlib.IBooleanCallback
            public void onComplete(boolean result) throws RemoteException {
                IBooleanCallback iBooleanCallback = callback;
                if (iBooleanCallback != null) {
                    iBooleanCallback.onComplete(result);
                }
                StatsDataManager.getInstance().recordMethodCall(result, currentMethodName, (int) (SystemClock.elapsedRealtime() - jElapsedRealtime));
            }

            @Override // io.rong.imlib.IBooleanCallback
            public void onFailure(int coreErrorCode) throws RemoteException {
                IBooleanCallback iBooleanCallback = callback;
                if (iBooleanCallback != null) {
                    iBooleanCallback.onFailure(coreErrorCode);
                }
                StatsDataManager.getInstance().recordMethodCall(false, currentMethodName, (int) (SystemClock.elapsedRealtime() - jElapsedRealtime));
            }
        });
    }

    @Override // io.rong.imlib.IHandler
    public Message getMessageByUid(String uid) {
        long jElapsedRealtime = SystemClock.elapsedRealtime();
        String currentMethodName = StatsDataManager.getInstance().getCurrentMethodName(getClass(), new Object() { // from class: io.rong.imlib.LibHandlerStub.67
        }.getClass().getEnclosingMethod());
        Message messageByUid = this.mClient.getMessageByUid(uid);
        StatsDataManager.getInstance().recordMethodCall(messageByUid != null, currentMethodName, (int) (SystemClock.elapsedRealtime() - jElapsedRealtime));
        return messageByUid;
    }

    @Override // io.rong.imlib.IHandler
    public void getTopConversationList(int[] types, String channelId, int countPerBatch, final IProgressResultCallback callback) throws RemoteException {
        if (callback == null) {
            return;
        }
        final long jElapsedRealtime = SystemClock.elapsedRealtime();
        final String currentMethodName = StatsDataManager.getInstance().getCurrentMethodName(getClass(), new Object() { // from class: io.rong.imlib.LibHandlerStub.68
        }.getClass().getEnclosingMethod());
        this.mClient.getTopConversationList(types, channelId, new IProgressResultCallback.Stub() { // from class: io.rong.imlib.LibHandlerStub.69
            @Override // io.rong.imlib.IProgressResultCallback
            public void onNext(List model) throws RemoteException {
                IProgressResultCallback iProgressResultCallback = callback;
                if (iProgressResultCallback != null) {
                    iProgressResultCallback.onNext(model);
                }
            }

            @Override // io.rong.imlib.IProgressResultCallback
            public void onComplete() throws RemoteException {
                IProgressResultCallback iProgressResultCallback = callback;
                if (iProgressResultCallback != null) {
                    iProgressResultCallback.onComplete();
                }
                StatsDataManager.getInstance().recordMethodCall(true, currentMethodName, (int) (SystemClock.elapsedRealtime() - jElapsedRealtime));
            }

            @Override // io.rong.imlib.IProgressResultCallback
            public void onFailure(int coreErrorCode) throws RemoteException {
                IProgressResultCallback iProgressResultCallback = callback;
                if (iProgressResultCallback != null) {
                    iProgressResultCallback.onComplete();
                }
                StatsDataManager.getInstance().recordMethodCall(true, currentMethodName, (int) (SystemClock.elapsedRealtime() - jElapsedRealtime));
            }
        });
    }

    @Override // io.rong.imlib.IHandler
    public void getConversationListByBatch(String channelId, int countPerBatch, final IProgressResultCallback callback) throws RemoteException {
        if (callback == null) {
            return;
        }
        final long jElapsedRealtime = SystemClock.elapsedRealtime();
        final String currentMethodName = StatsDataManager.getInstance().getCurrentMethodName(getClass(), new Object() { // from class: io.rong.imlib.LibHandlerStub.70
        }.getClass().getEnclosingMethod());
        this.mClient.getConversationList(channelId, new IProgressResultCallback.Stub() { // from class: io.rong.imlib.LibHandlerStub.71
            @Override // io.rong.imlib.IProgressResultCallback
            public void onNext(List model) throws RemoteException {
                IProgressResultCallback iProgressResultCallback = callback;
                if (iProgressResultCallback != null) {
                    iProgressResultCallback.onNext(model);
                }
            }

            @Override // io.rong.imlib.IProgressResultCallback
            public void onComplete() throws RemoteException {
                IProgressResultCallback iProgressResultCallback = callback;
                if (iProgressResultCallback != null) {
                    iProgressResultCallback.onComplete();
                }
                StatsDataManager.getInstance().recordMethodCall(true, currentMethodName, (int) (SystemClock.elapsedRealtime() - jElapsedRealtime));
            }

            @Override // io.rong.imlib.IProgressResultCallback
            public void onFailure(int coreErrorCode) throws RemoteException {
                IProgressResultCallback iProgressResultCallback = callback;
                if (iProgressResultCallback != null) {
                    iProgressResultCallback.onComplete();
                }
                StatsDataManager.getInstance().recordMethodCall(true, currentMethodName, (int) (SystemClock.elapsedRealtime() - jElapsedRealtime));
            }
        });
    }

    @Override // io.rong.imlib.IHandler
    public void getConversationListOfTypesByBatch(String channelId, int[] types, int countPerBatch, final IProgressResultCallback callback) throws RemoteException {
        if (callback == null) {
            return;
        }
        final long jElapsedRealtime = SystemClock.elapsedRealtime();
        final String currentMethodName = StatsDataManager.getInstance().getCurrentMethodName(getClass(), new Object() { // from class: io.rong.imlib.LibHandlerStub.72
        }.getClass().getEnclosingMethod());
        this.mClient.getConversationList(types, channelId, new IProgressResultCallback.Stub() { // from class: io.rong.imlib.LibHandlerStub.73
            @Override // io.rong.imlib.IProgressResultCallback
            public void onNext(List model) throws RemoteException {
                IProgressResultCallback iProgressResultCallback = callback;
                if (iProgressResultCallback != null) {
                    iProgressResultCallback.onNext(model);
                }
            }

            @Override // io.rong.imlib.IProgressResultCallback
            public void onComplete() throws RemoteException {
                IProgressResultCallback iProgressResultCallback = callback;
                if (iProgressResultCallback != null) {
                    iProgressResultCallback.onComplete();
                }
                StatsDataManager.getInstance().recordMethodCall(true, currentMethodName, (int) (SystemClock.elapsedRealtime() - jElapsedRealtime));
            }

            @Override // io.rong.imlib.IProgressResultCallback
            public void onFailure(int coreErrorCode) throws RemoteException {
                IProgressResultCallback iProgressResultCallback = callback;
                if (iProgressResultCallback != null) {
                    iProgressResultCallback.onComplete();
                }
                StatsDataManager.getInstance().recordMethodCall(true, currentMethodName, (int) (SystemClock.elapsedRealtime() - jElapsedRealtime));
            }
        });
    }

    @Override // io.rong.imlib.IHandler
    public void getConversationListByPage(int[] types, long timeStamp, int count, String channelId, boolean topPriority, int countPerBatch, final IProgressResultCallback callback) throws RemoteException {
        if (callback == null) {
            return;
        }
        final long jElapsedRealtime = SystemClock.elapsedRealtime();
        final String currentMethodName = StatsDataManager.getInstance().getCurrentMethodName(getClass(), new Object() { // from class: io.rong.imlib.LibHandlerStub.74
        }.getClass().getEnclosingMethod());
        this.mClient.getConversationListByPage(types, timeStamp, count, channelId, topPriority, new IProgressResultCallback.Stub() { // from class: io.rong.imlib.LibHandlerStub.75
            @Override // io.rong.imlib.IProgressResultCallback
            public void onNext(List model) throws RemoteException {
                IProgressResultCallback iProgressResultCallback = callback;
                if (iProgressResultCallback != null) {
                    iProgressResultCallback.onNext(model);
                }
            }

            @Override // io.rong.imlib.IProgressResultCallback
            public void onComplete() throws RemoteException {
                IProgressResultCallback iProgressResultCallback = callback;
                if (iProgressResultCallback != null) {
                    iProgressResultCallback.onComplete();
                }
                StatsDataManager.getInstance().recordMethodCall(true, currentMethodName, (int) (SystemClock.elapsedRealtime() - jElapsedRealtime));
            }

            @Override // io.rong.imlib.IProgressResultCallback
            public void onFailure(int coreErrorCode) throws RemoteException {
                IProgressResultCallback iProgressResultCallback = callback;
                if (iProgressResultCallback != null) {
                    iProgressResultCallback.onComplete();
                }
                StatsDataManager.getInstance().recordMethodCall(true, currentMethodName, (int) (SystemClock.elapsedRealtime() - jElapsedRealtime));
            }
        });
    }

    @Override // io.rong.imlib.IHandler
    public void getBlockedConversationList(int[] types, String channelId, final IProgressResultCallback callback) {
        final long jElapsedRealtime = SystemClock.elapsedRealtime();
        final String currentMethodName = StatsDataManager.getInstance().getCurrentMethodName(getClass(), new Object() { // from class: io.rong.imlib.LibHandlerStub.76
        }.getClass().getEnclosingMethod());
        this.mClient.getBlockedConversationList(types, channelId, new IProgressResultCallback.Stub() { // from class: io.rong.imlib.LibHandlerStub.77
            @Override // io.rong.imlib.IProgressResultCallback
            public void onNext(List model) throws RemoteException {
                IProgressResultCallback iProgressResultCallback = callback;
                if (iProgressResultCallback != null) {
                    iProgressResultCallback.onNext(model);
                }
            }

            @Override // io.rong.imlib.IProgressResultCallback
            public void onComplete() throws RemoteException {
                IProgressResultCallback iProgressResultCallback = callback;
                if (iProgressResultCallback != null) {
                    iProgressResultCallback.onComplete();
                }
                StatsDataManager.getInstance().recordMethodCall(true, currentMethodName, (int) (SystemClock.elapsedRealtime() - jElapsedRealtime));
            }

            @Override // io.rong.imlib.IProgressResultCallback
            public void onFailure(int coreErrorCode) throws RemoteException {
                IProgressResultCallback iProgressResultCallback = callback;
                if (iProgressResultCallback != null) {
                    iProgressResultCallback.onFailure(coreErrorCode);
                }
                StatsDataManager.getInstance().recordMethodCall(false, currentMethodName, (int) (SystemClock.elapsedRealtime() - jElapsedRealtime));
            }
        });
    }

    @Override // io.rong.imlib.IHandler
    public void getConversation(int type, String targetId, String channelId, final IResultCallback callback) {
        final long jElapsedRealtime = SystemClock.elapsedRealtime();
        final String currentMethodName = StatsDataManager.getInstance().getCurrentMethodName(getClass(), new Object() { // from class: io.rong.imlib.LibHandlerStub.78
        }.getClass().getEnclosingMethod());
        this.mClient.getConversation(Conversation.ConversationType.setValue(type), targetId, channelId, new IResultCallback.Stub() { // from class: io.rong.imlib.LibHandlerStub.79
            @Override // io.rong.imlib.IResultCallback
            public void onComplete(RemoteModelWrap model) throws RemoteException {
                IResultCallback iResultCallback = callback;
                if (iResultCallback != null) {
                    iResultCallback.onComplete(model);
                }
                StatsDataManager.getInstance().recordMethodCall(true, currentMethodName, (int) (SystemClock.elapsedRealtime() - jElapsedRealtime));
            }

            @Override // io.rong.imlib.IResultCallback
            public void onFailure(int coreErrorCode) throws RemoteException {
                IResultCallback iResultCallback = callback;
                if (iResultCallback != null) {
                    iResultCallback.onFailure(coreErrorCode);
                }
                StatsDataManager.getInstance().recordMethodCall(false, currentMethodName, (int) (SystemClock.elapsedRealtime() - jElapsedRealtime));
            }
        });
    }

    @Override // io.rong.imlib.IHandler
    public void getConversations(List<ConversationIdentifier> conversationIdentifiers, final IProgressResultCallback callback) {
        if (callback == null) {
            return;
        }
        final long jElapsedRealtime = SystemClock.elapsedRealtime();
        final String currentMethodName = StatsDataManager.getInstance().getCurrentMethodName(getClass(), new Object() { // from class: io.rong.imlib.LibHandlerStub.80
        }.getClass().getEnclosingMethod());
        this.mClient.getConversations(conversationIdentifiers, new IProgressResultCallback.Stub() { // from class: io.rong.imlib.LibHandlerStub.81
            @Override // io.rong.imlib.IProgressResultCallback
            public void onNext(List model) throws RemoteException {
                IProgressResultCallback iProgressResultCallback = callback;
                if (iProgressResultCallback != null) {
                    iProgressResultCallback.onNext(model);
                }
            }

            @Override // io.rong.imlib.IProgressResultCallback
            public void onComplete() throws RemoteException {
                IProgressResultCallback iProgressResultCallback = callback;
                if (iProgressResultCallback != null) {
                    iProgressResultCallback.onComplete();
                }
                StatsDataManager.getInstance().recordMethodCall(true, currentMethodName, (int) (SystemClock.elapsedRealtime() - jElapsedRealtime));
            }

            @Override // io.rong.imlib.IProgressResultCallback
            public void onFailure(int coreErrorCode) throws RemoteException {
                IProgressResultCallback iProgressResultCallback = callback;
                if (iProgressResultCallback != null) {
                    iProgressResultCallback.onFailure(coreErrorCode);
                }
                StatsDataManager.getInstance().recordMethodCall(false, currentMethodName, (int) (SystemClock.elapsedRealtime() - jElapsedRealtime));
            }
        });
    }

    @Override // io.rong.imlib.IHandler
    public void getConversationListByFilters(List<ConversationTypeFilter> filters, ConversationListOption option, final IProgressResultCallback callback) throws RemoteException {
        final long jElapsedRealtime = SystemClock.elapsedRealtime();
        final String currentMethodName = StatsDataManager.getInstance().getCurrentMethodName(getClass(), new Object() { // from class: io.rong.imlib.LibHandlerStub.82
        }.getClass().getEnclosingMethod());
        this.mClient.getConversationListByFilters(filters, option, new IProgressResultCallback.Stub() { // from class: io.rong.imlib.LibHandlerStub.83
            @Override // io.rong.imlib.IProgressResultCallback
            public void onNext(List model) throws RemoteException {
                IProgressResultCallback iProgressResultCallback = callback;
                if (iProgressResultCallback != null) {
                    iProgressResultCallback.onNext(model);
                }
            }

            @Override // io.rong.imlib.IProgressResultCallback
            public void onComplete() throws RemoteException {
                IProgressResultCallback iProgressResultCallback = callback;
                if (iProgressResultCallback != null) {
                    iProgressResultCallback.onComplete();
                }
                StatsDataManager.getInstance().recordMethodCall(true, currentMethodName, (int) (SystemClock.elapsedRealtime() - jElapsedRealtime));
            }

            @Override // io.rong.imlib.IProgressResultCallback
            public void onFailure(int coreErrorCode) throws RemoteException {
                IProgressResultCallback iProgressResultCallback = callback;
                if (iProgressResultCallback != null) {
                    iProgressResultCallback.onFailure(coreErrorCode);
                }
                StatsDataManager.getInstance().recordMethodCall(false, currentMethodName, (int) (SystemClock.elapsedRealtime() - jElapsedRealtime));
            }
        });
    }

    @Override // io.rong.imlib.IHandler
    public void getUnreadMentionMeConversationList(GetUnreadMentionMeConversationListParams params, final IProgressResultCallback callback) throws RemoteException {
        final long jElapsedRealtime = SystemClock.elapsedRealtime();
        final String currentMethodName = StatsDataManager.getInstance().getCurrentMethodName(getClass(), new Object() { // from class: io.rong.imlib.LibHandlerStub.84
        }.getClass().getEnclosingMethod());
        this.mClient.getUnreadMentionMeConversationList(params, new IProgressResultCallback.Stub() { // from class: io.rong.imlib.LibHandlerStub.85
            @Override // io.rong.imlib.IProgressResultCallback
            public void onNext(List model) throws RemoteException {
                IProgressResultCallback iProgressResultCallback = callback;
                if (iProgressResultCallback != null) {
                    iProgressResultCallback.onNext(model);
                }
            }

            @Override // io.rong.imlib.IProgressResultCallback
            public void onComplete() throws RemoteException {
                IProgressResultCallback iProgressResultCallback = callback;
                if (iProgressResultCallback != null) {
                    iProgressResultCallback.onComplete();
                }
                StatsDataManager.getInstance().recordMethodCall(true, currentMethodName, (int) (SystemClock.elapsedRealtime() - jElapsedRealtime));
            }

            @Override // io.rong.imlib.IProgressResultCallback
            public void onFailure(int coreErrorCode) throws RemoteException {
                IProgressResultCallback iProgressResultCallback = callback;
                if (iProgressResultCallback != null) {
                    iProgressResultCallback.onFailure(coreErrorCode);
                }
                StatsDataManager.getInstance().recordMethodCall(false, currentMethodName, (int) (SystemClock.elapsedRealtime() - jElapsedRealtime));
            }
        });
    }

    @Override // io.rong.imlib.IHandler
    public void removeConversation(int typeValue, String targetId, String channelId, final IBooleanCallback callback) {
        Conversation.ConversationType value = Conversation.ConversationType.setValue(typeValue);
        if (value == null) {
            try {
                callback.onFailure(IRongCoreEnum.CoreErrorCode.RC_INVALID_PARAMETER_CONVERSATION_TYPE.getValue());
                return;
            } catch (RemoteException e) {
                handleRemoteException(e);
                return;
            }
        }
        final long jElapsedRealtime = SystemClock.elapsedRealtime();
        final String currentMethodName = StatsDataManager.getInstance().getCurrentMethodName(getClass(), new Object() { // from class: io.rong.imlib.LibHandlerStub.86
        }.getClass().getEnclosingMethod());
        this.mClient.removeConversation(value, targetId, channelId, new IBooleanCallback.Stub() { // from class: io.rong.imlib.LibHandlerStub.87
            @Override // io.rong.imlib.IBooleanCallback
            public void onComplete(boolean result) throws RemoteException {
                IBooleanCallback iBooleanCallback = callback;
                if (iBooleanCallback != null) {
                    iBooleanCallback.onComplete(result);
                }
                StatsDataManager.getInstance().recordMethodCall(result, currentMethodName, (int) (SystemClock.elapsedRealtime() - jElapsedRealtime));
            }

            @Override // io.rong.imlib.IBooleanCallback
            public void onFailure(int coreErrorCode) throws RemoteException {
                IBooleanCallback iBooleanCallback = callback;
                if (iBooleanCallback != null) {
                    iBooleanCallback.onFailure(coreErrorCode);
                }
                StatsDataManager.getInstance().recordMethodCall(false, currentMethodName, (int) (SystemClock.elapsedRealtime() - jElapsedRealtime));
            }
        });
    }

    @Override // io.rong.imlib.IHandler
    public void removeConversations(List<ConversationIdentifier> conversationIdentifierList, final IBooleanCallback callback) {
        final long jElapsedRealtime = SystemClock.elapsedRealtime();
        final String currentMethodName = StatsDataManager.getInstance().getCurrentMethodName(getClass(), new Object() { // from class: io.rong.imlib.LibHandlerStub.88
        }.getClass().getEnclosingMethod());
        this.mClient.removeConversations(conversationIdentifierList, new IBooleanCallback.Stub() { // from class: io.rong.imlib.LibHandlerStub.89
            @Override // io.rong.imlib.IBooleanCallback
            public void onComplete(boolean result) throws RemoteException {
                IBooleanCallback iBooleanCallback = callback;
                if (iBooleanCallback != null) {
                    iBooleanCallback.onComplete(result);
                }
                StatsDataManager.getInstance().recordMethodCall(result, currentMethodName, (int) (SystemClock.elapsedRealtime() - jElapsedRealtime));
            }

            @Override // io.rong.imlib.IBooleanCallback
            public void onFailure(int coreErrorCode) throws RemoteException {
                IBooleanCallback iBooleanCallback = callback;
                if (iBooleanCallback != null) {
                    iBooleanCallback.onFailure(coreErrorCode);
                }
                StatsDataManager.getInstance().recordMethodCall(false, currentMethodName, (int) (SystemClock.elapsedRealtime() - jElapsedRealtime));
            }
        });
    }

    @Override // io.rong.imlib.IHandler
    public void batchDeleteConversations(ConversationBatchDeletionParams params, final IOperationCallback callback) throws RemoteException {
        final long jElapsedRealtime = SystemClock.elapsedRealtime();
        final String currentMethodName = StatsDataManager.getInstance().getCurrentMethodName(getClass(), new Object() { // from class: io.rong.imlib.LibHandlerStub.90
        }.getClass().getEnclosingMethod());
        this.mClient.batchDeleteConversations(params, new IOperationCallback.Stub() { // from class: io.rong.imlib.LibHandlerStub.91
            @Override // io.rong.imlib.IOperationCallback
            public void onComplete() throws RemoteException {
                IOperationCallback iOperationCallback = callback;
                if (iOperationCallback != null) {
                    iOperationCallback.onComplete();
                }
                StatsDataManager.getInstance().recordMethodCall(true, currentMethodName, (int) (SystemClock.elapsedRealtime() - jElapsedRealtime));
            }

            @Override // io.rong.imlib.IOperationCallback
            public void onFailure(int coreErrorCode) throws RemoteException {
                IOperationCallback iOperationCallback = callback;
                if (iOperationCallback != null) {
                    iOperationCallback.onFailure(coreErrorCode);
                }
                StatsDataManager.getInstance().recordMethodCall(false, currentMethodName, (int) (SystemClock.elapsedRealtime() - jElapsedRealtime));
            }
        });
    }

    @Override // io.rong.imlib.IHandler
    public void getConversationNotificationStatus(final int type, final String targetId, final String channelId, final ILongCallback callback) {
        final long jElapsedRealtime = SystemClock.elapsedRealtime();
        final String currentMethodName = StatsDataManager.getInstance().getCurrentMethodName(getClass(), new Object() { // from class: io.rong.imlib.LibHandlerStub.92
        }.getClass().getEnclosingMethod());
        this.mClient.getConversationNotificationStatus(Conversation.ConversationType.setValue(type), targetId, channelId, new NativeClient.IResultCallback<Integer>() { // from class: io.rong.imlib.LibHandlerStub.93
            @Override // io.rong.imlib.NativeClient.IResultCallback
            public void onSuccess(final Integer status) {
                boolean z;
                ILongCallback iLongCallback = callback;
                if (iLongCallback != null) {
                    try {
                        iLongCallback.onComplete(status.intValue());
                        z = true;
                    } catch (Exception e) {
                        LibHandlerStub.handleRemoteException(e);
                        z = false;
                    }
                } else {
                    z = true;
                }
                StatsDataManager.getInstance().recordMethodCall(z, currentMethodName, (int) (SystemClock.elapsedRealtime() - jElapsedRealtime));
            }

            @Override // io.rong.imlib.NativeClient.IResultCallback
            public void onError(final int errorCode) {
                ILongCallback iLongCallback = callback;
                if (iLongCallback != null) {
                    try {
                        iLongCallback.onFailure(errorCode);
                    } catch (Exception e) {
                        LibHandlerStub.handleRemoteException(e);
                    }
                }
                StatsDataManager.getInstance().recordMethodCall(false, currentMethodName, (int) (SystemClock.elapsedRealtime() - jElapsedRealtime));
            }
        });
    }

    @Override // io.rong.imlib.IHandler
    public void setConversationNotificationStatus(final int type, final String targetId, final String channelId, final int level, final IOperationCallback callback) {
        final long jElapsedRealtime = SystemClock.elapsedRealtime();
        final String currentMethodName = StatsDataManager.getInstance().getCurrentMethodName(getClass(), new Object() { // from class: io.rong.imlib.LibHandlerStub.94
        }.getClass().getEnclosingMethod());
        this.mClient.setConversationNotificationStatus(Conversation.ConversationType.setValue(type), targetId, channelId, level, new NativeClient.OperationCallback() { // from class: io.rong.imlib.LibHandlerStub.95
            @Override // io.rong.imlib.NativeClient.OperationCallback
            public void onSuccess() {
                IOperationCallback iOperationCallback = callback;
                if (iOperationCallback != null) {
                    try {
                        iOperationCallback.onComplete();
                    } catch (Exception e) {
                        LibHandlerStub.handleRemoteException(e);
                    }
                }
                StatsDataManager.getInstance().recordMethodCall(true, currentMethodName, (int) (SystemClock.elapsedRealtime() - jElapsedRealtime));
            }

            @Override // io.rong.imlib.NativeClient.OperationCallback
            public void onError(final int errorCode) {
                IOperationCallback iOperationCallback = callback;
                if (iOperationCallback != null) {
                    try {
                        iOperationCallback.onFailure(errorCode);
                    } catch (Exception e) {
                        LibHandlerStub.handleRemoteException(e);
                    }
                }
                StatsDataManager.getInstance().recordMethodCall(false, currentMethodName, (int) (SystemClock.elapsedRealtime() - jElapsedRealtime));
            }
        });
    }

    @Override // io.rong.imlib.IHandler
    public void setConversationTopStatus(int typeValue, String targetId, String channelId, boolean isTop, boolean needCreate, boolean needUpdateTime, final IBooleanCallback callback) {
        Conversation.ConversationType value = Conversation.ConversationType.setValue(typeValue);
        if (value == null) {
            try {
                callback.onFailure(IRongCoreEnum.CoreErrorCode.RC_INVALID_PARAMETER_CONVERSATION_TYPE.getValue());
                return;
            } catch (RemoteException e) {
                handleRemoteException(e);
                return;
            }
        }
        final long jElapsedRealtime = SystemClock.elapsedRealtime();
        final String currentMethodName = StatsDataManager.getInstance().getCurrentMethodName(getClass(), new Object() { // from class: io.rong.imlib.LibHandlerStub.96
        }.getClass().getEnclosingMethod());
        this.mClient.setConversationToTop(value, targetId, channelId, isTop, needCreate, needUpdateTime, new IBooleanCallback.Stub() { // from class: io.rong.imlib.LibHandlerStub.97
            @Override // io.rong.imlib.IBooleanCallback
            public void onComplete(boolean result) throws RemoteException {
                IBooleanCallback iBooleanCallback = callback;
                if (iBooleanCallback != null) {
                    iBooleanCallback.onComplete(result);
                }
                StatsDataManager.getInstance().recordMethodCall(true, currentMethodName, (int) (SystemClock.elapsedRealtime() - jElapsedRealtime));
            }

            @Override // io.rong.imlib.IBooleanCallback
            public void onFailure(int coreErrorCode) throws RemoteException {
                IBooleanCallback iBooleanCallback = callback;
                if (iBooleanCallback != null) {
                    iBooleanCallback.onFailure(coreErrorCode);
                }
                StatsDataManager.getInstance().recordMethodCall(false, currentMethodName, (int) (SystemClock.elapsedRealtime() - jElapsedRealtime));
            }
        });
    }

    @Override // io.rong.imlib.IHandler
    public void setConversationsTopStatus(List<ConversationIdentifier> conversationIdentifierList, boolean isTop, boolean needCreate, final IBooleanCallback callback) throws RemoteException {
        final long jElapsedRealtime = SystemClock.elapsedRealtime();
        final String currentMethodName = StatsDataManager.getInstance().getCurrentMethodName(getClass(), new Object() { // from class: io.rong.imlib.LibHandlerStub.98
        }.getClass().getEnclosingMethod());
        this.mClient.setConversationsToTop(conversationIdentifierList, isTop, needCreate, new IBooleanCallback.Stub() { // from class: io.rong.imlib.LibHandlerStub.99
            @Override // io.rong.imlib.IBooleanCallback
            public void onComplete(boolean result) throws RemoteException {
                IBooleanCallback iBooleanCallback = callback;
                if (iBooleanCallback != null) {
                    iBooleanCallback.onComplete(result);
                }
                StatsDataManager.getInstance().recordMethodCall(true, currentMethodName, (int) (SystemClock.elapsedRealtime() - jElapsedRealtime));
            }

            @Override // io.rong.imlib.IBooleanCallback
            public void onFailure(int coreErrorCode) throws RemoteException {
                IBooleanCallback iBooleanCallback = callback;
                if (iBooleanCallback != null) {
                    iBooleanCallback.onFailure(coreErrorCode);
                }
                StatsDataManager.getInstance().recordMethodCall(false, currentMethodName, (int) (SystemClock.elapsedRealtime() - jElapsedRealtime));
            }
        });
    }

    @Override // io.rong.imlib.IHandler
    public void setConversationsToTop(List<ConversationIdentifier> conversationIdentifierList, boolean isTop, ConversationTopOption option, final IBooleanCallback callback) throws RemoteException {
        final long jElapsedRealtime = SystemClock.elapsedRealtime();
        final String currentMethodName = StatsDataManager.getInstance().getCurrentMethodName(getClass(), new Object() { // from class: io.rong.imlib.LibHandlerStub.100
        }.getClass().getEnclosingMethod());
        this.mClient.setConversationsToTop(conversationIdentifierList, isTop, option, new IBooleanCallback.Stub() { // from class: io.rong.imlib.LibHandlerStub.101
            @Override // io.rong.imlib.IBooleanCallback
            public void onComplete(boolean result) throws RemoteException {
                IBooleanCallback iBooleanCallback = callback;
                if (iBooleanCallback != null) {
                    iBooleanCallback.onComplete(result);
                }
                StatsDataManager.getInstance().recordMethodCall(true, currentMethodName, (int) (SystemClock.elapsedRealtime() - jElapsedRealtime));
            }

            @Override // io.rong.imlib.IBooleanCallback
            public void onFailure(int coreErrorCode) throws RemoteException {
                IBooleanCallback iBooleanCallback = callback;
                if (iBooleanCallback != null) {
                    iBooleanCallback.onFailure(coreErrorCode);
                }
                StatsDataManager.getInstance().recordMethodCall(false, currentMethodName, (int) (SystemClock.elapsedRealtime() - jElapsedRealtime));
            }
        });
    }

    @Override // io.rong.imlib.IHandler
    public void clearConversations(String channelId, int[] types, final IBooleanCallback callback) {
        if (types == null || types.length == 0) {
            try {
                callback.onFailure(IRongCoreEnum.CoreErrorCode.RC_INVALID_PARAMETER_CONVERSATION_TYPE.getValue());
                return;
            } catch (RemoteException e) {
                handleRemoteException(e);
                return;
            }
        }
        final long jElapsedRealtime = SystemClock.elapsedRealtime();
        final String currentMethodName = StatsDataManager.getInstance().getCurrentMethodName(getClass(), new Object() { // from class: io.rong.imlib.LibHandlerStub.102
        }.getClass().getEnclosingMethod());
        Conversation.ConversationType[] conversationTypeArr = new Conversation.ConversationType[types.length];
        for (int i = 0; i < types.length; i++) {
            conversationTypeArr[i] = Conversation.ConversationType.setValue(types[i]);
        }
        this.mClient.clearConversations(channelId, conversationTypeArr, new IBooleanCallback.Stub() { // from class: io.rong.imlib.LibHandlerStub.103
            @Override // io.rong.imlib.IBooleanCallback
            public void onComplete(boolean result) throws RemoteException {
                IBooleanCallback iBooleanCallback = callback;
                if (iBooleanCallback != null) {
                    iBooleanCallback.onComplete(result);
                }
                StatsDataManager.getInstance().recordMethodCall(true, currentMethodName, (int) (SystemClock.elapsedRealtime() - jElapsedRealtime));
            }

            @Override // io.rong.imlib.IBooleanCallback
            public void onFailure(int coreErrorCode) throws RemoteException {
                IBooleanCallback iBooleanCallback = callback;
                if (iBooleanCallback != null) {
                    iBooleanCallback.onFailure(coreErrorCode);
                }
                StatsDataManager.getInstance().recordMethodCall(false, currentMethodName, (int) (SystemClock.elapsedRealtime() - jElapsedRealtime));
            }
        });
    }

    @Override // io.rong.imlib.IHandler
    public void setNotificationQuietHours(final String startTime, final int spanMinutes, final String timeZone, final int level, final IOperationCallback callback) {
        final long jElapsedRealtime = SystemClock.elapsedRealtime();
        final String currentMethodName = StatsDataManager.getInstance().getCurrentMethodName(getClass(), new Object() { // from class: io.rong.imlib.LibHandlerStub.104
        }.getClass().getEnclosingMethod());
        this.mClient.setNotificationQuietHours(startTime, spanMinutes, timeZone, level, new NativeClient.OperationCallback() { // from class: io.rong.imlib.LibHandlerStub.105
            @Override // io.rong.imlib.NativeClient.OperationCallback
            public void onSuccess() {
                boolean z;
                IOperationCallback iOperationCallback = callback;
                if (iOperationCallback != null) {
                    try {
                        iOperationCallback.onComplete();
                        z = true;
                    } catch (Exception e) {
                        LibHandlerStub.handleRemoteException(e);
                        z = false;
                    }
                } else {
                    z = true;
                }
                StatsDataManager.getInstance().recordMethodCall(z, currentMethodName, (int) (SystemClock.elapsedRealtime() - jElapsedRealtime));
            }

            @Override // io.rong.imlib.NativeClient.OperationCallback
            public void onError(final int errorCode) {
                IOperationCallback iOperationCallback = callback;
                if (iOperationCallback != null) {
                    try {
                        iOperationCallback.onFailure(errorCode);
                    } catch (Exception e) {
                        LibHandlerStub.handleRemoteException(e);
                    }
                }
                StatsDataManager.getInstance().recordMethodCall(false, currentMethodName, (int) (SystemClock.elapsedRealtime() - jElapsedRealtime));
            }
        });
    }

    @Override // io.rong.imlib.IHandler
    public void removeNotificationQuietHours(final IOperationCallback callback) {
        final long jElapsedRealtime = SystemClock.elapsedRealtime();
        final String currentMethodName = StatsDataManager.getInstance().getCurrentMethodName(getClass(), new Object() { // from class: io.rong.imlib.LibHandlerStub.106
        }.getClass().getEnclosingMethod());
        this.mClient.removeNotificationQuietHours(new NativeClient.OperationCallback() { // from class: io.rong.imlib.LibHandlerStub.107
            @Override // io.rong.imlib.NativeClient.OperationCallback
            public void onSuccess() {
                boolean z;
                IOperationCallback iOperationCallback = callback;
                if (iOperationCallback != null) {
                    try {
                        iOperationCallback.onComplete();
                        z = true;
                    } catch (Exception e) {
                        LibHandlerStub.handleRemoteException(e);
                        z = false;
                    }
                } else {
                    z = true;
                }
                StatsDataManager.getInstance().recordMethodCall(z, currentMethodName, (int) (SystemClock.elapsedRealtime() - jElapsedRealtime));
            }

            @Override // io.rong.imlib.NativeClient.OperationCallback
            public void onError(final int errorCode) {
                IOperationCallback iOperationCallback = callback;
                if (iOperationCallback != null) {
                    try {
                        iOperationCallback.onFailure(errorCode);
                    } catch (Exception e) {
                        LibHandlerStub.handleRemoteException(e);
                    }
                }
                StatsDataManager.getInstance().recordMethodCall(false, currentMethodName, (int) (SystemClock.elapsedRealtime() - jElapsedRealtime));
            }
        });
    }

    @Override // io.rong.imlib.IHandler
    public void getNotificationQuietHours(final IGetNotificationQuietHoursCallback callback) {
        final long jElapsedRealtime = SystemClock.elapsedRealtime();
        final String currentMethodName = StatsDataManager.getInstance().getCurrentMethodName(getClass(), new Object() { // from class: io.rong.imlib.LibHandlerStub.108
        }.getClass().getEnclosingMethod());
        this.mClient.getNotificationQuietHours(new NativeClient.GetNotificationQuietHoursCallback() { // from class: io.rong.imlib.LibHandlerStub.109
            @Override // io.rong.imlib.NativeClient.GetNotificationQuietHoursCallback
            public void onSuccess(final String start, final int min, final String timeZone, final int level) {
                boolean z;
                IGetNotificationQuietHoursCallback iGetNotificationQuietHoursCallback = callback;
                if (iGetNotificationQuietHoursCallback != null) {
                    try {
                        iGetNotificationQuietHoursCallback.onSuccess(start, min, timeZone, level);
                        z = true;
                    } catch (Exception e) {
                        RLog.e(LibHandlerStub.TAG, e.toString());
                        z = false;
                    }
                } else {
                    z = true;
                }
                StatsDataManager.getInstance().recordMethodCall(z, currentMethodName, (int) (SystemClock.elapsedRealtime() - jElapsedRealtime));
            }

            @Override // io.rong.imlib.NativeClient.GetNotificationQuietHoursCallback
            public void onError(final int code) {
                IGetNotificationQuietHoursCallback iGetNotificationQuietHoursCallback = callback;
                if (iGetNotificationQuietHoursCallback != null) {
                    try {
                        iGetNotificationQuietHoursCallback.onError(code);
                    } catch (Exception e) {
                        RLog.e(LibHandlerStub.TAG, e.toString());
                    }
                }
                StatsDataManager.getInstance().recordMethodCall(false, currentMethodName, (int) (SystemClock.elapsedRealtime() - jElapsedRealtime));
            }
        });
    }

    @Override // io.rong.imlib.IHandler
    public void updateConversationInfo(int type, String targetId, String channelId, String title, String portrait, final IBooleanCallback callback) {
        final long jElapsedRealtime = SystemClock.elapsedRealtime();
        final String currentMethodName = StatsDataManager.getInstance().getCurrentMethodName(getClass(), new Object() { // from class: io.rong.imlib.LibHandlerStub.110
        }.getClass().getEnclosingMethod());
        this.mClient.updateConversationInfo(Conversation.ConversationType.setValue(type), targetId, channelId, title, portrait, new IBooleanCallback.Stub() { // from class: io.rong.imlib.LibHandlerStub.111
            @Override // io.rong.imlib.IBooleanCallback
            public void onComplete(boolean result) throws RemoteException {
                IBooleanCallback iBooleanCallback = callback;
                if (iBooleanCallback != null) {
                    iBooleanCallback.onComplete(result);
                }
                StatsDataManager.getInstance().recordMethodCall(result, currentMethodName, (int) (SystemClock.elapsedRealtime() - jElapsedRealtime));
            }

            @Override // io.rong.imlib.IBooleanCallback
            public void onFailure(int coreErrorCode) throws RemoteException {
                IBooleanCallback iBooleanCallback = callback;
                if (iBooleanCallback != null) {
                    iBooleanCallback.onFailure(coreErrorCode);
                }
                StatsDataManager.getInstance().recordMethodCall(false, currentMethodName, (int) (SystemClock.elapsedRealtime() - jElapsedRealtime));
            }
        });
    }

    @Override // io.rong.imlib.IHandler
    public void getUnreadConversationListOfTypesByBatch(final int[] types, final int countPerBatch, final IProgressResultCallback callback) throws RemoteException {
        if (callback == null) {
            return;
        }
        final long jElapsedRealtime = SystemClock.elapsedRealtime();
        final String currentMethodName = StatsDataManager.getInstance().getCurrentMethodName(getClass(), new Object() { // from class: io.rong.imlib.LibHandlerStub.112
        }.getClass().getEnclosingMethod());
        this.mClient.getUnreadConversationList(types, new IProgressResultCallback.Stub() { // from class: io.rong.imlib.LibHandlerStub.113
            @Override // io.rong.imlib.IProgressResultCallback
            public void onNext(List model) throws RemoteException {
                IProgressResultCallback iProgressResultCallback = callback;
                if (iProgressResultCallback != null) {
                    iProgressResultCallback.onNext(model);
                }
            }

            @Override // io.rong.imlib.IProgressResultCallback
            public void onComplete() throws RemoteException {
                IProgressResultCallback iProgressResultCallback = callback;
                if (iProgressResultCallback != null) {
                    iProgressResultCallback.onComplete();
                }
                StatsDataManager.getInstance().recordMethodCall(true, currentMethodName, (int) (SystemClock.elapsedRealtime() - jElapsedRealtime));
            }

            @Override // io.rong.imlib.IProgressResultCallback
            public void onFailure(int coreErrorCode) throws RemoteException {
                IProgressResultCallback iProgressResultCallback = callback;
                if (iProgressResultCallback != null) {
                    iProgressResultCallback.onComplete();
                }
                StatsDataManager.getInstance().recordMethodCall(false, currentMethodName, (int) (SystemClock.elapsedRealtime() - jElapsedRealtime));
            }
        });
    }

    @Override // io.rong.imlib.IHandler
    public void uploadMedia(final Message message, final IUploadCallback callback) {
        this.mClient.uploadMedia(message, new NativeClient.IResultProgressCallback<String>() { // from class: io.rong.imlib.LibHandlerStub.114
            @Override // io.rong.imlib.NativeClient.IResultProgressCallback
            public void onCanceled(int messageId) {
            }

            @Override // io.rong.imlib.NativeClient.IResultProgressCallback
            public void onSuccess(final String uri) {
                IUploadCallback iUploadCallback = callback;
                if (iUploadCallback != null) {
                    try {
                        iUploadCallback.onComplete(uri);
                    } catch (Exception e) {
                        LibHandlerStub.handleRemoteException(e);
                    }
                }
            }

            @Override // io.rong.imlib.NativeClient.IResultProgressCallback
            public void onProgress(final int progress) {
                IUploadCallback iUploadCallback = callback;
                if (iUploadCallback != null) {
                    try {
                        iUploadCallback.onProgress(progress);
                    } catch (Exception e) {
                        LibHandlerStub.handleRemoteException(e);
                    }
                }
            }

            @Override // io.rong.imlib.NativeClient.IResultProgressCallback
            public void onError(final int errorCode) {
                IUploadCallback iUploadCallback = callback;
                if (iUploadCallback != null) {
                    try {
                        iUploadCallback.onFailure(errorCode);
                    } catch (Exception e) {
                        LibHandlerStub.handleRemoteException(e);
                    }
                }
            }
        });
    }

    @Override // io.rong.imlib.IHandler
    public void downloadMedia(final Conversation conversation, final int type, final String mediaUrl, final IDownloadMediaCallback callback) {
        this.mClient.downloadMedia(conversation.getConversationType(), conversation.getTargetId(), type, mediaUrl, new NativeClient.IResultProgressCallback<String>() { // from class: io.rong.imlib.LibHandlerStub.115
            @Override // io.rong.imlib.NativeClient.IResultProgressCallback
            public void onCanceled(int messageId) {
            }

            @Override // io.rong.imlib.NativeClient.IResultProgressCallback
            public void onSuccess(final String localMediaPath) {
                IDownloadMediaCallback iDownloadMediaCallback = callback;
                if (iDownloadMediaCallback != null) {
                    try {
                        iDownloadMediaCallback.onComplete(localMediaPath);
                    } catch (Exception e) {
                        LibHandlerStub.handleRemoteException(e);
                    }
                }
            }

            @Override // io.rong.imlib.NativeClient.IResultProgressCallback
            public void onProgress(final int progress) {
                IDownloadMediaCallback iDownloadMediaCallback = callback;
                if (iDownloadMediaCallback != null) {
                    try {
                        iDownloadMediaCallback.onProgress(progress);
                    } catch (Exception e) {
                        LibHandlerStub.handleRemoteException(e);
                    }
                }
            }

            @Override // io.rong.imlib.NativeClient.IResultProgressCallback
            public void onError(final int errorCode) {
                IDownloadMediaCallback iDownloadMediaCallback = callback;
                if (iDownloadMediaCallback != null) {
                    try {
                        iDownloadMediaCallback.onFailure(errorCode);
                    } catch (Exception e) {
                        LibHandlerStub.handleRemoteException(e);
                    }
                }
            }
        });
    }

    @Override // io.rong.imlib.IHandler
    public void downloadMediaMessage(final Message message, final IDownloadMediaMessageCallback callback) {
        this.mClient.downloadMediaMessage(message, new NativeClient.IDownloadMediaMessageCallback<Message>() { // from class: io.rong.imlib.LibHandlerStub.116
            @Override // io.rong.imlib.NativeClient.IDownloadMediaMessageCallback
            public void onSuccess(Message message2) {
                IDownloadMediaMessageCallback iDownloadMediaMessageCallback = callback;
                if (iDownloadMediaMessageCallback != null) {
                    try {
                        iDownloadMediaMessageCallback.onComplete(message2);
                    } catch (Exception e) {
                        LibHandlerStub.handleRemoteException(e);
                    }
                }
            }

            @Override // io.rong.imlib.NativeClient.IDownloadMediaMessageCallback
            public void onProgress(int progress) {
                IDownloadMediaMessageCallback iDownloadMediaMessageCallback = callback;
                if (iDownloadMediaMessageCallback != null) {
                    try {
                        iDownloadMediaMessageCallback.onProgress(progress);
                    } catch (Exception e) {
                        LibHandlerStub.handleRemoteException(e);
                    }
                }
            }

            @Override // io.rong.imlib.NativeClient.IDownloadMediaMessageCallback
            public void onCanceled() {
                IDownloadMediaMessageCallback iDownloadMediaMessageCallback = callback;
                if (iDownloadMediaMessageCallback != null) {
                    try {
                        iDownloadMediaMessageCallback.onCanceled();
                    } catch (Exception e) {
                        LibHandlerStub.handleRemoteException(e);
                    }
                }
            }

            @Override // io.rong.imlib.NativeClient.IDownloadMediaMessageCallback
            public void onError(int code) {
                IDownloadMediaMessageCallback iDownloadMediaMessageCallback = callback;
                if (iDownloadMediaMessageCallback != null) {
                    try {
                        iDownloadMediaMessageCallback.onFailure(code);
                    } catch (Exception e) {
                        LibHandlerStub.handleRemoteException(e);
                    }
                }
            }
        });
    }

    @Override // io.rong.imlib.IHandler
    public void downloadMediaFile(final String uid, final String fileUrl, final String fileName, final String path, final IDownloadMediaFileCallback callback) {
        this.mClient.downloadMediaFile(uid, fileUrl, fileName, path, new NativeClient.IDownloadMediaFileCallback<String>() { // from class: io.rong.imlib.LibHandlerStub.117
            @Override // io.rong.imlib.NativeClient.IDownloadMediaFileCallback
            public void onFileNameChanged(String newFileName) {
                IDownloadMediaFileCallback iDownloadMediaFileCallback = callback;
                if (iDownloadMediaFileCallback == null) {
                    return;
                }
                try {
                    iDownloadMediaFileCallback.onFileNameChanged(newFileName);
                } catch (Exception e) {
                    RLog.e(LibHandlerStub.TAG, e.toString());
                }
            }

            @Override // io.rong.imlib.NativeClient.IDownloadMediaMessageCallback
            public void onSuccess(String result) {
                IDownloadMediaFileCallback iDownloadMediaFileCallback = callback;
                if (iDownloadMediaFileCallback != null) {
                    try {
                        iDownloadMediaFileCallback.onComplete(result);
                    } catch (Exception e) {
                        LibHandlerStub.handleRemoteException(e);
                    }
                }
            }

            @Override // io.rong.imlib.NativeClient.IDownloadMediaMessageCallback
            public void onProgress(int progress) {
                IDownloadMediaFileCallback iDownloadMediaFileCallback = callback;
                if (iDownloadMediaFileCallback != null) {
                    try {
                        iDownloadMediaFileCallback.onProgress(progress);
                    } catch (Exception e) {
                        LibHandlerStub.handleRemoteException(e);
                    }
                }
            }

            @Override // io.rong.imlib.NativeClient.IDownloadMediaMessageCallback
            public void onCanceled() {
                IDownloadMediaFileCallback iDownloadMediaFileCallback = callback;
                if (iDownloadMediaFileCallback != null) {
                    try {
                        iDownloadMediaFileCallback.onCanceled();
                    } catch (Exception e) {
                        LibHandlerStub.handleRemoteException(e);
                    }
                }
            }

            @Override // io.rong.imlib.NativeClient.IDownloadMediaMessageCallback
            public void onError(int code) {
                IDownloadMediaFileCallback iDownloadMediaFileCallback = callback;
                if (iDownloadMediaFileCallback != null) {
                    try {
                        iDownloadMediaFileCallback.onFailure(code);
                    } catch (Exception e) {
                        LibHandlerStub.handleRemoteException(e);
                    }
                }
            }
        });
    }

    @Override // io.rong.imlib.IHandler
    public void cancelSendMediaMessage(Message message, final IOperationCallback callback) throws RemoteException {
        MediaUploadEngine.getInstance().cancel(message.getMessageId(), new CancelCallback() { // from class: io.rong.imlib.LibHandlerStub.118
            @Override // io.rong.imlib.filetransfer.CancelCallback
            public void onCanceled(Object tag) {
                IOperationCallback iOperationCallback = callback;
                if (iOperationCallback != null) {
                    try {
                        iOperationCallback.onComplete();
                    } catch (Exception e) {
                        LibHandlerStub.handleRemoteException(e);
                    }
                }
            }

            @Override // io.rong.imlib.filetransfer.CancelCallback
            public void onError(int code) {
                IOperationCallback iOperationCallback = callback;
                if (iOperationCallback != null) {
                    try {
                        iOperationCallback.onFailure(code);
                    } catch (Exception e) {
                        LibHandlerStub.handleRemoteException(e);
                    }
                }
            }
        });
    }

    @Override // io.rong.imlib.IHandler
    public void cancelDownloadMediaMessage(Message message, final IOperationCallback callback) throws RemoteException {
        boolean zCancel = MediaDownloadEngine.getInstance().cancel(message.getMessageId());
        if (callback == null) {
            return;
        }
        if (zCancel) {
            callback.onComplete();
        } else {
            callback.onFailure(-3);
        }
    }

    @Override // io.rong.imlib.IHandler
    public void pauseTransferMediaMessage(final Message message, final IOperationCallback callback) throws RemoteException {
        boolean zPause = MediaDownloadEngine.getInstance().pause(message.getMessageId());
        if (callback == null) {
            return;
        }
        if (zPause) {
            callback.onComplete();
        } else {
            callback.onFailure(-3);
        }
    }

    @Override // io.rong.imlib.IHandler
    public void pauseTransferMediaFile(final String tag, final IOperationCallback callback) throws RemoteException {
        if (MediaDownloadEngine.getInstance().pause(tag)) {
            callback.onComplete();
        } else {
            callback.onFailure(-3);
        }
    }

    @Override // io.rong.imlib.IHandler
    public boolean getFileDownloadingStatus(String uid) {
        return MediaDownloadEngine.getInstance().getFileDownloadingStatus(uid);
    }

    @Override // io.rong.imlib.IHandler
    public void getDownloadInfo(final String tag, final IResultCallback callback) throws RemoteException {
        if (callback == null) {
            return;
        }
        RLog.d("getDownloadInfo", "ipc getDownloadInfo");
        try {
            RLog.d("getDownloadInfo", "ipc getDownloadInfo start");
            callback.onComplete(new RemoteModelWrap(MediaDownloadEngine.getInstance().getDownloadInfo(tag)));
            RLog.d("getDownloadInfo", "ipc getDownloadInfo end");
        } catch (RemoteException e) {
            handleRemoteException(e);
        }
    }

    @Override // io.rong.imlib.IHandler
    public void supportResumeBrokenTransfer(String url, final IBooleanCallback callback) throws JSONException, ProtocolException {
        HashMap map = new HashMap();
        if (RongCoreClientImpl.isPrivateSDK()) {
            MediaUploadAuthorInfo auth = MediaDownloadEngine.getInstance().getAuth(FileUtils.getUrlFileName(url, ""), url, NavigationClient.getInstance().getEnv());
            if (auth == null) {
                FwLog.info(FwLog.LogTag.L_MEDIA_S, FwLog.param("url", url).add("error", "auth timeout"));
            } else {
                String token = auth.getToken();
                if (!TextUtils.isEmpty(token)) {
                    map.put("authorization", token);
                } else if (auth.getDownloadAuthInfo() != null && auth.getDownloadAuthInfo().getType() == 1) {
                    url = auth.getDownloadAuthInfo().getUrl();
                }
            }
        }
        MediaDownloadEngine.getInstance().checkSupportResumeTransfer(url, map, new Action1<Boolean>() { // from class: io.rong.imlib.LibHandlerStub.119
            @Override // io.rong.common.utils.function.Action1
            public void call(Boolean aBoolean) {
                try {
                    callback.onComplete(aBoolean.booleanValue());
                } catch (RemoteException e) {
                    throw new RuntimeException(e);
                }
            }
        });
    }

    @Override // io.rong.imlib.IHandler
    public void cancelAllDownloadMediaMessage(IOperationCallback callback) throws RemoteException {
        try {
            MediaDownloadEngine.getInstance().cancelAll();
            if (callback != null) {
                callback.onComplete();
            }
        } catch (Exception e) {
            RLog.e(TAG, "cancelAllDownloadMediaMessage", e);
            if (callback != null) {
                try {
                    callback.onFailure(-1);
                } catch (Exception e2) {
                    handleRemoteException(e2);
                }
            }
        }
    }

    @Override // io.rong.imlib.IHandler
    public long getDeltaTime() {
        return this.mClient.getDeltaTime();
    }

    @Override // io.rong.imlib.IHandler
    public void recallMessage(final String objectName, final byte[] content, final String pushContent, final Message message, final boolean disablePush, final IOperationCallback callback) {
        final long jElapsedRealtime = SystemClock.elapsedRealtime();
        final String currentMethodName = StatsDataManager.getInstance().getCurrentMethodName(getClass(), new Object() { // from class: io.rong.imlib.LibHandlerStub.120
        }.getClass().getEnclosingMethod());
        this.mClient.recallMessage(objectName, content, pushContent, message, disablePush, new NativeClient.OperationCallback() { // from class: io.rong.imlib.LibHandlerStub.121
            @Override // io.rong.imlib.NativeClient.OperationCallback
            public void onSuccess() {
                boolean z;
                IOperationCallback iOperationCallback = callback;
                if (iOperationCallback != null) {
                    try {
                        iOperationCallback.onComplete();
                        z = true;
                    } catch (Exception e) {
                        LibHandlerStub.handleRemoteException(e);
                        z = false;
                    }
                } else {
                    z = true;
                }
                StatsDataManager.getInstance().recordMethodCall(z, currentMethodName, (int) (SystemClock.elapsedRealtime() - jElapsedRealtime));
            }

            @Override // io.rong.imlib.NativeClient.OperationCallback
            public void onError(int code) {
                IOperationCallback iOperationCallback = callback;
                if (iOperationCallback != null) {
                    try {
                        iOperationCallback.onFailure(code);
                    } catch (Exception e) {
                        LibHandlerStub.handleRemoteException(e);
                    }
                }
                StatsDataManager.getInstance().recordMethodCall(false, currentMethodName, (int) (SystemClock.elapsedRealtime() - jElapsedRealtime));
            }
        });
    }

    @Override // io.rong.imlib.IHandler
    public void addToBlacklist(final String userId, final IOperationCallback callback) {
        final long jElapsedRealtime = SystemClock.elapsedRealtime();
        final String currentMethodName = StatsDataManager.getInstance().getCurrentMethodName(getClass(), new Object() { // from class: io.rong.imlib.LibHandlerStub.122
        }.getClass().getEnclosingMethod());
        this.mClient.addToBlacklist(userId, new NativeClient.OperationCallback() { // from class: io.rong.imlib.LibHandlerStub.123
            @Override // io.rong.imlib.NativeClient.OperationCallback
            public void onSuccess() {
                boolean z;
                IOperationCallback iOperationCallback = callback;
                if (iOperationCallback != null) {
                    try {
                        iOperationCallback.onComplete();
                        z = true;
                    } catch (Exception e) {
                        LibHandlerStub.handleRemoteException(e);
                        z = false;
                    }
                } else {
                    z = true;
                }
                StatsDataManager.getInstance().recordMethodCall(z, currentMethodName, (int) (SystemClock.elapsedRealtime() - jElapsedRealtime));
            }

            @Override // io.rong.imlib.NativeClient.OperationCallback
            public void onError(final int code) {
                IOperationCallback iOperationCallback = callback;
                if (iOperationCallback != null) {
                    try {
                        iOperationCallback.onFailure(code);
                    } catch (Exception e) {
                        LibHandlerStub.handleRemoteException(e);
                    }
                }
                StatsDataManager.getInstance().recordMethodCall(false, currentMethodName, (int) (SystemClock.elapsedRealtime() - jElapsedRealtime));
            }
        });
    }

    @Override // io.rong.imlib.IHandler
    public void removeFromBlacklist(final String userId, final IOperationCallback callback) {
        final long jElapsedRealtime = SystemClock.elapsedRealtime();
        final String currentMethodName = StatsDataManager.getInstance().getCurrentMethodName(getClass(), new Object() { // from class: io.rong.imlib.LibHandlerStub.124
        }.getClass().getEnclosingMethod());
        this.mClient.removeFromBlacklist(userId, new NativeClient.OperationCallback() { // from class: io.rong.imlib.LibHandlerStub.125
            @Override // io.rong.imlib.NativeClient.OperationCallback
            public void onSuccess() {
                boolean z;
                IOperationCallback iOperationCallback = callback;
                if (iOperationCallback != null) {
                    try {
                        iOperationCallback.onComplete();
                        z = true;
                    } catch (Exception e) {
                        LibHandlerStub.handleRemoteException(e);
                        z = false;
                    }
                } else {
                    z = true;
                }
                StatsDataManager.getInstance().recordMethodCall(z, currentMethodName, (int) (SystemClock.elapsedRealtime() - jElapsedRealtime));
            }

            @Override // io.rong.imlib.NativeClient.OperationCallback
            public void onError(final int code) {
                IOperationCallback iOperationCallback = callback;
                if (iOperationCallback != null) {
                    try {
                        iOperationCallback.onFailure(code);
                    } catch (Exception e) {
                        LibHandlerStub.handleRemoteException(e);
                    }
                }
                StatsDataManager.getInstance().recordMethodCall(false, currentMethodName, (int) (SystemClock.elapsedRealtime() - jElapsedRealtime));
            }
        });
    }

    @Override // io.rong.imlib.IHandler
    public void getTextMessageDraft(Conversation conversation, final IStringCallback callback) {
        final long jElapsedRealtime = SystemClock.elapsedRealtime();
        final String currentMethodName = StatsDataManager.getInstance().getCurrentMethodName(getClass(), new Object() { // from class: io.rong.imlib.LibHandlerStub.126
        }.getClass().getEnclosingMethod());
        this.mClient.getTextMessageDraft(conversation.getConversationType(), conversation.getTargetId(), conversation.getChannelId(), new IStringCallback.Stub() { // from class: io.rong.imlib.LibHandlerStub.127
            @Override // io.rong.imlib.IStringCallback
            public void onComplete(String string) throws RemoteException {
                IStringCallback iStringCallback = callback;
                if (iStringCallback != null) {
                    iStringCallback.onComplete(string);
                }
                StatsDataManager.getInstance().recordMethodCall(true, currentMethodName, (int) (SystemClock.elapsedRealtime() - jElapsedRealtime));
            }

            @Override // io.rong.imlib.IStringCallback
            public void onFailure(int coreErrorCode) throws RemoteException {
                IStringCallback iStringCallback = callback;
                if (iStringCallback != null) {
                    iStringCallback.onFailure(coreErrorCode);
                }
                StatsDataManager.getInstance().recordMethodCall(false, currentMethodName, (int) (SystemClock.elapsedRealtime() - jElapsedRealtime));
            }
        });
    }

    @Override // io.rong.imlib.IHandler
    public void saveTextMessageDraft(Conversation conversation, String content, final IBooleanCallback callback) {
        final long jElapsedRealtime = SystemClock.elapsedRealtime();
        final String currentMethodName = StatsDataManager.getInstance().getCurrentMethodName(getClass(), new Object() { // from class: io.rong.imlib.LibHandlerStub.128
        }.getClass().getEnclosingMethod());
        this.mClient.saveTextMessageDraft(conversation.getConversationType(), conversation.getTargetId(), conversation.getChannelId(), content, new IBooleanCallback.Stub() { // from class: io.rong.imlib.LibHandlerStub.129
            @Override // io.rong.imlib.IBooleanCallback
            public void onComplete(boolean result) throws RemoteException {
                IBooleanCallback iBooleanCallback = callback;
                if (iBooleanCallback != null) {
                    iBooleanCallback.onComplete(result);
                }
                StatsDataManager.getInstance().recordMethodCall(result, currentMethodName, (int) (SystemClock.elapsedRealtime() - jElapsedRealtime));
            }

            @Override // io.rong.imlib.IBooleanCallback
            public void onFailure(int coreErrorCode) throws RemoteException {
                IBooleanCallback iBooleanCallback = callback;
                if (iBooleanCallback != null) {
                    iBooleanCallback.onFailure(coreErrorCode);
                }
                StatsDataManager.getInstance().recordMethodCall(false, currentMethodName, (int) (SystemClock.elapsedRealtime() - jElapsedRealtime));
            }
        });
    }

    @Override // io.rong.imlib.IHandler
    public void clearTextMessageDraft(Conversation conversation, final IBooleanCallback callback) {
        final long jElapsedRealtime = SystemClock.elapsedRealtime();
        final String currentMethodName = StatsDataManager.getInstance().getCurrentMethodName(getClass(), new Object() { // from class: io.rong.imlib.LibHandlerStub.130
        }.getClass().getEnclosingMethod());
        this.mClient.clearTextMessageDraft(conversation.getConversationType(), conversation.getTargetId(), conversation.getChannelId(), new IBooleanCallback.Stub() { // from class: io.rong.imlib.LibHandlerStub.131
            @Override // io.rong.imlib.IBooleanCallback
            public void onComplete(boolean result) throws RemoteException {
                IBooleanCallback iBooleanCallback = callback;
                if (iBooleanCallback != null) {
                    iBooleanCallback.onComplete(result);
                }
                StatsDataManager.getInstance().recordMethodCall(result, currentMethodName, (int) (SystemClock.elapsedRealtime() - jElapsedRealtime));
            }

            @Override // io.rong.imlib.IBooleanCallback
            public void onFailure(int coreErrorCode) throws RemoteException {
                IBooleanCallback iBooleanCallback = callback;
                if (iBooleanCallback != null) {
                    iBooleanCallback.onFailure(coreErrorCode);
                }
                StatsDataManager.getInstance().recordMethodCall(false, currentMethodName, (int) (SystemClock.elapsedRealtime() - jElapsedRealtime));
            }
        });
    }

    @Override // io.rong.imlib.IHandler
    public void getBlacklist(final IStringCallback callback) {
        final long jElapsedRealtime = SystemClock.elapsedRealtime();
        final String currentMethodName = StatsDataManager.getInstance().getCurrentMethodName(getClass(), new Object() { // from class: io.rong.imlib.LibHandlerStub.132
        }.getClass().getEnclosingMethod());
        this.mClient.getBlacklist(new IStringCallback.Stub() { // from class: io.rong.imlib.LibHandlerStub.133
            @Override // io.rong.imlib.IStringCallback
            public void onComplete(String string) throws RemoteException {
                IStringCallback iStringCallback = callback;
                if (iStringCallback != null) {
                    iStringCallback.onComplete(string);
                }
                StatsDataManager.getInstance().recordMethodCall(true, currentMethodName, (int) (SystemClock.elapsedRealtime() - jElapsedRealtime));
            }

            @Override // io.rong.imlib.IStringCallback
            public void onFailure(int coreErrorCode) throws RemoteException {
                IStringCallback iStringCallback = callback;
                if (iStringCallback != null) {
                    iStringCallback.onFailure(coreErrorCode);
                }
                StatsDataManager.getInstance().recordMethodCall(false, currentMethodName, (int) (SystemClock.elapsedRealtime() - jElapsedRealtime));
            }
        });
    }

    @Override // io.rong.imlib.IHandler
    public void getBlacklistStatus(final String userId, final IIntegerCallback callback) {
        final long jElapsedRealtime = SystemClock.elapsedRealtime();
        final String currentMethodName = StatsDataManager.getInstance().getCurrentMethodName(getClass(), new Object() { // from class: io.rong.imlib.LibHandlerStub.134
        }.getClass().getEnclosingMethod());
        this.mClient.getBlacklistStatus(userId, new NativeClient.IResultCallback<NativeClient.BlacklistStatus>() { // from class: io.rong.imlib.LibHandlerStub.135
            @Override // io.rong.imlib.NativeClient.IResultCallback
            public void onSuccess(final NativeClient.BlacklistStatus blacklistStatus) {
                boolean z;
                IIntegerCallback iIntegerCallback = callback;
                if (iIntegerCallback != null) {
                    try {
                        iIntegerCallback.onComplete(blacklistStatus.getValue());
                        z = true;
                    } catch (Exception e) {
                        LibHandlerStub.handleRemoteException(e);
                        z = false;
                    }
                } else {
                    z = true;
                }
                StatsDataManager.getInstance().recordMethodCall(z, currentMethodName, (int) (SystemClock.elapsedRealtime() - jElapsedRealtime));
            }

            @Override // io.rong.imlib.NativeClient.IResultCallback
            public void onError(final int code) {
                IIntegerCallback iIntegerCallback = callback;
                if (iIntegerCallback != null) {
                    try {
                        iIntegerCallback.onFailure(code);
                    } catch (Exception e) {
                        LibHandlerStub.handleRemoteException(e);
                    }
                }
                StatsDataManager.getInstance().recordMethodCall(false, currentMethodName, (int) (SystemClock.elapsedRealtime() - jElapsedRealtime));
            }
        });
    }

    @Override // io.rong.imlib.IHandler
    public void getMediaUploadAuthorInfo(String fileName, String url, final IResultCallback callback) throws JSONException, RemoteException {
        try {
            String string = "";
            if (RongCoreClientImpl.isPrivateSDK()) {
                JSONObject jSONObject = new JSONObject();
                try {
                    jSONObject.put(ITrustedSignatureModule.SIGN_PARAM_KEY_SIGN_ENV, NavigationClient.getInstance().getEnv());
                } catch (JSONException e) {
                    io.rong.common.RLog.e(TAG, "getAuth env error", e);
                }
                string = jSONObject.toString();
            }
            MediaDownloadEngine.getInstance().getAuthAsync(this.mClient.getNativeObj(), FtConst.MediaType.MEDIA_TYPE_FILE.getValue(), fileName, "", "", url, string, new NativeClient.IResultCallback<MediaUploadAuthorInfo>() { // from class: io.rong.imlib.LibHandlerStub.136
                @Override // io.rong.imlib.NativeClient.IResultCallback
                public void onSuccess(MediaUploadAuthorInfo mediaUploadAuthorInfo) {
                    IResultCallback iResultCallback = callback;
                    if (iResultCallback != null) {
                        try {
                            iResultCallback.onComplete(new RemoteModelWrap(mediaUploadAuthorInfo));
                        } catch (Exception e2) {
                            LibHandlerStub.handleRemoteException(e2);
                        }
                    }
                }

                @Override // io.rong.imlib.NativeClient.IResultCallback
                public void onError(int code) {
                    IResultCallback iResultCallback = callback;
                    if (iResultCallback != null) {
                        try {
                            iResultCallback.onFailure(code);
                        } catch (Exception e2) {
                            LibHandlerStub.handleRemoteException(e2);
                        }
                    }
                }
            });
        } catch (RuntimeException e2) {
            handleRuntimeException(e2);
        }
    }

    @Override // io.rong.imlib.IHandler
    public void updateMessageReceiptStatus(String targetId, int categoryId, String channelId, long timestamp, final IBooleanCallback callback) {
        final long jElapsedRealtime = SystemClock.elapsedRealtime();
        final String currentMethodName = StatsDataManager.getInstance().getCurrentMethodName(getClass(), new Object() { // from class: io.rong.imlib.LibHandlerStub.137
        }.getClass().getEnclosingMethod());
        this.mClient.updateMessageReceiptStatus(targetId, categoryId, channelId, timestamp, new IBooleanCallback.Stub() { // from class: io.rong.imlib.LibHandlerStub.138
            @Override // io.rong.imlib.IBooleanCallback
            public void onComplete(boolean result) throws RemoteException {
                IBooleanCallback iBooleanCallback = callback;
                if (iBooleanCallback != null) {
                    iBooleanCallback.onComplete(result);
                }
                StatsDataManager.getInstance().recordMethodCall(result, currentMethodName, (int) (SystemClock.elapsedRealtime() - jElapsedRealtime));
            }

            @Override // io.rong.imlib.IBooleanCallback
            public void onFailure(int coreErrorCode) throws RemoteException {
                IBooleanCallback iBooleanCallback = callback;
                if (iBooleanCallback != null) {
                    iBooleanCallback.onFailure(coreErrorCode);
                }
                StatsDataManager.getInstance().recordMethodCall(false, currentMethodName, (int) (SystemClock.elapsedRealtime() - jElapsedRealtime));
            }
        });
    }

    @Override // io.rong.imlib.IHandler
    public void clearUnreadByReceipt(int conversationType, String targetId, String channelId, long timestamp, final IBooleanCallback callback) {
        final long jElapsedRealtime = SystemClock.elapsedRealtime();
        final String currentMethodName = StatsDataManager.getInstance().getCurrentMethodName(getClass(), new Object() { // from class: io.rong.imlib.LibHandlerStub.139
        }.getClass().getEnclosingMethod());
        this.mClient.clearUnreadByReceipt(conversationType, targetId, channelId, timestamp, new IBooleanCallback.Stub() { // from class: io.rong.imlib.LibHandlerStub.140
            @Override // io.rong.imlib.IBooleanCallback
            public void onComplete(boolean result) throws RemoteException {
                IBooleanCallback iBooleanCallback = callback;
                if (iBooleanCallback != null) {
                    iBooleanCallback.onComplete(result);
                }
                StatsDataManager.getInstance().recordMethodCall(result, currentMethodName, (int) (SystemClock.elapsedRealtime() - jElapsedRealtime));
            }

            @Override // io.rong.imlib.IBooleanCallback
            public void onFailure(int coreErrorCode) throws RemoteException {
                IBooleanCallback iBooleanCallback = callback;
                if (iBooleanCallback != null) {
                    iBooleanCallback.onFailure(coreErrorCode);
                }
                StatsDataManager.getInstance().recordMethodCall(false, currentMethodName, (int) (SystemClock.elapsedRealtime() - jElapsedRealtime));
            }
        });
    }

    @Override // io.rong.imlib.IHandler
    public long getSendTimeByMessageId(int messageId) {
        long jElapsedRealtime = SystemClock.elapsedRealtime();
        String currentMethodName = StatsDataManager.getInstance().getCurrentMethodName(getClass(), new Object() { // from class: io.rong.imlib.LibHandlerStub.141
        }.getClass().getEnclosingMethod());
        long sendTimeByMessageId = this.mClient.getSendTimeByMessageId(messageId);
        StatsDataManager.getInstance().recordMethodCall(sendTimeByMessageId > 0, currentMethodName, (int) (SystemClock.elapsedRealtime() - jElapsedRealtime));
        return sendTimeByMessageId;
    }

    @Override // io.rong.imlib.IHandler
    public void getVoIPKey(int engineType, String channelName, String extra, final IStringCallback callback) {
        final long jElapsedRealtime = SystemClock.elapsedRealtime();
        final String currentMethodName = StatsDataManager.getInstance().getCurrentMethodName(getClass(), new Object() { // from class: io.rong.imlib.LibHandlerStub.142
        }.getClass().getEnclosingMethod());
        this.mClient.getVoIPKey(engineType, channelName, extra, new NativeClient.IResultCallback<String>() { // from class: io.rong.imlib.LibHandlerStub.143
            @Override // io.rong.imlib.NativeClient.IResultCallback
            public void onSuccess(final String s) {
                boolean z;
                IStringCallback iStringCallback = callback;
                if (iStringCallback != null) {
                    try {
                        iStringCallback.onComplete(s);
                        z = true;
                    } catch (Exception e) {
                        LibHandlerStub.handleRemoteException(e);
                        z = false;
                    }
                } else {
                    z = true;
                }
                StatsDataManager.getInstance().recordMethodCall(z, currentMethodName, (int) (SystemClock.elapsedRealtime() - jElapsedRealtime));
            }

            @Override // io.rong.imlib.NativeClient.IResultCallback
            public void onError(final int code) {
                IStringCallback iStringCallback = callback;
                if (iStringCallback != null) {
                    try {
                        iStringCallback.onFailure(code);
                    } catch (Exception e) {
                        LibHandlerStub.handleRemoteException(e);
                    }
                }
                StatsDataManager.getInstance().recordMethodCall(false, currentMethodName, (int) (SystemClock.elapsedRealtime() - jElapsedRealtime));
            }
        });
    }

    @Override // io.rong.imlib.IHandler
    public String getVoIPCallInfo() {
        return this.mClient.getVoIPCallInfo();
    }

    @Override // io.rong.imlib.IHandler
    public boolean isGzipEnabled() {
        return this.mClient.isGzipEnabled();
    }

    @Override // io.rong.imlib.IHandler
    public String getCurrentUserId() {
        return this.mClient.getCurrentUserId();
    }

    @Override // io.rong.imlib.IHandler
    public String getNavPreferenceValue(String navPreferenceKey) throws RemoteException {
        if (TextUtils.isEmpty(navPreferenceKey)) {
            RLog.d(TAG, "getNavJson key parameter null");
            return "";
        }
        return this.mClient.getNavPreferenceValue(navPreferenceKey);
    }

    @Override // io.rong.imlib.IHandler
    public void requestNav(String appKey, String token, boolean notify, int reason) throws RemoteException {
        RLog.i(TAG, "requestNav reason " + reason);
        ConnectionService.getInstance().updateConnectReason(reason);
        ConnectionService.getInstance().requestNavi(true, "");
    }

    @Override // io.rong.imlib.IHandler
    public void addNaviObserver(final INavigationObserver observer) throws RemoteException {
        NavigationClient.getInstance().addObserver(new NavigationObserver() { // from class: io.rong.imlib.LibHandlerStub.144
            @Override // io.rong.imlib.navigation.NavigationObserver
            public void onSuccess(String userId) {
                INavigationObserver iNavigationObserver = observer;
                if (iNavigationObserver != null) {
                    try {
                        iNavigationObserver.onSuccess(userId);
                    } catch (RemoteException unused) {
                    }
                }
            }

            @Override // io.rong.imlib.navigation.NavigationObserver
            public void onUpdate(String reason) {
                INavigationObserver iNavigationObserver = observer;
                if (iNavigationObserver != null) {
                    try {
                        iNavigationObserver.onUpdate(reason);
                    } catch (RemoteException unused) {
                    }
                }
            }

            @Override // io.rong.imlib.navigation.NavigationObserver
            public void onError(String userId, int errorCode) {
                INavigationObserver iNavigationObserver = observer;
                if (iNavigationObserver != null) {
                    try {
                        iNavigationObserver.onError(userId, errorCode);
                    } catch (RemoteException unused) {
                    }
                }
            }
        });
    }

    @Override // io.rong.imlib.IHandler
    public void setInitOption(InitOption initOption) {
        ConnectionService.getInstance().setInitOption(initOption);
        HeartBeatManager.getInstance().updatePingTimeoutNumbers(initOption);
        this.mClient.setInitOption(initOption);
    }

    @Override // io.rong.imlib.IHandler
    public boolean setMessageContent(int messageId, byte[] messageContent, String objectName, String searchWord) {
        long jElapsedRealtime = SystemClock.elapsedRealtime();
        String currentMethodName = StatsDataManager.getInstance().getCurrentMethodName(getClass(), new Object() { // from class: io.rong.imlib.LibHandlerStub.145
        }.getClass().getEnclosingMethod());
        boolean messageContent2 = this.mClient.setMessageContent(messageId, messageContent, objectName, searchWord);
        StatsDataManager.getInstance().recordMethodCall(messageContent2, currentMethodName, (int) (SystemClock.elapsedRealtime() - jElapsedRealtime));
        return messageContent2;
    }

    @Override // io.rong.imlib.IHandler
    public boolean updateReadReceiptRequestInfo(String msgUId, String info) {
        if (msgUId == null || info == null) {
            RLog.d(TAG, "updateReadReceiptRequestInfo parameter error");
            return false;
        }
        long jElapsedRealtime = SystemClock.elapsedRealtime();
        String currentMethodName = StatsDataManager.getInstance().getCurrentMethodName(getClass(), new Object() { // from class: io.rong.imlib.LibHandlerStub.146
        }.getClass().getEnclosingMethod());
        boolean zUpdateReadReceiptRequestInfo = this.mClient.updateReadReceiptRequestInfo(msgUId, info);
        StatsDataManager.getInstance().recordMethodCall(zUpdateReadReceiptRequestInfo, currentMethodName, (int) (SystemClock.elapsedRealtime() - jElapsedRealtime));
        return zUpdateReadReceiptRequestInfo;
    }

    @Override // io.rong.imlib.IHandler
    public void registerCmdMsgType(String objName) {
        this.mClient.registerCmdMsgType(objName);
    }

    @Override // io.rong.imlib.IHandler
    public void registerCmdMsgTypes(List<String> objNameList) throws RemoteException {
        this.mClient.registerCmdMsgType(objNameList);
    }

    @Override // io.rong.imlib.IHandler
    public void registerDeleteMessageType(List<String> objNames) {
        this.mClient.registerDeleteMessageType(objNames);
    }

    @Override // io.rong.imlib.IHandler
    public void searchMessages(String targetId, int conversationType, String channelId, String keyword, int count, long timestamp, final IProgressResultCallback callback) {
        final long jElapsedRealtime = SystemClock.elapsedRealtime();
        final String currentMethodName = StatsDataManager.getInstance().getCurrentMethodName(getClass(), new Object() { // from class: io.rong.imlib.LibHandlerStub.147
        }.getClass().getEnclosingMethod());
        this.mClient.searchMessages(targetId, Conversation.ConversationType.setValue(conversationType), channelId, keyword, count, timestamp, new IProgressResultCallback.Stub() { // from class: io.rong.imlib.LibHandlerStub.148
            @Override // io.rong.imlib.IProgressResultCallback
            public void onNext(List model) throws RemoteException {
                IProgressResultCallback iProgressResultCallback = callback;
                if (iProgressResultCallback != null) {
                    iProgressResultCallback.onNext(model);
                }
            }

            @Override // io.rong.imlib.IProgressResultCallback
            public void onComplete() throws RemoteException {
                IProgressResultCallback iProgressResultCallback = callback;
                if (iProgressResultCallback != null) {
                    iProgressResultCallback.onComplete();
                }
                StatsDataManager.getInstance().recordMethodCall(true, currentMethodName, (int) (SystemClock.elapsedRealtime() - jElapsedRealtime));
            }

            @Override // io.rong.imlib.IProgressResultCallback
            public void onFailure(int coreErrorCode) throws RemoteException {
                IProgressResultCallback iProgressResultCallback = callback;
                if (iProgressResultCallback != null) {
                    iProgressResultCallback.onFailure(coreErrorCode);
                }
                StatsDataManager.getInstance().recordMethodCall(false, currentMethodName, (int) (SystemClock.elapsedRealtime() - jElapsedRealtime));
            }
        });
    }

    @Override // io.rong.imlib.IHandler
    public void searchMessagesByUser(String targetId, int conversationType, String channelId, String userId, int count, long timestamp, final IProgressResultCallback callback) {
        final long jElapsedRealtime = SystemClock.elapsedRealtime();
        final String currentMethodName = StatsDataManager.getInstance().getCurrentMethodName(getClass(), new Object() { // from class: io.rong.imlib.LibHandlerStub.149
        }.getClass().getEnclosingMethod());
        this.mClient.searchMessagesByUser(targetId, Conversation.ConversationType.setValue(conversationType), channelId, userId, count, timestamp, new IProgressResultCallback.Stub() { // from class: io.rong.imlib.LibHandlerStub.150
            @Override // io.rong.imlib.IProgressResultCallback
            public void onNext(List model) throws RemoteException {
                IProgressResultCallback iProgressResultCallback = callback;
                if (iProgressResultCallback != null) {
                    iProgressResultCallback.onNext(model);
                }
            }

            @Override // io.rong.imlib.IProgressResultCallback
            public void onComplete() throws RemoteException {
                IProgressResultCallback iProgressResultCallback = callback;
                if (iProgressResultCallback != null) {
                    iProgressResultCallback.onComplete();
                }
                StatsDataManager.getInstance().recordMethodCall(true, currentMethodName, (int) (SystemClock.elapsedRealtime() - jElapsedRealtime));
            }

            @Override // io.rong.imlib.IProgressResultCallback
            public void onFailure(int coreErrorCode) throws RemoteException {
                IProgressResultCallback iProgressResultCallback = callback;
                if (iProgressResultCallback != null) {
                    iProgressResultCallback.onFailure(coreErrorCode);
                }
                StatsDataManager.getInstance().recordMethodCall(false, currentMethodName, (int) (SystemClock.elapsedRealtime() - jElapsedRealtime));
            }
        });
    }

    @Override // io.rong.imlib.IHandler
    public void searchMessagesForChannels(String targetId, int conversationType, String[] channelId, String keyword, int limit, long timestamp, final IProgressResultCallback callback) throws RemoteException {
        final long jElapsedRealtime = SystemClock.elapsedRealtime();
        final String currentMethodName = StatsDataManager.getInstance().getCurrentMethodName(getClass(), new Object() { // from class: io.rong.imlib.LibHandlerStub.151
        }.getClass().getEnclosingMethod());
        this.mClient.searchMessagesForChannels(targetId, Conversation.ConversationType.setValue(conversationType), channelId, keyword, limit, timestamp, new IProgressResultCallback.Stub() { // from class: io.rong.imlib.LibHandlerStub.152
            @Override // io.rong.imlib.IProgressResultCallback
            public void onNext(List model) throws RemoteException {
                IProgressResultCallback iProgressResultCallback = callback;
                if (iProgressResultCallback != null) {
                    iProgressResultCallback.onNext(model);
                }
            }

            @Override // io.rong.imlib.IProgressResultCallback
            public void onComplete() throws RemoteException {
                IProgressResultCallback iProgressResultCallback = callback;
                if (iProgressResultCallback != null) {
                    iProgressResultCallback.onComplete();
                }
                StatsDataManager.getInstance().recordMethodCall(true, currentMethodName, (int) (SystemClock.elapsedRealtime() - jElapsedRealtime));
            }

            @Override // io.rong.imlib.IProgressResultCallback
            public void onFailure(int coreErrorCode) throws RemoteException {
                IProgressResultCallback iProgressResultCallback = callback;
                if (iProgressResultCallback != null) {
                    iProgressResultCallback.onComplete();
                }
                StatsDataManager.getInstance().recordMethodCall(false, currentMethodName, (int) (SystemClock.elapsedRealtime() - jElapsedRealtime));
            }
        });
    }

    @Override // io.rong.imlib.IHandler
    public void searchMessagesByUserForChannels(String targetId, int conversationType, String[] channelIds, String userId, int limit, long timestamp, final IProgressResultCallback callback) throws RemoteException {
        final long jElapsedRealtime = SystemClock.elapsedRealtime();
        final String currentMethodName = StatsDataManager.getInstance().getCurrentMethodName(getClass(), new Object() { // from class: io.rong.imlib.LibHandlerStub.153
        }.getClass().getEnclosingMethod());
        this.mClient.searchMessagesByUserForChannel(targetId, Conversation.ConversationType.setValue(conversationType), channelIds, userId, limit, timestamp, new IProgressResultCallback.Stub() { // from class: io.rong.imlib.LibHandlerStub.154
            @Override // io.rong.imlib.IProgressResultCallback
            public void onNext(List model) throws RemoteException {
                IProgressResultCallback iProgressResultCallback = callback;
                if (iProgressResultCallback != null) {
                    iProgressResultCallback.onNext(model);
                }
            }

            @Override // io.rong.imlib.IProgressResultCallback
            public void onComplete() throws RemoteException {
                IProgressResultCallback iProgressResultCallback = callback;
                if (iProgressResultCallback != null) {
                    iProgressResultCallback.onComplete();
                }
                StatsDataManager.getInstance().recordMethodCall(true, currentMethodName, (int) (SystemClock.elapsedRealtime() - jElapsedRealtime));
            }

            @Override // io.rong.imlib.IProgressResultCallback
            public void onFailure(int coreErrorCode) throws RemoteException {
                IProgressResultCallback iProgressResultCallback = callback;
                if (iProgressResultCallback != null) {
                    iProgressResultCallback.onComplete();
                }
                StatsDataManager.getInstance().recordMethodCall(false, currentMethodName, (int) (SystemClock.elapsedRealtime() - jElapsedRealtime));
            }
        });
    }

    @Override // io.rong.imlib.IHandler
    public void searchMessagesByUserForAllChannel(String targetId, int conversationType, String userId, int limit, long timestamp, final IProgressResultCallback callback) throws RemoteException {
        final long jElapsedRealtime = SystemClock.elapsedRealtime();
        final String currentMethodName = StatsDataManager.getInstance().getCurrentMethodName(getClass(), new Object() { // from class: io.rong.imlib.LibHandlerStub.155
        }.getClass().getEnclosingMethod());
        this.mClient.searchMessagesByUserForAllChannels(targetId, Conversation.ConversationType.setValue(conversationType), userId, limit, timestamp, new IProgressResultCallback.Stub() { // from class: io.rong.imlib.LibHandlerStub.156
            @Override // io.rong.imlib.IProgressResultCallback
            public void onNext(List model) throws RemoteException {
                IProgressResultCallback iProgressResultCallback = callback;
                if (iProgressResultCallback != null) {
                    iProgressResultCallback.onNext(model);
                }
            }

            @Override // io.rong.imlib.IProgressResultCallback
            public void onComplete() throws RemoteException {
                IProgressResultCallback iProgressResultCallback = callback;
                if (iProgressResultCallback != null) {
                    iProgressResultCallback.onComplete();
                }
                StatsDataManager.getInstance().recordMethodCall(true, currentMethodName, (int) (SystemClock.elapsedRealtime() - jElapsedRealtime));
            }

            @Override // io.rong.imlib.IProgressResultCallback
            public void onFailure(int coreErrorCode) throws RemoteException {
                IProgressResultCallback iProgressResultCallback = callback;
                if (iProgressResultCallback != null) {
                    iProgressResultCallback.onFailure(coreErrorCode);
                }
                StatsDataManager.getInstance().recordMethodCall(false, currentMethodName, (int) (SystemClock.elapsedRealtime() - jElapsedRealtime));
            }
        });
    }

    @Override // io.rong.imlib.IHandler
    public void searchMessagesByTimestamp(String targetId, int conversationType, String channelId, String keyword, long startTime, long endTime, int offset, int limit, final IProgressResultCallback callback) {
        final long jElapsedRealtime = SystemClock.elapsedRealtime();
        final String currentMethodName = StatsDataManager.getInstance().getCurrentMethodName(getClass(), new Object() { // from class: io.rong.imlib.LibHandlerStub.157
        }.getClass().getEnclosingMethod());
        this.mClient.searchMessagesByTimestamp(targetId, conversationType, channelId, keyword, startTime, endTime, offset, limit, new IProgressResultCallback.Stub() { // from class: io.rong.imlib.LibHandlerStub.158
            @Override // io.rong.imlib.IProgressResultCallback
            public void onNext(List model) throws RemoteException {
                IProgressResultCallback iProgressResultCallback = callback;
                if (iProgressResultCallback != null) {
                    iProgressResultCallback.onNext(model);
                }
            }

            @Override // io.rong.imlib.IProgressResultCallback
            public void onComplete() throws RemoteException {
                IProgressResultCallback iProgressResultCallback = callback;
                if (iProgressResultCallback != null) {
                    iProgressResultCallback.onComplete();
                }
                StatsDataManager.getInstance().recordMethodCall(true, currentMethodName, (int) (SystemClock.elapsedRealtime() - jElapsedRealtime));
            }

            @Override // io.rong.imlib.IProgressResultCallback
            public void onFailure(int coreErrorCode) throws RemoteException {
                IProgressResultCallback iProgressResultCallback = callback;
                if (iProgressResultCallback != null) {
                    iProgressResultCallback.onFailure(coreErrorCode);
                }
                StatsDataManager.getInstance().recordMethodCall(false, currentMethodName, (int) (SystemClock.elapsedRealtime() - jElapsedRealtime));
            }
        });
    }

    @Override // io.rong.imlib.IHandler
    public List<Message> searchMessagesByContent(String targetId, int conversationType, String channelId, String keyword, String[] objectNameList, int limit, long startTime) throws RemoteException {
        List<Message> listSearchMessageByContent;
        boolean z;
        long jElapsedRealtime = SystemClock.elapsedRealtime();
        String currentMethodName = StatsDataManager.getInstance().getCurrentMethodName(getClass(), new Object() { // from class: io.rong.imlib.LibHandlerStub.159
        }.getClass().getEnclosingMethod());
        try {
            listSearchMessageByContent = this.mClient.searchMessageByContent(targetId, conversationType, channelId, keyword, objectNameList, limit, startTime);
            z = true;
        } catch (RuntimeException e) {
            handleRuntimeException(e);
            listSearchMessageByContent = null;
            z = false;
        }
        StatsDataManager.getInstance().recordMethodCall(z, currentMethodName, (int) (SystemClock.elapsedRealtime() - jElapsedRealtime));
        return listSearchMessageByContent != null ? listSearchMessageByContent : Collections.emptyList();
    }

    @Override // io.rong.imlib.IHandler
    public void searchConversations(String keyword, int[] conversationTypes, String[] objName, String channelId, final IProgressResultCallback callback) {
        final long jElapsedRealtime = SystemClock.elapsedRealtime();
        final String currentMethodName = StatsDataManager.getInstance().getCurrentMethodName(getClass(), new Object() { // from class: io.rong.imlib.LibHandlerStub.160
        }.getClass().getEnclosingMethod());
        this.mClient.searchConversations(keyword, conversationTypes, objName, channelId, new IProgressResultCallback.Stub() { // from class: io.rong.imlib.LibHandlerStub.161
            @Override // io.rong.imlib.IProgressResultCallback
            public void onNext(List model) throws RemoteException {
                IProgressResultCallback iProgressResultCallback = callback;
                if (iProgressResultCallback != null) {
                    iProgressResultCallback.onNext(model);
                }
            }

            @Override // io.rong.imlib.IProgressResultCallback
            public void onComplete() throws RemoteException {
                IProgressResultCallback iProgressResultCallback = callback;
                if (iProgressResultCallback != null) {
                    iProgressResultCallback.onComplete();
                }
                StatsDataManager.getInstance().recordMethodCall(true, currentMethodName, (int) (SystemClock.elapsedRealtime() - jElapsedRealtime));
            }

            @Override // io.rong.imlib.IProgressResultCallback
            public void onFailure(int coreErrorCode) throws RemoteException {
                IProgressResultCallback iProgressResultCallback = callback;
                if (iProgressResultCallback != null) {
                    iProgressResultCallback.onFailure(coreErrorCode);
                }
                StatsDataManager.getInstance().recordMethodCall(false, currentMethodName, (int) (SystemClock.elapsedRealtime() - jElapsedRealtime));
            }
        });
    }

    @Override // io.rong.imlib.IHandler
    public void searchMessagesWithParams(SearchMessageParams params, IProgressExResultCallback callback) throws RemoteException {
        this.mClient.searchMessageWithParams(params, new DefaultProgressExResultCallback(callback, SystemClock.elapsedRealtime(), StatsDataManager.getInstance().getCurrentMethodName(getClass(), new Object() { // from class: io.rong.imlib.LibHandlerStub.162
        }.getClass().getEnclosingMethod())));
    }

    @Override // io.rong.imlib.IHandler
    public void getMatchedMessages(String targetId, int conversationType, String channelId, long timestamp, int before, int after, final IProgressResultCallback callback) {
        final long jElapsedRealtime = SystemClock.elapsedRealtime();
        final String currentMethodName = StatsDataManager.getInstance().getCurrentMethodName(getClass(), new Object() { // from class: io.rong.imlib.LibHandlerStub.163
        }.getClass().getEnclosingMethod());
        this.mClient.getMatchedMessages(targetId, Conversation.ConversationType.setValue(conversationType), channelId, timestamp, before, after, new IProgressResultCallback.Stub() { // from class: io.rong.imlib.LibHandlerStub.164
            @Override // io.rong.imlib.IProgressResultCallback
            public void onNext(List model) throws RemoteException {
                IProgressResultCallback iProgressResultCallback = callback;
                if (iProgressResultCallback != null) {
                    iProgressResultCallback.onNext(model);
                }
            }

            @Override // io.rong.imlib.IProgressResultCallback
            public void onComplete() throws RemoteException {
                IProgressResultCallback iProgressResultCallback = callback;
                if (iProgressResultCallback != null) {
                    iProgressResultCallback.onComplete();
                }
                StatsDataManager.getInstance().recordMethodCall(true, currentMethodName, (int) (SystemClock.elapsedRealtime() - jElapsedRealtime));
            }

            @Override // io.rong.imlib.IProgressResultCallback
            public void onFailure(int coreErrorCode) throws RemoteException {
                IProgressResultCallback iProgressResultCallback = callback;
                if (iProgressResultCallback != null) {
                    iProgressResultCallback.onFailure(coreErrorCode);
                }
                StatsDataManager.getInstance().recordMethodCall(false, currentMethodName, (int) (SystemClock.elapsedRealtime() - jElapsedRealtime));
            }
        });
    }

    @Override // io.rong.imlib.IHandler
    public void getVendorToken(final IStringCallback callback) {
        final long jElapsedRealtime = SystemClock.elapsedRealtime();
        final String currentMethodName = StatsDataManager.getInstance().getCurrentMethodName(getClass(), new Object() { // from class: io.rong.imlib.LibHandlerStub.165
        }.getClass().getEnclosingMethod());
        this.mClient.getVendorToken(new NativeClient.IResultCallback<String>() { // from class: io.rong.imlib.LibHandlerStub.166
            @Override // io.rong.imlib.NativeClient.IResultCallback
            public void onSuccess(String s) {
                boolean z;
                IStringCallback iStringCallback = callback;
                if (iStringCallback != null) {
                    try {
                        iStringCallback.onComplete(s);
                        z = true;
                    } catch (Exception e) {
                        LibHandlerStub.handleRemoteException(e);
                        z = false;
                    }
                } else {
                    z = true;
                }
                StatsDataManager.getInstance().recordMethodCall(z, currentMethodName, (int) (SystemClock.elapsedRealtime() - jElapsedRealtime));
            }

            @Override // io.rong.imlib.NativeClient.IResultCallback
            public void onError(int code) {
                IStringCallback iStringCallback = callback;
                if (iStringCallback != null) {
                    try {
                        iStringCallback.onFailure(code);
                    } catch (Exception e) {
                        LibHandlerStub.handleRemoteException(e);
                    }
                }
                StatsDataManager.getInstance().recordMethodCall(false, currentMethodName, (int) (SystemClock.elapsedRealtime() - jElapsedRealtime));
            }
        });
    }

    @Override // io.rong.imlib.IHandler
    public void writeFwLog(int level, int type, String tag, String metaJson, long timestamp, boolean writeDb) {
        this.mClient.writeLog(this.mContext, level, type, tag, metaJson, timestamp, writeDb);
    }

    @Override // io.rong.imlib.IHandler
    public void setLogListener(final IStringCallback listener) {
        this.mClient.setLogListener(new NativeObject.RCJLogListener() { // from class: io.rong.imlib.LibHandlerStub.167
            @Override // io.rong.imlib.NativeObject.RCJLogListener
            public void onLog(String log) {
                IStringCallback iStringCallback = listener;
                if (iStringCallback != null) {
                    try {
                        iStringCallback.onComplete(log);
                    } catch (Exception e) {
                        LibHandlerStub.handleRemoteException(e);
                    }
                }
            }
        });
    }

    @Override // io.rong.imlib.IHandler
    public void getOfflineMessageDuration(final IStringCallback callback) {
        final long jElapsedRealtime = SystemClock.elapsedRealtime();
        final String currentMethodName = StatsDataManager.getInstance().getCurrentMethodName(getClass(), new Object() { // from class: io.rong.imlib.LibHandlerStub.168
        }.getClass().getEnclosingMethod());
        this.mClient.getOfflineMessageDuration(new IStringCallback.Stub() { // from class: io.rong.imlib.LibHandlerStub.169
            @Override // io.rong.imlib.IStringCallback
            public void onComplete(String string) throws RemoteException {
                IStringCallback iStringCallback = callback;
                if (iStringCallback != null) {
                    iStringCallback.onComplete(string);
                }
                StatsDataManager.getInstance().recordMethodCall(true, currentMethodName, (int) (SystemClock.elapsedRealtime() - jElapsedRealtime));
            }

            @Override // io.rong.imlib.IStringCallback
            public void onFailure(int coreErrorCode) throws RemoteException {
                IStringCallback iStringCallback = callback;
                if (iStringCallback != null) {
                    iStringCallback.onFailure(coreErrorCode);
                }
                StatsDataManager.getInstance().recordMethodCall(false, currentMethodName, (int) (SystemClock.elapsedRealtime() - jElapsedRealtime));
            }
        });
    }

    @Override // io.rong.imlib.IHandler
    public void setOfflineMessageDuration(final String duration, final ILongCallback callback) {
        final long jElapsedRealtime = SystemClock.elapsedRealtime();
        final String currentMethodName = StatsDataManager.getInstance().getCurrentMethodName(getClass(), new Object() { // from class: io.rong.imlib.LibHandlerStub.170
        }.getClass().getEnclosingMethod());
        this.mClient.setOfflineMessageDuration(duration, new NativeClient.IResultCallback<Long>() { // from class: io.rong.imlib.LibHandlerStub.171
            @Override // io.rong.imlib.NativeClient.IResultCallback
            public void onSuccess(Long version) {
                boolean z;
                ILongCallback iLongCallback = callback;
                if (iLongCallback != null) {
                    try {
                        iLongCallback.onComplete(version.longValue());
                        z = true;
                    } catch (Exception e) {
                        LibHandlerStub.handleRemoteException(e);
                        z = false;
                    }
                } else {
                    z = true;
                }
                StatsDataManager.getInstance().recordMethodCall(z, currentMethodName, (int) (SystemClock.elapsedRealtime() - jElapsedRealtime));
            }

            @Override // io.rong.imlib.NativeClient.IResultCallback
            public void onError(int errorCode) {
                ILongCallback iLongCallback = callback;
                if (iLongCallback != null) {
                    try {
                        iLongCallback.onFailure(errorCode);
                    } catch (Exception e) {
                        LibHandlerStub.handleRemoteException(e);
                    }
                }
                StatsDataManager.getInstance().recordMethodCall(false, currentMethodName, (int) (SystemClock.elapsedRealtime() - jElapsedRealtime));
            }
        });
    }

    @Override // io.rong.imlib.IHandler
    public void switchAppKey(String appKey, String deviceId) {
        this.mClient.switchAppKey(appKey, deviceId);
    }

    @Override // io.rong.imlib.IHandler
    public void getTheFirstUnreadMessage(int conversationType, String targetId, String channelId, final IResultCallback callback) {
        final long jElapsedRealtime = SystemClock.elapsedRealtime();
        final String currentMethodName = StatsDataManager.getInstance().getCurrentMethodName(getClass(), new Object() { // from class: io.rong.imlib.LibHandlerStub.172
        }.getClass().getEnclosingMethod());
        this.mClient.getTheFirstUnreadMessage(conversationType, targetId, channelId, new IResultCallback.Stub() { // from class: io.rong.imlib.LibHandlerStub.173
            @Override // io.rong.imlib.IResultCallback
            public void onComplete(RemoteModelWrap model) throws RemoteException {
                IResultCallback iResultCallback = callback;
                if (iResultCallback != null) {
                    iResultCallback.onComplete(model);
                }
                StatsDataManager.getInstance().recordMethodCall(true, currentMethodName, (int) (SystemClock.elapsedRealtime() - jElapsedRealtime));
            }

            @Override // io.rong.imlib.IResultCallback
            public void onFailure(int coreErrorCode) throws RemoteException {
                IResultCallback iResultCallback = callback;
                if (iResultCallback != null) {
                    iResultCallback.onFailure(coreErrorCode);
                }
                StatsDataManager.getInstance().recordMethodCall(false, currentMethodName, (int) (SystemClock.elapsedRealtime() - jElapsedRealtime));
            }
        });
    }

    @Override // io.rong.imlib.IHandler
    public void setMessageReadTime(long messageId, long timestamp, final IBooleanCallback callback) {
        final long jElapsedRealtime = SystemClock.elapsedRealtime();
        final String currentMethodName = StatsDataManager.getInstance().getCurrentMethodName(getClass(), new Object() { // from class: io.rong.imlib.LibHandlerStub.174
        }.getClass().getEnclosingMethod());
        this.mClient.setMessageReadTime(messageId, timestamp, new IBooleanCallback.Stub() { // from class: io.rong.imlib.LibHandlerStub.175
            @Override // io.rong.imlib.IBooleanCallback
            public void onComplete(boolean result) throws RemoteException {
                IBooleanCallback iBooleanCallback = callback;
                if (iBooleanCallback != null) {
                    iBooleanCallback.onComplete(result);
                }
                StatsDataManager.getInstance().recordMethodCall(result, currentMethodName, (int) (SystemClock.elapsedRealtime() - jElapsedRealtime));
            }

            @Override // io.rong.imlib.IBooleanCallback
            public void onFailure(int coreErrorCode) throws RemoteException {
                IBooleanCallback iBooleanCallback = callback;
                if (iBooleanCallback != null) {
                    iBooleanCallback.onFailure(coreErrorCode);
                }
                StatsDataManager.getInstance().recordMethodCall(false, currentMethodName, (int) (SystemClock.elapsedRealtime() - jElapsedRealtime));
            }
        });
    }

    @Override // io.rong.imlib.IHandler
    public void cancelSDKHeartBeat() {
        HeartBeatManager.getInstance().cancelSDKHeartBeat(this.mContext);
    }

    @Override // io.rong.imlib.IHandler
    public void sendPing() {
        HeartBeatManager.getInstance().ping(this.mContext);
    }

    @Override // io.rong.imlib.IHandler
    public void setUserPolicy(boolean enable) {
        NavigationCacheHelper.setUserPolicy(enable);
    }

    @Override // io.rong.imlib.IHandler
    public void setReconnectKickEnable(boolean enable) {
        this.mClient.setReconnectKickEnable(enable);
    }

    @Override // io.rong.imlib.IHandler
    public int getVideoLimitTime() {
        return this.mClient.getVideoLimitTime();
    }

    @Override // io.rong.imlib.IHandler
    public String getMinioOSSAddr() {
        return this.mClient.getMinioOSSAddr();
    }

    @Override // io.rong.imlib.IHandler
    public int getGIFLimitSize() {
        return this.mClient.getGIFLimitSize();
    }

    @Override // io.rong.imlib.IHandler
    public void setUserProfileListener(final UserProfileSettingListener listener) {
        if (listener == null) {
            return;
        }
        this.mClient.SetPushNotificationListener(new NativeClient.PushNotificationListener() { // from class: io.rong.imlib.LibHandlerStub.176
            @Override // io.rong.imlib.NativeClient.PushNotificationListener
            public void OnGlobalAutoTranslateStateChanged(boolean enabled) {
            }

            @Override // io.rong.imlib.NativeClient.PushNotificationListener
            public void OnGlobalTranslateLanguageChanged(String language) {
            }

            @Override // io.rong.imlib.NativeClient.PushNotificationListener
            public void OnPushNotificationChanged(long version) {
                try {
                    listener.OnPushNotificationChanged(version);
                    LibHandlerStub.this.updateRTCProfile();
                } catch (Exception e) {
                    RLog.e(LibHandlerStub.TAG, e.toString());
                }
            }

            @Override // io.rong.imlib.NativeClient.PushNotificationListener
            public void OnTagChanged() {
                try {
                    listener.onTagChanged();
                } catch (Exception e) {
                    RLog.e(LibHandlerStub.TAG, e.toString());
                }
            }

            @Override // io.rong.imlib.NativeClient.PushNotificationListener
            public void OnSettingSyncDone(int code) {
                try {
                    listener.OnPushNotificationChanged(code);
                } catch (Exception e) {
                    RLog.e(LibHandlerStub.TAG, e.toString());
                }
            }
        });
    }

    @Override // io.rong.imlib.IHandler
    public void setUserSettingsListener(IUserSettingsListener listener) throws RemoteException {
        if (listener == null) {
            return;
        }
        this.mClient.setUserSettingsListener(listener);
    }

    @Override // io.rong.imlib.IHandler
    public void setConversationStatusListener(final ConversationStatusListener listener) {
        if (listener == null) {
            return;
        }
        this.mClient.setConversationStatusListener(new NativeObject.ConversationStatusListener() { // from class: io.rong.imlib.LibHandlerStub.177
            @Override // io.rong.imlib.NativeObject.ConversationStatusListener
            public void OnConversationUnreadChanged(NativeObject.Conversation[] conversations) {
            }

            @Override // io.rong.imlib.NativeObject.ConversationStatusListener
            public void OnConversationUnreadInfoSyncDone() {
            }

            @Override // io.rong.imlib.NativeObject.ConversationStatusListener
            public void OnStatusChanged(ConversationStatus[] conversationStatus) {
                try {
                    listener.onStatusChanged(conversationStatus);
                } catch (Exception e) {
                    RLog.e(LibHandlerStub.TAG, e.toString());
                }
            }

            @Override // io.rong.imlib.NativeObject.ConversationStatusListener
            public void OnConversationTagChanged() {
                try {
                    listener.onConversationTagChanged();
                } catch (Exception e) {
                    RLog.e(LibHandlerStub.TAG, e.toString());
                }
            }

            @Override // io.rong.imlib.NativeObject.ConversationStatusListener
            public void OnConversationReadTimeChanged(int conversationType, String targetId, String channelId, long readTime) {
                try {
                    listener.onConversationReadTimeChanged(conversationType, targetId, channelId, readTime);
                } catch (Exception e) {
                    RLog.e(LibHandlerStub.TAG, e.toString());
                }
            }

            @Override // io.rong.imlib.NativeObject.ConversationStatusListener
            public void OnStatusSyncDone(int code) {
                try {
                    listener.OnStatusSyncDone(code);
                } catch (Exception e) {
                    RLog.e(LibHandlerStub.TAG, e.toString());
                }
            }
        });
    }

    @Override // io.rong.imlib.IHandler
    public void setConversationListener(final IConversationListener listener) {
        if (listener == null) {
            return;
        }
        this.mClient.setConversationListener(new NativeObject.RTConversationListener() { // from class: io.rong.imlib.LibHandlerStub.178
            @Override // io.rong.imlib.NativeObject.RTConversationListener
            public void OnConversationReceived() {
                try {
                    IConversationListener iConversationListener = listener;
                    if (iConversationListener != null) {
                        iConversationListener.onConversationSync();
                    }
                } catch (RemoteException e) {
                    RLog.e(LibHandlerStub.TAG, e.toString());
                }
            }

            @Override // io.rong.imlib.NativeObject.RTConversationListener
            public void OnConversationPulled(int code) {
                try {
                    IConversationListener iConversationListener = listener;
                    if (iConversationListener != null) {
                        iConversationListener.onConversationPulled(code);
                    }
                } catch (RemoteException e) {
                    RLog.e(LibHandlerStub.TAG, e.toString());
                }
            }
        });
    }

    @Override // io.rong.imlib.IHandler
    public void initHttpDns() {
        this.mClient.initHttpDns();
    }

    private String getRTCProfile() {
        return this.mClient.getRTCProfile();
    }

    private void updateVoIPCallInfo(String rtcProfile) throws RemoteException {
        this.mClient.updateVoIPCallInfo(rtcProfile);
    }

    @Override // io.rong.imlib.IHandler
    public void solveServerHosts(String server, final ISolveServerHostsCallBack callback) throws RemoteException {
        HttpDnsManager.getInstance().asyncSolveDnsIp(this.mContext, server, new RongHttpDns.CompletionHandler() { // from class: io.rong.imlib.LibHandlerStub.179
            @Override // io.rong.imlib.httpdns.RongHttpDns.CompletionHandler
            public void completionHandler(RongHttpDnsResult result) {
                if (result.getResolveStatus() == RongHttpDnsResult.ResolveStatus.BDHttpDnsResolveOK) {
                    try {
                        ISolveServerHostsCallBack iSolveServerHostsCallBack = callback;
                        if (iSolveServerHostsCallBack != null) {
                            iSolveServerHostsCallBack.onSuccess(result.getIpv4List());
                        }
                    } catch (Exception e) {
                        RLog.e(LibHandlerStub.TAG, "solveServerHosts:" + e);
                    }
                }
            }
        }, new HttpDnsCompletion(this.mContext) { // from class: io.rong.imlib.LibHandlerStub.180
            @Override // io.rong.imlib.httpdns.HttpDnsCompletion
            protected void onSuccess(ArrayList<String> hosts) {
                try {
                    ISolveServerHostsCallBack iSolveServerHostsCallBack = callback;
                    if (iSolveServerHostsCallBack != null) {
                        iSolveServerHostsCallBack.onSuccess(hosts);
                    }
                } catch (Exception e) {
                    RLog.e(LibHandlerStub.TAG, "solveServerHosts:" + e);
                }
            }

            @Override // io.rong.imlib.httpdns.HttpDnsCompletion
            protected void onFailed(int code) {
                try {
                    ISolveServerHostsCallBack iSolveServerHostsCallBack = callback;
                    if (iSolveServerHostsCallBack != null) {
                        iSolveServerHostsCallBack.onFailed(code);
                    }
                } catch (Exception e) {
                    RLog.e(LibHandlerStub.TAG, "solveServerHosts:" + e);
                }
            }
        });
    }

    @Override // io.rong.imlib.IHandler
    public boolean isDnsEnabled() throws RemoteException {
        return this.mClient.isDnsEnabled();
    }

    @Override // io.rong.imlib.IHandler
    public boolean isGROpened() {
        return this.mClient.isGROpened();
    }

    @Override // io.rong.imlib.IHandler
    public boolean unreadCountDroveByServer() throws RemoteException {
        return this.mClient.unreadCountDroveByServer();
    }

    @Override // io.rong.imlib.IHandler
    public void sendRTCDirectionalMessage(Message message, String pushContent, String pushData, String[] userIds, SendMessageOption option, boolean isFilterBlackList, final ISendMessageCallback callback) throws RemoteException {
        this.mClient.sendMessageOption(message, pushContent, pushData, option, userIds, isFilterBlackList, new NativeClient.ISendMessageCallback<Message>() { // from class: io.rong.imlib.LibHandlerStub.181
            @Override // io.rong.imlib.NativeClient.ISendMessageCallback
            public void onAttached(final Message message2) {
                ISendMessageCallback iSendMessageCallback = callback;
                if (iSendMessageCallback != null) {
                    try {
                        iSendMessageCallback.onAttached(message2);
                    } catch (Exception e) {
                        LibHandlerStub.handleRemoteException(e);
                    }
                }
            }

            @Override // io.rong.imlib.NativeClient.ISendMessageCallback
            public void onSuccess(final Message message2) {
                ISendMessageCallback iSendMessageCallback = callback;
                if (iSendMessageCallback != null) {
                    try {
                        iSendMessageCallback.onSuccess(message2);
                    } catch (Exception e) {
                        LibHandlerStub.handleRemoteException(e);
                    }
                }
            }

            @Override // io.rong.imlib.NativeClient.ISendMessageCallback
            public void onError(final Message message2, final int code) {
                ISendMessageCallback iSendMessageCallback = callback;
                if (iSendMessageCallback != null) {
                    try {
                        iSendMessageCallback.onError(message2, code);
                    } catch (Exception e) {
                        LibHandlerStub.handleRemoteException(e);
                    }
                }
            }
        });
    }

    @Override // io.rong.imlib.IHandler
    public void notifyAppBackgroundChanged(boolean isInBackground) throws RemoteException {
        RtLogUploadManager.getInstance().setIsBackgroundMode(isInBackground);
        HeartBeatManager.getInstance().onAppBackgroundChanged(isInBackground);
        NativeClient.getInstance().setIsInBackground(isInBackground);
        StatsDataManager.getInstance().setIsBackgroundMode(isInBackground);
        QAStatisticsHelper.INSTANCE.notifyAppBackgroundChanged(isInBackground);
        CloudController.notifyAppBackgroundChanged(isInBackground);
    }

    @Override // io.rong.imlib.IHandler
    public void notifyAppNetworkChanged() throws RemoteException {
        ConnectionService.getInstance().notifyAppNetworkChanged();
        CloudController.notifyNetworkChanged();
    }

    @Override // io.rong.imlib.IHandler
    public void updateMessageExpansion(final Map expansion, final String messageUId, final IOperationCallback callback) throws RemoteException {
        this.mClient.updateMessageExpansion(expansion, messageUId, new OperationCallback(callback));
    }

    @Override // io.rong.imlib.IHandler
    public void removeMessageExpansion(final List<String> keyArray, final String messageUId, final IOperationCallback callback) throws RemoteException {
        this.mClient.removeMessageExpansion(keyArray, messageUId, new OperationCallback(callback));
    }

    @Override // io.rong.imlib.IHandler
    public void setMessageExpansionListener(final IMessageExpansionListener listener) throws RemoteException {
        this.mClient.setMessageExpansionListener(listener);
    }

    @Override // io.rong.imlib.IHandler
    public void SetRTCHeartbeatListener(final IRTCHeartbeatListenerEx listener) throws RemoteException {
        if (listener != null) {
            this.mClient.SetRTCHeartbeatListener(new NativeObject.RTCHeartbeatListener() { // from class: io.rong.imlib.LibHandlerStub.182
                @Override // io.rong.imlib.NativeObject.RTCHeartbeatListener
                public void OnRTCHeartbeat(int code, String roomId) {
                    try {
                        IRTCHeartbeatListenerEx iRTCHeartbeatListenerEx = listener;
                        if (iRTCHeartbeatListenerEx != null) {
                            iRTCHeartbeatListenerEx.OnRTCHeartbeat(code, roomId);
                        }
                    } catch (Exception e) {
                        RLog.e(LibHandlerStub.TAG, e.toString());
                    }
                }

                @Override // io.rong.imlib.NativeObject.RTCHeartbeatListener
                public void OnRTCHeartbeatSend(String roomId, int seqId) {
                    try {
                        IRTCHeartbeatListenerEx iRTCHeartbeatListenerEx = listener;
                        if (iRTCHeartbeatListenerEx != null) {
                            iRTCHeartbeatListenerEx.OnRTCHeartbeatSend(roomId, seqId);
                        }
                    } catch (Exception e) {
                        RLog.e(LibHandlerStub.TAG, e.toString());
                    }
                }

                @Override // io.rong.imlib.NativeObject.RTCHeartbeatListener
                public void OnRTCHeartbeatWithSeqId(int code, String roomId, int seqId, long version) {
                    try {
                        IRTCHeartbeatListenerEx iRTCHeartbeatListenerEx = listener;
                        if (iRTCHeartbeatListenerEx != null) {
                            iRTCHeartbeatListenerEx.OnRTCHeartbeatWithSeqId(code, roomId, seqId, version);
                        }
                    } catch (Exception e) {
                        RLog.e(LibHandlerStub.TAG, e.toString());
                    }
                }
            });
        }
    }

    @Override // io.rong.imlib.IHandler
    public void SendRTCHeartbeat(String[] roomId, int timeout) throws RemoteException {
        try {
            this.mClient.SendRTCHeartbeat(roomId, timeout);
        } catch (Exception e) {
            RLog.e(TAG, e.toString());
        }
    }

    @Override // io.rong.imlib.IHandler
    public Map doMethod(String className, String methodKey, Map param) throws RemoteException {
        return this.mClient.onMethodCall(className, methodKey, param);
    }

    @Override // io.rong.imlib.IHandler
    public void registerModule(Map map) throws RemoteException {
        this.mClient.addModules(map);
        this.mClient.onIPCProcessInit();
    }

    @Override // io.rong.imlib.IHandler
    public boolean batchInsertMessage(List<Message> messages, boolean enableCheck) throws RemoteException {
        long jElapsedRealtime = SystemClock.elapsedRealtime();
        String currentMethodName = StatsDataManager.getInstance().getCurrentMethodName(getClass(), new Object() { // from class: io.rong.imlib.LibHandlerStub.183
        }.getClass().getEnclosingMethod());
        boolean zBatchInsertMessage = this.mClient.batchInsertMessage(messages, enableCheck);
        StatsDataManager.getInstance().recordMethodCall(zBatchInsertMessage, currentMethodName, (int) (SystemClock.elapsedRealtime() - jElapsedRealtime));
        return zBatchInsertMessage;
    }

    @Override // io.rong.imlib.IHandler
    public void addTag(final TagInfo tagInfo, final IOperationCallback callback) throws RemoteException {
        final long jElapsedRealtime = SystemClock.elapsedRealtime();
        final String currentMethodName = StatsDataManager.getInstance().getCurrentMethodName(getClass(), new Object() { // from class: io.rong.imlib.LibHandlerStub.184
        }.getClass().getEnclosingMethod());
        this.mClient.addTag(tagInfo, new NativeClient.OperationCallback() { // from class: io.rong.imlib.LibHandlerStub.185
            @Override // io.rong.imlib.NativeClient.OperationCallback
            public void onSuccess() {
                boolean z;
                IOperationCallback iOperationCallback = callback;
                if (iOperationCallback != null) {
                    try {
                        iOperationCallback.onComplete();
                        z = true;
                    } catch (Exception e) {
                        LibHandlerStub.handleRemoteException(e);
                        z = false;
                    }
                } else {
                    z = true;
                }
                StatsDataManager.getInstance().recordMethodCall(z, currentMethodName, (int) (SystemClock.elapsedRealtime() - jElapsedRealtime));
            }

            @Override // io.rong.imlib.NativeClient.OperationCallback
            public void onError(int code) {
                IOperationCallback iOperationCallback = callback;
                if (iOperationCallback != null) {
                    try {
                        iOperationCallback.onFailure(code);
                    } catch (Exception e) {
                        LibHandlerStub.handleRemoteException(e);
                    }
                }
                StatsDataManager.getInstance().recordMethodCall(false, currentMethodName, (int) (SystemClock.elapsedRealtime() - jElapsedRealtime));
            }
        });
    }

    @Override // io.rong.imlib.IHandler
    public void removeTag(final String tagId, final IOperationCallback callback) throws RemoteException {
        final long jElapsedRealtime = SystemClock.elapsedRealtime();
        final String currentMethodName = StatsDataManager.getInstance().getCurrentMethodName(getClass(), new Object() { // from class: io.rong.imlib.LibHandlerStub.186
        }.getClass().getEnclosingMethod());
        this.mClient.removeTag(tagId, new NativeClient.OperationCallback() { // from class: io.rong.imlib.LibHandlerStub.187
            @Override // io.rong.imlib.NativeClient.OperationCallback
            public void onSuccess() {
                boolean z;
                IOperationCallback iOperationCallback = callback;
                if (iOperationCallback != null) {
                    try {
                        iOperationCallback.onComplete();
                        z = true;
                    } catch (Exception e) {
                        LibHandlerStub.handleRemoteException(e);
                        z = false;
                    }
                } else {
                    z = true;
                }
                StatsDataManager.getInstance().recordMethodCall(z, currentMethodName, (int) (SystemClock.elapsedRealtime() - jElapsedRealtime));
            }

            @Override // io.rong.imlib.NativeClient.OperationCallback
            public void onError(int code) {
                IOperationCallback iOperationCallback = callback;
                if (iOperationCallback != null) {
                    try {
                        iOperationCallback.onFailure(code);
                    } catch (Exception e) {
                        LibHandlerStub.handleRemoteException(e);
                    }
                }
                StatsDataManager.getInstance().recordMethodCall(false, currentMethodName, (int) (SystemClock.elapsedRealtime() - jElapsedRealtime));
            }
        });
    }

    @Override // io.rong.imlib.IHandler
    public void updateTag(final TagInfo tagInfo, final IOperationCallback callback) throws RemoteException {
        final long jElapsedRealtime = SystemClock.elapsedRealtime();
        final String currentMethodName = StatsDataManager.getInstance().getCurrentMethodName(getClass(), new Object() { // from class: io.rong.imlib.LibHandlerStub.188
        }.getClass().getEnclosingMethod());
        this.mClient.updateTag(tagInfo, new NativeClient.OperationCallback() { // from class: io.rong.imlib.LibHandlerStub.189
            @Override // io.rong.imlib.NativeClient.OperationCallback
            public void onSuccess() {
                boolean z;
                IOperationCallback iOperationCallback = callback;
                if (iOperationCallback != null) {
                    try {
                        iOperationCallback.onComplete();
                        z = true;
                    } catch (Exception e) {
                        LibHandlerStub.handleRemoteException(e);
                        z = false;
                    }
                } else {
                    z = true;
                }
                StatsDataManager.getInstance().recordMethodCall(z, currentMethodName, (int) (SystemClock.elapsedRealtime() - jElapsedRealtime));
            }

            @Override // io.rong.imlib.NativeClient.OperationCallback
            public void onError(int code) {
                IOperationCallback iOperationCallback = callback;
                if (iOperationCallback != null) {
                    try {
                        iOperationCallback.onFailure(code);
                    } catch (Exception e) {
                        LibHandlerStub.handleRemoteException(e);
                    }
                }
                StatsDataManager.getInstance().recordMethodCall(false, currentMethodName, (int) (SystemClock.elapsedRealtime() - jElapsedRealtime));
            }
        });
    }

    @Override // io.rong.imlib.IHandler
    public void getTags(final IProgressResultCallback callback) throws RemoteException {
        final long jElapsedRealtime = SystemClock.elapsedRealtime();
        final String currentMethodName = StatsDataManager.getInstance().getCurrentMethodName(getClass(), new Object() { // from class: io.rong.imlib.LibHandlerStub.190
        }.getClass().getEnclosingMethod());
        this.mClient.getTags(new IProgressResultCallback.Stub() { // from class: io.rong.imlib.LibHandlerStub.191
            @Override // io.rong.imlib.IProgressResultCallback
            public void onNext(List model) throws RemoteException {
                IProgressResultCallback iProgressResultCallback = callback;
                if (iProgressResultCallback != null) {
                    iProgressResultCallback.onNext(model);
                }
            }

            @Override // io.rong.imlib.IProgressResultCallback
            public void onComplete() throws RemoteException {
                IProgressResultCallback iProgressResultCallback = callback;
                if (iProgressResultCallback != null) {
                    iProgressResultCallback.onComplete();
                }
                StatsDataManager.getInstance().recordMethodCall(true, currentMethodName, (int) (SystemClock.elapsedRealtime() - jElapsedRealtime));
            }

            @Override // io.rong.imlib.IProgressResultCallback
            public void onFailure(int coreErrorCode) throws RemoteException {
                IProgressResultCallback iProgressResultCallback = callback;
                if (iProgressResultCallback != null) {
                    iProgressResultCallback.onFailure(coreErrorCode);
                }
                StatsDataManager.getInstance().recordMethodCall(false, currentMethodName, (int) (SystemClock.elapsedRealtime() - jElapsedRealtime));
            }
        });
    }

    @Override // io.rong.imlib.IHandler
    public void getTagsFromConversation(ConversationIdentifier conversationIdentifier, final IProgressResultCallback callback) throws RemoteException {
        final long jElapsedRealtime = SystemClock.elapsedRealtime();
        final String currentMethodName = StatsDataManager.getInstance().getCurrentMethodName(getClass(), new Object() { // from class: io.rong.imlib.LibHandlerStub.192
        }.getClass().getEnclosingMethod());
        this.mClient.getTagsFromConversation(conversationIdentifier, new IProgressResultCallback.Stub() { // from class: io.rong.imlib.LibHandlerStub.193
            @Override // io.rong.imlib.IProgressResultCallback
            public void onNext(List model) throws RemoteException {
                IProgressResultCallback iProgressResultCallback = callback;
                if (iProgressResultCallback != null) {
                    iProgressResultCallback.onNext(model);
                }
            }

            @Override // io.rong.imlib.IProgressResultCallback
            public void onComplete() throws RemoteException {
                IProgressResultCallback iProgressResultCallback = callback;
                if (iProgressResultCallback != null) {
                    iProgressResultCallback.onComplete();
                }
                StatsDataManager.getInstance().recordMethodCall(true, currentMethodName, (int) (SystemClock.elapsedRealtime() - jElapsedRealtime));
            }

            @Override // io.rong.imlib.IProgressResultCallback
            public void onFailure(int coreErrorCode) throws RemoteException {
                IProgressResultCallback iProgressResultCallback = callback;
                if (iProgressResultCallback != null) {
                    iProgressResultCallback.onFailure(coreErrorCode);
                }
                StatsDataManager.getInstance().recordMethodCall(false, currentMethodName, (int) (SystemClock.elapsedRealtime() - jElapsedRealtime));
            }
        });
    }

    @Override // io.rong.imlib.IHandler
    public void getConversationTopStatusInTag(ConversationIdentifier conversationIdentifier, String tagId, final IBooleanCallback callback) throws RemoteException {
        final long jElapsedRealtime = SystemClock.elapsedRealtime();
        final String currentMethodName = StatsDataManager.getInstance().getCurrentMethodName(getClass(), new Object() { // from class: io.rong.imlib.LibHandlerStub.194
        }.getClass().getEnclosingMethod());
        this.mClient.getConversationTopStatusInTag(conversationIdentifier, tagId, new IBooleanCallback.Stub() { // from class: io.rong.imlib.LibHandlerStub.195
            @Override // io.rong.imlib.IBooleanCallback
            public void onComplete(boolean result) throws RemoteException {
                IBooleanCallback iBooleanCallback = callback;
                if (iBooleanCallback != null) {
                    iBooleanCallback.onComplete(result);
                }
                StatsDataManager.getInstance().recordMethodCall(result, currentMethodName, (int) (SystemClock.elapsedRealtime() - jElapsedRealtime));
            }

            @Override // io.rong.imlib.IBooleanCallback
            public void onFailure(int coreErrorCode) throws RemoteException {
                IBooleanCallback iBooleanCallback = callback;
                if (iBooleanCallback != null) {
                    iBooleanCallback.onFailure(coreErrorCode);
                }
                StatsDataManager.getInstance().recordMethodCall(false, currentMethodName, (int) (SystemClock.elapsedRealtime() - jElapsedRealtime));
            }
        });
    }

    @Override // io.rong.imlib.IHandler
    public void addConversationsToTag(final String tagId, final List<ConversationIdentifier> conversationIdentifierList, final IOperationCallback callback) throws RemoteException {
        final long jElapsedRealtime = SystemClock.elapsedRealtime();
        final String currentMethodName = StatsDataManager.getInstance().getCurrentMethodName(getClass(), new Object() { // from class: io.rong.imlib.LibHandlerStub.196
        }.getClass().getEnclosingMethod());
        this.mClient.addConversationsToTag(tagId, conversationIdentifierList, new NativeClient.OperationCallback() { // from class: io.rong.imlib.LibHandlerStub.197
            @Override // io.rong.imlib.NativeClient.OperationCallback
            public void onSuccess() {
                boolean z;
                IOperationCallback iOperationCallback = callback;
                if (iOperationCallback != null) {
                    try {
                        iOperationCallback.onComplete();
                        z = true;
                    } catch (Exception e) {
                        LibHandlerStub.handleRemoteException(e);
                        z = false;
                    }
                } else {
                    z = true;
                }
                StatsDataManager.getInstance().recordMethodCall(z, currentMethodName, (int) (SystemClock.elapsedRealtime() - jElapsedRealtime));
            }

            @Override // io.rong.imlib.NativeClient.OperationCallback
            public void onError(int code) {
                IOperationCallback iOperationCallback = callback;
                if (iOperationCallback != null) {
                    try {
                        iOperationCallback.onFailure(code);
                    } catch (Exception e) {
                        LibHandlerStub.handleRemoteException(e);
                    }
                }
                StatsDataManager.getInstance().recordMethodCall(false, currentMethodName, (int) (SystemClock.elapsedRealtime() - jElapsedRealtime));
            }
        });
    }

    @Override // io.rong.imlib.IHandler
    public void removeConversationsFromTag(final String tagId, final List<ConversationIdentifier> conversationIdentifierList, final IOperationCallback callback) throws RemoteException {
        final long jElapsedRealtime = SystemClock.elapsedRealtime();
        final String currentMethodName = StatsDataManager.getInstance().getCurrentMethodName(getClass(), new Object() { // from class: io.rong.imlib.LibHandlerStub.198
        }.getClass().getEnclosingMethod());
        this.mClient.removeConversationsFromTag(tagId, conversationIdentifierList, new NativeClient.OperationCallback() { // from class: io.rong.imlib.LibHandlerStub.199
            @Override // io.rong.imlib.NativeClient.OperationCallback
            public void onSuccess() {
                boolean z;
                IOperationCallback iOperationCallback = callback;
                if (iOperationCallback != null) {
                    try {
                        iOperationCallback.onComplete();
                        z = true;
                    } catch (Exception e) {
                        LibHandlerStub.handleRemoteException(e);
                        z = false;
                    }
                } else {
                    z = true;
                }
                StatsDataManager.getInstance().recordMethodCall(z, currentMethodName, (int) (SystemClock.elapsedRealtime() - jElapsedRealtime));
            }

            @Override // io.rong.imlib.NativeClient.OperationCallback
            public void onError(int code) {
                IOperationCallback iOperationCallback = callback;
                if (iOperationCallback != null) {
                    try {
                        iOperationCallback.onFailure(code);
                    } catch (Exception e) {
                        LibHandlerStub.handleRemoteException(e);
                    }
                }
                StatsDataManager.getInstance().recordMethodCall(false, currentMethodName, (int) (SystemClock.elapsedRealtime() - jElapsedRealtime));
            }
        });
    }

    @Override // io.rong.imlib.IHandler
    public void removeTagsFromConversation(final ConversationIdentifier conversationIdentifier, final List<String> tagIds, final IOperationCallback callback) throws RemoteException {
        final long jElapsedRealtime = SystemClock.elapsedRealtime();
        final String currentMethodName = StatsDataManager.getInstance().getCurrentMethodName(getClass(), new Object() { // from class: io.rong.imlib.LibHandlerStub.200
        }.getClass().getEnclosingMethod());
        this.mClient.removeTagsFromConversation(conversationIdentifier, tagIds, new NativeClient.OperationCallback() { // from class: io.rong.imlib.LibHandlerStub.201
            @Override // io.rong.imlib.NativeClient.OperationCallback
            public void onSuccess() {
                boolean z;
                IOperationCallback iOperationCallback = callback;
                if (iOperationCallback != null) {
                    try {
                        iOperationCallback.onComplete();
                        z = true;
                    } catch (Exception e) {
                        LibHandlerStub.handleRemoteException(e);
                        z = false;
                    }
                } else {
                    z = true;
                }
                StatsDataManager.getInstance().recordMethodCall(z, currentMethodName, (int) (SystemClock.elapsedRealtime() - jElapsedRealtime));
            }

            @Override // io.rong.imlib.NativeClient.OperationCallback
            public void onError(int code) {
                IOperationCallback iOperationCallback = callback;
                if (iOperationCallback != null) {
                    try {
                        iOperationCallback.onFailure(code);
                    } catch (Exception e) {
                        LibHandlerStub.handleRemoteException(e);
                    }
                }
                StatsDataManager.getInstance().recordMethodCall(false, currentMethodName, (int) (SystemClock.elapsedRealtime() - jElapsedRealtime));
            }
        });
    }

    @Override // io.rong.imlib.IHandler
    public void getConversationsFromTagByPage(String tagId, long ts, int count, final IProgressResultCallback callback) throws RemoteException {
        final long jElapsedRealtime = SystemClock.elapsedRealtime();
        final String currentMethodName = StatsDataManager.getInstance().getCurrentMethodName(getClass(), new Object() { // from class: io.rong.imlib.LibHandlerStub.202
        }.getClass().getEnclosingMethod());
        this.mClient.getConversationsFromTagByPage(tagId, ts, count, new IProgressResultCallback.Stub() { // from class: io.rong.imlib.LibHandlerStub.203
            @Override // io.rong.imlib.IProgressResultCallback
            public void onNext(List model) throws RemoteException {
                IProgressResultCallback iProgressResultCallback = callback;
                if (iProgressResultCallback != null) {
                    iProgressResultCallback.onNext(model);
                }
            }

            @Override // io.rong.imlib.IProgressResultCallback
            public void onComplete() throws RemoteException {
                IProgressResultCallback iProgressResultCallback = callback;
                if (iProgressResultCallback != null) {
                    iProgressResultCallback.onComplete();
                }
                StatsDataManager.getInstance().recordMethodCall(true, currentMethodName, (int) (SystemClock.elapsedRealtime() - jElapsedRealtime));
            }

            @Override // io.rong.imlib.IProgressResultCallback
            public void onFailure(int coreErrorCode) throws RemoteException {
                IProgressResultCallback iProgressResultCallback = callback;
                if (iProgressResultCallback != null) {
                    iProgressResultCallback.onFailure(coreErrorCode);
                }
                StatsDataManager.getInstance().recordMethodCall(false, currentMethodName, (int) (SystemClock.elapsedRealtime() - jElapsedRealtime));
            }
        });
    }

    @Override // io.rong.imlib.IHandler
    public void getUntaggedConversationListByPage(long timestamp, int count, boolean topPriority, final IProgressResultCallback callback) throws RemoteException {
        final long jElapsedRealtime = SystemClock.elapsedRealtime();
        final String currentMethodName = StatsDataManager.getInstance().getCurrentMethodName(getClass(), new Object() { // from class: io.rong.imlib.LibHandlerStub.204
        }.getClass().getEnclosingMethod());
        this.mClient.getUntaggedConversationListByPage(timestamp, count, topPriority, new IProgressResultCallback.Stub() { // from class: io.rong.imlib.LibHandlerStub.205
            @Override // io.rong.imlib.IProgressResultCallback
            public void onNext(List model) throws RemoteException {
                IProgressResultCallback iProgressResultCallback = callback;
                if (iProgressResultCallback != null) {
                    iProgressResultCallback.onNext(model);
                }
            }

            @Override // io.rong.imlib.IProgressResultCallback
            public void onComplete() throws RemoteException {
                IProgressResultCallback iProgressResultCallback = callback;
                if (iProgressResultCallback != null) {
                    iProgressResultCallback.onComplete();
                }
                StatsDataManager.getInstance().recordMethodCall(true, currentMethodName, (int) (SystemClock.elapsedRealtime() - jElapsedRealtime));
            }

            @Override // io.rong.imlib.IProgressResultCallback
            public void onFailure(int coreErrorCode) throws RemoteException {
                IProgressResultCallback iProgressResultCallback = callback;
                if (iProgressResultCallback != null) {
                    iProgressResultCallback.onFailure(coreErrorCode);
                }
                StatsDataManager.getInstance().recordMethodCall(false, currentMethodName, (int) (SystemClock.elapsedRealtime() - jElapsedRealtime));
            }
        });
    }

    @Override // io.rong.imlib.IHandler
    public void getUnreadCountByTag(String tagId, boolean containBlocked, final IIntegerCallback callback) {
        final long jElapsedRealtime = SystemClock.elapsedRealtime();
        final String currentMethodName = StatsDataManager.getInstance().getCurrentMethodName(getClass(), new Object() { // from class: io.rong.imlib.LibHandlerStub.206
        }.getClass().getEnclosingMethod());
        this.mClient.getUnreadCountByTag(tagId, containBlocked, new IIntegerCallback.Stub() { // from class: io.rong.imlib.LibHandlerStub.207
            @Override // io.rong.imlib.IIntegerCallback
            public void onComplete(int result) throws RemoteException {
                IIntegerCallback iIntegerCallback = callback;
                if (iIntegerCallback != null) {
                    iIntegerCallback.onComplete(result);
                }
                StatsDataManager.getInstance().recordMethodCall(true, currentMethodName, (int) (SystemClock.elapsedRealtime() - jElapsedRealtime));
            }

            @Override // io.rong.imlib.IIntegerCallback
            public void onFailure(int coreErrorCode) throws RemoteException {
                IIntegerCallback iIntegerCallback = callback;
                if (iIntegerCallback != null) {
                    iIntegerCallback.onFailure(coreErrorCode);
                }
                StatsDataManager.getInstance().recordMethodCall(false, currentMethodName, (int) (SystemClock.elapsedRealtime() - jElapsedRealtime));
            }
        });
    }

    @Override // io.rong.imlib.IHandler
    public void setConversationToTopInTag(final String tagId, final ConversationIdentifier conversationIdentifier, final boolean isTop, final IOperationCallback callback) {
        final long jElapsedRealtime = SystemClock.elapsedRealtime();
        final String currentMethodName = StatsDataManager.getInstance().getCurrentMethodName(getClass(), new Object() { // from class: io.rong.imlib.LibHandlerStub.208
        }.getClass().getEnclosingMethod());
        this.mClient.setConversationToTopInTag(tagId, conversationIdentifier, "", isTop, new NativeClient.OperationCallback() { // from class: io.rong.imlib.LibHandlerStub.209
            @Override // io.rong.imlib.NativeClient.OperationCallback
            public void onSuccess() {
                boolean z;
                IOperationCallback iOperationCallback = callback;
                if (iOperationCallback != null) {
                    try {
                        iOperationCallback.onComplete();
                        z = true;
                    } catch (Exception e) {
                        LibHandlerStub.handleRemoteException(e);
                        z = false;
                    }
                } else {
                    z = true;
                }
                StatsDataManager.getInstance().recordMethodCall(z, currentMethodName, (int) (SystemClock.elapsedRealtime() - jElapsedRealtime));
            }

            @Override // io.rong.imlib.NativeClient.OperationCallback
            public void onError(int code) {
                IOperationCallback iOperationCallback = callback;
                if (iOperationCallback != null) {
                    try {
                        iOperationCallback.onFailure(code);
                    } catch (Exception e) {
                        LibHandlerStub.handleRemoteException(e);
                    }
                }
                StatsDataManager.getInstance().recordMethodCall(false, currentMethodName, (int) (SystemClock.elapsedRealtime() - jElapsedRealtime));
            }
        });
    }

    @Override // io.rong.imlib.IHandler
    public int getCachedReadReceiptVersion() {
        return this.mClient.getCachedReadReceiptVersion();
    }

    @Override // io.rong.imlib.IHandler
    public void sendReadReceiptMessage(String targetId, String channelId, String[] msgUId, ISendReadReceiptMessageCallback callback) {
        this.mClient.sendReadReceiptMessage(targetId, channelId, msgUId, callback);
    }

    @Override // io.rong.imlib.IHandler
    public void getMessageReadUserList(String groupId, String channelId, String msgUId, final IGetMessageReaderCallback callback) {
        this.mClient.getMessageReadUserList(groupId, channelId, msgUId, new NativeClient.IResultCallbackEx<Integer, NativeObject.UserInfo[]>() { // from class: io.rong.imlib.LibHandlerStub.210
            @Override // io.rong.imlib.NativeClient.IResultCallbackEx
            public void onSuccess(Integer members, NativeObject.UserInfo[] userInfos) {
                ArrayList arrayList = new ArrayList();
                if (userInfos != null && userInfos.length > 0) {
                    for (NativeObject.UserInfo userInfo : userInfos) {
                        GroupMessageReader groupMessageReader = new GroupMessageReader();
                        groupMessageReader.setUserId(userInfo.getUserId());
                        groupMessageReader.setReadTime(userInfo.getJoinTime());
                        arrayList.add(groupMessageReader);
                    }
                }
                IGetMessageReaderCallback iGetMessageReaderCallback = callback;
                if (iGetMessageReaderCallback != null) {
                    try {
                        iGetMessageReaderCallback.onSuccess(members.intValue(), arrayList);
                    } catch (RemoteException e) {
                        LibHandlerStub.handleRemoteException(e);
                    }
                }
            }

            @Override // io.rong.imlib.NativeClient.IResultCallbackEx
            public void onError(int code) {
                IGetMessageReaderCallback iGetMessageReaderCallback = callback;
                if (iGetMessageReaderCallback != null) {
                    try {
                        iGetMessageReaderCallback.onError(code);
                    } catch (RemoteException e) {
                        LibHandlerStub.handleRemoteException(e);
                    }
                }
            }
        });
    }

    @Override // io.rong.imlib.IHandler
    public void uploadSDKVersion(String version, String appVersion) {
        this.mClient.updateSDKVersion(version, appVersion);
    }

    @Override // io.rong.imlib.IHandler
    public int SendRTCSignaling(String roomId, String signalingName, boolean isQuery, byte[] pbBuffer, int timeout, final IRTCSignalingCallback callback) throws RemoteException {
        return this.mClient.SendRTCSignaling(roomId, signalingName, isQuery, pbBuffer, timeout, new NativeClient.IResultCallback<byte[]>() { // from class: io.rong.imlib.LibHandlerStub.211
            @Override // io.rong.imlib.NativeClient.IResultCallback
            public void onSuccess(byte[] buffer) {
                try {
                    IRTCSignalingCallback iRTCSignalingCallback = callback;
                    if (iRTCSignalingCallback != null) {
                        iRTCSignalingCallback.OnSuccess(buffer);
                    }
                } catch (RemoteException e) {
                    RLog.e(LibHandlerStub.TAG, e.toString());
                }
            }

            @Override // io.rong.imlib.NativeClient.IResultCallback
            public void onError(int code) {
                try {
                    IRTCSignalingCallback iRTCSignalingCallback = callback;
                    if (iRTCSignalingCallback != null) {
                        iRTCSignalingCallback.OnError(code);
                    }
                } catch (RemoteException e) {
                    RLog.e(LibHandlerStub.TAG, e.toString());
                }
            }
        });
    }

    @Override // io.rong.imlib.IHandler
    public int CancelRTCSignaling(int[] requestId) throws RemoteException {
        return this.mClient.CancelRTCSignaling(requestId);
    }

    @Override // io.rong.imlib.IHandler
    public void SetRTCRoomEventListener(final IRTCRoomEventListener listener) throws RemoteException {
        if (listener != null) {
            this.mClient.SetRTCRoomEventListener(new NativeObject.RTCRoomEventListener() { // from class: io.rong.imlib.LibHandlerStub.212
                @Override // io.rong.imlib.NativeObject.RTCRoomEventListener
                public void OnEventReceived(byte[] pbBuffer) {
                    try {
                        IRTCRoomEventListener iRTCRoomEventListener = listener;
                        if (iRTCRoomEventListener != null) {
                            iRTCRoomEventListener.OnEventReceived(pbBuffer);
                        }
                    } catch (RemoteException e) {
                        RLog.e(LibHandlerStub.TAG, e.toString());
                    }
                }
            });
        }
    }

    @Override // io.rong.imlib.IHandler
    public void getTopStatus(String targetId, int conversationType, String channelId, final IBooleanCallback callback) throws RemoteException {
        final long jElapsedRealtime = SystemClock.elapsedRealtime();
        final String currentMethodName = StatsDataManager.getInstance().getCurrentMethodName(getClass(), new Object() { // from class: io.rong.imlib.LibHandlerStub.213
        }.getClass().getEnclosingMethod());
        this.mClient.getTopStatus(targetId, conversationType, channelId, new IBooleanCallback.Stub() { // from class: io.rong.imlib.LibHandlerStub.214
            @Override // io.rong.imlib.IBooleanCallback
            public void onComplete(boolean result) throws RemoteException {
                IBooleanCallback iBooleanCallback = callback;
                if (iBooleanCallback != null) {
                    iBooleanCallback.onComplete(result);
                }
                StatsDataManager.getInstance().recordMethodCall(result, currentMethodName, (int) (SystemClock.elapsedRealtime() - jElapsedRealtime));
            }

            @Override // io.rong.imlib.IBooleanCallback
            public void onFailure(int coreErrorCode) throws RemoteException {
                IBooleanCallback iBooleanCallback = callback;
                if (iBooleanCallback != null) {
                    iBooleanCallback.onFailure(coreErrorCode);
                }
                StatsDataManager.getInstance().recordMethodCall(false, currentMethodName, (int) (SystemClock.elapsedRealtime() - jElapsedRealtime));
            }
        });
    }

    @Override // io.rong.imlib.IHandler
    public void getUnreadCountByObjectName(String targetId, int conversationType, String[] objectNames, String channelId, final IIntegerCallback callback) throws RemoteException {
        final long jElapsedRealtime = SystemClock.elapsedRealtime();
        final String currentMethodName = StatsDataManager.getInstance().getCurrentMethodName(getClass(), new Object() { // from class: io.rong.imlib.LibHandlerStub.215
        }.getClass().getEnclosingMethod());
        this.mClient.getUnreadCountByObjectName(targetId, conversationType, objectNames, channelId, new IIntegerCallback.Stub() { // from class: io.rong.imlib.LibHandlerStub.216
            @Override // io.rong.imlib.IIntegerCallback
            public void onComplete(int result) throws RemoteException {
                IIntegerCallback iIntegerCallback = callback;
                if (iIntegerCallback != null) {
                    iIntegerCallback.onComplete(result);
                }
                StatsDataManager.getInstance().recordMethodCall(true, currentMethodName, (int) (SystemClock.elapsedRealtime() - jElapsedRealtime));
            }

            @Override // io.rong.imlib.IIntegerCallback
            public void onFailure(int coreErrorCode) throws RemoteException {
                IIntegerCallback iIntegerCallback = callback;
                if (iIntegerCallback != null) {
                    iIntegerCallback.onFailure(coreErrorCode);
                }
                StatsDataManager.getInstance().recordMethodCall(false, currentMethodName, (int) (SystemClock.elapsedRealtime() - jElapsedRealtime));
            }
        });
    }

    @Override // io.rong.imlib.IHandler
    public void clearMessagesUnreadStatusByTag(String tagId, final IBooleanCallback callback) throws RemoteException {
        final long jElapsedRealtime = SystemClock.elapsedRealtime();
        final String currentMethodName = StatsDataManager.getInstance().getCurrentMethodName(getClass(), new Object() { // from class: io.rong.imlib.LibHandlerStub.217
        }.getClass().getEnclosingMethod());
        this.mClient.clearMessagesUnreadStatusByTag(tagId, new IBooleanCallback.Stub() { // from class: io.rong.imlib.LibHandlerStub.218
            @Override // io.rong.imlib.IBooleanCallback
            public void onComplete(boolean result) throws RemoteException {
                IBooleanCallback iBooleanCallback = callback;
                if (iBooleanCallback != null) {
                    iBooleanCallback.onComplete(result);
                }
                StatsDataManager.getInstance().recordMethodCall(result, currentMethodName, (int) (SystemClock.elapsedRealtime() - jElapsedRealtime));
            }

            @Override // io.rong.imlib.IBooleanCallback
            public void onFailure(int coreErrorCode) throws RemoteException {
                IBooleanCallback iBooleanCallback = callback;
                if (iBooleanCallback != null) {
                    iBooleanCallback.onFailure(coreErrorCode);
                }
                StatsDataManager.getInstance().recordMethodCall(false, currentMethodName, (int) (SystemClock.elapsedRealtime() - jElapsedRealtime));
            }
        });
    }

    @Override // io.rong.imlib.IHandler
    public void clearConversationsByTag(String tagId, boolean deleteMessage, final IBooleanCallback callback) throws RemoteException {
        final long jElapsedRealtime = SystemClock.elapsedRealtime();
        final String currentMethodName = StatsDataManager.getInstance().getCurrentMethodName(getClass(), new Object() { // from class: io.rong.imlib.LibHandlerStub.219
        }.getClass().getEnclosingMethod());
        this.mClient.clearConversationsByTag(tagId, deleteMessage, new IBooleanCallback.Stub() { // from class: io.rong.imlib.LibHandlerStub.220
            @Override // io.rong.imlib.IBooleanCallback
            public void onComplete(boolean result) throws RemoteException {
                IBooleanCallback iBooleanCallback = callback;
                if (iBooleanCallback != null) {
                    iBooleanCallback.onComplete(result);
                }
                StatsDataManager.getInstance().recordMethodCall(result, currentMethodName, (int) (SystemClock.elapsedRealtime() - jElapsedRealtime));
            }

            @Override // io.rong.imlib.IBooleanCallback
            public void onFailure(int coreErrorCode) throws RemoteException {
                IBooleanCallback iBooleanCallback = callback;
                if (iBooleanCallback != null) {
                    iBooleanCallback.onFailure(coreErrorCode);
                }
                StatsDataManager.getInstance().recordMethodCall(false, currentMethodName, (int) (SystemClock.elapsedRealtime() - jElapsedRealtime));
            }
        });
    }

    /* JADX INFO: Access modifiers changed from: private */
    public void updateRTCProfile() {
        String rTCProfile = getRTCProfile();
        if (rTCProfile == null) {
            RLog.e(TAG, "updateRTCProfile,rtcProfile is null");
            return;
        }
        if (RongCoreClientImpl.isPrivateSDK() && TextUtils.isEmpty(rTCProfile)) {
            RLog.e(TAG, "updateRTCProfile,rtcProfile is empty");
            return;
        }
        FwLog.write(4, 0, "L-rtc_setting_changed-S", b.d, rTCProfile);
        try {
            updateVoIPCallInfo(rTCProfile);
        } catch (Exception e) {
            RLog.e(TAG, e.toString());
        }
    }

    private static void handleRuntimeException(RuntimeException e) {
        throw e;
    }

    private void processConversationList(List<Conversation> conversationList, int processLimit, IProgressResultCallback callback) throws RemoteException {
        int i;
        if (conversationList != null) {
            ArrayList arrayList = new ArrayList();
            Iterator<Conversation> it = conversationList.iterator();
            loop0: while (true) {
                i = 0;
                while (it.hasNext()) {
                    arrayList.add(it.next());
                    i++;
                    if (i >= processLimit) {
                        break;
                    }
                }
                callback.onNext(arrayList);
                arrayList.clear();
            }
            if (i > 0) {
                callback.onNext(arrayList);
                arrayList.clear();
            }
        }
        callback.onComplete();
    }

    /* JADX INFO: Access modifiers changed from: private */
    public static void handleRemoteException(Exception e) {
        e.printStackTrace();
    }

    private static class OperationCallback implements NativeClient.OperationCallback {
        private final IOperationCallback callback;

        public OperationCallback(IOperationCallback callback) {
            this.callback = callback;
        }

        @Override // io.rong.imlib.NativeClient.OperationCallback
        public void onSuccess() {
            IOperationCallback iOperationCallback = this.callback;
            if (iOperationCallback != null) {
                try {
                    iOperationCallback.onComplete();
                } catch (Exception e) {
                    LibHandlerStub.handleRemoteException(e);
                }
            }
        }

        @Override // io.rong.imlib.NativeClient.OperationCallback
        public void onError(final int code) {
            IOperationCallback iOperationCallback = this.callback;
            if (iOperationCallback != null) {
                try {
                    iOperationCallback.onFailure(code);
                } catch (Exception e) {
                    LibHandlerStub.handleRemoteException(e);
                }
            }
        }
    }

    private static class DefaultOperationCallbackEx extends IOperationCallbackEx.Stub {
        private final IOperationCallbackEx callback;
        private final String methodName;
        private final long startTime;

        public DefaultOperationCallbackEx(IOperationCallbackEx callback, long startTime, String methodName) {
            this.callback = callback;
            this.startTime = startTime;
            this.methodName = methodName;
        }

        @Override // io.rong.imlib.IOperationCallbackEx
        public void onComplete(int processCode) throws RemoteException {
            IOperationCallbackEx iOperationCallbackEx = this.callback;
            if (iOperationCallbackEx != null) {
                iOperationCallbackEx.onComplete(processCode);
            }
            StatsDataManager.getInstance().recordMethodCall(true, this.methodName, (int) (SystemClock.elapsedRealtime() - this.startTime));
        }

        @Override // io.rong.imlib.IOperationCallbackEx
        public void onFailure(int coreErrorCode, String context) throws RemoteException {
            IOperationCallbackEx iOperationCallbackEx = this.callback;
            if (iOperationCallbackEx != null) {
                iOperationCallbackEx.onFailure(coreErrorCode, context);
            }
            StatsDataManager.getInstance().recordMethodCall(false, this.methodName, (int) (SystemClock.elapsedRealtime() - this.startTime));
        }
    }

    private static class DefaultExamineCallback extends IExamineCallback.Stub {
        private final IExamineCallback callback;
        private final String methodName;
        private final long startTime;

        public DefaultExamineCallback(IExamineCallback callback, long startTime, String methodName) {
            this.callback = callback;
            this.startTime = startTime;
            this.methodName = methodName;
        }

        @Override // io.rong.imlib.IExamineCallback
        public void onComplete(int processCode) throws RemoteException {
            IExamineCallback iExamineCallback = this.callback;
            if (iExamineCallback != null) {
                iExamineCallback.onComplete(processCode);
            }
            StatsDataManager.getInstance().recordMethodCall(true, this.methodName, (int) (SystemClock.elapsedRealtime() - this.startTime));
        }

        @Override // io.rong.imlib.IExamineCallback
        public void onFailure(int coreErrorCode, List<String> errorKeys) throws RemoteException {
            IExamineCallback iExamineCallback = this.callback;
            if (iExamineCallback != null) {
                iExamineCallback.onFailure(coreErrorCode, errorKeys);
            }
            StatsDataManager.getInstance().recordMethodCall(false, this.methodName, (int) (SystemClock.elapsedRealtime() - this.startTime));
        }
    }

    private static class DefaultProgressResultCallback extends IProgressResultCallback.Stub {
        private final IProgressResultCallback callback;
        private final String methodName;
        private final long startTime;

        public DefaultProgressResultCallback(IProgressResultCallback callback, long startTime, String methodName) {
            this.callback = callback;
            this.startTime = startTime;
            this.methodName = methodName;
        }

        @Override // io.rong.imlib.IProgressResultCallback
        public void onNext(List model) throws RemoteException {
            IProgressResultCallback iProgressResultCallback = this.callback;
            if (iProgressResultCallback != null) {
                iProgressResultCallback.onNext(model);
            }
        }

        @Override // io.rong.imlib.IProgressResultCallback
        public void onComplete() throws RemoteException {
            IProgressResultCallback iProgressResultCallback = this.callback;
            if (iProgressResultCallback != null) {
                iProgressResultCallback.onComplete();
            }
            StatsDataManager.getInstance().recordMethodCall(true, this.methodName, (int) (SystemClock.elapsedRealtime() - this.startTime));
        }

        @Override // io.rong.imlib.IProgressResultCallback
        public void onFailure(int coreErrorCode) throws RemoteException {
            IProgressResultCallback iProgressResultCallback = this.callback;
            if (iProgressResultCallback != null) {
                iProgressResultCallback.onFailure(coreErrorCode);
            }
            StatsDataManager.getInstance().recordMethodCall(false, this.methodName, (int) (SystemClock.elapsedRealtime() - this.startTime));
        }
    }

    private static class DefaultProgressExResultCallback extends IProgressExResultCallback.Stub {
        private final IProgressExResultCallback callback;
        private final String methodName;
        private final long startTime;

        public DefaultProgressExResultCallback(IProgressExResultCallback callback, long startTime, String methodName) {
            this.callback = callback;
            this.startTime = startTime;
            this.methodName = methodName;
        }

        @Override // io.rong.imlib.IProgressExResultCallback
        public void onNext(List model) throws RemoteException {
            IProgressExResultCallback iProgressExResultCallback = this.callback;
            if (iProgressExResultCallback != null) {
                iProgressExResultCallback.onNext(model);
            }
        }

        @Override // io.rong.imlib.IProgressExResultCallback
        public void onComplete(Map map) throws RemoteException {
            IProgressExResultCallback iProgressExResultCallback = this.callback;
            if (iProgressExResultCallback != null) {
                iProgressExResultCallback.onComplete(map);
            }
            StatsDataManager.getInstance().recordMethodCall(true, this.methodName, (int) (SystemClock.elapsedRealtime() - this.startTime));
        }

        @Override // io.rong.imlib.IProgressExResultCallback
        public void onFailure(int coreErrorCode) throws RemoteException {
            IProgressExResultCallback iProgressExResultCallback = this.callback;
            if (iProgressExResultCallback != null) {
                iProgressExResultCallback.onFailure(coreErrorCode);
            }
            StatsDataManager.getInstance().recordMethodCall(false, this.methodName, (int) (SystemClock.elapsedRealtime() - this.startTime));
        }
    }

    private static class DefaultOperationCallback extends IOperationCallback.Stub {
        private final IOperationCallback callback;
        private final String methodName;
        private final long startTime;

        public DefaultOperationCallback(IOperationCallback callback, long startTime, String methodName) {
            this.callback = callback;
            this.startTime = startTime;
            this.methodName = methodName;
        }

        @Override // io.rong.imlib.IOperationCallback
        public void onComplete() throws RemoteException {
            IOperationCallback iOperationCallback = this.callback;
            if (iOperationCallback != null) {
                iOperationCallback.onComplete();
            }
            StatsDataManager.getInstance().recordMethodCall(true, this.methodName, (int) (SystemClock.elapsedRealtime() - this.startTime));
        }

        @Override // io.rong.imlib.IOperationCallback
        public void onFailure(int coreErrorCode) throws RemoteException {
            IOperationCallback iOperationCallback = this.callback;
            if (iOperationCallback != null) {
                iOperationCallback.onFailure(coreErrorCode);
            }
            StatsDataManager.getInstance().recordMethodCall(false, this.methodName, (int) (SystemClock.elapsedRealtime() - this.startTime));
        }
    }

    private static class DefaultPageResultCallback extends IPageResultCallback.Stub {
        private final IPageResultCallback callback;
        private final String methodName;
        private final long startTime;

        public DefaultPageResultCallback(IPageResultCallback callback, long startTime, String methodName) {
            this.callback = callback;
            this.startTime = startTime;
            this.methodName = methodName;
        }

        @Override // io.rong.imlib.IPageResultCallback
        public void onNext(List model) throws RemoteException {
            IPageResultCallback iPageResultCallback = this.callback;
            if (iPageResultCallback != null) {
                iPageResultCallback.onNext(model);
            }
        }

        @Override // io.rong.imlib.IPageResultCallback
        public void onComplete(String pageToken, int totalCount) throws RemoteException {
            IPageResultCallback iPageResultCallback = this.callback;
            if (iPageResultCallback != null) {
                iPageResultCallback.onComplete(pageToken, totalCount);
            }
            StatsDataManager.getInstance().recordMethodCall(true, this.methodName, (int) (SystemClock.elapsedRealtime() - this.startTime));
        }

        @Override // io.rong.imlib.IPageResultCallback
        public void onFailure(int coreErrorCode) throws RemoteException {
            IPageResultCallback iPageResultCallback = this.callback;
            if (iPageResultCallback != null) {
                iPageResultCallback.onFailure(coreErrorCode);
            }
            StatsDataManager.getInstance().recordMethodCall(false, this.methodName, (int) (SystemClock.elapsedRealtime() - this.startTime));
        }
    }

    private static class DefaultIntegerCallback extends IIntegerCallback.Stub {
        private final IIntegerCallback callback;
        private final String methodName;
        private final long startTime;

        public DefaultIntegerCallback(IIntegerCallback callback, long startTime, String methodName) {
            this.callback = callback;
            this.startTime = startTime;
            this.methodName = methodName;
        }

        @Override // io.rong.imlib.IIntegerCallback
        public void onComplete(int result) throws RemoteException {
            IIntegerCallback iIntegerCallback = this.callback;
            if (iIntegerCallback != null) {
                iIntegerCallback.onComplete(result);
            }
            StatsDataManager.getInstance().recordMethodCall(true, this.methodName, (int) (SystemClock.elapsedRealtime() - this.startTime));
        }

        @Override // io.rong.imlib.IIntegerCallback
        public void onFailure(int coreErrorCode) throws RemoteException {
            IIntegerCallback iIntegerCallback = this.callback;
            if (iIntegerCallback != null) {
                iIntegerCallback.onFailure(coreErrorCode);
            }
            StatsDataManager.getInstance().recordMethodCall(false, this.methodName, (int) (SystemClock.elapsedRealtime() - this.startTime));
        }
    }

    @Override // io.rong.imlib.IHandler
    public void getPrivateMessageDeliverTime(String channelId, String uid, final ILongCallback callback) {
        this.mClient.getPrivateMessageDeliverTime(channelId, uid, new NativeClient.IResultCallback<Long>() { // from class: io.rong.imlib.LibHandlerStub.221
            @Override // io.rong.imlib.NativeClient.IResultCallback
            public void onSuccess(Long deliverTime) {
                ILongCallback iLongCallback = callback;
                if (iLongCallback != null) {
                    try {
                        iLongCallback.onComplete(deliverTime.longValue());
                    } catch (RemoteException e) {
                        LibHandlerStub.handleRemoteException(e);
                    }
                }
            }

            @Override // io.rong.imlib.NativeClient.IResultCallback
            public void onError(int code) {
                ILongCallback iLongCallback = callback;
                if (iLongCallback != null) {
                    try {
                        iLongCallback.onFailure(code);
                    } catch (RemoteException e) {
                        LibHandlerStub.handleRemoteException(e);
                    }
                }
            }
        });
    }

    @Override // io.rong.imlib.IHandler
    public void getGroupMessageDeliverList(String groupId, String channelId, String msgUId, final IGetGroupMessageDeliverCallback callback) {
        this.mClient.getGroupMessageDeliverList(groupId, channelId, msgUId, new NativeClient.IResultCallbackEx<Integer, NativeObject.UserInfo[]>() { // from class: io.rong.imlib.LibHandlerStub.222
            @Override // io.rong.imlib.NativeClient.IResultCallbackEx
            public void onSuccess(Integer members, NativeObject.UserInfo[] userInfos) {
                ArrayList arrayList = new ArrayList();
                if (userInfos != null) {
                    for (NativeObject.UserInfo userInfo : userInfos) {
                        if (userInfo != null) {
                            GroupMessageDeliverUser groupMessageDeliverUser = new GroupMessageDeliverUser();
                            groupMessageDeliverUser.setUserId(userInfo.getUserId());
                            groupMessageDeliverUser.setDeliverTime(userInfo.getJoinTime());
                            arrayList.add(groupMessageDeliverUser);
                        }
                    }
                    IGetGroupMessageDeliverCallback iGetGroupMessageDeliverCallback = callback;
                    if (iGetGroupMessageDeliverCallback != null) {
                        try {
                            iGetGroupMessageDeliverCallback.onSuccess(members.intValue(), arrayList);
                        } catch (RemoteException e) {
                            LibHandlerStub.handleRemoteException(e);
                        }
                    }
                }
            }

            @Override // io.rong.imlib.NativeClient.IResultCallbackEx
            public void onError(int code) {
                IGetGroupMessageDeliverCallback iGetGroupMessageDeliverCallback = callback;
                if (iGetGroupMessageDeliverCallback != null) {
                    try {
                        iGetGroupMessageDeliverCallback.onError(code);
                    } catch (RemoteException e) {
                        LibHandlerStub.handleRemoteException(e);
                    }
                }
            }
        });
    }

    @Override // io.rong.imlib.IHandler
    public void setMessageDeliverListener(IMessageDeliverListener listener) throws RemoteException {
        this.mClient.setMessageDeliverListener(listener);
    }

    @Override // io.rong.imlib.IHandler
    public long getMessageDeliverTime(String msgUId) throws RemoteException {
        return this.mClient.getMessageDeliverTime(msgUId);
    }

    @Override // io.rong.imlib.IHandler
    public void forceReconnect(final IConnectStringCallback callback) throws RemoteException {
        ConnectionService.getInstance().forceReconnectOnHandler(new NativeClient.IConnectResultCallback<String>() { // from class: io.rong.imlib.LibHandlerStub.223
            @Override // io.rong.imlib.NativeClient.IConnectResultCallback
            public void OnDatabaseOpened(int code, boolean recreate) {
                IConnectStringCallback iConnectStringCallback = callback;
                if (iConnectStringCallback != null) {
                    try {
                        iConnectStringCallback.OnDatabaseOpened(code, recreate);
                    } catch (Exception e) {
                        LibHandlerStub.handleRemoteException(e);
                    }
                }
            }

            @Override // io.rong.imlib.NativeClient.IResultCallback
            public void onSuccess(final String userId) {
                if (callback != null) {
                    HeartBeatManager.getInstance().scheduleHeartbeat(LibHandlerStub.this.mContext);
                    try {
                        callback.onComplete(userId);
                    } catch (Exception e) {
                        LibHandlerStub.handleRemoteException(e);
                    }
                }
            }

            @Override // io.rong.imlib.NativeClient.IResultCallback
            public void onError(final int code) {
                HeartBeatManager.getInstance().removeHeartbeatFromAM(LibHandlerStub.this.mContext);
                IConnectStringCallback iConnectStringCallback = callback;
                if (iConnectStringCallback != null) {
                    try {
                        iConnectStringCallback.onFailure(code);
                    } catch (Exception e) {
                        LibHandlerStub.handleRemoteException(e);
                    }
                }
            }
        });
    }

    @Override // io.rong.imlib.IHandler
    public void getUltraGroupMentionCount(String targetId, final IIntegerCallback callback) throws RemoteException {
        final long jElapsedRealtime = SystemClock.elapsedRealtime();
        final String currentMethodName = StatsDataManager.getInstance().getCurrentMethodName(getClass(), new Object() { // from class: io.rong.imlib.LibHandlerStub.224
        }.getClass().getEnclosingMethod());
        this.mClient.getUltraGroupMentionCount(targetId, new IIntegerCallback.Stub() { // from class: io.rong.imlib.LibHandlerStub.225
            @Override // io.rong.imlib.IIntegerCallback
            public void onComplete(int result) throws RemoteException {
                IIntegerCallback iIntegerCallback = callback;
                if (iIntegerCallback != null) {
                    iIntegerCallback.onComplete(result);
                }
                StatsDataManager.getInstance().recordMethodCall(true, currentMethodName, (int) (SystemClock.elapsedRealtime() - jElapsedRealtime));
            }

            @Override // io.rong.imlib.IIntegerCallback
            public void onFailure(int coreErrorCode) throws RemoteException {
                IIntegerCallback iIntegerCallback = callback;
                if (iIntegerCallback != null) {
                    iIntegerCallback.onFailure(coreErrorCode);
                }
                StatsDataManager.getInstance().recordMethodCall(false, currentMethodName, (int) (SystemClock.elapsedRealtime() - jElapsedRealtime));
            }
        });
    }

    @Override // io.rong.imlib.IHandler
    public void syncUltraGroupReadStatus(final String targetId, final String channelId, final long timestamp, final IOperationCallback callback) throws RemoteException {
        final long jElapsedRealtime = SystemClock.elapsedRealtime();
        final String currentMethodName = StatsDataManager.getInstance().getCurrentMethodName(getClass(), new Object() { // from class: io.rong.imlib.LibHandlerStub.226
        }.getClass().getEnclosingMethod());
        this.mClient.syncUltraGroupReadStatus(targetId, channelId, timestamp, new NativeClient.OperationCallback() { // from class: io.rong.imlib.LibHandlerStub.227
            @Override // io.rong.imlib.NativeClient.OperationCallback
            public void onSuccess() {
                boolean z;
                IOperationCallback iOperationCallback = callback;
                if (iOperationCallback != null) {
                    try {
                        iOperationCallback.onComplete();
                        z = true;
                    } catch (Exception e) {
                        LibHandlerStub.handleRemoteException(e);
                        z = false;
                    }
                } else {
                    z = true;
                }
                StatsDataManager.getInstance().recordMethodCall(z, currentMethodName, (int) (SystemClock.elapsedRealtime() - jElapsedRealtime));
            }

            @Override // io.rong.imlib.NativeClient.OperationCallback
            public void onError(int code) {
                IOperationCallback iOperationCallback = callback;
                if (iOperationCallback != null) {
                    try {
                        iOperationCallback.onFailure(code);
                    } catch (Exception e) {
                        LibHandlerStub.handleRemoteException(e);
                    }
                }
                StatsDataManager.getInstance().recordMethodCall(false, currentMethodName, (int) (SystemClock.elapsedRealtime() - jElapsedRealtime));
            }
        });
    }

    @Override // io.rong.imlib.IHandler
    public void sendUltraGroupTypingStatus(final String targetId, final String channelId, final int operateType, final IOperationCallback callback) throws RemoteException {
        final long jElapsedRealtime = SystemClock.elapsedRealtime();
        final String currentMethodName = StatsDataManager.getInstance().getCurrentMethodName(getClass(), new Object() { // from class: io.rong.imlib.LibHandlerStub.228
        }.getClass().getEnclosingMethod());
        this.mClient.sendUltraGroupTypingStatus(targetId, channelId, operateType, new NativeClient.OperationCallback() { // from class: io.rong.imlib.LibHandlerStub.229
            @Override // io.rong.imlib.NativeClient.OperationCallback
            public void onSuccess() {
                boolean z;
                IOperationCallback iOperationCallback = callback;
                if (iOperationCallback != null) {
                    try {
                        iOperationCallback.onComplete();
                        z = true;
                    } catch (Exception e) {
                        LibHandlerStub.handleRemoteException(e);
                        z = false;
                    }
                } else {
                    z = true;
                }
                StatsDataManager.getInstance().recordMethodCall(z, currentMethodName, (int) (SystemClock.elapsedRealtime() - jElapsedRealtime));
            }

            @Override // io.rong.imlib.NativeClient.OperationCallback
            public void onError(int code) {
                IOperationCallback iOperationCallback = callback;
                if (iOperationCallback != null) {
                    try {
                        iOperationCallback.onFailure(code);
                    } catch (Exception e) {
                        LibHandlerStub.handleRemoteException(e);
                    }
                }
                StatsDataManager.getInstance().recordMethodCall(false, currentMethodName, (int) (SystemClock.elapsedRealtime() - jElapsedRealtime));
            }
        });
    }

    @Override // io.rong.imlib.IHandler
    public void deleteUltraGroupMessagesForAllChannel(final String targetId, final long timestamp, final IBooleanCallback callback) throws RemoteException {
        final long jElapsedRealtime = SystemClock.elapsedRealtime();
        final String currentMethodName = StatsDataManager.getInstance().getCurrentMethodName(getClass(), new Object() { // from class: io.rong.imlib.LibHandlerStub.230
        }.getClass().getEnclosingMethod());
        this.mClient.deleteUltraGroupMessagesForAllChannel(targetId, timestamp, new IBooleanCallback.Stub() { // from class: io.rong.imlib.LibHandlerStub.231
            @Override // io.rong.imlib.IBooleanCallback
            public void onComplete(boolean result) throws RemoteException {
                IBooleanCallback iBooleanCallback = callback;
                if (iBooleanCallback != null) {
                    iBooleanCallback.onComplete(result);
                }
                StatsDataManager.getInstance().recordMethodCall(true, currentMethodName, (int) (SystemClock.elapsedRealtime() - jElapsedRealtime));
            }

            @Override // io.rong.imlib.IBooleanCallback
            public void onFailure(int coreErrorCode) throws RemoteException {
                IBooleanCallback iBooleanCallback = callback;
                if (iBooleanCallback != null) {
                    iBooleanCallback.onFailure(coreErrorCode);
                }
                StatsDataManager.getInstance().recordMethodCall(false, currentMethodName, (int) (SystemClock.elapsedRealtime() - jElapsedRealtime));
            }
        });
    }

    @Override // io.rong.imlib.IHandler
    public void deleteUltraGroupMessages(final String targetId, final String channelId, final long timestamp, final IBooleanCallback callback) throws RemoteException {
        final long jElapsedRealtime = SystemClock.elapsedRealtime();
        final String currentMethodName = StatsDataManager.getInstance().getCurrentMethodName(getClass(), new Object() { // from class: io.rong.imlib.LibHandlerStub.232
        }.getClass().getEnclosingMethod());
        this.mClient.deleteUltraGroupMessages(targetId, channelId, timestamp, new IBooleanCallback.Stub() { // from class: io.rong.imlib.LibHandlerStub.233
            @Override // io.rong.imlib.IBooleanCallback
            public void onComplete(boolean result) throws RemoteException {
                IBooleanCallback iBooleanCallback = callback;
                if (iBooleanCallback != null) {
                    iBooleanCallback.onComplete(result);
                }
                StatsDataManager.getInstance().recordMethodCall(true, currentMethodName, (int) (SystemClock.elapsedRealtime() - jElapsedRealtime));
            }

            @Override // io.rong.imlib.IBooleanCallback
            public void onFailure(int coreErrorCode) throws RemoteException {
                IBooleanCallback iBooleanCallback = callback;
                if (iBooleanCallback != null) {
                    iBooleanCallback.onFailure(coreErrorCode);
                }
                StatsDataManager.getInstance().recordMethodCall(false, currentMethodName, (int) (SystemClock.elapsedRealtime() - jElapsedRealtime));
            }
        });
    }

    @Override // io.rong.imlib.IHandler
    public void deleteRemoteUltraGroupMessages(final String targetId, final String channelId, final long timestamp, final IOperationCallback callback) throws RemoteException {
        final long jElapsedRealtime = SystemClock.elapsedRealtime();
        final String currentMethodName = StatsDataManager.getInstance().getCurrentMethodName(getClass(), new Object() { // from class: io.rong.imlib.LibHandlerStub.234
        }.getClass().getEnclosingMethod());
        this.mClient.deleteRemoteUltraGroupMessages(targetId, channelId, timestamp, new NativeClient.OperationCallback() { // from class: io.rong.imlib.LibHandlerStub.235
            @Override // io.rong.imlib.NativeClient.OperationCallback
            public void onSuccess() {
                boolean z;
                IOperationCallback iOperationCallback = callback;
                if (iOperationCallback != null) {
                    try {
                        iOperationCallback.onComplete();
                        z = true;
                    } catch (Exception e) {
                        LibHandlerStub.handleRemoteException(e);
                        z = false;
                    }
                } else {
                    z = true;
                }
                StatsDataManager.getInstance().recordMethodCall(z, currentMethodName, (int) (SystemClock.elapsedRealtime() - jElapsedRealtime));
            }

            @Override // io.rong.imlib.NativeClient.OperationCallback
            public void onError(int code) {
                IOperationCallback iOperationCallback = callback;
                if (iOperationCallback != null) {
                    try {
                        iOperationCallback.onFailure(code);
                    } catch (Exception e) {
                        LibHandlerStub.handleRemoteException(e);
                    }
                }
                StatsDataManager.getInstance().recordMethodCall(false, currentMethodName, (int) (SystemClock.elapsedRealtime() - jElapsedRealtime));
            }
        });
    }

    @Override // io.rong.imlib.IHandler
    public void modifyUltraGroupMessage(final String uid, final byte[] messageContent, final List<String> searchableWord, final IOperationCallback callback) throws RemoteException {
        final long jElapsedRealtime = SystemClock.elapsedRealtime();
        final String currentMethodName = StatsDataManager.getInstance().getCurrentMethodName(getClass(), new Object() { // from class: io.rong.imlib.LibHandlerStub.236
        }.getClass().getEnclosingMethod());
        this.mClient.modifyUltraGroupMessage(uid, messageContent, searchableWord, new NativeClient.OperationCallback() { // from class: io.rong.imlib.LibHandlerStub.237
            @Override // io.rong.imlib.NativeClient.OperationCallback
            public void onSuccess() {
                boolean z;
                IOperationCallback iOperationCallback = callback;
                if (iOperationCallback != null) {
                    try {
                        iOperationCallback.onComplete();
                        z = true;
                    } catch (Exception e) {
                        LibHandlerStub.handleRemoteException(e);
                        z = false;
                    }
                } else {
                    z = true;
                }
                StatsDataManager.getInstance().recordMethodCall(z, currentMethodName, (int) (SystemClock.elapsedRealtime() - jElapsedRealtime));
            }

            @Override // io.rong.imlib.NativeClient.OperationCallback
            public void onError(int code) {
                IOperationCallback iOperationCallback = callback;
                if (iOperationCallback != null) {
                    try {
                        iOperationCallback.onFailure(code);
                    } catch (Exception e) {
                        LibHandlerStub.handleRemoteException(e);
                    }
                }
                StatsDataManager.getInstance().recordMethodCall(false, currentMethodName, (int) (SystemClock.elapsedRealtime() - jElapsedRealtime));
            }
        });
    }

    @Override // io.rong.imlib.IHandler
    public void getConversationListForAllChannel(int conversationType, String targetId, int countPerBatch, final IProgressResultCallback callback) throws RemoteException {
        final long jElapsedRealtime = SystemClock.elapsedRealtime();
        final String currentMethodName = StatsDataManager.getInstance().getCurrentMethodName(getClass(), new Object() { // from class: io.rong.imlib.LibHandlerStub.238
        }.getClass().getEnclosingMethod());
        this.mClient.getConversationListForAllChannel(conversationType, targetId, new IProgressResultCallback.Stub() { // from class: io.rong.imlib.LibHandlerStub.239
            @Override // io.rong.imlib.IProgressResultCallback
            public void onNext(List model) throws RemoteException {
                IProgressResultCallback iProgressResultCallback = callback;
                if (iProgressResultCallback != null) {
                    iProgressResultCallback.onNext(model);
                }
            }

            @Override // io.rong.imlib.IProgressResultCallback
            public void onComplete() throws RemoteException {
                IProgressResultCallback iProgressResultCallback = callback;
                if (iProgressResultCallback != null) {
                    iProgressResultCallback.onComplete();
                }
                StatsDataManager.getInstance().recordMethodCall(true, currentMethodName, (int) (SystemClock.elapsedRealtime() - jElapsedRealtime));
            }

            @Override // io.rong.imlib.IProgressResultCallback
            public void onFailure(int coreErrorCode) throws RemoteException {
                IProgressResultCallback iProgressResultCallback = callback;
                if (iProgressResultCallback != null) {
                    iProgressResultCallback.onComplete();
                }
                StatsDataManager.getInstance().recordMethodCall(false, currentMethodName, (int) (SystemClock.elapsedRealtime() - jElapsedRealtime));
            }
        });
    }

    @Override // io.rong.imlib.IHandler
    public void syncRcConfiguration(RCConfiguration configuration) throws RemoteException {
        RCConfiguration.getInstance().syncDataForIPC(configuration);
        RLog.d(TAG, RCConfiguration.getInstance().toString());
    }

    @Override // io.rong.imlib.IHandler
    public TranslationInfo getTranslationInfo(int messageId, String language) throws RemoteException {
        NativeObject.TranslationInfo translationInfo = this.mClient.getTranslationInfo(messageId, language);
        if (translationInfo == null) {
            return null;
        }
        TranslationInfo translationInfo2 = new TranslationInfo();
        translationInfo2.setMessageId((int) translationInfo.getMessageId());
        translationInfo2.setText(translationInfo.getText());
        translationInfo2.setTargetLanguage(translationInfo.getTargetLanguage());
        return translationInfo2;
    }

    @Override // io.rong.imlib.IHandler
    public void saveMessageTranslation(int message, String content, String targetLanguage) throws RemoteException {
        this.mClient.saveMessageTranslation(message, content, targetLanguage);
    }

    @Override // io.rong.imlib.IHandler
    public boolean isSupportTranslation() throws RemoteException {
        return this.mClient.isSupportTranslation();
    }

    @Override // io.rong.imlib.IHandler
    public String getAiAddress() throws RemoteException {
        return this.mClient.getAiAddress();
    }

    @Override // io.rong.imlib.IHandler
    public boolean isOpenSessionConversation() throws RemoteException {
        return this.mClient.isOpenSessionConversation();
    }

    @Override // io.rong.imlib.IHandler
    public SlowTaskConfig getSlowTaskConfig() throws RemoteException {
        return this.mClient.getSlowTaskConfig();
    }

    @Override // io.rong.imlib.IHandler
    public void getUltraGroupConversationListByBatch(int countPerBatch, final IProgressResultCallback callback) throws RemoteException {
        if (callback == null) {
            return;
        }
        final long jElapsedRealtime = SystemClock.elapsedRealtime();
        final String currentMethodName = StatsDataManager.getInstance().getCurrentMethodName(getClass(), new Object() { // from class: io.rong.imlib.LibHandlerStub.240
        }.getClass().getEnclosingMethod());
        this.mClient.getUltraGroupConversationList(new IProgressResultCallback.Stub() { // from class: io.rong.imlib.LibHandlerStub.241
            @Override // io.rong.imlib.IProgressResultCallback
            public void onNext(List model) throws RemoteException {
                IProgressResultCallback iProgressResultCallback = callback;
                if (iProgressResultCallback != null) {
                    iProgressResultCallback.onNext(model);
                }
            }

            @Override // io.rong.imlib.IProgressResultCallback
            public void onComplete() throws RemoteException {
                IProgressResultCallback iProgressResultCallback = callback;
                if (iProgressResultCallback != null) {
                    iProgressResultCallback.onComplete();
                }
                StatsDataManager.getInstance().recordMethodCall(true, currentMethodName, (int) (SystemClock.elapsedRealtime() - jElapsedRealtime));
            }

            @Override // io.rong.imlib.IProgressResultCallback
            public void onFailure(int coreErrorCode) throws RemoteException {
                IProgressResultCallback iProgressResultCallback = callback;
                if (iProgressResultCallback != null) {
                    iProgressResultCallback.onComplete();
                }
                StatsDataManager.getInstance().recordMethodCall(true, currentMethodName, (int) (SystemClock.elapsedRealtime() - jElapsedRealtime));
            }
        });
    }

    @Override // io.rong.imlib.IHandler
    public void updateUltraGroupMessageExpansion(final Map expansion, final String messageUId, final IOperationCallback callback) throws RemoteException {
        this.mClient.updateUltraGroupMessageExpansion(expansion, messageUId, new OperationCallback(callback));
    }

    @Override // io.rong.imlib.IHandler
    public void removeUltraMessageExpansion(final List<String> keyArray, final String messageUId, final IOperationCallback callback) throws RemoteException {
        this.mClient.removeUltraGroupMessageExpansion(keyArray, messageUId, new OperationCallback(callback));
    }

    @Override // io.rong.imlib.IHandler
    public void getBatchRemoteUltraGroupMessages(List<Message> msgList, final IGetBatchRemoteUltraGroupMessageCallback callback) throws RemoteException {
        this.mClient.getBatchRemoteUltraGroupMessages(msgList, new NativeClient.GetBatchRemoteUltraGroupMessageCallback() { // from class: io.rong.imlib.LibHandlerStub.242
            @Override // io.rong.imlib.NativeClient.GetBatchRemoteUltraGroupMessageCallback
            public void onSuccess(List<Message> matchedMsgList, List<Message> notMatchedMsgList) {
                IGetBatchRemoteUltraGroupMessageCallback iGetBatchRemoteUltraGroupMessageCallback = callback;
                if (iGetBatchRemoteUltraGroupMessageCallback != null) {
                    try {
                        iGetBatchRemoteUltraGroupMessageCallback.onSuccess(matchedMsgList, notMatchedMsgList);
                    } catch (RemoteException e) {
                        RLog.e(LibHandlerStub.TAG, e.toString());
                    }
                }
            }

            @Override // io.rong.imlib.NativeClient.GetBatchRemoteUltraGroupMessageCallback
            public void onError(int errorCode) {
                IGetBatchRemoteUltraGroupMessageCallback iGetBatchRemoteUltraGroupMessageCallback = callback;
                if (iGetBatchRemoteUltraGroupMessageCallback != null) {
                    try {
                        iGetBatchRemoteUltraGroupMessageCallback.onError(errorCode);
                    } catch (RemoteException e) {
                        RLog.e(LibHandlerStub.TAG, e.toString());
                    }
                }
            }
        });
    }

    @Override // io.rong.imlib.IHandler
    public void getConversationChannelNotificationLevel(final int type, final String targetId, final String channelId, final ILongCallback callback) {
        final long jElapsedRealtime = SystemClock.elapsedRealtime();
        final String currentMethodName = StatsDataManager.getInstance().getCurrentMethodName(getClass(), new Object() { // from class: io.rong.imlib.LibHandlerStub.243
        }.getClass().getEnclosingMethod());
        this.mClient.getConversationChannelNotificationLevel(Conversation.ConversationType.setValue(type), targetId, channelId, new NativeClient.IResultCallback<Integer>() { // from class: io.rong.imlib.LibHandlerStub.244
            @Override // io.rong.imlib.NativeClient.IResultCallback
            public void onSuccess(final Integer status) {
                boolean z;
                ILongCallback iLongCallback = callback;
                if (iLongCallback != null) {
                    try {
                        iLongCallback.onComplete(status.intValue());
                        z = true;
                    } catch (Exception e) {
                        LibHandlerStub.handleRemoteException(e);
                        z = false;
                    }
                } else {
                    z = true;
                }
                StatsDataManager.getInstance().recordMethodCall(z, currentMethodName, (int) (SystemClock.elapsedRealtime() - jElapsedRealtime));
            }

            @Override // io.rong.imlib.NativeClient.IResultCallback
            public void onError(final int errorCode) {
                ILongCallback iLongCallback = callback;
                if (iLongCallback != null) {
                    try {
                        iLongCallback.onFailure(errorCode);
                    } catch (Exception e) {
                        LibHandlerStub.handleRemoteException(e);
                    }
                }
                StatsDataManager.getInstance().recordMethodCall(false, currentMethodName, (int) (SystemClock.elapsedRealtime() - jElapsedRealtime));
            }
        });
    }

    @Override // io.rong.imlib.IHandler
    public void setConversationNotificationLevel(final int type, final String targetId, final int level, final IOperationCallback callback) {
        final long jElapsedRealtime = SystemClock.elapsedRealtime();
        final String currentMethodName = StatsDataManager.getInstance().getCurrentMethodName(getClass(), new Object() { // from class: io.rong.imlib.LibHandlerStub.245
        }.getClass().getEnclosingMethod());
        this.mClient.setConversationNotificationLevel(Conversation.ConversationType.setValue(type), targetId, level, new NativeClient.OperationCallback() { // from class: io.rong.imlib.LibHandlerStub.246
            @Override // io.rong.imlib.NativeClient.OperationCallback
            public void onSuccess() {
                IOperationCallback iOperationCallback = callback;
                if (iOperationCallback != null) {
                    try {
                        iOperationCallback.onComplete();
                    } catch (Exception e) {
                        LibHandlerStub.handleRemoteException(e);
                    }
                }
                StatsDataManager.getInstance().recordMethodCall(true, currentMethodName, (int) (SystemClock.elapsedRealtime() - jElapsedRealtime));
            }

            @Override // io.rong.imlib.NativeClient.OperationCallback
            public void onError(final int errorCode) {
                IOperationCallback iOperationCallback = callback;
                if (iOperationCallback != null) {
                    try {
                        iOperationCallback.onFailure(errorCode);
                    } catch (Exception e) {
                        LibHandlerStub.handleRemoteException(e);
                    }
                }
                StatsDataManager.getInstance().recordMethodCall(false, currentMethodName, (int) (SystemClock.elapsedRealtime() - jElapsedRealtime));
            }
        });
    }

    @Override // io.rong.imlib.IHandler
    public void setConversationsNotificationLevel(List<ConversationIdentifier> conversationIdentifierList, int level, final IOperationCallback callback) throws RemoteException {
        final long jElapsedRealtime = SystemClock.elapsedRealtime();
        final String currentMethodName = StatsDataManager.getInstance().getCurrentMethodName(getClass(), new Object() { // from class: io.rong.imlib.LibHandlerStub.247
        }.getClass().getEnclosingMethod());
        this.mClient.setConversationsNotificationLevel(conversationIdentifierList, level, new NativeClient.OperationCallback() { // from class: io.rong.imlib.LibHandlerStub.248
            @Override // io.rong.imlib.NativeClient.OperationCallback
            public void onSuccess() {
                IOperationCallback iOperationCallback = callback;
                if (iOperationCallback != null) {
                    try {
                        iOperationCallback.onComplete();
                    } catch (Exception e) {
                        LibHandlerStub.handleRemoteException(e);
                    }
                }
                StatsDataManager.getInstance().recordMethodCall(true, currentMethodName, (int) (SystemClock.elapsedRealtime() - jElapsedRealtime));
            }

            @Override // io.rong.imlib.NativeClient.OperationCallback
            public void onError(final int errorCode) {
                IOperationCallback iOperationCallback = callback;
                if (iOperationCallback != null) {
                    try {
                        iOperationCallback.onFailure(errorCode);
                    } catch (Exception e) {
                        LibHandlerStub.handleRemoteException(e);
                    }
                }
                StatsDataManager.getInstance().recordMethodCall(false, currentMethodName, (int) (SystemClock.elapsedRealtime() - jElapsedRealtime));
            }
        });
    }

    @Override // io.rong.imlib.IHandler
    public void getConversationNotificationLevel(final int type, final String targetId, final ILongCallback callback) {
        final long jElapsedRealtime = SystemClock.elapsedRealtime();
        final String currentMethodName = StatsDataManager.getInstance().getCurrentMethodName(getClass(), new Object() { // from class: io.rong.imlib.LibHandlerStub.249
        }.getClass().getEnclosingMethod());
        this.mClient.getConversationNotificationLevel(Conversation.ConversationType.setValue(type), targetId, new NativeClient.IResultCallback<Integer>() { // from class: io.rong.imlib.LibHandlerStub.250
            @Override // io.rong.imlib.NativeClient.IResultCallback
            public void onSuccess(final Integer status) {
                boolean z;
                ILongCallback iLongCallback = callback;
                if (iLongCallback != null) {
                    try {
                        iLongCallback.onComplete(status.intValue());
                        z = true;
                    } catch (Exception e) {
                        LibHandlerStub.handleRemoteException(e);
                        z = false;
                    }
                } else {
                    z = true;
                }
                StatsDataManager.getInstance().recordMethodCall(z, currentMethodName, (int) (SystemClock.elapsedRealtime() - jElapsedRealtime));
            }

            @Override // io.rong.imlib.NativeClient.IResultCallback
            public void onError(final int errorCode) {
                ILongCallback iLongCallback = callback;
                if (iLongCallback != null) {
                    try {
                        iLongCallback.onFailure(errorCode);
                    } catch (Exception e) {
                        LibHandlerStub.handleRemoteException(e);
                    }
                }
                StatsDataManager.getInstance().recordMethodCall(false, currentMethodName, (int) (SystemClock.elapsedRealtime() - jElapsedRealtime));
            }
        });
    }

    @Override // io.rong.imlib.IHandler
    public void setConversationTypeNotificationLevel(final int type, final int level, final IOperationCallback callback) {
        final long jElapsedRealtime = SystemClock.elapsedRealtime();
        final String currentMethodName = StatsDataManager.getInstance().getCurrentMethodName(getClass(), new Object() { // from class: io.rong.imlib.LibHandlerStub.251
        }.getClass().getEnclosingMethod());
        this.mClient.setConversationTypeNotificationLevel(Conversation.ConversationType.setValue(type), level, new NativeClient.OperationCallback() { // from class: io.rong.imlib.LibHandlerStub.252
            @Override // io.rong.imlib.NativeClient.OperationCallback
            public void onSuccess() {
                IOperationCallback iOperationCallback = callback;
                if (iOperationCallback != null) {
                    try {
                        iOperationCallback.onComplete();
                    } catch (Exception e) {
                        LibHandlerStub.handleRemoteException(e);
                    }
                }
                StatsDataManager.getInstance().recordMethodCall(true, currentMethodName, (int) (SystemClock.elapsedRealtime() - jElapsedRealtime));
            }

            @Override // io.rong.imlib.NativeClient.OperationCallback
            public void onError(final int errorCode) {
                IOperationCallback iOperationCallback = callback;
                if (iOperationCallback != null) {
                    try {
                        iOperationCallback.onFailure(errorCode);
                    } catch (Exception e) {
                        LibHandlerStub.handleRemoteException(e);
                    }
                }
                StatsDataManager.getInstance().recordMethodCall(false, currentMethodName, (int) (SystemClock.elapsedRealtime() - jElapsedRealtime));
            }
        });
    }

    @Override // io.rong.imlib.IHandler
    public void getConversationTypeNotificationLevel(final int type, final ILongCallback callback) {
        final long jElapsedRealtime = SystemClock.elapsedRealtime();
        final String currentMethodName = StatsDataManager.getInstance().getCurrentMethodName(getClass(), new Object() { // from class: io.rong.imlib.LibHandlerStub.253
        }.getClass().getEnclosingMethod());
        this.mClient.getConversationTypeNotificationLevel(Conversation.ConversationType.setValue(type), new NativeClient.IResultCallback<Integer>() { // from class: io.rong.imlib.LibHandlerStub.254
            @Override // io.rong.imlib.NativeClient.IResultCallback
            public void onSuccess(final Integer status) {
                boolean z;
                ILongCallback iLongCallback = callback;
                if (iLongCallback != null) {
                    try {
                        iLongCallback.onComplete(status.intValue());
                        z = true;
                    } catch (Exception e) {
                        LibHandlerStub.handleRemoteException(e);
                        z = false;
                    }
                } else {
                    z = true;
                }
                StatsDataManager.getInstance().recordMethodCall(z, currentMethodName, (int) (SystemClock.elapsedRealtime() - jElapsedRealtime));
            }

            @Override // io.rong.imlib.NativeClient.IResultCallback
            public void onError(final int errorCode) {
                ILongCallback iLongCallback = callback;
                if (iLongCallback != null) {
                    try {
                        iLongCallback.onFailure(errorCode);
                    } catch (Exception e) {
                        LibHandlerStub.handleRemoteException(e);
                    }
                }
                StatsDataManager.getInstance().recordMethodCall(false, currentMethodName, (int) (SystemClock.elapsedRealtime() - jElapsedRealtime));
            }
        });
    }

    @Override // io.rong.imlib.IHandler
    public void getUltraGroupConversationDefaultNotificationLevel(final String targetId, final ILongCallback callback) {
        final long jElapsedRealtime = SystemClock.elapsedRealtime();
        final String currentMethodName = StatsDataManager.getInstance().getCurrentMethodName(getClass(), new Object() { // from class: io.rong.imlib.LibHandlerStub.255
        }.getClass().getEnclosingMethod());
        this.mClient.getUltraGroupConversationDefaultNotificationLevel(targetId, new NativeClient.IResultCallback<Integer>() { // from class: io.rong.imlib.LibHandlerStub.256
            @Override // io.rong.imlib.NativeClient.IResultCallback
            public void onSuccess(final Integer status) {
                boolean z;
                ILongCallback iLongCallback = callback;
                if (iLongCallback != null) {
                    try {
                        iLongCallback.onComplete(status.intValue());
                        z = true;
                    } catch (Exception e) {
                        LibHandlerStub.handleRemoteException(e);
                        z = false;
                    }
                } else {
                    z = true;
                }
                StatsDataManager.getInstance().recordMethodCall(z, currentMethodName, (int) (SystemClock.elapsedRealtime() - jElapsedRealtime));
            }

            @Override // io.rong.imlib.NativeClient.IResultCallback
            public void onError(final int errorCode) {
                ILongCallback iLongCallback = callback;
                if (iLongCallback != null) {
                    try {
                        iLongCallback.onFailure(errorCode);
                    } catch (Exception e) {
                        LibHandlerStub.handleRemoteException(e);
                    }
                }
                StatsDataManager.getInstance().recordMethodCall(false, currentMethodName, (int) (SystemClock.elapsedRealtime() - jElapsedRealtime));
            }
        });
    }

    @Override // io.rong.imlib.IHandler
    public void getUltraGroupConversationChannelDefaultNotificationLevel(final String targetId, final String channelId, final ILongCallback callback) {
        final long jElapsedRealtime = SystemClock.elapsedRealtime();
        final String currentMethodName = StatsDataManager.getInstance().getCurrentMethodName(getClass(), new Object() { // from class: io.rong.imlib.LibHandlerStub.257
        }.getClass().getEnclosingMethod());
        this.mClient.getUltraGroupConversationChannelDefaultNotificationLevel(targetId, channelId, new NativeClient.IResultCallback<Integer>() { // from class: io.rong.imlib.LibHandlerStub.258
            @Override // io.rong.imlib.NativeClient.IResultCallback
            public void onSuccess(final Integer status) {
                boolean z;
                ILongCallback iLongCallback = callback;
                if (iLongCallback != null) {
                    try {
                        iLongCallback.onComplete(status.intValue());
                        z = true;
                    } catch (Exception e) {
                        LibHandlerStub.handleRemoteException(e);
                        z = false;
                    }
                } else {
                    z = true;
                }
                StatsDataManager.getInstance().recordMethodCall(z, currentMethodName, (int) (SystemClock.elapsedRealtime() - jElapsedRealtime));
            }

            @Override // io.rong.imlib.NativeClient.IResultCallback
            public void onError(final int errorCode) {
                ILongCallback iLongCallback = callback;
                if (iLongCallback != null) {
                    try {
                        iLongCallback.onFailure(errorCode);
                    } catch (Exception e) {
                        LibHandlerStub.handleRemoteException(e);
                    }
                }
                StatsDataManager.getInstance().recordMethodCall(false, currentMethodName, (int) (SystemClock.elapsedRealtime() - jElapsedRealtime));
            }
        });
    }

    @Override // io.rong.imlib.IHandler
    public void setUltraGroupConversationDefaultNotificationLevel(final String targetId, final int level, final IOperationCallback callback) {
        final long jElapsedRealtime = SystemClock.elapsedRealtime();
        final String currentMethodName = StatsDataManager.getInstance().getCurrentMethodName(getClass(), new Object() { // from class: io.rong.imlib.LibHandlerStub.259
        }.getClass().getEnclosingMethod());
        this.mClient.setUltraGroupConversationDefaultNotificationLevel(targetId, level, new NativeClient.OperationCallback() { // from class: io.rong.imlib.LibHandlerStub.260
            @Override // io.rong.imlib.NativeClient.OperationCallback
            public void onSuccess() {
                IOperationCallback iOperationCallback = callback;
                if (iOperationCallback != null) {
                    try {
                        iOperationCallback.onComplete();
                    } catch (Exception e) {
                        LibHandlerStub.handleRemoteException(e);
                    }
                }
                StatsDataManager.getInstance().recordMethodCall(true, currentMethodName, (int) (SystemClock.elapsedRealtime() - jElapsedRealtime));
            }

            @Override // io.rong.imlib.NativeClient.OperationCallback
            public void onError(final int errorCode) {
                IOperationCallback iOperationCallback = callback;
                if (iOperationCallback != null) {
                    try {
                        iOperationCallback.onFailure(errorCode);
                    } catch (Exception e) {
                        LibHandlerStub.handleRemoteException(e);
                    }
                }
                StatsDataManager.getInstance().recordMethodCall(false, currentMethodName, (int) (SystemClock.elapsedRealtime() - jElapsedRealtime));
            }
        });
    }

    @Override // io.rong.imlib.IHandler
    public void setUltraGroupConversationChannelDefaultNotificationLevel(final String targetId, final String channelId, final int level, final IOperationCallback callback) {
        final long jElapsedRealtime = SystemClock.elapsedRealtime();
        final String currentMethodName = StatsDataManager.getInstance().getCurrentMethodName(getClass(), new Object() { // from class: io.rong.imlib.LibHandlerStub.261
        }.getClass().getEnclosingMethod());
        this.mClient.setUltraGroupConversationChannelDefaultNotificationLevel(targetId, channelId, level, new NativeClient.OperationCallback() { // from class: io.rong.imlib.LibHandlerStub.262
            @Override // io.rong.imlib.NativeClient.OperationCallback
            public void onSuccess() {
                IOperationCallback iOperationCallback = callback;
                if (iOperationCallback != null) {
                    try {
                        iOperationCallback.onComplete();
                    } catch (Exception e) {
                        LibHandlerStub.handleRemoteException(e);
                    }
                }
                StatsDataManager.getInstance().recordMethodCall(true, currentMethodName, (int) (SystemClock.elapsedRealtime() - jElapsedRealtime));
            }

            @Override // io.rong.imlib.NativeClient.OperationCallback
            public void onError(final int errorCode) {
                IOperationCallback iOperationCallback = callback;
                if (iOperationCallback != null) {
                    try {
                        iOperationCallback.onFailure(errorCode);
                    } catch (Exception e) {
                        LibHandlerStub.handleRemoteException(e);
                    }
                }
                StatsDataManager.getInstance().recordMethodCall(false, currentMethodName, (int) (SystemClock.elapsedRealtime() - jElapsedRealtime));
            }
        });
    }

    @Override // io.rong.imlib.IHandler
    public void getUltraGroupUnreadCount(String targetId, final IIntegerCallback callback) throws RemoteException {
        final long jElapsedRealtime = SystemClock.elapsedRealtime();
        final String currentMethodName = StatsDataManager.getInstance().getCurrentMethodName(getClass(), new Object() { // from class: io.rong.imlib.LibHandlerStub.263
        }.getClass().getEnclosingMethod());
        this.mClient.getUltraGroupUnreadCount(targetId, new IIntegerCallback.Stub() { // from class: io.rong.imlib.LibHandlerStub.264
            @Override // io.rong.imlib.IIntegerCallback
            public void onComplete(int result) throws RemoteException {
                IIntegerCallback iIntegerCallback = callback;
                if (iIntegerCallback != null) {
                    iIntegerCallback.onComplete(result);
                }
                StatsDataManager.getInstance().recordMethodCall(true, currentMethodName, (int) (SystemClock.elapsedRealtime() - jElapsedRealtime));
            }

            @Override // io.rong.imlib.IIntegerCallback
            public void onFailure(int coreErrorCode) throws RemoteException {
                IIntegerCallback iIntegerCallback = callback;
                if (iIntegerCallback != null) {
                    iIntegerCallback.onFailure(coreErrorCode);
                }
                StatsDataManager.getInstance().recordMethodCall(false, currentMethodName, (int) (SystemClock.elapsedRealtime() - jElapsedRealtime));
            }
        });
    }

    @Override // io.rong.imlib.IHandler
    public void getUltraGroupAllUnreadCount(final IIntegerCallback callback) throws RemoteException {
        final long jElapsedRealtime = SystemClock.elapsedRealtime();
        final String currentMethodName = StatsDataManager.getInstance().getCurrentMethodName(getClass(), new Object() { // from class: io.rong.imlib.LibHandlerStub.265
        }.getClass().getEnclosingMethod());
        this.mClient.getUltraGroupAllUnreadCount(new IIntegerCallback.Stub() { // from class: io.rong.imlib.LibHandlerStub.266
            @Override // io.rong.imlib.IIntegerCallback
            public void onComplete(int result) throws RemoteException {
                IIntegerCallback iIntegerCallback = callback;
                if (iIntegerCallback != null) {
                    iIntegerCallback.onComplete(result);
                }
                StatsDataManager.getInstance().recordMethodCall(true, currentMethodName, (int) (SystemClock.elapsedRealtime() - jElapsedRealtime));
            }

            @Override // io.rong.imlib.IIntegerCallback
            public void onFailure(int coreErrorCode) throws RemoteException {
                IIntegerCallback iIntegerCallback = callback;
                if (iIntegerCallback != null) {
                    iIntegerCallback.onFailure(coreErrorCode);
                }
                StatsDataManager.getInstance().recordMethodCall(false, currentMethodName, (int) (SystemClock.elapsedRealtime() - jElapsedRealtime));
            }
        });
    }

    @Override // io.rong.imlib.IHandler
    public void getUltraGroupAllUnreadMentionedCount(final IIntegerCallback callback) throws RemoteException {
        final long jElapsedRealtime = SystemClock.elapsedRealtime();
        final String currentMethodName = StatsDataManager.getInstance().getCurrentMethodName(getClass(), new Object() { // from class: io.rong.imlib.LibHandlerStub.267
        }.getClass().getEnclosingMethod());
        this.mClient.getUltraGroupAllUnreadMentionedCount(new IIntegerCallback.Stub() { // from class: io.rong.imlib.LibHandlerStub.268
            @Override // io.rong.imlib.IIntegerCallback
            public void onComplete(int result) throws RemoteException {
                IIntegerCallback iIntegerCallback = callback;
                if (iIntegerCallback != null) {
                    iIntegerCallback.onComplete(result);
                }
                StatsDataManager.getInstance().recordMethodCall(true, currentMethodName, (int) (SystemClock.elapsedRealtime() - jElapsedRealtime));
            }

            @Override // io.rong.imlib.IIntegerCallback
            public void onFailure(int coreErrorCode) throws RemoteException {
                IIntegerCallback iIntegerCallback = callback;
                if (iIntegerCallback != null) {
                    iIntegerCallback.onFailure(coreErrorCode);
                }
                StatsDataManager.getInstance().recordMethodCall(false, currentMethodName, (int) (SystemClock.elapsedRealtime() - jElapsedRealtime));
            }
        });
    }

    @Override // io.rong.imlib.IHandler
    public void getConversationListWithAllChannel(int[] types, int countPerBatch, final IProgressResultCallback callback) throws RemoteException {
        final long jElapsedRealtime = SystemClock.elapsedRealtime();
        final String currentMethodName = StatsDataManager.getInstance().getCurrentMethodName(getClass(), new Object() { // from class: io.rong.imlib.LibHandlerStub.269
        }.getClass().getEnclosingMethod());
        this.mClient.getConversationListWithAllChannel(types, new IProgressResultCallback.Stub() { // from class: io.rong.imlib.LibHandlerStub.270
            @Override // io.rong.imlib.IProgressResultCallback
            public void onNext(List model) throws RemoteException {
                IProgressResultCallback iProgressResultCallback = callback;
                if (iProgressResultCallback != null) {
                    iProgressResultCallback.onNext(model);
                }
            }

            @Override // io.rong.imlib.IProgressResultCallback
            public void onComplete() throws RemoteException {
                IProgressResultCallback iProgressResultCallback = callback;
                if (iProgressResultCallback != null) {
                    iProgressResultCallback.onComplete();
                }
                StatsDataManager.getInstance().recordMethodCall(true, currentMethodName, (int) (SystemClock.elapsedRealtime() - jElapsedRealtime));
            }

            @Override // io.rong.imlib.IProgressResultCallback
            public void onFailure(int coreErrorCode) throws RemoteException {
                IProgressResultCallback iProgressResultCallback = callback;
                if (iProgressResultCallback != null) {
                    iProgressResultCallback.onComplete();
                }
                StatsDataManager.getInstance().recordMethodCall(false, currentMethodName, (int) (SystemClock.elapsedRealtime() - jElapsedRealtime));
            }
        });
    }

    @Override // io.rong.imlib.IHandler
    public void getConversationListWithAllChannelByPage(int[] types, long ts, int count, int countPerBatch, final IProgressResultCallback callback) throws RemoteException {
        final long jElapsedRealtime = SystemClock.elapsedRealtime();
        final String currentMethodName = StatsDataManager.getInstance().getCurrentMethodName(getClass(), new Object() { // from class: io.rong.imlib.LibHandlerStub.271
        }.getClass().getEnclosingMethod());
        this.mClient.getConversationListWithAllChannelByPage(types, ts, count, new IProgressResultCallback.Stub() { // from class: io.rong.imlib.LibHandlerStub.272
            @Override // io.rong.imlib.IProgressResultCallback
            public void onNext(List model) throws RemoteException {
                IProgressResultCallback iProgressResultCallback = callback;
                if (iProgressResultCallback != null) {
                    iProgressResultCallback.onNext(model);
                }
            }

            @Override // io.rong.imlib.IProgressResultCallback
            public void onComplete() throws RemoteException {
                IProgressResultCallback iProgressResultCallback = callback;
                if (iProgressResultCallback != null) {
                    iProgressResultCallback.onComplete();
                }
                StatsDataManager.getInstance().recordMethodCall(true, currentMethodName, (int) (SystemClock.elapsedRealtime() - jElapsedRealtime));
            }

            @Override // io.rong.imlib.IProgressResultCallback
            public void onFailure(int coreErrorCode) throws RemoteException {
                IProgressResultCallback iProgressResultCallback = callback;
                if (iProgressResultCallback != null) {
                    iProgressResultCallback.onComplete();
                }
                StatsDataManager.getInstance().recordMethodCall(true, currentMethodName, (int) (SystemClock.elapsedRealtime() - jElapsedRealtime));
            }
        });
    }

    @Override // io.rong.imlib.IHandler
    public void searchMessageForAllChannel(String targetId, int categoryId, String keyword, int count, long timestamp, final IProgressResultCallback callback) throws RemoteException {
        final long jElapsedRealtime = SystemClock.elapsedRealtime();
        final String currentMethodName = StatsDataManager.getInstance().getCurrentMethodName(getClass(), new Object() { // from class: io.rong.imlib.LibHandlerStub.273
        }.getClass().getEnclosingMethod());
        this.mClient.searchMessageForAllChannel(targetId, categoryId, keyword, count, timestamp, new IProgressResultCallback.Stub() { // from class: io.rong.imlib.LibHandlerStub.274
            @Override // io.rong.imlib.IProgressResultCallback
            public void onNext(List model) throws RemoteException {
                IProgressResultCallback iProgressResultCallback = callback;
                if (iProgressResultCallback != null) {
                    iProgressResultCallback.onNext(model);
                }
            }

            @Override // io.rong.imlib.IProgressResultCallback
            public void onComplete() throws RemoteException {
                IProgressResultCallback iProgressResultCallback = callback;
                if (iProgressResultCallback != null) {
                    iProgressResultCallback.onComplete();
                }
                StatsDataManager.getInstance().recordMethodCall(true, currentMethodName, (int) (SystemClock.elapsedRealtime() - jElapsedRealtime));
            }

            @Override // io.rong.imlib.IProgressResultCallback
            public void onFailure(int coreErrorCode) throws RemoteException {
                IProgressResultCallback iProgressResultCallback = callback;
                if (iProgressResultCallback != null) {
                    iProgressResultCallback.onFailure(coreErrorCode);
                }
                StatsDataManager.getInstance().recordMethodCall(false, currentMethodName, (int) (SystemClock.elapsedRealtime() - jElapsedRealtime));
            }
        });
    }

    @Override // io.rong.imlib.IHandler
    public void searchMessageByTimestampForAllChannel(String targetId, int categoryId, String keyword, long startTime, long endTime, int offset, int limit, final IProgressResultCallback callback) throws RemoteException {
        final long jElapsedRealtime = SystemClock.elapsedRealtime();
        final String currentMethodName = StatsDataManager.getInstance().getCurrentMethodName(getClass(), new Object() { // from class: io.rong.imlib.LibHandlerStub.275
        }.getClass().getEnclosingMethod());
        this.mClient.searchMessageByTimestampForAllChannel(targetId, categoryId, keyword, startTime, endTime, offset, limit, new IProgressResultCallback.Stub() { // from class: io.rong.imlib.LibHandlerStub.276
            @Override // io.rong.imlib.IProgressResultCallback
            public void onNext(List model) throws RemoteException {
                IProgressResultCallback iProgressResultCallback = callback;
                if (iProgressResultCallback != null) {
                    iProgressResultCallback.onNext(model);
                }
            }

            @Override // io.rong.imlib.IProgressResultCallback
            public void onComplete() throws RemoteException {
                IProgressResultCallback iProgressResultCallback = callback;
                if (iProgressResultCallback != null) {
                    iProgressResultCallback.onComplete();
                }
                StatsDataManager.getInstance().recordMethodCall(true, currentMethodName, (int) (SystemClock.elapsedRealtime() - jElapsedRealtime));
            }

            @Override // io.rong.imlib.IProgressResultCallback
            public void onFailure(int coreErrorCode) throws RemoteException {
                IProgressResultCallback iProgressResultCallback = callback;
                if (iProgressResultCallback != null) {
                    iProgressResultCallback.onFailure(coreErrorCode);
                }
                StatsDataManager.getInstance().recordMethodCall(false, currentMethodName, (int) (SystemClock.elapsedRealtime() - jElapsedRealtime));
            }
        });
    }

    @Override // io.rong.imlib.IHandler
    public void searchConversationForAllChannel(String keyword, int[] types, String[] objName, final IProgressResultCallback callback) throws RemoteException {
        final long jElapsedRealtime = SystemClock.elapsedRealtime();
        final String currentMethodName = StatsDataManager.getInstance().getCurrentMethodName(getClass(), new Object() { // from class: io.rong.imlib.LibHandlerStub.277
        }.getClass().getEnclosingMethod());
        this.mClient.searchConversationForAllChannel(keyword, types, objName, new IProgressResultCallback.Stub() { // from class: io.rong.imlib.LibHandlerStub.278
            @Override // io.rong.imlib.IProgressResultCallback
            public void onNext(List model) throws RemoteException {
                IProgressResultCallback iProgressResultCallback = callback;
                if (iProgressResultCallback != null) {
                    iProgressResultCallback.onNext(model);
                }
            }

            @Override // io.rong.imlib.IProgressResultCallback
            public void onComplete() throws RemoteException {
                IProgressResultCallback iProgressResultCallback = callback;
                if (iProgressResultCallback != null) {
                    iProgressResultCallback.onComplete();
                }
                StatsDataManager.getInstance().recordMethodCall(true, currentMethodName, (int) (SystemClock.elapsedRealtime() - jElapsedRealtime));
            }

            @Override // io.rong.imlib.IProgressResultCallback
            public void onFailure(int coreErrorCode) throws RemoteException {
                IProgressResultCallback iProgressResultCallback = callback;
                if (iProgressResultCallback != null) {
                    iProgressResultCallback.onFailure(coreErrorCode);
                }
                StatsDataManager.getInstance().recordMethodCall(false, currentMethodName, (int) (SystemClock.elapsedRealtime() - jElapsedRealtime));
            }
        });
    }

    @Override // io.rong.imlib.IHandler
    public void getUltraGroupChannelList(String targetId, int channelType, int countPerBatch, final IProgressResultCallback callback) throws RemoteException {
        if (callback == null) {
            return;
        }
        final long jElapsedRealtime = SystemClock.elapsedRealtime();
        final String currentMethodName = StatsDataManager.getInstance().getCurrentMethodName(getClass(), new Object() { // from class: io.rong.imlib.LibHandlerStub.279
        }.getClass().getEnclosingMethod());
        this.mClient.getUltraGroupChannelList(targetId, channelType, new IProgressResultCallback.Stub() { // from class: io.rong.imlib.LibHandlerStub.280
            @Override // io.rong.imlib.IProgressResultCallback
            public void onNext(List model) throws RemoteException {
                IProgressResultCallback iProgressResultCallback = callback;
                if (iProgressResultCallback != null) {
                    iProgressResultCallback.onNext(model);
                }
            }

            @Override // io.rong.imlib.IProgressResultCallback
            public void onComplete() throws RemoteException {
                IProgressResultCallback iProgressResultCallback = callback;
                if (iProgressResultCallback != null) {
                    iProgressResultCallback.onComplete();
                }
                StatsDataManager.getInstance().recordMethodCall(true, currentMethodName, (int) (SystemClock.elapsedRealtime() - jElapsedRealtime));
            }

            @Override // io.rong.imlib.IProgressResultCallback
            public void onFailure(int coreErrorCode) throws RemoteException {
                IProgressResultCallback iProgressResultCallback = callback;
                if (iProgressResultCallback != null) {
                    iProgressResultCallback.onComplete();
                }
                StatsDataManager.getInstance().recordMethodCall(false, currentMethodName, (int) (SystemClock.elapsedRealtime() - jElapsedRealtime));
            }
        });
    }

    @Override // io.rong.imlib.IHandler
    public void setRLogLevel(int level) throws RemoteException {
        this.mClient.setConsoleLogLevel(level);
    }

    @Override // io.rong.imlib.IHandler
    public void getLevelUnreadCount(int[] types, int[] levels, final IIntegerCallback callback) throws RemoteException {
        final long jElapsedRealtime = SystemClock.elapsedRealtime();
        final String currentMethodName = StatsDataManager.getInstance().getCurrentMethodName(getClass(), new Object() { // from class: io.rong.imlib.LibHandlerStub.281
        }.getClass().getEnclosingMethod());
        this.mClient.getLevelUnreadCount(types, levels, new IIntegerCallback.Stub() { // from class: io.rong.imlib.LibHandlerStub.282
            @Override // io.rong.imlib.IIntegerCallback
            public void onComplete(int result) throws RemoteException {
                IIntegerCallback iIntegerCallback = callback;
                if (iIntegerCallback != null) {
                    iIntegerCallback.onComplete(result);
                }
                StatsDataManager.getInstance().recordMethodCall(true, currentMethodName, (int) (SystemClock.elapsedRealtime() - jElapsedRealtime));
            }

            @Override // io.rong.imlib.IIntegerCallback
            public void onFailure(int coreErrorCode) throws RemoteException {
                IIntegerCallback iIntegerCallback = callback;
                if (iIntegerCallback != null) {
                    iIntegerCallback.onFailure(coreErrorCode);
                }
                StatsDataManager.getInstance().recordMethodCall(false, currentMethodName, (int) (SystemClock.elapsedRealtime() - jElapsedRealtime));
            }
        });
    }

    @Override // io.rong.imlib.IHandler
    public void getUnreadMentionedCount(int[] types, int[] levels, final IIntegerCallback callback) throws RemoteException {
        final long jElapsedRealtime = SystemClock.elapsedRealtime();
        final String currentMethodName = StatsDataManager.getInstance().getCurrentMethodName(getClass(), new Object() { // from class: io.rong.imlib.LibHandlerStub.283
        }.getClass().getEnclosingMethod());
        this.mClient.getUnreadMentionedCount(types, levels, new IIntegerCallback.Stub() { // from class: io.rong.imlib.LibHandlerStub.284
            @Override // io.rong.imlib.IIntegerCallback
            public void onComplete(int result) throws RemoteException {
                IIntegerCallback iIntegerCallback = callback;
                if (iIntegerCallback != null) {
                    iIntegerCallback.onComplete(result);
                }
                StatsDataManager.getInstance().recordMethodCall(true, currentMethodName, (int) (SystemClock.elapsedRealtime() - jElapsedRealtime));
            }

            @Override // io.rong.imlib.IIntegerCallback
            public void onFailure(int coreErrorCode) throws RemoteException {
                IIntegerCallback iIntegerCallback = callback;
                if (iIntegerCallback != null) {
                    iIntegerCallback.onFailure(coreErrorCode);
                }
                StatsDataManager.getInstance().recordMethodCall(false, currentMethodName, (int) (SystemClock.elapsedRealtime() - jElapsedRealtime));
            }
        });
    }

    @Override // io.rong.imlib.IHandler
    public void getUltraGroupUnreadCountByLevels(String targetId, int[] levels, final IIntegerCallback callback) throws RemoteException {
        final long jElapsedRealtime = SystemClock.elapsedRealtime();
        final String currentMethodName = StatsDataManager.getInstance().getCurrentMethodName(getClass(), new Object() { // from class: io.rong.imlib.LibHandlerStub.285
        }.getClass().getEnclosingMethod());
        this.mClient.getUltraGroupUnreadCountByLevels(targetId, levels, new IIntegerCallback.Stub() { // from class: io.rong.imlib.LibHandlerStub.286
            @Override // io.rong.imlib.IIntegerCallback
            public void onComplete(int result) throws RemoteException {
                IIntegerCallback iIntegerCallback = callback;
                if (iIntegerCallback != null) {
                    iIntegerCallback.onComplete(result);
                }
                StatsDataManager.getInstance().recordMethodCall(true, currentMethodName, (int) (SystemClock.elapsedRealtime() - jElapsedRealtime));
            }

            @Override // io.rong.imlib.IIntegerCallback
            public void onFailure(int coreErrorCode) throws RemoteException {
                IIntegerCallback iIntegerCallback = callback;
                if (iIntegerCallback != null) {
                    iIntegerCallback.onFailure(coreErrorCode);
                }
                StatsDataManager.getInstance().recordMethodCall(false, currentMethodName, (int) (SystemClock.elapsedRealtime() - jElapsedRealtime));
            }
        });
    }

    @Override // io.rong.imlib.IHandler
    public void getUltraGroupUnreadMentionedCount(String targetId, int[] levels, final IIntegerCallback callback) throws RemoteException {
        final long jElapsedRealtime = SystemClock.elapsedRealtime();
        final String currentMethodName = StatsDataManager.getInstance().getCurrentMethodName(getClass(), new Object() { // from class: io.rong.imlib.LibHandlerStub.287
        }.getClass().getEnclosingMethod());
        this.mClient.getUltraGroupUnreadMentionedCount(targetId, levels, new IIntegerCallback.Stub() { // from class: io.rong.imlib.LibHandlerStub.288
            @Override // io.rong.imlib.IIntegerCallback
            public void onComplete(int result) throws RemoteException {
                IIntegerCallback iIntegerCallback = callback;
                if (iIntegerCallback != null) {
                    iIntegerCallback.onComplete(result);
                }
                StatsDataManager.getInstance().recordMethodCall(true, currentMethodName, (int) (SystemClock.elapsedRealtime() - jElapsedRealtime));
            }

            @Override // io.rong.imlib.IIntegerCallback
            public void onFailure(int coreErrorCode) throws RemoteException {
                IIntegerCallback iIntegerCallback = callback;
                if (iIntegerCallback != null) {
                    iIntegerCallback.onFailure(coreErrorCode);
                }
                StatsDataManager.getInstance().recordMethodCall(false, currentMethodName, (int) (SystemClock.elapsedRealtime() - jElapsedRealtime));
            }
        });
    }

    @Override // io.rong.imlib.IHandler
    public void getUnreadMentionedMessages(int conversationType, String targetId, String channelId, int count, boolean desc, int countPerBatch, final IProgressResultCallback callback) throws RemoteException {
        final long jElapsedRealtime = SystemClock.elapsedRealtime();
        final String currentMethodName = StatsDataManager.getInstance().getCurrentMethodName(getClass(), new Object() { // from class: io.rong.imlib.LibHandlerStub.289
        }.getClass().getEnclosingMethod());
        this.mClient.getUnreadMentionedMessages(Conversation.ConversationType.setValue(conversationType), targetId, channelId, count, desc, new IProgressResultCallback.Stub() { // from class: io.rong.imlib.LibHandlerStub.290
            @Override // io.rong.imlib.IProgressResultCallback
            public void onNext(List model) throws RemoteException {
                IProgressResultCallback iProgressResultCallback = callback;
                if (iProgressResultCallback != null) {
                    iProgressResultCallback.onNext(model);
                }
            }

            @Override // io.rong.imlib.IProgressResultCallback
            public void onComplete() throws RemoteException {
                IProgressResultCallback iProgressResultCallback = callback;
                if (iProgressResultCallback != null) {
                    iProgressResultCallback.onComplete();
                }
                StatsDataManager.getInstance().recordMethodCall(true, currentMethodName, (int) (SystemClock.elapsedRealtime() - jElapsedRealtime));
            }

            @Override // io.rong.imlib.IProgressResultCallback
            public void onFailure(int coreErrorCode) throws RemoteException {
                IProgressResultCallback iProgressResultCallback = callback;
                if (iProgressResultCallback != null) {
                    iProgressResultCallback.onComplete();
                }
                StatsDataManager.getInstance().recordMethodCall(false, currentMethodName, (int) (SystemClock.elapsedRealtime() - jElapsedRealtime));
            }
        });
    }

    private void processMessageList(List<Message> messageList, int processLimit, IGetMessageWithProcessCallback callback) throws RemoteException {
        int i;
        if (messageList != null) {
            ArrayList arrayList = new ArrayList();
            Iterator<Message> it = messageList.iterator();
            loop0: while (true) {
                i = 0;
                while (it.hasNext()) {
                    arrayList.add(it.next());
                    i++;
                    if (i >= processLimit) {
                        break;
                    }
                }
                callback.onProcess(arrayList);
                arrayList.clear();
            }
            if (i > 0) {
                callback.onProcess(arrayList);
                arrayList.clear();
            }
        }
        callback.onComplete();
    }

    @Override // io.rong.imlib.IHandler
    public void getUltraGroupUnreadMentionedDigests(String targetId, String channelId, long sendTime, int count, final IGetUltraGroupUnreadMentionedDigestsCallback callback) throws RemoteException {
        if (callback == null) {
            return;
        }
        final long jElapsedRealtime = SystemClock.elapsedRealtime();
        final String currentMethodName = StatsDataManager.getInstance().getCurrentMethodName(getClass(), new Object() { // from class: io.rong.imlib.LibHandlerStub.291
        }.getClass().getEnclosingMethod());
        this.mClient.getUltraGroupUnreadMentionedDigests(targetId, channelId, sendTime, count, new NativeObject.MentionedDigestCallback() { // from class: io.rong.imlib.LibHandlerStub.292
            @Override // io.rong.imlib.NativeObject.MentionedDigestCallback
            public void onSuccess(NativeObject.MessageDigestInfo[] messageDigest) {
                try {
                    ArrayList arrayList = new ArrayList();
                    if (messageDigest != null && messageDigest.length > 0) {
                        for (NativeObject.MessageDigestInfo messageDigestInfo : messageDigest) {
                            MessageDigestInfo messageDigestInfo2 = new MessageDigestInfo(Conversation.ConversationType.setValue(messageDigestInfo.getConversationType()), messageDigestInfo.getTargetId(), messageDigestInfo.getChannelId(), messageDigestInfo.getMessageUid(), messageDigestInfo.getSentTime(), messageDigestInfo.isMentionAll());
                            messageDigestInfo2.setObjectName(messageDigestInfo.getObjectName());
                            arrayList.add(messageDigestInfo2);
                        }
                    }
                    callback.onSuccess(arrayList);
                } catch (Exception e) {
                    LibHandlerStub.handleRemoteException(e);
                }
                StatsDataManager.getInstance().recordMethodCall(true, currentMethodName, (int) (SystemClock.elapsedRealtime() - jElapsedRealtime));
            }

            @Override // io.rong.imlib.NativeObject.MentionedDigestCallback
            public void onError(int code) {
                try {
                    callback.onError(code);
                } catch (Exception e) {
                    LibHandlerStub.handleRemoteException(e);
                }
                StatsDataManager.getInstance().recordMethodCall(false, currentMethodName, (int) (SystemClock.elapsedRealtime() - jElapsedRealtime));
            }
        });
    }

    @Override // io.rong.imlib.IHandler
    public void getBatchLocalMessage(int type, String targetId, String channelId, List<String> messageUIDs, final IProgressResultCallback callback) throws RemoteException {
        final long jElapsedRealtime = SystemClock.elapsedRealtime();
        final String currentMethodName = StatsDataManager.getInstance().getCurrentMethodName(getClass(), new Object() { // from class: io.rong.imlib.LibHandlerStub.293
        }.getClass().getEnclosingMethod());
        this.mClient.getBatchLocalMessage(Conversation.ConversationType.setValue(type), targetId, channelId == null ? "" : channelId, messageUIDs, new IProgressResultCallback.Stub() { // from class: io.rong.imlib.LibHandlerStub.294
            @Override // io.rong.imlib.IProgressResultCallback
            public void onNext(List model) throws RemoteException {
                IProgressResultCallback iProgressResultCallback = callback;
                if (iProgressResultCallback != null) {
                    iProgressResultCallback.onNext(model);
                }
            }

            @Override // io.rong.imlib.IProgressResultCallback
            public void onComplete() throws RemoteException {
                IProgressResultCallback iProgressResultCallback = callback;
                if (iProgressResultCallback != null) {
                    iProgressResultCallback.onComplete();
                }
                StatsDataManager.getInstance().recordMethodCall(true, currentMethodName, (int) (SystemClock.elapsedRealtime() - jElapsedRealtime));
            }

            @Override // io.rong.imlib.IProgressResultCallback
            public void onFailure(int coreErrorCode) throws RemoteException {
                IProgressResultCallback iProgressResultCallback = callback;
                if (iProgressResultCallback != null) {
                    iProgressResultCallback.onComplete();
                }
                StatsDataManager.getInstance().recordMethodCall(false, currentMethodName, (int) (SystemClock.elapsedRealtime() - jElapsedRealtime));
            }
        });
    }

    @Override // io.rong.imlib.IHandler
    public void sendGroupCallSignalInfo(String targetId, String key, String signalInfo, IGroupCallSignalCallBack callback) throws RemoteException {
        this.mClient.sendGroupCallSignalInfo(targetId, key, signalInfo, callback);
    }

    @Override // io.rong.imlib.IHandler
    public void setGroupCallSignalListener(IGroupCallSignalListener listener) throws RemoteException {
        this.mClient.setGroupCallSignalListener(listener);
    }

    @Override // io.rong.imlib.IHandler
    public void setIMProxy(RCIMProxy proxy) throws RemoteException {
        IMProxyManager.getInstance().setRCIMProxy(proxy);
    }

    @Override // io.rong.imlib.IHandler
    public void setCheckDuplicateMessage(boolean enableCheck) throws RemoteException {
        this.mClient.setCheckDuplicateMessage(enableCheck);
    }

    @Override // io.rong.imlib.IHandler
    public void setUltraGroupEventListener(final ReceiveUltraGroupEventListener listener) throws RemoteException {
        if (listener == null) {
            RLog.e(TAG, "setUltraGroupEventListener, listener null");
        } else {
            this.mClient.setUltraGroupEventListener(new NativeObject.ReceiveUltraGroupEventListener() { // from class: io.rong.imlib.LibHandlerStub.295
                @Override // io.rong.imlib.NativeObject.ReceiveUltraGroupEventListener
                public void onUltraGroupReadTimeReceived(String targetId, String channelId, long time) {
                    try {
                        listener.onUltraGroupReadTimeReceived(targetId, channelId, time);
                    } catch (Exception e) {
                        RLog.e(LibHandlerStub.TAG, "onUltraGroupReadTimeReceived, e:" + e);
                    }
                }

                @Override // io.rong.imlib.NativeObject.ReceiveUltraGroupEventListener
                public void onUltraGroupUpdateExtraReceived(NativeObject.Message[] messages) {
                    ArrayList arrayList = new ArrayList();
                    if (messages != null) {
                        for (NativeObject.Message message : messages) {
                            arrayList.add(NativeClient.convertMessage(message));
                        }
                    }
                    try {
                        listener.onUltraGroupMessageExpansionUpdated(arrayList);
                    } catch (Exception e) {
                        RLog.e(LibHandlerStub.TAG, "onUltraGroupUpdateExtraReceived, e:" + e);
                    }
                }

                @Override // io.rong.imlib.NativeObject.ReceiveUltraGroupEventListener
                public void onUltraGroupModifyMsgReceived(NativeObject.Message[] messages) {
                    ArrayList arrayList = new ArrayList();
                    if (messages != null) {
                        for (NativeObject.Message message : messages) {
                            arrayList.add(NativeClient.convertMessage(message));
                        }
                    }
                    try {
                        listener.onUltraGroupMessageModified(arrayList);
                    } catch (Exception e) {
                        RLog.e(LibHandlerStub.TAG, "onUltraGroupModifyMsgReceived, e:" + e);
                    }
                }

                @Override // io.rong.imlib.NativeObject.ReceiveUltraGroupEventListener
                public void onUltraGroupRecallMsgReceived(RecallMsgInfo[] recallMsgInfos) throws JSONException {
                    Message.MessageDirection messageDirection;
                    Message.MessageDirection messageDirection2;
                    ArrayList arrayList = new ArrayList();
                    for (RecallMsgInfo recallMsgInfo : recallMsgInfos) {
                        String msgUid = recallMsgInfo.getMsgUid();
                        Message messageByUid = LibHandlerStub.this.getMessageByUid(msgUid);
                        if (recallMsgInfo.isDel()) {
                            if (messageByUid == null) {
                                messageByUid = Message.obtain(recallMsgInfo.getTargetId(), Conversation.ConversationType.ULTRA_GROUP, recallMsgInfo.getChannelId(), null);
                                messageByUid.setUId(msgUid);
                                messageByUid.setSentTime(recallMsgInfo.getSentTime());
                                Message.ReceivedStatus receivedStatus = new Message.ReceivedStatus(0);
                                receivedStatus.setRead();
                                messageByUid.setReceivedStatus(receivedStatus);
                                messageByUid.setSentStatus(Message.SentStatus.SENT);
                                messageByUid.setSenderUserId(recallMsgInfo.getOperatorId());
                                if (recallMsgInfo.getOperatorId().equals(LibHandlerStub.this.mClient.getCurrentUserId())) {
                                    messageDirection2 = Message.MessageDirection.SEND;
                                } else {
                                    messageDirection2 = Message.MessageDirection.RECEIVE;
                                }
                                messageByUid.setMessageDirection(messageDirection2);
                            } else {
                                LibHandlerStub.this.deleteMessage(new int[]{messageByUid.getMessageId()});
                            }
                        } else if (messageByUid == null) {
                            messageByUid = Message.obtain(recallMsgInfo.getTargetId(), Conversation.ConversationType.ULTRA_GROUP, recallMsgInfo.getChannelId(), new RecallNotificationMessage(recallMsgInfo.getOperatorId(), recallMsgInfo.getSentTime(), "", recallMsgInfo.isAdmin(), recallMsgInfo.isDel()));
                            messageByUid.setUId(msgUid);
                            messageByUid.setSentTime(recallMsgInfo.getSentTime());
                            Message.ReceivedStatus receivedStatus2 = new Message.ReceivedStatus(0);
                            receivedStatus2.setRead();
                            messageByUid.setReceivedStatus(receivedStatus2);
                            messageByUid.setSentStatus(Message.SentStatus.SENT);
                            messageByUid.setSenderUserId(recallMsgInfo.getOperatorId());
                            if (recallMsgInfo.getOperatorId().equals(LibHandlerStub.this.mClient.getCurrentUserId())) {
                                messageDirection = Message.MessageDirection.SEND;
                            } else {
                                messageDirection = Message.MessageDirection.RECEIVE;
                            }
                            messageByUid.setMessageDirection(messageDirection);
                            LibHandlerStub.this.insertSettingMessageWithUid(messageByUid, msgUid);
                        } else {
                            RecallNotificationMessage recallNotificationMessage = new RecallNotificationMessage(recallMsgInfo.getOperatorId(), messageByUid.getSentTime(), messageByUid.getObjectName(), recallMsgInfo.isAdmin(), recallMsgInfo.isDel());
                            if (messageByUid.getContent().getUserInfo() != null) {
                                recallNotificationMessage.setUserInfo(messageByUid.getContent().getUserInfo());
                            }
                            if (messageByUid.getContent() instanceof RecallNotificationMessage) {
                                RecallNotificationMessage recallNotificationMessage2 = (RecallNotificationMessage) messageByUid.getContent();
                                if (recallNotificationMessage2.getRecallActionTime() > 0) {
                                    recallNotificationMessage.setRecallActionTime(recallNotificationMessage2.getRecallActionTime());
                                }
                                if (!TextUtils.isEmpty(recallNotificationMessage2.getRecallContent())) {
                                    recallNotificationMessage.setRecallContent(recallNotificationMessage2.getRecallContent());
                                }
                                if (recallNotificationMessage2.getOriginalMessageContent() != null) {
                                    recallNotificationMessage.setOriginalMessageContent(recallNotificationMessage2.getOriginalMessageContent());
                                }
                                if (!TextUtils.isEmpty(recallNotificationMessage2.getOriginalObjectName())) {
                                    recallNotificationMessage.setOriginalObjectName(recallNotificationMessage2.getOriginalObjectName());
                                }
                            } else {
                                recallNotificationMessage.setOriginalMessageContent(messageByUid.getContent());
                            }
                            messageByUid.getReceivedStatus().setRead();
                            LibHandlerStub.this.setMessageReceivedStatus(messageByUid.getMessageId(), messageByUid.getReceivedStatus().getFlag());
                            try {
                                LibHandlerStub.this.setMessageContent(messageByUid.getMessageId(), recallNotificationMessage.encode(), ((MessageTag) RecallNotificationMessage.class.getAnnotation(MessageTag.class)).value(), "");
                                messageByUid.setContent(recallNotificationMessage);
                            } catch (Exception e) {
                                RLog.e(LibHandlerStub.TAG, "onUltraGroupRecallMsgReceived", e);
                                return;
                            }
                        }
                        arrayList.add(messageByUid);
                    }
                    try {
                        listener.onUltraGroupMessageRecalled(arrayList);
                    } catch (RemoteException e2) {
                        RLog.e(LibHandlerStub.TAG, e2.toString());
                    }
                }

                @Override // io.rong.imlib.NativeObject.ReceiveUltraGroupEventListener
                public void onUltraGroupTypingStatusChanged(UltraGroupTypingStatusInfo[] infoList) {
                    if (infoList == null || infoList.length == 0) {
                        RLog.e(LibHandlerStub.TAG, "onUltraGroupTypingStatusChanged, infoList empty");
                        return;
                    }
                    ArrayList arrayList = new ArrayList();
                    for (UltraGroupTypingStatusInfo ultraGroupTypingStatusInfo : infoList) {
                        arrayList.add(ultraGroupTypingStatusInfo);
                    }
                    try {
                        listener.onUltraGroupTypingStatusChanged(arrayList);
                    } catch (Exception e) {
                        RLog.e(LibHandlerStub.TAG, "onUltraGroupTypingStatusChanged, e:" + e);
                    }
                }

                @Override // io.rong.imlib.NativeObject.ReceiveUltraGroupEventListener
                public void onUltraGroupChannelChanged(ChangedChannelInfo[] changedChannelInfos) {
                    if (changedChannelInfos == null) {
                        RLog.e(LibHandlerStub.TAG, "onUltraGroupChannelChanged, changedChannelInfos empty");
                        return;
                    }
                    ArrayList arrayList = new ArrayList();
                    ArrayList arrayList2 = new ArrayList();
                    ArrayList arrayList3 = new ArrayList();
                    for (ChangedChannelInfo changedChannelInfo : changedChannelInfos) {
                        int changedType = changedChannelInfo.getChangedType();
                        UltraGroupChannelChangeInfo ultraGroupChannelChangeInfo = new UltraGroupChannelChangeInfo();
                        switch (changedType) {
                            case 1:
                                UltraGroupChannelDisbandedInfo ultraGroupChannelDisbandedInfo = new UltraGroupChannelDisbandedInfo();
                                UltraGroupChannelChangeInfo ultraGroupChannelChangeInfo2 = new UltraGroupChannelChangeInfo();
                                ultraGroupChannelChangeInfo2.setChannelId(changedChannelInfo.getChannelId());
                                ultraGroupChannelChangeInfo2.setTargetId(changedChannelInfo.getTargetId());
                                ultraGroupChannelChangeInfo2.setTime(ultraGroupChannelChangeInfo2.getTime());
                                ultraGroupChannelDisbandedInfo.setChangeInfo(ultraGroupChannelChangeInfo2);
                                ultraGroupChannelDisbandedInfo.setChannelType(IRongCoreEnum.UltraGroupChannelType.valueOf(changedChannelInfo.getChannelType()));
                                arrayList3.add(ultraGroupChannelDisbandedInfo);
                                break;
                            case 2:
                            case 3:
                            case 6:
                                UltraGroupChannelChangeTypeInfo ultraGroupChannelChangeTypeInfo = new UltraGroupChannelChangeTypeInfo();
                                ultraGroupChannelChangeTypeInfo.setChangeType(IRongCoreEnum.UltraGroupChannelChangeType.valueOf(changedType));
                                ultraGroupChannelChangeInfo.setChannelId(changedChannelInfo.getChannelId());
                                ultraGroupChannelChangeInfo.setTargetId(changedChannelInfo.getTargetId());
                                ultraGroupChannelChangeInfo.setTime(ultraGroupChannelChangeInfo.getTime());
                                ultraGroupChannelChangeTypeInfo.setChangeInfo(ultraGroupChannelChangeInfo);
                                arrayList.add(ultraGroupChannelChangeTypeInfo);
                                break;
                            case 4:
                                RLog.d(LibHandlerStub.TAG, "onUltraGroupChannelChanged user joined");
                                break;
                            case 5:
                                UltraGroupChannelUserKickedInfo ultraGroupChannelUserKickedInfo = new UltraGroupChannelUserKickedInfo();
                                ultraGroupChannelChangeInfo.setChannelId(changedChannelInfo.getChannelId());
                                ultraGroupChannelChangeInfo.setTargetId(changedChannelInfo.getTargetId());
                                ultraGroupChannelChangeInfo.setTime(ultraGroupChannelChangeInfo.getTime());
                                ultraGroupChannelUserKickedInfo.setChangeInfo(ultraGroupChannelChangeInfo);
                                ultraGroupChannelUserKickedInfo.setUserId(changedChannelInfo.getUserId());
                                arrayList2.add(ultraGroupChannelUserKickedInfo);
                                break;
                            default:
                                RLog.e(LibHandlerStub.TAG, "onUltraGroupChannelChanged unknown type");
                                break;
                        }
                    }
                    try {
                        if (!arrayList3.isEmpty()) {
                            listener.ultraGroupChannelDidDisbanded(arrayList3);
                        }
                        if (!arrayList2.isEmpty()) {
                            listener.ultraGroupChannelUserDidKicked(arrayList2);
                        }
                        if (arrayList.isEmpty()) {
                            return;
                        }
                        listener.ultraGroupChannelTypeDidChanged(arrayList);
                    } catch (RemoteException e) {
                        RLog.e(LibHandlerStub.TAG, "onUltraGroupChannelChanged, e:" + e);
                        RLog.e(LibHandlerStub.TAG, e.toString());
                    }
                }

                @Override // io.rong.imlib.NativeObject.ReceiveUltraGroupEventListener
                public void onUltraGroupSessionReceived(long time) {
                    try {
                        listener.ultraGroupConversationListDidSync(time);
                    } catch (Exception e) {
                        RLog.e(LibHandlerStub.TAG, "onUltraGroupSessionReceived, e:" + e);
                    }
                }

                @Override // io.rong.imlib.NativeObject.ReceiveUltraGroupEventListener
                public void onUltraGroupUserGroupEvent(ChangedUserGroupInfo[] changedUserGroupInfos) {
                    if (changedUserGroupInfos == null) {
                        RLog.e(LibHandlerStub.TAG, "onUltraGroupUserGroupEvent, empty");
                        return;
                    }
                    for (ChangedUserGroupInfo changedUserGroupInfo : changedUserGroupInfos) {
                        RLog.e(LibHandlerStub.TAG, "onUltraGroupUserGroupEvent: " + changedUserGroupInfo);
                        try {
                            listener.onUltraGroupUserGroupEvent(changedUserGroupInfo.getEventType(), changedUserGroupInfo.getChannelType(), changedUserGroupInfo.getTargetId(), changedUserGroupInfo.getChannelId(), changedUserGroupInfo.getUserGroupId());
                        } catch (Exception e) {
                            RLog.e(LibHandlerStub.TAG, "onUltraGroupUserGroupEvent, e:" + e);
                        }
                    }
                }
            });
        }
    }

    @Override // io.rong.imlib.IHandler
    public void getUltraGroupConversationUnreadInfoList(String[] targetIds, int countPerBatch, final IProgressResultCallback callback) throws RemoteException {
        if (callback == null) {
            RLog.e(TAG, "getUltraGroupConversationUnreadInfoList, callback null");
            return;
        }
        final long jElapsedRealtime = SystemClock.elapsedRealtime();
        final String currentMethodName = StatsDataManager.getInstance().getCurrentMethodName(getClass(), new Object() { // from class: io.rong.imlib.LibHandlerStub.296
        }.getClass().getEnclosingMethod());
        this.mClient.getInfoForConversations(targetIds, new IProgressResultCallback.Stub() { // from class: io.rong.imlib.LibHandlerStub.297
            @Override // io.rong.imlib.IProgressResultCallback
            public void onNext(List model) throws RemoteException {
                IProgressResultCallback iProgressResultCallback = callback;
                if (iProgressResultCallback != null) {
                    iProgressResultCallback.onNext(model);
                }
            }

            @Override // io.rong.imlib.IProgressResultCallback
            public void onComplete() throws RemoteException {
                IProgressResultCallback iProgressResultCallback = callback;
                if (iProgressResultCallback != null) {
                    iProgressResultCallback.onComplete();
                }
                StatsDataManager.getInstance().recordMethodCall(true, currentMethodName, (int) (SystemClock.elapsedRealtime() - jElapsedRealtime));
            }

            @Override // io.rong.imlib.IProgressResultCallback
            public void onFailure(int coreErrorCode) throws RemoteException {
                IProgressResultCallback iProgressResultCallback = callback;
                if (iProgressResultCallback != null) {
                    iProgressResultCallback.onFailure(coreErrorCode);
                }
                StatsDataManager.getInstance().recordMethodCall(false, currentMethodName, (int) (SystemClock.elapsedRealtime() - jElapsedRealtime));
            }
        });
    }

    @Override // io.rong.imlib.IHandler
    public void getUltraGroupMessageCountByTimeRange(String targetId, String[] channelIdList, long startTime, long endTime, final IIntegerCallback callback) throws RemoteException {
        final long jElapsedRealtime = SystemClock.elapsedRealtime();
        final String currentMethodName = StatsDataManager.getInstance().getCurrentMethodName(getClass(), new Object() { // from class: io.rong.imlib.LibHandlerStub.298
        }.getClass().getEnclosingMethod());
        this.mClient.getUltraGroupMessageCountByTimeRange(targetId, channelIdList, startTime, endTime, new IIntegerCallback.Stub() { // from class: io.rong.imlib.LibHandlerStub.299
            @Override // io.rong.imlib.IIntegerCallback
            public void onComplete(int result) throws RemoteException {
                IIntegerCallback iIntegerCallback = callback;
                if (iIntegerCallback != null) {
                    iIntegerCallback.onComplete(result);
                }
                StatsDataManager.getInstance().recordMethodCall(true, currentMethodName, (int) (SystemClock.elapsedRealtime() - jElapsedRealtime));
            }

            @Override // io.rong.imlib.IIntegerCallback
            public void onFailure(int coreErrorCode) throws RemoteException {
                IIntegerCallback iIntegerCallback = callback;
                if (iIntegerCallback != null) {
                    iIntegerCallback.onFailure(coreErrorCode);
                }
                StatsDataManager.getInstance().recordMethodCall(false, currentMethodName, (int) (SystemClock.elapsedRealtime() - jElapsedRealtime));
            }
        });
    }

    @Override // io.rong.imlib.IHandler
    public void getConversationMessageCountByTimeRange(String targetId, int type, long startTime, long endTime, final IIntegerCallback callback) throws RemoteException {
        final long jElapsedRealtime = SystemClock.elapsedRealtime();
        final String currentMethodName = StatsDataManager.getInstance().getCurrentMethodName(getClass(), new Object() { // from class: io.rong.imlib.LibHandlerStub.300
        }.getClass().getEnclosingMethod());
        this.mClient.getConversationMessageCountByTimeRange(targetId, type, startTime, endTime, new IIntegerCallback.Stub() { // from class: io.rong.imlib.LibHandlerStub.301
            @Override // io.rong.imlib.IIntegerCallback
            public void onComplete(int result) throws RemoteException {
                IIntegerCallback iIntegerCallback = callback;
                if (iIntegerCallback != null) {
                    iIntegerCallback.onComplete(result);
                }
                StatsDataManager.getInstance().recordMethodCall(true, currentMethodName, (int) (SystemClock.elapsedRealtime() - jElapsedRealtime));
            }

            @Override // io.rong.imlib.IIntegerCallback
            public void onFailure(int coreErrorCode) throws RemoteException {
                IIntegerCallback iIntegerCallback = callback;
                if (iIntegerCallback != null) {
                    iIntegerCallback.onFailure(coreErrorCode);
                }
                StatsDataManager.getInstance().recordMethodCall(false, currentMethodName, (int) (SystemClock.elapsedRealtime() - jElapsedRealtime));
            }
        });
    }

    @Override // io.rong.imlib.IHandler
    public void sendReadReceiptMessageV4(int conversationType, String targetId, String channelId, String startMsgUid, String endMsgUid, final ISendReadReceiptMessageCallback callback) throws RemoteException {
        final long jElapsedRealtime = SystemClock.elapsedRealtime();
        final String currentMethodName = StatsDataManager.getInstance().getCurrentMethodName(getClass(), new Object() { // from class: io.rong.imlib.LibHandlerStub.302
        }.getClass().getEnclosingMethod());
        this.mClient.sendReadReceiptMessage(conversationType, targetId, channelId, startMsgUid, endMsgUid, new ISendReadReceiptMessageCallback.Stub() { // from class: io.rong.imlib.LibHandlerStub.303
            @Override // io.rong.imlib.ISendReadReceiptMessageCallback
            public void onSuccess(String msgUId, long sendTime) throws RemoteException {
                ISendReadReceiptMessageCallback iSendReadReceiptMessageCallback = callback;
                if (iSendReadReceiptMessageCallback != null) {
                    iSendReadReceiptMessageCallback.onSuccess(msgUId, sendTime);
                }
                StatsDataManager.getInstance().recordMethodCall(true, currentMethodName, (int) (SystemClock.elapsedRealtime() - jElapsedRealtime));
            }

            @Override // io.rong.imlib.ISendReadReceiptMessageCallback
            public void onError(int coreErrorCode) throws RemoteException {
                ISendReadReceiptMessageCallback iSendReadReceiptMessageCallback = callback;
                if (iSendReadReceiptMessageCallback != null) {
                    iSendReadReceiptMessageCallback.onError(coreErrorCode);
                }
                StatsDataManager.getInstance().recordMethodCall(false, currentMethodName, (int) (SystemClock.elapsedRealtime() - jElapsedRealtime));
            }
        });
    }

    @Override // io.rong.imlib.IHandler
    public void getMessageReadReceipt(String targetId, String channelId, String msgUId, final IGetMessageReaderV4Callback callback) throws RemoteException {
        final long jElapsedRealtime = SystemClock.elapsedRealtime();
        final String currentMethodName = StatsDataManager.getInstance().getCurrentMethodName(getClass(), new Object() { // from class: io.rong.imlib.LibHandlerStub.304
        }.getClass().getEnclosingMethod());
        this.mClient.getMessageReadReceipt(targetId, channelId, msgUId, new IGetMessageReaderV4Callback.Stub() { // from class: io.rong.imlib.LibHandlerStub.305
            @Override // io.rong.imlib.IGetMessageReaderV4Callback
            public void onNext(List model) throws RemoteException {
                IGetMessageReaderV4Callback iGetMessageReaderV4Callback = callback;
                if (iGetMessageReaderV4Callback != null) {
                    iGetMessageReaderV4Callback.onNext(model);
                }
            }

            @Override // io.rong.imlib.IGetMessageReaderV4Callback
            public void onComplete(int totalCount, int readCount) throws RemoteException {
                IGetMessageReaderV4Callback iGetMessageReaderV4Callback = callback;
                if (iGetMessageReaderV4Callback != null) {
                    iGetMessageReaderV4Callback.onComplete(totalCount, readCount);
                }
                StatsDataManager.getInstance().recordMethodCall(true, currentMethodName, (int) (SystemClock.elapsedRealtime() - jElapsedRealtime));
            }

            @Override // io.rong.imlib.IGetMessageReaderV4Callback
            public void onFailure(int coreErrorCode) throws RemoteException {
                IGetMessageReaderV4Callback iGetMessageReaderV4Callback = callback;
                if (iGetMessageReaderV4Callback != null) {
                    iGetMessageReaderV4Callback.onFailure(coreErrorCode);
                }
                StatsDataManager.getInstance().recordMethodCall(false, currentMethodName, (int) (SystemClock.elapsedRealtime() - jElapsedRealtime));
            }
        });
    }

    @Override // io.rong.imlib.IHandler
    public void updateConversationReadTime(int conversationType, String targetId, String channelId, long readTime, final IOperationCallback callback) throws RemoteException {
        final long jElapsedRealtime = SystemClock.elapsedRealtime();
        final String currentMethodName = StatsDataManager.getInstance().getCurrentMethodName(getClass(), new Object() { // from class: io.rong.imlib.LibHandlerStub.306
        }.getClass().getEnclosingMethod());
        this.mClient.updateConversationReadTime(conversationType, targetId, channelId, readTime, new NativeClient.OperationCallback() { // from class: io.rong.imlib.LibHandlerStub.307
            @Override // io.rong.imlib.NativeClient.OperationCallback
            public void onSuccess() {
                IOperationCallback iOperationCallback = callback;
                if (iOperationCallback != null) {
                    try {
                        iOperationCallback.onComplete();
                    } catch (Exception e) {
                        LibHandlerStub.handleRemoteException(e);
                    }
                }
                StatsDataManager.getInstance().recordMethodCall(true, currentMethodName, (int) (SystemClock.elapsedRealtime() - jElapsedRealtime));
            }

            @Override // io.rong.imlib.NativeClient.OperationCallback
            public void onError(int coreErrorCode) {
                IOperationCallback iOperationCallback = callback;
                if (iOperationCallback != null) {
                    try {
                        iOperationCallback.onFailure(coreErrorCode);
                    } catch (Exception e) {
                        LibHandlerStub.handleRemoteException(e);
                    }
                }
                StatsDataManager.getInstance().recordMethodCall(false, currentMethodName, (int) (SystemClock.elapsedRealtime() - jElapsedRealtime));
            }
        });
    }

    @Override // io.rong.imlib.IHandler
    public void getContinuousMessages(Conversation conversation, RemoteHistoryMsgOption remoteHistoryMsgOption, final IResultCallbackEx callback) throws RemoteException {
        final long jElapsedRealtime = SystemClock.elapsedRealtime();
        final String currentMethodName = StatsDataManager.getInstance().getCurrentMethodName(getClass(), new Object() { // from class: io.rong.imlib.LibHandlerStub.308
        }.getClass().getEnclosingMethod());
        this.mClient.getContinuousMessages(conversation.getConversationType(), conversation.getTargetId(), conversation.getChannelId(), remoteHistoryMsgOption, new NativeClient.IRemoteMessageResultCallback<List<Message>, Long, Boolean>() { // from class: io.rong.imlib.LibHandlerStub.309
            @Override // io.rong.imlib.NativeClient.IRemoteMessageResultCallback
            public void onSuccess(List<Message> messages, Long timestamp, Boolean hasMsg) {
                boolean z;
                if (callback != null) {
                    z = false;
                    if (messages != null) {
                        try {
                            if (messages.isEmpty()) {
                                callback.onNext(null, timestamp.longValue(), hasMsg.booleanValue());
                                callback.onComplete();
                                z = true;
                            } else {
                                int i = 0;
                                while (true) {
                                    int i2 = i * 10;
                                    if (i2 >= messages.size()) {
                                        break;
                                    }
                                    i++;
                                    callback.onNext(new RemoteModelWrap(RongListWrap.obtain(messages.subList(i2, Math.min(messages.size(), i * 10)), Message.class)), timestamp.longValue(), hasMsg.booleanValue());
                                }
                                callback.onComplete();
                                z = true;
                            }
                        } catch (Exception e) {
                            LibHandlerStub.handleRemoteException(e);
                        }
                    } else {
                        callback.onNext(null, timestamp.longValue(), hasMsg.booleanValue());
                        callback.onComplete();
                        z = true;
                    }
                } else {
                    z = true;
                }
                StatsDataManager.getInstance().recordMethodCall(z, currentMethodName, (int) (SystemClock.elapsedRealtime() - jElapsedRealtime));
            }

            @Override // io.rong.imlib.NativeClient.IRemoteMessageResultCallback
            public void onError(int code) {
                IResultCallbackEx iResultCallbackEx = callback;
                if (iResultCallbackEx != null) {
                    try {
                        iResultCallbackEx.onFailure(code);
                    } catch (Exception e) {
                        LibHandlerStub.handleRemoteException(e);
                    }
                }
                StatsDataManager.getInstance().recordMethodCall(false, currentMethodName, (int) (SystemClock.elapsedRealtime() - jElapsedRealtime));
            }
        });
    }

    @Override // io.rong.imlib.IHandler
    public void subscribeEvent(SubscribeEventRequest request, final ISubscribeEventCallback callback) throws RemoteException {
        final long jElapsedRealtime = SystemClock.elapsedRealtime();
        final String currentMethodName = StatsDataManager.getInstance().getCurrentMethodName(getClass(), new Object() { // from class: io.rong.imlib.LibHandlerStub.310
        }.getClass().getEnclosingMethod());
        this.mClient.updateSubscribeStatus(request, SubscribeEvent.OperationType.SUBSCRIBE, new ISubscribeEventCallback.Stub() { // from class: io.rong.imlib.LibHandlerStub.311
            @Override // io.rong.imlib.ISubscribeEventCallback
            public void onSuccess() throws RemoteException {
                ISubscribeEventCallback iSubscribeEventCallback = callback;
                if (iSubscribeEventCallback != null) {
                    iSubscribeEventCallback.onSuccess();
                }
                StatsDataManager.getInstance().recordMethodCall(true, currentMethodName, (int) (SystemClock.elapsedRealtime() - jElapsedRealtime));
            }

            @Override // io.rong.imlib.ISubscribeEventCallback
            public void onError(int errorCode, List<String> t) throws RemoteException {
                ISubscribeEventCallback iSubscribeEventCallback = callback;
                if (iSubscribeEventCallback != null) {
                    iSubscribeEventCallback.onError(errorCode, t);
                }
                StatsDataManager.getInstance().recordMethodCall(false, currentMethodName, (int) (SystemClock.elapsedRealtime() - jElapsedRealtime));
            }
        });
    }

    @Override // io.rong.imlib.IHandler
    public void unSubscribeEvent(SubscribeEventRequest request, final ISubscribeEventCallback callback) throws RemoteException {
        final long jElapsedRealtime = SystemClock.elapsedRealtime();
        final String currentMethodName = StatsDataManager.getInstance().getCurrentMethodName(getClass(), new Object() { // from class: io.rong.imlib.LibHandlerStub.312
        }.getClass().getEnclosingMethod());
        this.mClient.updateSubscribeStatus(request, SubscribeEvent.OperationType.UNSUBSCRIBE, new ISubscribeEventCallback.Stub() { // from class: io.rong.imlib.LibHandlerStub.313
            @Override // io.rong.imlib.ISubscribeEventCallback
            public void onSuccess() throws RemoteException {
                ISubscribeEventCallback iSubscribeEventCallback = callback;
                if (iSubscribeEventCallback != null) {
                    iSubscribeEventCallback.onSuccess();
                }
                StatsDataManager.getInstance().recordMethodCall(true, currentMethodName, (int) (SystemClock.elapsedRealtime() - jElapsedRealtime));
            }

            @Override // io.rong.imlib.ISubscribeEventCallback
            public void onError(int errorCode, List<String> t) throws RemoteException {
                ISubscribeEventCallback iSubscribeEventCallback = callback;
                if (iSubscribeEventCallback != null) {
                    iSubscribeEventCallback.onError(errorCode, t);
                }
                StatsDataManager.getInstance().recordMethodCall(false, currentMethodName, (int) (SystemClock.elapsedRealtime() - jElapsedRealtime));
            }
        });
    }

    @Override // io.rong.imlib.IHandler
    public void getSubscribeUserList(SubscribeEventRequest request, int pageCount, int index, final IProgressResultCallback callback) throws RemoteException {
        final long jElapsedRealtime = SystemClock.elapsedRealtime();
        final String currentMethodName = StatsDataManager.getInstance().getCurrentMethodName(getClass(), new Object() { // from class: io.rong.imlib.LibHandlerStub.314
        }.getClass().getEnclosingMethod());
        this.mClient.getSubscribeUserList(request, pageCount, index, new IProgressResultCallback.Stub() { // from class: io.rong.imlib.LibHandlerStub.315
            @Override // io.rong.imlib.IProgressResultCallback
            public void onNext(List model) throws RemoteException {
                IProgressResultCallback iProgressResultCallback = callback;
                if (iProgressResultCallback != null) {
                    iProgressResultCallback.onNext(model);
                }
            }

            @Override // io.rong.imlib.IProgressResultCallback
            public void onComplete() throws RemoteException {
                IProgressResultCallback iProgressResultCallback = callback;
                if (iProgressResultCallback != null) {
                    iProgressResultCallback.onComplete();
                }
                StatsDataManager.getInstance().recordMethodCall(true, currentMethodName, (int) (SystemClock.elapsedRealtime() - jElapsedRealtime));
            }

            @Override // io.rong.imlib.IProgressResultCallback
            public void onFailure(int coreErrorCode) throws RemoteException {
                IProgressResultCallback iProgressResultCallback = callback;
                if (iProgressResultCallback != null) {
                    iProgressResultCallback.onFailure(coreErrorCode);
                }
                StatsDataManager.getInstance().recordMethodCall(false, currentMethodName, (int) (SystemClock.elapsedRealtime() - jElapsedRealtime));
            }
        });
    }

    @Override // io.rong.imlib.IHandler
    public void getSubscribeStatusByUserIds(SubscribeEventRequest request, final IProgressResultCallback callback) throws RemoteException {
        final long jElapsedRealtime = SystemClock.elapsedRealtime();
        final String currentMethodName = StatsDataManager.getInstance().getCurrentMethodName(getClass(), new Object() { // from class: io.rong.imlib.LibHandlerStub.316
        }.getClass().getEnclosingMethod());
        this.mClient.getSubscribeStatusByUserIds(request, new IProgressResultCallback.Stub() { // from class: io.rong.imlib.LibHandlerStub.317
            @Override // io.rong.imlib.IProgressResultCallback
            public void onNext(List model) throws RemoteException {
                IProgressResultCallback iProgressResultCallback = callback;
                if (iProgressResultCallback != null) {
                    iProgressResultCallback.onNext(model);
                }
            }

            @Override // io.rong.imlib.IProgressResultCallback
            public void onComplete() throws RemoteException {
                IProgressResultCallback iProgressResultCallback = callback;
                if (iProgressResultCallback != null) {
                    iProgressResultCallback.onComplete();
                }
                StatsDataManager.getInstance().recordMethodCall(true, currentMethodName, (int) (SystemClock.elapsedRealtime() - jElapsedRealtime));
            }

            @Override // io.rong.imlib.IProgressResultCallback
            public void onFailure(int coreErrorCode) throws RemoteException {
                IProgressResultCallback iProgressResultCallback = callback;
                if (iProgressResultCallback != null) {
                    iProgressResultCallback.onFailure(coreErrorCode);
                }
                StatsDataManager.getInstance().recordMethodCall(false, currentMethodName, (int) (SystemClock.elapsedRealtime() - jElapsedRealtime));
            }
        });
    }

    @Override // io.rong.imlib.IHandler
    public void getSubscribeUsersOnlineStatus(List<String> userIds, final IProgressResultCallback callback) throws RemoteException {
        final long jElapsedRealtime = SystemClock.elapsedRealtime();
        final String currentMethodName = StatsDataManager.getInstance().getCurrentMethodName(getClass(), new Object() { // from class: io.rong.imlib.LibHandlerStub.318
        }.getClass().getEnclosingMethod());
        this.mClient.getSubscribeUsersOnlineStatus(userIds, new IProgressResultCallback.Stub() { // from class: io.rong.imlib.LibHandlerStub.319
            @Override // io.rong.imlib.IProgressResultCallback
            public void onNext(List model) throws RemoteException {
                IProgressResultCallback iProgressResultCallback = callback;
                if (iProgressResultCallback != null) {
                    iProgressResultCallback.onNext(model);
                }
            }

            @Override // io.rong.imlib.IProgressResultCallback
            public void onComplete() throws RemoteException {
                IProgressResultCallback iProgressResultCallback = callback;
                if (iProgressResultCallback != null) {
                    iProgressResultCallback.onComplete();
                }
                StatsDataManager.getInstance().recordMethodCall(true, currentMethodName, (int) (SystemClock.elapsedRealtime() - jElapsedRealtime));
            }

            @Override // io.rong.imlib.IProgressResultCallback
            public void onFailure(int coreErrorCode) throws RemoteException {
                IProgressResultCallback iProgressResultCallback = callback;
                if (iProgressResultCallback != null) {
                    iProgressResultCallback.onFailure(coreErrorCode);
                }
                StatsDataManager.getInstance().recordMethodCall(false, currentMethodName, (int) (SystemClock.elapsedRealtime() - jElapsedRealtime));
            }
        });
    }

    @Override // io.rong.imlib.IHandler
    public void addSubscribeEventListener(IOnSubscribeEventListener listener) throws RemoteException {
        this.mClient.addSubscribeEventListener(listener);
    }

    @Override // io.rong.imlib.IHandler
    public boolean isSubscribeEnabled(int subscribeType) throws RemoteException {
        return this.mClient.isSubscribeEnabled(subscribeType);
    }

    @Override // io.rong.imlib.IHandler
    public void updateMyUserProfile(UserProfile userProfile, final IUpdateUserProfileCallback callback) throws RemoteException {
        final long jElapsedRealtime = SystemClock.elapsedRealtime();
        final String currentMethodName = StatsDataManager.getInstance().getCurrentMethodName(getClass(), new Object() { // from class: io.rong.imlib.LibHandlerStub.320
        }.getClass().getEnclosingMethod());
        this.mClient.updateMyUserProfile(userProfile, new IUpdateUserProfileCallback.Stub() { // from class: io.rong.imlib.LibHandlerStub.321
            @Override // io.rong.imlib.IUpdateUserProfileCallback
            public void onCallback() throws RemoteException {
                IUpdateUserProfileCallback iUpdateUserProfileCallback = callback;
                if (iUpdateUserProfileCallback != null) {
                    iUpdateUserProfileCallback.onCallback();
                }
                StatsDataManager.getInstance().recordMethodCall(true, currentMethodName, (int) (SystemClock.elapsedRealtime() - jElapsedRealtime));
            }

            @Override // io.rong.imlib.IUpdateUserProfileCallback
            public void onFail(int errorCode, List<String> errorKey) throws RemoteException {
                IUpdateUserProfileCallback iUpdateUserProfileCallback = callback;
                if (iUpdateUserProfileCallback != null) {
                    iUpdateUserProfileCallback.onFail(errorCode, errorKey);
                }
                StatsDataManager.getInstance().recordMethodCall(false, currentMethodName, (int) (SystemClock.elapsedRealtime() - jElapsedRealtime));
            }
        });
    }

    @Override // io.rong.imlib.IHandler
    public void getUserProfiles(List<String> userIdList, final IProgressResultCallback callback) throws RemoteException {
        final long jElapsedRealtime = SystemClock.elapsedRealtime();
        final String currentMethodName = StatsDataManager.getInstance().getCurrentMethodName(getClass(), new Object() { // from class: io.rong.imlib.LibHandlerStub.322
        }.getClass().getEnclosingMethod());
        this.mClient.getUserProfiles(userIdList, new IProgressResultCallback.Stub() { // from class: io.rong.imlib.LibHandlerStub.323
            @Override // io.rong.imlib.IProgressResultCallback
            public void onNext(List model) throws RemoteException {
                IProgressResultCallback iProgressResultCallback = callback;
                if (iProgressResultCallback != null) {
                    iProgressResultCallback.onNext(model);
                }
            }

            @Override // io.rong.imlib.IProgressResultCallback
            public void onComplete() throws RemoteException {
                IProgressResultCallback iProgressResultCallback = callback;
                if (iProgressResultCallback != null) {
                    iProgressResultCallback.onComplete();
                }
                StatsDataManager.getInstance().recordMethodCall(true, currentMethodName, (int) (SystemClock.elapsedRealtime() - jElapsedRealtime));
            }

            @Override // io.rong.imlib.IProgressResultCallback
            public void onFailure(int coreErrorCode) throws RemoteException {
                IProgressResultCallback iProgressResultCallback = callback;
                if (iProgressResultCallback != null) {
                    iProgressResultCallback.onFailure(coreErrorCode);
                }
                StatsDataManager.getInstance().recordMethodCall(false, currentMethodName, (int) (SystemClock.elapsedRealtime() - jElapsedRealtime));
            }
        });
    }

    @Override // io.rong.imlib.IHandler
    public void getMyUserProfile(final IResultCallback callback) throws RemoteException {
        final long jElapsedRealtime = SystemClock.elapsedRealtime();
        final String currentMethodName = StatsDataManager.getInstance().getCurrentMethodName(getClass(), new Object() { // from class: io.rong.imlib.LibHandlerStub.324
        }.getClass().getEnclosingMethod());
        this.mClient.getMyUserProfile(new IResultCallback.Stub() { // from class: io.rong.imlib.LibHandlerStub.325
            @Override // io.rong.imlib.IResultCallback
            public void onComplete(RemoteModelWrap model) throws RemoteException {
                IResultCallback iResultCallback = callback;
                if (iResultCallback != null) {
                    iResultCallback.onComplete(model);
                }
                StatsDataManager.getInstance().recordMethodCall(true, currentMethodName, (int) (SystemClock.elapsedRealtime() - jElapsedRealtime));
            }

            @Override // io.rong.imlib.IResultCallback
            public void onFailure(int coreErrorCode) throws RemoteException {
                IResultCallback iResultCallback = callback;
                if (iResultCallback != null) {
                    iResultCallback.onFailure(coreErrorCode);
                }
                StatsDataManager.getInstance().recordMethodCall(false, currentMethodName, (int) (SystemClock.elapsedRealtime() - jElapsedRealtime));
            }
        });
    }

    @Override // io.rong.imlib.IHandler
    public void updateMyUserProfileVisibility(int visibility, final IBooleanCallback callback) throws RemoteException {
        final long jElapsedRealtime = SystemClock.elapsedRealtime();
        final String currentMethodName = StatsDataManager.getInstance().getCurrentMethodName(getClass(), new Object() { // from class: io.rong.imlib.LibHandlerStub.326
        }.getClass().getEnclosingMethod());
        this.mClient.updateMyUserProfileVisibility(visibility, new IBooleanCallback.Stub() { // from class: io.rong.imlib.LibHandlerStub.327
            @Override // io.rong.imlib.IBooleanCallback
            public void onComplete(boolean result) throws RemoteException {
                IBooleanCallback iBooleanCallback = callback;
                if (iBooleanCallback != null) {
                    iBooleanCallback.onComplete(result);
                }
                StatsDataManager.getInstance().recordMethodCall(true, currentMethodName, (int) (SystemClock.elapsedRealtime() - jElapsedRealtime));
            }

            @Override // io.rong.imlib.IBooleanCallback
            public void onFailure(int coreErrorCode) throws RemoteException {
                IBooleanCallback iBooleanCallback = callback;
                if (iBooleanCallback != null) {
                    iBooleanCallback.onFailure(coreErrorCode);
                }
                StatsDataManager.getInstance().recordMethodCall(false, currentMethodName, (int) (SystemClock.elapsedRealtime() - jElapsedRealtime));
            }
        });
    }

    @Override // io.rong.imlib.IHandler
    public void getMyUserProfileVisibility(final IIntegerCallback callback) throws RemoteException {
        final long jElapsedRealtime = SystemClock.elapsedRealtime();
        final String currentMethodName = StatsDataManager.getInstance().getCurrentMethodName(getClass(), new Object() { // from class: io.rong.imlib.LibHandlerStub.328
        }.getClass().getEnclosingMethod());
        this.mClient.getMyUserProfileVisibility(new IIntegerCallback.Stub() { // from class: io.rong.imlib.LibHandlerStub.329
            @Override // io.rong.imlib.IIntegerCallback
            public void onComplete(int result) throws RemoteException {
                IIntegerCallback iIntegerCallback = callback;
                if (iIntegerCallback != null) {
                    iIntegerCallback.onComplete(result);
                }
                StatsDataManager.getInstance().recordMethodCall(true, currentMethodName, (int) (SystemClock.elapsedRealtime() - jElapsedRealtime));
            }

            @Override // io.rong.imlib.IIntegerCallback
            public void onFailure(int coreErrorCode) throws RemoteException {
                IIntegerCallback iIntegerCallback = callback;
                if (iIntegerCallback != null) {
                    iIntegerCallback.onFailure(coreErrorCode);
                }
                StatsDataManager.getInstance().recordMethodCall(false, currentMethodName, (int) (SystemClock.elapsedRealtime() - jElapsedRealtime));
            }
        });
    }

    @Override // io.rong.imlib.IHandler
    public void searchUserProfileByUniqueId(String uniqueId, final IResultCallback callback) throws RemoteException {
        final long jElapsedRealtime = SystemClock.elapsedRealtime();
        final String currentMethodName = StatsDataManager.getInstance().getCurrentMethodName(getClass(), new Object() { // from class: io.rong.imlib.LibHandlerStub.330
        }.getClass().getEnclosingMethod());
        this.mClient.searchUserProfileByUniqueId(uniqueId, new IResultCallback.Stub() { // from class: io.rong.imlib.LibHandlerStub.331
            @Override // io.rong.imlib.IResultCallback
            public void onComplete(RemoteModelWrap model) throws RemoteException {
                IResultCallback iResultCallback = callback;
                if (iResultCallback != null) {
                    iResultCallback.onComplete(model);
                }
                StatsDataManager.getInstance().recordMethodCall(true, currentMethodName, (int) (SystemClock.elapsedRealtime() - jElapsedRealtime));
            }

            @Override // io.rong.imlib.IResultCallback
            public void onFailure(int coreErrorCode) throws RemoteException {
                IResultCallback iResultCallback = callback;
                if (iResultCallback != null) {
                    iResultCallback.onFailure(coreErrorCode);
                }
                StatsDataManager.getInstance().recordMethodCall(false, currentMethodName, (int) (SystemClock.elapsedRealtime() - jElapsedRealtime));
            }
        });
    }

    @Override // io.rong.imlib.IHandler
    public boolean isUserProfileEnabled() throws RemoteException {
        return this.mClient.isUserProfileEnabled();
    }

    @Override // io.rong.imlib.IHandler
    public void setGroupEventListener(IGroupEventListener listener) throws RemoteException {
        this.mClient.setGroupEventListener(listener);
    }

    @Override // io.rong.imlib.IHandler
    public void createGroup(GroupInfo groupInfo, List<String> inviteeUserIds, IExamineCallback callback) throws RemoteException {
        this.mClient.createGroup(groupInfo, inviteeUserIds, new DefaultExamineCallback(callback, SystemClock.elapsedRealtime(), StatsDataManager.getInstance().getCurrentMethodName(getClass(), new Object() { // from class: io.rong.imlib.LibHandlerStub.332
        }.getClass().getEnclosingMethod())));
    }

    @Override // io.rong.imlib.IHandler
    public void updateGroupInfo(GroupInfo groupInfo, IExamineCallback callback) throws RemoteException {
        this.mClient.updateGroupInfo(groupInfo, new DefaultExamineCallback(callback, SystemClock.elapsedRealtime(), StatsDataManager.getInstance().getCurrentMethodName(getClass(), new Object() { // from class: io.rong.imlib.LibHandlerStub.333
        }.getClass().getEnclosingMethod())));
    }

    @Override // io.rong.imlib.IHandler
    public void getGroupsInfo(List<String> groupIds, IProgressResultCallback callback) throws RemoteException {
        this.mClient.getGroupsInfo(groupIds, new DefaultProgressResultCallback(callback, SystemClock.elapsedRealtime(), StatsDataManager.getInstance().getCurrentMethodName(getClass(), new Object() { // from class: io.rong.imlib.LibHandlerStub.334
        }.getClass().getEnclosingMethod())));
    }

    @Override // io.rong.imlib.IHandler
    public void kickGroupMembers(String groupId, List<String> userIds, QuitGroupConfig config, IOperationCallback callback) throws RemoteException {
        this.mClient.kickGroupMembers(groupId, userIds, config, new DefaultOperationCallback(callback, SystemClock.elapsedRealtime(), StatsDataManager.getInstance().getCurrentMethodName(getClass(), new Object() { // from class: io.rong.imlib.LibHandlerStub.335
        }.getClass().getEnclosingMethod())));
    }

    @Override // io.rong.imlib.IHandler
    public void quitGroup(String groupId, QuitGroupConfig config, IOperationCallback callback) throws RemoteException {
        this.mClient.quitGroup(groupId, config, new DefaultOperationCallback(callback, SystemClock.elapsedRealtime(), StatsDataManager.getInstance().getCurrentMethodName(getClass(), new Object() { // from class: io.rong.imlib.LibHandlerStub.336
        }.getClass().getEnclosingMethod())));
    }

    @Override // io.rong.imlib.IHandler
    public void dismissGroup(String groupId, IOperationCallback callback) throws RemoteException {
        this.mClient.dismissGroup(groupId, new DefaultOperationCallback(callback, SystemClock.elapsedRealtime(), StatsDataManager.getInstance().getCurrentMethodName(getClass(), new Object() { // from class: io.rong.imlib.LibHandlerStub.337
        }.getClass().getEnclosingMethod())));
    }

    @Override // io.rong.imlib.IHandler
    public void transferGroupOwner(String groupId, String newOwnerId, boolean quitGroup, QuitGroupConfig config, IOperationCallback callback) throws RemoteException {
        this.mClient.transferGroupOwner(groupId, newOwnerId, quitGroup, config, new DefaultOperationCallback(callback, SystemClock.elapsedRealtime(), StatsDataManager.getInstance().getCurrentMethodName(getClass(), new Object() { // from class: io.rong.imlib.LibHandlerStub.338
        }.getClass().getEnclosingMethod())));
    }

    @Override // io.rong.imlib.IHandler
    public void updateGroupManagers(String groupId, List<String> managerUserIds, boolean isRemoveManager, IOperationCallback callback) throws RemoteException {
        this.mClient.updateGroupManagers(groupId, managerUserIds, isRemoveManager, new DefaultOperationCallback(callback, SystemClock.elapsedRealtime(), StatsDataManager.getInstance().getCurrentMethodName(getClass(), new Object() { // from class: io.rong.imlib.LibHandlerStub.339
        }.getClass().getEnclosingMethod())));
    }

    @Override // io.rong.imlib.IHandler
    public void getGroupMembersByRole(String groupId, int role, PagingQueryOption option, IPageResultCallback callback) throws RemoteException {
        this.mClient.getGroupMembersByRole(groupId, role, option, new DefaultPageResultCallback(callback, SystemClock.elapsedRealtime(), StatsDataManager.getInstance().getCurrentMethodName(getClass(), new Object() { // from class: io.rong.imlib.LibHandlerStub.340
        }.getClass().getEnclosingMethod())));
    }

    @Override // io.rong.imlib.IHandler
    public void getGroupMembers(String groupId, List<String> userIds, IProgressResultCallback callback) throws RemoteException {
        this.mClient.getGroupMembers(groupId, userIds, new DefaultProgressResultCallback(callback, SystemClock.elapsedRealtime(), StatsDataManager.getInstance().getCurrentMethodName(getClass(), new Object() { // from class: io.rong.imlib.LibHandlerStub.341
        }.getClass().getEnclosingMethod())));
    }

    @Override // io.rong.imlib.IHandler
    public void setGroupMemberInfo(String groupId, String userId, String nickname, String extra, IExamineCallback callback) throws RemoteException {
        this.mClient.setGroupMemberInfo(groupId, userId, nickname, extra, new DefaultExamineCallback(callback, SystemClock.elapsedRealtime(), StatsDataManager.getInstance().getCurrentMethodName(getClass(), new Object() { // from class: io.rong.imlib.LibHandlerStub.342
        }.getClass().getEnclosingMethod())));
    }

    @Override // io.rong.imlib.IHandler
    public void searchGroupMembers(String groupId, String nickname, PagingQueryOption option, IPageResultCallback callback) throws RemoteException {
        this.mClient.searchGroupMembers(groupId, nickname, option, new DefaultPageResultCallback(callback, SystemClock.elapsedRealtime(), StatsDataManager.getInstance().getCurrentMethodName(getClass(), new Object() { // from class: io.rong.imlib.LibHandlerStub.343
        }.getClass().getEnclosingMethod())));
    }

    @Override // io.rong.imlib.IHandler
    public void joinGroup(String groupId, IOperationCallbackEx callback) throws RemoteException {
        this.mClient.joinGroup(groupId, new DefaultOperationCallbackEx(callback, SystemClock.elapsedRealtime(), StatsDataManager.getInstance().getCurrentMethodName(getClass(), new Object() { // from class: io.rong.imlib.LibHandlerStub.344
        }.getClass().getEnclosingMethod())));
    }

    @Override // io.rong.imlib.IHandler
    public void inviteUsersToGroup(String groupId, List<String> userIds, IOperationCallbackEx callback) throws RemoteException {
        this.mClient.inviteUsersToGroup(groupId, userIds, new DefaultOperationCallbackEx(callback, SystemClock.elapsedRealtime(), StatsDataManager.getInstance().getCurrentMethodName(getClass(), new Object() { // from class: io.rong.imlib.LibHandlerStub.345
        }.getClass().getEnclosingMethod())));
    }

    @Override // io.rong.imlib.IHandler
    public void handleGroupInvite(String groupId, String inviterUserId, String joinId, String reason, boolean isAgree, boolean isAdmin, IOperationCallbackEx callback) throws RemoteException {
        this.mClient.handleGroupInvite(groupId, joinId, inviterUserId, reason, isAgree, isAdmin, new DefaultOperationCallbackEx(callback, SystemClock.elapsedRealtime(), StatsDataManager.getInstance().getCurrentMethodName(getClass(), new Object() { // from class: io.rong.imlib.LibHandlerStub.346
        }.getClass().getEnclosingMethod())));
    }

    @Override // io.rong.imlib.IHandler
    public void getGroupApplications(int[] directionArray, int[] statusArray, PagingQueryOption option, IPageResultCallback callback) throws RemoteException {
        this.mClient.getGroupApplications(option, directionArray, statusArray, new DefaultPageResultCallback(callback, SystemClock.elapsedRealtime(), StatsDataManager.getInstance().getCurrentMethodName(getClass(), new Object() { // from class: io.rong.imlib.LibHandlerStub.347
        }.getClass().getEnclosingMethod())));
    }

    @Override // io.rong.imlib.IHandler
    public void getJoinedGroupsByRole(int role, PagingQueryOption option, IPageResultCallback callback) throws RemoteException {
        this.mClient.getJoinedGroupsByRole(role, option, new DefaultPageResultCallback(callback, SystemClock.elapsedRealtime(), StatsDataManager.getInstance().getCurrentMethodName(getClass(), new Object() { // from class: io.rong.imlib.LibHandlerStub.348
        }.getClass().getEnclosingMethod())));
    }

    @Override // io.rong.imlib.IHandler
    public void searchJoinedGroups(String groupName, PagingQueryOption option, IPageResultCallback callback) throws RemoteException {
        this.mClient.searchJoinedGroups(groupName, option, new DefaultPageResultCallback(callback, SystemClock.elapsedRealtime(), StatsDataManager.getInstance().getCurrentMethodName(getClass(), new Object() { // from class: io.rong.imlib.LibHandlerStub.349
        }.getClass().getEnclosingMethod())));
    }

    @Override // io.rong.imlib.IHandler
    public void getJoinedGroups(List<String> groupIds, IProgressResultCallback callback) throws RemoteException {
        this.mClient.getJoinedGroups(groupIds, new DefaultProgressResultCallback(callback, SystemClock.elapsedRealtime(), StatsDataManager.getInstance().getCurrentMethodName(getClass(), new Object() { // from class: io.rong.imlib.LibHandlerStub.350
        }.getClass().getEnclosingMethod())));
    }

    @Override // io.rong.imlib.IHandler
    public void setGroupRemark(String groupId, String remark, IOperationCallback callback) throws RemoteException {
        this.mClient.setGroupRemark(groupId, remark, new DefaultOperationCallback(callback, SystemClock.elapsedRealtime(), StatsDataManager.getInstance().getCurrentMethodName(getClass(), new Object() { // from class: io.rong.imlib.LibHandlerStub.351
        }.getClass().getEnclosingMethod())));
    }

    @Override // io.rong.imlib.IHandler
    public void updateGroupFollows(String groupId, List<String> userIds, boolean isSetFollows, IOperationCallback callback) throws RemoteException {
        this.mClient.updateGroupFollows(groupId, userIds, isSetFollows, new DefaultOperationCallback(callback, SystemClock.elapsedRealtime(), StatsDataManager.getInstance().getCurrentMethodName(getClass(), new Object() { // from class: io.rong.imlib.LibHandlerStub.352
        }.getClass().getEnclosingMethod())));
    }

    @Override // io.rong.imlib.IHandler
    public void getGroupFollows(String groupId, IProgressResultCallback callback) throws RemoteException {
        this.mClient.getGroupFollows(groupId, new DefaultProgressResultCallback(callback, SystemClock.elapsedRealtime(), StatsDataManager.getInstance().getCurrentMethodName(getClass(), new Object() { // from class: io.rong.imlib.LibHandlerStub.353
        }.getClass().getEnclosingMethod())));
    }

    @Override // io.rong.imlib.IHandler
    public void setFriendEventListener(IFriendEventListener listener) throws RemoteException {
        this.mClient.setFriendEventListener(listener);
    }

    @Override // io.rong.imlib.IHandler
    public void addFriend(String userId, int friendType, String extra, IOperationCallbackEx callback) throws RemoteException {
        this.mClient.addFriend(userId, friendType, extra, new DefaultOperationCallbackEx(callback, SystemClock.elapsedRealtime(), StatsDataManager.getInstance().getCurrentMethodName(getClass(), new Object() { // from class: io.rong.imlib.LibHandlerStub.354
        }.getClass().getEnclosingMethod())));
    }

    @Override // io.rong.imlib.IHandler
    public void deleteFriends(List<String> userIds, int friendType, IOperationCallback callback) throws RemoteException {
        this.mClient.deleteFriends(userIds, friendType, new DefaultOperationCallback(callback, SystemClock.elapsedRealtime(), StatsDataManager.getInstance().getCurrentMethodName(getClass(), new Object() { // from class: io.rong.imlib.LibHandlerStub.355
        }.getClass().getEnclosingMethod())));
    }

    @Override // io.rong.imlib.IHandler
    public void handleFriendApplication(String userId, String reason, boolean isAccept, IOperationCallback callback) throws RemoteException {
        this.mClient.handleFriendApplication(userId, reason, isAccept, new DefaultOperationCallback(callback, SystemClock.elapsedRealtime(), StatsDataManager.getInstance().getCurrentMethodName(getClass(), new Object() { // from class: io.rong.imlib.LibHandlerStub.356
        }.getClass().getEnclosingMethod())));
    }

    @Override // io.rong.imlib.IHandler
    public void setFriendInfo(String userId, String remark, Map extFields, IExamineCallback callback) throws RemoteException {
        this.mClient.setFriendInfo(userId, remark, extFields, new DefaultExamineCallback(callback, SystemClock.elapsedRealtime(), StatsDataManager.getInstance().getCurrentMethodName(getClass(), new Object() { // from class: io.rong.imlib.LibHandlerStub.357
        }.getClass().getEnclosingMethod())));
    }

    @Override // io.rong.imlib.IHandler
    public void checkFriends(List<String> userIds, int type, IProgressResultCallback callback) throws RemoteException {
        this.mClient.checkFriends(userIds, type, new DefaultProgressResultCallback(callback, SystemClock.elapsedRealtime(), StatsDataManager.getInstance().getCurrentMethodName(getClass(), new Object() { // from class: io.rong.imlib.LibHandlerStub.358
        }.getClass().getEnclosingMethod())));
    }

    @Override // io.rong.imlib.IHandler
    public void getFriends(int type, IProgressResultCallback callback) throws RemoteException {
        this.mClient.getFriends(type, new DefaultProgressResultCallback(callback, SystemClock.elapsedRealtime(), StatsDataManager.getInstance().getCurrentMethodName(getClass(), new Object() { // from class: io.rong.imlib.LibHandlerStub.359
        }.getClass().getEnclosingMethod())));
    }

    @Override // io.rong.imlib.IHandler
    public void getFriendApplications(int[] types, int[] status, PagingQueryOption option, IPageResultCallback callback) throws RemoteException {
        this.mClient.getFriendApplications(types, status, option, new DefaultPageResultCallback(callback, SystemClock.elapsedRealtime(), StatsDataManager.getInstance().getCurrentMethodName(getClass(), new Object() { // from class: io.rong.imlib.LibHandlerStub.360
        }.getClass().getEnclosingMethod())));
    }

    @Override // io.rong.imlib.IHandler
    public void deleteFriendApplication(String userId, int type, IOperationCallback callback) throws RemoteException {
        this.mClient.deleteFriendApplication(userId, type, new DefaultOperationCallback(callback, SystemClock.elapsedRealtime(), StatsDataManager.getInstance().getCurrentMethodName(getClass(), new Object() { // from class: io.rong.imlib.LibHandlerStub.361
        }.getClass().getEnclosingMethod())));
    }

    @Override // io.rong.imlib.IHandler
    public void getFriendsInfo(List<String> userIds, IProgressResultCallback callback) throws RemoteException {
        this.mClient.getFriendsInfo(userIds, new DefaultProgressResultCallback(callback, SystemClock.elapsedRealtime(), StatsDataManager.getInstance().getCurrentMethodName(getClass(), new Object() { // from class: io.rong.imlib.LibHandlerStub.362
        }.getClass().getEnclosingMethod())));
    }

    @Override // io.rong.imlib.IHandler
    public void searchFriendsInfo(String name, IProgressResultCallback callback) throws RemoteException {
        this.mClient.searchFriendsInfo(name, new DefaultProgressResultCallback(callback, SystemClock.elapsedRealtime(), StatsDataManager.getInstance().getCurrentMethodName(getClass(), new Object() { // from class: io.rong.imlib.LibHandlerStub.363
        }.getClass().getEnclosingMethod())));
    }

    @Override // io.rong.imlib.IHandler
    public void setFriendAddPermission(int permission, IOperationCallback callback) throws RemoteException {
        this.mClient.setFriendAddPermission(permission, new DefaultOperationCallback(callback, SystemClock.elapsedRealtime(), StatsDataManager.getInstance().getCurrentMethodName(getClass(), new Object() { // from class: io.rong.imlib.LibHandlerStub.364
        }.getClass().getEnclosingMethod())));
    }

    @Override // io.rong.imlib.IHandler
    public void getFriendAddPermission(IIntegerCallback callback) throws RemoteException {
        this.mClient.getFriendAddPermission(new DefaultIntegerCallback(callback, SystemClock.elapsedRealtime(), StatsDataManager.getInstance().getCurrentMethodName(getClass(), new Object() { // from class: io.rong.imlib.LibHandlerStub.365
        }.getClass().getEnclosingMethod())));
    }

    @Override // io.rong.imlib.IHandler
    public void getAllRobots(IProgressResultCallback callback) throws RemoteException {
        this.mClient.getAllRobots(new DefaultProgressResultCallback(callback, SystemClock.elapsedRealtime(), StatsDataManager.getInstance().getCurrentMethodName(getClass(), new Object() { // from class: io.rong.imlib.LibHandlerStub.366
        }.getClass().getEnclosingMethod())));
    }

    @Override // io.rong.imlib.IHandler
    public void getRobotById(String robotId, final IResultCallback callback) throws RemoteException {
        final long jElapsedRealtime = SystemClock.elapsedRealtime();
        final String currentMethodName = StatsDataManager.getInstance().getCurrentMethodName(getClass(), new Object() { // from class: io.rong.imlib.LibHandlerStub.367
        }.getClass().getEnclosingMethod());
        this.mClient.getRobotById(robotId, new IResultCallback.Stub() { // from class: io.rong.imlib.LibHandlerStub.368
            @Override // io.rong.imlib.IResultCallback
            public void onComplete(RemoteModelWrap model) throws RemoteException {
                IResultCallback iResultCallback = callback;
                if (iResultCallback != null) {
                    iResultCallback.onComplete(model);
                }
                StatsDataManager.getInstance().recordMethodCall(true, currentMethodName, (int) (SystemClock.elapsedRealtime() - jElapsedRealtime));
            }

            @Override // io.rong.imlib.IResultCallback
            public void onFailure(int coreErrorCode) throws RemoteException {
                IResultCallback iResultCallback = callback;
                if (iResultCallback != null) {
                    iResultCallback.onFailure(coreErrorCode);
                }
                StatsDataManager.getInstance().recordMethodCall(false, currentMethodName, (int) (SystemClock.elapsedRealtime() - jElapsedRealtime));
            }
        });
    }

    @Override // io.rong.imlib.IHandler
    public void getGroupMembersByRoleNew(String groupId, int role, GetGroupMembersOption option, IPageResultCallback callback) throws RemoteException {
        this.mClient.getGroupMembersByRoleNew(groupId, role, option, new DefaultPageResultCallback(callback, SystemClock.elapsedRealtime(), StatsDataManager.getInstance().getCurrentMethodName(getClass(), new Object() { // from class: io.rong.imlib.LibHandlerStub.369
        }.getClass().getEnclosingMethod())));
    }

    @Override // io.rong.imlib.IHandler
    public void getConversationsIncludingRobots(ConversationsContainingRobotsOption option, IProgressResultCallback callback) throws RemoteException {
        this.mClient.getConversationsIncludingRobots(option, new DefaultProgressResultCallback(callback, SystemClock.elapsedRealtime(), StatsDataManager.getInstance().getCurrentMethodName(getClass(), new Object() { // from class: io.rong.imlib.LibHandlerStub.370
        }.getClass().getEnclosingMethod())));
    }

    @Override // io.rong.imlib.IHandler
    public void setRobotEventListener(IRobotEventListener listener) throws RemoteException {
        this.mClient.setRobotEventListener(listener);
    }

    @Override // io.rong.imlib.IHandler
    public int SetDataBaseLogConfig(int time) throws RemoteException {
        return this.mClient.setDataBaseLogConfig(time);
    }

    @Override // io.rong.imlib.IHandler
    public void addDatabaseStatusListener(IOnDatabaseStatusListener listener) throws RemoteException {
        ConnectionService.getInstance().addDatabaseStatusListener(listener);
    }

    @Override // io.rong.imlib.IHandler
    public void removeDatabaseStatusListener(IOnDatabaseStatusListener listener) throws RemoteException {
        ConnectionService.getInstance().removeDatabaseStatusListener(listener);
    }

    @Override // io.rong.imlib.IHandler
    public void getRemoteConversations(IOperationCallback callback) throws RemoteException {
        this.mClient.getRemoteConversations(new OperationCallback(callback));
    }

    @Override // io.rong.imlib.IHandler
    public void removeRemoteConversation(ConversationIdentifier conversationIdentifier, IOperationCallback callback) throws RemoteException {
        this.mClient.removeRemoteConversation(conversationIdentifier, new OperationCallback(callback));
    }

    @Override // io.rong.imlib.IHandler
    public void removeRemoteConversations(List<ConversationIdentifier> conversationIdentifiers, IOperationCallback callback) throws RemoteException {
        this.mClient.removeRemoteConversations(conversationIdentifiers, callback);
    }

    @Override // io.rong.imlib.IHandler
    public void setReadTimestamp(String targetId, String channelId, int categoryId, long timestamp, IOperationCallback callback) throws RemoteException {
        this.mClient.setReadTimestamp(targetId, channelId, categoryId, timestamp, callback);
    }

    @Override // io.rong.imlib.IHandler
    public void requestStreamMessageContent(StreamMessageRequestParams params, IOperationCallback callback) throws RemoteException {
        this.mClient.requestStreamMessageContent(params, callback);
    }

    @Override // io.rong.imlib.IHandler
    public void setStreamMessageRequestEventListener(IStreamMessageRequestEventListener listener) throws RemoteException {
        this.mClient.setStreamMessageRequestEventListener(listener);
    }

    @Override // io.rong.imlib.IHandler
    public void sendReadReceiptResponseV5(ConversationIdentifier identifier, List<String> messageUIds, IOperationCallback callback) throws RemoteException {
        this.mClient.sendReadReceiptResponseV5(identifier, messageUIds, new DefaultOperationCallback(callback, SystemClock.elapsedRealtime(), StatsDataManager.getInstance().getCurrentMethodName(getClass(), new Object() { // from class: io.rong.imlib.LibHandlerStub.371
        }.getClass().getEnclosingMethod())));
    }

    @Override // io.rong.imlib.IHandler
    public void getMessageReadReceiptInfoV5(ConversationIdentifier identifier, List<String> messageUIds, IProgressResultCallback callback) throws RemoteException {
        this.mClient.getMessageReadReceiptInfoV5(identifier, messageUIds, new DefaultProgressResultCallback(callback, SystemClock.elapsedRealtime(), StatsDataManager.getInstance().getCurrentMethodName(getClass(), new Object() { // from class: io.rong.imlib.LibHandlerStub.372
        }.getClass().getEnclosingMethod())));
    }

    @Override // io.rong.imlib.IHandler
    public void getMessageReadReceiptInfoV5ByIdentifier(List<MessageIdentifier> identifiers, IProgressResultCallback callback) throws RemoteException {
        this.mClient.getMessageReadReceiptInfoV5ByIdentifier(identifiers, new DefaultProgressResultCallback(callback, SystemClock.elapsedRealtime(), StatsDataManager.getInstance().getCurrentMethodName(getClass(), new Object() { // from class: io.rong.imlib.LibHandlerStub.373
        }.getClass().getEnclosingMethod())));
    }

    @Override // io.rong.imlib.IHandler
    public void getMessagesReadReceiptUsersByPageV5(ConversationIdentifier identifier, String messageUId, ReadReceiptUsersOption option, final IResultCallback callback) throws RemoteException {
        final long jElapsedRealtime = SystemClock.elapsedRealtime();
        final String currentMethodName = StatsDataManager.getInstance().getCurrentMethodName(getClass(), new Object() { // from class: io.rong.imlib.LibHandlerStub.374
        }.getClass().getEnclosingMethod());
        this.mClient.getMessagesReadReceiptUsersByPageV5(identifier, messageUId, option, new IResultCallback.Stub() { // from class: io.rong.imlib.LibHandlerStub.375
            @Override // io.rong.imlib.IResultCallback
            public void onComplete(RemoteModelWrap model) throws RemoteException {
                IResultCallback iResultCallback = callback;
                if (iResultCallback != null) {
                    iResultCallback.onComplete(model);
                }
                StatsDataManager.getInstance().recordMethodCall(true, currentMethodName, (int) (SystemClock.elapsedRealtime() - jElapsedRealtime));
            }

            @Override // io.rong.imlib.IResultCallback
            public void onFailure(int coreErrorCode) throws RemoteException {
                IResultCallback iResultCallback = callback;
                if (iResultCallback != null) {
                    iResultCallback.onFailure(coreErrorCode);
                }
                StatsDataManager.getInstance().recordMethodCall(false, currentMethodName, (int) (SystemClock.elapsedRealtime() - jElapsedRealtime));
            }
        });
    }

    @Override // io.rong.imlib.IHandler
    public void getMessagesReadReceiptByUsersV5(ConversationIdentifier identifier, String messageUId, List<String> userIds, final IResultCallback callback) throws RemoteException {
        final long jElapsedRealtime = SystemClock.elapsedRealtime();
        final String currentMethodName = StatsDataManager.getInstance().getCurrentMethodName(getClass(), new Object() { // from class: io.rong.imlib.LibHandlerStub.376
        }.getClass().getEnclosingMethod());
        this.mClient.getMessagesReadReceiptByUsersV5(identifier, messageUId, userIds, new IResultCallback.Stub() { // from class: io.rong.imlib.LibHandlerStub.377
            @Override // io.rong.imlib.IResultCallback
            public void onComplete(RemoteModelWrap model) throws RemoteException {
                IResultCallback iResultCallback = callback;
                if (iResultCallback != null) {
                    iResultCallback.onComplete(model);
                }
                StatsDataManager.getInstance().recordMethodCall(true, currentMethodName, (int) (SystemClock.elapsedRealtime() - jElapsedRealtime));
            }

            @Override // io.rong.imlib.IResultCallback
            public void onFailure(int coreErrorCode) throws RemoteException {
                IResultCallback iResultCallback = callback;
                if (iResultCallback != null) {
                    iResultCallback.onFailure(coreErrorCode);
                }
                StatsDataManager.getInstance().recordMethodCall(false, currentMethodName, (int) (SystemClock.elapsedRealtime() - jElapsedRealtime));
            }
        });
    }

    @Override // io.rong.imlib.IHandler
    public void MessageReadReceiptV5Listener(IMessageReadReceiptV5Listener listener) throws RemoteException {
        this.mClient.MessageReadReceiptV5Listener(listener);
    }

    @Override // io.rong.imlib.IHandler
    public void setSpeechToTextListener(ISpeechToTextListener listener) throws RemoteException {
        this.mClient.setSpeechToTextListener(listener);
    }

    @Override // io.rong.imlib.IHandler
    public void requestSpeechToTextForMessage(String messageUId, IOperationCallback callback) throws RemoteException {
        this.mClient.requestSpeechToTextForMessage(messageUId, callback);
    }

    @Override // io.rong.imlib.IHandler
    public Map getAppSettings() throws RemoteException {
        HashMap map = new HashMap();
        map.put("SpeechToTextEnable", Boolean.valueOf(NavigationClient.getInstance().getAIBusinessTypeSub(this.mContext)));
        map.put("MessageModifiableMinutes", Integer.valueOf(NavigationClient.getInstance().getMessageModifiableMinutes(this.mContext)));
        return map;
    }

    @Override // io.rong.imlib.IHandler
    public void setMessageSpeechToTextVisible(int messageId, boolean isVisible, IOperationCallback callback) throws RemoteException {
        this.mClient.setMessageSpeechToTextVisible(messageId, isVisible, callback);
    }

    @Override // io.rong.imlib.IHandler
    public void setTranslateListener(ITranslateListener listener) throws RemoteException {
        this.mClient.setTranslateEventListener(listener);
    }

    @Override // io.rong.imlib.IHandler
    public void translateMessagesWithParams(TranslateMessagesParams params, IOperationCallback callback) throws RemoteException {
        this.mClient.translateMessagesWithParams(params, new DefaultOperationCallback(callback, SystemClock.elapsedRealtime(), StatsDataManager.getInstance().getCurrentMethodName(getClass(), new Object() { // from class: io.rong.imlib.LibHandlerStub.378
        }.getClass().getEnclosingMethod())));
    }

    @Override // io.rong.imlib.IHandler
    public void translateTextsWithParams(TranslateTextsParams params, IOperationCallback callback) throws RemoteException {
        this.mClient.translateTextsWithParams(params, new DefaultOperationCallback(callback, SystemClock.elapsedRealtime(), StatsDataManager.getInstance().getCurrentMethodName(getClass(), new Object() { // from class: io.rong.imlib.LibHandlerStub.379
        }.getClass().getEnclosingMethod())));
    }

    @Override // io.rong.imlib.IHandler
    public void batchSetConversationTranslateStrategy(List<ConversationIdentifier> identifiers, int strategy, IOperationCallback callback) throws RemoteException {
        this.mClient.batchSetConversationTranslateStrategy(identifiers, strategy, new DefaultOperationCallback(callback, SystemClock.elapsedRealtime(), StatsDataManager.getInstance().getCurrentMethodName(getClass(), new Object() { // from class: io.rong.imlib.LibHandlerStub.380
        }.getClass().getEnclosingMethod())));
    }

    @Override // io.rong.imlib.IHandler
    public void modifyMessage(final String uid, final byte[] messageContent, final List<String> searchableWord, final String objName, final IModifyMessageCallback callback) throws RemoteException {
        final long jElapsedRealtime = SystemClock.elapsedRealtime();
        final String currentMethodName = StatsDataManager.getInstance().getCurrentMethodName(getClass(), new Object() { // from class: io.rong.imlib.LibHandlerStub.381
        }.getClass().getEnclosingMethod());
        this.mClient.modifyMessage(uid, messageContent, searchableWord, objName, new IModifyMessageCallback.Stub() { // from class: io.rong.imlib.LibHandlerStub.382
            @Override // io.rong.imlib.IModifyMessageCallback
            public void onComplete(int errorCode, Message message) throws RemoteException {
                IModifyMessageCallback iModifyMessageCallback = callback;
                if (iModifyMessageCallback != null) {
                    iModifyMessageCallback.onComplete(errorCode, message);
                }
                StatsDataManager.getInstance().recordMethodCall(false, currentMethodName, (int) (SystemClock.elapsedRealtime() - jElapsedRealtime));
            }
        });
    }

    @Override // io.rong.imlib.IHandler
    public void refreshReferenceMessageWithParams(RefreshReferenceMessageParams params, final IRefreshReferenceMessageCallback callback) throws RemoteException {
        final long jElapsedRealtime = SystemClock.elapsedRealtime();
        final String currentMethodName = StatsDataManager.getInstance().getCurrentMethodName(getClass(), new Object() { // from class: io.rong.imlib.LibHandlerStub.383
        }.getClass().getEnclosingMethod());
        this.mClient.refreshReferenceMessageWithParams(params, new IRefreshReferenceMessageCallback.Stub() { // from class: io.rong.imlib.LibHandlerStub.384
            @Override // io.rong.imlib.IRefreshReferenceMessageCallback
            public void onLocalMessageBlock(List<MessageResult> msgList) throws RemoteException {
                IRefreshReferenceMessageCallback iRefreshReferenceMessageCallback = callback;
                if (iRefreshReferenceMessageCallback != null) {
                    iRefreshReferenceMessageCallback.onLocalMessageBlock(msgList);
                }
                StatsDataManager.getInstance().recordMethodCall(false, currentMethodName + "_local", (int) (SystemClock.elapsedRealtime() - jElapsedRealtime));
            }

            @Override // io.rong.imlib.IRefreshReferenceMessageCallback
            public void onRemoteMessageBlock(List<MessageResult> msgList) throws RemoteException {
                IRefreshReferenceMessageCallback iRefreshReferenceMessageCallback = callback;
                if (iRefreshReferenceMessageCallback != null) {
                    iRefreshReferenceMessageCallback.onRemoteMessageBlock(msgList);
                }
                StatsDataManager.getInstance().recordMethodCall(false, currentMethodName + "_remote", (int) (SystemClock.elapsedRealtime() - jElapsedRealtime));
            }

            @Override // io.rong.imlib.IRefreshReferenceMessageCallback
            public void onError(int errorCode) throws RemoteException {
                IRefreshReferenceMessageCallback iRefreshReferenceMessageCallback = callback;
                if (iRefreshReferenceMessageCallback != null) {
                    iRefreshReferenceMessageCallback.onError(errorCode);
                }
                StatsDataManager.getInstance().recordMethodCall(false, currentMethodName + "_error", (int) (SystemClock.elapsedRealtime() - jElapsedRealtime));
            }
        });
    }

    @Override // io.rong.imlib.IHandler
    public void saveEditedMessageDraft(EditedMessageDraft draft, ConversationIdentifier identifier, IOperationCallback callback) throws RemoteException {
        this.mClient.saveEditedMessageDraft(draft, identifier, new DefaultOperationCallback(callback, SystemClock.elapsedRealtime(), StatsDataManager.getInstance().getCurrentMethodName(getClass(), new Object() { // from class: io.rong.imlib.LibHandlerStub.385
        }.getClass().getEnclosingMethod())));
    }

    @Override // io.rong.imlib.IHandler
    public void getEditedMessageDraft(ConversationIdentifier identifier, final IResultCallback callback) throws RemoteException {
        final long jElapsedRealtime = SystemClock.elapsedRealtime();
        final String currentMethodName = StatsDataManager.getInstance().getCurrentMethodName(getClass(), new Object() { // from class: io.rong.imlib.LibHandlerStub.386
        }.getClass().getEnclosingMethod());
        this.mClient.getEditedMessageDraft(identifier, new IResultCallback.Stub() { // from class: io.rong.imlib.LibHandlerStub.387
            @Override // io.rong.imlib.IResultCallback
            public void onComplete(RemoteModelWrap model) throws RemoteException {
                IResultCallback iResultCallback = callback;
                if (iResultCallback != null) {
                    iResultCallback.onComplete(model);
                }
                StatsDataManager.getInstance().recordMethodCall(true, currentMethodName, (int) (SystemClock.elapsedRealtime() - jElapsedRealtime));
            }

            @Override // io.rong.imlib.IResultCallback
            public void onFailure(int coreErrorCode) throws RemoteException {
                IResultCallback iResultCallback = callback;
                if (iResultCallback != null) {
                    iResultCallback.onFailure(coreErrorCode);
                }
                StatsDataManager.getInstance().recordMethodCall(false, currentMethodName, (int) (SystemClock.elapsedRealtime() - jElapsedRealtime));
            }
        });
    }

    @Override // io.rong.imlib.IHandler
    public void clearEditedMessageDraft(ConversationIdentifier identifier, IOperationCallback callback) throws RemoteException {
        this.mClient.clearEditedMessageDraft(identifier, new DefaultOperationCallback(callback, SystemClock.elapsedRealtime(), StatsDataManager.getInstance().getCurrentMethodName(getClass(), new Object() { // from class: io.rong.imlib.LibHandlerStub.388
        }.getClass().getEnclosingMethod())));
    }

    @Override // io.rong.imlib.IHandler
    public void setMessageModifiedListener(IMessageModifiedListener listener) {
        if (listener != null) {
            this.mClient.setMessageModifiedListener(listener);
        }
    }
}
