package com.alipay.alipaysecuritysdk.face;

import com.alipay.alipaysecuritysdk.common.exception.APSecException;
import com.alipay.alipaysecuritysdk.common.exception.APSecExceptionEnums;
import com.alipay.alipaysecuritysdk.common.model.InitResultListener;
import com.alipay.alipaysecuritysdk.common.model.TokenResult;
import java.util.Map;
import org.json.JSONException;
import org.json.JSONObject;

/* loaded from: classes.dex */
public class APSceneRisk {
    public static final String KEY_SCENE = "solutionRiskCode";
    public static final String KEY_SIGN = "signature";
    public static final String KEY_SIGN_FACTOR = "signFactor";
    public static final String KEY_TOKEN = "apdidToken";

    public static String getSceneRisk(String str, int i, String str2, String str3, Map<String, String> map) throws Exception {
        return getSceneRisk(0, str, i, str2, str3, map);
    }

    public static void initSceneRisk(String str, Map<String, String> map) throws Exception {
        APDID.initToken(str, map, new InitResultListener() { // from class: com.alipay.alipaysecuritysdk.face.APSceneRisk.1
            @Override // com.alipay.alipaysecuritysdk.common.model.InitResultListener
            public void onResult(Boolean bool, TokenResult tokenResult, String str2) {
            }
        });
    }

    public static void updateSceneRisk(String str, Map<String, String> map) throws Exception {
        APDID.updateToken(str, map, new InitResultListener() { // from class: com.alipay.alipaysecuritysdk.face.APSceneRisk.2
            @Override // com.alipay.alipaysecuritysdk.common.model.InitResultListener
            public void onResult(Boolean bool, TokenResult tokenResult, String str2) {
            }
        });
    }

    public static String getSceneRisk(int i, String str, int i2, String str2, String str3, Map<String, String> map) throws Exception {
        JSONObject jSONObject = new JSONObject();
        try {
            String apdidToken = APDID.getApdidToken(str);
            if (apdidToken == null) {
                apdidToken = "";
            }
            try {
                String colorInfo = APSign.getColorInfo(i, str2, apdidToken + i2 + str3, map);
                String str4 = colorInfo != null ? colorInfo : "";
                try {
                    jSONObject.put("apdidToken", apdidToken);
                    jSONObject.put(KEY_SCENE, i2);
                    jSONObject.put(KEY_SIGN, str4);
                    return jSONObject.toString();
                } catch (JSONException unused) {
                    throw new APSecException(APSecExceptionEnums.SCENE_RISK_BUILD_RESULT_ERR);
                }
            } catch (Exception e) {
                throw e;
            }
        } catch (Exception e2) {
            throw e2;
        }
    }
}
