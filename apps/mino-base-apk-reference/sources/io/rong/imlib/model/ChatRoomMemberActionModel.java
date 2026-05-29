package io.rong.imlib.model;

import java.util.List;

/* loaded from: classes3.dex */
public class ChatRoomMemberActionModel {
    private List<ChatRoomMemberAction> chatRoomMemberActions;
    private int memberCount;
    private String roomId;

    public ChatRoomMemberActionModel(String roomId, List<ChatRoomMemberAction> chatRoomMemberActions, int memberCount) {
        this.roomId = roomId;
        this.chatRoomMemberActions = chatRoomMemberActions;
        this.memberCount = memberCount;
    }

    public String getRoomId() {
        return this.roomId;
    }

    public void setRoomId(String roomId) {
        this.roomId = roomId;
    }

    public List<ChatRoomMemberAction> getChatRoomMemberActions() {
        return this.chatRoomMemberActions;
    }

    public void setChatRoomMemberActions(List<ChatRoomMemberAction> chatRoomMemberActions) {
        this.chatRoomMemberActions = chatRoomMemberActions;
    }

    public int getMemberCount() {
        return this.memberCount;
    }

    public void setMemberCount(int memberCount) {
        this.memberCount = memberCount;
    }
}
