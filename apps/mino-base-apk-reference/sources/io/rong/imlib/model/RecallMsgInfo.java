package io.rong.imlib.model;

import android.os.Parcel;
import android.os.Parcelable;

/* loaded from: classes3.dex */
public class RecallMsgInfo implements Parcelable {
    public static final Parcelable.Creator<RecallMsgInfo> CREATOR = new Parcelable.Creator<RecallMsgInfo>() { // from class: io.rong.imlib.model.RecallMsgInfo.1
        /* JADX WARN: Can't rename method to resolve collision */
        @Override // android.os.Parcelable.Creator
        public RecallMsgInfo createFromParcel(Parcel source) {
            return new RecallMsgInfo(source);
        }

        /* JADX WARN: Can't rename method to resolve collision */
        @Override // android.os.Parcelable.Creator
        public RecallMsgInfo[] newArray(int size) {
            return new RecallMsgInfo[size];
        }
    };
    private String channelId;
    private boolean isAdmin;
    private boolean isDel;
    private int mentionType;
    private String msgUId;
    private String operatorId;
    private long sentTime;
    private String targetId;

    @Override // android.os.Parcelable
    public int describeContents() {
        return 0;
    }

    public String toString() {
        return "RecallMsgInfo{msgUId='" + this.msgUId + "', isAdmin=" + this.isAdmin + ", isDel=" + this.isDel + ", sentTime=" + this.sentTime + ", operatorId='" + this.operatorId + "', targetId='" + this.targetId + "', channelId='" + this.channelId + "', mentionType='" + this.mentionType + "'}";
    }

    public RecallMsgInfo() {
    }

    protected RecallMsgInfo(Parcel in) {
        this.msgUId = in.readString();
        this.isAdmin = in.readByte() != 0;
        this.isDel = in.readByte() != 0;
        this.sentTime = in.readLong();
        this.operatorId = in.readString();
        this.targetId = in.readString();
        this.channelId = in.readString();
        this.mentionType = in.readInt();
    }

    public String getMsgUid() {
        return this.msgUId;
    }

    public void setMsgUid(String messageUId) {
        this.msgUId = messageUId;
    }

    public boolean isAdmin() {
        return this.isAdmin;
    }

    public void setAdmin(boolean admin) {
        this.isAdmin = admin;
    }

    public boolean isDel() {
        return this.isDel;
    }

    public void setDel(boolean isDel) {
        this.isDel = isDel;
    }

    public String getOperatorId() {
        return this.operatorId;
    }

    public void setOperatorId(String operatorId) {
        this.operatorId = operatorId;
    }

    public long getSentTime() {
        return this.sentTime;
    }

    public void setSentTime(long sentTime) {
        this.sentTime = sentTime;
    }

    public String getMsgUId() {
        return this.msgUId;
    }

    public void setMsgUId(String msgUId) {
        this.msgUId = msgUId;
    }

    public String getTargetId() {
        return this.targetId;
    }

    public void setTargetId(String targetId) {
        this.targetId = targetId;
    }

    public String getChannelId() {
        return this.channelId;
    }

    public void setChannelId(String channelId) {
        this.channelId = channelId;
    }

    public int getMentionType() {
        return this.mentionType;
    }

    void setMentionType(int mentionType) {
        this.mentionType = mentionType;
    }

    @Override // android.os.Parcelable
    public void writeToParcel(Parcel parcel, int i) {
        parcel.writeString(this.msgUId);
        parcel.writeByte(this.isAdmin ? (byte) 1 : (byte) 0);
        parcel.writeByte(this.isDel ? (byte) 1 : (byte) 0);
        parcel.writeLong(this.sentTime);
        parcel.writeString(this.operatorId);
        parcel.writeString(this.targetId);
        parcel.writeString(this.channelId);
        parcel.writeInt(this.mentionType);
    }
}
