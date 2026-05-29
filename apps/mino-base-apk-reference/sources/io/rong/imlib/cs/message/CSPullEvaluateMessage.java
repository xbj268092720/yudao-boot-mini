package io.rong.imlib.cs.message;

import android.os.Parcel;
import android.os.Parcelable;
import io.rong.common.ParcelUtils;
import io.rong.common.rlog.RLog;
import io.rong.imlib.MessageTag;
import io.rong.imlib.model.MessageContent;
import java.nio.charset.StandardCharsets;
import org.json.JSONException;
import org.json.JSONObject;

@MessageTag(flag = 0, value = "RC:CsPullEva")
/* loaded from: classes2.dex */
public class CSPullEvaluateMessage extends MessageContent {
    public static final Parcelable.Creator<CSPullEvaluateMessage> CREATOR = new Parcelable.Creator<CSPullEvaluateMessage>() { // from class: io.rong.imlib.cs.message.CSPullEvaluateMessage.1
        /* JADX WARN: Can't rename method to resolve collision */
        @Override // android.os.Parcelable.Creator
        public CSPullEvaluateMessage createFromParcel(Parcel source) {
            return new CSPullEvaluateMessage(source);
        }

        /* JADX WARN: Can't rename method to resolve collision */
        @Override // android.os.Parcelable.Creator
        public CSPullEvaluateMessage[] newArray(int size) {
            return new CSPullEvaluateMessage[size];
        }
    };
    private static final String TAG = "CSPullEvaluateMessage";
    private String msgId;

    @Override // android.os.Parcelable
    public int describeContents() {
        return 0;
    }

    @Override // io.rong.imlib.model.MessageContent
    public byte[] encode() {
        return new byte[0];
    }

    public CSPullEvaluateMessage() {
    }

    public static CSPullEvaluateMessage obtain() {
        return new CSPullEvaluateMessage();
    }

    public CSPullEvaluateMessage(byte[] content) {
        if (content == null) {
            RLog.e(TAG, "data is null ");
            return;
        }
        try {
            JSONObject jSONObject = new JSONObject(new String(content, StandardCharsets.UTF_8));
            super.parseBaseJsonObject(jSONObject);
            this.msgId = jSONObject.getString("msgId");
        } catch (JSONException e) {
            RLog.e(TAG, "JSONException" + e.getMessage());
        }
    }

    @Override // android.os.Parcelable
    public void writeToParcel(Parcel dest, int flags) {
        super.writeToBaseInfoParcel(dest);
        ParcelUtils.writeToParcel(dest, this.msgId);
    }

    public CSPullEvaluateMessage(Parcel in) {
        super.readFromBaseInfoParcel(in);
        this.msgId = ParcelUtils.readFromParcel(in);
    }

    public String getMsgId() {
        return this.msgId;
    }
}
