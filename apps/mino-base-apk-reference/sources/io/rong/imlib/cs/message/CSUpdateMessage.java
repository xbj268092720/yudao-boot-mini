package io.rong.imlib.cs.message;

import android.os.Parcel;
import android.os.Parcelable;
import androidx.media3.exoplayer.upstream.CmcdConfiguration;
import io.rong.common.ParcelUtils;
import io.rong.common.rlog.RLog;
import io.rong.imlib.MessageTag;
import io.rong.imlib.model.MessageContent;
import java.nio.charset.StandardCharsets;
import org.json.JSONException;
import org.json.JSONObject;

@MessageTag(flag = 0, value = "RC:CsUpdate")
/* loaded from: classes2.dex */
public class CSUpdateMessage extends MessageContent {
    public static final Parcelable.Creator<CSUpdateMessage> CREATOR = new Parcelable.Creator<CSUpdateMessage>() { // from class: io.rong.imlib.cs.message.CSUpdateMessage.1
        /* JADX WARN: Can't rename method to resolve collision */
        @Override // android.os.Parcelable.Creator
        public CSUpdateMessage createFromParcel(Parcel source) {
            return new CSUpdateMessage(source);
        }

        /* JADX WARN: Can't rename method to resolve collision */
        @Override // android.os.Parcelable.Creator
        public CSUpdateMessage[] newArray(int size) {
            return new CSUpdateMessage[size];
        }
    };
    private static final String TAG = "CSUpdateMessage";
    private String serviceStatus;
    private String sid;

    @Override // android.os.Parcelable
    public int describeContents() {
        return 0;
    }

    public CSUpdateMessage() {
    }

    public static CSUpdateMessage obtain(String sid, String serviceStatus) {
        CSUpdateMessage cSUpdateMessage = new CSUpdateMessage();
        cSUpdateMessage.sid = sid;
        cSUpdateMessage.serviceStatus = serviceStatus;
        return cSUpdateMessage;
    }

    @Override // io.rong.imlib.model.MessageContent
    public byte[] encode() throws JSONException {
        JSONObject baseJsonObject = super.getBaseJsonObject();
        try {
            baseJsonObject.put(CmcdConfiguration.KEY_SESSION_ID, this.sid);
            baseJsonObject.put("serviceStatus", this.serviceStatus);
        } catch (JSONException e) {
            RLog.e(TAG, "JSONException " + e.getMessage());
        }
        return baseJsonObject.toString().getBytes(StandardCharsets.UTF_8);
    }

    public CSUpdateMessage(byte[] data) {
        if (data == null) {
            RLog.e(TAG, "data is null ");
            return;
        }
        try {
            JSONObject jSONObject = new JSONObject(new String(data, StandardCharsets.UTF_8));
            super.parseBaseJsonObject(jSONObject);
            this.sid = jSONObject.optString(CmcdConfiguration.KEY_SESSION_ID);
            this.serviceStatus = jSONObject.optString("serviceStatus");
        } catch (JSONException e) {
            RLog.e(TAG, "JSONException " + e.getMessage());
        }
    }

    @Override // android.os.Parcelable
    public void writeToParcel(Parcel dest, int flags) {
        super.writeToBaseInfoParcel(dest);
        ParcelUtils.writeToParcel(dest, this.sid);
        ParcelUtils.writeToParcel(dest, this.serviceStatus);
    }

    public CSUpdateMessage(Parcel in) {
        super.readFromBaseInfoParcel(in);
        this.sid = ParcelUtils.readFromParcel(in);
        this.serviceStatus = ParcelUtils.readFromParcel(in);
    }

    public String getSid() {
        return this.sid;
    }

    public String getServiceStatus() {
        return this.serviceStatus;
    }
}
