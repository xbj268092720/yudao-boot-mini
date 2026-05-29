package com.alipay.alipaysecuritysdk.face;

import com.alipay.alipaysecuritysdk.common.exception.APSecException;
import com.alipay.alipaysecuritysdk.common.exception.APSecExceptionEnums;
import com.alipay.alipaysecuritysdk.common.model.DynamicProcessListener;
import com.alipay.alipaysecuritysdk.modules.x.b0;
import com.alipay.alipaysecuritysdk.modules.x.r0;
import com.alipay.alipaysecuritysdk.modules.x.s0;
import com.alipay.alipaysecuritysdk.modules.x.u0;
import com.alipay.alipaysecuritysdk.modules.x.z;

/* loaded from: classes.dex */
public class APDynamic {
    public static void process(String str, String str2) throws Exception {
        z.a.i("SEC_SDK-dynamic", "process IN #1");
        if (!b0.b().c()) {
            throw new APSecException(APSecExceptionEnums.CONTEXT_NULL);
        }
        u0.a().a(str, str2);
    }

    public static void process(String str, String str2, DynamicProcessListener dynamicProcessListener) throws Exception {
        z.a.i("SEC_SDK-dynamic", "process IN #2");
        if (b0.b().c()) {
            u0 u0VarA = u0.a();
            u0VarA.getClass();
            r0 r0VarA = r0.a();
            r0VarA.b.execute(new s0(u0VarA, str, str2, dynamicProcessListener));
            return;
        }
        throw new APSecException(APSecExceptionEnums.CONTEXT_NULL);
    }
}
