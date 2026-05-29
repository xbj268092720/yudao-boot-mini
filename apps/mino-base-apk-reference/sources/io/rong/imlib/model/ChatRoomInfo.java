package io.rong.imlib.model;

import android.os.Parcel;
import android.os.Parcelable;
import io.rong.common.ParcelUtils;
import java.util.List;

/* loaded from: classes3.dex */
public class ChatRoomInfo implements Parcelable {
    public static final Parcelable.Creator<ChatRoomInfo> CREATOR = new Parcelable.Creator<ChatRoomInfo>() { // from class: io.rong.imlib.model.ChatRoomInfo.1
        /* JADX WARN: Can't rename method to resolve collision */
        @Override // android.os.Parcelable.Creator
        public ChatRoomInfo createFromParcel(Parcel source) {
            return new ChatRoomInfo(source);
        }

        /* JADX WARN: Can't rename method to resolve collision */
        @Override // android.os.Parcelable.Creator
        public ChatRoomInfo[] newArray(int size) {
            return new ChatRoomInfo[size];
        }
    };
    private String chatRoomId;
    private List<ChatRoomMemberInfo> memberInfo;
    private ChatRoomMemberOrder order;
    private int totalMemberCount;

    @Override // android.os.Parcelable
    public int describeContents() {
        return 0;
    }

    public ChatRoomInfo() {
    }

    public String getChatRoomId() {
        return this.chatRoomId;
    }

    public void setChatRoomId(String chatRoomId) {
        this.chatRoomId = chatRoomId;
    }

    public ChatRoomMemberOrder getMemberOrder() {
        return this.order;
    }

    public void setMemberOrder(ChatRoomMemberOrder order) {
        this.order = order;
    }

    public void setUsers(List<ChatRoomMemberInfo> users) {
        this.memberInfo = users;
    }

    public int getTotalMemberCount() {
        return this.totalMemberCount;
    }

    public void setTotalMemberCount(int totalMemberCount) {
        this.totalMemberCount = totalMemberCount;
    }

    public List<ChatRoomMemberInfo> getMemberInfo() {
        return this.memberInfo;
    }

    public void setMemberInfo(List<ChatRoomMemberInfo> memberInfo) {
        this.memberInfo = memberInfo;
    }

    public ChatRoomInfo(Parcel in) {
        this.chatRoomId = ParcelUtils.readFromParcel(in);
        this.totalMemberCount = ParcelUtils.readIntFromParcel(in).intValue();
        this.memberInfo = ParcelUtils.readListFromParcel(in, ChatRoomMemberInfo.class);
    }

    @Override // android.os.Parcelable
    public void writeToParcel(Parcel dest, int flags) {
        ParcelUtils.writeToParcel(dest, this.chatRoomId);
        ParcelUtils.writeToParcel(dest, Integer.valueOf(this.totalMemberCount));
        ParcelUtils.writeToParcel(dest, this.memberInfo);
    }

    public enum ChatRoomMemberOrder {
        RC_CHAT_ROOM_MEMBER_ASC(1),
        RC_CHAT_ROOM_MEMBER_DESC(2);

        int value;

        ChatRoomMemberOrder(int v) {
            this.value = v;
        }

        public int getValue() {
            return this.value;
        }
    }
}
