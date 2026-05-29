package io.rong.imlib.model;

import android.os.Parcel;
import android.os.Parcelable;
import io.rong.common.ParcelUtils;
import java.util.List;

/* loaded from: classes3.dex */
public class PagingQueryResult<T> implements Parcelable {
    public static final Parcelable.Creator<PagingQueryResult> CREATOR = new Parcelable.Creator<PagingQueryResult>() { // from class: io.rong.imlib.model.PagingQueryResult.1
        /* JADX WARN: Can't rename method to resolve collision */
        @Override // android.os.Parcelable.Creator
        public PagingQueryResult createFromParcel(Parcel source) {
            return new PagingQueryResult(source);
        }

        /* JADX WARN: Can't rename method to resolve collision */
        @Override // android.os.Parcelable.Creator
        public PagingQueryResult[] newArray(int size) {
            return new PagingQueryResult[size];
        }
    };
    private List<T> data;
    private String pageToken;
    private int totalCount;

    @Override // android.os.Parcelable
    public int describeContents() {
        return 0;
    }

    public PagingQueryResult() {
    }

    public PagingQueryResult(String pageToken, int totalCount, List<T> data) {
        this.pageToken = pageToken;
        this.totalCount = totalCount;
        this.data = data;
    }

    public String getPageToken() {
        return this.pageToken;
    }

    public void setPageToken(String pageToken) {
        this.pageToken = pageToken;
    }

    public int getTotalCount() {
        return this.totalCount;
    }

    public void setTotalCount(int totalCount) {
        this.totalCount = totalCount;
    }

    public List<T> getData() {
        return this.data;
    }

    public void setData(List<T> data) {
        this.data = data;
    }

    public PagingQueryResult(Parcel in) throws ClassNotFoundException {
        Class<?> cls;
        setPageToken(ParcelUtils.readFromParcel(in));
        setTotalCount(ParcelUtils.readIntFromParcel(in).intValue());
        String fromParcel = ParcelUtils.readFromParcel(in);
        if (fromParcel != null) {
            try {
                cls = Class.forName(fromParcel);
            } catch (ClassNotFoundException unused) {
                cls = null;
            }
            if (cls != null) {
                in.readList(this.data, cls.getClassLoader());
            }
        }
    }

    @Override // android.os.Parcelable
    public void writeToParcel(Parcel dest, int flags) {
        ParcelUtils.writeToParcel(dest, getPageToken());
        ParcelUtils.writeToParcel(dest, Integer.valueOf(getTotalCount()));
        List<T> list = this.data;
        if (list == null || list.isEmpty()) {
            return;
        }
        ParcelUtils.writeToParcel(dest, this.data.get(0).getClass().getName());
        ParcelUtils.writeListToParcel(dest, getData());
    }
}
