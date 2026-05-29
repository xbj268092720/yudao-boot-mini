package com.mobile.auth.gatewayauth.manager;

import com.mobile.auth.gatewayauth.Constant;
import com.mobile.auth.gatewayauth.ExceptionProcessor;

/* loaded from: classes2.dex */
public class c {
    /* JADX WARN: Removed duplicated region for block: B:18:0x0034  */
    /*
        Code decompiled incorrectly, please refer to instructions dump.
    */
    public static long a(String str) {
        char c;
        try {
            int iHashCode = str.hashCode();
            if (iHashCode != -1350608857) {
                if (iHashCode != 95009260) {
                    c = (iHashCode == 880617272 && str.equals(Constant.VENDOR_CMCC)) ? (char) 0 : (char) 65535;
                } else if (str.equals(Constant.VENDOR_CUCC)) {
                    c = 2;
                }
            } else if (str.equals(Constant.VENDOR_CTCC)) {
                c = 1;
            }
            if (c != 0) {
                return (c == 1 || c == 2) ? 600000L : 0L;
            }
            return 20000L;
        } catch (Throwable th) {
            try {
                ExceptionProcessor.processException(th);
                return -1L;
            } catch (Throwable th2) {
                ExceptionProcessor.processException(th2);
                return -1L;
            }
        }
    }
}
