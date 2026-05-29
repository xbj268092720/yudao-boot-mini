package io.rong.imlib.model;

/* loaded from: classes3.dex */
public class ChatRoomSyncEvent {
    private String chatroomId;
    private String extra;
    private ChatRoomSyncStatusReason reason;
    private ChatRoomSyncStatus status;
    private long time;

    public String getChatroomId() {
        return this.chatroomId;
    }

    public void setChatroomId(String chatroomId) {
        this.chatroomId = chatroomId;
    }

    public ChatRoomSyncStatus getStatus() {
        return this.status;
    }

    public void setStatus(ChatRoomSyncStatus status) {
        this.status = status;
    }

    public ChatRoomSyncStatusReason getReason() {
        return this.reason;
    }

    public void setReason(ChatRoomSyncStatusReason reason) {
        this.reason = reason;
    }

    public long getTime() {
        return this.time;
    }

    public void setTime(long time) {
        this.time = time;
    }

    public String getExtra() {
        return this.extra;
    }

    public void setExtra(String extra) {
        this.extra = extra;
    }

    public enum ChatRoomSyncStatus {
        Quit(0),
        Join(1);

        private int value;

        ChatRoomSyncStatus(int value) {
            this.value = value;
        }

        public int getValue() {
            return this.value;
        }

        public static ChatRoomSyncStatus valueOf(int value) {
            if (1 == value) {
                return Join;
            }
            return Quit;
        }
    }

    public enum ChatRoomSyncStatusReason {
        LeaveOnMyOwn(1),
        OtherDeviceLogin(2);

        private int value;

        ChatRoomSyncStatusReason(int value) {
            this.value = value;
        }

        public int getValue() {
            return this.value;
        }

        public static ChatRoomSyncStatusReason valueOf(int value) {
            if (1 == value) {
                return LeaveOnMyOwn;
            }
            if (2 == value) {
                return OtherDeviceLogin;
            }
            return LeaveOnMyOwn;
        }
    }
}
