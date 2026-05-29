package io.rong.imlib.chatroom.base;

import android.os.RemoteException;
import androidx.media3.extractor.text.ttml.TtmlNode;
import com.alipay.sdk.m.u0.b;
import com.alipay.sdk.m.y.o;
import faceverify.a0;
import io.rong.imlib.IChatRoomEventListener;
import io.rong.imlib.IChatRoomHistoryMessageCallback;
import io.rong.imlib.IChatRoomOperationCallback;
import io.rong.imlib.IDataByBatchListener;
import io.rong.imlib.IOperationCallback;
import io.rong.imlib.IProgressResultCallback;
import io.rong.imlib.IResultCallback;
import io.rong.imlib.ISetChatRoomKVCallbackListener;
import io.rong.imlib.IStringCallback;
import io.rong.imlib.KVStatusDataByBatchListener;
import io.rong.imlib.RongCoreClient;
import io.rong.imlib.model.ChatRoomReceiveMessageConfig;
import io.rong.imlib.stats.StatsDataManager;
import java.util.HashMap;
import java.util.List;
import java.util.Map;

/* loaded from: classes2.dex */
class ChatRoomHelper {
    private ChatRoomHelper() {
    }

    private static class SingletonHolder {
        static ChatRoomHelper sInstance = new ChatRoomHelper();

        private SingletonHolder() {
        }
    }

    public static ChatRoomHelper getInstance() {
        return SingletonHolder.sInstance;
    }

    public void setCheckChatRoomDuplicateMessage(boolean enableCheck) throws RemoteException {
        HashMap map = new HashMap(1);
        map.put("enable", Boolean.valueOf(enableCheck));
        RongCoreClient.getInstance().doMethod(ChatRoomExtensionIPCModule.class.getName(), MethodKey.METHOD_SET_CHECK_CHAT_ROOM_DUPLICATE_MESSAGE, map);
    }

    public void joinExistChatRoom(final String id, int defMessageCount, String extra, final IChatRoomOperationCallback callback, boolean keepMsg, int joinMode) throws RemoteException {
        HashMap map = new HashMap();
        map.put(TtmlNode.ATTR_ID, id);
        map.put("defMessageCount", Integer.valueOf(defMessageCount));
        map.put("extra", extra);
        map.put("callback", callback);
        map.put("keepMsg", Boolean.valueOf(keepMsg));
        map.put("joinMode", Integer.valueOf(joinMode));
        RongCoreClient.getInstance().doMethod(ChatRoomExtensionIPCModule.class.getName(), MethodKey.METHOD_JOIN_EXIST_CHAT_ROOM, map);
    }

    public void reJoinChatRoom(final String id, int defMessageCount, final IChatRoomOperationCallback callback, int joinMode) throws RemoteException {
        HashMap map = new HashMap();
        map.put(TtmlNode.ATTR_ID, id);
        map.put("defMessageCount", Integer.valueOf(defMessageCount));
        map.put("callback", callback);
        map.put("joinMode", Integer.valueOf(joinMode));
        RongCoreClient.getInstance().doMethod(ChatRoomExtensionIPCModule.class.getName(), MethodKey.METHOD_REJOIN_CHAT_ROOM, map);
    }

    public void joinChatRoom(final String id, int defMessageCount, String extra, final IChatRoomOperationCallback callback, int joinMode) throws RemoteException {
        HashMap map = new HashMap();
        map.put(TtmlNode.ATTR_ID, id);
        map.put("defMessageCount", Integer.valueOf(defMessageCount));
        map.put("extra", extra);
        map.put("callback", callback);
        map.put("joinMode", Integer.valueOf(joinMode));
        RongCoreClient.getInstance().doMethod(ChatRoomExtensionIPCModule.class.getName(), MethodKey.METHOD_JOIN_CHAT_ROOM, map);
    }

    public void bindChatRoomWithRTCRoom(final String chatRoom, final String rtcRoom, final IChatRoomOperationCallback callback) throws RemoteException {
        HashMap map = new HashMap();
        map.put("chatRoomId", chatRoom);
        map.put("rtcRoomId", rtcRoom);
        map.put("callback", callback);
        RongCoreClient.getInstance().doMethod(ChatRoomExtensionIPCModule.class.getName(), MethodKey.METHOD_BIND_CHAT_ROOM_4_RTC_ROOM, map);
    }

    public boolean getJoinMultiChatRoomEnable() throws RemoteException {
        Map mapDoMethod = RongCoreClient.getInstance().doMethod(ChatRoomExtensionIPCModule.class.getName(), MethodKey.METHOD_IS_MULTI_CHAT_ROOM_ENABLE, new HashMap());
        if (mapDoMethod == null || mapDoMethod.get(o.c) == null) {
            return false;
        }
        return ((Boolean) mapDoMethod.get(o.c)).booleanValue();
    }

    public void quitChatRoom(final String id, final String extra, final IOperationCallback callback) throws RemoteException {
        HashMap map = new HashMap();
        map.put(TtmlNode.ATTR_ID, id);
        map.put("extra", extra);
        map.put("callback", callback);
        RongCoreClient.getInstance().doMethod(ChatRoomExtensionIPCModule.class.getName(), MethodKey.METHOD_QUIT_CHAT_ROOM, map);
    }

    public void deleteChatRoomEntry(String key, String value, String chatRoomId, boolean sendNotification, String notificationExtra, boolean autoDelete, boolean isOverWrite, IOperationCallback callback) throws RemoteException {
        HashMap map = new HashMap();
        map.put(a0.KEY_RES_9_KEY, key);
        map.put(b.d, value);
        map.put("chatRoomId", chatRoomId);
        map.put("sendNotification", Boolean.valueOf(sendNotification));
        map.put("notificationExtra", notificationExtra);
        map.put("autoDelete", Boolean.valueOf(autoDelete));
        map.put("isOverWrite", Boolean.valueOf(isOverWrite));
        map.put("callback", callback);
        RongCoreClient.getInstance().doMethod(ChatRoomExtensionIPCModule.class.getName(), MethodKey.METHOD_DELETE_CHAT_ROOM_ENTRY, map);
    }

    public void setChatRoomEntry(String key, String value, String chatRoomId, boolean sendNotification, String notificationExtra, boolean autoDelete, boolean isOverWrite, IOperationCallback callback) throws RemoteException {
        HashMap map = new HashMap();
        map.put(a0.KEY_RES_9_KEY, key);
        map.put(b.d, value);
        map.put("chatRoomId", chatRoomId);
        map.put("sendNotification", Boolean.valueOf(sendNotification));
        map.put("notificationExtra", notificationExtra);
        map.put("autoDelete", Boolean.valueOf(autoDelete));
        map.put("isOverWrite", Boolean.valueOf(isOverWrite));
        map.put("callback", callback);
        RongCoreClient.getInstance().doMethod(ChatRoomExtensionIPCModule.class.getName(), MethodKey.METHOD_SET_CHAT_ROOM_ENTRY, map);
    }

    public void getChatRoomEntry(String chatRoomId, String key, final IStringCallback callback) throws RemoteException {
        HashMap map = new HashMap();
        map.put(a0.KEY_RES_9_KEY, key);
        map.put("chatRoomId", chatRoomId);
        map.put("callback", callback);
        RongCoreClient.getInstance().doMethod(ChatRoomExtensionIPCModule.class.getName(), MethodKey.METHOD_GET_CHAT_ROOM_ENTRY, map);
    }

    public void getAllChatRoomEntries(String chatRoomId, final IDataByBatchListener callback) throws RemoteException {
        HashMap map = new HashMap();
        map.put("chatRoomId", chatRoomId);
        map.put("callback", callback);
        RongCoreClient.getInstance().doMethod(ChatRoomExtensionIPCModule.class.getName(), MethodKey.METHOD_GET_ALL_ENTRIES, map);
    }

    public void setKvStatusListener(KVStatusDataByBatchListener callback) throws RemoteException {
        HashMap map = new HashMap();
        map.put("callback", callback);
        RongCoreClient.getInstance().doMethod(ChatRoomExtensionIPCModule.class.getName(), MethodKey.METHOD_SET_KV_STATUS_LISTENER, map);
    }

    public void getChatRoomInfo(String id, int count, int order, final IResultCallback callback) throws RemoteException {
        HashMap map = new HashMap();
        map.put(TtmlNode.ATTR_ID, id);
        map.put(StatsDataManager.COUNT, Integer.valueOf(count));
        map.put("order", Integer.valueOf(order));
        map.put("callback", callback);
        RongCoreClient.getInstance().doMethod(ChatRoomExtensionIPCModule.class.getName(), MethodKey.METHOD_GET_CHAT_ROOM_INFO, map);
    }

    public void getChatroomHistoryMessages(String targetId, final long recordTime, int count, int order, final IChatRoomHistoryMessageCallback callback) throws RemoteException {
        HashMap map = new HashMap();
        map.put("targetId", targetId);
        map.put("recordTime", Long.valueOf(recordTime));
        map.put(StatsDataManager.COUNT, Integer.valueOf(count));
        map.put("order", Integer.valueOf(order));
        map.put("callback", callback);
        RongCoreClient.getInstance().doMethod(ChatRoomExtensionIPCModule.class.getName(), MethodKey.METHOD_GET_HISTORY_MESSAGES, map);
    }

    public void setChatRoomEventListener(IChatRoomEventListener listener) throws RemoteException {
        HashMap map = new HashMap();
        map.put("callback", listener);
        RongCoreClient.getInstance().doMethod(ChatRoomExtensionIPCModule.class.getName(), MethodKey.METHOD_SET_CHAT_ROOM_EVENT_LISTENER, map);
    }

    public void setChatRoomEntries(String chatRoomId, Map<String, String> chatRoomEntryMap, boolean autoDelete, boolean overWrite, ISetChatRoomKVCallbackListener callback) throws RemoteException {
        HashMap map = new HashMap();
        map.put("chatRoomId", chatRoomId);
        map.put("chatRoomEntries", chatRoomEntryMap);
        map.put("autoDelete", Boolean.valueOf(autoDelete));
        map.put("overWrite", Boolean.valueOf(overWrite));
        map.put("callback", callback);
        RongCoreClient.getInstance().doMethod(ChatRoomExtensionIPCModule.class.getName(), MethodKey.METHOD_SET_ENTRIES, map);
    }

    public void deleteChatRoomEntries(String roomId, List<String> chatRoomEntryList, boolean force, ISetChatRoomKVCallbackListener.Stub callback) throws RemoteException {
        HashMap map = new HashMap();
        map.put("chatRoomId", roomId);
        map.put("chatRoomEntries", chatRoomEntryList);
        map.put("overWrite", Boolean.valueOf(force));
        map.put("callback", callback);
        RongCoreClient.getInstance().doMethod(ChatRoomExtensionIPCModule.class.getName(), MethodKey.METHOD_DELETE_ENTRIES, map);
    }

    public void clearChatRoomMessagesAndKV(String roomId) throws RemoteException {
        HashMap map = new HashMap();
        map.put("chatRoomId", roomId);
        RongCoreClient.getInstance().doMethod(ChatRoomExtensionIPCModule.class.getName(), MethodKey.METHOD_CLEAR_MESSAGES_AND_KV, map);
    }

    public void setChatRoomsReceiveMessageConfig(List<ChatRoomReceiveMessageConfig> configs, final IOperationCallback callback) throws RemoteException {
        HashMap map = new HashMap();
        map.put("configs", configs);
        map.put("callback", callback);
        RongCoreClient.getInstance().doMethod(ChatRoomExtensionIPCModule.class.getName(), MethodKey.METHOD_SET_RECEIVE_MESSAGE_CONFIG, map);
    }

    public void getChatRoomsReceiveMessageConfig(List<String> chatRoomIds, IProgressResultCallback callback) throws RemoteException {
        HashMap map = new HashMap();
        map.put("chatRoomIds", chatRoomIds);
        map.put("callback", callback);
        RongCoreClient.getInstance().doMethod(ChatRoomExtensionIPCModule.class.getName(), MethodKey.METHOD_GET_RECEIVE_MESSAGE_CONFIG, map);
    }
}
