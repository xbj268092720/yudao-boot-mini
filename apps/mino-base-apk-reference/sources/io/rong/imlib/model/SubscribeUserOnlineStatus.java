package io.rong.imlib.model;

import android.os.Parcel;
import android.os.Parcelable;
import java.util.ArrayList;
import java.util.Iterator;
import java.util.List;

/* loaded from: classes3.dex */
public class SubscribeUserOnlineStatus implements Parcelable {
    public static final Parcelable.Creator<SubscribeUserOnlineStatus> CREATOR = new Parcelable.Creator<SubscribeUserOnlineStatus>() { // from class: io.rong.imlib.model.SubscribeUserOnlineStatus.1
        /* JADX WARN: Can't rename method to resolve collision */
        @Override // android.os.Parcelable.Creator
        public SubscribeUserOnlineStatus createFromParcel(Parcel in) {
            return new SubscribeUserOnlineStatus(in);
        }

        /* JADX WARN: Can't rename method to resolve collision */
        @Override // android.os.Parcelable.Creator
        public SubscribeUserOnlineStatus[] newArray(int size) {
            return new SubscribeUserOnlineStatus[size];
        }
    };
    private final List<PlatformOnlineStatus> details;
    private final boolean isOnline;
    private final String userId;

    @Override // android.os.Parcelable
    public int describeContents() {
        return 0;
    }

    public SubscribeUserOnlineStatus(String userId, List<PlatformOnlineStatus> platforms, boolean isOnline) {
        boolean z;
        this.userId = userId;
        this.isOnline = isOnline;
        platforms = platforms == null ? new ArrayList<>() : platforms;
        ArrayList arrayList = new ArrayList(platforms);
        for (Platform platform : Platform.values()) {
            if (!platform.equals(Platform.Platform_Other)) {
                Iterator<PlatformOnlineStatus> it = platforms.iterator();
                while (true) {
                    if (it.hasNext()) {
                        if (platform.equals(it.next().getPlatform())) {
                            z = true;
                            break;
                        }
                    } else {
                        z = false;
                        break;
                    }
                }
                if (!z) {
                    arrayList.add(new PlatformOnlineStatus(false, platform, 0L));
                }
            }
        }
        this.details = arrayList;
    }

    protected SubscribeUserOnlineStatus(Parcel in) {
        this.userId = in.readString();
        this.isOnline = in.readByte() != 0;
        this.details = in.createTypedArrayList(PlatformOnlineStatus.CREATOR);
    }

    @Override // android.os.Parcelable
    public void writeToParcel(Parcel parcel, int i) {
        parcel.writeString(this.userId);
        parcel.writeByte(this.isOnline ? (byte) 1 : (byte) 0);
        parcel.writeTypedList(this.details);
    }

    public String getUserId() {
        return this.userId;
    }

    public List<PlatformOnlineStatus> getDetails() {
        return this.details;
    }

    public boolean isOnline() {
        return this.isOnline;
    }

    public String toString() {
        return "SubscribeUserOnlineStatus{userId='" + this.userId + "', details=" + this.details + ", isOnline=" + this.isOnline + '}';
    }
}
