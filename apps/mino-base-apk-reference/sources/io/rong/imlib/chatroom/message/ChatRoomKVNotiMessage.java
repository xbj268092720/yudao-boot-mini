package io.rong.imlib.chatroom.message;

import android.os.Parcel;
import android.os.Parcelable;
import com.alipay.sdk.m.u0.b;
import faceverify.a0;
import io.rong.common.ParcelUtils;
import io.rong.common.rlog.RLog;
import io.rong.imlib.MessageTag;
import io.rong.imlib.model.MessageContent;
import java.nio.charset.StandardCharsets;
import org.json.JSONException;
import org.json.JSONObject;

@MessageTag(flag = 0, value = "RC:chrmKVNotiMsg")
/* loaded from: classes2.dex */
public class ChatRoomKVNotiMessage extends MessageContent {
    public static final Parcelable.Creator<ChatRoomKVNotiMessage> CREATOR = new Parcelable.Creator<ChatRoomKVNotiMessage>() { // from class: io.rong.imlib.chatroom.message.ChatRoomKVNotiMessage.1
        /* JADX WARN: Can't rename method to resolve collision */
        @Override // android.os.Parcelable.Creator
        public ChatRoomKVNotiMessage createFromParcel(Parcel source) {
            return new ChatRoomKVNotiMessage(source);
        }

        /* JADX WARN: Can't rename method to resolve collision */
        @Override // android.os.Parcelable.Creator
        public ChatRoomKVNotiMessage[] newArray(int size) {
            return new ChatRoomKVNotiMessage[size];
        }
    };
    private static final String TAG = "ChatRoomKVNotiMessage";
    private String key;
    private int type;
    private String value;

    public static String getTAG() {
        return TAG;
    }

    @Override // android.os.Parcelable
    public int describeContents() {
        return 0;
    }

    private ChatRoomKVNotiMessage() {
    }

    @Deprecated
    public static ChatRoomKVNotiMessage obtain(String key, String value, int type, String extra) {
        if (type != NotificationType.TYPE_SET_KEY.value || type != NotificationType.TYPE_DELETE_KEY.value) {
            throw new IllegalArgumentException("type value should be 1 or 2.");
        }
        ChatRoomKVNotiMessage chatRoomKVNotiMessage = new ChatRoomKVNotiMessage();
        chatRoomKVNotiMessage.key = key;
        chatRoomKVNotiMessage.value = value;
        chatRoomKVNotiMessage.setExtra(extra);
        chatRoomKVNotiMessage.type = type;
        return chatRoomKVNotiMessage;
    }

    public static ChatRoomKVNotiMessage obtain(String key, String value, NotificationType type, String extra) {
        ChatRoomKVNotiMessage chatRoomKVNotiMessage = new ChatRoomKVNotiMessage();
        chatRoomKVNotiMessage.key = key;
        chatRoomKVNotiMessage.value = value;
        chatRoomKVNotiMessage.setExtra(extra);
        chatRoomKVNotiMessage.type = type.value;
        return chatRoomKVNotiMessage;
    }

    public enum NotificationType {
        TYPE_SET_KEY(1),
        TYPE_DELETE_KEY(2);

        int value;

        NotificationType(int value) {
            this.value = value;
        }

        public static NotificationType valueOf(int value) {
            NotificationType notificationType = TYPE_SET_KEY;
            if (value == notificationType.value) {
                return notificationType;
            }
            NotificationType notificationType2 = TYPE_DELETE_KEY;
            if (value == notificationType2.value) {
                return notificationType2;
            }
            RLog.e(ChatRoomKVNotiMessage.TAG, "Invalid value. Transfer to default type TYPE_SET_KEY");
            return notificationType;
        }
    }

    @Override // io.rong.imlib.model.MessageContent
    public byte[] encode() throws JSONException {
        JSONObject baseJsonObject = super.getBaseJsonObject();
        try {
            baseJsonObject.put(a0.KEY_RES_9_KEY, this.key);
            baseJsonObject.put(b.d, this.value);
            baseJsonObject.put("type", this.type);
        } catch (JSONException e) {
            RLog.e(TAG, "JSONException " + e.getMessage());
        }
        return baseJsonObject.toString().getBytes(StandardCharsets.UTF_8);
    }

    public ChatRoomKVNotiMessage(byte[] data) {
        try {
            JSONObject jSONObject = new JSONObject(new String(data, StandardCharsets.UTF_8));
            super.parseBaseJsonObject(jSONObject);
            setKey(jSONObject.optString(a0.KEY_RES_9_KEY));
            setValue(jSONObject.optString(b.d));
            setType(NotificationType.valueOf(jSONObject.optInt("type")));
        } catch (JSONException e) {
            RLog.e(TAG, "JSONException " + e.getMessage());
        }
    }

    @Override // android.os.Parcelable
    public void writeToParcel(Parcel dest, int flags) {
        super.writeToBaseInfoParcel(dest);
        ParcelUtils.writeToParcel(dest, this.key);
        ParcelUtils.writeToParcel(dest, this.value);
        ParcelUtils.writeToParcel(dest, Integer.valueOf(this.type));
    }

    public ChatRoomKVNotiMessage(Parcel in) {
        super.readFromBaseInfoParcel(in);
        this.key = ParcelUtils.readFromParcel(in);
        this.value = ParcelUtils.readFromParcel(in);
        this.type = ParcelUtils.readIntFromParcel(in).intValue();
    }

    public int getType() {
        return this.type;
    }

    public void setType(NotificationType type) {
        this.type = type.value;
    }

    @Deprecated
    public void setType(int type) {
        this.type = type;
    }

    public String getKey() {
        return this.key;
    }

    public void setKey(String key) {
        this.key = key;
    }

    public String getValue() {
        return this.value;
    }

    public void setValue(String value) {
        this.value = value;
    }
}
