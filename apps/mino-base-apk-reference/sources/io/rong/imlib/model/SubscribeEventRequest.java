package io.rong.imlib.model;

import android.os.Parcel;
import android.os.Parcelable;
import io.rong.imlib.model.SubscribeEvent;
import java.util.List;

/* loaded from: classes3.dex */
public class SubscribeEventRequest implements Parcelable {
    public static final Parcelable.Creator<SubscribeEventRequest> CREATOR = new Parcelable.Creator<SubscribeEventRequest>() { // from class: io.rong.imlib.model.SubscribeEventRequest.1
        /* JADX WARN: Can't rename method to resolve collision */
        @Override // android.os.Parcelable.Creator
        public SubscribeEventRequest createFromParcel(Parcel in) {
            return new SubscribeEventRequest(in);
        }

        /* JADX WARN: Can't rename method to resolve collision */
        @Override // android.os.Parcelable.Creator
        public SubscribeEventRequest[] newArray(int size) {
            return new SubscribeEventRequest[size];
        }
    };
    private int expiry;
    private SubscribeEvent.SubscribeType subscribeType;
    private List<String> userIds;

    @Override // android.os.Parcelable
    public int describeContents() {
        return 0;
    }

    public SubscribeEventRequest(SubscribeEvent.SubscribeType subscribeType) {
        this.subscribeType = subscribeType;
    }

    public SubscribeEventRequest(SubscribeEvent.SubscribeType subscribeType, List<String> userIds) {
        this.subscribeType = subscribeType;
        this.userIds = userIds;
    }

    public SubscribeEventRequest(SubscribeEvent.SubscribeType subscribeType, int expiry, List<String> userIds) {
        this.subscribeType = subscribeType;
        this.expiry = expiry;
        this.userIds = userIds;
    }

    protected SubscribeEventRequest(Parcel in) {
        this.subscribeType = SubscribeEvent.SubscribeType.valueOf(in.readInt());
        this.expiry = in.readInt();
        this.userIds = in.createStringArrayList();
    }

    @Override // android.os.Parcelable
    public void writeToParcel(Parcel dest, int flags) {
        dest.writeInt(this.subscribeType.getType());
        dest.writeInt(this.expiry);
        dest.writeStringList(this.userIds);
    }

    public SubscribeEvent.SubscribeType getSubscribeType() {
        return this.subscribeType;
    }

    public void setSubscribeType(SubscribeEvent.SubscribeType subscribeType) {
        this.subscribeType = subscribeType;
    }

    public int getExpiry() {
        return this.expiry;
    }

    public void setExpiry(int expiry) {
        this.expiry = expiry;
    }

    public List<String> getUserIds() {
        return this.userIds;
    }

    public void setUserIds(List<String> userIds) {
        this.userIds = userIds;
    }

    public String toString() {
        return "SubscribeEventRequest{subscribeType=" + this.subscribeType + ", expiry=" + this.expiry + ", userIds=" + this.userIds + '}';
    }
}
