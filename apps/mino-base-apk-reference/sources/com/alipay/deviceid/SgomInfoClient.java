package com.alipay.deviceid;

import android.content.Context;
import com.alipay.alipaysecuritysdk.api.service.LogService;
import com.alipay.alipaysecuritysdk.common.exception.APSecException;
import com.alipay.alipaysecuritysdk.face.APSign;
import com.alipay.alipaysecuritysdk.modules.x.h;
import com.alipay.alipaysecuritysdk.modules.x.z;
import java.util.Map;

/* loaded from: classes.dex */
public class SgomInfoClient {
    private static SgomInfoClient mInstance;

    public static class SgomResult {
        public int resCode;
        public String resInfo;
    }

    private SgomInfoClient(Context context) {
        if (context == null) {
            throw new IllegalArgumentException("SgomInfoClient initialization error: context is null.");
        }
    }

    public static SgomInfoClient getInstance(Context context) {
        if (mInstance == null) {
            synchronized (SgomInfoClient.class) {
                if (mInstance == null) {
                    mInstance = new SgomInfoClient(context);
                }
            }
        }
        return mInstance;
    }

    public synchronized SgomResult updateSgomInfo(int i, Map<String, String> map) {
        SgomResult sgomResult;
        String str = "updateSgomInfo called, action:" + Integer.toHexString(i);
        LogService logService = z.a;
        logService.i("SEC_SDK-apdid", str);
        sgomResult = new SgomResult();
        sgomResult.resCode = 0;
        sgomResult.resInfo = "";
        String strB = (map == null || map.isEmpty()) ? "" : h.b(map);
        logService.i("SEC_SDK-apdid", "prepare color info will called, params:" + strB);
        try {
            sgomResult.resInfo = APSign.preColorInfo(i, strB);
            logService.i("SEC_SDK-apdid", "prepare color info called, return info:" + sgomResult.resInfo);
        } catch (APSecException e) {
            z.a.i("SEC_SDK-apdid", "prepare color info called with exception, exception msg: " + e.getMessage());
            sgomResult.resCode = e.getErrorCode();
        }
        return sgomResult;
    }
}
