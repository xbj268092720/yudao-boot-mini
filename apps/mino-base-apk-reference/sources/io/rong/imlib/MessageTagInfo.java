package io.rong.imlib;

import android.os.Parcel;
import android.os.Parcelable;
import io.rong.common.ParcelUtils;

/* loaded from: classes2.dex */
public class MessageTagInfo implements Parcelable {
    public static final Parcelable.Creator<MessageTagInfo> CREATOR = new Parcelable.Creator<MessageTagInfo>() { // from class: io.rong.imlib.MessageTagInfo.1
        /* JADX WARN: Can't rename method to resolve collision */
        @Override // android.os.Parcelable.Creator
        public MessageTagInfo createFromParcel(Parcel source) {
            return new MessageTagInfo(source);
        }

        /* JADX WARN: Can't rename method to resolve collision */
        @Override // android.os.Parcelable.Creator
        public MessageTagInfo[] newArray(int size) {
            return new MessageTagInfo[size];
        }
    };
    private int flag;
    private String objectName;

    @Override // android.os.Parcelable
    public int describeContents() {
        return 0;
    }

    public MessageTagInfo() {
    }

    public MessageTagInfo(String objectName, int flag) {
        this.objectName = objectName;
        this.flag = flag;
    }

    public MessageTagInfo(Parcel in) {
        setObjectName(ParcelUtils.readFromParcel(in));
        setFlag(ParcelUtils.readIntFromParcel(in).intValue());
    }

    @Override // android.os.Parcelable
    public void writeToParcel(Parcel dest, int flags) {
        ParcelUtils.writeToParcel(dest, value());
        ParcelUtils.writeToParcel(dest, Integer.valueOf(flag()));
    }

    public int flag() {
        return this.flag;
    }

    public String value() {
        return this.objectName;
    }

    public void setFlag(int flag) {
        this.flag = flag;
    }

    public void setObjectName(String objectName) {
        this.objectName = objectName;
    }

    public int getTransferType() {
        return this.flag == 16 ? 1 : 3;
    }

    public String toString() {
        return "CustomMessageInfo{objectName='" + this.objectName + "', flag=" + this.flag + '}';
    }
}
