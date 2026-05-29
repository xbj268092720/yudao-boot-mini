package io.rong.imlib.model;

import android.os.Parcel;
import android.os.Parcelable;
import io.rong.common.ParcelUtils;
import io.rong.imlib.IRongCoreEnum;

/* loaded from: classes3.dex */
public class MessageResult implements Parcelable {
    public static final Parcelable.Creator<MessageResult> CREATOR = new Parcelable.Creator<MessageResult>() { // from class: io.rong.imlib.model.MessageResult.1
        /* JADX WARN: Can't rename method to resolve collision */
        @Override // android.os.Parcelable.Creator
        public MessageResult createFromParcel(Parcel in) {
            return new MessageResult(in);
        }

        /* JADX WARN: Can't rename method to resolve collision */
        @Override // android.os.Parcelable.Creator
        public MessageResult[] newArray(int size) {
            return new MessageResult[size];
        }
    };
    private IRongCoreEnum.CoreErrorCode code;
    private Message message;
    private String messageUId;

    @Override // android.os.Parcelable
    public int describeContents() {
        return 0;
    }

    public MessageResult(IRongCoreEnum.CoreErrorCode code, String messageUId, Message message) {
        this.code = code;
        this.messageUId = messageUId;
        this.message = message;
    }

    public String getMessageUId() {
        return this.messageUId;
    }

    public Message getMessage() {
        return this.message;
    }

    public IRongCoreEnum.CoreErrorCode getCode() {
        return this.code;
    }

    protected MessageResult(Parcel in) {
        this.code = IRongCoreEnum.CoreErrorCode.valueOf(ParcelUtils.readIntFromParcel(in).intValue());
        this.messageUId = ParcelUtils.readFromParcel(in);
        this.message = (Message) ParcelUtils.readFromParcel(in, Message.class);
    }

    @Override // android.os.Parcelable
    public void writeToParcel(Parcel dest, int flags) {
        ParcelUtils.writeToParcel(dest, Integer.valueOf(this.code.getValue()));
        ParcelUtils.writeToParcel(dest, this.messageUId);
        ParcelUtils.writeToParcel(dest, getMessage());
    }
}
