package com.alipay.alipaysecuritysdk.face;

import android.content.Context;
import android.text.TextUtils;
import android.util.Base64;
import com.alipay.alipaysecuritysdk.common.config.GlobalConfig;
import com.alipay.alipaysecuritysdk.modules.x.b0;
import com.alipay.alipaysecuritysdk.modules.x.c0;
import com.alipay.alipaysecuritysdk.modules.x.p0;
import com.alipay.alipaysecuritysdk.modules.x.r;
import com.alipay.alipaysecuritysdk.modules.x.z;
import com.alipay.blueshield.ITrustedSignatureModule;
import com.alipay.blueshield.TrustedTerminalManager;
import com.alipay.sdk.m.w.a;
import java.util.HashMap;

/* loaded from: classes.dex */
public class APSecFlow {
    public static String DJY_DCL = "x-dispose-dcl";
    public static final String HEADER_KEY_OPERATION_TYPE = "Operation-Type";
    private static final String HEADER_KEY_REQ_DATA = "Request-Data";
    public static final String HEADER_KEY_RESULT_STATUS = "result-status";
    private static final String HEADER_KEY_TS = "Ts";
    public static final String KEY_API = "api";
    public static final String KEY_APP_KEY = "appKey";
    public static final String KEY_APP_NAME = "appName";
    public static final String KEY_BS_API = "x-bs-api";
    public static final String KEY_BS_APP_KEY = "x-bs-appkey";
    public static final String KEY_BS_CA = "x-bs-ca";
    public static final String KEY_BS_COLOR = "x-bs-color";
    public static final String KEY_BS_DID = "x-bs-did";
    public static final String KEY_BS_SIGN = "x-bs-sign";
    public static final String KEY_BS_TOKEN = "x-bs-token";
    public static final String KEY_BS_TS = "x-bs-ts";
    public static final String KEY_FC_SOURCE = "x-fc-source";
    public static final String KEY_FC_USERID = "x-fc-userid";
    public static final String KEY_SIGN_DATA = "signData";

    public static HashMap<String, String> getHeaders(Context context, HashMap<String, String> map) {
        int i;
        String str;
        HashMap<String, String> sign;
        HashMap<String, String> map2 = new HashMap<>();
        if (1 != (GlobalConfig.getGlobalSwitchInt("mraas_apsec_main_flow_switch", 7) & 1) || map == null) {
            return map2;
        }
        String str2 = map.get("api");
        String str3 = map.get("appKey");
        String str4 = map.get(KEY_APP_NAME);
        String str5 = map.get("signData");
        if (!TextUtils.isEmpty(str2) && !TextUtils.isEmpty(str3) && !TextUtils.isEmpty(str5)) {
            String str6 = "";
            long jCurrentTimeMillis = System.currentTimeMillis();
            synchronized (p0.class) {
                int iPow = (int) Math.pow(2.0d, 6);
                char[] cArr = new char[iPow];
                long j = 63;
                int i2 = iPow;
                while (true) {
                    i2--;
                    i = iPow;
                    cArr[i2] = p0.a[(int) (jCurrentTimeMillis & j)];
                    jCurrentTimeMillis >>>= 6;
                    if (jCurrentTimeMillis == 0) {
                        break;
                    }
                    iPow = i;
                }
                str = new String(cArr, i2, i - i2);
            }
            String str7 = "";
            String str8 = "";
            String strA = r.a(context);
            String apdidToken = TextUtils.isEmpty(str4) ? "" : APDID.getApdidToken(str4);
            StringBuilder sb = new StringBuilder();
            sb.append("Operation-Type").append("=").append(str2).append(a.p);
            sb.append(HEADER_KEY_REQ_DATA).append("=").append(Base64.encodeToString(str5.getBytes(), 2)).append(a.p);
            sb.append(HEADER_KEY_TS).append("=").append(str);
            HashMap<String, Object> map3 = new HashMap<>();
            map3.put("appKey", str3);
            map3.put(ITrustedSignatureModule.SIGN_PARAM_KEY_SIGN_TYPE, 4);
            map3.put("signData", sb.toString());
            map3.put("api", str2);
            map3.put(ITrustedSignatureModule.SIGN_PARAM_KEY_SIGN_ENV, 0);
            try {
                sign = ((ITrustedSignatureModule) TrustedTerminalManager.getInstance(context, str4).getModule(ITrustedSignatureModule.class)).getSign(map3);
            } catch (Throwable unused) {
                sign = null;
            }
            if (sign != null) {
                str6 = sign.get(ITrustedSignatureModule.SIGN_RET_KEY_DJY_SIGN);
                str7 = sign.get(ITrustedSignatureModule.SIGN_RET_KEY_DJY_COLOR);
                str8 = sign.get(ITrustedSignatureModule.SIGN_RET_KEY_DJY_CA);
            }
            if (TextUtils.isEmpty(str7)) {
                str7 = "";
            }
            map2.put(KEY_BS_COLOR, str7);
            if (TextUtils.isEmpty(str6)) {
                str6 = "";
            }
            map2.put(KEY_BS_SIGN, str6);
            if (TextUtils.isEmpty(str8)) {
                str8 = "";
            }
            map2.put(KEY_BS_CA, str8);
            map2.put(KEY_BS_TS, str);
            map2.put(KEY_BS_API, str2);
            map2.put(KEY_BS_TOKEN, apdidToken);
            map2.put(KEY_BS_DID, strA);
            map2.put(KEY_BS_APP_KEY, str3);
        }
        return map2;
    }

    public static HashMap<String, String> parseResponse(Context context, HashMap<String, String> map, HashMap<String, String> map2) {
        c0 c0Var;
        if (map != null) {
            try {
                if (!map.isEmpty()) {
                    if (2 != (GlobalConfig.getGlobalSwitchInt("mraas_apsec_main_flow_switch", 7) & 2)) {
                        return map2;
                    }
                    String str = map.get(KEY_APP_NAME);
                    String str2 = map.get("api");
                    if (!TextUtils.isEmpty(str) && !TextUtils.isEmpty(str2)) {
                        if (2 == (GlobalConfig.getGlobalSwitchInt("edge_tiny_cloud_interceptor_disable", 0) & 2)) {
                            return map2;
                        }
                        try {
                            String str3 = map2.get(DJY_DCL);
                            if (8 != (GlobalConfig.getGlobalSwitchInt("edge_tiny_cloud_function_disable", 0) & 8) && !TextUtils.isEmpty(str3) && !TextUtils.isEmpty(str2) && (c0Var = b0.b().j) != null) {
                                c0Var.a(str, str3, str2);
                            }
                        } catch (Throwable th) {
                            z.a.e("tiny_app_cloud", "TinyAppCloudHttpInterceptor after Exception =", th);
                        }
                    }
                }
            } catch (Throwable unused) {
            }
        }
        return map2;
    }
}
