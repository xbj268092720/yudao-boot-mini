package io.rong.imlib.model;

import android.os.Parcel;
import android.os.Parcelable;
import io.rong.common.ParcelUtils;

/* loaded from: classes3.dex */
public class GroupMessageDeliverUser implements Parcelable {
    public static final Parcelable.Creator<GroupMessageDeliverUser> CREATOR = new Parcelable.Creator<GroupMessageDeliverUser>() { // from class: io.rong.imlib.model.GroupMessageDeliverUser.1
        /* JADX WARN: Can't rename method to resolve collision */
        @Override // android.os.Parcelable.Creator
        public GroupMessageDeliverUser createFromParcel(Parcel source) {
            return new GroupMessageDeliverUser(source);
        }

        /* JADX WARN: Can't rename method to resolve collision */
        @Override // android.os.Parcelable.Creator
        public GroupMessageDeliverUser[] newArray(int size) {
            return new GroupMessageDeliverUser[size];
        }
    };
    private long deliverTime;
    private String userId;

    @Override // android.os.Parcelable
    public int describeContents() {
        return 0;
    }

    public GroupMessageDeliverUser(Parcel source) {
        setUserId(ParcelUtils.readFromParcel(source));
        setDeliverTime(ParcelUtils.readLongFromParcel(source).longValue());
    }

    public GroupMessageDeliverUser() {
    }

    @Override // android.os.Parcelable
    public void writeToParcel(Parcel dest, int flags) {
        ParcelUtils.writeToParcel(dest, getUserId());
        ParcelUtils.writeToParcel(dest, Long.valueOf(getDeliverTime()));
    }

    public String getUserId() {
        return this.userId;
    }

    public void setUserId(String userId) {
        this.userId = userId;
    }

    public long getDeliverTime() {
        return this.deliverTime;
    }

    public void setDeliverTime(long deliverTime) {
        this.deliverTime = deliverTime;
    }
}
