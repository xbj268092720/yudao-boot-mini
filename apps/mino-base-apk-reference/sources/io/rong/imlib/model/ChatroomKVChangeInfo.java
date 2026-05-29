package io.rong.imlib.model;

import android.os.Parcel;
import android.os.Parcelable;

/* loaded from: classes3.dex */
public class ChatroomKVChangeInfo implements Parcelable {
    public static final Parcelable.Creator<ChatroomKVChangeInfo> CREATOR = new Parcelable.Creator<ChatroomKVChangeInfo>() { // from class: io.rong.imlib.model.ChatroomKVChangeInfo.1
        /* JADX WARN: Can't rename method to resolve collision */
        @Override // android.os.Parcelable.Creator
        public ChatroomKVChangeInfo createFromParcel(Parcel source) {
            return new ChatroomKVChangeInfo(source);
        }

        /* JADX WARN: Can't rename method to resolve collision */
        @Override // android.os.Parcelable.Creator
        public ChatroomKVChangeInfo[] newArray(int size) {
            return new ChatroomKVChangeInfo[size];
        }
    };
    private boolean isDelete;
    private String key;
    private String roomId;
    private String value;

    @Override // android.os.Parcelable
    public int describeContents() {
        return 0;
    }

    public String getRoomId() {
        return this.roomId;
    }

    public String getKey() {
        return this.key;
    }

    public String getValue() {
        return this.value;
    }

    public boolean getIsDelete() {
        return this.isDelete;
    }

    public void setRoomId(String roomid) {
        this.roomId = roomid;
    }

    public void setKey(String key) {
        this.key = key;
    }

    public void setValue(String value) {
        this.value = value;
    }

    public void setIsDelete(boolean isDelete) {
        this.isDelete = isDelete;
    }

    @Override // android.os.Parcelable
    public void writeToParcel(Parcel parcel, int i) {
        parcel.writeString(this.roomId);
        parcel.writeString(this.key);
        parcel.writeString(this.value);
        parcel.writeInt(this.isDelete ? 1 : 0);
    }

    public ChatroomKVChangeInfo() {
    }

    protected ChatroomKVChangeInfo(Parcel in) {
        this.roomId = in.readString();
        this.key = in.readString();
        this.value = in.readString();
        this.isDelete = in.readInt() == 1;
    }

    public String toString() {
        return "ChatroomKVChangeInfo{roomId='" + this.roomId + "', key='" + this.key + "', value='" + this.value + "', isDelete=" + this.isDelete + '}';
    }
}
