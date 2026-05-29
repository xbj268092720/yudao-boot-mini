package io.rong.imlib.model;

import android.os.Parcel;
import android.os.Parcelable;
import io.rong.common.ParcelUtils;
import java.util.Objects;

/* loaded from: classes3.dex */
public class PrivateMessageDeliverInfo implements Parcelable {
    public static final Parcelable.Creator<PrivateMessageDeliverInfo> CREATOR = new Parcelable.Creator<PrivateMessageDeliverInfo>() { // from class: io.rong.imlib.model.PrivateMessageDeliverInfo.1
        /* JADX WARN: Can't rename method to resolve collision */
        @Override // android.os.Parcelable.Creator
        public PrivateMessageDeliverInfo createFromParcel(Parcel source) {
            return new PrivateMessageDeliverInfo(source);
        }

        /* JADX WARN: Can't rename method to resolve collision */
        @Override // android.os.Parcelable.Creator
        public PrivateMessageDeliverInfo[] newArray(int size) {
            return new PrivateMessageDeliverInfo[size];
        }
    };
    private String messageUId;
    private String objectName;
    private String targetId;
    private long time;

    @Override // android.os.Parcelable
    public int describeContents() {
        return 0;
    }

    public PrivateMessageDeliverInfo(Parcel source) {
        setOriginalMsgUId(ParcelUtils.readFromParcel(source));
        setDeliverTime(ParcelUtils.readLongFromParcel(source).longValue());
        setTargetId(ParcelUtils.readFromParcel(source));
        setObjectName(ParcelUtils.readFromParcel(source));
    }

    public PrivateMessageDeliverInfo() {
    }

    @Override // android.os.Parcelable
    public void writeToParcel(Parcel dest, int flags) {
        ParcelUtils.writeToParcel(dest, getOriginalMsgUId());
        ParcelUtils.writeToParcel(dest, Long.valueOf(getDeliverTime()));
        ParcelUtils.writeToParcel(dest, getTargetId());
        ParcelUtils.writeToParcel(dest, getObjectName());
    }

    public String getOriginalMsgUId() {
        return this.messageUId;
    }

    public void setOriginalMsgUId(String messageUId) {
        this.messageUId = messageUId;
    }

    public long getDeliverTime() {
        return this.time;
    }

    public void setDeliverTime(long deliverTime) {
        this.time = deliverTime;
    }

    public String getTargetId() {
        return this.targetId;
    }

    public void setTargetId(String targetId) {
        this.targetId = targetId;
    }

    public String getObjectName() {
        return this.objectName;
    }

    public void setObjectName(String objectName) {
        this.objectName = objectName;
    }

    public boolean equals(Object o) {
        if (this == o) {
            return true;
        }
        if (o == null || getClass() != o.getClass()) {
            return false;
        }
        PrivateMessageDeliverInfo privateMessageDeliverInfo = (PrivateMessageDeliverInfo) o;
        return this.time == privateMessageDeliverInfo.time && Objects.equals(this.messageUId, privateMessageDeliverInfo.messageUId) && Objects.equals(this.targetId, privateMessageDeliverInfo.targetId) && Objects.equals(this.objectName, privateMessageDeliverInfo.objectName);
    }

    public int hashCode() {
        return Objects.hash(this.messageUId, Long.valueOf(this.time), this.targetId, this.objectName);
    }
}
