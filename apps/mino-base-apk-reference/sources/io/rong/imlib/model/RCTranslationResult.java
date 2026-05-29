package io.rong.imlib.model;

import android.os.Parcel;
import android.os.Parcelable;

/* loaded from: classes3.dex */
public class RCTranslationResult implements Parcelable {
    public static final Parcelable.Creator<RCTranslationResult> CREATOR = new Parcelable.Creator<RCTranslationResult>() { // from class: io.rong.imlib.model.RCTranslationResult.1
        /* JADX WARN: Can't rename method to resolve collision */
        @Override // android.os.Parcelable.Creator
        public RCTranslationResult createFromParcel(Parcel source) {
            return new RCTranslationResult(source);
        }

        /* JADX WARN: Can't rename method to resolve collision */
        @Override // android.os.Parcelable.Creator
        public RCTranslationResult[] newArray(int size) {
            return new RCTranslationResult[size];
        }
    };
    private int messageId;
    private String srcLanguage;
    private String srcText;
    private String targetLanguage;
    private String translatedText;

    @Override // android.os.Parcelable
    public int describeContents() {
        return 0;
    }

    public RCTranslationResult(int messageId, String srcText, String translatedText, String srcLanguage, String targetLanguage) {
        this.messageId = messageId;
        this.srcText = srcText;
        this.translatedText = translatedText;
        this.srcLanguage = srcLanguage;
        this.targetLanguage = targetLanguage;
    }

    public int getMessageId() {
        return this.messageId;
    }

    public String getSrcText() {
        return this.srcText;
    }

    public String getTranslatedText() {
        return this.translatedText;
    }

    public String getSrcLanguage() {
        return this.srcLanguage;
    }

    public String getTargetLanguage() {
        return this.targetLanguage;
    }

    @Override // android.os.Parcelable
    public void writeToParcel(Parcel dest, int flags) {
        dest.writeInt(this.messageId);
        dest.writeString(this.srcText);
        dest.writeString(this.translatedText);
        dest.writeString(this.srcLanguage);
        dest.writeString(this.targetLanguage);
    }

    public void readFromParcel(Parcel source) {
        this.messageId = source.readInt();
        this.srcText = source.readString();
        this.translatedText = source.readString();
        this.srcLanguage = source.readString();
        this.targetLanguage = source.readString();
    }

    public RCTranslationResult() {
    }

    protected RCTranslationResult(Parcel in) {
        this.messageId = in.readInt();
        this.srcText = in.readString();
        this.translatedText = in.readString();
        this.srcLanguage = in.readString();
        this.targetLanguage = in.readString();
    }
}
