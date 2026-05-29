package io.rong.imlib.chatroom.base;

import android.os.RemoteException;
import android.text.TextUtils;
import androidx.media3.exoplayer.ExoPlayer;
import io.rong.common.SystemUtils;
import io.rong.common.fwlog.FwLog;
import io.rong.common.rlog.RLog;
import io.rong.common.utils.StringUtils;
import io.rong.imlib.IChatRoomEventListener;
import io.rong.imlib.IChatRoomHistoryMessageCallback;
import io.rong.imlib.IDataByBatchListener;
import io.rong.imlib.IOperationCallback;
import io.rong.imlib.IProgressResultCallback;
import io.rong.imlib.IResultCallback;
import io.rong.imlib.IRongCoreCallback;
import io.rong.imlib.IRongCoreEnum;
import io.rong.imlib.IRongCoreListener;
import io.rong.imlib.ISetChatRoomKVCallbackListener;
import io.rong.imlib.IStringCallback;
import io.rong.imlib.KVStatusDataByBatchListener;
import io.rong.imlib.RongCoreClient;
import io.rong.imlib.RongCoreClientImpl;
import io.rong.imlib.chatroom.base.RongChatRoomClient;
import io.rong.imlib.common.ExecutorFactory;
import io.rong.imlib.ipc.IpcCallbackProxy;
import io.rong.imlib.model.ChatRoomConfig;
import io.rong.imlib.model.ChatRoomInfo;
import io.rong.imlib.model.ChatRoomReceiveMessageConfig;
import io.rong.imlib.model.ChatroomKVChangeInfo;
import io.rong.imlib.model.JoinChatRoomResponse;
import io.rong.imlib.model.RemoteModelWrap;
import io.rong.imlib.model.RongListWrap;
import java.util.ArrayList;
import java.util.Arrays;
import java.util.HashMap;
import java.util.Iterator;
import java.util.LinkedHashMap;
import java.util.List;
import java.util.Map;
import java.util.Timer;
import java.util.TimerTask;
import java.util.concurrent.ConcurrentHashMap;
import java.util.concurrent.CopyOnWriteArrayList;
import java.util.concurrent.ThreadPoolExecutor;
import java.util.concurrent.atomic.AtomicReference;

/* loaded from: classes2.dex */
public class RongChatRoomClientImpl extends RongChatRoomClient {
    private static final int CHAT_ROOM_ID_LENGTH_LIMIT = 64;
    private static final int KEY_LENGTH_LIMIT = 128;
    private static final int KV_MAX_NUMBER_LIMIT = 10;
    private static final int NOTIFICATION_LENGTH_LIMIT = 2048;
    private static final String REG_KEY = "^[A-Za-z0-9+_=-]+$";
    private static final String TAG = "RongChatRoomClient";
    private static final int VALUE_LENGTH_LIMIT = 4096;
    private static RongChatRoomClient.ChatRoomAdvancedActionListener sChatRoomAdvancedActionListener;
    private static RongChatRoomClient.ChatRoomMemberActionListener sChatRoomMemberActionListener;
    private ChatRoomConfig chatRoomConfig;
    private final ConcurrentHashMap<String, ChatRoomCacheRunnable> mChatRoomCache;
    private final ConcurrentHashMap<String, Integer> mJoinChatRoomErrorCache;
    private RongChatRoomClient.KVFilter mKVFilter;
    private final ConcurrentHashMap<String, ChatRoomCacheRunnable> mRetryCRCache;
    private Timer timer;
    private static List<RongChatRoomClient.ChatRoomAdvancedActionListener> sChatRoomAdvancedActionListenerList = new CopyOnWriteArrayList();
    private static List<RongChatRoomClient.ChatRoomNotifyEventListener> sChatRoomNotifyEventListenerList = new CopyOnWriteArrayList();
    private static final AtomicReference<RongChatRoomClient.ChatRoomActionListener> sChatRoomActionListener = new AtomicReference<>();
    private static final List<RongChatRoomClient.KVStatusListener> sKVStatusListeners = new CopyOnWriteArrayList();
    private static RongChatRoomClient.ChatRoomAdvancedActionListener sChatRoomAdvancedActionListenerProxy = new RongChatRoomClient.ChatRoomAdvancedActionListener() { // from class: io.rong.imlib.chatroom.base.RongChatRoomClientImpl.1
        @Override // io.rong.imlib.chatroom.base.RongChatRoomClient.ChatRoomAdvancedActionListener
        public void onJoining(String chatRoomId) {
            if (RongChatRoomClientImpl.sChatRoomAdvancedActionListener != null) {
                RongChatRoomClientImpl.sChatRoomAdvancedActionListener.onJoining(chatRoomId);
            }
            Iterator it = RongChatRoomClientImpl.sChatRoomAdvancedActionListenerList.iterator();
            while (it.hasNext()) {
                ((RongChatRoomClient.ChatRoomAdvancedActionListener) it.next()).onJoining(chatRoomId);
            }
        }

        @Override // io.rong.imlib.chatroom.base.RongChatRoomClient.ChatRoomAdvancedActionListener
        public void onJoined(String chatRoomId) {
            if (RongChatRoomClientImpl.sChatRoomAdvancedActionListener != null) {
                RongChatRoomClientImpl.sChatRoomAdvancedActionListener.onJoined(chatRoomId);
            }
            Iterator it = RongChatRoomClientImpl.sChatRoomAdvancedActionListenerList.iterator();
            while (it.hasNext()) {
                ((RongChatRoomClient.ChatRoomAdvancedActionListener) it.next()).onJoined(chatRoomId);
            }
        }

        @Override // io.rong.imlib.chatroom.base.RongChatRoomClient.ChatRoomAdvancedActionListener
        public void onJoined(String chatRoomId, JoinChatRoomResponse joinChatRoomResponse) {
            if (RongChatRoomClientImpl.sChatRoomAdvancedActionListener != null) {
                RongChatRoomClientImpl.sChatRoomAdvancedActionListener.onJoined(chatRoomId, joinChatRoomResponse);
            }
            Iterator it = RongChatRoomClientImpl.sChatRoomAdvancedActionListenerList.iterator();
            while (it.hasNext()) {
                ((RongChatRoomClient.ChatRoomAdvancedActionListener) it.next()).onJoined(chatRoomId, joinChatRoomResponse);
            }
        }

        @Override // io.rong.imlib.chatroom.base.RongChatRoomClient.ChatRoomAdvancedActionListener
        public void onReset(String chatRoomId) {
            if (RongChatRoomClientImpl.sChatRoomAdvancedActionListener != null) {
                RongChatRoomClientImpl.sChatRoomAdvancedActionListener.onReset(chatRoomId);
            }
            Iterator it = RongChatRoomClientImpl.sChatRoomAdvancedActionListenerList.iterator();
            while (it.hasNext()) {
                ((RongChatRoomClient.ChatRoomAdvancedActionListener) it.next()).onReset(chatRoomId);
            }
        }

        @Override // io.rong.imlib.chatroom.base.RongChatRoomClient.ChatRoomAdvancedActionListener
        public void onQuited(String chatRoomId) {
            if (RongChatRoomClientImpl.sChatRoomAdvancedActionListener != null) {
                RongChatRoomClientImpl.sChatRoomAdvancedActionListener.onQuited(chatRoomId);
            }
            Iterator it = RongChatRoomClientImpl.sChatRoomAdvancedActionListenerList.iterator();
            while (it.hasNext()) {
                ((RongChatRoomClient.ChatRoomAdvancedActionListener) it.next()).onQuited(chatRoomId);
            }
        }

        @Override // io.rong.imlib.chatroom.base.RongChatRoomClient.ChatRoomAdvancedActionListener
        public void onDestroyed(String chatRoomId, IRongCoreEnum.ChatRoomDestroyType type) {
            if (RongChatRoomClientImpl.sChatRoomAdvancedActionListener != null) {
                RongChatRoomClientImpl.sChatRoomAdvancedActionListener.onDestroyed(chatRoomId, type);
            }
            Iterator it = RongChatRoomClientImpl.sChatRoomAdvancedActionListenerList.iterator();
            while (it.hasNext()) {
                ((RongChatRoomClient.ChatRoomAdvancedActionListener) it.next()).onDestroyed(chatRoomId, type);
            }
        }

        @Override // io.rong.imlib.chatroom.base.RongChatRoomClient.ChatRoomAdvancedActionListener
        public void onError(String chatRoomId, IRongCoreEnum.CoreErrorCode code) {
            if (RongChatRoomClientImpl.sChatRoomAdvancedActionListener != null) {
                RongChatRoomClientImpl.sChatRoomAdvancedActionListener.onError(chatRoomId, code);
            }
            Iterator it = RongChatRoomClientImpl.sChatRoomAdvancedActionListenerList.iterator();
            while (it.hasNext()) {
                ((RongChatRoomClient.ChatRoomAdvancedActionListener) it.next()).onError(chatRoomId, code);
            }
        }
    };

    private RongChatRoomClientImpl() {
        this.chatRoomConfig = new ChatRoomConfig();
        this.mRetryCRCache = new ConcurrentHashMap<>();
        this.mChatRoomCache = new ConcurrentHashMap<>();
        this.mJoinChatRoomErrorCache = new ConcurrentHashMap<>();
    }

    static RongChatRoomClientImpl getInstanceForInterior() {
        return SingletonHolder.sInstance;
    }

    static void setChatRoomActionListenerForInterior(RongChatRoomClient.ChatRoomActionListener listener) {
        sChatRoomActionListener.set(listener);
    }

    static void setChatRoomAdvancedActionListenerForInterior(final RongChatRoomClient.ChatRoomAdvancedActionListener listener) {
        sChatRoomAdvancedActionListener = listener;
    }

    static RongChatRoomClient.ChatRoomMemberActionListener getChatRoomMemberListenerForInterior() {
        return sChatRoomMemberActionListener;
    }

    static void setChatRoomMemberListenerForInterior(RongChatRoomClient.ChatRoomMemberActionListener listener) {
        sChatRoomMemberActionListener = listener;
    }

    public static void addChatRoomAdvanceActionListenerForInterior(RongChatRoomClient.ChatRoomAdvancedActionListener listener) {
        sChatRoomAdvancedActionListenerList.add(listener);
    }

    public static void removeChatRoomAdvanceActionListenerForInterior(RongChatRoomClient.ChatRoomAdvancedActionListener listener) {
        sChatRoomAdvancedActionListenerList.remove(listener);
    }

    public static void addChatRoomNotifyEventListenerForInterior(final RongChatRoomClient.ChatRoomNotifyEventListener listener) {
        if (listener == null) {
            return;
        }
        sChatRoomNotifyEventListenerList.add(listener);
    }

    public static List<RongChatRoomClient.ChatRoomNotifyEventListener> getAllChatRoomNotifyEventListenerForInterior() {
        return sChatRoomNotifyEventListenerList;
    }

    public static void removeChatRoomNotifyEventListenerForInterior(final RongChatRoomClient.ChatRoomNotifyEventListener listener) {
        if (listener == null) {
            return;
        }
        sChatRoomNotifyEventListenerList.remove(listener);
    }

    void init() {
        initReceiver();
    }

    private void initReceiver() {
        ExecutorFactory.getInstance().getWorkExecutor().execute(new Runnable() { // from class: io.rong.imlib.chatroom.base.RongChatRoomClientImpl.2
            @Override // java.lang.Runnable
            public void run() {
                try {
                    ChatRoomHelper.getInstance().setKvStatusListener(new KVStatusDataByBatchListener.Stub() { // from class: io.rong.imlib.chatroom.base.RongChatRoomClientImpl.2.1
                        final Map<String, String> resultChange = new HashMap();
                        final Map<String, String> resultRemove = new HashMap();
                        final Map<String, String> finalResultMap = new HashMap();

                        @Override // io.rong.imlib.KVStatusDataByBatchListener
                        public void onDataSync(String roomId) throws RemoteException {
                            RLog.i(RongChatRoomClientImpl.TAG, "onChatRoomKVStatusSync roomId =" + roomId);
                            Iterator it = RongChatRoomClientImpl.sKVStatusListeners.iterator();
                            while (it.hasNext()) {
                                ((RongChatRoomClient.KVStatusListener) it.next()).onChatRoomKVSync(roomId);
                            }
                            if (RongChatRoomClientImpl.this.mKVFilter != null) {
                                RongChatRoomClientImpl.this.mKVFilter.onKVSync(roomId);
                            }
                        }

                        @Override // io.rong.imlib.KVStatusDataByBatchListener
                        public void onProgressDataChange(Map data) throws RemoteException {
                            this.resultChange.putAll(data);
                        }

                        @Override // io.rong.imlib.KVStatusDataByBatchListener
                        public void onCompleteDataChange(String roomId) throws RemoteException {
                            RLog.i(RongChatRoomClientImpl.TAG, "onCompleteDataChange roomId =" + roomId + " size" + this.resultChange.size());
                            HashMap map = new HashMap();
                            if (RongChatRoomClientImpl.this.mKVFilter != null) {
                                Map<String, String> mapFilterKVUpdateMap = RongChatRoomClientImpl.this.mKVFilter.filterKVUpdateMap(roomId, this.resultChange);
                                if (mapFilterKVUpdateMap != null) {
                                    map.putAll(mapFilterKVUpdateMap);
                                    this.finalResultMap.putAll(mapFilterKVUpdateMap);
                                }
                            } else {
                                map.putAll(this.resultChange);
                            }
                            if (map.size() > 0) {
                                Iterator it = RongChatRoomClientImpl.sKVStatusListeners.iterator();
                                while (it.hasNext()) {
                                    ((RongChatRoomClient.KVStatusListener) it.next()).onChatRoomKVUpdate(roomId, map);
                                }
                            }
                            this.resultChange.clear();
                        }

                        @Override // io.rong.imlib.KVStatusDataByBatchListener
                        public void onProgressDataRemove(Map data) throws RemoteException {
                            this.resultRemove.putAll(data);
                        }

                        @Override // io.rong.imlib.KVStatusDataByBatchListener
                        public void onCompleteDataRemove(String roomId) throws RemoteException {
                            RLog.i(RongChatRoomClientImpl.TAG, "onCompleteDataRemove roomId =" + roomId + " size" + this.resultRemove.size());
                            HashMap map = new HashMap();
                            if (RongChatRoomClientImpl.this.mKVFilter != null) {
                                Map<String, String> mapFilterKVRemoveMap = RongChatRoomClientImpl.this.mKVFilter.filterKVRemoveMap(roomId, this.resultRemove);
                                if (mapFilterKVRemoveMap != null) {
                                    map.putAll(mapFilterKVRemoveMap);
                                    this.finalResultMap.putAll(mapFilterKVRemoveMap);
                                }
                            } else {
                                map.putAll(this.resultRemove);
                            }
                            if (map.size() > 0) {
                                Iterator it = RongChatRoomClientImpl.sKVStatusListeners.iterator();
                                while (it.hasNext()) {
                                    ((RongChatRoomClient.KVStatusListener) it.next()).onChatRoomKVRemove(roomId, map);
                                }
                            }
                            this.resultRemove.clear();
                        }

                        @Override // io.rong.imlib.KVStatusDataByBatchListener
                        public void onChatRoomKVChanged(String roomId, ChatroomKVChangeInfo[] changeInfos) throws RemoteException {
                            RLog.i(RongChatRoomClientImpl.TAG, "onChatRoomKVChanged roomId =" + roomId + " size" + changeInfos.length);
                            if (changeInfos == null || changeInfos.length == 0) {
                                return;
                            }
                            if (RongChatRoomClientImpl.this.mKVFilter != null) {
                                changeInfos = RongChatRoomClientImpl.this.retainMatchingStatus(changeInfos, this.finalResultMap);
                            } else {
                                this.finalResultMap.clear();
                            }
                            for (RongChatRoomClient.KVStatusListener kVStatusListener : RongChatRoomClientImpl.sKVStatusListeners) {
                                if (kVStatusListener instanceof RongChatRoomClient.KVStatusExListener) {
                                    ((RongChatRoomClient.KVStatusExListener) kVStatusListener).onChatRoomKVChange(roomId, changeInfos);
                                }
                            }
                        }
                    });
                } catch (Exception e) {
                    RLog.e(RongChatRoomClientImpl.TAG, "set setKvStatusListener exception:" + e.toString());
                }
                try {
                    ChatRoomHelper.getInstance().setChatRoomEventListener(new IChatRoomEventListener.Stub() { // from class: io.rong.imlib.chatroom.base.RongChatRoomClientImpl.2.2
                        @Override // io.rong.imlib.IChatRoomEventListener
                        public void onDestroyed(String roomId, int type) {
                            RLog.i(RongChatRoomClientImpl.TAG, "setChatRoomEventListener：roomId=" + roomId + " type=" + type);
                            if (RongChatRoomClientImpl.sChatRoomAdvancedActionListenerProxy != null) {
                                RongChatRoomClientImpl.sChatRoomAdvancedActionListenerProxy.onDestroyed(roomId, IRongCoreEnum.ChatRoomDestroyType.valueOf(type));
                            }
                        }
                    });
                } catch (Exception e2) {
                    RLog.e(RongChatRoomClientImpl.TAG, MethodKey.METHOD_SET_CHAT_ROOM_EVENT_LISTENER, e2);
                }
            }
        });
    }

    @Override // io.rong.imlib.chatroom.base.RongChatRoomClient
    public void setCheckChatRoomDuplicateMessage(final boolean enableCheck) {
        FwLog.write(4, 0, FwLog.LogTag.A_CHECK_CHATROOM_DUPLICATE_MSG_S.getTag(), "enable", Boolean.valueOf(enableCheck));
        ExecutorFactory.getInstance().getWorkExecutor().execute(new Runnable() { // from class: io.rong.imlib.chatroom.base.RongChatRoomClientImpl.3
            @Override // java.lang.Runnable
            public void run() {
                try {
                    ChatRoomHelper.getInstance().setCheckChatRoomDuplicateMessage(enableCheck);
                } catch (RemoteException e) {
                    RLog.e(RongChatRoomClientImpl.TAG, MethodKey.METHOD_SET_CHECK_CHAT_ROOM_DUPLICATE_MESSAGE, e);
                }
            }
        });
    }

    @Override // io.rong.imlib.chatroom.base.RongChatRoomClient
    public void joinChatRoom(String chatRoomId, int defMessageCount, IRongCoreCallback.OperationCallback callback) {
        joinChatRoom(chatRoomId, defMessageCount, null, callback);
    }

    public ChatroomKVChangeInfo[] retainMatchingStatus(ChatroomKVChangeInfo[] statusArray, Map<String, String> filterMap) {
        if (statusArray == null || statusArray.length == 0) {
            return statusArray;
        }
        if (filterMap == null) {
            return new ChatroomKVChangeInfo[0];
        }
        int i = 0;
        for (int i2 = 0; i2 < statusArray.length; i2++) {
            ChatroomKVChangeInfo chatroomKVChangeInfo = statusArray[i2];
            if (chatroomKVChangeInfo.getKey() != null && filterMap.containsKey(chatroomKVChangeInfo.getKey())) {
                statusArray[i] = statusArray[i2];
                i++;
            }
        }
        return i < statusArray.length ? (ChatroomKVChangeInfo[]) Arrays.copyOf(statusArray, i) : statusArray;
    }

    @Override // io.rong.imlib.chatroom.base.RongChatRoomClient
    @Deprecated
    public void joinChatRoom(final String chatRoomId, final int defMessageCount, final String extra, final IRongCoreCallback.OperationCallback callback) {
        FwLog.write(4, 0, FwLog.LogTag.A_JOIN_CHATROOM_T.getTag(), "room_id|existed|count|extra", chatRoomId, false, Integer.valueOf(defMessageCount), extra);
        if (ChatRoomParamsVerify.checkInvalid(ChatRoomParamsVerify.checkInit(), callback)) {
            return;
        }
        IRongCoreEnum.CoreErrorCode coreErrorCodeErrorCodeForChatRoomId = errorCodeForChatRoomId(chatRoomId);
        if (!IRongCoreEnum.CoreErrorCode.SUCCESS.equals(coreErrorCodeErrorCodeForChatRoomId)) {
            if (IRongCoreEnum.CoreErrorCode.APP_NOT_CONNECT.equals(coreErrorCodeErrorCodeForChatRoomId)) {
                RLog.e(TAG, "joinChatRoom without connect!");
            }
            FwLog.write(2, 0, FwLog.LogTag.A_JOIN_CHATROOM_R.getTag(), "code|room_id", Integer.valueOf(coreErrorCodeErrorCodeForChatRoomId.code), chatRoomId);
            if (callback != null) {
                callback.onError(coreErrorCodeErrorCodeForChatRoomId);
                return;
            }
            return;
        }
        if (ChatRoomParamsVerify.checkInvalid(ChatRoomParamsVerify.checkConnection(), callback)) {
            return;
        }
        final IpcCallbackProxy ipcCallbackProxy = new IpcCallbackProxy(callback);
        ExecutorFactory.getInstance().getWorkExecutor().execute(new Runnable() { // from class: io.rong.imlib.chatroom.base.RongChatRoomClientImpl.4
            @Override // java.lang.Runnable
            public void run() {
                RongChatRoomClient.ChatRoomActionListener chatRoomActionListener = (RongChatRoomClient.ChatRoomActionListener) RongChatRoomClientImpl.sChatRoomActionListener.get();
                if (chatRoomActionListener != null) {
                    chatRoomActionListener.onJoining(chatRoomId);
                }
                if (RongChatRoomClientImpl.sChatRoomAdvancedActionListenerProxy != null) {
                    RongChatRoomClientImpl.sChatRoomAdvancedActionListenerProxy.onJoining(chatRoomId);
                }
                try {
                    if (RongChatRoomClient.chatRoomConfig().shouldClearMessagesAndKVWhenJoin() && !RongChatRoomClientImpl.this.mChatRoomCache.containsKey(chatRoomId)) {
                        ChatRoomHelper.getInstance().clearChatRoomMessagesAndKV(chatRoomId);
                    }
                    ChatRoomHelper.getInstance().joinChatRoom(chatRoomId, defMessageCount, extra, RongChatRoomClientImpl.this.new JoinChatRoomCallback(ipcCallbackProxy, chatRoomId, defMessageCount, ChatRoomHelper.getInstance().getJoinMultiChatRoomEnable(), false, false, RongChatRoomClient.JoinMode.COMMON.getValue(), extra), RongChatRoomClient.JoinMode.COMMON.getValue());
                } catch (Exception e) {
                    FwLog.write(2, 0, FwLog.LogTag.A_JOIN_CHATROOM_R.getTag(), "code|room_id|stacks", Integer.valueOf(IRongCoreEnum.CoreErrorCode.IPC_DISCONNECT.getValue()), chatRoomId, FwLog.stackToString(e));
                    callback.onFail(IRongCoreEnum.CoreErrorCode.IPC_DISCONNECT);
                    if (chatRoomActionListener != null) {
                        chatRoomActionListener.onError(chatRoomId, IRongCoreEnum.CoreErrorCode.IPC_DISCONNECT);
                    }
                    if (RongChatRoomClientImpl.sChatRoomAdvancedActionListenerProxy != null) {
                        RongChatRoomClientImpl.sChatRoomAdvancedActionListenerProxy.onError(chatRoomId, IRongCoreEnum.CoreErrorCode.IPC_DISCONNECT);
                    }
                }
            }
        });
    }

    private void joinChatRoomWithJoinMode(final String chatRoomId, final int defMessageCount, final IRongCoreCallback.OperationCallback callback, final RongChatRoomClient.JoinMode joinMode) {
        FwLog.write(4, 0, FwLog.LogTag.A_JOIN_CHATROOM_T.getTag(), "room_id|existed|count", chatRoomId, false, Integer.valueOf(defMessageCount));
        IRongCoreEnum.CoreErrorCode coreErrorCodeErrorCodeForChatRoomId = errorCodeForChatRoomId(chatRoomId);
        if (!IRongCoreEnum.CoreErrorCode.SUCCESS.equals(coreErrorCodeErrorCodeForChatRoomId)) {
            if (IRongCoreEnum.CoreErrorCode.APP_NOT_CONNECT.equals(coreErrorCodeErrorCodeForChatRoomId)) {
                RLog.e(TAG, "joinChatRoom without connect!");
            }
            FwLog.write(2, 0, FwLog.LogTag.A_JOIN_CHATROOM_R.getTag(), "code|room_id", Integer.valueOf(coreErrorCodeErrorCodeForChatRoomId.code), chatRoomId);
            if (callback != null) {
                callback.onError(coreErrorCodeErrorCodeForChatRoomId);
                return;
            }
            return;
        }
        if (joinMode == null) {
            RLog.e(TAG, "joinChatRoomWithJoinMode joinMode is null!");
            FwLog.write(2, 0, FwLog.LogTag.A_JOIN_CHATROOM_R.getTag(), "code|room_id", Integer.valueOf(IRongCoreEnum.CoreErrorCode.INVALID_PARAMETER_JOIN_MODE.code), chatRoomId);
            if (callback != null) {
                callback.onError(IRongCoreEnum.CoreErrorCode.INVALID_PARAMETER_JOIN_MODE);
                return;
            }
            return;
        }
        final IpcCallbackProxy ipcCallbackProxy = new IpcCallbackProxy(callback);
        ExecutorFactory.getInstance().getWorkExecutor().execute(new Runnable() { // from class: io.rong.imlib.chatroom.base.RongChatRoomClientImpl.5
            /* JADX WARN: Multi-variable type inference failed */
            @Override // java.lang.Runnable
            public void run() {
                RongChatRoomClient.ChatRoomActionListener chatRoomActionListener = (RongChatRoomClient.ChatRoomActionListener) RongChatRoomClientImpl.sChatRoomActionListener.get();
                if (chatRoomActionListener != null) {
                    chatRoomActionListener.onJoining(chatRoomId);
                }
                if (RongChatRoomClientImpl.sChatRoomAdvancedActionListenerProxy != null) {
                    RongChatRoomClientImpl.sChatRoomAdvancedActionListenerProxy.onJoining(chatRoomId);
                }
                try {
                    ChatRoomHelper.getInstance().joinChatRoom(chatRoomId, defMessageCount, null, RongChatRoomClientImpl.this.new JoinChatRoomCallback(ipcCallbackProxy, chatRoomId, defMessageCount, ChatRoomHelper.getInstance().getJoinMultiChatRoomEnable(), false, false, joinMode.getValue(), null), joinMode.getValue());
                } catch (Exception e) {
                    FwLog.write(2, 0, FwLog.LogTag.A_JOIN_CHATROOM_R.getTag(), "code|room_id|stacks", Integer.valueOf(IRongCoreEnum.CoreErrorCode.IPC_DISCONNECT.getValue()), chatRoomId, FwLog.stackToString(e));
                    IRongCoreCallback.OperationCallback operationCallback = (IRongCoreCallback.OperationCallback) ipcCallbackProxy.callback;
                    if (operationCallback != null) {
                        operationCallback.onFail(IRongCoreEnum.CoreErrorCode.IPC_DISCONNECT);
                        ipcCallbackProxy.callback = null;
                    }
                    if (chatRoomActionListener != null) {
                        chatRoomActionListener.onError(chatRoomId, IRongCoreEnum.CoreErrorCode.IPC_DISCONNECT);
                    }
                    if (RongChatRoomClientImpl.sChatRoomAdvancedActionListenerProxy != null) {
                        RongChatRoomClientImpl.sChatRoomAdvancedActionListenerProxy.onError(chatRoomId, IRongCoreEnum.CoreErrorCode.IPC_DISCONNECT);
                    }
                }
            }
        });
    }

    @Override // io.rong.imlib.chatroom.base.RongChatRoomClient
    public void joinExistChatRoom(String chatRoomId, int defMessageCount, IRongCoreCallback.ResultCallback<JoinChatRoomResponse> callback) {
        joinExistChatRoom(chatRoomId, defMessageCount, null, callback);
    }

    @Override // io.rong.imlib.chatroom.base.RongChatRoomClient
    @Deprecated
    public void joinExistChatRoom(final String chatRoomId, final int defMessageCount, final IRongCoreCallback.OperationCallback callback) {
        joinExistChatRoom(chatRoomId, defMessageCount, new IRongCoreCallback.ResultCallback<JoinChatRoomResponse>() { // from class: io.rong.imlib.chatroom.base.RongChatRoomClientImpl.6
            @Override // io.rong.imlib.IRongCoreCallback.ResultCallback
            public void onSuccess(JoinChatRoomResponse joinChatRoomResponse) {
                IRongCoreCallback.OperationCallback operationCallback = callback;
                if (operationCallback != null) {
                    operationCallback.onSuccess();
                }
            }

            @Override // io.rong.imlib.IRongCoreCallback.ResultCallback
            public void onError(IRongCoreEnum.CoreErrorCode e) {
                IRongCoreCallback.OperationCallback operationCallback = callback;
                if (operationCallback != null) {
                    operationCallback.onError(e);
                }
            }
        });
    }

    @Override // io.rong.imlib.chatroom.base.RongChatRoomClient
    public void joinExistChatRoom(final String chatRoomId, final int defMessageCount, final String extra, IRongCoreCallback.ResultCallback<JoinChatRoomResponse> callback) {
        FwLog.write(4, 0, FwLog.LogTag.A_JOIN_CHATROOM_T.getTag(), "room_id|existed|count|extra", chatRoomId, true, Integer.valueOf(defMessageCount), extra);
        if (ChatRoomParamsVerify.checkInvalid(ChatRoomParamsVerify.checkInit(), callback)) {
            return;
        }
        IRongCoreEnum.CoreErrorCode coreErrorCodeErrorCodeForChatRoomId = errorCodeForChatRoomId(chatRoomId);
        if (!IRongCoreEnum.CoreErrorCode.SUCCESS.equals(coreErrorCodeErrorCodeForChatRoomId)) {
            FwLog.write(2, 0, FwLog.LogTag.A_JOIN_CHATROOM_R.getTag(), "code|room_id", Integer.valueOf(coreErrorCodeErrorCodeForChatRoomId.code), chatRoomId);
            RLog.e(TAG, "id is null");
            if (callback != null) {
                callback.onError(coreErrorCodeErrorCodeForChatRoomId);
                return;
            }
            return;
        }
        if (ChatRoomParamsVerify.checkInvalid(ChatRoomParamsVerify.checkConnection(), callback)) {
            return;
        }
        final IpcCallbackProxy ipcCallbackProxy = new IpcCallbackProxy(callback);
        ExecutorFactory.getInstance().getWorkExecutor().execute(new Runnable() { // from class: io.rong.imlib.chatroom.base.RongChatRoomClientImpl.7
            @Override // java.lang.Runnable
            public void run() {
                boolean joinMultiChatRoomEnable;
                try {
                    joinMultiChatRoomEnable = ChatRoomHelper.getInstance().getJoinMultiChatRoomEnable();
                } catch (RemoteException e) {
                    e.printStackTrace();
                    joinMultiChatRoomEnable = false;
                }
                JoinChatRoomCallback joinChatRoomCallback = RongChatRoomClientImpl.this.new JoinChatRoomCallback(ipcCallbackProxy, chatRoomId, defMessageCount, joinMultiChatRoomEnable, true, false, RongChatRoomClient.JoinMode.COMMON.getValue(), extra);
                RongChatRoomClient.ChatRoomActionListener chatRoomActionListener = (RongChatRoomClient.ChatRoomActionListener) RongChatRoomClientImpl.sChatRoomActionListener.get();
                if (chatRoomActionListener != null) {
                    chatRoomActionListener.onJoining(chatRoomId);
                }
                if (RongChatRoomClientImpl.sChatRoomAdvancedActionListenerProxy != null) {
                    RongChatRoomClientImpl.sChatRoomAdvancedActionListenerProxy.onJoining(chatRoomId);
                }
                try {
                    if (RongChatRoomClient.chatRoomConfig().shouldClearMessagesAndKVWhenJoin() && !RongChatRoomClientImpl.this.mChatRoomCache.containsKey(chatRoomId)) {
                        ChatRoomHelper.getInstance().clearChatRoomMessagesAndKV(chatRoomId);
                    }
                    ChatRoomHelper.getInstance().joinExistChatRoom(chatRoomId, defMessageCount, extra, RongChatRoomClientImpl.this.new JoinChatRoomCallback(ipcCallbackProxy, chatRoomId, defMessageCount, joinMultiChatRoomEnable, true, false, RongChatRoomClient.JoinMode.COMMON.getValue(), extra), false, RongChatRoomClient.JoinMode.COMMON.getValue());
                } catch (Exception e2) {
                    FwLog.write(2, 0, FwLog.LogTag.A_JOIN_CHATROOM_R.getTag(), "code|room_id|stacks", Integer.valueOf(IRongCoreEnum.CoreErrorCode.IPC_DISCONNECT.getValue()), chatRoomId, FwLog.stackToString(e2));
                    RLog.e(RongChatRoomClientImpl.TAG, MethodKey.METHOD_JOIN_EXIST_CHAT_ROOM, e2);
                    joinChatRoomCallback.onFailure(IRongCoreEnum.CoreErrorCode.IPC_DISCONNECT.getValue());
                }
            }
        });
    }

    private IRongCoreEnum.CoreErrorCode errorCodeForChatRoomId(String chatRoomId) {
        if (!isValidRoomId(chatRoomId)) {
            return IRongCoreEnum.CoreErrorCode.RC_INVALID_PARAMETER_TARGET_ID;
        }
        if (TextUtils.isEmpty(((RongCoreClientImpl) RongCoreClient.getInstance()).getToken())) {
            return IRongCoreEnum.CoreErrorCode.APP_NOT_CONNECT;
        }
        return IRongCoreEnum.CoreErrorCode.SUCCESS;
    }

    private IRongCoreEnum.CoreErrorCode errorCodeForCheckKey(String key) {
        if (!checkKey(key)) {
            return IRongCoreEnum.CoreErrorCode.INVALID_PARAMETER_KEY;
        }
        return IRongCoreEnum.CoreErrorCode.SUCCESS;
    }

    @Override // io.rong.imlib.chatroom.base.RongChatRoomClient
    public void bindChatRoomWithRTCRoom(final String chatRoomId, final String RTCRoomId, IRongCoreCallback.OperationCallback callback) {
        FwLog.write(4, 0, FwLog.LogTag.A_BIND_CHATROOM_4_RTC_ROOM_T.getTag(), "room_id|rtc_room", chatRoomId, RTCRoomId);
        if (ChatRoomParamsVerify.checkInvalid(ChatRoomParamsVerify.checkInit(), callback)) {
            return;
        }
        IRongCoreEnum.CoreErrorCode coreErrorCodeErrorCodeForChatRoomId = errorCodeForChatRoomId(chatRoomId);
        if (!IRongCoreEnum.CoreErrorCode.SUCCESS.equals(coreErrorCodeErrorCodeForChatRoomId)) {
            FwLog.write(2, 0, FwLog.LogTag.A_BIND_CHATROOM_4_RTC_ROOM_R.getTag(), "room_id|rtc_room", chatRoomId, RTCRoomId);
            RLog.e(TAG, "id is null");
            if (callback != null) {
                callback.onError(coreErrorCodeErrorCodeForChatRoomId);
                return;
            }
            return;
        }
        if (TextUtils.isEmpty(RTCRoomId)) {
            FwLog.write(2, 0, FwLog.LogTag.A_BIND_CHATROOM_4_RTC_ROOM_R.getTag(), "room_id|rtc_room", chatRoomId, RTCRoomId);
            RLog.e(TAG, "RTCRoomId is null");
            if (callback != null) {
                callback.onError(IRongCoreEnum.CoreErrorCode.INVALID_PARAMETER_RTCROOMID);
                return;
            }
            return;
        }
        if (ChatRoomParamsVerify.checkInvalid(ChatRoomParamsVerify.checkConnection(), callback)) {
            return;
        }
        final IpcCallbackProxy ipcCallbackProxy = new IpcCallbackProxy(callback);
        ExecutorFactory.getInstance().getWorkExecutor().execute(new Runnable() { // from class: io.rong.imlib.chatroom.base.RongChatRoomClientImpl.8
            /* JADX WARN: Multi-variable type inference failed */
            @Override // java.lang.Runnable
            public void run() {
                try {
                    ChatRoomHelper.getInstance().bindChatRoomWithRTCRoom(chatRoomId, RTCRoomId, new MyBindResultCallback(chatRoomId, RTCRoomId, ipcCallbackProxy));
                } catch (RemoteException e) {
                    FwLog.write(2, 0, FwLog.LogTag.A_BIND_CHATROOM_4_RTC_ROOM_R.getTag(), "code|room_id|rtc_room|stacks", Integer.valueOf(IRongCoreEnum.CoreErrorCode.IPC_DISCONNECT.getValue()), chatRoomId, RTCRoomId, FwLog.stackToString(e));
                    RLog.e(RongChatRoomClientImpl.TAG, MethodKey.METHOD_JOIN_EXIST_CHAT_ROOM, e);
                    IRongCoreCallback.OperationCallback operationCallback = (IRongCoreCallback.OperationCallback) ipcCallbackProxy.callback;
                    if (operationCallback != null) {
                        operationCallback.onError(IRongCoreEnum.CoreErrorCode.IPC_DISCONNECT);
                        ipcCallbackProxy.callback = null;
                    }
                }
            }
        });
    }

    private void joinExistChatRoomWithJoinMode(final String chatRoomId, final int defMessageCount, final IRongCoreCallback.OperationCallback callback, final RongChatRoomClient.JoinMode joinMode) {
        FwLog.write(4, 0, FwLog.LogTag.A_JOIN_CHATROOM_T.getTag(), "room_id|existed|count", chatRoomId, true, Integer.valueOf(defMessageCount));
        IRongCoreEnum.CoreErrorCode coreErrorCodeErrorCodeForChatRoomId = errorCodeForChatRoomId(chatRoomId);
        if (IRongCoreEnum.CoreErrorCode.SUCCESS.equals(coreErrorCodeErrorCodeForChatRoomId)) {
            if (joinMode == null) {
                RLog.e(TAG, "joinExistChatRoomWithJoinMode joinMode is null!");
                FwLog.write(2, 0, FwLog.LogTag.A_JOIN_CHATROOM_R.getTag(), "code|room_id", Integer.valueOf(IRongCoreEnum.CoreErrorCode.INVALID_PARAMETER_JOIN_MODE.code), chatRoomId);
                callback.onError(IRongCoreEnum.CoreErrorCode.INVALID_PARAMETER_JOIN_MODE);
                return;
            } else {
                final IpcCallbackProxy ipcCallbackProxy = new IpcCallbackProxy(callback);
                ExecutorFactory.getInstance().getWorkExecutor().execute(new Runnable() { // from class: io.rong.imlib.chatroom.base.RongChatRoomClientImpl.9
                    @Override // java.lang.Runnable
                    public void run() {
                        JoinChatRoomCallback joinChatRoomCallback = RongChatRoomClientImpl.this.new JoinChatRoomCallback(ipcCallbackProxy, chatRoomId, defMessageCount, false, true, false, joinMode.getValue(), null);
                        RongChatRoomClient.ChatRoomActionListener chatRoomActionListener = (RongChatRoomClient.ChatRoomActionListener) RongChatRoomClientImpl.sChatRoomActionListener.get();
                        if (chatRoomActionListener != null) {
                            chatRoomActionListener.onJoining(chatRoomId);
                        }
                        if (RongChatRoomClientImpl.sChatRoomAdvancedActionListenerProxy != null) {
                            RongChatRoomClientImpl.sChatRoomAdvancedActionListenerProxy.onJoining(chatRoomId);
                        }
                        try {
                            ChatRoomHelper.getInstance().joinExistChatRoom(chatRoomId, defMessageCount, null, RongChatRoomClientImpl.this.new JoinChatRoomCallback(ipcCallbackProxy, chatRoomId, defMessageCount, ChatRoomHelper.getInstance().getJoinMultiChatRoomEnable(), true, false, joinMode.getValue(), null), false, joinMode.getValue());
                        } catch (Exception e) {
                            FwLog.write(2, 0, FwLog.LogTag.A_JOIN_CHATROOM_R.getTag(), "code|room_id|stacks", Integer.valueOf(IRongCoreEnum.CoreErrorCode.IPC_DISCONNECT.getValue()), chatRoomId, FwLog.stackToString(e));
                            RLog.e(RongChatRoomClientImpl.TAG, MethodKey.METHOD_JOIN_EXIST_CHAT_ROOM, e);
                            joinChatRoomCallback.onFailure(IRongCoreEnum.CoreErrorCode.IPC_DISCONNECT.getValue());
                        }
                    }
                });
                return;
            }
        }
        if (IRongCoreEnum.CoreErrorCode.APP_NOT_CONNECT.equals(coreErrorCodeErrorCodeForChatRoomId)) {
            RLog.e(TAG, "joinExitChatRoom without connect!");
        }
        FwLog.write(2, 0, FwLog.LogTag.A_JOIN_CHATROOM_R.getTag(), "code|room_id", Integer.valueOf(coreErrorCodeErrorCodeForChatRoomId.code), chatRoomId);
        RLog.e(TAG, "id is null");
        if (callback != null) {
            callback.onError(coreErrorCodeErrorCodeForChatRoomId);
        }
    }

    @Override // io.rong.imlib.chatroom.base.RongChatRoomClient
    public void quitChatRoom(final String chatRoomId, final IRongCoreCallback.OperationCallback callback) {
        quitChatRoom(chatRoomId, "", callback);
    }

    @Override // io.rong.imlib.chatroom.base.RongChatRoomClient
    public void quitChatRoom(final String chatRoomId, final String extra, IRongCoreCallback.OperationCallback callback) {
        FwLog.write(4, 0, FwLog.LogTag.A_QUIT_CHATROOM_T.getTag(), "room_id", chatRoomId);
        IRongCoreEnum.CoreErrorCode coreErrorCodeErrorCodeForChatRoomId = errorCodeForChatRoomId(chatRoomId);
        if (!IRongCoreEnum.CoreErrorCode.SUCCESS.equals(coreErrorCodeErrorCodeForChatRoomId)) {
            FwLog.write(2, 0, FwLog.LogTag.A_QUIT_CHATROOM_R.getTag(), "code|room_id", Integer.valueOf(coreErrorCodeErrorCodeForChatRoomId.code), chatRoomId);
            RLog.e(TAG, "id is null!");
            if (callback != null) {
                callback.onError(coreErrorCodeErrorCodeForChatRoomId);
                return;
            }
            return;
        }
        final IpcCallbackProxy ipcCallbackProxy = new IpcCallbackProxy(callback);
        ExecutorFactory.getInstance().getWorkExecutor().execute(new Runnable() { // from class: io.rong.imlib.chatroom.base.RongChatRoomClientImpl.10
            /* JADX WARN: Multi-variable type inference failed */
            @Override // java.lang.Runnable
            public void run() {
                RongChatRoomClientImpl.this.mChatRoomCache.remove(chatRoomId);
                Runnable runnable = (Runnable) RongChatRoomClientImpl.this.mRetryCRCache.remove(chatRoomId);
                if (runnable != null) {
                    ExecutorFactory.getInstance().getWorkExecutor().remove(runnable);
                }
                RongChatRoomClient.ChatRoomActionListener chatRoomActionListener = (RongChatRoomClient.ChatRoomActionListener) RongChatRoomClientImpl.sChatRoomActionListener.get();
                if (chatRoomActionListener != null) {
                    chatRoomActionListener.onQuited(chatRoomId);
                }
                if (RongChatRoomClientImpl.sChatRoomAdvancedActionListenerProxy != null) {
                    RongChatRoomClientImpl.sChatRoomAdvancedActionListenerProxy.onQuited(chatRoomId);
                }
                try {
                    ChatRoomHelper.getInstance().quitChatRoom(chatRoomId, extra, new IRongCoreCallback.DefaultOperationCallback(ipcCallbackProxy) { // from class: io.rong.imlib.chatroom.base.RongChatRoomClientImpl.10.1
                        @Override // io.rong.imlib.IRongCoreCallback.DefaultOperationCallback, io.rong.imlib.IOperationCallback
                        public void onComplete() {
                            super.onComplete();
                            FwLog.write(4, 0, FwLog.LogTag.A_QUIT_CHATROOM_R.getTag(), "code|room_id", 0, chatRoomId);
                        }

                        @Override // io.rong.imlib.IRongCoreCallback.DefaultOperationCallback, io.rong.imlib.IOperationCallback
                        public void onFailure(int errorCode) {
                            super.onFailure(errorCode);
                            FwLog.write(2, 0, FwLog.LogTag.A_QUIT_CHATROOM_R.getTag(), "code|room_id", Integer.valueOf(errorCode), chatRoomId);
                        }
                    });
                } catch (Exception e) {
                    FwLog.write(2, 0, FwLog.LogTag.A_QUIT_CHATROOM_R.getTag(), "code|room_id|stacks", -1000, chatRoomId, FwLog.stackToString(e));
                    RLog.e(RongChatRoomClientImpl.TAG, MethodKey.METHOD_QUIT_CHAT_ROOM, e);
                    if (ipcCallbackProxy.callback != 0) {
                        ((IRongCoreCallback.OperationCallback) ipcCallbackProxy.callback).onFail(IRongCoreEnum.CoreErrorCode.IPC_DISCONNECT);
                        ipcCallbackProxy.callback = null;
                    }
                }
            }
        });
    }

    @Override // io.rong.imlib.chatroom.base.RongChatRoomClient
    public void forceRemoveChatRoomEntry(final String chatRoomId, final String key, final boolean sendNotification, final String notificationExtra, final IRongCoreCallback.OperationCallback callback) {
        FwLog.write(4, 0, FwLog.LogTag.A_FORCE_REMOVE_CHATROOM_KV_T.getTag(), "roomId|key|notify", chatRoomId, key, Boolean.valueOf(sendNotification));
        if (ChatRoomParamsVerify.checkInvalid(ChatRoomParamsVerify.checkInit(), callback)) {
            return;
        }
        IRongCoreEnum.CoreErrorCode coreErrorCodeErrorCodeForChatRoomId = errorCodeForChatRoomId(chatRoomId);
        if (!IRongCoreEnum.CoreErrorCode.SUCCESS.equals(coreErrorCodeErrorCodeForChatRoomId)) {
            if (IRongCoreEnum.CoreErrorCode.RC_INVALID_PARAMETER_TARGET_ID.equals(coreErrorCodeErrorCodeForChatRoomId)) {
                RLog.e(TAG, "forceRemoveChatRoomEntry chatRoomId is empty or illegal!");
            }
            FwLog.write(3, 0, FwLog.LogTag.A_FORCE_REMOVE_CHATROOM_KV_R.getTag(), "roomId|key|code", chatRoomId, key, Integer.valueOf(coreErrorCodeErrorCodeForChatRoomId.code));
            if (callback != null) {
                callback.onError(coreErrorCodeErrorCodeForChatRoomId);
                return;
            }
            return;
        }
        IRongCoreEnum.CoreErrorCode coreErrorCodeErrorCodeForCheckKey = errorCodeForCheckKey(key);
        if (!IRongCoreEnum.CoreErrorCode.SUCCESS.equals(coreErrorCodeErrorCodeForCheckKey)) {
            RLog.e(TAG, "forceRemoveChatRoomEntry key is empty or illegal!");
            if (callback != null) {
                callback.onError(coreErrorCodeErrorCodeForCheckKey);
            }
            FwLog.write(3, 0, FwLog.LogTag.A_FORCE_REMOVE_CHATROOM_KV_R.getTag(), "roomId|key|code", chatRoomId, key, Integer.valueOf(coreErrorCodeErrorCodeForCheckKey.code));
            return;
        }
        if (!TextUtils.isEmpty(notificationExtra) && notificationExtra.length() > 2048) {
            RLog.e(TAG, "The notificationExtra length limit is 2048.");
            if (callback != null) {
                callback.onError(IRongCoreEnum.CoreErrorCode.INVALID_PARAMETER_NOTIFICATION_EXTRA);
            }
            FwLog.write(3, 0, FwLog.LogTag.A_FORCE_REMOVE_CHATROOM_KV_R.getTag(), "roomId|key|notificationExtra|code", chatRoomId, key, Integer.valueOf(notificationExtra.length()), Integer.valueOf(IRongCoreEnum.CoreErrorCode.INVALID_PARAMETER_NOTIFICATION_EXTRA.code));
            return;
        }
        if (ChatRoomParamsVerify.checkInvalid(ChatRoomParamsVerify.checkConnection(), callback)) {
            return;
        }
        final IpcCallbackProxy ipcCallbackProxy = new IpcCallbackProxy(callback);
        ExecutorFactory.getInstance().getWorkExecutor().execute(new Runnable() { // from class: io.rong.imlib.chatroom.base.RongChatRoomClientImpl.11
            /* JADX WARN: Multi-variable type inference failed */
            @Override // java.lang.Runnable
            public void run() {
                try {
                    ChatRoomHelper.getInstance().deleteChatRoomEntry(key, null, chatRoomId, sendNotification, notificationExtra, false, true, new IOperationCallback.Stub() { // from class: io.rong.imlib.chatroom.base.RongChatRoomClientImpl.11.1
                        /* JADX WARN: Multi-variable type inference failed */
                        @Override // io.rong.imlib.IOperationCallback
                        public void onComplete() throws RemoteException {
                            if (ipcCallbackProxy.callback != 0) {
                                ((IRongCoreCallback.OperationCallback) ipcCallbackProxy.callback).onCallback();
                                ipcCallbackProxy.callback = null;
                            }
                            FwLog.write(4, 0, FwLog.LogTag.A_FORCE_REMOVE_CHATROOM_KV_R.getTag(), "roomId|key|code", chatRoomId, key, 0);
                        }

                        /* JADX WARN: Multi-variable type inference failed */
                        @Override // io.rong.imlib.IOperationCallback
                        public void onFailure(int coreErrorCode) throws RemoteException {
                            if (ipcCallbackProxy.callback != 0) {
                                ((IRongCoreCallback.OperationCallback) ipcCallbackProxy.callback).onFail(coreErrorCode);
                                ipcCallbackProxy.callback = null;
                            }
                            FwLog.write(3, 0, FwLog.LogTag.A_FORCE_REMOVE_CHATROOM_KV_R.getTag(), "roomId|key|code", chatRoomId, key, Integer.valueOf(coreErrorCode));
                        }
                    });
                } catch (Exception unused) {
                    if (ipcCallbackProxy.callback != 0) {
                        ((IRongCoreCallback.OperationCallback) ipcCallbackProxy.callback).onFail(IRongCoreEnum.CoreErrorCode.IPC_DISCONNECT);
                        ipcCallbackProxy.callback = null;
                    }
                    FwLog.write(3, 0, FwLog.LogTag.A_FORCE_REMOVE_CHATROOM_KV_R.getTag(), "roomId|key|code", chatRoomId, key, Integer.valueOf(IRongCoreEnum.CoreErrorCode.IPC_DISCONNECT.code));
                }
            }
        });
    }

    @Override // io.rong.imlib.chatroom.base.RongChatRoomClient
    public void forceSetChatRoomEntry(final String chatRoomId, final String key, final String value, final boolean sendNotification, final boolean autoDelete, final String notificationExtra, final IRongCoreCallback.OperationCallback callback) {
        FwLog.write(4, 0, FwLog.LogTag.A_FORCE_SET_CHATROOM_KV_T.getTag(), "roomId|key|value|notify|auto_del", chatRoomId, key, value, Boolean.valueOf(sendNotification), Boolean.valueOf(autoDelete));
        if (ChatRoomParamsVerify.checkInvalid(ChatRoomParamsVerify.checkInit(), callback)) {
            return;
        }
        IRongCoreEnum.CoreErrorCode coreErrorCodeErrorCodeForChatRoomId = errorCodeForChatRoomId(chatRoomId);
        if (!IRongCoreEnum.CoreErrorCode.SUCCESS.equals(coreErrorCodeErrorCodeForChatRoomId)) {
            RLog.e(TAG, "forceSetChatRoomEntry chatRoomId is empty or illegal!");
            FwLog.write(3, 0, FwLog.LogTag.A_FORCE_SET_CHATROOM_KV_R.getTag(), "roomId|key|code", chatRoomId, key, Integer.valueOf(coreErrorCodeErrorCodeForChatRoomId.code));
            if (callback != null) {
                callback.onError(coreErrorCodeErrorCodeForChatRoomId);
                return;
            }
            return;
        }
        IRongCoreEnum.CoreErrorCode coreErrorCodeErrorCodeForCheckKey = errorCodeForCheckKey(key);
        if (!IRongCoreEnum.CoreErrorCode.SUCCESS.equals(coreErrorCodeErrorCodeForCheckKey)) {
            RLog.e(TAG, "forceSetChatRoomEntry key is empty or illegal!");
            if (callback != null) {
                callback.onError(coreErrorCodeErrorCodeForCheckKey);
            }
            FwLog.write(3, 0, FwLog.LogTag.A_FORCE_SET_CHATROOM_KV_R.getTag(), "roomId|key|code", chatRoomId, key, Integer.valueOf(coreErrorCodeErrorCodeForCheckKey.code));
            return;
        }
        if (TextUtils.isEmpty(value) || value.length() > 4096) {
            RLog.e(TAG, "forceSetChatRoomEntry value is empty or illegal!");
            if (callback != null) {
                callback.onError(IRongCoreEnum.CoreErrorCode.INVALID_PARAMETER_VALUE);
            }
            FwLog.write(3, 0, FwLog.LogTag.A_FORCE_SET_CHATROOM_KV_R.getTag(), "roomId|key|code", chatRoomId, key, Integer.valueOf(IRongCoreEnum.CoreErrorCode.INVALID_PARAMETER_VALUE.code));
            return;
        }
        if (!TextUtils.isEmpty(notificationExtra) && notificationExtra.length() > 2048) {
            RLog.e(TAG, "The notificationExtra length limit is 2048.");
            if (callback != null) {
                callback.onError(IRongCoreEnum.CoreErrorCode.INVALID_PARAMETER_NOTIFICATION_EXTRA);
            }
            FwLog.write(3, 0, FwLog.LogTag.A_FORCE_SET_CHATROOM_KV_R.getTag(), "roomId|key|notificationExtra|code", chatRoomId, key, Integer.valueOf(notificationExtra.length()), Integer.valueOf(IRongCoreEnum.CoreErrorCode.INVALID_PARAMETER_NOTIFICATION_EXTRA.code));
            return;
        }
        if (ChatRoomParamsVerify.checkInvalid(ChatRoomParamsVerify.checkConnection(), callback)) {
            return;
        }
        final IpcCallbackProxy ipcCallbackProxy = new IpcCallbackProxy(callback);
        ExecutorFactory.getInstance().getWorkExecutor().execute(new Runnable() { // from class: io.rong.imlib.chatroom.base.RongChatRoomClientImpl.12
            /* JADX WARN: Multi-variable type inference failed */
            @Override // java.lang.Runnable
            public void run() {
                try {
                    ChatRoomHelper.getInstance().setChatRoomEntry(key, value, chatRoomId, sendNotification, notificationExtra, autoDelete, true, new IOperationCallback.Stub() { // from class: io.rong.imlib.chatroom.base.RongChatRoomClientImpl.12.1
                        /* JADX WARN: Multi-variable type inference failed */
                        @Override // io.rong.imlib.IOperationCallback
                        public void onComplete() throws RemoteException {
                            if (ipcCallbackProxy.callback != 0) {
                                ((IRongCoreCallback.OperationCallback) ipcCallbackProxy.callback).onCallback();
                                ipcCallbackProxy.callback = null;
                            }
                            FwLog.write(4, 0, FwLog.LogTag.A_FORCE_SET_CHATROOM_KV_R.getTag(), "roomId|key|code", chatRoomId, key, 0);
                        }

                        /* JADX WARN: Multi-variable type inference failed */
                        @Override // io.rong.imlib.IOperationCallback
                        public void onFailure(int coreErrorCode) throws RemoteException {
                            if (ipcCallbackProxy.callback != 0) {
                                ((IRongCoreCallback.OperationCallback) ipcCallbackProxy.callback).onFail(coreErrorCode);
                                ipcCallbackProxy.callback = null;
                            }
                            FwLog.write(3, 0, FwLog.LogTag.A_FORCE_SET_CHATROOM_KV_R.getTag(), "roomId|key|code", chatRoomId, key, Integer.valueOf(coreErrorCode));
                        }
                    });
                } catch (Exception unused) {
                    if (ipcCallbackProxy.callback != 0) {
                        ((IRongCoreCallback.OperationCallback) ipcCallbackProxy.callback).onFail(IRongCoreEnum.CoreErrorCode.IPC_DISCONNECT);
                        ipcCallbackProxy.callback = null;
                    }
                    FwLog.write(3, 0, FwLog.LogTag.A_FORCE_SET_CHATROOM_KV_R.getTag(), "roomId|key|code", chatRoomId, key, Integer.valueOf(IRongCoreEnum.CoreErrorCode.IPC_DISCONNECT.code));
                }
            }
        });
    }

    @Override // io.rong.imlib.chatroom.base.RongChatRoomClient
    public void setChatRoomEntry(final String chatRoomId, final String key, final String value, final boolean sendNotification, final boolean autoDelete, final String notificationExtra, final IRongCoreCallback.OperationCallback callback) {
        FwLog.write(4, 0, FwLog.LogTag.A_SET_CHATROOM_KV_T.getTag(), "roomId|key|value|notify|auto_del", chatRoomId, key, value, Boolean.valueOf(sendNotification), Boolean.valueOf(autoDelete));
        if (ChatRoomParamsVerify.checkInvalid(ChatRoomParamsVerify.checkInit(), callback)) {
            return;
        }
        IRongCoreEnum.CoreErrorCode coreErrorCodeErrorCodeForChatRoomId = errorCodeForChatRoomId(chatRoomId);
        if (!IRongCoreEnum.CoreErrorCode.SUCCESS.equals(coreErrorCodeErrorCodeForChatRoomId)) {
            RLog.e(TAG, "setChatRoomEntry chatRoomId is empty or illegal!");
            if (callback != null) {
                callback.onError(coreErrorCodeErrorCodeForChatRoomId);
            }
            FwLog.write(3, 0, FwLog.LogTag.A_SET_CHATROOM_KV_R.getTag(), "roomId|key|code", chatRoomId, key, Integer.valueOf(coreErrorCodeErrorCodeForChatRoomId.code));
            return;
        }
        IRongCoreEnum.CoreErrorCode coreErrorCodeErrorCodeForCheckKey = errorCodeForCheckKey(key);
        if (!IRongCoreEnum.CoreErrorCode.SUCCESS.equals(coreErrorCodeErrorCodeForCheckKey)) {
            RLog.e(TAG, "setChatRoomEntry key is empty or illegal!");
            if (callback != null) {
                callback.onError(coreErrorCodeErrorCodeForCheckKey);
            }
            FwLog.write(3, 0, FwLog.LogTag.A_SET_CHATROOM_KV_R.getTag(), "roomId|key|code", chatRoomId, key, Integer.valueOf(coreErrorCodeErrorCodeForCheckKey.code));
            return;
        }
        if (TextUtils.isEmpty(value) || value.length() > 4096) {
            RLog.e(TAG, "The value length limit is 4096.");
            if (callback != null) {
                callback.onError(IRongCoreEnum.CoreErrorCode.INVALID_PARAMETER_VALUE);
            }
            FwLog.write(3, 0, FwLog.LogTag.A_SET_CHATROOM_KV_R.getTag(), "roomId|key|code", chatRoomId, key, Integer.valueOf(IRongCoreEnum.CoreErrorCode.INVALID_PARAMETER_VALUE.code));
            return;
        }
        if (!TextUtils.isEmpty(notificationExtra) && notificationExtra.length() > 2048) {
            RLog.e(TAG, "The notificationExtra length limit is 2048.");
            if (callback != null) {
                callback.onError(IRongCoreEnum.CoreErrorCode.INVALID_PARAMETER_NOTIFICATION_EXTRA);
            }
            FwLog.write(3, 0, FwLog.LogTag.A_SET_CHATROOM_KV_R.getTag(), "roomId|key|notificationExtra|code", chatRoomId, key, Integer.valueOf(notificationExtra.length()), Integer.valueOf(IRongCoreEnum.CoreErrorCode.INVALID_PARAMETER_NOTIFICATION_EXTRA.code));
            return;
        }
        if (ChatRoomParamsVerify.checkInvalid(ChatRoomParamsVerify.checkConnection(), callback)) {
            return;
        }
        final IpcCallbackProxy ipcCallbackProxy = new IpcCallbackProxy(callback);
        ExecutorFactory.getInstance().getWorkExecutor().execute(new Runnable() { // from class: io.rong.imlib.chatroom.base.RongChatRoomClientImpl.13
            /* JADX WARN: Multi-variable type inference failed */
            @Override // java.lang.Runnable
            public void run() {
                try {
                    ChatRoomHelper.getInstance().setChatRoomEntry(key, value, chatRoomId, sendNotification, notificationExtra, autoDelete, false, new IOperationCallback.Stub() { // from class: io.rong.imlib.chatroom.base.RongChatRoomClientImpl.13.1
                        /* JADX WARN: Multi-variable type inference failed */
                        @Override // io.rong.imlib.IOperationCallback
                        public void onComplete() throws RemoteException {
                            if (ipcCallbackProxy.callback != 0) {
                                ((IRongCoreCallback.OperationCallback) ipcCallbackProxy.callback).onCallback();
                                ipcCallbackProxy.callback = null;
                            }
                            FwLog.write(4, 0, FwLog.LogTag.A_SET_CHATROOM_KV_R.getTag(), "roomId|key|code", chatRoomId, key, 0);
                        }

                        /* JADX WARN: Multi-variable type inference failed */
                        @Override // io.rong.imlib.IOperationCallback
                        public void onFailure(int coreErrorCode) throws RemoteException {
                            if (ipcCallbackProxy.callback != 0) {
                                ((IRongCoreCallback.OperationCallback) ipcCallbackProxy.callback).onFail(coreErrorCode);
                                ipcCallbackProxy.callback = null;
                            }
                            FwLog.write(3, 0, FwLog.LogTag.A_SET_CHATROOM_KV_R.getTag(), "roomId|key|code", chatRoomId, key, Integer.valueOf(coreErrorCode));
                        }
                    });
                } catch (Exception unused) {
                    FwLog.write(3, 0, FwLog.LogTag.A_SET_CHATROOM_KV_R.getTag(), "roomId|key|code", chatRoomId, key, Integer.valueOf(IRongCoreEnum.CoreErrorCode.IPC_DISCONNECT.code));
                    if (ipcCallbackProxy.callback != 0) {
                        ((IRongCoreCallback.OperationCallback) ipcCallbackProxy.callback).onFail(IRongCoreEnum.CoreErrorCode.IPC_DISCONNECT);
                        ipcCallbackProxy.callback = null;
                    }
                }
            }
        });
    }

    @Override // io.rong.imlib.chatroom.base.RongChatRoomClient
    public void setChatRoomEntries(final String chatRoomId, final Map<String, String> chatRoomEntryMap, final boolean autoDelete, final boolean overWrite, IRongCoreCallback.SetChatRoomKVCallback callback) {
        if (ChatRoomParamsVerify.checkInvalid(ChatRoomParamsVerify.checkInit(), callback)) {
            return;
        }
        if (chatRoomEntryMap == null || chatRoomEntryMap.isEmpty()) {
            RLog.e(TAG, "setChatRoomEntries: The chatRoomEntryMap is null or empty!");
            if (callback != null) {
                callback.onError(IRongCoreEnum.CoreErrorCode.INVALID_PARAMETER_ENTRIES, null);
                return;
            }
            return;
        }
        if (chatRoomEntryMap.size() > 10) {
            RLog.e(TAG, "setChatRoomEntries: The maximum map size is 10");
            if (callback != null) {
                callback.onError(IRongCoreEnum.CoreErrorCode.KV_STORE_OUT_OF_LIMIT, null);
                return;
            }
            return;
        }
        HashMap map = new HashMap();
        for (Map.Entry<String, String> entry : chatRoomEntryMap.entrySet()) {
            String key = entry.getKey();
            String value = entry.getValue();
            IRongCoreEnum.CoreErrorCode coreErrorCodeErrorCodeForCheckKey = errorCodeForCheckKey(key);
            if (!IRongCoreEnum.CoreErrorCode.SUCCESS.equals(coreErrorCodeErrorCodeForCheckKey)) {
                map.put(key, coreErrorCodeErrorCodeForCheckKey);
            }
            if (TextUtils.isEmpty(value) || value.length() > 4096) {
                map.put(key, IRongCoreEnum.CoreErrorCode.INVALID_PARAMETER_VALUE);
            }
        }
        if (!map.isEmpty()) {
            RLog.e(TAG, "setChatRoomEntries: The chatRoomEntryMap contains empty or invalid keys and values!");
            if (callback != null) {
                callback.onError(IRongCoreEnum.CoreErrorCode.INVALID_PARAMETER_ENTRIES, map);
                return;
            }
            return;
        }
        IRongCoreEnum.CoreErrorCode coreErrorCodeErrorCodeForChatRoomId = errorCodeForChatRoomId(chatRoomId);
        if (!IRongCoreEnum.CoreErrorCode.SUCCESS.equals(coreErrorCodeErrorCodeForChatRoomId)) {
            RLog.e(TAG, "setChatRoomEntries: The chatRoomId is empty or illegal!");
            if (callback != null) {
                callback.onError(coreErrorCodeErrorCodeForChatRoomId, null);
                return;
            }
            return;
        }
        if (ChatRoomParamsVerify.checkInvalid(ChatRoomParamsVerify.checkConnection(), callback)) {
            return;
        }
        final IpcCallbackProxy ipcCallbackProxy = new IpcCallbackProxy(callback);
        ExecutorFactory.getInstance().getWorkExecutor().execute(new Runnable() { // from class: io.rong.imlib.chatroom.base.RongChatRoomClientImpl.14
            /* JADX WARN: Multi-variable type inference failed */
            @Override // java.lang.Runnable
            public void run() {
                try {
                    ChatRoomHelper.getInstance().setChatRoomEntries(chatRoomId, chatRoomEntryMap, autoDelete, overWrite, new ISetChatRoomKVCallbackListener.Stub() { // from class: io.rong.imlib.chatroom.base.RongChatRoomClientImpl.14.1
                        /* JADX WARN: Multi-variable type inference failed */
                        @Override // io.rong.imlib.ISetChatRoomKVCallbackListener
                        public void onSuccess() throws RemoteException {
                            if (ipcCallbackProxy.callback != 0) {
                                ((IRongCoreCallback.SetChatRoomKVCallback) ipcCallbackProxy.callback).onCallback();
                                ipcCallbackProxy.callback = null;
                            }
                        }

                        /* JADX WARN: Multi-variable type inference failed */
                        @Override // io.rong.imlib.ISetChatRoomKVCallbackListener
                        public void onError(int coreErrorCode, Map failKV) throws RemoteException {
                            if (ipcCallbackProxy.callback != 0) {
                                ((IRongCoreCallback.SetChatRoomKVCallback) ipcCallbackProxy.callback).onFail(IRongCoreEnum.CoreErrorCode.valueOf(coreErrorCode), RongChatRoomClientImpl.this.obtainResultFailMap(failKV));
                                ipcCallbackProxy.callback = null;
                            }
                        }
                    });
                } catch (RemoteException unused) {
                    if (ipcCallbackProxy.callback != 0) {
                        ((IRongCoreCallback.SetChatRoomKVCallback) ipcCallbackProxy.callback).onFail(IRongCoreEnum.CoreErrorCode.IPC_DISCONNECT, null);
                        ipcCallbackProxy.callback = null;
                    }
                }
            }
        });
    }

    @Override // io.rong.imlib.chatroom.base.RongChatRoomClient
    public void deleteChatRoomEntries(final String roomId, final List<String> chatRoomEntryList, final boolean force, IRongCoreCallback.SetChatRoomKVCallback callback) {
        if (ChatRoomParamsVerify.checkInvalid(ChatRoomParamsVerify.checkInit(), callback)) {
            return;
        }
        IRongCoreEnum.CoreErrorCode coreErrorCodeErrorCodeForChatRoomId = errorCodeForChatRoomId(roomId);
        if (!IRongCoreEnum.CoreErrorCode.SUCCESS.equals(coreErrorCodeErrorCodeForChatRoomId)) {
            if (IRongCoreEnum.CoreErrorCode.RC_INVALID_PARAMETER_TARGET_ID.equals(coreErrorCodeErrorCodeForChatRoomId)) {
                RLog.e(TAG, "deleteChatRoomEntries: chatRoomId is empty or illegal!");
            }
            if (callback != null) {
                callback.onError(coreErrorCodeErrorCodeForChatRoomId, null);
                return;
            }
            return;
        }
        if (chatRoomEntryList == null || chatRoomEntryList.isEmpty()) {
            RLog.e(TAG, "deleteChatRoomEntries: chatRoomEntryList is null or empty!");
            if (callback != null) {
                callback.onError(IRongCoreEnum.CoreErrorCode.INVALID_PARAMETER_KEYS, null);
                return;
            }
            return;
        }
        if (chatRoomEntryList.size() > 10) {
            RLog.e(TAG, "deleteChatRoomEntries: The maximum map size is 10");
            if (callback != null) {
                callback.onError(IRongCoreEnum.CoreErrorCode.KV_STORE_OUT_OF_LIMIT, null);
                return;
            }
            return;
        }
        HashMap map = new HashMap();
        for (String str : chatRoomEntryList) {
            IRongCoreEnum.CoreErrorCode coreErrorCodeErrorCodeForCheckKey = errorCodeForCheckKey(str);
            if (!IRongCoreEnum.CoreErrorCode.SUCCESS.equals(coreErrorCodeErrorCodeForCheckKey)) {
                map.put(str, coreErrorCodeErrorCodeForCheckKey);
            }
        }
        if (!map.isEmpty()) {
            RLog.e(TAG, "deleteChatRoomEntries: The chatRoomEntryList contains empty or invalid keys!");
            if (callback != null) {
                callback.onError(IRongCoreEnum.CoreErrorCode.INVALID_PARAMETER_KEYS, map);
                return;
            }
            return;
        }
        if (ChatRoomParamsVerify.checkInvalid(ChatRoomParamsVerify.checkConnection(), callback)) {
            return;
        }
        final IpcCallbackProxy ipcCallbackProxy = new IpcCallbackProxy(callback);
        ExecutorFactory.getInstance().getWorkExecutor().execute(new Runnable() { // from class: io.rong.imlib.chatroom.base.RongChatRoomClientImpl.15
            /* JADX WARN: Multi-variable type inference failed */
            @Override // java.lang.Runnable
            public void run() {
                try {
                    ChatRoomHelper.getInstance().deleteChatRoomEntries(roomId, chatRoomEntryList, force, new ISetChatRoomKVCallbackListener.Stub() { // from class: io.rong.imlib.chatroom.base.RongChatRoomClientImpl.15.1
                        /* JADX WARN: Multi-variable type inference failed */
                        @Override // io.rong.imlib.ISetChatRoomKVCallbackListener
                        public void onSuccess() throws RemoteException {
                            if (ipcCallbackProxy.callback != 0) {
                                ((IRongCoreCallback.SetChatRoomKVCallback) ipcCallbackProxy.callback).onCallback();
                                ipcCallbackProxy.callback = null;
                            }
                        }

                        /* JADX WARN: Multi-variable type inference failed */
                        @Override // io.rong.imlib.ISetChatRoomKVCallbackListener
                        public void onError(int coreErrorCode, Map failKV) throws RemoteException {
                            if (ipcCallbackProxy.callback != 0) {
                                ((IRongCoreCallback.SetChatRoomKVCallback) ipcCallbackProxy.callback).onFail(IRongCoreEnum.CoreErrorCode.valueOf(coreErrorCode), RongChatRoomClientImpl.this.obtainResultFailMap(failKV));
                                ipcCallbackProxy.callback = null;
                            }
                        }
                    });
                } catch (RemoteException unused) {
                    if (ipcCallbackProxy.callback != 0) {
                        ((IRongCoreCallback.SetChatRoomKVCallback) ipcCallbackProxy.callback).onFail(IRongCoreEnum.CoreErrorCode.IPC_DISCONNECT, null);
                        ipcCallbackProxy.callback = null;
                    }
                }
            }
        });
    }

    /* JADX INFO: Access modifiers changed from: private */
    public Map<String, IRongCoreEnum.CoreErrorCode> obtainResultFailMap(Map failKV) {
        HashMap map = new HashMap();
        if (failKV != null && !failKV.isEmpty()) {
            for (Map.Entry entry : failKV.entrySet()) {
                if (!StringUtils.isWholeNumber((String) entry.getValue())) {
                    map.put((String) entry.getKey(), IRongCoreEnum.CoreErrorCode.UNKNOWN);
                } else {
                    map.put((String) entry.getKey(), IRongCoreEnum.CoreErrorCode.valueOf(Integer.parseInt((String) entry.getValue())));
                }
            }
        }
        return map;
    }

    @Override // io.rong.imlib.chatroom.base.RongChatRoomClient
    public void getChatRoomEntry(final String chatRoomId, final String key, final IRongCoreCallback.ResultCallback<Map<String, String>> callback) {
        FwLog.write(4, 0, FwLog.LogTag.A_GET_CHATROOM_KV_T.getTag(), "roomId|key", chatRoomId, key);
        if (ChatRoomParamsVerify.checkInvalid(ChatRoomParamsVerify.checkInit(), callback)) {
            return;
        }
        IRongCoreEnum.CoreErrorCode coreErrorCodeErrorCodeForChatRoomId = errorCodeForChatRoomId(chatRoomId);
        if (!IRongCoreEnum.CoreErrorCode.SUCCESS.equals(coreErrorCodeErrorCodeForChatRoomId)) {
            RLog.e(TAG, "getChatRoomEntry Parameter chatRoomId is empty or illegal!");
            if (callback != null) {
                callback.onError(coreErrorCodeErrorCodeForChatRoomId);
            }
            FwLog.write(3, 0, FwLog.LogTag.A_GET_CHATROOM_KV_R.getTag(), "roomId|key|code", chatRoomId, key, Integer.valueOf(coreErrorCodeErrorCodeForChatRoomId.code));
            return;
        }
        IRongCoreEnum.CoreErrorCode coreErrorCodeErrorCodeForCheckKey = errorCodeForCheckKey(key);
        if (!IRongCoreEnum.CoreErrorCode.SUCCESS.equals(coreErrorCodeErrorCodeForCheckKey)) {
            RLog.e(TAG, "getChatRoomEntry Parameter  key is invalid!");
            if (callback != null) {
                callback.onError(coreErrorCodeErrorCodeForCheckKey);
            }
            FwLog.write(3, 0, FwLog.LogTag.A_GET_CHATROOM_KV_R.getTag(), "roomId|key|code", chatRoomId, key, Integer.valueOf(coreErrorCodeErrorCodeForCheckKey.code));
            return;
        }
        if (ChatRoomParamsVerify.checkInvalid(ChatRoomParamsVerify.checkConnection(), callback)) {
            return;
        }
        final IpcCallbackProxy ipcCallbackProxy = new IpcCallbackProxy(callback);
        ExecutorFactory.getInstance().getWorkExecutor().execute(new Runnable() { // from class: io.rong.imlib.chatroom.base.RongChatRoomClientImpl.16
            /* JADX WARN: Multi-variable type inference failed */
            @Override // java.lang.Runnable
            public void run() {
                try {
                    ChatRoomHelper.getInstance().getChatRoomEntry(chatRoomId, key, new IStringCallback.Stub() { // from class: io.rong.imlib.chatroom.base.RongChatRoomClientImpl.16.1
                        /* JADX WARN: Multi-variable type inference failed */
                        @Override // io.rong.imlib.IStringCallback
                        public void onComplete(String value) {
                            HashMap map = new HashMap();
                            map.put(key, value);
                            IRongCoreCallback.ResultCallback resultCallback = (IRongCoreCallback.ResultCallback) ipcCallbackProxy.callback;
                            if (resultCallback != null) {
                                resultCallback.onSuccess(map);
                                ipcCallbackProxy.callback = null;
                            }
                            FwLog.write(4, 0, FwLog.LogTag.A_GET_CHATROOM_KV_R.getTag(), "roomId|key|code|kv", chatRoomId, key, 0, SystemUtils.mapToString(map));
                        }

                        /* JADX WARN: Multi-variable type inference failed */
                        @Override // io.rong.imlib.IStringCallback
                        public void onFailure(int errorCode) {
                            if (((IRongCoreCallback.ResultCallback) ipcCallbackProxy.callback) != null) {
                                callback.onError(IRongCoreEnum.CoreErrorCode.valueOf(errorCode));
                                ipcCallbackProxy.callback = null;
                            }
                            FwLog.write(3, 0, FwLog.LogTag.A_GET_CHATROOM_KV_R.getTag(), "roomId|key|code", chatRoomId, key, Integer.valueOf(errorCode));
                        }
                    });
                } catch (Exception unused) {
                    if (((IRongCoreCallback.ResultCallback) ipcCallbackProxy.callback) != null) {
                        callback.onFail(IRongCoreEnum.CoreErrorCode.IPC_DISCONNECT);
                        ipcCallbackProxy.callback = null;
                    }
                    FwLog.write(3, 0, FwLog.LogTag.A_GET_CHATROOM_KV_R.getTag(), "roomId|key|code", chatRoomId, key, Integer.valueOf(IRongCoreEnum.CoreErrorCode.IPC_DISCONNECT.code));
                }
            }
        });
    }

    @Override // io.rong.imlib.chatroom.base.RongChatRoomClient
    public void getAllChatRoomEntries(final String chatRoomId, final IRongCoreCallback.ResultCallback<Map<String, String>> callback) {
        FwLog.write(4, 0, FwLog.LogTag.A_GET_CHATROOM_ALL_KV_T.getTag(), "roomId", chatRoomId);
        if (ChatRoomParamsVerify.checkInvalid(ChatRoomParamsVerify.checkInit(), callback)) {
            return;
        }
        IRongCoreEnum.CoreErrorCode coreErrorCodeErrorCodeForChatRoomId = errorCodeForChatRoomId(chatRoomId);
        if (!IRongCoreEnum.CoreErrorCode.SUCCESS.equals(coreErrorCodeErrorCodeForChatRoomId)) {
            RLog.e(TAG, "getAllChatRoomEntries chatRoomId  is empty!");
            if (callback != null) {
                callback.onError(coreErrorCodeErrorCodeForChatRoomId);
            }
            FwLog.write(3, 0, FwLog.LogTag.A_GET_CHATROOM_ALL_KV_R.getTag(), "roomId|code", chatRoomId, Integer.valueOf(coreErrorCodeErrorCodeForChatRoomId.code));
            return;
        }
        if (ChatRoomParamsVerify.checkInvalid(ChatRoomParamsVerify.checkConnection(), callback)) {
            return;
        }
        final IpcCallbackProxy ipcCallbackProxy = new IpcCallbackProxy(callback);
        ExecutorFactory.getInstance().getWorkExecutor().execute(new Runnable() { // from class: io.rong.imlib.chatroom.base.RongChatRoomClientImpl.17
            /* JADX WARN: Multi-variable type inference failed */
            @Override // java.lang.Runnable
            public void run() {
                try {
                    ChatRoomHelper.getInstance().getAllChatRoomEntries(chatRoomId, new IDataByBatchListener.Stub() { // from class: io.rong.imlib.chatroom.base.RongChatRoomClientImpl.17.1
                        Map<String, String> result = new HashMap();

                        @Override // io.rong.imlib.IDataByBatchListener
                        public void onProgress(Map data) {
                            this.result.putAll(data);
                        }

                        /* JADX WARN: Multi-variable type inference failed */
                        @Override // io.rong.imlib.IDataByBatchListener
                        public void onComplete() {
                            RLog.i(RongChatRoomClientImpl.TAG, "getAllChatRoomEntries size =" + this.result.size());
                            FwLog.write(4, 0, FwLog.LogTag.A_GET_CHATROOM_ALL_KV_R.getTag(), "roomId|code|size|kv", chatRoomId, 0, Integer.valueOf(this.result.size()), SystemUtils.mapToString(this.result));
                            if (RongChatRoomClientImpl.this.mKVFilter != null) {
                                int size = this.result.size();
                                Map<String, String> mapFilterKVGetAllMap = RongChatRoomClientImpl.this.mKVFilter.filterKVGetAllMap(chatRoomId, this.result);
                                if (mapFilterKVGetAllMap != null) {
                                    HashMap map = new HashMap(mapFilterKVGetAllMap);
                                    this.result.clear();
                                    this.result.putAll(map);
                                } else {
                                    this.result.clear();
                                }
                                FwLog.write(4, 0, FwLog.LogTag.L_GET_CHATROOM_FILTER_ALL_KV.getTag(), "roomId|before|after", chatRoomId, Integer.valueOf(size), Integer.valueOf(this.result.size()));
                            }
                            IRongCoreCallback.ResultCallback resultCallback = (IRongCoreCallback.ResultCallback) ipcCallbackProxy.callback;
                            if (resultCallback != null) {
                                resultCallback.onSuccess(this.result);
                                ipcCallbackProxy.callback = null;
                            }
                        }

                        /* JADX WARN: Multi-variable type inference failed */
                        @Override // io.rong.imlib.IDataByBatchListener
                        public void onError(int status) {
                            IRongCoreCallback.ResultCallback resultCallback = (IRongCoreCallback.ResultCallback) ipcCallbackProxy.callback;
                            if (resultCallback != null) {
                                resultCallback.onError(IRongCoreEnum.CoreErrorCode.valueOf(status));
                                ipcCallbackProxy.callback = null;
                            }
                            FwLog.write(3, 0, FwLog.LogTag.A_GET_CHATROOM_ALL_KV_R.getTag(), "roomId|code", chatRoomId, Integer.valueOf(status));
                        }
                    });
                } catch (Exception unused) {
                    IRongCoreCallback.ResultCallback resultCallback = (IRongCoreCallback.ResultCallback) ipcCallbackProxy.callback;
                    if (resultCallback != null) {
                        resultCallback.onFail(IRongCoreEnum.CoreErrorCode.IPC_DISCONNECT);
                        ipcCallbackProxy.callback = null;
                    }
                    FwLog.write(3, 0, FwLog.LogTag.A_GET_CHATROOM_ALL_KV_R.getTag(), "roomId|code", chatRoomId, Integer.valueOf(IRongCoreEnum.CoreErrorCode.IPC_DISCONNECT.code));
                }
            }
        });
    }

    @Override // io.rong.imlib.chatroom.base.RongChatRoomClient
    public void removeChatRoomEntry(final String chatRoomId, final String key, final boolean sendNotification, final String notificationExtra, final IRongCoreCallback.OperationCallback callback) {
        FwLog.write(4, 0, FwLog.LogTag.A_REMOVE_CHATROOM_KV_T.getTag(), "roomId|key|notify", chatRoomId, key, Boolean.valueOf(sendNotification));
        if (ChatRoomParamsVerify.checkInvalid(ChatRoomParamsVerify.checkInit(), callback)) {
            return;
        }
        IRongCoreEnum.CoreErrorCode coreErrorCodeErrorCodeForChatRoomId = errorCodeForChatRoomId(chatRoomId);
        if (!IRongCoreEnum.CoreErrorCode.SUCCESS.equals(coreErrorCodeErrorCodeForChatRoomId)) {
            RLog.e(TAG, "removeChatRoomEntry chatRoomId is empty or illegal!");
            if (callback != null) {
                callback.onError(coreErrorCodeErrorCodeForChatRoomId);
            }
            FwLog.write(3, 0, FwLog.LogTag.A_REMOVE_CHATROOM_KV_R.getTag(), "roomId|key|code", chatRoomId, key, Integer.valueOf(coreErrorCodeErrorCodeForChatRoomId.code));
            return;
        }
        IRongCoreEnum.CoreErrorCode coreErrorCodeErrorCodeForCheckKey = errorCodeForCheckKey(key);
        if (!IRongCoreEnum.CoreErrorCode.SUCCESS.equals(coreErrorCodeErrorCodeForCheckKey)) {
            RLog.e(TAG, "removeChatRoomEntry key is invalid!");
            if (callback != null) {
                callback.onError(coreErrorCodeErrorCodeForCheckKey);
            }
            FwLog.write(3, 0, FwLog.LogTag.A_REMOVE_CHATROOM_KV_R.getTag(), "roomId|key|code", chatRoomId, key, Integer.valueOf(coreErrorCodeErrorCodeForCheckKey.code));
            return;
        }
        if (!TextUtils.isEmpty(notificationExtra) && notificationExtra.length() > 2048) {
            RLog.e(TAG, "The notificationExtra length limit is 2048.");
            if (callback != null) {
                callback.onError(IRongCoreEnum.CoreErrorCode.INVALID_PARAMETER_NOTIFICATION_EXTRA);
            }
            FwLog.write(3, 0, FwLog.LogTag.A_REMOVE_CHATROOM_KV_R.getTag(), "roomId|key|notificationExtra|code", chatRoomId, key, Integer.valueOf(notificationExtra.length()), Integer.valueOf(IRongCoreEnum.CoreErrorCode.INVALID_PARAMETER_NOTIFICATION_EXTRA.code));
            return;
        }
        if (ChatRoomParamsVerify.checkInvalid(ChatRoomParamsVerify.checkConnection(), callback)) {
            return;
        }
        final IpcCallbackProxy ipcCallbackProxy = new IpcCallbackProxy(callback);
        ExecutorFactory.getInstance().getWorkExecutor().execute(new Runnable() { // from class: io.rong.imlib.chatroom.base.RongChatRoomClientImpl.18
            /* JADX WARN: Multi-variable type inference failed */
            @Override // java.lang.Runnable
            public void run() {
                try {
                    ChatRoomHelper.getInstance().deleteChatRoomEntry(key, null, chatRoomId, sendNotification, notificationExtra, false, false, new IOperationCallback.Stub() { // from class: io.rong.imlib.chatroom.base.RongChatRoomClientImpl.18.1
                        /* JADX WARN: Multi-variable type inference failed */
                        @Override // io.rong.imlib.IOperationCallback
                        public void onComplete() throws RemoteException {
                            if (ipcCallbackProxy.callback != 0) {
                                ((IRongCoreCallback.OperationCallback) ipcCallbackProxy.callback).onCallback();
                                ipcCallbackProxy.callback = null;
                            }
                            FwLog.write(4, 0, FwLog.LogTag.A_REMOVE_CHATROOM_KV_R.getTag(), "roomId|key|code", chatRoomId, key, 0);
                        }

                        /* JADX WARN: Multi-variable type inference failed */
                        @Override // io.rong.imlib.IOperationCallback
                        public void onFailure(int coreErrorCode) throws RemoteException {
                            if (ipcCallbackProxy.callback != 0) {
                                ((IRongCoreCallback.OperationCallback) ipcCallbackProxy.callback).onFail(coreErrorCode);
                                ipcCallbackProxy.callback = null;
                            }
                            FwLog.write(3, 0, FwLog.LogTag.A_REMOVE_CHATROOM_KV_R.getTag(), "roomId|key|code", chatRoomId, key, Integer.valueOf(coreErrorCode));
                        }
                    });
                } catch (Exception unused) {
                    if (ipcCallbackProxy.callback != 0) {
                        ((IRongCoreCallback.OperationCallback) ipcCallbackProxy.callback).onFail(IRongCoreEnum.CoreErrorCode.IPC_DISCONNECT);
                        ipcCallbackProxy.callback = null;
                    }
                    FwLog.write(3, 0, FwLog.LogTag.A_REMOVE_CHATROOM_KV_R.getTag(), "roomId|key|code", chatRoomId, key, Integer.valueOf(IRongCoreEnum.CoreErrorCode.IPC_DISCONNECT.code));
                }
            }
        });
    }

    @Override // io.rong.imlib.chatroom.base.RongChatRoomClient
    public void getChatRoomInfo(final String chatRoomId, final int defMemberCount, final ChatRoomInfo.ChatRoomMemberOrder order, final IRongCoreCallback.ResultCallback<ChatRoomInfo> callback) {
        if (ChatRoomParamsVerify.checkInvalid(ChatRoomParamsVerify.checkInit(), callback)) {
            return;
        }
        IRongCoreEnum.CoreErrorCode coreErrorCodeErrorCodeForChatRoomId = errorCodeForChatRoomId(chatRoomId);
        if (!IRongCoreEnum.CoreErrorCode.SUCCESS.equals(coreErrorCodeErrorCodeForChatRoomId)) {
            RLog.e(TAG, "'chatRoomId' in getChatRoomInfo() should not be null or empty!");
            if (callback != null) {
                callback.onError(coreErrorCodeErrorCodeForChatRoomId);
                return;
            }
            return;
        }
        if (order == null) {
            RLog.e(TAG, "'order' in getChatRoomInfo() should not be null!");
            if (callback != null) {
                callback.onError(IRongCoreEnum.CoreErrorCode.INVALID_PARAMETER_CHATROOM_MEMBER_ORDER);
                return;
            }
            return;
        }
        if (ChatRoomParamsVerify.checkInvalid(ChatRoomParamsVerify.checkConnection(), callback)) {
            return;
        }
        final IpcCallbackProxy ipcCallbackProxy = new IpcCallbackProxy(callback);
        ExecutorFactory.getInstance().getWorkExecutor().execute(new Runnable() { // from class: io.rong.imlib.chatroom.base.RongChatRoomClientImpl.19
            /* JADX WARN: Multi-variable type inference failed */
            @Override // java.lang.Runnable
            public void run() {
                try {
                    ChatRoomHelper.getInstance().getChatRoomInfo(chatRoomId, defMemberCount, order.getValue(), new IResultCallback.Stub() { // from class: io.rong.imlib.chatroom.base.RongChatRoomClientImpl.19.1
                        /* JADX WARN: Multi-variable type inference failed */
                        @Override // io.rong.imlib.IResultCallback
                        public void onComplete(RemoteModelWrap model) throws RemoteException {
                            ChatRoomInfo chatRoomInfo;
                            if (model != null) {
                                chatRoomInfo = (ChatRoomInfo) model.getContent();
                                chatRoomInfo.setMemberOrder(order);
                            } else {
                                chatRoomInfo = null;
                            }
                            if (ipcCallbackProxy.callback != 0) {
                                ((IRongCoreCallback.ResultCallback) ipcCallbackProxy.callback).onCallback(chatRoomInfo);
                                ipcCallbackProxy.callback = null;
                            }
                        }

                        /* JADX WARN: Multi-variable type inference failed */
                        @Override // io.rong.imlib.IResultCallback
                        public void onFailure(int errorCode) throws RemoteException {
                            if (ipcCallbackProxy.callback != 0) {
                                ((IRongCoreCallback.ResultCallback) ipcCallbackProxy.callback).onFail(errorCode);
                                ipcCallbackProxy.callback = null;
                            }
                        }
                    });
                } catch (Exception e) {
                    RLog.e(RongChatRoomClientImpl.TAG, MethodKey.METHOD_GET_CHAT_ROOM_INFO, e);
                    if (ipcCallbackProxy.callback != 0) {
                        ((IRongCoreCallback.ResultCallback) ipcCallbackProxy.callback).onFail(IRongCoreEnum.CoreErrorCode.IPC_DISCONNECT);
                        ipcCallbackProxy.callback = null;
                    }
                }
            }
        });
    }

    @Override // io.rong.imlib.chatroom.base.RongChatRoomClient
    public void getChatroomHistoryMessages(final String targetId, final long recordTime, final int count, final IRongCoreEnum.TimestampOrder order, final IRongCoreCallback.IChatRoomHistoryMessageCallback callback) {
        if (ChatRoomParamsVerify.checkInvalid(ChatRoomParamsVerify.checkInit(), callback)) {
            return;
        }
        IRongCoreEnum.CoreErrorCode coreErrorCodeErrorCodeForChatRoomId = errorCodeForChatRoomId(targetId);
        if (!IRongCoreEnum.CoreErrorCode.SUCCESS.equals(coreErrorCodeErrorCodeForChatRoomId)) {
            if (IRongCoreEnum.CoreErrorCode.RC_INVALID_PARAMETER_TARGET_ID.equals(coreErrorCodeErrorCodeForChatRoomId)) {
                RLog.e(TAG, "the parameter of targetId is null !");
            }
            if (callback != null) {
                callback.onError(coreErrorCodeErrorCodeForChatRoomId);
                return;
            }
            return;
        }
        if (recordTime < 0) {
            RLog.e(TAG, "the parameter of recordTime < 0 !");
            if (callback != null) {
                callback.onError(IRongCoreEnum.CoreErrorCode.RC_INVALID_PARAMETER_TIMESTAMP);
                return;
            }
            return;
        }
        if (order == null) {
            RLog.e(TAG, "the parameter of order is null !");
            if (callback != null) {
                callback.onError(IRongCoreEnum.CoreErrorCode.INVALID_PARAMETER_TIMESTAMP_ORDER);
                return;
            }
            return;
        }
        if (count <= 0 || count > 200) {
            RLog.e(TAG, "the parameter of count is invalid !");
            if (callback != null) {
                callback.onError(IRongCoreEnum.CoreErrorCode.INVALID_PARAMETER_COUNT);
                return;
            }
            return;
        }
        if (ChatRoomParamsVerify.checkInvalid(ChatRoomParamsVerify.checkConnection(), callback)) {
            return;
        }
        ExecutorFactory.getInstance().getWorkExecutor().execute(new AnonymousClass20(targetId, recordTime, count, order, new IpcCallbackProxy(callback)));
    }

    /* renamed from: io.rong.imlib.chatroom.base.RongChatRoomClientImpl$20, reason: invalid class name */
    class AnonymousClass20 implements Runnable {
        final /* synthetic */ int val$count;
        final /* synthetic */ IpcCallbackProxy val$ipcCallbackProxy;
        final /* synthetic */ IRongCoreEnum.TimestampOrder val$order;
        final /* synthetic */ long val$recordTime;
        final /* synthetic */ String val$targetId;

        AnonymousClass20(final String val$targetId, final long val$recordTime, final int val$count, final IRongCoreEnum.TimestampOrder val$order, final IpcCallbackProxy val$ipcCallbackProxy) {
            this.val$targetId = val$targetId;
            this.val$recordTime = val$recordTime;
            this.val$count = val$count;
            this.val$order = val$order;
            this.val$ipcCallbackProxy = val$ipcCallbackProxy;
        }

        @Override // java.lang.Runnable
        public void run() {
            try {
                ChatRoomHelper.getInstance().getChatroomHistoryMessages(this.val$targetId, this.val$recordTime, this.val$count, this.val$order.ordinal(), new IChatRoomHistoryMessageCallback.Stub() { // from class: io.rong.imlib.chatroom.base.RongChatRoomClientImpl.20.1
                    @Override // io.rong.imlib.IChatRoomHistoryMessageCallback
                    public void onComplete(final RemoteModelWrap model, final long syncTime) throws RemoteException {
                        if (AnonymousClass20.this.val$ipcCallbackProxy.callback != 0) {
                            ExecutorFactory.getInstance().getMainHandler().post(new Runnable() { // from class: io.rong.imlib.chatroom.base.RongChatRoomClientImpl.20.1.1
                                @Override // java.lang.Runnable
                                public void run() {
                                    RemoteModelWrap remoteModelWrap = model;
                                    if (remoteModelWrap != null) {
                                        ((IRongCoreCallback.IChatRoomHistoryMessageCallback) AnonymousClass20.this.val$ipcCallbackProxy.callback).onSuccess(((RongListWrap) remoteModelWrap.getContent()).getList(), syncTime);
                                    } else {
                                        ((IRongCoreCallback.IChatRoomHistoryMessageCallback) AnonymousClass20.this.val$ipcCallbackProxy.callback).onSuccess(null, syncTime);
                                    }
                                    AnonymousClass20.this.val$ipcCallbackProxy.callback = null;
                                }
                            });
                        }
                    }

                    @Override // io.rong.imlib.IChatRoomHistoryMessageCallback
                    public void onFailure(final int errorCode) throws RemoteException {
                        if (AnonymousClass20.this.val$ipcCallbackProxy.callback != 0) {
                            ExecutorFactory.getInstance().getMainHandler().post(new Runnable() { // from class: io.rong.imlib.chatroom.base.RongChatRoomClientImpl.20.1.2
                                @Override // java.lang.Runnable
                                public void run() {
                                    ((IRongCoreCallback.IChatRoomHistoryMessageCallback) AnonymousClass20.this.val$ipcCallbackProxy.callback).onError(IRongCoreEnum.CoreErrorCode.valueOf(errorCode));
                                    AnonymousClass20.this.val$ipcCallbackProxy.callback = null;
                                }
                            });
                        }
                    }
                });
            } catch (Exception e) {
                RLog.e(RongChatRoomClientImpl.TAG, MethodKey.METHOD_GET_HISTORY_MESSAGES, e);
                if (this.val$ipcCallbackProxy.callback != 0) {
                    ExecutorFactory.getInstance().getMainHandler().post(new Runnable() { // from class: io.rong.imlib.chatroom.base.RongChatRoomClientImpl.20.2
                        @Override // java.lang.Runnable
                        public void run() {
                            ((IRongCoreCallback.IChatRoomHistoryMessageCallback) AnonymousClass20.this.val$ipcCallbackProxy.callback).onError(IRongCoreEnum.CoreErrorCode.IPC_DISCONNECT);
                            AnonymousClass20.this.val$ipcCallbackProxy.callback = null;
                        }
                    });
                }
            }
        }
    }

    private void setChatRoomsReceiveMessageConfig(List<ChatRoomReceiveMessageConfig> configs, IRongCoreCallback.OperationCallback callback) {
        IRongCoreEnum.CoreErrorCode coreErrorCode;
        String tag = FwLog.LogTag.A_SET_CHATROOM_RECEIVE_MSG_CONFIG_T.getTag();
        Object[] objArr = new Object[1];
        objArr[0] = configs != null ? Integer.valueOf(configs.size()) : "null";
        FwLog.write(4, 0, tag, "size", objArr);
        if (configs == null || configs.isEmpty()) {
            if (callback != null) {
                callback.onError(IRongCoreEnum.CoreErrorCode.INVALID_PARAMETER_CHATROOM_RECEIVE_MESSAGE_CONFIG);
            }
            FwLog.write(4, 0, FwLog.LogTag.A_SET_CHATROOM_RECEIVE_MSG_CONFIG_R.getTag(), "code", IRongCoreEnum.CoreErrorCode.INVALID_PARAMETER_CHATROOM_RECEIVE_MESSAGE_CONFIG);
            return;
        }
        for (ChatRoomReceiveMessageConfig chatRoomReceiveMessageConfig : configs) {
            if (chatRoomReceiveMessageConfig == null) {
                coreErrorCode = IRongCoreEnum.CoreErrorCode.INVALID_PARAMETER_CHATROOM_RECEIVE_MESSAGE_CONFIG;
            } else {
                coreErrorCode = !isValidRoomId(chatRoomReceiveMessageConfig.getChatRoomId()) ? IRongCoreEnum.CoreErrorCode.RC_INVALID_PARAMETER_TARGET_ID : null;
            }
            if (coreErrorCode != null) {
                if (callback != null) {
                    callback.onError(coreErrorCode);
                }
                FwLog.write(4, 0, FwLog.LogTag.A_SET_CHATROOM_RECEIVE_MSG_CONFIG_R.getTag(), "code", coreErrorCode);
                return;
            }
        }
        if (configs.size() > 100) {
            if (callback != null) {
                callback.onError(IRongCoreEnum.CoreErrorCode.RC_EXCCED_CHATROOM_RECEIVE_MESSAGE_CONFIG_SIZE);
            }
            FwLog.write(4, 0, FwLog.LogTag.A_SET_CHATROOM_RECEIVE_MSG_CONFIG_R.getTag(), "code", IRongCoreEnum.CoreErrorCode.RC_EXCCED_CHATROOM_RECEIVE_MESSAGE_CONFIG_SIZE);
            return;
        }
        LinkedHashMap linkedHashMap = new LinkedHashMap();
        for (ChatRoomReceiveMessageConfig chatRoomReceiveMessageConfig2 : configs) {
            linkedHashMap.put(chatRoomReceiveMessageConfig2.getChatRoomId(), chatRoomReceiveMessageConfig2);
        }
        final ArrayList arrayList = new ArrayList();
        Iterator it = linkedHashMap.entrySet().iterator();
        while (it.hasNext()) {
            arrayList.add((ChatRoomReceiveMessageConfig) ((Map.Entry) it.next()).getValue());
        }
        final IpcCallbackProxy ipcCallbackProxy = new IpcCallbackProxy(callback);
        ExecutorFactory.getInstance().getWorkExecutor().execute(new Runnable() { // from class: io.rong.imlib.chatroom.base.RongChatRoomClientImpl.21
            /* JADX WARN: Multi-variable type inference failed */
            @Override // java.lang.Runnable
            public void run() {
                final ArrayList arrayList2 = new ArrayList();
                Iterator it2 = arrayList.iterator();
                while (it2.hasNext()) {
                    arrayList2.add(((ChatRoomReceiveMessageConfig) it2.next()).getChatRoomId());
                }
                try {
                    ChatRoomHelper.getInstance().setChatRoomsReceiveMessageConfig(arrayList, new IOperationCallback.Stub() { // from class: io.rong.imlib.chatroom.base.RongChatRoomClientImpl.21.1
                        /* JADX WARN: Multi-variable type inference failed */
                        @Override // io.rong.imlib.IOperationCallback
                        public void onComplete() throws RemoteException {
                            if (ipcCallbackProxy.callback != 0) {
                                ((IRongCoreCallback.OperationCallback) ipcCallbackProxy.callback).onCallback();
                                ipcCallbackProxy.callback = null;
                            }
                            FwLog.write(4, 0, FwLog.LogTag.A_SET_CHATROOM_RECEIVE_MSG_CONFIG_R.getTag(), "roomIds|code", arrayList2, 0);
                        }

                        /* JADX WARN: Multi-variable type inference failed */
                        @Override // io.rong.imlib.IOperationCallback
                        public void onFailure(int coreErrorCode2) throws RemoteException {
                            if (ipcCallbackProxy.callback != 0) {
                                ((IRongCoreCallback.OperationCallback) ipcCallbackProxy.callback).onFail(coreErrorCode2);
                                ipcCallbackProxy.callback = null;
                            }
                            FwLog.write(3, 0, FwLog.LogTag.A_SET_CHATROOM_RECEIVE_MSG_CONFIG_R.getTag(), "roomIds|code", arrayList2, Integer.valueOf(coreErrorCode2));
                        }
                    });
                } catch (Exception unused) {
                    if (ipcCallbackProxy.callback != 0) {
                        ((IRongCoreCallback.OperationCallback) ipcCallbackProxy.callback).onFail(IRongCoreEnum.CoreErrorCode.IPC_DISCONNECT);
                        ipcCallbackProxy.callback = null;
                    }
                    FwLog.write(3, 0, FwLog.LogTag.A_SET_CHATROOM_RECEIVE_MSG_CONFIG_R.getTag(), "roomIds|code", arrayList2, Integer.valueOf(IRongCoreEnum.CoreErrorCode.IPC_DISCONNECT.code));
                }
            }
        });
    }

    private void getChatRoomsReceiveMessageConfig(final List<String> chatRoomIds, final IRongCoreCallback.ResultCallback<List<ChatRoomReceiveMessageConfig>> callback) {
        FwLog.write(4, 0, FwLog.LogTag.A_GET_CHATROOM_RECEIVE_MSG_CONFIG_T.getTag(), "chatRoomIds", chatRoomIds);
        if (chatRoomIds == null || chatRoomIds.isEmpty() || chatRoomIds.size() > 100) {
            if (callback != null) {
                callback.onError(IRongCoreEnum.CoreErrorCode.INVALID_PARAMETER_TARGETID_LIST);
            }
            FwLog.write(4, 0, FwLog.LogTag.A_GET_CHATROOM_RECEIVE_MSG_CONFIG_R.getTag(), "chatRoomIds|code", chatRoomIds, IRongCoreEnum.CoreErrorCode.INVALID_PARAMETER_TARGETID_LIST);
            return;
        }
        Iterator<String> it = chatRoomIds.iterator();
        while (it.hasNext()) {
            if (!isValidRoomId(it.next())) {
                if (callback != null) {
                    callback.onError(IRongCoreEnum.CoreErrorCode.RC_INVALID_PARAMETER_TARGET_ID);
                }
                FwLog.write(4, 0, FwLog.LogTag.A_GET_CHATROOM_RECEIVE_MSG_CONFIG_R.getTag(), "chatRoomIds|code", chatRoomIds, IRongCoreEnum.CoreErrorCode.RC_INVALID_PARAMETER_TARGET_ID);
                return;
            }
        }
        final IpcCallbackProxy ipcCallbackProxy = new IpcCallbackProxy(callback);
        ExecutorFactory.getInstance().getWorkExecutor().execute(new Runnable() { // from class: io.rong.imlib.chatroom.base.RongChatRoomClientImpl.22
            /* JADX WARN: Multi-variable type inference failed */
            @Override // java.lang.Runnable
            public void run() {
                try {
                    ChatRoomHelper.getInstance().getChatRoomsReceiveMessageConfig(chatRoomIds, new IProgressResultCallback.Stub() { // from class: io.rong.imlib.chatroom.base.RongChatRoomClientImpl.22.1
                        final List<ChatRoomReceiveMessageConfig> result = new ArrayList();

                        @Override // io.rong.imlib.IProgressResultCallback
                        public void onNext(List model) {
                            this.result.addAll(model);
                        }

                        @Override // io.rong.imlib.IProgressResultCallback
                        public void onComplete() {
                            if (callback != null) {
                                callback.onCallback(this.result);
                            }
                            FwLog.write(4, 0, FwLog.LogTag.A_GET_CHATROOM_RECEIVE_MSG_CONFIG_R.getTag(), "chatRoomIds|code", chatRoomIds, 0);
                        }

                        @Override // io.rong.imlib.IProgressResultCallback
                        public void onFailure(int coreErrorCode) {
                            if (callback != null) {
                                callback.onFail(coreErrorCode);
                            }
                            FwLog.write(4, 0, FwLog.LogTag.A_GET_CHATROOM_RECEIVE_MSG_CONFIG_R.getTag(), "chatRoomIds|code", chatRoomIds, Integer.valueOf(coreErrorCode));
                        }
                    });
                } catch (Exception e) {
                    FwLog.write(2, 0, FwLog.LogTag.A_GET_CHATROOM_RECEIVE_MSG_CONFIG_R.getTag(), "code|chatRoomIds|stacks", Integer.valueOf(IRongCoreEnum.CoreErrorCode.IPC_DISCONNECT.getValue()), chatRoomIds, FwLog.stackToString(e));
                    RLog.e(RongChatRoomClientImpl.TAG, MethodKey.METHOD_JOIN_EXIST_CHAT_ROOM, e);
                    ((IRongCoreCallback.ResultCallback) ipcCallbackProxy.callback).onFail(IRongCoreEnum.CoreErrorCode.IPC_DISCONNECT);
                }
            }
        });
    }

    @Override // io.rong.imlib.chatroom.base.RongChatRoomClient
    @Deprecated
    public void setKVStatusListener(final RongChatRoomClient.KVStatusListener listener) {
        addKVStatusListener(listener);
    }

    @Override // io.rong.imlib.chatroom.base.RongChatRoomClient
    public boolean addKVStatusListener(final RongChatRoomClient.KVStatusListener listener) {
        if (listener == null) {
            return false;
        }
        return sKVStatusListeners.add(listener);
    }

    @Override // io.rong.imlib.chatroom.base.RongChatRoomClient
    public boolean removeKVStatusListener(final RongChatRoomClient.KVStatusListener listener) {
        return sKVStatusListeners.remove(listener);
    }

    private boolean checkKey(String key) {
        return !TextUtils.isEmpty(key) && key.length() <= 128 && key.matches(REG_KEY);
    }

    private boolean isValidRoomId(String roomId) {
        return !TextUtils.isEmpty(roomId) && roomId.length() <= 64;
    }

    private void setKVFilter(final RongChatRoomClient.KVFilter filter) {
        this.mKVFilter = filter;
    }

    void reJoinChatRoomWithCache() {
        ExecutorFactory.getInstance().getWorkExecutor().execute(new Runnable() { // from class: io.rong.imlib.chatroom.base.RongChatRoomClientImpl.23
            @Override // java.lang.Runnable
            public void run() {
                int size = RongChatRoomClientImpl.this.mRetryCRCache.size();
                if (size > 0) {
                    RLog.d(RongChatRoomClientImpl.TAG, "clear retry chatroom cache after connectivity available, cached size = " + size);
                    Iterator it = RongChatRoomClientImpl.this.mRetryCRCache.values().iterator();
                    while (it.hasNext()) {
                        ExecutorFactory.getInstance().getWorkExecutor().remove((ChatRoomCacheRunnable) it.next());
                    }
                    RongChatRoomClientImpl.this.mRetryCRCache.clear();
                }
                int size2 = RongChatRoomClientImpl.this.mChatRoomCache.size();
                if (size2 > 0) {
                    RLog.d(RongChatRoomClientImpl.TAG, "re-join chatroom after connectivity available, cached size = " + size2);
                    Iterator it2 = RongChatRoomClientImpl.this.mJoinChatRoomErrorCache.entrySet().iterator();
                    while (it2.hasNext()) {
                        RongChatRoomClientImpl.this.mChatRoomCache.remove(((Map.Entry) it2.next()).getKey());
                    }
                    Iterator it3 = RongChatRoomClientImpl.this.mChatRoomCache.values().iterator();
                    while (it3.hasNext()) {
                        ExecutorFactory.getInstance().getWorkExecutor().execute((ChatRoomCacheRunnable) it3.next());
                    }
                }
            }
        });
    }

    void removeChatRoomCacheRunnable(final String chatRoomId) {
        if (TextUtils.isEmpty(chatRoomId)) {
            return;
        }
        final ThreadPoolExecutor workExecutor = ExecutorFactory.getInstance().getWorkExecutor();
        workExecutor.execute(new Runnable() { // from class: io.rong.imlib.chatroom.base.RongChatRoomClientImpl.24
            @Override // java.lang.Runnable
            public void run() {
                RongChatRoomClientImpl.this.mChatRoomCache.remove(chatRoomId);
                Runnable runnable = (Runnable) RongChatRoomClientImpl.this.mRetryCRCache.remove(chatRoomId);
                if (runnable != null) {
                    workExecutor.remove(runnable);
                }
            }
        });
    }

    void onDisconnect() {
        ExecutorFactory.getInstance().getWorkExecutor().execute(new Runnable() { // from class: io.rong.imlib.chatroom.base.RongChatRoomClientImpl.25
            @Override // java.lang.Runnable
            public void run() {
                RongChatRoomClientImpl.this.mChatRoomCache.clear();
                Iterator it = RongChatRoomClientImpl.this.mRetryCRCache.values().iterator();
                while (it.hasNext()) {
                    ExecutorFactory.getInstance().getWorkExecutor().remove((ChatRoomCacheRunnable) it.next());
                }
                RongChatRoomClientImpl.this.mRetryCRCache.clear();
            }
        });
    }

    private static class SingletonHolder {
        static RongChatRoomClientImpl sInstance = new RongChatRoomClientImpl();

        private SingletonHolder() {
        }
    }

    private class ChatRoomCacheRunnable implements Runnable {
        String chatRoomId;
        boolean chatRoomIdExist;
        int count;
        String extra;
        int joinMode;
        boolean onceSuccess;

        ChatRoomCacheRunnable(String chatRoomId, int count, boolean chatRoomIdExist, int joinMode, String extra) {
            this.count = count;
            this.chatRoomId = chatRoomId;
            this.chatRoomIdExist = chatRoomIdExist;
            this.joinMode = joinMode;
            this.extra = extra;
        }

        @Override // java.lang.Runnable
        public void run() {
            RLog.d(RongChatRoomClientImpl.TAG, "re-join chatroom " + this);
            RongChatRoomClientImpl.this.mRetryCRCache.remove(this.chatRoomId);
            if (RongCoreClient.getInstance().getCurrentConnectionStatus().equals(IRongCoreListener.ConnectionStatusListener.ConnectionStatus.CONNECTED)) {
                try {
                    IpcCallbackProxy ipcCallbackProxy = new IpcCallbackProxy(null);
                    RongChatRoomClient.ChatRoomActionListener chatRoomActionListener = (RongChatRoomClient.ChatRoomActionListener) RongChatRoomClientImpl.sChatRoomActionListener.get();
                    if (chatRoomActionListener != null) {
                        chatRoomActionListener.onJoining(this.chatRoomId);
                    }
                    if (RongChatRoomClientImpl.sChatRoomAdvancedActionListenerProxy != null) {
                        RongChatRoomClientImpl.sChatRoomAdvancedActionListenerProxy.onJoining(this.chatRoomId);
                    }
                    String tag = FwLog.LogTag.A_REJOIN_CHATROOM_T.getTag();
                    Object[] objArr = new Object[3];
                    objArr[0] = this.chatRoomId;
                    objArr[1] = Boolean.valueOf(this.chatRoomIdExist);
                    objArr[2] = Integer.valueOf(this.onceSuccess ? -1 : this.count);
                    FwLog.write(4, 0, tag, "room_id|existed|count", objArr);
                    if (this.chatRoomIdExist) {
                        ChatRoomHelper.getInstance().joinExistChatRoom(this.chatRoomId, this.count, this.extra, RongChatRoomClientImpl.this.new JoinChatRoomCallback(ipcCallbackProxy, this.chatRoomId, this.count, ChatRoomHelper.getInstance().getJoinMultiChatRoomEnable(), this.chatRoomIdExist, true, this.joinMode, this.extra), true, this.joinMode);
                        return;
                    } else {
                        ChatRoomHelper.getInstance().reJoinChatRoom(this.chatRoomId, this.count, RongChatRoomClientImpl.this.new JoinChatRoomCallback(ipcCallbackProxy, this.chatRoomId, this.count, ChatRoomHelper.getInstance().getJoinMultiChatRoomEnable(), this.chatRoomIdExist, true, this.joinMode, this.extra), this.joinMode);
                        return;
                    }
                } catch (Exception e) {
                    FwLog.write(2, 0, FwLog.LogTag.A_REJOIN_CHATROOM_R.getTag(), "code|room_id|stacks", -1, this.chatRoomId, FwLog.stackToString(e));
                    RLog.e(RongChatRoomClientImpl.TAG, "ChatRoomCacheRunnable", e);
                    RLog.e(RongChatRoomClientImpl.TAG, "re-join chatroom exception");
                    return;
                }
            }
            RLog.e(RongChatRoomClientImpl.TAG, "re-join chatroom error : " + RongCoreClient.getInstance().getCurrentConnectionStatus());
        }

        public String toString() {
            return "ChatRoomCacheRunnable{chatRoomId='" + this.chatRoomId + "', count=" + this.count + ", onceSuccess=" + this.onceSuccess + ", chatRoomIdExist=" + this.chatRoomIdExist + ", state='" + RongCoreClient.getInstance().getCurrentConnectionStatus() + "'}";
        }
    }

    private class JoinChatRoomCallback<T> extends IRongCoreCallback.DefaultResultCallback<T> {
        private final String chatRoomId;
        private final boolean chatRoomIdExist;
        private final int count;
        private final String extra;
        private final boolean isRejoin;
        private final int joinMode;

        JoinChatRoomCallback(IpcCallbackProxy<T> ipcCallbackProxy, String chatRoomId, int count, boolean joinMultiCR, boolean chatRoomIdExist, boolean isRejoin, int joinMode, String extra) {
            super(ipcCallbackProxy);
            this.chatRoomId = chatRoomId;
            this.count = count;
            this.chatRoomIdExist = chatRoomIdExist;
            this.isRejoin = isRejoin;
            this.joinMode = joinMode;
            this.extra = extra;
            if (!joinMultiCR) {
                RongChatRoomClientImpl.this.mChatRoomCache.clear();
            }
            RongChatRoomClientImpl.this.mChatRoomCache.put(chatRoomId, RongChatRoomClientImpl.this.new ChatRoomCacheRunnable(chatRoomId, count, chatRoomIdExist, joinMode, extra));
            RLog.d(RongChatRoomClientImpl.TAG, this + "; joinMultiCR = " + joinMultiCR);
        }

        @Override // io.rong.imlib.IRongCoreCallback.DefaultResultCallback, io.rong.imlib.IChatRoomOperationCallback
        public void onComplete(int code, RemoteModelWrap remoteModelWrap) {
            String tag;
            super.onComplete(code, remoteModelWrap);
            if (this.isRejoin) {
                tag = FwLog.LogTag.A_REJOIN_CHATROOM_R.getTag();
            } else {
                tag = FwLog.LogTag.A_JOIN_CHATROOM_R.getTag();
            }
            FwLog.write(4, 0, tag, "code|room_id", 0, this.chatRoomId);
            RLog.d(RongChatRoomClientImpl.TAG, "onComplete: " + this);
            RongChatRoomClient.ChatRoomActionListener chatRoomActionListener = (RongChatRoomClient.ChatRoomActionListener) RongChatRoomClientImpl.sChatRoomActionListener.get();
            if (code == IRongCoreEnum.CoreErrorCode.RC_CHATROOM_RESET.getValue()) {
                RLog.i(RongChatRoomClientImpl.TAG, "Chat room reset,chatRoomId=" + this.chatRoomId);
                if (RongChatRoomClientImpl.sChatRoomAdvancedActionListenerProxy != null) {
                    RongChatRoomClientImpl.sChatRoomAdvancedActionListenerProxy.onReset(this.chatRoomId);
                }
            }
            ChatRoomCacheRunnable chatRoomCacheRunnable = (ChatRoomCacheRunnable) RongChatRoomClientImpl.this.mChatRoomCache.get(this.chatRoomId);
            if (chatRoomCacheRunnable != null) {
                chatRoomCacheRunnable.onceSuccess = true;
            }
            RongChatRoomClientImpl.this.mJoinChatRoomErrorCache.remove(this.chatRoomId);
            if (chatRoomActionListener != null) {
                chatRoomActionListener.onJoined(this.chatRoomId);
            }
            if (RongChatRoomClientImpl.sChatRoomAdvancedActionListenerProxy != null) {
                RongChatRoomClientImpl.sChatRoomAdvancedActionListenerProxy.onJoined(this.chatRoomId);
                RongChatRoomClientImpl.sChatRoomAdvancedActionListenerProxy.onJoined(this.chatRoomId, (JoinChatRoomResponse) remoteModelWrap.getContent());
            }
        }

        @Override // io.rong.imlib.IRongCoreCallback.DefaultResultCallback, io.rong.imlib.IChatRoomOperationCallback
        public void onFailure(final int errorCode) {
            String tag;
            super.onFailure(errorCode);
            if (this.isRejoin) {
                tag = FwLog.LogTag.A_REJOIN_CHATROOM_R.getTag();
            } else {
                tag = FwLog.LogTag.A_JOIN_CHATROOM_R.getTag();
            }
            FwLog.write(2, 0, tag, "code|room_id", Integer.valueOf(errorCode), this.chatRoomId);
            IRongCoreEnum.CoreErrorCode coreErrorCodeValueOf = IRongCoreEnum.CoreErrorCode.valueOf(errorCode);
            if (errorCode == IRongCoreEnum.CoreErrorCode.KICKED_FROM_CHATROOM.getValue()) {
                RongChatRoomClientImpl.this.mJoinChatRoomErrorCache.put(this.chatRoomId, Integer.valueOf(errorCode));
            }
            if (errorCode != IRongCoreEnum.CoreErrorCode.RC_CHATROOM_NOT_EXIST.getValue() && errorCode != IRongCoreEnum.CoreErrorCode.RC_CHATROOM_IS_FULL.getValue() && errorCode != IRongCoreEnum.CoreErrorCode.RC_OPERATION_BLOCKED.getValue() && errorCode != IRongCoreEnum.CoreErrorCode.KICKED_FROM_CHATROOM.getValue()) {
                if (!RongChatRoomClientImpl.this.mRetryCRCache.containsKey(this.chatRoomId)) {
                    RLog.e(RongChatRoomClientImpl.TAG, "join chatroom " + this.chatRoomId + " error: " + errorCode + ", re-join after 2s");
                    final ChatRoomCacheRunnable chatRoomCacheRunnable = RongChatRoomClientImpl.this.new ChatRoomCacheRunnable(this.chatRoomId, this.count, this.chatRoomIdExist, this.joinMode, this.extra);
                    RongChatRoomClientImpl.this.mRetryCRCache.put(this.chatRoomId, chatRoomCacheRunnable);
                    FwLog.write(5, 0, FwLog.LogTag.A_REJOIN_CHATROOM_S.getTag(), "retry_after", Long.valueOf(ExoPlayer.DEFAULT_DETACH_SURFACE_TIMEOUT_MS));
                    synchronized (this) {
                        if (RongChatRoomClientImpl.this.timer == null) {
                            RongChatRoomClientImpl.this.timer = new Timer("CHATROOM");
                        }
                    }
                    RongChatRoomClientImpl.this.timer.schedule(new TimerTask() { // from class: io.rong.imlib.chatroom.base.RongChatRoomClientImpl.JoinChatRoomCallback.1
                        @Override // java.util.TimerTask, java.lang.Runnable
                        public void run() {
                            ExecutorFactory.getInstance().getWorkExecutor().execute(chatRoomCacheRunnable);
                        }
                    }, ExoPlayer.DEFAULT_DETACH_SURFACE_TIMEOUT_MS);
                } else {
                    RLog.d(RongChatRoomClientImpl.TAG, "retry join chatroom " + this.chatRoomId + " exists");
                }
            } else {
                RLog.e(RongChatRoomClientImpl.TAG, "join chatroom " + this.chatRoomId + " error : " + coreErrorCodeValueOf);
            }
            RongChatRoomClient.ChatRoomActionListener chatRoomActionListener = (RongChatRoomClient.ChatRoomActionListener) RongChatRoomClientImpl.sChatRoomActionListener.get();
            if (chatRoomActionListener != null) {
                chatRoomActionListener.onError(this.chatRoomId, coreErrorCodeValueOf);
            }
            if (RongChatRoomClientImpl.sChatRoomAdvancedActionListenerProxy != null) {
                RongChatRoomClientImpl.sChatRoomAdvancedActionListenerProxy.onError(this.chatRoomId, coreErrorCodeValueOf);
            }
        }

        public String toString() {
            return "JoinChatRoomCallback{chatRoomId='" + this.chatRoomId + "', count=" + this.count + ", chatRoomIdExist=" + this.chatRoomIdExist + '}';
        }
    }

    static class MyBindResultCallback extends IRongCoreCallback.DefaultResultCallback<IRongCoreCallback.OperationCallback> {
        protected final String RTCRoomId;
        private final String chatRoomId;

        public MyBindResultCallback(String chatRoomId, String RTCRoomId, IpcCallbackProxy<IRongCoreCallback.OperationCallback> ipcCallbackProxy) {
            super(ipcCallbackProxy);
            this.chatRoomId = chatRoomId;
            this.RTCRoomId = RTCRoomId;
        }

        @Override // io.rong.imlib.IRongCoreCallback.DefaultResultCallback, io.rong.imlib.IChatRoomOperationCallback
        public void onComplete(int code, RemoteModelWrap remoteModelWrap) {
            FwLog.write(4, 0, FwLog.LogTag.A_BIND_CHATROOM_4_RTC_ROOM_R.getTag(), "code|room_id|rtc_room", Integer.valueOf(IRongCoreEnum.CoreErrorCode.IPC_DISCONNECT.getValue()), this.chatRoomId, this.RTCRoomId);
            super.onComplete(code, remoteModelWrap);
        }

        @Override // io.rong.imlib.IRongCoreCallback.DefaultResultCallback, io.rong.imlib.IChatRoomOperationCallback
        public void onFailure(int errorCode) {
            FwLog.write(2, 0, FwLog.LogTag.A_BIND_CHATROOM_4_RTC_ROOM_R.getTag(), "code|room_id|rtc_room|errorCode", Integer.valueOf(IRongCoreEnum.CoreErrorCode.IPC_DISCONNECT.getValue()), this.chatRoomId, this.RTCRoomId, Integer.valueOf(errorCode));
            super.onFailure(errorCode);
        }
    }

    static ChatRoomConfig chatRoomConfigForInterior() {
        return getInstanceForInterior().chatRoomConfig;
    }
}
