package com.alipay.apmobilesecuritysdk.d;

import android.content.Context;
import com.alipay.alipaysecuritysdk.common.config.Constant;
import java.util.HashMap;
import java.util.Map;

/* loaded from: classes.dex */
public class a {
    public static synchronized Map<String, String> a(Context context, Map<String, String> map) {
        HashMap map2;
        String strA = com.alipay.sdk.m.d0.a.a(map, Constant.IN_KEY_APP_CHANNEL, "");
        map2 = new HashMap();
        map2.put("AA1", context.getPackageName());
        map2.put("AA2", com.alipay.sdk.m.f0.a.a().a(context));
        map2.put("AA3", "APPSecuritySDK-ALIPAYSDK");
        map2.put("AA4", "3.4.0.202507280853");
        map2.put("AA6", strA);
        return map2;
    }
}
