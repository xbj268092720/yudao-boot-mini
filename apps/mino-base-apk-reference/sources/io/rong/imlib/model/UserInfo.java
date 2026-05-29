package io.rong.imlib.model;

import android.net.Uri;
import android.os.Parcel;
import android.os.Parcelable;
import io.rong.common.ParcelUtils;

/* loaded from: classes3.dex */
public class UserInfo implements Parcelable {
    public static final Parcelable.Creator<UserInfo> CREATOR = new Parcelable.Creator<UserInfo>() { // from class: io.rong.imlib.model.UserInfo.1
        /* JADX WARN: Can't rename method to resolve collision */
        @Override // android.os.Parcelable.Creator
        public UserInfo createFromParcel(Parcel source) {
            return new UserInfo(source);
        }

        /* JADX WARN: Can't rename method to resolve collision */
        @Override // android.os.Parcelable.Creator
        public UserInfo[] newArray(int size) {
            return new UserInfo[size];
        }
    };
    private String alias;
    private String extra;
    private String id;
    private String name;
    private Uri portraitUri;
    private UserType userType;

    @Override // android.os.Parcelable
    public int describeContents() {
        return 0;
    }

    public UserInfo(Parcel in) {
        this.userType = UserType.NORMAL;
        this.id = ParcelUtils.readFromParcel(in);
        setName(ParcelUtils.readFromParcel(in));
        setAlias(ParcelUtils.readFromParcel(in));
        setPortraitUri((Uri) ParcelUtils.readFromParcel(in, Uri.class));
        setExtra(ParcelUtils.readFromParcel(in));
        this.userType = UserType.fromValue(in.readInt());
    }

    public UserInfo(String id, String name, Uri portraitUri) {
        this.userType = UserType.NORMAL;
        this.id = id == null ? "" : id;
        this.name = name;
        this.portraitUri = portraitUri;
    }

    public String getUserId() {
        return this.id;
    }

    @Deprecated
    public void setUserId(String userId) {
        this.id = userId;
    }

    public String getName() {
        return this.name;
    }

    public void setName(String name) {
        this.name = name;
    }

    public Uri getPortraitUri() {
        return this.portraitUri;
    }

    public void setPortraitUri(Uri uri) {
        this.portraitUri = uri;
    }

    public String getExtra() {
        return this.extra;
    }

    public void setExtra(String extra) {
        this.extra = extra;
    }

    public UserType getUserType() {
        return this.userType;
    }

    public void setUserType(UserType userType) {
        this.userType = userType;
    }

    @Override // android.os.Parcelable
    public void writeToParcel(Parcel dest, int flags) {
        ParcelUtils.writeToParcel(dest, getUserId());
        ParcelUtils.writeToParcel(dest, getName());
        ParcelUtils.writeToParcel(dest, getAlias());
        ParcelUtils.writeToParcel(dest, getPortraitUri());
        ParcelUtils.writeToParcel(dest, getExtra());
        dest.writeInt(this.userType.getValue());
    }

    public String getAlias() {
        return this.alias;
    }

    public void setAlias(String alias) {
        this.alias = alias;
    }
}
