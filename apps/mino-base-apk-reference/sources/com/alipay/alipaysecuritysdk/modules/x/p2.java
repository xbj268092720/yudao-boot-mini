package com.alipay.alipaysecuritysdk.modules.x;

import android.os.Looper;
import java.lang.reflect.InvocationHandler;
import java.lang.reflect.Method;
import java.lang.reflect.Type;

/* compiled from: RpcInvocationHandler.java */
/* loaded from: classes.dex */
public class p2 implements InvocationHandler {
    public Class<?> a;
    public q2 b;

    public p2(z1 z1Var, Class<?> cls, q2 q2Var) {
        this.a = cls;
        this.b = q2Var;
    }

    @Override // java.lang.reflect.InvocationHandler
    public Object invoke(Object obj, Method method, Object[] objArr) throws n2 {
        q2 q2Var = this.b;
        q2Var.getClass();
        if (Looper.myLooper() != null && Looper.myLooper() == Looper.getMainLooper()) {
            throw new IllegalThreadStateException("can't in main thread call rpc .");
        }
        x1 x1Var = (x1) method.getAnnotation(x1.class);
        boolean z = method.getAnnotation(y1.class) != null;
        Type genericReturnType = method.getGenericReturnType();
        method.getAnnotations();
        ThreadLocal<Object> threadLocal = q2.a;
        threadLocal.set(null);
        q2.b.set(null);
        if (x1Var == null) {
            throw new IllegalStateException("OperationType must be set.");
        }
        try {
            Object objA = new v2(genericReturnType, q2Var.a(method, objArr, x1Var.value(), q2Var.c.incrementAndGet(), z)).a();
            if (genericReturnType != Void.TYPE) {
                threadLocal.set(objA);
            }
            return threadLocal.get();
        } catch (n2 e) {
            throw e;
        }
    }
}
