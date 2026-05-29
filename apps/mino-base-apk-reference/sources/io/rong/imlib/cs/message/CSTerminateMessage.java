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

@MessageTag(flag = 0, value = "RC:CsEnd")
/* loaded from: classes2.dex */
public class CSTerminateMessage extends MessageContent {
    public static final Parcelable.Creator<CSTerminateMessage> CREATOR = new Parcelable.Creator<CSTerminateMessage>() { // from class: io.rong.imlib.cs.message.CSTerminateMessage.1
        /* JADX WARN: Can't rename method to resolve collision */
        @Override // android.os.Parcelable.Creator
        public CSTerminateMessage createFromParcel(Parcel source) {
            return new CSTerminateMessage(source);
        }

        /* JADX WARN: Can't rename method to resolve collision */
        @Override // android.os.Parcelable.Creator
        public CSTerminateMessage[] newArray(int size) {
            return new CSTerminateMessage[size];
        }
    };
    private static final String TAG = "CSTerminateMessage";
    private int code;
    private String msg;
    private String sid;

    @Override // android.os.Parcelable
    public int describeContents() {
        return 0;
    }

    @Override // io.rong.imlib.model.MessageContent
    public byte[] encode() {
        return new byte[0];
    }

    public CSTerminateMessage() {
    }

    public static CSTerminateMessage obtain() {
        return new CSTerminateMessage();
    }

    public CSTerminateMessage(byte[] content) {
        if (content == null) {
            RLog.e(TAG, "data is null ");
            return;
        }
        try {
            JSONObject jSONObject = new JSONObject(new String(content, StandardCharsets.UTF_8));
            super.parseBaseJsonObject(jSONObject);
            this.code = jSONObject.optInt("code");
            this.msg = jSONObject.optString("msg");
            this.sid = jSONObject.optString(CmcdConfiguration.KEY_SESSION_ID);
        } catch (JSONException e) {
            RLog.e(TAG, "JSONException " + e.getMessage());
        }
    }

    @Override // android.os.Parcelable
    public void writeToParcel(Parcel dest, int flags) {
        super.writeToBaseInfoParcel(dest);
        ParcelUtils.writeToParcel(dest, Integer.valueOf(this.code));
        ParcelUtils.writeToParcel(dest, this.msg);
        ParcelUtils.writeToParcel(dest, this.sid);
    }

    public CSTerminateMessage(Parcel in) {
        super.readFromBaseInfoParcel(in);
        this.code = ParcelUtils.readIntFromParcel(in).intValue();
        this.msg = ParcelUtils.readFromParcel(in);
        this.sid = ParcelUtils.readFromParcel(in);
    }

    public String getsid() {
        return this.sid;
    }

    public int getCode() {
        return this.code;
    }

    public String getMsg() {
        return this.msg;
    }
}
