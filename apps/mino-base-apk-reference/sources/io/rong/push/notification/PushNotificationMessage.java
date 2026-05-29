package io.rong.push.notification;

import android.net.Uri;
import android.os.Parcel;
import android.os.Parcelable;
import io.rong.push.RongPushClient;

/* loaded from: classes3.dex */
public class PushNotificationMessage implements Parcelable {
    public static final Parcelable.Creator<PushNotificationMessage> CREATOR = new Parcelable.Creator<PushNotificationMessage>() { // from class: io.rong.push.notification.PushNotificationMessage.1
        /* JADX WARN: Can't rename method to resolve collision */
        @Override // android.os.Parcelable.Creator
        public PushNotificationMessage createFromParcel(Parcel source) {
            return new PushNotificationMessage(source);
        }

        /* JADX WARN: Can't rename method to resolve collision */
        @Override // android.os.Parcelable.Creator
        public PushNotificationMessage[] newArray(int size) {
            return new PushNotificationMessage[size];
        }
    };
    private String busChannel;
    private String channelIdFCM;
    private String channelIdHW;
    private String channelIdMi;
    private String channelIdOPPO;
    private String collapseKeyFCM;
    private RongPushClient.ConversationType conversationType;
    private boolean disablePushTitle;
    private String extra;
    private String imageUrlFCM;
    private String imageUrlHW;
    private String imageUrlMi;
    private String intent;
    private String isFromPush;
    private boolean isShowDetail;
    private String notificationId;
    private String objectName;
    private String pid;
    private String pushContent;
    private String pushData;
    private String pushId;
    private String pushTitle;
    private long receivedTime;
    private String senderId;
    private String senderName;
    private Uri senderPortrait;
    private PushSourceType sourceType;
    private String targetId;
    private String targetUserName;
    private String toId;
    private int voip;

    @Override // android.os.Parcelable
    public int describeContents() {
        return 0;
    }

    public PushNotificationMessage() {
        this.voip = -1;
        this.isShowDetail = true;
    }

    public String getPid() {
        return this.pid;
    }

    public void setPid(String pid) {
        this.pid = pid;
    }

    public String getBusChannel() {
        return this.busChannel;
    }

    public void setBusChannel(String busChannel) {
        this.busChannel = busChannel;
    }

    public String getChannelIdMi() {
        return this.channelIdMi;
    }

    public void setChannelIdMi(String channelIdMi) {
        this.channelIdMi = channelIdMi;
    }

    public String getChannelIdHW() {
        return this.channelIdHW;
    }

    public void setChannelIdHW(String channelIdHW) {
        this.channelIdHW = channelIdHW;
    }

    public String getChannelIdOPPO() {
        return this.channelIdOPPO;
    }

    public void setChannelIdOPPO(String channelIdOPPO) {
        this.channelIdOPPO = channelIdOPPO;
    }

    public boolean isShowDetail() {
        return this.isShowDetail;
    }

    public void setShowDetail(boolean showDetail) {
        this.isShowDetail = showDetail;
    }

    public void setPushId(String id) {
        this.pushId = id;
    }

    public void setConversationType(RongPushClient.ConversationType type) {
        this.conversationType = type;
    }

    public void setReceivedTime(long time) {
        this.receivedTime = time;
    }

    public void setObjectName(String objectName) {
        this.objectName = objectName;
    }

    public void setSenderId(String id) {
        this.senderId = id;
    }

    public void setSenderName(String name) {
        this.senderName = name;
    }

    public void setSenderPortrait(Uri uri) {
        this.senderPortrait = uri;
    }

    public void setTargetId(String id) {
        this.targetId = id;
    }

    public void setTargetUserName(String name) {
        this.targetUserName = name;
    }

    public void setToId(String id) {
        this.toId = id;
    }

    public void setPushTitle(String title) {
        this.pushTitle = title;
    }

    public void setPushContent(String content) {
        this.pushContent = content;
    }

    public void setPushData(String appDataContent) {
        this.pushData = appDataContent;
    }

    public void setExtra(String extra) {
        this.extra = extra;
    }

    public void setPushFlag(String value) {
        this.isFromPush = value;
    }

    public void setSourceType(PushSourceType type) {
        this.sourceType = type;
    }

    public String getNotificationId() {
        return this.notificationId;
    }

    public void setNotificationId(String notificationId) {
        this.notificationId = notificationId;
    }

    public String getPushId() {
        return this.pushId;
    }

    public RongPushClient.ConversationType getConversationType() {
        return this.conversationType;
    }

    public String getTargetId() {
        return this.targetId;
    }

    public String getTargetUserName() {
        return this.targetUserName;
    }

    public String getToId() {
        return this.toId;
    }

    public long getReceivedTime() {
        return this.receivedTime;
    }

    public String getObjectName() {
        return this.objectName;
    }

    public String getSenderId() {
        return this.senderId;
    }

    public String getSenderName() {
        return this.senderName;
    }

    public Uri getSenderPortrait() {
        return this.senderPortrait;
    }

    public String getPushTitle() {
        String str = this.pushTitle;
        if (str != null) {
            return str.trim();
        }
        return null;
    }

    public String getPushContent() {
        return this.pushContent;
    }

    public String getPushData() {
        return this.pushData;
    }

    public String getExtra() {
        return this.extra;
    }

    public String getPushFlag() {
        return this.isFromPush;
    }

    public PushSourceType getSourceType() {
        return this.sourceType;
    }

    public boolean isDisablePushTitle() {
        return this.disablePushTitle;
    }

    public void setDisablePushTitle(boolean disablePushTitle) {
        this.disablePushTitle = disablePushTitle;
    }

    public String getIntent() {
        return this.intent;
    }

    public void setIntent(String intent) {
        this.intent = intent;
    }

    public enum PushSourceType {
        FROM_OFFLINE_MESSAGE,
        FROM_ADMIN,
        LOCAL_MESSAGE,
        UNKNOWN;

        public static PushSourceType ofValue(int ordinal) {
            PushSourceType pushSourceType = FROM_OFFLINE_MESSAGE;
            if (ordinal == pushSourceType.ordinal()) {
                return pushSourceType;
            }
            PushSourceType pushSourceType2 = FROM_ADMIN;
            if (ordinal == pushSourceType2.ordinal()) {
                return pushSourceType2;
            }
            PushSourceType pushSourceType3 = LOCAL_MESSAGE;
            return ordinal == pushSourceType3.ordinal() ? pushSourceType3 : UNKNOWN;
        }
    }

    public String getCollapseKeyFCM() {
        return this.collapseKeyFCM;
    }

    public void setCollapseKeyFCM(String collapseKeyFCM) {
        this.collapseKeyFCM = collapseKeyFCM;
    }

    public String getImageUrlFCM() {
        return this.imageUrlFCM;
    }

    public void setImageUrlFCM(String imageUrlFCM) {
        this.imageUrlFCM = imageUrlFCM;
    }

    public String getChannelIdFCM() {
        return this.channelIdFCM;
    }

    public void setChannelIdFCM(String channelIdFCM) {
        this.channelIdFCM = channelIdFCM;
    }

    public String getImageUrlHW() {
        return this.imageUrlHW;
    }

    public void setImageUrlHW(String imageUrlHW) {
        this.imageUrlHW = imageUrlHW;
    }

    public String getImageUrlMi() {
        return this.imageUrlMi;
    }

    public void setImageUrlMi(String imageUrlMi) {
        this.imageUrlMi = imageUrlMi;
    }

    public int getVoip() {
        return this.voip;
    }

    public void setVoip(int isVoip) {
        this.voip = isVoip;
    }

    @Override // android.os.Parcelable
    public void writeToParcel(Parcel parcel, int i) {
        parcel.writeString(this.pushId);
        RongPushClient.ConversationType conversationType = this.conversationType;
        parcel.writeInt(conversationType == null ? -1 : conversationType.ordinal());
        parcel.writeLong(this.receivedTime);
        parcel.writeString(this.objectName);
        parcel.writeString(this.senderId);
        parcel.writeString(this.senderName);
        parcel.writeParcelable(this.senderPortrait, i);
        parcel.writeString(this.targetId);
        parcel.writeString(this.targetUserName);
        parcel.writeString(this.toId);
        parcel.writeString(this.pushTitle);
        parcel.writeString(this.pushContent);
        parcel.writeString(this.pushData);
        parcel.writeString(this.extra);
        parcel.writeByte(this.disablePushTitle ? (byte) 1 : (byte) 0);
        parcel.writeString(this.isFromPush);
        PushSourceType pushSourceType = this.sourceType;
        parcel.writeInt(pushSourceType != null ? pushSourceType.ordinal() : -1);
        parcel.writeString(this.notificationId);
        parcel.writeByte(this.isShowDetail ? (byte) 1 : (byte) 0);
        parcel.writeString(this.channelIdHW);
        parcel.writeString(this.channelIdMi);
        parcel.writeString(this.channelIdOPPO);
        parcel.writeString(this.collapseKeyFCM);
        parcel.writeString(this.imageUrlFCM);
        parcel.writeString(this.channelIdFCM);
        parcel.writeString(this.imageUrlHW);
        parcel.writeString(this.imageUrlMi);
        parcel.writeString(this.busChannel);
        parcel.writeString(this.pid);
        parcel.writeString(this.intent);
        parcel.writeInt(this.voip);
    }

    protected PushNotificationMessage(Parcel in) {
        this.voip = -1;
        this.isShowDetail = true;
        this.pushId = in.readString();
        int i = in.readInt();
        this.conversationType = i == -1 ? null : RongPushClient.ConversationType.values()[i];
        this.receivedTime = in.readLong();
        this.objectName = in.readString();
        this.senderId = in.readString();
        this.senderName = in.readString();
        this.senderPortrait = (Uri) in.readParcelable(Uri.class.getClassLoader());
        this.targetId = in.readString();
        this.targetUserName = in.readString();
        this.toId = in.readString();
        this.pushTitle = in.readString();
        this.pushContent = in.readString();
        this.pushData = in.readString();
        this.extra = in.readString();
        this.disablePushTitle = in.readByte() != 0;
        this.isFromPush = in.readString();
        this.sourceType = PushSourceType.ofValue(in.readInt());
        this.notificationId = in.readString();
        this.isShowDetail = in.readByte() != 0;
        this.channelIdHW = in.readString();
        this.channelIdMi = in.readString();
        this.channelIdOPPO = in.readString();
        this.collapseKeyFCM = in.readString();
        this.imageUrlFCM = in.readString();
        this.channelIdFCM = in.readString();
        this.imageUrlHW = in.readString();
        this.imageUrlMi = in.readString();
        this.busChannel = in.readString();
        this.pid = in.readString();
        this.intent = in.readString();
        this.voip = in.readInt();
    }

    public String toString() {
        return "PushNotificationMessage{pushId='" + this.pushId + "', conversationType=" + this.conversationType + ", receivedTime=" + this.receivedTime + ", objectName='" + this.objectName + "', senderId='" + this.senderId + "', senderName='" + this.senderName + "', senderPortrait=" + this.senderPortrait + ", targetId='" + this.targetId + "', targetUserName='" + this.targetUserName + "', toId='" + this.toId + "', pushTitle='" + this.pushTitle + "', pushContent='" + this.pushContent + "', pushData='" + this.pushData + "', extra='" + this.extra + "', disablePushTitle=" + this.disablePushTitle + ", isFromPush='" + this.isFromPush + "', sourceType=" + this.sourceType + ", intent='" + this.intent + "', notificationId='" + this.notificationId + "', isShowDetail=" + this.isShowDetail + ", channelIdMi='" + this.channelIdMi + "', channelIdHW='" + this.channelIdHW + "', channelIdOPPO='" + this.channelIdOPPO + "', channelIdFCM='" + this.channelIdFCM + "', collapseKeyFCM='" + this.collapseKeyFCM + "', imageUrlFCM='" + this.imageUrlFCM + "', imageUrlHW='" + this.imageUrlHW + "', imageUrlMi='" + this.imageUrlMi + "', busChannel='" + this.busChannel + "', isVoip='" + this.voip + "', pid='" + this.pid + "'}";
    }
}
