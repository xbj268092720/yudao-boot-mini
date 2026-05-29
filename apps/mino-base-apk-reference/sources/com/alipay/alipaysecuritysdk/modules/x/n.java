package com.alipay.alipaysecuritysdk.modules.x;

import android.content.Context;
import androidx.vectordrawable.graphics.drawable.PathInterpolatorCompat;
import io.rong.imlib.navigation.NavigationConstant;
import java.lang.reflect.InvocationHandler;
import java.lang.reflect.Method;
import java.lang.reflect.Proxy;

/* compiled from: UmidSdkWrapper.java */
/* loaded from: classes.dex */
public class n {
    public static volatile String a = "";
    public static volatile boolean b = false;

    /* compiled from: UmidSdkWrapper.java */
    public static class a implements InvocationHandler {
        @Override // java.lang.reflect.InvocationHandler
        public Object invoke(Object obj, Method method, Object[] objArr) throws Throwable {
            boolean unused = n.b = true;
            return null;
        }
    }

    public static synchronized String b(Context context) {
        if (h.d(a)) {
            a = n0.a(context, "xxxwww_v2", "umidtk");
            String str = "getUmidToken read from shared preference: " + a;
            if (h.d(a)) {
                a = a(context, a(context));
                String str2 = "getUmidToken call umid sdk result: " + a;
            }
        }
        return a;
    }

    public static String a(Context context, int i) {
        String strA = "";
        try {
            b = false;
            Class<?> cls = Class.forName("com.taobao.dp.DeviceSecuritySDK");
            Class<?> cls2 = Class.forName("com.taobao.dp.http.IUrlRequestService");
            Class<?> cls3 = Class.forName("com.taobao.dp.client.IInitResultListener");
            cls.getMethod("initAsync", String.class, Integer.TYPE, cls2, cls3).invoke(cls.getMethod("getInstance", Context.class).invoke(null, context), "", Integer.valueOf(i), null, Proxy.newProxyInstance(n.class.getClassLoader(), new Class[]{cls3}, new a()));
            for (int i2 = PathInterpolatorCompat.MAX_NUM_POINTS; !b && i2 > 0; i2 -= 10) {
                Thread.sleep(10);
            }
            strA = a(context);
            String str = "init umid token: " + strA;
        } catch (Throwable th) {
            z.a.e("SEC_SDK-apdid", "umid request error", th);
        }
        String strA2 = a(context, strA);
        if (h.e(strA2)) {
            n0.a(context, "xxxwww_v2", "umidtk", strA2);
            a = strA2;
        }
        return strA2;
    }

    public static String a(Context context, String str) {
        if (!h.d(str) && !h.c(str, "000000000000000000000000")) {
            return str;
        }
        String strB = h.b(context);
        return ((strB == null || !strB.contains(NavigationConstant.NAVI_QUERY_SYMBOL)) && !h.d(strB)) ? strB : "";
    }

    public static String a(Context context) {
        try {
            Class<?> cls = Class.forName("com.taobao.dp.DeviceSecuritySDK");
            return (String) cls.getMethod("getSecurityToken", new Class[0]).invoke(cls.getMethod("getInstance", Context.class).invoke(null, context), new Object[0]);
        } catch (Throwable th) {
            z.a.e("SEC_SDK-apdid", th);
            return "";
        }
    }
}
