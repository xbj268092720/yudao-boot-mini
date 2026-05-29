package io.rong.imlib.discussion.message;

import android.os.Parcel;
import android.os.Parcelable;
import io.rong.common.ParcelUtils;
import io.rong.common.rlog.RLog;
import io.rong.imlib.MessageTag;
import io.rong.message.NotificationMessage;
import java.nio.charset.StandardCharsets;
import org.json.JSONException;
import org.json.JSONObject;

@MessageTag(flag = 1, value = "RC:DizNtf")
/* loaded from: classes2.dex */
public class DiscussionNotificationMessage extends NotificationMessage {
    public static final Parcelable.Creator<DiscussionNotificationMessage> CREATOR = new Parcelable.Creator<DiscussionNotificationMessage>() { // from class: io.rong.imlib.discussion.message.DiscussionNotificationMessage.1
        /* JADX WARN: Can't rename method to resolve collision */
        @Override // android.os.Parcelable.Creator
        public DiscussionNotificationMessage createFromParcel(Parcel source) {
            return new DiscussionNotificationMessage(source);
        }

        /* JADX WARN: Can't rename method to resolve collision */
        @Override // android.os.Parcelable.Creator
        public DiscussionNotificationMessage[] newArray(int size) {
            return new DiscussionNotificationMessage[size];
        }
    };
    private static final String TAG = "DiscussionNotificationMessage";
    private String extension;
    private boolean hasReceived;
    private String operator;
    private int type;

    @Override // android.os.Parcelable
    public int describeContents() {
        return 0;
    }

    public DiscussionNotificationMessage() {
    }

    @Override // io.rong.imlib.model.MessageContent
    public byte[] encode() throws JSONException {
        JSONObject baseJsonObject = super.getBaseJsonObject();
        try {
            baseJsonObject.put("type", this.type);
            baseJsonObject.put("extension", this.extension);
        } catch (JSONException e) {
            RLog.e("JSONException", e.getMessage());
        }
        return baseJsonObject.toString().getBytes(StandardCharsets.UTF_8);
    }

    public DiscussionNotificationMessage(byte[] data) {
        try {
            JSONObject jSONObject = new JSONObject(new String(data, StandardCharsets.UTF_8));
            super.parseBaseJsonObject(jSONObject);
            setType(jSONObject.optInt("type"));
            setExtension(jSONObject.optString("extension"));
            setOperator(jSONObject.optString("operator"));
        } catch (JSONException e) {
            RLog.e("JSONException", e.getMessage());
        }
    }

    @Override // android.os.Parcelable
    public void writeToParcel(Parcel dest, int flags) {
        super.writeToBaseInfoParcel(dest);
        ParcelUtils.writeToParcel(dest, Integer.valueOf(this.type));
        ParcelUtils.writeToParcel(dest, this.extension);
        ParcelUtils.writeToParcel(dest, this.operator);
    }

    public DiscussionNotificationMessage(Parcel in) {
        super.readFromBaseInfoParcel(in);
        this.type = ParcelUtils.readIntFromParcel(in).intValue();
        this.extension = ParcelUtils.readFromParcel(in);
        this.operator = ParcelUtils.readFromParcel(in);
    }

    public boolean isHasReceived() {
        return this.hasReceived;
    }

    public void setHasReceived(boolean hasReceived) {
        this.hasReceived = hasReceived;
    }

    public int getType() {
        return this.type;
    }

    public void setType(int type) {
        this.type = type;
    }

    public String getExtension() {
        return this.extension;
    }

    public void setExtension(String extension) {
        this.extension = extension;
    }

    public String getOperator() {
        return this.operator;
    }

    public void setOperator(String operator) {
        this.operator = operator;
    }
}
