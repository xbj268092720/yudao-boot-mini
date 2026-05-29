package com.alipay.alipaysecuritysdk.apdid.bridge;

import android.content.Context;
import android.os.Process;
import com.alipay.alipaysecuritysdk.apdid.attack.x.ScanAttack;
import com.alipay.alipaysecuritysdk.modules.x.h;
import com.alipay.alipaysecuritysdk.modules.x.z;

/* loaded from: classes.dex */
public class ApdidJNIBridge {
    public static native String decryptConfig(String str);

    private static native String getAA13(Context context);

    private static native String getAD102(String str, int i);

    private static native String[] getAD104(Context context, int i, int i2, int i3, int i4, int i5, String str);

    private static native String getAD108(String str, int i);

    private static native boolean getAE20();

    public static native String getCollectInfo(int i);

    public static native String getCrashInfo();

    private static native String getDynData(Context context, int i);

    /* JADX WARN: Removed duplicated region for block: B:24:0x0054  */
    /*
        Code decompiled incorrectly, please refer to instructions dump.
    */
    public static String getNativeProp(Context context, String str, String str2) {
        char c;
        String aa13;
        String str3 = "";
        try {
            switch (str.hashCode()) {
                case 2000450:
                    if (!str.equals("AA13")) {
                        c = 65535;
                        break;
                    } else {
                        c = 0;
                        break;
                    }
                case 2004322:
                    if (str.equals("AE20")) {
                        c = 1;
                        break;
                    }
                    break;
                case 62103280:
                    if (str.equals("AD102")) {
                        c = 2;
                        break;
                    }
                    break;
                case 62103282:
                    if (str.equals("AD104")) {
                        c = 3;
                        break;
                    }
                    break;
                case 62103286:
                    if (str.equals("AD108")) {
                        c = 4;
                        break;
                    }
                    break;
                case 62103310:
                    if (str.equals("AD111")) {
                        c = 5;
                        break;
                    }
                    break;
                default:
                    c = 65535;
                    break;
            }
        } catch (Throwable th) {
            z.a.e("SEC_SDK-apdid", th.getMessage(), th);
        }
        if (c == 0) {
            aa13 = getAA13(context);
        } else if (c == 1) {
            aa13 = getAE20() + "";
        } else {
            if (c != 2) {
                if (c == 3) {
                    String[] ad104 = getAD104(context, ScanAttack.MODE_DETAIL, Process.myUid(), ScanAttack.CHECK_ALL, 0, 5, str2);
                    if (ad104 != null && ad104.length == 2) {
                        String str4 = "AD103: " + ad104[0];
                        String str5 = "AD104: " + ad104[1];
                        if (h.e(ad104[1])) {
                            aa13 = ad104[1];
                        }
                    }
                    String str6 = "native prop key:" + str + ", value:" + str3;
                } else if (c == 4) {
                    aa13 = getAD108(str2, 0);
                } else if (c != 5) {
                    String str62 = "native prop key:" + str + ", value:" + str3;
                } else {
                    aa13 = getDynData(context, 16);
                }
                return str3;
            }
            aa13 = getAD102("", 0);
        }
        str3 = aa13;
        String str622 = "native prop key:" + str + ", value:" + str3;
        return str3;
    }

    public static native String initCollect(Context context);

    public static native boolean isCrashBefore();

    public static native void updateCollectCode(Context context, String str);
}
