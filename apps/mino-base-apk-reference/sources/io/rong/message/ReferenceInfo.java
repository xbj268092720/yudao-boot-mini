package io.rong.message;

import android.os.Parcel;
import android.os.Parcelable;
import android.text.TextUtils;
import io.rong.common.ParcelUtils;
import io.rong.common.rlog.RLog;
import io.rong.imlib.NativeClient;
import io.rong.imlib.model.MessageContent;
import java.io.UnsupportedEncodingException;
import org.json.JSONException;
import org.json.JSONObject;

/* loaded from: classes3.dex */
public class ReferenceInfo implements Parcelable {
    public static final Parcelable.Creator<ReferenceInfo> CREATOR = new Parcelable.Creator<ReferenceInfo>() { // from class: io.rong.message.ReferenceInfo.1
        /* JADX WARN: Can't rename method to resolve collision */
        @Override // android.os.Parcelable.Creator
        public ReferenceInfo createFromParcel(Parcel in) {
            return new ReferenceInfo(in);
        }

        /* JADX WARN: Can't rename method to resolve collision */
        @Override // android.os.Parcelable.Creator
        public ReferenceInfo[] newArray(int size) {
            return new ReferenceInfo[size];
        }
    };
    private static final String TAG = "ReferenceInfo";
    private MessageContent content;
    private String messageUId;
    private String objectName;
    private String senderId;

    @Override // android.os.Parcelable
    public int describeContents() {
        return 0;
    }

    public ReferenceInfo(JSONObject jsonObj) throws UnsupportedEncodingException {
        if (jsonObj != null) {
            try {
                if (jsonObj.has("senderId")) {
                    setSenderId(jsonObj.optString("senderId"));
                }
                if (jsonObj.has("messageUId")) {
                    setMessageUId(jsonObj.optString("messageUId"));
                }
                if (jsonObj.has("objectName")) {
                    setObjectName(jsonObj.optString("objectName"));
                }
                if (!jsonObj.has("content") || TextUtils.isEmpty(getObjectName())) {
                    return;
                }
                setContent(NativeClient.getInstance().newMessageContent(getObjectName(), ((JSONObject) jsonObj.get("content")).toString().getBytes("UTF-8")));
            } catch (UnsupportedEncodingException e) {
                RLog.e(TAG, "encode UnsupportedEncodingException", e);
            } catch (JSONException e2) {
                RLog.e(TAG, "encode JSONException", e2);
            }
        }
    }

    public ReferenceInfo(String jsonStr) throws UnsupportedEncodingException {
        try {
            JSONObject jSONObject = new JSONObject(jsonStr);
            if (jSONObject.has("senderId")) {
                setSenderId(jSONObject.optString("senderId"));
            }
            if (jSONObject.has("messageUId")) {
                setMessageUId(jSONObject.optString("messageUId"));
            }
            if (jSONObject.has("objectName")) {
                setObjectName(jSONObject.optString("objectName"));
            }
            if (!jSONObject.has("content") || TextUtils.isEmpty(getObjectName())) {
                return;
            }
            setContent(NativeClient.getInstance().newMessageContent(getObjectName(), ((JSONObject) jSONObject.get("content")).toString().getBytes("UTF-8")));
        } catch (UnsupportedEncodingException e) {
            RLog.e(TAG, "encode UnsupportedEncodingException", e);
        } catch (JSONException e2) {
            RLog.e("JSONException", e2.getMessage());
        }
    }

    protected ReferenceInfo(Parcel in) {
        setSenderId(ParcelUtils.readFromParcel(in));
        setMessageUId(ParcelUtils.readFromParcel(in));
        setObjectName(ParcelUtils.readFromParcel(in));
        setContent((MessageContent) ParcelUtils.readFromParcel(in, MessageContent.class));
    }

    @Override // android.os.Parcelable
    public void writeToParcel(Parcel dest, int flags) {
        ParcelUtils.writeToParcel(dest, this.senderId);
        ParcelUtils.writeToParcel(dest, this.messageUId);
        ParcelUtils.writeToParcel(dest, this.objectName);
        ParcelUtils.writeToParcel(dest, this.content);
    }

    public String getSenderId() {
        return this.senderId;
    }

    public String getMessageUId() {
        return this.messageUId;
    }

    public String getObjectName() {
        return this.objectName;
    }

    public MessageContent getContent() {
        return this.content;
    }

    public void setSenderId(String senderId) {
        this.senderId = senderId;
    }

    public void setMessageUId(String messageUId) {
        this.messageUId = messageUId;
    }

    public void setObjectName(String objectName) {
        this.objectName = objectName;
    }

    public void setContent(MessageContent content) {
        this.content = content;
    }
}
