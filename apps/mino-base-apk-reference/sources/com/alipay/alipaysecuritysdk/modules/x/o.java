package com.alipay.alipaysecuritysdk.modules.x;

import android.content.Context;
import org.json.JSONObject;

/* compiled from: ApdidStorageV4.java */
/* loaded from: classes.dex */
public class o {
    public static synchronized t a(Context context, String str) {
        t tVar;
        String strA = n0.a(context, "vkeyid_profiles_v4", "key_deviceid_v4" + str);
        String str2 = "ApdidStorageModelV4:" + strA;
        try {
        } catch (Exception e) {
            z.a.e("SEC_SDK-apdid", e);
        }
        if (h.d(strA)) {
            tVar = null;
        } else {
            JSONObject jSONObject = new JSONObject(strA);
            tVar = new t(jSONObject.optString("apdid"), jSONObject.optString("deviceInfoHash"), jSONObject.optString("timestamp"), jSONObject.optString("tid"), jSONObject.optString("utdid"), jSONObject.optString("apdidToken"));
        }
        return tVar;
    }
}
