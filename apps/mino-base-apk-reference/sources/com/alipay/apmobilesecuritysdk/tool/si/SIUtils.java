package com.alipay.apmobilesecuritysdk.tool.si;

import com.alipay.alipaysecuritysdk.modules.x.a0;
import com.alipay.alipaysecuritysdk.modules.x.x;
import java.util.HashMap;
import java.util.Map;

/* loaded from: classes.dex */
public class SIUtils {
    private static final String TAG = "SIUtils";

    public static void onSIInit(int i, long j, long j2) {
        try {
            HashMap map = new HashMap();
            map.put("action", "init");
            map.put("ret", "" + i);
            map.put("total_time", "" + j);
            map.put("image_time", "" + j2);
            a0.a(x.UC_SI_MONITOR, true, (Map<String, String>) map, "si");
            String str = "ret : " + i + " total_time : " + j + " image_time : " + j2;
        } catch (Throwable unused) {
        }
    }

    public static void onSIVerifyPathResult(String str) {
        try {
            HashMap map = new HashMap();
            map.put("action", "apkPath");
            map.put("path", "" + str);
            a0.a(x.UC_SI_MONITOR, true, (Map<String, String>) map, "si");
            String str2 = " path : " + str;
        } catch (Throwable unused) {
        }
    }

    public static void onSIVerifyResult(String str, String str2, String str3) {
        try {
            HashMap map = new HashMap();
            map.put("action", "verify");
            map.put("type", "" + str);
            map.put("cname", "" + str2);
            map.put("iname", "" + str3);
            a0.a(x.UC_SI_MONITOR, true, (Map<String, String>) map, "si");
            String str4 = "type : " + str + " cname : " + str2 + " iname : " + str3;
        } catch (Throwable unused) {
        }
    }
}
