package io.rong.imlib.chatroom.base;

import android.content.Context;
import android.os.RemoteException;
import android.text.TextUtils;
import com.alipay.sdk.m.y.o;
import io.rong.common.SystemUtils;
import io.rong.common.fwlog.FwLog;
import io.rong.common.fwlog.FwLogUtil;
import io.rong.common.rlog.RLog;
import io.rong.imlib.IChatRoomEventListener;
import io.rong.imlib.IChatRoomHistoryMessageCallback;
import io.rong.imlib.IChatRoomOperationCallback;
import io.rong.imlib.IDataByBatchListener;
import io.rong.imlib.IOperationCallback;
import io.rong.imlib.IProgressResultCallback;
import io.rong.imlib.IResultCallback;
import io.rong.imlib.IRongCoreEnum;
import io.rong.imlib.ISetChatRoomKVCallbackListener;
import io.rong.imlib.IStringCallback;
import io.rong.imlib.KVStatusDataByBatchListener;
import io.rong.imlib.MessageTag;
import io.rong.imlib.NativeClient;
import io.rong.imlib.NativeObject;
import io.rong.imlib.chatroom.message.ChatRoomKVNotiMessage;
import io.rong.imlib.model.ChatRoomInfo;
import io.rong.imlib.model.ChatRoomMemberInfo;
import io.rong.imlib.model.ChatRoomReceiveMessageConfig;
import io.rong.imlib.model.ChatroomKVChangeInfo;
import io.rong.imlib.model.ChatroomStatus;
import io.rong.imlib.model.Conversation;
import io.rong.imlib.model.JoinChatRoomResponse;
import io.rong.imlib.model.Message;
import io.rong.imlib.model.RemoteModelWrap;
import io.rong.imlib.model.RongListWrap;
import io.rong.imlib.navigation.NavigationCacheHelper;
import io.rong.imlib.navigation.NavigationClient;
import io.rong.imlib.navigation.NetDetection;
import java.util.ArrayList;
import java.util.Arrays;
import java.util.HashMap;
import java.util.Iterator;
import java.util.List;
import java.util.Map;
import java.util.Objects;
import java.util.concurrent.ConcurrentHashMap;
import java.util.concurrent.ScheduledThreadPoolExecutor;
import java.util.concurrent.TimeUnit;

/* loaded from: classes2.dex */
class ChatRoomNativeClient {
    private static final String TAG = "ChatRoomNativeClient";
    private ConcurrentHashMap<String, Boolean> chatRoomStatusMap;
    private ScheduledThreadPoolExecutor executorService;
    private IChatRoomEventListener mChatRoomEventListener;
    private Context mContext;
    private KVStatusListener mKVStatusListener;

    public interface KVStatusListener {
        default void onChatRoomKVChanged(String roomId, ChatroomKVChangeInfo[] changeInfos) {
        }

        void onChatRoomKVStatusChange(String roomId, Map<String, String> chatRoomKvMap);

        void onChatRoomKVStatusRemove(String roomId, Map<String, String> chatRoomKvMap);

        void onChatRoomKVStatusSync(String roomId);
    }

    ChatRoomNativeClient() {
    }

    private static class NativeClientHolder {
        private static final ChatRoomNativeClient client = new ChatRoomNativeClient();

        private NativeClientHolder() {
        }
    }

    public static ChatRoomNativeClient getInstance() {
        return NativeClientHolder.client;
    }

    public void init(Context context, NativeObject nativeObject) {
        this.chatRoomStatusMap = new ConcurrentHashMap<>();
        this.mContext = context;
        initThreadPool();
        setChatRoomStatusNotificationListener(nativeObject);
        initChatRoomEventListener(nativeObject);
    }

    private void initThreadPool() {
        ScheduledThreadPoolExecutor scheduledThreadPoolExecutor = new ScheduledThreadPoolExecutor(1, NativeClient.threadFactory("Get ChatRoomEntry", false));
        this.executorService = scheduledThreadPoolExecutor;
        scheduledThreadPoolExecutor.setKeepAliveTime(60L, TimeUnit.SECONDS);
        this.executorService.allowCoreThreadTimeOut(true);
    }

    private void setChatRoomStatusNotificationListener(final NativeObject nativeObject) {
        if (nativeObject == null) {
            RLog.e(TAG, "setChatRoomStatusNotificationListener NativeClient has not been initialized yet!");
        } else {
            nativeObject.SetChatRoomStatusNotificationListener(new NativeObject.StatusNotificationListener() { // from class: io.rong.imlib.chatroom.base.ChatRoomNativeClient.1
                @Override // io.rong.imlib.NativeObject.StatusNotificationListener
                public void OnStatusChanged(final String roomId) {
                    ChatRoomNativeClient.this.chatRoomStatusMap.put(roomId, true);
                    if (ChatRoomNativeClient.this.mKVStatusListener != null) {
                        ChatRoomNativeClient.this.mKVStatusListener.onChatRoomKVStatusSync(roomId);
                    }
                    ChatRoomNativeClient.this.getAllChatRoomStatus(roomId, new NativeClient.IResultCallback<HashMap<String, String>>() { // from class: io.rong.imlib.chatroom.base.ChatRoomNativeClient.1.1
                        @Override // io.rong.imlib.NativeClient.IResultCallback
                        public void onSuccess(HashMap<String, String> stringStringHashMap) {
                            if (ChatRoomNativeClient.this.mKVStatusListener == null || stringStringHashMap == null) {
                                return;
                            }
                            RLog.d(ChatRoomNativeClient.TAG, "OnKVChanged changeInfo: " + stringStringHashMap);
                            ChatRoomNativeClient.this.mKVStatusListener.onChatRoomKVStatusChange(roomId, stringStringHashMap);
                            ChatroomKVChangeInfo[] chatroomKVChangeInfoArr = new ChatroomKVChangeInfo[stringStringHashMap.size()];
                            int i = 0;
                            for (Map.Entry<String, String> entry : stringStringHashMap.entrySet()) {
                                ChatroomKVChangeInfo chatroomKVChangeInfo = new ChatroomKVChangeInfo();
                                chatroomKVChangeInfo.setRoomId(roomId);
                                chatroomKVChangeInfo.setKey(entry.getKey());
                                chatroomKVChangeInfo.setValue(entry.getValue());
                                chatroomKVChangeInfo.setIsDelete(false);
                                chatroomKVChangeInfoArr[i] = chatroomKVChangeInfo;
                                i++;
                            }
                            ChatRoomNativeClient.this.mKVStatusListener.onChatRoomKVChanged(roomId, chatroomKVChangeInfoArr);
                        }

                        @Override // io.rong.imlib.NativeClient.IResultCallback
                        public void onError(int code) {
                            RLog.d(ChatRoomNativeClient.TAG, "OnKVChanged sync error: " + code);
                        }
                    }, nativeObject);
                }

                @Override // io.rong.imlib.NativeObject.StatusNotificationListener
                public void OnKVChanged(ChatroomStatus[] chatRoomStatus) {
                    if (chatRoomStatus != null) {
                        RLog.d(ChatRoomNativeClient.TAG, "OnKVChanged changeInfo: " + Arrays.toString(chatRoomStatus));
                        if (ChatRoomNativeClient.this.mKVStatusListener != null) {
                            HashMap map = new HashMap();
                            HashMap map2 = new HashMap();
                            for (ChatroomStatus chatroomStatus : chatRoomStatus) {
                                if (chatroomStatus.getIsDelete()) {
                                    map2.put(chatroomStatus.getKey(), chatroomStatus.getValue());
                                } else {
                                    map.put(chatroomStatus.getKey(), chatroomStatus.getValue());
                                }
                            }
                            String roomId = chatRoomStatus[0].getRoomId();
                            if (map.size() > 0) {
                                ChatRoomNativeClient.this.mKVStatusListener.onChatRoomKVStatusChange(roomId, map);
                            }
                            if (map2.size() > 0) {
                                ChatRoomNativeClient.this.mKVStatusListener.onChatRoomKVStatusRemove(roomId, map2);
                            }
                            ChatroomKVChangeInfo[] chatroomKVChangeInfoArr = new ChatroomKVChangeInfo[chatRoomStatus.length];
                            for (int i = 0; i < chatRoomStatus.length; i++) {
                                chatroomKVChangeInfoArr[i] = ChatRoomNativeClient.this.getChatroomKVChangeInfo(chatRoomStatus[i]);
                            }
                            ChatRoomNativeClient.this.mKVStatusListener.onChatRoomKVChanged(roomId, chatroomKVChangeInfoArr);
                        }
                    }
                }
            });
        }
    }

    /* JADX INFO: Access modifiers changed from: private */
    public ChatroomKVChangeInfo getChatroomKVChangeInfo(ChatroomStatus chatRoomStatus) {
        ChatroomKVChangeInfo chatroomKVChangeInfo = new ChatroomKVChangeInfo();
        chatroomKVChangeInfo.setRoomId(chatRoomStatus.getRoomId());
        chatroomKVChangeInfo.setKey(chatRoomStatus.getKey());
        chatroomKVChangeInfo.setValue(chatRoomStatus.getValue());
        chatroomKVChangeInfo.setIsDelete(chatRoomStatus.getIsDelete());
        return chatroomKVChangeInfo;
    }

    public void joinExistChatRoom(final String id, int defMessageCount, final IChatRoomOperationCallback callback, boolean keepMsg, NativeObject nativeObject, int joinMode, String extra) {
        FwLog.write(4, 0, FwLog.LogTag.L_JOIN_CHATROOM_T.getTag(), "room_id|existed", id, true);
        try {
            if (nativeObject == null) {
                RLog.e(TAG, "joinExistChatRoom NativeClient has not been initialized yet!");
                return;
            }
            if (this.chatRoomStatusMap.get(id) == null) {
                this.chatRoomStatusMap.put(id, false);
            }
            nativeObject.JoinExistingChatroom(id, Conversation.ConversationType.CHATROOM.getValue(), defMessageCount, new NativeObject.JoinChatroomCallback() { // from class: io.rong.imlib.chatroom.base.ChatRoomNativeClient.2
                @Override // io.rong.imlib.NativeObject.JoinChatroomCallback
                public void operationComplete(int code, NativeObject.ChatroomInfo info) {
                    if (callback != null) {
                        try {
                            if (code == IRongCoreEnum.CoreErrorCode.RC_CHATROOM_RESET.getValue() && ChatRoomNativeClient.this.chatRoomStatusMap != null && ChatRoomNativeClient.this.chatRoomStatusMap.containsKey(id)) {
                                ChatRoomNativeClient.this.chatRoomStatusMap.put(id, false);
                            }
                            if (code != 0 && code != IRongCoreEnum.CoreErrorCode.RC_CHATROOM_RESET.getValue()) {
                                ChatRoomNativeClient.this.detectNaviIfNeedByChatroom(code);
                                FwLog.write(2, 0, FwLog.LogTag.L_JOIN_CHATROOM_R.getTag(), "code|room_id", Integer.valueOf(code), id);
                                callback.onFailure(code);
                                return;
                            }
                            FwLog.write(4, 0, FwLog.LogTag.L_JOIN_CHATROOM_R.getTag(), "code|room_id", Integer.valueOf(code), id);
                            callback.onComplete(code, ChatRoomNativeClient.this.convertToRemoteModel(info));
                        } catch (RemoteException e) {
                            FwLogUtil.handleRemoteException(e, NativeClient.getApplicationContext());
                        }
                    }
                }
            }, keepMsg, joinMode, extra == null ? "" : extra);
        } catch (RuntimeException e) {
            FwLogUtil.handleRuntimeException(e, NativeClient.getApplicationContext());
        }
    }

    public void reJoinChatRoom(final String id, int defMessageCount, final IChatRoomOperationCallback callback, NativeObject nativeObject, int joinMode, String extra) {
        FwLog.write(4, 0, FwLog.LogTag.L_REJOIN_CHATROOM_T.getTag(), "room_id", id);
        try {
            if (this.chatRoomStatusMap.get(id) == null) {
                this.chatRoomStatusMap.put(id, false);
            }
            int value = Conversation.ConversationType.CHATROOM.getValue();
            NativeObject.JoinChatroomCallback joinChatroomCallback = new NativeObject.JoinChatroomCallback() { // from class: io.rong.imlib.chatroom.base.ChatRoomNativeClient.3
                @Override // io.rong.imlib.NativeObject.JoinChatroomCallback
                public void operationComplete(int code, NativeObject.ChatroomInfo info) {
                    ChatRoomNativeClient.this.handlerOperationComplete(id, code, info, FwLog.LogTag.L_REJOIN_CHATROOM_R.getTag(), callback);
                }
            };
            if (extra == null) {
                extra = "";
            }
            nativeObject.JoinChatRoom(id, value, defMessageCount, true, joinChatroomCallback, joinMode, extra);
        } catch (RuntimeException e) {
            FwLogUtil.handleRuntimeException(e, NativeClient.getApplicationContext());
        }
    }

    /* JADX INFO: Access modifiers changed from: private */
    public void handlerOperationComplete(String id, int code, NativeObject.ChatroomInfo info, String tag, IChatRoomOperationCallback callback) {
        ConcurrentHashMap<String, Boolean> concurrentHashMap;
        if (callback != null) {
            try {
                if (code == IRongCoreEnum.CoreErrorCode.RC_CHATROOM_RESET.getValue() && (concurrentHashMap = this.chatRoomStatusMap) != null && concurrentHashMap.containsKey(id)) {
                    this.chatRoomStatusMap.put(id, false);
                }
                if (code != 0 && code != IRongCoreEnum.CoreErrorCode.RC_CHATROOM_RESET.getValue()) {
                    detectNaviIfNeedByChatroom(code);
                    FwLog.write(2, 0, tag, "code|room_id", Integer.valueOf(code), id);
                    RLog.e(TAG, "reJoinChatRoom " + code);
                    callback.onFailure(code);
                    return;
                }
                FwLog.write(4, 0, tag, "code|room_id", Integer.valueOf(code), id);
                RLog.d(TAG, "reJoinChatRoom " + id);
                callback.onComplete(code, convertToRemoteModel(info));
            } catch (RemoteException e) {
                FwLogUtil.handleRemoteException(e, NativeClient.getApplicationContext());
            }
        }
    }

    public void joinChatRoom(final String id, int defMessageCount, final IChatRoomOperationCallback callback, NativeObject nativeObject, int joinMode, String extra) {
        RLog.d(TAG, "joinChatRoom. id:" + id);
        try {
            FwLog.write(4, 0, FwLog.LogTag.L_JOIN_CHATROOM_T.getTag(), "room_id|existed", id, false);
            if (this.chatRoomStatusMap.get(id) == null) {
                this.chatRoomStatusMap.put(id, false);
            }
            int value = Conversation.ConversationType.CHATROOM.getValue();
            NativeObject.JoinChatroomCallback joinChatroomCallback = new NativeObject.JoinChatroomCallback() { // from class: io.rong.imlib.chatroom.base.ChatRoomNativeClient.4
                @Override // io.rong.imlib.NativeObject.JoinChatroomCallback
                public void operationComplete(int code, NativeObject.ChatroomInfo info) {
                    ChatRoomNativeClient.this.handlerOperationComplete(id, code, info, FwLog.LogTag.L_JOIN_CHATROOM_R.getTag(), callback);
                }
            };
            if (extra == null) {
                extra = "";
            }
            nativeObject.JoinChatRoom(id, value, defMessageCount, false, joinChatroomCallback, joinMode, extra);
        } catch (RuntimeException e) {
            FwLogUtil.handleRuntimeException(e, NativeClient.getApplicationContext());
        }
    }

    /* JADX INFO: Access modifiers changed from: private */
    public RemoteModelWrap convertToRemoteModel(NativeObject.ChatroomInfo info) {
        return new RemoteModelWrap(info != null ? new JoinChatRoomResponse(info.getCreateTime(), info.getMemberCount(), info.isAllChatroomBanned(), info.isCurrentUserBanned(), info.isCurrentChatroomBanned(), info.isCurrentChatroomInBannedWhitelist(), info.getJoinTime()) : null);
    }

    public void bindChatRoom4RTCRoom(final String chatRoom, final String rtcRoom, final IChatRoomOperationCallback callback, NativeObject nativeObject) {
        RLog.d(TAG, "bindChatRoom4RTCRoom. id:" + chatRoom + " rtcRoomId:" + rtcRoom);
        try {
            FwLog.write(4, 0, FwLog.LogTag.L_BIND_CHATROOM_4_RTC_ROOM_T.getTag(), "room_id|rtc_room_id", chatRoom, rtcRoom);
            if (this.chatRoomStatusMap.get(chatRoom) == null) {
                this.chatRoomStatusMap.put(chatRoom, false);
            }
            nativeObject.BindRTCRoomForChatroom(chatRoom, rtcRoom, new NativeObject.PublishAckListener() { // from class: io.rong.imlib.chatroom.base.ChatRoomNativeClient.5
                @Override // io.rong.imlib.NativeObject.PublishAckListener
                public void operationComplete(int code, String msgUId, long timestamp) {
                    if (callback != null) {
                        try {
                            if (code == 0) {
                                FwLog.write(4, 0, FwLog.LogTag.L_BIND_CHATROOM_4_RTC_ROOM_R.getTag(), "room_id|rtc_room_id", chatRoom, rtcRoom);
                                callback.onComplete(code, new RemoteModelWrap());
                            } else {
                                FwLog.write(2, 0, FwLog.LogTag.L_BIND_CHATROOM_4_RTC_ROOM_R.getTag(), "room_id|rtc_room_id|failed code", chatRoom, rtcRoom, Integer.valueOf(code));
                                callback.onFailure(code);
                            }
                        } catch (RemoteException e) {
                            FwLogUtil.handleRemoteException(e, NativeClient.getApplicationContext());
                        }
                    }
                }
            });
        } catch (RuntimeException e) {
            FwLogUtil.handleRuntimeException(e, NativeClient.getApplicationContext());
        }
    }

    public Map getJoinMultiChatRoomEnable() {
        HashMap map = new HashMap();
        try {
            map.put(o.c, Boolean.valueOf(NavigationCacheHelper.isJoinMChatroomEnabled(NativeClient.getApplicationContext())));
            return map;
        } catch (RuntimeException e) {
            FwLogUtil.handleRuntimeException(e, NativeClient.getApplicationContext());
            map.put(o.c, false);
            return map;
        }
    }

    public void quitChatRoom(final String id, String extra, final IOperationCallback callback, NativeObject nativeObject) {
        FwLog.write(4, 0, FwLog.LogTag.L_QUIT_CHATROOM_T.getTag(), "room_id", id);
        try {
            RLog.d(TAG, "quitChatRoom id: " + id);
            this.chatRoomStatusMap.remove(id);
            int value = Conversation.ConversationType.CHATROOM.getValue();
            NativeObject.PublishAckListener publishAckListener = new NativeObject.PublishAckListener() { // from class: io.rong.imlib.chatroom.base.ChatRoomNativeClient.6
                @Override // io.rong.imlib.NativeObject.PublishAckListener
                public void operationComplete(int code, String msgUId, long timestamp) {
                    if (callback != null) {
                        try {
                            if (code == 0) {
                                FwLog.write(4, 0, FwLog.LogTag.L_QUIT_CHATROOM_R.getTag(), "code|room_id", 0, id);
                                callback.onComplete();
                            } else {
                                FwLog.write(2, 0, FwLog.LogTag.L_QUIT_CHATROOM_R.getTag(), "code|room_id", Integer.valueOf(code), id);
                                callback.onFailure(code);
                            }
                        } catch (RemoteException e) {
                            FwLogUtil.handleRemoteException(e, NativeClient.getApplicationContext());
                        }
                    }
                }
            };
            if (extra == null) {
                extra = "";
            }
            nativeObject.QuitChatRoom(id, value, publishAckListener, extra);
            clearMessages(Conversation.ConversationType.CHATROOM, id, nativeObject);
        } catch (RuntimeException e) {
            FwLogUtil.handleRuntimeException(e, NativeClient.getApplicationContext());
        }
    }

    public void deleteChatRoomEntry(final String key, String value, final String chatRoomId, boolean sendNotification, String notificationExtra, boolean autoDelete, boolean isOverWrite, final IOperationCallback callback, NativeObject nativeObject) {
        FwLog.write(4, 0, FwLog.LogTag.L_REMOVE_CHATROOM_KV_T.getTag(), "roomId|key|value|notify|auto_del|isOverWrite", chatRoomId, key, value, Boolean.valueOf(sendNotification), Boolean.valueOf(autoDelete), Boolean.valueOf(isOverWrite));
        try {
            if (TextUtils.isEmpty(chatRoomId)) {
                FwLog.write(3, 0, FwLog.LogTag.L_REMOVE_CHATROOM_KV_R.getTag(), "roomId|key|code", chatRoomId, key, Integer.valueOf(IRongCoreEnum.CoreErrorCode.RC_INVALID_PARAMETER_TARGET_ID.code));
                if (callback != null) {
                    try {
                        callback.onFailure(IRongCoreEnum.CoreErrorCode.RC_INVALID_PARAMETER_TARGET_ID.code);
                        return;
                    } catch (RemoteException e) {
                        FwLogUtil.handleRemoteException(e, NativeClient.getApplicationContext());
                        return;
                    }
                }
                return;
            }
            if (!NavigationCacheHelper.isKvStorageEnabled(NativeClient.getApplicationContext())) {
                FwLog.write(3, 0, FwLog.LogTag.L_REMOVE_CHATROOM_KV_R.getTag(), "roomId|key|code", chatRoomId, key, Integer.valueOf(IRongCoreEnum.CoreErrorCode.KV_STORE_NOT_AVAILABLE.getValue()));
                if (callback != null) {
                    try {
                        callback.onFailure(IRongCoreEnum.CoreErrorCode.KV_STORE_NOT_AVAILABLE.getValue());
                        return;
                    } catch (RemoteException e2) {
                        FwLogUtil.handleRemoteException(e2, NativeClient.getApplicationContext());
                        return;
                    }
                }
                return;
            }
            NativeObject.StatusData statusData = getStatusData(key, value, autoDelete, isOverWrite);
            NativeObject.StatusNotification statusNotification = new NativeObject.StatusNotification();
            statusNotification.setAttributeFlag(0);
            statusNotification.setConversationType(Conversation.ConversationType.CHATROOM.getValue());
            statusNotification.setMessageContent(new String(ChatRoomKVNotiMessage.obtain(key, value, ChatRoomKVNotiMessage.NotificationType.TYPE_DELETE_KEY, notificationExtra).encode()));
            statusNotification.setNotifyAll(sendNotification);
            statusNotification.setObjectName(((MessageTag) ChatRoomKVNotiMessage.class.getAnnotation(MessageTag.class)).value());
            try {
                nativeObject.DeleteChatRoomStatus(chatRoomId, statusData, statusNotification, new NativeObject.PublishAckListener() { // from class: io.rong.imlib.chatroom.base.ChatRoomNativeClient.7
                    @Override // io.rong.imlib.NativeObject.PublishAckListener
                    public void operationComplete(int code, String msgUId, long sendTime) {
                        if (callback != null) {
                            try {
                                if (code == 0) {
                                    FwLog.write(4, 0, FwLog.LogTag.L_REMOVE_CHATROOM_KV_R.getTag(), "roomId|key|code", chatRoomId, key, 0);
                                    callback.onComplete();
                                } else {
                                    FwLog.write(3, 0, FwLog.LogTag.L_REMOVE_CHATROOM_KV_R.getTag(), "roomId|key|code", chatRoomId, key, Integer.valueOf(code));
                                    callback.onFailure(code);
                                }
                            } catch (RemoteException e3) {
                                FwLogUtil.handleRemoteException(e3, NativeClient.getApplicationContext());
                            }
                        }
                    }
                });
                return;
            } catch (RuntimeException e3) {
                e = e3;
            }
        } catch (RuntimeException e4) {
            e = e4;
        }
        e = e4;
        RLog.e(TAG, "deleteChatRoomEntry ", e);
        FwLogUtil.handleRuntimeException(e, NativeClient.getApplicationContext());
    }

    private static NativeObject.StatusData getStatusData(String key, String value, boolean autoDelete, boolean isOverWrite) {
        NativeObject.StatusData statusData = new NativeObject.StatusData();
        statusData.setKey(key);
        statusData.setValue(value);
        statusData.setAutoDelete(autoDelete);
        statusData.setOverwrite(isOverWrite);
        return statusData;
    }

    public void setChatRoomEntry(final String key, String value, final String chatRoomId, boolean sendNotification, String notificationExtra, boolean autoDelete, boolean isOverWrite, final IOperationCallback callback, NativeObject nativeObject) {
        FwLog.write(4, 0, FwLog.LogTag.L_SET_CHATROOM_KV_T.getTag(), "roomId|key|value|notify|auto_del|isOverWrite", chatRoomId, key, value, Boolean.valueOf(sendNotification), Boolean.valueOf(autoDelete), Boolean.valueOf(isOverWrite));
        try {
            if (!NavigationCacheHelper.isKvStorageEnabled(NativeClient.getApplicationContext())) {
                FwLog.write(3, 0, FwLog.LogTag.L_SET_CHATROOM_KV_R.getTag(), "roomId|key|code", chatRoomId, key, Integer.valueOf(IRongCoreEnum.CoreErrorCode.KV_STORE_NOT_AVAILABLE.getValue()));
                if (callback != null) {
                    try {
                        callback.onFailure(IRongCoreEnum.CoreErrorCode.KV_STORE_NOT_AVAILABLE.getValue());
                        return;
                    } catch (RemoteException e) {
                        FwLogUtil.handleRemoteException(e, NativeClient.getApplicationContext());
                        return;
                    }
                }
            }
            NativeObject.StatusData statusData = getStatusData(key, value, autoDelete, isOverWrite);
            NativeObject.StatusNotification statusNotification = new NativeObject.StatusNotification();
            statusNotification.setAttributeFlag(0);
            statusNotification.setConversationType(Conversation.ConversationType.CHATROOM.getValue());
            statusNotification.setMessageContent(new String(ChatRoomKVNotiMessage.obtain(key, value, ChatRoomKVNotiMessage.NotificationType.TYPE_SET_KEY, notificationExtra).encode()));
            statusNotification.setNotifyAll(sendNotification);
            statusNotification.setObjectName(((MessageTag) ChatRoomKVNotiMessage.class.getAnnotation(MessageTag.class)).value());
            try {
                nativeObject.SetChatRoomStatus(chatRoomId, statusData, statusNotification, new NativeObject.PublishAckListener() { // from class: io.rong.imlib.chatroom.base.ChatRoomNativeClient.8
                    @Override // io.rong.imlib.NativeObject.PublishAckListener
                    public void operationComplete(int code, String msgUId, long sendTime) {
                        if (callback != null) {
                            try {
                                if (code == 0) {
                                    FwLog.write(4, 0, FwLog.LogTag.L_SET_CHATROOM_KV_R.getTag(), "roomId|key|code", chatRoomId, key, Integer.valueOf(code));
                                    callback.onComplete();
                                } else {
                                    FwLog.write(3, 0, FwLog.LogTag.L_SET_CHATROOM_KV_R.getTag(), "roomId|key|code", chatRoomId, key, Integer.valueOf(code));
                                    callback.onFailure(code);
                                }
                            } catch (RemoteException e2) {
                                FwLogUtil.handleRemoteException(e2, NativeClient.getApplicationContext());
                            }
                        }
                    }
                });
            } catch (RuntimeException e2) {
                e = e2;
                RLog.e(TAG, "setChatRoomEntry - " + e.toString());
                FwLogUtil.handleRuntimeException(e, NativeClient.getApplicationContext());
            }
        } catch (RuntimeException e3) {
            e = e3;
        }
    }

    public void getChatRoomEntry(final String chatRoomId, final String key, final IStringCallback callback, final NativeObject nativeObject) {
        FwLog.write(4, 0, FwLog.LogTag.L_GET_CHATROOM_KV_T.getTag(), "roomId|key", chatRoomId, key);
        this.executorService.submit(new Runnable() { // from class: io.rong.imlib.chatroom.base.ChatRoomNativeClient.9
            @Override // java.lang.Runnable
            public void run() {
                int value;
                try {
                    String strGetChatRoomStatusByKey = "";
                    if (NavigationCacheHelper.isKvStorageEnabled(NativeClient.getApplicationContext())) {
                        if (ChatRoomNativeClient.this.chatRoomStatusMap.get(chatRoomId) == null) {
                            value = IRongCoreEnum.CoreErrorCode.KV_STORE_NOT_SYNC.getValue();
                        } else {
                            strGetChatRoomStatusByKey = nativeObject.GetChatRoomStatusByKey(chatRoomId, key);
                            value = TextUtils.isEmpty(strGetChatRoomStatusByKey) ? IRongCoreEnum.CoreErrorCode.KEY_NOT_EXIST.getValue() : 0;
                        }
                    } else {
                        value = IRongCoreEnum.CoreErrorCode.KV_STORE_NOT_AVAILABLE.getValue();
                    }
                    if (value == 0) {
                        FwLog.write(4, 0, FwLog.LogTag.L_GET_CHATROOM_KV_R.getTag(), "roomId|key|code|value", chatRoomId, key, 0, strGetChatRoomStatusByKey);
                        callback.onComplete(strGetChatRoomStatusByKey);
                    } else {
                        FwLog.write(3, 0, FwLog.LogTag.L_GET_CHATROOM_KV_R.getTag(), "roomId|key|code", chatRoomId, key, Integer.valueOf(value));
                        callback.onFailure(value);
                    }
                } catch (RemoteException e) {
                    RLog.e(ChatRoomNativeClient.TAG, "getChatRoomEntry - " + e.toString());
                    FwLogUtil.handleRemoteException(e, NativeClient.getApplicationContext());
                }
            }
        });
    }

    public void getAllChatRoomEntries(final String chatRoomId, final IDataByBatchListener callback, final NativeObject nativeObject) {
        FwLog.write(4, 0, FwLog.LogTag.L_GET_CHATROOM_ALL_KV_T.getTag(), "roomId", chatRoomId);
        if (callback == null) {
            return;
        }
        if (TextUtils.isEmpty(chatRoomId)) {
            try {
                callback.onError(IRongCoreEnum.CoreErrorCode.RC_INVALID_PARAMETER_TARGET_ID.getValue());
                return;
            } catch (RemoteException e) {
                RLog.e(TAG, "getAllChatRoomEntries error ", e);
                FwLogUtil.handleRemoteException(e, NativeClient.getApplicationContext());
                return;
            }
        }
        if (!NavigationCacheHelper.isKvStorageEnabled(NativeClient.getApplicationContext())) {
            try {
                int value = IRongCoreEnum.CoreErrorCode.KV_STORE_NOT_AVAILABLE.getValue();
                FwLog.write(3, 0, FwLog.LogTag.L_GET_CHATROOM_ALL_KV_R.getTag(), "roomId|code", chatRoomId, Integer.valueOf(value));
                callback.onError(value);
                return;
            } catch (RemoteException e2) {
                RLog.e(TAG, "getAllChatRoomEntries error ", e2);
                FwLogUtil.handleRemoteException(e2, NativeClient.getApplicationContext());
                return;
            }
        }
        this.executorService.submit(new Runnable() { // from class: io.rong.imlib.chatroom.base.ChatRoomNativeClient.10
            @Override // java.lang.Runnable
            public void run() {
                if ((ChatRoomNativeClient.this.chatRoomStatusMap == null || ChatRoomNativeClient.this.chatRoomStatusMap.isEmpty() || ChatRoomNativeClient.this.chatRoomStatusMap.get(chatRoomId) == null || !((Boolean) ChatRoomNativeClient.this.chatRoomStatusMap.get(chatRoomId)).booleanValue()) ? false : true) {
                    ChatRoomNativeClient.this.handleChatRoomEntriesByBatch(nativeObject.GetChatRoomStatus(chatRoomId), chatRoomId, callback);
                } else {
                    nativeObject.GetChatRoomKV(chatRoomId, new NativeObject.ChatroomKVCallback() { // from class: io.rong.imlib.chatroom.base.ChatRoomNativeClient.10.1
                        @Override // io.rong.imlib.NativeObject.ChatroomKVCallback
                        public void OnKVComplete(int code, ChatroomStatus[] chatroomStatus) {
                            if (code == 0) {
                                HashMap map = new HashMap();
                                if (chatroomStatus != null && chatroomStatus.length > 0) {
                                    for (ChatroomStatus chatroomStatus2 : chatroomStatus) {
                                        if (chatroomStatus2 != null) {
                                            map.put(chatroomStatus2.getKey(), chatroomStatus2.getValue());
                                        }
                                    }
                                }
                                ChatRoomNativeClient.this.handleChatRoomEntriesByBatch(map, chatRoomId, callback);
                                return;
                            }
                            try {
                                callback.onError(code);
                            } catch (RemoteException e3) {
                                FwLogUtil.handleRemoteException(e3, NativeClient.getApplicationContext());
                            }
                        }
                    });
                }
            }
        });
    }

    /* JADX INFO: Access modifiers changed from: private */
    public void handleChatRoomEntriesByBatch(HashMap<String, String> result, String chatRoomId, IDataByBatchListener callback) {
        if (result != null) {
            try {
                if (!result.isEmpty()) {
                    HashMap map = new HashMap();
                    for (Map.Entry<String, String> entry : result.entrySet()) {
                        map.put(entry.getKey(), entry.getValue());
                        if (map.size() % 50 == 0) {
                            FwLog.write(4, 0, FwLog.LogTag.L_GET_CHATROOM_ALL_KV_S.getTag(), "roomId|kv", chatRoomId, SystemUtils.mapToString(map));
                            callback.onProgress(map);
                            map.clear();
                        }
                    }
                    if (map.size() > 0) {
                        FwLog.write(4, 0, FwLog.LogTag.L_GET_CHATROOM_ALL_KV_S.getTag(), "roomId|kv", chatRoomId, SystemUtils.mapToString(map));
                        callback.onProgress(map);
                        map.clear();
                    }
                    FwLog.write(4, 0, FwLog.LogTag.L_GET_CHATROOM_ALL_KV_R.getTag(), "roomId|code|size", chatRoomId, 0, Integer.valueOf(result.size()));
                }
            } catch (RemoteException e) {
                RLog.e(TAG, "handleChatRoomEntriesByBatch error ", e);
                FwLogUtil.handleRemoteException(e, NativeClient.getApplicationContext());
                return;
            }
        }
        callback.onComplete();
    }

    void getAllChatRoomStatus(final String roomId, final NativeClient.IResultCallback<HashMap<String, String>> callback, final NativeObject nativeObject) {
        this.executorService.submit(new Runnable() { // from class: io.rong.imlib.chatroom.base.ChatRoomNativeClient.11
            @Override // java.lang.Runnable
            public void run() {
                if (NavigationCacheHelper.isKvStorageEnabled(NativeClient.getApplicationContext())) {
                    if (ChatRoomNativeClient.this.chatRoomStatusMap.get(roomId) != null) {
                        if (Objects.equals(ChatRoomNativeClient.this.chatRoomStatusMap.get(roomId), false)) {
                            callback.onError(IRongCoreEnum.CoreErrorCode.KV_STORE_NOT_SYNC.getValue());
                            return;
                        } else {
                            callback.onSuccess(nativeObject.GetChatRoomStatus(roomId));
                            return;
                        }
                    }
                    callback.onError(IRongCoreEnum.CoreErrorCode.NOT_IN_CHATROOM.getValue());
                    return;
                }
                callback.onError(IRongCoreEnum.CoreErrorCode.KV_STORE_NOT_AVAILABLE.getValue());
            }
        });
    }

    public void getChatRoomInfo(final String id, int count, int order, final IResultCallback callback, NativeObject nativeObject) {
        try {
            if (nativeObject == null) {
                RLog.e(TAG, "getChatRoomInfo NativeClient has not been initialized yet!");
                return;
            }
            if (TextUtils.isEmpty(id)) {
                try {
                    callback.onFailure(IRongCoreEnum.CoreErrorCode.RC_INVALID_PARAMETER_TARGET_ID.getValue());
                } catch (RemoteException e) {
                    FwLogUtil.handleRemoteException(e, NativeClient.getApplicationContext());
                }
            }
            nativeObject.QueryChatroomInfo(id, count, order, new NativeObject.ChatroomInfoListener() { // from class: io.rong.imlib.chatroom.base.ChatRoomNativeClient.12
                @Override // io.rong.imlib.NativeObject.ChatroomInfoListener
                public void OnSuccess(int members, NativeObject.UserInfo[] users) {
                    ArrayList arrayList = new ArrayList();
                    if (users != null) {
                        for (NativeObject.UserInfo userInfo : users) {
                            ChatRoomMemberInfo chatRoomMemberInfo = new ChatRoomMemberInfo();
                            chatRoomMemberInfo.setUserId(userInfo.getUserId());
                            chatRoomMemberInfo.setJoinTime(userInfo.getJoinTime());
                            arrayList.add(chatRoomMemberInfo);
                        }
                    }
                    ChatRoomInfo chatRoomInfo = new ChatRoomInfo();
                    chatRoomInfo.setChatRoomId(id);
                    chatRoomInfo.setTotalMemberCount(members);
                    chatRoomInfo.setMemberInfo(arrayList);
                    if (callback != null) {
                        try {
                            callback.onComplete(new RemoteModelWrap(chatRoomInfo));
                        } catch (RemoteException e2) {
                            FwLogUtil.handleRemoteException(e2, NativeClient.getApplicationContext());
                        }
                    }
                }

                @Override // io.rong.imlib.NativeObject.ChatroomInfoListener
                public void OnError(int status) {
                    IResultCallback iResultCallback = callback;
                    if (iResultCallback != null) {
                        try {
                            iResultCallback.onFailure(status);
                        } catch (RemoteException e2) {
                            FwLogUtil.handleRemoteException(e2, NativeClient.getApplicationContext());
                        }
                    }
                }
            });
        } catch (RuntimeException e2) {
            FwLogUtil.handleRuntimeException(e2, NativeClient.getApplicationContext());
        }
    }

    public void getChatRoomHistoryMessages(String targetId, long recordTime, int count, int order, final IChatRoomHistoryMessageCallback callback, NativeObject nativeObject) {
        try {
            RLog.i(TAG, "getChatroomHistoryMessages. targetId:" + targetId + "; recordTime:" + recordTime);
            try {
                if (NavigationClient.getInstance().isChatroomHistoryEnabled(NativeClient.getApplicationContext())) {
                    nativeObject.GetChatroomHistoryMessage(targetId, recordTime, count, order, new NativeObject.HistoryMessageListener() { // from class: io.rong.imlib.chatroom.base.ChatRoomNativeClient.13
                        @Override // io.rong.imlib.NativeObject.HistoryMessageListener
                        public void onReceived(NativeObject.Message[] messages, long timestamp, boolean hasMsg) {
                            ArrayList arrayList = new ArrayList();
                            if (messages != null && messages.length > 0) {
                                for (NativeObject.Message message : messages) {
                                    arrayList.add(NativeClient.convertMessage(message));
                                }
                            }
                            if (callback != null) {
                                try {
                                    if (arrayList.size() == 0) {
                                        callback.onComplete(null, timestamp);
                                    } else {
                                        callback.onComplete(new RemoteModelWrap(RongListWrap.obtain(arrayList, Message.class)), timestamp);
                                    }
                                } catch (RemoteException e) {
                                    FwLogUtil.handleRemoteException(e, NativeClient.getApplicationContext());
                                }
                            }
                        }

                        @Override // io.rong.imlib.NativeObject.HistoryMessageListener
                        public void onError(int status) {
                            IChatRoomHistoryMessageCallback iChatRoomHistoryMessageCallback = callback;
                            if (iChatRoomHistoryMessageCallback != null) {
                                try {
                                    iChatRoomHistoryMessageCallback.onFailure(status);
                                } catch (RemoteException e) {
                                    FwLogUtil.handleRemoteException(e, NativeClient.getApplicationContext());
                                }
                            }
                        }
                    }, "");
                } else {
                    if (callback == null) {
                        return;
                    }
                    try {
                        callback.onFailure(IRongCoreEnum.CoreErrorCode.ROAMING_SERVICE_UNAVAILABLE_CHATROOM.getValue());
                    } catch (RemoteException e) {
                        FwLogUtil.handleRemoteException(e, NativeClient.getApplicationContext());
                    }
                }
            } catch (RuntimeException e2) {
                e = e2;
                FwLogUtil.handleRuntimeException(e, NativeClient.getApplicationContext());
            }
        } catch (RuntimeException e3) {
            e = e3;
        }
    }

    public void setKvStatusListener(final KVStatusDataByBatchListener kVStatusListener) {
        this.mKVStatusListener = new KVStatusListener() { // from class: io.rong.imlib.chatroom.base.ChatRoomNativeClient.14
            @Override // io.rong.imlib.chatroom.base.ChatRoomNativeClient.KVStatusListener
            public void onChatRoomKVChanged(String roomId, ChatroomKVChangeInfo[] changeInfos) {
                KVStatusDataByBatchListener kVStatusDataByBatchListener = kVStatusListener;
                if (kVStatusDataByBatchListener != null) {
                    try {
                        kVStatusDataByBatchListener.onChatRoomKVChanged(roomId, changeInfos);
                    } catch (RemoteException e) {
                        FwLogUtil.handleRemoteException(e, NativeClient.getApplicationContext());
                    }
                }
            }

            @Override // io.rong.imlib.chatroom.base.ChatRoomNativeClient.KVStatusListener
            public void onChatRoomKVStatusSync(String roomId) {
                KVStatusDataByBatchListener kVStatusDataByBatchListener = kVStatusListener;
                if (kVStatusDataByBatchListener != null) {
                    try {
                        kVStatusDataByBatchListener.onDataSync(roomId);
                    } catch (RemoteException e) {
                        e.printStackTrace();
                    }
                }
            }

            @Override // io.rong.imlib.chatroom.base.ChatRoomNativeClient.KVStatusListener
            public void onChatRoomKVStatusChange(String roomId, Map<String, String> chatRoomKvMap) {
                if (kVStatusListener != null) {
                    try {
                        HashMap map = new HashMap();
                        if (chatRoomKvMap != null && chatRoomKvMap.size() > 0) {
                            for (Map.Entry<String, String> entry : chatRoomKvMap.entrySet()) {
                                map.put(entry.getKey(), entry.getValue());
                                if (map.size() % 50 == 0) {
                                    kVStatusListener.onProgressDataChange(map);
                                    map.clear();
                                }
                            }
                            if (map.size() > 0) {
                                kVStatusListener.onProgressDataChange(map);
                                map.clear();
                            }
                        }
                        kVStatusListener.onCompleteDataChange(roomId);
                    } catch (RemoteException e) {
                        RLog.e(ChatRoomNativeClient.TAG, "setKvStatusListener StatusDidChange Exception ", e);
                        FwLogUtil.handleRemoteException(e, NativeClient.getApplicationContext());
                    }
                }
            }

            @Override // io.rong.imlib.chatroom.base.ChatRoomNativeClient.KVStatusListener
            public void onChatRoomKVStatusRemove(String roomId, Map<String, String> chatRoomKvMap) {
                if (kVStatusListener != null) {
                    try {
                        HashMap map = new HashMap();
                        if (chatRoomKvMap != null && chatRoomKvMap.size() > 0) {
                            for (Map.Entry<String, String> entry : chatRoomKvMap.entrySet()) {
                                String value = entry.getValue();
                                if (value != null && value.length() > 4096) {
                                    value = entry.getValue().substring(0, 4096);
                                }
                                map.put(entry.getKey(), value);
                                if (map.size() % 50 == 0) {
                                    kVStatusListener.onProgressDataRemove(map);
                                    map.clear();
                                }
                            }
                            if (map.size() > 0) {
                                kVStatusListener.onProgressDataRemove(map);
                                map.clear();
                            }
                        }
                        kVStatusListener.onCompleteDataRemove(roomId);
                    } catch (RemoteException e) {
                        RLog.e(ChatRoomNativeClient.TAG, "setKvStatusListener StatusDidRemove Exception ", e);
                        FwLogUtil.handleRemoteException(e, NativeClient.getApplicationContext());
                    }
                }
            }
        };
    }

    private boolean clearMessages(Conversation.ConversationType conversationType, String targetId, NativeObject nativeObject) {
        if (conversationType == null || TextUtils.isEmpty(targetId)) {
            RLog.e(TAG, "Abnormal conversationType or targetId parameter。");
            return false;
        }
        return nativeObject.ClearMessages(conversationType.getValue(), targetId, false, "");
    }

    public void initChatRoomEventListener(NativeObject nativeObject) {
        if (nativeObject == null) {
            RLog.e(TAG, "initChatRoomEventListener NativeClient has not been initialized yet!");
        } else {
            nativeObject.SetChatroomEventListener(new NativeObject.ChatroomEventListener() { // from class: io.rong.imlib.chatroom.base.ChatRoomNativeClient.15
                @Override // io.rong.imlib.NativeObject.ChatroomEventListener
                public void OnChatroomDestroyed(String roomId, int type) {
                    if (ChatRoomNativeClient.this.mChatRoomEventListener != null) {
                        try {
                            if (ChatRoomNativeClient.this.chatRoomStatusMap != null) {
                                ChatRoomNativeClient.this.chatRoomStatusMap.remove(roomId);
                            }
                            ChatRoomNativeClient.this.mChatRoomEventListener.onDestroyed(roomId, type);
                        } catch (RemoteException e) {
                            RLog.e(ChatRoomNativeClient.TAG, MethodKey.METHOD_SET_CHAT_ROOM_EVENT_LISTENER, e);
                        }
                    }
                }
            });
        }
    }

    public void setChatRoomEventListener(IChatRoomEventListener listener) {
        this.mChatRoomEventListener = listener;
    }

    /* JADX INFO: Access modifiers changed from: private */
    public void detectNaviIfNeedByChatroom(final int error) {
        if (IRongCoreEnum.CoreErrorCode.KICKED_FROM_CHATROOM.getValue() == error || IRongCoreEnum.CoreErrorCode.RC_CHATROOM_NOT_EXIST.getValue() == error || IRongCoreEnum.CoreErrorCode.RC_CHATROOM_IS_FULL.getValue() == error || IRongCoreEnum.CoreErrorCode.RC_CHATROOM_ILLEGAL_ARGUMENT.getValue() == error || IRongCoreEnum.CoreErrorCode.PARAMETER_ERROR.getValue() == error) {
            return;
        }
        NetDetection.detectNavi(this.mContext, true, new NetDetection.DetectionCallback() { // from class: io.rong.imlib.chatroom.base.ChatRoomNativeClient.16
            @Override // io.rong.imlib.navigation.NetDetection.DetectionCallback
            public void onError() {
            }

            @Override // io.rong.imlib.navigation.NetDetection.DetectionCallback
            public void onSuccess(String navi, String ip, String net2) {
                FwLog.write(2, 0, FwLog.LogTag.L_DETECT_CHATROOM_S.getTag(), "code|navi|ip|net", Integer.valueOf(error), navi, ip, net2);
            }
        });
    }

    public void setChatRoomEntries(String chatRoomId, Map<String, String> chatRoomEntryMap, boolean autoDelete, boolean overWrite, final ISetChatRoomKVCallbackListener callback, NativeObject nativeObject) {
        if (callback == null) {
            return;
        }
        if (!NavigationCacheHelper.isKvStorageEnabled(NativeClient.getApplicationContext())) {
            try {
                callback.onError(IRongCoreEnum.CoreErrorCode.KV_STORE_NOT_AVAILABLE.getValue(), new HashMap());
                return;
            } catch (RemoteException e) {
                FwLogUtil.handleRemoteException(e, NativeClient.getApplicationContext());
                return;
            }
        }
        if (chatRoomEntryMap == null || chatRoomEntryMap.isEmpty()) {
            try {
                callback.onError(IRongCoreEnum.CoreErrorCode.INVALID_PARAMETER_ENTRIES.getValue(), new HashMap());
                return;
            } catch (RemoteException e2) {
                FwLogUtil.handleRemoteException(e2, NativeClient.getApplicationContext());
                return;
            }
        }
        try {
            int size = chatRoomEntryMap.size();
            ArrayList arrayList = new ArrayList(size);
            for (Map.Entry<String, String> entry : chatRoomEntryMap.entrySet()) {
                arrayList.add(getStatusData(entry.getKey(), entry.getValue(), autoDelete, overWrite));
            }
            NativeObject.StatusData[] statusDataArr = (NativeObject.StatusData[]) arrayList.toArray(new NativeObject.StatusData[size]);
            NativeObject.StatusNotification statusNotification = new NativeObject.StatusNotification();
            statusNotification.setNotifyAll(false);
            nativeObject.SetChatRoomKV(chatRoomId, statusDataArr, statusNotification, new NativeObject.SetChatroomKVCallback() { // from class: io.rong.imlib.chatroom.base.ChatRoomNativeClient.17
                @Override // io.rong.imlib.NativeObject.SetChatroomKVCallback
                public void OnKVComplete(int code, HashMap<String, String> failedKV) {
                    ChatRoomNativeClient.handleKvComplete(code, failedKV, callback);
                }
            });
        } catch (RuntimeException e3) {
            RLog.e(TAG, "SetChatRoomKV - " + e3.toString());
            FwLogUtil.handleRuntimeException(e3, NativeClient.getApplicationContext());
        }
    }

    public void deleteChatRoomEntries(String chatRoomId, List<String> chatRoomEntryList, boolean force, final ISetChatRoomKVCallbackListener callback, NativeObject nativeObject) {
        if (callback == null) {
            return;
        }
        if (!NavigationCacheHelper.isKvStorageEnabled(NativeClient.getApplicationContext())) {
            try {
                callback.onError(IRongCoreEnum.CoreErrorCode.KV_STORE_NOT_AVAILABLE.getValue(), new HashMap());
                return;
            } catch (RemoteException e) {
                FwLogUtil.handleRemoteException(e, NativeClient.getApplicationContext());
                return;
            }
        }
        if (chatRoomEntryList == null || chatRoomEntryList.isEmpty()) {
            try {
                callback.onError(IRongCoreEnum.CoreErrorCode.INVALID_PARAMETER_ENTRIES.getValue(), new HashMap());
                return;
            } catch (RemoteException e2) {
                FwLogUtil.handleRemoteException(e2, NativeClient.getApplicationContext());
                return;
            }
        }
        try {
            int size = chatRoomEntryList.size();
            ArrayList arrayList = new ArrayList(size);
            for (String str : chatRoomEntryList) {
                NativeObject.StatusData statusData = new NativeObject.StatusData();
                statusData.setKey(str);
                statusData.setOverwrite(force);
                arrayList.add(statusData);
            }
            NativeObject.StatusData[] statusDataArr = (NativeObject.StatusData[]) arrayList.toArray(new NativeObject.StatusData[size]);
            NativeObject.StatusNotification statusNotification = new NativeObject.StatusNotification();
            statusNotification.setNotifyAll(false);
            nativeObject.DeleteChatRoomKV(chatRoomId, statusDataArr, statusNotification, new NativeObject.SetChatroomKVCallback() { // from class: io.rong.imlib.chatroom.base.ChatRoomNativeClient.18
                @Override // io.rong.imlib.NativeObject.SetChatroomKVCallback
                public void OnKVComplete(int code, HashMap<String, String> failedKV) {
                    ChatRoomNativeClient.handleKvComplete(code, failedKV, callback);
                }
            });
        } catch (RuntimeException e3) {
            RLog.e(TAG, "deleteChatRoomEntries - " + e3.toString());
            FwLogUtil.handleRuntimeException(e3, NativeClient.getApplicationContext());
        }
    }

    /* JADX INFO: Access modifiers changed from: private */
    public static void handleKvComplete(int code, HashMap<String, String> failedKV, ISetChatRoomKVCallbackListener callback) {
        try {
            if (code == 0) {
                callback.onSuccess();
            } else {
                callback.onError(code, failedKV);
            }
        } catch (RemoteException e) {
            FwLogUtil.handleRemoteException(e, NativeClient.getApplicationContext());
        }
    }

    public boolean clearChatRoomMessagesAndKV(String roomId, NativeObject nativeObject) {
        if (TextUtils.isEmpty(roomId)) {
            return false;
        }
        boolean zClearChatroomMessageAndKV = nativeObject.ClearChatroomMessageAndKV(roomId, true, true);
        RLog.d(TAG, "clearChatRoomMessagesAndKV. result:" + zClearChatroomMessageAndKV);
        return zClearChatroomMessageAndKV;
    }

    public boolean setCheckChatRoomDuplicateMessage(boolean enable, NativeObject nativeObject) {
        int iSetDuplicateMessageConfig = nativeObject.SetDuplicateMessageConfig(new int[]{Conversation.ConversationType.CHATROOM.getValue()}, 1, enable);
        RLog.d(TAG, "setCheckChatRoomDuplicateMessage. result:" + iSetDuplicateMessageConfig);
        return iSetDuplicateMessageConfig == 0;
    }

    public void setChatRoomsReceiveMessageConfig(List<ChatRoomReceiveMessageConfig> configs, IOperationCallback callback, NativeObject nativeObject) {
        NativeObject.ChatroomMessagePullInfo[] chatroomMessagePullInfoArr = new NativeObject.ChatroomMessagePullInfo[configs.size()];
        for (int i = 0; i < configs.size(); i++) {
            NativeObject.ChatroomMessagePullInfo chatroomMessagePullInfo = new NativeObject.ChatroomMessagePullInfo();
            chatroomMessagePullInfo.setRoomId(configs.get(i).getChatRoomId());
            chatroomMessagePullInfo.setPullType(configs.get(i).getLevelValue());
            chatroomMessagePullInfoArr[i] = chatroomMessagePullInfo;
        }
        int iSetChatroomPullMessageType = nativeObject.SetChatroomPullMessageType(chatroomMessagePullInfoArr);
        try {
            if (iSetChatroomPullMessageType == 0) {
                callback.onComplete();
            } else {
                callback.onFailure(iSetChatroomPullMessageType);
            }
        } catch (RemoteException e) {
            FwLogUtil.handleRemoteException(e, NativeClient.getApplicationContext());
        }
    }

    public void getChatRoomsReceiveMessageConfig(List<String> chatRoomIds, final IProgressResultCallback callback, NativeObject nativeObject) {
        nativeObject.GetChatroomPullMessageType((String[]) chatRoomIds.toArray(new String[0]), new NativeObject.ChatroomPullMessageTypeCallback() { // from class: io.rong.imlib.chatroom.base.ChatRoomNativeClient.19
            @Override // io.rong.imlib.NativeObject.ChatroomPullMessageTypeCallback
            public void OnSuccess(NativeObject.ChatroomMessagePullInfo[] infos) {
                ArrayList arrayList = new ArrayList();
                if (infos != null && infos.length > 0) {
                    for (NativeObject.ChatroomMessagePullInfo chatroomMessagePullInfo : infos) {
                        ChatRoomReceiveMessageConfig chatRoomReceiveMessageConfig = new ChatRoomReceiveMessageConfig();
                        chatRoomReceiveMessageConfig.setChatRoomId(chatroomMessagePullInfo.getRoomId());
                        chatRoomReceiveMessageConfig.setLevelValue(chatroomMessagePullInfo.getPullType());
                        arrayList.add(chatRoomReceiveMessageConfig);
                    }
                }
                ChatRoomNativeClient.this.handleProgressResultCallbackComplete(arrayList, callback);
            }

            @Override // io.rong.imlib.NativeObject.ChatroomPullMessageTypeCallback
            public void OnError(int code) {
                try {
                    callback.onFailure(code);
                } catch (RemoteException e) {
                    FwLogUtil.handleRemoteException(e, NativeClient.getApplicationContext());
                }
            }
        });
    }

    /* JADX INFO: Access modifiers changed from: private */
    public void handleProgressResultCallbackComplete(List list, IProgressResultCallback callback) {
        if (callback == null) {
            return;
        }
        if (list != null) {
            try {
                try {
                    if (!list.isEmpty()) {
                        ArrayList arrayList = new ArrayList();
                        Iterator it = list.iterator();
                        while (it.hasNext()) {
                            arrayList.add(it.next());
                            if (arrayList.size() >= 10) {
                                callback.onNext(arrayList);
                                arrayList.clear();
                            }
                        }
                        if (arrayList.size() > 0) {
                            callback.onNext(arrayList);
                            arrayList.clear();
                        }
                    }
                } catch (RemoteException e) {
                    e.printStackTrace();
                    return;
                }
            } catch (RemoteException e2) {
                e2.printStackTrace();
                return;
            } catch (RuntimeException unused) {
                callback.onFailure(IRongCoreEnum.CoreErrorCode.IPC_DISCONNECT.getValue());
                return;
            }
        }
        callback.onComplete();
    }
}
