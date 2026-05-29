package io.rong.imlib.model;

import android.net.Uri;
import android.os.Parcel;
import android.os.Parcelable;
import io.rong.common.ParcelUtils;

/* loaded from: classes3.dex */
public class Group implements Parcelable {
    public static final Parcelable.Creator<Group> CREATOR = new Parcelable.Creator<Group>() { // from class: io.rong.imlib.model.Group.1
        /* JADX WARN: Can't rename method to resolve collision */
        @Override // android.os.Parcelable.Creator
        public Group createFromParcel(Parcel source) {
            return new Group(source);
        }

        /* JADX WARN: Can't rename method to resolve collision */
        @Override // android.os.Parcelable.Creator
        public Group[] newArray(int size) {
            return new Group[size];
        }
    };
    private String extra;
    private String id;
    private String name;
    private Uri portraitUri;

    @Override // android.os.Parcelable
    public int describeContents() {
        return 0;
    }

    public Group(Parcel in) {
        this(ParcelUtils.readFromParcel(in), ParcelUtils.readFromParcel(in), (Uri) ParcelUtils.readFromParcel(in, Uri.class), ParcelUtils.readFromParcel(in));
    }

    public Group(String id, String name, Uri portraitUri) {
        this.id = id == null ? "" : id;
        this.name = name;
        this.portraitUri = portraitUri;
    }

    public Group(String id, String name, Uri portraitUri, String extra) {
        this.id = id == null ? "" : id;
        this.name = name;
        this.portraitUri = portraitUri;
        this.extra = extra;
    }

    public String getId() {
        return this.id;
    }

    public void setId(String id) {
        this.id = id;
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

    @Override // android.os.Parcelable
    public void writeToParcel(Parcel dest, int flags) {
        ParcelUtils.writeToParcel(dest, getId());
        ParcelUtils.writeToParcel(dest, getName());
        ParcelUtils.writeToParcel(dest, getPortraitUri());
        ParcelUtils.writeToParcel(dest, getExtra());
    }
}
