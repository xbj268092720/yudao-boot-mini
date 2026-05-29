package io.rong.imlib.location.message;

import android.os.Parcel;
import android.os.Parcelable;
import io.rong.imlib.MessageTag;
import io.rong.imlib.model.MessageContent;

@MessageTag(flag = 0, value = "RC:RLJoin")
/* loaded from: classes.dex */
public class RealTimeLocationJoinMessage extends MessageContent {
    public static final Parcelable.Creator<RealTimeLocationJoinMessage> CREATOR = new Parcelable.Creator<RealTimeLocationJoinMessage>() { // from class: io.rong.imlib.location.message.RealTimeLocationJoinMessage.1
        /* JADX WARN: Can't rename method to resolve collision */
        @Override // android.os.Parcelable.Creator
        public RealTimeLocationJoinMessage createFromParcel(Parcel source) {
            return new RealTimeLocationJoinMessage(source);
        }

        /* JADX WARN: Can't rename method to resolve collision */
        @Override // android.os.Parcelable.Creator
        public RealTimeLocationJoinMessage[] newArray(int size) {
            return new RealTimeLocationJoinMessage[size];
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

    public RealTimeLocationJoinMessage(String content) {
        this.content = content;
    }

    public static RealTimeLocationJoinMessage obtain(String content) {
        return new RealTimeLocationJoinMessage(content);
    }

    public RealTimeLocationJoinMessage(byte[] data) {
        this.content = "";
    }

    @Override // android.os.Parcelable
    public void writeToParcel(Parcel dest, int flags) {
        super.writeToBaseInfoParcel(dest);
        dest.writeString(this.content);
    }

    private RealTimeLocationJoinMessage(Parcel in) {
        this.content = "";
        super.readFromBaseInfoParcel(in);
        this.content = in.readString();
    }
}
