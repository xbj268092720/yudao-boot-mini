package io.rong.imlib.chatroom.message;

import android.os.Parcel;
import android.os.Parcelable;
import android.text.TextUtils;
import io.rong.common.ParcelUtils;
import io.rong.common.rlog.RLog;
import io.rong.imlib.MessageTag;
import io.rong.imlib.model.MessageContent;
import java.io.UnsupportedEncodingException;
import java.util.ArrayList;
import java.util.List;
import org.json.JSONArray;
import org.json.JSONException;
import org.json.JSONObject;

@MessageTag(flag = 16, value = "RC:ChrmBlockMsg")
/* loaded from: classes2.dex */
public class ChatRoomMemberBlockMessage extends MessageContent {
    public static final Parcelable.Creator<ChatRoomMemberBlockMessage> CREATOR = new Parcelable.Creator<ChatRoomMemberBlockMessage>() { // from class: io.rong.imlib.chatroom.message.ChatRoomMemberBlockMessage.1
        /* JADX WARN: Can't rename method to resolve collision */
        @Override // android.os.Parcelable.Creator
        public ChatRoomMemberBlockMessage createFromParcel(Parcel source) {
            return new ChatRoomMemberBlockMessage(source);
        }

        /* JADX WARN: Can't rename method to resolve collision */
        @Override // android.os.Parcelable.Creator
        public ChatRoomMemberBlockMessage[] newArray(int size) {
            return new ChatRoomMemberBlockMessage[size];
        }
    };
    private static final String TAG = "ChatRoomMemberBlockMessage";
    private String chatroomId;
    private long durationTime;
    private long operateTime;
    private int operateType;
    private List<String> userIdList;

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
            baseJsonObject.put("operateType", this.operateType);
            baseJsonObject.put("operateTime", this.operateTime);
            baseJsonObject.put("durationTime", this.durationTime);
            List<String> list = this.userIdList;
            if (list != null) {
                baseJsonObject.put("userList", JSONObject.wrap(list));
            }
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

    public ChatRoomMemberBlockMessage(byte[] data) throws JSONException {
        String str;
        if (data == null) {
            RLog.e(TAG, " ChatRoomMemberBlockMessage data is null ");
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
            if (jSONObject.has("operateType")) {
                this.operateType = jSONObject.getInt("operateType");
            }
            if (jSONObject.has("operateTime")) {
                this.operateTime = jSONObject.getLong("operateTime");
            }
            if (jSONObject.has("durationTime")) {
                this.durationTime = jSONObject.getLong("durationTime");
            }
            if (jSONObject.has("userList")) {
                this.userIdList = new ArrayList();
                JSONArray jSONArray = jSONObject.getJSONArray("userList");
                for (int i = 0; i < jSONArray.length(); i++) {
                    Object obj = jSONArray.get(i);
                    if (obj instanceof String) {
                        this.userIdList.add((String) obj);
                    } else {
                        RLog.w(TAG, "无法识别 list 内的类型，被强转为 String: index = " + i);
                        this.userIdList.add((String) obj);
                    }
                }
            }
        } catch (JSONException e2) {
            RLog.e(TAG, "JSONException " + e2.getMessage());
        }
    }

    @Override // android.os.Parcelable
    public void writeToParcel(Parcel dest, int flags) {
        super.writeToBaseInfoParcel(dest);
        ParcelUtils.writeToParcel(dest, this.chatroomId);
        ParcelUtils.writeToParcel(dest, Integer.valueOf(this.operateType));
        ParcelUtils.writeToParcel(dest, Long.valueOf(this.operateTime));
        ParcelUtils.writeToParcel(dest, Long.valueOf(this.durationTime));
        ParcelUtils.writeToParcel(dest, this.userIdList);
    }

    public ChatRoomMemberBlockMessage(Parcel in) {
        super.readFromBaseInfoParcel(in);
        this.chatroomId = ParcelUtils.readFromParcel(in);
        this.operateType = ParcelUtils.readIntFromParcel(in).intValue();
        this.operateTime = ParcelUtils.readLongFromParcel(in).longValue();
        this.durationTime = ParcelUtils.readLongFromParcel(in).longValue();
        this.userIdList = ParcelUtils.readListFromParcel(in, String.class);
    }

    public String getChatroomId() {
        return this.chatroomId;
    }

    public void setChatroomId(String chatroomId) {
        this.chatroomId = chatroomId;
    }

    public int getOperateType() {
        return this.operateType;
    }

    public void setOperateType(int operateType) {
        this.operateType = operateType;
    }

    public long getOperateTime() {
        return this.operateTime;
    }

    public void setOperateTime(long operateTime) {
        this.operateTime = operateTime;
    }

    public long getDurationTime() {
        return this.durationTime;
    }

    public void setDurationTime(long durationTime) {
        this.durationTime = durationTime;
    }

    public List getUserIdList() {
        return this.userIdList;
    }

    public void setUserIdList(List userIdList) {
        this.userIdList = userIdList;
    }
}
