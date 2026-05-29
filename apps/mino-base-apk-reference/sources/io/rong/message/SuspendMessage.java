package io.rong.message;

import android.os.Parcel;
import android.os.Parcelable;
import io.rong.imlib.MessageTag;
import io.rong.imlib.model.MessageContent;

@MessageTag(flag = 0, value = "RC:SpMsg")
/* loaded from: classes3.dex */
public class SuspendMessage extends MessageContent {
    public static final Parcelable.Creator<SuspendMessage> CREATOR = new Parcelable.Creator<SuspendMessage>() { // from class: io.rong.message.SuspendMessage.1
        /* JADX WARN: Can't rename method to resolve collision */
        @Override // android.os.Parcelable.Creator
        public SuspendMessage createFromParcel(Parcel source) {
            return new SuspendMessage(source);
        }

        /* JADX WARN: Can't rename method to resolve collision */
        @Override // android.os.Parcelable.Creator
        public SuspendMessage[] newArray(int size) {
            return new SuspendMessage[size];
        }
    };

    @Override // android.os.Parcelable
    public int describeContents() {
        return 0;
    }

    @Override // android.os.Parcelable
    public void writeToParcel(Parcel dest, int flags) {
    }

    public SuspendMessage() {
    }

    public SuspendMessage(byte[] data) {
    }

    public SuspendMessage(Parcel in) {
    }

    @Override // io.rong.imlib.model.MessageContent
    public byte[] encode() {
        return "{\"type\":1}".getBytes();
    }
}
