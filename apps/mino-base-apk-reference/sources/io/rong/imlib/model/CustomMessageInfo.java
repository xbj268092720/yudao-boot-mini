package io.rong.imlib.model;

import android.os.Parcel;
import android.os.Parcelable;
import io.rong.common.ParcelUtils;
import io.rong.imlib.MessageTagInfo;
import io.rong.message.custommessage.CustomMessageType;

/* loaded from: classes3.dex */
public class CustomMessageInfo extends MessageTagInfo {
    public static final Parcelable.Creator<CustomMessageInfo> CREATOR = new Parcelable.Creator<CustomMessageInfo>() { // from class: io.rong.imlib.model.CustomMessageInfo.1
        /* JADX WARN: Can't rename method to resolve collision */
        @Override // android.os.Parcelable.Creator
        public CustomMessageInfo createFromParcel(Parcel source) {
            return new CustomMessageInfo(source);
        }

        /* JADX WARN: Can't rename method to resolve collision */
        @Override // android.os.Parcelable.Creator
        public CustomMessageInfo[] newArray(int size) {
            return new CustomMessageInfo[size];
        }
    };
    private CustomMessageType type;

    @Override // io.rong.imlib.MessageTagInfo, android.os.Parcelable
    public int describeContents() {
        return 0;
    }

    public CustomMessageInfo() {
        this.type = CustomMessageType.NONE;
    }

    public CustomMessageInfo(String value, int flag, CustomMessageType type) {
        super(value, flag);
        CustomMessageType customMessageType = CustomMessageType.NONE;
        this.type = type;
    }

    public CustomMessageInfo(Parcel in) {
        super(in);
        this.type = CustomMessageType.NONE;
        setCustomMessageType(CustomMessageType.valueOf(ParcelUtils.readIntFromParcel(in).intValue()));
    }

    @Override // io.rong.imlib.MessageTagInfo, android.os.Parcelable
    public void writeToParcel(Parcel dest, int flags) {
        super.writeToParcel(dest, flags);
        ParcelUtils.writeToParcel(dest, Integer.valueOf(getCustomMessageType().getValue()));
    }

    public CustomMessageType getCustomMessageType() {
        return this.type;
    }

    public void setCustomMessageType(CustomMessageType type) {
        this.type = type;
    }

    @Override // io.rong.imlib.MessageTagInfo
    public String toString() {
        return "CustomMessageInfo{objectName='" + value() + "', flag=" + flag() + ", type=" + this.type + '}';
    }
}
