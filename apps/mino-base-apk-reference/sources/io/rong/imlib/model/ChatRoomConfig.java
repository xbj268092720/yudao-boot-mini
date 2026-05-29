package io.rong.imlib.model;

/* loaded from: classes3.dex */
public class ChatRoomConfig {
    private boolean clearMessagesAndKVWhenJoin = true;

    public void clearMessagesAndKVWhenJoinChatRoom(boolean clear) {
        this.clearMessagesAndKVWhenJoin = clear;
    }

    public boolean shouldClearMessagesAndKVWhenJoin() {
        return this.clearMessagesAndKVWhenJoin;
    }
}
