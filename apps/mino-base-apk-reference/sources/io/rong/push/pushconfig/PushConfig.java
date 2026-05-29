package io.rong.push.pushconfig;

import android.os.Parcel;
import android.os.Parcelable;
import android.text.TextUtils;
import io.rong.push.PushType;
import io.rong.push.common.RLog;
import io.rong.push.core.PushUtils;
import java.util.Iterator;
import java.util.LinkedHashSet;
import java.util.Set;

/* loaded from: classes3.dex */
public class PushConfig implements Parcelable {
    public static final Parcelable.Creator<PushConfig> CREATOR = new Parcelable.Creator<PushConfig>() { // from class: io.rong.push.pushconfig.PushConfig.1
        /* JADX WARN: Can't rename method to resolve collision */
        @Override // android.os.Parcelable.Creator
        public PushConfig createFromParcel(Parcel source) {
            return new PushConfig(source);
        }

        /* JADX WARN: Can't rename method to resolve collision */
        @Override // android.os.Parcelable.Creator
        public PushConfig[] newArray(int size) {
            return new PushConfig[size];
        }
    };
    private static final String TAG = "PushConfig";
    private String appKey;
    private boolean enableRongPush;
    private Set<PushType> enabledPushTypes;
    private String miAppId;
    private String miAppKey;
    private String mzAppId;
    private String mzAppKey;
    private String oppoAppKey;
    private String oppoAppSecret;
    private String pushNaviAddress;

    @Override // android.os.Parcelable
    public int describeContents() {
        return 0;
    }

    public PushConfig() {
    }

    public PushConfig(Parcel in) {
        this.miAppId = in.readString();
        this.miAppKey = in.readString();
        this.mzAppId = in.readString();
        this.mzAppKey = in.readString();
        this.oppoAppKey = in.readString();
        this.oppoAppSecret = in.readString();
        String string = in.readString();
        if (!TextUtils.isEmpty(string)) {
            for (String str : string.split("\\|")) {
                this.enabledPushTypes.add(PushType.getType(str));
            }
        }
        this.appKey = in.readString();
        this.pushNaviAddress = in.readString();
        this.enableRongPush = in.readInt() != 0;
    }

    public String getMiAppId() {
        return this.miAppId;
    }

    public String getMiAppKey() {
        return this.miAppKey;
    }

    public String getMzAppId() {
        return this.mzAppId;
    }

    public String getMzAppKey() {
        return this.mzAppKey;
    }

    public String getOppoAppKey() {
        return this.oppoAppKey;
    }

    public String getOppoAppSecret() {
        return this.oppoAppSecret;
    }

    public void setPushNaviAddress(String naviAddress) {
        this.pushNaviAddress = naviAddress;
    }

    public String getPushDomain() {
        if (TextUtils.isEmpty(this.pushNaviAddress)) {
            this.pushNaviAddress = PushUtils.getDefaultNavi();
        }
        return this.pushNaviAddress;
    }

    public String getAppKey() {
        return this.appKey;
    }

    public void setAppKey(String appKey) {
        this.appKey = appKey;
    }

    public boolean isEnableRongPush() {
        return this.enableRongPush;
    }

    public String getEncodedEnabledPushTypes() {
        StringBuilder sb = new StringBuilder();
        Iterator<PushType> it = this.enabledPushTypes.iterator();
        while (it.hasNext()) {
            sb.append(it.next().getName()).append("|");
        }
        RLog.d(TAG, "enabledPushTypes:" + sb.toString());
        return sb.toString();
    }

    public Set<PushType> getEnabledPushTypes() {
        return this.enabledPushTypes;
    }

    @Override // android.os.Parcelable
    public void writeToParcel(Parcel parcel, int i) {
        parcel.writeString(this.miAppId);
        parcel.writeString(this.miAppKey);
        parcel.writeString(this.mzAppId);
        parcel.writeString(this.mzAppKey);
        parcel.writeString(this.oppoAppKey);
        parcel.writeString(this.oppoAppSecret);
        StringBuilder sb = new StringBuilder();
        Set<PushType> set = this.enabledPushTypes;
        if (set != null) {
            Iterator<PushType> it = set.iterator();
            while (it.hasNext()) {
                sb.append(it.next().getName()).append("|");
            }
        }
        parcel.writeString(sb.toString());
        parcel.writeString(this.appKey);
        parcel.writeString(this.pushNaviAddress);
        parcel.writeInt(this.enableRongPush ? 1 : 0);
    }

    public static class Builder {
        private String appKey;
        private boolean enableRongPush;
        private Set<PushType> enabledPushTypes = new LinkedHashSet();
        private String miAppId;
        private String miAppKey;
        private String miRegion;
        private String mzAppId;
        private String mzAppKey;
        private String oppoAppKey;
        private String oppoAppSecret;
        private String pushNaviAddress;

        public Builder setMiRegion(String region) {
            this.miRegion = region;
            return this;
        }

        public Builder enableMiPush(String miAppId, String miAppkey) {
            if (TextUtils.isEmpty(miAppId) || TextUtils.isEmpty(miAppkey)) {
                RLog.d(PushConfig.TAG, "appid or appkey can't be empty when enable MI push !");
                return this;
            }
            this.miAppId = miAppId;
            this.miAppKey = miAppkey;
            this.enabledPushTypes.add(PushType.XIAOMI);
            return this;
        }

        public Builder enableHWPush(boolean isEnable) {
            if (isEnable) {
                this.enabledPushTypes.add(PushType.HUAWEI);
            }
            return this;
        }

        public Builder enableGCM(boolean isEnable) {
            if (isEnable) {
                if (this.enabledPushTypes.contains(PushType.GOOGLE_FCM)) {
                    RLog.e(PushConfig.TAG, "the push types of GOOGLE_GCM and GOOGLE_FCM can only enable one.");
                } else {
                    this.enabledPushTypes.add(PushType.GOOGLE_GCM);
                }
            }
            return this;
        }

        public Builder enableFCM(boolean isEnable) {
            if (isEnable) {
                if (this.enabledPushTypes.contains(PushType.GOOGLE_GCM)) {
                    RLog.e(PushConfig.TAG, "the push types of GOOGLE_FCM and GOOGLE_GCM can only enable one.");
                } else {
                    this.enabledPushTypes.add(PushType.GOOGLE_FCM);
                }
            }
            return this;
        }

        public Builder enableMeiZuPush(String mzAppId, String mzAppKey) {
            if (TextUtils.isEmpty(mzAppId) || TextUtils.isEmpty(mzAppKey)) {
                RLog.e(PushConfig.TAG, "appid or appkey can't be empty when enable MEIZU push !");
                return this;
            }
            this.mzAppId = mzAppId;
            this.mzAppKey = mzAppKey;
            this.enabledPushTypes.add(PushType.MEIZU);
            return this;
        }

        public Builder enableOppoPush(String oppoAppKey, String oppoAppSecret) {
            if (TextUtils.isEmpty(oppoAppKey) || TextUtils.isEmpty(oppoAppSecret)) {
                RLog.e(PushConfig.TAG, "appid or appkey can't be empty when enable OPPO push !");
                return this;
            }
            this.oppoAppKey = oppoAppKey;
            this.oppoAppSecret = oppoAppSecret;
            this.enabledPushTypes.add(PushType.OPPO);
            return this;
        }

        public Builder enableVivoPush(boolean isEnable) {
            if (isEnable) {
                this.enabledPushTypes.add(PushType.VIVO);
            }
            return this;
        }

        public Builder enableHonorPush(boolean isEnable) {
            if (isEnable) {
                this.enabledPushTypes.add(PushType.HONOR);
            }
            return this;
        }

        public Builder setAppKey(String appKey) {
            this.appKey = appKey;
            return this;
        }

        public Builder setPushNaviAddress(String naviAddress) {
            if (naviAddress == null) {
                naviAddress = "";
            }
            this.pushNaviAddress = naviAddress;
            return this;
        }

        public Builder enableRongPush(boolean isEnable) {
            this.enableRongPush = isEnable;
            return this;
        }

        public PushConfig build() {
            PushConfig pushConfig = new PushConfig();
            pushConfig.miAppId = this.miAppId;
            pushConfig.miAppKey = this.miAppKey;
            pushConfig.mzAppId = this.mzAppId;
            pushConfig.mzAppKey = this.mzAppKey;
            pushConfig.oppoAppKey = this.oppoAppKey;
            pushConfig.oppoAppSecret = this.oppoAppSecret;
            pushConfig.enabledPushTypes = this.enabledPushTypes;
            if (this.enableRongPush) {
                this.enabledPushTypes.add(PushType.RONG);
            }
            pushConfig.appKey = this.appKey;
            pushConfig.pushNaviAddress = this.pushNaviAddress;
            pushConfig.enableRongPush = this.enableRongPush;
            return pushConfig;
        }
    }
}
