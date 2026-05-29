package io.rong.imlib.model;

import android.os.Parcel;
import android.os.Parcelable;
import android.text.TextUtils;
import io.rong.common.rlog.RLog;
import org.json.JSONArray;
import org.json.JSONException;
import org.json.JSONObject;

/* loaded from: classes3.dex */
public class AndroidConfig implements Parcelable {
    public static final String CHANNEL_ID = "channelId";
    public static final Parcelable.Creator<AndroidConfig> CREATOR = new Parcelable.Creator<AndroidConfig>() { // from class: io.rong.imlib.model.AndroidConfig.1
        /* JADX WARN: Can't rename method to resolve collision */
        @Override // android.os.Parcelable.Creator
        public AndroidConfig createFromParcel(Parcel source) {
            return new AndroidConfig(source);
        }

        /* JADX WARN: Can't rename method to resolve collision */
        @Override // android.os.Parcelable.Creator
        public AndroidConfig[] newArray(int size) {
            return new AndroidConfig[size];
        }
    };
    public static final String OPERATE = "0";
    public static final String SYSTEM = "1";
    private String categoryHW;
    private String categoryVivo;
    private String channelIdFCM;
    private String channelIdHW;
    private String channelIdMi;
    private String channelIdOPPO;
    private String collapseKeyFCM;
    private String imageUrlFCM;
    private String imageUrlHW;
    private String imageUrlHonor;
    private String imageUrlMi;
    private String importanceHW;
    private String importanceHonor;
    private String notificationId;
    private String typeVivo;

    public enum VivoType {
        OPERATE,
        SYSTEM
    }

    @Override // android.os.Parcelable
    public int describeContents() {
        return 0;
    }

    public AndroidConfig() {
        this.importanceHW = ImportanceHW.NORMAL.getImportance();
        this.importanceHonor = ImportanceHonor.NORMAL.getImportance();
    }

    protected AndroidConfig(Parcel in) {
        this.importanceHW = ImportanceHW.NORMAL.getImportance();
        this.importanceHonor = ImportanceHonor.NORMAL.getImportance();
        this.notificationId = in.readString();
        this.channelIdMi = in.readString();
        this.channelIdHW = in.readString();
        this.channelIdOPPO = in.readString();
        this.typeVivo = in.readString();
        this.collapseKeyFCM = in.readString();
        this.imageUrlFCM = in.readString();
        this.importanceHW = in.readString();
        this.channelIdFCM = in.readString();
        this.imageUrlMi = in.readString();
        this.imageUrlHW = in.readString();
        this.categoryHW = in.readString();
        this.categoryVivo = in.readString();
        this.importanceHonor = in.readString();
        this.imageUrlHonor = in.readString();
    }

    public String getNotificationId() {
        return this.notificationId;
    }

    public void setNotificationId(String notificationId) {
        this.notificationId = notificationId;
    }

    @Override // android.os.Parcelable
    public void writeToParcel(Parcel dest, int flags) {
        dest.writeString(this.notificationId);
        dest.writeString(this.channelIdMi);
        dest.writeString(this.channelIdHW);
        dest.writeString(this.channelIdOPPO);
        dest.writeString(this.typeVivo);
        dest.writeString(this.collapseKeyFCM);
        dest.writeString(this.imageUrlFCM);
        dest.writeString(this.importanceHW);
        dest.writeString(this.channelIdFCM);
        dest.writeString(this.imageUrlMi);
        dest.writeString(this.imageUrlHW);
        dest.writeString(this.categoryHW);
        dest.writeString(this.categoryVivo);
        dest.writeString(this.importanceHonor);
        dest.writeString(this.imageUrlHonor);
    }

    public JSONArray toJson() {
        JSONArray jSONArray = new JSONArray();
        jSONArray.put(getChannelJson(ChannelKey.HW.getKey()));
        jSONArray.put(getChannelJson(ChannelKey.MI.getKey()));
        jSONArray.put(getChannelJson(ChannelKey.OPPO.getKey()));
        jSONArray.put(getChannelJson(ChannelKey.VIVO.getKey()));
        jSONArray.put(getChannelJson(ChannelKey.FCM.getKey()));
        jSONArray.put(getChannelJson(ChannelKey.HONOR.getKey()));
        return jSONArray;
    }

    public String getChannelIdHW() {
        return this.channelIdHW;
    }

    public void setChannelIdHW(String channelIdHW) {
        this.channelIdHW = channelIdHW;
    }

    public String getImageUrlHW() {
        return this.imageUrlHW;
    }

    public void setImageUrlHW(String imageUrlHW) {
        this.imageUrlHW = imageUrlHW;
    }

    public String getImageUrlHonor() {
        return this.imageUrlHonor;
    }

    public void setImageUrlHonor(String imageUrlHonor) {
        this.imageUrlHonor = imageUrlHonor;
    }

    public String getCategoryHW() {
        return this.categoryHW;
    }

    public void setCategoryHW(String categoryHW) {
        this.categoryHW = categoryHW;
    }

    public String getCategoryVivo() {
        return this.categoryVivo;
    }

    public void setCategoryVivo(String categoryVivo) {
        this.categoryVivo = categoryVivo;
    }

    private JSONObject getChannelJson(String key) throws JSONException {
        JSONObject jSONObject = new JSONObject();
        JSONObject jSONObject2 = new JSONObject();
        try {
            if (key.equals(ChannelKey.VIVO.getKey())) {
                if (!TextUtils.isEmpty(getTypeVivo())) {
                    jSONObject2.put("classification", getTypeVivo());
                }
                if (!TextUtils.isEmpty(getCategoryVivo())) {
                    jSONObject2.put("category", getCategoryVivo());
                }
            } else if (key.equals(ChannelKey.FCM.getKey())) {
                if (!TextUtils.isEmpty(getCollapseKeyFCM())) {
                    jSONObject2.put("collapse_key", getCollapseKeyFCM());
                }
                if (!TextUtils.isEmpty(getImageUrlFCM())) {
                    jSONObject2.put("imageUrl", getImageUrlFCM());
                }
                if (!TextUtils.isEmpty(getChannelIdFCM())) {
                    jSONObject2.put("channelId", getChannelIdFCM());
                }
            } else if (key.equals(ChannelKey.HW.getKey())) {
                if (!TextUtils.isEmpty(getChannelIdHW())) {
                    jSONObject2.put("channelId", getChannelIdHW());
                }
                if (!TextUtils.isEmpty(getImageUrlHW())) {
                    jSONObject2.put("image", getImageUrlHW());
                }
                if (!TextUtils.isEmpty(getImportanceHW())) {
                    jSONObject2.put("importance", getImportanceHW());
                }
                if (!TextUtils.isEmpty(getCategoryHW())) {
                    jSONObject2.put("category", getCategoryHW());
                }
            } else if (key.equals(ChannelKey.MI.getKey())) {
                if (!TextUtils.isEmpty(getChannelIdMi())) {
                    jSONObject2.put("channelId", getChannelIdMi());
                }
                if (!TextUtils.isEmpty(getImageUrlMi())) {
                    jSONObject2.put("large_icon_uri", getImageUrlMi());
                }
            } else if (key.equals(ChannelKey.OPPO.getKey())) {
                if (!TextUtils.isEmpty(getChannelIdOPPO())) {
                    jSONObject2.put("channelId", getChannelIdOPPO());
                }
            } else if (key.equals(ChannelKey.HONOR.getKey())) {
                if (!TextUtils.isEmpty(getImageUrlHonor())) {
                    jSONObject2.put("image", getImageUrlHonor());
                }
                if (!TextUtils.isEmpty(getImportanceHonor())) {
                    jSONObject2.put("importance", getImportanceHonor());
                }
            }
            jSONObject.put(key, jSONObject2);
        } catch (JSONException e) {
            e.printStackTrace();
        }
        return jSONObject;
    }

    public String getChannelIdMi() {
        return this.channelIdMi;
    }

    public void setChannelIdMi(String channelIdMi) {
        this.channelIdMi = channelIdMi;
    }

    public String getImageUrlMi() {
        return this.imageUrlMi;
    }

    public void setImageUrlMi(String imageUrlMi) {
        this.imageUrlMi = imageUrlMi;
    }

    public String getChannelIdOPPO() {
        return this.channelIdOPPO;
    }

    public void setChannelIdOPPO(String channelIdOPPO) {
        this.channelIdOPPO = channelIdOPPO;
    }

    public String getTypeVivo() {
        return this.typeVivo;
    }

    public String getChannelIdFCM() {
        return this.channelIdFCM;
    }

    public void setChannelIdFCM(String channelIdFCM) {
        this.channelIdFCM = channelIdFCM;
    }

    public String getCollapseKeyFCM() {
        return this.collapseKeyFCM;
    }

    public void setCollapseKeyFCM(String collapseKeyFCM) {
        this.collapseKeyFCM = collapseKeyFCM;
    }

    public String getImageUrlFCM() {
        return this.imageUrlFCM;
    }

    public void setImageUrlFCM(String fcmImageUrl) {
        this.imageUrlFCM = fcmImageUrl;
    }

    @Deprecated
    public void setTypeVivo(String typeVivo) {
        if (!typeVivo.equals(Integer.toString(VivoType.OPERATE.ordinal())) && !typeVivo.equals(Integer.toString(VivoType.SYSTEM.ordinal()))) {
            RLog.e("AndroidConfig", "the parameter is wrong! Use default value as System type.");
            typeVivo = Integer.toString(VivoType.SYSTEM.ordinal());
        }
        this.typeVivo = typeVivo;
    }

    @Deprecated
    public void setTypeVivo(VivoType typeVivo) {
        if (typeVivo != null) {
            this.typeVivo = Integer.toString(typeVivo.ordinal());
        }
    }

    public String toString() {
        return "AndroidConfig{channelIdMi='" + this.channelIdMi + "', channelIdHW='" + this.channelIdHW + "', importanceHW='" + this.importanceHW + "', channelIdOPPO='" + this.channelIdOPPO + "', typeVivo='" + this.typeVivo + "', fcmCollapseKey='" + this.collapseKeyFCM + "', fcmImageUrl='" + this.imageUrlFCM + "', importanceHonor='" + this.importanceHonor + "', imageUrlHonor='" + this.imageUrlHonor + "'}";
    }

    public String getImportanceHW() {
        return this.importanceHW;
    }

    public void setImportanceHW(ImportanceHW importanceHW) {
        if (importanceHW != null) {
            this.importanceHW = importanceHW.getImportance();
        }
    }

    public String getImportanceHonor() {
        return this.importanceHonor;
    }

    public void setImportanceHonor(ImportanceHonor importanceHonor) {
        if (importanceHonor != null) {
            this.importanceHonor = importanceHonor.getImportance();
        }
    }

    public enum ChannelKey {
        HW("HW"),
        MI("MI"),
        OPPO("OPPO"),
        VIVO("VIVO"),
        HONOR("HONOR"),
        FCM("FCM");

        private String key;

        ChannelKey(String key) {
            this.key = key;
        }

        public String getKey() {
            return this.key;
        }
    }

    public enum ImportanceHW {
        NORMAL("NORMAL"),
        LOW("LOW");

        private String importance;

        ImportanceHW(String importance) {
            this.importance = importance;
        }

        public static ImportanceHW getImportanceHW(String importance) {
            for (ImportanceHW importanceHW : values()) {
                if (TextUtils.equals(importance, importanceHW.getImportance())) {
                    return importanceHW;
                }
            }
            return NORMAL;
        }

        public String getImportance() {
            return this.importance;
        }
    }

    public enum ImportanceHonor {
        NORMAL("NORMAL"),
        LOW("LOW");

        private String importance;

        ImportanceHonor(String importance) {
            this.importance = importance;
        }

        public static ImportanceHonor getImportanceHonor(String importance) {
            for (ImportanceHonor importanceHonor : values()) {
                if (TextUtils.equals(importance, importanceHonor.getImportance())) {
                    return importanceHonor;
                }
            }
            return NORMAL;
        }

        public String getImportance() {
            return this.importance;
        }
    }

    public static class Builder {
        private String categoryHW;
        private String categoryVivo;
        private String channelIdFCM;
        private String channelIdHW;
        private String channelIdMi;
        private String channelIdOPPO;
        private String fcmCollapseKey;
        private String fcmImageUrl;
        private String imageUrlHW;
        private String imageUrlHonor;
        private String imageUrlMi;
        private ImportanceHW importanceHW = ImportanceHW.NORMAL;
        private ImportanceHonor importanceHonor = ImportanceHonor.NORMAL;
        private String notificationId;
        private VivoType typeVivo;

        public Builder setNotificationId(String notificationId) {
            this.notificationId = notificationId;
            return this;
        }

        public Builder setChannelIdMi(String channelIdMi) {
            this.channelIdMi = channelIdMi;
            return this;
        }

        public Builder setChannelIdHW(String channelIdHW) {
            this.channelIdHW = channelIdHW;
            return this;
        }

        public Builder setChannelIdOPPO(String channelIdOPPO) {
            this.channelIdOPPO = channelIdOPPO;
            return this;
        }

        public Builder setChannelIdFCM(String channelIdFCM) {
            this.channelIdFCM = channelIdFCM;
            return this;
        }

        @Deprecated
        public Builder setTypeVivo(VivoType typeVivo) {
            this.typeVivo = typeVivo;
            return this;
        }

        public Builder setFcmCollapseKey(String fcmCollapseKey) {
            this.fcmCollapseKey = fcmCollapseKey;
            return this;
        }

        public Builder setFcmImageUrl(String fcmImageUrl) {
            this.fcmImageUrl = fcmImageUrl;
            return this;
        }

        @Deprecated
        public Builder setTypeVivo(String type) {
            try {
                if (!TextUtils.isEmpty(type) && Integer.parseInt(type) == VivoType.OPERATE.ordinal()) {
                    this.typeVivo = VivoType.OPERATE;
                } else {
                    this.typeVivo = VivoType.SYSTEM;
                }
            } catch (NumberFormatException unused) {
                this.typeVivo = VivoType.SYSTEM;
            }
            return this;
        }

        public Builder setImportanceHW(ImportanceHW importanceHW) {
            if (importanceHW != null) {
                this.importanceHW = importanceHW;
            }
            return this;
        }

        public Builder setImportanceHonor(ImportanceHonor importanceHonor) {
            if (importanceHonor != null) {
                this.importanceHonor = importanceHonor;
            }
            return this;
        }

        public Builder setImageUrlMi(String imageUrlMi) {
            this.imageUrlMi = imageUrlMi;
            return this;
        }

        public Builder setImageUrlHW(String imageUrlHW) {
            this.imageUrlHW = imageUrlHW;
            return this;
        }

        public Builder setImageUrlHonor(String imageUrlHonor) {
            this.imageUrlHonor = imageUrlHonor;
            return this;
        }

        public Builder setCategoryHW(String categoryHW) {
            this.categoryHW = categoryHW;
            return this;
        }

        public Builder setCategoryVivo(String categoryVivo) {
            this.categoryVivo = categoryVivo;
            return this;
        }

        public AndroidConfig build() {
            AndroidConfig androidConfig = new AndroidConfig();
            androidConfig.setNotificationId(this.notificationId);
            androidConfig.setChannelIdHW(this.channelIdHW);
            androidConfig.setChannelIdMi(this.channelIdMi);
            androidConfig.setChannelIdOPPO(this.channelIdOPPO);
            androidConfig.setTypeVivo(this.typeVivo);
            androidConfig.setCollapseKeyFCM(this.fcmCollapseKey);
            androidConfig.setImageUrlFCM(this.fcmImageUrl);
            androidConfig.setImportanceHW(this.importanceHW);
            androidConfig.setImageUrlMi(this.imageUrlMi);
            androidConfig.setImageUrlHW(this.imageUrlHW);
            androidConfig.setCategoryHW(this.categoryHW);
            androidConfig.setCategoryVivo(this.categoryVivo);
            androidConfig.setChannelIdFCM(this.channelIdFCM);
            androidConfig.setImportanceHonor(this.importanceHonor);
            androidConfig.setImageUrlHonor(this.imageUrlHonor);
            return androidConfig;
        }
    }
}
