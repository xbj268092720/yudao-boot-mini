package com.alipay.alipaysecuritysdk.modules.x;

import com.alipay.alipaysecuritysdk.api.service.MdapService;
import com.alipay.alipaysecuritysdk.api.service.ServiceManager;
import java.util.HashMap;
import java.util.Map;

/* compiled from: Mdap.java */
/* loaded from: classes.dex */
public class a0 {
    public static final MdapService a = (MdapService) ServiceManager.getService(ServiceManager.DEFAULT_APP_NAME, ServiceManager.TYPE_SERVICE_MDAP);

    public static synchronized void a(String str, String str2, String str3) {
        StringBuilder sb = new StringBuilder();
        x xVar = x.UC_EDGE_SAFE_STORE;
        sb.append(xVar).append(" : otp ").append(str).append(" bizType ").append(str2).append(" errCode ").append(str3).toString();
        try {
            a(xVar, false, (Map<String, String>) null, str, str2, str3);
        } catch (Throwable unused) {
        }
    }

    public static synchronized void b(String str, String str2, String str3) {
        try {
            a(x.UC_SCP_EVENT_FRAMEWORK_RESULT, true, (Map<String, String>) null, str, str2, str3);
        } catch (Throwable unused) {
        }
    }

    public static void c(String str, String str2, String str3, Map<String, String> map) {
        try {
            a(x.RDS_TTM_INFO, true, map, str, str2, str3);
        } catch (Throwable unused) {
        }
    }

    public static synchronized void b(String str, String str2, String str3, Map map) {
        try {
            a(x.UC_DYNAMIC_DETECT_RESULT, true, (Map<String, String>) map, str, str2, str3);
        } catch (Throwable unused) {
        }
    }

    public static synchronized void a(String str, String str2, String str3, Map<String, String> map) {
        try {
            a(x.UC_DEVICE_COLOR_INFO, true, map, str, str2, str3);
        } catch (Throwable unused) {
        }
    }

    public static void b(x xVar, String... strArr) {
        a(xVar, true, (Map<String, String>) null, strArr);
    }

    public static void a(x xVar, double d, Map<String, String> map, String... strArr) {
        if (Math.random() < d / 100.0d) {
            a(xVar, true, map, strArr);
        }
    }

    public static void a(x xVar, String... strArr) {
        a(xVar, false, (Map<String, String>) null, strArr);
    }

    public static void a(x xVar, boolean z, Map<String, String> map, String... strArr) {
        if (xVar == null) {
            return;
        }
        a.uploadMdap("", xVar.getUseCaseID(), xVar.getSeedID(), z ? "securityedgefeature" : null, map, strArr);
    }

    public static synchronized void a(x xVar, String str) {
        if (h.d(str)) {
            return;
        }
        try {
            a(xVar, true, (Map<String, String>) null, "Info", str);
        } catch (Throwable unused) {
        }
    }

    public static void a(String str, String str2, String str3, int i, Map<String, String> map) {
        if (map == null) {
            try {
                map = new HashMap<>();
            } catch (Throwable unused) {
                return;
            }
        }
        map.put("error", String.valueOf(i));
        x xVar = x.UC_EDGE_DJY_DYNAMIC_DETECTING;
        String[] strArr = new String[3];
        if (!h.e(str)) {
            str = "-";
        }
        strArr[0] = str;
        if (!h.e(str2)) {
            str2 = "-";
        }
        strArr[1] = str2;
        if (!h.e(str3)) {
            str3 = "-";
        }
        strArr[2] = str3;
        a(xVar, true, map, strArr);
    }
}
