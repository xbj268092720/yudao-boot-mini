package io.rong.message;

import android.os.Parcel;
import android.os.Parcelable;
import io.rong.common.ParcelUtils;
import io.rong.common.rlog.RLog;
import io.rong.imlib.MessageTag;
import io.rong.imlib.model.MessageContent;
import org.json.JSONException;
import org.json.JSONObject;

@MessageTag(flag = 0, value = "RC:QueryContMsg")
/* loaded from: classes3.dex */
public class QueryContentMessage extends MessageContent {
    public static final Parcelable.Creator<QueryContentMessage> CREATOR = new Parcelable.Creator<QueryContentMessage>() { // from class: io.rong.message.QueryContentMessage.1
        /* JADX WARN: Can't rename method to resolve collision */
        @Override // android.os.Parcelable.Creator
        public QueryContentMessage createFromParcel(Parcel source) {
            return new QueryContentMessage(source);
        }

        /* JADX WARN: Can't rename method to resolve collision */
        @Override // android.os.Parcelable.Creator
        public QueryContentMessage[] newArray(int size) {
            return new QueryContentMessage[size];
        }
    };
    private static final String TAG = "QueryContentMessage";
    private String logId;
    private String msgUids;
    private String uri;

    @Override // android.os.Parcelable
    public int describeContents() {
        return 0;
    }

    @Override // io.rong.imlib.model.MessageContent
    public byte[] encode() throws JSONException {
        JSONObject baseJsonObject = super.getBaseJsonObject();
        try {
            String uri = getUri();
            if (uri != null) {
                baseJsonObject.put("uri", uri);
            }
            String logId = getLogId();
            if (logId != null) {
                baseJsonObject.put("logId", logId);
            }
            String msgUids = getMsgUids();
            if (msgUids != null) {
                baseJsonObject.put("msgUids", msgUids);
            }
        } catch (JSONException e) {
            RLog.e("JSONException", e.getMessage());
        }
        return baseJsonObject.toString().getBytes();
    }

    public QueryContentMessage(byte[] data) {
        if (data == null) {
            RLog.e(TAG, "data is null ");
            return;
        }
        try {
            JSONObject jSONObject = new JSONObject(new String(data));
            super.parseBaseJsonObject(jSONObject);
            this.uri = jSONObject.optString("uri");
            this.logId = jSONObject.optString("logId");
            this.msgUids = jSONObject.optString("msgUids");
        } catch (JSONException e) {
            RLog.e("JSONException", e.getMessage());
        }
    }

    @Override // android.os.Parcelable
    public void writeToParcel(Parcel dest, int flags) {
        super.writeToBaseInfoParcel(dest);
        ParcelUtils.writeToParcel(dest, getUri());
        ParcelUtils.writeToParcel(dest, getLogId());
        ParcelUtils.writeToParcel(dest, getMsgUids());
    }

    public QueryContentMessage(Parcel in) {
        super.readFromBaseInfoParcel(in);
        this.uri = ParcelUtils.readFromParcel(in);
        this.logId = ParcelUtils.readFromParcel(in);
        this.msgUids = ParcelUtils.readFromParcel(in);
    }

    public String getUri() {
        return this.uri;
    }

    public String getLogId() {
        return this.logId;
    }

    public String getMsgUids() {
        return this.msgUids;
    }
}
