package io.rong.imlib.model;

import android.os.Parcel;
import android.os.Parcelable;

/* loaded from: classes3.dex */
public class TagInfo implements Parcelable {
    public static final Parcelable.Creator<TagInfo> CREATOR = new Parcelable.Creator<TagInfo>() { // from class: io.rong.imlib.model.TagInfo.1
        /* JADX WARN: Can't rename method to resolve collision */
        @Override // android.os.Parcelable.Creator
        public TagInfo createFromParcel(Parcel in) {
            return new TagInfo(in);
        }

        /* JADX WARN: Can't rename method to resolve collision */
        @Override // android.os.Parcelable.Creator
        public TagInfo[] newArray(int size) {
            return new TagInfo[size];
        }
    };
    private int count;
    private String tagId;
    private String tagName;
    private long timestamp;

    @Override // android.os.Parcelable
    public int describeContents() {
        return 0;
    }

    public TagInfo() {
    }

    public TagInfo(String tagId, String tagName) {
        this.tagId = tagId;
        this.tagName = tagName;
    }

    public TagInfo(String tagId, String tagName, int count, long timestamp) {
        this.tagId = tagId;
        this.tagName = tagName;
        this.count = count;
        this.timestamp = timestamp;
    }

    protected TagInfo(Parcel in) {
        this.tagId = in.readString();
        this.tagName = in.readString();
        this.count = in.readInt();
        this.timestamp = in.readLong();
    }

    @Override // android.os.Parcelable
    public void writeToParcel(Parcel dest, int flags) {
        dest.writeString(this.tagId);
        dest.writeString(this.tagName);
        dest.writeInt(this.count);
        dest.writeLong(this.timestamp);
    }

    public String getTagId() {
        return this.tagId;
    }

    public void setTagId(String tagId) {
        this.tagId = tagId;
    }

    public String getTagName() {
        return this.tagName;
    }

    public void setTagName(String tagName) {
        this.tagName = tagName;
    }

    public int getCount() {
        return this.count;
    }

    public void setCount(int count) {
        this.count = count;
    }

    public long getTimestamp() {
        return this.timestamp;
    }

    public void setTimestamp(long timestamp) {
        this.timestamp = timestamp;
    }
}
