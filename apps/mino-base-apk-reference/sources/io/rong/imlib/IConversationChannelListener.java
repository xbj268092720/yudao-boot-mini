package io.rong.imlib;

import io.rong.imlib.model.Conversation;
import io.rong.imlib.model.Message;
import io.rong.imlib.typingmessage.TypingStatus;
import java.util.Collection;

/* loaded from: classes2.dex */
public class IConversationChannelListener {

    public interface ConversationChannelSyncConversationReadStatusListener {
        void onSyncConversationReadStatus(final Message message, final boolean isOffline);

        default void onSyncConversationReadTime(Conversation.ConversationType conversationType, String targetId, String channelId, long readTime) {
        }
    }

    public interface ConversationChannelTypingStatusListener {
        void onTypingStatusChanged(Conversation.ConversationType type, String targetId, String channelId, Collection<TypingStatus> typingStatusSet);
    }
}
