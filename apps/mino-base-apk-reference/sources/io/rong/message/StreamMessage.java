package io.rong.message;

import android.os.Parcel;
import android.os.Parcelable;
import android.text.TextUtils;
import io.rong.common.ParcelUtils;
import io.rong.common.rlog.RLog;
import io.rong.common.utils.StringUtils;
import io.rong.imlib.MessageTag;
import io.rong.imlib.model.MessageContent;
import java.io.UnsupportedEncodingException;
import java.nio.charset.StandardCharsets;
import org.json.JSONException;
import org.json.JSONObject;

@MessageTag(flag = 3, value = "RC:StreamMsg")
/* loaded from: classes3.dex */
public class StreamMessage extends MessageContent {
    public static final Parcelable.Creator<StreamMessage> CREATOR = new Parcelable.Creator<StreamMessage>() { // from class: io.rong.message.StreamMessage.1
        /* JADX WARN: Can't rename method to resolve collision */
        @Override // android.os.Parcelable.Creator
        public StreamMessage createFromParcel(Parcel source) {
            return new StreamMessage(source);
        }

        /* JADX WARN: Can't rename method to resolve collision */
        @Override // android.os.Parcelable.Creator
        public StreamMessage[] newArray(int size) {
            return new StreamMessage[size];
        }
    };
    private static final String TAG = "StreamMessage";
    private int completeReason;
    private String content;
    private boolean isComplete;
    private boolean isSync;
    private ReferenceInfo referMsg;
    private int stopReason;
    private String type;

    @Override // android.os.Parcelable
    public int describeContents() {
        return 0;
    }

    protected StreamMessage() {
    }

    public StreamMessage(String content, boolean isComplete, boolean isSync, int completeReason, int stopReason) {
        this.content = content;
        this.isComplete = isComplete;
        this.isSync = isSync;
        this.completeReason = completeReason;
        this.stopReason = stopReason;
    }

    @Override // io.rong.imlib.model.MessageContent
    public byte[] encode() throws JSONException {
        JSONObject baseJsonObject = super.getBaseJsonObject();
        try {
            String content = getContent();
            if (content != null) {
                baseJsonObject.put("content", content);
            }
            String type = getType();
            if (type != null) {
                baseJsonObject.put("type", type);
            }
            baseJsonObject.put("isComplete", this.isComplete);
            baseJsonObject.put("isSynced", this.isSync);
            baseJsonObject.put("completeReason", this.completeReason);
            baseJsonObject.put("stopReason", this.stopReason);
            if (getReferMsg() != null) {
                JSONObject jSONObject = new JSONObject();
                if (!TextUtils.isEmpty(getReferMsg().getSenderId())) {
                    jSONObject.put("senderId", getReferMsg().getSenderId());
                }
                if (!TextUtils.isEmpty(getReferMsg().getMessageUId())) {
                    jSONObject.put("messageUId", getReferMsg().getMessageUId());
                }
                if (!TextUtils.isEmpty(getReferMsg().getObjectName())) {
                    jSONObject.put("objectName", getReferMsg().getObjectName());
                }
                if (getReferMsg().getContent() != null) {
                    jSONObject.putOpt("content", new JSONObject(new String(getReferMsg().getContent().encode(), "UTF-8")));
                }
                baseJsonObject.putOpt("referMsg", jSONObject);
            }
        } catch (UnsupportedEncodingException e) {
            RLog.e(TAG, "encode UnsupportedEncodingException", e);
        } catch (JSONException e2) {
            RLog.e("JSONException", e2.getMessage());
        }
        return baseJsonObject.toString().getBytes(StandardCharsets.UTF_8);
    }

    public StreamMessage(byte[] data) {
        if (data == null) {
            RLog.e(TAG, "data is null ");
            return;
        }
        String str = new String(data);
        if (!StringUtils.isStrictValidJson(str)) {
            RLog.e(TAG, "jsonStr is not a valid JSON string.");
            return;
        }
        try {
            JSONObject jSONObject = new JSONObject(str);
            super.parseBaseJsonObject(jSONObject);
            this.content = jSONObject.optString("content");
            this.type = jSONObject.optString("type");
            this.isComplete = jSONObject.optBoolean("isComplete");
            this.isSync = jSONObject.optBoolean("isSynced");
            this.completeReason = jSONObject.optInt("completeReason");
            this.stopReason = jSONObject.optInt("stopReason");
            JSONObject jSONObjectOptJSONObject = jSONObject.optJSONObject("referMsg");
            if (jSONObjectOptJSONObject != null) {
                this.referMsg = new ReferenceInfo(jSONObjectOptJSONObject);
            }
        } catch (JSONException e) {
            RLog.e(TAG, "JSONException " + e.getMessage());
        }
    }

    @Override // android.os.Parcelable
    public void writeToParcel(Parcel parcel, int i) {
        super.writeToBaseInfoParcel(parcel);
        ParcelUtils.writeToParcel(parcel, getContent());
        ParcelUtils.writeToParcel(parcel, Integer.valueOf(isComplete() ? 1 : 0));
        ParcelUtils.writeToParcel(parcel, Integer.valueOf(isSync() ? 1 : 0));
        ParcelUtils.writeToParcel(parcel, Integer.valueOf(getCompleteReason()));
        ParcelUtils.writeToParcel(parcel, Integer.valueOf(getStopReason()));
        ParcelUtils.writeToParcel(parcel, getType());
        ParcelUtils.writeToParcel(parcel, getReferMsg());
    }

    public StreamMessage(Parcel in) {
        super.readFromBaseInfoParcel(in);
        this.content = ParcelUtils.readFromParcel(in);
        this.isComplete = ParcelUtils.readIntFromParcel(in).intValue() == 1;
        this.isSync = ParcelUtils.readIntFromParcel(in).intValue() == 1;
        this.completeReason = ParcelUtils.readIntFromParcel(in).intValue();
        this.stopReason = ParcelUtils.readIntFromParcel(in).intValue();
        this.type = ParcelUtils.readFromParcel(in);
        this.referMsg = (ReferenceInfo) ParcelUtils.readFromParcel(in, ReferenceInfo.class);
    }

    public String getContent() {
        return this.content;
    }

    public void setContent(String content) {
        this.content = content;
    }

    public boolean isComplete() {
        return this.isComplete;
    }

    public void setComplete(boolean complete) {
        this.isComplete = complete;
    }

    public boolean isSync() {
        return this.isSync;
    }

    public void setSync(boolean sync) {
        this.isSync = sync;
    }

    public int getCompleteReason() {
        return this.completeReason;
    }

    public void setCompleteReason(int completeReason) {
        this.completeReason = completeReason;
    }

    public int getStopReason() {
        return this.stopReason;
    }

    public void setStopReason(int stopReason) {
        this.stopReason = stopReason;
    }

    public String getType() {
        return this.type;
    }

    public ReferenceInfo getReferMsg() {
        return this.referMsg;
    }

    public void setType(String type) {
        this.type = type;
    }

    public void setReferMsg(ReferenceInfo referMsg) {
        this.referMsg = referMsg;
    }
}
