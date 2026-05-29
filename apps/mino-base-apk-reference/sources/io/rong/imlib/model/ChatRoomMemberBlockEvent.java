package io.rong.imlib.model;

import java.util.List;

/* loaded from: classes3.dex */
public class ChatRoomMemberBlockEvent {
    private String chatroomId;
    private long durationTime;
    private String extra;
    private long operateTime;
    private ChatRoomOperateType operateType;
    private List<String> userIdList;

    public String getChatroomId() {
        return this.chatroomId;
    }

    public void setChatroomId(String chatroomId) {
        this.chatroomId = chatroomId;
    }

    public ChatRoomOperateType getOperateType() {
        return this.operateType;
    }

    public void setOperateType(ChatRoomOperateType operateType) {
        this.operateType = operateType;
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

    public enum ChatRoomOperateType {
        Deblock(0),
        Blocked(1);

        private int value;

        ChatRoomOperateType(int value) {
            this.value = value;
        }

        public int getValue() {
            return this.value;
        }

        public static ChatRoomOperateType valueOf(int value) {
            if (1 == value) {
                return Blocked;
            }
            return Deblock;
        }
    }
}
