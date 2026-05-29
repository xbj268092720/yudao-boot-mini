package io.rong.imlib.model;

import android.os.Parcel;
import android.os.Parcelable;
import io.rong.common.ParcelUtils;

/* loaded from: classes3.dex */
public class GroupMessageReader implements Parcelable {
    public static final Parcelable.Creator<GroupMessageReader> CREATOR = new Parcelable.Creator<GroupMessageReader>() { // from class: io.rong.imlib.model.GroupMessageReader.1
        /* JADX WARN: Can't rename method to resolve collision */
        @Override // android.os.Parcelable.Creator
        public GroupMessageReader createFromParcel(Parcel source) {
            return new GroupMessageReader(source);
        }

        /* JADX WARN: Can't rename method to resolve collision */
        @Override // android.os.Parcelable.Creator
        public GroupMessageReader[] newArray(int size) {
            return new GroupMessageReader[size];
        }
    };
    private long readTime;
    private String userId;

    @Override // android.os.Parcelable
    public int describeContents() {
        return 0;
    }

    public GroupMessageReader(Parcel source) {
        setUserId(ParcelUtils.readFromParcel(source));
        setReadTime(ParcelUtils.readLongFromParcel(source).longValue());
    }

    public GroupMessageReader() {
    }

    @Override // android.os.Parcelable
    public void writeToParcel(Parcel dest, int flags) {
        ParcelUtils.writeToParcel(dest, getUserId());
        ParcelUtils.writeToParcel(dest, Long.valueOf(getReadTime()));
    }

    public String getUserId() {
        return this.userId;
    }

    public void setUserId(String userId) {
        this.userId = userId;
    }

    public long getReadTime() {
        return this.readTime;
    }

    public void setReadTime(long readTime) {
        this.readTime = readTime;
    }
}
