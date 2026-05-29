package io.rong.message;

import android.os.Parcel;
import android.os.Parcelable;
import io.rong.common.ParcelUtils;
import io.rong.common.rlog.RLog;
import io.rong.imlib.MessageTag;
import io.rong.imlib.model.MessageContent;
import java.nio.charset.StandardCharsets;
import org.json.JSONException;
import org.json.JSONObject;

@MessageTag(flag = 0, value = "RC:SRSMsg")
/* loaded from: classes3.dex */
public class SyncReadStatusMessage extends MessageContent {
    public static final Parcelable.Creator<SyncReadStatusMessage> CREATOR = new Parcelable.Creator<SyncReadStatusMessage>() { // from class: io.rong.message.SyncReadStatusMessage.1
        /* JADX WARN: Can't rename method to resolve collision */
        @Override // android.os.Parcelable.Creator
        public SyncReadStatusMessage createFromParcel(Parcel source) {
            return new SyncReadStatusMessage(source);
        }

        /* JADX WARN: Can't rename method to resolve collision */
        @Override // android.os.Parcelable.Creator
        public SyncReadStatusMessage[] newArray(int size) {
            return new SyncReadStatusMessage[size];
        }
    };
    private static final String TAG = "SyncReadStatusMessage";
    private long lastMessageSendTime;

    @Override // android.os.Parcelable
    public int describeContents() {
        return 0;
    }

    public SyncReadStatusMessage(long lastMessageSendTime) {
        this.lastMessageSendTime = lastMessageSendTime;
    }

    @Override // io.rong.imlib.model.MessageContent
    public byte[] encode() throws JSONException {
        JSONObject baseJsonObject = super.getBaseJsonObject();
        try {
            baseJsonObject.put("lastMessageSendTime", this.lastMessageSendTime);
        } catch (JSONException e) {
            RLog.e(TAG, "JSONException " + e.getMessage());
        }
        return baseJsonObject.toString().getBytes(StandardCharsets.UTF_8);
    }

    public SyncReadStatusMessage(byte[] data) {
        if (data == null) {
            RLog.e(TAG, "data is null ");
            return;
        }
        try {
            JSONObject jSONObject = new JSONObject(new String(data, StandardCharsets.UTF_8));
            super.parseBaseJsonObject(jSONObject);
            if (jSONObject.has("lastMessageSendTime")) {
                this.lastMessageSendTime = jSONObject.getLong("lastMessageSendTime");
            }
        } catch (JSONException e) {
            RLog.e(TAG, e.getMessage());
        }
    }

    @Override // android.os.Parcelable
    public void writeToParcel(Parcel dest, int flags) {
        super.writeToBaseInfoParcel(dest);
        ParcelUtils.writeToParcel(dest, Long.valueOf(this.lastMessageSendTime));
    }

    public SyncReadStatusMessage(Parcel in) {
        super.readFromBaseInfoParcel(in);
        this.lastMessageSendTime = ParcelUtils.readLongFromParcel(in).longValue();
    }

    public long getLastMessageSendTime() {
        return this.lastMessageSendTime;
    }
}
