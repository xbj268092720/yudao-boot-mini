package io.rong.message;

import android.net.Uri;
import android.os.Parcel;
import android.os.Parcelable;
import android.text.TextUtils;
import io.rong.common.ParcelUtils;
import io.rong.common.rlog.RLog;
import io.rong.common.utils.StringUtils;
import io.rong.imlib.MessageTag;
import io.rong.imlib.MessageTagInfo;
import io.rong.imlib.NativeClient;
import io.rong.imlib.model.MessageContent;
import java.io.UnsupportedEncodingException;
import java.nio.charset.StandardCharsets;
import java.util.ArrayList;
import java.util.List;
import org.json.JSONException;
import org.json.JSONObject;

@MessageTag(flag = 3, messageHandler = ReferenceMessageHandler.class, value = "RC:ReferenceMsg")
/* loaded from: classes3.dex */
public class ReferenceMessage extends MediaMessageContent {
    public static final Parcelable.Creator<ReferenceMessage> CREATOR = new Parcelable.Creator<ReferenceMessage>() { // from class: io.rong.message.ReferenceMessage.1
        /* JADX WARN: Can't rename method to resolve collision */
        @Override // android.os.Parcelable.Creator
        public ReferenceMessage createFromParcel(Parcel in) {
            return new ReferenceMessage(in);
        }

        /* JADX WARN: Can't rename method to resolve collision */
        @Override // android.os.Parcelable.Creator
        public ReferenceMessage[] newArray(int size) {
            return new ReferenceMessage[size];
        }
    };
    private static final String FILE_MSG_OBJECT_NAME = "RC:FileMsg";
    private static final String TAG = "ReferenceMessage";
    private String content;
    private String objName;
    private MessageContent referMsg;
    private ReferenceMessageStatus referMsgStatus;
    private String referMsgUid;
    private String referMsgUserId;

    @Override // android.os.Parcelable
    public int describeContents() {
        return 0;
    }

    private ReferenceMessage() {
    }

    private ReferenceMessage(String userId, MessageContent referMsg, String referMsgUid) {
        this.referMsgUserId = userId;
        this.referMsg = referMsg;
        if (referMsg == null) {
            RLog.e(TAG, "MessageContent is null");
            return;
        }
        this.referMsgUid = referMsgUid;
        MessageTagInfo messageTagInfo = NativeClient.getInstance().getMessageTagInfo(referMsg);
        if (messageTagInfo == null) {
            RLog.e(TAG, "MessageTag is null");
        } else {
            this.objName = messageTagInfo.value();
        }
    }

    public static ReferenceMessage obtainMessage(String userId, MessageContent referMsg) {
        return obtainMessage(userId, referMsg, null);
    }

    public static ReferenceMessage obtainMessage(String userId, MessageContent referMsg, String referMsgUid) {
        if (userId == null || referMsg == null) {
            return null;
        }
        return new ReferenceMessage(userId, referMsg, referMsgUid);
    }

    @Override // io.rong.imlib.model.MessageContent
    public byte[] encode() throws JSONException {
        JSONObject baseJsonObject = super.getBaseJsonObject();
        try {
            if (!TextUtils.isEmpty(getUserId())) {
                baseJsonObject.put("referMsgUserId", getUserId());
            }
            if (!TextUtils.isEmpty(getEditSendText())) {
                baseJsonObject.put("content", getEditSendText());
            }
            if (!TextUtils.isEmpty(getObjName())) {
                baseJsonObject.put("objName", getObjName());
            }
            if (getReferenceContent() != null) {
                baseJsonObject.putOpt("referMsg", new JSONObject(new String(getReferenceContent().encode(), "UTF-8")));
            }
            if (!TextUtils.isEmpty(getReferMsgUid())) {
                baseJsonObject.put("referMsgUid", getReferMsgUid());
            }
        } catch (UnsupportedEncodingException e) {
            RLog.e(TAG, "encode UnsupportedEncodingException", e);
        } catch (JSONException e2) {
            RLog.e(TAG, "encode JSONException", e2);
        }
        return baseJsonObject.toString().getBytes(StandardCharsets.UTF_8);
    }

    public ReferenceMessage(byte[] data) throws UnsupportedEncodingException {
        String str;
        try {
            str = new String(data, "UTF-8");
        } catch (UnsupportedEncodingException e) {
            RLog.e(TAG, "UnsupportedEncodingException", e);
            str = null;
        }
        if (!StringUtils.isStrictValidJson(str)) {
            RLog.e(TAG, "jsonStr is not a valid JSON string.");
            return;
        }
        try {
            JSONObject jSONObject = new JSONObject(str);
            super.parseBaseJsonObject(jSONObject);
            if (jSONObject.has("referMsgUserId")) {
                setUserId(jSONObject.getString("referMsgUserId"));
            }
            if (jSONObject.has("content")) {
                setEditSendText(jSONObject.getString("content"));
            }
            if (jSONObject.has("objName")) {
                setObjName(jSONObject.getString("objName"));
            }
            if (jSONObject.has("referMsg") && !TextUtils.isEmpty(getObjName())) {
                setContent(NativeClient.getInstance().newMessageContent(getObjName(), ((JSONObject) jSONObject.get("referMsg")).toString().getBytes("UTF-8")));
            }
            if (jSONObject.has("referMsgUid")) {
                setReferMsgUid(jSONObject.getString("referMsgUid"));
            }
        } catch (UnsupportedEncodingException e2) {
            RLog.e(TAG, "ReferenceMessage UnsupportedEncodingException", e2);
        } catch (JSONException e3) {
            RLog.e(TAG, "JSONException " + e3.getMessage());
        }
    }

    @Override // android.os.Parcelable
    public void writeToParcel(Parcel dest, int flags) {
        super.writeToBaseInfoParcel(dest);
        ParcelUtils.writeToParcel(dest, getUserId());
        ParcelUtils.writeToParcel(dest, getEditSendText());
        ParcelUtils.writeToParcel(dest, getObjName());
        ParcelUtils.writeToParcel(dest, getReferenceContent());
        ParcelUtils.writeToParcel(dest, getReferMsgUid());
        ParcelUtils.writeToParcel(dest, Integer.valueOf(getReferMsgStatus().getValue()));
    }

    public ReferenceMessage(Parcel in) {
        super.readFromBaseInfoParcel(in);
        setUserId(in.readString());
        setEditSendText(in.readString());
        setObjName(in.readString());
        setContent((MessageContent) ParcelUtils.readFromParcel(in, MessageContent.class));
        setReferMsgUid(in.readString());
        setReferMsgStatus(ReferenceMessageStatus.setValue(ParcelUtils.readIntFromParcel(in).intValue()));
    }

    @Override // io.rong.imlib.model.MessageContent
    public List<String> getSearchableWord() {
        ArrayList arrayList = new ArrayList();
        arrayList.add(getEditSendText());
        return arrayList;
    }

    public MessageContent getReferenceContent() {
        return this.referMsg;
    }

    public void setContent(MessageContent referMsg) {
        this.referMsg = referMsg;
    }

    @Override // io.rong.message.MediaMessageContent
    public Uri getLocalPath() {
        FileMessage fileMessage = getFileMessage();
        if (fileMessage != null) {
            return fileMessage.getLocalPath();
        }
        return null;
    }

    @Override // io.rong.message.MediaMessageContent
    public Uri getMediaUrl() {
        FileMessage fileMessage = getFileMessage();
        if (fileMessage != null) {
            return fileMessage.getMediaUrl();
        }
        return null;
    }

    @Override // io.rong.message.MediaMessageContent
    public void setMediaUrl(Uri mMediaUrl) {
        FileMessage fileMessage = getFileMessage();
        if (fileMessage != null) {
            fileMessage.setMediaUrl(mMediaUrl);
        }
    }

    @Override // io.rong.message.MediaMessageContent
    public void setLocalPath(Uri mLocalPath) {
        FileMessage fileMessage = getFileMessage();
        if (fileMessage != null) {
            fileMessage.setLocalPath(mLocalPath);
        }
    }

    @Override // io.rong.message.MediaMessageContent
    public String getName() {
        FileMessage fileMessage = getFileMessage();
        if (fileMessage != null) {
            return fileMessage.getName();
        }
        return null;
    }

    @Override // io.rong.message.MediaMessageContent
    public void setName(String name) {
        FileMessage fileMessage = getFileMessage();
        if (fileMessage != null) {
            fileMessage.setName(name);
        }
    }

    private FileMessage getFileMessage() {
        if (!FILE_MSG_OBJECT_NAME.equals(this.objName)) {
            return null;
        }
        MessageContent messageContent = this.referMsg;
        if (messageContent instanceof FileMessage) {
            return (FileMessage) messageContent;
        }
        return null;
    }

    public String getEditSendText() {
        return this.content;
    }

    public void setEditSendText(String referenceContent) {
        this.content = referenceContent;
    }

    String getObjName() {
        return this.objName;
    }

    void setObjName(String objName) {
        this.objName = objName;
    }

    public ReferenceMessage buildSendText(String content) {
        this.content = content;
        return this;
    }

    public String getUserId() {
        return this.referMsgUserId;
    }

    public void setUserId(String userId) {
        this.referMsgUserId = userId;
    }

    public String getReferMsgUid() {
        return this.referMsgUid;
    }

    public void setReferMsgUid(String referMsgUid) {
        this.referMsgUid = referMsgUid;
    }

    public ReferenceMessageStatus getReferMsgStatus() {
        ReferenceMessageStatus referenceMessageStatus = this.referMsgStatus;
        return referenceMessageStatus == null ? ReferenceMessageStatus.DEFAULT : referenceMessageStatus;
    }

    public void setReferMsgStatus(ReferenceMessageStatus referMsgStatus) {
        this.referMsgStatus = referMsgStatus;
    }

    public enum ReferenceMessageStatus {
        DEFAULT(0),
        MODIFIED(1),
        RECALLED(2),
        DELETE(3);

        private final int value;

        ReferenceMessageStatus(int value) {
            this.value = value;
        }

        public int getValue() {
            return this.value;
        }

        public static ReferenceMessageStatus setValue(int code) {
            for (ReferenceMessageStatus referenceMessageStatus : values()) {
                if (code == referenceMessageStatus.getValue()) {
                    return referenceMessageStatus;
                }
            }
            return DEFAULT;
        }
    }
}
