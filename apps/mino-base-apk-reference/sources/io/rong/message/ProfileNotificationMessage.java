package io.rong.message;

import android.os.Parcel;
import android.os.Parcelable;
import android.text.TextUtils;
import io.rong.common.ParcelUtils;
import io.rong.common.rlog.RLog;
import io.rong.imlib.MessageTag;
import io.rong.imlib.model.MessageContent;
import java.nio.charset.StandardCharsets;
import org.json.JSONException;
import org.json.JSONObject;

@MessageTag(flag = 1, value = "RC:ProfileNtf")
/* loaded from: classes3.dex */
public class ProfileNotificationMessage extends MessageContent {
    public static final Parcelable.Creator<ProfileNotificationMessage> CREATOR = new Parcelable.Creator<ProfileNotificationMessage>() { // from class: io.rong.message.ProfileNotificationMessage.1
        /* JADX WARN: Can't rename method to resolve collision */
        @Override // android.os.Parcelable.Creator
        public ProfileNotificationMessage createFromParcel(Parcel source) {
            return new ProfileNotificationMessage(source);
        }

        /* JADX WARN: Can't rename method to resolve collision */
        @Override // android.os.Parcelable.Creator
        public ProfileNotificationMessage[] newArray(int size) {
            return new ProfileNotificationMessage[size];
        }
    };
    private static final String TAG = "ProfileNotificationMessage";
    private String data;
    private String operation;

    @Override // android.os.Parcelable
    public int describeContents() {
        return 0;
    }

    private ProfileNotificationMessage() {
    }

    public static ProfileNotificationMessage obtain(String operation, String data) {
        ProfileNotificationMessage profileNotificationMessage = new ProfileNotificationMessage();
        profileNotificationMessage.operation = operation;
        profileNotificationMessage.data = data;
        return profileNotificationMessage;
    }

    @Override // io.rong.imlib.model.MessageContent
    public byte[] encode() throws JSONException {
        JSONObject baseJsonObject = super.getBaseJsonObject();
        try {
            baseJsonObject.put("operation", this.operation);
            if (!TextUtils.isEmpty(this.data)) {
                baseJsonObject.put("data", this.data);
            }
        } catch (JSONException e) {
            RLog.e(TAG, "JSONException " + e.getMessage());
        }
        return baseJsonObject.toString().getBytes(StandardCharsets.UTF_8);
    }

    public ProfileNotificationMessage(byte[] data) {
        if (data == null) {
            return;
        }
        try {
            JSONObject jSONObject = new JSONObject(new String(data, StandardCharsets.UTF_8));
            super.parseBaseJsonObject(jSONObject);
            setOperation(jSONObject.optString("operation"));
            setData(jSONObject.optString("data"));
        } catch (JSONException e) {
            RLog.e(TAG, "JSONException " + e.getMessage());
        }
    }

    @Override // android.os.Parcelable
    public void writeToParcel(Parcel dest, int flags) {
        super.writeToBaseInfoParcel(dest);
        ParcelUtils.writeToParcel(dest, this.operation);
        ParcelUtils.writeToParcel(dest, this.data);
    }

    public ProfileNotificationMessage(Parcel in) {
        super.readFromBaseInfoParcel(in);
        this.operation = ParcelUtils.readFromParcel(in);
        this.data = ParcelUtils.readFromParcel(in);
    }

    public String getOperation() {
        return this.operation;
    }

    public void setOperation(String operation) {
        this.operation = operation;
    }

    public String getData() {
        return this.data;
    }

    public void setData(String data) {
        this.data = data;
    }
}
