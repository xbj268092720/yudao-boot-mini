package io.rong.imlib.model;

import android.os.Parcel;
import android.os.Parcelable;
import android.text.TextUtils;

/* loaded from: classes3.dex */
public class RCIMProxy implements Parcelable {
    public static final Parcelable.Creator<RCIMProxy> CREATOR = new Parcelable.Creator<RCIMProxy>() { // from class: io.rong.imlib.model.RCIMProxy.1
        /* JADX WARN: Can't rename method to resolve collision */
        @Override // android.os.Parcelable.Creator
        public RCIMProxy createFromParcel(Parcel source) {
            return new RCIMProxy(source);
        }

        /* JADX WARN: Can't rename method to resolve collision */
        @Override // android.os.Parcelable.Creator
        public RCIMProxy[] newArray(int size) {
            return new RCIMProxy[size];
        }
    };
    private String host;
    private String password;
    private int port;
    private String userName;

    @Override // android.os.Parcelable
    public int describeContents() {
        return 0;
    }

    public RCIMProxy(String host, int port) {
        this.host = host;
        this.port = port;
    }

    public RCIMProxy(String host, int port, String userName, String password) {
        this.host = host;
        this.port = port;
        this.userName = userName;
        this.password = password;
    }

    public String getHost() {
        return this.host;
    }

    public int getPort() {
        return this.port;
    }

    public String getUserName() {
        return this.userName;
    }

    public String getPassword() {
        return this.password;
    }

    public boolean isValid() {
        return (TextUtils.isEmpty(this.host) || TextUtils.isEmpty(this.host.trim()) || this.port <= 0) ? false : true;
    }

    @Override // android.os.Parcelable
    public void writeToParcel(Parcel dest, int flags) {
        dest.writeString(this.host);
        dest.writeInt(this.port);
        dest.writeString(this.userName);
        dest.writeString(this.password);
    }

    public void readFromParcel(Parcel source) {
        this.host = source.readString();
        this.port = source.readInt();
        this.userName = source.readString();
        this.password = source.readString();
    }

    protected RCIMProxy(Parcel in) {
        this.port = -1;
        this.host = in.readString();
        this.port = in.readInt();
        this.userName = in.readString();
        this.password = in.readString();
    }
}
