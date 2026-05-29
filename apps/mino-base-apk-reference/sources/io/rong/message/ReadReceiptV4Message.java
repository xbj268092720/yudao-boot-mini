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

@MessageTag(flag = 0, value = "RC:RSMsg")
/* loaded from: classes3.dex */
public class ReadReceiptV4Message extends MessageContent {
    public static final Parcelable.Creator<ReadReceiptV4Message> CREATOR = new Parcelable.Creator<ReadReceiptV4Message>() { // from class: io.rong.message.ReadReceiptV4Message.1
        /* JADX WARN: Can't rename method to resolve collision */
        @Override // android.os.Parcelable.Creator
        public ReadReceiptV4Message createFromParcel(Parcel source) {
            return new ReadReceiptV4Message(source);
        }

        /* JADX WARN: Can't rename method to resolve collision */
        @Override // android.os.Parcelable.Creator
        public ReadReceiptV4Message[] newArray(int size) {
            return new ReadReceiptV4Message[size];
        }
    };
    private static final String TAG = "io.rong.message.ReadReceiptV4Message";
    private String messageUId;
    private int readCount;
    private long readTime;
    private int totalCount;

    @Override // android.os.Parcelable
    public int describeContents() {
        return 0;
    }

    public ReadReceiptV4Message() {
    }

    public ReadReceiptV4Message(Parcel source) {
        super.readFromBaseInfoParcel(source);
        setMessageUId(ParcelUtils.readFromParcel(source));
        setReadCount(ParcelUtils.readIntFromParcel(source).intValue());
        setTotalCount(ParcelUtils.readIntFromParcel(source).intValue());
        setReadTime(ParcelUtils.readLongFromParcel(source).longValue());
    }

    public ReadReceiptV4Message(byte[] data) {
        if (data == null) {
            RLog.e(TAG, "data is null ");
            return;
        }
        try {
            JSONObject jSONObject = new JSONObject(new String(data, StandardCharsets.UTF_8));
            super.parseBaseJsonObject(jSONObject);
            if (jSONObject.has("msgId")) {
                setMessageUId(jSONObject.optString("msgId"));
            }
            if (jSONObject.has("rrn")) {
                setReadCount(jSONObject.optInt("rrn"));
            }
            if (jSONObject.has("tmn")) {
                setTotalCount(jSONObject.optInt("tmn"));
            }
            if (jSONObject.has("endMsgTime")) {
                setReadTime(jSONObject.optLong("endMsgTime"));
            }
        } catch (JSONException e) {
            RLog.e(TAG, "JSONException " + e.getMessage());
        }
    }

    @Override // io.rong.imlib.model.MessageContent
    public byte[] encode() throws JSONException {
        JSONObject baseJsonObject = super.getBaseJsonObject();
        try {
            if (!TextUtils.isEmpty(getMessageUId())) {
                baseJsonObject.put("msgId", getMessageUId());
            }
            baseJsonObject.put("rrn", getReadCount());
            baseJsonObject.put("tmn", getTotalCount());
            baseJsonObject.put("endMsgTime", getReadTime());
        } catch (JSONException e) {
            RLog.e(TAG, "JSONException " + e.getMessage());
        }
        return baseJsonObject.toString().getBytes(StandardCharsets.UTF_8);
    }

    @Override // android.os.Parcelable
    public void writeToParcel(Parcel dest, int flags) {
        super.writeToBaseInfoParcel(dest);
        ParcelUtils.writeToParcel(dest, getMessageUId());
        ParcelUtils.writeToParcel(dest, Integer.valueOf(getReadCount()));
        ParcelUtils.writeToParcel(dest, Integer.valueOf(getTotalCount()));
        ParcelUtils.writeToParcel(dest, Long.valueOf(getReadTime()));
    }

    public String getMessageUId() {
        return this.messageUId;
    }

    public void setMessageUId(String messageUId) {
        this.messageUId = messageUId;
    }

    public int getReadCount() {
        return this.readCount;
    }

    public void setReadCount(int readCount) {
        this.readCount = readCount;
    }

    public int getTotalCount() {
        return this.totalCount;
    }

    public void setTotalCount(int totalCount) {
        this.totalCount = totalCount;
    }

    public long getReadTime() {
        return this.readTime;
    }

    public void setReadTime(long endMsgTime) {
        this.readTime = endMsgTime;
    }
}
