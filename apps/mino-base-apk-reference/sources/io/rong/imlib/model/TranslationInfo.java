package io.rong.imlib.model;

import android.os.Parcel;
import android.os.Parcelable;

/* loaded from: classes3.dex */
public class TranslationInfo implements Parcelable {
    public static final Parcelable.Creator<TranslationInfo> CREATOR = new Parcelable.Creator<TranslationInfo>() { // from class: io.rong.imlib.model.TranslationInfo.1
        /* JADX WARN: Can't rename method to resolve collision */
        @Override // android.os.Parcelable.Creator
        public TranslationInfo createFromParcel(Parcel source) {
            return new TranslationInfo(source);
        }

        /* JADX WARN: Can't rename method to resolve collision */
        @Override // android.os.Parcelable.Creator
        public TranslationInfo[] newArray(int size) {
            return new TranslationInfo[size];
        }
    };
    int messageId;
    String targetLanguage;
    String text;

    @Override // android.os.Parcelable
    public int describeContents() {
        return 0;
    }

    public int getMessageId() {
        return this.messageId;
    }

    public void setMessageId(int messageId) {
        this.messageId = messageId;
    }

    public String getText() {
        return this.text;
    }

    public void setText(String text) {
        this.text = text;
    }

    public String getTargetLanguage() {
        return this.targetLanguage;
    }

    public void setTargetLanguage(String targetLanguage) {
        this.targetLanguage = targetLanguage;
    }

    @Override // android.os.Parcelable
    public void writeToParcel(Parcel dest, int flags) {
        dest.writeInt(this.messageId);
        dest.writeString(this.text);
        dest.writeString(this.targetLanguage);
    }

    public void readFromParcel(Parcel source) {
        this.messageId = source.readInt();
        this.text = source.readString();
        this.targetLanguage = source.readString();
    }

    public TranslationInfo() {
    }

    protected TranslationInfo(Parcel in) {
        this.messageId = in.readInt();
        this.text = in.readString();
        this.targetLanguage = in.readString();
    }
}
