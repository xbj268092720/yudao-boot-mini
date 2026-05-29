package io.rong.imlib.model;

import android.os.Parcel;
import android.os.Parcelable;

/* loaded from: classes3.dex */
public class SpeechToTextInfo implements Parcelable {
    public static final Parcelable.Creator<SpeechToTextInfo> CREATOR = new Parcelable.Creator<SpeechToTextInfo>() { // from class: io.rong.imlib.model.SpeechToTextInfo.1
        /* JADX WARN: Can't rename method to resolve collision */
        @Override // android.os.Parcelable.Creator
        public SpeechToTextInfo createFromParcel(Parcel in) {
            return new SpeechToTextInfo(in);
        }

        /* JADX WARN: Can't rename method to resolve collision */
        @Override // android.os.Parcelable.Creator
        public SpeechToTextInfo[] newArray(int size) {
            return new SpeechToTextInfo[size];
        }
    };
    private boolean isVisible;
    private SpeechToTextStatus status;
    private String text;

    @Override // android.os.Parcelable
    public int describeContents() {
        return 0;
    }

    public SpeechToTextInfo() {
        this.status = SpeechToTextStatus.NOT_CONVERTED;
        this.text = "";
    }

    public SpeechToTextInfo(SpeechToTextStatus status, String text, boolean visible) {
        SpeechToTextStatus speechToTextStatus = SpeechToTextStatus.NOT_CONVERTED;
        this.status = status;
        this.text = text;
        this.isVisible = visible;
    }

    protected SpeechToTextInfo(Parcel in) {
        this.status = SpeechToTextStatus.NOT_CONVERTED;
        this.text = "";
        this.status = SpeechToTextStatus.fromValue(in.readInt());
        this.text = in.readString();
        this.isVisible = in.readByte() != 0;
    }

    @Override // android.os.Parcelable
    public void writeToParcel(Parcel parcel, int i) {
        SpeechToTextStatus speechToTextStatus = this.status;
        if (speechToTextStatus == null) {
            speechToTextStatus = SpeechToTextStatus.NOT_CONVERTED;
        }
        parcel.writeInt(speechToTextStatus.getValue());
        parcel.writeString(this.text);
        parcel.writeByte(this.isVisible ? (byte) 1 : (byte) 0);
    }

    public SpeechToTextStatus getStatus() {
        return this.status;
    }

    public void setStatus(SpeechToTextStatus status) {
        this.status = status;
    }

    public String getText() {
        return this.text;
    }

    public void setText(String text) {
        this.text = text;
    }

    public boolean isVisible() {
        return this.isVisible;
    }

    public void setVisible(boolean visible) {
        this.isVisible = visible;
    }

    public String toString() {
        return "SoundToTextInfo{status=" + this.status + ", text='" + this.text + "', visible=" + this.isVisible + '}';
    }

    public enum SpeechToTextStatus {
        NOT_CONVERTED(0),
        CONVERTING(1),
        SUCCESS(2),
        FAILED(3);

        private final int value;

        SpeechToTextStatus(int value) {
            this.value = value;
        }

        public int getValue() {
            return this.value;
        }

        public static SpeechToTextStatus fromValue(int value) {
            for (SpeechToTextStatus speechToTextStatus : values()) {
                if (speechToTextStatus.value == value) {
                    return speechToTextStatus;
                }
            }
            return NOT_CONVERTED;
        }
    }
}
