package io.rong.message;

import android.os.Parcel;
import android.os.Parcelable;
import android.text.TextUtils;
import io.rong.common.ParcelUtils;
import io.rong.common.rlog.RLog;
import io.rong.imlib.MessageTag;
import io.rong.imlib.model.MessageContent;
import io.rong.push.common.PushConst;
import java.nio.charset.StandardCharsets;
import org.json.JSONException;
import org.json.JSONObject;

@MessageTag(flag = 1, value = "RC:GrpNtf")
/* loaded from: classes3.dex */
public class GroupNotificationMessage extends MessageContent {
    public static final Parcelable.Creator<GroupNotificationMessage> CREATOR = new Parcelable.Creator<GroupNotificationMessage>() { // from class: io.rong.message.GroupNotificationMessage.1
        /* JADX WARN: Can't rename method to resolve collision */
        @Override // android.os.Parcelable.Creator
        public GroupNotificationMessage createFromParcel(Parcel source) {
            return new GroupNotificationMessage(source);
        }

        /* JADX WARN: Can't rename method to resolve collision */
        @Override // android.os.Parcelable.Creator
        public GroupNotificationMessage[] newArray(int size) {
            return new GroupNotificationMessage[size];
        }
    };
    public static final String GROUP_OPERATION_ADD = "Add";
    public static final String GROUP_OPERATION_BULLETIN = "Bulletin";
    public static final String GROUP_OPERATION_CREATE = "Create";
    public static final String GROUP_OPERATION_DISMISS = "Dismiss";
    public static final String GROUP_OPERATION_JOIN = "Join";
    public static final String GROUP_OPERATION_KICKED = "Kicked";
    public static final String GROUP_OPERATION_MANAGER_REMOVE = "RemoveManager";
    public static final String GROUP_OPERATION_MANAGER_REMOVE_DISPLAY = "RemoveManagerDisplay";
    public static final String GROUP_OPERATION_MANAGER_SET = "SetManager";
    public static final String GROUP_OPERATION_MEMBER_PROTECTION_CLOSE = "closeMemberProtection";
    public static final String GROUP_OPERATION_MEMBER_PROTECTION_OPEN = "openMemberProtection";
    public static final String GROUP_OPERATION_QUIT = "Quit";
    public static final String GROUP_OPERATION_RENAME = "Rename";
    public static final String GROUP_OPERATION_TRANSFER = "Transfer";
    private static final String TAG = "GroupNotificationMessage";
    private String data;
    private String message;
    private String operation;
    private String operatorUserId;

    @Override // android.os.Parcelable
    public int describeContents() {
        return 0;
    }

    protected GroupNotificationMessage() {
    }

    public static GroupNotificationMessage obtain(String operatorUserId, String operation, String data, String message) {
        GroupNotificationMessage groupNotificationMessage = new GroupNotificationMessage();
        groupNotificationMessage.operatorUserId = operatorUserId;
        groupNotificationMessage.operation = operation;
        groupNotificationMessage.data = data;
        groupNotificationMessage.message = message;
        return groupNotificationMessage;
    }

    @Override // io.rong.imlib.model.MessageContent
    public byte[] encode() throws JSONException {
        JSONObject baseJsonObject = super.getBaseJsonObject();
        try {
            baseJsonObject.put("operatorUserId", this.operatorUserId);
            baseJsonObject.put("operation", this.operation);
            if (!TextUtils.isEmpty(this.data)) {
                baseJsonObject.put("data", this.data);
            }
            if (!TextUtils.isEmpty(this.message)) {
                baseJsonObject.put(PushConst.MESSAGE, this.message);
            }
        } catch (JSONException e) {
            RLog.e(TAG, "JSONException " + e.getMessage());
        }
        return baseJsonObject.toString().getBytes(StandardCharsets.UTF_8);
    }

    public GroupNotificationMessage(byte[] data) {
        if (data == null) {
            RLog.e(TAG, "data is null ");
            return;
        }
        try {
            JSONObject jSONObject = new JSONObject(new String(data, StandardCharsets.UTF_8));
            super.parseBaseJsonObject(jSONObject);
            setOperatorUserId(jSONObject.optString("operatorUserId"));
            setOperation(jSONObject.optString("operation"));
            setData(jSONObject.optString("data"));
            setMessage(jSONObject.optString(PushConst.MESSAGE));
        } catch (JSONException e) {
            RLog.e(TAG, "JSONException " + e.getMessage());
        }
    }

    @Override // android.os.Parcelable
    public void writeToParcel(Parcel dest, int flags) {
        super.writeToBaseInfoParcel(dest);
        ParcelUtils.writeToParcel(dest, this.operatorUserId);
        ParcelUtils.writeToParcel(dest, this.operation);
        ParcelUtils.writeToParcel(dest, this.data);
        ParcelUtils.writeToParcel(dest, this.message);
    }

    public GroupNotificationMessage(Parcel in) {
        super.readFromBaseInfoParcel(in);
        this.operatorUserId = ParcelUtils.readFromParcel(in);
        this.operation = ParcelUtils.readFromParcel(in);
        this.data = ParcelUtils.readFromParcel(in);
        this.message = ParcelUtils.readFromParcel(in);
    }

    public String getOperatorUserId() {
        return this.operatorUserId;
    }

    public void setOperatorUserId(String operatorUserId) {
        this.operatorUserId = operatorUserId;
    }

    public String getOperation() {
        return this.operation;
    }

    public void setOperation(String operation) {
        this.operation = operation;
    }

    public String getData() {
        return this.data;
    }

    public void setData(String data) {
        this.data = data;
    }

    public String getMessage() {
        return this.message;
    }

    public void setMessage(String message) {
        this.message = message;
    }
}
