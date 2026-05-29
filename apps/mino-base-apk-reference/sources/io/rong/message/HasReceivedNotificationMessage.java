package io.rong.message;

import android.os.Parcel;
import android.os.Parcelable;
import io.rong.imlib.MessageTag;

@MessageTag(flag = 0, value = "RC:RecNtf")
/* loaded from: classes3.dex */
public class HasReceivedNotificationMessage extends NotificationMessage {
    public static final Parcelable.Creator<HasReceivedNotificationMessage> CREATOR = new Parcelable.Creator<HasReceivedNotificationMessage>() { // from class: io.rong.message.HasReceivedNotificationMessage.1
        /* JADX WARN: Can't rename method to resolve collision */
        @Override // android.os.Parcelable.Creator
        public HasReceivedNotificationMessage createFromParcel(Parcel source) {
            return new HasReceivedNotificationMessage(source);
        }

        /* JADX WARN: Can't rename method to resolve collision */
        @Override // android.os.Parcelable.Creator
        public HasReceivedNotificationMessage[] newArray(int size) {
            return new HasReceivedNotificationMessage[size];
        }
    };
    private boolean hasReceived;

    @Override // android.os.Parcelable
    public int describeContents() {
        return 0;
    }

    @Override // io.rong.imlib.model.MessageContent
    public byte[] encode() {
        return new byte[0];
    }

    @Override // android.os.Parcelable
    public void writeToParcel(Parcel dest, int flags) {
    }

    public HasReceivedNotificationMessage(Parcel in) {
    }

    public boolean isHasReceived() {
        return this.hasReceived;
    }

    public void setHasReceived(boolean hasReceived) {
        this.hasReceived = hasReceived;
    }
}
