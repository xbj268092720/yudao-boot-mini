package io.rong.message;

import android.os.Parcel;
import android.os.Parcelable;
import android.text.TextUtils;
import io.rong.common.ParcelUtils;
import io.rong.common.rlog.RLog;
import io.rong.imlib.MessageTag;
import io.rong.imlib.model.MessageContent;
import io.rong.push.common.PushConst;
import java.io.UnsupportedEncodingException;
import org.json.JSONException;
import org.json.JSONObject;

@MessageTag(flag = 1, value = "RC:InfoNtf")
/* loaded from: classes3.dex */
public class InformationNotificationMessage extends MessageContent {
    public static final Parcelable.Creator<InformationNotificationMessage> CREATOR = new Parcelable.Creator<InformationNotificationMessage>() { // from class: io.rong.message.InformationNotificationMessage.1
        /* JADX WARN: Can't rename method to resolve collision */
        @Override // android.os.Parcelable.Creator
        public InformationNotificationMessage createFromParcel(Parcel source) {
            return new InformationNotificationMessage(source);
        }

        /* JADX WARN: Can't rename method to resolve collision */
        @Override // android.os.Parcelable.Creator
        public InformationNotificationMessage[] newArray(int size) {
            return new InformationNotificationMessage[size];
        }
    };
    private static final String TAG = "InformationNotificationMessage";
    private String message;

    @Override // android.os.Parcelable
    public int describeContents() {
        return 0;
    }

    protected InformationNotificationMessage() {
    }

    public InformationNotificationMessage(String message) {
        setMessage(message);
    }

    public static InformationNotificationMessage obtain(String message) {
        InformationNotificationMessage informationNotificationMessage = new InformationNotificationMessage();
        informationNotificationMessage.setMessage(message);
        return informationNotificationMessage;
    }

    @Override // io.rong.imlib.model.MessageContent
    public byte[] encode() throws JSONException {
        JSONObject baseJsonObject = super.getBaseJsonObject();
        try {
            if (!TextUtils.isEmpty(getMessage())) {
                baseJsonObject.put(PushConst.MESSAGE, getMessage());
            }
        } catch (JSONException e) {
            RLog.e(TAG, "JSONException " + e.getMessage());
        }
        try {
            return baseJsonObject.toString().getBytes("UTF-8");
        } catch (UnsupportedEncodingException e2) {
            RLog.e(TAG, "UnsupportedEncodingException", e2);
            return null;
        }
    }

    public InformationNotificationMessage(byte[] data) {
        String str;
        if (data == null) {
            RLog.e(TAG, "data is null ");
            return;
        }
        try {
            str = new String(data, "UTF-8");
        } catch (UnsupportedEncodingException e) {
            RLog.e(TAG, "UnsupportedEncodingException", e);
            str = null;
        }
        try {
            JSONObject jSONObject = new JSONObject(str);
            super.parseBaseJsonObject(jSONObject);
            if (jSONObject.has(PushConst.MESSAGE)) {
                setMessage(jSONObject.optString(PushConst.MESSAGE));
            }
        } catch (JSONException e2) {
            RLog.e(TAG, "JSONException " + e2.getMessage());
        }
    }

    @Override // android.os.Parcelable
    public void writeToParcel(Parcel dest, int flags) {
        super.writeToBaseInfoParcel(dest);
        ParcelUtils.writeToParcel(dest, getMessage());
    }

    public InformationNotificationMessage(Parcel in) {
        super.readFromBaseInfoParcel(in);
        setMessage(ParcelUtils.readFromParcel(in));
    }

    public String getMessage() {
        return this.message;
    }

    public void setMessage(String message) {
        this.message = message;
    }
}
