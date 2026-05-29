package io.rong.imlib.chatroom.message;

import android.os.Parcel;
import android.os.Parcelable;
import android.text.TextUtils;
import io.rong.common.ParcelUtils;
import io.rong.common.rlog.RLog;
import io.rong.imlib.MessageTag;
import io.rong.imlib.model.ChatRoomMemberAction;
import io.rong.imlib.model.MessageContent;
import java.nio.charset.StandardCharsets;
import java.util.ArrayList;
import java.util.List;
import org.json.JSONArray;
import org.json.JSONException;
import org.json.JSONObject;

@MessageTag(flag = 16, value = "RC:ChrmMemChange")
/* loaded from: classes2.dex */
public class ChatRoomMemberActionMessage extends MessageContent {
    public static final Parcelable.Creator<ChatRoomMemberActionMessage> CREATOR = new Parcelable.Creator<ChatRoomMemberActionMessage>() { // from class: io.rong.imlib.chatroom.message.ChatRoomMemberActionMessage.1
        /* JADX WARN: Can't rename method to resolve collision */
        @Override // android.os.Parcelable.Creator
        public ChatRoomMemberActionMessage createFromParcel(Parcel source) {
            return new ChatRoomMemberActionMessage(source);
        }

        /* JADX WARN: Can't rename method to resolve collision */
        @Override // android.os.Parcelable.Creator
        public ChatRoomMemberActionMessage[] newArray(int size) {
            return new ChatRoomMemberActionMessage[size];
        }
    };
    private static final String JSON_FIELD_USER_LIST = "userList";
    private static final String TAG = "ChatRoomMemberChangeMessage";
    private List<ChatRoomMemberAction> chatRoomMemberActions;
    private int memberCount;

    @Override // android.os.Parcelable
    public int describeContents() {
        return 0;
    }

    protected ChatRoomMemberActionMessage() {
    }

    @Override // io.rong.imlib.model.MessageContent
    public byte[] encode() throws JSONException {
        int value;
        List<ChatRoomMemberAction> list = this.chatRoomMemberActions;
        if (list == null || list.isEmpty()) {
            return new byte[0];
        }
        JSONObject baseJsonObject = super.getBaseJsonObject();
        try {
            JSONArray jSONArray = new JSONArray();
            for (int i = 0; i < this.chatRoomMemberActions.size(); i++) {
                JSONObject jSONObject = new JSONObject();
                if (this.chatRoomMemberActions.get(i) != null) {
                    jSONObject.put("userId", this.chatRoomMemberActions.get(i).getUserId());
                    ChatRoomMemberAction.ChatRoomMemberActionType chatRoomMemberAction = this.chatRoomMemberActions.get(i).getChatRoomMemberAction();
                    if (chatRoomMemberAction == null) {
                        value = ChatRoomMemberAction.ChatRoomMemberActionType.UNKNOWN.getValue();
                    } else {
                        value = chatRoomMemberAction.getValue();
                    }
                    jSONObject.put("status", value);
                    String extra = this.chatRoomMemberActions.get(i).getExtra();
                    if (!TextUtils.isEmpty(extra)) {
                        jSONObject.put("extra", extra);
                    }
                    jSONArray.put(jSONObject);
                }
            }
            baseJsonObject.put(JSON_FIELD_USER_LIST, jSONArray);
            baseJsonObject.put("memberCount", getMemberCount());
        } catch (Exception e) {
            RLog.e(TAG, "JSONException " + e.getMessage());
        }
        return baseJsonObject.toString().getBytes(StandardCharsets.UTF_8);
    }

    public ChatRoomMemberActionMessage(byte[] data) throws JSONException {
        JSONArray jSONArrayOptJSONArray;
        if (data == null) {
            RLog.e(TAG, "data is null ");
            return;
        }
        String str = new String(data, StandardCharsets.UTF_8);
        if (TextUtils.isEmpty(str)) {
            RLog.e(TAG, "jsonStr is null or empty!");
            return;
        }
        try {
            JSONObject jSONObject = new JSONObject(str);
            super.parseBaseJsonObject(jSONObject);
            if (jSONObject.has(JSON_FIELD_USER_LIST) && (jSONArrayOptJSONArray = jSONObject.optJSONArray(JSON_FIELD_USER_LIST)) != null) {
                ArrayList arrayList = new ArrayList();
                for (int i = 0; i < jSONArrayOptJSONArray.length(); i++) {
                    JSONObject jSONObject2 = jSONArrayOptJSONArray.getJSONObject(i);
                    arrayList.add(new ChatRoomMemberAction(jSONObject2.optString("userId"), ChatRoomMemberAction.ChatRoomMemberActionType.valueOf(jSONObject2.optInt("status")), jSONObject2.optString("extra")));
                }
                setChatRoomMembers(arrayList);
            }
            if (jSONObject.has("memberCount")) {
                setMemberCount(jSONObject.optInt("memberCount"));
            }
        } catch (Exception e) {
            RLog.e(TAG, "JSONException " + e.getMessage());
        }
    }

    @Override // android.os.Parcelable
    public void writeToParcel(Parcel dest, int flags) {
        super.writeToBaseInfoParcel(dest);
        ParcelUtils.writeListToParcel(dest, getChatRoomMembers());
        ParcelUtils.writeToParcel(dest, Integer.valueOf(getMemberCount()));
    }

    public ChatRoomMemberActionMessage(Parcel in) {
        super.readFromBaseInfoParcel(in);
        setChatRoomMembers(ParcelUtils.readListFromParcel(in, ChatRoomMemberAction.class));
        setMemberCount(ParcelUtils.readIntFromParcel(in).intValue());
    }

    public List<ChatRoomMemberAction> getChatRoomMembers() {
        return this.chatRoomMemberActions;
    }

    public void setChatRoomMembers(List<ChatRoomMemberAction> chatRoomMemberActions) {
        this.chatRoomMemberActions = chatRoomMemberActions;
    }

    public int getMemberCount() {
        return this.memberCount;
    }

    public void setMemberCount(int memberCount) {
        this.memberCount = memberCount;
    }
}
