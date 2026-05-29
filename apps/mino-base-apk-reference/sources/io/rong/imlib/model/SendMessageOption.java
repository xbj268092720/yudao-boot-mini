package io.rong.imlib.model;

import android.os.Parcel;
import android.os.Parcelable;

/* loaded from: classes3.dex */
public class SendMessageOption implements Parcelable {
    public static final Parcelable.Creator<SendMessageOption> CREATOR = new Parcelable.Creator<SendMessageOption>() { // from class: io.rong.imlib.model.SendMessageOption.1
        /* JADX WARN: Can't rename method to resolve collision */
        @Override // android.os.Parcelable.Creator
        public SendMessageOption createFromParcel(Parcel in) {
            return new SendMessageOption(in);
        }

        /* JADX WARN: Can't rename method to resolve collision */
        @Override // android.os.Parcelable.Creator
        public SendMessageOption[] newArray(int size) {
            return new SendMessageOption[size];
        }
    };
    private boolean isVoIPPush;

    @Override // android.os.Parcelable
    public int describeContents() {
        return 0;
    }

    public SendMessageOption(Parcel in) {
        this.isVoIPPush = in.readByte() != 0;
    }

    public SendMessageOption() {
    }

    public boolean isVoIPPush() {
        return this.isVoIPPush;
    }

    public void setVoIPPush(boolean voIPPush) {
        this.isVoIPPush = voIPPush;
    }

    @Override // android.os.Parcelable
    public void writeToParcel(Parcel parcel, int i) {
        parcel.writeByte(this.isVoIPPush ? (byte) 1 : (byte) 0);
    }

    public String toString() {
        return "SendMessageOption{isVoIPPush=" + this.isVoIPPush + '}';
    }
}
