package com.alipay.alipaysecuritysdk.face;

import com.alipay.alipaysecuritysdk.api.service.LogService;
import com.alipay.alipaysecuritysdk.common.exception.APSecException;
import com.alipay.alipaysecuritysdk.common.exception.APSecExceptionEnums;
import com.alipay.alipaysecuritysdk.common.model.SecStoreResult;
import com.alipay.alipaysecuritysdk.modules.x.a0;
import com.alipay.alipaysecuritysdk.modules.x.b0;
import com.alipay.alipaysecuritysdk.modules.x.f1;
import com.alipay.alipaysecuritysdk.modules.x.h;
import com.alipay.alipaysecuritysdk.modules.x.z;
import com.alipay.alipaysecuritysdk.secstore.bridge.SecStoreNativeBridge;
import com.ypx.imagepicker.bean.ImageSet;
import face.security.device.api.FaceSecCode;

/* loaded from: classes.dex */
public class APSecStore {
    public static int delSafeStore(String str, String str2) throws Exception {
        LogService logService = z.a;
        logService.i("SEC_SDK-store", "delSafeStore IN #1");
        if (!b0.b().c()) {
            throw new APSecException(APSecExceptionEnums.CONTEXT_NULL);
        }
        int i = f1.a;
        if (h.d(str) || h.d(str2)) {
            logService.e("SEC_SDK-store", "param err");
            return -1;
        }
        try {
            int iDelKV = SecStoreNativeBridge.delKV(h.d(), str2 + "_" + str, 1);
            a0.a("del", str2, iDelKV + "");
            return iDelKV;
        } catch (Throwable unused) {
            a0.a("del", str2, ImageSet.ID_ALL_VIDEO);
            return -2;
        }
    }

    public static SecStoreResult getSafeStore(String str, String str2) throws Exception {
        LogService logService = z.a;
        logService.i("SEC_SDK-store", "getSafeStore IN #1");
        if (!b0.b().c()) {
            throw new APSecException(APSecExceptionEnums.CONTEXT_NULL);
        }
        int i = f1.a;
        if (h.d(str) || h.d(str2)) {
            logService.e("SEC_SDK-store", "param err");
            return null;
        }
        try {
            SecStoreResult kv = SecStoreNativeBridge.getKV(h.d(), str2 + "_" + str, 1);
            if (kv == null) {
                a0.a("get", str2, ImageSet.ID_ALL_VIDEO);
                return null;
            }
            a0.a("get", str2, kv.errCode + "");
            int i2 = kv.errCode;
            if (i2 != 0) {
                if (-10005 == i2) {
                    kv.errCode = 10001;
                    kv.value = "";
                } else if (-13001 == i2 || -13006 == i2 || -10016 == i2) {
                    kv.errCode = FaceSecCode.SC_NOT_PERMISSION;
                    kv.value = "";
                } else {
                    kv.errCode = FaceSecCode.SC_UNKNOWN_ERROR;
                    kv.value = "";
                }
            }
            return kv;
        } catch (Throwable unused) {
            a0.a("get", str2, ImageSet.ID_ALL_VIDEO);
            return null;
        }
    }

    public static int setSafeStore(String str, String str2, String str3) throws Exception {
        LogService logService = z.a;
        logService.i("SEC_SDK-store", "setSafeStore IN #1");
        if (!b0.b().c()) {
            throw new APSecException(APSecExceptionEnums.CONTEXT_NULL);
        }
        int i = f1.a;
        if (h.d(str) || h.d(str2) || h.d(str3)) {
            logService.e("SEC_SDK-store", "param err");
            return -1;
        }
        try {
            int kv = SecStoreNativeBridge.setKV(h.d(), str3 + "_" + str, str2, 1);
            a0.a("set", str3, kv + "");
            return kv;
        } catch (Throwable unused) {
            a0.a("set", str3, ImageSet.ID_ALL_VIDEO);
            return -2;
        }
    }
}
