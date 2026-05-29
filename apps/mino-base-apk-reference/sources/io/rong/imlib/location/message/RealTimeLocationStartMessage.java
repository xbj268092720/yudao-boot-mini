package io.rong.imlib.location.message;

import android.os.Parcel;
import android.os.Parcelable;
import io.rong.common.rlog.RLog;
import io.rong.imlib.MessageTag;
import io.rong.imlib.model.MessageContent;
import java.nio.charset.StandardCharsets;
import org.json.JSONException;
import org.json.JSONObject;

@MessageTag(flag = 3, value = "RC:RLStart")
/* loaded from: classes.dex */
public class RealTimeLocationStartMessage extends MessageContent {
    public static final Parcelable.Creator<RealTimeLocationStartMessage> CREATOR = new Parcelable.Creator<RealTimeLocationStartMessage>() { // from class: io.rong.imlib.location.message.RealTimeLocationStartMessage.1
        /* JADX WARN: Can't rename method to resolve collision */
        @Override // android.os.Parcelable.Creator
        public RealTimeLocationStartMessage createFromParcel(Parcel source) {
            return new RealTimeLocationStartMessage(source);
        }

        /* JADX WARN: Can't rename method to resolve collision */
        @Override // android.os.Parcelable.Creator
        public RealTimeLocationStartMessage[] newArray(int size) {
            return new RealTimeLocationStartMessage[size];
        }
    };
    private static final String TAG = "RealTimeLocationStartMessage";
    private String content;

    @Override // android.os.Parcelable
    public int describeContents() {
        return 0;
    }

    public RealTimeLocationStartMessage(String content) {
        this.content = content;
    }

    public static RealTimeLocationStartMessage obtain(String content) {
        return new RealTimeLocationStartMessage(content);
    }

    @Override // io.rong.imlib.model.MessageContent
    public byte[] encode() throws JSONException {
        JSONObject baseJsonObject = super.getBaseJsonObject();
        try {
            baseJsonObject.put("content", this.content);
        } catch (JSONException e) {
            RLog.e(TAG, "encode JSONException", e);
        }
        return baseJsonObject.toString().getBytes(StandardCharsets.UTF_8);
    }

    public RealTimeLocationStartMessage(byte[] data) {
        this.content = "";
        try {
            JSONObject jSONObject = new JSONObject(new String(data, StandardCharsets.UTF_8));
            super.parseBaseJsonObject(jSONObject);
            if (jSONObject.has("content")) {
                this.content = jSONObject.optString("content");
            }
        } catch (JSONException e) {
            RLog.e(TAG, "JSONException " + e.getMessage());
        }
    }

    @Override // android.os.Parcelable
    public void writeToParcel(Parcel dest, int flags) {
        super.writeToBaseInfoParcel(dest);
        dest.writeString(this.content);
    }

    private RealTimeLocationStartMessage(Parcel in) {
        this.content = "";
        super.readFromBaseInfoParcel(in);
        this.content = in.readString();
    }

    public String getContent() {
        return this.content;
    }
}
