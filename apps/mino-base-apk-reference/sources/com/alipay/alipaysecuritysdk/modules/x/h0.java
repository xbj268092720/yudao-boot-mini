package com.alipay.alipaysecuritysdk.modules.x;

import android.content.Context;
import android.os.Build;
import com.alipay.alipaysecuritysdk.common.config.Constant;
import com.alipay.alipaysecuritysdk.common.exception.APSecException;
import com.alipay.alipaysecuritysdk.common.model.TokenResult;
import java.util.HashMap;
import java.util.Map;

/* compiled from: DefaultApdidServerHandler.java */
/* loaded from: classes.dex */
public class h0 implements d0 {
    @Override // com.alipay.alipaysecuritysdk.modules.x.d0
    public String getLocalToken(String str) {
        return "";
    }

    @Override // com.alipay.alipaysecuritysdk.modules.x.d0
    public Map<String, String> getSimpleDeviceInfo(Context context) {
        HashMap map = new HashMap();
        map.put("AE1", Constant.SDK_OS);
        map.put("AE10", Build.MODEL);
        map.put("AE12", Build.VERSION.RELEASE);
        map.put("AA3", "APPSecuritySDK-DeepSec");
        map.put("AA4", Constant.SDK_VERSION);
        if (context != null) {
            map.put("AA2", h.a(context));
            map.put("AA1", context.getPackageName());
        }
        map.put("AE13", Build.VERSION.SDK);
        return map;
    }

    @Override // com.alipay.alipaysecuritysdk.modules.x.d0
    public TokenResult getTokenResultFromCache(String str) throws APSecException {
        return new TokenResult();
    }

    @Override // com.alipay.alipaysecuritysdk.modules.x.d0
    public void updateCollecterCode(Context context, String str) {
    }
}
