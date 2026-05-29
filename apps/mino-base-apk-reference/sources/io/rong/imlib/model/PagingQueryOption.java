package io.rong.imlib.model;

import android.os.Parcel;
import android.os.Parcelable;
import io.rong.common.ParcelUtils;

/* loaded from: classes3.dex */
public class PagingQueryOption implements Parcelable {
    public static final Parcelable.Creator<PagingQueryOption> CREATOR = new Parcelable.Creator<PagingQueryOption>() { // from class: io.rong.imlib.model.PagingQueryOption.1
        /* JADX WARN: Can't rename method to resolve collision */
        @Override // android.os.Parcelable.Creator
        public PagingQueryOption createFromParcel(Parcel source) {
            return new PagingQueryOption(source);
        }

        /* JADX WARN: Can't rename method to resolve collision */
        @Override // android.os.Parcelable.Creator
        public PagingQueryOption[] newArray(int size) {
            return new PagingQueryOption[size];
        }
    };
    private int count;
    private boolean order;
    private String pageToken;

    @Override // android.os.Parcelable
    public int describeContents() {
        return 0;
    }

    public PagingQueryOption() {
        this.order = false;
    }

    public PagingQueryOption(String pageToken, int count, boolean order) {
        this.pageToken = pageToken;
        this.count = count;
        this.order = order;
    }

    public String getPageToken() {
        return this.pageToken;
    }

    public void setPageToken(String pageToken) {
        this.pageToken = pageToken;
    }

    public int getCount() {
        return this.count;
    }

    public void setCount(int count) {
        this.count = count;
    }

    public boolean isOrder() {
        return this.order;
    }

    public int getOrderValue() {
        return this.order ? 1 : 0;
    }

    public void setOrder(boolean order) {
        this.order = order;
    }

    public PagingQueryOption(Parcel in) {
        this.order = false;
        setPageToken(ParcelUtils.readFromParcel(in));
        setCount(ParcelUtils.readIntFromParcel(in).intValue());
        setOrder(ParcelUtils.readIntFromParcel(in).intValue() == 1);
    }

    @Override // android.os.Parcelable
    public void writeToParcel(Parcel parcel, int i) {
        ParcelUtils.writeToParcel(parcel, getPageToken());
        ParcelUtils.writeToParcel(parcel, Integer.valueOf(getCount()));
        ParcelUtils.writeToParcel(parcel, Integer.valueOf(isOrder() ? 1 : 0));
    }

    public String toString() {
        return "PagingQueryOption{pageToken='" + this.pageToken + "', count=" + this.count + ", order=" + this.order + '}';
    }
}
