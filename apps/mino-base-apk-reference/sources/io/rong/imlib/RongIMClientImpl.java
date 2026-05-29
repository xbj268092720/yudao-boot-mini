package io.rong.imlib;

import android.app.Activity;
import io.rong.common.fwlog.FwLog;
import io.rong.common.rlog.RLogReporter;
import io.rong.imlib.IRongCallback;
import io.rong.imlib.IRongCoreCallback;
import io.rong.imlib.IRongCoreEnum;
import io.rong.imlib.IRongCoreListener;
import io.rong.imlib.RongCommonDefine;
import io.rong.imlib.RongIMClient;
import io.rong.imlib.chatroom.base.RongChatRoomClient;
import io.rong.imlib.cs.CustomServiceConfig;
import io.rong.imlib.cs.CustomServiceManager;
import io.rong.imlib.cs.ICustomServiceListener;
import io.rong.imlib.cs.base.RongCustomServiceClient;
import io.rong.imlib.cs.model.CSCustomServiceInfo;
import io.rong.imlib.discussion.base.RongDiscussionClient;
import io.rong.imlib.discussion.model.Discussion;
import io.rong.imlib.location.RealTimeLocationConstant;
import io.rong.imlib.location.RealTimeLocationType;
import io.rong.imlib.location.base.RongLocationClient;
import io.rong.imlib.model.ChatRoomInfo;
import io.rong.imlib.model.ConnectOption;
import io.rong.imlib.model.Conversation;
import io.rong.imlib.model.ConversationStatus;
import io.rong.imlib.model.DownloadInfo;
import io.rong.imlib.model.Message;
import io.rong.imlib.model.MessageContent;
import io.rong.imlib.model.RCIMProxy;
import io.rong.imlib.model.RemoteHistoryMsgOption;
import io.rong.imlib.model.SearchConversationResult;
import io.rong.imlib.model.SendMessageOption;
import io.rong.imlib.proxy.IMProxyManager;
import io.rong.imlib.publicservice.base.RongPublicServiceClient;
import io.rong.imlib.publicservice.model.PublicServiceProfile;
import io.rong.imlib.publicservice.model.PublicServiceProfileList;
import io.rong.imlib.typingmessage.TypingStatus;
import io.rong.message.RecallNotificationMessage;
import java.util.Collection;
import java.util.List;
import java.util.Map;

/* loaded from: classes2.dex */
public class RongIMClientImpl extends RongIMClient {
    private static final String TAG = "RongIMClient";
    private RongChatRoomClient.KVStatusListener internalKVStatusListener;
    private RongIMClient.KVStatusListener mKVStatusListener;

    private RongIMClientImpl() {
        this.internalKVStatusListener = null;
    }

    static RongIMClientImpl getInstanceForInterior() {
        return SingletonHolder.sInstance;
    }

    static RongIMClientImpl connectForInterior(final ConnectOption option, final RongIMClient.ConnectCallback connectCallback) {
        RongCoreClient.connect(option.getToken(), option.getTimeLimit(), new IRongCoreCallback.ConnectCallback() { // from class: io.rong.imlib.RongIMClientImpl.1
            @Override // io.rong.imlib.IRongCoreCallback.ConnectCallback
            public void onSuccess(String t) {
                RongIMClient.ConnectCallback connectCallback2 = connectCallback;
                if (connectCallback2 != null) {
                    connectCallback2.onSuccess(t);
                }
            }

            @Override // io.rong.imlib.IRongCoreCallback.ConnectCallback
            public void onError(IRongCoreEnum.ConnectionErrorCode e) {
                RongIMClient.ConnectCallback connectCallback2 = connectCallback;
                if (connectCallback2 != null) {
                    connectCallback2.onError(RongIMClient.ConnectionErrorCode.valueOf(e.getValue()));
                }
            }

            @Override // io.rong.imlib.IRongCoreCallback.ConnectCallback
            public void onDatabaseOpened(IRongCoreEnum.DatabaseOpenStatus code) {
                RongIMClient.ConnectCallback connectCallback2 = connectCallback;
                if (connectCallback2 != null) {
                    connectCallback2.onDatabaseOpened(RongIMClient.DatabaseOpenStatus.valueOf(code.getValue()));
                }
            }

            @Override // io.rong.imlib.IRongCoreCallback.ConnectCallback
            public void onDatabaseOpened(IRongCoreEnum.DatabaseOpenStatus code, boolean recreate) {
                RongIMClient.ConnectCallback connectCallback2 = connectCallback;
                if (connectCallback2 != null) {
                    connectCallback2.onDatabaseOpened(RongIMClient.DatabaseOpenStatus.valueOf(code.getValue()), recreate);
                }
            }
        });
        return SingletonHolder.sInstance;
    }

    public void setEncryptedSessionConnectionListener(final RongIMClient.EncryptedSessionConnectionListener encryptedSessionConnectionListener) {
        RongCoreClientImpl.getInstanceForInterior().setEncryptedSessionConnectionListener(new IRongCoreListener.EncryptedSessionConnectionListener() { // from class: io.rong.imlib.RongIMClientImpl.2
            @Override // io.rong.imlib.IRongCoreListener.EncryptedSessionConnectionListener
            public void onEncryptedSessionRequest(String targetId, boolean isSuccess) {
                RongIMClient.EncryptedSessionConnectionListener encryptedSessionConnectionListener2 = encryptedSessionConnectionListener;
                if (encryptedSessionConnectionListener2 != null) {
                    encryptedSessionConnectionListener2.onEncryptedSessionRequest(targetId, isSuccess);
                }
            }

            @Override // io.rong.imlib.IRongCoreListener.EncryptedSessionConnectionListener
            public void onEncryptedSessionResponse(String targetId) {
                RongIMClient.EncryptedSessionConnectionListener encryptedSessionConnectionListener2 = encryptedSessionConnectionListener;
                if (encryptedSessionConnectionListener2 != null) {
                    encryptedSessionConnectionListener2.onEncryptedSessionResponse(targetId);
                }
            }

            @Override // io.rong.imlib.IRongCoreListener.EncryptedSessionConnectionListener
            public void onEncryptedSessionEstablished(String targetId) {
                RongIMClient.EncryptedSessionConnectionListener encryptedSessionConnectionListener2 = encryptedSessionConnectionListener;
                if (encryptedSessionConnectionListener2 != null) {
                    encryptedSessionConnectionListener2.onEncryptedSessionEstablished(targetId);
                }
            }

            @Override // io.rong.imlib.IRongCoreListener.EncryptedSessionConnectionListener
            public void onEncryptedSessionCanceled(String targetId) {
                RongIMClient.EncryptedSessionConnectionListener encryptedSessionConnectionListener2 = encryptedSessionConnectionListener;
                if (encryptedSessionConnectionListener2 != null) {
                    encryptedSessionConnectionListener2.onEncryptedSessionCanceled(targetId);
                }
            }

            @Override // io.rong.imlib.IRongCoreListener.EncryptedSessionConnectionListener
            public void onEncryptedSessionTerminated(String targetId) {
                RongIMClient.EncryptedSessionConnectionListener encryptedSessionConnectionListener2 = encryptedSessionConnectionListener;
                if (encryptedSessionConnectionListener2 != null) {
                    encryptedSessionConnectionListener2.onEncryptedSessionTerminated(targetId);
                }
            }
        });
    }

    public String getToken() {
        return RongCoreClientImpl.getInstanceForInterior().getToken();
    }

    @Override // io.rong.imlib.RongIMClient
    public RongIMClient.ConnectionStatusListener.ConnectionStatus getCurrentConnectionStatus() {
        return RongIMClient.ConnectionStatusListener.ConnectionStatus.valueOf(RongCoreClient.getInstance().getCurrentConnectionStatus().getValue());
    }

    @Override // io.rong.imlib.RongIMClient
    public Activity getTopForegroundActivity() {
        return RongCoreClient.getInstance().getTopForegroundActivity();
    }

    @Override // io.rong.imlib.RongIMClient
    public void logout() {
        RongCoreClient.getInstance().logout();
    }

    @Override // io.rong.imlib.RongIMClient
    public void disconnect() {
        RongCoreClient.getInstance().disconnect(true);
    }

    @Override // io.rong.imlib.RongIMClient
    public void disconnect(final boolean isReceivePush) {
        RongCoreClient.getInstance().disconnect(isReceivePush);
    }

    @Override // io.rong.imlib.RongIMClient
    public void getConversationList(final RongIMClient.ResultCallback<List<Conversation>> callback) {
        RongCoreClient.getInstance().getConversationList(new IRongCoreCallback.ResultCallback<List<Conversation>>() { // from class: io.rong.imlib.RongIMClientImpl.3
            @Override // io.rong.imlib.IRongCoreCallback.ResultCallback
            public void onSuccess(List<Conversation> conversations) {
                RongIMClient.ResultCallback resultCallback = callback;
                if (resultCallback != null) {
                    resultCallback.onSuccess(conversations);
                }
            }

            @Override // io.rong.imlib.IRongCoreCallback.ResultCallback
            public void onError(IRongCoreEnum.CoreErrorCode e) {
                RongIMClient.ResultCallback resultCallback = callback;
                if (resultCallback != null) {
                    resultCallback.onError(RongIMClient.ErrorCode.valueOf(e.getValue()));
                }
            }
        });
    }

    @Override // io.rong.imlib.RongIMClient
    public void getConversationList(final RongIMClient.ResultCallback<List<Conversation>> callback, final Conversation.ConversationType... conversationTypes) {
        RongCoreClient.getInstance().getConversationList(new IRongCoreCallback.ResultCallback<List<Conversation>>() { // from class: io.rong.imlib.RongIMClientImpl.4
            @Override // io.rong.imlib.IRongCoreCallback.ResultCallback
            public void onSuccess(List<Conversation> conversations) {
                RongIMClient.ResultCallback resultCallback = callback;
                if (resultCallback != null) {
                    resultCallback.onSuccess(conversations);
                }
            }

            @Override // io.rong.imlib.IRongCoreCallback.ResultCallback
            public void onError(IRongCoreEnum.CoreErrorCode e) {
                RongIMClient.ResultCallback resultCallback = callback;
                if (resultCallback != null) {
                    resultCallback.onError(RongIMClient.ErrorCode.valueOf(e.getValue()));
                }
            }
        }, conversationTypes);
    }

    @Override // io.rong.imlib.RongIMClient
    public void getTopConversationList(final RongIMClient.ResultCallback<List<Conversation>> callback, final Conversation.ConversationType... conversationTypes) {
        RongCoreClient.getInstance().getTopConversationList(new IRongCoreCallback.ResultCallback<List<Conversation>>() { // from class: io.rong.imlib.RongIMClientImpl.5
            @Override // io.rong.imlib.IRongCoreCallback.ResultCallback
            public void onSuccess(List<Conversation> conversations) {
                RongIMClient.ResultCallback resultCallback = callback;
                if (resultCallback != null) {
                    resultCallback.onSuccess(conversations);
                }
            }

            @Override // io.rong.imlib.IRongCoreCallback.ResultCallback
            public void onError(IRongCoreEnum.CoreErrorCode e) {
                RongIMClient.ResultCallback resultCallback = callback;
                if (resultCallback != null) {
                    resultCallback.onError(RongIMClient.ErrorCode.valueOf(e.getValue()));
                }
            }
        }, conversationTypes);
    }

    @Override // io.rong.imlib.RongIMClient
    public void getConversationListByPage(final RongIMClient.ResultCallback<List<Conversation>> callback, final long timeStamp, final int count, final Conversation.ConversationType... conversationTypes) {
        RongCoreClient.getInstance().getConversationListByPage(new IRongCoreCallback.ResultCallback<List<Conversation>>() { // from class: io.rong.imlib.RongIMClientImpl.6
            @Override // io.rong.imlib.IRongCoreCallback.ResultCallback
            public void onSuccess(List<Conversation> conversations) {
                RongIMClient.ResultCallback resultCallback = callback;
                if (resultCallback != null) {
                    resultCallback.onSuccess(conversations);
                }
            }

            @Override // io.rong.imlib.IRongCoreCallback.ResultCallback
            public void onError(IRongCoreEnum.CoreErrorCode e) {
                RongIMClient.ResultCallback resultCallback = callback;
                if (resultCallback != null) {
                    resultCallback.onError(RongIMClient.ErrorCode.valueOf(e.getValue()));
                }
            }
        }, timeStamp, count, conversationTypes);
    }

    @Override // io.rong.imlib.RongIMClient
    public void getBlockedConversationList(final RongIMClient.ResultCallback<List<Conversation>> callback, final Conversation.ConversationType... conversationTypes) {
        RongCoreClient.getInstance().getBlockedConversationList(new IRongCoreCallback.ResultCallback<List<Conversation>>() { // from class: io.rong.imlib.RongIMClientImpl.7
            @Override // io.rong.imlib.IRongCoreCallback.ResultCallback
            public void onSuccess(List<Conversation> conversations) {
                RongIMClient.ResultCallback resultCallback = callback;
                if (resultCallback != null) {
                    resultCallback.onSuccess(conversations);
                }
            }

            @Override // io.rong.imlib.IRongCoreCallback.ResultCallback
            public void onError(IRongCoreEnum.CoreErrorCode e) {
                RongIMClient.ResultCallback resultCallback = callback;
                if (resultCallback != null) {
                    resultCallback.onError(RongIMClient.ErrorCode.valueOf(e.getValue()));
                }
            }
        }, conversationTypes);
    }

    @Override // io.rong.imlib.RongIMClient
    public void getConversation(final Conversation.ConversationType conversationType, final String targetId, final RongIMClient.ResultCallback<Conversation> callback) {
        RongCoreClient.getInstance().getConversation(conversationType, targetId, new IRongCoreCallback.ResultCallback<Conversation>() { // from class: io.rong.imlib.RongIMClientImpl.8
            @Override // io.rong.imlib.IRongCoreCallback.ResultCallback
            public void onSuccess(Conversation conversation) {
                RongIMClient.ResultCallback resultCallback = callback;
                if (resultCallback != null) {
                    resultCallback.onSuccess(conversation);
                }
            }

            @Override // io.rong.imlib.IRongCoreCallback.ResultCallback
            public void onError(IRongCoreEnum.CoreErrorCode e) {
                RongIMClient.ResultCallback resultCallback = callback;
                if (resultCallback != null) {
                    resultCallback.onError(RongIMClient.ErrorCode.valueOf(e.getValue()));
                }
            }
        });
    }

    @Override // io.rong.imlib.RongIMClient
    public void updateConversationInfo(final Conversation.ConversationType conversationType, final String targetId, final String title, final String portrait, final RongIMClient.ResultCallback callback) {
        RongCoreClient.getInstance().updateConversationInfo(conversationType, targetId, title, portrait, new IRongCoreCallback.ResultCallback() { // from class: io.rong.imlib.RongIMClientImpl.9
            @Override // io.rong.imlib.IRongCoreCallback.ResultCallback
            public void onSuccess(Object o) {
                RongIMClient.ResultCallback resultCallback = callback;
                if (resultCallback != null) {
                    resultCallback.onSuccess(o);
                }
            }

            @Override // io.rong.imlib.IRongCoreCallback.ResultCallback
            public void onError(IRongCoreEnum.CoreErrorCode e) {
                RongIMClient.ResultCallback resultCallback = callback;
                if (resultCallback != null) {
                    resultCallback.onError(RongIMClient.ErrorCode.valueOf(e.getValue()));
                }
            }
        });
    }

    @Override // io.rong.imlib.RongIMClient
    public void removeConversation(final Conversation.ConversationType conversationType, final String targetId, final RongIMClient.ResultCallback<Boolean> callback) {
        RongCoreClient.getInstance().removeConversation(conversationType, targetId, new IRongCoreCallback.ResultCallback<Boolean>() { // from class: io.rong.imlib.RongIMClientImpl.10
            @Override // io.rong.imlib.IRongCoreCallback.ResultCallback
            public void onSuccess(Boolean aBoolean) {
                RongIMClient.ResultCallback resultCallback = callback;
                if (resultCallback != null) {
                    resultCallback.onSuccess(aBoolean);
                }
            }

            @Override // io.rong.imlib.IRongCoreCallback.ResultCallback
            public void onError(IRongCoreEnum.CoreErrorCode e) {
                RongIMClient.ResultCallback resultCallback = callback;
                if (resultCallback != null) {
                    resultCallback.onError(RongIMClient.ErrorCode.valueOf(e.getValue()));
                }
            }
        });
    }

    @Override // io.rong.imlib.RongIMClient
    public void setConversationToTop(final Conversation.ConversationType conversationType, final String id, final boolean isTop, final RongIMClient.ResultCallback<Boolean> callback) {
        setConversationToTop(conversationType, id, isTop, true, callback);
    }

    @Override // io.rong.imlib.RongIMClient
    public void setConversationToTop(final Conversation.ConversationType conversationType, final String id, final boolean isTop, final boolean needCreate, final RongIMClient.ResultCallback<Boolean> callback) {
        RongCoreClient.getInstance().setConversationToTop(conversationType, id, isTop, needCreate, new IRongCoreCallback.ResultCallback<Boolean>() { // from class: io.rong.imlib.RongIMClientImpl.11
            @Override // io.rong.imlib.IRongCoreCallback.ResultCallback
            public void onSuccess(Boolean aBoolean) {
                RongIMClient.ResultCallback resultCallback = callback;
                if (resultCallback != null) {
                    resultCallback.onSuccess(aBoolean);
                }
            }

            @Override // io.rong.imlib.IRongCoreCallback.ResultCallback
            public void onError(IRongCoreEnum.CoreErrorCode e) {
                RongIMClient.ResultCallback resultCallback = callback;
                if (resultCallback != null) {
                    resultCallback.onError(RongIMClient.ErrorCode.valueOf(e.getValue()));
                }
            }
        });
    }

    @Override // io.rong.imlib.RongIMClient
    public void getTotalUnreadCount(final RongIMClient.ResultCallback<Integer> callback) {
        RongCoreClient.getInstance().getTotalUnreadCount(new IRongCoreCallback.ResultCallback<Integer>() { // from class: io.rong.imlib.RongIMClientImpl.12
            @Override // io.rong.imlib.IRongCoreCallback.ResultCallback
            public void onSuccess(Integer integer) {
                RongIMClient.ResultCallback resultCallback = callback;
                if (resultCallback != null) {
                    resultCallback.onSuccess(integer);
                }
            }

            @Override // io.rong.imlib.IRongCoreCallback.ResultCallback
            public void onError(IRongCoreEnum.CoreErrorCode e) {
                RongIMClient.ResultCallback resultCallback = callback;
                if (resultCallback != null) {
                    resultCallback.onError(RongIMClient.ErrorCode.valueOf(e.getValue()));
                }
            }
        });
    }

    @Override // io.rong.imlib.RongIMClient
    public void getTotalUnreadCount(final RongIMClient.ResultCallback<Integer> callback, final Conversation... conversations) {
        RongCoreClient.getInstance().getTotalUnreadCount(new IRongCoreCallback.ResultCallback<Integer>() { // from class: io.rong.imlib.RongIMClientImpl.13
            @Override // io.rong.imlib.IRongCoreCallback.ResultCallback
            public void onSuccess(Integer integer) {
                RongIMClient.ResultCallback resultCallback = callback;
                if (resultCallback != null) {
                    resultCallback.onSuccess(integer);
                }
            }

            @Override // io.rong.imlib.IRongCoreCallback.ResultCallback
            public void onError(IRongCoreEnum.CoreErrorCode e) {
                RongIMClient.ResultCallback resultCallback = callback;
                if (resultCallback != null) {
                    resultCallback.onError(RongIMClient.ErrorCode.valueOf(e.getValue()));
                }
            }
        }, conversations);
    }

    @Override // io.rong.imlib.RongIMClient
    public void getUnreadCount(final Conversation.ConversationType conversationType, final String targetId, final RongIMClient.ResultCallback<Integer> callback) {
        RongCoreClient.getInstance().getUnreadCount(conversationType, targetId, new IRongCoreCallback.ResultCallback<Integer>() { // from class: io.rong.imlib.RongIMClientImpl.14
            @Override // io.rong.imlib.IRongCoreCallback.ResultCallback
            public void onSuccess(Integer integer) {
                RongIMClient.ResultCallback resultCallback = callback;
                if (resultCallback != null) {
                    resultCallback.onSuccess(integer);
                }
            }

            @Override // io.rong.imlib.IRongCoreCallback.ResultCallback
            public void onError(IRongCoreEnum.CoreErrorCode e) {
                RongIMClient.ResultCallback resultCallback = callback;
                if (resultCallback != null) {
                    resultCallback.onError(RongIMClient.ErrorCode.valueOf(e.getValue()));
                }
            }
        });
    }

    @Override // io.rong.imlib.RongIMClient
    public void getUnreadCount(final RongIMClient.ResultCallback<Integer> callback, final Conversation.ConversationType... conversationTypes) {
        RongCoreClient.getInstance().getUnreadCount(new IRongCoreCallback.ResultCallback<Integer>() { // from class: io.rong.imlib.RongIMClientImpl.15
            @Override // io.rong.imlib.IRongCoreCallback.ResultCallback
            public void onSuccess(Integer integer) {
                RongIMClient.ResultCallback resultCallback = callback;
                if (resultCallback != null) {
                    resultCallback.onSuccess(integer);
                }
            }

            @Override // io.rong.imlib.IRongCoreCallback.ResultCallback
            public void onError(IRongCoreEnum.CoreErrorCode e) {
                RongIMClient.ResultCallback resultCallback = callback;
                if (resultCallback != null) {
                    resultCallback.onError(RongIMClient.ErrorCode.valueOf(e.getValue()));
                }
            }
        }, conversationTypes);
    }

    @Override // io.rong.imlib.RongIMClient
    public void getUnreadCount(final Conversation.ConversationType[] conversationTypes, final boolean containBlocked, final RongIMClient.ResultCallback<Integer> callback) {
        RongCoreClient.getInstance().getUnreadCount(conversationTypes, containBlocked, new IRongCoreCallback.ResultCallback<Integer>() { // from class: io.rong.imlib.RongIMClientImpl.16
            @Override // io.rong.imlib.IRongCoreCallback.ResultCallback
            public void onSuccess(Integer integer) {
                RongIMClient.ResultCallback resultCallback = callback;
                if (resultCallback != null) {
                    resultCallback.onSuccess(integer);
                }
            }

            @Override // io.rong.imlib.IRongCoreCallback.ResultCallback
            public void onError(IRongCoreEnum.CoreErrorCode e) {
                RongIMClient.ResultCallback resultCallback = callback;
                if (resultCallback != null) {
                    resultCallback.onError(RongIMClient.ErrorCode.valueOf(e.getValue()));
                }
            }
        });
    }

    @Override // io.rong.imlib.RongIMClient
    public void getUnreadCount(final Conversation.ConversationType[] conversationTypes, final RongIMClient.ResultCallback<Integer> callback) {
        getUnreadCount(callback, conversationTypes);
    }

    @Override // io.rong.imlib.RongIMClient
    public void getMessageCount(final Conversation.ConversationType conversationType, final String targetId, final RongIMClient.ResultCallback<Integer> callback) {
        RongCoreClient.getInstance().getMessageCount(conversationType, targetId, new IRongCoreCallback.ResultCallback<Integer>() { // from class: io.rong.imlib.RongIMClientImpl.17
            @Override // io.rong.imlib.IRongCoreCallback.ResultCallback
            public void onSuccess(Integer integer) {
                RongIMClient.ResultCallback resultCallback = callback;
                if (resultCallback != null) {
                    resultCallback.onSuccess(integer);
                }
            }

            @Override // io.rong.imlib.IRongCoreCallback.ResultCallback
            public void onError(IRongCoreEnum.CoreErrorCode e) {
                RongIMClient.ResultCallback resultCallback = callback;
                if (resultCallback != null) {
                    resultCallback.onError(RongIMClient.ErrorCode.valueOf(e.getValue()));
                }
            }
        });
    }

    @Override // io.rong.imlib.RongIMClient
    public void getLatestMessages(final Conversation.ConversationType conversationType, final String targetId, final int count, final RongIMClient.ResultCallback<List<Message>> callback) {
        RongCoreClient.getInstance().getLatestMessages(conversationType, targetId, count, new IRongCoreCallback.ResultCallback<List<Message>>() { // from class: io.rong.imlib.RongIMClientImpl.18
            @Override // io.rong.imlib.IRongCoreCallback.ResultCallback
            public void onSuccess(List<Message> messages) {
                RongIMClient.ResultCallback resultCallback = callback;
                if (resultCallback != null) {
                    resultCallback.onSuccess(messages);
                }
            }

            @Override // io.rong.imlib.IRongCoreCallback.ResultCallback
            public void onError(IRongCoreEnum.CoreErrorCode e) {
                RongIMClient.ResultCallback resultCallback = callback;
                if (resultCallback != null) {
                    resultCallback.onError(RongIMClient.ErrorCode.valueOf(e.getValue()));
                }
            }
        });
    }

    @Override // io.rong.imlib.RongIMClient
    @Deprecated
    public List<Message> getHistoryMessages(Conversation.ConversationType conversationType, String targetId, int oldestMessageId, int count) {
        return RongCoreClient.getInstance().getHistoryMessages(conversationType, targetId, oldestMessageId, count);
    }

    @Override // io.rong.imlib.RongIMClient
    @Deprecated
    public List<Message> getHistoryMessages(Conversation.ConversationType conversationType, String targetId, String objectName, int oldestMessageId, int count) {
        return RongCoreClient.getInstance().getHistoryMessages(conversationType, targetId, objectName, oldestMessageId, count);
    }

    @Override // io.rong.imlib.RongIMClient
    public void getHistoryMessages(final Conversation.ConversationType conversationType, final String targetId, final String objectName, final int oldestMessageId, final int count, final RongIMClient.ResultCallback<List<Message>> callback) {
        RongCoreClient.getInstance().getHistoryMessages(conversationType, targetId, objectName, oldestMessageId, count, new IRongCoreCallback.ResultCallback<List<Message>>() { // from class: io.rong.imlib.RongIMClientImpl.19
            @Override // io.rong.imlib.IRongCoreCallback.ResultCallback
            public void onSuccess(List<Message> messages) {
                RongIMClient.ResultCallback resultCallback = callback;
                if (resultCallback != null) {
                    resultCallback.onSuccess(messages);
                }
            }

            @Override // io.rong.imlib.IRongCoreCallback.ResultCallback
            public void onError(IRongCoreEnum.CoreErrorCode e) {
                RongIMClient.ResultCallback resultCallback = callback;
                if (resultCallback != null) {
                    resultCallback.onError(RongIMClient.ErrorCode.valueOf(e.getValue()));
                }
            }
        });
    }

    @Override // io.rong.imlib.RongIMClient
    public void getHistoryMessages(final Conversation.ConversationType conversationType, final String targetId, final String objectName, final int baseMessageId, final int count, final RongCommonDefine.GetMessageDirection direction, final RongIMClient.ResultCallback<List<Message>> callback) {
        RongCoreClient.getInstance().getHistoryMessages(conversationType, targetId, objectName, baseMessageId, count, direction, new IRongCoreCallback.ResultCallback<List<Message>>() { // from class: io.rong.imlib.RongIMClientImpl.20
            @Override // io.rong.imlib.IRongCoreCallback.ResultCallback
            public void onSuccess(List<Message> messages) {
                RongIMClient.ResultCallback resultCallback = callback;
                if (resultCallback != null) {
                    resultCallback.onSuccess(messages);
                }
            }

            @Override // io.rong.imlib.IRongCoreCallback.ResultCallback
            public void onError(IRongCoreEnum.CoreErrorCode e) {
                RongIMClient.ResultCallback resultCallback = callback;
                if (resultCallback != null) {
                    resultCallback.onError(RongIMClient.ErrorCode.valueOf(e.getValue()));
                }
            }
        });
    }

    @Override // io.rong.imlib.RongIMClient
    public void getHistoryMessages(final Conversation.ConversationType conversationType, final String targetId, final List<String> objectNames, final long timestamp, final int count, final RongCommonDefine.GetMessageDirection direction, final RongIMClient.ResultCallback<List<Message>> callback) {
        RongCoreClient.getInstance().getHistoryMessages(conversationType, targetId, objectNames, timestamp, count, direction, new IRongCoreCallback.ResultCallback<List<Message>>() { // from class: io.rong.imlib.RongIMClientImpl.21
            @Override // io.rong.imlib.IRongCoreCallback.ResultCallback
            public void onSuccess(List<Message> messages) {
                RongIMClient.ResultCallback resultCallback = callback;
                if (resultCallback != null) {
                    resultCallback.onSuccess(messages);
                }
            }

            @Override // io.rong.imlib.IRongCoreCallback.ResultCallback
            public void onError(IRongCoreEnum.CoreErrorCode e) {
                RongIMClient.ResultCallback resultCallback = callback;
                if (resultCallback != null) {
                    resultCallback.onError(RongIMClient.ErrorCode.valueOf(e.getValue()));
                }
            }
        });
    }

    @Override // io.rong.imlib.RongIMClient
    public void getRemoteHistoryMessages(final Conversation.ConversationType conversationType, final String targetId, final long dateTime, final int count, final RongIMClient.ResultCallback<List<Message>> callback) {
        RongCoreClient.getInstance().getRemoteHistoryMessages(conversationType, targetId, dateTime, count, new IRongCoreCallback.ResultCallback<List<Message>>() { // from class: io.rong.imlib.RongIMClientImpl.22
            @Override // io.rong.imlib.IRongCoreCallback.ResultCallback
            public void onSuccess(List<Message> messages) {
                RongIMClient.ResultCallback resultCallback = callback;
                if (resultCallback != null) {
                    resultCallback.onSuccess(messages);
                }
            }

            @Override // io.rong.imlib.IRongCoreCallback.ResultCallback
            public void onError(IRongCoreEnum.CoreErrorCode e) {
                RongIMClient.ResultCallback resultCallback = callback;
                if (resultCallback != null) {
                    resultCallback.onError(RongIMClient.ErrorCode.valueOf(e.getValue()));
                }
            }
        });
    }

    @Override // io.rong.imlib.RongIMClient
    public void getRemoteHistoryMessages(final Conversation.ConversationType conversationType, final String targetId, final RemoteHistoryMsgOption remoteHistoryMsgOption, final RongIMClient.ResultCallback<List<Message>> callback) {
        RongCoreClient.getInstance().getRemoteHistoryMessages(conversationType, targetId, remoteHistoryMsgOption, new IRongCoreCallback.ResultCallback<List<Message>>() { // from class: io.rong.imlib.RongIMClientImpl.23
            @Override // io.rong.imlib.IRongCoreCallback.ResultCallback
            public void onSuccess(List<Message> messages) {
                RongIMClient.ResultCallback resultCallback = callback;
                if (resultCallback != null) {
                    resultCallback.onSuccess(messages);
                }
            }

            @Override // io.rong.imlib.IRongCoreCallback.ResultCallback
            public void onError(IRongCoreEnum.CoreErrorCode e) {
                RongIMClient.ResultCallback resultCallback = callback;
                if (resultCallback != null) {
                    resultCallback.onError(RongIMClient.ErrorCode.valueOf(e.getValue()));
                }
            }
        });
    }

    @Override // io.rong.imlib.RongIMClient
    public void cleanRemoteHistoryMessages(final Conversation.ConversationType conversationType, final String targetId, final long recordTime, final RongIMClient.OperationCallback callback) {
        RongCoreClient.getInstance().cleanRemoteHistoryMessages(conversationType, targetId, recordTime, new IRongCoreCallback.OperationCallback() { // from class: io.rong.imlib.RongIMClientImpl.24
            @Override // io.rong.imlib.IRongCoreCallback.Callback
            public void onSuccess() {
                RongIMClient.OperationCallback operationCallback = callback;
                if (operationCallback != null) {
                    operationCallback.onSuccess();
                }
            }

            @Override // io.rong.imlib.IRongCoreCallback.Callback
            public void onError(IRongCoreEnum.CoreErrorCode coreErrorCode) {
                RongIMClient.OperationCallback operationCallback = callback;
                if (operationCallback != null) {
                    operationCallback.onError(RongIMClient.ErrorCode.valueOf(coreErrorCode.getValue()));
                }
            }
        });
    }

    @Override // io.rong.imlib.RongIMClient
    public void cleanHistoryMessages(final Conversation.ConversationType conversationType, final String targetId, final long recordTime, final boolean cleanRemote, final RongIMClient.OperationCallback callback) {
        RongCoreClient.getInstance().cleanHistoryMessages(conversationType, targetId, recordTime, cleanRemote, new IRongCoreCallback.OperationCallback() { // from class: io.rong.imlib.RongIMClientImpl.25
            @Override // io.rong.imlib.IRongCoreCallback.Callback
            public void onSuccess() {
                RongIMClient.OperationCallback operationCallback = callback;
                if (operationCallback != null) {
                    operationCallback.onSuccess();
                }
            }

            @Override // io.rong.imlib.IRongCoreCallback.Callback
            public void onError(IRongCoreEnum.CoreErrorCode coreErrorCode) {
                RongIMClient.OperationCallback operationCallback = callback;
                if (operationCallback != null) {
                    operationCallback.onError(RongIMClient.ErrorCode.valueOf(coreErrorCode.getValue()));
                }
            }
        });
    }

    @Override // io.rong.imlib.RongIMClient
    public void getHistoryMessages(final Conversation.ConversationType conversationType, final String targetId, final int oldestMessageId, final int count, final RongIMClient.ResultCallback<List<Message>> callback) {
        RongCoreClient.getInstance().getHistoryMessages(conversationType, targetId, oldestMessageId, count, new IRongCoreCallback.ResultCallback<List<Message>>() { // from class: io.rong.imlib.RongIMClientImpl.26
            @Override // io.rong.imlib.IRongCoreCallback.ResultCallback
            public void onSuccess(List<Message> messages) {
                RongIMClient.ResultCallback resultCallback = callback;
                if (resultCallback != null) {
                    resultCallback.onSuccess(messages);
                }
            }

            @Override // io.rong.imlib.IRongCoreCallback.ResultCallback
            public void onError(IRongCoreEnum.CoreErrorCode e) {
                RongIMClient.ResultCallback resultCallback = callback;
                if (resultCallback != null) {
                    resultCallback.onError(RongIMClient.ErrorCode.valueOf(e.getValue()));
                }
            }
        });
    }

    @Override // io.rong.imlib.RongIMClient
    public void deleteMessages(final int[] messageIds, final RongIMClient.ResultCallback<Boolean> callback) {
        RongCoreClient.getInstance().deleteMessages(messageIds, new IRongCoreCallback.ResultCallback<Boolean>() { // from class: io.rong.imlib.RongIMClientImpl.27
            @Override // io.rong.imlib.IRongCoreCallback.ResultCallback
            public void onSuccess(Boolean aBoolean) {
                RongIMClient.ResultCallback resultCallback = callback;
                if (resultCallback != null) {
                    resultCallback.onSuccess(aBoolean);
                }
            }

            @Override // io.rong.imlib.IRongCoreCallback.ResultCallback
            public void onError(IRongCoreEnum.CoreErrorCode e) {
                RongIMClient.ResultCallback resultCallback = callback;
                if (resultCallback != null) {
                    resultCallback.onError(RongIMClient.ErrorCode.valueOf(e.getValue()));
                }
            }
        });
    }

    @Override // io.rong.imlib.RongIMClient
    public void deleteMessages(final Conversation.ConversationType conversationType, final String targetId, final RongIMClient.ResultCallback<Boolean> callback) {
        RongCoreClient.getInstance().deleteMessages(conversationType, targetId, new IRongCoreCallback.ResultCallback<Boolean>() { // from class: io.rong.imlib.RongIMClientImpl.28
            @Override // io.rong.imlib.IRongCoreCallback.ResultCallback
            public void onSuccess(Boolean aBoolean) {
                RongIMClient.ResultCallback resultCallback = callback;
                if (resultCallback != null) {
                    resultCallback.onSuccess(aBoolean);
                }
            }

            @Override // io.rong.imlib.IRongCoreCallback.ResultCallback
            public void onError(IRongCoreEnum.CoreErrorCode e) {
                RongIMClient.ResultCallback resultCallback = callback;
                if (resultCallback != null) {
                    resultCallback.onError(RongIMClient.ErrorCode.valueOf(e.getValue()));
                }
            }
        });
    }

    @Override // io.rong.imlib.RongIMClient
    public void deleteRemoteMessages(final Conversation.ConversationType conversationType, final String targetId, final Message[] messages, final RongIMClient.OperationCallback callback) {
        RongCoreClient.getInstance().deleteRemoteMessages(conversationType, targetId, messages, new IRongCoreCallback.OperationCallback() { // from class: io.rong.imlib.RongIMClientImpl.29
            @Override // io.rong.imlib.IRongCoreCallback.Callback
            public void onSuccess() {
                RongIMClient.OperationCallback operationCallback = callback;
                if (operationCallback != null) {
                    operationCallback.onSuccess();
                }
            }

            @Override // io.rong.imlib.IRongCoreCallback.Callback
            public void onError(IRongCoreEnum.CoreErrorCode coreErrorCode) {
                RongIMClient.OperationCallback operationCallback = callback;
                if (operationCallback != null) {
                    operationCallback.onError(RongIMClient.ErrorCode.valueOf(coreErrorCode.getValue()));
                }
            }
        });
    }

    @Override // io.rong.imlib.RongIMClient
    public void clearMessages(final Conversation.ConversationType conversationType, final String targetId, final RongIMClient.ResultCallback<Boolean> callback) {
        RongCoreClient.getInstance().clearMessages(conversationType, targetId, new IRongCoreCallback.ResultCallback<Boolean>() { // from class: io.rong.imlib.RongIMClientImpl.30
            @Override // io.rong.imlib.IRongCoreCallback.ResultCallback
            public void onSuccess(Boolean aBoolean) {
                RongIMClient.ResultCallback resultCallback = callback;
                if (resultCallback != null) {
                    resultCallback.onSuccess(aBoolean);
                }
            }

            @Override // io.rong.imlib.IRongCoreCallback.ResultCallback
            public void onError(IRongCoreEnum.CoreErrorCode e) {
                RongIMClient.ResultCallback resultCallback = callback;
                if (resultCallback != null) {
                    resultCallback.onError(RongIMClient.ErrorCode.valueOf(e.getValue()));
                }
            }
        });
    }

    @Override // io.rong.imlib.RongIMClient
    public void clearMessagesUnreadStatus(final Conversation.ConversationType conversationType, final String targetId, final RongIMClient.ResultCallback<Boolean> callback) {
        RongCoreClient.getInstance().clearMessagesUnreadStatus(conversationType, targetId, new IRongCoreCallback.ResultCallback<Boolean>() { // from class: io.rong.imlib.RongIMClientImpl.31
            @Override // io.rong.imlib.IRongCoreCallback.ResultCallback
            public void onSuccess(Boolean aBoolean) {
                RongIMClient.ResultCallback resultCallback = callback;
                if (resultCallback != null) {
                    resultCallback.onSuccess(aBoolean);
                }
            }

            @Override // io.rong.imlib.IRongCoreCallback.ResultCallback
            public void onError(IRongCoreEnum.CoreErrorCode e) {
                RongIMClient.ResultCallback resultCallback = callback;
                if (resultCallback != null) {
                    resultCallback.onError(RongIMClient.ErrorCode.valueOf(e.getValue()));
                }
            }
        });
    }

    @Override // io.rong.imlib.RongIMClient
    public void setMessageExtra(final int messageId, final String value, final RongIMClient.ResultCallback<Boolean> callback) {
        RongCoreClient.getInstance().setMessageExtra(messageId, value, new IRongCoreCallback.ResultCallback<Boolean>() { // from class: io.rong.imlib.RongIMClientImpl.32
            @Override // io.rong.imlib.IRongCoreCallback.ResultCallback
            public void onSuccess(Boolean aBoolean) {
                RongIMClient.ResultCallback resultCallback = callback;
                if (resultCallback != null) {
                    resultCallback.onSuccess(aBoolean);
                }
            }

            @Override // io.rong.imlib.IRongCoreCallback.ResultCallback
            public void onError(IRongCoreEnum.CoreErrorCode e) {
                RongIMClient.ResultCallback resultCallback = callback;
                if (resultCallback != null) {
                    resultCallback.onError(RongIMClient.ErrorCode.valueOf(e.getValue()));
                }
            }
        });
    }

    @Override // io.rong.imlib.RongIMClient
    public void setMessageReceivedStatus(final int messageId, final Message.ReceivedStatus receivedStatus, final RongIMClient.ResultCallback<Boolean> callback) {
        RongCoreClient.getInstance().setMessageReceivedStatus(messageId, receivedStatus, new IRongCoreCallback.ResultCallback<Boolean>() { // from class: io.rong.imlib.RongIMClientImpl.33
            @Override // io.rong.imlib.IRongCoreCallback.ResultCallback
            public void onSuccess(Boolean aBoolean) {
                RongIMClient.ResultCallback resultCallback = callback;
                if (resultCallback != null) {
                    resultCallback.onSuccess(aBoolean);
                }
            }

            @Override // io.rong.imlib.IRongCoreCallback.ResultCallback
            public void onError(IRongCoreEnum.CoreErrorCode e) {
                RongIMClient.ResultCallback resultCallback = callback;
                if (resultCallback != null) {
                    resultCallback.onError(RongIMClient.ErrorCode.valueOf(e.getValue()));
                }
            }
        });
    }

    @Override // io.rong.imlib.RongIMClient
    public void setMessageSentStatus(final Message message, final RongIMClient.ResultCallback<Boolean> callback) {
        RongCoreClient.getInstance().setMessageSentStatus(message, new IRongCoreCallback.ResultCallback<Boolean>() { // from class: io.rong.imlib.RongIMClientImpl.34
            @Override // io.rong.imlib.IRongCoreCallback.ResultCallback
            public void onSuccess(Boolean aBoolean) {
                RongIMClient.ResultCallback resultCallback = callback;
                if (resultCallback != null) {
                    resultCallback.onSuccess(aBoolean);
                }
            }

            @Override // io.rong.imlib.IRongCoreCallback.ResultCallback
            public void onError(IRongCoreEnum.CoreErrorCode e) {
                RongIMClient.ResultCallback resultCallback = callback;
                if (resultCallback != null) {
                    resultCallback.onError(RongIMClient.ErrorCode.valueOf(e.getValue()));
                }
            }
        });
    }

    @Override // io.rong.imlib.RongIMClient
    public void getTextMessageDraft(final Conversation.ConversationType conversationType, final String targetId, final RongIMClient.ResultCallback<String> callback) {
        RongCoreClient.getInstance().getTextMessageDraft(conversationType, targetId, new IRongCoreCallback.ResultCallback<String>() { // from class: io.rong.imlib.RongIMClientImpl.35
            @Override // io.rong.imlib.IRongCoreCallback.ResultCallback
            public void onSuccess(String s) {
                RongIMClient.ResultCallback resultCallback = callback;
                if (resultCallback != null) {
                    resultCallback.onSuccess(s);
                }
            }

            @Override // io.rong.imlib.IRongCoreCallback.ResultCallback
            public void onError(IRongCoreEnum.CoreErrorCode e) {
                RongIMClient.ResultCallback resultCallback = callback;
                if (resultCallback != null) {
                    resultCallback.onError(RongIMClient.ErrorCode.valueOf(e.getValue()));
                }
            }
        });
    }

    @Override // io.rong.imlib.RongIMClient
    public void saveTextMessageDraft(Conversation.ConversationType conversationType, String targetId, final String content, final RongIMClient.ResultCallback<Boolean> callback) {
        RongCoreClient.getInstance().saveTextMessageDraft(conversationType, targetId, content, new IRongCoreCallback.ResultCallback<Boolean>() { // from class: io.rong.imlib.RongIMClientImpl.36
            @Override // io.rong.imlib.IRongCoreCallback.ResultCallback
            public void onSuccess(Boolean aBoolean) {
                RongIMClient.ResultCallback resultCallback = callback;
                if (resultCallback != null) {
                    resultCallback.onSuccess(aBoolean);
                }
            }

            @Override // io.rong.imlib.IRongCoreCallback.ResultCallback
            public void onError(IRongCoreEnum.CoreErrorCode e) {
                RongIMClient.ResultCallback resultCallback = callback;
                if (resultCallback != null) {
                    resultCallback.onError(RongIMClient.ErrorCode.valueOf(e.getValue()));
                }
            }
        });
    }

    @Override // io.rong.imlib.RongIMClient
    public void clearTextMessageDraft(Conversation.ConversationType conversationType, String targetId, final RongIMClient.ResultCallback<Boolean> callback) {
        RongCoreClient.getInstance().clearTextMessageDraft(conversationType, targetId, new IRongCoreCallback.ResultCallback<Boolean>() { // from class: io.rong.imlib.RongIMClientImpl.37
            @Override // io.rong.imlib.IRongCoreCallback.ResultCallback
            public void onSuccess(Boolean aBoolean) {
                RongIMClient.ResultCallback resultCallback = callback;
                if (resultCallback != null) {
                    resultCallback.onSuccess(aBoolean);
                }
            }

            @Override // io.rong.imlib.IRongCoreCallback.ResultCallback
            public void onError(IRongCoreEnum.CoreErrorCode e) {
                RongIMClient.ResultCallback resultCallback = callback;
                if (resultCallback != null) {
                    resultCallback.onError(RongIMClient.ErrorCode.valueOf(e.getValue()));
                }
            }
        });
    }

    @Override // io.rong.imlib.RongIMClient
    public void getMessage(final int messageId, final RongIMClient.ResultCallback<Message> callback) {
        RongCoreClient.getInstance().getMessage(messageId, new IRongCoreCallback.ResultCallback<Message>() { // from class: io.rong.imlib.RongIMClientImpl.38
            @Override // io.rong.imlib.IRongCoreCallback.ResultCallback
            public void onSuccess(Message message) {
                RongIMClient.ResultCallback resultCallback = callback;
                if (resultCallback != null) {
                    resultCallback.onSuccess(message);
                }
            }

            @Override // io.rong.imlib.IRongCoreCallback.ResultCallback
            public void onError(IRongCoreEnum.CoreErrorCode e) {
                RongIMClient.ResultCallback resultCallback = callback;
                if (resultCallback != null) {
                    resultCallback.onError(RongIMClient.ErrorCode.valueOf(e.getValue()));
                }
            }
        });
    }

    @Override // io.rong.imlib.RongIMClient
    public void insertOutgoingMessage(Conversation.ConversationType type, String targetId, Message.SentStatus sentStatus, MessageContent content, RongIMClient.ResultCallback<Message> resultCallback) {
        insertOutgoingMessage(type, targetId, sentStatus, content, System.currentTimeMillis(), resultCallback);
    }

    @Override // io.rong.imlib.RongIMClient
    public void insertOutgoingMessage(final Conversation.ConversationType type, final String targetId, final Message.SentStatus sentStatus, final MessageContent content, final long sentTime, final RongIMClient.ResultCallback<Message> resultCallback) {
        RongCoreClient.getInstance().insertOutgoingMessage(type, targetId, sentStatus, content, sentTime, new IRongCoreCallback.ResultCallback<Message>() { // from class: io.rong.imlib.RongIMClientImpl.39
            @Override // io.rong.imlib.IRongCoreCallback.ResultCallback
            public void onSuccess(Message message) {
                RongIMClient.ResultCallback resultCallback2 = resultCallback;
                if (resultCallback2 != null) {
                    resultCallback2.onSuccess(message);
                }
            }

            @Override // io.rong.imlib.IRongCoreCallback.ResultCallback
            public void onError(IRongCoreEnum.CoreErrorCode e) {
                RongIMClient.ResultCallback resultCallback2 = resultCallback;
                if (resultCallback2 != null) {
                    resultCallback2.onError(RongIMClient.ErrorCode.valueOf(e.getValue()));
                }
            }
        });
    }

    @Override // io.rong.imlib.RongIMClient
    public void insertIncomingMessage(Conversation.ConversationType type, String targetId, String senderUserId, Message.ReceivedStatus receivedStatus, MessageContent content, RongIMClient.ResultCallback<Message> resultCallback) {
        insertIncomingMessage(type, targetId, senderUserId, receivedStatus, content, System.currentTimeMillis(), resultCallback);
    }

    @Override // io.rong.imlib.RongIMClient
    public void insertIncomingMessage(final Conversation.ConversationType type, final String targetId, final String senderUserId, final Message.ReceivedStatus receivedStatus, final MessageContent content, final long sentTime, final RongIMClient.ResultCallback<Message> resultCallback) {
        RongCoreClient.getInstance().insertIncomingMessage(type, targetId, senderUserId, receivedStatus, content, sentTime, new IRongCoreCallback.ResultCallback<Message>() { // from class: io.rong.imlib.RongIMClientImpl.40
            @Override // io.rong.imlib.IRongCoreCallback.ResultCallback
            public void onSuccess(Message message) {
                RongIMClient.ResultCallback resultCallback2 = resultCallback;
                if (resultCallback2 != null) {
                    resultCallback2.onSuccess(message);
                }
            }

            @Override // io.rong.imlib.IRongCoreCallback.ResultCallback
            public void onError(IRongCoreEnum.CoreErrorCode e) {
                RongIMClient.ResultCallback resultCallback2 = resultCallback;
                if (resultCallback2 != null) {
                    resultCallback2.onError(RongIMClient.ErrorCode.valueOf(e.getValue()));
                }
            }
        });
    }

    @Override // io.rong.imlib.RongIMClient
    public void sendLocationMessage(final Message message, final String pushContent, final String pushData, final IRongCallback.ISendMessageCallback sendMessageCallback) {
        RongCoreClient.getInstance().sendMessage(message, pushContent, pushData, new IRongCoreCallback.ISendMessageCallback() { // from class: io.rong.imlib.RongIMClientImpl.41
            @Override // io.rong.imlib.IRongCoreCallback.ISendMessageCallback
            public void onAttached(Message message2) {
                IRongCallback.ISendMessageCallback iSendMessageCallback = sendMessageCallback;
                if (iSendMessageCallback != null) {
                    iSendMessageCallback.onAttached(message2);
                }
            }

            @Override // io.rong.imlib.IRongCoreCallback.ISendMessageCallback
            public void onSuccess(Message message2) {
                IRongCallback.ISendMessageCallback iSendMessageCallback = sendMessageCallback;
                if (iSendMessageCallback != null) {
                    iSendMessageCallback.onSuccess(message2);
                }
            }

            @Override // io.rong.imlib.IRongCoreCallback.ISendMessageCallback
            public void onError(Message message2, IRongCoreEnum.CoreErrorCode coreErrorCode) {
                IRongCallback.ISendMessageCallback iSendMessageCallback = sendMessageCallback;
                if (iSendMessageCallback != null) {
                    iSendMessageCallback.onError(message2, RongIMClient.ErrorCode.valueOf(coreErrorCode.getValue()));
                }
            }
        });
    }

    @Override // io.rong.imlib.RongIMClient
    public void sendMessage(final Conversation.ConversationType type, final String targetId, final MessageContent content, final String pushContent, final String pushData, IRongCallback.ISendMessageCallback callback) {
        sendMessage(Message.obtain(targetId, type, content), pushContent, pushData, callback);
    }

    @Override // io.rong.imlib.RongIMClient
    public void sendMessage(final Message message, final String pushContent, final String pushData, final IRongCallback.ISendMessageCallback callback) {
        sendMessage(message, pushContent, pushData, null, callback);
    }

    @Override // io.rong.imlib.RongIMClient
    public void sendMessage(final Message message, final String pushContent, final String pushData, final SendMessageOption option, final IRongCallback.ISendMessageCallback callback) {
        RongCoreClient.getInstance().sendMessage(message, pushContent, pushData, option, new IRongCoreCallback.ISendMessageCallback() { // from class: io.rong.imlib.RongIMClientImpl.42
            @Override // io.rong.imlib.IRongCoreCallback.ISendMessageCallback
            public void onAttached(Message message2) {
                IRongCallback.ISendMessageCallback iSendMessageCallback = callback;
                if (iSendMessageCallback != null) {
                    iSendMessageCallback.onAttached(message2);
                }
            }

            @Override // io.rong.imlib.IRongCoreCallback.ISendMessageCallback
            public void onSuccess(Message message2) {
                IRongCallback.ISendMessageCallback iSendMessageCallback = callback;
                if (iSendMessageCallback != null) {
                    iSendMessageCallback.onSuccess(message2);
                }
            }

            @Override // io.rong.imlib.IRongCoreCallback.ISendMessageCallback
            public void onError(Message message2, IRongCoreEnum.CoreErrorCode coreErrorCode) {
                IRongCallback.ISendMessageCallback iSendMessageCallback = callback;
                if (iSendMessageCallback != null) {
                    iSendMessageCallback.onError(message2, RongIMClient.ErrorCode.valueOf(coreErrorCode.getValue()));
                }
            }
        });
    }

    @Override // io.rong.imlib.RongIMClient
    public void sendDirectionalMessage(Conversation.ConversationType type, String targetId, MessageContent content, final String[] userIds, final String pushContent, final String pushData, final IRongCallback.ISendMessageCallback callback) {
        RongCoreClient.getInstance().sendDirectionalMessage(type, targetId, content, userIds, pushContent, pushData, new IRongCoreCallback.ISendMessageCallback() { // from class: io.rong.imlib.RongIMClientImpl.43
            @Override // io.rong.imlib.IRongCoreCallback.ISendMessageCallback
            public void onAttached(Message message) {
                IRongCallback.ISendMessageCallback iSendMessageCallback = callback;
                if (iSendMessageCallback != null) {
                    iSendMessageCallback.onAttached(message);
                }
            }

            @Override // io.rong.imlib.IRongCoreCallback.ISendMessageCallback
            public void onSuccess(Message message) {
                IRongCallback.ISendMessageCallback iSendMessageCallback = callback;
                if (iSendMessageCallback != null) {
                    iSendMessageCallback.onSuccess(message);
                }
            }

            @Override // io.rong.imlib.IRongCoreCallback.ISendMessageCallback
            public void onError(Message message, IRongCoreEnum.CoreErrorCode coreErrorCode) {
                IRongCallback.ISendMessageCallback iSendMessageCallback = callback;
                if (iSendMessageCallback != null) {
                    iSendMessageCallback.onError(message, RongIMClient.ErrorCode.valueOf(coreErrorCode.getValue()));
                }
            }
        });
    }

    @Override // io.rong.imlib.RongIMClient
    public void sendImageMessage(Conversation.ConversationType type, String targetId, MessageContent content, String pushContent, String pushData, final RongIMClient.SendImageMessageCallback callback) {
        RongCoreClient.getInstance().sendImageMessage(type, targetId, content, pushContent, pushData, new IRongCoreCallback.SendImageMessageCallback() { // from class: io.rong.imlib.RongIMClientImpl.44
            @Override // io.rong.imlib.IRongCoreCallback.SendImageMessageCallback
            public void onAttached(Message message) {
                RongIMClient.SendImageMessageCallback sendImageMessageCallback = callback;
                if (sendImageMessageCallback != null) {
                    sendImageMessageCallback.onAttached(message);
                }
            }

            @Override // io.rong.imlib.IRongCoreCallback.SendImageMessageCallback
            public void onError(Message message, IRongCoreEnum.CoreErrorCode code) {
                RongIMClient.SendImageMessageCallback sendImageMessageCallback = callback;
                if (sendImageMessageCallback != null) {
                    sendImageMessageCallback.onError(message, RongIMClient.ErrorCode.valueOf(code.getValue()));
                }
            }

            @Override // io.rong.imlib.IRongCoreCallback.SendImageMessageCallback
            public void onSuccess(Message message) {
                RongIMClient.SendImageMessageCallback sendImageMessageCallback = callback;
                if (sendImageMessageCallback != null) {
                    sendImageMessageCallback.onSuccess(message);
                }
            }

            @Override // io.rong.imlib.IRongCoreCallback.SendImageMessageCallback
            public void onProgress(Message message, int progress) {
                RongIMClient.SendImageMessageCallback sendImageMessageCallback = callback;
                if (sendImageMessageCallback != null) {
                    sendImageMessageCallback.onProgress(message, progress);
                }
            }
        });
    }

    @Override // io.rong.imlib.RongIMClient
    public void sendImageMessage(Message message, final String pushContent, final String pushData, final RongIMClient.SendImageMessageCallback callback) {
        RongCoreClient.getInstance().sendImageMessage(message, pushContent, pushData, new IRongCoreCallback.SendImageMessageCallback() { // from class: io.rong.imlib.RongIMClientImpl.45
            @Override // io.rong.imlib.IRongCoreCallback.SendImageMessageCallback
            public void onAttached(Message message2) {
                RongIMClient.SendImageMessageCallback sendImageMessageCallback = callback;
                if (sendImageMessageCallback != null) {
                    sendImageMessageCallback.onAttached(message2);
                }
            }

            @Override // io.rong.imlib.IRongCoreCallback.SendImageMessageCallback
            public void onError(Message message2, IRongCoreEnum.CoreErrorCode code) {
                RongIMClient.SendImageMessageCallback sendImageMessageCallback = callback;
                if (sendImageMessageCallback != null) {
                    sendImageMessageCallback.onError(message2, RongIMClient.ErrorCode.valueOf(code.getValue()));
                }
            }

            @Override // io.rong.imlib.IRongCoreCallback.SendImageMessageCallback
            public void onSuccess(Message message2) {
                RongIMClient.SendImageMessageCallback sendImageMessageCallback = callback;
                if (sendImageMessageCallback != null) {
                    sendImageMessageCallback.onSuccess(message2);
                }
            }

            @Override // io.rong.imlib.IRongCoreCallback.SendImageMessageCallback
            public void onProgress(Message message2, int progress) {
                RongIMClient.SendImageMessageCallback sendImageMessageCallback = callback;
                if (sendImageMessageCallback != null) {
                    sendImageMessageCallback.onProgress(message2, progress);
                }
            }
        });
    }

    @Override // io.rong.imlib.RongIMClient
    public void sendImageMessage(final Message message, final String pushContent, final String pushData, final RongIMClient.SendImageMessageWithUploadListenerCallback callback) {
        RongCoreClient.getInstance().sendImageMessage(message, pushContent, pushData, new IRongCoreCallback.SendImageMessageWithUploadListenerCallback() { // from class: io.rong.imlib.RongIMClientImpl.46
            @Override // io.rong.imlib.IRongCoreCallback.SendImageMessageWithUploadListenerCallback
            public void onAttached(Message message2, IRongCoreListener.UploadImageStatusListener watcher) {
                RongIMClient.SendImageMessageWithUploadListenerCallback sendImageMessageWithUploadListenerCallback = callback;
                if (sendImageMessageWithUploadListenerCallback != null) {
                    sendImageMessageWithUploadListenerCallback.onAttached(message2, new RongIMClient.UploadImageStatusListener(watcher));
                }
            }

            @Override // io.rong.imlib.IRongCoreCallback.SendImageMessageWithUploadListenerCallback
            public void onError(Message message2, IRongCoreEnum.CoreErrorCode code) {
                RongIMClient.SendImageMessageWithUploadListenerCallback sendImageMessageWithUploadListenerCallback = callback;
                if (sendImageMessageWithUploadListenerCallback != null) {
                    sendImageMessageWithUploadListenerCallback.onError(message2, RongIMClient.ErrorCode.valueOf(code.getValue()));
                }
            }

            @Override // io.rong.imlib.IRongCoreCallback.SendImageMessageWithUploadListenerCallback
            public void onSuccess(Message message2) {
                RongIMClient.SendImageMessageWithUploadListenerCallback sendImageMessageWithUploadListenerCallback = callback;
                if (sendImageMessageWithUploadListenerCallback != null) {
                    sendImageMessageWithUploadListenerCallback.onSuccess(message2);
                }
            }

            @Override // io.rong.imlib.IRongCoreCallback.SendImageMessageWithUploadListenerCallback
            public void onProgress(Message message2, int progress) {
                RongIMClient.SendImageMessageWithUploadListenerCallback sendImageMessageWithUploadListenerCallback = callback;
                if (sendImageMessageWithUploadListenerCallback != null) {
                    sendImageMessageWithUploadListenerCallback.onProgress(message2, progress);
                }
            }
        });
    }

    @Override // io.rong.imlib.RongIMClient
    public void downloadMedia(Conversation.ConversationType conversationType, String targetId, final RongIMClient.MediaType mediaType, final String imageUrl, final RongIMClient.DownloadMediaCallback callback) {
        RongCoreClient.getInstance().downloadMedia(conversationType, targetId, IRongCoreEnum.MediaType.setValue(mediaType.getValue()), imageUrl, new IRongCoreCallback.DownloadMediaCallback() { // from class: io.rong.imlib.RongIMClientImpl.47
            @Override // io.rong.imlib.IRongCoreCallback.DownloadMediaCallback
            public void onProgress(int progress) {
                RongIMClient.DownloadMediaCallback downloadMediaCallback = callback;
                if (downloadMediaCallback != null) {
                    downloadMediaCallback.onProgress(progress);
                }
            }

            @Override // io.rong.imlib.IRongCoreCallback.ResultCallback
            public void onSuccess(String s) {
                RongIMClient.DownloadMediaCallback downloadMediaCallback = callback;
                if (downloadMediaCallback != null) {
                    downloadMediaCallback.onSuccess(s);
                }
            }

            @Override // io.rong.imlib.IRongCoreCallback.ResultCallback
            public void onError(IRongCoreEnum.CoreErrorCode e) {
                RongIMClient.DownloadMediaCallback downloadMediaCallback = callback;
                if (downloadMediaCallback != null) {
                    downloadMediaCallback.onError(RongIMClient.ErrorCode.valueOf(e.getValue()));
                }
            }
        });
    }

    @Override // io.rong.imlib.RongIMClient
    public void downloadMediaMessage(final Message message, final IRongCallback.IDownloadMediaMessageCallback callback) {
        RongCoreClient.getInstance().downloadMediaMessage(message, new IRongCoreCallback.IDownloadMediaMessageCallback() { // from class: io.rong.imlib.RongIMClientImpl.48
            @Override // io.rong.imlib.IRongCoreCallback.IDownloadMediaMessageCallback
            public void onSuccess(Message message2) {
                IRongCallback.IDownloadMediaMessageCallback iDownloadMediaMessageCallback = callback;
                if (iDownloadMediaMessageCallback != null) {
                    iDownloadMediaMessageCallback.onSuccess(message2);
                }
            }

            @Override // io.rong.imlib.IRongCoreCallback.IDownloadMediaMessageCallback
            public void onProgress(Message message2, int progress) {
                IRongCallback.IDownloadMediaMessageCallback iDownloadMediaMessageCallback = callback;
                if (iDownloadMediaMessageCallback != null) {
                    iDownloadMediaMessageCallback.onProgress(message2, progress);
                }
            }

            @Override // io.rong.imlib.IRongCoreCallback.IDownloadMediaMessageCallback
            public void onError(Message message2, IRongCoreEnum.CoreErrorCode code) {
                IRongCallback.IDownloadMediaMessageCallback iDownloadMediaMessageCallback = callback;
                if (iDownloadMediaMessageCallback != null) {
                    iDownloadMediaMessageCallback.onError(message2, RongIMClient.ErrorCode.valueOf(code.getValue()));
                }
            }

            @Override // io.rong.imlib.IRongCoreCallback.IDownloadMediaMessageCallback
            public void onCanceled(Message message2) {
                IRongCallback.IDownloadMediaMessageCallback iDownloadMediaMessageCallback = callback;
                if (iDownloadMediaMessageCallback != null) {
                    iDownloadMediaMessageCallback.onCanceled(message2);
                }
            }
        });
    }

    @Override // io.rong.imlib.RongIMClient
    public void downloadMediaFile(final String fileUniqueId, final String fileUrl, final String fileName, final String path, final IRongCallback.IDownloadMediaFileCallback callback) {
        RongCoreClient.getInstance().downloadMediaFile(fileUniqueId, fileUrl, fileName, path, new IRongCoreCallback.IDownloadMediaFileCallback() { // from class: io.rong.imlib.RongIMClientImpl.49
            @Override // io.rong.imlib.IRongCoreCallback.IDownloadMediaFileCallback
            public void onFileNameChanged(String newFileName) {
                IRongCallback.IDownloadMediaFileCallback iDownloadMediaFileCallback = callback;
                if (iDownloadMediaFileCallback != null) {
                    iDownloadMediaFileCallback.onFileNameChanged(newFileName);
                }
            }

            @Override // io.rong.imlib.IRongCoreCallback.IDownloadMediaFileCallback
            public void onSuccess() {
                IRongCallback.IDownloadMediaFileCallback iDownloadMediaFileCallback = callback;
                if (iDownloadMediaFileCallback != null) {
                    iDownloadMediaFileCallback.onSuccess();
                }
            }

            @Override // io.rong.imlib.IRongCoreCallback.IDownloadMediaFileCallback
            public void onProgress(int progress) {
                IRongCallback.IDownloadMediaFileCallback iDownloadMediaFileCallback = callback;
                if (iDownloadMediaFileCallback != null) {
                    iDownloadMediaFileCallback.onProgress(progress);
                }
            }

            @Override // io.rong.imlib.IRongCoreCallback.IDownloadMediaFileCallback
            public void onError(IRongCoreEnum.CoreErrorCode code) {
                IRongCallback.IDownloadMediaFileCallback iDownloadMediaFileCallback = callback;
                if (iDownloadMediaFileCallback != null) {
                    iDownloadMediaFileCallback.onError(RongIMClient.ErrorCode.valueOf(code.getValue()));
                }
            }

            @Override // io.rong.imlib.IRongCoreCallback.IDownloadMediaFileCallback
            public void onCanceled() {
                IRongCallback.IDownloadMediaFileCallback iDownloadMediaFileCallback = callback;
                if (iDownloadMediaFileCallback != null) {
                    iDownloadMediaFileCallback.onCanceled();
                }
            }
        });
    }

    @Override // io.rong.imlib.RongIMClient
    public void cancelSendMediaMessage(final Message message, final RongIMClient.OperationCallback callback) {
        RongCoreClient.getInstance().cancelSendMediaMessage(message, new IRongCoreCallback.OperationCallback() { // from class: io.rong.imlib.RongIMClientImpl.50
            @Override // io.rong.imlib.IRongCoreCallback.Callback
            public void onSuccess() {
                RongIMClient.OperationCallback operationCallback = callback;
                if (operationCallback != null) {
                    operationCallback.onSuccess();
                }
            }

            @Override // io.rong.imlib.IRongCoreCallback.Callback
            public void onError(IRongCoreEnum.CoreErrorCode coreErrorCode) {
                RongIMClient.OperationCallback operationCallback = callback;
                if (operationCallback != null) {
                    operationCallback.onError(RongIMClient.ErrorCode.valueOf(coreErrorCode.getValue()));
                }
            }
        });
    }

    @Override // io.rong.imlib.RongIMClient
    public void cancelDownloadMediaMessage(final Message message, final RongIMClient.OperationCallback callback) {
        RongCoreClient.getInstance().cancelDownloadMediaMessage(message, new IRongCoreCallback.OperationCallback() { // from class: io.rong.imlib.RongIMClientImpl.51
            @Override // io.rong.imlib.IRongCoreCallback.Callback
            public void onSuccess() {
                RongIMClient.OperationCallback operationCallback = callback;
                if (operationCallback != null) {
                    operationCallback.onSuccess();
                }
            }

            @Override // io.rong.imlib.IRongCoreCallback.Callback
            public void onError(IRongCoreEnum.CoreErrorCode coreErrorCode) {
                RongIMClient.OperationCallback operationCallback = callback;
                if (operationCallback != null) {
                    operationCallback.onError(RongIMClient.ErrorCode.valueOf(coreErrorCode.getValue()));
                }
            }
        });
    }

    @Override // io.rong.imlib.RongIMClient
    public void pauseDownloadMediaMessage(final Message message, final RongIMClient.OperationCallback callback) {
        RongCoreClient.getInstance().pauseDownloadMediaMessage(message, new IRongCoreCallback.OperationCallback() { // from class: io.rong.imlib.RongIMClientImpl.52
            @Override // io.rong.imlib.IRongCoreCallback.Callback
            public void onSuccess() {
                RongIMClient.OperationCallback operationCallback = callback;
                if (operationCallback != null) {
                    operationCallback.onSuccess();
                }
            }

            @Override // io.rong.imlib.IRongCoreCallback.Callback
            public void onError(IRongCoreEnum.CoreErrorCode coreErrorCode) {
                RongIMClient.OperationCallback operationCallback = callback;
                if (operationCallback != null) {
                    operationCallback.onError(RongIMClient.ErrorCode.valueOf(coreErrorCode.getValue()));
                }
            }
        });
    }

    @Override // io.rong.imlib.RongIMClient
    public void pauseDownloadMediaFile(final String fileUniqueId, final RongIMClient.OperationCallback callback) {
        RongCoreClient.getInstance().pauseDownloadMediaFile(fileUniqueId, new IRongCoreCallback.OperationCallback() { // from class: io.rong.imlib.RongIMClientImpl.53
            @Override // io.rong.imlib.IRongCoreCallback.Callback
            public void onSuccess() {
                RongIMClient.OperationCallback operationCallback = callback;
                if (operationCallback != null) {
                    operationCallback.onSuccess();
                }
            }

            @Override // io.rong.imlib.IRongCoreCallback.Callback
            public void onError(IRongCoreEnum.CoreErrorCode coreErrorCode) {
                RongIMClient.OperationCallback operationCallback = callback;
                if (operationCallback != null) {
                    operationCallback.onError(RongIMClient.ErrorCode.valueOf(coreErrorCode.getValue()));
                }
            }
        });
    }

    @Override // io.rong.imlib.RongIMClient
    public void getConversationNotificationStatus(final Conversation.ConversationType conversationType, final String targetId, final RongIMClient.ResultCallback<Conversation.ConversationNotificationStatus> callback) {
        RongCoreClient.getInstance().getConversationNotificationStatus(conversationType, targetId, new IRongCoreCallback.ResultCallback<Conversation.ConversationNotificationStatus>() { // from class: io.rong.imlib.RongIMClientImpl.54
            @Override // io.rong.imlib.IRongCoreCallback.ResultCallback
            public void onSuccess(Conversation.ConversationNotificationStatus conversationNotificationStatus) {
                RongIMClient.ResultCallback resultCallback = callback;
                if (resultCallback != null) {
                    resultCallback.onSuccess(conversationNotificationStatus);
                }
            }

            @Override // io.rong.imlib.IRongCoreCallback.ResultCallback
            public void onError(IRongCoreEnum.CoreErrorCode e) {
                RongIMClient.ResultCallback resultCallback = callback;
                if (resultCallback != null) {
                    resultCallback.onError(RongIMClient.ErrorCode.valueOf(e.getValue()));
                }
            }
        });
    }

    @Override // io.rong.imlib.RongIMClient
    public void setConversationNotificationStatus(final Conversation.ConversationType conversationType, final String targetId, final Conversation.ConversationNotificationStatus notificationStatus, final RongIMClient.ResultCallback<Conversation.ConversationNotificationStatus> callback) {
        RongCoreClient.getInstance().setConversationNotificationStatus(conversationType, targetId, notificationStatus, new IRongCoreCallback.ResultCallback<Conversation.ConversationNotificationStatus>() { // from class: io.rong.imlib.RongIMClientImpl.55
            @Override // io.rong.imlib.IRongCoreCallback.ResultCallback
            public void onSuccess(Conversation.ConversationNotificationStatus conversationNotificationStatus) {
                RongIMClient.ResultCallback resultCallback = callback;
                if (resultCallback != null) {
                    resultCallback.onSuccess(conversationNotificationStatus);
                }
            }

            @Override // io.rong.imlib.IRongCoreCallback.ResultCallback
            public void onError(IRongCoreEnum.CoreErrorCode e) {
                RongIMClient.ResultCallback resultCallback = callback;
                if (resultCallback != null) {
                    resultCallback.onError(RongIMClient.ErrorCode.valueOf(e.getValue()));
                }
            }
        });
    }

    @Override // io.rong.imlib.RongIMClient
    public String getCurrentUserId() {
        return RongCoreClient.getInstance().getCurrentUserId();
    }

    @Override // io.rong.imlib.RongIMClient
    public long getDeltaTime() {
        return RongCoreClient.getInstance().getDeltaTime();
    }

    @Override // io.rong.imlib.RongIMClient
    public void clearConversations(final RongIMClient.ResultCallback callback, final Conversation.ConversationType... conversationTypes) {
        RongCoreClient.getInstance().clearConversations(new IRongCoreCallback.ResultCallback() { // from class: io.rong.imlib.RongIMClientImpl.56
            @Override // io.rong.imlib.IRongCoreCallback.ResultCallback
            public void onSuccess(Object o) {
                RongIMClient.ResultCallback resultCallback = callback;
                if (resultCallback != null) {
                    resultCallback.onSuccess(o);
                }
            }

            @Override // io.rong.imlib.IRongCoreCallback.ResultCallback
            public void onError(IRongCoreEnum.CoreErrorCode e) {
                RongIMClient.ResultCallback resultCallback = callback;
                if (resultCallback != null) {
                    resultCallback.onError(RongIMClient.ErrorCode.valueOf(e.getValue()));
                }
            }
        }, conversationTypes);
    }

    @Override // io.rong.imlib.RongIMClient
    public void addToBlacklist(final String userId, final RongIMClient.OperationCallback callback) {
        RongCoreClient.getInstance().addToBlacklist(userId, new IRongCoreCallback.OperationCallback() { // from class: io.rong.imlib.RongIMClientImpl.57
            @Override // io.rong.imlib.IRongCoreCallback.Callback
            public void onSuccess() {
                RongIMClient.OperationCallback operationCallback = callback;
                if (operationCallback != null) {
                    operationCallback.onSuccess();
                }
            }

            @Override // io.rong.imlib.IRongCoreCallback.Callback
            public void onError(IRongCoreEnum.CoreErrorCode coreErrorCode) {
                RongIMClient.OperationCallback operationCallback = callback;
                if (operationCallback != null) {
                    operationCallback.onError(RongIMClient.ErrorCode.valueOf(coreErrorCode.getValue()));
                }
            }
        });
    }

    @Override // io.rong.imlib.RongIMClient
    public void getPrivateDownloadToken(String fileName, IRongCoreCallback.ResultCallback<String> callback) {
        RongCoreClient.getInstance().getPrivateDownloadToken(fileName, callback);
    }

    @Override // io.rong.imlib.RongIMClient
    public void removeFromBlacklist(final String userId, final RongIMClient.OperationCallback callback) {
        RongCoreClient.getInstance().removeFromBlacklist(userId, new IRongCoreCallback.OperationCallback() { // from class: io.rong.imlib.RongIMClientImpl.58
            @Override // io.rong.imlib.IRongCoreCallback.Callback
            public void onSuccess() {
                RongIMClient.OperationCallback operationCallback = callback;
                if (operationCallback != null) {
                    operationCallback.onSuccess();
                }
            }

            @Override // io.rong.imlib.IRongCoreCallback.Callback
            public void onError(IRongCoreEnum.CoreErrorCode coreErrorCode) {
                RongIMClient.OperationCallback operationCallback = callback;
                if (operationCallback != null) {
                    operationCallback.onError(RongIMClient.ErrorCode.valueOf(coreErrorCode.getValue()));
                }
            }
        });
    }

    @Override // io.rong.imlib.RongIMClient
    public void getBlacklistStatus(final String userId, final RongIMClient.ResultCallback<RongIMClient.BlacklistStatus> callback) {
        RongCoreClient.getInstance().getBlacklistStatus(userId, new IRongCoreCallback.ResultCallback<IRongCoreEnum.BlacklistStatus>() { // from class: io.rong.imlib.RongIMClientImpl.59
            @Override // io.rong.imlib.IRongCoreCallback.ResultCallback
            public void onSuccess(IRongCoreEnum.BlacklistStatus blacklistStatus) {
                RongIMClient.ResultCallback resultCallback = callback;
                if (resultCallback != null) {
                    resultCallback.onSuccess(RongIMClient.BlacklistStatus.setValue(blacklistStatus.getValue()));
                }
            }

            @Override // io.rong.imlib.IRongCoreCallback.ResultCallback
            public void onError(IRongCoreEnum.CoreErrorCode e) {
                RongIMClient.ResultCallback resultCallback = callback;
                if (resultCallback != null) {
                    resultCallback.onError(RongIMClient.ErrorCode.valueOf(e.getValue()));
                }
            }
        });
    }

    @Override // io.rong.imlib.RongIMClient
    public void getBlacklist(final RongIMClient.GetBlacklistCallback callback) {
        RongCoreClient.getInstance().getBlacklist(new IRongCoreCallback.GetBlacklistCallback() { // from class: io.rong.imlib.RongIMClientImpl.60
            @Override // io.rong.imlib.IRongCoreCallback.ResultCallback
            public void onSuccess(String[] strings) {
                RongIMClient.GetBlacklistCallback getBlacklistCallback = callback;
                if (getBlacklistCallback != null) {
                    getBlacklistCallback.onSuccess(strings);
                }
            }

            @Override // io.rong.imlib.IRongCoreCallback.ResultCallback
            public void onError(IRongCoreEnum.CoreErrorCode e) {
                RongIMClient.GetBlacklistCallback getBlacklistCallback = callback;
                if (getBlacklistCallback != null) {
                    getBlacklistCallback.onError(RongIMClient.ErrorCode.valueOf(e.getValue()));
                }
            }
        });
    }

    @Override // io.rong.imlib.RongIMClient
    public void setNotificationQuietHours(final String startTime, final int spanMinutes, final RongIMClient.OperationCallback callback) {
        RongCoreClient.getInstance().setNotificationQuietHours(startTime, spanMinutes, new IRongCoreCallback.OperationCallback() { // from class: io.rong.imlib.RongIMClientImpl.61
            @Override // io.rong.imlib.IRongCoreCallback.Callback
            public void onSuccess() {
                RongIMClient.OperationCallback operationCallback = callback;
                if (operationCallback != null) {
                    operationCallback.onSuccess();
                }
            }

            @Override // io.rong.imlib.IRongCoreCallback.Callback
            public void onError(IRongCoreEnum.CoreErrorCode coreErrorCode) {
                RongIMClient.OperationCallback operationCallback = callback;
                if (operationCallback != null) {
                    operationCallback.onError(RongIMClient.ErrorCode.valueOf(coreErrorCode.getValue()));
                }
            }
        });
    }

    @Override // io.rong.imlib.RongIMClient
    public void removeNotificationQuietHours(final RongIMClient.OperationCallback callback) {
        RongCoreClient.getInstance().removeNotificationQuietHours(new IRongCoreCallback.OperationCallback() { // from class: io.rong.imlib.RongIMClientImpl.62
            @Override // io.rong.imlib.IRongCoreCallback.Callback
            public void onSuccess() {
                RongIMClient.OperationCallback operationCallback = callback;
                if (operationCallback != null) {
                    operationCallback.onSuccess();
                }
            }

            @Override // io.rong.imlib.IRongCoreCallback.Callback
            public void onError(IRongCoreEnum.CoreErrorCode coreErrorCode) {
                RongIMClient.OperationCallback operationCallback = callback;
                if (operationCallback != null) {
                    operationCallback.onError(RongIMClient.ErrorCode.valueOf(coreErrorCode.getValue()));
                }
            }
        });
    }

    @Override // io.rong.imlib.RongIMClient
    public void clearMessagesUnreadStatus(final Conversation.ConversationType conversationType, final String targetId, final long timestamp, final RongIMClient.OperationCallback callback) {
        RongCoreClient.getInstance().clearMessagesUnreadStatus(conversationType, targetId, timestamp, new IRongCoreCallback.OperationCallback() { // from class: io.rong.imlib.RongIMClientImpl.63
            @Override // io.rong.imlib.IRongCoreCallback.Callback
            public void onSuccess() {
                RongIMClient.OperationCallback operationCallback = callback;
                if (operationCallback != null) {
                    operationCallback.onSuccess();
                }
            }

            @Override // io.rong.imlib.IRongCoreCallback.Callback
            public void onError(IRongCoreEnum.CoreErrorCode coreErrorCode) {
                RongIMClient.OperationCallback operationCallback = callback;
                if (operationCallback != null) {
                    operationCallback.onError(RongIMClient.ErrorCode.valueOf(coreErrorCode.getValue()));
                }
            }
        });
    }

    @Override // io.rong.imlib.RongIMClient
    public long getSendTimeByMessageId(int messageId) {
        return RongCoreClient.getInstance().getSendTimeByMessageId(messageId);
    }

    @Override // io.rong.imlib.RongIMClient
    public void getNotificationQuietHours(final RongIMClient.GetNotificationQuietHoursCallback callback) {
        RongCoreClient.getInstance().getNotificationQuietHours(new IRongCoreCallback.GetNotificationQuietHoursCallback() { // from class: io.rong.imlib.RongIMClientImpl.64
            @Override // io.rong.imlib.IRongCoreCallback.GetNotificationQuietHoursCallback
            public void onSuccess(String startTime, int spanMinutes) {
                RongIMClient.GetNotificationQuietHoursCallback getNotificationQuietHoursCallback = callback;
                if (getNotificationQuietHoursCallback != null) {
                    getNotificationQuietHoursCallback.onSuccess(startTime, spanMinutes);
                }
            }

            @Override // io.rong.imlib.IRongCoreCallback.GetNotificationQuietHoursCallback, io.rong.imlib.IRongCoreCallback.ResultCallback
            public void onError(IRongCoreEnum.CoreErrorCode coreErrorCode) {
                RongIMClient.GetNotificationQuietHoursCallback getNotificationQuietHoursCallback = callback;
                if (getNotificationQuietHoursCallback != null) {
                    getNotificationQuietHoursCallback.onError(RongIMClient.ErrorCode.valueOf(coreErrorCode.getValue()));
                }
            }
        });
    }

    @Override // io.rong.imlib.RongIMClient
    public void getMessageByUid(final String uid, final RongIMClient.ResultCallback<Message> callback) {
        RongCoreClient.getInstance().getMessageByUid(uid, new IRongCoreCallback.ResultCallback<Message>() { // from class: io.rong.imlib.RongIMClientImpl.65
            @Override // io.rong.imlib.IRongCoreCallback.ResultCallback
            public void onSuccess(Message message) {
                RongIMClient.ResultCallback resultCallback = callback;
                if (resultCallback != null) {
                    resultCallback.onSuccess(message);
                }
            }

            @Override // io.rong.imlib.IRongCoreCallback.ResultCallback
            public void onError(IRongCoreEnum.CoreErrorCode e) {
                RongIMClient.ResultCallback resultCallback = callback;
                if (resultCallback != null) {
                    resultCallback.onError(RongIMClient.ErrorCode.valueOf(e.getValue()));
                }
            }
        });
    }

    @Override // io.rong.imlib.RongIMClient
    public void switchAppKey(final String appKey) {
        RongCoreClient.getInstance().switchAppKey(appKey);
    }

    @Override // io.rong.imlib.RongIMClient
    public Collection<TypingStatus> getTypingUserListFromConversation(Conversation.ConversationType conversationType, String targetId) {
        return RongCoreClient.getInstance().getTypingUserListFromConversation(conversationType, targetId);
    }

    @Override // io.rong.imlib.RongIMClient
    public void sendTypingStatus(Conversation.ConversationType conversationType, String targetId, String typingContentType) {
        RongCoreClient.getInstance().sendTypingStatus(conversationType, targetId, typingContentType);
    }

    @Override // io.rong.imlib.RongIMClient
    public void sendReadReceiptMessage(Conversation.ConversationType conversationType, String targetId, long timestamp) {
        RongCoreClient.getInstance().sendReadReceiptMessage(conversationType, targetId, timestamp);
    }

    @Override // io.rong.imlib.RongIMClient
    public void sendReadReceiptMessage(Conversation.ConversationType conversationType, String targetId, long timestamp, final IRongCallback.ISendMessageCallback callback) {
        RongCoreClient.getInstance().sendReadReceiptMessage(conversationType, targetId, timestamp, new IRongCoreCallback.ISendMessageCallback() { // from class: io.rong.imlib.RongIMClientImpl.66
            @Override // io.rong.imlib.IRongCoreCallback.ISendMessageCallback
            public void onAttached(Message message) {
                IRongCallback.ISendMessageCallback iSendMessageCallback = callback;
                if (iSendMessageCallback != null) {
                    iSendMessageCallback.onAttached(message);
                }
            }

            @Override // io.rong.imlib.IRongCoreCallback.ISendMessageCallback
            public void onSuccess(Message message) {
                IRongCallback.ISendMessageCallback iSendMessageCallback = callback;
                if (iSendMessageCallback != null) {
                    iSendMessageCallback.onSuccess(message);
                }
            }

            @Override // io.rong.imlib.IRongCoreCallback.ISendMessageCallback
            public void onError(Message message, IRongCoreEnum.CoreErrorCode coreErrorCode) {
                IRongCallback.ISendMessageCallback iSendMessageCallback = callback;
                if (iSendMessageCallback != null) {
                    iSendMessageCallback.onError(message, RongIMClient.ErrorCode.valueOf(coreErrorCode.getValue()));
                }
            }
        });
    }

    @Override // io.rong.imlib.RongIMClient
    public void setOnReceiveDestructionMessageListener(final RongIMClient.OnReceiveDestructionMessageListener listener) {
        RongCoreClient.getInstance().setOnReceiveDestructionMessageListener(new IRongCoreListener.OnReceiveDestructionMessageListener() { // from class: io.rong.imlib.RongIMClientImpl.67
            @Override // io.rong.imlib.IRongCoreListener.OnReceiveDestructionMessageListener
            public void onReceive(Message message) {
                RongIMClient.OnReceiveDestructionMessageListener onReceiveDestructionMessageListener = listener;
                if (onReceiveDestructionMessageListener != null) {
                    onReceiveDestructionMessageListener.onReceive(message);
                }
            }
        });
    }

    @Override // io.rong.imlib.RongIMClient
    public void recallMessage(final Message message, final String pushContent, final RongIMClient.ResultCallback<RecallNotificationMessage> callback) {
        RongCoreClient.getInstance().recallMessage(message, pushContent, new IRongCoreCallback.ResultCallback<RecallNotificationMessage>() { // from class: io.rong.imlib.RongIMClientImpl.68
            @Override // io.rong.imlib.IRongCoreCallback.ResultCallback
            public void onSuccess(RecallNotificationMessage recallNotificationMessage) {
                RongIMClient.ResultCallback resultCallback = callback;
                if (resultCallback != null) {
                    resultCallback.onSuccess(recallNotificationMessage);
                }
            }

            @Override // io.rong.imlib.IRongCoreCallback.ResultCallback
            public void onError(IRongCoreEnum.CoreErrorCode e) {
                RongIMClient.ResultCallback resultCallback = callback;
                if (resultCallback != null) {
                    resultCallback.onError(RongIMClient.ErrorCode.valueOf(e.getValue()));
                }
            }
        });
    }

    @Override // io.rong.imlib.RongIMClient
    public void getUnreadMentionedMessages(final Conversation.ConversationType conversationType, final String targetId, final RongIMClient.ResultCallback<List<Message>> callback) {
        RongCoreClient.getInstance().getUnreadMentionedMessages(conversationType, targetId, new IRongCoreCallback.ResultCallback<List<Message>>() { // from class: io.rong.imlib.RongIMClientImpl.69
            @Override // io.rong.imlib.IRongCoreCallback.ResultCallback
            public void onSuccess(List<Message> messages) {
                RongIMClient.ResultCallback resultCallback = callback;
                if (resultCallback != null) {
                    resultCallback.onSuccess(messages);
                }
            }

            @Override // io.rong.imlib.IRongCoreCallback.ResultCallback
            public void onError(IRongCoreEnum.CoreErrorCode e) {
                RongIMClient.ResultCallback resultCallback = callback;
                if (resultCallback != null) {
                    resultCallback.onError(RongIMClient.ErrorCode.valueOf(e.getValue()));
                }
            }
        });
    }

    @Override // io.rong.imlib.RongIMClient
    public void sendMediaMessage(final Message message, final String pushContent, final String pushData, final IRongCallback.ISendMediaMessageCallback callback) {
        sendMediaMessage(message, pushContent, pushData, new SendMessageOption(), callback);
    }

    @Override // io.rong.imlib.RongIMClient
    public void sendMediaMessage(final Message message, final String pushContent, final String pushData, final SendMessageOption option, final IRongCallback.ISendMediaMessageCallback callback) {
        RongCoreClient.getInstance().sendMediaMessage(message, pushContent, pushData, option, new IRongCoreCallback.ISendMediaMessageCallback() { // from class: io.rong.imlib.RongIMClientImpl.70
            @Override // io.rong.imlib.IRongCoreCallback.ISendMediaMessageCallback
            public void onProgress(Message message2, int progress) {
                IRongCallback.ISendMediaMessageCallback iSendMediaMessageCallback = callback;
                if (iSendMediaMessageCallback != null) {
                    iSendMediaMessageCallback.onProgress(message2, progress);
                }
            }

            @Override // io.rong.imlib.IRongCoreCallback.ISendMediaMessageCallback
            public void onCanceled(Message message2) {
                IRongCallback.ISendMediaMessageCallback iSendMediaMessageCallback = callback;
                if (iSendMediaMessageCallback != null) {
                    iSendMediaMessageCallback.onCanceled(message2);
                }
            }

            @Override // io.rong.imlib.IRongCoreCallback.ISendMessageCallback
            public void onAttached(Message message2) {
                IRongCallback.ISendMediaMessageCallback iSendMediaMessageCallback = callback;
                if (iSendMediaMessageCallback != null) {
                    iSendMediaMessageCallback.onAttached(message2);
                }
            }

            @Override // io.rong.imlib.IRongCoreCallback.ISendMessageCallback
            public void onSuccess(Message message2) {
                IRongCallback.ISendMediaMessageCallback iSendMediaMessageCallback = callback;
                if (iSendMediaMessageCallback != null) {
                    iSendMediaMessageCallback.onSuccess(message2);
                }
            }

            @Override // io.rong.imlib.IRongCoreCallback.ISendMessageCallback
            public void onError(Message message2, IRongCoreEnum.CoreErrorCode coreErrorCode) {
                IRongCallback.ISendMediaMessageCallback iSendMediaMessageCallback = callback;
                if (iSendMediaMessageCallback != null) {
                    iSendMediaMessageCallback.onError(message2, RongIMClient.ErrorCode.valueOf(coreErrorCode.getValue()));
                }
            }
        });
    }

    @Override // io.rong.imlib.RongIMClient
    public void sendDirectionalMediaMessage(final Message message, final String[] userIds, final String pushContent, final String pushData, final IRongCallback.ISendMediaMessageCallback callback) {
        RongCoreClient.getInstance().sendDirectionalMediaMessage(message, userIds, pushContent, pushData, new IRongCoreCallback.ISendMediaMessageCallback() { // from class: io.rong.imlib.RongIMClientImpl.71
            @Override // io.rong.imlib.IRongCoreCallback.ISendMediaMessageCallback
            public void onProgress(Message message2, int progress) {
                IRongCallback.ISendMediaMessageCallback iSendMediaMessageCallback = callback;
                if (iSendMediaMessageCallback != null) {
                    iSendMediaMessageCallback.onProgress(message2, progress);
                }
            }

            @Override // io.rong.imlib.IRongCoreCallback.ISendMediaMessageCallback
            public void onCanceled(Message message2) {
                IRongCallback.ISendMediaMessageCallback iSendMediaMessageCallback = callback;
                if (iSendMediaMessageCallback != null) {
                    iSendMediaMessageCallback.onCanceled(message2);
                }
            }

            @Override // io.rong.imlib.IRongCoreCallback.ISendMessageCallback
            public void onAttached(Message message2) {
                IRongCallback.ISendMediaMessageCallback iSendMediaMessageCallback = callback;
                if (iSendMediaMessageCallback != null) {
                    iSendMediaMessageCallback.onAttached(message2);
                }
            }

            @Override // io.rong.imlib.IRongCoreCallback.ISendMessageCallback
            public void onSuccess(Message message2) {
                IRongCallback.ISendMediaMessageCallback iSendMediaMessageCallback = callback;
                if (iSendMediaMessageCallback != null) {
                    iSendMediaMessageCallback.onSuccess(message2);
                }
            }

            @Override // io.rong.imlib.IRongCoreCallback.ISendMessageCallback
            public void onError(Message message2, IRongCoreEnum.CoreErrorCode coreErrorCode) {
                IRongCallback.ISendMediaMessageCallback iSendMediaMessageCallback = callback;
                if (iSendMediaMessageCallback != null) {
                    iSendMediaMessageCallback.onError(message2, RongIMClient.ErrorCode.valueOf(coreErrorCode.getValue()));
                }
            }
        });
    }

    @Override // io.rong.imlib.RongIMClient
    public void sendMediaMessage(final Message message, final String pushContent, final String pushData, final IRongCallback.ISendMediaMessageCallbackWithUploader callback) {
        sendMediaMessage(message, pushContent, pushData, new SendMessageOption(), callback);
    }

    @Override // io.rong.imlib.RongIMClient
    public void sendMediaMessage(final Message message, final String pushContent, final String pushData, final SendMessageOption option, final IRongCallback.ISendMediaMessageCallbackWithUploader callback) {
        RongCoreClient.getInstance().sendMediaMessage(message, pushContent, pushData, option, new IRongCoreCallback.ISendMediaMessageCallbackWithUploader() { // from class: io.rong.imlib.RongIMClientImpl.72
            @Override // io.rong.imlib.IRongCoreCallback.ISendMediaMessageCallbackWithUploader
            public void onAttached(Message message2, IRongCoreCallback.MediaMessageUploader uploader) {
                IRongCallback.ISendMediaMessageCallbackWithUploader iSendMediaMessageCallbackWithUploader = callback;
                if (iSendMediaMessageCallbackWithUploader != null) {
                    iSendMediaMessageCallbackWithUploader.onAttached(message2, new IRongCallback.MediaMessageUploader(uploader));
                }
            }

            @Override // io.rong.imlib.IRongCoreCallback.ISendMediaMessageCallbackWithUploader
            public void onProgress(Message message2, int progress) {
                IRongCallback.ISendMediaMessageCallbackWithUploader iSendMediaMessageCallbackWithUploader = callback;
                if (iSendMediaMessageCallbackWithUploader != null) {
                    iSendMediaMessageCallbackWithUploader.onProgress(message2, progress);
                }
            }

            @Override // io.rong.imlib.IRongCoreCallback.ISendMediaMessageCallbackWithUploader
            public void onSuccess(Message message2) {
                IRongCallback.ISendMediaMessageCallbackWithUploader iSendMediaMessageCallbackWithUploader = callback;
                if (iSendMediaMessageCallbackWithUploader != null) {
                    iSendMediaMessageCallbackWithUploader.onSuccess(message2);
                }
            }

            @Override // io.rong.imlib.IRongCoreCallback.ISendMediaMessageCallbackWithUploader
            public void onError(Message message2, IRongCoreEnum.CoreErrorCode coreErrorCode) {
                IRongCallback.ISendMediaMessageCallbackWithUploader iSendMediaMessageCallbackWithUploader = callback;
                if (iSendMediaMessageCallbackWithUploader != null) {
                    iSendMediaMessageCallbackWithUploader.onError(message2, RongIMClient.ErrorCode.valueOf(coreErrorCode.getValue()));
                }
            }

            @Override // io.rong.imlib.IRongCoreCallback.ISendMediaMessageCallbackWithUploader
            public void onCanceled(Message message2) {
                IRongCallback.ISendMediaMessageCallbackWithUploader iSendMediaMessageCallbackWithUploader = callback;
                if (iSendMediaMessageCallbackWithUploader != null) {
                    iSendMediaMessageCallbackWithUploader.onCanceled(message2);
                }
            }
        });
    }

    @Override // io.rong.imlib.RongIMClient
    public void sendReadReceiptRequest(final Message message, final RongIMClient.OperationCallback callback) {
        RongCoreClient.getInstance().sendReadReceiptRequest(message, new IRongCoreCallback.OperationCallback() { // from class: io.rong.imlib.RongIMClientImpl.73
            @Override // io.rong.imlib.IRongCoreCallback.Callback
            public void onSuccess() {
                RongIMClient.OperationCallback operationCallback = callback;
                if (operationCallback != null) {
                    operationCallback.onSuccess();
                }
            }

            @Override // io.rong.imlib.IRongCoreCallback.Callback
            public void onError(IRongCoreEnum.CoreErrorCode coreErrorCode) {
                RongIMClient.OperationCallback operationCallback = callback;
                if (operationCallback != null) {
                    operationCallback.onError(RongIMClient.ErrorCode.valueOf(coreErrorCode.getValue()));
                }
            }
        });
    }

    @Override // io.rong.imlib.RongIMClient
    public void sendReadReceiptResponse(Conversation.ConversationType type, String targetId, final List<Message> messageList, final RongIMClient.OperationCallback callback) {
        RongCoreClient.getInstance().sendReadReceiptResponse(type, targetId, messageList, new IRongCoreCallback.OperationCallback() { // from class: io.rong.imlib.RongIMClientImpl.74
            @Override // io.rong.imlib.IRongCoreCallback.Callback
            public void onSuccess() {
                RongIMClient.OperationCallback operationCallback = callback;
                if (operationCallback != null) {
                    operationCallback.onSuccess();
                }
            }

            @Override // io.rong.imlib.IRongCoreCallback.Callback
            public void onError(IRongCoreEnum.CoreErrorCode coreErrorCode) {
                RongIMClient.OperationCallback operationCallback = callback;
                if (operationCallback != null) {
                    operationCallback.onError(RongIMClient.ErrorCode.valueOf(coreErrorCode.getValue()));
                }
            }
        });
    }

    @Override // io.rong.imlib.RongIMClient
    public void syncConversationReadStatus(Conversation.ConversationType type, String targetId, long timestamp, final RongIMClient.OperationCallback callback) {
        RongCoreClient.getInstance().syncConversationReadStatus(type, targetId, timestamp, new IRongCoreCallback.OperationCallback() { // from class: io.rong.imlib.RongIMClientImpl.75
            @Override // io.rong.imlib.IRongCoreCallback.Callback
            public void onSuccess() {
                RongIMClient.OperationCallback operationCallback = callback;
                if (operationCallback != null) {
                    operationCallback.onSuccess();
                }
            }

            @Override // io.rong.imlib.IRongCoreCallback.Callback
            public void onError(IRongCoreEnum.CoreErrorCode coreErrorCode) {
                RongIMClient.OperationCallback operationCallback = callback;
                if (operationCallback != null) {
                    operationCallback.onError(RongIMClient.ErrorCode.valueOf(coreErrorCode.getValue()));
                }
            }
        });
    }

    @Override // io.rong.imlib.RongIMClient
    public void setSyncConversationReadStatusListener(final RongIMClient.SyncConversationReadStatusListener listener) {
        RongCoreClient.getInstance().setSyncConversationReadStatusListener(new IRongCoreListener.SyncConversationReadStatusListener() { // from class: io.rong.imlib.RongIMClientImpl.76
            @Override // io.rong.imlib.IRongCoreListener.SyncConversationReadStatusListener
            public void onSyncConversationReadStatus(Conversation.ConversationType type, String targetId) {
                RongIMClient.SyncConversationReadStatusListener syncConversationReadStatusListener = listener;
                if (syncConversationReadStatusListener != null) {
                    syncConversationReadStatusListener.onSyncConversationReadStatus(type, targetId);
                }
            }
        });
    }

    @Override // io.rong.imlib.RongIMClient
    public void searchConversations(final String keyword, final Conversation.ConversationType[] conversationTypes, final String[] objectNames, final RongIMClient.ResultCallback<List<SearchConversationResult>> resultCallback) {
        RongCoreClient.getInstance().searchConversations(keyword, conversationTypes, objectNames, new IRongCoreCallback.ResultCallback<List<SearchConversationResult>>() { // from class: io.rong.imlib.RongIMClientImpl.77
            @Override // io.rong.imlib.IRongCoreCallback.ResultCallback
            public void onSuccess(List<SearchConversationResult> searchConversationResults) {
                RongIMClient.ResultCallback resultCallback2 = resultCallback;
                if (resultCallback2 != null) {
                    resultCallback2.onSuccess(searchConversationResults);
                }
            }

            @Override // io.rong.imlib.IRongCoreCallback.ResultCallback
            public void onError(IRongCoreEnum.CoreErrorCode e) {
                RongIMClient.ResultCallback resultCallback2 = resultCallback;
                if (resultCallback2 != null) {
                    resultCallback2.onError(RongIMClient.ErrorCode.valueOf(e.getValue()));
                }
            }
        });
    }

    @Override // io.rong.imlib.RongIMClient
    public void searchMessages(final Conversation.ConversationType conversationType, final String targetId, final String keyword, final int count, final long beginTime, final RongIMClient.ResultCallback<List<Message>> resultCallback) {
        RongCoreClient.getInstance().searchMessages(conversationType, targetId, keyword, count, beginTime, new IRongCoreCallback.ResultCallback<List<Message>>() { // from class: io.rong.imlib.RongIMClientImpl.78
            @Override // io.rong.imlib.IRongCoreCallback.ResultCallback
            public void onSuccess(List<Message> messages) {
                RongIMClient.ResultCallback resultCallback2 = resultCallback;
                if (resultCallback2 != null) {
                    resultCallback2.onSuccess(messages);
                }
            }

            @Override // io.rong.imlib.IRongCoreCallback.ResultCallback
            public void onError(IRongCoreEnum.CoreErrorCode e) {
                RongIMClient.ResultCallback resultCallback2 = resultCallback;
                if (resultCallback2 != null) {
                    resultCallback2.onError(RongIMClient.ErrorCode.valueOf(e.getValue()));
                }
            }
        });
    }

    @Override // io.rong.imlib.RongIMClient
    public void searchMessagesByUser(final Conversation.ConversationType conversationType, final String targetId, final String userId, final int count, final long beginTime, final RongIMClient.ResultCallback<List<Message>> resultCallback) {
        RongCoreClient.getInstance().searchMessagesByUser(conversationType, targetId, userId, count, beginTime, new IRongCoreCallback.ResultCallback<List<Message>>() { // from class: io.rong.imlib.RongIMClientImpl.79
            @Override // io.rong.imlib.IRongCoreCallback.ResultCallback
            public void onSuccess(List<Message> messages) {
                RongIMClient.ResultCallback resultCallback2 = resultCallback;
                if (resultCallback2 != null) {
                    resultCallback2.onSuccess(messages);
                }
            }

            @Override // io.rong.imlib.IRongCoreCallback.ResultCallback
            public void onError(IRongCoreEnum.CoreErrorCode e) {
                RongIMClient.ResultCallback resultCallback2 = resultCallback;
                if (resultCallback2 != null) {
                    resultCallback2.onError(RongIMClient.ErrorCode.valueOf(e.getValue()));
                }
            }
        });
    }

    @Override // io.rong.imlib.RongIMClient
    public void getHistoryMessages(final Conversation.ConversationType conversationType, final String targetId, final long sentTime, final int before, final int after, final RongIMClient.ResultCallback<List<Message>> resultCallback) {
        RongCoreClient.getInstance().getHistoryMessages(conversationType, targetId, sentTime, before, after, new IRongCoreCallback.ResultCallback<List<Message>>() { // from class: io.rong.imlib.RongIMClientImpl.80
            @Override // io.rong.imlib.IRongCoreCallback.ResultCallback
            public void onSuccess(List<Message> messages) {
                RongIMClient.ResultCallback resultCallback2 = resultCallback;
                if (resultCallback2 != null) {
                    resultCallback2.onSuccess(messages);
                }
            }

            @Override // io.rong.imlib.IRongCoreCallback.ResultCallback
            public void onError(IRongCoreEnum.CoreErrorCode e) {
                RongIMClient.ResultCallback resultCallback2 = resultCallback;
                if (resultCallback2 != null) {
                    resultCallback2.onError(RongIMClient.ErrorCode.valueOf(e.getValue()));
                }
            }
        });
    }

    @Override // io.rong.imlib.RongIMClient
    public void getVendorToken(final RongIMClient.ResultCallback<String> resultCallback) {
        RongCoreClient.getInstance().getVendorToken(new IRongCoreCallback.ResultCallback<String>() { // from class: io.rong.imlib.RongIMClientImpl.81
            @Override // io.rong.imlib.IRongCoreCallback.ResultCallback
            public void onSuccess(String s) {
                RongIMClient.ResultCallback resultCallback2 = resultCallback;
                if (resultCallback2 != null) {
                    resultCallback2.onSuccess(s);
                }
            }

            @Override // io.rong.imlib.IRongCoreCallback.ResultCallback
            public void onError(IRongCoreEnum.CoreErrorCode e) {
                RongIMClient.ResultCallback resultCallback2 = resultCallback;
                if (resultCallback2 != null) {
                    resultCallback2.onError(RongIMClient.ErrorCode.valueOf(e.getValue()));
                }
            }
        });
    }

    @Override // io.rong.imlib.RongIMClient
    public void setPushLanguage(RongIMClient.PushLanguage language, final RongIMClient.OperationCallback callback) {
        RongCoreClient.getInstance().setPushLanguage(IRongCoreEnum.PushLanguage.valueOf(language.getValue()), new IRongCoreCallback.OperationCallback() { // from class: io.rong.imlib.RongIMClientImpl.82
            @Override // io.rong.imlib.IRongCoreCallback.Callback
            public void onSuccess() {
                RongIMClient.OperationCallback operationCallback = callback;
                if (operationCallback != null) {
                    operationCallback.onSuccess();
                }
            }

            @Override // io.rong.imlib.IRongCoreCallback.Callback
            public void onError(IRongCoreEnum.CoreErrorCode coreErrorCode) {
                RongIMClient.OperationCallback operationCallback = callback;
                if (operationCallback != null) {
                    operationCallback.onError(RongIMClient.ErrorCode.valueOf(coreErrorCode.getValue()));
                }
            }
        });
    }

    @Override // io.rong.imlib.RongIMClient
    public void setPushLanguageCode(String language, final RongIMClient.OperationCallback callback) {
        RongCoreClient.getInstance().setPushLanguageCode(language, new IRongCoreCallback.OperationCallback() { // from class: io.rong.imlib.RongIMClientImpl.83
            @Override // io.rong.imlib.IRongCoreCallback.Callback
            public void onSuccess() {
                RongIMClient.OperationCallback operationCallback = callback;
                if (operationCallback != null) {
                    operationCallback.onSuccess();
                }
            }

            @Override // io.rong.imlib.IRongCoreCallback.Callback
            public void onError(IRongCoreEnum.CoreErrorCode coreErrorCode) {
                RongIMClient.OperationCallback operationCallback = callback;
                if (operationCallback != null) {
                    operationCallback.onError(RongIMClient.ErrorCode.valueOf(coreErrorCode.getValue()));
                }
            }
        });
    }

    @Override // io.rong.imlib.RongIMClient
    public void setPushContentShowStatus(boolean showStatus, final RongIMClient.OperationCallback callback) {
        RongCoreClient.getInstance().setPushContentShowStatus(showStatus, new IRongCoreCallback.OperationCallback() { // from class: io.rong.imlib.RongIMClientImpl.84
            @Override // io.rong.imlib.IRongCoreCallback.Callback
            public void onSuccess() {
                RongIMClient.OperationCallback operationCallback = callback;
                if (operationCallback != null) {
                    operationCallback.onSuccess();
                }
            }

            @Override // io.rong.imlib.IRongCoreCallback.Callback
            public void onError(IRongCoreEnum.CoreErrorCode coreErrorCode) {
                RongIMClient.OperationCallback operationCallback = callback;
                if (operationCallback != null) {
                    operationCallback.onError(RongIMClient.ErrorCode.valueOf(coreErrorCode.getValue()));
                }
            }
        });
    }

    @Override // io.rong.imlib.RongIMClient
    public void setPushReceiveStatus(boolean receiveStatus, final RongIMClient.OperationCallback callback) {
        RongCoreClient.getInstance().setPushReceiveStatus(receiveStatus, new IRongCoreCallback.OperationCallback() { // from class: io.rong.imlib.RongIMClientImpl.85
            @Override // io.rong.imlib.IRongCoreCallback.Callback
            public void onSuccess() {
                RongIMClient.OperationCallback operationCallback = callback;
                if (operationCallback != null) {
                    operationCallback.onSuccess();
                }
            }

            @Override // io.rong.imlib.IRongCoreCallback.Callback
            public void onError(IRongCoreEnum.CoreErrorCode coreErrorCode) {
                RongIMClient.OperationCallback operationCallback = callback;
                if (operationCallback != null) {
                    operationCallback.onError(RongIMClient.ErrorCode.valueOf(coreErrorCode.getValue()));
                }
            }
        });
    }

    @Override // io.rong.imlib.RongIMClient
    public void getPushLanguage(final RongIMClient.ResultCallback<RongIMClient.PushLanguage> callback) {
        RongCoreClient.getInstance().getPushLanguage(new IRongCoreCallback.ResultCallback<IRongCoreEnum.PushLanguage>() { // from class: io.rong.imlib.RongIMClientImpl.86
            @Override // io.rong.imlib.IRongCoreCallback.ResultCallback
            public void onSuccess(IRongCoreEnum.PushLanguage pushLanguage) {
                RongIMClient.ResultCallback resultCallback = callback;
                if (resultCallback != null) {
                    resultCallback.onSuccess(RongIMClient.PushLanguage.valueOf(pushLanguage.getValue()));
                }
            }

            @Override // io.rong.imlib.IRongCoreCallback.ResultCallback
            public void onError(IRongCoreEnum.CoreErrorCode e) {
                RongIMClient.ResultCallback resultCallback = callback;
                if (resultCallback != null) {
                    resultCallback.onError(RongIMClient.ErrorCode.valueOf(e.getValue()));
                }
            }
        });
    }

    @Override // io.rong.imlib.RongIMClient
    public void getPushContentShowStatus(final RongIMClient.ResultCallback<Boolean> callback) {
        RongCoreClient.getInstance().getPushContentShowStatus(new IRongCoreCallback.ResultCallback<Boolean>() { // from class: io.rong.imlib.RongIMClientImpl.87
            @Override // io.rong.imlib.IRongCoreCallback.ResultCallback
            public void onSuccess(Boolean aBoolean) {
                RongIMClient.ResultCallback resultCallback = callback;
                if (resultCallback != null) {
                    resultCallback.onSuccess(aBoolean);
                }
            }

            @Override // io.rong.imlib.IRongCoreCallback.ResultCallback
            public void onError(IRongCoreEnum.CoreErrorCode e) {
                RongIMClient.ResultCallback resultCallback = callback;
                if (resultCallback != null) {
                    resultCallback.onError(RongIMClient.ErrorCode.valueOf(e.getValue()));
                }
            }
        });
    }

    @Override // io.rong.imlib.RongIMClient
    public void getPushReceiveStatus(final RongIMClient.ResultCallback<Boolean> callback) {
        RongCoreClient.getInstance().getPushReceiveStatus(new IRongCoreCallback.ResultCallback<Boolean>() { // from class: io.rong.imlib.RongIMClientImpl.88
            @Override // io.rong.imlib.IRongCoreCallback.ResultCallback
            public void onSuccess(Boolean aBoolean) {
                RongIMClient.ResultCallback resultCallback = callback;
                if (resultCallback != null) {
                    resultCallback.onSuccess(aBoolean);
                }
            }

            @Override // io.rong.imlib.IRongCoreCallback.ResultCallback
            public void onError(IRongCoreEnum.CoreErrorCode e) {
                RongIMClient.ResultCallback resultCallback = callback;
                if (resultCallback != null) {
                    resultCallback.onError(RongIMClient.ErrorCode.valueOf(e.getValue()));
                }
            }
        });
    }

    @Override // io.rong.imlib.RongIMClient
    public void getOfflineMessageDuration(final RongIMClient.ResultCallback<String> callback) {
        RongCoreClient.getInstance().getOfflineMessageDuration(new IRongCoreCallback.ResultCallback<String>() { // from class: io.rong.imlib.RongIMClientImpl.89
            @Override // io.rong.imlib.IRongCoreCallback.ResultCallback
            public void onSuccess(String s) {
                RongIMClient.ResultCallback resultCallback = callback;
                if (resultCallback != null) {
                    resultCallback.onSuccess(s);
                }
            }

            @Override // io.rong.imlib.IRongCoreCallback.ResultCallback
            public void onError(IRongCoreEnum.CoreErrorCode e) {
                RongIMClient.ResultCallback resultCallback = callback;
                if (resultCallback != null) {
                    resultCallback.onError(RongIMClient.ErrorCode.valueOf(e.getValue()));
                }
            }
        });
    }

    @Override // io.rong.imlib.RongIMClient
    public void setOfflineMessageDuration(final int duration, final RongIMClient.ResultCallback<Long> callback) {
        RongCoreClient.getInstance().setOfflineMessageDuration(duration, new IRongCoreCallback.ResultCallback<Long>() { // from class: io.rong.imlib.RongIMClientImpl.90
            @Override // io.rong.imlib.IRongCoreCallback.ResultCallback
            public void onSuccess(Long aLong) {
                RongIMClient.ResultCallback resultCallback = callback;
                if (resultCallback != null) {
                    resultCallback.onSuccess(aLong);
                }
            }

            @Override // io.rong.imlib.IRongCoreCallback.ResultCallback
            public void onError(IRongCoreEnum.CoreErrorCode e) {
                RongIMClient.ResultCallback resultCallback = callback;
                if (resultCallback != null) {
                    resultCallback.onError(RongIMClient.ErrorCode.valueOf(e.getValue()));
                }
            }
        });
    }

    @Override // io.rong.imlib.RongIMClient
    public void setAppVer(String appVer) {
        RongCoreClientImpl.getInstanceForInterior().setAppVer(appVer);
    }

    @Override // io.rong.imlib.RongIMClient
    public void supportResumeBrokenTransfer(final String url, final RongIMClient.ResultCallback<Boolean> callback) {
        RongCoreClient.getInstance().supportResumeBrokenTransfer(url, new IRongCoreCallback.ResultCallback<Boolean>() { // from class: io.rong.imlib.RongIMClientImpl.91
            @Override // io.rong.imlib.IRongCoreCallback.ResultCallback
            public void onSuccess(Boolean aBoolean) {
                RongIMClient.ResultCallback resultCallback = callback;
                if (resultCallback != null) {
                    resultCallback.onSuccess(aBoolean);
                }
            }

            @Override // io.rong.imlib.IRongCoreCallback.ResultCallback
            public void onError(IRongCoreEnum.CoreErrorCode e) {
                RongIMClient.ResultCallback resultCallback = callback;
                if (resultCallback != null) {
                    resultCallback.onError(RongIMClient.ErrorCode.valueOf(e.getValue()));
                }
            }
        });
    }

    @Override // io.rong.imlib.RongIMClient
    public void getTheFirstUnreadMessage(final Conversation.ConversationType conversationType, final String targetId, final RongIMClient.ResultCallback<Message> callback) {
        RongCoreClient.getInstance().getTheFirstUnreadMessage(conversationType, targetId, new IRongCoreCallback.ResultCallback<Message>() { // from class: io.rong.imlib.RongIMClientImpl.92
            @Override // io.rong.imlib.IRongCoreCallback.ResultCallback
            public void onSuccess(Message message) {
                RongIMClient.ResultCallback resultCallback = callback;
                if (resultCallback != null) {
                    resultCallback.onSuccess(message);
                }
            }

            @Override // io.rong.imlib.IRongCoreCallback.ResultCallback
            public void onError(IRongCoreEnum.CoreErrorCode e) {
                RongIMClient.ResultCallback resultCallback = callback;
                if (resultCallback != null) {
                    resultCallback.onError(RongIMClient.ErrorCode.valueOf(e.getValue()));
                }
            }
        });
    }

    @Override // io.rong.imlib.RongIMClient
    public boolean isFileDownloading(int messageId) {
        return RongCoreClient.getInstance().isFileDownloading(messageId + "");
    }

    @Override // io.rong.imlib.RongIMClient
    public boolean isFileDownloading(String uid) {
        return RongCoreClient.getInstance().isFileDownloading(uid);
    }

    @Override // io.rong.imlib.RongIMClient
    public void setMessageReadTime(final long messageId, final long timestamp, final RongIMClient.OperationCallback callback) {
        RongCoreClient.getInstance().setMessageReadTime(messageId, timestamp, new IRongCoreCallback.OperationCallback() { // from class: io.rong.imlib.RongIMClientImpl.93
            @Override // io.rong.imlib.IRongCoreCallback.Callback
            public void onSuccess() {
                RongIMClient.OperationCallback operationCallback = callback;
                if (operationCallback != null) {
                    operationCallback.onSuccess();
                }
            }

            @Override // io.rong.imlib.IRongCoreCallback.Callback
            public void onError(IRongCoreEnum.CoreErrorCode coreErrorCode) {
                RongIMClient.OperationCallback operationCallback = callback;
                if (operationCallback != null) {
                    operationCallback.onError(RongIMClient.ErrorCode.valueOf(coreErrorCode.getValue()));
                }
            }
        });
    }

    @Override // io.rong.imlib.RongIMClient
    public int getVideoLimitTime() {
        return RongCoreClient.getInstance().getVideoLimitTime();
    }

    @Override // io.rong.imlib.RongIMClient
    public int getGIFLimitSize() {
        return RongCoreClient.getInstance().getGIFLimitSize();
    }

    @Override // io.rong.imlib.RongIMClient
    public void setReconnectKickEnable(final boolean enable) {
        RongCoreClient.getInstance().setReconnectKickEnable(enable);
    }

    @Override // io.rong.imlib.RongIMClient
    public void appOnStart() {
        RongCoreClient.getInstance().appOnStart();
    }

    @Override // io.rong.imlib.RongIMClient
    public void setRLogLevel(int pLevel) {
        RongCoreClient.getInstance().setRLogLevel(pLevel);
    }

    @Override // io.rong.imlib.RongIMClient
    public void setRLogFileMaxSize(long pSize) {
        RongCoreClient.getInstance().setRLogFileMaxSize(pSize);
    }

    @Override // io.rong.imlib.RongIMClient
    public void setUploadCallback(RLogReporter.UploadCallback pCallback) {
        RongCoreClient.getInstance().setUploadCallback(pCallback);
    }

    @Override // io.rong.imlib.RongIMClient
    @Deprecated
    public void uploadRLog() {
        RongCoreClientImpl.getInstanceForInterior().uploadRLog();
    }

    @Override // io.rong.imlib.RongIMClient
    public void beginDestructMessage(Message message, final RongIMClient.DestructCountDownTimerListener pListener) {
        RongCoreClient.getInstance().beginDestructMessage(message, new IRongCoreListener.DestructCountDownTimerListener() { // from class: io.rong.imlib.RongIMClientImpl.94
            @Override // io.rong.imlib.IRongCoreListener.DestructCountDownTimerListener
            public void onTick(long untilFinished, String messageId) {
                RongIMClient.DestructCountDownTimerListener destructCountDownTimerListener = pListener;
                if (destructCountDownTimerListener != null) {
                    destructCountDownTimerListener.onTick(untilFinished, messageId);
                }
            }

            @Override // io.rong.imlib.IRongCoreListener.DestructCountDownTimerListener
            public void onStop(String messageId) {
                RongIMClient.DestructCountDownTimerListener destructCountDownTimerListener = pListener;
                if (destructCountDownTimerListener != null) {
                    destructCountDownTimerListener.onStop(messageId);
                }
            }
        });
    }

    @Override // io.rong.imlib.RongIMClient
    public void stopDestructMessage(Message message) {
        RongCoreClient.getInstance().stopDestructMessage(message);
    }

    @Override // io.rong.imlib.RongIMClient
    public void cancelSDKHeartBeat() {
        RongCoreClient.getInstance().cancelSDKHeartBeat();
    }

    @Override // io.rong.imlib.RongIMClient
    public void sendPing() {
        RongCoreClient.getInstance().sendPing();
    }

    @Override // io.rong.imlib.RongIMClient
    public void setConversationStatusListener(final RongIMClient.ConversationStatusListener listener) {
        RongCoreClient.getInstance().setConversationStatusListener(new IRongCoreListener.ConversationStatusListener() { // from class: io.rong.imlib.RongIMClientImpl.95
            @Override // io.rong.imlib.IRongCoreListener.ConversationStatusListener
            public void onConversationStatusSync(IRongCoreEnum.CoreErrorCode code) {
            }

            @Override // io.rong.imlib.IRongCoreListener.ConversationStatusListener
            public void onStatusChanged(ConversationStatus[] conversationStatus) {
                RongIMClient.ConversationStatusListener conversationStatusListener = listener;
                if (conversationStatusListener != null) {
                    conversationStatusListener.onStatusChanged(conversationStatus);
                }
            }
        });
    }

    @Override // io.rong.imlib.RongIMClient
    public void setMessageExpansionListener(final RongIMClient.MessageExpansionListener listener) {
        RongCoreClient.getInstance().setMessageExpansionListener(new IRongCoreListener.MessageExpansionListener() { // from class: io.rong.imlib.RongIMClientImpl.96
            @Override // io.rong.imlib.IRongCoreListener.MessageExpansionListener
            public void onMessageExpansionUpdate(Map<String, String> expansion, Message message) {
                RongIMClient.MessageExpansionListener messageExpansionListener = listener;
                if (messageExpansionListener != null) {
                    messageExpansionListener.onMessageExpansionUpdate(expansion, message);
                }
            }

            @Override // io.rong.imlib.IRongCoreListener.MessageExpansionListener
            public void onMessageExpansionRemove(List<String> keyArray, Message message) {
                RongIMClient.MessageExpansionListener messageExpansionListener = listener;
                if (messageExpansionListener != null) {
                    messageExpansionListener.onMessageExpansionRemove(keyArray, message);
                }
            }
        });
    }

    @Override // io.rong.imlib.RongIMClient
    public void updateMessageExpansion(final Map<String, String> expansion, final String messageUId, final RongIMClient.OperationCallback callback) {
        RongCoreClient.getInstance().updateMessageExpansion(expansion, messageUId, new IRongCoreCallback.OperationCallback() { // from class: io.rong.imlib.RongIMClientImpl.97
            @Override // io.rong.imlib.IRongCoreCallback.Callback
            public void onSuccess() {
                RongIMClient.OperationCallback operationCallback = callback;
                if (operationCallback != null) {
                    operationCallback.onSuccess();
                }
            }

            @Override // io.rong.imlib.IRongCoreCallback.Callback
            public void onError(IRongCoreEnum.CoreErrorCode coreErrorCode) {
                RongIMClient.OperationCallback operationCallback = callback;
                if (operationCallback != null) {
                    operationCallback.onError(RongIMClient.ErrorCode.valueOf(coreErrorCode.getValue()));
                }
            }
        });
    }

    @Override // io.rong.imlib.RongIMClient
    public void removeMessageExpansion(final List<String> keyArray, final String messageUId, final RongIMClient.OperationCallback callback) {
        RongCoreClient.getInstance().removeMessageExpansion(keyArray, messageUId, new IRongCoreCallback.OperationCallback() { // from class: io.rong.imlib.RongIMClientImpl.98
            @Override // io.rong.imlib.IRongCoreCallback.Callback
            public void onSuccess() {
                RongIMClient.OperationCallback operationCallback = callback;
                if (operationCallback != null) {
                    operationCallback.onSuccess();
                }
            }

            @Override // io.rong.imlib.IRongCoreCallback.Callback
            public void onError(IRongCoreEnum.CoreErrorCode coreErrorCode) {
                RongIMClient.OperationCallback operationCallback = callback;
                if (operationCallback != null) {
                    operationCallback.onError(RongIMClient.ErrorCode.valueOf(coreErrorCode.getValue()));
                }
            }
        });
    }

    @Override // io.rong.imlib.RongIMClient
    public void getChatroomHistoryMessages(final String targetId, final long recordTime, final int count, final RongIMClient.TimestampOrder order, final IRongCallback.IChatRoomHistoryMessageCallback callback) {
        IRongCoreEnum.TimestampOrder timestampOrder = IRongCoreEnum.TimestampOrder.RC_TIMESTAMP_ASC;
        if (order == RongIMClient.TimestampOrder.RC_TIMESTAMP_DESC) {
            timestampOrder = IRongCoreEnum.TimestampOrder.RC_TIMESTAMP_DESC;
        }
        RongChatRoomClient.getInstance().getChatroomHistoryMessages(targetId, recordTime, count, timestampOrder, new IRongCoreCallback.IChatRoomHistoryMessageCallback() { // from class: io.rong.imlib.RongIMClientImpl.99
            @Override // io.rong.imlib.IRongCoreCallback.IChatRoomHistoryMessageCallback
            public void onSuccess(List<Message> messages, long syncTime) {
                IRongCallback.IChatRoomHistoryMessageCallback iChatRoomHistoryMessageCallback = callback;
                if (iChatRoomHistoryMessageCallback != null) {
                    iChatRoomHistoryMessageCallback.onSuccess(messages, syncTime);
                }
            }

            @Override // io.rong.imlib.IRongCoreCallback.IChatRoomHistoryMessageCallback
            public void onError(IRongCoreEnum.CoreErrorCode code) {
                IRongCallback.IChatRoomHistoryMessageCallback iChatRoomHistoryMessageCallback = callback;
                if (iChatRoomHistoryMessageCallback != null) {
                    iChatRoomHistoryMessageCallback.onError(RongIMClient.ErrorCode.valueOf(code.getValue()));
                }
            }
        });
    }

    @Override // io.rong.imlib.RongIMClient
    public void getChatRoomInfo(final String chatRoomId, final int defMemberCount, final ChatRoomInfo.ChatRoomMemberOrder order, final RongIMClient.ResultCallback<ChatRoomInfo> callback) {
        RongChatRoomClient.getInstance().getChatRoomInfo(chatRoomId, defMemberCount, order, new IRongCoreCallback.ResultCallback<ChatRoomInfo>() { // from class: io.rong.imlib.RongIMClientImpl.100
            @Override // io.rong.imlib.IRongCoreCallback.ResultCallback
            public void onSuccess(ChatRoomInfo chatRoomInfo) {
                RongIMClient.ResultCallback resultCallback = callback;
                if (resultCallback != null) {
                    resultCallback.onSuccess(chatRoomInfo);
                }
            }

            @Override // io.rong.imlib.IRongCoreCallback.ResultCallback
            public void onError(IRongCoreEnum.CoreErrorCode e) {
                RongIMClient.ResultCallback resultCallback = callback;
                if (resultCallback != null) {
                    resultCallback.onError(RongIMClient.ErrorCode.valueOf(e.getValue()));
                }
            }
        });
    }

    @Override // io.rong.imlib.RongIMClient
    public void joinChatRoom(final String chatRoomId, final int defMessageCount, final RongIMClient.OperationCallback callback) {
        RongChatRoomClient.getInstance().joinChatRoom(chatRoomId, defMessageCount, new IRongCoreCallback.OperationCallback() { // from class: io.rong.imlib.RongIMClientImpl.101
            @Override // io.rong.imlib.IRongCoreCallback.Callback
            public void onSuccess() {
                RongIMClient.OperationCallback operationCallback = callback;
                if (operationCallback != null) {
                    operationCallback.onSuccess();
                }
            }

            @Override // io.rong.imlib.IRongCoreCallback.Callback
            public void onError(IRongCoreEnum.CoreErrorCode coreErrorCode) {
                RongIMClient.OperationCallback operationCallback = callback;
                if (operationCallback != null) {
                    operationCallback.onError(RongIMClient.ErrorCode.valueOf(coreErrorCode.getValue()));
                }
            }
        });
    }

    @Override // io.rong.imlib.RongIMClient
    public void joinExistChatRoom(final String chatRoomId, final int defMessageCount, final RongIMClient.OperationCallback callback) {
        RongChatRoomClient.getInstance().joinExistChatRoom(chatRoomId, defMessageCount, new IRongCoreCallback.OperationCallback() { // from class: io.rong.imlib.RongIMClientImpl.102
            @Override // io.rong.imlib.IRongCoreCallback.Callback
            public void onSuccess() {
                RongIMClient.OperationCallback operationCallback = callback;
                if (operationCallback != null) {
                    operationCallback.onSuccess();
                }
            }

            @Override // io.rong.imlib.IRongCoreCallback.Callback
            public void onError(IRongCoreEnum.CoreErrorCode coreErrorCode) {
                RongIMClient.OperationCallback operationCallback = callback;
                if (operationCallback != null) {
                    operationCallback.onError(RongIMClient.ErrorCode.valueOf(coreErrorCode.getValue()));
                }
            }
        });
    }

    @Override // io.rong.imlib.RongIMClient
    public void bindChatRoomWithRTCRoom(String chatRoomId, String RTCRoomId, final RongIMClient.OperationCallback callback) {
        RongChatRoomClient.getInstance().bindChatRoomWithRTCRoom(chatRoomId, RTCRoomId, new IRongCoreCallback.OperationCallback() { // from class: io.rong.imlib.RongIMClientImpl.103
            @Override // io.rong.imlib.IRongCoreCallback.Callback
            public void onSuccess() {
                RongIMClient.OperationCallback operationCallback = callback;
                if (operationCallback != null) {
                    operationCallback.onSuccess();
                }
            }

            @Override // io.rong.imlib.IRongCoreCallback.Callback
            public void onError(IRongCoreEnum.CoreErrorCode coreErrorCode) {
                RongIMClient.OperationCallback operationCallback = callback;
                if (operationCallback != null) {
                    operationCallback.onError(RongIMClient.ErrorCode.valueOf(coreErrorCode.getValue()));
                }
            }
        });
    }

    @Override // io.rong.imlib.RongIMClient
    public void quitChatRoom(final String chatRoomId, final RongIMClient.OperationCallback callback) {
        RongChatRoomClient.getInstance().quitChatRoom(chatRoomId, new IRongCoreCallback.OperationCallback() { // from class: io.rong.imlib.RongIMClientImpl.104
            @Override // io.rong.imlib.IRongCoreCallback.Callback
            public void onSuccess() {
                RongIMClient.OperationCallback operationCallback = callback;
                if (operationCallback != null) {
                    operationCallback.onSuccess();
                }
            }

            @Override // io.rong.imlib.IRongCoreCallback.Callback
            public void onError(IRongCoreEnum.CoreErrorCode coreErrorCode) {
                RongIMClient.OperationCallback operationCallback = callback;
                if (operationCallback != null) {
                    operationCallback.onError(RongIMClient.ErrorCode.valueOf(coreErrorCode.getValue()));
                }
            }
        });
    }

    @Override // io.rong.imlib.RongIMClient
    public void setChatRoomEntry(final String chatRoomId, final String key, final String value, final boolean sendNotification, final boolean autoDelete, final String notificationExtra, final RongIMClient.OperationCallback callback) {
        RongChatRoomClient.getInstance().setChatRoomEntry(chatRoomId, key, value, sendNotification, autoDelete, notificationExtra, new IRongCoreCallback.OperationCallback() { // from class: io.rong.imlib.RongIMClientImpl.105
            @Override // io.rong.imlib.IRongCoreCallback.Callback
            public void onSuccess() {
                RongIMClient.OperationCallback operationCallback = callback;
                if (operationCallback != null) {
                    operationCallback.onSuccess();
                }
            }

            @Override // io.rong.imlib.IRongCoreCallback.Callback
            public void onError(IRongCoreEnum.CoreErrorCode coreErrorCode) {
                RongIMClient.OperationCallback operationCallback = callback;
                if (operationCallback != null) {
                    operationCallback.onError(RongIMClient.ErrorCode.valueOf(coreErrorCode.getValue()));
                }
            }
        });
    }

    @Override // io.rong.imlib.RongIMClient
    public void forceSetChatRoomEntry(final String chatRoomId, final String key, final String value, final boolean sendNotification, final boolean autoDelete, final String notificationExtra, final RongIMClient.OperationCallback callback) {
        RongChatRoomClient.getInstance().forceSetChatRoomEntry(chatRoomId, key, value, sendNotification, autoDelete, notificationExtra, new IRongCoreCallback.OperationCallback() { // from class: io.rong.imlib.RongIMClientImpl.106
            @Override // io.rong.imlib.IRongCoreCallback.Callback
            public void onSuccess() {
                RongIMClient.OperationCallback operationCallback = callback;
                if (operationCallback != null) {
                    operationCallback.onSuccess();
                }
            }

            @Override // io.rong.imlib.IRongCoreCallback.Callback
            public void onError(IRongCoreEnum.CoreErrorCode coreErrorCode) {
                RongIMClient.OperationCallback operationCallback = callback;
                if (operationCallback != null) {
                    operationCallback.onError(RongIMClient.ErrorCode.valueOf(coreErrorCode.getValue()));
                }
            }
        });
    }

    @Override // io.rong.imlib.RongIMClient
    public void getChatRoomEntry(final String chatRoomId, final String key, final RongIMClient.ResultCallback<Map<String, String>> callback) {
        RongChatRoomClient.getInstance().getChatRoomEntry(chatRoomId, key, new IRongCoreCallback.ResultCallback<Map<String, String>>() { // from class: io.rong.imlib.RongIMClientImpl.107
            @Override // io.rong.imlib.IRongCoreCallback.ResultCallback
            public void onSuccess(Map<String, String> stringStringMap) {
                RongIMClient.ResultCallback resultCallback = callback;
                if (resultCallback != null) {
                    resultCallback.onSuccess(stringStringMap);
                }
            }

            @Override // io.rong.imlib.IRongCoreCallback.ResultCallback
            public void onError(IRongCoreEnum.CoreErrorCode e) {
                RongIMClient.ResultCallback resultCallback = callback;
                if (resultCallback != null) {
                    resultCallback.onError(RongIMClient.ErrorCode.valueOf(e.getValue()));
                }
            }
        });
    }

    @Override // io.rong.imlib.RongIMClient
    public void getAllChatRoomEntries(final String chatRoomId, final RongIMClient.ResultCallback<Map<String, String>> callback) {
        RongChatRoomClient.getInstance().getAllChatRoomEntries(chatRoomId, new IRongCoreCallback.ResultCallback<Map<String, String>>() { // from class: io.rong.imlib.RongIMClientImpl.108
            @Override // io.rong.imlib.IRongCoreCallback.ResultCallback
            public void onSuccess(Map<String, String> stringStringMap) {
                RongIMClient.ResultCallback resultCallback = callback;
                if (resultCallback != null) {
                    resultCallback.onSuccess(stringStringMap);
                }
            }

            @Override // io.rong.imlib.IRongCoreCallback.ResultCallback
            public void onError(IRongCoreEnum.CoreErrorCode e) {
                RongIMClient.ResultCallback resultCallback = callback;
                if (resultCallback != null) {
                    resultCallback.onError(RongIMClient.ErrorCode.valueOf(e.getValue()));
                }
            }
        });
    }

    @Override // io.rong.imlib.RongIMClient
    public void removeChatRoomEntry(final String chatRoomId, final String key, final Boolean sendNotification, final String notificationExtra, final RongIMClient.OperationCallback callback) {
        RongChatRoomClient.getInstance().removeChatRoomEntry(chatRoomId, key, sendNotification.booleanValue(), notificationExtra, new IRongCoreCallback.OperationCallback() { // from class: io.rong.imlib.RongIMClientImpl.109
            @Override // io.rong.imlib.IRongCoreCallback.Callback
            public void onSuccess() {
                RongIMClient.OperationCallback operationCallback = callback;
                if (operationCallback != null) {
                    operationCallback.onSuccess();
                }
            }

            @Override // io.rong.imlib.IRongCoreCallback.Callback
            public void onError(IRongCoreEnum.CoreErrorCode coreErrorCode) {
                RongIMClient.OperationCallback operationCallback = callback;
                if (operationCallback != null) {
                    operationCallback.onError(RongIMClient.ErrorCode.valueOf(coreErrorCode.getValue()));
                }
            }
        });
    }

    @Override // io.rong.imlib.RongIMClient
    public void forceRemoveChatRoomEntry(final String chatRoomId, final String key, final Boolean sendNotification, final String notificationExtra, final RongIMClient.OperationCallback callback) {
        RongChatRoomClient.getInstance().forceRemoveChatRoomEntry(chatRoomId, key, sendNotification.booleanValue(), notificationExtra, new IRongCoreCallback.OperationCallback() { // from class: io.rong.imlib.RongIMClientImpl.110
            @Override // io.rong.imlib.IRongCoreCallback.Callback
            public void onSuccess() {
                RongIMClient.OperationCallback operationCallback = callback;
                if (operationCallback != null) {
                    operationCallback.onSuccess();
                }
            }

            @Override // io.rong.imlib.IRongCoreCallback.Callback
            public void onError(IRongCoreEnum.CoreErrorCode coreErrorCode) {
                RongIMClient.OperationCallback operationCallback = callback;
                if (operationCallback != null) {
                    operationCallback.onError(RongIMClient.ErrorCode.valueOf(coreErrorCode.getValue()));
                }
            }
        });
    }

    @Override // io.rong.imlib.RongIMClient
    public void setKVStatusListener(final RongIMClient.KVStatusListener listener) {
        if (this.internalKVStatusListener == null) {
            this.internalKVStatusListener = new RongChatRoomClient.KVStatusListener() { // from class: io.rong.imlib.RongIMClientImpl.111
                @Override // io.rong.imlib.chatroom.base.RongChatRoomClient.KVStatusListener
                public void onChatRoomKVSync(String roomId) {
                    RongIMClient.KVStatusListener kVStatusListener = RongIMClientImpl.this.mKVStatusListener;
                    if (kVStatusListener != null) {
                        kVStatusListener.onChatRoomKVSync(roomId);
                    }
                }

                @Override // io.rong.imlib.chatroom.base.RongChatRoomClient.KVStatusListener
                public void onChatRoomKVUpdate(String roomId, Map<String, String> chatRoomKvMap) {
                    RongIMClient.KVStatusListener kVStatusListener = RongIMClientImpl.this.mKVStatusListener;
                    if (kVStatusListener != null) {
                        kVStatusListener.onChatRoomKVUpdate(roomId, chatRoomKvMap);
                    }
                }

                @Override // io.rong.imlib.chatroom.base.RongChatRoomClient.KVStatusListener
                public void onChatRoomKVRemove(String roomId, Map<String, String> chatRoomKvMap) {
                    RongIMClient.KVStatusListener kVStatusListener = RongIMClientImpl.this.mKVStatusListener;
                    if (kVStatusListener != null) {
                        kVStatusListener.onChatRoomKVRemove(roomId, chatRoomKvMap);
                    }
                }
            };
            RongChatRoomClient.getInstance().setKVStatusListener(this.internalKVStatusListener);
        }
        this.mKVStatusListener = listener;
    }

    @Override // io.rong.imlib.RongIMClient
    public void searchPublicService(final RongIMClient.SearchType searchType, final String keywords, final RongIMClient.ResultCallback<PublicServiceProfileList> callback) {
        IRongCoreEnum.SearchType searchType2 = IRongCoreEnum.SearchType.EXACT;
        if (searchType == RongIMClient.SearchType.FUZZY) {
            searchType2 = IRongCoreEnum.SearchType.FUZZY;
        }
        RongPublicServiceClient.getInstance().searchPublicService(searchType2, keywords, new IRongCoreCallback.ResultCallback<PublicServiceProfileList>() { // from class: io.rong.imlib.RongIMClientImpl.112
            @Override // io.rong.imlib.IRongCoreCallback.ResultCallback
            public void onSuccess(PublicServiceProfileList publicServiceProfileList) {
                RongIMClient.ResultCallback resultCallback = callback;
                if (resultCallback != null) {
                    resultCallback.onSuccess(publicServiceProfileList);
                }
            }

            @Override // io.rong.imlib.IRongCoreCallback.ResultCallback
            public void onError(IRongCoreEnum.CoreErrorCode e) {
                RongIMClient.ResultCallback resultCallback = callback;
                if (resultCallback != null) {
                    resultCallback.onError(RongIMClient.ErrorCode.valueOf(e.getValue()));
                }
            }
        });
    }

    @Override // io.rong.imlib.RongIMClient
    public void searchPublicServiceByType(Conversation.PublicServiceType publicServiceType, final RongIMClient.SearchType searchType, final String keywords, final RongIMClient.ResultCallback<PublicServiceProfileList> callback) {
        IRongCoreEnum.SearchType searchType2 = IRongCoreEnum.SearchType.EXACT;
        if (searchType == RongIMClient.SearchType.FUZZY) {
            searchType2 = IRongCoreEnum.SearchType.FUZZY;
        }
        RongPublicServiceClient.getInstance().searchPublicServiceByType(publicServiceType, searchType2, keywords, new IRongCoreCallback.ResultCallback<PublicServiceProfileList>() { // from class: io.rong.imlib.RongIMClientImpl.113
            @Override // io.rong.imlib.IRongCoreCallback.ResultCallback
            public void onSuccess(PublicServiceProfileList publicServiceProfileList) {
                RongIMClient.ResultCallback resultCallback = callback;
                if (resultCallback != null) {
                    resultCallback.onSuccess(publicServiceProfileList);
                }
            }

            @Override // io.rong.imlib.IRongCoreCallback.ResultCallback
            public void onError(IRongCoreEnum.CoreErrorCode e) {
                RongIMClient.ResultCallback resultCallback = callback;
                if (resultCallback != null) {
                    resultCallback.onError(RongIMClient.ErrorCode.valueOf(e.getValue()));
                }
            }
        });
    }

    @Override // io.rong.imlib.RongIMClient
    public void subscribePublicService(final Conversation.PublicServiceType publicServiceType, final String publicServiceId, final RongIMClient.OperationCallback callback) {
        RongPublicServiceClient.getInstance().subscribePublicService(publicServiceType, publicServiceId, new IRongCoreCallback.OperationCallback() { // from class: io.rong.imlib.RongIMClientImpl.114
            @Override // io.rong.imlib.IRongCoreCallback.Callback
            public void onSuccess() {
                RongIMClient.OperationCallback operationCallback = callback;
                if (operationCallback != null) {
                    operationCallback.onSuccess();
                }
            }

            @Override // io.rong.imlib.IRongCoreCallback.Callback
            public void onError(IRongCoreEnum.CoreErrorCode coreErrorCode) {
                RongIMClient.OperationCallback operationCallback = callback;
                if (operationCallback != null) {
                    operationCallback.onError(RongIMClient.ErrorCode.valueOf(coreErrorCode.getValue()));
                }
            }
        });
    }

    @Override // io.rong.imlib.RongIMClient
    public void unsubscribePublicService(final Conversation.PublicServiceType publicServiceType, final String publicServiceId, final RongIMClient.OperationCallback callback) {
        RongPublicServiceClient.getInstance().unsubscribePublicService(publicServiceType, publicServiceId, new IRongCoreCallback.OperationCallback() { // from class: io.rong.imlib.RongIMClientImpl.115
            @Override // io.rong.imlib.IRongCoreCallback.Callback
            public void onSuccess() {
                RongIMClient.OperationCallback operationCallback = callback;
                if (operationCallback != null) {
                    operationCallback.onSuccess();
                }
            }

            @Override // io.rong.imlib.IRongCoreCallback.Callback
            public void onError(IRongCoreEnum.CoreErrorCode coreErrorCode) {
                RongIMClient.OperationCallback operationCallback = callback;
                if (operationCallback != null) {
                    operationCallback.onError(RongIMClient.ErrorCode.valueOf(coreErrorCode.getValue()));
                }
            }
        });
    }

    @Override // io.rong.imlib.RongIMClient
    public void getPublicServiceProfile(final Conversation.PublicServiceType publicServiceType, final String publicServiceId, final RongIMClient.ResultCallback<PublicServiceProfile> callback) {
        RongPublicServiceClient.getInstance().getPublicServiceProfile(publicServiceType, publicServiceId, new IRongCoreCallback.ResultCallback<PublicServiceProfile>() { // from class: io.rong.imlib.RongIMClientImpl.116
            @Override // io.rong.imlib.IRongCoreCallback.ResultCallback
            public void onSuccess(PublicServiceProfile publicServiceProfile) {
                RongIMClient.ResultCallback resultCallback = callback;
                if (resultCallback != null) {
                    resultCallback.onSuccess(publicServiceProfile);
                }
            }

            @Override // io.rong.imlib.IRongCoreCallback.ResultCallback
            public void onError(IRongCoreEnum.CoreErrorCode e) {
                RongIMClient.ResultCallback resultCallback = callback;
                if (resultCallback != null) {
                    resultCallback.onError(RongIMClient.ErrorCode.valueOf(e.getValue()));
                }
            }
        });
    }

    @Override // io.rong.imlib.RongIMClient
    public void getPublicServiceList(final RongIMClient.ResultCallback<PublicServiceProfileList> callback) {
        RongPublicServiceClient.getInstance().getPublicServiceList(new IRongCoreCallback.ResultCallback<PublicServiceProfileList>() { // from class: io.rong.imlib.RongIMClientImpl.117
            @Override // io.rong.imlib.IRongCoreCallback.ResultCallback
            public void onSuccess(PublicServiceProfileList publicServiceProfileList) {
                RongIMClient.ResultCallback resultCallback = callback;
                if (resultCallback != null) {
                    resultCallback.onSuccess(publicServiceProfileList);
                }
            }

            @Override // io.rong.imlib.IRongCoreCallback.ResultCallback
            public void onError(IRongCoreEnum.CoreErrorCode e) {
                RongIMClient.ResultCallback resultCallback = callback;
                if (resultCallback != null) {
                    resultCallback.onError(RongIMClient.ErrorCode.valueOf(e.getValue()));
                }
            }
        });
    }

    @Override // io.rong.imlib.RongIMClient
    public void getDiscussion(final String discussionId, final RongIMClient.ResultCallback<Discussion> callback) {
        RongDiscussionClient.getInstance().getDiscussion(discussionId, new IRongCoreCallback.ResultCallback<Discussion>() { // from class: io.rong.imlib.RongIMClientImpl.118
            @Override // io.rong.imlib.IRongCoreCallback.ResultCallback
            public void onSuccess(Discussion discussion) {
                RongIMClient.ResultCallback resultCallback = callback;
                if (resultCallback != null) {
                    resultCallback.onSuccess(discussion);
                }
            }

            @Override // io.rong.imlib.IRongCoreCallback.ResultCallback
            public void onError(IRongCoreEnum.CoreErrorCode e) {
                RongIMClient.ResultCallback resultCallback = callback;
                if (resultCallback != null) {
                    resultCallback.onError(RongIMClient.ErrorCode.valueOf(e.getValue()));
                }
            }
        });
    }

    @Override // io.rong.imlib.RongIMClient
    public void setDiscussionName(final String discussionId, final String name, final RongIMClient.OperationCallback callback) {
        RongDiscussionClient.getInstance().setDiscussionName(discussionId, name, new IRongCoreCallback.OperationCallback() { // from class: io.rong.imlib.RongIMClientImpl.119
            @Override // io.rong.imlib.IRongCoreCallback.Callback
            public void onSuccess() {
                RongIMClient.OperationCallback operationCallback = callback;
                if (operationCallback != null) {
                    operationCallback.onSuccess();
                }
            }

            @Override // io.rong.imlib.IRongCoreCallback.Callback
            public void onError(IRongCoreEnum.CoreErrorCode coreErrorCode) {
                RongIMClient.OperationCallback operationCallback = callback;
                if (operationCallback != null) {
                    operationCallback.onError(RongIMClient.ErrorCode.valueOf(coreErrorCode.getValue()));
                }
            }
        });
    }

    @Override // io.rong.imlib.RongIMClient
    public void createDiscussion(final String name, final List<String> userIdList, final RongIMClient.CreateDiscussionCallback callback) {
        RongDiscussionClient.getInstance().createDiscussion(name, userIdList, new RongDiscussionClient.CreateDiscussionCallback() { // from class: io.rong.imlib.RongIMClientImpl.120
            @Override // io.rong.imlib.IRongCoreCallback.ResultCallback
            public void onSuccess(String s) {
                RongIMClient.CreateDiscussionCallback createDiscussionCallback = callback;
                if (createDiscussionCallback != null) {
                    createDiscussionCallback.onSuccess(s);
                }
            }

            @Override // io.rong.imlib.IRongCoreCallback.ResultCallback
            public void onError(IRongCoreEnum.CoreErrorCode e) {
                RongIMClient.CreateDiscussionCallback createDiscussionCallback = callback;
                if (createDiscussionCallback != null) {
                    createDiscussionCallback.onError(RongIMClient.ErrorCode.valueOf(e.getValue()));
                }
            }
        });
    }

    @Override // io.rong.imlib.RongIMClient
    public void addMemberToDiscussion(final String discussionId, final List<String> userIdList, final RongIMClient.OperationCallback callback) {
        RongDiscussionClient.getInstance().addMemberToDiscussion(discussionId, userIdList, new IRongCoreCallback.OperationCallback() { // from class: io.rong.imlib.RongIMClientImpl.121
            @Override // io.rong.imlib.IRongCoreCallback.Callback
            public void onSuccess() {
                RongIMClient.OperationCallback operationCallback = callback;
                if (operationCallback != null) {
                    operationCallback.onSuccess();
                }
            }

            @Override // io.rong.imlib.IRongCoreCallback.Callback
            public void onError(IRongCoreEnum.CoreErrorCode coreErrorCode) {
                RongIMClient.OperationCallback operationCallback = callback;
                if (operationCallback != null) {
                    operationCallback.onError(RongIMClient.ErrorCode.valueOf(coreErrorCode.getValue()));
                }
            }
        });
    }

    @Override // io.rong.imlib.RongIMClient
    public void removeMemberFromDiscussion(final String discussionId, final String userId, final RongIMClient.OperationCallback callback) {
        RongDiscussionClient.getInstance().removeMemberFromDiscussion(discussionId, userId, new IRongCoreCallback.OperationCallback() { // from class: io.rong.imlib.RongIMClientImpl.122
            @Override // io.rong.imlib.IRongCoreCallback.Callback
            public void onSuccess() {
                RongIMClient.OperationCallback operationCallback = callback;
                if (operationCallback != null) {
                    operationCallback.onSuccess();
                }
            }

            @Override // io.rong.imlib.IRongCoreCallback.Callback
            public void onError(IRongCoreEnum.CoreErrorCode coreErrorCode) {
                RongIMClient.OperationCallback operationCallback = callback;
                if (operationCallback != null) {
                    operationCallback.onError(RongIMClient.ErrorCode.valueOf(coreErrorCode.getValue()));
                }
            }
        });
    }

    @Override // io.rong.imlib.RongIMClient
    public void quitDiscussion(final String discussionId, final RongIMClient.OperationCallback callback) {
        RongDiscussionClient.getInstance().quitDiscussion(discussionId, new IRongCoreCallback.OperationCallback() { // from class: io.rong.imlib.RongIMClientImpl.123
            @Override // io.rong.imlib.IRongCoreCallback.Callback
            public void onSuccess() {
                RongIMClient.OperationCallback operationCallback = callback;
                if (operationCallback != null) {
                    operationCallback.onSuccess();
                }
            }

            @Override // io.rong.imlib.IRongCoreCallback.Callback
            public void onError(IRongCoreEnum.CoreErrorCode coreErrorCode) {
                RongIMClient.OperationCallback operationCallback = callback;
                if (operationCallback != null) {
                    operationCallback.onError(RongIMClient.ErrorCode.valueOf(coreErrorCode.getValue()));
                }
            }
        });
    }

    @Override // io.rong.imlib.RongIMClient
    public void setDiscussionInviteStatus(final String discussionId, final RongIMClient.DiscussionInviteStatus status, final RongIMClient.OperationCallback callback) {
        RongDiscussionClient.DiscussionInviteStatus discussionInviteStatus = RongDiscussionClient.DiscussionInviteStatus.OPENED;
        if (status == RongIMClient.DiscussionInviteStatus.CLOSED) {
            discussionInviteStatus = RongDiscussionClient.DiscussionInviteStatus.CLOSED;
        }
        RongDiscussionClient.getInstance().setDiscussionInviteStatus(discussionId, discussionInviteStatus, new IRongCoreCallback.OperationCallback() { // from class: io.rong.imlib.RongIMClientImpl.124
            @Override // io.rong.imlib.IRongCoreCallback.Callback
            public void onSuccess() {
                RongIMClient.OperationCallback operationCallback = callback;
                if (operationCallback != null) {
                    operationCallback.onSuccess();
                }
            }

            @Override // io.rong.imlib.IRongCoreCallback.Callback
            public void onError(IRongCoreEnum.CoreErrorCode coreErrorCode) {
                RongIMClient.OperationCallback operationCallback = callback;
                if (operationCallback != null) {
                    operationCallback.onError(RongIMClient.ErrorCode.valueOf(coreErrorCode.getValue()));
                }
            }
        });
    }

    @Override // io.rong.imlib.RongIMClient
    public RealTimeLocationConstant.RealTimeLocationErrorCode getRealTimeLocation(Conversation.ConversationType conversationType, String targetId) {
        return RongLocationClient.getInstance().getRealTimeLocation(conversationType, targetId);
    }

    @Override // io.rong.imlib.RongIMClient
    public RealTimeLocationConstant.RealTimeLocationErrorCode startRealTimeLocation(final Conversation.ConversationType conversationType, final String targetId) {
        return RongLocationClient.getInstance().startRealTimeLocation(conversationType, targetId);
    }

    @Override // io.rong.imlib.RongIMClient
    public RealTimeLocationConstant.RealTimeLocationErrorCode joinRealTimeLocation(final Conversation.ConversationType conversationType, final String targetId) {
        return RongLocationClient.getInstance().joinRealTimeLocation(conversationType, targetId);
    }

    @Override // io.rong.imlib.RongIMClient
    public void quitRealTimeLocation(final Conversation.ConversationType conversationType, final String targetId) {
        RongLocationClient.getInstance().quitRealTimeLocation(conversationType, targetId);
    }

    @Override // io.rong.imlib.RongIMClient
    public List<String> getRealTimeLocationParticipants(Conversation.ConversationType conversationType, String targetId) {
        return RongLocationClient.getInstance().getRealTimeLocationParticipants(conversationType, targetId);
    }

    @Override // io.rong.imlib.RongIMClient
    public RealTimeLocationConstant.RealTimeLocationStatus getRealTimeLocationCurrentState(Conversation.ConversationType conversationType, String targetId) {
        return RongLocationClient.getInstance().getRealTimeLocationCurrentState(conversationType, targetId);
    }

    @Override // io.rong.imlib.RongIMClient
    public void addRealTimeLocationListener(final Conversation.ConversationType conversationType, final String targetId, final RongIMClient.RealTimeLocationListener listener) {
        RongLocationClient.getInstance().addRealTimeLocationListener(conversationType, targetId, new RongLocationClient.RealTimeLocationListener() { // from class: io.rong.imlib.RongIMClientImpl.125
            @Override // io.rong.imlib.location.base.RongLocationClient.RealTimeLocationListener
            public void onStatusChange(RealTimeLocationConstant.RealTimeLocationStatus status) {
                RongIMClient.RealTimeLocationListener realTimeLocationListener = listener;
                if (realTimeLocationListener != null) {
                    realTimeLocationListener.onStatusChange(status);
                }
            }

            @Override // io.rong.imlib.location.base.RongLocationClient.RealTimeLocationListener
            public void onReceiveLocation(double latitude, double longitude, String userId) {
                RongIMClient.RealTimeLocationListener realTimeLocationListener = listener;
                if (realTimeLocationListener != null) {
                    realTimeLocationListener.onReceiveLocation(latitude, longitude, userId);
                }
            }

            @Override // io.rong.imlib.location.base.RongLocationClient.RealTimeLocationListener
            public void onReceiveLocationWithType(double latitude, double longitude, RealTimeLocationType type, String userId) {
                RongIMClient.RealTimeLocationListener realTimeLocationListener = listener;
                if (realTimeLocationListener != null) {
                    realTimeLocationListener.onReceiveLocationWithType(latitude, longitude, type, userId);
                }
            }

            @Override // io.rong.imlib.location.base.RongLocationClient.RealTimeLocationListener
            public void onParticipantsJoin(String userId) {
                RongIMClient.RealTimeLocationListener realTimeLocationListener = listener;
                if (realTimeLocationListener != null) {
                    realTimeLocationListener.onParticipantsJoin(userId);
                }
            }

            @Override // io.rong.imlib.location.base.RongLocationClient.RealTimeLocationListener
            public void onParticipantsQuit(String userId) {
                RongIMClient.RealTimeLocationListener realTimeLocationListener = listener;
                if (realTimeLocationListener != null) {
                    realTimeLocationListener.onParticipantsQuit(userId);
                }
            }

            @Override // io.rong.imlib.location.base.RongLocationClient.RealTimeLocationListener
            public void onError(RealTimeLocationConstant.RealTimeLocationErrorCode errorCode) {
                RongIMClient.RealTimeLocationListener realTimeLocationListener = listener;
                if (realTimeLocationListener != null) {
                    realTimeLocationListener.onError(errorCode);
                }
            }
        });
    }

    @Override // io.rong.imlib.RongIMClient
    public void removeRealTimeLocationObserver(final Conversation.ConversationType conversationType, final String targetId) {
        RongLocationClient.getInstance().removeRealTimeLocationObserver(conversationType, targetId);
    }

    @Override // io.rong.imlib.RongIMClient
    public void updateRealTimeLocationStatus(Conversation.ConversationType conversationType, String targetId, double latitude, double longitude, RealTimeLocationType realTimeLocationType) {
        RongLocationClient.getInstance().updateRealTimeLocationStatus(conversationType, targetId, latitude, longitude, realTimeLocationType);
    }

    @Override // io.rong.imlib.RongIMClient
    public void startCustomService(String kefuId, ICustomServiceListener listener, CSCustomServiceInfo customServiceInfo) {
        RongCustomServiceClient.getInstance().startCustomService(kefuId, listener, customServiceInfo);
    }

    @Override // io.rong.imlib.RongIMClient
    public void selectCustomServiceGroup(String kefuId, String groupId) {
        RongCustomServiceClient.getInstance().selectCustomServiceGroup(kefuId, groupId);
    }

    @Override // io.rong.imlib.RongIMClient
    public void switchToHumanMode(String kefuId) {
        RongCustomServiceClient.getInstance().switchToHumanMode(kefuId);
    }

    @Override // io.rong.imlib.RongIMClient
    public void evaluateCustomService(String kefuId, boolean isRobotResolved, String knowledgeId) {
        RongCustomServiceClient.getInstance().evaluateCustomService(kefuId, isRobotResolved, knowledgeId);
    }

    @Override // io.rong.imlib.RongIMClient
    public void evaluateCustomService(String kefuId, int source, String suggest, String dialogId) {
        RongCustomServiceClient.getInstance().evaluateCustomService(kefuId, source, suggest, dialogId);
    }

    @Override // io.rong.imlib.RongIMClient
    public void evaluateCustomService(String kefuId, int source, CustomServiceConfig.CSEvaSolveStatus resolvestatus, String tagText, String suggest, String dialogId, String extra) {
        RongCustomServiceClient.getInstance().evaluateCustomService(kefuId, source, resolvestatus, tagText, suggest, dialogId, extra);
    }

    @Override // io.rong.imlib.RongIMClient
    public void evaluateCustomService(String kefuId, int source, CustomServiceConfig.CSEvaSolveStatus solveStatus, String suggest, String dialogId) {
        RongCustomServiceClient.getInstance().evaluateCustomService(kefuId, source, solveStatus, suggest, dialogId);
    }

    @Override // io.rong.imlib.RongIMClient
    public void leaveMessageCustomService(String kefuId, Map<String, String> contentMap, final RongIMClient.OperationCallback operationCallback) {
        RongCustomServiceClient.getInstance().leaveMessageCustomService(kefuId, contentMap, new IRongCoreCallback.OperationCallback() { // from class: io.rong.imlib.RongIMClientImpl.126
            @Override // io.rong.imlib.IRongCoreCallback.Callback
            public void onSuccess() {
                RongIMClient.OperationCallback operationCallback2 = operationCallback;
                if (operationCallback2 != null) {
                    operationCallback2.onSuccess();
                }
            }

            @Override // io.rong.imlib.IRongCoreCallback.Callback
            public void onError(IRongCoreEnum.CoreErrorCode coreErrorCode) {
                RongIMClient.OperationCallback operationCallback2 = operationCallback;
                if (operationCallback2 != null) {
                    operationCallback2.onError(RongIMClient.ErrorCode.valueOf(coreErrorCode.getValue()));
                }
            }
        });
    }

    @Override // io.rong.imlib.RongIMClient
    public void stopCustomService(String kefuId) {
        RongCustomServiceClient.getInstance().stopCustomService(kefuId);
    }

    @Override // io.rong.imlib.RongIMClient
    public void setCustomServiceHumanEvaluateListener(CustomServiceManager.OnHumanEvaluateListener listener) {
        RongCustomServiceClient.getInstance().setCustomServiceHumanEvaluateListener(listener);
    }

    @Override // io.rong.imlib.RongIMClient
    public void batchInsertMessage(final List<Message> messages, final RongIMClient.ResultCallback<Boolean> callback) {
        RongCoreClient.getInstance().batchInsertMessage(messages, new IRongCoreCallback.ResultCallback<Boolean>() { // from class: io.rong.imlib.RongIMClientImpl.127
            @Override // io.rong.imlib.IRongCoreCallback.ResultCallback
            public void onSuccess(Boolean aBoolean) {
                RongIMClient.ResultCallback resultCallback = callback;
                if (resultCallback != null) {
                    resultCallback.onSuccess(aBoolean);
                }
            }

            @Override // io.rong.imlib.IRongCoreCallback.ResultCallback
            public void onError(IRongCoreEnum.CoreErrorCode e) {
                RongIMClient.ResultCallback resultCallback = callback;
                if (resultCallback != null) {
                    resultCallback.onError(RongIMClient.ErrorCode.valueOf(e.getValue()));
                }
            }
        });
    }

    @Override // io.rong.imlib.RongIMClient
    public void getDownloadInfo(String tag, final RongIMClient.ResultCallback<DownloadInfo> callback) {
        RongCoreClient.getInstance().getDownloadInfo(tag, new IRongCoreCallback.ResultCallback<DownloadInfo>() { // from class: io.rong.imlib.RongIMClientImpl.128
            @Override // io.rong.imlib.IRongCoreCallback.ResultCallback
            public void onSuccess(DownloadInfo downloadInfo) {
                callback.onSuccess(downloadInfo);
            }

            @Override // io.rong.imlib.IRongCoreCallback.ResultCallback
            public void onError(IRongCoreEnum.CoreErrorCode e) {
                callback.onError(RongIMClient.ErrorCode.valueOf(e.getValue()));
            }
        });
    }

    @Override // io.rong.imlib.RongIMClient
    public void setMessageBlockListener(IRongCoreListener.MessageBlockListener listener) {
        RongCoreClient.getInstance().setMessageBlockListener(listener);
    }

    @Override // io.rong.imlib.RongIMClient
    public boolean setProxy(RCIMProxy proxy) {
        return RongCoreClient.getInstance().setProxy(proxy);
    }

    @Override // io.rong.imlib.RongIMClient
    public RCIMProxy getCurrentProxy() {
        return RongCoreClient.getInstance().getCurrentProxy();
    }

    @Override // io.rong.imlib.RongIMClient
    public void testProxy(final RCIMProxy proxy, final String testHost, final RongIMClient.Callback callback) {
        String tag = FwLog.LogTag.A_TEST_PROXY_T.getTag();
        Object[] objArr = new Object[6];
        objArr[0] = 0;
        objArr[1] = proxy == null ? null : proxy.getHost();
        objArr[2] = Integer.valueOf(proxy == null ? -1 : proxy.getPort());
        objArr[3] = proxy == null ? null : proxy.getUserName();
        objArr[4] = proxy != null ? proxy.getPassword() : null;
        objArr[5] = testHost;
        FwLog.write(4, 0, tag, "proxy|host|port|userName|password|testHost", objArr);
        IMProxyManager.getInstance().testProxy(proxy, testHost, new IRongCoreCallback.Callback() { // from class: io.rong.imlib.RongIMClientImpl.129
            @Override // io.rong.imlib.IRongCoreCallback.Callback
            public void onSuccess() {
                String tag2 = FwLog.LogTag.A_TEST_PROXY_R.getTag();
                Object[] objArr2 = new Object[7];
                objArr2[0] = 0;
                RCIMProxy rCIMProxy = proxy;
                objArr2[1] = rCIMProxy == null ? null : rCIMProxy.getHost();
                RCIMProxy rCIMProxy2 = proxy;
                objArr2[2] = Integer.valueOf(rCIMProxy2 == null ? -1 : rCIMProxy2.getPort());
                RCIMProxy rCIMProxy3 = proxy;
                objArr2[3] = rCIMProxy3 == null ? null : rCIMProxy3.getUserName();
                RCIMProxy rCIMProxy4 = proxy;
                objArr2[4] = rCIMProxy4 != null ? rCIMProxy4.getPassword() : null;
                objArr2[5] = testHost;
                objArr2[6] = 0;
                FwLog.write(4, 0, tag2, "proxy|host|port|userName|password|testHost|code", objArr2);
                RongIMClient.Callback callback2 = callback;
                if (callback2 != null) {
                    callback2.onSuccess();
                }
            }

            @Override // io.rong.imlib.IRongCoreCallback.Callback
            public void onError(IRongCoreEnum.CoreErrorCode coreErrorCode) {
                String tag2 = FwLog.LogTag.A_TEST_PROXY_R.getTag();
                Object[] objArr2 = new Object[7];
                objArr2[0] = 0;
                RCIMProxy rCIMProxy = proxy;
                objArr2[1] = rCIMProxy == null ? null : rCIMProxy.getHost();
                RCIMProxy rCIMProxy2 = proxy;
                objArr2[2] = Integer.valueOf(rCIMProxy2 == null ? -1 : rCIMProxy2.getPort());
                RCIMProxy rCIMProxy3 = proxy;
                objArr2[3] = rCIMProxy3 == null ? null : rCIMProxy3.getUserName();
                RCIMProxy rCIMProxy4 = proxy;
                objArr2[4] = rCIMProxy4 != null ? rCIMProxy4.getPassword() : null;
                objArr2[5] = testHost;
                objArr2[6] = Integer.valueOf(coreErrorCode.code);
                FwLog.write(3, 0, tag2, "proxy|host|port|userName|password|testHost|code", objArr2);
                RongIMClient.Callback callback2 = callback;
                if (callback2 != null) {
                    callback2.onError(RongIMClient.ErrorCode.valueOf(coreErrorCode.getValue()));
                }
            }
        });
    }

    private static class SingletonHolder {
        static RongIMClientImpl sInstance = new RongIMClientImpl();

        private SingletonHolder() {
        }
    }
}
