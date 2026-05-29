package com.alipay.alipaysecuritysdk.face;

import android.content.Context;
import com.alipay.alipaysecuritysdk.api.tool.StringTool;
import com.alipay.alipaysecuritysdk.common.config.GlobalConfig;
import com.alipay.alipaysecuritysdk.common.exception.APSecException;
import com.alipay.alipaysecuritysdk.common.exception.APSecExceptionEnums;
import com.alipay.alipaysecuritysdk.modules.x.b0;
import com.alipay.alipaysecuritysdk.modules.x.d1;
import com.alipay.alipaysecuritysdk.modules.x.e1;
import com.alipay.alipaysecuritysdk.modules.x.h;
import com.alipay.alipaysecuritysdk.modules.x.r0;
import com.alipay.alipaysecuritysdk.modules.x.z;
import java.util.concurrent.CountDownLatch;
import java.util.concurrent.TimeUnit;

/* loaded from: classes.dex */
public class APDevSecInfo {
    public static String getDevSecInfo(String str, int i) throws InterruptedException, APSecException {
        z.a.i("SEC_SDK-secinfo", "getDevSecInfo IN #1");
        if (!b0.b().c()) {
            throw new APSecException(APSecExceptionEnums.CONTEXT_NULL);
        }
        if (e1.a == null) {
            synchronized (e1.class) {
                if (e1.a == null) {
                    e1.a = new e1();
                    b0.b().getClass();
                }
            }
        }
        e1 e1Var = e1.a;
        e1Var.getClass();
        long jCurrentTimeMillis = System.currentTimeMillis();
        if (!GlobalConfig.getGlobalSwitchBoolean("apsec_dev_sec_info_on", true)) {
            throw new APSecException(1);
        }
        Context context = b0.b().b;
        if (context == null) {
            throw new APSecException(APSecExceptionEnums.CONTEXT_NULL);
        }
        String strA = h.a(context, "si_pref", "76e4", "");
        if (StringTool.isBlank(strA)) {
            String[] strArr = {"", "0"};
            CountDownLatch countDownLatch = new CountDownLatch(1);
            r0.a().b.execute(new d1(e1Var, context, str, strArr, countDownLatch));
            try {
                countDownLatch.await(i, TimeUnit.MILLISECONDS);
                if (StringTool.isBlank(strArr[0])) {
                    if ("0".equals(strArr[1])) {
                        throw new APSecException(99);
                    }
                    throw new APSecException(Integer.parseInt(strArr[1]));
                }
                strA = strArr[0];
            } catch (InterruptedException e) {
                e.printStackTrace();
                throw new APSecException(2);
            }
        }
        String str2 = "getDevSecInfo cost " + (System.currentTimeMillis() - jCurrentTimeMillis);
        return strA;
    }
}
