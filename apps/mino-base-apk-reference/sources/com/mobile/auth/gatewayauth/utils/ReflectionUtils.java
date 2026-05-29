package com.mobile.auth.gatewayauth.utils;

import android.app.Activity;
import android.app.Application;
import com.ali.security.MinosSecurityLoad_714568ed00e79c533b6152d1225bd353;
import com.mobile.auth.gatewayauth.ExceptionProcessor;
import java.lang.reflect.Method;

/* loaded from: classes2.dex */
public class ReflectionUtils {
    private static volatile Application sApplication;

    static {
        MinosSecurityLoad_714568ed00e79c533b6152d1225bd353.SLoad("pns-2.14.14-LogOnlineStandardCuumRelease_alijtca_plus");
        sApplication = null;
    }

    public static native Activity getActivity();

    public static Application getApplication() {
        try {
            if (sApplication == null) {
                synchronized (ReflectionUtils.class) {
                    if (sApplication == null) {
                        try {
                            Class<?> cls = Class.forName("android.app.ActivityThread");
                            Object objInvoke = cls.getMethod("currentActivityThread", new Class[0]).invoke(null, new Object[0]);
                            Method method = cls.getMethod("getApplication", new Class[0]);
                            method.setAccessible(true);
                            Object objInvoke2 = method.invoke(objInvoke, new Object[0]);
                            if (objInvoke2 instanceof Application) {
                                sApplication = (Application) objInvoke2;
                            }
                        } catch (ClassNotFoundException e) {
                            e = e;
                            i.a(e);
                            return sApplication;
                        } catch (IllegalAccessException e2) {
                            e = e2;
                            i.a(e);
                            return sApplication;
                        } catch (NoSuchMethodException e3) {
                            e = e3;
                            i.a(e);
                            return sApplication;
                        } catch (Exception e4) {
                            e = e4;
                            i.a(e);
                            return sApplication;
                        } catch (UnsatisfiedLinkError e5) {
                            e = e5;
                            i.a(e);
                            return sApplication;
                        }
                    }
                }
            }
            return sApplication;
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
}
