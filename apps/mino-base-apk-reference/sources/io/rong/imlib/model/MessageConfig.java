package io.rong.imlib.model;

import android.os.Parcel;
import android.os.Parcelable;

/* loaded from: classes3.dex */
public class MessageConfig implements Parcelable {
    public static final Parcelable.Creator<MessageConfig> CREATOR = new Parcelable.Creator<MessageConfig>() { // from class: io.rong.imlib.model.MessageConfig.1
        /* JADX WARN: Can't rename method to resolve collision */
        @Override // android.os.Parcelable.Creator
        public MessageConfig createFromParcel(Parcel source) {
            return new MessageConfig(source);
        }

        /* JADX WARN: Can't rename method to resolve collision */
        @Override // android.os.Parcelable.Creator
        public MessageConfig[] newArray(int size) {
            return new MessageConfig[size];
        }
    };
    private static final String TAG = "MessageConfig";
    private boolean disableNotification;

    @Override // android.os.Parcelable
    public int describeContents() {
        return 0;
    }

    public boolean isDisableNotification() {
        return this.disableNotification;
    }

    public void setDisableNotification(boolean disableNotification) {
        this.disableNotification = disableNotification;
    }

    @Override // android.os.Parcelable
    public void writeToParcel(Parcel parcel, int i) {
        parcel.writeByte(this.disableNotification ? (byte) 1 : (byte) 0);
    }

    public MessageConfig() {
    }

    protected MessageConfig(Parcel in) {
        this.disableNotification = in.readByte() != 0;
    }

    public static class Builder {
        private boolean disableNotification;

        public Builder setDisableNotification(boolean disableNotification) {
            this.disableNotification = disableNotification;
            return this;
        }

        public MessageConfig build() {
            MessageConfig messageConfig = new MessageConfig();
            messageConfig.setDisableNotification(this.disableNotification);
            return messageConfig;
        }
    }
}
