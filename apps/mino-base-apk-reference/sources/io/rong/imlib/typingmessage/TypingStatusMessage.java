package io.rong.imlib.typingmessage;

import android.os.Parcel;
import android.os.Parcelable;
import android.text.TextUtils;
import io.rong.common.ParcelUtils;
import io.rong.common.rlog.RLog;
import io.rong.imlib.MessageTag;
import io.rong.message.StatusMessage;
import java.nio.charset.StandardCharsets;
import org.json.JSONException;
import org.json.JSONObject;

@MessageTag(flag = 16, value = "RC:TypSts")
/* loaded from: classes3.dex */
public class TypingStatusMessage extends StatusMessage {
    public static final Parcelable.Creator<TypingStatusMessage> CREATOR = new Parcelable.Creator<TypingStatusMessage>() { // from class: io.rong.imlib.typingmessage.TypingStatusMessage.1
        /* JADX WARN: Can't rename method to resolve collision */
        @Override // android.os.Parcelable.Creator
        public TypingStatusMessage createFromParcel(Parcel source) {
            return new TypingStatusMessage(source);
        }

        /* JADX WARN: Can't rename method to resolve collision */
        @Override // android.os.Parcelable.Creator
        public TypingStatusMessage[] newArray(int size) {
            return new TypingStatusMessage[size];
        }
    };
    private static final String TAG = "TypingStatusMessage";
    private String data;
    private String typingContentType;

    @Override // android.os.Parcelable
    public int describeContents() {
        return 0;
    }

    public String getTypingContentType() {
        return this.typingContentType;
    }

    public void setTypingContentType(String typingContentType) {
        this.typingContentType = typingContentType;
    }

    public String getData() {
        return this.data;
    }

    public void setData(String data) {
        this.data = data;
    }

    public TypingStatusMessage(String type, String data) {
        setTypingContentType(type);
        setData(data);
    }

    public TypingStatusMessage(byte[] data) {
        if (data == null || data.length == 0) {
            return;
        }
        try {
            JSONObject jSONObject = new JSONObject(new String(data, StandardCharsets.UTF_8));
            if (jSONObject.has("typingContentType")) {
                setTypingContentType(jSONObject.getString("typingContentType"));
            }
            if (jSONObject.has("data")) {
                setData(jSONObject.getString("data"));
            }
        } catch (JSONException e) {
            RLog.e(TAG, "TypingStatusMessage " + e.getMessage());
        }
    }

    public TypingStatusMessage(Parcel in) {
        setTypingContentType(ParcelUtils.readFromParcel(in));
        setData(ParcelUtils.readFromParcel(in));
    }

    public TypingStatusMessage() {
    }

    @Override // io.rong.imlib.model.MessageContent
    public byte[] encode() throws JSONException {
        JSONObject jSONObject = new JSONObject();
        try {
            jSONObject.put("typingContentType", getTypingContentType());
            if (!TextUtils.isEmpty(getData())) {
                jSONObject.put("data", getData());
            }
        } catch (JSONException e) {
            RLog.e(TAG, "JSONException " + e.getMessage());
        }
        return jSONObject.toString().getBytes(StandardCharsets.UTF_8);
    }

    @Override // android.os.Parcelable
    public void writeToParcel(Parcel dest, int flags) {
        ParcelUtils.writeToParcel(dest, getTypingContentType());
        ParcelUtils.writeToParcel(dest, getData());
    }
}
