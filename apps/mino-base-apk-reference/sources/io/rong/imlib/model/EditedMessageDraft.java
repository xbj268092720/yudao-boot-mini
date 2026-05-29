package io.rong.imlib.model;

import android.os.Parcel;
import android.os.Parcelable;

/* loaded from: classes3.dex */
public class EditedMessageDraft implements Parcelable {
    public static final Parcelable.Creator<EditedMessageDraft> CREATOR = new Parcelable.Creator<EditedMessageDraft>() { // from class: io.rong.imlib.model.EditedMessageDraft.1
        /* JADX WARN: Can't rename method to resolve collision */
        @Override // android.os.Parcelable.Creator
        public EditedMessageDraft createFromParcel(Parcel in) {
            return new EditedMessageDraft(in);
        }

        /* JADX WARN: Can't rename method to resolve collision */
        @Override // android.os.Parcelable.Creator
        public EditedMessageDraft[] newArray(int size) {
            return new EditedMessageDraft[size];
        }
    };
    private String content;
    private String messageUId;

    @Override // android.os.Parcelable
    public int describeContents() {
        return 0;
    }

    public EditedMessageDraft() {
    }

    public EditedMessageDraft(String messageUId, String content) {
        this.messageUId = messageUId;
        this.content = content;
    }

    protected EditedMessageDraft(Parcel in) {
        this.messageUId = in.readString();
        this.content = in.readString();
    }

    public String getMessageUId() {
        return this.messageUId;
    }

    public void setMessageUId(String messageUId) {
        this.messageUId = messageUId;
    }

    public String getContent() {
        return this.content;
    }

    public void setContent(String content) {
        this.content = content;
    }

    @Override // android.os.Parcelable
    public void writeToParcel(Parcel dest, int flags) {
        dest.writeString(this.messageUId);
        dest.writeString(this.content);
    }

    public String toString() {
        return "EditedMessageDraft{messageUId='" + this.messageUId + "', content='" + this.content + "'}";
    }
}
