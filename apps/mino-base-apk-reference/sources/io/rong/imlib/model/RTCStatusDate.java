package io.rong.imlib.model;

import android.os.Parcel;
import android.os.Parcelable;

/* loaded from: classes3.dex */
public class RTCStatusDate implements Parcelable {
    public static final Parcelable.Creator<RTCStatusDate> CREATOR = new Parcelable.Creator<RTCStatusDate>() { // from class: io.rong.imlib.model.RTCStatusDate.1
        /* JADX WARN: Can't rename method to resolve collision */
        @Override // android.os.Parcelable.Creator
        public RTCStatusDate createFromParcel(Parcel in) {
            return new RTCStatusDate(in);
        }

        /* JADX WARN: Can't rename method to resolve collision */
        @Override // android.os.Parcelable.Creator
        public RTCStatusDate[] newArray(int size) {
            return new RTCStatusDate[size];
        }
    };
    boolean autoDelete;
    String key;
    boolean overwrite;
    String value;

    @Override // android.os.Parcelable
    public int describeContents() {
        return 0;
    }

    public RTCStatusDate() {
    }

    protected RTCStatusDate(Parcel in) {
        this.key = in.readString();
        this.value = in.readString();
        this.autoDelete = in.readByte() != 0;
        this.overwrite = in.readByte() != 0;
    }

    @Override // android.os.Parcelable
    public void writeToParcel(Parcel parcel, int i) {
        parcel.writeString(this.key);
        parcel.writeString(this.value);
        parcel.writeByte(this.autoDelete ? (byte) 1 : (byte) 0);
        parcel.writeByte(this.overwrite ? (byte) 1 : (byte) 0);
    }

    public String getKey() {
        return this.key;
    }

    public void setKey(String key) {
        this.key = key;
    }

    public String getValue() {
        return this.value;
    }

    public void setValue(String value) {
        this.value = value;
    }

    public boolean isAutoDelete() {
        return this.autoDelete;
    }

    public void setAutoDelete(boolean autoDelete) {
        this.autoDelete = autoDelete;
    }

    public boolean isOverwrite() {
        return this.overwrite;
    }

    public void setOverwrite(boolean overwrite) {
        this.overwrite = overwrite;
    }
}
