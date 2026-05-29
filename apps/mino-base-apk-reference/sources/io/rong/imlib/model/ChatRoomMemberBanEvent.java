package io.rong.imlib.model;

import java.util.List;

/* loaded from: classes3.dex */
public class ChatRoomMemberBanEvent {
    private ChatRoomMemberBanType banType;
    private String chatroomId;
    private long durationTime;
    private String extra;
    private long operateTime;
    private List<String> userIdList;

    public String getChatroomId() {
        return this.chatroomId;
    }

    public void setChatroomId(String chatroomId) {
        this.chatroomId = chatroomId;
    }

    public ChatRoomMemberBanType getBanType() {
        return this.banType;
    }

    public void setBanType(ChatRoomMemberBanType banType) {
        this.banType = banType;
    }

    public long getDurationTime() {
        return this.durationTime;
    }

    public void setDurationTime(long durationTime) {
        this.durationTime = durationTime;
    }

    public long getOperateTime() {
        return this.operateTime;
    }

    public void setOperateTime(long operateTime) {
        this.operateTime = operateTime;
    }

    public List<String> getUserIdList() {
        return this.userIdList;
    }

    public void setUserIdList(List<String> userIdList) {
        this.userIdList = userIdList;
    }

    public String getExtra() {
        return this.extra;
    }

    public void setExtra(String extra) {
        this.extra = extra;
    }

    public enum ChatRoomMemberBanType {
        UnmuteUsers(0),
        MuteUsers(1),
        UnmuteAll(2),
        MuteAll(3),
        RemoveWhitelist(4),
        AddWhitelist(5),
        UnmuteGlobal(6),
        MuteGlobal(7);

        private int value;

        ChatRoomMemberBanType(int value) {
            this.value = value;
        }

        public int getValue() {
            return this.value;
        }

        public static ChatRoomMemberBanType valueOf(int code) {
            for (ChatRoomMemberBanType chatRoomMemberBanType : values()) {
                if (code == chatRoomMemberBanType.getValue()) {
                    return chatRoomMemberBanType;
                }
            }
            return UnmuteUsers;
        }
    }
}
