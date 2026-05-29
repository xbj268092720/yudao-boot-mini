package io.rong.imlib.model;

import android.os.Parcel;
import android.os.Parcelable;
import io.rong.common.ParcelUtils;
import java.util.HashMap;
import java.util.Map;

/* loaded from: classes3.dex */
public class ConnectOption implements Parcelable {
    public static final Parcelable.Creator<ConnectOption> CREATOR = new Parcelable.Creator<ConnectOption>() { // from class: io.rong.imlib.model.ConnectOption.1
        /* JADX WARN: Can't rename method to resolve collision */
        @Override // android.os.Parcelable.Creator
        public ConnectOption createFromParcel(Parcel in) {
            return new ConnectOption(in);
        }

        /* JADX WARN: Can't rename method to resolve collision */
        @Override // android.os.Parcelable.Creator
        public ConnectOption[] newArray(int size) {
            return new ConnectOption[size];
        }
    };
    private final Map<String, String> connectExt;
    private final int timeLimit;
    private final String token;
    private final String userId;

    @Override // android.os.Parcelable
    public int describeContents() {
        return 0;
    }

    private ConnectOption(String token, int timeLimit, HashMap<String, String> connectExt, String userId) {
        this.token = token;
        this.timeLimit = timeLimit;
        this.connectExt = connectExt;
        this.userId = userId;
    }

    @Deprecated
    public static ConnectOption obtain(String token, int timeLimit) {
        return obtain(token, timeLimit, null);
    }

    @Deprecated
    public static ConnectOption obtain(String token, int timeLimit, HashMap<String, String> connectExt) {
        return obtain(token, timeLimit, connectExt, null);
    }

    public static ConnectOption obtain(String token, int timeLimit, HashMap<String, String> connectExt, String userId) {
        return new ConnectOption(token, timeLimit, connectExt, userId);
    }

    public ConnectOption(Parcel in) {
        this.token = ParcelUtils.readFromParcel(in);
        this.timeLimit = ParcelUtils.readIntFromParcel(in).intValue();
        this.connectExt = (HashMap) ParcelUtils.readMapFromParcel(in);
        this.userId = ParcelUtils.readFromParcel(in);
    }

    @Override // android.os.Parcelable
    public void writeToParcel(Parcel dest, int flags) {
        ParcelUtils.writeToParcel(dest, this.token);
        ParcelUtils.writeToParcel(dest, Integer.valueOf(this.timeLimit));
        ParcelUtils.writeToParcel(dest, this.connectExt);
        ParcelUtils.writeToParcel(dest, this.userId);
    }

    public String getToken() {
        return this.token;
    }

    public int getTimeLimit() {
        return this.timeLimit;
    }

    public Map<String, String> getConnectExt() {
        return this.connectExt;
    }

    public String getUserId() {
        return this.userId;
    }
}
