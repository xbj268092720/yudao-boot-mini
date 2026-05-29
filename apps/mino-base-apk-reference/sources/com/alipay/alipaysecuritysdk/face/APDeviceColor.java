package com.alipay.alipaysecuritysdk.face;

import com.alipay.alipaysecuritysdk.common.exception.APSecException;
import com.alipay.alipaysecuritysdk.common.exception.APSecExceptionEnums;
import com.alipay.alipaysecuritysdk.devicecolor.manager.DeviceColorManager;
import com.alipay.alipaysecuritysdk.modules.x.b0;
import com.alipay.alipaysecuritysdk.modules.x.h;
import com.alipay.alipaysecuritysdk.modules.x.z;
import java.util.Map;

/* loaded from: classes.dex */
public class APDeviceColor {
    public static String getColorLabel() throws Exception {
        z.a.i("SEC_SDK-devicecolor", "getColorLabel IN #1");
        if (b0.b().c()) {
            return getColorLabel(0, b0.b().c, null);
        }
        throw new APSecException(APSecExceptionEnums.CONTEXT_NULL);
    }

    public static String getColorLabel(int i, String str) throws Exception {
        z.a.i("SEC_SDK-devicecolor", "getColorLabel IN #3");
        if (b0.b().c()) {
            if (!h.d(str)) {
                return getColorLabel(i, str, null);
            }
            throw new APSecException(APSecExceptionEnums.BIZTOKEN_NULL);
        }
        throw new APSecException(APSecExceptionEnums.CONTEXT_NULL);
    }

    public static String getColorLabel(int i, String str, Map<String, String> map) throws Exception {
        z.a.i("SEC_SDK-devicecolor", "getColorLabel IN #5");
        if (b0.b().c()) {
            if (!h.d(str)) {
                return DeviceColorManager.getInstance().getColorLabel(i, str, map);
            }
            throw new APSecException(APSecExceptionEnums.BIZTOKEN_NULL);
        }
        throw new APSecException(APSecExceptionEnums.CONTEXT_NULL);
    }

    public static String getColorLabel(String str) throws Exception {
        z.a.i("SEC_SDK-devicecolor", "getColorLabel IN #2");
        if (b0.b().c()) {
            if (!h.d(str)) {
                return getColorLabel(0, str, null);
            }
            throw new APSecException(APSecExceptionEnums.BIZTOKEN_NULL);
        }
        throw new APSecException(APSecExceptionEnums.CONTEXT_NULL);
    }

    public static String getColorLabel(String str, Map<String, String> map) throws Exception {
        z.a.i("SEC_SDK-devicecolor", "getColorLabel IN #4");
        if (b0.b().c()) {
            if (!h.d(str)) {
                return DeviceColorManager.getInstance().getColorLabel(0, str, map);
            }
            throw new APSecException(APSecExceptionEnums.BIZTOKEN_NULL);
        }
        throw new APSecException(APSecExceptionEnums.CONTEXT_NULL);
    }
}
