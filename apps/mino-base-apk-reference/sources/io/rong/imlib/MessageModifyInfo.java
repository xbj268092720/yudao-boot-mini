package io.rong.imlib;

import android.os.Parcel;
import android.os.Parcelable;
import io.rong.common.ParcelUtils;
import io.rong.imlib.model.MessageContent;
import io.rong.imlib.model.UnknownMessage;
import io.rong.push.common.RLog;

/* loaded from: classes2.dex */
public class MessageModifyInfo implements Parcelable {
    public static final Parcelable.Creator<MessageModifyInfo> CREATOR = new Parcelable.Creator<MessageModifyInfo>() { // from class: io.rong.imlib.MessageModifyInfo.1
        /* JADX WARN: Can't rename method to resolve collision */
        @Override // android.os.Parcelable.Creator
        public MessageModifyInfo createFromParcel(Parcel in) {
            return new MessageModifyInfo(in);
        }

        /* JADX WARN: Can't rename method to resolve collision */
        @Override // android.os.Parcelable.Creator
        public MessageModifyInfo[] newArray(int size) {
            return new MessageModifyInfo[size];
        }
    };
    private static final String TAG = "MessageModifyInfo";
    private MessageContent content;
    private MessageModifyStatus status;
    private long timestamp;

    @Override // android.os.Parcelable
    public int describeContents() {
        return 0;
    }

    public MessageModifyInfo(long timestamp, MessageContent content, MessageModifyStatus status) {
        this.timestamp = timestamp;
        this.content = content;
        this.status = status;
    }

    public long getTimestamp() {
        return this.timestamp;
    }

    public MessageContent getContent() {
        return this.content;
    }

    public MessageModifyStatus getStatus() {
        MessageModifyStatus messageModifyStatus = this.status;
        return messageModifyStatus == null ? MessageModifyStatus.SUCCESS : messageModifyStatus;
    }

    public void setStatus(MessageModifyStatus status) {
        this.status = status;
    }

    protected MessageModifyInfo(Parcel in) throws ClassNotFoundException {
        Class cls;
        String fromParcel = ParcelUtils.readFromParcel(in);
        if (fromParcel != null) {
            try {
                cls = Class.forName(fromParcel);
            } catch (ClassNotFoundException e) {
                RLog.e(TAG, "Message class catch exception :" + e);
                cls = UnknownMessage.class;
            }
        } else {
            cls = UnknownMessage.class;
            RLog.e(TAG, "ClassName is null! Illegal messageContent");
        }
        this.timestamp = in.readLong();
        this.content = (MessageContent) ParcelUtils.readFromParcel(in, cls);
        this.status = MessageModifyStatus.setValue(in.readInt());
    }

    @Override // android.os.Parcelable
    public void writeToParcel(Parcel dest, int flags) {
        ParcelUtils.writeToParcel(dest, getContent() != null ? getContent().getClass().getName() : null);
        dest.writeLong(this.timestamp);
        ParcelUtils.writeToParcel(dest, getContent());
        dest.writeInt(getStatus().getValue());
    }

    public enum MessageModifyStatus {
        SUCCESS(0),
        UPDATING(1),
        FAILED(2);

        private final int value;

        MessageModifyStatus(int value) {
            this.value = value;
        }

        public int getValue() {
            return this.value;
        }

        public static MessageModifyStatus setValue(int code) {
            for (MessageModifyStatus messageModifyStatus : values()) {
                if (code == messageModifyStatus.getValue()) {
                    return messageModifyStatus;
                }
            }
            return SUCCESS;
        }
    }
}
