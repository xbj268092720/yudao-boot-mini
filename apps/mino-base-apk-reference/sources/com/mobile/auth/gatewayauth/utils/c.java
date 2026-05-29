package com.mobile.auth.gatewayauth.utils;

import android.content.Context;
import android.net.ConnectivityManager;
import android.net.Network;
import android.net.NetworkInfo;
import android.net.Proxy;
import android.provider.Settings;
import android.telephony.TelephonyManager;
import android.text.TextUtils;
import com.dtf.face.utils.MobileUtil;
import com.mobile.auth.gatewayauth.Constant;
import com.mobile.auth.gatewayauth.ExceptionProcessor;
import com.mobile.auth.gatewayauth.manager.FeatureManager;
import com.mobile.auth.gatewayauth.network.UTSharedPreferencesHelper;
import com.nirvana.tools.core.SupportJarUtils;
import java.lang.reflect.Method;

/* loaded from: classes2.dex */
public class c {
    private static String a = "";
    private static volatile String b;
    private static volatile long c;

    public static int a(Context context) {
        try {
            return com.mobile.auth.q.e.a(context, 4);
        } catch (Throwable th) {
            try {
                ExceptionProcessor.processException(th);
                return -1;
            } catch (Throwable th2) {
                ExceptionProcessor.processException(th2);
                return -1;
            }
        }
    }

    public static String a(Context context, String str, String str2) {
        try {
            int iA = a(context);
            return iA == 4 ? b(context, str, str2) : iA != 1 ? iA != 2 ? iA != 3 ? b(context, str, str2) : Constant.VENDOR_CTCC : Constant.VENDOR_CUCC : Constant.VENDOR_CMCC;
        } catch (Throwable th) {
            try {
                ExceptionProcessor.processException(th);
                return null;
            } catch (Throwable th2) {
                ExceptionProcessor.processException(th2);
                return null;
            }
        }
    }

    public static String a(Context context, boolean z) {
        try {
            if (System.currentTimeMillis() - c > 500 || b == null || !z) {
                b = i(context);
                c = System.currentTimeMillis();
            }
            return b;
        } catch (Throwable th) {
            try {
                ExceptionProcessor.processException(th);
                return null;
            } catch (Throwable th2) {
                ExceptionProcessor.processException(th2);
                return null;
            }
        }
    }

    /* JADX WARN: Removed duplicated region for block: B:21:0x0039  */
    /*
        Code decompiled incorrectly, please refer to instructions dump.
    */
    public static String a(String str) {
        char c2;
        if (str == null) {
            return "unknown";
        }
        try {
            int iHashCode = str.hashCode();
            if (iHashCode != -1350608857) {
                if (iHashCode != 95009260) {
                    c2 = (iHashCode == 880617272 && str.equals(Constant.VENDOR_CMCC)) ? (char) 0 : (char) 65535;
                } else if (str.equals(Constant.VENDOR_CUCC)) {
                    c2 = 1;
                }
            } else if (str.equals(Constant.VENDOR_CTCC)) {
                c2 = 2;
            }
            return c2 != 0 ? c2 != 1 ? c2 != 2 ? "unknown" : Constant.CTCC : Constant.CUCC : Constant.CMCC;
        } catch (Throwable th) {
            try {
                ExceptionProcessor.processException(th);
                return null;
            } catch (Throwable th2) {
                ExceptionProcessor.processException(th2);
                return null;
            }
        }
    }

    public static String b(Context context) {
        try {
            int iA = a(context);
            return iA == 4 ? c(context) : iA != 1 ? iA != 2 ? iA != 3 ? c(context) : Constant.VENDOR_CTCC : Constant.VENDOR_CUCC : Constant.VENDOR_CMCC;
        } catch (Throwable th) {
            try {
                ExceptionProcessor.processException(th);
                return null;
            } catch (Throwable th2) {
                ExceptionProcessor.processException(th2);
                return null;
            }
        }
    }

    public static String b(Context context, String str, String str2) {
        try {
            String strC = c(context);
            if ("unknown".equals(strC)) {
                Object obj = FeatureManager.getInstance().get(FeatureManager.FEATURE_KEY_USE_LAST_VENDOR);
                if (Boolean.parseBoolean(obj == null ? "false" : obj.toString())) {
                    return UTSharedPreferencesHelper.readLastVendor(context, str, str2);
                }
            }
            return strC;
        } catch (Throwable th) {
            try {
                ExceptionProcessor.processException(th);
                return null;
            } catch (Throwable th2) {
                ExceptionProcessor.processException(th2);
                return null;
            }
        }
    }

    /* JADX WARN: Removed duplicated region for block: B:21:0x0039  */
    /*
        Code decompiled incorrectly, please refer to instructions dump.
    */
    public static String b(String str) {
        char c2;
        if (str == null) {
            return "unknown";
        }
        try {
            int iHashCode = str.hashCode();
            if (iHashCode != -1350608857) {
                if (iHashCode != 95009260) {
                    c2 = (iHashCode == 880617272 && str.equals(Constant.VENDOR_CMCC)) ? (char) 0 : (char) 65535;
                } else if (str.equals(Constant.VENDOR_CUCC)) {
                    c2 = 1;
                }
            } else if (str.equals(Constant.VENDOR_CTCC)) {
                c2 = 2;
            }
            return c2 != 0 ? c2 != 1 ? c2 != 2 ? "unknown" : "46003" : "46001" : "46000";
        } catch (Throwable th) {
            try {
                ExceptionProcessor.processException(th);
                return null;
            } catch (Throwable th2) {
                ExceptionProcessor.processException(th2);
                return null;
            }
        }
    }

    public static String c(Context context) {
        try {
            TelephonyManager telephonyManager = (TelephonyManager) context.getSystemService("phone");
            if (telephonyManager == null || telephonyManager.getSimState() != 5) {
                return "unknown";
            }
            String simOperator = telephonyManager.getSimOperator();
            if (TextUtils.isEmpty(simOperator)) {
                String simOperatorName = telephonyManager.getSimOperatorName();
                if (!"中国移动".equals(simOperatorName) && !"小米移动".equals(simOperatorName) && !Constant.CMCC.equalsIgnoreCase(simOperatorName) && !"China Mobile".equalsIgnoreCase(simOperatorName)) {
                    if (!"中国联通".equals(simOperatorName) && !Constant.CUCC.equalsIgnoreCase(simOperatorName) && !"CHN-UNICOM".equalsIgnoreCase(simOperatorName) && !"China Unicom".equalsIgnoreCase(simOperatorName)) {
                        return ("中国电信".equals(simOperatorName) || Constant.CTCC.equalsIgnoreCase(simOperatorName) || "China Telecom".equalsIgnoreCase(simOperatorName)) ? Constant.VENDOR_CTCC : "unknown";
                    }
                    return Constant.VENDOR_CUCC;
                }
                return Constant.VENDOR_CMCC;
            }
            if (simOperator.equals("46000") || simOperator.equals("46002") || simOperator.equals("46007") || simOperator.equals("46008")) {
                return Constant.VENDOR_CMCC;
            }
            if (simOperator.equals("46001") || simOperator.equals("46006") || simOperator.equals("46009")) {
                return Constant.VENDOR_CUCC;
            }
            if (simOperator.equals("46003") || simOperator.equals("46005") || simOperator.equals("46011")) {
                return Constant.VENDOR_CTCC;
            }
            String simOperatorName2 = telephonyManager.getSimOperatorName();
            if (!"中国移动".equals(simOperatorName2) && !"小米移动".equals(simOperatorName2) && !Constant.CMCC.equalsIgnoreCase(simOperatorName2) && !"China Mobile".equalsIgnoreCase(simOperatorName2)) {
                if (!"中国联通".equals(simOperatorName2) && !Constant.CUCC.equalsIgnoreCase(simOperatorName2) && !"CHN-UNICOM".equalsIgnoreCase(simOperatorName2) && !"China Unicom".equalsIgnoreCase(simOperatorName2)) {
                    return ("中国电信".equals(simOperatorName2) || Constant.CTCC.equalsIgnoreCase(simOperatorName2) || "China Telecom".equalsIgnoreCase(simOperatorName2)) ? Constant.VENDOR_CTCC : "unknown";
                }
                return Constant.VENDOR_CUCC;
            }
            return Constant.VENDOR_CMCC;
        } catch (Throwable th) {
            try {
                ExceptionProcessor.processException(th);
                return null;
            } catch (Throwable th2) {
                ExceptionProcessor.processException(th2);
                return null;
            }
        }
    }

    public static String d(Context context) {
        try {
            int iA = a(context);
            return iA == 4 ? "unknown" : iA != 1 ? iA != 2 ? iA != 3 ? "unknown" : Constant.CTCC : Constant.CUCC : Constant.CMCC;
        } catch (Throwable th) {
            try {
                ExceptionProcessor.processException(th);
                return null;
            } catch (Throwable th2) {
                ExceptionProcessor.processException(th2);
                return null;
            }
        }
    }

    public static boolean e(Context context) {
        try {
            if (h(context)) {
                return false;
            }
            if (g(context)) {
                return true;
            }
            try {
                ConnectivityManager connectivityManager = (ConnectivityManager) context.getApplicationContext().getSystemService("connectivity");
                Method declaredMethod = ConnectivityManager.class.getDeclaredMethod("getMobileDataEnabled", new Class[0]);
                declaredMethod.setAccessible(true);
                return ((Boolean) declaredMethod.invoke(connectivityManager, new Object[0])).booleanValue();
            } catch (Exception e) {
                i.a(e);
                return true;
            }
        } catch (Throwable th) {
            try {
                ExceptionProcessor.processException(th);
                return false;
            } catch (Throwable th2) {
                ExceptionProcessor.processException(th2);
                return false;
            }
        }
    }

    public static boolean f(Context context) {
        try {
            return ((TelephonyManager) context.getSystemService("phone")).getSimState() == 5;
        } catch (Throwable th) {
            try {
                ExceptionProcessor.processException(th);
                return false;
            } catch (Throwable th2) {
                ExceptionProcessor.processException(th2);
                return false;
            }
        }
    }

    public static boolean g(Context context) {
        if (context != null) {
            try {
                NetworkInfo networkInfo = ((ConnectivityManager) context.getApplicationContext().getSystemService("connectivity")).getNetworkInfo(0);
                if (networkInfo == null || !networkInfo.isAvailable()) {
                    return false;
                }
                return networkInfo.isConnected();
            } catch (Throwable th) {
                try {
                    ExceptionProcessor.processException(th);
                    return false;
                } catch (Throwable th2) {
                    ExceptionProcessor.processException(th2);
                }
            }
        }
        return false;
    }

    public static boolean h(Context context) {
        try {
            return Settings.Global.getInt(context.getContentResolver(), "airplane_mode_on", 0) == 1;
        } catch (Throwable th) {
            try {
                i.a(th);
                return false;
            } catch (Throwable th2) {
                try {
                    ExceptionProcessor.processException(th2);
                    return false;
                } catch (Throwable th3) {
                    ExceptionProcessor.processException(th3);
                    return false;
                }
            }
        }
    }

    private static String i(Context context) {
        String strJ;
        try {
            ConnectivityManager connectivityManager = (ConnectivityManager) context.getApplicationContext().getSystemService("connectivity");
            if (SupportJarUtils.checkSelfPermission(context, "android.permission.ACCESS_NETWORK_STATE") != 0) {
                return SupportJarUtils.checkSelfPermission(context, "android.permission.ACCESS_NETWORK_STATE") == 10 ? "NoClass" : "NoInternet";
            }
            Network activeNetwork = connectivityManager.getActiveNetwork();
            NetworkInfo networkInfo = activeNetwork != null ? connectivityManager.getNetworkInfo(activeNetwork) : null;
            if (networkInfo == null || !networkInfo.isConnected()) {
                return "NoInternet";
            }
            String typeName = networkInfo.getTypeName();
            if (MobileUtil.NETWORK_WIFI.equalsIgnoreCase(typeName)) {
                strJ = e(context) ? "wifi+mobile" : "wifi";
            } else {
                if (!"MOBILE".equalsIgnoreCase(typeName)) {
                    return "NoInternet";
                }
                strJ = TextUtils.isEmpty(Proxy.getDefaultHost()) ? j(context) : "wap";
            }
            return strJ;
        } catch (Throwable th) {
            try {
                ExceptionProcessor.processException(th);
                return null;
            } catch (Throwable th2) {
                ExceptionProcessor.processException(th2);
                return null;
            }
        }
    }

    private static String j(Context context) {
        int subtype;
        try {
            subtype = ((ConnectivityManager) context.getApplicationContext().getSystemService("connectivity")).getActiveNetworkInfo().getSubtype();
        } catch (Throwable th) {
            try {
                ExceptionProcessor.processException(th);
                return null;
            } catch (Throwable th2) {
                ExceptionProcessor.processException(th2);
                return null;
            }
        }
        if (subtype == 20) {
            return "5g";
        }
        switch (subtype) {
        }
        return null;
    }
}
