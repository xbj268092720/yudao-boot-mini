package io.rong.imlib.model;

import android.os.Parcel;
import android.os.Parcelable;
import io.rong.common.ParcelUtils;

/* loaded from: classes3.dex */
public class FriendRelationInfo implements Parcelable {
    public static final Parcelable.Creator<FriendRelationInfo> CREATOR = new Parcelable.Creator<FriendRelationInfo>() { // from class: io.rong.imlib.model.FriendRelationInfo.1
        /* JADX WARN: Can't rename method to resolve collision */
        @Override // android.os.Parcelable.Creator
        public FriendRelationInfo createFromParcel(Parcel source) {
            return new FriendRelationInfo(source);
        }

        /* JADX WARN: Can't rename method to resolve collision */
        @Override // android.os.Parcelable.Creator
        public FriendRelationInfo[] newArray(int size) {
            return new FriendRelationInfo[size];
        }
    };
    private FriendRelationType relationType;
    private String userId;

    @Override // android.os.Parcelable
    public int describeContents() {
        return 0;
    }

    public FriendRelationInfo() {
    }

    public String getUserId() {
        return this.userId;
    }

    public void setUserId(String userId) {
        this.userId = userId;
    }

    public FriendRelationType getRelationType() {
        return this.relationType;
    }

    public void setRelationType(FriendRelationType relationType) {
        this.relationType = relationType;
    }

    public FriendRelationInfo(Parcel in) {
        setUserId(ParcelUtils.readFromParcel(in));
        setRelationType(FriendRelationType.ordinalOf(ParcelUtils.readIntFromParcel(in).intValue()));
    }

    @Override // android.os.Parcelable
    public void writeToParcel(Parcel dest, int flags) {
        ParcelUtils.writeToParcel(dest, getUserId());
        FriendRelationType friendRelationType = this.relationType;
        ParcelUtils.writeToParcel(dest, Integer.valueOf(friendRelationType != null ? friendRelationType.ordinal() : -1));
    }
}
