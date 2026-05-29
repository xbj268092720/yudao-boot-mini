package io.rong.imlib.model;

import android.os.Parcel;
import android.os.Parcelable;

/* loaded from: classes3.dex */
public class TranslateInfo implements Parcelable {
    public static final Parcelable.Creator<TranslateInfo> CREATOR = new Parcelable.Creator<TranslateInfo>() { // from class: io.rong.imlib.model.TranslateInfo.1
        /* JADX WARN: Can't rename method to resolve collision */
        @Override // android.os.Parcelable.Creator
        public TranslateInfo createFromParcel(Parcel in) {
            return new TranslateInfo(in);
        }

        /* JADX WARN: Can't rename method to resolve collision */
        @Override // android.os.Parcelable.Creator
        public TranslateInfo[] newArray(int size) {
            return new TranslateInfo[size];
        }
    };
    private TranslateStatus status;
    private String targetLanguage;
    private String translatedText;

    @Override // android.os.Parcelable
    public int describeContents() {
        return 0;
    }

    public TranslateInfo() {
    }

    protected TranslateInfo(Parcel in) {
        this.targetLanguage = in.readString();
        this.translatedText = in.readString();
        this.status = TranslateStatus.fromValue(in.readInt());
    }

    @Override // android.os.Parcelable
    public void writeToParcel(Parcel dest, int flags) {
        dest.writeString(this.targetLanguage);
        dest.writeString(this.translatedText);
        TranslateStatus translateStatus = this.status;
        if (translateStatus == null) {
            translateStatus = TranslateStatus.NONE;
        }
        dest.writeInt(translateStatus.getValue());
    }

    public String getTargetLanguage() {
        return this.targetLanguage;
    }

    public void setTargetLanguage(String targetLanguage) {
        this.targetLanguage = targetLanguage;
    }

    public String getTranslatedText() {
        return this.translatedText;
    }

    public void setTranslatedText(String translatedText) {
        this.translatedText = translatedText;
    }

    public TranslateStatus getStatus() {
        return this.status;
    }

    public void setStatus(TranslateStatus status) {
        this.status = status;
    }

    public String toString() {
        return "TranslateInfo{language='" + this.targetLanguage + "', translatedText='" + this.translatedText + "', status=" + this.status + '}';
    }

    public enum TranslateStatus {
        NONE(0),
        TRANSLATING(1),
        SUCCESS(2),
        FAILED(3);

        private final int value;

        TranslateStatus(int value) {
            this.value = value;
        }

        public int getValue() {
            return this.value;
        }

        public static TranslateStatus fromValue(int value) {
            for (TranslateStatus translateStatus : values()) {
                if (translateStatus.value == value) {
                    return translateStatus;
                }
            }
            return NONE;
        }
    }
}
