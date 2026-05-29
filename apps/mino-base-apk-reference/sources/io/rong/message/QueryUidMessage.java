package io.rong.message;

import android.os.Parcel;
import android.os.Parcelable;
import com.mobile.auth.gatewayauth.Constant;
import io.rong.common.ParcelUtils;
import io.rong.common.rlog.RLog;
import io.rong.imlib.MessageTag;
import io.rong.imlib.model.MessageContent;
import org.json.JSONException;
import org.json.JSONObject;

@MessageTag(flag = 0, value = "RC:QueryUidMsg")
/* loaded from: classes3.dex */
public class QueryUidMessage extends MessageContent {
    public static final Parcelable.Creator<QueryUidMessage> CREATOR = new Parcelable.Creator<QueryUidMessage>() { // from class: io.rong.message.QueryUidMessage.1
        /* JADX WARN: Can't rename method to resolve collision */
        @Override // android.os.Parcelable.Creator
        public QueryUidMessage createFromParcel(Parcel source) {
            return new QueryUidMessage(source);
        }

        /* JADX WARN: Can't rename method to resolve collision */
        @Override // android.os.Parcelable.Creator
        public QueryUidMessage[] newArray(int size) {
            return new QueryUidMessage[size];
        }
    };
    private static final String TAG = "QueryUidMessage";
    private String channelId;
    private int conversationType;
    private long endTime;
    private String logId;
    private long startTime;
    private String targetId;
    private String uri;

    @Override // android.os.Parcelable
    public int describeContents() {
        return 0;
    }

    public QueryUidMessage(String uri, String logId, int conversationType, String targetId, String channelId, long startTime, long endTime) {
        this.uri = uri;
        this.logId = logId;
        this.conversationType = conversationType;
        this.targetId = targetId;
        this.channelId = channelId;
        this.startTime = startTime;
        this.endTime = endTime;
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
            baseJsonObject.put("conversationType", getConversationType());
            String targetId = getTargetId();
            if (targetId != null) {
                baseJsonObject.put("targetId", targetId);
            }
            String channelId = getChannelId();
            if (channelId != null) {
                baseJsonObject.put("channelId", channelId);
            }
            baseJsonObject.put(Constant.START_TIME, getStartTime());
            baseJsonObject.put("endTime", getEndTime());
        } catch (JSONException e) {
            RLog.e("JSONException", e.getMessage());
        }
        return baseJsonObject.toString().getBytes();
    }

    public QueryUidMessage(byte[] data) {
        if (data == null) {
            RLog.e(TAG, "data is null ");
            return;
        }
        try {
            JSONObject jSONObject = new JSONObject(new String(data));
            super.parseBaseJsonObject(jSONObject);
            this.uri = jSONObject.optString("uri");
            this.logId = jSONObject.optString("logId");
            this.conversationType = jSONObject.optInt("conversationType");
            this.targetId = jSONObject.optString("targetId");
            this.channelId = jSONObject.optString("channelId");
            this.startTime = jSONObject.optLong(Constant.START_TIME);
            this.endTime = jSONObject.optLong("endTime");
        } catch (JSONException e) {
            RLog.e("JSONException", e.getMessage());
        }
    }

    @Override // android.os.Parcelable
    public void writeToParcel(Parcel dest, int flags) {
        super.writeToBaseInfoParcel(dest);
        ParcelUtils.writeToParcel(dest, getUri());
        ParcelUtils.writeToParcel(dest, getLogId());
        ParcelUtils.writeToParcel(dest, Integer.valueOf(getConversationType()));
        ParcelUtils.writeToParcel(dest, getTargetId());
        ParcelUtils.writeToParcel(dest, getChannelId());
        ParcelUtils.writeToParcel(dest, Long.valueOf(getStartTime()));
        ParcelUtils.writeToParcel(dest, Long.valueOf(getEndTime()));
    }

    public QueryUidMessage(Parcel in) {
        super.readFromBaseInfoParcel(in);
        this.uri = ParcelUtils.readFromParcel(in);
        this.logId = ParcelUtils.readFromParcel(in);
        this.conversationType = ParcelUtils.readIntFromParcel(in).intValue();
        this.targetId = ParcelUtils.readFromParcel(in);
        this.channelId = ParcelUtils.readFromParcel(in);
        this.startTime = ParcelUtils.readLongFromParcel(in).longValue();
        this.endTime = ParcelUtils.readLongFromParcel(in).longValue();
    }

    public String getUri() {
        return this.uri;
    }

    public String getLogId() {
        return this.logId;
    }

    public int getConversationType() {
        return this.conversationType;
    }

    public String getTargetId() {
        return this.targetId;
    }

    public String getChannelId() {
        return this.channelId;
    }

    public long getStartTime() {
        return this.startTime;
    }

    public long getEndTime() {
        return this.endTime;
    }
}
