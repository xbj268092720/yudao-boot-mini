package io.rong.imlib.model;

import android.os.Parcel;
import android.os.Parcelable;
import android.text.TextUtils;
import io.rong.common.rlog.RLog;
import io.rong.imlib.model.AndroidConfig;
import org.json.JSONArray;
import org.json.JSONException;
import org.json.JSONObject;

/* loaded from: classes3.dex */
public class MessagePushConfig implements Parcelable {
    public static final String CHANNEL_ID = "channelId";
    public static final Parcelable.Creator<MessagePushConfig> CREATOR = new Parcelable.Creator<MessagePushConfig>() { // from class: io.rong.imlib.model.MessagePushConfig.1
        /* JADX WARN: Can't rename method to resolve collision */
        @Override // android.os.Parcelable.Creator
        public MessagePushConfig createFromParcel(Parcel source) {
            return new MessagePushConfig(source);
        }

        /* JADX WARN: Can't rename method to resolve collision */
        @Override // android.os.Parcelable.Creator
        public MessagePushConfig[] newArray(int size) {
            return new MessagePushConfig[size];
        }
    };
    public static final String TAG = "MessagePushConfig";
    private AndroidConfig androidConfig;
    private boolean disablePushTitle;
    private boolean forceShowDetailContent;
    private HarmonyConfig harmonyConfig;
    private IOSConfig iOSConfig;
    private String pushContent;
    private String pushData;
    private String pushTitle;
    private String templateId;

    @Override // android.os.Parcelable
    public int describeContents() {
        return 0;
    }

    public MessagePushConfig() {
    }

    protected MessagePushConfig(Parcel in) {
        this.disablePushTitle = in.readByte() != 0;
        this.pushTitle = in.readString();
        this.pushContent = in.readString();
        this.pushData = in.readString();
        this.templateId = in.readString();
        this.forceShowDetailContent = in.readByte() != 0;
        this.iOSConfig = (IOSConfig) in.readParcelable(IOSConfig.class.getClassLoader());
        this.androidConfig = (AndroidConfig) in.readParcelable(AndroidConfig.class.getClassLoader());
        this.harmonyConfig = (HarmonyConfig) in.readParcelable(HarmonyConfig.class.getClassLoader());
    }

    public String getTemplateId() {
        return this.templateId;
    }

    public void setTemplateId(String templateId) {
        this.templateId = templateId;
    }

    public String getPushTitle() {
        String str = this.pushTitle;
        if (str != null) {
            return str.trim();
        }
        return null;
    }

    public void setPushTitle(String pushTitle) {
        this.pushTitle = pushTitle;
    }

    public String getPushContent() {
        return this.pushContent;
    }

    public void setPushContent(String pushContent) {
        this.pushContent = pushContent;
    }

    public String getPushData() {
        return this.pushData;
    }

    public void setPushData(String pushData) {
        this.pushData = pushData;
    }

    public boolean isForceShowDetailContent() {
        return this.forceShowDetailContent;
    }

    public void setForceShowDetailContent(boolean forceShowDetailContent) {
        this.forceShowDetailContent = forceShowDetailContent;
    }

    public IOSConfig getIOSConfig() {
        return this.iOSConfig;
    }

    public void setIOSConfig(IOSConfig iOSConfig) {
        this.iOSConfig = iOSConfig;
    }

    public AndroidConfig getAndroidConfig() {
        return this.androidConfig;
    }

    public void setAndroidConfig(AndroidConfig androidConfig) {
        this.androidConfig = androidConfig;
    }

    public HarmonyConfig getHarmonyConfig() {
        return this.harmonyConfig;
    }

    public void setHarmonyConfig(HarmonyConfig harmonyConfig) {
        this.harmonyConfig = harmonyConfig;
    }

    public boolean isDisablePushTitle() {
        return this.disablePushTitle;
    }

    public void setDisablePushTitle(boolean disablePushTitle) {
        this.disablePushTitle = disablePushTitle;
    }

    @Override // android.os.Parcelable
    public void writeToParcel(Parcel parcel, int i) {
        parcel.writeByte(this.disablePushTitle ? (byte) 1 : (byte) 0);
        parcel.writeString(this.pushTitle);
        parcel.writeString(this.pushContent);
        parcel.writeString(this.pushData);
        parcel.writeString(this.templateId);
        parcel.writeByte(this.forceShowDetailContent ? (byte) 1 : (byte) 0);
        parcel.writeParcelable(this.iOSConfig, i);
        parcel.writeParcelable(this.androidConfig, i);
        parcel.writeParcelable(this.harmonyConfig, i);
    }

    public String toString() {
        return "MessagePushConfig{ disablePushTitle=" + this.disablePushTitle + ", pushTitle='" + this.pushTitle + "', pushContent='" + this.pushContent + "', pushData='" + this.pushData + "', templateId='" + this.templateId + "', forceShowDetailContent=" + this.forceShowDetailContent + ", iOSConfig=" + this.iOSConfig + ", androidConfig=" + this.androidConfig + ", harmonyConfig=" + this.harmonyConfig + '}';
    }

    public String channelToJson() {
        JSONObject json;
        JSONObject json2;
        JSONArray jSONArray = new JSONArray();
        AndroidConfig androidConfig = this.androidConfig;
        if (androidConfig != null) {
            JSONArray json3 = androidConfig.toJson();
            for (int i = 0; i < json3.length(); i++) {
                try {
                    jSONArray.put(json3.get(i));
                } catch (JSONException e) {
                    e.printStackTrace();
                }
            }
        }
        IOSConfig iOSConfig = this.iOSConfig;
        if (iOSConfig != null && (json2 = iOSConfig.toJson()) != null) {
            jSONArray.put(json2);
        }
        HarmonyConfig harmonyConfig = this.harmonyConfig;
        if (harmonyConfig != null && (json = harmonyConfig.toJson()) != null) {
            jSONArray.put(json);
        }
        return jSONArray.toString();
    }

    public void setChannelFromJson(String jsonStr) throws JSONException {
        String str;
        String str2;
        HarmonyConfig harmonyConfig;
        String str3 = "interruption-level";
        String str4 = HarmonyConfig.ChannelKey;
        try {
            if (TextUtils.isEmpty(jsonStr)) {
                RLog.e(TAG, "setChannelFromJson jsonStr is null");
                return;
            }
            JSONArray jSONArray = new JSONArray(jsonStr);
            AndroidConfig androidConfig = new AndroidConfig();
            IOSConfig iOSConfig = new IOSConfig();
            HarmonyConfig harmonyConfig2 = new HarmonyConfig();
            int i = 0;
            while (i < jSONArray.length()) {
                try {
                    JSONObject jSONObject = jSONArray.getJSONObject(i);
                    JSONArray jSONArray2 = jSONArray;
                    int i2 = i;
                    HarmonyConfig harmonyConfig3 = harmonyConfig2;
                    String str5 = str4;
                    String str6 = str3;
                    if (jSONObject.has(AndroidConfig.ChannelKey.HW.getKey())) {
                        JSONObject jSONObject2 = jSONObject.getJSONObject(AndroidConfig.ChannelKey.HW.getKey());
                        if (jSONObject2.has("channelId")) {
                            androidConfig.setChannelIdHW(jSONObject2.getString("channelId"));
                        }
                        if (jSONObject2.has("image")) {
                            androidConfig.setImageUrlHW(jSONObject2.getString("image"));
                        }
                        if (jSONObject2.has("importance")) {
                            androidConfig.setImportanceHW(AndroidConfig.ImportanceHW.getImportanceHW(jSONObject2.getString("importance")));
                        }
                        if (jSONObject2.has("category")) {
                            androidConfig.setCategoryHW(jSONObject2.getString("category"));
                        }
                    } else if (jSONObject.has(AndroidConfig.ChannelKey.MI.getKey())) {
                        JSONObject jSONObject3 = jSONObject.getJSONObject(AndroidConfig.ChannelKey.MI.getKey());
                        if (jSONObject3.has("channelId")) {
                            androidConfig.setChannelIdMi(jSONObject3.getString("channelId"));
                        }
                        if (jSONObject3.has("large_icon_uri")) {
                            androidConfig.setImageUrlMi(jSONObject3.getString("large_icon_uri"));
                        }
                    } else if (jSONObject.has(AndroidConfig.ChannelKey.OPPO.getKey())) {
                        JSONObject jSONObject4 = jSONObject.getJSONObject(AndroidConfig.ChannelKey.OPPO.getKey());
                        if (jSONObject4.has("channelId")) {
                            androidConfig.setChannelIdOPPO(jSONObject4.getString("channelId"));
                        }
                    } else if (jSONObject.has(AndroidConfig.ChannelKey.VIVO.getKey())) {
                        JSONObject jSONObject5 = jSONObject.getJSONObject(AndroidConfig.ChannelKey.VIVO.getKey());
                        if (jSONObject5.has("classification")) {
                            androidConfig.setTypeVivo(jSONObject5.getString("classification"));
                        }
                        if (jSONObject5.has("category")) {
                            androidConfig.setCategoryVivo(jSONObject5.getString("category"));
                        }
                    } else if (jSONObject.has(AndroidConfig.ChannelKey.FCM.getKey())) {
                        JSONObject jSONObject6 = jSONObject.getJSONObject(AndroidConfig.ChannelKey.FCM.getKey());
                        if (jSONObject6.has("collapse_key")) {
                            androidConfig.setCollapseKeyFCM(jSONObject6.getString("collapse_key"));
                        }
                        if (jSONObject6.has("imageUrl")) {
                            androidConfig.setImageUrlFCM(jSONObject6.getString("imageUrl"));
                        }
                        if (jSONObject6.has("channelId")) {
                            androidConfig.setChannelIdFCM(jSONObject6.getString("channelId"));
                        }
                    } else if (jSONObject.has(AndroidConfig.ChannelKey.HONOR.getKey())) {
                        JSONObject jSONObject7 = jSONObject.getJSONObject(AndroidConfig.ChannelKey.HONOR.getKey());
                        if (jSONObject7.has("image")) {
                            androidConfig.setImageUrlHonor(jSONObject7.getString("image"));
                        }
                        if (jSONObject7.has("importance")) {
                            androidConfig.setImportanceHonor(AndroidConfig.ImportanceHonor.getImportanceHonor(jSONObject7.getString("importance")));
                        }
                    } else {
                        if (jSONObject.has(IOSConfig.ChannelKey)) {
                            JSONObject jSONObject8 = jSONObject.getJSONObject(IOSConfig.ChannelKey);
                            if (jSONObject8.has("thread-id")) {
                                iOSConfig.setThread_id(jSONObject8.getString("thread-id"));
                            }
                            if (jSONObject8.has("apns-collapse-id")) {
                                iOSConfig.setApns_collapse_id(jSONObject8.getString("apns-collapse-id"));
                            }
                            if (jSONObject8.has("category")) {
                                iOSConfig.setCategory(jSONObject8.getString("category"));
                            }
                            if (jSONObject8.has("richMediaUri")) {
                                iOSConfig.setRichMediaUri(jSONObject8.getString("richMediaUri"));
                            }
                            str = str6;
                            if (jSONObject8.has(str)) {
                                iOSConfig.setInterruptionLevel(jSONObject8.getString(str));
                            }
                            harmonyConfig = harmonyConfig3;
                            str2 = str5;
                        } else {
                            str = str6;
                            str2 = str5;
                            if (jSONObject.has(str2)) {
                                JSONObject jSONObject9 = jSONObject.getJSONObject(str2);
                                if (jSONObject9.has("category")) {
                                    harmonyConfig = harmonyConfig3;
                                    harmonyConfig.setCategory(jSONObject9.getString("category"));
                                } else {
                                    harmonyConfig = harmonyConfig3;
                                }
                                if (jSONObject9.has("image")) {
                                    harmonyConfig.setImageUrl(jSONObject9.getString("image"));
                                }
                            } else {
                                harmonyConfig = harmonyConfig3;
                            }
                        }
                        str4 = str2;
                        str3 = str;
                        harmonyConfig2 = harmonyConfig;
                        jSONArray = jSONArray2;
                        i = i2 + 1;
                    }
                    harmonyConfig = harmonyConfig3;
                    str2 = str5;
                    str = str6;
                    str4 = str2;
                    str3 = str;
                    harmonyConfig2 = harmonyConfig;
                    jSONArray = jSONArray2;
                    i = i2 + 1;
                } catch (JSONException e) {
                    e = e;
                    e.printStackTrace();
                    return;
                }
            }
            HarmonyConfig harmonyConfig4 = harmonyConfig2;
            this.androidConfig = androidConfig;
            this.iOSConfig = iOSConfig;
            this.harmonyConfig = harmonyConfig4;
        } catch (JSONException e2) {
            e = e2;
        }
    }

    public static class Builder {
        private AndroidConfig androidConfig;
        private boolean disablePushTitle;
        private boolean forceShowDetailContent;
        private HarmonyConfig harmonyConfig;
        private IOSConfig iOSConfig;
        private String pushContent;
        private String pushData;
        private String pushTitle;
        private String templateId;

        public Builder setPushTitle(String pushTitle) {
            this.pushTitle = pushTitle;
            return this;
        }

        public Builder setPushContent(String pushContent) {
            this.pushContent = pushContent;
            return this;
        }

        public Builder setPushData(String pushData) {
            this.pushData = pushData;
            return this;
        }

        public Builder setForceShowDetailContent(boolean forceShowDetailContent) {
            this.forceShowDetailContent = forceShowDetailContent;
            return this;
        }

        public Builder setIOSConfig(IOSConfig iOSConfig) {
            this.iOSConfig = iOSConfig;
            return this;
        }

        public Builder setAndroidConfig(AndroidConfig androidConfig) {
            this.androidConfig = androidConfig;
            return this;
        }

        public Builder setHarmonyConfig(HarmonyConfig harmonyConfig) {
            this.harmonyConfig = harmonyConfig;
            return this;
        }

        public Builder setDisablePushTitle(boolean disablePushTitle) {
            this.disablePushTitle = disablePushTitle;
            return this;
        }

        public Builder setTemplateId(String templateId) {
            this.templateId = templateId;
            return this;
        }

        public MessagePushConfig build() {
            MessagePushConfig messagePushConfig = new MessagePushConfig();
            messagePushConfig.setPushTitle(this.pushTitle);
            messagePushConfig.setPushContent(this.pushContent);
            messagePushConfig.setPushData(this.pushData);
            messagePushConfig.setForceShowDetailContent(this.forceShowDetailContent);
            messagePushConfig.setIOSConfig(this.iOSConfig);
            messagePushConfig.setAndroidConfig(this.androidConfig);
            messagePushConfig.setHarmonyConfig(this.harmonyConfig);
            messagePushConfig.setDisablePushTitle(this.disablePushTitle);
            messagePushConfig.setTemplateId(this.templateId);
            return messagePushConfig;
        }
    }
}
