package io.rong.imlib.cs.message;

import android.os.Parcel;
import android.os.Parcelable;
import io.rong.common.ParcelUtils;
import io.rong.common.rlog.RLog;
import io.rong.imlib.MessageTag;
import io.rong.imlib.model.MessageContent;
import java.nio.charset.StandardCharsets;
import org.json.JSONArray;
import org.json.JSONException;
import org.json.JSONObject;

@MessageTag(flag = 0, value = "RC:CsChaR")
/* loaded from: classes2.dex */
public class CSChangeModeResponseMessage extends MessageContent {
    public static final Parcelable.Creator<CSChangeModeResponseMessage> CREATOR = new Parcelable.Creator<CSChangeModeResponseMessage>() { // from class: io.rong.imlib.cs.message.CSChangeModeResponseMessage.1
        /* JADX WARN: Can't rename method to resolve collision */
        @Override // android.os.Parcelable.Creator
        public CSChangeModeResponseMessage createFromParcel(Parcel source) {
            return new CSChangeModeResponseMessage(source);
        }

        /* JADX WARN: Can't rename method to resolve collision */
        @Override // android.os.Parcelable.Creator
        public CSChangeModeResponseMessage[] newArray(int size) {
            return new CSChangeModeResponseMessage[size];
        }
    };
    private static final String TAG = "CSChangeModeResponseMessage";
    private int code;
    private String errMsg;
    private String evaluation;
    private int status;

    @Override // android.os.Parcelable
    public int describeContents() {
        return 0;
    }

    @Override // io.rong.imlib.model.MessageContent
    public byte[] encode() {
        return new byte[0];
    }

    public CSChangeModeResponseMessage() {
    }

    public static CSChangeModeResponseMessage obtain() {
        return new CSChangeModeResponseMessage();
    }

    public CSChangeModeResponseMessage(byte[] data) throws JSONException {
        if (data == null) {
            RLog.e(TAG, "data is null ");
            return;
        }
        try {
            JSONObject jSONObject = new JSONObject(new String(data, StandardCharsets.UTF_8));
            super.parseBaseJsonObject(jSONObject);
            this.code = jSONObject.optInt("code");
            this.errMsg = jSONObject.optString("msg");
            if (jSONObject.has("data")) {
                JSONObject jSONObject2 = jSONObject.getJSONObject("data");
                this.status = jSONObject2.optInt("status");
                if (jSONObject2.has("satisfaction")) {
                    JSONArray jSONArray = jSONObject2.getJSONArray("satisfaction");
                    JSONObject jSONObject3 = new JSONObject();
                    JSONObject jSONObject4 = new JSONObject();
                    jSONObject4.put("satisfaction", jSONArray);
                    jSONObject3.put("evaluation", jSONObject4);
                    this.evaluation = jSONObject3.toString();
                }
            }
        } catch (JSONException e) {
            e.printStackTrace();
        }
    }

    @Override // android.os.Parcelable
    public void writeToParcel(Parcel dest, int flags) {
        super.writeToBaseInfoParcel(dest);
        ParcelUtils.writeToParcel(dest, Integer.valueOf(this.code));
        ParcelUtils.writeToParcel(dest, Integer.valueOf(this.status));
        ParcelUtils.writeToParcel(dest, this.errMsg);
        ParcelUtils.writeToParcel(dest, this.evaluation);
    }

    public CSChangeModeResponseMessage(Parcel in) {
        super.readFromBaseInfoParcel(in);
        this.code = ParcelUtils.readIntFromParcel(in).intValue();
        this.status = ParcelUtils.readIntFromParcel(in).intValue();
        this.errMsg = ParcelUtils.readFromParcel(in);
        this.evaluation = ParcelUtils.readFromParcel(in);
    }

    public int getResult() {
        return this.code;
    }

    public String getErrMsg() {
        return this.errMsg;
    }

    public int getStatus() {
        return this.status;
    }

    public String getEvaluation() {
        return this.evaluation;
    }
}
