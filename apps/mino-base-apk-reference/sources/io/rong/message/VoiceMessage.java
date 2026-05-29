package io.rong.message;

import android.net.Uri;
import android.os.Parcel;
import android.os.Parcelable;
import android.text.TextUtils;
import io.rong.common.ParcelUtils;
import io.rong.common.rlog.RLog;
import io.rong.common.utils.StringUtils;
import io.rong.imlib.MessageTag;
import io.rong.imlib.model.MessageContent;
import io.rong.imlib.model.SpeechToTextInfo;
import org.json.JSONException;
import org.json.JSONObject;

@MessageTag(flag = 3, messageHandler = VoiceMessageHandler.class, value = "RC:VcMsg")
/* loaded from: classes3.dex */
public class VoiceMessage extends MessageContent {
    public static final Parcelable.Creator<VoiceMessage> CREATOR = new Parcelable.Creator<VoiceMessage>() { // from class: io.rong.message.VoiceMessage.1
        /* JADX WARN: Can't rename method to resolve collision */
        @Override // android.os.Parcelable.Creator
        public VoiceMessage createFromParcel(Parcel source) {
            return new VoiceMessage(source);
        }

        /* JADX WARN: Can't rename method to resolve collision */
        @Override // android.os.Parcelable.Creator
        public VoiceMessage[] newArray(int size) {
            return new VoiceMessage[size];
        }
    };
    private static final String TAG = "VoiceMessage";
    private String mBase64;
    private int mDuration;
    private Uri mUri;
    private SpeechToTextInfo sttInfo;

    @Override // android.os.Parcelable
    public int describeContents() {
        return 0;
    }

    private VoiceMessage(Uri uri, int duration) {
        setUri(uri);
        setDuration(duration);
    }

    public static VoiceMessage obtain(Uri uri, int duration) {
        return new VoiceMessage(uri, duration);
    }

    @Override // io.rong.imlib.model.MessageContent
    public byte[] encode() throws JSONException {
        JSONObject baseJsonObject = super.getBaseJsonObject();
        try {
            baseJsonObject.put("content", getBase64());
            baseJsonObject.put("duration", getDuration());
        } catch (JSONException e) {
            RLog.e("JSONException", e.getMessage());
        }
        setBase64(null);
        return baseJsonObject.toString().getBytes();
    }

    public VoiceMessage(byte[] data) {
        if (data == null) {
            RLog.e(TAG, "data is null ");
            return;
        }
        String str = new String(data);
        if (!StringUtils.isStrictValidJson(str)) {
            RLog.e(TAG, "jsonStr is not a valid JSON string.");
            return;
        }
        try {
            JSONObject jSONObject = new JSONObject(str);
            super.parseBaseJsonObject(jSONObject);
            if (jSONObject.has("duration")) {
                setDuration(jSONObject.optInt("duration"));
            }
            if (jSONObject.has("content")) {
                setBase64(jSONObject.optString("content"));
            }
        } catch (JSONException e) {
            RLog.e("JSONException", e.getMessage());
        }
    }

    @Override // android.os.Parcelable
    public void writeToParcel(Parcel dest, int flags) {
        super.writeToBaseInfoParcel(dest);
        ParcelUtils.writeToParcel(dest, getUri());
        ParcelUtils.writeToParcel(dest, Integer.valueOf(getDuration()));
        ParcelUtils.writeToParcel(dest, getSttInfo());
    }

    public VoiceMessage(Parcel in) {
        super.readFromBaseInfoParcel(in);
        setUri((Uri) ParcelUtils.readFromParcel(in, Uri.class));
        setDuration(ParcelUtils.readIntFromParcel(in).intValue());
        setSttInfo((SpeechToTextInfo) ParcelUtils.readFromParcel(in, SpeechToTextInfo.class));
    }

    public Uri getUri() {
        return this.mUri;
    }

    public void setUri(Uri uri) {
        this.mUri = uri;
    }

    public int getDuration() {
        return this.mDuration;
    }

    public void setDuration(int duration) {
        this.mDuration = duration;
    }

    public void setSttInfo(SpeechToTextInfo sttInfo) {
        this.sttInfo = sttInfo;
    }

    public SpeechToTextInfo getSttInfo() {
        return this.sttInfo;
    }

    public String getBase64() {
        return this.mBase64;
    }

    public void setBase64(String base64) {
        this.mBase64 = base64;
    }

    public static SpeechToTextInfo jsonToSpeechToTextInfo(String messageUId, String json) {
        SpeechToTextInfo speechToTextInfo = new SpeechToTextInfo(SpeechToTextInfo.SpeechToTextStatus.NOT_CONVERTED, "", false);
        if (TextUtils.isEmpty(json)) {
            return speechToTextInfo;
        }
        try {
            JSONObject jSONObject = new JSONObject(json);
            jSONObject.optString("messageUId");
            return new SpeechToTextInfo(SpeechToTextInfo.SpeechToTextStatus.fromValue(jSONObject.optInt("status", SpeechToTextInfo.SpeechToTextStatus.NOT_CONVERTED.getValue())), jSONObject.optString("text"), jSONObject.optBoolean("visible", false));
        } catch (JSONException e) {
            e.printStackTrace();
            return speechToTextInfo;
        }
    }
}
