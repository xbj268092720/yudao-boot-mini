package io.rong.imlib.model;

import android.os.Parcel;
import android.os.Parcelable;
import android.text.TextUtils;
import io.rong.common.ParcelUtils;
import io.rong.common.rlog.RLog;

/* loaded from: classes3.dex */
public class RemoteModelWrap implements Parcelable {
    public static final Parcelable.Creator<RemoteModelWrap> CREATOR = new Parcelable.Creator<RemoteModelWrap>() { // from class: io.rong.imlib.model.RemoteModelWrap.1
        /* JADX WARN: Can't rename method to resolve collision */
        @Override // android.os.Parcelable.Creator
        public RemoteModelWrap createFromParcel(Parcel source) {
            return new RemoteModelWrap(source);
        }

        /* JADX WARN: Can't rename method to resolve collision */
        @Override // android.os.Parcelable.Creator
        public RemoteModelWrap[] newArray(int size) {
            return new RemoteModelWrap[size];
        }
    };
    private static final String TAG = "RemoteModelWrap";
    Parcelable model;
    String stringData;

    @Override // android.os.Parcelable
    public int describeContents() {
        return 0;
    }

    public RemoteModelWrap() {
    }

    public RemoteModelWrap(Parcelable t) {
        this.model = t;
    }

    public RemoteModelWrap(String stringData) {
        this.stringData = stringData;
    }

    public RemoteModelWrap(Parcel in) throws ClassNotFoundException {
        Class<?> cls;
        String fromParcel = ParcelUtils.readFromParcel(in);
        if (fromParcel != null) {
            if (TextUtils.equals(fromParcel, String.class.getName())) {
                this.stringData = ParcelUtils.readFromParcel(in);
                return;
            }
            try {
                cls = Class.forName(fromParcel);
            } catch (ClassNotFoundException e) {
                RLog.e(TAG, "RemoteModelWrap constructor", e);
                cls = null;
            }
            if (cls != null) {
                this.model = ParcelUtils.readFromParcel(in, cls);
            }
        }
    }

    public <T extends Parcelable> T getContent() {
        return (T) this.model;
    }

    public String getStringData() {
        return this.stringData;
    }

    @Override // android.os.Parcelable
    public void writeToParcel(Parcel dest, int flags) {
        Parcelable parcelable = this.model;
        if (parcelable != null) {
            ParcelUtils.writeToParcel(dest, parcelable.getClass().getName());
            ParcelUtils.writeToParcel(dest, this.model);
        }
        if (this.stringData != null) {
            ParcelUtils.writeToParcel(dest, String.class.getName());
            ParcelUtils.writeToParcel(dest, this.stringData);
        }
    }
}
