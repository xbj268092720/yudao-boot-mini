package io.rong.imlib.model;

import android.os.Parcel;
import android.os.Parcelable;
import io.rong.common.ParcelUtils;
import io.rong.common.rlog.RLog;

/* loaded from: classes3.dex */
public class ChatRoomMemberAction implements Parcelable {
    public static final Parcelable.Creator<ChatRoomMemberAction> CREATOR = new Parcelable.Creator<ChatRoomMemberAction>() { // from class: io.rong.imlib.model.ChatRoomMemberAction.1
        /* JADX WARN: Can't rename method to resolve collision */
        @Override // android.os.Parcelable.Creator
        public ChatRoomMemberAction createFromParcel(Parcel in) {
            return new ChatRoomMemberAction(in);
        }

        /* JADX WARN: Can't rename method to resolve collision */
        @Override // android.os.Parcelable.Creator
        public ChatRoomMemberAction[] newArray(int size) {
            return new ChatRoomMemberAction[size];
        }
    };
    private static final String TAG = "io.rong.imlib.model.ChatRoomMemberAction";
    private ChatRoomMemberActionType chatRoomMemberActionType;
    private String extra;
    private String userId;

    @Override // android.os.Parcelable
    public int describeContents() {
        return 0;
    }

    public ChatRoomMemberAction(Parcel in) {
        this.userId = ParcelUtils.readFromParcel(in);
        this.chatRoomMemberActionType = ChatRoomMemberActionType.valueOf(ParcelUtils.readIntFromParcel(in).intValue());
        this.extra = ParcelUtils.readFromParcel(in);
    }

    public ChatRoomMemberAction(String userId, ChatRoomMemberActionType chatRoomMemberActionType, String extra) {
        this.userId = userId;
        this.chatRoomMemberActionType = chatRoomMemberActionType;
        this.extra = extra;
    }

    @Override // android.os.Parcelable
    public void writeToParcel(Parcel dest, int flags) {
        int i;
        ParcelUtils.writeToParcel(dest, getUserId());
        ChatRoomMemberActionType chatRoomMemberActionType = this.chatRoomMemberActionType;
        if (chatRoomMemberActionType == null) {
            i = ChatRoomMemberActionType.UNKNOWN.value;
        } else {
            i = chatRoomMemberActionType.value;
        }
        ParcelUtils.writeToParcel(dest, Integer.valueOf(i));
        ParcelUtils.writeToParcel(dest, getExtra());
    }

    public String getUserId() {
        return this.userId;
    }

    public ChatRoomMemberActionType getChatRoomMemberAction() {
        return this.chatRoomMemberActionType;
    }

    public String getExtra() {
        return this.extra;
    }

    public enum ChatRoomMemberActionType {
        UNKNOWN(-1),
        CHAT_ROOM_MEMBER_JOIN(1),
        CHAT_ROOM_MEMBER_QUIT(0);

        int value;

        public int getValue() {
            return this.value;
        }

        ChatRoomMemberActionType(int value) {
            this.value = value;
        }

        public static ChatRoomMemberActionType valueOf(int value) {
            for (ChatRoomMemberActionType chatRoomMemberActionType : values()) {
                if (value == chatRoomMemberActionType.value) {
                    return chatRoomMemberActionType;
                }
            }
            RLog.d(ChatRoomMemberAction.TAG, "valueOf,ChatRoomMemberAction:" + value);
            ChatRoomMemberActionType chatRoomMemberActionType2 = UNKNOWN;
            chatRoomMemberActionType2.value = value;
            return chatRoomMemberActionType2;
        }
    }
}
