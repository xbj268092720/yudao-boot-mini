package io.rong.imlib.cs.model;

import android.os.Parcel;
import android.os.Parcelable;
import io.rong.common.ParcelUtils;

/* loaded from: classes2.dex */
public class CSGroupItem implements Parcelable {
    public static final Parcelable.Creator<CSGroupItem> CREATOR = new Parcelable.Creator<CSGroupItem>() { // from class: io.rong.imlib.cs.model.CSGroupItem.1
        /* JADX WARN: Can't rename method to resolve collision */
        @Override // android.os.Parcelable.Creator
        public CSGroupItem createFromParcel(Parcel source) {
            return new CSGroupItem(source);
        }

        /* JADX WARN: Can't rename method to resolve collision */
        @Override // android.os.Parcelable.Creator
        public CSGroupItem[] newArray(int size) {
            return new CSGroupItem[size];
        }
    };
    private String id;
    private String name;
    private boolean online;

    @Override // android.os.Parcelable
    public int describeContents() {
        return 0;
    }

    public CSGroupItem(String id, String name, boolean online) {
        this.id = id;
        this.name = name;
        this.online = online;
    }

    private CSGroupItem(Parcel in) {
        this.id = ParcelUtils.readFromParcel(in);
        this.name = ParcelUtils.readFromParcel(in);
        this.online = ParcelUtils.readIntFromParcel(in).intValue() == 1;
    }

    public String getId() {
        return this.id;
    }

    public String getName() {
        return this.name;
    }

    public boolean getOnline() {
        return this.online;
    }

    @Override // android.os.Parcelable
    public void writeToParcel(Parcel parcel, int i) {
        ParcelUtils.writeToParcel(parcel, this.id);
        ParcelUtils.writeToParcel(parcel, this.name);
        ParcelUtils.writeToParcel(parcel, Integer.valueOf(this.online ? 1 : 0));
    }
}
