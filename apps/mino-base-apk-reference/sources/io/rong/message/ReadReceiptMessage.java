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

@MessageTag(flag = 0, value = "RC:ReadNtf")
/* loaded from: classes3.dex */
public class ReadReceiptMessage extends MessageContent {
    public static final Parcelable.Creator<ReadReceiptMessage> CREATOR = new Parcelable.Creator<ReadReceiptMessage>() { // from class: io.rong.message.ReadReceiptMessage.1
        /* JADX WARN: Can't rename method to resolve collision */
        @Override // android.os.Parcelable.Creator
        public ReadReceiptMessage createFromParcel(Parcel source) {
            return new ReadReceiptMessage(source);
        }

        /* JADX WARN: Can't rename method to resolve collision */
        @Override // android.os.Parcelable.Creator
        public ReadReceiptMessage[] newArray(int size) {
            return new ReadReceiptMessage[size];
        }
    };
    private static final String TAG = "ReadReceiptMessage";
    private long lastMessageSendTime;
    private String messageUId;
    private ReadReceiptType type = ReadReceiptType.setValue(0);

    @Override // android.os.Parcelable
    public int describeContents() {
        return 0;
    }

    private ReadReceiptMessage() {
    }

    public ReadReceiptMessage(long sendTime) {
        setLastMessageSendTime(sendTime);
        setType(ReadReceiptType.SEND_TIME);
    }

    public ReadReceiptMessage(String uId) {
        setMessageUId(uId);
        setType(ReadReceiptType.UID);
    }

    public ReadReceiptMessage(long sendTime, String uId, ReadReceiptType type) {
        setLastMessageSendTime(sendTime);
        setMessageUId(uId);
        setType(type);
    }

    public enum ReadReceiptType {
        SEND_TIME(1),
        UID(2);

        private int value;

        ReadReceiptType(int value) {
            this.value = value;
        }

        public int getValue() {
            return this.value;
        }

        public static ReadReceiptType setValue(int code) {
            for (ReadReceiptType readReceiptType : values()) {
                if (code == readReceiptType.getValue()) {
                    return readReceiptType;
                }
            }
            return SEND_TIME;
        }
    }

    public static ReadReceiptMessage obtain(long sendTime) {
        ReadReceiptMessage readReceiptMessage = new ReadReceiptMessage();
        readReceiptMessage.setLastMessageSendTime(sendTime);
        readReceiptMessage.setType(ReadReceiptType.SEND_TIME);
        return readReceiptMessage;
    }

    @Override // io.rong.imlib.model.MessageContent
    public byte[] encode() throws JSONException {
        JSONObject baseJsonObject = super.getBaseJsonObject();
        try {
            baseJsonObject.put("lastMessageSendTime", getLastMessageSendTime());
            if (!TextUtils.isEmpty(getMessageUId())) {
                baseJsonObject.put("messageUId", getMessageUId());
            }
            if (getType() != null) {
                baseJsonObject.put("type", getType().getValue());
            }
        } catch (JSONException e) {
            RLog.e(TAG, "JSONException " + e.getMessage());
        }
        return baseJsonObject.toString().getBytes(StandardCharsets.UTF_8);
    }

    public ReadReceiptMessage(byte[] data) {
        if (data == null) {
            RLog.e(TAG, "data is null ");
            return;
        }
        try {
            JSONObject jSONObject = new JSONObject(new String(data, StandardCharsets.UTF_8));
            super.parseBaseJsonObject(jSONObject);
            if (jSONObject.has("lastMessageSendTime")) {
                setLastMessageSendTime(jSONObject.getLong("lastMessageSendTime"));
            }
            if (jSONObject.has("messageUId")) {
                setMessageUId(jSONObject.getString("messageUId"));
            }
            if (jSONObject.has("type")) {
                setType(ReadReceiptType.setValue(jSONObject.getInt("type")));
            }
        } catch (JSONException e) {
            RLog.e(TAG, e.getMessage());
        }
    }

    @Override // android.os.Parcelable
    public void writeToParcel(Parcel dest, int flags) {
        super.writeToBaseInfoParcel(dest);
        ParcelUtils.writeToParcel(dest, Long.valueOf(getLastMessageSendTime()));
        ParcelUtils.writeToParcel(dest, getMessageUId());
        ParcelUtils.writeToParcel(dest, Integer.valueOf(getType() != null ? getType().getValue() : 0));
    }

    public ReadReceiptMessage(Parcel in) {
        super.readFromBaseInfoParcel(in);
        setLastMessageSendTime(ParcelUtils.readLongFromParcel(in).longValue());
        setMessageUId(ParcelUtils.readFromParcel(in));
        setType(ReadReceiptType.setValue(ParcelUtils.readIntFromParcel(in).intValue()));
    }

    public long getLastMessageSendTime() {
        return this.lastMessageSendTime;
    }

    public void setLastMessageSendTime(long lastMessageSendTime) {
        this.lastMessageSendTime = lastMessageSendTime;
    }

    public String getMessageUId() {
        return this.messageUId;
    }

    public void setMessageUId(String messageUId) {
        this.messageUId = messageUId;
    }

    public ReadReceiptType getType() {
        if (this.type == null) {
            this.type = ReadReceiptType.setValue(0);
        }
        return this.type;
    }

    public void setType(ReadReceiptType type) {
        this.type = type;
    }
}
