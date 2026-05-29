package com.mobile.auth.z;

import com.mobile.auth.gatewayauth.ExceptionProcessor;

/* loaded from: classes2.dex */
public final class w {
    public static Boolean a(String str) {
        if (str != null) {
            try {
                if (str.length() != 0 && str.trim().length() != 0 && !"null".equals(str) && !str.equals("")) {
                    return Boolean.TRUE;
                }
            } catch (Throwable th) {
                ExceptionProcessor.processException(th);
                return null;
            }
        }
        return Boolean.FALSE;
    }
}
