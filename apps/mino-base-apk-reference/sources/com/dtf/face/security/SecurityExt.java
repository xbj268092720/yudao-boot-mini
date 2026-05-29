package com.dtf.face.security;

import android.content.Context;
import baseverify.k;
import com.alipay.zoloz.toyger.SgomInfoManager;
import java.lang.reflect.Method;
import java.util.HashMap;
import java.util.Map;

/* loaded from: classes.dex */
public class SecurityExt {
    public static int LPE = -1773006078;
    public static int LPS = 1981886512;
    private static Class<?> clsFaceInitListener = null;
    private static Class<?> clsFaceSecurity = null;
    private static Object instanceObj = null;
    private static boolean isInited = false;
    private static Method methodGetVersion = null;
    private static Method methodLp = null;
    private static Method methodLx = null;
    private static String version = "0";

    public static String getDeviceToken(String str) {
        SgomInfoManager.IReport iReport = SgomInfoManager.sReportCrash;
        Class<?> cls = clsFaceSecurity;
        String str2 = "";
        if (cls == null || instanceObj == null) {
            return "";
        }
        try {
            Method method = cls.getMethod("getDeviceToken", String.class);
            Object obj = instanceObj;
            Object[] objArr = new Object[1];
            if (str == null) {
                str = "";
            }
            objArr[0] = str;
            Object objInvoke = method.invoke(obj, objArr);
            if (objInvoke == null) {
                if (iReport == null) {
                    return "";
                }
                iReport.onReport("securityDevcie", "", null, "getDeviceTokenError", "Security token is null.");
                return "";
            }
            Class<?> cls2 = objInvoke.getClass();
            int iIntValue = ((Integer) cls2.getField("code").get(objInvoke)).intValue();
            String strValueOf = String.valueOf(cls2.getField("token").get(objInvoke));
            String str3 = (10000 == iIntValue || !strValueOf.isEmpty()) ? strValueOf : "";
            if (iReport != null) {
                try {
                    iReport.onReport("securityDevcie", "", null, "code", String.valueOf(iIntValue), "deviceToken", strValueOf);
                } catch (Throwable th) {
                    th = th;
                    str2 = str3;
                    if (iReport == null) {
                        return str2;
                    }
                    iReport.onReport("securityDevcie", "getDeviceTokenError", th, new String[0]);
                    return str2;
                }
            }
            return str3;
        } catch (Throwable th2) {
            th = th2;
        }
    }

    public static String getFaceGuardVersion() {
        Method method;
        try {
            method = methodGetVersion;
        } catch (Throwable th) {
            SgomInfoManager.IReport iReport = SgomInfoManager.sReportCrash;
            if (iReport != null) {
                iReport.onReport("securityDevcie", "getFaceGuardVersionError", th, new String[0]);
            }
        }
        Object objInvoke = method != null ? method.invoke(instanceObj, new Object[0]) : null;
        if (objInvoke instanceof String) {
            version = String.valueOf(objInvoke);
        }
        return version;
    }

    public static String getToken(String str) {
        return getDeviceToken(str);
    }

    /* JADX WARN: Removed duplicated region for block: B:15:0x003e A[RETURN] */
    /* JADX WARN: Removed duplicated region for block: B:16:0x003f  */
    /*
        Code decompiled incorrectly, please refer to instructions dump.
    */
    private static void init() throws ClassNotFoundException {
        Class<?> cls;
        Class<?> cls2;
        version = "0";
        SgomInfoManager.IReport iReport = SgomInfoManager.sReportCrash;
        try {
            cls = Class.forName("face.security.device.api.FaceSecDevice");
            try {
                cls2 = Class.forName("face.security.device.api.FaceSecInitListener");
                try {
                    version = "1";
                } catch (ClassNotFoundException unused) {
                    try {
                        cls = Class.forName("net.security.device.api.SecurityDevice");
                        cls2 = Class.forName("net.security.device.api.SecurityInitListener");
                        version = "2";
                    } catch (ClassNotFoundException e) {
                        iReport.onReport("securityDevcie", "initError", e, new String[0]);
                    }
                    clsFaceSecurity = cls;
                    clsFaceInitListener = cls2;
                    if (cls != null) {
                    }
                }
            } catch (ClassNotFoundException unused2) {
                cls2 = null;
            }
        } catch (ClassNotFoundException unused3) {
            cls = null;
            cls2 = null;
        }
        clsFaceSecurity = cls;
        clsFaceInitListener = cls2;
        if (cls != null) {
            return;
        }
        try {
            instanceObj = cls.getMethod("getInstance", new Class[0]).invoke(null, new Object[0]);
            methodLx = clsFaceSecurity.getMethod("lx", new Class[0]);
            methodLp = clsFaceSecurity.getMethod("lp", Integer.TYPE, String.class);
            methodGetVersion = clsFaceSecurity.getMethod("getVersion", new Class[0]);
        } catch (Throwable th) {
            iReport.onReport("securityDevcie", "initError", th, new String[0]);
        }
    }

    public static void initFG(Context context, boolean z) throws ClassNotFoundException {
        Class<?> cls;
        HashMap map;
        SgomInfoManager.IReport iReport = SgomInfoManager.sReportCrash;
        if (!isInited) {
            init();
            isInited = true;
        }
        Class<?> cls2 = clsFaceSecurity;
        if (cls2 == null || (cls = clsFaceInitListener) == null || context == null || instanceObj == null) {
            return;
        }
        try {
            try {
                Method method = cls2.getMethod("initWithOptions", Context.class, String.class, Map.class, cls);
                if (z) {
                    map = new HashMap();
                    map.put("IPv6", "1");
                } else {
                    map = null;
                }
                method.invoke(instanceObj, context, "sh89cbf2cahs0962df17ef1b9821240a", map, null);
            } catch (Throwable unused) {
                clsFaceSecurity.getMethod("init", Context.class, String.class, clsFaceInitListener).invoke(instanceObj, context, "sh89cbf2cahs0962df17ef1b9821240a", null);
            }
        } catch (Throwable th) {
            if (iReport != null) {
                iReport.onReport("securityDevcie", "initError", th, new String[0]);
            }
        }
    }

    public static String initInternationalSec(Context context, k kVar, SgomInfoManager.IReport iReport) {
        return "";
    }

    public static void lp(int i, String str) {
        Method method;
        SgomInfoManager.IReport iReport = SgomInfoManager.sReportCrash;
        Object obj = instanceObj;
        if (obj == null || (method = methodLp) == null) {
            return;
        }
        try {
            method.invoke(obj, Integer.valueOf(i), str);
        } catch (Throwable th) {
            if (iReport != null) {
                iReport.onReport("securityDevcie", "lpError", th, new String[0]);
            }
        }
    }

    public static void lx() {
        Method method;
        SgomInfoManager.IReport iReport = SgomInfoManager.sReportCrash;
        Object obj = instanceObj;
        if (obj == null || (method = methodLx) == null) {
            return;
        }
        try {
            method.invoke(obj, new Object[0]);
        } catch (Throwable th) {
            if (iReport != null) {
                iReport.onReport("securityDevcie", "lxError", th, new String[0]);
            }
        }
    }
}
