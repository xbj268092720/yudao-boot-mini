package io.rong.message;

import android.net.Uri;
import android.os.Parcel;
import android.os.Parcelable;
import android.text.TextUtils;
import io.rong.common.AudioInfoUtils;
import io.rong.common.ParcelUtils;
import io.rong.common.rlog.RLog;
import io.rong.common.utils.StringUtils;
import io.rong.imlib.MessageTag;
import io.rong.imlib.model.SpeechToTextInfo;
import java.nio.charset.StandardCharsets;
import org.json.JSONException;
import org.json.JSONObject;

@MessageTag(flag = 3, messageHandler = HQVoiceMessageHandler.class, value = "RC:HQVCMsg")
/* loaded from: classes3.dex */
public class HQVoiceMessage extends MediaMessageContent {
    public static final Parcelable.Creator<HQVoiceMessage> CREATOR = new Parcelable.Creator<HQVoiceMessage>() { // from class: io.rong.message.HQVoiceMessage.1
        /* JADX WARN: Can't rename method to resolve collision */
        @Override // android.os.Parcelable.Creator
        public HQVoiceMessage createFromParcel(Parcel source) {
            return new HQVoiceMessage(source);
        }

        /* JADX WARN: Can't rename method to resolve collision */
        @Override // android.os.Parcelable.Creator
        public HQVoiceMessage[] newArray(int size) {
            return new HQVoiceMessage[size];
        }
    };
    private static final String TAG = "HQVoiceMessage";
    private String format;
    private int mDuration;
    private int numberOfChannels;
    private int sampleRate;
    private SpeechToTextInfo sttInfo;

    @Override // android.os.Parcelable
    public int describeContents() {
        return 0;
    }

    private HQVoiceMessage(Uri uri, int duration) {
        setLocalPath(uri);
        this.mDuration = duration;
    }

    public static HQVoiceMessage obtain(Uri uri, int duration) {
        return new HQVoiceMessage(uri, duration);
    }

    @Override // io.rong.imlib.model.MessageContent
    public byte[] encode() throws JSONException {
        JSONObject baseJsonObject = super.getBaseJsonObject();
        try {
            if (!TextUtils.isEmpty(getName())) {
                baseJsonObject.put("name", getName());
            }
            if (getLocalPath() != null) {
                baseJsonObject.put("localPath", getLocalPath().toString());
            }
            if (getMediaUrl() != null) {
                baseJsonObject.put("remoteUrl", getMediaUrl().toString());
            }
            baseJsonObject.put("duration", this.mDuration);
            baseJsonObject.put("numberOfChannels", this.numberOfChannels);
            baseJsonObject.put(AudioInfoUtils.KEY_SAMPLE_RATE, this.sampleRate);
            baseJsonObject.put(AudioInfoUtils.KEY_FORMAT, this.format);
        } catch (JSONException e) {
            RLog.e(TAG, "JSONException " + e.getMessage());
        }
        return baseJsonObject.toString().getBytes(StandardCharsets.UTF_8);
    }

    public HQVoiceMessage(byte[] data) {
        if (data == null) {
            RLog.e(TAG, "data is null ");
            return;
        }
        String str = new String(data, StandardCharsets.UTF_8);
        if (!StringUtils.isStrictValidJson(str)) {
            RLog.e(TAG, "jsonStr is not a valid JSON string.");
            return;
        }
        try {
            JSONObject jSONObject = new JSONObject(str);
            super.parseBaseJsonObject(jSONObject);
            if (jSONObject.has("name")) {
                setName(jSONObject.optString("name"));
            }
            if (jSONObject.has("localPath")) {
                setLocalPath(Uri.parse(jSONObject.optString("localPath")));
            }
            if (jSONObject.has("remoteUrl")) {
                setFileUrl(Uri.parse(jSONObject.optString("remoteUrl")));
            }
            if (jSONObject.has("duration")) {
                setDuration(jSONObject.optInt("duration"));
            }
            if (jSONObject.has("numberOfChannels")) {
                setNumberOfChannels(jSONObject.optInt("numberOfChannels"));
            }
            if (jSONObject.has(AudioInfoUtils.KEY_SAMPLE_RATE)) {
                setSampleRate(jSONObject.optInt(AudioInfoUtils.KEY_SAMPLE_RATE));
            }
            if (jSONObject.has(AudioInfoUtils.KEY_FORMAT)) {
                setFormat(jSONObject.optString(AudioInfoUtils.KEY_FORMAT));
            }
        } catch (JSONException e) {
            RLog.e(TAG, "JSONException " + e.getMessage());
        }
    }

    @Override // android.os.Parcelable
    public void writeToParcel(Parcel dest, int flags) {
        super.writeToBaseInfoParcel(dest);
        ParcelUtils.writeToParcel(dest, getName());
        ParcelUtils.writeToParcel(dest, getLocalPath());
        ParcelUtils.writeToParcel(dest, getFileUrl());
        ParcelUtils.writeToParcel(dest, Integer.valueOf(getDuration()));
        ParcelUtils.writeToParcel(dest, getSttInfo());
        ParcelUtils.writeToParcel(dest, Integer.valueOf(getNumberOfChannels()));
        ParcelUtils.writeToParcel(dest, Integer.valueOf(getSampleRate()));
        ParcelUtils.writeToParcel(dest, getFormat());
    }

    public HQVoiceMessage(Parcel in) {
        super.readFromBaseInfoParcel(in);
        setName(ParcelUtils.readFromParcel(in));
        setLocalPath((Uri) ParcelUtils.readFromParcel(in, Uri.class));
        setFileUrl((Uri) ParcelUtils.readFromParcel(in, Uri.class));
        setDuration(ParcelUtils.readIntFromParcel(in).intValue());
        setSttInfo((SpeechToTextInfo) ParcelUtils.readFromParcel(in, SpeechToTextInfo.class));
        setNumberOfChannels(ParcelUtils.readIntFromParcel(in).intValue());
        setSampleRate(ParcelUtils.readIntFromParcel(in).intValue());
        setFormat(ParcelUtils.readFromParcel(in));
    }

    public int getDuration() {
        return this.mDuration;
    }

    public void setDuration(int duration) {
        this.mDuration = duration;
    }

    public int getmDuration() {
        return this.mDuration;
    }

    public void setmDuration(int mDuration) {
        this.mDuration = mDuration;
    }

    public void setSttInfo(SpeechToTextInfo sttInfo) {
        this.sttInfo = sttInfo;
    }

    public SpeechToTextInfo getSttInfo() {
        return this.sttInfo;
    }

    public int getNumberOfChannels() {
        return this.numberOfChannels;
    }

    public void setNumberOfChannels(int numberOfChannels) {
        this.numberOfChannels = numberOfChannels;
    }

    public int getSampleRate() {
        return this.sampleRate;
    }

    public void setSampleRate(int sampleRate) {
        this.sampleRate = sampleRate;
    }

    public String getFormat() {
        return this.format;
    }

    public void setFormat(String format) {
        this.format = format;
    }

    public Uri getFileUrl() {
        return getMediaUrl();
    }

    public void setFileUrl(Uri uri) {
        setMediaUrl(uri);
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
