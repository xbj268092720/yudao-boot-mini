package io.rong.imlib.model;

import android.os.Parcel;
import android.os.Parcelable;
import io.rong.imlib.NativeObject;

/* loaded from: classes3.dex */
public class SubscribeEvent implements Parcelable {
    public static final Parcelable.Creator<SubscribeEvent> CREATOR = new Parcelable.Creator<SubscribeEvent>() { // from class: io.rong.imlib.model.SubscribeEvent.1
        /* JADX WARN: Can't rename method to resolve collision */
        @Override // android.os.Parcelable.Creator
        public SubscribeEvent createFromParcel(Parcel in) {
            return new SubscribeEvent(in);
        }

        /* JADX WARN: Can't rename method to resolve collision */
        @Override // android.os.Parcelable.Creator
        public SubscribeEvent[] newArray(int size) {
            return new SubscribeEvent[size];
        }
    };
    private int expiry;
    private OperationType operationType;
    private long subscribeTime;
    private SubscribeType subscribeType;
    private String userId;

    @Override // android.os.Parcelable
    public int describeContents() {
        return 0;
    }

    public SubscribeEvent(NativeObject.SubscribeEvent item) {
        this(item.getUserId(), item.getSubscribeType(), item.getOperationType(), item.getSubscribeTime(), item.getExpiryTime());
    }

    protected SubscribeEvent(String userId, int subscribeType, int operationType, long subscribeTime, int expiry) {
        this.userId = userId;
        this.subscribeType = SubscribeType.valueOf(subscribeType);
        this.operationType = OperationType.valueOf(operationType);
        this.subscribeTime = subscribeTime;
        this.expiry = expiry;
    }

    protected SubscribeEvent(Parcel in) {
        this.subscribeType = SubscribeType.valueOf(in.readInt());
        this.operationType = OperationType.valueOf(in.readInt());
        this.userId = in.readString();
        this.subscribeTime = in.readLong();
        this.expiry = in.readInt();
    }

    @Override // android.os.Parcelable
    public void writeToParcel(Parcel dest, int flags) {
        dest.writeInt(this.subscribeType.getType());
        dest.writeInt(this.operationType.getType());
        dest.writeString(this.userId);
        dest.writeLong(this.subscribeTime);
        dest.writeInt(this.expiry);
    }

    public String getUserId() {
        return this.userId;
    }

    public void setUserId(String userId) {
        this.userId = userId;
    }

    public SubscribeType getSubscribeType() {
        return this.subscribeType;
    }

    public void setSubscribeType(SubscribeType subscribeType) {
        this.subscribeType = subscribeType;
    }

    public OperationType getOperationType() {
        return this.operationType;
    }

    public void setOperationType(OperationType operationType) {
        this.operationType = operationType;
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

    public enum SubscribeType {
        ONLINE_STATUS(1),
        USER_PROFILE(2),
        FRIEND_ONLINE_STATUS(3),
        FRIEND_USER_PROFILE(4);

        private int type;

        SubscribeType(int type) {
            this.type = type;
        }

        public int getType() {
            return this.type;
        }

        public static SubscribeType valueOf(int type) {
            for (SubscribeType subscribeType : values()) {
                if (type == subscribeType.type) {
                    return subscribeType;
                }
            }
            return ONLINE_STATUS;
        }
    }

    public enum OperationType {
        SUBSCRIBE(0),
        UNSUBSCRIBE(1);

        private int type;

        OperationType(int type) {
            this.type = type;
        }

        public int getType() {
            return this.type;
        }

        public static OperationType valueOf(int type) {
            for (OperationType operationType : values()) {
                if (type == operationType.type) {
                    return operationType;
                }
            }
            return SUBSCRIBE;
        }
    }

    public enum Platform {
        Platform_Other(0),
        Platform_iOS(1),
        Platform_Android(2),
        Platform_Web(3),
        Platform_PC(4),
        Platform_MiniWeb(5),
        Platform_HarmonyOS(6);

        private int code;

        Platform(int code) {
            this.code = code;
        }

        public int getValue() {
            return this.code;
        }

        public static Platform valueOf(int code) {
            for (Platform platform : values()) {
                if (code == platform.getValue()) {
                    return platform;
                }
            }
            return Platform_Other;
        }
    }

    public String toString() {
        return "SubscribeEvent{userId='" + this.userId + "', subscribeType=" + this.subscribeType + ", operationType=" + this.operationType + ", subscribeTime=" + this.subscribeTime + ", expiry=" + this.expiry + '}';
    }
}
