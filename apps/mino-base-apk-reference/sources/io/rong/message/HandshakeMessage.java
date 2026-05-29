package io.rong.message;

import android.os.Parcel;
import android.os.Parcelable;
import com.alipay.sdk.m.y.l;
import io.rong.imlib.MessageTag;

@MessageTag(flag = 0, value = "RC:HsMsg")
/* loaded from: classes3.dex */
public class HandshakeMessage extends TextMessage {
    public static final Parcelable.Creator<HandshakeMessage> CREATOR = new Parcelable.Creator<HandshakeMessage>() { // from class: io.rong.message.HandshakeMessage.1
        /* JADX WARN: Can't rename method to resolve collision */
        @Override // android.os.Parcelable.Creator
        public HandshakeMessage createFromParcel(Parcel source) {
            return new HandshakeMessage(source);
        }

        /* JADX WARN: Can't rename method to resolve collision */
        @Override // android.os.Parcelable.Creator
        public HandshakeMessage[] newArray(int size) {
            return new HandshakeMessage[size];
        }
    };
    private int type;

    @Override // io.rong.message.TextMessage, android.os.Parcelable
    public int describeContents() {
        return 0;
    }

    public HandshakeMessage() {
    }

    public static HandshakeMessage obtain(String text) {
        HandshakeMessage handshakeMessage = new HandshakeMessage();
        handshakeMessage.setContent(text);
        return handshakeMessage;
    }

    @Override // io.rong.message.TextMessage, io.rong.imlib.model.MessageContent
    public byte[] encode() {
        return ("{\"type\":" + this.type + l.d).getBytes();
    }

    public HandshakeMessage(byte[] data) {
    }

    @Override // io.rong.message.TextMessage, android.os.Parcelable
    public void writeToParcel(Parcel dest, int flags) {
        super.writeToParcel(dest, flags);
    }

    public HandshakeMessage(Parcel in) {
        super(in);
    }

    public int getType() {
        return this.type;
    }

    public void setType(int type) {
        this.type = type;
    }
}
