package io.rong.imlib.publicservice.model;

import android.os.Parcel;
import android.os.Parcelable;
import io.rong.common.ParcelUtils;
import java.util.ArrayList;

/* loaded from: classes3.dex */
public class PublicServiceProfileList implements Parcelable {
    public static final Parcelable.Creator<PublicServiceProfileList> CREATOR = new Parcelable.Creator<PublicServiceProfileList>() { // from class: io.rong.imlib.publicservice.model.PublicServiceProfileList.1
        /* JADX WARN: Can't rename method to resolve collision */
        @Override // android.os.Parcelable.Creator
        public PublicServiceProfileList createFromParcel(Parcel source) {
            return new PublicServiceProfileList(source);
        }

        /* JADX WARN: Can't rename method to resolve collision */
        @Override // android.os.Parcelable.Creator
        public PublicServiceProfileList[] newArray(int size) {
            return new PublicServiceProfileList[size];
        }
    };
    private ArrayList<PublicServiceProfile> mList;

    @Override // android.os.Parcelable
    public int describeContents() {
        return 0;
    }

    public PublicServiceProfileList() {
    }

    public PublicServiceProfileList(ArrayList<PublicServiceProfile> list) {
        this.mList = list;
    }

    public PublicServiceProfileList(Parcel in) {
        this.mList = ParcelUtils.readListFromParcel(in, PublicServiceProfile.class);
    }

    @Override // android.os.Parcelable
    public void writeToParcel(Parcel dest, int flags) {
        ParcelUtils.writeListToParcel(dest, this.mList);
    }

    public ArrayList<PublicServiceProfile> getPublicServiceData() {
        return this.mList;
    }
}
