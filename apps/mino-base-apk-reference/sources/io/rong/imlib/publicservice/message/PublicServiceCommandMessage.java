package io.rong.imlib.publicservice.message;

import android.os.Parcel;
import android.os.Parcelable;
import io.rong.common.ParcelUtils;
import io.rong.common.rlog.RLog;
import io.rong.imlib.MessageTag;
import io.rong.imlib.model.MessageContent;
import io.rong.imlib.publicservice.model.PublicServiceMenuItem;
import java.nio.charset.StandardCharsets;
import org.json.JSONException;
import org.json.JSONObject;

@MessageTag(flag = 0, value = "RC:PSCmd")
/* loaded from: classes3.dex */
public class PublicServiceCommandMessage extends MessageContent {
    public static final Parcelable.Creator<PublicServiceCommandMessage> CREATOR = new Parcelable.Creator<PublicServiceCommandMessage>() { // from class: io.rong.imlib.publicservice.message.PublicServiceCommandMessage.1
        /* JADX WARN: Can't rename method to resolve collision */
        @Override // android.os.Parcelable.Creator
        public PublicServiceCommandMessage createFromParcel(Parcel source) {
            return new PublicServiceCommandMessage(source);
        }

        /* JADX WARN: Can't rename method to resolve collision */
        @Override // android.os.Parcelable.Creator
        public PublicServiceCommandMessage[] newArray(int size) {
            return new PublicServiceCommandMessage[size];
        }
    };
    private static final String TAG = "PublicServiceCommandMessage";
    private String command;
    private String data;

    @Override // android.os.Parcelable
    public int describeContents() {
        return 0;
    }

    public PublicServiceCommandMessage() {
    }

    public static PublicServiceCommandMessage obtain(PublicServiceMenuItem item) {
        PublicServiceCommandMessage publicServiceCommandMessage = new PublicServiceCommandMessage();
        if (item.getType() != null) {
            publicServiceCommandMessage.command = item.getType().getMessage();
            publicServiceCommandMessage.data = item.getId();
        }
        return publicServiceCommandMessage;
    }

    @Override // io.rong.imlib.model.MessageContent
    public byte[] encode() throws JSONException {
        JSONObject baseJsonObject = super.getBaseJsonObject();
        try {
            baseJsonObject.put("cmd", this.command);
            baseJsonObject.put("data", this.data);
        } catch (JSONException e) {
            RLog.e(TAG, "JSONException " + e.getMessage());
        }
        return baseJsonObject.toString().getBytes(StandardCharsets.UTF_8);
    }

    public PublicServiceCommandMessage(byte[] data) {
    }

    @Override // android.os.Parcelable
    public void writeToParcel(Parcel dest, int flags) {
        super.writeToBaseInfoParcel(dest);
        ParcelUtils.writeToParcel(dest, this.command);
        ParcelUtils.writeToParcel(dest, this.data);
    }

    public PublicServiceCommandMessage(Parcel in) {
        super.readFromBaseInfoParcel(in);
        this.command = ParcelUtils.readFromParcel(in);
        this.data = ParcelUtils.readFromParcel(in);
    }

    public void setData(String data) {
        this.data = data;
    }

    public void setCommand(String command) {
        this.command = command;
    }
}
