package io.rong.imlib.model;

import android.os.Parcel;
import android.os.Parcelable;

/* loaded from: classes3.dex */
public class ConversationTagInfo implements Parcelable {
    public static final Parcelable.Creator<ConversationTagInfo> CREATOR = new Parcelable.Creator<ConversationTagInfo>() { // from class: io.rong.imlib.model.ConversationTagInfo.1
        /* JADX WARN: Can't rename method to resolve collision */
        @Override // android.os.Parcelable.Creator
        public ConversationTagInfo createFromParcel(Parcel in) {
            return new ConversationTagInfo(in);
        }

        /* JADX WARN: Can't rename method to resolve collision */
        @Override // android.os.Parcelable.Creator
        public ConversationTagInfo[] newArray(int size) {
            return new ConversationTagInfo[size];
        }
    };
    private boolean isTop;
    private TagInfo tagInfo;

    @Override // android.os.Parcelable
    public int describeContents() {
        return 0;
    }

    public ConversationTagInfo() {
    }

    public ConversationTagInfo(TagInfo tagInfo, boolean isTop) {
        this.tagInfo = tagInfo;
        this.isTop = isTop;
    }

    protected ConversationTagInfo(Parcel in) {
        this.tagInfo = (TagInfo) in.readParcelable(TagInfo.class.getClassLoader());
        this.isTop = in.readByte() != 0;
    }

    public TagInfo getTagInfo() {
        return this.tagInfo;
    }

    public void setTagInfo(TagInfo tagInfo) {
        this.tagInfo = tagInfo;
    }

    public boolean isTop() {
        return this.isTop;
    }

    public void setTop(boolean top) {
        this.isTop = top;
    }

    @Override // android.os.Parcelable
    public void writeToParcel(Parcel parcel, int i) {
        parcel.writeParcelable(this.tagInfo, i);
        parcel.writeByte(this.isTop ? (byte) 1 : (byte) 0);
    }
}
