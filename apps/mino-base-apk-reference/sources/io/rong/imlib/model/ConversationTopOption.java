package io.rong.imlib.model;

import android.os.Parcel;
import android.os.Parcelable;

/* loaded from: classes3.dex */
public class ConversationTopOption implements Parcelable {
    public static final Parcelable.Creator<ConversationTopOption> CREATOR = new Parcelable.Creator<ConversationTopOption>() { // from class: io.rong.imlib.model.ConversationTopOption.1
        /* JADX WARN: Can't rename method to resolve collision */
        @Override // android.os.Parcelable.Creator
        public ConversationTopOption createFromParcel(Parcel in) {
            return new ConversationTopOption(in);
        }

        /* JADX WARN: Can't rename method to resolve collision */
        @Override // android.os.Parcelable.Creator
        public ConversationTopOption[] newArray(int size) {
            return new ConversationTopOption[size];
        }
    };
    private boolean needCreateConversation;
    private boolean needUpdateTime;

    @Override // android.os.Parcelable
    public int describeContents() {
        return 0;
    }

    public ConversationTopOption(boolean needUpdateTime, boolean needCreateConversation) {
        this.needUpdateTime = needUpdateTime;
        this.needCreateConversation = needCreateConversation;
    }

    protected ConversationTopOption(Parcel in) {
        this.needUpdateTime = in.readByte() != 0;
        this.needCreateConversation = in.readByte() != 0;
    }

    @Override // android.os.Parcelable
    public void writeToParcel(Parcel parcel, int i) {
        parcel.writeByte(this.needUpdateTime ? (byte) 1 : (byte) 0);
        parcel.writeByte(this.needCreateConversation ? (byte) 1 : (byte) 0);
    }

    public boolean isNeedUpdateTime() {
        return this.needUpdateTime;
    }

    public void setNeedUpdateTime(boolean needUpdateTime) {
        this.needUpdateTime = needUpdateTime;
    }

    public boolean isNeedCreateConversation() {
        return this.needCreateConversation;
    }

    public void setNeedCreateConversation(boolean needCreateConversation) {
        this.needCreateConversation = needCreateConversation;
    }

    public String toString() {
        return "ConversationTopOption{needUpdateTime=" + this.needUpdateTime + ", needCreateConversation=" + this.needCreateConversation + '}';
    }
}
