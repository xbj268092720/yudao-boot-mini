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

@MessageTag(flag = 0, value = "RC:RcCmd")
/* loaded from: classes3.dex */
public class RecallCommandMessage extends MessageContent {
    public static final Parcelable.Creator<RecallCommandMessage> CREATOR = new Parcelable.Creator<RecallCommandMessage>() { // from class: io.rong.message.RecallCommandMessage.1
        /* JADX WARN: Can't rename method to resolve collision */
        @Override // android.os.Parcelable.Creator
        public RecallCommandMessage createFromParcel(Parcel source) {
            return new RecallCommandMessage(source);
        }

        /* JADX WARN: Can't rename method to resolve collision */
        @Override // android.os.Parcelable.Creator
        public RecallCommandMessage[] newArray(int size) {
            return new RecallCommandMessage[size];
        }
    };
    private static final String TAG = "RecallCommandMessage";
    private String channelId;
    private int conversationType;
    private boolean isAdmin;
    private boolean isDelete;
    private String messageUId;
    private long sentTime;
    private String targetId;

    @Override // android.os.Parcelable
    public int describeContents() {
        return 0;
    }

    public RecallCommandMessage(String UId) {
        setMessageUId(UId);
    }

    public RecallCommandMessage(String UId, String ex) {
        setMessageUId(UId);
        setExtra(ex);
    }

    @Override // io.rong.imlib.model.MessageContent
    public byte[] encode() throws JSONException {
        JSONObject baseJsonObject = super.getBaseJsonObject();
        try {
            if (!TextUtils.isEmpty(getMessageUId())) {
                baseJsonObject.put("messageUId", getMessageUId());
            }
            if (!TextUtils.isEmpty(getTargetId())) {
                baseJsonObject.put("targetId", getTargetId());
            }
            if (!TextUtils.isEmpty(getChannelId())) {
                baseJsonObject.put("channelId", getChannelId());
            }
            baseJsonObject.put("isAdmin", isAdmin());
            baseJsonObject.put("isDelete", isDelete());
            baseJsonObject.put("conversationType", getConversationType());
            baseJsonObject.put("sentTime", getSentTime());
        } catch (JSONException e) {
            RLog.e(TAG, e.getMessage());
        }
        return baseJsonObject.toString().getBytes(StandardCharsets.UTF_8);
    }

    public RecallCommandMessage(byte[] data) {
        if (data == null) {
            RLog.e(TAG, "data is null");
            return;
        }
        try {
            JSONObject jSONObject = new JSONObject(new String(data, StandardCharsets.UTF_8));
            super.parseBaseJsonObject(jSONObject);
            setMessageUId(jSONObject.optString("messageUId"));
            setTargetId(jSONObject.optString("targetId"));
            setChannelId(jSONObject.optString("channelId"));
            setConversationType(jSONObject.optInt("conversationType"));
            setSentTime(jSONObject.optLong("sentTime"));
            setAdmin(jSONObject.optBoolean("isAdmin"));
            setDelete(jSONObject.optBoolean("isDelete"));
        } catch (JSONException e) {
            RLog.e(TAG, e.getMessage());
        }
    }

    @Override // android.os.Parcelable
    public void writeToParcel(Parcel parcel, int i) {
        super.writeToBaseInfoParcel(parcel);
        ParcelUtils.writeToParcel(parcel, getMessageUId());
        ParcelUtils.writeToParcel(parcel, getTargetId());
        ParcelUtils.writeToParcel(parcel, getChannelId());
        ParcelUtils.writeToParcel(parcel, Integer.valueOf(getConversationType()));
        ParcelUtils.writeToParcel(parcel, Long.valueOf(getSentTime()));
        ParcelUtils.writeToParcel(parcel, Integer.valueOf(this.isAdmin ? 1 : 0));
        ParcelUtils.writeToParcel(parcel, Integer.valueOf(this.isDelete ? 1 : 0));
    }

    public RecallCommandMessage(Parcel in) {
        super.readFromBaseInfoParcel(in);
        setMessageUId(ParcelUtils.readFromParcel(in));
        setTargetId(ParcelUtils.readFromParcel(in));
        setChannelId(ParcelUtils.readFromParcel(in));
        setConversationType(ParcelUtils.readIntFromParcel(in).intValue());
        setSentTime(ParcelUtils.readLongFromParcel(in).longValue());
        setAdmin(ParcelUtils.readIntFromParcel(in).intValue() == 1);
        setDelete(ParcelUtils.readIntFromParcel(in).intValue() == 1);
    }

    public String getMessageUId() {
        return this.messageUId;
    }

    public void setMessageUId(String messageUId) {
        this.messageUId = messageUId;
    }

    public String getTargetId() {
        return this.targetId;
    }

    public void setTargetId(String targetId) {
        this.targetId = targetId;
    }

    public String getChannelId() {
        return this.channelId;
    }

    public void setChannelId(String channelId) {
        this.channelId = channelId;
    }

    public long getSentTime() {
        return this.sentTime;
    }

    public void setSentTime(long sentTime) {
        this.sentTime = sentTime;
    }

    public int getConversationType() {
        return this.conversationType;
    }

    public void setConversationType(int conversationType) {
        this.conversationType = conversationType;
    }

    public boolean isAdmin() {
        return this.isAdmin;
    }

    public void setAdmin(boolean admin) {
        this.isAdmin = admin;
    }

    public boolean isDelete() {
        return this.isDelete;
    }

    public void setDelete(boolean delete) {
        this.isDelete = delete;
    }
}
