package io.rong.imlib.model;

import android.os.Parcel;
import android.os.Parcelable;
import androidx.media3.extractor.text.ttml.TtmlNode;
import io.rong.imlib.MD5;

/* loaded from: classes3.dex */
public class TranslateTextParam implements Parcelable {
    public static final Parcelable.Creator<TranslateTextParam> CREATOR = new Parcelable.Creator<TranslateTextParam>() { // from class: io.rong.imlib.model.TranslateTextParam.1
        /* JADX WARN: Can't rename method to resolve collision */
        @Override // android.os.Parcelable.Creator
        public TranslateTextParam createFromParcel(Parcel in) {
            return new TranslateTextParam(in);
        }

        /* JADX WARN: Can't rename method to resolve collision */
        @Override // android.os.Parcelable.Creator
        public TranslateTextParam[] newArray(int size) {
            return new TranslateTextParam[size];
        }
    };
    private String sourceLanguage;
    private String targetLanguage;
    private String text;

    @Override // android.os.Parcelable
    public int describeContents() {
        return 0;
    }

    public TranslateTextParam() {
        this.sourceLanguage = TtmlNode.TEXT_EMPHASIS_AUTO;
    }

    public TranslateTextParam(String text) {
        this.sourceLanguage = TtmlNode.TEXT_EMPHASIS_AUTO;
        this.text = text;
    }

    public TranslateTextParam(String text, String sourceLanguage, String targetLanguage) {
        this.text = text;
        this.sourceLanguage = sourceLanguage;
        this.targetLanguage = targetLanguage;
    }

    protected TranslateTextParam(Parcel in) {
        this.sourceLanguage = TtmlNode.TEXT_EMPHASIS_AUTO;
        this.text = in.readString();
        this.sourceLanguage = in.readString();
        this.targetLanguage = in.readString();
    }

    @Override // android.os.Parcelable
    public void writeToParcel(Parcel dest, int flags) {
        dest.writeString(this.text);
        dest.writeString(this.sourceLanguage);
        dest.writeString(this.targetLanguage);
    }

    public final String getIdentifier() {
        String str = this.text;
        return str != null ? MD5.encrypt(str) : "";
    }

    public String getText() {
        return this.text;
    }

    public void setText(String text) {
        this.text = text;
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
        return "TranslateTextParam{text='" + this.text + "', sourceLanguage='" + this.sourceLanguage + "', targetLanguage='" + this.targetLanguage + "'}";
    }
}
