package io.rong.imlib.model;

import android.os.Parcel;
import android.os.Parcelable;
import io.rong.common.ParcelUtils;
import java.util.ArrayList;
import java.util.List;

/* loaded from: classes3.dex */
public class RongListWrap implements Parcelable {
    public static final Parcelable.Creator<RongListWrap> CREATOR = new Parcelable.Creator<RongListWrap>() { // from class: io.rong.imlib.model.RongListWrap.1
        /* JADX WARN: Can't rename method to resolve collision */
        @Override // android.os.Parcelable.Creator
        public RongListWrap createFromParcel(Parcel source) {
            return new RongListWrap(source);
        }

        /* JADX WARN: Can't rename method to resolve collision */
        @Override // android.os.Parcelable.Creator
        public RongListWrap[] newArray(int size) {
            return new RongListWrap[size];
        }
    };
    public static Class mClass;
    private List mList;

    @Override // android.os.Parcelable
    public int describeContents() {
        return 0;
    }

    public RongListWrap() {
        this.mList = new ArrayList();
    }

    public static RongListWrap obtain(List list, Class cls) {
        return new RongListWrap(list, cls);
    }

    public RongListWrap(List list, Class cls) {
        new ArrayList();
        this.mList = list;
        mClass = cls;
    }

    public RongListWrap(Parcel in) {
        this.mList = new ArrayList();
        this.mList = ParcelUtils.readListFromParcel(in, Message.class);
    }

    @Override // android.os.Parcelable
    public void writeToParcel(Parcel dest, int flags) {
        ParcelUtils.writeListToParcel(dest, this.mList);
    }

    public List getList() {
        return this.mList;
    }

    public void setList(List list) {
        this.mList = list;
    }
}
