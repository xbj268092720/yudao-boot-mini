package io.rong.imlib.typingmessage;

import android.content.Context;
import android.os.SystemClock;
import android.text.TextUtils;
import io.rong.common.rlog.RLog;
import io.rong.imlib.ChannelClient;
import io.rong.imlib.IConversationChannelListener;
import io.rong.imlib.IRongCoreCallback;
import io.rong.imlib.IRongCoreEnum;
import io.rong.imlib.IRongCoreListener;
import io.rong.imlib.RCConfiguration;
import io.rong.imlib.RongCoreClient;
import io.rong.imlib.common.ExecutorFactory;
import io.rong.imlib.model.Conversation;
import io.rong.imlib.model.Message;
import java.util.ArrayList;
import java.util.Arrays;
import java.util.Collection;
import java.util.Collections;
import java.util.HashMap;
import java.util.LinkedHashMap;
import java.util.List;
import java.util.Map;
import java.util.concurrent.ConcurrentHashMap;

/* loaded from: classes3.dex */
public class TypingMessageManager {
    private static final int DISAPPEAR_INTERVAL = 6000;
    private static final String SEPARATOR = ";;;";
    private static final String TAG = "TypingMessageManager";
    private static final List<Conversation.ConversationType> sTypingSupportTypes;
    private int disappearInterval;
    private IConversationChannelListener.ConversationChannelTypingStatusListener mConversationChannelTypingStatusListener;
    private Map<String, Long> mSendingConversation;
    private HashMap<String, LinkedHashMap<String, TypingStatus>> mTypingMap;
    private IRongCoreListener.TypingStatusListener sTypingStatusListener;

    static {
        ArrayList arrayList = new ArrayList();
        sTypingSupportTypes = arrayList;
        arrayList.add(Conversation.ConversationType.PRIVATE);
    }

    private TypingMessageManager() {
        this.disappearInterval = 6000;
        this.mTypingMap = new HashMap<>();
        this.mSendingConversation = new ConcurrentHashMap();
    }

    private static class SingletonHolder {
        static TypingMessageManager sInstance = new TypingMessageManager();

        private SingletonHolder() {
        }
    }

    public static TypingMessageManager getInstance() {
        return SingletonHolder.sInstance;
    }

    public void init(Context context) {
        this.disappearInterval = RCConfiguration.getInstance().getDisappearInterval();
    }

    public boolean isShowMessageTyping() {
        return RCConfiguration.getInstance().isTypingStatus();
    }

    public synchronized Collection<TypingStatus> getTypingUserListFromConversation(Conversation.ConversationType conversationType, String targetId, String channelId) {
        List arrayList;
        if (conversationType == null) {
            RLog.e(TAG, "'conversationType' in getTypingUserListFromConversation() should not be null!");
            return Collections.emptyList();
        }
        LinkedHashMap<String, TypingStatus> linkedHashMap = this.mTypingMap.get(conversationType.getName() + SEPARATOR + targetId + SEPARATOR + channelId);
        if (linkedHashMap == null) {
            arrayList = Collections.emptyList();
        } else {
            arrayList = new ArrayList(linkedHashMap.values());
        }
        return arrayList;
    }

    public void sendTypingMessage(Conversation.ConversationType conversationType, String targetId, String channelId, String typingContentType) {
        if (!isShowMessageTyping()) {
            RLog.e(TAG, "sendTypingMessage isShowMessageTyping is false!");
            return;
        }
        if (conversationType == null) {
            RLog.e(TAG, "sendTypingMessage conversationType should not be null!");
            return;
        }
        final String str = conversationType.getName() + SEPARATOR + targetId + SEPARATOR + channelId;
        if (isTypingConversationType(conversationType)) {
            if (!this.mSendingConversation.containsKey(str)) {
                TypingStatusMessage typingStatusMessage = new TypingStatusMessage(typingContentType, null);
                this.mSendingConversation.put(str, 0L);
                ChannelClient.getInstance().sendMessage(conversationType, targetId, channelId, typingStatusMessage, null, null, new IRongCoreCallback.ISendMessageCallback() { // from class: io.rong.imlib.typingmessage.TypingMessageManager.1
                    @Override // io.rong.imlib.IRongCoreCallback.ISendMessageCallback
                    public void onAttached(Message message) {
                    }

                    @Override // io.rong.imlib.IRongCoreCallback.ISendMessageCallback
                    public void onError(Message message, IRongCoreEnum.CoreErrorCode coreErrorCode) {
                    }

                    @Override // io.rong.imlib.IRongCoreCallback.ISendMessageCallback
                    public void onSuccess(Message message) {
                        ExecutorFactory.getInstance().getMainHandler().postDelayed(new Runnable() { // from class: io.rong.imlib.typingmessage.TypingMessageManager.1.1
                            @Override // java.lang.Runnable
                            public void run() {
                                TypingMessageManager.this.mSendingConversation.remove(str);
                            }
                        }, TypingMessageManager.this.disappearInterval);
                    }
                });
                return;
            }
            RLog.d(TAG, "sendTypingStatus typing message in this conversation is sending");
        }
    }

    public void setTypingEnd(Conversation.ConversationType conversationType, String targetId, String channelId) {
        String str = conversationType.getName() + SEPARATOR + targetId + SEPARATOR + channelId;
        if (isTypingConversationType(conversationType)) {
            this.mSendingConversation.remove(str);
        }
    }

    public void setTypingMessageStatusListener(final IRongCoreListener.TypingStatusListener listener) {
        this.sTypingStatusListener = listener;
    }

    public void setConversationChannelTypingStatusListener(final IConversationChannelListener.ConversationChannelTypingStatusListener listener) {
        this.mConversationChannelTypingStatusListener = listener;
    }

    public boolean onReceiveMessage(Message message, boolean isPersisted) {
        if ((message.getContent() instanceof TypingStatusMessage) && isShowMessageTyping()) {
            getInstance().onReceiveTypingMessage(message);
            return true;
        }
        getInstance().onReceiveOtherMessage(message, isPersisted);
        return false;
    }

    private void onReceiveTypingMessage(final Message message) {
        ExecutorFactory.getInstance().getWorkHandler().post(new Runnable() { // from class: io.rong.imlib.typingmessage.TypingMessageManager.2
            @Override // java.lang.Runnable
            public void run() {
                synchronized (TypingMessageManager.this) {
                    if (message.getSenderUserId().equals(RongCoreClient.getInstance().getCurrentUserId())) {
                        return;
                    }
                    Conversation.ConversationType conversationType = message.getConversationType();
                    String targetId = message.getTargetId();
                    String channelId = message.getChannelId();
                    String typingContentType = ((TypingStatusMessage) message.getContent()).getTypingContentType();
                    if (typingContentType == null) {
                        return;
                    }
                    String senderUserId = message.getSenderUserId();
                    String strIntern = (conversationType.getName() + TypingMessageManager.SEPARATOR + targetId + TypingMessageManager.SEPARATOR + channelId).intern();
                    if (TypingMessageManager.this.mTypingMap.containsKey(strIntern)) {
                        LinkedHashMap linkedHashMap = (LinkedHashMap) TypingMessageManager.this.mTypingMap.get(strIntern);
                        if (linkedHashMap != null && linkedHashMap.get(senderUserId) == null) {
                            linkedHashMap.put(senderUserId, new TypingStatus(senderUserId, typingContentType, message.getSentTime()));
                            TypingMessageManager.this.notifyUserTypingChange(linkedHashMap.values(), channelId, conversationType, targetId);
                        }
                    } else {
                        LinkedHashMap linkedHashMap2 = new LinkedHashMap();
                        linkedHashMap2.put(senderUserId, new TypingStatus(senderUserId, typingContentType, message.getSentTime()));
                        TypingMessageManager.this.notifyUserTypingChange(linkedHashMap2.values(), channelId, conversationType, targetId);
                        TypingMessageManager.this.mTypingMap.put(strIntern, linkedHashMap2);
                    }
                    String strIntern2 = (strIntern + senderUserId).intern();
                    ExecutorFactory.getInstance().getWorkHandler().removeCallbacksAndMessages(strIntern2);
                    ExecutorFactory.getInstance().getWorkHandler().postAtTime(TypingMessageManager.this.createRemoveStatusRunnable(strIntern, senderUserId, channelId, conversationType, targetId), strIntern2, SystemClock.uptimeMillis() + TypingMessageManager.this.disappearInterval);
                }
            }
        });
    }

    /* JADX INFO: Access modifiers changed from: private */
    public Runnable createRemoveStatusRunnable(final String key, final String userId, final String channelId, final Conversation.ConversationType conversationType, final String targetId) {
        return new Runnable() { // from class: io.rong.imlib.typingmessage.TypingMessageManager$$ExternalSyntheticLambda0
            @Override // java.lang.Runnable
            public final void run() {
                this.f$0.m427x3edad402(key, userId, channelId, conversationType, targetId);
            }
        };
    }

    /* renamed from: lambda$createRemoveStatusRunnable$0$io-rong-imlib-typingmessage-TypingMessageManager, reason: not valid java name */
    /* synthetic */ void m427x3edad402(String str, String str2, String str3, Conversation.ConversationType conversationType, String str4) {
        LinkedHashMap<String, TypingStatus> linkedHashMap;
        synchronized (this) {
            if (this.mTypingMap.containsKey(str) && (linkedHashMap = this.mTypingMap.get(str)) != null && linkedHashMap.get(str2) != null) {
                linkedHashMap.remove(str2);
                notifyUserTypingChange(linkedHashMap.values(), str3, conversationType, str4);
                if (linkedHashMap.isEmpty()) {
                    this.mTypingMap.remove(str);
                }
            }
        }
    }

    /* JADX INFO: Access modifiers changed from: private */
    public void notifyUserTypingChange(Collection<TypingStatus> typingStatuses, final String channelId, final Conversation.ConversationType conversationType, final String targetId) {
        final ArrayList arrayList = new ArrayList(typingStatuses);
        ExecutorFactory.getInstance().getMainHandler().post(new Runnable() { // from class: io.rong.imlib.typingmessage.TypingMessageManager.3
            @Override // java.lang.Runnable
            public void run() {
                IRongCoreListener.TypingStatusListener typingStatusListener = TypingMessageManager.this.sTypingStatusListener;
                if (typingStatusListener != null && TextUtils.isEmpty(channelId)) {
                    typingStatusListener.onTypingStatusChanged(conversationType, targetId, arrayList);
                }
                IConversationChannelListener.ConversationChannelTypingStatusListener conversationChannelTypingStatusListener = TypingMessageManager.this.mConversationChannelTypingStatusListener;
                if (conversationChannelTypingStatusListener == null || TextUtils.isEmpty(channelId)) {
                    return;
                }
                conversationChannelTypingStatusListener.onTypingStatusChanged(conversationType, targetId, channelId, arrayList);
            }
        });
    }

    private void onReceiveOtherMessage(final Message message, final boolean isPersisted) {
        ExecutorFactory.getInstance().getWorkHandler().post(new Runnable() { // from class: io.rong.imlib.typingmessage.TypingMessageManager.4
            @Override // java.lang.Runnable
            public void run() {
                LinkedHashMap linkedHashMap;
                synchronized (TypingMessageManager.this) {
                    if (isPersisted) {
                        Conversation.ConversationType conversationType = message.getConversationType();
                        String targetId = message.getTargetId();
                        String channelId = message.getChannelId();
                        String senderUserId = message.getSenderUserId();
                        String str = conversationType.getName() + TypingMessageManager.SEPARATOR + targetId + TypingMessageManager.SEPARATOR + channelId;
                        if (TypingMessageManager.this.mTypingMap.containsKey(str) && (linkedHashMap = (LinkedHashMap) TypingMessageManager.this.mTypingMap.get(str)) != null && linkedHashMap.get(senderUserId) != null) {
                            linkedHashMap.remove(senderUserId);
                            TypingMessageManager.this.notifyUserTypingChange(linkedHashMap.values(), channelId, conversationType, targetId);
                            if (linkedHashMap.isEmpty()) {
                                TypingMessageManager.this.mTypingMap.remove(str);
                            }
                        }
                    }
                }
            }
        });
    }

    private static void enableTyping(Conversation.ConversationType... supportedTypes) {
        if (supportedTypes != null) {
            List<Conversation.ConversationType> list = sTypingSupportTypes;
            list.clear();
            list.addAll(Arrays.asList(supportedTypes));
        }
    }

    private boolean isTypingConversationType(Conversation.ConversationType type) {
        List<Conversation.ConversationType> list = sTypingSupportTypes;
        if (list != null) {
            return list.contains(type);
        }
        return false;
    }
}
