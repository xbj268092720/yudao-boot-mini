package io.rong.imlib.model;

import android.os.Parcel;
import android.os.Parcelable;

/* loaded from: classes3.dex */
public class ChatroomStatus implements Parcelable {
    public static final Parcelable.Creator<ChatroomStatus> CREATOR = new Parcelable.Creator<ChatroomStatus>() { // from class: io.rong.imlib.model.ChatroomStatus.1
        /* JADX WARN: Can't rename method to resolve collision */
        @Override // android.os.Parcelable.Creator
        public ChatroomStatus createFromParcel(Parcel source) {
            return new ChatroomStatus(source);
        }

        /* JADX WARN: Can't rename method to resolve collision */
        @Override // android.os.Parcelable.Creator
        public ChatroomStatus[] newArray(int size) {
            return new ChatroomStatus[size];
        }
    };
    private boolean isDelete;
    private String key;
    private String operator;
    private String roomId;
    private long updateTime;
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

    public String getOperator() {
        return this.operator;
    }

    public long getUpdateTime() {
        return this.updateTime;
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

    public void setOperator(String operator) {
        this.operator = operator;
    }

    public void setUpdateTime(long updateTime) {
        this.updateTime = updateTime;
    }

    public void setIsDelete(boolean isDelete) {
        this.isDelete = isDelete;
    }

    @Override // android.os.Parcelable
    public void writeToParcel(Parcel parcel, int i) {
        parcel.writeString(this.roomId);
        parcel.writeString(this.key);
        parcel.writeString(this.value);
        parcel.writeString(this.operator);
        parcel.writeLong(this.updateTime);
        parcel.writeInt(this.isDelete ? 1 : 0);
    }

    public ChatroomStatus() {
    }

    protected ChatroomStatus(Parcel in) {
        this.roomId = in.readString();
        this.key = in.readString();
        this.value = in.readString();
        this.operator = in.readString();
        this.updateTime = in.readLong();
        this.isDelete = in.readInt() == 1;
    }

    public String toString() {
        return "ChatroomStatus{roomId='" + this.roomId + "', key='" + this.key + "', value='" + this.value + "', operator='" + this.operator + "', updateTime=" + this.updateTime + ", isDelete=" + this.isDelete + '}';
    }
}
