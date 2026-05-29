package io.rong.imlib.model;

import androidx.media3.extractor.text.ttml.TtmlNode;
import com.alipay.alipaysecuritysdk.common.model.DynamicModel;
import io.rong.common.rlog.RLog;
import org.json.JSONArray;
import org.json.JSONException;
import org.json.JSONObject;

/* loaded from: classes3.dex */
public class UserOnlineStatusInfo {
    private static final String TAG = "UserOnlineStatusInfo";
    private int customerStatus;
    private PlatformInfo platform;
    private int serviceStatus;

    public enum PlatformInfo {
        Platform_Other(0),
        Platform_iOS(1),
        Platform_Android(2),
        Platform_Web(3),
        Platform_PC(4);

        private int code;

        PlatformInfo(int code) {
            this.code = code;
        }

        public int getValue() {
            return this.code;
        }

        public static PlatformInfo valueOf(int code) {
            for (PlatformInfo platformInfo : values()) {
                if (code == platformInfo.getValue()) {
                    return platformInfo;
                }
            }
            return Platform_Other;
        }
    }

    private PlatformInfo getPlatFormEnum(String platformStr) {
        if (platformStr == null) {
            return PlatformInfo.valueOf(0);
        }
        String lowerCase = platformStr.toLowerCase();
        lowerCase.hashCode();
        switch (lowerCase) {
        }
        return PlatformInfo.valueOf(0);
    }

    public UserOnlineStatusInfo(JSONObject jsonObject, int index) {
        try {
            this.serviceStatus = jsonObject.getInt(DynamicModel.KEY_ABBR_DYNAMIC_OS);
            this.customerStatus = jsonObject.getInt(DynamicModel.KEY_ABBR_ADYNAMIC_SWI);
            JSONArray jSONArrayOptJSONArray = jsonObject.optJSONArray(TtmlNode.TAG_P);
            if (jSONArrayOptJSONArray != null && jSONArrayOptJSONArray.length() > 0) {
                if (index < jSONArrayOptJSONArray.length()) {
                    this.platform = getPlatFormEnum(jSONArrayOptJSONArray.optString(index));
                }
            } else {
                this.platform = getPlatFormEnum(null);
            }
        } catch (JSONException e) {
            RLog.e(TAG, "UserOnlineStatusInfo e : ", e);
        }
    }

    public int getServiceStatus() {
        return this.serviceStatus;
    }

    public int getCustomerStatus() {
        return this.customerStatus;
    }

    public PlatformInfo getPlatform() {
        return this.platform;
    }
}
