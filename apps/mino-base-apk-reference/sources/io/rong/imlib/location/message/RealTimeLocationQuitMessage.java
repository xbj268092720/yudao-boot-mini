package io.rong.imlib.location.message;

import android.os.Parcel;
import android.os.Parcelable;
import io.rong.imlib.MessageTag;
import io.rong.imlib.model.MessageContent;

@MessageTag(flag = 0, value = "RC:RLQuit")
/* loaded from: classes.dex */
public class RealTimeLocationQuitMessage extends MessageContent {
    public static final Parcelable.Creator<RealTimeLocationQuitMessage> CREATOR = new Parcelable.Creator<RealTimeLocationQuitMessage>() { // from class: io.rong.imlib.location.message.RealTimeLocationQuitMessage.1
        /* JADX WARN: Can't rename method to resolve collision */
        @Override // android.os.Parcelable.Creator
        public RealTimeLocationQuitMessage createFromParcel(Parcel source) {
            return new RealTimeLocationQuitMessage(source);
        }

        /* JADX WARN: Can't rename method to resolve collision */
        @Override // android.os.Parcelable.Creator
        public RealTimeLocationQuitMessage[] newArray(int size) {
            return new RealTimeLocationQuitMessage[size];
        }
    };
    private String content;

    @Override // android.os.Parcelable
    public int describeContents() {
        return 0;
    }

    @Override // io.rong.imlib.model.MessageContent
    public byte[] encode() {
        return new byte[0];
    }

    public RealTimeLocationQuitMessage(String content) {
        this.content = content;
    }

    public static RealTimeLocationQuitMessage obtain(String content) {
        return new RealTimeLocationQuitMessage(content);
    }

    public RealTimeLocationQuitMessage(byte[] data) {
        this.content = "";
    }

    @Override // android.os.Parcelable
    public void writeToParcel(Parcel dest, int flags) {
        super.writeToBaseInfoParcel(dest);
        dest.writeString(this.content);
    }

    private RealTimeLocationQuitMessage(Parcel in) {
        this.content = "";
        super.readFromBaseInfoParcel(in);
        this.content = in.readString();
    }
}
