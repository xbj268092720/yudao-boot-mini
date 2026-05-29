package io.rong.imlib.chatroom.base;

import io.rong.imlib.IRongCoreCallback;
import io.rong.imlib.IRongCoreEnum;
import io.rong.imlib.model.ChatRoomConfig;
import io.rong.imlib.model.ChatRoomInfo;
import io.rong.imlib.model.ChatRoomMemberAction;
import io.rong.imlib.model.ChatRoomMemberActionModel;
import io.rong.imlib.model.ChatRoomMemberBanEvent;
import io.rong.imlib.model.ChatRoomMemberBlockEvent;
import io.rong.imlib.model.ChatRoomReceiveMessageConfig;
import io.rong.imlib.model.ChatRoomSyncEvent;
import io.rong.imlib.model.ChatroomKVChangeInfo;
import io.rong.imlib.model.JoinChatRoomResponse;
import java.util.List;
import java.util.Map;

/* loaded from: classes2.dex */
public abstract class RongChatRoomClient {
    private static final String TAG = "RongChatRoomClient";

    public interface ChatRoomActionListener {
        void onError(String chatRoomId, IRongCoreEnum.CoreErrorCode code);

        void onJoined(String chatRoomId);

        void onJoining(String chatRoomId);

        void onQuited(String chatRoomId);
    }

    public interface ChatRoomAdvancedActionListener {
        void onDestroyed(String chatRoomId, IRongCoreEnum.ChatRoomDestroyType type);

        void onError(String chatRoomId, IRongCoreEnum.CoreErrorCode code);

        @Deprecated
        void onJoined(String chatRoomId);

        default void onJoined(String chatRoomId, JoinChatRoomResponse joinChatRoomResponse) {
        }

        void onJoining(String chatRoomId);

        void onQuited(String chatRoomId);

        void onReset(String chatRoomId);
    }

    public interface ChatRoomMemberActionListener {
        default void onMemberChange(ChatRoomMemberActionModel model) {
        }

        void onMemberChange(List<ChatRoomMemberAction> chatRoomMemberActions, String roomId);
    }

    public interface ChatRoomNotifyEventListener {
        void onChatRoomNotifyBan(ChatRoomMemberBanEvent event);

        void onChatRoomNotifyBlock(ChatRoomMemberBlockEvent event);

        void onChatRoomNotifyMultiLoginSync(ChatRoomSyncEvent event);
    }

    public interface KVFilter {
        Map<String, String> filterKVGetAllMap(String roomId, Map<String, String> chatRoomKvMap);

        Map<String, String> filterKVRemoveMap(String roomId, Map<String, String> chatRoomKvMap);

        Map<String, String> filterKVUpdateMap(String roomId, Map<String, String> chatRoomKvMap);

        void onKVSync(String roomId);
    }

    public interface KVStatusExListener extends KVStatusListener {
        void onChatRoomKVChange(String roomId, ChatroomKVChangeInfo[] changeInfos);
    }

    public interface KVStatusListener {
        void onChatRoomKVRemove(String roomId, Map<String, String> chatRoomKvMap);

        void onChatRoomKVSync(String roomId);

        void onChatRoomKVUpdate(String roomId, Map<String, String> chatRoomKvMap);
    }

    private void getChatRoomsReceiveMessageConfig(List<String> chatRoomIds, IRongCoreCallback.ResultCallback<List<ChatRoomReceiveMessageConfig>> callback) {
    }

    private void setChatRoomsReceiveMessageConfig(List<ChatRoomReceiveMessageConfig> configs, IRongCoreCallback.OperationCallback callback) {
    }

    public abstract boolean addKVStatusListener(final KVStatusListener listener);

    public abstract void bindChatRoomWithRTCRoom(String chatRoomId, String RTCRoomId, IRongCoreCallback.OperationCallback callback);

    public abstract void deleteChatRoomEntries(String roomId, List<String> chatRoomEntryList, boolean force, IRongCoreCallback.SetChatRoomKVCallback callback);

    public abstract void forceRemoveChatRoomEntry(final String chatRoomId, final String key, final boolean sendNotification, final String notificationExtra, final IRongCoreCallback.OperationCallback callback);

    public abstract void forceSetChatRoomEntry(final String chatRoomId, final String key, final String value, final boolean sendNotification, final boolean autoDelete, final String notificationExtra, final IRongCoreCallback.OperationCallback callback);

    public abstract void getAllChatRoomEntries(final String chatRoomId, final IRongCoreCallback.ResultCallback<Map<String, String>> callback);

    public abstract void getChatRoomEntry(final String chatRoomId, final String key, final IRongCoreCallback.ResultCallback<Map<String, String>> callback);

    public abstract void getChatRoomInfo(final String chatRoomId, final int defMemberCount, final ChatRoomInfo.ChatRoomMemberOrder order, final IRongCoreCallback.ResultCallback<ChatRoomInfo> callback);

    public abstract void getChatroomHistoryMessages(final String targetId, final long recordTime, final int count, final IRongCoreEnum.TimestampOrder order, final IRongCoreCallback.IChatRoomHistoryMessageCallback callback);

    @Deprecated
    public abstract void joinChatRoom(final String chatRoomId, final int defMessageCount, final IRongCoreCallback.OperationCallback callback);

    @Deprecated
    public abstract void joinChatRoom(final String chatRoomId, final int defMessageCount, final String extra, final IRongCoreCallback.OperationCallback callback);

    @Deprecated
    public abstract void joinExistChatRoom(final String chatRoomId, final int defMessageCount, final IRongCoreCallback.OperationCallback callback);

    public abstract void joinExistChatRoom(final String chatRoomId, final int defMessageCount, final IRongCoreCallback.ResultCallback<JoinChatRoomResponse> callback);

    public abstract void joinExistChatRoom(final String chatRoomId, final int defMessageCount, final String extra, final IRongCoreCallback.ResultCallback<JoinChatRoomResponse> callback);

    public abstract void quitChatRoom(final String chatRoomId, final IRongCoreCallback.OperationCallback callback);

    public abstract void quitChatRoom(final String chatRoomId, final String extra, final IRongCoreCallback.OperationCallback callback);

    public abstract void removeChatRoomEntry(final String chatRoomId, final String key, final boolean sendNotification, final String notificationExtra, final IRongCoreCallback.OperationCallback callback);

    public abstract boolean removeKVStatusListener(final KVStatusListener listener);

    public abstract void setChatRoomEntries(String chatRoomId, Map<String, String> chatRoomEntryMap, boolean autoDelete, boolean overWrite, IRongCoreCallback.SetChatRoomKVCallback callback);

    public abstract void setChatRoomEntry(final String chatRoomId, final String key, final String value, final boolean sendNotification, final boolean autoDelete, final String notificationExtra, final IRongCoreCallback.OperationCallback callback);

    public abstract void setCheckChatRoomDuplicateMessage(boolean enableCheck);

    @Deprecated
    public abstract void setKVStatusListener(final KVStatusListener listener);

    public static RongChatRoomClient getInstance() {
        return RongChatRoomClientImpl.getInstanceForInterior();
    }

    public static void setChatRoomActionListener(ChatRoomActionListener listener) {
        RongChatRoomClientImpl.setChatRoomActionListenerForInterior(listener);
    }

    @Deprecated
    public static void setChatRoomAdvancedActionListener(final ChatRoomAdvancedActionListener listener) {
        RongChatRoomClientImpl.setChatRoomAdvancedActionListenerForInterior(listener);
    }

    public static ChatRoomMemberActionListener getChatRoomMemberListener() {
        return RongChatRoomClientImpl.getChatRoomMemberListenerForInterior();
    }

    public static void addChatRoomAdvanceActionListener(final ChatRoomAdvancedActionListener listener) {
        RongChatRoomClientImpl.addChatRoomAdvanceActionListenerForInterior(listener);
    }

    public static void removeChatRoomAdvanceActionListener(final ChatRoomAdvancedActionListener listener) {
        RongChatRoomClientImpl.removeChatRoomAdvanceActionListenerForInterior(listener);
    }

    public static void addChatRoomNotifyEventListener(final ChatRoomNotifyEventListener listener) {
        RongChatRoomClientImpl.addChatRoomNotifyEventListenerForInterior(listener);
    }

    public static void removeChatRoomNotifyEventListener(final ChatRoomNotifyEventListener listener) {
        RongChatRoomClientImpl.removeChatRoomNotifyEventListenerForInterior(listener);
    }

    public static void setChatRoomMemberListener(ChatRoomMemberActionListener listener) {
        RongChatRoomClientImpl.setChatRoomMemberListenerForInterior(listener);
    }

    public enum JoinMode {
        COMMON(0),
        RTC(1);

        private int value;

        JoinMode(int value) {
            this.value = value;
        }

        public int getValue() {
            return this.value;
        }

        public static JoinMode setValue(int code) {
            for (JoinMode joinMode : values()) {
                if (code == joinMode.getValue()) {
                    return joinMode;
                }
            }
            return COMMON;
        }
    }

    public static ChatRoomConfig chatRoomConfig() {
        return RongChatRoomClientImpl.chatRoomConfigForInterior();
    }
}
