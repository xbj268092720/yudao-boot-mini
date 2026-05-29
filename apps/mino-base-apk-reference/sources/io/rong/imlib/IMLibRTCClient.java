package io.rong.imlib;

import android.text.TextUtils;
import io.rong.common.fwlog.FwLog;
import io.rong.common.rlog.RLog;
import io.rong.imlib.INavigationObserver;
import io.rong.imlib.IRTCHeartbeatListener;
import io.rong.imlib.IRTCHeartbeatListenerEx;
import io.rong.imlib.IRTCRoomEventListener;
import io.rong.imlib.IRTCSignalingCallback;
import io.rong.imlib.IRongCoreCallback;
import io.rong.imlib.IRongCoreEnum;
import io.rong.imlib.IRongCoreRTCCallback;
import io.rong.imlib.ISendMessageCallback;
import io.rong.imlib.ISolveServerHostsCallBack;
import io.rong.imlib.common.ExecutorFactory;
import io.rong.imlib.ipc.IpcCallbackProxy;
import io.rong.imlib.model.Conversation;
import io.rong.imlib.model.Message;
import io.rong.imlib.model.MessageContent;
import io.rong.imlib.model.RTCStatusDate;
import io.rong.imlib.model.RTCUser;
import io.rong.imlib.model.SendMessageOption;
import io.rong.imlib.navigation.NavigationObserver;
import io.rong.imlib.typingmessage.TypingMessageManager;
import io.rong.imlib.typingmessage.TypingStatusMessage;
import io.rong.message.ReadReceiptMessage;
import java.lang.reflect.InvocationTargetException;
import java.lang.reflect.Method;
import java.util.HashMap;
import java.util.List;
import java.util.concurrent.CopyOnWriteArrayList;

/* loaded from: classes2.dex */
public class IMLibRTCClient {
    private static final int DEFAULT_SIGNALING_TIMEOUT = 30;
    private static final String TAG = "IMLibRTCClient";
    private IRTCHeartbeatListenerEx.Stub heartbeatListener;
    private IHandler mLibHandler;
    private List<Integer> mRTCSignalingRequestIds;
    private IRTCRoomEventListener.Stub roomEventListener;

    public interface RTCRoomActionListener {
        void onError(String rtcRoomID, IRongCoreEnum.CoreErrorCode code);

        void onExited(String rtcRoomID);

        void onJoined(String rtcRoomID, List<RTCUser> rtcUsers);

        void onJoining(String rtcRoomID);
    }

    public static void setRtcRoomActionListener(RTCRoomActionListener roomActionListener) {
    }

    public void AnswerRTCLiveInvitation(final String roomId, final int answer, final String anchorId, final String peerRoomId, final String sessionId, final String content, final String key, final String value, IRongCoreCallback.OperationCallback callback) {
    }

    public void CancelRTCLiveInvitation(final String roomId, final String anchorId, final String peerRoomId, final String inviteInfo, final String sessionId, IRongCoreCallback.OperationCallback callback) {
    }

    public void HangupRTCLiveInvitation(final String roomId, final String peerRoomId, final String sessionId, final String content, final String[] keys, IRongCoreCallback.OperationCallback callback) {
    }

    public void SendRTCLiveInvitation(final String roomId, final String anchorId, final String peerRoomId, final String inviteInfo, final String sessionId, final int timeout, IRongCoreCallback.OperationCallback callback) {
    }

    public void exitRTCRoom(final String roomId, IRongCoreCallback.OperationCallback callback) {
    }

    public void getRTCConfig(final String model, final String osVersion, final long timestamp, final String sdkVersion, final IRongCoreRTCCallback.IRTCConfigCallback callback) {
    }

    public void getRTCToken(final String roomId, final int roomType, final int mediaType, final IRongCoreCallback.ResultCallback<String> resultCallback) {
    }

    public void getRTCUserData(final String roomId, final int order, IRongCoreRTCCallback.IRTCDataCallback callback) {
    }

    public void getRTCUserData(final String roomId, final List<String> userIds, IRongCoreRTCCallback.IRTCDataCallback callback) {
    }

    public void getRTCUsers(final String roomId, final int order, IRongCoreRTCCallback.IRTCDataCallback callback) {
    }

    public void joinRTCRoomAndGetData(final String roomId, final int roomType, final int broadcastType, final String key, final String value, IRongCoreRTCCallback.IRTCJoinRoomCallbackEx<Object[]> callback) {
    }

    public void joinRTCRoomAndGetData(final String roomId, final IRongCoreRTCCallback.IRTCJoinRoomCallback callback) {
    }

    public void rtcDeleteInnerData(final String roomId, final int type, final String[] keys, final String objectName, final String content, final IRongCoreCallback.OperationCallback callback) {
    }

    public void rtcDeleteOuterData(final String roomId, final int type, final String[] keys, final String objectName, final String content, final IRongCoreCallback.OperationCallback callback) {
    }

    public void rtcGetInnerData(final String roomId, final int type, final String[] keys, IRongCoreRTCCallback.IRtcIODataCallback callback) {
    }

    public void rtcGetOuterData(final String roomId, final int type, final String[] keys, IRongCoreRTCCallback.IRtcIODataCallback callback) {
    }

    public void rtcPutInnerDatum(final String roomId, final int type, final String key, final String value, final String objectName, final String content, IRongCoreCallback.OperationCallback callback) {
    }

    public void rtcPutOuterDatum(final String roomId, final int type, final String key, final String value, final String objectName, final String content, final IRongCoreCallback.OperationCallback callback) {
    }

    public void rtcSetUserResource(final String roomId, final RTCStatusDate[] kv, final String objectName, final RTCStatusDate[] content, final IRongCoreCallback.OperationCallback callback) {
    }

    public void sendRTCPing(final String roomId, IRongCoreCallback.OperationCallback callback) {
    }

    public void setRTCUserData(final String id, final int type, final HashMap data, final String objectName, final String content, IRongCoreCallback.OperationCallback callback) {
    }

    public void setRTCUserState(final String roomId, final String state, IRongCoreCallback.OperationCallback callback) {
    }

    public void setUseRTCOnly(final IRongCoreCallback.ResultCallback<Boolean> callback) {
    }

    private IMLibRTCClient() {
        this.mRTCSignalingRequestIds = new CopyOnWriteArrayList();
    }

    private static class SingletonHolder {
        static IMLibRTCClient sInstance = new IMLibRTCClient();

        private SingletonHolder() {
        }
    }

    public static IMLibRTCClient getInstance() {
        return SingletonHolder.sInstance;
    }

    public void OnServiceConnected(IHandler mLibHandler) {
        this.mLibHandler = mLibHandler;
        ExecutorFactory.getInstance().getWorkExecutor().execute(new Runnable() { // from class: io.rong.imlib.IMLibRTCClient.1
            @Override // java.lang.Runnable
            public void run() {
                try {
                    IHandler iHandler = IMLibRTCClient.this.mLibHandler;
                    if (iHandler != null) {
                        if (IMLibRTCClient.this.heartbeatListener != null) {
                            iHandler.SetRTCHeartbeatListener(IMLibRTCClient.this.heartbeatListener);
                        }
                        if (IMLibRTCClient.this.roomEventListener != null) {
                            iHandler.SetRTCRoomEventListener(IMLibRTCClient.this.roomEventListener);
                            return;
                        }
                        return;
                    }
                    RLog.d(IMLibRTCClient.TAG, "SetRTCHeartbeatListener. mLibHandler == null");
                } catch (Exception e) {
                    RLog.e(IMLibRTCClient.TAG, e.toString());
                }
            }
        });
    }

    public void OnServiceDisconnected() {
        this.mLibHandler = null;
    }

    public void addNavigationObserver(final NavigationObserver navigationObserver) {
        ExecutorFactory.getInstance().getWorkExecutor().execute(new Runnable() { // from class: io.rong.imlib.IMLibRTCClient.2
            @Override // java.lang.Runnable
            public void run() {
                try {
                    if (IMLibRTCClient.this.mLibHandler != null) {
                        IMLibRTCClient.this.mLibHandler.addNaviObserver(new INavigationObserver.Stub() { // from class: io.rong.imlib.IMLibRTCClient.2.1
                            @Override // io.rong.imlib.INavigationObserver
                            public void onSuccess(String userId) {
                                if (navigationObserver != null) {
                                    navigationObserver.onSuccess(userId);
                                }
                            }

                            @Override // io.rong.imlib.INavigationObserver
                            public void onUpdate(String reason) {
                                if (navigationObserver != null) {
                                    navigationObserver.onUpdate(reason);
                                }
                            }

                            @Override // io.rong.imlib.INavigationObserver
                            public void onError(String userId, int errorCode) {
                                if (navigationObserver != null) {
                                    navigationObserver.onError(userId, errorCode);
                                }
                            }
                        });
                    } else {
                        RLog.e(IMLibRTCClient.TAG, "IPC disconnected.");
                    }
                } catch (Exception e) {
                    RLog.e(IMLibRTCClient.TAG, e.toString());
                }
            }
        });
    }

    public String getVoIPInfo() {
        try {
            if (this.mLibHandler == null) {
                RLog.e(TAG, "IPC disconnected.");
            }
            IHandler iHandler = this.mLibHandler;
            return iHandler == null ? "" : iHandler.getVoIPCallInfo();
        } catch (Exception e) {
            RLog.e(TAG, e.toString());
            return null;
        }
    }

    public void requestNav(String appKey, String token, boolean notify, String reason) {
        try {
            IHandler iHandler = this.mLibHandler;
            if (iHandler == null) {
                RLog.e(TAG, "requestNav IPC disconnected.");
            } else {
                iHandler.requestNav(appKey, token, notify, IRongCoreEnum.ConnectReason.RTC_FORCE_REFRESH_NAVI.value);
            }
        } catch (Exception e) {
            RLog.e(TAG, e.toString());
        }
    }

    public String getNavJWT() {
        try {
            IHandler iHandler = this.mLibHandler;
            if (iHandler == null) {
                RLog.e(TAG, "getNavJWT IPC disconnected.");
                return "";
            }
            return iHandler.getNavPreferenceValue("jwt");
        } catch (Exception e) {
            RLog.e(TAG, e.toString());
            return "";
        }
    }

    public String getNavPreferenceValue(String navPreferenceKey) {
        if (TextUtils.isEmpty(navPreferenceKey)) {
            return "";
        }
        try {
            IHandler iHandler = this.mLibHandler;
            if (iHandler == null) {
                RLog.e(TAG, "getNavPreferenceValue IPC disconnected.");
                return "";
            }
            return iHandler.getNavPreferenceValue(navPreferenceKey);
        } catch (Exception e) {
            RLog.e(TAG, "getNavPreferenceValue.e : " + e.toString());
            return "";
        }
    }

    @Deprecated
    public void getRTCConfig(final String model, final String osVersion, final long timestamp, final IRongCoreRTCCallback.IRTCConfigCallback callback) {
        RLog.w(TAG, "getRTCConfig has already Deprecated");
    }

    /* JADX INFO: Access modifiers changed from: private */
    public void runOnUiThread(Runnable runnable) {
        ExecutorFactory.getInstance().getMainHandler().post(runnable);
    }

    public void solveServerHosts(String host, final IRongCoreCallback.ResultCallback<List<String>> callback) {
        boolean zIsDnsEnabled;
        IHandler iHandler = this.mLibHandler;
        if (iHandler == null) {
            if (callback != null) {
                callback.onFail(IRongCoreEnum.CoreErrorCode.IPC_DISCONNECT);
                return;
            }
            return;
        }
        try {
            zIsDnsEnabled = iHandler.isDnsEnabled();
        } catch (Exception e) {
            RLog.e(TAG, "isDnsEnabled", e);
            zIsDnsEnabled = false;
        }
        if (!zIsDnsEnabled) {
            if (callback != null) {
                callback.onFail(IRongCoreEnum.CoreErrorCode.RC_OPERATION_NOT_SUPPORT);
            }
        } else {
            try {
                this.mLibHandler.solveServerHosts(host, new ISolveServerHostsCallBack.Stub() { // from class: io.rong.imlib.IMLibRTCClient.3
                    @Override // io.rong.imlib.ISolveServerHostsCallBack
                    public void onSuccess(List<String> hosts) {
                        callback.onSuccess(hosts);
                    }

                    @Override // io.rong.imlib.ISolveServerHostsCallBack
                    public void onFailed(int code) {
                        callback.onFail(code);
                    }
                });
            } catch (Exception e2) {
                RLog.e(TAG, "sloveServerHosts", e2);
            }
        }
    }

    public void sendRTCDirectMessage(String targetId, MessageContent content, final String[] userIds, final String pushContent, final String pushData, final SendMessageOption option, final boolean isFilterBlackList, final IRongCoreCallback.ISendMessageCallback callback) {
        Message messageObtain = Message.obtain(targetId, Conversation.ConversationType.RTC_ROOM, content);
        if (messageObtain.getConversationType() == null) {
            RLog.e(TAG, "sendDirectionalMessage : conversation type can't be null!");
            if (callback != null) {
                callback.onError(messageObtain, IRongCoreEnum.CoreErrorCode.RC_INVALID_PARAMETER_CONVERSATION_TYPE);
                return;
            }
            return;
        }
        if (TextUtils.isEmpty(targetId)) {
            RLog.e(TAG, "sendDirectionalMessage : targetId can't be null!");
            if (callback != null) {
                callback.onError(messageObtain, IRongCoreEnum.CoreErrorCode.RC_INVALID_PARAMETER_TARGET_ID);
                return;
            }
            return;
        }
        if (content == null) {
            RLog.e(TAG, "sendDirectionalMessage : content can't be null!");
            if (callback != null) {
                callback.onError(messageObtain, IRongCoreEnum.CoreErrorCode.RC_INVALID_PARAMETER_MESSAGE_CONTENT);
                return;
            }
            return;
        }
        if (RongCoreClientImpl.getInstanceForInterior().getMessageTagInfo(content) == null) {
            RLog.e(TAG, "sendDirectionalMessage, custom message has no annotation information。");
            if (callback != null) {
                callback.onError(messageObtain, IRongCoreEnum.CoreErrorCode.RC_INVALID_PARAMETER_MSG_TAG);
                return;
            }
            return;
        }
        if (TypingMessageManager.getInstance().isShowMessageTyping() && !(content instanceof TypingStatusMessage) && !(content instanceof ReadReceiptMessage)) {
            TypingMessageManager.getInstance().setTypingEnd(messageObtain.getConversationType(), messageObtain.getTargetId(), messageObtain.getChannelId());
        }
        ExecutorFactory.getInstance().getWorkExecutor().execute(new AnonymousClass4(new IpcCallbackProxy(callback), messageObtain, pushContent, pushData, userIds, option, isFilterBlackList));
    }

    /* renamed from: io.rong.imlib.IMLibRTCClient$4, reason: invalid class name */
    class AnonymousClass4 implements Runnable {
        final /* synthetic */ IpcCallbackProxy val$ipcCallbackProxy;
        final /* synthetic */ boolean val$isFilterBlackList;
        final /* synthetic */ Message val$message;
        final /* synthetic */ SendMessageOption val$option;
        final /* synthetic */ String val$pushContent;
        final /* synthetic */ String val$pushData;
        final /* synthetic */ String[] val$userIds;

        AnonymousClass4(final IpcCallbackProxy val$ipcCallbackProxy, final Message val$message, final String val$pushContent, final String val$pushData, final String[] val$userIds, final SendMessageOption val$option, final boolean val$isFilterBlackList) {
            this.val$ipcCallbackProxy = val$ipcCallbackProxy;
            this.val$message = val$message;
            this.val$pushContent = val$pushContent;
            this.val$pushData = val$pushData;
            this.val$userIds = val$userIds;
            this.val$option = val$option;
            this.val$isFilterBlackList = val$isFilterBlackList;
        }

        @Override // java.lang.Runnable
        public void run() {
            if (IMLibRTCClient.this.mLibHandler == null) {
                IMLibRTCClient.this.runOnUiThread(new Runnable() { // from class: io.rong.imlib.IMLibRTCClient.4.1
                    @Override // java.lang.Runnable
                    public void run() {
                        if (AnonymousClass4.this.val$ipcCallbackProxy == null || AnonymousClass4.this.val$ipcCallbackProxy.callback == 0) {
                            return;
                        }
                        ((IRongCoreCallback.ISendMessageCallback) AnonymousClass4.this.val$ipcCallbackProxy.callback).onError(AnonymousClass4.this.val$message, IRongCoreEnum.CoreErrorCode.IPC_DISCONNECT);
                        AnonymousClass4.this.val$ipcCallbackProxy.callback = null;
                    }
                });
                return;
            }
            try {
                IMLibRTCClient.this.mLibHandler.sendRTCDirectionalMessage(this.val$message, this.val$pushContent, this.val$pushData, this.val$userIds, this.val$option, this.val$isFilterBlackList, new ISendMessageCallback.Stub() { // from class: io.rong.imlib.IMLibRTCClient.4.2
                    @Override // io.rong.imlib.ISendMessageCallback
                    public void onAttached(final Message msg) {
                        if (AnonymousClass4.this.val$ipcCallbackProxy.callback != 0) {
                            IMLibRTCClient.this.runOnUiThread(new Runnable() { // from class: io.rong.imlib.IMLibRTCClient.4.2.1
                                @Override // java.lang.Runnable
                                public void run() {
                                    ((IRongCoreCallback.ISendMessageCallback) AnonymousClass4.this.val$ipcCallbackProxy.callback).onAttached(msg);
                                }
                            });
                        }
                    }

                    @Override // io.rong.imlib.ISendMessageCallback
                    public void onSuccess(final Message msg) {
                        if (AnonymousClass4.this.val$ipcCallbackProxy.callback != 0) {
                            IMLibRTCClient.this.runOnUiThread(new Runnable() { // from class: io.rong.imlib.IMLibRTCClient.4.2.2
                                @Override // java.lang.Runnable
                                public void run() {
                                    ((IRongCoreCallback.ISendMessageCallback) AnonymousClass4.this.val$ipcCallbackProxy.callback).onSuccess(msg);
                                    AnonymousClass4.this.val$ipcCallbackProxy.callback = null;
                                }
                            });
                        }
                    }

                    @Override // io.rong.imlib.ISendMessageCallback
                    public void onError(final Message msg, final int errorCode) {
                        if (AnonymousClass4.this.val$ipcCallbackProxy.callback != 0) {
                            IMLibRTCClient.this.runOnUiThread(new Runnable() { // from class: io.rong.imlib.IMLibRTCClient.4.2.3
                                @Override // java.lang.Runnable
                                public void run() {
                                    ((IRongCoreCallback.ISendMessageCallback) AnonymousClass4.this.val$ipcCallbackProxy.callback).onError(msg, IRongCoreEnum.CoreErrorCode.valueOf(errorCode));
                                    AnonymousClass4.this.val$ipcCallbackProxy.callback = null;
                                }
                            });
                        }
                    }
                });
            } catch (Exception e) {
                RLog.e(IMLibRTCClient.TAG, "sendDirectionalMessage exception : ", e);
            }
        }
    }

    public void SetRTCHeartbeatListener(final IRTCHeartbeatListener.Stub listener) {
        ExecutorFactory.getInstance().getWorkExecutor().execute(new Runnable() { // from class: io.rong.imlib.IMLibRTCClient.5
            @Override // java.lang.Runnable
            public void run() {
                try {
                    if (IMLibRTCClient.this.mLibHandler == null) {
                        RLog.d(IMLibRTCClient.TAG, "SetRTCHeartbeatListener. mLibHandler == null");
                        return;
                    }
                    IMLibRTCClient.this.heartbeatListener = new IRTCHeartbeatListenerEx.Stub() { // from class: io.rong.imlib.IMLibRTCClient.5.1
                        @Override // io.rong.imlib.IRTCHeartbeatListenerEx
                        public void OnRTCHeartbeat(int code, String roomId) {
                        }

                        @Override // io.rong.imlib.IRTCHeartbeatListenerEx
                        public void OnRTCHeartbeatSend(String roomId, int id) {
                        }

                        @Override // io.rong.imlib.IRTCHeartbeatListenerEx
                        public void OnRTCHeartbeatWithSeqId(int code, String roomId, int seqId, long version) {
                            if (listener != null) {
                                try {
                                    listener.OnRTCHeartbeat(code, roomId);
                                } catch (Exception e) {
                                    RLog.e(IMLibRTCClient.TAG, e.toString());
                                }
                            }
                        }
                    };
                    IMLibRTCClient.this.mLibHandler.SetRTCHeartbeatListener(IMLibRTCClient.this.heartbeatListener);
                } catch (Exception e) {
                    RLog.e(IMLibRTCClient.TAG, e.toString());
                }
            }
        });
    }

    public void SetRTCHeartbeatListenerEx(final Object listenObject) {
        ExecutorFactory.getInstance().getWorkExecutor().execute(new Runnable() { // from class: io.rong.imlib.IMLibRTCClient.6
            @Override // java.lang.Runnable
            public void run() {
                try {
                    if (IMLibRTCClient.this.mLibHandler == null) {
                        RLog.d(IMLibRTCClient.TAG, "SetRTCHeartbeatListenerEx. mLibHandler == null");
                        return;
                    }
                    IMLibRTCClient.this.heartbeatListener = new IRTCHeartbeatListenerEx.Stub() { // from class: io.rong.imlib.IMLibRTCClient.6.1
                        @Override // io.rong.imlib.IRTCHeartbeatListenerEx
                        public void OnRTCHeartbeat(int code, String roomId) {
                        }

                        @Override // io.rong.imlib.IRTCHeartbeatListenerEx
                        public void OnRTCHeartbeatSend(String roomId, int id) throws IllegalAccessException, NoSuchMethodException, SecurityException, IllegalArgumentException, InvocationTargetException {
                            try {
                                Method declaredMethod = listenObject.getClass().getDeclaredMethod("OnRTCHeartbeatSend", String.class, Integer.TYPE);
                                if (declaredMethod != null) {
                                    declaredMethod.invoke(listenObject, roomId, Integer.valueOf(id));
                                }
                            } catch (IllegalAccessException | NoSuchMethodException | InvocationTargetException e) {
                                e.printStackTrace();
                            }
                        }

                        @Override // io.rong.imlib.IRTCHeartbeatListenerEx
                        public void OnRTCHeartbeatWithSeqId(int code, String roomId, int seqId, long version) throws IllegalAccessException, NoSuchMethodException, SecurityException, IllegalArgumentException, InvocationTargetException {
                            try {
                                Method declaredMethod = listenObject.getClass().getDeclaredMethod("OnRTCHeartbeatWithSeqId", Integer.TYPE, String.class, Integer.TYPE, Long.TYPE);
                                if (declaredMethod != null) {
                                    declaredMethod.invoke(listenObject, Integer.valueOf(code), roomId, Integer.valueOf(seqId), Long.valueOf(version));
                                }
                            } catch (IllegalAccessException | NoSuchMethodException | InvocationTargetException e) {
                                e.printStackTrace();
                            }
                        }
                    };
                    IMLibRTCClient.this.mLibHandler.SetRTCHeartbeatListener(IMLibRTCClient.this.heartbeatListener);
                } catch (Exception e) {
                    RLog.e(IMLibRTCClient.TAG, e.toString());
                }
            }
        });
    }

    public void SendRTCHeartbeat(final String[] roomId, final int timeout) {
        ExecutorFactory.getInstance().getWorkExecutor().execute(new Runnable() { // from class: io.rong.imlib.IMLibRTCClient.7
            @Override // java.lang.Runnable
            public void run() {
                try {
                    if (IMLibRTCClient.this.mLibHandler != null) {
                        IMLibRTCClient.this.mLibHandler.SendRTCHeartbeat(roomId, timeout);
                    } else {
                        RLog.d(IMLibRTCClient.TAG, "SendRTCHeartbeat. mLibHandler == null");
                    }
                } catch (Exception e) {
                    RLog.e(IMLibRTCClient.TAG, e.toString());
                }
            }
        });
    }

    public void RTCSignalingByDefaultTimeout(final String roomId, final String signalingName, final boolean isQuery, final byte[] pbBuffer, final IRongCoreCallback.ResultCallback<byte[]> resultCallback) {
        RTCSignaling(roomId, signalingName, isQuery, pbBuffer, 30, resultCallback);
    }

    private static abstract class SendRTCSignalingCallback extends IRTCSignalingCallback.Stub {
        protected Integer requestId;

        private SendRTCSignalingCallback() {
            this.requestId = null;
        }

        public void setRequestId(Integer requestId) {
            this.requestId = requestId;
        }
    }

    public void RTCSignaling(final String roomId, final String signalingName, final boolean isQuery, final byte[] pbBuffer, final int timeout, final IRongCoreCallback.ResultCallback<byte[]> resultCallback) {
        final IpcCallbackProxy ipcCallbackProxy = new IpcCallbackProxy(resultCallback);
        ExecutorFactory.getInstance().getWorkExecutor().execute(new Runnable() { // from class: io.rong.imlib.IMLibRTCClient.8
            /* JADX WARN: Multi-variable type inference failed */
            @Override // java.lang.Runnable
            public void run() {
                try {
                    if (IMLibRTCClient.this.mLibHandler == null) {
                        FwLog.write(2, 1, "L-RTCSignaling-E", "code|desc", Integer.valueOf(IRongCoreEnum.CoreErrorCode.IPC_DISCONNECT.getValue()), "IM LibHandler is Null");
                        if (ipcCallbackProxy.callback != 0) {
                            ((IRongCoreCallback.ResultCallback) ipcCallbackProxy.callback).onFail(IRongCoreEnum.CoreErrorCode.IPC_DISCONNECT);
                            ipcCallbackProxy.callback = null;
                            return;
                        }
                        return;
                    }
                    SendRTCSignalingCallback sendRTCSignalingCallback = new SendRTCSignalingCallback() { // from class: io.rong.imlib.IMLibRTCClient.8.1
                        /* JADX WARN: Multi-variable type inference failed */
                        @Override // io.rong.imlib.IRTCSignalingCallback
                        public void OnSuccess(byte[] buffer) {
                            FwLog.write(4, 1, FwLog.LogTag.A_RTCSIGNALING_R.getTag(), "roomId", roomId);
                            if (ipcCallbackProxy.callback != 0) {
                                ((IRongCoreCallback.ResultCallback) ipcCallbackProxy.callback).onSuccess(buffer);
                                ipcCallbackProxy.callback = null;
                            }
                            if (this.requestId != null) {
                                IMLibRTCClient.this.mRTCSignalingRequestIds.remove(this.requestId);
                            }
                        }

                        /* JADX WARN: Multi-variable type inference failed */
                        @Override // io.rong.imlib.IRTCSignalingCallback
                        public void OnError(int code) {
                            FwLog.write(2, 1, FwLog.LogTag.A_RTCSIGNALING_R.getTag(), "roomId|error", roomId, Integer.valueOf(code));
                            if (ipcCallbackProxy.callback != 0) {
                                ((IRongCoreCallback.ResultCallback) ipcCallbackProxy.callback).onFail(IRongCoreEnum.CoreErrorCode.valueOf(code));
                                ipcCallbackProxy.callback = null;
                            }
                            if (this.requestId != null) {
                                IMLibRTCClient.this.mRTCSignalingRequestIds.remove(this.requestId);
                            }
                        }
                    };
                    int iSendRTCSignaling = IMLibRTCClient.this.mLibHandler.SendRTCSignaling(roomId, signalingName, isQuery, pbBuffer, timeout, sendRTCSignalingCallback);
                    sendRTCSignalingCallback.setRequestId(Integer.valueOf(iSendRTCSignaling));
                    IMLibRTCClient.this.mRTCSignalingRequestIds.add(Integer.valueOf(iSendRTCSignaling));
                } catch (Exception e) {
                    RLog.e(IMLibRTCClient.TAG, "RTCSignaling", e);
                }
            }
        });
    }

    public void CancelRTCSignaling() {
        ExecutorFactory.getInstance().getWorkExecutor().getQueue().clear();
        if (this.mRTCSignalingRequestIds.isEmpty()) {
            return;
        }
        ExecutorFactory.getInstance().getWorkExecutor().execute(new Runnable() { // from class: io.rong.imlib.IMLibRTCClient.9
            @Override // java.lang.Runnable
            public void run() {
                try {
                    if (IMLibRTCClient.this.mLibHandler == null) {
                        return;
                    }
                    Integer[] numArr = (Integer[]) IMLibRTCClient.this.mRTCSignalingRequestIds.toArray(new Integer[0]);
                    int length = numArr.length;
                    int[] iArr = new int[length];
                    for (int i = 0; i < length; i++) {
                        iArr[i] = numArr[i].intValue();
                    }
                    RLog.i(IMLibRTCClient.TAG, "CancelRTCSignaling result = > " + IMLibRTCClient.this.mLibHandler.CancelRTCSignaling(iArr));
                    IMLibRTCClient.this.mRTCSignalingRequestIds.clear();
                } catch (Exception e) {
                    RLog.e(IMLibRTCClient.TAG, "CancelRTCSignaling", e);
                }
            }
        });
    }

    public void SetRTCRoomEventListener(final IRTCRoomEventListener.Stub listener) {
        this.roomEventListener = listener;
        ExecutorFactory.getInstance().getWorkExecutor().execute(new Runnable() { // from class: io.rong.imlib.IMLibRTCClient.10
            @Override // java.lang.Runnable
            public void run() {
                try {
                    if (IMLibRTCClient.this.mLibHandler != null) {
                        IMLibRTCClient.this.mLibHandler.SetRTCRoomEventListener(listener);
                    } else {
                        RLog.d(IMLibRTCClient.TAG, "SetRTCRoomEventListener. mLibHandler == null");
                    }
                } catch (Exception e) {
                    RLog.e(IMLibRTCClient.TAG, e.toString());
                }
            }
        });
    }

    public boolean isGzipEnabled() {
        try {
            IHandler iHandler = this.mLibHandler;
            if (iHandler == null) {
                RLog.d(TAG, "isGzipEnabled. mLibHandler == null");
                return false;
            }
            return iHandler.isGzipEnabled();
        } catch (Exception e) {
            RLog.e(TAG, e.toString());
            return false;
        }
    }
}
