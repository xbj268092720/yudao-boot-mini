package io.rong.imlib.chatroom.base;

import android.content.Context;
import android.os.IBinder;
import androidx.media3.extractor.text.ttml.TtmlNode;
import com.alipay.sdk.m.u0.b;
import faceverify.a0;
import io.rong.imlib.IChatRoomEventListener;
import io.rong.imlib.IChatRoomHistoryMessageCallback;
import io.rong.imlib.IChatRoomOperationCallback;
import io.rong.imlib.IDataByBatchListener;
import io.rong.imlib.IMLibExtensionModuleIPC;
import io.rong.imlib.IOperationCallback;
import io.rong.imlib.IProgressResultCallback;
import io.rong.imlib.IResultCallback;
import io.rong.imlib.ISetChatRoomKVCallbackListener;
import io.rong.imlib.IStringCallback;
import io.rong.imlib.KVStatusDataByBatchListener;
import io.rong.imlib.NativeObject;
import io.rong.imlib.stats.StatsDataManager;
import java.util.List;
import java.util.Map;

/* loaded from: classes2.dex */
public class ChatRoomExtensionIPCModule implements IMLibExtensionModuleIPC {
    private static final String TAG = "ChatRoomExtensionModuleIPCManager";

    private static class SingletonHolder {
        static ChatRoomExtensionIPCModule sInstance = new ChatRoomExtensionIPCModule();

        private SingletonHolder() {
        }
    }

    public static ChatRoomExtensionIPCModule getInstance() {
        return SingletonHolder.sInstance;
    }

    private ChatRoomExtensionIPCModule() {
    }

    @Override // io.rong.imlib.IMLibExtensionModuleIPC
    public void onIPCProcessInit(Context context, NativeObject nativeObject) {
        ChatRoomNativeClient.getInstance().init(context, nativeObject);
    }

    @Override // io.rong.imlib.IMLibExtensionModuleIPC
    public Map onMethodCall(String className, String methodKey, Map param, NativeObject nativeObject) {
        if (methodKey.equals(MethodKey.METHOD_JOIN_EXIST_CHAT_ROOM)) {
            ChatRoomNativeClient.getInstance().joinExistChatRoom((String) param.get(TtmlNode.ATTR_ID), ((Integer) param.get("defMessageCount")).intValue(), IChatRoomOperationCallback.Stub.asInterface((IBinder) param.get("callback")), ((Boolean) param.get("keepMsg")).booleanValue(), nativeObject, ((Integer) param.get("joinMode")).intValue(), (String) param.get("extra"));
            return null;
        }
        if (methodKey.equals(MethodKey.METHOD_IS_MULTI_CHAT_ROOM_ENABLE)) {
            return ChatRoomNativeClient.getInstance().getJoinMultiChatRoomEnable();
        }
        if (methodKey.equals(MethodKey.METHOD_REJOIN_CHAT_ROOM)) {
            ChatRoomNativeClient.getInstance().reJoinChatRoom((String) param.get(TtmlNode.ATTR_ID), ((Integer) param.get("defMessageCount")).intValue(), IChatRoomOperationCallback.Stub.asInterface((IBinder) param.get("callback")), nativeObject, ((Integer) param.get("joinMode")).intValue(), (String) param.get("extra"));
            return null;
        }
        if (methodKey.equals(MethodKey.METHOD_JOIN_CHAT_ROOM)) {
            ChatRoomNativeClient.getInstance().joinChatRoom((String) param.get(TtmlNode.ATTR_ID), ((Integer) param.get("defMessageCount")).intValue(), IChatRoomOperationCallback.Stub.asInterface((IBinder) param.get("callback")), nativeObject, ((Integer) param.get("joinMode")).intValue(), (String) param.get("extra"));
            return null;
        }
        if (methodKey.equals(MethodKey.METHOD_BIND_CHAT_ROOM_4_RTC_ROOM)) {
            ChatRoomNativeClient.getInstance().bindChatRoom4RTCRoom((String) param.get("chatRoomId"), (String) param.get("rtcRoomId"), IChatRoomOperationCallback.Stub.asInterface((IBinder) param.get("callback")), nativeObject);
            return null;
        }
        if (methodKey.equals(MethodKey.METHOD_QUIT_CHAT_ROOM)) {
            ChatRoomNativeClient.getInstance().quitChatRoom((String) param.get(TtmlNode.ATTR_ID), (String) param.get("extra"), IOperationCallback.Stub.asInterface((IBinder) param.get("callback")), nativeObject);
            return null;
        }
        if (methodKey.equals(MethodKey.METHOD_DELETE_CHAT_ROOM_ENTRY)) {
            ChatRoomNativeClient.getInstance().deleteChatRoomEntry((String) param.get(a0.KEY_RES_9_KEY), (String) param.get(b.d), (String) param.get("chatRoomId"), ((Boolean) param.get("sendNotification")).booleanValue(), (String) param.get("notificationExtra"), ((Boolean) param.get("autoDelete")).booleanValue(), ((Boolean) param.get("isOverWrite")).booleanValue(), IOperationCallback.Stub.asInterface((IBinder) param.get("callback")), nativeObject);
            return null;
        }
        if (methodKey.equals(MethodKey.METHOD_SET_CHAT_ROOM_ENTRY)) {
            ChatRoomNativeClient.getInstance().setChatRoomEntry((String) param.get(a0.KEY_RES_9_KEY), (String) param.get(b.d), (String) param.get("chatRoomId"), ((Boolean) param.get("sendNotification")).booleanValue(), (String) param.get("notificationExtra"), ((Boolean) param.get("autoDelete")).booleanValue(), ((Boolean) param.get("isOverWrite")).booleanValue(), IOperationCallback.Stub.asInterface((IBinder) param.get("callback")), nativeObject);
            return null;
        }
        if (methodKey.equals(MethodKey.METHOD_GET_CHAT_ROOM_ENTRY)) {
            String str = (String) param.get(a0.KEY_RES_9_KEY);
            ChatRoomNativeClient.getInstance().getChatRoomEntry((String) param.get("chatRoomId"), str, IStringCallback.Stub.asInterface((IBinder) param.get("callback")), nativeObject);
            return null;
        }
        if (methodKey.equals(MethodKey.METHOD_GET_ALL_ENTRIES)) {
            ChatRoomNativeClient.getInstance().getAllChatRoomEntries((String) param.get("chatRoomId"), IDataByBatchListener.Stub.asInterface((IBinder) param.get("callback")), nativeObject);
            return null;
        }
        if (methodKey.equals(MethodKey.METHOD_SET_KV_STATUS_LISTENER)) {
            ChatRoomNativeClient.getInstance().setKvStatusListener(KVStatusDataByBatchListener.Stub.asInterface((IBinder) param.get("callback")));
            return null;
        }
        if (methodKey.equals(MethodKey.METHOD_GET_CHAT_ROOM_INFO)) {
            ChatRoomNativeClient.getInstance().getChatRoomInfo((String) param.get(TtmlNode.ATTR_ID), ((Integer) param.get(StatsDataManager.COUNT)).intValue(), ((Integer) param.get("order")).intValue(), IResultCallback.Stub.asInterface((IBinder) param.get("callback")), nativeObject);
            return null;
        }
        if (methodKey.equals(MethodKey.METHOD_GET_HISTORY_MESSAGES)) {
            ChatRoomNativeClient.getInstance().getChatRoomHistoryMessages((String) param.get("targetId"), ((Long) param.get("recordTime")).longValue(), ((Integer) param.get(StatsDataManager.COUNT)).intValue(), ((Integer) param.get("order")).intValue(), IChatRoomHistoryMessageCallback.Stub.asInterface((IBinder) param.get("callback")), nativeObject);
            return null;
        }
        if (methodKey.equals(MethodKey.METHOD_SET_CHAT_ROOM_EVENT_LISTENER)) {
            ChatRoomNativeClient.getInstance().setChatRoomEventListener(IChatRoomEventListener.Stub.asInterface((IBinder) param.get("callback")));
            return null;
        }
        if (methodKey.equals(MethodKey.METHOD_SET_ENTRIES)) {
            ChatRoomNativeClient.getInstance().setChatRoomEntries((String) param.get("chatRoomId"), (Map) param.get("chatRoomEntries"), ((Boolean) param.get("autoDelete")).booleanValue(), ((Boolean) param.get("overWrite")).booleanValue(), ISetChatRoomKVCallbackListener.Stub.asInterface((IBinder) param.get("callback")), nativeObject);
            return null;
        }
        if (methodKey.equals(MethodKey.METHOD_DELETE_ENTRIES)) {
            String str2 = (String) param.get("chatRoomId");
            boolean zBooleanValue = ((Boolean) param.get("overWrite")).booleanValue();
            ChatRoomNativeClient.getInstance().deleteChatRoomEntries(str2, (List) param.get("chatRoomEntries"), zBooleanValue, ISetChatRoomKVCallbackListener.Stub.asInterface((IBinder) param.get("callback")), nativeObject);
            return null;
        }
        if (methodKey.equals(MethodKey.METHOD_CLEAR_MESSAGES_AND_KV)) {
            ChatRoomNativeClient.getInstance().clearChatRoomMessagesAndKV((String) param.get("chatRoomId"), nativeObject);
            return null;
        }
        if (methodKey.equals(MethodKey.METHOD_SET_CHECK_CHAT_ROOM_DUPLICATE_MESSAGE)) {
            ChatRoomNativeClient.getInstance().setCheckChatRoomDuplicateMessage(((Boolean) param.get("enable")).booleanValue(), nativeObject);
            return null;
        }
        if (methodKey.equals(MethodKey.METHOD_SET_RECEIVE_MESSAGE_CONFIG)) {
            ChatRoomNativeClient.getInstance().setChatRoomsReceiveMessageConfig((List) param.get("configs"), IOperationCallback.Stub.asInterface((IBinder) param.get("callback")), nativeObject);
            return null;
        }
        if (!methodKey.equals(MethodKey.METHOD_GET_RECEIVE_MESSAGE_CONFIG)) {
            return null;
        }
        ChatRoomNativeClient.getInstance().getChatRoomsReceiveMessageConfig((List) param.get("chatRoomIds"), IProgressResultCallback.Stub.asInterface((IBinder) param.get("callback")), nativeObject);
        return null;
    }
}
