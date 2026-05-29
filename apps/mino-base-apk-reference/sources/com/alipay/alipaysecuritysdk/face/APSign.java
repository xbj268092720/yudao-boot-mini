package com.alipay.alipaysecuritysdk.face;

import com.alipay.alipaysecuritysdk.common.exception.APSecException;
import com.alipay.alipaysecuritysdk.common.exception.APSecExceptionEnums;
import com.alipay.alipaysecuritysdk.modules.x.b0;
import com.alipay.alipaysecuritysdk.modules.x.h;
import com.alipay.alipaysecuritysdk.modules.x.z;
import com.alipay.alipaysecuritysdk.sign.manager.SignManager;
import java.util.Map;

/* loaded from: classes.dex */
public class APSign {
    public static final String MODE_ENHANCE = "1";
    public static final String MODE_NORMAL = "0";

    public static String getColorInfo(int i, String str, String str2, Map<String, String> map) throws Exception {
        z.a.i("SEC_SDK-sign", "getColorInfo IN #3");
        if (!b0.b().c()) {
            throw new APSecException(APSecExceptionEnums.CONTEXT_NULL);
        }
        if (h.d(str)) {
            throw new APSecException(APSecExceptionEnums.BIZTOKEN_NULL);
        }
        int iInitColorInfo = SignManager.getInstance().initColorInfo(i);
        if (iInitColorInfo >= 0) {
            return SignManager.getInstance().getColorInfo(i, str, str2, map);
        }
        throw new APSecException(iInitColorInfo, "");
    }

    public static String preColorInfo(int i, String str) throws APSecException {
        z.a.i("SEC_SDK-sign", "getColorInfo IN #3");
        if (!b0.b().c()) {
            throw new APSecException(APSecExceptionEnums.CONTEXT_NULL);
        }
        int iInitColorInfo = SignManager.getInstance().initColorInfo(0);
        if (iInitColorInfo >= 0) {
            return SignManager.getInstance().preColorInfo(i, str);
        }
        throw new APSecException(iInitColorInfo, "");
    }

    public static String preColorInfo(int i, Map<String, String> map) throws APSecException {
        return preColorInfo(i, (map == null || map.isEmpty()) ? "" : h.b(map));
    }

    public static String getColorInfo(String str, String str2, Map<String, String> map) throws Exception {
        z.a.i("SEC_SDK-sign", "getColorInfo IN #2");
        if (b0.b().c()) {
            if (!h.d(str)) {
                return getColorInfo(0, str, str2, map);
            }
            throw new APSecException(APSecExceptionEnums.BIZTOKEN_NULL);
        }
        throw new APSecException(APSecExceptionEnums.CONTEXT_NULL);
    }

    public static String getColorInfo(String str, Map<String, String> map) throws Exception {
        z.a.i("SEC_SDK-sign", "getColorInfo IN #1");
        if (b0.b().c()) {
            return getColorInfo(0, b0.b().c, str, map);
        }
        throw new APSecException(APSecExceptionEnums.CONTEXT_NULL);
    }
}
