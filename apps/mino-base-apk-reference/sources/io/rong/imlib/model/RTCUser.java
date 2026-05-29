package io.rong.imlib.model;

import android.os.Parcel;
import android.os.Parcelable;
import java.util.HashMap;

/* loaded from: classes3.dex */
public class RTCUser implements Parcelable {
    public static final Parcelable.Creator<RTCUser> CREATOR = new Parcelable.Creator<RTCUser>() { // from class: io.rong.imlib.model.RTCUser.1
        /* JADX WARN: Can't rename method to resolve collision */
        @Override // android.os.Parcelable.Creator
        public RTCUser createFromParcel(Parcel source) {
            return new RTCUser(source);
        }

        /* JADX WARN: Can't rename method to resolve collision */
        @Override // android.os.Parcelable.Creator
        public RTCUser[] newArray(int size) {
            return new RTCUser[size];
        }
    };
    private HashMap<String, String> data;
    private String uid;

    @Override // android.os.Parcelable
    public int describeContents() {
        return 0;
    }

    public String getUid() {
        return this.uid;
    }

    public HashMap<String, String> getData() {
        return this.data;
    }

    public void setUid(String uid) {
        this.uid = uid;
    }

    public void setData(HashMap<String, String> data) {
        this.data = data;
    }

    @Override // android.os.Parcelable
    public void writeToParcel(Parcel dest, int flags) {
        dest.writeString(this.uid);
        dest.writeSerializable(this.data);
    }

    public RTCUser() {
    }

    protected RTCUser(Parcel in) {
        this.uid = in.readString();
        this.data = (HashMap) in.readSerializable();
    }
}
