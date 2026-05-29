package io.rong.imlib.model;

import android.os.Parcel;
import android.os.Parcelable;
import androidx.media3.extractor.text.ttml.TtmlNode;

/* loaded from: classes3.dex */
public class TranslateMessageParam implements Parcelable {
    public static final Parcelable.Creator<TranslateMessageParam> CREATOR = new Parcelable.Creator<TranslateMessageParam>() { // from class: io.rong.imlib.model.TranslateMessageParam.1
        /* JADX WARN: Can't rename method to resolve collision */
        @Override // android.os.Parcelable.Creator
        public TranslateMessageParam createFromParcel(Parcel in) {
            return new TranslateMessageParam(in);
        }

        /* JADX WARN: Can't rename method to resolve collision */
        @Override // android.os.Parcelable.Creator
        public TranslateMessageParam[] newArray(int size) {
            return new TranslateMessageParam[size];
        }
    };
    private final String messageUId;
    private String sourceLanguage;
    private String targetLanguage;

    @Override // android.os.Parcelable
    public int describeContents() {
        return 0;
    }

    public TranslateMessageParam(String messageUId) {
        this.sourceLanguage = TtmlNode.TEXT_EMPHASIS_AUTO;
        this.messageUId = messageUId;
    }

    protected TranslateMessageParam(Parcel in) {
        this.sourceLanguage = TtmlNode.TEXT_EMPHASIS_AUTO;
        this.messageUId = in.readString();
        this.sourceLanguage = in.readString();
        this.targetLanguage = in.readString();
    }

    @Override // android.os.Parcelable
    public void writeToParcel(Parcel dest, int flags) {
        dest.writeString(this.messageUId);
        dest.writeString(this.sourceLanguage);
        dest.writeString(this.targetLanguage);
    }

    public final String getIdentifier() {
        return this.messageUId;
    }

    public String getSourceLanguage() {
        return this.sourceLanguage;
    }

    public void setSourceLanguage(String sourceLanguage) {
        this.sourceLanguage = sourceLanguage;
    }

    public String getTargetLanguage() {
        return this.targetLanguage;
    }

    public void setTargetLanguage(String targetLanguage) {
        this.targetLanguage = targetLanguage;
    }

    public String toString() {
        return "TranslateMessageParam{messageUId='" + this.messageUId + "', sourceLanguage='" + this.sourceLanguage + "', targetLanguage='" + this.targetLanguage + "'}";
    }
}
