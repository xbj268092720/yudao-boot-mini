package io.rong.imlib.model;

import android.os.Parcel;
import android.os.Parcelable;
import io.rong.common.ParcelUtils;

/* loaded from: classes3.dex */
public class DataManagementInfo implements Parcelable {
    public static final Parcelable.Creator<DataManagementInfo> CREATOR = new Parcelable.Creator<DataManagementInfo>() { // from class: io.rong.imlib.model.DataManagementInfo.1
        /* JADX WARN: Can't rename method to resolve collision */
        @Override // android.os.Parcelable.Creator
        public DataManagementInfo createFromParcel(Parcel in) {
            return new DataManagementInfo(in);
        }

        /* JADX WARN: Can't rename method to resolve collision */
        @Override // android.os.Parcelable.Creator
        public DataManagementInfo[] newArray(int size) {
            return new DataManagementInfo[size];
        }
    };
    private String name;
    private String portraitUri;

    @Override // android.os.Parcelable
    public int describeContents() {
        return 0;
    }

    public DataManagementInfo() {
    }

    public String getName() {
        return this.name;
    }

    public void setName(String name) {
        this.name = name;
    }

    public String getPortraitUri() {
        return this.portraitUri;
    }

    public void setPortraitUri(String portraitUri) {
        this.portraitUri = portraitUri;
    }

    protected DataManagementInfo(Parcel in) {
        this.name = ParcelUtils.readFromParcel(in);
        this.portraitUri = ParcelUtils.readFromParcel(in);
    }

    @Override // android.os.Parcelable
    public void writeToParcel(Parcel dest, int flags) {
        ParcelUtils.writeToParcel(dest, this.name);
        ParcelUtils.writeToParcel(dest, this.portraitUri);
    }
}
