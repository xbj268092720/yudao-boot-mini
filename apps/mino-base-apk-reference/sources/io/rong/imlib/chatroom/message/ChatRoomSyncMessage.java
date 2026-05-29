package io.rong.imlib.chatroom.message;

import android.os.Parcel;
import android.os.Parcelable;
import android.text.TextUtils;
import com.alipay.alipaysecuritysdk.common.config.Constant;
import io.rong.common.ParcelUtils;
import io.rong.common.rlog.RLog;
import io.rong.imlib.MessageTag;
import io.rong.imlib.model.MessageContent;
import java.io.UnsupportedEncodingException;
import java.util.List;
import org.json.JSONException;
import org.json.JSONObject;

@MessageTag(flag = 16, value = "RC:ChrmSyncMsg")
/* loaded from: classes2.dex */
public class ChatRoomSyncMessage extends MessageContent {
    public static final Parcelable.Creator<ChatRoomSyncMessage> CREATOR = new Parcelable.Creator<ChatRoomSyncMessage>() { // from class: io.rong.imlib.chatroom.message.ChatRoomSyncMessage.1
        /* JADX WARN: Can't rename method to resolve collision */
        @Override // android.os.Parcelable.Creator
        public ChatRoomSyncMessage createFromParcel(Parcel source) {
            return new ChatRoomSyncMessage(source);
        }

        /* JADX WARN: Can't rename method to resolve collision */
        @Override // android.os.Parcelable.Creator
        public ChatRoomSyncMessage[] newArray(int size) {
            return new ChatRoomSyncMessage[size];
        }
    };
    private static final String TAG = "ChatRoomSyncMessage";
    private String chatroomId;
    private String extra;
    private int reason;
    private int status;
    private long time;

    @Override // android.os.Parcelable
    public int describeContents() {
        return 0;
    }

    @Override // io.rong.imlib.model.MessageContent
    public List<String> getSearchableWord() {
        return null;
    }

    @Override // io.rong.imlib.model.MessageContent
    public byte[] encode() throws JSONException {
        JSONObject baseJsonObject = super.getBaseJsonObject();
        try {
            if (!TextUtils.isEmpty(this.chatroomId)) {
                baseJsonObject.put("chatroomId", this.chatroomId);
            }
            baseJsonObject.put("time", this.time);
            baseJsonObject.put("status", this.status);
            baseJsonObject.put(Constant.IN_KEY_REASON, this.reason);
        } catch (JSONException e) {
            RLog.e(TAG, "JSONException " + e.getMessage());
        }
        try {
            return baseJsonObject.toString().getBytes("UTF-8");
        } catch (UnsupportedEncodingException e2) {
            RLog.e(TAG, "UnsupportedEncodingException ", e2);
            return null;
        }
    }

    public ChatRoomSyncMessage(byte[] data) {
        String str;
        if (data == null) {
            RLog.e(TAG, " ChatRoomSyncMessage data is null ");
            return;
        }
        try {
            str = new String(data, "UTF-8");
        } catch (UnsupportedEncodingException e) {
            RLog.e(TAG, "UnsupportedEncodingException ", e);
            str = null;
        }
        if (str == null) {
            RLog.e(TAG, "jsonStr is null ");
            return;
        }
        try {
            JSONObject jSONObject = new JSONObject(str);
            super.parseBaseJsonObject(jSONObject);
            if (jSONObject.has("chatroomId")) {
                this.chatroomId = jSONObject.optString("chatroomId");
            }
            if (jSONObject.has("time")) {
                this.time = jSONObject.getLong("time");
            }
            if (jSONObject.has("status")) {
                this.status = jSONObject.getInt("status");
            }
            if (jSONObject.has(Constant.IN_KEY_REASON)) {
                this.reason = jSONObject.getInt(Constant.IN_KEY_REASON);
            }
        } catch (JSONException e2) {
            RLog.e(TAG, "JSONException " + e2.getMessage());
        }
    }

    @Override // android.os.Parcelable
    public void writeToParcel(Parcel dest, int flags) {
        super.writeToBaseInfoParcel(dest);
        ParcelUtils.writeToParcel(dest, this.chatroomId);
        ParcelUtils.writeToParcel(dest, Long.valueOf(this.time));
        ParcelUtils.writeToParcel(dest, Integer.valueOf(this.status));
        ParcelUtils.writeToParcel(dest, Integer.valueOf(this.reason));
    }

    public ChatRoomSyncMessage(Parcel in) {
        super.readFromBaseInfoParcel(in);
        this.chatroomId = ParcelUtils.readFromParcel(in);
        this.time = ParcelUtils.readLongFromParcel(in).longValue();
        this.status = ParcelUtils.readIntFromParcel(in).intValue();
        this.reason = ParcelUtils.readIntFromParcel(in).intValue();
    }

    public String getChatroomId() {
        return this.chatroomId;
    }

    public void setChatroomId(String chatroomId) {
        this.chatroomId = chatroomId;
    }

    public long getTime() {
        return this.time;
    }

    public void setTime(long time) {
        this.time = time;
    }

    public int getStatus() {
        return this.status;
    }

    public void setStatus(int status) {
        this.status = status;
    }

    public int getReason() {
        return this.reason;
    }

    public void setReason(int reason) {
        this.reason = reason;
    }
}
