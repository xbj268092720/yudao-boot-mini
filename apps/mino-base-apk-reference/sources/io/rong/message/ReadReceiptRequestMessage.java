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

@MessageTag(flag = 0, value = "RC:RRReqMsg")
/* loaded from: classes3.dex */
public class ReadReceiptRequestMessage extends MessageContent {
    public static final Parcelable.Creator<ReadReceiptRequestMessage> CREATOR = new Parcelable.Creator<ReadReceiptRequestMessage>() { // from class: io.rong.message.ReadReceiptRequestMessage.1
        /* JADX WARN: Can't rename method to resolve collision */
        @Override // android.os.Parcelable.Creator
        public ReadReceiptRequestMessage createFromParcel(Parcel source) {
            return new ReadReceiptRequestMessage(source);
        }

        /* JADX WARN: Can't rename method to resolve collision */
        @Override // android.os.Parcelable.Creator
        public ReadReceiptRequestMessage[] newArray(int size) {
            return new ReadReceiptRequestMessage[size];
        }
    };
    private static final String TAG = "ReadReceiptRequestMessage";
    private String mMessageUId;

    @Override // android.os.Parcelable
    public int describeContents() {
        return 0;
    }

    public ReadReceiptRequestMessage(String uId) {
        this.mMessageUId = uId;
    }

    @Override // io.rong.imlib.model.MessageContent
    public byte[] encode() throws JSONException {
        JSONObject baseJsonObject = super.getBaseJsonObject();
        try {
            if (!TextUtils.isEmpty(this.mMessageUId)) {
                baseJsonObject.put("messageUId", this.mMessageUId);
            }
        } catch (JSONException e) {
            RLog.e(TAG, "JSONException " + e.getMessage());
        }
        return baseJsonObject.toString().getBytes(StandardCharsets.UTF_8);
    }

    public ReadReceiptRequestMessage(byte[] data) {
        if (data == null) {
            RLog.e(TAG, "data is null ");
            return;
        }
        try {
            JSONObject jSONObject = new JSONObject(new String(data, StandardCharsets.UTF_8));
            super.parseBaseJsonObject(jSONObject);
            if (jSONObject.has("messageUId")) {
                this.mMessageUId = jSONObject.optString("messageUId");
            }
        } catch (JSONException e) {
            RLog.e(TAG, e.getMessage());
        }
    }

    @Override // android.os.Parcelable
    public void writeToParcel(Parcel dest, int flags) {
        super.writeToBaseInfoParcel(dest);
        ParcelUtils.writeToParcel(dest, this.mMessageUId);
    }

    public ReadReceiptRequestMessage(Parcel in) {
        super.readFromBaseInfoParcel(in);
        this.mMessageUId = ParcelUtils.readFromParcel(in);
    }

    public String getMessageUId() {
        return this.mMessageUId;
    }
}
