package io.rong.imlib.model;

import android.os.Parcel;
import android.os.Parcelable;
import io.rong.common.ParcelUtils;
import io.rong.common.RLog;
import io.rong.imlib.MessageTagInfo;
import io.rong.imlib.NativeClient;

/* loaded from: classes3.dex */
public class CombineMsgInfo implements Parcelable {
    public static final Parcelable.Creator<CombineMsgInfo> CREATOR = new Parcelable.Creator<CombineMsgInfo>() { // from class: io.rong.imlib.model.CombineMsgInfo.1
        /* JADX WARN: Can't rename method to resolve collision */
        @Override // android.os.Parcelable.Creator
        public CombineMsgInfo createFromParcel(Parcel in) {
            return new CombineMsgInfo(in);
        }

        /* JADX WARN: Can't rename method to resolve collision */
        @Override // android.os.Parcelable.Creator
        public CombineMsgInfo[] newArray(int size) {
            return new CombineMsgInfo[size];
        }
    };
    private static final String TAG = "CombineMsgInfo";
    private MessageContent content;
    private String fromUserId;
    private String objectName;
    private String targetId;
    private long timestamp;

    @Override // android.os.Parcelable
    public int describeContents() {
        return 0;
    }

    public static CombineMsgInfo obtain(String fromUserId, String targetId, long sendTime, MessageContent content) {
        return new CombineMsgInfo(fromUserId, targetId, sendTime, content);
    }

    CombineMsgInfo(String fromUserId, String targetId, long sendTime, MessageContent content) {
        this.fromUserId = fromUserId;
        this.targetId = targetId;
        this.content = content;
        this.timestamp = sendTime;
        MessageTagInfo messageTagInfo = NativeClient.getInstance().getMessageTagInfo(content);
        if (messageTagInfo == null) {
            RLog.e(TAG, "MessageTag is null");
        } else {
            this.objectName = messageTagInfo.value();
        }
    }

    protected CombineMsgInfo(Parcel in) {
        setFromUserId(ParcelUtils.readFromParcel(in));
        setTargetId(ParcelUtils.readFromParcel(in));
        setTimestamp(ParcelUtils.readLongFromParcel(in).longValue());
        setObjectName(ParcelUtils.readFromParcel(in));
        setContent((MessageContent) ParcelUtils.readFromParcel(in, MessageContent.class));
    }

    @Override // android.os.Parcelable
    public void writeToParcel(Parcel dest, int flags) {
        ParcelUtils.writeToParcel(dest, getFromUserId());
        ParcelUtils.writeToParcel(dest, getTargetId());
        ParcelUtils.writeToParcel(dest, Long.valueOf(getTimestamp()));
        ParcelUtils.writeToParcel(dest, getObjectName());
        ParcelUtils.writeToParcel(dest, getContent());
    }

    public String getFromUserId() {
        return this.fromUserId;
    }

    public void setFromUserId(String fromUserId) {
        this.fromUserId = fromUserId;
    }

    public String getTargetId() {
        return this.targetId;
    }

    public void setTargetId(String targetId) {
        this.targetId = targetId;
    }

    public long getTimestamp() {
        return this.timestamp;
    }

    public String getObjectName() {
        return this.objectName;
    }

    public void setObjectName(String objectName) {
        this.objectName = objectName;
    }

    public void setTimestamp(long timestamp) {
        this.timestamp = timestamp;
    }

    public MessageContent getContent() {
        return this.content;
    }

    public void setContent(MessageContent content) {
        this.content = content;
    }
}
