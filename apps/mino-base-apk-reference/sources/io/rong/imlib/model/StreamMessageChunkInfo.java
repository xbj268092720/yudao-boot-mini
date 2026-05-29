package io.rong.imlib.model;

import android.os.Parcel;
import android.os.Parcelable;

/* loaded from: classes3.dex */
public class StreamMessageChunkInfo implements Parcelable {
    public static final Parcelable.Creator<StreamMessageChunkInfo> CREATOR = new Parcelable.Creator<StreamMessageChunkInfo>() { // from class: io.rong.imlib.model.StreamMessageChunkInfo.1
        /* JADX WARN: Can't rename method to resolve collision */
        @Override // android.os.Parcelable.Creator
        public StreamMessageChunkInfo createFromParcel(Parcel in) {
            return new StreamMessageChunkInfo(in);
        }

        /* JADX WARN: Can't rename method to resolve collision */
        @Override // android.os.Parcelable.Creator
        public StreamMessageChunkInfo[] newArray(int size) {
            return new StreamMessageChunkInfo[size];
        }
    };
    private String content;

    @Override // android.os.Parcelable
    public int describeContents() {
        return 0;
    }

    public StreamMessageChunkInfo(String content) {
        this.content = content;
    }

    protected StreamMessageChunkInfo(Parcel in) {
        this.content = in.readString();
    }

    @Override // android.os.Parcelable
    public void writeToParcel(Parcel dest, int flags) {
        dest.writeString(this.content);
    }

    public String getContent() {
        return this.content;
    }

    public void setContent(String content) {
        this.content = content;
    }
}
