package io.rong.imlib;

import android.content.Context;
import android.text.TextUtils;
import io.rong.common.SystemUtils;
import io.rong.common.rlog.RLog;
import io.rong.imlib.IGetMessageReaderCallback;
import io.rong.imlib.IRongCoreCallback;
import io.rong.imlib.IRongCoreEnum;
import io.rong.imlib.IRongCoreListener;
import io.rong.imlib.ISendReadReceiptMessageCallback;
import io.rong.imlib.ModuleManager;
import io.rong.imlib.common.ExecutorFactory;
import io.rong.imlib.model.Conversation;
import io.rong.imlib.model.GroupMessageReader;
import io.rong.imlib.model.GroupReadReceiptInfoV2;
import io.rong.imlib.model.Message;
import io.rong.message.GroupReadReceiptV2Message;
import java.util.ArrayList;
import java.util.Collections;
import java.util.List;
import java.util.concurrent.CopyOnWriteArrayList;

/* loaded from: classes2.dex */
public class ReadReceiptV2Manager {
    private static final String TAG = "io.rong.imlib.ReadReceiptV2Manager";
    private static GroupReadReceiptV2Listener groupReadReceiptV2Listener;
    private IHandler mLibHandler;
    private ModuleManager.MessageRouter messageRouter;

    public static abstract class GroupReadReceiptV2Listener {
        public abstract void onMessageReceiptResponse(Conversation.ConversationType type, String targetId, String channelId, String messageUId, int readCount, int totalCount);

        public abstract void onReadReceiptReceived(Message message);
    }

    public interface IGetMessageReadUserListCallback {
        void onError(IRongCoreEnum.CoreErrorCode coreErrorCode);

        void onSuccess(int totalCount, List<GroupMessageReader> users);
    }

    /* synthetic */ ReadReceiptV2Manager(AnonymousClass1 anonymousClass1) {
        this();
    }

    public static GroupReadReceiptV2Listener getGroupReadReceiptV2Listener() {
        return groupReadReceiptV2Listener;
    }

    private ReadReceiptV2Manager() {
    }

    public static void setGroupReadReceiptV2Listener(GroupReadReceiptV2Listener listener) {
        groupReadReceiptV2Listener = listener;
    }

    public void init(Context context, IRongCoreListener.OnReceiveMessageListener listener, IHandler stub) {
        this.mLibHandler = stub;
    }

    static void handleReadReceiptMessage(final Message message) {
        if (message.getMessageDirection().equals(Message.MessageDirection.SEND) || getGroupReadReceiptV2Listener() == null) {
            return;
        }
        getGroupReadReceiptV2Listener().onReadReceiptReceived(message);
    }

    static void handleGroupReadReceiptV2Message(final Message message, IHandler handler) {
        if (message.getConversationType().equals(Conversation.ConversationType.GROUP)) {
            GroupReadReceiptV2Message groupReadReceiptV2Message = (GroupReadReceiptV2Message) message.getContent();
            String messageUId = groupReadReceiptV2Message.getMessageUId();
            int readCount = groupReadReceiptV2Message.getReadCount();
            int totalCount = groupReadReceiptV2Message.getTotalCount();
            if (TextUtils.isEmpty(messageUId)) {
                return;
            }
            try {
                Message messageByUid = handler.getMessageByUid(messageUId);
                if (messageByUid != null) {
                    GroupReadReceiptInfoV2 groupReadReceiptInfoV2 = messageByUid.getGroupReadReceiptInfoV2();
                    if (groupReadReceiptInfoV2 == null) {
                        groupReadReceiptInfoV2 = new GroupReadReceiptInfoV2();
                    }
                    groupReadReceiptInfoV2.setReadCount(readCount);
                    groupReadReceiptInfoV2.setTotalCount(totalCount);
                    if (groupReadReceiptInfoV2.getRespondUserIdList() == null) {
                        groupReadReceiptInfoV2.setRespondUserIdList(new ArrayList());
                    }
                    handler.updateReadReceiptRequestInfo(messageUId, groupReadReceiptInfoV2.toJSON().toString());
                    if (getGroupReadReceiptV2Listener() != null) {
                        getGroupReadReceiptV2Listener().onMessageReceiptResponse(message.getConversationType(), message.getTargetId(), message.getChannelId(), messageUId, readCount, totalCount);
                    }
                }
            } catch (Exception e) {
                RLog.e(TAG, "#handleCmdMessages", e);
            }
        }
    }

    private static final class SingletonHolder {
        private static final ReadReceiptV2Manager sInstance = new ReadReceiptV2Manager(null);

        private SingletonHolder() {
        }
    }

    public static ReadReceiptV2Manager getInstance() {
        return SingletonHolder.sInstance;
    }

    /* JADX INFO: Access modifiers changed from: private */
    public void runOnUiThread(Runnable runnable) {
        ExecutorFactory.getInstance().getMainHandler().post(runnable);
    }

    public void sendReadReceiptResponse(Conversation.ConversationType type, final String targetId, final String channelId, final List<Message> messageList, final IRongCoreCallback.OperationCallback callback) {
        if (LibParamsVerify.checkInvalid(LibParamsVerify.checkMessageList(messageList), callback)) {
            return;
        }
        if (!SystemUtils.isConversationTypeValid(type)) {
            if (callback != null) {
                callback.onError(IRongCoreEnum.CoreErrorCode.RC_INVALID_PARAMETER_CONVERSATION_TYPE);
                return;
            }
            return;
        }
        if (!SystemUtils.isTargetIdValid(targetId)) {
            if (callback != null) {
                callback.onError(IRongCoreEnum.CoreErrorCode.RC_INVALID_PARAMETER_TARGET_ID);
                return;
            }
            return;
        }
        if (!SystemUtils.isChannelIdValid(channelId)) {
            if (callback != null) {
                callback.onError(IRongCoreEnum.CoreErrorCode.RC_INVALID_PARAMETER_CHANNEL_ID);
                return;
            }
            return;
        }
        if (!Conversation.ConversationType.GROUP.equals(type)) {
            if (callback != null) {
                callback.onError(IRongCoreEnum.CoreErrorCode.RC_INVALID_PARAMETER_CONVERSATION_TYPE_NOT_SUPPORT);
                return;
            }
            return;
        }
        if (messageList == null || messageList.isEmpty()) {
            if (callback != null) {
                callback.onError(IRongCoreEnum.CoreErrorCode.RC_INVALID_PARAMETER_MESSAGE_LIST);
                return;
            }
            return;
        }
        if (this.mLibHandler == null) {
            if (callback != null) {
                callback.onError(IRongCoreEnum.CoreErrorCode.IPC_DISCONNECT);
                return;
            }
            return;
        }
        GroupReadReceiptVersion groupReadReceiptVersionValueOf = GroupReadReceiptVersion.UNKNOWN;
        try {
            groupReadReceiptVersionValueOf = GroupReadReceiptVersion.valueOf(this.mLibHandler.getCachedReadReceiptVersion());
        } catch (Exception e) {
            RLog.e(TAG, "sendReadReceiptResponse", e);
        }
        if (groupReadReceiptVersionValueOf != GroupReadReceiptVersion.GROUP_READ_RECEIPT_V1) {
            ExecutorFactory.getInstance().getWorkExecutor().execute(new AnonymousClass1(messageList, targetId, channelId, callback));
        } else if (callback != null) {
            callback.onError(IRongCoreEnum.CoreErrorCode.RC_GROUP_READ_RECEIPT_VERSION_NOT_SUPPORT);
        }
    }

    /* renamed from: io.rong.imlib.ReadReceiptV2Manager$1, reason: invalid class name */
    class AnonymousClass1 implements Runnable {
        final /* synthetic */ IRongCoreCallback.OperationCallback val$callback;
        final /* synthetic */ String val$channelId;
        final /* synthetic */ List val$messageList;
        final /* synthetic */ String val$targetId;

        AnonymousClass1(final List val$messageList, final String val$targetId, final String val$channelId, final IRongCoreCallback.OperationCallback val$callback) {
            this.val$messageList = val$messageList;
            this.val$targetId = val$targetId;
            this.val$channelId = val$channelId;
            this.val$callback = val$callback;
        }

        @Override // java.lang.Runnable
        public void run() {
            try {
                CopyOnWriteArrayList<Message> copyOnWriteArrayList = new CopyOnWriteArrayList();
                copyOnWriteArrayList.addAll(this.val$messageList);
                copyOnWriteArrayList.removeAll(Collections.singletonList(null));
                CopyOnWriteArrayList copyOnWriteArrayList2 = new CopyOnWriteArrayList();
                for (Message message : copyOnWriteArrayList) {
                    if (!TextUtils.isEmpty(message.getUId())) {
                        copyOnWriteArrayList2.add(message.getUId());
                    }
                }
                ReadReceiptV2Manager.this.mLibHandler.sendReadReceiptMessage(this.val$targetId, this.val$channelId, (String[]) copyOnWriteArrayList2.toArray(new String[copyOnWriteArrayList2.size()]), new ISendReadReceiptMessageCallback.Stub() { // from class: io.rong.imlib.ReadReceiptV2Manager.1.1
                    @Override // io.rong.imlib.ISendReadReceiptMessageCallback
                    public void onSuccess(String msgUId, long sendTime) {
                        try {
                            for (Message message2 : AnonymousClass1.this.val$messageList) {
                                GroupReadReceiptInfoV2 groupReadReceiptInfoV2 = message2.getGroupReadReceiptInfoV2();
                                if (groupReadReceiptInfoV2 == null) {
                                    groupReadReceiptInfoV2 = new GroupReadReceiptInfoV2();
                                    message2.setGroupReadReceiptInfoV2(groupReadReceiptInfoV2);
                                }
                                groupReadReceiptInfoV2.setHasRespond(true);
                                ReadReceiptV2Manager.this.mLibHandler.updateReadReceiptRequestInfo(message2.getUId(), groupReadReceiptInfoV2.toJSON().toString());
                            }
                            if (AnonymousClass1.this.val$callback != null) {
                                ReadReceiptV2Manager.this.runOnUiThread(new Runnable() { // from class: io.rong.imlib.ReadReceiptV2Manager.1.1.2
                                    @Override // java.lang.Runnable
                                    public void run() {
                                        AnonymousClass1.this.val$callback.onCallback();
                                    }
                                });
                            }
                        } catch (Exception e) {
                            RLog.e(ReadReceiptV2Manager.TAG, "sendReadReceiptResponse for new strategy", e);
                            if (AnonymousClass1.this.val$callback != null) {
                                ReadReceiptV2Manager.this.runOnUiThread(new Runnable() { // from class: io.rong.imlib.ReadReceiptV2Manager.1.1.1
                                    @Override // java.lang.Runnable
                                    public void run() {
                                        AnonymousClass1.this.val$callback.onFail(IRongCoreEnum.CoreErrorCode.IPC_DISCONNECT);
                                    }
                                });
                            }
                        }
                    }

                    @Override // io.rong.imlib.ISendReadReceiptMessageCallback
                    public void onError(final int code) {
                        if (AnonymousClass1.this.val$callback != null) {
                            ReadReceiptV2Manager.this.runOnUiThread(new Runnable() { // from class: io.rong.imlib.ReadReceiptV2Manager.1.1.3
                                @Override // java.lang.Runnable
                                public void run() {
                                    AnonymousClass1.this.val$callback.onError(IRongCoreEnum.CoreErrorCode.valueOf(code));
                                }
                            });
                        }
                    }
                });
            } catch (Exception e) {
                RLog.e(ReadReceiptV2Manager.TAG, "sendReadReceiptResponse for new strategy, exception : ", e);
            }
        }
    }

    public void getGroupMessageReaderList(final Message message, final IGetMessageReadUserListCallback callback) {
        if (message == null) {
            if (callback != null) {
                callback.onError(IRongCoreEnum.CoreErrorCode.RC_INVALID_PARAMETER_MESSAGE);
                return;
            }
            return;
        }
        Conversation.ConversationType conversationType = message.getConversationType();
        if (!Conversation.ConversationType.GROUP.equals(conversationType)) {
            if (callback != null) {
                callback.onError(IRongCoreEnum.CoreErrorCode.RC_INVALID_PARAMETER_CONVERSATION_TYPE_NOT_SUPPORT);
                return;
            }
            return;
        }
        if (SystemUtils.nonSupportSuperGroup(conversationType)) {
            if (callback != null) {
                callback.onError(IRongCoreEnum.CoreErrorCode.RC_ULTRA_GROUP_NOT_SUPPORT);
                return;
            }
            return;
        }
        String targetId = message.getTargetId();
        String channelId = message.getChannelId();
        if (!SystemUtils.isConversationTypeValid(conversationType)) {
            if (callback != null) {
                callback.onError(IRongCoreEnum.CoreErrorCode.RC_INVALID_PARAMETER_CONVERSATION_TYPE);
                return;
            }
            return;
        }
        if (!SystemUtils.isTargetIdValid(targetId)) {
            if (callback != null) {
                callback.onError(IRongCoreEnum.CoreErrorCode.RC_INVALID_PARAMETER_TARGET_ID);
                return;
            }
            return;
        }
        if (!SystemUtils.isChannelIdValid(channelId)) {
            if (callback != null) {
                callback.onError(IRongCoreEnum.CoreErrorCode.RC_INVALID_PARAMETER_CHANNEL_ID);
                return;
            }
            return;
        }
        GroupReadReceiptVersion groupReadReceiptVersionValueOf = GroupReadReceiptVersion.UNKNOWN;
        try {
            groupReadReceiptVersionValueOf = GroupReadReceiptVersion.valueOf(this.mLibHandler.getCachedReadReceiptVersion());
        } catch (Exception e) {
            RLog.e(TAG, "getGroupMessageReaderList", e);
        }
        if (groupReadReceiptVersionValueOf != GroupReadReceiptVersion.GROUP_READ_RECEIPT_V1) {
            ExecutorFactory.getInstance().getWorkExecutor().execute(new AnonymousClass2(callback, targetId, channelId, message));
        } else if (callback != null) {
            callback.onError(IRongCoreEnum.CoreErrorCode.RC_GROUP_READ_RECEIPT_VERSION_NOT_SUPPORT);
        }
    }

    /* renamed from: io.rong.imlib.ReadReceiptV2Manager$2, reason: invalid class name */
    class AnonymousClass2 implements Runnable {
        final /* synthetic */ IGetMessageReadUserListCallback val$callback;
        final /* synthetic */ String val$channelId;
        final /* synthetic */ Message val$message;
        final /* synthetic */ String val$targetId;

        AnonymousClass2(final IGetMessageReadUserListCallback val$callback, final String val$targetId, final String val$channelId, final Message val$message) {
            this.val$callback = val$callback;
            this.val$targetId = val$targetId;
            this.val$channelId = val$channelId;
            this.val$message = val$message;
        }

        @Override // java.lang.Runnable
        public void run() {
            if (ReadReceiptV2Manager.this.mLibHandler == null) {
                if (this.val$callback != null) {
                    ReadReceiptV2Manager.this.runOnUiThread(new Runnable() { // from class: io.rong.imlib.ReadReceiptV2Manager.2.1
                        @Override // java.lang.Runnable
                        public void run() {
                            AnonymousClass2.this.val$callback.onError(IRongCoreEnum.CoreErrorCode.IPC_DISCONNECT);
                        }
                    });
                }
            } else {
                try {
                    ReadReceiptV2Manager.this.mLibHandler.getMessageReadUserList(this.val$targetId, this.val$channelId, this.val$message.getUId(), new IGetMessageReaderCallback.Stub() { // from class: io.rong.imlib.ReadReceiptV2Manager.2.2
                        @Override // io.rong.imlib.IGetMessageReaderCallback
                        public void onSuccess(final int totalCount, final List<GroupMessageReader> users) {
                            try {
                                GroupReadReceiptInfoV2 groupReadReceiptInfoV2 = new GroupReadReceiptInfoV2();
                                if (users != null && !users.isEmpty()) {
                                    groupReadReceiptInfoV2.setTotalCount(totalCount);
                                    groupReadReceiptInfoV2.setReadCount(users.size());
                                    groupReadReceiptInfoV2.setRespondUserIdList(users);
                                    AnonymousClass2.this.val$message.setGroupReadReceiptInfoV2(groupReadReceiptInfoV2);
                                    ReadReceiptV2Manager.this.mLibHandler.updateReadReceiptRequestInfo(AnonymousClass2.this.val$message.getUId(), groupReadReceiptInfoV2.toJSON().toString());
                                    if (AnonymousClass2.this.val$callback != null) {
                                        ReadReceiptV2Manager.this.runOnUiThread(new Runnable() { // from class: io.rong.imlib.ReadReceiptV2Manager.2.2.3
                                            @Override // java.lang.Runnable
                                            public void run() {
                                                AnonymousClass2.this.val$callback.onSuccess(totalCount, users);
                                            }
                                        });
                                        return;
                                    }
                                    return;
                                }
                                Message messageByUid = ReadReceiptV2Manager.this.mLibHandler.getMessageByUid(AnonymousClass2.this.val$message.getUId());
                                if (messageByUid == null) {
                                    if (AnonymousClass2.this.val$callback != null) {
                                        ReadReceiptV2Manager.this.runOnUiThread(new Runnable() { // from class: io.rong.imlib.ReadReceiptV2Manager.2.2.1
                                            @Override // java.lang.Runnable
                                            public void run() {
                                                AnonymousClass2.this.val$callback.onSuccess(totalCount, users);
                                            }
                                        });
                                        return;
                                    }
                                    return;
                                }
                                GroupReadReceiptInfoV2 groupReadReceiptInfoV22 = messageByUid.getGroupReadReceiptInfoV2();
                                if (groupReadReceiptInfoV22 == null) {
                                    groupReadReceiptInfoV22 = new GroupReadReceiptInfoV2();
                                }
                                final int totalCount2 = groupReadReceiptInfoV22.getTotalCount();
                                final List<GroupMessageReader> respondUserIdList = groupReadReceiptInfoV22.getRespondUserIdList();
                                if (AnonymousClass2.this.val$callback != null) {
                                    ReadReceiptV2Manager.this.runOnUiThread(new Runnable() { // from class: io.rong.imlib.ReadReceiptV2Manager.2.2.2
                                        @Override // java.lang.Runnable
                                        public void run() {
                                            AnonymousClass2.this.val$callback.onSuccess(totalCount2, respondUserIdList);
                                        }
                                    });
                                }
                            } catch (Exception e) {
                                RLog.e(ReadReceiptV2Manager.TAG, "#handleCmdMessages", e);
                            }
                        }

                        @Override // io.rong.imlib.IGetMessageReaderCallback
                        public void onError(final int code) {
                            if (AnonymousClass2.this.val$callback != null) {
                                ReadReceiptV2Manager.this.runOnUiThread(new Runnable() { // from class: io.rong.imlib.ReadReceiptV2Manager.2.2.4
                                    @Override // java.lang.Runnable
                                    public void run() {
                                        AnonymousClass2.this.val$callback.onError(IRongCoreEnum.CoreErrorCode.valueOf(code));
                                    }
                                });
                            }
                        }
                    });
                } catch (Exception e) {
                    RLog.e(ReadReceiptV2Manager.TAG, "getGroupMessageReaderList, exception : ", e);
                }
            }
        }
    }

    public enum GroupReadReceiptVersion {
        UNKNOWN(-1),
        GROUP_READ_RECEIPT_V1(0),
        GROUP_READ_RECEIPT_V2(1),
        GROUP_READ_RECEIPT_V4(3),
        GROUP_READ_RECEIPT_V5(4);

        private int version;

        GroupReadReceiptVersion(int value) {
            this.version = value;
        }

        public int getVersion() {
            return this.version;
        }

        public static GroupReadReceiptVersion valueOf(int version) {
            for (GroupReadReceiptVersion groupReadReceiptVersion : values()) {
                if (version == groupReadReceiptVersion.getVersion()) {
                    return groupReadReceiptVersion;
                }
            }
            GroupReadReceiptVersion groupReadReceiptVersion2 = UNKNOWN;
            groupReadReceiptVersion2.version = version;
            return groupReadReceiptVersion2;
        }
    }
}
