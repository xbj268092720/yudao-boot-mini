package io.rong.imlib.model;

import android.os.Parcel;
import android.os.Parcelable;
import io.rong.common.ParcelUtils;
import io.rong.imlib.NativeObject;
import io.rong.imlib.model.SubscribeEvent;
import java.util.ArrayList;
import java.util.Iterator;
import java.util.List;

/* loaded from: classes3.dex */
public class SubscribeInfoEvent implements Parcelable {
    public static final Parcelable.Creator<SubscribeInfoEvent> CREATOR = new Parcelable.Creator<SubscribeInfoEvent>() { // from class: io.rong.imlib.model.SubscribeInfoEvent.1
        /* JADX WARN: Can't rename method to resolve collision */
        @Override // android.os.Parcelable.Creator
        public SubscribeInfoEvent createFromParcel(Parcel in) {
            return new SubscribeInfoEvent(in);
        }

        /* JADX WARN: Can't rename method to resolve collision */
        @Override // android.os.Parcelable.Creator
        public SubscribeInfoEvent[] newArray(int size) {
            return new SubscribeInfoEvent[size];
        }
    };
    private List<SubscribeEventDetail> details;
    private int expiry;
    private long subscribeTime;
    private SubscribeEvent.SubscribeType subscribeType;
    private String userId;
    private UserProfile userProfile;

    @Override // android.os.Parcelable
    public int describeContents() {
        return 0;
    }

    public SubscribeInfoEvent(NativeObject.SubscribeEvent item) {
        this(item, false);
    }

    public SubscribeInfoEvent(NativeObject.SubscribeEvent item, boolean complement) {
        this(item.getUserId(), item.getSubscribeType(), item.getSubscribeTime(), item.getExpiryTime(), item.getDetails(), complement);
    }

    protected SubscribeInfoEvent(String userId, int subscribeType, long subscribeTime, int expiry, NativeObject.SubscribeStatus[] subscribeStatusList, boolean complement) {
        boolean z;
        this.userId = userId;
        this.subscribeType = SubscribeEvent.SubscribeType.valueOf(subscribeType);
        this.subscribeTime = subscribeTime;
        this.expiry = expiry;
        ArrayList arrayList = new ArrayList();
        if (subscribeStatusList != null) {
            for (NativeObject.SubscribeStatus subscribeStatus : subscribeStatusList) {
                arrayList.add(new SubscribeEventDetail(subscribeStatus.getChangeValue(), subscribeStatus.getChangeTime(), subscribeStatus.getPlatform()));
            }
        }
        if (complement) {
            for (SubscribeEvent.Platform platform : SubscribeEvent.Platform.values()) {
                if (!platform.equals(SubscribeEvent.Platform.Platform_Other)) {
                    Iterator it = arrayList.iterator();
                    while (true) {
                        if (it.hasNext()) {
                            if (platform.equals(((SubscribeEventDetail) it.next()).getPlatform())) {
                                z = true;
                                break;
                            }
                        } else {
                            z = false;
                            break;
                        }
                    }
                    if (!z) {
                        arrayList.add(new SubscribeEventDetail(0, 0L, platform.getValue()));
                    }
                }
            }
        }
        this.details = arrayList;
    }

    public SubscribeInfoEvent(UserProfile item) {
        this.userId = item.getUserId();
        this.subscribeType = SubscribeEvent.SubscribeType.USER_PROFILE;
        this.userProfile = item;
    }

    protected SubscribeInfoEvent(Parcel in) {
        this.subscribeType = SubscribeEvent.SubscribeType.valueOf(in.readInt());
        this.userId = in.readString();
        this.subscribeTime = in.readLong();
        this.expiry = in.readInt();
        this.details = in.createTypedArrayList(SubscribeEventDetail.CREATOR);
        this.userProfile = (UserProfile) ParcelUtils.readFromParcel(in, UserProfile.class);
    }

    @Override // android.os.Parcelable
    public void writeToParcel(Parcel dest, int flags) {
        dest.writeInt(this.subscribeType.getType());
        dest.writeString(this.userId);
        dest.writeLong(this.subscribeTime);
        dest.writeInt(this.expiry);
        dest.writeTypedList(this.details);
        ParcelUtils.writeToParcel(dest, this.userProfile);
    }

    public List<SubscribeEventDetail> getDetails() {
        return this.details;
    }

    public void setDetails(List<SubscribeEventDetail> details) {
        this.details = details;
    }

    public String getUserId() {
        return this.userId;
    }

    public void setUserId(String userId) {
        this.userId = userId;
    }

    public SubscribeEvent.SubscribeType getSubscribeType() {
        return this.subscribeType;
    }

    public void setSubscribeType(SubscribeEvent.SubscribeType subscribeType) {
        this.subscribeType = subscribeType;
    }

    public long getSubscribeTime() {
        return this.subscribeTime;
    }

    public void setSubscribeTime(long subscribeTime) {
        this.subscribeTime = subscribeTime;
    }

    public int getExpiry() {
        return this.expiry;
    }

    public void setExpiry(int expiry) {
        this.expiry = expiry;
    }

    public UserProfile getUserProfile() {
        return this.userProfile;
    }

    public void setUserProfile(UserProfile userProfile) {
        this.userProfile = userProfile;
    }

    public String toString() {
        return "SubscribeInfoEvent{details=" + this.details + ", userId='" + this.userId + "', subscribeType=" + this.subscribeType + ", subscribeTime=" + this.subscribeTime + ", expiry=" + this.expiry + ", userProfile=" + this.userProfile + '}';
    }

    public static class SubscribeEventDetail implements Parcelable {
        public static final Parcelable.Creator<SubscribeEventDetail> CREATOR = new Parcelable.Creator<SubscribeEventDetail>() { // from class: io.rong.imlib.model.SubscribeInfoEvent.SubscribeEventDetail.1
            /* JADX WARN: Can't rename method to resolve collision */
            @Override // android.os.Parcelable.Creator
            public SubscribeEventDetail createFromParcel(Parcel in) {
                return new SubscribeEventDetail(in);
            }

            /* JADX WARN: Can't rename method to resolve collision */
            @Override // android.os.Parcelable.Creator
            public SubscribeEventDetail[] newArray(int size) {
                return new SubscribeEventDetail[size];
            }
        };
        private long changeTime;
        private int eventValue;
        private SubscribeEvent.Platform platform;

        @Override // android.os.Parcelable
        public int describeContents() {
            return 0;
        }

        public SubscribeEventDetail(int eventValue, long changeTime, int platform) {
            this.eventValue = eventValue;
            this.changeTime = changeTime;
            this.platform = SubscribeEvent.Platform.valueOf(platform);
        }

        protected SubscribeEventDetail(Parcel in) {
            this.eventValue = in.readInt();
            this.changeTime = in.readLong();
            this.platform = SubscribeEvent.Platform.valueOf(in.readInt());
        }

        @Override // android.os.Parcelable
        public void writeToParcel(Parcel dest, int flags) {
            dest.writeInt(this.eventValue);
            dest.writeLong(this.changeTime);
            dest.writeInt(this.platform.getValue());
        }

        public int getEventValue() {
            return this.eventValue;
        }

        public SubscribeEvent.Platform getPlatform() {
            return this.platform;
        }

        public long getChangeTime() {
            return this.changeTime;
        }

        public String toString() {
            return "SubscribeEventDetail{eventValue=" + this.eventValue + ", changeTime=" + this.changeTime + ", platform=" + this.platform + '}';
        }
    }
}
