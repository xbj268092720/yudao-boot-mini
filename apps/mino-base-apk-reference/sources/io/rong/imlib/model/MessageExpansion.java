package io.rong.imlib.model;

import android.os.Parcel;
import android.os.Parcelable;

/* loaded from: classes3.dex */
public class MessageExpansion implements Parcelable {
    public static final Parcelable.Creator<MessageExpansion> CREATOR = new Parcelable.Creator<MessageExpansion>() { // from class: io.rong.imlib.model.MessageExpansion.1
        /* JADX WARN: Can't rename method to resolve collision */
        @Override // android.os.Parcelable.Creator
        public MessageExpansion createFromParcel(Parcel in) {
            return new MessageExpansion(in);
        }

        /* JADX WARN: Can't rename method to resolve collision */
        @Override // android.os.Parcelable.Creator
        public MessageExpansion[] newArray(int size) {
            return new MessageExpansion[size];
        }
    };
    private long ts;
    private String value;

    @Override // android.os.Parcelable
    public int describeContents() {
        return 0;
    }

    public MessageExpansion(String value, long ts) {
        this.value = value;
        this.ts = ts;
    }

    protected MessageExpansion(Parcel in) {
        this.value = in.readString();
        this.ts = in.readLong();
    }

    public String getValue() {
        return this.value;
    }

    public void setValue(String value) {
        this.value = value;
    }

    public long getTs() {
        return this.ts;
    }

    public void setTs(long ts) {
        this.ts = ts;
    }

    @Override // android.os.Parcelable
    public void writeToParcel(Parcel dest, int flags) {
        dest.writeString(this.value);
        dest.writeLong(this.ts);
    }
}
