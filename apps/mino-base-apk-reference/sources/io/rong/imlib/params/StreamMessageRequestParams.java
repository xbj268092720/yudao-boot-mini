package io.rong.imlib.params;

import android.os.Parcel;
import android.os.Parcelable;

/* loaded from: classes3.dex */
public class StreamMessageRequestParams implements Parcelable {
    public static final Parcelable.Creator<StreamMessageRequestParams> CREATOR = new Parcelable.Creator<StreamMessageRequestParams>() { // from class: io.rong.imlib.params.StreamMessageRequestParams.1
        /* JADX WARN: Can't rename method to resolve collision */
        @Override // android.os.Parcelable.Creator
        public StreamMessageRequestParams createFromParcel(Parcel in) {
            return new StreamMessageRequestParams(in);
        }

        /* JADX WARN: Can't rename method to resolve collision */
        @Override // android.os.Parcelable.Creator
        public StreamMessageRequestParams[] newArray(int size) {
            return new StreamMessageRequestParams[size];
        }
    };
    private String messageUid;

    @Override // android.os.Parcelable
    public int describeContents() {
        return 0;
    }

    public StreamMessageRequestParams() {
    }

    public static StreamMessageRequestParams obtain(String messageUid) {
        StreamMessageRequestParams streamMessageRequestParams = new StreamMessageRequestParams();
        streamMessageRequestParams.setMessageUid(messageUid);
        return streamMessageRequestParams;
    }

    protected StreamMessageRequestParams(Parcel in) {
        this.messageUid = in.readString();
    }

    @Override // android.os.Parcelable
    public void writeToParcel(Parcel dest, int flags) {
        dest.writeString(this.messageUid);
    }

    public String getMessageUid() {
        return this.messageUid;
    }

    public void setMessageUid(String messageUid) {
        this.messageUid = messageUid;
    }
}
