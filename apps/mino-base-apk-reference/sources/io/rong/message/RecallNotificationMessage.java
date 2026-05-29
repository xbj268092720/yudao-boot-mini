package io.rong.message;

import android.os.Parcel;
import android.os.Parcelable;
import android.text.TextUtils;
import com.alibaba.sdk.android.oss.common.RequestParameters;
import io.rong.common.ParcelUtils;
import io.rong.common.rlog.RLog;
import io.rong.imlib.MessageTag;
import io.rong.imlib.NativeClient;
import io.rong.imlib.model.MessageContent;
import java.nio.charset.StandardCharsets;
import org.json.JSONObject;

@MessageTag(flag = 1, value = "RC:RcNtf")
/* loaded from: classes3.dex */
public class RecallNotificationMessage extends MessageContent {
    public static final Parcelable.Creator<RecallNotificationMessage> CREATOR = new Parcelable.Creator<RecallNotificationMessage>() { // from class: io.rong.message.RecallNotificationMessage.1
        /* JADX WARN: Can't rename method to resolve collision */
        @Override // android.os.Parcelable.Creator
        public RecallNotificationMessage createFromParcel(Parcel source) {
            return new RecallNotificationMessage(source);
        }

        /* JADX WARN: Can't rename method to resolve collision */
        @Override // android.os.Parcelable.Creator
        public RecallNotificationMessage[] newArray(int size) {
            return new RecallNotificationMessage[size];
        }
    };
    private static final String TAG = "RecallNotificationMessage";
    private boolean mAdmin;
    private boolean mDelete;
    private String mOperatorId;
    private String mOriginalObjectName;
    private long mRecallTime;
    private MessageContent originalMessageContent;
    private long recallActionTime;
    private String recallContent;

    @Override // android.os.Parcelable
    public int describeContents() {
        return 0;
    }

    public RecallNotificationMessage(String operatorId, long recallTime, String originalObjectName, boolean isAdmin, boolean isDelete) {
        this.mOperatorId = operatorId;
        this.mRecallTime = recallTime;
        this.mOriginalObjectName = originalObjectName;
        this.mDelete = isDelete;
        this.mAdmin = isAdmin;
    }

    public RecallNotificationMessage(String operatorId, long recallTime, String originalObjectName, boolean isAdmin, boolean isDelete, String recallContent, long recallActionTime) {
        this.mOperatorId = operatorId;
        this.mRecallTime = recallTime;
        this.mOriginalObjectName = originalObjectName;
        this.mDelete = isDelete;
        this.mAdmin = isAdmin;
        this.recallContent = recallContent;
        this.recallActionTime = recallActionTime;
    }

    @Override // io.rong.imlib.model.MessageContent
    public byte[] encode() {
        JSONObject baseJsonObject = super.getBaseJsonObject();
        try {
            if (!TextUtils.isEmpty(getOperatorId())) {
                baseJsonObject.put("operatorId", getOperatorId());
            }
            baseJsonObject.put("recallTime", getRecallTime());
            if (!TextUtils.isEmpty(getOriginalObjectName())) {
                baseJsonObject.put("originalObjectName", getOriginalObjectName());
            }
            if (!TextUtils.isEmpty(getRecallContent())) {
                baseJsonObject.put("recallContent", getRecallContent());
            }
            baseJsonObject.put("recallActionTime", getRecallActionTime());
            baseJsonObject.put("admin", isAdmin());
            baseJsonObject.put(RequestParameters.SUBRESOURCE_DELETE, isDelete());
            MessageContent messageContent = this.originalMessageContent;
            if (messageContent != null) {
                baseJsonObject.putOpt("originalMessageContent", new JSONObject(new String(messageContent.encode(), StandardCharsets.UTF_8)));
            }
        } catch (Exception e) {
            RLog.e(TAG, e.getMessage());
        }
        return baseJsonObject.toString().getBytes(StandardCharsets.UTF_8);
    }

    public RecallNotificationMessage(byte[] data) {
        JSONObject jSONObject;
        if (data == null) {
            RLog.e(TAG, "data is null ");
            return;
        }
        try {
            JSONObject jSONObject2 = new JSONObject(new String(data, StandardCharsets.UTF_8));
            super.parseBaseJsonObject(jSONObject2);
            if (jSONObject2.has("operatorId")) {
                this.mOperatorId = jSONObject2.optString("operatorId");
            }
            if (jSONObject2.has("recallTime")) {
                this.mRecallTime = jSONObject2.optLong("recallTime");
            }
            if (jSONObject2.has("originalObjectName")) {
                this.mOriginalObjectName = jSONObject2.optString("originalObjectName");
            }
            if (jSONObject2.has("recallContent")) {
                this.recallContent = jSONObject2.optString("recallContent");
            }
            if (jSONObject2.has("recallActionTime")) {
                this.recallActionTime = jSONObject2.optLong("recallActionTime");
            }
            this.mAdmin = jSONObject2.optBoolean("admin");
            this.mDelete = jSONObject2.optBoolean(RequestParameters.SUBRESOURCE_DELETE);
            if (!jSONObject2.has("originalMessageContent") || TextUtils.isEmpty(this.mOriginalObjectName)) {
                return;
            }
            if (jSONObject2.get("originalMessageContent") instanceof String) {
                jSONObject = new JSONObject(jSONObject2.optString("originalMessageContent"));
            } else {
                jSONObject = (JSONObject) jSONObject2.get("originalMessageContent");
            }
            MessageContent messageContentNewMessageContent = NativeClient.getInstance().newMessageContent(this.mOriginalObjectName, jSONObject.toString().getBytes(StandardCharsets.UTF_8));
            this.originalMessageContent = messageContentNewMessageContent;
            if (messageContentNewMessageContent != null) {
                setExtra(messageContentNewMessageContent.getExtra());
            }
        } catch (Exception e) {
            RLog.e(TAG, e.getMessage());
        }
    }

    @Override // android.os.Parcelable
    public void writeToParcel(Parcel parcel, int i) {
        super.writeToBaseInfoParcel(parcel);
        ParcelUtils.writeToParcel(parcel, getOperatorId());
        ParcelUtils.writeToParcel(parcel, Long.valueOf(getRecallTime()));
        ParcelUtils.writeToParcel(parcel, getOriginalObjectName());
        ParcelUtils.writeToParcel(parcel, Integer.valueOf(isAdmin() ? 1 : 0));
        ParcelUtils.writeToParcel(parcel, Integer.valueOf(isDelete() ? 1 : 0));
        ParcelUtils.writeToParcel(parcel, getRecallContent());
        ParcelUtils.writeToParcel(parcel, Long.valueOf(getRecallActionTime()));
        ParcelUtils.writeToParcel(parcel, getOriginalMessageContent());
    }

    public RecallNotificationMessage(Parcel in) {
        super.readFromBaseInfoParcel(in);
        this.mOperatorId = ParcelUtils.readFromParcel(in);
        this.mRecallTime = ParcelUtils.readLongFromParcel(in).longValue();
        setOriginalObjectName(ParcelUtils.readFromParcel(in));
        this.mAdmin = ParcelUtils.readIntFromParcel(in).intValue() == 1;
        this.mDelete = ParcelUtils.readIntFromParcel(in).intValue() == 1;
        setRecallContent(ParcelUtils.readFromParcel(in));
        setRecallActionTime(ParcelUtils.readLongFromParcel(in).longValue());
        setOriginalMessageContent((MessageContent) ParcelUtils.readFromParcel(in, MessageContent.class));
    }

    public String getRecallContent() {
        return this.recallContent;
    }

    public void setRecallContent(String recallContent) {
        this.recallContent = recallContent;
    }

    public long getRecallActionTime() {
        return this.recallActionTime;
    }

    public void setRecallActionTime(long recallActionTime) {
        this.recallActionTime = recallActionTime;
    }

    public String getOperatorId() {
        return this.mOperatorId;
    }

    public long getRecallTime() {
        return this.mRecallTime;
    }

    public String getOriginalObjectName() {
        return this.mOriginalObjectName;
    }

    public void setOriginalObjectName(String originalObjectName) {
        this.mOriginalObjectName = originalObjectName;
    }

    public boolean isAdmin() {
        return this.mAdmin;
    }

    public boolean isDelete() {
        return this.mDelete;
    }

    public MessageContent getOriginalMessageContent() {
        return this.originalMessageContent;
    }

    public void setOriginalMessageContent(MessageContent originalMessageContent) {
        this.originalMessageContent = originalMessageContent;
    }

    public String toString() {
        return "RecallNotificationMessage{mOperatorId='" + this.mOperatorId + "', mRecallTime=" + this.mRecallTime + ", mOriginalObjectName='" + this.mOriginalObjectName + "', originalMessageContent=" + this.originalMessageContent + ", mAdmin=" + this.mAdmin + ", mDelete=" + this.mDelete + ", recallContent='" + this.recallContent + "', recallActionTime=" + this.recallActionTime + '}';
    }
}
